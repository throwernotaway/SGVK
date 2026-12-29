package mobius.sgvulkanite.pe5bbb577;

import java.util.Arrays;
import mobius.sgvulkanite.p22eee3a4.CcxnCVONeT;
import org.jspecify.annotations.Nullable;

public final class CwXxShgCBY {
   public static final int fFSxaPAfmg = 1024;
   private long fsxTRVmmbp;
   public int flTmwsbifn;
   public int fqTsxLUCjG;
   public int fWqHrulKMw;
   public int fJYJIUJYPe;
   public CwXxShgCBY.@Nullable NgqLQWnaAS edges;
   public static final int fARvHNflFu = 34;
   public final int[] frgJDEzcSn = new int[204];
   public boolean ffkGyRpAKO;
   public int minY;
   public int maxY;
   private int count;
   private int[] ftqeHGyLBz = new int[4096];
   private int[] fEnrQcGyIo = new int[4096];
   private int[] top = new int[4096];
   private int[] fmWNwXLYXN = new int[4096];
   private byte[] fsjTIohfZg = new byte[4096];
   private byte[] fSxPLmZoex = new byte[4096];
   private final boolean[] fqiScnxCyu = new boolean[1024];
   private final int[] start = new int[1025];
   private int[] ftHqLEblsG = new int[4096];
   private int[] fGNFLjGKIC = new int[4096];
   private int[] fGMceKpyKx = new int[4096];
   private byte[] fIdPBStPtN = new byte[4096];
   private byte[] fTOMaGjiGR = new byte[4096];
   private int[] fVYJYshKLB = new int[0];
   private int[] fqVYMEuwVs = new int[0];
   private int[] fbGphHxRgH = new int[0];
   private byte[] fexdIZMAem = new byte[0];
   private byte[] fgzyLopRIM = new byte[0];
   private final int[] fMOrjqIRlq = new int[1025];
   private boolean fAEYKlFIyK;
   private boolean fpyHiLSxsF;
   public static final boolean fjBNRQoaFf = !Boolean.getBoolean("sgvulkanite.noquantize");

   public int mQqbnJuyTo(int var1) {
      if (this.fJYJIUJYPe == 1) {
         return var1;
      }

      int var2 = var1 & 15;
      return var2 >= 15 ? var1 : var1 & 240 | 14 - (14 - var2) / 4 * 4;
   }

   public long miIQJDHcdj() {
      return this.fsxTRVmmbp;
   }

   public void mIYjgfrnRh(long var1, int var3, int var4) {
      this.edges = null;
      this.ffkGyRpAKO = false;
      this.fsxTRVmmbp = var1;
      this.fWqHrulKMw = CqDxvKXvBA.maJATEUhNT(var1);
      this.fJYJIUJYPe = 1 << this.fWqHrulKMw;
      this.flTmwsbifn = CqDxvKXvBA.mOJNjArjJy(var1);
      this.fqTsxLUCjG = CqDxvKXvBA.myXvDAMGur(var1);
      this.minY = var3;
      this.maxY = var4;
      this.count = 0;
      Arrays.fill(this.fqiScnxCyu, false);
   }

   public int mWSzykpBsJ(int var1, int var2) {
      int var3 = Math.floorDiv(var1 - this.flTmwsbifn, this.fJYJIUJYPe);
      int var4 = Math.floorDiv(var2 - this.fqTsxLUCjG, this.fJYJIUJYPe);
      return var3 >= 0 && var4 >= 0 && var3 < 32 && var4 < 32 ? var4 << 5 | var3 : -1;
   }

   public void lock(int var1) {
      this.fqiScnxCyu[var1] = true;
   }

   public boolean mVtdYfdCBB(int var1) {
      return this.fqiScnxCyu[var1];
   }

   public boolean mARDNHNIfA() {
      for (boolean var4 : this.fqiScnxCyu) {
         if (var4) {
            return true;
         }
      }

      return false;
   }

   public boolean mTeVVQZYiJ() {
      for (boolean var4 : this.fqiScnxCyu) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   public void mUCswTbKRc(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var1 >= 0 && (!this.fqiScnxCyu[var1] || this.fAEYKlFIyK)) {
         var2 = Math.max(var2, this.minY);
         var3 = Math.min(var3, this.maxY);
         if (var3 > var2 && (var4 != 0 || this.fAEYKlFIyK || this.fpyHiLSxsF)) {
            int var7 = this.count - 1;
            if (var7 >= 0
               && this.ftqeHGyLBz[var7] == var1
               && this.top[var7] == var2
               && this.fmWNwXLYXN[var7] == var4
               && this.fsjTIohfZg[var7] == (byte)var5
               && this.fSxPLmZoex[var7] == (byte)var6) {
               this.top[var7] = var3;
            } else {
               if (this.count == this.ftqeHGyLBz.length) {
                  this.mGVKNiScaX();
               }

               this.ftqeHGyLBz[this.count] = var1;
               this.fEnrQcGyIo[this.count] = var2;
               this.top[this.count] = var3;
               this.fmWNwXLYXN[this.count] = var4;
               this.fsjTIohfZg[this.count] = (byte)var5;
               this.fSxPLmZoex[this.count] = (byte)var6;
               this.count++;
            }
         }
      }
   }

   public void moQxUizJww(int var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      if ((var6 || var7) && var1 >= 0 && !this.fqiScnxCyu[var1]) {
         boolean var9 = var5 >> 4 > 0 || var8 && (var5 & 15) < 15;
         if (var9) {
            if (!var8) {
               var5 = var5 & 240 | 15;
            }

            this.fpyHiLSxsF = true;

            try {
               if (var7) {
                  this.mUCswTbKRc(var1, var2, var3, 0, var4, var5);
               } else if (var6) {
                  this.mUCswTbKRc(var1, var2, Math.min(var3, var2 + 1), 0, var4, var5);
               }
            } finally {
               this.fpyHiLSxsF = false;
            }
         }
      }
   }

   public void mtABTXMpVN(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.fAEYKlFIyK = true;

      try {
         this.mUCswTbKRc(var1, var2, var3, var4, var5, var6);
      } finally {
         this.fAEYKlFIyK = false;
      }
   }

   public void finish() {
      int[] var1 = this.start;
      Arrays.fill(var1, 0);

      for (int var2 = 0; var2 < this.count; var2++) {
         var1[this.ftqeHGyLBz[var2] + 1]++;
      }

      for (int var5 = 0; var5 < 1024; var5++) {
         var1[var5 + 1] = var1[var5 + 1] + var1[var5];
      }

      if (this.ftHqLEblsG.length < this.count) {
         int var6 = this.ftqeHGyLBz.length;
         this.ftHqLEblsG = new int[var6];
         this.fGNFLjGKIC = new int[var6];
         this.fGMceKpyKx = new int[var6];
         this.fIdPBStPtN = new byte[var6];
         this.fTOMaGjiGR = new byte[var6];
      }

      int[] var7 = new int[1024];
      System.arraycopy(var1, 0, var7, 0, 1024);

      for (int var3 = 0; var3 < this.count; var3++) {
         Object var4 = var7[this.ftqeHGyLBz[var3]]++;
         this.ftHqLEblsG[var4] = this.fEnrQcGyIo[var3];
         this.fGNFLjGKIC[var4] = this.top[var3];
         this.fGMceKpyKx[var4] = this.fmWNwXLYXN[var3];
         this.fIdPBStPtN[var4] = this.fsjTIohfZg[var3];
         this.fTOMaGjiGR[var4] = this.fSxPLmZoex[var3];
      }
   }

   public void mVSLtGdlSj(int var1, CcxnCVONeT var2, boolean var3) {
      this.mfLftYIvTO(var1, var2, var3, true);
   }

   public void mfLftYIvTO(int var1, CcxnCVONeT var2, boolean var3, boolean var4) {
      if (var1 > 1) {
         int[] var5 = this.start;
         int var6 = 0;
         if (this.fVYJYshKLB.length < this.ftHqLEblsG.length) {
            int var7 = this.ftHqLEblsG.length;
            this.fVYJYshKLB = new int[var7];
            this.fqVYMEuwVs = new int[var7];
            this.fbGphHxRgH = new int[var7];
            this.fexdIZMAem = new byte[var7];
            this.fgzyLopRIM = new byte[var7];
         }

         int[] var14 = this.fVYJYshKLB;
         int[] var8 = this.fqVYMEuwVs;
         int[] var9 = this.fbGphHxRgH;
         byte[] var10 = this.fexdIZMAem;
         byte[] var11 = this.fgzyLopRIM;
         int[] var12 = this.fMOrjqIRlq;

         for (int var13 = 0; var13 < 1024; var13++) {
            var12[var13] = var6;
            var6 = this.mVtghPhHaS(var13, var6, var1, var2, var3, var4, var14, var8, var9, var10, var11);
         }

         var12[1024] = var6;
         System.arraycopy(var12, 0, var5, 0, 1025);
         this.fVYJYshKLB = this.ftHqLEblsG;
         this.fqVYMEuwVs = this.fGNFLjGKIC;
         this.fbGphHxRgH = this.fGMceKpyKx;
         this.fexdIZMAem = this.fIdPBStPtN;
         this.fgzyLopRIM = this.fTOMaGjiGR;
         this.ftHqLEblsG = var14;
         this.fGNFLjGKIC = var8;
         this.fGMceKpyKx = var9;
         this.fIdPBStPtN = var10;
         this.fTOMaGjiGR = var11;
      }
   }

   private int mVtghPhHaS(
      int var1, int var2, int var3, CcxnCVONeT var4, boolean var5, boolean var6, int[] var7, int[] var8, int[] var9, byte[] var10, byte[] var11
   ) {
      int[] var12 = this.start;
      int var13 = var12[var1];
      int var14 = var12[var1 + 1];
      int var15 = -1;

      for (int var16 = var14 - 1; var16 >= var13; var16--) {
         if (var4.isOccluder(this.fGMceKpyKx[var16])) {
            var15 = var16;
            break;
         }
      }

      if (var15 <= var13) {
         for (int var27 = var13; var27 < var14; var27++) {
            var7[var2] = this.ftHqLEblsG[var27];
            var8[var2] = this.fGNFLjGKIC[var27];
            var9[var2] = this.fGMceKpyKx[var27];
            var10[var2] = this.fIdPBStPtN[var27];
            var11[var2] = this.fTOMaGjiGR[var27];
            var2++;
         }

         return var2;
      } else {
         int var26 = this.fGNFLjGKIC[var15];
         int var17 = 0;
         if (fjBNRQoaFf && var5) {
            boolean var18 = false;

            for (int var19 = var15 + 1; var19 < var14 && !var18; var19++) {
               var18 = var4.containsWater(this.fGMceKpyKx[var19]);
            }

            if (!var18) {
               int var29 = Math.floorDiv(var26 + var3 / 2, var3) * var3;
               var17 = Math.max(var29, this.ftHqLEblsG[var13] + 1) - var26;
               var26 += var17;
            }
         }

         int var28 = var2;
         int var30 = var26;
         int var20 = var15;
         int var21 = this.ftHqLEblsG[var13];

         while (var30 > var21 && var20 >= var13) {
            int var22 = Math.max(var21, var30 - var3);

            while (var30 != var26 && var20 >= var13 && this.ftHqLEblsG[var20] >= var30) {
               var20--;
            }

            if (var20 < var13) {
               break;
            }

            int var23 = var20;

            while (var23 >= var13 && this.fGNFLjGKIC[var23] > var22 && var4.isEmpty(this.fGMceKpyKx[var23])) {
               var23--;
            }

            if (var23 < var13 || this.fGNFLjGKIC[var23] <= var22) {
               if (!var4.isEmpty(this.fGMceKpyKx[var20]) || this.fGNFLjGKIC[var20] <= var22) {
                  var30 = var22;
                  continue;
               }

               var23 = var20;
            }

            if (var2 > var28
               && var7[var2 - 1] == var30
               && var9[var2 - 1] == this.fGMceKpyKx[var23]
               && var10[var2 - 1] == this.fIdPBStPtN[var23]
               && var11[var2 - 1] == this.fTOMaGjiGR[var23]) {
               var7[var2 - 1] = var22;
            } else {
               var7[var2] = var22;
               var8[var2] = var30;
               var9[var2] = this.fGMceKpyKx[var23];
               var10[var2] = this.fIdPBStPtN[var23];
               var11[var2] = this.fTOMaGjiGR[var23];
               var2++;
            }

            var30 = var22;
            int var24 = Math.max(this.ftHqLEblsG[var20], var21);
            if (var6 && var23 == var20 && !var4.isEmpty(this.fGMceKpyKx[var20]) && var30 > var24) {
               int var25 = (var30 - var24 + var3 - 1) / var3;
               var30 = Math.max(var21, var30 - var25 * var3);
               var7[var2 - 1] = var30;
            }
         }

         int var31 = var28;

         for (int var33 = var2 - 1; var31 < var33; var33--) {
            int var34 = var7[var31];
            var7[var31] = var7[var33];
            var7[var33] = var34;
            var34 = var8[var31];
            var8[var31] = var8[var33];
            var8[var33] = var34;
            var34 = var9[var31];
            var9[var31] = var9[var33];
            var9[var33] = var34;
            byte var37 = var10[var31];
            var10[var31] = var10[var33];
            var10[var33] = var37;
            var37 = var11[var31];
            var11[var31] = var11[var33];
            var11[var33] = var37;
            var31++;
         }

         for (int var32 = var15 + 1; var32 < var14; var32++) {
            var7[var2] = this.ftHqLEblsG[var32] + var17;
            var8[var2] = this.fGNFLjGKIC[var32] + var17;
            var9[var2] = this.fGMceKpyKx[var32];
            var10[var2] = this.fIdPBStPtN[var32];
            var11[var2] = this.fTOMaGjiGR[var32];
            var2++;
         }

         return var2;
      }
   }

   public void mvSuMNKEZv(CwXxShgCBY var1) {
      this.fsxTRVmmbp = var1.fsxTRVmmbp;
      this.flTmwsbifn = var1.flTmwsbifn;
      this.fqTsxLUCjG = var1.fqTsxLUCjG;
      this.fWqHrulKMw = var1.fWqHrulKMw;
      this.fJYJIUJYPe = var1.fJYJIUJYPe;
      this.minY = var1.minY;
      this.maxY = var1.maxY;
      this.edges = var1.edges;
      this.ffkGyRpAKO = var1.ffkGyRpAKO;
      System.arraycopy(var1.frgJDEzcSn, 0, this.frgJDEzcSn, 0, this.frgJDEzcSn.length);
      this.count = var1.count;
      System.arraycopy(var1.start, 0, this.start, 0, this.start.length);
      System.arraycopy(var1.fqiScnxCyu, 0, this.fqiScnxCyu, 0, this.fqiScnxCyu.length);
      int var2 = var1.start[1024];
      this.ftHqLEblsG = Arrays.copyOf(var1.ftHqLEblsG, Math.max(var2, 1));
      this.fGNFLjGKIC = Arrays.copyOf(var1.fGNFLjGKIC, Math.max(var2, 1));
      this.fGMceKpyKx = Arrays.copyOf(var1.fGMceKpyKx, Math.max(var2, 1));
      this.fIdPBStPtN = Arrays.copyOf(var1.fIdPBStPtN, Math.max(var2, 1));
      this.fTOMaGjiGR = Arrays.copyOf(var1.fTOMaGjiGR, Math.max(var2, 1));
   }

   public int mYubXIDqBc(int var1) {
      return this.start[var1];
   }

   public int mjQlFnEiMu(int var1) {
      return this.start[var1 + 1];
   }

   public int mYZIOOrRhy(int var1) {
      return this.ftHqLEblsG[var1];
   }

   public int top(int var1) {
      return this.fGNFLjGKIC[var1];
   }

   public int mzEAWjwUjf(int var1) {
      return this.fGMceKpyKx[var1];
   }

   public int mwxkLEXWJX(int var1) {
      return this.fIdPBStPtN[var1] & 0xFF;
   }

   public int mLHbmuFbYH(int var1) {
      return this.fTOMaGjiGR[var1] & 0xFF;
   }

   public int mDDyRzpwVW() {
      return this.count;
   }

   private void mGVKNiScaX() {
      int var1 = this.ftqeHGyLBz.length * 2;
      this.ftqeHGyLBz = Arrays.copyOf(this.ftqeHGyLBz, var1);
      this.fEnrQcGyIo = Arrays.copyOf(this.fEnrQcGyIo, var1);
      this.top = Arrays.copyOf(this.top, var1);
      this.fmWNwXLYXN = Arrays.copyOf(this.fmWNwXLYXN, var1);
      this.fsjTIohfZg = Arrays.copyOf(this.fsjTIohfZg, var1);
      this.fSxPLmZoex = Arrays.copyOf(this.fSxPLmZoex, var1);
   }

   public interface NgqLQWnaAS {
      int runsInto(int var1, int var2, int[] var3);

      default int @Nullable [] runs(int var1, int var2) {
         int var3 = this.runsInto(var1, var2, new int[0]);
         if (var3 < 0) {
            return null;
         }

         int[] var4 = new int[var3];
         this.runsInto(var1, var2, var4);
         return var4;
      }
   }
}
