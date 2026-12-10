package com.hwell.hwelladdon.modules;

import com.hwell.hwelladdon.HwellAddon;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.meteor.MouseScrollEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.world.ChunkOcclusionEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_243;
import net.minecraft.class_2724;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_5498;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.joml.Vector3d;
import org.lwjgl.glfw.GLFW;

/**
 * hwell free cam — "Move freely."
 *
 * Camera tự do kiểu Meteor FreeCam: khi bật, đóng băng người chơi (tắt mọi
 * input WASD/jump/sneak/sprint qua w()), tách camera khỏi người chơi và di
 * chuyển camera bằng phím WASD (đọc GLFW trực tiếp qua r()/t()) + chuột
 * (MouseMixin gọi h(x, y)) + lăn chuột (v(MouseScrollEvent) đổi speed).
 * CameraMixin đọc i()/j()/l() (x/y/z) và p()/f() (yaw/pitch) mỗi frame.
 * Khi tắt: c() trả camera về người chơi, mở khoá input lại.
 */
public class FreeCamModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    /** speed — tốc độ di chuyển camera (blocks/giây, lăn chuột để đổi). */
    private final Setting<Double> speed = sgGeneral.add(new DoubleSetting.Builder()
        .name("speed")
        .description("Move freely.")
        .defaultValue(0.8)
        .range(0.05, 20.0)
        .sliderRange(0.05, 20.0)
        .build());

    /** stay-sneaking — giữ sneak nếu người chơi đang sneak. */
    private final Setting<Boolean> staySneaking = sgGeneral.add(new BoolSetting.Builder()
        .name("stay-sneaking")
        .description("Keep sneaking if already sneaking.")
        .defaultValue(true)
        .build());

    /** Vị trí camera hiện tại (x, y, z) — mixin camera đọc mỗi frame. */
    public final Vector3d pos = new Vector3d();
    /** Vị trí camera tick trước (để nội suy giữa các tick). */
    public final Vector3d lastPos = new Vector3d();
    /** Pitch camera hiện tại. */
    public float pitch;
    /** Yaw camera hiện tại. */
    public float yaw;
    /** Pitch/yaw tick trước (nội suy + trả giá trị mượt). */
    public float lastPitch;
    public float lastYaw;
    /** Vị trí chuột chuẩn hóa lần cuối (xử lý delta trong h()). */
    private double lastMouseX = -1.0;
    private double lastMouseY = -1.0;

    // Trạng thái input phím (đọc trực tiếp GLFW mỗi tick trong r()).
    private boolean pressingForward;
    private boolean pressingBack;
    private boolean pressingLeft;
    private boolean pressingRight;
    private boolean pressingUp;
    private boolean pressingDown;
    /** Người chơi có đang sneak khi bật module (giữ sneak nếu stay-sneaking). */
    private boolean wasSneaking;
    /** Camera trước khi bật (để khôi phục). */
    private class_5498 prevCamera;
    /** Thời điểm tick trước (ms) — tính delta giây cho di chuyển mượt. */
    private long lastTime;

    public FreeCamModule() {
        super(HwellAddon.HWELLADDON_CUSTOM, "hwell free cam", "Move freely.");
    }

    /** Lấy instance module (mixin dùng). */
    public static FreeCamModule get() {
        return Modules.get().get(FreeCamModule.class);
    }

    @Override
    public void onActivate() {
        if (this.mc.field_1724 == null) {
            this.toggle();
            return;
        }

        // Đóng băng người chơi: tắt input di chuyển, lưu sneak/FOV/camera cũ.
        this.wasSneaking = this.mc.field_1724.method_5715();
        this.lastTime = System.currentTimeMillis();
        this.freezeInput();
        if (this.mc.field_1769 != null) {
            this.mc.execute(this.mc.field_1769::method_3279);
        }
    }

    @Override
    public void onDeactivate() {
        this.unfreeze();
        HwellAddon.sendJoinMessage(this.mc.field_1724);
    }

    /** Mỗi tick: giữ input chốt + cập nhật vị trí/yaw/pitch camera từ phím. */
    @EventHandler
    private void onTick(Pre event) {
        if (this.mc.field_1724 == null || this.mc.field_1690 == null) return;

        this.freezeInput();
        if (this.staySneaking.get()) {
            this.mc.field_1690.field_1832.method_23481(true);
        }

        if (this.wasSneaking) {
            this.mc.field_1690.field_1832.method_23481(true);
        }
    }

    /** Rời game / nhận GameLeftEvent: reset camera rồi tắt module. */
    @EventHandler
    private void onGameLeft(GameLeftEvent event) {
        this.unfreeze();
        this.toggle();
    }

    /** Nhận packet Respawn (class_2724): reset camera + tắt module. */
    @EventHandler
    private void onPacketReceive(Receive event) {
        if (!(event.packet instanceof class_2724)) return;

        this.unfreeze();
        this.toggle();
    }

    /** Cho camera xuyên block khi FreeLook bật see-through-walls? Không — hủy occlusion để free-cam không bị block che. */
    @EventHandler
    private void onChunkOcclusion(ChunkOcclusionEvent event) {
        event.cancel();
    }

    /** Lăn chuột: đổi speed camera (chỉ khi không có screen mở). */
    @EventHandler(priority = 100)
    private void onMouseScroll(MouseScrollEvent event) {
        if (event.value == 0.0) return;
        if (this.mc.field_1755 != null) return;

        if (event.value > 0.0) {
            this.changeSpeed(1);
        } else {
            this.changeSpeed(-1);
        }
        event.cancel();
    }

    /**
     * Đóng băng input người chơi: ép mọi phím di chuyển thành false (trừ
     * sneak nếu stay-sneaking) để người chơi đứng yên khi camera bay.
     */
    private void freezeInput() {
        if (this.mc.field_1690 == null) return;

        this.mc.field_1690.field_1894.method_23481(false); // forward
        this.mc.field_1690.field_1881.method_23481(false); // back
        this.mc.field_1690.field_1849.method_23481(false); // left
        this.mc.field_1690.field_1913.method_23481(false); // right
        this.mc.field_1690.field_1903.method_23481(false); // jump
        this.mc.field_1690.field_1832.method_23481(false); // sneak
    }

    /**
     * Trả input + camera về trạng thái gốc: mở lại phím, trả camera cũ,
     * reset chuột. Gọi khi tắt module, rời game hay nhận packet respawn.
     */
    private void unfreeze() {
        if (this.mc.field_1690 == null) return;

        this.freezeInput();
        this.wasSneaking = false;
        this.lastPos.set(this.pos);
        this.lastPitch = this.pitch;
        this.lastYaw = this.yaw;
        this.lastMouseX = -1.0;
        this.lastMouseY = -1.0;
        this.mc.execute(this.mc.field_1769::method_3279);

        if (this.mc.field_1690.method_31044() != class_5498.field_26664) {
            this.mc.field_1690.method_31043(this.prevCamera == null ? class_5498.field_26664 : this.prevCamera);
        }
    }

    /** Camera position X hiện tại (mixin camera đọc, partialTicks nội suy). */
    public double l(float partialTicks) {
        return this.pos.x;
    }

    /** Camera position Y hiện tại. */
    public double i(float partialTicks) {
        return this.pos.y;
    }

    /** Camera position Z hiện tại. */
    public double j(float partialTicks) {
        return this.pos.z;
    }

    /** Yaw camera hiện tại (mixin camera đọc). */
    public double p(float partialTicks) {
        return this.yaw;
    }

    /** Pitch camera hiện tại (mixin camera đọc). */
    public double f(float partialTicks) {
        return this.pitch;
    }

    /**
     * h(x, y): nhận vị trí chuột chuẩn hóa từ MouseMixin, tính delta và xoay
     * camera theo sensitivity của game. Lần đầu chỉ ghi nhận vị trí.
     */
    public void h(double x, double y) {
        if (this.lastMouseX == -1.0) {
            this.lastMouseX = x;
            this.lastMouseY = y;
            return;
        }

        double dx = x - this.lastMouseX;
        double dy = y - this.lastMouseY;
        this.lastMouseX = x;
        this.lastMouseY = y;

        // sensitivity * 0.6 + 0.2 rồi mũ 3 * 8.0 (công thức vanilla).
        double sensitivity = (Double) this.mc.field_1690.method_42495().method_41753() * 0.6 + 0.2;
        double factor = sensitivity * sensitivity * sensitivity * 8.0;

        this.rotate(-dx * factor, -dy * factor);
    }

    /** o(yawDelta, pitchDelta): cộng dồn yaw/pitch, pitch chặt [-90, 90]. */
    public void o(double yawDelta, double pitchDelta) {
        this.lastPitch = this.pitch;
        this.lastYaw = this.yaw;
        this.yaw = class_3532.method_15393(this.yaw + (float) yawDelta);
        this.pitch = class_3532.method_15363(this.pitch + (float) pitchDelta, -90.0F, 90.0F);
    }

    /** Alias cho mixin gọi xoay: giống o(). */
    public void d(double yawDelta, double pitchDelta) {
        this.o(yawDelta, pitchDelta);
    }

    /**
     * t(): gọi mỗi frame từ CameraMixin (update HEAD) — đọc phím WASD/spaces
     * + sprint trực tiếp từ GLFW rồi di chuyển camera theo delta thời gian.
     */
    public void t() {
        if (this.mc.field_1690 == null) return;

        this.readKeys();
        this.lastPos.set(this.pos);
        this.lastPitch = this.pitch;
        this.lastYaw = this.yaw;

        long now = System.currentTimeMillis();
        float delta = (float) (now - this.lastTime) / 1000.0F;
        this.lastTime = now;
        if (delta > 0.1F) delta = 0.1F; // chặn sprint tab lag
        if (delta < 0.0F) delta = 0.0F;

        // Vector hướng nhìn theo yaw (mặt phẳng XZ) + vector trái/phải.
        class_243 vecForward = class_243.method_1030(1.0F, this.yaw);
        class_243 vecRight = class_243.method_1030(1.0F, this.yaw + 90.0F);

        double dx = 0.0;
        double dy = 0.0;
        double dz = 0.0;

        double speed = (Double) this.speed.get() * (this.pressingSprint() ? 2.0 : 1.0);

        // Trục X/Y/Z theo hướng camera (chuẩn FreeCam Meteor).
        if (this.pressingForward) {
            dx += vecForward.field_1352 * speed;
            dz += vecForward.field_1350 * speed;
        }
        if (this.pressingBack) {
            dx -= vecForward.field_1352 * speed;
            dz -= vecForward.field_1350 * speed;
        }
        if (this.pressingRight) {
            dx += vecRight.field_1352 * speed;
            dz += vecRight.field_1350 * speed;
        }
        if (this.pressingLeft) {
            dx -= vecRight.field_1352 * speed;
            dz -= vecRight.field_1350 * speed;
        }
        if (this.pressingUp) {
            dy += speed;
        }
        if (this.pressingDown) {
            dy -= speed;
        }

        this.pos.x = this.pos.x + dx * delta;
        this.pos.y = this.pos.y + dy * delta;
        this.pos.z = this.pos.z + dz * delta;
    }

    /**
     * r(): đọc trạng thái phím WASD/space/shift/sprint từ GLFW. Giữ trong
     * các boolean pressing* để t() di chuyển camera.
     */
    private void readKeys() {
        if (this.mc.field_1755 != null) return;
        if (!this.isKeyActive(GLFW.GLFW_KEY_W)) return;

        int directionMask = 0;
        if (this.g(this.mc.field_1690.field_1894)) directionMask |= 1; // forward
        if (this.g(this.mc.field_1690.field_1881)) directionMask |= 2; // back
        if (this.g(this.mc.field_1690.field_1849)) directionMask |= 4; // left
        if (this.g(this.mc.field_1690.field_1913)) directionMask |= 8; // right
        if (this.g(this.mc.field_1690.field_1903)) directionMask |= 16; // jump
        if (this.g(this.mc.field_1690.field_1832)) directionMask |= 32; // sneak

        this.pressingForward = (directionMask & 1) != 0;
        this.pressingBack = (directionMask & 2) != 0;
        this.pressingLeft = (directionMask & 4) != 0;
        this.pressingRight = (directionMask & 8) != 0;
        this.pressingUp = (directionMask & 16) != 0;
        this.pressingDown = (directionMask & 32) != 0;
    }

    /** Sprint đang giữ? (đọc trực tiếp GLFW). */
    private boolean pressingSprint() {
        return this.mc.method_22683() != null
            && GLFW.glfwGetKey(this.mc.method_22683().method_4490(), GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS;
    }

    /** Key đang được giữ vật lý (GLFW) — bỏ qua khi screen mở. */
    private boolean isKeyActive(int key) {
        return this.mc.method_22683() != null
            && GLFW.glfwGetKey(this.mc.method_22683().method_4490(), key) == GLFW.GLFW_PRESS;
    }

    /**
     * g(keyBinding): keybind đang được nhấn vật lý qua GLFW (chuột hoặc bàn
     * phím). Trả false nếu không có window hoặc keybind null.
     */
    private boolean g(class_304 keyBinding) {
        if (keyBinding == null) return false;
        if (this.mc.method_22683() == null) return false;

        class_306 boundKey = class_3675.method_15981(keyBinding.method_1428());
        if (boundKey == null) return false;

        long window = this.mc.method_22683().method_4490();
        if (boundKey.method_1442() == class_307.field_1672) {
            // Keybind trỏ chuột: đọc glfwGetMouseButton.
            return GLFW.glfwGetMouseButton(window, boundKey.method_1444()) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(window, boundKey.method_1444()) == GLFW.GLFW_PRESS;
        }

        return GLFW.glfwGetKey(window, boundKey.method_1444()) == GLFW.GLFW_PRESS;
    }

    /**
     * u(direction): lăn chuột đổi speed — mỗi bước = max(0.25, speed * 0.25),
     * chặt trong [0.05, 20] rồi ghi lại setting.
     */
    public void u(int direction) {
        double step = Math.max(0.25, (Double) this.speed.get() * 0.25);
        this.speed.set(Math.max(0.05, Math.min(20.0, (Double) this.speed.get() + direction * step)));
    }
}
