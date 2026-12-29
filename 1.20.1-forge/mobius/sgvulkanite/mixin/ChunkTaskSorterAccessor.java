package mobius.sgvulkanite.mixin;

import java.util.Map;
import net.minecraft.server.level.ChunkTaskPriorityQueueSorter;
import net.minecraft.util.thread.ProcessorHandle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChunkTaskPriorityQueueSorter.class)
public interface ChunkTaskSorterAccessor {
   @Accessor("queues")
   Map<ProcessorHandle<?>, ?> sgvulkanite$queues();
}
