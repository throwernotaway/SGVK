package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CsHtdNXnNq;

public final class CEpjSsyrsg {
   private static final int fUvQQEoBoF = 1024;
   private static final int fpiKwdyfnm = 1023;
   public static final int fVJFxxtlsG = Integer.MIN_VALUE;
   private final CsHtdNXnNq sampler;
   private final int minY;
   private final boolean fdviziMkEG;
   private final long[] keys = new long[1024];
   private final int[] fGzZqKwxTG = new int[1024];
   private boolean fLijKnTfSP;
   private final boolean fDEoSuSQtx;
   private final CPRaRMGbri fnOqfqUpsE;

   public boolean mEwHEOqxrE() {
      return this.fDEoSuSQtx;
   }

   public CEpjSsyrsg(CsHtdNXnNq var1, int var2, boolean var3, boolean var4, CPRaRMGbri var5) {
      this.fDEoSuSQtx = var4;
      this.fnOqfqUpsE = var5;
      this.sampler = var1;
      this.minY = var2;
      this.fdviziMkEG = var3;
   }

   public int mbjzdQjdpc(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = mkgHAxkYkO(var3) & 1023;
      if (this.fLijKnTfSP && this.keys[var5] == var3) {
         return this.fGzZqKwxTG[var5];
      }

      int var6 = this.mcWPOBHoXU(var1, var2);
      this.keys[var5] = var3;
      this.fGzZqKwxTG[var5] = var6;
      this.fLijKnTfSP = true;
      return var6;
   }

   private int mcWPOBHoXU(int var1, int var2) {
      if (this.fnOqfqUpsE != null) {
         return this.fnOqfqUpsE.surface(var1, var2);
      }

      if (this.fdviziMkEG) {
         int var6 = this.sampler.mtNgKRcndE(var1, var2);
         return var6 < this.minY ? Integer.MIN_VALUE : var6;
      }

      double var3 = this.sampler.mLHresFPUi(var1, var2);
      if (var3 <= -0.84365) {
         return Integer.MIN_VALUE;
      }

      int var5 = this.sampler.msJRYejgwy(var1, var2, CXjotEDUDh.mDFlvXLvLF(var3));
      return var5 < this.minY ? Integer.MIN_VALUE : var5;
   }

   private static int mkgHAxkYkO(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
