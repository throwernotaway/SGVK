package mobius.sgvulkanite.pb2026c75;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.backend.api.BackendRenderPipeline;
import com.mojang.renderpearl.backend.opengl.GlRenderPipeline;
import com.mojang.renderpearl.frontend.FrontendRenderPipeline;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.EXTMeshShader;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.NVMeshShader;
import org.lwjgl.system.MemoryStack;

public final class CZnSWhZpSJ {
   public static volatile boolean enabled = Boolean.getBoolean("sgvulkanite.meshshaders");
   private static @Nullable Boolean supported;
   private static CKvGvzbgYD.Api fCimeUPOsE = CKvGvzbgYD.Api.NV_GL;
   private static boolean failed;
   public static volatile boolean still = !"false".equals(System.getProperty("sgvulkanite.meshstill"));
   public static volatile boolean moving = !"false".equals(System.getProperty("sgvulkanite.meshmoving"));
   public static volatile boolean water = !"false".equals(System.getProperty("sgvulkanite.meshwater"));
   public static volatile boolean models = !"false".equals(System.getProperty("sgvulkanite.meshmodels"));
   public static final CZnSWhZpSJ.NbaEGYQCXL WATER = new CZnSWhZpSJ.NbaEGYQCXL(
      "water", "lod_water", "#define TRANSLUCENT\n", "lod.fsh", "#define TRANSLUCENT\n", "waterRun"
   );
   public static final CZnSWhZpSJ.NbaEGYQCXL MODELS = new CZnSWhZpSJ.NbaEGYQCXL("models", "lod_model", "", "lod_model.fsh", "", "modelRun");
   private static final int[] fmcCHRbPUO = new int[4];
   private static final int[] frpuThffMF = new int[4];
   private static final int[] fEHqlDOBAy = new int[4];
   private static final int[] fCHakzCmLe = new int[4];
   private static final int[] fqckBsVZCt = new int[4];
   private static int fFlaWXWYMP;
   private static @Nullable Runnable pending;
   private static long drawn;
   public static long stillDrawn;
   public static long lateDrawn;
   private static boolean fbuXzWmcij;
   private static int fkykslfxpd;
   private static int fpSTDqomvR;
   private static final Map<Object, Integer> fXGydhcfzM = new IdentityHashMap<>();
   private static final boolean fSMgwlThYn = Boolean.getBoolean("sgvulkanite.meshdump");
   private static final Set<Integer> fyqsKkCEFO = new HashSet<>();

   private CZnSWhZpSJ() {
   }

   public static boolean supported() {
      if (supported == null) {
         GLCapabilities var0 = GL.getCapabilities();
         boolean var1 = var0.GL_KHR_shader_subgroup;
         if (CrSrKpLGkb.available() && var1 && var0.GL_NV_mesh_shader && !Boolean.getBoolean("sgvulkanite.meshext")) {
            fCimeUPOsE = CKvGvzbgYD.Api.NV_GL;
            fFlaWXWYMP = Math.max(1, Math.min(GL43C.glGetInteger(38205), 1073741824));
            supported = true;
         } else if (CrSrKpLGkb.available() && var1 && var0.GL_EXT_mesh_shader && GL43C.glGetInteger(38194) >= 32) {
            fCimeUPOsE = CKvGvzbgYD.Api.EXT_GL;
            fFlaWXWYMP = 65535;
            supported = true;
         } else {
            supported = false;
         }

         if (supported) {
            SGVulkanite.LOGGER
               .info(
                  "SGVK D0217 {} {}",
                  fCimeUPOsE == CKvGvzbgYD.Api.NV_GL ? "GL_NV_mesh_shader, " + fFlaWXWYMP + " tasks a draw at most" : "GL_EXT_mesh_shader",
                  enabled ? "on" : "off (/sgvulkanite mesh)"
               );
         }
      }

      return supported;
   }

   public static boolean on() {
      return enabled && !failed && supported();
   }

   public static boolean ext() {
      return fCimeUPOsE != CKvGvzbgYD.Api.NV_GL;
   }

   public static int maxTasks() {
      return fFlaWXWYMP;
   }

   public static String debug() {
      return supported != null && supported
         ? "mesh shaders ("
            + (ext() ? "ext" : "nv")
            + ") "
            + (failed ? "failed (see log)" : (enabled ? "on" : "off"))
            + ", draws "
            + drawn
            + " (standing still "
            + stillDrawn
            + ", late "
            + lateDrawn
            + ", water "
            + WATER.drawn
            + (WATER.failed ? " failed" : "")
            + ", models "
            + MODELS.drawn
            + (MODELS.failed ? " failed" : "")
            + ")"
         : "";
   }

   public static void setPending(@Nullable Runnable var0, Object var1, @Nullable GpuBuffer var2) {
      pending = var0;
      fkykslfxpd = mlPUeOREBq(var1);
      Integer var3 = var2 == null ? -1 : CrSrKpLGkb.handle(var2);
      fpSTDqomvR = var3 == null ? 0 : var3;
   }

   public static boolean runPending() {
      Runnable var0 = pending;
      if (var0 == null) {
         return false;
      }

      pending = null;

      try {
         var0.run();
      } finally {
         GL43C.glUseProgram(fkykslfxpd);
         if (fpSTDqomvR >= 0) {
            GL43C.glBindBuffer(36671, fpSTDqomvR);
         }
      }

      drawn++;
      return true;
   }

   private static int mlPUeOREBq(Object var0) {
      Integer var1 = fXGydhcfzM.get(var0);
      if (var1 != null) {
         return var1;
      }

      int var2 = 0;
      if (var0 instanceof FrontendRenderPipeline var3 && var3.backendRenderPipeline() instanceof GlRenderPipeline var4) {
         var2 = var4.program().getProgramId();
      }

      fXGydhcfzM.put(var0, var2);
      return var2;
   }

   public static boolean missed() {
      if (pending == null) {
         return false;
      }

      pending = null;
      fail("the draw hook did not run", null);
      return true;
   }

   public static void fail(String var0, @Nullable Throwable var1) {
      failed = true;
      SGVulkanite.LOGGER.warn("SGVK D0218 {}", var0, var1);
      CJGeaUVVPo.miBJVTjZnw("mesh shaders off: " + var0 + (var1 == null ? "" : " (" + var1 + ")"));
   }

   private static int mLxyDAywMt(boolean var0, boolean var1) {
      return (var1 ? 1 : 0) | (var0 ? 2 : 0);
   }

   public static int use(boolean var0, boolean var1, @Nullable Map<String, Integer> var2) {
      if (fmcCHRbPUO[0] == 0 && !failed) {
         try {
            for (int var3 = 0; var3 < 4; var3++) {
               fmcCHRbPUO[var3] = mLJzslotxG((var3 & 2) != 0, (var3 & 1) != 0);
               frpuThffMF[var3] = GL43C.glGetUniformLocation(fmcCHRbPUO[var3], "counts");
               fEHqlDOBAy[var3] = GL43C.glGetUniformLocation(fmcCHRbPUO[var3], "region");
               fCHakzCmLe[var3] = GL43C.glGetUniformLocation(fmcCHRbPUO[var3], "listMode");
            }
         } catch (RuntimeException var5) {
            close();
            fail("building the programs", var5);
         }
      }

      int var6 = mLxyDAywMt(var0, var1);
      int var4 = fmcCHRbPUO[var6];
      CJGeaUVVPo.mlUDlSKzud((var1 ? "id list" : "id task") + (var0 ? " exact" : ""));
      if (var4 == 0) {
         return 0;
      }

      if (fqckBsVZCt[var6] != fkykslfxpd) {
         bindLike(var4, fkykslfxpd, var2);
         fqckBsVZCt[var6] = fkykslfxpd;
      } else {
         GL43C.glUseProgram(var4);
      }

      return var4;
   }

   public static void drawTasks(int var0) {
      if (var0 > 0) {
         boolean var1 = CJGeaUVVPo.on;
         if (var1) {
            CJGeaUVVPo.mevsWlpkVl(
               fCimeUPOsE == CKvGvzbgYD.Api.NV_GL ? "direct nv" : "direct ext (" + Math.min(var0, 65535) + " x " + (var0 + 65534) / 65535 + ")", var0, 0L, 0, 0
            );
         }

         if (fCimeUPOsE == CKvGvzbgYD.Api.NV_GL) {
            for (int var2 = 0; var2 < var0; var2 += fFlaWXWYMP) {
               NVMeshShader.glDrawMeshTasksNV(var2, Math.min(fFlaWXWYMP, var0 - var2));
            }
         } else {
            EXTMeshShader.glDrawMeshTasksEXT(Math.min(var0, 65535), (var0 + 65534) / 65535, 1);
         }

         if (var1) {
            CJGeaUVVPo.msPxaamCXA();
         }
      }
   }

   public static int countsAt(boolean var0) {
      return frpuThffMF[mLxyDAywMt(var0, false)];
   }

   public static int regionAt(boolean var0) {
      return fEHqlDOBAy[mLxyDAywMt(var0, false)];
   }

   public static int listAt(boolean var0) {
      return fCHakzCmLe[mLxyDAywMt(var0, true)];
   }

   public static void draw(long var0, int var2) {
      boolean var3 = CJGeaUVVPo.on;
      if (var3) {
         CJGeaUVVPo.mevsWlpkVl(fCimeUPOsE == CKvGvzbgYD.Api.NV_GL ? "indirect nv (count, first)" : "indirect ext (x, y, z)", -1, var0, var2, commandBytes());
      }

      if (fCimeUPOsE == CKvGvzbgYD.Api.NV_GL) {
         NVMeshShader.glMultiDrawMeshTasksIndirectNV(var0, var2, 8);
      } else {
         EXTMeshShader.glMultiDrawMeshTasksIndirectEXT(var0, var2, 12);
      }

      if (var3) {
         CJGeaUVVPo.msPxaamCXA();
      }
   }

   public static int commandBytes() {
      return ext() ? 12 : 8;
   }

   public static void dump() {
      mUjnzjFYdB(GL43C.glGetInteger(35725));
   }

   public static @Nullable Map<String, Integer> uniformIndices(Object var0) {
      return var0 instanceof FrontendRenderPipeline var1 ? new HashMap<>(var1.uniformIndices()) : null;
   }

   public static void dumpPipeline(Object var0) {
      if (fSMgwlThYn && var0 instanceof FrontendRenderPipeline var1) {
         try {
            BackendRenderPipeline var2 = var1.backendRenderPipeline();
            Method var3 = var2.getClass().getDeclaredMethod("program");
            var3.setAccessible(true);
            Object var4 = var3.invoke(var2);
            Method var5 = var4.getClass().getDeclaredMethod("getProgramId");
            var5.setAccessible(true);
            int var6 = (Integer)var5.invoke(var4);
            if (fyqsKkCEFO.contains(var6)) {
               return;
            }

            Map var7 = uniformIndices(var0);
            StringBuilder var8 = new StringBuilder();

            for (String var10 : var7.keySet()) {
               String var11 = blazeName(var10, var7);
               int var12 = GL43C.glGetUniformBlockIndex(var6, var11);
               int var13 = GL43C.glGetUniformLocation(var6, var11);
               var8.append(' ')
                  .append(var10)
                  .append("->")
                  .append(var11)
                  .append(
                     var12 != -1
                        ? "=block " + GL43C.glGetActiveUniformBlocki(var6, var12, 35391)
                        : (var13 >= 0 ? "=unit " + GL43C.glGetUniformi(var6, var13) : "=MISSING")
                  );
            }

            SGVulkanite.LOGGER.info("meshdump {} names:{}", var1.name(), var8);
            mUjnzjFYdB(var6);
         } catch (ReflectiveOperationException | RuntimeException var14) {
            SGVulkanite.LOGGER.info("meshdump: no program in {}", var1.name(), var14);
            fyqsKkCEFO.add(-1);
         }
      }
   }

   private static void mUjnzjFYdB(int var0) {
      if (fSMgwlThYn && fyqsKkCEFO.size() <= 40) {
         if (fyqsKkCEFO.add(var0)) {
            StringBuilder var1 = new StringBuilder();
            int var2 = 0;

            for (int var3 = GL43C.glGetProgrami(var0, 35382); var2 < var3; var2++) {
               var1.append(' ')
                  .append(GL43C.glGetActiveUniformBlockName(var0, var2))
                  .append('=')
                  .append(GL43C.glGetActiveUniformBlocki(var0, var2, 35391))
                  .append(mDzevOmakl(var0, var2));
            }

            MemoryStack var10 = MemoryStack.stackPush();

            try {
               IntBuffer var11 = var10.mallocInt(1);
               IntBuffer var4 = var10.mallocInt(1);
               int var5 = 0;

               for (int var6 = GL43C.glGetProgrami(var0, 35718); var5 < var6; var5++) {
                  String var7 = GL43C.glGetActiveUniform(var0, var5, var11, var4);
                  if (sampler(var4.get(0))) {
                     var1.append(' ')
                        .append(var7)
                        .append("=unit ")
                        .append(GL43C.glGetUniformi(var0, GL43C.glGetUniformLocation(var0, var7)))
                        .append(var4.get(0) == 35678 ? " 2d" : " buffer");
                  }
               }
            } catch (Throwable var9) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var10 != null) {
               var10.close();
            }

            SGVulkanite.LOGGER.info("meshdump program {}:{}", var0, var1);
         }
      }
   }

   private static int mUTSYpEUzA(int var0, String var1, String var2) {
      int var3 = GL43C.glCreateShader(var0);
      GL43C.glShaderSource(var3, var1);
      GL43C.glCompileShader(var3);
      if (GL43C.glGetShaderi(var3, 35713) == 0) {
         String var4 = GL43C.glGetShaderInfoLog(var3);
         GL43C.glDeleteShader(var3);
         throw new IllegalStateException("Compiling " + var2 + ": " + var4);
      } else {
         return var3;
      }
   }

   private static int mLJzslotxG(boolean var0, boolean var1) {
      String var2 = var0 ? "#define EXACT_DEPTH\n" : "";
      Function var3 = CVoUnjoBDF::mpCQWSzSah;
      boolean var4 = fCimeUPOsE == CKvGvzbgYD.Api.NV_GL;
      int var5 = var4 ? 38234 : 38234;
      int var6 = var4 ? 38233 : 38233;
      ArrayList var7 = new ArrayList(3);
      int var8 = 0;

      try {
         if (!var1) {
            var7.add(
               mUTSYpEUzA(var5, CKvGvzbgYD.mobVxJjUYv(fCimeUPOsE, CKvGvzbgYD.Stage.TASK, "/assets/sgvulkanite/mesh/lod_id.task", "", var3), "lod_id.task")
            );
         }

         var7.add(
            mUTSYpEUzA(
               var6,
               CKvGvzbgYD.mobVxJjUYv(fCimeUPOsE, CKvGvzbgYD.Stage.MESH, "/assets/sgvulkanite/mesh/lod_id.mesh", var1 ? "" : "#define MESH_TASK\n", var3),
               "lod_id.mesh"
            )
         );
         var7.add(
            mUTSYpEUzA(
               35632,
               CKvGvzbgYD.mobVxJjUYv(fCimeUPOsE, CKvGvzbgYD.Stage.FRAGMENT, "/assets/sgvulkanite/shaders/core/lod_id.fsh", var2, var3),
               "lod_id.fsh for mesh shaders"
            )
         );
         var8 = GL43C.glCreateProgram();

         for (int var10 : var7) {
            GL43C.glAttachShader(var8, var10);
         }

         GL43C.glLinkProgram(var8);
         if (GL43C.glGetProgrami(var8, 35714) == 0) {
            String var18 = GL43C.glGetProgramInfoLog(var8);
            GL43C.glDeleteProgram(var8);
            boolean var17 = false;
            throw new IllegalStateException("Linking lod_id mesh program: " + var18);
         }
      } finally {
         for (int var13 : var7) {
            GL43C.glDeleteShader(var13);
         }
      }

      SGVulkanite.LOGGER.info("SGVK D0219 {} {} {}", new Object[]{var1 ? "list" : "task + mesh", var0 ? ", exact depth" : "", ext() ? ", ext" : ", nv"});
      return var8;
   }

   private static String blazeName(String var0, @Nullable Map<String, Integer> var1) {
      Integer var2 = var1 == null ? null : (Integer)var1.get(var0);
      return var2 == null ? var0 : String.format(Locale.ROOT, "_uniform_%02d_%02d", 0, var2);
   }

   private static void bindLike(int var0, int var1, @Nullable Map<String, Integer> var2) {
      GL43C.glUseProgram(var0);
      StringBuilder var3 = fbuXzWmcij && !CJGeaUVVPo.on ? null : new StringBuilder();
      int var4 = GL43C.glGetProgrami(var0, 35382);

      for (int var5 = 0; var5 < var4; var5++) {
         String var6 = GL43C.glGetActiveUniformBlockName(var0, var5);
         int var7 = GL43C.glGetUniformBlockIndex(var1, blazeName(var6, var2));
         if (var7 == -1) {
            var7 = GL43C.glGetUniformBlockIndex(var1, var6);
         }

         if (var7 == -1) {
            var7 = moIKWIuaxd(var0, var5, var1);
         }

         if (var7 != -1) {
            int var8 = GL43C.glGetActiveUniformBlocki(var1, var7, 35391);
            GL43C.glUniformBlockBinding(var0, var5, var8);
            if (var3 != null) {
               var3.append(' ').append(var6).append("=block ").append(var8);
            }
         } else if (var3 != null) {
            var3.append(' ').append(var6).append("=block missing");
         }
      }

      int var17 = GL43C.glGetProgrami(var0, 35718);
      int var18 = GL43C.glGetInteger(35661) - 1;
      MemoryStack var19 = MemoryStack.stackPush();

      try {
         IntBuffer var22 = var19.mallocInt(1);
         IntBuffer var9 = var19.mallocInt(1);

         for (int var10 = 0; var10 < var17; var10++) {
            String var11 = GL43C.glGetActiveUniform(var0, var10, var22, var9);
            if (sampler(var9.get(0))) {
               int var12 = GL43C.glGetUniformLocation(var0, var11);
               if (var12 >= 0) {
                  int var13 = GL43C.glGetUniformLocation(var1, blazeName(var11, var2));
                  if (var13 < 0) {
                     var13 = GL43C.glGetUniformLocation(var1, var11);
                  }

                  int var14 = var13 >= 0 ? GL43C.glGetUniformi(var1, var13) : var18--;
                  GL43C.glUniform1i(var12, var14);
                  if (var3 != null) {
                     var3.append(' ').append(var11).append('=').append(var14).append(var13 >= 0 ? "" : " (own)");
                  }
               }
            }
         }
      } catch (Throwable var16) {
         if (var19 != null) {
            try {
               var19.close();
            } catch (Throwable var15) {
               var16.addSuppressed(var15);
            }
         }

         throw var16;
      }

      if (var19 != null) {
         var19.close();
      }

      if (var3 != null) {
         var3.append(", blaze3d blocks:");
         int var20 = 0;

         for (int var23 = GL43C.glGetProgrami(var1, 35382); var20 < var23; var20++) {
            var3.append(' ')
               .append(GL43C.glGetActiveUniformBlockName(var1, var20))
               .append('=')
               .append(GL43C.glGetActiveUniformBlocki(var1, var20, 35391))
               .append(mDzevOmakl(var1, var20));
         }
      }

      if (var3 != null) {
         fbuXzWmcij = true;
         GL43C.glValidateProgram(var0);
         String var21 = "Mesh shader bindings of program "
            + var0
            + ":"
            + var3
            + ", blaze3d program "
            + var1
            + ", validate "
            + (GL43C.glGetProgrami(var0, 35715) == 1 ? "ok" : "failed")
            + ": "
            + GL43C.glGetProgramInfoLog(var0).trim();
         SGVulkanite.LOGGER.info(var21);
         CJGeaUVVPo.miBJVTjZnw(var21);
      }
   }

   private static String mrajevRROY(String var0) {
      int var1 = var0.lastIndexOf(46);
      return var1 < 0 ? var0 : var0.substring(var1 + 1);
   }

   private static List<String> mDzevOmakl(int var0, int var1) {
      int var2 = GL43C.glGetActiveUniformBlocki(var0, var1, 35394);
      ArrayList var3 = new ArrayList();
      if (var2 <= 0) {
         return var3;
      }

      int[] var4 = new int[var2];
      GL43C.glGetActiveUniformBlockiv(var0, var1, 35395, var4);

      for (int var8 : var4) {
         var3.add(mrajevRROY(GL43C.glGetActiveUniformName(var0, var8)));
      }

      return var3;
   }

   private static int moIKWIuaxd(int var0, int var1, int var2) {
      List var3 = mDzevOmakl(var0, var1);
      int var4 = 0;

      for (int var5 = GL43C.glGetProgrami(var2, 35382); var4 < var5; var4++) {
         for (String var7 : mDzevOmakl(var2, var4)) {
            if (var3.contains(var7)) {
               return var4;
            }
         }
      }

      return -1;
   }

   private static boolean sampler(int var0) {
      return var0 == 35678 || var0 == 36312 || var0 == 36304 || var0 == 36290 || var0 == 36306 || var0 == 36298;
   }

   public static void close() {
      WATER.close();
      MODELS.close();

      for (int var0 = 0; var0 < fmcCHRbPUO.length; var0++) {
         if (fmcCHRbPUO[var0] != 0) {
            GL43C.glDeleteProgram(fmcCHRbPUO[var0]);
            fmcCHRbPUO[var0] = 0;
         }

         fqckBsVZCt[var0] = 0;
      }
   }

   public static final class NbaEGYQCXL {
      final String fXBjiiMzvr;
      final String name;
      final String fEuXWeaEpg;
      final String fYRLCVFhgi;
      final String foQfuIndnR;
      final String fKoOHuPbGC;
      final int[] fYiKnAVtcq = new int[2];
      final int[] fRBkMirZhf = new int[2];
      final int[] fdzAIfhReX = new int[2];
      boolean failed;
      public long drawn;

      NbaEGYQCXL(String var1, String var2, String var3, String var4, String var5, String var6) {
         this.fXBjiiMzvr = var1;
         this.name = var2;
         this.fEuXWeaEpg = var3;
         this.fYRLCVFhgi = var4;
         this.foQfuIndnR = var5;
         this.fKoOHuPbGC = var6;
      }

      public boolean on(boolean var1) {
         return var1 && !this.failed && CZnSWhZpSJ.on();
      }

      public int use(boolean var1, @Nullable Map<String, Integer> var2) {
         if (this.fYiKnAVtcq[0] == 0 && !this.failed) {
            try {
               for (int var3 = 0; var3 < 2; var3++) {
                  this.fYiKnAVtcq[var3] = this.mSNstGpCDX(var3 == 1);
                  this.fRBkMirZhf[var3] = GL43C.glGetUniformLocation(this.fYiKnAVtcq[var3], this.fKoOHuPbGC);
               }
            } catch (RuntimeException var5) {
               this.close();
               this.failed = true;
               SGVulkanite.LOGGER.warn("SGVK D0215 {}", this.fXBjiiMzvr, var5);
            }
         }

         int var6 = var1 ? 1 : 0;
         int var4 = this.fYiKnAVtcq[var6];
         CJGeaUVVPo.mlUDlSKzud(this.fXBjiiMzvr + (var1 ? " exact" : ""));
         if (var4 == 0) {
            return 0;
         }

         if (this.fdzAIfhReX[var6] != CZnSWhZpSJ.fkykslfxpd) {
            CZnSWhZpSJ.bindLike(var4, CZnSWhZpSJ.fkykslfxpd, var2);
            this.fdzAIfhReX[var6] = CZnSWhZpSJ.fkykslfxpd;
         } else {
            GL43C.glUseProgram(var4);
         }

         return var4;
      }

      public int mVmWDytcsd(boolean var1) {
         return this.fRBkMirZhf[var1 ? 1 : 0];
      }

      private int mSNstGpCDX(boolean var1) {
         Function var2 = CVoUnjoBDF::mpCQWSzSah;
         boolean var3 = CZnSWhZpSJ.fCimeUPOsE == CKvGvzbgYD.Api.NV_GL;
         int var4 = var3 ? 38234 : 38234;
         int var5 = var3 ? 38233 : 38233;
         String var6 = this.foQfuIndnR + (var1 ? "#define EXACT_DEPTH\n" : "");
         ArrayList var7 = new ArrayList(3);
         int var8 = 0;

         try {
            var7.add(
               CZnSWhZpSJ.mUTSYpEUzA(
                  var4,
                  CKvGvzbgYD.mobVxJjUYv(CZnSWhZpSJ.fCimeUPOsE, CKvGvzbgYD.Stage.TASK, "/assets/sgvulkanite/mesh/" + this.name + ".task", "", var2),
                  this.name + ".task"
               )
            );
            var7.add(
               CZnSWhZpSJ.mUTSYpEUzA(
                  var5,
                  CKvGvzbgYD.mobVxJjUYv(CZnSWhZpSJ.fCimeUPOsE, CKvGvzbgYD.Stage.MESH, "/assets/sgvulkanite/mesh/" + this.name + ".mesh", this.fEuXWeaEpg, var2),
                  this.name + ".mesh"
               )
            );
            var7.add(
               CZnSWhZpSJ.mUTSYpEUzA(
                  35632,
                  CKvGvzbgYD.mobVxJjUYv(CZnSWhZpSJ.fCimeUPOsE, CKvGvzbgYD.Stage.FRAGMENT, "/assets/sgvulkanite/shaders/core/" + this.fYRLCVFhgi, var6, var2),
                  this.fYRLCVFhgi + " for mesh shaders"
               )
            );
            var8 = GL43C.glCreateProgram();

            for (int var10 : var7) {
               GL43C.glAttachShader(var8, var10);
            }

            GL43C.glLinkProgram(var8);
            if (GL43C.glGetProgrami(var8, 35714) == 0) {
               String var18 = GL43C.glGetProgramInfoLog(var8);
               GL43C.glDeleteProgram(var8);
               boolean var17 = false;
               throw new IllegalStateException("Linking " + this.name + " mesh program: " + var18);
            }
         } finally {
            for (int var13 : var7) {
               GL43C.glDeleteShader(var13);
            }
         }

         SGVulkanite.LOGGER.info("SGVK D0216 {} {} {}", new Object[]{this.fXBjiiMzvr, var1 ? "exact depth, " : "", CZnSWhZpSJ.ext() ? "ext" : "nv"});
         return var8;
      }

      void close() {
         for (int var1 = 0; var1 < 2; var1++) {
            if (this.fYiKnAVtcq[var1] != 0) {
               GL43C.glDeleteProgram(this.fYiKnAVtcq[var1]);
               this.fYiKnAVtcq[var1] = 0;
            }

            this.fdzAIfhReX[var1] = 0;
         }
      }
   }
}
