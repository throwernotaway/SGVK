package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.IntPredicate;
import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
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

final class COmSoquwlz {
   static final int fEfsQrPJVN = Integer.getInteger("seedgen.groundfinishstride", 2);
   private static final boolean fQTbcClrDl = !"false".equals(System.getProperty("seedgen.cellprelim"));
   private static final int fDyOTOKVKN = 4;
   private static final int fQvKZeiiyf = 24;
   private static final int flyljceXyK = 63;
   static final int fucgHUdoJL = 15;
   static final int fwUNYvZgJZ = 0;
   private static final int fuqcJbOseo = 0;
   private static final int fIUnROPyYp = 4;
   private final BlockState air = Blocks.AIR.defaultBlockState();
   private final BlockState water = Blocks.WATER.defaultBlockState();
   private final BlockState stone = Blocks.STONE.defaultBlockState();
   private final BlockState fYZzAHQedA = Blocks.SNOW_BLOCK.defaultBlockState();
   private final BlockState fBPvFkOwHL = Blocks.SNOW.defaultBlockState();
   private final BlockState ice = Blocks.ICE.defaultBlockState();
   private final BlockState fJivUGrIIA = Blocks.KELP_PLANT.defaultBlockState();
   private final long seed;
   private final int minY;
   private final int maxY;
   private static final int flVziSFWRK = 6;
   private final CdPZupdoPs badlands;
   private static final boolean fKlZAmUPiR = !"false".equals(System.getProperty("seedgen.overhang"));
   private static final boolean fYQCzeiQsx = Boolean.getBoolean("seedgen.featuresonpieces");
   private static final boolean foveeUUmKJ = !"false".equals(System.getProperty("seedgen.dryrule"));
   private static final boolean flYPgrErRg = !"false".equals(System.getProperty("seedgen.zoomedrule"));
   private final ThreadLocal<Object[]> fISabDxulR = new ThreadLocal<>();
   private static final int fostlCTbIq = 24;
   private final ThreadLocal<CuqBXpKLyW> fqQIiwicFH = ThreadLocal.withInitial(() -> new CuqBXpKLyW(0, 15, Integer.MAX_VALUE));

   COmSoquwlz(long var1, int var3, int var4, CdPZupdoPs var5) {
      this.seed = var1;
      this.minY = var3;
      this.maxY = var4;
      this.badlands = var5;
   }

   void mchEAtSHFS(
      int var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      CuqBXpKLyW var5,
      CsHtdNXnNq var6,
      CZlnhblvMF var7,
      CbYYtQCeyd.NHoXMwxlTG var8,
      CGzKrxqLyO var9,
      CShmMBuESA var10,
      int[] var11,
      CvbgvSSBvy.NBVjbeLJVa var12,
      CmcpKDhWuF.NoMJdZqMJx var13,
      MutableBlockPos var14,
      int[] var15,
      CNhGsBuggU.NRYfardeGt var16,
      CeVVQHmhCk var17,
      CeVVQHmhCk.NVtATuSYep var18,
      MutableBlockPos var19,
      int var20,
      int var21,
      int var22,
      CGFHpkBWJI var23
   ) {
      boolean var24 = CyRreQNIEr.mxfATjlokG();
      long var25 = var24 ? System.nanoTime() : 0L;
      var8.ground = null;
      int var27 = var6.mlJklhhruG();
      int var28 = 0;
      int var29;
      if (var6.layered()) {
         var28 = var6.mzCJRomIpy(var20, var21, var22, var15, var1);
         var29 = Mth.clamp(var28 > 0 ? var15[1] : this.minY, this.minY, this.maxY - 2);
         var15[0] = Math.min(var15[0], var29);
      } else {
         int var30 = var1 != Integer.MIN_VALUE ? var1 : var6.mYDNvUxeWR(var20, var21, CClxoHvmmM.STANDARD, var22);
         var29 = Mth.clamp(var30, this.minY, this.maxY - 2);
      }

      CGzKrxqLyO var69 = var22 < var6.mfSdDPvaAA() ? var9 : null;
      long var31 = var24 ? System.nanoTime() : 0L;
      Holder var33 = var4 != null && var28 == 0 ? var4 : var6.mcTLXXrWRF(var20, Math.max(var29, var27), var21);
      long var34 = var24 ? System.nanoTime() : 0L;
      CZlnhblvMF.NySjhpWGLA var36 = var7.mHSOMuajrP(var33);
      CsxmmRYPJh var37 = CsxmmRYPJh.active;
      Block var38 = var37 != null && CygqBurAyQ.marked(var33) ? var37.at(var6, var20, var21) : null;
      CbYYtQCeyd.NQuNwYmZZU var39 = var38 == null ? var36.trees() : CygqBurAyQ.ruleFor(var33, var38, var36.trees());
      int var40 = var29 - this.minY;
      int var41 = var27;
      if (var28 == 0 && var3 == Integer.MIN_VALUE) {
         long var42 = var6.mbCPORHJMT(var20, var29, var21, var33, var22);
         if (var42 != Long.MIN_VALUE) {
            var29 = Math.min((int)(var42 >> 32), this.maxY - 2);
            var40 = var29 - this.minY;
            var41 = (int)var42;
         }
      } else if (var28 == 0) {
         var41 = var6.mybcbdvZZf(var20, var29, var21, var33);
      }

      boolean var70 = false;
      int var43 = var29;
      if (var28 == 0 && var3 == Integer.MIN_VALUE) {
         CoAFRdkcPM.NpsGukxrKq var44 = CoAFRdkcPM.mnfIxwJkpE(this.seed);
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

      if (this.badlands != null && var28 == 0 && var3 == Integer.MIN_VALUE && var29 + 1 >= var41 && var33.is(Biomes.ERODED_BADLANDS)) {
         int var71 = this.badlands.mspivkkWZv(var20, var21);
         if (var71 > var29) {
            var29 = Math.min(var71, this.maxY - 2);
            var40 = var29 - this.minY;
         }
      }

      int var72 = var41 - this.minY;
      int var73 = this.maxY - this.minY;
      int var46 = var29;
      int var74 = var41;
      int var48 = var28 > 0 ? this.mgrnYMBuVt(var5, var6, var7, var12, var15, var28, var20, var21, var27, var33, var22) : 0;
      this.mppfLDGQvh(var12, var6, var36, var33, var20, var29, var21, var41, var22);
      if (var28 == 0 && var22 <= 4 && var29 < (fQTbcClrDl ? var6.mmYNZPUQmp(var20, var21) : var6.mhELrydUqI(var20, var21, CClxoHvmmM.DRAFT)) - 8) {
         var12.top = this.stone;
         var12.filler = this.stone;
         var12.fMAjZqqVmH = false;
         var12.felqOWNful = false;
         var12.depth = 0;
      }

      if (var13 != null && !CygqBurAyQ.paintingIsAMods(var33)) {
         BlockState var49 = maKyyMJHtU(var13, var40);
         if (var49 != null) {
            var12.top = var49;
         }
      }

      Long2ObjectOpenHashMap var75 = ClGzyzFDqt.fhEkmzWfYm.get();
      if (var75 != null && var28 == 0) {
         BlockState var76 = (BlockState)var75.get(BlockPos.asLong(var20, var29, var21));
         if (var76 != null) {
            var12.top = var76;
         }
      } else if (var28 == 0 && var23.foliage() && var29 + 1 >= var41) {
         CDtiGGXwJK var50 = CDtiGGXwJK.of(var33);
         BlockState var51 = var50 == null ? null : var50.at(this.seed, var20, var21, var12.top);
         if (var51 != null) {
            var12.top = var51;
         }
      }

      boolean var77 = var29 + 1 >= var41 && mFRbFWmOjo(var33, var14, var20, var29 + 1, var21, var27);
      boolean var78 = var77 && mIFaBiJsiw(var12.top);
      Object var52 = null;
      boolean var53 = var36.snowCapped();
      Holder var54 = var33;
      int var55 = var20;
      int var56 = var21;
      IntPredicate var57 = var7x -> var53 || mFRbFWmOjo(var54, var14, var55, var7x + this.minY, var56, var27);
      if (var28 == 0 && var3 != Integer.MIN_VALUE && var2 >= this.minY && var3 > var2 + 1 && var3 <= var29) {
         int var58 = var2 - this.minY;
         int var59 = var3 - this.minY;
         this.mWGxCSdspA(var5, var6, var12, var20, var21, var48, var58, null, var33, var72, var22);
         int var60 = Math.min(var59, var6.mybcbdvZZf(var20, var2, var21, var33) - this.minY);
         if (var60 > var58 + 1) {
            for (int var61 = var58 + 1; var61 < var60; var61++) {
               var5.miGelfblBT(var61, var61 + 1, this.water, var33, mtupLVYfGw(var60 - var61));
            }
         }

         if (var59 > Math.max(var58 + 1, var60)) {
            var5.miGelfblBT(Math.max(var58 + 1, var60), var59, this.air, var33, 12);
         }

         this.mWGxCSdspA(var5, var6, var12, var20, var21, var59, var40, (BlockState)var52, var33, var72, var22);
      } else {
         this.mWGxCSdspA(var5, var6, var12, var20, var21, var48, var40, (BlockState)var52, var33, var72, var22);
      }

      if (var28 == 0 && var22 <= fEfsQrPJVN && !CJxzxtYSLq.fXiAPrrmGN.isEmpty() && var5.count() > 0) {
         int var79 = var12.depth > 0
            ? var12.depth
            : (
               var12.fMAjZqqVmH || var12.felqOWNful
                  ? Integer.MAX_VALUE
                  : (var12.top == this.stone ? 0 : Math.max(1, var22) + (var12.filler == this.stone ? 0 : 4))
            );

         for (CJxzxtYSLq.NssXfgBuUD var83 : CJxzxtYSLq.fXiAPrrmGN) {
            if (var83.finish(var20, var21, var40, this.minY, var79, var29 + 1 >= var41, var33, var5, this.stone, var22)) {
               var12.top = var5.state(var5.count() - 1);
            }
         }
      }

      int var80 = var40 + 1;
      boolean var82 = var16 != null && var16.msFvSXRHoJ(var33);
      boolean var84 = false;
      if (var80 < var72) {
         BlockState[] var85 = var23.waterFeatures() ? this.mtBnhJRBKh(var20, var21, var29, var33, var38, var12.top) : null;
         if (var85 != null) {
            int var90 = var72 - var80;
            int var95 = Math.min(var85.length, var90);
            if (var95 < var85.length && !var85[0].is(Blocks.KELP_PLANT) && !var85[0].is(Blocks.KELP)) {
               var95 = 0;
            }

            for (int var98 = 0; var98 < var95; var98++) {
               int var65 = var80 + var98;
               BlockState var66 = var98 == var95 - 1 && var95 < var85.length ? Blocks.KELP.defaultBlockState() : var85[var98];
               var5.miGelfblBT(var65, var65 + 1, var66, var33, mtupLVYfGw(var72 - var65));
            }

            var80 += var95;
         } else if (var23.waterFeatures() && var36.kelpMaxHeight() > 0 && !CygqBurAyQ.kelpByFeature(var33)) {
            int var62 = CbYYtQCeyd.mtYFYhgydh(this.seed, var20, var21, var36.kelpMaxHeight());
            if (var62 > 0) {
               int var63 = Math.min(var72 - 1, var80 + var62);
               if (var63 > var80) {
                  for (int var64 = var80; var64 < var63; var64++) {
                     var5.miGelfblBT(var64, var64 + 1, this.fJivUGrIIA, var33, mtupLVYfGw(var72 - var64));
                  }

                  var80 = var63;
               }
            }
         }

         boolean var91 = var23.trees() && !var70 && (var23.waterFeatures() || !CygqBurAyQ.waterFor(var33).corals());
         boolean var96 = var91
            && !var82
            && var36.maxFeatureWaterDepth() > 0
            && var72 - var40 <= var36.maxFeatureWaterDepth()
            && CbYYtQCeyd.sample(this.seed, var20, var21, var72, var39, var69, var8, var16 != null);
         if (var96 && var8.fbmybxPdzU != null && !var8.fbmybxPdzU.floats()) {
            if (var8.fbmybxPdzU.log().is(BlockTags.CORAL_BLOCKS)) {
               if (var69 == null && var8.ftAQaGuRpZ != null) {
                  var8.fjcOYtwTFP = var40 + 1;
               }
            } else if (CygqBurAyQ.waterFor(var33).corals()) {
               var8.clear();
               var96 = false;
            }
         }

         if (var91 && var16 != null) {
            if (!var96) {
               var8.clear();
            }

            CbYYtQCeyd.mKRcpfWAuI(this.seed, var20, var21, var16, var69, var72, var8);
            var96 = var96 || var8.ffLOssmKGH;
         }

         if (CeVVQHmhCk.fLHPZNhgJn && var17 != null && CeVVQHmhCk.mrmboDZEBM(var33)) {
            CmcpKDhWuF.NoMJdZqMJx var99 = var17.mkizYVZJpb(var20, var21, var29, this.minY, var33, var19, var18);
            if (var99 != null && (!var96 || var8.ftAQaGuRpZ == null || var99.top() > var8.fjcOYtwTFP + var8.ftAQaGuRpZ.top())) {
               var8.ffLOssmKGH = true;
               var8.ftAQaGuRpZ = var99;
               var8.fjcOYtwTFP = 0;
               var96 = true;
            }
         }

         int var100 = var96 && var8.ftAQaGuRpZ != null ? Math.max(var80, var8.fjcOYtwTFP + var8.ftAQaGuRpZ.spans()[0].bottom()) : var72;
         boolean var101 = var23.waterFeatures()
            && var36.frozenChance() > 0.0F
            && (
               var16 != null
                  ? CbYYtQCeyd.myISwxNpIc(this.seed, var20, var21, var36.trees(), var16)
                  : CbYYtQCeyd.mlWQtxydOj(this.seed, var20, var21, var36.trees(), var8)
            );
         boolean var102 = var101 || var23.waterFeatures() && mFRbFWmOjo(var33, var14, var20, var72 + this.minY - 1, var21, var27);
         int var67 = var13 == null ? Integer.MAX_VALUE : var13.spans()[0].bottom();
         int var68 = Math.min(Math.min(var100, var67), var102 ? var72 - 1 : var72);
         this.mJrEMwlkJO(var5, var80, var68, var33, var72);
         var80 = Math.max(var80, var68);
         if (var96) {
            var80 = this.mGRebxksfd(var5, var8, var80, var73, var33, var57, this.water, var72);
         }

         if (var13 != null) {
            var80 = this.mmmxhwHRnt(var5, var13, var80, var73, var33, this.water, var72);
         }

         if (var102 && var80 < var72) {
            this.mJrEMwlkJO(var5, var80, var72 - 1, var33, var72);
            var5.mBzFguPWIq(Math.max(var80, var72 - 1), var72, this.ice, var33);
            var80 = var72;
         } else if (var80 < var72) {
            this.mJrEMwlkJO(var5, var80, var72, var33, var72);
            var80 = var72;
         }
      } else if (var23.trees()
         && (
            var82
               ? moJLDZBCVT(var16, var20, var21, var69, var80, var8, this.seed)
               : (var84 = fKlZAmUPiR && var16 != null && moJLDZBCVT(var16, var20, var21, var69, var80, var8, this.seed))
                  || var29 >= var36.minTreeY() && CbYYtQCeyd.sample(this.seed, var20, var21, var80, var39, var69, var8, var16 != null)
         )) {
         boolean var86 = !var82 && !var84;
         boolean var92 = var70
            && (var8.ftAQaGuRpZ == null || var8.ftAQaGuRpZ.spans().length > 0 && var8.fjcOYtwTFP + var8.ftAQaGuRpZ.spans()[0].bottom() <= var43 + 1);
         if (!var92 && mnKhGJtAUB(var8, var12.top) && (!var86 || mhGvZaqDQN(var8, var12.top, var33))) {
            if (var23.foliage() && var80 == var40 + 1 && var40 + 1 < var73 && ClGzyzFDqt.EXACT.get() != null) {
               BlockState[] var97 = this.mmfQMRYozs(
                  var20, var21, var29, var33, var38, (BlockState)(var52 != null ? var52 : var12.top), var16, () -> mwWbeWLhhf(var6, var20, var21, var46, var74)
               );
               if (var97 != null && var80 + var97.length <= micibNbPTx(var8, var80)) {
                  var80 = this.mIPEFUYiPU(var5, var97, var80, var73, var33);
               }
            }

            var80 = this.mGRebxksfd(var5, var8, var80, var73, var33, var57, null, var80);
         } else {
            var8.ffLOssmKGH = false;
         }

         if (var8.ground != null && !var82 && !var84 && mkEtPayVFh(var12.top)) {
            var5.mgPCeoARtY(var40, var8.ground);
            CmcpKDhWuF.fSaFlgUBTi.incrementAndGet();
         }
      }

      if (var23.foliage() && var80 <= var40 + 1 && var40 + 1 < var73) {
         BlockState[] var87 = this.mmfQMRYozs(
            var20, var21, var29, var33, var38, (BlockState)(var52 != null ? var52 : var12.top), var16, () -> mwWbeWLhhf(var6, var20, var21, var46, var74)
         );
         if (var87 != null) {
            var80 = this.mIPEFUYiPU(var5, var87, Math.max(var80, var40 + 1), var73, var33);
         }
      }

      if (var23.foliage()
         && var80 == var72
         && var72 > var40 + 1
         && var72 < var73
         && var5.count() > 0
         && var5.state(var5.count() - 1).getFluidState().is(FluidTags.WATER)) {
         BlockState[] var88 = ClGzyzFDqt.mXAvtRwSfm(
            this.seed,
            var20,
            var72 + this.minY,
            var21,
            this.water,
            var38 == null ? CygqBurAyQ.foliageFor(var33) : CygqBurAyQ.foliageFor(var33, var38),
            false,
            null
         );
         if (var88 != null && !ClGzyzFDqt.mwtPKaJyIn(var88[0])) {
            var80 = this.mIPEFUYiPU(var5, var88, var80, var73, var33);
         }
      }

      CmcpKDhWuF.NoMJdZqMJx var89 = var10.mghVlEeoqI() ? null : var10.manalFwtwO(var20, var21, Math.max(var40, var72 - 1), var11);
      if (var89 != null) {
         var80 = this.mYhwRtfkVx(var5, var89, var11[0], var80, var73, var33, var40 + 1, var80 > var72 ? var72 : Math.max(var72, var80));
         int var93 = var5.count() - 1;
         if (var93 >= 0
            && var5.top(var93) == var80
            && var80 >= var72
            && var80 + 1 < var73
            && mlgAWJyQUW(var5.state(var93))
            && mFRbFWmOjo(var33, var14, var20, var80 + this.minY, var21, var27)) {
            var5.mBzFguPWIq(var80, var80 + 1, this.fBPvFkOwHL, var33);
            var80++;
         }
      }

      if (var13 != null && var40 + 1 >= var72) {
         var80 = this.mmmxhwHRnt(var5, var13, var80, var73, var33, null, var80);
      }

      if (var78 && var80 == var40 + 1 && var80 + 1 < var73 && mjuEBPFCTD(var5)) {
         if (var12.top.hasProperty(BlockStateProperties.SNOWY)) {
            var5.meuIcZpRcN((BlockState)var12.top.setValue(BlockStateProperties.SNOWY, true));
         }

         var5.mBzFguPWIq(var80, var80 + 1, this.fBPvFkOwHL, var33);
         var80++;
      }

      if (var80 < var73) {
         var5.mBzFguPWIq(var80, var73, this.air, var33);
      }

      if (var24) {
         long var94 = System.nanoTime();
         CyRreQNIEr.mpKiMCdaBs(var31 - var25, var34 - var31, var94 - var34);
      }
   }

   private static boolean mwWbeWLhhf(CsHtdNXnNq var0, int var1, int var2, int var3, int var4) {
      return var3 >= var4
         ? false
         : var0.mhELrydUqI(var1 + 1, var2, CClxoHvmmM.DRAFT) < var3
            || var0.mhELrydUqI(var1 - 1, var2, CClxoHvmmM.DRAFT) < var3
            || var0.mhELrydUqI(var1, var2 + 1, CClxoHvmmM.DRAFT) < var3
            || var0.mhELrydUqI(var1, var2 - 1, CClxoHvmmM.DRAFT) < var3;
   }

   private BlockState[] mmfQMRYozs(
      int var1, int var2, int var3, Holder<Biome> var4, Block var5, BlockState var6, CNhGsBuggU.NRYfardeGt var7, BooleanSupplier var8
   ) {
      Long2ObjectOpenHashMap var9 = CygqBurAyQ.EXACT_SEA_PLANTS && !CygqBurAyQ.hasLearnedPlants(var4) ? ClGzyzFDqt.EXACT.get() : null;
      BlockState[] var10;
      if (var9 != null) {
         var10 = (BlockState[])var9.get(BlockPos.asLong(var1, 0, var2));
         if (var10 != null && !ClGzyzFDqt.msycVCKrCQ(var10[0], var6)) {
            var10 = null;
         }

         if (var10 == null && (var7 == null || !var7.msFvSXRHoJ(var4))) {
            var10 = ClGzyzFDqt.mXAvtRwSfm(
               this.seed, var1, var3 + 1, var2, var6, var5 == null ? CygqBurAyQ.foliageFor(var4) : CygqBurAyQ.foliageFor(var4, var5), true, var8
            );
         }
      } else {
         var10 = ClGzyzFDqt.mXAvtRwSfm(
            this.seed, var1, var3 + 1, var2, var6, var5 == null ? CygqBurAyQ.foliageFor(var4) : CygqBurAyQ.foliageFor(var4, var5), false, var8
         );
      }

      return var10 != null && !ClGzyzFDqt.mwtPKaJyIn(var10[0]) ? var10 : null;
   }

   private static int micibNbPTx(CbYYtQCeyd.NHoXMwxlTG var0, int var1) {
      if (var0.ftAQaGuRpZ == null) {
         return var0.fbmybxPdzU != CtEjngfolQ.BAMBOO && !var0.trunk ? Math.max(var1, Math.min(var0.fAALvRgPzi, var0.fmziQFovDW - 1)) : var1;
      }

      int var2 = var0.fjcOYtwTFP + var0.ftAQaGuRpZ.spans()[0].bottom();
      return var0.ftAQaGuRpZ.rooted() && var2 > var1 && var2 - var1 <= 8 ? var1 : var2;
   }

   private BlockState[] mtBnhJRBKh(int var1, int var2, int var3, Holder<Biome> var4, Block var5, BlockState var6) {
      Long2ObjectOpenHashMap var7 = CygqBurAyQ.EXACT_SEA_PLANTS && !CygqBurAyQ.hasLearnedPlants(var4) ? ClGzyzFDqt.EXACT.get() : null;
      BlockState[] var8;
      if (var7 != null) {
         var8 = (BlockState[])var7.get(BlockPos.asLong(var1, 0, var2));
      } else {
         ClGzyzFDqt.UNDER_WATER.set(true);

         try {
            var8 = ClGzyzFDqt.masZbgTIqB(this.seed, var1, var3 + 1, var2, var6, var5 == null ? CygqBurAyQ.foliageFor(var4) : CygqBurAyQ.foliageFor(var4, var5));
         } finally {
            ClGzyzFDqt.UNDER_WATER.set(false);
         }
      }

      return var8 != null && ClGzyzFDqt.mwtPKaJyIn(var8[0]) && ClGzyzFDqt.msycVCKrCQ(var8[0], var6) ? var8 : null;
   }

   private int mIPEFUYiPU(CuqBXpKLyW var1, BlockState[] var2, int var3, int var4, Holder<Biome> var5) {
      int var6 = var3;

      for (BlockState var10 : var2) {
         if (var6 + 1 > var4) {
            return var6;
         }

         var1.mBzFguPWIq(var6, var6 + 1, var10, var5);
         var6++;
      }

      return var6;
   }

   private static boolean mhGvZaqDQN(CbYYtQCeyd.NHoXMwxlTG var0, BlockState var1, Holder<Biome> var2) {
      return var1 != null
            && var0.fbmybxPdzU != null
            && var0.fbmybxPdzU.log().is(BlockTags.LOGS)
            && var2.unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false)
         ? var1.is(BlockTags.SUPPORTS_VEGETATION)
            || var1.is(BlockTags.DIRT)
            || var1.is(Blocks.FARMLAND)
            || var1.is(Blocks.CLAY)
            || var1.is(Blocks.SNOW_BLOCK)
            || var1.is(Blocks.POWDER_SNOW)
         : true;
   }

   private static boolean mkEtPayVFh(BlockState var0) {
      return var0 != null
         && (var0.is(BlockTags.DIRT) || var0.is(Blocks.GRASS_BLOCK) || var0.is(Blocks.PODZOL) || var0.is(Blocks.COARSE_DIRT) || var0.is(Blocks.MYCELIUM));
   }

   private static boolean mnKhGJtAUB(CbYYtQCeyd.NHoXMwxlTG var0, BlockState var1) {
      return var0.fbmybxPdzU != null && var0.fbmybxPdzU.log().getBlock() instanceof CactusBlock ? var1 != null && var1.is(BlockTags.SAND) : true;
   }

   private void mJrEMwlkJO(CuqBXpKLyW var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var3 > var2) {
         int var6 = Mth.clamp(var5 - 15, var2, var3);
         if (var6 > var2) {
            var1.miGelfblBT(var2, var6, this.water, var4, 0);
         }

         for (int var7 = var6; var7 < var3; var7++) {
            var1.miGelfblBT(var7, var7 + 1, this.water, var4, Mth.clamp(15 - (var5 - var7), 0, 15));
         }
      }
   }

   private static int mtupLVYfGw(int var0) {
      return Mth.clamp(15 - var0, 0, 15);
   }

   private Holder<Biome> mrDOvzwgaa(CsHtdNXnNq var1, int var2, int var3, int var4) {
      Object[] var5 = this.fISabDxulR.get();
      if (var5 == null || var5[0] != var1) {
         var5 = new Object[]{
            var1, new CVrFKJqXKS((var1x, var2x, var3x) -> var1.mcTLXXrWRF(var1x << 2, var2x << 2, var3x << 2), BiomeManager.obfuscateSeed(this.seed))
         };
         this.fISabDxulR.set(var5);
      }

      return ((CVrFKJqXKS)var5[1]).mxJBRKqSCI(var2, var3, var4);
   }

   private void mppfLDGQvh(
      CvbgvSSBvy.NBVjbeLJVa var1, CsHtdNXnNq var2, CZlnhblvMF.NySjhpWGLA var3, Holder<Biome> var4, int var5, int var6, int var7, int var8, int var9
   ) {
      CvbgvSSBvy.NFpQJhoEqz var10 = CvbgvSSBvy.forStride(var3.rule(), var4, var9);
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
         Holder var13 = foveeUUmKJ && flYPgrErRg && var9 == 1 ? this.mrDOvzwgaa(var2, var5, var6, var7) : var4;
         CvbgvSSBvy.NFpQJhoEqz var12 = !foveeUUmKJ && var6 + 1 >= var8 ? null : CvbgvSSBvy.compiledRuleFor(var13);
         if (var12 != null
            && var12.cover(var13, var5, var6, var7, var6 + 1 < var8 ? var8 : Integer.MIN_VALUE, var1)
            && var1.top != null
            && var1.top.is(BlockTags.BLOCKS_MOTION)
            && !var1.fMAjZqqVmH) {
            if (var1.filler == null || !var1.filler.is(BlockTags.BLOCKS_MOTION)) {
               var1.filler = var3.fillerAt(var6);
            }

            return;
         }

         var1.top = var3.surfaceAt(var6);
         var1.filler = var3.fillerAt(var6);
         var1.fMAjZqqVmH = var3.bandedAt(var6);
         var1.felqOWNful = var3.banded();
      }
   }

   private int mgrnYMBuVt(
      CuqBXpKLyW var1,
      CsHtdNXnNq var2,
      CZlnhblvMF var3,
      CvbgvSSBvy.NBVjbeLJVa var4,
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
         Holder var18 = var2.mcTLXXrWRF(var7, Math.max(var17, var9), var8);
         this.mmvzmsroWl(var1, var13, var16, var14 != null ? var14 : var18, var12);
         this.mppfLDGQvh(var4, var2, var3.mHSOMuajrP(var18), var18, var7, var17, var8, var9, var11);
         this.mWGxCSdspA(var1, var2, var4, var7, var8, var16, var17 - this.minY, null, var18, var12, var11);
         var13 = var17 - this.minY + 1;
         var14 = var18;
      }

      int var19 = Math.max(var13, var5[0] - this.minY);
      this.mmvzmsroWl(var1, var13, var19, var14 != null ? var14 : var10, var12);
      return var19;
   }

   void mIBfpqGgbA(CuqBXpKLyW var1, CsHtdNXnNq var2, CZlnhblvMF var3, CPRaRMGbri var4, int[] var5, int var6, int var7) {
      int var8 = var4.mrrhBxgHKz(var6, var7, var5);
      int var9 = var2.mlJklhhruG();
      int var10 = var9 - this.minY;
      int var11 = this.maxY - this.minY;
      int var12 = var8 > 0 ? var5[2 * var8 - 1] : var9;
      Holder var13 = var2.mcTLXXrWRF(var6, Math.max(var12, var9), var7);
      CZlnhblvMF.NySjhpWGLA var14 = var3.mHSOMuajrP(var13);
      boolean var15 = var13.is(BiomeTags.IS_OCEAN) || var13.is(BiomeTags.IS_RIVER);
      int var16 = 0;

      for (int var17 = 0; var17 < var8; var17++) {
         int var18 = Math.max(var16, var5[2 * var17] - this.minY);
         int var19 = Math.min(var5[2 * var17 + 1], this.maxY - 2) - this.minY;
         if (var19 >= var18) {
            this.mmvzmsroWl(var1, var16, var18, var13, var10);
            int var20 = Math.max(var18, var19 - 3);
            int var21 = var19 + this.minY;
            if (var20 > var18) {
               var1.mBzFguPWIq(var18, var20, this.stone, var13);
            }

            boolean var22 = var21 >= var9 && var15;
            if (var19 > var20) {
               var1.mBzFguPWIq(var20, var19, var22 ? Blocks.DIRT.defaultBlockState() : var14.fillerAt(var21), var13);
            }

            var1.mBzFguPWIq(
               var19, var19 + 1, var22 ? Blocks.GRASS_BLOCK.defaultBlockState() : (var21 >= var9 ? var14.surfaceAt(var21) : var14.fillerAt(var21)), var13
            );
            var16 = var19 + 1;
         }
      }

      this.mmvzmsroWl(var1, var16, var11, var13, var10);
   }

   private void mmvzmsroWl(CuqBXpKLyW var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var3 > var2) {
         int var6 = Math.min(var3, var5);
         if (var6 > var2) {
            this.mJrEMwlkJO(var1, var2, var6, var4, var5);
         }

         int var7 = Math.max(var2, var6);
         if (var3 > var7) {
            var1.mBzFguPWIq(var7, var3, this.air, var4);
         }
      }
   }

   private void mWGxCSdspA(
      CuqBXpKLyW var1,
      CsHtdNXnNq var2,
      CvbgvSSBvy.NBVjbeLJVa var3,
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
         this.mXBgpXOIPu(var1, var3, var6, var7, var8, var9, var10, var11);
      } else if (var3.fMAjZqqVmH) {
         this.mjMBSaAThy(var1, var2, var4, var5, var6, var7, var8, var9);
      } else if (var3.felqOWNful && var7 > 63 - this.minY) {
         this.mjMBSaAThy(var1, var2, var4, var5, var6, var7, var8 != null ? var8 : var3.top, var9);
      } else {
         int var12 = Math.max(1, var11);
         int var13 = Math.max(var6, var7 + 1 - var12);
         int var14 = Math.max(var6, var13 - 4);
         if (var14 > var6) {
            var1.miGelfblBT(var6, var14, this.stone, var9, 0);
         }

         if (var13 > var14) {
            var1.miGelfblBT(var14, var13, var3.filler, var9, 0);
         }

         BlockState var15 = var8 != null ? var8 : var3.top;
         var1.miGelfblBT(var13, var7 + 1, var15, var9, var7 + 1 < var10 ? mtupLVYfGw(var10 - var7 - 1) : 15);
      }
   }

   private void mXBgpXOIPu(CuqBXpKLyW var1, CvbgvSSBvy.NBVjbeLJVa var2, int var3, int var4, BlockState var5, Holder<Biome> var6, int var7, int var8) {
      int var9 = Math.max(var3, var4 + 1 - Math.max(1, var8));
      int var10 = Math.max(var3, Math.min(var9, var4 + 1 - var2.depth));
      if (var10 > var3) {
         var1.miGelfblBT(var3, var10, this.stone, var6, 0);
      }

      int var11 = var10;

      while (var11 < var9) {
         BlockState var12 = var2.flhzsaoUIZ[var4 - var11];
         int var13 = var11 + 1;

         while (var13 < var9 && var2.flhzsaoUIZ[var4 - var13] == var12) {
            var13++;
         }

         var1.miGelfblBT(var11, var13, var12, var6, 0);
         var11 = var13;
      }

      BlockState var14 = var5 != null ? var5 : var2.top;
      var1.miGelfblBT(var9, var4 + 1, var14, var6, var4 + 1 < var7 ? mtupLVYfGw(var7 - var4 - 1) : 15);
   }

   private static boolean moJLDZBCVT(
      CNhGsBuggU.NRYfardeGt var0, int var1, int var2, CbYYtQCeyd.NusUxPTGBL var3, int var4, CbYYtQCeyd.NHoXMwxlTG var5, long var6
   ) {
      var5.clear();
      CbYYtQCeyd.mKRcpfWAuI(var6, var1, var2, var0, var3, var4, var5);
      return var5.ffLOssmKGH;
   }

   private static boolean mlgAWJyQUW(BlockState var0) {
      return !var0.isAir() && !var0.is(BlockTags.CANNOT_SUPPORT_SNOW_LAYER) && var0.getFluidState().isEmpty()
         ? var0.is(BlockTags.SUPPORT_OVERRIDE_SNOW_LAYER) || Block.isFaceFull(var0.getCollisionShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO), Direction.UP)
         : false;
   }

   private static boolean mjuEBPFCTD(CuqBXpKLyW var0) {
      return var0.count() > 0 && mlgAWJyQUW(var0.state(var0.count() - 1));
   }

   private static boolean mIFaBiJsiw(BlockState var0) {
      return !var0.is(BlockTags.CANNOT_SUPPORT_SNOW_LAYER);
   }

   private static boolean mFRbFWmOjo(Holder<Biome> var0, MutableBlockPos var1, int var2, int var3, int var4, int var5) {
      return ((Biome)var0.value()).coldEnoughToSnow(var1.set(var2, var3, var4), var5);
   }

   private static BlockState maKyyMJHtU(CmcpKDhWuF.NoMJdZqMJx var0, int var1) {
      for (CmcpKDhWuF.NKsQsAJLgZ var5 : var0.spans()) {
         if (var1 >= var5.bottom() && var1 < var5.top()) {
            return var5.state().is(BlockTags.BLOCKS_MOTION) ? var5.state() : null;
         }
      }

      return null;
   }

   private int mmmxhwHRnt(CuqBXpKLyW var1, CmcpKDhWuF.NoMJdZqMJx var2, int var3, int var4, Holder<Biome> var5, BlockState var6, int var7) {
      int var8 = var3;

      for (CmcpKDhWuF.NKsQsAJLgZ var12 : var2.spans()) {
         int var13 = var12.bottom();
         int var14 = Math.min(var4 - 1, var12.top());
         if (var14 > var8) {
            if (var13 > var8) {
               int var15 = Math.min(var13, var7);
               if (var6 != null && var15 > var8) {
                  this.mJrEMwlkJO(var1, var8, var15, var5, var7);
                  var8 = var15;
               }

               if (var13 > var8) {
                  var1.mBzFguPWIq(var8, var13, this.air, var5);
                  var8 = var13;
               }
            }

            if (var6 != null && var14 <= var7) {
               var1.miGelfblBT(var8, var14, var12.state(), var5, mtupLVYfGw(var7 - var14));
            } else {
               var1.mBzFguPWIq(var8, var14, var12.state(), var5);
            }

            var8 = var14;
         }
      }

      return var8;
   }

   private void mjMBSaAThy(CuqBXpKLyW var1, CsHtdNXnNq var2, int var3, int var4, int var5, int var6, BlockState var7, Holder<Biome> var8) {
      int var9 = Math.max(var5, Math.min(var6 - 24, 63 - this.minY));
      if (var9 > var5) {
         var1.miGelfblBT(var5, var9, this.stone, var8, 0);
      }

      int var10 = var9;
      int var11 = var2.mFBIwDdvjo(var3, var4);
      BlockState var12 = var2.mXxkMpUfAm(var11, this.minY + var9);

      for (int var13 = var9 + 1; var13 <= var6; var13++) {
         BlockState var14 = var2.mXxkMpUfAm(var11, this.minY + var13);
         if (var14 != var12) {
            var1.miGelfblBT(var10, var13, var12, var8, 0);
            var10 = var13;
            var12 = var14;
         }
      }

      if (var7 != null) {
         if (var6 > var10) {
            var1.miGelfblBT(var10, var6, var12, var8, 0);
         }

         var1.mBzFguPWIq(var6, var6 + 1, var7, var8);
      } else {
         var1.mBzFguPWIq(var10, var6 + 1, var12, var8);
      }
   }

   private int mYhwRtfkVx(CuqBXpKLyW var1, CmcpKDhWuF.NoMJdZqMJx var2, int var3, int var4, int var5, Holder<Biome> var6, int var7, int var8) {
      int var9 = var3 + var2.spans()[0].bottom();
      int var10 = var4;
      CuqBXpKLyW var11 = this.fqQIiwicFH.get();
      var11.clear();
      int var12 = var4;
      if (var9 < var4) {
         var10 = Math.min(var4, Math.max(var9, var7 - 24));

         for (int var13 = 0; var13 < var1.count(); var13++) {
            if (var1.top(var13) > var10) {
               var11.mbpLCfUVPZ(
                  Math.max(var10, var1.mUNhvbOtii(var13)),
                  var1.top(var13),
                  var1.state(var13),
                  var1.mdFvDEYVkA(var13),
                  var1.mQGtGiwAim(var13) >> 4,
                  var1.mQGtGiwAim(var13) & 15
               );
            }
         }

         var1.mequLVdSuX(var10);
      }

      CmcpKDhWuF.NKsQsAJLgZ[] var26 = var2.spans();
      boolean var14 = !fYQCzeiQsx && var3 + var26[var26.length - 1].top() >= var7;
      boolean var15 = false;
      if (var14) {
         for (int var16 = 0; var16 < var11.count(); var16++) {
            if (var11.top(var16) > var7 && !var11.state(var16).isAir() && var11.state(var16).getFluidState().isEmpty()) {
               var15 = var11.mUNhvbOtii(var16) <= var7;
               break;
            }
         }
      }

      for (CmcpKDhWuF.NKsQsAJLgZ var19 : var26) {
         int var20 = var3 + var19.bottom();
         int var21 = Math.min(var5 - 1, var3 + var19.top());
         if (var21 > var10) {
            if (var20 > var10) {
               int var22 = Math.min(var20, var14 ? Math.min(var12, var7) : var12);

               for (int var23 = 0; var23 < var11.count() && var10 < var22; var23++) {
                  int var24 = Math.max(var10, var11.mUNhvbOtii(var23));
                  int var25 = Math.min(var22, var11.top(var23));
                  if (var25 > var24) {
                     if (var24 > var10) {
                        this.mhZiWxFZNw(var1, var10, var24, var6, var8);
                     }

                     var1.mbpLCfUVPZ(var24, var25, var11.state(var23), var11.mdFvDEYVkA(var23), var11.mQGtGiwAim(var23) >> 4, var11.mQGtGiwAim(var23) & 15);
                     var10 = var25;
                  }
               }

               if (var20 > var10) {
                  this.mhZiWxFZNw(var1, var10, var20, var6, var8);
               }

               var10 = var20;
            }

            var1.miGelfblBT(var10, var21, var19.state(), var6, var21 <= var8 ? mtupLVYfGw(var8 - var21) : 15);
            var10 = var21;
         }
      }

      if (var15 && var10 < var4) {
         int var29 = Math.min(var4, Math.max(var10, var8));
         if (var29 > var10) {
            this.mhZiWxFZNw(var1, var10, var29, var6, var8);
            var10 = var29;
         }

         return var10;
      } else {
         if (var10 < var4) {
            for (int var28 = 0; var28 < var11.count() && var10 < var4; var28++) {
               int var30 = Math.max(var10, var11.mUNhvbOtii(var28));
               int var31 = Math.min(var4, var11.top(var28));
               if (var31 > var30) {
                  if (var30 > var10) {
                     this.mhZiWxFZNw(var1, var10, var30, var6, var8);
                  }

                  var1.mbpLCfUVPZ(var30, var31, var11.state(var28), var11.mdFvDEYVkA(var28), var11.mQGtGiwAim(var28) >> 4, var11.mQGtGiwAim(var28) & 15);
                  var10 = var31;
               }
            }

            if (var10 < var4) {
               this.mhZiWxFZNw(var1, var10, var4, var6, var8);
               var10 = var4;
            }
         }

         return var10;
      }
   }

   private void mhZiWxFZNw(CuqBXpKLyW var1, int var2, int var3, Holder<Biome> var4, int var5) {
      int var6 = Math.min(var3, var5);
      if (var6 > var2) {
         this.mJrEMwlkJO(var1, var2, var6, var4, var5);
         var2 = var6;
      }

      if (var3 > var2) {
         var1.mBzFguPWIq(var2, var3, this.air, var4);
      }
   }

   private int mGRebxksfd(CuqBXpKLyW var1, CbYYtQCeyd.NHoXMwxlTG var2, int var3, int var4, Holder<Biome> var5, IntPredicate var6, BlockState var7, int var8) {
      if (var2.ftAQaGuRpZ != null) {
         return this.msSxTTpdVY(var1, var2, var3, var4, var5, var6, var7, var8);
      }

      int var9 = Math.min(var2.fmziQFovDW, var4 - 2);
      if (var9 <= var3) {
         return var3;
      }

      CHzmbJPuby var10 = var2.fbmybxPdzU;
      int var11 = var3;
      if (var10 == CtEjngfolQ.BAMBOO) {
         CsjusCgOAY.mgrhQYUcMD(var1, var3, var9, var5);
         return var9;
      }

      if (var2.trunk) {
         int var12 = Math.min(var2.fhRLAygqDl, var9);
         if (var12 > var3) {
            var1.mBzFguPWIq(var3, var12, var10.log(), var5);
            var11 = var12;
         }
      }

      int var13 = Math.max(var11, Math.min(var2.fAALvRgPzi, var9 - 1));
      if (var13 > var11) {
         var1.mBzFguPWIq(var11, var13, this.air, var5);
         var11 = var13;
      }

      var1.mBzFguPWIq(var11, var9, var10.leaves(), var5);
      if (var9 + 1 < var4 && var6.test(var9) && mjuEBPFCTD(var1)) {
         var1.mBzFguPWIq(var9, var9 + 1, this.fBPvFkOwHL, var5);
         return var9 + 1;
      } else {
         return var9;
      }
   }

   private int msSxTTpdVY(CuqBXpKLyW var1, CbYYtQCeyd.NHoXMwxlTG var2, int var3, int var4, Holder<Biome> var5, IntPredicate var6, BlockState var7, int var8) {
      int var9 = var3;
      boolean var10 = true;

      for (CmcpKDhWuF.NKsQsAJLgZ var14 : var2.ftAQaGuRpZ.spans()) {
         int var15 = var2.fjcOYtwTFP + var14.bottom();
         if (var10 && var2.ftAQaGuRpZ.rooted() && var15 > var9 && var15 - var9 <= 8) {
            var15 = var9;
         }

         var10 = false;
         int var16 = Math.min(var4 - 1, var2.fjcOYtwTFP + var14.top());
         if (var7 != null && var14.state().is(BlockTags.CORAL_BLOCKS)) {
            var16 = Math.min(var16, var8 - 1);
         }

         if (var16 > var9 && var16 > var15) {
            if (var15 > var9) {
               int var17 = Math.min(var15, var8);
               if (var7 != null && var17 > var9) {
                  this.mJrEMwlkJO(var1, var9, var17, var5, var8);
                  var9 = var17;
               }

               if (var15 > var9) {
                  var1.mBzFguPWIq(var9, var15, this.air, var5);
                  var9 = var15;
               }
            }

            if (var7 != null && var16 <= var8) {
               var1.miGelfblBT(var9, var16, var14.state(), var5, mtupLVYfGw(var8 - var16));
            } else {
               var1.mBzFguPWIq(var9, var16, var14.state(), var5);
            }

            var9 = var16;
         }
      }

      if (var9 > var3 && var9 + 1 < var4 && mjuEBPFCTD(var1) && var6.test(var9)) {
         var1.mBzFguPWIq(var9, var9 + 1, this.fBPvFkOwHL, var5);
         var9++;
      }

      return var9;
   }
}
