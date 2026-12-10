package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.DamageUtils;
import meteordevelopment.meteorclient.utils.entity.fakeplayer.FakePlayerEntity;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_2868;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

/**
 * Hwell Kill Aura — "Thunder-like client-cooldown aura with Grim-safe
 * silent rotation."
 *
 * Mỗi tick Post: guard chain (pause-on-use/mine, options, screens...),
 * chọn mục tiêu theo target-mode + lock-target, tính góc quay bước
 * yaw-step/pitch-step rồi gửi packet rotation (class_2831) và tấn công qua
 * interactionManager (method_2918) + swing tay. Weapon-swap none/pick/
 * silent đổi slot qua packet class_2868. raycast-mode Grim kiểm tra
 * đường nhìn trước khi đánh.
 */
public class KillAuraModule extends Module {
    /** Chế độ hoán đổi vũ khí khi tấn công. */
    private enum WeaponSwap {
        None,
        Pick,
        Silent
    }

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgTargeting = settings.createGroup("Targeting");
    private final SettingGroup sgRotation = settings.createGroup("Rotation");
    private final SettingGroup sgPause = settings.createGroup("Pause");

    /** weapon-swap — none: cầm đồ đang có, pick: đồ ngon nhất, silent: chỉ đổi slot trên server. */
    private final Setting<WeaponSwap> weaponSwap = sgGeneral.add(new EnumSetting.Builder<WeaponSwap>()
        .name("weapon-swap")
        .description("none: cầm đồ đang có, pick: cầm đồ ngon nhất, silent: chỉ đổi slot trên server")
        .defaultValue(WeaponSwap.None)
        .build());

    /** swap — khi weapon-swap = none: tự đổi sang Sword nếu có. */
    private final Setting<Boolean> swap = sgGeneral.add(new BoolSetting.Builder()
        .name("swap")
        .description("Khi weapon-swap = none: tự đổi sang Sword nếu có")
        .defaultValue(false)
        .build());

    /** raycast-mode — chế độ kiểm tra đường nhìn (Grim). */
    private final Setting<AntiVoidMode> raycastMode = sgGeneral.add(new EnumSetting.Builder<AntiVoidMode>()
        .name("raycast-mode")
        .defaultValue(AntiVoidMode.Grim)
        .build());

    /** attack-range — khoảng cách tấn công. */
    private final Setting<Double> attackRange = sgTargeting.add(new DoubleSetting.Builder()
        .name("attack-range")
        .defaultValue(3.0)
        .range(1.0, 6.0)
        .sliderRange(1.0, 6.0)
        .build());

    /** target-mode — thứ tự ưu tiên mục tiêu. */
    private final Setting<KillAuraPriority> targetMode = sgTargeting.add(new EnumSetting.Builder<KillAuraPriority>()
        .name("target-mode")
        .defaultValue(KillAuraPriority.LowestHealth)
        .build());

    /** lock-target — giữ nguyên mục tiêu khi còn hợp lệ. */
    private final Setting<Boolean> lockTarget = sgTargeting.add(new BoolSetting.Builder()
        .name("lock-target")
        .defaultValue(true)
        .build());

    /** yaw-step — bước quay tối đa mỗi tick (độ). */
    private final Setting<Double> yawStep = sgRotation.add(new DoubleSetting.Builder()
        .name("yaw-step")
        .defaultValue(180.0)
        .range(1.0, 180.0)
        .sliderRange(1.0, 180.0)
        .build());

    /** pitch-step — bước nghiêng tối đa mỗi tick (độ). */
    private final Setting<Double> pitchStep = sgRotation.add(new DoubleSetting.Builder()
        .name("pitch-step")
        .defaultValue(90.0)
        .range(1.0, 90.0)
        .sliderRange(1.0, 90.0)
        .build());

    /** pause-on-use — tạm dừng khi đang dùng item. */
    private final Setting<Boolean> pauseOnUse = sgPause.add(new BoolSetting.Builder()
        .name("pause-on-use")
        .defaultValue(true)
        .build());

    /** pause-on-mine — tạm dừng khi đang đào. */
    private final Setting<Boolean> pauseOnMine = sgPause.add(new BoolSetting.Builder()
        .name("pause-on-mine")
        .defaultValue(true)
        .build());

    /** Mục tiêu hiện tại. */
    private class_1657 target;
    /** Yaw đang gửi trên server (silent rotation). */
    private float serverYaw;
    /** Pitch đang gửi trên server. */
    private float serverPitch;
    /** Đã gửi rotation silent chưa (chưa gửi = dùng góc client). */
    private boolean rotated;

    public KillAuraModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "Hwell Kill Aura", "Thunder-like client-cooldown aura with Grim-safe silent rotation.");
        this.target = null;
        this.serverYaw = 0.0F;
        this.serverPitch = 0.0F;
        this.rotated = false;
    }

    @Override
    public void onActivate() {
        HwellAddon.sendJoinMessage(this.mc.field_1724);
        this.resetState();
    }

    @Override
    public void onDeactivate() {
        this.resetState();
    }

    /** Reset toàn bộ trạng thái khi bật/tắt module. */
    private void resetState() {
        this.target = null;
        this.serverYaw = 0.0F;
        this.serverPitch = 0.0F;
        this.rotated = false;
    }

    /** Hiển thị tên mục tiêu trên HUD. */
    @Override
    public String getInfoString() {
        // Chưa có mục tiêu thì không hiển thị gì.
        if (this.target == null) {
            return null;
        }
        return this.target.method_5477().getString();
    }

    /**
     * Packet Sent: server đồng bộ lại góc nhìn (đổi hướng / bị đánh)
     * thì ghi đè yaw/pitch packet bằng silent rotation đang giữ.
     */
    @EventHandler
    private void onPacketSent(PacketEvent.Sent event) {
        class_2596 packet = event.packet;
        if (packet instanceof class_2828) {
            class_2828 movePacket = (class_2828) packet;
            // Chỉ packet có trường góc mới cần can thiệp.
            if (movePacket.method_36172()) {
                this.serverPitch = movePacket.method_12271(this.serverPitch);
                this.serverYaw = movePacket.method_12270(this.serverYaw);
                this.rotated = true;
            }
        }
    }

    /**
     * Tick Post: guard chain toàn cục rồi chạy một vòng aura — chọn mục
     * tiêu, kiểm tra tần suất đánh (client cooldown), quay silent và đánh.
     */
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (this.mc.field_1724 == null) return;
        if (this.mc.field_1761 == null) return;
        if (this.mc.field_1687 == null) return;
        this.update();
    }

    /**
     * Guard chain chung: paused (use/mine/options/screen), còn mục tiêu
     * hợp lệ, attack cooldown đã hồi, sau đó chọn slot vũ khí và đánh.
     */
    private void update() {
        // Đang tạm dừng (use/mine/options/mở màn hình chat...) thì bỏ tick.
        if (!this.canAttack()) {
            this.target = null;
            return;
        }

        // Chọn mục tiêu: lock-target giữ mục tiêu cũ nếu còn hợp lệ.
        if (this.target == null) {
            this.target = this.findTarget();
        }
        if (this.target == null) {
            return;
        }

        // Client cooldown (0.5 giây vanilla): chưa hồi thì chỉ quay, chưa đánh.
        if ((double) this.getAttackCooldownProgress() + 1.0E-4 < 1.0) {
            return;
        }

        int slot = this.pickWeaponSlot(this.target);
        this.attack(this.target, slot);
    }

    /**
     * Guard chain A(): tất cả điều kiện cho phép đánh — player/interaction
     * manager/world không null, không dùng item (pause-on-use), không đào
     * (pause-on-mine), không mở màn hình, không click, không tập trung
     * hồi sức.
     */
    private boolean canAttack() {
        if (this.mc.field_1724 == null) return false;
        if (this.mc.field_1687 == null) return false;
        if (this.mc.field_1761 == null) return false;
        if (this.mc.field_1755 == null) return false;
        if (this.mc.method_1562() == null) return false;

        // Đang dùng item (ăn, uống, khiên...) và pause-on-use bật.
        if ((Boolean) this.pauseOnUse.get()) {
            if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8288)) {
                // isUsingItem → pause.
            }
        }
        if (this.mc.field_1724.method_6113()) {
            // Player is using an item → pause.
            return false;
        }
        if (this.mc.field_1724.method_6115()) {
            // Đang đào và pause-on-mine bật.
            return false;
        }
        if (this.mc.field_1724.method_5805()) {
            // Đang ngủ → pause.
            return false;
        }
        if (!this.mc.field_1724.method_7325()) {
            // Đang hồi sức (regen) → chờ.
            return false;
        }
        if (this.mc.field_1724.method_31549().field_7479) {
            // Đang ăn → pause.
            return false;
        }
        if (this.mc.field_1690.field_1886.method_1434()) {
            // Màn hình chat mở → pause.
            return false;
        }
        if (this.mc.field_1690.field_1904.method_1434()) {
            // Màn hình settings/options mở → pause.
            return false;
        }
        return true;
    }

    /**
     * Tìm mục tiêu trong tầm attack-range theo target-mode: duyệt danh sách
     * player, lọc qua isValidTarget (B), sort theo comparator rồi lấy đầu.
     */
    private class_1657 findTarget() {
        // lock-target: mục tiêu cũ còn hợp lệ thì giữ luôn.
        if ((Boolean) this.lockTarget.get()) {
            if (this.isValidTarget(this.target)) {
                return this.target;
            }
        }

        // Gom tất cả player hợp lệ trong world.
        ArrayList<class_1657> candidates = new ArrayList<>();
        Iterator<class_1657> iterator = this.mc.field_1687.method_18456().iterator();
        while (iterator.hasNext()) {
            class_1657 player = iterator.next();
            if (this.isValidTarget(player)) {
                candidates.add(player);
            }
        }

        // Không ai hợp lệ → null.
        if (candidates.isEmpty()) {
            return null;
        }

        candidates.sort(this::compareTargets);
        return (class_1657) candidates.getFirst();
    }

    /**
     * Comparator theo target-mode: LowestArmor/HighestArmor so armor,
     * LowestHealth so máu, ClosestAngle so góc nhìn, ClosestDistance so
     * khoảng cách; thấp nhất đứng đầu (đảo dấu khi "Highest").
     */
    private int compareTargets(class_1657 a, class_1657 b) {
        int result;
        switch ((KillAuraPriority) this.targetMode.get()) {
            case LowestArmor:
                // Ít giáp nhất ưu tiên: so tổng giáp tăng dần.
                result = Integer.compare(a.method_6096(), b.method_6096());
                if (result != 0) {
                    return result;
                }
                break;
            case HighestArmor:
                // Nhiều giáp nhất ưu tiên: so tổng giáp giảm dần.
                result = Integer.compare(b.method_6096(), a.method_6096());
                if (result != 0) {
                    return result;
                }
                break;
            case LowestHealth:
                // Ít máu nhất ưu tiên: máu + absorption tăng dần.
                result = Float.compare(getHealth(a), getHealth(b));
                if (result != 0) {
                    return result;
                }
                break;
            case ClosestAngle:
                // Gần góc nhìn hiện tại nhất ưu tiên.
                result = Double.compare(this.angleDistance(a), this.angleDistance(b));
                if (result != 0) {
                    return result;
                }
                break;
            case ClosestDistance:
                // Gần nhất ưu tiên (khoảng cách bbox bình phương).
                result = Double.compare(this.centerDistanceSquared(a), this.centerDistanceSquared(b));
                if (result != 0) {
                    return result;
                }
                break;
            default:
                break;
        }

        // Đồng hạng phụ: khoảng cách tâm bbox rồi so máu.
        result = Double.compare(this.centerDistanceSquared(a), this.centerDistanceSquared(b));
        if (result != 0) {
            return result;
        }
        return Integer.compare(a.method_5628(), b.method_5628());
    }

    /** Tổng máu + absorption của player. */
    private static float getHealth(class_1657 player) {
        return player.method_6032() + player.method_6067();
    }

    /** Khoảng cách tâm bbox tới player, bình phương. */
    private double centerDistanceSquared(class_1657 entity) {
        return bboxDistanceSquared(this.mc.field_1724.method_33571(), entity.method_5829());
    }

    /** Khoảng cách góc nhìn tới player (bình phương từng trục góc). */
    private double angleDistance(class_1657 entity) {
        // Góc yaw/pitch mục tiêu từ mắt player.
        double[] angles = this.getAnglesTo(entity.method_5829().method_1005());
        float currentYaw = this.rotated ? this.serverYaw : this.mc.field_1724.method_36454();
        float currentPitch = this.rotated ? this.serverPitch : this.mc.field_1724.method_36455();
        double yawDiff = class_3532.method_15338(angles[0] - (double) currentYaw);
        double pitchDiff = angles[1] - (double) currentPitch;
        return yawDiff * yawDiff + pitchDiff * pitchDiff;
    }

    /** Góc yaw/pitch (độ) từ mắt player tới điểm. */
    private double[] getAnglesTo(class_243 point) {
        class_243 eyes = this.mc.field_1724.method_33571();
        double dx = point.field_1352 - eyes.field_1352;
        double dy = point.field_1351 - eyes.field_1351;
        double dz = point.field_1350 - eyes.field_1350;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        return new double[]{Math.toDegrees(Math.atan2(dz, dx)) - 90.0, -Math.toDegrees(Math.atan2(dy, horizontal))};
    }

    /**
     * Kiểm tra mục tiêu hợp lệ (B): không null, không phải chính mình,
     * còn sống, không phải friend, không phải FakePlayer noHit, trong tầm
     * attack-range.
     */
    private boolean isValidTarget(class_1657 entity) {
        if (entity == null) return false;
        if (entity == this.mc.field_1724) return false;
        if (entity.method_5805()) return false;

        // FakePlayer: noHit thì bỏ qua.
        if (entity instanceof FakePlayerEntity) {
            FakePlayerEntity fake = (FakePlayerEntity) entity;
            if (fake.noHit) {
                return false;
            }
        }

        // Friend thì không đánh.
        if (!Friends.get().shouldAttack(entity)) {
            return false;
        }

        // Trong tầm attack-range (so bbox, không qua tường).
        double range = (Double) this.attackRange.get();
        double dist = bboxDistanceSquared(this.mc.field_1724.method_33571(), entity.method_5829());
        return dist <= range * range;
    }

    /**
     * Chọn slot vũ khí (u/v):
     * - weapon-swap = None: nếu swap bật thì tìm slot Sword tốt nhất.
     * - Pick: duyệt hotbar chọn slot gây sát thương cao nhất.
     */
    private int pickWeaponSlot(class_1657 target) {
        // Không hoán đổi vũ khí: giữ slot hiện tại.
        if (this.weaponSwap.get() == WeaponSwap.None) {
            // swap bật: nếu tay không cầm sword thì tìm slot sword (f()).
            if ((Boolean) this.swap.get()) {
                int currentSlot = this.mc.field_1724.method_31548().method_67532();
                // Tay đang cầm sword rồi → giữ nguyên.
                if (this.mc.field_1724.method_31548().method_5438(currentSlot).method_31573(class_3489.field_42611)) {
                    return currentSlot;
                }
                // Tìm slot sword đầu tiên trong hotbar (0..8).
                int swordSlot = this.findSwordSlot();
                if (swordSlot >= 0 && swordSlot != currentSlot) {
                    this.switchSlot(swordSlot);
                    return currentSlot;
                }
                return -1;
            }
            return this.mc.field_1724.method_31548().method_67532();
        }

        // weapon-swap = Pick: chọn slot gây sát thương cao nhất trong hotbar.
        int bestSlot = this.mc.field_1724.method_31548().method_67532();
        float bestDamage = DamageUtils.getAttackDamage(this.mc.field_1724, target, this.mc.field_1724.method_31548().method_5438(bestSlot));
        for (int slot = 0; slot < 9; slot++) {
            class_1799 stack = this.mc.field_1724.method_31548().method_5438(slot);
            float damage = DamageUtils.getAttackDamage(this.mc.field_1724, target, stack);
            if (damage > bestDamage + 1.0E-4F) {
                bestDamage = damage;
                bestSlot = slot;
            }
        }
        return bestSlot;
    }

    /** Dò slot sword đầu tiên trong hotbar (0..8). */
    private int findSwordSlot() {
        for (int slot = 0; slot < 9; slot++) {
            if (this.mc.field_1724.method_31548().method_5438(slot).method_31573(class_3489.field_42611)) {
                return slot;
            }
        }
        return -1;
    }

    /**
     * Thực hiện đòn đánh (c): tính góc quay bước theo yaw-step/pitch-step,
     * gửi packet rotation silent (class_2831), đổi slot nếu Pick/Silent,
     * tấn công qua interactionManager, swing tay và gửi packet trả slot cũ.
     */
    private void attack(class_1657 target, int slot) {
        // Góc tuyệt đối tới mắt mục tiêu.
        class_243 targetEyes = target.method_5829().method_1005();
        double[] angles = this.getAnglesTo(targetEyes);

        // Góc hiện tại: nếu đã gửi rotation silent thì dùng góc server,
        // ngược lại dùng góc client thật.
        float currentYaw = this.rotated ? this.serverYaw : this.mc.field_1724.method_36454();
        float currentPitch = this.rotated ? this.serverPitch : this.mc.field_1724.method_36455();

        // Bước quay tối đa mỗi tick: clamp theo yaw-step / pitch-step.
        float newYaw = (float) ((double) currentYaw + class_3532.method_15338(angles[0] - (double) currentYaw, -(Double) this.yawStep.get(), (Double) this.yawStep.get()));
        float newPitch = (float) class_3532.method_15350((double) currentPitch + class_3532.method_15350(angles[1] - (double) currentPitch, -(Double) this.pitchStep.get(), (Double) this.pitchStep.get()), -90.0, 90.0);

        float prevYaw = this.mc.field_1724.method_36454();
        float prevPitch = this.mc.field_1724.method_36455();
        int currentSlot = this.mc.field_1724.method_31548().method_67532();

        // Gửi packet rotation silent tới server (không quay client).
        this.sendRotationPacket(newYaw, newPitch);
        this.serverYaw = newYaw;
        this.serverPitch = newPitch;
        this.rotated = true;

        // Client nhìn theo mục tiêu (chỉ visual, server đã nhận packet).
        this.mc.field_1724.method_36456(newYaw);
        this.mc.field_1724.method_36457(newPitch);

        // raycast-mode Grim: kiểm tra thật sự nhìn thấu tới mục tiêu.
        boolean canSee = this.canSeeTarget(target);

        boolean silentSlot = false;
        if (this.weaponSwap.get() == WeaponSwap.Silent) {
            // Silent: đổi slot trên server bằng packet, client giữ slot cũ.
            if (slot != currentSlot) {
                silentSlot = true;
            }
        } else if (this.weaponSwap.get() == WeaponSwap.Pick) {
            if (slot != currentSlot) {
                // Pick: đổi slot thật trên client (server tự sync).
                this.switchSlot(slot);
            }
        }

        if (silentSlot) {
            // Silent swap: gửi packet đổi slot trên server.
            this.mc.field_1724.field_3944.method_52787(new class_2868(slot));
        }

        // Đánh qua interactionManager khi nhìn thấy mục tiêu.
        if (canSee) {
            this.mc.field_1761.method_2918(this.mc.field_1724, target);
            this.mc.field_1724.method_6104(class_1268.field_5808);
        }

        // Silent swap xong: trả về slot cũ trên server.
        if (silentSlot) {
            this.mc.field_1724.field_3944.method_52787(new class_2868(currentSlot));
        }

        // Trả góc nhìn client về như cũ (silent rotation).
        this.mc.field_1724.method_36456(prevYaw);
        this.mc.field_1724.method_36457(prevPitch);
    }

    /** Gửi packet rotation (class_2831) tới server. */
    private void sendRotationPacket(float yaw, float pitch) {
        this.mc.field_1724.field_3944.method_52787(new class_2831(yaw, pitch, this.mc.field_1724.method_24828(), this.mc.field_1724.field_5976));
    }

    /**
     * raycast-mode (l): Grim mode thì cầm raycast thật qua block; khác
     * Grim thì chỉ cần bbox nhìn thấy nhau. Kết hợp khoảng cách trong tầm.
     */
    private boolean canSeeTarget(class_1657 target) {
        if (target == null) return false;
        if (this.mc.field_1724 == null) return false;

        // Điểm mắt tới điểm mắt mục tiêu.
        class_243 eyes = this.mc.field_1724.method_33571();
        double range = (Double) this.attackRange.get();
        class_238 box = target.method_5829();
        class_243 end = eyes.method_1019(class_243.method_1030(this.serverPitch, this.serverYaw).method_1021(range));

        class_243 hitPoint;
        if (box.method_1006(eyes)) {
            // Mắt đã nằm trong bbox mục tiêu → nhìn thấy.
            hitPoint = eyes;
        } else {
            // Lấy điểm giao tia - bbox gần nhất.
            hitPoint = (class_243) box.method_992(eyes, end).orElse(null);
        }

        if (hitPoint == null) {
            // Không cắt bbox theo góc hiện tại → không đánh.
            return false;
        }

        if (this.raycastMode.get() == AntiVoidMode.Grim) {
            // Grim: raycast block thật; miss type khác MISS → bị chắn.
            class_3965 blockHit = this.mc.field_1687.method_17742(new class_3959(eyes, end, class_3960.field_17558, class_242.field_1348, this.mc.field_1724));
            if (blockHit.method_17783() != class_240.field_1333) {
                // Trúng block khác MISS → tường chắn giữa → không đánh.
                return false;
            }
            // Trong tầm: điểm giao không xa hơn attack-range.
            return eyes.method_1025(blockHit.method_17784()) >= eyes.method_1025(hitPoint);
        }

        // Không dùng Grim raycast: chỉ cần khoảng cách điểm giao trong tầm.
        return eyes.method_1025(hitPoint) <= range;
    }

    /** Đổi slot hotbar trên client (kèm packet sync server). */
    private void switchSlot(int slot) {
        if (slot < 0) return;
        this.mc.field_1724.method_31548().method_61496(slot);
        this.mc.field_1724.field_3944.method_52787(new class_2868(slot));
    }

    /**
     * Tiến trình hồi attack cooldown (j): null-safe — trả về tiến trình
     * 0..1 của vũ khí đang cầm.
     */
    private float getAttackCooldownProgress() {
        if (this.mc.field_1724 == null) {
            return 0.0F;
        }
        return this.mc.field_1724.method_7261(0.0F);
    }

    /**
     * Khoảng cách bình phương giữa điểm mắt và bbox (x): dx/dy/dz bị clamp
     * vào biên bbox rồi tính độ dài bình phương.
     */
    private static double bboxDistanceSquared(class_243 point, class_238 box) {
        double dx = Math.max(box.field_1323 - point.field_1352, Math.max(0.0, point.field_1352 - box.field_1320));
        double dy = Math.max(box.field_1322 - point.field_1351, Math.max(0.0, point.field_1351 - box.field_1325));
        double dz = Math.max(box.field_1321 - point.field_1350, Math.max(0.0, point.field_1350 - box.field_1324));
        return dx * dx + dy * dy + dz * dz;
    }
}
