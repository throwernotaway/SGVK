package mobius.sgvulkanite.p9b923859;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CYNTrjNFiB {
   public static final int fusfMVoKmk = 4096;
   private final float[] fpMxHapWoc = new float[4096];
   private final List<CYNTrjNFiB.NmvyZVNFcK> fgysKzbclK = new ArrayList<>();
   private final List<CYNTrjNFiB.NmvyZVNFcK> fKTuTxSgep = new ArrayList<>();

   public int mqzWdlwOup(List<CYNTrjNFiB.NmvyZVNFcK> var1, double var2, double var4, double var6) {
      return this.mNlhffFYfV(var1, List.of(), var2, var4, var6);
   }

   public int mNlhffFYfV(List<CYNTrjNFiB.NmvyZVNFcK> var1, List<CYNTrjNFiB.NmvyZVNFcK> var2, double var3, double var5, double var7) {
      Arrays.fill(this.fpMxHapWoc, Float.NEGATIVE_INFINITY);

      for (CYNTrjNFiB.NmvyZVNFcK var10 : var1) {
         mVzoCyCNEo(var10, var3, var7);
      }

      for (CYNTrjNFiB.NmvyZVNFcK var15 : var2) {
         mVzoCyCNEo(var15, var3, var7);
      }

      this.fgysKzbclK.clear();
      this.fgysKzbclK.addAll(var1);
      this.fgysKzbclK.sort((var0, var1x) -> Double.compare(var0.fOxZxHIqFh, var1x.fOxZxHIqFh));
      this.fKTuTxSgep.clear();
      this.fKTuTxSgep.addAll(var1);
      this.fKTuTxSgep.addAll(var2);
      this.fKTuTxSgep.sort((var0, var1x) -> Double.compare(var0.fYaTjirOWB, var1x.fYaTjirOWB));
      int var14 = 0;
      int var16 = 0;

      for (CYNTrjNFiB.NmvyZVNFcK var12 : this.fgysKzbclK) {
         while (var14 < this.fKTuTxSgep.size() && this.fKTuTxSgep.get(var14).fYaTjirOWB <= var12.fOxZxHIqFh) {
            this.mYDwsOzoXa(this.fKTuTxSgep.get(var14++), var5);
         }

         var12.fcXhaYzCXa = var12.fPAkKsrVjw || !this.mRkQJIysQs(var12, var5);
         if (!var12.fcXhaYzCXa) {
            var16++;
         }
      }

      return var16;
   }

   private static void mVzoCyCNEo(CYNTrjNFiB.NmvyZVNFcK var0, double var1, double var3) {
      double var5 = var0.fGUzuZRuEE - var1;
      double var7 = var0.fOdlVbASyY - var3;
      double var9 = var5 + var0.fGFPJpgFbG;
      double var11 = var7 + var0.fGFPJpgFbG;
      var0.fYaTjirOWB = Math.hypot(Math.max(Math.abs(var5), Math.abs(var9)), Math.max(Math.abs(var7), Math.abs(var11)));
      if (var5 <= 0.0 && var9 >= 0.0 && var7 <= 0.0 && var11 >= 0.0) {
         var0.fPAkKsrVjw = true;
         var0.fOxZxHIqFh = 0.0;
      } else {
         var0.fPAkKsrVjw = false;
         double var13 = Math.max(0.0, Math.max(var5, -var9));
         double var15 = Math.max(0.0, Math.max(var7, -var11));
         var0.fOxZxHIqFh = Math.hypot(var13, var15);
         double var17 = Math.atan2(var7 + var0.fGFPJpgFbG * 0.5, var5 + var0.fGFPJpgFbG * 0.5);
         double var19 = 0.0;
         double var21 = 0.0;
         double[] var23 = new double[]{var5, var9, var5, var9};
         double[] var24 = new double[]{var7, var7, var11, var11};

         for (int var25 = 0; var25 < 4; var25++) {
            double var26 = Math.atan2(var24[var25], var23[var25]) - var17;
            var26 -= Math.floor((var26 + Math.PI) / (Math.PI * 2)) * 2.0 * Math.PI;
            var19 = Math.min(var19, var26);
            var21 = Math.max(var21, var26);
         }

         double var29 = 651.8986469044033;
         int var27 = (int)Math.floor((var17 + var19 + Math.PI) * var29);
         int var28 = (int)Math.floor((var17 + var21 + Math.PI) * var29);
         var0.fKgGZODTUL = Math.floorMod(var27, 4096);
         var0.fFtrBlaKUa = Math.min(4096, var28 - var27 + 1);
      }
   }

   private void mYDwsOzoXa(CYNTrjNFiB.NmvyZVNFcK var1, double var2) {
      if (!var1.fPAkKsrVjw && var1.fHGZQwgVkv != Integer.MIN_VALUE && var1.fHGZQwgVkv != Integer.MAX_VALUE) {
         double var4 = var1.fHGZQwgVkv - var2;
         float var6 = (float)(var4 / Math.max(1.0, var4 < 0.0 ? var1.fOxZxHIqFh : var1.fYaTjirOWB));

         for (int var7 = 0; var7 < var1.fFtrBlaKUa; var7++) {
            int var8 = var1.fKgGZODTUL + var7 & 4095;
            if (var6 > this.fpMxHapWoc[var8]) {
               this.fpMxHapWoc[var8] = var6;
            }
         }
      }
   }

   private boolean mRkQJIysQs(CYNTrjNFiB.NmvyZVNFcK var1, double var2) {
      double var4 = var1.maxY - var2;
      float var6 = (float)(var4 / Math.max(1.0, var4 > 0.0 ? var1.fOxZxHIqFh : var1.fYaTjirOWB));

      for (int var7 = 0; var7 < var1.fFtrBlaKUa; var7++) {
         if (this.fpMxHapWoc[var1.fKgGZODTUL + var7 & 4095] < var6) {
            return false;
         }
      }

      return true;
   }

   public static final class NmvyZVNFcK {
      public final double fGUzuZRuEE;
      public final double fOdlVbASyY;
      public final double fGFPJpgFbG;
      public final double maxY;
      public final int fHGZQwgVkv;
      public final Object fJseJgRfxO;
      double fOxZxHIqFh;
      double fYaTjirOWB;
      int fKgGZODTUL;
      int fFtrBlaKUa;
      boolean fPAkKsrVjw;
      public boolean fcXhaYzCXa;

      public NmvyZVNFcK(double var1, double var3, double var5, double var7, int var9, Object var10) {
         this.fGUzuZRuEE = var1;
         this.fOdlVbASyY = var3;
         this.fGFPJpgFbG = var5;
         this.maxY = var7;
         this.fHGZQwgVkv = var9;
         this.fJseJgRfxO = var10;
      }
   }
}
