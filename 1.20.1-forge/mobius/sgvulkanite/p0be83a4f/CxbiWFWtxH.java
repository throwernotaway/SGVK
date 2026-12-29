package mobius.sgvulkanite.p0be83a4f;

final class CxbiWFWtxH<T> {
   private final int fbrdIynxwc;
   private final int flqSVjizRw;
   private final int fayCuWPDpx;
   private final Object[] cache;

   private CxbiWFWtxH(int var1, int var2, int var3, CxbiWFWtxH.NFWIyGPefV<T> var4) {
      this.fayCuWPDpx = 2 * var3 + 1;
      this.fbrdIynxwc = var1 - var3;
      this.flqSVjizRw = var2 - var3;
      this.cache = new Object[this.fayCuWPDpx * this.fayCuWPDpx];

      for (int var5 = 0; var5 < this.fayCuWPDpx; var5++) {
         for (int var6 = 0; var6 < this.fayCuWPDpx; var6++) {
            this.cache[var5 * this.fayCuWPDpx + var6] = var4.get(this.fbrdIynxwc + var6, this.flqSVjizRw + var5);
         }
      }
   }

   static <T> CxbiWFWtxH<T> create(int var0, int var1, int var2, CxbiWFWtxH.NFWIyGPefV<T> var3) {
      return new CxbiWFWtxH<>(var0, var1, var2, var3);
   }

   T get(int var1, int var2) {
      int var3 = var1 - this.fbrdIynxwc;
      int var4 = var2 - this.flqSVjizRw;
      if (var3 >= 0 && var4 >= 0 && var3 < this.fayCuWPDpx && var4 < this.fayCuWPDpx) {
         return (T)this.cache[var4 * this.fayCuWPDpx + var3];
      } else {
         throw new IllegalArgumentException("chunk " + var1 + " " + var2 + " is outside the cache");
      }
   }

   interface NFWIyGPefV<T> {
      T get(int var1, int var2);
   }
}
