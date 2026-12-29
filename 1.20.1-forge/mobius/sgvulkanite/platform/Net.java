package mobius.sgvulkanite.platform;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.net.wire.StreamCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public final class Net {
   private static final Map<CustomPacketPayload.Type<?>, Net.Channel<?>> CHANNELS = new LinkedHashMap<>();
   private static final Map<CustomPacketPayload.Type<?>, BiConsumer<?, ServerPlayer>> ON_SERVER = new ConcurrentHashMap<>();
   private static final Map<CustomPacketPayload.Type<?>, BiConsumer<?, ?>> ON_CLIENT = new ConcurrentHashMap<>();
   private static volatile Net.Backend backend;

   private Net() {
   }

   public static void backend(Net.Backend var0) {
      backend = var0;
      synchronized (CHANNELS) {
         for (Net.Channel var3 : CHANNELS.values()) {
            if (var3.toClient) {
               var0.register(var3, true);
            }

            if (var3.toServer) {
               var0.register(var3, false);
            }
         }
      }
   }

   public static <T extends CustomPacketPayload> void toClient(CustomPacketPayload.Type<T> var0, StreamCodec<FriendlyByteBuf, T> var1) {
      Net.Channel var2 = channel(var0, var1);
      if (!var2.toClient) {
         var2.toClient = true;
         if (backend != null) {
            backend.register(var2, true);
         }
      }
   }

   public static <T extends CustomPacketPayload> void toServer(CustomPacketPayload.Type<T> var0, StreamCodec<FriendlyByteBuf, T> var1) {
      Net.Channel var2 = channel(var0, var1);
      if (!var2.toServer) {
         var2.toServer = true;
         if (backend != null) {
            backend.register(var2, false);
         }
      }
   }

   private static <T extends CustomPacketPayload> Net.Channel<T> channel(CustomPacketPayload.Type<T> var0, StreamCodec<FriendlyByteBuf, T> var1) {
      synchronized (CHANNELS) {
         return (Net.Channel<T>)CHANNELS.computeIfAbsent(var0, var2 -> new Net.Channel(var0, var1));
      }
   }

   public static List<Net.Channel<?>> channels() {
      synchronized (CHANNELS) {
         return new ArrayList<>(CHANNELS.values());
      }
   }

   public static <T extends CustomPacketPayload> void onServer(CustomPacketPayload.Type<T> var0, BiConsumer<T, ServerPlayer> var1) {
      ON_SERVER.put(var0, var1);
   }

   public static <T extends CustomPacketPayload> void onClient(CustomPacketPayload.Type<T> var0, BiConsumer<T, Minecraft> var1) {
      ON_CLIENT.put(var0, var1);
   }

   public static <T extends CustomPacketPayload> void receivedOnServer(T var0, ServerPlayer var1) {
      BiConsumer var2 = ON_SERVER.get(var0.type());
      if (var2 != null) {
         var2.accept(var0, var1);
      }
   }

   public static <T extends CustomPacketPayload> void receivedOnClient(T var0, Object var1) {
      BiConsumer var2 = ON_CLIENT.get(var0.type());
      if (var2 != null) {
         var2.accept(var0, var1);
      }
   }

   public static boolean canSend(ServerPlayer var0, CustomPacketPayload.Type<?> var1) {
      return backend != null && backend.canSend(var0, var1);
   }

   public static void send(ServerPlayer var0, CustomPacketPayload var1) {
      backend.send(var0, var1);
   }

   public static boolean canSendToServer(CustomPacketPayload.Type<?> var0) {
      return backend != null && backend.canSendToServer(var0);
   }

   public static void sendToServer(CustomPacketPayload var0) {
      backend.sendToServer(var0);
   }

   public interface Backend {
      void register(Net.Channel<?> var1, boolean var2);

      boolean canSend(ServerPlayer var1, CustomPacketPayload.Type<?> var2);

      void send(ServerPlayer var1, CustomPacketPayload var2);

      boolean canSendToServer(CustomPacketPayload.Type<?> var1);

      void sendToServer(CustomPacketPayload var1);
   }

   public static final class Channel<T extends CustomPacketPayload> {
      public final CustomPacketPayload.Type<T> type;
      public final StreamCodec<FriendlyByteBuf, T> codec;
      public boolean toClient;
      public boolean toServer;

      Channel(CustomPacketPayload.Type<T> var1, StreamCodec<FriendlyByteBuf, T> var2) {
         this.type = var1;
         this.codec = var2;
      }
   }
}
