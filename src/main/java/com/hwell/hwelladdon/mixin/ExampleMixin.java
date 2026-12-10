package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.HwellAddon;
import net.minecraft.class_310;
import net.minecraft.class_542;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin ví dụ của template Meteor addon: log khi MinecraftClient (class_310)
 * khởi tạo xong — xác nhận mixin load thành công.
 */
@Mixin({class_310.class})
public abstract class ExampleMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void onGameLoaded(class_542 var1, CallbackInfo var2) {
      HwellAddon.LOG.info("Hello from ExampleMixin!");
   }
}
