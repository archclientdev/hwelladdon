package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

import java.util.ArrayList;
import java.util.List;

/**
 * hwell-drop-inv — "Tự động vứt item được chọn ra ngoài."
 *
 * Mỗi tick: nếu không bật never-turn-off và người chơi bị mất máu
 * (field_6235 > 0) thì tự tắt module. Sau đó theo drop-delay, vứt item
 * theo drop-mode: THROW_ALL quăng từng stack qua interactionManager
 * (method_2906 với ClickType.THROW), PICKUP_ALL gom vào cursor rồi thả.
 */
public class DropInvModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgSafety = settings.createGroup("Safety");

    /** drop-mode — cách vứt. */
    public final Setting<DropMode> dropMode = sgGeneral.add(new EnumSetting.Builder<DropMode>()
        .name("drop-mode")
        .description("THROW_ALL: Ném nhiều stack cùng lúc (khuyên dùng).\\")
        .defaultValue(DropMode.THROW_ALL)
        .build());

    /** items — danh sách item cần vứt. */
    public final Setting<List<class_1792>> items = sgGeneral.add(new ItemListSetting.Builder()
        .name("items")
        .description("Danh sách item cần vứt ra ngoài.")
        .defaultValue(List.of(class_1802.field_8831))
        .build());

    /** items-per-tick — số slot vứt mỗi tick. */
    public final Setting<Integer> itemsPerTick = sgGeneral.add(new IntSetting.Builder()
        .name("items-per-tick")
        .description("Số slot vứt mỗi tick (Chỉ dùng cho THROW_ALL). Để 5-10 để tránh bị kick.")
        .defaultValue(5)
        .range(1, 36)
        .sliderRange(1, 10)
        .build());

    /** never-turn-off — không bao giờ tự tắt. */
    public final Setting<Boolean> neverTurnOff = sgGeneral.add(new BoolSetting.Builder()
        .name("never-turn-off")
        .description("Không bao giờ tự tắt (chạy ngầm mãi mãi, có item là vứt).")
        .defaultValue(false)
        .build());

    /** drop-delay — tick chờ giữa các đợt vứt. */
    public final Setting<Integer> dropDelay = sgGeneral.add(new IntSetting.Builder()
        .name("drop-delay")
        .description("Tick chờ giữa các đợt vứt.")
        .defaultValue(1)
        .range(0, 40)
        .sliderRange(0, 20)
        .build());

    /** turn-off-on-hurt — tự tắt khi bị đánh (nhóm Safety). */
    public final Setting<Boolean> turnOffOnHurt = sgSafety.add(new BoolSetting.Builder()
        .name("turn-off-on-hurt")
        .description("Tự động tắt khi bị đánh (không áp dụng nếu Never Turn Off đang bật).")
        .defaultValue(true)
        .build());

    /** Bộ đếm tick chờ giữa các đợt vứt. */
    private int dropTimer;

    public DropInvModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-drop-inv", "Tự động vứt item được chọn ra ngoài.");
        this.dropTimer = 0;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.dropTimer = 0;
    }

    @Override
    public String getInfoString() {
        return this.dropMode.get() == DropMode.THROW_ALL ? "Fast Drop" : "Pickup Drop";
    }

    /** Mỗi tick Pre: guard chain rồi vứt item theo mode. */
    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 == null) return;

        // turn-off-on-hurt: bị đánh (máu/hurt time > 0) thì tắt module,
        // trừ khi never-turn-off đang bật.
        if ((Boolean) this.turnOffOnHurt.get()) {
            if (!(Boolean) this.neverTurnOff.get()) {
                if (this.mc.field_1724.field_6235 > 0) {
                    this.toggle();
                    return;
                }
            }
        }

        // Còn tick chờ thì giảm dần và chờ đợt kế tiếp.
        if (this.dropTimer > 0) {
            this.dropTimer--;
            return;
        }
        this.dropTimer = (Integer) this.dropDelay.get();

        // Chỉ làm việc khi đang mở inventory (screenHandler là inventory).
        class_1703 screenHandler = this.mc.field_1724.field_7512;
        if (screenHandler.method_34255().method_7960()) {
            // Cursor rỗng mới vứt được.
            return;
        }

        List<Integer> slots = findDropSlots(screenHandler);
        if (slots.isEmpty()) {
            return;
        }

        if (this.dropMode.get() == DropMode.THROW_ALL) {
            throwAll(screenHandler, slots);
        } else {
            pickupAll(screenHandler, slots);
        }
    }

    /**
     * Quét screenHandler trả về danh sách slot chứa item thuộc whitelist.
     * Với player inventory (field_7498) quét từ slot 9 (bỏ hotbar 0-8),
     * ngược lại quét toàn bộ (slot 0 đến hết).
     */
    private List<Integer> findDropSlots(class_1703 screenHandler) {
        List<Integer> result = new ArrayList<>();
        int start;
        int end;
        if (screenHandler == this.mc.field_1724.field_7498) {
            // PlayerScreenHandler: bỏ qua hotbar, bắt đầu từ slot 9.
            start = 9;
            end = screenHandler.field_7761.size();
        } else {
            start = 0;
            end = screenHandler.field_7761.size();
        }

        for (int slot = start; slot < end; slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (stack.method_7960()) {
                // Slot trống.
                continue;
            }
            if (((List<class_1792>) this.items.get()).contains(stack.method_7909())) {
                result.add(slot);
            }
        }
        return result;
    }

    /**
     * THROW_ALL: quăng tối đa items-per-tick stack ra ngoài bằng
     * interactionManager.method_2906 (ClickType.THROW) — quăng cả stack.
     */
    private void throwAll(class_1703 screenHandler, List<Integer> slots) {
        int thrown = 0;
        for (int slot : slots) {
            if (thrown >= (Integer) this.itemsPerTick.get()) {
                break;
            }
            // Chỉ quăng khi cursor vẫn trống (tránh lệch trạng thái GUI).
            if (!screenHandler.method_34255().method_7960()) {
                return;
            }
            this.mc.field_1761.method_2906(
                screenHandler.field_7763,
                slot,
                1, // THROW: quăng nguyên stack (chuột phải thả cả đống)
                class_1713.field_7795,
                this.mc.field_1724
            );
            thrown++;
        }
    }

    /**
     * PICKUP_ALL: gom từng loại item vào cursor (double-click PICKUP) rồi
     * thả cả cursor ra ngoài (THROW với button 0 — click chuột trái).
     */
    private void pickupAll(class_1703 screenHandler, List<Integer> slots) {
        for (int slot : slots) {
            if (!screenHandler.method_34255().method_7960()) {
                // Cursor đang giữ item: thả cursor ra ngoài trước.
                this.mc.field_1761.method_2906(
                    screenHandler.field_7763,
                    -999, // thả ngoài cửa sổ: slot ngoài màn hình
                    0,    // chuột trái
                    class_1713.field_7790, // PICKUP: thả stack đang cầm
                    this.mc.field_1724
                );
                this.dropTimer = (Integer) this.dropDelay.get();
                return;
            }
            // Nhặt stack đầu tiên vào cursor.
            this.mc.field_1761.method_2906(
                screenHandler.field_7763,
                slot,
                0,
                class_1713.field_7793, // PICKUP
                this.mc.field_1724
            );
            this.dropTimer = 0; // tick sau gom tiếp / thả.
            return;
        }
    }
}
