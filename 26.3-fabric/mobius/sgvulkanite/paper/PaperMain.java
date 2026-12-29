package mobius.sgvulkanite.paper;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public final class PaperMain {
   private static final int WAIT_TICKS = 100;
   private static final Map<UUID, PaperMain.Waiting> WAITING = new ConcurrentHashMap<>();
   private static final Map<UUID, ServerPlayer> JOINED = new ConcurrentHashMap<>();
   public static volatile MinecraftServer server;
   private static volatile boolean initialized;
   private static volatile boolean started;
   private static int ticks;
   private static final boolean DEBUG = Boolean.getBoolean("sgvulkanite.paperdebug");

   private PaperMain() {
   }

   public static void init() {
      if (!initialized) {
         initialized = true;
         Multiplayer.LOGGER.info("SGVK D0321 {}", Loader.IT.name());
         Net.backend(new PaperNet());
         new Multiplayer().onInitialize();
      }
   }

   public static void tickStart(MinecraftServer var0) {
      if (var0 != null) {
         if (!started) {
            started = true;
            if (FoliaThreads.folia()) {
               ServerThreads.backend(FoliaThreads.make());
               Multiplayer.LOGGER.info("SGVulkanite: Folia detected, world work goes to the regions that own the chunks");
            }

            Events.fire(Events.SERVER_STARTED, var0);
         }

         Events.fire(Events.SERVER_TICK_START, var0);
      }
   }

   public static void tickEnd(MinecraftServer var0) {
      if (var0 != null) {
         ticks++;
         if (!WAITING.isEmpty()) {
            for (PaperMain.Waiting var2 : WAITING.values()) {
               if (var2.player.hasDisconnected()) {
                  WAITING.remove(var2.player.getUUID());
               } else if (listens(var2.player) || ticks >= var2.until) {
                  WAITING.remove(var2.player.getUUID());
                  join(var2.player);
               }
            }
         }

         Events.fire(Events.SERVER_TICK_END, var0);
      }
   }

   public static void stopping(MinecraftServer var0) {
      Events.fire(Events.SERVER_STOPPING, var0);
   }

   public static void placed(ServerPlayer var0) {
      PaperNet.announce(var0);
      if (listens(var0)) {
         join(var0);
      } else {
         WAITING.put(var0.getUUID(), new PaperMain.Waiting(var0, ticks + 100));
      }
   }

   public static void left(ServerPlayer var0) {
      if (DEBUG) {
         Multiplayer.LOGGER.info("SGVK D0322 {} {}", var0.getGameProfile().name(), JOINED.containsKey(var0.getUUID()));
      }

      WAITING.remove(var0.getUUID());
      if (JOINED.remove(var0.getUUID()) != null) {
         Events.fire(Events.PLAYER_LEAVE, var0);
      }
   }

   private static void join(ServerPlayer var0) {
      if (DEBUG) {
         Multiplayer.LOGGER.info("SGVK D0323 {} {}", var0.getGameProfile().name(), listens(var0));
      }

      JOINED.put(var0.getUUID(), var0);
      Events.fire(Events.PLAYER_JOIN, var0);
   }

   private static boolean listens(ServerPlayer var0) {
      return Net.canSend(var0, Multiplayer.Hello.TYPE);
   }

   private record Waiting(ServerPlayer player, int until) {
   }
}
