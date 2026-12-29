package mobius.seedgen.pc67daf3f;

import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public final class CizRAyIUoU {
   public static final boolean fKbgBzcAhi = !"false".equalsIgnoreCase(System.getProperty("seedgen.badlandsspikes", "true"));
   private final NormalNoise fNzzQurdzj;
   private final NormalNoise fJuNUEXIfB;
   private final NormalNoise fUvVRITtMu;

   private CizRAyIUoU(NormalNoise var1, NormalNoise var2, NormalNoise var3) {
      this.fNzzQurdzj = var1;
      this.fJuNUEXIfB = var2;
      this.fUvVRITtMu = var3;
   }

   public static CizRAyIUoU read(RandomState var0) {
      try {
         return new CizRAyIUoU(var0.m_224560_(Noises.f_189261_), var0.m_224560_(Noises.f_189259_), var0.m_224560_(Noises.f_189260_));
      } catch (LinkageError | RuntimeException var2) {
         return null;
      }
   }

   public int mQkgsRQlPW(int var1, int var2) {
      double var3 = Math.min(Math.abs(this.fNzzQurdzj.m_75380_(var1, 0.0, var2) * 8.25), this.fJuNUEXIfB.m_75380_(var1 * 0.2, 0.0, var2 * 0.2) * 15.0);
      if (var3 <= 0.0) {
         return Integer.MIN_VALUE;
      }

      double var5 = Math.abs(this.fUvVRITtMu.m_75380_(var1 * 0.75, 0.0, var2 * 0.75) * 1.5);
      return Mth.m_14107_(64.0 + Math.min(var3 * var3 * 2.5, Math.ceil(var5 * 50.0) + 24.0));
   }
}
