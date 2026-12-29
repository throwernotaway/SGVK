package mobius.seedgen.p53590c83;

import java.util.function.Function;
import java.util.function.UnaryOperator;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;

final class CZtMUtyHaE {
   private static final int ffFQtFKhaN = 64;

   private CZtMUtyHaE() {
   }

   static CZtMUtyHaE.NXmUaQsTTc mxyjhaLacY(CsFjBlYQJR var0) {
      CsFjBlYQJR var1 = mZBlpCFmxJ(var0, 0, CZtMUtyHaE::mPfheBJrtd);
      return var1 == null ? null : new CZtMUtyHaE.NXmUaQsTTc(mZBlpCFmxJ(var0, 0, CZtMUtyHaE::mjrDIHZQhY), var1);
   }

   private static CsFjBlYQJR mZBlpCFmxJ(CsFjBlYQJR var0, int var1, Function<CizXnjqYkI.NTCQFBdrPB, CsFjBlYQJR> var2) {
      if (var1 > 64) {
         return null;
      } else if (var0 instanceof CizXnjqYkI.NQiqidfbHk var3) {
         CsFjBlYQJR var15 = mZBlpCFmxJ(var3.wrapped(), var1 + 1, var2);
         return var15 == null ? null : new CizXnjqYkI.NQiqidfbHk(var3.type(), var15, var3.cellXz(), var3.cellY(), var3.point());
      } else if (var0 instanceof CizXnjqYkI.NZWcGYfUjS var4) {
         CsFjBlYQJR var14 = mZBlpCFmxJ(var4.input(), var1 + 1, var2);
         return var14 == null ? null : new CizXnjqYkI.NZWcGYfUjS(var14, var4.minValue(), var4.maxValue());
      } else if (var0 instanceof CizXnjqYkI.NRaXuCmJGC var5) {
         return switch (var5.type()) {
            case CUBE, HALF_NEGATIVE, QUARTER_NEGATIVE, SQUEEZE, INVERT -> mlpkyMgEcQ(
               mZBlpCFmxJ(var5.input(), var1 + 1, var2), var1x -> CizXnjqYkI.mXKTJDkBip(var1x, var5.type())
            );
            default -> null;
         };
      } else if (var0 instanceof CizXnjqYkI.NNnzuPlvkz var6) {
         CizXnjqYkI.NNnzuPlvkz.Type var13 = var6.type();
         CsFjBlYQJR var16 = var6.argument1();
         CsFjBlYQJR var10 = var6.argument2();
         boolean var11 = var13 == CizXnjqYkI.NNnzuPlvkz.Type.MUL;
         if (!var11 || var10.minValue() >= 0.0) {
            CsFjBlYQJR var12 = mZBlpCFmxJ(var16, var1 + 1, var2);
            if (var12 != null) {
               return mCcsGdKIiX(var13, var12, var10);
            }
         }

         if (!var11 || var16.minValue() >= 0.0) {
            CsFjBlYQJR var17 = mZBlpCFmxJ(var10, var1 + 1, var2);
            if (var17 != null) {
               return mCcsGdKIiX(var13, var16, var17);
            }
         }

         return null;
      } else if (var0 instanceof CizXnjqYkI.NTCQFBdrPB var7) {
         if (menDjWnmSL(var7)) {
            return (CsFjBlYQJR)var2.apply(var7);
         }

         CsFjBlYQJR var8 = mZBlpCFmxJ(var7.whenInRange(), var1 + 1, var2);
         if (var8 != null) {
            return CizXnjqYkI.mBEjWqnWkT(var7.input(), var7.minInclusive(), var7.maxExclusive(), var8, var7.whenOutOfRange());
         }

         CsFjBlYQJR var9 = mZBlpCFmxJ(var7.whenOutOfRange(), var1 + 1, var2);
         return var9 == null ? null : CizXnjqYkI.mBEjWqnWkT(var7.input(), var7.minInclusive(), var7.maxExclusive(), var7.whenInRange(), var9);
      } else {
         return null;
      }
   }

   private static CsFjBlYQJR mPfheBJrtd(CizXnjqYkI.NTCQFBdrPB var0) {
      CXKzuUrItu.NWiFeLLTUa var1 = new CXKzuUrItu.NWiFeLLTUa(var0.input());
      return CizXnjqYkI.mBEjWqnWkT(var1, var0.minInclusive(), var0.maxExclusive(), var1, var0.whenOutOfRange());
   }

   private static CsFjBlYQJR mjrDIHZQhY(CizXnjqYkI.NTCQFBdrPB var0) {
      CXKzuUrItu.NWiFeLLTUa var1 = new CXKzuUrItu.NWiFeLLTUa(var0.input());
      CizXnjqYkI.NNnzuPlvkz var2 = (CizXnjqYkI.NNnzuPlvkz)mSnBDvjfqC(var0.whenInRange());
      CsFjBlYQJR var3 = mSnBDvjfqC(var0.input());
      CsFjBlYQJR var4 = mBoTIgZXJH(mSnBDvjfqC(var2.argument1()), var3) ? var1 : var2.argument1();
      CsFjBlYQJR var5 = mBoTIgZXJH(mSnBDvjfqC(var2.argument2()), var3) ? var1 : var2.argument2();
      return CizXnjqYkI.mBEjWqnWkT(var1, var0.minInclusive(), var0.maxExclusive(), CizXnjqYkI.min(var4, var5), var0.whenOutOfRange());
   }

   private static boolean menDjWnmSL(CizXnjqYkI.NTCQFBdrPB var0) {
      if (mSnBDvjfqC(var0.whenInRange()) instanceof CizXnjqYkI.NNnzuPlvkz var1 && var1.type() == CizXnjqYkI.NNnzuPlvkz.Type.MIN) {
         CsFjBlYQJR var3 = mSnBDvjfqC(var0.input());
         return mBoTIgZXJH(mSnBDvjfqC(var1.argument1()), var3) || mBoTIgZXJH(mSnBDvjfqC(var1.argument2()), var3);
      } else {
         return false;
      }
   }

   private static CsFjBlYQJR mSnBDvjfqC(CsFjBlYQJR var0) {
      return var0;
   }

   private static boolean mBoTIgZXJH(CsFjBlYQJR var0, CsFjBlYQJR var1) {
      return var0 == var1 || var0.equals(var1);
   }

   private static CsFjBlYQJR mlpkyMgEcQ(CsFjBlYQJR var0, UnaryOperator<CsFjBlYQJR> var1) {
      return var0 == null ? null : var1.apply(var0);
   }

   private static CsFjBlYQJR mCcsGdKIiX(CizXnjqYkI.NNnzuPlvkz.Type var0, CsFjBlYQJR var1, CsFjBlYQJR var2) {
      return CizXnjqYkI.mdATszVoat(var0, var1, var2);
   }

   record NXmUaQsTTc(CsFjBlYQJR carved, CsFjBlYQJR uncut) {
   }
}
