package mobius.sgvulkanite.mixin;

import java.util.concurrent.CompletableFuture;
import net.minecraft.server.level.ChunkResult;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ServerChunkCache.class)
public interface ServerChunkCacheInvoker {
   @Invoker("getChunkFutureMainThread")
   CompletableFuture<ChunkResult<ChunkAccess>> sgvulkanite$chunkFuture(int var1, int var2, ChunkStatus var3, boolean var4);
}
