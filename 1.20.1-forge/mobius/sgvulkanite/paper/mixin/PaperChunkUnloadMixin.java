package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.platform.Events;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
abstract class PaperChunkUnloadMixin {
   @Inject(method = "unload", at = @At("HEAD"))
   private void sgvulkanite$unload(LevelChunk var1, CallbackInfo var2) {
      Events.fire(Events.SERVER_CHUNK_UNLOAD, (ServerLevel)this, var1);
   }
}
