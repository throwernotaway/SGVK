package mobius.sgvulkanite.blaze;

import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

public final class CJcTLeSQUp {
   private static int fTgzeifEza;
   private static int fSAgOLbTkA;
   private static int fUdalwLSTP;
   private static final String VERTEX = "#version 150\nvoid main() {\n\tvec2 at = vec2(float((gl_VertexID << 1) & 2), float(gl_VertexID & 2));\n\tgl_Position = vec4(at * 2.0 - 1.0, 0.0, 1.0);\n}\n";
   private static final String ftCUmIUuUE = "#version 150\nout vec4 color;\nvoid main() {\n\tcolor = vec4(1.0);\n}\n";
   private static final String fbBEjWEybC = "#version 150\nuniform sampler2D Mask;\nout vec4 color;\nvoid main() {\n\tif (texelFetch(Mask, ivec2(gl_FragCoord.xy), 0).r < 0.5) {\n\t\tdiscard;\n\t}\n\tcolor = vec4(0.0);\n}\n";

   private CJcTLeSQUp() {
   }

   private static int mPkzqSwHcp(int var0, String var1) {
      int var2 = GL30.glCreateShader(var0);
      GL30.glShaderSource(var2, var1);
      GL30.glCompileShader(var2);
      if (GL30.glGetShaderi(var2, 35713) == 0) {
         throw new IllegalStateException("SGVulkanite stencil stamp shader: " + GL30.glGetShaderInfoLog(var2));
      } else {
         return var2;
      }
   }

   private static int mAFtWyZOFG(String var0) {
      int var1 = GL30.glCreateProgram();
      int var2 = mPkzqSwHcp(
         35633,
         "#version 150\nvoid main() {\n\tvec2 at = vec2(float((gl_VertexID << 1) & 2), float(gl_VertexID & 2));\n\tgl_Position = vec4(at * 2.0 - 1.0, 0.0, 1.0);\n}\n"
      );
      int var3 = mPkzqSwHcp(35632, var0);
      GL30.glAttachShader(var1, var2);
      GL30.glAttachShader(var1, var3);
      GL30.glBindFragDataLocation(var1, 0, "color");
      GL30.glLinkProgram(var1);
      GL30.glDeleteShader(var2);
      GL30.glDeleteShader(var3);
      if (GL30.glGetProgrami(var1, 35714) == 0) {
         throw new IllegalStateException("SGVulkanite stencil stamp program: " + GL30.glGetProgramInfoLog(var1));
      } else {
         return var1;
      }
   }

   public static void stamp(CxHGaixtWg var0, CxHGaixtWg var1, CxHGaixtWg var2, int var3, int var4) {
      if (fTgzeifEza == 0) {
         fTgzeifEza = mAFtWyZOFG("#version 150\nout vec4 color;\nvoid main() {\n\tcolor = vec4(1.0);\n}\n");
         fSAgOLbTkA = mAFtWyZOFG(
            "#version 150\nuniform sampler2D Mask;\nout vec4 color;\nvoid main() {\n\tif (texelFetch(Mask, ivec2(gl_FragCoord.xy), 0).r < 0.5) {\n\t\tdiscard;\n\t}\n\tcolor = vec4(0.0);\n}\n"
         );
         fUdalwLSTP = GL30.glGenVertexArrays();
      }

      CIDpbVupQJ.NHJMndUlWc var5 = new CIDpbVupQJ.NHJMndUlWc();
      int var6 = GL30.glGetInteger(2962);
      int var7 = GL30.glGetInteger(2967);
      int var8 = GL30.glGetInteger(2963);
      int var9 = GL30.glGetInteger(2964);
      int var10 = GL30.glGetInteger(2965);
      int var11 = GL30.glGetInteger(2966);
      int var12 = GL30.glGetInteger(2968);
      int var13 = GL30.glGetInteger(2961);
      GL30.glViewport(0, 0, var3, var4);
      GL30.glDisable(2929);
      GL30.glDepthMask(false);
      GL30.glDisable(3042);
      GL30.glDisable(3089);
      GL30.glDisable(2884);
      GL30.glColorMask(true, true, true, true);
      GL30.glBindVertexArray(fUdalwLSTP);
      GL30.glBindFramebuffer(36160, CyWPvCSZrq.of((CLeHjZxxBA)var1, (CLeHjZxxBA)var0));
      GL30.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
      GL30.glClear(16384);
      GL30.glStencilMask(0);
      GL30.glStencilOp(7680, 7680, 7680);
      GL30.glUseProgram(fTgzeifEza);
      GL30.glDrawArrays(4, 0, 3);
      GL30.glBindFramebuffer(36160, CyWPvCSZrq.of(null, (CLeHjZxxBA)var2));
      GL30.glStencilMask(255);
      GL30.glClearStencil(0);
      GL30.glClear(1024);
      GL30.glStencilFunc(519, var7, 255);
      GL30.glStencilOp(7680, 7680, 7681);
      GL30.glUseProgram(fSAgOLbTkA);
      var5.mYVXABshfJ(0);
      GL30.glActiveTexture(33984);
      GL30.glBindTexture(3553, ((CLeHjZxxBA)var1).texture().id);
      GL33.glBindSampler(0, 0);
      GL30.glUniform1i(GL30.glGetUniformLocation(fSAgOLbTkA, "Mask"), 0);
      GL30.glDrawArrays(4, 0, 3);
      GL30.glStencilFunc(var6, var7, var8);
      GL30.glStencilOp(var9, var10, var11);
      GL30.glStencilMask(var12);
      GL30.glClearStencil(var13);
      var5.mQnnywnkQS();
   }
}
