package mobius.seedgen.core.compat;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p3e22e553.CJzcvKreIJ;
import mobius.seedgen.paf941fad.COudKVGYUK;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.material.rule.BandlandsRule;
import net.minecraft.world.level.levelgen.material.rule.BlockRule;
import net.minecraft.world.level.levelgen.material.rule.ConditionRule;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.OreVeinRule;
import net.minecraft.world.level.levelgen.material.rule.SequenceRule;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule.HolderHolder;

public final class WorldgenCompat {
   private static final String VANILLA_NAMESPACE = "minecraft";
   private static final int NAMESPACES_LISTED = 4;
   private static final Map<ResourceKey<Level>, String> STAND_DOWN = new ConcurrentHashMap<>();
   private static final Map<String, String> OWN_TERRAIN = Map.of(
      "com.github.xandergos.terraindiffusionmc.world.TerrainDiffusionBiomeSource", "Terrain Diffusion"
   );
   private static final Map<String, String> RESTORES_FARLANDS = Map.of("archives.tater.classicfarlands.ClassicFarlands", "Classic Farlands");
   private static final Map<String, String> FOLDS_SPACE = Map.of(
      "com.toroidalworld.api.v1.ToroidalWorldApi", "Toroidal World", "com.toroidalworld.core.WrapDomain", "Toroidal World"
   );
   private static final Map<String, String> NOT_DRAWN = Map.of();
   private static final int TOLERANCE = 24;
   private static final int[][] NEAR = buildNear();
   private static final double NEAR_AGREEMENT_NEEDED = 0.85;
   private static final int[][] FAR = new int[][]{
      {262144, 131072},
      {-393216, 262144},
      {1048576, -524288},
      {-1572864, -786432},
      {4194304, 2097152},
      {-6291456, 3145728},
      {12582912, -8388608},
      {-25165824, 16777216}
   };
   private static final long COMPARE_NANOS = 15000000000L;
   private static final int COMPARE_MIN = 8;
   private static final double NOISE_HOPELESS_MILLIS = 30.0;
   private static final Set<ResourceKey<Level>> DRAWN_ANYWAY = ConcurrentHashMap.newKeySet();

   public static int farlandsFrom() {
      try {
         int var0 = Class.forName("archives.tater.classicfarlands.ClassicFarlands", false, WorldgenCompat.class.getClassLoader())
            .getField("SWITCH_DISTANCE")
            .getInt(null);
         return var0 > 0 ? var0 : 12550824;
      } catch (ReflectiveOperationException | LinkageError var1) {
         return Integer.MAX_VALUE;
      }
   }

   public static String farlandsMod() {
      for (Entry var1 : RESTORES_FARLANDS.entrySet()) {
         try {
            Class.forName((String)var1.getKey(), false, WorldgenCompat.class.getClassLoader());
            return (String)var1.getValue();
         } catch (LinkageError | ClassNotFoundException var3) {
         }
      }

      return null;
   }

   public static String notDrawn(RegistryAccess var0, ResourceKey<Level> var1) {
      if (!Level.OVERWORLD.equals(var1)) {
         return null;
      }

      for (Entry var3 : NOT_DRAWN.entrySet()) {
         try {
            String var4 = namespaceFoundIn(var0, (String)var3.getKey());
            if (var4 != null) {
               SeedGenCore.LOGGER.info("SGVK D0001 {} {}", var3.getValue(), var4);
               return (String)var3.getValue();
            }
         } catch (LinkageError | RuntimeException var5) {
         }
      }

      return null;
   }

   private static String namespaceFoundIn(RegistryAccess var0, String var1) {
      for (ResourceKey var3 : List.of(
         Registries.BIOME,
         Registries.PLACED_FEATURE,
         Registries.FEATURE,
         Registries.NOISE_SETTINGS,
         Registries.DENSITY_FUNCTION,
         Registries.NOISE,
         Registries.MATERIAL_RULE
      )) {
         Optional var4 = var0.lookup(var3);
         if (!var4.isEmpty()) {
            boolean var5 = ((RegistryLookup)var4.get()).listElementIds().anyMatch(var1x -> var1.equals(var1x.identifier().getNamespace()));
            if (var5) {
               return var3.identifier().getPath();
            }
         }
      }

      return null;
   }

   private static int[][] buildNear() {
      int[][] var0 = new int[32][2];
      int var1 = 112;
      int var2 = -208;

      for (int var3 = 0; var3 < var0.length; var3++) {
         var0[var3][0] = var1;
         var0[var3][1] = var2;
         var1 += (var3 % 2 == 0 ? 919 : -613) * (1 + var3 % 5);
         var2 += (var3 % 3 == 0 ? -761 : 1097) * (1 + var3 % 4);
      }

      return var0;
   }

   private WorldgenCompat() {
   }

   public static String foreignTerrain(ChunkGenerator var0) {
      String var1 = OWN_TERRAIN.get(var0.getBiomeSource().getClass().getName());
      if (var1 != null) {
         return var1;
      } else {
         return !(var0 instanceof NoiseBasedChunkGenerator) ? var0.getClass().getSimpleName() : null;
      }
   }

   private static int[][] nearAndFar() {
      int[][] var0 = new int[NEAR.length + FAR.length][];
      int var1 = 0;

      for (int var2 = 0; var2 < Math.max(NEAR.length, FAR.length); var2++) {
         if (var2 < NEAR.length) {
            var0[var1++] = NEAR[var2];
         }

         if (var2 < FAR.length) {
            var0[var1++] = FAR[var2];
         }
      }

      return var0;
   }

   public static String overriddenTerrain(ChunkGenerator var0, LevelHeightAccessor var1, RandomState var2) {
      if (var0 instanceof NoiseBasedChunkGenerator var3 && var0.getClass() != NoiseBasedChunkGenerator.class) {
         try {
            NoiseBasedChunkGenerator var4 = new NoiseBasedChunkGenerator(var3.getBiomeSource(), var3.generatorSettings());
            int var5 = 0;
            int var6 = 0;
            long var7 = 0L;
            long var9 = System.nanoTime() + 15000000000L;

            for (int[] var14 : nearAndFar()) {
               var6++;
               long var15 = System.nanoTime();
               int var17 = var4.getBaseHeight(var14[0], var14[1], Types.OCEAN_FLOOR_WG, var1, var2);
               var7 += System.nanoTime() - var15;
               int var18 = var0.getBaseHeight(var14[0], var14[1], Types.OCEAN_FLOOR_WG, var1, var2);
               if (Math.abs(var18 - var17) <= 24) {
                  var5++;
               }

               if (var6 - var5 >= 2 || var6 >= 8 && System.nanoTime() > var9) {
                  break;
               }
            }

            double var20 = var7 / 1000000.0 / Math.max(1, var6);
            if (var5 >= var6 - 1 && var20 > 30.0) {
               return String.format(Locale.ROOT, "%s: its terrain noise is too slow (%.0f ms a column)", var0.getClass().getSimpleName(), var20);
            } else if (var5 >= var6 - 1) {
               SeedGenCore.LOGGER
                  .info("SGVK D0002 {} {} {} {}", new Object[]{var0.getClass().getSimpleName(), var5, var6, String.format(Locale.ROOT, "%.1f", var20)});
               return null;
            } else {
               return var0.getClass().getSimpleName() + ": own terrain code, " + var5 + " of " + var6 + " test columns match its noise";
            }
         } catch (LinkageError | RuntimeException var19) {
            return var0.getClass().getSimpleName() + ": not comparable with its noise, " + var19;
         }
      } else {
         return null;
      }
   }

   public static String spaceFolder() {
      for (Entry var1 : FOLDS_SPACE.entrySet()) {
         try {
            Class.forName((String)var1.getKey(), false, WorldgenCompat.class.getClassLoader());
            return (String)var1.getValue();
         } catch (LinkageError | ClassNotFoundException var3) {
         }
      }

      return null;
   }

   public static List<String> unpaintableBiomeSources(ChunkGenerator var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (Holder var3 : var0.getBiomeSource().possibleBiomes()) {
         var3.unwrapKey().map(var0x -> var0x.identifier().getNamespace()).filter(var0x -> !"minecraft".equals(var0x)).ifPresent(var1::add);
      }

      return new ArrayList<>(var1);
   }

   public static List<String> unsupportedContent(ChunkGenerator var0) {
      ArrayList var1 = new ArrayList();
      List var2 = unpaintableBiomeSources(var0);
      if (!var2.isEmpty()) {
         var1.add("biomes from " + describe(var2));
      }

      List var3 = moddedTerrainBlocks(var0);
      if (!var3.isEmpty()) {
         var1.add("terrain blocks from " + describe(var3));
      }

      return var1;
   }

   private static List<String> moddedTerrainBlocks(ChunkGenerator var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      if (!(var0 instanceof NoiseBasedChunkGenerator var2)) {
         return new ArrayList<>(var1);
      } else {
         NoiseGeneratorSettings var3 = (NoiseGeneratorSettings)var2.generatorSettings().value();
         addIfModded(var1, var3.defaultBlock());
         addIfModded(var1, var3.defaultFluid());

         for (MaterialRule var5 : CJzcvKreIJ.all((MaterialRule)var3.materialRule().value())) {
            ruleBlocks(var5, var1, 0);
         }

         return new ArrayList<>(var1);
      }
   }

   private static void ruleBlocks(MaterialRule var0, Set<String> var1, int var2) {
      if (var2 <= 64) {
         switch (var0) {
            case BlockRule var5:
               addIfModded(var1, var5.resultState());
               break;
            case SequenceRule var6:
               var6.sequence().forEach(var2x -> ruleBlocks(var2x, var1, var2 + 1));
               break;
            case ConditionRule var7:
               ruleBlocks(var7.thenRun(), var1, var2 + 1);
               break;
            case HolderHolder var8:
               ruleBlocks((MaterialRule)var8.holder().value(), var1, var2 + 1);
               break;
            case OreVeinRule var9:
               addIfModded(var1, var9.oreBlock());
               addIfModded(var1, var9.rawOreBlock());
               addIfModded(var1, var9.fillerBlock());
               break;
            case BandlandsRule var10:
               break;
            default:
               MaterialRule.DIRECT_CODEC.encodeStart(JsonOps.INSTANCE, var0).result().ifPresent(var1x -> collectBlockNames(var1x, var1));
         }
      }
   }

   private static void collectBlockNames(JsonElement var0, Set<String> var1) {
      if (var0 instanceof JsonObject var2) {
         JsonElement var3 = var2.get("Name");
         if (var3 != null && var3.isJsonPrimitive()) {
            Identifier var4 = Identifier.tryParse(var3.getAsString());
            if (var4 != null && !"minecraft".equals(var4.getNamespace())) {
               var1.add(var4.getNamespace());
            }
         }

         for (Entry var5 : var2.entrySet()) {
            collectBlockNames((JsonElement)var5.getValue(), var1);
         }
      } else if (var0 instanceof JsonArray) {
         for (JsonElement var8 : (JsonArray)var0) {
            collectBlockNames(var8, var1);
         }
      }
   }

   private static void addIfModded(Set<String> var0, BlockState var1) {
      Identifier var2 = BuiltInRegistries.BLOCK.getKey(var1.getBlock());
      if (!"minecraft".equals(var2.getNamespace())) {
         var0.add(var2.getNamespace());
      }
   }

   public static String describeGenerator(ChunkGenerator var0) {
      StringBuilder var1 = new StringBuilder(var0.getClass().getSimpleName())
         .append(" / ")
         .append(var0.getBiomeSource().getClass().getSimpleName())
         .append(", ")
         .append(var0.getBiomeSource().possibleBiomes().size())
         .append(" biomes");
      if (var0 instanceof NoiseBasedChunkGenerator var2) {
         NoiseGeneratorSettings var3 = (NoiseGeneratorSettings)var2.generatorSettings().value();
         NoiseSettings var4 = var3.noiseSettings();
         var1.append(", y ")
            .append(var4.minY())
            .append("..")
            .append(var4.minY() + var4.height())
            .append(", sea level ")
            .append(var3.seaLevel())
            .append(", cell ")
            .append(COudKVGYUK.cells(var3.noiseRouter().finalDensity())[0])
            .append("x")
            .append(COudKVGYUK.cells(var3.noiseRouter().finalDensity())[1]);
      }

      return var1.toString();
   }

   public static boolean worldgenNamespaceLoaded(RegistryAccess var0, String var1) {
      for (Identifier var3 : var0.lookupOrThrow(Registries.DENSITY_FUNCTION).keySet()) {
         if (var1.equals(var3.getNamespace())) {
            return true;
         }
      }

      return false;
   }

   public static String describe(List<String> var0) {
      return var0.size() <= 4 ? String.join(", ", var0) : String.join(", ", var0.subList(0, 4)) + " and " + (var0.size() - 4) + " more";
   }

   public static void standDown(ResourceKey<Level> var0, String var1) {
      if (!var1.equals(STAND_DOWN.put(var0, var1))) {
         SeedGenCore.LOGGER.info("SGVK D0003 {} {}", var0.identifier(), var1);
      }
   }

   public static void drawAnyway(ResourceKey<Level> var0, boolean var1) {
      if (var1) {
         DRAWN_ANYWAY.add(var0);
         STAND_DOWN.remove(var0);
      } else {
         DRAWN_ANYWAY.remove(var0);
      }
   }

   public static boolean drawnAnyway(ResourceKey<Level> var0) {
      return DRAWN_ANYWAY.contains(var0);
   }

   public static String standDownReason(ResourceKey<Level> var0) {
      return STAND_DOWN.get(var0);
   }

   public static void clearStandDown(ResourceKey<Level> var0) {
      STAND_DOWN.remove(var0);
   }

   public static List<String> standDownReasons() {
      return new ArrayList<>(new LinkedHashSet<>(STAND_DOWN.values()));
   }
}
