package com.hwell.hwelladdon;

import com.hwell.hwelladdon.modules.AutoBuyShopModule;
import com.hwell.hwelladdon.modules.AutoEnableListener;
import com.hwell.hwelladdon.modules.AutoFillOrderModule;
import com.hwell.hwelladdon.modules.AntiVoidModule;
import com.hwell.hwelladdon.modules.AutoSellModule;
import com.hwell.hwelladdon.modules.AutoTotemBypassModule;
import com.hwell.hwelladdon.modules.CrystalsOptimizerModule;
import com.hwell.hwelladdon.modules.DropInvModule;
import com.hwell.hwelladdon.modules.ExampleModule;
import com.hwell.hwelladdon.modules.ExpAnticrashModule;
import com.hwell.hwelladdon.modules.FakeScoreboardModule;
import com.hwell.hwelladdon.modules.FreeCamModule;
import com.hwell.hwelladdon.modules.FreeLookModule;
import com.hwell.hwelladdon.modules.HwellTextHUDElement;
import com.hwell.hwelladdon.modules.KeyPearlModule;
import com.hwell.hwelladdon.modules.KillAuraModule;
import com.hwell.hwelladdon.modules.TridentBypassModule;
import com.hwell.hwelladdon.modules.WatermarkHUDElement;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import org.slf4j.Logger;

/**
 * Entrypoint Meteor addon của HwellAddon.
 *
 * Đăng ký 15 module vào Modules, 2 HUD element vào Hud (nhóm HWELL) và
 * AutoEnableListener vào EVENT_BUS. Category "Hwelladdon Ver FREE" cầm
 * TOTEM_OF_UNDYING làm icon.
 */
public class HwellAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();
    public static final Category HWELLADDON_CUSTOM = new Category("Hwelladdon Ver FREE", new class_1799(class_1802.field_8575));
    public static final HudGroup HUD_GROUP = new HudGroup("HWELL");

    /** Gửi thông báo Discord/TikTok của bản beta free vào chat người chơi. */
    public static void sendJoinMessage(class_1657 player) {
        if (player != null) {
            player.method_7353(
                class_2561.method_43470(
                    "§c[HwellAddon] §6Lưu ý! Đây là Hwell Addon bản beta free chưa đầy đủ modules. §cMuốn tham khảo pre hoặc giao lưu vui vẻ thì join Discord: §6https://discord.gg/3Z5kRC5UCx §choặc TikTok: §6@hwelladdon §c— cảm ơn!"
                ),
                false
            );
        }
    }

    @Override
    public void onInitialize() {
        LOG.info("Initializing HwellAddon");

        Modules.get().add(new FreeCamModule());
        Modules.get().add(new FreeLookModule());
        Modules.get().add(new TridentBypassModule());
        Modules.get().add(new AutoBuyShopModule());
        Modules.get().add(new AutoSellModule());
        Modules.get().add(new AutoFillOrderModule());
        Modules.get().add(new DropInvModule());
        Modules.get().add(new FakeScoreboardModule());
        Modules.get().add(new AntiVoidModule());
        Modules.get().add(new AutoTotemBypassModule());
        Modules.get().add(new KillAuraModule());
        Modules.get().add(new ExpAnticrashModule());
        Modules.get().add(new CrystalsOptimizerModule());
        Modules.get().add(new KeyPearlModule());
        Modules.get().add(new ExampleModule());

        Hud.get().register(WatermarkHUDElement.INFO);
        Hud.get().register(HwellTextHUDElement.INFO);
        LOG.info("Registered HUD elements");

        MeteorClient.EVENT_BUS.subscribe(new AutoEnableListener());
        LOG.info("AutoEnableListener registered!");
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(HWELLADDON_CUSTOM);
    }

    @Override
    public String getPackage() {
        return "com.hwell.hwelladdon";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("hungwhe", "hwelladdon-1.21.11");
    }
}
