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
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2868;
import net.minecraft.class_2886;

/**
 * hwell-exp-anticrash — "Ném EXP siêu nhanh, tự dò hotbar và chống crash."
 *
 * Khi giữ trigger-key: dò hotbar tìm slot chứa bình EXP (field_8287),
 * đổi sang slot đó (silent qua packet nếu bật), rồi quăng `amount` lần
 * ItemInputC2S kèm PlayerInteractItemC2S. Slot gốc được trả lại sau.
 */
public class ExpAnticrashModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** trigger-key — phím tắt để ném EXP. */
    private final Setting<Keybind> triggerKey = sgGeneral.add(new KeybindSetting.Builder()
        .name("trigger-key")
        .description("Phím tắt để ném EXP.")
        .defaultValue(Keybind.none())
        .build());

    /** amount — số lượng bình EXP ném mỗi lần (1-15). */
    private final Setting<Integer> amount = sgGeneral.add(new IntSetting.Builder()
        .name("amount")
        .description("Số lượng bình EXP ném mỗi lần (1-15).")
        .defaultValue(1)
        .range(1, 15)
        .noSlider()
        .build());

    /** delay — độ trễ giữa các lần ném (ms) 0-100. */
    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Độ trễ giữa các lần ném (ms) từ 0-100.")
        .defaultValue(0)
        .range(0, 100)
        .noSlider()
        .build());

    /** silent-swap — giữ nguyên slot trên màn hình. */
    private final Setting<Boolean> silentSwap = sgGeneral.add(new BoolSetting.Builder()
        .name("silent-swap")
        .description("Giữ nguyên slot trên màn hình (không bị đổi qua lại).")
        .defaultValue(true)
        .build());

    /** Thời điểm (ms) của lần ném gần nhất. */
    private long lastThrowTime = 0L;

    public ExpAnticrashModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-exp-anticrash", "Ném EXP siêu nhanh, tự dò hotbar và chống crash.");
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.lastThrowTime = 0L;
    }

    @Override
    public String getInfoString() {
        return String.valueOf(this.amount.get()) + "x";
    }

    /** Mỗi tick Post: guard, kiểm tra phím + delay rồi quăng EXP. */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 == null) return;
        if (this.mc.field_1687 == null) return;

        // Phím phải được set và đang giữ.
        Keybind key = (Keybind) this.triggerKey.get();
        if (!key.isSet()) return;
        if (!key.isPressed()) return;

        // Chưa đủ delay (ms) giữa các lần ném thì bỏ tick này.
        long now = System.currentTimeMillis();
        if (now - this.lastThrowTime < (long) (Integer) this.delay.get()) {
            return;
        }

        // Tay phải cầm bình EXP mới ném được (method_6047 mainHandStack).
        if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8287)) {
            throwExperience(now);
        } else {
            // Không cầm EXP: dò hotbar, đổi sang slot có EXP rồi ném.
            findExpSlotAndThrow(now);
        }
    }

    /** Đang cầm EXP: quăng amount lần bằng packet ItemInputC2S. */
    private void throwExperience(long now) {
        int thrown = 0;
        int slot = this.mc.field_1724.method_31548().method_67532();

        while (thrown < (Integer) this.amount.get()) {
            // Gói ItemInputC2S: dùng item trong tay với yaw/pitch hiện tại.
            this.mc.method_1562().method_52787(
                new class_2886(
                    class_1268.field_5808,
                    1, // số lượng item tiêu hao: 1 bình
                    this.mc.field_1724.method_36454(),
                    this.mc.field_1724.method_36455()
                )
            );
            this.mc.field_1724.method_6104(class_1268.field_5808);
            thrown++;
        }

        // Silent-swap: trả về slot ban đầu bằng packet UpdateSelectedSlot.
        if ((Boolean) this.silentSwap.get()) {
            this.mc.field_1724.method_31548().method_61496(slot);
            if (this.mc.method_1562() != null) {
                this.mc.method_1562().method_52787(new class_2868(slot));
            }
        }
        this.lastThrowTime = now;
    }

    /** Không cầm EXP: dò hotbar tìm slot chứa EXP, đổi rồi ném. */
    private void findExpSlotAndThrow(long now) {
        int firstSlot = -1; // slot chứa bình EXP đầu tiên
        int currentSlot = this.mc.field_1724.method_31548().method_67532();
        int hotbarSize = 9;

        for (int i = 0; i < hotbarSize; i++) {
            if (this.mc.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8287)) {
                firstSlot = i;
                break;
            }
        }

        if (firstSlot == -1) {
            // Hết EXP trong hotbar: reset thời gian chờ đợt sau.
            this.lastThrowTime = now;
            return;
        }

        if (firstSlot == currentSlot) {
            // Đang đúng slot EXP nhưng không nhận diện được: ném luôn.
            throwExperience(now);
            return;
        }

        // Đổi sang slot EXP (giữ slot cũ để trả lại).
        this.mc.field_1724.method_31548().method_61496(firstSlot);
        if (this.mc.method_1562() != null) {
            this.mc.method_1562().method_52787(new class_2868(firstSlot));
        }

        // Ném số lần amount.
        int thrown = 0;
        while (thrown < (Integer) this.amount.get()) {
            this.mc.method_1562().method_52787(
                new class_2886(
                    class_1268.field_5808,
                    1,
                    this.mc.field_1724.method_36454(),
                    this.mc.field_1724.method_36455()
                )
            );
            this.mc.field_1724.method_6104(class_1268.field_5808);
            thrown++;
        }

        // Trả về slot ban đầu (chống "crash" giao diện nhấp nháy).
        if ((Boolean) this.silentSwap.get()) {
            this.mc.field_1724.method_31548().method_61496(currentSlot);
            if (this.mc.method_1562() != null) {
                this.mc.method_1562().method_52787(new class_2868(currentSlot));
            }
        }
        this.lastThrowTime = now;
    }
}
