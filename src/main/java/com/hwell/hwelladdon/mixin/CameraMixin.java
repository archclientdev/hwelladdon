package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.FreeCamModule;
import com.hwell.hwelladdon.modules.FreeLookModule;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixin vào Camera (class_4184) cho FreeCam + FreeLook.
 *
 * - update HEAD: gọi FreeCam.t() để di chuyển camera free-cam mỗi frame.
 * - update TAIL: nếu FreeCam bật, đẩy vị trí/yaw/pitch camera vào
 *   method_19322/method_19325; ngược lại nếu FreeLook bật, chỉ thay
 *   yaw/pitch camera.
 * - clipToSpace HEAD: FreeCam đang bật → trả khoảng cách clip nguyên bản
 *   (camera tự do không bị đẩy sát block phía sau người chơi).
 */
@Mixin({class_4184.class})
public abstract class CameraMixin {
   @Shadow
   protected abstract void method_19322(class_243 var1);

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Inject(
      method = {"update"},
      at = {@At("HEAD")}
   )
   private void hwell$onUpdateHead(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      FreeCamModule freeCam = FreeCamModule.get();
      if (freeCam != null && freeCam.isActive()) {
         freeCam.t();
      }
   }

   @Inject(
      method = {"update"},
      at = {@At("TAIL")}
   )
   private void hwell$onUpdateTail(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      FreeCamModule freeCam = FreeCamModule.get();
      if (freeCam != null && freeCam.isActive()) {
         this.method_19322(new class_243(freeCam.l(var5), freeCam.i(var5), freeCam.j(var5)));
         this.method_19325((float) freeCam.p(var5), (float) freeCam.f(var5));
      } else {
         FreeLookModule freeLook = FreeLookModule.get();
         if (freeLook != null && freeLook.isActive()) {
            this.method_19325((float) freeLook.e(var5), (float) freeLook.f(var5));
         }
      }
   }

   @Inject(
      method = {"clipToSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hwell$clipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      FreeLookModule freeLook = FreeLookModule.get();
      if (freeLook != null && freeLook.isActive() && freeLook.seeThroughWalls()) {
         var2.setReturnValue(var1);
      }
   }
}
