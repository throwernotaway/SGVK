package mobius.sgvulkanite.p75891403;

import com.mojang.blaze3d.platform.GlStateManager;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CLeHjZxxBA;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p5e399bb6.CQxgxyxvrU;
import mobius.sgvulkanite.p5e399bb6.CWhYzmMaPD;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.CAjinwvcxA;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL40C;
import org.lwjgl.system.MemoryUtil;

public final class CjIcsCzKLa implements CQxgxyxvrU {
   public static final int VERTEX_BYTES = 52;
   private static final int fVWRKokqPa = 208;
   private static final int fpdBeYwprk = 262144;
   private static final String[] fBBfyFTBvP = new String[]{
      "outPosition", "outColor", "outUV0", "outUV2", "outNormal", "outEntity", "outMidTex", "outTangent", "outMidBlock"
   };
   private static final String[] fHGTrhPhuf = new String[]{
      "Quads", "ModelData", "BiomeData", "BlockIds", "TileMasks", "VanillaChunks", "TintMask", "ModelQuads"
   };
   private static final int fJZaqhYNLe = 6;
   private static final int fUjXNakTOC = 7;
   private final CjIcsCzKLa.NhVJQHKFMc fXkFlqDfiw;
   private final CjIcsCzKLa.@Nullable NhVJQHKFMc modelProg;
   private CjIcsCzKLa.NhVJQHKFMc fxzKysYDxu;
   private final int fUSkxfSqak;
   private boolean fFUSwvCrud;
   private final int fkXStQNdVY;
   private final int[] fFQgtTWarj = new int[6];
   private final int fVomrfqCWS;
   private final int vanilla;
   private final ChIiMGZwtV.@Nullable NSlvKCtDTI count;
   private final int fvDfLxXypV;
   private final CmVZzDmnyo[] fhHhqZkDNt = new CmVZzDmnyo[3];
   private final int[] fDRMfcxzZP = new int[]{262144, 65536, 16384};
   private final List<Object[]> feDJfKNFCd = new ArrayList<>();
   private long flhXQoOJVL;
   private @Nullable Object idSource;
   private int fPhtjIjJlK;
   private int[] ids = new int[0];
   private long fOlaJFeAMn = Long.MIN_VALUE;

   private CjIcsCzKLa() {
      this.fXkFlqDfiw = mUjivxucaP("pack_terrain_main.vsh", "");
      CjIcsCzKLa.NhVJQHKFMc var1 = null;

      try {
         var1 = mUjivxucaP("pack_model_main.vsh", CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/pack_model.glsl"));
      } catch (RuntimeException var3) {
         SGVulkanite.LOGGER.warn("SGVulkanite: No block model quads with shader packs", var3);
      }

      this.modelProg = var1;
      this.fxzKysYDxu = this.fXkFlqDfiw;
      this.fUSkxfSqak = GL40C.glGenTextures();
      ChIiMGZwtV.mNHZljMNBP();
      this.fkXStQNdVY = GL40C.glGenVertexArrays();

      for (int var2 = 0; var2 < this.fFQgtTWarj.length; var2++) {
         this.fFQgtTWarj[var2] = GL40C.glGenTextures();
      }

      this.fVomrfqCWS = ChIiMGZwtV.mECyhBIBej(65536L, 35048);
      this.vanilla = ChIiMGZwtV.mECyhBIBej(CwjcJoXDeI.PYRAMID_BYTES, 35048);
      this.count = ChIiMGZwtV.available()
         ? ChIiMGZwtV.mJbzhNrtgU(CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/compute/pack_count.comp"), "pack_count.comp")
         : null;
      ChIiMGZwtV.mNHZljMNBP();
      this.fvDfLxXypV = ChIiMGZwtV.mECyhBIBej(16L, 35050);

      for (int var4 = 0; var4 < this.fhHhqZkDNt.length; var4++) {
         this.fhHhqZkDNt[var4] = mCQYHMxloc(this.fDRMfcxzZP[var4]);
      }
   }

   private static CjIcsCzKLa.NhVJQHKFMc mUjivxucaP(String var0, String var1) {
      int var2 = GL40C.glCreateShader(35633);
      GL40C.glShaderSource(
         var2,
         "#version 330 core\n"
            + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/pack_terrain.vsh")
            + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/pack_quad.glsl")
            + var1
            + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/" + var0)
      );
      GL40C.glCompileShader(var2);
      if (GL40C.glGetShaderi(var2, 35713) == 0) {
         String var6 = GL40C.glGetShaderInfoLog(var2);
         GL40C.glDeleteShader(var2);
         throw new IllegalStateException("Compiling " + var0 + ": " + var6);
      }

      int var3 = GL40C.glCreateProgram();
      GL40C.glAttachShader(var3, var2);
      GL40C.glTransformFeedbackVaryings(var3, fBBfyFTBvP, 35980);
      GL40C.glLinkProgram(var3);
      GL40C.glDeleteShader(var2);
      if (GL40C.glGetProgrami(var3, 35714) == 0) {
         String var8 = GL40C.glGetProgramInfoLog(var3);
         GL40C.glDeleteProgram(var3);
         throw new IllegalStateException("Linking " + var0 + ": " + var8);
      }

      GlStateManager._glUseProgram(var3);

      for (int var4 = 0; var4 < fHGTrhPhuf.length; var4++) {
         int var5 = GL40C.glGetUniformLocation(var3, fHGTrhPhuf[var4]);
         if (var5 >= 0) {
            GL40C.glUniform1i(var5, var4);
         }
      }

      CjIcsCzKLa.NhVJQHKFMc var7 = new CjIcsCzKLa.NhVJQHKFMc(
         var3,
         GL40C.glGetUniformLocation(var3, "CameraBlock"),
         GL40C.glGetUniformLocation(var3, "CameraFract"),
         GL40C.glGetUniformLocation(var3, "MaskOrigin"),
         GL40C.glGetUniformLocation(var3, "Curve"),
         GL40C.glGetUniformLocation(var3, "VoxyLayout"),
         GL40C.glGetUniformLocation(var3, "ModelFar")
      );
      ChIiMGZwtV.mNHZljMNBP();
      return var7;
   }

   public static @Nullable CjIcsCzKLa tryCreate() {
      try {
         return new CjIcsCzKLa();
      } catch (RuntimeException var1) {
         SGVulkanite.LOGGER.warn("SGVulkanite: No LODs with shader packs, their vertices cannot be built", var1);
         ChIiMGZwtV.mpesJXHklI();
         return null;
      }
   }

   private static CmVZzDmnyo mCQYHMxloc(int var0) {
      return CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite pack terrain", 32, var0 * 208L);
   }

   @Override
   public CmVZzDmnyo vertices(int var1) {
      return this.fhHhqZkDNt[var1];
   }

   @Override
   public int capacity(int var1) {
      return this.fDRMfcxzZP[var1];
   }

   @Override
   public void reserve(int var1, int var2) {
      if (var2 > this.fDRMfcxzZP[var1]) {
         int var3 = this.fDRMfcxzZP[var1];

         while (var3 < var2) {
            var3 += var3 >> 1;
         }

         this.feDJfKNFCd.add(new Object[]{this.fhHhqZkDNt[var1], this.flhXQoOJVL + 4L});
         this.fDRMfcxzZP[var1] = var3;
         this.fhHhqZkDNt[var1] = mCQYHMxloc(var3);
      }
   }

   @Override
   public void voxyLayout(boolean var1) {
      this.fFUSwvCrud = var1;
   }

   @Override
   public void beginFrame() {
      this.flhXQoOJVL++;
      this.feDJfKNFCd.removeIf(var1 -> {
         if ((Long)var1[1] > this.flhXQoOJVL) {
            return false;
         }

         ((CmVZzDmnyo)var1[0]).close();
         return true;
      });
   }

   @Override
   public void syncIds(CtsZTmlPsa var1) {
      Object var2 = ShaderPacks.blockIdSource();
      int var3 = var1.count();
      boolean var4 = !Objects.equals(var2, this.idSource);
      if (var4 || var3 != this.fPhtjIjJlK) {
         int var5 = var4 ? 0 : this.fPhtjIjJlK;
         if (this.ids.length < var3) {
            this.ids = Arrays.copyOf(this.ids, Math.max(var3, this.ids.length * 2));
         }

         ShaderPacks.blockIds(var1, var5, var3, this.ids);
         GL40C.glBindBuffer(36663, this.fVomrfqCWS);
         GL40C.glBufferSubData(36663, var5 * 4L, Arrays.copyOfRange(this.ids, var5, var3));
         GL40C.glBindBuffer(36663, 0);
         this.idSource = var2;
         this.fPhtjIjJlK = var3;
      }
   }

   @Override
   public void syncMask(ByteBuffer var1, long var2) {
      if (var2 != this.fOlaJFeAMn) {
         ChIiMGZwtV.mEYORQSPjH(this.vanilla, 0L, var1.duplicate().clear());
         this.fOlaJFeAMn = var2;
      }
   }

   private void mpUaLHTrcO(CQxgxyxvrU.NRZdFcwvOj var1, int var2) {
      CjIcsCzKLa.NhVJQHKFMc var3 = this.fxzKysYDxu;
      GlStateManager._glUseProgram(var3.id());
      int var4 = (int)Math.floor(var1.camX());
      int var5 = (int)Math.floor(var1.camY());
      int var6 = (int)Math.floor(var1.camZ());
      GL40C.glUniform4i(var3.cameraBlock(), var4, var5, var6, 0);
      GL40C.glUniform4f(var3.cameraFract(), (float)(var1.camX() - var4), (float)(var1.camY() - var5), (float)(var1.camZ() - var6), 0.0F);
      GL40C.glUniform4i(var3.maskOrigin(), var1.maskX(), var1.maskZ(), 128, var1.maskValid() ? 1 : 0);
      GL40C.glUniform4f(var3.curve(), CWhYzmMaPD.mkqzKxPRXD(), CWhYzmMaPD.mvASojOwyS(), CWhYzmMaPD.myAaOYJzBJ(var1.camY()), 0.0F);
      GL40C.glUniform1i(var3.voxyLayout(), this.fFUSwvCrud ? 1 : 0);
      float[] var7 = var1.modelFar();
      GL40C.glUniform4f(var3.modelFar(), var7[0], var7[1], var7[2], var7[3]);
      this.mpMhggNATM(1, mKxYLhLcNx(var1.modelData()), 36208);
      this.mpMhggNATM(2, mKxYLhLcNx(var1.biomeData()), 36208);
      this.mpMhggNATM(3, this.fVomrfqCWS, 33334);
      this.mpMhggNATM(4, mKxYLhLcNx(var1.tileMasks()), 36208);
      this.mpMhggNATM(5, this.vanilla, 33330);
      GlStateManager._activeTexture(33990);
      GlStateManager._bindTexture(((CLeHjZxxBA)var1.tintMask()).texture().glId());
      GlStateManager._activeTexture(33984);
      GL40C.glBindVertexArray(this.fkXStQNdVY);
      GL40C.glBindBufferBase(35982, 0, mKxYLhLcNx(this.fhHhqZkDNt[var2]));
      GL40C.glEnable(35977);
      GL40C.glBeginTransformFeedback(0);
   }

   private void mcGTMUmuOZ() {
      GL40C.glEndTransformFeedback();
      GL40C.glDisable(35977);
      GL40C.glBindBufferBase(35982, 0, 0);
      GL40C.glBindVertexArray(0);
      ChIiMGZwtV.mpesJXHklI();
   }

   private void mpMhggNATM(int var1, int var2, int var3) {
      GlStateManager._activeTexture(33984 + var1);
      GL40C.glBindTexture(35882, this.fFQgtTWarj[var1]);
      GL40C.glTexBuffer(35882, var3, var2);
      GlStateManager._activeTexture(33984);
   }

   @Override
   public void expandRuns(CQxgxyxvrU.NRZdFcwvOj var1, int var2, List<CmVZzDmnyo> var3, int[] var4, int var5) {
      if (var5 != 0) {
         this.mpUaLHTrcO(var1, var2);
         this.mcXSfaJjzu(var3, var4, var5);
      }
   }

   private void mcXSfaJjzu(List<CmVZzDmnyo> var1, int[] var2, int var3) {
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
            this.mpMhggNATM(0, mKxYLhLcNx((CmVZzDmnyo)var1.get(var7)), 36208);
            GL40C.glMultiDrawArrays(0, var4, var5);
            var6 = var8;
         }
      } finally {
         MemoryUtil.memFree(var4);
         MemoryUtil.memFree(var5);
         this.mcGTMUmuOZ();
      }
   }

   @Override
   public boolean modelsOn() {
      return this.modelProg != null;
   }

   @Override
   public void expandModels(CQxgxyxvrU.NRZdFcwvOj var1, List<CmVZzDmnyo> var2, int[] var3, int var4, CmVZzDmnyo var5) {
      if (var4 != 0 && this.modelProg != null) {
         this.fxzKysYDxu = this.modelProg;

         try {
            this.mpUaLHTrcO(var1, 2);
            GlStateManager._activeTexture(33991);
            GL40C.glBindTexture(35882, this.fUSkxfSqak);
            GL40C.glTexBuffer(35882, 36208, mKxYLhLcNx(var5));
            GlStateManager._activeTexture(33984);
            this.mcXSfaJjzu(var2, var3, var4);
         } finally {
            this.fxzKysYDxu = this.fXkFlqDfiw;
         }
      }
   }

   @Override
   public void expandVisible(CQxgxyxvrU.NRZdFcwvOj var1, CmVZzDmnyo var2, CmVZzDmnyo var3) {
      ChIiMGZwtV.NSlvKCtDTI var4 = this.count;
      if (var4 != null) {
         var4.use();
         ChIiMGZwtV.mAMgmrromm(0, mKxYLhLcNx(var3), 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(1, this.fvDfLxXypV, 0L, -1L);
         var4.push(this.fDRMfcxzZP[0], 0, 0, 0);
         ChIiMGZwtV.mbpeMCKFJb(1, 1);
         ChIiMGZwtV.mmiwzvMBzf();
         this.mpUaLHTrcO(var1, 0);
         this.mpMhggNATM(0, mKxYLhLcNx(var2), 36208);
         GlStateManager._glBindBuffer(36671, this.fvDfLxXypV);
         GL40C.glDrawArraysIndirect(0, 0L);
         GlStateManager._glBindBuffer(36671, 0);
         this.mcGTMUmuOZ();
      }
   }

   private static int mKxYLhLcNx(CmVZzDmnyo var0) {
      Integer var1 = ChIiMGZwtV.handle(var0);
      if (var1 == null) {
         throw new IllegalStateException("not an opengl buffer");
      } else {
         return var1;
      }
   }

   @Override
   public void close() {
      GL40C.glDeleteProgram(this.fXkFlqDfiw.id());
      if (this.modelProg != null) {
         GL40C.glDeleteProgram(this.modelProg.id());
      }

      GL40C.glDeleteTextures(this.fUSkxfSqak);
      if (this.count != null) {
         this.count.delete();
      }

      GL40C.glDeleteVertexArrays(this.fkXStQNdVY);

      for (int var4 : this.fFQgtTWarj) {
         GL40C.glDeleteTextures(var4);
      }

      GL40C.glDeleteBuffers(new int[]{this.fVomrfqCWS, this.vanilla, this.fvDfLxXypV});

      for (CmVZzDmnyo var10 : this.fhHhqZkDNt) {
         var10.close();
      }

      for (Object[] var8 : this.feDJfKNFCd) {
         ((CmVZzDmnyo)var8[0]).close();
      }

      this.feDJfKNFCd.clear();
      ChIiMGZwtV.mpesJXHklI();
   }

   private record NhVJQHKFMc(int id, int cameraBlock, int cameraFract, int maskOrigin, int curve, int voxyLayout, int modelFar) {
   }
}
