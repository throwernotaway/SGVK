package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p0be83a4f.CGufiIhaVt;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkGenerator.class)
abstract class DecorationStructuresMixin {
   @Inject(method = "applyBiomeDecoration", at = @At("HEAD"))
   private void sgvulkanite$decorating(WorldGenLevel var1, ChunkAccess var2, StructureManager var3, CallbackInfo var4) {
      CGufiIhaVt.decorating(var3);
   }

   @Inject(method = "applyBiomeDecoration", at = @At("RETURN"))
   private void sgvulkanite$decorated(WorldGenLevel var1, ChunkAccess var2, StructureManager var3, CallbackInfo var4) {
      CGufiIhaVt.decorating(null);
   }
}
