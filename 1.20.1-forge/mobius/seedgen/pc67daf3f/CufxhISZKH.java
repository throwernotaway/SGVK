package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CufxhISZKH {
   private static final int fbJzLBxLQu = 4;
   private static final int fODMvvyNmm = 15;
   private static final double fnFRGwejef = 1.0E-4;
   private static final int fwqPdZqHJK = 96;
   private static final int fwUJrDLfeL = 56;
   private static final int fPWQoCHNCJ = 256;
   private static final double fSykcaDdvO = 23.4375;
   private static final double feHZxGNyAq = 1.5;
   private static final int fHszZqGkwJ = 4;
   private static final AtomicLong fYjcWexMIi = new AtomicLong();
   private static final AtomicLong fpULfBckpM = new AtomicLong();
   private static final AtomicLong fLEJwWVCEC = new AtomicLong();
   private static final AtomicInteger fQeQpZywDx = new AtomicInteger();
   private static final AtomicInteger fCUGmNqytQ = new AtomicInteger(Integer.MIN_VALUE);
   private static final AtomicInteger fVzKOtuwwG = new AtomicInteger(Integer.MAX_VALUE);
   private static final AtomicLong fbzGKDyvaR = new AtomicLong();
   private static final AtomicLong fHKreDLbjv = new AtomicLong();
   private static final AtomicLong ffgDyHBaQX = new AtomicLong();
   private static final AtomicLong fcpTdPFAhF = new AtomicLong();
   private static final AtomicLong fcNfJUyjeQ = new AtomicLong();
   private static final int flhzuFUVAm = 8;
   private static final int flAQxoBJwe = 12;
   private static final ThreadLocal<int[]> fPTfswQdBI = ThreadLocal.withInitial(() -> new int[24]);
   private static final int fYtmwgdvds = 24;
   private static final ThreadLocal<CbtZMaEVcB> fijCyDrpiy = ThreadLocal.withInitial(() -> new CbtZMaEVcB(0, 15, Integer.MAX_VALUE));

   public static int mwFbLXwsyM(double var0) {
      double var2 = var0 + 1.5;
      if (var2 <= 0.0) {
         return 60;
      }

      int var4 = 60 + (int)Math.ceil(256.0 * var2 / (23.4375 + var2));
      return Math.min(var4, 96);
   }

   private CufxhISZKH() {
   }

   public static String mehveBpBel() {
      int var0 = fCUGmNqytQ.get();
      int var1 = fVzKOtuwwG.get();
      return String.format(
         "end: %d/%d sections empty, %d void skipped, %d wrong of %d checked, ceiling %d wrong of %d (worst %d blocks), islands y%s..y%s",
         fcNfJUyjeQ.get(),
         fcpTdPFAhF.get(),
         fbzGKDyvaR.get(),
         ffgDyHBaQX.get(),
         fHKreDLbjv.get(),
         fLEJwWVCEC.get(),
         fpULfBckpM.get(),
         fQeQpZywDx.get(),
         var1 == Integer.MAX_VALUE ? "?" : Integer.toString(var1),
         var0 == Integer.MIN_VALUE ? "?" : Integer.toString(var0)
      );
   }

   public static boolean mUWzNGtEyD(
      CHGMGBDNqn var0, long var1, int var3, int var4, int var5, int var6, CHPOmrGmcY var7, CxhOUXETll var8, boolean var9, boolean var10
   ) {
      fcpTdPFAhF.incrementAndGet();
      if (var10) {
         return false;
      }

      if (var7.mayReach(var3, var4, var5)) {
         return false;
      }

      double var11 = -0.84365;
      if (var6 >= 8) {
         for (int var13 = var3; var13 < var3 + var5; var13 += var6) {
            for (int var14 = var4; var14 < var4 + var5; var14 += var6) {
               if (var0.mMonSiLvOc(var13, var14) > var11) {
                  return false;
               }
            }
         }
      } else {
         int var19 = var3 / 8;
         int var20 = (var3 + var5 - 1) / 8;
         int var15 = var4 / 8;
         int var16 = (var4 + var5 - 1) / 8;

         for (int var17 = var19; var17 <= var20; var17++) {
            for (int var18 = var15; var18 <= var16; var18++) {
               if (var0.mMonSiLvOc(var17 * 8, var18 * 8) > var11) {
                  return false;
               }
            }
         }
      }

      fcNfJUyjeQ.incrementAndGet();
      return true;
   }

   public static boolean mihmmLvTUb(
      CbtZMaEVcB var0,
      CHGMGBDNqn var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      BlockState var9,
      BlockState var10,
      Holder<Biome> var11,
      CHPOmrGmcY var12,
      CkLwDlMtwl.NzfELDLRPk var13,
      CufxhISZKH.NFsEcGNlLJ var14,
      CdsZevemoJ var15,
      CxhOUXETll var16,
      CufxhISZKH.NdYHuZihcE var17,
      boolean var18,
      CMlVTAbKUC.NhSOjnmmxT var19,
      int var20,
      CMlVTAbKUC.NhSOjnmmxT var21,
      CJXfFzCZTL var22
   ) {
      int var23 = var12.pillarTopAt(var4, var5);
      if (var23 > var6) {
         int var31 = Math.min(var23, var7 - 1);
         var0.mEURCnSIDV(0, var31 - var6, var9, var11, 15);
         mUMUmGKbbj(var0, var31, var7, var6, var10, var11);
         return true;
      }

      if (var18) {
         return mAsjDQYyNg(var0, var1, var2, var4, var5, var6, var7, var8, var10, var11, var13, var14, var15, var16, var17, var19, var20, var21, var22);
      }

      double var24 = var1.mMonSiLvOc(var4, var5);
      if (var24 <= -0.84365) {
         fbzGKDyvaR.incrementAndGet();
         if ((fbzGKDyvaR.get() & 1023L) == 0L) {
            fHKreDLbjv.incrementAndGet();
            if (var1.mlGqtPQjGx(var4, var5) >= var6) {
               ffgDyHBaQX.incrementAndGet();
            }
         }

         return msnDlnYbVk(var0, var1, var2, var4, var5, var6, var7, var10, var11, var13, var14, var15, var16, var19, var20);
      } else {
         int var26 = var1.meptyHuJlH(var4, var5, mwFbLXwsyM(var24));
         if ((fYjcWexMIi.incrementAndGet() & 4095L) == 0L) {
            fpULfBckpM.incrementAndGet();
            int var27 = var1.mlGqtPQjGx(var4, var5);
            if (var27 != var26) {
               fLEJwWVCEC.incrementAndGet();
               fQeQpZywDx.accumulateAndGet(Math.abs(var27 - var26), Math::max);
            }
         }

         if (var26 < var6) {
            return msnDlnYbVk(var0, var1, var2, var4, var5, var6, var7, var10, var11, var13, var14, var15, var16, var19, var20);
         }

         var26 = Mth.m_14045_(var26, var6, var7 - 2);
         int var33 = Mth.m_14045_(var1.mazFSgYAPw(var4, var5, var26), var6, var26);
         fCUGmNqytQ.accumulateAndGet(var26, Math::max);
         fVzKOtuwwG.accumulateAndGet(var33, Math::min);
         mUMUmGKbbj(var0, var6, var33, var6, var10, var11);
         mleoPeZYuL(var0, var33, var26, var4, var5, var6, var8, var11, var14, var17, var21);
         int var28 = mevOqePumm(var0, var21, var26 + 1, var6, var7, var10, var11, var14);
         boolean var29 = var17 != null && var17.biome != null;
         boolean var30 = mutZeOBnPd(var13, var19, var20);
         if (!var30) {
            var30 = CkLwDlMtwl.sample(
                  var2,
                  var1,
                  var16,
                  var4,
                  var5,
                  var13,
                  var15.trees() && (!var29 || CkLwDlMtwl.mgSvJggfFO(var17.biome)),
                  var15.structures(),
                  var29 ? var17.biome : null
               )
               && var13.fvyKYvxzHV != null;
         }

         if (!var30 && var29 && var15.trees()) {
            var30 = var17.mfUJlbdzOF(var2, var4, var5, var13);
         }

         if (var30) {
            var28 = mCkVtgBtFk(var0, var13, var6, var7, var28, var10, var14, var11);
         }

         mUMUmGKbbj(var0, var28, var7, var6, var10, var11);
         return true;
      }
   }

   private static boolean mutZeOBnPd(CkLwDlMtwl.NzfELDLRPk var0, CMlVTAbKUC.NhSOjnmmxT var1, int var2) {
      if (var1 == null) {
         return false;
      }

      var0.clear();
      var0.fvyKYvxzHV = var1;
      var0.base = var2;
      return true;
   }

   private static void mleoPeZYuL(
      CbtZMaEVcB var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      BlockState var6,
      Holder<Biome> var7,
      CufxhISZKH.NFsEcGNlLJ var8,
      CufxhISZKH.NdYHuZihcE var9,
      CMlVTAbKUC.NhSOjnmmxT var10
   ) {
      BlockState var11 = mCFggzTyhj(var10, var2, var5);
      BlockState var12 = mCFggzTyhj(var10, var2 - 1, var5);
      if ((var9 == null || var9.rule == null) && var11 == null && var12 == null) {
         var0.mEURCnSIDV(var1 - var5, var2 - var5 + 1, var6, var7, 15);
      } else {
         int var13 = var2 - var1 + 1;
         BlockState var14 = var11 != null
            ? var8.wrap(var11)
            : (var9 != null && var9.rule != null ? var9.mLjQlHuBCF(var8, var3, var2, var4, 1, var13, var6) : var6);
         BlockState var15 = var12 != null
            ? var8.wrap(var12)
            : (var9 != null && var9.rule != null ? var9.mLjQlHuBCF(var8, var3, var2 - 1, var4, 2, Math.max(1, var13 - 1), var6) : var6);
         int var16 = Math.max(var1, var2 - 4);
         if (var16 > var1) {
            var0.mEURCnSIDV(var1 - var5, var16 - var5, var6, var7, 15);
         }

         if (var2 > var16) {
            var0.mEURCnSIDV(var16 - var5, var2 - var5, var15, var7, 15);
         }

         var0.mEURCnSIDV(var2 - var5, var2 - var5 + 1, var14, var7, 15);
      }
   }

   private static int mwSsatMUFU(
      CbtZMaEVcB var0, ChCnTdxhgr.NbSwRQLmwp var1, int var2, int var3, int var4, BlockState var5, CufxhISZKH.NFsEcGNlLJ var6, Holder<Biome> var7
   ) {
      if (var1 != null && var1.fuFXyzBszB != null) {
         if (var1.trunk) {
            int var8 = Math.min(var1.fPCuoocQnF, var3 - 1);
            if (var8 > var4) {
               var0.mEURCnSIDV(var4 - var2, var8 - var2, var6.wrap(var1.fuFXyzBszB.log()), var7, 15);
               var4 = var8;
            }
         }

         int var10 = Math.max(var4, var1.fHpTDYaWTG);
         int var9 = Math.min(var3 - 1, var1.fRnrVdgejS);
         if (var9 > var10) {
            mUMUmGKbbj(var0, var4, var10, var2, var5, var7);
            var0.mEURCnSIDV(var10 - var2, var9 - var2, var6.wrap(var1.fuFXyzBszB.leaves()), var7, 15);
            var4 = var9;
         }

         return var4;
      } else {
         return var4;
      }
   }

   private static BlockState mCFggzTyhj(CMlVTAbKUC.NhSOjnmmxT var0, int var1, int var2) {
      if (var0 == null) {
         return null;
      }

      int var3 = var1 - var2;

      for (CMlVTAbKUC.NPFGPetUSB var7 : var0.spans()) {
         if (var3 >= var7.bottom() && var3 < var7.top()) {
            return var7.state();
         }
      }

      return null;
   }

   static int mevOqePumm(
      CbtZMaEVcB var0, CMlVTAbKUC.NhSOjnmmxT var1, int var2, int var3, int var4, BlockState var5, Holder<Biome> var6, CufxhISZKH.NFsEcGNlLJ var7
   ) {
      if (var1 == null) {
         return var2;
      }

      for (CMlVTAbKUC.NPFGPetUSB var11 : var1.spans()) {
         int var12 = var11.bottom() + var3;
         int var13 = Math.min(var4 - 1, var11.top() + var3);
         if (var13 > var2) {
            if (var12 > var2) {
               mUMUmGKbbj(var0, var2, var12, var3, var5, var6);
               var2 = var12;
            }

            var0.mEURCnSIDV(var2 - var3, var13 - var3, var7.wrap(var11.state()), var6, 15);
            var2 = var13;
         }
      }

      return var2;
   }

   private static boolean mAsjDQYyNg(
      CbtZMaEVcB var0,
      CHGMGBDNqn var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      BlockState var9,
      Holder<Biome> var10,
      CkLwDlMtwl.NzfELDLRPk var11,
      CufxhISZKH.NFsEcGNlLJ var12,
      CdsZevemoJ var13,
      CxhOUXETll var14,
      CufxhISZKH.NdYHuZihcE var15,
      CMlVTAbKUC.NhSOjnmmxT var16,
      int var17,
      CMlVTAbKUC.NhSOjnmmxT var18,
      CJXfFzCZTL var19
   ) {
      int[] var20 = fPTfswQdBI.get();
      int var21 = var19 != null ? var19.mNGwFUsAtd(var4, var5, var20) : mWHsCGLexx(var1, var4, var5, var6, Math.min(var7, var1.maxY()), var20);
      if (var21 == 0) {
         return msnDlnYbVk(var0, var1, var2, var4, var5, var6, var7, var9, var10, var11, var12, var13, var14, var16, var17);
      }

      int var22 = var6;

      for (int var23 = 0; var23 < var21; var23++) {
         int var24 = Math.max(var22, var20[2 * var23]);
         int var25 = Math.min(var20[2 * var23 + 1], var7 - 2);
         if (var25 >= var24) {
            mUMUmGKbbj(var0, var22, var24, var6, var9, var10);
            mleoPeZYuL(var0, var24, var25, var4, var5, var6, var8, var10, var12, var15, var23 == var21 - 1 ? var18 : null);
            var22 = var25 + 1;
            fCUGmNqytQ.accumulateAndGet(var25, Math::max);
            fVzKOtuwwG.accumulateAndGet(var24, Math::min);
         }
      }

      var22 = mevOqePumm(var0, var18, var22, var6, var7, var9, var10, var12);
      boolean var27 = var15 != null && var15.biome != null;
      boolean var28 = mutZeOBnPd(var11, var16, var17);
      if (!var28) {
         var28 = CkLwDlMtwl.sample(
               var2,
               var1,
               var14,
               var4,
               var5,
               var11,
               var13.trees() && (!var27 || CkLwDlMtwl.mgSvJggfFO(var15.biome)),
               var13.structures(),
               var27 ? var15.biome : null
            )
            && var11.fvyKYvxzHV != null;
      }

      if (!var28 && var27 && var13.trees()) {
         var28 = var15.mfUJlbdzOF(var2, var4, var5, var11);
      }

      if (var28) {
         var22 = mCkVtgBtFk(var0, var11, var6, var7, var22, var9, var12, var10);
      }

      mUMUmGKbbj(var0, var22, var7, var6, var9, var10);
      return true;
   }

   private static int mWHsCGLexx(CHGMGBDNqn var0, int var1, int var2, int var3, int var4, int[] var5) {
      int var6 = Math.max(1, var0.mqiBSlFhgi());
      int var7 = var4 - 1;
      int var8 = 0;
      int var9 = var3;
      boolean var10 = var0.mwDwlsQVPm(var1, var3, var2);
      int var11 = var3;

      while (var9 < var7) {
         int var12 = Math.min(var9 + var6, var7);
         boolean var13 = var0.mwDwlsQVPm(var1, var12, var2);
         if (var13 != var10) {
            int var14 = myEPzTtPGh(var0, var1, var2, var9, var12, var10);
            if (var10) {
               var8 = mSFvpYxReU(var5, var8, var11, var14 - 1);
            } else {
               var11 = var14;
            }

            var10 = var13;
         }

         var9 = var12;
      }

      if (var10) {
         var8 = mSFvpYxReU(var5, var8, var11, var7);
      }

      return var8;
   }

   static int mkBhtRlIyl(CHGMGBDNqn var0, int var1, int var2, int var3, int var4, int[] var5) {
      return mWHsCGLexx(var0, var1, var2, var3, var4, var5);
   }

   private static int mSFvpYxReU(int[] var0, int var1, int var2, int var3) {
      if (var1 == 12) {
         System.arraycopy(var0, 2, var0, 0, var0.length - 2);
         var1--;
      }

      var0[2 * var1] = var2;
      var0[2 * var1 + 1] = var3;
      return var1 + 1;
   }

   private static int myEPzTtPGh(CHGMGBDNqn var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var3;
      int var7 = var4;

      while (var7 - var6 > 1) {
         int var8 = var6 + (var7 - var6 >> 1);
         if (var0.mwDwlsQVPm(var1, var8, var2) == var5) {
            var6 = var8;
         } else {
            var7 = var8;
         }
      }

      return var7;
   }

   private static boolean msnDlnYbVk(
      CbtZMaEVcB var0,
      CHGMGBDNqn var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      Holder<Biome> var9,
      CkLwDlMtwl.NzfELDLRPk var10,
      CufxhISZKH.NFsEcGNlLJ var11,
      CdsZevemoJ var12,
      CxhOUXETll var13,
      CMlVTAbKUC.NhSOjnmmxT var14,
      int var15
   ) {
      int var16 = var6;
      boolean var17 = false;
      if (mutZeOBnPd(var10, var14, var15)) {
         int var18 = mCkVtgBtFk(var0, var10, var6, var7, var6, var8, var11, var9);
         var17 = var18 != var6;
         var16 = var18;
      }

      mUMUmGKbbj(var0, var16, var7, var6, var8, var9);
      return var17;
   }

   private static void mUMUmGKbbj(CbtZMaEVcB var0, int var1, int var2, int var3, BlockState var4, Holder<Biome> var5) {
      if (var2 > var1) {
         var0.mEURCnSIDV(var1 - var3, var2 - var3, var4, var5, 15);
      }
   }

   private static int mCkVtgBtFk(
      CbtZMaEVcB var0, CkLwDlMtwl.NzfELDLRPk var1, int var2, int var3, int var4, BlockState var5, CufxhISZKH.NFsEcGNlLJ var6, Holder<Biome> var7
   ) {
      if (var1.fvyKYvxzHV == null) {
         return mwSsatMUFU(var0, var1.fSZVHjgjwF, var2, var3, var4, var5, var6, var7);
      }

      int var8 = var4;
      CbtZMaEVcB var9 = null;
      int var10 = var1.base + var1.fvyKYvxzHV.spans()[0].bottom();
      if (var10 < var4) {
         int var11 = Math.max(var10, var4 - 24);
         var9 = fijCyDrpiy.get();
         var9.clear();

         for (int var12 = 0; var12 < var0.count(); var12++) {
            if (var0.top(var12) > var11 - var2) {
               var9.mbRjKpuDpv(
                  Math.max(var11 - var2, var0.maXKElgpKA(var12)),
                  var0.top(var12),
                  var0.state(var12),
                  var0.mRrcQXCDOe(var12),
                  var0.mbifFCStvl(var12) >> 4,
                  var0.mbifFCStvl(var12) & 15
               );
            }
         }

         var0.moaNYXrzoP(var11 - var2);
         var4 = var11;
      }

      for (CMlVTAbKUC.NPFGPetUSB var14 : var1.fvyKYvxzHV.spans()) {
         int var15 = Math.max(var4, var1.base + var14.bottom());
         int var16 = Math.min(var3 - 1, var1.base + var14.top());
         if (var16 > var15) {
            var4 = mpLCUdSUyz(var0, var9, var4, Math.min(var15, var8), var2, var5, var7);
            mUMUmGKbbj(var0, var4, var15, var2, var5, var7);
            var0.mEURCnSIDV(var15 - var2, var16 - var2, var6.wrap(var14.state()), var7, 15);
            var4 = var16;
         }
      }

      return mpLCUdSUyz(var0, var9, var4, var8, var2, var5, var7);
   }

   private static int mpLCUdSUyz(CbtZMaEVcB var0, CbtZMaEVcB var1, int var2, int var3, int var4, BlockState var5, Holder<Biome> var6) {
      if (var1 == null) {
         return var2;
      }

      for (int var7 = 0; var7 < var1.count() && var2 < var3; var7++) {
         int var8 = Math.max(var2, var1.maXKElgpKA(var7) + var4);
         int var9 = Math.min(var3, var1.top(var7) + var4);
         if (var9 > var8) {
            mUMUmGKbbj(var0, var2, var8, var4, var5, var6);
            var0.mbRjKpuDpv(var8 - var4, var9 - var4, var1.state(var7), var1.mRrcQXCDOe(var7), var1.mbifFCStvl(var7) >> 4, var1.mbifFCStvl(var7) & 15);
            var2 = var9;
         }
      }

      return var2;
   }

   static void mjcvCQVcOy(
      CHGMGBDNqn var0, CJXfFzCZTL var1, int var2, int var3, int var4, Holder<Biome> var5, CdgybSMueM.NRiCKSPyGn var6, BlockState var7, BlockState[] var8
   ) {
      Arrays.fill(var8, null);
      int[] var9 = fPTfswQdBI.get();
      int var10 = var1.mNGwFUsAtd(var2, var3, var9);

      for (int var11 = 0; var11 < var10; var11++) {
         int var12 = Math.max(var4, var9[2 * var11]);
         int var13 = Math.min(var9[2 * var11 + 1], var4 + var8.length - 1);

         for (int var14 = var12; var14 <= var13; var14++) {
            int var15 = var13 - var14 + 1;
            BlockState var16 = var6 != null && var15 <= 8 ? var6.mfmMOkSjTV(var5, var2, var14, var3, var15, var14 - var12 + 1, Integer.MIN_VALUE) : null;
            var8[var14 - var4] = var16 == null ? var7 : var16;
         }
      }
   }

   public interface NFsEcGNlLJ {
      BlockState wrap(BlockState var1);
   }

   public static final class NdYHuZihcE implements ChCnTdxhgr.NALvVqxbyA {
      private final CxhOUXETll ground;
      private final COKWTYabJP biomes;
      private final ChCnTdxhgr.NbSwRQLmwp flGGOCRbUa = new ChCnTdxhgr.NbSwRQLmwp();
      public CdgybSMueM.NRiCKSPyGn rule;
      public Holder<Biome> biome;

      public NdYHuZihcE(CxhOUXETll var1, COKWTYabJP var2) {
         this.ground = var1;
         this.biomes = var2;
      }

      @Override
      public int surfaceTopAt(int var1, int var2) {
         int var3 = this.ground.mqMkWSxvvf(var1, var2);
         return var3 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var3 + 1;
      }

      @Override
      public int waterTop() {
         return Integer.MIN_VALUE;
      }

      @Override
      public ChCnTdxhgr.NkkaCWtShD rulesAt(int var1, int var2) {
         return CrTqrOLcrt.ruleFor(this.biomes.miHHTPxtvS(var1, var2));
      }

      private BlockState mLjQlHuBCF(CufxhISZKH.NFsEcGNlLJ var1, int var2, int var3, int var4, int var5, int var6, BlockState var7) {
         BlockState var8 = this.rule.mfmMOkSjTV(this.biome, var2, var3, var4, var5, var6, Integer.MIN_VALUE);
         return var8 == null ? var7 : var1.wrap(var8);
      }

      private boolean mfUJlbdzOF(long var1, int var3, int var4, CkLwDlMtwl.NzfELDLRPk var5) {
         if (!ChCnTdxhgr.sample(var1, var3, var4, 0, null, this, this.flGGOCRbUa)) {
            return false;
         } else if (this.flGGOCRbUa.fEMLhMukTy != null) {
            var5.fvyKYvxzHV = this.flGGOCRbUa.fEMLhMukTy;
            var5.base = this.flGGOCRbUa.fIyMykpLej;
            return true;
         } else if (this.flGGOCRbUa.fuFXyzBszB != null && this.flGGOCRbUa.fRnrVdgejS > this.flGGOCRbUa.fHpTDYaWTG) {
            var5.fSZVHjgjwF = this.flGGOCRbUa;
            return true;
         } else {
            return false;
         }
      }
   }
}
