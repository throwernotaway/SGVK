package mobius.sgvulkanite.mixin;

import java.util.ArrayList;
import java.util.List;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "mobius.deeptime.worldgen.macro.RiverNetwork", remap = false)
abstract class DeeptimeRiversMixin {
   @Inject(method = "basinAt", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$noBasinFar(double var1, double var3, CallbackInfoReturnable<Object> var5) {
      if (CPxCaHxYRh.here()) {
         var5.setReturnValue(null);
      }
   }

   @Inject(method = "basinsIn", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$noBasinsFar(double var1, double var3, double var5, double var7, CallbackInfoReturnable<List<Object>> var9) {
      if (CPxCaHxYRh.here()) {
         var9.setReturnValue(new ArrayList());
      }
   }
}
