package mobius.sgvulkanite.mixin.sodium;

import mobius.sgvulkanite.compat.SodiumFade;
import net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderRegion.class, remap = false)
abstract class RenderRegionMixin {
   @Inject(method = "delete", at = @At("HEAD"))
   private void sgvulkanite$gone(CallbackInfo var1) {
      SodiumFade.regionGone((RenderRegion)this);
   }
}
