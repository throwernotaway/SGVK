package mobius.seedgen.pc67daf3f;

import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
import net.minecraft.core.Holder;

public final class CUeVQfeNpv implements ChCnTdxhgr.NALvVqxbyA {
   private static final int fDyokDybef = 32768;
   private static final int fjhhWcBaWv = 32767;
   private final ChCnTdxhgr.NsBOTGVOEy fNXZoWnTjX = new ChCnTdxhgr.NsBOTGVOEy();
   private final ChCnTdxhgr.NefQPhwhZm fvQBwUmsaS = new ChCnTdxhgr.NefQPhwhZm();
   private final CHGMGBDNqn flljYsqPfR;
   private final COOcuACjjM palette;
   private final int minY;
   private final int fjPpHjBVXp;
   private final long[] keys = new long[32768];
   private final int[] fstefkPIif = new int[32768];
   private boolean fcKJMKidmV;
   private final long[] fZpSKqJVdu = new long[32768];
   private final ChCnTdxhgr.NkkaCWtShD[] rules = new ChCnTdxhgr.NkkaCWtShD[32768];
   private final boolean[] fxvadYqqdf = new boolean[32768];
   private final CFfEdCRmZn.NbefvdfSnT fmPZeCNWzg;

   public CUeVQfeNpv(CHGMGBDNqn var1, COOcuACjjM var2, int var3, int var4, CFfEdCRmZn.NbefvdfSnT var5) {
      this.fmPZeCNWzg = var5;
      this.flljYsqPfR = var1;
      this.palette = var2;
      this.minY = var3;
      this.fjPpHjBVXp = var4;
   }

   @Override
   public int surfaceTopAt(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = (int)(var3 * -7046029254386353131L >>> 40) & 32767;
      if (this.fcKJMKidmV && this.keys[var5] == var3) {
         return this.fstefkPIif[var5];
      }

      int var6 = this.fmPZeCNWzg == null ? Integer.MIN_VALUE : this.fmPZeCNWzg.get(var1, var2);
      if (var6 == Integer.MIN_VALUE) {
         var6 = this.flljYsqPfR.mLcUiNhgwD(var1, var2, CdxjPhsaIm.STANDARD, 1);
         if (this.fmPZeCNWzg != null) {
            this.fmPZeCNWzg.mvxLmrCcEr(var1, var2, var6);
         }
      }

      int var7 = var6 - this.minY + 1;
      this.keys[var5] = var3;
      this.fstefkPIif[var5] = var7;
      this.fcKJMKidmV = true;
      return var7;
   }

   @Override
   public int waterTop() {
      return this.fjPpHjBVXp - this.minY;
   }

   @Override
   public ChCnTdxhgr.NsBOTGVOEy placements() {
      return this.fNXZoWnTjX;
   }

   @Override
   public ChCnTdxhgr.NefQPhwhZm canopies() {
      return this.fvQBwUmsaS;
   }

   @Override
   public ChCnTdxhgr.NkkaCWtShD rulesAt(int var1, int var2) {
      long var3 = (long)var1 << 32 ^ var2 & 4294967295L;
      int var5 = (int)(var3 * -4417276706812531889L >>> 40) & 32767;
      if (this.fxvadYqqdf[var5] && this.fZpSKqJVdu[var5] == var3) {
         return this.rules[var5];
      }

      int var6 = this.surfaceTopAt(var1, var2) + this.minY - 1;
      Holder var7 = this.flljYsqPfR.mDcWuJDTvg(var1, Math.max(var6, this.fjPpHjBVXp), var2);
      ChCnTdxhgr.NkkaCWtShD var8 = this.palette.mVqACRedVJ(var7).trees();
      CBTUavzduv var9 = CBTUavzduv.active;
      if (var9 != null && CrTqrOLcrt.marked(var7)) {
         var8 = CrTqrOLcrt.ruleFor(var7, var9.at(this.flljYsqPfR, var1, var2), var8);
      }

      this.fZpSKqJVdu[var5] = var3;
      this.rules[var5] = var8;
      this.fxvadYqqdf[var5] = true;
      return var8;
   }
}
