package mobius.seedgen.p3e22e553;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class CGuRROLzxf {
   private static volatile Map<CtEjngfolQ, CGuRROLzxf.NjHhJotulO> fYsYkKDWtb = Map.of();

   private CGuRROLzxf() {
   }

   public static CGuRROLzxf.NjHhJotulO moFZPLAmxj(CtEjngfolQ var0) {
      return fYsYkKDWtb.get(var0);
   }

   public static int mnZsKLMbXq(CtEjngfolQ var0) {
      CGuRROLzxf.NjHhJotulO var1 = fYsYkKDWtb.get(var0);
      return var1 == null ? 0 : var1.maxRadius();
   }

   static void mBhKYUWvCu(Map<CtEjngfolQ, CGuRROLzxf.NjHhJotulO> var0) {
      EnumMap var1 = new EnumMap<>(CtEjngfolQ.class);
      var1.putAll(fYsYkKDWtb);
      var1.putAll(var0);
      fYsYkKDWtb = Collections.unmodifiableMap(var1);
   }

   public record NjHhJotulO(CmcpKDhWuF[] variants, double[] cumulativeWeights, int maxRadius) {
      static CGuRROLzxf.NjHhJotulO of(List<CmcpKDhWuF> var0, List<Double> var1) {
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
            var7 = Math.max(var7, ((CmcpKDhWuF)var0.get(var8)).mvNbURTxcw());
         }

         return new CGuRROLzxf.NjHhJotulO(var0.toArray(new CmcpKDhWuF[0]), var9, var7);
      }

      public CmcpKDhWuF pick(double var1) {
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
