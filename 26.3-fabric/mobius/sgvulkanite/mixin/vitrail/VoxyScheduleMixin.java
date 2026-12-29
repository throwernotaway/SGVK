package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.target.TargetSchedule;
import dev.vitrail.pack.target.TargetSchedule.Bound;
import java.util.Optional;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.pack.target.TargetSchedule", remap = false)
abstract class VoxyScheduleMixin {
   @Inject(method = "step", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxy(String var1, CallbackInfoReturnable<Optional<Bound>> var2) {
      if (VitrailVoxy.ours(var1)) {
         var2.setReturnValue(VitrailVoxy.terrainStep((TargetSchedule)this));
      }
   }
}
