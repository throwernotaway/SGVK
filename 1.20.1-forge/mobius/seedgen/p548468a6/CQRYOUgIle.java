package mobius.seedgen.p548468a6;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import mobius.seedgen.core.compat.WorldgenCompat;
import net.minecraft.core.Holder;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.Ap2;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendAlpha;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendOffset;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.Constant;
import net.minecraft.world.level.levelgen.DensityFunctions.EndIslandDensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker;
import net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd;
import net.minecraft.world.level.levelgen.DensityFunctions.Noise;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftA;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftB;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftedNoise;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline;
import net.minecraft.world.level.levelgen.DensityFunctions.YClampedGradient;
import net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd.Type;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline.Coordinate;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;

final class CQRYOUgIle {
   private final Map<DensityFunction, Integer> fzIqtYeHRB = new IdentityHashMap<>();
   private final Map<DensityFunction, Boolean> fyGckzAJgE = new IdentityHashMap<>();
   private final Map<DensityFunction, DensityFunction> built = new IdentityHashMap<>();
   private final Map<DensityFunction, DensityFunction> fVHYRLoZWO = new IdentityHashMap<>();
   private final List<CaCuEFYWTm.NcORqhnXNV> fajyHwmpDd = new ArrayList<>();
   private final int fFVCidVTkf;
   private static final int fqLqdpcyZJ = 128;
   private static final int fPfzufrKSt = 5;

   CQRYOUgIle(int var1) {
      this.fFVCidVTkf = Integer.numberOfTrailingZeros(Integer.highestOneBit(Math.max(1, var1)));
   }

   void mWOWVxmwXI(DensityFunction var1) {
      if (var1 != null) {
         this.count(mrZrUgZUAh(var1));
      }
   }

   DensityFunction mUASXtWcmS(DensityFunction var1) {
      return var1 == null ? null : this.mcZlPXPxFL(mrZrUgZUAh(var1));
   }

   List<CaCuEFYWTm.NcORqhnXNV> mpowTkkbED() {
      return this.fajyHwmpDd;
   }

   private void count(DensityFunction var1) {
      if (this.fzIqtYeHRB.merge(var1, 1, Integer::sum) <= 1) {
         for (DensityFunction var3 : mMoIXXxEuL(var1)) {
            this.count(mrZrUgZUAh(var3));
         }
      }
   }

   private static List<DensityFunction> mMoIXXxEuL(DensityFunction var0) {
      if (var0 instanceof Ap2 var1) {
         return List.of(var1.m_207185_(), var1.m_207190_());
      } else if (var0 instanceof MulOrAdd var2) {
         return List.of(var2.m_207305_());
      } else if (var0 instanceof Mapped var3) {
         return List.of(var3.m_207305_());
      } else if (var0 instanceof Clamp var4) {
         return List.of(var4.m_207305_());
      } else if (var0 instanceof RangeChoice var5) {
         return List.of(var5.f_208823_(), var5.f_208826_(), var5.f_208827_());
      } else {
         return var0 instanceof CndgzUuXgj.NNyUQpJKqX var6 && !(var0 instanceof CndgzUuXgj.Column2D) ? List.of(var6.wrapped()) : List.of();
      }
   }

   private static DensityFunction mrZrUgZUAh(DensityFunction var0) {
      DensityFunction var1 = var0;

      while (true) {
         while (var1 instanceof HolderHolder) {
            HolderHolder var2 = (HolderHolder)var1;
            var1 = (DensityFunction)var2.f_208636_().m_203334_();
         }

         if (var1 instanceof Marker var3) {
            var1 = var3.m_207056_();
         } else {
            if (!(var1 instanceof BlendDensity var4)) {
               return var1;
            }

            var1 = var4.m_207189_();
         }
      }
   }

   private boolean mfztYnxnNl(DensityFunction var1) {
      Boolean var2 = this.fyGckzAJgE.get(var1);
      if (var2 == null) {
         var2 = this.msBeYbUvSj(var1);
         this.fyGckzAJgE.put(var1, var2);
      }

      return var2;
   }

   private boolean msBeYbUvSj(DensityFunction var1) {
      if (var1 instanceof CndgzUuXgj.Column2D) {
         return true;
      } else if (var1 instanceof CndgzUuXgj.NblGgXSoGL) {
         return false;
      } else if (var1 instanceof CndgzUuXgj.NNyUQpJKqX var2) {
         return this.mfztYnxnNl(mrZrUgZUAh(var2.wrapped()));
      } else if (var1 instanceof Constant
         || var1 instanceof BlendAlpha
         || var1 instanceof BlendOffset
         || var1 instanceof BeardifierMarker
         || var1 instanceof EndIslandDensityFunction
         || var1 instanceof ShiftA
         || var1 instanceof ShiftB) {
         return true;
      } else if (var1 instanceof Noise var3) {
         return var3.f_208789_() == 0.0;
      } else if (!(var1 instanceof ShiftedNoise var4)) {
         if (var1 instanceof Spline var5) {
            return this.mNarmrQLog(var5.f_211702_());
         } else {
            if (!(var1 instanceof Ap2)
               && !(var1 instanceof MulOrAdd)
               && !(var1 instanceof Mapped)
               && !(var1 instanceof Clamp)
               && !(var1 instanceof RangeChoice)) {
               return false;
            }

            for (DensityFunction var7 : mMoIXXxEuL(var1)) {
               if (!this.mfztYnxnNl(mrZrUgZUAh(var7))) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var4.f_208928_() == 0.0
            && this.mfztYnxnNl(mrZrUgZUAh(var4.f_208924_()))
            && this.mfztYnxnNl(mrZrUgZUAh(var4.f_208925_()))
            && this.mfztYnxnNl(mrZrUgZUAh(var4.f_208926_()));
      }
   }

   private boolean mNarmrQLog(CubicSpline<?, ?> var1) {
      if (var1 instanceof net.minecraft.util.CubicSpline.Constant) {
         return true;
      }

      if (var1 instanceof Multipoint var2
         && var2.f_184319_() instanceof Coordinate var3
         && this.mfztYnxnNl(mrZrUgZUAh((DensityFunction)var3.f_224122_().m_203334_()))) {
         for (CubicSpline var5 : var2.f_184321_()) {
            if (!this.mNarmrQLog(var5)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private DensityFunction mcZlPXPxFL(DensityFunction var1) {
      DensityFunction var2 = this.built.get(var1);
      if (var2 != null) {
         return var2;
      }

      DensityFunction var3 = this.mTUzigIMeM(var1);
      if (this.fzIqtYeHRB.getOrDefault(var1, 0) > 1 && !this.mfztYnxnNl(var1) && mVEVtoivBA(var3)) {
         CaCuEFYWTm.NcORqhnXNV var4 = new CaCuEFYWTm.NcORqhnXNV(var3);
         this.fajyHwmpDd.add(var4);
         var3 = var4;
      }

      this.built.put(var1, var3);
      return var3;
   }

   private static boolean mVEVtoivBA(DensityFunction var0) {
      return !mqdNZGFPaM(var0);
   }

   private static boolean mqdNZGFPaM(DensityFunction var0) {
      return var0 instanceof CaCuEFYWTm.NtUJdshDZz
         || var0 instanceof CaCuEFYWTm.NWGlEoIxrq
         || var0 instanceof CaCuEFYWTm.NszobHxZis
         || var0 instanceof CaCuEFYWTm.NcORqhnXNV
         || var0 instanceof CndgzUuXgj.Column2D;
   }

   private DensityFunction mgyxfAKYVM(DensityFunction var1, boolean var2) {
      return var2 && !CaCuEFYWTm.mSApvWoMhf(var1) && !mqdNZGFPaM(var1) ? this.fVHYRLoZWO.computeIfAbsent(var1, CaCuEFYWTm.NAUeUxhrWf::new) : var1;
   }

   private DensityFunction mTUzigIMeM(DensityFunction var1) {
      if (var1 instanceof Constant var2) {
         return new CaCuEFYWTm.NtUJdshDZz(var2.f_208607_());
      } else if (var1 instanceof BlendAlpha || var1 instanceof BlendOffset || var1 instanceof BeardifierMarker) {
         return new CaCuEFYWTm.NtUJdshDZz(var1.m_207402_());
      } else if (!this.mfztYnxnNl(var1)) {
         return this.mrbcfofZeu(var1);
      } else if (var1 instanceof CndgzUuXgj.Column2D var3 && var3.quart()) {
         return var1;
      } else if (var1 instanceof CndgzUuXgj.Column2D var6) {
         DensityFunction var4 = mrZrUgZUAh(var6.wrapped());
         return this.mfztYnxnNl(var4) ? this.mcZlPXPxFL(var4) : var1;
      } else {
         DensityFunction var5 = !(var1 instanceof Ap2)
               && !(var1 instanceof MulOrAdd)
               && !(var1 instanceof Mapped)
               && !(var1 instanceof Clamp)
               && !(var1 instanceof RangeChoice)
               && !(var1 instanceof Spline)
            ? var1
            : this.mrbcfofZeu(var1);
         return new CaCuEFYWTm.NszobHxZis(var5, this.fFVCidVTkf);
      }
   }

   private DensityFunction mrbcfofZeu(DensityFunction var1) {
      if (var1 instanceof Ap2 var2) {
         DensityFunction var24 = this.mcZlPXPxFL(mrZrUgZUAh(var2.m_207185_()));
         DensityFunction var26 = this.mcZlPXPxFL(mrZrUgZUAh(var2.m_207190_()));
         boolean var29 = CaCuEFYWTm.mSApvWoMhf(var24) || CaCuEFYWTm.mSApvWoMhf(var26);
         var24 = this.mgyxfAKYVM(var24, var29);
         var26 = this.mgyxfAKYVM(var26, var29);

         return switch (var2.m_207119_()) {
            case ADD -> new CaCuEFYWTm.NcJFfFcyHF(var24, var26, var2);
            case MUL -> new CaCuEFYWTm.NXAdPraPfG(var24, var26, var2);
            case MIN -> new CaCuEFYWTm.NEkBlSQXDk(var24, var26, var2.m_207190_().m_207402_(), var2);
            case MAX -> new CaCuEFYWTm.NSRnVKhdqP(var24, var26, var2.m_207190_().m_207401_(), var2);
            default -> throw new IllegalStateException();
         };
      } else if (var1 instanceof MulOrAdd var3) {
         DensityFunction var23 = this.mcZlPXPxFL(mrZrUgZUAh(var3.m_207305_()));
         return var3.f_208746_() == Type.MUL
            ? new CaCuEFYWTm.NeBFyCVYjk(var23, var3.f_208750_(), var3)
            : new CaCuEFYWTm.NNOcKQscFI(var23, var3.f_208750_(), var3);
      } else if (var1 instanceof Mapped var4) {
         return new CaCuEFYWTm.NSiDhzMunj(var4.f_208654_(), this.mcZlPXPxFL(mrZrUgZUAh(var4.m_207305_())), var4);
      } else if (var1 instanceof Clamp var5) {
         return new CaCuEFYWTm.NMVxYGATsO(this.mcZlPXPxFL(mrZrUgZUAh(var5.m_207305_())), var5.m_207402_(), var5.m_207401_(), var5);
      } else if (!(var1 instanceof RangeChoice var6)) {
         if (var1 instanceof YClampedGradient var7) {
            return new CaCuEFYWTm.NWGlEoIxrq(var7);
         } else if (var1 instanceof BlendedNoise var8 && var8.getClass() == BlendedNoise.class && WorldgenCompat.farlandsMod() == null) {
            CaCuEFYWTm.NDMAnwfcjn var22 = CaCuEFYWTm.NDMAnwfcjn.of(var8);
            return var22 == null ? var1 : var22;
         } else if (var1 instanceof CndgzUuXgj.NVMTDvhVEO var9) {
            DensityFunction var21 = this.mcZlPXPxFL(mrZrUgZUAh(var9.wrapped()));
            return (DensityFunction)(var21 == var9.wrapped() ? var9 : new CaCuEFYWTm.NHuwhHCfdY(var9.withWrapped(var21), var21));
         } else if (var1 instanceof CndgzUuXgj.NblGgXSoGL var10) {
            DensityFunction var20 = this.mcZlPXPxFL(mrZrUgZUAh(var10.wrapped()));
            return (DensityFunction)(var20 == var10.wrapped() ? var10 : new CaCuEFYWTm.NCCLXrJMLl(var10.withWrapped(var20), var20));
         } else if (var1 instanceof CndgzUuXgj.NJeXHepmyo var11) {
            DensityFunction var19 = this.mcZlPXPxFL(mrZrUgZUAh(var11.wrapped()));
            return (DensityFunction)(var19 == var11.wrapped() ? var11 : new CaCuEFYWTm.NcORqhnXNV(var19));
         } else {
            return (DensityFunction)(var1 instanceof Spline var12
               ? new Spline(
                  var12.f_211702_()
                     .m_211396_(var1x -> new Coordinate(Holder.m_205709_(this.mcZlPXPxFL(mrZrUgZUAh((DensityFunction)var1x.f_224122_().m_203334_())))))
               )
               : var1);
         }
      } else {
         DensityFunction var13 = this.mcZlPXPxFL(mrZrUgZUAh(var6.f_208823_()));
         DensityFunction var14 = this.mcZlPXPxFL(mrZrUgZUAh(var6.f_208826_()));
         DensityFunction var15 = this.mcZlPXPxFL(mrZrUgZUAh(var6.f_208827_()));
         boolean var16 = CaCuEFYWTm.mSApvWoMhf(var13) || CaCuEFYWTm.mSApvWoMhf(var14) || CaCuEFYWTm.mSApvWoMhf(var15);
         boolean var17 = var14 == var13;
         var13 = this.mgyxfAKYVM(var13, var16);
         var15 = this.mgyxfAKYVM(var15, var16);
         return var17
            ? new CaCuEFYWTm.NHZdKEeSqJ(var13, var6.f_208824_(), var6.f_208825_(), var15, var6)
            : new CaCuEFYWTm.NxkFcjMYNK(var13, var6.f_208824_(), var6.f_208825_(), this.mgyxfAKYVM(var14, var16), var15, var6);
      }
   }

   static String muvWcBdCoA(String var0, DensityFunction var1, DensityFunction var2, int var3, int var4, CxOlFdheOc var5) {
      if (var1 != null && var2 != null) {
         for (int var6 = 0; var6 < 128; var6++) {
            int var7 = (var6 * 7919 % 4001 - 2000) * 13 + (var6 & 3);
            int var8 = (var6 * 104729 % 3989 - 1994) * 11 + (var6 >> 2 & 3) * 4;

            for (int var9 = var3; var9 < var4; var9 += 5 + (var6 & 7)) {
               var5.set(var7, var9, var8);
               boolean var10 = CaCuEFYWTm.solid(var1, var5);
               double var11 = var2.m_207386_(var5);
               double var13 = var1.m_207386_(var5);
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
