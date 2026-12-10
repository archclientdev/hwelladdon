package com.hwell.hwelladdon.modules;

/**
 * Trạng thái state machine của KeyPearl (ném Ender Pearl bằng phím).
 *
 * IDLE: chờ phím trigger. SWAP_THROW: đổi slot sang ô pearl rồi ném.
 * THROW: đang ném pearl (giữ chuột/phím use). SWAP_BACK: trả slot cũ.
 * FINISH: kết thúc vòng, reset về IDLE.
 */
public enum PearlMode {
    IDLE,
    SWAP_THROW,
    THROW,
    SWAP_BACK,
    FINISH
}
