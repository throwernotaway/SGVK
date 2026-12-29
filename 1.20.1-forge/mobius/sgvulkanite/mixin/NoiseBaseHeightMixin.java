package mobius.sgvulkanite.mixin;

import mobius.seedgen.core.J17;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.pc67daf3f.CUMsyulCnK;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseBasedChunkGenerator.class)
abstract class NoiseBaseHeightMixin {
   @Inject(method = "getBaseHeight", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$seedHeight(int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5, CallbackInfoReturnable<Integer> var6) {
      int var7 = CHGMGBDNqn.mFtIFTyYnB(var1, var2, var3.m_64299_().test(Blocks.f_49990_.m_49966_()));
      if (var7 != Integer.MIN_VALUE) {
         var6.setReturnValue(J17.clamp(var7, var4.m_141937_(), var4.m_151558_() - 1 + 1));
      }

      if (!var6.isCancelled() && Thread.currentThread().getName().startsWith("SGVulkanite") && this instanceof NoiseBasedChunkGenerator var8) {
         int var10 = CUMsyulCnK.sharedBaseHeight(var8, var1, var2, var3, var4, var5);
         if (var10 != Integer.MIN_VALUE) {
            var6.setReturnValue(var10);
         }
      }
   }
}
