package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.irisshaders.iris.uniforms.CameraUniforms", remap = false)
abstract class CameraUniformsMixin {
   @Inject(method = "getRenderDistanceInBlocks", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$lodFar(CallbackInfoReturnable<Integer> var0) {
      if (!ShaderPacks.voxyLodsActive()) {
         float var1 = SGVulkanite.packFar();
         if (var1 > var0.getReturnValueI()) {
            var0.setReturnValue((int)var1);
         }
      }
   }
}
