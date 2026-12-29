package mobius.sgvulkanite.blaze;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import org.lwjgl.opengl.GL31;

final class CDuxxWTFCs {
   final int fuPrAfaNXQ;
   final String[] fGXGuJyxwz;
   final int[] fuJITNvHEd;
   final boolean[] fhDImoKcKv;
   final String[] fsUGBlGdmV;
   final int[] fAZenMLgMh;

   private CDuxxWTFCs(int var1, String[] var2, int[] var3, boolean[] var4, String[] var5, int[] var6) {
      this.fuPrAfaNXQ = var1;
      this.fGXGuJyxwz = var2;
      this.fuJITNvHEd = var3;
      this.fhDImoKcKv = var4;
      this.fsUGBlGdmV = var5;
      this.fAZenMLgMh = var6;
   }

   static CDuxxWTFCs mgGuLvayZd(CnVKmnXYTe var0) {
      int var1 = mgFZgXmcPK(CiDOukYTnA.VERTEX, var0.mHGPyzZuEt(), var0);

      int var2;
      try {
         var2 = mgFZgXmcPK(CiDOukYTnA.FRAGMENT, var0.myLyHXXSDp(), var0);
      } catch (RuntimeException var17) {
         GL31.glDeleteShader(var1);
         throw var17;
      }

      int var3 = GL31.glCreateProgram();
      GL31.glAttachShader(var3, var1);
      GL31.glAttachShader(var3, var2);
      GL31.glLinkProgram(var3);
      GL31.glDeleteShader(var1);
      GL31.glDeleteShader(var2);
      if (GL31.glGetProgrami(var3, 35714) == 0) {
         String var18 = GL31.glGetProgramInfoLog(var3);
         GL31.glDeleteProgram(var3);
         throw new IllegalStateException("link: " + var18);
      }

      int var4 = GL31.glGetInteger(35725);
      GL31.glUseProgram(var3);
      List var5 = var0.mUOECkfLhy();
      String[] var6 = new String[var5.size()];
      int[] var7 = new int[var5.size()];
      boolean[] var8 = new boolean[var5.size()];
      int var9 = 0;
      int var10 = 0;
      List var11 = var0.mUxdzppRVA();
      String[] var12 = var11.toArray(new String[0]);
      int[] var13 = new int[var12.length];

      for (int var14 = 0; var14 < var12.length; var14++) {
         int var15 = GL31.glGetUniformLocation(var3, var12[var14]);
         if (var15 < 0) {
            var13[var14] = -1;
         } else {
            GL31.glUniform1i(var15, var10);
            var13[var14] = var10++;
         }
      }

      for (int var19 = 0; var19 < var6.length; var19++) {
         CnVKmnXYTe.NeDIApOpnw var20 = (CnVKmnXYTe.NeDIApOpnw)var5.get(var19);
         var6[var19] = var20.name();
         if (var20.type() == CyVZeQdvCb.UNIFORM_BUFFER) {
            var8[var19] = true;
            int var16 = GL31.glGetUniformBlockIndex(var3, var20.name());
            if (var16 == -1) {
               var7[var19] = -1;
            } else {
               GL31.glUniformBlockBinding(var3, var16, var9);
               var7[var19] = var9++;
            }
         } else {
            int var21 = GL31.glGetUniformLocation(var3, var20.name());
            if (var21 < 0) {
               var7[var19] = -1;
            } else {
               GL31.glUniform1i(var21, var10);
               var7[var19] = var10++;
            }
         }
      }

      GL31.glUseProgram(var4);
      CIDpbVupQJ.mLEZdgbxwd(33506, var3, () -> var0.mUDqzQeDZO().toString());
      return new CDuxxWTFCs(var3, var6, var7, var8, var12, var13);
   }

   int mqWIyoQcbh(String var1) {
      for (int var2 = 0; var2 < this.fGXGuJyxwz.length; var2++) {
         if (this.fGXGuJyxwz[var2].equals(var1)) {
            return this.fuJITNvHEd[var2];
         }
      }

      return -1;
   }

   boolean mJEyXIFVQZ(String var1) {
      for (int var2 = 0; var2 < this.fGXGuJyxwz.length; var2++) {
         if (this.fGXGuJyxwz[var2].equals(var1)) {
            return this.fhDImoKcKv[var2];
         }
      }

      return false;
   }

   int mFURcpiTJF(String var1) {
      for (int var2 = 0; var2 < this.fsUGBlGdmV.length; var2++) {
         if (this.fsUGBlGdmV[var2].equals(var1)) {
            return this.fAZenMLgMh[var2];
         }
      }

      return -1;
   }

   void close() {
      GL31.glDeleteProgram(this.fuPrAfaNXQ);
   }

   private static int mgFZgXmcPK(CiDOukYTnA var0, ResourceLocation var1, CnVKmnXYTe var2) {
      String var3 = source(var1, var0, var2);
      int var4 = GL31.glCreateShader(var0.gl);
      GL31.glShaderSource(var4, var3);
      GL31.glCompileShader(var4);
      if (GL31.glGetShaderi(var4, 35713) == 0) {
         String var5 = GL31.glGetShaderInfoLog(var4);
         GL31.glDeleteShader(var4);
         throw new IllegalStateException(var1 + var0.extension + ": " + var5);
      } else {
         return var4;
      }
   }

   static String source(ResourceLocation var0, CiDOukYTnA var1, CnVKmnXYTe var2) {
      String var3 = read(new ResourceLocation(var0.m_135827_(), "shaders/" + var0.m_135815_() + var1.extension));
      StringBuilder var4 = new StringBuilder();
      HashSet var5 = new HashSet();
      boolean var6 = false;

      for (String var10 : var3.split("\n", -1)) {
         String var11 = var10.trim();
         if (!var6 && var11.startsWith("#version")) {
            var4.append(var10).append('\n');

            for (String var13 : var2.mzGmqWYtkY()) {
               var4.append("#define ").append(var13).append('\n');
            }

            var6 = true;
         } else if (var11.startsWith("#moj_import")) {
            mMyzvzNylg(var11, var4, var5);
         } else {
            var4.append(var10).append('\n');
         }
      }

      return var4.toString();
   }

   private static void mMyzvzNylg(String var0, StringBuilder var1, Set<String> var2) {
      int var3 = var0.indexOf(60);
      int var4 = var0.indexOf(62);
      if (var3 < 0 || var4 < var3) {
         var3 = var0.indexOf(34);
         var4 = var0.lastIndexOf(34);
      }

      String var5 = var0.substring(var3 + 1, var4);
      if (var2.add(var5)) {
         ResourceLocation var6 = new ResourceLocation(var5);
         ResourceLocation var7 = "minecraft".equals(var6.m_135827_())
            ? new ResourceLocation("sgvulkanite", "shaders/include/mc/" + var6.m_135815_())
            : new ResourceLocation(var6.m_135827_(), "shaders/include/" + var6.m_135815_());

         for (String var11 : read(var7).split("\n", -1)) {
            String var12 = var11.trim();
            if (!var12.startsWith("#version")) {
               if (var12.startsWith("#moj_import")) {
                  mMyzvzNylg(var12, var1, var2);
               } else {
                  var1.append(var11).append('\n');
               }
            }
         }
      }
   }

   private static String read(ResourceLocation var0) {
      String var1 = null;
      Optional var2 = Minecraft.m_91087_().m_91098_().m_213713_(var0);

      try {
         if (var2.isPresent()) {
            try (BufferedReader var3 = ((Resource)var2.get()).m_215508_()) {
               var1 = var3.lines().collect(Collectors.joining("\n"));
            }
         } else {
            InputStream var12 = CDuxxWTFCs.class.getResourceAsStream("/assets/" + var0.m_135827_() + "/" + var0.m_135815_());
            if (var12 != null) {
               try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var12, StandardCharsets.UTF_8))) {
                  var1 = var4.lines().collect(Collectors.joining("\n"));
               }
            }
         }
      } catch (IOException var11) {
         throw new IllegalStateException("cannot read " + var0 + ": " + var11);
      }

      if (var1 == null) {
         throw new IllegalStateException("no shader file " + var0);
      } else {
         return var1;
      }
   }
}
