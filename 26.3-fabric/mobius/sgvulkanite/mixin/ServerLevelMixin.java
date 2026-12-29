package mobius.sgvulkanite.mixin;

import mobius.seedgen.p3e22e553.CywNiiXKTK;
import mobius.sgvulkanite.pf1225590.CoUFXitWzo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
   @Inject(method = "onStructureStartsAvailable", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$notFromSandboxes(ChunkAccess var1, CallbackInfo var2) {
      if (CoUFXitWzo.mYQXXjMfcI()) {
         var2.cancel();
      }
   }

   @Inject(method = "updatePOIOnBlockStateChange", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$noPlacesOfInterestFromSandboxes(BlockPos var1, BlockState var2, BlockState var3, CallbackInfo var4) {
      if (CoUFXitWzo.mYQXXjMfcI()) {
         var4.cancel();
      }
   }

   @Inject(method = "structureManager", at = @At("RETURN"), cancellable = true)
   private void sgvulkanite$standInStructures(CallbackInfoReturnable<StructureManager> var1) {
      StructureManager var2 = CywNiiXKTK.structuresWhileRunning((StructureManager)var1.getReturnValue());
      if (var2 == null) {
         var2 = CoUFXitWzo.structuresWhileStepping();
      }

      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }

   public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
      ServerLevel var4 = (ServerLevel)this;
      if (!CywNiiXKTK.running() && !CoUFXitWzo.mYQXXjMfcI() && !CoUFXitWzo.myimGhGuDR()) {
         ChunkAccess var5 = var4.getChunk(QuartPos.toSection(var1), QuartPos.toSection(var3), ChunkStatus.BIOMES, false);
         return var5 != null ? var5.getNoiseBiome(var1, var2, var3) : var4.getUncachedNoiseBiome(var1, var2, var3);
      } else {
         return var4.getUncachedNoiseBiome(var1, var2, var3);
      }
   }
}
