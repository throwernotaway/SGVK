package mobius.seedgen.paf941fad;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.Interval;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunctions;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.densityfunction.generator.ConstantFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.DistanceToPointFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.EndIslandFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.GradientFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.NoiseFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.SimpleDensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.generator.ShiftNoiseFunction.Shift;
import net.minecraft.world.level.levelgen.densityfunction.generator.ShiftNoiseFunction.ShiftA;
import net.minecraft.world.level.levelgen.densityfunction.generator.ShiftNoiseFunction.ShiftB;
import net.minecraft.world.level.levelgen.densityfunction.op.BinaryFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.BlendDensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.CacheFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.ClampFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.FindTopSurfaceFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.InterpolatedFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.IntervalSelectFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.LerpFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.PowFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.RangeChoiceFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.RoundFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.SliceFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.SplineFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.UnaryFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.UnaryFunction.Type;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.levelgen.synth.BlendedNoise.FbmSet;

public final class COudKVGYUK {
   private static final Field RANDOM = mQgwuFhHbk();
   private final RandomState fApEfljiSD;
   private final long seed;
   private final boolean fKKCrELWaw;
   private final Map<Object, CsFjBlYQJR> fWMEFHtOjC = new IdentityHashMap<>();
   private final Map<Object, CsFjBlYQJR> fwRrvmrywA = new IdentityHashMap<>();
   private final Map<Object, CzTYFtkXNe> fuzChXFqUa = new HashMap<>();
   private final Map<BlendedNoise, FbmSet> fxwjbJexbA = new HashMap<>();
   private final DensityFunction fvOhtNCPhy = DensityFunctions.zero();
   private static final Map<RandomState, Map<NoiseGeneratorSettings, CnsxyjvciQ>> fOHVzoXEqG = new WeakHashMap<>();
   private static final int[][] fAvYNTUejf = new int[][]{{37, 64, -91}, {1203, 10, 777}, {-5011, 80, 2301}, {20011, -30, -15013}, {-251, 120, 499}};
   private static final Set<String> fcvoWaNsHG = ConcurrentHashMap.newKeySet();

   public COudKVGYUK(RandomState var1, boolean var2) {
      this.fApEfljiSD = var1;
      this.seed = var1.seed();
      this.fKKCrELWaw = var2;
   }

   public static CnsxyjvciQ router(RandomState var0, NoiseGeneratorSettings var1) {
      synchronized (fOHVzoXEqG) {
         return fOHVzoXEqG.computeIfAbsent(var0, var0x -> new IdentityHashMap<>()).computeIfAbsent(var1, var1x -> mnPurzMupn(var0, var1x));
      }
   }

   private static CnsxyjvciQ mnPurzMupn(RandomState var0, NoiseGeneratorSettings var1) {
      COudKVGYUK var2 = new COudKVGYUK(var0, var1.useLegacyRandomSource());
      NoiseRouter var3 = var0.router != null ? var0.router : var1.noiseRouter();
      Optional var4 = var1.aquifers();
      int[] var5 = mIZxKYDJKs(var3.finalDensity());
      return new CnsxyjvciQ(
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.barrierNoise())).orElse(null),
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.fluidLevelFloodednessNoise())).orElse(null),
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.fluidLevelSpreadNoise())).orElse(null),
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.lavaNoise())).orElse(null),
         var2.point(var3.temperature()),
         var2.point(var3.vegetation()),
         var2.point(var3.continents()),
         var2.point(var3.erosion()),
         var2.point(var3.depth()),
         var2.point(var3.ridges()),
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.surfaceLevel())).orElseGet(() -> mbExHmyxKm(var2, var3.chunkSurfaceLevel())),
         var2.volume(var3.finalDensity()),
         var4.<CsFjBlYQJR>map(var1x -> var2.point(var1x.exclusion())).orElse(null),
         var2.volume(var3.chunkSurfaceLevel()),
         var5[0],
         var5[1]
      );
   }

   private static CsFjBlYQJR mbExHmyxKm(COudKVGYUK var0, DensityFunction var1) {
      DensityFunction var2 = var1;

      for (int var3 = 0; var3 < 16; var3++) {
         if (var2 instanceof HolderHolder var5) {
            var2 = (DensityFunction)var5.function().value();
         } else {
            if (!(var2 instanceof InterpolatedFunction var4)) {
               break;
            }

            var2 = var4.input();
         }
      }

      return var2 != null && !(var2 instanceof ConstantFunction) && Boolean.parseBoolean(System.getProperty("seedgen.chunksurface", "true"))
         ? var0.point(var2)
         : null;
   }

   public static int[] cells(DensityFunction var0) {
      return mIZxKYDJKs(var0);
   }

   private static int[] mIZxKYDJKs(DensityFunction var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0);
      Set var2 = Collections.newSetFromMap(new IdentityHashMap());

      while (!var1.isEmpty()) {
         DensityFunction var3 = (DensityFunction)var1.removeLast();
         if (var2.add(var3)) {
            if (var3 instanceof InterpolatedFunction var5) {
               return new int[]{var5.cellSizeXz(), var5.cellSizeY()};
            }

            if (var3 instanceof HolderHolder var4) {
               var1.add((DensityFunction)var4.function().value());
            } else {
               var3.rewriteChildren(var1x -> {
                  var1.add(var1x);
                  return var1x;
               });
            }
         }
      }

      return new int[]{4, 8};
   }

   public CsFjBlYQJR point(DensityFunction var1) {
      return this.mHyRIOmeij(var1, false);
   }

   public CsFjBlYQJR volume(DensityFunction var1) {
      return this.mHyRIOmeij(var1, true);
   }

   private CsFjBlYQJR mHyRIOmeij(DensityFunction var1, boolean var2) {
      Object var3 = var1 instanceof HolderHolder var4 ? var4.function() : var1;
      Map var6 = var2 ? this.fwRrvmrywA : this.fWMEFHtOjC;
      CsFjBlYQJR var5 = (CsFjBlYQJR)var6.get(var3);
      if (var5 == null) {
         var5 = this.mGMUDboCWx(var1, var2);
         var6.put(var3, var5);
      }

      return var5;
   }

   private CsFjBlYQJR mGMUDboCWx(DensityFunction var1, boolean var2) {
      CsFjBlYQJR var3 = this.mFkpAcMqBu(var1, var2);
      if (!(var1 instanceof NoiseFunction)
         && !(var1 instanceof ShiftA)
         && !(var1 instanceof ShiftB)
         && !(var1 instanceof Shift)
         && !(var1 instanceof BlendedNoise)) {
         return var3;
      }

      DensitySampler var4 = this.fApEfljiSD.getSampler(var1);

      for (int[] var8 : fAvYNTUejf) {
         double var9 = var3.compute(new CsFjBlYQJR.NPPPOhyLJH(var8[0], var8[1], var8[2]));
         double var11 = var4.sampleValue(SamplerContext.EMPTY_UNCACHED, var8[0], var8[1], var8[2]);
         if (Math.abs(var9 - var11) > 1.0E-4 * Math.max(1.0, Math.abs(var11))) {
            if (fcvoWaNsHG.add(var1.getClass().getSimpleName() + " " + var4.getClass().getName())) {
               SeedGenCore.LOGGER
                  .info(
                     "SGVK D0004 {} {} {} {} {} {} {}",
                     new Object[]{var1.getClass().getSimpleName(), var11, var9, var8[0], var8[1], var8[2], var4.getClass().getName()}
                  );
            }

            Interval var13 = var1.range();
            return new CizXnjqYkI.NZjOPLBOXx(var1, var4, var13.min(), var13.max());
         }
      }

      return var3;
   }

   private CsFjBlYQJR mFkpAcMqBu(DensityFunction var1, boolean var2) {
      Interval var3 = var1.range();
      double var4 = var3.min();
      double var6 = var3.max();
      if (var1 instanceof HolderHolder var8) {
         return this.mHyRIOmeij((DensityFunction)var8.function().value(), var2);
      } else if (var1 instanceof ConstantFunction var9) {
         return new CizXnjqYkI.NxxLOreVZm(var9.value());
      } else if (var1 instanceof SimpleDensityFunction var10) {
         return switch (var10) {
            case BLEND_ALPHA -> CizXnjqYkI.BlendAlpha.INSTANCE;
            case BLEND_OFFSET -> CizXnjqYkI.BlendOffset.INSTANCE;
            default -> CizXnjqYkI.BeardifierMarker.INSTANCE;
         };
      } else if (var1 instanceof BinaryFunction var11) {
         return this.mrEoBpzoOE(var11, var2, var4, var6);
      } else if (var1 instanceof UnaryFunction var12) {
         return new CizXnjqYkI.NRaXuCmJGC(
            CizXnjqYkI.NRaXuCmJGC.Type.valueOf(var12.type() == Type.RECIPROCAL ? "INVERT" : var12.type().name()),
            this.mHyRIOmeij(var12.input(), var2),
            var4,
            var6
         );
      } else if (var1 instanceof ClampFunction var13) {
         return new CizXnjqYkI.NZWcGYfUjS(this.mHyRIOmeij(var13.input(), var2), var13.min(), var13.max());
      } else if (var1 instanceof RangeChoiceFunction var14) {
         return new CizXnjqYkI.NTCQFBdrPB(
            this.mHyRIOmeij(var14.input(), var2),
            var14.minInclusive(),
            var14.maxExclusive(),
            this.mHyRIOmeij(var14.whenInRange(), var2),
            this.mHyRIOmeij(var14.whenOutOfRange(), var2),
            var4,
            var6
         );
      } else if (var1 instanceof IntervalSelectFunction var15) {
         return new CizXnjqYkI.NcUjqZNwnP(
            this.mHyRIOmeij(var15.input(), var2),
            var15.thresholds().toFloatArray(),
            var15.functions().stream().map(var2x -> this.mHyRIOmeij(var2x, var2)).toList(),
            var4,
            var6
         );
      } else if (var1 instanceof LerpFunction var16) {
         return new CizXnjqYkI.NZUwyrlcbW(
            this.mHyRIOmeij(var16.alpha(), var2), this.mHyRIOmeij(var16.first(), var2), this.mHyRIOmeij(var16.second(), var2), var4, var6
         );
      } else if (var1 instanceof SplineFunction var17) {
         CubicSpline var38 = var17.spline().mapCoordinates(var2x -> new CizXnjqYkI.NFVawAHbqG.NAyyDntcFD(this.mHyRIOmeij(var2x.function(), var2)));
         return new CizXnjqYkI.NFVawAHbqG(var38, var4, var6);
      } else if (var1 instanceof NoiseFunction var18) {
         CzTYFtkXNe var37 = this.noise(var18.noise());
         return var18.shiftX().equals(this.fvOhtNCPhy) && var18.shiftY().equals(this.fvOhtNCPhy) && var18.shiftZ().equals(this.fvOhtNCPhy)
            ? new CizXnjqYkI.NunzfQaOWS(var37, var18.xzScale(), var18.yScale(), var2 && !var37.volumeIsPoint(var18.xzScale(), var18.yScale()))
            : new CizXnjqYkI.NYshHgoCVc(
               this.mHyRIOmeij(var18.shiftX(), var2),
               var18.shiftY().equals(this.fvOhtNCPhy) ? null : this.mHyRIOmeij(var18.shiftY(), var2),
               this.mHyRIOmeij(var18.shiftZ(), var2),
               var18.xzScale(),
               var18.yScale(),
               var37
            );
      } else if (var1 instanceof ShiftA var19) {
         return new CizXnjqYkI.NJDiXsXHei(this.noise(var19.offsetNoise()));
      } else if (var1 instanceof ShiftB var20) {
         return new CizXnjqYkI.NITnqLREoL(this.noise(var20.offsetNoise()));
      } else if (var1 instanceof Shift var21) {
         return new CizXnjqYkI.NVmFyGaewx(this.noise(var21.offsetNoise()));
      } else if (var1 instanceof GradientFunction var22) {
         return CizXnjqYkI.NOGBIFfdsx.of(
            mZJMAeiHDX(var22.axis()), var22.tiling().ordinal(), var22.fromCoordinate(), var22.toCoordinate(), var22.fromValue(), var22.toValue()
         );
      } else if (var1 instanceof CacheFunction var23) {
         boolean var36 = (var23.input().domainAxes() & 2) == 0;
         return new CizXnjqYkI.NQiqidfbHk(
            var36 ? CizXnjqYkI.NQiqidfbHk.Type.Cache2D : CizXnjqYkI.NQiqidfbHk.Type.CacheOnce, this.mHyRIOmeij(var23.input(), var2)
         );
      } else if (var1 instanceof InterpolatedFunction var24) {
         return new CizXnjqYkI.NQiqidfbHk(
            CizXnjqYkI.NQiqidfbHk.Type.Interpolated, this.mHyRIOmeij(var24.input(), true), var24.cellSizeXz(), var24.cellSizeY(), !var2
         );
      } else if (var1 instanceof BlendDensityFunction var25) {
         return new CizXnjqYkI.NQiqidfbHk(CizXnjqYkI.NQiqidfbHk.Type.BlendDensity, this.mHyRIOmeij(var25.input(), var2));
      } else if (var1 instanceof FindTopSurfaceFunction var26) {
         return new CizXnjqYkI.NwLjVPZMcL(
            this.mHyRIOmeij(var26.density(), false), this.mHyRIOmeij(var26.upperBound(), false), var26.lowerBound(), var26.cellHeight()
         );
      } else if (var1 instanceof SliceFunction var27) {
         return new CizXnjqYkI.NUJIhkdPWM(mZJMAeiHDX(var27.axis()), var27.coordinate(), this.mHyRIOmeij(var27.input(), var2));
      } else if (var1 instanceof DistanceToPointFunction var28) {
         return new CizXnjqYkI.NCHrnaPZKU(var28.point().getX(), var28.point().getY(), var28.point().getZ(), var28.metric());
      } else if (var1 instanceof PowFunction var29) {
         return this.mNFOdJFmNK(var29, var2, var4, var6);
      } else if (!(var1 instanceof RoundFunction var30)) {
         if (var1 instanceof BlendedNoise var31) {
            return this.mKHyFmTMYW(var31, var2, var4, var6);
         } else {
            if (var1 instanceof EndIslandFunction) {
               return new CizXnjqYkI.NLLziVFCsX(this.fApEfljiSD.getSampler(var1));
            }

            DensityFunction var35 = var1.rewriteChildren(var0 -> var0);
            return var35 != null && var35.getClass() != var1.getClass()
               ? this.mHyRIOmeij(var35, var2)
               : new CizXnjqYkI.NZjOPLBOXx(var1, this.fApEfljiSD.getSampler(var1), var4, var6);
         }
      } else {
         boolean var32 = var30.multiple() instanceof ConstantFunction var33 && var33.value() == 1.0F;
         return new CizXnjqYkI.NJqqYqEVNF(
            var30.type().ordinal(), this.mHyRIOmeij(var30.input(), var2), this.mHyRIOmeij(var30.multiple(), var2), var32, var4, var6
         );
      }
   }

   private CsFjBlYQJR mrEoBpzoOE(BinaryFunction var1, boolean var2, double var3, double var5) {
      DensityFunction var7 = mprgbrbjFX(var1.left());
      DensityFunction var8 = mprgbrbjFX(var1.right());
      ConstantFunction var9 = var7 instanceof ConstantFunction var10 ? var10 : null;
      ConstantFunction var12 = var8 instanceof ConstantFunction var11 ? var11 : null;
      CizXnjqYkI.NNnzuPlvkz.Type var13 = CizXnjqYkI.NNnzuPlvkz.Type.valueOf(var1.type().name());
      if (var9 == null || var12 == null) {
         switch (var13) {
            case ADD:
               if (var9 == null && var12 == null) {
                  break;
               }

               return new CizXnjqYkI.NtuRpfRepB(
                  CizXnjqYkI.NtuRpfRepB.Type.ADD,
                  this.mHyRIOmeij(var9 != null ? var1.right() : var1.left(), var2),
                  var3,
                  var5,
                  (var9 != null ? var9 : var12).value()
               );
            case MUL:
               if (var9 == null && var12 == null) {
                  break;
               }

               return new CizXnjqYkI.NtuRpfRepB(
                  CizXnjqYkI.NtuRpfRepB.Type.MUL,
                  this.mHyRIOmeij(var9 != null ? var1.right() : var1.left(), var2),
                  var3,
                  var5,
                  (var9 != null ? var9 : var12).value()
               );
            case SUB:
               if (var12 != null) {
                  return new CizXnjqYkI.NtuRpfRepB(CizXnjqYkI.NtuRpfRepB.Type.ADD, this.mHyRIOmeij(var1.left(), var2), var3, var5, -var12.value());
               }
               break;
            case DIV:
               if (var12 != null) {
                  return new CizXnjqYkI.NtuRpfRepB(CizXnjqYkI.NtuRpfRepB.Type.MUL, this.mHyRIOmeij(var1.left(), var2), var3, var5, 1.0F / var12.value());
               }
         }
      }

      return new CizXnjqYkI.Ap2(var13, this.mHyRIOmeij(var1.left(), var2), this.mHyRIOmeij(var1.right(), var2), var3, var5);
   }

   private CsFjBlYQJR mNFOdJFmNK(PowFunction var1, boolean var2, double var3, double var5) {
      CsFjBlYQJR var7 = this.mHyRIOmeij(var1.base(), var2);
      if (mprgbrbjFX(var1.exponent()) instanceof ConstantFunction var8) {
         float var12 = var8.value();
         float var10 = Math.abs(var12);
         CsFjBlYQJR var11 = var10 == 0.5F
            ? new CizXnjqYkI.NRaXuCmJGC(CizXnjqYkI.NRaXuCmJGC.Type.SQRT, var7, var3, var5)
            : (
               var10 == 1.0F
                  ? var7
                  : (
                     var10 == 2.0F
                        ? new CizXnjqYkI.NRaXuCmJGC(CizXnjqYkI.NRaXuCmJGC.Type.SQUARE, var7, var3, var5)
                        : (var10 == 3.0F ? new CizXnjqYkI.NRaXuCmJGC(CizXnjqYkI.NRaXuCmJGC.Type.CUBE, var7, var3, var5) : null)
                  )
            );
         if (var11 != null) {
            return var12 >= 0.0F ? var11 : new CizXnjqYkI.NRaXuCmJGC(CizXnjqYkI.NRaXuCmJGC.Type.INVERT, var11, var3, var5);
         }
      }

      return new CizXnjqYkI.NkgsbEvyyQ(var7, this.mHyRIOmeij(var1.exponent(), var2), var3, var5);
   }

   private CsFjBlYQJR mKHyFmTMYW(BlendedNoise var1, boolean var2, double var3, double var5) {
      FbmSet var7 = this.fxwjbJexbA.computeIfAbsent(var1, var1x -> var1x.createFbmSet(this.mfVZiXFRrP()));
      double var8 = 684.412 * var1.xzScale();
      double var10 = 684.412 * var1.yScale();
      CzTYFtkXNe var12 = new CzTYFtkXNe(var7.mainNoise(), "blended main");
      CzTYFtkXNe var13 = new CzTYFtkXNe(var7.minLimitNoise(), "blended min");
      CzTYFtkXNe var14 = new CzTYFtkXNe(var7.maxLimitNoise(), "blended max");
      double var15 = var8 / var1.xzFactor();
      double var17 = var10 / var1.yFactor();
      CizXnjqYkI.NZWcGYfUjS var19 = new CizXnjqYkI.NZWcGYfUjS(
         new CizXnjqYkI.NtuRpfRepB(
            CizXnjqYkI.NtuRpfRepB.Type.ADD,
            new CizXnjqYkI.NunzfQaOWS(var12, var15, var17, var2 && !var12.volumeIsPoint(var15, var17)),
            var12.minValue() + 0.5,
            var12.maxValue() + 0.5,
            0.5
         ),
         0.0,
         1.0
      );
      return new CizXnjqYkI.NZUwyrlcbW(
         var19,
         new CizXnjqYkI.NunzfQaOWS(var13, var8, var10, var2 && !var13.volumeIsPoint(var8, var10)),
         new CizXnjqYkI.NunzfQaOWS(var14, var8, var10, var2 && !var14.volumeIsPoint(var8, var10)),
         var3,
         var5
      );
   }

   private RandomSource mfVZiXFRrP() {
      if (this.fKKCrELWaw) {
         return new LegacyRandomSource(this.seed);
      }

      try {
         return ((PositionalRandomFactory)RANDOM.get(this.fApEfljiSD)).fromHashOf(BlendedNoise.NOISE_SEED);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         throw new IllegalStateException("cannot read the world's random", var2);
      }
   }

   private CzTYFtkXNe noise(Holder<NormalNoise> var1) {
      Object var2 = var1.unwrapKey().isPresent() ? var1.unwrapKey().get() : var1;
      return this.fuzChXFqUa
         .computeIfAbsent(
            var2,
            var2x -> {
               String var3 = var1.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("inline noise");
               if (var1.is(Noises.TEMPERATURE_NETHER)) {
                  return new CzTYFtkXNe(((NormalNoise)var1.value()).createForLegacyNetherBiome(new LegacyRandomSource(this.seed)), var3);
               } else {
                  return var1.is(Noises.VEGETATION_NETHER)
                     ? new CzTYFtkXNe(((NormalNoise)var1.value()).createForLegacyNetherBiome(new LegacyRandomSource(this.seed + 1L)), var3)
                     : new CzTYFtkXNe(this.fApEfljiSD.getOrCreateNoise((ResourceKey)var1.unwrapKey().orElseThrow()), var3);
               }
            }
         );
   }

   private static DensityFunction mprgbrbjFX(DensityFunction var0) {
      DensityFunction var1 = var0;

      while (var1 instanceof HolderHolder) {
         HolderHolder var2 = (HolderHolder)var1;
         var1 = (DensityFunction)var2.function().value();
      }

      return var1;
   }

   private static int mZJMAeiHDX(Axis var0) {
      return var0 == Axis.X ? 0 : (var0 == Axis.Y ? 1 : 2);
   }

   private static Field mQgwuFhHbk() {
      try {
         Field var0 = RandomState.class.getDeclaredField("random");
         var0.setAccessible(true);
         return var0;
      } catch (ReflectiveOperationException | RuntimeException var1) {
         return null;
      }
   }
}
