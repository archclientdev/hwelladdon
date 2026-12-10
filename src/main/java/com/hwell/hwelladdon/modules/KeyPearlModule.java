package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2868;

/**
 * key-pearl — "Ấn phím trigger để ném Ender Pearl (silent switch tức thì)."
 *
 * State machine (PearlMode): IDLE chờ phím → SWAP_THROW đổi slot sang ô
 * pearl → THROW dùng item (method_2919) → SWAP_BACK trả slot cũ → FINISH.
 * silent-switch: đổi slot bằng packet class_2868 (không hiện trên màn hình).
 */
public class KeyPearlModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** trigger-key — phím để ném pearl (không dùng keybind toggle của Meteor). */
    private final Setting<Keybind> triggerKey = sgGeneral.add(new KeybindSetting.Builder()
        .name("trigger-key")
        .description("Phím để ném pearl (không dùng keybind toggle của Meteor).")
        .defaultValue(Keybind.none())
        .build());

    /** pearl-slot — slot hotbar chứa Ender Pearl (1-9). */
    private final Setting<Integer> pearlSlot = sgGeneral.add(new IntSetting.Builder()
        .name("pearl-slot")
        .description("Slot hotbar chứa Ender Pearl (1-9).")
        .defaultValue(1)
        .range(1, 9)
        .sliderRange(1, 9)
        .build());

    /** silent-switch — đổi slot bằng packet, không hiện trên màn hình. */
    private final Setting<Boolean> silentSwitch = sgGeneral.add(new BoolSetting.Builder()
        .name("silent-switch")
        .description("Đổi slot bằng packet, không hiện trên màn hình.")
        .defaultValue(true)
        .build());

    /** swap-back — quay lại slot ban đầu sau khi ném. */
    private final Setting<Boolean> swapBack = sgGeneral.add(new BoolSetting.Builder()
        .name("swap-back")
        .description("Quay lại slot ban đầu sau khi ném.")
        .defaultValue(true)
        .build());

    /** Trạng thái state machine hiện tại. */
    private PearlMode state = PearlMode.IDLE;
    /** Bộ đếm tick của từng phase. */
    private int ticks;
    /** Slot ban đầu trước khi đổi sang pearl. */
    private int prevSlot = -1;
    /** Kích hoạt phím trigger tick này? (chống double-fire) */
    private boolean keyPressed;

    public KeyPearlModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "key-pearl", "Ấn phím trigger để ném Ender Pearl (silent switch tức thì).");
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.state = PearlMode.IDLE;
        this.ticks = 0;
        this.prevSlot = -1;
        this.keyPressed = false;
    }

    @Override
    public void onDeactivate() {
        this.state = PearlMode.IDLE;
        this.ticks = 0;
        this.prevSlot = -1;
        this.keyPressed = false;
    }

    /** Mỗi tick Post: guard chain, bắt trigger-key, chạy state machine. */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 != null) {
            // interactionManager sẵn sàng — tiếp tục.
        } else {
            return;
        }
        if (this.mc.field_1687 == null) return;

        if (this.state == PearlMode.IDLE) {
            // Chỉ đọc phím khi IDLE, tránh kích hoạt lặp.
            Keybind keybind = (Keybind) this.triggerKey.get();
            if (keybind == null || !keybind.isSet() || !keybind.isPressed()) {
                this.keyPressed = false;
                return;
            }

            int slot = (Integer) this.pearlSlot.get() - 1;
            // Kiểm tra slot có thực sự chứa Ender Pearl không.
            if (this.mc.field_1724.method_31548().method_5438(slot).method_7909()
                != class_1802.field_8634) {
                // Không có pearl: báo lỗi rồi chờ phím kế tiếp.
                String slotNo = String.valueOf(this.pearlSlot.get());
                this.info("Không có Ender Pearl ở slot " + slotNo + ".", new Object[0]);
                this.keyPressed = false;
                return;
            }

            // Bắt đầu: lưu slot cũ, đổi sang pearl và ném ngay.
            this.prevSlot = this.mc.field_1724.method_31548().method_67532();
            this.state = PearlMode.SWAP_THROW;
            this.ticks = 0;
            this.keyPressed = true;
        }

        if (this.ticks > 0) {
            // Chờ phase hiện tại đủ tick.
            this.ticks--;
            return;
        }

        // Vòng state machine: mỗi case làm 1 việc rồi thoát.
        switch (this.state) {
            case SWAP_THROW -> {
                // Đổi sang slot pearl (silent qua packet) rồi dùng pearl.
                int pearlSlotIdx = (Integer) this.pearlSlot.get() - 1;
                if ((Boolean) this.silentSwitch.get()) {
                    if (this.mc.method_1562() != null) {
                        this.mc.method_1562().method_52787(new class_2868(pearlSlotIdx));
                    } else {
                        InvUtils.swap(pearlSlotIdx, true);
                    }
                } else {
                    // Đổi slot hiện thực: đổi, dùng, trả slot.
                    int currentSlot = this.mc.field_1724.method_31548().method_67532();
                    this.mc.field_1724.method_31548().method_61496(pearlSlotIdx);
                    this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
                    this.mc.field_1724.method_31548().method_61496(currentSlot);
                }
                // Dùng pearl (right-click).
                this.mc.field_1724.method_6104(class_1268.field_5808);
                this.state = PearlMode.SWAP_BACK;
                this.ticks = 1; // chờ 1 tick trước khi trả slot
            }
            case SWAP_BACK -> {
                // Trả về slot ban đầu nếu swap-back bật.
                if (this.prevSlot != -1) {
                    if ((Boolean) this.swapBack.get()) {
                        if ((Boolean) this.silentSwitch.get()) {
                            if (this.mc.method_1562() != null) {
                                this.mc.method_1562().method_52787(new class_2868(this.prevSlot));
                            } else {
                                InvUtils.swap(this.prevSlot, true);
                            }
                        } else {
                            this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
                            InvUtils.swap(this.prevSlot, true);
                        }
                    }
                }
                this.state = PearlMode.FINISH;
                this.ticks = 1;
            }
            case FINISH -> {
                // Xong: reset toàn bộ về IDLE chờ phím kế tiếp.
                this.state = PearlMode.IDLE;
                this.ticks = 0;
                this.prevSlot = -1;
                this.keyPressed = false;
            }
            default -> {
                // IDLE (hoặc trạng thái lạ): không làm gì.
            }
        }
    }
}
