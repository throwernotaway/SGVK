package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.IntPredicate;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

final class CatKFwoxCP {
   static final int fGqGbhhqLZ = Integer.getInteger("seedgen.groundfinishstride", 2);
   private static final boolean fysDRNTYcG = !"false".equals(System.getProperty("seedgen.cellprelim"));
   private static final int fYtMCeGNwo = 4;
   private static final int fXcFILdwxa = 24;
   private static final int fAznLvwIKU = 63;
   static final int fmvXcgYUHo = 15;
   static final int fBewVNVvsY = 0;
   private static final int fbVKtXaVrA = 0;
   private static final int fqGqFfsPoZ = 4;
   private final BlockState air = Blocks.f_50016_.m_49966_();
   private final BlockState water = Blocks.f_49990_.m_49966_();
   private final BlockState stone = Blocks.f_50069_.m_49966_();
   private final BlockState fluxDQFpvx = Blocks.f_50127_.m_49966_();
   private final BlockState fbcsiXXzXN = Blocks.f_50125_.m_49966_();
   private final BlockState ice = Blocks.f_50126_.m_49966_();
   private final BlockState fZmCNcuSaV = Blocks.f_50576_.m_49966_();
   private final long seed;
   private final int minY;
   private final int maxY;
   private static final int fJVzZnCCnA = 6;
   private final CizRAyIUoU badlands;
   private static final boolean ftikbXaKnq = !"false".equals(System.getProperty("seedgen.overhang"));
   private static final boolean fOfFKntlse = Boolean.getBoolean("seedgen.featuresonpieces");
   private static final boolean fEbjvTWoNu = !"false".equals(System.getProperty("seedgen.dryrule"));
   private static final boolean fZfVmZuhqd = !"false".equals(System.getProperty("seedgen.zoomedrule"));
   private final ThreadLocal<Object[]> ftBcqypLsa = new ThreadLocal<>();
   private static final int fTHhuPxtJB = 24;
   private final ThreadLocal<CbtZMaEVcB> fNmEsyaZoB = ThreadLocal.withInitial(() -> new CbtZMaEVcB(0, 15, Integer.MAX_VALUE));

   CatKFwoxCP(long var1, int var3, int var4, CizRAyIUoU var5) {
      this.seed = var1;
      this.minY = var3;
      this.maxY = var4;
      this.badlands = var5;
   }

   void mOLIexzwrC(
      int var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      CbtZMaEVcB var5,
      CHGMGBDNqn var6,
      COOcuACjjM var7,
      ChCnTdxhgr.NbSwRQLmwp var8,
      CUeVQfeNpv var9,
      CmjykoJkRL var10,
      int[] var11,
      CdgybSMueM.NaOkNTrUGR var12,
      CMlVTAbKUC.NhSOjnmmxT var13,
      MutableBlockPos var14,
      int[] var15,
      CqJHARWxaT.NXtdLlbBLU var16,
      CknBEFYads var17,
      CknBEFYads.NIUjxzoPfX var18,
      MutableBlockPos var19,
      int var20,
      int var21,
      int var22,
      CdsZevemoJ var23
   ) {
      boolean var24 = CcMAwUJJmj.mSBcHmHHry();
      long var25 = var24 ? System.nanoTime() : 0L;
      var8.ground = null;
      int var27 = var6.merLKrsbZO();
      int var28 = 0;
      int var29;
      if (var6.layered()) {
         var28 = var6.mgpAcwGyYh(var20, var21, var22, var15, var1);
         var29 = Mth.m_14045_(var28 > 0 ? var15[1] : this.minY, this.minY, this.maxY - 2);
         var15[0] = Math.min(var15[0], var29);
      } else {
         int var30 = var1 != Integer.MIN_VALUE ? var1 : var6.mLcUiNhgwD(var20, var21, CdxjPhsaIm.STANDARD, var22);
         var29 = Mth.m_14045_(var30, this.minY, this.maxY - 2);
      }

      CUeVQfeNpv var69 = var22 < var6.mjvhxoIOdo() ? var9 : null;
      long var31 = var24 ? System.nanoTime() : 0L;
      Holder var33 = var4 != null && var28 == 0 ? var4 : var6.mDcWuJDTvg(var20, Math.max(var29, var27), var21);
      long var34 = var24 ? System.nanoTime() : 0L;
      COOcuACjjM.NOvgORUvzy var36 = var7.mVqACRedVJ(var33);
      CBTUavzduv var37 = CBTUavzduv.active;
      Block var38 = var37 != null && CrTqrOLcrt.marked(var33) ? var37.at(var6, var20, var21) : null;
      ChCnTdxhgr.NkkaCWtShD var39 = var38 == null ? var36.trees() : CrTqrOLcrt.ruleFor(var33, var38, var36.trees());
      int var40 = var29 - this.minY;
      int var41 = var27;
      if (var28 == 0 && var3 == Integer.MIN_VALUE) {
         long var42 = var6.mdaDNXQYMB(var20, var29, var21, var33, var22);
         if (var42 != Long.MIN_VALUE) {
            var29 = Math.min((int)(var42 >> 32), this.maxY - 2);
            var40 = var29 - this.minY;
            var41 = (int)var42;
         }
      } else if (var28 == 0) {
         var41 = var6.mgXVSiwPNQ(var20, var29, var21, var33);
      }

      boolean var70 = false;
      int var43 = var29;
      if (var28 == 0 && var3 == Integer.MIN_VALUE) {
         CDYOdGJOCo.NrdUEYCgqP var44 = CDYOdGJOCo.mFrHGvjBRk(this.seed);
         long var45 = var44 == null ? Long.MIN_VALUE : var44.at(var20, var21, var22);
         if (var45 != Long.MIN_VALUE) {
            int var47 = (int)(var45 >> 32);
            if (var47 < var29) {
               var29 = Math.max(var47, this.minY);
               var40 = var29 - this.minY;
               var70 = true;
            }

            var41 = Math.max(var41, (int)var45);
         }
      }

      if (this.badlands != null && var28 == 0 && var3 == Integer.MIN_VALUE && var29 + 1 >= var41 && var33.m_203565_(Biomes.f_48194_)) {
         int var71 = this.badlands.mQkgsRQlPW(var20, var21);
         if (var71 > var29) {
            var29 = Math.min(var71, this.maxY - 2);
            var40 = var29 - this.minY;
         }
      }

      int var72 = var41 - this.minY;
      int var73 = this.maxY - this.minY;
      int var46 = var29;
      int var74 = var41;
      int var48 = var28 > 0 ? this.mXBOazKKYP(var5, var6, var7, var12, var15, var28, var20, var21, var27, var33, var22) : 0;
      this.mcuhXomTtp(var12, var6, var36, var33, var20, var29, var21, var41, var22);
      if (var28 == 0 && var22 <= 4 && var29 < (fysDRNTYcG ? var6.mbDEzuYeNC(var20, var21) : var6.mzChUVUhiG(var20, var21, CdxjPhsaIm.DRAFT)) - 8) {
         var12.top = this.stone;
         var12.filler = this.stone;
         var12.ffMahVsQDf = false;
         var12.fXBqqgGOYd = false;
         var12.depth = 0;
      }

      if (var13 != null && !CrTqrOLcrt.paintingIsAMods(var33)) {
         BlockState var49 = mfqkgtBTwf(var13, var40);
         if (var49 != null) {
            var12.top = var49;
         }
      }

      Long2ObjectOpenHashMap var75 = CMbyHNvHHS.fsDSlYuAUX.get();
      if (var75 != null && var28 == 0) {
         BlockState var76 = (BlockState)var75.get(BlockPos.m_121882_(var20, var29, var21));
         if (var76 != null) {
            var12.top = var76;
         }
      } else if (var28 == 0 && var23.foliage() && var29 + 1 >= var41) {
         CZmjAVlhRC var50 = CZmjAVlhRC.of(var33);
         BlockState var51 = var50 == null ? null : var50.at(this.seed, var20, var21, var12.top);
         if (var51 != null) {
            var12.top = var51;
         }
      }

      boolean var77 = var29 + 1 >= var41 && mwUKUdcZXV(var33, var14, var20, var29 + 1, var21, var27);
      boolean var78 = var77 && musmlNpoqQ(var12.top);
      Object var52 = null;
      boolean var53 = var36.snowCapped();
      Holder var54 = var33;
      int var55 = var20;
      int var56 = var21;
      IntPredicate var57 = var7x -> var53 || mwUKUdcZXV(var54, var14, var55, var7x + this.minY, var56, var27);
      if (var28 == 0 && var3 != Integer.MIN_VALUE && var2 >= this.minY && var3 > var2 + 1 && var3 <= var29) {
         int var58 = var2 - this.minY;
         int var59 = var3 - this.minY;
         this.mainVKVspS(var5, var6, var12, var20, var21, var48, var58, null, var33, var72, var22);
         int var60 = Math.min(var59, var6.mgXVSiwPNQ(var20, var2, var21, var33) - this.minY);
         if (var60 > var58 + 1) {
            for (int var61 = var58 + 1; var61 < var60; var61++) {
               var5.mEURCnSIDV(var61, var61 + 1, this.water, var33, mjnnBahFmf(var60 - var61));
            }
         }

         if (var59 > Math.max(var58 + 1, var60)) {
            var5.mEURCnSIDV(Math.max(var58 + 1, var60), var59, this.air, var33, 12);
         }

         this.mainVKVspS(var5, var6, var12, var20, var21, var59, var40, (BlockState)var52, var33, var72, var22);
      } else {
         this.mainVKVspS(var5, var6, var12, var20, var21, var48, var40, (BlockState)var52, var33, var72, var22);
      }

      if (var28 == 0 && var22 <= fGqGbhhqLZ && !COGRzFzblz.fBPOpaDMxy.isEmpty() && var5.count() > 0) {
         int var79 = var12.depth > 0
            ? var12.depth
            : (
               var12.ffMahVsQDf || var12.fXBqqgGOYd
                  ? Integer.MAX_VALUE
                  : (var12.top == this.stone ? 0 : Math.max(1, var22) + (var12.filler == this.stone ? 0 : 4))
            );

         for (COGRzFzblz.NtytlcTOCk var83 : COGRzFzblz.fBPOpaDMxy) {
            if (var83.finish(var20, var21, var40, this.minY, var79, var29 + 1 >= var41, var33, var5, this.stone, var22)) {
               var12.top = var5.state(var5.count() - 1);
            }
         }
      }

      int var80 = var40 + 1;
      boolean var82 = var16 != null && var16.mQtvqfRtZW(var33);
      boolean var84 = false;
      if (var80 < var72) {
         BlockState[] var85 = var23.waterFeatures() ? this.mXSHActmyd(var20, var21, var29, var33, var38, var12.top) : null;
         if (var85 != null) {
            int var90 = var72 - var80;
            int var95 = Math.min(var85.length, var90);
            if (var95 < var85.length && !var85[0].m_60713_(Blocks.f_50576_) && !var85[0].m_60713_(Blocks.f_50575_)) {
               var95 = 0;
            }

            for (int var98 = 0; var98 < var95; var98++) {
               int var65 = var80 + var98;
               BlockState var66 = var98 == var95 - 1 && var95 < var85.length ? Blocks.f_50575_.m_49966_() : var85[var98];
               var5.mEURCnSIDV(var65, var65 + 1, var66, var33, mjnnBahFmf(var72 - var65));
            }

            var80 += var95;
         } else if (var23.waterFeatures() && var36.kelpMaxHeight() > 0 && !CrTqrOLcrt.kelpByFeature(var33)) {
            int var62 = ChCnTdxhgr.mxRtKVwVDT(this.seed, var20, var21, var36.kelpMaxHeight());
            if (var62 > 0) {
               int var63 = Math.min(var72 - 1, var80 + var62);
               if (var63 > var80) {
                  for (int var64 = var80; var64 < var63; var64++) {
                     var5.mEURCnSIDV(var64, var64 + 1, this.fZmCNcuSaV, var33, mjnnBahFmf(var72 - var64));
                  }

                  var80 = var63;
               }
            }
         }

         boolean var91 = var23.trees() && !var70 && (var23.waterFeatures() || !CrTqrOLcrt.waterFor(var33).corals());
         boolean var96 = var91
            && !var82
            && var36.maxFeatureWaterDepth() > 0
            && var72 - var40 <= var36.maxFeatureWaterDepth()
            && ChCnTdxhgr.sample(this.seed, var20, var21, var72, var39, var69, var8, var16 != null);
         if (var96 && var8.fuFXyzBszB != null && !var8.fuFXyzBszB.floats()) {
            if (var8.fuFXyzBszB.log().m_204336_(BlockTags.f_13051_)) {
               if (var69 == null && var8.fEMLhMukTy != null) {
                  var8.fIyMykpLej = var40 + 1;
               }
            } else if (CrTqrOLcrt.waterFor(var33).corals()) {
               var8.clear();
               var96 = false;
            }
         }

         if (var91 && var16 != null) {
            if (!var96) {
               var8.clear();
            }

            ChCnTdxhgr.mKknkyoplR(this.seed, var20, var21, var16, var69, var72, var8);
            var96 = var96 || var8.fhXHMShIWx;
         }

         if (CknBEFYads.fXGfVMQfuk && var17 != null && CknBEFYads.mfnRXewYpu(var33)) {
            CMlVTAbKUC.NhSOjnmmxT var99 = var17.mDYzeYuwUG(var20, var21, var29, this.minY, var33, var19, var18);
            if (var99 != null && (!var96 || var8.fEMLhMukTy == null || var99.top() > var8.fIyMykpLej + var8.fEMLhMukTy.top())) {
               var8.fhXHMShIWx = true;
               var8.fEMLhMukTy = var99;
               var8.fIyMykpLej = 0;
               var96 = true;
            }
         }

         int var100 = var96 && var8.fEMLhMukTy != null ? Math.max(var80, var8.fIyMykpLej + var8.fEMLhMukTy.spans()[0].bottom()) : var72;
         boolean var101 = var23.waterFeatures()
            && var36.frozenChance() > 0.0F
            && (
               var16 != null
                  ? ChCnTdxhgr.mlqjDWIhEg(this.seed, var20, var21, var36.trees(), var16)
                  : ChCnTdxhgr.mFjOvxloXk(this.seed, var20, var21, var36.trees(), var8)
            );
         boolean var102 = var101 || var23.waterFeatures() && mwUKUdcZXV(var33, var14, var20, var72 + this.minY - 1, var21, var27);
         int var67 = var13 == null ? Integer.MAX_VALUE : var13.spans()[0].bottom();
         int var68 = Math.min(Math.min(var100, var67), var102 ? var72 - 1 : var72);
         this.mcgppbsOgZ(var5, var80, var68, var33, var72);
         var80 = Math.max(var80, var68);
         if (var96) {
            var80 = this.mzRCtXjAUe(var5, var8, var80, var73, var33, var57, this.water, var72);
         }

         if (var13 != null) {
            var80 = this.mRTFKinscm(var5, var13, var80, var73, var33, this.water, var72);
         }

         if (var102 && var80 < var72) {
            this.mcgppbsOgZ(var5, var80, var72 - 1, var33, var72);
            var5.mIKjlzIxNE(Math.max(var80, var72 - 1), var72, this.ice, var33);
            var80 = var72;
         } else if (var80 < var72) {
            this.mcgppbsOgZ(var5, var80, var72, var33, var72);
            var80 = var72;
         }
      } else if (var23.trees()
         && (
            var82
               ? mMTBccpVzU(var16, var20, var21, var69, var80, var8, this.seed)
               : (var84 = ftikbXaKnq && var16 != null && mMTBccpVzU(var16, var20, var21, var69, var80, var8, this.seed))
                  || var29 >= var36.minTreeY() && ChCnTdxhgr.sample(this.seed, var20, var21, var80, var39, var69, var8, var16 != null)
         )) {
         boolean var86 = !var82 && !var84;
         boolean var92 = var70
            && (var8.fEMLhMukTy == null || var8.fEMLhMukTy.spans().length > 0 && var8.fIyMykpLej + var8.fEMLhMukTy.spans()[0].bottom() <= var43 + 1);
         if (!var92 && mhEczmKKYS(var8, var12.top) && (!var86 || mhFibwkotC(var8, var12.top, var33))) {
            if (var23.foliage() && var80 == var40 + 1 && var40 + 1 < var73 && CMbyHNvHHS.EXACT.get() != null) {
               BlockState[] var97 = this.mIsQvUZhPn(
                  var20, var21, var29, var33, var38, (BlockState)(var52 != null ? var52 : var12.top), var16, () -> mOjRyZPTGM(var6, var20, var21, var46, var74)
               );
               if (var97 != null && var80 + var97.length <= mIArScyAHF(var8, var80)) {
                  var80 = this.mGVXuCXUps(var5, var97, var80, var73, var33);
               }
            }

            var80 = this.mzRCtXjAUe(var5, var8, var80, var73, var33, var57, null, var80);
         } else {
            var8.fhXHMShIWx = false;
         }

         if (var8.ground != null && !var82 && !var84 && mlFfmVqwWL(var12.top)) {
            var5.mBhCzrWpRp(var40, var8.ground);
            CMlVTAbKUC.fQdUBJzWWv.incrementAndGet();
         }
      }

      if (var23.foliage() && var80 <= var40 + 1 && var40 + 1 < var73) {
         BlockState[] var87 = this.mIsQvUZhPn(
            var20, var21, var29, var33, var38, (BlockState)(var52 != null ? var52 : var12.top), var16, () -> mOjRyZPTGM(var6, var20, var21, var46, var74)
         );
         if (var87 != null) {
            var80 = this.mGVXuCXUps(var5, var87, Math.max(var80, var40 + 1), var73, var33);
         }
      }

      if (var23.foliage()
         && var80 == var72
         && var72 > var40 + 1
         && var72 < var73
         && var5.count() > 0
         && var5.state(var5.count() - 1).m_60819_().m_205070_(FluidTags.f_13131_)) {
         BlockState[] var88 = CMbyHNvHHS.mMsXEQkMvE(
            this.seed,
            var20,
            var72 + this.minY,
            var21,
            this.water,
            var38 == null ? CrTqrOLcrt.foliageFor(var33) : CrTqrOLcrt.foliageFor(var33, var38),
            false,
            null
         );
         if (var88 != null && !CMbyHNvHHS.mzqQgohlEH(var88[0])) {
            var80 = this.mGVXuCXUps(var5, var88, var80, var73, var33);
         }
      }

      CMlVTAbKUC.NhSOjnmmxT var89 = var10.msTFWNmkuU() ? null : var10.mTclOaLlIf(var20, var21, Math.max(var40, var72 - 1), var11);
      if (var89 != null) {
         var80 = this.mkRVllahbX(var5, var89, var11[0], var80, var73, var33, var40 + 1, var80 > var72 ? var72 : Math.max(var72, var80));
         int var93 = var5.count() - 1;
         if (var93 >= 0
            && var5.top(var93) == var80
            && var80 >= var72
            && var80 + 1 < var73
            && mTkXeeuIBk(var5.state(var93))
            && mwUKUdcZXV(var33, var14, var20, var80 + this.minY, var21, var27)) {
            var5.mIKjlzIxNE(var80, var80 + 1, this.fbcsiXXzXN, var33);
            var80++;
         }
      }

      if (var13 != null && var40 + 1 >= var72) {
         var80 = this.mRTFKinscm(var5, var13, var80, var73, var33, null, var80);
      }

      if (var78 && var80 == var40 + 1 && var80 + 1 < var73 && mMSPTQKafI(var5)) {
         if (var12.top.m_61138_(BlockStateProperties.f_61451_)) {
            var5.mkGwmryOvw((BlockState)var12.top.m_61124_(BlockStateProperties.f_61451_, true));
         }

         var5.mIKjlzIxNE(var80, var80 + 1, this.fbcsiXXzXN, var33);
         var80++;
      }

      if (var80 < var73) {
         var5.mIKjlzIxNE(var80, var73, this.air, var33);
      }

      if (var24) {
         long var94 = System.nanoTime();
         CcMAwUJJmj.mVmVEMixWb(var31 - var25, var34 - var31, var94 - var34);
      }
   }

   private static boolean mOjRyZPTGM(CHGMGBDNqn var0, int var1, int var2, int var3, int var4) {
      return var3 >= var4
         ? false
         : var0.mzChUVUhiG(var1 + 1, var2, CdxjPhsaIm.DRAFT) < var3
            || var0.mzChUVUhiG(var1 - 1, var2, CdxjPhsaIm.DRAFT) < var3
            || var0.mzChUVUhiG(var1, var2 + 1, CdxjPhsaIm.DRAFT) < var3
            || var0.mzChUVUhiG(var1, var2 - 1, CdxjPhsaIm.DRAFT) < var3;
   }

   private BlockState[] mIsQvUZhPn(
      int var1, int var2, int var3, Holder<Biome> var4, Block var5, BlockState var6, CqJHARWxaT.NXtdLlbBLU var7, BooleanSupplier var8
   ) {
      Long2ObjectOpenHashMap var9 = CrTqrOLcrt.EXACT_SEA_PLANTS && !CrTqrOLcrt.hasLearnedPlants(var4) ? CMbyHNvHHS.EXACT.get() : null;
      BlockState[] var10;
      if (var9 != null) {
         var10 = (BlockState[])var9.get(BlockPos.m_121882_(var1, 0, var2));
         if (var10 != null && !CMbyHNvHHS.mxOmDNRqtu(var10[0], var6)) {
            var10 = null;
         }

         if (var10 == null && (var7 == null || !var7.mQtvqfRtZW(var4))) {
            var10 = CMbyHNvHHS.mMsXEQkMvE(
               this.seed, var1, var3 + 1, var2, var6, var5 == null ? CrTqrOLcrt.foliageFor(var4) : CrTqrOLcrt.foliageFor(var4, var5), true, var8
            );
         }
      } else {
         var10 = CMbyHNvHHS.mMsXEQkMvE(
            this.seed, var1, var3 + 1, var2, var6, var5 == null ? CrTqrOLcrt.foliageFor(var4) : CrTqrOLcrt.foliageFor(var4, var5), false, var8
         );
      }

      return var10 != null && !CMbyHNvHHS.mzqQgohlEH(var10[0]) ? var10 : null;
   }

   private static int mIArScyAHF(ChCnTdxhgr.NbSwRQLmwp var0, int var1) {
      if (var0.fEMLhMukTy == null) {
         return var0.fuFXyzBszB != CFJEmhErmA.BAMBOO && !var0.trunk ? Math.max(var1, Math.min(var0.fHpTDYaWTG, var0.fRnrVdgejS - 1)) : var1;
      }

      int var2 = var0.fIyMykpLej + var0.fEMLhMukTy.spans()[0].bottom();
      return var0.fEMLhMukTy.rooted() && var2 > var1 && var2 - var1 <= 8 ? var1 : var2;
   }

   private BlockState[] mXSHActmyd(int var1, int var2, int var3, Holder<Biome> var4, Block var5, BlockState var6) {
      Long2ObjectOpenHashMap var7 = CrTqrOLcrt.EXACT_SEA_PLANTS && !CrTqrOLcrt.hasLearnedPlants(var4) ? CMbyHNvHHS.EXACT.get() : null;
      BlockState[] var8;
      if (var7 != null) {
         var8 = (BlockState[])var7.get(BlockPos.m_121882_(var1, 0, var2));
      } else {
         CMbyHNvHHS.UNDER_WATER.set(true);

         try {
            var8 = CMbyHNvHHS.mCQSnyzPgQ(this.seed, var1, var3 + 1, var2, var6, var5 == null ? CrTqrOLcrt.foliageFor(var4) : CrTqrOLcrt.foliageFor(var4, var5));
         } finally {
            CMbyHNvHHS.UNDER_WATER.set(false);
         }
      }

      return var8 != null && CMbyHNvHHS.mzqQgohlEH(var8[0]) && CMbyHNvHHS.mxOmDNRqtu(var8[0], var6) ? var8 : null;
   }

   private int mGVXuCXUps(CbtZMaEVcB var1, BlockState[] var2, int var3, int var4, Holder<Biome> var5) {
      int var6 = var3;

      for (BlockState var10 : var2) {
         if (var6 + 1 > var4) {
            return var6;
         }

         var1.mIKjlzIxNE(var6, var6 + 1, var10, var5);
         var6++;
      }

      return var6;
   }

   private static boolean mhFibwkotC(ChCnTdxhgr.NbSwRQLmwp var0, BlockState var1, Holder<Biome> var2) {
      return var1 != null
            && var0.fuFXyzBszB != null
            && var0.fuFXyzBszB.log().m_204336_(BlockTags.f_13106_)
            && var2.m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false)
         ? var1.m_204336_(BlockTags.f_144274_)
            || var1.m_60713_(Blocks.f_50093_)
            || var1.m_60713_(Blocks.f_50129_)
            || var1.m_60713_(Blocks.f_50127_)
            || var1.m_60713_(Blocks.f_152499_)
         : true;
   }

   private static boolean mlFfmVqwWL(BlockState var0) {
      return var0 != null
         && (
            var0.m_204336_(BlockTags.f_144274_)
               || var0.m_60713_(Blocks.f_50440_)
               || var0.m_60713_(Blocks.f_50599_)
               || var0.m_60713_(Blocks.f_50546_)
               || var0.m_60713_(Blocks.f_50195_)
         );
   }

   private static boolean mhEczmKKYS(ChCnTdxhgr.NbSwRQLmwp var0, BlockState var1) {
      return var0.fuFXyzBszB != null && var0.fuFXyzBszB.log().m_60734_() instanceof CactusBlock ? var1 != null && var1.m_204336_(BlockTags.f_13029_) : true;
   }

   private void mcgppbsOgZ(CbtZMaEVcB var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var3 > var2) {
         int var6 = Mth.m_14045_(var5 - 15, var2, var3);
         if (var6 > var2) {
            var1.mEURCnSIDV(var2, var6, this.water, var4, 0);
         }

         for (int var7 = var6; var7 < var3; var7++) {
            var1.mEURCnSIDV(var7, var7 + 1, this.water, var4, Mth.m_14045_(15 - (var5 - var7), 0, 15));
         }
      }
   }

   private static int mjnnBahFmf(int var0) {
      return Mth.m_14045_(15 - var0, 0, 15);
   }

   private Holder<Biome> mjwIvxEufA(CHGMGBDNqn var1, int var2, int var3, int var4) {
      Object[] var5 = this.ftBcqypLsa.get();
      if (var5 == null || var5[0] != var1) {
         var5 = new Object[]{
            var1, new CzYqXsuMFk((var1x, var2x, var3x) -> var1.mDcWuJDTvg(var1x << 2, var2x << 2, var3x << 2), BiomeManager.m_47877_(this.seed))
         };
         this.ftBcqypLsa.set(var5);
      }

      return ((CzYqXsuMFk)var5[1]).mSSOnmlUql(var2, var3, var4);
   }

   private void mcuhXomTtp(
      CdgybSMueM.NaOkNTrUGR var1, CHGMGBDNqn var2, COOcuACjjM.NOvgORUvzy var3, Holder<Biome> var4, int var5, int var6, int var7, int var8, int var9
   ) {
      CdgybSMueM.NRiCKSPyGn var10 = CdgybSMueM.forStride(var3.rule(), var4, var9);
      if (var10 != null) {
         int var11 = var6 + 1 < var8 ? var8 : Integer.MIN_VALUE;
         var10.cover(var4, var5, var6, var7, var11, var1);
         if (var1.top == null) {
            var1.top = this.stone;
         }

         if (var1.filler == null) {
            var1.filler = this.stone;
         }
      } else {
         var1.depth = 0;
         Holder var13 = fEbjvTWoNu && fZfVmZuhqd && var9 == 1 ? this.mjwIvxEufA(var2, var5, var6, var7) : var4;
         CdgybSMueM.NRiCKSPyGn var12 = !fEbjvTWoNu && var6 + 1 >= var8 ? null : CdgybSMueM.compiledRuleFor(var13);
         if (var12 != null
            && var12.cover(var13, var5, var6, var7, var6 + 1 < var8 ? var8 : Integer.MIN_VALUE, var1)
            && var1.top != null
            && var1.top.m_280555_()
            && !var1.ffMahVsQDf) {
            if (var1.filler == null || !var1.filler.m_280555_()) {
               var1.filler = var3.fillerAt(var6);
            }

            return;
         }

         var1.top = var3.surfaceAt(var6);
         var1.filler = var3.fillerAt(var6);
         var1.ffMahVsQDf = var3.bandedAt(var6);
         var1.fXBqqgGOYd = var3.banded();
      }
   }

   private int mXBOazKKYP(
      CbtZMaEVcB var1,
      CHGMGBDNqn var2,
      COOcuACjjM var3,
      CdgybSMueM.NaOkNTrUGR var4,
      int[] var5,
      int var6,
      int var7,
      int var8,
      int var9,
      Holder<Biome> var10,
      int var11
   ) {
      int var12 = var9 - this.minY;
      int var13 = 0;
      Holder var14 = null;

      for (int var15 = var6 - 1; var15 >= 1; var15--) {
         int var16 = Math.max(var13, var5[2 * var15] - this.minY);
         int var17 = var5[2 * var15 + 1];
         Holder var18 = var2.mDcWuJDTvg(var7, Math.max(var17, var9), var8);
         this.mQUYoCDMrg(var1, var13, var16, var14 != null ? var14 : var18, var12);
         this.mcuhXomTtp(var4, var2, var3.mVqACRedVJ(var18), var18, var7, var17, var8, var9, var11);
         this.mainVKVspS(var1, var2, var4, var7, var8, var16, var17 - this.minY, null, var18, var12, var11);
         var13 = var17 - this.minY + 1;
         var14 = var18;
      }

      int var19 = Math.max(var13, var5[0] - this.minY);
      this.mQUYoCDMrg(var1, var13, var19, var14 != null ? var14 : var10, var12);
      return var19;
   }

   void mTVaILuzSD(CbtZMaEVcB var1, CHGMGBDNqn var2, COOcuACjjM var3, CJXfFzCZTL var4, int[] var5, int var6, int var7) {
      int var8 = var4.mNGwFUsAtd(var6, var7, var5);
      int var9 = var2.merLKrsbZO();
      int var10 = var9 - this.minY;
      int var11 = this.maxY - this.minY;
      int var12 = var8 > 0 ? var5[2 * var8 - 1] : var9;
      Holder var13 = var2.mDcWuJDTvg(var6, Math.max(var12, var9), var7);
      COOcuACjjM.NOvgORUvzy var14 = var3.mVqACRedVJ(var13);
      boolean var15 = var13.m_203656_(BiomeTags.f_207603_) || var13.m_203656_(BiomeTags.f_207605_);
      int var16 = 0;

      for (int var17 = 0; var17 < var8; var17++) {
         int var18 = Math.max(var16, var5[2 * var17] - this.minY);
         int var19 = Math.min(var5[2 * var17 + 1], this.maxY - 2) - this.minY;
         if (var19 >= var18) {
            this.mQUYoCDMrg(var1, var16, var18, var13, var10);
            int var20 = Math.max(var18, var19 - 3);
            int var21 = var19 + this.minY;
            if (var20 > var18) {
               var1.mIKjlzIxNE(var18, var20, this.stone, var13);
            }

            boolean var22 = var21 >= var9 && var15;
            if (var19 > var20) {
               var1.mIKjlzIxNE(var20, var19, var22 ? Blocks.f_50493_.m_49966_() : var14.fillerAt(var21), var13);
            }

            var1.mIKjlzIxNE(var19, var19 + 1, var22 ? Blocks.f_50440_.m_49966_() : (var21 >= var9 ? var14.surfaceAt(var21) : var14.fillerAt(var21)), var13);
            var16 = var19 + 1;
         }
      }

      this.mQUYoCDMrg(var1, var16, var11, var13, var10);
   }

   private void mQUYoCDMrg(CbtZMaEVcB var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var3 > var2) {
         int var6 = Math.min(var3, var5);
         if (var6 > var2) {
            this.mcgppbsOgZ(var1, var2, var6, var4, var5);
         }

         int var7 = Math.max(var2, var6);
         if (var3 > var7) {
            var1.mIKjlzIxNE(var7, var3, this.air, var4);
         }
      }
   }

   private void mainVKVspS(
      CbtZMaEVcB var1,
      CHGMGBDNqn var2,
      CdgybSMueM.NaOkNTrUGR var3,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      Holder<Biome> var9,
      int var10,
      int var11
   ) {
      if (var3.depth > 0) {
         this.mwUZRQEzHI(var1, var3, var6, var7, var8, var9, var10, var11);
      } else if (var3.ffMahVsQDf) {
         this.mjwyKeuZof(var1, var2, var4, var5, var6, var7, var8, var9);
      } else if (var3.fXBqqgGOYd && var7 > 63 - this.minY) {
         this.mjwyKeuZof(var1, var2, var4, var5, var6, var7, var8 != null ? var8 : var3.top, var9);
      } else {
         int var12 = Math.max(1, var11);
         int var13 = Math.max(var6, var7 + 1 - var12);
         int var14 = Math.max(var6, var13 - 4);
         if (var14 > var6) {
            var1.mEURCnSIDV(var6, var14, this.stone, var9, 0);
         }

         if (var13 > var14) {
            var1.mEURCnSIDV(var14, var13, var3.filler, var9, 0);
         }

         BlockState var15 = var8 != null ? var8 : var3.top;
         var1.mEURCnSIDV(var13, var7 + 1, var15, var9, var7 + 1 < var10 ? mjnnBahFmf(var10 - var7 - 1) : 15);
      }
   }

   private void mwUZRQEzHI(CbtZMaEVcB var1, CdgybSMueM.NaOkNTrUGR var2, int var3, int var4, BlockState var5, Holder<Biome> var6, int var7, int var8) {
      int var9 = Math.max(var3, var4 + 1 - Math.max(1, var8));
      int var10 = Math.max(var3, Math.min(var9, var4 + 1 - var2.depth));
      if (var10 > var3) {
         var1.mEURCnSIDV(var3, var10, this.stone, var6, 0);
      }

      int var11 = var10;

      while (var11 < var9) {
         BlockState var12 = var2.fQIKJPcqzz[var4 - var11];
         int var13 = var11 + 1;

         while (var13 < var9 && var2.fQIKJPcqzz[var4 - var13] == var12) {
            var13++;
         }

         var1.mEURCnSIDV(var11, var13, var12, var6, 0);
         var11 = var13;
      }

      BlockState var14 = var5 != null ? var5 : var2.top;
      var1.mEURCnSIDV(var9, var4 + 1, var14, var6, var4 + 1 < var7 ? mjnnBahFmf(var7 - var4 - 1) : 15);
   }

   private static boolean mMTBccpVzU(
      CqJHARWxaT.NXtdLlbBLU var0, int var1, int var2, ChCnTdxhgr.NALvVqxbyA var3, int var4, ChCnTdxhgr.NbSwRQLmwp var5, long var6
   ) {
      var5.clear();
      ChCnTdxhgr.mKknkyoplR(var6, var1, var2, var0, var3, var4, var5);
      return var5.fhXHMShIWx;
   }

   private static boolean mTkXeeuIBk(BlockState var0) {
      return !var0.m_60795_() && !var0.m_204336_(BlockTags.f_215833_) && var0.m_60819_().m_76178_()
         ? var0.m_204336_(BlockTags.f_215834_) || Block.m_49918_(var0.m_60812_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_), Direction.UP)
         : false;
   }

   private static boolean mMSPTQKafI(CbtZMaEVcB var0) {
      return var0.count() > 0 && mTkXeeuIBk(var0.state(var0.count() - 1));
   }

   private static boolean musmlNpoqQ(BlockState var0) {
      return !var0.m_204336_(BlockTags.f_215833_);
   }

   private static boolean mwUKUdcZXV(Holder<Biome> var0, MutableBlockPos var1, int var2, int var3, int var4, int var5) {
      return ((Biome)var0.m_203334_()).m_198904_(var1.m_122178_(var2, var3, var4));
   }

   private static BlockState mfqkgtBTwf(CMlVTAbKUC.NhSOjnmmxT var0, int var1) {
      for (CMlVTAbKUC.NPFGPetUSB var5 : var0.spans()) {
         if (var1 >= var5.bottom() && var1 < var5.top()) {
            return var5.state().m_280555_() ? var5.state() : null;
         }
      }

      return null;
   }

   private int mRTFKinscm(CbtZMaEVcB var1, CMlVTAbKUC.NhSOjnmmxT var2, int var3, int var4, Holder<Biome> var5, BlockState var6, int var7) {
      int var8 = var3;

      for (CMlVTAbKUC.NPFGPetUSB var12 : var2.spans()) {
         int var13 = var12.bottom();
         int var14 = Math.min(var4 - 1, var12.top());
         if (var14 > var8) {
            if (var13 > var8) {
               int var15 = Math.min(var13, var7);
               if (var6 != null && var15 > var8) {
                  this.mcgppbsOgZ(var1, var8, var15, var5, var7);
                  var8 = var15;
               }

               if (var13 > var8) {
                  var1.mIKjlzIxNE(var8, var13, this.air, var5);
                  var8 = var13;
               }
            }

            if (var6 != null && var14 <= var7) {
               var1.mEURCnSIDV(var8, var14, var12.state(), var5, mjnnBahFmf(var7 - var14));
            } else {
               var1.mIKjlzIxNE(var8, var14, var12.state(), var5);
            }

            var8 = var14;
         }
      }

      return var8;
   }

   private void mjwyKeuZof(CbtZMaEVcB var1, CHGMGBDNqn var2, int var3, int var4, int var5, int var6, BlockState var7, Holder<Biome> var8) {
      int var9 = Math.max(var5, Math.min(var6 - 24, 63 - this.minY));
      if (var9 > var5) {
         var1.mEURCnSIDV(var5, var9, this.stone, var8, 0);
      }

      int var10 = var9;
      int var11 = var2.mTaQGrgmNQ(var3, var4);
      BlockState var12 = var2.mZkellusbk(var11, this.minY + var9);

      for (int var13 = var9 + 1; var13 <= var6; var13++) {
         BlockState var14 = var2.mZkellusbk(var11, this.minY + var13);
         if (var14 != var12) {
            var1.mEURCnSIDV(var10, var13, var12, var8, 0);
            var10 = var13;
            var12 = var14;
         }
      }

      if (var7 != null) {
         if (var6 > var10) {
            var1.mEURCnSIDV(var10, var6, var12, var8, 0);
         }

         var1.mIKjlzIxNE(var6, var6 + 1, var7, var8);
      } else {
         var1.mIKjlzIxNE(var10, var6 + 1, var12, var8);
      }
   }

   private int mkRVllahbX(CbtZMaEVcB var1, CMlVTAbKUC.NhSOjnmmxT var2, int var3, int var4, int var5, Holder<Biome> var6, int var7, int var8) {
      int var9 = var3 + var2.spans()[0].bottom();
      int var10 = var4;
      CbtZMaEVcB var11 = this.fNmEsyaZoB.get();
      var11.clear();
      int var12 = var4;
      if (var9 < var4) {
         var10 = Math.min(var4, Math.max(var9, var7 - 24));

         for (int var13 = 0; var13 < var1.count(); var13++) {
            if (var1.top(var13) > var10) {
               var11.mbRjKpuDpv(
                  Math.max(var10, var1.maXKElgpKA(var13)),
                  var1.top(var13),
                  var1.state(var13),
                  var1.mRrcQXCDOe(var13),
                  var1.mbifFCStvl(var13) >> 4,
                  var1.mbifFCStvl(var13) & 15
               );
            }
         }

         var1.moaNYXrzoP(var10);
      }

      CMlVTAbKUC.NPFGPetUSB[] var26 = var2.spans();
      boolean var14 = !fOfFKntlse && var3 + var26[var26.length - 1].top() >= var7;
      boolean var15 = false;
      if (var14) {
         for (int var16 = 0; var16 < var11.count(); var16++) {
            if (var11.top(var16) > var7 && !var11.state(var16).m_60795_() && var11.state(var16).m_60819_().m_76178_()) {
               var15 = var11.maXKElgpKA(var16) <= var7;
               break;
            }
         }
      }

      for (CMlVTAbKUC.NPFGPetUSB var19 : var26) {
         int var20 = var3 + var19.bottom();
         int var21 = Math.min(var5 - 1, var3 + var19.top());
         if (var21 > var10) {
            if (var20 > var10) {
               int var22 = Math.min(var20, var14 ? Math.min(var12, var7) : var12);

               for (int var23 = 0; var23 < var11.count() && var10 < var22; var23++) {
                  int var24 = Math.max(var10, var11.maXKElgpKA(var23));
                  int var25 = Math.min(var22, var11.top(var23));
                  if (var25 > var24) {
                     if (var24 > var10) {
                        this.mXsvIMKkVz(var1, var10, var24, var6, var8);
                     }

                     var1.mbRjKpuDpv(var24, var25, var11.state(var23), var11.mRrcQXCDOe(var23), var11.mbifFCStvl(var23) >> 4, var11.mbifFCStvl(var23) & 15);
                     var10 = var25;
                  }
               }

               if (var20 > var10) {
                  this.mXsvIMKkVz(var1, var10, var20, var6, var8);
               }

               var10 = var20;
            }

            var1.mEURCnSIDV(var10, var21, var19.state(), var6, var21 <= var8 ? mjnnBahFmf(var8 - var21) : 15);
            var10 = var21;
         }
      }

      if (var15 && var10 < var4) {
         int var29 = Math.min(var4, Math.max(var10, var8));
         if (var29 > var10) {
            this.mXsvIMKkVz(var1, var10, var29, var6, var8);
            var10 = var29;
         }

         return var10;
      } else {
         if (var10 < var4) {
            for (int var28 = 0; var28 < var11.count() && var10 < var4; var28++) {
               int var30 = Math.max(var10, var11.maXKElgpKA(var28));
               int var31 = Math.min(var4, var11.top(var28));
               if (var31 > var30) {
                  if (var30 > var10) {
                     this.mXsvIMKkVz(var1, var10, var30, var6, var8);
                  }

                  var1.mbRjKpuDpv(var30, var31, var11.state(var28), var11.mRrcQXCDOe(var28), var11.mbifFCStvl(var28) >> 4, var11.mbifFCStvl(var28) & 15);
                  var10 = var31;
               }
            }

            if (var10 < var4) {
               this.mXsvIMKkVz(var1, var10, var4, var6, var8);
               var10 = var4;
            }
         }

         return var10;
      }
   }

   private void mXsvIMKkVz(CbtZMaEVcB var1, int var2, int var3, Holder<Biome> var4, int var5) {
      int var6 = Math.min(var3, var5);
      if (var6 > var2) {
         this.mcgppbsOgZ(var1, var2, var6, var4, var5);
         var2 = var6;
      }

      if (var3 > var2) {
         var1.mIKjlzIxNE(var2, var3, this.air, var4);
      }
   }

   private int mzRCtXjAUe(CbtZMaEVcB var1, ChCnTdxhgr.NbSwRQLmwp var2, int var3, int var4, Holder<Biome> var5, IntPredicate var6, BlockState var7, int var8) {
      if (var2.fEMLhMukTy != null) {
         return this.mZMDyzygPi(var1, var2, var3, var4, var5, var6, var7, var8);
      }

      int var9 = Math.min(var2.fRnrVdgejS, var4 - 2);
      if (var9 <= var3) {
         return var3;
      }

      CdWbeBQrIi var10 = var2.fuFXyzBszB;
      int var11 = var3;
      if (var10 == CFJEmhErmA.BAMBOO) {
         CDKJhXGusA.mHtFbmmMgu(var1, var3, var9, var5);
         return var9;
      }

      if (var2.trunk) {
         int var12 = Math.min(var2.fPCuoocQnF, var9);
         if (var12 > var3) {
            var1.mIKjlzIxNE(var3, var12, var10.log(), var5);
            var11 = var12;
         }
      }

      int var13 = Math.max(var11, Math.min(var2.fHpTDYaWTG, var9 - 1));
      if (var13 > var11) {
         var1.mIKjlzIxNE(var11, var13, this.air, var5);
         var11 = var13;
      }

      var1.mIKjlzIxNE(var11, var9, var10.leaves(), var5);
      if (var9 + 1 < var4 && var6.test(var9) && mMSPTQKafI(var1)) {
         var1.mIKjlzIxNE(var9, var9 + 1, this.fbcsiXXzXN, var5);
         return var9 + 1;
      } else {
         return var9;
      }
   }

   private int mZMDyzygPi(CbtZMaEVcB var1, ChCnTdxhgr.NbSwRQLmwp var2, int var3, int var4, Holder<Biome> var5, IntPredicate var6, BlockState var7, int var8) {
      int var9 = var3;
      boolean var10 = true;

      for (CMlVTAbKUC.NPFGPetUSB var14 : var2.fEMLhMukTy.spans()) {
         int var15 = var2.fIyMykpLej + var14.bottom();
         if (var10 && var2.fEMLhMukTy.rooted() && var15 > var9 && var15 - var9 <= 8) {
            var15 = var9;
         }

         var10 = false;
         int var16 = Math.min(var4 - 1, var2.fIyMykpLej + var14.top());
         if (var7 != null && var14.state().m_204336_(BlockTags.f_13051_)) {
            var16 = Math.min(var16, var8 - 1);
         }

         if (var16 > var9 && var16 > var15) {
            if (var15 > var9) {
               int var17 = Math.min(var15, var8);
               if (var7 != null && var17 > var9) {
                  this.mcgppbsOgZ(var1, var9, var17, var5, var8);
                  var9 = var17;
               }

               if (var15 > var9) {
                  var1.mIKjlzIxNE(var9, var15, this.air, var5);
                  var9 = var15;
               }
            }

            if (var7 != null && var16 <= var8) {
               var1.mEURCnSIDV(var9, var16, var14.state(), var5, mjnnBahFmf(var8 - var16));
            } else {
               var1.mIKjlzIxNE(var9, var16, var14.state(), var5);
            }

            var9 = var16;
         }
      }

      if (var9 > var3 && var9 + 1 < var4 && mMSPTQKafI(var1) && var6.test(var9)) {
         var1.mIKjlzIxNE(var9, var9 + 1, this.fbcsiXXzXN, var5);
         var9++;
      }

      return var9;
   }
}
