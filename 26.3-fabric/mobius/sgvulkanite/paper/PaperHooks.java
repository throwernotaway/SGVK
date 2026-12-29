package mobius.sgvulkanite.paper;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;

public final class PaperHooks {
   private PaperHooks() {
   }

   public static boolean received(ServerCommonPacketListenerImpl var0, CustomPacketPayload var1) {
      return PaperNet.received(var0, var1);
   }
}
