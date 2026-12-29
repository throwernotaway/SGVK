package mobius.sgvulkanite.mixin.worldgen;

import mobius.sgvulkanite.p0be83a4f.CeIGZEhBUM;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunction.ContextProvider;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net.minecraft.world.level.levelgen.DensityFunctions$Ap2")
public abstract class Ap2Mixin {
   @Shadow
   @Final
   private Type f_208397_;
   @Shadow
   @Final
   private DensityFunction f_208398_;
   @Shadow
   @Final
   private DensityFunction f_208399_;

   @Overwrite
   public void m_207362_(double[] var1, ContextProvider var2) {
      this.f_208398_.m_207362_(var1, var2);
      Type var3 = this.f_208397_;
      if (var3 == Type.ADD) {
         CeIGZEhBUM var4 = CeIGZEhBUM.get();
         double[] var5 = var4.mBkUBNRhXO(var1.length);

         try {
            this.f_208399_.m_207362_(var5, var2);

            for (int var6 = 0; var6 < var1.length; var6++) {
               var1[var6] += var5[var6];
            }
         } finally {
            var4.mHmrnOaKut();
         }
      } else if (var3 == Type.MUL) {
         for (int var11 = 0; var11 < var1.length; var11++) {
            double var14 = var1[var11];
            var1[var11] = var14 == 0.0 ? 0.0 : var14 * this.f_208399_.m_207386_(var2.m_207263_(var11));
         }
      } else if (var3 == Type.MIN) {
         double var12 = this.f_208399_.m_207402_();

         for (int var15 = 0; var15 < var1.length; var15++) {
            double var7 = var1[var15];
            var1[var15] = var7 < var12 ? var7 : Math.min(var7, this.f_208399_.m_207386_(var2.m_207263_(var15)));
         }
      } else {
         double var13 = this.f_208399_.m_207401_();

         for (int var16 = 0; var16 < var1.length; var16++) {
            double var17 = var1[var16];
            var1[var16] = var17 > var13 ? var17 : Math.max(var17, this.f_208399_.m_207386_(var2.m_207263_(var16)));
         }
      }
   }
}
