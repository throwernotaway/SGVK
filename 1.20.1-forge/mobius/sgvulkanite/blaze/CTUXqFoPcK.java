package mobius.sgvulkanite.blaze;

public enum CTUXqFoPcK {
   RGBA8(4, 32856, 6408, 5121),
   RED8(1, 33321, 6403, 5121),
   RED8I(1, 33329, 36244, 5120),
   RG32UI(8, 33340, 33320, 5125),
   DEPTH32(4, 36012, 6402, 5126),
   DEPTH32_STENCIL(8, 36013, 34041, 36269);

   private final int pixelSize;
   final int internal;
   final int format;
   final int type;

   CTUXqFoPcK(int var3, int var4, int var5, int var6) {
      this.pixelSize = var3;
      this.internal = var4;
      this.format = var5;
      this.type = var6;
   }

   public int pixelSize() {
      return this.pixelSize;
   }

   public boolean hasColorAspect() {
      return this != DEPTH32 && this != DEPTH32_STENCIL;
   }

   public boolean hasDepthAspect() {
      return this == DEPTH32 || this == DEPTH32_STENCIL;
   }
}
