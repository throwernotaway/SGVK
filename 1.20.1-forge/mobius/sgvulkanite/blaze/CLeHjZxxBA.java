package mobius.sgvulkanite.blaze;

public final class CLeHjZxxBA extends CxHGaixtWg {
   private boolean fMpdcPuULZ;

   CLeHjZxxBA(CpszlbJAZS var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public CpszlbJAZS texture() {
      return (CpszlbJAZS)super.texture();
   }

   @Override
   public boolean isClosed() {
      return this.fMpdcPuULZ || this.texture().isClosed();
   }

   @Override
   public void close() {
      this.fMpdcPuULZ = true;
   }
}
