package mobius.sgvulkanite.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ChunkTaskPriorityQueueSorter;
import net.minecraft.util.thread.BlockableEventLoop;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChunkMap.class)
public interface ChunkMapAccessor {
   @Accessor("queueSorter")
   ChunkTaskPriorityQueueSorter sgvulkanite$sorter();

   @Accessor("visibleChunkMap")
   Long2ObjectLinkedOpenHashMap<ChunkHolder> sgvulkanite$visible();

   @Accessor("mainThreadExecutor")
   BlockableEventLoop<Runnable> sgvulkanite$mainThread();
}
