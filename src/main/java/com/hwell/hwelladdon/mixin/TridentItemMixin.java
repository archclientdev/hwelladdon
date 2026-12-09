package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.TridentBypassModule;
import net.minecraft.class_1835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({class_1835.class})
public abstract class TridentItemMixin {
   @ModifyConstant(
      method = {"onStoppedUsing"},
      constant = {@Constant(
         intValue = 10
      )}
   )
   private int hwell$modifyMinCharge(int var1) {
      e var2 = e.b();
      return var2 != null && var2.isActive() ? Math.max(1, (int)Math.round((double)var1 * (Double)var2.b.get())) : var1;
   }
}
