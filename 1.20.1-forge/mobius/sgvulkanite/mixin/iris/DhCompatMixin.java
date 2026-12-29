package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.compat.DhLods;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.irisshaders.iris.compat.dh.DHCompat", remap = false)
abstract class DhCompatMixin {
   @Inject(method = "getNearPlane", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$near(CallbackInfoReturnable<Float> var0) {
      if (DhLods.current() != null) {
         var0.setReturnValue(DhLods.nearPlane());
      }
   }

   @Inject(method = "getFarPlane", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$far(CallbackInfoReturnable<Float> var0) {
      if (DhLods.current() != null) {
         var0.setReturnValue(DhLods.farPlane());
      }
   }

   @Inject(method = "getRenderDistance", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$renderDistance(CallbackInfoReturnable<Integer> var0) {
      if (DhLods.current() != null) {
         var0.setReturnValue(DhLods.renderDistance());
      }
   }

   @Inject(method = "getProjection", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$projection(CallbackInfoReturnable<Matrix4f> var0) {
      if (DhLods.current() != null) {
         var0.setReturnValue(new Matrix4f(DhLods.PROJ));
      }
   }

   @Inject(method = "getDepthTex", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$depth(CallbackInfoReturnable<Integer> var1) {
      var1.setReturnValue(DhLods.depthTexture(false));
   }

   @Inject(method = "getDepthTexNoTranslucent", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$depthOpaque(CallbackInfoReturnable<Integer> var1) {
      var1.setReturnValue(DhLods.depthTexture(true));
   }
}
