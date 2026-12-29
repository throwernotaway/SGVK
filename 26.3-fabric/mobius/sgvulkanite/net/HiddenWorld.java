package mobius.sgvulkanite.net;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.WorldLoader;
import net.minecraft.server.WorldStem;
import net.minecraft.server.WorldLoader.DataLoadOutput;
import net.minecraft.server.WorldLoader.InitConfig;
import net.minecraft.server.WorldLoader.PackConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.progress.LevelLoadListener;
import net.minecraft.server.level.progress.LevelLoadListener.Stage;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.util.Util;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.DataPackConfig;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.LevelSettings.DifficultySettings;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.WorldDimensions;
import net.minecraft.world.level.levelgen.WorldGenSettings;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.WorldDimensions.Complete;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.LevelData.RespawnData;
import net.minecraft.world.level.storage.LevelDataAndDimensions.WorldDataAndGenSettings;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;
import org.jspecify.annotations.Nullable;

public final class HiddenWorld extends IntegratedServer {
   private static final Object LOCK = new Object();
   private static volatile @Nullable HiddenWorld running;
   private static volatile @Nullable String runningKey;
   private static volatile @Nullable String failedKey;
   private static volatile String problem = "";
   private static volatile List<String> missingPacks = List.of();
   private static final LevelLoadListener QUIET = new LevelLoadListener() {
      public void start(Stage var1, int var2) {
      }

      public void update(Stage var1, int var2, int var3) {
      }

      public void finish(Stage var1) {
      }

      public void updateFocus(ResourceKey<Level> var1, ChunkPos var2) {
      }
   };
   private final Path folder;
   private static volatile @Nullable HiddenWorld stopping;

   private HiddenWorld(Thread var1, Minecraft var2, LevelStorageAccess var3, PackRepository var4, WorldStem var5, Path var6) {
      super(var1, var2, var3, var4, var5, Optional.empty(), var2.services(), QUIET);
      Multiplayer.HIDDEN.add(this);
      this.folder = var6;
   }

   public boolean saveAllChunks(boolean var1, boolean var2, boolean var3) {
      return true;
   }

   public boolean saveEverything(boolean var1, boolean var2, boolean var3) {
      return true;
   }

   public static @Nullable ServerLevel level(ResourceKey<Level> var0) {
      HiddenWorld var1 = running;
      return var1 != null && var1.isRunning() ? var1.getLevel(var0) : null;
   }

   public static @Nullable String key() {
      return running == null ? null : runningKey;
   }

   public static long hash(String var0) {
      return ServerTileDisk.hash(var0);
   }

   public static String problem() {
      return problem;
   }

   public static List<String> missingPacks() {
      return missingPacks;
   }

   public static @Nullable HiddenWorld get(HiddenWorld.Spec var0) {
      synchronized (LOCK) {
         HiddenWorld var2 = running;
         if (var2 != null && var0.key().equals(runningKey) && var2.isRunning()) {
            return var2;
         }

         if (var0.key().equals(failedKey)) {
            return null;
         }

         stopNow();

         HiddenWorld var10000;
         try {
            HiddenWorld var3 = start(var0);
            running = var3;
            runningKey = var0.key();
            problem = "";
            var10000 = var3;
         } catch (Exception var5) {
            failedKey = var0.key();
            problem = var5 instanceof ExecutionException && var5.getCause() != null ? var5.getCause().toString() : var5.toString();
            SGVulkanite.LOGGER.warn("SGVulkanite: The world for the LODs of this server did not start", var5);
            return null;
         }

         return var10000;
      }
   }

   public static void stop() {
      synchronized (LOCK) {
         stopNow();
         failedKey = null;
      }
   }

   public static void stopForQuit() {
      HiddenWorld var0;
      synchronized (LOCK) {
         var0 = running;
         running = null;
         runningKey = null;
      }

      for (HiddenWorld var4 : new HiddenWorld[]{var0, stopping}) {
         if (var4 != null) {
            var4.halt(false);

            try {
               var4.getRunningThread().join(10000L);
            } catch (InterruptedException var6) {
               Thread.currentThread().interrupt();
            }

            Multiplayer.HIDDEN.remove(var4);
         }
      }
   }

   private static void stopNow() {
      HiddenWorld var0 = running;
      running = null;
      runningKey = null;
      if (var0 != null) {
         stopping = var0;
         Thread var1 = new Thread(() -> {
            try {
               var0.halt(true);
            } catch (RuntimeException var3) {
               SGVulkanite.LOGGER.warn("SGVulkanite: The world for the LODs did not stop cleanly", var3);
            }

            Multiplayer.HIDDEN.remove(var0);

            try {
               Thread.sleep(30000L);
            } catch (InterruptedException var2) {
               Thread.currentThread().interrupt();
            }

            deleteTree(var0.folder);
         }, "SGVulkanite hidden world stop");
         var1.setDaemon(true);
         var1.start();
      }
   }

   private static HiddenWorld start(HiddenWorld.Spec var0) throws Exception {
      Minecraft var1 = Minecraft.getInstance();
      long var2 = System.nanoTime();
      Path var4 = Migration.folder(var1.gameDirectory.toPath()).resolve("hidden");
      Files.createDirectories(var4);

      try (Stream var5 = Files.list(var4)) {
         for (Path var7 : var5.toList()) {
            if (Files.getLastModifiedTime(var7).toMillis() < System.currentTimeMillis() - 3600000L) {
               deleteTree(var7);
            }
         }
      }

      String var23 = "world-" + Long.toHexString(System.currentTimeMillis());
      Path var24 = var4.resolve(var23);
      LevelStorageAccess var25 = LevelStorageSource.createDefault(var4).createAccess(var23);

      try {
         Path var8 = var25.getLevelPath(LevelResource.DATAPACK_DIR);
         Files.createDirectories(var8);

         for (Entry var10 : var0.datapacks().entrySet()) {
            WorldgenFiles.copyAsPack((Path)var10.getValue(), var8.resolve((String)var10.getKey()));
         }

         PackRepository var26 = ServerPacksSource.createPackRepository(var25);
         DataPackConfig var27 = DataPackConfig.DEFAULT;
         ArrayList var11 = new ArrayList();
         if (var0.packs() != null) {
            var26.reload();
            ArrayList var12 = new ArrayList();

            for (String var14 : var0.packs()) {
               if (var26.isAvailable(var14)) {
                  var12.add(var14);
               } else {
                  var11.add(var14);
               }
            }

            List var29 = var26.getAvailableIds().stream().filter(var1x -> !var0.packs().contains(var1x)).toList();
            var27 = new DataPackConfig(var12, var29);
         }

         missingPacks = List.copyOf(var11);
         if (!var11.isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0234 {}", var11);
         }

         PackConfig var28 = new PackConfig(var26, new WorldDataConfiguration(var27, var0.features()), false, false);
         InitConfig var30 = new InitConfig(var28, CommandSelection.INTEGRATED, LevelBasedPermissionSet.GAMEMASTER);
         WorldStem var31 = (WorldStem)WorldLoader.load(
               var30,
               var1x -> {
                  WorldDimensions var2x;
                  if (var0.dimensions() != null) {
                     RegistryOps var3 = RegistryOps.create(JsonOps.INSTANCE, var1x.datapackWorldRegistries());
                     LinkedHashMap var4x = new LinkedHashMap();

                     for (Entry var6 : var0.dimensions().entrySet()) {
                        LevelStem var7x = (LevelStem)LevelStem.CODEC
                           .parse(var3, JsonParser.parseString((String)var6.getValue()))
                           .getOrThrow(
                              var1xx -> new IllegalStateException("the dimension " + (String)var6.getKey() + " of the server can not be read here: " + var1xx)
                           );
                        var4x.put(ResourceKey.create(Registries.LEVEL_STEM, Identifier.parse((String)var6.getKey())), var7x);
                     }

                     var2x = new WorldDimensions(var4x);
                  } else {
                     Identifier var8x = var0.preset() == null ? Identifier.withDefaultNamespace("normal") : var0.preset();
                     var2x = ((WorldPreset)((Reference)var1x.datapackWorldRegistries()
                              .lookupOrThrow(Registries.WORLD_PRESET)
                              .get(ResourceKey.create(Registries.WORLD_PRESET, var8x))
                              .orElseThrow(() -> new IllegalStateException("there is no world type " + var8x + " in this game")))
                           .value())
                        .createWorldDimensions();
                  }

                  Complete var9 = var2x.bake(var1x.datapackDimensions().lookupOrThrow(Registries.LEVEL_STEM));
                  LevelSettings var10x = new LevelSettings("SGVulkanite", GameType.SPECTATOR, DifficultySettings.DEFAULT, false, var1x.dataConfiguration());
                  PrimaryLevelData var11x = new PrimaryLevelData(var10x, var9.specialWorldProperty(), var9.lifecycle());
                  var11x.setSpawn(RespawnData.of(Level.OVERWORLD, BlockPos.ZERO.above(64), 0.0F, 0.0F));
                  var11x.setInitialized(true);
                  return new DataLoadOutput(
                     new WorldDataAndGenSettings(var11x, new WorldGenSettings(new WorldOptions(var0.seed(), true, false), var2x)),
                     var9.dimensionsRegistryAccess()
                  );
               },
               WorldStem::new,
               Util.backgroundExecutor(),
               var1
            )
            .get(5L, TimeUnit.MINUTES);
         AtomicReference var15 = new AtomicReference();
         Thread var16 = new Thread(() -> ((HiddenWorld)var15.get()).runServer(), "SGVulkanite hidden world");
         var16.setDaemon(true);
         var16.setUncaughtExceptionHandler((var0x, var1x) -> SGVulkanite.LOGGER.error("SGVulkanite: The world for the LODs crashed", var1x));
         HiddenWorld var17 = new HiddenWorld(var16, var1, var25, var26, var31, var24);
         var15.set(var17);
         var16.start();
         long var18 = System.nanoTime() + TimeUnit.MINUTES.toNanos(5L);

         while (!var17.isReady()) {
            if (!var16.isAlive() || var17.isStopped()) {
               Multiplayer.HIDDEN.remove(var17);
               throw new IllegalStateException("it stopped while starting, see the log");
            }

            if (System.nanoTime() > var18) {
               var17.halt(false);
               throw new IllegalStateException("it took over 5 minutes to start");
            }

            Thread.sleep(20L);
         }

         SGVulkanite.LOGGER
            .info(
               "SGVK D0235 {} {} {}",
               new Object[]{
                  (System.nanoTime() - var2) / 1000000L,
                  var0.dimensions() == null
                     ? "world type " + (var0.preset() == null ? "normal" : var0.preset())
                     : var0.dimensions().size() + " dimension(s) of the server",
                  var26.getSelectedIds().size()
               }
            );
         return var17;
      } catch (Exception var21) {
         var25.safeClose();
         deleteTree(var24);
         throw var21;
      }
   }

   static void copyTree(Path var0, Path var1) throws IOException {
      if (Files.isDirectory(var0)) {
         try (Stream var2 = Files.walk(var0)) {
            for (Path var4 : var2.toList()) {
               Path var5 = var1.resolve(var0.relativize(var4).toString());
               if (Files.isDirectory(var4)) {
                  Files.createDirectories(var5);
               } else {
                  Files.copy(var4, var5, StandardCopyOption.REPLACE_EXISTING);
               }
            }
         }
      } else {
         Files.copy(var0, var1, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   static void deleteTree(Path var0) {
      if (Files.exists(var0)) {
         try (Stream var1 = Files.walk(var0)) {
            for (Path var3 : var1.sorted(Comparator.reverseOrder()).toList()) {
               Files.deleteIfExists(var3);
            }
         } catch (IOException var6) {
            SGVulkanite.LOGGER.debug("SGVK D0236 {}", var0, var6);
         }
      }
   }

   public record Spec(
      String key,
      long seed,
      @Nullable Map<String, String> dimensions,
      @Nullable Identifier preset,
      @Nullable List<String> packs,
      Map<String, Path> datapacks,
      FeatureFlagSet features
   ) {
   }
}
