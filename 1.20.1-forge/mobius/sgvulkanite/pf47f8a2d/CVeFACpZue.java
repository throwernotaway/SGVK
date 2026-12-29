package mobius.sgvulkanite.pf47f8a2d;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.nio.ByteOrder;
import java.util.Arrays;

public final class CVeFACpZue {
   private static final int fAJSwQlmEz = -47205080;
   private static final VarHandle fxgBjaPKgA = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);
   private static final short[] fOEuMFbTOW = new short[]{
      4, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 2, 1, 1, 1, 1, 1, -1, -1, -1, -1
   };
   private static final short[] fNZrEchQWi = new short[]{
      1,
      4,
      3,
      2,
      2,
      2,
      2,
      2,
      2,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      -1,
      -1,
      -1,
      -1,
      -1,
      -1,
      -1
   };
   private static final short[] fwpBcvcVXM = new short[]{1, 1, 1, 1, 1, 1, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, -1, -1, -1, -1, -1};
   private static final int[] feOHsuxQCo = new int[]{
      0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 18, 20, 22, 24, 28, 32, 40, 48, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536
   };
   private static final int[] fVPVIroOPT = new int[]{
      0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 4, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16
   };
   private static final int[] frCSDWFbfu = new int[53];
   private static final int[] fIggHFKeBY = new int[53];

   private CVeFACpZue() {
   }

   public static byte[] decompress(byte[] var0) {
      return decompress(var0, 0, var0.length);
   }

   public static byte[] decompress(byte[] var0, int var1, int var2) {
      CVeFACpZue.NDMQEscAGO var3 = new CVeFACpZue.NDMQEscAGO(Math.max(1024, var2 * 4));
      int var4 = var1;
      int var5 = var1 + var2;

      while (var4 < var5) {
         int var6 = muekKLzacR(var0, var4);
         if ((var6 & -16) == 407710288) {
            var4 += 8 + muekKLzacR(var0, var4 + 4);
         } else {
            if (var6 != -47205080) {
               throw new IllegalArgumentException("not zstd");
            }

            var4 = mAiMihMpFo(var0, var4 + 4, var3);
         }
      }

      return var3.mPFjdYXHVG();
   }

   private static int mAiMihMpFo(byte[] var0, int var1, CVeFACpZue.NDMQEscAGO var2) {
      int var3 = var0[var1++] & 255;
      int var4 = var3 >>> 6;
      boolean var5 = (var3 & 32) != 0;
      boolean var6 = (var3 & 4) != 0;
      int var7 = var3 & 3;
      if ((var3 & 8) != 0) {
         throw new IllegalArgumentException("zstd reserved bit");
      }

      if (!var5) {
         var1++;
      }

      int var8 = var7 == 3 ? 4 : var7;
      long var9 = 0L;

      for (int var11 = 0; var11 < var8; var11++) {
         var9 |= (long)(var0[var1 + var11] & 0xFF) << 8 * var11;
      }

      if (var9 != 0L) {
         throw new IllegalArgumentException("zstd dictionaries arent supported");
      }

      var1 += var8;
      int var22 = var4 == 0 ? (var5 ? 1 : 0) : 1 << var4;
      long var12 = 0L;

      for (int var14 = 0; var14 < var22; var14++) {
         var12 |= (long)(var0[var1 + var14] & 0xFF) << 8 * var14;
      }

      if (var22 == 2) {
         var12 += 256L;
      }

      var1 += var22;
      if (var22 > 0) {
         var2.mXBIGtYhYA((int)Math.min(var12, 2147483631L));
      }

      CVeFACpZue.NvZHIbvPJp var23 = new CVeFACpZue.NvZHIbvPJp(var2.fcadJqBPwa);

      int var15;
      do {
         var15 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8 | (var0[var1 + 2] & 255) << 16;
         var1 += 3;
         int var16 = var15 >>> 1 & 3;
         int var17 = var15 >>> 3;
         switch (var16) {
            case 0:
               var2.mHbDrVHHrS(var0, var1, var17);
               var1 += var17;
               break;
            case 1:
               var2.mpTWaUCsTv(var0[var1], var17);
               var1++;
               break;
            case 2:
               mYwJQqUkul(var0, var1, var17, var23, var2);
               var1 += var17;
               break;
            default:
               throw new IllegalArgumentException("zstd reserved block");
         }
      } while ((var15 & 1) == 0);

      return var6 ? var1 + 4 : var1;
   }

   private static void mYwJQqUkul(byte[] var0, int var1, int var2, CVeFACpZue.NvZHIbvPJp var3, CVeFACpZue.NDMQEscAGO var4) {
      int var5 = var1;
      int var6 = var1 + var2;
      int var7 = var0[var5] & 255;
      int var8 = var7 & 3;
      int var9 = var7 >>> 2 & 3;
      byte[] var10;
      int var11;
      int var12;
      if (var8 < 2) {
         switch (var9) {
            case 1:
               var12 = var7 >>> 4 | (var0[var5 + 1] & 255) << 4;
               var5 += 2;
               break;
            case 3:
               var12 = var7 >>> 4 | (var0[var5 + 1] & 255) << 4 | (var0[var5 + 2] & 255) << 12;
               var5 += 3;
               break;
            default:
               var12 = var7 >>> 3;
               var5++;
         }

         if (var8 == 0) {
            var10 = var0;
            var11 = var5;
            var5 += var12;
         } else {
            var10 = var3.fshKZhCTEH.length >= var12 ? var3.fshKZhCTEH : (var3.fshKZhCTEH = new byte[var12]);
            Arrays.fill(var10, 0, var12, var0[var5]);
            var11 = 0;
            var5++;
         }
      } else {
         int var13 = var9 == 0 ? 1 : 4;
         int var14;
         switch (var9) {
            case 2:
               int var45 = muekKLzacR(var0, var5);
               var12 = var45 >>> 4 & 16383;
               var14 = var45 >>> 18 & 16383;
               var5 += 4;
               break;
            case 3:
               long var44 = muekKLzacR(var0, var5) & 4294967295L | (long)(var0[var5 + 4] & 0xFF) << 32;
               var12 = (int)(var44 >>> 4 & 262143L);
               var14 = (int)(var44 >>> 22 & 262143L);
               var5 += 5;
               break;
            default:
               int var15 = var7 | (var0[var5 + 1] & 255) << 8 | (var0[var5 + 2] & 255) << 16;
               var12 = var15 >>> 4 & 1023;
               var14 = var15 >>> 14 & 1023;
               var5 += 3;
         }

         int var46 = var5;
         if (var8 == 2) {
            var5 = mERMRTMuHQ(var0, var5, var3);
         } else if (var3.fpBSAwuMvF == null) {
            throw new IllegalArgumentException("zstd treeless literals w/o a table");
         }

         var10 = var3.fshKZhCTEH.length >= var12 ? var3.fshKZhCTEH : (var3.fshKZhCTEH = new byte[var12]);
         var11 = 0;
         int var16 = var46 + var14;
         if (var13 == 1) {
            mFdFJZapzU(var0, var5, var16, var3, var10, 0, var12);
         } else {
            int var17 = var0[var5] & 255 | (var0[var5 + 1] & 255) << 8;
            int var18 = var0[var5 + 2] & 255 | (var0[var5 + 3] & 255) << 8;
            int var19 = var0[var5 + 4] & 255 | (var0[var5 + 5] & 255) << 8;
            int var20 = var5 + 6;
            int var21 = (var12 + 3) / 4;
            mFdFJZapzU(var0, var20, var20 + var17, var3, var10, 0, var21);
            var20 += var17;
            mFdFJZapzU(var0, var20, var20 + var18, var3, var10, var21, var21);
            var20 += var18;
            mFdFJZapzU(var0, var20, var20 + var19, var3, var10, var21 * 2, var21);
            var20 += var19;
            mFdFJZapzU(var0, var20, var16, var3, var10, var21 * 3, var12 - var21 * 3);
         }

         var5 = var16;
      }

      int var42 = var0[var5] & 255;
      if (var42 == 0) {
         var4.mHbDrVHHrS(var10, var11, var12);
      } else {
         int var43;
         if (var42 < 128) {
            var43 = var42;
            var5++;
         } else if (var42 < 255) {
            var43 = (var42 - 128 << 8) + (var0[var5 + 1] & 255);
            var5 += 2;
         } else {
            var43 = (var0[var5 + 1] & 255) + ((var0[var5 + 2] & 255) << 8) + 32512;
            var5 += 3;
         }

         int var47 = var0[var5++] & 255;
         int[] var48 = new int[]{var5};
         var3.fpecFJjrgs = table(var47 >>> 6, var0, var48, var6, var3.fpecFJjrgs, fOEuMFbTOW, 6, 35, 9);
         var3.fvamrYGisw = table(var47 >>> 4 & 3, var0, var48, var6, var3.fvamrYGisw, fwpBcvcVXM, 5, 31, 8);
         var3.fqPEGmcAYK = table(var47 >>> 2 & 3, var0, var48, var6, var3.fqPEGmcAYK, fNZrEchQWi, 6, 52, 9);
         CVeFACpZue.NulWciqguM var49 = new CVeFACpZue.NulWciqguM(var0, var48[0], var6);
         CVeFACpZue.NVWIVBzYiY var50 = var3.fpecFJjrgs;
         CVeFACpZue.NVWIVBzYiY var51 = var3.fvamrYGisw;
         CVeFACpZue.NVWIVBzYiY var55 = var3.fqPEGmcAYK;
         int var56 = (int)var49.read(var50.log);
         int var22 = (int)var49.read(var51.log);
         int var23 = (int)var49.read(var55.log);
         int[] var24 = var3.fIobPPoxuc;
         int var25 = var11;
         int var26 = var11 + var12;

         for (int var27 = 0; var27 < var43; var27++) {
            int var28 = var51.fvDIxZbizW[var22];
            int var29 = var55.fvDIxZbizW[var23];
            int var30 = var50.fvDIxZbizW[var56];
            long var31 = (1L << var28) + var49.read(var28);
            int var33 = frCSDWFbfu[var29] + (int)var49.read(fIggHFKeBY[var29]);
            int var34 = feOHsuxQCo[var30] + (int)var49.read(fVPVIroOPT[var30]);
            if (var27 + 1 < var43) {
               var56 = var50.fgcfOtthPe[var56] + (int)var49.read(var50.fNouYyVtRM[var56]);
               var23 = var55.fgcfOtthPe[var23] + (int)var49.read(var55.fNouYyVtRM[var23]);
               var22 = var51.fgcfOtthPe[var22] + (int)var49.read(var51.fNouYyVtRM[var22]);
            }

            int var35;
            if (var31 > 3L) {
               var35 = (int)(var31 - 3L);
               var24[2] = var24[1];
               var24[1] = var24[0];
               var24[0] = var35;
            } else {
               int var36 = (int)var31 - 1 + (var34 == 0 ? 1 : 0);
               if (var36 == 0) {
                  var35 = var24[0];
               } else {
                  var35 = var36 == 3 ? var24[0] - 1 : var24[var36];
                  if (var36 > 1) {
                     var24[2] = var24[1];
                  }

                  var24[1] = var24[0];
                  var24[0] = var35;
               }
            }

            if (var25 + var34 > var26) {
               throw new IllegalArgumentException("zstd literals overrun");
            }

            var4.mHbDrVHHrS(var10, var25, var34);
            var25 += var34;
            if (var35 <= 0 || var35 > var4.fcadJqBPwa - var3.fUoCHYLjBV) {
               throw new IllegalArgumentException("zstd offset out of the window");
            }

            var4.mjnlKXGBwh(var35, var33);
         }

         var4.mHbDrVHHrS(var10, var25, var26 - var25);
      }
   }

   private static int mERMRTMuHQ(byte[] var0, int var1, CVeFACpZue.NvZHIbvPJp var2) {
      int var3 = var0[var1++] & 255;
      int[] var4 = new int[256];
      int var5;
      if (var3 < 128) {
         var5 = mUwCfyphOA(var0, var1, var1 + var3, var4);
         var1 += var3;
      } else {
         var5 = var3 - 127;

         for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var0[var1 + (var6 >> 1)] & 255;
            var4[var6] = (var6 & 1) == 0 ? var7 >>> 4 : var7 & 15;
         }

         var1 += var5 + 1 >> 1;
      }

      int var22 = 0;

      for (int var23 = 0; var23 < var5; var23++) {
         if (var4[var23] > 0) {
            var22 += 1 << var4[var23] - 1;
         }
      }

      if (var22 == 0) {
         throw new IllegalArgumentException("zstd empty huffman table");
      }

      int var24 = 32 - Integer.numberOfLeadingZeros(var22);
      int var8 = (1 << var24) - var22;
      if (Integer.bitCount(var8) != 1) {
         throw new IllegalArgumentException("zstd bad huffman weights");
      }

      var4[var5] = 31 - Integer.numberOfLeadingZeros(var8) + 1;
      int var9 = var5 + 1;
      int[] var10 = new int[var24 + 2];
      int[] var11 = new int[var24 + 2];

      for (int var12 = 0; var12 < var9; var12++) {
         var11[var4[var12]]++;
      }

      int var25 = 0;

      for (int var13 = 1; var13 <= var24; var13++) {
         var10[var13] = var25;
         var25 += var11[var13] << var13 - 1;
      }

      int var26 = 1 << var24;
      byte[] var14 = new byte[var26];
      byte[] var15 = new byte[var26];

      for (int var16 = 0; var16 < var9; var16++) {
         int var17 = var4[var16];
         if (var17 != 0) {
            int var18 = 1 << var17 >> 1;
            int var19 = var10[var17];
            Arrays.fill(var14, var19, var19 + var18, (byte)var16);
            Arrays.fill(var15, var19, var19 + var18, (byte)(var24 + 1 - var17));
            var10[var17] += var18;
         }
      }

      var2.fpBSAwuMvF = var14;
      var2.fVEsfdwFEs = var15;
      var2.fhBLOefjUd = var24;
      return var1;
   }

   private static void mFdFJZapzU(byte[] var0, int var1, int var2, CVeFACpZue.NvZHIbvPJp var3, byte[] var4, int var5, int var6) {
      CVeFACpZue.NulWciqguM var7 = new CVeFACpZue.NulWciqguM(var0, var1, var2);
      byte[] var8 = var3.fpBSAwuMvF;
      byte[] var9 = var3.fVEsfdwFEs;
      int var10 = var3.fhBLOefjUd;

      for (int var11 = 0; var11 < var6; var11++) {
         int var12 = (int)var7.peek(var10);
         var4[var5 + var11] = var8[var12];
         var7.skip(var9[var12]);
      }
   }

   private static int mUwCfyphOA(byte[] var0, int var1, int var2, int[] var3) {
      CVeFACpZue.NBjKVZmefF var4 = new CVeFACpZue.NBjKVZmefF(var0, var1, var2);
      CVeFACpZue.NVWIVBzYiY var5 = CVeFACpZue.NVWIVBzYiY.read(var4, 255, 6);
      CVeFACpZue.NulWciqguM var6 = new CVeFACpZue.NulWciqguM(var0, var1 + var4.mXgjptpfrj(), var2);
      int var7 = (int)var6.read(var5.log);
      int var8 = (int)var6.read(var5.log);
      int var9 = 0;

      while (true) {
         var3[var9++] = var5.fvDIxZbizW[var7];
         var7 = var5.fgcfOtthPe[var7] + (int)var6.read(var5.fNouYyVtRM[var7]);
         if (var6.overflow()) {
            var3[var9++] = var5.fvDIxZbizW[var8];
            break;
         }

         var3[var9++] = var5.fvDIxZbizW[var8];
         var8 = var5.fgcfOtthPe[var8] + (int)var6.read(var5.fNouYyVtRM[var8]);
         if (var6.overflow()) {
            var3[var9++] = var5.fvDIxZbizW[var7];
            break;
         }

         if (var9 > 254) {
            throw new IllegalArgumentException("zstd too many huffman weights");
         }
      }

      return var9;
   }

   private static CVeFACpZue.NVWIVBzYiY table(
      int var0, byte[] var1, int[] var2, int var3, CVeFACpZue.NVWIVBzYiY var4, short[] var5, int var6, int var7, int var8
   ) {
      return switch (var0) {
         case 0 -> CVeFACpZue.NVWIVBzYiY.mFSOJJYdxD(var5, var6);
         case 1 -> CVeFACpZue.NVWIVBzYiY.mMcobMBQhW(var1[var2[0]++] & 255);
         case 2 -> {
            CVeFACpZue.NBjKVZmefF var9 = new CVeFACpZue.NBjKVZmefF(var1, var2[0], var3);
            CVeFACpZue.NVWIVBzYiY var10 = CVeFACpZue.NVWIVBzYiY.read(var9, var7, var8);
            var2[0] += var9.mXgjptpfrj();
            yield var10;
         }
         default -> {
            if (var4 == null) {
               throw new IllegalArgumentException("zstd repeat table w/o one before");
            }

            yield var4;
         }
      };
   }

   private static int muekKLzacR(byte[] var0, int var1) {
      return var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24;
   }

   static {
      for (int var0 = 0; var0 < 32; var0++) {
         frCSDWFbfu[var0] = var0 + 3;
      }

      int[] var3 = new int[]{35, 37, 39, 41, 43, 47, 51, 59, 67, 83, 99, 131, 259, 515, 1027, 2051, 4099, 8195, 16387, 32771, 65539};
      int[] var1 = new int[]{1, 1, 1, 1, 2, 2, 3, 3, 4, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};

      for (int var2 = 0; var2 < var3.length; var2++) {
         frCSDWFbfu[32 + var2] = var3[var2];
         fIggHFKeBY[32 + var2] = var1[var2];
      }
   }

   private static final class NBjKVZmefF {
      private final byte[] fJIncxULuZ;
      private final int start;
      private final int fEolqwLdTN;
      private long pos;

      NBjKVZmefF(byte[] var1, int var2, int var3) {
         this.fJIncxULuZ = var1;
         this.start = var2;
         this.fEolqwLdTN = var3;
      }

      long mwMpvDTRhN(int var1) {
         int var2 = this.start + (int)(this.pos >>> 3);
         int var3 = (int)(this.pos & 7L);
         long var4 = 0L;

         for (int var6 = 0; var6 < 8 && var2 + var6 < this.fEolqwLdTN; var6++) {
            var4 |= (long)(this.fJIncxULuZ[var2 + var6] & 0xFF) << 8 * var6;
         }

         return var4 >>> var3 & (1L << var1) - 1L;
      }

      long read(int var1) {
         long var2 = this.mwMpvDTRhN(var1);
         this.pos += var1;
         return var2;
      }

      void mvDNgBHxaF(int var1) {
         this.pos += var1;
      }

      int mXgjptpfrj() {
         return (int)(this.pos + 7L >>> 3);
      }
   }

   private static final class NDMQEscAGO {
      byte[] data;
      int fcadJqBPwa;

      NDMQEscAGO(int var1) {
         this.data = new byte[var1];
      }

      void mXBIGtYhYA(int var1) {
         if (this.fcadJqBPwa + var1 > this.data.length) {
            this.data = Arrays.copyOf(this.data, Math.max(this.data.length * 2, this.fcadJqBPwa + var1));
         }
      }

      void mHbDrVHHrS(byte[] var1, int var2, int var3) {
         this.mXBIGtYhYA(var3);
         System.arraycopy(var1, var2, this.data, this.fcadJqBPwa, var3);
         this.fcadJqBPwa += var3;
      }

      void mpTWaUCsTv(byte var1, int var2) {
         this.mXBIGtYhYA(var2);
         Arrays.fill(this.data, this.fcadJqBPwa, this.fcadJqBPwa + var2, var1);
         this.fcadJqBPwa += var2;
      }

      void mjnlKXGBwh(int var1, int var2) {
         this.mXBIGtYhYA(var2);
         int var3 = this.fcadJqBPwa - var1;
         if (var1 >= var2) {
            System.arraycopy(this.data, var3, this.data, this.fcadJqBPwa, var2);
         } else {
            int var4 = this.fcadJqBPwa;
            int var5 = var2;
            int var6 = var1;

            while (var5 > 0) {
               int var7 = Math.min(var6, var5);
               System.arraycopy(this.data, var3, this.data, var4, var7);
               var4 += var7;
               var5 -= var7;
               var6 += var7;
            }
         }

         this.fcadJqBPwa += var2;
      }

      byte[] mPFjdYXHVG() {
         return Arrays.copyOf(this.data, this.fcadJqBPwa);
      }
   }

   private static final class NVWIVBzYiY {
      int log;
      int[] fvDIxZbizW;
      int[] fNouYyVtRM;
      int[] fgcfOtthPe;

      static CVeFACpZue.NVWIVBzYiY mMcobMBQhW(int var0) {
         CVeFACpZue.NVWIVBzYiY var1 = new CVeFACpZue.NVWIVBzYiY();
         var1.log = 0;
         var1.fvDIxZbizW = new int[]{var0};
         var1.fNouYyVtRM = new int[1];
         var1.fgcfOtthPe = new int[1];
         return var1;
      }

      static CVeFACpZue.NVWIVBzYiY read(CVeFACpZue.NBjKVZmefF var0, int var1, int var2) {
         int var3 = (int)var0.read(4) + 5;
         if (var3 > var2) {
            throw new IllegalArgumentException("zstd fse accuracy too high");
         }

         short[] var4 = new short[var1 + 1];
         int var5 = (1 << var3) + 1;
         int var6 = 1 << var3;
         int var7 = var3 + 1;
         int var8 = 0;
         boolean var9 = false;

         while (var5 > 1 && var8 <= var1) {
            if (var9) {
               int var10 = var8;

               int var11;
               do {
                  var11 = (int)var0.read(2);
                  var10 += var11;
               } while (var11 == 3);

               if (var10 > var1 + 1) {
                  throw new IllegalArgumentException("zstd fse zeros past the end");
               }

               var8 = var10;
               var9 = false;
               if (var8 > var1) {
                  break;
               }
            }

            int var14 = 2 * var6 - 1 - var5;
            int var15 = (int)var0.mwMpvDTRhN(var7 - 1);
            int var12;
            if (var15 < var14) {
               var12 = var15;
               var0.mvDNgBHxaF(var7 - 1);
            } else {
               var12 = (int)var0.mwMpvDTRhN(var7);
               if (var12 >= var6) {
                  var12 -= var14;
               }

               var0.mvDNgBHxaF(var7);
            }

            var12--;
            var5 -= Math.abs(var12);
            var4[var8++] = (short)var12;
            var9 = var12 == 0;

            while (var5 < var6) {
               var7--;
               var6 >>= 1;
            }
         }

         if (var5 != 1) {
            throw new IllegalArgumentException("zstd bad fse table");
         } else {
            return mFSOJJYdxD(var4, var3);
         }
      }

      static CVeFACpZue.NVWIVBzYiY mFSOJJYdxD(short[] var0, int var1) {
         int var2 = 1 << var1;
         CVeFACpZue.NVWIVBzYiY var3 = new CVeFACpZue.NVWIVBzYiY();
         var3.log = var1;
         var3.fvDIxZbizW = new int[var2];
         var3.fNouYyVtRM = new int[var2];
         var3.fgcfOtthPe = new int[var2];
         int var4 = var2 - 1;
         int[] var5 = new int[var0.length];

         for (int var6 = 0; var6 < var0.length; var6++) {
            if (var0[var6] == -1) {
               var3.fvDIxZbizW[var4--] = var6;
               var5[var6] = 1;
            } else {
               var5[var6] = Math.max(0, var0[var6]);
            }
         }

         int var13 = (var2 >> 1) + (var2 >> 3) + 3;
         int var7 = var2 - 1;
         int var8 = 0;

         for (int var9 = 0; var9 < var0.length; var9++) {
            for (int var10 = 0; var10 < var0[var9]; var10++) {
               var3.fvDIxZbizW[var8] = var9;

               do {
                  var8 = var8 + var13 & var7;
               } while (var8 > var4);
            }
         }

         for (int var14 = 0; var14 < var2; var14++) {
            int var15 = var3.fvDIxZbizW[var14];
            Object var11 = var5[var15]++;
            int var12 = var1 - (31 - Integer.numberOfLeadingZeros((int)var11));
            var3.fNouYyVtRM[var14] = var12;
            var3.fgcfOtthPe[var14] = (var11 << var12) - var2;
         }

         return var3;
      }
   }

   private static final class NulWciqguM {
      private final byte[] fhjwlVSMYE;
      private final int start;
      private final int fCXFIxMqdN;
      private long pos;

      NulWciqguM(byte[] var1, int var2, int var3) {
         this.fhjwlVSMYE = var1;
         this.start = var2;
         this.fCXFIxMqdN = var3;
         int var4 = var1[var3 - 1] & 255;
         if (var4 == 0) {
            throw new IllegalArgumentException("zstd stream w/o end marker");
         }

         this.pos = (var3 - var2 - 1) * 8L + (31 - Integer.numberOfLeadingZeros(var4));
      }

      long read(int var1) {
         if (var1 == 0) {
            return 0L;
         }

         long var2 = this.peek(var1);
         this.pos -= var1;
         return var2;
      }

      long peek(int var1) {
         long var2 = this.pos - var1;
         if (var2 >= 0L) {
            return this.maPywUjhIn(var2, var1);
         }

         int var4 = var1 + (int)var2;
         return var4 <= 0 ? 0L : this.maPywUjhIn(0L, var4) << (int)(-var2);
      }

      void skip(int var1) {
         this.pos -= var1;
      }

      boolean overflow() {
         return this.pos < 0L;
      }

      private long maPywUjhIn(long var1, int var3) {
         int var4 = this.start + (int)(var1 >>> 3);
         int var5 = (int)(var1 & 7L);
         long var6;
         if (var4 + 8 <= this.fCXFIxMqdN) {
            var6 = (long)CVeFACpZue.fxgBjaPKgA.get((byte[])this.fhjwlVSMYE, (int)var4);
         } else {
            var6 = 0L;

            for (int var8 = 0; var8 < this.fCXFIxMqdN - var4; var8++) {
               var6 |= (long)(this.fhjwlVSMYE[var4 + var8] & 0xFF) << 8 * var8;
            }
         }

         return var6 >>> var5 & (var3 == 64 ? -1L : (1L << var3) - 1L);
      }
   }

   private static final class NvZHIbvPJp {
      final int fUoCHYLjBV;
      final int[] fIobPPoxuc = new int[]{1, 4, 8};
      byte[] fpBSAwuMvF;
      byte[] fVEsfdwFEs;
      int fhBLOefjUd;
      CVeFACpZue.NVWIVBzYiY fpecFJjrgs;
      CVeFACpZue.NVWIVBzYiY fvamrYGisw;
      CVeFACpZue.NVWIVBzYiY fqPEGmcAYK;
      byte[] fshKZhCTEH = new byte[131072];

      NvZHIbvPJp(int var1) {
         this.fUoCHYLjBV = var1;
      }
   }
}
