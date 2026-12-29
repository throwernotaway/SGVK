package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.SGVulkanite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.config.BigGlobeConfig$LodRendering", remap = false)
abstract class BigGlobeLodMixin {
   @Inject(method = "renderingEnabled", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$oursDraw(CallbackInfoReturnable<Boolean> var1) {
      if (SGVulkanite.config() != null && SGVulkanite.config().enabled) {
         var1.setReturnValue(false);
      }
   }
}
