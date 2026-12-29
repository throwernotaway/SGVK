package mobius.sgvulkanite.p5e399bb6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

final class CsBIkQdJxQ {
   private static final int fvraAUxRsZ = 2;
   private static final int frZfqaOyBO = 512;
   private final Matrix4f fuwMLmxRAp = new Matrix4f();
   private double fMfbuKaVQm = Double.NaN;
   private double fvOudAQFWW;
   private double fgGAkBjfac;
   private int fEUFOrcprC;
   private int height;
   private float fmZAbTbrSC;
   private float fKyDuGwmtY;
   private long fzqiiuVdxa = Long.MIN_VALUE;
   private List<CwjcJoXDeI.NdIKjEVLJO> fZYsPWLqSN = List.of();
   private long fWZZbDALCs;
   volatile long fqoUKjgheK;
   volatile long fFJhzXqGvC;

   List<CwjcJoXDeI.NdIKjEVLJO> mqDVWJicbO(
      List<CwjcJoXDeI.NdIKjEVLJO> var1, Matrix4fc var2, double var3, double var5, double var7, int var9, int var10, long var11
   ) {
      float var13 = CWhYzmMaPD.mkqzKxPRXD();
      float var14 = CWhYzmMaPD.mvASojOwyS();
      if (var11 == this.fzqiiuVdxa
         && var13 == this.fmZAbTbrSC
         && var14 == this.fKyDuGwmtY
         && var3 == this.fMfbuKaVQm
         && var5 == this.fvOudAQFWW
         && var7 == this.fgGAkBjfac
         && var9 == this.fEUFOrcprC
         && var10 == this.height
         && var2.equals(this.fuwMLmxRAp)) {
         return this.fZYsPWLqSN;
      }

      this.fzqiiuVdxa = var11;
      this.fmZAbTbrSC = var13;
      this.fKyDuGwmtY = var14;
      this.fMfbuKaVQm = var3;
      this.fvOudAQFWW = var5;
      this.fgGAkBjfac = var7;
      this.fEUFOrcprC = var9;
      this.height = var10;
      this.fuwMLmxRAp.set(var2);
      float[] var15 = var2.get(new float[16]);
      int var16 = var1.size();
      long[][] var17 = new long[var16][];
      IntStream var18 = IntStream.range(0, var16);
      if (var16 >= 512) {
         var18 = var18.parallel();
      }

      boolean var19 = CwjcJoXDeI.bothSides(var3, var5, var7);
      var18.forEach(var14x -> var17[var14x] = mGXvpaDDhI((CwjcJoXDeI.NdIKjEVLJO)var1.get(var14x), var15, var3, var5, var7, var9, var10, var13, var14, var19));
      ArrayList var20 = new ArrayList(var16 + var16 / 2);
      long var21 = 0L;
      long var23 = 0L;

      for (int var25 = 0; var25 < var16; var25++) {
         CwjcJoXDeI.NdIKjEVLJO var26 = (CwjcJoXDeI.NdIKjEVLJO)var1.get(var25);
         var23 += var26.count() / 2;
         long[] var27 = var17[var25];
         if (var27 == null) {
            var20.add(var26);
            var21 += var26.count() / 2;
         } else {
            for (long var31 : var27) {
               int var33 = (int)(var31 >>> 32);
               int var34 = (int)var31;
               var20.add(var26.part(var33 * 2, var34 * 2));
               var21 += var34;
            }
         }
      }

      this.fqoUKjgheK = var21;
      this.fFJhzXqGvC = var23;
      this.fZYsPWLqSN = var20;
      this.fWZZbDALCs++;
      return var20;
   }

   long version() {
      return -4611686018427387904L + this.fWZZbDALCs;
   }

   private static long[] mGXvpaDDhI(
      CwjcJoXDeI.NdIKjEVLJO var0, float[] var1, double var2, double var4, double var6, int var8, int var9, float var10, float var11, boolean var12
   ) {
      int[] var13 = var0.cpuBoxes();
      if (var13 != null && var0.face() >= 0) {
         int var14 = var0.count() / 2;
         int var15 = var13.length / 6;
         long[] var16 = new long[Math.min(var15, 8)];
         int var17 = 0;
         int var18 = -1;
         int var19 = -1;

         for (int var20 = 0; var20 < var15; var20++) {
            if (mNGgRIfYaL(var13, var20 * 6, var0.face(), var1, var2, var4, var6, var8, var9, var10, var11, var12)) {
               int var21 = var20 * 64;
               int var22 = Math.min(var14, var21 + 64);
               if (var18 >= 0 && var21 - var19 <= 128) {
                  var19 = var22;
               } else {
                  if (var18 >= 0) {
                     if (var17 == var16.length) {
                        var16 = Arrays.copyOf(var16, var17 * 2);
                     }

                     var16[var17++] = (long)var18 << 32 | var19 - var18;
                  }

                  var18 = var21;
                  var19 = var22;
               }
            }
         }

         if (var18 >= 0) {
            if (var17 == var16.length) {
               var16 = Arrays.copyOf(var16, var17 * 2);
            }

            var16[var17++] = (long)var18 << 32 | var19 - var18;
         }

         return Arrays.copyOf(var16, var17);
      } else {
         return null;
      }
   }

   private static boolean mNGgRIfYaL(
      int[] var0, int var1, int var2, float[] var3, double var4, double var6, double var8, int var10, int var11, float var12, float var13, boolean var14
   ) {
      double var15 = var0[var1] - var4;
      double var17 = var0[var1 + 1] - var6;
      double var19 = var0[var1 + 2] - var8;
      double var21 = var0[var1 + 3] - var4;
      double var23 = var0[var1 + 4] - var6;
      double var25 = var0[var1 + 5] - var8;
      double var27 = 2.0;
      if (var12 != 0.0F) {
         double[] var29 = new double[]{var15, var17, var19, var21, var23, var25};
         double var30 = CWhYzmMaPD.myAaOYJzBJ(var6);
         if (CWhYzmMaPD.mDxgDbxFro(var29, var12, var13, var30)) {
            return false;
         }

         var27 = CWhYzmMaPD.mniCoYePnA(var29, var12, var13);
         CWhYzmMaPD.mglUZHoraP(var29, var12, var13, var30);
         var15 = var29[0];
         var17 = var29[1];
         var19 = var29[2];
         var21 = var29[3];
         var23 = var29[4];
         var25 = var29[5];
      }

      boolean var59 = var14 && var21 > -512.0 && var15 < 512.0 && var25 > -512.0 && var19 < 512.0;
      if (var59
         || (var2 != 0 || !(var23 <= -var27))
            && (var2 != 1 || !(var17 >= var27))
            && (var2 != 2 || !(var25 <= -var27))
            && (var2 != 3 || !(var19 >= var27))
            && (var2 != 4 || !(var21 <= -var27))
            && (var2 != 5 || !(var15 >= var27))) {
         boolean var60 = true;
         boolean var31 = true;
         byte var32 = 15;
         double var33 = Double.MAX_VALUE;
         double var35 = Double.MAX_VALUE;
         double var37 = -Double.MAX_VALUE;
         double var39 = -Double.MAX_VALUE;

         for (int var41 = 0; var41 < 8; var41++) {
            double var42 = (var41 & 1) != 0 ? var21 : var15;
            double var44 = (var41 & 2) != 0 ? var23 : var17;
            double var46 = (var41 & 4) != 0 ? var25 : var19;
            double var48 = var3[0] * var42 + var3[4] * var44 + var3[8] * var46 + var3[12];
            double var50 = var3[1] * var42 + var3[5] * var44 + var3[9] * var46 + var3[13];
            double var52 = var3[3] * var42 + var3[7] * var44 + var3[11] * var46 + var3[15];
            if (var52 > 0.001) {
               var60 = false;
            } else {
               var31 = false;
            }

            byte var54 = 0;
            if (var48 < -var52) {
               var54 |= 1;
            }

            if (var48 > var52) {
               var54 |= 2;
            }

            if (var50 < -var52) {
               var54 |= 4;
            }

            if (var50 > var52) {
               var54 |= 8;
            }

            var32 &= var54;
            if (var52 > 0.001) {
               double var55 = (var48 / var52 * 0.5 + 0.5) * var10;
               double var57 = (var50 / var52 * 0.5 + 0.5) * var11;
               var33 = Math.min(var33, var55);
               var35 = Math.min(var35, var57);
               var37 = Math.max(var37, var55);
               var39 = Math.max(var39, var57);
            }
         }

         if (var60) {
            return false;
         } else if (!var31) {
            return true;
         } else {
            return var32 != 0 ? false : Math.ceil(var33 - 0.5) <= Math.floor(var37 - 0.5) && Math.ceil(var35 - 0.5) <= Math.floor(var39 - 0.5);
         }
      } else {
         return false;
      }
   }
}
