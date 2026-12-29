package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.vertex.BufferUploader;
import java.nio.ByteBuffer;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.KHRDebug;
import org.lwjgl.system.MemoryStack;

final class CIDpbVupQJ {
   private static int fmZJyBoOiO;
   private static int fexMFhJNmG;

   private CIDpbVupQJ() {
   }

   static void mLEZdgbxwd(int var0, int var1, Supplier<String> var2) {
      if (GL.getCapabilities().GL_KHR_debug) {
         String var3 = (String)var2.get();
         if (var3 != null) {
            KHRDebug.glObjectLabel(var0, var1, var3.length() > 200 ? var3.substring(0, 200) : var3);
         }
      }
   }

   static void mycOEsfKJr(int var0) {
      fexMFhJNmG = GL33.glGetInteger(32873);
      GL33.glBindTexture(3553, var0);
   }

   static void mOObOGgich() {
      GL33.glBindTexture(3553, fexMFhJNmG);
   }

   static int mZXFqNbJow() {
      if (fmZJyBoOiO == 0) {
         fmZJyBoOiO = GL33.glGenVertexArrays();
      }

      return fmZJyBoOiO;
   }

   static void mqIxPLGeDm(int var0, boolean var1) {
      if (var1) {
         GL33.glEnable(var0);
      } else {
         GL33.glDisable(var0);
      }
   }

   static final class NHJMndUlWc {
      final int fjIyNeZsRG = GL33.glGetInteger(36006);
      final int fyYAqySjeH = GL33.glGetInteger(36010);
      final int[] fdcYAIbDBe = new int[4];
      final boolean fOyThemAvd = GL33.glIsEnabled(3042);
      final int fWXpKoPzAC = GL33.glGetInteger(32969);
      final int fnwlsuABxo = GL33.glGetInteger(32968);
      final int fjuOnLBtmb = GL33.glGetInteger(32971);
      final int fFwIWIkTDY = GL33.glGetInteger(32970);
      final boolean depth = GL33.glIsEnabled(2929);
      final int fywsQIXbfj = GL33.glGetInteger(2932);
      final boolean fTPFRiVOXG = GL33.glGetBoolean(2930);
      final boolean futaTJPZfp = GL33.glIsEnabled(2884);
      final boolean fNxcbHTwWy = GL33.glIsEnabled(3089);
      final int[] fLclUJaHMC = new int[4];
      final boolean[] fijdiszeUu = new boolean[4];
      final boolean fQqaEZaumi = GL33.glIsEnabled(32823);
      final int fRxokHTydZ = GL33.glGetInteger(35725);
      final int fNzEYKVBmG = GL33.glGetInteger(34229);
      final int fLDeXqxYRB = GL33.glGetInteger(34016);
      final double fSqTjUPKqy = GL33.glGetDouble(2931);
      final float[] fWsOnsCqvi = new float[4];
      final int[] fXpYzQgYqg = new int[32];
      final int[] fviVlQEtSD = new int[32];
      int ftMpRnfdVx;

      NHJMndUlWc() {
         GL33.glGetIntegerv(2978, this.fdcYAIbDBe);
         GL33.glGetIntegerv(3088, this.fLclUJaHMC);
         GL33.glGetFloatv(3106, this.fWsOnsCqvi);
         ByteBuffer var1 = MemoryStack.stackPush().malloc(4);

         try {
            GL33.glGetBooleanv(3107, var1);

            for (int var2 = 0; var2 < 4; var2++) {
               this.fijdiszeUu[var2] = var1.get(var2) != 0;
            }
         } finally {
            MemoryStack.stackPop();
         }
      }

      void mYVXABshfJ(int var1) {
         if ((this.ftMpRnfdVx & 1 << var1) == 0) {
            this.ftMpRnfdVx |= 1 << var1;
            GL33.glActiveTexture(33984 + var1);
            this.fXpYzQgYqg[var1] = GL33.glGetInteger(32873);
            this.fviVlQEtSD[var1] = GL33.glGetInteger(35884);
         }
      }

      void mQnnywnkQS() {
         for (int var1 = 0; var1 < 32; var1++) {
            if ((this.ftMpRnfdVx & 1 << var1) != 0) {
               GL33.glActiveTexture(33984 + var1);
               GL33.glBindTexture(3553, this.fXpYzQgYqg[var1]);
               GL33.glBindTexture(35882, this.fviVlQEtSD[var1]);
               GL33.glBindSampler(var1, 0);
            }
         }

         GL33.glActiveTexture(this.fLDeXqxYRB);
         GL33.glBindFramebuffer(36009, this.fjIyNeZsRG);
         GL33.glBindFramebuffer(36008, this.fyYAqySjeH);
         GL33.glViewport(this.fdcYAIbDBe[0], this.fdcYAIbDBe[1], this.fdcYAIbDBe[2], this.fdcYAIbDBe[3]);
         CIDpbVupQJ.mqIxPLGeDm(3042, this.fOyThemAvd);
         GL33.glBlendFuncSeparate(this.fWXpKoPzAC, this.fnwlsuABxo, this.fjuOnLBtmb, this.fFwIWIkTDY);
         CIDpbVupQJ.mqIxPLGeDm(2929, this.depth);
         GL33.glDepthFunc(this.fywsQIXbfj);
         GL33.glDepthMask(this.fTPFRiVOXG);
         CIDpbVupQJ.mqIxPLGeDm(2884, this.futaTJPZfp);
         CIDpbVupQJ.mqIxPLGeDm(3089, this.fNxcbHTwWy);
         GL33.glScissor(this.fLclUJaHMC[0], this.fLclUJaHMC[1], this.fLclUJaHMC[2], this.fLclUJaHMC[3]);
         GL33.glColorMask(this.fijdiszeUu[0], this.fijdiszeUu[1], this.fijdiszeUu[2], this.fijdiszeUu[3]);
         CIDpbVupQJ.mqIxPLGeDm(32823, this.fQqaEZaumi);
         GL33.glClearDepth(this.fSqTjUPKqy);
         GL33.glClearColor(this.fWsOnsCqvi[0], this.fWsOnsCqvi[1], this.fWsOnsCqvi[2], this.fWsOnsCqvi[3]);
         GL33.glUseProgram(this.fRxokHTydZ);
         GL33.glBindVertexArray(this.fNzEYKVBmG);
         BufferUploader.m_231208_();
      }
   }
}
