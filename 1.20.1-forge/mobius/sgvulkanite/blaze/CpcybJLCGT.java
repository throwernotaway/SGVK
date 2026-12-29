package mobius.sgvulkanite.blaze;

public abstract class CpcybJLCGT implements AutoCloseable {
   public static final int USAGE_COPY_DST = 1;
   public static final int USAGE_COPY_SRC = 2;
   public static final int USAGE_TEXTURE_BINDING = 4;
   public static final int USAGE_RENDER_ATTACHMENT = 8;
   public static final int USAGE_CUBEMAP_COMPATIBLE = 16;
   private final int fJwjMQEVeR;
   private final String fIBDCDTexM;
   private final CTUXqFoPcK format;
   private final int fYQYmKocPo;
   private final int height;
   private final int fLbejyVSFp;
   private final int fJEjyIHVFw;

   public CpcybJLCGT(int var1, String var2, CTUXqFoPcK var3, int var4, int var5, int var6, int var7) {
      this.fJwjMQEVeR = var1;
      this.fIBDCDTexM = var2;
      this.format = var3;
      this.fYQYmKocPo = var4;
      this.height = var5;
      this.fLbejyVSFp = var6;
      this.fJEjyIHVFw = var7;
   }

   public int getWidth(int var1) {
      return Math.max(1, this.fYQYmKocPo >> var1);
   }

   public int getHeight(int var1) {
      return Math.max(1, this.height >> var1);
   }

   public int getDepthOrLayers() {
      return this.fLbejyVSFp;
   }

   public int getMipLevels() {
      return this.fJEjyIHVFw;
   }

   public CTUXqFoPcK getFormat() {
      return this.format;
   }

   public int usage() {
      return this.fJwjMQEVeR;
   }

   public String getLabel() {
      return this.fIBDCDTexM;
   }

   @Override
   public abstract void close();

   public abstract boolean isClosed();
}
