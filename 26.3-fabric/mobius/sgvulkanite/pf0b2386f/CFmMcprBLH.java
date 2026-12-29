package mobius.sgvulkanite.pf0b2386f;

import java.io.IOException;
import java.util.Arrays;

final class CFmMcprBLH {
   private CFmMcprBLH() {
   }

   static byte[] mEbykGaxmP(byte[] var0) throws IOException {
      if (var0.length >= 12 && (var0[0] & 255) == 253 && var0[1] == 55 && var0[2] == 122 && var0[3] == 88 && var0[4] == 90 && var0[5] == 0) {
         int var1 = var0[7] & 15;
         int var2 = var1 == 0 ? 0 : (var1 <= 3 ? 4 : (var1 <= 6 ? 8 : (var1 <= 9 ? 16 : (var1 <= 12 ? 32 : 64))));
         CFmMcprBLH.NGGwerTBHF var3 = new CFmMcprBLH.NGGwerTBHF(Math.max(1024, var0.length * 4));
         int var4 = 12;

         while (var4 < var0.length && var0[var4] != 0) {
            int var5 = ((var0[var4] & 255) + 1) * 4;
            int var6 = var0[var4 + 1] & 255;
            int var7 = var4 + 2;
            long[] var8 = new long[1];
            if ((var6 & 64) != 0) {
               var7 = mgtdReIdKj(var0, var7, var8);
            }

            if ((var6 & 128) != 0) {
               var7 = mgtdReIdKj(var0, var7, var8);
            }

            int var9 = (var6 & 3) + 1;

            for (int var10 = 0; var10 < var9; var10++) {
               var7 = mgtdReIdKj(var0, var7, var8);
               long var11 = var8[0];
               var7 = mgtdReIdKj(var0, var7, var8);
               int var13 = (int)var8[0];
               if (var11 != 33L || var9 != 1) {
                  throw new IOException("xz filter " + var11 + " (only lzma2 is read)");
               }

               var7 += var13;
            }

            var4 += var5;
            var4 = miKiobhacA(var0, var4, var3);

            while ((var4 & 3) != 0) {
               var4++;
            }

            var4 += var2;
         }

         return var3.mZxvcONfBh();
      } else {
         throw new IOException("not xz");
      }
   }

   private static int mgtdReIdKj(byte[] var0, int var1, long[] var2) throws IOException {
      long var3 = 0L;

      for (int var5 = 0; var5 < 9; var5++) {
         int var6 = var0[var1 + var5] & 255;
         var3 |= (long)(var6 & 127) << var5 * 7;
         if ((var6 & 128) == 0) {
            var2[0] = var3;
            return var1 + var5 + 1;
         }
      }

      throw new IOException("xz varint too long");
   }

   private static int miKiobhacA(byte[] var0, int var1, CFmMcprBLH.NGGwerTBHF var2) throws IOException {
      CFmMcprBLH.NRqovIEpGK var3 = null;

      while (var1 < var0.length) {
         int var4 = var0[var1++] & 255;
         if (var4 == 0) {
            return var1;
         }

         if (var4 != 1 && var4 != 2) {
            if (var4 < 128) {
               throw new IOException("lzma2 control " + var4);
            }

            int var12 = ((var4 & 31) << 16 | (var0[var1] & 255) << 8 | var0[var1 + 1] & 255) + 1;
            int var6 = ((var0[var1 + 2] & 255) << 8 | var0[var1 + 3] & 255) + 1;
            var1 += 4;
            int var7 = var4 >>> 5 & 3;
            if (var7 >= 2) {
               int var8 = var0[var1++] & 255;
               if (var8 >= 225) {
                  throw new IOException("lzma props " + var8);
               }

               var3 = new CFmMcprBLH.NRqovIEpGK(var8 % 9, var8 / 9 % 5, var8 / 45);
            } else {
               if (var3 == null) {
                  throw new IOException("lzma2 chunk w/o properties");
               }

               if (var7 == 1) {
                  var3.reset();
               }
            }

            var3.mnlroCeFVm(var0, var1, var1 + var6, var2, var12);
            var1 += var6;
         } else {
            int var5 = ((var0[var1] & 255) << 8 | var0[var1 + 1] & 255) + 1;
            var1 += 2;
            var2.mRcUbFWNtz(var0, var1, var5);
            var1 += var5;
         }
      }

      throw new IOException("lzma2 ended early");
   }

   private static final class NGGwerTBHF {
      byte[] data;
      int fFbFRywFOD;

      NGGwerTBHF(int var1) {
         this.data = new byte[var1];
      }

      void mgZCqlBaSH(int var1) {
         if (this.fFbFRywFOD + var1 > this.data.length) {
            this.data = Arrays.copyOf(this.data, Math.max(this.fFbFRywFOD + var1, this.data.length * 2));
         }
      }

      void mRcUbFWNtz(byte[] var1, int var2, int var3) {
         this.mgZCqlBaSH(var3);
         System.arraycopy(var1, var2, this.data, this.fFbFRywFOD, var3);
         this.fFbFRywFOD += var3;
      }

      byte[] mZxvcONfBh() {
         return Arrays.copyOf(this.data, this.fFbFRywFOD);
      }
   }

   private static final class NRqovIEpGK {
      private final int fkqieTjvmZ;
      private final int fyABGxiOzd;
      private final int fkcGNzPNdt;
      private final short[] fqikZzNeZO;
      private final short[] fHoDFKhTTq = new short[192];
      private final short[] ffGTQfMOLx = new short[12];
      private final short[] fNsdxflDYO = new short[12];
      private final short[] fURhgnhwQC = new short[12];
      private final short[] funjDHMbhs = new short[12];
      private final short[] fcytaEjNeL = new short[192];
      private final short[] fSllivekeK = new short[256];
      private final short[] fiKRUirzGf = new short[115];
      private final short[] fxAXvFWYiC = new short[16];
      private final CFmMcprBLH.NlRhGuXXWF ffSXkNqFDd = new CFmMcprBLH.NlRhGuXXWF();
      private final CFmMcprBLH.NlRhGuXXWF fnxQoPCahI = new CFmMcprBLH.NlRhGuXXWF();
      private int state;
      private int fOPEBgsBaR;
      private int fQHpDacuAj;
      private int fNGwXPYwvg;
      private int fRgWkfwXtP;
      private byte[] fHgslQAaWr;
      private int fzjQQCJPde;
      private int fqQWkmgymY;
      private int fxltnGVYyl;
      private int ffmISpSklo;

      NRqovIEpGK(int var1, int var2, int var3) {
         this.fkqieTjvmZ = var1;
         this.fyABGxiOzd = var2;
         this.fkcGNzPNdt = var3;
         this.fqikZzNeZO = new short[768 << var1 + var2];
         this.reset();
      }

      void reset() {
         for (short[] var4 : new short[][]{
            this.fqikZzNeZO,
            this.fHoDFKhTTq,
            this.ffGTQfMOLx,
            this.fNsdxflDYO,
            this.fURhgnhwQC,
            this.funjDHMbhs,
            this.fcytaEjNeL,
            this.fSllivekeK,
            this.fiKRUirzGf,
            this.fxAXvFWYiC
         }) {
            Arrays.fill(var4, (short)1024);
         }

         this.ffSXkNqFDd.reset();
         this.fnxQoPCahI.reset();
         this.state = 0;
         this.fOPEBgsBaR = this.fQHpDacuAj = this.fNGwXPYwvg = this.fRgWkfwXtP = 0;
      }

      private int mkugEyxPsO() throws IOException {
         if (this.fzjQQCJPde >= this.fqQWkmgymY) {
            throw new IOException("lzma chunk ended early");
         } else {
            return this.fHgslQAaWr[this.fzjQQCJPde++] & 0xFF;
         }
      }

      private int mafeLUxgLl(short[] var1, int var2) throws IOException {
         short var3 = var1[var2];
         int var4 = (this.fxltnGVYyl >>> 11) * var3;
         byte var5;
         if (Integer.compareUnsigned(this.ffmISpSklo, var4) < 0) {
            this.fxltnGVYyl = var4;
            var1[var2] = (short)(var3 + (2048 - var3 >>> 5));
            var5 = 0;
         } else {
            this.fxltnGVYyl -= var4;
            this.ffmISpSklo -= var4;
            var1[var2] = (short)(var3 - (var3 >>> 5));
            var5 = 1;
         }

         if (Integer.compareUnsigned(this.fxltnGVYyl, 16777216) < 0) {
            this.fxltnGVYyl <<= 8;
            this.ffmISpSklo = this.ffmISpSklo << 8 | this.mkugEyxPsO();
         }

         return var5;
      }

      private int mYQszaUrwX(int var1) throws IOException {
         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            this.fxltnGVYyl >>>= 1;
            int var4 = Integer.compareUnsigned(this.ffmISpSklo, this.fxltnGVYyl) >= 0 ? 1 : 0;
            if (var4 == 1) {
               this.ffmISpSklo = this.ffmISpSklo - this.fxltnGVYyl;
            }

            var2 = var2 << 1 | var4;
            if (Integer.compareUnsigned(this.fxltnGVYyl, 16777216) < 0) {
               this.fxltnGVYyl <<= 8;
               this.ffmISpSklo = this.ffmISpSklo << 8 | this.mkugEyxPsO();
            }
         }

         return var2;
      }

      private int tree(short[] var1, int var2, int var3) throws IOException {
         int var4 = 1;

         for (int var5 = 0; var5 < var3; var5++) {
            var4 = var4 << 1 | this.mafeLUxgLl(var1, var2 + var4);
         }

         return var4 - (1 << var3);
      }

      private int mscNLrKrlU(short[] var1, int var2, int var3) throws IOException {
         int var4 = 1;
         int var5 = 0;

         for (int var6 = 0; var6 < var3; var6++) {
            int var7 = this.mafeLUxgLl(var1, var2 + var4);
            var4 = var4 << 1 | var7;
            var5 |= var7 << var6;
         }

         return var5;
      }

      void mnlroCeFVm(byte[] var1, int var2, int var3, CFmMcprBLH.NGGwerTBHF var4, int var5) throws IOException {
         this.fHgslQAaWr = var1;
         this.fzjQQCJPde = var2;
         this.fqQWkmgymY = var3;
         if (this.mkugEyxPsO() != 0) {
            throw new IOException("lzma range coder start");
         }

         this.fxltnGVYyl = -1;
         this.ffmISpSklo = 0;

         for (int var6 = 0; var6 < 4; var6++) {
            this.ffmISpSklo = this.ffmISpSklo << 8 | this.mkugEyxPsO();
         }

         var4.mgZCqlBaSH(var5);
         byte[] var18 = var4.data;
         int var7 = var4.fFbFRywFOD;
         int var8 = var7 + var5;
         int var9 = (1 << this.fkcGNzPNdt) - 1;
         int var10 = (1 << this.fyABGxiOzd) - 1;

         while (var7 < var8) {
            int var11 = var7 & var9;
            if (this.mafeLUxgLl(this.fHoDFKhTTq, this.state << 4 | var11) == 0) {
               int var19 = var7 > 0 ? var18[var7 - 1] & 0xFF : 0;
               int var21 = 768 * (((var7 & var10) << this.fkqieTjvmZ) + (var19 >>> 8 - this.fkqieTjvmZ));
               int var22 = 1;
               if (this.state >= 7) {
                  int var23 = var7 - this.fOPEBgsBaR - 1 >= 0 ? var18[var7 - this.fOPEBgsBaR - 1] & 0xFF : 0;

                  while (var22 < 256) {
                     int var16 = var23 >>> 7 & 1;
                     var23 <<= 1;
                     int var17 = this.mafeLUxgLl(this.fqikZzNeZO, var21 + (1 + var16 << 8) + var22);
                     var22 = var22 << 1 | var17;
                     if (var16 != var17) {
                        break;
                     }
                  }
               }

               while (var22 < 256) {
                  var22 = var22 << 1 | this.mafeLUxgLl(this.fqikZzNeZO, var21 + var22);
               }

               var18[var7++] = (byte)var22;
               this.state = this.state < 4 ? 0 : (this.state < 10 ? this.state - 3 : this.state - 6);
            } else {
               int var12;
               if (this.mafeLUxgLl(this.ffGTQfMOLx, this.state) == 0) {
                  this.fRgWkfwXtP = this.fNGwXPYwvg;
                  this.fNGwXPYwvg = this.fQHpDacuAj;
                  this.fQHpDacuAj = this.fOPEBgsBaR;
                  var12 = this.ffSXkNqFDd.muLBaXBOgV(this, var11);
                  this.state = this.state < 7 ? 7 : 10;
                  this.fOPEBgsBaR = this.distance(var12);
                  if (this.fOPEBgsBaR == -1) {
                     break;
                  }
               } else {
                  if (this.mafeLUxgLl(this.fNsdxflDYO, this.state) == 0) {
                     if (this.mafeLUxgLl(this.fcytaEjNeL, this.state << 4 | var11) == 0) {
                        this.state = this.state < 7 ? 9 : 11;
                        if (var7 - this.fOPEBgsBaR - 1 < 0) {
                           throw new IOException("lzma distance before the start");
                        }

                        var18[var7] = var18[var7 - this.fOPEBgsBaR - 1];
                        var7++;
                        continue;
                     }
                  } else {
                     int var13;
                     if (this.mafeLUxgLl(this.fURhgnhwQC, this.state) == 0) {
                        var13 = this.fQHpDacuAj;
                     } else {
                        if (this.mafeLUxgLl(this.funjDHMbhs, this.state) == 0) {
                           var13 = this.fNGwXPYwvg;
                        } else {
                           var13 = this.fRgWkfwXtP;
                           this.fRgWkfwXtP = this.fNGwXPYwvg;
                        }

                        this.fNGwXPYwvg = this.fQHpDacuAj;
                     }

                     this.fQHpDacuAj = this.fOPEBgsBaR;
                     this.fOPEBgsBaR = var13;
                  }

                  var12 = this.fnxQoPCahI.muLBaXBOgV(this, var11);
                  this.state = this.state < 7 ? 8 : 11;
               }

               int var20 = var12 + 2;
               int var14 = var7 - this.fOPEBgsBaR - 1;
               if (var14 < 0) {
                  throw new IOException("lzma distance before the start");
               }

               if (var20 > var8 - var7) {
                  throw new IOException("lzma match past the chunk");
               }

               for (int var15 = 0; var15 < var20; var15++) {
                  var18[var7 + var15] = var18[var14 + var15];
               }

               var7 += var20;
            }
         }

         var4.fFbFRywFOD = var7;
      }

      private int distance(int var1) throws IOException {
         int var2 = Math.min(var1, 3);
         int var3 = this.tree(this.fSllivekeK, var2 << 6, 6);
         if (var3 < 4) {
            return var3;
         }

         int var4 = (var3 >>> 1) - 1;
         int var5 = (2 | var3 & 1) << var4;
         if (var3 < 14) {
            return var5 + this.mscNLrKrlU(this.fiKRUirzGf, var5 - var3, var4);
         }

         var5 += this.mYQszaUrwX(var4 - 4) << 4;
         return var5 + this.mscNLrKrlU(this.fxAXvFWYiC, 0, 4);
      }
   }

   private static final class NlRhGuXXWF {
      private final short[] fPxtlOnCwR = new short[2];
      private final short[] flPgeQASEs = new short[128];
      private final short[] fAItNoSvqe = new short[128];
      private final short[] fvxFUrqIBA = new short[256];

      void reset() {
         for (short[] var4 : new short[][]{this.fPxtlOnCwR, this.flPgeQASEs, this.fAItNoSvqe, this.fvxFUrqIBA}) {
            Arrays.fill(var4, (short)1024);
         }
      }

      int muLBaXBOgV(CFmMcprBLH.NRqovIEpGK var1, int var2) throws IOException {
         if (var1.mafeLUxgLl(this.fPxtlOnCwR, 0) == 0) {
            return var1.tree(this.flPgeQASEs, var2 << 3, 3);
         } else {
            return var1.mafeLUxgLl(this.fPxtlOnCwR, 1) == 0 ? 8 + var1.tree(this.fAItNoSvqe, var2 << 3, 3) : 16 + var1.tree(this.fvxFUrqIBA, 0, 8);
         }
      }
   }
}
