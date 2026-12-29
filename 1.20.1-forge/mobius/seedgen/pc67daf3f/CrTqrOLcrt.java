package mobius.seedgen.pc67daf3f;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.ObjLongConsumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockColumnConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NetherForestVegetationConfig;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomBooleanFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleRandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.BlockColumnConfiguration.Layer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class CrTqrOLcrt {
   public static final List<ToDoubleFunction<PlacementModifier>> MOD_COUNTS = new CopyOnWriteArrayList<>();
   private static final String fJsXzLwCvo = "minecraft";
   private static final int ffWhXuZuxC = 6;
   private static final int fBDOAFwszv = 2048;
   private static final float fAQndPklvk = 8.0F;
   private static final int fwNHgYNNNo = 30;
   private static final Map<String, CFJEmhErmA> fhgBsURkAz = Map.ofEntries(
      Map.entry("oak", CFJEmhErmA.OAK),
      Map.entry("oak_bees_0002", CFJEmhErmA.OAK),
      Map.entry("oak_bees_002", CFJEmhErmA.OAK),
      Map.entry("oak_bees_005", CFJEmhErmA.OAK),
      Map.entry("fancy_oak", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_bees", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_bees_0002", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_bees_002", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_bees_005", CFJEmhErmA.OAK),
      Map.entry("birch", CFJEmhErmA.BIRCH),
      Map.entry("birch_bees_0002", CFJEmhErmA.BIRCH),
      Map.entry("birch_bees_002", CFJEmhErmA.BIRCH),
      Map.entry("birch_bees_005", CFJEmhErmA.BIRCH),
      Map.entry("super_birch_bees", CFJEmhErmA.BIRCH),
      Map.entry("super_birch_bees_0002", CFJEmhErmA.BIRCH),
      Map.entry("spruce", CFJEmhErmA.SPRUCE),
      Map.entry("pine", CFJEmhErmA.SPRUCE),
      Map.entry("mega_spruce", CFJEmhErmA.MEGA_SPRUCE),
      Map.entry("mega_pine", CFJEmhErmA.MEGA_SPRUCE),
      Map.entry("jungle_tree", CFJEmhErmA.JUNGLE),
      Map.entry("jungle_tree_no_vine", CFJEmhErmA.JUNGLE),
      Map.entry("mega_jungle_tree", CFJEmhErmA.MEGA_JUNGLE),
      Map.entry("jungle_bush", CFJEmhErmA.JUNGLE_BUSH),
      Map.entry("acacia", CFJEmhErmA.ACACIA),
      Map.entry("dark_oak", CFJEmhErmA.DARK_OAK),
      Map.entry("dark_oak_leaf_litter", CFJEmhErmA.DARK_OAK),
      Map.entry("oak_leaf_litter", CFJEmhErmA.OAK),
      Map.entry("oak_bees_0002_leaf_litter", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_leaf_litter", CFJEmhErmA.OAK),
      Map.entry("fancy_oak_bees_0002_leaf_litter", CFJEmhErmA.OAK),
      Map.entry("birch_leaf_litter", CFJEmhErmA.BIRCH),
      Map.entry("birch_bees_0002_leaf_litter", CFJEmhErmA.BIRCH),
      Map.entry("cherry", CFJEmhErmA.CHERRY),
      Map.entry("cherry_bees_005", CFJEmhErmA.CHERRY),
      Map.entry("mangrove", CFJEmhErmA.MANGROVE),
      Map.entry("tall_mangrove", CFJEmhErmA.MANGROVE),
      Map.entry("swamp_oak", CFJEmhErmA.SWAMP_OAK),
      Map.entry("huge_red_mushroom", CFJEmhErmA.RED_MUSHROOM),
      Map.entry("huge_brown_mushroom", CFJEmhErmA.BROWN_MUSHROOM)
   );
   private static final Set<String> fdDlcubkGJ = Set.of(
      "taiga", "pine", "fir", "spruce", "redwood", "conifer", "cedar", "hemlock", "larch", "sequoia", "cypress"
   );
   private static final Set<String> fVmBUmhELb = Set.of("acacia", "palm", "baobab", "savanna");
   private static final Set<String> fdpMrCgZSR = Set.of("cypress", "poplar", "aspen", "columnar");
   private static final Set<String> fUSHSusuDF = Set.of("minecraft:vegetation_patch", "minecraft:waterlogged_vegetation_patch", "minecraft:disk");
   private static final Set<String> fRAUfZXBZH = Set.of("MOTION_BLOCKING", "WORLD_SURFACE", "OCEAN_FLOOR");
   private static final Set<String> fWrNnUleQr = Set.of("terrain_slabs");
   private static volatile Map<ResourceKey<Biome>, CrTqrOLcrt.Read> read = Map.of();
   private static final Map<String, double[]> ffiHVxDwse = Map.ofEntries(
      Map.entry("forest", new double[]{0.56, 0.56}),
      Map.entry("flower_forest", new double[]{0.86, 0.86}),
      Map.entry("birch_forest", new double[]{0.7, 0.7}),
      Map.entry("old_growth_birch_forest", new double[]{0.66, 0.66}),
      Map.entry("dark_forest", new double[]{0.35, 0.75}),
      Map.entry("pale_garden", new double[]{0.05, 0.48}),
      Map.entry("taiga", new double[]{0.91, 0.91}),
      Map.entry("snowy_taiga", new double[]{0.82, 0.82}),
      Map.entry("old_growth_pine_taiga", new double[]{0.46, 0.46}),
      Map.entry("old_growth_spruce_taiga", new double[]{0.56, 0.42}),
      Map.entry("grove", new double[]{0.575, 0.575}),
      Map.entry("jungle", new double[]{1.43, 2.01}),
      Map.entry("sparse_jungle", new double[]{0.98, 0.98}),
      Map.entry("bamboo_jungle", new double[]{0.068, 0.23}),
      Map.entry("savanna", new double[]{0.97, 0.97}),
      Map.entry("savanna_plateau", new double[]{1.0, 1.0}),
      Map.entry("windswept_savanna", new double[]{0.75, 0.75}),
      Map.entry("windswept_forest", new double[]{1.07, 1.07}),
      Map.entry("windswept_hills", new double[]{0.45, 0.45}),
      Map.entry("windswept_gravelly_hills", new double[]{0.45, 0.45}),
      Map.entry("cherry_grove", new double[]{0.1, 0.1}),
      Map.entry("swamp", new double[]{0.87, 0.87}),
      Map.entry("wooded_badlands", new double[]{0.68, 0.68}),
      Map.entry("warm_ocean", new double[]{0.94, 0.94})
   );
   private static volatile Map<String, String> fjcjERzwLL = Map.of();
   private static volatile Map<ResourceKey<Biome>, ChCnTdxhgr.NkkaCWtShD> fbxbJkFpqu = Map.of();
   private static volatile Map<ResourceKey<Biome>, CMbyHNvHHS.NPodjheKBF> fUUEHrsRVn = Map.of();
   private static volatile Map<ResourceKey<Biome>, Map<Block, ChCnTdxhgr.NkkaCWtShD>> fDXueeZRGa = Map.of();
   private static volatile Map<ResourceKey<Biome>, Map<Block, CMbyHNvHHS.NPodjheKBF>> fetDGGDwwQ = Map.of();
   private static final int fxeetvhOYt = 30;
   private static final double fQvEwOPziw = 9.216000000000001;
   private static volatile Set<ResourceKey<Biome>> fVzohxltdP = Set.of();
   static final boolean EXACT_SEA_PLANTS = !"false".equals(System.getProperty("seedgen.exactseaplants"));
   static final Set<ResourceKey<Biome>> KELP_BY_FEATURE = ConcurrentHashMap.newKeySet();
   static final Set<PlacedFeature> FOLIAGE_FEATURES = ConcurrentHashMap.newKeySet();
   static final Map<String, String> HANDLED = new ConcurrentHashMap<>();
   private static final int fauKIMVAmW = 8;
   private static final Object[][] fhCVmaatbf = new Object[][]{
      {CFJEmhErmA.OAK, "oak", 1.0, "fancy_oak", 0.1},
      {CFJEmhErmA.BIRCH, "birch", 1.0, "super_birch_bees", 0.05},
      {CFJEmhErmA.SPRUCE, "spruce", 2.0, "pine", 1.0},
      {CFJEmhErmA.MEGA_SPRUCE, "mega_spruce", 1.0, "mega_pine", 1.0},
      {CFJEmhErmA.JUNGLE, "jungle_tree", 1.0},
      {CFJEmhErmA.MEGA_JUNGLE, "mega_jungle_tree", 1.0},
      {CFJEmhErmA.JUNGLE_BUSH, "jungle_bush", 1.0},
      {CFJEmhErmA.ACACIA, "acacia", 1.0},
      {CFJEmhErmA.DARK_OAK, "dark_oak", 1.0},
      {CFJEmhErmA.CHERRY, "cherry", 1.0},
      {CFJEmhErmA.MANGROVE, "mangrove", 0.85, "tall_mangrove", 0.15},
      {CFJEmhErmA.SWAMP_OAK, "swamp_oak", 1.0},
      {CFJEmhErmA.RED_MUSHROOM, "huge_red_mushroom", 1.0},
      {CFJEmhErmA.ISLAND_RED_MUSHROOM, "huge_red_mushroom", 1.0},
      {CFJEmhErmA.BROWN_MUSHROOM, "huge_brown_mushroom", 1.0},
      {CFJEmhErmA.ICE_SPIKE, "ice_spike", 1.0},
      {CFJEmhErmA.ICEBERG, "iceberg_packed", 1.0},
      {CFJEmhErmA.BLUE_ICEBERG, "iceberg_blue", 1.0}
   };

   private static boolean mgZzbBGxTx(CdWbeBQrIi var0) {
      return var0 == CFJEmhErmA.MEGA_SPRUCE || var0 == CFJEmhErmA.MEGA_JUNGLE || var0 == CFJEmhErmA.DARK_OAK;
   }

   static ChCnTdxhgr.NkkaCWtShD calibrated(Holder<Biome> var0, ChCnTdxhgr.NkkaCWtShD var1) {
      if (var1 != null && !hasExtracted(var0)) {
         double[] var2 = var0.m_203543_()
            .filter(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_()))
            .map(var0x -> ffiHVxDwse.get(var0x.m_135782_().m_135815_()))
            .orElse(null);
         ChCnTdxhgr.NkkaCWtShD var3 = var2 == null ? var1 : var1.scaled(var1x -> mgZzbBGxTx(var1x) ? var2[1] : var2[0]);
         if (Boolean.getBoolean("seedgen.tracecalibration")) {
            SeedGenCore.LOGGER
               .info(
                  "trace calibration {}: {} per chunk {} -> {} per chunk",
                  new Object[]{
                     var0.m_203543_().map(var0x -> var0x.m_135782_().m_135815_()).orElse("?"),
                     var1.treesPerChunk(),
                     Arrays.toString(var1.species()),
                     var3.treesPerChunk()
                  }
               );
         }

         return var3;
      } else {
         return var1;
      }
   }

   private static CFJEmhErmA.Profile mIelMYPsNO(JsonObject var0) {
      String var1 = var0.toString();
      if (!var1.contains("spruce_foliage_placer") && !var1.contains("pine_foliage_placer") && !var1.contains("mega_pine_foliage_placer")) {
         return !var1.contains("acacia_foliage_placer") && !var1.contains("dark_oak_foliage_placer") && !var1.contains("cherry_foliage_placer")
            ? CFJEmhErmA.Profile.BLOB
            : CFJEmhErmA.Profile.PLATE;
      } else {
         return CFJEmhErmA.Profile.CONE;
      }
   }

   public static Map<String, String> notGrown() {
      return fjcjERzwLL;
   }

   private CrTqrOLcrt() {
   }

   public static void useExtracted(ResourceKey<Biome> var0, double var1, List<CrTqrOLcrt.ExtractedTree> var3, Map<BlockState, Double> var4, boolean var5) {
      var3 = mVzOVHrnfV(var3);
      HashMap var6 = new HashMap<>(fbxbJkFpqu);
      var6.put(var0, mLgJeklveW(var0.m_135782_().toString(), var1, var3));
      fbxbJkFpqu = var6;
      HashSet var7 = new HashSet<>(fVzohxltdP);
      if (var5) {
         var7.add(var0);
      } else {
         var7.remove(var0);
      }

      fVzohxltdP = var7;
      if (!var4.isEmpty()) {
         HashMap var8 = new HashMap<>(fUUEHrsRVn);
         var8.put(var0, mwLITBdqwF(var4));
         fUUEHrsRVn = var8;
      }

      CdgybSMueM.changed();
   }

   public static void useExtractedMarked(ResourceKey<Biome> var0, Block var1, double var2, List<CrTqrOLcrt.ExtractedTree> var4, Map<BlockState, Double> var5) {
      var4 = mVzOVHrnfV(var4);
      HashMap var6 = new HashMap<>(fDXueeZRGa);
      HashMap var7 = new HashMap(var6.getOrDefault(var0, Map.of()));
      var7.put(var1, mLgJeklveW(var0.m_135782_() + "@" + BuiltInRegistries.f_256975_.m_7981_(var1), var2, var4));
      var6.put(var0, Map.copyOf(var7));
      fDXueeZRGa = var6;
      HashMap var8 = new HashMap<>(fetDGGDwwQ);
      HashMap var9 = new HashMap(var8.getOrDefault(var0, Map.of()));
      if (!var5.isEmpty()) {
         var9.put(var1, mwLITBdqwF(var5));
      }

      var8.put(var0, Map.copyOf(var9));
      fetDGGDwwQ = var8;
      CdgybSMueM.changed();
   }

   public static boolean marked(Holder<Biome> var0) {
      return var0.m_203543_().map(fDXueeZRGa::containsKey).orElse(false);
   }

   public static ChCnTdxhgr.NkkaCWtShD ruleFor(Holder<Biome> var0, Block var1, ChCnTdxhgr.NkkaCWtShD var2) {
      Map var3 = var0.m_203543_().map(fDXueeZRGa::get).orElse(null);
      ChCnTdxhgr.NkkaCWtShD var4 = var3 == null ? null : (ChCnTdxhgr.NkkaCWtShD)var3.get(var1);
      return var4 != null ? var4 : var2;
   }

   public static CMbyHNvHHS.NPodjheKBF foliageFor(Holder<Biome> var0, Block var1) {
      Map var2 = var0.m_203543_().map(fDXueeZRGa::get).orElse(null);
      return var2 != null && var2.containsKey(var1) ? var0.m_203543_().map(fetDGGDwwQ::get).map(var1x -> var1x.get(var1)).orElse(null) : foliageFor(var0);
   }

   private static CMbyHNvHHS.NPodjheKBF mwLITBdqwF(Map<BlockState, Double> var0) {
      ArrayList var1 = new ArrayList(var0.entrySet());
      var1.sort(Entry.comparingByValue().reversed());
      ArrayList var2 = new ArrayList();
      double var3 = 1.0;

      for (Entry var6 : var1) {
         if (var3 <= 0.01) {
            break;
         }

         var2.add(CMbyHNvHHS.NvqBXuBnof.scattered(BlockStateProvider.m_191384_((BlockState)var6.getKey()), Math.min(1.0, (Double)var6.getValue() / var3)));
         var3 -= var6.getValue();
      }

      CMbyHNvHHS.NPodjheKBF var7 = CMbyHNvHHS.NPodjheKBF.of(var2);
      CMbyHNvHHS.masowlVUDB(var7);
      return var7;
   }

   public static double coverMatched(String var0, double var1, List<CrTqrOLcrt.ExtractedTree> var3, double var4) {
      if (var3.size() >= 30 && !(var1 <= 0.0) && var4 > 0.0) {
         double var6 = var1 / 3.0;
         double var8 = Math.min(var1 * 3.0, 9.216000000000001);
         if (var8 <= var6) {
            return var1;
         }

         CdWbeBQrIi[] var10 = new CdWbeBQrIi[]{mxxRnywlfc(var0, var3)};
         if (mpKDJpUxOR(ChCnTdxhgr.NkkaCWtShD.of(var8, var10, new double[]{1.0})) <= var4) {
            return var8;
         }

         for (int var11 = 0; var11 < 10; var11++) {
            double var12 = (var6 + var8) / 2.0;
            if (mpKDJpUxOR(ChCnTdxhgr.NkkaCWtShD.of(var12, var10, new double[]{1.0})) < var4) {
               var6 = var12;
            } else {
               var8 = var12;
            }
         }

         return (var6 + var8) / 2.0;
      } else {
         return var1;
      }
   }

   private static double mpKDJpUxOR(ChCnTdxhgr.NkkaCWtShD var0) {
      ChCnTdxhgr.NbSwRQLmwp var1 = new ChCnTdxhgr.NbSwRQLmwp();
      int var2 = 0;

      for (int var3 = 0; var3 < 128; var3++) {
         for (int var4 = 0; var4 < 128; var4++) {
            if (ChCnTdxhgr.sample(24301L, var3, var4, 64, var0, null, var1) && var1.fhXHMShIWx) {
               var2++;
            }
         }
      }

      return var2 / 16384.0;
   }

   private static ChCnTdxhgr.NkkaCWtShD mLgJeklveW(String var0, double var1, List<CrTqrOLcrt.ExtractedTree> var3) {
      return !var3.isEmpty() && !(var1 <= 0.0)
         ? ChCnTdxhgr.NkkaCWtShD.of(var1, new CdWbeBQrIi[]{mxxRnywlfc(var0, var3)}, new double[]{1.0})
         : ChCnTdxhgr.NkkaCWtShD.of(0.0, new CdWbeBQrIi[]{CQJTBcZgCk.INSTANCE}, new double[]{1.0});
   }

   private static CdWbeBQrIi mxxRnywlfc(String var0, List<CrTqrOLcrt.ExtractedTree> var1) {
      ArrayList var2 = new ArrayList();
      HashMap var3 = new HashMap();
      HashMap var4 = new HashMap();
      HashMap var5 = new HashMap();
      int var6 = 0;

      for (int var7 = 0; var7 < var1.size(); var7++) {
         CrTqrOLcrt.ExtractedTree var8 = (CrTqrOLcrt.ExtractedTree)var1.get(var7);

         for (BlockState var10 : var8.states()) {
            BlockState var11 = var10.m_60734_().m_49966_();
            var5.merge(var11, 1, Integer::sum);
            if (var10.m_204336_(BlockTags.f_13106_)) {
               var3.merge(var11, 1, Integer::sum);
            } else if (var10.m_204336_(BlockTags.f_13035_)) {
               var4.merge(var11, 1, Integer::sum);
            }
         }

         CMlVTAbKUC var15 = var8.lift() > 0
            ? CMlVTAbKUC.mxUNyelxsj(var0 + " stood #" + (var7 + 1), var8.positions(), var8.states(), var8.lift())
            : CMlVTAbKUC.mOfwDsIWPw(var0 + " stood #" + (var7 + 1), var8.positions(), var8.states(), var8.rooted().isEmpty() ? null : var8.rooted());
         var2.add(var15);
         var6 = Math.max(var6, var15.mUHAdTymVC());
      }

      double[] var12 = new double[var2.size()];

      for (int var13 = 0; var13 < var12.length; var13++) {
         var12[var13] = (double)(var13 + 1) / var12.length;
      }

      BlockState var14 = CrTqrOLcrt.Parser.mpeZqblhiE(var5);
      BlockState var16 = CrTqrOLcrt.Parser.mpeZqblhiE(var3);
      BlockState var17 = CrTqrOLcrt.Parser.mpeZqblhiE(var4);
      CzlsxHFkGH.NaFksecxuS var18 = new CzlsxHFkGH.NaFksecxuS(var2.toArray(new CMlVTAbKUC[0]), var12, var6);
      return new CmxlumFoWu(var0, var16 != null ? var16 : var14, var17 != null ? var17 : var14, 1, 0, 1.0F, 1, CFJEmhErmA.Profile.BLOB, null).grownInto(var18);
   }

   public static boolean stampsNear(ResourceKey<Biome> var0) {
      return fVzohxltdP.contains(var0);
   }

   private static List<CrTqrOLcrt.ExtractedTree> mVzOVHrnfV(List<CrTqrOLcrt.ExtractedTree> var0) {
      HashSet var1 = new HashSet();

      for (CrTqrOLcrt.ExtractedTree var3 : var0) {
         if (var3.lift() == 0) {
            for (BlockState var5 : var3.states()) {
               var1.add(var5.m_60734_());
            }
         }
      }

      ArrayList var8 = new ArrayList(var0.size());

      for (CrTqrOLcrt.ExtractedTree var10 : var0) {
         byte var11 = 0;
         if (var10.lift() > 0) {
            for (BlockState var7 : var10.states()) {
               var11 += var1.contains(var7.m_60734_()) ? 1 : 0;
            }
         }

         if (var11 * 2 < var10.states().size() || var10.lift() == 0) {
            var8.add(var10);
         }
      }

      return var8;
   }

   public static CzlsxHFkGH.NaFksecxuS templatesOf(Holder<Biome> var0) {
      ChCnTdxhgr.NkkaCWtShD var1 = ruleFor(var0);
      if (var1 == null) {
         var1 = COOcuACjjM.mYqKzUzPVd(var0);
      }

      if (var1 == null) {
         return null;
      }

      for (CdWbeBQrIi var5 : var1.species()) {
         if (var5.captures() != null) {
            return var5.captures();
         }
      }

      return null;
   }

   public static CzlsxHFkGH.NaFksecxuS grownBy(
      String var0, long[] var1, ObjLongConsumer<WorldGenLevel> var2, Holder<Biome> var3, ChunkGenerator var4, ServerLevel var5
   ) {
      CnXxypmTFe.NkTivPtgyD var6 = new CnXxypmTFe.NkTivPtgyD(var4, var5.m_141937_(), var5.m_151558_() - 1 - var5.m_141937_(), var5);
      ArrayList var7 = new ArrayList();
      int var8 = 0;

      for (long var12 : var1) {
         CnXxypmTFe.NsuxRlWsva var14 = CnXxypmTFe.build(
            var3x -> var2.accept(var3x, var12), CnXxypmTFe.floor(Blocks.f_50440_.m_49966_()), var6, var1x -> var3, var12, RandomSource.m_216335_(var12), var0
         );
         boolean var15 = false;

         for (BlockState var17 : var14.states()) {
            var15 |= var17.m_204336_(BlockTags.f_13106_);
         }

         if (var15) {
            CMlVTAbKUC var20 = CMlVTAbKUC.munYexQBFL(var0 + " #" + var7.size(), var14.positions(), var14.states());
            var7.add(var20);
            var8 = Math.max(var8, var20.mUHAdTymVC());
         }
      }

      if (var7.isEmpty()) {
         return null;
      }

      double[] var18 = new double[var7.size()];

      for (int var19 = 0; var19 < var18.length; var19++) {
         var18[var19] = (double)(var19 + 1) / var18.length;
      }

      return new CzlsxHFkGH.NaFksecxuS(var7.toArray(new CMlVTAbKUC[0]), var18, var8);
   }

   public static CzlsxHFkGH.NaFksecxuS ofGrown(String var0, List<List<BlockPos>> var1, List<List<BlockState>> var2) {
      ArrayList var3 = new ArrayList();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.size(); var5++) {
         CMlVTAbKUC var6 = CMlVTAbKUC.munYexQBFL(var0 + " #" + var5, (List<BlockPos>)var1.get(var5), (List<BlockState>)var2.get(var5));
         var3.add(var6);
         var4 = Math.max(var4, var6.mUHAdTymVC());
      }

      if (var3.isEmpty()) {
         return null;
      }

      double[] var7 = new double[var3.size()];

      for (int var8 = 0; var8 < var7.length; var8++) {
         var7[var8] = (double)(var8 + 1) / var7.length;
      }

      return new CzlsxHFkGH.NaFksecxuS(var3.toArray(new CMlVTAbKUC[0]), var7, var4);
   }

   public static void clearExtracted() {
      fDXueeZRGa = Map.of();
      fetDGGDwwQ = Map.of();
      fbxbJkFpqu = Map.of();
      fVzohxltdP = Set.of();
      fUUEHrsRVn = Map.of();
      CdgybSMueM.changed();
   }

   public static boolean hasExtracted(Holder<Biome> var0) {
      return var0.m_203543_().map(fbxbJkFpqu::containsKey).orElse(false);
   }

   public static boolean covers(Holder<Biome> var0) {
      return var0.m_203543_().map(var0x -> read.containsKey(var0x) || fbxbJkFpqu.containsKey(var0x)).orElse(false);
   }

   public static ChCnTdxhgr.NkkaCWtShD ruleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.m_203543_().orElse(null);
      if (var1 == null) {
         return null;
      }

      ChCnTdxhgr.NkkaCWtShD var2 = fbxbJkFpqu.get(var1);
      if (var2 != null) {
         return var2;
      }

      CrTqrOLcrt.Read var3 = read.get(var1);
      return var3 != null ? var3.rule() : null;
   }

   public static double readTreesPerChunk(Holder<Biome> var0) {
      CrTqrOLcrt.Read var1 = var0.m_203543_().map(read::get).orElse(null);
      return var1 != null && var1.rule() != null ? var1.rule().treesPerChunk() : 0.0;
   }

   public static CrTqrOLcrt.Water waterFor(Holder<Biome> var0) {
      CrTqrOLcrt.Read var1 = var0.m_203543_().map(read::get).orElse(null);
      return var1 != null ? var1.water() : CrTqrOLcrt.Water.NONE;
   }

   public static List<Holder<PlacedFeature>> paintingFor(Holder<Biome> var0) {
      CrTqrOLcrt.Read var1 = var0.m_203543_().map(read::get).orElse(null);
      return var1 != null ? var1.painting() : List.of();
   }

   static boolean kelpByFeature(Holder<Biome> var0) {
      return var0.m_203543_().map(KELP_BY_FEATURE::contains).orElse(false);
   }

   public static Map<String, String> handled() {
      return HANDLED;
   }

   static boolean isVanillaDisk(Holder<PlacedFeature> var0) {
      return var0.m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false)
         && "minecraft:disk".equals(CrTqrOLcrt.Parser.mpUAdvVNGU(((PlacedFeature)var0.m_203334_()).f_191775_()));
   }

   static boolean isSeaPlant(PlacedFeature var0) {
      String var1 = CrTqrOLcrt.Parser.mpUAdvVNGU(var0.f_191775_());
      return "minecraft:kelp".equals(var1) || "minecraft:seagrass".equals(var1);
   }

   public static boolean runsExactly(PlacedFeature var0) {
      return FOLIAGE_FEATURES.contains(var0);
   }

   public static boolean hasLearnedPlants(Holder<Biome> var0) {
      return var0.m_203543_().map(fUUEHrsRVn::containsKey).orElse(false);
   }

   public static CMbyHNvHHS.NPodjheKBF foliageFor(Holder<Biome> var0) {
      CMbyHNvHHS.NPodjheKBF var1 = var0.m_203543_().map(fUUEHrsRVn::get).orElse(null);
      if (var1 != null) {
         return var1;
      }

      CrTqrOLcrt.Read var2 = var0.m_203543_().map(read::get).orElse(null);
      return var2 == null ? null : var2.foliage();
   }

   public static boolean paintingIsAMods(Holder<Biome> var0) {
      CrTqrOLcrt.Read var1 = var0.m_203543_().map(read::get).orElse(null);
      return var1 == null || var1.paintingIsAMods();
   }

   private static void mKWIJiDOEZ(RegistryAccess var0, CnXxypmTFe.NkTivPtgyD var1) {
      long var2 = System.nanoTime();
      RegistryLookup var4 = var0.m_255025_(Registries.f_256911_);
      Holder var5 = var0.m_255025_(Registries.f_256952_).m_254902_(Biomes.f_48202_).map(var0x -> (Holder)var0x).orElse(null);
      if (var5 != null) {
         int var6 = var1.generator().m_6337_();
         EnumMap var7 = new EnumMap<>(CFJEmhErmA.class);
         ArrayList var8 = new ArrayList();

         for (Object[] var12 : fhCVmaatbf) {
            CFJEmhErmA var13 = (CFJEmhErmA)var12[0];
            ArrayList var14 = new ArrayList();
            ArrayList var15 = new ArrayList();

            for (byte var16 = 1; var16 + 1 < var12.length; var16 += 2) {
               String var17 = (String)var12[var16];
               double var18 = (Double)var12[var16 + 1];
               Optional var20 = var4.m_254902_(ResourceKey.m_135785_(Registries.f_256911_, new ResourceLocation(var17)));
               if (!var20.isEmpty()) {
                  ArrayList var21 = new ArrayList();

                  for (int var22 = 0; var22 < 8; var22++) {
                     long var23 = var17.hashCode() * -7046029254386353131L + var22;
                     CnXxypmTFe.NsuxRlWsva var25 = CnXxypmTFe.grow(
                        (ConfiguredFeature<?, ?>)((Reference)var20.get()).m_203334_(), var5, var23, Blocks.f_50440_.m_49966_(), var1
                     );
                     if (var25 != null && !var25.isEmpty()) {
                        var21.add(
                           var13.floats()
                              ? CMlVTAbKUC.mBOjQdvXWG(var17 + " #" + var22, var25.positions(), var25.states(), var6)
                              : CMlVTAbKUC.munYexQBFL(var17 + " #" + var22, var25.positions(), var25.states())
                        );
                     }
                  }

                  for (CMlVTAbKUC var31 : var21) {
                     var14.add(var31);
                     var15.add(var18 / var21.size());
                  }
               }
            }

            if (var14.isEmpty()) {
               var8.add(var13.name());
            } else {
               var7.put(var13, CzlsxHFkGH.NaFksecxuS.of(var14, var15));
            }
         }

         CzlsxHFkGH.meGREtXaEN(var7);
         SeedGenCore.LOGGER
            .info(
               "SGVK D0013 {} {}",
               CMlVTAbKUC.frewHNBDKP.get(),
               var7.entrySet()
                  .stream()
                  .map(
                     var0x -> var0x.getKey()
                        + " "
                        + Arrays.stream(((CzlsxHFkGH.NaFksecxuS)var0x.getValue()).variants()).filter(CMlVTAbKUC::mmCShnAtsE).count()
                        + "/"
                        + ((CzlsxHFkGH.NaFksecxuS)var0x.getValue()).variants().length
                  )
                  .collect(Collectors.joining(", "))
            );
         List var26 = mnnWYQoZQb(var4, "crimson_fungus", var5, var1, var8);
         List var27 = mnnWYQoZQb(var4, "warped_fungus", var5, var1, var8);
         CuetswdCsq.mnNiUVEaRW(var26, var27);
         List var28 = mnnWYQoZQb(var4, "chorus_plant", var5, var1, var8);
         List var29 = mnnWYQoZQb(var4, "end_gateway_return", var5, var1, var8);
         CkLwDlMtwl.mdWVlhahch(var28, var29.isEmpty() ? null : (CMlVTAbKUC)var29.get(0));
         SeedGenCore.LOGGER
            .info("SGVK D0014 {} {} {}", new Object[]{var7.size(), (System.nanoTime() - var2) / 1000000L, var8.isEmpty() ? "" : ", none grew for " + var8});
      }
   }

   private static List<CMlVTAbKUC> mnnWYQoZQb(
      HolderGetter<ConfiguredFeature<?, ?>> var0, String var1, Holder<Biome> var2, CnXxypmTFe.NkTivPtgyD var3, List<String> var4
   ) {
      ArrayList var5 = new ArrayList();
      Optional var6 = var0.m_254902_(ResourceKey.m_135785_(Registries.f_256911_, new ResourceLocation(var1)));
      if (var6.isPresent()) {
         for (int var7 = 0; var7 < 8; var7++) {
            CnXxypmTFe.NsuxRlWsva var8 = CnXxypmTFe.grow(
               (ConfiguredFeature<?, ?>)((Reference)var6.get()).m_203334_(), var2, var1.hashCode() * -7046029254386353131L + var7, null, var3
            );
            if (var8 != null && !var8.isEmpty()) {
               var5.add(CMlVTAbKUC.munYexQBFL(var1 + " #" + var7, var8.positions(), var8.states()));
            }
         }
      }

      if (var5.isEmpty()) {
         var4.add(var1);
      }

      return var5;
   }

   public static void read(RegistryAccess var0, Iterable<Holder<Biome>> var1, int var2, int var3, int var4, ChunkGenerator var5, ServerLevel var6) {
      long var7 = System.nanoTime();
      CnXxypmTFe.NkTivPtgyD var9 = new CnXxypmTFe.NkTivPtgyD(var5, var2, var3 - var2, var6);

      try {
         mKWIJiDOEZ(var0, var9);
      } catch (RuntimeException | LinkageError var25) {
         SeedGenCore.LOGGER.warn("SGVK D0015 {}", var25.toString());
      }

      CrTqrOLcrt.Parser var10 = new CrTqrOLcrt.Parser(var0, var2, var3, var4, var9);
      HashMap var11 = new HashMap<>(read);
      HashMap var12 = new HashMap<>(CZmjAVlhRC.byBiome);
      int var13 = 0;
      int var14 = 0;
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;
      Iterator var18 = var1.iterator();

      while (true) {
         Optional var19;
         boolean var20;
         ChCnTdxhgr.NkkaCWtShD var21;
         while (true) {
            if (!var18.hasNext()) {
               read = var11;
               CZmjAVlhRC.byBiome = var12;
               fjcjERzwLL = Map.copyOf(var10.whyNot);
               miEscNDNmk();
               mOpxmBpNBf(var11);
               if (var13 > 0) {
                  SeedGenCore.LOGGER
                     .info(
                        "SGVK D0016 {} {} {} {} {} {} {} {} {} {}",
                        new Object[]{
                           var13,
                           var17 > 0 ? ", " + var17 + " of them vanillas rewritten by a data pack" : "",
                           var14,
                           var15,
                           var16,
                           var10.vanillaKinds.size(),
                           var10.parsedKinds,
                           var10.foreignKinds,
                           var10.grownKinds,
                           (System.nanoTime() - var7) / 1000000L
                        }
                     );
               }

               return;
            }

            Holder var23 = (Holder)var18.next();
            var19 = var23.m_203543_();
            if (!var19.isEmpty()) {
               var20 = "minecraft".equals(((ResourceKey)var19.get()).m_135782_().m_135827_());

               try {
                  var21 = var10.rule(var23);
                  break;
               } catch (RuntimeException var26) {
                  SeedGenCore.LOGGER.warn("SGVulkanite could not read the trees of {}: {}", ((ResourceKey)var19.get()).m_135782_(), var26.toString());
                  if (!var20) {
                     var21 = null;
                     break;
                  }
               }
            }
         }

         CMbyHNvHHS.NPodjheKBF var27 = CMbyHNvHHS.NPodjheKBF.of(var10.plants);
         var11.remove(var19.get());
         if (var10.groundDisks != null) {
            var12.put((ResourceKey)var19.get(), var10.groundDisks);
         } else {
            var12.remove(var19.get());
         }

         if (var20 && meFHKyVgVY(var21)) {
            var17++;
         }

         var11.put((ResourceKey)var19.get(), new CrTqrOLcrt.Read(var21, var10.water, List.copyOf(var10.painting), var10.paintingIsAMods, var27));
         var13++;
         if (var10.water.any()) {
            var15++;
         }

         var16 += var10.painting.size();
         if (var21 != null) {
            var14++;
         }
      }
   }

   private static void mOpxmBpNBf(Map<ResourceKey<Biome>, CrTqrOLcrt.Read> var0) {
      int var1 = 0;
      int var2 = 0;
      double var3 = 0.0;

      for (CrTqrOLcrt.Read var6 : var0.values()) {
         if (var6.foliage() != null) {
            var1++;
            var2 = Math.max(var2, var6.foliage().kinds().length);
            var3 += var6.foliage().perColumn();
         }
      }

      if (var1 == 0) {
         SeedGenCore.LOGGER.debug("SGVulkanite: No plants found to cover the ground of this dimension.");
      } else {
         ArrayList var8 = new ArrayList();

         for (Entry var7 : var0.entrySet()) {
            if (((CrTqrOLcrt.Read)var7.getValue()).foliage() != null) {
               var8.add(var7);
            }
         }

         var8.sort(
            (var0x, var1x) -> Double.compare(
               ((CrTqrOLcrt.Read)var1x.getValue()).foliage().perColumn(), ((CrTqrOLcrt.Read)var0x.getValue()).foliage().perColumn()
            )
         );
         StringBuilder var10 = new StringBuilder();

         for (int var11 = 0; var11 < Math.min(5, var8.size()); var11++) {
            var10.append(var10.isEmpty() ? "" : ", ")
               .append(((ResourceKey)((Entry)var8.get(var11)).getKey()).m_135782_().m_135815_())
               .append(' ')
               .append(Math.round(100.0 * ((CrTqrOLcrt.Read)((Entry)var8.get(var11)).getValue()).foliage().perColumn()))
               .append('%');
         }

         SeedGenCore.LOGGER
            .debug(
               "SGVulkanite covers the ground of {} biomes with plants of their own: up to {} plant features in one biome, {}% of columns on average, most in {}",
               new Object[]{var1, var2, Math.round(100.0 * var3 / var1), var10}
            );
      }
   }

   private static void miEscNDNmk() {
      if (!fjcjERzwLL.isEmpty()) {
         LinkedHashMap var0 = new LinkedHashMap();

         for (String var2 : fjcjERzwLL.values()) {
            var0.merge(var2, 1, Integer::sum);
         }

         StringBuilder var4 = new StringBuilder();

         for (Entry var3 : var0.entrySet()) {
            var4.append(var4.isEmpty() ? "" : "; ").append(var3.getValue()).append(' ').append((String)var3.getKey());
         }

         SeedGenCore.LOGGER.debug("SGVK D0017 {} {}", fjcjERzwLL.size(), var4);
      }
   }

   private static boolean meFHKyVgVY(ChCnTdxhgr.NkkaCWtShD var0) {
      if (var0 == null) {
         return false;
      }

      for (CdWbeBQrIi var4 : var0.species()) {
         if (var4 instanceof CmxlumFoWu var5 && var5.name().contains(":") && !var5.name().startsWith("minecraft:")) {
            return true;
         }
      }

      return false;
   }

   public record ExtractedTree(List<BlockPos> positions, List<BlockState> states, List<BlockPos> rooted, int lift) {
      public ExtractedTree(List<BlockPos> var1, List<BlockState> var2, List<BlockPos> var3) {
         this(var1, var2, var3, 0);
      }

      public ExtractedTree(List<BlockPos> var1, List<BlockState> var2) {
         this(var1, var2, List.of());
      }
   }

   private static final class Parser {
      private final RegistryOps<JsonElement> ops;
      private final int minY;
      private final int maxY;
      private final RandomSource random = RandomSource.m_216335_(1592622821L);
      private final Map<ConfiguredFeature<?, ?>, List<CrTqrOLcrt.Parser.Weighted>> shapes = new IdentityHashMap<>();
      private final Map<String, String> whyNot = new LinkedHashMap<>();
      private final Set<Object> containers = Collections.newSetFromMap(new IdentityHashMap<>());
      private final Map<ConfiguredFeature<?, ?>, CrTqrOLcrt.Parser.Patch> patches = new IdentityHashMap<>();
      private final List<CMbyHNvHHS.NvqBXuBnof> plants = new ArrayList<>();
      CZmjAVlhRC groundDisks;
      private final Map<PlacedFeature, CrTqrOLcrt.Parser.Placement> placements = new IdentityHashMap<>();
      final Set<CFJEmhErmA> vanillaKinds = EnumSet.noneOf(CFJEmhErmA.class);
      CrTqrOLcrt.Water water = CrTqrOLcrt.Water.NONE;
      final List<Holder<PlacedFeature>> painting = new ArrayList<>();
      boolean paintingIsAMods;
      int parsedKinds;
      int foreignKinds;
      int grownKinds;
      boolean corals;
      private final Set<CdWbeBQrIi> underWater = new HashSet<>();
      private Holder<Biome> biome;
      private BlockState ground;
      private final int groundY;
      private final CnXxypmTFe.NkTivPtgyD world;
      private static final int fQcPPyqxrV = 3;
      private static final int fywnaQNJXA = 3;
      private static final BlockPos fVfZKKjOLj = new BlockPos(16384, 0, 16384);
      private static final Set<String> fmQlncoDKD = Set.of(
         "minecraft:block_predicate_filter",
         "minecraft:surface_water_depth_filter",
         "minecraft:water_depth_threshold",
         "minecraft:environment_scan",
         "minecraft:carving_mask",
         "minecraft:random_offset",
         "minecraft:surface_relative_threshold_filter"
      );
      private static final Set<String> fOtpJTQBgS = Set.of("minecraft:count", "minecraft:random_offset", "minecraft:block_predicate_filter");

      private static String mpUAdvVNGU(Holder<ConfiguredFeature<?, ?>> var0) {
         return String.valueOf(BuiltInRegistries.f_256810_.m_7981_(((ConfiguredFeature)var0.m_203334_()).f_65377_()));
      }

      Parser(RegistryAccess var1, int var2, int var3, int var4, CnXxypmTFe.NkTivPtgyD var5) {
         this.ops = RegistryOps.m_255058_(JsonOps.INSTANCE, var1);
         this.minY = var2;
         this.maxY = var3;
         this.groundY = var4;
         this.world = var5;
      }

      ChCnTdxhgr.NkkaCWtShD rule(Holder<Biome> var1) {
         this.biome = var1;
         this.water = CrTqrOLcrt.Water.NONE;
         this.corals = false;
         this.painting.clear();
         this.paintingIsAMods = false;
         this.plants.clear();
         this.groundDisks = null;
         CdgybSMueM.NRiCKSPyGn var2 = CdgybSMueM.readRuleFor(var1);
         if (var2 == null) {
            var2 = CdgybSMueM.compiledRuleFor(var1);
         }

         this.ground = var2 == null ? null : var2.mfmMOkSjTV(var1, 0, this.groundY, 0, 1, 256, Integer.MIN_VALUE);
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();
         boolean var8 = false;
         boolean var9 = false;
         boolean var10 = false;
         int var11 = 0;
         double var12 = 0.0;

         for (HolderSet var15 : ((Biome)var1.m_203334_()).m_47536_().m_47818_()) {
            for (Holder var17 : var15) {
               String var18 = mpUAdvVNGU(((PlacedFeature)var17.m_203334_()).f_191775_());
               String var19 = "dropped";
               String var20 = null;
               switch (var18) {
                  case "minecraft:freeze_top_layer":
                     var9 = true;
                     var20 = "freeze";
                     break;
                  case "minecraft:kelp":
                     var10 = true;
                  case "minecraft:seagrass":
                     CrTqrOLcrt.Parser.Placement var47 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                     if (var47.perChunk() > 0.0) {
                        double var53 = (1.0 - Math.pow(0.99609375, var47.perChunk())) * ("minecraft:seagrass".equals(var18) ? 0.8 : 1.0);
                        this.plants
                           .add(
                              CMbyHNvHHS.NvqBXuBnof.scattered(
                                 BlockStateProvider.m_191382_("minecraft:kelp".equals(var18) ? Blocks.f_50575_ : Blocks.f_50037_), var53, var47.noise()
                              )
                           );
                        if (CrTqrOLcrt.EXACT_SEA_PLANTS) {
                           CrTqrOLcrt.FOLIAGE_FEATURES.add((PlacedFeature)var17.m_203334_());
                        }

                        if ("minecraft:kelp".equals(var18)) {
                           var1.m_203543_().ifPresent(CrTqrOLcrt.KELP_BY_FEATURE::add);
                        }

                        var20 = "sea plant";
                     }
                     break;
                  case "minecraft:sea_pickle":
                     CrTqrOLcrt.Parser.Placement var23 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                     double var24 = ((ConfiguredFeature)((PlacedFeature)var17.m_203334_()).f_191775_().m_203334_()).f_65378_() instanceof CountConfiguration var26
                        ? this.mLYaFWmGLh(var26.m_160725_())
                        : 1.0;
                     double var62 = 1.0 - Math.pow(0.99609375, var23.perChunk() * var24);
                     if (var62 > 0.0) {
                        this.plants.add(CMbyHNvHHS.NvqBXuBnof.scattered(BlockStateProvider.m_191382_(Blocks.f_50567_), var62, var23.noise()));
                        var20 = "sea plant";
                     }
               }

               List var38 = this.mrNOUhHtzK(((PlacedFeature)var17.m_203334_()).f_191775_(), 0);
               if (!var38.isEmpty()) {
                  CrTqrOLcrt.Parser.Placement var43 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                  var19 = var43.perChunk() <= 0.0 ? "dropped (tree w/o a count)" : "tree";
                  if (!(var43.perChunk() <= 0.0)) {
                     var11 = Math.max(var11, var43.waterDepth());

                     for (CrTqrOLcrt.Parser.Weighted var55 : var38) {
                        var8 |= var55.shape().floats();
                        this.corals = this.corals | this.underWater.contains(var55.shape());
                        var3.add(var55.shape());
                        var4.add(var43.perChunk() * var55.chance());
                        var5.add(var43.lowest());
                        var6.add(var43.highest());
                        var7.add(var43.noise());
                        double var59 = var55.shape().canopyRadius();
                        var12 += var43.perChunk() * var55.chance() * Math.PI * var59 * var59;
                     }

                     ArrayList var51 = new ArrayList();
                     this.mDJXnZxhfW(((PlacedFeature)var17.m_203334_()).f_191775_(), 1.0, 0, var51);

                     for (Object[] var60 : var51) {
                        CMbyHNvHHS.NvqBXuBnof var65 = this.mpVmDGVvqe((CrTqrOLcrt.Parser.Patch)var60[0], var43.perChunk() * (Double)var60[1], var43.noise());
                        if (var65 != null) {
                           this.plants.add(var65.fromTrees());
                        }
                     }
                  }
               } else if ("minecraft:bamboo".equals(var18)) {
                  CrTqrOLcrt.Parser.Placement var42 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                  if (var42.perChunk() > 0.0) {
                     var19 = "bamboo";
                     double var49 = 1.0 - Math.pow(0.99609375, var42.perChunk());
                     this.plants.add(CMbyHNvHHS.NvqBXuBnof.scattered(BlockStateProvider.m_191382_(Blocks.f_50571_), var49, var42.noise()));
                     CrTqrOLcrt.FOLIAGE_FEATURES.add((PlacedFeature)var17.m_203334_());
                     if (((ConfiguredFeature)((PlacedFeature)var17.m_203334_()).f_191775_().m_203334_()).f_65378_() instanceof ProbabilityFeatureConfiguration var58
                        && var58.f_67859_ > 0.0F) {
                        this.groundDisks = new CZmjAVlhRC(var42.perChunk(), var58.f_67859_, var42.noise(), Blocks.f_50599_.m_49966_(), BlockTags.f_144274_);
                     }
                  }
               } else if (this.containers.contains(((PlacedFeature)var17.m_203334_()).f_191775_().m_203334_())) {
                  var19 = "container";
               } else {
                  String var41 = mpUAdvVNGU(((PlacedFeature)var17.m_203334_()).f_191775_());
                  int var48 = var41.indexOf(58);
                  var19 = "dropped (not painted: its mod)";
                  if (var48 <= 0 || !CrTqrOLcrt.fWrNnUleQr.contains(var41.substring(0, var48))) {
                     var19 = "dropped";
                     boolean var54 = var17.m_203543_().map(var0 -> !"minecraft".equals(var0.m_135782_().m_135827_())).orElse(true);
                     boolean var25 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ).onHeightmap();
                     if (!var41.startsWith("minecraft:") || (var54 || "minecraft:disk".equals(var41) || var25) && CrTqrOLcrt.fUSHSusuDF.contains(var41)) {
                        this.painting.add(var17);
                        this.paintingIsAMods = this.paintingIsAMods | !var41.startsWith("minecraft:");
                        var19 = "ground paint";
                     } else {
                        CrTqrOLcrt.Parser.Patch var63 = this.mrmLZPcUcC(var17);
                        if (var63 != null) {
                           CrTqrOLcrt.Parser.Placement var67 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                           CMbyHNvHHS.NvqBXuBnof var28 = this.mpVmDGVvqe(var63, var67.perChunk() * var67.open(var12), var67.noise());
                           if (var28 != null) {
                              this.plants.add(var28);
                              CrTqrOLcrt.FOLIAGE_FEATURES.add((PlacedFeature)var17.m_203334_());
                              var19 = "plants";
                           }
                        } else if (this.mhvbIMXjJd(var17, var12)) {
                           CrTqrOLcrt.FOLIAGE_FEATURES.add((PlacedFeature)var17.m_203334_());
                           var19 = "plants (selector)";
                        }
                     }
                  }
               }

               if (var19.startsWith("dropped") && var20 == null && var38.isEmpty()) {
                  CrTqrOLcrt.Parser.Placement var44 = this.placements.computeIfAbsent((PlacedFeature)var17.m_203334_(), this::mrCaHioDhQ);
                  if (var44.onHeightmap() && !var44.spread() && var44.perChunk() > 0.0) {
                     String var52 = var17.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse(var18);
                     List var57 = this.mRMsXkSOyZ(var52, (ConfiguredFeature<?, ?>)((PlacedFeature)var17.m_203334_()).f_191775_().m_203334_());

                     for (CrTqrOLcrt.Parser.Weighted var66 : var57) {
                        var3.add(var66.shape());
                        var4.add(var44.perChunk() * var66.chance());
                        var5.add(var44.lowest());
                        var6.add(var44.highest());
                        var7.add(var44.noise());
                     }

                     if (!var57.isEmpty()) {
                        var19 = "shape (grown by the game)";
                     } else {
                        var19 = "dropped (" + this.whyNot.getOrDefault(var52, "grew nothing") + ")";
                     }
                  }
               }

               String var45 = var20 != null ? var20 : var19;
               var17.m_203543_().ifPresent(var2x -> CrTqrOLcrt.HANDLED.put(var2x.m_135782_().toString(), var45 + " [" + var18 + "]"));
            }
         }

         RandomSource var29 = RandomSource.m_216335_(0L);

         for (CMbyHNvHHS.NvqBXuBnof var32 : this.plants) {
            BlockState var33 = CMbyHNvHHS.mjRdIkzHYH(var32.provider(), var29, BlockPos.f_121853_);
            if (var33.m_60713_(Blocks.f_50575_) || var33.m_60713_(Blocks.f_50576_)) {
               var10 = true;
               var1.m_203543_().ifPresent(CrTqrOLcrt.KELP_BY_FEATURE::add);
            }
         }

         this.water = new CrTqrOLcrt.Water(var8, var9, var10, this.corals, var11);
         if (var3.isEmpty()) {
            return null;
         }

         double var31 = 0.0;
         double[] var34 = new double[var4.size()];

         for (int var35 = 0; var35 < var34.length; var35++) {
            var34[var35] = (Double)var4.get(var35);
            var31 += var34[var35];
         }

         CMbyHNvHHS.NeKLDOdVWW var36 = null;
         double var37 = 0.0;

         for (int var39 = 0; var39 < var7.size(); var39++) {
            CMbyHNvHHS.NeKLDOdVWW var46 = (CMbyHNvHHS.NeKLDOdVWW)var7.get(var39);
            if (var46 != null) {
               if (var36 != null && !var36.equals(var46)) {
                  var36 = null;
                  var37 = 0.0;
                  break;
               }

               var36 = var46;
               var37 += var4.get(var39);
            }
         }

         double var40 = var4.stream().mapToDouble(Double::doubleValue).sum();
         if (var37 < var40 * 0.5) {
            var36 = null;
         }

         return var31 <= 0.0
            ? null
            : ChCnTdxhgr.NkkaCWtShD.of(
                  var31,
                  var3.toArray(new CdWbeBQrIi[0]),
                  var34,
                  var5.stream().mapToInt(Integer::intValue).toArray(),
                  var6.stream().mapToInt(Integer::intValue).toArray()
               )
               .withNoise(var36);
      }

      private double mzfqSZztOM(PlacementModifier var1) {
         for (ToDoubleFunction var3 : CrTqrOLcrt.MOD_COUNTS) {
            double var4 = var3.applyAsDouble(var1);
            if (!Double.isNaN(var4)) {
               return var4;
            }
         }

         return Double.NaN;
      }

      private CrTqrOLcrt.Parser.Placement mrCaHioDhQ(PlacedFeature var1) {
         double var2 = 1.0;
         boolean var4 = false;
         boolean var5 = false;
         boolean var6 = false;
         boolean var7 = false;
         int[] var8 = null;
         CMbyHNvHHS.NeKLDOdVWW var9 = null;
         int var10 = -1;
         List var11 = var1.f_191776_();

         for (int var12 = 0; var12 < var11.size(); var12++) {
            JsonObject var13 = this.mcKDNCuSIu(PlacementModifier.f_191842_, (PlacementModifier)var11.get(var12));
            if (var13 != null) {
               String var14 = mFesSzrsJW(var13, "type");
               if ("minecraft:random_offset".equals(var14)
                  || "minecraft:count".equals(var14)
                     && var12 + 1 < var11.size()
                     && "minecraft:random_offset"
                        .equals(String.valueOf(BuiltInRegistries.f_256986_.m_7981_(((PlacementModifier)var11.get(var12 + 1)).m_183327_())))) {
                  var6 = true;
                  break;
               }

               if (var14 != null && !var14.startsWith("minecraft:")) {
                  double var20 = this.mzfqSZztOM((PlacementModifier)var11.get(var12));
                  if (!Double.isNaN(var20)) {
                     var2 *= var20;
                  }
               } else {
                  switch (var14) {
                     case "minecraft:count":
                     case "minecraft:count_on_every_layer":
                        var2 *= this.mdoRJWeggk(var13.get("count"), 1.0);
                        break;
                     case "minecraft:rarity_filter":
                        var2 /= Math.max(1, mYMFPiqsbj(var13, "chance", 1));
                        break;
                     case "minecraft:noise_based_count":
                        double var21 = this.mZOmyHWcKs(var13);
                        var2 *= var21;
                        var9 = new CMbyHNvHHS.NeKLDOdVWW(
                           false,
                           0.0,
                           0,
                           0,
                           mUTjkeYZGl(var13, "noise_to_count_ratio", 0.0),
                           Math.max(1.0E-6, mUTjkeYZGl(var13, "noise_factor", 1.0)),
                           mUTjkeYZGl(var13, "noise_offset", 0.0),
                           var21
                        );
                        break;
                     case "minecraft:noise_threshold_count":
                        double var17 = this.mrbnChrZqM(var13);
                        var2 *= var17;
                        var9 = new CMbyHNvHHS.NeKLDOdVWW(
                           true,
                           mUTjkeYZGl(var13, "noise_level", 0.0),
                           (int)mUTjkeYZGl(var13, "below_noise", 0.0),
                           (int)mUTjkeYZGl(var13, "above_noise", 0.0),
                           0.0,
                           1.0,
                           0.0,
                           var17
                        );
                        break;
                     case "minecraft:heightmap":
                        var5 = true;
                        var4 = true;
                        var7 = CrTqrOLcrt.fRAUfZXBZH.contains(mFesSzrsJW(var13, "heightmap"));
                        break;
                     case "minecraft:environment_scan":
                        var4 = true;
                        break;
                     case "minecraft:height_range":
                        if (!var4) {
                           var8 = this.mVBrOOveRS(var13.get("height"));
                        }
                        break;
                     case "minecraft:surface_water_depth_filter":
                        var10 = Math.max(0, mYMFPiqsbj(var13, "max_water_depth", 0));
                  }
               }
            }
         }

         if (var8 == null) {
            return new CrTqrOLcrt.Parser.Placement(var2, Integer.MIN_VALUE, Integer.MAX_VALUE, var9, var10, var5, var6, var7);
         }

         double var19 = var2 / Math.max(1, var8[1] - var8[0] + 1);
         return new CrTqrOLcrt.Parser.Placement(var19, var8[0] - this.minY, var8[1] - this.minY, var9, var10, var5, var6, var7);
      }

      private double mZOmyHWcKs(JsonObject var1) {
         double var2 = mUTjkeYZGl(var1, "noise_to_count_ratio", 0.0);
         double var4 = Math.max(1.0E-6, mUTjkeYZGl(var1, "noise_factor", 1.0));
         double var6 = mUTjkeYZGl(var1, "noise_offset", 0.0);
         double var8 = 0.0;

         for (int var10 = 0; var10 < 2048; var10++) {
            double var11 = Biome.f_47433_.m_75449_(mtJEwIvYZV(var10) / var4, mzUdHPoDlQ(var10) / var4, false);
            var8 += Math.max(0.0, Math.ceil((var11 + var6) * var2));
         }

         return var8 / 2048.0;
      }

      private double mrbnChrZqM(JsonObject var1) {
         double var2 = mUTjkeYZGl(var1, "noise_level", 0.0);
         double var4 = mUTjkeYZGl(var1, "below_noise", 0.0);
         double var6 = mUTjkeYZGl(var1, "above_noise", 0.0);
         double var8 = 0.0;

         for (int var10 = 0; var10 < 2048; var10++) {
            double var11 = Biome.f_47433_.m_75449_(mtJEwIvYZV(var10) / 200.0, mzUdHPoDlQ(var10) / 200.0, false);
            var8 += var11 < var2 ? var4 : var6;
         }

         return var8 / 2048.0;
      }

      private static double mtJEwIvYZV(int var0) {
         return var0 * 7919L % 200003L - 100000.0;
      }

      private static double mzUdHPoDlQ(int var0) {
         return var0 * 104729L % 200003L - 100000.0;
      }

      private int[] mVBrOOveRS(JsonElement var1) {
         if (var1 != null && var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("value")) {
               int var5 = this.anchor(var2.get("value"));
               return new int[]{var5, var5};
            } else if (var2.has("min_inclusive") && var2.has("max_inclusive")) {
               int var3 = this.anchor(var2.get("min_inclusive"));
               int var4 = this.anchor(var2.get("max_inclusive"));
               return new int[]{Math.min(var3, var4), Math.max(var3, var4)};
            } else {
               return null;
            }
         } else {
            return null;
         }
      }

      private int anchor(JsonElement var1) {
         if (var1 != null && var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("absolute")) {
               return var2.get("absolute").getAsInt();
            } else if (var2.has("above_bottom")) {
               return this.minY + var2.get("above_bottom").getAsInt();
            } else {
               return var2.has("below_top") ? this.maxY - 1 - var2.get("below_top").getAsInt() : this.minY;
            }
         } else {
            return this.minY;
         }
      }

      private List<CrTqrOLcrt.Parser.Weighted> mrNOUhHtzK(Holder<ConfiguredFeature<?, ?>> var1, int var2) {
         if (var2 > 6) {
            return List.of();
         }

         Optional var3 = var1.m_203543_();
         if (var3.isPresent() && "minecraft".equals(((ResourceKey)var3.get()).m_135782_().m_135827_())) {
            CFJEmhErmA var4 = CrTqrOLcrt.fhgBsURkAz.get(((ResourceKey)var3.get()).m_135782_().m_135815_());
            if (var4 != null) {
               this.vanillaKinds.add(var4);
               return List.of(new CrTqrOLcrt.Parser.Weighted(var4, 1.0));
            }
         }

         ConfiguredFeature var14 = (ConfiguredFeature)var1.m_203334_();
         List var5 = this.shapes.get(var14);
         if (var5 != null) {
            return var5;
         }

         String var6 = var3.<String>map(var0 -> var0.m_135782_().toString()).orElse("an inline tree");
         String var7 = String.valueOf(BuiltInRegistries.f_256810_.m_7981_(var14.f_65377_()));

         List var8 = switch (var7) {
            case "minecraft:tree" -> this.tree(var6, var14, (TreeConfiguration)var14.f_65378_());
            case "minecraft:random_selector" -> this.selector((RandomFeatureConfiguration)var14.f_65378_(), var2);
            case "minecraft:simple_random_selector" -> this.mRcbnWJIVA(((SimpleRandomFeatureConfiguration)var14.f_65378_()).f_68090_, var2);
            case "minecraft:random_boolean_selector" -> this.miKHZQGPxA((RandomBooleanFeatureConfiguration)var14.f_65378_(), var2);
            case "minecraft:iceberg" -> {
               CFJEmhErmA var15 = var14.f_65378_() instanceof BlockStateConfiguration var12 && var12.f_67547_.m_60713_(Blocks.f_50568_)
                  ? CFJEmhErmA.BLUE_ICEBERG
                  : CFJEmhErmA.ICEBERG;
               this.vanillaKinds.add(var15);
               yield List.of(new CrTqrOLcrt.Parser.Weighted(var15, 1.0));
            }
            case "minecraft:huge_red_mushroom" -> List.of(new CrTqrOLcrt.Parser.Weighted(CFJEmhErmA.RED_MUSHROOM, 1.0));
            case "minecraft:huge_brown_mushroom" -> List.of(new CrTqrOLcrt.Parser.Weighted(CFJEmhErmA.BROWN_MUSHROOM, 1.0));
            case "minecraft:huge_fungus", "minecraft:chorus_plant" -> this.mRMsXkSOyZ(var6, var14);
            case "minecraft:coral_tree", "minecraft:coral_claw", "minecraft:coral_mushroom" -> this.mIikZwBFAu(var6, var14);
            default -> {
               if (var7.startsWith("minecraft:")) {
                  yield List.of();
               } else {
                  List var11 = this.mbLhnYiHdA(var14, var2);
                  if (var11 != null) {
                     this.containers.add(var14);
                     yield var11;
                  } else {
                     yield this.muFSYKEpjf(var6, var7, var14);
                  }
               }
            }
         };
         this.shapes.put(var14, var8);
         return var8;
      }

      private List<CrTqrOLcrt.Parser.Weighted> selector(RandomFeatureConfiguration var1, int var2) {
         ArrayList var3 = new ArrayList();
         double var4 = 1.0;

         for (WeightedPlacedFeature var7 : var1.f_67882_) {
            double var8 = var4 * var7.f_191173_;

            for (CrTqrOLcrt.Parser.Weighted var11 : this.mrNOUhHtzK(((PlacedFeature)var7.f_191172_.m_203334_()).f_191775_(), var2 + 1)) {
               var3.add(new CrTqrOLcrt.Parser.Weighted(var11.shape(), var11.chance() * var8));
            }

            var4 *= 1.0 - var7.f_191173_;
         }

         for (CrTqrOLcrt.Parser.Weighted var13 : this.mrNOUhHtzK(((PlacedFeature)var1.f_67883_.m_203334_()).f_191775_(), var2 + 1)) {
            var3.add(new CrTqrOLcrt.Parser.Weighted(var13.shape(), var13.chance() * var4));
         }

         return var3;
      }

      private List<CrTqrOLcrt.Parser.Weighted> miKHZQGPxA(RandomBooleanFeatureConfiguration var1, int var2) {
         ArrayList var3 = new ArrayList();

         for (Holder var5 : List.of(var1.f_67868_, var1.f_67869_)) {
            for (CrTqrOLcrt.Parser.Weighted var7 : this.mrNOUhHtzK(((PlacedFeature)var5.m_203334_()).f_191775_(), var2 + 1)) {
               var3.add(new CrTqrOLcrt.Parser.Weighted(var7.shape(), var7.chance() / 2.0));
            }
         }

         return var3;
      }

      private List<CrTqrOLcrt.Parser.Weighted> mRcbnWJIVA(HolderSet<PlacedFeature> var1, int var2) {
         ArrayList var3 = new ArrayList();
         int var4 = var1.m_203632_();

         for (Holder var6 : var1) {
            for (CrTqrOLcrt.Parser.Weighted var8 : this.mrNOUhHtzK(((PlacedFeature)var6.m_203334_()).f_191775_(), var2 + 1)) {
               var3.add(new CrTqrOLcrt.Parser.Weighted(var8.shape(), var8.chance() / var4));
            }
         }

         return var3;
      }

      private List<CrTqrOLcrt.Parser.Weighted> tree(String var1, ConfiguredFeature<?, ?> var2, TreeConfiguration var3) {
         BlockState var4 = this.state(var3.f_68185_);
         BlockState var5 = this.state(var3.f_161213_);
         JsonObject var6 = this.mcKDNCuSIu(TrunkPlacer.f_70262_, var3.f_68190_);
         JsonObject var7 = this.mcKDNCuSIu(FoliagePlacer.f_68519_, var3.f_68189_);
         if (var4 != null && var5 != null && var6 != null && var7 != null) {
            int var8 = mYMFPiqsbj(var6, "base_height", 4);
            int var9 = mYMFPiqsbj(var6, "height_rand_a", 0) + mYMFPiqsbj(var6, "height_rand_b", 0);
            double var10 = var8 + var9 / 2.0;
            double var12 = this.mdoRJWeggk(var7.get("radius"), 2.0);
            String var14 = mFesSzrsJW(var6, "type");
            String var15 = mFesSzrsJW(var7, "type");
            CFJEmhErmA.Profile var16;
            double var17;
            double var19;
            switch (var15) {
               case "minecraft:acacia_foliage_placer":
                  var16 = CFJEmhErmA.Profile.PLATE;
                  var17 = var12 + 1.0;
                  var19 = 2.0;
                  break;
               case "minecraft:spruce_foliage_placer":
                  var16 = CFJEmhErmA.Profile.CONE;
                  var17 = var12 + 1.0;
                  var19 = Math.max(3.0, var10 - this.mdoRJWeggk(var7.get("trunk_height"), 1.0));
                  break;
               case "minecraft:pine_foliage_placer":
                  var16 = CFJEmhErmA.Profile.CONE;
                  var17 = var12 + 0.5;
                  var19 = this.mdoRJWeggk(var7.get("height"), 3.0);
                  break;
               case "minecraft:mega_pine_foliage_placer":
                  var16 = CFJEmhErmA.Profile.CONE;
                  var17 = var12 + 2.5;
                  var19 = this.mdoRJWeggk(var7.get("crown_height"), 13.0);
                  break;
               case "minecraft:fancy_foliage_placer":
                  var16 = CFJEmhErmA.Profile.BLOB;
                  var17 = var12 + 2.5;
                  var19 = this.mdoRJWeggk(var7.get("height"), 4.0) + 2.0;
                  break;
               case "minecraft:dark_oak_foliage_placer":
                  var16 = CFJEmhErmA.Profile.BLOB;
                  var17 = var12 + 2.0;
                  var19 = 4.0;
                  break;
               case "minecraft:random_spread_foliage_placer":
                  var16 = CFJEmhErmA.Profile.BLOB;
                  var17 = var12;
                  var19 = this.mdoRJWeggk(var7.get("foliage_height"), 3.0) + 1.0;
                  break;
               case "minecraft:cherry_foliage_placer":
                  var16 = CFJEmhErmA.Profile.BLOB;
                  var17 = var12 + 1.0;
                  var19 = this.mdoRJWeggk(var7.get("height"), 5.0);
                  break;
               default:
                  var16 = CFJEmhErmA.Profile.BLOB;
                  var17 = var12 + 0.5;
                  double var23 = var7.has("height")
                     ? this.mdoRJWeggk(var7.get("height"), 3.0)
                     : (
                        var7.has("foliage_height")
                           ? this.mdoRJWeggk(var7.get("foliage_height"), 3.0)
                           : (var7.has("crown_height") ? this.mdoRJWeggk(var7.get("crown_height"), 3.0) : 3.0)
                     );
                  var19 = var23 + 1.0;
            }

            switch (var14) {
               case "minecraft:fancy_trunk_placer":
                  var19 = Math.max(var19, var10 * 0.55);
                  var17 = Math.max(var17, var12 + 2.5);
                  break;
               case "minecraft:upwards_branching_trunk_placer":
                  var19 = Math.max(var19, var10 * 0.45);
                  break;
               case "minecraft:dark_oak_trunk_placer":
                  var16 = CFJEmhErmA.Profile.PLATE;
                  var17 = Math.max(var17, var12 + 2.0);
                  var19 = Math.max(var19, 3.0);
                  break;
               case "minecraft:cherry_trunk_placer":
                  var16 = CFJEmhErmA.Profile.PLATE;
                  var17 = Math.max(var17, var12 + 1.0);
                  break;
               case "minecraft:giant_trunk_placer":
               case "minecraft:mega_jungle_trunk_placer":
                  var17 = Math.max(var17, var12 + 1.5);
                  if (var14.endsWith("mega_jungle_trunk_placer")) {
                     var19 = Math.max(var19, var10 * 0.4);
                  }
            }

            this.parsedKinds++;
            CmxlumFoWu var26 = mtKrvQbIDS(var1, var4, var5, var8, var9, var16, var17, var19);
            CrTqrOLcrt.Parser.Grown var28 = this.mWJiNHlMSA(var1, var2, CrTqrOLcrt.Parser.Accept.ANYTHING);
            return List.of(new CrTqrOLcrt.Parser.Weighted(var28 != null ? var26.grownInto(var28.captures()) : var26, 1.0));
         } else {
            return List.of();
         }
      }

      private static CmxlumFoWu mtKrvQbIDS(
         String var0, BlockState var1, BlockState var2, double var3, int var5, CFJEmhErmA.Profile var6, double var7, double var9
      ) {
         int var11 = var6 == CFJEmhErmA.Profile.BLOB ? (int)Math.round(Math.max(2.0, (var9 + 1.0) / 1.4)) : (int)Math.round(Math.max(1.0, var9));
         int var12 = (int)Math.round(Math.max(1.0, var3 + 1.0 - var11));
         return new CmxlumFoWu(var0, var1, var2, var12, var5, (float)Math.min(8.0, var7), Math.min(30, var11), var6, null);
      }

      private boolean mbwEtAuHLL(ConfiguredFeature<?, ?> var1, long var2, CnXxypmTFe.NsuxRlWsva var4) {
         CnXxypmTFe.NsuxRlWsva var5 = CnXxypmTFe.grow(var1, this.biome, var2, this.ground, this.world, fVfZKKjOLj);
         if (var5 != null && !var5.isEmpty() && var5.positions().size() == var4.positions().size()) {
            BlockPos var6 = mjCbWpyqPy(var4.positions());
            BlockPos var7 = mjCbWpyqPy(var5.positions());

            for (int var8 = 0; var8 < var4.positions().size(); var8++) {
               if (!var4.positions().get(var8).m_121996_(var6).equals(var5.positions().get(var8).m_121996_(var7))) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }

      private static BlockPos mjCbWpyqPy(List<BlockPos> var0) {
         int var1 = Integer.MAX_VALUE;
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;

         for (BlockPos var5 : var0) {
            var1 = Math.min(var1, var5.m_123341_());
            var2 = Math.min(var2, var5.m_123342_());
            var3 = Math.min(var3, var5.m_123343_());
         }

         return new BlockPos(var1, var2, var3);
      }

      private void mDJXnZxhfW(Holder<ConfiguredFeature<?, ?>> var1, double var2, int var4, List<Object[]> var5) {
         if (var4 <= 6 && !(var2 <= 0.0)) {
            FeatureConfiguration var6 = ((ConfiguredFeature)var1.m_203334_()).f_65378_();
            if (!(var6 instanceof TreeConfiguration var7)) {
               if (var6 instanceof RandomFeatureConfiguration var8) {
                  double var10 = 1.0;

                  for (WeightedPlacedFeature var13 : var8.f_67882_) {
                     this.mDJXnZxhfW(((PlacedFeature)var13.f_191172_.m_203334_()).f_191775_(), var2 * var10 * var13.f_191173_, var4 + 1, var5);
                     var10 *= 1.0 - var13.f_191173_;
                  }

                  this.mDJXnZxhfW(((PlacedFeature)var8.f_67883_.m_203334_()).f_191775_(), var2 * var10, var4 + 1, var5);
               } else if (var6 instanceof SimpleRandomFeatureConfiguration var9) {
                  int var14 = var9.f_68090_.m_203632_();

                  for (Holder var15 : var9.f_68090_) {
                     this.mDJXnZxhfW(((PlacedFeature)var15.m_203334_()).f_191775_(), var2 / var14, var4 + 1, var5);
                  }
               }
            }
         }
      }

      private CMbyHNvHHS.NvqBXuBnof mpVmDGVvqe(CrTqrOLcrt.Parser.Patch var1, double var2, CMbyHNvHHS.NeKLDOdVWW var4) {
         if (!(var2 <= 0.0) && !(var1.columns() <= 0.0)) {
            double var5 = Math.max(1, var1.side());
            double var7 = var5 * var5;
            double var9 = var2 * var7 / 256.0;
            CMbyHNvHHS.NvqBXuBnof var11 = var9 >= 1.0
               ? CMbyHNvHHS.NvqBXuBnof.scattered(var1.provider(), Math.min(1.0, var1.columns() * var2 / 256.0), var4)
               : CMbyHNvHHS.NvqBXuBnof.patched(var1.provider(), (int)var5, var9, Math.min(1.0, var1.columns() / var7), var4);
            return var1.needs() == null ? var11 : var11.with(var1.needs());
         } else {
            return null;
         }
      }

      private CrTqrOLcrt.Parser.Patch mgBeXkgAAb(NetherForestVegetationConfig var1) {
         int var2 = Math.max(1, var1.f_191259_);
         int var3 = Math.max(1, var1.f_191260_);
         double var4 = mTUCUlmecY(var2);
         double var6 = var4 * var4;
         double var8 = (double)var2 * var2 / var3;
         double var10 = var6 <= 1.0 ? Math.min(1.0, var8) : var6 * (1.0 - Math.pow(1.0 - 1.0 / var6, var8));
         return new CrTqrOLcrt.Parser.Patch(var1.f_67540_, var10, 2 * (var2 - 1) + 1);
      }

      private static double mTUCUlmecY(int var0) {
         double var1 = 0.0;

         for (int var3 = -(var0 - 1); var3 <= var0 - 1; var3++) {
            double var4 = (var0 - Math.abs(var3)) / ((double)var0 * var0);
            var1 += var4 * var4;
         }

         return 1.0 / var1;
      }

      private boolean mhvbIMXjJd(Holder<PlacedFeature> var1, double var2) {
         FeatureConfiguration var4 = ((ConfiguredFeature)((PlacedFeature)var1.m_203334_()).f_191775_().m_203334_()).f_65378_();
         ArrayList var5 = new ArrayList();
         if (var4 instanceof SimpleRandomFeatureConfiguration var7) {
            int var9 = var7.f_68090_.m_203632_();

            for (Holder var11 : var7.f_68090_) {
               var5.add(new Object[]{var11, 1.0 / var9});
            }
         } else if (var4 instanceof RandomFeatureConfiguration var8) {
            double var16 = 1.0;

            for (WeightedPlacedFeature var12 : var8.f_67882_) {
               var5.add(new Object[]{var12.f_191172_, var16 * var12.f_191173_});
               var16 *= 1.0 - var12.f_191173_;
            }

            var5.add(new Object[]{var8.f_67883_, var16});
         } else {
            if (!(var4 instanceof RandomBooleanFeatureConfiguration var6)) {
               return false;
            }

            var5.add(new Object[]{var6.f_67868_, 0.5});
            var5.add(new Object[]{var6.f_67869_, 0.5});
         }

         CrTqrOLcrt.Parser.Placement var14 = this.placements.computeIfAbsent((PlacedFeature)var1.m_203334_(), this::mrCaHioDhQ);
         boolean var15 = false;

         for (Object[] var18 : var5) {
            Holder var20 = (Holder)var18[0];
            CrTqrOLcrt.Parser.Patch var21 = this.mLySaXPQzS(var20, 1);
            if (var21 != null) {
               CMbyHNvHHS.NvqBXuBnof var13 = this.mpVmDGVvqe(var21, var14.perChunk() * var14.open(var2) * (Double)var18[1], var14.noise());
               if (var13 != null) {
                  this.plants.add(var13);
                  var15 = true;
               }
            }
         }

         return var15;
      }

      private CrTqrOLcrt.Parser.Patch mrmLZPcUcC(Holder<PlacedFeature> var1) {
         ConfiguredFeature var2 = (ConfiguredFeature)((PlacedFeature)var1.m_203334_()).f_191775_().m_203334_();
         if (this.patches.containsKey(var2)) {
            return this.patches.get(var2);
         }

         CrTqrOLcrt.Parser.Patch var3 = this.mFGIiOKfyB(var1);
         this.patches.put(var2, var3);
         return var3;
      }

      private CrTqrOLcrt.Parser.Patch mFGIiOKfyB(Holder<PlacedFeature> var1) {
         return this.mLySaXPQzS(var1, 0);
      }

      private CrTqrOLcrt.Parser.Patch mLySaXPQzS(Holder<PlacedFeature> var1, int var2) {
         if (var2 > 8) {
            return null;
         }

         List var3 = ((PlacedFeature)var1.m_203334_()).f_191776_();
         ArrayList var4 = new ArrayList(var3.size());
         int var5 = -1;

         for (PlacementModifier var7 : var3) {
            JsonObject var8 = this.mcKDNCuSIu(PlacementModifier.f_191842_, var7);
            if (var5 < 0 && var8 != null && "minecraft:random_offset".equals(mFesSzrsJW(var8, "type"))) {
               var5 = var4.size();
            }

            var4.add(var8);
         }

         int var26 = var5;
         if (var5 > 0 && var4.get(var5 - 1) != null && "minecraft:count".equals(mFesSzrsJW((JsonObject)var4.get(var5 - 1), "type"))) {
            var26 = var5 - 1;
         }

         int var27 = var5 < 0 ? var3.size() : var26;
         ArrayList var28 = new ArrayList();

         for (int var9 = 0; var9 < var3.size(); var9++) {
            JsonObject var10 = (JsonObject)var4.get(var9);
            if (var10 != null && "minecraft:block_predicate_filter".equals(mFesSzrsJW(var10, "type")) && var10.get("predicate") != null) {
               BlockPredicate.f_190392_.parse(this.ops, var10.get("predicate")).result().ifPresent(var28::add);
            }
         }

         for (int var29 = 0; var29 < var27; var29++) {
            String var32 = String.valueOf(BuiltInRegistries.f_256986_.m_7981_(((PlacementModifier)var3.get(var29)).m_183327_()));
            if (fmQlncoDKD.contains(var32) && !"minecraft:block_predicate_filter".equals(var32)) {
               return null;
            }
         }

         for (int var30 = var27; var30 < var3.size(); var30++) {
            String var33 = String.valueOf(BuiltInRegistries.f_256986_.m_7981_(((PlacementModifier)var3.get(var30)).m_183327_()));
            if (!fOtpJTQBgS.contains(var33)) {
               return null;
            }
         }

         FeatureConfiguration var31 = ((ConfiguredFeature)((PlacedFeature)var1.m_203334_()).f_191775_().m_203334_()).f_65378_();
         CrTqrOLcrt.Parser.Patch var34;
         if (var31 instanceof NetherForestVegetationConfig var12) {
            var34 = this.mgBeXkgAAb(var12);
         } else {
            if (var31 instanceof RandomPatchConfiguration var36) {
               CrTqrOLcrt.Parser.Patch var40 = this.mLySaXPQzS(var36.f_191304_(), var2 + 1);
               if (var40 == null) {
                  return null;
               }

               int var42 = var36.f_191302_() + 1;
               double var45 = mTUCUlmecY(var42);
               double var19 = var45 * var45;
               double var21 = (double)var36.f_67907_() / (var36.f_191303_() + 1);
               double var23 = var19 <= 1.0 ? Math.min(1.0, var21) : var19 * (1.0 - Math.pow(1.0 - 1.0 / var19, var21));
               CMbyHNvHHS.NQTmNkPkoZ var25 = var40.needs() != null ? var40.needs().mHzluatVSM(var28) : (var28.isEmpty() ? null : this.needs(var28, 1, 1));
               return new CrTqrOLcrt.Parser.Patch(var40.provider(), var23 * var40.columns(), 2 * var36.f_191302_() + 1, var25);
            }

            if (var31 instanceof BlockColumnConfiguration var14 && !var14.f_191207_().isEmpty()) {
               int var38 = 0;
               int var41 = 0;

               for (Layer var46 : var14.f_191207_()) {
                  var38 += var46.f_191234_().m_142739_();
                  var41 += var46.f_191234_().m_142737_();
               }

               var34 = new CrTqrOLcrt.Parser.Patch(((Layer)var14.f_191207_().get(0)).f_191235_(), 1.0, 1, this.needs(var28, var38, var41));
            } else {
               if (!(var31 instanceof SimpleBlockConfiguration var11)) {
                  return null;
               }

               if (!var28.isEmpty()) {
                  var34 = new CrTqrOLcrt.Parser.Patch(var11.f_68069_(), 1.0, 1, this.needs(var28, 1, 1));
               } else {
                  BlockStateProvider var15 = var11.f_68069_();
                  RandomSource var16 = RandomSource.m_216335_(0L);
                  boolean var17 = false;

                  for (int var18 = 0; var18 < 8 && !var17; var18++) {
                     var16.m_188584_(var18 * -7046029254386353131L);
                     var17 = CMbyHNvHHS.mGvplzdVjk(CMbyHNvHHS.mjRdIkzHYH(var15, var16, new BlockPos(var18 * 977, this.groundY, var18 * 1289)));
                  }

                  var34 = !var17 ? null : new CrTqrOLcrt.Parser.Patch(var15, 1.0, 1);
               }
            }
         }

         if (var34 != null && var5 >= 0) {
            JsonObject var35 = (JsonObject)var4.get(var5);
            int var13 = mTOvBqAPFX(var35.get("xz_spread"));
            int var37 = mTOvBqAPFX(var35.get("y_spread"));
            double var39 = var26 < var5 ? this.mdoRJWeggk(((JsonObject)var4.get(var26)).get("count"), 1.0) : 1.0;
            int var44 = var13 + 1;
            double var47 = mTUCUlmecY(var44);
            double var20 = var47 * var47;
            double var22 = var39 / (var37 + 1);
            double var24 = var20 <= 1.0 ? Math.min(1.0, var22) : var20 * (1.0 - Math.pow(1.0 - 1.0 / var20, var22));
            return new CrTqrOLcrt.Parser.Patch(var34.provider(), var24 * var34.columns(), 2 * var13 + 1, var34.needs());
         } else {
            return var34;
         }
      }

      private CMbyHNvHHS.NQTmNkPkoZ needs(List<BlockPredicate> var1, int var2, int var3) {
         BlockPredicate var4 = var1.isEmpty() ? null : (var1.size() == 1 ? (BlockPredicate)var1.get(0) : BlockPredicate.m_190412_(var1));
         return new CMbyHNvHHS.NQTmNkPkoZ(var4, this.biome, this.world, var2, var3);
      }

      private static int mTOvBqAPFX(JsonElement var0) {
         if (var0 != null && !var0.isJsonNull()) {
            if (var0.isJsonPrimitive()) {
               return Math.abs(var0.getAsInt());
            }

            JsonObject var1 = var0.getAsJsonObject();
            int var2 = 0;

            for (String var6 : new String[]{"max", "max_inclusive", "value", "min", "min_inclusive"}) {
               if (var1.has(var6) && var1.get(var6).isJsonPrimitive()) {
                  var2 = Math.max(var2, Math.abs(var1.get(var6).getAsInt()));
               }
            }

            return var2;
         } else {
            return 0;
         }
      }

      private CrTqrOLcrt.Parser.Grown mWJiNHlMSA(String var1, ConfiguredFeature<?, ?> var2, CrTqrOLcrt.Parser.Accept var3) {
         ArrayList var4 = new ArrayList();
         HashMap var5 = new HashMap();
         HashMap var6 = new HashMap();
         HashMap var7 = new HashMap();
         int var8 = 0;
         boolean var9 = var3 == CrTqrOLcrt.Parser.Accept.UNDER_WATER;

         for (int var10 = 0; var10 < (var9 ? 16 : 3); var10++) {
            long var11 = var1.hashCode() * -7046029254386353131L + var10;
            CnXxypmTFe.NsuxRlWsva var13 = var9
               ? CnXxypmTFe.growUnderWater(var2, this.biome, var11, this.world)
               : CnXxypmTFe.grow(var2, this.biome, var11, this.ground, this.world);
            if (var13 != null && !var13.isEmpty()) {
               int var14 = 0;
               int var15 = 0;
               int var16 = 0;

               for (int var17 = 0; var17 < var13.states().size(); var17++) {
                  BlockState var18 = var13.states().get(var17);
                  BlockState var19 = var18.m_60734_().m_49966_();
                  var7.merge(var19, 1, Integer::sum);
                  var16 = Math.max(var16, var13.positions().get(var17).m_123342_() + 1);
                  if (var18.m_204336_(BlockTags.f_13106_)) {
                     var5.merge(var19, 1, Integer::sum);
                     var14++;
                  } else if (var18.m_204336_(BlockTags.f_13035_)) {
                     var6.merge(var19, 1, Integer::sum);
                     var15++;
                  }
               }

               boolean var24 = var14 > 0 && var15 > 0 && var16 >= 3;
               if (var4.isEmpty() && !var24 && !var9 && this.mbwEtAuHLL(var2, var11, var13)) {
                  this.whyNot.put(var1, "grew something with no trunk and canopy that differs with where it stands, so it paints ground");
                  return null;
               }

               if (var3 == CrTqrOLcrt.Parser.Accept.TREE_OR_TALL && (var14 == 0 || var15 == 0) && var16 < 3) {
                  this.whyNot.put(var1, "grew " + var16 + " blocks tall with " + var14 + " logs and " + var15 + " leaves, too small to draw");
                  return null;
               }

               CMlVTAbKUC var25 = CMlVTAbKUC.munYexQBFL(var1 + " #" + (var10 + 1), var13.positions(), var13.states());
               var4.add(var25);
               var8 = Math.max(var8, var25.mUHAdTymVC());
            }
         }

         if (var4.isEmpty()) {
            this.whyNot.put(var1, "placed nothing on any ground it was offered");
            return null;
         }

         double[] var20 = new double[var4.size()];

         for (int var21 = 0; var21 < var20.length; var21++) {
            var20[var21] = (double)(var21 + 1) / var20.length;
         }

         this.grownKinds++;
         BlockState var22 = mpeZqblhiE(var7);
         BlockState var12 = mpeZqblhiE(var5);
         BlockState var23 = mpeZqblhiE(var6);
         return new CrTqrOLcrt.Parser.Grown(
            new CzlsxHFkGH.NaFksecxuS(var4.toArray(new CMlVTAbKUC[0]), var20, var8), var12 != null ? var12 : var22, var23 != null ? var23 : var22
         );
      }

      private List<CrTqrOLcrt.Parser.Weighted> mIikZwBFAu(String var1, ConfiguredFeature<?, ?> var2) {
         CrTqrOLcrt.Parser.Grown var3 = this.mWJiNHlMSA(var1, var2, CrTqrOLcrt.Parser.Accept.UNDER_WATER);
         if (var3 == null) {
            return List.of();
         }

         CmxlumFoWu var4 = new CmxlumFoWu(var1, var3.log(), var3.leaves(), 1, 0, 1.0F, 1, CFJEmhErmA.Profile.BLOB, null);
         CmxlumFoWu var5 = var4.grownInto(var3.captures());
         this.underWater.add(var5);
         return List.of(new CrTqrOLcrt.Parser.Weighted(var5, 1.0));
      }

      private List<CrTqrOLcrt.Parser.Weighted> mRMsXkSOyZ(String var1, ConfiguredFeature<?, ?> var2) {
         CrTqrOLcrt.Parser.Grown var3 = this.mWJiNHlMSA(var1, var2, CrTqrOLcrt.Parser.Accept.ANYTHING);
         if (var3 == null) {
            return List.of();
         }

         CmxlumFoWu var4 = new CmxlumFoWu(var1, var3.log(), var3.leaves(), 1, 0, 1.0F, 1, CFJEmhErmA.Profile.BLOB, null);
         return List.of(new CrTqrOLcrt.Parser.Weighted(var4.grownInto(var3.captures()), 1.0));
      }

      private static BlockState mpeZqblhiE(Map<BlockState, Integer> var0) {
         BlockState var1 = null;
         int var2 = 0;

         for (Entry var4 : var0.entrySet()) {
            if ((Integer)var4.getValue() > var2) {
               var1 = (BlockState)var4.getKey();
               var2 = (Integer)var4.getValue();
            }
         }

         return var1;
      }

      private List<CrTqrOLcrt.Parser.Weighted> mbLhnYiHdA(ConfiguredFeature<?, ?> var1, int var2) {
         JsonObject var3 = this.mcKDNCuSIu(ConfiguredFeature.f_65373_, var1);
         if (var3 != null && var3.get("config") instanceof JsonObject var4) {
            ArrayList var18 = new ArrayList();
            JsonElement var6 = var4.get("features");
            if (var6 instanceof JsonArray) {
               for (JsonElement var8 : (JsonArray)var6) {
                  if (var8 instanceof JsonObject var9) {
                     var18.add(var9);
                  }
               }
            } else if (var4.has("feature")) {
               var18.add(var4);
            }

            if (var18.isEmpty()) {
               return null;
            }

            double var19 = 0.0;

            for (JsonObject var10 : var18) {
               var19 += this.mQYiFaBavq(var10);
            }

            ArrayList var21 = new ArrayList();

            for (JsonObject var11 : var18) {
               JsonObject var12 = var11.get("data") instanceof JsonObject var13 ? var13 : var11;
               Holder var23 = (Holder)ConfiguredFeature.f_65374_.parse(this.ops, var12.get("feature")).result().orElse(null);
               if (var23 != null) {
                  double var24 = var19 > 0.0 ? this.mQYiFaBavq(var11) / var19 : 1.0 / var18.size();

                  for (CrTqrOLcrt.Parser.Weighted var17 : this.mrNOUhHtzK(var23, var2 + 1)) {
                     var21.add(new CrTqrOLcrt.Parser.Weighted(var17.shape(), var17.chance() * var24));
                  }
               }
            }

            return var21;
         } else {
            return null;
         }
      }

      private double mQYiFaBavq(JsonObject var1) {
         return var1.get("weight") instanceof JsonPrimitive var2 && var2.isNumber() ? Math.max(0.0, var2.getAsDouble()) : 1.0;
      }

      private List<CrTqrOLcrt.Parser.Weighted> muFSYKEpjf(String var1, String var2, ConfiguredFeature<?, ?> var3) {
         CrTqrOLcrt.Parser.Grown var4 = this.mWJiNHlMSA(var1, var3, CrTqrOLcrt.Parser.Accept.TREE_OR_TALL);
         if (var4 != null) {
            this.foreignKinds++;
            CmxlumFoWu var26 = new CmxlumFoWu(var1, var4.log(), var4.leaves(), 1, 0, 1.0F, 1, CFJEmhErmA.Profile.BLOB, null);
            return List.of(new CrTqrOLcrt.Parser.Weighted(var26.grownInto(var4.captures()), 1.0));
         }

         JsonObject var5 = this.mcKDNCuSIu(ConfiguredFeature.f_65373_, var3);
         if (var5 != null && var5.get("config") instanceof JsonObject var6) {
            ArrayList var27 = new ArrayList();
            this.mGGKyAZGUy(var6, "", var27);
            BlockState var8 = mUzJENTBWn(var27, var0 -> var0.m_204336_(BlockTags.f_13106_), "trunk", "log", "stem");
            BlockState var9 = mUzJENTBWn(var27, var0 -> var0.m_204336_(BlockTags.f_13035_), "foliage", "leaves", "leaf");
            if (var8 != null && var9 != null) {
               JsonElement var10 = mTUhuiUQph(var6, "min_height");
               JsonElement var11 = mTUhuiUQph(var6, "max_height");
               JsonElement var12 = mTUhuiUQph(var6, "base_height");
               double var13;
               double var15;
               if (var10 != null || var11 != null) {
                  var13 = this.mdoRJWeggk(var10, this.mdoRJWeggk(var11, 5.0));
                  var15 = Math.max(var13, this.mdoRJWeggk(var11, var13));
               } else if (var12 != null) {
                  var13 = this.mdoRJWeggk(var12, 5.0);
                  var15 = var13 + this.mdoRJWeggk(mTUhuiUQph(var6, "height_rand_a"), 0.0) + this.mdoRJWeggk(mTUhuiUQph(var6, "height_rand_b"), 0.0);
               } else {
                  var13 = this.mdoRJWeggk(mTUhuiUQph(var6, "height", "trunk_height"), 5.0);
                  var15 = var13;
               }

               double var17 = (var13 + var15) / 2.0;
               CFJEmhErmA.Profile var19 = CrTqrOLcrt.mIelMYPsNO(var6);
               double var20;
               double var22;
               switch (var19) {
                  case CONE:
                     var20 = 1.0 + var17 * 0.15;
                     var22 = Math.max(3.0, var17 * 0.7);
                     break;
                  case PLATE:
                     var20 = 2.0 + var17 * 0.2;
                     var22 = 2.0;
                     break;
                  default:
                     var20 = 1.5 + var17 * 0.2;
                     var22 = Math.max(3.0, var17 * 0.45);
               }

               JsonElement var24 = mTUhuiUQph(var6, "max_leaves_radius", "leaves_radius", "foliage_radius", "radius");
               if (var24 != null) {
                  var20 = this.mdoRJWeggk(var24, var20 - 1.0) + 1.0;
               }

               JsonElement var25 = mTUhuiUQph(var6, "foliage_height", "leaf_layers", "crown_height");
               if (var25 != null) {
                  var22 = this.mdoRJWeggk(var25, var22 - 1.0) + 1.0;
               }

               if (this.mdoRJWeggk(mTUhuiUQph(var6, "trunk_width"), 1.0) >= 2.0) {
                  var20++;
               }

               this.foreignKinds++;
               return List.of(new CrTqrOLcrt.Parser.Weighted(mtKrvQbIDS(var1, var8, var9, var13, (int)Math.round(var15 - var13), var19, var20, var22), 1.0));
            } else {
               return List.of();
            }
         } else {
            return List.of();
         }
      }

      private void mGGKyAZGUy(JsonElement var1, String var2, List<CrTqrOLcrt.Parser.Named> var3) {
         if (var1.isJsonArray()) {
            for (JsonElement var5 : var1.getAsJsonArray()) {
               this.mGGKyAZGUy(var5, var2, var3);
            }
         } else if (var1.isJsonObject()) {
            JsonObject var7 = var1.getAsJsonObject();
            if (var7.get("Name") instanceof JsonPrimitive) {
               BlockState.f_61039_.parse(this.ops, var7).result().ifPresent(var2x -> var3.add(new CrTqrOLcrt.Parser.Named(var2, var2x)));
            } else {
               for (Entry var6 : var7.entrySet()) {
                  this.mGGKyAZGUy((JsonElement)var6.getValue(), var2 + "/" + (String)var6.getKey(), var3);
               }
            }
         }
      }

      private static BlockState mUzJENTBWn(List<CrTqrOLcrt.Parser.Named> var0, Predicate<BlockState> var1, String... var2) {
         BlockState var3 = null;

         for (CrTqrOLcrt.Parser.Named var5 : var0) {
            if (var1.test(var5.state())) {
               for (String var9 : var2) {
                  if (var5.path().contains(var9)) {
                     return var5.state();
                  }
               }

               if (var3 == null) {
                  var3 = var5.state();
               }
            }
         }

         return var3;
      }

      private static JsonElement mTUhuiUQph(JsonObject var0, String... var1) {
         ArrayDeque var2 = new ArrayDeque();
         var2.add(var0);

         while (!var2.isEmpty()) {
            JsonObject var3 = (JsonObject)var2.poll();

            for (String var7 : var1) {
               if (var3.has(var7)) {
                  return var3.get(var7);
               }
            }

            for (Entry var10 : var3.entrySet()) {
               JsonElement var11 = (JsonElement)var10.getValue();
               if (var11.isJsonObject()) {
                  var2.add(var11.getAsJsonObject());
               } else if (var11.isJsonArray()) {
                  for (JsonElement var8 : var11.getAsJsonArray()) {
                     if (var8.isJsonObject()) {
                        var2.add(var8.getAsJsonObject());
                     }
                  }
               }
            }
         }

         return null;
      }

      private static Set<String> mQTuXzFKuS(String var0) {
         HashSet var1 = new HashSet();

         for (String var5 : var0.toLowerCase(Locale.ROOT).split("[^a-z]+")) {
            if (!var5.isEmpty()) {
               var1.add(var5);
            }
         }

         return var1;
      }

      private static boolean mZMJvixNds(Set<String> var0, Set<String> var1) {
         for (String var3 : var1) {
            if (var0.contains(var3)) {
               return true;
            }
         }

         return false;
      }

      private BlockState state(BlockStateProvider var1) {
         HashMap var2 = new HashMap();
         BlockState var3 = null;
         int var4 = 0;

         for (int var5 = 0; var5 < 32; var5++) {
            BlockState var6;
            try {
               var6 = CMbyHNvHHS.mjRdIkzHYH(var1, this.random, BlockPos.f_121853_);
            } catch (RuntimeException var8) {
               return var3;
            }

            int var7 = var2.merge(var6, 1, Integer::sum);
            if (var7 > var4) {
               var3 = var6;
               var4 = var7;
            }
         }

         return var3;
      }

      private <T> JsonObject mcKDNCuSIu(Codec<T> var1, T var2) {
         return var1.encodeStart(this.ops, var2).result().filter(JsonElement::isJsonObject).<JsonObject>map(JsonElement::getAsJsonObject).orElse(null);
      }

      private double mLYaFWmGLh(IntProvider var1) {
         double var2 = 0.0;

         for (int var4 = 0; var4 < 2048; var4++) {
            var2 += var1.m_214085_(this.random);
         }

         return var2 / 2048.0;
      }

      private double mdoRJWeggk(JsonElement var1, double var2) {
         return var1 == null ? var2 : IntProvider.f_146531_.parse(this.ops, var1).result().map(var1x -> {
            double var2x = 0.0;

            for (int var4 = 0; var4 < 2048; var4++) {
               var2x += var1x.m_214085_(this.random);
            }

            return var2x / 2048.0;
         }).orElse(var2);
      }

      private static String mFesSzrsJW(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
      }

      private static int mYMFPiqsbj(JsonObject var0, String var1, int var2) {
         JsonElement var3 = var0.get(var1);
         return var3 != null && var3.isJsonPrimitive() ? var3.getAsInt() : var2;
      }

      private static double mUTjkeYZGl(JsonObject var0, String var1, double var2) {
         JsonElement var4 = var0.get(var1);
         return var4 != null && var4.isJsonPrimitive() ? var4.getAsDouble() : var2;
      }

      private enum Accept {
         ANYTHING,
         TREE_OR_TALL,
         UNDER_WATER;
      }

      private record Grown(CzlsxHFkGH.NaFksecxuS captures, BlockState log, BlockState leaves) {
      }

      private record Named(String path, BlockState state) {
      }

      private record Patch(BlockStateProvider provider, double columns, int side, CMbyHNvHHS.NQTmNkPkoZ needs) {
         Patch(BlockStateProvider var1, double var2, int var4) {
            this(var1, var2, var4, null);
         }
      }

      private record Placement(
         double perChunk, int lowest, int highest, CMbyHNvHHS.NeKLDOdVWW noise, int waterDepth, boolean onHeightmap, boolean spread, boolean overTrees
      ) {
         double open(double var1) {
            return this.overTrees ? Math.exp(-var1 / 256.0) : 1.0;
         }
      }

      private record Weighted(CdWbeBQrIi shape, double chance) {
      }
   }

   private record Read(
      ChCnTdxhgr.NkkaCWtShD rule, CrTqrOLcrt.Water water, List<Holder<PlacedFeature>> painting, boolean paintingIsAMods, CMbyHNvHHS.NPodjheKBF foliage
   ) {
   }

   public record Water(boolean bergs, boolean frozenTop, boolean kelp, boolean corals, int treeDepth) {
      static final CrTqrOLcrt.Water NONE = new CrTqrOLcrt.Water(false, false, false, false, 0);

      public boolean any() {
         return this.bergs || this.frozenTop || this.kelp || this.corals || this.treeDepth > 0;
      }
   }
}
