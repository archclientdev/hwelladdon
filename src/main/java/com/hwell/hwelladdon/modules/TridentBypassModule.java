package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

/**
 * trident bypass — "Spam trident nhanh hơn bằng cách giảm thời gian charge."
 *
 * Module không có tick hay event: toàn bộ logic nằm ở TridentItemMixin
 * (injected vào class_1835 — TridentItem.onStoppedUsing). Mixin lấy hằng số
 * 10 tick charge tối thiểu của vanilla, nhân với setting scale (0.0-1.0,
 * mặc định 0.4) rồi Math.max(1, ...) để không về 0 — nhờ vậy riu riu giữ
 * chuột trái 1-2 tick là ném được trident thay vì 10 tick.
 * b() trả instance module cho mixin tra cứu setting.
 */
public class TridentBypassModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** scale — hệ số nhân thời gian charge tối thiểu của trident. */
    public final Setting<Double> scale = sgGeneral.add(new DoubleSetting.Builder()
        .name("scale")
        .description("Multiplier on the charge time a trident needs before it can be thrown.")
        .defaultValue(0.4)
        .range(0.0, 1.0)
        .sliderRange(0.0, 1.0)
        .build());

    public TridentBypassModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "trident bypass",
            "Spam trident nhanh hơn bằng cách giảm thời gian charge.");
    }

    /** Lấy instance module (TridentItemMixin dùng để đọc setting scale). */
    public static TridentBypassModule get() {
        return Modules.get().get(TridentBypassModule.class);
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
    }
}
