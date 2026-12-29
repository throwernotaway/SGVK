package mobius.seedgen.p53590c83;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.CubicSpline.Constant;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;

final class CMNITkNDhG {
   private final Map<CsFjBlYQJR, Integer> fyyhlClets = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, Boolean> fAXrJMlmRs = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, CsFjBlYQJR> built = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, CsFjBlYQJR> fmvwinyEFg = new IdentityHashMap<>();
   private final List<CksmDKGMlw.NYHhIcXFgx> fGChSPdbXE = new ArrayList<>();
   private final int fJtIHSAZNp;
   private static final int feBAAyPEGM = 128;
   private static final int fZHRJJzqKa = 5;

   CMNITkNDhG(int var1) {
      this.fJtIHSAZNp = Integer.numberOfTrailingZeros(Integer.highestOneBit(Math.max(1, var1)));
   }

   void mgfbxjxpMk(CsFjBlYQJR var1) {
      if (var1 != null) {
         this.count(mHsqrpwimA(var1));
      }
   }

   CsFjBlYQJR mmpxKUcAAN(CsFjBlYQJR var1) {
      return var1 == null ? null : this.mMZtTIxKcb(mHsqrpwimA(var1));
   }

   List<CksmDKGMlw.NYHhIcXFgx> mEaoJOMCpG() {
      return this.fGChSPdbXE;
   }

   private void count(CsFjBlYQJR var1) {
      if (this.fyyhlClets.merge(var1, 1, Integer::sum) <= 1) {
         for (CsFjBlYQJR var3 : children(var1)) {
            this.count(mHsqrpwimA(var3));
         }
      }
   }

   private static List<CsFjBlYQJR> children(CsFjBlYQJR var0) {
      if (var0 instanceof CXKzuUrItu.NZfFvEjyrF var4) {
         return var0 instanceof CXKzuUrItu.Column2D ? List.of() : List.of(var4.wrapped());
      } else if (var0 instanceof CizXnjqYkI.NFVawAHbqG var2) {
         ArrayList var3 = new ArrayList();
         var2.spline().forEachCoordinate(var1x -> var3.add(var1x.function()));
         return var3;
      } else {
         if (var0 instanceof CksmDKGMlw.NidtzvZmJD) {
            return List.of();
         }

         ArrayList var1 = new ArrayList();
         var0.mapChildren(var1x -> {
            var1.add(var1x);
            return var1x;
         });
         return var1;
      }
   }

   private static CsFjBlYQJR mHsqrpwimA(CsFjBlYQJR var0) {
      CsFjBlYQJR var1 = var0;

      while (var1 instanceof CizXnjqYkI.NQiqidfbHk) {
         CizXnjqYkI.NQiqidfbHk var2 = (CizXnjqYkI.NQiqidfbHk)var1;
         var1 = var2.wrapped();
      }

      return var1;
   }

   private boolean mQUVGZuzTZ(CsFjBlYQJR var1) {
      Boolean var2 = this.fAXrJMlmRs.get(var1);
      if (var2 == null) {
         var2 = this.mpoNfTHSkP(var1);
         this.fAXrJMlmRs.put(var1, var2);
      }

      return var2;
   }

   private boolean mpoNfTHSkP(CsFjBlYQJR var1) {
      if (var1 instanceof CXKzuUrItu.Column2D) {
         return true;
      } else if (var1 instanceof CXKzuUrItu.NMwmPojgrK) {
         return false;
      } else if (var1 instanceof CXKzuUrItu.NZfFvEjyrF var2) {
         return this.mQUVGZuzTZ(mHsqrpwimA(var2.wrapped()));
      } else if (var1 instanceof CizXnjqYkI.NxxLOreVZm
         || var1 instanceof CizXnjqYkI.BlendAlpha
         || var1 instanceof CizXnjqYkI.BlendOffset
         || var1 instanceof CizXnjqYkI.BeardifierMarker
         || var1 instanceof CizXnjqYkI.NLLziVFCsX
         || var1 instanceof CizXnjqYkI.NJDiXsXHei
         || var1 instanceof CizXnjqYkI.NITnqLREoL
         || var1 instanceof CizXnjqYkI.NwLjVPZMcL) {
         return true;
      } else if (var1 instanceof CizXnjqYkI.NunzfQaOWS var3) {
         return var3.yScale() == 0.0;
      } else if (var1 instanceof CizXnjqYkI.NYshHgoCVc var4) {
         return var4.yScale() == 0.0
            && this.mQUVGZuzTZ(mHsqrpwimA(var4.shiftX()))
            && (var4.shiftY() == null || this.mQUVGZuzTZ(mHsqrpwimA(var4.shiftY())))
            && this.mQUVGZuzTZ(mHsqrpwimA(var4.shiftZ()));
      } else if (var1 instanceof CizXnjqYkI.NOGBIFfdsx var5) {
         return var5.axis() != 1;
      } else if (var1 instanceof CizXnjqYkI.NUJIhkdPWM var6 && var6.axis() == 1) {
         return true;
      } else if (var1 instanceof CizXnjqYkI.NFVawAHbqG var7) {
         return this.mxxAYjPpvn(var7.spline());
      } else if (!(var1 instanceof CizXnjqYkI.NZjOPLBOXx var8)) {
         if (!(var1 instanceof CizXnjqYkI.Ap2)
            && !(var1 instanceof CizXnjqYkI.NtuRpfRepB)
            && !(var1 instanceof CizXnjqYkI.NRaXuCmJGC)
            && !(var1 instanceof CizXnjqYkI.NZWcGYfUjS)
            && !(var1 instanceof CizXnjqYkI.NTCQFBdrPB)
            && !(var1 instanceof CizXnjqYkI.NZUwyrlcbW)
            && !(var1 instanceof CizXnjqYkI.NcUjqZNwnP)
            && !(var1 instanceof CizXnjqYkI.NUJIhkdPWM)
            && !(var1 instanceof CizXnjqYkI.NkgsbEvyyQ)
            && !(var1 instanceof CizXnjqYkI.NJqqYqEVNF)) {
            return false;
         }

         for (CsFjBlYQJR var12 : children(var1)) {
            if (!this.mQUVGZuzTZ(mHsqrpwimA(var12))) {
               return false;
            }
         }

         return true;
      } else {
         return var8.source() instanceof DensityFunction var9 && (var9.domainAxes() & 2) == 0;
      }
   }

   private boolean mxxAYjPpvn(CubicSpline<?> var1) {
      if (var1 instanceof Constant) {
         return true;
      }

      if (var1 instanceof Multipoint var2 && var2.coordinate() instanceof CizXnjqYkI.NFVawAHbqG.NAyyDntcFD var3 && this.mQUVGZuzTZ(mHsqrpwimA(var3.function()))
         )
       {
         for (CubicSpline var5 : var2.values()) {
            if (!this.mxxAYjPpvn(var5)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private CsFjBlYQJR mMZtTIxKcb(CsFjBlYQJR var1) {
      CsFjBlYQJR var2 = this.built.get(var1);
      if (var2 != null) {
         return var2;
      }

      CsFjBlYQJR var3 = this.rebuild(var1);
      if (this.fyyhlClets.getOrDefault(var1, 0) > 1 && !this.mQUVGZuzTZ(var1) && mJLtWABZFh(var3)) {
         CksmDKGMlw.NYHhIcXFgx var4 = new CksmDKGMlw.NYHhIcXFgx(var3);
         this.fGChSPdbXE.add(var4);
         var3 = var4;
      }

      this.built.put(var1, var3);
      return var3;
   }

   private static boolean mJLtWABZFh(CsFjBlYQJR var0) {
      return !mGYzHYVzfW(var0);
   }

   private static boolean mGYzHYVzfW(CsFjBlYQJR var0) {
      return var0 instanceof CksmDKGMlw.NNVxXSAoSg
         || var0 instanceof CksmDKGMlw.NdCpOxaYSE
         || var0 instanceof CksmDKGMlw.NvcswlzyJv
         || var0 instanceof CksmDKGMlw.NYHhIcXFgx
         || var0 instanceof CXKzuUrItu.Column2D;
   }

   private CsFjBlYQJR mbYZdSFlcu(CsFjBlYQJR var1, boolean var2) {
      return var2 && !CksmDKGMlw.moyoGdTspd(var1) && !mGYzHYVzfW(var1) ? this.fmvwinyEFg.computeIfAbsent(var1, CksmDKGMlw.NjDOdHFPGU::new) : var1;
   }

   private CsFjBlYQJR rebuild(CsFjBlYQJR var1) {
      if (var1 instanceof CizXnjqYkI.NxxLOreVZm var2) {
         return new CksmDKGMlw.NNVxXSAoSg(var2.value());
      } else {
         if (var1 instanceof CizXnjqYkI.BlendAlpha || var1 instanceof CizXnjqYkI.BlendOffset || var1 instanceof CizXnjqYkI.BeardifierMarker) {
            return new CksmDKGMlw.NNVxXSAoSg(var1.minValue());
         }

         if (this.mQUVGZuzTZ(var1)) {
            if (var1 instanceof CXKzuUrItu.Column2D var3 && var3.quart()) {
               return var1;
            } else if (var1 instanceof CXKzuUrItu.Column2D var5) {
               CsFjBlYQJR var4 = mHsqrpwimA(var5.wrapped());
               return this.mQUVGZuzTZ(var4) ? this.mMZtTIxKcb(var4) : var1;
            } else {
               return new CksmDKGMlw.NvcswlzyJv(this.mmwqmRhFAt(var1), this.fJtIHSAZNp);
            }
         } else {
            return this.mmwqmRhFAt(var1);
         }
      }
   }

   private CsFjBlYQJR mmwqmRhFAt(CsFjBlYQJR var1) {
      if (var1 instanceof CizXnjqYkI.Ap2 var2) {
         CsFjBlYQJR var22 = this.mMZtTIxKcb(mHsqrpwimA(var2.argument1()));
         CsFjBlYQJR var24 = this.mMZtTIxKcb(mHsqrpwimA(var2.argument2()));
         boolean var27 = CksmDKGMlw.moyoGdTspd(var22) || CksmDKGMlw.moyoGdTspd(var24);
         var22 = this.mbYZdSFlcu(var22, var27);
         var24 = this.mbYZdSFlcu(var24, var27);

         return switch (var2.type()) {
            case ADD -> new CksmDKGMlw.NvWDpJIUQH(var22, var24, var2);
            case MUL -> new CksmDKGMlw.NnnXurxDdr(var22, var24, var2);
            case MIN -> new CksmDKGMlw.NORhGmZAeM(var22, var24, var2.argument2().minValue(), var2);
            case MAX -> new CksmDKGMlw.NDQQACNamE(var22, var24, var2.argument2().maxValue(), var2);
            default -> new CizXnjqYkI.Ap2(var2.type(), var22, var24, var2.minValue(), var2.maxValue());
         };
      } else if (var1 instanceof CizXnjqYkI.NtuRpfRepB var3) {
         CsFjBlYQJR var21 = this.mMZtTIxKcb(mHsqrpwimA(var3.input()));
         return var3.specificType() == CizXnjqYkI.NtuRpfRepB.Type.MUL
            ? new CksmDKGMlw.NDgRIFUpvT(var21, var3.argument(), var3)
            : new CksmDKGMlw.NnVNeDNfLs(var21, var3.argument(), var3);
      } else if (var1 instanceof CizXnjqYkI.NRaXuCmJGC var4) {
         return new CksmDKGMlw.NICGDaUEYf(var4.type(), this.mMZtTIxKcb(mHsqrpwimA(var4.input())), var4);
      } else if (var1 instanceof CizXnjqYkI.NZWcGYfUjS var5) {
         return new CksmDKGMlw.NkoWfJVqeo(this.mMZtTIxKcb(mHsqrpwimA(var5.input())), var5.minValue(), var5.maxValue(), var5);
      } else if (!(var1 instanceof CizXnjqYkI.NTCQFBdrPB var6)) {
         if (var1 instanceof CizXnjqYkI.NOGBIFfdsx var7) {
            return new CksmDKGMlw.NdCpOxaYSE(var7);
         } else if (var1 instanceof CXKzuUrItu.NiNuwUlWZs var8) {
            CsFjBlYQJR var20 = this.mMZtTIxKcb(mHsqrpwimA(var8.wrapped()));
            return var20 == var8.wrapped() ? var8 : new CksmDKGMlw.NGksfyoCkn(var8.withWrapped(var20), var20);
         } else if (var1 instanceof CXKzuUrItu.NMwmPojgrK var9) {
            CsFjBlYQJR var19 = this.mMZtTIxKcb(mHsqrpwimA(var9.wrapped()));
            return var19 == var9.wrapped() ? var9 : new CksmDKGMlw.Interpolated(var9.withWrapped(var19), var19);
         } else if (var1 instanceof CXKzuUrItu.NNKuPkHLmx var10) {
            CsFjBlYQJR var18 = this.mMZtTIxKcb(mHsqrpwimA(var10.wrapped()));
            return var18 == var10.wrapped() ? var10 : new CksmDKGMlw.NYHhIcXFgx(var18);
         } else if (var1 instanceof CizXnjqYkI.NFVawAHbqG var11) {
            return new CizXnjqYkI.NFVawAHbqG(
               var11.spline().mapCoordinates(var1x -> new CizXnjqYkI.NFVawAHbqG.NAyyDntcFD(this.mMZtTIxKcb(mHsqrpwimA(var1x.function())))),
               var11.minValue(),
               var11.maxValue()
            );
         } else {
            return !(var1 instanceof CksmDKGMlw.NidtzvZmJD) && !(var1 instanceof CXKzuUrItu.NZfFvEjyrF)
               ? var1.mapChildren(var1x -> this.mMZtTIxKcb(mHsqrpwimA(var1x)))
               : var1;
         }
      } else {
         CsFjBlYQJR var12 = this.mMZtTIxKcb(mHsqrpwimA(var6.input()));
         CsFjBlYQJR var13 = this.mMZtTIxKcb(mHsqrpwimA(var6.whenInRange()));
         CsFjBlYQJR var14 = this.mMZtTIxKcb(mHsqrpwimA(var6.whenOutOfRange()));
         boolean var15 = CksmDKGMlw.moyoGdTspd(var12) || CksmDKGMlw.moyoGdTspd(var13) || CksmDKGMlw.moyoGdTspd(var14);
         boolean var16 = var13 == var12;
         var12 = this.mbYZdSFlcu(var12, var15);
         var14 = this.mbYZdSFlcu(var14, var15);
         return var16
            ? new CksmDKGMlw.NdPKpGQkxz(var12, var6.minInclusive(), var6.maxExclusive(), var14, var6)
            : new CksmDKGMlw.NexwdWiGwm(var12, var6.minInclusive(), var6.maxExclusive(), this.mbYZdSFlcu(var13, var15), var14, var6);
      }
   }

   static String mHpDBjQFvV(String var0, CsFjBlYQJR var1, CsFjBlYQJR var2, int var3, int var4, CJmkkotuUV var5) {
      if (var1 != null && var2 != null) {
         for (int var6 = 0; var6 < 128; var6++) {
            int var7 = (var6 * 7919 % 4001 - 2000) * 13 + (var6 & 3);
            int var8 = (var6 * 104729 % 3989 - 1994) * 11 + (var6 >> 2 & 3) * 4;

            for (int var9 = var3; var9 < var4; var9 += 5 + (var6 & 7)) {
               var5.set(var7, var9, var8);
               boolean var10 = CksmDKGMlw.solid(var1, var5);
               double var11 = var2.compute(var5);
               double var13 = var1.compute(var5);
               if (Double.doubleToLongBits(var11) != Double.doubleToLongBits(var13) && var11 != var13) {
                  return var0 + " at " + var7 + ", " + var9 + ", " + var8 + ": " + var13 + " where " + var11 + " was expected";
               }

               if (var10 != var11 > 0.0) {
                  return var0 + " at " + var7 + ", " + var9 + ", " + var8 + ": called " + (var10 ? "solid" : "air") + " where the density is " + var11;
               }
            }
         }

         return null;
      } else {
         return var1 == var2 ? null : var0 + " is missing on one side";
      }
   }
}
