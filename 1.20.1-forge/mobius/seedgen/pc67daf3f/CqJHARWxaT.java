package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.Biome.ClimateSettings;
import net.minecraft.world.level.biome.Biome.TemperatureModifier;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockColumnConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomBooleanFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleRandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.BlockColumnConfiguration.Layer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class CqJHARWxaT {
   private static final int fcEBrKtvpE = 96;
   static final boolean ALL_VEGETATION = !"false".equals(System.getProperty("seedgen.allvegetation"));
   public static volatile CqJHARWxaT.NDLBkZsPsi HOOK;
   public static final boolean DEBUG_LITTER = Boolean.getBoolean("seedgen.debuglitter");
   public static final ConcurrentHashMap<String, Long> LITTER = new ConcurrentHashMap<>();
   public static volatile boolean exactTrees = false;
   public static volatile ConcurrentHashMap<String, Integer> TRACE;
   public static final ConcurrentHashMap<String, Long> TIMES = Boolean.getBoolean("seedgen.featuretimes") ? new ConcurrentHashMap<>() : null;
   static final AtomicLong ALONE_RUNS = new AtomicLong();
   static final AtomicLong TREE_RUNS = new AtomicLong();
   static final AtomicLong PLANT_RUNS = new AtomicLong();
   static final AtomicLong RUN_NANOS = new AtomicLong();
   static final AtomicLong CUT_SHORT = new AtomicLong();
   public static final ConcurrentHashMap<String, String> NAMES = new ConcurrentHashMap<>();
   private static final int fJWIToBuBO = 8192;
   private static final int fHespRGUyM = 4096;
   private static final int fqFFRyGoEy = 16;
   private static final int fjlJhWFUSh = 262144;
   public static final Set<Integer> LEARNED_STEPS = Set.of(
      Decoration.RAW_GENERATION.ordinal(),
      Decoration.LAKES.ordinal(),
      Decoration.LOCAL_MODIFICATIONS.ordinal(),
      Decoration.SURFACE_STRUCTURES.ordinal(),
      Decoration.UNDERGROUND_DECORATION.ordinal(),
      Decoration.VEGETAL_DECORATION.ordinal()
   );
   private static final boolean fGNgPsEZIb = !"false".equals(System.getProperty("seedgen.beforeplants"));
   private static final boolean fyroaPyiiE = !"false".equals(System.getProperty("seedgen.toplayer"));
   private static final MethodHandle CLIMATE = mleAfgkTFo();

   public static long[] rawCounters() {
      return new long[]{ALONE_RUNS.get(), TREE_RUNS.get(), PLANT_RUNS.get(), RUN_NANOS.get(), CUT_SHORT.get()};
   }

   public static String counters() {
      long var0 = ALONE_RUNS.get() + TREE_RUNS.get() + PLANT_RUNS.get();
      return String.format(
         Locale.ROOT,
         "decorations: %d alone, %d trees, %d plants, %.2f ms each",
         ALONE_RUNS.get(),
         TREE_RUNS.get(),
         PLANT_RUNS.get(),
         var0 == 0L ? 0.0 : RUN_NANOS.get() / 1000000.0 / var0
      );
   }

   public static boolean isStandIn(Object var0) {
      return CnXxypmTFe.isStandIn(var0);
   }

   static int reach() {
      return 96;
   }

   private CqJHARWxaT() {
   }

   static Function<BlockPos, Holder<Biome>> biomesAsTheGameAsks(CHGMGBDNqn var0, long var1) {
      CzYqXsuMFk var3 = new CzYqXsuMFk((var1x, var2, var3x) -> var0.mDcWuJDTvg(var1x << 2, var2 << 2, var3x << 2), BiomeManager.m_47877_(var1));
      return var3::getBiome;
   }

   public static boolean underground(PlacedFeature var0) {
      boolean var1 = false;

      for (PlacementModifier var3 : var0.f_191776_()) {
         String var4 = String.valueOf(BuiltInRegistries.f_256986_.m_7981_(var3.m_183327_()));
         if (var4.equals("minecraft:heightmap") || var4.equals("minecraft:surface_water_depth_filter")) {
            return false;
         }

         var1 |= var4.equals("minecraft:height_range");
      }

      return var1;
   }

   public static CqJHARWxaT.NGpspIyknj forLearning(ChunkGenerator var0, ServerLevel var1, long var2, int var4, int var5, int var6, boolean var7) {
      CqJHARWxaT.NGpspIyknj var8 = read(
         var0, var0.m_62218_().m_207840_(), var2, var4, var6, new CnXxypmTFe.NkTivPtgyD(var0, var4, var5, var1), var1.m_46472_().m_135782_().toString(), true
      );
      if (var8 != null) {
         var8.fTzGZOyzDL = var7;
      }

      return var8;
   }

   public static CqJHARWxaT.NGpspIyknj forLevel(ChunkGenerator var0, ServerLevel var1, long var2, int var4, int var5, int var6) {
      return read(
         var0, var0.m_62218_().m_207840_(), var2, var4, var6, new CnXxypmTFe.NkTivPtgyD(var0, var4, var5, var1), var1.m_46472_().m_135782_().toString()
      );
   }

   public static CqJHARWxaT.NGpspIyknj read(
      ChunkGenerator var0, Iterable<Holder<Biome>> var1, long var2, int var4, int var5, CnXxypmTFe.NkTivPtgyD var6, String var7
   ) {
      return read(var0, var1, var2, var4, var5, var6, var7, false);
   }

   static List<StepFeatureData> featuresPerStep(ChunkGenerator var0) {
      try {
         Field var1 = null;

         for (Field var5 : ChunkGenerator.class.getDeclaredFields()) {
            if (Supplier.class.isAssignableFrom(var5.getType()) && (var5.getName().contains("featuresPerStep") || var1 == null)) {
               var1 = var5;
            }
         }

         if (var1 == null) {
            return null;
         }

         var1.setAccessible(true);
         Object var7 = ((Supplier)var1.get(var0)).get();
         return (List<StepFeatureData>)var7;
      } catch (RuntimeException | LinkageError | ReflectiveOperationException var6) {
         return null;
      }
   }

   private static CqJHARWxaT.NGpspIyknj read(
      ChunkGenerator var0, Iterable<Holder<Biome>> var1, long var2, int var4, int var5, CnXxypmTFe.NkTivPtgyD var6, String var7, boolean var8
   ) {
      ArrayList var9 = new ArrayList();

      for (Holder var11 : var1) {
         var9.add(var11);
      }

      List var28 = featuresPerStep(var0);
      if (var28 == null) {
         return null;
      }

      if (!var8) {
         CBTUavzduv.active = CBTUavzduv.read(var9, var28, var6, var2, var4, var5);
      }

      ArrayList var29 = new ArrayList();
      HashMap var12 = new HashMap();
      HashSet var13 = new HashSet();
      HashSet var14 = new HashSet();
      HashSet var15 = new HashSet();

      for (Holder var17 : var9) {
         List var18 = ((Biome)var17.m_203334_()).m_47536_().m_47818_();

         for (int var19 = 0; var19 < var18.size() && var19 < var28.size(); var19++) {
            for (Holder var21 : (HolderSet)var18.get(var19)) {
               int var22 = var19;
               var21.m_203543_()
                  .ifPresent(
                     var3 -> NAMES.put(
                        var22 + "/" + ((StepFeatureData)var28.get(var22)).f_220625_().applyAsInt((PlacedFeature)var21.m_203334_()),
                        var3.m_135782_().m_135815_()
                     )
                  );
               CdWbeBQrIi var23 = var8
                  ? (LEARNED_STEPS.contains(var19) && !underground((PlacedFeature)var21.m_203334_()) ? CQJTBcZgCk.INSTANCE : null)
                  : miYouLAdKQ((PlacedFeature)var21.m_203334_());
               boolean var24 = ALL_VEGETATION
                  && !var8
                  && var23 == null
                  && var19 == Decoration.VEGETAL_DECORATION.ordinal()
                  && var21.m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false)
                  && (CrTqrOLcrt.EXACT_SEA_PLANTS || !CrTqrOLcrt.isSeaPlant((PlacedFeature)var21.m_203334_()))
                  && !underground((PlacedFeature)var21.m_203334_());
               boolean var25 = !var8 && CrTqrOLcrt.isVanillaDisk(var21);
               if (var25) {
                  var13.add((PlacedFeature)var21.m_203334_());
               }

               boolean var26 = fGNgPsEZIb
                  && !var8
                  && var23 == null
                  && !var25
                  && (
                     var19 == Decoration.LAKES.ordinal()
                        || var19 == Decoration.LOCAL_MODIFICATIONS.ordinal()
                        || var19 == Decoration.SURFACE_STRUCTURES.ordinal()
                        || fyroaPyiiE && var19 == Decoration.TOP_LAYER_MODIFICATION.ordinal() && !mlDhHIbGHz((Biome)var17.m_203334_(), var4 + var0.m_6331_())
                  )
                  && var21.m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false)
                  && !underground((PlacedFeature)var21.m_203334_());
               if (var26) {
                  var13.add((PlacedFeature)var21.m_203334_());
               }

               if ((var24 || var25 || var26 || CrTqrOLcrt.FOLIAGE_FEATURES.contains((PlacedFeature)var21.m_203334_())) && var17.m_203543_().isPresent()) {
                  int var27 = ((StepFeatureData)var28.get(var19)).f_220625_().applyAsInt((PlacedFeature)var21.m_203334_());
                  var12.computeIfAbsent((ResourceKey)var17.m_203543_().get(), var0x -> new ArrayList<>())
                     .add(new CqJHARWxaT.NXNFGgtaLT(null, (PlacedFeature)var21.m_203334_(), var19, var27));
               }

               if (var23 != null) {
                  var17.m_203543_().ifPresent(var14::add);
                  if (var23 == CQJTBcZgCk.INSTANCE) {
                     var17.m_203543_().ifPresent(var15::add);
                  }

                  if (!known(var29, (PlacedFeature)var21.m_203334_())) {
                     int var40 = ((StepFeatureData)var28.get(var19)).f_220625_().applyAsInt((PlacedFeature)var21.m_203334_());
                     var29.add(new CqJHARWxaT.NXNFGgtaLT(var23, (PlacedFeature)var21.m_203334_(), var19, var40));
                  }
               }
            }
         }
      }

      if (var29.isEmpty() && var12.isEmpty()) {
         return null;
      }

      SeedGenCore.LOGGER.debug("SGVK D0034 {} {}", var29.size(), var7);
      CqJHARWxaT.NGpspIyknj var30 = new CqJHARWxaT.NGpspIyknj(var2, var4, var5, var29, var6, var14, var15);
      var30.foliage = var12;
      var30.fDdYyMfhfa = var13;
      HashMap var31 = new HashMap();

      for (Holder var33 : var9) {
         if (!var33.m_203543_().isEmpty()) {
            for (HolderSet var35 : ((Biome)var33.m_203334_()).m_47536_().m_47818_()) {
               for (Holder var37 : var35) {
                  for (CqJHARWxaT.NXNFGgtaLT var39 : var29) {
                     if (var39.species() == CQJTBcZgCk.INSTANCE && var39.feature() == var37.m_203334_()) {
                        var31.computeIfAbsent((ResourceKey)var33.m_203543_().get(), var0x -> new ArrayList<>()).add(var39);
                     }
                  }
               }
            }
         }
      }

      var30.fAGZtZNyTu = var31;
      var30.fMooWyjjRA = var8;
      return var30;
   }

   private static MethodHandle mleAfgkTFo() {
      Lookup var0 = MethodHandles.lookup();

      try {
         for (Method var4 : Biome.class.getMethods()) {
            if (var4.getParameterCount() == 0 && var4.getReturnType() == ClimateSettings.class) {
               return var0.unreflect(var4);
            }
         }

         for (Field var9 : Biome.class.getDeclaredFields()) {
            if (!Modifier.isStatic(var9.getModifiers()) && var9.getType() == ClimateSettings.class) {
               var9.setAccessible(true);
               return var0.unreflectGetter(var9);
            }
         }
      } catch (IllegalAccessException | RuntimeException var5) {
      }

      return null;
   }

   private static boolean mtRenHgShW(Biome var0) {
      if (CLIMATE == null) {
         return true;
      }

      try {
         return (ClimateSettings)CLIMATE.invoke((Biome)var0).f_47682_() != TemperatureModifier.NONE;
      } catch (Throwable var2) {
         return true;
      }
   }

   private static boolean mlDhHIbGHz(Biome var0, int var1) {
      return mtRenHgShW(var0) ? false : var0.m_47554_() - (12.0F + Math.max(0, var1 - 80)) * 0.05F / 40.0F >= 0.15F;
   }

   private static boolean known(List<CqJHARWxaT.NXNFGgtaLT> var0, PlacedFeature var1) {
      for (CqJHARWxaT.NXNFGgtaLT var3 : var0) {
         if (var3.feature() == var1) {
            return true;
         }
      }

      return false;
   }

   private static CdWbeBQrIi miYouLAdKQ(PlacedFeature var0) {
      ConfiguredFeature var1 = (ConfiguredFeature)var0.f_191775_().m_203334_();
      if (var1.f_65377_() == Feature.f_65779_) {
         return var1.f_65378_() instanceof BlockStateConfiguration var2 && var2.f_67547_.m_60713_(Blocks.f_50568_)
            ? CFJEmhErmA.BLUE_ICEBERG
            : CFJEmhErmA.ICEBERG;
      } else {
         return exactTrees && mlquKOahQn(var1, 0) ? CQJTBcZgCk.INSTANCE : null;
      }
   }

   private static boolean mlquKOahQn(ConfiguredFeature<?, ?> var0, int var1) {
      if (var1 > 6) {
         return false;
      }

      Feature var2 = var0.f_65377_();
      if (var2 != Feature.f_65760_ && var2 != Feature.f_65771_ && var2 != Feature.f_65772_) {
         String var3 = String.valueOf(BuiltInRegistries.f_256810_.m_7981_(var2));
         if (var3.equals("minecraft:spike") || var3.equals("minecraft:ice_spike")) {
            return true;
         }

         if (var3.equals("minecraft:coral_tree") || var3.equals("minecraft:coral_claw") || var3.equals("minecraft:coral_mushroom")) {
            return true;
         }

         if (var3.startsWith("dynamictrees:")) {
            return true;
         }

         if (var0.f_65378_() instanceof BlockColumnConfiguration var4) {
            RandomSource var9 = RandomSource.m_216335_(0L);

            for (Layer var7 : var4.f_191207_()) {
               if (CMbyHNvHHS.mjRdIkzHYH(var7.f_191235_(), var9, BlockPos.f_121853_).m_60713_(Blocks.f_50128_)) {
                  return true;
               }
            }
         }

         FeatureConfiguration var8 = var0.f_65378_();
         if (var8 instanceof RandomFeatureConfiguration var12) {
            for (WeightedPlacedFeature var16 : var12.f_67882_) {
               if (mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var16.f_191172_.m_203334_()).f_191775_().m_203334_(), var1 + 1)) {
                  return true;
               }
            }

            return mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var12.f_67883_.m_203334_()).f_191775_().m_203334_(), var1 + 1);
         } else {
            if (var8 instanceof SimpleRandomFeatureConfiguration var10) {
               for (Holder var15 : var10.f_68090_) {
                  if (mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var15.m_203334_()).f_191775_().m_203334_(), var1 + 1)) {
                     return true;
                  }
               }
            }

            return !(var8 instanceof RandomBooleanFeatureConfiguration var11)
               ? false
               : mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var11.f_67868_.m_203334_()).f_191775_().m_203334_(), var1 + 1)
                  || mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var11.f_67869_.m_203334_()).f_191775_().m_203334_(), var1 + 1);
         }
      } else {
         return true;
      }
   }

   public interface NDLBkZsPsi {
      void placed(int var1, int var2, String var3, List<BlockPos> var4, List<BlockState> var5);
   }

   public static final class NGpspIyknj {
      private final long seed;
      private final int minY;
      private final int fIygrrQYNv;
      private final List<CqJHARWxaT.NXNFGgtaLT> frUsSoZlUo;
      private final Set<ResourceKey<Biome>> fHjZwTAxSa;
      private final Set<ResourceKey<Biome>> frwlQbGUGn;
      private final CnXxypmTFe.NkTivPtgyD world;
      private final ConcurrentHashMap<Long, List<CqJHARWxaT.NPXPPxEJri>> feXrENrCuk = new ConcurrentHashMap<>();
      private final ConcurrentHashMap<Long, List<CqJHARWxaT.NPXPPxEJri>> fdBexddksR = new ConcurrentHashMap<>();
      private final ThreadLocal<CqJHARWxaT.NGpspIyknj.NBFmjgqdxo> fNwcqVKxHL = new ThreadLocal<>();
      private final Set<CdWbeBQrIi> fXqPxwOvxI = ConcurrentHashMap.newKeySet();
      private final CqJHARWxaT.NXNFGgtaLT[] fHPFYdobzx;
      private final List<PlacedFeature> fRGyXTKAwp;
      private final int[] fKYGQBgqcL;
      private final int[] fWmQxCSkTZ;
      private final CqJHARWxaT.NMcbJvVQhE<CqJHARWxaT.NGpspIyknj.NbTMhlqhfV> fAxBjYshgj = new CqJHARWxaT.NMcbJvVQhE<>(16384);
      private final CFfEdCRmZn.NbefvdfSnT fyucZoPUGH = new CFfEdCRmZn.NbefvdfSnT();
      private final CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm feUOExvYYS = new CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm();
      private final CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm fkRtKtlOUT = new CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm();
      private final CqJHARWxaT.NMcbJvVQhE<CnXxypmTFe.NsuxRlWsva> fSUcLwHUcQ = new CqJHARWxaT.NMcbJvVQhE<>(4096);
      private static final int[][] fqiFIiVklA = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
      private static final int fpLwBJnAfc = 15;
      private volatile long frjDGXUGba = Long.MIN_VALUE;
      static final boolean fkoEMGSWRd = !"false".equals(System.getProperty("seedgen.chained"));
      private static final int fBGOtXQkGe = 2;
      private static final int fuqPWpcnaP = 40;
      private static final int fDpiqMxsoL = 8192;
      private static final int feUHxqrvLA = Integer.getInteger("seedgen.chainclosure", 96);
      private volatile CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ fmYTGrpLJh;
      private final CqJHARWxaT.NMcbJvVQhE<CnXxypmTFe.NsuxRlWsva> flUGMmneDF = new CqJHARWxaT.NMcbJvVQhE<>(4096);
      private volatile CGhYUiugor.NpCoqGciQu structures;
      private final ThreadLocal<CmjykoJkRL> fCHHjymsIW = new ThreadLocal<>();
      private static final boolean fMmxVpOtLv = !"false".equals(System.getProperty("seedgen.runstructures"));
      private static final ConcurrentHashMap<BlockState, BlockState[]> fNhzrcOfER = new ConcurrentHashMap<>();
      private static final ConcurrentHashMap<List<BlockState>, BlockState[]> fkqjAoBlEy = new ConcurrentHashMap<>();
      private CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ fdmdDkCCub;
      private Map<ResourceKey<Biome>, List<CqJHARWxaT.NXNFGgtaLT>> foliage = Map.of();
      private Set<PlacedFeature> fDdYyMfhfa = Set.of();
      private Map<ResourceKey<Biome>, List<CqJHARWxaT.NXNFGgtaLT>> fAGZtZNyTu = Map.of();
      private boolean fMooWyjjRA;
      private boolean fTzGZOyzDL;
      private final ConcurrentHashMap<PlacedFeature, long[]> fhfFxpMHgr = new ConcurrentHashMap<>();
      private final Set<PlacedFeature> fhYkzMlYfu = ConcurrentHashMap.newKeySet();
      public static volatile Set<String> fHgHgwpkPg = Set.of();
      private final Set<PlacedFeature> fLupbUGBhO = ConcurrentHashMap.newKeySet();
      private static final long fPHUbuDbDh = 50000000L;
      private static final int fZeAqFFJju = 24;
      private final ConcurrentHashMap<Long, CqJHARWxaT.NGpspIyknj.NsxJwTLasM> fYNTSvPANN = new ConcurrentHashMap<>();
      private final ThreadLocal<CqJHARWxaT.NGpspIyknj.NBFmjgqdxo> fNbKOWYYyg = new ThreadLocal<>();

      public boolean mkeRWHvuhi(Holder<Biome> var1) {
         for (HolderSet var3 : ((Biome)var1.m_203334_()).m_47536_().m_47818_()) {
            for (Holder var5 : var3) {
               if (this.fLupbUGBhO.contains(var5.m_203334_()) && CqJHARWxaT.miYouLAdKQ((PlacedFeature)var5.m_203334_()) == null) {
                  return true;
               }
            }
         }

         return false;
      }

      CFfEdCRmZn.NbefvdfSnT mXvyplFYAp() {
         return this.fyucZoPUGH;
      }

      private CqJHARWxaT.NGpspIyknj.NbTMhlqhfV mUMLuHYzaN(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3) {
         long var4 = mkqLzbRAxI(var2, var3, 15, 2050);
         CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var6 = this.fAxBjYshgj.get(var4);
         if (var6 != null) {
            return var6;
         }

         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var7 = this.mxYEFqIfCm(var1.sampler());
         ArrayList var8 = new ArrayList(4);

         for (int var9 = 0; var9 < 8; var9++) {
            if ((15 & 1 << var9) != 0) {
               var8.add(this.mnOnbcUECg(var7, var2 + fqiFIiVklA[var9][0], var3 + fqiFIiVklA[var9][1]));
            }
         }

         CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var10 = this.mnIdBJhLNk(this.decorate(var7, var2, var3, true, var8), var2, var3);
         this.fAxBjYshgj.mcbEGYJgCj(var4, var10);
         return var10;
      }

      private CqJHARWxaT.NGpspIyknj.NbTMhlqhfV mzwvpDltUf(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3) {
         if (CcMwtYbVZc.mbvArguGhN(this.dimension(), var2, var3)) {
            long var14 = mkqLzbRAxI(var2, var3, 15, 2051);
            CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var15 = this.fAxBjYshgj.get(var14);
            if (var15 != null) {
               return var15;
            }

            CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var16 = this.mnIdBJhLNk(this.mSVlRcRvZV(var1, var2, var3), var2, var3);
            this.fAxBjYshgj.mcbEGYJgCj(var14, var16);
            return var16;
         } else {
            CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var4 = this.fmYTGrpLJh;
            boolean var5 = var4 != null && Math.max(Math.abs(var2 - var4.x), Math.abs(var3 - var4.z)) <= 40;
            boolean var6 = var4 != null && !var5;
            int var7 = var4 != null ? 0 : this.mWIPPSqMpy(var2, var3);
            long var8 = mkqLzbRAxI(var2, var3, 15, var5 ? 2048 : (var6 ? 2049 : var7));
            CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var10 = this.fAxBjYshgj.get(var8);
            if (var10 != null) {
               return var10;
            }

            CnXxypmTFe.NsuxRlWsva var11;
            if (var5) {
               var11 = this.mxOYZqmbwp(var1, var4, var2, var3);
            } else if (var6) {
               var11 = this.mnOnbcUECg(this.mxYEFqIfCm(var1.sampler()), var2, var3);
            } else {
               ArrayList var12 = new ArrayList(4);

               for (int var13 = 0; var13 < 8; var13++) {
                  if ((var7 & 1 << var13) != 0) {
                     var12.add(this.mnOnbcUECg(var1, var2 + fqiFIiVklA[var13][0], var3 + fqiFIiVklA[var13][1]));
                  }
               }

               var11 = this.decorate(var1, var2, var3, true, var12);
            }

            CqJHARWxaT.NGpspIyknj.NbTMhlqhfV var17 = this.mnIdBJhLNk(var11, var2, var3);
            this.fAxBjYshgj.mcbEGYJgCj(var8, var17);
            return var17;
         }
      }

      private CqJHARWxaT.NGpspIyknj.NbTMhlqhfV mnIdBJhLNk(CnXxypmTFe.NsuxRlWsva var1, int var2, int var3) {
         int var4 = var2 << 4;
         int var5 = var3 << 4;
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var1.positions().size(); var8++) {
            BlockPos var9 = var1.positions().get(var8);
            BlockState var10 = var1.states().get(var8);
            if (!mbvpBozTdx(var10)) {
               var6.add(new BlockPos(var9.m_123341_() - var4, var9.m_123342_() - this.minY, var9.m_123343_() - var5));
               var7.add(var10);
            }
         }

         CqJHARWxaT.NPXPPxEJri var11 = var6.isEmpty()
            ? null
            : new CqJHARWxaT.NPXPPxEJri(var4, var5, CQJTBcZgCk.INSTANCE, CMlVTAbKUC.mGBRPpPAUz("trees", var6, var7));
         return new CqJHARWxaT.NGpspIyknj.NbTMhlqhfV(var11, plants(var1));
      }

      public void mmlQiWuySv(int var1, int var2) {
         long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
         if (var3 != this.frjDGXUGba) {
            this.frjDGXUGba = var3;
            CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var5 = this.fmYTGrpLJh;
            if (fkoEMGSWRd && (var5 == null || Math.max(Math.abs((var1 >> 4) - var5.x), Math.abs((var2 >> 4) - var5.z)) > 2)) {
               this.fmYTGrpLJh = new CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ(
                  var1 >> 4, var2 >> 4, var5 == null ? 1 : var5.fwXumxpsae + 1, var5 == null ? new CqJHARWxaT.NGpspIyknj.NXnrmbhbYR() : var5.fflgdapUZX
               );
            }
         }
      }

      private static long maPNMBtifk(int var0, int var1) {
         return (long)var0 << 32 | var1 & 4294967295L;
      }

      private CnXxypmTFe.NsuxRlWsva mxOYZqmbwp(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var2, int var3, int var4) {
         long var5 = maPNMBtifk(var3, var4);
         CqJHARWxaT.NGpspIyknj.NXnrmbhbYR var7 = var2.fflgdapUZX;
         CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var8 = var7.done.get(var5);
         if (var8 != null) {
            CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var25 = var8.ready(var2);
            return var25 != null ? var25.grown() : this.decorate(var1, var3, var4, true, this.mUoGiOWqER(var1, var2, var5));
         }

         LongOpenHashSet var9 = new LongOpenHashSet();
         LongArrayList var10 = new LongArrayList();
         var10.add(var5);

         while (!var10.isEmpty()) {
            long var11 = var10.removeLong(var10.size() - 1);
            if (var9.add(var11)) {
               if (var9.size() > feUHxqrvLA) {
                  return this.mEgfIaKqWE(var1, var2, var3, var4);
               }

               long var13 = var2.mTBugUsQXI(var11);
               int var15 = (int)(var11 >> 32);
               int var16 = (int)var11;

               for (int var17 = -2; var17 <= 2; var17++) {
                  for (int var18 = -2; var18 <= 2; var18++) {
                     long var19 = maPNMBtifk(var15 + var17, var16 + var18);
                     if ((var17 != 0 || var18 != 0) && var2.mTBugUsQXI(var19) < var13 && !var7.done.containsKey(var19) && !var9.contains(var19)) {
                        var10.add(var19);
                     }
                  }
               }
            }
         }

         long[] var26 = var9.toLongArray();
         Long[] var12 = new Long[var26.length];

         for (int var27 = 0; var27 < var26.length; var27++) {
            var12[var27] = var26[var27];
         }

         Arrays.sort(var12, Comparator.comparingLong(var2::mTBugUsQXI));
         CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var28 = null;
         Long[] var14 = var12;
         int var30 = var14.length;

         for (int var31 = 0; var31 < var30; var31++) {
            long var32 = var14[var31];
            CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var33 = new CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ(var2.fwXumxpsae, new CompletableFuture<>());
            CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var20 = var7.done.putIfAbsent(var32, var33);
            if (var20 != null) {
               if (var32 == var5) {
                  var28 = var20.ready(var2);
                  if (var28 == null) {
                     var28 = CqJHARWxaT.NGpspIyknj.NSNXOOZhPI.of(this.decorate(var1, var3, var4, true, this.mUoGiOWqER(var1, var2, var5)));
                  }
               }
            } else {
               var7.fGuyRkilLh.add(var32);
               CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var21 = CqJHARWxaT.NGpspIyknj.NSNXOOZhPI.of(new CnXxypmTFe.NsuxRlWsva(List.of(), List.of()));

               try {
                  var21 = CqJHARWxaT.NGpspIyknj.NSNXOOZhPI.of(this.decorate(var1, (int)(var32 >> 32), (int)var32, true, this.mUoGiOWqER(var1, var2, var32)));
               } finally {
                  var33.result().complete(var21);
               }

               if (var32 == var5) {
                  var28 = var21;
               }
            }
         }

         while (var7.done.size() > 8192) {
            Long var29 = var7.fGuyRkilLh.poll();
            if (var29 == null) {
               break;
            }

            var7.done.remove(var29);
         }

         return var28.grown();
      }

      private CnXxypmTFe.NsuxRlWsva mEgfIaKqWE(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var2, int var3, int var4) {
         long var5 = maPNMBtifk(var3, var4);
         CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var7 = new CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ(var2.fwXumxpsae, new CompletableFuture<>());
         CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var8 = var2.fflgdapUZX.done.putIfAbsent(var5, var7);
         if (var8 != null) {
            CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var13 = var8.ready(var2);
            return var13 != null ? var13.grown() : this.decorate(var1, var3, var4, true, this.myEJtfiRxb(var1, var2, var5));
         }

         var2.fflgdapUZX.fGuyRkilLh.add(var5);
         CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var9 = CqJHARWxaT.NGpspIyknj.NSNXOOZhPI.of(new CnXxypmTFe.NsuxRlWsva(List.of(), List.of()));

         try {
            var9 = CqJHARWxaT.NGpspIyknj.NSNXOOZhPI.of(this.decorate(var1, var3, var4, true, this.myEJtfiRxb(var1, var2, var5)));
         } finally {
            var7.result().complete(var9);
         }

         CqJHARWxaT.CUT_SHORT.incrementAndGet();
         return var9.grown();
      }

      private List<CnXxypmTFe.NsuxRlWsva> myEJtfiRxb(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var2, long var3) {
         long var5 = var2.mTBugUsQXI(var3);
         int var7 = (int)(var3 >> 32);
         int var8 = (int)var3;
         ArrayList var9 = new ArrayList();

         for (int var10 = -2; var10 <= 2; var10++) {
            for (int var11 = -2; var11 <= 2; var11++) {
               if (var10 != 0 || var11 != 0) {
                  long var12 = maPNMBtifk(var7 + var10, var8 + var11);
                  CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var14 = var2.fflgdapUZX.done.get(var12);
                  CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var15 = var14 != null && var14.result().isDone() ? var14.result().join() : null;
                  if (var15 != null) {
                     var9.add(var15.grown());
                  } else if (var14 == null && var2.mTBugUsQXI(var12) < var5 && Math.abs(var10) <= 1 && Math.abs(var11) <= 1) {
                     var9.add(this.mnOnbcUECg(var1, var7 + var10, var8 + var11));
                  }
               }
            }
         }

         return var9;
      }

      private List<CnXxypmTFe.NsuxRlWsva> mUoGiOWqER(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var2, long var3) {
         long var5 = var2.mTBugUsQXI(var3);
         int var7 = (int)(var3 >> 32);
         int var8 = (int)var3;
         ArrayList var9 = new ArrayList();

         for (int var10 = -2; var10 <= 2; var10++) {
            for (int var11 = -2; var11 <= 2; var11++) {
               if (var10 != 0 || var11 != 0) {
                  long var12 = maPNMBtifk(var7 + var10, var8 + var11);
                  CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ var14 = var2.fflgdapUZX.done.get(var12);
                  if (var14 != null && var14.generation() != var2.fwXumxpsae) {
                     CqJHARWxaT.NGpspIyknj.NSNXOOZhPI var15 = var14.ready(var2);
                     if (var15 != null) {
                        var9.add(var15.grown());
                     }
                  } else if (var2.mTBugUsQXI(var12) < var5) {
                     var9.add(var14 != null ? var14.result().join().grown() : this.mxOYZqmbwp(var1, var2, var7 + var10, var8 + var11));
                  }
               }
            }
         }

         return var9;
      }

      private int mWIPPSqMpy(int var1, int var2) {
         long var3 = this.frjDGXUGba;
         return var3 == Long.MIN_VALUE ? 15 : mJWyzgTDOM(var1, var2, (int)(var3 >> 32), (int)var3);
      }

      private static int mJWyzgTDOM(int var0, int var1, int var2, int var3) {
         long var4 = mUshCnnoDw(var0 - var2, var1 - var3);
         int var6 = 0;

         for (int var7 = 0; var7 < 8; var7++) {
            if (mUshCnnoDw(var0 + fqiFIiVklA[var7][0] - var2, var1 + fqiFIiVklA[var7][1] - var3) < var4) {
               var6 |= 1 << var7;
            }
         }

         return var6;
      }

      private static long mUshCnnoDw(long var0, long var2) {
         return Math.max(Math.abs(var0), Math.abs(var2)) << 40 | var0 * var0 + var2 * var2;
      }

      private ResourceKey<Level> dimension() {
         return this.world.any() != null ? this.world.any().m_46472_() : (this.world.level() != null ? this.world.level().m_46472_() : null);
      }

      private CnXxypmTFe.NsuxRlWsva mSVlRcRvZV(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3) {
         long var4 = mkqLzbRAxI(var2, var3, 15, 2052);
         CnXxypmTFe.NsuxRlWsva var6 = this.flUGMmneDF.get(var4);
         if (var6 != null) {
            return var6;
         }

         int[][] var7 = CcMwtYbVZc.mDBTzOGBsS(var2, var3);
         ArrayList var8 = new ArrayList(var7.length);

         for (int[] var12 : var7) {
            var8.add(this.mSVlRcRvZV(var1, var2 + var12[0], var3 + var12[1]));
         }

         CnXxypmTFe.NsuxRlWsva var13 = this.decorate(var1, var2, var3, true, var8);
         this.flUGMmneDF.mcbEGYJgCj(var4, var13);
         return var13;
      }

      private CnXxypmTFe.NsuxRlWsva mnOnbcUECg(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3) {
         long var4 = mkqLzbRAxI(var2, var3, 15, 4095);
         CnXxypmTFe.NsuxRlWsva var6 = this.fSUcLwHUcQ.get(var4);
         if (var6 != null) {
            return var6;
         }

         CnXxypmTFe.NsuxRlWsva var7 = this.decorate(var1, var2, var3, true, List.of());
         this.fSUcLwHUcQ.mcbEGYJgCj(var4, var7);
         return var7;
      }

      private CnXxypmTFe.NsuxRlWsva decorate(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3, boolean var4, List<CnXxypmTFe.NsuxRlWsva> var5) {
         long var6 = System.nanoTime();

         try {
            return this.marjMBcRxZ(var1, var2, var3, var4, var5);
         } finally {
            CqJHARWxaT.RUN_NANOS.addAndGet(System.nanoTime() - var6);
            (!var4 ? CqJHARWxaT.PLANT_RUNS : (var5.isEmpty() ? CqJHARWxaT.ALONE_RUNS : CqJHARWxaT.TREE_RUNS)).incrementAndGet();
         }
      }

      public void structures(CGhYUiugor.NpCoqGciQu var1) {
         this.structures = var1;
      }

      private CnXxypmTFe.NiUZMBcBMl mLvAaxUzrT(CHGMGBDNqn var1, CnXxypmTFe.NiUZMBcBMl var2, int var3, int var4) {
         CGhYUiugor.NpCoqGciQu var5 = this.structures;
         if (var5 != null && fMmxVpOtLv) {
            CmjykoJkRL var6 = this.fCHHjymsIW.get();
            if (var6 == null || var6.mhMRKrHxUO() != var1) {
               var6 = new CmjykoJkRL(var1, this.minY, var5);
               this.fCHHjymsIW.set(var6);
            }

            var6.mTLGJTqBCU(var3 << 4, var4 << 4, 16);
            if (var6.msTFWNmkuU()) {
               return var2;
            }

            CMlVTAbKUC.NhSOjnmmxT[] var7 = new CMlVTAbKUC.NhSOjnmmxT[256];
            int[] var8 = new int[1];
            boolean var9 = false;

            for (int var10 = 0; var10 < 256; var10++) {
               int var11 = (var3 << 4) + (var10 & 15);
               int var12 = (var4 << 4) + (var10 >> 4);
               CMlVTAbKUC.NhSOjnmmxT var13 = var6.mBUQVjsNJy(var11, var12, () -> {
                  int var4x = var2.surface(Types.WORLD_SURFACE_WG, var11, var12);
                  return var4x == Integer.MIN_VALUE ? Integer.MIN_VALUE : var4x - 1 - this.minY;
               }, var8);
               if (var13 != null && var13.spans().length > 0) {
                  var7[var10] = var13;
                  var9 = true;
               }
            }

            var6.clear();
            return var9 ? new CqJHARWxaT.NrdwaPdMTw(var2, var7, var3, var4, this.minY) : var2;
         } else {
            return var2;
         }
      }

      private CnXxypmTFe.NsuxRlWsva marjMBcRxZ(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, int var2, int var3, boolean var4, List<CnXxypmTFe.NsuxRlWsva> var5) {
         TreeSet var6 = new TreeSet<>(Comparator.comparingInt(CqJHARWxaT.NXNFGgtaLT::step).thenComparingInt(CqJHARWxaT.NXNFGgtaLT::index));
         HashSet var7 = new HashSet();

         for (int var8 = -1; var8 <= 4; var8++) {
            for (int var9 = -1; var9 <= 4; var9++) {
               int var10 = (var2 << 4) + var8 * 4 + 2;
               int var11 = (var3 << 4) + var9 * 4 + 2;
               int var12 = var1.terrain().surface(Types.WORLD_SURFACE_WG, var10, var11);
               var1.sampler().mDcWuJDTvg(var10, var12, var11).m_203543_().ifPresent(var7::add);
            }
         }

         boolean var22 = false;

         for (ResourceKey var25 : var7) {
            if (var4 && (this.fMooWyjjRA || !CrTqrOLcrt.stampsNear(var25))) {
               List var27 = this.fAGZtZNyTu.getOrDefault(var25, List.of());
               var22 |= !var27.isEmpty();
               var6.addAll(var27);
            }

            var6.addAll(this.foliage.getOrDefault(var25, List.of()));
         }

         if (!var22 && !this.fDdYyMfhfa.isEmpty()) {
            var6.removeIf(var1x -> this.fDdYyMfhfa.contains(var1x.feature()));
         }

         if (!this.fhYkzMlYfu.isEmpty()) {
            var6.removeIf(var1x -> this.fhYkzMlYfu.contains(var1x.feature()));
         }

         if (var6.isEmpty()) {
            return new CnXxypmTFe.NsuxRlWsva(List.of(), List.of());
         }

         ArrayList var24 = new ArrayList(var6.size());
         int[] var26 = new int[var6.size()];
         int[] var28 = new int[var6.size()];
         int var29 = 0;

         for (CqJHARWxaT.NXNFGgtaLT var14 : var6) {
            var24.add(var14.feature());
            var26[var29] = var14.index();
            var28[var29++] = var14.step();
         }

         long[] var30 = this.fMooWyjjRA ? new long[var24.size()] : null;
         boolean[] var31 = this.fMooWyjjRA ? new boolean[var24.size()] : null;
         CnXxypmTFe.NiUZMBcBMl var15 = var22 ? this.mLvAaxUzrT(var1.sampler(), var1.terrain(), var2, var3) : var1.terrain();
         CnXxypmTFe.NsuxRlWsva var16 = CnXxypmTFe.growChunk(var24, var26, var28, var15, this.world, var1.biomes(), this.seed, var2, var3, var5, var30, var31);
         if (var30 != null) {
            for (int var17 = 0; var17 < var30.length; var17++) {
               if (var31[var17]) {
                  this.fLupbUGBhO.add((PlacedFeature)var24.get(var17));
               }

               long[] var18 = this.fhfFxpMHgr.computeIfAbsent((PlacedFeature)var24.get(var17), var0 -> new long[2]);
               synchronized (var18) {
                  var18[0] += var30[var17];
                  var18[1]++;
                  if (var18[1] >= 24L
                     && var18[0] / var18[1] > 50000000L
                     && var28[var17] != Decoration.VEGETAL_DECORATION.ordinal()
                     && !CqJHARWxaT.mlquKOahQn((ConfiguredFeature<?, ?>)((PlacedFeature)var24.get(var17)).f_191775_().m_203334_(), 0)
                     && !this.fLupbUGBhO.contains(var24.get(var17))
                     && !fHgHgwpkPg.contains(((PlacedFeature)var24.get(var17)).f_191775_().m_203543_().map(var0 -> var0.m_135782_().toString()).orElse(""))
                     && this.fhYkzMlYfu.add((PlacedFeature)var24.get(var17))) {
                     SeedGenCore.LOGGER.info("SGVK D0032 {} {}", CqJHARWxaT.NAMES.get(var28[var17] + "/" + var26[var17]), var18[0] / var18[1] / 1000000L);
                  }
               }
            }
         }

         return var16;
      }

      private static CqJHARWxaT.NGpspIyknj.NsxJwTLasM plants(CnXxypmTFe.NsuxRlWsva var0) {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();
         var3.defaultReturnValue(-1);
         LongArrayList var4 = null;
         ArrayList var5 = null;

         for (int var6 = 0; var6 < var0.positions().size(); var6++) {
            BlockPos var7 = var0.positions().get(var6);
            BlockState var8 = var0.states().get(var6);
            if (!mbvpBozTdx(var8)) {
               if (mnvZGxZCoJ(var8)) {
                  if (var4 == null) {
                     var4 = new LongArrayList();
                     var5 = new ArrayList();
                  }

                  var4.add(var7.m_121878_());
                  var5.add(var8);
               }
            } else {
               long var9 = BlockPos.m_121882_(var7.m_123341_(), 0, var7.m_123343_());
               int var11 = var3.get(var9);
               if (var11 < 0) {
                  var3.put(var9, var1.size());
                  var1.add(new int[]{var7.m_123341_(), var7.m_123343_(), var7.m_123342_()});
                  var2.add(new BlockState[]{var8});
               } else if (((int[])var1.get(var11))[2] + ((BlockState[])var2.get(var11)).length == var7.m_123342_()) {
                  BlockState[] var12 = (BlockState[])var2.get(var11);
                  BlockState[] var13 = Arrays.copyOf(var12, var12.length + 1);
                  var13[var12.length] = var8;
                  var2.set(var11, var13);
               }
            }
         }

         if (var1.isEmpty() && var4 == null) {
            return CqJHARWxaT.NGpspIyknj.NsxJwTLasM.NONE;
         }

         int[] var14 = new int[var1.size()];
         int[] var15 = new int[var1.size()];
         BlockState[][] var16 = new BlockState[var14.length][];

         for (int var17 = 0; var17 < var14.length; var17++) {
            var14[var17] = ((int[])var1.get(var17))[0];
            var15[var17] = ((int[])var1.get(var17))[1];
            var16[var17] = mCTfbuVliC((BlockState[])var2.get(var17));
         }

         return new CqJHARWxaT.NGpspIyknj.NsxJwTLasM(
            var14, var15, var16, var4 == null ? new long[0] : var4.toLongArray(), var5 == null ? new BlockState[0] : var5.toArray(new BlockState[0])
         );
      }

      private static boolean mnvZGxZCoJ(BlockState var0) {
         return var0.m_204336_(BlockTags.f_144274_);
      }

      private static BlockState[] mCTfbuVliC(BlockState[] var0) {
         if (var0.length == 1) {
            return fNhzrcOfER.computeIfAbsent(var0[0], var1 -> var0);
         } else {
            return var0.length == 2 ? fkqjAoBlEy.computeIfAbsent(List.of(var0[0], var0[1]), var1 -> var0) : var0;
         }
      }

      private static boolean mbvpBozTdx(BlockState var0) {
         return CMbyHNvHHS.mGvplzdVjk(var0) && (!var0.m_61138_(BlockStateProperties.f_61435_) || !(Boolean)var0.m_61143_(BlockStateProperties.f_61435_));
      }

      public boolean myyFcEBuQt() {
         return this.fHPFYdobzx.length > 0;
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mKLOazxMWE(CHGMGBDNqn var1, int var2, int var3) {
         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var4 = this.mhchAjwYYS(var1);
         List var5 = List.of(
            this.mnOnbcUECg(var4, var2 - 1, var3 - 1),
            this.mnOnbcUECg(var4, var2 - 1, var3),
            this.mnOnbcUECg(var4, var2 - 1, var3 + 1),
            this.mnOnbcUECg(var4, var2, var3 - 1)
         );
         CnXxypmTFe.NsuxRlWsva var6 = this.decorate(var4, var2, var3, true, var5);
         return new CqJHARWxaT.NGpspIyknj.NcAQtClLqy(var6.positions(), var6.states());
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mVQMxAPXSQ(CHGMGBDNqn var1, int var2, int var3, int[][] var4) {
         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var5 = this.mhchAjwYYS(var1);
         ArrayList var6 = new ArrayList();

         for (int[] var10 : var4) {
            var6.add(this.mnOnbcUECg(var5, var2 + var10[0], var3 + var10[1]));
         }

         CnXxypmTFe.NsuxRlWsva var11 = this.decorate(var5, var2, var3, true, var6);
         return new CqJHARWxaT.NGpspIyknj.NcAQtClLqy(var11.positions(), var11.states());
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mPoYapJSnB(CHGMGBDNqn var1, int var2, int var3, int var4, int var5) {
         CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var6 = this.fdmdDkCCub;
         if (var6 == null || var6.x != var4 || var6.z != var5) {
            this.fdmdDkCCub = var6 = new CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ(var4, var5, 0, new CqJHARWxaT.NGpspIyknj.NXnrmbhbYR());
         }

         CnXxypmTFe.NsuxRlWsva var7 = this.mxOYZqmbwp(this.mhchAjwYYS(var1), var6, var2, var3);
         return new CqJHARWxaT.NGpspIyknj.NcAQtClLqy(var7.positions(), var7.states());
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mHkcnanNoS(CHGMGBDNqn var1, int var2, int var3, int var4, int var5) {
         int var6 = mJWyzgTDOM(var2, var3, var4, var5);
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < 8; var8++) {
            if ((var6 & 1 << var8) != 0) {
               var7.add(fqiFIiVklA[var8]);
            }
         }

         return this.mVQMxAPXSQ(var1, var2, var3, var7.toArray(new int[0][]));
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mnddhrNsMc(
         CHGMGBDNqn var1, final CqJHARWxaT.NGpspIyknj.NvkrdSYorY var2, int var3, int var4, List<CqJHARWxaT.NGpspIyknj.NcAQtClLqy> var5
      ) {
         CnXxypmTFe.NiUZMBcBMl var6 = new CnXxypmTFe.NiUZMBcBMl() {
            @Override
            public BlockState at(int var1, int var2x, int var3x) {
               return var2.at(var1, var2x, var3x);
            }

            @Override
            public int surface(Types var1, int var2x, int var3x) {
               return var2.surface(var1, var2x, var3x);
            }
         };
         ArrayList var7 = new ArrayList();

         for (CqJHARWxaT.NGpspIyknj.NcAQtClLqy var9 : var5) {
            var7.add(new CnXxypmTFe.NsuxRlWsva(var9.positions(), var9.states()));
         }

         CnXxypmTFe.NsuxRlWsva var10 = this.decorate(
            new CqJHARWxaT.NGpspIyknj.NBFmjgqdxo(var1, var6, CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed)), var3, var4, true, var7
         );
         return new CqJHARWxaT.NGpspIyknj.NcAQtClLqy(var10.positions(), var10.states());
      }

      public CqJHARWxaT.NGpspIyknj.NcAQtClLqy mAsyVuPgUz(CHGMGBDNqn var1, int var2, int var3, List<CqJHARWxaT.NGpspIyknj.NcAQtClLqy> var4) {
         ArrayList var5 = new ArrayList();

         for (CqJHARWxaT.NGpspIyknj.NcAQtClLqy var7 : var4) {
            var5.add(new CnXxypmTFe.NsuxRlWsva(var7.positions(), var7.states()));
         }

         CnXxypmTFe.NsuxRlWsva var8 = this.decorate(this.mhchAjwYYS(var1), var2, var3, true, var5);
         return new CqJHARWxaT.NGpspIyknj.NcAQtClLqy(var8.positions(), var8.states());
      }

      public int mQpfcfSSGA(CHGMGBDNqn var1, int var2, int var3) {
         return this.mhchAjwYYS(var1).terrain().surface(Types.OCEAN_FLOOR_WG, var2, var3) - 1;
      }

      public int[] mLaisWShCV(CHGMGBDNqn var1, int var2, int var3) {
         int var4 = var1.mLcUiNhgwD(var2, var3, CdxjPhsaIm.STANDARD, 1);
         int var5 = CFfEdCRmZn.fINZjUFMph ? CFfEdCRmZn.mJBmigdQHS(var1, var2, var3, var4) : var4;
         CnYSdEHGUl var6 = this.fyucZoPUGH.fIJMTpljwk;
         return new int[]{var4, var5, var6 == null ? var5 : var6.mOaUVixYny(var2, var3, var5)};
      }

      public int mwFDPSnpFZ(CHGMGBDNqn var1, Types var2, int var3, int var4) {
         return this.mhchAjwYYS(var1).terrain().surface(var2, var3, var4);
      }

      public BlockState mvbZmpkfPv(CHGMGBDNqn var1, int var2, int var3, int var4) {
         return this.mLvAaxUzrT(var1, this.mhchAjwYYS(var1).terrain(), var2 >> 4, var4 >> 4).at(var2, var3, var4);
      }

      public BlockState mzNIOcJsLf(CHGMGBDNqn var1, int var2, int var3, int var4) {
         return this.mhchAjwYYS(var1).terrain().at(var2, var3, var4);
      }

      public Holder<Biome> mzqneECyDx(CHGMGBDNqn var1, int var2, int var3, int var4) {
         return this.mhchAjwYYS(var1).biomes().apply(new BlockPos(var2, var3, var4));
      }

      private NGpspIyknj(
         long var1,
         int var3,
         int var4,
         List<CqJHARWxaT.NXNFGgtaLT> var5,
         CnXxypmTFe.NkTivPtgyD var6,
         Set<ResourceKey<Biome>> var7,
         Set<ResourceKey<Biome>> var8
      ) {
         ArrayList var9 = new ArrayList();

         for (CqJHARWxaT.NXNFGgtaLT var11 : var5) {
            if (var11.species() == CQJTBcZgCk.INSTANCE) {
               var9.add(var11);
            }
         }

         var9.sort(Comparator.comparingInt(CqJHARWxaT.NXNFGgtaLT::step).thenComparingInt(CqJHARWxaT.NXNFGgtaLT::index));
         this.fHPFYdobzx = var9.toArray(new CqJHARWxaT.NXNFGgtaLT[0]);
         this.fRGyXTKAwp = var9.stream().map(CqJHARWxaT.NXNFGgtaLT::feature).toList();
         this.fKYGQBgqcL = var9.stream().mapToInt(CqJHARWxaT.NXNFGgtaLT::index).toArray();
         this.fWmQxCSkTZ = var9.stream().mapToInt(CqJHARWxaT.NXNFGgtaLT::step).toArray();
         this.frwlQbGUGn = var8;
         this.seed = var1;
         this.minY = var3;
         this.fIygrrQYNv = var4;
         this.frUsSoZlUo = var5;
         this.world = var6;
         if (CnYSdEHGUl.fiiRddPmiu) {
            this.fyucZoPUGH.fIJMTpljwk = CnYSdEHGUl.mepoaxIyjG(var6);
         }

         this.fHjZwTAxSa = var7;
      }

      public boolean mXMOndsuPQ() {
         return !this.foliage.isEmpty();
      }

      public Long2ObjectOpenHashMap<BlockState[]> mCOUEgrPTB(CHGMGBDNqn var1, int var2, int var3, int var4) {
         return this.mDbVrIoZYC(var1, var2, var3, var4, null);
      }

      public Long2ObjectOpenHashMap<BlockState[]> mDbVrIoZYC(CHGMGBDNqn var1, int var2, int var3, int var4, Long2ObjectOpenHashMap<BlockState> var5) {
         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var6 = this.mhchAjwYYS(var1);
         Long2ObjectOpenHashMap var7 = new Long2ObjectOpenHashMap();

         for (int var8 = (var2 >> 4) - 1; var8 <= (var2 + var4 - 1 >> 4) + 1; var8++) {
            for (int var9 = (var3 >> 4) - 1; var9 <= (var3 + var4 - 1 >> 4) + 1; var9++) {
               CqJHARWxaT.NGpspIyknj.NsxJwTLasM var10 = this.mJJLuVyhBu(var6, var1, var8, var9);

               for (int var11 = 0; var11 < var10.xs().length; var11++) {
                  int var12 = var10.xs()[var11];
                  int var13 = var10.zs()[var11];
                  if (var12 >= var2 && var13 >= var3 && var12 < var2 + var4 && var13 < var3 + var4) {
                     var7.putIfAbsent(BlockPos.m_121882_(var12, 0, var13), var10.states()[var11]);
                     if (CqJHARWxaT.DEBUG_LITTER) {
                        CqJHARWxaT.LITTER.merge(BuiltInRegistries.f_256975_.m_7981_(var10.states()[var11][0].m_60734_()).m_135815_(), 1L, Long::sum);
                     }
                  }
               }

               if (var5 != null) {
                  for (int var16 = 0; var16 < var10.grounds().length; var16++) {
                     long var17 = var10.grounds()[var16];
                     int var14 = BlockPos.m_121983_(var17);
                     int var15 = BlockPos.m_122015_(var17);
                     if (var14 >= var2 && var15 >= var3 && var14 < var2 + var4 && var15 < var3 + var4) {
                        var5.putIfAbsent(var17, var10.groundStates()[var16]);
                     }
                  }
               }
            }
         }

         return var7;
      }

      private CqJHARWxaT.NGpspIyknj.NBFmjgqdxo mhchAjwYYS(CHGMGBDNqn var1) {
         return this.mRudqjLnvl(var1, this.fNwcqVKxHL, true);
      }

      private CqJHARWxaT.NGpspIyknj.NBFmjgqdxo mxYEFqIfCm(CHGMGBDNqn var1) {
         return this.mRudqjLnvl(var1, this.fNbKOWYYyg, false);
      }

      private CqJHARWxaT.NGpspIyknj.NBFmjgqdxo mRudqjLnvl(CHGMGBDNqn var1, ThreadLocal<CqJHARWxaT.NGpspIyknj.NBFmjgqdxo> var2, boolean var3) {
         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var4 = (CqJHARWxaT.NGpspIyknj.NBFmjgqdxo)var2.get();
         if (var4 == null || var4.sampler() != var1) {
            CBTUavzduv var5 = CBTUavzduv.active;
            var4 = new CqJHARWxaT.NGpspIyknj.NBFmjgqdxo(
               var1,
               var5 == null
                  ? new CqJHARWxaT.NYVnvmrqJx(
                     CFfEdCRmZn.terrain(var1, this.fIygrrQYNv, this.fTzGZOyzDL, this.fyucZoPUGH, var3),
                     var1,
                     new COOcuACjjM(),
                     this.seed,
                     this.fIygrrQYNv,
                     CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed),
                     var3 ? this.feUOExvYYS : this.fkRtKtlOUT
                  )
                  : var5.under(
                     new CqJHARWxaT.NYVnvmrqJx(
                        CFfEdCRmZn.terrain(var1, this.fIygrrQYNv, this.fTzGZOyzDL, this.fyucZoPUGH, var3),
                        var1,
                        new COOcuACjjM(),
                        this.seed,
                        this.fIygrrQYNv,
                        CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed),
                        var3 ? this.feUOExvYYS : this.fkRtKtlOUT
                     ),
                     var1
                  ),
               CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed)
            );
            var2.set(var4);
         }

         return var4;
      }

      private CqJHARWxaT.NGpspIyknj.NsxJwTLasM mJJLuVyhBu(CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var1, CHGMGBDNqn var2, int var3, int var4) {
         if (this.fHPFYdobzx.length > 0) {
            return this.mzwvpDltUf(var1, var3, var4).plants();
         }

         long var5 = (long)(var3 & 16777215) << 24 | var4 & 16777215;
         CqJHARWxaT.NGpspIyknj.NsxJwTLasM var7 = this.fYNTSvPANN.get(var5);
         if (var7 != null) {
            return var7;
         }

         CqJHARWxaT.NGpspIyknj.NsxJwTLasM var8 = plants(this.decorate(var1, var3, var4, false, List.of()));
         if (this.fYNTSvPANN.size() >= 16384) {
            this.fYNTSvPANN.clear();
         }

         this.fYNTSvPANN.put(var5, var8);
         return var8;
      }

      public boolean mOokVYXNCC(Holder<Biome> var1) {
         return var1.m_203543_().map(this.fHjZwTAxSa::contains).orElse(false);
      }

      public boolean msQvPEPEhn(CdWbeBQrIi var1) {
         for (CqJHARWxaT.NXNFGgtaLT var3 : this.frUsSoZlUo) {
            if (var3.species() == var1) {
               return true;
            }
         }

         return false;
      }

      public CqJHARWxaT.NXtdLlbBLU mDnbGgwQpG(CHGMGBDNqn var1, int var2, int var3, int var4) {
         return this.mqeKmFvrMl(var1, var2, var3, var4, false);
      }

      public CqJHARWxaT.NXtdLlbBLU mqeKmFvrMl(CHGMGBDNqn var1, int var2, int var3, int var4, boolean var5) {
         int var6 = var2 - 96 >> 4;
         int var7 = var3 - 96 >> 4;
         int var8 = var2 + var4 + 96 >> 4;
         int var9 = var3 + var4 + 96 >> 4;
         long var10 = (long)(var8 - var6 + 1) * (var9 - var7 + 1);
         if (var10 > 8192L) {
            return null;
         }

         ArrayList var12 = new ArrayList();
         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var13 = this.fNwcqVKxHL.get();
         if (var13 == null || var13.sampler() != var1) {
            var13 = new CqJHARWxaT.NGpspIyknj.NBFmjgqdxo(
               var1,
               new CqJHARWxaT.NYVnvmrqJx(
                  CFfEdCRmZn.terrain(var1, this.fIygrrQYNv, this.fTzGZOyzDL, this.fyucZoPUGH),
                  var1,
                  new COOcuACjjM(),
                  this.seed,
                  this.fIygrrQYNv,
                  CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed),
                  this.feUOExvYYS
               ),
               CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed)
            );
            this.fNwcqVKxHL.set(var13);
         }

         WorldgenRandom var14 = null;
         PlacementContext[] var15 = null;
         if (this.fHPFYdobzx.length > 0) {
            for (int var16 = var2 - 16 >> 4; var16 <= var2 + var4 + 16 >> 4; var16++) {
               for (int var17 = var3 - 16 >> 4; var17 <= var3 + var4 + 16 >> 4; var17++) {
                  CqJHARWxaT.NPXPPxEJri var18 = (var5 ? this.mUMLuHYzaN(var13, var16, var17) : this.mzwvpDltUf(var13, var16, var17)).site();
                  if (var18 != null) {
                     var12.add(var18);
                  }
               }
            }
         }

         if (this.frUsSoZlUo.size() == this.fHPFYdobzx.length) {
            return new CqJHARWxaT.NXtdLlbBLU(var12, this.frwlQbGUGn);
         }

         for (int var27 = var6; var27 <= var8; var27++) {
            for (int var28 = var7; var28 <= var9; var28++) {
               long var29 = Long.MIN_VALUE;

               for (int var20 = 0; var20 < this.frUsSoZlUo.size(); var20++) {
                  CqJHARWxaT.NXNFGgtaLT var21 = this.frUsSoZlUo.get(var20);
                  if (var21.species() != CQJTBcZgCk.INSTANCE) {
                     long var22 = mkqLzbRAxI(var27, var28, var21.step(), var21.index());
                     List var24 = this.fdBexddksR.get(var22);
                     if (var24 == null) {
                        if (var15 == null) {
                           var14 = new WorldgenRandom(new XoroshiroRandomSource(this.seed));
                           WorldGenLevel var25 = this.mDQLryoMyz(var1, var13.terrain(), var14);
                           var15 = new PlacementContext[this.frUsSoZlUo.size()];

                           for (int var26 = 0; var26 < var15.length; var26++) {
                              var15[var26] = new PlacementContext(var25, this.world.generator(), Optional.of(this.frUsSoZlUo.get(var26).feature()));
                           }
                        }

                        if (var29 == Long.MIN_VALUE) {
                           var29 = var14.m_64690_(this.seed, var27 << 4, var28 << 4);
                        }

                        var14.m_190064_(var29, var21.index(), var21.step());
                        ArrayList var30 = new ArrayList();
                        this.place(var15[var20], var14, var21, var27, var28, var30);
                        var24 = var30.isEmpty() ? List.of() : var30;
                        milzpaHbMe(this.fdBexddksR, var22, var24, 262144);
                     }

                     var12.addAll(var24);
                  }
               }
            }
         }

         return new CqJHARWxaT.NXtdLlbBLU(var12, this.frwlQbGUGn);
      }

      private void place(PlacementContext var1, WorldgenRandom var2, CqJHARWxaT.NXNFGgtaLT var3, int var4, int var5, List<CqJHARWxaT.NPXPPxEJri> var6) {
         try {
            Stream var7 = Stream.of(new BlockPos(var4 << 4, this.minY, var5 << 4));
            String var8 = CqJHARWxaT.TRACE != null ? var3.step() + "/" + var3.index() : null;

            for (PlacementModifier var10 : var3.feature().f_191776_()) {
               var7 = var7.flatMap(var3x -> var10.m_213676_(var1, var2, var3x));
               if (var8 != null) {
                  List var11 = var7.toList();
                  var8 = var8 + " " + var10.getClass().getSimpleName();
                  CqJHARWxaT.TRACE.merge(var8, var11.size(), Integer::sum);
                  var7 = var11.stream();
               }
            }

            List var13 = var7.toList();
            if (var13.isEmpty()) {
               return;
            }

            for (CqJHARWxaT.NPXPPxEJri var15 : this.built(var3, var4, var5, var13)) {
               var6.add(var15);
            }
         } catch (StackOverflowError | LinkageError | RuntimeException var12) {
            if (this.fXqPxwOvxI.add(var3.species())) {
               SeedGenCore.LOGGER.info("SGVK D0033 {} {}", var3.species(), var12.toString());
            }
         }
      }

      private static long mkqLzbRAxI(int var0, int var1, int var2, int var3) {
         return (long)(var0 & 16777215) << 40 | (long)(var1 & 16777215) << 16 | (long)(var2 & 15) << 12 | var3 & 4095;
      }

      private static void milzpaHbMe(ConcurrentHashMap<Long, List<CqJHARWxaT.NPXPPxEJri>> var0, long var1, List<CqJHARWxaT.NPXPPxEJri> var3, int var4) {
         if (var0.size() >= var4) {
            var0.clear();
         }

         var0.put(var1, var3);
      }

      private List<CqJHARWxaT.NPXPPxEJri> built(CqJHARWxaT.NXNFGgtaLT var1, int var2, int var3, List<BlockPos> var4) {
         long var5 = mkqLzbRAxI(var2, var3, var1.step(), var1.index());
         List var7 = this.feXrENrCuk.get(var5);
         if (var7 != null) {
            return var7;
         }

         CqJHARWxaT.NGpspIyknj.NBFmjgqdxo var8 = this.fNwcqVKxHL.get();
         CnXxypmTFe.NsuxRlWsva var9 = CnXxypmTFe.growPlaced(
            var1.feature(), var1.index(), var1.step(), var8.terrain(), this.world, var8.biomes(), this.seed, var2, var3
         );
         ArrayList var10 = new ArrayList(var4.size());
         if (CqJHARWxaT.TRACE != null) {
            CqJHARWxaT.TRACE.merge(var1.step() + "/" + var1.index() + " grown " + (var9.positions().isEmpty() ? "empty" : "blocks"), 1, Integer::sum);
         }

         if (!var9.positions().isEmpty()) {
            BlockPos var11 = (BlockPos)var4.get(0);
            ArrayList var12 = new ArrayList(var9.positions().size());

            for (BlockPos var14 : var9.positions()) {
               var12.add(new BlockPos(var14.m_123341_() - var11.m_123341_(), var14.m_123342_() - this.minY, var14.m_123343_() - var11.m_123343_()));
            }

            String var15 = var1.species() == CQJTBcZgCk.INSTANCE ? "trees" : "iceberg";
            var10.add(new CqJHARWxaT.NPXPPxEJri(var11.m_123341_(), var11.m_123343_(), var1.species(), CMlVTAbKUC.mGBRPpPAUz(var15, var12, var9.states())));
         }

         milzpaHbMe(this.feXrENrCuk, var5, var10, 4096);
         return var10;
      }

      private WorldGenLevel mDQLryoMyz(CHGMGBDNqn var1, CnXxypmTFe.NiUZMBcBMl var2, WorldgenRandom var3) {
         return CnXxypmTFe.placementLevel(var2, this.world, var3, var1x -> var1.mDcWuJDTvg(var1x.m_123341_(), var1x.m_123342_(), var1x.m_123343_()), this.seed);
      }

      private record NBFmjgqdxo(CHGMGBDNqn sampler, CnXxypmTFe.NiUZMBcBMl terrain, Function<BlockPos, Holder<Biome>> biomes) {
      }

      private record NSNXOOZhPI(long[] positions, BlockState[] states) {
         static CqJHARWxaT.NGpspIyknj.NSNXOOZhPI of(CnXxypmTFe.NsuxRlWsva var0) {
            if (var0.positions() instanceof CnXxypmTFe.NScxLZjdRE var3) {
               return new CqJHARWxaT.NGpspIyknj.NSNXOOZhPI(var3.longs(), var0.states().toArray(new BlockState[0]));
            } else {
               long[] var1 = new long[var0.positions().size()];

               for (int var4 = 0; var4 < var1.length; var4++) {
                  var1[var4] = var0.positions().get(var4).m_121878_();
               }

               return new CqJHARWxaT.NGpspIyknj.NSNXOOZhPI(var1, var0.states().toArray(new BlockState[0]));
            }
         }

         CnXxypmTFe.NsuxRlWsva grown() {
            long[] var1 = this.positions;
            return new CnXxypmTFe.NsuxRlWsva(new CnXxypmTFe.NScxLZjdRE(var1), Arrays.asList(this.states));
         }
      }

      private static final class NXnrmbhbYR {
         final ConcurrentHashMap<Long, CqJHARWxaT.NGpspIyknj.NdRmGBBHfZ> done = new ConcurrentHashMap<>();
         final ConcurrentLinkedQueue<Long> fGuyRkilLh = new ConcurrentLinkedQueue<>();
      }

      private record NbTMhlqhfV(CqJHARWxaT.NPXPPxEJri site, CqJHARWxaT.NGpspIyknj.NsxJwTLasM plants) {
      }

      public record NcAQtClLqy(List<BlockPos> positions, List<BlockState> states) {
      }

      private record NdRmGBBHfZ(int generation, CompletableFuture<CqJHARWxaT.NGpspIyknj.NSNXOOZhPI> result) {
         CqJHARWxaT.NGpspIyknj.NSNXOOZhPI ready(CqJHARWxaT.NGpspIyknj.NjPaVsBWwJ var1) {
            return this.generation != var1.fwXumxpsae && !this.result.isDone() ? null : this.result.join();
         }
      }

      private static final class NjPaVsBWwJ {
         final int x;
         final int z;
         final int fwXumxpsae;
         final CqJHARWxaT.NGpspIyknj.NXnrmbhbYR fflgdapUZX;

         NjPaVsBWwJ(int var1, int var2, int var3, CqJHARWxaT.NGpspIyknj.NXnrmbhbYR var4) {
            this.x = var1;
            this.z = var2;
            this.fwXumxpsae = var3;
            this.fflgdapUZX = var4;
         }

         long mTBugUsQXI(long var1) {
            long var3 = (int)(var1 >> 32) - this.x;
            long var5 = (int)var1 - this.z;
            return Math.max(Math.abs(var3), Math.abs(var5)) << 50 | var3 * var3 + var5 * var5 << 28 | var3 + 8192L << 14 | var5 + 8192L;
         }
      }

      private record NsxJwTLasM(int[] xs, int[] zs, BlockState[][] states, long[] grounds, BlockState[] groundStates) {
         static final CqJHARWxaT.NGpspIyknj.NsxJwTLasM NONE = new CqJHARWxaT.NGpspIyknj.NsxJwTLasM(
            new int[0], new int[0], new BlockState[0][], new long[0], new BlockState[0]
         );
      }

      public interface NvkrdSYorY {
         BlockState at(int var1, int var2, int var3);

         int surface(Types var1, int var2, int var3);
      }
   }

   private static final class NMcbJvVQhE<T> {
      private final Long2ObjectLinkedOpenHashMap<T> fAbcHxfPbX = new Long2ObjectLinkedOpenHashMap();
      private final int fkgBTeNlWA;

      NMcbJvVQhE(int var1) {
         this.fkgBTeNlWA = var1;
      }

      synchronized T get(long var1) {
         return (T)this.fAbcHxfPbX.getAndMoveToLast(var1);
      }

      synchronized void mcbEGYJgCj(long var1, T var3) {
         this.fAbcHxfPbX.putAndMoveToLast(var1, var3);

         while (this.fAbcHxfPbX.size() > this.fkgBTeNlWA) {
            this.fAbcHxfPbX.removeFirst();
         }
      }
   }

   public record NPXPPxEJri(int x, int z, CdWbeBQrIi species, CMlVTAbKUC built) {
   }

   private record NXNFGgtaLT(CdWbeBQrIi species, PlacedFeature feature, int step, int index) {
   }

   public static final class NXtdLlbBLU {
      static final CqJHARWxaT.NXtdLlbBLU NONE = new CqJHARWxaT.NXtdLlbBLU(List.of(), Set.of());
      private final Set<ResourceKey<Biome>> fuaFivBSIF;
      private final int[] x;
      private final int[] z;
      private final CdWbeBQrIi[] frswUyQENQ;
      private final CMlVTAbKUC[] built;

      public boolean mQtvqfRtZW(Holder<Biome> var1) {
         return var1.m_203543_().map(var1x -> this.fuaFivBSIF.contains(var1x) && !CrTqrOLcrt.stampsNear((ResourceKey<Biome>)var1x)).orElse(false);
      }

      NXtdLlbBLU(List<CqJHARWxaT.NPXPPxEJri> var1, Set<ResourceKey<Biome>> var2) {
         this.fuaFivBSIF = var2;
         this.x = new int[var1.size()];
         this.z = new int[var1.size()];
         this.frswUyQENQ = new CdWbeBQrIi[var1.size()];
         this.built = new CMlVTAbKUC[var1.size()];

         for (int var3 = 0; var3 < var1.size(); var3++) {
            CqJHARWxaT.NPXPPxEJri var4 = (CqJHARWxaT.NPXPPxEJri)var1.get(var3);
            this.x[var3] = var4.x();
            this.z[var3] = var4.z();
            this.frswUyQENQ[var3] = var4.species();
            this.built[var3] = var4.built();
         }
      }

      public boolean mANVuIknpv() {
         return this.x.length == 0;
      }

      public int count() {
         return this.x.length;
      }

      public int x(int var1) {
         return this.x[var1];
      }

      public int z(int var1) {
         return this.z[var1];
      }

      public CdWbeBQrIi mPXqmWZSxN(int var1) {
         return this.frswUyQENQ[var1];
      }

      public CMlVTAbKUC built(int var1) {
         return this.built[var1];
      }
   }

   static final class NYVnvmrqJx implements CnXxypmTFe.NiUZMBcBMl {
      private static final BlockState fcvENNasIY = Blocks.f_50126_.m_49966_();
      private static final BlockState fTExAdzhwD = Blocks.f_50069_.m_49966_();
      private static final BlockState fdrzHYgLye = Blocks.f_49990_.m_49966_();
      private static final BlockState AIR = Blocks.f_50016_.m_49966_();
      private static final ThreadLocal<CdgybSMueM.NaOkNTrUGR> fKMJqLMUPJ = ThreadLocal.withInitial(CdgybSMueM.NaOkNTrUGR::new);
      private final CnXxypmTFe.NiUZMBcBMl fuYsEwZsXg;
      private final CHGMGBDNqn flvaSecgNQ;
      private final COOcuACjjM palette;
      private final long seed;
      private final int feaAhoQCCX;
      private final Function<BlockPos, Holder<Biome>> biomes;
      private final ThreadLocal<MutableBlockPos> fPmMDBHsEq = ThreadLocal.withInitial(MutableBlockPos::new);
      private final ThreadLocal<CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy> columns = ThreadLocal.withInitial(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy::new);
      private final CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm fpYeFzcXba;
      private static final int fhmvUWplgR = 8;
      private static final BlockState[] fYLAyRbEXw = new BlockState[8];
      private static final int fydhcYCSLT = 3;
      private static final int fUDVkariWI = 64;

      NYVnvmrqJx(CnXxypmTFe.NiUZMBcBMl var1, CHGMGBDNqn var2, COOcuACjjM var3, long var4, int var6, Function<BlockPos, Holder<Biome>> var7) {
         this(var1, var2, var3, var4, var6, var7, null);
      }

      NYVnvmrqJx(
         CnXxypmTFe.NiUZMBcBMl var1,
         CHGMGBDNqn var2,
         COOcuACjjM var3,
         long var4,
         int var6,
         Function<BlockPos, Holder<Biome>> var7,
         CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm var8
      ) {
         this.fpYeFzcXba = var8;
         this.biomes = var7;
         this.fuYsEwZsXg = var1;
         this.flvaSecgNQ = var2;
         this.palette = var3;
         this.seed = var4;
         this.feaAhoQCCX = var6;
      }

      private int mppQehTXMH(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var1, int var2, int var3) {
         long var4 = (long)var2 << 32 | var3 & 4294967295L;
         int var6 = (int)(HashCommon.mix(var4) & 4095L);
         if (var1.keys[var6] != var4) {
            var1.keys[var6] = var4;
            var1.ftuXuivAGe[var6] = Integer.MIN_VALUE;
            var1.ground[var6] = null;
            var1.filler[var6] = null;
            var1.fsCLXyRUlJ[var6] = 0;
            var1.water[var6] = Integer.MIN_VALUE;
            var1.caves[var6] = null;
         }

         return var6;
      }

      private int mnJaPxTKhk(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var1, int var2, int var3, int var4) {
         if (var1.water[var2] == Integer.MIN_VALUE) {
            int var5 = this.fuYsEwZsXg.waterTop(var3, var4);
            var1.water[var2] = var5 == Integer.MIN_VALUE ? this.feaAhoQCCX : var5;
         }

         return var1.water[var2];
      }

      @Override
      public int waterTop(int var1, int var2) {
         CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var3 = this.columns.get();
         return this.mnJaPxTKhk(var3, this.mppQehTXMH(var3, var1, var2), var1, var2);
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var4 = this.columns.get();
         int var5 = this.mppQehTXMH(var4, var1, var3);
         if (var4.ftuXuivAGe[var5] == Integer.MIN_VALUE) {
            var4.ftuXuivAGe[var5] = this.fuYsEwZsXg.surface(Types.OCEAN_FLOOR_WG, var1, var3) - 1;
         }

         int var6 = var4.ftuXuivAGe[var5];
         int var7 = this.mnJaPxTKhk(var4, var5, var1, var3);
         if (var2 == var7 - 1 && var6 < var7 - 1 && var7 >= this.feaAhoQCCX) {
            if (var4.fsCLXyRUlJ[var5] == 0) {
               var4.fsCLXyRUlJ[var5] = (byte)(this.mjUWCbrrze(var1, var3) ? 2 : 1);
            }

            if (var4.fsCLXyRUlJ[var5] == 2) {
               return fcvENNasIY;
            }
         }

         if (var2 > var6) {
            return var2 < this.mnJaPxTKhk(var4, var5, var1, var3) ? fdrzHYgLye : AIR;
         }

         if (var2 < var6 && var2 >= var6 - 8) {
            BlockState var8 = this.caves(var4, var5, var1, var6, var3)[var6 - 1 - var2];
            if (var8 != null) {
               return var8;
            }
         }

         if (var2 > var6 - 4) {
            if (var4.ground[var5] == null) {
               this.cover(var4, var5, var1, var6, var3);
            }

            return var2 == var6 ? var4.ground[var5] : var4.filler[var5];
         } else {
            return fTExAdzhwD;
         }
      }

      private BlockState[] caves(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var1, int var2, int var3, int var4, int var5) {
         BlockState[] var6 = var1.caves[var2];
         if (var6 == null) {
            var6 = fYLAyRbEXw;

            for (int var7 = 0; var7 < 8; var7++) {
               BlockState var8 = this.fuYsEwZsXg.caveUnder(var3, var4 - 1 - var7, var5);
               if (var8 != null) {
                  if (var6 == fYLAyRbEXw) {
                     var6 = new BlockState[8];
                  }

                  var6[var7] = var8;
               }
            }

            var1.caves[var2] = var6;
         }

         return var6;
      }

      private void cover(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var1, int var2, int var3, int var4, int var5) {
         CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx var6 = this.fpYeFzcXba == null ? null : this.fpYeFzcXba.get(var3, var4, var5);
         if (var6 != null) {
            var1.ground[var2] = var6.ground();
            var1.filler[var2] = var6.filler();
         } else {
            this.mqKTRTpFGo(var1, var2, var3, var4, var5);
            if (this.fpYeFzcXba != null) {
               this.fpYeFzcXba.mudnxnTemx(var3, var4, var5, var1.ground[var2], var1.filler[var2]);
            }
         }
      }

      private void mqKTRTpFGo(CqJHARWxaT.NYVnvmrqJx.NKusNJEcXy var1, int var2, int var3, int var4, int var5) {
         Holder var6 = this.biomes.apply(this.fPmMDBHsEq.get().m_122178_(var3, var4, var5));
         BlockState var7 = null;
         BlockState var8 = null;
         CdgybSMueM.NRiCKSPyGn var9 = CdgybSMueM.exactRuleFor(var6);
         if (var9 != null) {
            CdgybSMueM.NaOkNTrUGR var10 = fKMJqLMUPJ.get();
            int var11 = this.mnJaPxTKhk(var1, var2, var3, var5);
            var9.cover(var6, var3, var4, var5, var4 + 1 < var11 ? var11 : Integer.MIN_VALUE, var10);
            var7 = var10.top;
            var8 = var10.filler;
         }

         COOcuACjjM.NOvgORUvzy var16 = this.palette.mVqACRedVJ(var6);
         var1.ground[var2] = var7 != null ? var7 : var16.surfaceAt(var4);
         var1.filler[var2] = var8 != null ? var8 : var16.fillerAt(var4);
         int var17 = this.fuYsEwZsXg.beforeCarvers(var3, var5);
         if (var17 > var4 && var9 != null) {
            int var18 = this.mnJaPxTKhk(var1, var2, var3, var5);
            int var19 = var17 + 1 < var18 ? var18 : Integer.MIN_VALUE;
            BlockState var14 = var9.mfmMOkSjTV(var6, var3, var4, var5, var17 - var4 + 1, 64, var19);
            BlockState var15 = var9.mfmMOkSjTV(var6, var3, var4 - 1, var5, var17 - var4 + 2, 64, var19);
            var14 = var14 == null ? fTExAdzhwD : var14;
            var15 = var15 == null ? fTExAdzhwD : var15;
            if (!var14.m_60713_(Blocks.f_50493_)) {
               var1.ground[var2] = var14;
            }

            var1.filler[var2] = var15;
         } else if (var17 > var4) {
            int var12 = var17 - var4;
            BlockState var13 = var1.filler[var2];
            if (var12 > 3) {
               var1.ground[var2] = fTExAdzhwD;
               var1.filler[var2] = fTExAdzhwD;
            } else if (var13 != null && var13.m_60713_(Blocks.f_50493_)) {
               var1.filler[var2] = var12 + 1 > 3 ? fTExAdzhwD : var13;
            } else if (var13 != null) {
               var1.ground[var2] = var13;
               var1.filler[var2] = var12 + 1 > 3 ? fTExAdzhwD : var13;
            }
         }
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         int var4 = this.fuYsEwZsXg.surface(var1, var2, var3);
         if (var1 == Types.OCEAN_FLOOR || var1 == Types.OCEAN_FLOOR_WG) {
            int var5 = this.fuYsEwZsXg.surface(Types.OCEAN_FLOOR_WG, var2, var3) - 1;
            if (!this.at(var2, var5, var3).m_280555_()) {
               return var5;
            }
         }

         return var4;
      }

      private boolean mjUWCbrrze(int var1, int var2) {
         return ((Biome)this.flvaSecgNQ.mDcWuJDTvg(var1, this.feaAhoQCCX, var2).m_203334_()).m_198904_(new BlockPos(var1, this.feaAhoQCCX - 1, var2));
      }

      static final class NEYAXLFxHm {
         private static final int fuzmdRWVgV = 262144;
         private final CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx[] fWGnljKBJI = new CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx[262144];

         private static long mXxXwqhJRI(int var0, int var1, int var2) {
            return (var0 & 67108863L) << 38 | (var2 & 67108863L) << 12 | var1 + 2048 & 4095L;
         }

         CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx get(int var1, int var2, int var3) {
            long var4 = mXxXwqhJRI(var1, var2, var3);
            CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx var6 = this.fWGnljKBJI[(int)(HashCommon.mix(var4) & 262143L)];
            return var6 != null && var6.key == var4 ? var6 : null;
         }

         void mudnxnTemx(int var1, int var2, int var3, BlockState var4, BlockState var5) {
            long var6 = mXxXwqhJRI(var1, var2, var3);
            this.fWGnljKBJI[(int)(HashCommon.mix(var6) & 262143L)] = new CqJHARWxaT.NYVnvmrqJx.NEYAXLFxHm.NuNvwPzwpx(var6, var4, var5);
         }

         private record NuNvwPzwpx(long key, BlockState ground, BlockState filler) {
         }
      }

      private static final class NKusNJEcXy {
         static final int fTgvOWinsN = 4096;
         final long[] keys = new long[4096];
         final int[] ftuXuivAGe = new int[4096];
         final BlockState[] ground = new BlockState[4096];
         final BlockState[] filler = new BlockState[4096];
         final byte[] fsCLXyRUlJ = new byte[4096];
         final int[] water = new int[4096];
         final BlockState[][] caves = new BlockState[4096][];

         NKusNJEcXy() {
            Arrays.fill(this.keys, Long.MIN_VALUE);
         }
      }
   }

   private static final class NrdwaPdMTw implements CnXxypmTFe.NiUZMBcBMl {
      private final CnXxypmTFe.NiUZMBcBMl ground;
      private final CMlVTAbKUC.NhSOjnmmxT[] columns;
      private final int faPVvPxXrg;
      private final int fdtEMunaon;
      private final int minY;

      NrdwaPdMTw(CnXxypmTFe.NiUZMBcBMl var1, CMlVTAbKUC.NhSOjnmmxT[] var2, int var3, int var4, int var5) {
         this.ground = var1;
         this.columns = var2;
         this.faPVvPxXrg = var3 << 4;
         this.fdtEMunaon = var4 << 4;
         this.minY = var5;
      }

      private CMlVTAbKUC.NhSOjnmmxT mqxJKLyiDn(int var1, int var2) {
         int var3 = var1 - this.faPVvPxXrg;
         int var4 = var2 - this.fdtEMunaon;
         return var3 >= 0 && var4 >= 0 && var3 < 16 && var4 < 16 ? this.columns[var4 << 4 | var3] : null;
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         CMlVTAbKUC.NhSOjnmmxT var4 = this.mqxJKLyiDn(var1, var3);
         if (var4 != null) {
            int var5 = var2 - this.minY;

            for (CMlVTAbKUC.NPFGPetUSB var9 : var4.spans()) {
               if (var5 >= var9.bottom() && var5 < var9.top()) {
                  return var9.state();
               }
            }
         }

         return this.ground.at(var1, var2, var3);
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         int var4 = this.ground.surface(var1, var2, var3);
         CMlVTAbKUC.NhSOjnmmxT var5 = this.mqxJKLyiDn(var2, var3);
         if (var5 == null) {
            return var4;
         }

         CMlVTAbKUC.NPFGPetUSB[] var6 = var5.spans();

         for (int var7 = var6.length - 1; var7 >= 0; var7--) {
            BlockState var8 = var6[var7].state();
            if (var1.m_64299_().test(var8)) {
               return Math.max(var4, this.minY + var6[var7].top());
            }
         }

         return var4;
      }

      @Override
      public int airFrom(int var1, int var2) {
         int var3 = this.ground.airFrom(var1, var2);
         CMlVTAbKUC.NhSOjnmmxT var4 = this.mqxJKLyiDn(var1, var2);
         if (var4 != null && var3 != Integer.MAX_VALUE) {
            CMlVTAbKUC.NPFGPetUSB[] var5 = var4.spans();
            return var5.length == 0 ? var3 : Math.max(var3, this.minY + var5[var5.length - 1].top());
         } else {
            return var3;
         }
      }

      @Override
      public int beforeCarvers(int var1, int var2) {
         return this.ground.beforeCarvers(var1, var2);
      }

      @Override
      public int waterTop(int var1, int var2) {
         return this.ground.waterTop(var1, var2);
      }

      @Override
      public BlockState caveUnder(int var1, int var2, int var3) {
         return this.ground.caveUnder(var1, var2, var3);
      }
   }
}
