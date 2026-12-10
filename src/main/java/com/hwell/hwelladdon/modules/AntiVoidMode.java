package com.hwell.hwelladdon.modules;

/**
 * Chế độ AntiVoid / raycast của KillAura.
 *
 * Visible: chỉ tính mục tiêu nhìn thấy trực tiếp (raycast block).
 * Grim: bypass GrimAC — tính hitbox mở rộng, không cần nhìn thấy.
 */
public enum AntiVoidMode {
    Grim,
    Visible
}
