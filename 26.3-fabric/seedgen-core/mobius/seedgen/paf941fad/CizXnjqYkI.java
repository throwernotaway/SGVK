package mobius.seedgen.paf941fad;

import java.util.List;
import net.minecraft.util.BoundedFloatFunction;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.Interval;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DistanceMetric;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

public final class CizXnjqYkI {
   private CizXnjqYkI() {
   }

   public static CsFjBlYQJR mZIthPchQw(double var0) {
      return new CizXnjqYkI.NxxLOreVZm((float)var0);
   }

   public static CsFjBlYQJR mdATszVoat(CizXnjqYkI.NNnzuPlvkz.Type var0, CsFjBlYQJR var1, CsFjBlYQJR var2) {
      double var3 = var1.minValue();
      double var5 = var1.maxValue();
      double var7 = var2.minValue();
      double var9 = var2.maxValue();

      return switch (var0) {
         case ADD -> new CizXnjqYkI.Ap2(var0, var1, var2, var3 + var7, var5 + var9);
         case MUL -> {
            double var11 = Math.min(Math.min(var3 * var7, var3 * var9), Math.min(var5 * var7, var5 * var9));
            double var13 = Math.max(Math.max(var3 * var7, var3 * var9), Math.max(var5 * var7, var5 * var9));
            yield new CizXnjqYkI.Ap2(
               var0, var1, var2, Double.isNaN(var11) ? Double.NEGATIVE_INFINITY : var11, Double.isNaN(var13) ? Double.POSITIVE_INFINITY : var13
            );
         }
         case MIN -> new CizXnjqYkI.Ap2(var0, var1, var2, Math.min(var3, var7), Math.min(var5, var9));
         case MAX -> new CizXnjqYkI.Ap2(var0, var1, var2, Math.max(var3, var7), Math.max(var5, var9));
         case SUB -> new CizXnjqYkI.Ap2(var0, var1, var2, var3 - var9, var5 - var7);
         case DIV -> new CizXnjqYkI.Ap2(var0, var1, var2, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
      };
   }

   public static CsFjBlYQJR min(CsFjBlYQJR var0, CsFjBlYQJR var1) {
      return mdATszVoat(CizXnjqYkI.NNnzuPlvkz.Type.MIN, var0, var1);
   }

   public static CsFjBlYQJR mBEjWqnWkT(CsFjBlYQJR var0, double var1, double var3, CsFjBlYQJR var5, CsFjBlYQJR var6) {
      return new CizXnjqYkI.NTCQFBdrPB(var0, var1, var3, var5, var6, Math.min(var5.minValue(), var6.minValue()), Math.max(var5.maxValue(), var6.maxValue()));
   }

   public static CsFjBlYQJR mXKTJDkBip(CsFjBlYQJR var0, CizXnjqYkI.NRaXuCmJGC.Type var1) {
      double var2 = var0.minValue();
      double var4 = var0.maxValue();

      return switch (var1) {
         case ABS, SQUARE -> new CizXnjqYkI.NRaXuCmJGC(
            var1,
            var0,
            !(var2 >= 0.0) && !(var4 <= 0.0) ? 0.0 : Math.min(CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var2), CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var4)),
            Math.max(CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var2), CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var4))
         );
         case CUBE, SQRT, HALF_NEGATIVE, QUARTER_NEGATIVE, SQUEEZE, LOG, SIGN -> new CizXnjqYkI.NRaXuCmJGC(
            var1, var0, CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var2), CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var4)
         );
         case INVERT -> !(var2 > 0.0) && !(var4 < 0.0)
            ? new CizXnjqYkI.NRaXuCmJGC(var1, var0, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY)
            : new CizXnjqYkI.NRaXuCmJGC(var1, var0, CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var4), CizXnjqYkI.NRaXuCmJGC.apply(var1, (float)var2));
         case NEGATE -> new CizXnjqYkI.NRaXuCmJGC(var1, var0, -var4, -var2);
      };
   }

   public static double mOYZtLYZhA(CsFjBlYQJR var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.floorDiv(var1, var4);
      int var7 = Math.floorDiv(var2, var5);
      int var8 = Math.floorDiv(var3, var4);
      int var9 = var1 - var6 * var4;
      int var10 = var2 - var7 * var5;
      int var11 = var3 - var8 * var4;
      int var12 = var6 * var4;
      int var13 = var7 * var5;
      int var14 = var8 * var4;
      float var15 = muuJpCwUlZ(var0, var12, var13, var14);
      float var16 = muuJpCwUlZ(var0, var12, var13, var14 + var4);
      float var17 = muuJpCwUlZ(var0, var12 + var4, var13, var14);
      float var18 = muuJpCwUlZ(var0, var12 + var4, var13, var14 + var4);
      float var19 = 0.0F;
      float var20 = 0.0F;
      float var21 = 0.0F;
      float var22 = 0.0F;
      if (var10 != 0) {
         var19 = muuJpCwUlZ(var0, var12, var13 + var5, var14);
         var20 = muuJpCwUlZ(var0, var12, var13 + var5, var14 + var4);
         var21 = muuJpCwUlZ(var0, var12 + var4, var13 + var5, var14);
         var22 = muuJpCwUlZ(var0, var12 + var4, var13 + var5, var14 + var4);
      }

      return mDUbLHJybs(var9, var10, var11, 1.0F / var4, 1.0F / var5, var15, var17, var19, var21, var16, var18, var20, var22);
   }

   public static double mCmrNJgEFK(CsFjBlYQJR var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.floorMod(var1, var4);
      int var7 = Math.floorMod(var2, var5);
      int var8 = Math.floorMod(var3, var4);
      if (var6 == 0 && var7 == 0 && var8 == 0) {
         return var0.compute(new CsFjBlYQJR.NPPPOhyLJH(var1, var2, var3));
      }

      int var9 = var1 - var6;
      int var10 = var2 - var7;
      int var11 = var3 - var8;
      return Mth.lerp3(
         (float)var6 / var4,
         (float)var7 / var5,
         (float)var8 / var4,
         muuJpCwUlZ(var0, var9, var10, var11),
         muuJpCwUlZ(var0, var9 + var4, var10, var11),
         muuJpCwUlZ(var0, var9, var10 + var5, var11),
         muuJpCwUlZ(var0, var9 + var4, var10 + var5, var11),
         muuJpCwUlZ(var0, var9, var10, var11 + var4),
         muuJpCwUlZ(var0, var9 + var4, var10, var11 + var4),
         muuJpCwUlZ(var0, var9, var10 + var5, var11 + var4),
         muuJpCwUlZ(var0, var9 + var4, var10 + var5, var11 + var4)
      );
   }

   public static float mDUbLHJybs(
      int var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12
   ) {
      float var13 = var2 * var3;
      float var14 = var0 * var3;
      float var15 = Mth.lerp(var13, var5, var9);
      float var16 = Mth.lerp(var13, var6, var10);
      float var17 = Mth.lerp(var14, var15, var16);
      if (var1 == 0) {
         return var17;
      }

      float var18 = Mth.lerp(var13, var7, var11);
      float var19 = Mth.lerp(var13, var8, var12);
      float var20 = Mth.lerp(var14, var18, var19);
      float var21 = (var20 - var17) * var4;
      float var22 = var17;

      for (int var23 = 0; var23 < var1; var23++) {
         var22 += var21;
      }

      return var22;
   }

   private static float muuJpCwUlZ(CsFjBlYQJR var0, int var1, int var2, int var3) {
      return (float)var0.compute(new CsFjBlYQJR.NPPPOhyLJH(var1, var2, var3));
   }

   public record Ap2(CizXnjqYkI.NNnzuPlvkz.Type type, CsFjBlYQJR argument1, CsFjBlYQJR argument2, double minValue, double maxValue)
      implements CizXnjqYkI.NNnzuPlvkz {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.argument1.compute(var1);

         return switch (this.type) {
            case ADD -> var2 + (float)this.argument2.compute(var1);
            case MUL -> var2 == 0.0F ? 0.0 : var2 * (float)this.argument2.compute(var1);
            case MIN -> var2 <= this.argument2.minValue() ? var2 : Math.min(var2, (float)this.argument2.compute(var1));
            case MAX -> var2 >= this.argument2.maxValue() ? var2 : Math.max(var2, (float)this.argument2.compute(var1));
            case SUB -> var2 - (float)this.argument2.compute(var1);
            case DIV -> var2 == 0.0F ? 0.0 : var2 / (float)this.argument2.compute(var1);
         };
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.Ap2(this.type, var1.apply(this.argument1), var1.apply(this.argument2), this.minValue, this.maxValue);
      }
   }

   public enum BeardifierMarker implements CsFjBlYQJR.NuvEnaTAuq {
      INSTANCE;

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return 0.0;
      }

      @Override
      public double minValue() {
         return 0.0;
      }

      @Override
      public double maxValue() {
         return 0.0;
      }
   }

   public enum BlendAlpha implements CsFjBlYQJR.NuvEnaTAuq {
      INSTANCE;

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return 1.0;
      }

      @Override
      public double minValue() {
         return 1.0;
      }

      @Override
      public double maxValue() {
         return 1.0;
      }
   }

   public enum BlendOffset implements CsFjBlYQJR.NuvEnaTAuq {
      INSTANCE;

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return 0.0;
      }

      @Override
      public double minValue() {
         return 0.0;
      }

      @Override
      public double maxValue() {
         return 0.0;
      }
   }

   public record NCHrnaPZKU(int x, int y, int z, DistanceMetric metric) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.metric.compute(this.x - var1.blockX(), this.y - var1.blockY(), this.z - var1.blockZ());
      }

      @Override
      public double minValue() {
         return 0.0;
      }

      @Override
      public double maxValue() {
         return Double.POSITIVE_INFINITY;
      }
   }

   public record NFVawAHbqG(CubicSpline<CizXnjqYkI.NFVawAHbqG.NAyyDntcFD> spline, double minValue, double maxValue) implements CsFjBlYQJR {
      public NFVawAHbqG(CubicSpline<CizXnjqYkI.NFVawAHbqG.NAyyDntcFD> var1) {
         this(var1, var1.range().min(), var1.range().max());
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return CubicSpline.sample(this.spline, var1);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NFVawAHbqG(this.spline.mapCoordinates(var1x -> var1x.mapAll(var1)), this.minValue, this.maxValue);
      }

      public record NAyyDntcFD(CsFjBlYQJR function) implements BoundedFloatFunction<CsFjBlYQJR.NaKyUZJPwa> {
         public float apply(CsFjBlYQJR.NaKyUZJPwa var1) {
            return (float)this.function.compute(var1);
         }

         public Interval range() {
            return Interval.of((float)this.function.minValue(), (float)this.function.maxValue());
         }

         public CizXnjqYkI.NFVawAHbqG.NAyyDntcFD mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
            return new CizXnjqYkI.NFVawAHbqG.NAyyDntcFD(var1.apply(this.function));
         }
      }
   }

   public record NITnqLREoL(CzTYFtkXNe offsetNoise) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.offsetNoise.point(var1.blockZ() * 0.25, var1.blockX() * 0.25, 0.0) * 4.0F;
      }

      @Override
      public double minValue() {
         return -this.maxValue();
      }

      @Override
      public double maxValue() {
         return this.offsetNoise.maxValue() * 4.0;
      }
   }

   public record NJDiXsXHei(CzTYFtkXNe offsetNoise) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.offsetNoise.point(var1.blockX() * 0.25, var1.blockY() * 0.0, var1.blockZ() * 0.25) * 4.0F;
      }

      @Override
      public double minValue() {
         return -this.maxValue();
      }

      @Override
      public double maxValue() {
         return this.offsetNoise.maxValue() * 4.0;
      }
   }

   public record NJqqYqEVNF(int type, CsFjBlYQJR input, CsFjBlYQJR multiple, boolean byOne, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.input.compute(var1);
         if (this.byOne) {
            return round(var2, this.type);
         }

         float var3 = (float)this.multiple.compute(var1);
         return var3 == 0.0F ? var2 : round(var2 / var3, this.type) * var3;
      }

      private static float round(float var0, int var1) {
         return switch (var1) {
            case 0 -> (float)Math.floor(var0);
            case 1 -> Math.round(var0);
            case 2 -> (float)Math.ceil(var0);
            default -> var0 > 0.0F ? (float)Math.floor(var0) : (float)Math.ceil(var0);
         };
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NJqqYqEVNF(this.type, var1.apply(this.input), var1.apply(this.multiple), this.byOne, this.minValue, this.maxValue);
      }
   }

   public record NLLziVFCsX(DensitySampler sampler) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.sampler.sampleValue(SamplerContext.EMPTY_UNCACHED, var1.blockX(), var1.blockY(), var1.blockZ());
      }

      @Override
      public double minValue() {
         return -0.84375;
      }

      @Override
      public double maxValue() {
         return 0.5625;
      }
   }

   public interface NNnzuPlvkz extends CsFjBlYQJR {
      CizXnjqYkI.NNnzuPlvkz.Type type();

      CsFjBlYQJR argument1();

      CsFjBlYQJR argument2();

      enum Type {
         ADD,
         MUL,
         MIN,
         MAX,
         SUB,
         DIV;
      }
   }

   public record NOGBIFfdsx(int axis, int tiling, int from, int to, float fromValue, float toValue, float factor, double minValue, double maxValue)
      implements CsFjBlYQJR.NuvEnaTAuq {
      public static CizXnjqYkI.NOGBIFfdsx of(int var0, int var1, int var2, int var3, float var4, float var5) {
         float var6 = (var5 - var4) / (var3 - var2);
         return new CizXnjqYkI.NOGBIFfdsx(var0, var1, var2, var3, var4, var5, var6, Math.min(var4, var5), Math.max(var4, var5));
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.at(this.axis == 0 ? var1.blockX() : (this.axis == 1 ? var1.blockY() : var1.blockZ()));
      }

      public float at(int var1) {
         int var2 = this.to - this.from;

         return switch (this.tiling) {
            case 1 -> this.fromValue + Math.floorMod(var1 - this.from, var2) * this.factor;
            case 2 -> {
               int var5 = Math.floorDiv(var1 - this.from, var2);
               int var4 = var1 - this.from - var5 * var2;
               yield this.fromValue + ((var5 & 1) == 0 ? var4 : var2 - var4) * this.factor;
            }
            default -> {
               int var3 = Mth.clamp(var1, Math.min(this.from, this.to), Math.max(this.from, this.to)) - this.from;
               yield this.fromValue + var3 * this.factor;
            }
         };
      }

      public boolean clampedY() {
         return this.axis == 1 && this.tiling == 0;
      }
   }

   public interface NQhBxsmGMw extends CsFjBlYQJR {
      CizXnjqYkI.NQiqidfbHk.Type type();

      CsFjBlYQJR wrapped();
   }

   public record NQiqidfbHk(CizXnjqYkI.NQiqidfbHk.Type type, CsFjBlYQJR wrapped, int cellXz, int cellY, boolean point) implements CizXnjqYkI.NQhBxsmGMw {
      public NQiqidfbHk(CizXnjqYkI.NQiqidfbHk.Type var1, CsFjBlYQJR var2) {
         this(var1, var2, 0, 0, false);
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         if (this.type != CizXnjqYkI.NQiqidfbHk.Type.Interpolated) {
            return this.wrapped.compute(var1);
         } else {
            return this.point
               ? CizXnjqYkI.mCmrNJgEFK(this.wrapped, var1.blockX(), var1.blockY(), var1.blockZ(), this.cellXz, this.cellY)
               : CizXnjqYkI.mOYZtLYZhA(this.wrapped, var1.blockX(), var1.blockY(), var1.blockZ(), this.cellXz, this.cellY);
         }
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NQiqidfbHk(this.type, var1.apply(this.wrapped), this.cellXz, this.cellY, this.point);
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }

      public enum Type {
         Interpolated,
         FlatCache,
         Cache2D,
         CacheOnce,
         CacheAllInCell,
         BlendDensity;
      }
   }

   public record NRaXuCmJGC(CizXnjqYkI.NRaXuCmJGC.Type type, CsFjBlYQJR input, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return apply(this.type, (float)this.input.compute(var1));
      }

      public static float apply(CizXnjqYkI.NRaXuCmJGC.Type var0, float var1) {
         return switch (var0) {
            case ABS -> Math.abs(var1);
            case SQUARE -> var1 * var1;
            case CUBE -> var1 * var1 * var1;
            case SQRT -> (float)Math.sqrt(var1);
            case HALF_NEGATIVE -> var1 > 0.0F ? var1 : var1 * 0.5F;
            case QUARTER_NEGATIVE -> var1 > 0.0F ? var1 : var1 * 0.25F;
            case INVERT -> 1.0F / var1;
            case NEGATE -> -var1;
            case SQUEEZE -> {
               float var2 = Mth.clamp(var1, -1.0F, 1.0F);
               yield var2 / 2.0F - var2 * var2 * var2 / 24.0F;
            }
            case LOG -> (float)Math.log(var1);
            case SIGN -> Math.signum(var1);
         };
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NRaXuCmJGC(this.type, var1.apply(this.input), this.minValue, this.maxValue);
      }

      public enum Type {
         ABS,
         SQUARE,
         CUBE,
         SQRT,
         HALF_NEGATIVE,
         QUARTER_NEGATIVE,
         INVERT,
         NEGATE,
         SQUEEZE,
         LOG,
         SIGN;
      }
   }

   public record NTCQFBdrPB(
      CsFjBlYQJR input, double minInclusive, double maxExclusive, CsFjBlYQJR whenInRange, CsFjBlYQJR whenOutOfRange, double minValue, double maxValue
   ) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.input.compute(var1);
         return var2 >= (float)this.minInclusive && var2 < (float)this.maxExclusive ? this.whenInRange.compute(var1) : this.whenOutOfRange.compute(var1);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NTCQFBdrPB(
            var1.apply(this.input),
            this.minInclusive,
            this.maxExclusive,
            var1.apply(this.whenInRange),
            var1.apply(this.whenOutOfRange),
            this.minValue,
            this.maxValue
         );
      }
   }

   public record NUJIhkdPWM(int axis, int coordinate, CsFjBlYQJR input) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.input
            .compute(
               new CsFjBlYQJR.NPPPOhyLJH(
                  this.axis == 0 ? this.coordinate : var1.blockX(),
                  this.axis == 1 ? this.coordinate : var1.blockY(),
                  this.axis == 2 ? this.coordinate : var1.blockZ()
               )
            );
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NUJIhkdPWM(this.axis, this.coordinate, var1.apply(this.input));
      }

      @Override
      public double minValue() {
         return this.input.minValue();
      }

      @Override
      public double maxValue() {
         return this.input.maxValue();
      }
   }

   public record NVmFyGaewx(CzTYFtkXNe offsetNoise) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.offsetNoise.point(var1.blockX() * 0.25, var1.blockY() * 0.25, var1.blockZ() * 0.25) * 4.0F;
      }

      @Override
      public double minValue() {
         return -this.maxValue();
      }

      @Override
      public double maxValue() {
         return this.offsetNoise.maxValue() * 4.0;
      }
   }

   public record NYshHgoCVc(CsFjBlYQJR shiftX, CsFjBlYQJR shiftY, CsFjBlYQJR shiftZ, double xzScale, double yScale, CzTYFtkXNe noise) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         double var2 = var1.blockX() * this.xzScale + (float)this.shiftX.compute(var1);
         double var4 = this.shiftY == null ? var1.blockY() * this.yScale : var1.blockY() * this.yScale + (float)this.shiftY.compute(var1);
         double var6 = var1.blockZ() * this.xzScale + (float)this.shiftZ.compute(var1);
         return this.noise.point(var2, var4, var6);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NYshHgoCVc(
            var1.apply(this.shiftX), this.shiftY == null ? null : var1.apply(this.shiftY), var1.apply(this.shiftZ), this.xzScale, this.yScale, this.noise
         );
      }

      @Override
      public double minValue() {
         return this.noise.minValue();
      }

      @Override
      public double maxValue() {
         return this.noise.maxValue();
      }
   }

   public record NZUwyrlcbW(CsFjBlYQJR alpha, CsFjBlYQJR first, CsFjBlYQJR second, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.alpha.compute(var1);
         if (var2 == 0.0F) {
            return this.first.compute(var1);
         } else {
            return var2 == 1.0F ? this.second.compute(var1) : Mth.lerp(var2, (float)this.first.compute(var1), (float)this.second.compute(var1));
         }
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NZUwyrlcbW(var1.apply(this.alpha), var1.apply(this.first), var1.apply(this.second), this.minValue, this.maxValue);
      }
   }

   public record NZWcGYfUjS(CsFjBlYQJR input, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.input.compute(var1);
         return var2 < (float)this.minValue ? (float)this.minValue : Math.min(var2, (float)this.maxValue);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NZWcGYfUjS(var1.apply(this.input), this.minValue, this.maxValue);
      }
   }

   public record NZjOPLBOXx(Object source, DensitySampler sampler, double minValue, double maxValue) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.sampler.sampleValue(SamplerContext.EMPTY_UNCACHED, var1.blockX(), var1.blockY(), var1.blockZ());
      }
   }

   public record NcUjqZNwnP(CsFjBlYQJR input, float[] thresholds, List<CsFjBlYQJR> functions, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.input.compute(var1);

         for (int var3 = 0; var3 < this.thresholds.length; var3++) {
            if (var2 < this.thresholds[var3]) {
               return this.functions.get(var3).compute(var1);
            }
         }

         return this.functions.getLast().compute(var1);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NcUjqZNwnP(
            var1.apply(this.input), this.thresholds, this.functions.stream().map(var1::apply).toList(), this.minValue, this.maxValue
         );
      }
   }

   public record NkgsbEvyyQ(CsFjBlYQJR base, CsFjBlYQJR exponent, double minValue, double maxValue) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return (float)Math.pow((float)this.base.compute(var1), (float)this.exponent.compute(var1));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NkgsbEvyyQ(var1.apply(this.base), var1.apply(this.exponent), this.minValue, this.maxValue);
      }
   }

   public record NtuRpfRepB(CizXnjqYkI.NtuRpfRepB.Type specificType, CsFjBlYQJR input, double minValue, double maxValue, double argument)
      implements CizXnjqYkI.NNnzuPlvkz {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         float var2 = (float)this.input.compute(var1);
         return this.specificType == CizXnjqYkI.NtuRpfRepB.Type.MUL ? var2 * (float)this.argument : var2 + (float)this.argument;
      }

      @Override
      public CizXnjqYkI.NNnzuPlvkz.Type type() {
         return this.specificType == CizXnjqYkI.NtuRpfRepB.Type.MUL ? CizXnjqYkI.NNnzuPlvkz.Type.MUL : CizXnjqYkI.NNnzuPlvkz.Type.ADD;
      }

      @Override
      public CsFjBlYQJR argument1() {
         return this.input;
      }

      @Override
      public CsFjBlYQJR argument2() {
         return new CizXnjqYkI.NxxLOreVZm(this.argument);
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NtuRpfRepB(this.specificType, var1.apply(this.input), this.minValue, this.maxValue, this.argument);
      }

      public enum Type {
         MUL,
         ADD;
      }
   }

   public record NunzfQaOWS(CzTYFtkXNe noise, double xzScale, double yScale, boolean volume) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.volume
            ? this.noise.volume(var1.blockX(), var1.blockY(), var1.blockZ(), this.xzScale, this.yScale)
            : this.noise.point(var1.blockX() * this.xzScale, var1.blockY() * this.yScale, var1.blockZ() * this.xzScale);
      }

      @Override
      public double minValue() {
         return this.noise.minValue();
      }

      @Override
      public double maxValue() {
         return this.noise.maxValue();
      }
   }

   public record NwLjVPZMcL(CsFjBlYQJR density, CsFjBlYQJR upperBound, int lowerBound, int cellHeight) implements CsFjBlYQJR {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockZ();
         float var4 = (float)this.upperBound.compute(new CsFjBlYQJR.NPPPOhyLJH(var2, 0, var3));
         int var5 = Mth.floor(var4 / this.cellHeight) * this.cellHeight;
         if (var5 <= this.lowerBound) {
            return this.lowerBound;
         }

         for (int var6 = var5; var6 >= this.lowerBound; var6 -= this.cellHeight) {
            if ((float)this.density.compute(new CsFjBlYQJR.NPPPOhyLJH(var2, var6, var3)) > 0.0F) {
               return var6;
            }
         }

         return this.lowerBound;
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CizXnjqYkI.NwLjVPZMcL(var1.apply(this.density), var1.apply(this.upperBound), this.lowerBound, this.cellHeight);
      }

      @Override
      public double minValue() {
         return this.lowerBound;
      }

      @Override
      public double maxValue() {
         return Math.max(this.lowerBound, this.upperBound.maxValue());
      }
   }

   public record NxxLOreVZm(double value) implements CsFjBlYQJR.NuvEnaTAuq {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.value;
      }

      @Override
      public double minValue() {
         return this.value;
      }

      @Override
      public double maxValue() {
         return this.value;
      }
   }
}
