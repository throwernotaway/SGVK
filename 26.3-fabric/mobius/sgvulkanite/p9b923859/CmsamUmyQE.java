package mobius.sgvulkanite.p9b923859;

import java.util.Arrays;
import mobius.sgvulkanite.pc9507663.CMTbfRszSn;
import org.jspecify.annotations.Nullable;

public final class CmsamUmyQE {
   public static final int fGEPqdqjzL = 1024;
   private long fqyXiEUoFx;
   public int fHkdkoLqPE;
   public int frKRHudmzb;
   public int fljLJfcrxc;
   public int frSateMnxE;
   public CmsamUmyQE.@Nullable NlEivWTkcx edges;
   public static final int fSEoljjiaK = 34;
   public final int[] ftuCnUPsSG = new int[204];
   public boolean fZGPjQUMPG;
   public int minY;
   public int maxY;
   private int count;
   private int[] fwLdTNYMXz = new int[4096];
   private int[] fhMEdJQBgM = new int[4096];
   private int[] top = new int[4096];
   private int[] fgFwCZoDWv = new int[4096];
   private byte[] fcbQJxXWaV = new byte[4096];
   private byte[] fVFDXWRwXE = new byte[4096];
   private final boolean[] fuOHGvsacO = new boolean[1024];
   private final int[] start = new int[1025];
   private int[] fptiDmPvSU = new int[4096];
   private int[] fPsHvPvxRO = new int[4096];
   private int[] fbmnGppjkZ = new int[4096];
   private byte[] fXogaNlmbb = new byte[4096];
   private byte[] fzyUKTXmwa = new byte[4096];
   private int[] fdZsOdRfkx = new int[0];
   private int[] fgKJLGiKDb = new int[0];
   private int[] fsZDMSOmHn = new int[0];
   private byte[] fQjaHnmzOZ = new byte[0];
   private byte[] fjpfzeTHZZ = new byte[0];
   private final int[] fbrfDTDRjM = new int[1025];
   private boolean fMbFVSeafZ;
   private boolean fmBOzoOUPz;
   public static final boolean fhqJayTiHU = !Boolean.getBoolean("sgvulkanite.noquantize");

   public int mrFOJlAiPs(int var1) {
      if (this.frSateMnxE == 1) {
         return var1;
      }

      int var2 = var1 & 15;
      return var2 >= 15 ? var1 : var1 & 240 | 14 - (14 - var2) / 4 * 4;
   }

   public long mOfLUEpLeF() {
      return this.fqyXiEUoFx;
   }

   public void mNczZFpMVv(long var1, int var3, int var4) {
      this.edges = null;
      this.fZGPjQUMPG = false;
      this.fqyXiEUoFx = var1;
      this.fljLJfcrxc = CuwVFBfMMU.miQpAOWzgo(var1);
      this.frSateMnxE = 1 << this.fljLJfcrxc;
      this.fHkdkoLqPE = CuwVFBfMMU.mawNzrERSG(var1);
      this.frKRHudmzb = CuwVFBfMMU.mOVzPgZQHi(var1);
      this.minY = var3;
      this.maxY = var4;
      this.count = 0;
      Arrays.fill(this.fuOHGvsacO, false);
   }

   public int mhypWPXUdW(int var1, int var2) {
      int var3 = Math.floorDiv(var1 - this.fHkdkoLqPE, this.frSateMnxE);
      int var4 = Math.floorDiv(var2 - this.frKRHudmzb, this.frSateMnxE);
      return var3 >= 0 && var4 >= 0 && var3 < 32 && var4 < 32 ? var4 << 5 | var3 : -1;
   }

   public void lock(int var1) {
      this.fuOHGvsacO[var1] = true;
   }

   public boolean mRTSrzhtWT(int var1) {
      return this.fuOHGvsacO[var1];
   }

   public boolean mMrKKIZzFv() {
      for (boolean var4 : this.fuOHGvsacO) {
         if (var4) {
            return true;
         }
      }

      return false;
   }

   public boolean mabHGKoCOU() {
      for (boolean var4 : this.fuOHGvsacO) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   public void mOWLyGFBsx(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var1 >= 0 && (!this.fuOHGvsacO[var1] || this.fMbFVSeafZ)) {
         var2 = Math.max(var2, this.minY);
         var3 = Math.min(var3, this.maxY);
         if (var3 > var2 && (var4 != 0 || this.fMbFVSeafZ || this.fmBOzoOUPz)) {
            int var7 = this.count - 1;
            if (var7 >= 0
               && this.fwLdTNYMXz[var7] == var1
               && this.top[var7] == var2
               && this.fgFwCZoDWv[var7] == var4
               && this.fcbQJxXWaV[var7] == (byte)var5
               && this.fVFDXWRwXE[var7] == (byte)var6) {
               this.top[var7] = var3;
            } else {
               if (this.count == this.fwLdTNYMXz.length) {
                  this.mJXhaLWEGy();
               }

               this.fwLdTNYMXz[this.count] = var1;
               this.fhMEdJQBgM[this.count] = var2;
               this.top[this.count] = var3;
               this.fgFwCZoDWv[this.count] = var4;
               this.fcbQJxXWaV[this.count] = (byte)var5;
               this.fVFDXWRwXE[this.count] = (byte)var6;
               this.count++;
            }
         }
      }
   }

   public void mevJSdEijo(int var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      if ((var6 || var7) && var1 >= 0 && !this.fuOHGvsacO[var1]) {
         boolean var9 = var5 >> 4 > 0 || var8 && (var5 & 15) < 15;
         if (var9) {
            if (!var8) {
               var5 = var5 & 240 | 15;
            }

            this.fmBOzoOUPz = true;

            try {
               if (var7) {
                  this.mOWLyGFBsx(var1, var2, var3, 0, var4, var5);
               } else if (var6) {
                  this.mOWLyGFBsx(var1, var2, Math.min(var3, var2 + 1), 0, var4, var5);
               }
            } finally {
               this.fmBOzoOUPz = false;
            }
         }
      }
   }

   public void mNLVdTpRfs(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.fMbFVSeafZ = true;

      try {
         this.mOWLyGFBsx(var1, var2, var3, var4, var5, var6);
      } finally {
         this.fMbFVSeafZ = false;
      }
   }

   public void finish() {
      int[] var1 = this.start;
      Arrays.fill(var1, 0);

      for (int var2 = 0; var2 < this.count; var2++) {
         var1[this.fwLdTNYMXz[var2] + 1]++;
      }

      for (int var5 = 0; var5 < 1024; var5++) {
         var1[var5 + 1] = var1[var5 + 1] + var1[var5];
      }

      if (this.fptiDmPvSU.length < this.count) {
         int var6 = this.fwLdTNYMXz.length;
         this.fptiDmPvSU = new int[var6];
         this.fPsHvPvxRO = new int[var6];
         this.fbmnGppjkZ = new int[var6];
         this.fXogaNlmbb = new byte[var6];
         this.fzyUKTXmwa = new byte[var6];
      }

      int[] var7 = new int[1024];
      System.arraycopy(var1, 0, var7, 0, 1024);

      for (int var3 = 0; var3 < this.count; var3++) {
         Object var4 = var7[this.fwLdTNYMXz[var3]]++;
         this.fptiDmPvSU[var4] = this.fhMEdJQBgM[var3];
         this.fPsHvPvxRO[var4] = this.top[var3];
         this.fbmnGppjkZ[var4] = this.fgFwCZoDWv[var3];
         this.fXogaNlmbb[var4] = this.fcbQJxXWaV[var3];
         this.fzyUKTXmwa[var4] = this.fVFDXWRwXE[var3];
      }
   }

   public void mGsxfEKdKp(int var1, CMTbfRszSn var2, boolean var3) {
      this.mrXmiHcuyZ(var1, var2, var3, true);
   }

   public void mrXmiHcuyZ(int var1, CMTbfRszSn var2, boolean var3, boolean var4) {
      if (var1 > 1) {
         int[] var5 = this.start;
         int var6 = 0;
         if (this.fdZsOdRfkx.length < this.fptiDmPvSU.length) {
            int var7 = this.fptiDmPvSU.length;
            this.fdZsOdRfkx = new int[var7];
            this.fgKJLGiKDb = new int[var7];
            this.fsZDMSOmHn = new int[var7];
            this.fQjaHnmzOZ = new byte[var7];
            this.fjpfzeTHZZ = new byte[var7];
         }

         int[] var14 = this.fdZsOdRfkx;
         int[] var8 = this.fgKJLGiKDb;
         int[] var9 = this.fsZDMSOmHn;
         byte[] var10 = this.fQjaHnmzOZ;
         byte[] var11 = this.fjpfzeTHZZ;
         int[] var12 = this.fbrfDTDRjM;

         for (int var13 = 0; var13 < 1024; var13++) {
            var12[var13] = var6;
            var6 = this.mxMgVEtvyA(var13, var6, var1, var2, var3, var4, var14, var8, var9, var10, var11);
         }

         var12[1024] = var6;
         System.arraycopy(var12, 0, var5, 0, 1025);
         this.fdZsOdRfkx = this.fptiDmPvSU;
         this.fgKJLGiKDb = this.fPsHvPvxRO;
         this.fsZDMSOmHn = this.fbmnGppjkZ;
         this.fQjaHnmzOZ = this.fXogaNlmbb;
         this.fjpfzeTHZZ = this.fzyUKTXmwa;
         this.fptiDmPvSU = var14;
         this.fPsHvPvxRO = var8;
         this.fbmnGppjkZ = var9;
         this.fXogaNlmbb = var10;
         this.fzyUKTXmwa = var11;
      }
   }

   private int mxMgVEtvyA(
      int var1, int var2, int var3, CMTbfRszSn var4, boolean var5, boolean var6, int[] var7, int[] var8, int[] var9, byte[] var10, byte[] var11
   ) {
      int[] var12 = this.start;
      int var13 = var12[var1];
      int var14 = var12[var1 + 1];
      int var15 = -1;

      for (int var16 = var14 - 1; var16 >= var13; var16--) {
         if (var4.isOccluder(this.fbmnGppjkZ[var16])) {
            var15 = var16;
            break;
         }
      }

      if (var15 <= var13) {
         for (int var27 = var13; var27 < var14; var27++) {
            var7[var2] = this.fptiDmPvSU[var27];
            var8[var2] = this.fPsHvPvxRO[var27];
            var9[var2] = this.fbmnGppjkZ[var27];
            var10[var2] = this.fXogaNlmbb[var27];
            var11[var2] = this.fzyUKTXmwa[var27];
            var2++;
         }

         return var2;
      } else {
         int var26 = this.fPsHvPvxRO[var15];
         int var17 = 0;
         if (fhqJayTiHU && var5) {
            boolean var18 = false;

            for (int var19 = var15 + 1; var19 < var14 && !var18; var19++) {
               var18 = var4.containsWater(this.fbmnGppjkZ[var19]);
            }

            if (!var18) {
               int var29 = Math.floorDiv(var26 + var3 / 2, var3) * var3;
               var17 = Math.max(var29, this.fptiDmPvSU[var13] + 1) - var26;
               var26 += var17;
            }
         }

         int var28 = var2;
         int var30 = var26;
         int var20 = var15;
         int var21 = this.fptiDmPvSU[var13];

         while (var30 > var21 && var20 >= var13) {
            int var22 = Math.max(var21, var30 - var3);

            while (var30 != var26 && var20 >= var13 && this.fptiDmPvSU[var20] >= var30) {
               var20--;
            }

            if (var20 < var13) {
               break;
            }

            int var23 = var20;

            while (var23 >= var13 && this.fPsHvPvxRO[var23] > var22 && var4.isEmpty(this.fbmnGppjkZ[var23])) {
               var23--;
            }

            if (var23 < var13 || this.fPsHvPvxRO[var23] <= var22) {
               if (!var4.isEmpty(this.fbmnGppjkZ[var20]) || this.fPsHvPvxRO[var20] <= var22) {
                  var30 = var22;
                  continue;
               }

               var23 = var20;
            }

            if (var2 > var28
               && var7[var2 - 1] == var30
               && var9[var2 - 1] == this.fbmnGppjkZ[var23]
               && var10[var2 - 1] == this.fXogaNlmbb[var23]
               && var11[var2 - 1] == this.fzyUKTXmwa[var23]) {
               var7[var2 - 1] = var22;
            } else {
               var7[var2] = var22;
               var8[var2] = var30;
               var9[var2] = this.fbmnGppjkZ[var23];
               var10[var2] = this.fXogaNlmbb[var23];
               var11[var2] = this.fzyUKTXmwa[var23];
               var2++;
            }

            var30 = var22;
            int var24 = Math.max(this.fptiDmPvSU[var20], var21);
            if (var6 && var23 == var20 && !var4.isEmpty(this.fbmnGppjkZ[var20]) && var30 > var24) {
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
            var7[var2] = this.fptiDmPvSU[var32] + var17;
            var8[var2] = this.fPsHvPvxRO[var32] + var17;
            var9[var2] = this.fbmnGppjkZ[var32];
            var10[var2] = this.fXogaNlmbb[var32];
            var11[var2] = this.fzyUKTXmwa[var32];
            var2++;
         }

         return var2;
      }
   }

   public void myJuKlBXlz(long var1) {
      this.fqyXiEUoFx = var1;
      this.fHkdkoLqPE = CuwVFBfMMU.mawNzrERSG(var1);
      this.frKRHudmzb = CuwVFBfMMU.mOVzPgZQHi(var1);
      this.edges = null;
      this.fZGPjQUMPG = false;
   }

   public void mGulNxfABu(CmsamUmyQE var1, int var2, int var3) {
      for (int var4 = var1.start[var2]; var4 < var1.start[var2 + 1]; var4++) {
         if (this.count == this.fwLdTNYMXz.length) {
            this.mJXhaLWEGy();
         }

         this.fwLdTNYMXz[this.count] = var3;
         this.fhMEdJQBgM[this.count] = var1.fptiDmPvSU[var4];
         this.top[this.count] = var1.fPsHvPvxRO[var4];
         this.fgFwCZoDWv[this.count] = var1.fbmnGppjkZ[var4];
         this.fcbQJxXWaV[this.count] = var1.fXogaNlmbb[var4];
         this.fVFDXWRwXE[this.count] = var1.fzyUKTXmwa[var4];
         this.count++;
      }
   }

   public void myyBIMiQMA(CmsamUmyQE var1) {
      this.fqyXiEUoFx = var1.fqyXiEUoFx;
      this.fHkdkoLqPE = var1.fHkdkoLqPE;
      this.frKRHudmzb = var1.frKRHudmzb;
      this.fljLJfcrxc = var1.fljLJfcrxc;
      this.frSateMnxE = var1.frSateMnxE;
      this.minY = var1.minY;
      this.maxY = var1.maxY;
      this.edges = var1.edges;
      this.fZGPjQUMPG = var1.fZGPjQUMPG;
      System.arraycopy(var1.ftuCnUPsSG, 0, this.ftuCnUPsSG, 0, this.ftuCnUPsSG.length);
      this.count = var1.count;
      System.arraycopy(var1.start, 0, this.start, 0, this.start.length);
      System.arraycopy(var1.fuOHGvsacO, 0, this.fuOHGvsacO, 0, this.fuOHGvsacO.length);
      int var2 = var1.start[1024];
      this.fptiDmPvSU = Arrays.copyOf(var1.fptiDmPvSU, Math.max(var2, 1));
      this.fPsHvPvxRO = Arrays.copyOf(var1.fPsHvPvxRO, Math.max(var2, 1));
      this.fbmnGppjkZ = Arrays.copyOf(var1.fbmnGppjkZ, Math.max(var2, 1));
      this.fXogaNlmbb = Arrays.copyOf(var1.fXogaNlmbb, Math.max(var2, 1));
      this.fzyUKTXmwa = Arrays.copyOf(var1.fzyUKTXmwa, Math.max(var2, 1));
   }

   public int muodlpdBlO(int var1) {
      return this.start[var1];
   }

   public int mISYuSMBNI(int var1) {
      return this.start[var1 + 1];
   }

   public int mGABhJVvYP(int var1) {
      return this.fptiDmPvSU[var1];
   }

   public int top(int var1) {
      return this.fPsHvPvxRO[var1];
   }

   public int mkIMZiVylj(int var1) {
      return this.fbmnGppjkZ[var1];
   }

   public int mnjdsSmVKZ(int var1) {
      return this.fXogaNlmbb[var1] & 0xFF;
   }

   public int mrbKvKPBIP(int var1) {
      return this.fzyUKTXmwa[var1] & 0xFF;
   }

   public int mCPczzuWRi() {
      return this.count;
   }

   private void mJXhaLWEGy() {
      int var1 = this.fwLdTNYMXz.length * 2;
      this.fwLdTNYMXz = Arrays.copyOf(this.fwLdTNYMXz, var1);
      this.fhMEdJQBgM = Arrays.copyOf(this.fhMEdJQBgM, var1);
      this.top = Arrays.copyOf(this.top, var1);
      this.fgFwCZoDWv = Arrays.copyOf(this.fgFwCZoDWv, var1);
      this.fcbQJxXWaV = Arrays.copyOf(this.fcbQJxXWaV, var1);
      this.fVFDXWRwXE = Arrays.copyOf(this.fVFDXWRwXE, var1);
   }

   public interface NlEivWTkcx {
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
