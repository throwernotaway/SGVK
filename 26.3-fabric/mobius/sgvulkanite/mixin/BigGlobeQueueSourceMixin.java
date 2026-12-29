package mobius.sgvulkanite.mixin;

import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.features.BlockQueueStructureWorldAccess", remap = false)
abstract class BigGlobeQueueSourceMixin {
   @Inject(method = {"getChunkSource", "method_8398"}, at = @At("RETURN"), cancellable = true, require = 0)
   private void sgvulkanite$serverSource(CallbackInfoReturnable<ChunkSource> var1) {
      if (!(var1.getReturnValue() instanceof ServerChunkCache) && this instanceof WorldGenLevel var2) {
         var1.setReturnValue(var2.getLevel().getChunkSource());
      }
   }
}
