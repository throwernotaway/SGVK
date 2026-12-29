package mobius.sgvulkanite.p3812cd76;

import java.util.List;
import java.util.Locale;
import mobius.seedgen.p6946dc94.CyWlWsVhwU;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;

public final class ChBFgklikf {
   private static final int fnMLinMMiw = 12;

   private ChBFgklikf() {
   }

   public static void mVtYaJyYMG(CepSnOtSjj.Compiled var0, ChBFgklikf.NDBTxvdhpk var1, int var2, int var3, int var4, int var5) {
      try {
         NoiseSettings var6 = var0.noise();
         int var7 = var6.m_189212_();
         Multiplayer.LOGGER.warn("SGVK D0129 {} {} {} {}", new Object[]{var2, var3, var4, var5});
         corners(var0, var1, var2, var3, var4, var5, var6.f_158688_(), var7);
         mbKcNgUhLB(var0, var1, var2, var3, new int[]{var4, Math.floorDiv(var4 - var6.f_158688_(), var7) * var7 + var6.f_158688_()}, var6);
      } catch (Exception | LinkageError var8) {
         Multiplayer.LOGGER.warn("SGVulkanite gpu explain did not finish", var8);
      }
   }

   private static void corners(CepSnOtSjj.Compiled var0, ChBFgklikf.NDBTxvdhpk var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      CyWlWsVhwU var8 = var0.program();
      List var9 = var8.finOfGvuJG;
      if (!var9.isEmpty()) {
         int var10 = var9.size();
         int var11 = var8.mfEWobPTkc() / var10;
         float[] var12 = var1.run(var8, 4, 1, new int[]{var2, var3, 1, 0}, var8.mfEWobPTkc());
         int var13 = 0;
         int var14 = 0;

         for (int var15 = 0; var15 < var11; var15++) {
            int var16 = var6 + var15 * var7;

            for (int var17 = 0; var17 < var10; var17++) {
               double var18 = ((DensityFunction)var9.get(var17)).m_207386_(new SinglePointContext(var2, var16, var3));
               if (!mIWIIwajsu(var12[var15 * var10 + var17], var18)) {
                  var13++;
                  if (var14++ < 12) {
                     Multiplayer.LOGGER.warn("SGVK D0130 {} {} {} {} {}", new Object[]{var16, var17, var10, var12[var15 * var10 + var17], var18});
                  }
               }
            }
         }

         Multiplayer.LOGGER.warn("SGVK D0131 {} {}", var13, var11 * var10);
      }
   }

   private static void mbKcNgUhLB(CepSnOtSjj.Compiled var0, ChBFgklikf.NDBTxvdhpk var1, int var2, int var3, int[] var4, NoiseSettings var5) {
      CyWlWsVhwU var6 = CyWlWsVhwU.mrHGaLcPNc(var0.terrain(), var0.preliminary(), var5.f_158688_(), var5.f_64508_(), var5.m_189212_(), 16, true, false);
      List var7 = var6.fvkryECJGP;
      int[] var8 = new int[var4.length * 4];

      for (int var9 = 0; var9 < var4.length; var9++) {
         var8[var9 * 4] = var2;
         var8[var9 * 4 + 1] = var4[var9];
         var8[var9 * 4 + 2] = var3;
      }

      float[] var16 = var1.run(var6, 0, var4.length, var8, var4.length * var7.size());

      for (int var10 = 0; var10 < var4.length; var10++) {
         int var11 = 0;

         for (int var12 = 0; var12 < var7.size(); var12++) {
            DensityFunction var13 = (DensityFunction)var7.get(var12);
            double var14 = var13.m_207386_(new SinglePointContext(var2, var4[var10], var3));
            if (!mIWIIwajsu(var16[var10 * var7.size() + var12], var14) && var11++ < 12) {
               Multiplayer.LOGGER
                  .warn(
                     "SGVK D0132 {} {} {} {} {} {}",
                     new Object[]{var4[var10], var12, var7.size(), var16[var10 * var7.size() + var12], var14, mxFnTnCihL(var13)}
                  );
            }
         }

         Multiplayer.LOGGER.warn("SGVK D0133 {} {} {}", new Object[]{var4[var10], var11, var7.size()});
      }
   }

   private static boolean mIWIIwajsu(float var0, double var1) {
      return Math.abs(var0 - var1) <= 0.001 + 0.001 * Math.abs(var1);
   }

   private static String mxFnTnCihL(DensityFunction var0) {
      String var1 = var0.toString();
      return String.format(Locale.ROOT, "%s", var1.length() > 160 ? var1.substring(0, 160) : var1);
   }

   public interface NDBTxvdhpk {
      float[] run(CyWlWsVhwU var1, int var2, int var3, int[] var4, int var5);
   }
}
