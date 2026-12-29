package mobius.seedgen.p3e22e553;

import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.Noise;

public final class CdPZupdoPs {
   public static final boolean fkNIYujyUI = !"false".equalsIgnoreCase(System.getProperty("seedgen.badlandsspikes", "true"));
   private final Noise fmBQFzBYEU;
   private final Noise fijjthRSeZ;
   private final Noise fBnBaDAvCg;

   private CdPZupdoPs(Noise var1, Noise var2, Noise var3) {
      this.fmBQFzBYEU = var1;
      this.fijjthRSeZ = var2;
      this.fBnBaDAvCg = var3;
   }

   public static CdPZupdoPs read(RandomState var0) {
      try {
         return new CdPZupdoPs(
            var0.getOrCreateNoise(Noises.BADLANDS_SURFACE), var0.getOrCreateNoise(Noises.BADLANDS_PILLAR), var0.getOrCreateNoise(Noises.BADLANDS_PILLAR_ROOF)
         );
      } catch (LinkageError | RuntimeException var2) {
         return null;
      }
   }

   public int mspivkkWZv(int var1, int var2) {
      double var3 = Math.min(Math.abs(this.fmBQFzBYEU.get(var1, 0.0, var2) * 8.25), this.fijjthRSeZ.get(var1 * 0.2, 0.0, var2 * 0.2) * 15.0F);
      if (var3 <= 0.0) {
         return Integer.MIN_VALUE;
      }

      double var5 = Math.abs(this.fBnBaDAvCg.get(var1 * 0.75, 0.0, var2 * 0.75) * 1.5);
      return Mth.floor(64.0 + Math.min(var3 * var3 * 2.5, Math.ceil(var5 * 50.0) + 24.0));
   }
}
