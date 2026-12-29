package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {
   @Inject(method = "unload", at = @At("HEAD"))
   private void sgvulkanite$unload(LevelChunk var1, CallbackInfo var2) {
      SGVulkanite.chunkLeaving((ClientLevel)this, var1);
   }

   @Inject(method = "sendBlockUpdated", at = @At("HEAD"))
   private void sgvulkanite$blockChanged(BlockPos var1, BlockState var2, BlockState var3, int var4, CallbackInfo var5) {
      SGVulkanite.touchChunk((ClientLevel)this, var1.getX() >> 4, var1.getZ() >> 4);
   }

   @Inject(method = "setSectionRangeDirty", at = @At("HEAD"))
   private void sgvulkanite$rangeChanged(int var1, int var2, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      if (!SGVulkanite.remeshing) {
         for (int var8 = var1; var8 <= var4; var8++) {
            for (int var9 = var3; var9 <= var6; var9++) {
               SGVulkanite.touchChunk((ClientLevel)this, var8, var9);
            }
         }
      }
   }

   @Inject(method = "setSectionDirtyWithNeighbors", at = @At("HEAD"))
   private void sgvulkanite$sectionChanged(int var1, int var2, int var3, CallbackInfo var4) {
      SGVulkanite.touchChunk((ClientLevel)this, var1, var3);
   }
}
