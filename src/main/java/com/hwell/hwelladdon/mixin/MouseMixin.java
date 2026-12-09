package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.FreeLookModule;
import com.hwell.hwelladdon.modules.FreeCamModule;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class MouseMixin {
   @Inject(
      method = {"onCursorPos"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hwell$onCursorPos(long var1, double var3, double var5, CallbackInfo var7) {
      u var8 = u.e();
      D var9 = D.b();
      boolean var10 = var8 != null && var8.isActive();
      boolean var11 = var9 != null && var9.isActive();
      if (var10 || var11) {
         if (var10) {
            var8.h(var3, var5);
            var7.cancel();
         } else {
            var9.l(var3, var5);
            var7.cancel();
         }
      }
   }
}
