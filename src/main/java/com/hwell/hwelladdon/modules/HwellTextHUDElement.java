package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.class_1799;
import net.minecraft.class_310;

/**
 * inventory-hud — "Hiển thị inventory."
 *
 * HUD element của HwellAddon (tên nội bộ HwellTextHUDElement — giữ ánh xạ
 * với class gốc s trong obf). Vẽ hotbar 9 ô (slot 0-8, highlight ô đang
 * cầm) và inventory chính 3 hàng x 9 ô (slot 9-35) bằng HudRenderer.item.
 */
public class HwellTextHUDElement extends HudElement {
    /** INFO đăng ký vào Hud (HwellAddon.onInitialize dùng). */
    public static final HudElementInfo<HwellTextHUDElement> INFO = new HudElementInfo<>(
        HwellAddon.HUD_GROUP,
        "inventory-hud",
        "Hiển thị inventory.",
        HwellTextHUDElement::new
    );

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final class_310 mc = class_310.method_1551();

    /** scale — kích thước ô item (1.0 = 16px). */
    private final Setting<Double> scale = sgGeneral.add(new DoubleSetting.Builder()
        .name("scale")
        .description("Kích thước ô item (1.0 = 16px).")
        .defaultValue(1.0)
        .range(0.5, 3.0)
        .sliderRange(0.5, 3.0)
        .build());

    /** show-hotbar — hiển thị hàng hotbar. */
    private final Setting<Boolean> showHotbar = sgGeneral.add(new BoolSetting.Builder()
        .name("show-hotbar")
        .description("Hiển thị hotbar.")
        .defaultValue(true)
        .build());

    /** show-main-inventory — hiển thị 3 hàng inventory chính. */
    private final Setting<Boolean> showMainInventory = sgGeneral.add(new BoolSetting.Builder()
        .name("show-main-inventory")
        .description("Hiển thị inventory chính.")
        .defaultValue(true)
        .build());

    /** highlight-selected — highlight slot đang cầm trên hotbar. */
    private final Setting<Boolean> highlightSelected = sgGeneral.add(new BoolSetting.Builder()
        .name("highlight-selected")
        .description("Highlight slot đang cầm.")
        .defaultValue(true)
        .build());

    /** show-slot-background — vẽ nền từng ô. */
    private final Setting<Boolean> showSlotBackground = sgGeneral.add(new BoolSetting.Builder()
        .name("show-slot-background")
        .description("Hiển thị nền từng ô.")
        .defaultValue(true)
        .build());

    /** background-color — màu nền tổng (toàn khối HUD). */
    private final Setting<SettingColor> backgroundColor = sgGeneral.add(new ColorSetting.Builder()
        .name("background-color")
        .description("Màu nền tổng.")
        .defaultValue(new SettingColor(0, 0, 0, 64))
        .build());

    /** slot-color — màu nền từng ô. */
    private final Setting<SettingColor> slotColor = sgGeneral.add(new ColorSetting.Builder()
        .name("slot-color")
        .description("Màu nền từng ô.")
        .defaultValue(new SettingColor(255, 255, 255, 32))
        .build());

    public HwellTextHUDElement() {
        super(INFO);
    }

    @Override
    public void render(HudRenderer renderer) {
        if (mc.field_1724 == null) {
            this.setSize(0.0, 0.0);
            return;
        }

        // Kích thước ô + khe hở + viền theo scale (16px chuẩn vanilla).
        double slotSize = 16.0 * (Double) this.scale.get();
        double gap = 2.0 * (Double) this.scale.get();
        double border = 2.0 * (Double) this.scale.get();

        // 9 cột; số hàng: hotbar 1 hàng + inventory chính 3 hàng.
        int columns = 9;
        int rows = 0;
        if (this.showHotbar.get()) rows += 1;
        if (this.showMainInventory.get()) rows += 3;

        if (rows == 0) {
            this.setSize(0.0, 0.0);
            return;
        }

        double width = columns * slotSize + (columns - 1) * gap + border * 2.0;
        double height = rows * slotSize + (rows - 1) * gap + border * 2.0;
        this.setSize(width, height);

        double x0 = this.x;
        double y0 = this.y;

        // Nền tổng của cả khối HUD.
        renderer.quad(x0, y0, width, height, this.backgroundColor.get());

        double gridX = x0 + border;
        double gridY = y0 + border;
        double nextY = gridY;

        // Hàng hotbar (slot 0-8) — vẽ TRƯỚC cho gọn bố cục.
        if (this.showHotbar.get()) {
            int selectedSlot = mc.field_1724.method_31548().method_67532();

            for (int column = 0; column < columns; column++) {
                int slotIndex = column;
                class_1799 stack = mc.field_1724.method_31548().method_5438(slotIndex);

                double slotX = gridX + column * (slotSize + gap);
                double slotY = nextY;

                // Nền ô: highlight trắng dày nếu là slot đang cầm.
                if (this.showSlotBackground.get()) {
                    renderer.quad(slotX, slotY, slotSize, slotSize, this.slotColor.get());
                }
                if (this.highlightSelected.get() && column == selectedSlot) {
                    renderer.quad(slotX, slotY, slotSize, slotSize, new Color(255, 255, 255, 128));
                }

                if (!stack.method_7960()) continue;

                renderer.item(stack, (int) slotX, (int) slotY, (float) this.scale.get(), true);
            }

            nextY += slotSize + gap;
        }

        // Inventory chính: 3 hàng x 9 ô (slot 9-35), từ trên xuống.
        if (this.showMainInventory.get()) {
            for (int row = 0; row < 3; row++) {
                for (int column = 0; column < columns; column++) {
                    int slotIndex = 9 + row * columns + column;
                    class_1799 stack = mc.field_1724.method_31548().method_5438(slotIndex);

                    double slotX = gridX + column * (slotSize + gap);
                    double slotY = nextY + row * (slotSize + gap);

                    if (this.showSlotBackground.get()) {
                        renderer.quad(slotX, slotY, slotSize, slotSize, this.slotColor.get());
                    }

                    if (!stack.method_7960()) continue;

                    renderer.item(stack, (int) slotX, (int) slotY, (float) this.scale.get(), true);
                }
            }
        }
    }
}
