package mobius.sgvulkanite.config;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Function;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpact;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl.Builder;
import me.jellysquid.mods.sodium.client.gui.options.control.ControlValueFormatter;
import me.jellysquid.mods.sodium.client.gui.options.control.CyclingControl;
import me.jellysquid.mods.sodium.client.gui.options.control.SliderControl;
import me.jellysquid.mods.sodium.client.gui.options.control.TickBoxControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.p5e399bb6.CtSpxoIZDu;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

public final class SodiumPages {
   public static final String PREFIX = "SGVK ";
   public static final String FIRST = "SGVK View";
   public static final int PAGES = 5;

   private SodiumPages() {
   }

   private static List<Object> terrain(SGVulkaniteConfig var0) {
      return List.of(
         var0.fancyLeaves,
         var0.threads,
         var0.gpuGenerationMode,
         var0.seedGenTrees,
         var0.seedGenFoliage,
         var0.caves,
         var0.seedGenWaterFeatures,
         var0.seedGenStructures,
         var0.realGeneration,
         var0.realGenerationChunks,
         var0.saveExplored,
         var0.visitedOnly,
         var0.generatedAreaOnly
      );
   }

   public static List<OptionPage> create() {
      SodiumPages.Storage var0 = new SodiumPages.Storage();
      int var1 = Runtime.getRuntime().availableProcessors();
      OptionGroup var2 = OptionGroup.createBuilder()
         .add(bool(var0, "SeedGen Vulkanite", "enabled", (var0x, var1x) -> var0x.enabled = var1x, var0x -> var0x.enabled).build())
         .add(
            slider(
                  var0,
                  "Distance",
                  "distance",
                  0,
                  ConfigValues.DISTANCES.length - 1,
                  1,
                  var0x -> Component.m_237113_(ConfigValues.shortDistanceLabel(ConfigValues.DISTANCES[var0x])),
                  (var0x, var1x) -> var0x.distanceChunks = ConfigValues.DISTANCES[var1x],
                  var0x -> ConfigValues.indexOf(ConfigValues.DISTANCES, var0x.distanceChunks)
               )
               .setImpact(OptionImpact.MEDIUM)
               .build()
         )
         .add(
            slider(
                  var0,
                  "Quality",
                  "quality",
                  0,
                  ConfigValues.QUALITY.length - 1,
                  1,
                  var0x -> Component.m_237113_(ConfigValues.qualityLabel(var0x)),
                  (var0x, var1x) -> var0x.detailPixels = ConfigValues.QUALITY[var1x],
                  var0x -> ConfigValues.nearest(ConfigValues.QUALITY, var0x.detailPixels)
               )
               .setImpact(OptionImpact.HIGH)
               .build()
         )
         .add(
            cycle(
                  var0,
                  "Fog",
                  "fog",
                  SGVulkaniteConfig.FogMode.class,
                  var0x -> Component.m_237115_("sgvulkanite.fog." + var0x.name().toLowerCase(Locale.ROOT)),
                  (var0x, var1x) -> var0x.fogMode = var1x,
                  var0x -> var0x.fogMode
               )
               .build()
         )
         .add(bool(var0, "Ambient occlusion", "ambient_occlusion", (var0x, var1x) -> var0x.ambientOcclusion = var1x, var0x -> var0x.ambientOcclusion).build())
         .add(bool(var0, "Fancy leaves", "fancy_leaves", (var0x, var1x) -> var0x.fancyLeaves = var1x, var0x -> var0x.fancyLeaves).build())
         .add(bool(var0, "Edge smoothing", "edge_smoothing", (var0x, var1x) -> var0x.edgeSmoothing = var1x, var0x -> var0x.edgeSmoothing).build())
         .add(
            slider(
                  var0,
                  "Block models",
                  "block_models",
                  0,
                  ConfigValues.BLOCK_MODELS.length - 1,
                  1,
                  var0x -> Component.m_237113_(ConfigValues.BLOCK_MODEL_NAMES[var0x]),
                  (var0x, var1x) -> var0x.blockModels = var1x,
                  var0x -> Mth.m_14045_(var0x.blockModels, 0, ConfigValues.BLOCK_MODELS.length - 1)
               )
               .setImpact(OptionImpact.MEDIUM)
               .build()
         )
         .add(
            bool(var0, "Half resolution on Retina", "mac_half_resolution", (var0x, var1x) -> var0x.macHalfResolution = var1x, var0x -> var0x.macHalfResolution)
               .setImpact(OptionImpact.HIGH)
               .setEnabled(Util.m_137581_() == OS.OSX && !CtSpxoIZDu.sodiumExtra())
               .build()
         )
         .add(bool(var0, "Border fade", "border_fade", (var0x, var1x) -> var0x.borderFade = var1x, var0x -> var0x.borderFade).build())
         .add(bool(var0, "Stats overlay", "stats", (var0x, var1x) -> var0x.showStats = var1x, var0x -> var0x.showStats).build())
         .build();
      OptionGroup var3 = OptionGroup.createBuilder()
         .add(
            cycle(
                  var0,
                  "LOD resolution",
                  "lod_resolution",
                  SGVulkaniteConfig.LodResolution.class,
                  ConfigValues::lodResolutionLabel,
                  (var0x, var1x) -> var0x.lodResolution = var1x,
                  var0x -> var0x.lodResolution
               )
               .build()
         )
         .add(
            slider(
                  var0,
                  "GPU memory",
                  "gpu_memory",
                  0,
                  8192,
                  256,
                  var0x -> Component.m_237113_(var0x == 0 ? "Auto (" + SGVulkanite.config().gpuMemory() + " MB)" : var0x + " MB"),
                  (var0x, var1x) -> var0x.gpuMemoryMb = var1x,
                  var0x -> var0x.gpuMemoryMb
               )
               .build()
         )
         .add(
            slider(
                  var0,
                  "Upload budget",
                  "upload",
                  0,
                  128,
                  4,
                  var0x -> Component.m_237113_(var0x == 0 ? "Auto (" + SGVulkanite.config().uploadBudget() + " MB/frame)" : var0x + " MB/frame"),
                  (var0x, var1x) -> var0x.uploadBudgetMb = var1x,
                  var0x -> var0x.uploadBudgetMb
               )
               .build()
         )
         .add(
            slider(
                  var0,
                  "Worker threads",
                  "threads",
                  0,
                  var1,
                  1,
                  var1x -> Component.m_237113_(var1x == 0 ? "Auto (" + Math.max(1, var1 / 2) + ")" : String.valueOf(var1x)),
                  (var0x, var1x) -> var0x.threads = var1x,
                  var1x -> Math.min(var1x.threads, var1)
               )
               .setImpact(OptionImpact.HIGH)
               .build()
         )
         .add(
            cycle(
                  var0,
                  Component.m_237115_("sgvulkanite.option.gpu_generation"),
                  "gpu_generation",
                  SGVulkaniteConfig.GpuGeneration.class,
                  ConfigValues::gpuGenerationName,
                  (var0x, var1x) -> var0x.gpuGenerationMode = var1x,
                  var0x -> var0x.gpuGenerationMode
               )
               .setImpact(OptionImpact.LOW)
               .build()
         )
         .build();
      OptionGroup var4 = OptionGroup.createBuilder()
         .add(bool(var0, "Trees", "trees", (var0x, var1x) -> var0x.seedGenTrees = var1x, var0x -> var0x.seedGenTrees).build())
         .add(bool(var0, "Foliage", "foliage", (var0x, var1x) -> var0x.seedGenFoliage = var1x, var0x -> var0x.seedGenFoliage).build())
         .add(bool(var0, "Caves", "caves", (var0x, var1x) -> var0x.caves = var1x, var0x -> var0x.caves).setImpact(OptionImpact.HIGH).build())
         .add(bool(var0, "Water features", "water_features", (var0x, var1x) -> var0x.seedGenWaterFeatures = var1x, var0x -> var0x.seedGenWaterFeatures).build())
         .add(bool(var0, "Structures", "structures", (var0x, var1x) -> var0x.seedGenStructures = var1x, var0x -> var0x.seedGenStructures).build())
         .build();
      boolean var5 = ConfigValues.realGenUsable();
      OptionGroup var6 = OptionGroup.createBuilder()
         .add(
            bool(
                  var0,
                  Component.m_237115_("sgvulkanite.option.real_generation"),
                  "real_generation",
                  (var0x, var1x) -> var0x.realGeneration = var1x,
                  var0x -> var0x.realGeneration
               )
               .setImpact(OptionImpact.MEDIUM)
               .setEnabled(var5)
               .build()
         )
         .add(
            slider(
                  var0,
                  Component.m_237115_("sgvulkanite.option.real_generation_distance"),
                  "real_generation_distance",
                  16,
                  512,
                  16,
                  var0x -> Component.m_237113_(var0x + " ch"),
                  (var0x, var1x) -> var0x.realGenerationChunks = var1x,
                  var0x -> var0x.realGenerationChunks
               )
               .setEnabled(var5)
               .build()
         )
         .add(bool(var0, "Save explored chunks", "save_explored", (var0x, var1x) -> var0x.saveExplored = var1x, var0x -> var0x.saveExplored).build())
         .add(bool(var0, "Visited terrain only", "visited_only", (var0x, var1x) -> var0x.visitedOnly = var1x, var0x -> var0x.visitedOnly).build())
         .add(
            bool(
                  var0,
                  Component.m_237115_("sgvulkanite.option.generated_area_only"),
                  "generated_area_only",
                  (var0x, var1x) -> var0x.generatedAreaOnly = var1x,
                  var0x -> var0x.generatedAreaOnly
               )
               .build()
         )
         .add(
            bool(
                  var0,
                  Component.m_237115_("sgvulkanite.option.fixed_feature_order"),
                  "fixed_feature_order",
                  (var0x, var1x) -> ConfigValues.setFeatureOrder(var1x),
                  var0x -> ConfigValues.featureOrder()
               )
               .setImpact(OptionImpact.LOW)
               .build()
         )
         .build();
      OptionGroup var7 = OptionGroup.createBuilder()
         .add(
            bool(var0, "Let it Rip", "let_it_rip", (var0x, var1x) -> SGVulkanite.setLetItRip(var1x), var0x -> SGVulkanite.letItRip)
               .setImpact(OptionImpact.HIGH)
               .build()
         )
         .add(
            slider(
                  var0,
                  "World curvature",
                  "curvature",
                  0,
                  ConfigValues.CURVATURE.length - 1,
                  1,
                  var0x -> Component.m_237113_(ConfigValues.curvatureLabel(ConfigValues.CURVATURE[var0x])),
                  (var0x, var1x) -> var0x.curvature = ConfigValues.CURVATURE[var1x],
                  var0x -> ConfigValues.nearest(ConfigValues.CURVATURE, var0x.curvature)
               )
               .setImpact(OptionImpact.LOW)
               .build()
         )
         .build();
      return List.of(page("View", var2), page("Performance", var3), page("Terrain detail", var4), page("Real terrain", var6), page("Experimental", var7));
   }

   private static OptionPage page(String var0, OptionGroup var1) {
      return new OptionPage(Component.m_237113_("SGVK " + var0), ImmutableList.of(var1));
   }

   private static Component tooltip(String var0) {
      return Component.m_237115_("sgvulkanite.option." + var0 + ".tooltip");
   }

   private static Builder<SGVulkaniteConfig, Boolean> bool(
      SodiumPages.Storage var0, String var1, String var2, BiConsumer<SGVulkaniteConfig, Boolean> var3, Function<SGVulkaniteConfig, Boolean> var4
   ) {
      return bool(var0, Component.m_237113_(var1), var2, var3, var4);
   }

   private static Builder<SGVulkaniteConfig, Boolean> bool(
      SodiumPages.Storage var0, Component var1, String var2, BiConsumer<SGVulkaniteConfig, Boolean> var3, Function<SGVulkaniteConfig, Boolean> var4
   ) {
      return OptionImpl.createBuilder(boolean.class, var0).setName(var1).setTooltip(tooltip(var2)).setControl(TickBoxControl::new).setBinding(var3, var4);
   }

   private static Builder<SGVulkaniteConfig, Integer> slider(
      SodiumPages.Storage var0,
      String var1,
      String var2,
      int var3,
      int var4,
      int var5,
      ControlValueFormatter var6,
      BiConsumer<SGVulkaniteConfig, Integer> var7,
      Function<SGVulkaniteConfig, Integer> var8
   ) {
      return slider(var0, Component.m_237113_(var1), var2, var3, var4, var5, var6, var7, var8);
   }

   private static Builder<SGVulkaniteConfig, Integer> slider(
      SodiumPages.Storage var0,
      Component var1,
      String var2,
      int var3,
      int var4,
      int var5,
      ControlValueFormatter var6,
      BiConsumer<SGVulkaniteConfig, Integer> var7,
      Function<SGVulkaniteConfig, Integer> var8
   ) {
      return OptionImpl.createBuilder(int.class, var0)
         .setName(var1)
         .setTooltip(tooltip(var2))
         .setControl(var4x -> new SliderControl(var4x, var3, var4, var5, var6))
         .setBinding(var7, var8);
   }

   private static <E extends Enum<E>> Builder<SGVulkaniteConfig, E> cycle(
      SodiumPages.Storage var0,
      String var1,
      String var2,
      Class<E> var3,
      Function<E, Component> var4,
      BiConsumer<SGVulkaniteConfig, E> var5,
      Function<SGVulkaniteConfig, E> var6
   ) {
      return cycle(var0, Component.m_237113_(var1), var2, var3, var4, var5, var6);
   }

   private static <E extends Enum<E>> Builder<SGVulkaniteConfig, E> cycle(
      SodiumPages.Storage var0,
      Component var1,
      String var2,
      Class<E> var3,
      Function<E, Component> var4,
      BiConsumer<SGVulkaniteConfig, E> var5,
      Function<SGVulkaniteConfig, E> var6
   ) {
      Enum[] var7 = (Enum[])var3.getEnumConstants();
      Component[] var8 = new Component[var7.length];

      for (int var9 = 0; var9 < var7.length; var9++) {
         var8[var9] = (Component)var4.apply(var7[var9]);
      }

      return OptionImpl.createBuilder(var3, var0)
         .setName(var1)
         .setTooltip(tooltip(var2))
         .setControl(var2x -> new CyclingControl(var2x, var3, var8))
         .setBinding(var5, var6);
   }

   private static final class Storage implements OptionStorage<SGVulkaniteConfig> {
      private List<Object> terrain = SodiumPages.terrain(SGVulkanite.config());

      public SGVulkaniteConfig getData() {
         return SGVulkanite.config();
      }

      public void save() {
         SGVulkaniteConfig var1 = SGVulkanite.config();
         var1.save();
         List var2 = SodiumPages.terrain(var1);
         if (!var2.equals(this.terrain)) {
            this.terrain = var2;
            SGVulkanite.rebuild();
         }
      }
   }
}
