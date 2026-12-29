package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.AbstractList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.RandomAccess;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.EmptyLevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.LightChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.DiskConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageAttachment;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageSetter;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacer;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator.Context;
import net.minecraft.world.level.levelgen.placement.CarvingMaskPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.ticks.BlackholeTickAccess;
import net.minecraft.world.ticks.TickPriority;

final class CnXxypmTFe {
   static final ThreadLocal<CpTmeLlQLY> RUNNING_IN = new ThreadLocal<>();
   private static final Set<String> flsKiMnmEQ = ConcurrentHashMap.newKeySet();
   private static final BlockState[] fHzcJITgvz = new BlockState[]{
      Blocks.f_50440_.m_49966_(),
      Blocks.f_49992_.m_49966_(),
      Blocks.f_220864_.m_49966_(),
      Blocks.f_152544_.m_49966_(),
      Blocks.f_50134_.m_49966_(),
      Blocks.f_50699_.m_49966_(),
      Blocks.f_50690_.m_49966_(),
      Blocks.f_50136_.m_49966_(),
      Blocks.f_50259_.m_49966_(),
      Blocks.f_50127_.m_49966_()
   };
   private static final Set<String> fjYIRiHtfe = ConcurrentHashMap.newKeySet();
   private static final int fnUWDKeYBb = 5;
   public static final AtomicLong UNDER_NANOS = new AtomicLong();
   private static final boolean frTQnaFrcg = !"false".equals(System.getProperty("seedgen.regionrandom"));
   private static final ResourceLocation fprQEkHKxH = new ResourceLocation("worldgen_region_random");

   static CnXxypmTFe.NiUZMBcBMl floor(final BlockState var0) {
      return new CnXxypmTFe.NiUZMBcBMl() {
         @Override
         public BlockState at(int var1, int var2, int var3) {
            return var2 < 0 ? var0 : Blocks.f_50016_.m_49966_();
         }

         @Override
         public int surface(Types var1, int var2, int var3) {
            return 0;
         }
      };
   }

   private CnXxypmTFe() {
   }

   static CnXxypmTFe.NsuxRlWsva grow(ConfiguredFeature<?, ?> var0, Holder<Biome> var1, long var2, BlockState var4, CnXxypmTFe.NkTivPtgyD var5) {
      return grow(var0, var1, var2, var4, var5, BlockPos.f_121853_);
   }

   static CnXxypmTFe.NsuxRlWsva grow(ConfiguredFeature<?, ?> var0, Holder<Biome> var1, long var2, BlockState var4, CnXxypmTFe.NkTivPtgyD var5, BlockPos var6) {
      if (var0.f_65377_() == Feature.f_65760_ && var0.f_65378_() instanceof TreeConfiguration var7) {
         try {
            return mUiOnbTlzD(var7, RandomSource.m_216335_(var2), var1, var5);
         } catch (StackOverflowError | LinkageError | RuntimeException var13) {
            return null;
         }
      } else {
         if (var4 != null && !var4.m_60795_()) {
            CnXxypmTFe.NsuxRlWsva var14 = mGPILLVaQu(var0, var1, var4, RandomSource.m_216335_(var2), var5, var6);
            if (var14 != null && !var14.isEmpty()) {
               return var14;
            }
         }

         for (BlockState var11 : fHzcJITgvz) {
            if (var11 != var4) {
               CnXxypmTFe.NsuxRlWsva var12 = mGPILLVaQu(var0, var1, var11, RandomSource.m_216335_(var2), var5, var6);
               if (var12 != null && !var12.isEmpty()) {
                  return var12;
               }
            }
         }

         return null;
      }
   }

   private static CnXxypmTFe.NsuxRlWsva mUiOnbTlzD(TreeConfiguration var0, RandomSource var1, Holder<Biome> var2, CnXxypmTFe.NkTivPtgyD var3) {
      final CnXxypmTFe.NmgjSgPyYx var4 = new CnXxypmTFe.NmgjSgPyYx(floor(Blocks.f_50440_.m_49966_()));
      WorldGenLevel var5 = CnXxypmTFe.NDERFWWGJO.level(var4, var1, var2, var3);
      int var6 = var0.f_68190_.m_226153_(var1);
      int var7 = var0.f_68189_.m_214116_(var1, var6, var0);
      int var8 = var0.f_68189_.m_214117_(var1, var6 - var7);
      BlockPos var9 = BlockPos.f_121853_;
      BlockPos var10 = var0.f_225455_.<BlockPos>map(var2x -> var2x.m_225891_(var9, var1)).orElse(var9);
      HashSet var11 = new HashSet();
      HashSet var12 = new HashSet();
      final HashSet var13 = new HashSet();
      BiConsumer var14 = (var2x, var3x) -> {
         var11.add(var2x.m_7949_());
         var4.mseLhXwZBl(var2x, var3x);
      };
      BiConsumer var15 = (var2x, var3x) -> {
         var12.add(var2x.m_7949_());
         var4.mseLhXwZBl(var2x, var3x);
      };
      FoliageSetter var16 = new FoliageSetter() {
         public void m_271838_(BlockPos var1, BlockState var2x) {
            var13.add(var1.m_7949_());
            var4.mseLhXwZBl(var1, var2x);
         }

         public boolean m_271808_(BlockPos var1) {
            return var13.contains(var1);
         }
      };
      if (var0.f_225455_.isPresent()) {
         try {
            ((RootPlacer)var0.f_225455_.get()).m_213684_(var5, var14, var1, var9, var10, var0);
         } catch (RuntimeException var22) {
            var11.clear();
         }
      }

      for (FoliageAttachment var18 : var0.f_68190_.m_213934_(var5, var15, var1, var6, var10, var0)) {
         var0.f_68189_.m_271927_(var5, var16, var1, var0, var6, var18, var7, var8);
      }

      if (var12.isEmpty() && var13.isEmpty()) {
         return null;
      }

      if (!var0.f_68187_.isEmpty()) {
         Context var23 = new Context(var5, var4::mseLhXwZBl, var1, var12, var13, var11);

         for (TreeDecorator var19 : var0.f_68187_) {
            try {
               var19.m_214187_(var23);
            } catch (RuntimeException var21) {
            }
         }
      }

      return var4.mDkZYQDekV();
   }

   static WorldGenLevel placementLevel(
      CnXxypmTFe.NiUZMBcBMl var0, CnXxypmTFe.NkTivPtgyD var1, RandomSource var2, Function<BlockPos, Holder<Biome>> var3, long var4
   ) {
      return CnXxypmTFe.NDERFWWGJO.level(new CnXxypmTFe.NmgjSgPyYx(var0), var2, var3, var1, var4);
   }

   static CnXxypmTFe.NsuxRlWsva growPlaced(
      PlacedFeature var0,
      int var1,
      int var2,
      CnXxypmTFe.NiUZMBcBMl var3,
      CnXxypmTFe.NkTivPtgyD var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9
   ) {
      CnXxypmTFe.NmgjSgPyYx var10 = new CnXxypmTFe.NmgjSgPyYx(var3);
      WorldgenRandom var11 = new WorldgenRandom(new XoroshiroRandomSource(var6));
      BlockPos var12 = new BlockPos(var8 << 4, var4.minY(), var9 << 4);
      long var13 = var11.m_64690_(var6, var12.m_123341_(), var12.m_123343_());
      var11.m_190064_(var13, var1, var2);
      WorldGenLevel var15 = CnXxypmTFe.NDERFWWGJO.level(var10, regionRandom(var4, var8, var9, var11), var5, var4, var6);

      try {
         var0.m_226377_(var15, var4.generator(), var11, var12);
      } catch (StackOverflowError | LinkageError | RuntimeException var17) {
         return new CnXxypmTFe.NsuxRlWsva(List.of(), List.of());
      }

      return var10.msoBAaJthi();
   }

   static CnXxypmTFe.NsuxRlWsva growChunk(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnXxypmTFe.NiUZMBcBMl var3,
      CnXxypmTFe.NkTivPtgyD var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      List<CnXxypmTFe.NsuxRlWsva> var10,
      long[] var11,
      boolean[] var12
   ) {
      CnXxypmTFe.NmgjSgPyYx var13 = CnXxypmTFe.NmgjSgPyYx.mRGRaNNApf(var3);

      try {
         return maKiHlEitI(var13, var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, var11, var12, null);
      } finally {
         CnXxypmTFe.NmgjSgPyYx.mlUNKPEdeG(var13);
      }
   }

   static CnXxypmTFe.NsuxRlWsva growChunkWith(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnXxypmTFe.NiUZMBcBMl var3,
      CnXxypmTFe.NkTivPtgyD var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      List<CnXxypmTFe.NsuxRlWsva> var10,
      CnXxypmTFe.NhdxNFuufY var11,
      boolean var12
   ) {
      CnXxypmTFe.NmgjSgPyYx var13 = CnXxypmTFe.NmgjSgPyYx.mRGRaNNApf(var3);

      try {
         maKiHlEitI(var13, var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, null, null, var11);
         return var13.mCqcqDOXHK(var12);
      } finally {
         CnXxypmTFe.NmgjSgPyYx.mlUNKPEdeG(var13);
      }
   }

   static CnXxypmTFe.NsuxRlWsva growChunkThen(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnXxypmTFe.NiUZMBcBMl var3,
      CnXxypmTFe.NkTivPtgyD var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      Consumer<WorldGenLevel> var10
   ) {
      CnXxypmTFe.NmgjSgPyYx var11 = CnXxypmTFe.NmgjSgPyYx.mRGRaNNApf(var3);

      try {
         if (!var0.isEmpty()) {
            maKiHlEitI(var11, var0, var1, var2, var3, var4, var5, var6, var8, var9, List.of(), null, null, null);
         }

         if (var10 != null) {
            try {
               var10.accept(CnXxypmTFe.NDERFWWGJO.level(var11, RandomSource.m_216335_(var6 ^ ((long)var8 << 32 | var9 & 4294967295L)), var5, var4, var6));
            } catch (StackOverflowError | LinkageError | RuntimeException var16) {
               if (fjYIRiHtfe.size() < 5 && fjYIRiHtfe.add("decoration")) {
                  SeedGenCore.LOGGER.info("SGVK D0073 {}", var16.toString());
               }
            }
         }

         return var11.msoBAaJthi();
      } finally {
         CnXxypmTFe.NmgjSgPyYx.mlUNKPEdeG(var11);
      }
   }

   private static CnXxypmTFe.NsuxRlWsva maKiHlEitI(
      CnXxypmTFe.NmgjSgPyYx var0,
      List<PlacedFeature> var1,
      int[] var2,
      int[] var3,
      CnXxypmTFe.NiUZMBcBMl var4,
      CnXxypmTFe.NkTivPtgyD var5,
      Function<BlockPos, Holder<Biome>> var6,
      long var7,
      int var9,
      int var10,
      List<CnXxypmTFe.NsuxRlWsva> var11,
      long[] var12,
      boolean[] var13,
      CnXxypmTFe.NhdxNFuufY var14
   ) {
      long var15 = System.nanoTime();
      int var17 = var9 - 1 << 4;
      int var18 = (var9 + 2 << 4) - 1;
      int var19 = var10 - 1 << 4;
      int var20 = (var10 + 2 << 4) - 1;

      for (CnXxypmTFe.NsuxRlWsva var22 : var11) {
         List var23 = var22.states();
         if (var22.positions() instanceof CnXxypmTFe.NWhyAPhhqz var24) {
            for (int var46 = 0; var46 < var24.size(); var46++) {
               long var48 = var24.packed(var46);
               int var28 = BlockPos.m_121983_(var48);
               int var29 = BlockPos.m_122015_(var48);
               if (var28 >= var17 && var28 <= var18 && var29 >= var19 && var29 <= var20) {
                  var0.mhiAwCWrRs(var48, (BlockState)var23.get(var46));
               }
            }
         } else {
            for (int var45 = 0; var45 < var22.positions().size(); var45++) {
               BlockPos var26 = var22.positions().get(var45);
               if (var26.m_123341_() >= var17 && var26.m_123341_() <= var18 && var26.m_123343_() >= var19 && var26.m_123343_() <= var20) {
                  var0.mhiAwCWrRs(var26.m_121878_(), (BlockState)var23.get(var45));
               }
            }
         }
      }

      if (!var11.isEmpty()) {
         UNDER_NANOS.addAndGet(System.nanoTime() - var15);
      }

      WorldgenRandom var42 = new WorldgenRandom(new XoroshiroRandomSource(var7));
      BlockPos var43 = new BlockPos(var9 << 4, var5.minY(), var10 << 4);
      long var44 = var42.m_64690_(var7, var43.m_123341_(), var43.m_123343_());
      WorldGenLevel var47 = CnXxypmTFe.NDERFWWGJO.level(var0, regionRandom(var5, var9, var10, var42), var6, var5, var7);
      if (CqJHARWxaT.TRACE != null
         && var9 == Integer.getInteger("seedgen.tracex", Integer.MIN_VALUE)
         && var10 == Integer.getInteger("seedgen.tracez", Integer.MIN_VALUE)
         && var11.isEmpty()) {
         StringBuilder var49 = new StringBuilder();

         for (int var27 = 0; var27 < 16; var27++) {
            var49.append("\n  ");

            for (int var54 = 0; var54 < 16; var54++) {
               int var56 = (var9 << 4) + var54;
               int var30 = (var10 << 4) + var27;
               int var31 = var4.surface(Types.OCEAN_FLOOR_WG, var56, var30) - 1;
               var49.append(groundLetter(var4.at(var56, var31, var30))).append(var31 % 10);
            }
         }

         SeedGenCore.LOGGER.info("trace chunk {} {} ground (letter, y last digit):{}", new Object[]{var9, var10, var49});
      }

      if (var47 instanceof CpTmeLlQLY var50) {
         var50.center(var9, var10);
      }

      CpTmeLlQLY var51 = RUNNING_IN.get();
      RUNNING_IN.set(var47 instanceof CpTmeLlQLY var52 ? var52 : null);

      try {
         int var53 = 0;

         for (int var55 = 0; var55 < var1.size(); var55++) {
            while (var14 != null && var53 <= var3[var55] && var53 < var14.steps()) {
               var14.place(var47, var42, var44, var53++);
            }

            var42.m_190064_(var44, var2[var55], var3[var55]);
            int var57 = var0.mNnJBJsqqS();
            long var58 = CqJHARWxaT.TIMES == null && var12 == null ? 0L : System.nanoTime();
            var0.fEYiHihJKC = false;

            try {
               ((PlacedFeature)var1.get(var55)).m_226377_(var47, var5.generator(), var42, var43);
            } catch (StackOverflowError | LinkageError | RuntimeException var40) {
               if (CqJHARWxaT.TRACE != null) {
                  CqJHARWxaT.TRACE
                     .merge(var3[var55] + "/" + var2[var55] + " " + CqJHARWxaT.NAMES.get(var3[var55] + "/" + var2[var55]) + " threw " + var40, 1, Integer::sum);
               }

               String var33 = String.valueOf(CnXxypmTFe.NoDmOxiEkS.mIlhMtPQyf((PlacedFeature)var1.get(var55)));
               boolean var34 = false;
               if (var40 instanceof ClassCastException) {
                  StackTraceElement[] var35 = var40.getStackTrace();

                  for (int var36 = 0; var36 < Math.min(4, var35.length); var36++) {
                     var34 |= var35[var36].getClassName().equals(CarvingMaskPlacement.class.getName());
                  }
               }

               if (!var34 && flsKiMnmEQ.size() < 12 && flsKiMnmEQ.add(var33)) {
                  SeedGenCore.LOGGER.info("SGVK D0074 {} {}", var33, var40.toString());
               }
            }

            if (var13 != null) {
               var13[var55] = var0.fEYiHihJKC;
            }

            CqJHARWxaT.NDLBkZsPsi var32 = CqJHARWxaT.HOOK;
            if (var32 != null && var0.mNnJBJsqqS() > var57) {
               CnXxypmTFe.NsuxRlWsva var59 = var0.msoBAaJthi();
               var32.placed(
                  var9,
                  var10,
                  var3[var55] + "/" + var2[var55] + " " + CqJHARWxaT.NAMES.get(var3[var55] + "/" + var2[var55]),
                  var59.positions().subList(Math.min(var57, var59.positions().size()), var59.positions().size()),
                  var59.states().subList(Math.min(var57, var59.states().size()), var59.states().size())
               );
            }

            if (var58 != 0L) {
               long var60 = System.nanoTime() - var58;
               if (var12 != null) {
                  var12[var55] = var60;
               }

               if (CqJHARWxaT.TIMES != null) {
                  CqJHARWxaT.TIMES.merge(var3[var55] + "/" + var2[var55] + " " + CqJHARWxaT.NAMES.get(var3[var55] + "/" + var2[var55]), var60, Long::sum);
               }
            }

            if (CqJHARWxaT.TRACE != null && var0.mNnJBJsqqS() > var57) {
               CqJHARWxaT.TRACE
                  .merge(var3[var55] + "/" + var2[var55] + " " + CqJHARWxaT.NAMES.get(var3[var55] + "/" + var2[var55]) + " grew in chunks", 1, Integer::sum);
               if (var9 == Integer.getInteger("seedgen.tracex", Integer.MIN_VALUE) && var10 == Integer.getInteger("seedgen.tracez", Integer.MIN_VALUE)) {
                  StringBuilder var61 = new StringBuilder();
                  List var62 = var0.msoBAaJthi().positions();
                  List var63 = var0.msoBAaJthi().states();

                  for (int var64 = 0; var64 < var62.size(); var64++) {
                     if (((BlockState)var63.get(var64)).m_204336_(BlockTags.f_13106_)
                        && (
                           var64 == 0
                              || !((BlockState)var63.get(var64 - 1)).m_204336_(BlockTags.f_13106_)
                              || ((BlockPos)var62.get(var64 - 1)).m_123342_() != ((BlockPos)var62.get(var64)).m_123342_() - 1
                        )) {
                        var61.append(" ")
                           .append(((BlockPos)var62.get(var64)).m_123341_() & 15)
                           .append(",")
                           .append(((BlockPos)var62.get(var64)).m_123342_())
                           .append(",")
                           .append(((BlockPos)var62.get(var64)).m_123343_() & 15);
                     }
                  }

                  SeedGenCore.LOGGER
                     .info(
                        "trace chunk {} {} under {}: after {} logs at{}",
                        new Object[]{var9, var10, var11.size(), CqJHARWxaT.NAMES.get(var3[var55] + "/" + var2[var55]), var61}
                     );
               }
            }
         }

         while (var14 != null && var53 < var14.steps()) {
            var14.place(var47, var42, var44, var53++);
         }
      } finally {
         RUNNING_IN.set(var51);
      }

      return var0.msoBAaJthi();
   }

   public static char groundLetter(BlockState var0) {
      String var1 = BuiltInRegistries.f_256975_.m_7981_(var0.m_60734_()).m_135815_();
      return (char)(var1.equals("grass_block")
         ? 'g'
         : (
            var1.equals("coarse_dirt")
               ? 'c'
               : (
                  var1.equals("dirt")
                     ? 'd'
                     : (
                        var1.endsWith("terracotta")
                           ? 't'
                           : (var1.equals("red_sand") ? 'r' : (var1.equals("sand") ? 's' : (var1.equals("water") ? 'w' : (var1.equals("stone") ? 'S' : '?'))))
                     )
               )
         ));
   }

   static CnXxypmTFe.NsuxRlWsva paint(
      List<Holder<PlacedFeature>> var0,
      CnXxypmTFe.NiUZMBcBMl var1,
      CnXxypmTFe.NkTivPtgyD var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      int var6,
      int var7
   ) {
      return paint(var0, null, var1, var2, var3, var4, var6, var7);
   }

   static CnXxypmTFe.NsuxRlWsva paint(
      List<Holder<PlacedFeature>> var0,
      int[][] var1,
      CnXxypmTFe.NiUZMBcBMl var2,
      CnXxypmTFe.NkTivPtgyD var3,
      Function<BlockPos, Holder<Biome>> var4,
      long var5,
      int var7,
      int var8
   ) {
      CnXxypmTFe.NmgjSgPyYx var9 = new CnXxypmTFe.NmgjSgPyYx(var2);
      WorldgenRandom var10 = new WorldgenRandom(new XoroshiroRandomSource(var5));
      BlockPos var11 = new BlockPos(var7 << 4, 0, var8 << 4);
      long var12 = var10.m_64690_(var5, var11.m_123341_(), var11.m_123343_());
      WorldGenLevel var14 = CnXxypmTFe.NDERFWWGJO.level(var9, regionRandom(var3, var7, var8, var10), var4, var3, var5);
      int var15 = 0;

      for (Holder var17 : var0) {
         int[] var18 = var1 == null ? null : var1[var15];
         var15++;
         if (var18 != null) {
            var10.m_190064_(var12, var18[1], var18[0]);
         } else {
            var10.m_190064_(var12, var15 - 1, 0);
         }

         try {
            mImUEWBAmE((PlacedFeature)var17.m_203334_(), var14, var3.generator(), var10, var11, var9);
         } catch (StackOverflowError | LinkageError | RuntimeException var21) {
            String var20 = var17.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("a feature");
            if (fjYIRiHtfe.size() < 5 && fjYIRiHtfe.add(var20)) {
               SeedGenCore.LOGGER.info("SGVK D0075 {} {}", var20, var21);
            }
         }
      }

      return var9.msoBAaJthi();
   }

   private static boolean mImUEWBAmE(PlacedFeature var0, WorldGenLevel var1, ChunkGenerator var2, RandomSource var3, BlockPos var4, CnXxypmTFe.NmgjSgPyYx var5) {
      ConfiguredFeature var6 = (ConfiguredFeature)var0.f_191775_().m_203334_();
      if (var6.f_65377_() == Feature.f_65781_ && !CnXxypmTFe.NeoqeBdUZS.off) {
         DiskConfiguration var7 = (DiskConfiguration)var6.f_65378_();
         PlacementContext var8 = new PlacementContext(var1, var2, Optional.of(var0));
         Stream var9 = Stream.of(var4);

         for (PlacementModifier var11 : var0.f_191776_()) {
            var9 = var9.flatMap(var3x -> var11.m_213676_(var8, var3, var3x));
         }

         boolean[] var12 = new boolean[1];
         var9.forEach(var5x -> {
            if (var1.m_180807_(var5x) && disk(var7, var1, var3, var5x, var5)) {
               var12[0] = true;
            }
         });
         return var12[0];
      } else {
         return var0.m_226377_(var1, var2, var3, var4);
      }
   }

   private static boolean disk(DiskConfiguration var0, WorldGenLevel var1, RandomSource var2, BlockPos var3, CnXxypmTFe.NmgjSgPyYx var4) {
      boolean var5 = false;
      int var6 = var3.m_123342_();
      int var7 = var6 + var0.f_67621_();
      int var8 = var6 - var0.f_67621_() - 1;
      int var9 = var0.f_67620_().m_214085_(var2);
      int var10 = CnXxypmTFe.NeoqeBdUZS.reachIfNeverAir(var0.f_225373_());
      if (var10 >= 0
         && var4.mhbzbfEpfx(
            var3.m_123341_() - var9 - var10,
            var3.m_123343_() - var9 - var10,
            var3.m_123341_() + var9 + var10,
            var3.m_123343_() + var9 + var10,
            var8 + 1 - var10
         )) {
         if (CnXxypmTFe.NeoqeBdUZS.checks.get() < 2000 && CnXxypmTFe.NeoqeBdUZS.checks.incrementAndGet() <= 2000) {
            CnXxypmTFe.NeoqeBdUZS.check(var0, var1, var3, var9, var7, var8);
         }

         return false;
      } else {
         MutableBlockPos var11 = new MutableBlockPos();

         for (BlockPos var13 : BlockPos.m_121940_(var3.m_7918_(-var9, 0, -var9), var3.m_7918_(var9, 0, var9))) {
            int var14 = var13.m_123341_() - var3.m_123341_();
            int var15 = var13.m_123343_() - var3.m_123343_();
            if (var14 * var14 + var15 * var15 <= var9 * var9) {
               var11.m_122190_(var13);

               for (int var16 = var7; var16 > var8; var16--) {
                  var11.m_142448_(var16);
                  if (var0.f_225373_().test(var1, var11)) {
                     var1.m_7731_(var11, var0.f_225372_().m_225932_(var1, var2, var11), 2);
                     var5 = true;
                  }
               }
            }
         }

         return var5;
      }
   }

   static CnXxypmTFe.NsuxRlWsva build(
      Consumer<WorldGenLevel> var0,
      CnXxypmTFe.NiUZMBcBMl var1,
      CnXxypmTFe.NkTivPtgyD var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      RandomSource var6,
      String var7
   ) {
      CnXxypmTFe.NmgjSgPyYx var8 = new CnXxypmTFe.NmgjSgPyYx(var1);

      try {
         var0.accept(CnXxypmTFe.NDERFWWGJO.level(var8, var6, var3, var2, var4));
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         if (fjYIRiHtfe.size() < 5 && fjYIRiHtfe.add(var7)) {
            SeedGenCore.LOGGER.info("SGVK D0076 {} {}", var7, var10);
         }

         return new CnXxypmTFe.NsuxRlWsva(List.of(), List.of());
      }

      return var8.msoBAaJthi();
   }

   static CnXxypmTFe.NsuxRlWsva buildKeeping(
      Consumer<WorldGenLevel> var0,
      CnXxypmTFe.NiUZMBcBMl var1,
      CnXxypmTFe.NkTivPtgyD var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      RandomSource var6,
      String var7
   ) {
      CnXxypmTFe.NmgjSgPyYx var8 = new CnXxypmTFe.NmgjSgPyYx(var1);

      try {
         var0.accept(CnXxypmTFe.NDERFWWGJO.level(var8, var6, var3, var2, var4));
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         if (fjYIRiHtfe.size() < 5 && fjYIRiHtfe.add(var7)) {
            SeedGenCore.LOGGER.info("SGVK D0077 {} {}", var7, var10.toString());
         }
      }

      return var8.msoBAaJthi();
   }

   static CnXxypmTFe.NsuxRlWsva growUnderWater(ConfiguredFeature<?, ?> var0, Holder<Biome> var1, long var2, CnXxypmTFe.NkTivPtgyD var4) {
      final BlockState var5 = Blocks.f_49992_.m_49966_();
      final BlockState var6 = Blocks.f_49990_.m_49966_();
      CnXxypmTFe.NiUZMBcBMl var7 = new CnXxypmTFe.NiUZMBcBMl() {
         @Override
         public BlockState at(int var1, int var2x, int var3) {
            return var2x < 0 ? var5 : (var2x < 32 ? var6 : Blocks.f_50016_.m_49966_());
         }

         @Override
         public int surface(Types var1, int var2x, int var3) {
            return var1 != Types.OCEAN_FLOOR && var1 != Types.OCEAN_FLOOR_WG ? 32 : 0;
         }
      };
      return mwsliFmXrq(var0, var1, var7, RandomSource.m_216335_(var2), var4, BlockPos.f_121853_);
   }

   private static CnXxypmTFe.NsuxRlWsva mGPILLVaQu(
      ConfiguredFeature<?, ?> var0, Holder<Biome> var1, BlockState var2, RandomSource var3, CnXxypmTFe.NkTivPtgyD var4, BlockPos var5
   ) {
      return mwsliFmXrq(var0, var1, floor(var2), var3, var4, var5);
   }

   private static CnXxypmTFe.NsuxRlWsva mwsliFmXrq(
      ConfiguredFeature<?, ?> var0, Holder<Biome> var1, CnXxypmTFe.NiUZMBcBMl var2, RandomSource var3, CnXxypmTFe.NkTivPtgyD var4, BlockPos var5
   ) {
      CnXxypmTFe.NmgjSgPyYx var6 = new CnXxypmTFe.NmgjSgPyYx(var2);

      try {
         WorldGenLevel var7 = CnXxypmTFe.NDERFWWGJO.level(var6, var3, var1, var4);
         if (!var0.m_224953_(var7, var4.generator(), var3, var5)) {
            return null;
         }
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         String var8 = String.valueOf(BuiltInRegistries.f_256810_.m_7981_(var0.f_65377_()));
         if (fjYIRiHtfe.size() < 5 && fjYIRiHtfe.add(var8)) {
            StackTraceElement var9 = var10.getStackTrace().length > 0 ? var10.getStackTrace()[0] : null;
            SeedGenCore.LOGGER.info("SGVK D0078 {} {} {}", new Object[]{var8, var10, var9 == null ? "" : " at " + var9});
         }

         return null;
      }

      return var6.mUrbBntqJj();
   }

   static List<BlockPos> packed(List<BlockPos> var0) {
      if (var0 instanceof CnXxypmTFe.NScxLZjdRE) {
         return var0;
      }

      long[] var1 = new long[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = ((BlockPos)var0.get(var2)).m_121878_();
      }

      return new CnXxypmTFe.NScxLZjdRE(var1);
   }

   public static boolean isStandIn(Object var0) {
      return var0 instanceof CpTmeLlQLY
         || var0 != null
            && Proxy.isProxyClass(var0.getClass())
            && (Proxy.getInvocationHandler(var0) instanceof CnXxypmTFe.NDERFWWGJO || Proxy.getInvocationHandler(var0) instanceof CnXxypmTFe.NvlixkGItu);
   }

   static RandomSource regionRandom(CnXxypmTFe.NkTivPtgyD var0, int var1, int var2, RandomSource var3) {
      return frTQnaFrcg && var0 != null && var0.randomState() != null
         ? var0.randomState().m_224565_(fprQEkHKxH).m_224542_(new BlockPos(var1 << 4, 0, var2 << 4))
         : var3;
   }

   static final class NDERFWWGJO implements InvocationHandler {
      private static volatile Map<Method, CnXxypmTFe.NDERFWWGJO.Call> fEjWfKqTya;
      final CnXxypmTFe.NmgjSgPyYx space;
      final RandomSource random;
      final Function<BlockPos, Holder<Biome>> biomes;
      final CnXxypmTFe.NkTivPtgyD world;
      final long seed;
      private CnXxypmTFe.NDERFWWGJO.Call fMDgPPsstL;
      private final Map<Method, CnXxypmTFe.NDERFWWGJO.Call> learned = new HashMap<>();
      private static final Set<String> fEkKHYYWZC = ConcurrentHashMap.newKeySet();
      private static final boolean fkPLNGdTZH = Boolean.getBoolean("seedgen.proxystandin");
      private static volatile Method foqfulItbC;
      private CnXxypmTFe.NDERFWWGJO.NTBCVPOfgz fMfrhmQdJr;

      private NDERFWWGJO(CnXxypmTFe.NmgjSgPyYx var1, RandomSource var2, Function<BlockPos, Holder<Biome>> var3, CnXxypmTFe.NkTivPtgyD var4, long var5) {
         this.space = var1;
         this.random = var2;
         this.biomes = var3;
         this.world = var4;
         this.seed = var5;
      }

      static WorldGenLevel level(CnXxypmTFe.NmgjSgPyYx var0, RandomSource var1, Holder<Biome> var2, CnXxypmTFe.NkTivPtgyD var3) {
         return level(var0, var1, var1x -> var2, var3, 0L);
      }

      static WorldGenLevel level(CnXxypmTFe.NmgjSgPyYx var0, RandomSource var1, Function<BlockPos, Holder<Biome>> var2, CnXxypmTFe.NkTivPtgyD var3, long var4) {
         CnXxypmTFe.NDERFWWGJO var6 = new CnXxypmTFe.NDERFWWGJO(var0, var1, var2, var3, var4);
         if (fEjWfKqTya == null || fkPLNGdTZH) {
            WorldGenLevel var7 = (WorldGenLevel)Proxy.newProxyInstance(WorldGenLevel.class.getClassLoader(), new Class[]{WorldGenLevel.class}, var6);
            if (fEjWfKqTya == null) {
               synchronized (CnXxypmTFe.NDERFWWGJO.class) {
                  if (fEjWfKqTya == null) {
                     fEjWfKqTya = var6.mJABpyOcEV(var7);
                  }
               }
            }

            if (fkPLNGdTZH) {
               return var7;
            }
         }

         return CpTmeLlQLY.of(var6);
      }

      ChunkSource chunkSource() {
         return new CnXxypmTFe.NDERFWWGJO.NVdJnaTlbG(this);
      }

      ChunkAccess chunkAt(int var1, int var2) {
         return this.mQDsmblJKs(var1, var2);
      }

      private Map<Method, CnXxypmTFe.NDERFWWGJO.Call> mJABpyOcEV(WorldGenLevel var1) {
         BlockPos var2 = BlockPos.f_121853_;
         BlockState var3 = Blocks.f_50016_.m_49966_();
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.GET_STATE, () -> var1.m_8055_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.GET_FLUID, () -> var1.m_6425_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.SET_STATE, () -> var1.m_7731_(var2, var3, 3));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.SET_STATE_WITH_LIMIT, () -> var1.m_6933_(var2, var3, 3, 512));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.REMOVE, () -> var1.m_7471_(var2, false));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.DESTROY, () -> var1.m_7740_(var2, false, null, 512));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.STATE_AT, () -> var1.m_7433_(var2, var0x -> true));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.FLUID_AT, () -> var1.m_142433_(var2, var0x -> true));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.EMPTY, () -> var1.m_46859_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.RANDOM, var1::m_213780_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.MIN_Y, var1::m_141937_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.HEIGHT, var1::m_141928_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.MAX_Y, var1::m_151558_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.HEIGHTMAP_POS, () -> var1.m_5452_(Types.WORLD_SURFACE_WG, var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.HEIGHTMAP_Y, () -> var1.m_6924_(Types.WORLD_SURFACE_WG, 0, 0));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.BLOCK_ENTITY, () -> var1.m_7702_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.TYPED_BLOCK_ENTITY, () -> var1.m_141902_(var2, BlockEntityType.f_58912_));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.CAN_WRITE, () -> var1.m_180807_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.LIGHT, () -> var1.m_45524_(var2, 0));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.LIGHT, () -> var1.m_46803_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.LIGHT, () -> var1.m_46849_(var2, 0));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.LIGHT, () -> var1.m_45517_(LightLayer.SKY, var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.CLIENT_SIDE, var1::m_5776_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.SEED, var1::m_7328_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.BLOCK_TICKS, var1::m_183326_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.FLUID_TICKS, var1::m_183324_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.BIOME, () -> var1.m_204166_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.CHUNK, () -> var1.m_6522_(0, 0, ChunkStatus.f_62314_, true));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.REGISTRIES, var1::m_9598_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.SERVER_LEVEL, var1::m_6018_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.CHUNK_SOURCE, var1::m_7726_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.DIFFICULTY, () -> var1.m_6436_(var2));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.SERVER, var1::m_7654_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.FEATURE_FLAGS, var1::m_246046_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.DIMENSION, var1::m_6042_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.BIOME_MANAGER, var1::m_7062_);
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.NOISE_BIOME, () -> var1.m_203675_(0, 0, 0));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.TICK, () -> var1.m_186460_(var2, Blocks.f_50016_, 1));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.TICK, () -> var1.m_186464_(var2, Blocks.f_50016_, 1, TickPriority.NORMAL));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.TICK, () -> var1.m_186469_(var2, Fluids.f_76193_, 1));
         this.learn(CnXxypmTFe.NDERFWWGJO.Call.TICK, () -> var1.m_186473_(var2, Fluids.f_76193_, 1, TickPriority.NORMAL));
         this.fMDgPPsstL = null;
         this.learned.forEach((var0, var1x) -> {
            if (var1x == CnXxypmTFe.NDERFWWGJO.Call.GET_STATE) {
               foqfulItbC = var0;
            }
         });
         return new IdentityHashMap<>(this.learned);
      }

      private void learn(CnXxypmTFe.NDERFWWGJO.Call var1, Runnable var2) {
         this.fMDgPPsstL = var1;

         try {
            var2.run();
         } catch (RuntimeException var4) {
         }
      }

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         if (var2 == foqfulItbC) {
            return this.space.mnoMnfWyFY((BlockPos)var3[0]);
         }

         if (this.fMDgPPsstL != null) {
            this.learned.putIfAbsent(var2, this.fMDgPPsstL);
            return nothing(var2.getReturnType());
         }

         CnXxypmTFe.NDERFWWGJO.Call var4 = fEjWfKqTya.get(var2);
         if (var4 != null) {
            return this.mPNOtctfie(var4, var3);
         }

         String var5 = var2.getName();
         switch (var5) {
            case "hashCode":
               return System.identityHashCode(var1);
            case "equals":
               return var1 == var3[0];
            case "toString":
               return "SGVulkanite stand-in world";
            default:
               if (var2.isDefault()) {
                  return InvocationHandler.invokeDefault(var1, var2, var3);
               } else {
                  if (fEkKHYYWZC.add(var2.getName())) {
                     SeedGenCore.LOGGER.info("SGVK D0072 {}", var2.getName());
                  }

                  return nothing(var2.getReturnType());
               }
         }
      }

      private CnXxypmTFe.NDERFWWGJO.NTBCVPOfgz mQDsmblJKs(int var1, int var2) {
         if (this.world.any() == null) {
            return null;
         }

         if (this.fMfrhmQdJr == null || this.fMfrhmQdJr.m_7697_().f_45578_ != var1 || this.fMfrhmQdJr.m_7697_().f_45579_ != var2) {
            this.fMfrhmQdJr = new CnXxypmTFe.NDERFWWGJO.NTBCVPOfgz(
               this.world.any(), new ChunkPos(var1, var2), this.biomes.apply(new BlockPos(var1 << 4, 0, var2 << 4)), this.space, this.world
            );
         }

         return this.fMfrhmQdJr;
      }

      private static Object mbLdDKKVLg(BlockPos var0, BlockState var1) {
         if (var1.m_60734_() instanceof EntityBlock var2) {
            try {
               return var2.m_142194_(var0.m_7949_(), var1);
            } catch (RuntimeException | LinkageError var4) {
               return null;
            }
         } else {
            return null;
         }
      }

      private Object mPNOtctfie(CnXxypmTFe.NDERFWWGJO.Call var1, Object[] var2) {
         return switch (var1) {
            case GET_STATE -> this.space.mnoMnfWyFY((BlockPos)var2[0]);
            case GET_FLUID -> this.space.mnoMnfWyFY((BlockPos)var2[0]).m_60819_();
            case SET_STATE, SET_STATE_WITH_LIMIT -> {
               this.space.mseLhXwZBl((BlockPos)var2[0], (BlockState)var2[1]);
               yield true;
            }
            case REMOVE, DESTROY -> {
               this.space.mseLhXwZBl((BlockPos)var2[0], Blocks.f_50016_.m_49966_());
               yield true;
            }
            case STATE_AT -> ((Predicate)var2[1]).test(this.space.mnoMnfWyFY((BlockPos)var2[0]));
            case FLUID_AT -> ((Predicate)var2[1]).test(this.space.mnoMnfWyFY((BlockPos)var2[0]).m_60819_());
            case EMPTY -> this.space.mnoMnfWyFY((BlockPos)var2[0]).m_60795_();
            case RANDOM -> this.random;
            case MIN_Y -> this.world.minY();
            case HEIGHT -> this.world.height();
            case MAX_Y -> this.world.minY() + this.world.height() - 1;
            case HEIGHTMAP_POS -> {
               BlockPos var5 = (BlockPos)var2[1];
               yield new BlockPos(var5.m_123341_(), this.space.surface((Types)var2[0], var5.m_123341_(), var5.m_123343_()), var5.m_123343_());
            }
            case HEIGHTMAP_Y -> this.space.surface((Types)var2[0], (Integer)var2[1], (Integer)var2[2]);
            case BLOCK_ENTITY -> mbLdDKKVLg((BlockPos)var2[0], this.space.mnoMnfWyFY((BlockPos)var2[0]));
            case TYPED_BLOCK_ENTITY -> Optional.empty();
            case LIGHT -> var2[0] instanceof LightLayer var3 ? (var3 == LightLayer.SKY ? 15 : 0) : (var2.length > 1 ? 15 - (Integer)var2[1] : 15);
            case CAN_WRITE -> true;
            case CLIENT_SIDE -> false;
            case SEED -> this.seed;
            case BLOCK_TICKS, FLUID_TICKS -> BlackholeTickAccess.m_193145_();
            case BIOME -> (Holder)this.biomes.apply((BlockPos)var2[0]);
            case TICK -> null;
            case CHUNK -> this.mQDsmblJKs((Integer)var2[0], (Integer)var2[1]);
            case BIOME_MANAGER -> new BiomeManager(
               (var1x, var2x, var3x) -> this.biomes.apply(new BlockPos(QuartPos.m_175402_(var1x), QuartPos.m_175402_(var2x), QuartPos.m_175402_(var3x))),
               this.seed
            );
            case NOISE_BIOME -> (Holder)this.biomes
               .apply(new BlockPos(QuartPos.m_175402_((Integer)var2[0]), QuartPos.m_175402_((Integer)var2[1]), QuartPos.m_175402_((Integer)var2[2])));
            case REGISTRIES -> this.world.registries();
            case FEATURE_FLAGS -> this.world.any() == null ? FeatureFlags.f_244332_ : this.world.any().m_246046_();
            case DIMENSION -> this.world.any() == null ? null : this.world.any().m_6042_();
            case SERVER_LEVEL -> this.world.level();
            case CHUNK_SOURCE -> new CnXxypmTFe.NDERFWWGJO.NVdJnaTlbG(this);
            case DIFFICULTY -> new DifficultyInstance(Difficulty.NORMAL, 0L, 0L, 0.0F);
            case SERVER -> this.world.level() == null ? null : this.world.level().m_7654_();
         };
      }

      private static Object nothing(Class<?> var0) {
         if (!var0.isPrimitive() || var0 == void.class) {
            return null;
         } else if (var0 == boolean.class) {
            return false;
         } else if (var0 == long.class) {
            return 0L;
         } else if (var0 == float.class) {
            return 0.0F;
         } else if (var0 == double.class) {
            return 0.0;
         } else if (var0 == char.class) {
            return '\u0000';
         } else if (var0 == byte.class) {
            return (byte)0;
         } else {
            return var0 == short.class ? (short)0 : 0;
         }
      }

      private enum Call {
         GET_STATE,
         GET_FLUID,
         SET_STATE,
         SET_STATE_WITH_LIMIT,
         REMOVE,
         DESTROY,
         STATE_AT,
         FLUID_AT,
         EMPTY,
         RANDOM,
         LIGHT,
         MIN_Y,
         HEIGHT,
         MAX_Y,
         HEIGHTMAP_POS,
         HEIGHTMAP_Y,
         BLOCK_ENTITY,
         TYPED_BLOCK_ENTITY,
         CAN_WRITE,
         CLIENT_SIDE,
         SEED,
         BLOCK_TICKS,
         FLUID_TICKS,
         BIOME,
         TICK,
         CHUNK,
         BIOME_MANAGER,
         NOISE_BIOME,
         REGISTRIES,
         FEATURE_FLAGS,
         DIMENSION,
         SERVER_LEVEL,
         CHUNK_SOURCE,
         DIFFICULTY,
         SERVER;
      }

      private static final class NTBCVPOfgz extends EmptyLevelChunk {
         private final CnXxypmTFe.NmgjSgPyYx fyYDYPsCrJ;
         private final CnXxypmTFe.NkTivPtgyD world;
         private CnXxypmTFe.NDERFWWGJO.NzGEizWaae[] fdgeUMDiaW;
         private static volatile Registry<Biome> fIPIYOgwpt;
         private static volatile RegistryAccess febjHDgADe;

         NTBCVPOfgz(Level var1, ChunkPos var2, Holder<Biome> var3, CnXxypmTFe.NmgjSgPyYx var4, CnXxypmTFe.NkTivPtgyD var5) {
            super(var1, var2, var3);
            this.fyYDYPsCrJ = var4;
            this.world = var5;
         }

         public void m_8113_(BlockPos var1) {
         }

         public BlockState m_8055_(BlockPos var1) {
            return this.fyYDYPsCrJ == null ? super.m_8055_(var1) : this.fyYDYPsCrJ.mnoMnfWyFY(var1);
         }

         public FluidState m_6425_(BlockPos var1) {
            return this.fyYDYPsCrJ == null ? super.m_6425_(var1) : this.fyYDYPsCrJ.mnoMnfWyFY(var1).m_60819_();
         }

         public LevelChunkSection m_183278_(int var1) {
            if (this.fyYDYPsCrJ != null && this.world.registries() != null && var1 >= 0) {
               if (this.fdgeUMDiaW == null) {
                  this.fdgeUMDiaW = new CnXxypmTFe.NDERFWWGJO.NzGEizWaae[Math.max(1, this.world.height() >> 4)];
               }

               if (var1 >= this.fdgeUMDiaW.length) {
                  return super.m_183278_(var1);
               }

               CnXxypmTFe.NDERFWWGJO.NzGEizWaae var2 = this.fdgeUMDiaW[var1];
               if (var2 == null) {
                  var2 = this.fdgeUMDiaW[var1] = new CnXxypmTFe.NDERFWWGJO.NzGEizWaae(
                     myBabyXjem(this.world), this.fyYDYPsCrJ, this.m_7697_().m_45604_(), this.world.minY() + (var1 << 4), this.m_7697_().m_45605_()
                  );
               }

               return var2;
            } else {
               return super.m_183278_(var1);
            }
         }

         private static Registry<Biome> myBabyXjem(CnXxypmTFe.NkTivPtgyD var0) {
            if (febjHDgADe != var0.registries()) {
               fIPIYOgwpt = var0.registries().m_175515_(Registries.f_256952_);
               febjHDgADe = var0.registries();
            }

            return fIPIYOgwpt;
         }
      }

      private static final class NVdJnaTlbG extends ChunkSource {
         private final CnXxypmTFe.NDERFWWGJO fVYlplOzWX;

         NVdJnaTlbG(CnXxypmTFe.NDERFWWGJO var1) {
            this.fVYlplOzWX = var1;
         }

         public ChunkAccess m_7587_(int var1, int var2, ChunkStatus var3, boolean var4) {
            return var4 ? this.fVYlplOzWX.mQDsmblJKs(var1, var2) : null;
         }

         public void m_201698_(BooleanSupplier var1, boolean var2) {
         }

         public String m_6754_() {
            return "sgvulkanite stand-in";
         }

         public int m_8482_() {
            return 0;
         }

         public LevelLightEngine m_7827_() {
            return null;
         }

         public LightChunk m_6196_(int var1, int var2) {
            return null;
         }

         public BlockGetter m_7653_() {
            return this.fVYlplOzWX.world.level();
         }
      }

      private static final class NzGEizWaae extends LevelChunkSection {
         private final CnXxypmTFe.NmgjSgPyYx fQFDJlxZzS;
         private final int fznNKLKqLN;
         private final int fSDgxTkomo;
         private final int fVhJYwMkdM;
         private final MutableBlockPos pos = new MutableBlockPos();

         NzGEizWaae(Registry<Biome> var1, CnXxypmTFe.NmgjSgPyYx var2, int var3, int var4, int var5) {
            super(var1);
            this.fQFDJlxZzS = var2;
            this.fznNKLKqLN = var3;
            this.fSDgxTkomo = var4;
            this.fVhJYwMkdM = var5;
         }

         public BlockState m_62982_(int var1, int var2, int var3) {
            return this.fQFDJlxZzS.mnoMnfWyFY(this.pos.m_122178_(this.fznNKLKqLN + var1, this.fSDgxTkomo + var2, this.fVhJYwMkdM + var3));
         }

         public FluidState m_63007_(int var1, int var2, int var3) {
            return this.m_62982_(var1, var2, var3).m_60819_();
         }

         public BlockState m_62986_(int var1, int var2, int var3, BlockState var4) {
            return this.m_62991_(var1, var2, var3, var4, true);
         }

         public BlockState m_62991_(int var1, int var2, int var3, BlockState var4, boolean var5) {
            BlockState var6 = this.m_62982_(var1, var2, var3);
            this.fQFDJlxZzS.mseLhXwZBl(this.pos.m_122178_(this.fznNKLKqLN + var1, this.fSDgxTkomo + var2, this.fVhJYwMkdM + var3), var4);
            return var6;
         }

         public void m_62981_() {
         }

         public void m_63006_() {
         }

         public boolean m_188008_() {
            return false;
         }
      }
   }

   static final class NScxLZjdRE extends AbstractList<BlockPos> implements CnXxypmTFe.NWhyAPhhqz, RandomAccess {
      private final long[] foDdyHTZZi;

      NScxLZjdRE(long[] var1) {
         this.foDdyHTZZi = var1;
      }

      long[] longs() {
         return this.foDdyHTZZi;
      }

      public BlockPos get(int var1) {
         return BlockPos.m_122022_(this.foDdyHTZZi[var1]);
      }

      @Override
      public long packed(int var1) {
         return this.foDdyHTZZi[var1];
      }

      @Override
      public int size() {
         return this.foDdyHTZZi.length;
      }
   }

   interface NWhyAPhhqz {
      long packed(int var1);

      int size();
   }

   private static final class NeoqeBdUZS {
      static final int CHECKED = 2000;
      static final AtomicInteger checks = new AtomicInteger();
      static volatile boolean off;
      private static final Map<BlockPredicate, Integer> fvRQRqvLpV = Collections.synchronizedMap(new WeakHashMap<>());

      static int reachIfNeverAir(BlockPredicate var0) {
         Integer var1 = fvRQRqvLpV.get(var0);
         if (var1 == null) {
            var1 = msbxTwKDeu(var0);
            fvRQRqvLpV.put(var0, var1);
         }

         return var1;
      }

      private static int msbxTwKDeu(BlockPredicate var0) {
         if (!mOdWlsBfRJ(var0, 0)) {
            return -1;
         }

         CnXxypmTFe.NvlixkGItu var1 = new CnXxypmTFe.NvlixkGItu();
         WorldGenLevel var2 = (WorldGenLevel)Proxy.newProxyInstance(WorldGenLevel.class.getClassLoader(), new Class[]{WorldGenLevel.class}, var1);

         try {
            boolean var3 = var0.test(var2, CnXxypmTFe.NvlixkGItu.ORIGIN);
            return !var3 && !var1.unknown ? var1.reach : -1;
         } catch (RuntimeException | LinkageError var4) {
            return -1;
         }
      }

      private static boolean mOdWlsBfRJ(Object var0, int var1) {
         if (var0 instanceof BlockPredicate var2 && var1 <= 16) {
            ResourceLocation var3 = BuiltInRegistries.f_256906_.m_7981_(var2.m_183575_());
            if (var3 != null && "minecraft".equals(var3.m_135827_())) {
               for (Class var4 = var0.getClass(); var4 != null && var4 != Object.class; var4 = var4.getSuperclass()) {
                  for (Field var8 : var4.getDeclaredFields()) {
                     if (!Modifier.isStatic(var8.getModifiers())) {
                        boolean var9 = BlockPredicate.class.isAssignableFrom(var8.getType());
                        boolean var10 = Collection.class.isAssignableFrom(var8.getType());
                        if (var9 || var10) {
                           Object var11;
                           try {
                              var8.setAccessible(true);
                              var11 = var8.get(var0);
                           } catch (ReflectiveOperationException | RuntimeException var14) {
                              return false;
                           }

                           if (var9 && !mOdWlsBfRJ(var11, var1 + 1)) {
                              return false;
                           }

                           if (var10) {
                              for (Object var13 : (Collection)var11) {
                                 if (var13 instanceof BlockPredicate && !mOdWlsBfRJ(var13, var1 + 1)) {
                                    return false;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }

      static void check(DiskConfiguration var0, WorldGenLevel var1, BlockPos var2, int var3, int var4, int var5) {
         MutableBlockPos var6 = new MutableBlockPos();

         for (BlockPos var8 : BlockPos.m_121940_(var2.m_7918_(-var3, 0, -var3), var2.m_7918_(var3, 0, var3))) {
            int var9 = var8.m_123341_() - var2.m_123341_();
            int var10 = var8.m_123343_() - var2.m_123343_();
            if (var9 * var9 + var10 * var10 <= var3 * var3) {
               var6.m_122190_(var8);

               for (int var11 = var4; var11 > var5; var11--) {
                  var6.m_142448_(var11);
                  if (var0.f_225373_().test(var1, var6)) {
                     off = true;
                     SeedGenCore.LOGGER.warn("SGVK D0071 {} {}", var2, var6);
                     return;
                  }
               }
            }
         }
      }
   }

   interface NhdxNFuufY {
      int steps();

      void place(WorldGenLevel var1, WorldgenRandom var2, long var3, int var5);
   }

   interface NiUZMBcBMl {
      BlockState at(int var1, int var2, int var3);

      int surface(Types var1, int var2, int var3);

      default int airFrom(int var1, int var2) {
         return Integer.MAX_VALUE;
      }

      default int beforeCarvers(int var1, int var2) {
         return Integer.MIN_VALUE;
      }

      default int waterTop(int var1, int var2) {
         return Integer.MIN_VALUE;
      }

      default BlockState caveUnder(int var1, int var2, int var3) {
         return null;
      }

      default int exactBottom() {
         return Integer.MIN_VALUE;
      }
   }

   record NkTivPtgyD(
      ChunkGenerator generator, int minY, int height, ServerLevel level, RegistryAccess registries, Level any, RandomState randomState, long seed
   ) {
      NkTivPtgyD(ChunkGenerator var1, int var2, int var3, ServerLevel var4) {
         this(
            var1,
            var2,
            var3,
            var4,
            var4 == null ? null : var4.m_9598_(),
            var4,
            var4 == null ? null : var4.m_7726_().m_214994_(),
            var4 == null ? 0L : var4.m_7328_()
         );
      }

      static CnXxypmTFe.NkTivPtgyD of(ChunkGenerator var0, int var1, int var2, CpPlackNGF var3) {
         return new CnXxypmTFe.NkTivPtgyD(
            var0, var1, var2, var3.level(), var3.registries(), (Level)(var3.level() != null ? var3.level() : var3.anyLevel()), var3.randomState(), var3.seed()
         );
      }
   }

   static final class NmgjSgPyYx {
      private CnXxypmTFe.NiUZMBcBMl terrain;
      boolean fEYiHihJKC;
      private final Long2ObjectLinkedOpenHashMap<BlockState> fsqzfVjlUp = new Long2ObjectLinkedOpenHashMap();
      private final Long2IntOpenHashMap fSYKqEvHdZ;
      private final Long2IntOpenHashMap fsUKdvcoMI;
      private final Long2IntOpenHashMap frtYrPulix;
      private final Long2IntOpenHashMap fLnmYKxHJm;
      private final Long2ObjectOpenHashMap<BlockState> fxaCtFPQeq;
      private static final ThreadLocal<ArrayDeque<CnXxypmTFe.NmgjSgPyYx>> fIfCSoTQrV = ThreadLocal.withInitial(ArrayDeque::new);
      private static volatile byte[] fxzGImYgxH = new byte[0];

      static CnXxypmTFe.NmgjSgPyYx mRGRaNNApf(CnXxypmTFe.NiUZMBcBMl var0) {
         CnXxypmTFe.NmgjSgPyYx var1 = fIfCSoTQrV.get().pollFirst();
         if (var1 == null) {
            return new CnXxypmTFe.NmgjSgPyYx(var0);
         }

         var1.terrain = var0;
         return var1;
      }

      static void mlUNKPEdeG(CnXxypmTFe.NmgjSgPyYx var0) {
         var0.fsqzfVjlUp.clear();
         var0.fxaCtFPQeq.clear();
         var0.fSYKqEvHdZ.clear();
         var0.fsUKdvcoMI.clear();
         var0.frtYrPulix.clear();
         var0.fLnmYKxHJm.clear();
         var0.fEYiHihJKC = false;
         var0.terrain = null;
         var0.fsqzfVjlUp.trim(16384);
         var0.fxaCtFPQeq.trim(32768);
         var0.fSYKqEvHdZ.trim(4096);
         var0.fsUKdvcoMI.trim(4096);
         var0.frtYrPulix.trim(4096);
         var0.fLnmYKxHJm.trim(4096);
         ArrayDeque var1 = fIfCSoTQrV.get();
         if (var1.size() < 4) {
            var1.addFirst(var0);
         }
      }

      NmgjSgPyYx(CnXxypmTFe.NiUZMBcBMl var1) {
         this.terrain = var1;
         this.fxaCtFPQeq = new Long2ObjectOpenHashMap();
         this.fSYKqEvHdZ = new Long2IntOpenHashMap();
         this.fsUKdvcoMI = new Long2IntOpenHashMap();
         this.frtYrPulix = new Long2IntOpenHashMap();
         this.fLnmYKxHJm = new Long2IntOpenHashMap();
         this.fSYKqEvHdZ.defaultReturnValue(Integer.MIN_VALUE);
         this.fsUKdvcoMI.defaultReturnValue(Integer.MIN_VALUE);
         this.frtYrPulix.defaultReturnValue(Integer.MIN_VALUE);
         this.fLnmYKxHJm.defaultReturnValue(Integer.MIN_VALUE);
      }

      BlockState mnoMnfWyFY(BlockPos var1) {
         BlockState var2 = (BlockState)this.fsqzfVjlUp.get(var1.m_121878_());
         if (var2 == null && !this.fxaCtFPQeq.isEmpty()) {
            var2 = (BlockState)this.fxaCtFPQeq.get(var1.m_121878_());
         }

         return var2 != null ? var2 : this.terrain.at(var1.m_123341_(), var1.m_123342_(), var1.m_123343_());
      }

      void mseLhXwZBl(BlockPos var1, BlockState var2) {
         if (var2.m_204336_(BlockTags.f_13106_) || var2.m_204336_(BlockTags.f_13035_)) {
            this.fEYiHihJKC = true;
         }

         this.fsqzfVjlUp.put(var1.m_121878_(), var2);
         this.manIIHcTBz(var1, var2);
      }

      int mNnJBJsqqS() {
         return this.fsqzfVjlUp.size();
      }

      boolean mhbzbfEpfx(int var1, int var2, int var3, int var4, int var5) {
         for (int var6 = var1; var6 <= var3; var6++) {
            for (int var7 = var2; var7 <= var4; var7++) {
               if (this.terrain.airFrom(var6, var7) > var5 || this.fSYKqEvHdZ.get(BlockPos.m_121882_(var6, 0, var7)) >= var5) {
                  return false;
               }
            }
         }

         return true;
      }

      void mFRRryzBIR(BlockPos var1, BlockState var2) {
         this.mhiAwCWrRs(var1.m_121878_(), var2);
      }

      void mhiAwCWrRs(long var1, BlockState var3) {
         this.fxaCtFPQeq.put(var1, var3);
         this.mYpLDmGzpl(var1, var3);
      }

      private void manIIHcTBz(BlockPos var1, BlockState var2) {
         this.mYpLDmGzpl(var1.m_121878_(), var2);
      }

      private void mYpLDmGzpl(long var1, BlockState var3) {
         int var4 = this.terrain.exactBottom();
         if (var4 != Integer.MIN_VALUE) {
            this.mizCauwaUG(var1, var3, var4);
         } else {
            if (!var3.m_60795_()) {
               int var5 = BlockPos.m_122008_(var1);
               long var6 = BlockPos.m_121882_(BlockPos.m_121983_(var1), 0, BlockPos.m_122015_(var1));
               this.fSYKqEvHdZ.put(var6, Math.max(this.fSYKqEvHdZ.get(var6), var5));
               int var8 = mSGpHPIzhQ(var3);
               if ((var8 & 1) != 0) {
                  this.fsUKdvcoMI.put(var6, Math.max(this.fsUKdvcoMI.get(var6), var5));
               }

               if ((var8 & 2) != 0) {
                  this.frtYrPulix.put(var6, Math.max(this.frtYrPulix.get(var6), var5));
               }

               if ((var8 & 4) != 0) {
                  this.fLnmYKxHJm.put(var6, Math.max(this.fLnmYKxHJm.get(var6), var5));
               }
            }
         }
      }

      private void mizCauwaUG(long var1, BlockState var3, int var4) {
         int var5 = BlockPos.m_121983_(var1);
         int var6 = BlockPos.m_122008_(var1);
         int var7 = BlockPos.m_122015_(var1);
         long var8 = BlockPos.m_121882_(var5, 0, var7);
         int var10 = var3.m_60795_() ? 0 : mSGpHPIzhQ(var3) | 8;
         this.mLUovDvKnq(this.fSYKqEvHdZ, Types.WORLD_SURFACE, 8, var8, var5, var6, var7, var10, var4);
         this.mLUovDvKnq(this.fsUKdvcoMI, Types.OCEAN_FLOOR, 1, var8, var5, var6, var7, var10, var4);
         this.mLUovDvKnq(this.frtYrPulix, Types.MOTION_BLOCKING, 2, var8, var5, var6, var7, var10, var4);
         this.mLUovDvKnq(this.fLnmYKxHJm, Types.MOTION_BLOCKING_NO_LEAVES, 4, var8, var5, var6, var7, var10, var4);
      }

      private void mLUovDvKnq(Long2IntOpenHashMap var1, Types var2, int var3, long var4, int var6, int var7, int var8, int var9, int var10) {
         int var11 = var1.get(var4);
         if (var11 == Integer.MIN_VALUE) {
            var11 = this.terrain.surface(var2, var6, var8) - 1;
            var1.put(var4, var11);
         }

         if ((var9 & var3) != 0) {
            if (var7 > var11) {
               var1.put(var4, var7);
            }
         } else if (var7 == var11) {
            MutableBlockPos var12 = new MutableBlockPos(var6, var7, var8);

            int var13;
            for (var13 = var7 - 1; var13 >= var10; var13--) {
               BlockState var14 = this.mnoMnfWyFY(var12.m_142448_(var13));
               if (!var14.m_60795_() && (var3 == 8 || (mSGpHPIzhQ(var14) & var3) != 0)) {
                  break;
               }
            }

            var1.put(var4, Math.max(var13, var10 - 1));
         }
      }

      private static int mSGpHPIzhQ(BlockState var0) {
         int var1 = Block.m_49956_(var0);
         byte[] var2 = fxzGImYgxH;
         if (var1 >= 0 && var1 < var2.length && var2[var1] != 0) {
            return var2[var1] & 7;
         }

         int var3 = (Types.OCEAN_FLOOR.m_64299_().test(var0) ? 1 : 0)
            | (Types.MOTION_BLOCKING.m_64299_().test(var0) ? 2 : 0)
            | (Types.MOTION_BLOCKING_NO_LEAVES.m_64299_().test(var0) ? 4 : 0);
         if (var1 >= 0) {
            if (var1 >= var2.length) {
               var2 = Arrays.copyOf(var2, Math.max(var1 + 1, Block.f_49791_.m_13562_()));
            }

            var2[var1] = (byte)(128 | var3);
            fxzGImYgxH = var2;
         }

         return var3;
      }

      int surface(Types var1, int var2, int var3) {
         if (var1 != Types.WORLD_SURFACE_WG && var1 != Types.OCEAN_FLOOR_WG) {
            Long2IntOpenHashMap var4 = var1 == Types.OCEAN_FLOOR
               ? this.fsUKdvcoMI
               : (var1 == Types.MOTION_BLOCKING ? this.frtYrPulix : (var1 == Types.MOTION_BLOCKING_NO_LEAVES ? this.fLnmYKxHJm : this.fSYKqEvHdZ));
            int var5 = var4.get(BlockPos.m_121882_(var2, 0, var3));
            if (this.terrain.exactBottom() != Integer.MIN_VALUE) {
               return var5 == Integer.MIN_VALUE ? this.terrain.surface(var1, var2, var3) : var5 + 1;
            } else {
               return Math.max(this.terrain.surface(var1, var2, var3), var5 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var5 + 1);
            }
         } else {
            return this.terrain.surface(var1, var2, var3);
         }
      }

      LevelSimulatedReader mqkqUHvXaI() {
         return new LevelSimulatedReader() {
            {
               Objects.requireNonNull(NmgjSgPyYx.this);
            }

            public boolean m_7433_(BlockPos var1, Predicate<BlockState> var2) {
               return var2.test(NmgjSgPyYx.this.mnoMnfWyFY(var1));
            }

            public boolean m_142433_(BlockPos var1, Predicate<FluidState> var2) {
               return var2.test(NmgjSgPyYx.this.mnoMnfWyFY(var1).m_60819_());
            }

            public <T extends BlockEntity> Optional<T> m_141902_(BlockPos var1, BlockEntityType<T> var2) {
               return Optional.empty();
            }

            public BlockPos m_5452_(Types var1, BlockPos var2) {
               return new BlockPos(var2.m_123341_(), NmgjSgPyYx.this.surface(var1, var2.m_123341_(), var2.m_123343_()), var2.m_123343_());
            }
         };
      }

      CnXxypmTFe.NsuxRlWsva msoBAaJthi() {
         return this.mCqcqDOXHK(false);
      }

      CnXxypmTFe.NsuxRlWsva mCqcqDOXHK(boolean var1) {
         int var2 = 0;
         ObjectIterator var3 = this.fsqzfVjlUp.values().iterator();

         while (var3.hasNext()) {
            BlockState var4 = (BlockState)var3.next();
            if (var1 || !var4.m_60795_()) {
               var2++;
            }
         }

         long[] var8 = new long[var2];
         BlockState[] var9 = new BlockState[var2];
         int var5 = 0;
         ObjectBidirectionalIterator var6 = this.fsqzfVjlUp.long2ObjectEntrySet().fastIterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            if (var1 || !((BlockState)var7.getValue()).m_60795_()) {
               var8[var5] = var7.getLongKey();
               var9[var5++] = (BlockState)var7.getValue();
            }
         }

         return new CnXxypmTFe.NsuxRlWsva(new CnXxypmTFe.NScxLZjdRE(var8), Arrays.asList(var9));
      }

      CnXxypmTFe.NsuxRlWsva mDkZYQDekV() {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         ObjectBidirectionalIterator var3 = this.fsqzfVjlUp.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            BlockPos var5 = BlockPos.m_122022_(var4.getLongKey());
            BlockState var6 = (BlockState)var4.getValue();
            if (!var6.m_60795_()
               && (
                  var5.m_123342_() >= 0
                     || var5.m_123342_() >= -3
                        && var6.m_60819_().m_76178_()
                        && var6.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_)
                        && !var6.m_204336_(BlockTags.f_13106_)
                        && !var6.m_204336_(BlockTags.f_13035_)
               )) {
               var1.add(var5);
               var2.add(var6);
            }
         }

         return new CnXxypmTFe.NsuxRlWsva(var1, var2);
      }

      CnXxypmTFe.NsuxRlWsva mUrbBntqJj() {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         ObjectBidirectionalIterator var3 = this.fsqzfVjlUp.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            BlockPos var5 = BlockPos.m_122022_(var4.getLongKey());
            if (var5.m_123342_() >= 0 && !((BlockState)var4.getValue()).m_60795_()) {
               var1.add(var5);
               var2.add((BlockState)var4.getValue());
            }
         }

         return new CnXxypmTFe.NsuxRlWsva(var1, var2);
      }
   }

   private static final class NoDmOxiEkS {
      static Object mIlhMtPQyf(PlacedFeature var0) {
         return var0.f_191775_().m_203543_().map(var0x -> var0x.m_135782_()).orElse(((ConfiguredFeature)var0.f_191775_().m_203334_()).f_65377_());
      }
   }

   record NsuxRlWsva(List<BlockPos> positions, List<BlockState> states) {
      boolean isEmpty() {
         return this.positions.isEmpty();
      }
   }

   private static final class NvlixkGItu implements InvocationHandler {
      static final BlockPos ORIGIN = new BlockPos(0, 128, 0);
      int reach;
      boolean unknown;

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) {
         Map var4 = CnXxypmTFe.NDERFWWGJO.fEjWfKqTya;
         CnXxypmTFe.NDERFWWGJO.Call var5 = var4 == null ? null : (CnXxypmTFe.NDERFWWGJO.Call)var4.get(var2);
         if (var5 != CnXxypmTFe.NDERFWWGJO.Call.GET_STATE && var5 != CnXxypmTFe.NDERFWWGJO.Call.GET_FLUID && var5 != CnXxypmTFe.NDERFWWGJO.Call.EMPTY) {
            switch (var2.getName()) {
               case "hashCode":
                  return System.identityHashCode(var1);
               case "equals":
                  return var1 == var3[0];
               case "toString":
                  return "SGVulkanite world of air";
               default:
                  this.unknown = true;
                  return CnXxypmTFe.NDERFWWGJO.nothing(var2.getReturnType());
            }
         } else {
            BlockPos var6 = (BlockPos)var3[0];
            this.reach = Math.max(
               this.reach,
               Math.max(
                  Math.abs(var6.m_123341_() - ORIGIN.m_123341_()),
                  Math.max(Math.abs(var6.m_123342_() - ORIGIN.m_123342_()), Math.abs(var6.m_123343_() - ORIGIN.m_123343_()))
               )
            );
            return var5 == CnXxypmTFe.NDERFWWGJO.Call.GET_STATE
               ? Blocks.f_50016_.m_49966_()
               : (var5 == CnXxypmTFe.NDERFWWGJO.Call.EMPTY ? true : Blocks.f_50016_.m_49966_().m_60819_());
         }
      }
   }
}
