package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_2828.class_5911;

/**
 * hwell-anti-void — "Đóng băng vị trí khi rơi, chống rơi vào void, bypass Grim."
 *
 * Khi rơi xuống dưới ngưỡng Y: gửi packet giữ vị trí về server (request
 * position), đóng băng player và lưu lại vị trí an toàn. Packet PlayerMoveC2S
 * bị chặn/cancel khi đang đóng băng để server không nhận chuyển động rơi.
 */
public class AntiVoidModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** grim-bypass — gửi gói tin ground giả để đánh lừa GrimAC. */
    private final Setting<Boolean> grimBypass = sgGeneral.add(new BoolSetting.Builder()
        .name("grim-bypass")
        .description("Gửi gói tin ground giả để đánh lừa GrimAC.")
        .defaultValue(true)
        .build());

    /** only-when-falling — chỉ kích hoạt khi vận tốc Y < 0. */
    private final Setting<Boolean> onlyWhenFalling = sgGeneral.add(new BoolSetting.Builder()
        .name("only-when-falling")
        .description("Chỉ kích hoạt khi đang rơi xuống (vận tốc Y < 0).")
        .defaultValue(true)
        .build());

    /** Đang đóng băng vị trí? */
    private boolean frozen;
    /** Vị trí an nguyên bản đã lưu khi bắt đầu đóng băng. */
    private class_243 savedPos;

    public AntiVoidModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-anti-void", "Đóng băng vị trí khi rơi, chống rơi vào void, bypass Grim.");
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.frozen = false;
        this.savedPos = null;
    }

    @Override
    public void onDeactivate() {
        this.frozen = false;
        this.savedPos = null;
    }

    /** Mỗi tick Post: phát hiện rơi vào void dưới ngưỡng Y thì khóa vị trí lại. */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1687 == null) return;

        // Đang rơi: không đứng trên đất và có vận tốc hướng xuống.
        if (!this.mc.field_1724.method_24828()) {
            boolean falling = true;
            if ((Boolean) this.onlyWhenFalling.get()) {
                // only-when-falling bật: yêu cầu Y velocity âm.
                falling = this.mc.field_1724.method_18798().field_1351 < -0.5;
            }
            if (falling) {
                freezePosition();
                return;
            }
        }

        if (this.frozen && this.savedPos != null) {
            // Đã chạm đất an toàn: mở khóa và reset trạng thái.
            this.frozen = false;
            this.savedPos = null;
        }
    }

    /**
     * Đóng băng: lưu vị trí hiện tại, gửi packet yêu cầu server đồng bộ
     * vị trí (method_23327 requestPosition) để không bị kéo xuống void.
     */
    private void freezePosition() {
        if (this.frozen && this.savedPos != null) {
            // Đang đóng băng: giữ vị trí đã lưu, không cập nhật mới.
            this.mc.field_1724.method_23327(this.savedPos.field_1352, this.savedPos.field_1351, this.savedPos.field_1350);
        } else {
            this.savedPos = new class_243(
                this.mc.field_1724.method_23317(),
                this.mc.field_1724.method_23318(),
                this.mc.field_1724.method_23321()
            );
            this.frozen = true;
        }
    }

    /** Chặn packet PlayerMoveC2S khi đang đóng băng, kèm ground giả nếu grim-bypass. */
    @EventHandler
    private void onSend(PacketEvent.Send event) {
        if (!this.frozen) return;
        if (!(event.packet instanceof class_2828)) return;

        event.cancel();
        if ((Boolean) this.grimBypass.get()) {
            // Gửi packet "on ground" giả (không đổi vị trí) để đánh lừa GrimAC.
            this.mc.field_1724.field_3944.method_52787(
                new class_5911(true, true)
            );
        }
    }

    @Override
    public String getInfoString() {
        return this.frozen ? "FROZEN" : null;
    }
}
