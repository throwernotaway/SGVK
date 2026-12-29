package mobius.sgvulkanite;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p8d138c6b.CYoiRvWtEq;

public final class SGVulkaniteConfig {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static final Path FILE = Loader.IT.configDir().resolve("sgvulkanite.json");
   public boolean enabled = true;
   public int distanceChunks = 0;
   public float detailPixels = 2.0F;
   public SGVulkaniteConfig.FogMode fogMode = SGVulkaniteConfig.FogMode.FOG_AND_FADE;
   public boolean ambientOcclusion = true;
   public boolean fancyLeaves = true;
   public int blockModels = 2;
   public boolean edgeSmoothing = false;
   public int curvature = 0;
   public boolean macHalfResolution = true;
   public SGVulkaniteConfig.LodResolution lodResolution = SGVulkaniteConfig.LodResolution.AUTO;
   public boolean borderFade = true;
   public int threads = 0;
   public String generator = "auto";
   public int uploadBudgetMb = 0;
   public int gpuMemoryMb = 0;
   public int maxRealChunks = 8192;
   public boolean saveExplored = true;
   public boolean seedGenStructures = true;
   public boolean seedGenTrees = true;
   public boolean seedGenWaterFeatures = true;
   public boolean seedGenFoliage = true;
   @SerializedName(value = "caves", alternate = "exactChunks")
   public boolean caves = false;
   public boolean seedGenExactTrees = true;
   public SGVulkaniteConfig.GpuGeneration gpuGenerationMode = SGVulkaniteConfig.GpuGeneration.AUTO;
   public boolean realGeneration = false;
   @SerializedName(value = "visitedOnly", alternate = "exploredOnly")
   public boolean visitedOnly = false;
   public boolean generatedAreaOnly = false;
   public boolean fixedFeatureOrder = false;
   public int realGenerationChunks = 64;
   public boolean showStats = false;
   public boolean realGenerationNoticed = false;
   public boolean slipstreamNoticed = false;
   public boolean glaNoticed = false;
   public int configVersion = 0;

   public int uploadBudget() {
      return this.uploadBudgetMb > 0 ? this.uploadBudgetMb : CYoiRvWtEq.mHCTmpxFjT(CYoiRvWtEq.mNbyAjAglx());
   }

   public int gpuMemory() {
      return this.gpuMemoryMb > 0 ? this.gpuMemoryMb : CYoiRvWtEq.momtZViHTn(CYoiRvWtEq.mNbyAjAglx());
   }

   public boolean gpuGeneration() {
      String var1 = System.getProperty("sgvulkanite.gpugen");
      if (var1 != null) {
         return Boolean.parseBoolean(var1);
      }

      return switch (this.gpuGenerationMode) {
         case AUTO -> autoGpuGeneration();
         case ON -> true;
         case OFF -> false;
      };
   }

   public static boolean autoGpuGeneration() {
      return CVoUnjoBDF.device() != null;
   }

   public int workerThreads() {
      if (Integer.getInteger("sgvulkanite.threads", 0) > 0) {
         return Integer.getInteger("sgvulkanite.threads", 0);
      } else {
         return this.threads > 0 ? this.threads : Math.max(1, Runtime.getRuntime().availableProcessors() / 2);
      }
   }

   public static SGVulkaniteConfig load() {
      Migration.config(FILE);
      if (Files.exists(FILE)) {
         try (BufferedReader var0 = Files.newBufferedReader(FILE)) {
            SGVulkaniteConfig var1 = (SGVulkaniteConfig)GSON.fromJson(var0, SGVulkaniteConfig.class);
            if (var1 != null) {
               if (var1.fogMode == null) {
                  var1.fogMode = SGVulkaniteConfig.FogMode.FOG_AND_FADE;
               }

               if (var1.gpuGenerationMode == null) {
                  var1.gpuGenerationMode = SGVulkaniteConfig.GpuGeneration.AUTO;
               }

               var1.detailPixels = Math.max(1.0F, var1.detailPixels);
               var1.seedGenExactTrees = true;
               if (var1.configVersion < 2) {
                  var1.uploadBudgetMb = 0;
                  var1.gpuMemoryMb = 0;
                  var1.configVersion = 2;
                  var1.save();
               }

               return var1;
            }
         } catch (IOException | RuntimeException var5) {
            SGVulkanite.LOGGER.warn("Could not read {}, using defaults", FILE, var5);
         }
      }

      SGVulkaniteConfig var6 = new SGVulkaniteConfig();
      var6.configVersion = 2;
      var6.save();
      return var6;
   }

   public void save() {
      try {
         Files.createDirectories(FILE.getParent());

         try (BufferedWriter var1 = Files.newBufferedWriter(FILE)) {
            GSON.toJson(this, var1);
         }
      } catch (IOException var6) {
         SGVulkanite.LOGGER.warn("Could not write {}", FILE, var6);
      }
   }

   public enum FogMode {
      FADE,
      FOG_AND_FADE,
      FOG,
      OFF;
   }

   public enum GpuGeneration {
      AUTO,
      ON,
      OFF;
   }

   public enum LodResolution {
      AUTO,
      FULL,
      HALF;
   }
}
