package mobius.sgvulkanite.pf1225590;

import java.util.Arrays;

public final class CKBJjqkQZM {
   private static final ThreadLocal<CKBJjqkQZM> fQwICmGRpy = ThreadLocal.withInitial(CKBJjqkQZM::new);
   private double[][] fOLuTwsogc = new double[8][];
   private int depth;

   public static CKBJjqkQZM get() {
      return fQwICmGRpy.get();
   }

   public double[] mWUecFdhSK(int var1) {
      if (this.depth == this.fOLuTwsogc.length) {
         this.fOLuTwsogc = Arrays.copyOf(this.fOLuTwsogc, this.depth * 2);
      }

      double[] var2 = this.fOLuTwsogc[this.depth];
      if (var2 == null || var2.length != var1) {
         var2 = new double[var1];
         this.fOLuTwsogc[this.depth] = var2;
      }

      this.depth++;
      return var2;
   }

   public void mdFrkPzoUG() {
      this.depth--;
   }
}
