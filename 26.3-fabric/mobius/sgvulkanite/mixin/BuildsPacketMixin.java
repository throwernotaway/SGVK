package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
abstract class BuildsPacketMixin {
   @Inject(method = {"handleUseItemOn", "handlePlayerAction", "handleUseItem"}, at = @At("HEAD"))
   private void sgvulkanite$acting(CallbackInfo var1) {
      ServerBuilds.enter();
   }

   @Inject(method = {"handleUseItemOn", "handlePlayerAction", "handleUseItem"}, at = @At("RETURN"))
   private void sgvulkanite$done(CallbackInfo var1) {
      ServerBuilds.exit();
   }
}
