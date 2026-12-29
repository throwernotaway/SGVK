package mobius.seedgen.p548468a6;

public record CqoVAcPMwO(int reachUp, int reachDown) {
   private static final int GRID = 16;
   private static final int SPACING = 181;
   private static final int GAP_SAMPLES = 2;
   private static final int CELLS_BELOW = 8;
   private static final int SAFETY_CELLS = 2;

   public static CqoVAcPMwO probe(CBQnDDEsxr var0) {
      int var1 = var0.mibiSXibuJ();
      int var2 = var0.minY();
      int var3 = var0.maxY() - 1;
      int var4 = var0.mMKGzhHOAo();
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            int var9 = (var7 - 8) * 181;
            int var10 = (var8 - 8) * 181;
            int var11 = var0.mlsOTIIIlP(var9, var10);
            int var12 = Math.max(var2, Math.min(var11, var4) - 8 * var1);
            boolean var13 = false;
            int var14 = Integer.MIN_VALUE;

            for (int var15 = var3; var15 >= var12; var15 -= var1) {
               if (var0.meTrsaiZWR(var9, var15, var10)) {
                  if (!var13) {
                     var13 = true;
                     var5 = Math.max(var5, var15 - var11);
                  } else if (var14 != Integer.MIN_VALUE && var14 - var15 >= 2 * var1 && var14 >= var4) {
                     var6 = Math.max(var6, var11 - var14);
                  }

                  var14 = Integer.MIN_VALUE;
               } else if (var13 && var14 == Integer.MIN_VALUE) {
                  var14 = var15;
               }
            }
         }
      }

      return new CqoVAcPMwO(var5 + 2 * var1, var6 + 2 * var1);
   }

   public static String describe(CqoVAcPMwO var0) {
      return var0 == null
         ? "one surface per column"
         : "layered, islands up to " + var0.reachUp() + " blocks above the surface estimate and gaps down to " + var0.reachDown() + " below it";
   }
}
