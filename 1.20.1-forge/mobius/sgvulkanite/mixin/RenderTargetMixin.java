package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import mobius.sgvulkanite.blaze.CQcDjRsAXb;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderTarget.class)
abstract class RenderTargetMixin {
   @Shadow
   public abstract int m_83975_();

   @Shadow
   public abstract int m_83980_();

   @Inject(method = "destroyBuffers", at = @At("HEAD"))
   private void sgvulkanite$forget(CallbackInfo var1) {
      CQcDjRsAXb.mrEleObPVp(this.m_83975_());
      CQcDjRsAXb.mrEleObPVp(this.m_83980_());
   }
}
