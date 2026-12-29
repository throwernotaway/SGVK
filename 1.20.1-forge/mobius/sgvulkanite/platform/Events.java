package mobius.sgvulkanite.platform;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.chunk.LevelChunk;

public final class Events {
   public static final List<Consumer<MinecraftServer>> SERVER_STARTED = new CopyOnWriteArrayList<>();
   public static final List<Consumer<MinecraftServer>> SERVER_STOPPING = new CopyOnWriteArrayList<>();
   public static final List<Consumer<MinecraftServer>> SERVER_TICK_START = new CopyOnWriteArrayList<>();
   public static final List<Consumer<MinecraftServer>> SERVER_TICK_END = new CopyOnWriteArrayList<>();
   public static final List<BiConsumer<ServerLevel, LevelChunk>> SERVER_CHUNK_UNLOAD = new CopyOnWriteArrayList<>();
   public static final List<Consumer<ServerPlayer>> PLAYER_JOIN = new CopyOnWriteArrayList<>();
   public static final List<Consumer<ServerPlayer>> PLAYER_LEAVE = new CopyOnWriteArrayList<>();

   private Events() {
   }

   public static <T> void fire(List<Consumer<T>> var0, T var1) {
      for (Consumer var3 : var0) {
         var3.accept(var1);
      }
   }

   public static <A, B> void fire(List<BiConsumer<A, B>> var0, A var1, B var2) {
      for (BiConsumer var4 : var0) {
         var4.accept(var1, var2);
      }
   }
}
