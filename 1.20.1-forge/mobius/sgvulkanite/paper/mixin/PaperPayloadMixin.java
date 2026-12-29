package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperHooks;
import net.minecraft.network.protocol.game.ServerboundCustomPayloadPacket;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
abstract class PaperPayloadMixin {
   @Inject(method = "handleCustomPayload", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$payload(ServerboundCustomPayloadPacket var1, CallbackInfo var2) {
      if (PaperHooks.received((ServerGamePacketListenerImpl)this, var1)) {
         var2.cancel();
      }
   }
}
