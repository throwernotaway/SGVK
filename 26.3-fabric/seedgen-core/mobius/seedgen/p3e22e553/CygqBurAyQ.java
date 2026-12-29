package mobius.seedgen.p3e22e553;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import java.lang.reflect.Field;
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
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.random.WeightedList.Builder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.BambooFeature;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.IcebergFeature;
import net.minecraft.world.level.levelgen.feature.RandomBooleanSelectorFeature;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.SimpleRandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.WeightedRandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature.Layer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class CygqBurAyQ {
   public static final List<ToDoubleFunction<PlacementModifier>> MOD_COUNTS = new CopyOnWriteArrayList<>();
   private static final String VANILLA = "minecraft";
   private static final int fIjkmGGwbk = 6;
   private static final int fsfgoyXQDa = 2048;
   private static final float fEZNWbLvwV = 8.0F;
   private static final int fxyKvZyvzO = 30;
   private static final Map<String, CtEjngfolQ> frdDenttsd = Map.ofEntries(
      Map.entry("oak", CtEjngfolQ.OAK),
      Map.entry("oak_bees_0002", CtEjngfolQ.OAK),
      Map.entry("oak_bees_002", CtEjngfolQ.OAK),
      Map.entry("oak_bees_005", CtEjngfolQ.OAK),
      Map.entry("fancy_oak", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_bees", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_bees_0002", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_bees_002", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_bees_005", CtEjngfolQ.OAK),
      Map.entry("birch", CtEjngfolQ.BIRCH),
      Map.entry("birch_bees_0002", CtEjngfolQ.BIRCH),
      Map.entry("birch_bees_002", CtEjngfolQ.BIRCH),
      Map.entry("birch_bees_005", CtEjngfolQ.BIRCH),
      Map.entry("super_birch_bees", CtEjngfolQ.BIRCH),
      Map.entry("super_birch_bees_0002", CtEjngfolQ.BIRCH),
      Map.entry("spruce", CtEjngfolQ.SPRUCE),
      Map.entry("pine", CtEjngfolQ.SPRUCE),
      Map.entry("mega_spruce", CtEjngfolQ.MEGA_SPRUCE),
      Map.entry("mega_pine", CtEjngfolQ.MEGA_SPRUCE),
      Map.entry("jungle_tree", CtEjngfolQ.JUNGLE),
      Map.entry("jungle_tree_no_vine", CtEjngfolQ.JUNGLE),
      Map.entry("mega_jungle_tree", CtEjngfolQ.MEGA_JUNGLE),
      Map.entry("jungle_bush", CtEjngfolQ.JUNGLE_BUSH),
      Map.entry("acacia", CtEjngfolQ.ACACIA),
      Map.entry("dark_oak", CtEjngfolQ.DARK_OAK),
      Map.entry("dark_oak_leaf_litter", CtEjngfolQ.DARK_OAK),
      Map.entry("pale_oak", CtEjngfolQ.PALE_OAK),
      Map.entry("pale_oak_bonemeal", CtEjngfolQ.PALE_OAK),
      Map.entry("pale_oak_creaking", CtEjngfolQ.PALE_OAK),
      Map.entry("oak_leaf_litter", CtEjngfolQ.OAK),
      Map.entry("oak_bees_0002_leaf_litter", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_leaf_litter", CtEjngfolQ.OAK),
      Map.entry("fancy_oak_bees_0002_leaf_litter", CtEjngfolQ.OAK),
      Map.entry("birch_leaf_litter", CtEjngfolQ.BIRCH),
      Map.entry("birch_bees_0002_leaf_litter", CtEjngfolQ.BIRCH),
      Map.entry("cherry", CtEjngfolQ.CHERRY),
      Map.entry("cherry_bees_005", CtEjngfolQ.CHERRY),
      Map.entry("mangrove", CtEjngfolQ.MANGROVE),
      Map.entry("tall_mangrove", CtEjngfolQ.MANGROVE),
      Map.entry("swamp_oak", CtEjngfolQ.SWAMP_OAK),
      Map.entry("huge_red_mushroom", CtEjngfolQ.RED_MUSHROOM),
      Map.entry("huge_brown_mushroom", CtEjngfolQ.BROWN_MUSHROOM)
   );
   private static final Set<String> fETQVXWtmE = Set.of(
      "taiga", "pine", "fir", "spruce", "redwood", "conifer", "cedar", "hemlock", "larch", "sequoia", "cypress"
   );
   private static final Set<String> fPgYOLnIab = Set.of("acacia", "palm", "baobab", "savanna");
   private static final Set<String> fglMUGnwJL = Set.of("cypress", "poplar", "aspen", "columnar");
   private static final Set<String> fvMzAahOCh = Set.of("minecraft:vegetation_patch", "minecraft:waterlogged_vegetation_patch", "minecraft:disk");
   private static final Set<String> fduRuurTDJ = Set.of("MOTION_BLOCKING", "WORLD_SURFACE", "OCEAN_FLOOR");
   private static final Set<String> fBxmMYTYsh = Set.of("terrain_slabs");
   private static volatile Map<ResourceKey<Biome>, CygqBurAyQ.Read> read = Map.of();
   private static final Map<String, double[]> fKFGNioWKQ = Map.ofEntries(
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
   private static volatile Map<String, String> fzmubvTpfp = Map.of();
   private static volatile Map<ResourceKey<Biome>, CbYYtQCeyd.NQuNwYmZZU> fhuZXcaZpe = Map.of();
   private static volatile Map<ResourceKey<Biome>, ClGzyzFDqt.NyZRFbJxgG> fOFnvfwlBo = Map.of();
   private static volatile Map<ResourceKey<Biome>, Map<Block, CbYYtQCeyd.NQuNwYmZZU>> fNUUMgTcQg = Map.of();
   private static volatile Map<ResourceKey<Biome>, Map<Block, ClGzyzFDqt.NyZRFbJxgG>> fcOsAOlXXW = Map.of();
   private static final int fJfTDPSgsD = 30;
   private static final double fATjwFKeqI = 9.216000000000001;
   private static volatile Set<ResourceKey<Biome>> fgiEYkGqBg = Set.of();
   static final boolean EXACT_SEA_PLANTS = !"false".equals(System.getProperty("seedgen.exactseaplants"));
   static final Set<ResourceKey<Biome>> KELP_BY_FEATURE = ConcurrentHashMap.newKeySet();
   static final Set<PlacedFeature> FOLIAGE_FEATURES = ConcurrentHashMap.newKeySet();
   static final Map<String, String> HANDLED = new ConcurrentHashMap<>();
   private static final int fDQSQXKyjo = 8;
   private static final Object[][] fCClIBNTpX = new Object[][]{
      {CtEjngfolQ.OAK, "oak", 1.0, "fancy_oak", 0.1},
      {CtEjngfolQ.BIRCH, "birch", 1.0, "super_birch_bees", 0.05},
      {CtEjngfolQ.SPRUCE, "spruce", 2.0, "pine", 1.0},
      {CtEjngfolQ.MEGA_SPRUCE, "mega_spruce", 1.0, "mega_pine", 1.0},
      {CtEjngfolQ.JUNGLE, "jungle_tree", 1.0},
      {CtEjngfolQ.MEGA_JUNGLE, "mega_jungle_tree", 1.0},
      {CtEjngfolQ.JUNGLE_BUSH, "jungle_bush", 1.0},
      {CtEjngfolQ.ACACIA, "acacia", 1.0},
      {CtEjngfolQ.DARK_OAK, "dark_oak", 1.0},
      {CtEjngfolQ.PALE_OAK, "pale_oak", 1.0},
      {CtEjngfolQ.CHERRY, "cherry", 1.0},
      {CtEjngfolQ.MANGROVE, "mangrove", 0.85, "tall_mangrove", 0.15},
      {CtEjngfolQ.SWAMP_OAK, "swamp_oak", 1.0},
      {CtEjngfolQ.RED_MUSHROOM, "huge_red_mushroom", 1.0},
      {CtEjngfolQ.ISLAND_RED_MUSHROOM, "huge_red_mushroom", 1.0},
      {CtEjngfolQ.BROWN_MUSHROOM, "huge_brown_mushroom", 1.0},
      {CtEjngfolQ.ICE_SPIKE, "ice_spike", 1.0},
      {CtEjngfolQ.ICEBERG, "iceberg_packed", 1.0},
      {CtEjngfolQ.BLUE_ICEBERG, "iceberg_blue", 1.0}
   };

   private static boolean mkBQjYDdFq(CHzmbJPuby var0) {
      return var0 == CtEjngfolQ.MEGA_SPRUCE || var0 == CtEjngfolQ.MEGA_JUNGLE || var0 == CtEjngfolQ.DARK_OAK || var0 == CtEjngfolQ.PALE_OAK;
   }

   static CbYYtQCeyd.NQuNwYmZZU calibrated(Holder<Biome> var0, CbYYtQCeyd.NQuNwYmZZU var1) {
      if (var1 != null && !hasExtracted(var0)) {
         double[] var2 = var0.unwrapKey()
            .filter(var0x -> "minecraft".equals(var0x.identifier().getNamespace()))
            .map(var0x -> fKFGNioWKQ.get(var0x.identifier().getPath()))
            .orElse(null);
         CbYYtQCeyd.NQuNwYmZZU var3 = var2 == null ? var1 : var1.scaled(var1x -> mkBQjYDdFq(var1x) ? var2[1] : var2[0]);
         if (Boolean.getBoolean("seedgen.tracecalibration")) {
            SeedGenCore.LOGGER
               .info(
                  "trace calibration {}: {} per chunk {} -> {} per chunk",
                  new Object[]{
                     var0.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("?"),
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

   private static CtEjngfolQ.Profile mWCICXTQAV(JsonObject var0) {
      String var1 = var0.toString();
      if (!var1.contains("spruce_foliage_placer") && !var1.contains("pine_foliage_placer") && !var1.contains("mega_pine_foliage_placer")) {
         return !var1.contains("acacia_foliage_placer") && !var1.contains("dark_oak_foliage_placer") && !var1.contains("cherry_foliage_placer")
            ? CtEjngfolQ.Profile.BLOB
            : CtEjngfolQ.Profile.PLATE;
      } else {
         return CtEjngfolQ.Profile.CONE;
      }
   }

   public static Map<String, String> notGrown() {
      return fzmubvTpfp;
   }

   private CygqBurAyQ() {
   }

   public static void useExtracted(ResourceKey<Biome> var0, double var1, List<CygqBurAyQ.ExtractedTree> var3, Map<BlockState, Double> var4, boolean var5) {
      var3 = mPldzlzjon(var3);
      HashMap var6 = new HashMap<>(fhuZXcaZpe);
      var6.put(var0, mVUbuWvGZc(var0.identifier().toString(), var1, var3));
      fhuZXcaZpe = var6;
      HashSet var7 = new HashSet<>(fgiEYkGqBg);
      if (var5) {
         var7.add(var0);
      } else {
         var7.remove(var0);
      }

      fgiEYkGqBg = var7;
      if (!var4.isEmpty()) {
         HashMap var8 = new HashMap<>(fOFnvfwlBo);
         var8.put(var0, mIWwAepiro(var4));
         fOFnvfwlBo = var8;
      }

      CvbgvSSBvy.changed();
   }

   public static void useExtractedMarked(ResourceKey<Biome> var0, Block var1, double var2, List<CygqBurAyQ.ExtractedTree> var4, Map<BlockState, Double> var5) {
      var4 = mPldzlzjon(var4);
      HashMap var6 = new HashMap<>(fNUUMgTcQg);
      HashMap var7 = new HashMap(var6.getOrDefault(var0, Map.of()));
      var7.put(var1, mVUbuWvGZc(var0.identifier() + "@" + BuiltInRegistries.BLOCK.getKey(var1), var2, var4));
      var6.put(var0, Map.copyOf(var7));
      fNUUMgTcQg = var6;
      HashMap var8 = new HashMap<>(fcOsAOlXXW);
      HashMap var9 = new HashMap(var8.getOrDefault(var0, Map.of()));
      if (!var5.isEmpty()) {
         var9.put(var1, mIWwAepiro(var5));
      }

      var8.put(var0, Map.copyOf(var9));
      fcOsAOlXXW = var8;
      CvbgvSSBvy.changed();
   }

   public static boolean marked(Holder<Biome> var0) {
      return var0.unwrapKey().map(fNUUMgTcQg::containsKey).orElse(false);
   }

   public static CbYYtQCeyd.NQuNwYmZZU ruleFor(Holder<Biome> var0, Block var1, CbYYtQCeyd.NQuNwYmZZU var2) {
      Map var3 = var0.unwrapKey().map(fNUUMgTcQg::get).orElse(null);
      CbYYtQCeyd.NQuNwYmZZU var4 = var3 == null ? null : (CbYYtQCeyd.NQuNwYmZZU)var3.get(var1);
      return var4 != null ? var4 : var2;
   }

   public static ClGzyzFDqt.NyZRFbJxgG foliageFor(Holder<Biome> var0, Block var1) {
      Map var2 = var0.unwrapKey().map(fNUUMgTcQg::get).orElse(null);
      return var2 != null && var2.containsKey(var1) ? var0.unwrapKey().map(fcOsAOlXXW::get).map(var1x -> var1x.get(var1)).orElse(null) : foliageFor(var0);
   }

   private static ClGzyzFDqt.NyZRFbJxgG mIWwAepiro(Map<BlockState, Double> var0) {
      ArrayList var1 = new ArrayList(var0.entrySet());
      var1.sort(Entry.comparingByValue().reversed());
      ArrayList var2 = new ArrayList();
      double var3 = 1.0;

      for (Entry var6 : var1) {
         if (var3 <= 0.01) {
            break;
         }

         var2.add(ClGzyzFDqt.NYweHKnPOd.scattered(BlockStateProvider.of((BlockState)var6.getKey()), Math.min(1.0, (Double)var6.getValue() / var3)));
         var3 -= var6.getValue();
      }

      ClGzyzFDqt.NyZRFbJxgG var7 = ClGzyzFDqt.NyZRFbJxgG.of(var2);
      ClGzyzFDqt.mbIxSIKYvN(var7);
      return var7;
   }

   public static double coverMatched(String var0, double var1, List<CygqBurAyQ.ExtractedTree> var3, double var4) {
      if (var3.size() >= 30 && !(var1 <= 0.0) && var4 > 0.0) {
         double var6 = var1 / 3.0;
         double var8 = Math.min(var1 * 3.0, 9.216000000000001);
         if (var8 <= var6) {
            return var1;
         }

         CHzmbJPuby[] var10 = new CHzmbJPuby[]{mIpBzacIcO(var0, var3)};
         if (muilbaiJjn(CbYYtQCeyd.NQuNwYmZZU.of(var8, var10, new double[]{1.0})) <= var4) {
            return var8;
         }

         for (int var11 = 0; var11 < 10; var11++) {
            double var12 = (var6 + var8) / 2.0;
            if (muilbaiJjn(CbYYtQCeyd.NQuNwYmZZU.of(var12, var10, new double[]{1.0})) < var4) {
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

   private static double muilbaiJjn(CbYYtQCeyd.NQuNwYmZZU var0) {
      CbYYtQCeyd.NHoXMwxlTG var1 = new CbYYtQCeyd.NHoXMwxlTG();
      int var2 = 0;

      for (int var3 = 0; var3 < 128; var3++) {
         for (int var4 = 0; var4 < 128; var4++) {
            if (CbYYtQCeyd.sample(24301L, var3, var4, 64, var0, null, var1) && var1.ffLOssmKGH) {
               var2++;
            }
         }
      }

      return var2 / 16384.0;
   }

   private static CbYYtQCeyd.NQuNwYmZZU mVUbuWvGZc(String var0, double var1, List<CygqBurAyQ.ExtractedTree> var3) {
      return !var3.isEmpty() && !(var1 <= 0.0)
         ? CbYYtQCeyd.NQuNwYmZZU.of(var1, new CHzmbJPuby[]{mIpBzacIcO(var0, var3)}, new double[]{1.0})
         : CbYYtQCeyd.NQuNwYmZZU.of(0.0, new CHzmbJPuby[]{CYtXORgFBt.INSTANCE}, new double[]{1.0});
   }

   private static CHzmbJPuby mIpBzacIcO(String var0, List<CygqBurAyQ.ExtractedTree> var1) {
      ArrayList var2 = new ArrayList();
      HashMap var3 = new HashMap();
      HashMap var4 = new HashMap();
      HashMap var5 = new HashMap();
      int var6 = 0;

      for (int var7 = 0; var7 < var1.size(); var7++) {
         CygqBurAyQ.ExtractedTree var8 = (CygqBurAyQ.ExtractedTree)var1.get(var7);

         for (BlockState var10 : var8.states()) {
            BlockState var11 = var10.getBlock().defaultBlockState();
            var5.merge(var11, 1, Integer::sum);
            if (var10.is(BlockTags.LOGS)) {
               var3.merge(var11, 1, Integer::sum);
            } else if (var10.is(BlockTags.LEAVES)) {
               var4.merge(var11, 1, Integer::sum);
            }
         }

         CmcpKDhWuF var15 = var8.lift() > 0
            ? CmcpKDhWuF.mNbBZTMpqV(var0 + " stood #" + (var7 + 1), var8.positions(), var8.states(), var8.lift())
            : CmcpKDhWuF.mPKaNFLzDQ(var0 + " stood #" + (var7 + 1), var8.positions(), var8.states(), var8.rooted().isEmpty() ? null : var8.rooted());
         var2.add(var15);
         var6 = Math.max(var6, var15.mvNbURTxcw());
      }

      double[] var12 = new double[var2.size()];

      for (int var13 = 0; var13 < var12.length; var13++) {
         var12[var13] = (double)(var13 + 1) / var12.length;
      }

      BlockState var14 = CygqBurAyQ.Parser.mOKxELmwdn(var5);
      BlockState var16 = CygqBurAyQ.Parser.mOKxELmwdn(var3);
      BlockState var17 = CygqBurAyQ.Parser.mOKxELmwdn(var4);
      CGuRROLzxf.NjHhJotulO var18 = new CGuRROLzxf.NjHhJotulO(var2.toArray(new CmcpKDhWuF[0]), var12, var6);
      return new COqGKZXdyQ(var0, var16 != null ? var16 : var14, var17 != null ? var17 : var14, 1, 0, 1.0F, 1, CtEjngfolQ.Profile.BLOB, null).grownInto(var18);
   }

   public static boolean stampsNear(ResourceKey<Biome> var0) {
      return fgiEYkGqBg.contains(var0);
   }

   private static List<CygqBurAyQ.ExtractedTree> mPldzlzjon(List<CygqBurAyQ.ExtractedTree> var0) {
      HashSet var1 = new HashSet();

      for (CygqBurAyQ.ExtractedTree var3 : var0) {
         if (var3.lift() == 0) {
            for (BlockState var5 : var3.states()) {
               var1.add(var5.getBlock());
            }
         }
      }

      ArrayList var8 = new ArrayList(var0.size());

      for (CygqBurAyQ.ExtractedTree var10 : var0) {
         byte var11 = 0;
         if (var10.lift() > 0) {
            for (BlockState var7 : var10.states()) {
               var11 += var1.contains(var7.getBlock()) ? 1 : 0;
            }
         }

         if (var11 * 2 < var10.states().size() || var10.lift() == 0) {
            var8.add(var10);
         }
      }

      return var8;
   }

   public static CGuRROLzxf.NjHhJotulO templatesOf(Holder<Biome> var0) {
      CbYYtQCeyd.NQuNwYmZZU var1 = ruleFor(var0);
      if (var1 == null) {
         var1 = CZlnhblvMF.mPmWWnBLGI(var0);
      }

      if (var1 == null) {
         return null;
      }

      for (CHzmbJPuby var5 : var1.species()) {
         if (var5.captures() != null) {
            return var5.captures();
         }
      }

      return null;
   }

   public static CGuRROLzxf.NjHhJotulO grownBy(
      String var0, long[] var1, ObjLongConsumer<WorldGenLevel> var2, Holder<Biome> var3, ChunkGenerator var4, ServerLevel var5
   ) {
      CnYqTtyctg.NIENYyMsQF var6 = new CnYqTtyctg.NIENYyMsQF(var4, var5.getMinY(), var5.getMaxY() - var5.getMinY(), var5);
      ArrayList var7 = new ArrayList();
      int var8 = 0;

      for (long var12 : var1) {
         CnYqTtyctg.NqMSAOpRZx var14 = CnYqTtyctg.build(
            var3x -> var2.accept(var3x, var12),
            CnYqTtyctg.floor(Blocks.GRASS_BLOCK.defaultBlockState()),
            var6,
            var1x -> var3,
            var12,
            RandomSource.create(var12),
            var0
         );
         boolean var15 = false;

         for (BlockState var17 : var14.states()) {
            var15 |= var17.is(BlockTags.LOGS);
         }

         if (var15) {
            CmcpKDhWuF var20 = CmcpKDhWuF.mDgxDgztSF(var0 + " #" + var7.size(), var14.positions(), var14.states());
            var7.add(var20);
            var8 = Math.max(var8, var20.mvNbURTxcw());
         }
      }

      if (var7.isEmpty()) {
         return null;
      }

      double[] var18 = new double[var7.size()];

      for (int var19 = 0; var19 < var18.length; var19++) {
         var18[var19] = (double)(var19 + 1) / var18.length;
      }

      return new CGuRROLzxf.NjHhJotulO(var7.toArray(new CmcpKDhWuF[0]), var18, var8);
   }

   public static CGuRROLzxf.NjHhJotulO ofGrown(String var0, List<List<BlockPos>> var1, List<List<BlockState>> var2) {
      ArrayList var3 = new ArrayList();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.size(); var5++) {
         CmcpKDhWuF var6 = CmcpKDhWuF.mDgxDgztSF(var0 + " #" + var5, (List<BlockPos>)var1.get(var5), (List<BlockState>)var2.get(var5));
         var3.add(var6);
         var4 = Math.max(var4, var6.mvNbURTxcw());
      }

      if (var3.isEmpty()) {
         return null;
      }

      double[] var7 = new double[var3.size()];

      for (int var8 = 0; var8 < var7.length; var8++) {
         var7[var8] = (double)(var8 + 1) / var7.length;
      }

      return new CGuRROLzxf.NjHhJotulO(var3.toArray(new CmcpKDhWuF[0]), var7, var4);
   }

   public static void clearExtracted() {
      fNUUMgTcQg = Map.of();
      fcOsAOlXXW = Map.of();
      fhuZXcaZpe = Map.of();
      fgiEYkGqBg = Set.of();
      fOFnvfwlBo = Map.of();
      CvbgvSSBvy.changed();
   }

   public static boolean hasExtracted(Holder<Biome> var0) {
      return var0.unwrapKey().map(fhuZXcaZpe::containsKey).orElse(false);
   }

   public static boolean covers(Holder<Biome> var0) {
      return var0.unwrapKey().map(var0x -> read.containsKey(var0x) || fhuZXcaZpe.containsKey(var0x)).orElse(false);
   }

   public static CbYYtQCeyd.NQuNwYmZZU ruleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.unwrapKey().orElse(null);
      if (var1 == null) {
         return null;
      }

      CbYYtQCeyd.NQuNwYmZZU var2 = fhuZXcaZpe.get(var1);
      if (var2 != null) {
         return var2;
      }

      CygqBurAyQ.Read var3 = read.get(var1);
      return var3 != null ? var3.rule() : null;
   }

   public static double readTreesPerChunk(Holder<Biome> var0) {
      CygqBurAyQ.Read var1 = var0.unwrapKey().map(read::get).orElse(null);
      return var1 != null && var1.rule() != null ? var1.rule().treesPerChunk() : 0.0;
   }

   public static CygqBurAyQ.Water waterFor(Holder<Biome> var0) {
      CygqBurAyQ.Read var1 = var0.unwrapKey().map(read::get).orElse(null);
      return var1 != null ? var1.water() : CygqBurAyQ.Water.NONE;
   }

   public static List<Holder<PlacedFeature>> paintingFor(Holder<Biome> var0) {
      CygqBurAyQ.Read var1 = var0.unwrapKey().map(read::get).orElse(null);
      return var1 != null ? var1.painting() : List.of();
   }

   static boolean kelpByFeature(Holder<Biome> var0) {
      return var0.unwrapKey().map(KELP_BY_FEATURE::contains).orElse(false);
   }

   public static Map<String, String> handled() {
      return HANDLED;
   }

   static boolean isVanillaDisk(Holder<PlacedFeature> var0) {
      return var0.unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false)
         && "minecraft:disk".equals(CygqBurAyQ.Parser.mUDhdjBjdy(((PlacedFeature)var0.value()).feature()));
   }

   static boolean isSeaPlant(PlacedFeature var0) {
      String var1 = CygqBurAyQ.Parser.mUDhdjBjdy(var0.feature());
      return "minecraft:kelp".equals(var1) || "minecraft:seagrass".equals(var1);
   }

   public static boolean runsExactly(PlacedFeature var0) {
      return FOLIAGE_FEATURES.contains(var0);
   }

   public static boolean hasLearnedPlants(Holder<Biome> var0) {
      return var0.unwrapKey().map(fOFnvfwlBo::containsKey).orElse(false);
   }

   public static ClGzyzFDqt.NyZRFbJxgG foliageFor(Holder<Biome> var0) {
      ClGzyzFDqt.NyZRFbJxgG var1 = var0.unwrapKey().map(fOFnvfwlBo::get).orElse(null);
      if (var1 != null) {
         return var1;
      }

      CygqBurAyQ.Read var2 = var0.unwrapKey().map(read::get).orElse(null);
      return var2 == null ? null : var2.foliage();
   }

   public static boolean paintingIsAMods(Holder<Biome> var0) {
      CygqBurAyQ.Read var1 = var0.unwrapKey().map(read::get).orElse(null);
      return var1 == null || var1.paintingIsAMods();
   }

   private static void mXfQyKyTNg(RegistryAccess var0, CnYqTtyctg.NIENYyMsQF var1) {
      long var2 = System.nanoTime();
      Registry var4 = var0.lookupOrThrow(Registries.FEATURE);
      Holder var5 = var0.lookupOrThrow(Registries.BIOME).get(Biomes.PLAINS).map(var0x -> (Holder)var0x).orElse(null);
      if (var5 != null) {
         int var6 = var1.generator().getSeaLevel();
         EnumMap var7 = new EnumMap<>(CtEjngfolQ.class);
         ArrayList var8 = new ArrayList();

         for (Object[] var12 : fCClIBNTpX) {
            CtEjngfolQ var13 = (CtEjngfolQ)var12[0];
            ArrayList var14 = new ArrayList();
            ArrayList var15 = new ArrayList();

            for (byte var16 = 1; var16 + 1 < var12.length; var16 += 2) {
               String var17 = (String)var12[var16];
               double var18 = (Double)var12[var16 + 1];
               Optional var20 = var4.get(ResourceKey.create(Registries.FEATURE, Identifier.withDefaultNamespace(var17)));
               if (!var20.isEmpty()) {
                  ArrayList var21 = new ArrayList();

                  for (int var22 = 0; var22 < 8; var22++) {
                     long var23 = var17.hashCode() * -7046029254386353131L + var22;
                     CnYqTtyctg.NqMSAOpRZx var25 = CnYqTtyctg.grow(
                        (Feature)((Reference)var20.get()).value(), var5, var23, Blocks.GRASS_BLOCK.defaultBlockState(), var1
                     );
                     if (var25 != null && !var25.isEmpty()) {
                        var21.add(
                           var13.floats()
                              ? CmcpKDhWuF.mYeRmhqLJC(var17 + " #" + var22, var25.positions(), var25.states(), var6)
                              : CmcpKDhWuF.mDgxDgztSF(var17 + " #" + var22, var25.positions(), var25.states())
                        );
                     }
                  }

                  for (CmcpKDhWuF var31 : var21) {
                     var14.add(var31);
                     var15.add(var18 / var21.size());
                  }
               }
            }

            if (var14.isEmpty()) {
               var8.add(var13.name());
            } else {
               var7.put(var13, CGuRROLzxf.NjHhJotulO.of(var14, var15));
            }
         }

         CGuRROLzxf.mBhKYUWvCu(var7);
         SeedGenCore.LOGGER
            .info(
               "SGVK D0014 {} {}",
               CmcpKDhWuF.fjqmYDXBwE.get(),
               var7.entrySet()
                  .stream()
                  .map(
                     var0x -> var0x.getKey()
                        + " "
                        + Arrays.stream(((CGuRROLzxf.NjHhJotulO)var0x.getValue()).variants()).filter(CmcpKDhWuF::mOcjpOjAzp).count()
                        + "/"
                        + ((CGuRROLzxf.NjHhJotulO)var0x.getValue()).variants().length
                  )
                  .collect(Collectors.joining(", "))
            );
         List var26 = mPEpUbScgu(var4, "crimson_fungus", var5, var1, var8);
         List var27 = mPEpUbScgu(var4, "warped_fungus", var5, var1, var8);
         CHyUvPxrMK.mGJrZuZGmz(var26, var27);
         List var28 = mPEpUbScgu(var4, "chorus_plant", var5, var1, var8);
         List var29 = mPEpUbScgu(var4, "end_gateway_return", var5, var1, var8);
         CjiHyQVZfn.mkYlGjZzbB(var28, var29.isEmpty() ? null : (CmcpKDhWuF)var29.get(0));
         SeedGenCore.LOGGER
            .info("SGVK D0015 {} {} {}", new Object[]{var7.size(), (System.nanoTime() - var2) / 1000000L, var8.isEmpty() ? "" : ", none grew for " + var8});
      }
   }

   private static List<CmcpKDhWuF> mPEpUbScgu(HolderGetter<Feature> var0, String var1, Holder<Biome> var2, CnYqTtyctg.NIENYyMsQF var3, List<String> var4) {
      ArrayList var5 = new ArrayList();
      Optional var6 = var0.get(ResourceKey.create(Registries.FEATURE, Identifier.withDefaultNamespace(var1)));
      if (var6.isPresent()) {
         for (int var7 = 0; var7 < 8; var7++) {
            CnYqTtyctg.NqMSAOpRZx var8 = CnYqTtyctg.grow(
               (Feature)((Reference)var6.get()).value(), var2, var1.hashCode() * -7046029254386353131L + var7, null, var3
            );
            if (var8 != null && !var8.isEmpty()) {
               var5.add(CmcpKDhWuF.mDgxDgztSF(var1 + " #" + var7, var8.positions(), var8.states()));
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
      CnYqTtyctg.NIENYyMsQF var9 = new CnYqTtyctg.NIENYyMsQF(var5, var2, var3 - var2, var6);

      try {
         mXfQyKyTNg(var0, var9);
      } catch (RuntimeException | LinkageError var25) {
         SeedGenCore.LOGGER.warn("SGVK D0016 {}", var25.toString());
      }

      CygqBurAyQ.Parser var10 = new CygqBurAyQ.Parser(var0, var2, var3, var4, var9);
      HashMap var11 = new HashMap<>(read);
      HashMap var12 = new HashMap<>(CDtiGGXwJK.byBiome);
      int var13 = 0;
      int var14 = 0;
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;
      Iterator var18 = var1.iterator();

      while (true) {
         Optional var19;
         boolean var20;
         CbYYtQCeyd.NQuNwYmZZU var21;
         while (true) {
            if (!var18.hasNext()) {
               read = var11;
               CDtiGGXwJK.byBiome = var12;
               fzmubvTpfp = Map.copyOf(var10.whyNot);
               miKQsYXwTa();
               mckNwpfGay(var11);
               if (var13 > 0) {
                  SeedGenCore.LOGGER
                     .info(
                        "SGVK D0017 {} {} {} {} {} {} {} {} {} {}",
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
            var19 = var23.unwrapKey();
            if (!var19.isEmpty()) {
               var20 = "minecraft".equals(((ResourceKey)var19.get()).identifier().getNamespace());

               try {
                  var21 = var10.rule(var23);
                  break;
               } catch (RuntimeException var26) {
                  SeedGenCore.LOGGER.warn("SGVulkanite could not read the trees of {}: {}", ((ResourceKey)var19.get()).identifier(), var26.toString());
                  if (!var20) {
                     var21 = null;
                     break;
                  }
               }
            }
         }

         ClGzyzFDqt.NyZRFbJxgG var27 = ClGzyzFDqt.NyZRFbJxgG.of(var10.plants);
         var11.remove(var19.get());
         if (var10.groundDisks != null) {
            var12.put((ResourceKey)var19.get(), var10.groundDisks);
         } else {
            var12.remove(var19.get());
         }

         if (var20 && mukYjBPKJr(var21)) {
            var17++;
         }

         var11.put((ResourceKey)var19.get(), new CygqBurAyQ.Read(var21, var10.water, List.copyOf(var10.painting), var10.paintingIsAMods, var27));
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

   private static void mckNwpfGay(Map<ResourceKey<Biome>, CygqBurAyQ.Read> var0) {
      int var1 = 0;
      int var2 = 0;
      double var3 = 0.0;

      for (CygqBurAyQ.Read var6 : var0.values()) {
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
            if (((CygqBurAyQ.Read)var7.getValue()).foliage() != null) {
               var8.add(var7);
            }
         }

         var8.sort(
            (var0x, var1x) -> Double.compare(
               ((CygqBurAyQ.Read)var1x.getValue()).foliage().perColumn(), ((CygqBurAyQ.Read)var0x.getValue()).foliage().perColumn()
            )
         );
         StringBuilder var10 = new StringBuilder();

         for (int var11 = 0; var11 < Math.min(5, var8.size()); var11++) {
            var10.append(var10.isEmpty() ? "" : ", ")
               .append(((ResourceKey)((Entry)var8.get(var11)).getKey()).identifier().getPath())
               .append(' ')
               .append(Math.round(100.0 * ((CygqBurAyQ.Read)((Entry)var8.get(var11)).getValue()).foliage().perColumn()))
               .append('%');
         }

         SeedGenCore.LOGGER
            .debug(
               "SGVulkanite covers the ground of {} biomes with plants of their own: up to {} plant features in one biome, {}% of columns on average, most in {}",
               new Object[]{var1, var2, Math.round(100.0 * var3 / var1), var10}
            );
      }
   }

   private static void miKQsYXwTa() {
      if (!fzmubvTpfp.isEmpty()) {
         LinkedHashMap var0 = new LinkedHashMap();

         for (String var2 : fzmubvTpfp.values()) {
            var0.merge(var2, 1, Integer::sum);
         }

         StringBuilder var4 = new StringBuilder();

         for (Entry var3 : var0.entrySet()) {
            var4.append(var4.isEmpty() ? "" : "; ").append(var3.getValue()).append(' ').append((String)var3.getKey());
         }

         SeedGenCore.LOGGER.debug("SGVK D0018 {} {}", fzmubvTpfp.size(), var4);
      }
   }

   private static boolean mukYjBPKJr(CbYYtQCeyd.NQuNwYmZZU var0) {
      if (var0 == null) {
         return false;
      }

      for (CHzmbJPuby var4 : var0.species()) {
         if (var4 instanceof COqGKZXdyQ var5 && var5.name().contains(":") && !var5.name().startsWith("minecraft:")) {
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
      private final RandomSource random = RandomSource.create(1592622821L);
      private final Map<Feature, List<CygqBurAyQ.Parser.Weighted>> shapes = new IdentityHashMap<>();
      private final Map<String, String> whyNot = new LinkedHashMap<>();
      private final Set<Object> containers = Collections.newSetFromMap(new IdentityHashMap<>());
      private final Map<Feature, CygqBurAyQ.Parser.Patch> patches = new IdentityHashMap<>();
      private final List<ClGzyzFDqt.NYweHKnPOd> plants = new ArrayList<>();
      CDtiGGXwJK groundDisks;
      private final Map<PlacedFeature, CygqBurAyQ.Parser.Placement> placements = new IdentityHashMap<>();
      final Set<CtEjngfolQ> vanillaKinds = EnumSet.noneOf(CtEjngfolQ.class);
      CygqBurAyQ.Water water = CygqBurAyQ.Water.NONE;
      final List<Holder<PlacedFeature>> painting = new ArrayList<>();
      boolean paintingIsAMods;
      int parsedKinds;
      int foreignKinds;
      int grownKinds;
      boolean corals;
      private final Set<CHzmbJPuby> underWater = new HashSet<>();
      private Holder<Biome> biome;
      private BlockState ground;
      private final int groundY;
      private final CnYqTtyctg.NIENYyMsQF world;
      private static final int fsATEsvyZD = 3;
      private static final int fZYOiVyODi = 3;
      private static final BlockPos fDPUUssNUK = new BlockPos(16384, 0, 16384);
      private static final Set<String> fUMDLQuyXy = Set.of(
         "minecraft:block_predicate_filter",
         "minecraft:surface_water_depth_filter",
         "minecraft:water_depth_threshold",
         "minecraft:environment_scan",
         "minecraft:carving_mask",
         "minecraft:offset",
         "minecraft:surface_relative_threshold_filter"
      );
      private static final Set<String> fHymQyqfKx = Set.of(
         "minecraft:count", "minecraft:offset", "minecraft:block_predicate_filter", "minecraft:heightmap", "minecraft:biome"
      );

      private static boolean mDggSshlyd(JsonObject var0) {
         for (String var4 : new String[]{"x", "z"}) {
            JsonElement var5 = var0 == null ? null : var0.get(var4);
            if (var5 != null && var5.isJsonObject()) {
               JsonObject var6 = var5.getAsJsonObject();
               if (!var6.has("min") || !var6.has("max") || var6.get("min").getAsInt() != var6.get("max").getAsInt()) {
                  return true;
               }
            }
         }

         return false;
      }

      private static boolean mpChWlfhwK(Holder<Feature> var0, int var1) {
         if (CygqBurAyQ.fvMzAahOCh.contains(mUDhdjBjdy(var0))) {
            return var1 > 0;
         }

         if (var1 > 4) {
            return false;
         }

         List var2 = ((Feature)var0.value()).getSubFeatures().toList();
         return !var2.isEmpty()
            && var2.stream()
               .allMatch(var1x -> mpChWlfhwK((Holder<Feature>)var1x, var1 + 1) || CygqBurAyQ.fvMzAahOCh.contains(mUDhdjBjdy((Holder<Feature>)var1x)));
      }

      private static String mUDhdjBjdy(Holder<Feature> var0) {
         return String.valueOf(BuiltInRegistries.FEATURE_TYPE.getKey(((Feature)var0.value()).codec()));
      }

      Parser(RegistryAccess var1, int var2, int var3, int var4, CnYqTtyctg.NIENYyMsQF var5) {
         this.ops = var1.createSerializationContext(JsonOps.INSTANCE);
         this.minY = var2;
         this.maxY = var3;
         this.groundY = var4;
         this.world = var5;
      }

      CbYYtQCeyd.NQuNwYmZZU rule(Holder<Biome> var1) {
         this.biome = var1;
         this.water = CygqBurAyQ.Water.NONE;
         this.corals = false;
         this.painting.clear();
         this.paintingIsAMods = false;
         this.plants.clear();
         this.groundDisks = null;
         CvbgvSSBvy.NFpQJhoEqz var2 = CvbgvSSBvy.readRuleFor(var1);
         if (var2 == null) {
            var2 = CvbgvSSBvy.compiledRuleFor(var1);
         }

         this.ground = var2 == null ? null : var2.meHggNUWnL(var1, 0, this.groundY, 0, 1, 256, Integer.MIN_VALUE);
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

         for (HolderSet var15 : ((Biome)var1.value()).getGenerationSettings().features()) {
            for (Holder var17 : var15) {
               String var18 = mUDhdjBjdy(((PlacedFeature)var17.value()).feature());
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
                     CygqBurAyQ.Parser.Placement var23 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO);
                     if (var23.perChunk() > 0.0) {
                        double var24 = (1.0 - Math.pow(0.99609375, var23.perChunk())) * ("minecraft:seagrass".equals(var18) ? 0.8 : 1.0);
                        this.plants
                           .add(
                              ClGzyzFDqt.NYweHKnPOd.scattered(
                                 BlockStateProvider.of("minecraft:kelp".equals(var18) ? Blocks.KELP : Blocks.SEAGRASS), var24, var23.noise()
                              )
                           );
                        if (CygqBurAyQ.EXACT_SEA_PLANTS) {
                           CygqBurAyQ.FOLIAGE_FEATURES.add((PlacedFeature)var17.value());
                        }

                        if ("minecraft:kelp".equals(var18)) {
                           var1.unwrapKey().ifPresent(CygqBurAyQ.KELP_BY_FEATURE::add);
                        }

                        var20 = "sea plant";
                     }
               }

               List var38 = this.magWFiEseR(((PlacedFeature)var17.value()).feature(), 0);
               if (!var38.isEmpty()) {
                  CygqBurAyQ.Parser.Placement var43 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO);
                  var19 = var43.perChunk() <= 0.0 ? "dropped (tree w/o a count)" : "tree";
                  if (!(var43.perChunk() <= 0.0)) {
                     var11 = Math.max(var11, var43.waterDepth());

                     for (CygqBurAyQ.Parser.Weighted var53 : var38) {
                        var8 |= var53.shape().floats();
                        this.corals = this.corals | this.underWater.contains(var53.shape());
                        var3.add(var53.shape());
                        var4.add(var43.perChunk() * var53.chance());
                        var5.add(var43.lowest());
                        var6.add(var43.highest());
                        var7.add(var43.noise());
                        double var57 = var53.shape().canopyRadius();
                        var12 += var43.perChunk() * var53.chance() * Math.PI * var57 * var57;
                     }

                     ArrayList var50 = new ArrayList();
                     this.mLMvmuGWdp(((PlacedFeature)var17.value()).feature(), 1.0, 0, var50);

                     for (Object[] var58 : var50) {
                        ClGzyzFDqt.NYweHKnPOd var61 = this.mtVMIGdVkY((CygqBurAyQ.Parser.Patch)var58[0], var43.perChunk() * (Double)var58[1], var43.noise());
                        if (var61 != null) {
                           this.plants.add(var61.fromTrees());
                        }
                     }
                  }
               } else if ("minecraft:bamboo".equals(var18)) {
                  CygqBurAyQ.Parser.Placement var42 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO);
                  if (var42.perChunk() > 0.0) {
                     var19 = "bamboo";
                     double var48 = 1.0 - Math.pow(0.99609375, var42.perChunk());
                     this.plants.add(ClGzyzFDqt.NYweHKnPOd.scattered(BlockStateProvider.of(Blocks.BAMBOO), var48, var42.noise()));
                     CygqBurAyQ.FOLIAGE_FEATURES.add((PlacedFeature)var17.value());
                     if (((PlacedFeature)var17.value()).feature().value() instanceof BambooFeature var56 && var56.probability() > 0.0F) {
                        this.groundDisks = new CDtiGGXwJK(
                           var42.perChunk(), var56.probability(), var42.noise(), Blocks.PODZOL.defaultBlockState(), BlockTags.BENEATH_BAMBOO_PODZOL_REPLACEABLE
                        );
                     }
                  }
               } else if (this.containers.contains(((PlacedFeature)var17.value()).feature().value())) {
                  var19 = "container";
               } else {
                  String var41 = mUDhdjBjdy(((PlacedFeature)var17.value()).feature());
                  int var47 = var41.indexOf(58);
                  var19 = "dropped (not painted: its mod)";
                  if (var47 <= 0 || !CygqBurAyQ.fBxmMYTYsh.contains(var41.substring(0, var47))) {
                     var19 = "dropped";
                     boolean var52 = var17.unwrapKey().map(var0 -> !"minecraft".equals(var0.identifier().getNamespace())).orElse(true);
                     boolean var25 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO).onHeightmap();
                     if (!var41.startsWith("minecraft:")
                        || (var52 || "minecraft:disk".equals(var41) || var25)
                           && (CygqBurAyQ.fvMzAahOCh.contains(var41) || mpChWlfhwK(((PlacedFeature)var17.value()).feature(), 0))) {
                        this.painting.add(var17);
                        this.paintingIsAMods = this.paintingIsAMods | !var41.startsWith("minecraft:");
                        var19 = "ground paint";
                     } else {
                        CygqBurAyQ.Parser.Patch var26 = this.mGJbWssyfh(var17);
                        if (var26 != null) {
                           CygqBurAyQ.Parser.Placement var27 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO);
                           ClGzyzFDqt.NYweHKnPOd var28 = this.mtVMIGdVkY(var26, var27.perChunk() * var27.open(var12), var27.noise());
                           if (var28 != null) {
                              this.plants.add(var28);
                              CygqBurAyQ.FOLIAGE_FEATURES.add((PlacedFeature)var17.value());
                              var19 = "plants";
                           }
                        } else if (this.mZqzFRZQAy(var17, var12)) {
                           CygqBurAyQ.FOLIAGE_FEATURES.add((PlacedFeature)var17.value());
                           var19 = "plants (selector)";
                        }
                     }
                  }
               }

               if (var19.startsWith("dropped") && var20 == null && var38.isEmpty()) {
                  CygqBurAyQ.Parser.Placement var44 = this.placements.computeIfAbsent((PlacedFeature)var17.value(), this::mwLWuCmJIO);
                  if (var44.onHeightmap() && !var44.spread() && var44.perChunk() > 0.0) {
                     String var51 = var17.unwrapKey().map(var0 -> var0.identifier().toString()).orElse(var18);
                     List var55 = this.mXvTSUOXEI(var51, (Feature)((PlacedFeature)var17.value()).feature().value());

                     for (CygqBurAyQ.Parser.Weighted var62 : var55) {
                        var3.add(var62.shape());
                        var4.add(var44.perChunk() * var62.chance());
                        var5.add(var44.lowest());
                        var6.add(var44.highest());
                        var7.add(var44.noise());
                     }

                     if (!var55.isEmpty()) {
                        var19 = "shape (grown by the game)";
                     } else {
                        var19 = "dropped (" + this.whyNot.getOrDefault(var51, "grew nothing") + ")";
                     }
                  }
               }

               String var45 = var20 != null ? var20 : var19;
               var17.unwrapKey().ifPresent(var2x -> CygqBurAyQ.HANDLED.put(var2x.identifier().toString(), var45 + " [" + var18 + "]"));
            }
         }

         RandomSource var29 = RandomSource.create(0L);

         for (ClGzyzFDqt.NYweHKnPOd var32 : this.plants) {
            BlockState var33 = ClGzyzFDqt.mVvDVeUReA(var32.provider(), var29, BlockPos.ZERO);
            if (var33.is(Blocks.KELP) || var33.is(Blocks.KELP_PLANT)) {
               var10 = true;
               var1.unwrapKey().ifPresent(CygqBurAyQ.KELP_BY_FEATURE::add);
            }
         }

         this.water = new CygqBurAyQ.Water(var8, var9, var10, this.corals, var11);
         if (var3.isEmpty()) {
            return null;
         }

         double var31 = 0.0;
         double[] var34 = new double[var4.size()];

         for (int var35 = 0; var35 < var34.length; var35++) {
            var34[var35] = (Double)var4.get(var35);
            var31 += var34[var35];
         }

         ClGzyzFDqt.NLqEeNpTjF var36 = null;
         double var37 = 0.0;

         for (int var39 = 0; var39 < var7.size(); var39++) {
            ClGzyzFDqt.NLqEeNpTjF var46 = (ClGzyzFDqt.NLqEeNpTjF)var7.get(var39);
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
            : CbYYtQCeyd.NQuNwYmZZU.of(
                  var31,
                  var3.toArray(new CHzmbJPuby[0]),
                  var34,
                  var5.stream().mapToInt(Integer::intValue).toArray(),
                  var6.stream().mapToInt(Integer::intValue).toArray()
               )
               .withNoise(var36);
      }

      private double mqQUTUXZvJ(PlacementModifier var1) {
         for (ToDoubleFunction var3 : CygqBurAyQ.MOD_COUNTS) {
            double var4 = var3.applyAsDouble(var1);
            if (!Double.isNaN(var4)) {
               return var4;
            }
         }

         return Double.NaN;
      }

      private CygqBurAyQ.Parser.Placement mwLWuCmJIO(PlacedFeature var1) {
         double var2 = 1.0;
         boolean var4 = false;
         boolean var5 = false;
         boolean var6 = false;
         boolean var7 = false;
         int[] var8 = null;
         ClGzyzFDqt.NLqEeNpTjF var9 = null;
         int var10 = -1;
         List var11 = var1.placement();

         for (int var12 = 0; var12 < var11.size(); var12++) {
            JsonObject var13 = this.mfsUxyFddq(PlacementModifier.CODEC, (PlacementModifier)var11.get(var12));
            if (var13 != null) {
               String var14 = mgSNlgdLxP(var13, "type");
               if (!"minecraft:offset".equals(var14) || mDggSshlyd(var13)) {
                  if ("minecraft:offset".equals(var14)
                     || "minecraft:count".equals(var14)
                        && var12 + 1 < var11.size()
                        && "minecraft:offset"
                           .equals(String.valueOf(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE.getKey(((PlacementModifier)var11.get(var12 + 1)).codec())))
                        && mDggSshlyd(this.mfsUxyFddq(PlacementModifier.CODEC, (PlacementModifier)var11.get(var12 + 1)))) {
                     var7 = true;
                     break;
                  }

                  if (var14 != null && !var14.startsWith("minecraft:")) {
                     double var20 = this.mqQUTUXZvJ((PlacementModifier)var11.get(var12));
                     if (!Double.isNaN(var20)) {
                        var2 *= var20;
                     }
                  } else {
                     switch (var14) {
                        case "minecraft:count":
                        case "minecraft:count_on_every_layer":
                           var2 *= this.mbDuupSBvd(var13.get("count"), 1.0);
                           break;
                        case "minecraft:rarity_filter":
                           var2 /= Math.max(1, mmoqYBCFxN(var13, "chance", 1));
                           break;
                        case "minecraft:random_chance":
                           var2 *= Math.max(0.0, Math.min(1.0, mgVwozFUFq(var13, "chance", 1.0)));
                           break;
                        case "minecraft:noise_based_count":
                           double var21 = this.mvivdjKWDC(var13);
                           var2 *= var21;
                           var9 = new ClGzyzFDqt.NLqEeNpTjF(
                              false,
                              0.0,
                              0,
                              0,
                              mgVwozFUFq(var13, "noise_to_count_ratio", 0.0),
                              Math.max(1.0E-6, mgVwozFUFq(var13, "noise_factor", 1.0)),
                              mgVwozFUFq(var13, "noise_offset", 0.0),
                              var21
                           );
                           break;
                        case "minecraft:noise_threshold_count":
                           double var17 = this.maVDNyAjEb(var13);
                           var2 *= var17;
                           var9 = new ClGzyzFDqt.NLqEeNpTjF(
                              true,
                              mgVwozFUFq(var13, "noise_level", 0.0),
                              (int)mgVwozFUFq(var13, "below_noise", 0.0),
                              (int)mgVwozFUFq(var13, "above_noise", 0.0),
                              0.0,
                              1.0,
                              0.0,
                              var17
                           );
                           break;
                        case "minecraft:heightmap":
                           var5 = true;
                           var4 = true;
                           var6 = CygqBurAyQ.fduRuurTDJ.contains(mgSNlgdLxP(var13, "heightmap"));
                           break;
                        case "minecraft:environment_scan":
                           var4 = true;
                           break;
                        case "minecraft:height_range":
                           if (!var4) {
                              var8 = this.mfjesQacVJ(var13.get("height"));
                           }
                           break;
                        case "minecraft:surface_water_depth_filter":
                           var10 = Math.max(0, mmoqYBCFxN(var13, "max_water_depth", 0));
                     }
                  }
               }
            }
         }

         if (var8 == null) {
            return new CygqBurAyQ.Parser.Placement(var2, Integer.MIN_VALUE, Integer.MAX_VALUE, var9, var10, var5, var7, var6);
         }

         double var19 = var2 / Math.max(1, var8[1] - var8[0] + 1);
         return new CygqBurAyQ.Parser.Placement(var19, var8[0] - this.minY, var8[1] - this.minY, var9, var10, var5, var7, var6);
      }

      private double mvivdjKWDC(JsonObject var1) {
         double var2 = mgVwozFUFq(var1, "noise_to_count_ratio", 0.0);
         double var4 = Math.max(1.0E-6, mgVwozFUFq(var1, "noise_factor", 1.0));
         double var6 = mgVwozFUFq(var1, "noise_offset", 0.0);
         double var8 = 0.0;

         for (int var10 = 0; var10 < 2048; var10++) {
            double var11 = Biome.BIOME_INFO_NOISE.get(mFGbmSSvSK(var10) / var4, mOEEIWaMPD(var10) / var4);
            var8 += Math.max(0.0, Math.ceil((var11 + var6) * var2));
         }

         return var8 / 2048.0;
      }

      private double maVDNyAjEb(JsonObject var1) {
         double var2 = mgVwozFUFq(var1, "noise_level", 0.0);
         double var4 = mgVwozFUFq(var1, "below_noise", 0.0);
         double var6 = mgVwozFUFq(var1, "above_noise", 0.0);
         double var8 = 0.0;

         for (int var10 = 0; var10 < 2048; var10++) {
            double var11 = Biome.BIOME_INFO_NOISE.get(mFGbmSSvSK(var10) / 200.0, mOEEIWaMPD(var10) / 200.0);
            var8 += var11 < var2 ? var4 : var6;
         }

         return var8 / 2048.0;
      }

      private static double mFGbmSSvSK(int var0) {
         return var0 * 7919L % 200003L - 100000.0;
      }

      private static double mOEEIWaMPD(int var0) {
         return var0 * 104729L % 200003L - 100000.0;
      }

      private int[] mfjesQacVJ(JsonElement var1) {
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

      private List<CygqBurAyQ.Parser.Weighted> magWFiEseR(Holder<Feature> var1, int var2) {
         if (var2 > 6) {
            return List.of();
         }

         Optional var3 = var1.unwrapKey();
         if (var3.isPresent() && "minecraft".equals(((ResourceKey)var3.get()).identifier().getNamespace())) {
            CtEjngfolQ var4 = CygqBurAyQ.frdDenttsd.get(((ResourceKey)var3.get()).identifier().getPath());
            if (var4 != null) {
               this.vanillaKinds.add(var4);
               return List.of(new CygqBurAyQ.Parser.Weighted(var4, 1.0));
            }
         }

         Feature var17 = (Feature)var1.value();
         List var5 = this.shapes.get(var17);
         if (var5 != null) {
            return var5;
         }

         String var6 = var3.<String>map(var0 -> var0.identifier().toString()).orElse("an inline tree");
         String var7 = String.valueOf(BuiltInRegistries.FEATURE_TYPE.getKey(var17.codec()));

         List var8 = switch (var7) {
            case "minecraft:tree" -> this.tree(var6, var17, (TreeFeature)var17);
            case "minecraft:random_selector" -> this.selector((RandomSelectorFeature)var17, var2);
            case "minecraft:simple_random_selector" -> this.uniform(((SimpleRandomSelectorFeature)var17).features(), var2);
            case "minecraft:weighted_random_selector" -> this.mvdBErrfvQ((WeightedRandomSelectorFeature)var17, var2);
            case "minecraft:iceberg" -> {
               CtEjngfolQ var18 = var17 instanceof IcebergFeature var20 && var20.state().is(Blocks.BLUE_ICE) ? CtEjngfolQ.BLUE_ICEBERG : CtEjngfolQ.ICEBERG;
               this.vanillaKinds.add(var18);
               yield List.of(new CygqBurAyQ.Parser.Weighted(var18, 1.0));
            }
            case "minecraft:huge_red_mushroom" -> List.of(new CygqBurAyQ.Parser.Weighted(CtEjngfolQ.RED_MUSHROOM, 1.0));
            case "minecraft:huge_brown_mushroom" -> List.of(new CygqBurAyQ.Parser.Weighted(CtEjngfolQ.BROWN_MUSHROOM, 1.0));
            case "minecraft:huge_fungus", "minecraft:chorus_plant" -> this.mXvTSUOXEI(var6, var17);
            case "minecraft:coral_tree", "minecraft:coral_claw" -> this.mRhNYUFtLJ(var6, var17);
            default -> {
               List var11 = var17.getSubFeatures().toList();
               if (!var11.isEmpty() && var7.startsWith("minecraft:")) {
                  ArrayList var19 = new ArrayList();

                  for (Holder var14 : var11) {
                     for (CygqBurAyQ.Parser.Weighted var16 : this.magWFiEseR(var14, var2 + 1)) {
                        var19.add(new CygqBurAyQ.Parser.Weighted(var16.shape(), var16.chance() / var11.size()));
                     }
                  }

                  yield var19;
               } else if (var7.startsWith("minecraft:")) {
                  yield List.of();
               } else {
                  List var12 = this.mEEqXAgzEI(var17, var2);
                  if (var12 != null) {
                     this.containers.add(var17);
                     yield var12;
                  } else {
                     yield this.mOEUYHnJKj(var6, var7, var17);
                  }
               }
            }
         };
         this.shapes.put(var17, var8);
         return var8;
      }

      private List<CygqBurAyQ.Parser.Weighted> selector(RandomSelectorFeature var1, int var2) {
         ArrayList var3 = new ArrayList();
         double var4 = 1.0;

         for (WeightedPlacedFeature var7 : var1.features()) {
            double var8 = var4 * var7.chance();

            for (CygqBurAyQ.Parser.Weighted var11 : this.magWFiEseR(((PlacedFeature)var7.feature().value()).feature(), var2 + 1)) {
               var3.add(new CygqBurAyQ.Parser.Weighted(var11.shape(), var11.chance() * var8));
            }

            var4 *= 1.0 - var7.chance();
         }

         for (CygqBurAyQ.Parser.Weighted var13 : this.magWFiEseR(((PlacedFeature)var1.defaultFeature().value()).feature(), var2 + 1)) {
            var3.add(new CygqBurAyQ.Parser.Weighted(var13.shape(), var13.chance() * var4));
         }

         return var3;
      }

      private List<CygqBurAyQ.Parser.Weighted> mvdBErrfvQ(WeightedRandomSelectorFeature var1, int var2) {
         ArrayList var3 = new ArrayList();
         double var4 = 0.0;

         for (net.minecraft.util.random.Weighted var7 : var1.features().unwrap()) {
            var4 += var7.weight();
         }

         if (var4 <= 0.0) {
            return var3;
         }

         for (net.minecraft.util.random.Weighted var11 : var1.features().unwrap()) {
            for (CygqBurAyQ.Parser.Weighted var9 : this.magWFiEseR(((PlacedFeature)((Holder)var11.value()).value()).feature(), var2 + 1)) {
               var3.add(new CygqBurAyQ.Parser.Weighted(var9.shape(), var9.chance() * var11.weight() / var4));
            }
         }

         return var3;
      }

      private List<CygqBurAyQ.Parser.Weighted> uniform(HolderSet<PlacedFeature> var1, int var2) {
         ArrayList var3 = new ArrayList();
         int var4 = var1.size();

         for (Holder var6 : var1) {
            for (CygqBurAyQ.Parser.Weighted var8 : this.magWFiEseR(((PlacedFeature)var6.value()).feature(), var2 + 1)) {
               var3.add(new CygqBurAyQ.Parser.Weighted(var8.shape(), var8.chance() / var4));
            }
         }

         return var3;
      }

      private List<CygqBurAyQ.Parser.Weighted> tree(String var1, Feature var2, TreeFeature var3) {
         BlockState var4 = this.state((BlockStateProvider)var3.trunkProvider().value());
         BlockState var5 = this.state((BlockStateProvider)var3.foliageProvider().value());
         JsonObject var6 = this.mfsUxyFddq(TrunkPlacer.CODEC, var3.trunkPlacer());
         JsonObject var7 = this.mfsUxyFddq(FoliagePlacer.CODEC, var3.foliagePlacer());
         if (var4 != null && var5 != null && var6 != null && var7 != null) {
            int var8 = mmoqYBCFxN(var6, "base_height", 4);
            int var9 = mmoqYBCFxN(var6, "height_rand_a", 0) + mmoqYBCFxN(var6, "height_rand_b", 0);
            double var10 = var8 + var9 / 2.0;
            double var12 = this.mbDuupSBvd(var7.get("radius"), 2.0);
            String var14 = mgSNlgdLxP(var6, "type");
            String var15 = mgSNlgdLxP(var7, "type");
            CtEjngfolQ.Profile var16;
            double var17;
            double var19;
            switch (var15) {
               case "minecraft:acacia_foliage_placer":
                  var16 = CtEjngfolQ.Profile.PLATE;
                  var17 = var12 + 1.0;
                  var19 = 2.0;
                  break;
               case "minecraft:spruce_foliage_placer":
                  var16 = CtEjngfolQ.Profile.CONE;
                  var17 = var12 + 1.0;
                  var19 = Math.max(3.0, var10 - this.mbDuupSBvd(var7.get("trunk_height"), 1.0));
                  break;
               case "minecraft:pine_foliage_placer":
                  var16 = CtEjngfolQ.Profile.CONE;
                  var17 = var12 + 0.5;
                  var19 = this.mbDuupSBvd(var7.get("height"), 3.0);
                  break;
               case "minecraft:mega_pine_foliage_placer":
                  var16 = CtEjngfolQ.Profile.CONE;
                  var17 = var12 + 2.5;
                  var19 = this.mbDuupSBvd(var7.get("crown_height"), 13.0);
                  break;
               case "minecraft:fancy_foliage_placer":
                  var16 = CtEjngfolQ.Profile.BLOB;
                  var17 = var12 + 2.5;
                  var19 = this.mbDuupSBvd(var7.get("height"), 4.0) + 2.0;
                  break;
               case "minecraft:dark_oak_foliage_placer":
                  var16 = CtEjngfolQ.Profile.BLOB;
                  var17 = var12 + 2.0;
                  var19 = 4.0;
                  break;
               case "minecraft:random_spread_foliage_placer":
                  var16 = CtEjngfolQ.Profile.BLOB;
                  var17 = var12;
                  var19 = this.mbDuupSBvd(var7.get("foliage_height"), 3.0) + 1.0;
                  break;
               case "minecraft:cherry_foliage_placer":
                  var16 = CtEjngfolQ.Profile.BLOB;
                  var17 = var12 + 1.0;
                  var19 = this.mbDuupSBvd(var7.get("height"), 5.0);
                  break;
               default:
                  var16 = CtEjngfolQ.Profile.BLOB;
                  var17 = var12 + 0.5;
                  double var23 = var7.has("height")
                     ? this.mbDuupSBvd(var7.get("height"), 3.0)
                     : (
                        var7.has("foliage_height")
                           ? this.mbDuupSBvd(var7.get("foliage_height"), 3.0)
                           : (var7.has("crown_height") ? this.mbDuupSBvd(var7.get("crown_height"), 3.0) : 3.0)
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
                  var16 = CtEjngfolQ.Profile.PLATE;
                  var17 = Math.max(var17, var12 + 2.0);
                  var19 = Math.max(var19, 3.0);
                  break;
               case "minecraft:cherry_trunk_placer":
                  var16 = CtEjngfolQ.Profile.PLATE;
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
            COqGKZXdyQ var26 = mDGrSHEwsu(var1, var4, var5, var8, var9, var16, var17, var19);
            CygqBurAyQ.Parser.Grown var28 = this.mLLWuTLhNF(var1, var2, CygqBurAyQ.Parser.Accept.ANYTHING);
            return List.of(new CygqBurAyQ.Parser.Weighted(var28 != null ? var26.grownInto(var28.captures()) : var26, 1.0));
         } else {
            return List.of();
         }
      }

      private static COqGKZXdyQ mDGrSHEwsu(
         String var0, BlockState var1, BlockState var2, double var3, int var5, CtEjngfolQ.Profile var6, double var7, double var9
      ) {
         int var11 = var6 == CtEjngfolQ.Profile.BLOB ? (int)Math.round(Math.max(2.0, (var9 + 1.0) / 1.4)) : (int)Math.round(Math.max(1.0, var9));
         int var12 = (int)Math.round(Math.max(1.0, var3 + 1.0 - var11));
         return new COqGKZXdyQ(var0, var1, var2, var12, var5, (float)Math.min(8.0, var7), Math.min(30, var11), var6, null);
      }

      private boolean mwVMZmMWkt(Feature var1, long var2, CnYqTtyctg.NqMSAOpRZx var4) {
         CnYqTtyctg.NqMSAOpRZx var5 = CnYqTtyctg.grow(var1, this.biome, var2, this.ground, this.world, fDPUUssNUK);
         if (var5 != null && !var5.isEmpty() && var5.positions().size() == var4.positions().size()) {
            BlockPos var6 = mnmvByHyUJ(var4.positions());
            BlockPos var7 = mnmvByHyUJ(var5.positions());

            for (int var8 = 0; var8 < var4.positions().size(); var8++) {
               if (!var4.positions().get(var8).subtract(var6).equals(var5.positions().get(var8).subtract(var7))) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }

      private static BlockPos mnmvByHyUJ(List<BlockPos> var0) {
         int var1 = Integer.MAX_VALUE;
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;

         for (BlockPos var5 : var0) {
            var1 = Math.min(var1, var5.getX());
            var2 = Math.min(var2, var5.getY());
            var3 = Math.min(var3, var5.getZ());
         }

         return new BlockPos(var1, var2, var3);
      }

      private void mLMvmuGWdp(Holder<Feature> var1, double var2, int var4, List<Object[]> var5) {
         if (var4 <= 6 && !(var2 <= 0.0)) {
            Feature var6 = (Feature)var1.value();
            if (var6 instanceof TreeFeature var7) {
               for (TreeDecorator var11 : var7.decorators()) {
                  if (var11 instanceof PlaceOnGroundDecorator var12) {
                     try {
                        int var13 = (Integer)mmRWhcemYu(var12, "tries");
                        int var14 = (Integer)mmRWhcemYu(var12, "radius");
                        int var15 = (Integer)mmRWhcemYu(var12, "height");
                        Object var16 = mmRWhcemYu(var12, "blockStateProvider");
                        BlockStateProvider var17 = var16 instanceof Holder var18 ? (BlockStateProvider)var18.value() : (BlockStateProvider)var16;
                        double var33 = 2 * var14 + 1;
                        double var20 = var33 * var33;
                        double var22 = var13 / (2.0 * var15 + 1.0);
                        double var24 = var20 * (1.0 - Math.pow(1.0 - 1.0 / var20, var22));
                        var5.add(new Object[]{new CygqBurAyQ.Parser.Patch(var17, var24, (int)var33), var2});
                     } catch (ReflectiveOperationException | RuntimeException var26) {
                     }
                  }
               }
            } else if (var6 instanceof RandomSelectorFeature var8) {
               double var27 = 1.0;

               for (WeightedPlacedFeature var32 : var8.features()) {
                  this.mLMvmuGWdp(((PlacedFeature)var32.feature().value()).feature(), var2 * var27 * var32.chance(), var4 + 1, var5);
                  var27 *= 1.0 - var32.chance();
               }

               this.mLMvmuGWdp(((PlacedFeature)var8.defaultFeature().value()).feature(), var2 * var27, var4 + 1, var5);
            } else if (var6 instanceof SimpleRandomSelectorFeature var9) {
               int var28 = var9.features().size();

               for (Holder var31 : var9.features()) {
                  this.mLMvmuGWdp(((PlacedFeature)var31.value()).feature(), var2 / var28, var4 + 1, var5);
               }
            }
         }
      }

      private static Object mmRWhcemYu(Object var0, String var1) throws ReflectiveOperationException {
         Field var2 = var0.getClass().getDeclaredField(var1);
         var2.setAccessible(true);
         return var2.get(var0);
      }

      private ClGzyzFDqt.NYweHKnPOd mtVMIGdVkY(CygqBurAyQ.Parser.Patch var1, double var2, ClGzyzFDqt.NLqEeNpTjF var4) {
         if (!(var2 <= 0.0) && !(var1.columns() <= 0.0)) {
            double var5 = Math.max(1, var1.side());
            double var7 = var5 * var5;
            double var9 = var2 * var7 / 256.0;
            ClGzyzFDqt.NYweHKnPOd var11 = var9 >= 1.0
               ? ClGzyzFDqt.NYweHKnPOd.scattered(var1.provider(), Math.min(1.0, var1.columns() * var2 / 256.0), var4)
               : ClGzyzFDqt.NYweHKnPOd.patched(var1.provider(), (int)var5, var9, Math.min(1.0, var1.columns() / var7), var4);
            return var1.needs() == null ? var11 : var11.with(var1.needs());
         } else {
            return null;
         }
      }

      private static double mcspxfsaWz(int var0) {
         double var1 = 0.0;

         for (int var3 = -(var0 - 1); var3 <= var0 - 1; var3++) {
            double var4 = (var0 - Math.abs(var3)) / ((double)var0 * var0);
            var1 += var4 * var4;
         }

         return 1.0 / var1;
      }

      private BlockStateProvider mWtOoeGVCn(Feature var1, Map<Block, BlockPredicate> var2) {
         List var3 = this.mNNSjEbFDF(var1);
         if (var3 != null && !var3.isEmpty()) {
            Builder var4 = WeightedList.builder();
            RandomSource var5 = RandomSource.create(0L);

            for (Object[] var7 : var3) {
               Holder var8 = (Holder)var7[0];
               if (!(((PlacedFeature)var8.value()).feature().value() instanceof SimpleBlockFeature var9)) {
                  return null;
               }

               BlockState var14 = ClGzyzFDqt.mVvDVeUReA((BlockStateProvider)var9.toPlace().value(), var5, BlockPos.ZERO);

               for (PlacementModifier var12 : ((PlacedFeature)var8.value()).placement()) {
                  JsonObject var13 = this.mfsUxyFddq(PlacementModifier.CODEC, var12);
                  if (var13 == null || !"minecraft:block_predicate_filter".equals(mgSNlgdLxP(var13, "type"))) {
                     return null;
                  }

                  if (var2 != null) {
                     BlockPredicate.CODEC
                        .parse(this.ops, var13.get("predicate"))
                        .result()
                        .ifPresent(var2x -> var2.merge(var14.getBlock(), var2x, (var0x, var1xx) -> BlockPredicate.allOf(var0x, var1xx)));
                  }
               }

               var4.add(var14, Math.max(1, (int)Math.round((Double)var7[1] * 1000.0)));
            }

            return new WeightedStateProvider(var4.build());
         } else {
            return null;
         }
      }

      private List<Object[]> mNNSjEbFDF(Feature var1) {
         ArrayList var2 = new ArrayList();
         if (var1 instanceof SimpleRandomSelectorFeature var4) {
            int var7 = var4.features().size();

            for (Holder var9 : var4.features()) {
               var2.add(new Object[]{var9, 1.0 / var7});
            }
         } else if (var1 instanceof RandomSelectorFeature var5) {
            double var11 = 1.0;

            for (WeightedPlacedFeature var10 : var5.features()) {
               var2.add(new Object[]{var10.feature(), var11 * var10.chance()});
               var11 *= 1.0 - var10.chance();
            }

            var2.add(new Object[]{var5.defaultFeature(), var11});
         } else if (var1 instanceof RandomBooleanSelectorFeature var6) {
            var2.add(new Object[]{var6.featureTrue(), 0.5});
            var2.add(new Object[]{var6.featureFalse(), 0.5});
         } else {
            if (!(var1 instanceof WeightedRandomSelectorFeature var3)) {
               return null;
            }

            double var12 = 0.0;

            for (net.minecraft.util.random.Weighted var16 : var3.features().unwrap()) {
               var12 += var16.weight();
            }

            for (net.minecraft.util.random.Weighted var17 : var3.features().unwrap()) {
               var2.add(new Object[]{var17.value(), var17.weight() / Math.max(1.0, var12)});
            }
         }

         return var2;
      }

      private boolean mZqzFRZQAy(Holder<PlacedFeature> var1, double var2) {
         List var4 = this.mNNSjEbFDF((Feature)((PlacedFeature)var1.value()).feature().value());
         if (var4 == null) {
            return false;
         }

         CygqBurAyQ.Parser.Placement var5 = this.placements.computeIfAbsent((PlacedFeature)var1.value(), this::mwLWuCmJIO);
         boolean var6 = false;

         for (Object[] var8 : var4) {
            Holder var9 = (Holder)var8[0];
            CygqBurAyQ.Parser.Patch var10 = this.mcyKOhNyrY(var9, 1);
            if (var10 != null) {
               ClGzyzFDqt.NYweHKnPOd var11 = this.mtVMIGdVkY(var10, var5.perChunk() * var5.open(var2) * (Double)var8[1], var5.noise());
               if (var11 != null) {
                  this.plants.add(var11);
                  var6 = true;
               }
            }
         }

         return var6;
      }

      private CygqBurAyQ.Parser.Patch mGJbWssyfh(Holder<PlacedFeature> var1) {
         Feature var2 = (Feature)((PlacedFeature)var1.value()).feature().value();
         if (this.patches.containsKey(var2)) {
            return this.patches.get(var2);
         }

         CygqBurAyQ.Parser.Patch var3 = this.mDxdgQPPSa(var1);
         this.patches.put(var2, var3);
         return var3;
      }

      private CygqBurAyQ.Parser.Patch mDxdgQPPSa(Holder<PlacedFeature> var1) {
         return this.mcyKOhNyrY(var1, 0);
      }

      private CygqBurAyQ.Parser.Patch mcyKOhNyrY(Holder<PlacedFeature> var1, int var2) {
         if (var2 > 8) {
            return null;
         }

         List var3 = ((PlacedFeature)var1.value()).placement();
         ArrayList var4 = new ArrayList(var3.size());
         int var5 = -1;

         for (PlacementModifier var7 : var3) {
            JsonObject var8 = this.mfsUxyFddq(PlacementModifier.CODEC, var7);
            if (var5 < 0 && var8 != null && "minecraft:offset".equals(mgSNlgdLxP(var8, "type")) && mDggSshlyd(var8)) {
               var5 = var4.size();
            }

            var4.add(var8);
         }

         int var26 = var5;
         if (var5 > 0 && var4.get(var5 - 1) != null && "minecraft:count".equals(mgSNlgdLxP((JsonObject)var4.get(var5 - 1), "type"))) {
            var26 = var5 - 1;
         }

         int var27 = var5 < 0 ? var3.size() : var26;
         ArrayList var28 = new ArrayList();

         for (int var9 = 0; var9 < var3.size(); var9++) {
            JsonObject var10 = (JsonObject)var4.get(var9);
            if (var10 != null && "minecraft:block_predicate_filter".equals(mgSNlgdLxP(var10, "type")) && var10.get("predicate") != null) {
               BlockPredicate.CODEC.parse(this.ops, var10.get("predicate")).result().ifPresent(var28::add);
            }
         }

         for (int var29 = 0; var29 < var27; var29++) {
            String var32 = String.valueOf(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE.getKey(((PlacementModifier)var3.get(var29)).codec()));
            if (fUMDLQuyXy.contains(var32) && !"minecraft:block_predicate_filter".equals(var32)) {
               return null;
            }
         }

         for (int var30 = var27; var30 < var3.size(); var30++) {
            String var33 = String.valueOf(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE.getKey(((PlacementModifier)var3.get(var30)).codec()));
            if (!fHymQyqfKx.contains(var33)) {
               return null;
            }
         }

         Feature var31 = (Feature)((PlacedFeature)var1.value()).feature().value();
         CygqBurAyQ.Parser.Patch var34;
         if (var31 instanceof BlockColumnFeature var12 && !var12.layers().isEmpty()) {
            int var37 = 0;
            int var40 = 0;

            for (Layer var45 : var12.layers()) {
               var37 += var45.height().minInclusive();
               var40 += var45.height().maxInclusive();
            }

            if (var12.allowedPlacement() != null) {
               var28.add(var12.allowedPlacement());
            }

            var34 = new CygqBurAyQ.Parser.Patch((BlockStateProvider)((Layer)var12.layers().get(0)).state().value(), 1.0, 1, this.needs(var28, var37, var40));
         } else if (this.mWtOoeGVCn(var31, null) != null) {
            HashMap var13 = new HashMap();
            BlockStateProvider var14 = this.mWtOoeGVCn(var31, var13);
            BlockPredicate var15 = var28.isEmpty() ? null : (var28.size() == 1 ? (BlockPredicate)var28.get(0) : BlockPredicate.allOf(var28));
            var34 = new CygqBurAyQ.Parser.Patch(var14, 1.0, 1, new ClGzyzFDqt.NMESFIZiPi(var15, this.biome, this.world, 1, 1, var13));
         } else {
            if (!(var31 instanceof SimpleBlockFeature var11)) {
               return null;
            }

            if (!var28.isEmpty()) {
               var34 = new CygqBurAyQ.Parser.Patch((BlockStateProvider)var11.toPlace().value(), 1.0, 1, this.needs(var28, 1, 1));
            } else {
               BlockStateProvider var36 = (BlockStateProvider)var11.toPlace().value();
               RandomSource var39 = RandomSource.create(0L);
               boolean var42 = false;

               for (int var16 = 0; var16 < 8 && !var42; var16++) {
                  var39.setSeed(var16 * -7046029254386353131L);
                  var42 = ClGzyzFDqt.mCZyTNVkrb(ClGzyzFDqt.mVvDVeUReA(var36, var39, new BlockPos(var16 * 977, this.groundY, var16 * 1289)));
               }

               var34 = !var42 ? null : new CygqBurAyQ.Parser.Patch(var36, 1.0, 1);
            }
         }

         if (var34 != null && var5 >= 0) {
            JsonObject var35 = (JsonObject)var4.get(var5);
            int var38 = Math.max(mfHlLVqbSc(var35.get("x")), mfHlLVqbSc(var35.get("z")));
            int var41 = mfHlLVqbSc(var35.get("y"));
            double var44 = var26 < var5 ? this.mbDuupSBvd(((JsonObject)var4.get(var26)).get("count"), 1.0) : 1.0;
            int var17 = var38 + 1;
            double var18 = mcspxfsaWz(var17);
            double var20 = var18 * var18;
            double var22 = var44 / (var41 + 1);
            double var24 = var20 <= 1.0 ? Math.min(1.0, var22) : var20 * (1.0 - Math.pow(1.0 - 1.0 / var20, var22));
            return new CygqBurAyQ.Parser.Patch(var34.provider(), var24 * var34.columns(), 2 * var38 + 1, var34.needs());
         } else {
            return var34;
         }
      }

      private ClGzyzFDqt.NMESFIZiPi needs(List<BlockPredicate> var1, int var2, int var3) {
         BlockPredicate var4 = var1.isEmpty() ? null : (var1.size() == 1 ? (BlockPredicate)var1.get(0) : BlockPredicate.allOf(var1));
         return new ClGzyzFDqt.NMESFIZiPi(var4, this.biome, this.world, var2, var3);
      }

      private static int mfHlLVqbSc(JsonElement var0) {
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

      private CygqBurAyQ.Parser.Grown mLLWuTLhNF(String var1, Feature var2, CygqBurAyQ.Parser.Accept var3) {
         ArrayList var4 = new ArrayList();
         HashMap var5 = new HashMap();
         HashMap var6 = new HashMap();
         HashMap var7 = new HashMap();
         int var8 = 0;
         boolean var9 = var3 == CygqBurAyQ.Parser.Accept.UNDER_WATER;

         for (int var10 = 0; var10 < (var9 ? 16 : 3); var10++) {
            long var11 = var1.hashCode() * -7046029254386353131L + var10;
            CnYqTtyctg.NqMSAOpRZx var13 = var9
               ? CnYqTtyctg.growUnderWater(var2, this.biome, var11, this.world)
               : CnYqTtyctg.grow(var2, this.biome, var11, this.ground, this.world);
            if (var13 != null && !var13.isEmpty()) {
               int var14 = 0;
               int var15 = 0;
               int var16 = 0;

               for (int var17 = 0; var17 < var13.states().size(); var17++) {
                  BlockState var18 = var13.states().get(var17);
                  BlockState var19 = var18.getBlock().defaultBlockState();
                  var7.merge(var19, 1, Integer::sum);
                  var16 = Math.max(var16, var13.positions().get(var17).getY() + 1);
                  if (var18.is(BlockTags.LOGS)) {
                     var5.merge(var19, 1, Integer::sum);
                     var14++;
                  } else if (var18.is(BlockTags.LEAVES)) {
                     var6.merge(var19, 1, Integer::sum);
                     var15++;
                  }
               }

               boolean var24 = var14 > 0 && var15 > 0 && var16 >= 3;
               if (var4.isEmpty() && !var24 && !var9 && this.mwVMZmMWkt(var2, var11, var13)) {
                  this.whyNot.put(var1, "grew something with no trunk and canopy that differs with where it stands, so it paints ground");
                  return null;
               }

               if (var3 == CygqBurAyQ.Parser.Accept.TREE_OR_TALL && (var14 == 0 || var15 == 0) && var16 < 3) {
                  this.whyNot.put(var1, "grew " + var16 + " blocks tall with " + var14 + " logs and " + var15 + " leaves, too small to draw");
                  return null;
               }

               CmcpKDhWuF var25 = CmcpKDhWuF.mDgxDgztSF(var1 + " #" + (var10 + 1), var13.positions(), var13.states());
               var4.add(var25);
               var8 = Math.max(var8, var25.mvNbURTxcw());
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
         BlockState var22 = mOKxELmwdn(var7);
         BlockState var12 = mOKxELmwdn(var5);
         BlockState var23 = mOKxELmwdn(var6);
         return new CygqBurAyQ.Parser.Grown(
            new CGuRROLzxf.NjHhJotulO(var4.toArray(new CmcpKDhWuF[0]), var20, var8), var12 != null ? var12 : var22, var23 != null ? var23 : var22
         );
      }

      private List<CygqBurAyQ.Parser.Weighted> mRhNYUFtLJ(String var1, Feature var2) {
         CygqBurAyQ.Parser.Grown var3 = this.mLLWuTLhNF(var1, var2, CygqBurAyQ.Parser.Accept.UNDER_WATER);
         if (var3 == null) {
            return List.of();
         }

         COqGKZXdyQ var4 = new COqGKZXdyQ(var1, var3.log(), var3.leaves(), 1, 0, 1.0F, 1, CtEjngfolQ.Profile.BLOB, null);
         COqGKZXdyQ var5 = var4.grownInto(var3.captures());
         this.underWater.add(var5);
         return List.of(new CygqBurAyQ.Parser.Weighted(var5, 1.0));
      }

      private List<CygqBurAyQ.Parser.Weighted> mXvTSUOXEI(String var1, Feature var2) {
         CygqBurAyQ.Parser.Grown var3 = this.mLLWuTLhNF(var1, var2, CygqBurAyQ.Parser.Accept.ANYTHING);
         if (var3 == null) {
            return List.of();
         }

         COqGKZXdyQ var4 = new COqGKZXdyQ(var1, var3.log(), var3.leaves(), 1, 0, 1.0F, 1, CtEjngfolQ.Profile.BLOB, null);
         return List.of(new CygqBurAyQ.Parser.Weighted(var4.grownInto(var3.captures()), 1.0));
      }

      private static BlockState mOKxELmwdn(Map<BlockState, Integer> var0) {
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

      private List<CygqBurAyQ.Parser.Weighted> mEEqXAgzEI(Feature var1, int var2) {
         JsonObject var3 = this.mfsUxyFddq(Feature.DIRECT_CODEC, var1);
         if (var3 == null) {
            return null;
         }

         ArrayList var4 = new ArrayList();
         JsonElement var5 = var3.get("features");
         if (var5 instanceof JsonArray) {
            for (JsonElement var7 : (JsonArray)var5) {
               if (var7 instanceof JsonObject var8) {
                  var4.add(var8);
               }
            }
         } else if (var3.has("feature")) {
            var4.add(var3);
         }

         if (var4.isEmpty()) {
            return null;
         }

         double var17 = 0.0;

         for (JsonObject var9 : var4) {
            var17 += this.mTecrpDNeE(var9);
         }

         ArrayList var19 = new ArrayList();

         for (JsonObject var10 : var4) {
            JsonObject var11 = var10.get("data") instanceof JsonObject var12 ? var12 : var10;
            Holder var21 = Feature.CODEC
               .parse(this.ops, var11.get("feature"))
               .result()
               .or(() -> PlacedFeature.CODEC.parse(this.ops, var11.get("feature")).result().map(var0 -> ((PlacedFeature)var0.value()).feature()))
               .orElse(null);
            if (var21 != null) {
               double var22 = var17 > 0.0 ? this.mTecrpDNeE(var10) / var17 : 1.0 / var4.size();

               for (CygqBurAyQ.Parser.Weighted var16 : this.magWFiEseR(var21, var2 + 1)) {
                  var19.add(new CygqBurAyQ.Parser.Weighted(var16.shape(), var16.chance() * var22));
               }
            }
         }

         return var19;
      }

      private double mTecrpDNeE(JsonObject var1) {
         return var1.get("weight") instanceof JsonPrimitive var2 && var2.isNumber() ? Math.max(0.0, var2.getAsDouble()) : 1.0;
      }

      private List<CygqBurAyQ.Parser.Weighted> mOEUYHnJKj(String var1, String var2, Feature var3) {
         CygqBurAyQ.Parser.Grown var4 = this.mLLWuTLhNF(var1, var3, CygqBurAyQ.Parser.Accept.TREE_OR_TALL);
         if (var4 != null) {
            this.foreignKinds++;
            COqGKZXdyQ var25 = new COqGKZXdyQ(var1, var4.log(), var4.leaves(), 1, 0, 1.0F, 1, CtEjngfolQ.Profile.BLOB, null);
            return List.of(new CygqBurAyQ.Parser.Weighted(var25.grownInto(var4.captures()), 1.0));
         }

         JsonObject var5 = this.mfsUxyFddq(Feature.DIRECT_CODEC, var3);
         if (var5 == null) {
            return List.of();
         }

         ArrayList var6 = new ArrayList();
         this.mikahONHDr(var5, "", var6);
         BlockState var7 = mSwtjnuivh(var6, var0 -> var0.is(BlockTags.LOGS), "trunk", "log", "stem");
         BlockState var8 = mSwtjnuivh(var6, var0 -> var0.is(BlockTags.LEAVES), "foliage", "leaves", "leaf");
         if (var7 != null && var8 != null) {
            JsonElement var9 = mzwVkIjHKO(var5, "min_height");
            JsonElement var10 = mzwVkIjHKO(var5, "max_height");
            JsonElement var11 = mzwVkIjHKO(var5, "base_height");
            double var12;
            double var14;
            if (var9 != null || var10 != null) {
               var12 = this.mbDuupSBvd(var9, this.mbDuupSBvd(var10, 5.0));
               var14 = Math.max(var12, this.mbDuupSBvd(var10, var12));
            } else if (var11 != null) {
               var12 = this.mbDuupSBvd(var11, 5.0);
               var14 = var12 + this.mbDuupSBvd(mzwVkIjHKO(var5, "height_rand_a"), 0.0) + this.mbDuupSBvd(mzwVkIjHKO(var5, "height_rand_b"), 0.0);
            } else {
               var12 = this.mbDuupSBvd(mzwVkIjHKO(var5, "height", "trunk_height"), 5.0);
               var14 = var12;
            }

            double var16 = (var12 + var14) / 2.0;
            CtEjngfolQ.Profile var18 = CygqBurAyQ.mWCICXTQAV(var5);
            double var19;
            double var21;
            switch (var18) {
               case CONE:
                  var19 = 1.0 + var16 * 0.15;
                  var21 = Math.max(3.0, var16 * 0.7);
                  break;
               case PLATE:
                  var19 = 2.0 + var16 * 0.2;
                  var21 = 2.0;
                  break;
               default:
                  var19 = 1.5 + var16 * 0.2;
                  var21 = Math.max(3.0, var16 * 0.45);
            }

            JsonElement var23 = mzwVkIjHKO(var5, "max_leaves_radius", "leaves_radius", "foliage_radius", "radius");
            if (var23 != null) {
               var19 = this.mbDuupSBvd(var23, var19 - 1.0) + 1.0;
            }

            JsonElement var24 = mzwVkIjHKO(var5, "foliage_height", "leaf_layers", "crown_height");
            if (var24 != null) {
               var21 = this.mbDuupSBvd(var24, var21 - 1.0) + 1.0;
            }

            if (this.mbDuupSBvd(mzwVkIjHKO(var5, "trunk_width"), 1.0) >= 2.0) {
               var19++;
            }

            this.foreignKinds++;
            return List.of(new CygqBurAyQ.Parser.Weighted(mDGrSHEwsu(var1, var7, var8, var12, (int)Math.round(var14 - var12), var18, var19, var21), 1.0));
         } else {
            return List.of();
         }
      }

      private void mikahONHDr(JsonElement var1, String var2, List<CygqBurAyQ.Parser.Named> var3) {
         if (var1.isJsonArray()) {
            for (JsonElement var5 : var1.getAsJsonArray()) {
               this.mikahONHDr(var5, var2, var3);
            }
         } else if (var1.isJsonObject()) {
            JsonObject var7 = var1.getAsJsonObject();
            if (var7.get("Name") instanceof JsonPrimitive) {
               BlockState.CODEC.parse(this.ops, var7).result().ifPresent(var2x -> var3.add(new CygqBurAyQ.Parser.Named(var2, var2x)));
            } else {
               for (Entry var6 : var7.entrySet()) {
                  this.mikahONHDr((JsonElement)var6.getValue(), var2 + "/" + (String)var6.getKey(), var3);
               }
            }
         }
      }

      private static BlockState mSwtjnuivh(List<CygqBurAyQ.Parser.Named> var0, Predicate<BlockState> var1, String... var2) {
         BlockState var3 = null;

         for (CygqBurAyQ.Parser.Named var5 : var0) {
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

      private static JsonElement mzwVkIjHKO(JsonObject var0, String... var1) {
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

      private static Set<String> mkWPuZhIPQ(String var0) {
         HashSet var1 = new HashSet();

         for (String var5 : var0.toLowerCase(Locale.ROOT).split("[^a-z]+")) {
            if (!var5.isEmpty()) {
               var1.add(var5);
            }
         }

         return var1;
      }

      private static boolean mIkcdJYsfC(Set<String> var0, Set<String> var1) {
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
               var6 = ClGzyzFDqt.mVvDVeUReA(var1, this.random, BlockPos.ZERO);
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

      private <T> JsonObject mfsUxyFddq(Codec<T> var1, T var2) {
         return var1.encodeStart(this.ops, var2).result().filter(JsonElement::isJsonObject).<JsonObject>map(JsonElement::getAsJsonObject).orElse(null);
      }

      private double mOQCyhXdRD(IntProvider var1) {
         double var2 = 0.0;

         for (int var4 = 0; var4 < 2048; var4++) {
            var2 += var1.sample(this.random);
         }

         return var2 / 2048.0;
      }

      private double mbDuupSBvd(JsonElement var1, double var2) {
         return var1 == null ? var2 : IntProviders.CODEC.parse(this.ops, var1).result().map(var1x -> {
            double var2x = 0.0;

            for (int var4 = 0; var4 < 2048; var4++) {
               var2x += var1x.sample(this.random);
            }

            return var2x / 2048.0;
         }).orElse(var2);
      }

      private static String mgSNlgdLxP(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
      }

      private static int mmoqYBCFxN(JsonObject var0, String var1, int var2) {
         JsonElement var3 = var0.get(var1);
         return var3 != null && var3.isJsonPrimitive() ? var3.getAsInt() : var2;
      }

      private static double mgVwozFUFq(JsonObject var0, String var1, double var2) {
         JsonElement var4 = var0.get(var1);
         return var4 != null && var4.isJsonPrimitive() ? var4.getAsDouble() : var2;
      }

      private enum Accept {
         ANYTHING,
         TREE_OR_TALL,
         UNDER_WATER;
      }

      private record Grown(CGuRROLzxf.NjHhJotulO captures, BlockState log, BlockState leaves) {
      }

      private record Named(String path, BlockState state) {
      }

      private record Patch(BlockStateProvider provider, double columns, int side, ClGzyzFDqt.NMESFIZiPi needs) {
         Patch(BlockStateProvider var1, double var2, int var4) {
            this(var1, var2, var4, null);
         }
      }

      private record Placement(
         double perChunk, int lowest, int highest, ClGzyzFDqt.NLqEeNpTjF noise, int waterDepth, boolean onHeightmap, boolean spread, boolean overTrees
      ) {
         double open(double var1) {
            return this.overTrees ? Math.exp(-var1 / 256.0) : 1.0;
         }
      }

      private record Weighted(CHzmbJPuby shape, double chance) {
      }
   }

   private record Read(
      CbYYtQCeyd.NQuNwYmZZU rule, CygqBurAyQ.Water water, List<Holder<PlacedFeature>> painting, boolean paintingIsAMods, ClGzyzFDqt.NyZRFbJxgG foliage
   ) {
   }

   public record Water(boolean bergs, boolean frozenTop, boolean kelp, boolean corals, int treeDepth) {
      static final CygqBurAyQ.Water NONE = new CygqBurAyQ.Water(false, false, false, false, 0);

      public boolean any() {
         return this.bergs || this.frozenTop || this.kelp || this.corals || this.treeDepth > 0;
      }
   }
}
