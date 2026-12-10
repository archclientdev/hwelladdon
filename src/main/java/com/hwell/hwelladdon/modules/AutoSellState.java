package com.hwell.hwelladdon.modules;

/**
 * Bước của vòng bán hàng AutoSell.
 *
 * SENDING_CMD: gõ /sell. WAITING_GUI: chờ GUI mở. PICKUP_COLLECT /
 * SELLING: bán theo SHIFT_CLICK hoặc PICKUP_ALL. PICKUP_WAIT: chờ server
 * sync cursor. PICKUP_DROP: thả stack khỏi cursor. CLOSING: đóng GUI.
 */
public enum AutoSellState {
    SENDING_CMD,
    WAITING_GUI,
    PICKUP_COLLECT,
    SELLING,
    PICKUP_WAIT,
    PICKUP_DROP,
    CLOSING
}
