package mobius.sgvulkanite.pf0b2386f;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.nio.ByteOrder;
import java.util.Arrays;

public final class CimrTkITfL {
   private static final int fQnaBLZsIV = -47205080;
   private static final VarHandle fIKwSsIDmi = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);
   private static final short[] fddoKfukRc = new short[]{
      4, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 2, 1, 1, 1, 1, 1, -1, -1, -1, -1
   };
   private static final short[] fgowNEzqzm = new short[]{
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
   private static final short[] fshKlPfrqS = new short[]{1, 1, 1, 1, 1, 1, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, -1, -1, -1, -1, -1};
   private static final int[] fHkXxhztFQ = new int[]{
      0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 18, 20, 22, 24, 28, 32, 40, 48, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536
   };
   private static final int[] fZuTMkIfnA = new int[]{
      0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 4, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16
   };
   private static final int[] ffEMFUuYPa = new int[53];
   private static final int[] fnLqeIVdzh = new int[53];

   private CimrTkITfL() {
   }

   public static byte[] decompress(byte[] var0) {
      return decompress(var0, 0, var0.length);
   }

   public static byte[] decompress(byte[] var0, int var1, int var2) {
      CimrTkITfL.NOfjpICBuN var3 = new CimrTkITfL.NOfjpICBuN(Math.max(1024, var2 * 4));
      int var4 = var1;
      int var5 = var1 + var2;

      while (var4 < var5) {
         int var6 = mRTaHqxojc(var0, var4);
         if ((var6 & -16) == 407710288) {
            var4 += 8 + mRTaHqxojc(var0, var4 + 4);
         } else {
            if (var6 != -47205080) {
               throw new IllegalArgumentException("not zstd");
            }

            var4 = mONvBPDUuD(var0, var4 + 4, var3);
         }
      }

      return var3.mcQficUUxQ();
   }

   private static int mONvBPDUuD(byte[] var0, int var1, CimrTkITfL.NOfjpICBuN var2) {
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
         var2.mCVkKjoyNl((int)Math.min(var12, 2147483631L));
      }

      CimrTkITfL.NgWYhoWmVH var23 = new CimrTkITfL.NgWYhoWmVH(var2.fHEmnEbqDN);

      int var15;
      do {
         var15 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8 | (var0[var1 + 2] & 255) << 16;
         var1 += 3;
         int var16 = var15 >>> 1 & 3;
         int var17 = var15 >>> 3;
         switch (var16) {
            case 0:
               var2.mSIeSFLciO(var0, var1, var17);
               var1 += var17;
               break;
            case 1:
               var2.mDiQlSyNEW(var0[var1], var17);
               var1++;
               break;
            case 2:
               mYLrVCcILR(var0, var1, var17, var23, var2);
               var1 += var17;
               break;
            default:
               throw new IllegalArgumentException("zstd reserved block");
         }
      } while ((var15 & 1) == 0);

      return var6 ? var1 + 4 : var1;
   }

   private static void mYLrVCcILR(byte[] var0, int var1, int var2, CimrTkITfL.NgWYhoWmVH var3, CimrTkITfL.NOfjpICBuN var4) {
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
            var10 = var3.fCqsrTNIKG.length >= var12 ? var3.fCqsrTNIKG : (var3.fCqsrTNIKG = new byte[var12]);
            Arrays.fill(var10, 0, var12, var0[var5]);
            var11 = 0;
            var5++;
         }
      } else {
         int var13 = var9 == 0 ? 1 : 4;
         int var14;
         switch (var9) {
            case 2:
               int var45 = mRTaHqxojc(var0, var5);
               var12 = var45 >>> 4 & 16383;
               var14 = var45 >>> 18 & 16383;
               var5 += 4;
               break;
            case 3:
               long var44 = mRTaHqxojc(var0, var5) & 4294967295L | (long)(var0[var5 + 4] & 0xFF) << 32;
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
            var5 = mzIBFhxhMc(var0, var5, var3);
         } else if (var3.fDQfRxVNmK == null) {
            throw new IllegalArgumentException("zstd treeless literals w/o a table");
         }

         var10 = var3.fCqsrTNIKG.length >= var12 ? var3.fCqsrTNIKG : (var3.fCqsrTNIKG = new byte[var12]);
         var11 = 0;
         int var16 = var46 + var14;
         if (var13 == 1) {
            mSmXUiOsgN(var0, var5, var16, var3, var10, 0, var12);
         } else {
            int var17 = var0[var5] & 255 | (var0[var5 + 1] & 255) << 8;
            int var18 = var0[var5 + 2] & 255 | (var0[var5 + 3] & 255) << 8;
            int var19 = var0[var5 + 4] & 255 | (var0[var5 + 5] & 255) << 8;
            int var20 = var5 + 6;
            int var21 = (var12 + 3) / 4;
            mSmXUiOsgN(var0, var20, var20 + var17, var3, var10, 0, var21);
            var20 += var17;
            mSmXUiOsgN(var0, var20, var20 + var18, var3, var10, var21, var21);
            var20 += var18;
            mSmXUiOsgN(var0, var20, var20 + var19, var3, var10, var21 * 2, var21);
            var20 += var19;
            mSmXUiOsgN(var0, var20, var16, var3, var10, var21 * 3, var12 - var21 * 3);
         }

         var5 = var16;
      }

      int var42 = var0[var5] & 255;
      if (var42 == 0) {
         var4.mSIeSFLciO(var10, var11, var12);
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
         var3.fwziahrApe = table(var47 >>> 6, var0, var48, var6, var3.fwziahrApe, fddoKfukRc, 6, 35, 9);
         var3.fPMZFyPgVe = table(var47 >>> 4 & 3, var0, var48, var6, var3.fPMZFyPgVe, fshKlPfrqS, 5, 31, 8);
         var3.fxwyvDDnib = table(var47 >>> 2 & 3, var0, var48, var6, var3.fxwyvDDnib, fgowNEzqzm, 6, 52, 9);
         CimrTkITfL.NMSjivRKgy var49 = new CimrTkITfL.NMSjivRKgy(var0, var48[0], var6);
         CimrTkITfL.NsdeafqhRJ var50 = var3.fwziahrApe;
         CimrTkITfL.NsdeafqhRJ var51 = var3.fPMZFyPgVe;
         CimrTkITfL.NsdeafqhRJ var55 = var3.fxwyvDDnib;
         int var56 = (int)var49.read(var50.log);
         int var22 = (int)var49.read(var51.log);
         int var23 = (int)var49.read(var55.log);
         int[] var24 = var3.fUnrzswSGl;
         int var25 = var11;
         int var26 = var11 + var12;

         for (int var27 = 0; var27 < var43; var27++) {
            int var28 = var51.fvGneTMiFr[var22];
            int var29 = var55.fvGneTMiFr[var23];
            int var30 = var50.fvGneTMiFr[var56];
            long var31 = (1L << var28) + var49.read(var28);
            int var33 = ffEMFUuYPa[var29] + (int)var49.read(fnLqeIVdzh[var29]);
            int var34 = fHkXxhztFQ[var30] + (int)var49.read(fZuTMkIfnA[var30]);
            if (var27 + 1 < var43) {
               var56 = var50.fzKwTuHdCS[var56] + (int)var49.read(var50.fqRGjKNtJE[var56]);
               var23 = var55.fzKwTuHdCS[var23] + (int)var49.read(var55.fqRGjKNtJE[var23]);
               var22 = var51.fzKwTuHdCS[var22] + (int)var49.read(var51.fqRGjKNtJE[var22]);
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

            var4.mSIeSFLciO(var10, var25, var34);
            var25 += var34;
            if (var35 <= 0 || var35 > var4.fHEmnEbqDN - var3.fbGAoJdFKU) {
               throw new IllegalArgumentException("zstd offset out of the window");
            }

            var4.mPoHVNKIpe(var35, var33);
         }

         var4.mSIeSFLciO(var10, var25, var26 - var25);
      }
   }

   private static int mzIBFhxhMc(byte[] var0, int var1, CimrTkITfL.NgWYhoWmVH var2) {
      int var3 = var0[var1++] & 255;
      int[] var4 = new int[256];
      int var5;
      if (var3 < 128) {
         var5 = miESdjWEsP(var0, var1, var1 + var3, var4);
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

      var2.fDQfRxVNmK = var14;
      var2.fSMVdHPcrc = var15;
      var2.fIYtnoIxbB = var24;
      return var1;
   }

   private static void mSmXUiOsgN(byte[] var0, int var1, int var2, CimrTkITfL.NgWYhoWmVH var3, byte[] var4, int var5, int var6) {
      CimrTkITfL.NMSjivRKgy var7 = new CimrTkITfL.NMSjivRKgy(var0, var1, var2);
      byte[] var8 = var3.fDQfRxVNmK;
      byte[] var9 = var3.fSMVdHPcrc;
      int var10 = var3.fIYtnoIxbB;

      for (int var11 = 0; var11 < var6; var11++) {
         int var12 = (int)var7.peek(var10);
         var4[var5 + var11] = var8[var12];
         var7.skip(var9[var12]);
      }
   }

   private static int miESdjWEsP(byte[] var0, int var1, int var2, int[] var3) {
      CimrTkITfL.NKouBtXetM var4 = new CimrTkITfL.NKouBtXetM(var0, var1, var2);
      CimrTkITfL.NsdeafqhRJ var5 = CimrTkITfL.NsdeafqhRJ.read(var4, 255, 6);
      CimrTkITfL.NMSjivRKgy var6 = new CimrTkITfL.NMSjivRKgy(var0, var1 + var4.mJQhrLtwat(), var2);
      int var7 = (int)var6.read(var5.log);
      int var8 = (int)var6.read(var5.log);
      int var9 = 0;

      while (true) {
         var3[var9++] = var5.fvGneTMiFr[var7];
         var7 = var5.fzKwTuHdCS[var7] + (int)var6.read(var5.fqRGjKNtJE[var7]);
         if (var6.overflow()) {
            var3[var9++] = var5.fvGneTMiFr[var8];
            break;
         }

         var3[var9++] = var5.fvGneTMiFr[var8];
         var8 = var5.fzKwTuHdCS[var8] + (int)var6.read(var5.fqRGjKNtJE[var8]);
         if (var6.overflow()) {
            var3[var9++] = var5.fvGneTMiFr[var7];
            break;
         }

         if (var9 > 254) {
            throw new IllegalArgumentException("zstd too many huffman weights");
         }
      }

      return var9;
   }

   private static CimrTkITfL.NsdeafqhRJ table(
      int var0, byte[] var1, int[] var2, int var3, CimrTkITfL.NsdeafqhRJ var4, short[] var5, int var6, int var7, int var8
   ) {
      return switch (var0) {
         case 0 -> CimrTkITfL.NsdeafqhRJ.mouqHAeKDc(var5, var6);
         case 1 -> CimrTkITfL.NsdeafqhRJ.mkHCKXdgVe(var1[var2[0]++] & 255);
         case 2 -> {
            CimrTkITfL.NKouBtXetM var9 = new CimrTkITfL.NKouBtXetM(var1, var2[0], var3);
            CimrTkITfL.NsdeafqhRJ var10 = CimrTkITfL.NsdeafqhRJ.read(var9, var7, var8);
            var2[0] += var9.mJQhrLtwat();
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

   private static int mRTaHqxojc(byte[] var0, int var1) {
      return var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24;
   }

   static {
      for (int var0 = 0; var0 < 32; var0++) {
         ffEMFUuYPa[var0] = var0 + 3;
      }

      int[] var3 = new int[]{35, 37, 39, 41, 43, 47, 51, 59, 67, 83, 99, 131, 259, 515, 1027, 2051, 4099, 8195, 16387, 32771, 65539};
      int[] var1 = new int[]{1, 1, 1, 1, 2, 2, 3, 3, 4, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};

      for (int var2 = 0; var2 < var3.length; var2++) {
         ffEMFUuYPa[32 + var2] = var3[var2];
         fnLqeIVdzh[32 + var2] = var1[var2];
      }
   }

   private static final class NKouBtXetM {
      private final byte[] fLaDHIgsJs;
      private final int start;
      private final int fBfuHLlBQN;
      private long pos;

      NKouBtXetM(byte[] var1, int var2, int var3) {
         this.fLaDHIgsJs = var1;
         this.start = var2;
         this.fBfuHLlBQN = var3;
      }

      long mjivoYLYbe(int var1) {
         int var2 = this.start + (int)(this.pos >>> 3);
         int var3 = (int)(this.pos & 7L);
         long var4 = 0L;

         for (int var6 = 0; var6 < 8 && var2 + var6 < this.fBfuHLlBQN; var6++) {
            var4 |= (long)(this.fLaDHIgsJs[var2 + var6] & 0xFF) << 8 * var6;
         }

         return var4 >>> var3 & (1L << var1) - 1L;
      }

      long read(int var1) {
         long var2 = this.mjivoYLYbe(var1);
         this.pos += var1;
         return var2;
      }

      void maFXWpjvUS(int var1) {
         this.pos += var1;
      }

      int mJQhrLtwat() {
         return (int)(this.pos + 7L >>> 3);
      }
   }

   private static final class NMSjivRKgy {
      private final byte[] fbDqgoTUqQ;
      private final int start;
      private final int fndoTdeZLM;
      private long pos;

      NMSjivRKgy(byte[] var1, int var2, int var3) {
         this.fbDqgoTUqQ = var1;
         this.start = var2;
         this.fndoTdeZLM = var3;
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
            return this.mkdMRoKTgb(var2, var1);
         }

         int var4 = var1 + (int)var2;
         return var4 <= 0 ? 0L : this.mkdMRoKTgb(0L, var4) << (int)(-var2);
      }

      void skip(int var1) {
         this.pos -= var1;
      }

      boolean overflow() {
         return this.pos < 0L;
      }

      private long mkdMRoKTgb(long var1, int var3) {
         int var4 = this.start + (int)(var1 >>> 3);
         int var5 = (int)(var1 & 7L);
         long var6;
         if (var4 + 8 <= this.fndoTdeZLM) {
            var6 = (long)CimrTkITfL.fIKwSsIDmi.get((byte[])this.fbDqgoTUqQ, (int)var4);
         } else {
            var6 = 0L;

            for (int var8 = 0; var8 < this.fndoTdeZLM - var4; var8++) {
               var6 |= (long)(this.fbDqgoTUqQ[var4 + var8] & 0xFF) << 8 * var8;
            }
         }

         return var6 >>> var5 & (var3 == 64 ? -1L : (1L << var3) - 1L);
      }
   }

   private static final class NOfjpICBuN {
      byte[] data;
      int fHEmnEbqDN;

      NOfjpICBuN(int var1) {
         this.data = new byte[var1];
      }

      void mCVkKjoyNl(int var1) {
         if (this.fHEmnEbqDN + var1 > this.data.length) {
            this.data = Arrays.copyOf(this.data, Math.max(this.data.length * 2, this.fHEmnEbqDN + var1));
         }
      }

      void mSIeSFLciO(byte[] var1, int var2, int var3) {
         this.mCVkKjoyNl(var3);
         System.arraycopy(var1, var2, this.data, this.fHEmnEbqDN, var3);
         this.fHEmnEbqDN += var3;
      }

      void mDiQlSyNEW(byte var1, int var2) {
         this.mCVkKjoyNl(var2);
         Arrays.fill(this.data, this.fHEmnEbqDN, this.fHEmnEbqDN + var2, var1);
         this.fHEmnEbqDN += var2;
      }

      void mPoHVNKIpe(int var1, int var2) {
         this.mCVkKjoyNl(var2);
         int var3 = this.fHEmnEbqDN - var1;
         if (var1 >= var2) {
            System.arraycopy(this.data, var3, this.data, this.fHEmnEbqDN, var2);
         } else {
            int var4 = this.fHEmnEbqDN;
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

         this.fHEmnEbqDN += var2;
      }

      byte[] mcQficUUxQ() {
         return Arrays.copyOf(this.data, this.fHEmnEbqDN);
      }
   }

   private static final class NgWYhoWmVH {
      final int fbGAoJdFKU;
      final int[] fUnrzswSGl = new int[]{1, 4, 8};
      byte[] fDQfRxVNmK;
      byte[] fSMVdHPcrc;
      int fIYtnoIxbB;
      CimrTkITfL.NsdeafqhRJ fwziahrApe;
      CimrTkITfL.NsdeafqhRJ fPMZFyPgVe;
      CimrTkITfL.NsdeafqhRJ fxwyvDDnib;
      byte[] fCqsrTNIKG = new byte[131072];

      NgWYhoWmVH(int var1) {
         this.fbGAoJdFKU = var1;
      }
   }

   private static final class NsdeafqhRJ {
      int log;
      int[] fvGneTMiFr;
      int[] fqRGjKNtJE;
      int[] fzKwTuHdCS;

      static CimrTkITfL.NsdeafqhRJ mkHCKXdgVe(int var0) {
         CimrTkITfL.NsdeafqhRJ var1 = new CimrTkITfL.NsdeafqhRJ();
         var1.log = 0;
         var1.fvGneTMiFr = new int[]{var0};
         var1.fqRGjKNtJE = new int[1];
         var1.fzKwTuHdCS = new int[1];
         return var1;
      }

      static CimrTkITfL.NsdeafqhRJ read(CimrTkITfL.NKouBtXetM var0, int var1, int var2) {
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
            int var15 = (int)var0.mjivoYLYbe(var7 - 1);
            int var12;
            if (var15 < var14) {
               var12 = var15;
               var0.maFXWpjvUS(var7 - 1);
            } else {
               var12 = (int)var0.mjivoYLYbe(var7);
               if (var12 >= var6) {
                  var12 -= var14;
               }

               var0.maFXWpjvUS(var7);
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
            return mouqHAeKDc(var4, var3);
         }
      }

      static CimrTkITfL.NsdeafqhRJ mouqHAeKDc(short[] var0, int var1) {
         int var2 = 1 << var1;
         CimrTkITfL.NsdeafqhRJ var3 = new CimrTkITfL.NsdeafqhRJ();
         var3.log = var1;
         var3.fvGneTMiFr = new int[var2];
         var3.fqRGjKNtJE = new int[var2];
         var3.fzKwTuHdCS = new int[var2];
         int var4 = var2 - 1;
         int[] var5 = new int[var0.length];

         for (int var6 = 0; var6 < var0.length; var6++) {
            if (var0[var6] == -1) {
               var3.fvGneTMiFr[var4--] = var6;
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
               var3.fvGneTMiFr[var8] = var9;

               do {
                  var8 = var8 + var13 & var7;
               } while (var8 > var4);
            }
         }

         for (int var14 = 0; var14 < var2; var14++) {
            int var15 = var3.fvGneTMiFr[var14];
            Object var11 = var5[var15]++;
            int var12 = var1 - (31 - Integer.numberOfLeadingZeros((int)var11));
            var3.fqRGjKNtJE[var14] = var12;
            var3.fzKwTuHdCS[var14] = (var11 << var12) - var2;
         }

         return var3;
      }
   }
}
