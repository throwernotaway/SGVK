package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.util.Arrays;

final class CGTKNSMZLl {
   private CGTKNSMZLl() {
   }

   static byte[] meNTsAuXZd(byte[] var0) throws IOException {
      if (var0.length >= 12 && (var0[0] & 255) == 253 && var0[1] == 55 && var0[2] == 122 && var0[3] == 88 && var0[4] == 90 && var0[5] == 0) {
         int var1 = var0[7] & 15;
         int var2 = var1 == 0 ? 0 : (var1 <= 3 ? 4 : (var1 <= 6 ? 8 : (var1 <= 9 ? 16 : (var1 <= 12 ? 32 : 64))));
         CGTKNSMZLl.NBSedqmVPk var3 = new CGTKNSMZLl.NBSedqmVPk(Math.max(1024, var0.length * 4));
         int var4 = 12;

         while (var4 < var0.length && var0[var4] != 0) {
            int var5 = ((var0[var4] & 255) + 1) * 4;
            int var6 = var0[var4 + 1] & 255;
            int var7 = var4 + 2;
            long[] var8 = new long[1];
            if ((var6 & 64) != 0) {
               var7 = mhUrQLHYUp(var0, var7, var8);
            }

            if ((var6 & 128) != 0) {
               var7 = mhUrQLHYUp(var0, var7, var8);
            }

            int var9 = (var6 & 3) + 1;

            for (int var10 = 0; var10 < var9; var10++) {
               var7 = mhUrQLHYUp(var0, var7, var8);
               long var11 = var8[0];
               var7 = mhUrQLHYUp(var0, var7, var8);
               int var13 = (int)var8[0];
               if (var11 != 33L || var9 != 1) {
                  throw new IOException("xz filter " + var11 + " (only lzma2 is read)");
               }

               var7 += var13;
            }

            var4 += var5;
            var4 = mpoOIMiclo(var0, var4, var3);

            while ((var4 & 3) != 0) {
               var4++;
            }

            var4 += var2;
         }

         return var3.mGnOmMBKqY();
      } else {
         throw new IOException("not xz");
      }
   }

   private static int mhUrQLHYUp(byte[] var0, int var1, long[] var2) throws IOException {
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

   private static int mpoOIMiclo(byte[] var0, int var1, CGTKNSMZLl.NBSedqmVPk var2) throws IOException {
      CGTKNSMZLl.NOXyMDoklP var3 = null;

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

               var3 = new CGTKNSMZLl.NOXyMDoklP(var8 % 9, var8 / 9 % 5, var8 / 45);
            } else {
               if (var3 == null) {
                  throw new IOException("lzma2 chunk w/o properties");
               }

               if (var7 == 1) {
                  var3.reset();
               }
            }

            var3.mssLzHaQeR(var0, var1, var1 + var6, var2, var12);
            var1 += var6;
         } else {
            int var5 = ((var0[var1] & 255) << 8 | var0[var1 + 1] & 255) + 1;
            var1 += 2;
            var2.mKabotWMzs(var0, var1, var5);
            var1 += var5;
         }
      }

      throw new IOException("lzma2 ended early");
   }

   private static final class NBSedqmVPk {
      byte[] data;
      int fQzZwLvRLF;

      NBSedqmVPk(int var1) {
         this.data = new byte[var1];
      }

      void mPuzGNBZLy(int var1) {
         if (this.fQzZwLvRLF + var1 > this.data.length) {
            this.data = Arrays.copyOf(this.data, Math.max(this.fQzZwLvRLF + var1, this.data.length * 2));
         }
      }

      void mKabotWMzs(byte[] var1, int var2, int var3) {
         this.mPuzGNBZLy(var3);
         System.arraycopy(var1, var2, this.data, this.fQzZwLvRLF, var3);
         this.fQzZwLvRLF += var3;
      }

      byte[] mGnOmMBKqY() {
         return Arrays.copyOf(this.data, this.fQzZwLvRLF);
      }
   }

   private static final class NOXyMDoklP {
      private final int fSSARhtsSq;
      private final int fQYLUFoyOo;
      private final int fkwLcNPKHl;
      private final short[] fYOSpkTwoN;
      private final short[] fruCQYftal = new short[192];
      private final short[] fBJmdqsCPG = new short[12];
      private final short[] fsaIVLarHs = new short[12];
      private final short[] fAqJUrhvkM = new short[12];
      private final short[] fGMGVxuoWG = new short[12];
      private final short[] fUKEwqjAQR = new short[192];
      private final short[] fzdyJOCGbc = new short[256];
      private final short[] fYopXoQCbP = new short[115];
      private final short[] fiBjTmHdqO = new short[16];
      private final CGTKNSMZLl.NPTFWsIdIN fvPlQgcNIh = new CGTKNSMZLl.NPTFWsIdIN();
      private final CGTKNSMZLl.NPTFWsIdIN fRrPSyaZvc = new CGTKNSMZLl.NPTFWsIdIN();
      private int state;
      private int fEJXSxICee;
      private int fkBLXwZJoJ;
      private int feqVqidRhq;
      private int fKpraweYcj;
      private byte[] flTxEFCFuq;
      private int fjhuZDPphT;
      private int fLzyhZwneC;
      private int fsmczmFyAF;
      private int fMYjJisHMt;

      NOXyMDoklP(int var1, int var2, int var3) {
         this.fSSARhtsSq = var1;
         this.fQYLUFoyOo = var2;
         this.fkwLcNPKHl = var3;
         this.fYOSpkTwoN = new short[768 << var1 + var2];
         this.reset();
      }

      void reset() {
         for (short[] var4 : new short[][]{
            this.fYOSpkTwoN,
            this.fruCQYftal,
            this.fBJmdqsCPG,
            this.fsaIVLarHs,
            this.fAqJUrhvkM,
            this.fGMGVxuoWG,
            this.fUKEwqjAQR,
            this.fzdyJOCGbc,
            this.fYopXoQCbP,
            this.fiBjTmHdqO
         }) {
            Arrays.fill(var4, (short)1024);
         }

         this.fvPlQgcNIh.reset();
         this.fRrPSyaZvc.reset();
         this.state = 0;
         this.fEJXSxICee = this.fkBLXwZJoJ = this.feqVqidRhq = this.fKpraweYcj = 0;
      }

      private int mLfAcbDrog() throws IOException {
         if (this.fjhuZDPphT >= this.fLzyhZwneC) {
            throw new IOException("lzma chunk ended early");
         } else {
            return this.flTxEFCFuq[this.fjhuZDPphT++] & 0xFF;
         }
      }

      private int mRPqPXWZso(short[] var1, int var2) throws IOException {
         short var3 = var1[var2];
         int var4 = (this.fsmczmFyAF >>> 11) * var3;
         byte var5;
         if (Integer.compareUnsigned(this.fMYjJisHMt, var4) < 0) {
            this.fsmczmFyAF = var4;
            var1[var2] = (short)(var3 + (2048 - var3 >>> 5));
            var5 = 0;
         } else {
            this.fsmczmFyAF -= var4;
            this.fMYjJisHMt -= var4;
            var1[var2] = (short)(var3 - (var3 >>> 5));
            var5 = 1;
         }

         if (Integer.compareUnsigned(this.fsmczmFyAF, 16777216) < 0) {
            this.fsmczmFyAF <<= 8;
            this.fMYjJisHMt = this.fMYjJisHMt << 8 | this.mLfAcbDrog();
         }

         return var5;
      }

      private int mAigWJSYgd(int var1) throws IOException {
         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            this.fsmczmFyAF >>>= 1;
            int var4 = Integer.compareUnsigned(this.fMYjJisHMt, this.fsmczmFyAF) >= 0 ? 1 : 0;
            if (var4 == 1) {
               this.fMYjJisHMt = this.fMYjJisHMt - this.fsmczmFyAF;
            }

            var2 = var2 << 1 | var4;
            if (Integer.compareUnsigned(this.fsmczmFyAF, 16777216) < 0) {
               this.fsmczmFyAF <<= 8;
               this.fMYjJisHMt = this.fMYjJisHMt << 8 | this.mLfAcbDrog();
            }
         }

         return var2;
      }

      private int tree(short[] var1, int var2, int var3) throws IOException {
         int var4 = 1;

         for (int var5 = 0; var5 < var3; var5++) {
            var4 = var4 << 1 | this.mRPqPXWZso(var1, var2 + var4);
         }

         return var4 - (1 << var3);
      }

      private int mpkpEoVwmo(short[] var1, int var2, int var3) throws IOException {
         int var4 = 1;
         int var5 = 0;

         for (int var6 = 0; var6 < var3; var6++) {
            int var7 = this.mRPqPXWZso(var1, var2 + var4);
            var4 = var4 << 1 | var7;
            var5 |= var7 << var6;
         }

         return var5;
      }

      void mssLzHaQeR(byte[] var1, int var2, int var3, CGTKNSMZLl.NBSedqmVPk var4, int var5) throws IOException {
         this.flTxEFCFuq = var1;
         this.fjhuZDPphT = var2;
         this.fLzyhZwneC = var3;
         if (this.mLfAcbDrog() != 0) {
            throw new IOException("lzma range coder start");
         }

         this.fsmczmFyAF = -1;
         this.fMYjJisHMt = 0;

         for (int var6 = 0; var6 < 4; var6++) {
            this.fMYjJisHMt = this.fMYjJisHMt << 8 | this.mLfAcbDrog();
         }

         var4.mPuzGNBZLy(var5);
         byte[] var18 = var4.data;
         int var7 = var4.fQzZwLvRLF;
         int var8 = var7 + var5;
         int var9 = (1 << this.fkwLcNPKHl) - 1;
         int var10 = (1 << this.fQYLUFoyOo) - 1;

         while (var7 < var8) {
            int var11 = var7 & var9;
            if (this.mRPqPXWZso(this.fruCQYftal, this.state << 4 | var11) == 0) {
               int var19 = var7 > 0 ? var18[var7 - 1] & 0xFF : 0;
               int var21 = 768 * (((var7 & var10) << this.fSSARhtsSq) + (var19 >>> 8 - this.fSSARhtsSq));
               int var22 = 1;
               if (this.state >= 7) {
                  int var23 = var7 - this.fEJXSxICee - 1 >= 0 ? var18[var7 - this.fEJXSxICee - 1] & 0xFF : 0;

                  while (var22 < 256) {
                     int var16 = var23 >>> 7 & 1;
                     var23 <<= 1;
                     int var17 = this.mRPqPXWZso(this.fYOSpkTwoN, var21 + (1 + var16 << 8) + var22);
                     var22 = var22 << 1 | var17;
                     if (var16 != var17) {
                        break;
                     }
                  }
               }

               while (var22 < 256) {
                  var22 = var22 << 1 | this.mRPqPXWZso(this.fYOSpkTwoN, var21 + var22);
               }

               var18[var7++] = (byte)var22;
               this.state = this.state < 4 ? 0 : (this.state < 10 ? this.state - 3 : this.state - 6);
            } else {
               int var12;
               if (this.mRPqPXWZso(this.fBJmdqsCPG, this.state) == 0) {
                  this.fKpraweYcj = this.feqVqidRhq;
                  this.feqVqidRhq = this.fkBLXwZJoJ;
                  this.fkBLXwZJoJ = this.fEJXSxICee;
                  var12 = this.fvPlQgcNIh.mjamCiZlBy(this, var11);
                  this.state = this.state < 7 ? 7 : 10;
                  this.fEJXSxICee = this.distance(var12);
                  if (this.fEJXSxICee == -1) {
                     break;
                  }
               } else {
                  if (this.mRPqPXWZso(this.fsaIVLarHs, this.state) == 0) {
                     if (this.mRPqPXWZso(this.fUKEwqjAQR, this.state << 4 | var11) == 0) {
                        this.state = this.state < 7 ? 9 : 11;
                        if (var7 - this.fEJXSxICee - 1 < 0) {
                           throw new IOException("lzma distance before the start");
                        }

                        var18[var7] = var18[var7 - this.fEJXSxICee - 1];
                        var7++;
                        continue;
                     }
                  } else {
                     int var13;
                     if (this.mRPqPXWZso(this.fAqJUrhvkM, this.state) == 0) {
                        var13 = this.fkBLXwZJoJ;
                     } else {
                        if (this.mRPqPXWZso(this.fGMGVxuoWG, this.state) == 0) {
                           var13 = this.feqVqidRhq;
                        } else {
                           var13 = this.fKpraweYcj;
                           this.fKpraweYcj = this.feqVqidRhq;
                        }

                        this.feqVqidRhq = this.fkBLXwZJoJ;
                     }

                     this.fkBLXwZJoJ = this.fEJXSxICee;
                     this.fEJXSxICee = var13;
                  }

                  var12 = this.fRrPSyaZvc.mjamCiZlBy(this, var11);
                  this.state = this.state < 7 ? 8 : 11;
               }

               int var20 = var12 + 2;
               int var14 = var7 - this.fEJXSxICee - 1;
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

         var4.fQzZwLvRLF = var7;
      }

      private int distance(int var1) throws IOException {
         int var2 = Math.min(var1, 3);
         int var3 = this.tree(this.fzdyJOCGbc, var2 << 6, 6);
         if (var3 < 4) {
            return var3;
         }

         int var4 = (var3 >>> 1) - 1;
         int var5 = (2 | var3 & 1) << var4;
         if (var3 < 14) {
            return var5 + this.mpkpEoVwmo(this.fYopXoQCbP, var5 - var3, var4);
         }

         var5 += this.mAigWJSYgd(var4 - 4) << 4;
         return var5 + this.mpkpEoVwmo(this.fiBjTmHdqO, 0, 4);
      }
   }

   private static final class NPTFWsIdIN {
      private final short[] fRphPKbLgf = new short[2];
      private final short[] fziGQFlLXM = new short[128];
      private final short[] fulePbLnxp = new short[128];
      private final short[] fBRclemPVQ = new short[256];

      void reset() {
         for (short[] var4 : new short[][]{this.fRphPKbLgf, this.fziGQFlLXM, this.fulePbLnxp, this.fBRclemPVQ}) {
            Arrays.fill(var4, (short)1024);
         }
      }

      int mjamCiZlBy(CGTKNSMZLl.NOXyMDoklP var1, int var2) throws IOException {
         if (var1.mRPqPXWZso(this.fRphPKbLgf, 0) == 0) {
            return var1.tree(this.fziGQFlLXM, var2 << 3, 3);
         } else {
            return var1.mRPqPXWZso(this.fRphPKbLgf, 1) == 0 ? 8 + var1.tree(this.fulePbLnxp, var2 << 3, 3) : 16 + var1.tree(this.fBRclemPVQ, 0, 8);
         }
      }
   }
}
