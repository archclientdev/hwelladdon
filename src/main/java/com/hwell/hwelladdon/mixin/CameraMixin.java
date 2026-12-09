package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.FreeLookModule;
import com.hwell.hwelladdon.modules.FreeCamModule;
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
      u var7 = u.e();
      if (var7 != null && var7.isActive()) {
         var7.t();
      }
   }

   @Inject(
      method = {"update"},
      at = {@At("TAIL")}
   )
   private void hwell$onUpdateTail(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      u var7 = u.e();
      if (var7 != null && var7.isActive()) {
         this.method_19322(new class_243(var7.l(var5), var7.i(var5), var7.j(var5)));
         this.method_19325((float)var7.p(var5), (float)var7.f(var5));
      } else {
         D var8 = D.b();
         if (var8 != null && var8.isActive()) {
            this.method_19325((float)var8.e(var5), (float)var8.f(var5));
         }
      }
   }

   @Inject(
      method = {"clipToSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hwell$clipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      D var3 = D.b();
      if (var3 != null && var3.isActive() && var3.h()) {
         var2.setReturnValue(var1);
      }
   }
}
