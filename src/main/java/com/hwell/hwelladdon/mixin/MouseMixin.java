package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.FreeCamModule;
import com.hwell.hwelladdon.modules.FreeLookModule;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin vào Mouse (class_312) cho FreeCam + FreeLook.
 *
 * onCursorPos HEAD: khi FreeCam hoặc FreeLook đang bật, chặn xử lý chuột
 * mặc định và chuyển vị trí chuột vào h(x, y)/l(x, y) của module để xoay
 * camera tự do thay vì xoay đầu người chơi.
 */
@Mixin({class_312.class})
public abstract class MouseMixin {
   @Inject(
      method = {"onCursorPos"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hwell$onCursorPos(long var1, double var3, double var5, CallbackInfo var7) {
      FreeCamModule freeCam = FreeCamModule.get();
      FreeLookModule freeLook = FreeLookModule.get();
      boolean freeCamActive = freeCam != null && freeCam.isActive();
      boolean freeLookActive = freeLook != null && freeLook.isActive();
      if (freeCamActive || freeLookActive) {
         if (freeCamActive) {
            freeCam.h(var3, var5);
            var7.cancel();
         } else {
            freeLook.l(var3, var5);
            var7.cancel();
         }
      }
   }
}
