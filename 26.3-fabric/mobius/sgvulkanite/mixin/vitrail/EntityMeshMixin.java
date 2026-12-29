package mobius.sgvulkanite.mixin.vitrail;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import mobius.sgvulkanite.compat.ShaderPacks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.render.EntityMesh", remap = false)
abstract class EntityMeshMixin {
   @Inject(method = "movingBlock", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$lodWater(RenderPipeline var0, CallbackInfoReturnable<Boolean> var1) {
      if (!var1.getReturnValueZ() && ShaderPacks.isVitrailLod(var0)) {
         var1.setReturnValue(true);
      }
   }
}
