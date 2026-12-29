package mobius.sgvulkanite.mixin;

import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import mobius.sgvulkanite.p9b923859.CgSeqsqFPP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VulkanCommandEncoder.class)
abstract class VulkanCommandEncoderMixin {
   @Inject(method = "submit", at = @At("HEAD"))
   private void sgvulkanite$submitStart(CallbackInfo var1) {
      CgSeqsqFPP.start(1);
   }

   @Inject(method = "submit", at = @At("RETURN"))
   private void sgvulkanite$submitEnd(CallbackInfo var1) {
      CgSeqsqFPP.muZqCtiSDe(1);
   }
}
