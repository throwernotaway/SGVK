package mobius.seedgen.p548468a6;

import java.util.function.Function;
import java.util.function.UnaryOperator;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type;

final class CfdSLBCwKV {
   private static final int fSLWjMgegG = 64;

   private CfdSLBCwKV() {
   }

   static CfdSLBCwKV.NXNJDhiGdR mIwYQfBcFq(DensityFunction var0) {
      DensityFunction var1 = mbeMBeJnBZ(var0, 0, CfdSLBCwKV::mytAdNbjAi);
      return var1 == null ? null : new CfdSLBCwKV.NXNJDhiGdR(mbeMBeJnBZ(var0, 0, CfdSLBCwKV::mXAEZlVxtB), var1);
   }

   private static DensityFunction mbeMBeJnBZ(DensityFunction var0, int var1, Function<RangeChoice, DensityFunction> var2) {
      if (var1 > 64) {
         return null;
      } else if (var0 instanceof HolderHolder var3) {
         DensityFunction var19 = mbeMBeJnBZ((DensityFunction)var3.f_208636_().m_203334_(), var1 + 1, var2);
         return var19 == null ? null : new HolderHolder(Holder.m_205709_(var19));
      } else if (var0 instanceof BlendDensity var4) {
         DensityFunction var18 = mbeMBeJnBZ(var4.m_207189_(), var1 + 1, var2);
         return var18 == null ? null : DensityFunctions.m_208389_(var18);
      } else if (var0 instanceof Marker var5) {
         DensityFunction var17 = mbeMBeJnBZ(var5.m_207056_(), var1 + 1, var2);
         return var17 == null ? null : mdxRGHbRRE(var5.m_207136_(), var17);
      } else if (var0 instanceof Clamp var6) {
         DensityFunction var16 = mbeMBeJnBZ(var6.m_207305_(), var1 + 1, var2);
         return var16 == null ? null : var16.m_208220_(var6.m_207402_(), var6.m_207401_());
      } else if (var0 instanceof Mapped var7) {
         return switch (var7.f_208654_()) {
            case CUBE -> mhymdUswRh(mbeMBeJnBZ(var7.m_207305_(), var1 + 1, var2), DensityFunction::m_208231_);
            case HALF_NEGATIVE -> mhymdUswRh(mbeMBeJnBZ(var7.m_207305_(), var1 + 1, var2), DensityFunction::m_208232_);
            case QUARTER_NEGATIVE -> mhymdUswRh(mbeMBeJnBZ(var7.m_207305_(), var1 + 1, var2), DensityFunction::m_208233_);
            case SQUEEZE -> mhymdUswRh(mbeMBeJnBZ(var7.m_207305_(), var1 + 1, var2), DensityFunction::m_208234_);
            default -> null;
         };
      } else if (var0 instanceof TwoArgumentSimpleFunction var8) {
         Type var15 = var8.m_207119_();
         DensityFunction var20 = var8.m_207185_();
         DensityFunction var12 = var8.m_207190_();
         boolean var13 = var15 == Type.MUL;
         if (!var13 || var12.m_207402_() >= 0.0) {
            DensityFunction var14 = mbeMBeJnBZ(var20, var1 + 1, var2);
            if (var14 != null) {
               return mBtDKPkQvX(var15, var14, var12);
            }
         }

         if (!var13 || var20.m_207402_() >= 0.0) {
            DensityFunction var21 = mbeMBeJnBZ(var12, var1 + 1, var2);
            if (var21 != null) {
               return mBtDKPkQvX(var15, var20, var21);
            }
         }

         return null;
      } else if (var0 instanceof RangeChoice var9) {
         if (mfvRJRdwEW(var9)) {
            return (DensityFunction)var2.apply(var9);
         }

         DensityFunction var10 = mbeMBeJnBZ(var9.f_208826_(), var1 + 1, var2);
         if (var10 != null) {
            return DensityFunctions.m_208287_(var9.f_208823_(), var9.f_208824_(), var9.f_208825_(), var10, var9.f_208827_());
         }

         DensityFunction var11 = mbeMBeJnBZ(var9.f_208827_(), var1 + 1, var2);
         return var11 == null ? null : DensityFunctions.m_208287_(var9.f_208823_(), var9.f_208824_(), var9.f_208825_(), var9.f_208826_(), var11);
      } else {
         return null;
      }
   }

   private static DensityFunction mytAdNbjAi(RangeChoice var0) {
      CndgzUuXgj.NGXcpccoKL var1 = new CndgzUuXgj.NGXcpccoKL(var0.f_208823_());
      return DensityFunctions.m_208287_(var1, var0.f_208824_(), var0.f_208825_(), var1, var0.f_208827_());
   }

   private static DensityFunction mXAEZlVxtB(RangeChoice var0) {
      CndgzUuXgj.NGXcpccoKL var1 = new CndgzUuXgj.NGXcpccoKL(var0.f_208823_());
      TwoArgumentSimpleFunction var2 = (TwoArgumentSimpleFunction)mZDeFXFKUh(var0.f_208826_());
      DensityFunction var3 = mZDeFXFKUh(var0.f_208823_());
      DensityFunction var4 = mcwPGMMqfL(mZDeFXFKUh(var2.m_207185_()), var3) ? var1 : var2.m_207185_();
      DensityFunction var5 = mcwPGMMqfL(mZDeFXFKUh(var2.m_207190_()), var3) ? var1 : var2.m_207190_();
      return DensityFunctions.m_208287_(var1, var0.f_208824_(), var0.f_208825_(), DensityFunctions.m_208375_(var4, var5), var0.f_208827_());
   }

   private static boolean mfvRJRdwEW(RangeChoice var0) {
      if (mZDeFXFKUh(var0.f_208826_()) instanceof TwoArgumentSimpleFunction var1 && var1.m_207119_() == Type.MIN) {
         DensityFunction var3 = mZDeFXFKUh(var0.f_208823_());
         return mcwPGMMqfL(mZDeFXFKUh(var1.m_207185_()), var3) || mcwPGMMqfL(mZDeFXFKUh(var1.m_207190_()), var3);
      } else {
         return false;
      }
   }

   private static DensityFunction mZDeFXFKUh(DensityFunction var0) {
      DensityFunction var1 = var0;

      while (var1 instanceof HolderHolder) {
         HolderHolder var2 = (HolderHolder)var1;
         var1 = (DensityFunction)var2.f_208636_().m_203334_();
      }

      return var1;
   }

   private static boolean mcwPGMMqfL(DensityFunction var0, DensityFunction var1) {
      return var0 == var1 || var0.equals(var1);
   }

   private static DensityFunction mdxRGHbRRE(net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type var0, DensityFunction var1) {
      return switch (var0) {
         case Interpolated -> DensityFunctions.m_208281_(var1);
         case FlatCache -> DensityFunctions.m_208361_(var1);
         case Cache2D -> DensityFunctions.m_208373_(var1);
         case CacheOnce -> DensityFunctions.m_208380_(var1);
         case CacheAllInCell -> DensityFunctions.m_208387_(var1);
         default -> throw new IllegalStateException();
      };
   }

   private static DensityFunction mhymdUswRh(DensityFunction var0, UnaryOperator<DensityFunction> var1) {
      return var0 == null ? null : var1.apply(var0);
   }

   private static DensityFunction mBtDKPkQvX(Type var0, DensityFunction var1, DensityFunction var2) {
      return switch (var0) {
         case ADD -> DensityFunctions.m_208293_(var1, var2);
         case MUL -> DensityFunctions.m_208363_(var1, var2);
         case MIN -> DensityFunctions.m_208375_(var1, var2);
         case MAX -> DensityFunctions.m_208382_(var1, var2);
         default -> throw new IllegalStateException();
      };
   }

   record NXNJDhiGdR(DensityFunction carved, DensityFunction uncut) {
   }
}
