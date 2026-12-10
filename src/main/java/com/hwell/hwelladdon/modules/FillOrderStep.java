package com.hwell.hwelladdon.modules;

/**
 * Bước của vòng điền đơn /order AutoFillOrder.
 *
 * SENDING_CMD: gõ "order <target>". WAITING_GUI: chờ GUI. FINDING_TARGET:
 * dò slot item trong GUI. FILLING: chuyển item vào inv. SUBMIT_CLICK /
 * VERIFY_CLICK: click nút submit và kiểm tra. SUBMIT_CLOSE_1 /
 * SUBMIT_CLOSE_FINAL: đóng GUI từng bước. LOOP_BACK: lặp lại vòng.
 */
public enum FillOrderStep {
    SENDING_CMD,
    WAITING_GUI,
    FINDING_TARGET,
    FILLING,
    SUBMIT_CLICK,
    VERIFY_CLICK,
    SUBMIT_CLOSE_1,
    SUBMIT_CLOSE_FINAL,
    LOOP_BACK
}
