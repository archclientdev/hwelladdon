package com.hwell.hwelladdon.modules;

/**
 * Cách vứt item của DropInv.
 *
 * THROW_ALL: ném nhiều stack cùng lúc (khuyên dùng). PICKUP_ALL: gom hết
 * vào cursor rồi thả ra ngoài (pick-all + drop).
 */
public enum DropMode {
    THROW_ALL,
    PICKUP_ALL
}
