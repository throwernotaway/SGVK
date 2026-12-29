package mobius.seedgen.p53590c83;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import mobius.seedgen.p3e22e553.CONoFhLJcr;
import mobius.seedgen.p3e22e553.CXjotEDUDh;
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
import net.minecraft.world.level.levelgen.material.MaterialSystem;

public final class CsHtdNXnNq {
   private final CwOqXcxNFZ fTESiZNnbr;
   private final CwOqXcxNFZ fXkMDRDNtq;
   private final CXzGRVAOwj fhBbUpHWUv;
   private final int fIBjiqYPAQ;
   private boolean fTEojHzjyc = true;
   private final CONoFhLJcr.NYyeqGOZKA ffGSFClurV = new CONoFhLJcr.NYyeqGOZKA() {
      private final long[] keys = new long[1024];
      private final int[] fmaWLlFGjL = new int[1024];

      {
         Arrays.fill(this.keys, Long.MIN_VALUE);
      }

      @Override
      public int topBlock(int var1, int var2) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         int var5 = (int)(var3 * -7046029254386353131L >>> 54);
         if (this.keys[var5] == var3) {
            return this.fmaWLlFGjL[var5];
         }

         int var6 = Math.max(CsHtdNXnNq.this.mYDNvUxeWR(var1, var2, CClxoHvmmM.STANDARD, 1), CsHtdNXnNq.this.mlJklhhruG() - 1);
         this.keys[var5] = var3;
         this.fmaWLlFGjL[var5] = var6;
         return var6;
      }

      @Override
      public Holder<Biome> noiseBiome(int var1, int var2, int var3) {
         return CsHtdNXnNq.this.mcTLXXrWRF(var1, var2, var3);
      }

      @Override
      public int preliminarySurface(int var1, int var2) {
         CsHtdNXnNq.NOyIaostFi var3 = CsHtdNXnNq.this.fXDHWdVhqy;
         boolean var4 = var3 != null && ((var1 | var2) & 3) == 0;
         if (var4) {
            int var5 = var3.get(var1, var2);
            if (var5 != Integer.MIN_VALUE) {
               return var5;
            }
         }

         int var6 = Mth.floor(CsHtdNXnNq.this.fTESiZNnbr.mizEFnHQJs(var1, var2));
         if (var4) {
            var3.mrtReItliI(var1, var2, var6);
         }

         return var6;
      }
   };
   private final MaterialSystem surfaceSystem;
   private CeFCOOhZuA fRbtnBmiif;
   private final BiomeSource ftBjTrxioX;
   private final Sampler fQKOQvPUhf;
   private final int fINTWfxVlZ;
   private final int minY;
   private final int maxY;
   private static final int fwtoVWEQoq = 16384;
   private final int[] fzxZvCmWzK = new int[16384];
   private final int[] fxZFwrxYUE = new int[16384];
   private final int[] fQJDGHYEYw = new int[16384];
   private final Holder<Biome>[] biomes = new Holder[16384];
   private static final int fZybsoPqhp = 24;
   private static final int fouPOHUrZk = 384;
   private static final double fpHhnoyUTb = 0.1;
   public static final double fkJeUCtXpF = -0.84375;
   private CsHtdNXnNq.NkCfLiPZEC fiuSVAylKd;
   private static final boolean fGjFJDLOBP = !"false".equalsIgnoreCase(System.getProperty("seedgen.interpolateCoarse", "true"));
   private int fCjmiDaROn = Integer.MIN_VALUE;
   private boolean fWaQtUJMed;
   private BiomeResolver fHIVHsLKeN;
   private BiomeResolver fqkZjcRIKC;
   private final BiomeResolver fNwRkqWVuH;
   private BooleanSupplier fjDmhmqkxw;
   private boolean fvdFTTCYcZ;
   private boolean firLdUPraz;
   private final boolean fBxLXWoDoW;
   private final CRBiqxhaSZ fucoYMWEgJ;
   private final CRBiqxhaSZ.NugDiDuWcX fZSOvQXMZy = new CRBiqxhaSZ.NugDiDuWcX();
   private boolean fiCKxnGVEO;
   private static final ThreadLocal<CsHtdNXnNq> READING = new ThreadLocal<>();
   private CsHtdNXnNq.NOyIaostFi fXDHWdVhqy;
   private CsHtdNXnNq.NpgyacvMkx fFIzTsxYUP;
   private int feoHSnVzhr = Integer.MIN_VALUE;
   private int fTSERhlIZS;
   private int flGoLreMUo;
   private int ffyCxiAoIN;
   private long fYjoihWGPq;

   public Sampler mNJseQyqtD() {
      return this.fQKOQvPUhf;
   }

   private CsHtdNXnNq(CXzGRVAOwj var1, BiomeSource var2, MaterialSystem var3) {
      this.fTESiZNnbr = CwOqXcxNFZ.mHwluvrkNw(var1, CjulYTRZIG.TERRAIN);
      this.fXkMDRDNtq = CwOqXcxNFZ.mHwluvrkNw(var1, CjulYTRZIG.FULL);
      this.fhBbUpHWUv = var1;
      this.fIBjiqYPAQ = var1.mePvMsXKQa();
      this.surfaceSystem = var3;
      this.ftBjTrxioX = var2;
      this.fQKOQvPUhf = var1.mDJzgAhwTB();
      this.fNwRkqWVuH = var2.createResolver(this.fQKOQvPUhf);
      this.fWaQtUJMed = CtfjBEWdzZ.mxAnRAjEGV(var2, this.fQKOQvPUhf);
      this.fINTWfxVlZ = var1.mkVDLCcBnV();
      this.minY = this.fTESiZNnbr.minY();
      this.maxY = this.fTESiZNnbr.maxY();
      this.fBxLXWoDoW = var2 instanceof MultiNoiseBiomeSource && !"false".equals(System.getProperty("seedgen.biomeorder"));
      this.fucoYMWEgJ = this.fBxLXWoDoW ? CRBiqxhaSZ.shared(var2) : null;
   }

   public static CsHtdNXnNq create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2) {
      return create(var0, var1, var2, null);
   }

   public static CsHtdNXnNq create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2, CuotNEaoNO var3) {
      return create(var0, var1, var2, var3, true);
   }

   public static CsHtdNXnNq create(RandomState var0, NoiseGeneratorSettings var1, BiomeSource var2, CuotNEaoNO var3, boolean var4) {
      CsHtdNXnNq var5 = new CsHtdNXnNq(CXzGRVAOwj.create(var0, var1, var4), var2, var0.surfaceSystem());
      var5.fTESiZNnbr.mgVIrwOJRd(var3);
      var5.fRbtnBmiif = CeFCOOhZuA.mYnUYjXlHX(var5.fTESiZNnbr, var0, var1);
      var5.fCjmiDaROn = var1.aquifers().isPresent() && var5.fRbtnBmiif != null
         ? Integer.MIN_VALUE
         : var1.seaLevel() << 1 | (var1.defaultFluid().is(Blocks.LAVA) ? 1 : 0);
      return var5;
   }

   public boolean mIbIRWBpoH(Consumer<String> var1) {
      this.fTEojHzjyc = false;
      this.fhBbUpHWUv.mExGNNTrxW(false);
      int var2 = Math.max(1, this.mAebPbyebc());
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
               boolean var16 = this.mAzSghQgtN(var10, var15, var11);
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

               double var18 = this.mLHresFPUi(var10, var11);
               if (var18 <= -0.84365 || var14 > CXjotEDUDh.mDFlvXLvLF(var18)) {
                  var6++;
               }
            }
         }
      }

      boolean var17 = var5 > 0 && (var6 >= var5 * 0.1 || var7 >= var5 * 0.3);
      var1.accept(var5 + " of 576 columns hold terrain, " + var6 + " of them where vanillas island field says void, " + var7 + " in layers");
      return var17;
   }

   public boolean mOVNTyVTmA(Consumer<String> var1) {
      this.fTEojHzjyc = false;
      this.fhBbUpHWUv.mExGNNTrxW(false);
      int var2 = Math.max(1, this.mAebPbyebc());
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
               if (this.mAzSghQgtN(var9, var12, var10)) {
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

   public CuotNEaoNO mLRxgZcpzP() {
      if (!this.fhBbUpHWUv.maocWStLIa()) {
         return null;
      }

      this.fTEojHzjyc = false;
      this.fhBbUpHWUv.mExGNNTrxW(false);
      return CuotNEaoNO.probe(this.fTESiZNnbr);
   }

   public boolean layered() {
      return this.fTESiZNnbr.layered();
   }

   public int mkXIaqtwHd(int var1, int var2, int var3, int[] var4) {
      return this.mzCJRomIpy(var1, var2, var3, var4, Integer.MIN_VALUE);
   }

   public int mzCJRomIpy(int var1, int var2, int var3, int[] var4, int var5) {
      this.mOiGfgTNrr(var3);
      return this.fTESiZNnbr.mKcmfpWZaI(var1, var2, this.mwUqFnTZKz(var3), var4, var5);
   }

   public void moyZmtTkmS(int var1, int var2, int var3, int var4, int[] var5) {
      if (this.fiuSVAylKd != null && this.fTESiZNnbr.layered() && this.mWsBLaylOV(var4)) {
         int var6 = var3 / var4;

         for (int var7 = 0; var7 < var5.length && var7 < var6 * var6; var7++) {
            this.fiuSVAylKd.mpRRzzvYiq(var1 + var7 % var6 * var4, var2 + var7 / var6 * var4, var5[var7]);
         }
      }
   }

   public boolean mWsBLaylOV(int var1) {
      return this.mwUqFnTZKz(var1) == this.fTESiZNnbr.mEefwBHjrq();
   }

   public int mASSxMFMAg(int var1) {
      return this.fTESiZNnbr.mygICgnjYE(var1);
   }

   private int mwUqFnTZKz(int var1) {
      int var2 = this.fTESiZNnbr.mEefwBHjrq();
      int var3 = Integer.highestOneBit(Math.max(1, var1)) / 2;
      return Math.max(var2, var3 / var2 * var2);
   }

   public int mYDNvUxeWR(int var1, int var2, CClxoHvmmM var3, int var4) {
      this.mOiGfgTNrr(var4);
      CwOqXcxNFZ var5 = var3 == CClxoHvmmM.EXACT ? this.fXkMDRDNtq : this.fTESiZNnbr;
      if (var3 == CClxoHvmmM.DRAFT) {
         return var5.mexHoQUJnB(var1, var2);
      }

      if (var5.layered()) {
         int var10 = this.mwUqFnTZKz(var4);
         CsHtdNXnNq.NkCfLiPZEC var11 = var3 == CClxoHvmmM.STANDARD && var10 == this.fTESiZNnbr.mEefwBHjrq() ? this.fiuSVAylKd : null;
         int var12 = var11 == null ? Integer.MIN_VALUE : var11.get(var1, var2);
         if (var12 != Integer.MIN_VALUE) {
            return var12;
         }

         int var9 = var5.mAIutVvYmx(var1, var2, var10);
         if (var11 != null) {
            var11.mpRRzzvYiq(var1, var2, var9);
         }

         return var9;
      } else {
         CsHtdNXnNq.NkCfLiPZEC var6 = var3 == CClxoHvmmM.STANDARD && fGjFJDLOBP ? this.fiuSVAylKd : null;
         int var7 = var6 == null ? Integer.MIN_VALUE : var6.get(var1, var2);
         if (var7 != Integer.MIN_VALUE) {
            return var7;
         }

         var5.mPdkQmLkJy(var3 == CClxoHvmmM.EXACT);
         int var8 = var5.mabalaGoPn(var1, var2, var4 > 4);
         if (var6 != null) {
            var6.mpRRzzvYiq(var1, var2, var8);
         }

         return var8;
      }
   }

   public void mWzgYvBYzI(CsHtdNXnNq.NkCfLiPZEC var1) {
      this.fiuSVAylKd = var1;
   }

   private void mOiGfgTNrr(int var1) {
      boolean var2 = fGjFJDLOBP || var1 < this.fIBjiqYPAQ;
      if (var2 != this.fTEojHzjyc) {
         this.fTEojHzjyc = var2;
         this.fhBbUpHWUv.mExGNNTrxW(var2);
      }
   }

   int mNOEMZKzOD(int var1, int var2, int var3) {
      this.mOiGfgTNrr(var3);
      return this.fTESiZNnbr.mIlQDOayme(var1, var2);
   }

   CwOqXcxNFZ molluBzosJ() {
      return this.fTESiZNnbr;
   }

   public int mFBIwDdvjo(int var1, int var2) {
      return Math.round(this.surfaceSystem.clayBandsOffsetNoise.get(var1, 0.0, var2) * 4.0F);
   }

   public BlockState mXxkMpUfAm(int var1, int var2) {
      BlockState[] var3 = this.surfaceSystem.clayBands;
      return var3[(var2 + var1 + var3.length) % var3.length];
   }

   public boolean mTharzakHx() {
      return this.fhBbUpHWUv.maocWStLIa();
   }

   public boolean mwcbnmXNLW() {
      return this.fhBbUpHWUv.mkuzbXDOuD() != null;
   }

   public int mXOekWCXpQ() {
      return this.fhBbUpHWUv.mPTMXGJDUg();
   }

   public int mNYVRxoYIs(int var1, int var2, int var3, int var4) {
      return this.fTESiZNnbr.mvsmRMNlAp(var1, var2, var3, var4);
   }

   public boolean myhvIvrkCw(int var1, int var2, int var3) {
      return this.fTESiZNnbr.mkVsUnlXHH(var1, var2, var3);
   }

   public int mrWsxeeuUU(int var1, int var2, int var3, int var4) {
      return this.fTESiZNnbr.mSbwujZmnT(var1, var2, var3, var4);
   }

   public int mYmiXcAtkd(int var1, int var2) {
      this.mOiGfgTNrr(1);
      return this.fTESiZNnbr.mrCjMXQxGB(var1, var2);
   }

   public int mRfyCgvtVc() {
      return this.fTESiZNnbr.mnqCWpMlAL();
   }

   public int mUhDmaowzF(int var1, int var2) {
      this.mOiGfgTNrr(1);
      return this.fXkMDRDNtq.mEsTMNWxtz(var1, var2);
   }

   public int miVaFQwSIe(int var1, int var2) {
      return this.fTESiZNnbr.mehaYXNaLA(var1, var2);
   }

   public int mhELrydUqI(int var1, int var2, CClxoHvmmM var3) {
      return switch (var3) {
         case DRAFT -> this.fTESiZNnbr.mexHoQUJnB(var1, var2);
         case STANDARD -> this.fTESiZNnbr.mcyFybxoKw(var1, var2);
         case EXACT -> this.fXkMDRDNtq.mcyFybxoKw(var1, var2);
      };
   }

   public double mLHresFPUi(int var1, int var2) {
      return this.fhBbUpHWUv.myhSssfzYd(var1, var2);
   }

   public int mtNgKRcndE(int var1, int var2) {
      return this.fXkMDRDNtq.mykwTGRPjk(var1, var2);
   }

   public int msJRYejgwy(int var1, int var2, int var3) {
      return this.fXkMDRDNtq.mjbZrXhHus(var1, var2, var3);
   }

   public int mOPEpADCfm(int var1, int var2, int var3) {
      return this.fXkMDRDNtq.mEJdwTYSQR(var1, var2, var3);
   }

   public double mHWyVETJwK(int var1, int var2) {
      return this.fhBbUpHWUv.mXmhSnAVHH(var1, var2);
   }

   public double mvqiRDLHpA(int var1, int var2) {
      return this.fhBbUpHWUv.mipnXUUGVD(var1, var2);
   }

   public double mMBeobAEid(int var1, int var2, int var3) {
      if (this.fTEojHzjyc) {
         this.fTEojHzjyc = false;
         this.fhBbUpHWUv.mExGNNTrxW(false);
      }

      return this.fXkMDRDNtq.mnqAEnlDTd(var1, var2, var3);
   }

   public boolean mAzSghQgtN(int var1, int var2, int var3) {
      return this.fXkMDRDNtq.mkVsUnlXHH(var1, var2, var3);
   }

   public boolean mEbQjQiYia(int var1, int var2, int var3) {
      return this.mecbgaOeIL(var1, var2, var3) && !this.fXkMDRDNtq.mkVsUnlXHH(var1, var2, var3);
   }

   public boolean mecbgaOeIL(int var1, int var2, int var3) {
      this.mOiGfgTNrr(1);
      return this.fTESiZNnbr.mqutGAahKx(var1, var2, var3) || var2 < this.fTESiZNnbr.mexHoQUJnB(var1, var3) - 8;
   }

   public int mVLTVIucNz(int var1, int var2, int var3, int var4, int var5, int var6, int[] var7) {
      boolean var8 = this.fTEojHzjyc;
      boolean var9 = var6 <= this.fIBjiqYPAQ && (fGjFJDLOBP || var6 < this.fIBjiqYPAQ);
      if (var9 != var8) {
         this.fTEojHzjyc = var9;
         this.fhBbUpHWUv.mExGNNTrxW(var9);
      }

      try {
         return this.fXkMDRDNtq.mEEbYOwURb(var1, var2, var3, var4, var5, var7);
      } finally {
         if (var9 != var8) {
            this.fTEojHzjyc = var8;
            this.fhBbUpHWUv.mExGNNTrxW(var8);
         }
      }
   }

   public boolean mhskMNouyU(int var1, int var2, int var3) {
      return this.fRbtnBmiif != null && this.fRbtnBmiif.mGNJqopPWN(var1, var2, var3);
   }

   public int msUZMFIWmF(int var1, int var2, int var3) {
      return this.fRbtnBmiif != null ? this.fRbtnBmiif.mbOZZkNQVd(var1, var2, var3) : this.mnBDBvDOCz(var1, var2, var3);
   }

   public int mnBDBvDOCz(int var1, int var2, int var3) {
      if (this.fRbtnBmiif != null) {
         return this.fRbtnBmiif.muQvaXFbHE(var1, var2, var3);
      } else {
         return this.fCjmiDaROn != Integer.MIN_VALUE && var2 < this.fCjmiDaROn >> 1 ? this.fCjmiDaROn : Integer.MIN_VALUE;
      }
   }

   public int mAebPbyebc() {
      return this.fXkMDRDNtq.mEefwBHjrq();
   }

   public int mfSdDPvaAA() {
      return this.fIBjiqYPAQ;
   }

   public void mUAYYUDikr(BiomeResolver var1, BiomeResolver var2, Sampler var3, BooleanSupplier var4) {
      this.fHIVHsLKeN = var1 != null ? var1 : var2;
      this.fqkZjcRIKC = var2;
      this.firLdUPraz = var1 == null;
      this.fjDmhmqkxw = var4;
      this.fWaQtUJMed = this.fWaQtUJMed && CtfjBEWdzZ.mxAnRAjEGV(this.ftBjTrxioX, var3);
   }

   private Holder<Biome> mtUBqFgRKN(int var1, int var2, int var3) {
      if (!this.firLdUPraz) {
         try {
            return this.mVgdVmnHRw(this.fHIVHsLKeN, var1, var2, var3);
         } catch (RuntimeException var5) {
            this.firLdUPraz = true;
         }
      }

      return this.mVgdVmnHRw(this.fqkZjcRIKC, var1, var2, var3);
   }

   private Holder<Biome> mVgdVmnHRw(BiomeResolver var1, int var2, int var3, int var4) {
      if (this.fBxLXWoDoW && this.fucoYMWEgJ != null && var1 == this.fNwRkqWVuH) {
         Holder var5 = this.fucoYMWEgJ.unique(this.fQKOQvPUhf, var2, var3, var4, this.fZSOvQXMZy);
         if (var5 != null) {
            return var5;
         }
      }

      if (this.fBxLXWoDoW) {
         int var8 = var2 & 3;
         int var6 = var3 & 3;
         int var7 = var4 & 3;
         if (var7 > 0) {
            var1.getNoiseBiome(var2, var3, var4 - 1);
         } else if (var6 > 0) {
            var1.getNoiseBiome(var2, var3 - 1, var4 + 3);
         } else if (var8 > 0) {
            var1.getNoiseBiome(var2 - 1, var3 + 3, var4 + 3);
         } else if (var3 > this.minY >> 2) {
            var1.getNoiseBiome(var2 + 3, var3 - 1, var4 + 3);
         }
      }

      return var1.getNoiseBiome(var2, var3, var4);
   }

   public boolean mgFkIHZQBO() {
      return this.fHIVHsLKeN != null && (this.fiCKxnGVEO || this.fjDmhmqkxw.getAsBoolean());
   }

   public static int mmgwURBIbP(int var0, int var1, boolean var2) {
      CsHtdNXnNq var3 = READING.get();
      if (var3 == null) {
         return Integer.MIN_VALUE;
      }

      int var4 = var3.mYDNvUxeWR(var0, var1, CClxoHvmmM.STANDARD, 1);
      return (var2 ? Math.max(var4, var3.fINTWfxVlZ - 1) : var4) + 1;
   }

   private Holder<Biome> msugspKytg(int var1, int var2, int var3) {
      CsHtdNXnNq var4 = READING.get();
      READING.set(this);

      try {
         return this.mVgdVmnHRw(this.fNwRkqWVuH, var1, var2, var3);
      } catch (RuntimeException var10) {
         if (this.fHIVHsLKeN == null) {
            throw var10;
         }

         this.fiCKxnGVEO = true;
         return this.mtUBqFgRKN(var1, var2, var3);
      } finally {
         READING.set(var4);
      }
   }

   public void mhDVsnTPVT(CsHtdNXnNq.NOyIaostFi var1) {
      this.fXDHWdVhqy = var1;
      this.fTESiZNnbr.mSzZpfjFeH(var1);
      this.fXkMDRDNtq.mSzZpfjFeH(var1);
      if (this.fRbtnBmiif != null) {
         this.fRbtnBmiif.mxcIWCuoQb(var1);
      }
   }

   public void mMexPSzTec(CsHtdNXnNq.NpgyacvMkx var1) {
      this.fFIzTsxYUP = var1;
   }

   public Holder<Biome> mQtAcluupD(int var1, int var2, int var3) {
      return this.mgFkIHZQBO() ? this.mtUBqFgRKN(var1 >> 2, var2 >> 2, var3 >> 2) : this.msugspKytg(var1 >> 2, var2 >> 2, var3 >> 2);
   }

   public Holder<Biome> mcTLXXrWRF(int var1, int var2, int var3) {
      boolean var4 = this.mgFkIHZQBO();
      if (var4 != this.fvdFTTCYcZ) {
         Arrays.fill(this.biomes, null);
         this.fvdFTTCYcZ = var4;
      }

      int var5;
      int var6;
      int var7;
      if (this.fWaQtUJMed) {
         var5 = CtfjBEWdzZ.mvXGjXxrMr(var1);
         var6 = 0;
         var7 = CtfjBEWdzZ.mvXGjXxrMr(var3);
      } else {
         var5 = var1 >> 2;
         var6 = var2 >> 2;
         var7 = var3 >> 2;
      }

      int var8 = var5 & 63 | (var7 & 63) << 6 | (var6 & 3) << 12;
      Holder var9 = this.biomes[var8];
      if (var9 != null && this.fzxZvCmWzK[var8] == var5 && this.fQJDGHYEYw[var8] == var7 && this.fxZFwrxYUE[var8] == var6) {
         return var9;
      }

      CsHtdNXnNq.NpgyacvMkx var10 = this.fFIzTsxYUP;
      Holder var11 = var10 == null ? null : var10.get(var5, var6, var7, var4);
      if (var11 == null) {
         var11 = var4 ? this.mtUBqFgRKN(var5, var6, var7) : this.msugspKytg(var5, var6, var7);
         if (var10 != null) {
            var10.mBqEDKtxPX(var5, var6, var7, var4, var11);
         }
      }

      this.fzxZvCmWzK[var8] = var5;
      this.fxZFwrxYUE[var8] = var6;
      this.fQJDGHYEYw[var8] = var7;
      this.biomes[var8] = var11;
      return var11;
   }

   public int mmYNZPUQmp(int var1, int var2) {
      int var3 = var1 & -16;
      int var4 = var2 & -16;
      return Mth.floor(
         Mth.lerp2(
            (var1 & 15) / 16.0F,
            (var2 & 15) / 16.0F,
            this.ffGSFClurV.preliminarySurface(var3, var4),
            this.ffGSFClurV.preliminarySurface(var3 + 16, var4),
            this.ffGSFClurV.preliminarySurface(var3, var4 + 16),
            this.ffGSFClurV.preliminarySurface(var3 + 16, var4 + 16)
         )
      );
   }

   public CONoFhLJcr.NYyeqGOZKA mLXMcQJgzj() {
      return this.ffGSFClurV;
   }

   public int mlJklhhruG() {
      return this.fINTWfxVlZ;
   }

   public int mybcbdvZZf(int var1, int var2, int var3, Holder<Biome> var4) {
      long var5 = this.mDqnQMKDSm(var1, var2, var3, var4);
      return var5 == Long.MIN_VALUE ? this.fINTWfxVlZ : (int)var5;
   }

   public long mDqnQMKDSm(int var1, int var2, int var3, Holder<Biome> var4) {
      return this.mbCPORHJMT(var1, var2, var3, var4, 1);
   }

   public long mbCPORHJMT(int var1, int var2, int var3, Holder<Biome> var4, int var5) {
      if (var1 == this.feoHSnVzhr && var3 == this.fTSERhlIZS && var2 == this.flGoLreMUo && var5 == this.ffyCxiAoIN) {
         return this.fYjoihWGPq;
      }

      long var6 = this.mJVraBvOGK(var1, var2, var3, var4) ? this.fRbtnBmiif.minRNgwYYr(var1, var2, var3, var5) : Long.MIN_VALUE;
      this.feoHSnVzhr = var1;
      this.fTSERhlIZS = var3;
      this.flGoLreMUo = var2;
      this.ffyCxiAoIN = var5;
      this.fYjoihWGPq = var6;
      return var6;
   }

   long mkMHAcdQVE(int var1, int var2, int var3, int var4) {
      return this.fRbtnBmiif != null && var2 + 1 < this.fINTWfxVlZ && this.mecbgaOeIL(var1, var2 + 1, var3)
         ? this.fRbtnBmiif.minRNgwYYr(var1, var2, var3, var4)
         : Long.MIN_VALUE;
   }

   public boolean mJVraBvOGK(int var1, int var2, int var3, Holder<Biome> var4) {
      return this.fRbtnBmiif != null && var2 + 1 < this.fINTWfxVlZ && !var4.is(BiomeTags.IS_OCEAN) && !var4.is(BiomeTags.IS_RIVER);
   }

   public boolean mXvbyUfvui(int var1, int var2, int var3) {
      return var2 + 1 < this.fINTWfxVlZ && this.mJVraBvOGK(var1, var2, var3, this.mcTLXXrWRF(var1, Math.max(var2, this.fINTWfxVlZ), var3));
   }

   public int minY() {
      return this.minY;
   }

   public int maxY() {
      return this.maxY;
   }

   public static final class NOyIaostFi {
      private static final int fGlCPKWfyN = 10;
      private static final int fEMWKsvovc = 1023;
      private final AtomicLongArray fAtqgPcamx = new AtomicLongArray(1048576);
      private static final long fcTPDZhYrn = 274877906943L;

      int get(int var1, int var2) {
         int var3 = var1 >> 2;
         int var4 = var2 >> 2;
         long var5 = this.fAtqgPcamx.getPlain(index(var3, var4));
         return var5 != 0L && (var5 >>> 12 & 274877906943L) == mOPWhtAQaQ(var3, var4) ? (int)(var5 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mrtReItliI(int var1, int var2, int var3) {
         if (var3 >= -2048 && var3 < 2047) {
            int var4 = var1 >> 2;
            int var5 = var2 >> 2;
            this.fAtqgPcamx.setPlain(index(var4, var5), 1125899906842624L | mOPWhtAQaQ(var4, var5) << 12 | var3 + 2048);
         }
      }

      private static long mOPWhtAQaQ(int var0, int var1) {
         return (var0 >> 10 & 524287L) << 19 | var1 >> 10 & 524287L;
      }

      private static int index(int var0, int var1) {
         return var0 & 1023 | (var1 & 1023) << 10;
      }
   }

   public static final class NkCfLiPZEC {
      private static final int ftKJJafzSH = 20;
      private final AtomicLongArray fWoPhGqQrz = new AtomicLongArray(1048576);

      int get(int var1, int var2) {
         long var3 = mxXAkPzKAj(var1, var2);
         long var5 = this.fWoPhGqQrz.getOpaque(index(var3));
         return var5 != 0L && (var5 & -4096L) == var3 ? (int)(var5 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mpRRzzvYiq(int var1, int var2, int var3) {
         if (var3 >= -2048 && var3 < 2047) {
            long var4 = mxXAkPzKAj(var1, var2);
            this.fWoPhGqQrz.setOpaque(index(var4), var4 | var3 + 2048);
         }
      }

      private static long mxXAkPzKAj(int var0, int var1) {
         return (var0 & 67108863L) << 38 | (var1 & 67108863L) << 12;
      }

      private static int index(long var0) {
         return (int)(var0 * -7046029254386353131L >>> 44);
      }
   }

   public static final class NpgyacvMkx {
      private static final int fxOwMVKoZH = 20;
      private static final long fSOepBoXvs = Long.MIN_VALUE;
      private static final long fKkbfbZiPH = 2251799813685247L;
      private static final int fpvdJevTwG = 4095;
      private final AtomicLongArray fPDItjVToD = new AtomicLongArray(1048576);
      private final ConcurrentHashMap<Holder<Biome>, Integer> fLILIrNdcS = new ConcurrentHashMap<>();
      private volatile Holder<Biome>[] fdiXqdQEjo = new Holder[0];

      private static int index(int var0, int var1, int var2) {
         return var0 & 511 | (var2 & 511) << 9 | (var1 & 3) << 18;
      }

      private static long mnsFuWDwlV(int var0, int var1, int var2, boolean var3) {
         return var0 >> 9 & 1048575L | (var2 >> 9 & 1048575L) << 20 | (var1 >> 2 & 1023L) << 40 | (var3 ? 1L : 0L) << 50;
      }

      Holder<Biome> get(int var1, int var2, int var3, boolean var4) {
         long var5 = this.fPDItjVToD.getOpaque(index(var1, var2, var3));
         if ((var5 & Long.MIN_VALUE) != 0L && (var5 >>> 12 & 2251799813685247L) == mnsFuWDwlV(var1, var2, var3, var4)) {
            Holder[] var7 = this.fdiXqdQEjo;
            int var8 = (int)(var5 & 4095L);
            return var8 < var7.length ? var7[var8] : null;
         } else {
            return null;
         }
      }

      void mBqEDKtxPX(int var1, int var2, int var3, boolean var4, Holder<Biome> var5) {
         int var6 = this.fLILIrNdcS.computeIfAbsent(var5, this::mxFWcuDmVk);
         if (var6 <= 4095) {
            this.fPDItjVToD.setOpaque(index(var1, var2, var3), Long.MIN_VALUE | mnsFuWDwlV(var1, var2, var3, var4) << 12 | var6);
         }
      }

      private synchronized int mxFWcuDmVk(Holder<Biome> var1) {
         Holder[] var2 = Arrays.copyOf(this.fdiXqdQEjo, this.fdiXqdQEjo.length + 1);
         var2[var2.length - 1] = var1;
         this.fdiXqdQEjo = var2;
         return var2.length - 1;
      }
   }
}
