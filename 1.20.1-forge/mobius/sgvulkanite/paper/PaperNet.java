package mobius.sgvulkanite.paper;

import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.platform.Net;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ServerboundCustomPayloadPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public final class PaperNet implements Net.Backend {
   private static final ResourceLocation REGISTER = new ResourceLocation("minecraft", "register");
   private static final Map<ResourceLocation, Net.Channel<?>> TO_SERVER = new ConcurrentHashMap<>();
   private static final Map<ResourceLocation, Net.Channel<?>> TO_CLIENT = new ConcurrentHashMap<>();

   @Override
   public void register(Net.Channel<?> var1, boolean var2) {
      (var2 ? TO_CLIENT : TO_SERVER).put(var1.type.id(), var1);
   }

   @Override
   public boolean canSend(ServerPlayer var1, CustomPacketPayload.Type<?> var2) {
      return var1.f_8906_ != null && listens(var1, var2.id());
   }

   static boolean listens(ServerPlayer var0, ResourceLocation var1) {
      try {
         Object var2 = var0.getClass().getMethod("getBukkitEntity").invoke(var0);
         return ((Set)var2.getClass().getMethod("getListeningPluginChannels").invoke(var2)).contains(var1.toString());
      } catch (ReflectiveOperationException var3) {
         return false;
      }
   }

   @Override
   public void send(ServerPlayer var1, CustomPacketPayload var2) {
      Net.Channel var3 = TO_CLIENT.get(var2.type().id());
      if (var3 == null) {
         throw new IllegalStateException("no channel " + var2.type().id());
      }

      FriendlyByteBuf var4 = new FriendlyByteBuf(Unpooled.buffer());
      encode(var3, var4, var2);
      var1.f_8906_.m_9829_(new ClientboundCustomPayloadPacket(var2.type().id(), var4));
   }

   private static <T extends CustomPacketPayload> void encode(Net.Channel<T> var0, FriendlyByteBuf var1, CustomPacketPayload var2) {
      var0.codec.encode(var1, (T)var2);
   }

   static boolean received(ServerGamePacketListenerImpl var0, ServerboundCustomPayloadPacket var1) {
      Net.Channel var2 = TO_SERVER.get(var1.m_179589_());
      if (var2 == null) {
         return false;
      }

      ServerPlayer var3 = var0.f_9743_;
      FriendlyByteBuf var4 = var1.m_179590_();
      byte[] var5 = new byte[var4.readableBytes()];
      var4.getBytes(var4.readerIndex(), var5);

      CustomPacketPayload var6;
      try {
         var6 = (CustomPacketPayload)var2.codec.decode(new FriendlyByteBuf(Unpooled.wrappedBuffer(var5)));
      } catch (RuntimeException var8) {
         Multiplayer.LOGGER.warn("SGVK D0322 {} {} {}", new Object[]{var1.m_179589_(), var3.m_36316_().getName(), var8.toString()});
         return true;
      }

      ServerThreads.runFor(var3, () -> {
         if (!var3.m_9232_()) {
            Net.receivedOnServer(var6, var3);
         }
      });
      return true;
   }

   static void announce(ServerPlayer var0) {
      StringBuilder var1 = new StringBuilder();

      for (ResourceLocation var3 : TO_SERVER.keySet()) {
         if (var1.length() > 0) {
            var1.append('\u0000');
         }

         var1.append(var3);
      }

      var0.f_8906_
         .m_9829_(new ClientboundCustomPayloadPacket(REGISTER, new FriendlyByteBuf(Unpooled.wrappedBuffer(var1.toString().getBytes(StandardCharsets.UTF_8)))));
   }

   @Override
   public boolean canSendToServer(CustomPacketPayload.Type<?> var1) {
      return false;
   }

   @Override
   public void sendToServer(CustomPacketPayload var1) {
      throw new UnsupportedOperationException("a server");
   }
}
