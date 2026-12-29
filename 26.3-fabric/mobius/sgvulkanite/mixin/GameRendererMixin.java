package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CgSeqsqFPP;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;setProjectionMatrix(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/ProjectionType;)V"
      )
   )
   private void sgvulkanite$captureProjection(CallbackInfo var1, @Local Matrix4f var2) {
      SGVulkanite.setRenderProjection(var2);
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void sgvulkanite$renderStart(CallbackInfo var1) {
      CgSeqsqFPP.start(0);
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void sgvulkanite$renderEnd(CallbackInfo var1) {
      CgSeqsqFPP.muZqCtiSDe(0);
   }

   @ModifyExpressionValue(
      method = "extractOptions",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0),
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;chunkSectionFadeInTime()Lnet/minecraft/client/OptionInstance;"))
   )
   private Object sgvulkanite$noChunkFade(Object var1) {
      return SGVulkanite.chunkFade(var1);
   }
}
