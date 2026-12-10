package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1713;
import net.minecraft.class_2561;

/**
 * hwell-auto-buy-shop — "Tự mua đồ bằng phím."
 *
 * Nhấn phím (totem/crystal/exp/obsidian/ender-pearl) → đẩy AutoBuyEntry
 * vào hàng chờ → gửi shop-command mở GUI shop → dò và click slot vật phẩm
 * (click-mode PICKUP hoặc QUICK_MOVE) → SET_11 click 11 lần để set số
 * lượng → DECIDE quyết mua tiếp hay CONFIRM hoàn tất, chat thông báo mua
 * xong. action-delay chờ giữa các thao tác.
 */
public class AutoBuyShopModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgTotem = settings.createGroup("Totem");
    private final SettingGroup sgCrystal = settings.createGroup("Crystal");
    private final SettingGroup sgExp = settings.createGroup("Exp");
    private final SettingGroup sgObsidian = settings.createGroup("Obsidian");
    private final SettingGroup sgEnderPearl = settings.createGroup("Ender Pearl");
    private final SettingGroup sgDelay = settings.createGroup("Delay");

    /** click-mode — PICKUP click chuột trái, QUICK_MOVE shift-click. */
    public final Setting<InvClickMode> clickMode = sgGeneral.add(new EnumSetting.Builder<InvClickMode>()
        .name("click-mode")
        .description("PICKUP = click chuột trái. QUICK_MOVE = shift-click.")
        .defaultValue(InvClickMode.PICKUP)
        .build());

    /** totem-key — phím mua Totem. */
    public final Setting<Keybind> totemKey = sgTotem.add(new KeybindSetting.Builder()
        .name("totem-key")
        .defaultValue(Keybind.none())
        .build());

    /** totem-amount — số lần mua Totem. */
    public final Setting<Integer> totemAmount = sgTotem.add(new IntSetting.Builder()
        .name("totem-amount")
        .defaultValue(1)
        .range(1, 64)
        .noSlider()
        .build());

    /** crystal-key — phím mua Crystal. */
    public final Setting<Keybind> crystalKey = sgCrystal.add(new KeybindSetting.Builder()
        .name("crystal-key")
        .defaultValue(Keybind.none())
        .build());

    /** crystal-stacks — số stack mua Crystal. */
    public final Setting<Integer> crystalStacks = sgCrystal.add(new IntSetting.Builder()
        .name("crystal-stacks")
        .defaultValue(1)
        .range(1, 36)
        .noSlider()
        .build());

    /** exp-key — phím mua Exp. */
    public final Setting<Keybind> expKey = sgExp.add(new KeybindSetting.Builder()
        .name("exp-key")
        .defaultValue(Keybind.none())
        .build());

    /** exp-stacks — số stack mua Exp. */
    public final Setting<Integer> expStacks = sgExp.add(new IntSetting.Builder()
        .name("exp-stacks")
        .defaultValue(1)
        .range(1, 36)
        .noSlider()
        .build());

    /** obsidian-key — phím mua Obsidian. */
    public final Setting<Keybind> obsidianKey = sgObsidian.add(new KeybindSetting.Builder()
        .name("obsidian-key")
        .defaultValue(Keybind.none())
        .build());

    /** obsidian-stacks — số stack mua Obsidian. */
    public final Setting<Integer> obsidianStacks = sgObsidian.add(new IntSetting.Builder()
        .name("obsidian-stacks")
        .defaultValue(1)
        .range(1, 36)
        .noSlider()
        .build());

    /** ender-pearl-key — phím mua Ender Pearl. */
    public final Setting<Keybind> enderPearlKey = sgEnderPearl.add(new KeybindSetting.Builder()
        .name("ender-pearl-key")
        .defaultValue(Keybind.none())
        .build());

    /** ender-pearl-stacks — số stack mua Ender Pearl. */
    public final Setting<Integer> enderPearlStacks = sgEnderPearl.add(new IntSetting.Builder()
        .name("ender-pearl-stacks")
        .defaultValue(1)
        .range(1, 36)
        .noSlider()
        .build());

    /** action-delay — tick chờ giữa các thao tác click. */
    public final Setting<Integer> actionDelay = sgDelay.add(new IntSetting.Builder()
        .name("action-delay")
        .defaultValue(2)
        .range(0, 40)
        .noSlider()
        .build());

    /** shop-command — lệnh mở GUI shop. */
    public final Setting<String> shopCommand = sgDelay.add(new StringSetting.Builder()
        .name("shop-command")
        .defaultValue("shop open gear")
        .build());

    /** Trạng thái hiện tại của máy mua. */
    private AutoBuyState state;
    /** Hàng chờ yêu cầu mua (thread-safe: keybind không phải tick). */
    private final ConcurrentLinkedQueue<AutoBuyEntry> queue;
    /** Yêu cầu đang xử lý. */
    private AutoBuyEntry current;
    /** Bộ đếm tick chờ action-delay. */
    private int actionTimer;
    /** Bộ đếm số lần click đã thực hiện trong bước. */
    private int clickCount;
    /** Cần reset khi xong yêu cầu hiện tại. */
    private boolean needsReset;

    public AutoBuyShopModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-auto-buy-shop", "Tự mua đồ bằng phím.");
        this.state = AutoBuyState.IDLE;
        this.queue = new ConcurrentLinkedQueue<>();
        this.current = null;
        this.actionTimer = 0;
        this.clickCount = 0;
        this.needsReset = false;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.reset();
    }

    @Override
    public void onDeactivate() {
        this.reset();
        if (this.mc.field_1724 != null) {
            if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                this.mc.field_1724.method_7346();
            }
        }
    }

    /** Reset máy về IDLE và xóa hàng chờ. */
    public void reset() {
        this.state = AutoBuyState.IDLE;
        this.queue.clear();
        this.current = null;
        this.actionTimer = 0;
        this.clickCount = 0;
        this.needsReset = false;
    }

    /**
     * Keybind đang nhấn (b): đã set và đang isPressed.
     */
    private boolean isKeybindActive(Keybind keybind) {
        if (keybind == null) {
            return false;
        }
        if (!keybind.isSet()) {
            return false;
        }
        return keybind.isPressed();
    }

    /**
     * Đọc keybind (i): phím nào đang nhấn thì chọn target + số lượng
     * tương ứng, sau đó enqueue yêu cầu qua method enqueue().
     */
    private void pollKeybinds() {
        AutoBuyTarget target = null;
        int amount = 0;

        if (this.isKeybindActive((Keybind) this.totemKey.get())) {
            target = AutoBuyTarget.Totem;
            amount = (Integer) this.totemAmount.get();
        } else if (this.isKeybindActive((Keybind) this.crystalKey.get())) {
            target = AutoBuyTarget.Crystal;
            amount = (Integer) this.crystalStacks.get();
        } else if (this.isKeybindActive((Keybind) this.expKey.get())) {
            target = AutoBuyTarget.Exp;
            amount = (Integer) this.expStacks.get();
        } else if (this.isKeybindActive((Keybind) this.obsidianKey.get())) {
            target = AutoBuyTarget.Obsidian;
            amount = (Integer) this.obsidianStacks.get();
        } else if (this.isKeybindActive((Keybind) this.enderPearlKey.get())) {
            target = AutoBuyTarget.EnderPearl;
            amount = (Integer) this.enderPearlStacks.get();
        }

        if (target != null && amount > 0) {
            this.enqueue(target, amount);
        }
    }

    /**
     * Thêm yêu cầu vào hàng chờ (m): nếu đang IDLE thì gửi shop-command,
     * chuyển WAIT_SHOP (GUI đang mở sẵn) hoặc CLICK_ITEM.
     */
    public synchronized void enqueue(AutoBuyTarget target, int amount) {
        if (this.mc.field_1724 == null) {
            return;
        }
        if (amount <= 0) {
            return;
        }

        this.queue.add(new AutoBuyEntry(target, amount));
        if (this.state != AutoBuyState.IDLE) {
            // Đang xử lý yêu cầu khác: chờ tới lượt.
            return;
        }

        // Lấy yêu cầu đầu tiên ra xử lý ngay.
        this.current = this.queue.poll();
        this.actionTimer = 0;
        this.clickCount = 0;

        if (this.mc.method_1562() == null) {
            return;
        }

        if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
            // GUI shop đã mở sẵn → chuyển thẳng sang click item.
            this.state = AutoBuyState.CLICK_ITEM;
        } else {
            // Gửi lệnh shop (bỏ dấu "/").
            this.sendShopCommand();
            this.state = AutoBuyState.WAIT_SHOP;
        }
    }

    /** Gửi shop-command vào chat (c). */
    private void sendShopCommand() {
        if (this.mc.method_1562() == null) {
            return;
        }
        String command = ((String) this.shopCommand.get()).replace("/", "");
        this.mc.method_1562().method_45730(command);
    }

    /**
     * Hoàn tất một lần mua (g): reset state, gửi chat thông báo thành công
     * rồi đóng GUI.
     */
    private void completePurchase() {
        this.reset();
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7346();
            this.mc.field_1724.method_7353(class_2561.method_43470("§c[HwellAddon] §6Đã mua thành công AutoShop"), false);
        }
    }

    /**
     * Click slot trong GUI shop (n): theo click-mode mà PICKUP (chuột
     * trái, button 0) hoặc QUICK_MOVE (shift, button 0). Guard: slot hợp
     * lệ 0..size-1.
     */
    private boolean clickSlot(int slot) {
        if (this.mc.field_1724 == null) return false;
        if (this.mc.field_1761 == null) return false;
        if (slot < 0) return false;
        if (slot >= this.mc.field_1724.field_7512.field_7761.size()) return false;

        // Chọn ClickType theo click-mode.
        class_1713 clickType = this.clickMode.get() == InvClickMode.PICKUP ? class_1713.field_7794 : class_1713.field_7790;
        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, slot, 0, clickType, this.mc.field_1724);
        return true;
    }

    /**
     * Slot vật phẩm của target trong GUI shop: 0 = Totem, 1 = Crystal,
     * 2 = Exp, 3 = Obsidian, 4 = Ender Pearl (cố định theo server).
     */
    private int slotForTarget(AutoBuyTarget target) {
        return switch (target) {
            case Totem -> 0;
            case Crystal -> 1;
            case Exp -> 2;
            case Obsidian -> 3;
            case EnderPearl -> 4;
        };
    }

    /**
     * Tick Post (o): poll keybind mỗi tick; đang IDLE thì thôi. Còn lại
     * chạy máy trạng thái: WAIT_SHOP chờ GUI mở, CLICK_ITEM dò + click
     * slot item, SET_11 click 11 lần set số lượng, DECIDE mua tiếp hay
     * CONFIRM hoàn tất.
     */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1687 == null) return;

        // Đọc keybind mỗi tick (phím nhấn → enqueue).
        this.pollKeybinds();

        if (this.state == AutoBuyState.IDLE) {
            // Không có yêu cầu đang xử lý.
            return;
        }

        // Chưa hết action-delay thì chờ.
        if (this.actionTimer < (Integer) this.actionDelay.get()) {
            this.actionTimer++;
            return;
        }
        this.actionTimer = 0;

        // Cần reset (yêu cầu trước đã xong) → dọn rồi thoát tick này.
        if (this.needsReset) {
            this.needsReset = false;
            this.reset();
            return;
        }

        // Không còn yêu cầu hiện tại: lấy kế tiếp hoặc reset.
        if (this.current == null) {
            this.current = this.queue.poll();
            if (this.current == null) {
                this.reset();
                return;
            }
            this.state = AutoBuyState.CLICK_ITEM;
        }

        // Số lượng còn lại phải dương.
        if (this.current.amount <= 0) {
            this.current = this.queue.poll();
            if (this.current == null) {
                this.reset();
                return;
            }
            this.state = AutoBuyState.CLICK_ITEM;
            this.clickCount = 0;
        }

        switch (this.state) {
            case IDLE -> {
                // Không làm gì: chờ keybind.
            }
            case WAIT_SHOP -> {
                // GUI shop đã mở → chuyển sang click item.
                if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                    this.state = AutoBuyState.CLICK_ITEM;
                } else {
                    // Chưa mở: gửi lại lệnh shop.
                    this.sendShopCommand();
                }
            }
            case CLICK_ITEM -> {
                // Click slot vật phẩm theo target.
                int slot = this.slotForTarget(this.current.target);
                if (this.clickSlot(slot)) {
                    // Totem mua theo amount; loại khác mua theo stack.
                    this.state = AutoBuyState.SET_11;
                } else {
                    // Click thất bại → reset.
                    this.reset();
                }
            }
            case SET_11 -> {
                // Click 11 lần để set số lượng mua (GUI shop kiểu số).
                if (this.clickCount < 11) {
                    int slot = this.slotForTarget(this.current.target);
                    this.clickSlot(slot);
                    this.clickCount++;
                } else {
                    this.clickCount = 0;
                    this.state = AutoBuyState.DECIDE;
                }
            }
            case DECIDE -> {
                // Trừ số lượng: còn > 0 → quay lại CLICK_ITEM mua tiếp.
                this.current.amount--;
                if (this.current.amount > 0) {
                    this.state = AutoBuyState.CLICK_ITEM;
                } else {
                    // Hết: lấy yêu cầu kế tiếp hoặc CONFIRM.
                    this.current = this.queue.poll();
                    if (this.current == null) {
                        this.state = AutoBuyState.CONFIRM;
                    } else {
                        this.state = AutoBuyState.CLICK_ITEM;
                    }
                }
            }
            case CONFIRM -> {
                // Hoàn tất: thông báo + reset máy.
                this.completePurchase();
            }
            default -> {
                // Trạng thái lạ: reset an toàn.
                this.reset();
            }
        }
    }
}
