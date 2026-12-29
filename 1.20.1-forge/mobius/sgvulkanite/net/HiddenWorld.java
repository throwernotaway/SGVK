package mobius.sgvulkanite.net;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.MinecraftAccessor;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.Services;
import net.minecraft.server.WorldLoader;
import net.minecraft.server.WorldStem;
import net.minecraft.server.WorldLoader.DataLoadOutput;
import net.minecraft.server.WorldLoader.InitConfig;
import net.minecraft.server.WorldLoader.PackConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.DataPackConfig;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.WorldDimensions;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.WorldDimensions.Complete;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;
import org.jspecify.annotations.Nullable;

public final class HiddenWorld extends IntegratedServer {
   private static final Object LOCK = new Object();
   private static volatile @Nullable HiddenWorld running;
   private static volatile @Nullable String runningKey;
   private static volatile @Nullable String failedKey;
   private static volatile String problem = "";
   private static volatile List<String> missingPacks = List.of();
   private static final ChunkProgressListener QUIET = new ChunkProgressListener() {
      public void m_7647_(ChunkPos var1) {
      }

      public void m_5511_(ChunkPos var1, @Nullable ChunkStatus var2) {
      }

      public void m_9662_() {
      }

      public void m_7646_() {
      }
   };
   private final Path folder;
   private static volatile @Nullable HiddenWorld stopping;

   private HiddenWorld(Thread var1, Minecraft var2, LevelStorageAccess var3, PackRepository var4, WorldStem var5, Path var6) {
      super(var1, var2, var3, var4, var5, Services.m_214344_(((MinecraftAccessor)var2).sgvulkanite$authentication(), var2.f_91069_), var0 -> QUIET);
      Multiplayer.HIDDEN.add(this);
      this.folder = var6;
   }

   public boolean m_129885_(boolean var1, boolean var2, boolean var3) {
      return true;
   }

   public boolean m_195514_(boolean var1, boolean var2, boolean var3) {
      return true;
   }

   public static @Nullable ServerLevel level(ResourceKey<Level> var0) {
      HiddenWorld var1 = running;
      return var1 != null && var1.m_130010_() ? var1.m_129880_(var0) : null;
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
         if (var2 != null && var0.key().equals(runningKey) && var2.m_130010_()) {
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
            var4.m_7570_(false);

            try {
               var4.m_6304_().join(10000L);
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
               var0.m_7570_(true);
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
      Minecraft var1 = Minecraft.m_91087_();
      long var2 = System.nanoTime();
      Path var4 = Migration.folder(var1.f_91069_.toPath()).resolve("hidden");
      Files.createDirectories(var4);

      try (Stream var5 = Files.list(var4)) {
         for (Path var7 : var5.toList()) {
            if (Files.getLastModifiedTime(var7).toMillis() < System.currentTimeMillis() - 3600000L) {
               deleteTree(var7);
            }
         }
      }

      String var24 = "world-" + Long.toHexString(System.currentTimeMillis());
      Path var25 = var4.resolve(var24);
      LevelStorageAccess var26 = LevelStorageSource.m_78242_(var4).m_78260_(var24);

      try {
         Path var8 = var26.m_78283_(LevelResource.f_78180_);
         Files.createDirectories(var8);

         for (Entry var10 : var0.datapacks().entrySet()) {
            WorldgenFiles.copyAsPack((Path)var10.getValue(), var8.resolve((String)var10.getKey()));
         }

         PackRepository var27 = ServerPacksSource.m_247728_(var26);
         DataPackConfig var28 = DataPackConfig.f_45842_;
         ArrayList var11 = new ArrayList();
         if (var0.packs() != null) {
            var27.m_10506_();
            ArrayList var12 = new ArrayList();

            for (String var14 : var0.packs()) {
               if (var27.m_10515_(var14)) {
                  var12.add(var14);
               } else {
                  var11.add(var14);
               }
            }

            List var30 = var27.m_10514_().stream().filter(var1x -> !var0.packs().contains(var1x)).toList();
            var28 = new DataPackConfig(var12, var30);
         }

         missingPacks = List.copyOf(var11);
         if (!var11.isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0231 {}", var11);
         }

         PackConfig var29 = new PackConfig(var27, new WorldDataConfiguration(var28, var0.features()), false, false);
         InitConfig var31 = new InitConfig(var29, CommandSelection.INTEGRATED, 2);
         WorldStem var32 = (WorldStem)WorldLoader.m_214362_(
               var31,
               var1x -> {
                  WorldDimensions var2x;
                  if (var0.dimensions() != null) {
                     RegistryOps var3 = RegistryOps.m_255058_(JsonOps.INSTANCE, var1x.f_244104_());
                     LinkedHashMap var4x = new LinkedHashMap();

                     for (Entry var6 : var0.dimensions().entrySet()) {
                        LevelStem var7x = (LevelStem)LevelStem.f_63970_
                           .parse(var3, JsonParser.parseString((String)var6.getValue()))
                           .getOrThrow(false, var1xx -> {
                              throw new IllegalStateException("the dimension " + (String)var6.getKey() + " of the server can not be read here: " + var1xx);
                           });
                        var4x.put(ResourceKey.m_135785_(Registries.f_256862_, new ResourceLocation((String)var6.getKey())), var7x);
                     }

                     MappedRegistry var11x = new MappedRegistry(Registries.f_256862_, Lifecycle.stable());
                     var4x.forEach((var1xx, var2xx) -> var11x.m_255290_(var1xx, var2xx, Lifecycle.stable()));
                     var2x = new WorldDimensions(var11x.m_203521_());
                  } else {
                     ResourceLocation var8x = var0.preset() == null ? new ResourceLocation("normal") : var0.preset();
                     var2x = ((WorldPreset)((Reference)var1x.f_244104_()
                              .m_255025_(Registries.f_256729_)
                              .m_254902_(ResourceKey.m_135785_(Registries.f_256729_, var8x))
                              .orElseThrow(() -> new IllegalStateException("there is no world type " + var8x + " in this game")))
                           .m_203334_())
                        .m_247748_();
                  }

                  Complete var9 = var2x.m_245300_(var1x.f_243759_().m_175515_(Registries.f_256862_));
                  LevelSettings var10x = new LevelSettings(
                     "SGVulkanite", GameType.SPECTATOR, false, Difficulty.NORMAL, false, new GameRules(), var1x.f_244127_()
                  );
                  PrimaryLevelData var12x = new PrimaryLevelData(var10x, new WorldOptions(var0.seed(), true, false), var9.f_244634_(), var9.m_245945_());
                  var12x.m_7250_(BlockPos.f_121853_.m_6630_(64), 0.0F);
                  var12x.m_5555_(true);
                  return new DataLoadOutput(var12x, var9.m_245593_());
               },
               WorldStem::new,
               Util.m_183991_(),
               var1
            )
            .get(5L, TimeUnit.MINUTES);
         AtomicReference var15 = new AtomicReference();
         Thread var16 = new Thread(() -> ((HiddenWorld)var15.get()).m_130011_(), "SGVulkanite hidden world");
         var16.setDaemon(true);
         var16.setUncaughtExceptionHandler((var0x, var1x) -> SGVulkanite.LOGGER.error("SGVulkanite: The world for the LODs crashed", var1x));
         HiddenWorld var17 = new HiddenWorld(var16, var1, var26, var27, var32, var25);
         var15.set(var17);
         var16.start();
         long var18 = System.nanoTime() + TimeUnit.MINUTES.toNanos(5L);

         while (!var17.m_129920_()) {
            if (!var16.isAlive() || var17.m_129918_()) {
               Multiplayer.HIDDEN.remove(var17);
               throw new IllegalStateException("it stopped while starting, see the log");
            }

            if (System.nanoTime() > var18) {
               var17.m_7570_(false);
               throw new IllegalStateException("it took over 5 minutes to start");
            }

            Thread.sleep(20L);
         }

         SGVulkanite.LOGGER
            .info(
               "SGVK D0232 {} {} {}",
               new Object[]{
                  (System.nanoTime() - var2) / 1000000L,
                  var0.dimensions() == null
                     ? "world type " + (var0.preset() == null ? "normal" : var0.preset())
                     : var0.dimensions().size() + " dimension(s) of the server",
                  var27.m_10523_().size()
               }
            );
         return var17;
      } catch (Exception var22) {
         try {
            var26.close();
         } catch (IOException var20) {
         }

         deleteTree(var25);
         throw var22;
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
            SGVulkanite.LOGGER.debug("SGVK D0233 {}", var0, var6);
         }
      }
   }

   public record Spec(
      String key,
      long seed,
      @Nullable Map<String, String> dimensions,
      @Nullable ResourceLocation preset,
      @Nullable List<String> packs,
      Map<String, Path> datapacks,
      FeatureFlagSet features
   ) {
   }
}
