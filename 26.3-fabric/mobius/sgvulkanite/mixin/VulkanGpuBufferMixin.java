package mobius.sgvulkanite.mixin;

import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import mobius.sgvulkanite.p07a3b245.CKvDuGgIRj;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer$Direct")
abstract class VulkanGpuBufferMixin extends VulkanGpuBuffer {
   @Shadow
   private boolean closed;

   private VulkanGpuBufferMixin(long var1, int var3, long var4) {
      super(var1, var3, var4);
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void sgvulkanite$opened(CallbackInfo var1) {
      CKvDuGgIRj.mYPbAAvWjo(this.vkBuffer());
   }

   @Inject(method = "close", at = @At("HEAD"))
   private void sgvulkanite$closed(CallbackInfo var1) {
      if (!this.closed) {
         CKvDuGgIRj.mYLVCUSVYd(this.vkBuffer());
      }
   }
}
