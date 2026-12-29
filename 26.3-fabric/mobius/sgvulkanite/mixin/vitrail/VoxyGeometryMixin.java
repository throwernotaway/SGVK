package mobius.sgvulkanite.mixin.vitrail;

import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.lang.reflect.Field;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.render.GeometryProgram", remap = false)
abstract class VoxyGeometryMixin {
   @Unique
   private static Field sgvulkanite$name;

   @Inject(method = "passView", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxy(@Coerce Object var1, CallbackInfoReturnable<GpuTextureView> var2) {
      String var3;
      try {
         if (sgvulkanite$name == null) {
            Field var4 = var1.getClass().getDeclaredField("name");
            var4.setAccessible(true);
            sgvulkanite$name = var4;
         }

         var3 = (String)sgvulkanite$name.get(var1);
      } catch (ReflectiveOperationException var5) {
         return;
      }

      if (var3 != null) {
         if (var3.startsWith("sgvk_") || VitrailVoxy.depthSampler(var3)) {
            GpuTextureView var6 = VitrailVoxy.sampled(var3);
            if (var6 != null) {
               var2.setReturnValue(var6);
            }
         }
      }
   }
}
