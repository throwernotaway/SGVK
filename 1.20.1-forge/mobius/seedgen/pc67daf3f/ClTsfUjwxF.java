package mobius.seedgen.pc67daf3f;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.core.platform.Loader;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.RegistryAccess.ImmutableRegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.RegistryDataLoader.RegistryData;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.tags.TagManager;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;

public final class ClTsfUjwxF {
   private static final boolean fCpMWJhzJV = Boolean.getBoolean("seedgen.landOnly");
   private static final Set<String> fjGfrfHavA = Set.of("dimension_type", "world_clock", "timeline", "dimension");
   public static final String PACK_FOLDER = "SGVK-server-mods-and-datapacks";
   private static volatile Registry<LevelStem> frsSahnCRw;
   private static volatile Frozen flrDjWxoKr;
   private static volatile boolean fBwWSmyshn;
   private static volatile boolean fCcSXSWGfo;
   private static volatile List<String> fdryYbvHUM = List.of();
   private static volatile ClTsfUjwxF.NWeVhdECUi fZFwilVuvE;
   private static volatile String fWvHkZgKeX;
   private static volatile boolean fbWlxBXhMX;
   private static volatile StructureTemplateManager fialaUWhfG;
   private static volatile boolean feIvqwYnrQ;

   public static String lastError() {
      get();
      return fWvHkZgKeX;
   }

   public static boolean vanillaTerrain() {
      get();
      return fbWlxBXhMX;
   }

   public static void useServerPacks(ClTsfUjwxF.NWeVhdECUi var0) {
      fZFwilVuvE = var0;
      reload();
   }

   public static ClTsfUjwxF.NWeVhdECUi serverPacks() {
      return fZFwilVuvE;
   }

   private ClTsfUjwxF() {
   }

   public static Frozen get() {
      Frozen var0 = flrDjWxoKr;
      if (var0 == null && !fBwWSmyshn) {
         synchronized (ClTsfUjwxF.class) {
            if (flrDjWxoKr == null && !fBwWSmyshn) {
               fBwWSmyshn = true;
               flrDjWxoKr = mvyWatCFkI();
               return flrDjWxoKr;
            } else {
               return flrDjWxoKr;
            }
         }
      } else {
         return var0;
      }
   }

   public static void reload() {
      synchronized (ClTsfUjwxF.class) {
         flrDjWxoKr = null;
         fWvHkZgKeX = null;
         frsSahnCRw = null;
         fBwWSmyshn = false;
         fCcSXSWGfo = false;
         fdryYbvHUM = List.of();
         fialaUWhfG = null;
         feIvqwYnrQ = false;
      }
   }

   public static String stamp() {
      ClTsfUjwxF.NWeVhdECUi var0 = fZFwilVuvE;
      if (var0 != null) {
         return "server-" + var0.stamp();
      }

      Path var1 = Loader.IT.gameDir().resolve("SGVK-server-mods-and-datapacks");
      StringBuilder var2 = new StringBuilder();

      try (Stream var3 = Files.isDirectory(var1) ? Files.list(var1) : Stream.empty()) {
         for (Path var5 : var3.sorted().toList()) {
            var2.append(var5.getFileName())
               .append(':')
               .append(Files.isDirectory(var5) ? "dir" : Files.size(var5))
               .append(':')
               .append(Files.getLastModifiedTime(var5).toMillis())
               .append(';');
         }
      } catch (IOException var8) {
         return "unreadable";
      }

      return var2.isEmpty() ? "none" : Integer.toHexString(var2.toString().hashCode());
   }

   public static boolean fellBack() {
      return fCcSXSWGfo;
   }

   public static List<String> packNames() {
      get();
      return fdryYbvHUM;
   }

   public static Registry<LevelStem> dimensions() {
      get();
      return frsSahnCRw;
   }

   public static StructureTemplateManager templates() {
      if (fialaUWhfG == null && !feIvqwYnrQ) {
         synchronized (ClTsfUjwxF.class) {
            if (fialaUWhfG == null && !feIvqwYnrQ) {
               feIvqwYnrQ = true;
               Frozen var1 = get();
               if (var1 == null) {
                  return null;
               }

               try {
                  PackRepository var2 = new PackRepository(new RepositorySource[]{new ServerPacksSource()});
                  var2.m_10506_();
                  var2.m_10509_(var2.m_10514_());
                  ArrayList var3 = new ArrayList(var2.m_10525_());
                  ArrayList var4 = new ArrayList();
                  if (!fCcSXSWGfo) {
                     mmQnNwvsRi(var3);
                     mGJrcokBmy(var3, var4);
                  }

                  mvSiMKWHnu(var3, var4);
                  MultiPackResourceManager var5 = new MultiPackResourceManager(PackType.SERVER_DATA, var3);
                  fbWlxBXhMX = mGKYFyRUFw(var5);
                  Path var6 = Path.of(System.getProperty("java.io.tmpdir"), "seedgen-templates");
                  LevelStorageAccess var7 = LevelStorageSource.m_78242_(var6).m_78260_("p" + ProcessHandle.current().pid());
                  fialaUWhfG = new StructureTemplateManager(var5, var7, DataFixers.m_14512_(), BuiltInRegistries.f_256975_.m_255303_());
               } catch (IOException | LinkageError | RuntimeException var9) {
                  SeedGenCore.LOGGER.warn("SGVK D0021 {}", var9.toString());
               }
            }
         }
      }

      return fialaUWhfG;
   }

   private static Frozen mvyWatCFkI() {
      Frozen var0 = fCpMWJhzJV ? null : mbAtseVFnj(true, true);
      if (var0 != null) {
         return var0;
      } else {
         Frozen var1 = mbAtseVFnj(true, false);
         if (var1 != null) {
            SeedGenCore.LOGGER
               .warn(
                  "SGVulkanite: Worldgen data read without the registries that shape no terrain, as one of them failed to load. Terrain is unaffected unless a mod's density functions reference such a registry."
               );
            return var1;
         } else {
            fCcSXSWGfo = true;
            SeedGenCore.LOGGER.warn("SGVulkanite: Falling back to vanilla worldgen definitions. Terrain of modded worlds will not match.");
            return mbAtseVFnj(false, true);
         }
      }
   }

   private static List<RegistryData<?>> mEEdNsALoh(List<RegistryData<?>> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (RegistryData var4 : var0) {
         ResourceLocation var5 = var4.f_243794_().m_135782_();
         if (!var5.m_135815_().startsWith("worldgen/") && !fjGfrfHavA.contains(var5.m_135815_()) && "minecraft".equals(var5.m_135827_())) {
            var2.add(var5.toString());
         } else {
            var1.add(var4);
         }
      }

      SeedGenCore.LOGGER.info("SGVK D0022 {} {} {} {}", new Object[]{var1.size(), var0.size(), var2.size(), var2.isEmpty() ? "none" : String.join(", ", var2)});
      return var1;
   }

   private static Frozen mbAtseVFnj(boolean var0, boolean var1) {
      long var2 = System.nanoTime();

      try {
         PackRepository var4 = new PackRepository(new RepositorySource[]{new ServerPacksSource()});
         var4.m_10506_();
         var4.m_10509_(var4.m_10514_());
         ArrayList var21 = new ArrayList(var4.m_10525_());
         int var22 = var0 ? mmQnNwvsRi(var21) : 0;
         ArrayList var7 = new ArrayList();
         if (var0) {
            var22 += mGJrcokBmy(var21, var7);
         }

         int var8 = fZFwilVuvE != null ? mxtUKhZMXx(var21, var7) : mvSiMKWHnu(var21, var7);
         fdryYbvHUM = List.copyOf(var7);
         MultiPackResourceManager var9 = new MultiPackResourceManager(PackType.SERVER_DATA, var21);

         Frozen var10;
         try {
            Frozen var11 = RegistryAccess.m_206165_(BuiltInRegistries.f_257047_);
            List var12 = var1 ? mDXytGhVzK(var0) : mEEdNsALoh(mDXytGhVzK(var0));
            Frozen var13 = RegistryDataLoader.m_247207_(var9, var11, var12);
            var13.m_206193_().forEach(var1x -> mEExbSGeAV(var9, var1x.f_206234_()));
            int var14 = 0;

            try {
               Frozen var15 = new ImmutableRegistryAccess(Stream.concat(var11.m_206193_(), var13.m_206193_())).m_203557_();
               Frozen var16 = RegistryDataLoader.m_247207_(var9, var15, RegistryDataLoader.f_244547_);
               frsSahnCRw = var16.m_175515_(Registries.f_256862_);
               var14 = frsSahnCRw.m_13562_();
            } catch (LinkageError | Exception var18) {
               SeedGenCore.LOGGER
                  .warn(
                     "SGVulkanite could not read this games dimension definitions, so biomes are placed the way the world type places them: {}",
                     var18.toString()
                  );
            }

            fdryYbvHUM = List.copyOf(var7);
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0023 {} {} {} {} {} {}",
                  new Object[]{
                     (System.nanoTime() - var2) / 1000000L,
                     var13.m_175515_(Registries.f_256952_).m_13562_(),
                     var13.m_175515_(Registries.f_256932_).m_13562_(),
                     var14,
                     var22,
                     var8
                  }
               );
            var10 = new ImmutableRegistryAccess(Stream.concat(RegistryAccess.m_206165_(BuiltInRegistries.f_257047_).m_206193_(), var13.m_206193_()))
               .m_203557_();
         } catch (Throwable var19) {
            try {
               var9.close();
            } catch (Throwable var17) {
               var19.addSuppressed(var17);
            }

            throw var19;
         }

         var9.close();
         return var10;
      } catch (LinkageError | Exception var20) {
         if (var0 && var1) {
            StringBuilder var5 = new StringBuilder();

            for (Throwable var6 = var20; var6 != null && var5.length() < 20000; var6 = var6.getCause()) {
               var5.append(var6).append('\n');
            }

            fWvHkZgKeX = var5.toString();
         }

         SeedGenCore.LOGGER
            .warn(
               "SGVulkanite could not read this games worldgen data {} the mods own: {}",
               new Object[]{var0 ? "including" : "even without", var20.toString(), var20}
            );
         return null;
      }
   }

   private static boolean mGKYFyRUFw(CloseableResourceManager var0) {
      for (String var2 : List.of("worldgen/noise_settings", "worldgen/density_function", "worldgen/noise")) {
         for (Entry var4 : var0.m_214159_(var2, var0x -> var0x.m_135815_().endsWith(".json")).entrySet()) {
            String var5 = ((Resource)var4.getValue()).m_215506_();
            if (!"vanilla".equals(var5) && !"sgvulkanite/minecraft".equals(var5)) {
               SeedGenCore.LOGGER.info("SGVK D0024 {} {}", var4.getKey(), ((Resource)var4.getValue()).m_215506_());
               return false;
            }
         }
      }

      return true;
   }

   private static List<RegistryData<?>> mDXytGhVzK(boolean var0) {
      if (!var0) {
         return RegistryDataLoader.f_243803_;
      }

      for (String var4 : new String[]{"getWorldRegistries", "getDynamicRegistries"}) {
         try {
            if (Class.forName("net.fabricmc.fabric.api.event.registry.DynamicRegistries").getMethod(var4).invoke(null) instanceof List var5 && !var5.isEmpty()) {
               return var5;
            }
         } catch (RuntimeException | LinkageError | ReflectiveOperationException var7) {
         }
      }

      return RegistryDataLoader.f_243803_;
   }

   private static int mxtUKhZMXx(List<PackResources> var0, List<String> var1) {
      int var2 = 0;

      for (Path var4 : fZFwilVuvE.packs()) {
         PackResources var5 = mwGvDdXerF(var4);
         if (var5 != null) {
            var0.add(var5);
            var1.add(String.valueOf(var4.getFileName()));
            var2++;
         }
      }

      return var2;
   }

   private static int mmQnNwvsRi(List<PackResources> var0) {
      int var1 = 0;
      ClTsfUjwxF.NWeVhdECUi var2 = fZFwilVuvE;

      for (Loader.Mod var4 : Loader.IT.mods()) {
         if (var2 == null || var2.mods().contains(var4.idVersion())) {
            for (Path var6 : var4.roots()) {
               try {
                  if (Files.exists(var6.resolve("data"))) {
                     var0.add(new PathPackResources("sgvulkanite/" + var4.id(), var6, true));
                     var1++;
                  }
               } catch (LinkageError | RuntimeException var8) {
               }
            }
         }
      }

      return var1;
   }

   private static void mShSeaohaZ(List<Pack> var0) {
      try {
         Class var1 = Class.forName("net.fabricmc.fabric.impl.resource.loader.ResourceManagerHelperImpl");
         Consumer var2 = var0::add;
         var1.getMethod("registerBuiltinResourcePacks", PackType.class, Consumer.class).invoke(null, PackType.SERVER_DATA, var2);
      } catch (ReflectiveOperationException | LinkageError var3) {
         SeedGenCore.LOGGER.debug("No built-in data packs to read: {}", var3.toString());
      }
   }

   private static int mGJrcokBmy(List<PackResources> var0, List<String> var1) {
      ArrayList var2 = new ArrayList();
      mShSeaohaZ(var2);
      var2.sort(Comparator.comparing(Pack::m_10446_));
      int var3 = 0;

      for (Pack var5 : var2) {
         if (var5.m_10449_() && var0.stream().noneMatch(var1x -> var1x.m_5542_().equals(var5.m_10446_()))) {
            var0.add(var5.m_10445_());
            var1.add(var5.m_10446_());
            var3++;
            SeedGenCore.LOGGER.info("SGVK D0025 {}", var5.m_10446_());
         }
      }

      return var3;
   }

   private static int mvSiMKWHnu(List<PackResources> var0, List<String> var1) {
      Path var2 = Loader.IT.gameDir().resolve("SGVK-server-mods-and-datapacks");
      int var3 = 0;

      try {
         Files.createDirectories(var2);

         try (Stream var4 = Files.list(var2)) {
            for (Path var6 : var4.toList()) {
               PackResources var7 = mwGvDdXerF(var6);
               if (var7 != null) {
                  var0.add(var7);
                  var1.add(String.valueOf(var6.getFileName()));
                  var3++;
               }
            }
         }
      } catch (IOException var10) {
         SeedGenCore.LOGGER.warn("SGVulkanite could not read {}: {}", var2, var10.toString());
      }

      return var3;
   }

   private static PackResources mwGvDdXerF(Path var0) {
      try {
         String var1 = String.valueOf(var0.getFileName());
         if (Files.isDirectory(var0)) {
            Path var5 = mRqKOzHTJH(var0);
            if (var5 == null) {
               SeedGenCore.LOGGER.warn("SGVK D0026 {}", var1);
               return null;
            } else {
               return new PathPackResources("sgvulkanite-datapacks/" + var1, var5, true);
            }
         } else if (!var1.toLowerCase(Locale.ROOT).endsWith(".zip") && !var1.toLowerCase(Locale.ROOT).endsWith(".jar")) {
            return null;
         } else {
            FileSystem var2 = FileSystems.newFileSystem(var0);
            Path var3 = mRqKOzHTJH(var2.getPath("/"));
            if (var3 == null) {
               SeedGenCore.LOGGER.warn("SGVK D0026 {}", var1);
               return null;
            } else {
               return new PathPackResources("sgvulkanite-datapacks/" + var1, var3, true);
            }
         }
      } catch (LinkageError | Exception var4) {
         SeedGenCore.LOGGER.warn("SGVK D0027 {} {}", var0, var4.toString());
         return null;
      }
   }

   private static Path mRqKOzHTJH(Path var0) {
      try {
         if (Files.exists(var0.resolve("data"))) {
            return var0;
         }

         try (Stream var1 = Files.list(var0)) {
            for (Path var3 : var1.toList()) {
               if (Files.isDirectory(var3) && Files.exists(var3.resolve("data"))) {
                  return var3;
               }
            }
         }

         return null;
      } catch (IOException var7) {
         return null;
      }
   }

   static String nameOf(Path var0) {
      Path var1 = var0.getFileName();
      if (var1 != null) {
         return var1.toString();
      }

      String var2 = var0.getFileSystem().toString();
      int var3 = Math.max(var2.lastIndexOf(47), var2.lastIndexOf(File.separatorChar));
      return var3 >= 0 && var3 < var2.length() - 1 ? var2.substring(var3 + 1) : var2;
   }

   private static <T> void mEExbSGeAV(ResourceManager var0, Registry<T> var1) {
      TagLoader var2 = new TagLoader(var1x -> var1.m_203636_(ResourceKey.m_135785_(var1.m_123023_(), var1x)), TagManager.m_203918_(var1.m_123023_()));
      HashMap var3 = new HashMap();
      var2.m_203900_(var0).forEach((var2x, var3x) -> var3.put(TagKey.m_203882_(var1.m_123023_(), var2x), List.copyOf(var3x)));
      var1.m_203652_(var3);
   }

   public record NWeVhdECUi(List<Path> packs, Set<String> mods, String stamp) {
   }
}
