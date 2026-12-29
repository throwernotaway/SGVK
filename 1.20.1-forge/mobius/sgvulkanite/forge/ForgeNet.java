package mobius.sgvulkanite.forge;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.NetworkEvent.Context;
import net.minecraftforge.network.simple.SimpleChannel;

final class ForgeNet implements Net.Backend {
   private static final String VERSION = "1";
   private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
      new ResourceLocation("sgvulkanite", "main"), () -> "1", NetworkRegistry.acceptMissingOr("1"), NetworkRegistry.acceptMissingOr("1")
   );
   private static final Map<ResourceLocation, Net.Channel<?>> BY_ID = new ConcurrentHashMap<>();

   ForgeNet() {
      CHANNEL.registerMessage(0, ForgeNet.Packet.class, ForgeNet::encode, ForgeNet::decode, ForgeNet::handle);
   }

   @Override
   public void register(Net.Channel<?> var1, boolean var2) {
      BY_ID.put(var1.type.id(), var1);
   }

   private static void encode(ForgeNet.Packet var0, FriendlyByteBuf var1) {
      encode0(var0.payload(), var1);
   }

   private static <T extends CustomPacketPayload> void encode0(T var0, FriendlyByteBuf var1) {
      Net.Channel var2 = BY_ID.get(var0.type().id());
      if (var2 == null) {
         throw new IllegalStateException("no channel for " + var0.type().id());
      }

      var1.m_130085_(var2.type.id());
      var2.codec.encode(var1, (T)var0);
   }

   private static ForgeNet.Packet decode(FriendlyByteBuf var0) {
      ResourceLocation var1 = var0.m_130281_();
      Net.Channel var2 = BY_ID.get(var1);
      if (var2 == null) {
         throw new IllegalStateException("unknown sgvulkanite payload " + var1);
      } else {
         return new ForgeNet.Packet((CustomPacketPayload)var2.codec.decode(var0));
      }
   }

   private static void handle(ForgeNet.Packet var0, Supplier<Context> var1) {
      Context var2 = var1.get();
      ServerPlayer var3 = var2.getSender();
      var2.enqueueWork(() -> {
         if (var3 != null) {
            Net.receivedOnServer(var0.payload(), var3);
         } else {
            ForgeClient.received(var0.payload());
         }
      });
      var2.setPacketHandled(true);
   }

   @Override
   public boolean canSend(ServerPlayer var1, CustomPacketPayload.Type<?> var2) {
      return var1.f_8906_ != null && CHANNEL.isRemotePresent(var1.f_8906_.f_9742_);
   }

   @Override
   public void send(ServerPlayer var1, CustomPacketPayload var2) {
      CHANNEL.send(PacketDistributor.PLAYER.with(() -> var1), new ForgeNet.Packet(var2));
   }

   @Override
   public boolean canSendToServer(CustomPacketPayload.Type<?> var1) {
      ClientPacketListener var2 = Minecraft.m_91087_().m_91403_();
      return var2 != null && CHANNEL.isRemotePresent(var2.m_104910_());
   }

   @Override
   public void sendToServer(CustomPacketPayload var1) {
      CHANNEL.sendToServer(new ForgeNet.Packet(var1));
   }

   private record Packet(CustomPacketPayload payload) {
   }
}
