package mobius.seedgen.p3e22e553;

import java.util.Arrays;
import java.util.function.ToDoubleFunction;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.world.level.block.state.BlockState;

public final class CbYYtQCeyd {
   public static final int fllnEpxwFf = 5;
   private static final double fIZAivgZVZ = 256.0;
   private static final double fdfpfyWILH = 25.0;
   private static final double fCmcFvGNav = 0.9;
   private static final int fITYxldBFl = 3;
   private static final int fBEMNHyMUp = 7;
   private static final int fyWkPyEdlC = 40;
   private static final double fvGrZgKjtm = 0.62;
   private static final double fIeSDpWmGe = 0.16;
   private static final long fLpGqFCQTP = -4417276706812531889L;
   private static final long fuadfOLutE = 1609587929392839161L;
   private static final long fWOXRBOXHr = 2870177450012600261L;
   private static final long frKjMKdTVu = 2685821657736338717L;
   private static final long fihEUqvrOC = -8161530843051276573L;
   private static final int fhBkpjYHQO = 2;
   private static final int fyajfQuyLU = 34;
   private static final int fZSSpLcfms = 5;
   private static final double fTejlDCrNU = 0.45;
   private static final double fjVcuFjMuM = 7.0;
   private static final int fLwVygUaiy = 7;
   private static final double ffHbRydvJw = 0.45;
   private static final double ffjpjIIzBs = 1.55;
   private static final long fmmGDEHSRS = -6752110988234923001L;
   private static final long fKyNEzIVYN = -7723592293110705685L;
   private static final long fmwQBsNrrt = -7046029254386353131L;
   private static final int fEmDKNBaFU = 2;
   private static final int fcAQVKEeCc = 10;
   private static final int feHhcJcyzn = Integer.getInteger("seedgen.maxtreereach", 24);
   private static volatile int frJpuCWXNN = 10;
   private static volatile double fzbTkxENns;
   private static final long fFHcSaGIRN = 7L;
   private static final long fcDHVrhLaw = 19L;
   private static final long fqulkSjBVi = 41L;
   private static final long fNZTuUklhu = 81L;
   private static final long fUnnrJhRPB = 113L;
   private static final int fbhPceHCga = Integer.MIN_VALUE;
   private static final int focPBhzUzZ = Integer.MAX_VALUE;
   public static final int fXBmxyWoFl = Integer.MIN_VALUE;

   static int mmtqqyJAAy() {
      return frJpuCWXNN;
   }

   private CbYYtQCeyd() {
   }

   public static boolean sample(long var0, int var2, int var3, int var4, CbYYtQCeyd.NQuNwYmZZU var5, CbYYtQCeyd.NusUxPTGBL var6, CbYYtQCeyd.NHoXMwxlTG var7) {
      return sample(var0, var2, var3, var4, var5, var6, var7, false);
   }

   public static boolean sample(
      long var0, int var2, int var3, int var4, CbYYtQCeyd.NQuNwYmZZU var5, CbYYtQCeyd.NusUxPTGBL var6, CbYYtQCeyd.NHoXMwxlTG var7, boolean var8
   ) {
      var7.clear();
      if (var6 == null) {
         return mnjIZBFgDb(var0, var2, var3, var4, var5, null, var7, 0, var8);
      }

      int var9 = var8 ? 0 : var7.mVwZfYBJgU(var5);
      int var10 = var9 > 0 ? var9 + 2 : 0;
      CbYYtQCeyd.NRYgsTuYHw var11 = var6.canopies();
      if (var11 != null && var11.mshGXpIlDZ(var2, var3)) {
         boolean var12 = var11.mSUfIeJqMl(var0, var6, var7, var2, var3, Math.max(mmtqqyJAAy(), var10), var8);
         if (CLNYOWaXAQ.mMNFReuLWv()) {
            CbYYtQCeyd.NHoXMwxlTG var13 = CLNYOWaXAQ.mHhBQxCsCi();
            var13.clear();
            mnjIZBFgDb(var0, var2, var3, var4, null, var6, var13, var10, var8);
            CLNYOWaXAQ.mcZSUJvlac(var2, var3, var7, var13);
         }

         return var12;
      } else {
         return mnjIZBFgDb(var0, var2, var3, var4, null, var6, var7, var10, var8);
      }
   }

   public static void mKRcpfWAuI(long var0, int var2, int var3, CNhGsBuggU.NRYfardeGt var4, CbYYtQCeyd.NusUxPTGBL var5, int var6, CbYYtQCeyd.NHoXMwxlTG var7) {
      if (var4 != null && !var4.mOyqpIVmnH()) {
         for (int var8 = 0; var8 < var4.count(); var8++) {
            CmcpKDhWuF var9 = var4.built(var8);
            if (var9 != null) {
               int var10 = var2 - var4.x(var8);
               int var11 = var3 - var4.z(var8);
               CmcpKDhWuF.NoMJdZqMJx var12 = var9.mVfcbKnWiv(0, var10, var11);
               if (var12 != null && (!var7.ffLOssmKGH || var12.top() > var7.top())) {
                  var7.ffLOssmKGH = true;
                  var7.fbmybxPdzU = var4.mXYzXZiwvv(var8);
                  var7.ftAQaGuRpZ = var12;
                  var7.fjcOYtwTFP = 0;
               }
            }
         }
      }
   }

   public static boolean myISwxNpIc(long var0, int var2, int var3, CbYYtQCeyd.NQuNwYmZZU var4, CNhGsBuggU.NRYfardeGt var5) {
      if (var4 != null && var5 != null && !var5.mOyqpIVmnH()) {
         int var6 = (int)Math.ceil(var4.maxReach()) + 2;

         for (int var7 = 0; var7 < var5.count(); var7++) {
            CHzmbJPuby var8 = var5.mXYzXZiwvv(var7);
            if (var8.floats()) {
               int var9 = var5.x(var7);
               int var10 = var5.z(var7);
               int var11 = var2 - var9;
               int var12 = var3 - var10;
               int var13 = mKsIuPsCpR(var0, var9, var10, var4, var8);
               if (var11 * var11 + var12 * var12 <= mzPaeVzSOc(var0, var9, var10, var2, var3, var11, var12, var6, var13)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static int mwKEzWiEhW() {
      int var0 = 0;

      for (CtEjngfolQ var4 : CtEjngfolQ.values()) {
         if (var4.floats()) {
            var0 = Math.max(var0, (int)Math.ceil(CGuRROLzxf.mnZsKLMbXq(var4) * Math.sqrt(2.0)));
         }
      }

      return var0 > 0 ? var0 + 2 : 0;
   }

   private static int mBckQMrhVf(CbYYtQCeyd.NQuNwYmZZU var0) {
      if (var0 == null) {
         return 0;
      }

      int var1 = 0;

      for (CHzmbJPuby var5 : var0.species()) {
         CGuRROLzxf.NjHhJotulO var6 = var5.captures();
         if (var5.floats() && var6 != null) {
            var1 = Math.max(var1, (int)Math.ceil(var6.maxRadius() * Math.sqrt(2.0)));
         }
      }

      return var1;
   }

   private static boolean mnjIZBFgDb(
      long var0, int var2, int var3, int var4, CbYYtQCeyd.NQuNwYmZZU var5, CbYYtQCeyd.NusUxPTGBL var6, CbYYtQCeyd.NHoXMwxlTG var7, int var8, boolean var9
   ) {
      if (var5 == null && var6 == null) {
         return false;
      }

      int var10 = var5 != null ? (int)Math.ceil(var5.maxReach()) : mmtqqyJAAy();
      int var11 = Math.max(var10, var8);
      int var12 = Math.max(1, (var11 + 2 + 5 - 1) / 5);
      int var13 = Math.floorDiv(var2, 5);
      int var14 = Math.floorDiv(var3, 5);
      CbYYtQCeyd.NEOlHymCpT var15 = var5 == null ? var6.placements() : null;

      for (int var16 = -var12; var16 <= var12; var16++) {
         for (int var17 = -var12; var17 <= var12; var17++) {
            int var18 = var13 + var17;
            int var19 = var14 + var16;
            float var20 = Math.max(0, Math.abs(var2 - var18 * 5) - 2);
            float var21 = Math.max(0, Math.abs(var3 - var19 * 5) - 2);
            float var22 = var20 * var20 + var21 * var21;
            if (!(var22 > (float)var11 * var11)) {
               boolean var23 = var22 > (float)var10 * var10;
               if (!var23 || !(mjgCuKBHrS(var0, var18, var19, 7L) >= fzbTkxENns)) {
                  if (var15 != null) {
                     CbYYtQCeyd.NoXLJaKsXx var24 = var15.mwgFwNWHWv(var0, var18, var19, var6);
                     if (var24.fLGoTpaORr && (!var23 || var24.fyiQbuxWYJ.floats()) && (!var9 || !var24.fyiQbuxWYJ.floats())) {
                        var24.anchor(var0, var6);
                        if (!var24.fghSaFBDyF) {
                           mTJYKqhANG(
                              var7,
                              var24.fyiQbuxWYJ,
                              var24.fIZpyVWXmP,
                              var24.fDfsfbqeSD,
                              var24.base,
                              var24.ffXHhxTgvW,
                              var2,
                              var3,
                              var24.fVzIeZTBGM,
                              var24.fyDMiPrRUF
                           );
                        }
                     }
                  } else {
                     int var39 = var18 * 5 + jitter(var0, var18, var19, 81L);
                     int var25 = var19 * 5 + jitter(var0, var18, var19, 113L);
                     CbYYtQCeyd.NQuNwYmZZU var26 = var5 != null ? var5 : var6.rulesAt(var39, var25);
                     if (var26 != null && !(mjgCuKBHrS(var0, var18, var19, 7L) >= var26.cellProbabilityAt(var39, var25))) {
                        int var27 = var26.pickIndex(mjgCuKBHrS(var0, var18, var19, 19L));
                        CHzmbJPuby var28 = var26.species()[var27];
                        if ((!var23 || var28.floats()) && (!var9 || !var28.floats())) {
                           float var29 = var2 - var39;
                           float var30 = var3 - var25;
                           float var31 = (float)Math.sqrt(var29 * var29 + var30 * var30);
                           int var32 = var6 != null ? var6.surfaceTopAt(var39, var25) : var4;
                           if (var32 != Integer.MIN_VALUE || var28.floats()) {
                              if (var6 != null && var28.floats()) {
                                 var32 = Math.max(var32, var6.waterTop());
                              } else if (var6 != null && mdJFGCFcAI(var6, var39, var25, var32)) {
                                 continue;
                              }

                              if (var26.grows(var27, var32)) {
                                 CGuRROLzxf.NjHhJotulO var33 = var28.captures();
                                 if (var33 != null) {
                                    CmcpKDhWuF var34 = var33.pick(mjgCuKBHrS(var0, var18, var19, 2685821657736338717L));
                                    int var35 = (int)(mjgCuKBHrS(var0, var18, var19, -8161530843051276573L) * 4.0);
                                    CmcpKDhWuF.NoMJdZqMJx var36 = var34.mVfcbKnWiv(var35, var2 - var39, var3 - var25);
                                    BlockState var37 = var34.mpdMsPDPGu(var35, var2 - var39, var3 - var25);
                                    if (var37 != null && (var7.ground == null || var36 != null)) {
                                       var7.ground = var37;
                                    }

                                    if (var36 != null) {
                                       int var38 = var32 + var36.top();
                                       if (mAfkvhDeHc(var7, var28, var38, var7.ffLOssmKGH ? var7.top() : 0)) {
                                          var7.ffLOssmKGH = true;
                                          var7.fbmybxPdzU = var28;
                                          var7.ftAQaGuRpZ = var36;
                                          var7.fjcOYtwTFP = var32 - var28.sinkDepth();
                                       }
                                    }
                                 } else {
                                    float var40 = var28.canopyTopAt(var31);
                                    boolean var41 = var31 < 0.75F;
                                    if (!(var40 < 0.0F) || var41) {
                                       int var42 = var32 + var28.trunkHeightFor((float)mjgCuKBHrS(var0, var18, var19, 41L));
                                       int var43 = var42 + Math.round(Math.max(var40, 0.0F));
                                       if (mAfkvhDeHc(var7, var28, var43, var7.fmziQFovDW)) {
                                          var7.ffLOssmKGH = true;
                                          var7.fbmybxPdzU = var28;
                                          var7.trunk = var41;
                                          var7.fhRLAygqDl = var42;
                                          var7.fAALvRgPzi = var42 + Math.round(var28.canopyBottomAt(var31));
                                          var7.fmziQFovDW = var43;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var7.ffLOssmKGH;
   }

   private static boolean mAfkvhDeHc(CbYYtQCeyd.NHoXMwxlTG var0, CHzmbJPuby var1, int var2, int var3) {
      if (!var0.ffLOssmKGH) {
         return true;
      }

      boolean var4 = var1 == CtEjngfolQ.BAMBOO;
      boolean var5 = var0.fbmybxPdzU == CtEjngfolQ.BAMBOO;
      return var4 != var5 ? var5 : var2 > var3;
   }

   private static void mTJYKqhANG(
      CbYYtQCeyd.NHoXMwxlTG var0, CHzmbJPuby var1, CmcpKDhWuF var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9
   ) {
      if (var2 != null) {
         CmcpKDhWuF.NoMJdZqMJx var10 = var2.mVfcbKnWiv(var3, var6 - var8, var7 - var9);
         BlockState var11 = var2.mpdMsPDPGu(var3, var6 - var8, var7 - var9);
         if (var11 != null && (var0.ground == null || var10 != null)) {
            var0.ground = var11;
         }

         if (var10 != null) {
            int var12 = var4 + var10.top();
            if (mAfkvhDeHc(var0, var1, var12, var0.ffLOssmKGH ? var0.top() : 0)) {
               var0.ffLOssmKGH = true;
               var0.fbmybxPdzU = var1;
               var0.ftAQaGuRpZ = var10;
               var0.fjcOYtwTFP = var4 - var1.sinkDepth();
            }
         }
      } else {
         float var16 = var6 - var8;
         float var17 = var7 - var9;
         float var18 = (float)Math.sqrt(var16 * var16 + var17 * var17);
         float var13 = var1.canopyTopAt(var18);
         boolean var14 = var18 < 0.75F;
         if (!(var13 < 0.0F) || var14) {
            int var15 = var5 + Math.round(Math.max(var13, 0.0F));
            if (mAfkvhDeHc(var0, var1, var15, var0.fmziQFovDW)) {
               var0.ffLOssmKGH = true;
               var0.fbmybxPdzU = var1;
               var0.trunk = var14;
               var0.fhRLAygqDl = var5;
               var0.fAALvRgPzi = var5 + Math.round(var1.canopyBottomAt(var18));
               var0.fmziQFovDW = var15;
            }
         }
      }
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mjgCuKBHrS(var0, var2, var3, var4) * 5.0) - 2;
   }

   public static boolean mlWQtxydOj(long var0, int var2, int var3, CbYYtQCeyd.NQuNwYmZZU var4, CbYYtQCeyd.NHoXMwxlTG var5) {
      boolean var6 = mxtxWzhUFF(var0, var2, var3, var4, var5, true);
      if (CLNYOWaXAQ.mMNFReuLWv()) {
         CLNYOWaXAQ.mlARfeVniP(var2, var3, var6, mxtxWzhUFF(var0, var2, var3, var4, var5, false));
      }

      return var6;
   }

   private static boolean mxtxWzhUFF(long var0, int var2, int var3, CbYYtQCeyd.NQuNwYmZZU var4, CbYYtQCeyd.NHoXMwxlTG var5, boolean var6) {
      if (var4 == null) {
         return false;
      }

      int var7 = (int)Math.ceil(var4.maxReach()) + 2;
      int var8 = Math.max(0, mBckQMrhVf(var4) + 2 - (int)Math.ceil(var4.maxReach()));
      int var9 = (int)Math.ceil(var7 * 1.55 + var8 + 7.0);
      int var10 = Math.max(1, (var9 + 2 + 5 - 1) / 5);
      int var11 = Math.floorDiv(var2, 5);
      int var12 = Math.floorDiv(var3, 5);
      double var13 = var4.cellProbability();

      for (int var15 = -var10; var15 <= var10; var15++) {
         for (int var16 = -var10; var16 <= var10; var16++) {
            int var17 = var11 + var16;
            int var18 = var12 + var15;
            if (!(mjgCuKBHrS(var0, var17, var18, 7L) >= var13)) {
               int var19 = var17 * 5 + jitter(var0, var17, var18, 81L);
               int var20 = var18 * 5 + jitter(var0, var17, var18, 113L);
               int var21 = var2 - var19;
               int var22 = var3 - var20;
               int var23 = var21 * var21 + var22 * var22;
               int var24 = var6 ? var5.mBnqTzqOHg(var0, var17, var18, var4) : myntJZVyVk(var0, var17, var18, var4);
               if (var6) {
                  double var25 = var7 * 1.55 + var24 + 7.0;
                  if (var23 > var25 * var25) {
                     continue;
                  }

                  double var27 = var7 * 0.45 + var24 - 7.0;
                  if (var27 > 0.0 && var23 <= var27 * var27) {
                     return true;
                  }
               }

               if (var23 <= mzPaeVzSOc(var0, var17, var18, var2, var3, var21, var22, var7, var24)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static double mzPaeVzSOc(long var0, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      double var10 = Math.atan2(var7, var6) + Math.PI;
      double var12 = var10 / (Math.PI * 2) * 7.0;
      int var14 = (int)Math.floor(var12);
      double var15 = mtWRevbEND(var12 - var14);
      double var17 = mUQURLcsVe(var0, var2, var3, var14);
      double var19 = mUQURLcsVe(var0, var2, var3, var14 + 1);
      double var21 = var8 * (var17 + (var19 - var17) * var15) + var9;
      var21 += (mIrqURUItG(var0, var4, var5) - 0.5) * 7.0;
      return var21 <= 0.0 ? 0.0 : var21 * var21;
   }

   private static int myntJZVyVk(long var0, int var2, int var3, CbYYtQCeyd.NQuNwYmZZU var4) {
      return mKsIuPsCpR(var0, var2, var3, var4, var4.pick(mjgCuKBHrS(var0, var2, var3, 19L)));
   }

   private static int mKsIuPsCpR(long var0, int var2, int var3, CbYYtQCeyd.NQuNwYmZZU var4, CHzmbJPuby var5) {
      CGuRROLzxf.NjHhJotulO var6 = var5.captures();
      if (var6 == null) {
         return 0;
      }

      CmcpKDhWuF var7 = var6.pick(mjgCuKBHrS(var0, var2, var3, 2685821657736338717L));
      return Math.max(0, var7.mvNbURTxcw() + 2 - (int)Math.ceil(var4.maxReach()));
   }

   private static double mUQURLcsVe(long var0, int var2, int var3, int var4) {
      int var5 = Math.floorMod(var4, 7);
      double var6 = mjgCuKBHrS(var0, var2 * 7 + var5, var3, -6752110988234923001L);
      return 0.45 + var6 * 1.1;
   }

   public static boolean mYBLgRXoYz(long var0, int var2, int var3, float var4) {
      if (var4 >= 1.0F) {
         return true;
      } else {
         return var4 <= 0.0F ? false : mIrqURUItG(var0, var2, var3) < var4;
      }
   }

   public static int mtYFYhgydh(long var0, int var2, int var3, int var4) {
      int var5 = Math.floorDiv(var2, 40);
      int var6 = Math.floorDiv(var3, 40);
      if (mjgCuKBHrS(var0, var5, var6, -4417276706812531889L) >= 0.62) {
         return 0;
      }

      if (mjgCuKBHrS(var0, var2, var3, 1609587929392839161L) >= 0.16) {
         return 0;
      }

      double var7 = mjgCuKBHrS(var0, var2, var3, 2870177450012600261L);
      return Math.max(1, (int)(var7 * var7 * var4));
   }

   private static boolean mdJFGCFcAI(CbYYtQCeyd.NusUxPTGBL var0, int var1, int var2, int var3) {
      int var4 = var0.surfaceTopAt(var1 - 3, var2);
      int var5 = var0.surfaceTopAt(var1 + 3, var2);
      int var6 = var0.surfaceTopAt(var1, var2 - 3);
      int var7 = var0.surfaceTopAt(var1, var2 + 3);
      if (var4 != Integer.MIN_VALUE && var5 != Integer.MIN_VALUE && var6 != Integer.MIN_VALUE && var7 != Integer.MIN_VALUE) {
         int var8 = Math.min(Math.min(var4, var5), Math.min(var6, var7));
         int var9 = Math.max(Math.max(var4, var5), Math.max(var6, var7));
         return Math.max(var9, var3) - Math.min(var8, var3) > 7;
      } else {
         return true;
      }
   }

   private static double mIrqURUItG(long var0, int var2, int var3) {
      double var4 = mUDxyEBlLg(var0, var2, var3, 34, -7046029254386353131L);
      double var6 = mUDxyEBlLg(var0, var2, var3, 5, -7723592293110705685L);
      return var4 + (var6 - 0.5) * 0.45;
   }

   private static double mUDxyEBlLg(long var0, int var2, int var3, int var4, long var5) {
      int var7 = Math.floorDiv(var2, var4);
      int var8 = Math.floorDiv(var3, var4);
      double var9 = mtWRevbEND((var2 - (double)var7 * var4) / var4);
      double var11 = mtWRevbEND((var3 - (double)var8 * var4) / var4);
      double var13 = mjgCuKBHrS(var0, var7, var8, var5);
      double var15 = mjgCuKBHrS(var0, var7 + 1, var8, var5);
      double var17 = mjgCuKBHrS(var0, var7, var8 + 1, var5);
      double var19 = mjgCuKBHrS(var0, var7 + 1, var8 + 1, var5);
      double var21 = var13 + (var15 - var13) * var9;
      double var23 = var17 + (var19 - var17) * var9;
      return var21 + (var23 - var21) * var11;
   }

   private static double mtWRevbEND(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double mjgCuKBHrS(long var0, int var2, int var3, long var4) {
      long var6 = var0 * -7046029254386353131L + var4;
      var6 ^= var2 * -4417276706812531889L;
      var6 ^= var3 * 1609587929392839161L;
      var6 ^= var6 >>> 33;
      var6 *= -49064778989728563L;
      var6 ^= var6 >>> 33;
      return (float)(var6 >>> 11) * 1.110223E-16F;
   }

   public static final class NEOlHymCpT {
      private static final int fkNuwGMuIg = 4096;
      private final CbYYtQCeyd.NoXLJaKsXx[] fRYVKTtIrp = new CbYYtQCeyd.NoXLJaKsXx[4096];

      public NEOlHymCpT() {
         for (int var1 = 0; var1 < 4096; var1++) {
            this.fRYVKTtIrp[var1] = new CbYYtQCeyd.NoXLJaKsXx();
         }
      }

      CbYYtQCeyd.NoXLJaKsXx mwgFwNWHWv(long var1, int var3, int var4, CbYYtQCeyd.NusUxPTGBL var5) {
         CbYYtQCeyd.NoXLJaKsXx var6 = this.fRYVKTtIrp[var3 & 63 | (var4 & 63) << 6];
         if (!var6.ftTWHUPtka || var6.fXZkVnUemy != var3 || var6.fzwLFDaior != var4) {
            var6.mrwIutkEzA(var1, var3, var4, var5);
         }

         return var6;
      }
   }

   public static final class NHoXMwxlTG {
      public CHzmbJPuby fbmybxPdzU;
      public boolean ffLOssmKGH;
      public boolean trunk;
      public int fhRLAygqDl;
      public int fAALvRgPzi;
      public int fmziQFovDW;
      public CmcpKDhWuF.NoMJdZqMJx ftAQaGuRpZ;
      public int fjcOYtwTFP;
      public BlockState ground;
      private CbYYtQCeyd.NQuNwYmZZU fpAadOdrrI;
      private int fbDPykreNR;
      private static final int fWVYSzjteY = 1024;
      private final long[] fYxlzETFqp = new long[1024];
      private final CbYYtQCeyd.NQuNwYmZZU[] fFKOCMNtnw = new CbYYtQCeyd.NQuNwYmZZU[1024];
      private final int[] fFicqWoEfN = new int[1024];

      int mVwZfYBJgU(CbYYtQCeyd.NQuNwYmZZU var1) {
         if (var1 != this.fpAadOdrrI) {
            this.fbDPykreNR = CbYYtQCeyd.mBckQMrhVf(var1);
            this.fpAadOdrrI = var1;
         }

         return this.fbDPykreNR;
      }

      int mBnqTzqOHg(long var1, int var3, int var4, CbYYtQCeyd.NQuNwYmZZU var5) {
         long var6 = (long)var3 << 32 | var4 & 4294967295L;
         int var8 = (int)(var6 * -7046029254386353131L >>> 54);
         if (this.fFKOCMNtnw[var8] != var5 || this.fYxlzETFqp[var8] != var6) {
            this.fYxlzETFqp[var8] = var6;
            this.fFKOCMNtnw[var8] = var5;
            this.fFicqWoEfN[var8] = CbYYtQCeyd.myntJZVyVk(var1, var3, var4, var5);
         }

         return this.fFicqWoEfN[var8];
      }

      void clear() {
         this.ffLOssmKGH = false;
         this.trunk = false;
         this.fbmybxPdzU = null;
         this.ftAQaGuRpZ = null;
         this.ground = null;
      }

      int top() {
         return this.ftAQaGuRpZ != null ? this.fjcOYtwTFP + this.ftAQaGuRpZ.top() : this.fmziQFovDW;
      }
   }

   public record NQuNwYmZZU(
      double treesPerChunk, CHzmbJPuby[] species, double[] cumulative, float maxReach, int[] lowest, int[] highest, ClGzyzFDqt.NLqEeNpTjF noise
   ) {
      public static CbYYtQCeyd.NQuNwYmZZU of(double var0, CHzmbJPuby[] var2, double[] var3) {
         int[] var4 = new int[var2.length];
         int[] var5 = new int[var2.length];
         Arrays.fill(var4, Integer.MIN_VALUE);
         Arrays.fill(var5, Integer.MAX_VALUE);
         return of(var0, var2, var3, var4, var5);
      }

      public static CbYYtQCeyd.NQuNwYmZZU of(double var0, CHzmbJPuby[] var2, double[] var3, int[] var4, int[] var5) {
         double var6 = 0.0;

         for (double var11 : var3) {
            var6 += var11;
         }

         double[] var18 = new double[var3.length];
         double var19 = 0.0;

         for (int var20 = 0; var20 < var3.length; var20++) {
            var19 += var3[var20] / var6;
            var18[var20] = var19;
         }

         float var21 = 0.0F;
         float var12 = 0.0F;
         boolean var13 = false;

         for (CHzmbJPuby var17 : var2) {
            var21 = Math.max(var21, var17.canopyRadius());
            if (!var17.floats()) {
               var12 = Math.max(var12, var17.canopyRadius());
            }

            var13 |= var17.floats();
         }

         int var22 = Math.min(CbYYtQCeyd.feHhcJcyzn, (int)Math.ceil(var12) + 2);
         if (var0 > 0.0 && var22 > CbYYtQCeyd.frJpuCWXNN) {
            CbYYtQCeyd.frJpuCWXNN = var22;
            SeedGenCore.LOGGER.info("SGVK D0071 {} {}", var22, Arrays.toString(var2));
         }

         CbYYtQCeyd.NQuNwYmZZU var23 = new CbYYtQCeyd.NQuNwYmZZU(var0, var2, var18, var21 + 2.0F, var4, var5, null);
         if (var13) {
            CbYYtQCeyd.fzbTkxENns = Math.max(CbYYtQCeyd.fzbTkxENns, var23.cellProbability());
         }

         return var23;
      }

      public CbYYtQCeyd.NQuNwYmZZU scaled(ToDoubleFunction<CHzmbJPuby> var1) {
         double[] var2 = new double[this.species.length];
         double var3 = 0.0;

         for (int var5 = 0; var5 < var2.length; var5++) {
            double var6 = this.cumulative[var5] - (var5 == 0 ? 0.0 : this.cumulative[var5 - 1]);
            var2[var5] = var6 * var1.applyAsDouble(this.species[var5]);
            var3 += var2[var5];
         }

         double var8 = Math.min(this.treesPerChunk, 9.216000000000001);
         return var3 <= 0.0 ? this : of(var8 * var3, this.species, var2, this.lowest, this.highest).withNoise(this.noise);
      }

      public static CbYYtQCeyd.NQuNwYmZZU single(double var0, CHzmbJPuby var2) {
         return of(var0, new CHzmbJPuby[]{var2}, new double[]{1.0});
      }

      CHzmbJPuby pick(double var1) {
         return this.species[this.pickIndex(var1)];
      }

      int pickIndex(double var1) {
         for (int var3 = 0; var3 < this.cumulative.length; var3++) {
            if (var1 < this.cumulative[var3]) {
               return var3;
            }
         }

         return this.species.length - 1;
      }

      boolean grows(int var1, int var2) {
         return var2 >= this.lowest[var1] && var2 <= this.highest[var1];
      }

      double cellProbability() {
         return Math.min(0.9, this.treesPerChunk * 0.09765625);
      }

      public CbYYtQCeyd.NQuNwYmZZU withNoise(ClGzyzFDqt.NLqEeNpTjF var1) {
         return var1 == this.noise
            ? this
            : new CbYYtQCeyd.NQuNwYmZZU(this.treesPerChunk, this.species, this.cumulative, this.maxReach, this.lowest, this.highest, var1);
      }

      double cellProbabilityAt(int var1, int var2) {
         if (this.noise == null) {
            return this.cellProbability();
         }

         double var3 = this.noise.count(var1, var2) / Math.max(1.0E-6, this.noise.mean());
         return Math.min(0.9, this.treesPerChunk * var3 * 0.09765625);
      }
   }

   public static final class NRYgsTuYHw {
      private int fVCLcmbaAi;
      private int fNmcALgNzg;
      private int fenbOxizmS;
      private boolean fMvcifvwne;
      private boolean built;
      private int[] first = new int[0];
      private int[] fCyqWbBzdV = new int[0];
      private CbYYtQCeyd.NoXLJaKsXx[] trees = new CbYYtQCeyd.NoXLJaKsXx[4096];
      private int[] fLxrdeTasq = new int[4096];
      private int fcZJlGGiFc;

      public void mVuUinNiLG(int var1, int var2, int var3) {
         this.fVCLcmbaAi = var1;
         this.fNmcALgNzg = var2;
         this.fenbOxizmS = var3;
         this.fMvcifvwne = true;
         this.built = false;
      }

      public void mShHvdwgqR() {
         this.fMvcifvwne = false;
      }

      boolean mshGXpIlDZ(int var1, int var2) {
         return this.fMvcifvwne
            && var1 >= this.fVCLcmbaAi
            && var1 < this.fVCLcmbaAi + this.fenbOxizmS
            && var2 >= this.fNmcALgNzg
            && var2 < this.fNmcALgNzg + this.fenbOxizmS;
      }

      boolean mSUfIeJqMl(long var1, CbYYtQCeyd.NusUxPTGBL var3, CbYYtQCeyd.NHoXMwxlTG var4, int var5, int var6, int var7, boolean var8) {
         if (!this.built) {
            this.mpydVyVtBZ(var1, var3);
         }

         for (int var9 = this.first[(var6 - this.fNmcALgNzg) * this.fenbOxizmS + var5 - this.fVCLcmbaAi]; var9 >= 0; var9 = this.fLxrdeTasq[var9]) {
            CbYYtQCeyd.NoXLJaKsXx var10 = this.trees[var9];
            float var11 = mvVjaMaLxq(var5, var6, var10.fXZkVnUemy, var10.fzwLFDaior);
            int var12 = CbYYtQCeyd.mmtqqyJAAy();
            if (!(var11 > (float)var7 * var7) && (!(var11 > var12 * var12) || var10.fyiQbuxWYJ.floats()) && (!var8 || !var10.fyiQbuxWYJ.floats())) {
               CbYYtQCeyd.mTJYKqhANG(
                  var4, var10.fyiQbuxWYJ, var10.fIZpyVWXmP, var10.fDfsfbqeSD, var10.base, var10.ffXHhxTgvW, var5, var6, var10.fVzIeZTBGM, var10.fyDMiPrRUF
               );
            }
         }

         return var4.ffLOssmKGH;
      }

      private void mpydVyVtBZ(long var1, CbYYtQCeyd.NusUxPTGBL var3) {
         this.built = true;
         int var4 = this.fenbOxizmS * this.fenbOxizmS;
         if (this.first.length < var4) {
            this.first = new int[var4];
            this.fCyqWbBzdV = new int[var4];
         }

         Arrays.fill(this.first, 0, var4, -1);
         this.fcZJlGGiFc = 0;
         CbYYtQCeyd.NEOlHymCpT var5 = var3.placements();
         int var6 = CbYYtQCeyd.mmtqqyJAAy();
         int var7 = Math.max(var6, CbYYtQCeyd.mwKEzWiEhW());
         int var8 = var7 + 2;
         int var9 = Math.floorDiv(this.fVCLcmbaAi - var8, 5);
         int var10 = Math.floorDiv(this.fVCLcmbaAi + this.fenbOxizmS - 1 + var8, 5);
         int var11 = Math.floorDiv(this.fNmcALgNzg - var8, 5);
         int var12 = Math.floorDiv(this.fNmcALgNzg + this.fenbOxizmS - 1 + var8, 5);

         for (int var13 = var11; var13 <= var12; var13++) {
            for (int var14 = var9; var14 <= var10; var14++) {
               float var15 = mvVjaMaLxq(
                  Math.clamp(var14 * 5, this.fVCLcmbaAi, this.fVCLcmbaAi + this.fenbOxizmS - 1),
                  Math.clamp(var13 * 5, this.fNmcALgNzg, this.fNmcALgNzg + this.fenbOxizmS - 1),
                  var14,
                  var13
               );
               if (!(var15 > (float)var7 * var7)) {
                  boolean var16 = var15 > var6 * var6;
                  if (!var16 || !(CbYYtQCeyd.mjgCuKBHrS(var1, var14, var13, 7L) >= CbYYtQCeyd.fzbTkxENns)) {
                     CbYYtQCeyd.NoXLJaKsXx var17 = var5.mwgFwNWHWv(var1, var14, var13, var3);
                     if (var17.fLGoTpaORr && (!var16 || var17.fyiQbuxWYJ.floats())) {
                        var17.anchor(var1, var3);
                        if (!var17.fghSaFBDyF) {
                           this.cover(var17, var14, var13, var7);
                        }
                     }
                  }
               }
            }
         }
      }

      private void cover(CbYYtQCeyd.NoXLJaKsXx var1, int var2, int var3, int var4) {
         int var5 = var1.fIZpyVWXmP != null ? var1.fIZpyVWXmP.mvNbURTxcw() : (int)Math.ceil(var1.fyiQbuxWYJ.canopyRadius()) + 1;
         int var6 = var1.fyiQbuxWYJ.floats() ? var4 : CbYYtQCeyd.mmtqqyJAAy();
         int var7 = var6 + 2;
         int var8 = Math.max(Math.max(var1.fVzIeZTBGM - var5, var2 * 5 - var7), this.fVCLcmbaAi);
         int var9 = Math.min(Math.min(var1.fVzIeZTBGM + var5, var2 * 5 + var7), this.fVCLcmbaAi + this.fenbOxizmS - 1);
         int var10 = Math.max(Math.max(var1.fyDMiPrRUF - var5, var3 * 5 - var7), this.fNmcALgNzg);
         int var11 = Math.min(Math.min(var1.fyDMiPrRUF + var5, var3 * 5 + var7), this.fNmcALgNzg + this.fenbOxizmS - 1);

         for (int var12 = var10; var12 <= var11; var12++) {
            for (int var13 = var8; var13 <= var9; var13++) {
               if (!(mvVjaMaLxq(var13, var12, var2, var3) > (float)var6 * var6) && mZALIzgzYf(var1, var13, var12)) {
                  this.mMWwTkLWpY(var13, var12, var1);
               }
            }
         }
      }

      private void mMWwTkLWpY(int var1, int var2, CbYYtQCeyd.NoXLJaKsXx var3) {
         if (this.fcZJlGGiFc == this.trees.length) {
            this.trees = Arrays.copyOf(this.trees, this.fcZJlGGiFc * 2);
            this.fLxrdeTasq = Arrays.copyOf(this.fLxrdeTasq, this.fcZJlGGiFc * 2);
         }

         int var4 = (var2 - this.fNmcALgNzg) * this.fenbOxizmS + var1 - this.fVCLcmbaAi;
         this.trees[this.fcZJlGGiFc] = var3;
         this.fLxrdeTasq[this.fcZJlGGiFc] = -1;
         if (this.first[var4] < 0) {
            this.first[var4] = this.fcZJlGGiFc;
         } else {
            this.fLxrdeTasq[this.fCyqWbBzdV[var4]] = this.fcZJlGGiFc;
         }

         this.fCyqWbBzdV[var4] = this.fcZJlGGiFc++;
      }

      private static float mvVjaMaLxq(int var0, int var1, int var2, int var3) {
         float var4 = Math.max(0, Math.abs(var0 - var2 * 5) - 2);
         float var5 = Math.max(0, Math.abs(var1 - var3 * 5) - 2);
         return var4 * var4 + var5 * var5;
      }

      private static boolean mZALIzgzYf(CbYYtQCeyd.NoXLJaKsXx var0, int var1, int var2) {
         if (var0.fIZpyVWXmP != null) {
            return var0.fIZpyVWXmP.mVfcbKnWiv(var0.fDfsfbqeSD, var1 - var0.fVzIeZTBGM, var2 - var0.fyDMiPrRUF) != null;
         }

         float var3 = var1 - var0.fVzIeZTBGM;
         float var4 = var2 - var0.fyDMiPrRUF;
         float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
         float var6 = var0.fyiQbuxWYJ.canopyTopAt(var5);
         boolean var7 = var5 < 0.75F;
         return !(var6 < 0.0F) || var7;
      }
   }

   static final class NoXLJaKsXx {
      private int fXZkVnUemy;
      private int fzwLFDaior;
      private boolean ftTWHUPtka;
      int fVzIeZTBGM;
      int fyDMiPrRUF;
      boolean fLGoTpaORr;
      CHzmbJPuby fyiQbuxWYJ;
      private CbYYtQCeyd.NQuNwYmZZU fZLfqHihpI;
      private int frgXmcBxmU;
      private boolean fBLgoZhhnh;
      boolean fghSaFBDyF;
      int base;
      CmcpKDhWuF fIZpyVWXmP;
      int fDfsfbqeSD;
      int ffXHhxTgvW;

      void mrwIutkEzA(long var1, int var3, int var4, CbYYtQCeyd.NusUxPTGBL var5) {
         this.fXZkVnUemy = var3;
         this.fzwLFDaior = var4;
         this.ftTWHUPtka = true;
         this.fBLgoZhhnh = false;
         this.fVzIeZTBGM = var3 * 5 + CbYYtQCeyd.jitter(var1, var3, var4, 81L);
         this.fyDMiPrRUF = var4 * 5 + CbYYtQCeyd.jitter(var1, var3, var4, 113L);
         this.fZLfqHihpI = var5.rulesAt(this.fVzIeZTBGM, this.fyDMiPrRUF);
         this.fLGoTpaORr = this.fZLfqHihpI != null
            && CbYYtQCeyd.mjgCuKBHrS(var1, var3, var4, 7L) < this.fZLfqHihpI.cellProbabilityAt(this.fVzIeZTBGM, this.fyDMiPrRUF);
         this.frgXmcBxmU = this.fLGoTpaORr ? this.fZLfqHihpI.pickIndex(CbYYtQCeyd.mjgCuKBHrS(var1, var3, var4, 19L)) : -1;
         this.fyiQbuxWYJ = this.fLGoTpaORr ? this.fZLfqHihpI.species()[this.frgXmcBxmU] : null;
      }

      void anchor(long var1, CbYYtQCeyd.NusUxPTGBL var3) {
         if (!this.fBLgoZhhnh) {
            this.fBLgoZhhnh = true;
            int var4 = var3.surfaceTopAt(this.fVzIeZTBGM, this.fyDMiPrRUF);
            if (var4 == Integer.MIN_VALUE && !this.fyiQbuxWYJ.floats()) {
               this.fghSaFBDyF = true;
            } else {
               if (this.fyiQbuxWYJ.floats()) {
                  this.base = Math.max(var4, var3.waterTop());
                  this.fghSaFBDyF = false;
               } else {
                  this.base = var4;
                  this.fghSaFBDyF = !var3.anySlope() && CbYYtQCeyd.mdJFGCFcAI(var3, this.fVzIeZTBGM, this.fyDMiPrRUF, var4);
               }

               this.fghSaFBDyF = this.fghSaFBDyF | !this.fZLfqHihpI.grows(this.frgXmcBxmU, this.base);
               CGuRROLzxf.NjHhJotulO var5 = this.fyiQbuxWYJ.captures();
               if (var5 != null) {
                  this.fIZpyVWXmP = var5.pick(CbYYtQCeyd.mjgCuKBHrS(var1, this.fXZkVnUemy, this.fzwLFDaior, 2685821657736338717L));
                  this.fDfsfbqeSD = (int)(CbYYtQCeyd.mjgCuKBHrS(var1, this.fXZkVnUemy, this.fzwLFDaior, -8161530843051276573L) * 4.0);
               } else {
                  this.fIZpyVWXmP = null;
                  this.ffXHhxTgvW = this.base + this.fyiQbuxWYJ.trunkHeightFor((float)CbYYtQCeyd.mjgCuKBHrS(var1, this.fXZkVnUemy, this.fzwLFDaior, 41L));
               }
            }
         }
      }
   }

   public interface NusUxPTGBL {
      int surfaceTopAt(int var1, int var2);

      int waterTop();

      CbYYtQCeyd.NQuNwYmZZU rulesAt(int var1, int var2);

      default CbYYtQCeyd.NEOlHymCpT placements() {
         return null;
      }

      default CbYYtQCeyd.NRYgsTuYHw canopies() {
         return null;
      }

      default boolean anySlope() {
         return false;
      }
   }
}
