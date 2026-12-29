package mobius.sgvulkanite.pe5bbb577;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CfidNVoOPo {
   public static final int fxjTDpBjcZ = 4096;
   private final float[] fxeCwcBQZw = new float[4096];
   private final List<CfidNVoOPo.NalQXGLwbm> fbKStrdgdr = new ArrayList<>();
   private final List<CfidNVoOPo.NalQXGLwbm> fQQOfhAouF = new ArrayList<>();

   public int micVKpHUpq(List<CfidNVoOPo.NalQXGLwbm> var1, double var2, double var4, double var6) {
      return this.mkJDtrPEnG(var1, List.of(), var2, var4, var6);
   }

   public int mkJDtrPEnG(List<CfidNVoOPo.NalQXGLwbm> var1, List<CfidNVoOPo.NalQXGLwbm> var2, double var3, double var5, double var7) {
      Arrays.fill(this.fxeCwcBQZw, Float.NEGATIVE_INFINITY);

      for (CfidNVoOPo.NalQXGLwbm var10 : var1) {
         mEVeqrQpVE(var10, var3, var7);
      }

      for (CfidNVoOPo.NalQXGLwbm var15 : var2) {
         mEVeqrQpVE(var15, var3, var7);
      }

      this.fbKStrdgdr.clear();
      this.fbKStrdgdr.addAll(var1);
      this.fbKStrdgdr.sort((var0, var1x) -> Double.compare(var0.fynUaeUiSw, var1x.fynUaeUiSw));
      this.fQQOfhAouF.clear();
      this.fQQOfhAouF.addAll(var1);
      this.fQQOfhAouF.addAll(var2);
      this.fQQOfhAouF.sort((var0, var1x) -> Double.compare(var0.fPaoBenRFS, var1x.fPaoBenRFS));
      int var14 = 0;
      int var16 = 0;

      for (CfidNVoOPo.NalQXGLwbm var12 : this.fbKStrdgdr) {
         while (var14 < this.fQQOfhAouF.size() && this.fQQOfhAouF.get(var14).fPaoBenRFS <= var12.fynUaeUiSw) {
            this.moJepzSgds(this.fQQOfhAouF.get(var14++), var5);
         }

         var12.fZzNnuSDuj = var12.fsTAbBRMtI || !this.mTwNvXpCIV(var12, var5);
         if (!var12.fZzNnuSDuj) {
            var16++;
         }
      }

      return var16;
   }

   private static void mEVeqrQpVE(CfidNVoOPo.NalQXGLwbm var0, double var1, double var3) {
      double var5 = var0.fXcxxveGaa - var1;
      double var7 = var0.frfpwSXGQm - var3;
      double var9 = var5 + var0.fFTpAijpKj;
      double var11 = var7 + var0.fFTpAijpKj;
      var0.fPaoBenRFS = Math.hypot(Math.max(Math.abs(var5), Math.abs(var9)), Math.max(Math.abs(var7), Math.abs(var11)));
      if (var5 <= 0.0 && var9 >= 0.0 && var7 <= 0.0 && var11 >= 0.0) {
         var0.fsTAbBRMtI = true;
         var0.fynUaeUiSw = 0.0;
      } else {
         var0.fsTAbBRMtI = false;
         double var13 = Math.max(0.0, Math.max(var5, -var9));
         double var15 = Math.max(0.0, Math.max(var7, -var11));
         var0.fynUaeUiSw = Math.hypot(var13, var15);
         double var17 = Math.atan2(var7 + var0.fFTpAijpKj * 0.5, var5 + var0.fFTpAijpKj * 0.5);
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
         var0.fvSsDdkMuH = Math.floorMod(var27, 4096);
         var0.fYhqcAgrpE = Math.min(4096, var28 - var27 + 1);
      }
   }

   private void moJepzSgds(CfidNVoOPo.NalQXGLwbm var1, double var2) {
      if (!var1.fsTAbBRMtI && var1.fevOTfQBmC != Integer.MIN_VALUE && var1.fevOTfQBmC != Integer.MAX_VALUE) {
         double var4 = var1.fevOTfQBmC - var2;
         float var6 = (float)(var4 / Math.max(1.0, var4 < 0.0 ? var1.fynUaeUiSw : var1.fPaoBenRFS));

         for (int var7 = 0; var7 < var1.fYhqcAgrpE; var7++) {
            int var8 = var1.fvSsDdkMuH + var7 & 4095;
            if (var6 > this.fxeCwcBQZw[var8]) {
               this.fxeCwcBQZw[var8] = var6;
            }
         }
      }
   }

   private boolean mTwNvXpCIV(CfidNVoOPo.NalQXGLwbm var1, double var2) {
      double var4 = var1.maxY - var2;
      float var6 = (float)(var4 / Math.max(1.0, var4 > 0.0 ? var1.fynUaeUiSw : var1.fPaoBenRFS));

      for (int var7 = 0; var7 < var1.fYhqcAgrpE; var7++) {
         if (this.fxeCwcBQZw[var1.fvSsDdkMuH + var7 & 4095] < var6) {
            return false;
         }
      }

      return true;
   }

   public static final class NalQXGLwbm {
      public final double fXcxxveGaa;
      public final double frfpwSXGQm;
      public final double fFTpAijpKj;
      public final double maxY;
      public final int fevOTfQBmC;
      public final Object payload;
      double fynUaeUiSw;
      double fPaoBenRFS;
      int fvSsDdkMuH;
      int fYhqcAgrpE;
      boolean fsTAbBRMtI;
      public boolean fZzNnuSDuj;

      public NalQXGLwbm(double var1, double var3, double var5, double var7, int var9, Object var10) {
         this.fXcxxveGaa = var1;
         this.frfpwSXGQm = var3;
         this.fFTpAijpKj = var5;
         this.maxY = var7;
         this.fevOTfQBmC = var9;
         this.payload = var10;
      }
   }
}
