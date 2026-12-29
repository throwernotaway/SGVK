package mobius.sgvulkanite.paper;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.platform.Net;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.DiscardedPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public final class PaperNet implements Net.Backend {
   private static final Identifier REGISTER = Identifier.withDefaultNamespace("register");
   private static final MethodHandle MAKE;
   private static final MethodHandle DATA;
   private static final boolean BUFFER;
   private static final Field CHANNELS;
   private static final Method CRAFT_PLAYER;
   private static final Map<Identifier, Net.Channel<?>> TO_SERVER;
   private static final Map<Identifier, Net.Channel<?>> TO_CLIENT;

   @Override
   public void register(Net.Channel<?> var1, boolean var2) {
      (var2 ? TO_CLIENT : TO_SERVER).put(var1.type.id(), var1);
   }

   @Override
   public boolean canSend(ServerPlayer var1, Type<?> var2) {
      return var1.connection != null && listens(var1.connection, var2.id());
   }

   static boolean listens(ServerCommonPacketListenerImpl var0, Identifier var1) {
      try {
         if (CHANNELS != null) {
            return ((Set)CHANNELS.get(var0)).contains(var1.toString());
         }

         Object var2 = CRAFT_PLAYER.invoke(var0);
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

      RegistryFriendlyByteBuf var4 = new RegistryFriendlyByteBuf(Unpooled.buffer(), var1.level().registryAccess());

      try {
         encode(var3, var4, var2);
         byte[] var5 = new byte[var4.readableBytes()];
         var4.readBytes(var5);
         var1.connection.send(new ClientboundCustomPayloadPacket(make(var2.type().id(), var5)));
      } finally {
         var4.release();
      }
   }

   private static <T extends CustomPacketPayload> void encode(Net.Channel<T> var0, RegistryFriendlyByteBuf var1, CustomPacketPayload var2) {
      var0.codec.encode(var1, var2);
   }

   static boolean received(ServerCommonPacketListenerImpl var0, CustomPacketPayload var1) {
      if (var1 instanceof DiscardedPayload var2) {
         Net.Channel var3 = TO_SERVER.get(var2.id());
         if (var3 == null) {
            return false;
         }

         if (var0 instanceof ServerGamePacketListenerImpl var4) {
            ServerPlayer var5 = var4.player;
            RegistryFriendlyByteBuf var6 = new RegistryFriendlyByteBuf(Unpooled.wrappedBuffer(data(var2)), var5.level().registryAccess());

            CustomPacketPayload var7;
            try {
               var7 = (CustomPacketPayload)var3.codec.decode(var6);
            } catch (RuntimeException var9) {
               Multiplayer.LOGGER.warn("SGVK D0324 {} {} {}", new Object[]{var2.id(), var5.getGameProfile().name(), var9.toString()});
               return true;
            }

            ServerThreads.runFor(var5, () -> {
               if (!var5.hasDisconnected()) {
                  Net.receivedOnServer(var7, var5);
               }
            });
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   static void announce(ServerPlayer var0) {
      StringBuilder var1 = new StringBuilder();

      for (Identifier var3 : TO_SERVER.keySet()) {
         if (var1.length() > 0) {
            var1.append('\u0000');
         }

         var1.append(var3);
      }

      var0.connection.send(new ClientboundCustomPayloadPacket(make(REGISTER, var1.toString().getBytes(StandardCharsets.UTF_8))));
   }

   private static DiscardedPayload make(Identifier var0, byte[] var1) {
      try {
         return (DiscardedPayload)(
            BUFFER ? (Object)MAKE.invoke((Identifier)var0, (ByteBuf)Unpooled.wrappedBuffer(var1)) : (Object)MAKE.invoke((Identifier)var0, (byte[])var1)
         );
      } catch (Throwable var3) {
         throw new IllegalStateException(var3);
      }
   }

   private static byte[] data(DiscardedPayload var0) {
      try {
         if (BUFFER) {
            ByteBuf var1 = (ByteBuf)DATA.invoke((DiscardedPayload)var0);
            byte[] var2 = new byte[var1.readableBytes()];
            var1.getBytes(var1.readerIndex(), var2);
            return var2;
         } else {
            return (byte[])DATA.invoke((DiscardedPayload)var0);
         }
      } catch (Throwable var3) {
         throw new IllegalStateException(var3);
      }
   }

   @Override
   public boolean canSendToServer(Type<?> var1) {
      return false;
   }

   @Override
   public void sendToServer(CustomPacketPayload var1) {
      throw new UnsupportedOperationException("server only");
   }

   static {
      try {
         Lookup var0 = MethodHandles.publicLookup();
         Class var1 = DiscardedPayload.class.getMethod("data").getReturnType();
         BUFFER = var1 != byte[].class;
         MAKE = var0.findConstructor(DiscardedPayload.class, MethodType.methodType(void.class, Identifier.class, var1));
         DATA = var0.findVirtual(DiscardedPayload.class, "data", MethodType.methodType(var1));
         Field var2 = null;
         Method var3 = null;

         try {
            var2 = ServerCommonPacketListenerImpl.class.getField("pluginMessagerChannels");
         } catch (NoSuchFieldException var5) {
            var3 = ServerCommonPacketListenerImpl.class.getMethod("getCraftPlayer");
         }

         CHANNELS = var2;
         CRAFT_PLAYER = var3;
      } catch (ReflectiveOperationException var6) {
         throw new IllegalStateException("Not a Paper server (plugin payloads)", var6);
      }

      TO_SERVER = new ConcurrentHashMap<>();
      TO_CLIENT = new ConcurrentHashMap<>();
   }
}
