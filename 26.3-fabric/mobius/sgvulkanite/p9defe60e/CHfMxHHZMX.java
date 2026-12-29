package mobius.sgvulkanite.p9defe60e;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public final class CHfMxHHZMX {
   private CHfMxHHZMX() {
   }

   public static int mlkrJPnbnK(ChunkGenerator var0, int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      CPchoBZGqD var6 = var4 instanceof ServerLevel var7 ? CPchoBZGqD.of(var0, var7.getSeed()) : null;
      return var6 != null ? var6.height(var4, var1, var2, var3) : var0.getBaseHeight(var1, var2, var3, var4, var5);
   }

   public static NoiseColumn mqZVxULNvP(ChunkGenerator var0, int var1, int var2, LevelHeightAccessor var3, RandomState var4) {
      CPchoBZGqD var5 = var3 instanceof ServerLevel var6 ? CPchoBZGqD.of(var0, var6.getSeed()) : null;
      return var5 != null ? var5.column(var3, var1, var2) : var0.getBaseColumn(var1, var2, var3, var4);
   }
}
