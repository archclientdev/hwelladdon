package com.hwell.hwelladdon.modules;

/**
 * Yêu cầu mua đang chờ xử lý của AutoBuyShop.
 */
public class AutoBuyEntry {
    /** Loại vật phẩm cần mua. */
    public final AutoBuyTarget target;
    /** Số stack / lần mua còn lại. */
    public int amount;

    public AutoBuyEntry(AutoBuyTarget target, int amount) {
        this.target = target;
        this.amount = amount;
    }
}
