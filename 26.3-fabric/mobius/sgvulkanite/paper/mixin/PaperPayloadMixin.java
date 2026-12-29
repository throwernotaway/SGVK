package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperHooks;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerCommonPacketListenerImpl.class)
abstract class PaperPayloadMixin {
   @Inject(method = "handleCustomPayload", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$payload(ServerboundCustomPayloadPacket var1, CallbackInfo var2) {
      if (PaperHooks.received((ServerCommonPacketListenerImpl)this, var1.payload())) {
         var2.cancel();
      }
   }
}
