package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.target.SamplerPlan.Kind;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.pack.target.SamplerPlan", remap = false)
abstract class VoxySamplerPlanMixin {
   @Inject(method = "classify(Ljava/lang/String;)Ldev/vitrail/pack/target/SamplerPlan$Kind;", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$voxy(String var0, CallbackInfoReturnable<Kind> var1) {
      if (VitrailVoxy.depthSampler(var0)) {
         var1.setReturnValue(Kind.DISTANT_DEPTH);
      }
   }
}
