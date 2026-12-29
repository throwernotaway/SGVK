package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.model.BlendMode;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.render.ColorTargets", remap = false)
abstract class VoxyBlendMixin {
   @Inject(method = "blend(Ljava/lang/String;)Ldev/vitrail/pack/model/BlendMode;", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxy(String var1, CallbackInfoReturnable<BlendMode> var2) {
      if (VitrailVoxy.ours(var1)) {
         var2.setReturnValue(VitrailVoxy.blend(var1, -1));
      }
   }

   @Inject(method = "blend(Ljava/lang/String;I)Ldev/vitrail/pack/model/BlendMode;", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxyBuffer(String var1, int var2, CallbackInfoReturnable<BlendMode> var3) {
      if (VitrailVoxy.ours(var1)) {
         var3.setReturnValue(VitrailVoxy.blend(var1, var2));
      }
   }
}
