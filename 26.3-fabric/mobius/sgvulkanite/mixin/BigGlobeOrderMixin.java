package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p9defe60e.ChCSiLgVZR;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.blockEntities.DelayedGenerationBlockEntity", remap = false)
abstract class BigGlobeOrderMixin {
   @Inject(
      method = "tick",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/levelgen/feature/Feature;place(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;)Z"
      ),
      require = 0
   )
   private void sgvulkanite$order(CallbackInfo var1) {
      ChCSiLgVZR.ticked(this);
   }
}
