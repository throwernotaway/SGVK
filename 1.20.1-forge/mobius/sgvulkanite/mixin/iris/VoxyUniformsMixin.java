package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.compat.VoxyLods;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.properties.PackDirectives;
import net.irisshaders.iris.uniforms.FrameUpdateNotifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.irisshaders.iris.uniforms.CommonUniforms", remap = false)
abstract class VoxyUniformsMixin {
   @Inject(method = "addNonDynamicUniforms", at = @At("HEAD"))
   private static void sgvulkanite$voxy(UniformHolder var0, IdMap var1, PackDirectives var2, FrameUpdateNotifier var3, CallbackInfo var4) {
      UniformUpdateFrequency var5 = UniformUpdateFrequency.PER_FRAME;
      var0.uniform1i(var5, "vxRenderDistance", VoxyLods::renderDistance)
         .uniformMatrix(var5, "vxViewProj", () -> VoxyLods.VIEW_PROJ)
         .uniformMatrix(var5, "vxViewProjInv", () -> VoxyLods.VIEW_PROJ_INV)
         .uniformMatrix(var5, "vxViewProjPrev", () -> VoxyLods.VIEW_PROJ_PREV)
         .uniformMatrix(var5, "vxModelView", () -> VoxyLods.MODEL_VIEW)
         .uniformMatrix(var5, "vxModelViewInv", () -> VoxyLods.MODEL_VIEW_INV)
         .uniformMatrix(var5, "vxModelViewPrev", () -> VoxyLods.MODEL_VIEW_PREV)
         .uniformMatrix(var5, "vxProj", () -> VoxyLods.PROJ)
         .uniformMatrix(var5, "vxProjInv", () -> VoxyLods.PROJ_INV)
         .uniformMatrix(var5, "vxProjPrev", () -> VoxyLods.PROJ_PREV);
   }
}
