package mobius.sgvulkanite.mixin;

import net.minecraft.server.level.ChunkTaskDispatcher;
import net.minecraft.util.thread.TaskScheduler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChunkTaskDispatcher.class)
public interface ChunkTaskDispatcherAccessor {
   @Accessor("executor")
   TaskScheduler<Runnable> sgvulkanite$executor();
}
