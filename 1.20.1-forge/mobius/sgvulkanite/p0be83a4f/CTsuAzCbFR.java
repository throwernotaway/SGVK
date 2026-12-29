package mobius.sgvulkanite.p0be83a4f;

import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;

abstract class CTsuAzCbFR {
   protected final ChunkPos pos;

   CTsuAzCbFR(ChunkPos var1) {
      this.pos = var1;
   }

   public abstract @Nullable ChunkAccess getChunkIfPresentUnchecked(ChunkStatus var1);

   public abstract @Nullable ChunkAccess getChunkIfPresent(ChunkStatus var1);

   public abstract ChunkAccess getLatestChunk();

   public abstract ChunkStatus getPersistedStatus();

   public int getTicketLevel() {
      return 0;
   }

   public int getQueueLevel() {
      return 0;
   }
}
