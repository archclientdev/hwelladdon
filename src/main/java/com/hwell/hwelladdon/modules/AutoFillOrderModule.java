package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

/**
 * hwell-auto-fill-order — "Auto fill order: /order target → tìm item GUI
 * → fill inv → submit."
 *
 * Vòng điền đơn: gõ "order <target>" → chờ GUI mở → FINDING_TARGET dò
 * slot item trong GUI theo list items → FILLING chuyển từng stack vào inv
 * (QUICK_MOVE, tối đa stacks-per-tick) → SUBMIT_CLICK click nút submit →
 * VERIFY_CLICK kiểm tra → SUBMIT_CLOSE_1/SUBMIT_CLOSE_FINAL đóng GUI →
 * LOOP_BACK lặp nếu continuous, ngược lại đếm loop-count lần. Thất bại
 * (không item / click 3 lần / GUI không đóng 40 lần) → chat lỗi rồi tắt.
 */
public class AutoFillOrderModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgSpeed = settings.createGroup("Speed");
    private final SettingGroup sgSafety = settings.createGroup("Safety");

    /** fill-method — SHIFT_CLICK batch QUICK_MOVE hoặc PICKUP_ALL. */
    public final Setting<AutoFillMove> fillMethod = sgGeneral.add(new EnumSetting.Builder<AutoFillMove>()
        .name("fill-method")
        .description("SHIFT_CLICK: batch QUICK_MOVE (nhanh).\\nPICKUP_ALL: gom cursor rồi thả.")
        .defaultValue(AutoFillMove.SHIFT_CLICK)
        .build());

    /** target — target cho lệnh /order. */
    public final Setting<String> target = sgGeneral.add(new StringSetting.Builder()
        .name("target")
        .description("Target cho lệnh /order. VD 'sand' → /order sand")
        .defaultValue("sand")
        .build());

    /** items — item ID cần dò trong GUI và inv. */
    public final Setting<List<class_1792>> items = sgGeneral.add(new ItemListSetting.Builder()
        .name("items")
        .description("Item ID cần dò trong GUI và inv.")
        .defaultValue(List.of(class_1802.field_8858))
        .build());

    /** continuous — bật = chạy mãi. */
    public final Setting<Boolean> continuous = sgGeneral.add(new BoolSetting.Builder()
        .name("continuous")
        .description("Bật = chạy mãi.\\nTắt = dừng sau loop-count lần.")
        .defaultValue(true)
        .build());

    /** loop-count — số lần tối đa khi continuous OFF. */
    public final Setting<Integer> loopCount = sgGeneral.add(new IntSetting.Builder()
        .name("loop-count")
        .description("Số lần tối đa (1 - 1,000,000). Chỉ dùng khi continuous OFF.")
        .defaultValue(10)
        .range(1, 1000000)
        .sliderRange(1, 100)
        .noSlider()
        .visible(() -> !(Boolean) this.continuous.get())
        .build());

    /** delay — delay giữa các thao tác (ms). */
    public final Setting<Integer> delay = sgSpeed.add(new IntSetting.Builder()
        .name("delay")
        .description("Delay giữa các thao tác (ms).")
        .defaultValue(0)
        .range(0, 1000)
        .sliderRange(0, 100)
        .build());

    /** stacks-per-tick — số stack move mỗi tick. */
    public final Setting<Integer> stacksPerTick = sgSpeed.add(new IntSetting.Builder()
        .name("stacks-per-tick")
        .description("Số stack move mỗi tick.")
        .defaultValue(5)
        .range(1, 36)
        .sliderRange(1, 36)
        .build());

    /** turn-off-on-hurt — tắt khi bị đánh. */
    public final Setting<Boolean> turnOffOnHurt = sgSafety.add(new BoolSetting.Builder()
        .name("turn-off-on-hurt")
        .description("Tắt khi bị đánh.")
        .defaultValue(true)
        .build());

    /** turn-off-on-totem-pop — tắt khi vỡ Totem. */
    public final Setting<Boolean> turnOffOnTotemPop = sgSafety.add(new BoolSetting.Builder()
        .name("turn-off-on-totem-pop")
        .description("Tắt khi vỡ Totem.")
        .defaultValue(true)
        .build());

    /** Bước hiện tại của vòng điền đơn. */
    private FillOrderStep step;
    /** Bộ đếm delay giữa các thao tác (quy ra tick). */
    private int delayTimer;
    /** Số vòng /order đã hoàn tất. */
    private int loops;
    /** Slot item đang dò trong GUI. */
    private int foundSlot;
    /** Bộ đếm click submit thất bại (tối đa 3). */
    private int clickAttempts;
    /** Bộ đếm chờ GUI đóng (tối đa 40). */
    private int closeAttempts;
    /** Đã có totem ở offhand lần trước? */
    private boolean hadTotem;
    /** Có item hợp lệ lần trước? */
    private boolean hadItems;

    public AutoFillOrderModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-auto-fill-order", "Auto fill order: /order target → tìm item GUI → fill inv → submit.");
        this.step = FillOrderStep.SENDING_CMD;
        this.delayTimer = 0;
        this.loops = 0;
        this.foundSlot = -1;
        this.clickAttempts = 0;
        this.closeAttempts = 0;
        this.hadTotem = false;
        this.hadItems = false;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.step = FillOrderStep.SENDING_CMD;
        this.delayTimer = 0;
        this.loops = 0;
        this.foundSlot = -1;
        this.clickAttempts = 0;
        this.closeAttempts = 0;
        this.hadTotem = this.hasTotemInOffhand();
        this.hadItems = false;
    }

    @Override
    public void onDeactivate() {
        this.step = FillOrderStep.SENDING_CMD;
        if (this.mc.field_1724 != null) {
            if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                this.mc.field_1724.method_7346();
            }
        }
    }

    /** Gửi chat thông báo lỗi (c). */
    private void chatError(String message) {
        if (this.mc.field_1724 == null) {
            return;
        }
        this.mc.field_1724.method_7353(class_2561.method_43470("§c[hwelladdon] §6" + message), false);
    }

    /**
     * Delay giữa thao tác (a): max(delay / 50ms-per-tick, 1) tick.
     */
    private int delayTicks() {
        return Math.max(1, (Integer) this.delay.get() / 50);
    }

    /**
     * Tick Pre (u): guard hurt/totem-pop, theo step mà gửi lệnh, dò item,
     * fill inv, submit, verify và đóng GUI.
     */
    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 == null) return;
        if (this.mc.method_1562() == null) return;

        // Safety: bị đánh → tắt.
        if ((Boolean) this.turnOffOnHurt.get()) {
            if (this.mc.field_1724.field_6235 > 0) {
                this.toggle();
                return;
            }
        }

        // Safety: vỡ Totem → tắt.
        boolean hasTotem = this.hasTotemInOffhand();
        if ((Boolean) this.turnOffOnTotemPop.get()) {
            if (this.hadTotem && !hasTotem) {
                this.toggle();
                return;
            }
        }
        this.hadTotem = hasTotem;

        // Chưa hết delay giữa thao tác → chờ.
        if (this.delayTimer > 0) {
            this.delayTimer--;
            return;
        }
        this.delayTimer = this.delayTicks();

        switch (this.step) {
            case SENDING_CMD -> {
                // Đủ vòng khi continuous OFF → tắt.
                if (!(Boolean) this.continuous.get()) {
                    if (this.loops >= (Integer) this.loopCount.get()) {
                        this.toggle();
                        return;
                    }
                }

                // Gửi "order <target>" vào chat.
                this.mc.method_1562().method_45730("order " + (String) this.target.get());
                this.step = FillOrderStep.WAITING_GUI;
                this.foundSlot = -1;
                this.clickAttempts = 0;
                this.closeAttempts = 0;
            }
            case WAITING_GUI -> {
                // GUI đã mở → bắt đầu dò item.
                if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                    this.step = FillOrderStep.FINDING_TARGET;
                } else {
                    // Chưa mở: chờ thêm (GUI không bao giờ mở thì bỏ qua).
                    this.delayTimer = this.delayTicks() * 2;
                }
            }
            case FINDING_TARGET -> {
                class_1703 screenHandler = this.mc.field_1724.field_7512;
                int slot = this.findItemSlot(screenHandler);
                if (slot == -1) {
                    // Không có item trong order → lỗi + tắt.
                    this.chatError("không có item trong order");
                    this.toggle();
                    return;
                }
                this.foundSlot = slot;
                this.step = FillOrderStep.FILLING;
            }
            case FILLING -> {
                class_1703 screenHandler = this.mc.field_1724.field_7512;
                int moved = this.fillBatch(screenHandler);
                if (moved == 0) {
                    // Hết item để chuyển → submit.
                    this.step = FillOrderStep.SUBMIT_CLICK;
                    this.clickAttempts = 0;
                }
                // Còn item: mỗi tick fill tiếp batch mới.
            }
            case SUBMIT_CLICK -> {
                // Click nút submit trong GUI (slot submit cố định server).
                class_1703 screenHandler = this.mc.field_1724.field_7512;
                int slot = this.findItemSlot(screenHandler);
                if (slot == -1) {
                    slot = this.foundSlot;
                }
                this.mc.field_1761.method_2906(screenHandler.field_7763, slot, 0, class_1713.field_7794, this.mc.field_1724);
                this.clickAttempts++;
                this.step = FillOrderStep.VERIFY_CLICK;
            }
            case VERIFY_CLICK -> {
                // Kiểm tra: item đã hết khỏi GUI → chuyển sang đóng;
                // thất bại quá 3 lần → lỗi + tắt.
                class_1703 screenHandler = this.mc.field_1724.field_7512;
                int slot = this.findItemSlot(screenHandler);
                if (slot == -1) {
                    this.step = FillOrderStep.SUBMIT_CLOSE_1;
                    this.closeAttempts = 0;
                } else {
                    this.chatError("click item thất bại sau 3 lần");
                    this.toggle();
                    return;
                }
            }
            case SUBMIT_CLOSE_1 -> {
                // Bước đóng 1: GUI còn mở thì chờ, tối đa 40 lần.
                if (this.mc.field_1724.field_7512 == this.mc.field_1724.field_7498) {
                    // Đã đóng → hoàn tất vòng.
                    this.step = FillOrderStep.LOOP_BACK;
                } else {
                    this.closeAttempts++;
                    if (this.closeAttempts > 40) {
                        this.chatError("GUI không đóng sau 40 lần");
                        this.toggle();
                        return;
                    }
                }
            }
            case SUBMIT_CLOSE_FINAL -> {
                // Đóng GUI lần cuối rồi lặp vòng.
                if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                    this.mc.field_1724.method_7346();
                }
                this.step = FillOrderStep.LOOP_BACK;
            }
            case LOOP_BACK -> {
                // Hoàn tất 1 vòng: đếm rồi lặp lại.
                this.loops++;
                this.step = FillOrderStep.SENDING_CMD;
            }
            default -> {
                // Bước lạ: reset.
                this.step = FillOrderStep.SENDING_CMD;
            }
        }
    }

    /**
     * Dò slot item hợp lệ trong GUI (f): slot đầu có item khớp list items.
     */
    private int findItemSlot(class_1703 screenHandler) {
        for (int slot = 0; slot < screenHandler.field_7761.size(); slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (!stack.method_7960()) {
                if (this.isWantedItem(stack.method_7909())) {
                    return slot;
                }
            }
        }
        return -1;
    }

    /**
     * Đếm slot trống trong GUI (i): dùng để biết còn chuyển được bao nhiêu.
     */
    private int countEmptySlots(class_1703 screenHandler) {
        int count = 0;
        for (int slot = 0; slot < screenHandler.field_7761.size(); slot++) {
            if (screenHandler.method_7611(slot).method_7677().method_7960()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Fill batch vào inv (j): duyệt slot GUI, click QUICK_MOVE từng stack
     * item hợp lệ, tối đa stacks-per-tick; trả số stack đã move.
     */
    private int fillBatch(class_1703 screenHandler) {
        int limit = (Integer) this.stacksPerTick.get();
        int moved = 0;
        for (int slot = 0; slot < screenHandler.field_7761.size() && moved < limit; slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (stack.method_7960()) {
                continue;
            }
            if (!this.isWantedItem(stack.method_7909())) {
                continue;
            }
            // QUICK_MOVE: chuyển stack sang inv người chơi.
            this.mc.field_1761.method_2906(screenHandler.field_7763, slot, 1, class_1713.field_7794, this.mc.field_1724);
            moved++;
        }
        return moved;
    }

    /** Item có nằm trong list items không (r). */
    private boolean isWantedItem(class_1792 item) {
        return ((List<class_1792>) this.items.get()).contains(item);
    }

    /** Offhand đang cầm Totem? (l) — dùng cho turn-off-on-totem-pop. */
    private boolean hasTotemInOffhand() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        return this.mc.field_1724.method_6079().method_31574(class_1802.field_8288);
    }

    /** Trong hotbar còn item hợp lệ? (k) — vòng lặp có tiếp được không. */
    private boolean hasWantedItemInHotbar() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        for (int slot = 0; slot < 9; slot++) {
            class_1799 stack = this.mc.field_1724.method_31548().method_5438(slot);
            if (!stack.method_7960() && this.isWantedItem(stack.method_7909())) {
                return true;
            }
        }
        return false;
    }
}
