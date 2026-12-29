package mobius.sgvulkanite.mixin.vitrail;

import com.mojang.renderpearl.api.textures.GpuTextureView;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.render.PackPass", remap = false)
abstract class VoxySamplersMixin {
   @Inject(method = "distant", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$voxy(String var0, @Coerce Object var1, GpuTextureView var2, CallbackInfoReturnable<GpuTextureView> var3) {
      if (VitrailVoxy.depthSampler(var0)) {
         GpuTextureView var4 = VitrailVoxy.sampled(var0);
         if (var4 != null) {
            var3.setReturnValue(var4);
         }
      }
   }
}
