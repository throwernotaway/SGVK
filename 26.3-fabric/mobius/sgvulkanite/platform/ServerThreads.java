package mobius.sgvulkanite.platform;

import java.util.function.Consumer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.jspecify.annotations.Nullable;

public final class ServerThreads {
   private static final ServerThreads.Backend MAIN = new ServerThreads.Backend() {
      @Override
      public boolean onTickThread(MinecraftServer var1) {
         return var1.isSameThread();
      }

      @Override
      public void run(MinecraftServer var1, Runnable var2) {
         var1.execute(var2);
      }

      @Override
      public void runAt(ServerLevel var1, int var2, int var3, Runnable var4) {
         var1.getServer().execute(var4);
      }

      @Override
      public boolean owns(ServerLevel var1, int var2, int var3) {
         return var1.getServer().isSameThread();
      }

      @Override
      public void loadFull(ServerLevel var1, int var2, int var3, TicketType var4, Consumer<@Nullable ChunkAccess> var5) {
         ChunkPos var6 = new ChunkPos(var2, var3);
         var1.getServer().execute(() -> var1.getChunkSource().addTicketWithRadius(var4, var6, 0));
         var1.getChunkSource()
            .getChunkFuture(var2, var3, ChunkStatus.FULL, true)
            .whenComplete((var1x, var2x) -> var5.accept(var2x == null && var1x != null ? (ChunkAccess)var1x.orElse(null) : null));
      }

      @Override
      public void release(ServerLevel var1, int var2, int var3, TicketType var4) {
         var1.getChunkSource().removeTicketWithRadius(var4, new ChunkPos(var2, var3), 0);
      }
   };
   private static volatile ServerThreads.Backend backend = MAIN;

   private ServerThreads() {
   }

   public static void backend(ServerThreads.Backend var0) {
      backend = var0;
   }

   public static boolean onTickThread(MinecraftServer var0) {
      return backend.onTickThread(var0);
   }

   public static void run(MinecraftServer var0, Runnable var1) {
      backend.run(var0, var1);
   }

   public static void runAt(ServerLevel var0, int var1, int var2, Runnable var3) {
      backend.runAt(var0, var1, var2, var3);
   }

   public static boolean owns(ServerLevel var0, int var1, int var2) {
      return backend.owns(var0, var1, var2);
   }

   public static void loadFull(ServerLevel var0, int var1, int var2, TicketType var3, Consumer<@Nullable ChunkAccess> var4) {
      backend.loadFull(var0, var1, var2, var3, var4);
   }

   public static void release(ServerLevel var0, int var1, int var2, TicketType var3) {
      backend.release(var0, var1, var2, var3);
   }

   public static void runFor(ServerPlayer var0, Runnable var1) {
      backend.runAt(var0.level(), var0.getBlockX() >> 4, var0.getBlockZ() >> 4, var1);
   }

   public interface Backend {
      boolean onTickThread(MinecraftServer var1);

      void run(MinecraftServer var1, Runnable var2);

      void runAt(ServerLevel var1, int var2, int var3, Runnable var4);

      boolean owns(ServerLevel var1, int var2, int var3);

      void loadFull(ServerLevel var1, int var2, int var3, TicketType var4, Consumer<@Nullable ChunkAccess> var5);

      void release(ServerLevel var1, int var2, int var3, TicketType var4);
   }
}
