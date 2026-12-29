package mobius.seedgen.pc67daf3f;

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
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.COrrWDvnAF;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
import mobius.seedgen.p548468a6.CmwzuFwvVe;
import mobius.seedgen.p548468a6.CqoVAcPMwO;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.SurfaceRuleData;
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
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;

public final class COGRzFzblz {
   private static final boolean faHJXfxJqc = !"false".equals(System.getProperty("sgvulkanite.layeredexact"));
   private static final boolean fgEUXlUofK = !"false".equals(System.getProperty("seedgen.seedlivesurface"));
   public static final int frnfxQEtKF = 1048576;
   private static final int fHnyIZwjsr = 8;
   private static final int fpxsDHotzX = 4;
   private static final AtomicInteger fGKYnqYuCs = new AtomicInteger();
   private final long seed;
   private final int minY;
   private final int maxY;
   private final boolean fZIzmkkXaD;
   private final ThreadLocal<CJXfFzCZTL> fbNIlXtawL;
   private static final int fFhiLnecga = 4;
   private final CqJHARWxaT.NGpspIyknj faWfmFOcZe;
   private CUsQkopXAk fycSrwHOkg;
   private CUsQkopXAk fosKNedCbt;
   private static final CUsQkopXAk.NBHUpHtKtb fxeZTtrTag = (var0, var1, var2, var3) -> {};
   public static final int fkpLuZAWQh = 34;
   public static final int fbQlUPKiga = 204;
   private boolean fzuNHaljvB = true;
   private final ThreadLocal<CNzQkLqsas.NNVVvFcSrn> fhzcnCljZO = ThreadLocal.withInitial(CNzQkLqsas.NNVVvFcSrn::new);
   private final ThreadLocal<CNzQkLqsas.NpEShBJgWH> fsQoeGTdOG = ThreadLocal.withInitial(CNzQkLqsas.NpEShBJgWH::new);
   private final ThreadLocal<BlockState[]> frAATdmSBY = new ThreadLocal<>();
   private final ThreadLocal<CNzQkLqsas.NQgwHhvPnw> fjvsfFaglx = new ThreadLocal<>();
   private static final ThreadLocal<boolean[]> flGYiuRCkZ = ThreadLocal.withInitial(() -> new boolean[]{true, false, false});
   private final CGhYUiugor.NpCoqGciQu fMGBIfwFnt;
   private final CknBEFYads fzZfGDKGoS;
   private final ThreadLocal<CknBEFYads.NIUjxzoPfX> ftdgBCbgTv = ThreadLocal.withInitial(CknBEFYads.NIUjxzoPfX::new);
   private final ThreadLocal<MutableBlockPos> fVHwhdgkmK = ThreadLocal.withInitial(MutableBlockPos::new);
   private static final boolean fKjLfUsjOi = !"false".equals(System.getProperty("seedgen.floatingstructures"));
   private final ThreadLocal<CJXfFzCZTL> fVyYulBpLD = new ThreadLocal<>();
   private final ThreadLocal<long[]> fPymglKFoK = ThreadLocal.withInitial(() -> new long[]{Long.MIN_VALUE});
   private static final boolean fhRVePAluC = !"false".equals(System.getProperty("seedgen.stackedexact"));
   private final boolean fxLzQZEUFf;
   private static final int fYTtQNhMyl = 6;
   private final ThreadLocal<int[]> fphQfsDEWL = ThreadLocal.withInitial(() -> new int[12]);
   private final boolean fgNKDbrMTb;
   private final int fUyOYqvIho;
   private final CatKFwoxCP fmSVXUsbzV;
   private final int fHJmqYgZxJ = WorldgenCompat.farlandsFrom();
   private final ThreadLocal<CJXfFzCZTL> fsnyopyuHp;
   private final boolean fyXgVQeKjA;
   private final Holder<Biome> fFrhvkxfyT;
   private final CHPOmrGmcY fNdNYIfLWQ;
   private final CNzQkLqsas.NQgwHhvPnw[] fGDhfMyCCA;
   private final ThreadLocal<CHGMGBDNqn> samplers;
   public static volatile BooleanSupplier fYbXGUdman = () -> false;
   public static final List<COGRzFzblz.NtytlcTOCk> fBPOpaDMxy = new CopyOnWriteArrayList<>();
   private final ThreadLocal<CbtZMaEVcB> columns;
   private static final int fhWYzkNlsM = CstKRkaymB.ENABLED ? 16 : 0;
   private final ThreadLocal<CstKRkaymB> fwOmgQxXnK;
   private final ThreadLocal<COOcuACjjM> palettes = ThreadLocal.withInitial(COOcuACjjM::new);
   private final ThreadLocal<ChCnTdxhgr.NbSwRQLmwp> foIdHAlOPD = ThreadLocal.withInitial(ChCnTdxhgr.NbSwRQLmwp::new);
   private final ThreadLocal<int[]> fjuItdvOLL = ThreadLocal.withInitial(() -> new int[1]);
   private final ThreadLocal<CNzQkLqsas.NpEShBJgWH> fRSfUGINGD = ThreadLocal.withInitial(CNzQkLqsas.NpEShBJgWH::new);
   private final ThreadLocal<CuetswdCsq.NnMFeZtoGm> fADlSAraJD = ThreadLocal.withInitial(CuetswdCsq.NnMFeZtoGm::new);
   private final ThreadLocal<CkLwDlMtwl.NzfELDLRPk> fEQljGRcxN = ThreadLocal.withInitial(CkLwDlMtwl.NzfELDLRPk::new);
   private final ThreadLocal<CUeVQfeNpv> fNtTBAUJVy;
   private final ThreadLocal<CmjykoJkRL> fALfIMoTvQ;
   private final ThreadLocal<CmfFTMUhwA> fvzkkcRLvu;
   private final ThreadLocal<CxhOUXETll> fixRKAIAVy;
   private final CFfEdCRmZn.NhBXfQqNfM fsvhAYCYMY;
   private final ThreadLocal<COKWTYabJP> fzKJPHjXqE;
   private final ThreadLocal<CNzQkLqsas.NNVVvFcSrn> fjOmAXDQGW = ThreadLocal.withInitial(CNzQkLqsas.NNVVvFcSrn::new);
   private final ThreadLocal<CuetswdCsq.NKXuvTyflm> ffdYsDdMiy;
   private final ThreadLocal<CufxhISZKH.NdYHuZihcE> fGISiFSvHV;
   private final Map<Holder<Biome>, CNzQkLqsas.NQgwHhvPnw> favqgqWDyN = new ConcurrentHashMap<>();
   private final ThreadLocal<CdgybSMueM.NaOkNTrUGR> fUWZBHEHgu = ThreadLocal.withInitial(CdgybSMueM.NaOkNTrUGR::new);
   private final ThreadLocal<MutableBlockPos> fjaXgBTTtb = ThreadLocal.withInitial(MutableBlockPos::new);
   private final BlockState air = Blocks.f_50016_.m_49966_();
   private final BlockState fcpppASJZn = Blocks.f_50134_.m_49966_();
   private final BlockState fFqujlATaK;
   private final BlockState fZhSlopOLY = Blocks.f_50080_.m_49966_();
   private final BlockState fqdlfugANc = Blocks.f_49991_.m_49966_();
   private final BlockState fEsbipDsfR = Blocks.f_50752_.m_49966_();
   private final BlockState fTBhvwVsfM = Blocks.f_50137_.m_49966_();
   private final BlockState fLvUpEfABg = Blocks.f_50083_.m_49966_();
   private final BlockState fhHebetOQY = Blocks.f_50197_.m_49966_();
   private static final boolean ffcXKAReVo = !"false".equalsIgnoreCase(System.getProperty("seedgen.compileDensity", "true"));
   private static final int fIqCruDHmM = 32;
   private final CQQxfzzEEG live;
   private final CHGMGBDNqn.NXWowydEld fPbrNvRjCz = new CHGMGBDNqn.NXWowydEld();
   private final CHGMGBDNqn.NDbwEcPiyi fHBIUUOZdZ = new CHGMGBDNqn.NDbwEcPiyi();
   private final CHGMGBDNqn.NwJEMubsea fjgHgREysu = new CHGMGBDNqn.NwJEMubsea();
   private volatile boolean fAFIvzOoWa;
   private boolean foEttGqgFZ;
   private final AtomicInteger flnLXQwYRK = new AtomicInteger();
   private volatile boolean fWQLZTgOqk;
   private static final int fmGRsshUwZ = Integer.getInteger("seedgen.paintedstride", 1);
   private static final boolean fHSLYXQHWk = !"false".equals(System.getProperty("seedgen.tileground"));

   public boolean mStHxbLHtW(int var1, int var2, int var3, int[] var4) {
      if (!this.fgNKDbrMTb && !this.fZIzmkkXaD && var4.length >= 204) {
         CHGMGBDNqn var5 = this.samplers.get();
         int var6 = 32 * var3;
         if (!var5.layered()
            && (
               this.fHJmqYgZxJ == Integer.MAX_VALUE
                  || Math.max(Math.max(Math.abs((long)var1), Math.abs((long)var1 + var6)), Math.max(Math.abs((long)var2), Math.abs((long)var2 + var6)))
                     < this.fHJmqYgZxJ - 2L * var6
            )) {
            int var7 = this.maxY - 1;

            for (int var8 = -1; var8 <= 32; var8++) {
               int var9 = var8 * var3;
               var4[var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 + var9, var2 - var3, CdxjPhsaIm.STANDARD, var3)) + 1;
               var4[34 + var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 + var9, var2 - 2 * var3, CdxjPhsaIm.STANDARD, var3)) + 1;
               var4[68 + var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 - var3, var2 + var9, CdxjPhsaIm.STANDARD, var3)) + 1;
               var4[102 + var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 - 2 * var3, var2 + var9, CdxjPhsaIm.STANDARD, var3)) + 1;
               var4[136 + var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 + var9, var2 + var6, CdxjPhsaIm.STANDARD, var3)) + 1;
               var4[170 + var8 + 1] = Math.min(var7, var5.mLcUiNhgwD(var1 + var6, var2 + var9, CdxjPhsaIm.STANDARD, var3)) + 1;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean mLxnpRSkaf() {
      return this.fzuNHaljvB;
   }

   private static boolean mGUBhHFcQZ(CpPlackNGF var0) {
      return var0.level() != null
         ? var0.level().m_6042_().f_223549_()
         : var0.registries()
            .m_254861_(Registries.f_256862_)
            .flatMap(var1 -> var1.m_254902_(ResourceKey.m_135785_(Registries.f_256862_, var0.dimension().m_135782_())))
            .map(var0x -> ((DimensionType)((LevelStem)var0x.m_203334_()).f_63975_().m_203334_()).f_223549_())
            .orElse(!var0.isNether() && !var0.isEnd());
   }

   private void muKTlayywX(CHGMGBDNqn var1, int var2, int var3, BlockState[] var4) {
      CNzQkLqsas.NNVVvFcSrn var5 = this.fhzcnCljZO.get();
      var5.blocks = var0 -> var0;
      var5.fozcvYSjQn = this.fFqujlATaK;
      CNzQkLqsas.NQgwHhvPnw var6 = this.fjvsfFaglx.get();
      if (var6 == null) {
         this.fjvsfFaglx.set(var6 = new CNzQkLqsas.NQgwHhvPnw(this.fFqujlATaK, this.fFqujlATaK, this.fFqujlATaK, this.fFrhvkxfyT));
      }

      COKWTYabJP var7 = this.fzKJPHjXqE != null && (this.foEttGqgFZ || this.mfTNJZajNm()) ? this.fzKJPHjXqE.get() : null;
      CdgybSMueM.NRiCKSPyGn var8 = null;
      if (var7 != null) {
         Holder var9 = var7.miHHTPxtvS(var2, var3);
         var8 = CdgybSMueM.ruleFor(var9);
         var5.fTVfVbUiBz = var9;
      }

      var5.fQcmduIphm = var8;
      if (this.fxLzQZEUFf) {
         CJXfFzCZTL var13 = this.fVyYulBpLD.get();
         if (var13 == null) {
            this.fVyYulBpLD.set(var13 = new CJXfFzCZTL(var1));
         }

         long var10 = (long)(var2 >> 4) << 32 | var3 >> 4 & 4294967295L;
         long[] var12 = this.fPymglKFoK.get();
         if (var12[0] != var10) {
            var12[0] = var10;
            var13.mVcgdAhycL(var2 >> 4 << 4, var3 >> 4 << 4, 16, 1);
         }

         CufxhISZKH.mjcvCQVcOy(var1, var13, var2, var3, this.minY, var5.fTVfVbUiBz != null ? var5.fTVfVbUiBz : this.fFrhvkxfyT, var8, this.fFqujlATaK, var4);
      } else {
         CNzQkLqsas.mMIIflSdWt(
            var1,
            this.fsQoeGTdOG.get(),
            var2,
            var3,
            this.minY,
            Math.min(this.fUyOYqvIho, this.maxY),
            var6,
            var8 == null ? null : var5,
            null,
            null,
            Integer.MIN_VALUE,
            var4
         );
      }
   }

   private static boolean mtvgJQlYMp(int var0, int var1, int var2) {
      return var0 <= 64 && var0 + var2 > -64 && var1 <= 64 && var1 + var2 > -64;
   }

   public static void msRcGmscHy(boolean var0) {
      boolean[] var1 = flGYiuRCkZ.get();
      var1[0] = var0;
      var1[1] = false;
      var1[2] = false;
   }

   public static boolean mymKBEMDFM() {
      return flGYiuRCkZ.get()[1];
   }

   public static boolean maZwCwpUsd() {
      return flGYiuRCkZ.get()[2];
   }

   public boolean mfazycAxnM(int var1, int var2, int var3, int var4, BlockState[] var5, byte[] var6) {
      CUsQkopXAk var7 = this.fosKNedCbt;
      if (var7 != null && var5.length >= var7.height() && var6.length >= var7.height()) {
         var7.merNPBZqbr(this.samplers.get(), fxeZTtrTag, var1, var2, var3, var4, var5, var6);
         return true;
      } else {
         return false;
      }
   }

   public void mKpnHZmtEj(int var1, int var2, int var3) {
      if (this.fosKNedCbt != null) {
         this.fosKNedCbt.meQoqtascX(var1, var2, var3);
      }
   }

   public void mAVfTQgJOh(int var1, int var2, int var3) {
      if (this.fycSrwHOkg != null && this.fZIzmkkXaD) {
         this.fycSrwHOkg.meQoqtascX(var1, var2, var3);
      }
   }

   public int mMAjtVdJKs() {
      return this.fosKNedCbt == null ? 0 : this.fosKNedCbt.height();
   }

   public boolean mnFopThtia(CdsZevemoJ var1, int var2) {
      return var1.exactChunks() && var2 == 1 && this.fosKNedCbt != null;
   }

   public boolean mrEMQGLwJn(CdsZevemoJ var1, int var2) {
      return this.fZIzmkkXaD && this.fycSrwHOkg != null && var1.trees() && var2 <= CMbyHNvHHS.fhLGOhasTD && CMbyHNvHHS.mArvlaEUxA(var2) != 0;
   }

   public CUsQkopXAk mPoFNDYHcK() {
      return this.fycSrwHOkg;
   }

   private void mmYEsflAfi(CHGMGBDNqn var1, int var2, int var3, BlockState[] var4) {
      this.mKMfpQEqer(var1, var2, var3, var4, CNzQkLqsas.fLiuHuARue);
   }

   private void mKMfpQEqer(CHGMGBDNqn var1, int var2, int var3, BlockState[] var4, int var5) {
      CNzQkLqsas.NNVVvFcSrn var6 = this.fhzcnCljZO.get();
      var6.blocks = var0 -> var0;
      var6.fozcvYSjQn = this.fcpppASJZn;
      COKWTYabJP var7 = this.fzKJPHjXqE != null && (this.foEttGqgFZ || this.mfTNJZajNm()) ? this.fzKJPHjXqE.get() : null;
      CNzQkLqsas.NQgwHhvPnw var8;
      CdgybSMueM.NRiCKSPyGn var9;
      if (var7 == null) {
         var8 = this.fGDhfMyCCA[CZfuCumhhg.at(var1, var2, var3).ordinal()];
         var9 = var8.biome() == null ? null : CdgybSMueM.compiledRuleFor(var8.biome());
      } else {
         Holder var10 = var7.miHHTPxtvS(var2, var3);
         var9 = CdgybSMueM.ruleFor(var10);
         CZfuCumhhg var11 = var9 == null ? CZfuCumhhg.of(var10) : null;
         var8 = var11 != null ? this.fGDhfMyCCA[var11.ordinal()] : this.mvOGrqUkwS(var10);
      }

      var6.fQcmduIphm = var9;
      var6.fTVfVbUiBz = var8.biome();
      CNzQkLqsas.mtvGfxOXkp(
         var1,
         this.fsQoeGTdOG.get(),
         var2,
         var3,
         this.minY,
         this.maxY,
         var8,
         var9 == null ? null : var6,
         this.fEsbipDsfR,
         this.fqdlfugANc,
         var1.merLKrsbZO(),
         var5,
         var4
      );
   }

   public long seed() {
      return this.seed;
   }

   public CQQxfzzEEG live() {
      return this.live;
   }

   public void mBgCPwjwRo(boolean var1) {
      this.fAFIvzOoWa = var1 && this.live != null;
   }

   public boolean mfTNJZajNm() {
      if (this.live == null) {
         return false;
      }

      int var1 = CdgybSMueM.candidate();
      return var1 == 2 || var1 == 0 && this.fAFIvzOoWa;
   }

   private COGRzFzblz(
      long var1,
      RandomState var3,
      NoiseGeneratorSettings var4,
      BiomeSource var5,
      int var6,
      int var7,
      boolean var8,
      boolean var9,
      Holder<Biome> var10,
      CHPOmrGmcY var11,
      Map<CZfuCumhhg, Holder<Biome>> var12,
      Sampler var13,
      CGhYUiugor.NpCoqGciQu var14,
      CFfEdCRmZn.NhBXfQqNfM var15,
      CqoVAcPMwO var16,
      boolean var17,
      boolean var18,
      CqJHARWxaT.NGpspIyknj var19,
      CknBEFYads var20,
      CizRAyIUoU var21,
      CQQxfzzEEG var22
   ) {
      this.live = var22;
      this.fAFIvzOoWa = var22 != null && var8;
      this.foEttGqgFZ = var13 != null;
      this.fsvhAYCYMY = var15;
      this.faWfmFOcZe = var19;
      if (var15 != null && var19 != null) {
         var15.mIUSWmgxQj(var19.mXvyplFYAp());
      }

      this.fMGBIfwFnt = var14;
      if (var19 != null) {
         var19.structures(var14);
      }

      this.fzZfGDKGoS = var20;
      this.fxLzQZEUFf = var17;
      this.seed = var1;
      this.minY = var6;
      this.maxY = var7;
      int var23 = var7 - var6;
      this.columns = ThreadLocal.withInitial(() -> new CbtZMaEVcB(0, 15, var23));
      this.fwOmgQxXnK = ThreadLocal.withInitial(() -> new CstKRkaymB(var23));
      this.fZIzmkkXaD = var8;
      this.fFqujlATaK = var10.m_203565_(Biomes.f_48210_) ? Blocks.f_50259_.m_49966_() : var4.f_64440_();
      this.fgNKDbrMTb = var9;
      this.fUyOYqvIho = var6 + var4.f_64439_().f_64508_();
      this.fFrhvkxfyT = var10;
      this.fNdNYIfLWQ = var11;
      this.fmSVXUsbzV = new CatKFwoxCP(var1, var6, var7, var21);
      this.fyXgVQeKjA = !var8 && !var9;
      this.fGDhfMyCCA = var9 ? mytkygeRug(var12) : null;
      this.samplers = ThreadLocal.withInitial(
         () -> {
            long var7x = System.nanoTime();
            CHGMGBDNqn var9x = CHGMGBDNqn.create(var3, var4, var5, var16, var18);
            if (var22 != null) {
               var9x.mLqXUSyibb(var22.mrgDiaHSEH(), var22.climate(), this::mfTNJZajNm);
            }

            if (!fYbXGUdman.getAsBoolean()) {
               var9x.mJXJFTMRfm(this.fPbrNvRjCz);
               var9x.mZVyszGusW(this.fHBIUUOZdZ);
               var9x.mcfImUTIVx(this.fjgHgREysu);
            }

            long var10x = (System.nanoTime() - var7x) / 1000000L;
            int var12x = fGKYnqYuCs.incrementAndGet();
            if (var12x == 1 || var10x > 200L) {
               SeedGenCore.LOGGER
                  .debug(
                     "SGVK D0069 {} {} {} {} {}",
                     new Object[]{var12x, var10x, var9x.mmIdEXqQOI() ? "found" : "ABSENT", var9x.mmehxiUnMs() ? "yes" : "no", var9x.mdjBZvrDDd()}
                  );
            }

            if (var12x == 1 && !var9x.mmIdEXqQOI()) {
               SeedGenCore.LOGGER
                  .warn(
                     "SGVulkanite: This world's noise router has no cave-free terrain field. Terrain is scanned from the world ceiling instead, which is slower and shows cave mouths as pits."
                  );
            }

            return var9x;
         }
      );
      this.fNtTBAUJVy = ThreadLocal.withInitial(
         () -> new CUeVQfeNpv(
            this.samplers.get(), this.palettes.get(), var6, this.samplers.get().merLKrsbZO(), this.faWfmFOcZe == null ? null : this.faWfmFOcZe.mXvyplFYAp()
         )
      );
      this.fALfIMoTvQ = ThreadLocal.withInitial(() -> new CmjykoJkRL(this.samplers.get(), var6, var14));
      this.fvzkkcRLvu = ThreadLocal.withInitial(() -> new CmfFTMUhwA(this.samplers.get(), var6, var7));
      DensityFunction var24 = this.fHJmqYgZxJ == Integer.MAX_VALUE ? null : CUCRRcaSMy.mxGAWqRtvj(var3);
      this.fsnyopyuHp = var24 == null
         ? null
         : ThreadLocal.withInitial(
            () -> new CJXfFzCZTL(this.samplers.get(), (var1xx, var2, var3x) -> var24.m_207386_(new SinglePointContext(var1xx, var2, var3x)))
         );
      this.fbNIlXtawL = !var8 || var10.m_203565_(Biomes.f_48210_) && !var17 ? null : ThreadLocal.withInitial(() -> new CJXfFzCZTL(this.samplers.get()));
      this.fixRKAIAVy = ThreadLocal.withInitial(
         () -> new CxhOUXETll(this.samplers.get(), var6, var17, var10.m_203565_(Biomes.f_48210_), this.fbNIlXtawL == null ? null : this.fbNIlXtawL.get())
      );
      boolean var25 = var22 != null && CmwzuFwvVe.mMaizqXZpn(var5, var22.climate());
      boolean var26 = var13 != null && CmwzuFwvVe.mMaizqXZpn(var5, var13);
      if (var5 instanceof TheEndBiomeSource) {
         SeedGenCore.LOGGER.info("SGVK D0059 {}", !var25 && !var26 ? "at every quart" : "once a chunk");
      }

      this.fzKJPHjXqE = var22 == null || !var8 && var13 == null
         ? (var13 == null ? null : ThreadLocal.withInitial(() -> new COKWTYabJP(var5, var13, var26)))
         : ThreadLocal.withInitial(() -> new COKWTYabJP(var22.mrgDiaHSEH(), var22.climate(), var25));
      this.ffdYsDdMiy = ThreadLocal.withInitial(() -> this.fzKJPHjXqE == null ? null : new CuetswdCsq.NKXuvTyflm(this.fvzkkcRLvu.get(), this.fzKJPHjXqE.get()));
      this.fGISiFSvHV = ThreadLocal.withInitial(() -> this.fzKJPHjXqE == null ? null : new CufxhISZKH.NdYHuZihcE(this.fixRKAIAVy.get(), this.fzKJPHjXqE.get()));
   }

   private CNzQkLqsas.NQgwHhvPnw mvOGrqUkwS(Holder<Biome> var1) {
      return this.favqgqWDyN.computeIfAbsent(var1, var1x -> new CNzQkLqsas.NQgwHhvPnw(this.fcpppASJZn, this.fcpppASJZn, this.fcpppASJZn, (Holder<Biome>)var1x));
   }

   public static COGRzFzblz mJZeZyzbsq(ServerLevel var0) {
      CpPlackNGF var1 = CpPlackNGF.of(var0);
      if (var1 == null) {
         WorldgenCompat.standDown(var0.m_46472_(), var0.m_7726_().m_8481_().getClass().getSimpleName() + ": not noise-based");
         return null;
      } else {
         return mPOaLkpWPQ(var1);
      }
   }

   public static COGRzFzblz mPOaLkpWPQ(CpPlackNGF var0) {
      NoiseBasedChunkGenerator var1 = var0.generator();
      LevelHeightAccessor var2 = LevelHeightAccessor.m_186487_(var0.settings().f_64439_().f_158688_(), var0.settings().f_64439_().f_64508_());
      String var3 = WorldgenCompat.foreignTerrain(var1);
      if (var3 != null && mXIzeuwgJV(var0.dimension(), var3 + ": own terrain, not from the noise router")) {
         return null;
      }

      String var4 = WorldgenCompat.notDrawn(var0.registries(), var0.dimension());
      if (var4 != null && mXIzeuwgJV(var0.dimension(), var4 + ": rewritten Overworld, trees not reproducible")) {
         return null;
      }

      String var5 = WorldgenCompat.spaceFolder();
      if (var5 != null && mXIzeuwgJV(var0.dimension(), var5 + ": folded space, own distant terrain")) {
         return null;
      }

      NoiseGeneratorSettings var6 = var0.settings();
      int var7 = var6.f_64439_().f_158688_();
      RandomState var8 = var0.randomState();
      String var9 = WorldgenCompat.overriddenTerrain(var1, var2, var8);
      if (var9 != null && mXIzeuwgJV(var0.dimension(), var9)) {
         return null;
      }

      boolean var10 = mYAMaVwDZm(var0, var8, var6);
      CHGMGBDNqn var11 = CHGMGBDNqn.create(var8, var6, var1.m_62218_(), null, var10);
      boolean var12 = var0.isEnd();
      boolean var13 = var0.isNether();
      StringBuilder var14 = new StringBuilder();
      boolean var15 = !var12 && !var13 && var6.f_64444_() <= var7 && var11.mfZQYcKLdi(var14::append);
      SeedGenCore.LOGGER
         .info("SGVK D0060 {} {} {} {}", new Object[]{var15 ? "draws as islands" : "draws as ground", var0.dimension().m_135782_(), var6.f_64444_(), var14});
      RuleSource var16 = var0.isOverworld()
         ? SurfaceRuleData.m_194807_()
         : (var13 ? SurfaceRuleData.m_194812_() : (var12 ? SurfaceRuleData.m_194813_() : null));
      CdgybSMueM.read(var0.registries(), var6, var8, var1.m_62218_().m_207840_(), var7, var6.f_64439_().f_64508_(), var16);
      CQQxfzzEEG var17 = var0.level() != null ? CQQxfzzEEG.mSUYmmWYVA(var0.level(), var1) : (fgEUXlUofK ? CQQxfzzEEG.mSDBhxaFPF(var0, var1) : null);
      CdgybSMueM.useLive(var17, var1.m_62218_().m_207840_());
      CrTqrOLcrt.read(
         var0.registries(), var1.m_62218_().m_207840_(), var7, var7 + var6.f_64439_().f_64508_(), var12 ? 64 : var6.f_64444_() + 8, var1, var0.level()
      );
      CFfEdCRmZn.NhBXfQqNfM var18 = CFfEdCRmZn.read(var0, var1, var1.m_62218_().m_207840_(), var7, var6.f_64439_().f_64508_(), var6.f_64444_(), var12);
      Sampler var19 = !var12 && !var13 && !var15 || !var15 && !COKWTYabJP.mVCrmnZqzm(var1.m_62218_()) ? null : CZJsdmWYOi.mfAdaGgOdd(var8);
      if (var19 != null) {
         SeedGenCore.LOGGER.info("SGVK D0061 {}", var0.dimensionName());
      }

      CGhYUiugor.NpCoqGciQu var20 = CGhYUiugor.read(var0, var1);
      CBTUavzduv.active = null;
      CqJHARWxaT.NGpspIyknj var21 = CqJHARWxaT.read(
         var1,
         var1.m_62218_().m_207840_(),
         var0.seed(),
         var7,
         var6.f_64444_(),
         CnXxypmTFe.NkTivPtgyD.of(var1, var7, var6.f_64439_().f_64508_(), var0),
         var0.dimensionName()
      );
      CknBEFYads var22 = CknBEFYads.read(var8, var6, var0.seed());
      CizRAyIUoU var23 = CizRAyIUoU.fKbgBzcAhi ? CizRAyIUoU.read(var8) : null;
      long var24 = System.nanoTime();
      StringBuilder var26 = new StringBuilder();
      boolean var27 = var15 || var12 && var11.mRLGSPHFjS(var26::append);
      if (var12) {
         SeedGenCore.LOGGER
            .info(
               "SGVK D0062 {} {} {}",
               new Object[]{
                  var27 ? "are not vanilla, every column is searched for them" : "are vanilla, drawn from its island field",
                  var26,
                  (System.nanoTime() - var24) / 1000000L
               }
            );
      }

      CqoVAcPMwO var28 = null;
      if (var0.isOverworld() && !var15) {
         boolean var29 = var1.m_224341_().m_203565_(NoiseGeneratorSettings.f_64433_);
         long var30 = System.nanoTime();
         var28 = var29 ? var11.mMyHTQyvRI() : null;
         SeedGenCore.LOGGER
            .debug(
               "SGVK D0063 {} {} {}",
               new Object[]{
                  var29 ? "Amplified" : "not an Amplified",
                  CqoVAcPMwO.describe(var28),
                  var29 ? " (probed in " + (System.nanoTime() - var30) / 1000000L + " ms)" : ""
               }
            );
      }

      int var32 = var7 + var6.f_64439_().f_64508_();
      if (var12 && var0.level() != null) {
         var32 = Math.max(var32, var0.level().m_141937_() + var0.level().m_141928_());
      }

      COGRzFzblz var33 = new COGRzFzblz(
         var0.seed(),
         var8,
         var6,
         var1.m_62218_(),
         var7,
         var32,
         var12 || var15,
         var13,
         (Holder<Biome>)(var15
            ? (Holder)var1.m_62218_().m_207840_().iterator().next()
            : var0.registries().m_255025_(Registries.f_256952_).m_255043_(Biomes.f_48210_)),
         var15 ? CHPOmrGmcY.none() : CHPOmrGmcY.fromSeed(var0.seed()),
         miYvwGxoeK(var0.registries()),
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
      var33.fzuNHaljvB = mGUBhHFcQZ(var0);
      if (!var13 && !var12 && !var15 && !var27) {
         var33.fosKNedCbt = CNtpPwYxDV.of(CnXxypmTFe.NkTivPtgyD.of(var1, var7, var32 - var7, var0), () -> var33.samplers.get().mMxXzepnhU());
         if (var33.fosKNedCbt != null) {
            var33.fosKNedCbt.mzWHcPHyHF(var20);
         }
      }

      if (var13 || var12 || var15) {
         var33.fycSrwHOkg = CUsQkopXAk.mJiVwihcXt(CnXxypmTFe.NkTivPtgyD.of(var1, var7, var32 - var7, var0));
         if (var33.fycSrwHOkg != null) {
            var33.fycSrwHOkg.mQuanfydlD(var12);
            if (!var13 && fKjLfUsjOi) {
               var33.fycSrwHOkg.mClRRCFXdd(var20);
            }
         }
      }

      return var33;
   }

   private static boolean mYAMaVwDZm(CpPlackNGF var0, RandomState var1, NoiseGeneratorSettings var2) {
      if (!ffcXKAReVo) {
         SeedGenCore.LOGGER.info("SGVK D0064 {}", var0.dimensionName());
         return false;
      }

      long var3 = System.nanoTime();

      String var5;
      try {
         var5 = COrrWDvnAF.compiledMismatch(var1, var2);
      } catch (StackOverflowError | RuntimeException var8) {
         var5 = "the compiler failed: " + var8;
      }

      long var6 = (System.nanoTime() - var3) / 1000000L;
      if (var5 != null) {
         SeedGenCore.LOGGER.warn("SGVK D0065 {} {} {}", new Object[]{var0.dimensionName(), var5, var6});
         return false;
      } else {
         SeedGenCore.LOGGER.debug("SGVK D0066 {} {}", var0.dimensionName(), var6);
         return true;
      }
   }

   private boolean mNNRWHoMWD(CHGMGBDNqn var1, CqJHARWxaT.NGpspIyknj var2, int var3, int var4, int var5) {
      int var6 = CqJHARWxaT.reach();
      int var7 = var1.merLKrsbZO();

      for (int var8 = var3 - var6; var8 <= var3 + var5 + var6; var8 += 32) {
         for (int var9 = var4 - var6; var9 <= var4 + var5 + var6; var9 += 32) {
            if (var2.mOokVYXNCC(var1.mDcWuJDTvg(var8, var7, var9))) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean mXIzeuwgJV(ResourceKey<Level> var0, String var1) {
      if (WorldgenCompat.drawnAnyway(var0)) {
         SeedGenCore.LOGGER.info("SGVK D0067 {} {}", var0.m_135782_(), var1);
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

   public CGhYUiugor.NpCoqGciQu mbHZrmJmwd() {
      return this.fMGBIfwFnt;
   }

   public boolean mrCNSWfWXM() {
      return this.fZIzmkkXaD;
   }

   public void mjBTvqcDzU(int var1, int var2) {
      if (this.faWfmFOcZe != null) {
         this.faWfmFOcZe.mmlQiWuySv(var1, var2);
      }
   }

   public CqJHARWxaT.NGpspIyknj mmYxwFIBXp() {
      return this.faWfmFOcZe;
   }

   public CHGMGBDNqn mAcsIPtmRR() {
      return this.samplers.get();
   }

   public boolean mKupEmpkPU(int var1, int var2, int[] var3) {
      if (this.faWfmFOcZe != null && var3.length >= 1024 && !this.fWQLZTgOqk) {
         int var4 = this.flnLXQwYRK.getAndIncrement();
         if (var4 < 4) {
            CHGMGBDNqn var5 = this.samplers.get();
            byte var6 = 0;

            for (int var7 = 0; var7 < 1024; var7++) {
               var6 += var5.mLcUiNhgwD(var1 + (var7 & 31), var2 + (var7 >> 5), CdxjPhsaIm.STANDARD, 1) == var3[var7] ? 1 : 0;
            }

            SeedGenCore.LOGGER.info("SGVK D0068 {} {} {}", new Object[]{var1, var2, Integer.valueOf(var6)});
            if (var6 < 1014) {
               this.fWQLZTgOqk = true;
               return false;
            }
         }

         this.faWfmFOcZe.mXvyplFYAp().fYmtdZYHHY.mCjTjJrKdV(var1 >> 5, var2 >> 5, var3);
         return true;
      } else {
         return false;
      }
   }

   public boolean mnfzUYtyiG(int var1, int var2) {
      return this.faWfmFOcZe != null && this.faWfmFOcZe.mXvyplFYAp().fYmtdZYHHY.mZWvkNfYuz(var1, var2);
   }

   public boolean mJXUolpPOJ() {
      return this.fyXgVQeKjA;
   }

   public boolean mckNorYpiT(int var1) {
      if (!this.fyXgVQeKjA) {
         return false;
      }

      CHGMGBDNqn var2 = this.samplers.get();
      return !var2.layered() || var2.mrBFEeVBpT(var1);
   }

   public boolean mwxPouRLFG() {
      return this.fyXgVQeKjA && this.samplers.get().layered();
   }

   public int mSxWSHSKFZ(int var1) {
      return this.samplers.get().mcNrwYTpRI(var1);
   }

   public boolean myupLjEYBB(int var1, int var2, int var3, int var4, CdsZevemoJ var5, COGRzFzblz.NZKBScwbjs var6) {
      return this.mJQKBNuDKC(var1, var2, var3, var4, var5, var6, null, null);
   }

   public boolean mynilXOGQz(int var1, int var2, int var3, int var4, CdsZevemoJ var5, COGRzFzblz.NZKBScwbjs var6, int[] var7) {
      return this.mJQKBNuDKC(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public boolean mJQKBNuDKC(int var1, int var2, int var3, int var4, CdsZevemoJ var5, COGRzFzblz.NZKBScwbjs var6, int[] var7, Holder<Biome>[] var8) {
      if (((var1 | var2 | var3) & 15) != 0) {
         throw new IllegalArgumentException("A tile must cover whole chunks, not " + var3 + " blocks from " + var1 + ", " + var2);
      }

      if (var4 >= 1 && var4 <= 1048576 && Integer.bitCount(var4) == 1) {
         CHGMGBDNqn var9 = this.samplers.get();
         CQQxfzzEEG.source(var9.mqzTgLexDV());
         CbtZMaEVcB var10 = this.columns.get();
         final CmjykoJkRL var11 = this.fALfIMoTvQ.get();
         int[] var12 = this.fjuItdvOLL.get();
         if (var5.structures() && var4 <= 8) {
            var11.mTLGJTqBCU(var1 - fhWYzkNlsM, var2 - fhWYzkNlsM, var3 + 2 * fhWYzkNlsM);
         } else {
            var11.clear();
         }

         if (this.fgNKDbrMTb) {
            CNzQkLqsas.NpEShBJgWH var45 = this.fRSfUGINGD.get();
            CuetswdCsq.NnMFeZtoGm var48 = this.fADlSAraJD.get();
            CmfFTMUhwA var50 = this.fvzkkcRLvu.get();
            COKWTYabJP var52 = this.fzKJPHjXqE != null && (this.foEttGqgFZ || this.mfTNJZajNm()) ? this.fzKJPHjXqE.get() : null;
            CNzQkLqsas.NNVVvFcSrn var55 = this.fjOmAXDQGW.get();
            var55.blocks = var0 -> var0;
            var55.fozcvYSjQn = this.fcpppASJZn;
            CuetswdCsq.NKXuvTyflm var58 = this.ffdYsDdMiy.get();
            CUsQkopXAk var60 = this.fycSrwHOkg != null && var5.trees() && var4 <= CMbyHNvHHS.fhLGOhasTD && CMbyHNvHHS.mArvlaEUxA(var4) != 0
               ? this.fycSrwHOkg
               : null;
            CUsQkopXAk var62 = var60 == null && this.fycSrwHOkg != null && var5.trees() ? this.fycSrwHOkg : null;
            if (var62 != null) {
               var62.mYEvjHSXdJ(var1, var2, var3, var4);
            }

            try {
               CUsQkopXAk.NODGpugBrO var63 = var62 == null ? null : var62.mCQXKeVUNv(var9, this::mmYEsflAfi, var1, var2, var3, var4, (var3x, var4x) -> {
                  if (var52 == null) {
                     return this.fGDhfMyCCA[CZfuCumhhg.at(var9, var3x, var4x).ordinal()].biome();
                  }

                  Holder var5x = var52.miHHTPxtvS(var3x, var4x);
                  CZfuCumhhg var6x = CdgybSMueM.ruleFor(var5x) == null ? CZfuCumhhg.of(var5x) : null;
                  return var6x != null ? this.fGDhfMyCCA[var6x.ordinal()].biome() : this.mvOGrqUkwS(var5x).biome();
               }, var6::wantsChunk);
               mszJpQdQBU(
                  var1,
                  var2,
                  var3,
                  var4,
                  var10,
                  var6,
                  (var16x, var17x) -> {
                     CNzQkLqsas.NNVVvFcSrn var18x = null;
                     CuetswdCsq.NKXuvTyflm var19x = null;
                     CZfuCumhhg var20x;
                     CNzQkLqsas.NQgwHhvPnw var21x;
                     if (var52 == null) {
                        var20x = CZfuCumhhg.at(var9, var16x, var17x);
                        var21x = this.fGDhfMyCCA[var20x.ordinal()];
                        CdgybSMueM.NRiCKSPyGn var22x = var21x.biome() == null ? null : CdgybSMueM.compiledRuleFor(var21x.biome());
                        if (var22x != null) {
                           var55.fQcmduIphm = var22x;
                           var55.fTVfVbUiBz = var21x.biome();
                           var18x = var55;
                        }
                     } else {
                        Holder var25x = var52.miHHTPxtvS(var16x, var17x);
                        CdgybSMueM.NRiCKSPyGn var23x = CdgybSMueM.ruleFor(var25x);
                        var20x = var23x == null ? CZfuCumhhg.of(var25x) : null;
                        if (var20x != null) {
                           var21x = this.fGDhfMyCCA[var20x.ordinal()];
                        } else {
                           var21x = this.mvOGrqUkwS(var25x);
                           var19x = var58;
                           if (var23x != null) {
                              var55.fQcmduIphm = var23x;
                              var55.fTVfVbUiBz = var25x;
                              var18x = var55;
                           }
                        }
                     }

                     CMlVTAbKUC.NhSOjnmmxT var26x = var11.msTFWNmkuU() ? null : var11.mBUQVjsNJy(var16x, var17x, () -> {
                        int var5xx = CNzQkLqsas.mqEvaaEcIJ(var9, var45, var16x, var17x, this.minY, this.maxY);
                        return var5xx == Integer.MIN_VALUE ? Integer.MIN_VALUE : var5xx - this.minY;
                     }, var12);
                     if (var60 != null) {
                        BlockState[] var28x = this.frAATdmSBY.get();
                        if (var28x == null || var28x.length != var60.height()) {
                           this.frAATdmSBY.set(var28x = new BlockState[var60.height()]);
                        }

                        var60.mRfLgzfDzP(var9, this::mmYEsflAfi, var16x, var17x, var28x);
                        byte[] var24x = CUsQkopXAk.LIGHT ? var60.mrTVDhHzzl(var9, this::mmYEsflAfi, var16x >> 4, var17x >> 4) : null;
                        CNzQkLqsas.mfDPAITyvq(
                           var10,
                           var28x,
                           this.minY,
                           this.maxY,
                           var21x.biome(),
                           this.air,
                           this.fqdlfugANc,
                           var26x,
                           var26x == null ? 0 : var12[0] + this.minY,
                           var24x,
                           (var16x & 15 | (var17x & 15) << 4) * var60.height()
                        );
                     } else if (var62 == null) {
                        CNzQkLqsas.mGCYmwOfFy(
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
                           this.fqdlfugANc,
                           this.fEsbipDsfR,
                           this.fTBhvwVsfM,
                           this.fLvUpEfABg,
                           this.fhHebetOQY,
                           var18x,
                           var19x,
                           var26x,
                           var26x == null ? 0 : var12[0] + this.minY
                        );
                     } else {
                        BlockState[] var27x = this.frAATdmSBY.get();
                        if (var27x == null || var27x.length != var62.height()) {
                           this.frAATdmSBY.set(var27x = new BlockState[var62.height()]);
                        }

                        if (var63 != null) {
                           var63.mUNPuZrCMb(var16x, var17x, var27x);
                           CNzQkLqsas.mfDPAITyvq(
                              var10,
                              var27x,
                              this.minY,
                              this.maxY,
                              var21x.biome(),
                              this.air,
                              this.fqdlfugANc,
                              var26x,
                              var26x == null ? 0 : var12[0] + this.minY,
                              var63.mjagOIICxf(),
                              var63.offset(var16x, var17x)
                           );
                        } else {
                           var62.mgQfqVxKWy(var9, this::mmYEsflAfi, var16x, var17x, var21x.biome(), var4, var27x);
                           CNzQkLqsas.mzOWjgePdH(
                              var10, var27x, this.minY, this.maxY, var21x.biome(), this.air, this.fqdlfugANc, var26x, var26x == null ? 0 : var12[0] + this.minY
                           );
                        }
                     }
                  }
               );
            } finally {
               if (var62 != null) {
                  var62.mgrvRgFAOl();
               }
            }

            return true;
         } else if (this.fZIzmkkXaD) {
            CkLwDlMtwl.NzfELDLRPk var44 = this.fEQljGRcxN.get();
            CxhOUXETll var47 = this.fixRKAIAVy.get();
            CJXfFzCZTL var49 = this.fbNIlXtawL == null ? null : this.fbNIlXtawL.get();
            CUsQkopXAk var51 = this.fycSrwHOkg != null
                  && var5.trees()
                  && (fhRVePAluC || !this.fxLzQZEUFf)
                  && var4 <= CMbyHNvHHS.fhLGOhasTD
                  && CMbyHNvHHS.mArvlaEUxA(var4) != 0
               ? this.fycSrwHOkg
               : null;
            CUsQkopXAk var54 = var51 != null || this.fycSrwHOkg == null || !var5.trees() || !fhRVePAluC && this.fxLzQZEUFf ? null : this.fycSrwHOkg;
            if (var49 != null) {
               var49.mVcgdAhycL(var1, var2, var3, var4);
               if (var49.empty() && var11.msTFWNmkuU() && var51 == null && (var54 == null || !var54.mOjSJaCxGe(var9, this::muKTlayywX, var1, var2, var3, var4))
                  )
                {
                  return false;
               }
            }

            CUsQkopXAk var57 = var54 != null && mtvgJQlYMp(var1, var2, var3) ? var54 : null;
            if (var51 != null
               || var57 != null
               || !var11.msTFWNmkuU()
               || !CufxhISZKH.mUWzNGtEyD(var9, this.seed, var1, var2, var3, var4, this.fNdNYIfLWQ, var47, var5.structures(), this.fxLzQZEUFf)
               || var54 != null && var54.mOjSJaCxGe(var9, this::muKTlayywX, var1, var2, var3, var4)) {
               COKWTYabJP var59 = this.fzKJPHjXqE != null && (this.foEttGqgFZ || this.mfTNJZajNm()) ? this.fzKJPHjXqE.get() : null;
               CufxhISZKH.NdYHuZihcE var61 = this.fGISiFSvHV.get();
               if (var54 != null) {
                  var54.mYEvjHSXdJ(var1, var2, var3, var4);
               }

               try {
                  mszJpQdQBU(
                     var1,
                     var2,
                     var3,
                     var4,
                     var10,
                     var6,
                     (var15x, var16x) -> {
                        Holder var17x = this.fFrhvkxfyT;
                        Holder var18x = null;
                        CufxhISZKH.NdYHuZihcE var19x = null;
                        if (var59 != null && (this.fxLzQZEUFf || var9.mMonSiLvOc(var15x, var16x) > -0.84365)) {
                           Holder var20x = var59.miHHTPxtvS(var15x, var16x);
                           var17x = var20x;
                           var18x = var59.mhTyujPDOx() ? var20x : null;
                           if (CdgybSMueM.covers(var20x) || CrTqrOLcrt.covers(var20x)) {
                              var61.biome = var20x;
                              var61.rule = CdgybSMueM.ruleFor(var20x);
                              var19x = var61;
                           }
                        }

                        CUsQkopXAk var23x = var51 != null ? var51 : (var57 != null && Math.abs(var15x) <= 64 && Math.abs(var16x) <= 64 ? var57 : null);
                        CMlVTAbKUC.NhSOjnmmxT var21x = !var11.msTFWNmkuU() && (var23x == null || !var23x.mxAHdxLgJy())
                           ? var11.mBUQVjsNJy(var15x, var16x, () -> {
                              int var5xx = var49 != null ? var49.surface(var15x, var16x) : var9.mlGqtPQjGx(var15x, var16x);
                              return var5xx < this.minY ? Integer.MIN_VALUE : var5xx - this.minY;
                           }, var12)
                           : null;
                        if (var23x != null) {
                           BlockState[] var25x = this.frAATdmSBY.get();
                           if (var25x == null || var25x.length != var23x.height()) {
                              this.frAATdmSBY.set(var25x = new BlockState[var23x.height()]);
                           }

                           var23x.mRfLgzfDzP(var9, this::muKTlayywX, var15x, var16x, var25x);
                           CNzQkLqsas.mgldAUlKDi(
                              var10, var25x, this.minY, this.maxY, var17x, this.air, null, var21x, var21x == null ? 0 : var12[0] + this.minY, true
                           );
                        } else if (var54 == null) {
                           CMlVTAbKUC.NhSOjnmmxT var24x = this.mOkGzYaIta(var9, var15x, var16x, var4, var5);
                           CufxhISZKH.mihmmLvTUb(
                              var10,
                              var9,
                              this.seed,
                              var15x,
                              var16x,
                              this.minY,
                              this.maxY,
                              this.fFqujlATaK,
                              this.fZhSlopOLY,
                              this.air,
                              var17x,
                              this.fNdNYIfLWQ,
                              var44,
                              var0 -> var0,
                              var5,
                              var47,
                              var19x,
                              this.fxLzQZEUFf,
                              var21x,
                              var21x == null ? 0 : var12[0] + this.minY,
                              var24x,
                              var49
                           );
                        } else {
                           BlockState[] var22x = this.frAATdmSBY.get();
                           if (var22x == null || var22x.length != var54.height()) {
                              this.frAATdmSBY.set(var22x = new BlockState[var54.height()]);
                           }

                           var54.mgQfqVxKWy(var9, this::muKTlayywX, var15x, var16x, var18x, var4, var22x);
                           CNzQkLqsas.mgldAUlKDi(
                              var10, var22x, this.minY, this.maxY, var17x, this.air, null, var21x, var21x == null ? 0 : var12[0] + this.minY, true
                           );
                        }
                     }
                  );
               } finally {
                  if (var54 != null) {
                     var54.mgrvRgFAOl();
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            CUsQkopXAk var13 = !var5.exactChunks() || var4 != 1 || this.fosKNedCbt == null || !faHJXfxJqc && var9.layered() ? null : this.fosKNedCbt;
            if (var13 != null) {
               boolean[] var14 = flGYiuRCkZ.get();
               var14[1] = true;
               var14[2] |= !var14[0];
            }

            CUsQkopXAk var46 = var13 != null && ((boolean[])flGYiuRCkZ.get())[0] ? var13 : null;
            if (var46 != null) {
               mszJpQdQBU(
                  var1,
                  var2,
                  var3,
                  var4,
                  var10,
                  var6,
                  (var6x, var7x) -> {
                     BlockState[] var8x = this.frAATdmSBY.get();
                     if (var8x == null || var8x.length != var46.height()) {
                        this.frAATdmSBY.set(var8x = new BlockState[var46.height()]);
                     }

                     var46.mRfLgzfDzP(var9, fxeZTtrTag, var6x, var7x, var8x);
                     byte[] var9x = var46.mrTVDhHzzl(var9, fxeZTtrTag, var6x >> 4, var7x >> 4);
                     int var10x = CNtpPwYxDV.groundTop(var8x);
                     BlockState[] var11x = var8x;
                     CMlVTAbKUC.NhSOjnmmxT var12x = !var11.msTFWNmkuU() && !var46.mxAHdxLgJy()
                        ? var11.mBUQVjsNJy(var6x, var7x, () -> var46.mXIiTWcNux(var9, fxeZTtrTag, var6x, var7x), var12)
                        : null;
                     Holder var13x = var46.mNhPPvrzgv(var9, fxeZTtrTag, var6x, var10x == Integer.MIN_VALUE ? var9.merLKrsbZO() : this.minY + var10x - 1, var7x);
                     CNtpPwYxDV.emit(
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
               && fHSLYXQHWk
               && var4 == 1
               && var3 == 32
               && this.fyXgVQeKjA
               && !var9.layered()
               && this.faWfmFOcZe != null
               && !this.mnfzUYtyiG(var1 >> 5, var2 >> 5)) {
               int[] var17 = new int[1024];

               for (int var18 = 0; var18 < 1024; var18++) {
                  var17[var18] = var9.mLcUiNhgwD(var1 + (var18 & 31), var2 + (var18 >> 5), CdxjPhsaIm.STANDARD, 1);
               }

               if (CxosvhBbze.mbcEJWkHuE(1)) {
                  var16 = CxosvhBbze.mskKSqYJRV(1024);
                  CxosvhBbze.mQstNQcHaV(var9, var17, var1, var2, var3, 1, var16);
                  var15 = true;
               }

               this.faWfmFOcZe.mXvyplFYAp().fYmtdZYHHY.mCjTjJrKdV(var1 >> 5, var2 >> 5, var17);
               var7 = var17;
            }

            COOcuACjjM var53 = this.palettes.get();
            ChCnTdxhgr.NbSwRQLmwp var56 = this.foIdHAlOPD.get();
            CUeVQfeNpv var19 = this.fNtTBAUJVy.get();
            CdgybSMueM.NaOkNTrUGR var20 = this.fUWZBHEHgu.get();
            MutableBlockPos var21 = this.fjaXgBTTtb.get();
            int[] var22 = this.fphQfsDEWL.get();
            int var23 = CMbyHNvHHS.mArvlaEUxA(var4);
            CqJHARWxaT.NXtdLlbBLU var24 = this.faWfmFOcZe != null && var5.trees() && var23 != 0 && this.mNNRWHoMWD(var9, this.faWfmFOcZe, var1, var2, var3)
               ? this.faWfmFOcZe.mqeKmFvrMl(var9, var1, var2, var3, var23 == 1)
               : null;
            boolean var25 = this.faWfmFOcZe != null && this.faWfmFOcZe.mXMOndsuPQ() && var5.foliage() && var23 == 2 && var4 <= CMbyHNvHHS.fhLGOhasTD;
            Long2ObjectOpenHashMap var26 = var25 ? new Long2ObjectOpenHashMap() : null;
            CMbyHNvHHS.EXACT.set(var25 ? this.faWfmFOcZe.mDbVrIoZYC(var9, var1, var2, var3, var26) : null);
            CMbyHNvHHS.fsDSlYuAUX.set(var26);
            if (var5.trees() && var4 < var9.mjvhxoIOdo()) {
               var19.canopies().mxnKvxtleG(var1, var2, var3);
            } else {
               var19.canopies().mBrkMDsCYR();
            }

            int[] var27 = var7 != null && this.mckNorYpiT(var4) ? var7 : null;
            boolean var28 = this.fHJmqYgZxJ != Integer.MAX_VALUE
               && Math.max(Math.max(Math.abs((long)var1), Math.abs((long)var1 + var3)), Math.max(Math.abs((long)var2), Math.abs((long)var2 + var3)))
                  >= this.fHJmqYgZxJ;
            CJXfFzCZTL var29 = var28 ? this.fsnyopyuHp.get() : null;
            if (var29 != null) {
               var29.mVcgdAhycL(var1, var2, var3, var4);
            }

            int[] var30 = var27;
            if (CxosvhBbze.mbcEJWkHuE(var4) && !var9.layered() && var29 == null) {
               if (var30 == null) {
                  var30 = CxosvhBbze.mCgwCgfTQC(var9, var1, var2, var3, var4);
                  var16 = CxosvhBbze.mskKSqYJRV(var30.length);
                  CxosvhBbze.mQstNQcHaV(var9, var30, var1, var2, var3, var4, var16);
               } else if (!var15) {
                  var30 = (int[])var30.clone();
                  var16 = CxosvhBbze.mskKSqYJRV(var30.length);
                  CxosvhBbze.mQstNQcHaV(var9, var30, var1, var2, var3, var4, var16);
               }
            }

            int[] var31 = var30;
            int[] var32 = var16;
            boolean var33 = this.mfTNJZajNm();
            CstKRkaymB.NHFAixNgeo var34 = var11.msTFWNmkuU() ? null : new CstKRkaymB.NHFAixNgeo() {
               @Override
               public CMlVTAbKUC.NhSOjnmmxT at(int var1, int var2x, int var3x, int[] var4x) {
                  return var11.mBUQVjsNJy(var1, var2x, () -> var3, var4x);
               }

               @Override
               public void lights(int var1, int var2x, int var3x, IntBinaryOperator var4x, CmjykoJkRL.NrZMzqZlXA var5x) {
                  var11.mIYncPYSRz(var1, var2x, var3x, var4x, var5x);
               }
            };
            int[] var35 = var9.layered() ? var27 : null;
            if (var35 != null) {
               var9.muTdxicaEb(var1, var2, var3, var4, var35);
            }

            int var36 = var3 / var4;
            CstKRkaymB var37 = CstKRkaymB.ENABLED
               ? this.fwOmgQxXnK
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
                           : var9.mLcUiNhgwD(var8x, var9x, CdxjPhsaIm.STANDARD, var4);
                        return Math.min(this.maxY, var12x + 1) - this.minY;
                     }
                  )
               : null;
            mszJpQdQBU(
               var1,
               var2,
               var3,
               var4,
               var10,
               var37 == null ? var6 : var37,
               (var23x, var24x) -> {
                  if (var29 != null && Math.max(Math.abs(var23x), Math.abs(var24x)) >= this.fHJmqYgZxJ) {
                     this.fmSVXUsbzV.mTVaILuzSD(var10, var9, var53, var29, var22, var23x, var24x);
                  } else {
                     this.fmSVXUsbzV
                        .mOLIexzwrC(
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
                           this.mOkGzYaIta(var9, var23x, var24x, var4, var5),
                           var21,
                           var22,
                           var24,
                           this.fzZfGDKGoS,
                           this.ftdgBCbgTv.get(),
                           this.fVHwhdgkmK.get(),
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

            CMbyHNvHHS.EXACT.set(null);
            CMbyHNvHHS.fsDSlYuAUX.set(null);
            return true;
         }
      } else {
         throw new IllegalArgumentException("Stride must be a power of two up to 1048576, not " + var4);
      }
   }

   private CMlVTAbKUC.NhSOjnmmxT mOkGzYaIta(CHGMGBDNqn var1, int var2, int var3, int var4, CdsZevemoJ var5) {
      if (this.fsvhAYCYMY != null && var5.trees() && var4 <= fmGRsshUwZ) {
         CMlVTAbKUC var6 = this.fsvhAYCYMY.mPSezJpPZs(var1, var2 >> 4, var3 >> 4, var4 > 2);
         return var6 == null ? null : var6.mPizuLrstE(0, var2 & 15, var3 & 15);
      } else {
         return null;
      }
   }

   private static void mszJpQdQBU(int var0, int var1, int var2, int var3, CbtZMaEVcB var4, COGRzFzblz.NZKBScwbjs var5, COGRzFzblz.NQvCBuqVnl var6) {
      if (var3 > 16) {
         mfMXCejODh(var0, var1, var2, var3, var4, var5, var6);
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

   private static void mfMXCejODh(int var0, int var1, int var2, int var3, CbtZMaEVcB var4, COGRzFzblz.NZKBScwbjs var5, COGRzFzblz.NQvCBuqVnl var6) {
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

   private static CNzQkLqsas.NQgwHhvPnw[] mytkygeRug(Map<CZfuCumhhg, Holder<Biome>> var0) {
      BlockState var1 = Blocks.f_50134_.m_49966_();
      BlockState var2 = Blocks.f_50136_.m_49966_();
      BlockState var3 = Blocks.f_50137_.m_49966_();
      BlockState var4 = Blocks.f_50730_.m_49966_();
      BlockState var5 = Blocks.f_50699_.m_49966_();
      BlockState var6 = Blocks.f_50690_.m_49966_();
      CNzQkLqsas.NQgwHhvPnw[] var7 = new CNzQkLqsas.NQgwHhvPnw[CZfuCumhhg.values().length];
      var7[CZfuCumhhg.WASTES.ordinal()] = new CNzQkLqsas.NQgwHhvPnw(var1, var1, var1, (Holder<Biome>)var0.get(CZfuCumhhg.WASTES));
      var7[CZfuCumhhg.SOUL_SAND_VALLEY.ordinal()] = new CNzQkLqsas.NQgwHhvPnw(var2, var2, var1, (Holder<Biome>)var0.get(CZfuCumhhg.SOUL_SAND_VALLEY));
      var7[CZfuCumhhg.CRIMSON_FOREST.ordinal()] = new CNzQkLqsas.NQgwHhvPnw(var5, var1, var1, (Holder<Biome>)var0.get(CZfuCumhhg.CRIMSON_FOREST));
      var7[CZfuCumhhg.WARPED_FOREST.ordinal()] = new CNzQkLqsas.NQgwHhvPnw(var6, var1, var1, (Holder<Biome>)var0.get(CZfuCumhhg.WARPED_FOREST));
      var7[CZfuCumhhg.BASALT_DELTAS.ordinal()] = new CNzQkLqsas.NQgwHhvPnw(var3, var3, var4, (Holder<Biome>)var0.get(CZfuCumhhg.BASALT_DELTAS));
      return var7;
   }

   private static Map<CZfuCumhhg, Holder<Biome>> miYvwGxoeK(RegistryAccess var0) {
      Registry var1 = var0.m_175515_(Registries.f_256952_);
      EnumMap var2 = new EnumMap<>(CZfuCumhhg.class);
      var2.put(CZfuCumhhg.WASTES, var1.m_246971_(Biomes.f_48209_));
      var2.put(CZfuCumhhg.SOUL_SAND_VALLEY, var1.m_246971_(Biomes.f_48199_));
      var2.put(CZfuCumhhg.CRIMSON_FOREST, var1.m_246971_(Biomes.f_48200_));
      var2.put(CZfuCumhhg.WARPED_FOREST, var1.m_246971_(Biomes.f_48201_));
      var2.put(CZfuCumhhg.BASALT_DELTAS, var1.m_246971_(Biomes.f_48175_));
      return var2;
   }

   @FunctionalInterface
   private interface NQvCBuqVnl {
      void build(int var1, int var2);
   }

   public interface NZKBScwbjs {
      boolean wantsChunk(int var1, int var2);

      void column(int var1, int var2, int var3, CbtZMaEVcB var4);

      void chunkFinished(int var1, int var2);
   }

   public interface NtytlcTOCk {
      boolean finish(int var1, int var2, int var3, int var4, int var5, boolean var6, Holder<Biome> var7, CbtZMaEVcB var8, BlockState var9, int var10);
   }
}
