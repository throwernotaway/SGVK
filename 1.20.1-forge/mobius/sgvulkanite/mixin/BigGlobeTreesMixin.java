package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p3812cd76.CSrYOqDWTg;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator", remap = false)
abstract class BigGlobeTreesMixin {
   @Inject(method = "generateStructures", at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$noStructures(WorldGenLevel var1, ChunkAccess var2, StructureManager var3, CallbackInfo var4) {
      if (CSrYOqDWTg.noting()) {
         var4.cancel();
      }
   }
}
