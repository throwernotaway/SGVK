package mobius.seedgen.pc67daf3f;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class CzlsxHFkGH {
   private static volatile Map<CFJEmhErmA, CzlsxHFkGH.NaFksecxuS> fOYUHlfqQt = Map.of();

   private CzlsxHFkGH() {
   }

   public static CzlsxHFkGH.NaFksecxuS mjRALciCPw(CFJEmhErmA var0) {
      return fOYUHlfqQt.get(var0);
   }

   public static int mDZPVMnGNw(CFJEmhErmA var0) {
      CzlsxHFkGH.NaFksecxuS var1 = fOYUHlfqQt.get(var0);
      return var1 == null ? 0 : var1.maxRadius();
   }

   static void meGREtXaEN(Map<CFJEmhErmA, CzlsxHFkGH.NaFksecxuS> var0) {
      EnumMap var1 = new EnumMap<>(CFJEmhErmA.class);
      var1.putAll(fOYUHlfqQt);
      var1.putAll(var0);
      fOYUHlfqQt = Collections.unmodifiableMap(var1);
   }

   public record NaFksecxuS(CMlVTAbKUC[] variants, double[] cumulativeWeights, int maxRadius) {
      static CzlsxHFkGH.NaFksecxuS of(List<CMlVTAbKUC> var0, List<Double> var1) {
         double var2 = 0.0;

         for (double var5 : var1) {
            var2 += var5;
         }

         double[] var9 = new double[var0.size()];
         double var10 = 0.0;
         int var7 = 0;

         for (int var8 = 0; var8 < var9.length; var8++) {
            var10 += var1.get(var8) / var2;
            var9[var8] = var10;
            var7 = Math.max(var7, ((CMlVTAbKUC)var0.get(var8)).mUHAdTymVC());
         }

         return new CzlsxHFkGH.NaFksecxuS(var0.toArray(new CMlVTAbKUC[0]), var9, var7);
      }

      public CMlVTAbKUC pick(double var1) {
         double[] var3 = this.cumulativeWeights;
         int var4 = 0;
         int var5 = var3.length;

         while (var4 < var5) {
            int var6 = var4 + var5 >>> 1;
            if (var1 < var3[var6]) {
               var5 = var6;
            } else {
               var4 = var6 + 1;
            }
         }

         return var4 < var3.length ? this.variants[var4] : this.variants[this.variants.length - 1];
      }
   }
}
