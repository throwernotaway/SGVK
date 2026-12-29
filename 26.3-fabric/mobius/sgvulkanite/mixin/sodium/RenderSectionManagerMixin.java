package mobius.sgvulkanite.mixin.sodium;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p8d138c6b.CbazvQOycl;
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderSectionManager.class, remap = false)
abstract class RenderSectionManagerMixin {
   @Inject(method = "renderOutOfGraph", at = @At("HEAD"))
   private void sgvulkanite$outOfGraph(CallbackInfo var1) {
      if (!SGVulkanite.otherLevel()) {
         CbazvQOycl.reset();
      }
   }

   @Inject(method = "readRenderListFromTree", at = @At(value = "NEW", target = "net/caffeinemc/mods/sodium/client/render/chunk/lists/VisibleChunkCollector"))
   private void sgvulkanite$fromTree(CallbackInfo var1) {
      if (!SGVulkanite.otherLevel()) {
         CbazvQOycl.reset();
      }
   }
}
