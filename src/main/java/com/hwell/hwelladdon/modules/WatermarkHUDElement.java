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
 * armor-hud — "Hiển thị giáp + độ bền."
 *
 * HUD element của HwellAddon (tên nội bộ WatermarkHUDElement — giữ ánh xạ
 * với class gốc m trong obf). Duyệt 4 ô giáp (slot 36-39) của người chơi,
 * vẽ từng ô item (class_1799) bằng HudRenderer.item, kèm % độ bền và thanh
 * độ bền màu gradient đỏ→xanh lá. Hỗ trợ sắp xếp ngang hoặc dọc.
 */
public class WatermarkHUDElement extends HudElement {
    /** INFO đăng ký vào Hud (HwellAddon.onInitialize dùng). */
    public static final HudElementInfo<WatermarkHUDElement> INFO = new HudElementInfo<>(
        HwellAddon.HUD_GROUP,
        "armor-hud",
        "Hiển thị giáp + độ bền.",
        WatermarkHUDElement::new
    );

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final class_310 mc = class_310.method_1551();

    /** scale — kích thước ô giáp (1.0 = 16px). */
    private final Setting<Double> scale = sgGeneral.add(new DoubleSetting.Builder()
        .name("scale")
        .description("Kích thước ô giáp (1.0 = 16px).")
        .defaultValue(1.0)
        .range(0.5, 3.0)
        .sliderRange(0.5, 3.0)
        .build());

    /** horizontal — sắp xếp ngang thay vì dọc. */
    private final Setting<Boolean> horizontal = sgGeneral.add(new BoolSetting.Builder()
        .name("horizontal")
        .description("Sắp xếp ngang.")
        .defaultValue(true)
        .build());

    /** show-durability — hiển thị % độ bền phía trên ô. */
    private final Setting<Boolean> showDurability = sgGeneral.add(new BoolSetting.Builder()
        .name("show-durability")
        .description("Hiển thị % độ bền (phía trên ô).")
        .defaultValue(true)
        .build());

    /** show-durability-bar — hiển thị thanh độ bền dưới đáy ô. */
    private final Setting<Boolean> showDurabilityBar = sgGeneral.add(new BoolSetting.Builder()
        .name("show-durability-bar")
        .description("Hiển thị thanh độ bền.")
        .defaultValue(true)
        .build());

    /** show-slot-background — vẽ nền màu sau mỗi ô. */
    private final Setting<Boolean> showSlotBackground = sgGeneral.add(new BoolSetting.Builder()
        .name("show-slot-background")
        .description("Hiển thị nền ô.")
        .defaultValue(true)
        .build());

    /** slot-color — màu nền ô. */
    private final Setting<SettingColor> slotColor = sgGeneral.add(new ColorSetting.Builder()
        .name("slot-color")
        .description("Màu nền ô.")
        .defaultValue(new SettingColor(0, 0, 0, 64))
        .build());

    public WatermarkHUDElement() {
        super(INFO);
    }

    /**
     * a(durability): màu thanh độ bền — đỏ (đã hư) chuyển dần sang xanh lá
     * (còn mới) theo tỉ lệ 0..1.
     */
    private Color durabilityColor(float durability) {
        // Red 255→90, Green 255→160: cùng gradient ItemRenderer vanilla.
        int red = (int) (255 - durability * 165);
        int green = (int) (90 + durability * 70);
        return new Color(red, green, 0, 255);
    }

    @Override
    public void render(HudRenderer renderer) {
        if (mc.field_1724 == null) {
            this.setSize(0.0, 0.0);
            return;
        }

        // Kích thước ô + viền theo scale (16px chuẩn vanilla).
        double slotSize = 16.0 * (Double) this.scale.get();
        double gap = 2.0 * (Double) this.scale.get();
        double border = 2.0 * (Double) this.scale.get();

        // 4 ô giáp: slot 36 (boots) → 39 (helmet).
        int slots = 4;

        // Kích thước tổng theo hướng sắp xếp.
        double width;
        double height;
        if (this.horizontal.get()) {
            width = slots * slotSize + (slots - 1) * gap + border * 2.0;
            height = slotSize + border * 2.0;
        } else {
            width = slotSize + border * 2.0;
            height = slots * slotSize + (slots - 1) * gap + border * 2.0;
        }
        this.setSize(width, height);

        double x = this.x;
        double y = this.y + border;

        for (int i = 0; i < slots; i++) {
            // Duyệt giáp từ helmet (39) xuống boots (36).
            int slotIndex = 39 - i;
            class_1799 stack = mc.field_1724.method_31548().method_5438(slotIndex);

            int col = i;
            int row = i;
            if (!this.horizontal.get()) {
                col = 0;
                row = i;
            }

            double slotX = x + border + col * (slotSize + gap);
            double slotY = y + border + row * (slotSize + gap);

            // Nền ô.
            if (this.showSlotBackground.get()) {
                renderer.quad(slotX, slotY, slotSize, slotSize, this.slotColor.get());
            }

            if (!stack.method_7960()) continue; // rỗng: bỏ qua phần còn lại

            renderer.item(stack, (int) slotX, (int) slotY, (float) this.scale.get(), true);
            if (!stack.method_7963()) continue; // không có độ bền: bỏ qua

            // Độ bền: tỉ lệ còn lại = (max - damage) / max.
            int maxDamage = stack.method_7936();
            int damage = stack.method_7919();
            int remaining = maxDamage - damage;
            float durability = (float) remaining / (float) maxDamage;
            int percent = (int) (durability * 100.0F);

            // Thanh độ bền dưới đáy ô.
            if (this.showDurabilityBar.get()) {
                double barHeight = 2.0 * (Double) this.scale.get();
                double barY = slotY + slotSize - barHeight;
                renderer.quad(slotX, barY, slotSize, barHeight, new Color(0, 0, 0, 255));
                double barWidth = slotSize * durability;
                if (barWidth > 1.0) {
                    Color barColor = this.durabilityColor(durability);
                    renderer.quad(slotX, barY, barWidth, barHeight, barColor);
                }
            }

            // % độ bền căn giữa phía trên ô.
            if (this.showDurability.get()) {
                String text = percent + "%";
                double textScale = 0.5 * (Double) this.scale.get();
                double textWidth = renderer.textWidth(text, true) * textScale;
                double textHeight = renderer.textHeight(true) * textScale;
                double textX = slotX + (slotSize - textWidth) / 2.0;
                double textY = slotY - textHeight - 1.0 * (Double) this.scale.get();
                renderer.text(text, textX, textY, new Color(255, 255, 255), true, textScale);
            }
        }
    }
}
