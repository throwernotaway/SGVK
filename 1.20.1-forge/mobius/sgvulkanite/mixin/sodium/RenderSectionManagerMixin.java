package mobius.sgvulkanite.mixin.sodium;

import me.jellysquid.mods.sodium.client.render.chunk.RenderSectionManager;
import mobius.sgvulkanite.p5e399bb6.CrnEoSvxBf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderSectionManager.class, remap = false)
abstract class RenderSectionManagerMixin {
   @Inject(method = "resetRenderLists", at = @At("HEAD"))
   private void sgvulkanite$newLists(CallbackInfo var1) {
      CrnEoSvxBf.reset();
   }
}
