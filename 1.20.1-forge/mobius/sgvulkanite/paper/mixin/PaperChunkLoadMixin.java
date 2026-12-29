package mobius.sgvulkanite.paper.mixin;

import java.util.function.Consumer;
import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerLevel.class)
abstract class PaperChunkLoadMixin {
   @ModifyVariable(
      method = "moonrise$loadChunksAsync(IIIILnet/minecraft/world/level/chunk/status/ChunkStatus;Lca/spottedleaf/concurrentutil/util/Priority;Ljava/util/function/Consumer;Ljava/util/function/Consumer;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0,
      remap = false
   )
   private Consumer<?> sgvulkanite$carryActing(Consumer<?> var1) {
      return ServerBuilds.carry(var1);
   }
}
