package mobius.seedgen.p3e22e553;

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
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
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
import net.minecraft.world.level.levelgen.feature.AbstractHugeMushroomFeature;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature;
import net.minecraft.world.level.levelgen.feature.FallenTreeFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.IcebergFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature.Layer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class CNhGsBuggU {
   private static final int fRkjafddtg = 96;
   static final boolean ALL_VEGETATION = !"false".equals(System.getProperty("seedgen.allvegetation"));
   public static volatile CNhGsBuggU.NjnidhaNfq HOOK;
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
   private static final int fALhGZBQAp = 8192;
   private static final int fwKtzvUApE = 4096;
   private static final int fsruknypFK = 16;
   private static final int fARAioirIS = 262144;
   public static final Set<Integer> LEARNED_STEPS = Set.of(
      Decoration.RAW_GENERATION.ordinal(),
      Decoration.LAKES.ordinal(),
      Decoration.LOCAL_MODIFICATIONS.ordinal(),
      Decoration.SURFACE_STRUCTURES.ordinal(),
      Decoration.UNDERGROUND_DECORATION.ordinal(),
      Decoration.VEGETAL_DECORATION.ordinal()
   );
   private static final boolean fUXDTLoJfI = !"false".equals(System.getProperty("seedgen.beforeplants"));
   private static final boolean fDFvntbeoc = !"false".equals(System.getProperty("seedgen.toplayer"));
   private static final MethodHandle CLIMATE = mzHnzsyKzB();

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
      return CnYqTtyctg.isStandIn(var0);
   }

   static int reach() {
      return 96;
   }

   private CNhGsBuggU() {
   }

   static Function<BlockPos, Holder<Biome>> biomesAsTheGameAsks(CsHtdNXnNq var0, long var1) {
      CVrFKJqXKS var3 = new CVrFKJqXKS((var1x, var2, var3x) -> var0.mcTLXXrWRF(var1x << 2, var2 << 2, var3x << 2), BiomeManager.obfuscateSeed(var1));
      return var3::getBiome;
   }

   public static boolean underground(PlacedFeature var0) {
      boolean var1 = false;

      for (PlacementModifier var3 : var0.placement()) {
         String var4 = String.valueOf(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE.getKey(var3.codec()));
         if (var4.equals("minecraft:heightmap") || var4.equals("minecraft:surface_water_depth_filter")) {
            return false;
         }

         var1 |= var4.equals("minecraft:height_range");
      }

      return var1;
   }

   public static CNhGsBuggU.NewgfpTsHH forLearning(ChunkGenerator var0, ServerLevel var1, long var2, int var4, int var5, int var6, boolean var7) {
      CNhGsBuggU.NewgfpTsHH var8 = read(
         var0,
         var0.getBiomeSource().possibleBiomes(),
         var2,
         var4,
         var6,
         new CnYqTtyctg.NIENYyMsQF(var0, var4, var5, var1),
         var1.dimension().identifier().toString(),
         true
      );
      if (var8 != null) {
         var8.fRqJVLSspV = var7;
      }

      return var8;
   }

   public static CNhGsBuggU.NewgfpTsHH forLevel(ChunkGenerator var0, ServerLevel var1, long var2, int var4, int var5, int var6) {
      return read(
         var0,
         var0.getBiomeSource().possibleBiomes(),
         var2,
         var4,
         var6,
         new CnYqTtyctg.NIENYyMsQF(var0, var4, var5, var1),
         var1.dimension().identifier().toString()
      );
   }

   public static CNhGsBuggU.NewgfpTsHH read(
      ChunkGenerator var0, Iterable<Holder<Biome>> var1, long var2, int var4, int var5, CnYqTtyctg.NIENYyMsQF var6, String var7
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

   private static CNhGsBuggU.NewgfpTsHH read(
      ChunkGenerator var0, Iterable<Holder<Biome>> var1, long var2, int var4, int var5, CnYqTtyctg.NIENYyMsQF var6, String var7, boolean var8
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
         CsxmmRYPJh.active = CsxmmRYPJh.read(var9, var28, var6, var2, var4, var5);
      }

      ArrayList var29 = new ArrayList();
      HashMap var12 = new HashMap();
      HashSet var13 = new HashSet();
      HashSet var14 = new HashSet();
      HashSet var15 = new HashSet();

      for (Holder var17 : var9) {
         List var18 = ((Biome)var17.value()).getGenerationSettings().features();

         for (int var19 = 0; var19 < var18.size() && var19 < var28.size(); var19++) {
            for (Holder var21 : (HolderSet)var18.get(var19)) {
               int var22 = var19;
               var21.unwrapKey()
                  .ifPresent(
                     var3 -> NAMES.put(
                        var22 + "/" + ((StepFeatureData)var28.get(var22)).indexMapping().applyAsInt((PlacedFeature)var21.value()), var3.identifier().getPath()
                     )
                  );
               CHzmbJPuby var23 = var8
                  ? (LEARNED_STEPS.contains(var19) && !underground((PlacedFeature)var21.value()) ? CYtXORgFBt.INSTANCE : null)
                  : mIWPFjniyf((PlacedFeature)var21.value());
               boolean var24 = ALL_VEGETATION
                  && !var8
                  && var23 == null
                  && var19 == Decoration.VEGETAL_DECORATION.ordinal()
                  && var21.unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false)
                  && (CygqBurAyQ.EXACT_SEA_PLANTS || !CygqBurAyQ.isSeaPlant((PlacedFeature)var21.value()))
                  && !underground((PlacedFeature)var21.value());
               boolean var25 = !var8 && CygqBurAyQ.isVanillaDisk(var21);
               if (var25) {
                  var13.add((PlacedFeature)var21.value());
               }

               boolean var26 = fUXDTLoJfI
                  && !var8
                  && var23 == null
                  && !var25
                  && (
                     var19 == Decoration.LAKES.ordinal()
                        || var19 == Decoration.LOCAL_MODIFICATIONS.ordinal()
                        || var19 == Decoration.SURFACE_STRUCTURES.ordinal()
                        || fDFvntbeoc && var19 == Decoration.TOP_LAYER_MODIFICATION.ordinal() && !mLCqeWVQsJ((Biome)var17.value(), var4 + var0.getGenDepth())
                  )
                  && var21.unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false)
                  && !underground((PlacedFeature)var21.value());
               if (var26) {
                  var13.add((PlacedFeature)var21.value());
               }

               if ((var24 || var25 || var26 || CygqBurAyQ.FOLIAGE_FEATURES.contains((PlacedFeature)var21.value())) && var17.unwrapKey().isPresent()) {
                  int var27 = ((StepFeatureData)var28.get(var19)).indexMapping().applyAsInt((PlacedFeature)var21.value());
                  var12.computeIfAbsent((ResourceKey)var17.unwrapKey().get(), var0x -> new ArrayList<>())
                     .add(new CNhGsBuggU.NrWWGNkUOw(null, (PlacedFeature)var21.value(), var19, var27));
               }

               if (var23 != null) {
                  var17.unwrapKey().ifPresent(var14::add);
                  if (var23 == CYtXORgFBt.INSTANCE) {
                     var17.unwrapKey().ifPresent(var15::add);
                  }

                  if (!known(var29, (PlacedFeature)var21.value())) {
                     int var40 = ((StepFeatureData)var28.get(var19)).indexMapping().applyAsInt((PlacedFeature)var21.value());
                     var29.add(new CNhGsBuggU.NrWWGNkUOw(var23, (PlacedFeature)var21.value(), var19, var40));
                  }
               }
            }
         }
      }

      if (var29.isEmpty() && var12.isEmpty()) {
         return null;
      }

      SeedGenCore.LOGGER.debug("SGVK D0035 {} {}", var29.size(), var7);
      CNhGsBuggU.NewgfpTsHH var30 = new CNhGsBuggU.NewgfpTsHH(var2, var4, var5, var29, var6, var14, var15);
      var30.foliage = var12;
      var30.fHZPPuELsP = var13;
      HashMap var31 = new HashMap();

      for (Holder var33 : var9) {
         if (!var33.unwrapKey().isEmpty()) {
            for (HolderSet var35 : ((Biome)var33.value()).getGenerationSettings().features()) {
               for (Holder var37 : var35) {
                  for (CNhGsBuggU.NrWWGNkUOw var39 : var29) {
                     if (var39.species() == CYtXORgFBt.INSTANCE && var39.feature() == var37.value()) {
                        var31.computeIfAbsent((ResourceKey)var33.unwrapKey().get(), var0x -> new ArrayList<>()).add(var39);
                     }
                  }
               }
            }
         }
      }

      var30.fakomdNHQx = var31;
      var30.fQgvDNbOPz = var8;
      return var30;
   }

   private static MethodHandle mzHnzsyKzB() {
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

   private static boolean mlGvGnjZwF(Biome var0) {
      if (CLIMATE == null) {
         return true;
      }

      try {
         return (ClimateSettings)CLIMATE.invoke((Biome)var0).temperatureModifier() != TemperatureModifier.NONE;
      } catch (Throwable var2) {
         return true;
      }
   }

   private static boolean mLCqeWVQsJ(Biome var0, int var1) {
      return mlGvGnjZwF(var0) ? false : var0.getBaseTemperature() - (12.0F + Math.max(0, var1 - 80)) * 0.05F / 40.0F >= 0.15F;
   }

   private static boolean known(List<CNhGsBuggU.NrWWGNkUOw> var0, PlacedFeature var1) {
      for (CNhGsBuggU.NrWWGNkUOw var3 : var0) {
         if (var3.feature() == var1) {
            return true;
         }
      }

      return false;
   }

   private static CHzmbJPuby mIWPFjniyf(PlacedFeature var0) {
      Feature var1 = (Feature)var0.feature().value();
      if (var1 instanceof IcebergFeature var2) {
         return var2.state().is(Blocks.BLUE_ICE) ? CtEjngfolQ.BLUE_ICEBERG : CtEjngfolQ.ICEBERG;
      } else {
         return exactTrees && mNVvYUBevE(var1, 0) ? CYtXORgFBt.INSTANCE : null;
      }
   }

   private static boolean mNVvYUBevE(Feature var0, int var1) {
      if (var1 > 6) {
         return false;
      }

      if (!(var0 instanceof TreeFeature) && !(var0 instanceof FallenTreeFeature) && !(var0 instanceof AbstractHugeMushroomFeature)) {
         String var2 = String.valueOf(BuiltInRegistries.FEATURE_TYPE.getKey(var0.codec()));
         if (var2.equals("minecraft:spike")) {
            return true;
         }

         if (var2.equals("minecraft:coral_tree") || var2.equals("minecraft:coral_claw")) {
            return true;
         }

         if (var2.startsWith("dynamictrees:")) {
            return true;
         }

         if (var0 instanceof BlockColumnFeature var3) {
            RandomSource var4 = RandomSource.create(0L);

            for (Layer var6 : var3.layers()) {
               if (ClGzyzFDqt.mVvDVeUReA((BlockStateProvider)var6.state().value(), var4, BlockPos.ZERO).is(Blocks.CACTUS)) {
                  return true;
               }
            }
         }

         return var0.getSubFeatures().anyMatch(var2x -> var2x.value() != var0 && mNVvYUBevE((Feature)var2x.value(), var1 + 1));
      } else {
         return true;
      }
   }

   public record NCAytfotOu(int x, int z, CHzmbJPuby species, CmcpKDhWuF built) {
   }

   private static final class NDtyaSczHz implements CnYqTtyctg.NqfOJIFrPA {
      private final CnYqTtyctg.NqfOJIFrPA ground;
      private final CmcpKDhWuF.NoMJdZqMJx[] columns;
      private final int fknLDTWGhO;
      private final int fXNwEHUzpy;
      private final int minY;

      NDtyaSczHz(CnYqTtyctg.NqfOJIFrPA var1, CmcpKDhWuF.NoMJdZqMJx[] var2, int var3, int var4, int var5) {
         this.ground = var1;
         this.columns = var2;
         this.fknLDTWGhO = var3 << 4;
         this.fXNwEHUzpy = var4 << 4;
         this.minY = var5;
      }

      private CmcpKDhWuF.NoMJdZqMJx myWQwQgspF(int var1, int var2) {
         int var3 = var1 - this.fknLDTWGhO;
         int var4 = var2 - this.fXNwEHUzpy;
         return var3 >= 0 && var4 >= 0 && var3 < 16 && var4 < 16 ? this.columns[var4 << 4 | var3] : null;
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         CmcpKDhWuF.NoMJdZqMJx var4 = this.myWQwQgspF(var1, var3);
         if (var4 != null) {
            int var5 = var2 - this.minY;

            for (CmcpKDhWuF.NKsQsAJLgZ var9 : var4.spans()) {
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
         CmcpKDhWuF.NoMJdZqMJx var5 = this.myWQwQgspF(var2, var3);
         if (var5 == null) {
            return var4;
         }

         CmcpKDhWuF.NKsQsAJLgZ[] var6 = var5.spans();

         for (int var7 = var6.length - 1; var7 >= 0; var7--) {
            BlockState var8 = var6[var7].state();
            if (var1.isOpaque().test(var8)) {
               return Math.max(var4, this.minY + var6[var7].top());
            }
         }

         return var4;
      }

      @Override
      public int airFrom(int var1, int var2) {
         int var3 = this.ground.airFrom(var1, var2);
         CmcpKDhWuF.NoMJdZqMJx var4 = this.myWQwQgspF(var1, var2);
         if (var4 != null && var3 != Integer.MAX_VALUE) {
            CmcpKDhWuF.NKsQsAJLgZ[] var5 = var4.spans();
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

   public static final class NRYfardeGt {
      static final CNhGsBuggU.NRYfardeGt NONE = new CNhGsBuggU.NRYfardeGt(List.of(), Set.of());
      private final Set<ResourceKey<Biome>> fvPGMzzwgg;
      private final int[] x;
      private final int[] z;
      private final CHzmbJPuby[] fppaQizzbx;
      private final CmcpKDhWuF[] built;

      public boolean msFvSXRHoJ(Holder<Biome> var1) {
         return var1.unwrapKey().map(var1x -> this.fvPGMzzwgg.contains(var1x) && !CygqBurAyQ.stampsNear((ResourceKey<Biome>)var1x)).orElse(false);
      }

      NRYfardeGt(List<CNhGsBuggU.NCAytfotOu> var1, Set<ResourceKey<Biome>> var2) {
         this.fvPGMzzwgg = var2;
         this.x = new int[var1.size()];
         this.z = new int[var1.size()];
         this.fppaQizzbx = new CHzmbJPuby[var1.size()];
         this.built = new CmcpKDhWuF[var1.size()];

         for (int var3 = 0; var3 < var1.size(); var3++) {
            CNhGsBuggU.NCAytfotOu var4 = (CNhGsBuggU.NCAytfotOu)var1.get(var3);
            this.x[var3] = var4.x();
            this.z[var3] = var4.z();
            this.fppaQizzbx[var3] = var4.species();
            this.built[var3] = var4.built();
         }
      }

      public boolean mOyqpIVmnH() {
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

      public CHzmbJPuby mXYzXZiwvv(int var1) {
         return this.fppaQizzbx[var1];
      }

      public CmcpKDhWuF built(int var1) {
         return this.built[var1];
      }
   }

   public static final class NewgfpTsHH {
      private final long seed;
      private final int minY;
      private final int fOmRMZpZmT;
      private final List<CNhGsBuggU.NrWWGNkUOw> fYYfygKRLb;
      private final Set<ResourceKey<Biome>> fbBZSJVfRf;
      private final Set<ResourceKey<Biome>> fOgSEnfxAp;
      private final CnYqTtyctg.NIENYyMsQF world;
      private final ConcurrentHashMap<Long, List<CNhGsBuggU.NCAytfotOu>> fPbabldJPU = new ConcurrentHashMap<>();
      private final ConcurrentHashMap<Long, List<CNhGsBuggU.NCAytfotOu>> fJodRZHvBm = new ConcurrentHashMap<>();
      private final ThreadLocal<CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx> fflwZyVIvF = new ThreadLocal<>();
      private final Set<CHzmbJPuby> fTZiCnjDDp = ConcurrentHashMap.newKeySet();
      private final CNhGsBuggU.NrWWGNkUOw[] fSzGyuxZtn;
      private final List<PlacedFeature> fnTOVjCWnT;
      private final int[] fkmbdkKqhi;
      private final int[] fInEoRBSyk;
      private final CNhGsBuggU.NiNDSlugiF<CNhGsBuggU.NewgfpTsHH.NomMCLNSnI> fkvIsbJIxf = new CNhGsBuggU.NiNDSlugiF<>(16384);
      private final CskULpKKIo.NIUbAamgIj fVlpCmkxlN = new CskULpKKIo.NIUbAamgIj();
      private final CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn foVwziYhGc = new CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn();
      private final CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn fkNDwCRhsZ = new CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn();
      private final CNhGsBuggU.NiNDSlugiF<CnYqTtyctg.NqMSAOpRZx> ftxSTKLHLu = new CNhGsBuggU.NiNDSlugiF<>(4096);
      private static final int[][] fEkPmNXItU = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
      private static final int fcozunSHIn = 15;
      private volatile long fPLQWWYdOs = Long.MIN_VALUE;
      static final boolean frKfhzzqdb = !"false".equals(System.getProperty("seedgen.chained"));
      private static final int fIyvlewpuX = 2;
      private static final int fRqDyBfgPb = 40;
      private static final int fdsuDeElaa = 8192;
      private static final int fMssywAPCn = Integer.getInteger("seedgen.chainclosure", 96);
      private volatile CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl fSLYwDuCly;
      private final CNhGsBuggU.NiNDSlugiF<CnYqTtyctg.NqMSAOpRZx> fVUaMqVEaI = new CNhGsBuggU.NiNDSlugiF<>(4096);
      private volatile CSguGGThgt.NRdwrsPYnI structures;
      private final ThreadLocal<CShmMBuESA> fugWDjZseh = new ThreadLocal<>();
      private static final boolean fZwPoVsnyC = !"false".equals(System.getProperty("seedgen.runstructures"));
      private static final ConcurrentHashMap<BlockState, BlockState[]> fnyMCHLEQW = new ConcurrentHashMap<>();
      private static final ConcurrentHashMap<List<BlockState>, BlockState[]> fopgTMjuYb = new ConcurrentHashMap<>();
      private CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl fgqOwUnytn;
      private Map<ResourceKey<Biome>, List<CNhGsBuggU.NrWWGNkUOw>> foliage = Map.of();
      private Set<PlacedFeature> fHZPPuELsP = Set.of();
      private Map<ResourceKey<Biome>, List<CNhGsBuggU.NrWWGNkUOw>> fakomdNHQx = Map.of();
      private boolean fQgvDNbOPz;
      private boolean fRqJVLSspV;
      private final ConcurrentHashMap<PlacedFeature, long[]> fzwzbhQalF = new ConcurrentHashMap<>();
      private final Set<PlacedFeature> fsDhFrZPfW = ConcurrentHashMap.newKeySet();
      public static volatile Set<String> fAafCGltiP = Set.of();
      private final Set<PlacedFeature> fAaKAnAYCE = ConcurrentHashMap.newKeySet();
      private static final long fzdiwavIDD = 50000000L;
      private static final int fHANvKjegR = 24;
      private final ConcurrentHashMap<Long, CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl> fwoSzHqiba = new ConcurrentHashMap<>();
      private final ThreadLocal<CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx> fbHqTgTciJ = new ThreadLocal<>();

      public boolean mdpRIiwJfJ(Holder<Biome> var1) {
         for (HolderSet var3 : ((Biome)var1.value()).getGenerationSettings().features()) {
            for (Holder var5 : var3) {
               if (this.fAaKAnAYCE.contains(var5.value()) && CNhGsBuggU.mIWPFjniyf((PlacedFeature)var5.value()) == null) {
                  return true;
               }
            }
         }

         return false;
      }

      CskULpKKIo.NIUbAamgIj maYDIJfpgl() {
         return this.fVlpCmkxlN;
      }

      private CNhGsBuggU.NewgfpTsHH.NomMCLNSnI mzmUclTfyi(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3) {
         long var4 = mUMBsTsQIn(var2, var3, 15, 2050);
         CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var6 = this.fkvIsbJIxf.get(var4);
         if (var6 != null) {
            return var6;
         }

         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var7 = this.mLtNMpxMPQ(var1.sampler());
         ArrayList var8 = new ArrayList(4);

         for (int var9 = 0; var9 < 8; var9++) {
            if ((15 & 1 << var9) != 0) {
               var8.add(this.mvsJSxmNRF(var7, var2 + fEkPmNXItU[var9][0], var3 + fEkPmNXItU[var9][1]));
            }
         }

         CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var10 = this.mCWRwSFqaw(this.decorate(var7, var2, var3, true, var8), var2, var3);
         this.fkvIsbJIxf.mRxRyPRANz(var4, var10);
         return var10;
      }

      private CNhGsBuggU.NewgfpTsHH.NomMCLNSnI mLarIWzNRn(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3) {
         if (CsjTOKJYhP.mcconJpJnH(this.dimension(), var2, var3)) {
            long var14 = mUMBsTsQIn(var2, var3, 15, 2051);
            CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var15 = this.fkvIsbJIxf.get(var14);
            if (var15 != null) {
               return var15;
            }

            CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var16 = this.mCWRwSFqaw(this.mMcXmcxRXq(var1, var2, var3), var2, var3);
            this.fkvIsbJIxf.mRxRyPRANz(var14, var16);
            return var16;
         } else {
            CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var4 = this.fSLYwDuCly;
            boolean var5 = var4 != null && Math.max(Math.abs(var2 - var4.x), Math.abs(var3 - var4.z)) <= 40;
            boolean var6 = var4 != null && !var5;
            int var7 = var4 != null ? 0 : this.mMzAvBiope(var2, var3);
            long var8 = mUMBsTsQIn(var2, var3, 15, var5 ? 2048 : (var6 ? 2049 : var7));
            CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var10 = this.fkvIsbJIxf.get(var8);
            if (var10 != null) {
               return var10;
            }

            CnYqTtyctg.NqMSAOpRZx var11;
            if (var5) {
               var11 = this.mjAVudDLvG(var1, var4, var2, var3);
            } else if (var6) {
               var11 = this.mvsJSxmNRF(this.mLtNMpxMPQ(var1.sampler()), var2, var3);
            } else {
               ArrayList var12 = new ArrayList(4);

               for (int var13 = 0; var13 < 8; var13++) {
                  if ((var7 & 1 << var13) != 0) {
                     var12.add(this.mvsJSxmNRF(var1, var2 + fEkPmNXItU[var13][0], var3 + fEkPmNXItU[var13][1]));
                  }
               }

               var11 = this.decorate(var1, var2, var3, true, var12);
            }

            CNhGsBuggU.NewgfpTsHH.NomMCLNSnI var17 = this.mCWRwSFqaw(var11, var2, var3);
            this.fkvIsbJIxf.mRxRyPRANz(var8, var17);
            return var17;
         }
      }

      private CNhGsBuggU.NewgfpTsHH.NomMCLNSnI mCWRwSFqaw(CnYqTtyctg.NqMSAOpRZx var1, int var2, int var3) {
         int var4 = var2 << 4;
         int var5 = var3 << 4;
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var1.positions().size(); var8++) {
            BlockPos var9 = var1.positions().get(var8);
            BlockState var10 = var1.states().get(var8);
            if (!mOvBsueknz(var10)) {
               var6.add(new BlockPos(var9.getX() - var4, var9.getY() - this.minY, var9.getZ() - var5));
               var7.add(var10);
            }
         }

         CNhGsBuggU.NCAytfotOu var11 = var6.isEmpty()
            ? null
            : new CNhGsBuggU.NCAytfotOu(var4, var5, CYtXORgFBt.INSTANCE, CmcpKDhWuF.mbXAOBsxSz("trees", var6, var7));
         return new CNhGsBuggU.NewgfpTsHH.NomMCLNSnI(var11, plants(var1));
      }

      public void mlpAoNydRv(int var1, int var2) {
         long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
         if (var3 != this.fPLQWWYdOs) {
            this.fPLQWWYdOs = var3;
            CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var5 = this.fSLYwDuCly;
            if (frKfhzzqdb && (var5 == null || Math.max(Math.abs((var1 >> 4) - var5.x), Math.abs((var2 >> 4) - var5.z)) > 2)) {
               this.fSLYwDuCly = new CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl(
                  var1 >> 4, var2 >> 4, var5 == null ? 1 : var5.fUYYnHVLLg + 1, var5 == null ? new CNhGsBuggU.NewgfpTsHH.NVTLqASLLL() : var5.fhhWNXGsdr
               );
            }
         }
      }

      private static long mIePwIFaEZ(int var0, int var1) {
         return (long)var0 << 32 | var1 & 4294967295L;
      }

      private CnYqTtyctg.NqMSAOpRZx mjAVudDLvG(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var2, int var3, int var4) {
         long var5 = mIePwIFaEZ(var3, var4);
         CNhGsBuggU.NewgfpTsHH.NVTLqASLLL var7 = var2.fhhWNXGsdr;
         CNhGsBuggU.NewgfpTsHH.NGLWazryBd var8 = var7.done.get(var5);
         if (var8 != null) {
            CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var25 = var8.ready(var2);
            return var25 != null ? var25.grown() : this.decorate(var1, var3, var4, true, this.mCJRIzOPCy(var1, var2, var5));
         }

         LongOpenHashSet var9 = new LongOpenHashSet();
         LongArrayList var10 = new LongArrayList();
         var10.add(var5);

         while (!var10.isEmpty()) {
            long var11 = var10.removeLong(var10.size() - 1);
            if (var9.add(var11)) {
               if (var9.size() > fMssywAPCn) {
                  return this.mDfRMRbDXu(var1, var2, var3, var4);
               }

               long var13 = var2.mPaEMWurOK(var11);
               int var15 = (int)(var11 >> 32);
               int var16 = (int)var11;

               for (int var17 = -2; var17 <= 2; var17++) {
                  for (int var18 = -2; var18 <= 2; var18++) {
                     long var19 = mIePwIFaEZ(var15 + var17, var16 + var18);
                     if ((var17 != 0 || var18 != 0) && var2.mPaEMWurOK(var19) < var13 && !var7.done.containsKey(var19) && !var9.contains(var19)) {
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

         Arrays.sort(var12, Comparator.comparingLong(var2::mPaEMWurOK));
         CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var28 = null;
         Long[] var14 = var12;
         int var30 = var14.length;

         for (int var31 = 0; var31 < var30; var31++) {
            long var32 = var14[var31];
            CNhGsBuggU.NewgfpTsHH.NGLWazryBd var33 = new CNhGsBuggU.NewgfpTsHH.NGLWazryBd(var2.fUYYnHVLLg, new CompletableFuture<>());
            CNhGsBuggU.NewgfpTsHH.NGLWazryBd var20 = var7.done.putIfAbsent(var32, var33);
            if (var20 != null) {
               if (var32 == var5) {
                  var28 = var20.ready(var2);
                  if (var28 == null) {
                     var28 = CNhGsBuggU.NewgfpTsHH.NxrGjksPZa.of(this.decorate(var1, var3, var4, true, this.mCJRIzOPCy(var1, var2, var5)));
                  }
               }
            } else {
               var7.ftaiPjUkjM.add(var32);
               CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var21 = CNhGsBuggU.NewgfpTsHH.NxrGjksPZa.of(new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of()));

               try {
                  var21 = CNhGsBuggU.NewgfpTsHH.NxrGjksPZa.of(this.decorate(var1, (int)(var32 >> 32), (int)var32, true, this.mCJRIzOPCy(var1, var2, var32)));
               } finally {
                  var33.result().complete(var21);
               }

               if (var32 == var5) {
                  var28 = var21;
               }
            }
         }

         while (var7.done.size() > 8192) {
            Long var29 = var7.ftaiPjUkjM.poll();
            if (var29 == null) {
               break;
            }

            var7.done.remove(var29);
         }

         return var28.grown();
      }

      private CnYqTtyctg.NqMSAOpRZx mDfRMRbDXu(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var2, int var3, int var4) {
         long var5 = mIePwIFaEZ(var3, var4);
         CNhGsBuggU.NewgfpTsHH.NGLWazryBd var7 = new CNhGsBuggU.NewgfpTsHH.NGLWazryBd(var2.fUYYnHVLLg, new CompletableFuture<>());
         CNhGsBuggU.NewgfpTsHH.NGLWazryBd var8 = var2.fhhWNXGsdr.done.putIfAbsent(var5, var7);
         if (var8 != null) {
            CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var13 = var8.ready(var2);
            return var13 != null ? var13.grown() : this.decorate(var1, var3, var4, true, this.mVdVmEZWEH(var1, var2, var5));
         }

         var2.fhhWNXGsdr.ftaiPjUkjM.add(var5);
         CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var9 = CNhGsBuggU.NewgfpTsHH.NxrGjksPZa.of(new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of()));

         try {
            var9 = CNhGsBuggU.NewgfpTsHH.NxrGjksPZa.of(this.decorate(var1, var3, var4, true, this.mVdVmEZWEH(var1, var2, var5)));
         } finally {
            var7.result().complete(var9);
         }

         CNhGsBuggU.CUT_SHORT.incrementAndGet();
         return var9.grown();
      }

      private List<CnYqTtyctg.NqMSAOpRZx> mVdVmEZWEH(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var2, long var3) {
         long var5 = var2.mPaEMWurOK(var3);
         int var7 = (int)(var3 >> 32);
         int var8 = (int)var3;
         ArrayList var9 = new ArrayList();

         for (int var10 = -2; var10 <= 2; var10++) {
            for (int var11 = -2; var11 <= 2; var11++) {
               if (var10 != 0 || var11 != 0) {
                  long var12 = mIePwIFaEZ(var7 + var10, var8 + var11);
                  CNhGsBuggU.NewgfpTsHH.NGLWazryBd var14 = var2.fhhWNXGsdr.done.get(var12);
                  CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var15 = var14 != null && var14.result().isDone() ? var14.result().join() : null;
                  if (var15 != null) {
                     var9.add(var15.grown());
                  } else if (var14 == null && var2.mPaEMWurOK(var12) < var5 && Math.abs(var10) <= 1 && Math.abs(var11) <= 1) {
                     var9.add(this.mvsJSxmNRF(var1, var7 + var10, var8 + var11));
                  }
               }
            }
         }

         return var9;
      }

      private List<CnYqTtyctg.NqMSAOpRZx> mCJRIzOPCy(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var2, long var3) {
         long var5 = var2.mPaEMWurOK(var3);
         int var7 = (int)(var3 >> 32);
         int var8 = (int)var3;
         ArrayList var9 = new ArrayList();

         for (int var10 = -2; var10 <= 2; var10++) {
            for (int var11 = -2; var11 <= 2; var11++) {
               if (var10 != 0 || var11 != 0) {
                  long var12 = mIePwIFaEZ(var7 + var10, var8 + var11);
                  CNhGsBuggU.NewgfpTsHH.NGLWazryBd var14 = var2.fhhWNXGsdr.done.get(var12);
                  if (var14 != null && var14.generation() != var2.fUYYnHVLLg) {
                     CNhGsBuggU.NewgfpTsHH.NxrGjksPZa var15 = var14.ready(var2);
                     if (var15 != null) {
                        var9.add(var15.grown());
                     }
                  } else if (var2.mPaEMWurOK(var12) < var5) {
                     var9.add(var14 != null ? var14.result().join().grown() : this.mjAVudDLvG(var1, var2, var7 + var10, var8 + var11));
                  }
               }
            }
         }

         return var9;
      }

      private int mMzAvBiope(int var1, int var2) {
         long var3 = this.fPLQWWYdOs;
         return var3 == Long.MIN_VALUE ? 15 : mqdCAoIjOT(var1, var2, (int)(var3 >> 32), (int)var3);
      }

      private static int mqdCAoIjOT(int var0, int var1, int var2, int var3) {
         long var4 = muTQmGqJxM(var0 - var2, var1 - var3);
         int var6 = 0;

         for (int var7 = 0; var7 < 8; var7++) {
            if (muTQmGqJxM(var0 + fEkPmNXItU[var7][0] - var2, var1 + fEkPmNXItU[var7][1] - var3) < var4) {
               var6 |= 1 << var7;
            }
         }

         return var6;
      }

      private static long muTQmGqJxM(long var0, long var2) {
         return Math.max(Math.abs(var0), Math.abs(var2)) << 40 | var0 * var0 + var2 * var2;
      }

      private ResourceKey<Level> dimension() {
         return this.world.any() != null ? this.world.any().dimension() : (this.world.level() != null ? this.world.level().dimension() : null);
      }

      private CnYqTtyctg.NqMSAOpRZx mMcXmcxRXq(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3) {
         long var4 = mUMBsTsQIn(var2, var3, 15, 2052);
         CnYqTtyctg.NqMSAOpRZx var6 = this.fVUaMqVEaI.get(var4);
         if (var6 != null) {
            return var6;
         }

         int[][] var7 = CsjTOKJYhP.mNopgSRAxZ(var2, var3);
         ArrayList var8 = new ArrayList(var7.length);

         for (int[] var12 : var7) {
            var8.add(this.mMcXmcxRXq(var1, var2 + var12[0], var3 + var12[1]));
         }

         CnYqTtyctg.NqMSAOpRZx var13 = this.decorate(var1, var2, var3, true, var8);
         this.fVUaMqVEaI.mRxRyPRANz(var4, var13);
         return var13;
      }

      private CnYqTtyctg.NqMSAOpRZx mvsJSxmNRF(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3) {
         long var4 = mUMBsTsQIn(var2, var3, 15, 4095);
         CnYqTtyctg.NqMSAOpRZx var6 = this.ftxSTKLHLu.get(var4);
         if (var6 != null) {
            return var6;
         }

         CnYqTtyctg.NqMSAOpRZx var7 = this.decorate(var1, var2, var3, true, List.of());
         this.ftxSTKLHLu.mRxRyPRANz(var4, var7);
         return var7;
      }

      private CnYqTtyctg.NqMSAOpRZx decorate(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3, boolean var4, List<CnYqTtyctg.NqMSAOpRZx> var5) {
         long var6 = System.nanoTime();

         try {
            return this.mLptxkqMPN(var1, var2, var3, var4, var5);
         } finally {
            CNhGsBuggU.RUN_NANOS.addAndGet(System.nanoTime() - var6);
            (!var4 ? CNhGsBuggU.PLANT_RUNS : (var5.isEmpty() ? CNhGsBuggU.ALONE_RUNS : CNhGsBuggU.TREE_RUNS)).incrementAndGet();
         }
      }

      public void structures(CSguGGThgt.NRdwrsPYnI var1) {
         this.structures = var1;
      }

      private CnYqTtyctg.NqfOJIFrPA mkemrHbkxX(CsHtdNXnNq var1, CnYqTtyctg.NqfOJIFrPA var2, int var3, int var4) {
         CSguGGThgt.NRdwrsPYnI var5 = this.structures;
         if (var5 != null && fZwPoVsnyC) {
            CShmMBuESA var6 = this.fugWDjZseh.get();
            if (var6 == null || var6.sampler() != var1) {
               var6 = new CShmMBuESA(var1, this.minY, var5);
               this.fugWDjZseh.set(var6);
            }

            var6.mnHYNauRLZ(var3 << 4, var4 << 4, 16);
            if (var6.mghVlEeoqI()) {
               return var2;
            }

            CmcpKDhWuF.NoMJdZqMJx[] var7 = new CmcpKDhWuF.NoMJdZqMJx[256];
            int[] var8 = new int[1];
            boolean var9 = false;

            for (int var10 = 0; var10 < 256; var10++) {
               int var11 = (var3 << 4) + (var10 & 15);
               int var12 = (var4 << 4) + (var10 >> 4);
               CmcpKDhWuF.NoMJdZqMJx var13 = var6.mUiCNrBktQ(var11, var12, () -> {
                  int var4x = var2.surface(Types.WORLD_SURFACE_WG, var11, var12);
                  return var4x == Integer.MIN_VALUE ? Integer.MIN_VALUE : var4x - 1 - this.minY;
               }, var8);
               if (var13 != null && var13.spans().length > 0) {
                  var7[var10] = var13;
                  var9 = true;
               }
            }

            var6.clear();
            return var9 ? new CNhGsBuggU.NDtyaSczHz(var2, var7, var3, var4, this.minY) : var2;
         } else {
            return var2;
         }
      }

      private CnYqTtyctg.NqMSAOpRZx mLptxkqMPN(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, int var2, int var3, boolean var4, List<CnYqTtyctg.NqMSAOpRZx> var5) {
         TreeSet var6 = new TreeSet<>(Comparator.comparingInt(CNhGsBuggU.NrWWGNkUOw::step).thenComparingInt(CNhGsBuggU.NrWWGNkUOw::index));
         HashSet var7 = new HashSet();

         for (int var8 = -1; var8 <= 4; var8++) {
            for (int var9 = -1; var9 <= 4; var9++) {
               int var10 = (var2 << 4) + var8 * 4 + 2;
               int var11 = (var3 << 4) + var9 * 4 + 2;
               int var12 = var1.terrain().surface(Types.WORLD_SURFACE_WG, var10, var11);
               var1.sampler().mcTLXXrWRF(var10, var12, var11).unwrapKey().ifPresent(var7::add);
            }
         }

         boolean var22 = false;

         for (ResourceKey var25 : var7) {
            if (var4 && (this.fQgvDNbOPz || !CygqBurAyQ.stampsNear(var25))) {
               List var27 = this.fakomdNHQx.getOrDefault(var25, List.of());
               var22 |= !var27.isEmpty();
               var6.addAll(var27);
            }

            var6.addAll(this.foliage.getOrDefault(var25, List.of()));
         }

         if (!var22 && !this.fHZPPuELsP.isEmpty()) {
            var6.removeIf(var1x -> this.fHZPPuELsP.contains(var1x.feature()));
         }

         if (!this.fsDhFrZPfW.isEmpty()) {
            var6.removeIf(var1x -> this.fsDhFrZPfW.contains(var1x.feature()));
         }

         if (var6.isEmpty()) {
            return new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of());
         }

         ArrayList var24 = new ArrayList(var6.size());
         int[] var26 = new int[var6.size()];
         int[] var28 = new int[var6.size()];
         int var29 = 0;

         for (CNhGsBuggU.NrWWGNkUOw var14 : var6) {
            var24.add(var14.feature());
            var26[var29] = var14.index();
            var28[var29++] = var14.step();
         }

         long[] var30 = this.fQgvDNbOPz ? new long[var24.size()] : null;
         boolean[] var31 = this.fQgvDNbOPz ? new boolean[var24.size()] : null;
         CnYqTtyctg.NqfOJIFrPA var15 = var22 ? this.mkemrHbkxX(var1.sampler(), var1.terrain(), var2, var3) : var1.terrain();
         CnYqTtyctg.NqMSAOpRZx var16 = CnYqTtyctg.growChunk(var24, var26, var28, var15, this.world, var1.biomes(), this.seed, var2, var3, var5, var30, var31);
         if (var30 != null) {
            for (int var17 = 0; var17 < var30.length; var17++) {
               if (var31[var17]) {
                  this.fAaKAnAYCE.add((PlacedFeature)var24.get(var17));
               }

               long[] var18 = this.fzwzbhQalF.computeIfAbsent((PlacedFeature)var24.get(var17), var0 -> new long[2]);
               synchronized (var18) {
                  var18[0] += var30[var17];
                  var18[1]++;
                  if (var18[1] >= 24L
                     && var18[0] / var18[1] > 50000000L
                     && var28[var17] != Decoration.VEGETAL_DECORATION.ordinal()
                     && !CNhGsBuggU.mNVvYUBevE((Feature)((PlacedFeature)var24.get(var17)).feature().value(), 0)
                     && !this.fAaKAnAYCE.contains(var24.get(var17))
                     && !fAafCGltiP.contains(((PlacedFeature)var24.get(var17)).feature().unwrapKey().map(var0 -> var0.identifier().toString()).orElse(""))
                     && this.fsDhFrZPfW.add((PlacedFeature)var24.get(var17))) {
                     SeedGenCore.LOGGER.info("SGVK D0033 {} {}", CNhGsBuggU.NAMES.get(var28[var17] + "/" + var26[var17]), var18[0] / var18[1] / 1000000L);
                  }
               }
            }
         }

         return var16;
      }

      private static CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl plants(CnYqTtyctg.NqMSAOpRZx var0) {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();
         var3.defaultReturnValue(-1);
         LongArrayList var4 = null;
         ArrayList var5 = null;

         for (int var6 = 0; var6 < var0.positions().size(); var6++) {
            BlockPos var7 = var0.positions().get(var6);
            BlockState var8 = var0.states().get(var6);
            if (!mOvBsueknz(var8)) {
               if (mgriWtSVfs(var8)) {
                  if (var4 == null) {
                     var4 = new LongArrayList();
                     var5 = new ArrayList();
                  }

                  var4.add(var7.asLong());
                  var5.add(var8);
               }
            } else {
               long var9 = BlockPos.asLong(var7.getX(), 0, var7.getZ());
               int var11 = var3.get(var9);
               if (var11 < 0) {
                  var3.put(var9, var1.size());
                  var1.add(new int[]{var7.getX(), var7.getZ(), var7.getY()});
                  var2.add(new BlockState[]{var8});
               } else if (((int[])var1.get(var11))[2] + ((BlockState[])var2.get(var11)).length == var7.getY()) {
                  BlockState[] var12 = (BlockState[])var2.get(var11);
                  BlockState[] var13 = Arrays.copyOf(var12, var12.length + 1);
                  var13[var12.length] = var8;
                  var2.set(var11, var13);
               }
            }
         }

         if (var1.isEmpty() && var4 == null) {
            return CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl.NONE;
         }

         int[] var14 = new int[var1.size()];
         int[] var15 = new int[var1.size()];
         BlockState[][] var16 = new BlockState[var14.length][];

         for (int var17 = 0; var17 < var14.length; var17++) {
            var14[var17] = ((int[])var1.get(var17))[0];
            var15[var17] = ((int[])var1.get(var17))[1];
            var16[var17] = mYQsfiEWvz((BlockState[])var2.get(var17));
         }

         return new CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl(
            var14, var15, var16, var4 == null ? new long[0] : var4.toLongArray(), var5 == null ? new BlockState[0] : var5.toArray(new BlockState[0])
         );
      }

      private static boolean mgriWtSVfs(BlockState var0) {
         return var0.is(BlockTags.DIRT) || var0.is(BlockTags.SUPPORTS_VEGETATION) && !var0.is(Blocks.FARMLAND);
      }

      private static BlockState[] mYQsfiEWvz(BlockState[] var0) {
         if (var0.length == 1) {
            return fnyMCHLEQW.computeIfAbsent(var0[0], var1 -> var0);
         } else {
            return var0.length == 2 ? fopgTMjuYb.computeIfAbsent(List.of(var0[0], var0[1]), var1 -> var0) : var0;
         }
      }

      private static boolean mOvBsueknz(BlockState var0) {
         return ClGzyzFDqt.mCZyTNVkrb(var0) && (!var0.hasProperty(BlockStateProperties.HANGING) || !(Boolean)var0.getValue(BlockStateProperties.HANGING));
      }

      public boolean mjGrokRBPx() {
         return this.fSzGyuxZtn.length > 0;
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mLBeExhAqx(CsHtdNXnNq var1, int var2, int var3) {
         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var4 = this.mlGmuUVkDo(var1);
         List var5 = List.of(
            this.mvsJSxmNRF(var4, var2 - 1, var3 - 1),
            this.mvsJSxmNRF(var4, var2 - 1, var3),
            this.mvsJSxmNRF(var4, var2 - 1, var3 + 1),
            this.mvsJSxmNRF(var4, var2, var3 - 1)
         );
         CnYqTtyctg.NqMSAOpRZx var6 = this.decorate(var4, var2, var3, true, var5);
         return new CNhGsBuggU.NewgfpTsHH.NgHMYgyojf(var6.positions(), var6.states());
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mfjOMXnQgE(CsHtdNXnNq var1, int var2, int var3, int[][] var4) {
         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var5 = this.mlGmuUVkDo(var1);
         ArrayList var6 = new ArrayList();

         for (int[] var10 : var4) {
            var6.add(this.mvsJSxmNRF(var5, var2 + var10[0], var3 + var10[1]));
         }

         CnYqTtyctg.NqMSAOpRZx var11 = this.decorate(var5, var2, var3, true, var6);
         return new CNhGsBuggU.NewgfpTsHH.NgHMYgyojf(var11.positions(), var11.states());
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mqUxNHVZUo(CsHtdNXnNq var1, int var2, int var3, int var4, int var5) {
         CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var6 = this.fgqOwUnytn;
         if (var6 == null || var6.x != var4 || var6.z != var5) {
            this.fgqOwUnytn = var6 = new CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl(var4, var5, 0, new CNhGsBuggU.NewgfpTsHH.NVTLqASLLL());
         }

         CnYqTtyctg.NqMSAOpRZx var7 = this.mjAVudDLvG(this.mlGmuUVkDo(var1), var6, var2, var3);
         return new CNhGsBuggU.NewgfpTsHH.NgHMYgyojf(var7.positions(), var7.states());
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mLboYspbUG(CsHtdNXnNq var1, int var2, int var3, int var4, int var5) {
         int var6 = mqdCAoIjOT(var2, var3, var4, var5);
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < 8; var8++) {
            if ((var6 & 1 << var8) != 0) {
               var7.add(fEkPmNXItU[var8]);
            }
         }

         return this.mfjOMXnQgE(var1, var2, var3, var7.toArray(new int[0][]));
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mifOXtxYPg(
         CsHtdNXnNq var1, final CNhGsBuggU.NewgfpTsHH.NQwYLFktfs var2, int var3, int var4, List<CNhGsBuggU.NewgfpTsHH.NgHMYgyojf> var5
      ) {
         if (CPwPvXJpSu.ON) {
            CPwPvXJpSu.CHUNK.set(var3 + "," + var4);
         }

         CnYqTtyctg.NqfOJIFrPA var6 = new CnYqTtyctg.NqfOJIFrPA() {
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

         for (CNhGsBuggU.NewgfpTsHH.NgHMYgyojf var9 : var5) {
            var7.add(new CnYqTtyctg.NqMSAOpRZx(var9.positions(), var9.states()));
         }

         CnYqTtyctg.NqMSAOpRZx var10 = this.decorate(
            new CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx(var1, var6, CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed)), var3, var4, true, var7
         );
         return new CNhGsBuggU.NewgfpTsHH.NgHMYgyojf(var10.positions(), var10.states());
      }

      public CNhGsBuggU.NewgfpTsHH.NgHMYgyojf mOSULmVDNh(CsHtdNXnNq var1, int var2, int var3, List<CNhGsBuggU.NewgfpTsHH.NgHMYgyojf> var4) {
         ArrayList var5 = new ArrayList();

         for (CNhGsBuggU.NewgfpTsHH.NgHMYgyojf var7 : var4) {
            var5.add(new CnYqTtyctg.NqMSAOpRZx(var7.positions(), var7.states()));
         }

         CnYqTtyctg.NqMSAOpRZx var8 = this.decorate(this.mlGmuUVkDo(var1), var2, var3, true, var5);
         return new CNhGsBuggU.NewgfpTsHH.NgHMYgyojf(var8.positions(), var8.states());
      }

      public int mvLfuPnjpJ(CsHtdNXnNq var1, int var2, int var3) {
         return this.mlGmuUVkDo(var1).terrain().surface(Types.OCEAN_FLOOR_WG, var2, var3) - 1;
      }

      public int[] mCPEMBWmeN(CsHtdNXnNq var1, int var2, int var3) {
         int var4 = var1.mYDNvUxeWR(var2, var3, CClxoHvmmM.STANDARD, 1);
         int var5 = CskULpKKIo.fsQpTZzPiw ? CskULpKKIo.muFQUrjGWv(var1, var2, var3, var4) : var4;
         CUYnAqPJML var6 = this.fVlpCmkxlN.fluxdnGcVa;
         return new int[]{var4, var5, var6 == null ? var5 : var6.mnBLwjiLXD(var2, var3, var5)};
      }

      public int[] mKkmJDcfSp(int var1, int var2) {
         CUYnAqPJML var3 = this.fVlpCmkxlN.fluxdnGcVa;
         return var3 == null ? null : var3.mnrHETXeGz(var1, var2);
      }

      public int mXhDmwkJHL(CsHtdNXnNq var1, Types var2, int var3, int var4) {
         return this.mlGmuUVkDo(var1).terrain().surface(var2, var3, var4);
      }

      public BlockState mKvEESRovH(CsHtdNXnNq var1, int var2, int var3, int var4) {
         return this.mkemrHbkxX(var1, this.mlGmuUVkDo(var1).terrain(), var2 >> 4, var4 >> 4).at(var2, var3, var4);
      }

      public BlockState mPbvwFSoqe(CsHtdNXnNq var1, int var2, int var3, int var4) {
         return this.mlGmuUVkDo(var1).terrain().at(var2, var3, var4);
      }

      public int mEFxfrAlRL(CsHtdNXnNq var1, Types var2, int var3, int var4) {
         return this.mlGmuUVkDo(var1).terrain().surface(var2, var3, var4);
      }

      public Holder<Biome> mxVEkVOyBO(CsHtdNXnNq var1, int var2, int var3, int var4) {
         return this.mlGmuUVkDo(var1).biomes().apply(new BlockPos(var2, var3, var4));
      }

      private NewgfpTsHH(
         long var1,
         int var3,
         int var4,
         List<CNhGsBuggU.NrWWGNkUOw> var5,
         CnYqTtyctg.NIENYyMsQF var6,
         Set<ResourceKey<Biome>> var7,
         Set<ResourceKey<Biome>> var8
      ) {
         ArrayList var9 = new ArrayList();

         for (CNhGsBuggU.NrWWGNkUOw var11 : var5) {
            if (var11.species() == CYtXORgFBt.INSTANCE) {
               var9.add(var11);
            }
         }

         var9.sort(Comparator.comparingInt(CNhGsBuggU.NrWWGNkUOw::step).thenComparingInt(CNhGsBuggU.NrWWGNkUOw::index));
         this.fSzGyuxZtn = var9.toArray(new CNhGsBuggU.NrWWGNkUOw[0]);
         this.fnTOVjCWnT = var9.stream().map(CNhGsBuggU.NrWWGNkUOw::feature).toList();
         this.fkmbdkKqhi = var9.stream().mapToInt(CNhGsBuggU.NrWWGNkUOw::index).toArray();
         this.fInEoRBSyk = var9.stream().mapToInt(CNhGsBuggU.NrWWGNkUOw::step).toArray();
         this.fOgSEnfxAp = var8;
         this.seed = var1;
         this.minY = var3;
         this.fOmRMZpZmT = var4;
         this.fYYfygKRLb = var5;
         this.world = var6;
         if (CUYnAqPJML.fHCRExJJUP) {
            this.fVlpCmkxlN.fluxdnGcVa = CUYnAqPJML.mDhsMOtWKI(var6);
         }

         this.fbBZSJVfRf = var7;
      }

      public boolean mdMDcPhUGE() {
         return !this.foliage.isEmpty();
      }

      public Long2ObjectOpenHashMap<BlockState[]> mEAMkVwqZP(CsHtdNXnNq var1, int var2, int var3, int var4) {
         return this.mzwAqHoRGP(var1, var2, var3, var4, null);
      }

      public Long2ObjectOpenHashMap<BlockState[]> mzwAqHoRGP(CsHtdNXnNq var1, int var2, int var3, int var4, Long2ObjectOpenHashMap<BlockState> var5) {
         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var6 = this.mlGmuUVkDo(var1);
         Long2ObjectOpenHashMap var7 = new Long2ObjectOpenHashMap();

         for (int var8 = (var2 >> 4) - 1; var8 <= (var2 + var4 - 1 >> 4) + 1; var8++) {
            for (int var9 = (var3 >> 4) - 1; var9 <= (var3 + var4 - 1 >> 4) + 1; var9++) {
               CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl var10 = this.mmTTwfdNLQ(var6, var1, var8, var9);

               for (int var11 = 0; var11 < var10.xs().length; var11++) {
                  int var12 = var10.xs()[var11];
                  int var13 = var10.zs()[var11];
                  if (var12 >= var2 && var13 >= var3 && var12 < var2 + var4 && var13 < var3 + var4) {
                     var7.putIfAbsent(BlockPos.asLong(var12, 0, var13), var10.states()[var11]);
                     if (CNhGsBuggU.DEBUG_LITTER) {
                        CNhGsBuggU.LITTER.merge(BuiltInRegistries.BLOCK.getKey(var10.states()[var11][0].getBlock()).getPath(), 1L, Long::sum);
                     }
                  }
               }

               if (var5 != null) {
                  for (int var16 = 0; var16 < var10.grounds().length; var16++) {
                     long var17 = var10.grounds()[var16];
                     int var14 = BlockPos.getX(var17);
                     int var15 = BlockPos.getZ(var17);
                     if (var14 >= var2 && var15 >= var3 && var14 < var2 + var4 && var15 < var3 + var4) {
                        var5.putIfAbsent(var17, var10.groundStates()[var16]);
                     }
                  }
               }
            }
         }

         return var7;
      }

      private CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx mlGmuUVkDo(CsHtdNXnNq var1) {
         return this.mvkiZJzmcU(var1, this.fflwZyVIvF, true);
      }

      private CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx mLtNMpxMPQ(CsHtdNXnNq var1) {
         return this.mvkiZJzmcU(var1, this.fbHqTgTciJ, false);
      }

      private CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx mvkiZJzmcU(CsHtdNXnNq var1, ThreadLocal<CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx> var2, boolean var3) {
         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var4 = (CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx)var2.get();
         if (var4 == null || var4.sampler() != var1) {
            CsxmmRYPJh var5 = CsxmmRYPJh.active;
            var4 = new CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx(
               var1,
               var5 == null
                  ? new CNhGsBuggU.NkXbmjTFVg(
                     CskULpKKIo.terrain(var1, this.fOmRMZpZmT, this.fRqJVLSspV, this.fVlpCmkxlN, var3),
                     var1,
                     new CZlnhblvMF(),
                     this.seed,
                     this.fOmRMZpZmT,
                     CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed),
                     var3 ? this.foVwziYhGc : this.fkNDwCRhsZ
                  )
                  : var5.under(
                     new CNhGsBuggU.NkXbmjTFVg(
                        CskULpKKIo.terrain(var1, this.fOmRMZpZmT, this.fRqJVLSspV, this.fVlpCmkxlN, var3),
                        var1,
                        new CZlnhblvMF(),
                        this.seed,
                        this.fOmRMZpZmT,
                        CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed),
                        var3 ? this.foVwziYhGc : this.fkNDwCRhsZ
                     ),
                     var1
                  ),
               CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed)
            );
            var2.set(var4);
         }

         return var4;
      }

      private CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl mmTTwfdNLQ(CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var1, CsHtdNXnNq var2, int var3, int var4) {
         if (this.fSzGyuxZtn.length > 0) {
            return this.mLarIWzNRn(var1, var3, var4).plants();
         }

         long var5 = (long)(var3 & 16777215) << 24 | var4 & 16777215;
         CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl var7 = this.fwoSzHqiba.get(var5);
         if (var7 != null) {
            return var7;
         }

         CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl var8 = plants(this.decorate(var1, var3, var4, false, List.of()));
         if (this.fwoSzHqiba.size() >= 16384) {
            this.fwoSzHqiba.clear();
         }

         this.fwoSzHqiba.put(var5, var8);
         return var8;
      }

      public boolean mtlQaKFBZh(Holder<Biome> var1) {
         return var1.unwrapKey().map(this.fbBZSJVfRf::contains).orElse(false);
      }

      public boolean mzAvvyhcBY(CHzmbJPuby var1) {
         for (CNhGsBuggU.NrWWGNkUOw var3 : this.fYYfygKRLb) {
            if (var3.species() == var1) {
               return true;
            }
         }

         return false;
      }

      public CNhGsBuggU.NRYfardeGt maQAwPzXKK(CsHtdNXnNq var1, int var2, int var3, int var4) {
         return this.mERAwaCntG(var1, var2, var3, var4, false);
      }

      public CNhGsBuggU.NRYfardeGt mERAwaCntG(CsHtdNXnNq var1, int var2, int var3, int var4, boolean var5) {
         int var6 = var2 - 96 >> 4;
         int var7 = var3 - 96 >> 4;
         int var8 = var2 + var4 + 96 >> 4;
         int var9 = var3 + var4 + 96 >> 4;
         long var10 = (long)(var8 - var6 + 1) * (var9 - var7 + 1);
         if (var10 > 8192L) {
            return null;
         }

         ArrayList var12 = new ArrayList();
         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var13 = this.fflwZyVIvF.get();
         if (var13 == null || var13.sampler() != var1) {
            var13 = new CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx(
               var1,
               new CNhGsBuggU.NkXbmjTFVg(
                  CskULpKKIo.terrain(var1, this.fOmRMZpZmT, this.fRqJVLSspV, this.fVlpCmkxlN),
                  var1,
                  new CZlnhblvMF(),
                  this.seed,
                  this.fOmRMZpZmT,
                  CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed),
                  this.foVwziYhGc
               ),
               CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed)
            );
            this.fflwZyVIvF.set(var13);
         }

         WorldgenRandom var14 = null;
         PlacementContext[] var15 = null;
         if (this.fSzGyuxZtn.length > 0) {
            for (int var16 = var2 - 16 >> 4; var16 <= var2 + var4 + 16 >> 4; var16++) {
               for (int var17 = var3 - 16 >> 4; var17 <= var3 + var4 + 16 >> 4; var17++) {
                  CNhGsBuggU.NCAytfotOu var18 = (var5 ? this.mzmUclTfyi(var13, var16, var17) : this.mLarIWzNRn(var13, var16, var17)).site();
                  if (var18 != null) {
                     var12.add(var18);
                  }
               }
            }
         }

         if (this.fYYfygKRLb.size() == this.fSzGyuxZtn.length) {
            return new CNhGsBuggU.NRYfardeGt(var12, this.fOgSEnfxAp);
         }

         for (int var27 = var6; var27 <= var8; var27++) {
            for (int var28 = var7; var28 <= var9; var28++) {
               long var29 = Long.MIN_VALUE;

               for (int var20 = 0; var20 < this.fYYfygKRLb.size(); var20++) {
                  CNhGsBuggU.NrWWGNkUOw var21 = this.fYYfygKRLb.get(var20);
                  if (var21.species() != CYtXORgFBt.INSTANCE) {
                     long var22 = mUMBsTsQIn(var27, var28, var21.step(), var21.index());
                     List var24 = this.fJodRZHvBm.get(var22);
                     if (var24 == null) {
                        if (var15 == null) {
                           var14 = new WorldgenRandom(new XoroshiroRandomSource(this.seed));
                           WorldGenLevel var25 = this.mpFDvUcIZy(var1, var13.terrain(), var14);
                           var15 = new PlacementContext[this.fYYfygKRLb.size()];

                           for (int var26 = 0; var26 < var15.length; var26++) {
                              var15[var26] = new PlacementContext(var25, this.world.generator(), Optional.of(this.fYYfygKRLb.get(var26).feature()));
                           }
                        }

                        if (var29 == Long.MIN_VALUE) {
                           var29 = var14.setDecorationSeed(this.seed, var27 << 4, var28 << 4);
                        }

                        var14.setFeatureSeed(var29, var21.index(), var21.step());
                        ArrayList var30 = new ArrayList();
                        this.place(var15[var20], var14, var21, var27, var28, var30);
                        var24 = var30.isEmpty() ? List.of() : var30;
                        mVxNjdUrfT(this.fJodRZHvBm, var22, var24, 262144);
                     }

                     var12.addAll(var24);
                  }
               }
            }
         }

         return new CNhGsBuggU.NRYfardeGt(var12, this.fOgSEnfxAp);
      }

      private void place(PlacementContext var1, WorldgenRandom var2, CNhGsBuggU.NrWWGNkUOw var3, int var4, int var5, List<CNhGsBuggU.NCAytfotOu> var6) {
         try {
            List var7 = CawnKHIKZE.all(var3.feature().placement(), var1, var2, new BlockPos(var4 << 4, this.minY, var5 << 4));
            if (CNhGsBuggU.TRACE != null) {
               CNhGsBuggU.TRACE.merge(var3.step() + "/" + var3.index(), var7.size(), Integer::sum);
            }

            if (var7.isEmpty()) {
               return;
            }

            for (CNhGsBuggU.NCAytfotOu var9 : this.built(var3, var4, var5, var7)) {
               var6.add(var9);
            }
         } catch (StackOverflowError | LinkageError | RuntimeException var10) {
            if (this.fTZiCnjDDp.add(var3.species())) {
               SeedGenCore.LOGGER.info("SGVK D0034 {} {}", var3.species(), var10.toString());
            }
         }
      }

      private static long mUMBsTsQIn(int var0, int var1, int var2, int var3) {
         return (long)(var0 & 16777215) << 40 | (long)(var1 & 16777215) << 16 | (long)(var2 & 15) << 12 | var3 & 4095;
      }

      private static void mVxNjdUrfT(ConcurrentHashMap<Long, List<CNhGsBuggU.NCAytfotOu>> var0, long var1, List<CNhGsBuggU.NCAytfotOu> var3, int var4) {
         if (var0.size() >= var4) {
            var0.clear();
         }

         var0.put(var1, var3);
      }

      private List<CNhGsBuggU.NCAytfotOu> built(CNhGsBuggU.NrWWGNkUOw var1, int var2, int var3, List<BlockPos> var4) {
         long var5 = mUMBsTsQIn(var2, var3, var1.step(), var1.index());
         List var7 = this.fPbabldJPU.get(var5);
         if (var7 != null) {
            return var7;
         }

         CNhGsBuggU.NewgfpTsHH.NOGfCzmEdx var8 = this.fflwZyVIvF.get();
         CnYqTtyctg.NqMSAOpRZx var9 = CnYqTtyctg.growPlaced(
            var1.feature(), var1.index(), var1.step(), var8.terrain(), this.world, var8.biomes(), this.seed, var2, var3
         );
         ArrayList var10 = new ArrayList(var4.size());
         if (CNhGsBuggU.TRACE != null) {
            CNhGsBuggU.TRACE.merge(var1.step() + "/" + var1.index() + " grown " + (var9.positions().isEmpty() ? "empty" : "blocks"), 1, Integer::sum);
         }

         if (!var9.positions().isEmpty()) {
            BlockPos var11 = (BlockPos)var4.get(0);
            ArrayList var12 = new ArrayList(var9.positions().size());

            for (BlockPos var14 : var9.positions()) {
               var12.add(new BlockPos(var14.getX() - var11.getX(), var14.getY() - this.minY, var14.getZ() - var11.getZ()));
            }

            String var15 = var1.species() == CYtXORgFBt.INSTANCE ? "trees" : "iceberg";
            var10.add(new CNhGsBuggU.NCAytfotOu(var11.getX(), var11.getZ(), var1.species(), CmcpKDhWuF.mbXAOBsxSz(var15, var12, var9.states())));
         }

         mVxNjdUrfT(this.fPbabldJPU, var5, var10, 4096);
         return var10;
      }

      private WorldGenLevel mpFDvUcIZy(CsHtdNXnNq var1, CnYqTtyctg.NqfOJIFrPA var2, WorldgenRandom var3) {
         return CnYqTtyctg.placementLevel(var2, this.world, var3, var1x -> var1.mcTLXXrWRF(var1x.getX(), var1x.getY(), var1x.getZ()), this.seed);
      }

      private record NGLWazryBd(int generation, CompletableFuture<CNhGsBuggU.NewgfpTsHH.NxrGjksPZa> result) {
         CNhGsBuggU.NewgfpTsHH.NxrGjksPZa ready(CNhGsBuggU.NewgfpTsHH.NUEYIJCAzl var1) {
            return this.generation != var1.fUYYnHVLLg && !this.result.isDone() ? null : this.result.join();
         }
      }

      private record NOGfCzmEdx(CsHtdNXnNq sampler, CnYqTtyctg.NqfOJIFrPA terrain, Function<BlockPos, Holder<Biome>> biomes) {
      }

      public interface NQwYLFktfs {
         BlockState at(int var1, int var2, int var3);

         int surface(Types var1, int var2, int var3);
      }

      private static final class NUEYIJCAzl {
         final int x;
         final int z;
         final int fUYYnHVLLg;
         final CNhGsBuggU.NewgfpTsHH.NVTLqASLLL fhhWNXGsdr;

         NUEYIJCAzl(int var1, int var2, int var3, CNhGsBuggU.NewgfpTsHH.NVTLqASLLL var4) {
            this.x = var1;
            this.z = var2;
            this.fUYYnHVLLg = var3;
            this.fhhWNXGsdr = var4;
         }

         long mPaEMWurOK(long var1) {
            long var3 = (int)(var1 >> 32) - this.x;
            long var5 = (int)var1 - this.z;
            return Math.max(Math.abs(var3), Math.abs(var5)) << 50 | var3 * var3 + var5 * var5 << 28 | var3 + 8192L << 14 | var5 + 8192L;
         }
      }

      private static final class NVTLqASLLL {
         final ConcurrentHashMap<Long, CNhGsBuggU.NewgfpTsHH.NGLWazryBd> done = new ConcurrentHashMap<>();
         final ConcurrentLinkedQueue<Long> ftaiPjUkjM = new ConcurrentLinkedQueue<>();
      }

      public record NgHMYgyojf(List<BlockPos> positions, List<BlockState> states) {
      }

      private record NomMCLNSnI(CNhGsBuggU.NCAytfotOu site, CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl plants) {
      }

      private record NxmAFkMPbl(int[] xs, int[] zs, BlockState[][] states, long[] grounds, BlockState[] groundStates) {
         static final CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl NONE = new CNhGsBuggU.NewgfpTsHH.NxmAFkMPbl(
            new int[0], new int[0], new BlockState[0][], new long[0], new BlockState[0]
         );
      }

      private record NxrGjksPZa(long[] positions, BlockState[] states) {
         static CNhGsBuggU.NewgfpTsHH.NxrGjksPZa of(CnYqTtyctg.NqMSAOpRZx var0) {
            if (var0.positions() instanceof CnYqTtyctg.NPVjHOBzrw var3) {
               return new CNhGsBuggU.NewgfpTsHH.NxrGjksPZa(var3.longs(), var0.states().toArray(new BlockState[0]));
            } else {
               long[] var1 = new long[var0.positions().size()];

               for (int var4 = 0; var4 < var1.length; var4++) {
                  var1[var4] = var0.positions().get(var4).asLong();
               }

               return new CNhGsBuggU.NewgfpTsHH.NxrGjksPZa(var1, var0.states().toArray(new BlockState[0]));
            }
         }

         CnYqTtyctg.NqMSAOpRZx grown() {
            long[] var1 = this.positions;
            return new CnYqTtyctg.NqMSAOpRZx(new CnYqTtyctg.NPVjHOBzrw(var1), Arrays.asList(this.states));
         }
      }
   }

   private static final class NiNDSlugiF<T> {
      private final Long2ObjectLinkedOpenHashMap<T> fVDCfJRMZV = new Long2ObjectLinkedOpenHashMap();
      private final int fmBekedLkD;

      NiNDSlugiF(int var1) {
         this.fmBekedLkD = var1;
      }

      synchronized T get(long var1) {
         return (T)this.fVDCfJRMZV.getAndMoveToLast(var1);
      }

      synchronized void mRxRyPRANz(long var1, T var3) {
         this.fVDCfJRMZV.putAndMoveToLast(var1, var3);

         while (this.fVDCfJRMZV.size() > this.fmBekedLkD) {
            this.fVDCfJRMZV.removeFirst();
         }
      }
   }

   public interface NjnidhaNfq {
      void placed(int var1, int var2, String var3, List<BlockPos> var4, List<BlockState> var5);
   }

   static final class NkXbmjTFVg implements CnYqTtyctg.NqfOJIFrPA {
      private static final BlockState fsVjdIHAAW = Blocks.ICE.defaultBlockState();
      private static final BlockState fcJnLcRCxT = Blocks.STONE.defaultBlockState();
      private static final BlockState fJUVlyNyJo = Blocks.WATER.defaultBlockState();
      private static final BlockState AIR = Blocks.AIR.defaultBlockState();
      private static final ThreadLocal<CvbgvSSBvy.NBVjbeLJVa> fMAEkgVdsl = ThreadLocal.withInitial(CvbgvSSBvy.NBVjbeLJVa::new);
      private final CnYqTtyctg.NqfOJIFrPA fqjYqGxGUp;
      private final CsHtdNXnNq sampler;
      private final CZlnhblvMF palette;
      private final long seed;
      private final int flOJtfYKxU;
      private final Function<BlockPos, Holder<Biome>> biomes;
      private final ThreadLocal<MutableBlockPos> fDfizjBMsp = ThreadLocal.withInitial(MutableBlockPos::new);
      private final ThreadLocal<CNhGsBuggU.NkXbmjTFVg.NiKsczohRG> columns = ThreadLocal.withInitial(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG::new);
      private final CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn fjRPWBTGSv;
      private static final int fijgCOueso = 8;
      private static final BlockState[] fKjBwjUwcf = new BlockState[8];
      private static final int fCzZxuiGvn = 3;
      private static final int fAaFQVkJws = 64;

      NkXbmjTFVg(CnYqTtyctg.NqfOJIFrPA var1, CsHtdNXnNq var2, CZlnhblvMF var3, long var4, int var6, Function<BlockPos, Holder<Biome>> var7) {
         this(var1, var2, var3, var4, var6, var7, null);
      }

      NkXbmjTFVg(
         CnYqTtyctg.NqfOJIFrPA var1,
         CsHtdNXnNq var2,
         CZlnhblvMF var3,
         long var4,
         int var6,
         Function<BlockPos, Holder<Biome>> var7,
         CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn var8
      ) {
         this.fjRPWBTGSv = var8;
         this.biomes = var7;
         this.fqjYqGxGUp = var1;
         this.sampler = var2;
         this.palette = var3;
         this.seed = var4;
         this.flOJtfYKxU = var6;
      }

      private int mWztZtnIrj(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var1, int var2, int var3) {
         long var4 = (long)var2 << 32 | var3 & 4294967295L;
         int var6 = (int)(HashCommon.mix(var4) & 4095L);
         if (var1.keys[var6] != var4) {
            var1.keys[var6] = var4;
            var1.fVguULqwAO[var6] = Integer.MIN_VALUE;
            var1.ground[var6] = null;
            var1.filler[var6] = null;
            var1.fptTXXjjlJ[var6] = 0;
            var1.water[var6] = Integer.MIN_VALUE;
            var1.caves[var6] = null;
         }

         return var6;
      }

      private int mwXqsVbAlH(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var1, int var2, int var3, int var4) {
         if (var1.water[var2] == Integer.MIN_VALUE) {
            int var5 = this.fqjYqGxGUp.waterTop(var3, var4);
            var1.water[var2] = var5 == Integer.MIN_VALUE ? this.flOJtfYKxU : var5;
         }

         return var1.water[var2];
      }

      @Override
      public int waterTop(int var1, int var2) {
         CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var3 = this.columns.get();
         return this.mwXqsVbAlH(var3, this.mWztZtnIrj(var3, var1, var2), var1, var2);
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var4 = this.columns.get();
         int var5 = this.mWztZtnIrj(var4, var1, var3);
         if (var4.fVguULqwAO[var5] == Integer.MIN_VALUE) {
            var4.fVguULqwAO[var5] = this.fqjYqGxGUp.surface(Types.OCEAN_FLOOR_WG, var1, var3) - 1;
         }

         int var6 = var4.fVguULqwAO[var5];
         int var7 = this.mwXqsVbAlH(var4, var5, var1, var3);
         if (var2 == var7 - 1 && var6 < var7 - 1 && var7 >= this.flOJtfYKxU) {
            if (var4.fptTXXjjlJ[var5] == 0) {
               var4.fptTXXjjlJ[var5] = (byte)(this.mlrEUuilKh(var1, var3) ? 2 : 1);
            }

            if (var4.fptTXXjjlJ[var5] == 2) {
               return fsVjdIHAAW;
            }
         }

         if (var2 > var6) {
            return var2 < this.mwXqsVbAlH(var4, var5, var1, var3) ? fJUVlyNyJo : AIR;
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
            return fcJnLcRCxT;
         }
      }

      private BlockState[] caves(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var1, int var2, int var3, int var4, int var5) {
         BlockState[] var6 = var1.caves[var2];
         if (var6 == null) {
            var6 = fKjBwjUwcf;

            for (int var7 = 0; var7 < 8; var7++) {
               BlockState var8 = this.fqjYqGxGUp.caveUnder(var3, var4 - 1 - var7, var5);
               if (var8 != null) {
                  if (var6 == fKjBwjUwcf) {
                     var6 = new BlockState[8];
                  }

                  var6[var7] = var8;
               }
            }

            var1.caves[var2] = var6;
         }

         return var6;
      }

      private void cover(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var1, int var2, int var3, int var4, int var5) {
         CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ var6 = this.fjRPWBTGSv == null ? null : this.fjRPWBTGSv.get(var3, var4, var5);
         if (var6 != null) {
            var1.ground[var2] = var6.ground();
            var1.filler[var2] = var6.filler();
         } else {
            this.mpOrfNywaX(var1, var2, var3, var4, var5);
            if (this.fjRPWBTGSv != null) {
               this.fjRPWBTGSv.mUIzpFuzko(var3, var4, var5, var1.ground[var2], var1.filler[var2]);
            }
         }
      }

      private void mpOrfNywaX(CNhGsBuggU.NkXbmjTFVg.NiKsczohRG var1, int var2, int var3, int var4, int var5) {
         Holder var6 = this.biomes.apply(this.fDfizjBMsp.get().set(var3, var4, var5));
         BlockState var7 = null;
         BlockState var8 = null;
         CvbgvSSBvy.NFpQJhoEqz var9 = CvbgvSSBvy.exactRuleFor(var6);
         if (var9 != null) {
            CvbgvSSBvy.NBVjbeLJVa var10 = fMAEkgVdsl.get();
            int var11 = this.mwXqsVbAlH(var1, var2, var3, var5);
            var9.cover(var6, var3, var4, var5, var4 + 1 < var11 ? var11 : Integer.MIN_VALUE, var10);
            var7 = var10.top;
            var8 = var10.filler;
         }

         CZlnhblvMF.NySjhpWGLA var16 = this.palette.mHSOMuajrP(var6);
         var1.ground[var2] = var7 != null ? var7 : var16.surfaceAt(var4);
         var1.filler[var2] = var8 != null ? var8 : var16.fillerAt(var4);
         int var17 = this.fqjYqGxGUp.beforeCarvers(var3, var5);
         if (var17 > var4 && var9 != null) {
            int var18 = this.mwXqsVbAlH(var1, var2, var3, var5);
            int var19 = var17 + 1 < var18 ? var18 : Integer.MIN_VALUE;
            BlockState var14 = var9.meHggNUWnL(var6, var3, var4, var5, var17 - var4 + 1, 64, var19);
            BlockState var15 = var9.meHggNUWnL(var6, var3, var4 - 1, var5, var17 - var4 + 2, 64, var19);
            var14 = var14 == null ? fcJnLcRCxT : var14;
            var15 = var15 == null ? fcJnLcRCxT : var15;
            if (!var14.is(Blocks.DIRT)) {
               var1.ground[var2] = var14;
            }

            var1.filler[var2] = var15;
         } else if (var17 > var4) {
            int var12 = var17 - var4;
            BlockState var13 = var1.filler[var2];
            if (var12 > 3) {
               var1.ground[var2] = fcJnLcRCxT;
               var1.filler[var2] = fcJnLcRCxT;
            } else if (var13 != null && var13.is(Blocks.DIRT)) {
               var1.filler[var2] = var12 + 1 > 3 ? fcJnLcRCxT : var13;
            } else if (var13 != null) {
               var1.ground[var2] = var13;
               var1.filler[var2] = var12 + 1 > 3 ? fcJnLcRCxT : var13;
            }
         }
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         int var4 = this.fqjYqGxGUp.surface(var1, var2, var3);
         if (var1 == Types.OCEAN_FLOOR || var1 == Types.OCEAN_FLOOR_WG) {
            int var5 = this.fqjYqGxGUp.surface(Types.OCEAN_FLOOR_WG, var2, var3) - 1;
            if (!this.at(var2, var5, var3).is(BlockTags.BLOCKS_MOTION)) {
               return var5;
            }
         }

         return var4;
      }

      private boolean mlrEUuilKh(int var1, int var2) {
         return ((Biome)this.sampler.mcTLXXrWRF(var1, this.flOJtfYKxU, var2).value())
            .coldEnoughToSnow(new BlockPos(var1, this.flOJtfYKxU - 1, var2), this.flOJtfYKxU);
      }

      static final class NEofZvHAkn {
         private static final int fVnjCugWLP = 262144;
         private final CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ[] fViPpQUpZc = new CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ[262144];

         private static long mZOqIUExlJ(int var0, int var1, int var2) {
            return (var0 & 67108863L) << 38 | (var2 & 67108863L) << 12 | var1 + 2048 & 4095L;
         }

         CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ get(int var1, int var2, int var3) {
            long var4 = mZOqIUExlJ(var1, var2, var3);
            CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ var6 = this.fViPpQUpZc[(int)(HashCommon.mix(var4) & 262143L)];
            return var6 != null && var6.key == var4 ? var6 : null;
         }

         void mUIzpFuzko(int var1, int var2, int var3, BlockState var4, BlockState var5) {
            long var6 = mZOqIUExlJ(var1, var2, var3);
            this.fViPpQUpZc[(int)(HashCommon.mix(var6) & 262143L)] = new CNhGsBuggU.NkXbmjTFVg.NEofZvHAkn.NFHvkKGreJ(var6, var4, var5);
         }

         private record NFHvkKGreJ(long key, BlockState ground, BlockState filler) {
         }
      }

      private static final class NiKsczohRG {
         static final int fQkeuMdhgr = 4096;
         final long[] keys = new long[4096];
         final int[] fVguULqwAO = new int[4096];
         final BlockState[] ground = new BlockState[4096];
         final BlockState[] filler = new BlockState[4096];
         final byte[] fptTXXjjlJ = new byte[4096];
         final int[] water = new int[4096];
         final BlockState[][] caves = new BlockState[4096][];

         NiKsczohRG() {
            Arrays.fill(this.keys, Long.MIN_VALUE);
         }
      }
   }

   private record NrWWGNkUOw(CHzmbJPuby species, PlacedFeature feature, int step, int index) {
   }
}
