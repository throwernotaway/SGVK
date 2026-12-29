package mobius.sgvulkanite.mixin.vitrail;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "dev.vitrail.render.ViewMatrices", remap = false)
abstract class ViewMatricesMixin {
   @ModifyVariable(method = "advance", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private float sgvulkanite$lodFar(float var1) {
      return VitrailVoxy.current() != null ? var1 : Math.max(var1, SGVulkanite.packFar());
   }
}
