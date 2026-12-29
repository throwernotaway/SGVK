package mobius.sgvulkanite.mixin;

import mobius.seedgen.p3e22e553.CMAbmpcerI;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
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
      int var7 = CsHtdNXnNq.mmgwURBIbP(var1, var2, var3.isOpaque().test(Blocks.WATER.defaultBlockState()));
      if (var7 != Integer.MIN_VALUE) {
         var6.setReturnValue(Math.clamp(var7, var4.getMinY(), var4.getMaxY() + 1));
      }

      if (!var6.isCancelled() && Thread.currentThread().getName().startsWith("SGVulkanite") && this instanceof NoiseBasedChunkGenerator var8) {
         int var10 = CMAbmpcerI.sharedBaseHeight(var8, var1, var2, var3, var4, var5);
         if (var10 != Integer.MIN_VALUE) {
            var6.setReturnValue(var10);
         }
      }
   }
}
