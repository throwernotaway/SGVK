package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL31;

final class CPItwXjacJ implements CtCLYdDNsl {
   @Override
   public CKcoPstMrd createRenderPass(Supplier<String> var1, CxHGaixtWg var2, OptionalInt var3) {
      return this.createRenderPass(var1, var2, var3, null, OptionalDouble.empty());
   }

   @Override
   public CKcoPstMrd createRenderPass(Supplier<String> var1, @Nullable CxHGaixtWg var2, OptionalInt var3, @Nullable CxHGaixtWg var4, OptionalDouble var5) {
      return new CKoukVYELV(var1, (CLeHjZxxBA)var2, var3, (CLeHjZxxBA)var4, var5);
   }

   private static CLeHjZxxBA mbOLgwVBrT(CpcybJLCGT var0) {
      return new CLeHjZxxBA((CpszlbJAZS)var0, 0, 1);
   }

   @Override
   public void clearColorTexture(CpcybJLCGT var1, int var2) {
      this.createRenderPass(() -> "SGVulkanite clear", mbOLgwVBrT(var1), OptionalInt.of(var2)).close();
   }

   @Override
   public void clearColorAndDepthTextures(CpcybJLCGT var1, int var2, CpcybJLCGT var3, double var4) {
      this.createRenderPass(() -> "SGVulkanite clear", mbOLgwVBrT(var1), OptionalInt.of(var2), mbOLgwVBrT(var3), OptionalDouble.of(var4)).close();
   }

   @Override
   public void clearColorAndDepthTextures(CpcybJLCGT var1, int var2, CpcybJLCGT var3, double var4, int var6, int var7, int var8, int var9) {
      CIDpbVupQJ.NHJMndUlWc var10 = new CIDpbVupQJ.NHJMndUlWc();
      GL31.glBindFramebuffer(36160, CyWPvCSZrq.of(mbOLgwVBrT(var1), mbOLgwVBrT(var3)));
      GL31.glEnable(3089);
      GL31.glScissor(var6, var7, var8, var9);
      GL31.glColorMask(true, true, true, true);
      GL31.glDepthMask(true);
      GL31.glClearColor((var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F, (var2 >>> 24) / 255.0F);
      GL31.glClearDepth(var4);
      GL31.glClear(16640);
      var10.mQnnywnkQS();
   }

   @Override
   public void clearDepthTexture(CpcybJLCGT var1, double var2) {
      this.createRenderPass(() -> "SGVulkanite clear", null, OptionalInt.empty(), mbOLgwVBrT(var1), OptionalDouble.of(var2)).close();
   }

   @Override
   public void writeToBuffer(CgZkprwoND var1, ByteBuffer var2) {
      if (var2.remaining() > var1.length()) {
         throw new IllegalArgumentException("writing " + var2.remaining() + " bytes into a slice of " + var1.length());
      }

      GL31.glBindBuffer(36663, ((CPgGREahnH)var1.buffer()).handle);
      GL31.glBufferSubData(36663, var1.offset(), var2);
      GL31.glBindBuffer(36663, 0);
   }

   @Override
   public void copyToBuffer(CgZkprwoND var1, CgZkprwoND var2) {
      GL31.glBindBuffer(36662, ((CPgGREahnH)var1.buffer()).handle);
      GL31.glBindBuffer(36663, ((CPgGREahnH)var2.buffer()).handle);
      GL31.glCopyBufferSubData(36662, 36663, var1.offset(), var2.offset(), Math.min(var1.length(), var2.length()));
      GL31.glBindBuffer(36662, 0);
      GL31.glBindBuffer(36663, 0);
   }

   @Override
   public void writeToTexture(CpcybJLCGT var1, NativeImage var2) {
      this.writeToTexture(var1, var2, 0, 0, 0, 0, var2.m_84982_(), var2.m_85084_(), 0, 0);
   }

   @Override
   public void writeToTexture(CpcybJLCGT var1, NativeImage var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      CPItwXjacJ.NFDhKRXdBo var11 = new CPItwXjacJ.NFDhKRXdBo(var2.m_85102_().m_85161_(), var2.m_84982_(), var9, var10);
      CIDpbVupQJ.mycOEsfKJr(((CpszlbJAZS)var1).id);
      GL31.nglTexSubImage2D(3553, var3, var5, var6, var7, var8, var2.m_85102_().m_85170_(), 5121, var2.f_84964_);
      CIDpbVupQJ.mOObOGgich();
      var11.mwnjQStcyI();
   }

   @Override
   public void writeToTexture(CpcybJLCGT var1, ByteBuffer var2, Format var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      CPItwXjacJ.NFDhKRXdBo var10 = new CPItwXjacJ.NFDhKRXdBo(var3.m_85161_(), var8, 0, 0);
      CIDpbVupQJ.mycOEsfKJr(((CpszlbJAZS)var1).id);
      GL31.glTexSubImage2D(3553, var4, var6, var7, var8, var9, var3.m_85170_(), 5121, var2);
      CIDpbVupQJ.mOObOGgich();
      var10.mwnjQStcyI();
   }

   @Override
   public void copyTextureToTexture(CpcybJLCGT var1, CpcybJLCGT var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      CIDpbVupQJ.NHJMndUlWc var10 = new CIDpbVupQJ.NHJMndUlWc();
      boolean var11 = var1.getFormat().hasDepthAspect();
      CLeHjZxxBA var12 = new CLeHjZxxBA((CpszlbJAZS)var1, var3, 1);
      CLeHjZxxBA var13 = new CLeHjZxxBA((CpszlbJAZS)var2, var3, 1);
      GL31.glBindFramebuffer(36008, var11 ? CyWPvCSZrq.of(null, var12) : CyWPvCSZrq.of(var12, null));
      GL31.glBindFramebuffer(36009, var11 ? CyWPvCSZrq.of(null, var13) : CyWPvCSZrq.of(var13, null));
      GL31.glDisable(3089);
      if (var11) {
         GL31.glDepthMask(true);
      } else {
         GL31.glColorMask(true, true, true, true);
      }

      GL31.glBlitFramebuffer(var6, var7, var6 + var8, var7 + var9, var4, var5, var4 + var8, var5 + var9, var11 ? 256 : 16384, 9728);
      var10.mQnnywnkQS();
   }

   @Override
   public void presentTexture(CxHGaixtWg var1) {
      CIDpbVupQJ.NHJMndUlWc var2 = new CIDpbVupQJ.NHJMndUlWc();
      Window var3 = Minecraft.m_91087_().m_91268_();
      GL31.glBindFramebuffer(36008, CyWPvCSZrq.of((CLeHjZxxBA)var1, null));
      GL31.glBindFramebuffer(36009, 0);
      GL31.glDisable(3089);
      GL31.glColorMask(true, true, true, true);
      GL31.glBlitFramebuffer(0, 0, var1.getWidth(0), var1.getHeight(0), 0, 0, var3.m_85441_(), var3.m_85442_(), 16384, 9728);
      var2.mQnnywnkQS();
   }

   private static final class NFDhKRXdBo {
      private final int feoaitVNkU = GL31.glGetInteger(3317);
      private final int fESoNzmfRk = GL31.glGetInteger(3314);
      private final int faHTQXdHKY = GL31.glGetInteger(3316);
      private final int fwkDADToQu = GL31.glGetInteger(3315);
      private final int fweamesnKR = GL31.glGetInteger(35055);

      NFDhKRXdBo(int var1, int var2, int var3, int var4) {
         GL31.glBindBuffer(35052, 0);
         GL31.glPixelStorei(3317, var1 == 4 ? 4 : 1);
         GL31.glPixelStorei(3314, var2);
         GL31.glPixelStorei(3316, var3);
         GL31.glPixelStorei(3315, var4);
      }

      void mwnjQStcyI() {
         GL31.glPixelStorei(3317, this.feoaitVNkU);
         GL31.glPixelStorei(3314, this.fESoNzmfRk);
         GL31.glPixelStorei(3316, this.faHTQXdHKY);
         GL31.glPixelStorei(3315, this.fwkDADToQu);
         GL31.glBindBuffer(35052, this.fweamesnKR);
      }
   }
}
