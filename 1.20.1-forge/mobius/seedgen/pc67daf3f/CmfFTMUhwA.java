package mobius.seedgen.pc67daf3f;

import mobius.seedgen.p548468a6.CHGMGBDNqn;

public final class CmfFTMUhwA {
   public static final int NONE = Integer.MIN_VALUE;
   private static final int fUPQalvRxm = 1024;
   private static final int fleIBCcjvu = 1023;
   private final CHGMGBDNqn fzNNQReleq;
   private final CNzQkLqsas.NpEShBJgWH fdaRgEOMDM = new CNzQkLqsas.NpEShBJgWH();
   private final int minY;
   private final int maxY;
   private final long[] keys = new long[1024];
   private final int[] fWbMYddFiI = new int[1024];
   private boolean fbztvMxWKb;

   public CmfFTMUhwA(CHGMGBDNqn var1, int var2, int var3) {
      this.fzNNQReleq = var1;
      this.minY = var2;
      this.maxY = var3;
   }

   public int mXsINnOJMv(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = mpoRTFPXeg(var3) & 1023;
      if (this.fbztvMxWKb && this.keys[var5] == var3) {
         return this.fWbMYddFiI[var5];
      }

      int var6 = CNzQkLqsas.mqEvaaEcIJ(this.fzNNQReleq, this.fdaRgEOMDM, var1, var2, this.minY, this.maxY);
      this.keys[var5] = var3;
      this.fWbMYddFiI[var5] = var6;
      this.fbztvMxWKb = true;
      return var6;
   }

   private static int mpoRTFPXeg(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
