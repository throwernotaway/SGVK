package mobius.seedgen.p3e22e553;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.HeapGate;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructureSet.StructureSelectionEntry;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.pools.EmptyPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.FeaturePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import org.jspecify.annotations.Nullable;

public final class CSguGGThgt {
   private static final String VANILLA = "minecraft";
   private static final int foapJvswNq = 80;
   private static final int fzAENrUoBr = 256;
   private static final int fHObJrRspp = 1024;
   static final int MAX_PLACEMENTS = 8192;
   private static final CSguGGThgt.NtspmvvbTh[] fKKiDhnqpF = new CSguGGThgt.NtspmvvbTh[0];
   private static final CSguGGThgt.NtspmvvbTh[] fkPoeOCKod = new CSguGGThgt.NtspmvvbTh[0];
   private static final Map<String, Structures.Set> ffmJTIkhxG = Map.of(
      "minecraft:villages",
      Structures.Set.VILLAGE,
      "minecraft:desert_pyramids",
      Structures.Set.DESERT_PYRAMID,
      "minecraft:jungle_temples",
      Structures.Set.JUNGLE_TEMPLE,
      "minecraft:swamp_huts",
      Structures.Set.SWAMP_HUT,
      "minecraft:igloos",
      Structures.Set.IGLOO,
      "minecraft:woodland_mansions",
      Structures.Set.WOODLAND_MANSION,
      "minecraft:ocean_monuments",
      Structures.Set.OCEAN_MONUMENT,
      "minecraft:pillager_outposts",
      Structures.Set.PILLAGER_OUTPOST,
      "minecraft:end_cities",
      Structures.Set.END_CITY,
      "minecraft:nether_complexes",
      Structures.Set.NETHER_COMPLEX
   );
   private static final CnYqTtyctg.NqfOJIFrPA AIR = new CnYqTtyctg.NqfOJIFrPA() {
      @Override
      public BlockState at(int var1, int var2, int var3) {
         return Blocks.AIR.defaultBlockState();
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         return 0;
      }
   };
   private static final Set<String> fAegAtFGhi = Set.of("minecraft:strongholds");
   static final boolean UNDERGROUND_STRUCTURES = !"false".equals(System.getProperty("seedgen.undergroundstructures"));
   public static final boolean EXACT_SURFACE = UNDERGROUND_STRUCTURES && !"false".equals(System.getProperty("seedgen.exactsurfacestructures"));

   private CSguGGThgt() {
   }

   private static List<StructureBlockInfo> blocks(StructureTemplate var0) {
      CompoundTag var1 = var0.save(new CompoundTag());
      ListTag var2 = var1.contains("palette") ? var1.getListOrEmpty("palette") : var1.getListOrEmpty("palettes").getListOrEmpty(0);
      ListTag var3 = var1.getListOrEmpty("blocks");
      BlockState[] var4 = new BlockState[var2.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = CmcpKDhWuF.NOoXfBSJll.mcPgrOoOnZ(var2.getCompoundOrEmpty(var5));
      }

      ArrayList var12 = new ArrayList();

      for (int var6 = 0; var6 < var3.size(); var6++) {
         CompoundTag var7 = var3.getCompoundOrEmpty(var6);
         if (var7 != null) {
            int var8 = var7.contains("state") ? var7.getIntOr("state", 0) : -1;
            if (var8 >= 0 && var8 < var4.length) {
               BlockState var9 = var4[var8];
               if (mVERAgKHWQ(var9)) {
                  var9 = mrcbXKicuV(var7);
               }

               if (var9 != null && !var9.isAir() && !mdLQrAKZxI(var9)) {
                  ListTag var10 = var7.getListOrEmpty("pos");
                  if (var10.size() >= 3) {
                     CompoundTag var11 = (CompoundTag)var7.getCompound("nbt").orElse(null);
                     var12.add(
                        new StructureBlockInfo(
                           new BlockPos(var10.getIntOr(0, 0), var10.getIntOr(1, 0), var10.getIntOr(2, 0)), var9, var11 == null ? null : var11.copy()
                        )
                     );
                  }
               }
            }
         }
      }

      return var12;
   }

   private static BlockState mrcbXKicuV(CompoundTag var0) {
      CompoundTag var1 = var0.getCompoundOrEmpty("nbt");
      String var2 = var1.getStringOr("final_state", "");
      int var3 = var2.indexOf(91);
      if (var3 > 0) {
         var2 = var2.substring(0, var3);
      }

      if (var2.isEmpty()) {
         return null;
      }

      CompoundTag var4 = new CompoundTag();
      var4.putString("Name", var2);
      return CmcpKDhWuF.NOoXfBSJll.mcPgrOoOnZ(var4);
   }

   private static boolean mVERAgKHWQ(BlockState var0) {
      return is(var0, "jigsaw");
   }

   private static boolean mdLQrAKZxI(BlockState var0) {
      return is(var0, "structure_void") || is(var0, "structure_block");
   }

   private static boolean is(BlockState var0, String var1) {
      Identifier var2 = BuiltInRegistries.BLOCK.getKey(var0.getBlock());
      return var2 != null && "minecraft".equals(var2.getNamespace()) && var1.equals(var2.getPath());
   }

   private static String mHToehGMYE(StructureSelectionEntry var0) {
      return var0.structure().unwrapKey().map(var0x -> var0x.identifier().getNamespace()).orElse("minecraft");
   }

   private static String name(StructureSelectionEntry var0) {
      return var0.structure().unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("a structure");
   }

   public static boolean fromDefinitions(String var0) {
      return var0.startsWith("minecraft:") && !fAegAtFGhi.contains(var0);
   }

   public static CSguGGThgt.NRdwrsPYnI read(CeUEiMtqEF var0, ChunkGenerator var1) {
      ServerLevel var2 = var0.level();
      if (var2 == null) {
         return mbUbRDFOJL(var0, var1);
      }

      ChunkGeneratorStructureState var3 = var2.getChunkSource().getGeneratorState();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      EnumSet var7 = EnumSet.noneOf(Structures.Set.class);
      boolean var8 = var2.dimensionType().hasCeiling();
      boolean var9 = var2.getServer().getWorldGenSettings().options().generateStructures();

      for (Holder var11 : var3.possibleStructureSets()) {
         boolean var12 = false;
         if (!underground((StructureSet)var11.value(), var8)) {
            for (StructureSelectionEntry var14 : ((StructureSet)var11.value()).structures()) {
               var12 |= !"minecraft".equals(mHToehGMYE(var14));
            }

            boolean var15 = !var12 && var11.unwrapKey().map(var0x -> fromDefinitions(var0x.identifier().toString())).orElse(false);
            if (!var12 && !var15 && UNDERGROUND_STRUCTURES && var9) {
               var5.add(var11);
            }

            if (var12 || var15) {
               if (EXACT_SURFACE && var9) {
                  var5.add(var11);
               }

               var4.add(new CSguGGThgt.NydeXzWbJn(var4.size(), var11));
               var11.unwrapKey().ifPresent(var2x -> {
                  var6.add(var2x.identifier().toString());
                  Structures.Set var3x = ffmJTIkhxG.get(var2x.identifier().toString());
                  if (var3x != null) {
                     var7.add(var3x);
                  }
               });
            }
         } else if (UNDERGROUND_STRUCTURES && var9) {
            var5.add(var11);
         }
      }

      if (var4.isEmpty() && var5.isEmpty()) {
         return null;
      }

      if (!var7.isEmpty()) {
         SeedGenCore.LOGGER.info("SGVK D0052 {}", var7);
      }

      SeedGenCore.LOGGER.info("SGVK D0053 {} {} {}", new Object[]{var4.size(), var2.dimension().identifier(), var6});
      return new CSguGGThgt.NRdwrsPYnI(
            var2.registryAccess(),
            var1,
            var1.getBiomeSource(),
            var2.getChunkSource().randomState(),
            var2.getServer().getStructureTemplateManager(),
            var3,
            var2,
            var3.getLevelSeed(),
            var4,
            var2.structureManager(),
            new CnYqTtyctg.NIENYyMsQF(var1, var2.getMinY(), var2.getHeight(), var2),
            var7,
            var2.dimension()
         )
         .underground(var5);
   }

   private static CSguGGThgt.NRdwrsPYnI mbUbRDFOJL(CeUEiMtqEF var0, ChunkGenerator var1) {
      RegistryAccess var2 = var0.registries();
      if (var2 == null) {
         return null;
      }

      ChunkGeneratorStructureState var3;
      try {
         var3 = var1.createState(var2.lookupOrThrow(Registries.STRUCTURE_SET), var0.randomState(), var0.seed());
      } catch (RuntimeException | LinkageError var11) {
         SeedGenCore.LOGGER.warn("SGVK D0054 {} {}", var0.dimensionName(), var11.toString());
         return null;
      }

      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      EnumSet var6 = EnumSet.noneOf(Structures.Set.class);

      for (Holder var8 : var3.possibleStructureSets()) {
         String var9 = var8.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("");
         if (UNDERGROUND_STRUCTURES && var9.startsWith("minecraft:") && (underground((StructureSet)var8.value(), var0.isNether()) || !fromDefinitions(var9))) {
            var5.add(var8);
         }

         if (fromDefinitions(var9) && !underground((StructureSet)var8.value(), var0.isNether())) {
            if (EXACT_SURFACE) {
               var5.add(var8);
            }

            var4.add(new CSguGGThgt.NydeXzWbJn(var4.size(), var8));
            Structures.Set var10 = ffmJTIkhxG.get(var9);
            if (var10 != null) {
               var6.add(var10);
            }
         }
      }

      if (var4.isEmpty() && var5.isEmpty()) {
         return null;
      }

      StructureTemplateManager var12 = CmSkZCWuec.templates();
      if (var12 == null) {
         return null;
      }

      int var13 = var0.settings().noiseSettings().minY();
      int var14 = var0.settings().noiseSettings().height();
      SeedGenCore.LOGGER.info("SGVK D0055 {} {}", var6, var0.dimensionName());
      return new CSguGGThgt.NRdwrsPYnI(
            var2,
            var1,
            var1.getBiomeSource(),
            var0.randomState(),
            var12,
            var3,
            LevelHeightAccessor.create(var13, var14),
            var0.seed(),
            var4,
            null,
            CnYqTtyctg.NIENYyMsQF.of(var1, var13, var14, var0),
            var6,
            var0.dimension()
         )
         .underground(var5);
   }

   public static CSguGGThgt.NRdwrsPYnI readAll(ServerLevel var0, ChunkGenerator var1) {
      if (!var0.getServer().getWorldGenSettings().options().generateStructures()) {
         return null;
      }

      ChunkGeneratorStructureState var2 = var0.getChunkSource().getGeneratorState();
      ArrayList var3 = new ArrayList();

      for (Holder var5 : var2.possibleStructureSets()) {
         if (!underground((StructureSet)var5.value(), false) && !(((StructureSet)var5.value()).placement() instanceof ConcentricRingsStructurePlacement)) {
            var3.add(new CSguGGThgt.NydeXzWbJn(var3.size(), var5));
         }
      }

      if (var3.isEmpty()) {
         return null;
      }

      CSguGGThgt.NRdwrsPYnI var6 = new CSguGGThgt.NRdwrsPYnI(
         var0.registryAccess(),
         var1,
         var1.getBiomeSource(),
         var0.getChunkSource().randomState(),
         var0.getServer().getStructureTemplateManager(),
         var2,
         var0,
         var2.getLevelSeed(),
         var3,
         var0.structureManager(),
         new CnYqTtyctg.NIENYyMsQF(var1, var0.getMinY(), var0.getHeight(), var0),
         EnumSet.noneOf(Structures.Set.class),
         var0.dimension()
      );
      var6.allForReal = true;
      return var6;
   }

   public static boolean underground(StructureSet var0, boolean var1) {
      if (var1) {
         return false;
      }

      for (StructureSelectionEntry var3 : var0.structures()) {
         if (!CSguGGThgt.NRdwrsPYnI.UNDERGROUND.contains(((Structure)var3.structure().value()).step())) {
            return false;
         }
      }

      return !var0.structures().isEmpty();
   }

   public static OptionalLong worldSeedOf(LevelAccessor var0) {
      if (var0 instanceof CeDDdAFqKG var3) {
         return OptionalLong.of(var3.worldSeed());
      } else {
         return Proxy.isProxyClass(var0.getClass()) && Proxy.getInvocationHandler(var0) instanceof CnYqTtyctg.NxojYhctuF var1
            ? OptionalLong.of(var1.world.seed())
            : OptionalLong.empty();
      }
   }

   record NNdCSVsRum(List<BlockPos> positions, List<BlockState> states) {
   }

   public static final class NRdwrsPYnI {
      private static final int fKlURlCLOT = 65536;
      private final RegistryAccess access;
      private final ChunkGenerator generator;
      private final ChunkGenerator layoutGenerator;
      private final BiomeSource biomeSource;
      private final RandomState randomState;
      private final StructureTemplateManager templates;
      private final ChunkGeneratorStructureState state;
      private final LevelHeightAccessor height;
      private final ResourceKey<Level> dimension;
      private final long seed;
      private final List<CSguGGThgt.NydeXzWbJn> sets;
      private final ConcurrentHashMap<Long, CSguGGThgt.NtspmvvbTh[]> solved = new ConcurrentHashMap<>();
      private final Map<String, CmcpKDhWuF> captures = new ConcurrentHashMap<>();
      private final Object layout = new Object();
      private final AtomicLong layoutNanos = new AtomicLong();
      private volatile boolean layoutGivenUp;
      private static final long fvXYDDHrIa = TimeUnit.SECONDS.toNanos(Math.max(1, Integer.getInteger("seedgen.structureLayoutSeconds", 20)));
      private final Set<String> unread = Collections.synchronizedSet(new HashSet<>());
      private final StructureManager structures;
      private final CnYqTtyctg.NIENYyMsQF treeWorld;
      private final EnumSet<Structures.Set> taken;
      private volatile ExecutorService background;
      private volatile ExecutorService underBackground;
      private volatile Consumer<int[]> laidOut;
      private volatile Supplier<CsHtdNXnNq> samplers;
      private final Set<Long> pending = ConcurrentHashMap.newKeySet();
      private static final ThreadLocal<Boolean> fWnsSQzOMH = ThreadLocal.withInitial(() -> false);
      private static final ThreadLocal<Boolean> ftenWzfVZE = ThreadLocal.withInitial(() -> false);
      private static final ThreadLocal<LongArrayList> fLHlgdQCfC = ThreadLocal.withInitial(LongArrayList::new);
      private volatile Function<BoundingBox, CSguGGThgt.NRdwrsPYnI.NbnmzpozGR> realBuilder;
      static final Set<Decoration> UNDERGROUND = EnumSet.of(
         Decoration.UNDERGROUND_STRUCTURES, Decoration.STRONGHOLDS, Decoration.UNDERGROUND_ORES, Decoration.UNDERGROUND_DECORATION
      );
      private final boolean ceiling;
      private boolean allForReal;
      private static final int fofGwnyQcw = Math.max(
         1, Integer.getInteger("seedgen.layoutthreads", Math.min(4, (Runtime.getRuntime().availableProcessors() - 2) / 6))
      );
      private final CountDownLatch keptReady = new CountDownLatch(1);
      private final Object keeperLock = new Object();
      private static final boolean fOawgoasXI = !"false".equals(System.getProperty("seedgen.dropleftbehind"));
      private volatile int focusX;
      private volatile int focusZ;
      private volatile int focusReach = Integer.MAX_VALUE;
      private final AtomicLong leftBehind = new AtomicLong();
      private Writer keeper;
      private int keptRead;
      private static final ThreadLocal<String> fiqXmmAZGe = new ThreadLocal<>();
      private final AtomicLong backgroundAsked = new AtomicLong();
      private final AtomicLong backgroundFound = new AtomicLong();
      private final AtomicLong backgroundNanos = new AtomicLong();
      private final Map<String, Long> backgroundBySet = new ConcurrentHashMap<>();
      private static final boolean fJStShQcVc = !"false".equals(System.getProperty("seedgen.fastbiomes"));
      private volatile int climateSame;
      private static final boolean fYUpSOgQEt = Boolean.getBoolean("seedgen.structuredebug");
      private List<CSguGGThgt.NydeXzWbJn> underSets = List.of();
      private final ConcurrentHashMap<Long, Object> underSolved = new ConcurrentHashMap<>();
      private final Set<Long> underPending = ConcurrentHashMap.newKeySet();
      private final AtomicLong underAsked = new AtomicLong();
      private final AtomicLong underFound = new AtomicLong();
      private final AtomicLong underNanos = new AtomicLong();
      private static final Object fMxMzQDrJH = new Object();
      private final Map<Integer, List<ChunkPos>> ringPositions = new ConcurrentHashMap<>();
      private final Set<Integer> ringsPending = ConcurrentHashMap.newKeySet();
      private final int[] askedWithoutRings = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      private volatile Consumer<int[]> undergroundLaidOut;
      private volatile Map<Structure, int[]> stepOrder;
      private StructurePieceSerializationContext pieceContext;
      static final int CHANGES_AROUND = 60;
      private static final CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn fkODEAqYSO = new CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn(List.of(), true);
      private final ConcurrentHashMap<Long, CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn> startsKept = new ConcurrentHashMap<>();

      public static boolean missed() {
         return ftenWzfVZE.get();
      }

      public static boolean takeMissed() {
         boolean var0 = ftenWzfVZE.get();
         ftenWzfVZE.set(false);
         fLHlgdQCfC.get().clear();
         return var0;
      }

      public static long[] missedPlaces() {
         return fLHlgdQCfC.get().toLongArray();
      }

      public boolean laidOut(long[] var1) {
         for (long var5 : var1) {
            if (!this.solved.containsKey(var5) && !this.underSolved.containsKey(var5) && !this.mckabfTguE(var5)) {
               return false;
            }
         }

         return true;
      }

      public boolean reach(long[] var1, int var2, int var3, int var4) {
         for (long var8 : var1) {
            if (this.underSolved.get(var8) instanceof CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var10 && var10.madiHBDbiP(var2, var3, var4)) {
               return true;
            }

            if (this.mckabfTguE(var8)) {
               return true;
            }

            CSguGGThgt.NtspmvvbTh[] var15 = this.solved.get(var8);
            if (var15 != null) {
               for (CSguGGThgt.NtspmvvbTh var14 : var15) {
                  if (var14.reaches(var2, var3, var4)) {
                     return true;
                  }
               }
            }
         }

         return false;
      }

      public void placementsIn(int var1, int var2, int var3, List<CSguGGThgt.NtspmvvbTh> var4) {
         this.collect(null, var1, var2, var3, var4);
      }

      public void buildForReal(Function<BoundingBox, CSguGGThgt.NRdwrsPYnI.NbnmzpozGR> var1) {
         this.realBuilder = var1;
      }

      public void layOutInBackground(Supplier<CsHtdNXnNq> var1, Consumer<int[]> var2, Path var3) {
         this.samplers = var1;
         this.laidOut = var2;
         LinkedBlockingDeque var4 = new LinkedBlockingDeque<Runnable>() {
            public boolean offer(Runnable var1) {
               return this.offerFirst(var1);
            }
         };
         AtomicInteger var5 = new AtomicInteger();
         this.background = new ThreadPoolExecutor(fofGwnyQcw, fofGwnyQcw, 0L, TimeUnit.MILLISECONDS, var4, var1x -> {
            Thread var2x = new Thread(() -> {
               FrameGate.number(64);
               var1x.run();
            }, "SGVulkanite structure layout" + (fofGwnyQcw > 1 ? " " + var5.incrementAndGet() : ""));
            var2x.setDaemon(true);
            var2x.setPriority(1);
            return var2x;
         });
         LinkedBlockingDeque var6 = new LinkedBlockingDeque<Runnable>() {
            public boolean offer(Runnable var1) {
               return this.offerFirst(var1);
            }
         };
         this.underBackground = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, var6, var0 -> {
            Thread var1x = new Thread(() -> {
               FrameGate.number(64);
               var0.run();
            }, "SGVulkanite structure layout exact");
            var1x.setDaemon(true);
            var1x.setPriority(1);
            return var1x;
         });
         if (var3 != null) {
            Thread var7 = new Thread(() -> {
               try {
                  this.moypVCXmEW(var3);
               } finally {
                  this.keptReady.countDown();
               }
            }, "SGVulkanite kept structures");
            var7.setDaemon(true);
            var7.start();
         } else {
            this.keptReady.countDown();
         }
      }

      public void focus(int var1, int var2, int var3) {
         this.focusX = var1;
         this.focusZ = var2;
         this.focusReach = var3;
      }

      private boolean mENdNjiruX(int var1, int var2) {
         int var3 = this.focusReach;
         return fOawgoasXI && var3 != Integer.MAX_VALUE && Math.max(Math.abs(var1 - this.focusX), Math.abs(var2 - this.focusZ)) > var3;
      }

      public int waiting() {
         return this.pending.size() + this.underPending.size();
      }

      public long laidOutPlaces() {
         return this.backgroundAsked.get();
      }

      public long droppedPlaces() {
         return this.leftBehind.get();
      }

      public void stopLayingOut() {
         ExecutorService var1 = this.underBackground;
         if (var1 != null) {
            var1.shutdown();
            if (var1 instanceof ThreadPoolExecutor var2) {
               var2.getQueue().clear();
            }
         }

         ExecutorService var4 = this.background;
         if (var4 != null) {
            var4.shutdown();
            if (var4 instanceof ThreadPoolExecutor var3) {
               var3.getQueue().clear();
            }

            SeedGenCore.LOGGER
               .info(
                  "SGVK D0039 {} {} {} {} {} {} {}",
                  new Object[]{
                     this.backgroundAsked.get(),
                     this.sets.size(),
                     this.dimension.identifier(),
                     this.backgroundFound.get(),
                     this.backgroundNanos.get() / 1000000L,
                     this.pending.size(),
                     this.leftBehind.get()
                  }
               );
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0040 {}",
                  this.backgroundBySet
                     .entrySet()
                     .stream()
                     .sorted(Entry.<String, Long>comparingByValue().reversed())
                     .map(var0 -> var0.getKey() + " " + var0.getValue() / 1000000L + " ms")
                     .toList()
               );
            if (!this.underSets.isEmpty()) {
               SeedGenCore.LOGGER
                  .info(
                     "SGVK D0041 {} {} {} {}",
                     new Object[]{this.underAsked.get(), this.underFound.get(), this.underNanos.get() / 1000000L, this.underPending.size()}
                  );
            }
         }

         Thread var5 = new Thread(() -> {
            synchronized (this.keeperLock) {
               if (this.keeper != null) {
                  try {
                     this.keeper.close();
                  } catch (IOException var4x) {
                  }

                  this.keeper = null;
               }
            }
         }, "SGVulkanite structure layouts closer");
         var5.setDaemon(true);
         var5.start();
      }

      private void mkNuAjTVDT(CSguGGThgt.NydeXzWbJn var1, int var2, int var3, long var4, CSguGGThgt.NtspmvvbTh[] var6) {
         if (this.solved.size() >= 262144) {
            this.solved.clear();
         }

         this.solved.put(var4, var6);
         if (var6 != CSguGGThgt.fkPoeOCKod) {
            synchronized (this.keeperLock) {
               this.mFGvNlfvpn(var1, var2, var3, var6);
            }
         }
      }

      private void mFGvNlfvpn(CSguGGThgt.NydeXzWbJn var1, int var2, int var3, CSguGGThgt.NtspmvvbTh[] var4) {
         if (this.keeper != null) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("s", var1.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("?"));
            var5.addProperty("x", var2);
            var5.addProperty("z", var3);
            JsonArray var6 = new JsonArray();

            for (CSguGGThgt.NtspmvvbTh var10 : var4) {
               JsonObject var11 = new JsonObject();
               var11.addProperty("x", var10.x());
               var11.addProperty("y", var10.y());
               var11.addProperty("z", var10.z());
               var11.addProperty("g", var10.followsGround());
               JsonArray var12 = new JsonArray();
               var12.add(var10.minX());
               var12.add(var10.maxX());
               var12.add(var10.minZ());
               var12.add(var10.maxZ());
               var11.add("box", var12);
               if (var10.source() instanceof CSguGGThgt.NWJUigZyzO var14) {
                  var11.addProperty("t", var14.location().toString());
                  var11.addProperty("r", var14.rotation().ordinal());
                  if (var14.processors() != null) {
                     var11.addProperty("pl", var14.processors().toString());
                  }
               } else {
                  if (!(var10.source() instanceof CSguGGThgt.NNdCSVsRum var13)) {
                     continue;
                  }

                  ArrayList var24 = new ArrayList();
                  HashMap var16 = new HashMap();
                  JsonArray var17 = new JsonArray();

                  for (int var18 = 0; var18 < var13.positions().size(); var18++) {
                     BlockState var19 = var13.states().get(var18);
                     Integer var20 = (Integer)var16.get(var19);
                     if (var20 == null) {
                        var20 = var24.size();
                        var16.put(var19, var20);
                        var24.add(
                           BlockState.CODEC
                              .encodeStart(JsonOps.INSTANCE, var19)
                              .result()
                              .<String>map(JsonElement::toString)
                              .orElse("{\"Name\":\"minecraft:air\"}")
                        );
                     }

                     BlockPos var21 = var13.positions().get(var18);
                     var17.add(var21.getX());
                     var17.add(var21.getY());
                     var17.add(var21.getZ());
                     var17.add(var20);
                  }

                  JsonArray var25 = new JsonArray();
                  var24.forEach(var25::add);
                  var11.add("palette", var25);
                  var11.add("blocks", var17);
               }

               var6.add(var11);
            }

            var5.add("p", var6);

            try {
               this.keeper.write(var5.toString());
               this.keeper.write(10);
               this.keeper.flush();
            } catch (IOException var22) {
               SeedGenCore.LOGGER.warn("SGVulkanite: Could not keep a structure layout.", var22);
               this.keeper = null;
            }
         }
      }

      private void moypVCXmEW(Path var1) {
         HashMap var2 = new HashMap();

         for (CSguGGThgt.NydeXzWbJn var4 : this.sets) {
            var4.fUxbAFwnXj.unwrapKey().ifPresent(var2x -> var2.put(var2x.identifier().toString(), var4));
         }

         long var28 = System.nanoTime();
         if (Files.isRegularFile(var1)) {
            try (BufferedReader var5 = new BufferedReader(new InputStreamReader(new GZIPInputStream(Files.newInputStream(var1)), StandardCharsets.UTF_8))) {
               for (String var6 = var5.readLine(); var6 != null; var6 = var5.readLine()) {
                  JsonObject var7 = JsonParser.parseString(var6).getAsJsonObject();
                  CSguGGThgt.NydeXzWbJn var8 = (CSguGGThgt.NydeXzWbJn)var2.get(var7.get("s").getAsString());
                  if (var8 != null) {
                     ArrayList var9 = new ArrayList();

                     for (JsonElement var11 : var7.getAsJsonArray("p")) {
                        JsonObject var12 = var11.getAsJsonObject();
                        JsonArray var13 = var12.getAsJsonArray("box");
                        int var14 = var12.get("x").getAsInt();
                        int var15 = var12.get("y").getAsInt();
                        int var16 = var12.get("z").getAsInt();
                        if (var12.has("t")) {
                           Identifier var32 = Identifier.parse(var12.get("t").getAsString());
                           Rotation var34 = Rotation.values()[var12.get("r").getAsInt()];
                           Identifier var36 = var12.has("pl") ? Identifier.parse(var12.get("pl").getAsString()) : null;
                           CmcpKDhWuF var37 = this.mTXAuVFKfO(var32, var34, var36);
                           if (var37 != null) {
                              var9.add(
                                 new CSguGGThgt.NtspmvvbTh(
                                    var37,
                                    var14,
                                    var15,
                                    var16,
                                    var12.get("g").getAsBoolean(),
                                    var13.get(0).getAsInt(),
                                    var13.get(1).getAsInt(),
                                    var13.get(2).getAsInt(),
                                    var13.get(3).getAsInt(),
                                    true,
                                    new CSguGGThgt.NWJUigZyzO(var32, var34, var36)
                                 )
                              );
                           }
                        } else {
                           ArrayList var17 = new ArrayList();

                           for (JsonElement var19 : var12.getAsJsonArray("palette")) {
                              var17.add(
                                 BlockState.CODEC
                                    .parse(JsonOps.INSTANCE, JsonParser.parseString(var19.getAsString()))
                                    .result()
                                    .orElse(Blocks.AIR.defaultBlockState())
                              );
                           }

                           JsonArray var33 = var12.getAsJsonArray("blocks");
                           ArrayList var35 = new ArrayList(var33.size() / 4);
                           ArrayList var20 = new ArrayList(var33.size() / 4);

                           for (byte var21 = 0; var21 + 3 < var33.size(); var21 += 4) {
                              var35.add(new BlockPos(var33.get(var21).getAsInt(), var33.get(var21 + 1).getAsInt(), var33.get(var21 + 2).getAsInt()));
                              var20.add((BlockState)var17.get(var33.get(var21 + 3).getAsInt()));
                           }

                           var9.add(
                              new CSguGGThgt.NtspmvvbTh(
                                 CmcpKDhWuF.mbXAOBsxSz("kept", var35, var20),
                                 var14,
                                 var15,
                                 var16,
                                 false,
                                 var13.get(0).getAsInt(),
                                 var13.get(1).getAsInt(),
                                 var13.get(2).getAsInt(),
                                 var13.get(3).getAsInt(),
                                 false,
                                 new CSguGGThgt.NNdCSVsRum(CnYqTtyctg.packed(var35), var20)
                              )
                           );
                        }
                     }

                     int var30 = var7.get("x").getAsInt();
                     int var31 = var7.get("z").getAsInt();
                     this.solved.put(mmXCLbWIRe(var8.index, var30, var31), var9.isEmpty() ? CSguGGThgt.fKKiDhnqpF : var9.toArray(CSguGGThgt.fKKiDhnqpF));
                     this.keptRead++;
                  }
               }
            } catch (IOException | RuntimeException var27) {
               SeedGenCore.LOGGER.debug("SGVK D0042 {}", this.keptRead, var27);
            }
         }

         SeedGenCore.LOGGER.info("SGVK D0043 {} {} {}", new Object[]{this.keptRead, this.dimension.identifier(), (System.nanoTime() - var28) / 1000000L});

         try {
            Files.createDirectories(var1.getParent());
            synchronized (this.keeperLock) {
               this.keeper = new OutputStreamWriter(
                  new GZIPOutputStream(Files.newOutputStream(var1, StandardOpenOption.CREATE, StandardOpenOption.APPEND), true), StandardCharsets.UTF_8
               );
            }
         } catch (IOException var24) {
            SeedGenCore.LOGGER.warn("SGVK D0044 {} {}", new Object[]{this.dimension.identifier(), var1, var24});
         }
      }

      public static void waitForLayout(boolean var0) {
         fWnsSQzOMH.set(var0);
      }

      public static void onlySet(String var0) {
         fiqXmmAZGe.set(var0);
      }

      public boolean draws(Structures.Set var1) {
         return !this.taken.contains(var1);
      }

      NRdwrsPYnI(
         RegistryAccess var1,
         ChunkGenerator var2,
         BiomeSource var3,
         RandomState var4,
         StructureTemplateManager var5,
         ChunkGeneratorStructureState var6,
         LevelHeightAccessor var7,
         long var8,
         List<CSguGGThgt.NydeXzWbJn> var10,
         StructureManager var11,
         CnYqTtyctg.NIENYyMsQF var12,
         EnumSet<Structures.Set> var13,
         ResourceKey<Level> var14
      ) {
         this.dimension = var14;
         this.ceiling = var7 instanceof Level var15 && var15.dimensionType().hasCeiling();
         this.structures = var11;
         this.treeWorld = var12;
         this.taken = var13;
         this.access = var1;
         this.generator = var2;
         this.layoutGenerator = CMAbmpcerI.of(var2);
         this.biomeSource = var3;
         this.randomState = var4;
         this.templates = var5;
         this.state = var6;
         this.height = var7;
         this.seed = var8;
         this.sets = var10;
      }

      void collect(CsHtdNXnNq var1, int var2, int var3, int var4, List<CSguGGThgt.NtspmvvbTh> var5) {
         String var6 = fiqXmmAZGe.get();

         for (CSguGGThgt.NydeXzWbJn var8 : this.sets) {
            if (var6 == null || var8.fUxbAFwnXj.unwrapKey().map(var1x -> var1x.identifier().toString().equals(var6)).orElse(false)) {
               int var9 = var8.fIWvBhkpUF;
               int var10 = var2 - var9 >> 4;
               int var11 = var2 + var4 + var9 >> 4;
               int var12 = var3 - var9 >> 4;
               int var13 = var3 + var4 + var9 >> 4;
               StructurePlacement var14 = ((StructureSet)var8.fUxbAFwnXj.value()).placement();
               if (var14 instanceof RandomSpreadStructurePlacement var15) {
                  int var26 = Math.max(1, var15.spacing());
                  int var28 = Math.floorDiv(var10, var26);
                  int var19 = Math.floorDiv(var11, var26);
                  int var20 = Math.floorDiv(var12, var26);
                  int var21 = Math.floorDiv(var13, var26);

                  for (int var22 = var20; var22 <= var21; var22++) {
                     for (int var23 = var28; var23 <= var19; var23++) {
                        ChunkPos var24 = var15.getPotentialStructureChunk(this.seed, var23 * var26, var22 * var26);
                        this.mVplhCyMRm(var1, var8, var24.x(), var24.z(), var2, var3, var4, var5);
                     }
                  }
               } else if (var14 instanceof ConcentricRingsStructurePlacement var16) {
                  for (ChunkPos var27 : this.state.getRingPositionsFor(var16)) {
                     if (var27.x() >= var10 && var27.x() <= var11 && var27.z() >= var12 && var27.z() <= var13) {
                        this.mVplhCyMRm(var1, var8, var27.x(), var27.z(), var2, var3, var4, var5);
                     }
                  }
               } else if ((long)(var11 - var10 + 1) * (var13 - var12 + 1) <= 1024L) {
                  for (int var17 = var12; var17 <= var13; var17++) {
                     for (int var18 = var10; var18 <= var11; var18++) {
                        this.mVplhCyMRm(var1, var8, var18, var17, var2, var3, var4, var5);
                     }
                  }
               }
            }
         }
      }

      private void mVplhCyMRm(CsHtdNXnNq var1, CSguGGThgt.NydeXzWbJn var2, int var3, int var4, int var5, int var6, int var7, List<CSguGGThgt.NtspmvvbTh> var8) {
         if (var8.size() < 8192) {
            long var9 = mmXCLbWIRe(var2.index, var3, var4);
            CSguGGThgt.NtspmvvbTh[] var11 = this.solved.get(var9);
            ExecutorService var12 = this.background;
            if (var11 == null && var12 != null && !fWnsSQzOMH.get()) {
               ftenWzfVZE.set(true);
               fLHlgdQCfC.get().add(var9);
               if (this.pending.add(var9)) {
                  try {
                     var12.execute(() -> this.mEENEanOMO(var2, var3, var4, var9));
                  } catch (RejectedExecutionException var19) {
                     this.pending.remove(var9);
                  }
               }

               return;
            }

            if (var11 == null) {
               if (this.layoutGivenUp && !fWnsSQzOMH.get()) {
                  return;
               }

               synchronized (this.layout) {
                  var11 = this.solved.get(var9);
                  if (var11 == null) {
                     long var14 = System.nanoTime();
                     var11 = this.mMrKIKMrIT(var1, var2, new ChunkPos(var3, var4));
                     long var16 = this.layoutNanos.addAndGet(System.nanoTime() - var14);
                     if (var16 > fvXYDDHrIa && !this.layoutGivenUp) {
                        this.layoutGivenUp = true;
                        SeedGenCore.LOGGER.warn("SGVK D0045 {}", var16 / 1000000000L);
                     }

                     if (var11 != null) {
                        this.mkNuAjTVDT(var2, var3, var4, var9, var11);
                     }
                  }
               }
            }

            if (var11 != null) {
               for (CSguGGThgt.NtspmvvbTh var23 : var11) {
                  if (var23.reaches(var5, var6, var7)) {
                     var8.add(var23);
                  }
               }
            }
         }
      }

      private void mEENEanOMO(CSguGGThgt.NydeXzWbJn var1, int var2, int var3, long var4) {
         try {
            try {
               this.keptReady.await();
               if (this.mENdNjiruX(var2, var3)) {
                  this.leftBehind.incrementAndGet();
                  return;
               }

               HeapGate.await();
               FrameGate.await();
               CSguGGThgt.NtspmvvbTh[] var6 = this.solved.get(var4);
               if (var6 == null) {
                  long var22 = System.nanoTime();
                  var6 = this.mMrKIKMrIT(this.samplers.get(), var1, new ChunkPos(var2, var3));
                  this.backgroundNanos.addAndGet(System.nanoTime() - var22);
                  this.backgroundBySet
                     .merge(var1.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?"), System.nanoTime() - var22, Long::sum);
                  this.backgroundAsked.incrementAndGet();
                  if (var6 != null && var6.length > 0) {
                     this.backgroundFound.incrementAndGet();
                  }

                  if (var6 == null) {
                     return;
                  }

                  this.mkNuAjTVDT(var1, var2, var3, var4, var6);
               }

               if (var6.length > 0 && this.laidOut != null) {
                  int var23 = Integer.MAX_VALUE;
                  int var8 = Integer.MAX_VALUE;
                  int var9 = Integer.MIN_VALUE;
                  int var10 = Integer.MIN_VALUE;

                  for (CSguGGThgt.NtspmvvbTh var14 : var6) {
                     var23 = Math.min(var23, var14.minX());
                     var8 = Math.min(var8, var14.minZ());
                     var9 = Math.max(var9, var14.maxX());
                     var10 = Math.max(var10, var14.maxZ());
                  }

                  this.laidOut.accept(new int[]{var23, var8, var9, var10});
                  return;
               }
            } catch (InterruptedException var19) {
               Thread.currentThread().interrupt();
            } catch (RuntimeException | LinkageError var20) {
               this.mYxAdcGRgN("a structure set in the background", var20 instanceof RuntimeException var7 ? var7 : new RuntimeException(var20));
            }
         } finally {
            this.pending.remove(var4);
         }
      }

      private static long mmXCLbWIRe(int var0, int var1, int var2) {
         return (long)var0 << 56 | (var1 & 268435455L) << 28 | var2 & 268435455L;
      }

      private CSguGGThgt.NtspmvvbTh[] mMrKIKMrIT(CsHtdNXnNq var1, CSguGGThgt.NydeXzWbJn var2, ChunkPos var3) {
         StructurePlacement var4 = ((StructureSet)var2.fUxbAFwnXj.value()).placement();

         try {
            if (!var4.isStructureChunk(this.state, var3.x(), var3.z())) {
               return CSguGGThgt.fkPoeOCKod;
            }
         } catch (RuntimeException var21) {
            this.mYxAdcGRgN(var4.getClass().getSimpleName(), var21);
            return null;
         }

         Sampler var6 = this.exactClimate(var1);
         if (var6 != null) {
            CEqftLYeqU.FAST.set(var6);
         }

         boolean var7 = var1 != null && CMAbmpcerI.wraps(this.layoutGenerator);
         if (var7) {
            CMAbmpcerI.SAMPLER.set(var1);
         }

         StructureStart var5;
         try {
            var5 = this.mTWrDnTNKv(var2, var3);
         } catch (RuntimeException var19) {
            this.mYxAdcGRgN(var2.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("a structure set"), var19);
            return null;
         } finally {
            if (var6 != null) {
               CEqftLYeqU.FAST.remove();
            }

            if (var7) {
               CMAbmpcerI.SAMPLER.remove();
            }
         }

         if (var5 == null) {
            return CSguGGThgt.fKKiDhnqpF;
         }

         ArrayList var8 = new ArrayList();
         int var9 = var2.fIWvBhkpUF;
         Function var10 = this.realBuilder;
         CSguGGThgt.NtspmvvbTh var11 = null;
         if (var10 != null
            && (this.allForReal || !var2.vanilla)
            && (this.ceiling || !UNDERGROUND.contains(var5.getStructure().step()))
            && (this.allForReal || var5.getPieces().stream().anyMatch(this::mFMixQbNed))) {
            var11 = this.mslvBRPuTI(var10, var5.getBoundingBox());
         }

         if (this.allForReal && var11 == null) {
            return CSguGGThgt.fKKiDhnqpF;
         }

         for (StructurePiece var13 : var5.getPieces()) {
            CSguGGThgt.NtspmvvbTh var14 = var11 != null ? null : this.drawn(var1, var13);
            if (var14 != null) {
               var8.add(var14);
               int var15 = Math.max(
                  Math.max(var3.getMinBlockX() - var14.minX(), var14.maxX() - var3.getMinBlockX()),
                  Math.max(var3.getMinBlockZ() - var14.minZ(), var14.maxZ() - var3.getMinBlockZ())
               );
               var9 = Math.max(var9, Math.min(256, var15));
            }
         }

         if (var11 != null) {
            var8.add(var11);
            var9 = Math.max(
               var9,
               Math.min(
                  256,
                  Math.max(
                     Math.max(var3.getMinBlockX() - var11.minX(), var11.maxX() - var3.getMinBlockX()),
                     Math.max(var3.getMinBlockZ() - var11.minZ(), var11.maxZ() - var3.getMinBlockZ())
                  )
               )
            );
         }

         if (var9 > var2.fIWvBhkpUF) {
            var2.fIWvBhkpUF = var9;
         }

         return var8.isEmpty() ? CSguGGThgt.fKKiDhnqpF : var8.toArray(CSguGGThgt.fKKiDhnqpF);
      }

      private @Nullable Sampler exactClimate(CsHtdNXnNq var1) {
         if (var1 != null && fJStShQcVc && CMAbmpcerI.wraps(this.layoutGenerator)) {
            Sampler var2 = var1.mNJseQyqtD();
            if (this.climateSame == 0) {
               synchronized (this) {
                  if (this.climateSame == 0) {
                     boolean var4;
                     try {
                        var4 = CEqftLYeqU.same(var2, CwNwAzyQpf.mrkrzahnkA(this.randomState), this.seed, this.height.getMinY(), this.height.getMaxY());
                     } catch (RuntimeException var7) {
                        var4 = false;
                     }

                     this.climateSame = var4 ? 1 : -1;
                     SeedGenCore.LOGGER
                        .info(
                           "SGVK D0046 {} {}",
                           this.dimension.identifier(),
                           var4 ? "seedgens compiled climate (the games at 256 points)" : "the games climate (seedgens differs)"
                        );
                  }
               }
            }

            return this.climateSame > 0 ? var2 : null;
         } else {
            return null;
         }
      }

      private StructureStart mTWrDnTNKv(CSguGGThgt.NydeXzWbJn var1, ChunkPos var2) {
         ArrayList var3 = new ArrayList(((StructureSet)var1.fUxbAFwnXj.value()).structures());
         if (var3.size() == 1) {
            return this.mCNXbyncUu((StructureSelectionEntry)var3.get(0), var2);
         }

         WorldgenRandom var4 = new WorldgenRandom(new LegacyRandomSource(0L));
         var4.setLargeFeatureSeed(this.seed, var2.x(), var2.z());
         int var5 = 0;

         for (StructureSelectionEntry var7 : var3) {
            var5 += var7.weight();
         }

         while (!var3.isEmpty() && var5 > 0) {
            int var11 = var4.nextInt(var5);
            int var12 = 0;
            Iterator var8 = var3.iterator();

            while (true) {
               if (var8.hasNext()) {
                  StructureSelectionEntry var9 = (StructureSelectionEntry)var8.next();
                  var11 -= var9.weight();
                  if (var11 >= 0) {
                     var12++;
                     continue;
                  }
               }

               var12 = Math.min(var12, var3.size() - 1);
               StructureSelectionEntry var14 = (StructureSelectionEntry)var3.get(var12);
               StructureStart var10 = this.mCNXbyncUu(var14, var2);
               if (var10 != null) {
                  return var10;
               }

               var3.remove(var12);
               var5 -= var14.weight();
               break;
            }
         }

         return null;
      }

      private StructureStart mCNXbyncUu(StructureSelectionEntry var1, ChunkPos var2) {
         Structure var3 = (Structure)var1.structure().value();
         Predicate var4 = var3.biomes()::contains;
         boolean var5 = var1.structure().unwrapKey().map(var0 -> "minecraft".equals(var0.identifier().getNamespace())).orElse(false);
         StructureStart var6 = var3.generate(
            var1.structure(),
            this.dimension,
            this.access,
            var5 ? this.layoutGenerator : this.generator,
            var5 ? this.layoutGenerator.getBiomeSource() : this.biomeSource,
            CwNwAzyQpf.mrkrzahnkA(this.randomState),
            this.randomState,
            this.templates,
            this.seed,
            var2,
            0,
            this.height,
            var4
         );
         return var6.isValid() ? var6 : null;
      }

      private boolean mFMixQbNed(StructurePiece var1) {
         if (var1 instanceof PoolElementStructurePiece var2
            && (var2.getElement() instanceof FeaturePoolElement || var2.getElement() instanceof EmptyPoolElement)) {
            return false;
         } else if (var1 instanceof PoolElementStructurePiece var5 && var5.getElement() instanceof SinglePoolElement var3) {
            Identifier var6 = this.mKoAEhJJUL(var3);
            return var6 == null || this.templates.get(var6).isEmpty();
         } else {
            return true;
         }
      }

      private CSguGGThgt.NtspmvvbTh mslvBRPuTI(Function<BoundingBox, CSguGGThgt.NRdwrsPYnI.NbnmzpozGR> var1, BoundingBox var2) {
         CSguGGThgt.NRdwrsPYnI.NbnmzpozGR var3;
         try {
            synchronized (this.layout) {
               var3 = (CSguGGThgt.NRdwrsPYnI.NbnmzpozGR)var1.apply(var2);
            }
         } catch (RuntimeException | LinkageError var9) {
            this.mYxAdcGRgN("a structure made for real", var9 instanceof RuntimeException var5 ? var5 : new RuntimeException(var9));
            return null;
         }

         if (var3 != null && !var3.positions().isEmpty()) {
            int var10 = Integer.MAX_VALUE;

            for (BlockPos var6 : var3.positions()) {
               var10 = Math.min(var10, var6.getY());
            }

            ArrayList var12 = new ArrayList(var3.positions().size());

            for (BlockPos var7 : var3.positions()) {
               var12.add(new BlockPos(var7.getX() - var2.minX(), var7.getY() - var10, var7.getZ() - var2.minZ()));
            }

            return new CSguGGThgt.NtspmvvbTh(
               CmcpKDhWuF.mbXAOBsxSz("made for real", var12, var3.states()),
               var2.minX(),
               var10,
               var2.minZ(),
               false,
               var2.minX(),
               var2.maxX(),
               var2.minZ(),
               var2.maxZ(),
               false,
               new CSguGGThgt.NNdCSVsRum(CnYqTtyctg.packed(var12), var3.states())
            );
         } else {
            return null;
         }
      }

      private CSguGGThgt.NtspmvvbTh drawn(CsHtdNXnNq var1, StructurePiece var2) {
         if (var2 instanceof PoolElementStructurePiece var3 && var3.getElement() instanceof SinglePoolElement var4) {
            Identifier var11 = this.mKoAEhJJUL(var4);
            Identifier var6 = mErDQHctot(var4);
            CmcpKDhWuF var7 = var11 == null ? null : this.mTXAuVFKfO(var11, var3.getRotation(), var6);
            if (var7 != null) {
               BlockPos var8 = var3.getPosition();
               BoundingBox var9 = var3.getBoundingBox();
               boolean var10 = var4.getProjection() == Projection.TERRAIN_MATCHING;
               return new CSguGGThgt.NtspmvvbTh(
                  var7,
                  var8.getX(),
                  var8.getY(),
                  var8.getZ(),
                  var10,
                  var9.minX(),
                  var9.maxX(),
                  var9.minZ(),
                  var9.maxZ(),
                  true,
                  new CSguGGThgt.NWJUigZyzO(var11, var3.getRotation(), var6)
               );
            }

            if (var11 != null && this.templates.get(var11).isPresent()) {
               return null;
            }
         }

         return this.built(var1, var2);
      }

      private BlockState mvnSTpLaOz() {
         return this.generator instanceof NoiseBasedChunkGenerator var1 ? ((NoiseGeneratorSettings)var1.generatorSettings().value()).defaultFluid() : null;
      }

      private CSguGGThgt.NtspmvvbTh built(CsHtdNXnNq var1, StructurePiece var2) {
         BoundingBox var3 = var2.getBoundingBox();
         ChunkPos var4 = new ChunkPos(var3.minX() >> 4, var3.minZ() >> 4);
         BlockPos var5 = new BlockPos(var3.minX(), var3.minY(), var3.minZ());
         RandomSource var6 = RandomSource.create(this.seed ^ var3.minX() * 341873128712L + var3.minZ() * 132897987541L);
         String var7 = var2.getClass().getSimpleName();
         BoundingBox var8 = new BoundingBox(var3.minX() - 8, this.height.getMinY(), var3.minZ() - 8, var3.maxX() + 8, this.height.getMaxY(), var3.maxZ() + 8);
         CnYqTtyctg.NqMSAOpRZx var9 = CnYqTtyctg.buildKeeping(
            var6x -> var2.postProcess(var6x, this.structures, this.generator, var6, var8, var4, var5),
            this.ceiling && CskULpKKIo.fBwFuNRDxk
               ? CskULpKKIo.mBhTibGjTS(var1, this.generator.getSeaLevel(), this.mvnSTpLaOz())
               : CskULpKKIo.terrain(var1, this.generator.getSeaLevel()),
            this.treeWorld,
            var1x -> var1.mcTLXXrWRF(var1x.getX(), var1x.getY(), var1x.getZ()),
            this.seed,
            var6,
            var7
         );
         if (var9.isEmpty()) {
            if (this.unread.add(var7)) {
               SeedGenCore.LOGGER.info("SGVK D0047 {}", var7);
            }

            return null;
         } else {
            int var10 = Integer.MAX_VALUE;
            int var11 = Integer.MAX_VALUE;
            int var12 = Integer.MAX_VALUE;
            int var13 = Integer.MIN_VALUE;
            int var14 = Integer.MIN_VALUE;

            for (BlockPos var16 : var9.positions()) {
               var10 = Math.min(var10, var16.getY());
               var11 = Math.min(var11, var16.getX());
               var12 = Math.min(var12, var16.getZ());
               var13 = Math.max(var13, var16.getX());
               var14 = Math.max(var14, var16.getZ());
            }

            ArrayList var18 = new ArrayList(var9.positions().size());

            for (BlockPos var17 : var9.positions()) {
               var18.add(new BlockPos(var17.getX() - var11, var17.getY() - var10, var17.getZ() - var12));
            }

            return new CSguGGThgt.NtspmvvbTh(
               CmcpKDhWuF.mbXAOBsxSz(var7, var18, var9.states()),
               var11,
               var10,
               var12,
               false,
               var11,
               var13,
               var12,
               var14,
               false,
               new CSguGGThgt.NNdCSVsRum(CnYqTtyctg.packed(var18), var9.states())
            );
         }
      }

      private Identifier mKoAEhJJUL(SinglePoolElement var1) {
         JsonElement var2 = (JsonElement)SinglePoolElement.CODEC
            .codec()
            .encodeStart(this.access.createSerializationContext(JsonOps.INSTANCE), var1)
            .result()
            .orElse(null);
         if (var2 != null && var2.isJsonObject()) {
            JsonElement var3 = var2.getAsJsonObject().get("location");
            return var3 != null && var3.isJsonPrimitive() ? Identifier.tryParse(var3.getAsString()) : null;
         } else {
            this.unread.add("single_pool_element");
            return null;
         }
      }

      private static Identifier mErDQHctot(SinglePoolElement var0) {
         return var0.processors.unwrapKey().map(var0x -> var0x.identifier()).orElse(null);
      }

      private CmcpKDhWuF mTXAuVFKfO(Identifier var1, Rotation var2, Identifier var3) {
         String var4 = var1 + "#" + var2.ordinal() + "#" + var3;
         CmcpKDhWuF var5 = this.captures.get(var4);
         if (var5 != null) {
            return var5;
         }

         StructureTemplate var6 = (StructureTemplate)this.templates.get(var1).orElse(null);
         if (var6 == null) {
            this.unread.add(var1.toString());
            return null;
         }

         List var7 = this.mEmtvrfwBg(var1, CSguGGThgt.blocks(var6), var2, var3);
         ArrayList var8 = new ArrayList(var7.size());
         ArrayList var9 = new ArrayList(var7.size());

         for (StructureBlockInfo var11 : var7) {
            if (!var11.state().isAir() && !CSguGGThgt.mdLQrAKZxI(var11.state()) && !CSguGGThgt.mVERAgKHWQ(var11.state())) {
               var8.add(var11.pos());
               var9.add(var11.state());
            }
         }

         if (var8.isEmpty()) {
            return null;
         }

         CmcpKDhWuF var12 = CmcpKDhWuF.mbXAOBsxSz(var1.toString(), var8, var9);
         this.captures.put(var4, var12);
         return var12;
      }

      private List<StructureBlockInfo> mEmtvrfwBg(Identifier var1, List<StructureBlockInfo> var2, Rotation var3, Identifier var4) {
         ArrayList var5 = new ArrayList(var2.size());

         for (StructureBlockInfo var7 : var2) {
            var5.add(new StructureBlockInfo(StructureTemplate.transform(var7.pos(), Mirror.NONE, var3, BlockPos.ZERO), var7.state().rotate(var3), var7.nbt()));
         }

         if (var4 == null) {
            return var5;
         }

         StructureProcessorList var13 = (StructureProcessorList)this.access.lookupOrThrow(Registries.PROCESSOR_LIST).getValue(var4);
         if (var13 != null && !var13.list().isEmpty()) {
            StructurePlaceSettings var14 = new StructurePlaceSettings().setRotation(var3).setKnownShape(true).setIgnoreEntities(true);
            var13.list().forEach(var14::addProcessor);
            ArrayList var8 = new ArrayList(1);
            Holder var9 = (Holder)this.biomeSource.possibleBiomes().iterator().next();
            CnYqTtyctg.build(
               var3x -> var8.add(StructureTemplate.processBlockInfos(var3x, BlockPos.ZERO, BlockPos.ZERO, var14, var2)),
               CSguGGThgt.AIR,
               this.treeWorld,
               var1x -> var9,
               this.seed,
               RandomSource.create(this.seed),
               "the processors " + var4
            );
            if (var8.isEmpty()) {
               return var5;
            }

            ArrayList var10 = new ArrayList(((List)var8.get(0)).size());

            for (StructureBlockInfo var12 : (List)var8.get(0)) {
               var10.add(new StructureBlockInfo(var12.pos(), var12.state().rotate(var3), var12.nbt()));
            }

            return var10;
         } else {
            return var5;
         }
      }

      private void mYxAdcGRgN(String var1, RuntimeException var2) {
         ExecutorService var3 = this.background;
         if (var3 == null || !var3.isShutdown()) {
            if (this.unread.add(var1)) {
               SeedGenCore.LOGGER.warn("SGVK D0048 {} {}", var1, var2.toString());
            }
         }
      }

      public Set<String> unread() {
         return this.unread;
      }

      CSguGGThgt.NRdwrsPYnI underground(List<Holder<StructureSet>> var1) {
         ArrayList var2 = new ArrayList();

         for (Holder var4 : var1) {
            if (this.sets.size() + var2.size() < 255) {
               var2.add(new CSguGGThgt.NydeXzWbJn(this.sets.size() + var2.size(), var4));
            }
         }

         this.underSets = List.copyOf(var2);
         if (!var2.isEmpty()) {
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0049 {} {} {}",
                  new Object[]{
                     var2.size(),
                     this.dimension.identifier(),
                     var2.stream().map(var0 -> var0.fUxbAFwnXj.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?")).toList()
                  }
               );
         }

         return this;
      }

      public boolean hasUnderground() {
         return !this.underSets.isEmpty();
      }

      public void onUndergroundLaidOut(Consumer<int[]> var1) {
         this.undergroundLaidOut = var1;
      }

      public CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn undergroundStarts(int var1, int var2) {
         if (this.underSets.isEmpty()) {
            return fkODEAqYSO;
         }

         long var3 = ChunkPos.pack(var1, var2);
         CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn var5 = this.startsKept.get(var3);
         if (var5 != null) {
            return var5;
         }

         CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn var6 = this.mVRHEsmHsy(var1, var2);
         if (var6.complete()) {
            if (this.startsKept.size() > 65536) {
               this.startsKept.clear();
            }

            this.startsKept.put(var3, var6);
         }

         return var6;
      }

      private CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn mVRHEsmHsy(int var1, int var2) {
         ArrayList var3 = null;
         boolean var4 = true;
         int var5 = var1 << 4;
         int var6 = var2 << 4;

         for (CSguGGThgt.NydeXzWbJn var8 : this.underSets) {
            StructurePlacement var9 = ((StructureSet)var8.fUxbAFwnXj.value()).placement();
            if (var9 instanceof RandomSpreadStructurePlacement var10) {
               int var19 = Math.max(1, var10.spacing());

               for (int var21 = Math.floorDiv(var1 - 8, var19); var21 <= Math.floorDiv(var1 + 8, var19); var21++) {
                  for (int var23 = Math.floorDiv(var2 - 8, var19); var23 <= Math.floorDiv(var2 + 8, var19); var23++) {
                     ChunkPos var25 = var10.getPotentialStructureChunk(this.seed, var21 * var19, var23 * var19);
                     if (Math.abs(var25.x() - var1) <= 8 && Math.abs(var25.z() - var2) <= 8) {
                        Object var26 = this.mnlbktnrkK(var8, var25.x(), var25.z(), true);
                        var4 &= var26 != null;
                        if (var26 instanceof CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var17
                           && var17.start.getBoundingBox().intersects(var5, var6, var5 + 15, var6 + 15)) {
                           (var3 == null ? (var3 = new ArrayList()) : var3).add(var17);
                        }
                     }
                  }
               }
            } else if (var9 instanceof ConcentricRingsStructurePlacement var11) {
               List var18 = this.mLqAYvnteK(var8, var11, var1, var2, true);
               if (var18 == null) {
                  var4 = false;
               } else {
                  for (ChunkPos var22 : var18) {
                     if (Math.abs(var22.x() - var1) <= 8 && Math.abs(var22.z() - var2) <= 8) {
                        Object var24 = this.mnlbktnrkK(var8, var22.x(), var22.z(), true);
                        var4 &= var24 != null;
                        if (var24 instanceof CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var16
                           && var16.start.getBoundingBox().intersects(var5, var6, var5 + 15, var6 + 15)) {
                           (var3 == null ? (var3 = new ArrayList()) : var3).add(var16);
                        }
                     }
                  }
               }
            } else {
               for (int var12 = var1 - 8; var12 <= var1 + 8; var12++) {
                  for (int var13 = var2 - 8; var13 <= var2 + 8; var13++) {
                     Object var14 = this.mnlbktnrkK(var8, var12, var13, true);
                     var4 &= var14 != null;
                     if (var14 instanceof CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var15 && var15.start.getBoundingBox().intersects(var5, var6, var5 + 15, var6 + 15)) {
                        (var3 == null ? (var3 = new ArrayList()) : var3).add(var15);
                     }
                  }
               }
            }
         }

         return var3 == null
            ? (var4 ? fkODEAqYSO : new CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn(List.of(), false))
            : new CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn(List.copyOf(var3), var4);
      }

      public void prefetchUnderground(int var1, int var2, int var3, int var4) {
         for (CSguGGThgt.NydeXzWbJn var6 : this.underSets) {
            StructurePlacement var7 = ((StructureSet)var6.fUxbAFwnXj.value()).placement();
            if (var7 instanceof RandomSpreadStructurePlacement var8) {
               int var14 = Math.max(1, var8.spacing());

               for (int var15 = Math.floorDiv(var1 - 8, var14); var15 <= Math.floorDiv(var3 + 8, var14); var15++) {
                  for (int var16 = Math.floorDiv(var2 - 8, var14); var16 <= Math.floorDiv(var4 + 8, var14); var16++) {
                     ChunkPos var13 = var8.getPotentialStructureChunk(this.seed, var15 * var14, var16 * var14);
                     if (var13.x() >= var1 - 8 && var13.x() <= var3 + 8 && var13.z() >= var2 - 8 && var13.z() <= var4 + 8) {
                        this.mnlbktnrkK(var6, var13.x(), var13.z(), false);
                     }
                  }
               }
            } else if (var7 instanceof ConcentricRingsStructurePlacement var9) {
               List var10 = this.mLqAYvnteK(var6, var9, var1, var2, false);
               if (var10 != null) {
                  for (ChunkPos var12 : var10) {
                     if (var12.x() >= var1 - 8 && var12.x() <= var3 + 8 && var12.z() >= var2 - 8 && var12.z() <= var4 + 8) {
                        this.mnlbktnrkK(var6, var12.x(), var12.z(), false);
                     }
                  }
               }
            }
         }
      }

      private Object mnlbktnrkK(CSguGGThgt.NydeXzWbJn var1, int var2, int var3, boolean var4) {
         long var5 = mmXCLbWIRe(var1.index, var2, var3);
         Object var7 = this.underSolved.get(var5);
         if (var7 != null) {
            return var7;
         }

         StructurePlacement var8 = ((StructureSet)var1.fUxbAFwnXj.value()).placement();
         if (!(var8 instanceof ConcentricRingsStructurePlacement)) {
            try {
               if (!var8.isStructureChunk(this.state, var2, var3)) {
                  this.mFIiZwZJXj(var5, fMxMzQDrJH);
                  return fMxMzQDrJH;
               }
            } catch (RuntimeException var12) {
               this.mYxAdcGRgN(var8.getClass().getSimpleName(), var12);
               this.mFIiZwZJXj(var5, fMxMzQDrJH);
               return fMxMzQDrJH;
            }
         }

         ExecutorService var9 = this.underBackground;
         if (var9 != null && !fWnsSQzOMH.get()) {
            if (var4) {
               ftenWzfVZE.set(true);
               fLHlgdQCfC.get().add(var5);
            }

            if (this.underPending.add(var5)) {
               try {
                  var9.execute(() -> this.mumfTXIwzV(var1, var2, var3, var5));
               } catch (RejectedExecutionException var11) {
                  this.underPending.remove(var5);
               }
            }

            return null;
         } else {
            if (!var4) {
               return null;
            }

            Object var10 = this.mISTdDnLWG(this.samplers == null ? null : this.samplers.get(), var1, var2, var3);
            this.mFIiZwZJXj(var5, var10);
            return var10;
         }
      }

      private void mFIiZwZJXj(long var1, Object var3) {
         if (this.underSolved.size() >= 1048576) {
            this.underSolved.values().removeIf(var0 -> var0 == fMxMzQDrJH);
         }

         this.underSolved.put(var1, var3);
      }

      private void mumfTXIwzV(CSguGGThgt.NydeXzWbJn var1, int var2, int var3, long var4) {
         try {
            this.keptReady.await();
            if (this.mENdNjiruX(var2, var3)) {
               this.leftBehind.incrementAndGet();
               return;
            }

            HeapGate.await();
            if (!this.underSolved.containsKey(var4)) {
               long var6 = System.nanoTime();
               Object var8 = this.mISTdDnLWG(this.samplers.get(), var1, var2, var3);
               this.underNanos.addAndGet(System.nanoTime() - var6);
               this.backgroundBySet
                  .merge(var1.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?"), System.nanoTime() - var6, Long::sum);
               this.underAsked.incrementAndGet();
               this.mFIiZwZJXj(var4, var8);
               if (var8 instanceof CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var9) {
                  this.underFound.incrementAndGet();
                  BoundingBox var10 = var9.start.getBoundingBox();
                  this.mhudZHFGZG(new int[]{var10.minX() - 60, var10.minZ() - 60, var10.maxX() + 60, var10.maxZ() + 60, 0});
               }

               return;
            }
         } catch (InterruptedException var15) {
            Thread.currentThread().interrupt();
            return;
         } catch (RuntimeException | LinkageError var16) {
            this.mYxAdcGRgN("an underground structure set", var16 instanceof RuntimeException var7 ? var7 : new RuntimeException(var16));
            return;
         } finally {
            this.underPending.remove(var4);
         }
      }

      private void mhudZHFGZG(int[] var1) {
         Consumer var2 = this.undergroundLaidOut;
         if (var2 != null) {
            var2.accept(var1);
         }

         Consumer var3 = this.laidOut;
         if (var3 != null) {
            var3.accept(var1);
         }
      }

      private Object mISTdDnLWG(CsHtdNXnNq var1, CSguGGThgt.NydeXzWbJn var2, int var3, int var4) {
         ChunkPos var5 = new ChunkPos(var3, var4);
         StructurePlacement var6 = ((StructureSet)var2.fUxbAFwnXj.value()).placement();

         try {
            if (!var6.isStructureChunk(this.state, var3, var4)) {
               return fMxMzQDrJH;
            }
         } catch (RuntimeException var23) {
            this.mYxAdcGRgN(var6.getClass().getSimpleName(), var23);
            return fMxMzQDrJH;
         }

         Sampler var8 = this.exactClimate(var1);
         if (var8 != null) {
            CEqftLYeqU.FAST.set(var8);
         }

         boolean var9 = var1 != null && CMAbmpcerI.wraps(this.layoutGenerator);
         if (var9) {
            CMAbmpcerI.SAMPLER.set(var1);
         }

         StructureStart var7;
         try {
            var7 = this.mTWrDnTNKv(var2, var5);
         } catch (RuntimeException var21) {
            this.mYxAdcGRgN(var2.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("a structure set"), var21);
            return fMxMzQDrJH;
         } finally {
            if (var8 != null) {
               CEqftLYeqU.FAST.remove();
            }

            if (var9) {
               CMAbmpcerI.SAMPLER.remove();
            }
         }

         if (fYUpSOgQEt) {
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0050 {} {} {} {}",
                  new Object[]{
                     var2.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("?"),
                     var3,
                     var4,
                     var7 == null
                        ? "no start"
                        : (
                           var7.getPieces().isEmpty()
                              ? "empty start"
                              : var7.getPieces().size()
                                 + " pieces "
                                 + var7.getBoundingBox()
                                 + (this.mrcHIjtLfs().get(var7.getStructure()) == null ? " NOT IN STEP ORDER" : "")
                        )
                  }
               );
         }

         if (var7 != null && !var7.getPieces().isEmpty()) {
            int[] var10 = this.mrcHIjtLfs().get(var7.getStructure());
            if (var10 == null) {
               return fMxMzQDrJH;
            }

            List var11 = var7.getPieces();
            CompoundTag[] var12 = new CompoundTag[var11.size()];
            StructurePieceSerializationContext var13 = this.moKXsOcFDZ();

            for (int var14 = 0; var14 < var12.length; var14++) {
               try {
                  var12[var14] = ((StructurePiece)var11.get(var14)).createTag(var13);
               } catch (RuntimeException var20) {
                  var12[var14] = null;
               }
            }

            return new CSguGGThgt.NRdwrsPYnI.NuNePLYGqL(var7, var12, var10[0], var10[1]);
         } else {
            return fMxMzQDrJH;
         }
      }

      private Map<Structure, int[]> mrcHIjtLfs() {
         Map var1 = this.stepOrder;
         if (var1 == null) {
            IdentityHashMap var2 = new IdentityHashMap();
            int[] var3 = new int[64];
            this.access.lookupOrThrow(Registries.STRUCTURE).stream().forEach(var2x -> {
               int var3x = var2x.step().ordinal();
               var2.put(var2x, new int[]{var3x, (int)(var3[var3x]++)});
            });
            var1 = var2;
            this.stepOrder = var2;
         }

         return var1;
      }

      private StructurePieceSerializationContext moKXsOcFDZ() {
         if (this.pieceContext == null) {
            this.pieceContext = new StructurePieceSerializationContext(
               this.height instanceof ServerLevel var1 ? var1.getServer().getResourceManager() : null, this.access, this.templates
            );
         }

         return this.pieceContext;
      }

      public List<CSguGGThgt.NRdwrsPYnI.NSzgffqoLK> piecesIn(CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var1, BoundingBox var2, long var3) {
         List var5 = var1.start.getPieces();
         ArrayList var6 = new ArrayList();

         for (int var7 = 0; var7 < var5.size(); var7++) {
            StructurePiece var8 = (StructurePiece)var5.get(var7);
            if (var8.getBoundingBox().intersects(var2)) {
               StructurePiece var9 = null;
               CompoundTag var10;
               synchronized (var1) {
                  var10 = var1.fCGxShidbi[var7] != Long.MIN_VALUE && var1.fCGxShidbi[var7] != var3 ? var1.fWbNpbelsA[var7] : var1.fThFLNMlvC[var7];
               }

               if (var10 != null) {
                  try {
                     StructurePieceType var11 = (StructurePieceType)BuiltInRegistries.STRUCTURE_PIECE.getValue(Identifier.parse(var10.getStringOr("id", "")));
                     var9 = var11 == null ? null : var11.load(this.moKXsOcFDZ(), var10);
                  } catch (RuntimeException var13) {
                     var9 = null;
                  }
               }

               var6.add(new CSguGGThgt.NRdwrsPYnI.NSzgffqoLK(var7, var9 != null ? var9 : var8, var9 != null));
            }
         }

         return var6;
      }

      public void placed(CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var1, CSguGGThgt.NRdwrsPYnI.NSzgffqoLK var2, long var3) {
         if (var2.loaded()) {
            synchronized (var1) {
               if (var1.fCGxShidbi[var2.index()] != Long.MIN_VALUE) {
                  return;
               }
            }

            CompoundTag var5;
            try {
               var5 = var2.piece().createTag(this.moKXsOcFDZ());
            } catch (RuntimeException var9) {
               return;
            }

            if (!var5.equals(var1.fThFLNMlvC[var2.index()])) {
               synchronized (var1) {
                  if (var1.fCGxShidbi[var2.index()] == Long.MIN_VALUE) {
                     var1.fCGxShidbi[var2.index()] = var3;
                     var1.fWbNpbelsA[var2.index()] = var5;
                  }
               }
            }
         }
      }

      private List<ChunkPos> mLqAYvnteK(CSguGGThgt.NydeXzWbJn var1, ConcentricRingsStructurePlacement var2, int var3, int var4, boolean var5) {
         List var6 = this.ringPositions.get(var1.index);
         if (var6 != null) {
            return var6;
         }

         ExecutorService var7 = this.background;
         if (var5 || var7 != null && !fWnsSQzOMH.get()) {
            if (var7 != null && !fWnsSQzOMH.get()) {
               synchronized (this.askedWithoutRings) {
                  this.askedWithoutRings[0] = Math.min(this.askedWithoutRings[0], var3);
                  this.askedWithoutRings[1] = Math.min(this.askedWithoutRings[1], var4);
                  this.askedWithoutRings[2] = Math.max(this.askedWithoutRings[2], var3);
                  this.askedWithoutRings[3] = Math.max(this.askedWithoutRings[3], var4);
               }

               if (var5) {
                  ftenWzfVZE.set(true);
                  fLHlgdQCfC.get().add(mdUstcJIIc(var1.index));
               }

               if (this.ringsPending.add(var1.index)) {
                  try {
                     var7.execute(
                        () -> {
                           try {
                              long var3x = System.nanoTime();
                              List var5x = List.copyOf(this.state.getRingPositionsFor(var2));
                              this.ringPositions.put(var1.index, var5x);
                              SeedGenCore.LOGGER
                                 .info(
                                    "SGVK D0051 {} {} {}",
                                    new Object[]{
                                       var5x.size(),
                                       var1.fUxbAFwnXj.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("?"),
                                       (System.nanoTime() - var3x) / 1000000L
                                    }
                                 );
                              int[] var6x;
                              synchronized (this.askedWithoutRings) {
                                 var6x = (int[])this.askedWithoutRings.clone();
                              }

                              for (ChunkPos var8x : var5x) {
                                 if (var8x.x() >= var6x[0] - 8 && var8x.x() <= var6x[2] + 8 && var8x.z() >= var6x[1] - 8 && var8x.z() <= var6x[3] + 8) {
                                    this.mhudZHFGZG(
                                       new int[]{(var8x.x() - 8 << 4) - 60, (var8x.z() - 8 << 4) - 60, (var8x.x() + 9 << 4) + 60, (var8x.z() + 9 << 4) + 60, 0}
                                    );
                                 }
                              }
                           } catch (RuntimeException | LinkageError var14) {
                              this.mYxAdcGRgN(
                                 "the ring positions of an underground set", var14 instanceof RuntimeException var4x ? var4x : new RuntimeException(var14)
                              );
                           } finally {
                              this.ringsPending.remove(var1.index);
                           }
                        }
                     );
                  } catch (RejectedExecutionException var10) {
                     this.ringsPending.remove(var1.index);
                  }
               }

               return null;
            } else {
               List var8 = List.copyOf(this.state.getRingPositionsFor(var2));
               this.ringPositions.put(var1.index, var8);
               return var8;
            }
         } else {
            return null;
         }
      }

      private static long mdUstcJIIc(int var0) {
         return mmXCLbWIRe(var0, 134217727, 134217727);
      }

      private boolean mckabfTguE(long var1) {
         for (CSguGGThgt.NydeXzWbJn var4 : this.underSets) {
            if (var1 == mdUstcJIIc(var4.index)) {
               return this.ringPositions.containsKey(var4.index);
            }
         }

         return false;
      }

      public record NSzgffqoLK(int index, StructurePiece piece, boolean loaded) {
      }

      public record NbnmzpozGR(List<BlockPos> positions, List<BlockState> states) {
      }

      public record NpxzXYZAsn(List<CSguGGThgt.NRdwrsPYnI.NuNePLYGqL> starts, boolean complete) {
      }

      public static final class NuNePLYGqL {
         final StructureStart start;
         final CompoundTag[] fThFLNMlvC;
         final CompoundTag[] fWbNpbelsA;
         final long[] fCGxShidbi;
         final int fNXKuJXNhL;
         final int index;

         NuNePLYGqL(StructureStart var1, CompoundTag[] var2, int var3, int var4) {
            this.start = var1;
            this.fThFLNMlvC = var2;
            this.fWbNpbelsA = new CompoundTag[var2.length];
            this.fCGxShidbi = new long[var2.length];
            Arrays.fill(this.fCGxShidbi, Long.MIN_VALUE);
            this.fNXKuJXNhL = var3;
            this.index = var4;
         }

         public StructureStart start() {
            return this.start;
         }

         public int msIJOJFlYt() {
            return this.fNXKuJXNhL;
         }

         public int index() {
            return this.index;
         }

         boolean madiHBDbiP(int var1, int var2, int var3) {
            BoundingBox var4 = this.start.getBoundingBox();
            return var4.maxX() + 60 >= var1 && var4.minX() - 60 <= var1 + var3 && var4.maxZ() + 60 >= var2 && var4.minZ() - 60 <= var2 + var3;
         }
      }
   }

   record NWJUigZyzO(Identifier location, Rotation rotation, Identifier processors) {
   }

   public record NtspmvvbTh(
      CmcpKDhWuF capture, int x, int y, int z, boolean followsGround, int minX, int maxX, int minZ, int maxZ, boolean fromTemplate, Object source
   ) {
      boolean covers(int var1, int var2) {
         return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
      }

      boolean reaches(int var1, int var2, int var3) {
         return this.maxX >= var1 && this.minX <= var1 + var3 && this.maxZ >= var2 && this.minZ <= var2 + var3;
      }
   }

   private static final class NydeXzWbJn {
      final int index;
      final Holder<StructureSet> fUxbAFwnXj;
      final boolean vanilla;
      volatile int fIWvBhkpUF = 80;

      NydeXzWbJn(int var1, Holder<StructureSet> var2) {
         this.index = var1;
         this.fUxbAFwnXj = var2;
         this.vanilla = ((StructureSet)var2.value())
            .structures()
            .stream()
            .allMatch(var0 -> var0.structure().unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false));
      }
   }
}
