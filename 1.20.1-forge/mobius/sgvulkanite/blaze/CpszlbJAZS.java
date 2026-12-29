package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.platform.GlStateManager;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL12;

public final class CpszlbJAZS extends CpcybJLCGT {
   final int id;
   private final boolean fxwLCLXiBb;
   private boolean fENrHoHNvA;

   CpszlbJAZS(int var1, String var2, CTUXqFoPcK var3, int var4, int var5, int var6) {
      super(var1, var2, var3, var4, var5, 1, var6);
      this.fxwLCLXiBb = true;
      this.id = GlStateManager._genTexture();
      CIDpbVupQJ.mycOEsfKJr(this.id);
      GL12.glTexParameteri(3553, 33085, var6 - 1);
      GL12.glTexParameteri(3553, 10241, 9728);
      GL12.glTexParameteri(3553, 10240, 9728);

      for (int var7 = 0; var7 < var6; var7++) {
         GL12.glTexImage2D(3553, var7, var3.internal, this.getWidth(var7), this.getHeight(var7), 0, var3.format, var3.type, (ByteBuffer)null);
      }

      CIDpbVupQJ.mOObOGgich();
      CIDpbVupQJ.mLEZdgbxwd(5890, this.id, () -> var2);
   }

   private CpszlbJAZS(int var1, String var2, CTUXqFoPcK var3, int var4, int var5) {
      super(15, var2, var3, var4, var5, 1, 1);
      this.fxwLCLXiBb = false;
      this.id = var1;
   }

   static CpszlbJAZS foreign(int var0, String var1, CTUXqFoPcK var2, int var3, int var4) {
      return new CpszlbJAZS(var0, var1, var2, var3, var4);
   }

   public int glId() {
      return this.id;
   }

   @Override
   public boolean isClosed() {
      return this.fENrHoHNvA;
   }

   @Override
   public void close() {
      if (!this.fENrHoHNvA) {
         this.fENrHoHNvA = true;
         CyWPvCSZrq.mNKZIfItCV(this.id);
         if (this.fxwLCLXiBb) {
            GlStateManager._deleteTexture(this.id);
         }
      }
   }
}
