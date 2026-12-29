package mobius.sgvulkanite.config;

import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.p8d138c6b.CsuPnYbFJr;
import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.StorageEventHandler;
import net.caffeinemc.mods.sodium.api.config.option.OptionImpact;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.caffeinemc.mods.sodium.api.config.structure.OptionGroupBuilder;
import net.caffeinemc.mods.sodium.api.config.structure.StatefulOptionBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class SodiumOptions implements ConfigEntryPoint {
   public void registerConfigLate(ConfigBuilder var1) {
      if (!CompatMixins.failed("sodium")) {
         try {
            this.register(var1);
         } catch (LinkageError | RuntimeException var3) {
            SGVulkanite.LOGGER.warn("SGVK D0112 {}", var3.toString());
         }
      }
   }

   private void register(ConfigBuilder var1) {
      SGVulkaniteConfig var2 = SGVulkanite.config();
      StorageEventHandler var3 = var2::save;
      OptionGroupBuilder var4 = var1.createOptionGroup()
         .setName(Component.literal("View"))
         .addOption(
            var1.createBooleanOption(id("enabled"))
               .setName(Component.literal("SeedGen Vulkanite"))
               .setTooltip(Component.translatable("sgvulkanite.option.enabled.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.enabled = var1x, () -> var2.enabled)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("distance"))
               .setName(Component.literal("Distance"))
               .setTooltip(Component.translatable("sgvulkanite.option.distance.tooltip"))
               .setRange(0, ConfigValues.DISTANCES.length - 1, 1)
               .setValueFormatter(var0 -> Component.literal(ConfigValues.shortDistanceLabel(ConfigValues.DISTANCES[var0])))
               .setImpact(OptionImpact.MEDIUM)
               .setDefaultValue(ConfigValues.DISTANCES.length - 1)
               .setBinding(
                  var1x -> var2.distanceChunks = ConfigValues.DISTANCES[var1x], () -> ConfigValues.indexOf(ConfigValues.DISTANCES, var2.distanceChunks)
               )
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("quality"))
               .setName(Component.literal("Quality"))
               .setTooltip(Component.translatable("sgvulkanite.option.quality.tooltip"))
               .setRange(0, ConfigValues.QUALITY.length - 1, 1)
               .setValueFormatter(var0 -> Component.literal(ConfigValues.qualityLabel(var0)))
               .setImpact(OptionImpact.HIGH)
               .setDefaultValue(ConfigValues.nearest(ConfigValues.QUALITY, 2.0F))
               .setBinding(var1x -> var2.detailPixels = ConfigValues.QUALITY[var1x], () -> ConfigValues.nearest(ConfigValues.QUALITY, var2.detailPixels))
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createEnumOption(id("fog"), SGVulkaniteConfig.FogMode.class)
               .setName(Component.literal("Fog"))
               .setTooltip(Component.translatable("sgvulkanite.option.fog.tooltip"))
               .setElementNameProvider(var0 -> Component.translatable("sgvulkanite.fog." + var0.name().toLowerCase(Locale.ROOT)))
               .setDefaultValue(SGVulkaniteConfig.FogMode.FOG_AND_FADE)
               .setBinding(var1x -> var2.fogMode = var1x, () -> var2.fogMode)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("ambient_occlusion"))
               .setName(Component.literal("Ambient occlusion"))
               .setTooltip(Component.translatable("sgvulkanite.option.ambient_occlusion.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.ambientOcclusion = var1x, () -> var2.ambientOcclusion)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("fancy_leaves"))
               .setName(Component.literal("Fancy leaves"))
               .setTooltip(Component.translatable("sgvulkanite.option.fancy_leaves.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> {
                  if (var2.fancyLeaves != var1x) {
                     var2.fancyLeaves = var1x;
                     SGVulkanite.rebuild();
                  }
               }, () -> var2.fancyLeaves)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("edge_smoothing"))
               .setName(Component.literal("Anti-Aliasing"))
               .setTooltip(Component.translatable("sgvulkanite.option.edge_smoothing.tooltip"))
               .setDefaultValue(false)
               .setBinding(var1x -> var2.edgeSmoothing = var1x, () -> var2.edgeSmoothing)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("block_models"))
               .setName(Component.literal("Block models"))
               .setTooltip(Component.translatable("sgvulkanite.option.block_models.tooltip"))
               .setRange(0, ConfigValues.BLOCK_MODELS.length - 1, 1)
               .setValueFormatter(var0 -> Component.literal(ConfigValues.BLOCK_MODEL_NAMES[var0]))
               .setImpact(OptionImpact.MEDIUM)
               .setDefaultValue(2)
               .setBinding(var1x -> var2.blockModels = var1x, () -> Math.clamp(var2.blockModels, 0, ConfigValues.BLOCK_MODELS.length - 1))
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("mac_half_resolution"))
               .setName(Component.literal("Half resolution on Retina"))
               .setTooltip(Component.translatable("sgvulkanite.option.mac_half_resolution.tooltip"))
               .setImpact(OptionImpact.HIGH)
               .setEnabled(Util.getPlatform() == OS.OSX && !CsuPnYbFJr.sodiumExtra())
               .setDefaultValue(true)
               .setBinding(var1x -> var2.macHalfResolution = var1x, () -> var2.macHalfResolution)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("border_fade"))
               .setName(Component.literal("Border fade"))
               .setTooltip(Component.translatable("sgvulkanite.option.border_fade.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.borderFade = var1x, () -> var2.borderFade)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createBooleanOption(id("stats"))
               .setName(Component.literal("SGVK Debug Overlay"))
               .setTooltip(Component.translatable("sgvulkanite.option.stats.tooltip"))
               .setDefaultValue(false)
               .setBinding(var1x -> var2.showStats = var1x, () -> var2.showStats)
               .setStorageHandler(var3)
         );
      int var5 = Runtime.getRuntime().availableProcessors();
      OptionGroupBuilder var6 = var1.createOptionGroup()
         .setName(Component.literal("Performance"))
         .addOption(
            var1.createEnumOption(id("lod_resolution"), SGVulkaniteConfig.LodResolution.class)
               .setName(Component.literal("LOD on-screen resolution"))
               .setTooltip(Component.translatable("sgvulkanite.option.lod_resolution.tooltip"))
               .setElementNameProvider(ConfigValues::lodResolutionLabel)
               .setDefaultValue(SGVulkaniteConfig.LodResolution.AUTO)
               .setBinding(var1x -> var2.lodResolution = var1x, () -> var2.lodResolution)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("gpu_memory"))
               .setName(Component.literal("GPU memory"))
               .setTooltip(Component.translatable("sgvulkanite.option.gpu_memory.tooltip"))
               .setRange(0, 8192, 256)
               .setValueFormatter(var1x -> Component.literal(var1x == 0 ? "Auto (" + var2.gpuMemory() + " MB)" : var1x + " MB"))
               .setDefaultValue(0)
               .setBinding(var1x -> var2.gpuMemoryMb = var1x, () -> var2.gpuMemoryMb)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("upload"))
               .setName(Component.literal("Upload budget"))
               .setTooltip(Component.translatable("sgvulkanite.option.upload.tooltip"))
               .setRange(0, 128, 4)
               .setValueFormatter(var1x -> Component.literal(var1x == 0 ? "Auto (" + var2.uploadBudget() + " MB/frame)" : var1x + " MB/frame"))
               .setDefaultValue(0)
               .setBinding(var1x -> var2.uploadBudgetMb = var1x, () -> var2.uploadBudgetMb)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("threads"))
               .setName(Component.literal("Worker threads"))
               .setTooltip(Component.translatable("sgvulkanite.option.threads.tooltip"))
               .setRange(0, var5, 1)
               .setValueFormatter(var1x -> Component.literal(var1x == 0 ? "Auto (" + Math.max(1, var5 / 2) + ")" : String.valueOf(var1x)))
               .setImpact(OptionImpact.HIGH)
               .setDefaultValue(0)
               .setBinding(var1x -> var2.threads = var1x, () -> var2.threads)
               .setStorageHandler(var3)
               .setApplyHook(var0 -> SGVulkanite.rebuild())
         )
         .addOption(
            rebuilding(
               var1.createEnumOption(id("gpu_generation"), SGVulkaniteConfig.GpuGeneration.class)
                  .setName(Component.translatable("sgvulkanite.option.gpu_generation"))
                  .setTooltip(Component.translatable("sgvulkanite.option.gpu_generation.tooltip"))
                  .setElementNameProvider(ConfigValues::gpuGenerationName)
                  .setImpact(OptionImpact.LOW)
                  .setDefaultValue(SGVulkaniteConfig.GpuGeneration.AUTO)
                  .setBinding(var1x -> var2.gpuGenerationMode = var1x, () -> var2.gpuGenerationMode),
               var3
            )
         );
      OptionGroupBuilder var7 = var1.createOptionGroup().setName(Component.literal("Rebuilds when applied"));
      var7.addOption(
         rebuilding(
            var1.createBooleanOption(id("trees"))
               .setName(Component.literal("Trees"))
               .setTooltip(Component.translatable("sgvulkanite.option.trees.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.seedGenTrees = var1x, () -> var2.seedGenTrees),
            var3
         )
      );
      var7.addOption(
         rebuilding(
            var1.createBooleanOption(id("foliage"))
               .setName(Component.literal("Foliage"))
               .setTooltip(Component.translatable("sgvulkanite.option.foliage.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.seedGenFoliage = var1x, () -> var2.seedGenFoliage),
            var3
         )
      );
      var7.addOption(
         rebuilding(
            var1.createBooleanOption(id("caves"))
               .setName(Component.literal("Caves"))
               .setTooltip(Component.translatable("sgvulkanite.option.caves.tooltip"))
               .setImpact(OptionImpact.HIGH)
               .setDefaultValue(false)
               .setBinding(var1x -> var2.caves = var1x, () -> var2.caves),
            var3
         )
      );
      var7.addOption(
         rebuilding(
            var1.createBooleanOption(id("water_features"))
               .setName(Component.literal("Water features"))
               .setTooltip(Component.translatable("sgvulkanite.option.water_features.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.seedGenWaterFeatures = var1x, () -> var2.seedGenWaterFeatures),
            var3
         )
      );
      var7.addOption(
         rebuilding(
            var1.createBooleanOption(id("structures"))
               .setName(Component.literal("Structures"))
               .setTooltip(Component.translatable("sgvulkanite.option.structures.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.seedGenStructures = var1x, () -> var2.seedGenStructures),
            var3
         )
      );
      OptionGroupBuilder var8 = var1.createOptionGroup().setName(Component.literal("Rebuilds when applied"));
      var8.addOption(
         rebuilding(
            var1.createBooleanOption(id("real_generation"))
               .setName(Component.translatable("sgvulkanite.option.real_generation"))
               .setTooltip(Component.translatable("sgvulkanite.option.real_generation.tooltip"))
               .setImpact(OptionImpact.MEDIUM)
               .setDefaultValue(false)
               .setEnabledProvider(var0 -> ConfigValues.realGenUsable(), new Identifier[0])
               .setBinding(var1x -> var2.realGeneration = var1x, () -> var2.realGeneration),
            var3
         )
      );
      var8.addOption(
         rebuilding(
            var1.createIntegerOption(id("real_generation_distance"))
               .setName(Component.translatable("sgvulkanite.option.real_generation_distance"))
               .setTooltip(Component.translatable("sgvulkanite.option.real_generation_distance.tooltip"))
               .setRange(16, 512, 16)
               .setValueFormatter(var0 -> Component.literal(var0 + " ch"))
               .setDefaultValue(64)
               .setEnabledProvider(var0 -> ConfigValues.realGenUsable(), new Identifier[0])
               .setBinding(var1x -> var2.realGenerationChunks = var1x, () -> var2.realGenerationChunks),
            var3
         )
      );
      var8.addOption(
         rebuilding(
            var1.createBooleanOption(id("save_explored"))
               .setName(Component.literal("Save explored chunks"))
               .setTooltip(Component.translatable("sgvulkanite.option.save_explored.tooltip"))
               .setDefaultValue(true)
               .setBinding(var1x -> var2.saveExplored = var1x, () -> var2.saveExplored),
            var3
         )
      );
      var8.addOption(
         rebuilding(
            var1.createBooleanOption(id("visited_only"))
               .setName(Component.literal("Visited terrain only"))
               .setTooltip(Component.translatable("sgvulkanite.option.visited_only.tooltip"))
               .setDefaultValue(false)
               .setBinding(var1x -> var2.visitedOnly = var1x, () -> var2.visitedOnly),
            var3
         )
      );
      var8.addOption(
         rebuilding(
            var1.createBooleanOption(id("generated_area_only"))
               .setName(Component.translatable("sgvulkanite.option.generated_area_only"))
               .setTooltip(Component.translatable("sgvulkanite.option.generated_area_only.tooltip"))
               .setDefaultValue(false)
               .setBinding(var1x -> var2.generatedAreaOnly = var1x, () -> var2.generatedAreaOnly),
            var3
         )
      );
      var8.addOption(
         var1.createBooleanOption(id("fixed_feature_order"))
            .setName(Component.translatable("sgvulkanite.option.fixed_feature_order"))
            .setTooltip(Component.translatable("sgvulkanite.option.fixed_feature_order.tooltip"))
            .setImpact(OptionImpact.LOW)
            .setDefaultValue(false)
            .setBinding(ConfigValues::setFeatureOrder, ConfigValues::featureOrder)
            .setStorageHandler(var3)
      );
      OptionGroupBuilder var9 = var1.createOptionGroup()
         .setName(Component.literal("Experimental"))
         .addOption(
            var1.createBooleanOption(id("let_it_rip"))
               .setName(Component.literal("Let it Rip"))
               .setTooltip(Component.translatable("sgvulkanite.option.let_it_rip.tooltip"))
               .setImpact(OptionImpact.HIGH)
               .setDefaultValue(false)
               .setBinding(SGVulkanite::setLetItRip, () -> SGVulkanite.letItRip)
               .setStorageHandler(var3)
         )
         .addOption(
            var1.createIntegerOption(id("curvature"))
               .setName(Component.literal("World curvature"))
               .setTooltip(Component.translatable("sgvulkanite.option.curvature.tooltip"))
               .setRange(0, ConfigValues.CURVATURE.length - 1, 1)
               .setValueFormatter(var0 -> Component.literal(ConfigValues.curvatureLabel(ConfigValues.CURVATURE[var0])))
               .setImpact(OptionImpact.LOW)
               .setDefaultValue(13)
               .setBinding(var1x -> var2.curvature = ConfigValues.CURVATURE[var1x], () -> ConfigValues.nearest(ConfigValues.CURVATURE, var2.curvature))
               .setStorageHandler(var3)
         );
      var1.registerOwnModOptions()
         .setName("SeedGen Vulkanite")
         .addPage(var1.createOptionPage().setName(Component.literal("View")).addOptionGroup(var4))
         .addPage(var1.createOptionPage().setName(Component.literal("Performance")).addOptionGroup(var6))
         .addPage(var1.createOptionPage().setName(Component.literal("Terrain detail")).addOptionGroup(var7))
         .addPage(var1.createOptionPage().setName(Component.literal("Real Chunks")).addOptionGroup(var8))
         .addPage(var1.createOptionPage().setName(Component.literal("Experimental")).addOptionGroup(var9));
   }

   private static <T extends StatefulOptionBuilder<?>> T rebuilding(T var0, StorageEventHandler var1) {
      var0.setStorageHandler(var1);
      var0.setApplyHook(var0x -> SGVulkanite.rebuild());
      return (T)var0;
   }

   private static Identifier id(String var0) {
      return Identifier.fromNamespaceAndPath("sgvulkanite", var0);
   }
}
