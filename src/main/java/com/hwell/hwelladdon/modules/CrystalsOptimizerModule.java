package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.world.ParticleEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2398;

/**
 * Hwell CrystalsOptimizer — "Tắt particle khi crystal nổ — không khói, không lag."
 *
 * Hủy (cancel) các particle vụ nổ end-crystal: EXPLOSION_EMITTER (khói lớn),
 * EXPLOSION (vụ nổ nhỏ), POOF (khói trắng) và SMOKE nếu bật.
 */
public class CrystalsOptimizerModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** no-explosion-emitter — tắt particle vụ nổ lớn (khói crystal). */
    private final Setting<Boolean> noExplosionEmitter = sgGeneral.add(new BoolSetting.Builder()
        .name("no-explosion-emitter")
        .description("Tắt particle vụ nổ lớn (khói crystal).")
        .defaultValue(true)
        .build());

    /** no-explosion — tắt particle vụ nổ nhỏ. */
    private final Setting<Boolean> noExplosion = sgGeneral.add(new BoolSetting.Builder()
        .name("no-explosion")
        .description("Tắt particle vụ nổ nhỏ.")
        .defaultValue(true)
        .build());

    /** no-poof — tắt khói trắng. */
    private final Setting<Boolean> noPoof = sgGeneral.add(new BoolSetting.Builder()
        .name("no-poof")
        .description("Tắt khói trắng.")
        .defaultValue(true)
        .build());

    /** no-smoke — tắt khói SMOKE. */
    private final Setting<Boolean> noSmoke = sgGeneral.add(new BoolSetting.Builder()
        .name("no-smoke")
        .description("Tắt khói SMOKE.")
        .defaultValue(false)
        .build());

    public CrystalsOptimizerModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "Hwell CrystalsOptimizer", "Tắt particle khi crystal nổ — không khói, không lag.");
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
    }

    /** Mỗi particle spawn: hủy nếu loại bị tắt trong settings. */
    @EventHandler
    private void onParticle(ParticleEvent event) {
        if (event.particle == null) return;

        // Khói lớn của vụ nổ crystal (EXPLOSION_EMITTER).
        if (event.particle == class_2398.field_11221 && (Boolean) this.noExplosionEmitter.get()) {
            event.cancel();
            return;
        }

        // Vụ nổ nhỏ (EXPLOSION).
        if (event.particle == class_2398.field_11203 && (Boolean) this.noExplosion.get()) {
            event.cancel();
            return;
        }

        // Khói trắng (POOF) khi crystal vỡ.
        if (event.particle == class_2398.field_11236 && (Boolean) this.noPoof.get()) {
            event.cancel();
            return;
        }

        // Khói thường (SMOKE).
        if (event.particle == class_2398.field_11251 && (Boolean) this.noSmoke.get()) {
            event.cancel();
        }
    }
}
