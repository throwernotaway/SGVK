package mobius.seedgen.p548468a6;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.ContextProvider;
import net.minecraft.world.level.levelgen.DensityFunction.FunctionContext;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type;

public final class CZJsdmWYOi {
   private static final Map<RandomState, Sampler> fuhXMJdXFI = Collections.synchronizedMap(new WeakHashMap<>());

   private CZJsdmWYOi() {
   }

   public static Sampler mfAdaGgOdd(RandomState var0) {
      Sampler var1 = fuhXMJdXFI.get(var0);
      if (var1 != null) {
         return var1;
      }

      Sampler var2;
      try {
         NoiseRouter var3 = var0.m_224578_();
         DensityFunction[] var4 = new DensityFunction[]{
            var3.f_209384_(), var3.f_224392_(), var3.f_209386_(), var3.f_209387_(), var3.f_209388_(), var3.f_209389_()
         };
         boolean var5 = false;

         for (DensityFunction var9 : var4) {
            var5 |= mrpAldAEHn(var9);
         }

         if (!var5) {
            var2 = var0.m_224579_();
         } else {
            Sampler var11 = var0.m_224579_();
            var2 = new Sampler(
               mmPGbJWHtN(var4[0]), mmPGbJWHtN(var4[1]), mmPGbJWHtN(var4[2]), mmPGbJWHtN(var4[3]), mmPGbJWHtN(var4[4]), mmPGbJWHtN(var4[5]), var11.f_207851_()
            );
         }
      } catch (RuntimeException | LinkageError var10) {
         var2 = var0.m_224579_();
      }

      fuhXMJdXFI.put(var0, var2);
      return var2;
   }

   public static boolean mrpAldAEHn(DensityFunction var0) {
      boolean[] var1 = new boolean[1];
      var0.m_207456_(var1x -> {
         String var2 = var1x.getClass().getName();
         if (!var2.startsWith("net.minecraft.") && !var2.startsWith("mobius.seedgen.") && !var2.startsWith("com.mojang.")) {
            var1[0] = true;
         }

         return var1x;
      });
      return var1[0];
   }

   private static DensityFunction mmPGbJWHtN(DensityFunction var0) {
      return var0.m_207456_(var0x -> {
         if (var0x instanceof HolderHolder var2) {
            return (DensityFunction)var2.f_208636_().m_203334_();
         } else if (var0x instanceof MarkerOrMarked var1) {
            return var1.m_207136_() == Type.FlatCache ? new CZJsdmWYOi.NkUgJyFqAA(var1.m_207056_()) : var1.m_207056_();
         } else {
            return var0x;
         }
      });
   }

   private record NkUgJyFqAA(DensityFunction wrapped) implements DensityFunction {
      public double m_207386_(FunctionContext var1) {
         return this.wrapped.m_207386_(new SinglePointContext(var1.m_207115_() & -4, 0, var1.m_207113_() & -4));
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(new CZJsdmWYOi.NkUgJyFqAA(this.wrapped.m_207456_(var1)));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         return this.wrapped.m_214023_();
      }
   }
}
