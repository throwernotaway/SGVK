package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.util.WorldOrChunk$WorldDelegator", remap = false)
abstract class BigGlobeFeatureSourceMixin {
   @WrapOperation(
      method = "placeFeature",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/WorldGenLevel;getChunkSource()Lnet/minecraft/world/level/chunk/ChunkSource;"),
      require = 0
   )
   private ChunkSource sgvulkanite$serverSource(WorldGenLevel var1, Operation<ChunkSource> var2) {
      ChunkSource var3 = (ChunkSource)var2.call(new Object[]{var1});
      return (ChunkSource)(var3 instanceof ServerChunkCache ? var3 : var1.getLevel().getChunkSource());
   }

   @WrapOperation(
      method = "placeFeature",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5281;method_8398()Lnet/minecraft/class_2802;"),
      require = 0
   )
   private ChunkSource sgvulkanite$serverSourceReleased(WorldGenLevel var1, Operation<ChunkSource> var2) {
      ChunkSource var3 = (ChunkSource)var2.call(new Object[]{var1});
      return (ChunkSource)(var3 instanceof ServerChunkCache ? var3 : var1.getLevel().getChunkSource());
   }
}
