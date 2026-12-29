package mobius.sgvulkanite.p9defe60e;

import java.util.List;
import java.util.Locale;
import mobius.seedgen.p36a3510a.CajPVdwCXO;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import mobius.seedgen.paf941fad.CsFjBlYQJR.NPPPOhyLJH;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.world.level.levelgen.NoiseSettings;

public final class CpHSGxqZyq {
   private static final int fwzyhRiOnO = 12;

   private CpHSGxqZyq() {
   }

   public static void mXSTcIOlfw(CRGVAdpMFZ.NQAJYHzWiM var0, CpHSGxqZyq.NcnEftJvan var1, int var2, int var3, int var4, int var5) {
      try {
         NoiseSettings var6 = var0.noise();
         int var7 = var0.cellHeight();
         Multiplayer.LOGGER.warn("SGVK D0145 {} {} {} {}", new Object[]{var2, var3, var4, var5});
         mwQelSvhmI(var0, var1, var2, var3, var4, var5, var6.minY(), var7);
         mihoRivqwB(var0, var1, var2, var3, new int[]{var4, Math.floorDiv(var4 - var6.minY(), var7) * var7 + var6.minY()}, var6);
      } catch (Exception | LinkageError var8) {
         Multiplayer.LOGGER.warn("SGVulkanite gpu explain did not finish", var8);
      }
   }

   private static void mwQelSvhmI(CRGVAdpMFZ.NQAJYHzWiM var0, CpHSGxqZyq.NcnEftJvan var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      CajPVdwCXO var8 = var0.program();
      List var9 = var8.interpolatedInner;
      if (!var9.isEmpty()) {
         int var10 = var9.size();
         int var11 = var8.gridFloatsPerColumn() / var10;
         float[] var12 = var1.run(var8, 4, 1, new int[]{var2, var3, 1, 0}, var8.gridFloatsPerColumn());
         int var13 = 0;
         int var14 = 0;

         for (int var15 = 0; var15 < var11; var15++) {
            int var16 = var6 + var15 * var7;

            for (int var17 = 0; var17 < var10; var17++) {
               double var18 = ((CsFjBlYQJR)var9.get(var17)).compute(new NPPPOhyLJH(var2, var16, var3));
               if (!mrqTczEGkX(var12[var15 * var10 + var17], var18)) {
                  var13++;
                  if (var14++ < 12) {
                     Multiplayer.LOGGER.warn("SGVK D0146 {} {} {} {} {}", new Object[]{var16, var17, var10, var12[var15 * var10 + var17], var18});
                  }
               }
            }
         }

         Multiplayer.LOGGER.warn("SGVK D0147 {} {}", var13, var11 * var10);
      }
   }

   private static void mihoRivqwB(CRGVAdpMFZ.NQAJYHzWiM var0, CpHSGxqZyq.NcnEftJvan var1, int var2, int var3, int[] var4, NoiseSettings var5) {
      CajPVdwCXO var6 = CajPVdwCXO.compile(var0.terrain(), var0.preliminary(), var5.minY(), var5.height(), var0.cellHeight(), 16, true, false);
      List var7 = var6.probes;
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
            CsFjBlYQJR var13 = (CsFjBlYQJR)var7.get(var12);
            double var14 = var13.compute(new NPPPOhyLJH(var2, var4[var10], var3));
            if (!mrqTczEGkX(var16[var10 * var7.size() + var12], var14) && var11++ < 12) {
               Multiplayer.LOGGER
                  .warn(
                     "SGVK D0148 {} {} {} {} {} {}",
                     new Object[]{var4[var10], var12, var7.size(), var16[var10 * var7.size() + var12], var14, msLUJpQveq(var13)}
                  );
            }
         }

         Multiplayer.LOGGER.warn("SGVK D0149 {} {} {}", new Object[]{var4[var10], var11, var7.size()});
      }
   }

   private static boolean mrqTczEGkX(float var0, double var1) {
      return Math.abs(var0 - var1) <= 0.001 + 0.001 * Math.abs(var1);
   }

   private static String msLUJpQveq(CsFjBlYQJR var0) {
      String var1 = var0.toString();
      return String.format(Locale.ROOT, "%s", var1.length() > 160 ? var1.substring(0, 160) : var1);
   }

   public interface NcnEftJvan {
      float[] run(CajPVdwCXO var1, int var2, int var3, int[] var4, int var5);
   }
}
