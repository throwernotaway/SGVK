package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.IntBinaryOperator;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CXzGRVAOwj;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import mobius.seedgen.p53590c83.CtfjBEWdzZ;
import mobius.seedgen.p53590c83.CuotNEaoNO;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.material.EndMaterialRules;
import net.minecraft.data.worldgen.material.NetherMaterialRules;
import net.minecraft.data.worldgen.material.OverworldMaterialRules;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.TheEndBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class CJxzxtYSLq {
   private static final boolean fzeqjRMCzK = !"false".equals(System.getProperty("sgvulkanite.layeredexact"));
   private static final boolean fwwmlXAicR = !"false".equals(System.getProperty("seedgen.seedlivesurface"));
   public static final int flgxELdSHn = 1048576;
   private static final int fEdhPhqGMS = 8;
   private static final int fQwxdabysA = 4;
   private static final AtomicInteger fxHEbQatED = new AtomicInteger();
   private final long seed;
   private final int minY;
   private final int maxY;
   private final boolean fGJQPcxMAb;
   private final ThreadLocal<CPRaRMGbri> fUUAaQmeVh;
   private static final int fyUgZFUbUP = 4;
   private final CNhGsBuggU.NewgfpTsHH fngftbFFUJ;
   private CnCVulQCBb fnucYAcViI;
   private CnCVulQCBb fWeDkFgHiP;
   private static final CnCVulQCBb.NKiNYVwCAe ftCFLWKZGa = (var0, var1, var2, var3) -> {};
   public static final int fcFjOVCxRj = 34;
   public static final int fixCGshaHo = 204;
   private boolean fzIJhfQqAN = true;
   private final ThreadLocal<CnqLTZxwZr.NFeyinMLNS> fPphmbhDvv = ThreadLocal.withInitial(CnqLTZxwZr.NFeyinMLNS::new);
   private final ThreadLocal<CnqLTZxwZr.NbYekpvIMy> fjYrnbhbhk = ThreadLocal.withInitial(CnqLTZxwZr.NbYekpvIMy::new);
   private final ThreadLocal<BlockState[]> fBxwPpohyC = new ThreadLocal<>();
   private final ThreadLocal<CnqLTZxwZr.NfppqsPrdw> fQIkLElHeh = new ThreadLocal<>();
   private static final ThreadLocal<boolean[]> fVkyoSiqkL = ThreadLocal.withInitial(() -> new boolean[]{true, false, false});
   private final CSguGGThgt.NRdwrsPYnI fRxyuidFZJ;
   private final CeVVQHmhCk fCInfjIOIh;
   private final ThreadLocal<CeVVQHmhCk.NVtATuSYep> fhHXPxkPpB = ThreadLocal.withInitial(CeVVQHmhCk.NVtATuSYep::new);
   private final ThreadLocal<MutableBlockPos> fqCwgvIjGz = ThreadLocal.withInitial(MutableBlockPos::new);
   private static final boolean fUPWTaVtrp = !"false".equals(System.getProperty("seedgen.floatingstructures"));
   private final ThreadLocal<CPRaRMGbri> fJnMyalEhR = new ThreadLocal<>();
   private final ThreadLocal<long[]> fjAsTdpHpu = ThreadLocal.withInitial(() -> new long[]{Long.MIN_VALUE});
   private static final boolean fjYLErjnol = !"false".equals(System.getProperty("seedgen.stackedexact"));
   private final boolean fUBGtGjxaR;
   private static final int fajwWoYVSe = 6;
   private final ThreadLocal<int[]> fBnynziZsM = ThreadLocal.withInitial(() -> new int[12]);
   private final boolean fVQniLhXKQ;
   private final int fKedPAWgiq;
   private final COmSoquwlz fTEiyhsCfB;
   private final int fZssTMsudX = WorldgenCompat.farlandsFrom();
   private final ThreadLocal<CPRaRMGbri> feCJmmJtoJ;
   private final boolean fdGgVvNPYk;
   private final Holder<Biome> fhQsjRnFEe;
   private final CtsoBAuAFD fZAZXCPZAv;
   private final CnqLTZxwZr.NfppqsPrdw[] fMwVkmMfqE;
   private final ThreadLocal<CsHtdNXnNq> samplers;
   public static volatile BooleanSupplier fnbXQKpMCe = () -> false;
   public static final List<CJxzxtYSLq.NssXfgBuUD> fXiAPrrmGN = new CopyOnWriteArrayList<>();
   private final ThreadLocal<CuqBXpKLyW> columns;
   private static final int fsgOgBMPrg = CdguIbMwtK.ENABLED ? 16 : 0;
   private final ThreadLocal<CdguIbMwtK> feQFXBRgrX;
   private final ThreadLocal<CZlnhblvMF> palettes = ThreadLocal.withInitial(CZlnhblvMF::new);
   private final ThreadLocal<CbYYtQCeyd.NHoXMwxlTG> fpnwNBsPIQ = ThreadLocal.withInitial(CbYYtQCeyd.NHoXMwxlTG::new);
   private final ThreadLocal<int[]> fxhFpCOeaL = ThreadLocal.withInitial(() -> new int[1]);
   private final ThreadLocal<CnqLTZxwZr.NbYekpvIMy> fxsAQIUhnG = ThreadLocal.withInitial(CnqLTZxwZr.NbYekpvIMy::new);
   private final ThreadLocal<CHyUvPxrMK.NABOwKLmIW> fkPMZqYnSV = ThreadLocal.withInitial(CHyUvPxrMK.NABOwKLmIW::new);
   private final ThreadLocal<CjiHyQVZfn.NVgDaNNtAz> fSfUhgPmvm = ThreadLocal.withInitial(CjiHyQVZfn.NVgDaNNtAz::new);
   private final ThreadLocal<CGzKrxqLyO> fHVABWzqEn;
   private final ThreadLocal<CShmMBuESA> fYkkGCCjQr;
   private final ThreadLocal<CedXnbJdyE> fGQiYijrkE;
   private final ThreadLocal<CEpjSsyrsg> ffHabygrox;
   private final CskULpKKIo.NxYEqxajNf fUcBNiakOO;
   private final ThreadLocal<ClRaqLdZVo> fCpLuZLyRF;
   private final ThreadLocal<CnqLTZxwZr.NFeyinMLNS> flEBEaSNyQ = ThreadLocal.withInitial(CnqLTZxwZr.NFeyinMLNS::new);
   private final ThreadLocal<CHyUvPxrMK.NSWmPXfnMp> fBXtdRenzN;
   private final ThreadLocal<CXjotEDUDh.NRzWjBAieG> fhKoKFSfYK;
   private final Map<Holder<Biome>, CnqLTZxwZr.NfppqsPrdw> fDNOQeCmQM = new ConcurrentHashMap<>();
   private final ThreadLocal<CvbgvSSBvy.NBVjbeLJVa> fiaYmkeQmK = ThreadLocal.withInitial(CvbgvSSBvy.NBVjbeLJVa::new);
   private final ThreadLocal<MutableBlockPos> fwgGXHklNr = ThreadLocal.withInitial(MutableBlockPos::new);
   private final BlockState air = Blocks.AIR.defaultBlockState();
   private final BlockState fhULRgTgdh = Blocks.NETHERRACK.defaultBlockState();
   private final BlockState fDWToVzWBF;
   private final BlockState fZjiHxkTOE = Blocks.OBSIDIAN.defaultBlockState();
   private final BlockState fhakHLStbc = Blocks.LAVA.defaultBlockState();
   private final BlockState fUUEgmAXcQ = Blocks.BEDROCK.defaultBlockState();
   private final BlockState feCqdwSnMu = Blocks.BASALT.defaultBlockState();
   private final BlockState fWUGuLhjZP = Blocks.FIRE.defaultBlockState();
   private final BlockState fDofTvtpcZ = Blocks.NETHER_BRICKS.defaultBlockState();
   private static final boolean fLsTEBuNoY = !"false".equalsIgnoreCase(System.getProperty("seedgen.compileDensity", "true"));
   private static final int fFXNjjHoKk = 32;
   private final CONoFhLJcr live;
   private final CsHtdNXnNq.NOyIaostFi folFGekwdh = new CsHtdNXnNq.NOyIaostFi();
   private final CsHtdNXnNq.NpgyacvMkx fAqhxJbMdD = new CsHtdNXnNq.NpgyacvMkx();
   private final CsHtdNXnNq.NkCfLiPZEC fetFXtHAlU = new CsHtdNXnNq.NkCfLiPZEC();
   private volatile boolean fzgENzeTSE;
   private boolean fguviYGIVA;
   private final AtomicInteger fPbPhSBlFy = new AtomicInteger();
   private volatile boolean fjyRAbCMZM;
   private static final int fHRpuQaMnM = Integer.getInteger("seedgen.paintedstride", 1);
   private static final boolean fwKwaVNxpx = Boolean.getBoolean("seedgen.paintmodsfar");
   private static final boolean fSroHLCOew = !"false".equals(System.getProperty("seedgen.tileground"));

   public boolean mNNgEYoPwG(int var1, int var2, int var3, int[] var4) {
      if (!this.fVQniLhXKQ && !this.fGJQPcxMAb && var4.length >= 204) {
         CsHtdNXnNq var5 = this.samplers.get();
         int var6 = 32 * var3;
         if (!var5.layered()
            && (
               this.fZssTMsudX == Integer.MAX_VALUE
                  || Math.max(Math.max(Math.abs((long)var1), Math.abs((long)var1 + var6)), Math.max(Math.abs((long)var2), Math.abs((long)var2 + var6)))
                     < this.fZssTMsudX - 2L * var6
            )) {
            int var7 = this.maxY - 1;

            for (int var8 = -1; var8 <= 32; var8++) {
               int var9 = var8 * var3;
               var4[var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 + var9, var2 - var3, CClxoHvmmM.STANDARD, var3)) + 1;
               var4[34 + var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 + var9, var2 - 2 * var3, CClxoHvmmM.STANDARD, var3)) + 1;
               var4[68 + var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 - var3, var2 + var9, CClxoHvmmM.STANDARD, var3)) + 1;
               var4[102 + var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 - 2 * var3, var2 + var9, CClxoHvmmM.STANDARD, var3)) + 1;
               var4[136 + var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 + var9, var2 + var6, CClxoHvmmM.STANDARD, var3)) + 1;
               var4[170 + var8 + 1] = Math.min(var7, var5.mYDNvUxeWR(var1 + var6, var2 + var9, CClxoHvmmM.STANDARD, var3)) + 1;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean moSCNZXcoH() {
      return this.fzIJhfQqAN;
   }

   private static boolean muDhsxObir(CeUEiMtqEF var0) {
      return var0.level() != null
         ? var0.level().dimensionType().hasSkyLight()
         : var0.registries()
            .lookup(Registries.LEVEL_STEM)
            .flatMap(var1 -> var1.get(ResourceKey.create(Registries.LEVEL_STEM, var0.dimension().identifier())))
            .map(var0x -> ((DimensionType)((LevelStem)var0x.value()).type().value()).hasSkyLight())
            .orElse(!var0.isNether() && !var0.isEnd());
   }

   private void mMIVUdPvDW(CsHtdNXnNq var1, int var2, int var3, BlockState[] var4) {
      CnqLTZxwZr.NFeyinMLNS var5 = this.fPphmbhDvv.get();
      var5.blocks = var0 -> var0;
      var5.fZKcNrQzMW = this.fDWToVzWBF;
      CnqLTZxwZr.NfppqsPrdw var6 = this.fQIkLElHeh.get();
      if (var6 == null) {
         this.fQIkLElHeh.set(var6 = new CnqLTZxwZr.NfppqsPrdw(this.fDWToVzWBF, this.fDWToVzWBF, this.fDWToVzWBF, this.fhQsjRnFEe));
      }

      ClRaqLdZVo var7 = this.fCpLuZLyRF != null && (this.fguviYGIVA || this.mGayYAoLMR()) ? this.fCpLuZLyRF.get() : null;
      CvbgvSSBvy.NFpQJhoEqz var8 = null;
      if (var7 != null) {
         Holder var9 = var7.mwQBWUqfBi(var2, var3);
         var8 = CvbgvSSBvy.ruleFor(var9);
         var5.fqYZfPtgeH = var9;
      }

      var5.fVwMJcETHP = var8;
      if (this.fUBGtGjxaR) {
         CPRaRMGbri var13 = this.fJnMyalEhR.get();
         if (var13 == null) {
            this.fJnMyalEhR.set(var13 = new CPRaRMGbri(var1));
         }

         long var10 = (long)(var2 >> 4) << 32 | var3 >> 4 & 4294967295L;
         long[] var12 = this.fjAsTdpHpu.get();
         if (var12[0] != var10) {
            var12[0] = var10;
            var13.mKCzHYOPvq(var2 >> 4 << 4, var3 >> 4 << 4, 16, 1);
         }

         CXjotEDUDh.mESJoiXFZg(var1, var13, var2, var3, this.minY, var5.fqYZfPtgeH != null ? var5.fqYZfPtgeH : this.fhQsjRnFEe, var8, this.fDWToVzWBF, var4);
      } else {
         CnqLTZxwZr.mMAHLNSFch(
            var1,
            this.fjYrnbhbhk.get(),
            var2,
            var3,
            this.minY,
            Math.min(this.fKedPAWgiq, this.maxY),
            var6,
            var8 == null ? null : var5,
            null,
            null,
            Integer.MIN_VALUE,
            var4
         );
      }
   }

   private static boolean mtevOBnHXL(int var0, int var1, int var2) {
      return var0 <= 64 && var0 + var2 > -64 && var1 <= 64 && var1 + var2 > -64;
   }

   public static void mbHtlvdASS(boolean var0) {
      boolean[] var1 = fVkyoSiqkL.get();
      var1[0] = var0;
      var1[1] = false;
      var1[2] = false;
   }

   public static boolean mBKwxvpGYV() {
      return fVkyoSiqkL.get()[1];
   }

   public static boolean mhFwdMvSXS() {
      return fVkyoSiqkL.get()[2];
   }

   public boolean miVBbjLYGG(int var1, int var2, int var3, int var4, BlockState[] var5, byte[] var6) {
      CnCVulQCBb var7 = this.fWeDkFgHiP;
      if (var7 != null && var5.length >= var7.height() && var6.length >= var7.height()) {
         var7.edgeColumn(this.samplers.get(), ftCFLWKZGa, var1, var2, var3, var4, var5, var6);
         return true;
      } else {
         return false;
      }
   }

   public void mtQEiyGwEX(int var1, int var2, int var3) {
      if (this.fWeDkFgHiP != null) {
         this.fWeDkFgHiP.prefetchStructures(var1, var2, var3);
      }
   }

   public void mzYybBTLbU(int var1, int var2, int var3) {
      if (this.fnucYAcViI != null && this.fGJQPcxMAb) {
         this.fnucYAcViI.prefetchStructures(var1, var2, var3);
      }
   }

   public int mdpNkBdvhb() {
      return this.fWeDkFgHiP == null ? 0 : this.fWeDkFgHiP.height();
   }

   public boolean mCSGNnIAOU(CGFHpkBWJI var1, int var2) {
      return var1.exactChunks() && var2 == 1 && this.fWeDkFgHiP != null;
   }

   public boolean mmHsrclpqD(CGFHpkBWJI var1, int var2) {
      return this.fGJQPcxMAb && this.fnucYAcViI != null && var1.trees() && var2 <= ClGzyzFDqt.fCJZctzEtD && ClGzyzFDqt.mjjrEJeatd(var2) != 0;
   }

   public CnCVulQCBb mjcOpkmcJq() {
      return this.fnucYAcViI;
   }

   private void mQJzknNVCu(CsHtdNXnNq var1, int var2, int var3, BlockState[] var4) {
      this.mUvNeuTSJk(var1, var2, var3, var4, CnqLTZxwZr.fAomhjMpWK);
   }

   private void mUvNeuTSJk(CsHtdNXnNq var1, int var2, int var3, BlockState[] var4, int var5) {
      CnqLTZxwZr.NFeyinMLNS var6 = this.fPphmbhDvv.get();
      var6.blocks = var0 -> var0;
      var6.fZKcNrQzMW = this.fhULRgTgdh;
      ClRaqLdZVo var7 = this.fCpLuZLyRF != null && (this.fguviYGIVA || this.mGayYAoLMR()) ? this.fCpLuZLyRF.get() : null;
      CnqLTZxwZr.NfppqsPrdw var8;
      CvbgvSSBvy.NFpQJhoEqz var9;
      if (var7 == null) {
         var8 = this.fMwVkmMfqE[CoozFopbDf.at(var1, var2, var3).ordinal()];
         var9 = var8.biome() == null ? null : CvbgvSSBvy.compiledRuleFor(var8.biome());
      } else {
         Holder var10 = var7.mwQBWUqfBi(var2, var3);
         var9 = CvbgvSSBvy.ruleFor(var10);
         CoozFopbDf var11 = var9 == null ? CoozFopbDf.of(var10) : null;
         var8 = var11 != null ? this.fMwVkmMfqE[var11.ordinal()] : this.maCChNsyHZ(var10);
      }

      var6.fVwMJcETHP = var9;
      var6.fqYZfPtgeH = var8.biome();
      CnqLTZxwZr.mNvQFUisie(
         var1,
         this.fjYrnbhbhk.get(),
         var2,
         var3,
         this.minY,
         this.maxY,
         var8,
         var9 == null ? null : var6,
         this.fUUEgmAXcQ,
         this.fhakHLStbc,
         var1.mlJklhhruG(),
         var5,
         var4
      );
   }

   public long seed() {
      return this.seed;
   }

   public CONoFhLJcr live() {
      return this.live;
   }

   public void mOBqpZNHIE(boolean var1) {
      this.fzgENzeTSE = var1 && this.live != null;
   }

   public boolean mGayYAoLMR() {
      if (this.live == null) {
         return false;
      }

      int var1 = CvbgvSSBvy.candidate();
      return var1 == 2 || var1 == 0 && this.fzgENzeTSE;
   }

   private CJxzxtYSLq(
      long var1,
      RandomState var3,
      NoiseGeneratorSettings var4,
      BiomeSource var5,
      int var6,
      int var7,
      boolean var8,
      boolean var9,
      Holder<Biome> var10,
      CtsoBAuAFD var11,
      Map<CoozFopbDf, Holder<Biome>> var12,
      Sampler var13,
      CSguGGThgt.NRdwrsPYnI var14,
      CskULpKKIo.NxYEqxajNf var15,
      CuotNEaoNO var16,
      boolean var17,
      boolean var18,
      CNhGsBuggU.NewgfpTsHH var19,
      CeVVQHmhCk var20,
      CdPZupdoPs var21,
      CONoFhLJcr var22
   ) {
      this.live = var22;
      this.fzgENzeTSE = var22 != null && var8;
      this.fguviYGIVA = var13 != null;
      this.fUcBNiakOO = var15;
      this.fngftbFFUJ = var19;
      if (var15 != null && var19 != null) {
         var15.mpkoTrPWua(var19.maYDIJfpgl());
      }

      this.fRxyuidFZJ = var14;
      if (var19 != null) {
         var19.structures(var14);
      }

      this.fCInfjIOIh = var20;
      this.fUBGtGjxaR = var17;
      this.seed = var1;
      this.minY = var6;
      this.maxY = var7;
      int var23 = var7 - var6;
      this.columns = ThreadLocal.withInitial(() -> new CuqBXpKLyW(0, 15, var23));
      this.feQFXBRgrX = ThreadLocal.withInitial(() -> new CdguIbMwtK(var23));
      this.fGJQPcxMAb = var8;
      this.fDWToVzWBF = var10.is(Biomes.THE_END) ? Blocks.END_STONE.defaultBlockState() : var4.defaultBlock();
      this.fVQniLhXKQ = var9;
      this.fKedPAWgiq = var6 + var4.noiseSettings().height();
      this.fhQsjRnFEe = var10;
      this.fZAZXCPZAv = var11;
      this.fTEiyhsCfB = new COmSoquwlz(var1, var6, var7, var21);
      this.fdGgVvNPYk = !var8 && !var9;
      this.fMwVkmMfqE = var9 ? mBWxhesRRw(var12) : null;
      this.samplers = ThreadLocal.withInitial(
         () -> {
            long var7x = System.nanoTime();
            CsHtdNXnNq var9x = CsHtdNXnNq.create(var3, var4, var5, var16, var18);
            if (var22 != null) {
               var9x.mUAYYUDikr(var22.mQoHWakiQa(var9x.mNJseQyqtD()), var22.mwWjIyWaOv(), var22.climate(), this::mGayYAoLMR);
            }

            if (!fnbXQKpMCe.getAsBoolean()) {
               var9x.mhDVsnTPVT(this.folFGekwdh);
               var9x.mMexPSzTec(this.fAqhxJbMdD);
               var9x.mWzgYvBYzI(this.fetFXtHAlU);
            }

            long var10x = (System.nanoTime() - var7x) / 1000000L;
            int var12x = fxHEbQatED.incrementAndGet();
            if (var12x == 1 || var10x > 200L) {
               SeedGenCore.LOGGER
                  .debug(
                     "SGVK D0070 {} {} {} {} {}",
                     new Object[]{var12x, var10x, var9x.mTharzakHx() ? "found" : "ABSENT", var9x.mwcbnmXNLW() ? "yes" : "no", var9x.mXOekWCXpQ()}
                  );
            }

            if (var12x == 1 && !var9x.mTharzakHx()) {
               SeedGenCore.LOGGER
                  .warn(
                     "SGVulkanite: This world's noise router has no cave-free terrain field. Terrain is scanned from the world ceiling instead, which is slower and shows cave mouths as pits."
                  );
            }

            return var9x;
         }
      );
      this.fHVABWzqEn = ThreadLocal.withInitial(
         () -> new CGzKrxqLyO(
            this.samplers.get(), this.palettes.get(), var6, this.samplers.get().mlJklhhruG(), this.fngftbFFUJ == null ? null : this.fngftbFFUJ.maYDIJfpgl()
         )
      );
      this.fYkkGCCjQr = ThreadLocal.withInitial(() -> new CShmMBuESA(this.samplers.get(), var6, var14));
      this.fGQiYijrkE = ThreadLocal.withInitial(() -> new CedXnbJdyE(this.samplers.get(), var6, var7));
      CsFjBlYQJR var24 = this.fZssTMsudX == Integer.MAX_VALUE ? null : CazcIHquIQ.mGDlPidhhc(var3, var4);
      this.feCJmmJtoJ = var24 == null
         ? null
         : ThreadLocal.withInitial(
            () -> new CPRaRMGbri(this.samplers.get(), (var1xx, var2, var3x) -> var24.compute(new CsFjBlYQJR.NPPPOhyLJH(var1xx, var2, var3x)))
         );
      this.fUUAaQmeVh = !var8 || var10.is(Biomes.THE_END) && !var17 ? null : ThreadLocal.withInitial(() -> new CPRaRMGbri(this.samplers.get()));
      this.ffHabygrox = ThreadLocal.withInitial(
         () -> new CEpjSsyrsg(this.samplers.get(), var6, var17, var10.is(Biomes.THE_END), this.fUUAaQmeVh == null ? null : this.fUUAaQmeVh.get())
      );
      boolean var25 = var22 != null && CtfjBEWdzZ.mxAnRAjEGV(var5, var22.climate());
      boolean var26 = var13 != null && CtfjBEWdzZ.mxAnRAjEGV(var5, var13);
      if (var5 instanceof TheEndBiomeSource) {
         SeedGenCore.LOGGER.info("SGVK D0060 {}", !var25 && !var26 ? "at every quart" : "once a chunk");
      }

      this.fCpLuZLyRF = var22 == null || !var8 && var13 == null
         ? (var13 == null ? null : ThreadLocal.withInitial(() -> new ClRaqLdZVo(var5.createResolver(var13), var13, var26)))
         : ThreadLocal.withInitial(() -> new ClRaqLdZVo(var22.mwWjIyWaOv(), var22.climate(), var25));
      this.fBXtdRenzN = ThreadLocal.withInitial(() -> this.fCpLuZLyRF == null ? null : new CHyUvPxrMK.NSWmPXfnMp(this.fGQiYijrkE.get(), this.fCpLuZLyRF.get()));
      this.fhKoKFSfYK = ThreadLocal.withInitial(() -> this.fCpLuZLyRF == null ? null : new CXjotEDUDh.NRzWjBAieG(this.ffHabygrox.get(), this.fCpLuZLyRF.get()));
   }

   private CnqLTZxwZr.NfppqsPrdw maCChNsyHZ(Holder<Biome> var1) {
      return this.fDNOQeCmQM.computeIfAbsent(var1, var1x -> new CnqLTZxwZr.NfppqsPrdw(this.fhULRgTgdh, this.fhULRgTgdh, this.fhULRgTgdh, (Holder<Biome>)var1x));
   }

   public static CJxzxtYSLq mArWeNFKEu(ServerLevel var0) {
      CeUEiMtqEF var1 = CeUEiMtqEF.of(var0);
      if (var1 == null) {
         WorldgenCompat.standDown(var0.dimension(), var0.getChunkSource().getGenerator().getClass().getSimpleName() + ": not noise-based");
         return null;
      } else {
         return myTXbeMRTf(var1);
      }
   }

   public static CJxzxtYSLq myTXbeMRTf(CeUEiMtqEF var0) {
      NoiseBasedChunkGenerator var1 = var0.generator();
      LevelHeightAccessor var2 = LevelHeightAccessor.create(var0.settings().noiseSettings().minY(), var0.settings().noiseSettings().height());
      String var3 = WorldgenCompat.foreignTerrain(var1);
      if (var3 != null && mVgAkeKktT(var0.dimension(), var3 + ": own terrain, not from the noise router")) {
         return null;
      }

      String var4 = WorldgenCompat.notDrawn(var0.registries(), var0.dimension());
      if (var4 != null && mVgAkeKktT(var0.dimension(), var4 + ": rewritten Overworld, trees not reproducible")) {
         return null;
      }

      String var5 = WorldgenCompat.spaceFolder();
      if (var5 != null && mVgAkeKktT(var0.dimension(), var5 + ": folded space, own distant terrain")) {
         return null;
      }

      NoiseGeneratorSettings var6 = var0.settings();
      int var7 = var6.noiseSettings().minY();
      RandomState var8 = var0.randomState();
      String var9 = WorldgenCompat.overriddenTerrain(var1, var2, var8);
      if (var9 != null && mVgAkeKktT(var0.dimension(), var9)) {
         return null;
      }

      boolean var10 = mgVhEFlcxr(var0, var8, var6);
      CsHtdNXnNq var11 = CsHtdNXnNq.create(var8, var6, var1.getBiomeSource(), null, var10);
      boolean var12 = var0.isEnd();
      boolean var13 = var0.isNether();
      StringBuilder var14 = new StringBuilder();
      boolean var15 = !var12 && !var13 && var6.seaLevel() <= var7 && var11.mOVNTyVTmA(var14::append);
      SeedGenCore.LOGGER
         .info("SGVK D0061 {} {} {} {}", new Object[]{var15 ? "draws as islands" : "draws as ground", var0.dimension().identifier(), var6.seaLevel(), var14});
      ResourceKey var16 = var0.isOverworld() ? OverworldMaterialRules.OVERWORLD : (var13 ? NetherMaterialRules.NETHER : (var12 ? EndMaterialRules.END : null));
      CvbgvSSBvy.read(var0.registries(), var6, var8, var1.getBiomeSource().possibleBiomes(), var7, var6.noiseSettings().height(), var16);
      CONoFhLJcr var17 = var0.level() != null ? CONoFhLJcr.myCEOzNUtv(var0.level(), var1) : (fwwmlXAicR ? CONoFhLJcr.mRvHuFsoCF(var0, var1) : null);
      CvbgvSSBvy.useLive(var17, var1.getBiomeSource().possibleBiomes());
      CygqBurAyQ.read(
         var0.registries(),
         var1.getBiomeSource().possibleBiomes(),
         var7,
         var7 + var6.noiseSettings().height(),
         var12 ? 64 : var6.seaLevel() + 8,
         var1,
         var0.level()
      );
      CskULpKKIo.NxYEqxajNf var18 = CskULpKKIo.read(
         var0, var1, var1.getBiomeSource().possibleBiomes(), var7, var6.noiseSettings().height(), var6.seaLevel(), var12
      );
      Sampler var19 = !var12 && !var13 && !var15 || !var15 && !ClRaqLdZVo.mOQTVoDvrz(var1.getBiomeSource()) ? null : CwNwAzyQpf.mrkrzahnkA(var8);
      if (var19 != null) {
         SeedGenCore.LOGGER.info("SGVK D0062 {}", var0.dimensionName());
      }

      CSguGGThgt.NRdwrsPYnI var20 = CSguGGThgt.read(var0, var1);
      CsxmmRYPJh.active = null;
      CNhGsBuggU.NewgfpTsHH var21 = CNhGsBuggU.read(
         var1,
         var1.getBiomeSource().possibleBiomes(),
         var0.seed(),
         var7,
         var6.seaLevel(),
         CnYqTtyctg.NIENYyMsQF.of(var1, var7, var6.noiseSettings().height(), var0),
         var0.dimensionName()
      );
      CeVVQHmhCk var22 = CeVVQHmhCk.read(var8, var6, var0.seed());
      CdPZupdoPs var23 = CdPZupdoPs.fkNIYujyUI ? CdPZupdoPs.read(var8) : null;
      long var24 = System.nanoTime();
      StringBuilder var26 = new StringBuilder();
      boolean var27 = var15 || var12 && var11.mIbIRWBpoH(var26::append);
      if (var12) {
         SeedGenCore.LOGGER
            .info(
               "SGVK D0063 {} {} {}",
               new Object[]{
                  var27 ? "are not vanilla, every column is searched for them" : "are vanilla, drawn from its island field",
                  var26,
                  (System.nanoTime() - var24) / 1000000L
               }
            );
      }

      CuotNEaoNO var28 = null;
      if (var0.isOverworld() && !var15) {
         boolean var29 = var1.generatorSettings().is(NoiseGeneratorSettings.AMPLIFIED);
         long var30 = System.nanoTime();
         var28 = var29 ? var11.mLRxgZcpzP() : null;
         SeedGenCore.LOGGER
            .debug(
               "SGVK D0064 {} {} {}",
               new Object[]{
                  var29 ? "Amplified" : "not an Amplified",
                  CuotNEaoNO.describe(var28),
                  var29 ? " (probed in " + (System.nanoTime() - var30) / 1000000L + " ms)" : ""
               }
            );
      }

      int var32 = var7 + var6.noiseSettings().height();
      if (var12 && var0.level() != null) {
         var32 = Math.max(var32, var0.level().getMinY() + var0.level().getHeight());
      }

      CJxzxtYSLq var33 = new CJxzxtYSLq(
         var0.seed(),
         var8,
         var6,
         var1.getBiomeSource(),
         var7,
         var32,
         var12 || var15,
         var13,
         (Holder<Biome>)(var15
            ? (Holder)var1.getBiomeSource().possibleBiomes().iterator().next()
            : var0.registries().lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.THE_END)),
         var15 ? CtsoBAuAFD.none() : CtsoBAuAFD.fromSeed(var0.seed()),
         mQgdLSOJIJ(var0.registries()),
         var19,
         var20,
         var18,
         var28,
         var27,
         var10,
         var21,
         var22,
         var23,
         var17
      );
      var33.fzIJhfQqAN = muDhsxObir(var0);
      if (!var13 && !var12 && !var15 && !var27) {
         var33.fWeDkFgHiP = CBWzZmDJWu.of(CnYqTtyctg.NIENYyMsQF.of(var1, var7, var32 - var7, var0), () -> var33.samplers.get().mNJseQyqtD());
         if (var33.fWeDkFgHiP != null) {
            var33.fWeDkFgHiP.undergroundFrom(var20);
         }
      }

      if (var13 || var12 || var15) {
         var33.fnucYAcViI = CnCVulQCBb.of(CnYqTtyctg.NIENYyMsQF.of(var1, var7, var32 - var7, var0));
         if (var33.fnucYAcViI != null) {
            var33.fnucYAcViI.placesPodium(var12);
            if (!var13 && fUPWTaVtrp) {
               var33.fnucYAcViI.structuresFrom(var20);
            }
         }
      }

      return var33;
   }

   private static boolean mgVhEFlcxr(CeUEiMtqEF var0, RandomState var1, NoiseGeneratorSettings var2) {
      if (!fLsTEBuNoY) {
         SeedGenCore.LOGGER.info("SGVK D0065 {}", var0.dimensionName());
         return false;
      }

      long var3 = System.nanoTime();

      String var5;
      try {
         var5 = CXzGRVAOwj.mJWcsViAbj(var1, var2);
      } catch (StackOverflowError | RuntimeException var8) {
         var5 = "the compiler failed: " + var8;
      }

      long var6 = (System.nanoTime() - var3) / 1000000L;
      if (var5 != null) {
         SeedGenCore.LOGGER.warn("SGVK D0066 {} {} {}", new Object[]{var0.dimensionName(), var5, var6});
         return false;
      } else {
         SeedGenCore.LOGGER.debug("SGVK D0067 {} {}", var0.dimensionName(), var6);
         return true;
      }
   }

   private boolean mNOOGvWWWN(CsHtdNXnNq var1, CNhGsBuggU.NewgfpTsHH var2, int var3, int var4, int var5) {
      int var6 = CNhGsBuggU.reach();
      int var7 = var1.mlJklhhruG();

      for (int var8 = var3 - var6; var8 <= var3 + var5 + var6; var8 += 32) {
         for (int var9 = var4 - var6; var9 <= var4 + var5 + var6; var9 += 32) {
            if (var2.mtlQaKFBZh(var1.mcTLXXrWRF(var8, var7, var9))) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean mVgAkeKktT(ResourceKey<Level> var0, String var1) {
      if (WorldgenCompat.drawnAnyway(var0)) {
         SeedGenCore.LOGGER.info("SGVK D0068 {} {}", var0.identifier(), var1);
         return false;
      } else {
         WorldgenCompat.standDown(var0, var1);
         return true;
      }
   }

   public int minY() {
      return this.minY;
   }

   public int maxY() {
      return this.maxY;
   }

   public CSguGGThgt.NRdwrsPYnI mtlQTWbJjW() {
      return this.fRxyuidFZJ;
   }

   public boolean mjXNiOYrda() {
      return this.fGJQPcxMAb;
   }

   public void mkHnOedBpa(int var1, int var2) {
      if (this.fngftbFFUJ != null) {
         this.fngftbFFUJ.mlpAoNydRv(var1, var2);
      }
   }

   public CNhGsBuggU.NewgfpTsHH mzoEVEzWbr() {
      return this.fngftbFFUJ;
   }

   public CsHtdNXnNq sampler() {
      return this.samplers.get();
   }

   public boolean mFXNyYXoxz(int var1, int var2, int[] var3) {
      if (this.fngftbFFUJ != null && var3.length >= 1024 && !this.fjyRAbCMZM) {
         int var4 = this.fPbPhSBlFy.getAndIncrement();
         if (var4 < 4) {
            CsHtdNXnNq var5 = this.samplers.get();
            byte var6 = 0;

            for (int var7 = 0; var7 < 1024; var7++) {
               var6 += var5.mYDNvUxeWR(var1 + (var7 & 31), var2 + (var7 >> 5), CClxoHvmmM.STANDARD, 1) == var3[var7] ? 1 : 0;
            }

            SeedGenCore.LOGGER.info("SGVK D0069 {} {} {}", new Object[]{var1, var2, Integer.valueOf(var6)});
            if (var6 < 1014) {
               this.fjyRAbCMZM = true;
               return false;
            }
         }

         this.fngftbFFUJ.maYDIJfpgl().ffPphIeHKP.mDIPPeuKgM(var1 >> 5, var2 >> 5, var3);
         return true;
      } else {
         return false;
      }
   }

   public boolean mwlRKZGcRh(int var1, int var2) {
      return this.fngftbFFUJ != null && this.fngftbFFUJ.maYDIJfpgl().ffPphIeHKP.mKZodjHdPC(var1, var2);
   }

   public boolean mQyQpZNXRL() {
      return this.fdGgVvNPYk;
   }

   public boolean myckgHTnxr(int var1) {
      if (!this.fdGgVvNPYk) {
         return false;
      }

      CsHtdNXnNq var2 = this.samplers.get();
      return !var2.layered() || var2.mWsBLaylOV(var1);
   }

   public boolean mVVGRxyvnr() {
      return this.fdGgVvNPYk && this.samplers.get().layered();
   }

   public int mFtNbzOFav(int var1) {
      return this.samplers.get().mASSxMFMAg(var1);
   }

   public boolean mdPoipZKCl(int var1, int var2, int var3, int var4, CGFHpkBWJI var5, CJxzxtYSLq.NmFRzfEnyz var6) {
      return this.mBNFTrhDNd(var1, var2, var3, var4, var5, var6, null, null);
   }

   public boolean mVFTJpoaWS(int var1, int var2, int var3, int var4, CGFHpkBWJI var5, CJxzxtYSLq.NmFRzfEnyz var6, int[] var7) {
      return this.mBNFTrhDNd(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public boolean mBNFTrhDNd(int var1, int var2, int var3, int var4, CGFHpkBWJI var5, CJxzxtYSLq.NmFRzfEnyz var6, int[] var7, Holder<Biome>[] var8) {
      if (((var1 | var2 | var3) & 15) != 0) {
         throw new IllegalArgumentException("A tile must cover whole chunks, not " + var3 + " blocks from " + var1 + ", " + var2);
      }

      if (var4 >= 1 && var4 <= 1048576 && Integer.bitCount(var4) == 1) {
         CsHtdNXnNq var9 = this.samplers.get();
         CONoFhLJcr.source(var9.mLXMcQJgzj());
         CuqBXpKLyW var10 = this.columns.get();
         final CShmMBuESA var11 = this.fYkkGCCjQr.get();
         int[] var12 = this.fxhFpCOeaL.get();
         if (var5.structures() && var4 <= 8) {
            var11.mnHYNauRLZ(var1 - fsgOgBMPrg, var2 - fsgOgBMPrg, var3 + 2 * fsgOgBMPrg);
         } else {
            var11.clear();
         }

         if (this.fVQniLhXKQ) {
            CnqLTZxwZr.NbYekpvIMy var45 = this.fxsAQIUhnG.get();
            CHyUvPxrMK.NABOwKLmIW var48 = this.fkPMZqYnSV.get();
            CedXnbJdyE var50 = this.fGQiYijrkE.get();
            ClRaqLdZVo var52 = this.fCpLuZLyRF != null && (this.fguviYGIVA || this.mGayYAoLMR()) ? this.fCpLuZLyRF.get() : null;
            CnqLTZxwZr.NFeyinMLNS var55 = this.flEBEaSNyQ.get();
            var55.blocks = var0 -> var0;
            var55.fZKcNrQzMW = this.fhULRgTgdh;
            CHyUvPxrMK.NSWmPXfnMp var58 = this.fBXtdRenzN.get();
            CnCVulQCBb var60 = this.fnucYAcViI != null && var5.trees() && var4 <= ClGzyzFDqt.fCJZctzEtD && ClGzyzFDqt.mjjrEJeatd(var4) != 0
               ? this.fnucYAcViI
               : null;
            CnCVulQCBb var62 = var60 == null && this.fnucYAcViI != null && var5.trees() ? this.fnucYAcViI : null;
            if (var62 != null) {
               var62.beginFarTile(var1, var2, var3, var4);
            }

            try {
               CnCVulQCBb.NjoENHVqyR var63 = var62 == null ? null : var62.farLight(var9, this::mQJzknNVCu, var1, var2, var3, var4, (var3x, var4x) -> {
                  if (var52 == null) {
                     return this.fMwVkmMfqE[CoozFopbDf.at(var9, var3x, var4x).ordinal()].biome();
                  }

                  Holder var5x = var52.mwQBWUqfBi(var3x, var4x);
                  CoozFopbDf var6x = CvbgvSSBvy.ruleFor(var5x) == null ? CoozFopbDf.of(var5x) : null;
                  return var6x != null ? this.fMwVkmMfqE[var6x.ordinal()].biome() : this.maCChNsyHZ(var5x).biome();
               }, var6::wantsChunk);
               mioOUhutwr(
                  var1,
                  var2,
                  var3,
                  var4,
                  var10,
                  var6,
                  (var16x, var17x) -> {
                     CnqLTZxwZr.NFeyinMLNS var18x = null;
                     CHyUvPxrMK.NSWmPXfnMp var19x = null;
                     CoozFopbDf var20x;
                     CnqLTZxwZr.NfppqsPrdw var21x;
                     if (var52 == null) {
                        var20x = CoozFopbDf.at(var9, var16x, var17x);
                        var21x = this.fMwVkmMfqE[var20x.ordinal()];
                        CvbgvSSBvy.NFpQJhoEqz var22x = var21x.biome() == null ? null : CvbgvSSBvy.compiledRuleFor(var21x.biome());
                        if (var22x != null) {
                           var55.fVwMJcETHP = var22x;
                           var55.fqYZfPtgeH = var21x.biome();
                           var18x = var55;
                        }
                     } else {
                        Holder var25x = var52.mwQBWUqfBi(var16x, var17x);
                        CvbgvSSBvy.NFpQJhoEqz var23x = CvbgvSSBvy.ruleFor(var25x);
                        var20x = var23x == null ? CoozFopbDf.of(var25x) : null;
                        if (var20x != null) {
                           var21x = this.fMwVkmMfqE[var20x.ordinal()];
                        } else {
                           var21x = this.maCChNsyHZ(var25x);
                           var19x = var58;
                           if (var23x != null) {
                              var55.fVwMJcETHP = var23x;
                              var55.fqYZfPtgeH = var25x;
                              var18x = var55;
                           }
                        }
                     }

                     CmcpKDhWuF.NoMJdZqMJx var26x = var11.mghVlEeoqI() ? null : var11.mUiCNrBktQ(var16x, var17x, () -> {
                        int var5xx = CnqLTZxwZr.mQLIoDWhzy(var9, var45, var16x, var17x, this.minY, this.maxY);
                        return var5xx == Integer.MIN_VALUE ? Integer.MIN_VALUE : var5xx - this.minY;
                     }, var12);
                     if (var60 != null) {
                        BlockState[] var28x = this.fBxwPpohyC.get();
                        if (var28x == null || var28x.length != var60.height()) {
                           this.fBxwPpohyC.set(var28x = new BlockState[var60.height()]);
                        }

                        var60.column(var9, this::mQJzknNVCu, var16x, var17x, var28x);
                        byte[] var24x = CnCVulQCBb.LIGHT ? var60.lightOf(var9, this::mQJzknNVCu, var16x >> 4, var17x >> 4) : null;
                        CnqLTZxwZr.mBZyrxcIOk(
                           var10,
                           var28x,
                           this.minY,
                           this.maxY,
                           var21x.biome(),
                           this.air,
                           this.fhakHLStbc,
                           var26x,
                           var26x == null ? 0 : var12[0] + this.minY,
                           var24x,
                           (var16x & 15 | (var17x & 15) << 4) * var60.height()
                        );
                     } else if (var62 == null) {
                        CnqLTZxwZr.mqrpBzrIsv(
                           var10,
                           var9,
                           var45,
                           var50,
                           var20x,
                           var48,
                           var0 -> var0,
                           var5,
                           this.seed,
                           var16x,
                           var17x,
                           this.minY,
                           this.maxY,
                           var21x,
                           this.air,
                           this.fhakHLStbc,
                           this.fUUEgmAXcQ,
                           this.feCqdwSnMu,
                           this.fWUGuLhjZP,
                           this.fDofTvtpcZ,
                           var18x,
                           var19x,
                           var26x,
                           var26x == null ? 0 : var12[0] + this.minY
                        );
                     } else {
                        BlockState[] var27x = this.fBxwPpohyC.get();
                        if (var27x == null || var27x.length != var62.height()) {
                           this.fBxwPpohyC.set(var27x = new BlockState[var62.height()]);
                        }

                        if (var63 != null) {
                           var63.mNsULsCiJM(var16x, var17x, var27x);
                           CnqLTZxwZr.mBZyrxcIOk(
                              var10,
                              var27x,
                              this.minY,
                              this.maxY,
                              var21x.biome(),
                              this.air,
                              this.fhakHLStbc,
                              var26x,
                              var26x == null ? 0 : var12[0] + this.minY,
                              var63.mfEVCSmMiZ(),
                              var63.offset(var16x, var17x)
                           );
                        } else {
                           var62.farColumn(var9, this::mQJzknNVCu, var16x, var17x, var21x.biome(), var4, var27x);
                           CnqLTZxwZr.mnQDNSzcuk(
                              var10, var27x, this.minY, this.maxY, var21x.biome(), this.air, this.fhakHLStbc, var26x, var26x == null ? 0 : var12[0] + this.minY
                           );
                        }
                     }
                  }
               );
            } finally {
               if (var62 != null) {
                  var62.endFarTile();
               }
            }

            return true;
         } else if (this.fGJQPcxMAb) {
            CjiHyQVZfn.NVgDaNNtAz var44 = this.fSfUhgPmvm.get();
            CEpjSsyrsg var47 = this.ffHabygrox.get();
            CPRaRMGbri var49 = this.fUUAaQmeVh == null ? null : this.fUUAaQmeVh.get();
            CnCVulQCBb var51 = this.fnucYAcViI != null
                  && var5.trees()
                  && (fjYLErjnol || !this.fUBGtGjxaR)
                  && var4 <= ClGzyzFDqt.fCJZctzEtD
                  && ClGzyzFDqt.mjjrEJeatd(var4) != 0
               ? this.fnucYAcViI
               : null;
            CnCVulQCBb var54 = var51 != null || this.fnucYAcViI == null || !var5.trees() || !fjYLErjnol && this.fUBGtGjxaR ? null : this.fnucYAcViI;
            if (var49 != null) {
               var49.mKCzHYOPvq(var1, var2, var3, var4);
               if (var49.empty() && var11.mghVlEeoqI() && var51 == null && (var54 == null || !var54.freeIn(var9, this::mMIVUdPvDW, var1, var2, var3, var4))) {
                  return false;
               }
            }

            CnCVulQCBb var57 = var54 != null && mtevOBnHXL(var1, var2, var3) ? var54 : null;
            if (var51 != null
               || var57 != null
               || !var11.mghVlEeoqI()
               || !CXjotEDUDh.mDBCzijdYe(var9, this.seed, var1, var2, var3, var4, this.fZAZXCPZAv, var47, var5.structures(), this.fUBGtGjxaR)
               || var54 != null && var54.freeIn(var9, this::mMIVUdPvDW, var1, var2, var3, var4)) {
               ClRaqLdZVo var59 = this.fCpLuZLyRF != null && (this.fguviYGIVA || this.mGayYAoLMR()) ? this.fCpLuZLyRF.get() : null;
               CXjotEDUDh.NRzWjBAieG var61 = this.fhKoKFSfYK.get();
               if (var54 != null) {
                  var54.beginFarTile(var1, var2, var3, var4);
               }

               try {
                  mioOUhutwr(
                     var1,
                     var2,
                     var3,
                     var4,
                     var10,
                     var6,
                     (var15x, var16x) -> {
                        Holder var17x = this.fhQsjRnFEe;
                        Holder var18x = null;
                        CXjotEDUDh.NRzWjBAieG var19x = null;
                        if (var59 != null && (this.fUBGtGjxaR || var9.mLHresFPUi(var15x, var16x) > -0.84365)) {
                           Holder var20x = var59.mwQBWUqfBi(var15x, var16x);
                           var17x = var20x;
                           var18x = var59.mcAxswCWMS() ? var20x : null;
                           if (CvbgvSSBvy.covers(var20x) || CygqBurAyQ.covers(var20x)) {
                              var61.biome = var20x;
                              var61.rule = CvbgvSSBvy.ruleFor(var20x);
                              var19x = var61;
                           }
                        }

                        CnCVulQCBb var23x = var51 != null ? var51 : (var57 != null && Math.abs(var15x) <= 64 && Math.abs(var16x) <= 64 ? var57 : null);
                        CmcpKDhWuF.NoMJdZqMJx var21x = !var11.mghVlEeoqI() && (var23x == null || !var23x.placesSurfaceStructures())
                           ? var11.mUiCNrBktQ(var15x, var16x, () -> {
                              int var5xx = var49 != null ? var49.surface(var15x, var16x) : var9.mtNgKRcndE(var15x, var16x);
                              return var5xx < this.minY ? Integer.MIN_VALUE : var5xx - this.minY;
                           }, var12)
                           : null;
                        if (var23x != null) {
                           BlockState[] var25x = this.fBxwPpohyC.get();
                           if (var25x == null || var25x.length != var23x.height()) {
                              this.fBxwPpohyC.set(var25x = new BlockState[var23x.height()]);
                           }

                           var23x.column(var9, this::mMIVUdPvDW, var15x, var16x, var25x);
                           CnqLTZxwZr.mhIGwCsNVj(
                              var10, var25x, this.minY, this.maxY, var17x, this.air, null, var21x, var21x == null ? 0 : var12[0] + this.minY, true
                           );
                        } else if (var54 == null) {
                           CmcpKDhWuF.NoMJdZqMJx var24x = this.mivAuoBwvv(var9, var15x, var16x, var4, var5);
                           CXjotEDUDh.mBmhONBlKM(
                              var10,
                              var9,
                              this.seed,
                              var15x,
                              var16x,
                              this.minY,
                              this.maxY,
                              this.fDWToVzWBF,
                              this.fZjiHxkTOE,
                              this.air,
                              var17x,
                              this.fZAZXCPZAv,
                              var44,
                              var0 -> var0,
                              var5,
                              var47,
                              var19x,
                              this.fUBGtGjxaR,
                              var21x,
                              var21x == null ? 0 : var12[0] + this.minY,
                              var24x,
                              var49
                           );
                        } else {
                           BlockState[] var22x = this.fBxwPpohyC.get();
                           if (var22x == null || var22x.length != var54.height()) {
                              this.fBxwPpohyC.set(var22x = new BlockState[var54.height()]);
                           }

                           var54.farColumn(var9, this::mMIVUdPvDW, var15x, var16x, var18x, var4, var22x);
                           CnqLTZxwZr.mhIGwCsNVj(
                              var10, var22x, this.minY, this.maxY, var17x, this.air, null, var21x, var21x == null ? 0 : var12[0] + this.minY, true
                           );
                        }
                     }
                  );
               } finally {
                  if (var54 != null) {
                     var54.endFarTile();
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            CnCVulQCBb var13 = !var5.exactChunks() || var4 != 1 || this.fWeDkFgHiP == null || !fzeqjRMCzK && var9.layered() ? null : this.fWeDkFgHiP;
            if (var13 != null) {
               boolean[] var14 = fVkyoSiqkL.get();
               var14[1] = true;
               var14[2] |= !var14[0];
            }

            CnCVulQCBb var46 = var13 != null && ((boolean[])fVkyoSiqkL.get())[0] ? var13 : null;
            if (var46 != null) {
               mioOUhutwr(
                  var1,
                  var2,
                  var3,
                  var4,
                  var10,
                  var6,
                  (var6x, var7x) -> {
                     BlockState[] var8x = this.fBxwPpohyC.get();
                     if (var8x == null || var8x.length != var46.height()) {
                        this.fBxwPpohyC.set(var8x = new BlockState[var46.height()]);
                     }

                     var46.column(var9, ftCFLWKZGa, var6x, var7x, var8x);
                     byte[] var9x = var46.lightOf(var9, ftCFLWKZGa, var6x >> 4, var7x >> 4);
                     int var10x = CBWzZmDJWu.groundTop(var8x);
                     BlockState[] var11x = var8x;
                     CmcpKDhWuF.NoMJdZqMJx var12x = !var11.mghVlEeoqI() && !var46.placesSurfaceStructures()
                        ? var11.mUiCNrBktQ(var6x, var7x, () -> var46.groundSurface(var9, ftCFLWKZGa, var6x, var7x), var12)
                        : null;
                     Holder var13x = var46.biomeAt(var9, ftCFLWKZGa, var6x, var10x == Integer.MIN_VALUE ? var9.mlJklhhruG() : this.minY + var10x - 1, var7x);
                     CBWzZmDJWu.emit(
                        var10,
                        var11x,
                        this.minY,
                        this.maxY,
                        var13x,
                        this.air,
                        var9x,
                        (var6x & 15 | (var7x & 15) << 4) * var46.height(),
                        var12x,
                        var12x == null ? 0 : var12[0] + this.minY
                     );
                  }
               );
               return true;
            }

            boolean var15 = false;
            int[] var16 = null;
            if (var7 == null
               && fSroHLCOew
               && var4 == 1
               && var3 == 32
               && this.fdGgVvNPYk
               && !var9.layered()
               && this.fngftbFFUJ != null
               && !this.mwlRKZGcRh(var1 >> 5, var2 >> 5)) {
               int[] var17 = new int[1024];

               for (int var18 = 0; var18 < 1024; var18++) {
                  var17[var18] = var9.mYDNvUxeWR(var1 + (var18 & 31), var2 + (var18 >> 5), CClxoHvmmM.STANDARD, 1);
               }

               if (CQvySLXIBg.mRrycJffdm(1)) {
                  var16 = CQvySLXIBg.mecySBrrAJ(1024);
                  CQvySLXIBg.mvYikAlSVl(var9, var17, var1, var2, var3, 1, var16);
                  var15 = true;
               }

               this.fngftbFFUJ.maYDIJfpgl().ffPphIeHKP.mDIPPeuKgM(var1 >> 5, var2 >> 5, var17);
               var7 = var17;
            }

            CZlnhblvMF var53 = this.palettes.get();
            CbYYtQCeyd.NHoXMwxlTG var56 = this.fpnwNBsPIQ.get();
            CGzKrxqLyO var19 = this.fHVABWzqEn.get();
            CvbgvSSBvy.NBVjbeLJVa var20 = this.fiaYmkeQmK.get();
            MutableBlockPos var21 = this.fwgGXHklNr.get();
            int[] var22 = this.fBnynziZsM.get();
            int var23 = ClGzyzFDqt.mjjrEJeatd(var4);
            CNhGsBuggU.NRYfardeGt var24 = this.fngftbFFUJ != null && var5.trees() && var23 != 0 && this.mNOOGvWWWN(var9, this.fngftbFFUJ, var1, var2, var3)
               ? this.fngftbFFUJ.mERAwaCntG(var9, var1, var2, var3, var23 == 1)
               : null;
            boolean var25 = this.fngftbFFUJ != null && this.fngftbFFUJ.mdMDcPhUGE() && var5.foliage() && var23 == 2 && var4 <= ClGzyzFDqt.fCJZctzEtD;
            Long2ObjectOpenHashMap var26 = var25 ? new Long2ObjectOpenHashMap() : null;
            ClGzyzFDqt.EXACT.set(var25 ? this.fngftbFFUJ.mzwAqHoRGP(var9, var1, var2, var3, var26) : null);
            ClGzyzFDqt.fhEkmzWfYm.set(var26);
            if (var5.trees() && var4 < var9.mfSdDPvaAA()) {
               var19.canopies().mVuUinNiLG(var1, var2, var3);
            } else {
               var19.canopies().mShHvdwgqR();
            }

            int[] var27 = var7 != null && this.myckgHTnxr(var4) ? var7 : null;
            boolean var28 = this.fZssTMsudX != Integer.MAX_VALUE
               && Math.max(Math.max(Math.abs((long)var1), Math.abs((long)var1 + var3)), Math.max(Math.abs((long)var2), Math.abs((long)var2 + var3)))
                  >= this.fZssTMsudX;
            CPRaRMGbri var29 = var28 ? this.feCJmmJtoJ.get() : null;
            if (var29 != null) {
               var29.mKCzHYOPvq(var1, var2, var3, var4);
            }

            int[] var30 = var27;
            if (CQvySLXIBg.mRrycJffdm(var4) && !var9.layered() && var29 == null) {
               if (var30 == null) {
                  var30 = CQvySLXIBg.mzoQcRgMjP(var9, var1, var2, var3, var4);
                  var16 = CQvySLXIBg.mecySBrrAJ(var30.length);
                  CQvySLXIBg.mvYikAlSVl(var9, var30, var1, var2, var3, var4, var16);
               } else if (!var15) {
                  var30 = (int[])var30.clone();
                  var16 = CQvySLXIBg.mecySBrrAJ(var30.length);
                  CQvySLXIBg.mvYikAlSVl(var9, var30, var1, var2, var3, var4, var16);
               }
            }

            int[] var31 = var30;
            int[] var32 = var16;
            boolean var33 = this.mGayYAoLMR();
            CdguIbMwtK.NvsMoeiquy var34 = var11.mghVlEeoqI() ? null : new CdguIbMwtK.NvsMoeiquy() {
               @Override
               public CmcpKDhWuF.NoMJdZqMJx at(int var1, int var2x, int var3x, int[] var4x) {
                  return var11.mUiCNrBktQ(var1, var2x, () -> var3, var4x);
               }

               @Override
               public void lights(int var1, int var2x, int var3x, IntBinaryOperator var4x, CShmMBuESA.NNYFznfxwX var5x) {
                  var11.mZalRTiluD(var1, var2x, var3x, var4x, var5x);
               }
            };
            int[] var35 = var9.layered() ? var27 : null;
            if (var35 != null) {
               var9.moyZmtTkmS(var1, var2, var3, var4, var35);
            }

            int var36 = var3 / var4;
            CdguIbMwtK var37 = CdguIbMwtK.ENABLED
               ? this.feQFXBRgrX
                  .get()
                  .begin(
                     var6,
                     var1,
                     var2,
                     var3,
                     var4,
                     var34,
                     (var8x, var9x) -> {
                        int var10x = var8x - var1;
                        int var11x = var9x - var2;
                        int var12x = var35 != null && var10x >= 0 && var11x >= 0 && var10x < var3 && var11x < var3 && var10x % var4 == 0 && var11x % var4 == 0
                           ? var35[var11x / var4 * var36 + var10x / var4]
                           : var9.mYDNvUxeWR(var8x, var9x, CClxoHvmmM.STANDARD, var4);
                        return Math.min(this.maxY, var12x + 1) - this.minY;
                     }
                  )
               : null;
            mioOUhutwr(
               var1,
               var2,
               var3,
               var4,
               var10,
               var37 == null ? var6 : var37,
               (var23x, var24x) -> {
                  if (var29 != null && Math.max(Math.abs(var23x), Math.abs(var24x)) >= this.fZssTMsudX) {
                     this.fTEiyhsCfB.mIBfpqGgbA(var10, var9, var53, var29, var22, var23x, var24x);
                  } else {
                     this.fTEiyhsCfB
                        .mchEAtSHFS(
                           var31 == null ? Integer.MIN_VALUE : var31[(var24x - var2) / var4 * (var3 / var4) + (var23x - var1) / var4],
                           var32 == null ? Integer.MIN_VALUE : var32[((var24x - var2) / var4 * (var3 / var4) + (var23x - var1) / var4) * 2],
                           var32 == null ? Integer.MIN_VALUE : var32[((var24x - var2) / var4 * (var3 / var4) + (var23x - var1) / var4) * 2 + 1],
                           var27 != null && var8 != null && !var33 ? var8[(var24x - var2) / var4 * (var3 / var4) + (var23x - var1) / var4] : null,
                           var10,
                           var9,
                           var53,
                           var56,
                           var19,
                           var11,
                           var12,
                           var20,
                           this.mivAuoBwvv(var9, var23x, var24x, var4, var5),
                           var21,
                           var22,
                           var24,
                           this.fCInfjIOIh,
                           this.fhHXPxkPpB.get(),
                           this.fqCwgvIjGz.get(),
                           var23x,
                           var24x,
                           var4,
                           var5
                        );
                  }
               }
            );
            if (var37 != null) {
               var37.finish();
            }

            ClGzyzFDqt.EXACT.set(null);
            ClGzyzFDqt.fhEkmzWfYm.set(null);
            return true;
         }
      } else {
         throw new IllegalArgumentException("Stride must be a power of two up to 1048576, not " + var4);
      }
   }

   private CmcpKDhWuF.NoMJdZqMJx mivAuoBwvv(CsHtdNXnNq var1, int var2, int var3, int var4, CGFHpkBWJI var5) {
      if (this.fUcBNiakOO != null && var5.trees() && var4 <= fHRpuQaMnM) {
         CmcpKDhWuF var6 = this.fUcBNiakOO.mpOXvSKrRe(var1, var2 >> 4, var3 >> 4, var4 > 2 && !fwKwaVNxpx);
         return var6 == null ? null : var6.mVfcbKnWiv(0, var2 & 15, var3 & 15);
      } else {
         return null;
      }
   }

   private static void mioOUhutwr(int var0, int var1, int var2, int var3, CuqBXpKLyW var4, CJxzxtYSLq.NmFRzfEnyz var5, CJxzxtYSLq.NzkGliMhmq var6) {
      if (var3 > 16) {
         mudEFmPYAt(var0, var1, var2, var3, var4, var5, var6);
      } else {
         int var7 = var2 >> 4;

         for (int var8 = 0; var8 < var7; var8++) {
            for (int var9 = 0; var9 < var7; var9++) {
               int var10 = (var0 >> 4) + var8;
               int var11 = (var1 >> 4) + var9;
               if (var5.wantsChunk(var10, var11)) {
                  for (int var12 = 0; var12 < 16; var12 += var3) {
                     for (int var13 = 0; var13 < 16; var13 += var3) {
                        int var14 = (var10 << 4) + var12;
                        int var15 = (var11 << 4) + var13;
                        var4.clear();
                        var6.build(var14, var15);
                        var5.column(var14, var15, var3, var4);
                     }
                  }

                  var5.chunkFinished(var10, var11);
               }
            }
         }
      }
   }

   private static void mudEFmPYAt(int var0, int var1, int var2, int var3, CuqBXpKLyW var4, CJxzxtYSLq.NmFRzfEnyz var5, CJxzxtYSLq.NzkGliMhmq var6) {
      int var7 = 0;

      while (var7 < var2) {
         for (int var8 = 0; var8 < var2; var8 += var3) {
            int var9 = var0 + var7;
            int var10 = var1 + var8;
            var4.clear();
            var6.build(var9, var10);
            var5.column(var9, var10, var3, var4);
         }

         var7 += var3;
      }
   }

   private static CnqLTZxwZr.NfppqsPrdw[] mBWxhesRRw(Map<CoozFopbDf, Holder<Biome>> var0) {
      BlockState var1 = Blocks.NETHERRACK.defaultBlockState();
      BlockState var2 = Blocks.SOUL_SOIL.defaultBlockState();
      BlockState var3 = Blocks.BASALT.defaultBlockState();
      BlockState var4 = Blocks.BLACKSTONE.defaultBlockState();
      BlockState var5 = Blocks.CRIMSON_NYLIUM.defaultBlockState();
      BlockState var6 = Blocks.WARPED_NYLIUM.defaultBlockState();
      CnqLTZxwZr.NfppqsPrdw[] var7 = new CnqLTZxwZr.NfppqsPrdw[CoozFopbDf.values().length];
      var7[CoozFopbDf.WASTES.ordinal()] = new CnqLTZxwZr.NfppqsPrdw(var1, var1, var1, (Holder<Biome>)var0.get(CoozFopbDf.WASTES));
      var7[CoozFopbDf.SOUL_SAND_VALLEY.ordinal()] = new CnqLTZxwZr.NfppqsPrdw(var2, var2, var1, (Holder<Biome>)var0.get(CoozFopbDf.SOUL_SAND_VALLEY));
      var7[CoozFopbDf.CRIMSON_FOREST.ordinal()] = new CnqLTZxwZr.NfppqsPrdw(var5, var1, var1, (Holder<Biome>)var0.get(CoozFopbDf.CRIMSON_FOREST));
      var7[CoozFopbDf.WARPED_FOREST.ordinal()] = new CnqLTZxwZr.NfppqsPrdw(var6, var1, var1, (Holder<Biome>)var0.get(CoozFopbDf.WARPED_FOREST));
      var7[CoozFopbDf.BASALT_DELTAS.ordinal()] = new CnqLTZxwZr.NfppqsPrdw(var3, var3, var4, (Holder<Biome>)var0.get(CoozFopbDf.BASALT_DELTAS));
      return var7;
   }

   private static Map<CoozFopbDf, Holder<Biome>> mQgdLSOJIJ(RegistryAccess var0) {
      Registry var1 = var0.lookupOrThrow(Registries.BIOME);
      EnumMap var2 = new EnumMap<>(CoozFopbDf.class);
      var2.put(CoozFopbDf.WASTES, var1.getOrThrow(Biomes.NETHER_WASTES));
      var2.put(CoozFopbDf.SOUL_SAND_VALLEY, var1.getOrThrow(Biomes.SOUL_SAND_VALLEY));
      var2.put(CoozFopbDf.CRIMSON_FOREST, var1.getOrThrow(Biomes.CRIMSON_FOREST));
      var2.put(CoozFopbDf.WARPED_FOREST, var1.getOrThrow(Biomes.WARPED_FOREST));
      var2.put(CoozFopbDf.BASALT_DELTAS, var1.getOrThrow(Biomes.BASALT_DELTAS));
      return var2;
   }

   public interface NmFRzfEnyz {
      boolean wantsChunk(int var1, int var2);

      void column(int var1, int var2, int var3, CuqBXpKLyW var4);

      void chunkFinished(int var1, int var2);
   }

   public interface NssXfgBuUD {
      boolean finish(int var1, int var2, int var3, int var4, int var5, boolean var6, Holder<Biome> var7, CuqBXpKLyW var8, BlockState var9, int var10);
   }

   @FunctionalInterface
   private interface NzkGliMhmq {
      void build(int var1, int var2);
   }
}
