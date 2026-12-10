package com.hwell.hwelladdon.mixin;

import com.hwell.hwelladdon.modules.TridentBypassModule;
import net.minecraft.class_1835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * Mixin vào TridentItem (class_1835) cho TridentBypass.
 *
 * onStoppedUsing chứa hằng số 10 (tick charge tối thiểu vanilla). Khi
 * TridentBypass bật, nhân 10 với setting scale rồi Math.max(1, ...) —
 * giảm thời gian giữ chuột để ném trident, cho phép spam nhanh hơn.
 */
@Mixin({class_1835.class})
public abstract class TridentItemMixin {
   @ModifyConstant(
      method = {"onStoppedUsing"},
      constant = {@Constant(
         intValue = 10
      )}
   )
   private int hwell$modifyMinCharge(int var1) {
      TridentBypassModule module = TridentBypassModule.get();
      return module != null && module.isActive()
         ? Math.max(1, (int) Math.round((double) var1 * module.scale.get()))
         : var1;
   }
}
