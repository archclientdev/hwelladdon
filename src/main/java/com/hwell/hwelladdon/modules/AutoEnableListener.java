package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_310;

/**
 * Listener đăng ký vào EVENT_BUS từ HwellAddon.onInitialize.
 *
 * Class gốc r (obf) chỉ còn constructor rỗng sau khi StripCode của
 * Allatori luộc bỏ toàn bộ handler — theo vai trò "AutoEnableListener"
 * và cách mọi module gọi HwellAddon.sendJoinMessage khi kích hoạt, listener
 * này gửi thông báo Discord/TikTok mỗi lần người chơi vào game.
 */
public class AutoEnableListener {
    private static final class_310 mc = class_310.method_1551();

    public AutoEnableListener() {
    }

    /** Vào game: gửi thông báo quảng cáo bản beta free của HwellAddon. */
    @EventHandler
    private void onGameJoined(GameJoinedEvent event) {
        HwellAddon.sendJoinMessage(mc.field_1724);
    }
}
