package mobius.sgvulkanite.mixin;

import com.mojang.datafixers.util.Either;
import java.util.concurrent.CompletableFuture;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ChunkHolder.ChunkLoadingFailure;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ServerChunkCache.class)
public interface ServerChunkCacheInvoker {
   @Invoker("getChunkFutureMainThread")
   CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>> sgvulkanite$chunkFuture(int var1, int var2, ChunkStatus var3, boolean var4);
}
