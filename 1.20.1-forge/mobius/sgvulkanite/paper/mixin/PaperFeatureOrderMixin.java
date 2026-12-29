package mobius.sgvulkanite.paper.mixin;

import java.util.List;
import mobius.sgvulkanite.paper.PaperFeatureOrder;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "io.papermc.paper.chunk.system.scheduling.ChunkTaskScheduler", remap = false)
abstract class PaperFeatureOrderMixin {
   @Inject(
      method = "schedule(IILnet/minecraft/world/level/chunk/ChunkStatus;Lio/papermc/paper/chunk/system/scheduling/NewChunkHolder;Ljava/util/List;Lca/spottedleaf/concurrentutil/executor/standard/PrioritisedExecutor$Priority;)Lio/papermc/paper/chunk/system/scheduling/ChunkProgressionTask;",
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
