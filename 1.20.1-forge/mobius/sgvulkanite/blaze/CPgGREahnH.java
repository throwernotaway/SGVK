package mobius.sgvulkanite.blaze;

import java.nio.ByteBuffer;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL31;

public final class CPgGREahnH extends CmVZzDmnyo {
   public final int handle;
   private final Supplier<String> fkMKCjwxLH;
   private boolean fvBtXaXSew;
   private int fOsMoBPPvn;

   CPgGREahnH(Supplier<String> var1, int var2, long var3, @Nullable ByteBuffer var5) {
      super(var2, var3);
      this.fkMKCjwxLH = var1;
      this.handle = GL31.glGenBuffers();
      GL31.glBindBuffer(36663, this.handle);
      int var6 = (var2 & 3) != 0 ? 35040 : 35048;
      if (var5 != null) {
         GL31.glBufferData(36663, var5, var6);
      } else {
         GL31.glBufferData(36663, var3, var6);
      }

      GL31.glBindBuffer(36663, 0);
      CIDpbVupQJ.mLEZdgbxwd(33504, this.handle, var1);
   }

   public String label() {
      return this.fkMKCjwxLH.get();
   }

   public int texelsId() {
      return this.texels();
   }

   int texels() {
      if (this.fOsMoBPPvn == 0) {
         this.fOsMoBPPvn = GL31.glGenTextures();
         GL31.glBindTexture(35882, this.fOsMoBPPvn);
         GL31.glTexBuffer(35882, 36208, this.handle);
         GL31.glBindTexture(35882, 0);
      }

      return this.fOsMoBPPvn;
   }

   @Override
   public boolean isClosed() {
      return this.fvBtXaXSew;
   }

   @Override
   public void close() {
      if (!this.fvBtXaXSew) {
         this.fvBtXaXSew = true;
         if (this.fOsMoBPPvn != 0) {
            GL31.glDeleteTextures(this.fOsMoBPPvn);
            this.fOsMoBPPvn = 0;
         }

         GL31.glDeleteBuffers(this.handle);
      }
   }
}
