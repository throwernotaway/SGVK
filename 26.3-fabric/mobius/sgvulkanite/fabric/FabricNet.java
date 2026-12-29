package mobius.sgvulkanite.fabric;

import mobius.sgvulkanite.platform.Net;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.server.level.ServerPlayer;

final class FabricNet implements Net.Backend {
   @Override
   public void register(Net.Channel<?> var1, boolean var2) {
      register0(var1, var2);
   }

   private static <T extends CustomPacketPayload> void register0(Net.Channel<T> var0, boolean var1) {
      if (var1) {
         PayloadTypeRegistry.clientboundPlay().register(var0.type, var0.codec);
      } else {
         PayloadTypeRegistry.serverboundPlay().register(var0.type, var0.codec);
         ServerPlayNetworking.registerGlobalReceiver(var0.type, (var0x, var1x) -> Net.receivedOnServer(var0x, var1x.player()));
      }
   }

   @Override
   public boolean canSend(ServerPlayer var1, Type<?> var2) {
      return ServerPlayNetworking.canSend(var1, var2);
   }

   @Override
   public void send(ServerPlayer var1, CustomPacketPayload var2) {
      ServerPlayNetworking.send(var1, var2);
   }

   @Override
   public boolean canSendToServer(Type<?> var1) {
      return ClientPlayNetworking.canSend(var1);
   }

   @Override
   public void sendToServer(CustomPacketPayload var1) {
      ClientPlayNetworking.send(var1);
   }
}
