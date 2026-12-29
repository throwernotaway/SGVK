package mobius.seedgen.p53590c83;

import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.paf941fad.CMVSNGFUwf;
import mobius.seedgen.paf941fad.COudKVGYUK;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CnsxyjvciQ;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

public final class CXzGRVAOwj {
   private final CnsxyjvciQ fnOTLqBtBo;
   private final CsFjBlYQJR fDEWwExAqR;
   private final CsFjBlYQJR fyZdewWvKN;
   private final CsFjBlYQJR faQkBzeant;
   private final Sampler fyJPiNtDkG;
   private final CsFjBlYQJR[] climate;
   private final NoiseSettings fKCbpJrVWC;
   private final int fqbAmiHyij;
   private final int fypsWQndQS;
   private final List<CXKzuUrItu.NMwmPojgrK> ffrBzFXfom;
   private final List<CksmDKGMlw.NYHhIcXFgx> fSBokkIPpP;
   private final CsFjBlYQJR fURpbCgZDN;
   private final CJmkkotuUV frcxWHjlMQ = new CJmkkotuUV();
   private final int[] fbdUyvDCxq = new int[64];
   private final int[] fLnAQBmjqf = new int[64];
   private final double[] fIjUQkPJyh = new double[64];
   private final double[] fprBYsOefx = new double[64];
   private final boolean[] fanMFPvpVc = new boolean[64];
   private static final AtomicLong fNhUsXuINx = new AtomicLong();
   private static final AtomicLong fHqqcTWXCR = new AtomicLong();
   private final CJmkkotuUV fyTWoYsIjW = new CJmkkotuUV();
   private final int[] fFzdusEUKA = new int[64];
   private final int[] fGacWxOyZG = new int[64];
   private final double[] fbfvQWtUDz = new double[64];
   private final boolean[] fDPbzNLAUp = new boolean[64];

   private CXzGRVAOwj(
      CnsxyjvciQ var1,
      CsFjBlYQJR var2,
      CsFjBlYQJR var3,
      CsFjBlYQJR var4,
      CsFjBlYQJR[] var5,
      NoiseSettings var6,
      int var7,
      int var8,
      List<CXKzuUrItu.NMwmPojgrK> var9,
      List<CksmDKGMlw.NYHhIcXFgx> var10,
      CsFjBlYQJR var11
   ) {
      this.fURpbCgZDN = var11;
      this.fnOTLqBtBo = var1;
      this.fDEWwExAqR = var2;
      this.fyZdewWvKN = var3;
      this.faQkBzeant = var4;
      this.climate = var5;
      this.fyJPiNtDkG = CMVSNGFUwf.climate(var5[0], var5[1], var5[2], var5[3], var5[4], var5[5]);
      this.fKCbpJrVWC = var6;
      this.fqbAmiHyij = var7;
      this.fypsWQndQS = var8;
      this.ffrBzFXfom = var9;
      this.fSBokkIPpP = var10;
   }

   public static CXzGRVAOwj create(RandomState var0, NoiseGeneratorSettings var1) {
      return create(var0, var1, true);
   }

   public static CXzGRVAOwj create(RandomState var0, NoiseGeneratorSettings var1, boolean var2) {
      NoiseSettings var3 = var1.noiseSettings();
      CnsxyjvciQ var4 = COudKVGYUK.router(var0, var1);
      CICGFhfimv var5 = new CICGFhfimv(var4.cellWidth(), var4.cellHeight(), var3.minY(), var3.height());
      CsFjBlYQJR var6 = mRflPgduES(var4);
      CZtMUtyHaE.NXmUaQsTTc var7 = var6 == null ? null : CZtMUtyHaE.mxyjhaLacY(var6);
      CnsxyjvciQ var8 = var4.mapAll(var5);
      CsFjBlYQJR var9 = var7 != null ? var7.carved().mapAll(var5) : (var6 == null ? null : var6.mapAll(var5));
      CsFjBlYQJR var10 = var7 == null ? null : var7.uncut().mapAll(var5);
      CsFjBlYQJR var11 = var8.finalDensity();
      List var12 = List.of();
      CsFjBlYQJR[] var13 = new CsFjBlYQJR[]{var8.temperature(), var8.vegetation(), var8.continents(), var8.erosion(), var8.depth(), var8.ridges()};
      if (var2) {
         CMNITkNDhG var14 = new CMNITkNDhG(var4.cellWidth());
         var14.mgfbxjxpMk(var9);
         var14.mgfbxjxpMk(var10);
         var14.mgfbxjxpMk(var11);

         for (CsFjBlYQJR var18 : var13) {
            var14.mgfbxjxpMk(var18);
         }

         var9 = var14.mmpxKUcAAN(var9);
         var10 = var14.mmpxKUcAAN(var10);
         var11 = var14.mmpxKUcAAN(var11);

         for (int var20 = 0; var20 < var13.length; var20++) {
            var13[var20] = var14.mmpxKUcAAN(var13[var20]);
         }

         var12 = var14.mEaoJOMCpG();
      }

      CsFjBlYQJR var19 = var4.preliminarySurfaceLevel();
      CsFjBlYQJR var21 = var19 == null ? null : (var2 ? mkkWbdfqgD(var19, var4.cellWidth()) : var19);
      CXzGRVAOwj var22 = new CXzGRVAOwj(var8, var9, var10, var11, var13, var3, var1.seaLevel(), var4.cellWidth(), var5.interpolators(), var12, var21);
      CMVSNGFUwf.seedLike(var22.fyJPiNtDkG, var0.createClimateSampler(SamplerContext.EMPTY_UNCACHED));
      return var22;
   }

   public CsFjBlYQJR mDZbfEkjTe() {
      return this.fURpbCgZDN;
   }

   private static CsFjBlYQJR mkkWbdfqgD(CsFjBlYQJR var0, int var1) {
      try {
         HashMap var3 = new HashMap();
         Function var4 = var0x -> {
            if (var0x instanceof CizXnjqYkI.NQhBxsmGMw var1x) {
               return switch (var1x.type()) {
                  case Cache2D -> CXKzuUrItu.Column2D.of(var1x.wrapped());
                  case Interpolated -> var1x;
                  default -> var1x.wrapped();
               };
            } else {
               return var0x;
            }
         };
         CsFjBlYQJR.NJQplMnzyD var5 = var2x -> {
            CsFjBlYQJR var3x = (CsFjBlYQJR)var3.get(var2x);
            if (var3x == null) {
               var3x = (CsFjBlYQJR)var4.apply(var2x);
               var3.put(var2x, var3x);
            }

            return var3x;
         };
         CMNITkNDhG var6 = new CMNITkNDhG(var1);
         CsFjBlYQJR var2;
         if (var0 instanceof CizXnjqYkI.NwLjVPZMcL var7) {
            CsFjBlYQJR var8 = var7.density().mapAll(var5);
            CsFjBlYQJR var9 = var7.upperBound().mapAll(var5);
            var6.mgfbxjxpMk(var8);
            var6.mgfbxjxpMk(var9);
            var2 = new CizXnjqYkI.NwLjVPZMcL(var6.mmpxKUcAAN(var8), var6.mmpxKUcAAN(var9), var7.lowerBound(), var7.cellHeight());
         } else {
            CsFjBlYQJR var14 = var0.mapAll(var5);
            var6.mgfbxjxpMk(var14);
            var2 = var6.mmpxKUcAAN(var14);
         }

         Random var13 = new Random(24301L);

         for (int var15 = 0; var15 < 64; var15++) {
            int var16 = var13.nextInt(60000) - 30000;
            int var10 = var13.nextInt(60000) - 30000;
            CsFjBlYQJR.NPPPOhyLJH var11 = new CsFjBlYQJR.NPPPOhyLJH(var16, 0, var10);
            if (Mth.floor(var2.compute(var11)) != Mth.floor(var0.compute(var11))) {
               SeedGenCore.LOGGER.debug("SGVK D0009 {} {}", var16, var10);
               return var0;
            }
         }

         return var2;
      } catch (RuntimeException | StackOverflowError var12) {
         return var0;
      }
   }

   public static CnsxyjvciQ mnigpRywug(RandomState var0, NoiseGeneratorSettings var1) {
      return COudKVGYUK.router(var0, var1);
   }

   public static CsFjBlYQJR mbxatomfgo(CnsxyjvciQ var0) {
      CsFjBlYQJR var1 = mRflPgduES(var0);
      CZtMUtyHaE.NXmUaQsTTc var2 = var1 == null ? null : CZtMUtyHaE.mxyjhaLacY(var1);
      return var2 != null ? var2.carved() : var1;
   }

   public static String mJWcsViAbj(RandomState var0, NoiseGeneratorSettings var1) {
      CXzGRVAOwj var2 = create(var0, var1, true);
      CXzGRVAOwj var3 = create(var0, var1, false);
      int var4 = var1.noiseSettings().minY();
      int var5 = var4 + var1.noiseSettings().height();
      CJmkkotuUV var6 = new CJmkkotuUV();

      for (boolean var10 : new boolean[]{true, false}) {
         var2.mExGNNTrxW(var10);
         var3.mExGNNTrxW(var10);
         String var11 = var10 ? " (interpolated)" : "";
         String var12 = CMNITkNDhG.mHpDBjQFvV("terrain" + var11, var2.fDEWwExAqR, var3.fDEWwExAqR, var4, var5, var6);
         if (var12 == null) {
            var12 = CMNITkNDhG.mHpDBjQFvV("uncut terrain" + var11, var2.fyZdewWvKN, var3.fyZdewWvKN, var4, var5, var6);
         }

         if (var12 == null) {
            var12 = CMNITkNDhG.mHpDBjQFvV("final_density" + var11, var2.faQkBzeant, var3.faQkBzeant, var4, var5, var6);
         }

         if (var12 != null) {
            return var12;
         }
      }

      CsFjBlYQJR[] var13 = var2.climate;
      CsFjBlYQJR[] var14 = var3.climate;
      String[] var15 = new String[]{"temperature", "vegetation", "continents", "erosion", "depth", "ridges"};

      for (int var16 = 0; var16 < var15.length; var16++) {
         String var17 = CMNITkNDhG.mHpDBjQFvV(var15[var16], var13[var16], var14[var16], var4, var5, var6);
         if (var17 != null) {
            return var17;
         }
      }

      return null;
   }

   public void mExGNNTrxW(boolean var1) {
      for (CXKzuUrItu.NMwmPojgrK var3 : this.ffrBzFXfom) {
         var3.setEnabled(var1);
      }

      for (CksmDKGMlw.NYHhIcXFgx var5 : this.fSBokkIPpP) {
         var5.forget();
      }

      CksmDKGMlw.NidtzvZmJD.setRefining(this.fDEWwExAqR, !var1);
      CksmDKGMlw.NidtzvZmJD.setRefining(this.fyZdewWvKN, !var1);
      CksmDKGMlw.NidtzvZmJD.setRefining(this.faQkBzeant, !var1);
   }

   public CsFjBlYQJR mVLNccAUJN(CjulYTRZIG var1) {
      return var1 == CjulYTRZIG.TERRAIN && this.fDEWwExAqR != null ? this.fDEWwExAqR : this.faQkBzeant;
   }

   public boolean maocWStLIa() {
      return this.fDEWwExAqR != null;
   }

   public CsFjBlYQJR mkuzbXDOuD() {
      return this.fyZdewWvKN;
   }

   public int mPTMXGJDUg() {
      return this.fnOTLqBtBo.cellHeight();
   }

   private static CsFjBlYQJR mRflPgduES(CnsxyjvciQ var0) {
      CsFjBlYQJR var1 = mFkLoqcjnP(mZNQkaAOtU(var0.finalDensity()), 0);
      return var1 != null ? var1 : null;
   }

   private static CsFjBlYQJR mumJFCwejZ(CsFjBlYQJR var0) {
      CsFjBlYQJR var1 = var0;

      while (var1 instanceof CizXnjqYkI.NNnzuPlvkz) {
         CizXnjqYkI.NNnzuPlvkz var2 = (CizXnjqYkI.NNnzuPlvkz)var1;
         if (var2.type() != CizXnjqYkI.NNnzuPlvkz.Type.ADD) {
            break;
         }

         if (mcdGPXwFYE(var2.argument1())) {
            var1 = mZNQkaAOtU(var2.argument2());
         } else {
            if (!mcdGPXwFYE(var2.argument2())) {
               break;
            }

            var1 = mZNQkaAOtU(var2.argument1());
         }
      }

      return var1;
   }

   private static boolean mcdGPXwFYE(CsFjBlYQJR var0) {
      return var0.minValue() == var0.maxValue();
   }

   private static CsFjBlYQJR mFkLoqcjnP(CsFjBlYQJR var0, int var1) {
      if (var1 <= 4 && var0 instanceof CizXnjqYkI.NNnzuPlvkz var2) {
         return switch (var2.type()) {
            case MIN -> var2.argument1();
            case ADD -> mFkLoqcjnP(mZNQkaAOtU(var2.argument1()), var1 + 1);
            default -> null;
         };
      } else {
         return null;
      }
   }

   private static CsFjBlYQJR mZNQkaAOtU(CsFjBlYQJR var0) {
      CsFjBlYQJR var1 = var0;

      while (true) {
         while (!(var1 instanceof CXKzuUrItu.NZfFvEjyrF)) {
            if (!(var1 instanceof CizXnjqYkI.NQhBxsmGMw var2)) {
               return var1;
            }

            var1 = var2.wrapped();
         }

         CXKzuUrItu.NZfFvEjyrF var3 = (CXKzuUrItu.NZfFvEjyrF)var1;
         var1 = var3.wrapped();
      }
   }

   public int mePvMsXKQa() {
      return this.fypsWQndQS;
   }

   public double myhSssfzYd(int var1, int var2) {
      int var3 = var1 / 8;
      int var4 = var2 / 8;
      int var5 = (var3 & 7) << 3 | var4 & 7;
      if (this.fFzdusEUKA[var5] == var3 && this.fGacWxOyZG[var5] == var4 && this.fDPbzNLAUp[var5]) {
         fNhUsXuINx.incrementAndGet();
         return this.fbfvQWtUDz[var5];
      } else {
         this.fyTWoYsIjW.set(var1, 0, var2);
         double var6 = this.fnOTLqBtBo.erosion().compute(this.fyTWoYsIjW);
         this.fFzdusEUKA[var5] = var3;
         this.fGacWxOyZG[var5] = var4;
         this.fbfvQWtUDz[var5] = var6;
         this.fDPbzNLAUp[var5] = true;
         fHqqcTWXCR.incrementAndGet();
         return var6;
      }
   }

   public double mXmhSnAVHH(int var1, int var2) {
      return this.fIjUQkPJyh[this.mrjGcstNIt(var1, var2)];
   }

   public double mipnXUUGVD(int var1, int var2) {
      return this.fprBYsOefx[this.mrjGcstNIt(var1, var2)];
   }

   private int mrjGcstNIt(int var1, int var2) {
      int var3 = var1 >> 2;
      int var4 = var2 >> 2;
      int var5 = (var3 & 7) << 3 | var4 & 7;
      if (this.fanMFPvpVc[var5] && this.fbdUyvDCxq[var5] == var3 && this.fLnAQBmjqf[var5] == var4) {
         return var5;
      }

      this.frcxWHjlMQ.set(var3 << 2, 0, var4 << 2);
      this.fIjUQkPJyh[var5] = this.fnOTLqBtBo.temperature().compute(this.frcxWHjlMQ);
      this.fprBYsOefx[var5] = this.fnOTLqBtBo.vegetation().compute(this.frcxWHjlMQ);
      this.fbdUyvDCxq[var5] = var3;
      this.fLnAQBmjqf[var5] = var4;
      this.fanMFPvpVc[var5] = true;
      return var5;
   }

   public static String maPRlEZQFa() {
      long var0 = fNhUsXuINx.get();
      long var2 = var0 + fHqqcTWXCR.get();
      return String.format("island field: %.1f%% of %d cached", 100.0 * var0 / Math.max(1L, var2), var2);
   }

   public CnsxyjvciQ mVBojCpbzh() {
      return this.fnOTLqBtBo;
   }

   public Sampler mDJzgAhwTB() {
      return this.fyJPiNtDkG;
   }

   public NoiseSettings mHSAyvpdka() {
      return this.fKCbpJrVWC;
   }

   public int mkVDLCcBnV() {
      return this.fqbAmiHyij;
   }
}
