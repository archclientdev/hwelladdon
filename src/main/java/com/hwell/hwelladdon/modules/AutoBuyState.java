package com.hwell.hwelladdon.modules;

/**
 * Trạng thái máy trạng thái AutoBuyShop.
 *
 * IDLE: chờ phím. WAIT_SHOP: đã gõ shop-command, chờ GUI. CLICK_ITEM:
 * dò + click slot vật phẩm. SET_11: click cột số lượng (11 lần). DECIDE:
 * quyết định số lần mua còn lại. CONFIRM: xác nhận mua xong.
 */
public enum AutoBuyState {
    IDLE,
    WAIT_SHOP,
    CLICK_ITEM,
    SET_11,
    DECIDE,
    CONFIRM
}
