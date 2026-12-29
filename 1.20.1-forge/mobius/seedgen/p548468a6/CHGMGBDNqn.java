package mobius.seedgen.p548468a6;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import mobius.seedgen.pc67daf3f.CQQxfzzEEG;
import mobius.seedgen.pc67daf3f.CufxhISZKH;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.SurfaceSystem;

public final class CHGMGBDNqn {
   private final CBQnDDEsxr frloVHFiCE;
   private final CBQnDDEsxr fpTkkeJBHC;
   private final COrrWDvnAF fedQHJeDOZ;
   private final int fuUvgavCih;
   private boolean fiCDrruHKk = true;
   private final CQQxfzzEEG.NQZDqlxlws fqMWoNwyIg = new CQQxfzzEEG.NQZDqlxlws() {
      private final long[] keys = new long[1024];
      private final int[] fGRzIXTKRv = new int[1024];

      {
         Arrays.fill(this.keys, Long.MIN_VALUE);
      }

      @Override
      public int topBlock(int var1, int var2) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         int var5 = (int)(var3 * -7046029254386353131L >>> 54);
         if (this.keys[var5] == var3) {
            return this.fGRzIXTKRv[var5];
         }

         int var6 = Math.max(CHGMGBDNqn.this.mLcUiNhgwD(var1, var2, CdxjPhsaIm.STANDARD, 1), CHGMGBDNqn.this.merLKrsbZO() - 1);
         this.keys[var5] = var3;
         this.fGRzIXTKRv[var5] = var6;
         return var6;
      }

      @Override
      public Holder<Biome> noiseBiome(int var1, int var2, int var3) {
         return CHGMGBDNqn.this.mDcWuJDTvg(var1, var2, var3);
      }

      @Override
      public int preliminarySurface(int var1, int var2) {
         CHGMGBDNqn.NXWowydEld var3 = CHGMGBDNqn.this.corners;
         boolean var4 = var3 != null && ((var1 | var2) & 3) == 0;
         if (var4) {
            int var5 = var3.get(var1, var2);
            if (var5 != Integer.MIN_VALUE) {
               return var5;
            }
         }

         int var6 = Mth.m_14107_(CHGMGBDNqn.this.frloVHFiCE.mhDySRwOAv(var1, var2));
         if (var4) {
            var3.mjKsQdzJYU(var1, var2, var6);
         }

         return var6;
      }
   };
   private final SurfaceSystem fgEGjirQRU;
   private CpMLfGkzEC fzZeILHGEe;
   private final BiomeSource ffTGbPjonH;
   private final Sampler fmixYwnvcZ;
   private final int fzjhVAMMuj;
   private final int minY;
   private final int maxY;
   private static final int fSCmqINPdi = 16384;
   private final int[] fmvawAdbqF = new int[16384];
   private final int[] fZRUqWApdL = new int[16384];
   private final int[] fXqHcvOPJj = new int[16384];
   private final Holder<Biome>[] biomes = new Holder[16384];
   private static final int fjFcGVAZfy = 24;
   private static final int fWtfZjFtWh = 384;
   private static final double fTqrMSfesV = 0.1;
   public static final double fJpWjCcvAE = -0.84375;
   private CHGMGBDNqn.NwJEMubsea fRGFgydezF;
   private static final boolean fiujPuumMF = !"false".equalsIgnoreCase(System.getProperty("seedgen.interpolateCoarse", "true"));
   private int fixdzPzYXu = Integer.MIN_VALUE;
   private boolean fIIxxKSUGW;
   private BiomeResolver fsaWHAGOnE;
   private Sampler fgtWymQdCk;
   private BooleanSupplier fTCDFYofYN;
   private boolean fWfqFNXQQz;
   private boolean fjourwpwrK;
   private final boolean fxugRHaNCA;
   private final CSRsTBQtmZ ftHkfjjhtt;
   private final CSRsTBQtmZ.NrHMDGBpgI faHzwdGQVs = new CSRsTBQtmZ.NrHMDGBpgI();
   private boolean fAPFbPQtol;
   private static final ThreadLocal<CHGMGBDNqn> READING = new ThreadLocal<>();
   private CHGMGBDNqn.NXWowydEld corners;
   private CHGMGBDNqn.NDbwEcPiyi fnCzTUPHzI;
   private int fUaaVlHZnk = Integer.MIN_VALUE;
   private int fnRgwaMCXI;
   private int fFDXXkAbHw;
   private int fJULbregZS;
   private long ffBMPINWjl;

   public Sampler mMxXzepnhU() {
      return this.fmixYwnvcZ;
   }

   private CHGMGBDNqn(COrrWDvnAF var1, BiomeSource var2, SurfaceSystem var3) {
      this.frloVHFiCE = CBQnDDEsxr.mXbpbXKSic(var1, CpzDFjjoRY.TERRAIN);
      this.fpTkkeJBHC = CBQnDDEsxr.mXbpbXKSic(var1, CpzDFjjoRY.FULL);
      this.fedQHJeDOZ = var1;
      this.fuUvgavCih = var1.cellWidth();
      this.fgEGjirQRU = var3;
      this.ffTGbPjonH = var2;
      this.fmixYwnvcZ = var1.climateSampler();
      this.fIIxxKSUGW = CmwzuFwvVe.mMaizqXZpn(var2, this.fmixYwnvcZ);
      this.fzjhVAMMuj = var1.seaLevel();
      this.minY = this.frloVHFiCE.minY();
      this.maxY = this.frloVHFiCE.maxY();
      this.fxugRHaNCA = var2 instanceof MultiNoiseBiomeSource && !"false".equals(System.getProperty("seedgen.biomeorder"));
      this.ftHkfjjhtt = this.fxugRHaNCA ? CSRsTBQtmZ.shared(var2) : null;
   }

   public static CHGMGBDNqn create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2) {
      return create(var0, var1, var2, null);
   }

   public static CHGMGBDNqn create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2, CqoVAcPMwO var3) {
      return create(var0, var1, var2, var3, true);
   }

   public static CHGMGBDNqn create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2, CqoVAcPMwO var3, boolean var4) {
      CHGMGBDNqn var5 = new CHGMGBDNqn(COrrWDvnAF.create(var0, var1, var4), var2, var0.m_224580_());
      var5.frloVHFiCE.mgjNcxFnNg(var3);
      var5.fzZeILHGEe = CpMLfGkzEC.mURKJdLSCb(var5.frloVHFiCE, var0, var1);
      var5.fixdzPzYXu = var1.m_158567_() && var5.fzZeILHGEe != null
         ? Integer.MIN_VALUE
         : var1.f_64444_() << 1 | (var1.f_64441_().m_60713_(Blocks.f_49991_) ? 1 : 0);
      return var5;
   }

   public boolean mRLGSPHFjS(Consumer<String> var1) {
      this.fiCDrruHKk = false;
      this.fedQHJeDOZ.setInterpolationEnabled(false);
      int var2 = Math.max(1, this.mqiBSlFhgi());
      int var3 = this.minY();
      int var4 = this.maxY() - 1;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;

      for (int var8 = 0; var8 < 24; var8++) {
         for (int var9 = 0; var9 < 24; var9++) {
            int var10 = (var8 - 12) * 384;
            int var11 = (var9 - 12) * 384;
            int var12 = 0;
            boolean var13 = false;
            int var14 = Integer.MIN_VALUE;

            for (int var15 = var3; var15 <= var4; var15 += var2) {
               boolean var16 = this.mwDwlsQVPm(var10, var15, var11);
               if (var16 && !var13) {
                  var12++;
               }

               if (var16) {
                  var14 = var15;
               }

               var13 = var16;
            }

            if (var12 != 0) {
               var5++;
               if (var12 > 1) {
                  var7++;
               }

               double var18 = this.mMonSiLvOc(var10, var11);
               if (var18 <= -0.84365 || var14 > CufxhISZKH.mwFbLXwsyM(var18)) {
                  var6++;
               }
            }
         }
      }

      boolean var17 = var5 > 0 && (var6 >= var5 * 0.1 || var7 >= var5 * 0.3);
      var1.accept(var5 + " of 576 columns hold terrain, " + var6 + " of them where vanillas island field says void, " + var7 + " in layers");
      return var17;
   }

   public boolean mfZQYcKLdi(Consumer<String> var1) {
      this.fiCDrruHKk = false;
      this.fedQHJeDOZ.setInterpolationEnabled(false);
      int var2 = Math.max(1, this.mqiBSlFhgi());
      int var3 = this.minY();
      int var4 = this.maxY() - 1;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 < 24; var7++) {
         for (int var8 = 0; var8 < 24; var8++) {
            int var9 = (var7 - 12) * 384;
            int var10 = (var8 - 12) * 384;
            int var11 = Integer.MAX_VALUE;

            for (int var12 = var3; var12 <= var4; var12 += var2) {
               if (this.mwDwlsQVPm(var9, var12, var10)) {
                  var11 = var12;
                  break;
               }
            }

            if (var11 == Integer.MAX_VALUE) {
               var6++;
               var5++;
            } else if (var11 > var3 + 16) {
               var5++;
            }
         }
      }

      var1.accept(var5 + " of 576 columns open underneath, " + var6 + " of them with no ground at all");
      return var5 >= 144;
   }

   public CqoVAcPMwO mMyHTQyvRI() {
      if (!this.fedQHJeDOZ.hasTerrainDensity()) {
         return null;
      }

      this.fiCDrruHKk = false;
      this.fedQHJeDOZ.setInterpolationEnabled(false);
      return CqoVAcPMwO.probe(this.frloVHFiCE);
   }

   public boolean layered() {
      return this.frloVHFiCE.layered();
   }

   public int mgFPHIiSdS(int var1, int var2, int var3, int[] var4) {
      return this.mgpAcwGyYh(var1, var2, var3, var4, Integer.MIN_VALUE);
   }

   public int mgpAcwGyYh(int var1, int var2, int var3, int[] var4, int var5) {
      this.mOXkejIuzr(var3);
      return this.frloVHFiCE.mGtAPMAzla(var1, var2, this.mcQlBqiNCM(var3), var4, var5);
   }

   public void muTdxicaEb(int var1, int var2, int var3, int var4, int[] var5) {
      if (this.fRGFgydezF != null && this.frloVHFiCE.layered() && this.mrBFEeVBpT(var4)) {
         int var6 = var3 / var4;

         for (int var7 = 0; var7 < var5.length && var7 < var6 * var6; var7++) {
            this.fRGFgydezF.mqGZQzorYO(var1 + var7 % var6 * var4, var2 + var7 / var6 * var4, var5[var7]);
         }
      }
   }

   public boolean mrBFEeVBpT(int var1) {
      return this.mcQlBqiNCM(var1) == this.frloVHFiCE.mibiSXibuJ();
   }

   public int mcNrwYTpRI(int var1) {
      return this.frloVHFiCE.mgVWQGRDqL(var1);
   }

   private int mcQlBqiNCM(int var1) {
      int var2 = this.frloVHFiCE.mibiSXibuJ();
      int var3 = Integer.highestOneBit(Math.max(1, var1)) / 2;
      return Math.max(var2, var3 / var2 * var2);
   }

   public int mLcUiNhgwD(int var1, int var2, CdxjPhsaIm var3, int var4) {
      this.mOXkejIuzr(var4);
      CBQnDDEsxr var5 = var3 == CdxjPhsaIm.EXACT ? this.fpTkkeJBHC : this.frloVHFiCE;
      if (var3 == CdxjPhsaIm.DRAFT) {
         return var5.mlsOTIIIlP(var1, var2);
      }

      if (var5.layered()) {
         int var10 = this.mcQlBqiNCM(var4);
         CHGMGBDNqn.NwJEMubsea var11 = var3 == CdxjPhsaIm.STANDARD && var10 == this.frloVHFiCE.mibiSXibuJ() ? this.fRGFgydezF : null;
         int var12 = var11 == null ? Integer.MIN_VALUE : var11.get(var1, var2);
         if (var12 != Integer.MIN_VALUE) {
            return var12;
         }

         int var9 = var5.mJorMXTOEe(var1, var2, var10);
         if (var11 != null) {
            var11.mqGZQzorYO(var1, var2, var9);
         }

         return var9;
      } else {
         CHGMGBDNqn.NwJEMubsea var6 = var3 == CdxjPhsaIm.STANDARD && fiujPuumMF ? this.fRGFgydezF : null;
         int var7 = var6 == null ? Integer.MIN_VALUE : var6.get(var1, var2);
         if (var7 != Integer.MIN_VALUE) {
            return var7;
         }

         var5.mXQyFwHqFQ(var3 == CdxjPhsaIm.EXACT);
         int var8 = var5.mNyEiduLkp(var1, var2, var4 > 4);
         if (var6 != null) {
            var6.mqGZQzorYO(var1, var2, var8);
         }

         return var8;
      }
   }

   public void mcfImUTIVx(CHGMGBDNqn.NwJEMubsea var1) {
      this.fRGFgydezF = var1;
   }

   private void mOXkejIuzr(int var1) {
      boolean var2 = fiujPuumMF || var1 < this.fuUvgavCih;
      if (var2 != this.fiCDrruHKk) {
         this.fiCDrruHKk = var2;
         this.fedQHJeDOZ.setInterpolationEnabled(var2);
      }
   }

   int mjyTATyUkh(int var1, int var2, int var3) {
      this.mOXkejIuzr(var3);
      return this.frloVHFiCE.mgGeBIhEWA(var1, var2);
   }

   CBQnDDEsxr mItFUOARsS() {
      return this.frloVHFiCE;
   }

   public int mTaQGrgmNQ(int var1, int var2) {
      return (int)Math.round(this.fgEGjirQRU.f_189907_.m_75380_(var1, 0.0, var2) * 4.0);
   }

   public BlockState mZkellusbk(int var1, int var2) {
      BlockState[] var3 = this.fgEGjirQRU.f_189906_;
      return var3[(var2 + var1 + var3.length) % var3.length];
   }

   public boolean mmIdEXqQOI() {
      return this.fedQHJeDOZ.hasTerrainDensity();
   }

   public boolean mmehxiUnMs() {
      return this.fedQHJeDOZ.uncutTerrainDensity() != null;
   }

   public int mdjBZvrDDd() {
      return this.fedQHJeDOZ.preliminaryCellHeight();
   }

   public int mmNZfbqWZD(int var1, int var2, int var3, int var4) {
      return this.frloVHFiCE.mRfGXOZYJU(var1, var2, var3, var4);
   }

   public boolean mhDFtWXtzZ(int var1, int var2, int var3) {
      return this.frloVHFiCE.meTrsaiZWR(var1, var2, var3);
   }

   public int mFaIjGdgCr(int var1, int var2, int var3, int var4) {
      return this.frloVHFiCE.mrREnUxbOO(var1, var2, var3, var4);
   }

   public int mBevLbYoNa(int var1, int var2) {
      this.mOXkejIuzr(1);
      return this.frloVHFiCE.mAHcNNJhAh(var1, var2);
   }

   public int mWZFzmHEwB() {
      return this.frloVHFiCE.mTsSZEJIFX();
   }

   public int muDqGaFEmM(int var1, int var2) {
      this.mOXkejIuzr(1);
      return this.fpTkkeJBHC.mbbDRBQaqq(var1, var2);
   }

   public int mixPJQCgBx(int var1, int var2) {
      return this.frloVHFiCE.mmJnQkrMwQ(var1, var2);
   }

   public int mzChUVUhiG(int var1, int var2, CdxjPhsaIm var3) {
      return switch (var3) {
         case DRAFT -> this.frloVHFiCE.mlsOTIIIlP(var1, var2);
         case STANDARD -> this.frloVHFiCE.mJRjLtyoda(var1, var2);
         case EXACT -> this.fpTkkeJBHC.mJRjLtyoda(var1, var2);
      };
   }

   public double mMonSiLvOc(int var1, int var2) {
      return this.fedQHJeDOZ.islandValueAt(var1, var2);
   }

   public int mlGqtPQjGx(int var1, int var2) {
      return this.fpTkkeJBHC.mtawQNtJtd(var1, var2);
   }

   public int meptyHuJlH(int var1, int var2, int var3) {
      return this.fpTkkeJBHC.mcgaYGvPfy(var1, var2, var3);
   }

   public int mazFSgYAPw(int var1, int var2, int var3) {
      return this.fpTkkeJBHC.mabIPkthZN(var1, var2, var3);
   }

   public double mWWAxZrkmV(int var1, int var2) {
      return this.fedQHJeDOZ.netherTemperature(var1, var2);
   }

   public double mzkzNMlhAM(int var1, int var2) {
      return this.fedQHJeDOZ.netherHumidity(var1, var2);
   }

   public double mlMXDOSGFX(int var1, int var2, int var3) {
      if (this.fiCDrruHKk) {
         this.fiCDrruHKk = false;
         this.fedQHJeDOZ.setInterpolationEnabled(false);
      }

      return this.fpTkkeJBHC.mASyURstZY(var1, var2, var3);
   }

   public boolean mwDwlsQVPm(int var1, int var2, int var3) {
      return this.fpTkkeJBHC.meTrsaiZWR(var1, var2, var3);
   }

   public boolean mtULRNzhVY(int var1, int var2, int var3) {
      return this.mhVdJUwfoF(var1, var2, var3) && !this.fpTkkeJBHC.meTrsaiZWR(var1, var2, var3);
   }

   public boolean mhVdJUwfoF(int var1, int var2, int var3) {
      this.mOXkejIuzr(1);
      return this.frloVHFiCE.mxBEuBaMvv(var1, var2, var3) || var2 < this.frloVHFiCE.mlsOTIIIlP(var1, var3) - 8;
   }

   public int mlyIzJPgkA(int var1, int var2, int var3, int var4, int var5, int var6, int[] var7) {
      boolean var8 = this.fiCDrruHKk;
      boolean var9 = var6 <= this.fuUvgavCih && (fiujPuumMF || var6 < this.fuUvgavCih);
      if (var9 != var8) {
         this.fiCDrruHKk = var9;
         this.fedQHJeDOZ.setInterpolationEnabled(var9);
      }

      try {
         return this.fpTkkeJBHC.mBhIwOdFDQ(var1, var2, var3, var4, var5, var7);
      } finally {
         if (var9 != var8) {
            this.fiCDrruHKk = var8;
            this.fedQHJeDOZ.setInterpolationEnabled(var8);
         }
      }
   }

   public boolean mDjcembuFI(int var1, int var2, int var3) {
      return this.fzZeILHGEe != null && this.fzZeILHGEe.musMryZRdt(var1, var2, var3);
   }

   public int mJtJnLOsBY(int var1, int var2, int var3) {
      return this.fzZeILHGEe != null ? this.fzZeILHGEe.mgNsFEAQOo(var1, var2, var3) : this.mAiBFOwVwF(var1, var2, var3);
   }

   public int mAiBFOwVwF(int var1, int var2, int var3) {
      if (this.fzZeILHGEe != null) {
         return this.fzZeILHGEe.mlsrTWdnhz(var1, var2, var3);
      } else {
         return this.fixdzPzYXu != Integer.MIN_VALUE && var2 < this.fixdzPzYXu >> 1 ? this.fixdzPzYXu : Integer.MIN_VALUE;
      }
   }

   public int mqiBSlFhgi() {
      return this.fpTkkeJBHC.mibiSXibuJ();
   }

   public int mjvhxoIOdo() {
      return this.fuUvgavCih;
   }

   public void mLqXUSyibb(BiomeResolver var1, Sampler var2, BooleanSupplier var3) {
      this.fsaWHAGOnE = var1;
      this.fgtWymQdCk = var2;
      this.fTCDFYofYN = var3;
      this.fIIxxKSUGW = this.fIIxxKSUGW && CmwzuFwvVe.mMaizqXZpn(this.ffTGbPjonH, var2);
   }

   private Holder<Biome> mYqqNiYJgM(int var1, int var2, int var3) {
      if (!this.fjourwpwrK) {
         try {
            return this.mGKOsRLYpV(this.fsaWHAGOnE, var1, var2, var3, this.fmixYwnvcZ);
         } catch (RuntimeException var5) {
            this.fjourwpwrK = true;
         }
      }

      return this.mGKOsRLYpV(this.fsaWHAGOnE, var1, var2, var3, this.fgtWymQdCk);
   }

   private Holder<Biome> mGKOsRLYpV(BiomeResolver var1, int var2, int var3, int var4, Sampler var5) {
      if (this.fxugRHaNCA && this.ftHkfjjhtt != null && var1 == this.ffTGbPjonH && var5 == this.fmixYwnvcZ) {
         Holder var6 = this.ftHkfjjhtt.unique(var5, var2, var3, var4, this.faHzwdGQVs);
         if (var6 != null) {
            return var6;
         }
      }

      if (this.fxugRHaNCA) {
         int var9 = var2 & 3;
         int var7 = var3 & 3;
         int var8 = var4 & 3;
         if (var8 > 0) {
            var1.m_203407_(var2, var3, var4 - 1, var5);
         } else if (var7 > 0) {
            var1.m_203407_(var2, var3 - 1, var4 + 3, var5);
         } else if (var9 > 0) {
            var1.m_203407_(var2 - 1, var3 + 3, var4 + 3, var5);
         } else if (var3 > this.minY >> 2) {
            var1.m_203407_(var2 + 3, var3 - 1, var4 + 3, var5);
         }
      }

      return var1.m_203407_(var2, var3, var4, var5);
   }

   public boolean mNqZrryAex() {
      return this.fsaWHAGOnE != null && (this.fAPFbPQtol || this.fTCDFYofYN.getAsBoolean());
   }

   public static int mFtIFTyYnB(int var0, int var1, boolean var2) {
      CHGMGBDNqn var3 = READING.get();
      if (var3 == null) {
         return Integer.MIN_VALUE;
      }

      int var4 = var3.mLcUiNhgwD(var0, var1, CdxjPhsaIm.STANDARD, 1);
      return (var2 ? Math.max(var4, var3.fzjhVAMMuj - 1) : var4) + 1;
   }

   private Holder<Biome> mxelbcgmGg(int var1, int var2, int var3) {
      CHGMGBDNqn var4 = READING.get();
      READING.set(this);

      try {
         return this.mGKOsRLYpV(this.ffTGbPjonH, var1, var2, var3, this.fmixYwnvcZ);
      } catch (RuntimeException var10) {
         if (this.fsaWHAGOnE == null) {
            throw var10;
         }

         this.fAPFbPQtol = true;
         return this.mYqqNiYJgM(var1, var2, var3);
      } finally {
         READING.set(var4);
      }
   }

   public void mJXJFTMRfm(CHGMGBDNqn.NXWowydEld var1) {
      this.corners = var1;
      this.frloVHFiCE.mDuOMTbgEh(var1);
      this.fpTkkeJBHC.mDuOMTbgEh(var1);
      if (this.fzZeILHGEe != null) {
         this.fzZeILHGEe.meQUkgUWBl(var1);
      }
   }

   public void mZVyszGusW(CHGMGBDNqn.NDbwEcPiyi var1) {
      this.fnCzTUPHzI = var1;
   }

   public Holder<Biome> mTNyUTnoWW(int var1, int var2, int var3) {
      return this.mNqZrryAex() ? this.mYqqNiYJgM(var1 >> 2, var2 >> 2, var3 >> 2) : this.mxelbcgmGg(var1 >> 2, var2 >> 2, var3 >> 2);
   }

   public Holder<Biome> mDcWuJDTvg(int var1, int var2, int var3) {
      boolean var4 = this.mNqZrryAex();
      if (var4 != this.fWfqFNXQQz) {
         Arrays.fill(this.biomes, null);
         this.fWfqFNXQQz = var4;
      }

      int var5;
      int var6;
      int var7;
      if (this.fIIxxKSUGW) {
         var5 = CmwzuFwvVe.mAkgibdpVv(var1);
         var6 = 0;
         var7 = CmwzuFwvVe.mAkgibdpVv(var3);
      } else {
         var5 = var1 >> 2;
         var6 = var2 >> 2;
         var7 = var3 >> 2;
      }

      int var8 = var5 & 63 | (var7 & 63) << 6 | (var6 & 3) << 12;
      Holder var9 = this.biomes[var8];
      if (var9 != null && this.fmvawAdbqF[var8] == var5 && this.fXqHcvOPJj[var8] == var7 && this.fZRUqWApdL[var8] == var6) {
         return var9;
      }

      CHGMGBDNqn.NDbwEcPiyi var10 = this.fnCzTUPHzI;
      Holder var11 = var10 == null ? null : var10.get(var5, var6, var7, var4);
      if (var11 == null) {
         var11 = var4 ? this.mYqqNiYJgM(var5, var6, var7) : this.mxelbcgmGg(var5, var6, var7);
         if (var10 != null) {
            var10.mAZGprjVFB(var5, var6, var7, var4, var11);
         }
      }

      this.fmvawAdbqF[var8] = var5;
      this.fZRUqWApdL[var8] = var6;
      this.fXqHcvOPJj[var8] = var7;
      this.biomes[var8] = var11;
      return var11;
   }

   public int mbDEzuYeNC(int var1, int var2) {
      int var3 = var1 & -16;
      int var4 = var2 & -16;
      return Mth.m_14107_(
         Mth.m_14012_(
            (var1 & 15) / 16.0F,
            (var2 & 15) / 16.0F,
            this.fqMWoNwyIg.preliminarySurface(var3, var4),
            this.fqMWoNwyIg.preliminarySurface(var3 + 16, var4),
            this.fqMWoNwyIg.preliminarySurface(var3, var4 + 16),
            this.fqMWoNwyIg.preliminarySurface(var3 + 16, var4 + 16)
         )
      );
   }

   public CQQxfzzEEG.NQZDqlxlws mqzTgLexDV() {
      return this.fqMWoNwyIg;
   }

   public int merLKrsbZO() {
      return this.fzjhVAMMuj;
   }

   public int mgXVSiwPNQ(int var1, int var2, int var3, Holder<Biome> var4) {
      long var5 = this.mDOghETDsN(var1, var2, var3, var4);
      return var5 == Long.MIN_VALUE ? this.fzjhVAMMuj : (int)var5;
   }

   public long mDOghETDsN(int var1, int var2, int var3, Holder<Biome> var4) {
      return this.mdaDNXQYMB(var1, var2, var3, var4, 1);
   }

   public long mdaDNXQYMB(int var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var1 == this.fUaaVlHZnk && var3 == this.fnRgwaMCXI && var2 == this.fFDXXkAbHw && var5 == this.fJULbregZS) {
         return this.ffBMPINWjl;
      }

      long var6 = this.mFBUPcGVSG(var1, var2, var3, var4) ? this.fzZeILHGEe.mboHzjGnje(var1, var2, var3, var5) : Long.MIN_VALUE;
      this.fUaaVlHZnk = var1;
      this.fnRgwaMCXI = var3;
      this.fFDXXkAbHw = var2;
      this.fJULbregZS = var5;
      this.ffBMPINWjl = var6;
      return var6;
   }

   long mivELHFNqz(int var1, int var2, int var3, int var4) {
      return this.fzZeILHGEe != null && var2 + 1 < this.fzjhVAMMuj && this.mhVdJUwfoF(var1, var2 + 1, var3)
         ? this.fzZeILHGEe.mboHzjGnje(var1, var2, var3, var4)
         : Long.MIN_VALUE;
   }

   public boolean mFBUPcGVSG(int var1, int var2, int var3, Holder<Biome> var4) {
      return this.fzZeILHGEe != null && var2 + 1 < this.fzjhVAMMuj && !var4.m_203656_(BiomeTags.f_207603_) && !var4.m_203656_(BiomeTags.f_207605_);
   }

   public boolean mBYcCtbICs(int var1, int var2, int var3) {
      return var2 + 1 < this.fzjhVAMMuj && this.mFBUPcGVSG(var1, var2, var3, this.mDcWuJDTvg(var1, Math.max(var2, this.fzjhVAMMuj), var3));
   }

   public int minY() {
      return this.minY;
   }

   public int maxY() {
      return this.maxY;
   }

   public static final class NDbwEcPiyi {
      private static final int flPHqTUcFm = 20;
      private static final long fGLBrRdjay = Long.MIN_VALUE;
      private static final long fIqjhpGzKv = 2251799813685247L;
      private static final int fAeXwkcOZy = 4095;
      private final AtomicLongArray fdjvpdsAKC = new AtomicLongArray(1048576);
      private final ConcurrentHashMap<Holder<Biome>, Integer> faAPGNjlQM = new ConcurrentHashMap<>();
      private volatile Holder<Biome>[] fFrYymrcMe = new Holder[0];

      private static int mGorViRWhu(int var0, int var1, int var2) {
         return var0 & 511 | (var2 & 511) << 9 | (var1 & 3) << 18;
      }

      private static long mcrraUpBLT(int var0, int var1, int var2, boolean var3) {
         return var0 >> 9 & 1048575L | (var2 >> 9 & 1048575L) << 20 | (var1 >> 2 & 1023L) << 40 | (var3 ? 1L : 0L) << 50;
      }

      Holder<Biome> get(int var1, int var2, int var3, boolean var4) {
         long var5 = this.fdjvpdsAKC.getOpaque(mGorViRWhu(var1, var2, var3));
         if ((var5 & Long.MIN_VALUE) != 0L && (var5 >>> 12 & 2251799813685247L) == mcrraUpBLT(var1, var2, var3, var4)) {
            Holder[] var7 = this.fFrYymrcMe;
            int var8 = (int)(var5 & 4095L);
            return var8 < var7.length ? var7[var8] : null;
         } else {
            return null;
         }
      }

      void mAZGprjVFB(int var1, int var2, int var3, boolean var4, Holder<Biome> var5) {
         int var6 = this.faAPGNjlQM.computeIfAbsent(var5, this::mdALwEuljG);
         if (var6 <= 4095) {
            this.fdjvpdsAKC.setOpaque(mGorViRWhu(var1, var2, var3), Long.MIN_VALUE | mcrraUpBLT(var1, var2, var3, var4) << 12 | var6);
         }
      }

      private synchronized int mdALwEuljG(Holder<Biome> var1) {
         Holder[] var2 = Arrays.copyOf(this.fFrYymrcMe, this.fFrYymrcMe.length + 1);
         var2[var2.length - 1] = var1;
         this.fFrYymrcMe = var2;
         return var2.length - 1;
      }
   }

   public static final class NXWowydEld {
      private static final int fiWIwbDKai = 10;
      private static final int fJxjUBKdao = 1023;
      private final AtomicLongArray fAIXHawVfE = new AtomicLongArray(1048576);
      private static final long fFFrRiOXIE = 274877906943L;

      int get(int var1, int var2) {
         int var3 = var1 >> 2;
         int var4 = var2 >> 2;
         long var5 = this.fAIXHawVfE.getPlain(mJYhIsNBYM(var3, var4));
         return var5 != 0L && (var5 >>> 12 & 274877906943L) == mDxXIMUysy(var3, var4) ? (int)(var5 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mjKsQdzJYU(int var1, int var2, int var3) {
         if (var3 >= -2048 && var3 < 2047) {
            int var4 = var1 >> 2;
            int var5 = var2 >> 2;
            this.fAIXHawVfE.setPlain(mJYhIsNBYM(var4, var5), 1125899906842624L | mDxXIMUysy(var4, var5) << 12 | var3 + 2048);
         }
      }

      private static long mDxXIMUysy(int var0, int var1) {
         return (var0 >> 10 & 524287L) << 19 | var1 >> 10 & 524287L;
      }

      private static int mJYhIsNBYM(int var0, int var1) {
         return var0 & 1023 | (var1 & 1023) << 10;
      }
   }

   public static final class NwJEMubsea {
      private static final int fIMkeiOaGi = 20;
      private final AtomicLongArray fZqDcNHRcJ = new AtomicLongArray(1048576);

      int get(int var1, int var2) {
         long var3 = moCrypzByQ(var1, var2);
         long var5 = this.fZqDcNHRcJ.getOpaque(mLOoWRsoPb(var3));
         return var5 != 0L && (var5 & -4096L) == var3 ? (int)(var5 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mqGZQzorYO(int var1, int var2, int var3) {
         if (var3 >= -2048 && var3 < 2047) {
            long var4 = moCrypzByQ(var1, var2);
            this.fZqDcNHRcJ.setOpaque(mLOoWRsoPb(var4), var4 | var3 + 2048);
         }
      }

      private static long moCrypzByQ(int var0, int var1) {
         return (var0 & 67108863L) << 38 | (var1 & 67108863L) << 12;
      }

      private static int mLOoWRsoPb(long var0) {
         return (int)(var0 * -7046029254386353131L >>> 44);
      }
   }
}
