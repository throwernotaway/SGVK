package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CsHtdNXnNq;

public final class CedXnbJdyE {
   public static final int NONE = Integer.MIN_VALUE;
   private static final int fozYPZCAXw = 1024;
   private static final int fHzIkAoUAU = 1023;
   private final CsHtdNXnNq sampler;
   private final CnqLTZxwZr.NbYekpvIMy faWGrJyBZO = new CnqLTZxwZr.NbYekpvIMy();
   private final int minY;
   private final int maxY;
   private final long[] keys = new long[1024];
   private final int[] fGojsTfStd = new int[1024];
   private boolean fbEHZnnRzY;

   public CedXnbJdyE(CsHtdNXnNq var1, int var2, int var3) {
      this.sampler = var1;
      this.minY = var2;
      this.maxY = var3;
   }

   public int mimijzMiht(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = mZqUexKZDD(var3) & 1023;
      if (this.fbEHZnnRzY && this.keys[var5] == var3) {
         return this.fGojsTfStd[var5];
      }

      int var6 = CnqLTZxwZr.mQLIoDWhzy(this.sampler, this.faWGrJyBZO, var1, var2, this.minY, this.maxY);
      this.keys[var5] = var3;
      this.fGojsTfStd[var5] = var6;
      this.fbEHZnnRzY = true;
      return var6;
   }

   private static int mZqUexKZDD(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
