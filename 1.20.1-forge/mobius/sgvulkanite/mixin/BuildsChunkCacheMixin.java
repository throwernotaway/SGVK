package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerChunkCache.class)
abstract class BuildsChunkCacheMixin {
   @Shadow
   @Final
   private ServerLevel f_8329_;

   @Inject(method = "blockChanged", at = @At("HEAD"))
   private void sgvulkanite$build(BlockPos var1, CallbackInfo var2) {
      ServerBuilds.blockChanged(this.f_8329_, var1);
   }
}
