package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import mobius.sgvulkanite.pc9507663.CAbkHtDDTE;
import org.lwjgl.system.MemoryUtil;

final class FaceAtlas implements AutoCloseable {
   static final int SIZE = 2048;
   static final int LEVELS = 5;
   private static final int ALIGN = 16;
   private static final int TILES_PER_BATCH = 256;
   private static final int TILE_STAGING_BYTES;
   final GpuTexture color;
   final GpuTexture mask;
   final GpuTextureView colorView;
   final GpuTextureView maskView;
   private final GpuBuffer staging;
   private final ByteBuffer scratch;
   private final List<int[]> copies;
   private static final int BLOCK_BYTES;
   private final GpuBuffer blockStaging;
   private final ByteBuffer blockScratch;
   static long lastAnimatedNanos;
   private static final long NEW_TILE_NANOS;
   private long stageUntil;
   private int animatedRows;
   private final int[][][][] animatedChains;

   FaceAtlas() {
      this.scratch = MemoryUtil.memAlloc(256 * TILE_STAGING_BYTES);
      this.copies = new ArrayList<>();
      this.blockScratch = MemoryUtil.memCalloc(BLOCK_BYTES);
      this.animatedChains = new int[512][][][];
      GpuDevice var1 = RenderSystem.getDevice();
      byte var2 = 5;
      this.color = var1.createTexture("SGVulkanite face atlas", var2, GpuFormat.RGBA8_UNORM, 2048, 2048, 1, 5);
      this.mask = var1.createTexture("SGVulkanite tint mask", var2, GpuFormat.R8_UNORM, 2048, 2048, 1, 5);
      this.colorView = var1.createTextureView(this.color);
      this.maskView = var1.createTextureView(this.mask);
      this.staging = var1.createBuffer(() -> "SGVulkanite atlas staging", 24, 256L * TILE_STAGING_BYTES);
      this.blockStaging = var1.createBuffer(() -> "SGVulkanite animated atlas staging", 24, BLOCK_BYTES);
   }

   private static int align(int var0) {
      return var0 + 16 - 1 & -16;
   }

   int upload(CAbkHtDDTE var1, int var2) {
      long var3 = System.nanoTime();
      List var5 = var1.mpInLArvii();
      if (var5 != null) {
         this.uploadAnimated(var5);
      }

      lastAnimatedNanos = System.nanoTime() - var3;
      int var6 = 0;
      this.stageUntil = NEW_TILE_NANOS <= 0L ? Long.MAX_VALUE : var3 + NEW_TILE_NANOS;

      while (var6 < var2 && System.nanoTime() < this.stageUntil) {
         int var7 = this.stageBatch(var1, Math.min(256, var2 - var6));
         if (var7 == 0) {
            break;
         }

         var6 += var7;
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         var8.writeToBuffer(this.staging.slice(0L, this.scratch.remaining()), this.scratch);

         for (int[] var10 : this.copies) {
            GpuTexture var11 = var10[2] == 1 ? this.mask : this.color;
            int var12 = var10[2] == 1 ? var10[1] * var10[1] : var10[1] * var10[1] * 4;
            var8.copyBufferToTexture(this.staging.slice(var10[0], var12), 0, 0, var10[1], var10[1], var11, var10[3], var10[4], var10[1], var10[1], var10[5], 0);
         }
      }

      return var6;
   }

   private int stageBatch(CAbkHtDDTE var1, int var2) {
      this.scratch.clear();
      this.copies.clear();

      int var3;
      CAbkHtDDTE.NObgveQsED var4;
      for (var3 = 0; var3 < var2 && (var3 & 15) != 0 | System.nanoTime() < this.stageUntil && (var4 = var1.mKVPHtGoDb()) != null; var3++) {
         this.stageTile(var4);
      }

      this.scratch.flip();
      return var3;
   }

   private void stageTile(CAbkHtDDTE.NObgveQsED var1) {
      int var2 = var1.slot() % 128 * 16;
      int var3 = var1.slot() / 128 * 16;
      int[][][] var4 = mipChain(var1, null);

      for (int var5 = 0; var5 < 5; var5++) {
         int var6 = 16 >> var5;
         int[] var7 = var4[0][var5];
         int[] var8 = var4[1][var5];
         int var9 = this.scratch.position();

         for (int var10 = 0; var10 < var6 * var6; var10++) {
            int var11 = var7[var10];
            this.scratch.put((byte)(var11 >> 16)).put((byte)(var11 >> 8)).put((byte)var11).put((byte)(var11 >>> 24));
         }

         this.scratch.position(var9 + align(var6 * var6 * 4));
         int var12 = this.scratch.position();

         for (int var13 = 0; var13 < var6 * var6; var13++) {
            this.scratch.put((byte)var8[var13]);
         }

         this.scratch.position(var12 + align(var6 * var6));
         this.copies.add(new int[]{var9, var6, 0, var2 >> var5, var3 >> var5, var5});
         this.copies.add(new int[]{var12, var6, 1, var2 >> var5, var3 >> var5, var5});
      }
   }

   private static int[][][] mipChain(CAbkHtDDTE.NObgveQsED var0, int[][][] var1) {
      int[][][] var2 = var1 != null ? var1 : new int[2][5][];
      int[] var3 = var2[0][0] != null ? var2[0][0] : new int[256];
      System.arraycopy(var0.argb(), 0, var3, 0, 256);
      int[] var4 = var2[1][0] != null ? var2[1][0] : new int[256];

      for (int var5 = 0; var5 < 256; var5++) {
         var4[var5] = var0.mask()[var5] & 255;
      }

      int var22 = 16;
      float var6 = var0.leaves() ? alphaTestCoverage(var3, var22, 1.0F) : 0.0F;

      for (int var7 = 0; var7 < 5; var7++) {
         var2[0][var7] = var3;
         var2[1][var7] = var4;
         if (var7 + 1 < 5) {
            int var8 = var22 >> 1;
            int[] var9 = var2[0][var7 + 1] != null ? var2[0][var7 + 1] : new int[var8 * var8];
            int[] var10 = var2[1][var7 + 1] != null ? var2[1][var7 + 1] : new int[var8 * var8];

            for (int var11 = 0; var11 < var8; var11++) {
               for (int var12 = 0; var12 < var8; var12++) {
                  int var13 = 0;
                  int var14 = 0;
                  int var15 = 0;
                  int var16 = 0;
                  int var17 = 0;

                  for (int var18 = 0; var18 < 4; var18++) {
                     int var19 = (var11 * 2 + (var18 >> 1)) * var22 + var12 * 2 + (var18 & 1);
                     int var20 = var3[var19];
                     int var21 = var20 >>> 24;
                     var13 += var21;
                     var14 += (var20 >> 16 & 0xFF) * var21;
                     var15 += (var20 >> 8 & 0xFF) * var21;
                     var16 += (var20 & 0xFF) * var21;
                     var17 += var4[var19] * var21;
                  }

                  int var23 = var11 * var8 + var12;
                  var9[var23] = var0.leaves()
                     ? darkenedBlend(var3, var22, var12, var11)
                     : (var13 == 0 ? 0 : var13 >> 2 << 24 | var14 / var13 << 16 | var15 / var13 << 8 | var16 / var13);
                  var10[var23] = var13 == 0 ? 0 : var17 / var13;
               }
            }

            if (var0.leaves()) {
               scaleAlphaToCoverage(var9, var8, var6);
            }

            var3 = var9;
            var4 = var10;
            var22 = var8;
         }
      }

      return var2;
   }

   private void uploadAnimated(List<CAbkHtDDTE.NObgveQsED> var1) {
      int var2 = this.animatedRows;

      for (CAbkHtDDTE.NObgveQsED var4 : var1) {
         int var5 = var4.slot() - 15872;
         this.animatedChains[var5] = mipChain(var4, this.animatedChains[var5]);
         var2 = Math.max(var2, var5 / 128 + 1);
      }

      if (var2 != 0) {
         if (var2 != this.animatedRows) {
            this.animatedRows = var2;
            MemoryUtil.memSet(MemoryUtil.memAddress0(this.blockScratch), 0, BLOCK_BYTES);

            for (int var11 = 0; var11 < this.animatedChains.length; var11++) {
               if (this.animatedChains[var11] != null) {
                  this.placeAnimated(var11, var2);
               }
            }
         } else {
            for (CAbkHtDDTE.NObgveQsED var14 : var1) {
               this.placeAnimated(var14.slot() - 15872, var2);
            }
         }

         short var13 = 1984;
         CommandEncoder var15 = RenderSystem.getDevice().createCommandEncoder();
         int var16 = 0;

         for (int var6 = 0; var6 < 5; var6++) {
            int var7 = 2048 >> var6;
            int var8 = var2 * (16 >> var6);
            var16 += align(var7 * var8 * 4) + align(var7 * var8);
         }

         var15.writeToBuffer(this.blockStaging.slice(0L, var16), MemoryUtil.memSlice(this.blockScratch, 0, var16));
         int var17 = 0;

         for (int var18 = 0; var18 < 5; var18++) {
            int var19 = 2048 >> var18;
            int var9 = var2 * (16 >> var18);
            int var10 = var17 + align(var19 * var9 * 4);
            var15.copyBufferToTexture(
               this.blockStaging.slice(var17, (long)var19 * var9 * 4L), 0, 0, var19, var9, this.color, 0, var13 >> var18, var19, var9, var18, 0
            );
            var15.copyBufferToTexture(
               this.blockStaging.slice(var10, (long)var19 * var9), 0, 0, var19, var9, this.mask, 0, var13 >> var18, var19, var9, var18, 0
            );
            var17 = var10 + align(var19 * var9);
         }
      }
   }

   private void placeAnimated(int var1, int var2) {
      int[][][] var3 = this.animatedChains[var1];
      long var4 = MemoryUtil.memAddress0(this.blockScratch);
      int var6 = 0;

      for (int var7 = 0; var7 < 5; var7++) {
         int var8 = 16 >> var7;
         int var9 = 2048 >> var7;
         int var10 = var2 * var8;
         int var11 = var6 + align(var9 * var10 * 4);
         int var12 = var1 % 128 * var8;
         int var13 = var1 / 128 * var8;
         int[] var14 = var3[0][var7];
         int[] var15 = var3[1][var7];

         for (int var16 = 0; var16 < var8; var16++) {
            long var17 = var4 + var6 + ((long)(var13 + var16) * var9 + var12) * 4L;
            long var19 = var4 + var11 + (long)(var13 + var16) * var9 + var12;

            for (int var21 = 0; var21 < var8; var21++) {
               int var22 = var14[var16 * var8 + var21];
               MemoryUtil.memPutInt(var17 + var21 * 4L, Integer.reverseBytes(var22 << 8 | var22 >>> 24));
               MemoryUtil.memPutByte(var19 + var21, (byte)var15[var16 * var8 + var21]);
            }
         }

         var6 = var11 + align(var9 * var10);
      }
   }

   private static int darkenedBlend(int[] var0, int var1, int var2, int var3) {
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;
      float var7 = 0.0F;

      for (int var8 = 0; var8 < 4; var8++) {
         int var9 = var0[(var3 * 2 + (var8 >> 1)) * var1 + var2 * 2 + (var8 & 1)];
         if (var9 >>> 24 != 0) {
            var4 += toLinear(var9 >>> 24);
            var5 += toLinear(var9 >> 16 & 0xFF);
            var6 += toLinear(var9 >> 8 & 0xFF);
            var7 += toLinear(var9 & 0xFF);
         }
      }

      return toSrgb(var4 / 4.0F) << 24 | toSrgb(var5 / 4.0F) << 16 | toSrgb(var6 / 4.0F) << 8 | toSrgb(var7 / 4.0F);
   }

   private static float toLinear(int var0) {
      float var1 = var0 / 255.0F;
      return var1 <= 0.04045F ? var1 / 12.92F : (float)Math.pow((var1 + 0.055F) / 1.055F, 2.4);
   }

   private static int toSrgb(float var0) {
      float var1 = var0 <= 0.0031308F ? var0 * 12.92F : 1.055F * (float)Math.pow(var0, 0.4166666666666667) - 0.055F;
      return Math.clamp(Math.round(var1 * 255.0F), 0, 255);
   }

   private static float alphaTestCoverage(int[] var0, int var1, float var2) {
      if (var1 < 2) {
         return Math.clamp((var0[0] >>> 24) / 255.0F * var2, 0.0F, 1.0F) > 0.5F ? 1.0F : 0.0F;
      }

      float var3 = 0.0F;

      for (int var4 = 0; var4 < var1 - 1; var4++) {
         for (int var5 = 0; var5 < var1 - 1; var5++) {
            float var6 = Math.clamp((var0[var4 * var1 + var5] >>> 24) / 255.0F * var2, 0.0F, 1.0F);
            float var7 = Math.clamp((var0[var4 * var1 + var5 + 1] >>> 24) / 255.0F * var2, 0.0F, 1.0F);
            float var8 = Math.clamp((var0[(var4 + 1) * var1 + var5] >>> 24) / 255.0F * var2, 0.0F, 1.0F);
            float var9 = Math.clamp((var0[(var4 + 1) * var1 + var5 + 1] >>> 24) / 255.0F * var2, 0.0F, 1.0F);
            float var10 = 0.0F;

            for (int var11 = 0; var11 < 4; var11++) {
               float var12 = (var11 + 0.5F) / 4.0F;

               for (int var13 = 0; var13 < 4; var13++) {
                  float var14 = (var13 + 0.5F) / 4.0F;
                  float var15 = var6 * (1.0F - var14) * (1.0F - var12) + var7 * var14 * (1.0F - var12) + var8 * (1.0F - var14) * var12 + var9 * var14 * var12;
                  if (var15 > 0.5F) {
                     var10++;
                  }
               }
            }

            var3 += var10 / 16.0F;
         }
      }

      return var3 / ((var1 - 1) * (var1 - 1));
   }

   private static void scaleAlphaToCoverage(int[] var0, int var1, float var2) {
      float var3 = 0.0F;
      float var4 = 4.0F;
      float var5 = 1.0F;
      float var6 = 1.0F;
      float var7 = Float.MAX_VALUE;

      for (int var8 = 0; var8 < 5; var8++) {
         float var9 = alphaTestCoverage(var0, var1, var5);
         float var10 = Math.abs(var9 - var2);
         if (var10 < var7) {
            var7 = var10;
            var6 = var5;
         }

         if (var9 < var2) {
            var3 = var5;
         } else {
            if (!(var9 > var2)) {
               break;
            }

            var4 = var5;
         }

         var5 = (var3 + var4) * 0.5F;
      }

      for (int var11 = 0; var11 < var0.length; var11++) {
         int var12 = var0[var11];
         float var13 = Math.clamp((var12 >>> 24) / 255.0F * var6 + 0.025F, 0.0F, 1.0F);
         var0[var11] = Math.round(var13 * 255.0F) << 24 | var12 & 16777215;
      }
   }

   @Override
   public void close() {
      this.colorView.close();
      this.maskView.close();
      this.color.close();
      this.mask.close();
      this.staging.close();
      this.blockStaging.close();
      MemoryUtil.memFree(this.scratch);
      MemoryUtil.memFree(this.blockScratch);
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 5; var1++) {
         int var2 = (16 >> var1) * (16 >> var1);
         var0 += align(var2 * 4) + align(var2);
      }

      TILE_STAGING_BYTES = var0;
      var0 = 0;

      for (int var4 = 0; var4 < 5; var4++) {
         int var5 = (2048 >> var4) * (64 >> var4);
         var0 += align(var5 * 4) + align(var5);
      }

      BLOCK_BYTES = var0;
      NEW_TILE_NANOS = Long.getLong("sgvulkanite.newtilemicros", 0L) * 1000L;
   }
}
