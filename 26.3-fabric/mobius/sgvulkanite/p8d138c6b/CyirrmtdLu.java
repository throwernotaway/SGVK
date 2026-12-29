package mobius.sgvulkanite.p8d138c6b;

import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public final class CyirrmtdLu {
   private static final Integer frRjdXWDAL = Integer.getInteger("sgvulkanite.curvature");

   private CyirrmtdLu() {
   }

   public static float mDETAOOocU() {
      int var0 = frRjdXWDAL != null ? frRjdXWDAL : SGVulkanite.config().curvature;
      return var0 == 0 ? 0.0F : 1.0F / (2000.0F * var0);
   }

   public static float mjHpczyPia(double var0) {
      ClientLevel var2 = Minecraft.getInstance().level;
      return (float)((var2 == null ? 63 : var2.getSeaLevel()) - var0);
   }

   public static float mhNfTqseDV() {
      return Minecraft.getInstance().options.getEffectiveRenderDistance() * 16.0F;
   }

   public static boolean mIPxoNGDqQ(double[] var0, double var1, double var3, double var5) {
      if (var1 == 0.0) {
         return false;
      }

      double var7 = Math.signum(var1);
      var1 = Math.abs(var1);
      double var9 = 0.5 / var1;
      double var11 = mRiuKJoLwo(var0[0], var3);
      double var13 = mRiuKJoLwo(var0[3], var3);
      double var15 = mRiuKJoLwo(var0[2], var3);
      double var17 = mRiuKJoLwo(var0[5], var3);
      double var19 = var11 <= 0.0 && var13 >= 0.0 ? 0.0 : Math.min(Math.abs(var11), Math.abs(var13));
      double var21 = var15 <= 0.0 && var17 >= 0.0 ? 0.0 : Math.min(Math.abs(var15), Math.abs(var17));
      double var23 = Math.max(Math.abs(var11), Math.abs(var13));
      double var25 = Math.max(Math.abs(var15), Math.abs(var17));
      if ((var23 * var23 + var25 * var25) * var1 < 0.25) {
         return false;
      }

      double var27 = Math.min(Math.sqrt(var19 * var19 + var21 * var21) / var9, Math.PI);
      double var29 = Math.min(Math.sqrt(var23 * var23 + var25 * var25) / var9, Math.PI);
      if (var29 <= 0.0) {
         return false;
      }

      double var31 = var0[1] - var5;
      double var33 = var0[4] - var5;
      double var35 = Math.cos(var27);
      double var37 = Math.cos(var29);
      double var39 = Math.sin(0.5 * var27);
      double var41 = Math.sin(0.5 * var29);
      double var43 = var7 * 2.0 * var9 * var39 * var39;
      double var45 = var7 * 2.0 * var9 * var41 * var41;
      double var47 = Math.min(Math.min(var31 * var35, var31 * var37), Math.min(var33 * var35, var33 * var37)) - Math.max(var43, var45);
      double var49 = Math.max(Math.max(var31 * var35, var31 * var37), Math.max(var33 * var35, var33 * var37)) - Math.min(var43, var45);
      double var51 = var27 > 1.0E-6 ? Math.sin(var27) / var27 : 1.0;
      double var53 = var29 > 1.0E-6 ? Math.sin(var29) / var29 : 1.0;
      double var55 = Math.max(0.0, 1.0 + Math.max(var7 * var31, var7 * var33) / var9) * var51;
      double var57 = Math.max(0.0, 1.0 + Math.min(var7 * var31, var7 * var33) / var9) * var53;
      double[] var59 = new double[]{var0[0], var0[2]};
      double[] var60 = new double[]{var0[3], var0[5]};
      double[] var61 = new double[]{var11, var15};
      double[] var62 = new double[]{var13, var17};

      for (int var63 = 0; var63 < 2; var63++) {
         double var64 = var61[var63] * (var61[var63] < 0.0 ? var55 : var57);
         double var66 = var62[var63] * (var62[var63] < 0.0 ? var57 : var55);
         double var68 = var59[var63] < -var3 ? var64 - var3 : (var59[var63] > var3 ? var64 + var3 : var59[var63]);
         double var70 = var60[var63] > var3 ? var66 + var3 : (var60[var63] < -var3 ? var66 - var3 : var60[var63]);
         var0[var63 == 0 ? 0 : 2] = var68;
         var0[var63 == 0 ? 3 : 5] = var70;
      }

      var0[1] = var47 + var5;
      var0[4] = var49 + var5;
      return var29 > 0.002;
   }

   public static boolean mxYNmVprmn(double[] var0, double var1, double var3, double var5) {
      if (var1 == 0.0) {
         return false;
      }

      boolean var7 = var1 < 0.0;
      var1 = Math.abs(var1);
      double var8 = 0.5 / var1;
      double var10 = mRiuKJoLwo(var0[0], var3);
      double var12 = mRiuKJoLwo(var0[3], var3);
      double var14 = mRiuKJoLwo(var0[2], var3);
      double var16 = mRiuKJoLwo(var0[5], var3);
      double var18 = var10 <= 0.0 && var12 >= 0.0 ? 0.0 : Math.min(Math.abs(var10), Math.abs(var12));
      double var20 = var14 <= 0.0 && var16 >= 0.0 ? 0.0 : Math.min(Math.abs(var14), Math.abs(var16));
      double var22 = var18 * var18 + var20 * var20;
      if (var22 * var1 < 0.25) {
         return false;
      }

      double var24 = Math.sqrt(var22) / var8;
      if (var7) {
         return var24 > Math.PI;
      }

      double var26 = Math.max(0.0, -var5) + 4.0;
      double var28 = Math.max(0.0, var0[4] - var5) + 4.0;
      double var30 = Math.acos(var8 / (var8 + var26)) + Math.acos(var8 / (var8 + var28));
      return var24 > var30 * 1.02;
   }

   public static double mjQxZOeSmS(double[] var0, double var1, double var3) {
      if (var1 == 0.0) {
         return 2.0;
      }

      double var5 = 0.5 / Math.abs(var1);
      double var7 = Math.max(Math.abs(mRiuKJoLwo(var0[0], var3)), Math.abs(mRiuKJoLwo(var0[3], var3)));
      double var9 = Math.max(Math.abs(mRiuKJoLwo(var0[2], var3)), Math.abs(mRiuKJoLwo(var0[5], var3)));
      double var11 = Math.sqrt(var7 * var7 + var9 * var9);
      return var11 / var5 > Math.PI / 2 ? Double.POSITIVE_INFINITY : 2.0 + var11 * Math.sin(var11 / var5);
   }

   private static double mRiuKJoLwo(double var0, double var2) {
      return Math.signum(var0) * Math.max(Math.abs(var0) - var2, 0.0);
   }
}
