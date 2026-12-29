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
      SGVulkanite.touchChunk((ClientLevel)this, var1.m_123341_() >> 4, var1.m_123343_() >> 4);
   }

   @Inject(method = "setSectionDirtyWithNeighbors", at = @At("HEAD"))
   private void sgvulkanite$sectionChanged(int var1, int var2, int var3, CallbackInfo var4) {
      SGVulkanite.touchChunk((ClientLevel)this, var1, var3);
   }
}
