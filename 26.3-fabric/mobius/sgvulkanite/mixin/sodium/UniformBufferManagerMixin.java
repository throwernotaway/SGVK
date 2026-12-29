package mobius.sgvulkanite.mixin.sodium;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.SodiumFade;
import net.caffeinemc.mods.sodium.client.render.chunk.UniformBufferManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = UniformBufferManager.class, remap = false)
abstract class UniformBufferManagerMixin {
   @Inject(method = "prepareFrame", at = @At("RETURN"))
   private void sgvulkanite$sectionTimes(CallbackInfo var1) {
      SodiumFade.flush((UniformBufferManager)this);
   }

   @ModifyExpressionValue(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0),
      slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;chunkSectionFadeInTime()Lnet/minecraft/client/OptionInstance;"))
   )
   private Object sgvulkanite$noChunkFade(Object var1) {
      return SGVulkanite.chunkFade(var1);
   }
}
