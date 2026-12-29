package mobius.sgvulkanite.p3812cd76;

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
import mobius.seedgen.core.J17;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.pc67daf3f.CGhYUiugor;
import mobius.seedgen.pc67daf3f.CMbyHNvHHS;
import mobius.seedgen.pc67daf3f.CMlVTAbKUC;
import mobius.seedgen.pc67daf3f.COOcuACjjM;
import mobius.seedgen.pc67daf3f.CUmYUxeaHE;
import mobius.seedgen.pc67daf3f.ChCnTdxhgr;
import mobius.seedgen.pc67daf3f.CrTqrOLcrt;
import mobius.seedgen.pc67daf3f.CzlsxHFkGH;
import mobius.sgvulkanite.p0be83a4f.CnWXvsJtqo;
import mobius.sgvulkanite.p22eee3a4.BlockIds;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p5c08d3e6.CrYiZJjtaT;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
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

public final class CGmSozTlAy implements CgTRNVKFMm {
   private static final Logger fLtifxIGCt = LoggerFactory.getLogger("SGVulkanite");
   private static final int fPnMxQFwLG = 15;
   private final ServerLevel fLsMMpAvQs;
   private final ChunkGenerator generator;
   private final RandomState fJniRXklJw;
   private final BiomeSource fixjaYwFEn;
   private final Sampler fMkVYMcAyg;
   private final long seed;
   private final @Nullable CSzVVEhrWK tellus;
   private final @Nullable CCRphoHVgo tellusTiles;
   private final @Nullable CXvnLxlRQw tellusOsm;
   private final @Nullable CXmsoItIRc tellusData;
   private final @Nullable CwZGvNrAsZ alpina;
   private final @Nullable CBcyTPgcTE beta;
   private final ThreadLocal<float[]> fyRbiudlgA = new ThreadLocal<>();
   private final Map<Holder<Biome>, Map<List<BlockState>, AtomicInteger>> fXBUNzDIXk = new ConcurrentHashMap<>();
   private final ThreadLocal<short[]> fJfemacHSA = new ThreadLocal<>();
   private final @Nullable CUmYUxeaHE decoration;
   private final Map<Long, CUmYUxeaHE.NSnJiHIebr> ftWPBlcCZv = Collections.synchronizedMap(new LinkedHashMap<Long, CUmYUxeaHE.NSnJiHIebr>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, CUmYUxeaHE.NSnJiHIebr> var1) {
         return this.size() > 1024;
      }
   });
   private static final int fBJCuEqCGV = 1024;
   private final ThreadLocal<CGmSozTlAy.NBwYzctbNN> fTiLQZyqAD = ThreadLocal.withInitial(() -> new CGmSozTlAy.NBwYzctbNN());
   private final ThreadLocal<BlockState[]> fxYeOfRZHd = new ThreadLocal<>();
   private volatile @Nullable Map<String, CGmSozTlAy.NJLrIuYzxG> alpinaTrees;
   private final Map<Holder<Biome>, CGmSozTlAy.NhJsThMteW> fSSOAexJsU = new ConcurrentHashMap<>();
   private final CGmSozTlAy.NhJsThMteW fXUQiAWkKO = new CGmSozTlAy.NhJsThMteW();
   private static final Map<String, Map<Holder<Biome>, BlockState[]>> fVYarVYguj = new ConcurrentHashMap<>();
   private final Map<Holder<Biome>, BlockState[]> fWwcSMwPQs;
   private final ThreadLocal<ChCnTdxhgr.NbSwRQLmwp> fSbQyKcdoe = ThreadLocal.withInitial(ChCnTdxhgr.NbSwRQLmwp::new);
   private final boolean fMwvtFTeyd;
   private final @Nullable CdbimOgqwy diffusion;
   private final @Nullable CAKGmWoCPK bigGlobe;
   private final @Nullable CJBEAOAuVW bigGlobeTrees;
   private static final Set<String> fRjOuMfOAV = ConcurrentHashMap.newKeySet();
   private static final double fxXSAoHkcq = 3.0;
   public static final double HOPELESS_MILLIS = 30.0;
   private static final Map<String, Double> fKjzJFFqQo = new ConcurrentHashMap<>();
   private static final Map<ChunkGenerator, Boolean> fJUsZNZlmj = Collections.synchronizedMap(new WeakHashMap<>());
   private final Map<Holder<Biome>, Long> unknown = new ConcurrentHashMap<>();
   private final Map<Holder<Biome>, long[]> fmjUOwhWnL = new ConcurrentHashMap<>();
   private final ThreadLocal<CGmSozTlAy.NcfzNvYudh> fMFUDsDvvc = ThreadLocal.withInitial(() -> new CGmSozTlAy.NcfzNvYudh());
   private final CGhYUiugor.@Nullable NpCoqGciQu flatStructures;
   private final ThreadLocal<List<CGhYUiugor.NBjzzXVBXF>> fHhDGQcAWA = ThreadLocal.withInitial(ArrayList::new);
   private final ThreadLocal<BlockState[]> fLevXYcdgH = new ThreadLocal<>();
   public static volatile int @Nullable [] drewStructure;
   private static volatile boolean fGiMWuguJq;
   private static final long fIJFmlnBiU = 5000L;
   private final ConcurrentLinkedQueue<long[]> fJpcOhTjTk = new ConcurrentLinkedQueue<>();
   private final Set<Long> ffZcdylPKb = ConcurrentHashMap.newKeySet();
   private final Set<Long> fsYhFnYQbW = ConcurrentHashMap.newKeySet();
   private static final ThreadLocal<Boolean> fNqQGkQdon = ThreadLocal.withInitial(() -> false);
   private static final int fCoKHObkug = 80;
   private static final int fyJxRPOFar = 8;
   private static final boolean fBiVZKDxsQ = Boolean.getBoolean("sgvulkanite.tdwait");
   private static final int fhGAYRQMaL = 64;
   public static final AtomicLongArray DECORATION_TIMES = new AtomicLongArray(2);
   private volatile boolean fNidXSDSDe;
   private static final int ftguMNRIgb = 8;
   private final ThreadLocal<CGmSozTlAy.NucSVwiHtx> fFyHoEThtd = ThreadLocal.withInitial(CGmSozTlAy.NucSVwiHtx::new);
   public static final AtomicLongArray FAR_TIMES = new AtomicLongArray(4);
   public static final AtomicLongArray TELLUS_TIMES = new AtomicLongArray(5);
   private static final boolean fyHvWLYzdv = "learn".equals(System.getProperty("sgvulkanite.views"));
   private int fdkscrVdOO = 8;
   private final int fVIwBeuxbN;
   private final ThreadLocal<CGmSozTlAy.NrSkdMhNqd> fRaCuJUbSy = ThreadLocal.withInitial(CGmSozTlAy.NrSkdMhNqd::new);
   private final Map<Holder<Biome>, Double> fXFrTdaeUy = new ConcurrentHashMap<>();
   private final Map<Holder<Biome>, CGmSozTlAy.NJLrIuYzxG> fOsdWAESGT = new ConcurrentHashMap<>();
   private static final long[] fRHkdkGMHp = new long[24];
   private static final int fFpPGrbqkI;
   public static final ConcurrentLinkedQueue<int[]> TINTS_SEEN;

   private static @Nullable CXvnLxlRQw osmOf(ChunkGenerator var0) {
      if ("false".equals(System.getProperty("sgvulkanite.tellusosm"))) {
         return null;
      }

      try {
         return CXvnLxlRQw.of(var0);
      } catch (LinkageError | RuntimeException var2) {
         fLtifxIGCt.info("SGVK D0119 {}", var2.toString());
         return null;
      }
   }

   private CGmSozTlAy(ServerLevel var1, ChunkGenerator var2, boolean var3) {
      this.fMwvtFTeyd = var3;
      this.fLsMMpAvQs = var1;
      this.generator = var2;
      this.fJniRXklJw = var1.m_7726_().m_214994_();
      this.fixjaYwFEn = var2.m_62218_();
      this.fMkVYMcAyg = this.fJniRXklJw.m_224579_();
      this.seed = var1.m_7328_();
      this.tellus = CSzVVEhrWK.of(var2);
      this.bigGlobe = CAKGmWoCPK.of(var2);
      this.bigGlobeTrees = this.bigGlobe != null
            && this.bigGlobe.readsTrees()
            && var1.m_46472_() == Level.f_46428_
            && !"false".equals(System.getProperty("sgvulkanite.bigglobetrees"))
         ? new CJBEAOAuVW(var1, var2, this.bigGlobe)
         : null;
      this.alpina = CwZGvNrAsZ.of(var2);
      this.beta = CBcyTPgcTE.of(var2, var1.m_7328_());
      this.decoration = this.alpina != null && this.alpina.decorates() && !"false".equals(System.getProperty("sgvulkanite.alpinadecor"))
         ? new CUmYUxeaHE(
            var1,
            var2,
            "false".equals(System.getProperty("sgvulkanite.alpinavanilla"))
               ? Set.of()
               : Set.of(Decoration.VEGETAL_DECORATION.ordinal(), Decoration.TOP_LAYER_MODIFICATION.ordinal())
         )
         : null;
      this.flatStructures = var2 instanceof FlatLevelSource ? CGhYUiugor.readAll(var1, var2) : null;
      this.tellusTiles = this.tellus != null && !"false".equals(System.getProperty("sgvulkanite.tellustiles")) ? CCRphoHVgo.of(var2) : null;
      if (this.tellusTiles != null) {
         this.tellusTiles.relief = this.tellus;
      }

      this.tellusOsm = this.tellus == null ? null : osmOf(var2);
      this.tellusData = this.tellus == null ? null : new CXmsoItIRc(this::tellusBuild, 8);
      this.fVIwBeuxbN = this.tellus == null ? 5 : this.tellus.cellSize();
      this.fWwcSMwPQs = fVYarVYguj.computeIfAbsent(mdylyaDXjK(var1), var0 -> new ConcurrentHashMap<>());
      CdbimOgqwy var4 = null;
      if (CdbimOgqwy.matches(var2) && var2 instanceof NoiseBasedChunkGenerator var5) {
         this.mDiBKYjmqR();

         try {
            var4 = new CdbimOgqwy(var1, var5, this::mZWzugiVNE);
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var8) {
            fLtifxIGCt.warn("SGVulkanite could not start terrain diffusion", var8);
         }
      }

      this.diffusion = var4;
      if (this.tellus != null && this.tellus.hasTrees()) {
         try {
            CrTqrOLcrt.read(var1.m_9598_(), this.fixjaYwFEn.m_207840_(), var1.m_141937_(), var1.m_151558_() - 1, var2.m_6337_() + 8, var2, var1);
         } catch (RuntimeException | LinkageError var7) {
            fLtifxIGCt.warn("SGVulkanite could not read the tree shapes of {}", var1.m_46472_().m_135782_(), var7);
         }

         this.mldXyLtatL();
      }
   }

   private static String mdylyaDXjK(ServerLevel var0) {
      return var0.m_7328_() + "/" + var0.m_46472_().m_135782_() + CrYiZJjtaT.generatorTag(var0);
   }

   public static boolean learned(ServerLevel var0) {
      return fRjOuMfOAV.contains(mdylyaDXjK(var0));
   }

   public static void markLearned(ServerLevel var0) {
      fRjOuMfOAV.add(mdylyaDXjK(var0));
   }

   public static @Nullable CGmSozTlAy tryCreate(ServerLevel var0) {
      return tryCreate(var0, false);
   }

   public static @Nullable CGmSozTlAy tryCreate(ServerLevel var0, boolean var1) {
      ChunkGenerator var2 = var0.m_7726_().m_8481_();
      if (var2 instanceof DebugLevelSource) {
         return null;
      }

      if (CdbimOgqwy.matches(var2)) {
         return new CGmSozTlAy(var0, var2, false);
      }

      boolean var3 = false;
      if (var2 instanceof NoiseBasedChunkGenerator) {
         if (var2.getClass() == NoiseBasedChunkGenerator.class || !var1 && !reshapesCached(var0, var2) && !CnWXvsJtqo.mZnQOhcOxh(var0)) {
            return null;
         }

         var3 = true;
      }

      if (!mqRlaQtIbG(var0, var2)) {
         fLtifxIGCt.info("SGVK D0120 {} {}", var0.m_46472_().m_135782_(), var2.getClass().getName());
         return null;
      }

      if (CSzVVEhrWK.of(var2) == null && CAKGmWoCPK.of(var2) == null && CwZGvNrAsZ.of(var2) == null) {
         double var4 = mlCgOIJijw(var0, var2);
         fKjzJFFqQo.put(mdylyaDXjK(var0), var4);
         if (var4 > 30.0 || var4 > 3.0 && !CkoRntwzkV.mWGfptdScE(var0)) {
            String var6 = var2.getClass().getSimpleName();
            WorldgenCompat.standDown(
               var0.m_46472_(),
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

      CrYiZJjtaT.apply(var0);
      fLtifxIGCt.info(
         "SGVK D0121 {} {} {}",
         new Object[]{
            var0.m_46472_().m_135782_(),
            var2.getClass().getName(),
            CSzVVEhrWK.of(var2) != null
               ? ", the ground from tellus' map data"
               : (CwZGvNrAsZ.of(var2) != null ? ", far out from terra alpinas mountains before erosion" : "")
         }
      );
      return new CGmSozTlAy(var0, var2, var3);
   }

   public static double measuredMillis(ServerLevel var0) {
      return fKjzJFFqQo.getOrDefault(mdylyaDXjK(var0), 0.0);
   }

   private static double mlCgOIJijw(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.m_7726_().m_214994_();
      long var3 = System.nanoTime();
      int var5 = 0;

      for (int var6 = 0; var6 < 8; var6++) {
         try {
            CRzClcefCS.mFFRfJjUYB(var1, 40000 + var6 * 1000, -30000 + var6 * 2000, Types.WORLD_SURFACE_WG, var0, var2);
         } catch (RuntimeException var8) {
         }

         var5++;
      }

      return (System.nanoTime() - var3) / 1000000.0 / var5;
   }

   public static boolean reshapesCached(ServerLevel var0, ChunkGenerator var1) {
      return fJUsZNZlmj.computeIfAbsent(var1, var1x -> mCihvelIKw(var0, var1x));
   }

   private static boolean mCihvelIKw(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.m_7726_().m_214994_();
      BlockPos var3 = var0.m_220360_();
      int var4 = 0;
      int var5 = 0;

      for (int var6 = -3; var6 <= 3; var6++) {
         for (int var7 = -3; var7 <= 3; var7++) {
            int var8 = var3.m_123341_() + var6 * 48 + 5;
            int var9 = var3.m_123343_() + var7 * 48 + 5;

            try {
               int var10 = CRzClcefCS.mFFRfJjUYB(var1, var8, var9, Types.OCEAN_FLOOR_WG, var0, var2);
               NoiseColumn var11 = CRzClcefCS.mhxRWimpmO(var1, var8, var9, var0, var2);
               int var12 = var0.m_141937_();

               for (int var13 = var0.m_151558_() - 1 - 1; var13 >= var0.m_141937_(); var13--) {
                  BlockState var14 = var11.m_183556_(var13);
                  if (!var14.m_60795_() && var14.m_60819_().m_76178_()) {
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

   private static boolean mqRlaQtIbG(ServerLevel var0, ChunkGenerator var1) {
      RandomState var2 = var0.m_7726_().m_214994_();

      for (int var3 = -3; var3 <= 3; var3++) {
         for (int var4 = -3; var4 <= 3; var4++) {
            try {
               NoiseColumn var5 = CRzClcefCS.mhxRWimpmO(var1, var3 * 64 + 8, var4 * 64 + 8, var0, var2);

               for (int var6 = var0.m_141937_(); var6 < var0.m_151558_() - 1; var6 += 4) {
                  if (!var5.m_183556_(var6).m_60795_()) {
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
      return this.fLsMMpAvQs;
   }

   public static boolean isTerrainDiffusion(ServerLevel var0) {
      return CdbimOgqwy.matches(var0.m_7726_().m_8481_());
   }

   public boolean isDiffusion() {
      return this.diffusion != null;
   }

   public static String diffusionCounts() {
      return CdbimOgqwy.counts();
   }

   public void useSurface(Holder<Biome> var1, BlockState var2, BlockState var3, boolean var4) {
      this.fWwcSMwPQs.put(var1, new BlockState[]{var2, var3, var4 ? var2 : null});
   }

   public boolean hasOwnGround() {
      return this.bigGlobe != null || this.isFlat();
   }

   public Map<Holder<Biome>, Long> unknownBiomes() {
      return this.unknown;
   }

   private void meQfvZgArr(Holder<Biome> var1, int var2, int var3) {
      if (!this.unknown.containsKey(var1) && !var1.m_203565_(Biomes.f_48173_)) {
         long var4 = ChunkPos.m_45589_(var2 >> 4, var3 >> 4);
         long[] var6 = this.fmjUOwhWnL.get(var1);
         if (var6 == null
            || var6[0] < 4L && Math.max(Math.abs(ChunkPos.m_45592_(var6[1]) - (var2 >> 4)), Math.abs(ChunkPos.m_45602_(var6[1]) - (var3 >> 4))) >= 64) {
            this.fmjUOwhWnL.put(var1, new long[]{var6 == null ? 1L : var6[0] + 1L, var4});
            this.unknown.put(var1, var4);
         }
      }
   }

   private CAKGmWoCPK.NwHnqMFZfR mcMQpmWZGN(int var1, int var2) {
      if (this.bigGlobe != null) {
         return this.bigGlobe.ground(this.fLsMMpAvQs, var1, var2, this.fLsMMpAvQs.m_141937_(), this.fLsMMpAvQs.m_151558_() - 1);
      }

      try {
         int var3 = CRzClcefCS.mFFRfJjUYB(this.generator, var1, var2, Types.OCEAN_FLOOR_WG, this.fLsMMpAvQs, this.fJniRXklJw);
         return CRzClcefCS.mFFRfJjUYB(this.generator, var1, var2, Types.WORLD_SURFACE_WG, this.fLsMMpAvQs, this.fJniRXklJw) > var3
            ? new CAKGmWoCPK.NwHnqMFZfR(Integer.MIN_VALUE, null)
            : new CAKGmWoCPK.NwHnqMFZfR(
               var3, this.fixjaYwFEn.m_203407_(QuartPos.m_175400_(var1), QuartPos.m_175400_(var3), QuartPos.m_175400_(var2), this.fMkVYMcAyg)
            );
      } catch (RuntimeException var4) {
         return new CAKGmWoCPK.NwHnqMFZfR(Integer.MIN_VALUE, null);
      }
   }

   public void remakeWith(Consumer<int[]> var1) {
      if (this.bigGlobeTrees != null) {
         this.bigGlobeTrees.remake = var1;
      }
   }

   public CGhYUiugor.@Nullable NpCoqGciQu flatStructures() {
      return this.flatStructures;
   }

   private int mDoonJCGAE(List<CGhYUiugor.NBjzzXVBXF> var1, int var2, int var3, BlockState[] var4, int var5) {
      int var6 = Integer.MIN_VALUE;

      for (CGhYUiugor.NBjzzXVBXF var8 : var1) {
         if (var2 >= var8.minX() && var2 <= var8.maxX() && var3 >= var8.minZ() && var3 <= var8.maxZ()) {
            CMlVTAbKUC.NhSOjnmmxT var9 = var8.capture().mPizuLrstE(0, var2 - var8.x(), var3 - var8.z());
            if (var9 != null) {
               for (CMlVTAbKUC.NPFGPetUSB var13 : var9.spans()) {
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
      return "the worlds own generator" + (this.tellus != null ? " (tellus)" : (this.diffusion != null ? " (terrain diffusion)" : ""));
   }

   @Override
   public boolean ready(CwXxShgCBY var1) {
      return this.diffusion != null
         ? this.diffusion.has(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe)
         : this.tellusData == null || this.tellusData.myRPVnKUgl(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);
   }

   @Override
   public boolean askData(int var1, int var2, int var3, double var4) {
      return this.diffusion != null
         ? this.diffusion.ask(var1, var2, var3, var4)
         : this.tellusData == null || this.tellusData.mLquIEEfrK(var1, var2, var3, var4);
   }

   @Override
   public boolean lastComplete() {
      if (fNqQGkQdon.get()) {
         fNqQGkQdon.set(false);
         return false;
      } else {
         return this.diffusion == null || this.diffusion.lastTakenDone();
      }
   }

   @Override
   public void remakes(LongConsumer var1) {
      if (this.diffusion != null) {
         this.diffusion.remakes(var1);
      }

      long var2 = System.currentTimeMillis();

      long[] var4;
      while ((var4 = this.fJpcOhTjTk.peek()) != null && var4[1] <= var2) {
         this.fJpcOhTjTk.poll();
         this.fsYhFnYQbW.remove(var4[0]);
         var1.accept(var4[0]);
      }
   }

   @Override
   public void close() {
      if (this.tellusData != null) {
         this.tellusData.close();
      }

      if (this.diffusion != null) {
         this.diffusion.close();
      }
   }

   @Override
   public boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
      return this.generateWith(var1, var2, var3);
   }

   public boolean generateWith(CwXxShgCBY var1, BlockIds var2, Cikeqxiaas var3) {
      if (this.diffusion != null) {
         if (fBiVZKDxsQ) {
            for (int var9 = 0; var9 < 12000 && !this.diffusion.ask(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe, 0.0); var9++) {
               try {
                  Thread.sleep(10L);
               } catch (InterruptedException var8) {
                  Thread.currentThread().interrupt();
                  return false;
               }
            }
         }

         CCRphoHVgo.NKppKJwlVn var10 = this.diffusion.take(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);
         if (var10 != null) {
            this.mgrWWuDmay(var1, var2, var3, var10);
         }

         return var10 != null;
      } else if (this.tellusData != null) {
         CCRphoHVgo.NKppKJwlVn var4 = this.tellusData.take(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);
         if (var4 == null) {
            var4 = this.tellusBuild(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);
         }

         long var5 = mCmSGAMZow(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);
         boolean var7 = this.ffZcdylPKb.contains(var5);
         fNqQGkQdon.set(var7);
         if (var7 && this.fsYhFnYQbW.add(var5)) {
            this.fJpcOhTjTk.add(new long[]{var5, System.currentTimeMillis() + 5000L});
         }

         if (var4 != null) {
            this.mgrWWuDmay(var1, var2, var3, var4);
         }

         return var4 != null;
      } else {
         return this.bigGlobe != null
            ? this.mdvCHPpLgp(var1, var2, var3)
            : this.mbtrqfHkVG(var1, var2, var3, (var1.fJYJIUJYPe < 8 || this.isFlat()) && !this.fMwvtFTeyd);
      }
   }

   private CCRphoHVgo.@Nullable NKppKJwlVn tellusBuild(int var1, int var2, int var3) {
      CCRphoHVgo.NKppKJwlVn var4 = null;
      if (this.tellusTiles != null && var3 < 8) {
         var4 = this.tellusTiles.build(var1, var2, var3, 32);
         if (var4 == null && Thread.currentThread().isInterrupted()) {
            return null;
         }
      }

      if (var4 == null) {
         var4 = this.mPJsbIZhdo(var1, var2, var3);
      }

      if (this.tellusOsm != null) {
         this.mhGXBCYEye(var4, var1, var2, var3);
      }

      if (this.tellus.hasTrees()) {
         this.mZWzugiVNE(var4, var1, var2, var3);
      }

      return var4;
   }

   private void mhGXBCYEye(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4) {
      if (this.tellusOsm.mxLWBRVVYT(var4)) {
         int[] var5 = new int[32];
         int[] var6 = new int[32];

         for (int var7 = 0; var7 < 32; var7++) {
            var5[var7] = var2 + var7 * var4 + (var4 >> 1);
            var6[var7] = var3 + var7 * var4 + (var4 >> 1);
         }

         long var8 = mCmSGAMZow(var2, var3, var4);

         CXvnLxlRQw.NqrVoTeIAR var14;
         try {
            var14 = this.tellusOsm.apply(var5, var6, 32, var4, var1.ground(), var1.biome());
            if (CXvnLxlRQw.fPTLzndtmH.get()[0]) {
               this.ffZcdylPKb.add(var8);
            } else {
               this.ffZcdylPKb.remove(var8);
            }
         } catch (RuntimeException | LinkageError var13) {
            if (!fGiMWuguJq) {
               fGiMWuguJq = true;
               fLtifxIGCt.warn("SGVulkanite could not ask tellus for its roads and buildings", var13);
            }

            return;
         }

         if (var14 != null) {
            for (int var10 = 0; var10 < 1024; var10++) {
               CXvnLxlRQw.NZpJEZmBew var11 = var14.buildings()[var10];
               if (var11 != null && var11.fuqSuPVYbE > 0) {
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

   private static long mCmSGAMZow(int var0, int var1, int var2) {
      int var3 = 32 * var2;
      return CqDxvKXvBA.mBcaepbyik(Integer.numberOfTrailingZeros(var2), Math.floorDiv(var0, var3), Math.floorDiv(var1, var3));
   }

   private static long midpjXLyIU(int var0, int var1, int var2) {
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

   private int mGTmrzXAjG(int var1, int var2, int var3, boolean var4) {
      int var5 = this.tellus.worldCover(var1, var2, var3);
      return var5 >= 0 ? var5 : (var4 ? 80 : this.tellus.coarseCover(var1, var2, var3));
   }

   private static long mhraxoniQw(long var0, boolean var2) {
      return var2 ? var0 ^ 144115188075855872L : var0;
   }

   private CGmSozTlAy.NlxNmaDUJR mDaWcyBOgU(long var1, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
      long var9 = mhraxoniQw(var1, var8 && !var7);
      CGmSozTlAy.NlxNmaDUJR var11 = this.fFyHoEThtd.get().at(var9, var6, var7);
      if (var11 != null) {
         return var11;
      }

      int var12 = cellX(var1) * var6 + var6 / 2;
      int var13 = cellZ(var1) * var6 + var6 / 2;
      int var14 = var7 ? 80 : this.mGTmrzXAjG(var12, var13, var6, var8);
      Holder var15 = var7 ? this.mPHrQmusmi(var13, this.mZkpfoNGEi() - var5) : this.tellus.coarseBiome(var12, var13, var14, false, false, var6);
      Holder var16 = var15 != null
         ? var15
         : this.fixjaYwFEn.m_203407_(QuartPos.m_175400_(var3), QuartPos.m_175400_(var5 + 1), QuartPos.m_175400_(var4), this.fMkVYMcAyg);
      BlockState[] var17 = this.fWwcSMwPQs.get(var16);
      BlockState[] var18 = coverSurface(var14, var16, var7);
      BlockState[] var19 = var17 != null && var17[2] != null && !var7
         ? var17
         : (var18 != null ? var18 : coverSurface(mhZJRBYUgZ(var16) ? 60 : 10, var16, var7));
      boolean var20 = !var7 && var14 == 0 && var5 > this.mZkpfoNGEi() && var5 - this.mZkpfoNGEi() <= this.mDrcYAeZmv() && this.tellus.maskSaysSea(var12, var13);
      var11 = new CGmSozTlAy.NlxNmaDUJR(var16, var19, var14, var20);
      this.fFyHoEThtd.get().mKGbxQRqMI(var9, var6, var7, var11);
      return var11;
   }

   private int mZkpfoNGEi() {
      return this.generator.m_6337_();
   }

   private int mDrcYAeZmv() {
      return Math.max(2, (int)Math.round(40.0 / this.tellus.metersPerBlock()));
   }

   private Holder<Biome> mPHrQmusmi(int var1, int var2) {
      double var3 = Math.abs(this.tellus.latitude(var1));
      boolean var5 = var2 * this.tellus.metersPerBlock() >= 200.0;
      ResourceKey var6 = var3 >= 75.0
         ? (var5 ? Biomes.f_48172_ : Biomes.f_48211_)
         : (var3 >= 58.0 ? (var5 ? Biomes.f_48171_ : Biomes.f_48168_) : (var5 ? Biomes.f_48170_ : (var3 < 25.0 ? Biomes.f_48166_ : Biomes.f_48167_)));
      return this.fLsMMpAvQs.m_9598_().m_255025_(Registries.f_256952_).m_255043_(var6);
   }

   private CCRphoHVgo.NKppKJwlVn mPJsbIZhdo(int var1, int var2, int var3) {
      short var4 = 1024;
      int[] var5 = new int[var4];
      int[] var6 = new int[var4];
      int[] var7 = new int[var4];
      Holder[] var8 = new Holder[var4];
      BlockState[] var9 = new BlockState[var4];
      BlockState[] var10 = new BlockState[var4];
      int var11 = var3 >> 1;
      int var12 = farGrid(var3);
      int var13 = this.mZkpfoNGEi();
      int[] var14 = new int[var4];
      HashMap var15 = new HashMap();

      for (int var16 = 0; var16 < var4; var16++) {
         int var17 = var1 + (var16 & 31) * var3 + var11;
         int var18 = var2 + (var16 >> 5) * var3 + var11;
         int var19 = this.tellus.farHeight(var17, var18, var3);
         var19 = var19 == Integer.MIN_VALUE ? var19 : Math.min(var19, this.fLsMMpAvQs.m_151558_() - 1);
         var14[var16] = var19;
         if (var19 != Integer.MIN_VALUE) {
            long var20 = midpjXLyIU(var17, var18, var12);
            boolean var22 = var19 <= var13;
            long var23 = mhraxoniQw(var20, var22);
            if (this.fFyHoEThtd.get().at(var23, var12, false) == null && !var15.containsKey(var23)) {
               int var25 = cellX(var20) * var12 + var12 / 2;
               int var26 = cellZ(var20) * var12 + var12 / 2;
               var15.put(var23, (Callable<>)() -> {
                  int var7x = this.mGTmrzXAjG(var25, var26, var12, var22);
                  if (var22 && (var7x == 0 || var7x == 80)) {
                     this.tellus.seaFloor(var25, var26, var13, var3);
                  }

                  return this.tellus.coarseBiome(var25, var26, var7x, false, false, var12);
               });
            }
         }
      }

      if (this.tellusData != null && var15.size() > 1) {
         this.tellusData.mzoqWJqbVv(List.copyOf(var15.values()));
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
            long var33 = midpjXLyIU(var28, var29, var12);
            CGmSozTlAy.NlxNmaDUJR var24 = this.mDaWcyBOgU(var33, var28, var29, var32, var12, false, var32 <= var13);
            if (var24.cover == 0 && var24.sea && var32 - var13 <= this.mDrcYAeZmv() || var32 <= var13 && (var24.cover == 0 || var24.cover == 80)) {
               var21 = true;
               int var34 = this.tellus.seaFloor(var28, var29, var13, var3);
               var32 = var34 != Integer.MIN_VALUE ? var34 : (var32 < var13 ? var32 : var13 - this.tellus.seaDepth());
            }

            if (var21) {
               var24 = this.mDaWcyBOgU(var33, var28, var29, var32, var12, true, false);
            }

            var5[var27] = var32;
            var6[var27] = var21 ? var13 : Integer.MIN_VALUE;
            var7[var27] = var24.cover;
            var8[var27] = var24.biome;
            var9[var27] = var24.surface == null ? null : var24.surface[0];
            var10[var27] = var24.surface == null ? null : var24.surface[1];
         }
      }

      return new CCRphoHVgo.NKppKJwlVn(var5, var6, var7, var8, var9, var10);
   }

   private void mgrWWuDmay(CwXxShgCBY var1, BlockIds var2, Cikeqxiaas var3, CCRphoHVgo.NKppKJwlVn var4) {
      BlockState var5 = Blocks.f_50069_.m_49966_();
      int var6 = var2.idFor(Blocks.f_49990_.m_49966_());
      boolean var7 = var1.fJYJIUJYPe >= 8;
      int var8 = var1.fJYJIUJYPe >> 1;

      for (int var9 = 0; var9 < 1024; var9++) {
         if (!var1.mVtdYfdCBB(var9)) {
            int var10 = var4.ground()[var9];
            if (var10 >= var1.minY) {
               int var11 = var1.flTmwsbifn + (var9 & 31) * var1.fJYJIUJYPe + var8;
               int var12 = var1.fqTsxLUCjG + (var9 >> 5) * var1.fJYJIUJYPe + var8;
               Holder var13 = var4.biome()[var9];
               int var14 = var3.mfutIYgmOA(var13, var3.mxDiFndUXe(var13), var11, var12);
               boolean var15 = var4.water()[var9] != Integer.MIN_VALUE;
               BlockState[] var16 = !var15 && !var4.paved()[var9] && var4.building()[var9] == null ? this.fWwcSMwPQs.get(var13) : null;
               BlockState var17 = var16 != null && var16[2] != null ? var16[0] : var4.top()[var9];
               BlockState var18 = var16 != null && var16[2] != null ? var16[1] : var4.filler()[var9];
               var1.mUCswTbKRc(var9, var1.minY, var10 - 3, var2.idFor(var5), var14, 15);
               var1.mUCswTbKRc(var9, Math.max(var1.minY, var10 - 3), var10, var2.idFor(var18 == null ? var5 : var18), var14, 15);
               var1.mUCswTbKRc(var9, var10, var10 + 1, var2.idFor(var17 == null ? var5 : var17), var14, 15);
               if (var15) {
                  var1.mUCswTbKRc(var9, var10 + 1, var4.water()[var9] + 1, var6, var14, 15);
               } else {
                  CXvnLxlRQw.NZpJEZmBew var19 = var4.building()[var9];
                  if (var19 != null) {
                     for (int var29 = 0; var29 < var19.fuqSuPVYbE; var29++) {
                        int var30 = Math.max(var10 + 1, var19.fNwdthdPfU[var29]);
                        int var31 = Math.min(var1.maxY, var19.fDVuTcblVX[var29] + 1);
                        if (var31 > var30) {
                           var1.mUCswTbKRc(var9, var30, var31, var2.idFor(var19.fHxtVMYtBn[var29]), var14, 15);
                        }
                     }
                  } else {
                     CMlVTAbKUC.NhSOjnmmxT var20 = var4.tree()[var9];
                     if (var20 != null) {
                        int var21 = var10 + 1;
                        int var22 = var4.treeBase()[var9];
                        if (var1.fJYJIUJYPe >= 8) {
                           CMlVTAbKUC.NPFGPetUSB[] var32 = var20.spans();
                           var1.mUCswTbKRc(var9, var21, Math.min(var1.maxY, var22 + var20.top()), var2.idFor(var32[var32.length - 1].state()), var14, 15);
                        } else {
                           for (CMlVTAbKUC.NPFGPetUSB var26 : var20.spans()) {
                              int var27 = Math.max(var21, var22 + var26.bottom());
                              int var28 = Math.min(var1.maxY, var22 + var26.top());
                              if (var28 > var27) {
                                 var1.mUCswTbKRc(var9, var27, var28, var2.idFor(var26.state()), var14, 15);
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

   private void mZWzugiVNE(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4) {
      if (this.diffusion != null) {
         this.fRaCuJUbSy.get().fTWQElcJRW.clear();
      }

      int var5 = var4 >> 1;

      for (int var6 = 0; var6 < 1024; var6++) {
         int var7 = var1.ground()[var6];
         if (var7 != Integer.MIN_VALUE && var1.water()[var6] == Integer.MIN_VALUE && !var1.paved()[var6] && var1.building()[var6] == null) {
            int var8 = var2 + (var6 & 31) * var4 + var5;
            int var9 = var3 + (var6 >> 5) * var4 + var5;
            if (var4 >= 8) {
               this.mzBqFClkcw(var1, var6, var8, var9, var7);
            } else {
               this.mEHVIcMvhZ(var1, var6, var8, var9, var2, var3, var4);
            }
         }
      }
   }

   private void mzBqFClkcw(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4, int var5) {
      Holder var6 = var1.biome()[var2];
      if (var1.cover()[var2] == 10 && var6 != null) {
         CGmSozTlAy.NJLrIuYzxG var7 = this.fOsdWAESGT.get(var6);
         if (var7 != null) {
            long var8 = var3 * -7046029254386353131L ^ var4 * -4417276706812531889L ^ this.seed;
            var8 ^= var8 >>> 29;
            var8 *= -4658895280553007687L;
            var8 ^= var8 >>> 32;
            if (!((var8 >>> 11) * 1.110223E-16F >= var7.covered)) {
               CMlVTAbKUC var10 = var7.set.pick((var8 * -7723592293110705685L >>> 11) * 1.110223E-16F);
               int var11 = Math.max(1, var10.mUHAdTymVC());
               int var12 = (int)(var8 & 3L);
               CMlVTAbKUC.NhSOjnmmxT var13 = null;

               for (int var14 = 0; var13 == null && var14 < 4; var14++) {
                  var8 = var8 * -4658895280553007687L + -7046029254386353131L;
                  var13 = var10.mPizuLrstE(
                     var12,
                     (int)Math.floorMod((long)(var8 >>> 8), (long)(2 * var11 + 1)) - var11,
                     (int)Math.floorMod((long)(var8 >>> 32), (long)(2 * var11 + 1)) - var11
                  );
               }

               if (var13 == null) {
                  var13 = var10.mPizuLrstE(var12, 0, 0);
               }

               if (var13 != null) {
                  var1.tree()[var2] = var13;
                  var1.treeBase()[var2] = var5 + 1;
               }
            }
         }
      }
   }

   private CGmSozTlAy.NYZnaSxXeR mFxNsuhMDI(int var1, int var2, int var3) {
      return this.maRkGuGWJv(var1, var2, var3, this::mpHhiOtcQa);
   }

   private CGmSozTlAy.NYZnaSxXeR maRkGuGWJv(int var1, int var2, int var3, CGmSozTlAy.NshfUomOft var4) {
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

      CGmSozTlAy.NYZnaSxXeR var24 = new CGmSozTlAy.NYZnaSxXeR();
      int[] var25 = new int[1024];

      for (int var14 = 0; var14 < 2; var14++) {
         if (var14 == 1) {
            for (int var15 = 0; var15 < 1024; var15++) {
               var24.start[var15 + 1] = var24.start[var15] + var25[var15];
            }

            var24.fUUHlEEWhy = new int[var24.start[1024]];
            var24.fCwLvedUWU = new BlockState[var24.fUUHlEEWhy.length];
            Arrays.fill(var25, 0);
         }

         for (CUmYUxeaHE.NSnJiHIebr var16 : var11) {
            for (int var17 = 0; var17 < var16.positions().length; var17++) {
               long var18 = var16.positions()[var17];
               int var20 = BlockPos.m_121983_(var18) - var1 - var6;
               int var21 = BlockPos.m_122015_(var18) - var2 - var6;
               if (var20 >= 0 && var21 >= 0 && var20 < var5 && var21 < var5 && var20 % var3 == 0 && var21 % var3 == 0) {
                  int var22 = var21 / var3 << 5 | var20 / var3;
                  if (var14 == 1) {
                     int var23 = var24.start[var22] + var25[var22];
                     var24.fUUHlEEWhy[var23] = BlockPos.m_122008_(var18);
                     var24.fCwLvedUWU[var23] = var16.states()[var17];
                  }

                  var25[var22]++;
               }
            }
         }
      }

      return var24;
   }

   private CUmYUxeaHE.NSnJiHIebr mpHhiOtcQa(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      CUmYUxeaHE.NSnJiHIebr var5 = this.ftWPBlcCZv.get(var3);
      if (var5 != null) {
         return var5;
      }

      long var6 = System.nanoTime();
      CUmYUxeaHE.NSnJiHIebr var8 = this.decorate(var1, var2);
      DECORATION_TIMES.addAndGet(0, System.nanoTime() - var6);
      DECORATION_TIMES.incrementAndGet(1);
      this.ftWPBlcCZv.put(var3, var8);
      return var8;
   }

   private CUmYUxeaHE.NSnJiHIebr decorate(int var1, int var2) {
      CGmSozTlAy.NBwYzctbNN var3 = this.fTiLQZyqAD.get();
      Sampler var4 = this.fMkVYMcAyg;
      BiomeSource var5 = this.fixjaYwFEn;
      HashSet var6 = new HashSet();

      for (int var7 = var2 - 1; var7 <= var2 + 1; var7++) {
         for (int var8 = var1 - 1; var8 <= var1 + 1; var8++) {
            for (int var9 = 0; var9 < 16; var9++) {
               int var10 = (var8 << 4) + (var9 & 3) * 4 + 2;
               int var11 = (var7 << 4) + (var9 >> 2) * 4 + 2;
               int var12 = var3.surface(Types.OCEAN_FLOOR_WG, var10, var11);
               var6.add(var5.m_203407_(QuartPos.m_175400_(var10), QuartPos.m_175400_(var12), QuartPos.m_175400_(var11), this.fMkVYMcAyg));
            }
         }
      }

      CUmYUxeaHE.NSnJiHIebr var15 = this.decoration
         .run(
            var1,
            var2,
            var3,
            var2x -> var5.m_203407_(
               QuartPos.m_175400_(var2x.m_123341_()), QuartPos.m_175400_(var2x.m_123342_()), QuartPos.m_175400_(var2x.m_123343_()), this.fMkVYMcAyg
            ),
            var6,
            var3x -> this.alpina.decorate(var3x, this.fLsMMpAvQs, var1, var2)
         );
      int var16 = 0;
      long[] var17 = var15.positions();
      BlockState[] var18 = var15.states();

      for (int var19 = 0; var19 < var17.length; var19++) {
         long var20 = var17[var19];
         int var14 = var3.surface(Types.OCEAN_FLOOR_WG, BlockPos.m_121983_(var20), BlockPos.m_122015_(var20));
         if (BlockPos.m_122008_(var20) >= var14 - 3) {
            var17[var16] = var20;
            var18[var16++] = var18[var19];
         }
      }

      this.mUtpMQwiuu(var1, var2, var17, var18, var16, var3, var5);
      return var16 == var17.length ? var15 : new CUmYUxeaHE.NSnJiHIebr(Arrays.copyOf(var17, var16), Arrays.copyOf(var18, var16));
   }

   private void mUtpMQwiuu(int var1, int var2, long[] var3, BlockState[] var4, int var5, CGmSozTlAy.NBwYzctbNN var6, BiomeResolver var7) {
      BitSet var8 = new BitSet(256);

      for (int var9 = 0; var9 < var5; var9++) {
         long var10 = var3[var9];
         int var12 = BlockPos.m_121983_(var10);
         int var13 = BlockPos.m_122015_(var10);
         if (var12 >> 4 == var1
            && var13 >> 4 == var2
            && (var4[var9].m_204336_(BlockTags.f_13106_) || var4[var9].m_204336_(BlockTags.f_13035_))
            && BlockPos.m_122008_(var10) > var6.surface(Types.OCEAN_FLOOR_WG, var12, var13) + 1) {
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
            Holder var21 = var7.m_203407_(QuartPos.m_175400_(var11), QuartPos.m_175400_(var26), QuartPos.m_175400_(var25), this.fMkVYMcAyg);
            CGmSozTlAy.NhJsThMteW var22 = this.fSSOAexJsU.computeIfAbsent(var21, var0 -> new CGmSozTlAy.NhJsThMteW());
            var22.myZFEUHleH(var18, var20);
            this.fXUQiAWkKO.myZFEUHleH(var18, var20);
         }
      }
   }

   private double mvcHcKHVxA(Holder<Biome> var1, double var2, CGmSozTlAy.NJLrIuYzxG var4) {
      CGmSozTlAy.NhJsThMteW var5 = this.fSSOAexJsU.get(var1);
      double var6 = var5 == null ? Double.NaN : var5.mkWAvkpzuY();
      if (Double.isNaN(var6)) {
         var6 = this.fXUQiAWkKO.mkWAvkpzuY();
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
                  CUmYUxeaHE.NSnJiHIebr var11 = this.mpHhiOtcQa(var10, var9);
                  BitSet var12 = new BitSet(256);
                  CGmSozTlAy.NBwYzctbNN var13 = this.fTiLQZyqAD.get();

                  for (int var14 = 0; var14 < var11.positions().length; var14++) {
                     long var15 = var11.positions()[var14];
                     int var17 = BlockPos.m_121983_(var15);
                     int var18 = BlockPos.m_122015_(var15);
                     if (var17 >> 4 == var10
                        && var18 >> 4 == var9
                        && (var11.states()[var14].m_204336_(BlockTags.f_13035_) || var11.states()[var14].m_204336_(BlockTags.f_13106_))
                        && BlockPos.m_122008_(var15) > var13.surface(Types.OCEAN_FLOOR_WG, var17, var18) + 1) {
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
                        Holder var24 = this.fixjaYwFEn.m_203407_(var33 >> 2, var37 + 1 >> 2, var16 >> 2, this.fMkVYMcAyg);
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
            CGmSozTlAy.NBwYzctbNN var32 = this.fTiLQZyqAD.get();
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
                  CUmYUxeaHE.NSnJiHIebr var42 = this.mpHhiOtcQa(var39, var36);

                  for (int var43 = 0; var43 < var42.positions().length; var43++) {
                     long var45 = var42.positions()[var43];
                     int var47 = BlockPos.m_121983_(var45);
                     int var23 = BlockPos.m_122015_(var45);
                     if (var47 >> 4 == var39
                        && var23 >> 4 == var36
                        && var42.states()[var43].m_204336_(BlockTags.f_13106_)
                        && BlockPos.m_122008_(var45) == var32.surface(Types.OCEAN_FLOOR_WG, var47, var23)) {
                        var28++;
                     }

                     if (var42.states()[var43].m_204336_(BlockTags.f_13035_)) {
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
      CwXxShgCBY var1, BlockIds var2, int var3, int var4, int var5, int var6, Holder<Biome> var7, int var8, BlockState @Nullable [] var9, double var10
   ) {
      CMlVTAbKUC.NhSOjnmmxT var12 = this.alpinaTreeColumn(var4, var5, var6, var7, var9, var10);
      if (var12 != null) {
         int var13 = var6 + 1;
         CMlVTAbKUC.NPFGPetUSB[] var14 = var12.spans();
         if (var1.fJYJIUJYPe >= 8) {
            var1.mUCswTbKRc(var3, var13, Math.min(var1.maxY, var13 + var12.top()), var2.idFor(var14[var14.length - 1].state()), var8, 15);
         } else {
            int var15 = var13;

            for (CMlVTAbKUC.NPFGPetUSB var19 : var14) {
               int var20 = Math.max(var15, var13 + var19.bottom());
               int var21 = Math.min(var1.maxY, var13 + var19.top());
               if (var21 > var20) {
                  var1.mUCswTbKRc(var3, var20, var21, var2.idFor(var19.state()), var8, 15);
                  var15 = var21;
               }
            }
         }
      }
   }

   private CMlVTAbKUC.@Nullable NhSOjnmmxT alpinaTreeColumn(int var1, int var2, int var3, Holder<Biome> var4, BlockState @Nullable [] var5, double var6) {
      if (var5 != null && this.alpina.treeSoil(var5[0])) {
         double var8 = this.alpina.treeChance(var1, var2, var3 + 1, var6);
         if (var8 <= 0.0) {
            return null;
         }

         Map var10 = this.mlEfxdjpzA();
         long var11 = var1 * -7046029254386353131L ^ var2 * -4417276706812531889L ^ this.seed ^ 25214903917L;
         var11 ^= var11 >>> 29;
         var11 *= -4658895280553007687L;
         var11 ^= var11 >>> 32;
         String var13 = this.alpina.treeKind(var4, var1, var3 + 1, var2, (var11 * -7723592293110705685L >>> 11) * 1.110223E-16F, var6);
         CGmSozTlAy.NJLrIuYzxG var14 = (CGmSozTlAy.NJLrIuYzxG)var10.get(var13);
         if (var14 != null && !((var11 >>> 11) * 1.110223E-16F >= this.mvcHcKHVxA(var4, var8, var14))) {
            CMlVTAbKUC var15 = var14.set.pick((var11 * -2960836687051489901L >>> 11) * 1.110223E-16F);
            int var16 = Math.max(1, var15.mUHAdTymVC());
            int var17 = (int)(var11 & 3L);
            CMlVTAbKUC.NhSOjnmmxT var18 = null;

            for (int var19 = 0; !woody(var18) && var19 < 6; var19++) {
               var11 = var11 * -4658895280553007687L + -7046029254386353131L;
               var18 = var15.mPizuLrstE(
                  var17,
                  (int)Math.floorMod((long)(var11 >>> 8), (long)(2 * var16 + 1)) - var16,
                  (int)Math.floorMod((long)(var11 >>> 32), (long)(2 * var16 + 1)) - var16
               );
            }

            return woody(var18) ? var18 : var15.mPizuLrstE(var17, 0, 0);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean woody(CMlVTAbKUC.@Nullable NhSOjnmmxT var0) {
      if (var0 == null) {
         return false;
      }

      for (CMlVTAbKUC.NPFGPetUSB var4 : var0.spans()) {
         if (var4.top() > 0 && (var4.state().m_204336_(BlockTags.f_13035_) || var4.state().m_204336_(BlockTags.f_13106_))) {
            return true;
         }
      }

      return false;
   }

   private Map<String, CGmSozTlAy.NJLrIuYzxG> mlEfxdjpzA() {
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
         Holder var6 = (Holder)this.fixjaYwFEn.m_207840_().iterator().next();
         long[] var7 = Arrays.copyOf(fRHkdkGMHp, 12);
         int var8 = this.alpina.treeCell();

         for (String var10 : CwZGvNrAsZ.TREE_KINDS) {
            CzlsxHFkGH.NaFksecxuS var11;
            try {
               var11 = CrTqrOLcrt.grownBy(
                  "terra alpina " + var10, var7, (var2, var3x) -> this.alpina.growTree(var2, var10, var3x), var6, this.generator, this.fLsMMpAvQs
               );
            } catch (RuntimeException | LinkageError var22) {
               var11 = null;
            }

            if (var11 != null) {
               long var12 = 0L;

               for (CMlVTAbKUC var17 : var11.variants()) {
                  int var18 = var17.mUHAdTymVC();

                  for (int var19 = -var18; var19 <= var18; var19++) {
                     for (int var20 = -var18; var20 <= var18; var20++) {
                        var12 += woody(var17.mPizuLrstE(0, var19, var20)) ? 1L : 0L;
                     }
                  }
               }

               var5.put(var10, new CGmSozTlAy.NJLrIuYzxG(var11, (double)var12 / var11.variants().length / (var8 * var8)));
            }
         }

         if (this.decoration != null) {
            for (int[] var25 : this.alpina.forestSpots(4)) {
               for (int var26 = 0; var26 < 9; var26++) {
                  this.mpHhiOtcQa((var25[0] >> 4) + var26 % 3 - 1, (var25[1] >> 4) + var26 / 3 - 1);
               }
            }
         }

         fLtifxIGCt.info(
            "SGVK D0122 {} {} {}",
            new Object[]{var5.size(), (System.nanoTime() - var3) / 1000000L, String.format(Locale.ROOT, "%.2f", this.fXUQiAWkKO.mkWAvkpzuY())}
         );
         this.alpinaTrees = var5;
         return var5;
      }
   }

   private boolean mbtrqfHkVG(CwXxShgCBY var1, BlockIds var2, Cikeqxiaas var3, boolean var4) {
      int var5 = var1.fJYJIUJYPe;
      int var6 = var5 >> 1;
      ChCnTdxhgr.NbSwRQLmwp var7 = this.fSbQyKcdoe.get();
      if (var4 && var5 < 8) {
         this.fMFUDsDvvc.get().begin(var1.flTmwsbifn, var1.fqTsxLUCjG, 32 * var5);
      }

      List var8 = this.fHhDGQcAWA.get();
      var8.clear();
      if (this.flatStructures != null && var5 <= 8) {
         this.flatStructures.placementsIn(var1.flTmwsbifn, var1.fqTsxLUCjG, 32 * var5, var8);
         if (this.fLevXYcdgH.get() == null) {
            this.fLevXYcdgH.set(new BlockState[var1.maxY - var1.minY]);
         }
      }

      BlockState[] var9 = this.fLevXYcdgH.get();
      float[] var10 = !var4 && this.alpina != null ? this.alpina.heights(var1.flTmwsbifn, var1.fqTsxLUCjG, var5) : null;
      this.fyRbiudlgA.set(var10);
      this.fJfemacHSA.set(var10 != null && var5 <= 64 ? this.alpina.lakes(var1.flTmwsbifn, var1.fqTsxLUCjG, var5, var10) : null);
      CGmSozTlAy.NYZnaSxXeR var11 = var4 && this.decoration != null && var5 < 8 ? this.mFxNsuhMDI(var1.flTmwsbifn, var1.fqTsxLUCjG, var5) : null;
      BlockState[] var12 = var11 == null ? null : this.fxYeOfRZHd.get();
      if (var11 != null && var12 == null) {
         var12 = new BlockState[var1.maxY - var1.minY + 1];
         this.fxYeOfRZHd.set(var12);
      }

      for (int var13 = 0; var13 < 1024; var13++) {
         if (!var1.mVtdYfdCBB(var13)) {
            if (Thread.currentThread().isInterrupted()) {
               return false;
            }

            int var14 = var1.flTmwsbifn + (var13 & 31) * var5 + var6;
            int var15 = var1.fqTsxLUCjG + (var13 >> 5) * var5 + var6;
            if (!var4) {
               this.maMeRSfWzz(var1, var2, var3, var13, var14, var15, var7);
            } else {
               NoiseColumn var16;
               try {
                  var16 = CRzClcefCS.mhxRWimpmO(this.generator, var14, var15, this.fLsMMpAvQs, this.fJniRXklJw);
               } catch (RuntimeException var31) {
                  continue;
               }

               int var17 = Integer.MIN_VALUE;

               for (int var18 = var1.maxY - 1; var18 >= var1.minY; var18--) {
                  if (!var16.m_183556_(var18).m_60795_()) {
                     var17 = var18;
                     break;
                  }
               }

               if (var17 != Integer.MIN_VALUE) {
                  int var32 = var17;

                  while (var32 > var1.minY && !var16.m_183556_(var32).m_60819_().m_76178_()) {
                     var32--;
                  }

                  boolean var19 = var32 < var17;
                  int var20 = var8.isEmpty() ? Integer.MIN_VALUE : this.mDoonJCGAE(var8, var14, var15, var9, var1.minY);
                  Holder var21 = this.fixjaYwFEn
                     .m_203407_(QuartPos.m_175400_(var14), QuartPos.m_175400_(var32 + 1), QuartPos.m_175400_(var15), this.fMkVYMcAyg);
                  if (this.beta != null) {
                     var21 = this.beta
                        .injected(this.fLsMMpAvQs, var21, QuartPos.m_175400_(var14), QuartPos.m_175400_(var32 + 1), QuartPos.m_175400_(var15), false);
                  }

                  int var22 = var3.mfutIYgmOA(var21, var3.mxDiFndUXe(var21), var14, var15);
                  BlockState[] var23 = this.surfaceAt(var21, var14, var15, var32, var19, var16.m_183556_(var32));
                  if (this.alpina != null && !var16.m_183556_(var32).m_60795_()) {
                     BlockState var24 = var16.m_183556_(var32 - 1).m_60795_() ? var16.m_183556_(var32) : var16.m_183556_(var32 - 1);
                     this.fXBUNzDIXk
                        .computeIfAbsent(var21, var0 -> new ConcurrentHashMap<>())
                        .computeIfAbsent(List.of(var16.m_183556_(var32), var24), var0 -> new AtomicInteger())
                        .incrementAndGet();
                  }

                  int var33 = var23 == null ? var32 + 1 : var32 - 3;
                  int var25 = var1.minY;
                  BlockState var26 = var16.m_183556_(var25);
                  int var27 = Math.max(var17, var20);
                  int var28 = Integer.MAX_VALUE;
                  if (var11 != null) {
                     for (int var29 = var11.start[var13]; var29 < var11.start[var13 + 1]; var29++) {
                        int var30 = var11.fUUHlEEWhy[var29];
                        if (var30 >= var1.minY && var30 < var1.maxY) {
                           var12[var30 - var1.minY] = var11.fCwLvedUWU[var29];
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
                                    : (var34 >= var33 && var34 <= var32 ? (var34 == var32 ? var23[0] : var23[1]) : var16.m_183556_(var34))
                              )
                        );
                     if (var35 != var26) {
                        if (var26 != null && !var26.m_60795_()) {
                           var1.mUCswTbKRc(var13, var25, var34, var2.idFor(var26), var22, 15);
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
                     if (!this.fNidXSDSDe) {
                        this.fNidXSDSDe = true;
                        drewStructure = new int[]{var14, var20, var15};
                     }
                  } else {
                     if (!var19 && this.isFlat() && ((Biome)var21.m_203334_()).m_198904_(new BlockPos(var14, var17 + 1, var15))) {
                        var1.mUCswTbKRc(var13, var17 + 1, var17 + 2, var2.idFor(Blocks.f_50125_.m_49966_()), var22, 15);
                     }

                     if (!var19 && var11 == null) {
                        this.decorate(var1, var2, var13, var14, var15, var32, var21, var22, var23 == null ? var16.m_183556_(var32) : var23[0], var7, false);
                     }
                  }
               }
            }
         }
      }

      if (var4 && var5 < 8) {
         this.fMFUDsDvvc.get().tile.mBrkMDsCYR();
      }

      return true;
   }

   private void decorate(
      CwXxShgCBY var1,
      BlockIds var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Holder<Biome> var7,
      int var8,
      BlockState var9,
      ChCnTdxhgr.NbSwRQLmwp var10,
      boolean var11
   ) {
      this.decorate(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, true);
   }

   private void decorate(
      CwXxShgCBY var1,
      BlockIds var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Holder<Biome> var7,
      int var8,
      BlockState var9,
      ChCnTdxhgr.NbSwRQLmwp var10,
      boolean var11,
      boolean var12
   ) {
      int var13 = var6 + 1;
      boolean var14 = CrTqrOLcrt.hasExtracted(var7);
      if (!var14) {
         this.meQfvZgArr(var7, var4, var5);
      }

      ChCnTdxhgr.NkkaCWtShD var15 = var14 ? CrTqrOLcrt.ruleFor(var7) : null;
      ChCnTdxhgr.NALvVqxbyA var16 = var1.fJYJIUJYPe < 8 && !var11 ? this.fMFUDsDvvc.get() : null;
      if (var12 && (var16 != null || var15 != null) && ChCnTdxhgr.sample(this.seed, var4, var5, var6 + 1, var15, var16, var10) && var10.fhXHMShIWx) {
         var13 = this.mUmbXysiNl(var1, var2, var3, var10, var13, var8);
      }

      if (var14 && var1.fJYJIUJYPe < 8 && var13 == var6 + 1 && CrTqrOLcrt.hasLearnedPlants(var7)) {
         CMbyHNvHHS.NPodjheKBF var17 = CrTqrOLcrt.foliageFor(var7);
         BlockState[] var18 = var17 == null ? null : CMbyHNvHHS.mCQSnyzPgQ(this.seed, var4, var6 + 1, var5, var9, var17);
         if (var18 != null) {
            for (BlockState var22 : var18) {
               var1.mUCswTbKRc(var3, var13, var13 + 1, var2.idFor(var22), var8, 15);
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
      int var6 = this.generator.m_6337_() - 1;
      StringBuilder var7 = new StringBuilder(var5[0] + " " + var5[1] + ": sea top " + var6);

      for (int var11 : new int[]{1, 64, 1024}) {
         int var12 = this.tellus.coarseCover(var5[0], var5[1], var11);
         Holder var13 = this.tellus.coarseBiome(var5[0], var5[1], var12, false, false, var11);
         var7.append(" | stride ")
            .append(var11)
            .append(": height ")
            .append(this.tellus.farHeight(var5[0], var5[1], var11))
            .append(" floor ")
            .append(this.tellus.seaFloor(var5[0], var5[1], this.generator.m_6337_(), var11))
            .append(" worldcover ")
            .append(this.tellus.worldCover(var5[0], var5[1], var11))
            .append(" cover ")
            .append(var12)
            .append(" biome ")
            .append(var13 == null ? "?" : var13.m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?"));
      }

      for (int var20 : new int[]{1, 4, 8, 64, 1024}) {
         int var21 = 32 * var20;
         int var22 = Math.floorDiv(var5[0], var21) * var21;
         int var14 = Math.floorDiv(var5[1], var21) * var21;
         CCRphoHVgo.NKppKJwlVn var15 = this.tellusBuild(var22, var14, var20);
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
            .append(var15.biome()[var16] == null ? "?" : var15.biome()[var16].m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?"));
      }

      return var7.toString();
   }

   public int[] tellusBlockAt(double var1, double var3) {
      return this.tellus.blockAt(var1, var3);
   }

   public static String tellusCounts() {
      return CXmsoItIRc.fzOpNeICZa.get() + " worked out";
   }

   private void maMeRSfWzz(CwXxShgCBY var1, BlockIds var2, Cikeqxiaas var3, int var4, int var5, int var6, ChCnTdxhgr.NbSwRQLmwp var7) {
      long var8 = System.nanoTime();
      float[] var12 = this.fyRbiudlgA.get();
      int var10;
      int var11;
      if (var12 != null) {
         var10 = J17.clamp((int)Math.floor(var12[var4]), var1.minY, var1.maxY - 2);
         short[] var13 = this.fJfemacHSA.get();
         var11 = var13 != null && var13[var4] > var10 ? Math.min(var13[var4], var1.maxY - 1) : var10;
      } else {
         try {
            var10 = CRzClcefCS.mFFRfJjUYB(this.generator, var5, var6, Types.OCEAN_FLOOR_WG, this.fLsMMpAvQs, this.fJniRXklJw) - 1;
            var11 = CRzClcefCS.mFFRfJjUYB(this.generator, var5, var6, Types.WORLD_SURFACE_WG, this.fLsMMpAvQs, this.fJniRXklJw) - 1;
         } catch (RuntimeException var29) {
            return;
         }
      }

      if (var10 >= var1.minY) {
         boolean var30 = var11 > var10;
         long var14 = System.nanoTime();
         int var16 = farGrid(var1.fJYJIUJYPe);
         long var17 = (long)Math.floorDiv(var5, var16) << 32 | Math.floorDiv(var6, var16) & 4294967295L;
         CGmSozTlAy.NlxNmaDUJR var19 = this.fFyHoEThtd.get().at(var17, var16, var30);
         Holder var20;
         BlockState[] var21;
         if (var19 != null) {
            var20 = var19.biome;
            var21 = var19.surface;
         } else {
            long var22 = System.nanoTime();
            var20 = var12 != null
               ? (var30 ? this.alpina.lakeBiome(var11 - var12[var4]) : this.alpina.biome(var5, var10, var6, CwZGvNrAsZ.slope(var12, var4, var1.fJYJIUJYPe)))
               : this.fixjaYwFEn.m_203407_(QuartPos.m_175400_(var5), QuartPos.m_175400_(var10 + 1), QuartPos.m_175400_(var6), this.fMkVYMcAyg);
            if (this.beta != null) {
               var20 = this.beta.injected(this.fLsMMpAvQs, var20, QuartPos.m_175400_(var5), QuartPos.m_175400_(var10 + 1), QuartPos.m_175400_(var6), true);
            }

            long var24 = System.nanoTime();
            var21 = this.surfaceAt(var20, var5, var6, var10, var30, null);
            if (var21 == null && var12 != null) {
               var21 = this.miZZzHnVIH(var20, CwZGvNrAsZ.slope(var12, var4, var1.fJYJIUJYPe), var30);
            }

            if (var21 == null && this.tellus == null && var12 == null) {
               var21 = this.columnSurface(var5, var6, var10);
            }

            if (fyHvWLYzdv) {
               FAR_TIMES.addAndGet(2, System.nanoTime() - var24);
               FAR_TIMES.addAndGet(1, var24 - var22);
            }

            var19 = new CGmSozTlAy.NlxNmaDUJR(var20, var21, -1, false);
            this.fFyHoEThtd.get().mKGbxQRqMI(var17, var16, var30, var19);
         }

         int var32 = var3.mxDiFndUXe(var20);
         long var23 = System.nanoTime();
         if (fyHvWLYzdv) {
            FAR_TIMES.addAndGet(0, var14 - var8);
         }

         BlockState var27 = Blocks.f_50069_.m_49966_();
         var1.mUCswTbKRc(var4, var1.minY, var10 - 3, var2.idFor(var27), var32, 15);
         var1.mUCswTbKRc(var4, var10 - 3, var10, var2.idFor(var21 == null ? var27 : var21[1]), var32, 15);
         var1.mUCswTbKRc(var4, var10, var10 + 1, var2.idFor(var21 == null ? var27 : var21[0]), var32, 15);
         if (var30) {
            var1.mUCswTbKRc(var4, var10 + 1, var11 + 1, var2.idFor(Blocks.f_49990_.m_49966_()), var32, 15);
         } else {
            if (var12 != null) {
               this.alpinaTree(var1, var2, var4, var5, var6, var10, var20, var32, var21, CwZGvNrAsZ.slope(var12, var4, var1.fJYJIUJYPe));
            } else if (CrTqrOLcrt.hasExtracted(var20)) {
               ChCnTdxhgr.NkkaCWtShD var28 = CrTqrOLcrt.ruleFor(var20);
               if (var28 != null && ChCnTdxhgr.sample(this.seed, var5, var6, var10 + 1, var28, null, var7) && var7.fhXHMShIWx) {
                  this.mUmbXysiNl(var1, var2, var4, var7, var10 + 1, var32);
               }
            } else {
               this.meQfvZgArr(var20, var5, var6);
            }
         }
      }
   }

   private void mEHVIcMvhZ(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.fVIwBeuxbN;
      int var9 = Math.floorDiv(var3, var8);
      int var10 = Math.floorDiv(var4, var8);
      int var11 = this.fdkscrVdOO / var8 + 1;
      CMlVTAbKUC.NhSOjnmmxT var12 = null;
      int var13 = 0;
      CGmSozTlAy.NrSkdMhNqd var14 = this.fRaCuJUbSy.get();

      for (int var15 = -var11; var15 <= var11; var15++) {
         for (int var16 = -var11; var16 <= var11; var16++) {
            int var17 = var9 + var15;
            int var18 = var10 + var16;
            CGmSozTlAy.NQAdcZeNGu var19 = var14.at(var17, var18, () -> this.cellTree(var1, var17, var18, var5, var6, var7));
            if (var19 != null) {
               CMlVTAbKUC.NhSOjnmmxT var20 = var19.template.mPizuLrstE(var19.rotation, var3 - var19.x, var4 - var19.z);
               if (var20 != null) {
                  int var21 = var19.base;
                  if (var12 == null || var21 + var20.top() > var13 + var12.top()) {
                     var12 = var20;
                     var13 = var21;
                  }
               }
            }
         }
      }

      var1.tree()[var2] = var12;
      var1.treeBase()[var2] = var13;
   }

   private CGmSozTlAy.@Nullable NQAdcZeNGu cellTree(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.diffusion != null) {
         return this.diffusionTree(var1, var2, var3, var4, var5, var6);
      }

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
         if (var12 == Integer.MIN_VALUE || var12 <= this.generator.m_6337_()) {
            return null;
         }

         var13 = this.tellus.coarseCover(var8, var9, var6);
         var14 = this.tellus.coarseBiome(var8, var9, var13, false, false, var6);
      }

      if (var14 != null && var13 >= 0 && this.tellus.placesTree(var13, var14, var8, var9, var7[2])) {
         CGmSozTlAy.NJLrIuYzxG var16 = this.fOsdWAESGT.get(var14);
         return var16 == null
            ? null
            : new CGmSozTlAy.NQAdcZeNGu(
               var8, var9, var12, var16.set.pick((var7[2] * -7046029254386353131L >>> 11) * 1.110223E-16F), (int)Math.floorMod(var7[2] >>> 7, 4L)
            );
      } else {
         return null;
      }
   }

   private CGmSozTlAy.@Nullable NQAdcZeNGu diffusionTree(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4, int var5, int var6) {
      long var7 = var2 * -7046029254386353131L ^ var3 * -4417276706812531889L ^ this.seed;
      var7 ^= var7 >>> 29;
      var7 *= -4658895280553007687L;
      var7 ^= var7 >>> 32;
      int var9 = var2 * this.fVIwBeuxbN + (int)Math.floorMod((long)(var7 >>> 40), (long)this.fVIwBeuxbN);
      int var10 = var3 * this.fVIwBeuxbN + (int)Math.floorMod((long)(var7 >>> 48), (long)this.fVIwBeuxbN);
      int var11 = Math.floorDiv(var9 - var4, var6);
      int var12 = Math.floorDiv(var10 - var5, var6);
      boolean var13 = var11 < 0 || var11 > 31 || var12 < 0 || var12 > 31;
      int var14 = Math.max(0, Math.min(31, var11));
      int var15 = Math.max(0, Math.min(31, var12));
      int var16 = var15 << 5 | var14;
      Holder var17 = var1.biome()[var16];
      if (var17 != null && var1.ground()[var16] != Integer.MIN_VALUE && var1.water()[var16] == Integer.MIN_VALUE && var1.cover()[var16] == 10) {
         CGmSozTlAy.NJLrIuYzxG var18 = this.fOsdWAESGT.get(var17);
         Double var19 = this.fXFrTdaeUy.get(var17);
         if (var18 != null && var19 != null && !((var7 * -7723592293110705685L >>> 11) * 1.110223E-16F >= var19)) {
            int var20 = var13 ? this.diffusion.footGround(var9, var10) : var1.ground()[var16];
            if (var20 == Integer.MIN_VALUE) {
               var20 = var1.ground()[var16];
            }

            return var20 < this.generator.m_6337_() - 1
               ? null
               : new CGmSozTlAy.NQAdcZeNGu(var9, var10, var20 + 1, var18.set.pick((var7 >>> 11) * 1.110223E-16F), (int)Math.floorMod(var7 >>> 7, 4L));
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void mDiBKYjmqR() {
      try {
         CrTqrOLcrt.read(
            this.fLsMMpAvQs.m_9598_(),
            this.fixjaYwFEn.m_207840_(),
            this.fLsMMpAvQs.m_141937_(),
            this.fLsMMpAvQs.m_151558_() - 1,
            this.generator.m_6337_() + 8,
            this.generator,
            this.fLsMMpAvQs
         );
      } catch (RuntimeException | LinkageError var10) {
         fLtifxIGCt.warn("SGVulkanite could not read the tree shapes of {}", this.fLsMMpAvQs.m_46472_().m_135782_(), var10);
         return;
      }

      int var1 = 0;

      for (Holder var3 : this.fixjaYwFEn.m_207840_()) {
         CzlsxHFkGH.NaFksecxuS var4 = CrTqrOLcrt.templatesOf(var3);
         ChCnTdxhgr.NkkaCWtShD var5 = CrTqrOLcrt.ruleFor(var3);
         if (var5 == null && var3.m_203543_().map(var1x -> CrYiZJjtaT.asVanillaHasIt(var1x.m_135782_().toString(), var3)).orElse(false)) {
            var5 = COOcuACjjM.mYqKzUzPVd(var3);
         }

         double var6 = var5 == null ? 0.0 : var5.treesPerChunk();
         if (var4 != null && !(var6 <= 0.0)) {
            double var8 = var6 * this.fVIwBeuxbN * this.fVIwBeuxbN / 256.0;
            this.fXFrTdaeUy.put(var3, Math.min(1.0, var8));
            this.fOsdWAESGT.put(var3, new CGmSozTlAy.NJLrIuYzxG(var4, Math.min(0.95, this.mzjKqjJbqP(var4) * var8)));
            var1 = Math.max(var1, var4.maxRadius());
         }
      }

      this.fdkscrVdOO = Math.max(this.fdkscrVdOO, var1);
      fLtifxIGCt.info(
         "SGVK D0123 {} {} {}",
         new Object[]{
            this.fOsdWAESGT.size(),
            var1,
            this.fXFrTdaeUy
               .entrySet()
               .stream()
               .map(
                  var0 -> var0.getKey().m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]")
                     + " "
                     + String.format(Locale.ROOT, "%.2f", var0.getValue())
               )
               .sorted()
               .toList()
         }
      );
   }

   private void mldXyLtatL() {
      long var1 = System.nanoTime();
      BlockPos var3 = new BlockPos(0, -1, 0);
      int var4 = 0;

      for (Holder var6 : this.fixjaYwFEn.m_207840_()) {
         if (!var6.m_203565_(Biomes.f_220595_) && this.tellus.biomeHasTrees(var6)) {
            CzlsxHFkGH.NaFksecxuS var7 = this.tellus.growsOwnTrees()
               ? CrTqrOLcrt.grownBy(
                  "tellus tree", fRHkdkGMHp, (var3x, var4x) -> this.tellus.growTree(var3x, var3, var6, var4x), var6, this.generator, this.fLsMMpAvQs
               )
               : CrTqrOLcrt.templatesOf(var6);
            if (var7 != null) {
               this.fOsdWAESGT.put(var6, new CGmSozTlAy.NJLrIuYzxG(var7, this.mzjKqjJbqP(var7)));
               var4 = Math.max(var4, var7.maxRadius());
            }
         }
      }

      this.fdkscrVdOO = Math.max(this.fdkscrVdOO, var4);
      fLtifxIGCt.info(
         "SGVK D0124 {} {} {} {}",
         new Object[]{
            this.fOsdWAESGT.size(), this.tellus.growsOwnTrees() ? "grown by its generator" : "from their features", (System.nanoTime() - var1) / 1000000L, var4
         }
      );
   }

   private double mzjKqjJbqP(CzlsxHFkGH.NaFksecxuS var1) {
      long var2 = 0L;

      for (CMlVTAbKUC var7 : var1.variants()) {
         int var8 = var7.mUHAdTymVC();

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var8; var10 <= var8; var10++) {
               var2 += var7.mPizuLrstE(0, var9, var10) != null ? 1L : 0L;
            }
         }
      }

      return Math.min(0.95, (double)var2 / var1.variants().length / (this.fVIwBeuxbN * this.fVIwBeuxbN));
   }

   private static boolean mhZJRBYUgZ(Holder<Biome> var0) {
      String var1 = var0.m_203543_().map(var0x -> var0x.m_135782_().m_135815_()).orElse("");
      return var1.contains("desert") || var1.contains("beach") || var1.contains("badlands");
   }

   private static boolean mkmMMSYfcK(String var0) {
      return var0.equals("frozen_peaks")
         || var0.equals("snowy_plains")
         || var0.equals("snowy_taiga")
         || var0.equals("snowy_slopes")
         || var0.equals("grove")
         || var0.equals("ice_spikes")
         || var0.equals("snowy_beach");
   }

   private static BlockState @Nullable [] coverSurface(int var0, Holder<Biome> var1, boolean var2) {
      Block var4 = Blocks.f_50493_;
      String var5 = var1.m_203543_().map(var0x -> var0x.m_135782_().m_135815_()).orElse("");
      Block var3;
      switch (var0) {
         case 0:
            if (!mkmMMSYfcK(var5)) {
               return null;
            }

            var3 = Blocks.f_50127_;
            var4 = Blocks.f_50069_;
            break;
         case 10:
         case 20:
         case 30:
         case 40:
         case 90:
         case 100:
            var3 = mkmMMSYfcK(var5) ? Blocks.f_50127_ : Blocks.f_50440_;
            break;
         case 50:
            var3 = Blocks.f_50069_;
            var4 = Blocks.f_50069_;
            break;
         case 60:
            boolean var6 = var5.contains("desert") || var5.contains("beach") || var5.contains("badlands");
            var3 = var6 ? Blocks.f_49992_ : Blocks.f_50069_;
            var4 = var6 ? Blocks.f_50062_ : Blocks.f_50069_;
            break;
         case 70:
            var3 = Blocks.f_50127_;
            break;
         case 95:
            var3 = Blocks.f_220864_;
            break;
         default:
            return null;
      }

      if (var2) {
         var3 = !var5.contains("ocean") && !var5.contains("beach") ? Blocks.f_49994_ : Blocks.f_49992_;
         var4 = var3;
      }

      return new BlockState[]{var3.m_49966_(), var4.m_49966_()};
   }

   private boolean mdvCHPpLgp(CwXxShgCBY var1, BlockIds var2, Cikeqxiaas var3) {
      ChCnTdxhgr.NbSwRQLmwp var4 = this.fSbQyKcdoe.get();
      int var5 = var1.fJYJIUJYPe >> 1;
      CGmSozTlAy.NYZnaSxXeR var6 = this.bigGlobeTrees != null && var1.fJYJIUJYPe <= fFpPGrbqkI
         ? this.maRkGuGWJv(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe, this.bigGlobeTrees::trees)
         : null;
      BlockState[] var7 = var6 == null ? null : this.fxYeOfRZHd.get();
      if (var6 != null && var7 == null) {
         var7 = new BlockState[var1.maxY - var1.minY + 1];
         this.fxYeOfRZHd.set(var7);
      }

      BlockState[] var8 = var7;
      int var9 = Integer.numberOfTrailingZeros(var1.fJYJIUJYPe);
      int[] var10 = new int[]{var1.flTmwsbifn, var1.fqTsxLUCjG, var1.flTmwsbifn, var1.fqTsxLUCjG, var9, var9};
      if (var1.fJYJIUJYPe < 8) {
         this.fMFUDsDvvc.get().begin(var1.flTmwsbifn, var1.fqTsxLUCjG, 32 * var1.fJYJIUJYPe);
      }

      boolean var11 = this.bigGlobe
         .tile(
            this.fLsMMpAvQs,
            var1.flTmwsbifn,
            var1.fqTsxLUCjG,
            var1.fJYJIUJYPe,
            var1.minY,
            var1.maxY,
            (var3x, var4x, var5x, var6x, var7x, var8x) -> {
               if (!var6x.m_60795_() && !var1.mVtdYfdCBB(var3x)) {
                  var1.mUCswTbKRc(var3x, var4x, var5x, var2.idFor(var6x), mkRlWbhVsv(var3, var7x, var8x), 15);
               }
            },
            (var9x, var10x, var11x, var12, var13, var15, var16) -> {
               if (var13 != -1L && var1.fJYJIUJYPe == 1 && TINTS_SEEN.size() < 12 && (var9x & 127) == 0) {
                  TINTS_SEEN.add(new int[]{var1.flTmwsbifn + (var9x & 31) + var5, var10x, var1.fqTsxLUCjG + (var9x >> 5) + var5, CAKGmWoCPK.color(var13, 0)});
               }

               if (var6 == null || var1.mVtdYfdCBB(var9x) || !this.mLTxWvrYFt(var1, var2, var9x, var6, var8, var10x, mkRlWbhVsv(var3, var12, var13))) {
                  if (!var1.mVtdYfdCBB(var9x) && var11x.m_60819_().m_76178_()) {
                     int var17 = var1.flTmwsbifn + (var9x & 31) * var1.fJYJIUJYPe + var5;
                     int var18 = var1.fqTsxLUCjG + (var9x >> 5) * var1.fJYJIUJYPe + var5;
                     boolean var19 = this.bigGlobeTrees != null && this.bigGlobe.readsTrees();
                     if (var19
                        && var6 == null
                        && var16 != null
                        && !var15
                        && this.mIlTCWKAZw(var1, var2, var9x, var17, var18, var10x, var11x, mkRlWbhVsv(var3, var12, var13), var16, var10)) {
                        return;
                     }

                     this.decorate(
                        var1, var2, var9x, var17, var18, var10x - 1, var12, mkRlWbhVsv(var3, var12, var13), var11x, var4, var15, var6 == null && !var19
                     );
                  }
               }
            }
         );
      if (var1.fJYJIUJYPe < 8) {
         this.fMFUDsDvvc.get().tile.mBrkMDsCYR();
      }

      return var11;
   }

   private boolean mIlTCWKAZw(
      CwXxShgCBY var1, BlockIds var2, int var3, int var4, int var5, int var6, BlockState var7, int var8, CAKGmWoCPK.NZRmoNkYHm var9, int[] var10
   ) {
      CJBEAOAuVW.NjEzrvzAVM var11 = this.bigGlobeTrees.kind(var9.feature(), var4, var5, var10);
      if (var11 != null && var11.set() != null) {
         long var12 = var4 * -7046029254386353131L ^ var5 * -4417276706812531889L ^ this.seed ^ 3389867233188450868L;
         var12 ^= var12 >>> 29;
         var12 *= -4658895280553007687L;
         var12 ^= var12 >>> 32;
         double var14 = var9.tries() / 256.0 * var11.grows();
         if ((var12 >>> 11) * 1.110223E-16F >= 1.0 - Math.exp(-var14 * var11.covered())) {
            return false;
         }

         CMlVTAbKUC var16 = var11.set().pick((var12 * -2960836687051489901L >>> 11) * 1.110223E-16F);
         int var17 = Math.max(1, var16.mUHAdTymVC());
         int var18 = (int)(var12 & 3L);
         CMlVTAbKUC.NhSOjnmmxT var19 = null;

         for (int var20 = 0; !woody(var19) && var20 < 6; var20++) {
            var12 = var12 * -4658895280553007687L + -7046029254386353131L;
            var19 = var16.mPizuLrstE(
               var18,
               (int)Math.floorMod((long)(var12 >>> 8), (long)(2 * var17 + 1)) - var17,
               (int)Math.floorMod((long)(var12 >>> 32), (long)(2 * var17 + 1)) - var17
            );
         }

         if (!woody(var19)) {
            var19 = var16.mPizuLrstE(var18, 0, 0);
         }

         if (var19 == null) {
            return false;
         }

         CMlVTAbKUC.NPFGPetUSB[] var31 = var19.spans();
         if (var1.fJYJIUJYPe >= 8) {
            var1.mUCswTbKRc(var3, var6, Math.min(var1.maxY, var6 + var19.top()), var2.idFor(var31[var31.length - 1].state()), var8, 15);
            return true;
         }

         int var21 = var6;

         for (CMlVTAbKUC.NPFGPetUSB var25 : var31) {
            int var26 = Math.max(var21, var6 + var25.bottom());
            int var27 = Math.min(var1.maxY, var6 + var25.top());
            if (var27 > var26) {
               var1.mUCswTbKRc(var3, var26, var27, var2.idFor(var25.state()), var8, 15);
               var21 = var27;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean mLTxWvrYFt(CwXxShgCBY var1, BlockIds var2, int var3, CGmSozTlAy.NYZnaSxXeR var4, BlockState[] var5, int var6, int var7) {
      int var8 = Integer.MAX_VALUE;
      int var9 = Integer.MIN_VALUE;

      for (int var10 = var4.start[var3]; var10 < var4.start[var3 + 1]; var10++) {
         int var11 = var4.fUUHlEEWhy[var10];
         if (var11 >= var6 && var11 < var1.maxY && !var4.fCwLvedUWU[var10].m_60795_()) {
            var5[var11 - var1.minY] = var4.fCwLvedUWU[var10];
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
               var1.mUCswTbKRc(var3, var15, var12, var2.idFor(var14), var7, 15);
            }

            var14 = var13;
            var15 = var12;
         }
      }

      Arrays.fill(var5, var8 - var1.minY, var9 - var1.minY + 1, null);
      return true;
   }

   private static int mkRlWbhVsv(Cikeqxiaas var0, Holder<Biome> var1, long var2) {
      return var2 == -1L ? var0.mxDiFndUXe(var1) : var0.mYqaVNEloe(var1, CAKGmWoCPK.color(var2, 0), CAKGmWoCPK.color(var2, 1), CAKGmWoCPK.color(var2, 2));
   }

   public boolean isFlat() {
      return this.generator instanceof FlatLevelSource;
   }

   private BlockState[] miZZzHnVIH(Holder<Biome> var1, double var2, boolean var4) {
      Map var5 = this.fXBUNzDIXk.get(var1);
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
         ? Blocks.f_49994_.m_49966_()
         : (var2 > 1.2 ? Blocks.f_50069_.m_49966_() : (((Biome)var1.m_203334_()).m_47554_() < 0.15F ? Blocks.f_50127_.m_49966_() : Blocks.f_50440_.m_49966_()));
      BlockState var11 = var10.m_60713_(Blocks.f_50440_) ? Blocks.f_50493_.m_49966_() : var10;
      return new BlockState[]{var10, var11, null};
   }

   private BlockState @Nullable [] columnSurface(int var1, int var2, int var3) {
      try {
         NoiseColumn var4 = CRzClcefCS.mhxRWimpmO(this.generator, var1, var2, this.fLsMMpAvQs, this.fJniRXklJw);
         BlockState var5 = var4.m_183556_(var3);
         BlockState var6 = var4.m_183556_(var3 - 1);
         return var5.m_60795_() ? null : new BlockState[]{var5, var6.m_60795_() ? var5 : var6, null};
      } catch (RuntimeException var7) {
         return null;
      }
   }

   private BlockState @Nullable [] surfaceAt(Holder<Biome> var1, int var2, int var3, int var4, boolean var5, @Nullable BlockState var6) {
      if (this.beta != null) {
         BlockState[] var7 = this.fWwcSMwPQs.get(var1);
         if (!this.beta.surfaceRules() || var7 == null || var7[2] == null || var5) {
            BlockState[] var8 = this.beta.surface(var1, var2, var3, var4, var5);
            if (var8 != null) {
               return new BlockState[]{var8[0], var8[1], null};
            }
         }
      }

      BlockState[] var9 = this.fWwcSMwPQs.get(var1);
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

   private int mUmbXysiNl(CwXxShgCBY var1, BlockIds var2, int var3, ChCnTdxhgr.NbSwRQLmwp var4, int var5, int var6) {
      if (var4.fEMLhMukTy != null) {
         for (CMlVTAbKUC.NPFGPetUSB var10 : var4.fEMLhMukTy.spans()) {
            int var11 = Math.max(var5, var4.fIyMykpLej + var10.bottom());
            int var12 = Math.min(var1.maxY, var4.fIyMykpLej + var10.top());
            if (var12 > var11) {
               var1.mUCswTbKRc(var3, var11, var12, var2.idFor(var10.state()), var6, 15);
               var5 = var12;
            }
         }

         return var5;
      } else {
         if (var4.fuFXyzBszB == null) {
            return var5;
         }

         if (var4.trunk && var4.fPCuoocQnF > var5) {
            var1.mUCswTbKRc(var3, var5, Math.min(var1.maxY, var4.fPCuoocQnF), var2.idFor(var4.fuFXyzBszB.log()), var6, 15);
            var5 = var4.fPCuoocQnF;
         }

         int var7 = Math.max(var5, var4.fHpTDYaWTG);
         if (var4.fRnrVdgejS > var7) {
            var1.mUCswTbKRc(var3, var7, Math.min(var1.maxY, var4.fRnrVdgejS), var2.idFor(var4.fuFXyzBszB.leaves()), var6, 15);
            var5 = var4.fRnrVdgejS;
         }

         return var5;
      }
   }

   static {
      for (int var0 = 0; var0 < fRHkdkGMHp.length; var0++) {
         fRHkdkGMHp[var0] = var0 * -7046029254386353131L + 2685821657736338717L;
      }

      fFpPGrbqkI = Integer.getInteger("sgvulkanite.bigglobeexact", 1);
      TINTS_SEEN = new ConcurrentLinkedQueue<>();
   }

   private final class NBwYzctbNN implements CUmYUxeaHE.NvgghWVftu {
      private final Long2ObjectOpenHashMap<NoiseColumn> columns = new Long2ObjectOpenHashMap();
      private final Long2IntOpenHashMap fQiGMKkzgN = new Long2IntOpenHashMap();
      private final Long2IntOpenHashMap fhmwmybJQd = new Long2IntOpenHashMap();
      private final NoiseColumn empty = new NoiseColumn(0, new BlockState[0]);
      private final Long2ObjectOpenHashMap<CwZGvNrAsZ.NsWTDMygeJ> fSZHeiHlCQ = new Long2ObjectOpenHashMap();

      @Override
      public BlockState at(int var1, int var2, int var3) {
         if (var2 >= this.surface(Types.WORLD_SURFACE_WG, var1, var3)) {
            return Blocks.f_50016_.m_49966_();
         }

         long var4 = (long)var1 << 32 | var3 & 4294967295L;
         if (CGmSozTlAy.this.alpina != null) {
            CwZGvNrAsZ.NsWTDMygeJ var9 = (CwZGvNrAsZ.NsWTDMygeJ)this.fSZHeiHlCQ.get(var4);
            if (var9 == null) {
               if (this.fSZHeiHlCQ.size() > 65536) {
                  this.fSZHeiHlCQ.clear();
               }

               var9 = CGmSozTlAy.this.alpina.column(var1, var3, CGmSozTlAy.this.fLsMMpAvQs.m_141937_());
               this.fSZHeiHlCQ.put(var4, var9);
            }

            return var9.block(var2);
         } else {
            NoiseColumn var6 = (NoiseColumn)this.columns.get(var4);
            if (var6 == null) {
               if (this.columns.size() > 16384) {
                  this.columns.clear();
               }

               try {
                  var6 = CRzClcefCS.mhxRWimpmO(CGmSozTlAy.this.generator, var1, var3, CGmSozTlAy.this.fLsMMpAvQs, CGmSozTlAy.this.fJniRXklJw);
               } catch (RuntimeException var8) {
                  var6 = this.empty;
               }

               this.columns.put(var4, var6);
            }

            return var6.m_183556_(var2);
         }
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         boolean var4 = var1 == Types.OCEAN_FLOOR_WG;
         Long2IntOpenHashMap var5 = var4 ? this.fhmwmybJQd : this.fQiGMKkzgN;
         long var6 = (long)var2 << 32 | var3 & 4294967295L;
         int var8 = var5.getOrDefault(var6, Integer.MIN_VALUE);
         if (var8 == Integer.MIN_VALUE) {
            if (var5.size() > 65536) {
               var5.clear();
            }

            try {
               var8 = CRzClcefCS.mFFRfJjUYB(CGmSozTlAy.this.generator, var2, var3, var1, CGmSozTlAy.this.fLsMMpAvQs, CGmSozTlAy.this.fJniRXklJw);
            } catch (RuntimeException var10) {
               var8 = CGmSozTlAy.this.fLsMMpAvQs.m_141937_();
            }

            var5.put(var6, var8);
         }

         return var8;
      }
   }

   private record NJLrIuYzxG(CzlsxHFkGH.NaFksecxuS set, double covered) {
   }

   private record NQAdcZeNGu(int x, int z, int base, CMlVTAbKUC template, int rotation) {
   }

   private static final class NYZnaSxXeR {
      final int[] start = new int[1025];
      int[] fUUHlEEWhy;
      BlockState[] fCwLvedUWU;
   }

   private final class NcfzNvYudh implements ChCnTdxhgr.NALvVqxbyA {
      private ChCnTdxhgr.NsBOTGVOEy fTnMjqWjbp = new ChCnTdxhgr.NsBOTGVOEy();
      private final ChCnTdxhgr.NefQPhwhZm tile = new ChCnTdxhgr.NefQPhwhZm();
      private final Long2ObjectOpenHashMap<CAKGmWoCPK.NwHnqMFZfR> known = new Long2ObjectOpenHashMap();
      private Object rules;

      void begin(int var1, int var2, int var3) {
         Object var4 = CrYiZJjtaT.rulesNow();
         if (var4 != this.rules) {
            this.rules = var4;
            this.fTnMjqWjbp = new ChCnTdxhgr.NsBOTGVOEy();
         }

         this.tile.mxnKvxtleG(var1, var2, var3);
      }

      private CAKGmWoCPK.NwHnqMFZfR mwLphSynOQ(int var1, int var2) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         CAKGmWoCPK.NwHnqMFZfR var5 = (CAKGmWoCPK.NwHnqMFZfR)this.known.get(var3);
         if (var5 == null) {
            if (this.known.size() > 65536) {
               this.known.clear();
            }

            var5 = CGmSozTlAy.this.mcMQpmWZGN(var1, var2);
            this.known.put(var3, var5);
         }

         return var5;
      }

      @Override
      public int surfaceTopAt(int var1, int var2) {
         return this.mwLphSynOQ(var1, var2).top();
      }

      @Override
      public int waterTop() {
         return CGmSozTlAy.this.generator.m_6337_();
      }

      @Override
      public ChCnTdxhgr.NkkaCWtShD rulesAt(int var1, int var2) {
         Holder var3 = this.mwLphSynOQ(var1, var2).biome();
         return var3 != null && CrTqrOLcrt.hasExtracted(var3) ? CrTqrOLcrt.ruleFor(var3) : null;
      }

      @Override
      public ChCnTdxhgr.NsBOTGVOEy placements() {
         return this.fTnMjqWjbp;
      }

      @Override
      public ChCnTdxhgr.NefQPhwhZm canopies() {
         return this.tile;
      }

      @Override
      public boolean anySlope() {
         return true;
      }
   }

   private static final class NhJsThMteW {
      private double fArenaIrcQ;
      private long fgLqhTQziY;
      private long columns;

      synchronized void myZFEUHleH(double var1, int var3) {
         this.fArenaIrcQ += var1;
         this.fgLqhTQziY += var3;
         this.columns++;
      }

      synchronized double mkWAvkpzuY() {
         return this.columns >= 256L && !(this.fArenaIrcQ < 4.0) ? this.fgLqhTQziY / this.fArenaIrcQ : Double.NaN;
      }
   }

   private record NlxNmaDUJR(Holder<Biome> biome, BlockState @Nullable [] surface, int cover, boolean sea) {
   }

   private static final class NrSkdMhNqd {
      private final Long2ObjectOpenHashMap<CGmSozTlAy.NQAdcZeNGu> fTWQElcJRW = new Long2ObjectOpenHashMap();
      private static final CGmSozTlAy.NQAdcZeNGu NONE = new CGmSozTlAy.NQAdcZeNGu(0, 0, 0, null, 0);

      CGmSozTlAy.@Nullable NQAdcZeNGu at(int var1, int var2, Supplier<CGmSozTlAy.@Nullable NQAdcZeNGu> var3) {
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         CGmSozTlAy.NQAdcZeNGu var6 = (CGmSozTlAy.NQAdcZeNGu)this.fTWQElcJRW.get(var4);
         if (var6 == null) {
            if (this.fTWQElcJRW.size() > 65536) {
               this.fTWQElcJRW.clear();
            }

            var6 = (CGmSozTlAy.NQAdcZeNGu)var3.get();
            this.fTWQElcJRW.put(var4, var6 == null ? NONE : var6);
         }

         return var6 == NONE ? null : var6;
      }
   }

   private interface NshfUomOft {
      CUmYUxeaHE.NSnJiHIebr at(int var1, int var2);
   }

   private static final class NucSVwiHtx {
      private final Long2ObjectOpenHashMap<CGmSozTlAy.NlxNmaDUJR> fGocNHesaG = new Long2ObjectOpenHashMap();
      private final Long2ObjectOpenHashMap<CGmSozTlAy.NlxNmaDUJR> fhrNUtPUit = new Long2ObjectOpenHashMap();

      private static long moopHTQcdT(long var0, int var2) {
         return var0 ^ (long)Integer.numberOfTrailingZeros(var2) << 58;
      }

      CGmSozTlAy.@Nullable NlxNmaDUJR at(long var1, int var3, boolean var4) {
         return (CGmSozTlAy.NlxNmaDUJR)(var4 ? this.fhrNUtPUit : this.fGocNHesaG).get(moopHTQcdT(var1, var3));
      }

      void mKGbxQRqMI(long var1, int var3, boolean var4, CGmSozTlAy.NlxNmaDUJR var5) {
         Long2ObjectOpenHashMap var6 = var4 ? this.fhrNUtPUit : this.fGocNHesaG;
         if (var6.size() > 16384) {
            var6.clear();
         }

         var6.put(moopHTQcdT(var1, var3), var5);
      }
   }
}
