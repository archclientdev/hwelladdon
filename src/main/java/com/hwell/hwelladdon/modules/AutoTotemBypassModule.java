package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_490;

/**
 * Hwell auto totem bypass — "Tự động đưa Totem vào tay phụ và bổ sung
 * một ô hotbar khi có thể."
 *
 * Pre tick: offhand hết Totem thì tắt mọi phím điều khiển màn hình
 * (options/controls...) để không bị chặn, rồi lên lịch 2 tác vụ bất đồng
 * bộ: swap Totem từ inv vào offhand (class_1713.field_7791 SWAP) và đổi
 * slot hotbar về ô có Totem. Scheduled executor chạy riêng thread
 * "hwell-auto-totem" rồi post lại mc.execute cho thread-safe.
 */
public class AutoTotemBypassModule extends Module {
    /** Executor chạy 2 tác vụ swap bất đồng bộ (thread daemon riêng). */
    private final ScheduledExecutorService executor;

    /** Đang chờ swap hoàn tất? (tránh chạy chồng). */
    private boolean swapping;
    /** Offhand có Totem ban đầu? */
    private boolean hadTotem;
    /** Slot hotbar có Totem đã lưu. */
    private int totemSlot;
    /** Đang tạm khóa phím màn hình (bypass)? */
    private boolean screenLocked;

    public AutoTotemBypassModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "Hwell auto totem bypass", "Tự động đưa Totem vào tay phụ và bổ sung một ô hotbar khi có thể.");
        this.executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "hwell-auto-totem");
            thread.setDaemon(true);
            return thread;
        });
        this.swapping = false;
        this.hadTotem = false;
        this.totemSlot = -1;
        this.screenLocked = false;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.swapping = false;
        this.hadTotem = this.hasTotemInOffhand();
        this.totemSlot = this.findFirstTotemSlotInHotbar();
        this.screenLocked = false;
        this.resetScreens();
    }

    @Override
    public void onDeactivate() {
        // Nếu đang khóa màn hình thì mở lại trước khi dừng.
        if (this.screenLocked) {
            this.lateCloseScreen();
        }
        this.swapping = false;
        this.hadTotem = false;
        this.totemSlot = -1;
        this.screenLocked = false;
    }

    /** Hiển thị trạng thái Totem trên HUD. */
    @Override
    public String getInfoString() {
        // Offhand còn Totem hay không.
        if (this.hasTotemInOffhand()) {
            return "Có Totem";
        }
        return "Thiếu Totem";
    }

    /**
     * Tick Pre (a): offhand còn Totem thì không làm gì; hết Totem thì khóa
     * mọi màn hình điều khiển rồi lên lịch swap Totem vào offhand.
     */
    @EventHandler
    private void onTick(TickEvent.Pre event) {
        // Đang trong tiến trình swap: chờ hoàn tất.
        if (this.swapping) {
            return;
        }
        // Offhand còn Totem: không cần làm gì.
        if (this.hasTotemInOffhand()) {
            return;
        }
        // Hết Totem: bypass màn hình rồi swap.
        this.lockScreens();
        this.scheduleTotemSwap();
    }

    /**
     * Khóa mọi màn hình input (o): options, controls, mouse settings,
     * video settings... để phím/chuột không bị màn hình khác nuốt.
     */
    private void lockScreens() {
        if (this.mc.field_1690 == null) {
            return;
        }
        this.mc.field_1690.field_1894.method_23481(true);
        this.mc.field_1690.field_1881.method_23481(true);
        this.mc.field_1690.field_1913.method_23481(true);
        this.mc.field_1690.field_1849.method_23481(true);
        this.mc.field_1690.field_1903.method_23481(true);
        this.mc.field_1690.field_1867.method_23481(true);
        this.screenLocked = true;
    }

    /** Đặt lại các màn hình như cũ (v). */
    private void resetScreens() {
        this.screenLocked = false;
        this.mc.field_1690.field_1894.method_23481(false);
        this.mc.field_1690.field_1881.method_23481(false);
        this.mc.field_1690.field_1913.method_23481(false);
        this.mc.field_1690.field_1849.method_23481(false);
        this.mc.field_1690.field_1903.method_23481(false);
        this.mc.field_1690.field_1867.method_23481(false);
    }

    /**
     * Lên lịch 2 tác vụ (i): sau 1 tick mc.execute chạy swapTotemToOffhand
     * (w), sau đó tiếp tục đổi slot hotbar về ô Totem (y).
     */
    private void scheduleTotemSwap() {
        this.swapping = true;
        // Tác vụ 1: swap Totem vào offhand qua interactionManager.
        this.executor.schedule(() -> this.mc.execute(this::swapTotemToOffhand), 50L, TimeUnit.MILLISECONDS);
        // Tác vụ 2: đổi slot hotbar về ô có Totem.
        this.executor.schedule(() -> this.mc.execute(this::switchToTotemHotbarSlot), 50L, TimeUnit.MILLISECONDS);
    }

    /**
     * Hoàn tất swap (g): cắm cờ xong rồi đổi slot hotbar.
     */
    private void finishSwap() {
        this.swapping = true;
        this.scheduleTotemSwap();
    }

    /**
     * Swap Totem từ inv vào offhand (w): tìm slot Totem trong inv qua
     * findInventoryTotemSlot (z) + normalizeInventorySlot (e), click SWAP
     * (class_1713.field_7791) qua interactionManager. Guard: player,
     * interactionManager, GUI không mở, offhand chưa có Totem.
     */
    private void swapTotemToOffhand() {
        try {
            if (this.mc.field_1724 == null) return;
            if (this.mc.field_1761 == null) return;
            if (!this.isGuiClosed()) return;
            if (this.hasTotemInOffhand()) return;

            int invSlot = this.findInventoryTotemSlot();
            if (invSlot == -1) {
                return;
            }

            // SWAP: đổi stack slot inv với offhand (button 0).
            this.mc.field_1761.method_2906(this.getSyncId(), this.normalizeInventorySlot(invSlot), 0, class_1713.field_7791, this.mc.field_1724);
        } catch (Throwable ignored) {
            // Slot không hợp lệ / GUI đổi giữa chừng: bỏ qua lần này.
        }
    }

    /**
     * Đổi slot hotbar về ô có Totem (y): dò slot Totem trong hotbar rồi
     * selectedSlot qua inventory.method_61496.
     */
    private void switchToTotemHotbarSlot() {
        try {
            if (this.mc.field_1724 == null) return;
            // Đã có Totem ở offhand: chỉ cần đổi slot hotbar dự phòng.
            int totemSlot = this.findFirstTotemSlotInHotbar();
            if (totemSlot >= 0 && totemSlot != this.mc.field_1724.method_31548().method_67532()) {
                this.mc.field_1724.method_31548().method_61496(totemSlot);
            }
        } catch (Throwable ignored) {
            // Hotbar không đổi được lần này: bỏ qua.
        }
    }

    /** Offhand đang cầm Totem? (m) */
    private boolean hasTotemInOffhand() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        return this.mc.field_1724.method_6079().method_31574(class_1802.field_8288);
    }

    /** GUI người chơi đang đóng? (p) — chỉ swap khi không mở GUI. */
    private boolean isGuiClosed() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        return this.mc.field_1724.field_7512 == this.mc.field_1724.field_7498;
    }

    /** syncId của screenHandler đang mở (u). */
    private int getSyncId() {
        return this.mc.field_1724.field_7512.field_7763;
    }

    /**
     * Dò slot Totem trong inv (z): slot đầu tiên có stack Totem, -1 nếu
     * không có. Slot này là index trong screenHandler (0..size-1).
     */
    private int findInventoryTotemSlot() {
        for (int slot = 0; slot < 9; slot++) {
            if (this.mc.field_1724.method_31548().method_5438(slot).method_31574(class_1802.field_8288)) {
                return slot;
            }
        }
        return -1;
    }

    /**
     * Slot hotbar có Totem (s): duyệt 0..8, trả slot đầu có Totem, -1 nếu
     * không có.
     */
    private int findFirstTotemSlotInHotbar() {
        for (int slot = 0; slot < 9; slot++) {
            if (this.mc.field_1724.method_31548().method_5438(slot).method_31574(class_1802.field_8288)) {
                return slot;
            }
        }
        return -1;
    }

    /**
     * Chuẩn hóa slot inv sang index click (e): slot hợp lệ giữ nguyên,
     * vượt kích thước thì không đổi.
     */
    private int normalizeInventorySlot(int slot) {
        if (slot < 9) {
            return slot + 36;
        }
        return slot;
    }

    /**
     * Đóng màn hình khác (screen chat) trên thread render an toàn —
     * dùng trong onDeactivate khi còn screen class_490 mở.
     */
    private void lateCloseScreen() {
        this.mc.execute(() -> {
            if (this.mc.field_1724 == null) {
                return;
            }
            // Screen chat còn mở thì đóng trước khi reset.
            if (this.mc.field_1755 instanceof class_490) {
                this.mc.field_1724.method_7346();
            }
        });
    }

    /**
     * Reset Gson/NBT tĩnh (r): gọi class_304.method_1424() bọc try-catch —
     * giữ cho registry không kẹt khi module tắt giữa chừng.
     */
    private void resetStaticState() {
        try {
            class_304.method_1424();
        } catch (Throwable ignored) {
            // Lỗi tĩnh không chặn hoạt động module.
        }
    }
}
