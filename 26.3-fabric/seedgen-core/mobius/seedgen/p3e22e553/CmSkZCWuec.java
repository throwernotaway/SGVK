package mobius.seedgen.p3e22e553;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Consumer;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.core.platform.Loader;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Registry.PendingTags;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.RegistryAccess.ImmutableRegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.RegistryDataLoader.RegistryData;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;

public final class CmSkZCWuec {
   private static final boolean ftaYMzlHql = Boolean.getBoolean("seedgen.landOnly");
   private static final Set<String> fJjuUNEOQE = Set.of("dimension_type", "world_clock", "timeline", "dimension");
   public static final String PACK_FOLDER = "SGVK-server-mods-and-datapacks";
   private static volatile Registry<LevelStem> fYwpkPLvDz;
   private static volatile Frozen fDneAPacVs;
   private static volatile boolean fgZesIMmae;
   private static volatile boolean fmwgDjDXcE;
   private static volatile List<String> fqiJVPwXWl = List.of();
   private static volatile CmSkZCWuec.NGkRTvoDCi fFaeVskIHo;
   private static volatile String fkzLLUrWay;
   private static volatile boolean fwWkXErVCt;
   private static volatile StructureTemplateManager fRirXGHEpz;
   private static volatile boolean foojpXTORi;

   public static String lastError() {
      get();
      return fkzLLUrWay;
   }

   public static boolean vanillaTerrain() {
      get();
      return fwWkXErVCt;
   }

   public static void useServerPacks(CmSkZCWuec.NGkRTvoDCi var0) {
      fFaeVskIHo = var0;
      reload();
   }

   public static CmSkZCWuec.NGkRTvoDCi serverPacks() {
      return fFaeVskIHo;
   }

   private CmSkZCWuec() {
   }

   public static Frozen get() {
      Frozen var0 = fDneAPacVs;
      if (var0 == null && !fgZesIMmae) {
         synchronized (CmSkZCWuec.class) {
            if (fDneAPacVs == null && !fgZesIMmae) {
               fgZesIMmae = true;
               fDneAPacVs = mHLGRJwfKp();
               return fDneAPacVs;
            } else {
               return fDneAPacVs;
            }
         }
      } else {
         return var0;
      }
   }

   public static void reload() {
      synchronized (CmSkZCWuec.class) {
         fDneAPacVs = null;
         fkzLLUrWay = null;
         fYwpkPLvDz = null;
         fgZesIMmae = false;
         fmwgDjDXcE = false;
         fqiJVPwXWl = List.of();
         fRirXGHEpz = null;
         foojpXTORi = false;
      }
   }

   public static String stamp() {
      CmSkZCWuec.NGkRTvoDCi var0 = fFaeVskIHo;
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
      return fmwgDjDXcE;
   }

   public static List<String> packNames() {
      get();
      return fqiJVPwXWl;
   }

   public static Registry<LevelStem> dimensions() {
      get();
      return fYwpkPLvDz;
   }

   public static StructureTemplateManager templates() {
      if (fRirXGHEpz == null && !foojpXTORi) {
         synchronized (CmSkZCWuec.class) {
            if (fRirXGHEpz == null && !foojpXTORi) {
               foojpXTORi = true;
               Frozen var1 = get();
               if (var1 == null) {
                  return null;
               }

               try {
                  PackRepository var2 = ServerPacksSource.createVanillaTrustedRepository();
                  var2.reload();
                  var2.setSelected(var2.getAvailableIds());
                  ArrayList var3 = new ArrayList(var2.openAllSelected());
                  ArrayList var4 = new ArrayList();
                  if (!fmwgDjDXcE) {
                     mbyVpmXzsf(var3);
                     mawtsyjVnx(var3, var4);
                  }

                  mBqyVptmTy(var3, var4);
                  MultiPackResourceManager var5 = new MultiPackResourceManager(PackType.SERVER_DATA, var3);
                  fwWkXErVCt = mmespoHGjJ(var5);
                  Path var6 = Path.of(System.getProperty("java.io.tmpdir"), "seedgen-templates");
                  LevelStorageAccess var7 = LevelStorageSource.createDefault(var6).createAccess("p" + ProcessHandle.current().pid());
                  fRirXGHEpz = new StructureTemplateManager(var5, var7, DataFixers.getDataFixer(), BuiltInRegistries.BLOCK);
               } catch (IOException | LinkageError | RuntimeException var9) {
                  SeedGenCore.LOGGER.warn("SGVK D0022 {}", var9.toString());
               }
            }
         }
      }

      return fRirXGHEpz;
   }

   private static Frozen mHLGRJwfKp() {
      Frozen var0 = ftaYMzlHql ? null : mhQyazojng(true, true);
      if (var0 != null) {
         return var0;
      } else {
         Frozen var1 = mhQyazojng(true, false);
         if (var1 != null) {
            SeedGenCore.LOGGER
               .warn(
                  "SGVulkanite: Worldgen data read without the registries that shape no terrain, as one of them failed to load. Terrain is unaffected unless a mod's density functions reference such a registry."
               );
            return var1;
         } else {
            fmwgDjDXcE = true;
            SeedGenCore.LOGGER.warn("SGVulkanite: Falling back to vanilla worldgen definitions. Terrain of modded worlds will not match.");
            return mhQyazojng(false, true);
         }
      }
   }

   private static List<RegistryData<?>> mNsaOBjpPa(List<RegistryData<?>> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (RegistryData var4 : var0) {
         Identifier var5 = var4.key().identifier();
         if (!var5.getPath().startsWith("worldgen/") && !fJjuUNEOQE.contains(var5.getPath()) && "minecraft".equals(var5.getNamespace())) {
            var2.add(var5.toString());
         } else {
            var1.add(var4);
         }
      }

      SeedGenCore.LOGGER.info("SGVK D0023 {} {} {} {}", new Object[]{var1.size(), var0.size(), var2.size(), var2.isEmpty() ? "none" : String.join(", ", var2)});
      return var1;
   }

   private static Frozen mhQyazojng(boolean var0, boolean var1) {
      long var2 = System.nanoTime();

      try {
         PackRepository var4 = ServerPacksSource.createVanillaTrustedRepository();
         var4.reload();
         var4.setSelected(var4.getAvailableIds());
         ArrayList var21 = new ArrayList(var4.openAllSelected());
         int var22 = var0 ? mbyVpmXzsf(var21) : 0;
         ArrayList var7 = new ArrayList();
         if (var0) {
            var22 += mawtsyjVnx(var21, var7);
         }

         int var8 = fFaeVskIHo != null ? mAuRIqoAcO(var21, var7) : mBqyVptmTy(var21, var7);
         fqiJVPwXWl = List.copyOf(var7);
         MultiPackResourceManager var9 = new MultiPackResourceManager(PackType.SERVER_DATA, var21);

         Frozen var10;
         try {
            ArrayList var11 = new ArrayList();
            RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY).registries().forEach(var1x -> var11.add(var1x.value()));
            List var12 = var1 ? munAohKDWL(var0) : mNsaOBjpPa(munAohKDWL(var0));
            Frozen var13 = (Frozen)RegistryDataLoader.load(var9, var11, var12, ForkJoinPool.commonPool()).join();

            for (PendingTags var15 : TagLoader.loadTagsForExistingRegistries(var9, var13)) {
               var15.apply();
            }

            int var23 = 0;

            try {
               ArrayList var24 = new ArrayList(var11);
               var13.registries().forEach(var1x -> var24.add(var1x.value()));
               Frozen var16 = (Frozen)RegistryDataLoader.load(var9, var24, RegistryDataLoader.DIMENSION_REGISTRIES, ForkJoinPool.commonPool()).join();
               fYwpkPLvDz = var16.lookupOrThrow(Registries.LEVEL_STEM);
               var23 = fYwpkPLvDz.size();
            } catch (LinkageError | Exception var18) {
               SeedGenCore.LOGGER
                  .warn(
                     "SGVulkanite could not read this games dimension definitions, so biomes are placed the way the world type places them: {}",
                     var18.toString()
                  );
            }

            fqiJVPwXWl = List.copyOf(var7);
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0024 {} {} {} {} {} {}",
                  new Object[]{
                     (System.nanoTime() - var2) / 1000000L,
                     var13.lookupOrThrow(Registries.BIOME).size(),
                     var13.lookupOrThrow(Registries.NOISE_SETTINGS).size(),
                     var23,
                     var22,
                     var8
                  }
               );
            var10 = new ImmutableRegistryAccess(
                  Stream.concat(RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY).registries(), var13.registries())
               )
               .freeze();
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

            fkzLLUrWay = var5.toString();
         }

         SeedGenCore.LOGGER
            .warn(
               "SGVulkanite could not read this games worldgen data {} the mods own: {}",
               new Object[]{var0 ? "including" : "even without", var20.toString(), var20}
            );
         return null;
      }
   }

   private static boolean mmespoHGjJ(CloseableResourceManager var0) {
      for (String var2 : List.of("worldgen/noise_settings", "worldgen/density_function", "worldgen/noise")) {
         for (Entry var4 : var0.listResources(var2, var0x -> var0x.getPath().endsWith(".json")).entrySet()) {
            String var5 = ((Resource)var4.getValue()).sourcePackId();
            if (!"vanilla".equals(var5) && !"sgvulkanite/minecraft".equals(var5)) {
               SeedGenCore.LOGGER.info("SGVK D0025 {} {}", var4.getKey(), ((Resource)var4.getValue()).sourcePackId());
               return false;
            }
         }
      }

      return true;
   }

   private static List<RegistryData<?>> munAohKDWL(boolean var0) {
      if (!var0) {
         return RegistryDataLoader.WORLD_REGISTRIES;
      }

      for (String var4 : new String[]{"getWorldRegistries", "getDynamicRegistries"}) {
         try {
            if (Class.forName("net.fabricmc.fabric.api.event.registry.DynamicRegistries").getMethod(var4).invoke(null) instanceof List var5 && !var5.isEmpty()) {
               return var5;
            }
         } catch (RuntimeException | LinkageError | ReflectiveOperationException var7) {
         }
      }

      return RegistryDataLoader.WORLD_REGISTRIES;
   }

   private static int mAuRIqoAcO(List<PackResources> var0, List<String> var1) {
      int var2 = 0;

      for (Path var4 : fFaeVskIHo.packs()) {
         PackResources var5 = mpGqEhcZKp(var4);
         if (var5 != null) {
            var0.add(var5);
            var1.add(String.valueOf(var4.getFileName()));
            var2++;
         }
      }

      return var2;
   }

   private static int mbyVpmXzsf(List<PackResources> var0) {
      int var1 = 0;
      CmSkZCWuec.NGkRTvoDCi var2 = fFaeVskIHo;

      for (Loader.Mod var4 : Loader.IT.mods()) {
         if (var2 == null || var2.mods().contains(var4.idVersion())) {
            for (Path var6 : var4.roots()) {
               try {
                  if (Files.exists(var6.resolve("data"))) {
                     var0.add(new PathPackResources(mdiIBsGaVB("sgvulkanite/" + var4.id(), var4.id()), var6));
                     var1++;
                  }
               } catch (LinkageError | RuntimeException var8) {
               }
            }
         }
      }

      return var1;
   }

   private static void mdNKnNMUDn(List<Pack> var0) {
      try {
         Class var1 = Class.forName("net.fabricmc.fabric.impl.resource.loader.ResourceManagerHelperImpl");
         Consumer var2 = var0::add;
         var1.getMethod("registerBuiltinResourcePacks", PackType.class, Consumer.class).invoke(null, PackType.SERVER_DATA, var2);
      } catch (ReflectiveOperationException | LinkageError var3) {
         SeedGenCore.LOGGER.debug("No built-in data packs to read: {}", var3.toString());
      }
   }

   private static int mawtsyjVnx(List<PackResources> var0, List<String> var1) {
      ArrayList var2 = new ArrayList();
      mdNKnNMUDn(var2);
      var2.sort(Comparator.comparing(Pack::getId));
      int var3 = 0;

      for (Pack var5 : var2) {
         if (var5.isRequired() && var0.stream().noneMatch(var1x -> var1x.packId().equals(var5.getId()))) {
            var5.open().forEach(var0::add);
            var1.add(var5.getId());
            var3++;
            SeedGenCore.LOGGER.info("SGVK D0026 {}", var5.getId());
         }
      }

      return var3;
   }

   private static int mBqyVptmTy(List<PackResources> var0, List<String> var1) {
      Path var2 = Loader.IT.gameDir().resolve("SGVK-server-mods-and-datapacks");
      int var3 = 0;

      try {
         Files.createDirectories(var2);

         try (Stream var4 = Files.list(var2)) {
            for (Path var6 : var4.toList()) {
               PackResources var7 = mpGqEhcZKp(var6);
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

   private static PackResources mpGqEhcZKp(Path var0) {
      try {
         String var1 = String.valueOf(var0.getFileName());
         if (Files.isDirectory(var0)) {
            Path var5 = mnvsjxBeel(var0);
            if (var5 == null) {
               SeedGenCore.LOGGER.warn("SGVK D0027 {}", var1);
               return null;
            } else {
               return new PathPackResources(mdiIBsGaVB("sgvulkanite-datapacks/" + var1, var1), var5);
            }
         } else if (!var1.toLowerCase(Locale.ROOT).endsWith(".zip") && !var1.toLowerCase(Locale.ROOT).endsWith(".jar")) {
            return null;
         } else {
            FileSystem var2 = FileSystems.newFileSystem(var0);
            Path var3 = mnvsjxBeel(var2.getPath("/"));
            if (var3 == null) {
               SeedGenCore.LOGGER.warn("SGVK D0027 {}", var1);
               return null;
            } else {
               return new PathPackResources(mdiIBsGaVB("sgvulkanite-datapacks/" + var1, var1), var3);
            }
         }
      } catch (LinkageError | Exception var4) {
         SeedGenCore.LOGGER.warn("SGVK D0028 {} {}", var0, var4.toString());
         return null;
      }
   }

   private static Path mnvsjxBeel(Path var0) {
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

   private static PackLocationInfo mdiIBsGaVB(String var0, String var1) {
      return new PackLocationInfo(var0, Component.literal(var1), PackSource.BUILT_IN, Optional.empty());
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

   public record NGkRTvoDCi(List<Path> packs, Set<String> mods, String stamp) {
   }
}
