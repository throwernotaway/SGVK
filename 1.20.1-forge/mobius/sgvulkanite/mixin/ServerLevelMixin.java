package mobius.sgvulkanite.mixin;

import mobius.seedgen.pc67daf3f.CXOhJwZCHw;
import mobius.sgvulkanite.p0be83a4f.CGufiIhaVt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
   @Inject(method = "onStructureStartsAvailable", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$notFromSandboxes(ChunkAccess var1, CallbackInfo var2) {
      if (CGufiIhaVt.mkWbjqCMTC()) {
         var2.cancel();
      }
   }

   @Inject(method = "onBlockStateChange", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$noPlacesOfInterestFromSandboxes(BlockPos var1, BlockState var2, BlockState var3, CallbackInfo var4) {
      if (CGufiIhaVt.mkWbjqCMTC()) {
         var4.cancel();
      }
   }

   @Inject(method = "structureManager", at = @At("RETURN"), cancellable = true)
   private void sgvulkanite$standInStructures(CallbackInfoReturnable<StructureManager> var1) {
      StructureManager var2 = CXOhJwZCHw.structuresWhileRunning((StructureManager)var1.getReturnValue());
      if (var2 == null) {
         var2 = CGufiIhaVt.structuresWhileStepping();
      }

      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }

   public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
      ServerLevel var4 = (ServerLevel)this;
      if (!CXOhJwZCHw.running() && !CGufiIhaVt.mkWbjqCMTC() && !CGufiIhaVt.mggLifhQfD()) {
         ChunkAccess var5 = var4.m_6522_(QuartPos.m_175406_(var1), QuartPos.m_175406_(var3), ChunkStatus.f_62317_, false);
         return var5 != null ? var5.m_203495_(var1, var2, var3) : var4.m_203675_(var1, var2, var3);
      } else {
         return var4.m_203675_(var1, var2, var3);
      }
   }
}
