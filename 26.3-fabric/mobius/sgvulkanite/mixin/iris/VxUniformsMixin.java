package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.compat.VoxyView;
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
abstract class VxUniformsMixin {
   @Inject(method = "addNonDynamicUniforms", at = @At("HEAD"))
   private static void sgvulkanite$voxy(UniformHolder var0, IdMap var1, PackDirectives var2, FrameUpdateNotifier var3, CallbackInfo var4) {
      UniformUpdateFrequency var5 = UniformUpdateFrequency.PER_FRAME;
      var0.uniform1i(var5, "vxRenderDistance", VoxyView::renderDistance)
         .uniformMatrix(var5, "vxViewProj", () -> VoxyView.VIEW_PROJ)
         .uniformMatrix(var5, "vxViewProjInv", () -> VoxyView.VIEW_PROJ_INV)
         .uniformMatrix(var5, "vxViewProjPrev", () -> VoxyView.VIEW_PROJ_PREV)
         .uniformMatrix(var5, "vxModelView", () -> VoxyView.MODEL_VIEW)
         .uniformMatrix(var5, "vxModelViewInv", () -> VoxyView.MODEL_VIEW_INV)
         .uniformMatrix(var5, "vxModelViewPrev", () -> VoxyView.MODEL_VIEW_PREV)
         .uniformMatrix(var5, "vxProj", () -> VoxyView.PROJ)
         .uniformMatrix(var5, "vxProjInv", () -> VoxyView.PROJ_INV)
         .uniformMatrix(var5, "vxProjPrev", () -> VoxyView.PROJ_PREV);
   }
}
