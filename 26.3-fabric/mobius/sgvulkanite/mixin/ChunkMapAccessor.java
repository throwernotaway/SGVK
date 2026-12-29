package mobius.sgvulkanite.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ChunkTaskDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChunkMap.class)
public interface ChunkMapAccessor {
   @Accessor("worldgenTaskDispatcher")
   ChunkTaskDispatcher sgvulkanite$worldgen();

   @Accessor("visibleChunkMap")
   Long2ObjectLinkedOpenHashMap<ChunkHolder> sgvulkanite$visible();

   @Invoker("getUpdatingChunkIfPresent")
   ChunkHolder sgvulkanite$updating(long var1);
}
