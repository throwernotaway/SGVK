package mobius.sgvulkanite.p0be83a4f;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.biome.Biome;

public final class CwAMZliCyq implements Supplier<Holder<Biome>> {
   private final Function<BlockPos, Holder<Biome>> fpmphYDKCm;
   private final MutableBlockPos pos;
   private int x;
   private int y;
   private int z;
   private Holder<Biome> fGsTgiGgXa;

   public CwAMZliCyq(Function<BlockPos, Holder<Biome>> var1, MutableBlockPos var2) {
      this.fpmphYDKCm = var1;
      this.pos = var2;
   }

   public CwAMZliCyq at(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.fGsTgiGgXa = null;
      return this;
   }

   public Holder<Biome> get() {
      Holder var1 = this.fGsTgiGgXa;
      if (var1 == null) {
         var1 = this.fpmphYDKCm.apply(this.pos.m_122178_(this.x, this.y, this.z));
         this.fGsTgiGgXa = var1;
      }

      return var1;
   }
}
