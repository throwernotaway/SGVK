package mobius.seedgen.p548468a6;

import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.DensityFunction.ContextProvider;
import net.minecraft.world.level.levelgen.DensityFunction.FunctionContext;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;

public record CXwsssHZTx(DensityFunction density, int top, int lowerBound, int cellHeight, double threshold, int none) implements DensityFunction {
   public static final double THRESHOLD = 0.390625;

   public static DensityFunction of(NoiseRouter var0, NoiseSettings var1) {
      return new CXwsssHZTx(var0.f_209390_(), var1.f_158688_() + var1.f_64508_(), var1.f_158688_(), var1.m_189212_(), 0.390625, Integer.MAX_VALUE);
   }

   public double m_207386_(FunctionContext var1) {
      int var2 = var1.m_207115_();
      int var3 = var1.m_207113_();

      for (int var4 = this.top; var4 >= this.lowerBound; var4 -= this.cellHeight) {
         if (this.density.m_207386_(new SinglePointContext(var2, var4, var3)) > this.threshold) {
            return var4;
         }
      }

      return this.none;
   }

   public void m_207362_(double[] var1, ContextProvider var2) {
      var2.m_207207_(var1, this);
   }

   public DensityFunction m_207456_(Visitor var1) {
      return var1.m_214017_(new CXwsssHZTx(this.density.m_207456_(var1), this.top, this.lowerBound, this.cellHeight, this.threshold, this.none));
   }

   public CXwsssHZTx withDensity(DensityFunction var1) {
      return new CXwsssHZTx(var1, this.top, this.lowerBound, this.cellHeight, this.threshold, this.none);
   }

   public double m_207402_() {
      return Math.min(this.lowerBound, this.none);
   }

   public double m_207401_() {
      return Math.max(this.top, this.none);
   }

   public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
      return DensityFunctions.m_208264_(0.0).m_214023_();
   }
}
