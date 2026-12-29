package mobius.sgvulkanite.mixin;

import com.mojang.renderpearl.backend.vulkan.VulkanGpuSurface;
import mobius.sgvulkanite.p9b923859.CgSeqsqFPP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VulkanGpuSurface.class)
abstract class VulkanGpuSurfaceMixin {
   @Inject(method = "acquireNextTexture", at = @At("HEAD"))
   private void sgvulkanite$acquireStart(CallbackInfo var1) {
      CgSeqsqFPP.start(2);
   }

   @Inject(method = "acquireNextTexture", at = @At("RETURN"))
   private void sgvulkanite$acquireEnd(CallbackInfo var1) {
      CgSeqsqFPP.muZqCtiSDe(2);
   }

   @Inject(method = "present", at = @At("HEAD"))
   private void sgvulkanite$presentStart(CallbackInfo var1) {
      CgSeqsqFPP.start(3);
   }

   @Inject(method = "present", at = @At("RETURN"))
   private void sgvulkanite$presentEnd(CallbackInfo var1) {
      CgSeqsqFPP.muZqCtiSDe(3);
   }
}
