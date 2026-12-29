package mobius.sgvulkanite.p3812cd76;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public final class CRzClcefCS {
   private CRzClcefCS() {
   }

   public static int mFFRfJjUYB(ChunkGenerator var0, int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      CBcyTPgcTE var6 = var4 instanceof ServerLevel var7 ? CBcyTPgcTE.of(var0, var7.m_7328_()) : null;
      return var6 != null ? var6.height(var4, var1, var2, var3) : var0.m_214096_(var1, var2, var3, var4, var5);
   }

   public static NoiseColumn mhxRWimpmO(ChunkGenerator var0, int var1, int var2, LevelHeightAccessor var3, RandomState var4) {
      CBcyTPgcTE var5 = var3 instanceof ServerLevel var6 ? CBcyTPgcTE.of(var0, var6.m_7328_()) : null;
      return var5 != null ? var5.column(var3, var1, var2) : var0.m_214184_(var1, var2, var3, var4);
   }
}
