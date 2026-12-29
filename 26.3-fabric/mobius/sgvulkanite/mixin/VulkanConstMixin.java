package mobius.sgvulkanite.mixin;

import com.mojang.renderpearl.backend.vulkan.VulkanConst;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(VulkanConst.class)
abstract class VulkanConstMixin {
   @Inject(method = "bufferUsageToVk", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$storageToo(int var0, CallbackInfoReturnable<Integer> var1) {
      if ((var0 & 768) != 0) {
         var1.setReturnValue(var1.getReturnValueI() | 32);
      }
   }
}
