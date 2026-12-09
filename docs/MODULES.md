# Module reference

15 modules under `com.hwell.hwelladdon.modules` (renamed from the obfuscated single-letter
names in `com.hwell.hwelladdon.obf`), plus 2 HUD elements. All names/descriptions below are the exact strings
decrypted from the jar.

## Modules

### DropInvModule (`hwell-drop-inv`)
"Tự động vứt item được chọn ra ngoài." — auto-drops the configured items.
Settings: `drop-mode` (enum `DropMode`: `THROW_ALL` / `PICKUP_ALL`), `items`,
`items-per-tick`, `never-turn-off`, `turn-off-on-hurt`, `drop-delay`,
filter enum `DropFilter` (`Whitelist` / `Blacklist`). States via `AntiVoidMode`-style
helper `Grim`/`Visible` (`b`) for the anti-void-bypass variant of the drop timer.
`getInfoString()` shows `Fast Drop` / `Pickup Drop`.

### FreeLookModule (`hwell free look`)
"Look around without turning the way you walk." — third-person-style free camera on the
player. Setting `see-through-walls`. Pairs with mixins `CameraMixin`, `MouseMixin`.

### AutoBuyShopModule (`hwell-auto-buy-shop`)
"Tự mua đồ bằng phím." — GUI automation for shop menus. Hotkey-driven state machine
(enum `AutoBuyState`: `IDLE`, `WAIT_SHOP`, `CLICK_ITEM`, `DECIDE`, `SET_11`, `CONFIRM`),
targets enum `AutoBuyTarget` (`Totem`, `Crystal`, `Exp`, `Obsidian`, `EnderPearl`),
helper `AutoBuyEntry`. Settings include `totem-key` and item ids to look for.

### AntiVoidModule (`hwell-anti-void`)
"Đóng băng vị trí khi rơi, chống rơi void, bypass Grim." — freezes position while
falling into the void; enum `AntiVoidMode` (`Grim`, `Visible`) selects the freeze style.

### TridentBypassModule (`trident bypass`)
"Spam trident nhanh hơn bằng cách giảm thời gian charge." — shortens trident charge
time. `TridentItemMixin` backs it.

### KeyPearlModule (`key-pearl`)
"Ấn phím trigger để ném Ender Pearl (silent switch tức thì)." — one-key pearl with
silent hotbar swap; enum `PearlMode` (`SWAap_THROW`, …).

### AutoSellModule (`hwell-auto-sell`)
"Auto sell (SHIFT_CLICK batch hoặc PICKUP_ALL như shift+double-click)." — sells the
inventory in server GUIs. Enum `AutoSellState` (`SENDING_CMD`, `WAITING_GUI`,
`PICKUP_COLLECT`, `SELLING`, `CLOSING`, `PICKUP_DROP`), move enum `AutoSellMove`
(`SHIFT_CLICK`, `PICKUP_ALL`), mode enum `AutoSellMode` (`None`, `Pick`, `Silent`).
Settings: `items-per-tick` (stack mỗi tick), safe range 5–10 để tránh kick.

### ExpAnticrashModule (`hwell-exp-anticrash`)
"Ném EXP siêu nhanh, tự dò hotbar và chống crash." — fast exp throwing with hotbar
scanning and crash protection.

### CrystalsOptimizerModule (`Hwell CrystalsOptimizer`)
"Tắt particle khi crystal nổ — không khói, không lag." — suppresses end-crystal
explosion particles.

### KillAuraModule (`Hwell Kill Aura`)
"Thunder-like client-cooldown aura with Grim-safe silent rotation." — priority enum
`KillAuraPriority` (`LowestArmor`, `HighestArmor`, `LowestHealth`, `ClosestAngle`,
`ClosestDistance`), `attack-range` setting.

### FreeCamModule (`hwell free cam`)
"Move freely." — detachable camera.

### FakeScoreboardModule (`hwell-fake-scoreboard`)
"Thay thế bảng điểm bên phải bằng số liệu ảo." — fake scoreboard overlay with
`shards-amount` and similar fake stats.

### AutoTotemBypassModule (`Hwell auto totem bypass`)
"Tự động đưa Totem vào tay phụ và bổ sung một ô hotbar khi có thể." — offhand totem
automation.

### ExampleModule (`example`)
"Sends a message." — the Meteor template example module, kept as shipped.

### AutoFillOrderModule (`hwell-auto-fill-order`)
"Auto fill order: /order target → tìm item GUI → fill inv → submit." — fills donut-style
order GUIs automatically; state enum `FillOrderStep` (`SUBMIT_CLOSE_FINAL`,
`VERIFY_CLICK`, `SUBMIT_CLICK`, `SENDING_CMD`, `FILLING`, `SUBMIT_CLOSE_1`,
`LOOP_BACK`, `FINDING_TARGET`, `WAITING_GUI`), move enum `AutoFillMove`
(`SHIFT_CLICK`, `PICKUP_ALL`), setting `Item ID cần dò trong GUI và inv`.

## HUD elements

- `WatermarkHUDElement` — watermark card (settings `scale`, `slot-color`, …)
- `HwellTextHUDElement` — text card (settings `scale`, `background-color`, …)

Both are registered in group `HWELL` and constructed in
`com.hwell.hwelladdon.HwellAddon#onInitialize`.

## Event listeners

`AutoEnableListener` (`r`) subscribes to `GameJoinedEvent` and sends the welcome chat
message ("Đây là Hwell Addon bản beta free chưa đầy đủ modules…") that advertises the
Discord/TikTok channels.

## Mixins (4, in `com.hwell.hwelladdon.mixin`)

- `CameraMixin` — free-look camera direction
- `MouseMixin` — mouse yaw/pitch capture for free-look
- `TridentItemMixin` — trident charge-time reduction
- `ExampleMixin` — template mixin kept as shipped
