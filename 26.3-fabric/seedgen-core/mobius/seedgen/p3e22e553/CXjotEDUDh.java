package mobius.seedgen.p3e22e553;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CXjotEDUDh {
   private static final int fnteNpCjWs = 4;
   private static final int fjYjrBaoDq = 15;
   private static final double fLmdiKuBlE = 1.0E-4;
   private static final int fYjHLOiuFb = 96;
   private static final int fQPjTIUqcR = 56;
   private static final int fOYdVldGKk = 256;
   private static final double fnZfZIXyjf = 23.4375;
   private static final double fvMBZifDcP = 1.5;
   private static final int fqvAlXfSUG = 4;
   private static final AtomicLong fGDcqgxVRO = new AtomicLong();
   private static final AtomicLong fWNxendheP = new AtomicLong();
   private static final AtomicLong fIxKkFgAvq = new AtomicLong();
   private static final AtomicInteger fEwewlOqEe = new AtomicInteger();
   private static final AtomicInteger fYkIzVsIoG = new AtomicInteger(Integer.MIN_VALUE);
   private static final AtomicInteger fvRvNNwsJk = new AtomicInteger(Integer.MAX_VALUE);
   private static final AtomicLong fygtIfnBAz = new AtomicLong();
   private static final AtomicLong fpSbsDbWlI = new AtomicLong();
   private static final AtomicLong fJenBvmgeZ = new AtomicLong();
   private static final AtomicLong fUwsLrJwko = new AtomicLong();
   private static final AtomicLong ftStunDvgu = new AtomicLong();
   private static final int fggeCopDhZ = 8;
   private static final int fYAZxLXVNC = 12;
   private static final ThreadLocal<int[]> fJtYQioiXt = ThreadLocal.withInitial(() -> new int[24]);
   private static final int fqEkNoYvzw = 24;
   private static final ThreadLocal<CuqBXpKLyW> fVYdwZvKBS = ThreadLocal.withInitial(() -> new CuqBXpKLyW(0, 15, Integer.MAX_VALUE));

   public static int mDFlvXLvLF(double var0) {
      double var2 = var0 + 1.5;
      if (var2 <= 0.0) {
         return 60;
      }

      int var4 = 60 + (int)Math.ceil(256.0 * var2 / (23.4375 + var2));
      return Math.min(var4, 96);
   }

   private CXjotEDUDh() {
   }

   public static String marXDgPPMT() {
      int var0 = fYkIzVsIoG.get();
      int var1 = fvRvNNwsJk.get();
      return String.format(
         "end: %d/%d sections empty, %d void skipped, %d wrong of %d checked, ceiling %d wrong of %d (worst %d blocks), islands y%s..y%s",
         ftStunDvgu.get(),
         fUwsLrJwko.get(),
         fygtIfnBAz.get(),
         fJenBvmgeZ.get(),
         fpSbsDbWlI.get(),
         fIxKkFgAvq.get(),
         fWNxendheP.get(),
         fEwewlOqEe.get(),
         var1 == Integer.MAX_VALUE ? "?" : Integer.toString(var1),
         var0 == Integer.MIN_VALUE ? "?" : Integer.toString(var0)
      );
   }

   public static boolean mDBCzijdYe(
      CsHtdNXnNq var0, long var1, int var3, int var4, int var5, int var6, CtsoBAuAFD var7, CEpjSsyrsg var8, boolean var9, boolean var10
   ) {
      fUwsLrJwko.incrementAndGet();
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
               if (var0.mLHresFPUi(var13, var14) > var11) {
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
               if (var0.mLHresFPUi(var17 * 8, var18 * 8) > var11) {
                  return false;
               }
            }
         }
      }

      ftStunDvgu.incrementAndGet();
      return true;
   }

   public static boolean mBmhONBlKM(
      CuqBXpKLyW var0,
      CsHtdNXnNq var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      BlockState var9,
      BlockState var10,
      Holder<Biome> var11,
      CtsoBAuAFD var12,
      CjiHyQVZfn.NVgDaNNtAz var13,
      CXjotEDUDh.NZfoihGcSM var14,
      CGFHpkBWJI var15,
      CEpjSsyrsg var16,
      CXjotEDUDh.NRzWjBAieG var17,
      boolean var18,
      CmcpKDhWuF.NoMJdZqMJx var19,
      int var20,
      CmcpKDhWuF.NoMJdZqMJx var21,
      CPRaRMGbri var22
   ) {
      int var23 = var12.pillarTopAt(var4, var5);
      if (var23 > var6) {
         int var31 = Math.min(var23, var7 - 1);
         var0.miGelfblBT(0, var31 - var6, var9, var11, 15);
         mscLxdVYEb(var0, var31, var7, var6, var10, var11);
         return true;
      }

      if (var18) {
         return mQNpWBnOMv(var0, var1, var2, var4, var5, var6, var7, var8, var10, var11, var13, var14, var15, var16, var17, var19, var20, var21, var22);
      }

      double var24 = var1.mLHresFPUi(var4, var5);
      if (var24 <= -0.84365) {
         fygtIfnBAz.incrementAndGet();
         if ((fygtIfnBAz.get() & 1023L) == 0L) {
            fpSbsDbWlI.incrementAndGet();
            if (var1.mtNgKRcndE(var4, var5) >= var6) {
               fJenBvmgeZ.incrementAndGet();
            }
         }

         return mcYOEXmTiP(var0, var1, var2, var4, var5, var6, var7, var10, var11, var13, var14, var15, var16, var19, var20);
      } else {
         int var26 = var1.msJRYejgwy(var4, var5, mDFlvXLvLF(var24));
         if ((fGDcqgxVRO.incrementAndGet() & 4095L) == 0L) {
            fWNxendheP.incrementAndGet();
            int var27 = var1.mtNgKRcndE(var4, var5);
            if (var27 != var26) {
               fIxKkFgAvq.incrementAndGet();
               fEwewlOqEe.accumulateAndGet(Math.abs(var27 - var26), Math::max);
            }
         }

         if (var26 < var6) {
            return mcYOEXmTiP(var0, var1, var2, var4, var5, var6, var7, var10, var11, var13, var14, var15, var16, var19, var20);
         }

         var26 = Mth.clamp(var26, var6, var7 - 2);
         int var33 = Mth.clamp(var1.mOPEpADCfm(var4, var5, var26), var6, var26);
         fYkIzVsIoG.accumulateAndGet(var26, Math::max);
         fvRvNNwsJk.accumulateAndGet(var33, Math::min);
         mscLxdVYEb(var0, var6, var33, var6, var10, var11);
         mwmsjVuJHr(var0, var33, var26, var4, var5, var6, var8, var11, var14, var17, var21);
         int var28 = mMmHfxBWTY(var0, var21, var26 + 1, var6, var7, var10, var11, var14);
         boolean var29 = var17 != null && var17.biome != null;
         boolean var30 = mXKPlBaZHT(var13, var19, var20);
         if (!var30) {
            var30 = CjiHyQVZfn.sample(
                  var2,
                  var1,
                  var16,
                  var4,
                  var5,
                  var13,
                  var15.trees() && (!var29 || CjiHyQVZfn.mKuQRlhSwF(var17.biome)),
                  var15.structures(),
                  var29 ? var17.biome : null
               )
               && var13.fjGCEcDaeo != null;
         }

         if (!var30 && var29 && var15.trees()) {
            var30 = var17.mInRctAflA(var2, var4, var5, var13);
         }

         if (var30) {
            var28 = mUspMnuTaQ(var0, var13, var6, var7, var28, var10, var14, var11);
         }

         mscLxdVYEb(var0, var28, var7, var6, var10, var11);
         return true;
      }
   }

   private static boolean mXKPlBaZHT(CjiHyQVZfn.NVgDaNNtAz var0, CmcpKDhWuF.NoMJdZqMJx var1, int var2) {
      if (var1 == null) {
         return false;
      }

      var0.clear();
      var0.fjGCEcDaeo = var1;
      var0.base = var2;
      return true;
   }

   private static void mwmsjVuJHr(
      CuqBXpKLyW var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      BlockState var6,
      Holder<Biome> var7,
      CXjotEDUDh.NZfoihGcSM var8,
      CXjotEDUDh.NRzWjBAieG var9,
      CmcpKDhWuF.NoMJdZqMJx var10
   ) {
      BlockState var11 = mbetlfIXiz(var10, var2, var5);
      BlockState var12 = mbetlfIXiz(var10, var2 - 1, var5);
      if ((var9 == null || var9.rule == null) && var11 == null && var12 == null) {
         var0.miGelfblBT(var1 - var5, var2 - var5 + 1, var6, var7, 15);
      } else {
         int var13 = var2 - var1 + 1;
         BlockState var14 = var11 != null
            ? var8.wrap(var11)
            : (var9 != null && var9.rule != null ? var9.mkoLPWtXny(var8, var3, var2, var4, 1, var13, var6) : var6);
         BlockState var15 = var12 != null
            ? var8.wrap(var12)
            : (var9 != null && var9.rule != null ? var9.mkoLPWtXny(var8, var3, var2 - 1, var4, 2, Math.max(1, var13 - 1), var6) : var6);
         int var16 = Math.max(var1, var2 - 4);
         if (var16 > var1) {
            var0.miGelfblBT(var1 - var5, var16 - var5, var6, var7, 15);
         }

         if (var2 > var16) {
            var0.miGelfblBT(var16 - var5, var2 - var5, var15, var7, 15);
         }

         var0.miGelfblBT(var2 - var5, var2 - var5 + 1, var14, var7, 15);
      }
   }

   private static int mwQnDWpSvy(
      CuqBXpKLyW var0, CbYYtQCeyd.NHoXMwxlTG var1, int var2, int var3, int var4, BlockState var5, CXjotEDUDh.NZfoihGcSM var6, Holder<Biome> var7
   ) {
      if (var1 != null && var1.fbmybxPdzU != null) {
         if (var1.trunk) {
            int var8 = Math.min(var1.fhRLAygqDl, var3 - 1);
            if (var8 > var4) {
               var0.miGelfblBT(var4 - var2, var8 - var2, var6.wrap(var1.fbmybxPdzU.log()), var7, 15);
               var4 = var8;
            }
         }

         int var10 = Math.max(var4, var1.fAALvRgPzi);
         int var9 = Math.min(var3 - 1, var1.fmziQFovDW);
         if (var9 > var10) {
            mscLxdVYEb(var0, var4, var10, var2, var5, var7);
            var0.miGelfblBT(var10 - var2, var9 - var2, var6.wrap(var1.fbmybxPdzU.leaves()), var7, 15);
            var4 = var9;
         }

         return var4;
      } else {
         return var4;
      }
   }

   private static BlockState mbetlfIXiz(CmcpKDhWuF.NoMJdZqMJx var0, int var1, int var2) {
      if (var0 == null) {
         return null;
      }

      int var3 = var1 - var2;

      for (CmcpKDhWuF.NKsQsAJLgZ var7 : var0.spans()) {
         if (var3 >= var7.bottom() && var3 < var7.top()) {
            return var7.state();
         }
      }

      return null;
   }

   static int mMmHfxBWTY(
      CuqBXpKLyW var0, CmcpKDhWuF.NoMJdZqMJx var1, int var2, int var3, int var4, BlockState var5, Holder<Biome> var6, CXjotEDUDh.NZfoihGcSM var7
   ) {
      if (var1 == null) {
         return var2;
      }

      for (CmcpKDhWuF.NKsQsAJLgZ var11 : var1.spans()) {
         int var12 = var11.bottom() + var3;
         int var13 = Math.min(var4 - 1, var11.top() + var3);
         if (var13 > var2) {
            if (var12 > var2) {
               mscLxdVYEb(var0, var2, var12, var3, var5, var6);
               var2 = var12;
            }

            var0.miGelfblBT(var2 - var3, var13 - var3, var7.wrap(var11.state()), var6, 15);
            var2 = var13;
         }
      }

      return var2;
   }

   private static boolean mQNpWBnOMv(
      CuqBXpKLyW var0,
      CsHtdNXnNq var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      BlockState var9,
      Holder<Biome> var10,
      CjiHyQVZfn.NVgDaNNtAz var11,
      CXjotEDUDh.NZfoihGcSM var12,
      CGFHpkBWJI var13,
      CEpjSsyrsg var14,
      CXjotEDUDh.NRzWjBAieG var15,
      CmcpKDhWuF.NoMJdZqMJx var16,
      int var17,
      CmcpKDhWuF.NoMJdZqMJx var18,
      CPRaRMGbri var19
   ) {
      int[] var20 = fJtYQioiXt.get();
      int var21 = var19 != null ? var19.mrrhBxgHKz(var4, var5, var20) : mrsbpdczrv(var1, var4, var5, var6, Math.min(var7, var1.maxY()), var20);
      if (var21 == 0) {
         return mcYOEXmTiP(var0, var1, var2, var4, var5, var6, var7, var9, var10, var11, var12, var13, var14, var16, var17);
      }

      int var22 = var6;

      for (int var23 = 0; var23 < var21; var23++) {
         int var24 = Math.max(var22, var20[2 * var23]);
         int var25 = Math.min(var20[2 * var23 + 1], var7 - 2);
         if (var25 >= var24) {
            mscLxdVYEb(var0, var22, var24, var6, var9, var10);
            mwmsjVuJHr(var0, var24, var25, var4, var5, var6, var8, var10, var12, var15, var23 == var21 - 1 ? var18 : null);
            var22 = var25 + 1;
            fYkIzVsIoG.accumulateAndGet(var25, Math::max);
            fvRvNNwsJk.accumulateAndGet(var24, Math::min);
         }
      }

      var22 = mMmHfxBWTY(var0, var18, var22, var6, var7, var9, var10, var12);
      boolean var27 = var15 != null && var15.biome != null;
      boolean var28 = mXKPlBaZHT(var11, var16, var17);
      if (!var28) {
         var28 = CjiHyQVZfn.sample(
               var2,
               var1,
               var14,
               var4,
               var5,
               var11,
               var13.trees() && (!var27 || CjiHyQVZfn.mKuQRlhSwF(var15.biome)),
               var13.structures(),
               var27 ? var15.biome : null
            )
            && var11.fjGCEcDaeo != null;
      }

      if (!var28 && var27 && var13.trees()) {
         var28 = var15.mInRctAflA(var2, var4, var5, var11);
      }

      if (var28) {
         var22 = mUspMnuTaQ(var0, var11, var6, var7, var22, var9, var12, var10);
      }

      mscLxdVYEb(var0, var22, var7, var6, var9, var10);
      return true;
   }

   private static int mrsbpdczrv(CsHtdNXnNq var0, int var1, int var2, int var3, int var4, int[] var5) {
      int var6 = Math.max(1, var0.mAebPbyebc());
      int var7 = var4 - 1;
      int var8 = 0;
      int var9 = var3;
      boolean var10 = var0.mAzSghQgtN(var1, var3, var2);
      int var11 = var3;

      while (var9 < var7) {
         int var12 = Math.min(var9 + var6, var7);
         boolean var13 = var0.mAzSghQgtN(var1, var12, var2);
         if (var13 != var10) {
            int var14 = mMcmWAaRjG(var0, var1, var2, var9, var12, var10);
            if (var10) {
               var8 = mGMOamdzSN(var5, var8, var11, var14 - 1);
            } else {
               var11 = var14;
            }

            var10 = var13;
         }

         var9 = var12;
      }

      if (var10) {
         var8 = mGMOamdzSN(var5, var8, var11, var7);
      }

      return var8;
   }

   static int mYEjwUFMuG(CsHtdNXnNq var0, int var1, int var2, int var3, int var4, int[] var5) {
      return mrsbpdczrv(var0, var1, var2, var3, var4, var5);
   }

   private static int mGMOamdzSN(int[] var0, int var1, int var2, int var3) {
      if (var1 == 12) {
         System.arraycopy(var0, 2, var0, 0, var0.length - 2);
         var1--;
      }

      var0[2 * var1] = var2;
      var0[2 * var1 + 1] = var3;
      return var1 + 1;
   }

   private static int mMcmWAaRjG(CsHtdNXnNq var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var3;
      int var7 = var4;

      while (var7 - var6 > 1) {
         int var8 = var6 + (var7 - var6 >> 1);
         if (var0.mAzSghQgtN(var1, var8, var2) == var5) {
            var6 = var8;
         } else {
            var7 = var8;
         }
      }

      return var7;
   }

   private static boolean mcYOEXmTiP(
      CuqBXpKLyW var0,
      CsHtdNXnNq var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      Holder<Biome> var9,
      CjiHyQVZfn.NVgDaNNtAz var10,
      CXjotEDUDh.NZfoihGcSM var11,
      CGFHpkBWJI var12,
      CEpjSsyrsg var13,
      CmcpKDhWuF.NoMJdZqMJx var14,
      int var15
   ) {
      int var16 = var6;
      boolean var17 = false;
      if (mXKPlBaZHT(var10, var14, var15)) {
         int var18 = mUspMnuTaQ(var0, var10, var6, var7, var6, var8, var11, var9);
         var17 = var18 != var6;
         var16 = var18;
      }

      mscLxdVYEb(var0, var16, var7, var6, var8, var9);
      return var17;
   }

   private static void mscLxdVYEb(CuqBXpKLyW var0, int var1, int var2, int var3, BlockState var4, Holder<Biome> var5) {
      if (var2 > var1) {
         var0.miGelfblBT(var1 - var3, var2 - var3, var4, var5, 15);
      }
   }

   private static int mUspMnuTaQ(
      CuqBXpKLyW var0, CjiHyQVZfn.NVgDaNNtAz var1, int var2, int var3, int var4, BlockState var5, CXjotEDUDh.NZfoihGcSM var6, Holder<Biome> var7
   ) {
      if (var1.fjGCEcDaeo == null) {
         return mwQnDWpSvy(var0, var1.fBGxtVGVyc, var2, var3, var4, var5, var6, var7);
      }

      int var8 = var4;
      CuqBXpKLyW var9 = null;
      int var10 = var1.base + var1.fjGCEcDaeo.spans()[0].bottom();
      if (var10 < var4) {
         int var11 = Math.max(var10, var4 - 24);
         var9 = fVYdwZvKBS.get();
         var9.clear();

         for (int var12 = 0; var12 < var0.count(); var12++) {
            if (var0.top(var12) > var11 - var2) {
               var9.mbpLCfUVPZ(
                  Math.max(var11 - var2, var0.mUNhvbOtii(var12)),
                  var0.top(var12),
                  var0.state(var12),
                  var0.mdFvDEYVkA(var12),
                  var0.mQGtGiwAim(var12) >> 4,
                  var0.mQGtGiwAim(var12) & 15
               );
            }
         }

         var0.mequLVdSuX(var11 - var2);
         var4 = var11;
      }

      for (CmcpKDhWuF.NKsQsAJLgZ var14 : var1.fjGCEcDaeo.spans()) {
         int var15 = Math.max(var4, var1.base + var14.bottom());
         int var16 = Math.min(var3 - 1, var1.base + var14.top());
         if (var16 > var15) {
            var4 = mwmKWwqlUh(var0, var9, var4, Math.min(var15, var8), var2, var5, var7);
            mscLxdVYEb(var0, var4, var15, var2, var5, var7);
            var0.miGelfblBT(var15 - var2, var16 - var2, var6.wrap(var14.state()), var7, 15);
            var4 = var16;
         }
      }

      return mwmKWwqlUh(var0, var9, var4, var8, var2, var5, var7);
   }

   private static int mwmKWwqlUh(CuqBXpKLyW var0, CuqBXpKLyW var1, int var2, int var3, int var4, BlockState var5, Holder<Biome> var6) {
      if (var1 == null) {
         return var2;
      }

      for (int var7 = 0; var7 < var1.count() && var2 < var3; var7++) {
         int var8 = Math.max(var2, var1.mUNhvbOtii(var7) + var4);
         int var9 = Math.min(var3, var1.top(var7) + var4);
         if (var9 > var8) {
            mscLxdVYEb(var0, var2, var8, var4, var5, var6);
            var0.mbpLCfUVPZ(var8 - var4, var9 - var4, var1.state(var7), var1.mdFvDEYVkA(var7), var1.mQGtGiwAim(var7) >> 4, var1.mQGtGiwAim(var7) & 15);
            var2 = var9;
         }
      }

      return var2;
   }

   static void mESJoiXFZg(
      CsHtdNXnNq var0, CPRaRMGbri var1, int var2, int var3, int var4, Holder<Biome> var5, CvbgvSSBvy.NFpQJhoEqz var6, BlockState var7, BlockState[] var8
   ) {
      Arrays.fill(var8, null);
      int[] var9 = fJtYQioiXt.get();
      int var10 = var1.mrrhBxgHKz(var2, var3, var9);

      for (int var11 = 0; var11 < var10; var11++) {
         int var12 = Math.max(var4, var9[2 * var11]);
         int var13 = Math.min(var9[2 * var11 + 1], var4 + var8.length - 1);

         for (int var14 = var12; var14 <= var13; var14++) {
            int var15 = var13 - var14 + 1;
            BlockState var16 = var6 != null && var15 <= 8 ? var6.meHggNUWnL(var5, var2, var14, var3, var15, var14 - var12 + 1, Integer.MIN_VALUE) : null;
            var8[var14 - var4] = var16 == null ? var7 : var16;
         }
      }
   }

   public static final class NRzWjBAieG implements CbYYtQCeyd.NusUxPTGBL {
      private final CEpjSsyrsg ground;
      private final ClRaqLdZVo biomes;
      private final CbYYtQCeyd.NHoXMwxlTG fFHUbXIzvx = new CbYYtQCeyd.NHoXMwxlTG();
      public CvbgvSSBvy.NFpQJhoEqz rule;
      public Holder<Biome> biome;

      public NRzWjBAieG(CEpjSsyrsg var1, ClRaqLdZVo var2) {
         this.ground = var1;
         this.biomes = var2;
      }

      @Override
      public int surfaceTopAt(int var1, int var2) {
         int var3 = this.ground.mbjzdQjdpc(var1, var2);
         return var3 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var3 + 1;
      }

      @Override
      public int waterTop() {
         return Integer.MIN_VALUE;
      }

      @Override
      public CbYYtQCeyd.NQuNwYmZZU rulesAt(int var1, int var2) {
         return CygqBurAyQ.ruleFor(this.biomes.mwQBWUqfBi(var1, var2));
      }

      private BlockState mkoLPWtXny(CXjotEDUDh.NZfoihGcSM var1, int var2, int var3, int var4, int var5, int var6, BlockState var7) {
         BlockState var8 = this.rule.meHggNUWnL(this.biome, var2, var3, var4, var5, var6, Integer.MIN_VALUE);
         return var8 == null ? var7 : var1.wrap(var8);
      }

      private boolean mInRctAflA(long var1, int var3, int var4, CjiHyQVZfn.NVgDaNNtAz var5) {
         if (!CbYYtQCeyd.sample(var1, var3, var4, 0, null, this, this.fFHUbXIzvx)) {
            return false;
         } else if (this.fFHUbXIzvx.ftAQaGuRpZ != null) {
            var5.fjGCEcDaeo = this.fFHUbXIzvx.ftAQaGuRpZ;
            var5.base = this.fFHUbXIzvx.fjcOYtwTFP;
            return true;
         } else if (this.fFHUbXIzvx.fbmybxPdzU != null && this.fFHUbXIzvx.fmziQFovDW > this.fFHUbXIzvx.fAALvRgPzi) {
            var5.fBGxtVGVyc = this.fFHUbXIzvx;
            return true;
         } else {
            return false;
         }
      }
   }

   public interface NZfoihGcSM {
      BlockState wrap(BlockState var1);
   }
}
