package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pe5bbb577.CRzWqspkuG;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
   @Inject(
      method = "renderLevel",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;resetProjectionMatrix(Lorg/joml/Matrix4f;)V", ordinal = 0)
   )
   private void sgvulkanite$captureProjection(CallbackInfo var1, @Local(ordinal = 0) Matrix4f var2) {
      SGVulkanite.setRenderProjection(var2);
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void sgvulkanite$renderStart(CallbackInfo var1) {
      CRzWqspkuG.start(0);
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void sgvulkanite$renderEnd(CallbackInfo var1) {
      CRzWqspkuG.mmwumOethC(0);
   }

   @Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
   private void sgvulkanite$testZoom(CallbackInfoReturnable<Double> var1) {
      if (SGVulkanite.testZoom != 1.0F) {
         var1.setReturnValue((Double)var1.getReturnValue() / SGVulkanite.testZoom);
      }
   }
}
