package mobius.seedgen.pc67daf3f;

import mobius.seedgen.p548468a6.CHGMGBDNqn;

public final class CxhOUXETll {
   private static final int fBwdqYWPGa = 1024;
   private static final int fwGLDtyDfN = 1023;
   public static final int fBnQVUbSKb = Integer.MIN_VALUE;
   private final CHGMGBDNqn fZSqTytrQI;
   private final int minY;
   private final boolean fGeeMRUwGL;
   private final long[] keys = new long[1024];
   private final int[] fwNzxEScMo = new int[1024];
   private boolean fVGSJRFDxG;
   private final boolean fOfkdCJWhm;
   private final CJXfFzCZTL fhywfTPnbV;

   public boolean mmeQeqkRZG() {
      return this.fOfkdCJWhm;
   }

   public CxhOUXETll(CHGMGBDNqn var1, int var2, boolean var3, boolean var4, CJXfFzCZTL var5) {
      this.fOfkdCJWhm = var4;
      this.fhywfTPnbV = var5;
      this.fZSqTytrQI = var1;
      this.minY = var2;
      this.fGeeMRUwGL = var3;
   }

   public int mqMkWSxvvf(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = maEUaFfCiH(var3) & 1023;
      if (this.fVGSJRFDxG && this.keys[var5] == var3) {
         return this.fwNzxEScMo[var5];
      }

      int var6 = this.mqMRRsnenu(var1, var2);
      this.keys[var5] = var3;
      this.fwNzxEScMo[var5] = var6;
      this.fVGSJRFDxG = true;
      return var6;
   }

   private int mqMRRsnenu(int var1, int var2) {
      if (this.fhywfTPnbV != null) {
         return this.fhywfTPnbV.surface(var1, var2);
      }

      if (this.fGeeMRUwGL) {
         int var6 = this.fZSqTytrQI.mlGqtPQjGx(var1, var2);
         return var6 < this.minY ? Integer.MIN_VALUE : var6;
      }

      double var3 = this.fZSqTytrQI.mMonSiLvOc(var1, var2);
      if (var3 <= -0.84365) {
         return Integer.MIN_VALUE;
      }

      int var5 = this.fZSqTytrQI.meptyHuJlH(var1, var2, CufxhISZKH.mwFbLXwsyM(var3));
      return var5 < this.minY ? Integer.MIN_VALUE : var5;
   }

   private static int maEUaFfCiH(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
