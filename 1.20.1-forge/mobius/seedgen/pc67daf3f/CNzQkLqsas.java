package mobius.seedgen.pc67daf3f;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CNzQkLqsas {
   private static final int fmyyVeRKfy = 0;
   private static final int fsSEbSNjbx = 15;
   private static final int fJtdhedNKc = 0;
   static final int fKyTPTaxBX = 32;
   private static final int fsasKFBvGk = 20;
   private static final AtomicLong fPEEOmHgVc = new AtomicLong();
   private static final AtomicLong fGHLSfZdug = new AtomicLong();
   private static final AtomicLong fqgSgIJLgN = new AtomicLong();
   private static final boolean fDPIjTOOqL = !"false".equals(System.getProperty("seedgen.netherrule"));
   static final int fLiuHuARue = Integer.getInteger("seedgen.netherruleedge", 12);
   private static final ThreadLocal<byte[]> fxTGcbZOyP = ThreadLocal.withInitial(() -> new byte[0]);

   private CNzQkLqsas() {
   }

   public static String mvrYDVANhc() {
      long var0 = Math.max(1L, fPEEOmHgVc.get());
      return String.format(
         "nether: %d columns, %.1f runs, %.1f samples each", fPEEOmHgVc.get(), (double)fGHLSfZdug.get() / var0, (double)fqgSgIJLgN.get() / var0
      );
   }

   public static void mGCYmwOfFy(
      CbtZMaEVcB var0,
      CHGMGBDNqn var1,
      CNzQkLqsas.NpEShBJgWH var2,
      CmfFTMUhwA var3,
      CZfuCumhhg var4,
      CuetswdCsq.NnMFeZtoGm var5,
      CNzQkLqsas.NRhzkZUHtT var6,
      CdsZevemoJ var7,
      long var8,
      int var10,
      int var11,
      int var12,
      int var13,
      CNzQkLqsas.NQgwHhvPnw var14,
      BlockState var15,
      BlockState var16,
      BlockState var17,
      BlockState var18,
      BlockState var19,
      BlockState var20,
      CNzQkLqsas.NNVVvFcSrn var21,
      CuetswdCsq.NKXuvTyflm var22,
      CMlVTAbKUC.NhSOjnmmxT var23,
      int var24
   ) {
      fPEEOmHgVc.incrementAndGet();
      mMMcmduGsg(var1, var2, var10, var11, var12, var13);
      boolean var25;
      if (var23 != null) {
         var5.clear();
         var5.fyzOqAKzby = var23;
         var5.base = var24;
         var25 = true;
      } else {
         var25 = CuetswdCsq.sample(var8, var1, var3, var4, var10, var11, var5, var7.trees(), var7.structures(), var22);
      }

      boolean var26 = var25 && (var5.fyzOqAKzby != null || var5.fZBStnxnOq != null || var5.fxmIgyifqK != null || var5.ffneEAmyaZ != CuetswdCsq.Shape.NONE);
      int var27 = var26 ? var5.base : Integer.MAX_VALUE;
      if (var26 && var5.fyzOqAKzby == null && var5.fxmIgyifqK != null) {
         var27 = var5.fxmIgyifqK.trunk ? var5.fxmIgyifqK.fPCuoocQnF - 1 : var5.fxmIgyifqK.fHpTDYaWTG;
      }

      int var28 = !var26
         ? Integer.MIN_VALUE
         : (var5.fyzOqAKzby != null ? var5.base + var5.fyzOqAKzby.top() : (var5.fxmIgyifqK != null ? var5.fxmIgyifqK.fRnrVdgejS : var5.fBgkuSbYGj));
      boolean var29 = var5.fZBStnxnOq != null && CcGdzYQeuV.mQYQjvTYro(var5.fZBStnxnOq, var10, var11);
      if (var29) {
         var27 = mQcoizyOfp(var2, var27);
      }

      for (int var30 = 0; var30 < var2.count; var30++) {
         int var31 = var2.fPyGJAvwWE[var30];
         int var32 = var2.fPyGJAvwWE[var30 + 1];
         if (var32 > var31) {
            fGHLSfZdug.incrementAndGet();
            if (var2.mmvMuyBDfJ(var30)) {
               if (var23 != null && var26 && var5.fyzOqAKzby != null && var28 > var31 && var27 < var32) {
                  mEQxrMhcCq(var0, var2, var31, var32, var12, var13, var14, var17, var21, var10, var11, var5, var6);
               } else {
                  mgyjzVAQRA(var0, var2, var31, var32, var12, var13, var14, var17, var21, var10, var11);
               }
            } else {
               int var33 = var31;
               if (var7.foliage() && var30 > 0 && var2.mmvMuyBDfJ(var30 - 1)) {
                  BlockState[] var34 = CMbyHNvHHS.mCQSnyzPgQ(var8, var10, var31, var11, var14.floor(), CrTqrOLcrt.foliageFor(var14.biome()));
                  if (var34 != null) {
                     for (BlockState var38 : var34) {
                        if (var33 >= var32) {
                           break;
                        }

                        var0.mbRjKpuDpv(var33 - var12, var33 + 1 - var12, var6.wrap(var38), var14.biome(), mPejZJctDk(var33), 0);
                        var33++;
                     }
                  }
               }

               if (var26 && var28 > var33 && var27 < var32) {
                  myJvpNhmsP(var0, var2, var33, Math.max(var33, var27), var12, var14, var15, var16);
                  int var39 = mnMycnjCtr(
                     var0, var5, var2, var29, Math.max(var33, var27), Math.min(var32, var28), var12, var14, var15, var6, var18, var19, var20, var10, var11
                  );
                  myJvpNhmsP(var0, var2, var39, var32, var12, var14, var15, var16);
               } else {
                  myJvpNhmsP(var0, var2, var33, var32, var12, var14, var15, var16);
               }
            }
         }
      }
   }

   static int mqEvaaEcIJ(CHGMGBDNqn var0, CNzQkLqsas.NpEShBJgWH var1, int var2, int var3, int var4, int var5) {
      mMMcmduGsg(var0, var1, var2, var3, var4, var5);

      for (int var6 = var1.count - 2; var6 >= 0; var6--) {
         if (var1.mmvMuyBDfJ(var6)) {
            int var7 = var1.fPyGJAvwWE[var6 + 1] - 1;
            return var7 < var0.merLKrsbZO() ? Integer.MIN_VALUE : var7;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static int mnMycnjCtr(
      CbtZMaEVcB var0,
      CuetswdCsq.NnMFeZtoGm var1,
      CNzQkLqsas.NpEShBJgWH var2,
      boolean var3,
      int var4,
      int var5,
      int var6,
      CNzQkLqsas.NQgwHhvPnw var7,
      BlockState var8,
      CNzQkLqsas.NRhzkZUHtT var9,
      BlockState var10,
      BlockState var11,
      BlockState var12,
      int var13,
      int var14
   ) {
      if (var1.fZBStnxnOq != null) {
         return CcGdzYQeuV.mZMJPeJOal(var0, var1.fZBStnxnOq, var3, var13, var14, var4, var5, var6, var12, var8, var7.biome(), mPejZJctDk(var4), 0);
      }

      if (var1.ffneEAmyaZ != CuetswdCsq.Shape.NONE) {
         if (var5 <= var4) {
            return var4;
         }

         boolean var23 = var1.ffneEAmyaZ == CuetswdCsq.Shape.FIRE;
         var0.mbRjKpuDpv(var4 - var6, var5 - var6, var23 ? var11 : var10, var7.biome(), var23 ? 15 : mPejZJctDk(var4), 0);
         return var5;
      } else if (var1.fyzOqAKzby == null) {
         ChCnTdxhgr.NbSwRQLmwp var22 = var1.fxmIgyifqK;
         if (var22 != null && var22.fuFXyzBszB != null) {
            int var24 = var4;
            if (var22.trunk) {
               int var25 = Math.min(var5, var22.fPCuoocQnF);
               if (var25 > var4) {
                  var0.mbRjKpuDpv(var4 - var6, var25 - var6, var9.wrap(var22.fuFXyzBszB.log()), var7.biome(), mPejZJctDk(var4), 0);
                  var24 = var25;
               }
            }

            int var26 = Math.max(var24, var22.fHpTDYaWTG);
            int var27 = Math.min(var5, var22.fRnrVdgejS);
            if (var27 > var26) {
               if (var26 > var24) {
                  var0.mbRjKpuDpv(var24 - var6, var26 - var6, var8, var7.biome(), mPejZJctDk(var24), 0);
               }

               var0.mbRjKpuDpv(var26 - var6, var27 - var6, var9.wrap(var22.fuFXyzBszB.leaves()), var7.biome(), mPejZJctDk(var26), 0);
               var24 = var27;
            }

            return var24;
         } else {
            return var4;
         }
      } else {
         int var15 = var4;

         for (CMlVTAbKUC.NPFGPetUSB var19 : var1.fyzOqAKzby.spans()) {
            int var20 = Math.max(var15, var1.base + var19.bottom());
            int var21 = Math.min(var5, var1.base + var19.top());
            if (var21 > var20) {
               if (var20 > var15) {
                  var0.mbRjKpuDpv(var15 - var6, var20 - var6, var8, var7.biome(), mPejZJctDk(var15), 0);
               }

               var0.mbRjKpuDpv(var20 - var6, var21 - var6, var9.wrap(var19.state()), var7.biome(), mPejZJctDk(var20), 0);
               var15 = var21;
            }
         }

         return var15;
      }
   }

   private static void mMMcmduGsg(CHGMGBDNqn var0, CNzQkLqsas.NpEShBJgWH var1, int var2, int var3, int var4, int var5) {
      int var6 = var0.mqiBSlFhgi();
      int var7 = var5 - 1;
      boolean var8 = var0.mwDwlsQVPm(var2, var4, var3);
      var1.ffwKTYLqum = var8;
      var1.count = 0;
      var1.fPyGJAvwWE[0] = var4;
      int var9 = 1;
      int var10 = var4;

      while (var10 < var7 && var1.count < 19) {
         int var11 = Math.min(var10 + var6, var7);
         boolean var12 = var0.mwDwlsQVPm(var2, var11, var3);
         var9++;
         if (var12 != var8) {
            var1.fPyGJAvwWE[++var1.count] = muEXUtWqvY(var0, var2, var3, var10, var11, var8);
            var9 += mhZnfepgEf(var6);
            var8 = var12;
         }

         var10 = var11;
      }

      var1.fPyGJAvwWE[++var1.count] = var5;
      fqgSgIJLgN.addAndGet(var9);
   }

   private static int muEXUtWqvY(CHGMGBDNqn var0, int var1, int var2, int var3, int var4, boolean var5) {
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

   private static int mhZnfepgEf(int var0) {
      return 32 - Integer.numberOfLeadingZeros(Math.max(1, var0 - 1));
   }

   private static void myJvpNhmsP(
      CbtZMaEVcB var0, CNzQkLqsas.NpEShBJgWH var1, int var2, int var3, int var4, CNzQkLqsas.NQgwHhvPnw var5, BlockState var6, BlockState var7
   ) {
      if (var3 > var2) {
         int var8 = Math.min(var3, 32);
         if (var8 > var2) {
            var0.mbRjKpuDpv(var2 - var4, var8 - var4, var7, var5.biome(), 15, 0);
         }

         if (var3 > var8) {
            int var9 = Math.max(var2, var8);
            var0.mbRjKpuDpv(var9 - var4, var3 - var4, var6, var5.biome(), mPejZJctDk(var9), 0);
         }
      }
   }

   private static void mEQxrMhcCq(
      CbtZMaEVcB var0,
      CNzQkLqsas.NpEShBJgWH var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CNzQkLqsas.NQgwHhvPnw var6,
      BlockState var7,
      CNzQkLqsas.NNVVvFcSrn var8,
      int var9,
      int var10,
      CuetswdCsq.NnMFeZtoGm var11,
      CNzQkLqsas.NRhzkZUHtT var12
   ) {
      int var13 = var2;

      for (CMlVTAbKUC.NPFGPetUSB var17 : var11.fyzOqAKzby.spans()) {
         int var18 = Math.max(var13, var11.base + var17.bottom());
         int var19 = Math.min(var3, var11.base + var17.top());
         if (var19 > var18) {
            if (var18 > var13) {
               mgyjzVAQRA(var0, var1, var13, var18, var4, var5, var6, var7, var8, var9, var10);
            }

            var0.mbRjKpuDpv(var18 - var4, var19 - var4, var12.wrap(var17.state()), var6.biome(), mPejZJctDk(var18), 0);
            var13 = var19;
         }
      }

      if (var3 > var13) {
         mgyjzVAQRA(var0, var1, var13, var3, var4, var5, var6, var7, var8, var9, var10);
      }
   }

   private static void mgyjzVAQRA(
      CbtZMaEVcB var0,
      CNzQkLqsas.NpEShBJgWH var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CNzQkLqsas.NQgwHhvPnw var6,
      BlockState var7,
      CNzQkLqsas.NNVVvFcSrn var8,
      int var9,
      int var10
   ) {
      BlockState var11 = var6.ceiling();
      BlockState var12 = var6.filler();
      BlockState var13 = var6.floor();
      if (var8 != null && fDPIjTOOqL) {
         maGhbWgZvl(var0, var2, var3, var4, var6, var7, var8, var9, var10);
      } else {
         if (var8 != null) {
            int var14 = var3 - var2;
            int var15 = var3 < 32 ? 32 : Integer.MIN_VALUE;
            var11 = var8.mIcdtqUhnh(var9, var2, var10, var14, 1, Integer.MIN_VALUE);
            var12 = var8.mIcdtqUhnh(var9, Math.max(var2, var3 - 2), var10, 2, Math.max(1, var14 - 1), var15);
            var13 = var8.mIcdtqUhnh(var9, var3 - 1, var10, 1, var14, var15);
         }

         var0.mbRjKpuDpv(var2 - var4, var2 + 1 - var4, var2 == var4 ? var7 : var11, var6.biome(), mPejZJctDk(var2), 0);
         int var16 = var2 + 1;
         int var17 = Math.max(var16, var3 - 1);
         if (var17 > var16) {
            var0.mbRjKpuDpv(var16 - var4, var17 - var4, var12, var6.biome(), mPejZJctDk(var16), 0);
            var16 = var17;
         }

         if (var3 > var16) {
            var0.mbRjKpuDpv(var16 - var4, var3 - var4, var3 == var5 ? var7 : var13, var6.biome(), mPejZJctDk(var16), 0);
         }
      }
   }

   private static void maGhbWgZvl(
      CbtZMaEVcB var0, int var1, int var2, int var3, CNzQkLqsas.NQgwHhvPnw var4, BlockState var5, CNzQkLqsas.NNVVvFcSrn var6, int var7, int var8
   ) {
      int var9 = var2 < 32 ? 32 : Integer.MIN_VALUE;
      int var10 = var1;

      while (var10 < var2) {
         if (var10 - var1 >= fLiuHuARue && var2 - 1 - var10 >= fLiuHuARue) {
            int var13 = var2 - fLiuHuARue;
            int var12 = var10 + var13 >> 1;
            var0.mbRjKpuDpv(
               var10 - var3, var13 - var3, var6.mIcdtqUhnh(var7, var12, var8, var2 - var12, var12 - var1 + 1, var9), var4.biome(), mPejZJctDk(var10), 0
            );
            var10 = var13;
         } else {
            BlockState var11 = var6.mIcdtqUhnh(var7, var10, var8, var2 - var10, var10 - var1 + 1, var9);
            var0.mbRjKpuDpv(var10 - var3, var10 + 1 - var3, var10 == var3 && var11 == var6.fozcvYSjQn ? var5 : var11, var4.biome(), mPejZJctDk(var10), 0);
            var10++;
         }
      }
   }

   static void mpxecsfnEQ(
      CHGMGBDNqn var0,
      CNzQkLqsas.NpEShBJgWH var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CNzQkLqsas.NQgwHhvPnw var6,
      CNzQkLqsas.NNVVvFcSrn var7,
      BlockState var8,
      BlockState var9,
      BlockState[] var10
   ) {
      mMIIflSdWt(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var0.merLKrsbZO(), var10);
   }

   static void mMIIflSdWt(
      CHGMGBDNqn var0,
      CNzQkLqsas.NpEShBJgWH var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CNzQkLqsas.NQgwHhvPnw var6,
      CNzQkLqsas.NNVVvFcSrn var7,
      BlockState var8,
      BlockState var9,
      int var10,
      BlockState[] var11
   ) {
      mtvGfxOXkp(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, fLiuHuARue, var11);
   }

   static void mtvGfxOXkp(
      CHGMGBDNqn var0,
      CNzQkLqsas.NpEShBJgWH var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CNzQkLqsas.NQgwHhvPnw var6,
      CNzQkLqsas.NNVVvFcSrn var7,
      BlockState var8,
      BlockState var9,
      int var10,
      int var11,
      BlockState[] var12
   ) {
      mMMcmduGsg(var0, var1, var2, var3, var4, var5);

      for (int var13 = 0; var13 < var1.count; var13++) {
         int var14 = var1.fPyGJAvwWE[var13];
         int var15 = Math.min(var1.fPyGJAvwWE[var13 + 1], var4 + var12.length);
         if (var15 > var14) {
            if (!var1.mmvMuyBDfJ(var13)) {
               if (var9 != null) {
                  for (int var21 = var14; var21 < Math.min(var15, var10); var21++) {
                     var12[var21 - var4] = var9;
                  }
               }
            } else {
               int var16 = var9 != null && var15 < var10 ? var10 : Integer.MIN_VALUE;
               BlockState var17 = null;

               for (int var18 = var14; var18 < var15; var18++) {
                  BlockState var19;
                  if (var7 == null) {
                     var19 = var18 == var14 ? var6.ceiling() : (var18 == var15 - 1 ? var6.floor() : var6.filler());
                  } else if (var18 - var14 >= var11 && var15 - 1 - var18 >= var11) {
                     if (var17 == null) {
                        int var20 = var14 + var15 >> 1;
                        var17 = var7.mIcdtqUhnh(var2, var20, var3, var15 - var20, var20 - var14 + 1, var16);
                     }

                     var19 = var17;
                  } else {
                     var19 = var7.mIcdtqUhnh(var2, var18, var3, var15 - var18, var18 - var14 + 1, var16);
                  }

                  var12[var18 - var4] = var8 == null || var18 != var4 && var18 != var5 - 1 || var7 != null && var19 != var7.fozcvYSjQn ? var19 : var8;
               }
            }
         }
      }
   }

   static void mzOWjgePdH(
      CbtZMaEVcB var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, BlockState var6, CMlVTAbKUC.NhSOjnmmxT var7, int var8
   ) {
      mlQMeybeVv(var0, var1, var2, var3, var4, var5, var6, var7, var8, false, null, 0);
   }

   static void mfDPAITyvq(
      CbtZMaEVcB var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CMlVTAbKUC.NhSOjnmmxT var7,
      int var8,
      byte[] var9,
      int var10
   ) {
      mlQMeybeVv(var0, var1, var2, var3, var4, var5, var6, var7, var8, false, var9, var10);
   }

   static void mgldAUlKDi(
      CbtZMaEVcB var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CMlVTAbKUC.NhSOjnmmxT var7,
      int var8,
      boolean var9
   ) {
      mlQMeybeVv(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, null, 0);
   }

   private static byte[] mcdECUeNlM(BlockState[] var0, int var1) {
      byte[] var2 = fxTGcbZOyP.get();
      if (var2.length < var1) {
         fxTGcbZOyP.set(var2 = new byte[var1]);
      }

      int var3 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         BlockState var5 = var0[var4];
         int var6 = var5 == null ? 0 : var5.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
         var3 = Math.max(var5 == null ? 0 : var5.m_60791_(), var3 - Math.max(1, var6));
         var2[var4] = (byte)Math.max(0, var3);
      }

      var3 = 0;

      for (int var8 = var1 - 1; var8 >= 0; var8--) {
         BlockState var9 = var0[var8];
         int var10 = var9 == null ? 0 : var9.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
         var3 = Math.max(var9 == null ? 0 : var9.m_60791_(), var3 - Math.max(1, var10));
         var2[var8] = (byte)Math.max(var2[var8], Math.max(0, var3));
      }

      return var2;
   }

   static void mlQMeybeVv(
      CbtZMaEVcB var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CMlVTAbKUC.NhSOjnmmxT var7,
      int var8,
      boolean var9,
      byte[] var10,
      int var11
   ) {
      int var12 = Math.min(var1.length, var3 - var2);
      if (var7 != null) {
         for (CMlVTAbKUC.NPFGPetUSB var16 : var7.spans()) {
            for (int var17 = Math.max(var2, var8 + var16.bottom()); var17 < Math.min(var2 + var12, var8 + var16.top()); var17++) {
               var1[var17 - var2] = var16.state();
            }
         }
      }

      if (!var9 && CUsQkopXAk.LIGHT) {
         if (var10 == null) {
            var10 = mcdECUeNlM(var1, var12);
            var11 = 0;
         }

         mRibognNBf(var0, var1, var12, var3 - var2, var4, var5, var10, var11);
      } else {
         int var18 = 0;

         while (var18 < var3 - var2) {
            BlockState var19 = var18 < var12 ? var1[var18] : null;
            int var20 = var18 + 1;

            while (var20 < var3 - var2 && (var20 < var12 ? var1[var20] : null) == var19) {
               var20++;
            }

            int var21 = var19 == null ? 0 : var19.m_60791_();
            if (var9) {
               if (var21 > 0) {
                  var0.mbRjKpuDpv(var18, var20, var19, var4, var21, 15);
               } else {
                  var0.mEURCnSIDV(var18, var20, var19 == null ? var5 : var19, var4, 15);
               }
            } else {
               var0.mbRjKpuDpv(var18, var20, var19 == null ? var5 : var19, var4, Math.max(var21, var19 == var6 ? 15 : mPejZJctDk(var2 + var18)), 0);
            }

            var18 = var20;
         }
      }
   }

   private static void mRibognNBf(CbtZMaEVcB var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, byte[] var6, int var7) {
      int var8 = 0;

      while (var8 < var3) {
         BlockState var9 = var8 < var2 ? var1[var8] : null;
         int var10 = mxVlbPxnkg(var9, var8 < var2 ? var6[var7 + var8] : 0);

         int var11;
         for (var11 = var8 + 1; var11 < var3; var11++) {
            BlockState var12 = var11 < var2 ? var1[var11] : null;
            if (var12 != var9 || mxVlbPxnkg(var12, var11 < var2 ? var6[var7 + var11] : 0) != var10) {
               break;
            }
         }

         var0.mbRjKpuDpv(var8, var11, var9 == null ? var5 : var9, var4, var10, 0);
         var8 = var11;
      }
   }

   private static int mxVlbPxnkg(BlockState var0, int var1) {
      if (var0 == null) {
         return var1;
      }

      int var2 = var0.m_60791_();
      return var0.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) >= 15 ? var2 : Math.max(var2, var1);
   }

   private static int mQcoizyOfp(CNzQkLqsas.NpEShBJgWH var0, int var1) {
      for (int var2 = 0; var2 < var0.count; var2++) {
         if (!var0.mmvMuyBDfJ(var2) && var1 > var0.fPyGJAvwWE[var2] && var1 <= var0.fPyGJAvwWE[var2 + 1]) {
            return var0.fPyGJAvwWE[var2];
         }
      }

      return var1;
   }

   private static int mPejZJctDk(int var0) {
      int var1 = Math.abs(var0 - 32);
      return var1 >= 15 ? 0 : 15 - var1;
   }

   public static final class NNVVvFcSrn {
      public CdgybSMueM.NRiCKSPyGn fQcmduIphm;
      public Holder<Biome> fTVfVbUiBz;
      public CNzQkLqsas.NRhzkZUHtT blocks;
      public BlockState fozcvYSjQn;

      private BlockState mIcdtqUhnh(int var1, int var2, int var3, int var4, int var5, int var6) {
         BlockState var7 = this.fQcmduIphm.mfmMOkSjTV(this.fTVfVbUiBz, var1, var2, var3, var4, var5, var6);
         return var7 == null ? this.fozcvYSjQn : this.blocks.wrap(var7);
      }
   }

   public record NQgwHhvPnw(BlockState floor, BlockState ceiling, BlockState filler, Holder<Biome> biome) {
   }

   public interface NRhzkZUHtT {
      BlockState wrap(BlockState var1);
   }

   public static final class NpEShBJgWH {
      private final int[] fPyGJAvwWE = new int[21];
      private int count;
      private boolean ffwKTYLqum;

      private boolean mmvMuyBDfJ(int var1) {
         return this.ffwKTYLqum == ((var1 & 1) == 0);
      }
   }
}
