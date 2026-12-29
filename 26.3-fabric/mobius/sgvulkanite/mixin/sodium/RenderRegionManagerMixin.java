package mobius.sgvulkanite.mixin.sodium;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mobius.sgvulkanite.compat.SodiumFade;
import net.caffeinemc.mods.sodium.client.render.chunk.UniformBufferManager;
import net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion;
import net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = RenderRegionManager.class, remap = false)
abstract class RenderRegionManagerMixin {
   @WrapOperation(
      method = "uploadResults(Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;Ljava/util/Collection;Lnet/caffeinemc/mods/sodium/client/render/chunk/UniformBufferManager;)V",
      at = @At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/UniformBufferManager;writeMeshTimes(III)V"),
      require = 0
   )
   private void sgvulkanite$hiddenTillShown(
      UniformBufferManager var1, int var2, int var3, int var4, Operation<Void> var5, @Local(argsOnly = true) RenderRegion var6
   ) {
      var5.call(new Object[]{var1, var2, var3, SodiumFade.uploadTime(var6, var2, var3, var4)});
   }
}
