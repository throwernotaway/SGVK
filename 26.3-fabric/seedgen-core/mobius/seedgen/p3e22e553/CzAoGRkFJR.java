package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CsHtdNXnNq;

public enum CzAoGRkFJR {
   THE_END,
   HIGHLANDS,
   MIDLANDS,
   BARRENS,
   SMALL_ISLANDS;

   private static final long fppVxTLpbx = 4096L;

   public static CzAoGRkFJR at(CsHtdNXnNq var0, int var1, int var2) {
      int var3 = var1 >> 4;
      int var4 = var2 >> 4;
      if ((long)var3 * var3 + (long)var4 * var4 <= 4096L) {
         return THE_END;
      } else {
         double var5 = var0.mLHresFPUi((var3 * 2 + 1) * 8, (var4 * 2 + 1) * 8);
         if (var5 > 0.25) {
            return HIGHLANDS;
         } else if (var5 >= -0.0625) {
            return MIDLANDS;
         } else {
            return var5 < -0.21875 ? SMALL_ISLANDS : BARRENS;
         }
      }
   }
}
