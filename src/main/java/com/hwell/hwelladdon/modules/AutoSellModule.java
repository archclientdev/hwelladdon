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

/**
 * hwell-auto-sell — "Auto sell (SHIFT_CLICK batch hoặc PICKUP_ALL như
 * shift+double-click)."
 *
 * Vòng bán: gõ sell-command (/sell) → chờ open-delay cho GUI mở → theo
 * sell-method mà SHIFT_CLICK batch (QUICK_MOVE từng stack, giới hạn
 * stacks-per-tick) hoặc PICKUP_ALL (click pickup-all-button để gom stack
 * cùng loại vào cursor, chờ pickup-all-sync-ticks, click thả). Sau đó
 * CLOSING đóng GUI; continuous chạy mãi, ngược lại đếm loop-count lần.
 * Safety: turn-off-on-hurt / turn-off-on-totem-pop / turn-off-no-item.
 */
public class AutoSellModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgSafety = settings.createGroup("Safety");

    /** sell-method — SHIFT_CLICK batch QUICK_MOVE hoặc PICKUP_ALL. */
    public final Setting<AutoSellMove> sellMethod = sgGeneral.add(new EnumSetting.Builder<AutoSellMove>()
        .name("sell-method")
        .description("SHIFT_CLICK: batch QUICK_MOVE (như Glazed).\\nPICKUP_ALL: gom hết vào cursor rồi thả (double-click).")
        .defaultValue(AutoSellMove.SHIFT_CLICK)
        .build());

    /** mode — Whitelist chỉ bán item trong list, Blacklist bán phần còn lại. */
    public final Setting<DropFilter> mode = sgGeneral.add(new EnumSetting.Builder<DropFilter>()
        .name("mode")
        .description("Whitelist: chỉ bán item trong list.\\nBlacklist: bán mọi thứ trừ item trong list.")
        .defaultValue(DropFilter.Whitelist)
        .build());

    /** items — danh sách item cần bán (hoặc cấm bán nếu Blacklist). */
    public final Setting<List<class_1792>> items = sgGeneral.add(new ItemListSetting.Builder()
        .name("items")
        .description("Danh sách item cần bán (hoặc cấm bán nếu Blacklist).")
        .defaultValue(List.of(class_1802.field_8831))
        .build());

    /** stacks-per-tick — số stack xử lý mỗi tick. */
    public final Setting<Integer> stacksPerTick = sgGeneral.add(new IntSetting.Builder()
        .name("stacks-per-tick")
        .description("Số stack xử lý mỗi tick.\\n36 = bán cả inv trong 1 tick (như Glazed).\\n5-10 = an toàn hơn.")
        .defaultValue(5)
        .range(1, 36)
        .sliderRange(1, 36)
        .build());

    /** delay — ticks giữa các batch. */
    public final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Ticks giữa các batch. 0 = bán liên tục.")
        .defaultValue(0)
        .range(0, 40)
        .sliderRange(0, 40)
        .build());

    /** open-delay — ticks chờ GUI mở sau khi gõ /sell. */
    public final Setting<Integer> openDelay = sgGeneral.add(new IntSetting.Builder()
        .name("open-delay")
        .description("Ticks chờ GUI mở sau khi gõ /sell.")
        .defaultValue(5)
        .range(1, 40)
        .sliderRange(1, 40)
        .build());

    /** pickup-all-button — button cho PICKUP_ALL (vanilla = 0). */
    public final Setting<Integer> pickupAllButton = sgGeneral.add(new IntSetting.Builder()
        .name("pickup-all-button")
        .description("Button cho PICKUP_ALL. Vanilla=0. Server custom có thể cần 1, 9...")
        .defaultValue(0)
        .range(0, 9)
        .sliderRange(0, 9)
        .visible(() -> this.sellMethod.get() == AutoSellMove.PICKUP_ALL)
        .build());

    /** pickup-all-sync-ticks — tick chờ server sync cursor sau PICKUP_ALL. */
    public final Setting<Integer> pickupAllSyncTicks = sgGeneral.add(new IntSetting.Builder()
        .name("pickup-all-sync-ticks")
        .description("Tick chờ server sync cursor sau PICKUP_ALL (mạng lag → 3-5).")
        .defaultValue(2)
        .range(1, 5)
        .sliderRange(1, 5)
        .visible(() -> this.sellMethod.get() == AutoSellMove.PICKUP_ALL)
        .build());

    /** continuous — bật = chạy mãi. */
    public final Setting<Boolean> continuous = sgGeneral.add(new BoolSetting.Builder()
        .name("continuous")
        .description("Bật = chạy mãi (chỉ dừng khi hurt/totem/hết item/tắt tay).\\nTắt = chạy loop-count lần rồi dừng.")
        .defaultValue(true)
        .build());

    /** loop-count — số lần tối đa gõ /sell khi continuous OFF. */
    public final Setting<Integer> loopCount = sgGeneral.add(new IntSetting.Builder()
        .name("loop-count")
        .description("Số lần tối đa gõ /sell (dùng khi continuous OFF).")
        .defaultValue(3)
        .range(1, 100)
        .sliderRange(1, 100)
        .noSlider()
        .visible(() -> !(Boolean) this.continuous.get())
        .build());

    /** idle-delay — ticks chờ khi không còn item (continuous mode). */
    public final Setting<Integer> idleDelay = sgGeneral.add(new IntSetting.Builder()
        .name("idle-delay")
        .description("Ticks chờ khi không còn item (continuous mode).")
        .defaultValue(10)
        .range(1, 200)
        .sliderRange(1, 100)
        .visible(this.continuous::get)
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

    /** turn-off-no-item — tắt khi hết item (khi continuous OFF). */
    public final Setting<Boolean> turnOffNoItem = sgSafety.add(new BoolSetting.Builder()
        .name("turn-off-no-item")
        .description("Tắt khi hết item (khi continuous OFF).")
        .defaultValue(true)
        .visible(() -> !(Boolean) this.continuous.get())
        .build());

    /** sell-command — lệnh mở GUI bán. */
    public final Setting<String> sellCommand = sgSafety.add(new StringSetting.Builder()
        .name("sell-command")
        .description("Lệnh mở GUI bán.")
        .defaultValue("/sell")
        .build());

    /** Bước hiện tại của vòng bán. */
    private AutoSellState state;
    /** Bộ đếm tick chờ giữa các bước. */
    private int timer;
    /** Số vòng /sell đã gõ. */
    private int loops;
    /** Bộ đếm open-delay chờ GUI. */
    private int openTimer;
    /** Đã pop Totem lần trước? (chỉ tắt 1 lần). */
    private boolean totemPopped;
    /** Hết item lần trước? (đánh dấu vòng idle). */
    private boolean outOfItems;
    /** Tổng số stack đã bán vòng này. */
    private int soldStacks;

    public AutoSellModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-auto-sell", "Auto sell (SHIFT_CLICK batch hoặc PICKUP_ALL như shift+double-click).");
        this.state = AutoSellState.SENDING_CMD;
        this.timer = 0;
        this.loops = 0;
        this.openTimer = 0;
        this.totemPopped = false;
        this.outOfItems = false;
        this.soldStacks = 0;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.state = AutoSellState.SENDING_CMD;
        this.timer = 0;
        this.loops = 0;
        this.openTimer = 0;
        this.totemPopped = this.hasTotemInOffhand();
        this.outOfItems = this.hasSellableItem();
        this.soldStacks = 0;
    }

    @Override
    public void onDeactivate() {
        // Reset về bước đầu và đóng GUI nếu còn mở.
        this.state = AutoSellState.SENDING_CMD;
        if (this.mc.field_1724 != null) {
            if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                this.mc.field_1724.method_7346();
            }
        }
    }

    /**
     * Tick Pre: guard toàn cục (hurt/totem-pop), theo state mà gõ lệnh,
     * chờ GUI, bán từng batch, thả cursor và đóng GUI.
     */
    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 == null) return;

        // Safety: bị đánh → tắt module.
        if ((Boolean) this.turnOffOnHurt.get()) {
            if (this.mc.field_1724.field_6235 > 0) {
                this.toggle();
                return;
            }
        }

        // Safety: vỡ Totem (offhand có totem → không còn) → tắt module.
        boolean hasTotem = this.hasTotemInOffhand();
        if ((Boolean) this.turnOffOnTotemPop.get()) {
            if (this.totemPopped && !hasTotem) {
                this.toggle();
                return;
            }
        }
        this.totemPopped = hasTotem;

        // Đang chờ giữa các bước: giảm timer rồi thôi.
        if (this.timer > 0) {
            this.timer--;
            return;
        }

        // Không mở inventory thì quay lại bước gửi lệnh.
        class_1703 screenHandler = this.mc.field_1724.field_7512;
        if (screenHandler == this.mc.field_1724.field_7498) {
            // Chưa mở GUI: nếu đang giữa vòng bán thì gửi /sell lại.
            this.state = AutoSellState.SENDING_CMD;
        }

        switch (this.state) {
            case SENDING_CMD -> {
                // Đủ vòng khi continuous OFF → tắt.
                if (!(Boolean) this.continuous.get()) {
                    if (this.loops >= (Integer) this.loopCount.get()) {
                        this.toggle();
                        return;
                    }
                }

                // Gửi lệnh bán (bỏ dấu "/").
                String command = ((String) this.sellCommand.get()).replace("/", "");
                this.mc.field_1724.field_3944.method_45730(command);
                this.state = AutoSellState.WAITING_GUI;
                this.openTimer = (Integer) this.openDelay.get();
                this.timer = (Integer) this.openDelay.get();
            }
            case WAITING_GUI -> {
                // Hết open-delay mà GUI chưa mở → gửi lại lệnh.
                if (--this.openTimer <= 0) {
                    this.state = AutoSellState.SENDING_CMD;
                    this.timer = 0;
                    return;
                }
                this.timer = 1;
            }
            case PICKUP_COLLECT -> {
                // PICKUP_ALL: click pickup-all-button gom stack vào cursor.
                int slot = this.findFirstSellableSlot(screenHandler);
                if (slot == -1) {
                    // Không còn item: vòng idle hoặc tắt.
                    this.finishLoop(screenHandler);
                    return;
                }
                this.mc.field_1761.method_2906(screenHandler.field_7763, slot, (Integer) this.pickupAllButton.get(), class_1713.field_7794, this.mc.field_1724);
                this.state = AutoSellState.PICKUP_WAIT;
                this.timer = (Integer) this.pickupAllSyncTicks.get();
            }
            case PICKUP_WAIT -> {
                // Chờ server sync xong → thả stack khỏi cursor.
                this.state = AutoSellState.PICKUP_DROP;
                this.timer = 0;
            }
            case PICKUP_DROP -> {
                // Thả toàn bộ stack đang giữ vào slot GUI (button 0).
                int slot = this.findFirstEmptySlot(screenHandler);
                this.mc.field_1761.method_2906(screenHandler.field_7763, slot, 0, class_1713.field_7794, this.mc.field_1724);
                this.state = AutoSellState.SENDING_CMD;
                this.timer = (Integer) this.delay.get();
            }
            case SELLING -> {
                // SHIFT_CLICK: batch QUICK_MOVE từng stack hợp lệ.
                int moved = this.sellBatch(screenHandler);
                if (moved > 0) {
                    this.soldStacks += moved;
                    this.timer = (Integer) this.delay.get();
                    return;
                }
                // Không move được stack nào: hết item hợp lệ.
                this.finishLoop(screenHandler);
            }
            case CLOSING -> {
                // Đóng GUI rồi chờ idle-delay trước vòng mới.
                if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                    this.mc.field_1724.method_7346();
                }
                this.state = AutoSellState.SENDING_CMD;
                this.timer = (Integer) this.idleDelay.get();
            }
            default -> {
                // Trạng thái lạ: reset về đầu.
                this.state = AutoSellState.SENDING_CMD;
            }
        }
    }

    /**
     * Kết thúc một vòng bán: nếu còn item và continuous → lặp; hết item
     * thì tắt khi turn-off-no-item bật, ngược lại idle chờ vòng mới.
     */
    private void finishLoop(class_1703 screenHandler) {
        this.loops++;
        boolean hasItems = this.hasSellableItem();
        if (!hasItems) {
            // Hết item: tắt khi continuous OFF + turn-off-no-item.
            if (!(Boolean) this.continuous.get()) {
                if ((Boolean) this.turnOffNoItem.get()) {
                    this.toggle();
                    return;
                }
            }
        }
        this.state = AutoSellState.CLOSING;
    }

    /**
     * Bán batch SHIFT_CLICK (m): duyệt slot, click QUICK_MOVE từng stack
     * hợp lệ theo whitelist/blacklist, tối đa stacks-per-tick, trả số
     * stack đã move.
     */
    private int sellBatch(class_1703 screenHandler) {
        int limit = (Integer) this.stacksPerTick.get();
        int moved = 0;
        for (int slot = 0; slot < screenHandler.field_7761.size() && moved < limit; slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (stack.method_7960()) {
                continue;
            }
            if (!this.shouldSell(stack.method_7909())) {
                continue;
            }
            // QUICK_MOVE: shift-click stack sang GUI bán.
            this.mc.field_1761.method_2906(screenHandler.field_7763, slot, 1, class_1713.field_7794, this.mc.field_1724);
            this.soldStacks += stack.method_7947();
            moved++;
        }
        return moved;
    }

    /** Slot đầu tiên có item hợp lệ để bán, -1 nếu không có. */
    private int findFirstSellableSlot(class_1703 screenHandler) {
        for (int slot = 0; slot < screenHandler.field_7761.size(); slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (!stack.method_7960() && this.shouldSell(stack.method_7909())) {
                return slot;
            }
        }
        return -1;
    }

    /** Slot trống đầu tiên trong GUI, -1 nếu không có. */
    private int findFirstEmptySlot(class_1703 screenHandler) {
        for (int slot = 0; slot < screenHandler.field_7761.size(); slot++) {
            class_1799 stack = screenHandler.method_7611(slot).method_7677();
            if (stack.method_7960()) {
                return slot;
            }
        }
        return -1;
    }

    /**
     * Lọc theo mode (k): Whitelist chỉ bán item trong list, Blacklist
     * bán mọi thứ trừ item trong list.
     */
    private boolean shouldSell(class_1792 item) {
        List<class_1792> list = (List<class_1792>) this.items.get();
        if (this.mode.get() == DropFilter.Whitelist) {
            return list.contains(item);
        }
        return !list.contains(item);
    }

    /** Offhand đang cầm Totem? (j) — dùng cho turn-off-on-totem-pop. */
    private boolean hasTotemInOffhand() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        return this.mc.field_1724.method_6079().method_31574(class_1802.field_8288);
    }

    /** Trong inv còn item hợp lệ để bán? (t) */
    private boolean hasSellableItem() {
        if (this.mc.field_1724 == null) {
            return false;
        }
        class_1703 inv = this.mc.field_1724.method_31548();
        for (int slot = 0; slot < 9; slot++) {
            class_1799 stack = inv.method_5438(slot);
            if (!stack.method_7960() && this.shouldSell(stack.method_7909())) {
                return true;
            }
        }
        return false;
    }
}
