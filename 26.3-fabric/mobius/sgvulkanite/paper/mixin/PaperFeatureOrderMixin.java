package mobius.sgvulkanite.paper.mixin;

import java.util.List;
import mobius.sgvulkanite.paper.PaperFeatureOrder;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler", remap = false)
abstract class PaperFeatureOrderMixin {
   @Inject(
      method = "schedule(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Lca/spottedleaf/moonrise/patches/chunk_system/scheduling/NewChunkHolder;Ljava/util/List;Lca/spottedleaf/concurrentutil/util/Priority;)Lca/spottedleaf/moonrise/patches/chunk_system/scheduling/task/ChunkProgressionTask;",
      at = @At("HEAD"),
      cancellable = true,
      require = 0,
      remap = false
   )
   private void sgvulkanite$featureOrder(
      int var1, int var2, ChunkStatus var3, @Coerce Object var4, List<?> var5, @Coerce Object var6, CallbackInfoReturnable<Object> var7
   ) {
      if (PaperFeatureOrder.holdBack(this, var1, var2, var3, var4)) {
         var7.setReturnValue(null);
      }
   }
}
