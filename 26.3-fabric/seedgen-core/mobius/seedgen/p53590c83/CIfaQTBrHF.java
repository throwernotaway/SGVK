package mobius.seedgen.p53590c83;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.densityfunction.ScopedDensityBuffer;

public final class CIfaQTBrHF {
   private CIfaQTBrHF() {
   }

   public static double[] density(RandomState var0, NoiseGeneratorSettings var1, int var2, int var3) {
      return density(var0, var1, var2, var3, var1.noiseRouter().finalDensity());
   }

   public static List<Entry<String, CsFjBlYQJR>> parts(CsFjBlYQJR var0, int var1) {
      ArrayList var2 = new ArrayList();
      mgrAGdVMPD(var0, "final", var1, var2);
      return var2;
   }

   private static void mgrAGdVMPD(CsFjBlYQJR var0, String var1, int var2, List<Entry<String, CsFjBlYQJR>> var3) {
      CsFjBlYQJR var4 = var0;

      while (var4 instanceof CizXnjqYkI.NQhBxsmGMw) {
         CizXnjqYkI.NQhBxsmGMw var5 = (CizXnjqYkI.NQhBxsmGMw)var4;
         var4 = var5.wrapped();
      }

      String var12 = "";
      CsFjBlYQJR var6 = var0;

      while (var6 instanceof CizXnjqYkI.NQhBxsmGMw) {
         CizXnjqYkI.NQhBxsmGMw var7 = (CizXnjqYkI.NQhBxsmGMw)var6;
         var12 = var12 + " [" + (var6 instanceof CizXnjqYkI.NQiqidfbHk var8 ? var8.type() : var6.getClass().getSimpleName()) + "]";
         var6 = var7.wrapped();
      }

      String var13 = var4 instanceof CizXnjqYkI.Ap2 var9
         ? var9.type() + ""
         : (
            var4 instanceof CizXnjqYkI.NRaXuCmJGC var16
               ? var16.type() + ""
               : (var4 instanceof CizXnjqYkI.NtuRpfRepB var14 ? var14.specificType() + " " + var14.argument() : var4.getClass().getSimpleName())
         );
      var3.add(Map.entry(var1 + " " + var13 + var12, var0));
      if (var2 > 0 && var4 instanceof CizXnjqYkI.Ap2 var15) {
         mgrAGdVMPD(var15.argument1(), var1 + ".1", var2 - 1, var3);
         mgrAGdVMPD(var15.argument2(), var1 + ".2", var2 - 1, var3);
      } else if (var2 > 0 && var4 instanceof CizXnjqYkI.NtuRpfRepB var17) {
         mgrAGdVMPD(var17.input(), var1 + ".in", var2 - 1, var3);
      } else if (var2 > 0 && var4 instanceof CizXnjqYkI.NRaXuCmJGC var18) {
         mgrAGdVMPD(var18.input(), var1 + ".in", var2 - 1, var3);
      } else if (var2 > 0 && var4 instanceof CizXnjqYkI.NZWcGYfUjS var10) {
         mgrAGdVMPD(var10.input(), var1 + ".in", var2 - 1, var3);
      } else if (var2 > 0 && var4 instanceof CizXnjqYkI.NTCQFBdrPB var11) {
         mgrAGdVMPD(var11.input(), var1 + ".in", var2 - 1, var3);
         mgrAGdVMPD(var11.whenInRange(), var1 + ".yes", var2 - 1, var3);
         mgrAGdVMPD(var11.whenOutOfRange(), var1 + ".no", var2 - 1, var3);
      }
   }

   public static double[] density(RandomState var0, NoiseGeneratorSettings var1, int var2, int var3, DensityFunction var4) {
      NoiseSettings var5 = var1.noiseSettings();
      DensityVolume var6 = new DensityVolume(1, var5.height(), 1, var2, var5.minY(), var3, 1, 1, 1);
      double[] var7 = new double[var5.height()];
      ScopedDensityBuffer var8 = var0.getSampler(var4).bind(SamplerContext.EMPTY_UNCACHED).sampleVolume(var6);

      try {
         for (int var9 = 0; var9 < var7.length; var9++) {
            var7[var9] = var8.get(var6.indexUnchecked(0, var9, 0));
         }
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }

      return var7;
   }
}
