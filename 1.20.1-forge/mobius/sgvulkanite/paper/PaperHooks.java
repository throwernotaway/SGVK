package mobius.sgvulkanite.paper;

import net.minecraft.network.protocol.game.ServerboundCustomPayloadPacket;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public final class PaperHooks {
   private PaperHooks() {
   }

   public static boolean received(ServerGamePacketListenerImpl var0, ServerboundCustomPayloadPacket var1) {
      return PaperNet.received(var0, var1);
   }
}
