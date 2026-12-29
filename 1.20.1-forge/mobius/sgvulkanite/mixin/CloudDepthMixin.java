package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p5e399bb6.CloudDepth;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class CloudDepthMixin {
   @Inject(method = "renderClouds", at = @At("HEAD"))
   private void sgvulkanite$cloudDepth(CallbackInfo var1) {
      CloudDepth.beforeClouds(((LevelRenderer)this).m_109832_());
   }

   @Inject(method = "renderClouds", at = @At("RETURN"))
   private void sgvulkanite$cloudsDone(CallbackInfo var1) {
      CloudDepth.afterClouds();
   }
}
