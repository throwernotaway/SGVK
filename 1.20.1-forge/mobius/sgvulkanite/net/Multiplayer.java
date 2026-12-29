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
import mobius.sgvulkanite.net.wire.ByteBufCodecs;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.net.wire.StreamCodec;
import mobius.sgvulkanite.p3812cd76.CIXORGIszh;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceLocation;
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
      CfGfVpCgaH.init(Loader.IT.dedicatedServer(), serverConfig.fixedFeatureOrder);
      LodServer.init(serverConfig);
      StreamsCompat.init();
      ServerBuilds.init(serverConfig);
      CIXORGIszh.init();
      ServerRealTerrain.init(serverConfig);
      Net.onServer(
         Multiplayer.Hello.TYPE, (var0, var1) -> LOGGER.info("SGVK D0252 {} {} {}", new Object[]{var1.m_36316_().getName(), var0.version(), var0.protocol()})
      );
      Events.PLAYER_JOIN.add(var0 -> {
         MinecraftServer var1 = var0.f_8924_;
         if (Net.canSend(var0, Multiplayer.Hello.TYPE)) {
            if (serverConfig.streamLods && Net.canSend(var0, Multiplayer.Terrain.TYPE)) {
               Net.send(var0, new Multiplayer.Terrain(LodServer.terrainStamp(var1)));
            }

            Net.send(var0, new Multiplayer.Hello(6, version()));
         } else if (serverConfig.tellPlayersWithoutIt && !var1.m_7779_(var0.m_36316_())) {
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
         LOGGER.warn("SGVK D0249 {}", var0, var9);
      }

      return var1;
   }

   private static void tellOnce(MinecraftServer var0, ServerPlayer var1) {
      Path var2 = var0.m_129843_(LevelResource.f_78182_).resolve("sgvulkanite").resolve("told-players.txt");
      Set var3 = TOLD.computeIfAbsent(var2, Multiplayer::readTold);
      UUID var4 = var1.m_20148_();
      if (var3.add(var4)) {
         MutableComponent var5 = Component.m_237113_("This server has SeedGen Vulkanite (SGVK) installed.");
         String var6 = serverConfig.downloadLink == null ? "" : serverConfig.downloadLink.trim();
         if (var6.startsWith("https://")) {
            try {
               URI var7 = URI.create(var6);
               var5.m_130946_(" ")
                  .m_7220_(
                     Component.m_237113_("[Get it here]")
                        .m_130938_(
                           var2x -> var2x.m_131140_(ChatFormatting.GREEN)
                              .m_131142_(new ClickEvent(Action.OPEN_URL, var7.toString()))
                              .m_131144_(new HoverEvent(net.minecraft.network.chat.HoverEvent.Action.f_130831_, Component.m_237113_(var6)))
                        )
                  );
            } catch (IllegalArgumentException var9) {
               LOGGER.warn("SGVulkanite: The download link {} in sgvulkanite-server.json is not a valid link", var6);
            }
         }

         var1.m_213846_(var5);

         try {
            Files.createDirectories(var2.getParent());
            Files.writeString(var2, var4 + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException var8) {
            LOGGER.warn("SGVK D0250 {} {}", new Object[]{var2, var1.m_36316_().getName(), var8});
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
         LOGGER.warn("SGVK D0251 {}", var0, var6);
      }

      return var1;
   }

   public record Hello(int protocol, String version) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<Multiplayer.Hello> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "hello"));
      public static final StreamCodec<FriendlyByteBuf, Multiplayer.Hello> CODEC = StreamCodec.composite(
         ByteBufCodecs.VAR_INT, Multiplayer.Hello::protocol, ByteBufCodecs.STRING_UTF8, Multiplayer.Hello::version, Multiplayer.Hello::new
      );

      @Override
      public CustomPacketPayload.Type<Multiplayer.Hello> type() {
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
      public static final CustomPacketPayload.Type<Multiplayer.Terrain> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "terrain"));
      public static final StreamCodec<FriendlyByteBuf, Multiplayer.Terrain> CODEC = StreamCodec.composite(
         ByteBufCodecs.STRING_UTF8, Multiplayer.Terrain::stamp, Multiplayer.Terrain::new
      );

      @Override
      public CustomPacketPayload.Type<Multiplayer.Terrain> type() {
         return TYPE;
      }
   }
}
