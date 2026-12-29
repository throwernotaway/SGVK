package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import java.util.function.ToDoubleFunction;
import mobius.seedgen.core.J17;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.world.level.block.state.BlockState;

public final class ChCnTdxhgr {
   public static final int fxThZJIFFw = 5;
   private static final double fFIcDeWPWd = 256.0;
   private static final double fjMEngZboQ = 25.0;
   private static final double fgOwPzfGKp = 0.9;
   private static final int faCnSrwDkm = 3;
   private static final int fdDbumQHbv = 7;
   private static final int fjoWpWqvUj = 40;
   private static final double fitziZZYmK = 0.62;
   private static final double fOJEocxAQM = 0.16;
   private static final long fzdcyHXFgl = -4417276706812531889L;
   private static final long fFTXkhxHjU = 1609587929392839161L;
   private static final long fgFoXpZbwh = 2870177450012600261L;
   private static final long fcWuyziveB = 2685821657736338717L;
   private static final long fJeEiGDgGj = -8161530843051276573L;
   private static final int fHyFRlkLDf = 2;
   private static final int fMbFTTThLO = 34;
   private static final int fPHDkjWRAK = 5;
   private static final double fdtINUnzxH = 0.45;
   private static final double fKaeQJHTCP = 7.0;
   private static final int fTCdJDVVIG = 7;
   private static final double fchhIVGnYQ = 0.45;
   private static final double fQZGhKeatc = 1.55;
   private static final long fOeSNrRtwq = -6752110988234923001L;
   private static final long fiNIiBsAHe = -7723592293110705685L;
   private static final long fLqDVleKap = -7046029254386353131L;
   private static final int fPKoxDWFzr = 2;
   private static final int fsnSyWhajK = 10;
   private static final int fpDgjSpkYl = Integer.getInteger("seedgen.maxtreereach", 24);
   private static volatile int fDUEoCMBkC = 10;
   private static volatile double fCKKhNFOIv;
   private static final long fwqugqPLsC = 7L;
   private static final long fpcrqxkHNF = 19L;
   private static final long fYFezOdVLa = 41L;
   private static final long fUVPUttsYT = 81L;
   private static final long fkUtouXGyF = 113L;
   private static final int fxYvRPSWrQ = Integer.MIN_VALUE;
   private static final int fzDguhhpfk = Integer.MAX_VALUE;
   public static final int fUKvGfwsQz = Integer.MIN_VALUE;

   static int mtosSRDedq() {
      return fDUEoCMBkC;
   }

   private ChCnTdxhgr() {
   }

   public static boolean sample(long var0, int var2, int var3, int var4, ChCnTdxhgr.NkkaCWtShD var5, ChCnTdxhgr.NALvVqxbyA var6, ChCnTdxhgr.NbSwRQLmwp var7) {
      return sample(var0, var2, var3, var4, var5, var6, var7, false);
   }

   public static boolean sample(
      long var0, int var2, int var3, int var4, ChCnTdxhgr.NkkaCWtShD var5, ChCnTdxhgr.NALvVqxbyA var6, ChCnTdxhgr.NbSwRQLmwp var7, boolean var8
   ) {
      var7.clear();
      if (var6 == null) {
         return mocCCeEDfF(var0, var2, var3, var4, var5, null, var7, 0, var8);
      }

      int var9 = var8 ? 0 : var7.mzgDLtqtVc(var5);
      int var10 = var9 > 0 ? var9 + 2 : 0;
      ChCnTdxhgr.NefQPhwhZm var11 = var6.canopies();
      if (var11 != null && var11.mhleikPAhb(var2, var3)) {
         boolean var12 = var11.mYzcHpWtUn(var0, var6, var7, var2, var3, Math.max(mtosSRDedq(), var10), var8);
         if (CSINZLpWMO.mtUalrzSPe()) {
            ChCnTdxhgr.NbSwRQLmwp var13 = CSINZLpWMO.mHWehyrPjS();
            var13.clear();
            mocCCeEDfF(var0, var2, var3, var4, null, var6, var13, var10, var8);
            CSINZLpWMO.mMbqvgWbjP(var2, var3, var7, var13);
         }

         return var12;
      } else {
         return mocCCeEDfF(var0, var2, var3, var4, null, var6, var7, var10, var8);
      }
   }

   public static void mKknkyoplR(long var0, int var2, int var3, CqJHARWxaT.NXtdLlbBLU var4, ChCnTdxhgr.NALvVqxbyA var5, int var6, ChCnTdxhgr.NbSwRQLmwp var7) {
      if (var4 != null && !var4.mANVuIknpv()) {
         for (int var8 = 0; var8 < var4.count(); var8++) {
            CMlVTAbKUC var9 = var4.built(var8);
            if (var9 != null) {
               int var10 = var2 - var4.x(var8);
               int var11 = var3 - var4.z(var8);
               CMlVTAbKUC.NhSOjnmmxT var12 = var9.mPizuLrstE(0, var10, var11);
               if (var12 != null && (!var7.fhXHMShIWx || var12.top() > var7.top())) {
                  var7.fhXHMShIWx = true;
                  var7.fuFXyzBszB = var4.mPXqmWZSxN(var8);
                  var7.fEMLhMukTy = var12;
                  var7.fIyMykpLej = 0;
               }
            }
         }
      }
   }

   public static boolean mlqjDWIhEg(long var0, int var2, int var3, ChCnTdxhgr.NkkaCWtShD var4, CqJHARWxaT.NXtdLlbBLU var5) {
      if (var4 != null && var5 != null && !var5.mANVuIknpv()) {
         int var6 = (int)Math.ceil(var4.maxReach()) + 2;

         for (int var7 = 0; var7 < var5.count(); var7++) {
            CdWbeBQrIi var8 = var5.mPXqmWZSxN(var7);
            if (var8.floats()) {
               int var9 = var5.x(var7);
               int var10 = var5.z(var7);
               int var11 = var2 - var9;
               int var12 = var3 - var10;
               int var13 = mNrjQItTTj(var0, var9, var10, var4, var8);
               if (var11 * var11 + var12 * var12 <= mVQgEhaVcU(var0, var9, var10, var2, var3, var11, var12, var6, var13)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static int mOaJdIZKCB() {
      int var0 = 0;

      for (CFJEmhErmA var4 : CFJEmhErmA.values()) {
         if (var4.floats()) {
            var0 = Math.max(var0, (int)Math.ceil(CzlsxHFkGH.mDZPVMnGNw(var4) * Math.sqrt(2.0)));
         }
      }

      return var0 > 0 ? var0 + 2 : 0;
   }

   private static int maACJBVnqw(ChCnTdxhgr.NkkaCWtShD var0) {
      if (var0 == null) {
         return 0;
      }

      int var1 = 0;

      for (CdWbeBQrIi var5 : var0.species()) {
         CzlsxHFkGH.NaFksecxuS var6 = var5.captures();
         if (var5.floats() && var6 != null) {
            var1 = Math.max(var1, (int)Math.ceil(var6.maxRadius() * Math.sqrt(2.0)));
         }
      }

      return var1;
   }

   private static boolean mocCCeEDfF(
      long var0, int var2, int var3, int var4, ChCnTdxhgr.NkkaCWtShD var5, ChCnTdxhgr.NALvVqxbyA var6, ChCnTdxhgr.NbSwRQLmwp var7, int var8, boolean var9
   ) {
      if (var5 == null && var6 == null) {
         return false;
      }

      int var10 = var5 != null ? (int)Math.ceil(var5.maxReach()) : mtosSRDedq();
      int var11 = Math.max(var10, var8);
      int var12 = Math.max(1, (var11 + 2 + 5 - 1) / 5);
      int var13 = Math.floorDiv(var2, 5);
      int var14 = Math.floorDiv(var3, 5);
      ChCnTdxhgr.NsBOTGVOEy var15 = var5 == null ? var6.placements() : null;

      for (int var16 = -var12; var16 <= var12; var16++) {
         for (int var17 = -var12; var17 <= var12; var17++) {
            int var18 = var13 + var17;
            int var19 = var14 + var16;
            float var20 = Math.max(0, Math.abs(var2 - var18 * 5) - 2);
            float var21 = Math.max(0, Math.abs(var3 - var19 * 5) - 2);
            float var22 = var20 * var20 + var21 * var21;
            if (!(var22 > (float)var11 * var11)) {
               boolean var23 = var22 > (float)var10 * var10;
               if (!var23 || !(mfbEEDdZGB(var0, var18, var19, 7L) >= fCKKhNFOIv)) {
                  if (var15 != null) {
                     ChCnTdxhgr.NVvPjnPTvB var24 = var15.muVYVVhyiZ(var0, var18, var19, var6);
                     if (var24.fpwEUXOOTn && (!var23 || var24.fNDhOYAuok.floats()) && (!var9 || !var24.fNDhOYAuok.floats())) {
                        var24.anchor(var0, var6);
                        if (!var24.fwwHVIMLQE) {
                           mNAmZnPWzg(
                              var7,
                              var24.fNDhOYAuok,
                              var24.ffrRVXYsPw,
                              var24.fOHojXwOKU,
                              var24.base,
                              var24.fNkmGWvoAa,
                              var2,
                              var3,
                              var24.feMlJakmtc,
                              var24.fADbhdTKlX
                           );
                        }
                     }
                  } else {
                     int var39 = var18 * 5 + jitter(var0, var18, var19, 81L);
                     int var25 = var19 * 5 + jitter(var0, var18, var19, 113L);
                     ChCnTdxhgr.NkkaCWtShD var26 = var5 != null ? var5 : var6.rulesAt(var39, var25);
                     if (var26 != null && !(mfbEEDdZGB(var0, var18, var19, 7L) >= var26.cellProbabilityAt(var39, var25))) {
                        int var27 = var26.pickIndex(mfbEEDdZGB(var0, var18, var19, 19L));
                        CdWbeBQrIi var28 = var26.species()[var27];
                        if ((!var23 || var28.floats()) && (!var9 || !var28.floats())) {
                           float var29 = var2 - var39;
                           float var30 = var3 - var25;
                           float var31 = (float)Math.sqrt(var29 * var29 + var30 * var30);
                           int var32 = var6 != null ? var6.surfaceTopAt(var39, var25) : var4;
                           if (var32 != Integer.MIN_VALUE || var28.floats()) {
                              if (var6 != null && var28.floats()) {
                                 var32 = Math.max(var32, var6.waterTop());
                              } else if (var6 != null && mwXcptQPtG(var6, var39, var25, var32)) {
                                 continue;
                              }

                              if (var26.grows(var27, var32)) {
                                 CzlsxHFkGH.NaFksecxuS var33 = var28.captures();
                                 if (var33 != null) {
                                    CMlVTAbKUC var34 = var33.pick(mfbEEDdZGB(var0, var18, var19, 2685821657736338717L));
                                    int var35 = (int)(mfbEEDdZGB(var0, var18, var19, -8161530843051276573L) * 4.0);
                                    CMlVTAbKUC.NhSOjnmmxT var36 = var34.mPizuLrstE(var35, var2 - var39, var3 - var25);
                                    BlockState var37 = var34.mZwZtNBGXV(var35, var2 - var39, var3 - var25);
                                    if (var37 != null && (var7.ground == null || var36 != null)) {
                                       var7.ground = var37;
                                    }

                                    if (var36 != null) {
                                       int var38 = var32 + var36.top();
                                       if (mWluebRrrW(var7, var28, var38, var7.fhXHMShIWx ? var7.top() : 0)) {
                                          var7.fhXHMShIWx = true;
                                          var7.fuFXyzBszB = var28;
                                          var7.fEMLhMukTy = var36;
                                          var7.fIyMykpLej = var32 - var28.sinkDepth();
                                       }
                                    }
                                 } else {
                                    float var40 = var28.canopyTopAt(var31);
                                    boolean var41 = var31 < 0.75F;
                                    if (!(var40 < 0.0F) || var41) {
                                       int var42 = var32 + var28.trunkHeightFor((float)mfbEEDdZGB(var0, var18, var19, 41L));
                                       int var43 = var42 + Math.round(Math.max(var40, 0.0F));
                                       if (mWluebRrrW(var7, var28, var43, var7.fRnrVdgejS)) {
                                          var7.fhXHMShIWx = true;
                                          var7.fuFXyzBszB = var28;
                                          var7.trunk = var41;
                                          var7.fPCuoocQnF = var42;
                                          var7.fHpTDYaWTG = var42 + Math.round(var28.canopyBottomAt(var31));
                                          var7.fRnrVdgejS = var43;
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

      return var7.fhXHMShIWx;
   }

   private static boolean mWluebRrrW(ChCnTdxhgr.NbSwRQLmwp var0, CdWbeBQrIi var1, int var2, int var3) {
      if (!var0.fhXHMShIWx) {
         return true;
      }

      boolean var4 = var1 == CFJEmhErmA.BAMBOO;
      boolean var5 = var0.fuFXyzBszB == CFJEmhErmA.BAMBOO;
      return var4 != var5 ? var5 : var2 > var3;
   }

   private static void mNAmZnPWzg(
      ChCnTdxhgr.NbSwRQLmwp var0, CdWbeBQrIi var1, CMlVTAbKUC var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9
   ) {
      if (var2 != null) {
         CMlVTAbKUC.NhSOjnmmxT var10 = var2.mPizuLrstE(var3, var6 - var8, var7 - var9);
         BlockState var11 = var2.mZwZtNBGXV(var3, var6 - var8, var7 - var9);
         if (var11 != null && (var0.ground == null || var10 != null)) {
            var0.ground = var11;
         }

         if (var10 != null) {
            int var12 = var4 + var10.top();
            if (mWluebRrrW(var0, var1, var12, var0.fhXHMShIWx ? var0.top() : 0)) {
               var0.fhXHMShIWx = true;
               var0.fuFXyzBszB = var1;
               var0.fEMLhMukTy = var10;
               var0.fIyMykpLej = var4 - var1.sinkDepth();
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
            if (mWluebRrrW(var0, var1, var15, var0.fRnrVdgejS)) {
               var0.fhXHMShIWx = true;
               var0.fuFXyzBszB = var1;
               var0.trunk = var14;
               var0.fPCuoocQnF = var5;
               var0.fHpTDYaWTG = var5 + Math.round(var1.canopyBottomAt(var18));
               var0.fRnrVdgejS = var15;
            }
         }
      }
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mfbEEDdZGB(var0, var2, var3, var4) * 5.0) - 2;
   }

   public static boolean mFjOvxloXk(long var0, int var2, int var3, ChCnTdxhgr.NkkaCWtShD var4, ChCnTdxhgr.NbSwRQLmwp var5) {
      boolean var6 = mMUdPlsnAc(var0, var2, var3, var4, var5, true);
      if (CSINZLpWMO.mtUalrzSPe()) {
         CSINZLpWMO.mXDQMJcrdS(var2, var3, var6, mMUdPlsnAc(var0, var2, var3, var4, var5, false));
      }

      return var6;
   }

   private static boolean mMUdPlsnAc(long var0, int var2, int var3, ChCnTdxhgr.NkkaCWtShD var4, ChCnTdxhgr.NbSwRQLmwp var5, boolean var6) {
      if (var4 == null) {
         return false;
      }

      int var7 = (int)Math.ceil(var4.maxReach()) + 2;
      int var8 = Math.max(0, maACJBVnqw(var4) + 2 - (int)Math.ceil(var4.maxReach()));
      int var9 = (int)Math.ceil(var7 * 1.55 + var8 + 7.0);
      int var10 = Math.max(1, (var9 + 2 + 5 - 1) / 5);
      int var11 = Math.floorDiv(var2, 5);
      int var12 = Math.floorDiv(var3, 5);
      double var13 = var4.cellProbability();

      for (int var15 = -var10; var15 <= var10; var15++) {
         for (int var16 = -var10; var16 <= var10; var16++) {
            int var17 = var11 + var16;
            int var18 = var12 + var15;
            if (!(mfbEEDdZGB(var0, var17, var18, 7L) >= var13)) {
               int var19 = var17 * 5 + jitter(var0, var17, var18, 81L);
               int var20 = var18 * 5 + jitter(var0, var17, var18, 113L);
               int var21 = var2 - var19;
               int var22 = var3 - var20;
               int var23 = var21 * var21 + var22 * var22;
               int var24 = var6 ? var5.mzBGlamLFO(var0, var17, var18, var4) : msQivTEMdc(var0, var17, var18, var4);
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

               if (var23 <= mVQgEhaVcU(var0, var17, var18, var2, var3, var21, var22, var7, var24)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static double mVQgEhaVcU(long var0, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      double var10 = Math.atan2(var7, var6) + Math.PI;
      double var12 = var10 / (Math.PI * 2) * 7.0;
      int var14 = (int)Math.floor(var12);
      double var15 = mzRmVOJhUa(var12 - var14);
      double var17 = mmeJoDaQNP(var0, var2, var3, var14);
      double var19 = mmeJoDaQNP(var0, var2, var3, var14 + 1);
      double var21 = var8 * (var17 + (var19 - var17) * var15) + var9;
      var21 += (mSnDvnltfv(var0, var4, var5) - 0.5) * 7.0;
      return var21 <= 0.0 ? 0.0 : var21 * var21;
   }

   private static int msQivTEMdc(long var0, int var2, int var3, ChCnTdxhgr.NkkaCWtShD var4) {
      return mNrjQItTTj(var0, var2, var3, var4, var4.pick(mfbEEDdZGB(var0, var2, var3, 19L)));
   }

   private static int mNrjQItTTj(long var0, int var2, int var3, ChCnTdxhgr.NkkaCWtShD var4, CdWbeBQrIi var5) {
      CzlsxHFkGH.NaFksecxuS var6 = var5.captures();
      if (var6 == null) {
         return 0;
      }

      CMlVTAbKUC var7 = var6.pick(mfbEEDdZGB(var0, var2, var3, 2685821657736338717L));
      return Math.max(0, var7.mUHAdTymVC() + 2 - (int)Math.ceil(var4.maxReach()));
   }

   private static double mmeJoDaQNP(long var0, int var2, int var3, int var4) {
      int var5 = Math.floorMod(var4, 7);
      double var6 = mfbEEDdZGB(var0, var2 * 7 + var5, var3, -6752110988234923001L);
      return 0.45 + var6 * 1.1;
   }

   public static boolean mRnPIJJUHL(long var0, int var2, int var3, float var4) {
      if (var4 >= 1.0F) {
         return true;
      } else {
         return var4 <= 0.0F ? false : mSnDvnltfv(var0, var2, var3) < var4;
      }
   }

   public static int mxRtKVwVDT(long var0, int var2, int var3, int var4) {
      int var5 = Math.floorDiv(var2, 40);
      int var6 = Math.floorDiv(var3, 40);
      if (mfbEEDdZGB(var0, var5, var6, -4417276706812531889L) >= 0.62) {
         return 0;
      }

      if (mfbEEDdZGB(var0, var2, var3, 1609587929392839161L) >= 0.16) {
         return 0;
      }

      double var7 = mfbEEDdZGB(var0, var2, var3, 2870177450012600261L);
      return Math.max(1, (int)(var7 * var7 * var4));
   }

   private static boolean mwXcptQPtG(ChCnTdxhgr.NALvVqxbyA var0, int var1, int var2, int var3) {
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

   private static double mSnDvnltfv(long var0, int var2, int var3) {
      double var4 = mBDlNJSTIA(var0, var2, var3, 34, -7046029254386353131L);
      double var6 = mBDlNJSTIA(var0, var2, var3, 5, -7723592293110705685L);
      return var4 + (var6 - 0.5) * 0.45;
   }

   private static double mBDlNJSTIA(long var0, int var2, int var3, int var4, long var5) {
      int var7 = Math.floorDiv(var2, var4);
      int var8 = Math.floorDiv(var3, var4);
      double var9 = mzRmVOJhUa((var2 - (double)var7 * var4) / var4);
      double var11 = mzRmVOJhUa((var3 - (double)var8 * var4) / var4);
      double var13 = mfbEEDdZGB(var0, var7, var8, var5);
      double var15 = mfbEEDdZGB(var0, var7 + 1, var8, var5);
      double var17 = mfbEEDdZGB(var0, var7, var8 + 1, var5);
      double var19 = mfbEEDdZGB(var0, var7 + 1, var8 + 1, var5);
      double var21 = var13 + (var15 - var13) * var9;
      double var23 = var17 + (var19 - var17) * var9;
      return var21 + (var23 - var21) * var11;
   }

   private static double mzRmVOJhUa(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double mfbEEDdZGB(long var0, int var2, int var3, long var4) {
      long var6 = var0 * -7046029254386353131L + var4;
      var6 ^= var2 * -4417276706812531889L;
      var6 ^= var3 * 1609587929392839161L;
      var6 ^= var6 >>> 33;
      var6 *= -49064778989728563L;
      var6 ^= var6 >>> 33;
      return (float)(var6 >>> 11) * 1.110223E-16F;
   }

   public interface NALvVqxbyA {
      int surfaceTopAt(int var1, int var2);

      int waterTop();

      ChCnTdxhgr.NkkaCWtShD rulesAt(int var1, int var2);

      default ChCnTdxhgr.NsBOTGVOEy placements() {
         return null;
      }

      default ChCnTdxhgr.NefQPhwhZm canopies() {
         return null;
      }

      default boolean anySlope() {
         return false;
      }
   }

   static final class NVvPjnPTvB {
      private int fIfZzmTVdt;
      private int fjUWHzoTeX;
      private boolean fSBaBxjdol;
      int feMlJakmtc;
      int fADbhdTKlX;
      boolean fpwEUXOOTn;
      CdWbeBQrIi fNDhOYAuok;
      private ChCnTdxhgr.NkkaCWtShD fdMBTVnmcT;
      private int fHdYMpVZfX;
      private boolean fGeKCsCDGr;
      boolean fwwHVIMLQE;
      int base;
      CMlVTAbKUC ffrRVXYsPw;
      int fOHojXwOKU;
      int fNkmGWvoAa;

      void mrbWejShqk(long var1, int var3, int var4, ChCnTdxhgr.NALvVqxbyA var5) {
         this.fIfZzmTVdt = var3;
         this.fjUWHzoTeX = var4;
         this.fSBaBxjdol = true;
         this.fGeKCsCDGr = false;
         this.feMlJakmtc = var3 * 5 + ChCnTdxhgr.jitter(var1, var3, var4, 81L);
         this.fADbhdTKlX = var4 * 5 + ChCnTdxhgr.jitter(var1, var3, var4, 113L);
         this.fdMBTVnmcT = var5.rulesAt(this.feMlJakmtc, this.fADbhdTKlX);
         this.fpwEUXOOTn = this.fdMBTVnmcT != null
            && ChCnTdxhgr.mfbEEDdZGB(var1, var3, var4, 7L) < this.fdMBTVnmcT.cellProbabilityAt(this.feMlJakmtc, this.fADbhdTKlX);
         this.fHdYMpVZfX = this.fpwEUXOOTn ? this.fdMBTVnmcT.pickIndex(ChCnTdxhgr.mfbEEDdZGB(var1, var3, var4, 19L)) : -1;
         this.fNDhOYAuok = this.fpwEUXOOTn ? this.fdMBTVnmcT.species()[this.fHdYMpVZfX] : null;
      }

      void anchor(long var1, ChCnTdxhgr.NALvVqxbyA var3) {
         if (!this.fGeKCsCDGr) {
            this.fGeKCsCDGr = true;
            int var4 = var3.surfaceTopAt(this.feMlJakmtc, this.fADbhdTKlX);
            if (var4 == Integer.MIN_VALUE && !this.fNDhOYAuok.floats()) {
               this.fwwHVIMLQE = true;
            } else {
               if (this.fNDhOYAuok.floats()) {
                  this.base = Math.max(var4, var3.waterTop());
                  this.fwwHVIMLQE = false;
               } else {
                  this.base = var4;
                  this.fwwHVIMLQE = !var3.anySlope() && ChCnTdxhgr.mwXcptQPtG(var3, this.feMlJakmtc, this.fADbhdTKlX, var4);
               }

               this.fwwHVIMLQE = this.fwwHVIMLQE | !this.fdMBTVnmcT.grows(this.fHdYMpVZfX, this.base);
               CzlsxHFkGH.NaFksecxuS var5 = this.fNDhOYAuok.captures();
               if (var5 != null) {
                  this.ffrRVXYsPw = var5.pick(ChCnTdxhgr.mfbEEDdZGB(var1, this.fIfZzmTVdt, this.fjUWHzoTeX, 2685821657736338717L));
                  this.fOHojXwOKU = (int)(ChCnTdxhgr.mfbEEDdZGB(var1, this.fIfZzmTVdt, this.fjUWHzoTeX, -8161530843051276573L) * 4.0);
               } else {
                  this.ffrRVXYsPw = null;
                  this.fNkmGWvoAa = this.base + this.fNDhOYAuok.trunkHeightFor((float)ChCnTdxhgr.mfbEEDdZGB(var1, this.fIfZzmTVdt, this.fjUWHzoTeX, 41L));
               }
            }
         }
      }
   }

   public static final class NbSwRQLmwp {
      public CdWbeBQrIi fuFXyzBszB;
      public boolean fhXHMShIWx;
      public boolean trunk;
      public int fPCuoocQnF;
      public int fHpTDYaWTG;
      public int fRnrVdgejS;
      public CMlVTAbKUC.NhSOjnmmxT fEMLhMukTy;
      public int fIyMykpLej;
      public BlockState ground;
      private ChCnTdxhgr.NkkaCWtShD fSWZDWwaqG;
      private int fJASUgMAYG;
      private static final int fKPYCHkyGz = 1024;
      private final long[] fvXfyViznJ = new long[1024];
      private final ChCnTdxhgr.NkkaCWtShD[] fWpCEdCoHO = new ChCnTdxhgr.NkkaCWtShD[1024];
      private final int[] fhUWomCZib = new int[1024];

      int mzgDLtqtVc(ChCnTdxhgr.NkkaCWtShD var1) {
         if (var1 != this.fSWZDWwaqG) {
            this.fJASUgMAYG = ChCnTdxhgr.maACJBVnqw(var1);
            this.fSWZDWwaqG = var1;
         }

         return this.fJASUgMAYG;
      }

      int mzBGlamLFO(long var1, int var3, int var4, ChCnTdxhgr.NkkaCWtShD var5) {
         long var6 = (long)var3 << 32 | var4 & 4294967295L;
         int var8 = (int)(var6 * -7046029254386353131L >>> 54);
         if (this.fWpCEdCoHO[var8] != var5 || this.fvXfyViznJ[var8] != var6) {
            this.fvXfyViznJ[var8] = var6;
            this.fWpCEdCoHO[var8] = var5;
            this.fhUWomCZib[var8] = ChCnTdxhgr.msQivTEMdc(var1, var3, var4, var5);
         }

         return this.fhUWomCZib[var8];
      }

      void clear() {
         this.fhXHMShIWx = false;
         this.trunk = false;
         this.fuFXyzBszB = null;
         this.fEMLhMukTy = null;
         this.ground = null;
      }

      int top() {
         return this.fEMLhMukTy != null ? this.fIyMykpLej + this.fEMLhMukTy.top() : this.fRnrVdgejS;
      }
   }

   public static final class NefQPhwhZm {
      private int fplCIqVYgk;
      private int fJiIaurlNo;
      private int fdNNtNpzMH;
      private boolean fhRTJcJYbg;
      private boolean built;
      private int[] first = new int[0];
      private int[] ftGzSwuxlP = new int[0];
      private ChCnTdxhgr.NVvPjnPTvB[] trees = new ChCnTdxhgr.NVvPjnPTvB[4096];
      private int[] fRmeKlRkSw = new int[4096];
      private int fFlBCsijho;

      public void mxnKvxtleG(int var1, int var2, int var3) {
         this.fplCIqVYgk = var1;
         this.fJiIaurlNo = var2;
         this.fdNNtNpzMH = var3;
         this.fhRTJcJYbg = true;
         this.built = false;
      }

      public void mBrkMDsCYR() {
         this.fhRTJcJYbg = false;
      }

      boolean mhleikPAhb(int var1, int var2) {
         return this.fhRTJcJYbg
            && var1 >= this.fplCIqVYgk
            && var1 < this.fplCIqVYgk + this.fdNNtNpzMH
            && var2 >= this.fJiIaurlNo
            && var2 < this.fJiIaurlNo + this.fdNNtNpzMH;
      }

      boolean mYzcHpWtUn(long var1, ChCnTdxhgr.NALvVqxbyA var3, ChCnTdxhgr.NbSwRQLmwp var4, int var5, int var6, int var7, boolean var8) {
         if (!this.built) {
            this.mfAWKFPLmD(var1, var3);
         }

         for (int var9 = this.first[(var6 - this.fJiIaurlNo) * this.fdNNtNpzMH + var5 - this.fplCIqVYgk]; var9 >= 0; var9 = this.fRmeKlRkSw[var9]) {
            ChCnTdxhgr.NVvPjnPTvB var10 = this.trees[var9];
            float var11 = maAYgHrWEE(var5, var6, var10.fIfZzmTVdt, var10.fjUWHzoTeX);
            int var12 = ChCnTdxhgr.mtosSRDedq();
            if (!(var11 > (float)var7 * var7) && (!(var11 > var12 * var12) || var10.fNDhOYAuok.floats()) && (!var8 || !var10.fNDhOYAuok.floats())) {
               ChCnTdxhgr.mNAmZnPWzg(
                  var4, var10.fNDhOYAuok, var10.ffrRVXYsPw, var10.fOHojXwOKU, var10.base, var10.fNkmGWvoAa, var5, var6, var10.feMlJakmtc, var10.fADbhdTKlX
               );
            }
         }

         return var4.fhXHMShIWx;
      }

      private void mfAWKFPLmD(long var1, ChCnTdxhgr.NALvVqxbyA var3) {
         this.built = true;
         int var4 = this.fdNNtNpzMH * this.fdNNtNpzMH;
         if (this.first.length < var4) {
            this.first = new int[var4];
            this.ftGzSwuxlP = new int[var4];
         }

         Arrays.fill(this.first, 0, var4, -1);
         this.fFlBCsijho = 0;
         ChCnTdxhgr.NsBOTGVOEy var5 = var3.placements();
         int var6 = ChCnTdxhgr.mtosSRDedq();
         int var7 = Math.max(var6, ChCnTdxhgr.mOaJdIZKCB());
         int var8 = var7 + 2;
         int var9 = Math.floorDiv(this.fplCIqVYgk - var8, 5);
         int var10 = Math.floorDiv(this.fplCIqVYgk + this.fdNNtNpzMH - 1 + var8, 5);
         int var11 = Math.floorDiv(this.fJiIaurlNo - var8, 5);
         int var12 = Math.floorDiv(this.fJiIaurlNo + this.fdNNtNpzMH - 1 + var8, 5);

         for (int var13 = var11; var13 <= var12; var13++) {
            for (int var14 = var9; var14 <= var10; var14++) {
               float var15 = maAYgHrWEE(
                  J17.clamp(var14 * 5, this.fplCIqVYgk, this.fplCIqVYgk + this.fdNNtNpzMH - 1),
                  J17.clamp(var13 * 5, this.fJiIaurlNo, this.fJiIaurlNo + this.fdNNtNpzMH - 1),
                  var14,
                  var13
               );
               if (!(var15 > (float)var7 * var7)) {
                  boolean var16 = var15 > var6 * var6;
                  if (!var16 || !(ChCnTdxhgr.mfbEEDdZGB(var1, var14, var13, 7L) >= ChCnTdxhgr.fCKKhNFOIv)) {
                     ChCnTdxhgr.NVvPjnPTvB var17 = var5.muVYVVhyiZ(var1, var14, var13, var3);
                     if (var17.fpwEUXOOTn && (!var16 || var17.fNDhOYAuok.floats())) {
                        var17.anchor(var1, var3);
                        if (!var17.fwwHVIMLQE) {
                           this.cover(var17, var14, var13, var7);
                        }
                     }
                  }
               }
            }
         }
      }

      private void cover(ChCnTdxhgr.NVvPjnPTvB var1, int var2, int var3, int var4) {
         int var5 = var1.ffrRVXYsPw != null ? var1.ffrRVXYsPw.mUHAdTymVC() : (int)Math.ceil(var1.fNDhOYAuok.canopyRadius()) + 1;
         int var6 = var1.fNDhOYAuok.floats() ? var4 : ChCnTdxhgr.mtosSRDedq();
         int var7 = var6 + 2;
         int var8 = Math.max(Math.max(var1.feMlJakmtc - var5, var2 * 5 - var7), this.fplCIqVYgk);
         int var9 = Math.min(Math.min(var1.feMlJakmtc + var5, var2 * 5 + var7), this.fplCIqVYgk + this.fdNNtNpzMH - 1);
         int var10 = Math.max(Math.max(var1.fADbhdTKlX - var5, var3 * 5 - var7), this.fJiIaurlNo);
         int var11 = Math.min(Math.min(var1.fADbhdTKlX + var5, var3 * 5 + var7), this.fJiIaurlNo + this.fdNNtNpzMH - 1);

         for (int var12 = var10; var12 <= var11; var12++) {
            for (int var13 = var8; var13 <= var9; var13++) {
               if (!(maAYgHrWEE(var13, var12, var2, var3) > (float)var6 * var6) && mpmGdokqZg(var1, var13, var12)) {
                  this.mmbOADXIse(var13, var12, var1);
               }
            }
         }
      }

      private void mmbOADXIse(int var1, int var2, ChCnTdxhgr.NVvPjnPTvB var3) {
         if (this.fFlBCsijho == this.trees.length) {
            this.trees = Arrays.copyOf(this.trees, this.fFlBCsijho * 2);
            this.fRmeKlRkSw = Arrays.copyOf(this.fRmeKlRkSw, this.fFlBCsijho * 2);
         }

         int var4 = (var2 - this.fJiIaurlNo) * this.fdNNtNpzMH + var1 - this.fplCIqVYgk;
         this.trees[this.fFlBCsijho] = var3;
         this.fRmeKlRkSw[this.fFlBCsijho] = -1;
         if (this.first[var4] < 0) {
            this.first[var4] = this.fFlBCsijho;
         } else {
            this.fRmeKlRkSw[this.ftGzSwuxlP[var4]] = this.fFlBCsijho;
         }

         this.ftGzSwuxlP[var4] = this.fFlBCsijho++;
      }

      private static float maAYgHrWEE(int var0, int var1, int var2, int var3) {
         float var4 = Math.max(0, Math.abs(var0 - var2 * 5) - 2);
         float var5 = Math.max(0, Math.abs(var1 - var3 * 5) - 2);
         return var4 * var4 + var5 * var5;
      }

      private static boolean mpmGdokqZg(ChCnTdxhgr.NVvPjnPTvB var0, int var1, int var2) {
         if (var0.ffrRVXYsPw != null) {
            return var0.ffrRVXYsPw.mPizuLrstE(var0.fOHojXwOKU, var1 - var0.feMlJakmtc, var2 - var0.fADbhdTKlX) != null;
         }

         float var3 = var1 - var0.feMlJakmtc;
         float var4 = var2 - var0.fADbhdTKlX;
         float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
         float var6 = var0.fNDhOYAuok.canopyTopAt(var5);
         boolean var7 = var5 < 0.75F;
         return !(var6 < 0.0F) || var7;
      }
   }

   public record NkkaCWtShD(
      double treesPerChunk, CdWbeBQrIi[] species, double[] cumulative, float maxReach, int[] lowest, int[] highest, CMbyHNvHHS.NeKLDOdVWW noise
   ) {
      public static ChCnTdxhgr.NkkaCWtShD of(double var0, CdWbeBQrIi[] var2, double[] var3) {
         int[] var4 = new int[var2.length];
         int[] var5 = new int[var2.length];
         Arrays.fill(var4, Integer.MIN_VALUE);
         Arrays.fill(var5, Integer.MAX_VALUE);
         return of(var0, var2, var3, var4, var5);
      }

      public static ChCnTdxhgr.NkkaCWtShD of(double var0, CdWbeBQrIi[] var2, double[] var3, int[] var4, int[] var5) {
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

         for (CdWbeBQrIi var17 : var2) {
            var21 = Math.max(var21, var17.canopyRadius());
            if (!var17.floats()) {
               var12 = Math.max(var12, var17.canopyRadius());
            }

            var13 |= var17.floats();
         }

         int var22 = Math.min(ChCnTdxhgr.fpDgjSpkYl, (int)Math.ceil(var12) + 2);
         if (var0 > 0.0 && var22 > ChCnTdxhgr.fDUEoCMBkC) {
            ChCnTdxhgr.fDUEoCMBkC = var22;
            SeedGenCore.LOGGER.info("SGVK D0070 {} {}", var22, Arrays.toString(var2));
         }

         ChCnTdxhgr.NkkaCWtShD var23 = new ChCnTdxhgr.NkkaCWtShD(var0, var2, var18, var21 + 2.0F, var4, var5, null);
         if (var13) {
            ChCnTdxhgr.fCKKhNFOIv = Math.max(ChCnTdxhgr.fCKKhNFOIv, var23.cellProbability());
         }

         return var23;
      }

      public ChCnTdxhgr.NkkaCWtShD scaled(ToDoubleFunction<CdWbeBQrIi> var1) {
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

      public static ChCnTdxhgr.NkkaCWtShD single(double var0, CdWbeBQrIi var2) {
         return of(var0, new CdWbeBQrIi[]{var2}, new double[]{1.0});
      }

      CdWbeBQrIi pick(double var1) {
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

      public ChCnTdxhgr.NkkaCWtShD withNoise(CMbyHNvHHS.NeKLDOdVWW var1) {
         return var1 == this.noise
            ? this
            : new ChCnTdxhgr.NkkaCWtShD(this.treesPerChunk, this.species, this.cumulative, this.maxReach, this.lowest, this.highest, var1);
      }

      double cellProbabilityAt(int var1, int var2) {
         if (this.noise == null) {
            return this.cellProbability();
         }

         double var3 = this.noise.count(var1, var2) / Math.max(1.0E-6, this.noise.mean());
         return Math.min(0.9, this.treesPerChunk * var3 * 0.09765625);
      }
   }

   public static final class NsBOTGVOEy {
      private static final int SLOTS = 4096;
      private final ChCnTdxhgr.NVvPjnPTvB[] ftzsUIFRsW = new ChCnTdxhgr.NVvPjnPTvB[4096];

      public NsBOTGVOEy() {
         for (int var1 = 0; var1 < 4096; var1++) {
            this.ftzsUIFRsW[var1] = new ChCnTdxhgr.NVvPjnPTvB();
         }
      }

      ChCnTdxhgr.NVvPjnPTvB muVYVVhyiZ(long var1, int var3, int var4, ChCnTdxhgr.NALvVqxbyA var5) {
         ChCnTdxhgr.NVvPjnPTvB var6 = this.ftzsUIFRsW[var3 & 63 | (var4 & 63) << 6];
         if (!var6.fSBaBxjdol || var6.fIfZzmTVdt != var3 || var6.fjUWHzoTeX != var4) {
            var6.mrbWejShqk(var1, var3, var4, var5);
         }

         return var6;
      }
   }
}
