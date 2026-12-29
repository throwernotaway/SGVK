package mobius.sgvulkanite.p0be83a4f;

import java.util.Arrays;

public final class CeIGZEhBUM {
   private static final ThreadLocal<CeIGZEhBUM> fUDVGTnOOb = ThreadLocal.withInitial(CeIGZEhBUM::new);
   private double[][] fPWmnxZTHE = new double[8][];
   private int depth;

   public static CeIGZEhBUM get() {
      return fUDVGTnOOb.get();
   }

   public double[] mBkUBNRhXO(int var1) {
      if (this.depth == this.fPWmnxZTHE.length) {
         this.fPWmnxZTHE = Arrays.copyOf(this.fPWmnxZTHE, this.depth * 2);
      }

      double[] var2 = this.fPWmnxZTHE[this.depth];
      if (var2 == null || var2.length != var1) {
         var2 = new double[var1];
         this.fPWmnxZTHE[this.depth] = var2;
      }

      this.depth++;
      return var2;
   }

   public void mHmrnOaKut() {
      this.depth--;
   }
}
