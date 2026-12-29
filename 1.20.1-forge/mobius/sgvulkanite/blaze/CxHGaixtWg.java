package mobius.sgvulkanite.blaze;

public abstract class CxHGaixtWg implements AutoCloseable {
   private final CpcybJLCGT fBqcFOLbYs;
   private final int fPIWEjYMNR;
   private final int fNIxlWKWNh;

   public CxHGaixtWg(CpcybJLCGT var1, int var2, int var3) {
      this.fBqcFOLbYs = var1;
      this.fPIWEjYMNR = var2;
      this.fNIxlWKWNh = var3;
   }

   @Override
   public abstract void close();

   public CpcybJLCGT texture() {
      return this.fBqcFOLbYs;
   }

   public int baseMipLevel() {
      return this.fPIWEjYMNR;
   }

   public int mipLevels() {
      return this.fNIxlWKWNh;
   }

   public int getWidth(int var1) {
      return this.fBqcFOLbYs.getWidth(this.fPIWEjYMNR + var1);
   }

   public int getHeight(int var1) {
      return this.fBqcFOLbYs.getHeight(this.fPIWEjYMNR + var1);
   }

   public abstract boolean isClosed();
}
