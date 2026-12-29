package mobius.sgvulkanite.blaze;

public record CcfGVEBRqr(int sourceColor, int destColor, int sourceAlpha, int destAlpha) {
   public static final CcfGVEBRqr TRANSLUCENT = new CcfGVEBRqr(770, 771, 1, 771);
   public static final CcfGVEBRqr TRANSLUCENT_PREMULTIPLIED_ALPHA = new CcfGVEBRqr(1, 771, 1, 771);
   public static final CcfGVEBRqr ADDITIVE = new CcfGVEBRqr(1, 1, 1, 1);

   public CcfGVEBRqr(int var1, int var2) {
      this(var1, var2, var1, var2);
   }
}
