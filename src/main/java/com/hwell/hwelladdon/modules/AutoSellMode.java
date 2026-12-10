package com.hwell.hwelladdon.modules;

/**
 * Cách bán item của AutoSell (bản obf enum C).
 *
 * None: không dùng pickup — chỉ SHIFT_CLICK batch. Pick: gom item vào
 * cursor bằng double-click rồi xử lý. Silent: bán im lặng bằng packet.
 */
public enum AutoSellMode {
    None,
    Pick,
    Silent
}
