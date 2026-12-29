package mobius.sgvulkanite.p22eee3a4;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.mixin.SpriteContentsAccessor;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

final class CehVyoxnKr {
   static final int flChNWgyCb = 2097152;
   static final int fOgoyqelXU = 4194304;
   static final int fZKqYUHHRR = 8388608;
   static final int fJkAKxcAKG = 16777216;
   private static final float[][] frTgjzokYE = new float[][]{
      {0.0F, -1.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {0.0F, 0.0F, -1.0F}, {0.0F, 0.0F, 1.0F}, {-1.0F, 0.0F, 0.0F}, {1.0F, 0.0F, 0.0F}
   };
   static final int fdNJobSDkI = 31;
   private int[][] color = new int[6][256];
   private int[][] source = new int[6][256];
   private int[][] fbXnWusFtB = new int[6][256];
   private final List<TextureAtlasSprite> fnltwocecS = new ArrayList<>();
   private byte[][] fsnludJXAl = new byte[6][256];
   private float[][] depth = new float[6][256];
   private int[][] fszhCXWMLF = new int[6][256];
   private byte[][] fEzIkdpYsf = new byte[6][256];
   private float[][] fQTvONWbwf = new float[6][256];
   private static final float fFsaAvWmJu = Float.parseFloat(System.getProperty("sgvulkanite.layergap", "1.5")) / 16.0F;
   private final int[] tiles = new int[6];
   private final float[] fUhDAiYhCy = new float[4];
   private final float[] fHdtkZvpXU = new float[4];
   private final float[] fEBMaqOxwq = new float[4];
   private final float[] fSYoKLJtBl = new float[4];
   private final float[] fOVOeTKthP = new float[4];
   private boolean fWPaoYuDPv;
   private boolean fJEAftMMgt;
   private boolean leaves;
   private boolean fwMXiigsjV;
   private boolean ffeotBgjhz;
   private @Nullable CnIZwnurjb loose;
   private int fciZjbrFFa;
   private int fzQpLLiGoe = 1;
   private static final boolean ffcMCxgaEm = !Boolean.getBoolean("sgvulkanite.nearestplane");

   boolean mPbmheuQaa() {
      return this.ffeotBgjhz;
   }

   void mZDGughngy() {
      this.leaves = true;
   }

   void reset() {
      this.leaves = false;
      this.fwMXiigsjV = false;
      this.fzQpLLiGoe = 1;
      this.fWPaoYuDPv = false;
      this.fJEAftMMgt = false;
      this.ffeotBgjhz = false;
      this.fnltwocecS.clear();

      for (int var1 = 0; var1 < 6; var1++) {
         Arrays.fill(this.source[var1], 0);
         Arrays.fill(this.color[var1], 0);
         Arrays.fill(this.fsnludJXAl[var1], (byte)0);
         Arrays.fill(this.depth[var1], Float.POSITIVE_INFINITY);
      }

      Arrays.fill(this.tiles, 0);
   }

   int tile(int var1) {
      return this.tiles[var1];
   }

   int[] colors(int var1) {
      return this.color[var1];
   }

   static int mhFBaILWlA(int[] var0, int[] var1) {
      for (int var2 = 0; var2 < 8; var2++) {
         boolean var3 = true;

         for (int var4 = 0; var4 < 256 && var3; var4++) {
            int var5 = var4 & 15;
            int var6 = var4 >> 4;
            if ((var2 & 4) != 0) {
               var5 = 15 - var5;
            }

            for (int var7 = 0; var7 < (var2 & 3); var7++) {
               int var8 = var5;
               var5 = 15 - var6;
               var6 = var8;
            }

            var3 = var0[var4] == var1[var6 << 4 | var5];
         }

         if (var3) {
            return var2;
         }
      }

      return -1;
   }

   boolean mSITgGorOk() {
      return this.fWPaoYuDPv && !this.fJEAftMMgt;
   }

   void mPInVUenKt(BakedQuad var1) {
      Vector3f var2 = CkLPtUbmMz.position(var1, 0);
      Vector3f var3 = CkLPtUbmMz.position(var1, 1);
      Vector3f var4 = CkLPtUbmMz.position(var1, 2);
      float var5 = var3.x() - var2.x();
      float var6 = var3.y() - var2.y();
      float var7 = var3.z() - var2.z();
      float var8 = var4.x() - var2.x();
      float var9 = var4.y() - var2.y();
      float var10 = var4.z() - var2.z();
      float var11 = var6 * var10 - var7 * var9;
      float var12 = var7 * var8 - var5 * var10;
      float var13 = var5 * var9 - var6 * var8;
      float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      if (!(var14 < 1.0E-6F)) {
         var11 /= var14;
         var12 /= var14;
         var13 /= var14;
         float var15 = Math.abs(var11 * (0.5F - var2.x()) + var13 * (0.5F - var2.z()));
         if (Math.abs(var12) < 0.1F && Math.abs(Math.abs(var11) - Math.abs(var13)) < 0.05F && var15 < 0.03F) {
            this.fWPaoYuDPv = true;
         } else {
            this.fJEAftMMgt = true;
         }

         boolean var16 = Math.abs(Math.abs(var11) + Math.abs(var12) + Math.abs(var13) - 1.0F) < 0.001F;

         for (int var17 = 0; var17 < 4 && var16; var17++) {
            Vector3f var18 = CkLPtUbmMz.position(var1, var17);
            var16 = migdFTTOHu(var18.x()) && migdFTTOHu(var18.y()) && migdFTTOHu(var18.z());
         }

         if (!var16) {
            this.ffeotBgjhz = true;
         }

         TextureAtlasSprite var26 = var1.m_173410_();
         boolean var27 = var1.m_111304_();

         for (int var19 = 0; var19 < 4; var19++) {
            this.fSYoKLJtBl[var19] = CkLPtUbmMz.u(var1, var19);
            this.fOVOeTKthP[var19] = CkLPtUbmMz.v(var1, var19);
         }

         for (int var28 = 0; var28 < 6; var28++) {
            float[] var20 = frTgjzokYE[var28];
            if (!(var11 * var20[0] + var12 * var20[1] + var13 * var20[2] <= 0.05F)) {
               for (int var21 = 0; var21 < 4; var21++) {
                  Vector3f var22 = CkLPtUbmMz.position(var1, var21);
                  this.mfJJzmqWgl(var28, var22.x(), var22.y(), var22.z(), var21);
               }

               this.mxOutqsYJR(var28, 0, 1, 2, var26, var27);
               this.mxOutqsYJR(var28, 0, 2, 3, var26, var27);
            }
         }
      }
   }

   void mbdTIyUsrW(float[] var1, float[] var2, CnIZwnurjb var3, int var4) {
      float var5 = var1[3] - var1[0];
      float var6 = var1[4] - var1[1];
      float var7 = var1[5] - var1[2];
      float var8 = var1[6] - var1[0];
      float var9 = var1[7] - var1[1];
      float var10 = var1[8] - var1[2];
      float var11 = var6 * var10 - var7 * var9;
      float var12 = var7 * var8 - var5 * var10;
      float var13 = var5 * var9 - var6 * var8;
      float var14 = (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      if (!(var14 < 1.0E-9F)) {
         var11 /= var14;
         var12 /= var14;
         var13 /= var14;
         this.fJEAftMMgt = true;
         this.ffeotBgjhz = true;

         for (int var15 = 0; var15 < 4; var15++) {
            this.fSYoKLJtBl[var15] = var2[var15 * 2];
            this.fOVOeTKthP[var15] = var2[var15 * 2 + 1];
         }

         this.loose = var3;
         this.fciZjbrFFa = var4;

         for (int var21 = 0; var21 < 6; var21++) {
            float[] var16 = frTgjzokYE[var21];
            if (!(Math.abs(var11 * var16[0] + var12 * var16[1] + var13 * var16[2]) <= 0.05F)
               && !(var11 * var16[0] + var12 * var16[1] + var13 * var16[2] < 0.0F)) {
               for (int var17 = 0; var17 < 4; var17++) {
                  this.mfJJzmqWgl(
                     var21,
                     J17.clamp(var1[var17 * 3], 0.0F, 1.0F),
                     J17.clamp(var1[var17 * 3 + 1], 0.0F, 1.0F),
                     J17.clamp(var1[var17 * 3 + 2], 0.0F, 1.0F),
                     var17
                  );
               }

               this.mxOutqsYJR(var21, 0, 1, 2, null, false);
               this.mxOutqsYJR(var21, 0, 2, 3, null, false);
            }
         }

         this.loose = null;
      }
   }

   private static boolean migdFTTOHu(float var0) {
      return var0 > -1.0E-4F && var0 < 1.0001F && Math.abs(var0 * 16.0F - Math.round(var0 * 16.0F)) < 0.001F;
   }

   private void mfJJzmqWgl(int var1, float var2, float var3, float var4, int var5) {
      switch (var1) {
         case 0:
            this.fUhDAiYhCy[var5] = var2;
            this.fHdtkZvpXU[var5] = var4;
            this.fEBMaqOxwq[var5] = var3;
            break;
         case 1:
            this.fUhDAiYhCy[var5] = var2;
            this.fHdtkZvpXU[var5] = var4;
            this.fEBMaqOxwq[var5] = 1.0F - var3;
            break;
         case 2:
            this.fUhDAiYhCy[var5] = var2;
            this.fHdtkZvpXU[var5] = var3;
            this.fEBMaqOxwq[var5] = var4;
            break;
         case 3:
            this.fUhDAiYhCy[var5] = var2;
            this.fHdtkZvpXU[var5] = var3;
            this.fEBMaqOxwq[var5] = 1.0F - var4;
            break;
         case 4:
            this.fUhDAiYhCy[var5] = var4;
            this.fHdtkZvpXU[var5] = var3;
            this.fEBMaqOxwq[var5] = var2;
            break;
         default:
            this.fUhDAiYhCy[var5] = var4;
            this.fHdtkZvpXU[var5] = var3;
            this.fEBMaqOxwq[var5] = 1.0F - var2;
      }
   }

   private void mxOutqsYJR(int var1, int var2, int var3, int var4, TextureAtlasSprite var5, boolean var6) {
      float var7 = this.fUhDAiYhCy[var2];
      float var8 = this.fHdtkZvpXU[var2];
      float var9 = this.fUhDAiYhCy[var3];
      float var10 = this.fHdtkZvpXU[var3];
      float var11 = this.fUhDAiYhCy[var4];
      float var12 = this.fHdtkZvpXU[var4];
      float var13 = (var9 - var7) * (var12 - var8) - (var10 - var8) * (var11 - var7);
      if (!(Math.abs(var13) < 1.0E-7F)) {
         int var14 = Math.max(0, (int)Math.floor(Math.min(var7, Math.min(var9, var11)) * 16.0F - 0.5F));
         int var15 = Math.min(15, (int)Math.ceil(Math.max(var7, Math.max(var9, var11)) * 16.0F - 0.5F));
         int var16 = Math.max(0, (int)Math.floor(Math.min(var8, Math.min(var10, var12)) * 16.0F - 0.5F));
         int var17 = Math.min(15, (int)Math.ceil(Math.max(var8, Math.max(var10, var12)) * 16.0F - 0.5F));
         float var18 = 1.0F / var13;
         float var19 = -1.0E-4F;
         int[] var20 = this.color[var1];
         byte[] var21 = this.fsnludJXAl[var1];
         float[] var22 = this.depth[var1];

         for (int var23 = var16; var23 <= var17; var23++) {
            float var24 = (var23 + 0.5F) / 16.0F;

            for (int var25 = var14; var25 <= var15; var25++) {
               float var26 = (var25 + 0.5F) / 16.0F;
               float var27 = ((var9 - var26) * (var12 - var24) - (var10 - var24) * (var11 - var26)) * var18;
               float var28 = ((var11 - var26) * (var8 - var24) - (var12 - var24) * (var7 - var26)) * var18;
               float var29 = 1.0F - var27 - var28;
               if (!(var27 < var19) && !(var28 < var19) && !(var29 < var19)) {
                  float var30 = var27 * this.fEBMaqOxwq[var2] + var28 * this.fEBMaqOxwq[var3] + var29 * this.fEBMaqOxwq[var4];
                  int var31 = var23 << 4 | var25;
                  float var32 = var27 * this.fSYoKLJtBl[var2] + var28 * this.fSYoKLJtBl[var3] + var29 * this.fSYoKLJtBl[var4];
                  float var33 = var27 * this.fOVOeTKthP[var2] + var28 * this.fOVOeTKthP[var3] + var29 * this.fOVOeTKthP[var4];
                  int var34 = this.loose != null ? mEVKQRxQxH(this.loose.sample(var32, var33), this.fciZjbrFFa) : sample(var5, var32, var33);
                  if (var34 >>> 24 != 0) {
                     if (var20[var31] >>> 24 != 0 && Math.abs(var30 - var22[var31]) > 1.0E-4F) {
                        this.ffeotBgjhz = true;
                     }

                     if (!(var30 > var22[var31] + 1.0E-4F)) {
                        var20[var31] = var34;
                        this.source[var1][var31] = this.loose != null ? 0 : this.mctXuCZZNe(var5, var32, var33);
                        var21[var31] = (byte)(var6 ? -1 : 0);
                        var22[var31] = var30;
                     }
                  }
               }
            }
         }
      }
   }

   void mBHdLpxkUN() {
      for (int var1 = 0; var1 < 6; var1++) {
         int[] var2 = this.color[var1];
         long var3 = 0L;
         long var5 = 0L;
         long var7 = 0L;
         int var9 = 0;
         boolean var10 = false;
         float var11 = Float.POSITIVE_INFINITY;

         for (int var12 = 0; var12 < 256; var12++) {
            int var13 = var2[var12];
            if (var13 >>> 24 >= 128) {
               var3 += var13 >> 16 & 0xFF;
               var5 += var13 >> 8 & 0xFF;
               var7 += var13 & 0xFF;
               var9++;
               var10 |= this.fsnludJXAl[var1][var12] != 0;
               var11 = Math.min(var11, this.depth[var1][var12]);
            }
         }

         if (var9 != 0) {
            int var14 = 0xFF000000 | (int)(var3 * 55L / (100 * var9)) << 16 | (int)(var5 * 55L / (100 * var9)) << 8 | (int)(var7 * 55L / (100 * var9));

            for (int var15 = 0; var15 < 256; var15++) {
               if (var2[var15] >>> 24 < 128) {
                  var2[var15] = var14;
                  this.source[var1][var15] = 0;
                  this.fsnludJXAl[var1][var15] = (byte)(var10 ? -1 : 0);
                  this.depth[var1][var15] = var11;
               } else {
                  var2[var15] |= -16777216;
               }
            }
         }
      }
   }

   void mnLIqxUdJO(TextureAtlasSprite var1, TextureAtlasSprite var2, int var3, int var4, boolean var5) {
      this.fwMXiigsjV = true;
      this.fzQpLLiGoe = 9 - J17.clamp(var3, 1, 8);
      double var6 = var4 * 2.0 * Math.PI / 32.0;
      float var8 = (float)Math.cos(var6);
      float var9 = (float)Math.sin(var6);

      for (int var10 = 0; var10 < 6; var10++) {
         boolean var11 = var10 >= 2;
         boolean var12 = var10 == 1 && var4 >= 0;
         TextureAtlasSprite var13 = !var11 && !var12 ? var1 : var2;
         float var14 = var13.m_118409_();
         float var15 = var13.m_118410_();
         float var16 = var13.m_118411_();
         float var17 = var13.m_118412_();
         float var18 = var10 == 1 ? this.fzQpLLiGoe / 9.0F : 0.0F;

         for (int var19 = 0; var19 < 256; var19++) {
            float var20 = ((var19 & 15) + 0.5F) / 16.0F;
            float var21 = ((var19 >> 4) + 0.5F) / 16.0F;
            float var22;
            float var23;
            if (var12) {
               float var24 = var20 - 0.5F;
               float var25 = var21 - 0.5F;
               var22 = 0.5F + 0.5F * (var24 * -var9 + var25 * var8);
               var23 = 0.5F + 0.5F * (var24 * var8 + var25 * var9);
            } else if (var11) {
               var22 = var20 * 0.5F;
               var23 = var21 * 0.5F;
            } else {
               var22 = var20;
               var23 = var21;
            }

            float var26 = var14 + (var15 - var14) * var22;
            float var27 = var16 + (var17 - var16) * var23;
            this.color[var10][var19] = sample(var13, var26, var27);
            this.source[var10][var19] = this.mctXuCZZNe(var13, var26, var27);
            this.fsnludJXAl[var10][var19] = (byte)(var5 ? -1 : 0);
            this.depth[var10][var19] = var18;
         }
      }
   }

   private int mctXuCZZNe(TextureAtlasSprite var1, float var2, float var3) {
      if (!CgMIUGuXHQ.mbjhtXyqql(var1)) {
         return 0;
      }

      int var4 = this.fnltwocecS.indexOf(var1);
      if (var4 < 0) {
         var4 = this.fnltwocecS.size();
         this.fnltwocecS.add(var1);
      }

      SpriteContents var5 = var1.m_245424_();
      float var6 = var1.m_118410_() - var1.m_118409_();
      float var7 = var1.m_118412_() - var1.m_118411_();
      int var8 = J17.clamp(var6 == 0.0F ? 0L : (int)Math.floor((var2 - var1.m_118409_()) / var6 * var5.m_246492_()), 0, var5.m_246492_() - 1);
      int var9 = J17.clamp(var7 == 0.0F ? 0L : (int)Math.floor((var3 - var1.m_118411_()) / var7 * var5.m_245330_()), 0, var5.m_245330_() - 1);
      return var8 <= 255 && var9 <= 255 ? var4 + 1 << 16 | var9 << 8 | var8 : 0;
   }

   private static int mEVKQRxQxH(int var0, int var1) {
      int var2 = (var0 >>> 24) * (var1 >>> 24) / 255;
      int var3 = (var0 >> 16 & 0xFF) * (var1 >> 16 & 0xFF) / 255;
      int var4 = (var0 >> 8 & 0xFF) * (var1 >> 8 & 0xFF) / 255;
      int var5 = (var0 & 0xFF) * (var1 & 0xFF) / 255;
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   private static int sample(TextureAtlasSprite var0, float var1, float var2) {
      SpriteContents var3 = var0.m_245424_();
      NativeImage var4 = ((SpriteContentsAccessor)var3).sgvulkanite$originalImage();
      int var5 = var3.m_246492_();
      int var6 = var3.m_245330_();
      float var7 = var0.m_118410_() - var0.m_118409_();
      float var8 = var0.m_118412_() - var0.m_118411_();
      int var9 = var7 == 0.0F ? 0 : (int)Math.floor((var1 - var0.m_118409_()) / var7 * var5);
      int var10 = var8 == 0.0F ? 0 : (int)Math.floor((var2 - var0.m_118411_()) / var8 * var6);
      var9 = J17.clamp(var9, 0, var5 - 1);
      var10 = J17.clamp(var10, 0, var6 - 1);
      return CODlZIDFvD.mVSUosPTAC(var4, var9, var10);
   }

   int muhINyjlOW(int var1, CDkoAWiPea var2) {
      int[] var3 = this.color[var1];
      int var4 = 16;
      int var5 = -1;
      int var6 = 16;
      int var7 = -1;
      float var8 = Float.POSITIVE_INFINITY;
      float var9 = 0.0F;
      boolean var10 = false;

      for (int var11 = 0; var11 < 256; var11++) {
         if (var3[var11] >>> 24 != 0) {
            int var12 = var11 & 15;
            int var13 = var11 >> 4;
            var4 = Math.min(var4, var12);
            var5 = Math.max(var5, var12);
            var6 = Math.min(var6, var13);
            var7 = Math.max(var7, var13);
            var8 = Math.min(var8, this.depth[var1][var11]);
            var9 = Math.max(var9, this.depth[var1][var11]);
            var10 |= this.fsnludJXAl[var1][var11] != 0;
         }
      }

      if (var5 < 0) {
         this.tiles[var1] = 0;
         return 0;
      }

      boolean var15 = false;

      for (int var16 = var6; var16 <= var7 && !var15 && !this.leaves; var16++) {
         for (int var18 = var4; var18 <= var5; var18++) {
            if (var3[var16 << 4 | var18] >>> 24 < 128) {
               var15 = true;
               break;
            }
         }
      }

      int var17 = this.fwMXiigsjV && var1 == 1
         ? 32 - this.fzQpLLiGoe
         : (this.fWPaoYuDPv && !this.fJEAftMMgt ? 8 : J17.clamp(Math.round(mirgDOsXZY(var8, var9) * 16.0F), 0, 15));
      if (!this.fwMXiigsjV && (!this.fWPaoYuDPv || this.fJEAftMMgt)) {
         for (int var19 = 0; var19 < 256; var19++) {
            if (var3[var19] >>> 24 != 0 && Math.abs(this.depth[var1][var19] * 16.0F - var17) > 0.01F) {
               this.ffeotBgjhz = true;
               break;
            }
         }
      }

      boolean var20 = false;

      for (int var14 = 0; var14 < 256 && !var20; var14++) {
         var20 = this.source[var1][var14] != 0 && var3[var14] >>> 24 != 0;
      }

      this.tiles[var1] = var20
         ? var2.marPAgKZhg(var3, this.fsnludJXAl[var1], this.leaves, this.source[var1], this.fnltwocecS)
         : var2.mQBgZHPzVr(var3, this.fsnludJXAl[var1], this.leaves);
      return var4 | var5 << 4 | var6 << 8 | var7 << 12 | var17 << 16 | (var15 ? 2097152 : 0) | 4194304 | (var10 ? 8388608 : 0) | (this.leaves ? 16777216 : 0);
   }

   private static float mirgDOsXZY(float var0, float var1) {
      return ffcMCxgaEm && var0 >= 0.03125F && var1 - var0 <= fFsaAvWmJu ? var1 : var0;
   }

   boolean mGgUSHkffz() {
      if (this.mSITgGorOk()) {
         return false;
      }

      boolean var1 = false;

      for (int var2 = 0; var2 < 6; var2++) {
         int[] var3 = this.color[var2];
         float[] var4 = this.depth[var2];
         int[] var5 = this.fszhCXWMLF[var2];
         Arrays.fill(var5, 0);
         Arrays.fill(this.fbXnWusFtB[var2], 0);
         Arrays.fill(this.fEzIkdpYsf[var2], (byte)0);
         Arrays.fill(this.fQTvONWbwf[var2], Float.POSITIVE_INFINITY);
         float var6 = Float.POSITIVE_INFINITY;

         for (int var7 = 0; var7 < 256; var7++) {
            if (var3[var7] >>> 24 != 0) {
               var6 = Math.min(var6, var4[var7]);
            }
         }

         for (int var8 = 0; var8 < 256; var8++) {
            if (var3[var8] >>> 24 != 0 && var4[var8] > var6 + fFsaAvWmJu) {
               var5[var8] = var3[var8];
               this.fbXnWusFtB[var2][var8] = this.source[var2][var8];
               this.source[var2][var8] = 0;
               this.fEzIkdpYsf[var2][var8] = this.fsnludJXAl[var2][var8];
               this.fQTvONWbwf[var2][var8] = var4[var8];
               var3[var8] = 0;
               this.fsnludJXAl[var2][var8] = 0;
               var4[var8] = Float.POSITIVE_INFINITY;
               var1 = true;
            }
         }
      }

      return var1;
   }

   void mmJWUQPtVk() {
      int[][] var1 = this.color;
      byte[][] var2 = this.fsnludJXAl;
      float[][] var3 = this.depth;
      this.color = this.fszhCXWMLF;
      this.fsnludJXAl = this.fEzIkdpYsf;
      this.depth = this.fQTvONWbwf;
      this.fszhCXWMLF = var1;
      this.fEzIkdpYsf = var2;
      this.fQTvONWbwf = var3;
      int[][] var4 = this.source;
      this.source = this.fbXnWusFtB;
      this.fbXnWusFtB = var4;
   }

   static boolean mXQULoFGZg(int var0) {
      return (var0 & 4194304) != 0 && (var0 & 65535) == 61680;
   }
}
