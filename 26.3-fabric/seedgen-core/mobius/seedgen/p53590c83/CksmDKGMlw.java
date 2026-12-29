package mobius.seedgen.p53590c83;

import java.util.Arrays;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.Mth;
import net.minecraft.util.CubicSpline.Constant;
import net.minecraft.util.CubicSpline.Multipoint;

final class CksmDKGMlw {
   static int[] fQiygZuEhd = mhoejUAyoq();
   static final double fBMNzqsptc = 1.0E-4;
   static final boolean fWlnkgnsUt = Boolean.getBoolean("seedgen.countOctaves");
   static long fMSvVeZBDc;
   static long fEDXwPKQzT;
   static long fkBkTKAFgm;
   static final long[] fsVBPGwYJB = new long[8];
   private static final Class<?>[] fQJqOmZLVH = new Class[]{
      CksmDKGMlw.Interpolated.class,
      CXKzuUrItu.NMwmPojgrK.class,
      CksmDKGMlw.NvcswlzyJv.class,
      CizXnjqYkI.NFVawAHbqG.class,
      CksmDKGMlw.NvWDpJIUQH.class,
      CksmDKGMlw.NdCpOxaYSE.class,
      CksmDKGMlw.NnnXurxDdr.class,
      CksmDKGMlw.NORhGmZAeM.class,
      CksmDKGMlw.NDQQACNamE.class,
      CksmDKGMlw.NnVNeDNfLs.class,
      CksmDKGMlw.NDgRIFUpvT.class,
      CXKzuUrItu.Column2D.class,
      CksmDKGMlw.NNVxXSAoSg.class,
      CksmDKGMlw.NkoWfJVqeo.class,
      CksmDKGMlw.NICGDaUEYf.class,
      CksmDKGMlw.NexwdWiGwm.class,
      CksmDKGMlw.NdPKpGQkxz.class,
      CksmDKGMlw.NYHhIcXFgx.class,
      CksmDKGMlw.NGksfyoCkn.class,
      CizXnjqYkI.NOGBIFfdsx.class,
      CizXnjqYkI.NunzfQaOWS.class,
      CizXnjqYkI.Ap2.class,
      CizXnjqYkI.NRaXuCmJGC.class,
      CizXnjqYkI.NZWcGYfUjS.class,
      CizXnjqYkI.NTCQFBdrPB.class,
      CizXnjqYkI.NQhBxsmGMw.class,
      CXKzuUrItu.NZfFvEjyrF.class
   };
   private static final ClassValue<Integer> fTuIumNGsS = new ClassValue<Integer>() {
      protected Integer computeValue(Class<?> var1) {
         for (int var2 = 0; var2 < CksmDKGMlw.fQJqOmZLVH.length; var2++) {
            if (CksmDKGMlw.fQJqOmZLVH[var2].isAssignableFrom(var1)) {
               return var2;
            }
         }

         return -1;
      }
   };

   static void mVNicrHbka() {
      fMSvVeZBDc = 0L;
      fEDXwPKQzT = 0L;
      fkBkTKAFgm = 0L;
      Arrays.fill(fsVBPGwYJB, 0L);
   }

   private static int[] mhoejUAyoq() {
      String var0 = System.getProperty("seedgen.refine", "6");
      if ("off".equalsIgnoreCase(var0)) {
         return new int[0];
      }

      String[] var1 = var0.split(",");
      int[] var2 = new int[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = Integer.parseInt(var1[var3].trim());
      }

      return var2;
   }

   private CksmDKGMlw() {
   }

   static boolean solid(CsFjBlYQJR var0, CsFjBlYQJR.NaKyUZJPwa var1) {
      return var0 instanceof CksmDKGMlw.NidtzvZmJD var2 ? var2.solid(var1) : var0.compute(var1) > 0.0;
   }

   static void mXlDdMTpQA(CsFjBlYQJR var0, CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
      if (var0 instanceof CksmDKGMlw.NidtzvZmJD var4 && var4.refinable) {
         var4.bound(var1, var2, var3);
      } else {
         var3.mnzRkGdzXA(var0.compute(var1));
      }
   }

   static boolean moyoGdTspd(CsFjBlYQJR var0) {
      return var0 instanceof CksmDKGMlw.NidtzvZmJD var1 && var1.refinable;
   }

   static void mgnZeEWtNR(CsFjBlYQJR var0, int var1, int var2, int var3, int var4, CksmDKGMlw.NIxkHlwUQV var5, CJmkkotuUV var6) {
      if (var0 instanceof CksmDKGMlw.NidtzvZmJD var7) {
         if (var7.spanX == var1 && var7.spanZ == var2 && var7.spanLow == var3 && var7.spanHigh == var4) {
            var5.mqABzJxSmE(var7.spanMin, var7.spanMax);
         } else {
            mlqZKKkfQf(var0, var1, var2, var3, var4, var5, var6);
            var7.spanX = var1;
            var7.spanZ = var2;
            var7.spanLow = var3;
            var7.spanHigh = var4;
            var7.spanMin = var5.fciNjYjgmD;
            var7.spanMax = var5.ffVdekhEPB;
         }
      } else {
         mlqZKKkfQf(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   private static void mlqZKKkfQf(CsFjBlYQJR var0, int var1, int var2, int var3, int var4, CksmDKGMlw.NIxkHlwUQV var5, CJmkkotuUV var6) {
      switch (fTuIumNGsS.get(var0.getClass())) {
         case 0:
            CksmDKGMlw.Interpolated var35 = (CksmDKGMlw.Interpolated)var0;
            mxzIAMzajh(var35.cell, var35.fEyRpazapr, var1, var2, var3, var4, var5, var6);
            break;
         case 1:
            CXKzuUrItu.NMwmPojgrK var34 = (CXKzuUrItu.NMwmPojgrK)var0;
            mxzIAMzajh(var34, var34.wrapped(), var1, var2, var3, var4, var5, var6);
            break;
         case 2:
            CksmDKGMlw.NvcswlzyJv var33 = (CksmDKGMlw.NvcswlzyJv)var0;
            var6.set(var1, var3, var2);
            var5.mnzRkGdzXA(var33.compute(var6));
            break;
         case 3:
            CizXnjqYkI.NFVawAHbqG var32 = (CizXnjqYkI.NFVawAHbqG)var0;
            mnOVxWkzsf(var32.spline(), var1, var2, var3, var4, var5, var6);
            break;
         case 4:
            CksmDKGMlw.NvWDpJIUQH var31 = (CksmDKGMlw.NvWDpJIUQH)var0;
            mgnZeEWtNR(var31.first, var1, var2, var3, var4, var5, var6);
            double var40 = var5.fciNjYjgmD;
            double var45 = var5.ffVdekhEPB;
            mgnZeEWtNR(var31.fLdiNjtAwn, var1, var2, var3, var4, var5, var6);
            var5.mqABzJxSmE(var40 + var5.fciNjYjgmD, var45 + var5.ffVdekhEPB);
            break;
         case 5:
            muwaPAhHnt(((CksmDKGMlw.NdCpOxaYSE)var0).gradient, var1, var2, var3, var4, var5);
            break;
         case 6:
            CksmDKGMlw.NnnXurxDdr var30 = (CksmDKGMlw.NnnXurxDdr)var0;
            mgnZeEWtNR(var30.first, var1, var2, var3, var4, var5, var6);
            double var39 = var5.fciNjYjgmD;
            double var44 = var5.ffVdekhEPB;
            if (var39 == 0.0 && var44 == 0.0) {
               var5.mnzRkGdzXA(0.0);
            } else {
               mgnZeEWtNR(var30.fMvZDOOGTD, var1, var2, var3, var4, var5, var6);
               mtlohjYnAw(var39, var44, var5);
            }
            break;
         case 7:
            CksmDKGMlw.NORhGmZAeM var29 = (CksmDKGMlw.NORhGmZAeM)var0;
            mgnZeEWtNR(var29.first, var1, var2, var3, var4, var5, var6);
            double var38 = var5.fciNjYjgmD;
            double var43 = var5.ffVdekhEPB;
            if (!(var43 < var29.fJtrNGVyDp)) {
               mgnZeEWtNR(var29.fUGwzAloSZ, var1, var2, var3, var4, var5, var6);
               if (var38 >= var29.fJtrNGVyDp) {
                  var5.mqABzJxSmE(Math.min(var38, var5.fciNjYjgmD), Math.min(var43, var5.ffVdekhEPB));
               } else {
                  var5.mqABzJxSmE(Math.min(var38, var5.fciNjYjgmD), Math.min(var43, Math.max(var29.fJtrNGVyDp, var5.ffVdekhEPB)));
               }
            }
            break;
         case 8:
            CksmDKGMlw.NDQQACNamE var28 = (CksmDKGMlw.NDQQACNamE)var0;
            mgnZeEWtNR(var28.first, var1, var2, var3, var4, var5, var6);
            double var37 = var5.fciNjYjgmD;
            double var42 = var5.ffVdekhEPB;
            if (!(var37 > var28.fHOVKjqsKX)) {
               mgnZeEWtNR(var28.fArwYZenFZ, var1, var2, var3, var4, var5, var6);
               if (var42 <= var28.fHOVKjqsKX) {
                  var5.mqABzJxSmE(Math.max(var37, var5.fciNjYjgmD), Math.max(var42, var5.ffVdekhEPB));
               } else {
                  var5.mqABzJxSmE(Math.max(var37, Math.min(var28.fHOVKjqsKX, var5.fciNjYjgmD)), Math.max(var42, var5.ffVdekhEPB));
               }
            }
            break;
         case 9:
            CksmDKGMlw.NnVNeDNfLs var27 = (CksmDKGMlw.NnVNeDNfLs)var0;
            mgnZeEWtNR(var27.fRLhYjKfGp, var1, var2, var3, var4, var5, var6);
            var5.mqABzJxSmE(var5.fciNjYjgmD + var27.offset, var5.ffVdekhEPB + var27.offset);
            break;
         case 10:
            CksmDKGMlw.NDgRIFUpvT var26 = (CksmDKGMlw.NDgRIFUpvT)var0;
            mgnZeEWtNR(var26.fIThHCqGEc, var1, var2, var3, var4, var5, var6);
            double var36 = var5.fciNjYjgmD * var26.fvOlSyotzj;
            double var41 = var5.ffVdekhEPB * var26.fvOlSyotzj;
            var5.mqABzJxSmE(Math.min(var36, var41), Math.max(var36, var41));
            break;
         case 11:
            CXKzuUrItu.Column2D var25 = (CXKzuUrItu.Column2D)var0;
            var6.set(var1, var3, var2);
            var5.mnzRkGdzXA(var25.compute(var6));
            break;
         case 12:
            CksmDKGMlw.NNVxXSAoSg var24 = (CksmDKGMlw.NNVxXSAoSg)var0;
            var5.mnzRkGdzXA(var24.value);
            break;
         case 13:
            CksmDKGMlw.NkoWfJVqeo var23 = (CksmDKGMlw.NkoWfJVqeo)var0;
            mgnZeEWtNR(var23.fQaSIacZHC, var1, var2, var3, var4, var5, var6);
            var5.mqABzJxSmE(Mth.clamp(var5.fciNjYjgmD, var23.min, var23.max), Mth.clamp(var5.ffVdekhEPB, var23.min, var23.max));
            break;
         case 14:
            CksmDKGMlw.NICGDaUEYf var22 = (CksmDKGMlw.NICGDaUEYf)var0;
            mgnZeEWtNR(var22.fNuJElNmNj, var1, var2, var3, var4, var5, var6);
            mHzYHhqmsi(var22.type, var5);
            break;
         case 15:
            CksmDKGMlw.NexwdWiGwm var21 = (CksmDKGMlw.NexwdWiGwm)var0;
            mgnZeEWtNR(var21.frDHWhEcOb, var1, var2, var3, var4, var5, var6);
            mtUxOPbCyD(
               var5.fciNjYjgmD,
               var5.ffVdekhEPB,
               var21.fnluYVuGkJ,
               var21.fwGpTogKLJ,
               var21.fSbmDbmGRi,
               var21.fYFWRzpjnt,
               false,
               var1,
               var2,
               var3,
               var4,
               var5,
               var6
            );
            break;
         case 16:
            CksmDKGMlw.NdPKpGQkxz var20 = (CksmDKGMlw.NdPKpGQkxz)var0;
            mgnZeEWtNR(var20.fzeCEGFVyN, var1, var2, var3, var4, var5, var6);
            mtUxOPbCyD(var5.fciNjYjgmD, var5.ffVdekhEPB, var20.fqGqwgUOAL, var20.ffPGoCpqBr, null, var20.fNUlTnAdPn, true, var1, var2, var3, var4, var5, var6);
            break;
         case 17:
            CksmDKGMlw.NYHhIcXFgx var19 = (CksmDKGMlw.NYHhIcXFgx)var0;
            mgnZeEWtNR(var19.wrapped, var1, var2, var3, var4, var5, var6);
            break;
         case 18:
            CksmDKGMlw.NGksfyoCkn var18 = (CksmDKGMlw.NGksfyoCkn)var0;
            mgnZeEWtNR(var18.frMVsIOFbE, var1, var2, var3, var4, var5, var6);
            break;
         case 19:
            muwaPAhHnt((CizXnjqYkI.NOGBIFfdsx)var0, var1, var2, var3, var4, var5);
            break;
         case 20:
            CizXnjqYkI.NunzfQaOWS var17 = (CizXnjqYkI.NunzfQaOWS)var0;
            if (var17.yScale() != 0.0) {
               var5.mqABzJxSmE(var0.minValue(), var0.maxValue());
               return;
            }

            var6.set(var1, var3, var2);
            var5.mnzRkGdzXA(var17.compute(var6));
            break;
         case 21:
            CizXnjqYkI.Ap2 var16 = (CizXnjqYkI.Ap2)var0;
            mgnZeEWtNR(var16.argument1(), var1, var2, var3, var4, var5, var6);
            double var8 = var5.fciNjYjgmD;
            double var10 = var5.ffVdekhEPB;
            mgnZeEWtNR(var16.argument2(), var1, var2, var3, var4, var5, var6);
            switch (var16.type()) {
               case ADD:
                  var5.mqABzJxSmE(var8 + var5.fciNjYjgmD, var10 + var5.ffVdekhEPB);
                  return;
               case MUL:
                  mtlohjYnAw(var8, var10, var5);
                  return;
               case MIN:
                  var5.mqABzJxSmE(Math.min(var8, var5.fciNjYjgmD), Math.min(var10, var5.ffVdekhEPB));
                  return;
               case MAX:
                  var5.mqABzJxSmE(Math.max(var8, var5.fciNjYjgmD), Math.max(var10, var5.ffVdekhEPB));
                  return;
               default:
                  return;
            }
         case 22:
            CizXnjqYkI.NRaXuCmJGC var15 = (CizXnjqYkI.NRaXuCmJGC)var0;
            mgnZeEWtNR(var15.input(), var1, var2, var3, var4, var5, var6);
            mHzYHhqmsi(var15.type(), var5);
            break;
         case 23:
            CizXnjqYkI.NZWcGYfUjS var14 = (CizXnjqYkI.NZWcGYfUjS)var0;
            mgnZeEWtNR(var14.input(), var1, var2, var3, var4, var5, var6);
            var5.mqABzJxSmE(Mth.clamp(var5.fciNjYjgmD, var14.minValue(), var14.maxValue()), Mth.clamp(var5.ffVdekhEPB, var14.minValue(), var14.maxValue()));
            break;
         case 24:
            CizXnjqYkI.NTCQFBdrPB var13 = (CizXnjqYkI.NTCQFBdrPB)var0;
            mgnZeEWtNR(var13.input(), var1, var2, var3, var4, var5, var6);
            mtUxOPbCyD(
               var5.fciNjYjgmD,
               var5.ffVdekhEPB,
               var13.minInclusive(),
               var13.maxExclusive(),
               var13.whenInRange(),
               var13.whenOutOfRange(),
               false,
               var1,
               var2,
               var3,
               var4,
               var5,
               var6
            );
            break;
         case 25:
            CizXnjqYkI.NQhBxsmGMw var12 = (CizXnjqYkI.NQhBxsmGMw)var0;
            mgnZeEWtNR(var12.wrapped(), var1, var2, var3, var4, var5, var6);
            break;
         case 26:
            CXKzuUrItu.NZfFvEjyrF var7 = (CXKzuUrItu.NZfFvEjyrF)var0;
            mgnZeEWtNR(var7.wrapped(), var1, var2, var3, var4, var5, var6);
            break;
         default:
            var5.mqABzJxSmE(var0.minValue(), var0.maxValue());
      }
   }

   private static void mtlohjYnAw(double var0, double var2, CksmDKGMlw.NIxkHlwUQV var4) {
      double var5 = var0 * var4.fciNjYjgmD;
      double var7 = var0 * var4.ffVdekhEPB;
      double var9 = var2 * var4.fciNjYjgmD;
      double var11 = var2 * var4.ffVdekhEPB;
      double var13 = Math.min(Math.min(var5, var7), Math.min(var9, var11));
      double var15 = Math.max(Math.max(var5, var7), Math.max(var9, var11));
      var4.mqABzJxSmE(Double.isNaN(var13) ? Double.NEGATIVE_INFINITY : var13, Double.isNaN(var15) ? Double.POSITIVE_INFINITY : var15);
   }

   private static void mHzYHhqmsi(CizXnjqYkI.NRaXuCmJGC.Type var0, CksmDKGMlw.NIxkHlwUQV var1) {
      double var2 = var1.fciNjYjgmD;
      double var4 = var1.ffVdekhEPB;
      switch (var0) {
         case ABS:
            var1.mqABzJxSmE(var2 >= 0.0 ? var2 : (var4 <= 0.0 ? -var4 : 0.0), Math.max(Math.abs(var2), Math.abs(var4)));
            break;
         case SQUARE:
            var1.mqABzJxSmE(var2 >= 0.0 ? var2 * var2 : (var4 <= 0.0 ? var4 * var4 : 0.0), Math.max(var2 * var2, var4 * var4));
            break;
         case INVERT:
            if (!(var2 > 0.0) && !(var4 < 0.0)) {
               var1.mqABzJxSmE(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
            } else {
               var1.mqABzJxSmE(1.0 / var4, 1.0 / var2);
            }
            break;
         case NEGATE:
         default:
            var1.mqABzJxSmE(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
            break;
         case CUBE:
            var1.mqABzJxSmE(var2 * var2 * var2, var4 * var4 * var4);
            break;
         case HALF_NEGATIVE:
            var1.mqABzJxSmE(var2 > 0.0 ? var2 : var2 * 0.5, var4 > 0.0 ? var4 : var4 * 0.5);
            break;
         case QUARTER_NEGATIVE:
            var1.mqABzJxSmE(var2 > 0.0 ? var2 : var2 * 0.25, var4 > 0.0 ? var4 : var4 * 0.25);
            break;
         case SQUEEZE:
            var1.mqABzJxSmE(mFYiVuQdgY(var2), mFYiVuQdgY(var4));
      }
   }

   private static void muwaPAhHnt(CizXnjqYkI.NOGBIFfdsx var0, int var1, int var2, int var3, int var4, CksmDKGMlw.NIxkHlwUQV var5) {
      if (var0.axis() != 1) {
         var5.mnzRkGdzXA(var0.at(var0.axis() == 0 ? var1 : var2));
      } else if (var0.tiling() == 0) {
         double var6 = var0.at(var3);
         double var8 = var0.at(var4);
         var5.mqABzJxSmE(Math.min(var6, var8), Math.max(var6, var8));
      } else {
         var5.mqABzJxSmE(var0.minValue(), var0.maxValue());
      }
   }

   private static double mFYiVuQdgY(double var0) {
      double var2 = Mth.clamp(var0, -1.0, 1.0);
      return var2 / 2.0 - var2 * var2 * var2 / 24.0;
   }

   private static void mtUxOPbCyD(
      double var0,
      double var2,
      double var4,
      double var6,
      CsFjBlYQJR var8,
      CsFjBlYQJR var9,
      boolean var10,
      int var11,
      int var12,
      int var13,
      int var14,
      CksmDKGMlw.NIxkHlwUQV var15,
      CJmkkotuUV var16
   ) {
      boolean var17 = var0 >= var4 && var2 < var6;
      boolean var18 = var2 < var4 || var0 >= var6;
      if (var17) {
         if (var10) {
            var15.mqABzJxSmE(var0, var2);
         } else {
            mgnZeEWtNR(var8, var11, var12, var13, var14, var15, var16);
         }
      } else if (var18) {
         mgnZeEWtNR(var9, var11, var12, var13, var14, var15, var16);
      } else {
         double var19 = var0;
         double var21 = var2;
         if (!var10) {
            mgnZeEWtNR(var8, var11, var12, var13, var14, var15, var16);
            var19 = var15.fciNjYjgmD;
            var21 = var15.ffVdekhEPB;
         }

         mgnZeEWtNR(var9, var11, var12, var13, var14, var15, var16);
         var15.mqABzJxSmE(Math.min(var19, var15.fciNjYjgmD), Math.max(var21, var15.ffVdekhEPB));
      }
   }

   private static void mxzIAMzajh(
      CXKzuUrItu.NMwmPojgrK var0, CsFjBlYQJR var1, int var2, int var3, int var4, int var5, CksmDKGMlw.NIxkHlwUQV var6, CJmkkotuUV var7
   ) {
      if (!var0.interpolating()) {
         mgnZeEWtNR(var1, var2, var3, var4, var5, var6, var7);
      } else {
         int var8 = var0.cellWidth();
         int var9 = var0.cellHeight();
         int var10 = Math.floorDiv(var2, var8) * var8;
         int var11 = Math.floorDiv(var3, var8) * var8;
         int var12 = Math.floorDiv(var4, var9) * var9;
         int var13 = Math.floorDiv(var5, var9) * var9 + (Math.floorMod(var5, var9) == 0 ? 0 : var9);
         double var14 = Double.POSITIVE_INFINITY;
         double var16 = Double.NEGATIVE_INFINITY;

         for (int var18 = var10; var18 <= (var2 == var10 ? var10 : var10 + var8); var18 += var8) {
            for (int var19 = var11; var19 <= (var3 == var11 ? var11 : var11 + var8); var19 += var8) {
               mgnZeEWtNR(var1, var18, var19, var12, var13, var6, var7);
               var14 = Math.min(var14, var6.fciNjYjgmD);
               var16 = Math.max(var16, var6.ffVdekhEPB);
            }
         }

         var6.mqABzJxSmE(var14, var16);
      }
   }

   private static void mnOVxWkzsf(CubicSpline<?> var0, int var1, int var2, int var3, int var4, CksmDKGMlw.NIxkHlwUQV var5, CJmkkotuUV var6) {
      if (var0 instanceof Constant var47) {
         var5.mnzRkGdzXA(var47.value());
      } else if (var0 instanceof Multipoint var7 && var7.coordinate() instanceof CizXnjqYkI.NFVawAHbqG.NAyyDntcFD var8) {
         mgnZeEWtNR(var8.function(), var1, var2, var3, var4, var5, var6);
         double var48 = (float)var5.fciNjYjgmD;
         double var11 = (float)var5.ffVdekhEPB;
         float[] var13 = var7.locations();
         float[] var14 = var7.derivatives();
         int var15 = var13.length - 1;
         int var16 = var48 < var13[0] ? 0 : Math.max(0, mVcAnzBaYJ(var13, var48));
         int var17 = var11 >= var13[var15] ? var15 : Math.min(var15, mVcAnzBaYJ(var13, var11) + 1);
         double[] var18 = new double[var17 - var16 + 1];
         double[] var19 = new double[var17 - var16 + 1];

         for (int var20 = var16; var20 <= var17; var20++) {
            mnOVxWkzsf((CubicSpline<?>)var7.values().get(var20), var1, var2, var3, var4, var5, var6);
            var18[var20 - var16] = var5.fciNjYjgmD;
            var19[var20 - var16] = var5.ffVdekhEPB;
         }

         double var49 = Double.POSITIVE_INFINITY;
         double var22 = Double.NEGATIVE_INFINITY;
         double var24 = 1.0;
         if (var48 < var13[0]) {
            var5.mqABzJxSmE(var18[0], var19[0]);
            double var26 = var14[0];
            double var28 = var26 * (var48 - var13[0]);
            double var30 = var26 * (Math.min(var11, var13[0]) - var13[0]);
            var49 = Math.min(var49, var5.fciNjYjgmD + Math.min(var28, var30));
            var22 = Math.max(var22, var5.ffVdekhEPB + Math.max(var28, var30));
            var24 += Math.abs(var5.fciNjYjgmD) + Math.abs(var5.ffVdekhEPB) + Math.abs(var28) + Math.abs(var30);
         }

         if (var11 >= var13[var15]) {
            var5.mqABzJxSmE(var18[var15 - var16], var19[var15 - var16]);
            double var50 = var14[var15];
            double var53 = var50 * (Math.max(var48, var13[var15]) - var13[var15]);
            double var54 = var50 * (var11 - var13[var15]);
            var49 = Math.min(var49, var5.fciNjYjgmD + Math.min(var53, var54));
            var22 = Math.max(var22, var5.ffVdekhEPB + Math.max(var53, var54));
            var24 += Math.abs(var5.fciNjYjgmD) + Math.abs(var5.ffVdekhEPB) + Math.abs(var53) + Math.abs(var54);
         }

         for (int var51 = var16; var51 < var17; var51++) {
            double var27 = var13[var51];
            double var29 = var13[var51 + 1];
            if (!(var11 < var27) && !(var48 > var29)) {
               double var31 = Math.max(0.0, (var48 - var27) / (var29 - var27));
               double var33 = Math.min(1.0, (var11 - var27) / (var29 - var27));
               double var35 = var18[var51 - var16];
               double var37 = var19[var51 - var16];
               double var39 = var18[var51 + 1 - var16];
               double var41 = var19[var51 + 1 - var16];
               double var43 = var14[var51] * (var29 - var27);
               double var45 = var14[var51 + 1] * (var29 - var27);
               var49 = Math.min(var49, mhgFjiQBjv(var35, var39, var43, var45, var31, var33, false));
               var22 = Math.max(var22, mhgFjiQBjv(var37, var41, var43, var45, var31, var33, true));
               var24 += Math.abs(var35) + Math.abs(var37) + Math.abs(var39) + Math.abs(var41) + Math.abs(var43) + Math.abs(var45);
            }
         }

         double var52 = 1.0E-5 * var24;
         var5.mqABzJxSmE(var49 - var52, var22 + var52);
      } else {
         var5.mqABzJxSmE(var0.range().min(), var0.range().max());
      }
   }

   private static int mVcAnzBaYJ(float[] var0, double var1) {
      int var3 = 0;
      int var4 = var0.length;

      while (var3 < var4) {
         int var5 = var3 + var4 >>> 1;
         if (var1 < var0[var5]) {
            var4 = var5;
         } else {
            var3 = var5 + 1;
         }
      }

      return var3 - 1;
   }

   private static double mhgFjiQBjv(double var0, double var2, double var4, double var6, double var8, double var10, boolean var12) {
      double var13 = 2.0 * var0 - 2.0 * var2 + var4 - var6;
      double var15 = -3.0 * var0 + 3.0 * var2 - 2.0 * var4 + var6;
      double var17 = var4;
      double var19 = var12
         ? Math.max(mLIAfnehuS(var13, var15, var17, var0, var8), mLIAfnehuS(var13, var15, var17, var0, var10))
         : Math.min(mLIAfnehuS(var13, var15, var17, var0, var8), mLIAfnehuS(var13, var15, var17, var0, var10));
      double var21 = 3.0 * var13;
      double var23 = 2.0 * var15;
      if (Math.abs(var21) < 1.0E-12) {
         if (Math.abs(var23) > 1.0E-12) {
            double var25 = -var17 / var23;
            if (var25 > var8 && var25 < var10) {
               var19 = var12 ? Math.max(var19, mLIAfnehuS(var13, var15, var17, var0, var25)) : Math.min(var19, mLIAfnehuS(var13, var15, var17, var0, var25));
            }
         }
      } else {
         double var34 = var23 * var23 - 4.0 * var21 * var17;
         if (var34 >= 0.0) {
            double var27 = Math.sqrt(var34);

            for (double var32 : new double[]{(-var23 - var27) / (2.0 * var21), (-var23 + var27) / (2.0 * var21)}) {
               if (var32 > var8 && var32 < var10) {
                  var19 = var12 ? Math.max(var19, mLIAfnehuS(var13, var15, var17, var0, var32)) : Math.min(var19, mLIAfnehuS(var13, var15, var17, var0, var32));
               }
            }
         }
      }

      return var19;
   }

   private static double mLIAfnehuS(double var0, double var2, double var4, double var6, double var8) {
      return ((var0 * var8 + var2) * var8 + var4) * var8 + var6;
   }

   static final class Interpolated extends CksmDKGMlw.NidtzvZmJD {
      private final CXKzuUrItu.NMwmPojgrK cell;
      private final CsFjBlYQJR fEyRpazapr;

      Interpolated(CXKzuUrItu.NMwmPojgrK var1, CsFjBlYQJR var2) {
         super(var1, CksmDKGMlw.moyoGdTspd(var2));
         this.cell = var1;
         this.fEyRpazapr = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.cell.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         if (this.cell.interpolating()) {
            var3.mnzRkGdzXA(this.cell.compute(var1));
         } else {
            CksmDKGMlw.mXlDdMTpQA(this.fEyRpazapr, var1, var2, var3);
         }
      }
   }

   static final class NDQQACNamE extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR first;
      private final CsFjBlYQJR fArwYZenFZ;
      private final double fHOVKjqsKX;

      NDQQACNamE(CsFjBlYQJR var1, CsFjBlYQJR var2, double var3, CsFjBlYQJR var5) {
         super(var5, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var2));
         this.first = var1;
         this.fArwYZenFZ = var2;
         this.fHOVKjqsKX = var3;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         double var2 = this.first.compute(var1);
         return var2 > this.fHOVKjqsKX ? var2 : Math.max(var2, this.fArwYZenFZ.compute(var1));
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.first, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         if (!(var4 > this.fHOVKjqsKX)) {
            CksmDKGMlw.mXlDdMTpQA(this.fArwYZenFZ, var1, var2, var3);
            if (var6 <= this.fHOVKjqsKX) {
               var3.mqABzJxSmE(Math.max(var4, var3.fciNjYjgmD), Math.max(var6, var3.ffVdekhEPB));
            } else {
               var3.mqABzJxSmE(Math.max(var4, Math.min(this.fHOVKjqsKX, var3.fciNjYjgmD)), Math.max(var6, var3.ffVdekhEPB));
            }
         }
      }
   }

   static final class NDgRIFUpvT extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR fIThHCqGEc;
      private final double fvOlSyotzj;

      NDgRIFUpvT(CsFjBlYQJR var1, double var2, CsFjBlYQJR var4) {
         super(var4, CksmDKGMlw.moyoGdTspd(var1));
         this.fIThHCqGEc = var1;
         this.fvOlSyotzj = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return (float)this.fIThHCqGEc.compute(var1) * (float)this.fvOlSyotzj;
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.fIThHCqGEc, var1, var2, var3);
         double var4 = var3.fciNjYjgmD * this.fvOlSyotzj;
         double var6 = var3.ffVdekhEPB * this.fvOlSyotzj;
         var3.mqABzJxSmE(Math.min(var4, var6), Math.max(var4, var6));
      }
   }

   static final class NGksfyoCkn extends CksmDKGMlw.NidtzvZmJD {
      private final CXKzuUrItu.NiNuwUlWZs fEAdhgVwsy;
      private final CsFjBlYQJR frMVsIOFbE;

      NGksfyoCkn(CXKzuUrItu.NiNuwUlWZs var1, CsFjBlYQJR var2) {
         super(var1, CksmDKGMlw.moyoGdTspd(var2));
         this.fEAdhgVwsy = var1;
         this.frMVsIOFbE = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.fEAdhgVwsy.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         double var4 = this.fEAdhgVwsy.knownValue(var1);
         if (Double.isNaN(var4)) {
            CksmDKGMlw.mXlDdMTpQA(this.frMVsIOFbE, var1, var2, var3);
         } else {
            var3.mnzRkGdzXA(var4);
         }
      }
   }

   static final class NICGDaUEYf extends CksmDKGMlw.NidtzvZmJD {
      private final CizXnjqYkI.NRaXuCmJGC.Type type;
      private final CsFjBlYQJR fNuJElNmNj;

      NICGDaUEYf(CizXnjqYkI.NRaXuCmJGC.Type var1, CsFjBlYQJR var2, CsFjBlYQJR var3) {
         super(var3, CksmDKGMlw.moyoGdTspd(var2));
         this.type = var1;
         this.fNuJElNmNj = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.mPFhMlJmtG(this.fNuJElNmNj.compute(var1));
      }

      private double mPFhMlJmtG(double var1) {
         return CizXnjqYkI.NRaXuCmJGC.apply(this.type, (float)var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.fNuJElNmNj, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         switch (this.type) {
            case ABS:
            case SQUARE:
               if (var4 >= 0.0) {
                  var3.mqABzJxSmE(this.mPFhMlJmtG(var4), this.mPFhMlJmtG(var6));
               } else if (var6 <= 0.0) {
                  var3.mqABzJxSmE(this.mPFhMlJmtG(var6), this.mPFhMlJmtG(var4));
               } else {
                  var3.mqABzJxSmE(0.0, Math.max(this.mPFhMlJmtG(var4), this.mPFhMlJmtG(var6)));
               }
               break;
            case INVERT:
               if (!(var4 > 0.0) && !(var6 < 0.0)) {
                  var3.mqABzJxSmE(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
               } else {
                  var3.mqABzJxSmE(this.mPFhMlJmtG(var6), this.mPFhMlJmtG(var4));
               }
               break;
            case NEGATE:
               var3.mqABzJxSmE(-var6, -var4);
               break;
            default:
               var3.mqABzJxSmE(this.mPFhMlJmtG(var4), this.mPFhMlJmtG(var6));
         }
      }
   }

   static final class NIxkHlwUQV {
      double fciNjYjgmD;
      double ffVdekhEPB;

      void mnzRkGdzXA(double var1) {
         this.fciNjYjgmD = var1;
         this.ffVdekhEPB = var1;
      }

      void mqABzJxSmE(double var1, double var3) {
         this.fciNjYjgmD = var1;
         this.ffVdekhEPB = var3;
      }
   }

   static final class NNVxXSAoSg extends CksmDKGMlw.NidtzvZmJD {
      private final double value;

      NNVxXSAoSg(double var1) {
         super(var1, var1, false);
         this.value = var1;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.value;
      }
   }

   static final class NORhGmZAeM extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR first;
      private final CsFjBlYQJR fUGwzAloSZ;
      private final double fJtrNGVyDp;

      NORhGmZAeM(CsFjBlYQJR var1, CsFjBlYQJR var2, double var3, CsFjBlYQJR var5) {
         super(var5, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var2));
         this.first = var1;
         this.fUGwzAloSZ = var2;
         this.fJtrNGVyDp = var3;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         double var2 = this.first.compute(var1);
         return var2 < this.fJtrNGVyDp ? var2 : Math.min(var2, this.fUGwzAloSZ.compute(var1));
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.first, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         if (!(var6 < this.fJtrNGVyDp)) {
            CksmDKGMlw.mXlDdMTpQA(this.fUGwzAloSZ, var1, var2, var3);
            if (var4 >= this.fJtrNGVyDp) {
               var3.mqABzJxSmE(Math.min(var4, var3.fciNjYjgmD), Math.min(var6, var3.ffVdekhEPB));
            } else {
               var3.mqABzJxSmE(Math.min(var4, var3.fciNjYjgmD), Math.min(var6, Math.max(this.fJtrNGVyDp, var3.ffVdekhEPB)));
            }
         }
      }
   }

   static class NYHhIcXFgx extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR wrapped;
      private int fhGGBbDAZu;
      private int fJPJaatAux;
      private int fKguzngkul;
      private double fYtUrqmCNL;
      private boolean fdljoMJAgM;
      private int fGBhMAcAUN;
      private int fXIrehvoth;
      private int fGNGQRnUvh;
      private double fpUIVwBDBn;
      private boolean fRbZvbswtk;

      NYHhIcXFgx(CsFjBlYQJR var1) {
         super(var1, CksmDKGMlw.moyoGdTspd(var1));
         this.wrapped = var1;
      }

      final void forget() {
         this.fdljoMJAgM = false;
         this.fRbZvbswtk = false;
      }

      private double known(int var1, int var2, int var3) {
         if (this.fdljoMJAgM && var1 == this.fhGGBbDAZu && var2 == this.fJPJaatAux && var3 == this.fKguzngkul) {
            return this.fYtUrqmCNL;
         } else {
            return this.fRbZvbswtk && var1 == this.fGBhMAcAUN && var2 == this.fXIrehvoth && var3 == this.fGNGQRnUvh ? this.fpUIVwBDBn : Double.NaN;
         }
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockY();
         int var4 = var1.blockZ();
         double var5 = this.known(var2, var3, var4);
         if (!Double.isNaN(var5)) {
            return var5;
         }

         double var7 = this.wrapped.compute(var1);
         this.fGBhMAcAUN = this.fhGGBbDAZu;
         this.fXIrehvoth = this.fJPJaatAux;
         this.fGNGQRnUvh = this.fKguzngkul;
         this.fpUIVwBDBn = this.fYtUrqmCNL;
         this.fRbZvbswtk = this.fdljoMJAgM;
         this.fhGGBbDAZu = var2;
         this.fJPJaatAux = var3;
         this.fKguzngkul = var4;
         this.fYtUrqmCNL = var7;
         this.fdljoMJAgM = true;
         return var7;
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         double var4 = this.known(var1.blockX(), var1.blockY(), var1.blockZ());
         if (Double.isNaN(var4)) {
            CksmDKGMlw.mXlDdMTpQA(this.wrapped, var1, var2, var3);
         } else {
            var3.mnzRkGdzXA(var4);
         }
      }
   }

   static final class NdCpOxaYSE extends CksmDKGMlw.NidtzvZmJD {
      final CizXnjqYkI.NOGBIFfdsx gradient;

      NdCpOxaYSE(CizXnjqYkI.NOGBIFfdsx var1) {
         super(var1, false);
         this.gradient = var1;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.gradient.compute(var1);
      }
   }

   static final class NdPKpGQkxz extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR fzeCEGFVyN;
      private final double fqGqwgUOAL;
      private final double ffPGoCpqBr;
      private final CsFjBlYQJR fNUlTnAdPn;

      NdPKpGQkxz(CsFjBlYQJR var1, double var2, double var4, CsFjBlYQJR var6, CsFjBlYQJR var7) {
         super(var7, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var6));
         this.fzeCEGFVyN = var1;
         this.fqGqwgUOAL = var2;
         this.ffPGoCpqBr = var4;
         this.fNUlTnAdPn = var6;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         double var2 = this.fzeCEGFVyN.compute(var1);
         return var2 >= this.fqGqwgUOAL && var2 < this.ffPGoCpqBr ? var2 : this.fNUlTnAdPn.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.fzeCEGFVyN, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         if (!(var4 >= this.fqGqwgUOAL) || !(var6 < this.ffPGoCpqBr)) {
            if (!(var6 < this.fqGqwgUOAL) && !(var4 >= this.ffPGoCpqBr)) {
               CksmDKGMlw.mXlDdMTpQA(this.fNUlTnAdPn, var1, var2, var3);
               var3.mqABzJxSmE(Math.min(var4, var3.fciNjYjgmD), Math.max(var6, var3.ffVdekhEPB));
            } else {
               CksmDKGMlw.mXlDdMTpQA(this.fNUlTnAdPn, var1, var2, var3);
            }
         }
      }
   }

   static final class NexwdWiGwm extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR frDHWhEcOb;
      private final double fnluYVuGkJ;
      private final double fwGpTogKLJ;
      private final CsFjBlYQJR fSbmDbmGRi;
      private final CsFjBlYQJR fYFWRzpjnt;

      NexwdWiGwm(CsFjBlYQJR var1, double var2, double var4, CsFjBlYQJR var6, CsFjBlYQJR var7, CsFjBlYQJR var8) {
         super(var8, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var6) || CksmDKGMlw.moyoGdTspd(var7));
         this.frDHWhEcOb = var1;
         this.fnluYVuGkJ = var2;
         this.fwGpTogKLJ = var4;
         this.fSbmDbmGRi = var6;
         this.fYFWRzpjnt = var7;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         double var2 = this.frDHWhEcOb.compute(var1);
         return var2 >= this.fnluYVuGkJ && var2 < this.fwGpTogKLJ ? this.fSbmDbmGRi.compute(var1) : this.fYFWRzpjnt.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.frDHWhEcOb, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         if (var4 >= this.fnluYVuGkJ && var6 < this.fwGpTogKLJ) {
            CksmDKGMlw.mXlDdMTpQA(this.fSbmDbmGRi, var1, var2, var3);
         } else if (!(var6 < this.fnluYVuGkJ) && !(var4 >= this.fwGpTogKLJ)) {
            CksmDKGMlw.mXlDdMTpQA(this.fSbmDbmGRi, var1, var2, var3);
            var4 = var3.fciNjYjgmD;
            var6 = var3.ffVdekhEPB;
            CksmDKGMlw.mXlDdMTpQA(this.fYFWRzpjnt, var1, var2, var3);
            var3.mqABzJxSmE(Math.min(var4, var3.fciNjYjgmD), Math.max(var6, var3.ffVdekhEPB));
         } else {
            CksmDKGMlw.mXlDdMTpQA(this.fYFWRzpjnt, var1, var2, var3);
         }
      }
   }

   abstract static class NidtzvZmJD implements CsFjBlYQJR {
      final boolean refinable;
      int spanX = Integer.MIN_VALUE;
      int spanZ;
      int spanLow;
      int spanHigh;
      double spanMin;
      double spanMax;
      private final double fvtkKdVgtR;
      private final double fDjdWkxZxW;
      private CksmDKGMlw.NIxkHlwUQV fGRypBVtbG;
      private boolean fIExDDusRq = true;

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return this;
      }

      NidtzvZmJD(CsFjBlYQJR var1, boolean var2) {
         this(var1.minValue(), var1.maxValue(), var2);
      }

      NidtzvZmJD(double var1, double var3, boolean var5) {
         this.fvtkKdVgtR = var1;
         this.fDjdWkxZxW = var3;
         this.refinable = var5;
      }

      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         var3.mnzRkGdzXA(this.compute(var1));
      }

      static void setRefining(CsFjBlYQJR var0, boolean var1) {
         if (var0 instanceof CksmDKGMlw.NidtzvZmJD var2) {
            var2.fIExDDusRq = var1;
         }
      }

      final boolean solid(CsFjBlYQJR.NaKyUZJPwa var1) {
         int[] var2 = CksmDKGMlw.fQiygZuEhd;
         if (CksmDKGMlw.fWlnkgnsUt) {
            CksmDKGMlw.fMSvVeZBDc++;
         }

         if (this.refinable && this.fIExDDusRq && var2.length > 0) {
            CksmDKGMlw.NIxkHlwUQV var3 = this.fGRypBVtbG;
            if (var3 == null) {
               var3 = this.fGRypBVtbG = new CksmDKGMlw.NIxkHlwUQV();
            }

            for (int var4 = 0; var4 < var2.length; var4++) {
               this.bound(var1, var4, var3);
               if (CksmDKGMlw.fWlnkgnsUt) {
                  CksmDKGMlw.fkBkTKAFgm++;
               }

               if (var3.fciNjYjgmD > 1.0E-4 || var3.ffVdekhEPB < -1.0E-4) {
                  if (CksmDKGMlw.fWlnkgnsUt) {
                     CksmDKGMlw.fsVBPGwYJB[Math.min(var4, CksmDKGMlw.fsVBPGwYJB.length - 1)]++;
                  }

                  return var3.fciNjYjgmD > 1.0E-4;
               }
            }
         }

         return this.compute(var1) > 0.0;
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         return var1.apply(this);
      }

      @Override
      public double minValue() {
         return this.fvtkKdVgtR;
      }

      @Override
      public double maxValue() {
         return this.fDjdWkxZxW;
      }
   }

   static final class NjDOdHFPGU extends CksmDKGMlw.NYHhIcXFgx {
      NjDOdHFPGU(CsFjBlYQJR var1) {
         super(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         var3.mnzRkGdzXA(this.compute(var1));
      }
   }

   static final class NkoWfJVqeo extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR fQaSIacZHC;
      private final double min;
      private final double max;

      NkoWfJVqeo(CsFjBlYQJR var1, double var2, double var4, CsFjBlYQJR var6) {
         super(var6, CksmDKGMlw.moyoGdTspd(var1));
         this.fQaSIacZHC = var1;
         this.min = var2;
         this.max = var4;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return Mth.clamp(this.fQaSIacZHC.compute(var1), this.min, this.max);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.fQaSIacZHC, var1, var2, var3);
         var3.mqABzJxSmE(Mth.clamp(var3.fciNjYjgmD, this.min, this.max), Mth.clamp(var3.ffVdekhEPB, this.min, this.max));
      }
   }

   static final class NnVNeDNfLs extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR fRLhYjKfGp;
      private final double offset;

      NnVNeDNfLs(CsFjBlYQJR var1, double var2, CsFjBlYQJR var4) {
         super(var4, CksmDKGMlw.moyoGdTspd(var1));
         this.fRLhYjKfGp = var1;
         this.offset = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return (float)this.fRLhYjKfGp.compute(var1) + (float)this.offset;
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.fRLhYjKfGp, var1, var2, var3);
         var3.mqABzJxSmE(var3.fciNjYjgmD + this.offset, var3.ffVdekhEPB + this.offset);
      }
   }

   static final class NnnXurxDdr extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR first;
      private final CsFjBlYQJR fMvZDOOGTD;

      NnnXurxDdr(CsFjBlYQJR var1, CsFjBlYQJR var2, CsFjBlYQJR var3) {
         super(var3, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var2));
         this.first = var1;
         this.fMvZDOOGTD = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.first.compute(var1);
         return var2 == 0.0F ? 0.0 : var2 * (float)this.fMvZDOOGTD.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.first, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         if (var4 == 0.0 && var6 == 0.0) {
            var3.mnzRkGdzXA(0.0);
         } else {
            CksmDKGMlw.mXlDdMTpQA(this.fMvZDOOGTD, var1, var2, var3);
            double var8 = var4 * var3.fciNjYjgmD;
            double var10 = var4 * var3.ffVdekhEPB;
            double var12 = var6 * var3.fciNjYjgmD;
            double var14 = var6 * var3.ffVdekhEPB;
            double var16 = Math.min(Math.min(var8, var10), Math.min(var12, var14));
            double var18 = Math.max(Math.max(var8, var10), Math.max(var12, var14));
            var3.mqABzJxSmE(Double.isNaN(var16) ? Double.NEGATIVE_INFINITY : var16, Double.isNaN(var18) ? Double.POSITIVE_INFINITY : var18);
         }
      }
   }

   static final class NvWDpJIUQH extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR first;
      private final CsFjBlYQJR fLdiNjtAwn;

      NvWDpJIUQH(CsFjBlYQJR var1, CsFjBlYQJR var2, CsFjBlYQJR var3) {
         super(var3, CksmDKGMlw.moyoGdTspd(var1) || CksmDKGMlw.moyoGdTspd(var2));
         this.first = var1;
         this.fLdiNjtAwn = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.first.compute(var1);
         return var2 + (float)this.fLdiNjtAwn.compute(var1);
      }

      @Override
      void bound(CsFjBlYQJR.NaKyUZJPwa var1, int var2, CksmDKGMlw.NIxkHlwUQV var3) {
         CksmDKGMlw.mXlDdMTpQA(this.first, var1, var2, var3);
         double var4 = var3.fciNjYjgmD;
         double var6 = var3.ffVdekhEPB;
         CksmDKGMlw.mXlDdMTpQA(this.fLdiNjtAwn, var1, var2, var3);
         var3.mqABzJxSmE(var4 + var3.fciNjYjgmD, var6 + var3.ffVdekhEPB);
      }
   }

   static final class NvcswlzyJv extends CksmDKGMlw.NidtzvZmJD {
      private final CsFjBlYQJR wrapped;
      private final int fGQEtaCoUc;
      private final int[] fZBIjjOxQt = new int[4];
      private final int[] fYhHaZQiAa = new int[4];
      private final double[] values = new double[4];
      private final boolean[] known = new boolean[4];

      NvcswlzyJv(CsFjBlYQJR var1, int var2) {
         super(var1, false);
         this.wrapped = var1;
         this.fGQEtaCoUc = var2;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockZ();
         int var4 = var2 >> this.fGQEtaCoUc & 1 | (var3 >> this.fGQEtaCoUc & 1) << 1;
         if (this.known[var4] && this.fZBIjjOxQt[var4] == var2 && this.fYhHaZQiAa[var4] == var3) {
            return this.values[var4];
         }

         double var5 = this.wrapped.compute(var1);
         this.fZBIjjOxQt[var4] = var2;
         this.fYhHaZQiAa[var4] = var3;
         this.values[var4] = var5;
         this.known[var4] = true;
         return var5;
      }
   }
}
