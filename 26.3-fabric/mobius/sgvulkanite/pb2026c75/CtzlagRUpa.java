package mobius.sgvulkanite.pb2026c75;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.backend.opengl.GlStateManager;
import com.mojang.renderpearl.backend.opengl.GlTextureView;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p8d138c6b.CoDXcOWLVx;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL40C;
import org.lwjgl.system.MemoryUtil;

public final class CtzlagRUpa implements CoDXcOWLVx {
   public static final int VERTEX_BYTES = 52;
   private static final int fPLNWsmvQG = 208;
   private static final int faORBJIyYM = 262144;
   private static final String[] fAXPgqaciU = new String[]{
      "outPosition", "outColor", "outUV0", "outUV2", "outNormal", "outEntity", "outMidTex", "outTangent", "outMidBlock"
   };
   private static final String[] fKBYGLeLtt = new String[]{
      "Quads", "ModelData", "BiomeData", "BlockIds", "TileMasks", "VanillaChunks", "TintMask", "ModelQuads"
   };
   private static final int ffFPHluKtk = 6;
   private static final int fsTCEvtzkh = 7;
   private final CtzlagRUpa.NwhtiePCmL fSJBzTLLzz;
   private final CtzlagRUpa.@Nullable NwhtiePCmL modelProg;
   private CtzlagRUpa.NwhtiePCmL fAlKrVCMHI;
   private final int fLpnqOVwjw;
   private boolean foBMgjBfbk;
   private final int fwKJUYRQhz;
   private final int[] fbwiFMyyMh = new int[6];
   private final int fHEHgeLCOb;
   private final int vanilla;
   private final CrSrKpLGkb.@Nullable NyfyqvTKvY count;
   private final int fYgJxHaCRy;
   private final GpuBuffer[] fmmETLUVZz = new GpuBuffer[3];
   private final int[] fCUncmqoXj = new int[]{262144, 65536, 16384};
   private final List<Object[]> fdsBvqJLCF = new ArrayList<>();
   private long fnskiGEOtq;
   private @Nullable Object idSource;
   private int fjJCGLvYRt;
   private int[] fpITPztbfl = new int[0];
   private long fvXwthUQjz = Long.MIN_VALUE;

   private CtzlagRUpa() {
      this.fSJBzTLLzz = mUrHQBYlwU("pack_terrain_main.vsh", "");
      CtzlagRUpa.NwhtiePCmL var1 = null;

      try {
         var1 = mUrHQBYlwU("pack_model_main.vsh", CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_model.glsl"));
      } catch (RuntimeException var3) {
         SGVulkanite.LOGGER.warn("SGVulkanite: No block model quads with shader packs", var3);
      }

      this.modelProg = var1;
      this.fAlKrVCMHI = this.fSJBzTLLzz;
      this.fLpnqOVwjw = GL40C.glGenTextures();
      CrSrKpLGkb.forgetProgram();
      this.fwKJUYRQhz = GL40C.glGenVertexArrays();

      for (int var2 = 0; var2 < this.fbwiFMyyMh.length; var2++) {
         this.fbwiFMyyMh[var2] = GL40C.glGenTextures();
      }

      this.fHEHgeLCOb = CrSrKpLGkb.buffer(65536L, 35048);
      this.vanilla = CrSrKpLGkb.buffer(CvRHpTQXHG.PYRAMID_BYTES, 35048);
      this.count = CrSrKpLGkb.available() ? CrSrKpLGkb.program(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/compute/pack_count.comp"), "pack_count.comp") : null;
      CrSrKpLGkb.forgetProgram();
      this.fYgJxHaCRy = CrSrKpLGkb.buffer(16L, 35050);

      for (int var4 = 0; var4 < this.fmmETLUVZz.length; var4++) {
         this.fmmETLUVZz[var4] = madMVoJysM(this.fCUncmqoXj[var4]);
      }
   }

   private static CtzlagRUpa.NwhtiePCmL mUrHQBYlwU(String var0, String var1) {
      int var2 = GL40C.glCreateShader(35633);
      GL40C.glShaderSource(
         var2,
         "#version 330 core\n"
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_terrain.vsh")
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_quad.glsl")
            + var1
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/" + var0)
      );
      GL40C.glCompileShader(var2);
      if (GL40C.glGetShaderi(var2, 35713) == 0) {
         String var6 = GL40C.glGetShaderInfoLog(var2);
         GL40C.glDeleteShader(var2);
         throw new IllegalStateException("Compiling " + var0 + ": " + var6);
      }

      int var3 = GL40C.glCreateProgram();
      GL40C.glAttachShader(var3, var2);
      GL40C.glTransformFeedbackVaryings(var3, fAXPgqaciU, 35980);
      GL40C.glLinkProgram(var3);
      GL40C.glDeleteShader(var2);
      if (GL40C.glGetProgrami(var3, 35714) == 0) {
         String var8 = GL40C.glGetProgramInfoLog(var3);
         GL40C.glDeleteProgram(var3);
         throw new IllegalStateException("Linking " + var0 + ": " + var8);
      }

      GlStateManager._glUseProgram(var3);

      for (int var4 = 0; var4 < fKBYGLeLtt.length; var4++) {
         int var5 = GL40C.glGetUniformLocation(var3, fKBYGLeLtt[var4]);
         if (var5 >= 0) {
            GL40C.glUniform1i(var5, var4);
         }
      }

      CtzlagRUpa.NwhtiePCmL var7 = new CtzlagRUpa.NwhtiePCmL(
         var3,
         GL40C.glGetUniformLocation(var3, "CameraBlock"),
         GL40C.glGetUniformLocation(var3, "CameraFract"),
         GL40C.glGetUniformLocation(var3, "MaskOrigin"),
         GL40C.glGetUniformLocation(var3, "Curve"),
         GL40C.glGetUniformLocation(var3, "VoxyLayout"),
         GL40C.glGetUniformLocation(var3, "ModelFar")
      );
      CrSrKpLGkb.forgetProgram();
      return var7;
   }

   public static @Nullable CtzlagRUpa tryCreate() {
      try {
         return new CtzlagRUpa();
      } catch (RuntimeException var1) {
         SGVulkanite.LOGGER.warn("SGVulkanite: No LODs with shader packs, their vertices cannot be built", var1);
         CrSrKpLGkb.forgetState();
         return null;
      }
   }

   private static GpuBuffer madMVoJysM(int var0) {
      return RenderSystem.getDevice().createBuffer(() -> "SGVulkanite pack terrain", 32, var0 * 208L);
   }

   @Override
   public GpuBuffer vertices(int var1) {
      return this.fmmETLUVZz[var1];
   }

   @Override
   public int capacity(int var1) {
      return this.fCUncmqoXj[var1];
   }

   @Override
   public void reserve(int var1, int var2) {
      if (var2 > this.fCUncmqoXj[var1]) {
         int var3 = this.fCUncmqoXj[var1];

         while (var3 < var2) {
            var3 += var3 >> 1;
         }

         this.fdsBvqJLCF.add(new Object[]{this.fmmETLUVZz[var1], this.fnskiGEOtq + 4L});
         this.fCUncmqoXj[var1] = var3;
         this.fmmETLUVZz[var1] = madMVoJysM(var3);
      }
   }

   @Override
   public void voxyLayout(boolean var1) {
      this.foBMgjBfbk = var1;
   }

   @Override
   public void beginFrame() {
      this.fnskiGEOtq++;
      this.fdsBvqJLCF.removeIf(var1 -> {
         if ((Long)var1[1] > this.fnskiGEOtq) {
            return false;
         }

         ((GpuBuffer)var1[0]).close();
         return true;
      });
   }

   @Override
   public void syncIds(CNFwdzIlkO var1) {
      Object var2 = ShaderPacks.blockIdSource();
      int var3 = var1.count();
      boolean var4 = !Objects.equals(var2, this.idSource);
      if (var4 || var3 != this.fjJCGLvYRt) {
         int var5 = var4 ? 0 : this.fjJCGLvYRt;
         if (this.fpITPztbfl.length < var3) {
            this.fpITPztbfl = Arrays.copyOf(this.fpITPztbfl, Math.max(var3, this.fpITPztbfl.length * 2));
         }

         ShaderPacks.blockIds(var1, var5, var3, this.fpITPztbfl);
         GL40C.glBindBuffer(36663, this.fHEHgeLCOb);
         GL40C.glBufferSubData(36663, var5 * 4L, Arrays.copyOfRange(this.fpITPztbfl, var5, var3));
         GL40C.glBindBuffer(36663, 0);
         this.idSource = var2;
         this.fjJCGLvYRt = var3;
      }
   }

   @Override
   public void syncMask(ByteBuffer var1, long var2) {
      if (var2 != this.fvXwthUQjz) {
         CrSrKpLGkb.write(this.vanilla, 0L, var1.duplicate().clear());
         this.fvXwthUQjz = var2;
      }
   }

   private void miRWLhkmIB(CoDXcOWLVx.Frame var1, int var2) {
      CtzlagRUpa.NwhtiePCmL var3 = this.fAlKrVCMHI;
      GlStateManager._glUseProgram(var3.id());
      int var4 = (int)Math.floor(var1.camX());
      int var5 = (int)Math.floor(var1.camY());
      int var6 = (int)Math.floor(var1.camZ());
      GL40C.glUniform4i(var3.cameraBlock(), var4, var5, var6, 0);
      GL40C.glUniform4f(var3.cameraFract(), (float)(var1.camX() - var4), (float)(var1.camY() - var5), (float)(var1.camZ() - var6), 0.0F);
      GL40C.glUniform4i(var3.maskOrigin(), var1.maskX(), var1.maskZ(), 128, var1.maskValid() ? 1 : 0);
      GL40C.glUniform4f(var3.curve(), CyirrmtdLu.mDETAOOocU(), CyirrmtdLu.mhNfTqseDV(), CyirrmtdLu.mjHpczyPia(var1.camY()), 0.0F);
      GL40C.glUniform1i(var3.voxyLayout(), this.foBMgjBfbk ? 1 : 0);
      float[] var7 = var1.modelFar();
      GL40C.glUniform4f(var3.modelFar(), var7[0], var7[1], var7[2], var7[3]);
      this.meYDWhAHyK(1, mbUuRNhEgT(var1.modelData()), 36208);
      this.meYDWhAHyK(2, mbUuRNhEgT(var1.biomeData()), 36208);
      this.meYDWhAHyK(3, this.fHEHgeLCOb, 33334);
      this.meYDWhAHyK(4, mbUuRNhEgT(var1.tileMasks()), 36208);
      this.meYDWhAHyK(5, this.vanilla, 33330);
      GlStateManager._activeTexture(33990);
      GlStateManager._bindTexture(((GlTextureView)var1.tintMask()).texture().glId());
      GlStateManager._activeTexture(33984);
      GL40C.glBindVertexArray(this.fwKJUYRQhz);
      GL40C.glBindBufferBase(35982, 0, mbUuRNhEgT(this.fmmETLUVZz[var2]));
      GL40C.glEnable(35977);
      GL40C.glBeginTransformFeedback(0);
   }

   private void mVNOvqHELm() {
      GL40C.glEndTransformFeedback();
      GL40C.glDisable(35977);
      GL40C.glBindBufferBase(35982, 0, 0);
      GL40C.glBindVertexArray(0);
      CrSrKpLGkb.forgetState();
   }

   private void meYDWhAHyK(int var1, int var2, int var3) {
      GlStateManager._activeTexture(33984 + var1);
      GL40C.glBindTexture(35882, this.fbwiFMyyMh[var1]);
      GL40C.glTexBuffer(35882, var3, var2);
      GlStateManager._activeTexture(33984);
   }

   @Override
   public void expandRuns(CoDXcOWLVx.Frame var1, int var2, List<GpuBuffer> var3, int[] var4, int var5) {
      if (var5 != 0) {
         this.miRWLhkmIB(var1, var2);
         this.mwVxbPqbfM(var3, var4, var5);
      }
   }

   private void mwVxbPqbfM(List<GpuBuffer> var1, int[] var2, int var3) {
      IntBuffer var4 = MemoryUtil.memAllocInt(var3);
      IntBuffer var5 = MemoryUtil.memAllocInt(var3);

      try {
         int var6 = 0;

         while (var6 < var3) {
            int var7 = var2[var6 * 3];
            int var8 = var6;
            var4.clear();
            var5.clear();

            while (var8 < var3 && var2[var8 * 3] == var7) {
               var4.put(var2[var8 * 3 + 1] * 4);
               var5.put(var2[var8 * 3 + 2] * 4);
               var8++;
            }

            var4.flip();
            var5.flip();
            this.meYDWhAHyK(0, mbUuRNhEgT((GpuBuffer)var1.get(var7)), 36208);
            GL40C.glMultiDrawArrays(0, var4, var5);
            var6 = var8;
         }
      } finally {
         MemoryUtil.memFree(var4);
         MemoryUtil.memFree(var5);
         this.mVNOvqHELm();
      }
   }

   @Override
   public boolean modelsOn() {
      return this.modelProg != null;
   }

   @Override
   public void expandModels(CoDXcOWLVx.Frame var1, List<GpuBuffer> var2, int[] var3, int var4, GpuBuffer var5) {
      if (var4 != 0 && this.modelProg != null) {
         this.fAlKrVCMHI = this.modelProg;

         try {
            this.miRWLhkmIB(var1, 2);
            GlStateManager._activeTexture(33991);
            GL40C.glBindTexture(35882, this.fLpnqOVwjw);
            GL40C.glTexBuffer(35882, 36208, mbUuRNhEgT(var5));
            GlStateManager._activeTexture(33984);
            this.mwVxbPqbfM(var2, var3, var4);
         } finally {
            this.fAlKrVCMHI = this.fSJBzTLLzz;
         }
      }
   }

   @Override
   public void expandVisible(CoDXcOWLVx.Frame var1, GpuBuffer var2, GpuBuffer var3) {
      CrSrKpLGkb.NyfyqvTKvY var4 = this.count;
      if (var4 != null) {
         var4.use();
         CrSrKpLGkb.bind(0, mbUuRNhEgT(var3), 0L, -1L);
         CrSrKpLGkb.bind(1, this.fYgJxHaCRy, 0L, -1L);
         var4.push(this.fCUncmqoXj[0], 0, 0, 0);
         CrSrKpLGkb.dispatch(1, 1);
         CrSrKpLGkb.barrier();
         this.miRWLhkmIB(var1, 0);
         this.meYDWhAHyK(0, mbUuRNhEgT(var2), 36208);
         GlStateManager._glBindBuffer(36671, this.fYgJxHaCRy);
         GL40C.glDrawArraysIndirect(0, 0L);
         GlStateManager._glBindBuffer(36671, 0);
         this.mVNOvqHELm();
      }
   }

   private static int mbUuRNhEgT(GpuBuffer var0) {
      Integer var1 = CrSrKpLGkb.handle(var0);
      if (var1 == null) {
         throw new IllegalStateException("not an opengl buffer");
      } else {
         return var1;
      }
   }

   @Override
   public void close() {
      GL40C.glDeleteProgram(this.fSJBzTLLzz.id());
      if (this.modelProg != null) {
         GL40C.glDeleteProgram(this.modelProg.id());
      }

      GL40C.glDeleteTextures(this.fLpnqOVwjw);
      if (this.count != null) {
         this.count.delete();
      }

      GL40C.glDeleteVertexArrays(this.fwKJUYRQhz);

      for (int var4 : this.fbwiFMyyMh) {
         GL40C.glDeleteTextures(var4);
      }

      GL40C.glDeleteBuffers(new int[]{this.fHEHgeLCOb, this.vanilla, this.fYgJxHaCRy});

      for (GpuBuffer var10 : this.fmmETLUVZz) {
         var10.close();
      }

      for (Object[] var8 : this.fdsBvqJLCF) {
         ((GpuBuffer)var8[0]).close();
      }

      this.fdsBvqJLCF.clear();
      CrSrKpLGkb.forgetState();
   }

   private record NwhtiePCmL(int id, int cameraBlock, int cameraFract, int maskOrigin, int curve, int voxyLayout, int modelFar) {
   }
}
