# HwellAddon

[![License: CC0-1.0](https://img.shields.io/badge/License-CC0%201.0-blue.svg)](LICENSE)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-green.svg)](https://minecraft.net/)
[![Fabric Loader](https://img.shields.io/badge/Fabric%20Loader-0.18.2-orange.svg)](https://fabricmc.net/)
[![Meteor Client](https://img.shields.io/badge/Requires-Meteor%20Client-red.svg)](https://meteorclient.com/)

Open-source reconstruction of **HwellAddon 0.1.0-final** (`hwelladdon-0.1.0-final.jar`),
a Meteor Client addon for Minecraft 1.21.11 by **hùng|hwell**.

This repository is the result of a full de-obfuscation of the released jar, which was
protected with **Stringer Java Obfuscator** (string encryption via dynamic constants,
integer encryption, integrity checks, and control-flow obfuscation). Every protection
layer was reversed and documented; the sources here read naturally again — all 322
encrypted strings were decrypted with the jar's own bootstrap methods and are now plain
literals, and all 39 classes carry their real names.

> **Note** — the sources are a *reading reconstruction*: the arithmetic/integer
> obfuscation fields (the `G`/`I` xor-seed machinery) are kept as-is inside method
> bodies so that behaviour stays faithful to the original bytecode. The addon's own
> string layer is fully decoded. See [docs/DEOBFUSCATION.md](docs/DEOBFUSCATION.md).

## Modules (15)

| Class | Name | Description |
|---|---|---|
| `DropInvModule` | `hwell-drop-inv` | Tự động vứt item được chọn ra ngoài |
| `FreeLookModule` | `hwell free look` | Look around without turning the way you walk |
| `AutoBuyShopModule` | `hwell-auto-buy-shop` | Tự mua đồ bằng phím (GUI automation: click / set-11 / confirm) |
| `AntiVoidModule` | `hwell-anti-void` | Đóng băng vị trí khi rơi, chống rơi void, bypass Grim |
| `TridentBypassModule` | `trident bypass` | Spam trident nhanh hơn bằng cách giảm thời gian charge |
| `KeyPearlModule` | `key-pearl` | Ấn phím trigger để ném Ender Pearl (silent switch tức thì) |
| `AutoSellModule` | `hwell-auto-sell` | Auto sell (SHIFT_CLICK batch hoặc PICKUP_ALL như shift+double-click) |
| `ExpAnticrashModule` | `hwell-exp-anticrash` | Ném EXP siêu nhanh, tự dò hotbar, chống crash |
| `CrystalsOptimizerModule` | `Hwell CrystalsOptimizer` | Tắt particle khi crystal nổ — không khói, không lag |
| `KillAuraModule` | `Hwell Kill Aura` | Thunder-like client-cooldown aura với Grim-safe silent rotation |
| `FreeCamModule` | `hwell free cam` | Move freely (camera tách khỏi người) |
| `FakeScoreboardModule` | `hwell-fake-scoreboard` | Thay bảng điểm bên phải bằng số liệu ảo |
| `AutoTotemBypassModule` | `Hwell auto totem bypass` | Tự đưa Totem vào tay phụ + bổ sung ô hotbar |
| `ExampleModule` | `example` | Sends a message (template từ Meteor addon example) |
| `AutoFillOrderModule` | `hwell-auto-fill-order` | `/order target` → tìm item trong GUI → fill inv → submit |

**HUD elements (2):** `WatermarkHUDElement`, `HwellTextHUDElement` (group `HWELL`).

Chi tiết từng module và các enum/setting: [docs/MODULES.md](docs/MODULES.md).

## Repository layout

```text
src/main/java/       de-obfuscated sources (com.hwell.hwelladdon.* — modules/mixin)
src/main/resources/  fabric.mod.json, mixin configs, refmap, assets
docs/DEOBFUSCATION.md  how the Stringer protection was reversed
docs/MODULES.md        module & enum reference
tools/                 decode harness (ASM dump + JVM bootstrap-method decode)
LICENSE                CC0 1.0 (bundled in the original jar)
```

## Building

The addon depends on Meteor Client (closed distribution), Fabric Loader 0.18.2 and
Minecraft 1.21.11. Because Meteor Client is not on Maven, the practical way to build is
the [Meteor addon template](https://github.com/MeteorDevelopment/meteor-addon-template)
with ` meteor-client:1.21.11-SNAPSHOT` as a local dependency, then copying
`src/main/java` and `src/main/resources` from this repository.

## Credits

- Original addon: **hùng|hwell** — Discord `https://discord.gg/3Z5kRC5UCx`, TikTok `@hwelladdon`
- Upstream repo declared in the addon metadata: `hungwhe/hwelladdon-1.21.11`
- License: **CC0 1.0 Universal** (as shipped inside the jar — `LICENSE_hwelladdon`)
