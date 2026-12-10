package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_3532;
import net.minecraft.class_5498;

/**
 * hwell free look — "Look around without turning the way you walk."
 *
 * Khi bật: lưu yaw/pitch hiện tại, đổi camera của Minecraft sang chế độ
 * THIRD_PERSON_FRONT (field_26665) và xoay camera bằng l(x, y) từ mouse
 * input (mixin gọi vào). Khi tắt: trả về camera gốc (field_26664) và reset.
 */
public class FreeLookModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** see-through-walls — cho camera xuyên qua block. */
    private final Setting<Boolean> seeThroughWalls = sgGeneral.add(new BoolSetting.Builder()
        .name("see-through-walls")
        .description("Let the camera pass through blocks.")
        .defaultValue(false)
        .build());

    /** Camera trước khi bật module (để khôi phục). */
    private class_5498 prevCamera;
    /** Vị trí chuột chuẩn hóa lần cuối (mixin mouse input). */
    private double lastX = -1.0;
    private double lastY = -1.0;
    /** Pitch/yaw camera hiện tại. */
    public float pitch;
    public float yaw;
    /** Giá trị pitch/yaw của tick trước (để truy cập mixin). */
    public float lastPitch;
    public float lastYaw;

    public FreeLookModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell free look", "Look around without turning the way you walk.");
    }

    /** Lấy instance module (tiện cho mixin truy cập). */
    public static FreeLookModule get() {
        return Modules.get().get(FreeLookModule.class);
    }

    /** see-through-walls bật? */
    public boolean seeThroughWalls() {
        return (Boolean) this.seeThroughWalls.get();
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        if (this.mc.field_1690 != null) {
            this.yaw = this.mc.field_1724.method_36454();
            this.pitch = this.mc.field_1724.method_36455();
            this.lastYaw = this.yaw;
            this.lastPitch = this.pitch;
            this.prevCamera = this.mc.field_1690.method_31044();
            this.mc.field_1690.method_31043(class_5498.field_26665);
            this.lastX = -1.0;
            this.lastY = -1.0;
        } else {
            this.toggle();
        }
    }

    @Override
    public void onDeactivate() {
        this.resetCamera();
    }

    /** Rời game: trả camera gốc rồi tắt module. */
    @EventHandler
    private void onGameLeft(GameLeftEvent event) {
        this.resetCamera();
        this.toggle();
    }

    /** Trả camera về trạng thái trước khi bật và reset vị trí chuột. */
    private void resetCamera() {
        if (this.mc.field_1690 == null) return;
        this.mc.field_1690.method_31043(this.prevCamera == null ? class_5498.field_26664 : this.prevCamera);
        this.lastX = -1.0;
        this.lastY = -1.0;
    }

    /**
     * l(x, y): nhận vị trí chuột chuẩn hóa từ mixin, cập nhật yaw/pitch
     * camera. Lần gọi đầu chỉ ghi nhận vị trí; từ lần sau tính delta và
     * xoay camera theo sensitivity (mũ 3 cho cảm giác mượt).
     */
    public void l(double x, double y) {
        if (this.lastX == -1.0) {
            this.lastX = x;
            this.lastY = y;
            return;
        }

        double dx = x - this.lastX;
        double dy = y - this.lastY;
        this.lastX = x;
        this.lastY = y;

        // Nhân sensitivity của game (mũ 3) cho chuyển động tự nhiên.
        double sensitivity = (Double) this.mc.field_1690.method_42495().method_41753() * 0.6 + 0.2;
        double factor = sensitivity * sensitivity * sensitivity * 8.0;

        this.d(-dx * factor, -dy * factor);
    }

    /** d(yawDelta, pitchDelta): cộng dồn vào yaw/pitch camera, pitch chặt 90. */
    public void d(double yawDelta, double pitchDelta) {
        this.lastPitch = this.pitch;
        this.lastYaw = this.yaw;
        this.yaw = class_3532.method_15393(this.yaw + (float) yawDelta);
        this.pitch = class_3532.method_15363(this.pitch + (float) pitchDelta, -90.0F, 90.0F);
    }

    /** Pitch camera hiện tại (mixin camera đọc). */
    public double e(float partialTicks) {
        return this.pitch;
    }

    /** Yaw camera hiện tại (mixin camera đọc). */
    public double f(float partialTicks) {
        return this.yaw;
    }
}
