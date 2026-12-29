package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.uniform.UniformShape;
import dev.vitrail.uniform.UniformCatalog.Builder;
import mobius.sgvulkanite.compat.VoxyView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "dev.vitrail.uniform.values.DhValues", remap = false)
abstract class VoxyUniformsMixin {
   @Inject(method = "register", at = @At("TAIL"))
   private static void sgvulkanite$voxy(Builder var0, CallbackInfo var1) {
      var0.add("vxRenderDistance", UniformShape.INT, (var0x, var1x) -> var1x.set(VoxyView.renderDistance()));
      var0.add("vxViewProj", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.VIEW_PROJ));
      var0.add("vxViewProjInv", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.VIEW_PROJ_INV));
      var0.add("vxViewProjPrev", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.VIEW_PROJ_PREV));
      var0.add("vxModelView", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.MODEL_VIEW));
      var0.add("vxModelViewInv", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.MODEL_VIEW_INV));
      var0.add("vxModelViewPrev", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.MODEL_VIEW_PREV));
      var0.add("vxProj", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.PROJ));
      var0.add("vxProjInv", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.PROJ_INV));
      var0.add("vxProjPrev", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.PROJ_PREV));
      var0.add("sgvk_ViewProj", UniformShape.MAT4, (var0x, var1x) -> var1x.set(VoxyView.VIEW_PROJ));
   }
}
