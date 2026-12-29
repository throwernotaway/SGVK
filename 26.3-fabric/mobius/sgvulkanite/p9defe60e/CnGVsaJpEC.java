package mobius.sgvulkanite.p9defe60e;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.Supplier;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.p3e22e553.CSguGGThgt;
import mobius.seedgen.p3e22e553.CUrHCDIWly;
import mobius.seedgen.p3e22e553.CbYYtQCeyd;
import mobius.seedgen.p3e22e553.ClGzyzFDqt;
import mobius.seedgen.p3e22e553.CmcpKDhWuF;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.seedgen.p3e22e553.CGuRROLzxf.NjHhJotulO;
import mobius.seedgen.p3e22e553.CSguGGThgt.NRdwrsPYnI;
import mobius.seedgen.p3e22e553.CSguGGThgt.NtspmvvbTh;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NTlDtetjKA;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NoUjofjHKi;
import mobius.seedgen.p3e22e553.CbYYtQCeyd.NEOlHymCpT;
import mobius.seedgen.p3e22e553.CbYYtQCeyd.NHoXMwxlTG;
import mobius.seedgen.p3e22e553.CbYYtQCeyd.NQuNwYmZZU;
import mobius.seedgen.p3e22e553.CbYYtQCeyd.NRYgsTuYHw;
import mobius.seedgen.p3e22e553.CbYYtQCeyd.NusUxPTGBL;
import mobius.seedgen.p3e22e553.ClGzyzFDqt.NyZRFbJxgG;
import mobius.seedgen.p3e22e553.CmcpKDhWuF.NKsQsAJLgZ;
import mobius.seedgen.p3e22e553.CmcpKDhWuF.NoMJdZqMJx;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.BlockIds;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.pd4f252d9.CqbaioZOlu;
import mobius.sgvulkanite.pf1225590.CCIkTFzDrV;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.DebugLevelSource;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CnGVsaJpEC implements ChVQZCTouP {
   private static final Logger foDYZplrim = LoggerFactory.getLogger("SGVulkanite");
   private static final int fVxAIWDxAd = 15;
   private final ServerLevel level;
   private final ChunkGenerator generator;
   private final RandomState random;
   private final BiomeSource biomeSource;
   private final Sampler sampler;
   private final long seed;
   private final @Nullable CzXCffAHeR tellus;
   private final @Nullable CEMTNVfhcq tellusTiles;
   private final @Nullable CvlNxrUdEG tellusOsm;
   private final @Nullable ChUOfnxTLB tellusData;
   private final @Nullable CESMOsnROB bigGlobe;
   private final @Nullable CZMogSKtzr bigGlobeTrees;
   private final @Nullable CIlKPIUPlv alpina;
   private final @Nullable CPchoBZGqD beta;
   private final ThreadLocal<float[]> alpinaHeights = new ThreadLocal<>();
   private final Map<Holder<Biome>, Map<List<BlockState>, AtomicInteger>> alpinaSurfaces = new ConcurrentHashMap<>();
   private final ThreadLocal<short[]> alpinaWater = new ThreadLocal<>();
   private final @Nullable CUrHCDIWly decoration;
   private final Map<Long, NTlDtetjKA> decorated = Collections.synchronizedMap(new LinkedHashMap<Long, NTlDtetjKA>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, NTlDtetjKA> var1) {
         return this.size() > 1024;
      }
   });
   private static final int fDxHLDYlzm = 1024;
   private final ThreadLocal<CnGVsaJpEC.NJbYtbmNWU> decorationGround = ThreadLocal.withInitial(() -> new CnGVsaJpEC.NJbYtbmNWU());
   private final ThreadLocal<BlockState[]> decorBlocks = new ThreadLocal<>();
   private volatile @Nullable Map<String, CnGVsaJpEC.NuBguqsGuX> alpinaTrees;
   private final Map<Holder<Biome>, CnGVsaJpEC.NCWUnLostn> alpinaCrowns = new ConcurrentHashMap<>();
   private final CnGVsaJpEC.NCWUnLostn alpinaCrownsAll = new CnGVsaJpEC.NCWUnLostn();
   private static final Map<String, Map<Holder<Biome>, BlockState[]>> fPTxrLYFPm = new ConcurrentHashMap<>();
   private final Map<Holder<Biome>, BlockState[]> surfaces;
   private final ThreadLocal<NHoXMwxlTG> canopies = ThreadLocal.withInitial(NHoXMwxlTG::new);
   private final boolean heightsOnly;
   private static final Set<String> fNLSPUSGUK = ConcurrentHashMap.newKeySet();
   private static final double fZIMrgqQxa = 3.0;
   public static final double HOPELESS_MILLIS = 30.0;
   private static final Map<String, Double> fXZdOHUeCa = new ConcurrentHashMap<>();
   private static final Map<ChunkGenerator, Boolean> fMoZjNFBHR = Collections.synchronizedMap(new WeakHashMap<>());
   private final Map<Holder<Biome>, Long> unknown = new ConcurrentHashMap<>();
   private final Map<Holder<Biome>, long[]> tried = new ConcurrentHashMap<>();
   private final ThreadLocal<CnGVsaJpEC.NMYClTYNet> treeGround = ThreadLocal.withInitial(() -> new CnGVsaJpEC.NMYClTYNet());
   private final @Nullable NRdwrsPYnI flatStructures;
   private final ThreadLocal<List<NtspmvvbTh>> flatPieces = ThreadLocal.withInitial(ArrayList::new);
   private final ThreadLocal<BlockState[]> flatBlocks = new ThreadLocal<>();
   public static volatile int @Nullable [] drewStructure;
   private static volatile boolean fbsqHNopXE;
   private static final long feEHXJwgFt = 5000L;
   private final ConcurrentLinkedQueue<long[]> osmRemakes = new ConcurrentLinkedQueue<>();
   private final Set<Long> osmIncomplete = ConcurrentHashMap.newKeySet();
   private final Set<Long> osmRemakeAsked = ConcurrentHashMap.newKeySet();
   private static final ThreadLocal<Boolean> fleXZDdLZs = ThreadLocal.withInitial(() -> false);
   private static final int fOOehubTmD = 80;
   private static final int feGeYlwEJc = 16;
   private static final int fUvshAIjbd = 64;
   public static final AtomicLongArray DECORATION_TIMES = new AtomicLongArray(2);
   private volatile boolean drewAny;
   private static final int ffTzHPbZzD = 8;
   private final ThreadLocal<CnGVsaJpEC.NRiNrkhTSa> farCells = ThreadLocal.withInitial(CnGVsaJpEC.NRiNrkhTSa::new);
   public static final AtomicLongArray FAR_TIMES = new AtomicLongArray(4);
   public static final AtomicLongArray TELLUS_TIMES = new AtomicLongArray(5);
   private static final boolean fHrfSgMLSJ = "learn".equals(System.getProperty("sgvulkanite.views"));
   private int treeReach = 8;
   private final int cellSize;
   private final ThreadLocal<CnGVsaJpEC.NSAbXMPGbR> cellTrees = ThreadLocal.withInitial(CnGVsaJpEC.NSAbXMPGbR::new);
   private final Map<Holder<Biome>, CnGVsaJpEC.NuBguqsGuX> shapes = new ConcurrentHashMap<>();
   private static final long[] fpTCsbFQTx = new long[24];
   private static final int ftJQZyJBJH;
   public static final ConcurrentLinkedQueue<int[]> TINTS_SEEN;

   private static @Nullable CvlNxrUdEG osmOf(ChunkGenerator var0) {
      if ("false".equals(System.getProperty("sgvulkanite.tellusosm"))) {
         return null;
      }

      try {
         return CvlNxrUdEG.of(var0);
      } catch (LinkageError | RuntimeException var2) {
         foDYZplrim.info("SGVK D0136 {}", var2.toString());
         return null;
      }
   }

   private CnGVsaJpEC(ServerLevel var1, ChunkGenerator var2, boolean var3) {
      this.heightsOnly = var3;
      this.level = var1;
      this.generator = var2;
      this.random = var1.getChunkSource().randomState();
      this.biomeSource = var2.getBiomeSource();
      this.sampler = CwNwAzyQpf.mrkrzahnkA(this.random);
      this.seed = var1.getSeed();
      this.tellus = CzXCffAHeR.of(var2);
      this.bigGlobe = CESMOsnROB.of(var2);
      this.bigGlobeTrees = this.bigGlobe != null
            && this.bigGlobe.readsTrees()
            && var1.dimension() == Level.OVERWORLD
            && !"false".equals(System.getProperty("sgvulkanite.bigglobetrees"))
         ? new CZMogSKtzr(var1, var2, this.bigGlobe)
         : null;
      this.alpina = CIlKPIUPlv.of(var2);
      this.beta = CPchoBZGqD.of(var2, var1.getSeed());
      this.decoration = this.alpina != null && this.alpina.decorates() && !"false".equals(System.getProperty("sgvulkanite.alpinadecor"))
         ? new CUrHCDIWly(
            var1,
            var2,
            "false".equals(System.getProperty("sgvulkanite.alpinavanilla"))
               ? Set.of()
               : Set.of(Decoration.VEGETAL_DECORATION.ordinal(), Decoration.TOP_LAYER_MODIFICATION.ordinal())
         )
         : null;
      this.flatStructures = var2 instanceof FlatLevelSource ? CSguGGThgt.readAll(var1, var2) : null;
      this.tellusTiles = this.tellus != null && !"false".equals(System.getProperty("sgvulkanite.tellustiles")) ? CEMTNVfhcq.of(var2) : null;
      if (this.tellusTiles != null) {
         this.tellusTiles.relief = this.tellus;
      }

      this.tellusOsm = this.tellus == null ? null : osmOf(var2);
      this.tellusData = this.tellus == null ? null : new ChUOfnxTLB(this::tellusBuild, 8);
      this.cellSize = this.tellus == null ? 5 : this.tellus.cellSize();
      this.surfaces = fPTxrLYFPm.computeIfAbsent(mqGjiKLGOV(var1), var0 -> new ConcurrentHashMap<>());
      if (this.tellus != null && this.tellus.hasTrees()) {
         try {
            CygqBurAyQ.read(var1.registryAccess(), this.biomeSource.possibleBiomes(), var1.getMinY(), var1.getMaxY(), var2.getSeaLevel() + 8, var2, var1);
         } catch (RuntimeException | LinkageError var5) {
            foDYZplrim.warn("SGVulkanite could not read the tree shapes of {}", var1.dimension().identifier(), var5);
         }

         this.mPgjLmSZDz();
      }
   }

   private static String mqGjiKLGOV(ServerLevel var0) {
      return var0.getSeed() + "/" + var0.dimension().identifier() + CqbaioZOlu.generatorTag(var0);
   }

   public static boolean learned(ServerLevel var0) {
      return fNLSPUSGUK.contains(mqGjiKLGOV(var0));
   }

   public static void markLearned(ServerLevel var0) {
      fNLSPUSGUK.add(mqGjiKLGOV(var0));
   }

   public static @Nullable CnGVsaJpEC tryCreate(ServerLevel var0) {
      return tryCreate(var0, false);
   }

   public static @Nullable CnGVsaJpEC tryCreate(ServerLevel var0, boolean var1) {
      ChunkGenerator var2 = var0.getChunkSource().getGenerator();
      if (var2 instanceof DebugLevelSource) {
         return null;
      }

      boolean var3 = false;
      if (var2 instanceof NoiseBasedChunkGenerator) {
         if (var2.getClass() == NoiseBasedChunkGenerator.class || !var1 && !reshapesCached(var0, var2) && !CCIkTFzDrV.mXMjAoczYp(var0)) {
            return null;
         }

         var3 = true;
      }

      if (!mOTSSsTBtP(var0, var2)) {
         foDYZplrim.info("SGVK D0137 {} {}", var0.dimension().identifier(), var2.getClass().getName());
         return null;
      }

      if (CzXCffAHeR.of(var2) == null && CESMOsnROB.of(var2) == null && CIlKPIUPlv.of(var2) == null) {
         double var4 = mnhfUfYikl(var0, var2);
         fXZdOHUeCa.put(mqGjiKLGOV(var0), var4);
         if (var4 > 30.0 || var4 > 3.0 && !CzRShCTCjI.mgcWUMYXrH(var0)) {
            String var6 = var2.getClass().getSimpleName();
            WorldgenCompat.standDown(
               var0.dimension(),
               var4 > 30.0
                  ? String.format(
                     Locale.ROOT,
                     "%s works but takes %.0f ms per column (about %d minutes per far LOD tile), too slow to draw from",
                     var6,
                     var4,
                     Math.max(1L, Math.round(var4 * 32.0 * 32.0 / 60000.0))
                  )
                  : String.format(Locale.ROOT, "%s works but takes %.1f ms per column, slow to draw from", var6, var4)
            );
            return null;
         }
      }

      CqbaioZOlu.apply(var0);
      foDYZplrim.info(
         "SGVK D0138 {} {} {}",
         new Object[]{
            var0.dimension().identifier(),
            var2.getClass().getName(),
            CzXCffAHeR.of(var2) != null
               ? ", the ground from tellus' map data"
               : (CIlKPIUPlv.of(var2) != null ? ", far out from terra alpinas mountains before erosion" : "")
         }
      );
      return new CnGVsaJpEC(var0, var2, var3);
   }

   public static double measuredMillis(ServerLevel var0) {
      return fXZdOHUeCa.getOrDefault(mqGjiKLGOV(var0), 0.0);
   }

   private static double mnhfUfYikl(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.getChunkSource().randomState();
      long var3 = System.nanoTime();
      int var5 = 0;

      for (int var6 = 0; var6 < 8; var6++) {
         try {
            CHfMxHHZMX.mlkrJPnbnK(var1, 40000 + var6 * 1000, -30000 + var6 * 2000, Types.WORLD_SURFACE_WG, var0, var2);
         } catch (RuntimeException var8) {
         }

         var5++;
      }

      return (System.nanoTime() - var3) / 1000000.0 / var5;
   }

   public static boolean reshapesCached(ServerLevel var0, ChunkGenerator var1) {
      return fMoZjNFBHR.computeIfAbsent(var1, var1x -> mMAVhVNQtJ(var0, var1x));
   }

   private static boolean mMAVhVNQtJ(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.getChunkSource().randomState();
      BlockPos var3 = var0.getRespawnData().pos();
      int var4 = 0;
      int var5 = 0;

      for (int var6 = -3; var6 <= 3; var6++) {
         for (int var7 = -3; var7 <= 3; var7++) {
            int var8 = var3.getX() + var6 * 48 + 5;
            int var9 = var3.getZ() + var7 * 48 + 5;

            try {
               int var10 = CHfMxHHZMX.mlkrJPnbnK(var1, var8, var9, Types.OCEAN_FLOOR_WG, var0, var2);
               NoiseColumn var11 = CHfMxHHZMX.mqZVxULNvP(var1, var8, var9, var0, var2);
               int var12 = var0.getMinY();

               for (int var13 = var0.getMaxY() - 1; var13 >= var0.getMinY(); var13--) {
                  BlockState var14 = var11.getBlock(var13);
                  if (!var14.isAir() && var14.getFluidState().isEmpty()) {
                     var12 = var13 + 1;
                     break;
                  }
               }

               var5++;
               if (Math.abs(var10 - var12) > 2) {
                  var4++;
               }
            } catch (RuntimeException var15) {
               return false;
            }
         }
      }

      return var4 * 10 > var5;
   }

   private static boolean mOTSSsTBtP(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.getChunkSource().randomState();

      for (int var3 = -3; var3 <= 3; var3++) {
         for (int var4 = -3; var4 <= 3; var4++) {
            try {
               NoiseColumn var5 = CHfMxHHZMX.mqZVxULNvP(var1, var3 * 64 + 8, var4 * 64 + 8, var0, var2);

               for (int var6 = var0.getMinY(); var6 < var0.getMaxY(); var6 += 4) {
                  if (!var5.getBlock(var6).isAir()) {
                     return true;
                  }
               }
            } catch (RuntimeException var7) {
               return false;
            }
         }
      }

      return false;
   }

   public ServerLevel level() {
      return this.level;
   }

   public void useSurface(Holder<Biome> var1, BlockState var2, BlockState var3, boolean var4) {
      this.surfaces.put(var1, new BlockState[]{var2, var3, var4 ? var2 : null});
   }

   public boolean hasOwnGround() {
      return this.bigGlobe != null || this.isFlat();
   }

   public Map<Holder<Biome>, Long> unknownBiomes() {
      return this.unknown;
   }

   private void mCpkjMYwVR(Holder<Biome> var1, int var2, int var3) {
      if (!this.unknown.containsKey(var1) && !var1.is(Biomes.THE_VOID)) {
         long var4 = ChunkPos.pack(var2 >> 4, var3 >> 4);
         long[] var6 = this.tried.get(var1);
         if (var6 == null || var6[0] < 4L && Math.max(Math.abs(ChunkPos.getX(var6[1]) - (var2 >> 4)), Math.abs(ChunkPos.getZ(var6[1]) - (var3 >> 4))) >= 64) {
            this.tried.put(var1, new long[]{var6 == null ? 1L : var6[0] + 1L, var4});
            this.unknown.put(var1, var4);
         }
      }
   }

   private CESMOsnROB.NXGGvvOHIW mkOfeZACGd(int var1, int var2) {
      if (this.bigGlobe != null) {
         return this.bigGlobe.ground(this.level, var1, var2, this.level.getMinY(), this.level.getMaxY());
      }

      try {
         int var3 = CHfMxHHZMX.mlkrJPnbnK(this.generator, var1, var2, Types.OCEAN_FLOOR_WG, this.level, this.random);
         return CHfMxHHZMX.mlkrJPnbnK(this.generator, var1, var2, Types.WORLD_SURFACE_WG, this.level, this.random) > var3
            ? new CESMOsnROB.NXGGvvOHIW(Integer.MIN_VALUE, null)
            : new CESMOsnROB.NXGGvvOHIW(
               var3, this.biomeSource.createResolver(this.sampler).getNoiseBiome(QuartPos.fromBlock(var1), QuartPos.fromBlock(var3), QuartPos.fromBlock(var2))
            );
      } catch (RuntimeException var4) {
         return new CESMOsnROB.NXGGvvOHIW(Integer.MIN_VALUE, null);
      }
   }

   public void remakeWith(Consumer<int[]> var1) {
      if (this.bigGlobeTrees != null) {
         this.bigGlobeTrees.remake = var1;
      }
   }

   public @Nullable NRdwrsPYnI flatStructures() {
      return this.flatStructures;
   }

   private int mnnjwNvrvH(List<NtspmvvbTh> var1, int var2, int var3, BlockState[] var4, int var5) {
      int var6 = Integer.MIN_VALUE;

      for (NtspmvvbTh var8 : var1) {
         if (var2 >= var8.minX() && var2 <= var8.maxX() && var3 >= var8.minZ() && var3 <= var8.maxZ()) {
            NoMJdZqMJx var9 = var8.capture().mVfcbKnWiv(0, var2 - var8.x(), var3 - var8.z());
            if (var9 != null) {
               for (NKsQsAJLgZ var13 : var9.spans()) {
                  for (int var14 = Math.max(var5, var8.y() + var13.bottom()); var14 < Math.min(var5 + var4.length, var8.y() + var13.top()); var14++) {
                     var4[var14 - var5] = var13.state();
                     var6 = Math.max(var6, var14);
                  }
               }
            }
         }
      }

      return var6;
   }

   public boolean growsOwnTrees() {
      return this.tellus != null && this.tellus.growsOwnTrees();
   }

   public boolean isTellus() {
      return this.tellus != null;
   }

   public @Nullable BlockState tellusTop(int var1, int var2, int var3, boolean var4) {
      BlockState[] var5 = this.tellus == null ? null : this.tellus.surface(var1, var2, var3, var4);
      return var5 == null ? null : var5[0];
   }

   @Override
   public String name() {
      return "the worlds own generator" + (this.tellus != null ? " (tellus)" : "");
   }

   @Override
   public boolean ready(CmsamUmyQE var1) {
      return this.tellusData == null || this.tellusData.mfGizXspcb(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE);
   }

   @Override
   public boolean askData(int var1, int var2, int var3, double var4) {
      return this.tellusData == null || this.tellusData.mqznnEwiyn(var1, var2, var3, var4);
   }

   @Override
   public boolean lastComplete() {
      if (fleXZDdLZs.get()) {
         fleXZDdLZs.set(false);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void remakes(LongConsumer var1) {
      long var2 = System.currentTimeMillis();

      long[] var4;
      while ((var4 = this.osmRemakes.peek()) != null && var4[1] <= var2) {
         this.osmRemakes.poll();
         this.osmRemakeAsked.remove(var4[0]);
         var1.accept(var4[0]);
      }
   }

   @Override
   public void close() {
      if (this.tellusData != null) {
         this.tellusData.close();
      }
   }

   @Override
   public boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
      return this.generateWith(var1, var2, var3);
   }

   public boolean generateWith(CmsamUmyQE var1, BlockIds var2, CvxQqsAFwj var3) {
      if (this.tellusData != null) {
         CEMTNVfhcq.NzHSVLMYBt var4 = this.tellusData.take(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE);
         if (var4 == null) {
            var4 = this.tellusBuild(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE);
         }

         long var5 = mOonsTkNAk(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE);
         boolean var7 = this.osmIncomplete.contains(var5);
         fleXZDdLZs.set(var7);
         if (var7 && this.osmRemakeAsked.add(var5)) {
            this.osmRemakes.add(new long[]{var5, System.currentTimeMillis() + 5000L});
         }

         if (var4 != null) {
            this.mlUsNVADsl(var1, var2, var3, var4);
         }

         return var4 != null;
      } else {
         return this.bigGlobe != null
            ? this.mvvkMKETWy(var1, var2, var3)
            : this.mhkWeYODWu(var1, var2, var3, (var1.frSateMnxE < 8 || this.isFlat()) && !this.heightsOnly);
      }
   }

   private CEMTNVfhcq.@Nullable NzHSVLMYBt tellusBuild(int var1, int var2, int var3) {
      CEMTNVfhcq.NzHSVLMYBt var4 = null;
      if (this.tellusTiles != null && var3 < 8) {
         var4 = this.tellusTiles.build(var1, var2, var3, 32);
         if (var4 == null && Thread.currentThread().isInterrupted()) {
            return null;
         }
      }

      if (var4 == null) {
         var4 = this.moWgmtrbZp(var1, var2, var3);
      }

      if (this.tellusOsm != null) {
         this.mlyyFebbnM(var4, var1, var2, var3);
      }

      if (this.tellus.hasTrees()) {
         this.mzJFZVGEYn(var4, var1, var2, var3);
      }

      return var4;
   }

   private void mlyyFebbnM(CEMTNVfhcq.NzHSVLMYBt var1, int var2, int var3, int var4) {
      if (this.tellusOsm.mLWprwptcD(var4)) {
         int[] var5 = new int[32];
         int[] var6 = new int[32];

         for (int var7 = 0; var7 < 32; var7++) {
            var5[var7] = var2 + var7 * var4 + (var4 >> 1);
            var6[var7] = var3 + var7 * var4 + (var4 >> 1);
         }

         long var8 = mOonsTkNAk(var2, var3, var4);

         CvlNxrUdEG.NAFJYhozEx var14;
         try {
            var14 = this.tellusOsm.apply(var5, var6, 32, var4, var1.ground(), var1.biome());
            if (CvlNxrUdEG.fnZaFfGUQg.get()[0]) {
               this.osmIncomplete.add(var8);
            } else {
               this.osmIncomplete.remove(var8);
            }
         } catch (RuntimeException | LinkageError var13) {
            if (!fbsqHNopXE) {
               fbsqHNopXE = true;
               foDYZplrim.warn("SGVulkanite could not ask tellus for its roads and buildings", var13);
            }

            return;
         }

         if (var14 != null) {
            for (int var10 = 0; var10 < 1024; var10++) {
               CvlNxrUdEG.NwydSaPwAT var11 = var14.buildings()[var10];
               if (var11 != null && var11.flJaNXciTs > 0) {
                  var1.building()[var10] = var11;
                  if (var14.flattened()[var10] != Integer.MIN_VALUE) {
                     var1.ground()[var10] = var14.flattened()[var10];
                     var1.water()[var10] = Integer.MIN_VALUE;
                  }
               } else {
                  BlockState var12 = var14.road()[var10];
                  if (var12 != null && var1.ground()[var10] != Integer.MIN_VALUE) {
                     if (var1.water()[var10] != Integer.MIN_VALUE) {
                        var1.ground()[var10] = Math.max(var1.ground()[var10], var1.water()[var10]);
                        var1.water()[var10] = Integer.MIN_VALUE;
                     }

                     var1.top()[var10] = var12;
                     var1.paved()[var10] = true;
                  }
               }
            }
         }
      }
   }

   private static long mOonsTkNAk(int var0, int var1, int var2) {
      int var3 = 32 * var2;
      return CuwVFBfMMU.mFoFIpMatv(Integer.numberOfTrailingZeros(var2), Math.floorDiv(var0, var3), Math.floorDiv(var1, var3));
   }

   private static long mOCfaLuiQp(int var0, int var1, int var2) {
      long var3 = var0 * -7046029254386353131L ^ var1 * -4417276706812531889L;
      var3 ^= var3 >>> 31;
      var3 *= -4658895280553007687L;
      int var5 = Math.floorDiv(var0 + (int)Math.floorMod((long)var3, (long)var2) - var2 / 2, var2);
      int var6 = Math.floorDiv(var1 + (int)Math.floorMod((long)(var3 >>> 24), (long)var2) - var2 / 2, var2);
      return (long)var5 << 32 | var6 & 4294967295L;
   }

   private static int cellX(long var0) {
      return (int)(var0 >> 32);
   }

   private static int cellZ(long var0) {
      return (int)var0;
   }

   private int mABTscpxGH(int var1, int var2, int var3, boolean var4) {
      int var5 = this.tellus.worldCover(var1, var2, var3);
      return var5 >= 0 ? var5 : (var4 ? 80 : this.tellus.coarseCover(var1, var2, var3));
   }

   private static long msElhDzJNp(long var0, boolean var2) {
      return var2 ? var0 ^ 144115188075855872L : var0;
   }

   private CnGVsaJpEC.NzajnPxKaT mTNaPpwFCG(long var1, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
      long var9 = msElhDzJNp(var1, var8 && !var7);
      CnGVsaJpEC.NzajnPxKaT var11 = this.farCells.get().at(var9, var6, var7);
      if (var11 != null) {
         return var11;
      }

      int var12 = cellX(var1) * var6 + var6 / 2;
      int var13 = cellZ(var1) * var6 + var6 / 2;
      int var14 = var7 ? 80 : this.mABTscpxGH(var12, var13, var6, var8);
      Holder var15 = var7 ? this.manbZHiIii(var13, this.mBxhQMKHOP() - var5) : this.tellus.coarseBiome(var12, var13, var14, false, false, var6);
      Holder var16 = var15 != null
         ? var15
         : this.biomeSource.createResolver(this.sampler).getNoiseBiome(QuartPos.fromBlock(var3), QuartPos.fromBlock(var5 + 1), QuartPos.fromBlock(var4));
      BlockState[] var17 = this.surfaces.get(var16);
      BlockState[] var18 = coverSurface(var14, var16, var7);
      BlockState[] var19 = var17 != null && var17[2] != null && !var7
         ? var17
         : (var18 != null ? var18 : coverSurface(mlCsreQoaH(var16) ? 60 : 10, var16, var7));
      boolean var20 = !var7 && var14 == 0 && var5 > this.mBxhQMKHOP() && var5 - this.mBxhQMKHOP() <= this.mtldrjXdNw() && this.tellus.maskSaysSea(var12, var13);
      var11 = new CnGVsaJpEC.NzajnPxKaT(var16, var19, var14, var20);
      this.farCells.get().muynrdeYge(var9, var6, var7, var11);
      return var11;
   }

   private int mBxhQMKHOP() {
      return this.generator.getSeaLevel();
   }

   private int mtldrjXdNw() {
      return Math.max(2, (int)Math.round(40.0 / this.tellus.metersPerBlock()));
   }

   private Holder<Biome> manbZHiIii(int var1, int var2) {
      double var3 = Math.abs(this.tellus.latitude(var1));
      boolean var5 = var2 * this.tellus.metersPerBlock() >= 200.0;
      ResourceKey var6 = var3 >= 75.0
         ? (var5 ? Biomes.DEEP_FROZEN_OCEAN : Biomes.FROZEN_OCEAN)
         : (
            var3 >= 58.0
               ? (var5 ? Biomes.DEEP_COLD_OCEAN : Biomes.COLD_OCEAN)
               : (var5 ? Biomes.DEEP_LUKEWARM_OCEAN : (var3 < 25.0 ? Biomes.WARM_OCEAN : Biomes.LUKEWARM_OCEAN))
         );
      return this.level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(var6);
   }

   private CEMTNVfhcq.NzHSVLMYBt moWgmtrbZp(int var1, int var2, int var3) {
      short var4 = 1024;
      int[] var5 = new int[var4];
      int[] var6 = new int[var4];
      int[] var7 = new int[var4];
      Holder[] var8 = new Holder[var4];
      BlockState[] var9 = new BlockState[var4];
      BlockState[] var10 = new BlockState[var4];
      int var11 = var3 >> 1;
      int var12 = farGrid(var3);
      int var13 = this.mBxhQMKHOP();
      int[] var14 = new int[var4];
      HashMap var15 = new HashMap();

      for (int var16 = 0; var16 < var4; var16++) {
         int var17 = var1 + (var16 & 31) * var3 + var11;
         int var18 = var2 + (var16 >> 5) * var3 + var11;
         int var19 = this.tellus.farHeight(var17, var18, var3);
         var19 = var19 == Integer.MIN_VALUE ? var19 : Math.min(var19, this.level.getMaxY());
         var14[var16] = var19;
         if (var19 != Integer.MIN_VALUE) {
            long var20 = mOCfaLuiQp(var17, var18, var12);
            boolean var22 = var19 <= var13;
            long var23 = msElhDzJNp(var20, var22);
            if (this.farCells.get().at(var23, var12, false) == null && !var15.containsKey(var23)) {
               int var25 = cellX(var20) * var12 + var12 / 2;
               int var26 = cellZ(var20) * var12 + var12 / 2;
               var15.put(var23, (Callable<>)() -> {
                  int var7x = this.mABTscpxGH(var25, var26, var12, var22);
                  if (var22 && (var7x == 0 || var7x == 80)) {
                     this.tellus.seaFloor(var25, var26, var13, var3);
                  }

                  return this.tellus.coarseBiome(var25, var26, var7x, false, false, var12);
               });
            }
         }
      }

      if (this.tellusData != null && var15.size() > 1) {
         this.tellusData.mxmykNymAw(List.copyOf(var15.values()));
      }

      for (int var27 = 0; var27 < var4; var27++) {
         int var28 = var1 + (var27 & 31) * var3 + var11;
         int var29 = var2 + (var27 >> 5) * var3 + var11;
         int var31 = var14[var27];
         if (var31 == Integer.MIN_VALUE) {
            var5[var27] = Integer.MIN_VALUE;
            var6[var27] = Integer.MIN_VALUE;
         } else {
            int var32 = var31;
            boolean var21 = var13 > var32;
            long var33 = mOCfaLuiQp(var28, var29, var12);
            CnGVsaJpEC.NzajnPxKaT var24 = this.mTNaPpwFCG(var33, var28, var29, var32, var12, false, var32 <= var13);
            if (var24.cover == 0 && var24.sea && var32 - var13 <= this.mtldrjXdNw() || var32 <= var13 && (var24.cover == 0 || var24.cover == 80)) {
               var21 = true;
               int var34 = this.tellus.seaFloor(var28, var29, var13, var3);
               var32 = var34 != Integer.MIN_VALUE ? var34 : (var32 < var13 ? var32 : var13 - this.tellus.seaDepth());
            }

            if (var21) {
               var24 = this.mTNaPpwFCG(var33, var28, var29, var32, var12, true, false);
            }

            var5[var27] = var32;
            var6[var27] = var21 ? var13 : Integer.MIN_VALUE;
            var7[var27] = var24.cover;
            var8[var27] = var24.biome;
            var9[var27] = var24.surface == null ? null : var24.surface[0];
            var10[var27] = var24.surface == null ? null : var24.surface[1];
         }
      }

      return new CEMTNVfhcq.NzHSVLMYBt(var5, var6, var7, var8, var9, var10);
   }

   private void mlUsNVADsl(CmsamUmyQE var1, BlockIds var2, CvxQqsAFwj var3, CEMTNVfhcq.NzHSVLMYBt var4) {
      BlockState var5 = Blocks.STONE.defaultBlockState();
      int var6 = var2.idFor(Blocks.WATER.defaultBlockState());
      boolean var7 = var1.frSateMnxE >= 8;
      int var8 = var1.frSateMnxE >> 1;

      for (int var9 = 0; var9 < 1024; var9++) {
         if (!var1.mRTSrzhtWT(var9)) {
            int var10 = var4.ground()[var9];
            if (var10 >= var1.minY) {
               int var11 = var1.fHkdkoLqPE + (var9 & 31) * var1.frSateMnxE + var8;
               int var12 = var1.frKRHudmzb + (var9 >> 5) * var1.frSateMnxE + var8;
               Holder var13 = var4.biome()[var9];
               int var14 = var3.mExieVgQEy(var13, var3.mlqIFTRVjG(var13), var11, var12);
               boolean var15 = var4.water()[var9] != Integer.MIN_VALUE;
               BlockState[] var16 = !var15 && !var4.paved()[var9] && var4.building()[var9] == null ? this.surfaces.get(var13) : null;
               BlockState var17 = var16 != null && var16[2] != null ? var16[0] : var4.top()[var9];
               BlockState var18 = var16 != null && var16[2] != null ? var16[1] : var4.filler()[var9];
               var1.mOWLyGFBsx(var9, var1.minY, var10 - 3, var2.idFor(var5), var14, 15);
               var1.mOWLyGFBsx(var9, Math.max(var1.minY, var10 - 3), var10, var2.idFor(var18 == null ? var5 : var18), var14, 15);
               var1.mOWLyGFBsx(var9, var10, var10 + 1, var2.idFor(var17 == null ? var5 : var17), var14, 15);
               if (var15) {
                  var1.mOWLyGFBsx(var9, var10 + 1, var4.water()[var9] + 1, var6, var14, 15);
               } else {
                  CvlNxrUdEG.NwydSaPwAT var19 = var4.building()[var9];
                  if (var19 != null) {
                     for (int var29 = 0; var29 < var19.flJaNXciTs; var29++) {
                        int var30 = Math.max(var10 + 1, var19.fjaXmraYRI[var29]);
                        int var31 = Math.min(var1.maxY, var19.fFmRaiEMeJ[var29] + 1);
                        if (var31 > var30) {
                           var1.mOWLyGFBsx(var9, var30, var31, var2.idFor(var19.fcvJmZxzfL[var29]), var14, 15);
                        }
                     }
                  } else {
                     NoMJdZqMJx var20 = var4.tree()[var9];
                     if (var20 != null) {
                        int var21 = var10 + 1;
                        int var22 = var4.treeBase()[var9];
                        if (var1.frSateMnxE >= 16) {
                           NKsQsAJLgZ[] var32 = var20.spans();
                           var1.mOWLyGFBsx(var9, var21, Math.min(var1.maxY, var22 + var20.top()), var2.idFor(var32[var32.length - 1].state()), var14, 15);
                        } else {
                           for (NKsQsAJLgZ var26 : var20.spans()) {
                              int var27 = Math.max(var21, var22 + var26.bottom());
                              int var28 = Math.min(var1.maxY, var22 + var26.top());
                              if (var28 > var27) {
                                 var1.mOWLyGFBsx(var9, var27, var28, var2.idFor(var26.state()), var14, 15);
                                 var21 = var28;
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

   private void mzJFZVGEYn(CEMTNVfhcq.NzHSVLMYBt var1, int var2, int var3, int var4) {
      int var5 = var4 >> 1;

      for (int var6 = 0; var6 < 1024; var6++) {
         int var7 = var1.ground()[var6];
         if (var7 != Integer.MIN_VALUE && var1.water()[var6] == Integer.MIN_VALUE && !var1.paved()[var6] && var1.building()[var6] == null) {
            int var8 = var2 + (var6 & 31) * var4 + var5;
            int var9 = var3 + (var6 >> 5) * var4 + var5;
            if (var4 >= 8) {
               this.mNUJtSRORP(var1, var6, var8, var9, var7);
            } else {
               this.msbmUTMNpQ(var1, var6, var8, var9, var2, var3, var4);
            }
         }
      }
   }

   private void mNUJtSRORP(CEMTNVfhcq.NzHSVLMYBt var1, int var2, int var3, int var4, int var5) {
      Holder var6 = var1.biome()[var2];
      if (var1.cover()[var2] == 10 && var6 != null) {
         CnGVsaJpEC.NuBguqsGuX var7 = this.shapes.get(var6);
         if (var7 != null) {
            long var8 = var3 * -7046029254386353131L ^ var4 * -4417276706812531889L ^ this.seed;
            var8 ^= var8 >>> 29;
            var8 *= -4658895280553007687L;
            var8 ^= var8 >>> 32;
            if (!((var8 >>> 11) * 1.110223E-16F >= var7.covered)) {
               CmcpKDhWuF var10 = var7.set.pick((var8 * -7723592293110705685L >>> 11) * 1.110223E-16F);
               int var11 = Math.max(1, var10.mvNbURTxcw());
               int var12 = (int)(var8 & 3L);
               NoMJdZqMJx var13 = null;

               for (int var14 = 0; var13 == null && var14 < 4; var14++) {
                  var8 = var8 * -4658895280553007687L + -7046029254386353131L;
                  var13 = var10.mVfcbKnWiv(
                     var12,
                     (int)Math.floorMod((long)(var8 >>> 8), (long)(2 * var11 + 1)) - var11,
                     (int)Math.floorMod((long)(var8 >>> 32), (long)(2 * var11 + 1)) - var11
                  );
               }

               if (var13 == null) {
                  var13 = var10.mVfcbKnWiv(var12, 0, 0);
               }

               if (var13 != null) {
                  var1.tree()[var2] = var13;
                  var1.treeBase()[var2] = var5 + 1;
               }
            }
         }
      }
   }

   private CnGVsaJpEC.NQckVaPKMB mvuzqlubMG(int var1, int var2, int var3) {
      return this.mwTKCQvgYQ(var1, var2, var3, this::mruPNAySFE);
   }

   private CnGVsaJpEC.NQckVaPKMB mwTKCQvgYQ(int var1, int var2, int var3, CnGVsaJpEC.NojiKkjWEB var4) {
      int var5 = 32 * var3;
      int var6 = var3 >> 1;
      int var7 = Math.floorDiv(var1, 16) - 1;
      int var8 = Math.floorDiv(var1 + var5 - 1, 16) + 1;
      int var9 = Math.floorDiv(var2, 16) - 1;
      int var10 = Math.floorDiv(var2 + var5 - 1, 16) + 1;
      ArrayList var11 = new ArrayList();

      for (int var12 = var9; var12 <= var10; var12++) {
         for (int var13 = var7; var13 <= var8; var13++) {
            var11.add(var4.at(var13, var12));
         }
      }

      CnGVsaJpEC.NQckVaPKMB var24 = new CnGVsaJpEC.NQckVaPKMB();
      int[] var25 = new int[1024];

      for (int var14 = 0; var14 < 2; var14++) {
         if (var14 == 1) {
            for (int var15 = 0; var15 < 1024; var15++) {
               var24.start[var15 + 1] = var24.start[var15] + var25[var15];
            }

            var24.fhQAHzPHfJ = new int[var24.start[1024]];
            var24.fqkzLfaFvE = new BlockState[var24.fhQAHzPHfJ.length];
            Arrays.fill(var25, 0);
         }

         for (NTlDtetjKA var16 : var11) {
            for (int var17 = 0; var17 < var16.positions().length; var17++) {
               long var18 = var16.positions()[var17];
               int var20 = BlockPos.getX(var18) - var1 - var6;
               int var21 = BlockPos.getZ(var18) - var2 - var6;
               if (var20 >= 0 && var21 >= 0 && var20 < var5 && var21 < var5 && var20 % var3 == 0 && var21 % var3 == 0) {
                  int var22 = var21 / var3 << 5 | var20 / var3;
                  if (var14 == 1) {
                     int var23 = var24.start[var22] + var25[var22];
                     var24.fhQAHzPHfJ[var23] = BlockPos.getY(var18);
                     var24.fqkzLfaFvE[var23] = var16.states()[var17];
                  }

                  var25[var22]++;
               }
            }
         }
      }

      return var24;
   }

   private NTlDtetjKA mruPNAySFE(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      NTlDtetjKA var5 = this.decorated.get(var3);
      if (var5 != null) {
         return var5;
      }

      long var6 = System.nanoTime();
      NTlDtetjKA var8 = this.decorate(var1, var2);
      DECORATION_TIMES.addAndGet(0, System.nanoTime() - var6);
      DECORATION_TIMES.incrementAndGet(1);
      this.decorated.put(var3, var8);
      return var8;
   }

   private NTlDtetjKA decorate(int var1, int var2) {
      CnGVsaJpEC.NJbYtbmNWU var3 = this.decorationGround.get();
      Sampler var4 = this.sampler;
      BiomeResolver var5 = this.biomeSource.createResolver(var4);
      HashSet var6 = new HashSet();

      for (int var7 = var2 - 1; var7 <= var2 + 1; var7++) {
         for (int var8 = var1 - 1; var8 <= var1 + 1; var8++) {
            for (int var9 = 0; var9 < 16; var9++) {
               int var10 = (var8 << 4) + (var9 & 3) * 4 + 2;
               int var11 = (var7 << 4) + (var9 >> 2) * 4 + 2;
               int var12 = var3.surface(Types.OCEAN_FLOOR_WG, var10, var11);
               var6.add(var5.getNoiseBiome(QuartPos.fromBlock(var10), QuartPos.fromBlock(var12), QuartPos.fromBlock(var11)));
            }
         }
      }

      NTlDtetjKA var15 = this.decoration
         .run(
            var1,
            var2,
            var3,
            var1x -> var5.getNoiseBiome(QuartPos.fromBlock(var1x.getX()), QuartPos.fromBlock(var1x.getY()), QuartPos.fromBlock(var1x.getZ())),
            var6,
            var3x -> this.alpina.decorate(var3x, this.level, var1, var2)
         );
      int var16 = 0;
      long[] var17 = var15.positions();
      BlockState[] var18 = var15.states();

      for (int var19 = 0; var19 < var17.length; var19++) {
         long var20 = var17[var19];
         int var14 = var3.surface(Types.OCEAN_FLOOR_WG, BlockPos.getX(var20), BlockPos.getZ(var20));
         if (BlockPos.getY(var20) >= var14 - 3) {
            var17[var16] = var20;
            var18[var16++] = var18[var19];
         }
      }

      this.mQtWckYMkP(var1, var2, var17, var18, var16, var3, var5);
      return var16 == var17.length ? var15 : new NTlDtetjKA(Arrays.copyOf(var17, var16), Arrays.copyOf(var18, var16));
   }

   private void mQtWckYMkP(int var1, int var2, long[] var3, BlockState[] var4, int var5, CnGVsaJpEC.NJbYtbmNWU var6, BiomeResolver var7) {
      BitSet var8 = new BitSet(256);

      for (int var9 = 0; var9 < var5; var9++) {
         long var10 = var3[var9];
         int var12 = BlockPos.getX(var10);
         int var13 = BlockPos.getZ(var10);
         if (var12 >> 4 == var1
            && var13 >> 4 == var2
            && (var4[var9].is(BlockTags.LOGS) || var4[var9].is(BlockTags.LEAVES))
            && BlockPos.getY(var10) > var6.surface(Types.OCEAN_FLOOR_WG, var12, var13) + 1) {
            var8.set((var13 & 15) << 4 | var12 & 15);
         }
      }

      Types var23 = Types.OCEAN_FLOOR_WG;

      for (int var24 = 0; var24 < 16; var24++) {
         int var11 = (var1 << 4) + (var24 & 3) * 4 + 1;
         int var25 = (var2 << 4) + (var24 >> 2) * 4 + 1;
         int var26 = var6.surface(var23, var11, var25);
         if (var6.surface(Types.WORLD_SURFACE_WG, var11, var25) <= var26) {
            double var14 = (var6.surface(var23, var11 + 2, var25) - var6.surface(var23, var11 - 2, var25)) / 4.0;
            double var16 = (var6.surface(var23, var11, var25 + 2) - var6.surface(var23, var11, var25 - 2)) / 4.0;
            double var18 = this.alpina.treeSoil(var6.at(var11, var26 - 1, var25))
               ? this.alpina.treeChance(var11, var25, var26, Math.sqrt(var14 * var14 + var16 * var16))
               : 0.0;
            int var20 = var8.get((var25 & 15) << 4 | var11 & 15) ? 1 : 0;
            Holder var21 = var7.getNoiseBiome(QuartPos.fromBlock(var11), QuartPos.fromBlock(var26), QuartPos.fromBlock(var25));
            CnGVsaJpEC.NCWUnLostn var22 = this.alpinaCrowns.computeIfAbsent(var21, var0 -> new CnGVsaJpEC.NCWUnLostn());
            var22.mgDgesButc(var18, var20);
            this.alpinaCrownsAll.mgDgesButc(var18, var20);
         }
      }
   }

   private double mhMPzVECPE(Holder<Biome> var1, double var2, CnGVsaJpEC.NuBguqsGuX var4) {
      CnGVsaJpEC.NCWUnLostn var5 = this.alpinaCrowns.get(var1);
      double var6 = var5 == null ? Double.NaN : var5.mqsKLNUJUr();
      if (Double.isNaN(var6)) {
         var6 = this.alpinaCrownsAll.mqsKLNUJUr();
      }

      return Double.isNaN(var6) ? 1.0 - Math.exp(-var2 * var4.covered) : Math.min(0.95, var2 * var6);
   }

   public @Nullable String alpinaTreeCheck(int[] var1) {
      if (this.alpina != null && this.decoration != null) {
         StringBuilder var2 = new StringBuilder();

         for (byte var3 = 0; var3 + 1 < var1.length; var3 += 2) {
            int var4 = 0;
            byte var5 = 0;
            int var6 = 0;
            int var7 = var1[var3] >> 4;
            int var8 = var1[var3 + 1] >> 4;

            for (int var9 = var8 - 3; var9 <= var8 + 3; var9++) {
               for (int var10 = var7 - 3; var10 <= var7 + 3; var10++) {
                  NTlDtetjKA var11 = this.mruPNAySFE(var10, var9);
                  BitSet var12 = new BitSet(256);
                  CnGVsaJpEC.NJbYtbmNWU var13 = this.decorationGround.get();

                  for (int var14 = 0; var14 < var11.positions().length; var14++) {
                     long var15 = var11.positions()[var14];
                     int var17 = BlockPos.getX(var15);
                     int var18 = BlockPos.getZ(var15);
                     if (var17 >> 4 == var10
                        && var18 >> 4 == var9
                        && (var11.states()[var14].is(BlockTags.LEAVES) || var11.states()[var14].is(BlockTags.LOGS))
                        && BlockPos.getY(var15) > var13.surface(Types.OCEAN_FLOOR_WG, var17, var18) + 1) {
                        var12.set((var18 & 15) << 4 | var17 & 15);
                     }
                  }

                  var4 += var12.cardinality();

                  for (int var31 = 0; var31 < 256; var31++) {
                     int var33 = (var10 << 4) + (var31 & 15);
                     int var16 = (var9 << 4) + (var31 >> 4);
                     int var37 = var13.surface(Types.OCEAN_FLOOR_WG, var33, var16) - 1;
                     var6++;
                     if (var13.surface(Types.WORLD_SURFACE_WG, var33, var16) - 1 <= var37) {
                        double var40 = (var13.surface(Types.OCEAN_FLOOR_WG, var33 + 8, var16) - var13.surface(Types.OCEAN_FLOOR_WG, var33 - 8, var16)) / 16.0;
                        double var20 = (var13.surface(Types.OCEAN_FLOOR_WG, var33, var16 + 8) - var13.surface(Types.OCEAN_FLOOR_WG, var33, var16 - 8)) / 16.0;
                        double var22 = Math.sqrt(var40 * var40 + var20 * var20);
                        Holder var24 = this.biomeSource.createResolver(this.sampler).getNoiseBiome(var33 >> 2, var37 + 1 >> 2, var16 >> 2);
                        BlockState[] var25 = new BlockState[]{var13.at(var33, var37, var16), null, null};
                        var5 += this.alpinaTreeColumn(var33, var16, var37, var24, var25, var22) != null ? 1 : 0;
                     }
                  }
               }
            }

            int var26 = 0;
            byte var27 = 0;
            int var28 = 0;
            int var29 = 0;
            HashSet var30 = new HashSet();
            CnGVsaJpEC.NJbYtbmNWU var32 = this.decorationGround.get();
            int var34 = this.alpina.treeCell();

            for (int var35 = Math.floorDiv(var8 - 3 << 4, var34); var35 <= Math.floorDiv((var8 + 4 << 4) - 1, var34); var35++) {
               for (int var38 = Math.floorDiv(var7 - 3 << 4, var34); var38 <= Math.floorDiv((var7 + 4 << 4) - 1, var34); var38++) {
                  int[] var41 = this.alpina.treeSpot(var38, var35);
                  int var19 = var32.surface(Types.OCEAN_FLOOR_WG, var41[0], var41[1]);
                  var26++;
                  if (var32.surface(Types.WORLD_SURFACE_WG, var41[0], var41[1]) <= var19 && this.alpina.treeSoil(var32.at(var41[0], var19 - 1, var41[1]))) {
                     double var44 = (var32.surface(Types.OCEAN_FLOOR_WG, var41[0] + 2, var41[1]) - var32.surface(Types.OCEAN_FLOOR_WG, var41[0] - 2, var41[1]))
                        / 4.0;
                     double var46 = (var32.surface(Types.OCEAN_FLOOR_WG, var41[0], var41[1] + 2) - var32.surface(Types.OCEAN_FLOOR_WG, var41[0], var41[1] - 2))
                        / 4.0;
                     var27 += this.alpina.spotRoll(var38, var35) < this.alpina.treeChance(var41[0], var41[1], var19, Math.sqrt(var44 * var44 + var46 * var46))
                        ? 1
                        : 0;
                  }
               }
            }

            for (int var36 = var8 - 3; var36 <= var8 + 3; var36++) {
               for (int var39 = var7 - 3; var39 <= var7 + 3; var39++) {
                  NTlDtetjKA var42 = this.mruPNAySFE(var39, var36);

                  for (int var43 = 0; var43 < var42.positions().length; var43++) {
                     long var45 = var42.positions()[var43];
                     int var47 = BlockPos.getX(var45);
                     int var23 = BlockPos.getZ(var45);
                     if (var47 >> 4 == var39
                        && var23 >> 4 == var36
                        && var42.states()[var43].is(BlockTags.LOGS)
                        && BlockPos.getY(var45) == var32.surface(Types.OCEAN_FLOOR_WG, var47, var23)) {
                        var28++;
                     }

                     if (var42.states()[var43].is(BlockTags.LEAVES)) {
                        var29++;
                        var30.add((long)var47 << 32 | var23 & 4294967295L);
                     }
                  }
               }
            }

            var2.append(
               String.format(
                  Locale.ROOT,
                  " | at %d %d: exact %.1f%%, far rule %.1f%%, spots %d passed %d stems %d, leaves %d in %d columns",
                  var1[var3],
                  var1[var3 + 1],
                  100.0 * var4 / var6,
                  100.0 * var5 / var6,
                  var26,
                  Integer.valueOf(var27),
                  var28,
                  var29,
                  var30.size()
               )
            );
         }

         return var2.toString();
      } else {
         return null;
      }
   }

   private void alpinaTree(
      CmsamUmyQE var1, BlockIds var2, int var3, int var4, int var5, int var6, Holder<Biome> var7, int var8, BlockState @Nullable [] var9, double var10
   ) {
      NoMJdZqMJx var12 = this.alpinaTreeColumn(var4, var5, var6, var7, var9, var10);
      if (var12 != null) {
         int var13 = var6 + 1;
         NKsQsAJLgZ[] var14 = var12.spans();
         if (var1.frSateMnxE >= 16) {
            var1.mOWLyGFBsx(var3, var13, Math.min(var1.maxY, var13 + var12.top()), var2.idFor(var14[var14.length - 1].state()), var8, 15);
         } else {
            int var15 = var13;

            for (NKsQsAJLgZ var19 : var14) {
               int var20 = Math.max(var15, var13 + var19.bottom());
               int var21 = Math.min(var1.maxY, var13 + var19.top());
               if (var21 > var20) {
                  var1.mOWLyGFBsx(var3, var20, var21, var2.idFor(var19.state()), var8, 15);
                  var15 = var21;
               }
            }
         }
      }
   }

   private @Nullable NoMJdZqMJx alpinaTreeColumn(int var1, int var2, int var3, Holder<Biome> var4, BlockState @Nullable [] var5, double var6) {
      if (var5 != null && this.alpina.treeSoil(var5[0])) {
         double var8 = this.alpina.treeChance(var1, var2, var3 + 1, var6);
         if (var8 <= 0.0) {
            return null;
         }

         Map var10 = this.mvOeSSAyUl();
         long var11 = var1 * -7046029254386353131L ^ var2 * -4417276706812531889L ^ this.seed ^ 25214903917L;
         var11 ^= var11 >>> 29;
         var11 *= -4658895280553007687L;
         var11 ^= var11 >>> 32;
         String var13 = this.alpina.treeKind(var4, var1, var3 + 1, var2, (var11 * -7723592293110705685L >>> 11) * 1.110223E-16F, var6);
         CnGVsaJpEC.NuBguqsGuX var14 = (CnGVsaJpEC.NuBguqsGuX)var10.get(var13);
         if (var14 != null && !((var11 >>> 11) * 1.110223E-16F >= this.mhMPzVECPE(var4, var8, var14))) {
            CmcpKDhWuF var15 = var14.set.pick((var11 * -2960836687051489901L >>> 11) * 1.110223E-16F);
            int var16 = Math.max(1, var15.mvNbURTxcw());
            int var17 = (int)(var11 & 3L);
            NoMJdZqMJx var18 = null;

            for (int var19 = 0; !woody(var18) && var19 < 6; var19++) {
               var11 = var11 * -4658895280553007687L + -7046029254386353131L;
               var18 = var15.mVfcbKnWiv(
                  var17,
                  (int)Math.floorMod((long)(var11 >>> 8), (long)(2 * var16 + 1)) - var16,
                  (int)Math.floorMod((long)(var11 >>> 32), (long)(2 * var16 + 1)) - var16
               );
            }

            return woody(var18) ? var18 : var15.mVfcbKnWiv(var17, 0, 0);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean woody(@Nullable NoMJdZqMJx var0) {
      if (var0 == null) {
         return false;
      }

      for (NKsQsAJLgZ var4 : var0.spans()) {
         if (var4.top() > 0 && (var4.state().is(BlockTags.LEAVES) || var4.state().is(BlockTags.LOGS))) {
            return true;
         }
      }

      return false;
   }

   private Map<String, CnGVsaJpEC.NuBguqsGuX> mvOeSSAyUl() {
      Map var1 = this.alpinaTrees;
      if (var1 != null) {
         return var1;
      }

      synchronized (this) {
         if (this.alpinaTrees != null) {
            return this.alpinaTrees;
         }

         long var3 = System.nanoTime();
         HashMap var5 = new HashMap();
         Holder var6 = (Holder)this.biomeSource.possibleBiomes().iterator().next();
         long[] var7 = Arrays.copyOf(fpTCsbFQTx, 12);
         int var8 = this.alpina.treeCell();

         for (String var10 : CIlKPIUPlv.TREE_KINDS) {
            NjHhJotulO var11;
            try {
               var11 = CygqBurAyQ.grownBy(
                  "terra alpina " + var10, var7, (var2, var3x) -> this.alpina.growTree(var2, var10, var3x), var6, this.generator, this.level
               );
            } catch (RuntimeException | LinkageError var22) {
               var11 = null;
            }

            if (var11 != null) {
               long var12 = 0L;

               for (CmcpKDhWuF var17 : var11.variants()) {
                  int var18 = var17.mvNbURTxcw();

                  for (int var19 = -var18; var19 <= var18; var19++) {
                     for (int var20 = -var18; var20 <= var18; var20++) {
                        var12 += woody(var17.mVfcbKnWiv(0, var19, var20)) ? 1L : 0L;
                     }
                  }
               }

               var5.put(var10, new CnGVsaJpEC.NuBguqsGuX(var11, (double)var12 / var11.variants().length / (var8 * var8)));
            }
         }

         if (this.decoration != null) {
            for (int[] var25 : this.alpina.forestSpots(4)) {
               for (int var26 = 0; var26 < 9; var26++) {
                  this.mruPNAySFE((var25[0] >> 4) + var26 % 3 - 1, (var25[1] >> 4) + var26 / 3 - 1);
               }
            }
         }

         foDYZplrim.info(
            "SGVK D0139 {} {} {}",
            new Object[]{var5.size(), (System.nanoTime() - var3) / 1000000L, String.format(Locale.ROOT, "%.2f", this.alpinaCrownsAll.mqsKLNUJUr())}
         );
         this.alpinaTrees = var5;
         return var5;
      }
   }

   private boolean mhkWeYODWu(CmsamUmyQE var1, BlockIds var2, CvxQqsAFwj var3, boolean var4) {
      int var5 = var1.frSateMnxE;
      int var6 = var5 >> 1;
      NHoXMwxlTG var7 = this.canopies.get();
      if (var4 && var5 < 8) {
         this.treeGround.get().begin(var1.fHkdkoLqPE, var1.frKRHudmzb, 32 * var5);
      }

      List var8 = this.flatPieces.get();
      var8.clear();
      if (this.flatStructures != null && var5 <= 8) {
         this.flatStructures.placementsIn(var1.fHkdkoLqPE, var1.frKRHudmzb, 32 * var5, var8);
         if (this.flatBlocks.get() == null) {
            this.flatBlocks.set(new BlockState[var1.maxY - var1.minY]);
         }
      }

      BlockState[] var9 = this.flatBlocks.get();
      float[] var10 = !var4 && this.alpina != null ? this.alpina.heights(var1.fHkdkoLqPE, var1.frKRHudmzb, var5) : null;
      this.alpinaHeights.set(var10);
      this.alpinaWater.set(var10 != null && var5 <= 64 ? this.alpina.lakes(var1.fHkdkoLqPE, var1.frKRHudmzb, var5, var10) : null);
      CnGVsaJpEC.NQckVaPKMB var11 = var4 && this.decoration != null && var5 < 8 ? this.mvuzqlubMG(var1.fHkdkoLqPE, var1.frKRHudmzb, var5) : null;
      BlockState[] var12 = var11 == null ? null : this.decorBlocks.get();
      if (var11 != null && var12 == null) {
         var12 = new BlockState[var1.maxY - var1.minY + 1];
         this.decorBlocks.set(var12);
      }

      for (int var13 = 0; var13 < 1024; var13++) {
         if (!var1.mRTSrzhtWT(var13)) {
            if (Thread.currentThread().isInterrupted()) {
               return false;
            }

            int var14 = var1.fHkdkoLqPE + (var13 & 31) * var5 + var6;
            int var15 = var1.frKRHudmzb + (var13 >> 5) * var5 + var6;
            if (!var4) {
               this.mBbhtdlBtj(var1, var2, var3, var13, var14, var15, var7);
            } else {
               NoiseColumn var16;
               try {
                  var16 = CHfMxHHZMX.mqZVxULNvP(this.generator, var14, var15, this.level, this.random);
               } catch (RuntimeException var31) {
                  continue;
               }

               int var17 = Integer.MIN_VALUE;

               for (int var18 = var1.maxY - 1; var18 >= var1.minY; var18--) {
                  if (!var16.getBlock(var18).isAir()) {
                     var17 = var18;
                     break;
                  }
               }

               if (var17 != Integer.MIN_VALUE) {
                  int var32 = var17;

                  while (var32 > var1.minY && !var16.getBlock(var32).getFluidState().isEmpty()) {
                     var32--;
                  }

                  boolean var19 = var32 < var17;
                  int var20 = var8.isEmpty() ? Integer.MIN_VALUE : this.mnnjwNvrvH(var8, var14, var15, var9, var1.minY);
                  Holder var21 = this.biomeSource
                     .createResolver(this.sampler)
                     .getNoiseBiome(QuartPos.fromBlock(var14), QuartPos.fromBlock(var32 + 1), QuartPos.fromBlock(var15));
                  if (this.beta != null) {
                     var21 = this.beta.injected(this.level, var21, QuartPos.fromBlock(var14), QuartPos.fromBlock(var32 + 1), QuartPos.fromBlock(var15), false);
                  }

                  int var22 = var3.mExieVgQEy(var21, var3.mlqIFTRVjG(var21), var14, var15);
                  BlockState[] var23 = this.surfaceAt(var21, var14, var15, var32, var19, var16.getBlock(var32));
                  if (this.alpina != null && !var16.getBlock(var32).isAir()) {
                     BlockState var24 = var16.getBlock(var32 - 1).isAir() ? var16.getBlock(var32) : var16.getBlock(var32 - 1);
                     this.alpinaSurfaces
                        .computeIfAbsent(var21, var0 -> new ConcurrentHashMap<>())
                        .computeIfAbsent(List.of(var16.getBlock(var32), var24), var0 -> new AtomicInteger())
                        .incrementAndGet();
                  }

                  int var33 = var23 == null ? var32 + 1 : var32 - 3;
                  int var25 = var1.minY;
                  BlockState var26 = var16.getBlock(var25);
                  int var27 = Math.max(var17, var20);
                  int var28 = Integer.MAX_VALUE;
                  if (var11 != null) {
                     for (int var29 = var11.start[var13]; var29 < var11.start[var13 + 1]; var29++) {
                        int var30 = var11.fhQAHzPHfJ[var29];
                        if (var30 >= var1.minY && var30 < var1.maxY) {
                           var12[var30 - var1.minY] = var11.fqkzLfaFvE[var29];
                           var28 = Math.min(var28, var30);
                           var27 = Math.max(var27, var30);
                        }
                     }
                  }

                  for (int var34 = var1.minY + 1; var34 <= var27 + 1; var34++) {
                     BlockState var35 = var34 > var27
                        ? null
                        : (
                           var34 >= var28 && var12[var34 - var1.minY] != null
                              ? var12[var34 - var1.minY]
                              : (
                                 var20 != Integer.MIN_VALUE && var9[var34 - var1.minY] != null
                                    ? var9[var34 - var1.minY]
                                    : (var34 >= var33 && var34 <= var32 ? (var34 == var32 ? var23[0] : var23[1]) : var16.getBlock(var34))
                              )
                        );
                     if (var35 != var26) {
                        if (var26 != null && !var26.isAir()) {
                           var1.mOWLyGFBsx(var13, var25, var34, var2.idFor(var26), var22, 15);
                        }

                        var25 = var34;
                        var26 = var35;
                     }
                  }

                  if (var28 != Integer.MAX_VALUE) {
                     Arrays.fill(var12, var28 - var1.minY, var27 - var1.minY + 1, null);
                  }

                  if (var20 != Integer.MIN_VALUE) {
                     Arrays.fill(var9, null);
                     if (!this.drewAny) {
                        this.drewAny = true;
                        drewStructure = new int[]{var14, var20, var15};
                     }
                  } else {
                     if (!var19 && this.isFlat() && ((Biome)var21.value()).coldEnoughToSnow(new BlockPos(var14, var17 + 1, var15), this.level.getSeaLevel())) {
                        var1.mOWLyGFBsx(var13, var17 + 1, var17 + 2, var2.idFor(Blocks.SNOW.defaultBlockState()), var22, 15);
                     }

                     if (!var19 && var11 == null) {
                        this.decorate(var1, var2, var13, var14, var15, var32, var21, var22, var23 == null ? var16.getBlock(var32) : var23[0], var7, false);
                     }
                  }
               }
            }
         }
      }

      if (var4 && var5 < 8) {
         this.treeGround.get().tile.mShHvdwgqR();
      }

      return true;
   }

   private void decorate(
      CmsamUmyQE var1, BlockIds var2, int var3, int var4, int var5, int var6, Holder<Biome> var7, int var8, BlockState var9, NHoXMwxlTG var10, boolean var11
   ) {
      this.decorate(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, true);
   }

   private void decorate(
      CmsamUmyQE var1,
      BlockIds var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Holder<Biome> var7,
      int var8,
      BlockState var9,
      NHoXMwxlTG var10,
      boolean var11,
      boolean var12
   ) {
      int var13 = var6 + 1;
      boolean var14 = CygqBurAyQ.hasExtracted(var7);
      if (!var14) {
         this.mCpkjMYwVR(var7, var4, var5);
      }

      NQuNwYmZZU var15 = var14 ? CygqBurAyQ.ruleFor(var7) : null;
      NusUxPTGBL var16 = var1.frSateMnxE < 8 && !var11 ? this.treeGround.get() : null;
      if (var12 && (var16 != null || var15 != null) && CbYYtQCeyd.sample(this.seed, var4, var5, var6 + 1, var15, var16, var10) && var10.ffLOssmKGH) {
         var13 = this.mlPPYYzIcU(var1, var2, var3, var10, var13, var8);
      }

      if (var14 && var1.frSateMnxE < 8 && var13 == var6 + 1 && CygqBurAyQ.hasLearnedPlants(var7)) {
         NyZRFbJxgG var17 = CygqBurAyQ.foliageFor(var7);
         BlockState[] var18 = var17 == null ? null : ClGzyzFDqt.masZbgTIqB(this.seed, var4, var6 + 1, var5, var9, var17);
         if (var18 != null) {
            for (BlockState var22 : var18) {
               var1.mOWLyGFBsx(var3, var13, var13 + 1, var2.idFor(var22), var8, 15);
               var13++;
            }
         }
      }
   }

   static int farGrid(int var0) {
      return Math.max(16, var0 * (var0 >= 32 ? 8 : 2));
   }

   public @Nullable String tellusProbe(double var1, double var3) {
      if (this.tellus == null) {
         return null;
      }

      int[] var5 = this.tellus.blockAt(var1, var3);
      int var6 = this.generator.getSeaLevel() - 1;
      StringBuilder var7 = new StringBuilder(var5[0] + " " + var5[1] + ": sea top " + var6);

      for (int var11 : new int[]{1, 64, 1024}) {
         int var12 = this.tellus.coarseCover(var5[0], var5[1], var11);
         Holder var13 = this.tellus.coarseBiome(var5[0], var5[1], var12, false, false, var11);
         var7.append(" | stride ")
            .append(var11)
            .append(": height ")
            .append(this.tellus.farHeight(var5[0], var5[1], var11))
            .append(" floor ")
            .append(this.tellus.seaFloor(var5[0], var5[1], this.generator.getSeaLevel(), var11))
            .append(" worldcover ")
            .append(this.tellus.worldCover(var5[0], var5[1], var11))
            .append(" cover ")
            .append(var12)
            .append(" biome ")
            .append(var13 == null ? "?" : var13.unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?"));
      }

      for (int var20 : new int[]{1, 4, 8, 64, 1024}) {
         int var21 = 32 * var20;
         int var22 = Math.floorDiv(var5[0], var21) * var21;
         int var14 = Math.floorDiv(var5[1], var21) * var21;
         CEMTNVfhcq.NzHSVLMYBt var15 = this.tellusBuild(var22, var14, var20);
         int var16 = Math.floorDiv(var5[1] - var14, var20) << 5 | Math.floorDiv(var5[0] - var22, var20);
         var7.append(" | tile ")
            .append(var20)
            .append(": ground ")
            .append(var15.ground()[var16])
            .append(" water ")
            .append(var15.water()[var16] == Integer.MIN_VALUE ? "-" : var15.water()[var16])
            .append(" top ")
            .append(var15.top()[var16])
            .append(" under ")
            .append(var15.filler()[var16])
            .append(" cover ")
            .append(var15.cover()[var16])
            .append(" biome ")
            .append(var15.biome()[var16] == null ? "?" : var15.biome()[var16].unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?"));
      }

      return var7.toString();
   }

   public int[] tellusBlockAt(double var1, double var3) {
      return this.tellus.blockAt(var1, var3);
   }

   public static String tellusCounts() {
      return ChUOfnxTLB.fvVnNGtLLB.get() + " worked out";
   }

   private void mBbhtdlBtj(CmsamUmyQE var1, BlockIds var2, CvxQqsAFwj var3, int var4, int var5, int var6, NHoXMwxlTG var7) {
      long var8 = System.nanoTime();
      float[] var12 = this.alpinaHeights.get();
      int var10;
      int var11;
      if (var12 != null) {
         var10 = Math.clamp((int)Math.floor(var12[var4]), var1.minY, var1.maxY - 2);
         short[] var13 = this.alpinaWater.get();
         var11 = var13 != null && var13[var4] > var10 ? Math.min(var13[var4], var1.maxY - 1) : var10;
      } else {
         try {
            var10 = CHfMxHHZMX.mlkrJPnbnK(this.generator, var5, var6, Types.OCEAN_FLOOR_WG, this.level, this.random) - 1;
            var11 = CHfMxHHZMX.mlkrJPnbnK(this.generator, var5, var6, Types.WORLD_SURFACE_WG, this.level, this.random) - 1;
         } catch (RuntimeException var29) {
            return;
         }
      }

      if (var10 >= var1.minY) {
         boolean var30 = var11 > var10;
         long var14 = System.nanoTime();
         int var16 = farGrid(var1.frSateMnxE);
         long var17 = (long)Math.floorDiv(var5, var16) << 32 | Math.floorDiv(var6, var16) & 4294967295L;
         CnGVsaJpEC.NzajnPxKaT var19 = this.farCells.get().at(var17, var16, var30);
         Holder var20;
         BlockState[] var21;
         if (var19 != null) {
            var20 = var19.biome;
            var21 = var19.surface;
         } else {
            long var22 = System.nanoTime();
            var20 = var12 != null
               ? (var30 ? this.alpina.lakeBiome(var11 - var12[var4]) : this.alpina.biome(var5, var10, var6, CIlKPIUPlv.slope(var12, var4, var1.frSateMnxE)))
               : this.biomeSource.createResolver(this.sampler).getNoiseBiome(QuartPos.fromBlock(var5), QuartPos.fromBlock(var10 + 1), QuartPos.fromBlock(var6));
            if (this.beta != null) {
               var20 = this.beta.injected(this.level, var20, QuartPos.fromBlock(var5), QuartPos.fromBlock(var10 + 1), QuartPos.fromBlock(var6), true);
            }

            long var24 = System.nanoTime();
            var21 = this.surfaceAt(var20, var5, var6, var10, var30, null);
            if (var21 == null && var12 != null) {
               var21 = this.mSPaLPnIat(var20, CIlKPIUPlv.slope(var12, var4, var1.frSateMnxE), var30);
            }

            if (var21 == null && this.tellus == null && var12 == null) {
               var21 = this.columnSurface(var5, var6, var10);
            }

            if (fHrfSgMLSJ) {
               FAR_TIMES.addAndGet(2, System.nanoTime() - var24);
               FAR_TIMES.addAndGet(1, var24 - var22);
            }

            var19 = new CnGVsaJpEC.NzajnPxKaT(var20, var21, -1, false);
            this.farCells.get().muynrdeYge(var17, var16, var30, var19);
         }

         int var32 = var3.mlqIFTRVjG(var20);
         long var23 = System.nanoTime();
         if (fHrfSgMLSJ) {
            FAR_TIMES.addAndGet(0, var14 - var8);
         }

         BlockState var27 = Blocks.STONE.defaultBlockState();
         var1.mOWLyGFBsx(var4, var1.minY, var10 - 3, var2.idFor(var27), var32, 15);
         var1.mOWLyGFBsx(var4, var10 - 3, var10, var2.idFor(var21 == null ? var27 : var21[1]), var32, 15);
         var1.mOWLyGFBsx(var4, var10, var10 + 1, var2.idFor(var21 == null ? var27 : var21[0]), var32, 15);
         if (var30) {
            var1.mOWLyGFBsx(var4, var10 + 1, var11 + 1, var2.idFor(Blocks.WATER.defaultBlockState()), var32, 15);
         } else {
            if (var12 != null) {
               this.alpinaTree(var1, var2, var4, var5, var6, var10, var20, var32, var21, CIlKPIUPlv.slope(var12, var4, var1.frSateMnxE));
            } else if (CygqBurAyQ.hasExtracted(var20)) {
               NQuNwYmZZU var28 = CygqBurAyQ.ruleFor(var20);
               if (var28 != null && CbYYtQCeyd.sample(this.seed, var5, var6, var10 + 1, var28, null, var7) && var7.ffLOssmKGH) {
                  this.mlPPYYzIcU(var1, var2, var4, var7, var10 + 1, var32);
               }
            } else {
               this.mCpkjMYwVR(var20, var5, var6);
            }
         }
      }
   }

   private void msbmUTMNpQ(CEMTNVfhcq.NzHSVLMYBt var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.cellSize;
      int var9 = Math.floorDiv(var3, var8);
      int var10 = Math.floorDiv(var4, var8);
      int var11 = this.treeReach / var8 + 1;
      NoMJdZqMJx var12 = null;
      int var13 = 0;
      CnGVsaJpEC.NSAbXMPGbR var14 = this.cellTrees.get();

      for (int var15 = -var11; var15 <= var11; var15++) {
         for (int var16 = -var11; var16 <= var11; var16++) {
            int var17 = var9 + var15;
            int var18 = var10 + var16;
            CnGVsaJpEC.NZvljLMqZh var19 = var14.at(var17, var18, () -> this.cellTree(var1, var17, var18, var5, var6, var7));
            if (var19 != null) {
               NoMJdZqMJx var20 = var19.template.mVfcbKnWiv(var19.rotation, var3 - var19.x, var4 - var19.z);
               if (var20 != null && (var12 == null || var19.base + var20.top() > var13 + var12.top())) {
                  var12 = var20;
                  var13 = var19.base;
               }
            }
         }
      }

      var1.tree()[var2] = var12;
      var1.treeBase()[var2] = var13;
   }

   private CnGVsaJpEC.@Nullable NZvljLMqZh cellTree(CEMTNVfhcq.NzHSVLMYBt var1, int var2, int var3, int var4, int var5, int var6) {
      long[] var7 = this.tellus.anchor(var2, var3, this.seed);
      if (var7 == null) {
         return null;
      }

      int var8 = (int)var7[0];
      int var9 = (int)var7[1];
      int var10 = Math.floorDiv(var8 - var4, var6);
      int var11 = Math.floorDiv(var9 - var5, var6);
      int var12;
      int var13;
      Holder var14;
      if (var10 >= 0 && var10 < 32 && var11 >= 0 && var11 < 32) {
         int var15 = var11 << 5 | var10;
         if (var1.ground()[var15] == Integer.MIN_VALUE || var1.water()[var15] != Integer.MIN_VALUE) {
            return null;
         }

         var12 = var1.ground()[var15] + 1;
         var13 = var1.cover()[var15];
         var14 = var1.biome()[var15];
      } else {
         var12 = this.tellus.farHeight(var8, var9, var6);
         if (var12 == Integer.MIN_VALUE || var12 <= this.generator.getSeaLevel()) {
            return null;
         }

         var13 = this.tellus.coarseCover(var8, var9, var6);
         var14 = this.tellus.coarseBiome(var8, var9, var13, false, false, var6);
      }

      if (var14 != null && var13 >= 0 && this.tellus.placesTree(var13, var14, var8, var9, var7[2])) {
         CnGVsaJpEC.NuBguqsGuX var16 = this.shapes.get(var14);
         return var16 == null
            ? null
            : new CnGVsaJpEC.NZvljLMqZh(
               var8, var9, var12, var16.set.pick((var7[2] * -7046029254386353131L >>> 11) * 1.110223E-16F), (int)Math.floorMod(var7[2] >>> 7, 4L)
            );
      } else {
         return null;
      }
   }

   private void mPgjLmSZDz() {
      long var1 = System.nanoTime();
      BlockPos var3 = new BlockPos(0, -1, 0);
      int var4 = 0;

      for (Holder var6 : this.biomeSource.possibleBiomes()) {
         if (!var6.is(Biomes.MANGROVE_SWAMP) && this.tellus.biomeHasTrees(var6)) {
            NjHhJotulO var7 = this.tellus.growsOwnTrees()
               ? CygqBurAyQ.grownBy(
                  "tellus tree", fpTCsbFQTx, (var3x, var4x) -> this.tellus.growTree(var3x, var3, var6, var4x), var6, this.generator, this.level
               )
               : CygqBurAyQ.templatesOf(var6);
            if (var7 != null) {
               this.shapes.put(var6, new CnGVsaJpEC.NuBguqsGuX(var7, this.moeQqlMDHI(var7)));
               var4 = Math.max(var4, var7.maxRadius());
            }
         }
      }

      this.treeReach = Math.max(this.treeReach, var4);
      foDYZplrim.info(
         "SGVK D0140 {} {} {} {}",
         new Object[]{
            this.shapes.size(), this.tellus.growsOwnTrees() ? "grown by its generator" : "from their features", (System.nanoTime() - var1) / 1000000L, var4
         }
      );
   }

   private double moeQqlMDHI(NjHhJotulO var1) {
      long var2 = 0L;

      for (CmcpKDhWuF var7 : var1.variants()) {
         int var8 = var7.mvNbURTxcw();

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var8; var10 <= var8; var10++) {
               var2 += var7.mVfcbKnWiv(0, var9, var10) != null ? 1L : 0L;
            }
         }
      }

      return Math.min(0.95, (double)var2 / var1.variants().length / (this.cellSize * this.cellSize));
   }

   private static boolean mlCsreQoaH(Holder<Biome> var0) {
      String var1 = var0.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
      return var1.contains("desert") || var1.contains("beach") || var1.contains("badlands");
   }

   private static boolean mFTVQSAfqv(String var0) {
      return var0.equals("frozen_peaks")
         || var0.equals("snowy_plains")
         || var0.equals("snowy_taiga")
         || var0.equals("snowy_slopes")
         || var0.equals("grove")
         || var0.equals("ice_spikes")
         || var0.equals("snowy_beach");
   }

   private static BlockState @Nullable [] coverSurface(int var0, Holder<Biome> var1, boolean var2) {
      Block var4 = Blocks.DIRT;
      String var5 = var1.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
      Block var3;
      switch (var0) {
         case 0:
            if (!mFTVQSAfqv(var5)) {
               return null;
            }

            var3 = Blocks.SNOW_BLOCK;
            var4 = Blocks.STONE;
            break;
         case 10:
         case 20:
         case 30:
         case 40:
         case 90:
         case 100:
            var3 = mFTVQSAfqv(var5) ? Blocks.SNOW_BLOCK : Blocks.GRASS_BLOCK;
            break;
         case 50:
            var3 = Blocks.STONE;
            var4 = Blocks.STONE;
            break;
         case 60:
            boolean var6 = var5.contains("desert") || var5.contains("beach") || var5.contains("badlands");
            var3 = var6 ? Blocks.SAND : Blocks.STONE;
            var4 = var6 ? Blocks.SANDSTONE : Blocks.STONE;
            break;
         case 70:
            var3 = Blocks.SNOW_BLOCK;
            break;
         case 95:
            var3 = Blocks.MUD;
            break;
         default:
            return null;
      }

      if (var2) {
         var3 = !var5.contains("ocean") && !var5.contains("beach") ? Blocks.GRAVEL : Blocks.SAND;
         var4 = var3;
      }

      return new BlockState[]{var3.defaultBlockState(), var4.defaultBlockState()};
   }

   private boolean mvvkMKETWy(CmsamUmyQE var1, BlockIds var2, CvxQqsAFwj var3) {
      NHoXMwxlTG var4 = this.canopies.get();
      int var5 = var1.frSateMnxE >> 1;
      CnGVsaJpEC.NQckVaPKMB var6 = this.bigGlobeTrees != null && var1.frSateMnxE <= ftJQZyJBJH
         ? this.mwTKCQvgYQ(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE, this.bigGlobeTrees::trees)
         : null;
      BlockState[] var7 = var6 == null ? null : this.decorBlocks.get();
      if (var6 != null && var7 == null) {
         var7 = new BlockState[var1.maxY - var1.minY + 1];
         this.decorBlocks.set(var7);
      }

      BlockState[] var8 = var7;
      int var9 = Integer.numberOfTrailingZeros(var1.frSateMnxE);
      int[] var10 = new int[]{var1.fHkdkoLqPE, var1.frKRHudmzb, var1.fHkdkoLqPE, var1.frKRHudmzb, var9, var9};
      if (var1.frSateMnxE < 8) {
         this.treeGround.get().begin(var1.fHkdkoLqPE, var1.frKRHudmzb, 32 * var1.frSateMnxE);
      }

      boolean var11 = this.bigGlobe
         .tile(
            this.level,
            var1.fHkdkoLqPE,
            var1.frKRHudmzb,
            var1.frSateMnxE,
            var1.minY,
            var1.maxY,
            (var3x, var4x, var5x, var6x, var7x, var8x) -> {
               if (!var6x.isAir() && !var1.mRTSrzhtWT(var3x)) {
                  var1.mOWLyGFBsx(var3x, var4x, var5x, var2.idFor(var6x), muVVFkRcDj(var3, var7x, var8x), 15);
               }
            },
            (var9x, var10x, var11x, var12, var13, var15, var16) -> {
               if (var13 != -1L && var1.frSateMnxE == 1 && TINTS_SEEN.size() < 12 && (var9x & 127) == 0) {
                  TINTS_SEEN.add(new int[]{var1.fHkdkoLqPE + (var9x & 31) + var5, var10x, var1.frKRHudmzb + (var9x >> 5) + var5, CESMOsnROB.color(var13, 0)});
               }

               if (var6 == null || var1.mRTSrzhtWT(var9x) || !this.mnnvpIvcgh(var1, var2, var9x, var6, var8, var10x, muVVFkRcDj(var3, var12, var13))) {
                  if (!var1.mRTSrzhtWT(var9x) && var11x.getFluidState().isEmpty()) {
                     int var17 = var1.fHkdkoLqPE + (var9x & 31) * var1.frSateMnxE + var5;
                     int var18 = var1.frKRHudmzb + (var9x >> 5) * var1.frSateMnxE + var5;
                     boolean var19 = this.bigGlobeTrees != null && this.bigGlobe.readsTrees();
                     if (var19
                        && var6 == null
                        && var16 != null
                        && !var15
                        && this.mxDODtVzms(var1, var2, var9x, var17, var18, var10x, var11x, muVVFkRcDj(var3, var12, var13), var16, var10)) {
                        return;
                     }

                     this.decorate(
                        var1, var2, var9x, var17, var18, var10x - 1, var12, muVVFkRcDj(var3, var12, var13), var11x, var4, var15, var6 == null && !var19
                     );
                  }
               }
            }
         );
      if (var1.frSateMnxE < 8) {
         this.treeGround.get().tile.mShHvdwgqR();
      }

      return var11;
   }

   private boolean mxDODtVzms(
      CmsamUmyQE var1, BlockIds var2, int var3, int var4, int var5, int var6, BlockState var7, int var8, CESMOsnROB.NuabdNXFLV var9, int[] var10
   ) {
      CZMogSKtzr.NhjddszgXk var11 = this.bigGlobeTrees.kind(var9.feature(), var4, var5, var10);
      if (var11 != null && var11.set() != null) {
         long var12 = var4 * -7046029254386353131L ^ var5 * -4417276706812531889L ^ this.seed ^ 3389867233188450868L;
         var12 ^= var12 >>> 29;
         var12 *= -4658895280553007687L;
         var12 ^= var12 >>> 32;
         double var14 = var9.tries() / 256.0 * var11.grows();
         if ((var12 >>> 11) * 1.110223E-16F >= 1.0 - Math.exp(-var14 * var11.covered())) {
            return false;
         }

         CmcpKDhWuF var16 = var11.set().pick((var12 * -2960836687051489901L >>> 11) * 1.110223E-16F);
         int var17 = Math.max(1, var16.mvNbURTxcw());
         int var18 = (int)(var12 & 3L);
         NoMJdZqMJx var19 = null;

         for (int var20 = 0; !woody(var19) && var20 < 6; var20++) {
            var12 = var12 * -4658895280553007687L + -7046029254386353131L;
            var19 = var16.mVfcbKnWiv(
               var18,
               (int)Math.floorMod((long)(var12 >>> 8), (long)(2 * var17 + 1)) - var17,
               (int)Math.floorMod((long)(var12 >>> 32), (long)(2 * var17 + 1)) - var17
            );
         }

         if (!woody(var19)) {
            var19 = var16.mVfcbKnWiv(var18, 0, 0);
         }

         if (var19 == null) {
            return false;
         }

         NKsQsAJLgZ[] var31 = var19.spans();
         if (var1.frSateMnxE >= 16) {
            var1.mOWLyGFBsx(var3, var6, Math.min(var1.maxY, var6 + var19.top()), var2.idFor(var31[var31.length - 1].state()), var8, 15);
            return true;
         }

         int var21 = var6;

         for (NKsQsAJLgZ var25 : var31) {
            int var26 = Math.max(var21, var6 + var25.bottom());
            int var27 = Math.min(var1.maxY, var6 + var25.top());
            if (var27 > var26) {
               var1.mOWLyGFBsx(var3, var26, var27, var2.idFor(var25.state()), var8, 15);
               var21 = var27;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean mnnvpIvcgh(CmsamUmyQE var1, BlockIds var2, int var3, CnGVsaJpEC.NQckVaPKMB var4, BlockState[] var5, int var6, int var7) {
      int var8 = Integer.MAX_VALUE;
      int var9 = Integer.MIN_VALUE;

      for (int var10 = var4.start[var3]; var10 < var4.start[var3 + 1]; var10++) {
         int var11 = var4.fhQAHzPHfJ[var10];
         if (var11 >= var6 && var11 < var1.maxY && !var4.fqkzLfaFvE[var10].isAir()) {
            var5[var11 - var1.minY] = var4.fqkzLfaFvE[var10];
            var8 = Math.min(var8, var11);
            var9 = Math.max(var9, var11);
         }
      }

      if (var8 == Integer.MAX_VALUE) {
         return false;
      }

      BlockState var14 = null;
      int var15 = var8;

      for (int var12 = var8; var12 <= var9 + 1; var12++) {
         BlockState var13 = var12 > var9 ? null : var5[var12 - var1.minY];
         if (var13 != var14) {
            if (var14 != null) {
               var1.mOWLyGFBsx(var3, var15, var12, var2.idFor(var14), var7, 15);
            }

            var14 = var13;
            var15 = var12;
         }
      }

      Arrays.fill(var5, var8 - var1.minY, var9 - var1.minY + 1, null);
      return true;
   }

   private static int muVVFkRcDj(CvxQqsAFwj var0, Holder<Biome> var1, long var2) {
      return var2 == -1L ? var0.mlqIFTRVjG(var1) : var0.mZoVdJMefp(var1, CESMOsnROB.color(var2, 0), CESMOsnROB.color(var2, 1), CESMOsnROB.color(var2, 2));
   }

   public boolean isFlat() {
      return this.generator instanceof FlatLevelSource;
   }

   private BlockState[] mSPaLPnIat(Holder<Biome> var1, double var2, boolean var4) {
      Map var5 = this.alpinaSurfaces.get(var1);
      if (var5 != null && !var5.isEmpty()) {
         List var6 = null;
         int var7 = 0;

         for (Entry var9 : var5.entrySet()) {
            if (((AtomicInteger)var9.getValue()).get() > var7) {
               var7 = ((AtomicInteger)var9.getValue()).get();
               var6 = (List)var9.getKey();
            }
         }

         if (var6 != null) {
            return new BlockState[]{(BlockState)var6.get(0), (BlockState)var6.get(1), null};
         }
      }

      BlockState var10 = var4
         ? Blocks.GRAVEL.defaultBlockState()
         : (
            var2 > 1.2
               ? Blocks.STONE.defaultBlockState()
               : (((Biome)var1.value()).getBaseTemperature() < 0.15F ? Blocks.SNOW_BLOCK.defaultBlockState() : Blocks.GRASS_BLOCK.defaultBlockState())
         );
      BlockState var11 = var10.is(Blocks.GRASS_BLOCK) ? Blocks.DIRT.defaultBlockState() : var10;
      return new BlockState[]{var10, var11, null};
   }

   private BlockState @Nullable [] columnSurface(int var1, int var2, int var3) {
      try {
         NoiseColumn var4 = CHfMxHHZMX.mqZVxULNvP(this.generator, var1, var2, this.level, this.random);
         BlockState var5 = var4.getBlock(var3);
         BlockState var6 = var4.getBlock(var3 - 1);
         return var5.isAir() ? null : new BlockState[]{var5, var6.isAir() ? var5 : var6, null};
      } catch (RuntimeException var7) {
         return null;
      }
   }

   private BlockState @Nullable [] surfaceAt(Holder<Biome> var1, int var2, int var3, int var4, boolean var5, @Nullable BlockState var6) {
      if (this.beta != null) {
         BlockState[] var7 = this.surfaces.get(var1);
         if (!this.beta.surfaceRules() || var7 == null || var7[2] == null || var5) {
            BlockState[] var8 = this.beta.surface(var1, var2, var3, var4, var5);
            if (var8 != null) {
               return new BlockState[]{var8[0], var8[1], null};
            }
         }
      }

      BlockState[] var9 = this.surfaces.get(var1);
      if (var9 != null && var9[2] != null && !var5) {
         return var9;
      }

      if (this.tellus != null) {
         BlockState[] var10 = this.tellus.surface(var2, var3, var4, var5);
         if (var10 != null) {
            return var10;
         }
      }

      return var9;
   }

   private int mlPPYYzIcU(CmsamUmyQE var1, BlockIds var2, int var3, NHoXMwxlTG var4, int var5, int var6) {
      if (var4.ftAQaGuRpZ != null) {
         for (NKsQsAJLgZ var10 : var4.ftAQaGuRpZ.spans()) {
            int var11 = Math.max(var5, var4.fjcOYtwTFP + var10.bottom());
            int var12 = Math.min(var1.maxY, var4.fjcOYtwTFP + var10.top());
            if (var12 > var11) {
               var1.mOWLyGFBsx(var3, var11, var12, var2.idFor(var10.state()), var6, 15);
               var5 = var12;
            }
         }

         return var5;
      } else {
         if (var4.fbmybxPdzU == null) {
            return var5;
         }

         if (var4.trunk && var4.fhRLAygqDl > var5) {
            var1.mOWLyGFBsx(var3, var5, Math.min(var1.maxY, var4.fhRLAygqDl), var2.idFor(var4.fbmybxPdzU.log()), var6, 15);
            var5 = var4.fhRLAygqDl;
         }

         int var7 = Math.max(var5, var4.fAALvRgPzi);
         if (var4.fmziQFovDW > var7) {
            var1.mOWLyGFBsx(var3, var7, Math.min(var1.maxY, var4.fmziQFovDW), var2.idFor(var4.fbmybxPdzU.leaves()), var6, 15);
            var5 = var4.fmziQFovDW;
         }

         return var5;
      }
   }

   static {
      for (int var0 = 0; var0 < fpTCsbFQTx.length; var0++) {
         fpTCsbFQTx[var0] = var0 * -7046029254386353131L + 2685821657736338717L;
      }

      ftJQZyJBJH = Integer.getInteger("sgvulkanite.bigglobeexact", 1);
      TINTS_SEEN = new ConcurrentLinkedQueue<>();
   }

   private static final class NCWUnLostn {
      private double fAobSrOxpG;
      private long fJdAltnpsq;
      private long columns;

      synchronized void mgDgesButc(double var1, int var3) {
         this.fAobSrOxpG += var1;
         this.fJdAltnpsq += var3;
         this.columns++;
      }

      synchronized double mqsKLNUJUr() {
         return this.columns >= 256L && !(this.fAobSrOxpG < 4.0) ? this.fJdAltnpsq / this.fAobSrOxpG : Double.NaN;
      }
   }

   private final class NJbYtbmNWU implements NoUjofjHKi {
      private final Long2ObjectOpenHashMap<NoiseColumn> columns = new Long2ObjectOpenHashMap();
      private final Long2IntOpenHashMap fZZeITmWVM = new Long2IntOpenHashMap();
      private final Long2IntOpenHashMap frCbQPBIpo = new Long2IntOpenHashMap();
      private final NoiseColumn empty = new NoiseColumn(0, new BlockState[0]);
      private final Long2ObjectOpenHashMap<CIlKPIUPlv.NsSsMvmxzg> fnxVLTVCYR = new Long2ObjectOpenHashMap();

      public BlockState at(int var1, int var2, int var3) {
         if (var2 >= this.surface(Types.WORLD_SURFACE_WG, var1, var3)) {
            return Blocks.AIR.defaultBlockState();
         }

         long var4 = (long)var1 << 32 | var3 & 4294967295L;
         if (CnGVsaJpEC.this.alpina != null) {
            CIlKPIUPlv.NsSsMvmxzg var9 = (CIlKPIUPlv.NsSsMvmxzg)this.fnxVLTVCYR.get(var4);
            if (var9 == null) {
               if (this.fnxVLTVCYR.size() > 65536) {
                  this.fnxVLTVCYR.clear();
               }

               var9 = CnGVsaJpEC.this.alpina.column(var1, var3, CnGVsaJpEC.this.level.getMinY());
               this.fnxVLTVCYR.put(var4, var9);
            }

            return var9.block(var2);
         } else {
            NoiseColumn var6 = (NoiseColumn)this.columns.get(var4);
            if (var6 == null) {
               if (this.columns.size() > 16384) {
                  this.columns.clear();
               }

               try {
                  var6 = CHfMxHHZMX.mqZVxULNvP(CnGVsaJpEC.this.generator, var1, var3, CnGVsaJpEC.this.level, CnGVsaJpEC.this.random);
               } catch (RuntimeException var8) {
                  var6 = this.empty;
               }

               this.columns.put(var4, var6);
            }

            return var6.getBlock(var2);
         }
      }

      public int surface(Types var1, int var2, int var3) {
         boolean var4 = var1 == Types.OCEAN_FLOOR_WG;
         Long2IntOpenHashMap var5 = var4 ? this.frCbQPBIpo : this.fZZeITmWVM;
         long var6 = (long)var2 << 32 | var3 & 4294967295L;
         int var8 = var5.getOrDefault(var6, Integer.MIN_VALUE);
         if (var8 == Integer.MIN_VALUE) {
            if (var5.size() > 65536) {
               var5.clear();
            }

            try {
               var8 = CHfMxHHZMX.mlkrJPnbnK(CnGVsaJpEC.this.generator, var2, var3, var1, CnGVsaJpEC.this.level, CnGVsaJpEC.this.random);
            } catch (RuntimeException var10) {
               var8 = CnGVsaJpEC.this.level.getMinY();
            }

            var5.put(var6, var8);
         }

         return var8;
      }
   }

   private final class NMYClTYNet implements NusUxPTGBL {
      private NEOlHymCpT feLQOFfLtE = new NEOlHymCpT();
      private final NRYgsTuYHw tile = new NRYgsTuYHw();
      private final Long2ObjectOpenHashMap<CESMOsnROB.NXGGvvOHIW> known = new Long2ObjectOpenHashMap();
      private Object rules;

      void begin(int var1, int var2, int var3) {
         Object var4 = CqbaioZOlu.rulesNow();
         if (var4 != this.rules) {
            this.rules = var4;
            this.feLQOFfLtE = new NEOlHymCpT();
         }

         this.tile.mVuUinNiLG(var1, var2, var3);
      }

      private CESMOsnROB.NXGGvvOHIW mGiAphfOsk(int var1, int var2) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         CESMOsnROB.NXGGvvOHIW var5 = (CESMOsnROB.NXGGvvOHIW)this.known.get(var3);
         if (var5 == null) {
            if (this.known.size() > 65536) {
               this.known.clear();
            }

            var5 = CnGVsaJpEC.this.mkOfeZACGd(var1, var2);
            this.known.put(var3, var5);
         }

         return var5;
      }

      public int surfaceTopAt(int var1, int var2) {
         return this.mGiAphfOsk(var1, var2).top();
      }

      public int waterTop() {
         return CnGVsaJpEC.this.generator.getSeaLevel();
      }

      public NQuNwYmZZU rulesAt(int var1, int var2) {
         Holder var3 = this.mGiAphfOsk(var1, var2).biome();
         return var3 != null && CygqBurAyQ.hasExtracted(var3) ? CygqBurAyQ.ruleFor(var3) : null;
      }

      public NEOlHymCpT placements() {
         return this.feLQOFfLtE;
      }

      public NRYgsTuYHw canopies() {
         return this.tile;
      }

      public boolean anySlope() {
         return true;
      }
   }

   private static final class NQckVaPKMB {
      final int[] start = new int[1025];
      int[] fhQAHzPHfJ;
      BlockState[] fqkzLfaFvE;
   }

   private static final class NRiNrkhTSa {
      private final Long2ObjectOpenHashMap<CnGVsaJpEC.NzajnPxKaT> fowvlnYdHB = new Long2ObjectOpenHashMap();
      private final Long2ObjectOpenHashMap<CnGVsaJpEC.NzajnPxKaT> fLMmiSieWv = new Long2ObjectOpenHashMap();

      private static long moYXBtNatk(long var0, int var2) {
         return var0 ^ (long)Integer.numberOfTrailingZeros(var2) << 58;
      }

      CnGVsaJpEC.@Nullable NzajnPxKaT at(long var1, int var3, boolean var4) {
         return (CnGVsaJpEC.NzajnPxKaT)(var4 ? this.fLMmiSieWv : this.fowvlnYdHB).get(moYXBtNatk(var1, var3));
      }

      void muynrdeYge(long var1, int var3, boolean var4, CnGVsaJpEC.NzajnPxKaT var5) {
         Long2ObjectOpenHashMap var6 = var4 ? this.fLMmiSieWv : this.fowvlnYdHB;
         if (var6.size() > 16384) {
            var6.clear();
         }

         var6.put(moYXBtNatk(var1, var3), var5);
      }
   }

   private static final class NSAbXMPGbR {
      private final Long2ObjectOpenHashMap<CnGVsaJpEC.NZvljLMqZh> fqnPZCaFOT = new Long2ObjectOpenHashMap();
      private static final CnGVsaJpEC.NZvljLMqZh NONE = new CnGVsaJpEC.NZvljLMqZh(0, 0, 0, null, 0);

      CnGVsaJpEC.@Nullable NZvljLMqZh at(int var1, int var2, Supplier<CnGVsaJpEC.@Nullable NZvljLMqZh> var3) {
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         CnGVsaJpEC.NZvljLMqZh var6 = (CnGVsaJpEC.NZvljLMqZh)this.fqnPZCaFOT.get(var4);
         if (var6 == null) {
            if (this.fqnPZCaFOT.size() > 65536) {
               this.fqnPZCaFOT.clear();
            }

            var6 = (CnGVsaJpEC.NZvljLMqZh)var3.get();
            this.fqnPZCaFOT.put(var4, var6 == null ? NONE : var6);
         }

         return var6 == NONE ? null : var6;
      }
   }

   private record NZvljLMqZh(int x, int z, int base, CmcpKDhWuF template, int rotation) {
   }

   private interface NojiKkjWEB {
      NTlDtetjKA at(int var1, int var2);
   }

   private record NuBguqsGuX(NjHhJotulO set, double covered) {
   }

   private record NzajnPxKaT(Holder<Biome> biome, BlockState @Nullable [] surface, int cover, boolean sea) {
   }
}
