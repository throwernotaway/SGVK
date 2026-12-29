package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.HeapPressure;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.EndFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.EndPodiumFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.ticks.ProtoChunkTicks;
import org.jspecify.annotations.Nullable;

public final class CnCVulQCBb {
   public static final boolean ENABLED = !"false".equals(System.getProperty("seedgen.exactchunks"));
   public static volatile CnCVulQCBb last;
   private static final Set<Types> ferAcUcTXo = EnumSet.of(
      Types.WORLD_SURFACE_WG, Types.OCEAN_FLOOR_WG, Types.WORLD_SURFACE, Types.OCEAN_FLOOR, Types.MOTION_BLOCKING, Types.MOTION_BLOCKING_NO_LEAVES
   );
   private static final int[][] feWMisjBCl = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}};
   private static final int[][] fhbqaomoVr = new int[][]{{-1, -1}, {0, -1}, {1, -1}, {-1, 0}, {0, 0}, {1, 0}, {-1, 1}, {0, 1}, {1, 1}};
   private final CnYqTtyctg.NIENYyMsQF world;
   private final long seed;
   private final int minY;
   private final int height;
   private final List<StepFeatureData> perStep;
   private final CUYnAqPJML carvers;
   private final LevelHeightAccessor heights;
   private final PalettedContainerFactory containers;
   private static final int fpeATDwjIR = Integer.getInteger("seedgen.exactchunkcache", 640);
   private static final int fPYmBPVAEd = Integer.getInteger(
      "seedgen.exactchunkcache", (int)Math.max(640L, Math.min(4096L, Runtime.getRuntime().maxMemory() / 1048576L))
   );
   private static final int fgVJCTRjly = Integer.getInteger("seedgen.exactlights", 256);
   private final CnCVulQCBb.NkxEqMInAS<ProtoChunk> grounds = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR);
   private final CnCVulQCBb.NkxEqMInAS<Set<Holder<Biome>>> biomes = new CnCVulQCBb.NkxEqMInAS<>(4096);
   private final CnCVulQCBb.NkxEqMInAS<CnYqTtyctg.NqMSAOpRZx> alone = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR);
   private final CnCVulQCBb.NkxEqMInAS<CnYqTtyctg.NqMSAOpRZx> finals = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR);
   private final CnCVulQCBb.NkxEqMInAS<CnYqTtyctg.NqMSAOpRZx> inOrder = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR);
   private static final int fIOHYzUwlx = Integer.getInteger("seedgen.orderdepth", 8);
   private final CnCVulQCBb.NkxEqMInAS<CnYqTtyctg.NqMSAOpRZx> inOrderCut = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR);
   private final ResourceKey<Level> dimension;
   private final CnCVulQCBb.NkxEqMInAS<Int2ObjectOpenHashMap<BlockState>> decorated = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR / 2);
   private final AtomicLong blocksGrown = new AtomicLong();
   private final ThreadLocal<BlockState[]> columns;
   private final AtomicLong chunksBuilt = new AtomicLong();
   static final boolean EXACT_HEIGHTS = !"false".equals(System.getProperty("seedgen.exactheights"));
   private static final boolean fyyqBsUzdO = Boolean.getBoolean("seedgen.countchunks");
   private final Set<Long> groundsSeen = ConcurrentHashMap.newKeySet();
   private final Set<Long> runsSeen = ConcurrentHashMap.newKeySet();
   private final AtomicLong groundNanos = new AtomicLong();
   private final AtomicLong runNanos = new AtomicLong();
   private final AtomicLong runs = new AtomicLong();
   private final Object serverLevel;
   private final AtomicLong groundsFromServer = new AtomicLong();
   boolean underground;
   private int[] patchHeights;
   private CnCVulQCBb.NCOAFSePgb chunkGround;
   private static final boolean fjDNuquWUI = !"false".equals(System.getProperty("seedgen.exactair"));
   private boolean keepAir;
   private CSguGGThgt.NRdwrsPYnI structures;
   private final AtomicLong epoch = new AtomicLong();
   private final ArrayDeque<long[]> forgotten = new ArrayDeque<>();
   private final AtomicLong structuresPlaced = new AtomicLong();
   private final AtomicLong forgotChunks = new AtomicLong();
   private final AtomicLong forgotGrounds = new AtomicLong();
   private final AtomicLong startsNanos = new AtomicLong();
   private final AtomicLong placeNanos = new AtomicLong();
   private final Set<String> structureFailures = ConcurrentHashMap.newKeySet();
   private final ThreadLocal<Object[]> lastColumnChunk = ThreadLocal.withInitial(() -> new Object[]{Long.MIN_VALUE, -1L, null, null});
   public static final boolean LIGHT = !"false".equals(System.getProperty("seedgen.exactlight"));
   private static final int fPFfAkBiEF = Integer.getInteger("seedgen.lightmargin", 15);
   private static final boolean fdkymlhSip = !"false".equals(System.getProperty("seedgen.lightaround"));
   private final CnCVulQCBb.NkxEqMInAS<byte[]> lights = new CnCVulQCBb.NkxEqMInAS<>(fgVJCTRjly);
   private final CnCVulQCBb.NkxEqMInAS<byte[]> rings = new CnCVulQCBb.NkxEqMInAS<>(fgVJCTRjly);
   boolean sky;
   boolean underOnly;
   private final CnCVulQCBb.NkxEqMInAS<byte[]> opacities = new CnCVulQCBb.NkxEqMInAS<>(fpeATDwjIR / 2);
   private final AtomicLong lightNanos = new AtomicLong();
   private final AtomicLong lightGatherNanos = new AtomicLong();
   private final AtomicLong lightsMade = new AtomicLong();
   private final ThreadLocal<CnCVulQCBb.NGEmFhmZdm> lightGrids = ThreadLocal.withInitial(CnCVulQCBb.NGEmFhmZdm::new);
   private static final int fnCwyDjOwy = Integer.getInteger("seedgen.lightgroup", 2);
   public static final boolean FAR_LIGHT = !"false".equals(System.getProperty("seedgen.farlight"));
   static final boolean FAR_LIGHTS = !"false".equals(System.getProperty("seedgen.farlights"));
   private final ThreadLocal<CnCVulQCBb.NjoENHVqyR> farLights = ThreadLocal.withInitial(CnCVulQCBb.NjoENHVqyR::new);
   private final AtomicLong farLightNanos = new AtomicLong();
   private final AtomicLong farLightsMade = new AtomicLong();
   private static final CnCVulQCBb.Learned fdwlquSFeN = new CnCVulQCBb.Learned(CgGrhlUSTc.NONE, List.of(), new int[0], new int[0], "nothing");
   private static final int fAIWgKBXpx = Integer.getInteger("seedgen.learnpatches", 3);
   private static final int fpJlQsTycP = 6;
   private static final int flHKJFVhQo = 48;
   private final ConcurrentHashMap<Object, FutureTask<CnCVulQCBb.Learned>> learning = new ConcurrentHashMap<>();
   private final AtomicLong learnNanos = new AtomicLong();
   private final CnCVulQCBb.NkxEqMInAS<Holder<Biome>> chunkBiomes = new CnCVulQCBb.NkxEqMInAS<>(65536);
   private final CnCVulQCBb.NkxEqMInAS<CnYqTtyctg.NqMSAOpRZx> freeRuns = new CnCVulQCBb.NkxEqMInAS<>(65536);
   private final CnCVulQCBb.NkxEqMInAS<Int2ObjectOpenHashMap<BlockState>> freeDecorated = new CnCVulQCBb.NkxEqMInAS<>(65536);
   public static final int FREE_STRIDE = Integer.getInteger("seedgen.freestride", 16);
   private static final CnYqTtyctg.NqMSAOpRZx fNpMqmRfXn = new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of());
   private static final Int2ObjectOpenHashMap<BlockState> fGPolTxMdz = new Int2ObjectOpenHashMap();
   private final AtomicLong farColumns = new AtomicLong();
   private final AtomicLong farColumnNanos = new AtomicLong();
   private final AtomicLong freeRunCount = new AtomicLong();
   private final AtomicLong decorateNanos = new AtomicLong();
   private static final boolean fxRMcfSEfO = Boolean.getBoolean("seedgen.learnfresh");
   private static final boolean fpKjVEgsKa = !"false".equals(System.getProperty("seedgen.fargroundcache"));
   private final CnCVulQCBb.NdeZvuenFO<CnCVulQCBb.NvmDbRmjRM> farGrounds = new CnCVulQCBb.NdeZvuenFO<>(
      16, Integer.getInteger("seedgen.fargrounds", 131072) / 16
   );
   private final AtomicLong farGroundHits = new AtomicLong();
   private static final int fIjtnvbixh = Integer.getInteger("seedgen.keptfartiles", 256);
   private final LinkedHashMap<CnCVulQCBb.NSYNlJZebd, CnCVulQCBb.NvmDbRmjRM[]> keptTiles = new LinkedHashMap<CnCVulQCBb.NSYNlJZebd, CnCVulQCBb.NvmDbRmjRM[]>(
      64, 0.75F, true
   ) {
      @Override
      protected boolean removeEldestEntry(Entry<CnCVulQCBb.NSYNlJZebd, CnCVulQCBb.NvmDbRmjRM[]> var1) {
         return this.size() > CnCVulQCBb.fIjtnvbixh;
      }
   };
   private final ThreadLocal<CnCVulQCBb.NVNkrdbwiY> tileGrounds = ThreadLocal.withInitial(CnCVulQCBb.NVNkrdbwiY::new);
   private final AtomicLong keptTileHits = new AtomicLong();
   private static final boolean fzTgbVMmCb = Boolean.getBoolean("seedgen.countdistinct");
   static final Set<Long> DISTINCT = ConcurrentHashMap.newKeySet();
   private final ThreadLocal<CVrFKJqXKS> runZooms = ThreadLocal.withInitial(
      () -> new CVrFKJqXKS(this.chunkGround.cursor(), BiomeManager.obfuscateSeed(this.seed), true)
   );
   private boolean podium;
   private volatile CnYqTtyctg.NqMSAOpRZx podiumBlocks;
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> makingGrounds = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> makingAlone = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> makingFinals = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> makingDecorated = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> makingInOrder = new ConcurrentHashMap<>();
   private static final boolean fSwKDnGpiR = !"false".equals(System.getProperty("seedgen.exactonce"));
   private final AtomicLong waitedFor = new AtomicLong();

   private CnCVulQCBb(CnYqTtyctg.NIENYyMsQF var1, List<StepFeatureData> var2, CUYnAqPJML var3) {
      this.world = var1;
      this.seed = var1.seed();
      this.minY = var1.minY();
      this.height = var1.height();
      this.perStep = var2;
      this.carvers = var3;
      this.heights = (LevelHeightAccessor)(var1.level() != null ? var1.level() : LevelHeightAccessor.create(var1.minY(), var1.height()));
      this.containers = PalettedContainerFactory.create(var1.registries());
      this.columns = ThreadLocal.withInitial(() -> new BlockState[this.height]);
      this.dimension = var1.any() != null ? var1.any().dimension() : (var1.level() != null ? var1.level().dimension() : null);
      this.serverLevel = var1.level();
      CAzPdnupkt.register(this.serverLevel);
   }

   private boolean mlmxsdqiXA(int var1, int var2) {
      return CsjTOKJYhP.mcconJpJnH(this.dimension, var1, var2);
   }

   public static CnCVulQCBb overworld(CnYqTtyctg.NIENYyMsQF var0, CnCVulQCBb.NCOAFSePgb var1) {
      if (var0 != null && var0.registries() != null && var0.randomState() != null) {
         List var2 = CNhGsBuggU.featuresPerStep(var0.generator());
         if (var2 == null) {
            return null;
         }

         CnCVulQCBb var3 = new CnCVulQCBb(var0, var2, null);
         var3.chunkGround = var1;
         var3.sky = true;
         var3.keepAir = fjDNuquWUI;
         var3.mQoVYwWwHn(fPYmBPVAEd);
         last = var3;
         return var3;
      } else {
         return null;
      }
   }

   private void mQoVYwWwHn(int var1) {
      WeakReference var2 = new WeakReference<>(this);
      Runnable[] var3 = new Runnable[1];
      var3[0] = () -> {
         CnCVulQCBb var3x = (CnCVulQCBb)var2.get();
         if (var3x == null) {
            HeapPressure.forget(var3[0]);
         } else {
            var3x.mxlciiVlqn(var1);
         }
      };
      HeapPressure.listen(var3[0]);
      this.mxlciiVlqn(var1);
   }

   private void mxlciiVlqn(int var1) {
      int var2 = HeapPressure.tight() ? Math.max(Math.min(var1, fpeATDwjIR), var1 / 2) : var1;
      this.grounds.mRUbdTtDsM(var2);
      this.alone.mRUbdTtDsM(var2);
      this.finals.mRUbdTtDsM(var2);
      this.inOrder.mRUbdTtDsM(var2);
      this.decorated.mRUbdTtDsM(var2 / 2);
   }

   public static CnCVulQCBb of(CnYqTtyctg.NIENYyMsQF var0) {
      if (ENABLED && var0 != null && var0.registries() != null && var0.randomState() != null) {
         List var1 = CNhGsBuggU.featuresPerStep(var0.generator());
         return var1 == null ? null : (last = new CnCVulQCBb(var0, var1, CUYnAqPJML.mDhsMOtWKI(var0)));
      } else {
         return null;
      }
   }

   public boolean placesSurfaceStructures() {
      return this.structures != null && CSguGGThgt.EXACT_SURFACE;
   }

   public void undergroundFrom(CSguGGThgt.NRdwrsPYnI var1) {
      if (var1 != null && var1.hasUnderground() && this.chunkGround != null) {
         this.structures = var1;
         var1.onUndergroundLaidOut(this::forget);
      }
   }

   public void structuresFrom(CSguGGThgt.NRdwrsPYnI var1) {
      if (var1 != null && var1.hasUnderground()) {
         this.structures = var1;
         var1.onUndergroundLaidOut(this::forget);
      }
   }

   public void prefetchStructures(int var1, int var2, int var3) {
      if (this.structures != null) {
         this.structures.prefetchUnderground((var1 >> 4) - 4, (var2 >> 4) - 4, (var1 + var3 - 1 >> 4) + 4, (var2 + var3 - 1 >> 4) + 4);
      }
   }

   void forget(int[] var1) {
      int var2 = var1[0] >> 4;
      int var3 = var1[1] >> 4;
      int var4 = var1[2] >> 4;
      int var5 = var1[3] >> 4;
      synchronized (this.forgotten) {
         this.forgotten.addLast(new long[]{this.epoch.incrementAndGet(), var2, var3, var4, var5});

         while (this.forgotten.size() > 1024) {
            this.forgotten.removeFirst();
         }
      }

      this.forgotChunks.addAndGet((long)(var4 - var2 + 1) * (var5 - var3 + 1));

      for (int var14 = var2; var14 <= var4; var14++) {
         for (int var7 = var3; var7 <= var5; var7++) {
            long var8 = mfnvLyEIRN(var14, var7);
            if (this.grounds.mFYeRtssZX(var8)) {
               this.forgotGrounds.incrementAndGet();
            }

            this.alone.mFYeRtssZX(var8);
            this.finals.mFYeRtssZX(var8);
            this.decorated.mFYeRtssZX(var8);
            this.lights.mFYeRtssZX(var8);
            this.rings.mFYeRtssZX(var8);
            this.opacities.mFYeRtssZX(var8);
         }
      }

      if (this.inOrder.mqVQkOvBSa() > 0 || this.inOrderCut.mqVQkOvBSa() > 0) {
         int var15 = CsjTOKJYhP.fsSUweTOuI + 1;

         for (int var16 = var2 - var15; var16 <= var4 + var15; var16++) {
            for (int var17 = var3 - var15; var17 <= var5 + var15; var17++) {
               long var9 = mfnvLyEIRN(var16, var17);
               this.inOrder.mFYeRtssZX(var9);

               for (long var11 = 1L; var11 < 8L; var11++) {
                  this.inOrderCut.mFYeRtssZX(var9 ^ var11 << 60);
               }

               this.decorated.mFYeRtssZX(var9);
               this.lights.mFYeRtssZX(var9);
               this.rings.mFYeRtssZX(var9);
            }
         }
      }
   }

   private boolean mGSjolNBfH(long var1, int var3, int var4) {
      return this.mejxsKRSdH(var1, var3, var4, 0);
   }

   private boolean mejxsKRSdH(long var1, int var3, int var4, int var5) {
      if (this.epoch.get() == var1) {
         return false;
      }

      synchronized (this.forgotten) {
         if (!this.forgotten.isEmpty() && this.forgotten.peekFirst()[0] <= var1 + 1L) {
            for (long[] var8 : this.forgotten) {
               if (var8[0] > var1 && var3 >= var8[1] - var5 && var3 <= var8[3] + var5 && var4 >= var8[2] - var5 && var4 <= var8[4] + var5) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   private Beardifier mvBZonJdxp(CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var6 : var1.starts()) {
         if (var6.start().getStructure().terrainAdaptation() != TerrainAdjustment.NONE) {
            var4.add(var6.start());
         }
      }

      if (var4.isEmpty()) {
         return null;
      }

      Beardifier var7 = Beardifier.forStructuresInChunk(mYaiaVZPrG(var4), new ChunkPos(var2, var3));
      return var7 == Beardifier.EMPTY ? null : var7;
   }

   private static StructureManager mYaiaVZPrG(final List<StructureStart> var0) {
      return new StructureManager(null, null, null) {
         public List<StructureStart> startsForStructure(int var1, int var2, Predicate<Structure> var3) {
            ArrayList var4 = new ArrayList();

            for (StructureStart var6 : var0) {
               if (var3.test(var6.getStructure())) {
                  var4.add(var6);
               }
            }

            return var4;
         }

         public List<StructureStart> startsForStructure(int var1, int var2, Structure var3) {
            return this.startsForStructure(var1, var2, var1x -> var1x == var3);
         }

         public boolean shouldGenerateStructures() {
            return true;
         }
      };
   }

   private CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn mcepCAEman(int var1, int var2) {
      long var3 = System.nanoTime();
      CSguGGThgt.NRdwrsPYnI.NpxzXYZAsn var5 = this.structures.undergroundStarts(var1, var2);
      this.startsNanos.addAndGet(System.nanoTime() - var3);
      return var5;
   }

   private CnYqTtyctg.NGqtjHCoxj mzkfjvCuex(List<CSguGGThgt.NRdwrsPYnI.NuNePLYGqL> var1, final int var2, final int var3) {
      final ArrayList var4 = new ArrayList(var1);
      var4.sort(Comparator.comparingInt(CSguGGThgt.NRdwrsPYnI.NuNePLYGqL::msIJOJFlYt).thenComparingInt(CSguGGThgt.NRdwrsPYnI.NuNePLYGqL::index));
      final BoundingBox var5 = new BoundingBox(var2 << 4, this.minY + 1, var3 << 4, (var2 << 4) + 15, this.minY + this.height - 1, (var3 << 4) + 15);
      final ChunkPos var6 = new ChunkPos(var2, var3);
      final int var7 = Math.max(Decoration.values().length, this.perStep.size());
      final StructureManager var8 = mYaiaVZPrG(var4.stream().map(CSguGGThgt.NRdwrsPYnI.NuNePLYGqL::start).toList());
      final CSguGGThgt.NRdwrsPYnI var9 = this.structures;
      return new CnYqTtyctg.NGqtjHCoxj() {
         @Override
         public int steps() {
            return var7;
         }

         @Override
         public void place(WorldGenLevel var1, WorldgenRandom var2x, long var3x, int var5x) {
            int var6x = -1;

            for (CSguGGThgt.NRdwrsPYnI.NuNePLYGqL var8x : var4) {
               if (var8x.msIJOJFlYt() == var5x) {
                  if (var8x.index() != var6x) {
                     var2x.setFeatureSeed(var3x, var8x.index(), var5x);
                     var6x = var8x.index();
                  }

                  StructureStart var9x = var8x.start();
                  BoundingBox var10 = ((StructurePiece)var9x.getPieces().get(0)).getBoundingBox();
                  BlockPos var11 = var10.getCenter();
                  BlockPos var12 = new BlockPos(var11.getX(), var10.minY(), var11.getZ());
                  long var13 = System.nanoTime();

                  try {
                     long var15 = CnCVulQCBb.mfnvLyEIRN(var2, var3);

                     for (CSguGGThgt.NRdwrsPYnI.NSzgffqoLK var18 : var9.piecesIn(var8x, var5, var15)) {
                        var18.piece().postProcess(var1, var8, CnCVulQCBb.this.world.generator(), var2x, var5, var6, var12);
                        var9.placed(var8x, var18, var15);
                     }

                     var9x.getStructure().afterPlace(var1, var8, CnCVulQCBb.this.world.generator(), var2x, var5, var6, new PiecesContainer(var9x.getPieces()));
                     CnCVulQCBb.this.structuresPlaced.incrementAndGet();
                  } catch (StackOverflowError | LinkageError | RuntimeException var19) {
                     String var16 = var9x.getStructure().type().toString();
                     if (CnCVulQCBb.this.structureFailures.size() < 8 && CnCVulQCBb.this.structureFailures.add(var16)) {
                        SeedGenCore.LOGGER.info("SGVK D0029 {} {}", var16, var19.toString());
                     }
                  }

                  CnCVulQCBb.this.placeNanos.addAndGet(System.nanoTime() - var13);
               }
            }
         }
      };
   }

   public int minY() {
      return this.minY;
   }

   public int height() {
      return this.height;
   }

   public String summary() {
      long var1 = Math.max(1L, this.chunksBuilt.get());
      long var3 = Math.max(1L, this.runs.get());
      return String.format(
            Locale.ROOT,
            "exact chunks: %d grounds (%.1f ms each) + %d from the server (it copied %d, %d let go untaken), %d runs (%.1f ms, %d blocks each)",
            this.chunksBuilt.get(),
            this.groundNanos.get() / 1000000.0 / var1,
            this.groundsFromServer.get(),
            CAzPdnupkt.COPIED.get(),
            CAzPdnupkt.DROPPED.get(),
            this.runs.get(),
            this.runNanos.get() / 1000000.0 / var3,
            this.blocksGrown.get() / var3
         )
         + " [grounds "
         + this.grounds.stats()
         + ", alone "
         + this.alone.stats()
         + ", finals "
         + this.finals.stats()
         + ", in order "
         + this.inOrder.stats()
         + ", decorated "
         + this.decorated.stats()
         + ", lights "
         + this.lights.stats()
         + ", waited for another worker "
         + this.waitedFor.get()
         + ", kept "
         + this.grounds.frvGYctLjJ
         + (HeapPressure.tight() ? " (heap tight)" : "")
         + "]"
         + (
            this.structures != null
               ? String.format(
                  Locale.ROOT,
                  ", underground structures placed in %d chunk runs (%.0f ms), starts asked %.0f ms, %d laid out over made chunks (%d chunks forgotten, %d grounds made again)",
                  this.structuresPlaced.get(),
                  this.placeNanos.get() / 1000000.0,
                  this.startsNanos.get() / 1000000.0,
                  this.epoch.get(),
                  this.forgotChunks.get(),
                  this.forgotGrounds.get()
               )
               : ""
         )
         + String.format(Locale.ROOT, ", the chunks before put back %.0f ms", CnYqTtyctg.UNDER_NANOS.get() / 1000000.0)
         + (fyyqBsUzdO ? String.format(Locale.ROOT, ", %d chunks grounded, %d run", this.groundsSeen.size(), this.runsSeen.size()) : "");
   }

   public void column(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, BlockState[] var5) {
      int var6 = var3 >> 4;
      int var7 = var4 >> 4;
      long var8 = mfnvLyEIRN(var6, var7);
      Object[] var10 = this.lastColumnChunk.get();
      ProtoChunk var11;
      Int2ObjectOpenHashMap var12;
      if ((Long)var10[0] == var8 && (Long)var10[1] == this.epoch.get()) {
         var11 = (ProtoChunk)var10[2];
         var12 = (Int2ObjectOpenHashMap)var10[3];
      } else {
         long var13 = this.epoch.get();
         var11 = this.mNZaqCAsJl(var1, var2, var6, var7);
         var12 = this.mfXugMQgeo(var1, var2, var6, var7);
         var10[0] = var8;
         var10[1] = var13;
         var10[2] = var11;
         var10[3] = var12;
      }

      MutableBlockPos var17 = new MutableBlockPos();
      int var14 = var3 & 15 | (var4 & 15) << 4;

      for (int var15 = 0; var15 < this.height; var15++) {
         BlockState var16 = (BlockState)var12.get(var14 | var15 << 8);
         if (var16 == null) {
            var16 = var11.getBlockState(var17.set(var3, this.minY + var15, var4));
         }

         var5[var15] = var16.isAir() ? null : var16;
      }
   }

   private byte[] mdyIrOeeTU(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      byte[] var7 = this.opacities.get(var5);
      if (var7 != null) {
         return var7;
      }

      ProtoChunk var8 = this.mNZaqCAsJl(var1, var2, var3, var4);
      byte[] var9 = new byte[this.height << 8];

      for (int var10 = 0; var10 < this.height >> 4; var10++) {
         LevelChunkSection var11 = var8.getSection(var10);
         if (!var11.hasOnlyAir()) {
            for (int var12 = 0; var12 < 16; var12++) {
               int var13 = (var10 << 4) + var12 << 8;

               for (int var14 = 0; var14 < 256; var14++) {
                  BlockState var15 = var11.getBlockState(var14 & 15, var12, var14 >> 4);
                  if (!var15.isAir()) {
                     var9[var13 | var14] = (byte)(Math.min(15, var15.getLightDampening()) | Math.min(15, var15.getLightEmission()) << 4);
                  }
               }
            }
         }
      }

      this.opacities.mwJudDFvaR(var5, var9);
      return var9;
   }

   public String lightSummary() {
      long var1 = Math.max(1L, this.lightsMade.get());
      return String.format(
            Locale.ROOT,
            "light: %d chunks, %.2f ms each (%.2f the chunks around)",
            this.lightsMade.get(),
            this.lightNanos.get() / 1000000.0 / var1,
            this.lightGatherNanos.get() / 1000000.0 / var1
         )
         + ", "
         + this.farLightSummary()
         + ", far grounds kept "
         + this.farGroundHits.get()
         + ", from kept tiles "
         + this.keptTileHits.get()
         + (fzTgbVMmCb ? ", far columns at " + DISTINCT.size() + " spots" : "");
   }

   public byte[] lightOf(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      byte[] var7 = this.lights.get(var5);
      if (var7 != null) {
         return var7;
      }

      int var8 = Math.max(1, fnCwyDjOwy);
      int var9 = Math.floorDiv(var3, var8) * var8;
      int var10 = Math.floorDiv(var4, var8) * var8;
      byte[][] var11 = this.miToJIfsrh(var1, var2, var9, var10, var8);
      return var11[(var4 - var10) * var8 + var3 - var9];
   }

   private byte[][] miToJIfsrh(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5) {
      long var6 = System.nanoTime();
      long var8 = this.epoch.get();
      CnCVulQCBb.NGEmFhmZdm var10 = this.lightGrids.get();
      int var11 = (var5 << 4) + 2 * fPFfAkBiEF;
      int var12 = (var3 << 4) - fPFfAkBiEF;
      int var13 = (var4 << 4) - fPFfAkBiEF;
      int var14 = var5 + 2;
      ProtoChunk[] var15 = new ProtoChunk[var14 * var14];
      Int2ObjectOpenHashMap[] var16 = new Int2ObjectOpenHashMap[var14 * var14];
      int var17 = this.height >> 4;
      int var18 = 0;

      for (int var19 = 0; var19 < var14 * var14; var19++) {
         int var20 = var3 + var19 % var14 - 1;
         int var21 = var4 + var19 / var14 - 1;
         boolean var22 = var19 % var14 >= 1 && var19 % var14 <= var5 && var19 / var14 >= 1 && var19 / var14 <= var5;
         if (fPFfAkBiEF > 0 || var22) {
            var15[var19] = this.mNZaqCAsJl(var1, var2, var20, var21);
            if (var22 || fdkymlhSip && !this.underOnly) {
               var16[var19] = this.mfXugMQgeo(var1, var2, var20, var21);
               ObjectIterator var23 = Int2ObjectMaps.fastIterable(var16[var19]).iterator();

               while (var23.hasNext()) {
                  it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry var24 = (it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry)var23.next();
                  var18 = Math.max(var18, var24.getIntKey() >> 8 >> 4);
               }
            }

            for (int var42 = var17 - 1; var42 >= var18; var42--) {
               if (!var15[var19].getSection(var42).hasOnlyAir()) {
                  var18 = var42;
                  break;
               }
            }
         }
      }

      int var37 = Math.min(this.height, var18 + 2 << 4);
      long var38 = System.nanoTime();
      this.lightGatherNanos.addAndGet(var38 - var6);
      var10.reset(var11, var37);

      for (int var39 = 0; var39 < var14 * var14; var39++) {
         ProtoChunk var43 = var15[var39];
         if (var43 != null) {
            int var46 = (var3 + var39 % var14 - 1 << 4) - var12;
            int var25 = (var4 + var39 / var14 - 1 << 4) - var13;
            int var26 = Math.max(0, -var46);
            int var27 = Math.min(16, var11 - var46);
            int var28 = Math.max(0, -var25);
            int var29 = Math.min(16, var11 - var25);
            if (var26 < var27 && var28 < var29) {
               if (this.underOnly) {
                  byte[] var59 = this.mdyIrOeeTU(var1, var2, var3 + var39 % var14 - 1, var4 + var39 / var14 - 1);

                  for (int var62 = 0; var62 < var37; var62++) {
                     int var66 = var62 << 8;

                     for (int var70 = var28; var70 < var29; var70++) {
                        for (int var73 = var26; var73 < var27; var73++) {
                           byte var76 = var59[var66 | var70 << 4 | var73];
                           if (var76 != 0) {
                              var10.mcQtbosLJP(var46 + var73, var62, var25 + var70, var76 & 15, var76 >> 4 & 15);
                           }
                        }
                     }
                  }
               } else {
                  for (int var30 = 0; var30 << 4 < var37; var30++) {
                     LevelChunkSection var31 = var43.getSection(var30);
                     if (!var31.hasOnlyAir()) {
                        for (int var32 = 0; var32 < 16 && (var30 << 4) + var32 < var37; var32++) {
                           int var33 = (var30 << 4) + var32;

                           for (int var34 = var28; var34 < var29; var34++) {
                              for (int var35 = var26; var35 < var27; var35++) {
                                 BlockState var36 = var31.getBlockState(var35, var32, var34);
                                 if (!var36.isAir()) {
                                    var10.mcQtbosLJP(var46 + var35, var33, var25 + var34, var36.getLightDampening(), var36.getLightEmission());
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      for (int var40 = 0; var40 < var14 * var14; var40++) {
         if (var16[var40] != null) {
            int var44 = (var3 + var40 % var14 - 1 << 4) - var12;
            int var47 = (var4 + var40 / var14 - 1 << 4) - var13;
            ObjectIterator var49 = Int2ObjectMaps.fastIterable(var16[var40]).iterator();

            while (var49.hasNext()) {
               it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry var51 = (it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry)var49.next();
               int var53 = var51.getIntKey();
               int var55 = var53 >> 8;
               int var57 = var44 + (var53 & 15);
               int var60 = var47 + (var53 >> 4 & 15);
               if (var55 < var37 && var57 >= 0 && var60 >= 0 && var57 < var11 && var60 < var11) {
                  BlockState var63 = (BlockState)var51.getValue();
                  var10.mXhJWIKbWg(var57, var55, var60, var63.isAir() ? 0 : var63.getLightDampening(), var63.isAir() ? 0 : var63.getLightEmission());
               }
            }
         }
      }

      var10.msKbcTlILl();
      byte[] var41 = null;
      if (this.sky) {
         var41 = var10.mcmhKAydbb();
         var10.fuClExbXYb = var41;
         var10.msKbcTlILl();
      }

      int var45 = var11 * var11;
      byte[][] var48 = new byte[var5 * var5][];

      for (int var50 = 0; var50 < var5 * var5; var50++) {
         int var52 = var50 % var5;
         int var54 = var50 / var5;
         int var56 = fPFfAkBiEF + (var52 << 4);
         int var58 = fPFfAkBiEF + (var54 << 4);
         byte[] var61 = new byte[256 * this.height];

         for (int var64 = 0; var64 < 16; var64++) {
            for (int var67 = 0; var67 < 16; var67++) {
               int var71 = (var67 | var64 << 4) * this.height;
               int var74 = (var64 + var58) * var11 + var67 + var56;

               for (int var77 = 0; var77 < var37; var77++) {
                  int var80 = var77 * var45 + var74;
                  var61[var71 + var77] = this.sky ? (byte)(var41[var80] << 4 | var10.fWaZskhbcs[var80]) : var10.fWaZskhbcs[var80];
               }

               if (this.sky) {
                  for (int var78 = var37; var78 < this.height; var78++) {
                     var61[var71 + var78] = 15;
                  }
               }
            }
         }

         byte[] var65 = new byte[68 * this.height];

         for (int var68 = 0; var68 < 68; var68++) {
            int var72 = (mwLFmdNuIW(var68) + var58) * var11 + mzaEpoLwRv(var68) + var56;

            for (int var75 = 0; var75 < this.height; var75++) {
               int var79 = var75 * var45 + var72;
               var65[var68 * this.height + var75] = var75 >= var37
                  ? (byte)(this.sky ? 15 : 0)
                  : (this.sky ? (byte)(var41[var79] << 4 | var10.fWaZskhbcs[var79]) : var10.fWaZskhbcs[var79]);
            }
         }

         long var69 = mfnvLyEIRN(var3 + var52, var4 + var54);
         if (this.structures == null || !this.mGSjolNBfH(var8, var3 + var52, var4 + var54)) {
            this.rings.mwJudDFvaR(var69, var65);
            this.lights.mwJudDFvaR(var69, var61);
         }

         var48[var50] = var61;
      }

      this.lightsMade.addAndGet(var5 * var5);
      this.lightNanos.addAndGet(System.nanoTime() - var6);
      return var48;
   }

   private static int mzaEpoLwRv(int var0) {
      return var0 < 18 ? var0 - 1 : (var0 < 36 ? var0 - 19 : (var0 < 52 ? -1 : 16));
   }

   private static int mwLFmdNuIW(int var0) {
      return var0 < 18 ? -1 : (var0 < 36 ? 16 : (var0 < 52 ? var0 - 36 : var0 - 52));
   }

   static int ringIndex(int var0, int var1) {
      return var1 == -1 ? var0 + 1 : (var1 == 16 ? 19 + var0 : (var0 == -1 ? 36 + var1 : 52 + var1));
   }

   public void edgeColumn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5, int var6, BlockState[] var7, byte[] var8) {
      this.column(var1, var2, var3, var4, var7);
      int var9 = var5 >> 4;
      int var10 = var6 >> 4;
      byte[] var11 = this.rings.get(mfnvLyEIRN(var9, var10));
      if (var11 == null) {
         int var12 = Math.max(1, fnCwyDjOwy);
         this.miToJIfsrh(var1, var2, Math.floorDiv(var9, var12) * var12, Math.floorDiv(var10, var12) * var12, var12);
         var11 = this.rings.get(mfnvLyEIRN(var9, var10));
      }

      int var14 = var3 - (var9 << 4);
      int var13 = var4 - (var10 << 4);
      if (var11 == null || var14 < -1 || var13 < -1 || var14 > 16 || var13 > 16 || var14 >= 0 && var14 < 16 && var13 >= 0 && var13 < 16) {
         Arrays.fill(var8, 0, this.height, (byte)(this.sky ? 15 : 0));
      } else {
         System.arraycopy(var11, ringIndex(var14, var13) * this.height, var8, 0, this.height);
      }
   }

   public CnCVulQCBb.NjoENHVqyR farLight(
      CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5, int var6, CnCVulQCBb.NPyjxCavHa var7, CnCVulQCBb.NGIukrtRsk var8
   ) {
      if (FAR_LIGHT && LIGHT && var6 < 15 && var6 >= 2) {
         long var9 = System.nanoTime();
         CnCVulQCBb.NjoENHVqyR var11 = this.farLights.get();
         int var12 = var5 / var6;
         int var13 = Math.min(var12, (14 + var6 - 1) / var6);
         var11.reset(var3, var4, var6, var12, var13, this.height);
         int var14 = var11.fPMYcBVjrN;
         BlockState[] var15 = new BlockState[this.height];

         for (int var16 = 0; var16 < var14; var16++) {
            for (int var17 = 0; var17 < var14; var17++) {
               int var18 = var3 + (var17 - var13) * var6;
               int var19 = var4 + (var16 - var13) * var6;
               boolean var20 = var17 >= var13 && var16 >= var13 && var17 < var13 + var12 && var16 < var13 + var12;
               int var21 = (var16 * var14 + var17) * this.height;
               if (var20 && !var8.wants(var18 >> 4, var19 >> 4)) {
                  Arrays.fill(var11.blocks, var21, var21 + this.height, null);
               } else {
                  Holder var22 = var7.at(var18, var19);
                  this.farColumn(var1, var2, var18, var19, var22, var6, var15);
                  System.arraycopy(var15, 0, var11.blocks, var21, this.height);
                  if (FAR_LIGHTS) {
                     CgGrhlUSTc var23 = this.learned(var1, var2, var22 == null ? this.chunkBiome(var1, var18 >> 4, var19 >> 4) : var22).cover();
                     var23.decorateLights(var15, var18, var19, var6);

                     for (int var24 = 0; var24 < this.height; var24++) {
                        BlockState var25 = var15[var24];
                        var11.fxpQXFaOqK[var21 + var24] = var25 != null && var11.blocks[var21 + var24] == null ? (byte)var25.getLightEmission() : 0;
                     }
                  }
               }
            }
         }

         var11.mwceZsfzsh();
         this.farLightsMade.incrementAndGet();
         this.farLightNanos.addAndGet(System.nanoTime() - var9);
         return var11;
      } else {
         return null;
      }
   }

   public String farLightSummary() {
      long var1 = Math.max(1L, this.farLightsMade.get());
      return String.format(Locale.ROOT, "far light: %d tiles, %.2f ms each", this.farLightsMade.get(), this.farLightNanos.get() / 1000000.0 / var1);
   }

   public Holder<Biome> biomeAt(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5) {
      ProtoChunk var6 = this.mNZaqCAsJl(var1, var2, var3 >> 4, var5 >> 4);
      int var7 = Math.max(this.minY, Math.min(this.minY + this.height - 1, var4));
      return var6.getNoiseBiome(QuartPos.fromBlock(var3), QuartPos.fromBlock(var7), QuartPos.fromBlock(var5));
   }

   public int groundSurface(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      ProtoChunk var5 = this.mNZaqCAsJl(var1, var2, var3 >> 4, var4 >> 4);
      int var6 = var5.getHeight(Types.WORLD_SURFACE_WG, var3 & 15, var4 & 15) - this.minY;
      return var6 < 0 ? Integer.MIN_VALUE : var6;
   }

   private static long mfnvLyEIRN(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private ProtoChunk mNZaqCAsJl(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      ProtoChunk var5 = this.grounds.get(mfnvLyEIRN(var3, var4));
      return var5 != null ? var5 : this.mwPKdTVjxs(this.grounds, this.makingGrounds, mfnvLyEIRN(var3, var4), () -> this.mYaaodCOtn(var1, var2, var3, var4));
   }

   private ProtoChunk mYaaodCOtn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      ProtoChunk var7 = this.grounds.get(var5);
      if (var7 != null) {
         return var7;
      }

      if (this.chunkGround != null) {
         LevelChunkSection[] var8 = CAzPdnupkt.take(this.serverLevel, var3, var4);
         if (var8 != null && var8.length == this.heights.getSectionsCount()) {
            ProtoChunk var9 = new ProtoChunk(
               new ChunkPos(var3, var4), UpgradeData.EMPTY, var8, new ProtoChunkTicks(), new ProtoChunkTicks(), this.heights, this.containers, null
            );
            var9.setPersistedStatus(ChunkStatus.TERRAIN);
            Heightmap.primeHeightmaps(var9, ferAcUcTXo);
            this.grounds.mwJudDFvaR(var5, var9);
            this.groundsFromServer.incrementAndGet();
            return var9;
         }
      }

      FrameGate.await();
      long var20 = System.nanoTime();
      if (this.chunkGround != null) {
         long var21 = this.epoch.get();
         ProtoChunk var22 = this.structures == null
            ? this.chunkGround.make(var3, var4)
            : this.chunkGround.make(var3, var4, this.mvBZonJdxp(this.mcepCAEman(var3, var4), var3, var4));
         Heightmap.primeHeightmaps(var22, ferAcUcTXo);
         if (this.structures == null || !this.mGSjolNBfH(var21, var3, var4)) {
            this.grounds.mwJudDFvaR(var5, var22);
         }

         if (fyyqBsUzdO) {
            this.groundsSeen.add(var5);
         }

         this.chunksBuilt.incrementAndGet();
         this.groundNanos.addAndGet(System.nanoTime() - var20);
         return var22;
      } else {
         ProtoChunk var10 = new ProtoChunk(new ChunkPos(var3, var4), UpgradeData.EMPTY, this.heights, this.containers, null);
         BlockState[] var11 = this.columns.get();

         for (int var12 = 0; var12 < 256; var12++) {
            int var13 = var12 & 15;
            int var14 = var12 >> 4;
            Arrays.fill(var11, null);
            var2.fill(var1, (var3 << 4) + var13, (var4 << 4) + var14, var11);

            for (int var15 = 0; var15 < this.height; var15++) {
               BlockState var16 = var11[var15];
               if (var16 != null) {
                  int var17 = this.minY + var15;
                  LevelChunkSection var18 = var10.getSection(var10.getSectionIndex(var17));
                  var18.setBlockState(var13, var17 & 15, var14, var16, false);
               }
            }
         }

         if (this.carvers != null) {
            try {
               this.carvers.mwldYBBzHM(var10);
            } catch (RuntimeException | LinkageError var19) {
               SeedGenCore.LOGGER.debug("SGVK D0030 {} {} {}", new Object[]{var3, var4, var19.toString()});
            }
         }

         Heightmap.primeHeightmaps(var10, ferAcUcTXo);
         this.grounds.mwJudDFvaR(var5, var10);
         this.chunksBuilt.incrementAndGet();
         this.groundNanos.addAndGet(System.nanoTime() - var20);
         return var10;
      }
   }

   private CnYqTtyctg.NqfOJIFrPA terrain(final CsHtdNXnNq var1, final CnCVulQCBb.NKiNYVwCAe var2) {
      final MutableBlockPos var3 = new MutableBlockPos();
      return new CnYqTtyctg.NqfOJIFrPA() {
         private final long[] keys = new long[]{
            Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE
         };
         private final ProtoChunk[] chunks = new ProtoChunk[9];

         private ProtoChunk mwAPrOlUgK(int var1x, int var2x) {
            int var3x = var1x >> 4;
            int var4 = var2x >> 4;
            long var5 = CnCVulQCBb.mfnvLyEIRN(var3x, var4);
            int var7 = Math.floorMod(var3x, 3) * 3 + Math.floorMod(var4, 3);
            if (this.keys[var7] != var5) {
               this.chunks[var7] = CnCVulQCBb.this.mNZaqCAsJl(var1, var2, var3x, var4);
               this.keys[var7] = var5;
            }

            return this.chunks[var7];
         }

         @Override
         public BlockState at(int var1x, int var2x, int var3x) {
            return this.mwAPrOlUgK(var1x, var3x).getBlockState(var3.set(var1x, var2x, var3x));
         }

         @Override
         public int surface(Types var1x, int var2x, int var3x) {
            return this.mwAPrOlUgK(var2x, var3x).getHeight(var1x, var2x & 15, var3x & 15) + 1;
         }

         @Override
         public int exactBottom() {
            return CnCVulQCBb.EXACT_HEIGHTS ? CnCVulQCBb.this.minY : Integer.MIN_VALUE;
         }
      };
   }

   private Set<Holder<Biome>> mNxLAJHSHt(CsHtdNXnNq var1, int var2, int var3) {
      long var4 = mfnvLyEIRN(var2, var3);
      Set var6 = this.biomes.get(var4);
      if (var6 != null) {
         return var6;
      }

      if (this.chunkGround != null) {
         this.mNZaqCAsJl(var1, null, var2, var3);
         Set var7 = this.chunkGround.biomesIn(var2, var3);
         if (var7 != null) {
            this.biomes.mwJudDFvaR(var4, var7);
            return var7;
         }
      }

      HashSet var10 = new HashSet();

      for (int var8 = this.minY >> 2; var8 < this.minY + this.height >> 2; var8++) {
         for (int var9 = 0; var9 < 16; var9++) {
            var10.add(
               this.chunkGround != null
                  ? this.chunkGround.noiseBiome((var2 << 2) + (var9 & 3), var8, (var3 << 2) + (var9 >> 2))
                  : var1.mcTLXXrWRF((var2 << 4) + (var9 & 3) * 4, var8 << 2, (var3 << 4) + (var9 >> 2) * 4)
            );
         }
      }

      Set var11 = Set.copyOf(var10);
      this.biomes.mwJudDFvaR(var4, var11);
      return var11;
   }

   private CnCVulQCBb.Learned mKKokLJGwb(Holder<Biome> var1, CYJsStTEtB.Stored var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      List var5 = ((Biome)var1.value()).getGenerationSettings().features();

      for (String var7 : var2.free()) {
         for (int var8 = 0; var8 < Math.min(var5.size(), this.perStep.size()); var8++) {
            for (Holder var10 : (HolderSet)var5.get(var8)) {
               if (var10.unwrapKey().map(var1x -> var1x.identifier().toString().equals(var7)).orElse(false)) {
                  int var11 = this.perStep.get(var8).indexMapping().applyAsInt((PlacedFeature)var10.value());
                  if (var11 >= 0) {
                     var3.add((PlacedFeature)var10.value());
                     var4.add(new int[]{var11, var8});
                  }
               }
            }
         }
      }

      int[] var12 = var4.stream().mapToInt(var0 -> var0[0]).toArray();
      int[] var13 = var4.stream().mapToInt(var0 -> var0[1]).toArray();
      var2.cover().covered = this.underground;
      return new CnCVulQCBb.Learned(var2.cover(), List.copyOf(var3), var12, var13, "stored: " + var2.summary());
   }

   public String farSummary() {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.learning.entrySet()) {
         if (((FutureTask)var3.getValue()).isDone()) {
            try {
               var1.append("\n      ")
                  .append(var3.getKey())
                  .append(": ")
                  .append(((CnCVulQCBb.Learned)((FutureTask)var3.getValue()).get()).summary())
                  .append("\n        far:")
                  .append(((CnCVulQCBb.Learned)((FutureTask)var3.getValue()).get()).cover().stats());
            } catch (Exception var5) {
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "far columns %d (%.1f us each, %.1f us of it the learned cover), free runs %d, learning %.0f ms:%s",
         this.farColumns.get(),
         this.farColumnNanos.get() / 1000.0 / Math.max(1L, this.farColumns.get()),
         this.decorateNanos.get() / 1000.0 / Math.max(1L, this.farColumns.get()),
         this.freeRunCount.get(),
         this.learnNanos.get() / 1000000.0,
         var1
      );
   }

   private static Object mlEhGZCKCB(Holder<Biome> var0) {
      return var0.unwrapKey().map(var0x -> (Holder)var0x).orElse(var0);
   }

   private static boolean mVSGMyBhSE(Holder<Biome> var0, Holder<Biome> var1) {
      return var0 == var1 || var0 != null && var1 != null && mlEhGZCKCB(var0).equals(mlEhGZCKCB(var1));
   }

   CnCVulQCBb.Learned learned(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, Holder<Biome> var3) {
      if (var3 == null) {
         return fdwlquSFeN;
      }

      Object var4 = mlEhGZCKCB(var3);
      FutureTask var5 = this.learning.get(var4);
      if (var5 == null) {
         FutureTask var6 = new FutureTask<>(() -> {
            CYJsStTEtB.Stored var4x = fxRMcfSEfO ? null : CYJsStTEtB.load(var3, this.seed);
            return var4x != null ? this.mKKokLJGwb(var3, var4x) : this.learn(var1, var2, var3);
         });
         var5 = this.learning.putIfAbsent(var4, var6);
         if (var5 == null) {
            var5 = var6;
            var6.run();
         }
      }

      try {
         return (CnCVulQCBb.Learned)var5.get();
      } catch (InterruptedException var7) {
         Thread.currentThread().interrupt();
         throw new CancellationException("interrupted while " + var4 + " was learned");
      } catch (ExecutionException var8) {
         SeedGenCore.LOGGER.warn("SGVK D0031 {} {}", var4, var8.getCause().toString());
         this.learning.remove(var4, var5);
         return fdwlquSFeN;
      }
   }

   private List<long[]> mLUcwYlUTR(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, Holder<Biome> var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      BlockState[] var6 = new BlockState[this.height];
      int[] var7 = this.patchHeights != null
         ? this.patchHeights
         : new int[]{this.minY + this.height / 4, this.minY + this.height / 2, this.minY + this.height * 3 / 4};

      for (int var8 = 0; var8 <= 48 && var4.size() < fAIWgKBXpx; var8++) {
         for (int var9 = -var8; var9 <= var8 && var4.size() < fAIWgKBXpx; var9++) {
            for (int var10 = -var8; var10 <= var8 && var4.size() < fAIWgKBXpx; var10++) {
               if (Math.max(Math.abs(var9), Math.abs(var10)) == var8) {
                  int var11 = var9 * 6;
                  int var12 = var10 * 6;
                  if (mVSGMyBhSE(var3, var1.mcTLXXrWRF(var11 + 1 << 4, var7[1], var12 + 1 << 4))) {
                     boolean var13 = true;

                     for (int var14 = 0; var14 < 4 && var13; var14++) {
                        for (int var18 : var7) {
                           if (!mVSGMyBhSE(var3, var1.mcTLXXrWRF((var11 + (var14 & 1) << 4) + 8, var18, (var12 + (var14 >> 1) << 4) + 8))) {
                              var13 = false;
                              break;
                           }
                        }
                     }

                     if (var13) {
                        boolean var21 = false;

                        for (int var22 = 0; var22 < 4 && !var21; var22++) {
                           Arrays.fill(var6, null);
                           var2.fill(var1, (var11 + (var22 & 1) << 4) + 8, (var12 + (var22 >> 1) << 4) + 8, var6);

                           for (BlockState var19 : var6) {
                              if (CgGrhlUSTc.solid(var19)) {
                                 var21 = true;
                                 break;
                              }
                           }
                        }

                        (var21 ? var4 : var5).add(new long[]{var11, var12});
                     }
                  }
               }
            }
         }
      }

      for (int var20 = 0; var4.size() < fAIWgKBXpx && var20 < var5.size(); var20++) {
         var4.add((long[])var5.get(var20));
      }

      return var4;
   }

   private CnCVulQCBb.Learned learn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, Holder<Biome> var3) {
      long var4 = System.nanoTime();

      try {
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();
         ArrayList var8 = new ArrayList();
         List var9 = ((Biome)var3.value()).getGenerationSettings().features();

         for (int var10 = 0; var10 < Math.min(var9.size(), this.perStep.size()); var10++) {
            StepFeatureData var11 = this.perStep.get(var10);
            IntRBTreeSet var12 = new IntRBTreeSet();

            for (Holder var14 : (HolderSet)var9.get(var10)) {
               int var15 = var11.indexMapping().applyAsInt((PlacedFeature)var14.value());
               if (var15 >= 0) {
                  var12.add(var15);
               }
            }

            IntBidirectionalIterator var46 = var12.iterator();

            while (var46.hasNext()) {
               int var48 = (Integer)var46.next();
               PlacedFeature var50 = (PlacedFeature)var11.features().get(var48);
               if (!this.underground || !var50.placement().stream().anyMatch(var0 -> var0 instanceof HeightmapPlacement)) {
                  var6.add(var50);
                  var8.add(new int[]{var48, var10});
                  String var16 = null;

                  for (Holder var18 : (HolderSet)var9.get(var10)) {
                     if (var18.value() == var50) {
                        var16 = var18.unwrapKey().map(var0 -> var0.identifier().toString()).orElse(null);
                     }
                  }

                  var7.add(var16);
               }
            }
         }

         if (var6.isEmpty()) {
            return new CnCVulQCBb.Learned(CgGrhlUSTc.NONE, List.of(), new int[0], new int[0], "no features");
         }

         List var43 = this.mLUcwYlUTR(var1, var2, var3);
         if (var43.isEmpty()) {
            return new CnCVulQCBb.Learned(CgGrhlUSTc.NONE, List.of(), new int[0], new int[0], var43.isEmpty() ? "no place to learn from" : "no features");
         }

         final int[] var44 = new int[2];
         final CnYqTtyctg.NqfOJIFrPA var45 = this.terrain(var1, var2);
         CnYqTtyctg.NqfOJIFrPA var47 = new CnYqTtyctg.NqfOJIFrPA() {
            @Override
            public BlockState at(int var1, int var2x, int var3x) {
               var44[0]++;
               BlockState var4x = var45.at(var1, var2x, var3x);
               if (var4x != null && !var4x.isAir()) {
                  var44[1]++;
               }

               return var4x;
            }

            @Override
            public int surface(Types var1, int var2x, int var3x) {
               var44[0]++;
               var44[1]++;
               return var45.surface(var1, var2x, var3x);
            }
         };
         CgGrhlUSTc.GroundAt var49 = (var1x, var2x, var3x) -> {
            BlockState var4x = var45.at(var1x, var2x, var3x);
            return var4x != null && !var4x.isAir() ? var4x : null;
         };
         Function var51 = CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed);
         long[] var52 = new long[var6.size()];
         long[] var53 = new long[var6.size()];
         boolean[] var54 = new boolean[var6.size()];
         ArrayList var19 = new ArrayList();

         for (int var20 = 0; var20 < var6.size(); var20++) {
            var19.add(new ArrayList());
         }

         long var55 = 0L;
         long var22 = 0L;
         HashMap var24 = new HashMap();

         for (long[] var26 : var43) {
            for (int var27 = 0; var27 < 4; var27++) {
               int var28 = (int)var26[0] + (var27 & 1);
               int var29 = (int)var26[1] + (var27 >> 1);
               ArrayList var30 = new ArrayList();

               for (int var31 = 0; var31 < var6.size(); var31++) {
                  var44[0] = 0;
                  var44[1] = 0;
                  CnYqTtyctg.NqMSAOpRZx var32 = CnYqTtyctg.growChunk(
                     List.of((PlacedFeature)var6.get(var31)),
                     new int[]{((int[])var8.get(var31))[0]},
                     new int[]{((int[])var8.get(var31))[1]},
                     var47,
                     this.world,
                     var51,
                     this.seed,
                     var28,
                     var29,
                     var30,
                     null,
                     null
                  );
                  if (!var32.isEmpty()) {
                     var30.add(var32);
                  }

                  var52[var31] += var44[0];
                  var53[var31] += var44[1];
                  var54[var31] |= !var32.isEmpty();
                  if (var44[0] > 0 && !var32.isEmpty()) {
                     ((List)var19.get(var31))
                        .addAll(CgGrhlUSTc.piecesOf(var32.positions(), var32.states(), var49, this.minY, this.minY + this.height, this.underground));
                  }
               }

               BlockState[] var67 = new BlockState[this.height];

               for (int var70 = 0; var70 < 256; var70++) {
                  Arrays.fill(var67, null);
                  var2.fill(var1, (var28 << 4) + (var70 & 15), (var29 << 4) + (var70 >> 4), var67);
                  int var33 = this.height;

                  for (int var34 = this.height - 1; this.underground && var34 >= 0; var34--) {
                     if (CgGrhlUSTc.solid(var67[var34])) {
                        var33 = var34;
                        break;
                     }
                  }

                  for (int var76 = 1; var76 < this.height; var76++) {
                     if (CgGrhlUSTc.solid(var67[var76 - 1]) && var67[var76] == null && var76 - 1 < var33) {
                        var55++;
                        var24.computeIfAbsent(var67[var76 - 1].getBlock(), var0 -> new long[2])[0]++;
                     }

                     if (var67[var76 - 1] == null && CgGrhlUSTc.solid(var67[var76])) {
                        var22++;
                        var24.computeIfAbsent(var67[var76].getBlock(), var0 -> new long[2])[1]++;
                     }
                  }
               }
            }
         }

         for (int var56 = 0; var56 < var6.size(); var56++) {
            for (int var58 = 0; var52[var56] == 0L && !var54[var56] && var58 < 256; var58++) {
               int var60 = (int)((long[])var43.get(0))[0] + (var58 & 15) - 8;
               int var62 = (int)((long[])var43.get(0))[1] + (var58 >> 4) - 8;
               var44[0] = 0;
               var44[1] = 0;
               CnYqTtyctg.NqMSAOpRZx var64 = CnYqTtyctg.growChunk(
                  List.of((PlacedFeature)var6.get(var56)),
                  new int[]{((int[])var8.get(var56))[0]},
                  new int[]{((int[])var8.get(var56))[1]},
                  var47,
                  this.world,
                  var51,
                  this.seed,
                  var60,
                  var62,
                  List.of(),
                  null,
                  null
               );
               var52[var56] += var44[0];
               var53[var56] += var44[1];
               var54[var56] |= !var64.isEmpty();
            }
         }

         ArrayList var57 = new ArrayList();
         ArrayList var59 = new ArrayList();
         ArrayList var61 = new ArrayList();
         ArrayList var63 = new ArrayList();
         ArrayList var65 = new ArrayList();
         StringBuilder var66 = new StringBuilder();

         for (int var68 = 0; var68 < var6.size(); var68++) {
            String var71 = String.valueOf(BuiltInRegistries.FEATURE_TYPE.getKey(((Feature)((PlacedFeature)var6.get(var68)).feature().value()).codec()));
            if (var53[var68] == 0L && var54[var68]) {
               var61.add((PlacedFeature)var6.get(var68));
               var65.add((int[])var8.get(var68));
               if (var7.get(var68) != null) {
                  var63.add((String)var7.get(var68));
               }

               var66.append(' ').append(var71).append(" (free)");
            } else {
               var57.add(var71 + "#" + var68);
               var59.add((List)var19.get(var68));
               if (!((List)var19.get(var68)).isEmpty()) {
                  var66.append(' ').append(var71).append(' ').append(((List)var19.get(var68)).size());
               }
            }
         }

         CgGrhlUSTc var69 = CgGrhlUSTc.of(var57, var59, var55, var22, var24, this.seed, var66.toString());
         var69.covered = this.underground;
         if (!var69.isEmpty()) {
            long[] var72 = var69.blocksHeld();
            long[] var74 = new long[var72.length];
            BlockState[] var77 = new BlockState[this.height];

            for (long[] var36 : var43) {
               for (int var37 = 0; var37 < 1024; var37++) {
                  int var38 = ((int)var36[0] << 4) + (var37 & 31);
                  int var39 = ((int)var36[1] << 4) + (var37 >> 5);
                  Arrays.fill(var77, null);
                  var2.fill(var1, var38, var39, var77);
                  var69.decorate(var77, var38, var39, var74);
               }
            }

            double[] var80 = new double[var72.length];
            StringBuilder var81 = new StringBuilder();

            for (int var82 = 0; var82 < var72.length; var82++) {
               var80[var82] = var74[var82] == 0L ? 1.0 : Math.max(0.5, Math.min(4.0, (double)var72[var82] / var74[var82]));
               if (var72[var82] > 200L) {
                  var81.append(String.format(Locale.ROOT, " %s x%.2f", var69.features[var82].name, var80[var82]));
               }
            }

            var69 = var69.scaled(var80, var66 + " scaled" + var81);
            var66.append(" scaled").append(var81);
         }

         int[] var73 = new int[var61.size()];
         int[] var75 = new int[var61.size()];

         for (int var78 = 0; var78 < var61.size(); var78++) {
            var73[var78] = ((int[])var65.get(var78))[0];
            var75[var78] = ((int[])var65.get(var78))[1];
         }

         String var79 = String.format(
            Locale.ROOT, "%d chunks, %d floors, %d ceilings, %.0f ms:%s", var43.size() * 4, var55, var22, (System.nanoTime() - var4) / 1000000.0, var66
         );
         CYJsStTEtB.save(var3, var69, var63, var79);
         return new CnCVulQCBb.Learned(var69, List.copyOf(var61), var73, var75, var79);
      } finally {
         this.learnNanos.addAndGet(System.nanoTime() - var4);
      }
   }

   Holder<Biome> chunkBiome(CsHtdNXnNq var1, int var2, int var3) {
      long var4 = mfnvLyEIRN(var2, var3);
      Holder var6 = this.chunkBiomes.get(var4);
      if (var6 == null) {
         var6 = var1.mcTLXXrWRF((var2 << 4) + 8, this.minY + this.height / 2, (var3 << 4) + 8);
         this.chunkBiomes.mwJudDFvaR(var4, var6);
      }

      return var6;
   }

   private CnYqTtyctg.NqMSAOpRZx msSFaXqGvE(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      CnYqTtyctg.NqMSAOpRZx var7 = this.freeRuns.get(var5);
      if (var7 != null) {
         return var7;
      }

      CnCVulQCBb.Learned var8 = this.learned(var1, var2, this.chunkBiome(var1, var3, var4));
      CnYqTtyctg.NqMSAOpRZx var9 = var8.free().isEmpty()
         ? fNpMqmRfXn
         : CnYqTtyctg.growChunk(
            var8.free(),
            var8.freeIndexes(),
            var8.freeSteps(),
            this.terrain(var1, var2),
            this.world,
            CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed),
            this.seed,
            var3,
            var4,
            List.of(),
            null,
            null
         );
      if (!var8.free().isEmpty()) {
         this.freeRunCount.incrementAndGet();
      }

      this.freeRuns.mwJudDFvaR(var5, var9);
      return var9;
   }

   private Int2ObjectOpenHashMap<BlockState> mjJzIPMkXT(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      Int2ObjectOpenHashMap var7 = this.freeDecorated.get(var5);
      if (var7 != null) {
         return var7;
      }

      Int2ObjectOpenHashMap var8 = null;

      for (int[] var12 : fhbqaomoVr) {
         CnYqTtyctg.NqMSAOpRZx var13 = this.msSFaXqGvE(var1, var2, var3 + var12[0], var4 + var12[1]);
         List var14 = var13.states();

         for (int var15 = 0; var15 < var14.size(); var15++) {
            BlockPos var16 = var13.positions().get(var15);
            if (var16.getX() >> 4 == var3 && var16.getZ() >> 4 == var4 && var16.getY() >= this.minY && var16.getY() < this.minY + this.height) {
               if (var8 == null) {
                  var8 = new Int2ObjectOpenHashMap();
               }

               var8.put(var16.getX() & 15 | (var16.getZ() & 15) << 4 | var16.getY() - this.minY << 8, (BlockState)var14.get(var15));
            }
         }
      }

      var8 = var8 == null ? fGPolTxMdz : var8;
      this.freeDecorated.mwJudDFvaR(var5, var8);
      return var8;
   }

   public boolean freeIn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5, int var6) {
      if (var6 > FREE_STRIDE) {
         return false;
      }

      for (int var7 = var3 >> 4; var7 <= var3 + var5 - 1 >> 4; var7++) {
         for (int var8 = var4 >> 4; var8 <= var4 + var5 - 1 >> 4; var8++) {
            if (!this.mjJzIPMkXT(var1, var2, var7, var8).isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   public void beginFarTile(int var1, int var2, int var3, int var4) {
      CnCVulQCBb.NVNkrdbwiY var5 = this.tileGrounds.get();
      var5.id = new CnCVulQCBb.NSYNlJZebd(var1, var2, var3, var4);
      var5.columns = Math.max(1, var3 / var4);
      synchronized (this.keptTiles) {
         var5.kept = this.keptTiles.remove(var5.id);
      }

      var5.fEvoABcGsA = new CnCVulQCBb.NvmDbRmjRM[var5.columns * var5.columns];
   }

   public void endFarTile() {
      CnCVulQCBb.NVNkrdbwiY var1 = this.tileGrounds.get();
      if (var1.id != null && CSguGGThgt.NRdwrsPYnI.missed()) {
         synchronized (this.keptTiles) {
            this.keptTiles.put(var1.id, var1.fEvoABcGsA);
         }
      }

      var1.id = null;
      var1.kept = null;
      var1.fEvoABcGsA = null;
   }

   public void farColumn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, Holder<Biome> var5, int var6, BlockState[] var7) {
      long var8 = System.nanoTime();
      long var10 = (long)var3 << 32 | var4 & 4294967295L;
      if (fzTgbVMmCb) {
         DISTINCT.add(var10);
      }

      CnCVulQCBb.NVNkrdbwiY var12 = this.tileGrounds.get();
      int var13 = var12.index(var3, var4);
      CnCVulQCBb.NvmDbRmjRM var14 = var13 >= 0 && var12.kept != null ? var12.kept[var13] : null;
      if (var14 != null) {
         this.keptTileHits.incrementAndGet();
      } else if (fpKjVEgsKa) {
         var14 = this.farGrounds.get(var10);
         if (var14 != null) {
            this.farGroundHits.incrementAndGet();
         }
      }

      if (var14 != null) {
         var14.into(var7);
      } else {
         Arrays.fill(var7, null);
         var2.fill(var1, var3, var4, var7);
         if (fpKjVEgsKa || var13 >= 0) {
            var14 = CnCVulQCBb.NvmDbRmjRM.of(var7);
            if (fpKjVEgsKa) {
               this.farGrounds.mNCwcpqtbc(var10, var14);
            }
         }
      }

      if (var13 >= 0) {
         var12.fEvoABcGsA[var13] = var14;
      }

      Int2ObjectOpenHashMap var15 = var6 <= FREE_STRIDE ? this.mjJzIPMkXT(var1, var2, var3 >> 4, var4 >> 4) : fGPolTxMdz;
      if (!var15.isEmpty()) {
         int var16 = var3 & 15 | (var4 & 15) << 4;

         for (int var17 = 0; var17 < this.height; var17++) {
            BlockState var18 = (BlockState)var15.get(var16 | var17 << 8);
            if (var18 != null) {
               var7[var17] = var18.isAir() ? null : var18;
            }
         }
      }

      long var19 = System.nanoTime();
      this.learned(var1, var2, var5 == null ? this.chunkBiome(var1, var3 >> 4, var4 >> 4) : var5).cover().decorate(var7, var3, var4);
      this.decorateNanos.addAndGet(System.nanoTime() - var19);
      this.farColumnNanos.addAndGet(System.nanoTime() - var8);
      this.farColumns.incrementAndGet();
   }

   private CnYqTtyctg.NqMSAOpRZx mtSmfaQmVr(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, List<CnYqTtyctg.NqMSAOpRZx> var5) {
      HashSet var6 = new HashSet();

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            var6.addAll(this.mNxLAJHSHt(var1, var3 + var7, var4 + var8));
         }
      }

      List var19 = this.structures == null ? List.of() : this.mcepCAEman(var3, var4).starts();
      ArrayList var20 = new ArrayList();
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < this.perStep.size(); var10++) {
         StepFeatureData var11 = this.perStep.get(var10);
         IntRBTreeSet var12 = new IntRBTreeSet();

         for (Holder var14 : var6) {
            List var15 = ((Biome)var14.value()).getGenerationSettings().features();
            if (var10 < var15.size()) {
               for (Holder var17 : (HolderSet)var15.get(var10)) {
                  int var18 = var11.indexMapping().applyAsInt((PlacedFeature)var17.value());
                  if (var18 >= 0) {
                     var12.add(var18);
                  }
               }
            }
         }

         IntBidirectionalIterator var25 = var12.iterator();

         while (var25.hasNext()) {
            int var26 = (Integer)var25.next();
            PlacedFeature var28 = (PlacedFeature)var11.features().get(var26);
            if (!this.underOnly || !var28.placement().stream().anyMatch(var0 -> var0 instanceof HeightmapPlacement)) {
               var20.add(var28);
               var9.add(new int[]{var26, var10});
            }
         }
      }

      if (var20.isEmpty() && var19.isEmpty()) {
         return new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of());
      }

      FrameGate.await();
      int[] var21 = new int[var9.size()];
      int[] var22 = new int[var9.size()];

      for (int var23 = 0; var23 < var9.size(); var23++) {
         var21[var23] = ((int[])var9.get(var23))[0];
         var22[var23] = ((int[])var9.get(var23))[1];
      }

      long var24 = System.nanoTime();
      Function var27 = this.chunkGround != null ? this.runZooms.get()::getBiome : CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed);
      CnYqTtyctg.NqMSAOpRZx var29 = !this.keepAir && var19.isEmpty()
         ? CnYqTtyctg.growChunk(var20, var21, var22, this.terrain(var1, var2), this.world, var27, this.seed, var3, var4, var5, null, null)
         : CnYqTtyctg.growChunkWith(
            var20,
            var21,
            var22,
            this.terrain(var1, var2),
            this.world,
            var27,
            this.seed,
            var3,
            var4,
            var5,
            var19.isEmpty() ? null : this.mzkfjvCuex(var19, var3, var4),
            this.keepAir
         );
      this.runNanos.addAndGet(System.nanoTime() - var24);
      if (fyyqBsUzdO) {
         this.runsSeen.add(mfnvLyEIRN(var3, var4));
      }

      this.runs.incrementAndGet();
      this.blocksGrown.addAndGet(var29.states().size());
      return var29;
   }

   private CnYqTtyctg.NqMSAOpRZx mNQGrSjtyk(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      return this.mwPKdTVjxs(this.alone, this.makingAlone, mfnvLyEIRN(var3, var4), () -> this.moaIHMhRHk(var1, var2, var3, var4));
   }

   private CnYqTtyctg.NqMSAOpRZx moaIHMhRHk(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      CnYqTtyctg.NqMSAOpRZx var7 = this.alone.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.epoch.get();
      CnYqTtyctg.NqMSAOpRZx var10 = this.mtSmfaQmVr(var1, var2, var3, var4, List.of());
      if (this.structures == null || !this.mGSjolNBfH(var8, var3, var4)) {
         this.alone.mwJudDFvaR(var5, var10);
      }

      return var10;
   }

   private CnYqTtyctg.NqMSAOpRZx mqLIgkOjoM(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      return this.mwPKdTVjxs(this.finals, this.makingFinals, mfnvLyEIRN(var3, var4), () -> this.mKicGuUDTe(var1, var2, var3, var4));
   }

   private CnYqTtyctg.NqMSAOpRZx mKicGuUDTe(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      if (this.mlmxsdqiXA(var3, var4)) {
         return this.mBBXMUjUco(var1, var2, var3, var4);
      }

      if (this.underOnly) {
         return this.mNQGrSjtyk(var1, var2, var3, var4);
      }

      long var5 = mfnvLyEIRN(var3, var4);
      CnYqTtyctg.NqMSAOpRZx var7 = this.finals.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.epoch.get();
      ArrayList var10 = new ArrayList(feWMisjBCl.length);

      for (int[] var14 : feWMisjBCl) {
         var10.add(this.mNQGrSjtyk(var1, var2, var3 + var14[0], var4 + var14[1]));
      }

      CnYqTtyctg.NqMSAOpRZx var15 = this.mtSmfaQmVr(var1, var2, var3, var4, var10);
      if (this.structures == null || !this.mGSjolNBfH(var8, var3, var4)) {
         this.finals.mwJudDFvaR(var5, var15);
      }

      return var15;
   }

   private CnYqTtyctg.NqMSAOpRZx mBBXMUjUco(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      return this.mgRVEBJFGh(var1, var2, var3, var4, fIOHYzUwlx);
   }

   private CnYqTtyctg.NqMSAOpRZx mgRVEBJFGh(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5) {
      int var6 = CsjTOKJYhP.mNJXnSJTvm(var3, var4);
      if (var5 >= var6) {
         return this.mwPKdTVjxs(this.inOrder, this.makingInOrder, mfnvLyEIRN(var3, var4), () -> this.mJhNmiSrBb(var1, var2, var3, var4));
      }

      if (var5 <= 0) {
         return this.mNQGrSjtyk(var1, var2, var3, var4);
      }

      long var7 = mfnvLyEIRN(var3, var4) ^ (long)var5 << 60;
      return this.mwPKdTVjxs(this.inOrderCut, this.makingInOrder, var7, () -> this.mCslvYeSTg(var1, var2, var3, var4, var5, var7));
   }

   private CnYqTtyctg.NqMSAOpRZx mCslvYeSTg(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4, int var5, long var6) {
      CnYqTtyctg.NqMSAOpRZx var8 = this.inOrderCut.get(var6);
      if (var8 != null) {
         return var8;
      }

      long var9 = this.epoch.get();
      int[][] var11 = CsjTOKJYhP.mNopgSRAxZ(var3, var4);
      ArrayList var12 = new ArrayList(var11.length);

      for (int[] var16 : var11) {
         var12.add(this.mgRVEBJFGh(var1, var2, var3 + var16[0], var4 + var16[1], var5 - 1));
      }

      CnYqTtyctg.NqMSAOpRZx var17 = this.mtSmfaQmVr(var1, var2, var3, var4, var12);
      if (this.structures == null || !this.mejxsKRSdH(var9, var3, var4, CsjTOKJYhP.fsSUweTOuI)) {
         this.inOrderCut.mwJudDFvaR(var6, var17);
      }

      return var17;
   }

   private CnYqTtyctg.NqMSAOpRZx mJhNmiSrBb(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      CnYqTtyctg.NqMSAOpRZx var7 = this.inOrder.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.epoch.get();
      int[][] var10 = CsjTOKJYhP.mNopgSRAxZ(var3, var4);
      ArrayList var11 = new ArrayList(var10.length);

      for (int[] var15 : var10) {
         var11.add(this.mgRVEBJFGh(var1, var2, var3 + var15[0], var4 + var15[1], Integer.MAX_VALUE));
      }

      CnYqTtyctg.NqMSAOpRZx var16 = this.mtSmfaQmVr(var1, var2, var3, var4, var11);
      if (this.structures == null || !this.mejxsKRSdH(var8, var3, var4, CsjTOKJYhP.fsSUweTOuI)) {
         this.inOrder.mwJudDFvaR(var5, var16);
      }

      return var16;
   }

   private Int2ObjectOpenHashMap<BlockState> mfXugMQgeo(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      return this.mwPKdTVjxs(this.decorated, this.makingDecorated, mfnvLyEIRN(var3, var4), () -> this.mMWyGqtoGM(var1, var2, var3, var4));
   }

   private Int2ObjectOpenHashMap<BlockState> mMWyGqtoGM(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, int var3, int var4) {
      long var5 = mfnvLyEIRN(var3, var4);
      Int2ObjectOpenHashMap var7 = this.decorated.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.epoch.get();
      Int2ObjectOpenHashMap var10 = new Int2ObjectOpenHashMap();
      boolean var11 = this.mlmxsdqiXA(var3, var4);

      for (int[] var15 : var11 ? CsjTOKJYhP.mqOgdHjnNw(var3, var4) : fhbqaomoVr) {
         CnYqTtyctg.NqMSAOpRZx var16 = var11
            ? this.mBBXMUjUco(var1, var2, var3 + var15[0], var4 + var15[1])
            : this.mqLIgkOjoM(var1, var2, var3 + var15[0], var4 + var15[1]);
         List var17 = var16.states();

         for (int var18 = 0; var18 < var17.size(); var18++) {
            BlockPos var19 = var16.positions().get(var18);
            if (var19.getX() >> 4 == var3 && var19.getZ() >> 4 == var4 && var19.getY() >= this.minY && var19.getY() < this.minY + this.height) {
               var10.put(var19.getX() & 15 | (var19.getZ() & 15) << 4 | var19.getY() - this.minY << 8, (BlockState)var17.get(var18));
            }
         }
      }

      if (this.podium && var3 >= -1 && var3 <= 0 && var4 >= -1 && var4 <= 0) {
         CnYqTtyctg.NqMSAOpRZx var20 = this.podiumBlocks;
         if (var20 == null) {
            var20 = var3 == 0 && var4 == 0 ? this.mELbEAJXsn(var1, var2, var10) : null;
            if (var20 == null) {
               this.mfXugMQgeo(var1, var2, 0, 0);
               var20 = this.podiumBlocks;
            }
         }

         if (var20 != null) {
            for (int var21 = 0; var21 < var20.states().size(); var21++) {
               BlockPos var22 = var20.positions().get(var21);
               if (var22.getX() >> 4 == var3 && var22.getZ() >> 4 == var4 && var22.getY() >= this.minY && var22.getY() < this.minY + this.height) {
                  var10.put(var22.getX() & 15 | (var22.getZ() & 15) << 4 | var22.getY() - this.minY << 8, var20.states().get(var21));
               }
            }
         }
      }

      if (this.structures == null || !this.mejxsKRSdH(var8, var3, var4, var11 ? CsjTOKJYhP.fsSUweTOuI + 1 : 0)) {
         this.decorated.mwJudDFvaR(var5, var10);
      }

      return var10;
   }

   public void placesPodium(boolean var1) {
      this.podium = var1;
   }

   private CnYqTtyctg.NqMSAOpRZx mELbEAJXsn(CsHtdNXnNq var1, CnCVulQCBb.NKiNYVwCAe var2, Int2ObjectOpenHashMap<BlockState> var3) {
      ProtoChunk var4 = this.mNZaqCAsJl(var1, var2, 0, 0);
      MutableBlockPos var5 = new MutableBlockPos();
      int var6 = this.minY;

      for (int var7 = this.height - 1; var7 >= 0; var7--) {
         BlockState var8 = (BlockState)var3.get(var7 << 8);
         if (var8 == null) {
            var8 = var4.getBlockState(var5.set(0, this.minY + var7, 0));
         }

         if ((var8.is(BlockTags.BLOCKS_MOTION) || !var8.getFluidState().isEmpty()) && !(var8.getBlock() instanceof LeavesBlock)) {
            var6 = this.minY + var7;
            break;
         }
      }

      int var13 = var6;

      while (var13 > 63 && Blocks.BEDROCK.defaultBlockState().equals(this.mBSoMpsPhC(var4, var3, var13))) {
         var13--;
      }

      BlockPos var14 = new BlockPos(0, Math.max(this.minY + 1, var13), 0);
      EnderDragonFight var9 = this.world.level() == null ? null : this.world.level().getDragonFight();
      boolean var10 = var9 != null && var9.hasPreviouslyKilledDragon();
      Feature var11 = this.world.registries() == null
         ? null
         : this.world
            .registries()
            .lookup(Registries.FEATURE)
            .flatMap(var1x -> var1x.getOptional(var10 ? EndFeatures.END_PODIUM_ACTIVE : EndFeatures.END_PODIUM_INACTIVE))
            .orElse(null);
      CnYqTtyctg.NqMSAOpRZx var12 = CnYqTtyctg.build(
         var4x -> (var11 != null ? var11 : new EndPodiumFeature(var10)).place(var4x, this.world.generator(), RandomSource.create(), var14),
         this.terrain(var1, var2),
         this.world,
         CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed),
         this.seed,
         RandomSource.create(this.seed),
         "the exit portal"
      );
      this.podiumBlocks = var12;
      return var12;
   }

   private BlockState mBSoMpsPhC(ProtoChunk var1, Int2ObjectOpenHashMap<BlockState> var2, int var3) {
      BlockState var4 = (BlockState)var2.get(var3 - this.minY << 8);
      return var4 != null ? var4 : var1.getBlockState(new BlockPos(0, var3, 0));
   }

   private <T> T mwPKdTVjxs(CnCVulQCBb.NkxEqMInAS<T> var1, ConcurrentHashMap<Long, CompletableFuture<Object>> var2, long var3, Supplier<T> var5) {
      Object var6 = var1.get(var3);
      if (var6 == null && fSwKDnGpiR) {
         CompletableFuture var7 = new CompletableFuture();
         CompletableFuture var8 = var2.putIfAbsent(var3, var7);
         if (var8 != null) {
            this.waitedFor.incrementAndGet();

            try {
               return (T)var8.join();
            } catch (CompletionException var15) {
               return (T)var5.get();
            }
         } else {
            try {
               Object var9 = var5.get();
               var7.complete(var9);
               return (T)var9;
            } catch (RuntimeException | Error var16) {
               var7.completeExceptionally(var16);
               throw var16;
            } finally {
               var2.remove(var3, var7);
            }
         }
      } else {
         return (T)(var6 != null ? var6 : var5.get());
      }
   }

   record Learned(CgGrhlUSTc cover, List<PlacedFeature> free, int[] freeIndexes, int[] freeSteps, String summary) {
   }

   public interface NCOAFSePgb {
      ProtoChunk make(int var1, int var2);

      default ProtoChunk make(int var1, int var2, @Nullable Beardifier var3) {
         return this.make(var1, var2);
      }

      default Holder<Biome> noiseBiome(int var1, int var2, int var3) {
         return null;
      }

      default BiomeResolver cursor() {
         return this::noiseBiome;
      }

      default Set<Holder<Biome>> biomesIn(int var1, int var2) {
         return null;
      }
   }

   private static final class NGEmFhmZdm {
      private int faleRvNtON;
      private int layers;
      private byte[] ffAyRyaIRe = new byte[0];
      private byte[] fWaZskhbcs = new byte[0];
      private int[] fBBjAEywgd = new int[0];
      private int queued;
      private int[] fLPAsnPNud = new int[0];
      byte[] fuClExbXYb;

      void reset(int var1, int var2) {
         this.fuClExbXYb = null;
         this.faleRvNtON = var1;
         this.layers = var2;
         int var3 = var1 * var1 * var2;
         if (this.ffAyRyaIRe.length < var3) {
            this.ffAyRyaIRe = new byte[var3];
            this.fWaZskhbcs = new byte[var3];
            this.fBBjAEywgd = new int[var3];
         } else {
            Arrays.fill(this.ffAyRyaIRe, 0, var3, (byte)0);
            Arrays.fill(this.fWaZskhbcs, 0, var3, (byte)0);
         }

         this.queued = 0;
      }

      void mcQtbosLJP(int var1, int var2, int var3, int var4, int var5) {
         int var6 = (var2 * this.faleRvNtON + var3) * this.faleRvNtON + var1;
         this.ffAyRyaIRe[var6] = (byte)var4;
         if (var5 > 0) {
            this.fWaZskhbcs[var6] = (byte)var5;
            if (var5 > 1) {
               this.fBBjAEywgd[this.queued++] = var6;
            }
         }
      }

      void mXhJWIKbWg(int var1, int var2, int var3, int var4, int var5) {
         int var6 = (var2 * this.faleRvNtON + var3) * this.faleRvNtON + var1;
         this.ffAyRyaIRe[var6] = (byte)var4;
         if (var5 > this.fWaZskhbcs[var6]) {
            this.fWaZskhbcs[var6] = (byte)var5;
            if (var5 > 1) {
               this.fBBjAEywgd[this.queued++] = var6;
            }
         } else if (var5 == 0) {
            this.fWaZskhbcs[var6] = 0;
         }
      }

      byte mSdODTRAKw(int var1, int var2, int var3) {
         return this.fWaZskhbcs[(var2 * this.faleRvNtON + var3) * this.faleRvNtON + var1];
      }

      byte[] mcmhKAydbb() {
         int var1 = this.faleRvNtON;
         int var2 = var1 * var1;
         int var3 = var2 * this.layers;
         byte[] var4 = Arrays.copyOf(this.fWaZskhbcs, var3);
         Arrays.fill(this.fWaZskhbcs, 0, var3, (byte)0);
         this.queued = 0;
         int[] var5 = this.fLPAsnPNud.length >= var2 ? this.fLPAsnPNud : (this.fLPAsnPNud = new int[var2]);

         for (int var6 = 0; var6 < var2; var6++) {
            int var7;
            for (var7 = this.layers - 1; var7 >= 0; var7--) {
               int var8 = var7 * var2 + var6;
               if (this.ffAyRyaIRe[var8] != 0) {
                  break;
               }

               this.fWaZskhbcs[var8] = 15;
            }

            var5[var6] = var7 + 1;
         }

         for (int var11 = 0; var11 < var2; var11++) {
            int var12 = var11 % var1;
            int var13 = var11 / var1;
            int var9 = var5[var11];
            if (var12 > 0) {
               var9 = Math.max(var9, var5[var11 - 1]);
            }

            if (var12 < var1 - 1) {
               var9 = Math.max(var9, var5[var11 + 1]);
            }

            if (var13 > 0) {
               var9 = Math.max(var9, var5[var11 - var1]);
            }

            if (var13 < var1 - 1) {
               var9 = Math.max(var9, var5[var11 + var1]);
            }

            for (int var10 = var5[var11]; var10 < Math.min(this.layers, Math.max(var9, var5[var11] + 1)); var10++) {
               this.fBBjAEywgd[this.queued++] = var10 * var2 + var11;
            }
         }

         return var4;
      }

      void msKbcTlILl() {
         int var1 = this.faleRvNtON;
         int var2 = var1 * var1;
         int var3 = var2 * this.layers;
         byte[] var4 = this.ffAyRyaIRe;
         byte[] var5 = this.fWaZskhbcs;
         int[] var6 = this.fBBjAEywgd;
         byte var7 = 0;
         int var8 = this.queued;
         int var9 = var6.length;

         while (var7 != var8) {
            int var10 = var6[var7];
            var7 = (byte)(var7 + 1 == var9 ? 0 : var7 + 1);
            byte var11 = var5[var10];
            if (var11 > 1) {
               int var12 = var10 % var1;
               int var13 = var10 / var1 % var1;

               for (int var14 = 0; var14 < 6; var14++) {
                  int var15;
                  if (var14 == 0) {
                     if (var12 == 0) {
                        continue;
                     }

                     var15 = var10 - 1;
                  } else if (var14 == 1) {
                     if (var12 == var1 - 1) {
                        continue;
                     }

                     var15 = var10 + 1;
                  } else if (var14 == 2) {
                     if (var13 == 0) {
                        continue;
                     }

                     var15 = var10 - var1;
                  } else if (var14 == 3) {
                     if (var13 == var1 - 1) {
                        continue;
                     }

                     var15 = var10 + var1;
                  } else if (var14 == 4) {
                     if (var10 < var2) {
                        continue;
                     }

                     var15 = var10 - var2;
                  } else {
                     if (var10 + var2 >= var3) {
                        continue;
                     }

                     var15 = var10 + var2;
                  }

                  int var16 = var11 - Math.max(1, var4[var15]);
                  if (var16 > var5[var15]) {
                     var5[var15] = (byte)var16;
                     if (var16 > 1) {
                        var6[var8] = var15;
                        var8 = var8 + 1 == var9 ? 0 : var8 + 1;
                     }
                  }
               }
            }
         }
      }
   }

   public interface NGIukrtRsk {
      boolean wants(int var1, int var2);
   }

   public interface NKiNYVwCAe {
      void fill(CsHtdNXnNq var1, int var2, int var3, BlockState[] var4);
   }

   public interface NPyjxCavHa {
      Holder<Biome> at(int var1, int var2);
   }

   private record NSYNlJZebd(int originX, int originZ, int width, int stride) {
   }

   private static final class NVNkrdbwiY {
      CnCVulQCBb.NSYNlJZebd id;
      int columns;
      CnCVulQCBb.NvmDbRmjRM[] kept;
      CnCVulQCBb.NvmDbRmjRM[] fEvoABcGsA;

      int index(int var1, int var2) {
         if (this.id == null) {
            return -1;
         }

         int var3 = (var1 - this.id.originX()) / this.id.stride();
         int var4 = (var2 - this.id.originZ()) / this.id.stride();
         return var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns ? var4 * this.columns + var3 : -1;
      }
   }

   private static final class NdeZvuenFO<T> {
      private final CnCVulQCBb.NkxEqMInAS<T>[] fyLAxrYpXw;

      NdeZvuenFO(int var1, int var2) {
         this.fyLAxrYpXw = new CnCVulQCBb.NkxEqMInAS[var1];

         for (int var3 = 0; var3 < var1; var3++) {
            this.fyLAxrYpXw[var3] = new CnCVulQCBb.NkxEqMInAS<>(Math.max(16, var2));
         }
      }

      private CnCVulQCBb.NkxEqMInAS<T> mcFUYpGJeS(long var1) {
         long var3 = var1 * -7046029254386353131L;
         return this.fyLAxrYpXw[(int)(var3 >>> 59) & this.fyLAxrYpXw.length - 1];
      }

      T get(long var1) {
         return this.mcFUYpGJeS(var1).get(var1);
      }

      void mNCwcpqtbc(long var1, T var3) {
         this.mcFUYpGJeS(var1).mwJudDFvaR(var1, (T)var3);
      }
   }

   public static final class NjoENHVqyR {
      private int fPvZUYzkXC;
      private int fzVlVpmbSB;
      private int fuCObNvhaU;
      private int columns;
      private int border;
      private int fPMYcBVjrN;
      private int height;
      private BlockState[] blocks = new BlockState[0];
      private byte[] fxpQXFaOqK = new byte[0];
      private final CyzKOxcDvQ fjmPNdVynZ = new CyzKOxcDvQ();

      void reset(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.fPvZUYzkXC = var1;
         this.fzVlVpmbSB = var2;
         this.fuCObNvhaU = var3;
         this.columns = var4;
         this.border = var5;
         this.fPMYcBVjrN = var4 + 2 * var5;
         this.height = var6;
         int var7 = this.fPMYcBVjrN * this.fPMYcBVjrN * var6;
         if (this.blocks.length < var7) {
            this.blocks = new BlockState[var7];
            this.fxpQXFaOqK = new byte[var7];
         } else {
            Arrays.fill(this.fxpQXFaOqK, 0, var7, (byte)0);
         }
      }

      public int offset(int var1, int var2) {
         int var3 = Math.floorDiv(var1 - this.fPvZUYzkXC, this.fuCObNvhaU) + this.border;
         int var4 = Math.floorDiv(var2 - this.fzVlVpmbSB, this.fuCObNvhaU) + this.border;
         return (var4 * this.fPMYcBVjrN + var3) * this.height;
      }

      public void mNsULsCiJM(int var1, int var2, BlockState[] var3) {
         System.arraycopy(this.blocks, this.offset(var1, var2), var3, 0, this.height);
      }

      public byte[] mfEVCSmMiZ() {
         return this.fjmPNdVynZ.mFTwRzCiwb();
      }

      private void mwceZsfzsh() {
         CyzKOxcDvQ var1 = this.fjmPNdVynZ;
         int var2 = this.height;
         var1.reset(this.fPMYcBVjrN, var2);

         for (int var3 = 0; var3 < this.fPMYcBVjrN * this.fPMYcBVjrN; var3++) {
            for (int var4 = 0; var4 < var2; var4++) {
               BlockState var5 = this.blocks[var3 * var2 + var4];
               if (var5 != null) {
                  var1.mYPGxaFWSn(var3, var4, var5.getLightDampening(), var5.getLightEmission());
               } else if (this.fxpQXFaOqK[var3 * var2 + var4] > 1) {
                  var1.mYPGxaFWSn(var3, var4, 0, this.fxpQXFaOqK[var3 * var2 + var4]);
               }
            }
         }

         var1.muwnoalpts(this.fuCObNvhaU);
      }
   }

   private static final class NkxEqMInAS<T> {
      private final Long2ObjectLinkedOpenHashMap<T> fqBEcLMyaM = new Long2ObjectLinkedOpenHashMap();
      private int frvGYctLjJ;
      private long fJnDCsRudS;
      private long ftVyEwLQMC;
      private long fazCsqRCIc;
      private final LongOpenHashSet fitcYXbVbR = new LongOpenHashSet();

      NkxEqMInAS(int var1) {
         this.frvGYctLjJ = var1;
      }

      synchronized void mRUbdTtDsM(int var1) {
         this.frvGYctLjJ = var1;

         while (this.fqBEcLMyaM.size() > var1) {
            long var2 = this.fqBEcLMyaM.firstLongKey();
            this.fqBEcLMyaM.removeFirst();
            if (this.fitcYXbVbR.size() < 1000000) {
               this.fitcYXbVbR.add(var2);
            }
         }
      }

      synchronized boolean mFYeRtssZX(long var1) {
         return this.fqBEcLMyaM.remove(var1) != null;
      }

      synchronized T get(long var1) {
         Object var3 = this.fqBEcLMyaM.getAndMoveToLast(var1);
         if (var3 == null) {
            this.fJnDCsRudS++;
         }

         return (T)var3;
      }

      synchronized void mwJudDFvaR(long var1, T var3) {
         if (this.fqBEcLMyaM.containsKey(var1)) {
            this.fazCsqRCIc++;
         } else if (this.fitcYXbVbR.remove(var1)) {
            this.ftVyEwLQMC++;
         }

         this.fqBEcLMyaM.putAndMoveToLast(var1, var3);

         while (this.fqBEcLMyaM.size() > this.frvGYctLjJ) {
            long var4 = this.fqBEcLMyaM.firstLongKey();
            this.fqBEcLMyaM.removeFirst();
            if (this.fitcYXbVbR.size() < 1000000) {
               this.fitcYXbVbR.add(var4);
            }
         }
      }

      synchronized int mqVQkOvBSa() {
         return this.fqBEcLMyaM.size();
      }

      synchronized String stats() {
         return this.ftVyEwLQMC + " remade, " + this.fazCsqRCIc + " raced";
      }
   }

   private record NvmDbRmjRM(int[] tops, BlockState[] states) {
      static CnCVulQCBb.NvmDbRmjRM of(BlockState[] var0) {
         int var1 = 0;

         for (int var2 = 0; var2 < var0.length; var2++) {
            if (var2 == 0 || var0[var2] != var0[var2 - 1]) {
               var1++;
            }
         }

         int[] var6 = new int[var1];
         BlockState[] var3 = new BlockState[var1];
         int var4 = -1;

         for (int var5 = 0; var5 < var0.length; var5++) {
            if (var5 == 0 || var0[var5] != var0[var5 - 1]) {
               var3[++var4] = var0[var5];
            }

            var6[var4] = var5 + 1;
         }

         return new CnCVulQCBb.NvmDbRmjRM(var6, var3);
      }

      void into(BlockState[] var1) {
         int var2 = 0;

         for (int var3 = 0; var3 < this.tops.length; var3++) {
            int var4 = Math.min(this.tops[var3], var1.length);
            BlockState var5 = this.states[var3];

            while (var2 < var4) {
               var1[var2++] = var5;
            }
         }

         while (var2 < var1.length) {
            var1[var2++] = null;
         }
      }
   }
}
