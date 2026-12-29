package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.Holder;

public final class CGzKrxqLyO implements CbYYtQCeyd.NusUxPTGBL {
   private static final int fiVSbwzJOy = 32768;
   private static final int fmdjnloUOu = 32767;
   private final CbYYtQCeyd.NEOlHymCpT fQTZqTaQLc = new CbYYtQCeyd.NEOlHymCpT();
   private final CbYYtQCeyd.NRYgsTuYHw fquyHSBArl = new CbYYtQCeyd.NRYgsTuYHw();
   private final CsHtdNXnNq sampler;
   private final CZlnhblvMF palette;
   private final int minY;
   private final int fmJPiyOEru;
   private final long[] keys = new long[32768];
   private final int[] fMDfrlBtsc = new int[32768];
   private boolean fRlpPRkPjP;
   private final long[] fnWMIHcuji = new long[32768];
   private final CbYYtQCeyd.NQuNwYmZZU[] rules = new CbYYtQCeyd.NQuNwYmZZU[32768];
   private final boolean[] fVWDEvofdn = new boolean[32768];
   private final CskULpKKIo.NIUbAamgIj fDTKBCxEUe;

   public CGzKrxqLyO(CsHtdNXnNq var1, CZlnhblvMF var2, int var3, int var4, CskULpKKIo.NIUbAamgIj var5) {
      this.fDTKBCxEUe = var5;
      this.sampler = var1;
      this.palette = var2;
      this.minY = var3;
      this.fmJPiyOEru = var4;
   }

   @Override
   public int surfaceTopAt(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = (int)(var3 * -7046029254386353131L >>> 40) & 32767;
      if (this.fRlpPRkPjP && this.keys[var5] == var3) {
         return this.fMDfrlBtsc[var5];
      }

      int var6 = this.fDTKBCxEUe == null ? Integer.MIN_VALUE : this.fDTKBCxEUe.get(var1, var2);
      if (var6 == Integer.MIN_VALUE) {
         var6 = this.sampler.mYDNvUxeWR(var1, var2, CClxoHvmmM.STANDARD, 1);
         if (this.fDTKBCxEUe != null) {
            this.fDTKBCxEUe.mfUOiaJQXE(var1, var2, var6);
         }
      }

      int var7 = var6 - this.minY + 1;
      this.keys[var5] = var3;
      this.fMDfrlBtsc[var5] = var7;
      this.fRlpPRkPjP = true;
      return var7;
   }

   @Override
   public int waterTop() {
      return this.fmJPiyOEru - this.minY;
   }

   @Override
   public CbYYtQCeyd.NEOlHymCpT placements() {
      return this.fQTZqTaQLc;
   }

   @Override
   public CbYYtQCeyd.NRYgsTuYHw canopies() {
      return this.fquyHSBArl;
   }

   @Override
   public CbYYtQCeyd.NQuNwYmZZU rulesAt(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = (int)(var3 * -4417276706812531889L >>> 40) & 32767;
      if (this.fVWDEvofdn[var5] && this.fnWMIHcuji[var5] == var3) {
         return this.rules[var5];
      }

      int var6 = this.surfaceTopAt(var1, var2) + this.minY - 1;
      Holder var7 = this.sampler.mcTLXXrWRF(var1, Math.max(var6, this.fmJPiyOEru), var2);
      CbYYtQCeyd.NQuNwYmZZU var8 = this.palette.mHSOMuajrP(var7).trees();
      CsxmmRYPJh var9 = CsxmmRYPJh.active;
      if (var9 != null && CygqBurAyQ.marked(var7)) {
         var8 = CygqBurAyQ.ruleFor(var7, var9.at(this.sampler, var1, var2), var8);
      }

      this.fnWMIHcuji[var5] = var3;
      this.rules[var5] = var8;
      this.fVWDEvofdn[var5] = true;
      return var8;
   }
}
