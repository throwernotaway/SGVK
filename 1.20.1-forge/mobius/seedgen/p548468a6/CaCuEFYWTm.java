package mobius.seedgen.p548468a6;

import java.util.Arrays;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.Mth;
import net.minecraft.util.CubicSpline.Constant;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunction.ContextProvider;
import net.minecraft.world.level.levelgen.DensityFunction.FunctionContext;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;
import net.minecraft.world.level.levelgen.DensityFunctions.Ap2;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;
import net.minecraft.world.level.levelgen.DensityFunctions.Noise;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline;
import net.minecraft.world.level.levelgen.DensityFunctions.YClampedGradient;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped.Type;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline.Coordinate;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

final class CaCuEFYWTm {
   static int[] fRbcyaJNld = mJNQXwqvOD();
   private static final double fWMUnfhAwT = 1.0E-12;
   static final boolean fqPFpWClkS = Boolean.getBoolean("seedgen.countOctaves");
   static long fIwXRWOLal;
   static long fjewlvmaaJ;
   static long fEzucVQUzm;
   static final long[] frcQzYtFES = new long[8];
   private static final Class<?>[] fgwqcnZPVu = new Class[]{
      CaCuEFYWTm.NCCLXrJMLl.class,
      CndgzUuXgj.NblGgXSoGL.class,
      CaCuEFYWTm.NszobHxZis.class,
      Spline.class,
      CaCuEFYWTm.NcJFfFcyHF.class,
      CaCuEFYWTm.NWGlEoIxrq.class,
      CaCuEFYWTm.NXAdPraPfG.class,
      CaCuEFYWTm.NEkBlSQXDk.class,
      CaCuEFYWTm.NSRnVKhdqP.class,
      CaCuEFYWTm.NNOcKQscFI.class,
      CaCuEFYWTm.NeBFyCVYjk.class,
      CndgzUuXgj.Column2D.class,
      CaCuEFYWTm.NtUJdshDZz.class,
      CaCuEFYWTm.NMVxYGATsO.class,
      CaCuEFYWTm.NSiDhzMunj.class,
      CaCuEFYWTm.NxkFcjMYNK.class,
      CaCuEFYWTm.NHZdKEeSqJ.class,
      CaCuEFYWTm.NcORqhnXNV.class,
      CaCuEFYWTm.NHuwhHCfdY.class,
      YClampedGradient.class,
      Noise.class,
      Ap2.class,
      Mapped.class,
      Clamp.class,
      RangeChoice.class,
      MarkerOrMarked.class,
      BlendDensity.class,
      CndgzUuXgj.NNyUQpJKqX.class
   };
   private static final ClassValue<Integer> fYQRsZNUQe = new ClassValue<Integer>() {
      protected Integer computeValue(Class<?> var1) {
         for (int var2 = 0; var2 < CaCuEFYWTm.fgwqcnZPVu.length; var2++) {
            if (CaCuEFYWTm.fgwqcnZPVu[var2].isAssignableFrom(var1)) {
               return var2;
            }
         }

         return -1;
      }
   };

   static void miQLnASPVC() {
      fIwXRWOLal = 0L;
      fjewlvmaaJ = 0L;
      fEzucVQUzm = 0L;
      Arrays.fill(frcQzYtFES, 0L);
   }

   private static int[] mJNQXwqvOD() {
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

   private CaCuEFYWTm() {
   }

   static boolean solid(DensityFunction var0, FunctionContext var1) {
      return var0 instanceof CaCuEFYWTm.NnjBdkDTyB var2 ? var2.solid(var1) : var0.m_207386_(var1) > 0.0;
   }

   static void mepwFtcdGO(DensityFunction var0, FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
      if (var0 instanceof CaCuEFYWTm.NnjBdkDTyB var4 && var4.refinable) {
         var4.bound(var1, var2, var3);
      } else {
         var3.mDtJiOAlWw(var0.m_207386_(var1));
      }
   }

   static boolean mSApvWoMhf(DensityFunction var0) {
      return var0 instanceof CaCuEFYWTm.NnjBdkDTyB var1 && var1.refinable;
   }

   static void mTpGbqwzgY(DensityFunction var0, int var1, int var2, int var3, int var4, CaCuEFYWTm.NvuBNuPdfe var5, CxOlFdheOc var6) {
      if (var0 instanceof CaCuEFYWTm.NnjBdkDTyB var7) {
         if (var7.spanX == var1 && var7.spanZ == var2 && var7.spanLow == var3 && var7.spanHigh == var4) {
            var5.mUrEvQuoWs(var7.spanMin, var7.spanMax);
         } else {
            mASiivPTQC(var0, var1, var2, var3, var4, var5, var6);
            var7.spanX = var1;
            var7.spanZ = var2;
            var7.spanLow = var3;
            var7.spanHigh = var4;
            var7.spanMin = var5.fmmMRZQDAB;
            var7.spanMax = var5.fZmgTlNBdd;
         }
      } else {
         mASiivPTQC(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   private static void mASiivPTQC(DensityFunction var0, int var1, int var2, int var3, int var4, CaCuEFYWTm.NvuBNuPdfe var5, CxOlFdheOc var6) {
      switch (fYQRsZNUQe.get(var0.getClass())) {
         case 0:
            CaCuEFYWTm.NCCLXrJMLl var38 = (CaCuEFYWTm.NCCLXrJMLl)var0;
            mLyzXDwQoC(var38.cell, var38.fGObkdzkKL, var1, var2, var3, var4, var5, var6);
            break;
         case 1:
            CndgzUuXgj.NblGgXSoGL var37 = (CndgzUuXgj.NblGgXSoGL)var0;
            mLyzXDwQoC(var37, var37.wrapped(), var1, var2, var3, var4, var5, var6);
            break;
         case 2:
            CaCuEFYWTm.NszobHxZis var36 = (CaCuEFYWTm.NszobHxZis)var0;
            var6.set(var1, var3, var2);
            var5.mDtJiOAlWw(var36.m_207386_(var6));
            break;
         case 3:
            Spline var35 = (Spline)var0;
            mLkjfzjQvu(var35.f_211702_(), var1, var2, var3, var4, var5, var6);
            break;
         case 4:
            CaCuEFYWTm.NcJFfFcyHF var34 = (CaCuEFYWTm.NcJFfFcyHF)var0;
            mTpGbqwzgY(var34.first, var1, var2, var3, var4, var5, var6);
            double var45 = var5.fmmMRZQDAB;
            double var52 = var5.fZmgTlNBdd;
            mTpGbqwzgY(var34.fsIdLxjHDH, var1, var2, var3, var4, var5, var6);
            var5.mUrEvQuoWs(var45 + var5.fmmMRZQDAB, var52 + var5.fZmgTlNBdd);
            break;
         case 5:
            CaCuEFYWTm.NWGlEoIxrq var33 = (CaCuEFYWTm.NWGlEoIxrq)var0;
            double var44 = Mth.m_144851_(var3, var33.fCrIWrOAcB, var33.fZdTJMHypP, var33.frIrSaxtqe, var33.feZLaGoWFM);
            double var51 = Mth.m_144851_(var4, var33.fCrIWrOAcB, var33.fZdTJMHypP, var33.frIrSaxtqe, var33.feZLaGoWFM);
            var5.mUrEvQuoWs(Math.min(var44, var51), Math.max(var44, var51));
            break;
         case 6:
            CaCuEFYWTm.NXAdPraPfG var32 = (CaCuEFYWTm.NXAdPraPfG)var0;
            mTpGbqwzgY(var32.first, var1, var2, var3, var4, var5, var6);
            double var43 = var5.fmmMRZQDAB;
            double var50 = var5.fZmgTlNBdd;
            if (var43 == 0.0 && var50 == 0.0) {
               var5.mDtJiOAlWw(0.0);
            } else {
               mTpGbqwzgY(var32.fItTaqyCMG, var1, var2, var3, var4, var5, var6);
               mqivWZYeEV(var43, var50, var5);
            }
            break;
         case 7:
            CaCuEFYWTm.NEkBlSQXDk var31 = (CaCuEFYWTm.NEkBlSQXDk)var0;
            mTpGbqwzgY(var31.first, var1, var2, var3, var4, var5, var6);
            double var42 = var5.fmmMRZQDAB;
            double var49 = var5.fZmgTlNBdd;
            if (!(var49 < var31.fMNqsboQfw)) {
               mTpGbqwzgY(var31.feeKFPfTjG, var1, var2, var3, var4, var5, var6);
               if (var42 >= var31.fMNqsboQfw) {
                  var5.mUrEvQuoWs(Math.min(var42, var5.fmmMRZQDAB), Math.min(var49, var5.fZmgTlNBdd));
               } else {
                  var5.mUrEvQuoWs(Math.min(var42, var5.fmmMRZQDAB), Math.min(var49, Math.max(var31.fMNqsboQfw, var5.fZmgTlNBdd)));
               }
            }
            break;
         case 8:
            CaCuEFYWTm.NSRnVKhdqP var30 = (CaCuEFYWTm.NSRnVKhdqP)var0;
            mTpGbqwzgY(var30.first, var1, var2, var3, var4, var5, var6);
            double var41 = var5.fmmMRZQDAB;
            double var48 = var5.fZmgTlNBdd;
            if (!(var41 > var30.fZvogyEWHN)) {
               mTpGbqwzgY(var30.fpNEbJbvmR, var1, var2, var3, var4, var5, var6);
               if (var48 <= var30.fZvogyEWHN) {
                  var5.mUrEvQuoWs(Math.max(var41, var5.fmmMRZQDAB), Math.max(var48, var5.fZmgTlNBdd));
               } else {
                  var5.mUrEvQuoWs(Math.max(var41, Math.min(var30.fZvogyEWHN, var5.fmmMRZQDAB)), Math.max(var48, var5.fZmgTlNBdd));
               }
            }
            break;
         case 9:
            CaCuEFYWTm.NNOcKQscFI var29 = (CaCuEFYWTm.NNOcKQscFI)var0;
            mTpGbqwzgY(var29.fTFpcXhlKB, var1, var2, var3, var4, var5, var6);
            var5.mUrEvQuoWs(var5.fmmMRZQDAB + var29.offset, var5.fZmgTlNBdd + var29.offset);
            break;
         case 10:
            CaCuEFYWTm.NeBFyCVYjk var28 = (CaCuEFYWTm.NeBFyCVYjk)var0;
            mTpGbqwzgY(var28.fkFFCAMtaI, var1, var2, var3, var4, var5, var6);
            double var40 = var5.fmmMRZQDAB * var28.fFolAzzkLd;
            double var47 = var5.fZmgTlNBdd * var28.fFolAzzkLd;
            var5.mUrEvQuoWs(Math.min(var40, var47), Math.max(var40, var47));
            break;
         case 11:
            CndgzUuXgj.Column2D var27 = (CndgzUuXgj.Column2D)var0;
            var6.set(var1, var3, var2);
            var5.mDtJiOAlWw(var27.m_207386_(var6));
            break;
         case 12:
            CaCuEFYWTm.NtUJdshDZz var26 = (CaCuEFYWTm.NtUJdshDZz)var0;
            var5.mDtJiOAlWw(var26.value);
            break;
         case 13:
            CaCuEFYWTm.NMVxYGATsO var25 = (CaCuEFYWTm.NMVxYGATsO)var0;
            mTpGbqwzgY(var25.fQRiyFsdUF, var1, var2, var3, var4, var5, var6);
            var5.mUrEvQuoWs(Mth.m_14008_(var5.fmmMRZQDAB, var25.min, var25.max), Mth.m_14008_(var5.fZmgTlNBdd, var25.min, var25.max));
            break;
         case 14:
            CaCuEFYWTm.NSiDhzMunj var24 = (CaCuEFYWTm.NSiDhzMunj)var0;
            mTpGbqwzgY(var24.fHuQFnwoHk, var1, var2, var3, var4, var5, var6);
            mkyaeNLYnV(var24.type, var5);
            break;
         case 15:
            CaCuEFYWTm.NxkFcjMYNK var23 = (CaCuEFYWTm.NxkFcjMYNK)var0;
            mTpGbqwzgY(var23.fjbwiahOhP, var1, var2, var3, var4, var5, var6);
            mcPkfpBLhT(
               var5.fmmMRZQDAB,
               var5.fZmgTlNBdd,
               var23.fxzcwDSLNy,
               var23.fbyMEGCney,
               var23.fQcliIHjHD,
               var23.fhMfIsbKDW,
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
            CaCuEFYWTm.NHZdKEeSqJ var22 = (CaCuEFYWTm.NHZdKEeSqJ)var0;
            mTpGbqwzgY(var22.fTWEPnnOHe, var1, var2, var3, var4, var5, var6);
            mcPkfpBLhT(var5.fmmMRZQDAB, var5.fZmgTlNBdd, var22.fjJPJzDFai, var22.fEofKPAjKF, null, var22.fuXcjyiuad, true, var1, var2, var3, var4, var5, var6);
            break;
         case 17:
            CaCuEFYWTm.NcORqhnXNV var21 = (CaCuEFYWTm.NcORqhnXNV)var0;
            mTpGbqwzgY(var21.wrapped, var1, var2, var3, var4, var5, var6);
            break;
         case 18:
            CaCuEFYWTm.NHuwhHCfdY var20 = (CaCuEFYWTm.NHuwhHCfdY)var0;
            mTpGbqwzgY(var20.fiuyGGptao, var1, var2, var3, var4, var5, var6);
            break;
         case 19:
            YClampedGradient var19 = (YClampedGradient)var0;
            double var39 = Mth.m_144851_(var3, var19.f_208481_(), var19.f_208482_(), var19.f_208483_(), var19.f_208484_());
            double var46 = Mth.m_144851_(var4, var19.f_208481_(), var19.f_208482_(), var19.f_208483_(), var19.f_208484_());
            var5.mUrEvQuoWs(Math.min(var39, var46), Math.max(var39, var46));
            break;
         case 20:
            Noise var18 = (Noise)var0;
            if (var18.f_208789_() != 0.0) {
               var5.mUrEvQuoWs(var0.m_207402_(), var0.m_207401_());
               return;
            }

            var6.set(var1, var3, var2);
            var5.mDtJiOAlWw(var18.m_207386_(var6));
            break;
         case 21:
            Ap2 var17 = (Ap2)var0;
            mTpGbqwzgY(var17.m_207185_(), var1, var2, var3, var4, var5, var6);
            double var8 = var5.fmmMRZQDAB;
            double var10 = var5.fZmgTlNBdd;
            mTpGbqwzgY(var17.m_207190_(), var1, var2, var3, var4, var5, var6);
            switch (var17.m_207119_()) {
               case ADD:
                  var5.mUrEvQuoWs(var8 + var5.fmmMRZQDAB, var10 + var5.fZmgTlNBdd);
                  return;
               case MUL:
                  mqivWZYeEV(var8, var10, var5);
                  return;
               case MIN:
                  var5.mUrEvQuoWs(Math.min(var8, var5.fmmMRZQDAB), Math.min(var10, var5.fZmgTlNBdd));
                  return;
               case MAX:
                  var5.mUrEvQuoWs(Math.max(var8, var5.fmmMRZQDAB), Math.max(var10, var5.fZmgTlNBdd));
                  return;
               default:
                  return;
            }
         case 22:
            Mapped var16 = (Mapped)var0;
            mTpGbqwzgY(var16.m_207305_(), var1, var2, var3, var4, var5, var6);
            mkyaeNLYnV(var16.f_208654_(), var5);
            break;
         case 23:
            Clamp var15 = (Clamp)var0;
            mTpGbqwzgY(var15.m_207305_(), var1, var2, var3, var4, var5, var6);
            var5.mUrEvQuoWs(
               Mth.m_14008_(var5.fmmMRZQDAB, var15.m_207402_(), var15.m_207401_()), Mth.m_14008_(var5.fZmgTlNBdd, var15.m_207402_(), var15.m_207401_())
            );
            break;
         case 24:
            RangeChoice var14 = (RangeChoice)var0;
            mTpGbqwzgY(var14.f_208823_(), var1, var2, var3, var4, var5, var6);
            mcPkfpBLhT(
               var5.fmmMRZQDAB,
               var5.fZmgTlNBdd,
               var14.f_208824_(),
               var14.f_208825_(),
               var14.f_208826_(),
               var14.f_208827_(),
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
            MarkerOrMarked var13 = (MarkerOrMarked)var0;
            mTpGbqwzgY(var13.m_207056_(), var1, var2, var3, var4, var5, var6);
            break;
         case 26:
            BlendDensity var12 = (BlendDensity)var0;
            mTpGbqwzgY(var12.m_207189_(), var1, var2, var3, var4, var5, var6);
            break;
         case 27:
            CndgzUuXgj.NNyUQpJKqX var7 = (CndgzUuXgj.NNyUQpJKqX)var0;
            mTpGbqwzgY(var7.wrapped(), var1, var2, var3, var4, var5, var6);
            break;
         default:
            var5.mUrEvQuoWs(var0.m_207402_(), var0.m_207401_());
      }
   }

   private static void mqivWZYeEV(double var0, double var2, CaCuEFYWTm.NvuBNuPdfe var4) {
      double var5 = var0 * var4.fmmMRZQDAB;
      double var7 = var0 * var4.fZmgTlNBdd;
      double var9 = var2 * var4.fmmMRZQDAB;
      double var11 = var2 * var4.fZmgTlNBdd;
      double var13 = Math.min(Math.min(var5, var7), Math.min(var9, var11));
      double var15 = Math.max(Math.max(var5, var7), Math.max(var9, var11));
      var4.mUrEvQuoWs(Double.isNaN(var13) ? Double.NEGATIVE_INFINITY : var13, Double.isNaN(var15) ? Double.POSITIVE_INFINITY : var15);
   }

   private static void mkyaeNLYnV(Type var0, CaCuEFYWTm.NvuBNuPdfe var1) {
      double var2 = var1.fmmMRZQDAB;
      double var4 = var1.fZmgTlNBdd;
      switch (var0) {
         case ABS:
            var1.mUrEvQuoWs(var2 >= 0.0 ? var2 : (var4 <= 0.0 ? -var4 : 0.0), Math.max(Math.abs(var2), Math.abs(var4)));
            break;
         case SQUARE:
            var1.mUrEvQuoWs(var2 >= 0.0 ? var2 * var2 : (var4 <= 0.0 ? var4 * var4 : 0.0), Math.max(var2 * var2, var4 * var4));
            break;
         case CUBE:
            var1.mUrEvQuoWs(var2 * var2 * var2, var4 * var4 * var4);
            break;
         case HALF_NEGATIVE:
            var1.mUrEvQuoWs(var2 > 0.0 ? var2 : var2 * 0.5, var4 > 0.0 ? var4 : var4 * 0.5);
            break;
         case QUARTER_NEGATIVE:
            var1.mUrEvQuoWs(var2 > 0.0 ? var2 : var2 * 0.25, var4 > 0.0 ? var4 : var4 * 0.25);
            break;
         case SQUEEZE:
            var1.mUrEvQuoWs(mKrSPJngFp(var2), mKrSPJngFp(var4));
            break;
         default:
            var1.mUrEvQuoWs(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
      }
   }

   private static double mKrSPJngFp(double var0) {
      double var2 = Mth.m_14008_(var0, -1.0, 1.0);
      return var2 / 2.0 - var2 * var2 * var2 / 24.0;
   }

   private static void mcPkfpBLhT(
      double var0,
      double var2,
      double var4,
      double var6,
      DensityFunction var8,
      DensityFunction var9,
      boolean var10,
      int var11,
      int var12,
      int var13,
      int var14,
      CaCuEFYWTm.NvuBNuPdfe var15,
      CxOlFdheOc var16
   ) {
      boolean var17 = var0 >= var4 && var2 < var6;
      boolean var18 = var2 < var4 || var0 >= var6;
      if (var17) {
         if (var10) {
            var15.mUrEvQuoWs(var0, var2);
         } else {
            mTpGbqwzgY(var8, var11, var12, var13, var14, var15, var16);
         }
      } else if (var18) {
         mTpGbqwzgY(var9, var11, var12, var13, var14, var15, var16);
      } else {
         double var19 = var0;
         double var21 = var2;
         if (!var10) {
            mTpGbqwzgY(var8, var11, var12, var13, var14, var15, var16);
            var19 = var15.fmmMRZQDAB;
            var21 = var15.fZmgTlNBdd;
         }

         mTpGbqwzgY(var9, var11, var12, var13, var14, var15, var16);
         var15.mUrEvQuoWs(Math.min(var19, var15.fmmMRZQDAB), Math.max(var21, var15.fZmgTlNBdd));
      }
   }

   private static void mLyzXDwQoC(
      CndgzUuXgj.NblGgXSoGL var0, DensityFunction var1, int var2, int var3, int var4, int var5, CaCuEFYWTm.NvuBNuPdfe var6, CxOlFdheOc var7
   ) {
      if (!var0.interpolating()) {
         mTpGbqwzgY(var1, var2, var3, var4, var5, var6, var7);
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
               mTpGbqwzgY(var1, var18, var19, var12, var13, var6, var7);
               var14 = Math.min(var14, var6.fmmMRZQDAB);
               var16 = Math.max(var16, var6.fZmgTlNBdd);
            }
         }

         var6.mUrEvQuoWs(var14, var16);
      }
   }

   private static void mLkjfzjQvu(CubicSpline<?, ?> var0, int var1, int var2, int var3, int var4, CaCuEFYWTm.NvuBNuPdfe var5, CxOlFdheOc var6) {
      if (var0 instanceof Constant var47) {
         var5.mDtJiOAlWw(var47.f_184308_());
      } else if (var0 instanceof Multipoint var7 && var7.f_184319_() instanceof Coordinate var8) {
         mTpGbqwzgY((DensityFunction)var8.f_224122_().m_203334_(), var1, var2, var3, var4, var5, var6);
         double var48 = (float)var5.fmmMRZQDAB;
         double var11 = (float)var5.fZmgTlNBdd;
         float[] var13 = var7.f_184320_();
         float[] var14 = var7.f_184322_();
         int var15 = var13.length - 1;
         int var16 = var48 < var13[0] ? 0 : Math.max(0, mzFVWSFkPU(var13, var48));
         int var17 = var11 >= var13[var15] ? var15 : Math.min(var15, mzFVWSFkPU(var13, var11) + 1);
         double[] var18 = new double[var17 - var16 + 1];
         double[] var19 = new double[var17 - var16 + 1];

         for (int var20 = var16; var20 <= var17; var20++) {
            mLkjfzjQvu((CubicSpline<?, ?>)var7.f_184321_().get(var20), var1, var2, var3, var4, var5, var6);
            var18[var20 - var16] = var5.fmmMRZQDAB;
            var19[var20 - var16] = var5.fZmgTlNBdd;
         }

         double var49 = Double.POSITIVE_INFINITY;
         double var22 = Double.NEGATIVE_INFINITY;
         double var24 = 1.0;
         if (var48 < var13[0]) {
            var5.mUrEvQuoWs(var18[0], var19[0]);
            double var26 = var14[0];
            double var28 = var26 * (var48 - var13[0]);
            double var30 = var26 * (Math.min(var11, var13[0]) - var13[0]);
            var49 = Math.min(var49, var5.fmmMRZQDAB + Math.min(var28, var30));
            var22 = Math.max(var22, var5.fZmgTlNBdd + Math.max(var28, var30));
            var24 += Math.abs(var5.fmmMRZQDAB) + Math.abs(var5.fZmgTlNBdd) + Math.abs(var28) + Math.abs(var30);
         }

         if (var11 >= var13[var15]) {
            var5.mUrEvQuoWs(var18[var15 - var16], var19[var15 - var16]);
            double var50 = var14[var15];
            double var53 = var50 * (Math.max(var48, var13[var15]) - var13[var15]);
            double var54 = var50 * (var11 - var13[var15]);
            var49 = Math.min(var49, var5.fmmMRZQDAB + Math.min(var53, var54));
            var22 = Math.max(var22, var5.fZmgTlNBdd + Math.max(var53, var54));
            var24 += Math.abs(var5.fmmMRZQDAB) + Math.abs(var5.fZmgTlNBdd) + Math.abs(var53) + Math.abs(var54);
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
               var49 = Math.min(var49, memQFcgGOR(var35, var39, var43, var45, var31, var33, false));
               var22 = Math.max(var22, memQFcgGOR(var37, var41, var43, var45, var31, var33, true));
               var24 += Math.abs(var35) + Math.abs(var37) + Math.abs(var39) + Math.abs(var41) + Math.abs(var43) + Math.abs(var45);
            }
         }

         double var52 = 1.0E-5 * var24;
         var5.mUrEvQuoWs(var49 - var52, var22 + var52);
      } else {
         var5.mUrEvQuoWs(var0.m_213850_(), var0.m_213849_());
      }
   }

   private static int mzFVWSFkPU(float[] var0, double var1) {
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

   private static double memQFcgGOR(double var0, double var2, double var4, double var6, double var8, double var10, boolean var12) {
      double var13 = 2.0 * var0 - 2.0 * var2 + var4 - var6;
      double var15 = -3.0 * var0 + 3.0 * var2 - 2.0 * var4 + var6;
      double var17 = var4;
      double var19 = var12
         ? Math.max(mWwPTKoWGc(var13, var15, var17, var0, var8), mWwPTKoWGc(var13, var15, var17, var0, var10))
         : Math.min(mWwPTKoWGc(var13, var15, var17, var0, var8), mWwPTKoWGc(var13, var15, var17, var0, var10));
      double var21 = 3.0 * var13;
      double var23 = 2.0 * var15;
      if (Math.abs(var21) < 1.0E-12) {
         if (Math.abs(var23) > 1.0E-12) {
            double var25 = -var17 / var23;
            if (var25 > var8 && var25 < var10) {
               var19 = var12 ? Math.max(var19, mWwPTKoWGc(var13, var15, var17, var0, var25)) : Math.min(var19, mWwPTKoWGc(var13, var15, var17, var0, var25));
            }
         }
      } else {
         double var34 = var23 * var23 - 4.0 * var21 * var17;
         if (var34 >= 0.0) {
            double var27 = Math.sqrt(var34);

            for (double var32 : new double[]{(-var23 - var27) / (2.0 * var21), (-var23 + var27) / (2.0 * var21)}) {
               if (var32 > var8 && var32 < var10) {
                  var19 = var12 ? Math.max(var19, mWwPTKoWGc(var13, var15, var17, var0, var32)) : Math.min(var19, mWwPTKoWGc(var13, var15, var17, var0, var32));
               }
            }
         }
      }

      return var19;
   }

   private static double mWwPTKoWGc(double var0, double var2, double var4, double var6, double var8) {
      return ((var0 * var8 + var2) * var8 + var4) * var8 + var6;
   }

   static final class NAUeUxhrWf extends CaCuEFYWTm.NcORqhnXNV {
      NAUeUxhrWf(DensityFunction var1) {
         super(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         var3.mDtJiOAlWw(this.m_207386_(var1));
      }
   }

   static final class NCCLXrJMLl extends CaCuEFYWTm.NnjBdkDTyB {
      private final CndgzUuXgj.NblGgXSoGL cell;
      private final DensityFunction fGObkdzkKL;

      NCCLXrJMLl(CndgzUuXgj.NblGgXSoGL var1, DensityFunction var2) {
         super(var1, CaCuEFYWTm.mSApvWoMhf(var2));
         this.cell = var1;
         this.fGObkdzkKL = var2;
      }

      public double m_207386_(FunctionContext var1) {
         return this.cell.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         if (this.cell.interpolating()) {
            var3.mDtJiOAlWw(this.cell.m_207386_(var1));
         } else {
            CaCuEFYWTm.mepwFtcdGO(this.fGObkdzkKL, var1, var2, var3);
         }
      }
   }

   static final class NDMAnwfcjn extends CaCuEFYWTm.NnjBdkDTyB {
      private static final int friFMWJgdd = 16;
      private static final int fEfTcHOXQf = 8;
      private static final double fHJOLMaMOv = 2.001;
      private static final double fVEAcdRyvQ = 1.0E-12;
      private static final double fXqUEXrxqa = 65536.0;
      private final ImprovedNoise[] main = new ImprovedNoise[8];
      private final ImprovedNoise[] fOhdiBcAFb = new ImprovedNoise[16];
      private final ImprovedNoise[] fVOQOddnDC = new ImprovedNoise[16];
      private final double fWvmkwRZFp;
      private final double fKALzUwyec;
      private final double fcpVrmKeOF;
      private final double fYCTnSiyBL;
      private final double fauJtbzgeg;
      private final double[] fdpEjdzMmH = new double[16];
      private final double[] frNcDMNlSw = new double[16];
      private int fWgpdyjWMb;
      private int fuceSdRZYE;
      private int ftPimYyidY;
      private boolean fyDDAvEICD;
      private double x;
      private double y;
      private double z;
      private double fwHwqTJyjB;
      private double fdOqydYnvP;
      private boolean fVZosgdPTE;
      private boolean fZOLxDnoCx;
      private int frcoyRzDfa = 16;

      private NDMAnwfcjn(BlendedNoise var1) {
         super(var1, true);

         for (int var2 = 0; var2 < 8; var2++) {
            this.main[var2] = var1.f_164290_.m_75424_(var2);
         }

         for (int var3 = 0; var3 < 16; var3++) {
            this.fOhdiBcAFb[var3] = var1.f_164288_.m_75424_(var3);
            this.fVOQOddnDC[var3] = var1.f_164289_.m_75424_(var3);
         }

         this.fWvmkwRZFp = var1.f_230456_;
         this.fKALzUwyec = var1.f_230457_;
         this.fcpVrmKeOF = var1.f_230458_;
         this.fYCTnSiyBL = var1.f_230459_;
         this.fauJtbzgeg = var1.f_230460_;
      }

      static CaCuEFYWTm.NDMAnwfcjn of(BlendedNoise var0) {
         try {
            return new CaCuEFYWTm.NDMAnwfcjn(var0);
         } catch (RuntimeException var2) {
            return null;
         }
      }

      public double m_207386_(FunctionContext var1) {
         this.mOKJDmMIHS(var1);
         this.mXYBAlhuQK(0);
         double var2 = 0.0;
         double var4 = 0.0;

         for (int var6 = 0; var6 < 16; var6++) {
            var2 += this.fdpEjdzMmH[var6];
            var4 += this.frNcDMNlSw[var6];
         }

         return Mth.m_14085_(var2 / 512.0, var4 / 512.0, this.fdOqydYnvP) / 128.0;
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         this.mOKJDmMIHS(var1);
         int[] var4 = CaCuEFYWTm.fRbcyaJNld;
         int var5 = var2 < var4.length ? Math.max(0, 16 - var4[var2]) : 0;
         this.mXYBAlhuQK(var5);
         double var6 = 0.0;
         double var8 = 0.0;

         for (int var10 = var5; var10 < 16; var10++) {
            var6 += this.fdpEjdzMmH[var10];
            var8 += this.frNcDMNlSw[var10];
         }

         double var14 = this.fVZosgdPTE ? var8 : (this.fZOLxDnoCx ? var6 : var6 + this.fdOqydYnvP * (var8 - var6));
         double var12 = 2.001 * ((1L << var5) - 1L);
         var3.mUrEvQuoWs((var14 - var12) / 65536.0 - 1.0E-12, (var14 + var12) / 65536.0 + 1.0E-12);
      }

      private void mOKJDmMIHS(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         if (!this.fyDDAvEICD || var2 != this.fWgpdyjWMb || var3 != this.fuceSdRZYE || var4 != this.ftPimYyidY) {
            this.fWgpdyjWMb = var2;
            this.fuceSdRZYE = var3;
            this.ftPimYyidY = var4;
            this.fyDDAvEICD = true;
            this.frcoyRzDfa = 16;
            if (CaCuEFYWTm.fqPFpWClkS) {
               CaCuEFYWTm.fjewlvmaaJ += 8L;
            }

            this.x = var2 * this.fWvmkwRZFp;
            this.y = var3 * this.fKALzUwyec;
            this.z = var4 * this.fWvmkwRZFp;
            this.fwHwqTJyjB = this.fKALzUwyec * this.fauJtbzgeg;
            double var5 = this.x / this.fcpVrmKeOF;
            double var7 = this.y / this.fYCTnSiyBL;
            double var9 = this.z / this.fcpVrmKeOF;
            double var11 = this.fwHwqTJyjB / this.fYCTnSiyBL;
            double var13 = 0.0;
            double var15 = 1.0;

            for (int var17 = 0; var17 < 8; var17++) {
               ImprovedNoise var18 = this.main[var17];
               if (var18 != null) {
                  var13 += var18.m_75327_(
                        PerlinNoise.m_75406_(var5 * var15), PerlinNoise.m_75406_(var7 * var15), PerlinNoise.m_75406_(var9 * var15), var11 * var15, var7 * var15
                     )
                     / var15;
               }

               var15 /= 2.0;
            }

            this.fdOqydYnvP = (var13 / 10.0 + 1.0) / 2.0;
            this.fVZosgdPTE = this.fdOqydYnvP >= 1.0;
            this.fZOLxDnoCx = this.fdOqydYnvP <= 0.0;
         }
      }

      private void mXYBAlhuQK(int var1) {
         if (CaCuEFYWTm.fqPFpWClkS && this.frcoyRzDfa > var1) {
            CaCuEFYWTm.fjewlvmaaJ = CaCuEFYWTm.fjewlvmaaJ + (this.frcoyRzDfa - var1);
         }

         for (int var2 = this.frcoyRzDfa - 1; var2 >= var1; var2--) {
            double var3 = Math.scalb(1.0, -var2);
            double var5 = PerlinNoise.m_75406_(this.x * var3);
            double var7 = PerlinNoise.m_75406_(this.y * var3);
            double var9 = PerlinNoise.m_75406_(this.z * var3);
            double var11 = this.fwHwqTJyjB * var3;
            double var13 = this.y * var3;
            double var15 = 0.0;
            double var17 = 0.0;
            if (!this.fVZosgdPTE) {
               ImprovedNoise var19 = this.fOhdiBcAFb[var2];
               if (var19 != null) {
                  var15 = var19.m_75327_(var5, var7, var9, var11, var13) / var3;
               }
            }

            if (!this.fZOLxDnoCx) {
               ImprovedNoise var20 = this.fVOQOddnDC[var2];
               if (var20 != null) {
                  var17 = var20.m_75327_(var5, var7, var9, var11, var13) / var3;
               }
            }

            this.fdpEjdzMmH[var2] = var15;
            this.frNcDMNlSw[var2] = var17;
         }

         this.frcoyRzDfa = Math.min(this.frcoyRzDfa, var1);
      }
   }

   static final class NEkBlSQXDk extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction first;
      private final DensityFunction feeKFPfTjG;
      private final double fMNqsboQfw;

      NEkBlSQXDk(DensityFunction var1, DensityFunction var2, double var3, DensityFunction var5) {
         super(var5, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var2));
         this.first = var1;
         this.feeKFPfTjG = var2;
         this.fMNqsboQfw = var3;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.first.m_207386_(var1);
         return var2 < this.fMNqsboQfw ? var2 : Math.min(var2, this.feeKFPfTjG.m_207386_(var1));
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.first, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         if (!(var6 < this.fMNqsboQfw)) {
            CaCuEFYWTm.mepwFtcdGO(this.feeKFPfTjG, var1, var2, var3);
            if (var4 >= this.fMNqsboQfw) {
               var3.mUrEvQuoWs(Math.min(var4, var3.fmmMRZQDAB), Math.min(var6, var3.fZmgTlNBdd));
            } else {
               var3.mUrEvQuoWs(Math.min(var4, var3.fmmMRZQDAB), Math.min(var6, Math.max(this.fMNqsboQfw, var3.fZmgTlNBdd)));
            }
         }
      }
   }

   static final class NHZdKEeSqJ extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction fTWEPnnOHe;
      private final double fjJPJzDFai;
      private final double fEofKPAjKF;
      private final DensityFunction fuXcjyiuad;

      NHZdKEeSqJ(DensityFunction var1, double var2, double var4, DensityFunction var6, DensityFunction var7) {
         super(var7, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var6));
         this.fTWEPnnOHe = var1;
         this.fjJPJzDFai = var2;
         this.fEofKPAjKF = var4;
         this.fuXcjyiuad = var6;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.fTWEPnnOHe.m_207386_(var1);
         return var2 >= this.fjJPJzDFai && var2 < this.fEofKPAjKF ? var2 : this.fuXcjyiuad.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fTWEPnnOHe, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         if (!(var4 >= this.fjJPJzDFai) || !(var6 < this.fEofKPAjKF)) {
            if (!(var6 < this.fjJPJzDFai) && !(var4 >= this.fEofKPAjKF)) {
               CaCuEFYWTm.mepwFtcdGO(this.fuXcjyiuad, var1, var2, var3);
               var3.mUrEvQuoWs(Math.min(var4, var3.fmmMRZQDAB), Math.max(var6, var3.fZmgTlNBdd));
            } else {
               CaCuEFYWTm.mepwFtcdGO(this.fuXcjyiuad, var1, var2, var3);
            }
         }
      }
   }

   static final class NHuwhHCfdY extends CaCuEFYWTm.NnjBdkDTyB {
      private final CndgzUuXgj.NVMTDvhVEO fYIKAvGXKW;
      private final DensityFunction fiuyGGptao;

      NHuwhHCfdY(CndgzUuXgj.NVMTDvhVEO var1, DensityFunction var2) {
         super(var1, CaCuEFYWTm.mSApvWoMhf(var2));
         this.fYIKAvGXKW = var1;
         this.fiuyGGptao = var2;
      }

      public double m_207386_(FunctionContext var1) {
         return this.fYIKAvGXKW.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         double var4 = this.fYIKAvGXKW.knownValue(var1);
         if (Double.isNaN(var4)) {
            CaCuEFYWTm.mepwFtcdGO(this.fiuyGGptao, var1, var2, var3);
         } else {
            var3.mDtJiOAlWw(var4);
         }
      }
   }

   static final class NMVxYGATsO extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction fQRiyFsdUF;
      private final double min;
      private final double max;

      NMVxYGATsO(DensityFunction var1, double var2, double var4, DensityFunction var6) {
         super(var6, CaCuEFYWTm.mSApvWoMhf(var1));
         this.fQRiyFsdUF = var1;
         this.min = var2;
         this.max = var4;
      }

      public double m_207386_(FunctionContext var1) {
         return Mth.m_14008_(this.fQRiyFsdUF.m_207386_(var1), this.min, this.max);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fQRiyFsdUF, var1, var2, var3);
         var3.mUrEvQuoWs(Mth.m_14008_(var3.fmmMRZQDAB, this.min, this.max), Mth.m_14008_(var3.fZmgTlNBdd, this.min, this.max));
      }
   }

   static final class NNOcKQscFI extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction fTFpcXhlKB;
      private final double offset;

      NNOcKQscFI(DensityFunction var1, double var2, DensityFunction var4) {
         super(var4, CaCuEFYWTm.mSApvWoMhf(var1));
         this.fTFpcXhlKB = var1;
         this.offset = var2;
      }

      public double m_207386_(FunctionContext var1) {
         return this.fTFpcXhlKB.m_207386_(var1) + this.offset;
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fTFpcXhlKB, var1, var2, var3);
         var3.mUrEvQuoWs(var3.fmmMRZQDAB + this.offset, var3.fZmgTlNBdd + this.offset);
      }
   }

   static final class NSRnVKhdqP extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction first;
      private final DensityFunction fpNEbJbvmR;
      private final double fZvogyEWHN;

      NSRnVKhdqP(DensityFunction var1, DensityFunction var2, double var3, DensityFunction var5) {
         super(var5, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var2));
         this.first = var1;
         this.fpNEbJbvmR = var2;
         this.fZvogyEWHN = var3;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.first.m_207386_(var1);
         return var2 > this.fZvogyEWHN ? var2 : Math.max(var2, this.fpNEbJbvmR.m_207386_(var1));
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.first, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         if (!(var4 > this.fZvogyEWHN)) {
            CaCuEFYWTm.mepwFtcdGO(this.fpNEbJbvmR, var1, var2, var3);
            if (var6 <= this.fZvogyEWHN) {
               var3.mUrEvQuoWs(Math.max(var4, var3.fmmMRZQDAB), Math.max(var6, var3.fZmgTlNBdd));
            } else {
               var3.mUrEvQuoWs(Math.max(var4, Math.min(this.fZvogyEWHN, var3.fmmMRZQDAB)), Math.max(var6, var3.fZmgTlNBdd));
            }
         }
      }
   }

   static final class NSiDhzMunj extends CaCuEFYWTm.NnjBdkDTyB {
      private final Type type;
      private final DensityFunction fHuQFnwoHk;

      NSiDhzMunj(Type var1, DensityFunction var2, DensityFunction var3) {
         super(var3, CaCuEFYWTm.mSApvWoMhf(var2));
         this.type = var1;
         this.fHuQFnwoHk = var2;
      }

      public double m_207386_(FunctionContext var1) {
         return this.mMmVKLwmfZ(this.fHuQFnwoHk.m_207386_(var1));
      }

      private double mMmVKLwmfZ(double var1) {
         return switch (this.type) {
            case ABS -> Math.abs(var1);
            case SQUARE -> var1 * var1;
            case CUBE -> var1 * var1 * var1;
            case HALF_NEGATIVE -> var1 > 0.0 ? var1 : var1 * 0.5;
            case QUARTER_NEGATIVE -> var1 > 0.0 ? var1 : var1 * 0.25;
            case SQUEEZE -> {
               double var3 = Mth.m_14008_(var1, -1.0, 1.0);
               yield var3 / 2.0 - var3 * var3 * var3 / 24.0;
            }
            default -> throw new IllegalStateException();
         };
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fHuQFnwoHk, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         switch (this.type) {
            case ABS:
            case SQUARE:
               if (var4 >= 0.0) {
                  var3.mUrEvQuoWs(this.mMmVKLwmfZ(var4), this.mMmVKLwmfZ(var6));
               } else if (var6 <= 0.0) {
                  var3.mUrEvQuoWs(this.mMmVKLwmfZ(var6), this.mMmVKLwmfZ(var4));
               } else {
                  var3.mUrEvQuoWs(0.0, Math.max(this.mMmVKLwmfZ(var4), this.mMmVKLwmfZ(var6)));
               }
               break;
            default:
               var3.mUrEvQuoWs(this.mMmVKLwmfZ(var4), this.mMmVKLwmfZ(var6));
         }
      }
   }

   static final class NWGlEoIxrq extends CaCuEFYWTm.NnjBdkDTyB {
      private final double fCrIWrOAcB;
      private final double fZdTJMHypP;
      private final double frIrSaxtqe;
      private final double feZLaGoWFM;

      NWGlEoIxrq(YClampedGradient var1) {
         super(var1, false);
         this.fCrIWrOAcB = var1.f_208481_();
         this.fZdTJMHypP = var1.f_208482_();
         this.frIrSaxtqe = var1.f_208483_();
         this.feZLaGoWFM = var1.f_208484_();
      }

      public double m_207386_(FunctionContext var1) {
         return Mth.m_144851_(var1.m_207114_(), this.fCrIWrOAcB, this.fZdTJMHypP, this.frIrSaxtqe, this.feZLaGoWFM);
      }
   }

   static final class NXAdPraPfG extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction first;
      private final DensityFunction fItTaqyCMG;

      NXAdPraPfG(DensityFunction var1, DensityFunction var2, DensityFunction var3) {
         super(var3, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var2));
         this.first = var1;
         this.fItTaqyCMG = var2;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.first.m_207386_(var1);
         return var2 == 0.0 ? 0.0 : var2 * this.fItTaqyCMG.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.first, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         if (var4 == 0.0 && var6 == 0.0) {
            var3.mDtJiOAlWw(0.0);
         } else {
            CaCuEFYWTm.mepwFtcdGO(this.fItTaqyCMG, var1, var2, var3);
            double var8 = var4 * var3.fmmMRZQDAB;
            double var10 = var4 * var3.fZmgTlNBdd;
            double var12 = var6 * var3.fmmMRZQDAB;
            double var14 = var6 * var3.fZmgTlNBdd;
            double var16 = Math.min(Math.min(var8, var10), Math.min(var12, var14));
            double var18 = Math.max(Math.max(var8, var10), Math.max(var12, var14));
            var3.mUrEvQuoWs(Double.isNaN(var16) ? Double.NEGATIVE_INFINITY : var16, Double.isNaN(var18) ? Double.POSITIVE_INFINITY : var18);
         }
      }
   }

   static final class NcJFfFcyHF extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction first;
      private final DensityFunction fsIdLxjHDH;

      NcJFfFcyHF(DensityFunction var1, DensityFunction var2, DensityFunction var3) {
         super(var3, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var2));
         this.first = var1;
         this.fsIdLxjHDH = var2;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.first.m_207386_(var1);
         return var2 + this.fsIdLxjHDH.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.first, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         CaCuEFYWTm.mepwFtcdGO(this.fsIdLxjHDH, var1, var2, var3);
         var3.mUrEvQuoWs(var4 + var3.fmmMRZQDAB, var6 + var3.fZmgTlNBdd);
      }
   }

   static class NcORqhnXNV extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction wrapped;
      private int fYkDxICGTt;
      private int fNtIPKTUYf;
      private int fbcpocHMgD;
      private double fbEHvyOjmW;
      private boolean fniuLIuvse;
      private int fayrZbFlWU;
      private int ftjlGvXqym;
      private int faTfUczphd;
      private double fIySIyJFfk;
      private boolean feNpXpwIow;

      NcORqhnXNV(DensityFunction var1) {
         super(var1, CaCuEFYWTm.mSApvWoMhf(var1));
         this.wrapped = var1;
      }

      final void forget() {
         this.fniuLIuvse = false;
         this.feNpXpwIow = false;
      }

      private double known(int var1, int var2, int var3) {
         if (this.fniuLIuvse && var1 == this.fYkDxICGTt && var2 == this.fNtIPKTUYf && var3 == this.fbcpocHMgD) {
            return this.fbEHvyOjmW;
         } else {
            return this.feNpXpwIow && var1 == this.fayrZbFlWU && var2 == this.ftjlGvXqym && var3 == this.faTfUczphd ? this.fIySIyJFfk : Double.NaN;
         }
      }

      public double m_207386_(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         double var5 = this.known(var2, var3, var4);
         if (!Double.isNaN(var5)) {
            return var5;
         }

         double var7 = this.wrapped.m_207386_(var1);
         this.fayrZbFlWU = this.fYkDxICGTt;
         this.ftjlGvXqym = this.fNtIPKTUYf;
         this.faTfUczphd = this.fbcpocHMgD;
         this.fIySIyJFfk = this.fbEHvyOjmW;
         this.feNpXpwIow = this.fniuLIuvse;
         this.fYkDxICGTt = var2;
         this.fNtIPKTUYf = var3;
         this.fbcpocHMgD = var4;
         this.fbEHvyOjmW = var7;
         this.fniuLIuvse = true;
         return var7;
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         double var4 = this.known(var1.m_207115_(), var1.m_207114_(), var1.m_207113_());
         if (Double.isNaN(var4)) {
            CaCuEFYWTm.mepwFtcdGO(this.wrapped, var1, var2, var3);
         } else {
            var3.mDtJiOAlWw(var4);
         }
      }
   }

   static final class NeBFyCVYjk extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction fkFFCAMtaI;
      private final double fFolAzzkLd;

      NeBFyCVYjk(DensityFunction var1, double var2, DensityFunction var4) {
         super(var4, CaCuEFYWTm.mSApvWoMhf(var1));
         this.fkFFCAMtaI = var1;
         this.fFolAzzkLd = var2;
      }

      public double m_207386_(FunctionContext var1) {
         return this.fkFFCAMtaI.m_207386_(var1) * this.fFolAzzkLd;
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fkFFCAMtaI, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB * this.fFolAzzkLd;
         double var6 = var3.fZmgTlNBdd * this.fFolAzzkLd;
         var3.mUrEvQuoWs(Math.min(var4, var6), Math.max(var4, var6));
      }
   }

   abstract static class NnjBdkDTyB implements DensityFunction {
      final boolean refinable;
      int spanX = Integer.MIN_VALUE;
      int spanZ;
      int spanLow;
      int spanHigh;
      double spanMin;
      double spanMax;
      private final double flKDQqDHLp;
      private final double fKskoBYfVf;
      private CaCuEFYWTm.NvuBNuPdfe fpLORkNHuL;
      private boolean fRYygmNaTs = true;

      NnjBdkDTyB(DensityFunction var1, boolean var2) {
         this(var1.m_207402_(), var1.m_207401_(), var2);
      }

      NnjBdkDTyB(double var1, double var3, boolean var5) {
         this.flKDQqDHLp = var1;
         this.fKskoBYfVf = var3;
         this.refinable = var5;
      }

      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         var3.mDtJiOAlWw(this.m_207386_(var1));
      }

      static void setRefining(DensityFunction var0, boolean var1) {
         if (var0 instanceof CaCuEFYWTm.NnjBdkDTyB var2) {
            var2.fRYygmNaTs = var1;
         }
      }

      final boolean solid(FunctionContext var1) {
         int[] var2 = CaCuEFYWTm.fRbcyaJNld;
         if (CaCuEFYWTm.fqPFpWClkS) {
            CaCuEFYWTm.fIwXRWOLal++;
         }

         if (this.refinable && this.fRYygmNaTs && var2.length > 0) {
            CaCuEFYWTm.NvuBNuPdfe var3 = this.fpLORkNHuL;
            if (var3 == null) {
               var3 = this.fpLORkNHuL = new CaCuEFYWTm.NvuBNuPdfe();
            }

            for (int var4 = 0; var4 < var2.length; var4++) {
               this.bound(var1, var4, var3);
               if (CaCuEFYWTm.fqPFpWClkS) {
                  CaCuEFYWTm.fEzucVQUzm++;
               }

               if (var3.fmmMRZQDAB > 1.0E-12 || var3.fZmgTlNBdd < -1.0E-12) {
                  if (CaCuEFYWTm.fqPFpWClkS) {
                     CaCuEFYWTm.frcQzYtFES[Math.min(var4, CaCuEFYWTm.frcQzYtFES.length - 1)]++;
                  }

                  return var3.fmmMRZQDAB > 1.0E-12;
               }
            }
         }

         return this.m_207386_(var1) > 0.0;
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(this);
      }

      public double m_207402_() {
         return this.flKDQqDHLp;
      }

      public double m_207401_() {
         return this.fKskoBYfVf;
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite compiled density functions are not serialisable");
      }
   }

   static final class NszobHxZis extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction wrapped;
      private final int faVhhHpkXb;
      private final int[] fyfhTsfCHM = new int[4];
      private final int[] fXXzkRGpOb = new int[4];
      private final double[] values = new double[4];
      private final boolean[] known = new boolean[4];

      NszobHxZis(DensityFunction var1, int var2) {
         super(var1, false);
         this.wrapped = var1;
         this.faVhhHpkXb = var2;
      }

      public double m_207386_(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207113_();
         int var4 = var2 >> this.faVhhHpkXb & 1 | (var3 >> this.faVhhHpkXb & 1) << 1;
         if (this.known[var4] && this.fyfhTsfCHM[var4] == var2 && this.fXXzkRGpOb[var4] == var3) {
            return this.values[var4];
         }

         double var5 = this.wrapped.m_207386_(var1);
         this.fyfhTsfCHM[var4] = var2;
         this.fXXzkRGpOb[var4] = var3;
         this.values[var4] = var5;
         this.known[var4] = true;
         return var5;
      }
   }

   static final class NtUJdshDZz extends CaCuEFYWTm.NnjBdkDTyB {
      private final double value;

      NtUJdshDZz(double var1) {
         super(var1, var1, false);
         this.value = var1;
      }

      public double m_207386_(FunctionContext var1) {
         return this.value;
      }
   }

   static final class NvuBNuPdfe {
      double fmmMRZQDAB;
      double fZmgTlNBdd;

      void mDtJiOAlWw(double var1) {
         this.fmmMRZQDAB = var1;
         this.fZmgTlNBdd = var1;
      }

      void mUrEvQuoWs(double var1, double var3) {
         this.fmmMRZQDAB = var1;
         this.fZmgTlNBdd = var3;
      }
   }

   static final class NxkFcjMYNK extends CaCuEFYWTm.NnjBdkDTyB {
      private final DensityFunction fjbwiahOhP;
      private final double fxzcwDSLNy;
      private final double fbyMEGCney;
      private final DensityFunction fQcliIHjHD;
      private final DensityFunction fhMfIsbKDW;

      NxkFcjMYNK(DensityFunction var1, double var2, double var4, DensityFunction var6, DensityFunction var7, DensityFunction var8) {
         super(var8, CaCuEFYWTm.mSApvWoMhf(var1) || CaCuEFYWTm.mSApvWoMhf(var6) || CaCuEFYWTm.mSApvWoMhf(var7));
         this.fjbwiahOhP = var1;
         this.fxzcwDSLNy = var2;
         this.fbyMEGCney = var4;
         this.fQcliIHjHD = var6;
         this.fhMfIsbKDW = var7;
      }

      public double m_207386_(FunctionContext var1) {
         double var2 = this.fjbwiahOhP.m_207386_(var1);
         return var2 >= this.fxzcwDSLNy && var2 < this.fbyMEGCney ? this.fQcliIHjHD.m_207386_(var1) : this.fhMfIsbKDW.m_207386_(var1);
      }

      @Override
      void bound(FunctionContext var1, int var2, CaCuEFYWTm.NvuBNuPdfe var3) {
         CaCuEFYWTm.mepwFtcdGO(this.fjbwiahOhP, var1, var2, var3);
         double var4 = var3.fmmMRZQDAB;
         double var6 = var3.fZmgTlNBdd;
         if (var4 >= this.fxzcwDSLNy && var6 < this.fbyMEGCney) {
            CaCuEFYWTm.mepwFtcdGO(this.fQcliIHjHD, var1, var2, var3);
         } else if (!(var6 < this.fxzcwDSLNy) && !(var4 >= this.fbyMEGCney)) {
            CaCuEFYWTm.mepwFtcdGO(this.fQcliIHjHD, var1, var2, var3);
            var4 = var3.fmmMRZQDAB;
            var6 = var3.fZmgTlNBdd;
            CaCuEFYWTm.mepwFtcdGO(this.fhMfIsbKDW, var1, var2, var3);
            var3.mUrEvQuoWs(Math.min(var4, var3.fmmMRZQDAB), Math.max(var6, var3.fZmgTlNBdd));
         } else {
            CaCuEFYWTm.mepwFtcdGO(this.fhMfIsbKDW, var1, var2, var3);
         }
      }
   }
}
