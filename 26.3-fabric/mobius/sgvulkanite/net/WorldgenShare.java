package mobius.sgvulkanite.net;

import com.mojang.serialization.JsonOps;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Stream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.core.platform.Loader.Mod;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class WorldgenShare {
   private static final int PART = 262144;
   public static final byte MOD = 0;
   public static final byte DATAPACK = 1;
   private static final int CONFIG_BYTES = 65536;
   private static final int CONFIG_TOTAL = 262144;
   private static final int CONFIG_FILES = 64;
   private static volatile Multiplayer.ServerConfig config = new Multiplayer.ServerConfig();
   private static volatile WorldgenShare.@Nullable Offer offer;
   private static volatile List<WorldgenShare.Source> sources = List.of();
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite worldgen share");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final Set<String> BUILT_IN = Set.of("minecraft", "java", "fabricloader", "mixinextras", "neoforge");

   private WorldgenShare() {
   }

   static void init(Multiplayer.ServerConfig var0) {
      config = var0;
      Events.SERVER_STARTED.add(var0x -> {
         if (config.shareWorldgen && (var0x.isDedicatedServer() || var0x.isPublished()) && !Multiplayer.hidden(var0x)) {
            IO.execute(() -> prepare(var0x));
         }
      });
      Events.SERVER_STOPPING.add(var0x -> {
         if (!Multiplayer.hidden(var0x)) {
            offer = null;
            sources = List.of();
         }
      });
      Events.PLAYER_JOIN.add(WorldgenShare::offerTo);
      Net.onServer(WorldgenShare.Ask.TYPE, (var0x, var1) -> asked(var1, var0x));
   }

   private static void offerTo(ServerPlayer var0) {
      WorldgenShare.Offer var1 = offer;
      if (var1 != null && Net.canSend(var0, WorldgenShare.Offer.TYPE)) {
         Net.send(var0, var1);
      }
   }

   private static void prepare(MinecraftServer var0) {
      long var1 = System.nanoTime();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for (Mod var6 : Loader.IT.mods()) {
         var4.add(var6.idVersion());
      }

      Set var13 = shapingMods(true);
      var4.sort(null);

      for (String var7 : var13) {
         Mod var8 = (Mod)Loader.IT.mod(var7).orElse(null);
         if (var8 != null && !BUILT_IN.contains(var7)) {
            try {
               Path var9 = var8.file();
               var3.add(
                  source(
                     (byte)0, var8.name(), var9 == null ? var7 : var9.getFileName().toString(), var7, var8.version(), var8.roots(), var9, hasCode(var8.roots())
                  )
               );
            } catch (IOException | RuntimeException var12) {
               Multiplayer.LOGGER.warn("SGVK D0311 {}", var7, var12);
            }
         }
      }

      Path var15 = var0.getWorldPath(LevelResource.DATAPACK_DIR);

      for (String var18 : var0.getPackRepository().getSelectedIds()) {
         if (var18.startsWith("file/")) {
            Path var20 = var15.resolve(var18.substring("file/".length()));

            try {
               if (Files.isRegularFile(var20)) {
                  var3.add(source((byte)1, var20.getFileName().toString(), var20.getFileName().toString(), "", "", List.of(), var20, false));
               } else if (Files.isDirectory(var20)) {
                  var3.add(source((byte)1, var20.getFileName().toString(), var20.getFileName().toString(), "", "", List.of(var20), null, false));
               }
            } catch (IOException | RuntimeException var11) {
               Multiplayer.LOGGER.warn("SGVK D0312 {}", var20, var11);
            }
         }
      }

      List var17 = var3.stream().map(WorldgenShare.Source::entry).toList();
      StringBuilder var19 = new StringBuilder(var0.overworld().getSeed() + "|");
      var17.forEach(var1x -> var19.append(var1x).append('|'));
      var4.forEach(var1x -> var19.append(var1x).append('|'));
      var0.getPackRepository().getSelectedIds().forEach(var1x -> var19.append(var1x).append('|'));
      sources = List.copyOf(var3);
      List var21 = samples(var0);
      List var10 = config.shareModConfigs ? configs(var13) : List.of();
      var10.forEach(var1x -> var19.append(var1x.path).append(':').append(HexFormat.of().formatHex(digest("SHA-1").digest(var1x.data))).append('|'));
      offer = new WorldgenShare.Offer(Long.toHexString(ServerTileDisk.hash(var19.toString())), config.streamLods, List.copyOf(var4), var17, var21, var10);
      Multiplayer.LOGGER.info("SGVK D0313 {} {} {} {}", new Object[]{var17.size(), var4.size(), var10.size(), (System.nanoTime() - var1) / 1000000L});
      ServerThreads.run(var0, () -> var0.getPlayerList().getPlayers().forEach(WorldgenShare::offerTo));
   }

   private static List<WorldgenShare.Config> configs(Set<String> var0) {
      Path var1 = Loader.IT.configDir();
      ArrayList var2 = new ArrayList();
      if (!Files.isDirectory(var1)) {
         return var2;
      }

      TreeSet var3 = new TreeSet();

      for (Mod var5 : Loader.IT.mods()) {
         String var6 = var5.id();
         if (!BUILT_IN.contains(var6) && var0.contains(topOf(var6))) {
            var3.add(var6);
         }
      }

      long var21 = 0L;

      try (Stream var22 = Files.list(var1)) {
         for (Path var8 : var22.sorted().toList()) {
            String var9 = var8.getFileName().toString().toLowerCase(Locale.ROOT);
            String var10 = var3.stream().filter(var2x -> ownedBy(var9, var2x, Files.isDirectory(var8))).findFirst().orElse(null);
            if (var10 != null) {
               List var11;
               if (Files.isDirectory(var8)) {
                  try (Stream var12 = Files.walk(var8, 4)) {
                     var11 = var12.filter(var0x -> Files.isRegularFile(var0x)).sorted().toList();
                  }
               } else {
                  var11 = List.of(var8);
               }

               for (Path var13 : var11) {
                  long var14 = Files.size(var13);
                  if (var14 <= 65536L && var21 + var14 <= 262144L && var2.size() < 64) {
                     var21 += var14;
                     var2.add(new WorldgenShare.Config(var10, var1.relativize(var13).toString().replace('\\', '/'), Files.readAllBytes(var13)));
                  } else {
                     Multiplayer.LOGGER.info("SGVK D0314 {}", var13);
                  }
               }
            }
         }
      } catch (IOException | RuntimeException var20) {
         Multiplayer.LOGGER.warn("SGVK D0315 {} {}", var1, var20.toString());
      }

      return var2;
   }

   static boolean ownedBy(String var0, String var1, boolean var2) {
      return var2 ? var0.equals(var1) : var0.length() > var1.length() && var0.startsWith(var1) && ".-_".indexOf(var0.charAt(var1.length())) >= 0;
   }

   public static Set<String> shapingMods(boolean var0) {
      Set var1 = codeNamespaces();
      TreeSet var2 = new TreeSet();

      for (Mod var4 : Loader.IT.mods()) {
         String var5 = var4.id();

         try {
            if (!BUILT_IN.contains(var5) && (var1.contains(var5) || shapesTerrain(var4.roots()))) {
               var2.add(topOf(var5));
            }
         } catch (RuntimeException var7) {
         }
      }

      if (!var0) {
         return var2;
      }

      ArrayDeque var8 = new ArrayDeque(var2);

      while (!var8.isEmpty()) {
         Loader.IT.mod((String)var8.pop()).ifPresent(var2x -> {
            for (String var4x : var2x.depends()) {
               if (!BUILT_IN.contains(var4x) && Loader.IT.isModLoaded(var4x) && var2.add(topOf(var4x))) {
                  var8.push(topOf(var4x));
               }
            }
         });
      }

      return var2;
   }

   public static boolean everywhere(String var0) {
      return BUILT_IN.contains(var0) || var0.equals("fabric-api") || var0.startsWith("fabric-") || var0.equals("sgvulkanite") || var0.equals("seedgen_core");
   }

   private static String topOf(String var0) {
      String var1 = var0;

      for (int var2 = 0; var2 < 16; var2++) {
         Mod var3 = (Mod)Loader.IT.mod(var1).orElse(null);
         if (var3 == null || var3.parent() == null) {
            return var1;
         }

         var1 = var3.parent();
      }

      return var1;
   }

   private static boolean hasCode(List<Path> var0) {
      for (Path var2 : var0) {
         try (Stream var3 = Files.walk(var2)) {
            if (var3.anyMatch(var1 -> var1.toString().endsWith(".class") && !var2.relativize(var1).toString().startsWith("META-INF"))) {
               return true;
            }
         } catch (IOException | RuntimeException var8) {
            return true;
         }
      }

      return false;
   }

   private static List<String> samples(MinecraftServer var0) {
      ArrayList var1 = new ArrayList();

      for (ServerLevel var3 : var0.getAllLevels()) {
         ChunkGenerator var4 = var3.getChunkSource().getGenerator();
         RandomState var5 = var3.getChunkSource().randomState();
         Random var6 = new Random(var3.getSeed() ^ 1397184075L);

         for (int var7 = 0; var7 < 48; var7++) {
            int var8 = var7 < 24 ? 2000 : 20000;
            int var9 = var6.nextInt(2 * var8) - var8;
            int var10 = var6.nextInt(2 * var8) - var8;

            try {
               var1.add(var3.dimension().identifier() + "|" + var9 + "|" + var10 + "|" + sample(var3, var4, var5, var9, var10));
            } catch (RuntimeException var12) {
            }
         }
      }

      return var1;
   }

   public static String sample(ServerLevel var0, ChunkGenerator var1, RandomState var2, int var3, int var4) {
      int var5 = var1.getBaseHeight(var3, var4, Types.OCEAN_FLOOR_WG, var0, var2);
      Holder var6 = var1.getBiomeSource()
         .createResolver(CwNwAzyQpf.mrkrzahnkA(var2))
         .getNoiseBiome(QuartPos.fromBlock(var3), QuartPos.fromBlock(var5), QuartPos.fromBlock(var4));
      return var5 + "|" + var6.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?");
   }

   private static boolean shapesTerrain(List<Path> var0) {
      for (Path var2 : var0) {
         try (Stream var3 = Files.walk(var2, 8)) {
            if (var3.anyMatch(
               var0x -> {
                  Path var1 = var0x.getParent();
                  Path var2x = var1 == null ? null : var1.getParent();
                  if (var2x != null && var2x.getFileName() != null && "data".equals(var2x.getFileName().toString())) {
                     String var3x = var0x.getFileName().toString();
                     return (
                           var3x.equals("worldgen")
                              || var3x.equals("dimension")
                              || var3x.equals("dimension_type")
                              || var3x.equals("structure")
                              || var3x.equals("structures")
                              || var3x.equals("tags") && Files.isDirectory(var0x.resolve("worldgen"))
                        )
                        && Files.isDirectory(var0x);
                  } else {
                     return false;
                  }
               }
            )) {
               return true;
            }
         } catch (IOException | RuntimeException var8) {
         }
      }

      return false;
   }

   private static Set<String> codeNamespaces() {
      HashSet var0 = new HashSet();

      for (Registry var2 : List.of(
         BuiltInRegistries.DENSITY_FUNCTION_TYPE,
         BuiltInRegistries.FEATURE_TYPE,
         BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
         BuiltInRegistries.STRUCTURE_TYPE,
         BuiltInRegistries.STRUCTURE_PIECE,
         BuiltInRegistries.STRUCTURE_PLACEMENT,
         BuiltInRegistries.STRUCTURE_PROCESSOR,
         BuiltInRegistries.STRUCTURE_POOL_ELEMENT,
         BuiltInRegistries.BIOME_SOURCE,
         BuiltInRegistries.CHUNK_GENERATOR,
         BuiltInRegistries.MATERIAL_RULE_TYPE,
         BuiltInRegistries.MATERIAL_CONDITION_TYPE,
         BuiltInRegistries.CARVER_TYPE,
         BuiltInRegistries.BLOCK_PREDICATE_TYPE,
         BuiltInRegistries.BLOCK_STATE_PROVIDER_TYPE,
         BuiltInRegistries.FOLIAGE_PLACER_TYPE,
         BuiltInRegistries.TRUNK_PLACER_TYPE,
         BuiltInRegistries.ROOT_PLACER_TYPE,
         BuiltInRegistries.TREE_DECORATOR_TYPE,
         BuiltInRegistries.FEATURE_SIZE_TYPE,
         BuiltInRegistries.FLOAT_PROVIDER_TYPE,
         BuiltInRegistries.INT_PROVIDER_TYPE,
         BuiltInRegistries.HEIGHT_PROVIDER_TYPE,
         BuiltInRegistries.RULE_TEST,
         BuiltInRegistries.POS_RULE_TEST,
         BuiltInRegistries.RULE_BLOCK_ENTITY_MODIFIER
      )) {
         for (Identifier var4 : var2.keySet()) {
            var0.add(var4.getNamespace());
         }
      }

      var0.remove("minecraft");
      return var0;
   }

   private static WorldgenShare.Source source(byte var0, String var1, String var2, String var3, String var4, List<Path> var5, @Nullable Path var6, boolean var7) throws IOException {
      if (var6 == null) {
         return new WorldgenShare.Source(new WorldgenShare.Entry(var0, var1, var2, var3, var4, "", "", 0L, 0L, var7), var5, null);
      }

      MessageDigest var8 = digest("SHA-1");
      MessageDigest var9 = digest("SHA-512");
      WorldgenShare.Murmur var10 = new WorldgenShare.Murmur();
      byte[] var11 = new byte[65536];
      long var12 = 0L;

      int var15;
      try (InputStream var14 = Files.newInputStream(var6)) {
         while ((var15 = var14.read(var11)) > 0) {
            var8.update(var11, 0, var15);
            var9.update(var11, 0, var15);
            var10.add(var11, var15);
            var12 += var15;
         }
      }

      HexFormat var19 = HexFormat.of();
      return new WorldgenShare.Source(
         new WorldgenShare.Entry(var0, var1, var2, var3, var4, var19.formatHex(var8.digest()), var19.formatHex(var9.digest()), var10.finish(), var12, var7),
         var5,
         var6
      );
   }

   static MessageDigest digest(String var0) {
      try {
         return MessageDigest.getInstance(var0);
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static void asked(ServerPlayer var0, WorldgenShare.Ask var1) {
      WorldgenShare.Offer var2 = offer;
      if (var2 != null && var2.id.equals(var1.id()) && config.shareWorldgen) {
         if (var1.seed()) {
            MinecraftServer var3 = var0.level().getServer();
            long var4 = var3.overworld().getSeed();
            byte[] var6 = new byte[16];
            new SecureRandom().nextBytes(var6);
            ArrayList var7 = new ArrayList();
            RegistryOps var8 = RegistryOps.create(JsonOps.INSTANCE, var3.registryAccess());
            var3.registryAccess()
               .lookupOrThrow(Registries.LEVEL_STEM)
               .entrySet()
               .forEach(
                  var2x -> LevelStem.CODEC
                     .encodeStart(var8, (LevelStem)var2x.getValue())
                     .ifSuccess(var2xx -> var7.add(((ResourceKey)var2x.getKey()).identifier() + "=" + var2xx))
                     .ifError(var1xx -> Multiplayer.LOGGER.warn("SGVK D0318 {} {}", ((ResourceKey)var2x.getKey()).identifier(), var1xx.message()))
               );
            List var9 = FeatureFlags.REGISTRY.toNames(var3.getWorldData().enabledFeatures()).stream().map(Identifier::toString).sorted().toList();
            Net.send(
               var0,
               new WorldgenShare.Seed(
                  var2.id, var6, seal(var4, BiomeManager.obfuscateSeed(var4), var6), var7, List.copyOf(var3.getPackRepository().getSelectedIds()), var9
               )
            );
         }

         int[] var10 = (int[])var1.files().clone();
         List var11 = sources;
         IO.execute(() -> {
            for (int var7x : var10) {
               if (var7x >= 0 && var7x < var11.size()) {
                  byte[] var8x = new byte[0];
                  String var9x = HexFormat.of().formatHex(digest("SHA-1").digest(var8x));
                  if (var8x.length == 0) {
                     LodServer.send(var0, new WorldgenShare.Part(var2.id, var7x, 0L, 0L, var9x, new byte[0]), 64);
                  }

                  boolean var10x = false;
               }
            }
         });
      }
   }

   static byte[] seal(long var0, long var2, byte[] var4) {
      try {
         Cipher var5 = Cipher.getInstance("AES/GCM/NoPadding");
         var5.init(1, key(var2, var4), new GCMParameterSpec(128, var4, 0, 12));
         return var5.doFinal(ByteBuffer.allocate(8).putLong(var0).array());
      } catch (GeneralSecurityException var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static @Nullable Long open(byte[] var0, long var1, byte[] var3) {
      try {
         Cipher var4 = Cipher.getInstance("AES/GCM/NoPadding");
         var4.init(2, key(var1, var3), new GCMParameterSpec(128, var3, 0, 12));
         return ByteBuffer.wrap(var4.doFinal(var0)).getLong();
      } catch (GeneralSecurityException | RuntimeException var5) {
         return null;
      }
   }

   private static SecretKeySpec key(long var0, byte[] var2) {
      MessageDigest var3 = digest("SHA-256");
      var3.update("sgvulkanite worldgen".getBytes(StandardCharsets.UTF_8));
      var3.update(ByteBuffer.allocate(8).putLong(var0).array());
      var3.update(var2);
      return new SecretKeySpec(var3.digest(), 0, 16, "AES");
   }

   public record Ask(String id, boolean seed, int[] files) implements CustomPacketPayload {
      public static final Type<WorldgenShare.Ask> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "worldgen_ask"));
      public static final StreamCodec<RegistryFriendlyByteBuf, WorldgenShare.Ask> CODEC = StreamCodec.of((var0, var1) -> {
         var0.writeUtf(var1.id);
         var0.writeBoolean(var1.seed);
         var0.writeVarIntArray(var1.files);
      }, var0 -> new WorldgenShare.Ask(var0.readUtf(64), var0.readBoolean(), var0.readVarIntArray(4096)));

      public Type<WorldgenShare.Ask> type() {
         return TYPE;
      }
   }

   public record Config(String modId, String path, byte[] data) {
   }

   public record Entry(byte kind, String name, String file, String modId, String version, String sha1, String sha512, long fingerprint, long size, boolean code) {
      static void write(RegistryFriendlyByteBuf var0, WorldgenShare.Entry var1) {
         var0.writeByte(var1.kind);
         var0.writeUtf(var1.name);
         var0.writeUtf(var1.file);
         var0.writeUtf(var1.modId);
         var0.writeUtf(var1.version);
         var0.writeUtf(var1.sha1);
         var0.writeUtf(var1.sha512);
         var0.writeLong(var1.fingerprint);
         var0.writeVarLong(var1.size);
         var0.writeBoolean(var1.code);
      }

      static WorldgenShare.Entry read(RegistryFriendlyByteBuf var0) {
         return new WorldgenShare.Entry(
            var0.readByte(),
            var0.readUtf(512),
            var0.readUtf(512),
            var0.readUtf(256),
            var0.readUtf(256),
            var0.readUtf(64),
            var0.readUtf(160),
            var0.readLong(),
            var0.readVarLong(),
            var0.readBoolean()
         );
      }
   }

   private static final class Murmur {
      private final ByteArrayOutputStream kept = new ByteArrayOutputStream(1048576);

      void add(byte[] var1, int var2) {
         for (int var3 = 0; var3 < var2; var3++) {
            byte var4 = var1[var3];
            if (var4 != 9 && var4 != 10 && var4 != 13 && var4 != 32) {
               this.kept.write(var4);
            }
         }
      }

      long finish() {
         byte[] var1 = this.kept.toByteArray();
         int var2 = 1540483477;
         int var3 = var1.length;
         int var4 = 1 ^ var3;

         byte var5;
         for (var5 = 0; var5 + 4 <= var3; var5 += 4) {
            int var6 = var1[var5] & 255 | (var1[var5 + 1] & 255) << 8 | (var1[var5 + 2] & 255) << 16 | (var1[var5 + 3] & 255) << 24;
            var6 *= 1540483477;
            var6 ^= var6 >>> 24;
            var6 *= 1540483477;
            var4 *= 1540483477;
            var4 ^= var6;
         }

         switch (var3 - var5) {
            case 3:
               var4 ^= (var1[var5 + 2] & 255) << 16;
            case 2:
               var4 ^= (var1[var5 + 1] & 255) << 8;
            case 1:
               var4 ^= var1[var5] & 255;
               var4 *= 1540483477;
            default:
               var4 ^= var4 >>> 13;
               var4 *= 1540483477;
               var4 ^= var4 >>> 15;
               return var4 & 4294967295L;
         }
      }
   }

   public record Offer(
      String id, boolean streams, List<String> mods, List<WorldgenShare.Entry> entries, List<String> samples, List<WorldgenShare.Config> configs
   ) implements CustomPacketPayload {
      public static final Type<WorldgenShare.Offer> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "worldgen_offer"));
      public static final StreamCodec<RegistryFriendlyByteBuf, WorldgenShare.Offer> CODEC = StreamCodec.of((var0, var1) -> {
         var0.writeUtf(var1.id);
         var0.writeBoolean(var1.streams);
         var0.writeVarInt(var1.mods.size());
         var1.mods.forEach(var0::writeUtf);
         var0.writeVarInt(var1.entries.size());
         var1.entries.forEach(var1x -> WorldgenShare.Entry.write(var0, var1x));
         var0.writeVarInt(var1.samples.size());
         var1.samples.forEach(var0::writeUtf);
         var0.writeVarInt(var1.configs.size());
         var1.configs.forEach(var1x -> {
            var0.writeUtf(var1x.modId);
            var0.writeUtf(var1x.path);
            var0.writeByteArray(var1x.data);
         });
      }, var0 -> {
         String var1 = var0.readUtf(64);
         boolean var2 = var0.readBoolean();
         ArrayList var3 = new ArrayList();

         for (int var4 = Math.min(var0.readVarInt(), 4096); var4 > 0; var4--) {
            var3.add(var0.readUtf(512));
         }

         ArrayList var8 = new ArrayList();

         for (int var5 = Math.min(var0.readVarInt(), 4096); var5 > 0; var5--) {
            var8.add(WorldgenShare.Entry.read(var0));
         }

         ArrayList var9 = new ArrayList();

         for (int var6 = Math.min(var0.readVarInt(), 1024); var6 > 0; var6--) {
            var9.add(var0.readUtf(512));
         }

         ArrayList var10 = new ArrayList();

         for (int var7 = Math.min(var0.readVarInt(), 64); var7 > 0; var7--) {
            var10.add(new WorldgenShare.Config(var0.readUtf(256), var0.readUtf(512), var0.readByteArray(65536)));
         }

         return new WorldgenShare.Offer(var1, var2, var3, var8, var9, var10);
      });

      public Type<WorldgenShare.Offer> type() {
         return TYPE;
      }
   }

   public record Part(String id, int index, long offset, long total, String sha1, byte[] data) implements CustomPacketPayload {
      public static final Type<WorldgenShare.Part> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "worldgen_part"));
      public static final StreamCodec<RegistryFriendlyByteBuf, WorldgenShare.Part> CODEC = StreamCodec.of(
         (var0, var1) -> {
            var0.writeUtf(var1.id);
            var0.writeVarInt(var1.index);
            var0.writeVarLong(var1.offset);
            var0.writeVarLong(var1.total);
            var0.writeUtf(var1.sha1);
            var0.writeByteArray(var1.data);
         },
         var0 -> new WorldgenShare.Part(
            var0.readUtf(64), var0.readVarInt(), var0.readVarLong(), var0.readVarLong(), var0.readUtf(64), var0.readByteArray(262208)
         )
      );

      public Type<WorldgenShare.Part> type() {
         return TYPE;
      }
   }

   public record Seed(String id, byte[] nonce, byte[] sealed, List<String> dimensions, List<String> packs, List<String> features)
      implements CustomPacketPayload {
      public static final Type<WorldgenShare.Seed> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "worldgen_seed"));
      private static final int DIMENSION_BYTES = 786432;
      public static final StreamCodec<RegistryFriendlyByteBuf, WorldgenShare.Seed> CODEC = StreamCodec.of((var0, var1) -> {
         var0.writeUtf(var1.id);
         var0.writeByteArray(var1.nonce);
         var0.writeByteArray(var1.sealed);
         var0.writeVarInt(var1.dimensions.size());
         int var2 = 786432;

         for (String var4 : var1.dimensions) {
            byte[] var5 = deflate(var4);
            if (var5.length > var2) {
               var5 = deflate(var4.substring(0, Math.max(0, var4.indexOf(61) + 1)));
               Multiplayer.LOGGER.warn("SGVK D0310 {} {}", var4.substring(0, Math.max(0, var4.indexOf(61))), deflate(var4).length / 1024);
            }

            var2 -= var5.length;
            var0.writeByteArray(var5);
         }

         var0.writeVarInt(var1.packs.size());
         var1.packs.forEach(var1x -> var0.writeUtf(var1x, 1024));
         var0.writeVarInt(var1.features.size());
         var1.features.forEach(var1x -> var0.writeUtf(var1x, 1024));
      }, var0 -> {
         String var1 = var0.readUtf(64);
         byte[] var2 = var0.readByteArray(64);
         byte[] var3 = var0.readByteArray(256);
         ArrayList var4 = new ArrayList();

         for (int var5 = Math.min(var0.readVarInt(), 256); var5 > 0; var5--) {
            var4.add(inflate(var0.readByteArray(786432)));
         }

         ArrayList var8 = new ArrayList();

         for (int var6 = Math.min(var0.readVarInt(), 4096); var6 > 0; var6--) {
            var8.add(var0.readUtf(1024));
         }

         ArrayList var9 = new ArrayList();

         for (int var7 = Math.min(var0.readVarInt(), 1024); var7 > 0; var7--) {
            var9.add(var0.readUtf(1024));
         }

         return new WorldgenShare.Seed(var1, var2, var3, var4, var8, var9);
      });

      private static byte[] deflate(String var0) {
         Deflater var1 = new Deflater(9);

         try {
            var1.setInput(var0.getBytes(StandardCharsets.UTF_8));
            var1.finish();
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            byte[] var3 = new byte[65536];

            while (!var1.finished()) {
               var2.write(var3, 0, var1.deflate(var3));
            }

            return var2.toByteArray();
         } finally {
            var1.end();
         }
      }

      private static String inflate(byte[] var0) {
         Inflater var1 = new Inflater();

         try {
            var1.setInput(var0);
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            byte[] var3 = new byte[65536];

            while (!var1.finished()) {
               int var4 = var1.inflate(var3);
               if (var4 == 0 && (var1.needsInput() || var1.needsDictionary())) {
                  break;
               }

               var2.write(var3, 0, var4);
               if (var2.size() > 67108864) {
                  throw new IllegalArgumentException("dimension larger than 64 MB");
               }
            }

            return var2.toString(StandardCharsets.UTF_8);
         } catch (DataFormatException var8) {
            throw new IllegalArgumentException(var8);
         } finally {
            var1.end();
         }
      }

      public Type<WorldgenShare.Seed> type() {
         return TYPE;
      }
   }

   private record Source(WorldgenShare.Entry entry, List<Path> roots, @Nullable Path file) {
   }
}
