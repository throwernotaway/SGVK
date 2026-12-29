package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p9b923859.CgSeqsqFPP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.mojang.renderpearl.backend.vulkan.VulkanQueue$Submission")
abstract class VulkanQueueSubmissionMixin {
   @Inject(method = "close", at = @At("HEAD"))
   private void sgvulkanite$closeStart(CallbackInfo var1) {
      CgSeqsqFPP.start(4);
   }

   @Inject(method = "close", at = @At("RETURN"))
   private void sgvulkanite$closeEnd(CallbackInfo var1) {
      CgSeqsqFPP.muZqCtiSDe(4);
   }
}
