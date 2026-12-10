package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_274;
import net.minecraft.class_275;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import net.minecraft.class_8646;
import net.minecraft.class_9014;
import net.minecraft.class_9022;

/**
 * hwell-fake-scoreboard — "Thay thế bảng điểm bên phải bằng số liệu ảo."
 *
 * Mỗi 500ms (tick Post): tạo sidebar objective "hwell_fakesb" trên
 * scoreboard của world, set title, ghi các dòng MONEY/SHARD/KILLS/
 * DEATHS/KEY/PLAYED/TEAM + footer theo settings; dòng hiển thị qua các
 * team "hwell_sb_N" với prefix icon + suffix giá trị ảo. Tham gia lại
 * server thì reset toàn bộ.
 */
public class FakeScoreboardModule extends Module {
    /** Tên objective sidebar giả. */
    private static final String OBJECTIVE_NAME = "hwell_fakesb";
    /** Tiền tố tên team dòng giả. */
    private static final String TEAM_PREFIX = "hwell_sb_";

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgLines = settings.createGroup("Lines");

    /** title — chữ trên cùng bảng. */
    public final Setting<String> title = sgGeneral.add(new StringSetting.Builder()
        .name("title")
        .description("Chữ ở trên cùng bảng.")
        .defaultValue("KING5HP")
        .build());

    /** footer — chữ dưới cùng bảng. */
    public final Setting<String> footer = sgGeneral.add(new StringSetting.Builder()
        .name("footer")
        .defaultValue("KINGMC.VN (33ms)")
        .build());

    /** money — hiện dòng tiền? */
    public final Setting<Boolean> money = sgLines.add(new BoolSetting.Builder()
        .name("money")
        .defaultValue(true)
        .build());

    /** money-amount — giá trị tiền ảo. */
    public final Setting<String> moneyAmount = sgLines.add(new StringSetting.Builder()
        .name("money-amount")
        .defaultValue("28.43M")
        .visible(this.money::get)
        .build());

    /** shards — hiện dòng shards? */
    public final Setting<Boolean> shards = sgLines.add(new BoolSetting.Builder()
        .name("shards")
        .defaultValue(true)
        .build());

    /** shards-amount — giá trị shards ảo. */
    public final Setting<String> shardsAmount = sgLines.add(new StringSetting.Builder()
        .name("shards-amount")
        .defaultValue("120")
        .visible(this.shards::get)
        .build());

    /** kills — hiện dòng kills? */
    public final Setting<Boolean> kills = sgLines.add(new BoolSetting.Builder()
        .name("kills")
        .defaultValue(true)
        .build());

    /** kills-amount — giá trị kills ảo. */
    public final Setting<String> killsAmount = sgLines.add(new StringSetting.Builder()
        .name("kills-amount")
        .defaultValue("23")
        .visible(this.kills::get)
        .build());

    /** deaths — hiện dòng deaths? */
    public final Setting<Boolean> deaths = sgLines.add(new BoolSetting.Builder()
        .name("deaths")
        .defaultValue(true)
        .build());

    /** deaths-amount — giá trị deaths ảo. */
    public final Setting<String> deathsAmount = sgLines.add(new StringSetting.Builder()
        .name("deaths-amount")
        .defaultValue("32")
        .visible(this.deaths::get)
        .build());

    /** key — hiện dòng key? */
    public final Setting<Boolean> key = sgLines.add(new BoolSetting.Builder()
        .name("key")
        .defaultValue(true)
        .build());

    /** key-amount — giá trị key ảo. */
    public final Setting<String> keyAmount = sgLines.add(new StringSetting.Builder()
        .name("key-amount")
        .defaultValue("51m 59s")
        .visible(this.key::get)
        .build());

    /** playtime — hiện dòng playtime? */
    public final Setting<Boolean> playtime = sgLines.add(new BoolSetting.Builder()
        .name("playtime")
        .defaultValue(true)
        .build());

    /** playtime-amount — giá trị playtime ảo. */
    public final Setting<String> playtimeAmount = sgLines.add(new StringSetting.Builder()
        .name("playtime-amount")
        .defaultValue("0d 7h")
        .visible(this.playtime::get)
        .build());

    /** team — hiện dòng team? */
    public final Setting<Boolean> team = sgLines.add(new BoolSetting.Builder()
        .name("team")
        .defaultValue(true)
        .build());

    /** team-amount — giá trị team ảo. */
    public final Setting<String> teamAmount = sgLines.add(new StringSetting.Builder()
        .name("team-amount")
        .defaultValue("")
        .visible(this.team::get)
        .build());

    /** Objective sidebar đã tạo. */
    private class_266 sidebar;
    /** Objective sidebar cũ của server (để trả lại khi tắt). */
    private class_266 oldSidebar;
    /** Tên các dòng đã tạo (để dọn khi rebuild). */
    private final List<String> createdLines;

    public FakeScoreboardModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell-fake-scoreboard", "Thay thế bảng điểm bên phải bằng số liệu ảo.");
        this.createdLines = new ArrayList<>();
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        // Bắt đầu rebuild ngay lần đầu.
        this.lastRender = System.currentTimeMillis() - 1000L;
    }

    @Override
    public void onDeactivate() {
        this.restoreScoreboard();
    }

    /** Thời điểm render lần trước (throttle 500ms). */
    private long lastRender;

    /**
     * Tick Post (q): throttle 500ms giữa các lần rebuild bảng điểm để
     * không spam scoreboard mỗi tick.
     */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1687 == null) {
            return;
        }
        long now = System.currentTimeMillis();
        // Chưa đủ 500ms kể từ lần trước → thôi.
        if (now - this.lastRender < 500L) {
            return;
        }
        this.lastRender = now;
        this.rebuildScoreboard();
    }

    /** Tham gia server lại (l): reset toàn bộ objective đã tạo. */
    @EventHandler
    private void onGameJoined(GameJoinedEvent event) {
        this.sidebar = null;
        this.oldSidebar = null;
        this.createdLines.clear();
        this.lastRender = System.currentTimeMillis();
    }

    /**
     * Rebuild bảng điểm giả (b): lấy scoreboard world, lưu sidebar cũ của
     * server, tạo objective "hwell_fakesb" làm sidebar mới, ghi từng dòng
     * giá trị ảo qua team + set display slot.
     */
    private void rebuildScoreboard() {
        class_269 scoreboard = this.mc.field_1687.method_8428();

        // Ghi nhớ sidebar cũ của server để trả lại khi tắt module.
        class_266 serverObjective = scoreboard.method_1189(class_8646.field_45157);
        if (serverObjective != null && !serverObjective.method_1113().equals(OBJECTIVE_NAME)) {
            this.oldSidebar = serverObjective;
        }

        // Xóa objective cũ của module nếu còn (rebuild sạch).
        class_266 existing = scoreboard.method_1170(OBJECTIVE_NAME);
        if (existing != null) {
            scoreboard.method_1194(existing);
        }

        // Tạo objective mới làm sidebar: title từ setting.
        this.sidebar = scoreboard.method_1168(
            OBJECTIVE_NAME,
            class_274.field_1239,
            class_2561.method_43470((String) this.title.get()),
            class_275.field_24360,
            true,
            class_9022.field_45155
        );
        scoreboard.method_1158(class_8646.field_45157, this.sidebar);

        // Dọn các dòng đã tạo lần trước.
        this.removeAllLines(scoreboard);

        // Tạo các dòng theo settings, thứ tự hiển thị từ dưới lên.
        List<class_5250> lines = this.buildLines();
        for (int i = 0; i < lines.size(); i++) {
            String lineName = TEAM_PREFIX + i;
            this.createdLines.add(lineName);
            class_268 score = scoreboard.method_1153(lineName);
            if (score == null) {
                score = scoreboard.method_1171(lineName);
            }
            score.method_1138(lines.get(i));
            // Điểm số hiển thị thứ tự dòng: 15 - i.
            class_9014 scoreDisplay = scoreboard.method_1180(() -> "§" + Integer.toHexString(i % 16), this.sidebar);
            scoreDisplay.method_55410(lines.size() - i);
            scoreboard.method_1172(lineName, score);
        }
    }

    /**
     * Dựng danh sách dòng bảng điểm (a): theo settings bật/tắt từng dòng,
     * mỗi dòng gồm icon màu + giá trị ảo; dòng đầu là title.
     */
    private List<class_5250> buildLines() {
        ArrayList<class_5250> lines = new ArrayList<>();

        // MONEY: icon $ vàng.
        if ((Boolean) this.money.get()) {
            String amount = (String) this.moneyAmount.get();
            lines.add(this.styledLine("$ ", 0xFFFF55).method_10852(this.styledText("MONEY " + amount)));
        }
        // SHARD: icon ★ vàng.
        if ((Boolean) this.shards.get()) {
            String amount = (String) this.shardsAmount.get();
            lines.add(this.styledLine("★ ", 0xFFAA00).method_10852(this.styledText("SHARD " + amount)));
        }
        // KILLS: icon ⚔ đỏ.
        if ((Boolean) this.kills.get()) {
            String amount = (String) this.killsAmount.get();
            lines.add(this.styledLine("⚔ ", 0xFF5555).method_10852(this.styledText("KILLS " + amount)));
        }
        // DEATHS: icon ☠ xám.
        if ((Boolean) this.deaths.get()) {
            String amount = (String) this.deathsAmount.get();
            lines.add(this.styledLine("☠ ", 0xAAAAAA).method_10852(this.styledText("DEATHS " + amount)));
        }
        // KEY: icon 🔑 xanh dương.
        if ((Boolean) this.key.get()) {
            String amount = (String) this.keyAmount.get();
            lines.add(this.styledLine("🔑 ", 0x55FFFF).method_10852(this.styledText("KEY " + amount)));
        }
        // PLAYED: icon ⏱ xanh lá.
        if ((Boolean) this.playtime.get()) {
            String amount = (String) this.playtimeAmount.get();
            lines.add(this.styledLine("⏱ ", 0x55FF55).method_10852(this.styledText("PLAYED " + amount)));
        }
        // TEAM: icon ⚑ trắng.
        if ((Boolean) this.team.get()) {
            String amount = (String) this.teamAmount.get();
            lines.add(this.styledLine("⚑ ", 0xFFFFFF).method_10852(this.styledText("TEAM " + amount)));
        }

        // Dòng trống phân cách + footer.
        if (!lines.isEmpty()) {
            lines.add(class_2561.method_43470(" "));
        }
        lines.add(this.styledLine((String) this.footer.get(), 0xFF5555));
        return lines;
    }

    /**
     * Tạo text component 1 dòng (n): text + màu chữ (color từ RGB int).
     */
    private class_5250 styledLine(String text, int color) {
        return class_2561.method_43470(text).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(color)));
    }

    /** Tạo text component trắng cho phần giá trị (c). */
    private class_5250 styledText(String text) {
        return this.styledLine(text, 0xFFFFFF);
    }

    /**
     * Xóa hết các dòng đã tạo (r): remove score từng team name, bọc
     * try-catch vì server có thể đã tự dọn.
     */
    private void removeAllLines(class_269 scoreboard) {
        Iterator<String> iterator = this.createdLines.iterator();
        while (iterator.hasNext()) {
            String lineName = iterator.next();
            try {
                class_268 score = scoreboard.method_1153(lineName);
                if (score != null) {
                    scoreboard.method_1191(score);
                }
            } catch (Exception ignored) {
                // Score không tồn tại: bỏ qua.
            }
        }
        this.createdLines.clear();
    }

    /**
     * Trả bảng điểm về như cũ (f): xóa sidebar giả, trả sidebar cũ của
     * server, dọn các dòng.
     */
    private void restoreScoreboard() {
        if (this.mc.field_1687 == null) {
            this.sidebar = null;
            this.oldSidebar = null;
            this.createdLines.clear();
            return;
        }
        class_269 scoreboard = this.mc.field_1687.method_8428();

        // Xóa các dòng giả.
        this.removeAllLines(scoreboard);

        // Xóa sidebar giả của module.
        if (this.sidebar != null) {
            scoreboard.method_1194(this.sidebar);
            this.sidebar = null;
        }

        // Trả sidebar cũ của server.
        if (this.oldSidebar != null) {
            scoreboard.method_1158(class_8646.field_45157, this.oldSidebar);
            this.oldSidebar = null;
        }
    }
}
