package mobius.sgvulkanite.p0be83a4f;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.level.chunk.ChunkStatus;

final class CbtdosLgrY {
   static final CbtdosLgrY fneaHVYkmj = new CbtdosLgrY();
   private final Map<ChunkStatus, CqCvYmAysG> fIQHmUeRoA = new ConcurrentHashMap<>();

   CqCvYmAysG miLGgOMmPo(ChunkStatus var1) {
      return this.fIQHmUeRoA.computeIfAbsent(var1, CqCvYmAysG::new);
   }
}
