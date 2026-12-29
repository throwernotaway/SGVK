package mobius.sgvulkanite.net;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.compat.streams.StreamsCompat;
import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import mobius.sgvulkanite.p9defe60e.CuFAnVwciQ;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.ChatFormatting;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.OpenUrl;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Multiplayer {
   public static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   public static final int PROTOCOL = 6;
   public static final Set<MinecraftServer> HIDDEN = ConcurrentHashMap.newKeySet();
   public static final String REPLAY_SERVER = "com.moulberry.flashback.playback.ReplayServer";
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static Multiplayer.ServerConfig serverConfig = new Multiplayer.ServerConfig();
   private static final ConcurrentHashMap<Path, Set<UUID>> TOLD = new ConcurrentHashMap<>();

   public static boolean hidden(MinecraftServer var0) {
      return HIDDEN.contains(var0) || var0.getClass().getName().equals("com.moulberry.flashback.playback.ReplayServer");
   }

   public static String version() {
      return Loader.IT.mod("sgvulkanite").map(var0 -> var0.version()).orElse("?");
   }

   public void onInitialize() {
      Net.toClient(Multiplayer.Hello.TYPE, Multiplayer.Hello.CODEC);
      Net.toServer(Multiplayer.Hello.TYPE, Multiplayer.Hello.CODEC);
      Net.toServer(LodStream.TileAsk.TYPE, LodStream.TileAsk.CODEC);
      Net.toClient(LodStream.TileData.TYPE, LodStream.TileData.CODEC);
      Net.toClient(Multiplayer.Terrain.TYPE, Multiplayer.Terrain.CODEC);
      Net.toClient(LodStream.Laid.TYPE, LodStream.Laid.CODEC);
      Net.toClient(LodStream.NotDrawn.TYPE, LodStream.NotDrawn.CODEC);
      Net.toServer(LodStream.MadeHere.TYPE, LodStream.MadeHere.CODEC);
      Net.toServer(LodStream.BuildsSince.TYPE, LodStream.BuildsSince.CODEC);
      Net.toClient(LodStream.BuildsList.TYPE, LodStream.BuildsList.CODEC);
      Net.toServer(LodStream.BuildAsk.TYPE, LodStream.BuildAsk.CODEC);
      Net.toClient(LodStream.BuildChunk.TYPE, LodStream.BuildChunk.CODEC);
      Net.toClient(LodStream.RealList.TYPE, LodStream.RealList.CODEC);
      Net.toClient(WorldgenShare.Offer.TYPE, WorldgenShare.Offer.CODEC);
      Net.toServer(WorldgenShare.Ask.TYPE, WorldgenShare.Ask.CODEC);
      Net.toClient(WorldgenShare.Seed.TYPE, WorldgenShare.Seed.CODEC);
      Net.toClient(WorldgenShare.Part.TYPE, WorldgenShare.Part.CODEC);
      serverConfig = loadServerConfig();
      CYXfLUFeOg.init(Loader.IT.dedicatedServer(), serverConfig.fixedFeatureOrder);
      LodServer.init(serverConfig);
      StreamsCompat.init();
      ServerBuilds.init(serverConfig);
      CuFAnVwciQ.init();
      ServerRealTerrain.init(serverConfig);
      Net.onServer(
         Multiplayer.Hello.TYPE,
         (var0, var1) -> LOGGER.info("SGVK D0255 {} {} {}", new Object[]{var1.getGameProfile().name(), var0.version(), var0.protocol()})
      );
      Events.PLAYER_JOIN.add(var0 -> {
         MinecraftServer var1 = var0.level().getServer();
         if (Net.canSend(var0, Multiplayer.Hello.TYPE)) {
            if (serverConfig.streamLods && Net.canSend(var0, Multiplayer.Terrain.TYPE)) {
               Net.send(var0, new Multiplayer.Terrain(LodServer.terrainStamp(var1)));
            }

            Net.send(var0, new Multiplayer.Hello(6, version()));
         } else if (serverConfig.tellPlayersWithoutIt && !var1.isSingleplayerOwner(var0.nameAndId())) {
            tellOnce(var1, var0);
         }
      });
      WorldgenShare.init(serverConfig);
   }

   private static Multiplayer.ServerConfig loadServerConfig() {
      Path var0 = Loader.IT.configDir().resolve("sgvulkanite-server.json");
      Multiplayer.ServerConfig var1 = new Multiplayer.ServerConfig();

      try {
         if (Files.exists(var0)) {
            try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
               Multiplayer.ServerConfig var3 = (Multiplayer.ServerConfig)GSON.fromJson(var2, Multiplayer.ServerConfig.class);
               if (var3 != null) {
                  var1 = var3;
               }
            }
         }

         if (Loader.IT.dedicatedServer()) {
            try (BufferedWriter var10 = Files.newBufferedWriter(var0, StandardCharsets.UTF_8)) {
               GSON.toJson(var1, var10);
            }
         }
      } catch (IOException | RuntimeException var9) {
         LOGGER.warn("SGVK D0252 {}", var0, var9);
      }

      return var1;
   }

   private static void tellOnce(MinecraftServer var0, ServerPlayer var1) {
      Path var2 = var0.getWorldPath(LevelResource.ROOT).resolve("sgvulkanite").resolve("told-players.txt");
      Set var3 = TOLD.computeIfAbsent(var2, Multiplayer::readTold);
      UUID var4 = var1.getUUID();
      if (var3.add(var4)) {
         MutableComponent var5 = Component.literal("This server has SeedGen Vulkanite (SGVK) installed.");
         String var6 = serverConfig.downloadLink == null ? "" : serverConfig.downloadLink.trim();
         if (var6.startsWith("https://")) {
            try {
               URI var7 = URI.create(var6);
               var5.append(" ")
                  .append(
                     Component.literal("[Get it here]")
                        .withStyle(
                           var2x -> var2x.withColor(ChatFormatting.GREEN)
                              .withClickEvent(new OpenUrl(var7))
                              .withHoverEvent(new ShowText(Component.literal(var6)))
                        )
                  );
            } catch (IllegalArgumentException var9) {
               LOGGER.warn("SGVulkanite: The download link {} in sgvulkanite-server.json is not a valid link", var6);
            }
         }

         var1.sendSystemMessage(var5);

         try {
            Files.createDirectories(var2.getParent());
            Files.writeString(var2, var4 + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException var8) {
            LOGGER.warn("SGVK D0253 {} {}", new Object[]{var2, var1.getGameProfile().name(), var8});
         }
      }
   }

   private static Set<UUID> readTold(Path var0) {
      KeySetView var1 = ConcurrentHashMap.newKeySet();

      try {
         if (Files.exists(var0)) {
            for (String var3 : Files.readAllLines(var0, StandardCharsets.UTF_8)) {
               try {
                  var1.add(UUID.fromString(var3.trim()));
               } catch (IllegalArgumentException var5) {
               }
            }
         }
      } catch (IOException var6) {
         LOGGER.warn("SGVK D0254 {}", var0, var6);
      }

      return var1;
   }

   public record Hello(int protocol, String version) implements CustomPacketPayload {
      public static final Type<Multiplayer.Hello> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "hello"));
      public static final StreamCodec<RegistryFriendlyByteBuf, Multiplayer.Hello> CODEC = StreamCodec.composite(
         ByteBufCodecs.VAR_INT, Multiplayer.Hello::protocol, ByteBufCodecs.STRING_UTF8, Multiplayer.Hello::version, Multiplayer.Hello::new
      );

      public Type<Multiplayer.Hello> type() {
         return TYPE;
      }
   }

   public static final class ServerConfig {
      public boolean tellPlayersWithoutIt = true;
      public String downloadLink = "";
      public boolean streamLods = true;
      public int streamThreads = 0;
      public int kilobytesPerSecondPerPlayer = 0;
      public int kilobytesPerSecondTotal = 0;
      public boolean shareBuilds = true;
      public int savedChunksMinutes = 5;
      public boolean shareWorldgen = true;
      public boolean shareModConfigs = true;
      public boolean buildAhead = true;
      public int tileCacheMegabytes = 4096;
      public boolean fixedFeatureOrder = false;
      public boolean realTerrain = false;
      public int realTerrainChunks = 64;
      public int realTerrainThreads = 0;
   }

   public record Terrain(String stamp) implements CustomPacketPayload {
      public static final Type<Multiplayer.Terrain> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "terrain"));
      public static final StreamCodec<RegistryFriendlyByteBuf, Multiplayer.Terrain> CODEC = StreamCodec.composite(
         ByteBufCodecs.STRING_UTF8, Multiplayer.Terrain::stamp, Multiplayer.Terrain::new
      );

      public Type<Multiplayer.Terrain> type() {
         return TYPE;
      }
   }
}
