package com.hwell.hwelladdon.modules;

/**
 * Bộ lọc item của AutoSell / DropInv.
 *
 * Whitelist: chỉ xử lý item có trong list. Blacklist: xử lý mọi item
 * trừ những item trong list.
 */
public enum DropFilter {
    Whitelist,
    Blacklist
}
