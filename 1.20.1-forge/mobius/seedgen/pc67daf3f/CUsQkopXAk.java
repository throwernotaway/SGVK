package mobius.seedgen.pc67daf3f;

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
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeManager.NoiseBiomeSource;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.EndPodiumFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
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

public final class CUsQkopXAk {
   public static final boolean fkBJvAHLRG = !"false".equals(System.getProperty("seedgen.exactchunks"));
   public static volatile CUsQkopXAk fSEQWfHcWS;
   private static final Set<Types> fVmICSMIhU = EnumSet.of(
      Types.WORLD_SURFACE_WG, Types.OCEAN_FLOOR_WG, Types.WORLD_SURFACE, Types.OCEAN_FLOOR, Types.MOTION_BLOCKING, Types.MOTION_BLOCKING_NO_LEAVES
   );
   private static final int[][] fFNidUBiny = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}};
   private static final int[][] fXbyzjhNix = new int[][]{{-1, -1}, {0, -1}, {1, -1}, {-1, 0}, {0, 0}, {1, 0}, {-1, 1}, {0, 1}, {1, 1}};
   private final CnXxypmTFe.NkTivPtgyD world;
   private final long seed;
   private final int minY;
   private final int height;
   private final List<StepFeatureData> fxgWhVLjeT;
   private final CnYSdEHGUl fDzEQhKXfA;
   private final LevelHeightAccessor fYhxbAaqsa;
   private final Registry<Biome> fTWdhnHfQU;
   private static final int fSSEStyEes = Integer.getInteger("seedgen.exactchunkcache", 640);
   private static final int fsskaesZRq = Integer.getInteger(
      "seedgen.exactchunkcache", (int)Math.max(640L, Math.min(4096L, Runtime.getRuntime().maxMemory() / 1048576L))
   );
   private static final int fKUhnGEFrB = Integer.getInteger("seedgen.exactlights", 256);
   private final CUsQkopXAk.NKnluIUXuj<ProtoChunk> fBeooTXtBP = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes);
   private final CUsQkopXAk.NKnluIUXuj<Set<Holder<Biome>>> biomes = new CUsQkopXAk.NKnluIUXuj<>(4096);
   private final CUsQkopXAk.NKnluIUXuj<CnXxypmTFe.NsuxRlWsva> fgGPBCitfx = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes);
   private final CUsQkopXAk.NKnluIUXuj<CnXxypmTFe.NsuxRlWsva> fuXopvwUCF = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes);
   private final CUsQkopXAk.NKnluIUXuj<CnXxypmTFe.NsuxRlWsva> fWCRDIumGd = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes);
   private static final int fnpuggWdzL = Integer.getInteger("seedgen.orderdepth", 8);
   private final CUsQkopXAk.NKnluIUXuj<CnXxypmTFe.NsuxRlWsva> fjwtFsKdXg = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes);
   private final ResourceKey<Level> dimension;
   private final CUsQkopXAk.NKnluIUXuj<Int2ObjectOpenHashMap<BlockState>> fJRilQjoAb = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes / 2);
   private final AtomicLong fxGwovvCUW = new AtomicLong();
   private final ThreadLocal<BlockState[]> columns;
   private final AtomicLong fynjJHJcpd = new AtomicLong();
   static final boolean fDQcjLsbTe = !"false".equals(System.getProperty("seedgen.exactheights"));
   private static final boolean fITeMHCdVN = Boolean.getBoolean("seedgen.countchunks");
   private final Set<Long> fnyXboPxWY = ConcurrentHashMap.newKeySet();
   private final Set<Long> feTpJkVRYI = ConcurrentHashMap.newKeySet();
   private final AtomicLong fCjgVFwofC = new AtomicLong();
   private final AtomicLong fGaqUVWxTg = new AtomicLong();
   private final AtomicLong fNfHVHmuzQ = new AtomicLong();
   private final Object fWQLkeCWwm;
   private final AtomicLong fsBHNBrjSe = new AtomicLong();
   boolean fPFpJyoPyE;
   private int[] flFPHEQHIR;
   private CUsQkopXAk.NOYJpvYbma fOHeZvYgcG;
   private static final boolean fuCdAzwKBm = !"false".equals(System.getProperty("seedgen.exactair"));
   private boolean fpuJHYxQhl;
   private CGhYUiugor.NpCoqGciQu structures;
   private final AtomicLong faFSVATGHU = new AtomicLong();
   private final ArrayDeque<long[]> faVaWIpHFr = new ArrayDeque<>();
   private final AtomicLong fZMIdLayLM = new AtomicLong();
   private final AtomicLong fEZCaWAkav = new AtomicLong();
   private final AtomicLong foqsUnQFTi = new AtomicLong();
   private final AtomicLong fWFgaldiDV = new AtomicLong();
   private final AtomicLong fcdKoAzvGV = new AtomicLong();
   private final Set<String> fVEaRVyyxl = ConcurrentHashMap.newKeySet();
   private final ThreadLocal<Object[]> ffNICCgNVJ = ThreadLocal.withInitial(() -> new Object[]{Long.MIN_VALUE, -1L, null, null});
   public static final boolean LIGHT = !"false".equals(System.getProperty("seedgen.exactlight"));
   private static final int fhelqAAIJE = Integer.getInteger("seedgen.lightmargin", 15);
   private static final boolean fpBqyUeGbc = !"false".equals(System.getProperty("seedgen.lightaround"));
   private final CUsQkopXAk.NKnluIUXuj<byte[]> fFpgqPPbVy = new CUsQkopXAk.NKnluIUXuj<>(fKUhnGEFrB);
   private final CUsQkopXAk.NKnluIUXuj<byte[]> fGVfUVHeim = new CUsQkopXAk.NKnluIUXuj<>(fKUhnGEFrB);
   boolean fUJtAxkBfQ;
   boolean fCWhRrzYIW;
   private final CUsQkopXAk.NKnluIUXuj<byte[]> fPiJOFfyhM = new CUsQkopXAk.NKnluIUXuj<>(fSSEStyEes / 2);
   private final AtomicLong fiSOQYznvp = new AtomicLong();
   private final AtomicLong fhrOhytxXR = new AtomicLong();
   private final AtomicLong fhquLipmMe = new AtomicLong();
   private final ThreadLocal<CUsQkopXAk.NbIArfGZCJ> fclojqkCFd = ThreadLocal.withInitial(CUsQkopXAk.NbIArfGZCJ::new);
   private static final int fZEtxtvlIV = Integer.getInteger("seedgen.lightgroup", 2);
   public static final boolean fEDRRAzjeK = !"false".equals(System.getProperty("seedgen.farlight"));
   static final boolean fqfaBqGmtL = !"false".equals(System.getProperty("seedgen.farlights"));
   private final ThreadLocal<CUsQkopXAk.NODGpugBrO> ffkPNBhWIv = ThreadLocal.withInitial(CUsQkopXAk.NODGpugBrO::new);
   private final AtomicLong fXrCcDhcvi = new AtomicLong();
   private final AtomicLong fLMBFsiNrJ = new AtomicLong();
   private static final CUsQkopXAk.Learned fcDPeukfxW = new CUsQkopXAk.Learned(CPgIhrNNkk.NONE, List.of(), new int[0], new int[0], "nothing");
   private static final int fgIkHOvque = Integer.getInteger("seedgen.learnpatches", 3);
   private static final int flnpjoLcrM = 6;
   private static final int fPkzBkcgBr = 48;
   private final ConcurrentHashMap<Object, FutureTask<CUsQkopXAk.Learned>> fILlpSmxyJ = new ConcurrentHashMap<>();
   private final AtomicLong fRHmbaMyLP = new AtomicLong();
   private final CUsQkopXAk.NKnluIUXuj<Holder<Biome>> fCKZEZtqzu = new CUsQkopXAk.NKnluIUXuj<>(65536);
   private final CUsQkopXAk.NKnluIUXuj<CnXxypmTFe.NsuxRlWsva> fwnbqxpPAS = new CUsQkopXAk.NKnluIUXuj<>(65536);
   private final CUsQkopXAk.NKnluIUXuj<Int2ObjectOpenHashMap<BlockState>> fxSuEyMzVR = new CUsQkopXAk.NKnluIUXuj<>(65536);
   public static final int fVYxHleVgw = Integer.getInteger("seedgen.freestride", 16);
   private static final CnXxypmTFe.NsuxRlWsva fgTzqucSUk = new CnXxypmTFe.NsuxRlWsva(List.of(), List.of());
   private static final Int2ObjectOpenHashMap<BlockState> fpwIFQeQqQ = new Int2ObjectOpenHashMap();
   private final AtomicLong fdBKFlgdRL = new AtomicLong();
   private final AtomicLong fEOoCupAHj = new AtomicLong();
   private final AtomicLong fjddrIHFwg = new AtomicLong();
   private final AtomicLong fqIxGSgloS = new AtomicLong();
   private static final boolean fXmYJPuLUW = Boolean.getBoolean("seedgen.learnfresh");
   private static final boolean fYpMbNPWsB = !"false".equals(System.getProperty("seedgen.fargroundcache"));
   private final CUsQkopXAk.NafUMRGZhv<CUsQkopXAk.NjOIhqhVHw> fDvWuKIljM = new CUsQkopXAk.NafUMRGZhv<>(
      16, Integer.getInteger("seedgen.fargrounds", 131072) / 16
   );
   private final AtomicLong fBNBFJDeok = new AtomicLong();
   private static final int fZBzBDMFvb = Integer.getInteger("seedgen.keptfartiles", 256);
   private final LinkedHashMap<CUsQkopXAk.NNGhWeUGJC, CUsQkopXAk.NjOIhqhVHw[]> fGyUjCNsJc = new LinkedHashMap<CUsQkopXAk.NNGhWeUGJC, CUsQkopXAk.NjOIhqhVHw[]>(
      64, 0.75F, true
   ) {
      @Override
      protected boolean removeEldestEntry(Entry<CUsQkopXAk.NNGhWeUGJC, CUsQkopXAk.NjOIhqhVHw[]> var1) {
         return this.size() > CUsQkopXAk.fZBzBDMFvb;
      }
   };
   private final ThreadLocal<CUsQkopXAk.NznZRnVtkC> fiQkDKqbAA = ThreadLocal.withInitial(CUsQkopXAk.NznZRnVtkC::new);
   private final AtomicLong fgZBEqbpJt = new AtomicLong();
   private static final boolean ffiENcdRts = Boolean.getBoolean("seedgen.countdistinct");
   static final Set<Long> fWSEWacDwq = ConcurrentHashMap.newKeySet();
   private final ThreadLocal<CzYqXsuMFk> fQLDSvNkSL = ThreadLocal.withInitial(
      () -> new CzYqXsuMFk(this.fOHeZvYgcG.cursor(), BiomeManager.m_47877_(this.seed), true)
   );
   private boolean fPzjtrkWZi;
   private volatile CnXxypmTFe.NsuxRlWsva fzjAurwEFl;
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> faFbcvIxUx = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> fjGClgJtOH = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> fUbWevfetn = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> fqqIQDrKtS = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, CompletableFuture<Object>> fcFSwUViJw = new ConcurrentHashMap<>();
   private static final boolean fWvQPIGXpP = !"false".equals(System.getProperty("seedgen.exactonce"));
   private final AtomicLong fsYwiLsfCi = new AtomicLong();

   private CUsQkopXAk(CnXxypmTFe.NkTivPtgyD var1, List<StepFeatureData> var2, CnYSdEHGUl var3) {
      this.world = var1;
      this.seed = var1.seed();
      this.minY = var1.minY();
      this.height = var1.height();
      this.fxgWhVLjeT = var2;
      this.fDzEQhKXfA = var3;
      this.fYhxbAaqsa = (LevelHeightAccessor)(var1.level() != null ? var1.level() : LevelHeightAccessor.m_186487_(var1.minY(), var1.height()));
      this.fTWdhnHfQU = var1.registries().m_175515_(Registries.f_256952_);
      this.columns = ThreadLocal.withInitial(() -> new BlockState[this.height]);
      this.dimension = var1.any() != null ? var1.any().m_46472_() : (var1.level() != null ? var1.level().m_46472_() : null);
      this.fWQLkeCWwm = var1.level();
      CPUzJxxXpn.register(this.fWQLkeCWwm);
   }

   private boolean mMPsCXkrQJ(int var1, int var2) {
      return CcMwtYbVZc.mbvArguGhN(this.dimension, var1, var2);
   }

   public static CUsQkopXAk mwFYJfKZim(CnXxypmTFe.NkTivPtgyD var0, CUsQkopXAk.NOYJpvYbma var1) {
      if (var0 != null && var0.registries() != null && var0.randomState() != null) {
         List var2 = CqJHARWxaT.featuresPerStep(var0.generator());
         if (var2 == null) {
            return null;
         }

         CUsQkopXAk var3 = new CUsQkopXAk(var0, var2, null);
         var3.fOHeZvYgcG = var1;
         var3.fUJtAxkBfQ = true;
         var3.fpuJHYxQhl = fuCdAzwKBm;
         var3.mKuQjadxUO(fsskaesZRq);
         fSEQWfHcWS = var3;
         return var3;
      } else {
         return null;
      }
   }

   private void mKuQjadxUO(int var1) {
      WeakReference var2 = new WeakReference<>(this);
      Runnable[] var3 = new Runnable[1];
      var3[0] = () -> {
         CUsQkopXAk var3x = (CUsQkopXAk)var2.get();
         if (var3x == null) {
            HeapPressure.forget(var3[0]);
         } else {
            var3x.mDdGAdmbGt(var1);
         }
      };
      HeapPressure.listen(var3[0]);
      this.mDdGAdmbGt(var1);
   }

   private void mDdGAdmbGt(int var1) {
      int var2 = HeapPressure.tight() ? Math.max(Math.min(var1, fSSEStyEes), var1 / 2) : var1;
      this.fBeooTXtBP.mUesCDbqpv(var2);
      this.fgGPBCitfx.mUesCDbqpv(var2);
      this.fuXopvwUCF.mUesCDbqpv(var2);
      this.fWCRDIumGd.mUesCDbqpv(var2);
      this.fJRilQjoAb.mUesCDbqpv(var2 / 2);
   }

   public static CUsQkopXAk mJiVwihcXt(CnXxypmTFe.NkTivPtgyD var0) {
      if (fkBJvAHLRG && var0 != null && var0.registries() != null && var0.randomState() != null) {
         List var1 = CqJHARWxaT.featuresPerStep(var0.generator());
         return var1 == null ? null : (fSEQWfHcWS = new CUsQkopXAk(var0, var1, CnYSdEHGUl.mepoaxIyjG(var0)));
      } else {
         return null;
      }
   }

   public boolean mxAHdxLgJy() {
      return this.structures != null && CGhYUiugor.EXACT_SURFACE;
   }

   public void mzWHcPHyHF(CGhYUiugor.NpCoqGciQu var1) {
      if (var1 != null && var1.hasUnderground() && this.fOHeZvYgcG != null) {
         this.structures = var1;
         var1.onUndergroundLaidOut(this::murZMPkZaM);
      }
   }

   public void mClRRCFXdd(CGhYUiugor.NpCoqGciQu var1) {
      if (var1 != null && var1.hasUnderground()) {
         this.structures = var1;
         var1.onUndergroundLaidOut(this::murZMPkZaM);
      }
   }

   public void meQoqtascX(int var1, int var2, int var3) {
      if (this.structures != null) {
         this.structures.prefetchUnderground((var1 >> 4) - 4, (var2 >> 4) - 4, (var1 + var3 - 1 >> 4) + 4, (var2 + var3 - 1 >> 4) + 4);
      }
   }

   void murZMPkZaM(int[] var1) {
      int var2 = var1[0] >> 4;
      int var3 = var1[1] >> 4;
      int var4 = var1[2] >> 4;
      int var5 = var1[3] >> 4;
      synchronized (this.faVaWIpHFr) {
         this.faVaWIpHFr.addLast(new long[]{this.faFSVATGHU.incrementAndGet(), var2, var3, var4, var5});

         while (this.faVaWIpHFr.size() > 1024) {
            this.faVaWIpHFr.removeFirst();
         }
      }

      this.fEZCaWAkav.addAndGet((long)(var4 - var2 + 1) * (var5 - var3 + 1));

      for (int var14 = var2; var14 <= var4; var14++) {
         for (int var7 = var3; var7 <= var5; var7++) {
            long var8 = mPgLcMBptz(var14, var7);
            if (this.fBeooTXtBP.mRqJJcEkSN(var8)) {
               this.foqsUnQFTi.incrementAndGet();
            }

            this.fgGPBCitfx.mRqJJcEkSN(var8);
            this.fuXopvwUCF.mRqJJcEkSN(var8);
            this.fJRilQjoAb.mRqJJcEkSN(var8);
            this.fFpgqPPbVy.mRqJJcEkSN(var8);
            this.fGVfUVHeim.mRqJJcEkSN(var8);
            this.fPiJOFfyhM.mRqJJcEkSN(var8);
         }
      }

      if (this.fWCRDIumGd.mNLmTXZOop() > 0 || this.fjwtFsKdXg.mNLmTXZOop() > 0) {
         int var15 = CcMwtYbVZc.fKhOoAhMWV + 1;

         for (int var16 = var2 - var15; var16 <= var4 + var15; var16++) {
            for (int var17 = var3 - var15; var17 <= var5 + var15; var17++) {
               long var9 = mPgLcMBptz(var16, var17);
               this.fWCRDIumGd.mRqJJcEkSN(var9);

               for (long var11 = 1L; var11 < 8L; var11++) {
                  this.fjwtFsKdXg.mRqJJcEkSN(var9 ^ var11 << 60);
               }

               this.fJRilQjoAb.mRqJJcEkSN(var9);
               this.fFpgqPPbVy.mRqJJcEkSN(var9);
               this.fGVfUVHeim.mRqJJcEkSN(var9);
            }
         }
      }
   }

   private boolean mHcMVmxpuw(long var1, int var3, int var4) {
      return this.mVdSWUdOVq(var1, var3, var4, 0);
   }

   private boolean mVdSWUdOVq(long var1, int var3, int var4, int var5) {
      if (this.faFSVATGHU.get() == var1) {
         return false;
      }

      synchronized (this.faVaWIpHFr) {
         if (!this.faVaWIpHFr.isEmpty() && this.faVaWIpHFr.peekFirst()[0] <= var1 + 1L) {
            for (long[] var8 : this.faVaWIpHFr) {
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

   private Beardifier megQfYbSbH(CGhYUiugor.NpCoqGciQu.NJCBluNzvl var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var6 : var1.starts()) {
         if (var6.start().m_226861_().m_226620_() != TerrainAdjustment.NONE) {
            var4.add(var6.start());
         }
      }

      return var4.isEmpty() ? null : Beardifier.m_223937_(mHlCgOHDVM(var4), new ChunkPos(var2, var3));
   }

   private static StructureManager mHlCgOHDVM(final List<StructureStart> var0) {
      return new StructureManager(null, null, null) {
         public List<StructureStart> m_220477_(ChunkPos var1, Predicate<Structure> var2) {
            ArrayList var3 = new ArrayList();

            for (StructureStart var5 : var0) {
               if (var2.test(var5.m_226861_())) {
                  var3.add(var5);
               }
            }

            return var3;
         }

         public List<StructureStart> m_220504_(SectionPos var1, Structure var2) {
            return this.m_220477_(var1.m_123251_(), var1x -> var1x == var2);
         }

         public boolean m_220467_() {
            return true;
         }
      };
   }

   private CGhYUiugor.NpCoqGciQu.NJCBluNzvl mywsjmVXzZ(int var1, int var2) {
      long var3 = System.nanoTime();
      CGhYUiugor.NpCoqGciQu.NJCBluNzvl var5 = this.structures.undergroundStarts(var1, var2);
      this.fWFgaldiDV.addAndGet(System.nanoTime() - var3);
      return var5;
   }

   private CnXxypmTFe.NhdxNFuufY mvdBbAGHlc(List<CGhYUiugor.NpCoqGciQu.NcgeuOFAPW> var1, final int var2, final int var3) {
      final ArrayList var4 = new ArrayList(var1);
      var4.sort(Comparator.comparingInt(CGhYUiugor.NpCoqGciQu.NcgeuOFAPW::mFYPmHibPY).thenComparingInt(CGhYUiugor.NpCoqGciQu.NcgeuOFAPW::mijGyGzkIq));
      final BoundingBox var5 = new BoundingBox(var2 << 4, this.minY + 1, var3 << 4, (var2 << 4) + 15, this.minY + this.height - 1, (var3 << 4) + 15);
      final ChunkPos var6 = new ChunkPos(var2, var3);
      final int var7 = Math.max(Decoration.values().length, this.fxgWhVLjeT.size());
      final StructureManager var8 = mHlCgOHDVM(var4.stream().map(CGhYUiugor.NpCoqGciQu.NcgeuOFAPW::start).toList());
      final CGhYUiugor.NpCoqGciQu var9 = this.structures;
      return new CnXxypmTFe.NhdxNFuufY() {
         @Override
         public int steps() {
            return var7;
         }

         @Override
         public void place(WorldGenLevel var1, WorldgenRandom var2x, long var3x, int var5x) {
            int var6x = -1;

            for (CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var8x : var4) {
               if (var8x.mFYPmHibPY() == var5x) {
                  if (var8x.mijGyGzkIq() != var6x) {
                     var2x.m_190064_(var3x, var8x.mijGyGzkIq(), var5x);
                     var6x = var8x.mijGyGzkIq();
                  }

                  StructureStart var9x = var8x.start();
                  BoundingBox var10 = ((StructurePiece)var9x.m_73602_().get(0)).m_73547_();
                  BlockPos var11 = var10.m_162394_();
                  BlockPos var12 = new BlockPos(var11.m_123341_(), var10.m_162396_(), var11.m_123343_());
                  long var13 = System.nanoTime();

                  try {
                     long var15 = CUsQkopXAk.mPgLcMBptz(var2, var3);

                     for (CGhYUiugor.NpCoqGciQu.NlLbCjBGbw var18 : var9.piecesIn(var8x, var5, var15)) {
                        var18.piece().m_213694_(var1, var8, CUsQkopXAk.this.world.generator(), var2x, var5, var6, var12);
                        var9.placed(var8x, var18, var15);
                     }

                     var9x.m_226861_().m_214110_(var1, var8, CUsQkopXAk.this.world.generator(), var2x, var5, var6, new PiecesContainer(var9x.m_73602_()));
                     CUsQkopXAk.this.fZMIdLayLM.incrementAndGet();
                  } catch (StackOverflowError | LinkageError | RuntimeException var19) {
                     String var16 = var9x.m_226861_().m_213658_().toString();
                     if (CUsQkopXAk.this.fVEaRVyyxl.size() < 8 && CUsQkopXAk.this.fVEaRVyyxl.add(var16)) {
                        SeedGenCore.LOGGER.info("SGVK D0028 {} {}", var16, var19.toString());
                     }
                  }

                  CUsQkopXAk.this.fcdKoAzvGV.addAndGet(System.nanoTime() - var13);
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

   public String muoaPzcdzh() {
      long var1 = Math.max(1L, this.fynjJHJcpd.get());
      long var3 = Math.max(1L, this.fNfHVHmuzQ.get());
      return String.format(
            Locale.ROOT,
            "exact chunks: %d grounds (%.1f ms each) + %d from the server (it copied %d, %d let go untaken), %d runs (%.1f ms, %d blocks each)",
            this.fynjJHJcpd.get(),
            this.fCjgVFwofC.get() / 1000000.0 / var1,
            this.fsBHNBrjSe.get(),
            CPUzJxxXpn.COPIED.get(),
            CPUzJxxXpn.DROPPED.get(),
            this.fNfHVHmuzQ.get(),
            this.fGaqUVWxTg.get() / 1000000.0 / var3,
            this.fxGwovvCUW.get() / var3
         )
         + " [grounds "
         + this.fBeooTXtBP.stats()
         + ", alone "
         + this.fgGPBCitfx.stats()
         + ", finals "
         + this.fuXopvwUCF.stats()
         + ", in order "
         + this.fWCRDIumGd.stats()
         + ", decorated "
         + this.fJRilQjoAb.stats()
         + ", lights "
         + this.fFpgqPPbVy.stats()
         + ", waited for another worker "
         + this.fsYwiLsfCi.get()
         + ", kept "
         + this.fBeooTXtBP.fqkPQYXIvP
         + (HeapPressure.tight() ? " (heap tight)" : "")
         + "]"
         + (
            this.structures != null
               ? String.format(
                  Locale.ROOT,
                  ", underground structures placed in %d chunk runs (%.0f ms), starts asked %.0f ms, %d laid out over made chunks (%d chunks forgotten, %d grounds made again)",
                  this.fZMIdLayLM.get(),
                  this.fcdKoAzvGV.get() / 1000000.0,
                  this.fWFgaldiDV.get() / 1000000.0,
                  this.faFSVATGHU.get(),
                  this.fEZCaWAkav.get(),
                  this.foqsUnQFTi.get()
               )
               : ""
         )
         + String.format(Locale.ROOT, ", the chunks before put back %.0f ms", CnXxypmTFe.UNDER_NANOS.get() / 1000000.0)
         + (fITeMHCdVN ? String.format(Locale.ROOT, ", %d chunks grounded, %d run", this.fnyXboPxWY.size(), this.feTpJkVRYI.size()) : "");
   }

   public void mRfLgzfDzP(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, BlockState[] var5) {
      int var6 = var3 >> 4;
      int var7 = var4 >> 4;
      long var8 = mPgLcMBptz(var6, var7);
      Object[] var10 = this.ffNICCgNVJ.get();
      ProtoChunk var11;
      Int2ObjectOpenHashMap var12;
      if ((Long)var10[0] == var8 && (Long)var10[1] == this.faFSVATGHU.get()) {
         var11 = (ProtoChunk)var10[2];
         var12 = (Int2ObjectOpenHashMap)var10[3];
      } else {
         long var13 = this.faFSVATGHU.get();
         var11 = this.mhqQsXXHuZ(var1, var2, var6, var7);
         var12 = this.mpGzzOtAun(var1, var2, var6, var7);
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
            var16 = var11.m_8055_(var17.m_122178_(var3, this.minY + var15, var4));
         }

         var5[var15] = var16.m_60795_() ? null : var16;
      }
   }

   private byte[] mZHuSUfqVw(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      byte[] var7 = this.fPiJOFfyhM.get(var5);
      if (var7 != null) {
         return var7;
      }

      ProtoChunk var8 = this.mhqQsXXHuZ(var1, var2, var3, var4);
      byte[] var9 = new byte[this.height << 8];

      for (int var10 = 0; var10 < this.height >> 4; var10++) {
         LevelChunkSection var11 = var8.m_183278_(var10);
         if (!var11.m_188008_()) {
            for (int var12 = 0; var12 < 16; var12++) {
               int var13 = (var10 << 4) + var12 << 8;

               for (int var14 = 0; var14 < 256; var14++) {
                  BlockState var15 = var11.m_62982_(var14 & 15, var12, var14 >> 4);
                  if (!var15.m_60795_()) {
                     var9[var13 | var14] = (byte)(
                        Math.min(15, var15.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_)) | Math.min(15, var15.m_60791_()) << 4
                     );
                  }
               }
            }
         }
      }

      this.fPiJOFfyhM.mjgDdSiVDG(var5, var9);
      return var9;
   }

   public String mUwiNzwBZm() {
      long var1 = Math.max(1L, this.fhquLipmMe.get());
      return String.format(
            Locale.ROOT,
            "light: %d chunks, %.2f ms each (%.2f the chunks around)",
            this.fhquLipmMe.get(),
            this.fiSOQYznvp.get() / 1000000.0 / var1,
            this.fhrOhytxXR.get() / 1000000.0 / var1
         )
         + ", "
         + this.mBwUZEgpbC()
         + ", far grounds kept "
         + this.fBNBFJDeok.get()
         + ", from kept tiles "
         + this.fgZBEqbpJt.get()
         + (ffiENcdRts ? ", far columns at " + fWSEWacDwq.size() + " spots" : "");
   }

   public byte[] mrTVDhHzzl(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      byte[] var7 = this.fFpgqPPbVy.get(var5);
      if (var7 != null) {
         return var7;
      }

      int var8 = Math.max(1, fZEtxtvlIV);
      int var9 = Math.floorDiv(var3, var8) * var8;
      int var10 = Math.floorDiv(var4, var8) * var8;
      byte[][] var11 = this.mQdjHxqmKL(var1, var2, var9, var10, var8);
      return var11[(var4 - var10) * var8 + var3 - var9];
   }

   private byte[][] mQdjHxqmKL(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5) {
      long var6 = System.nanoTime();
      long var8 = this.faFSVATGHU.get();
      CUsQkopXAk.NbIArfGZCJ var10 = this.fclojqkCFd.get();
      int var11 = (var5 << 4) + 2 * fhelqAAIJE;
      int var12 = (var3 << 4) - fhelqAAIJE;
      int var13 = (var4 << 4) - fhelqAAIJE;
      int var14 = var5 + 2;
      ProtoChunk[] var15 = new ProtoChunk[var14 * var14];
      Int2ObjectOpenHashMap[] var16 = new Int2ObjectOpenHashMap[var14 * var14];
      int var17 = this.height >> 4;
      int var18 = 0;

      for (int var19 = 0; var19 < var14 * var14; var19++) {
         int var20 = var3 + var19 % var14 - 1;
         int var21 = var4 + var19 / var14 - 1;
         boolean var22 = var19 % var14 >= 1 && var19 % var14 <= var5 && var19 / var14 >= 1 && var19 / var14 <= var5;
         if (fhelqAAIJE > 0 || var22) {
            var15[var19] = this.mhqQsXXHuZ(var1, var2, var20, var21);
            if (var22 || fpBqyUeGbc && !this.fCWhRrzYIW) {
               var16[var19] = this.mpGzzOtAun(var1, var2, var20, var21);
               ObjectIterator var23 = Int2ObjectMaps.fastIterable(var16[var19]).iterator();

               while (var23.hasNext()) {
                  it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry var24 = (it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry)var23.next();
                  var18 = Math.max(var18, var24.getIntKey() >> 8 >> 4);
               }
            }

            for (int var42 = var17 - 1; var42 >= var18; var42--) {
               if (!var15[var19].m_183278_(var42).m_188008_()) {
                  var18 = var42;
                  break;
               }
            }
         }
      }

      int var37 = Math.min(this.height, var18 + 2 << 4);
      long var38 = System.nanoTime();
      this.fhrOhytxXR.addAndGet(var38 - var6);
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
               if (this.fCWhRrzYIW) {
                  byte[] var59 = this.mZHuSUfqVw(var1, var2, var3 + var39 % var14 - 1, var4 + var39 / var14 - 1);

                  for (int var62 = 0; var62 < var37; var62++) {
                     int var66 = var62 << 8;

                     for (int var70 = var28; var70 < var29; var70++) {
                        for (int var73 = var26; var73 < var27; var73++) {
                           byte var76 = var59[var66 | var70 << 4 | var73];
                           if (var76 != 0) {
                              var10.mwQGeaWeSG(var46 + var73, var62, var25 + var70, var76 & 15, var76 >> 4 & 15);
                           }
                        }
                     }
                  }
               } else {
                  for (int var30 = 0; var30 << 4 < var37; var30++) {
                     LevelChunkSection var31 = var43.m_183278_(var30);
                     if (!var31.m_188008_()) {
                        for (int var32 = 0; var32 < 16 && (var30 << 4) + var32 < var37; var32++) {
                           int var33 = (var30 << 4) + var32;

                           for (int var34 = var28; var34 < var29; var34++) {
                              for (int var35 = var26; var35 < var27; var35++) {
                                 BlockState var36 = var31.m_62982_(var35, var32, var34);
                                 if (!var36.m_60795_()) {
                                    var10.mwQGeaWeSG(
                                       var46 + var35, var33, var25 + var34, var36.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_), var36.m_60791_()
                                    );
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
                  var10.mFAyINyyXj(
                     var57,
                     var55,
                     var60,
                     var63.m_60795_() ? 0 : var63.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_),
                     var63.m_60795_() ? 0 : var63.m_60791_()
                  );
               }
            }
         }
      }

      var10.mzasWBUazg();
      byte[] var41 = null;
      if (this.fUJtAxkBfQ) {
         var41 = var10.mOyxoDsRRJ();
         var10.fAuxbQQCLa = var41;
         var10.mzasWBUazg();
      }

      int var45 = var11 * var11;
      byte[][] var48 = new byte[var5 * var5][];

      for (int var50 = 0; var50 < var5 * var5; var50++) {
         int var52 = var50 % var5;
         int var54 = var50 / var5;
         int var56 = fhelqAAIJE + (var52 << 4);
         int var58 = fhelqAAIJE + (var54 << 4);
         byte[] var61 = new byte[256 * this.height];

         for (int var64 = 0; var64 < 16; var64++) {
            for (int var67 = 0; var67 < 16; var67++) {
               int var71 = (var67 | var64 << 4) * this.height;
               int var74 = (var64 + var58) * var11 + var67 + var56;

               for (int var77 = 0; var77 < var37; var77++) {
                  int var80 = var77 * var45 + var74;
                  var61[var71 + var77] = this.fUJtAxkBfQ ? (byte)(var41[var80] << 4 | var10.fwXukGuyrC[var80]) : var10.fwXukGuyrC[var80];
               }

               if (this.fUJtAxkBfQ) {
                  for (int var78 = var37; var78 < this.height; var78++) {
                     var61[var71 + var78] = 15;
                  }
               }
            }
         }

         byte[] var65 = new byte[68 * this.height];

         for (int var68 = 0; var68 < 68; var68++) {
            int var72 = (mQNCcNviEA(var68) + var58) * var11 + mEJpVJPmZn(var68) + var56;

            for (int var75 = 0; var75 < this.height; var75++) {
               int var79 = var75 * var45 + var72;
               var65[var68 * this.height + var75] = var75 >= var37
                  ? (byte)(this.fUJtAxkBfQ ? 15 : 0)
                  : (this.fUJtAxkBfQ ? (byte)(var41[var79] << 4 | var10.fwXukGuyrC[var79]) : var10.fwXukGuyrC[var79]);
            }
         }

         long var69 = mPgLcMBptz(var3 + var52, var4 + var54);
         if (this.structures == null || !this.mHcMVmxpuw(var8, var3 + var52, var4 + var54)) {
            this.fGVfUVHeim.mjgDdSiVDG(var69, var65);
            this.fFpgqPPbVy.mjgDdSiVDG(var69, var61);
         }

         var48[var50] = var61;
      }

      this.fhquLipmMe.addAndGet(var5 * var5);
      this.fiSOQYznvp.addAndGet(System.nanoTime() - var6);
      return var48;
   }

   private static int mEJpVJPmZn(int var0) {
      return var0 < 18 ? var0 - 1 : (var0 < 36 ? var0 - 19 : (var0 < 52 ? -1 : 16));
   }

   private static int mQNCcNviEA(int var0) {
      return var0 < 18 ? -1 : (var0 < 36 ? 16 : (var0 < 52 ? var0 - 36 : var0 - 52));
   }

   static int mUMxgmeAaj(int var0, int var1) {
      return var1 == -1 ? var0 + 1 : (var1 == 16 ? 19 + var0 : (var0 == -1 ? 36 + var1 : 52 + var1));
   }

   public void merNPBZqbr(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5, int var6, BlockState[] var7, byte[] var8) {
      this.mRfLgzfDzP(var1, var2, var3, var4, var7);
      int var9 = var5 >> 4;
      int var10 = var6 >> 4;
      byte[] var11 = this.fGVfUVHeim.get(mPgLcMBptz(var9, var10));
      if (var11 == null) {
         int var12 = Math.max(1, fZEtxtvlIV);
         this.mQdjHxqmKL(var1, var2, Math.floorDiv(var9, var12) * var12, Math.floorDiv(var10, var12) * var12, var12);
         var11 = this.fGVfUVHeim.get(mPgLcMBptz(var9, var10));
      }

      int var14 = var3 - (var9 << 4);
      int var13 = var4 - (var10 << 4);
      if (var11 == null || var14 < -1 || var13 < -1 || var14 > 16 || var13 > 16 || var14 >= 0 && var14 < 16 && var13 >= 0 && var13 < 16) {
         Arrays.fill(var8, 0, this.height, (byte)(this.fUJtAxkBfQ ? 15 : 0));
      } else {
         System.arraycopy(var11, mUMxgmeAaj(var14, var13) * this.height, var8, 0, this.height);
      }
   }

   public CUsQkopXAk.NODGpugBrO mCQXKeVUNv(
      CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5, int var6, CUsQkopXAk.NogtcItlkF var7, CUsQkopXAk.NGrVmApoqD var8
   ) {
      if (fEDRRAzjeK && LIGHT && var6 < 15 && var6 >= 2) {
         long var9 = System.nanoTime();
         CUsQkopXAk.NODGpugBrO var11 = this.ffkPNBhWIv.get();
         int var12 = var5 / var6;
         int var13 = Math.min(var12, (14 + var6 - 1) / var6);
         var11.reset(var3, var4, var6, var12, var13, this.height);
         int var14 = var11.frWIAavzkm;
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
                  this.mgQfqVxKWy(var1, var2, var18, var19, var22, var6, var15);
                  System.arraycopy(var15, 0, var11.blocks, var21, this.height);
                  if (fqfaBqGmtL) {
                     CPgIhrNNkk var23 = this.learned(var1, var2, var22 == null ? this.mlflHIZFBr(var1, var18 >> 4, var19 >> 4) : var22).cover();
                     var23.decorateLights(var15, var18, var19, var6);

                     for (int var24 = 0; var24 < this.height; var24++) {
                        BlockState var25 = var15[var24];
                        var11.fiFVnsYzWo[var21 + var24] = var25 != null && var11.blocks[var21 + var24] == null ? (byte)var25.m_60791_() : 0;
                     }
                  }
               }
            }
         }

         var11.mWOiuPMshz();
         this.fLMBFsiNrJ.incrementAndGet();
         this.fXrCcDhcvi.addAndGet(System.nanoTime() - var9);
         return var11;
      } else {
         return null;
      }
   }

   public String mBwUZEgpbC() {
      long var1 = Math.max(1L, this.fLMBFsiNrJ.get());
      return String.format(Locale.ROOT, "far light: %d tiles, %.2f ms each", this.fLMBFsiNrJ.get(), this.fXrCcDhcvi.get() / 1000000.0 / var1);
   }

   public Holder<Biome> mNhPPvrzgv(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5) {
      ProtoChunk var6 = this.mhqQsXXHuZ(var1, var2, var3 >> 4, var5 >> 4);
      int var7 = Math.max(this.minY, Math.min(this.minY + this.height - 1, var4));
      return var6.m_203495_(QuartPos.m_175400_(var3), QuartPos.m_175400_(var7), QuartPos.m_175400_(var5));
   }

   public int mXIiTWcNux(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      ProtoChunk var5 = this.mhqQsXXHuZ(var1, var2, var3 >> 4, var4 >> 4);
      int var6 = var5.m_5885_(Types.WORLD_SURFACE_WG, var3 & 15, var4 & 15) - this.minY;
      return var6 < 0 ? Integer.MIN_VALUE : var6;
   }

   private static long mPgLcMBptz(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private ProtoChunk mhqQsXXHuZ(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      ProtoChunk var5 = this.fBeooTXtBP.get(mPgLcMBptz(var3, var4));
      return var5 != null ? var5 : this.mFZpAqiiWG(this.fBeooTXtBP, this.faFbcvIxUx, mPgLcMBptz(var3, var4), () -> this.meYYykdcxe(var1, var2, var3, var4));
   }

   private ProtoChunk meYYykdcxe(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      ProtoChunk var7 = this.fBeooTXtBP.get(var5);
      if (var7 != null) {
         return var7;
      }

      if (this.fOHeZvYgcG != null) {
         LevelChunkSection[] var8 = CPUzJxxXpn.take(this.fWQLkeCWwm, var3, var4);
         if (var8 != null && var8.length == this.fYhxbAaqsa.m_151559_()) {
            ProtoChunk var9 = new ProtoChunk(
               new ChunkPos(var3, var4), UpgradeData.f_63320_, var8, new ProtoChunkTicks(), new ProtoChunkTicks(), this.fYhxbAaqsa, this.fTWdhnHfQU, null
            );
            var9.m_7150_(ChunkStatus.f_62320_);
            Heightmap.m_64256_(var9, fVmICSMIhU);
            this.fBeooTXtBP.mjgDdSiVDG(var5, var9);
            this.fsBHNBrjSe.incrementAndGet();
            return var9;
         }
      }

      FrameGate.await();
      long var20 = System.nanoTime();
      if (this.fOHeZvYgcG != null) {
         long var21 = this.faFSVATGHU.get();
         ProtoChunk var22 = this.structures == null
            ? this.fOHeZvYgcG.make(var3, var4)
            : this.fOHeZvYgcG.make(var3, var4, this.megQfYbSbH(this.mywsjmVXzZ(var3, var4), var3, var4));
         Heightmap.m_64256_(var22, fVmICSMIhU);
         if (this.structures == null || !this.mHcMVmxpuw(var21, var3, var4)) {
            this.fBeooTXtBP.mjgDdSiVDG(var5, var22);
         }

         if (fITeMHCdVN) {
            this.fnyXboPxWY.add(var5);
         }

         this.fynjJHJcpd.incrementAndGet();
         this.fCjgVFwofC.addAndGet(System.nanoTime() - var20);
         return var22;
      } else {
         ProtoChunk var10 = new ProtoChunk(new ChunkPos(var3, var4), UpgradeData.f_63320_, this.fYhxbAaqsa, this.fTWdhnHfQU, null);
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
                  LevelChunkSection var18 = var10.m_183278_(var10.m_151564_(var17));
                  var18.m_62991_(var13, var17 & 15, var14, var16, false);
               }
            }
         }

         if (this.fDzEQhKXfA != null) {
            try {
               this.fDzEQhKXfA.mZflfeWVjQ(var10);
            } catch (RuntimeException | LinkageError var19) {
               SeedGenCore.LOGGER.debug("SGVK D0029 {} {} {}", new Object[]{var3, var4, var19.toString()});
            }
         }

         Heightmap.m_64256_(var10, fVmICSMIhU);
         this.fBeooTXtBP.mjgDdSiVDG(var5, var10);
         this.fynjJHJcpd.incrementAndGet();
         this.fCjgVFwofC.addAndGet(System.nanoTime() - var20);
         return var10;
      }
   }

   private CnXxypmTFe.NiUZMBcBMl terrain(final CHGMGBDNqn var1, final CUsQkopXAk.NBHUpHtKtb var2) {
      final MutableBlockPos var3 = new MutableBlockPos();
      return new CnXxypmTFe.NiUZMBcBMl() {
         private final long[] keys = new long[]{
            Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE
         };
         private final ProtoChunk[] chunks = new ProtoChunk[9];

         private ProtoChunk mxctpcLTQQ(int var1x, int var2x) {
            int var3x = var1x >> 4;
            int var4 = var2x >> 4;
            long var5 = CUsQkopXAk.mPgLcMBptz(var3x, var4);
            int var7 = Math.floorMod(var3x, 3) * 3 + Math.floorMod(var4, 3);
            if (this.keys[var7] != var5) {
               this.chunks[var7] = CUsQkopXAk.this.mhqQsXXHuZ(var1, var2, var3x, var4);
               this.keys[var7] = var5;
            }

            return this.chunks[var7];
         }

         @Override
         public BlockState at(int var1x, int var2x, int var3x) {
            return this.mxctpcLTQQ(var1x, var3x).m_8055_(var3.m_122178_(var1x, var2x, var3x));
         }

         @Override
         public int surface(Types var1x, int var2x, int var3x) {
            return this.mxctpcLTQQ(var2x, var3x).m_5885_(var1x, var2x & 15, var3x & 15) + 1;
         }

         @Override
         public int exactBottom() {
            return CUsQkopXAk.fDQcjLsbTe ? CUsQkopXAk.this.minY : Integer.MIN_VALUE;
         }
      };
   }

   private Set<Holder<Biome>> mBLgLDTJPc(CHGMGBDNqn var1, int var2, int var3) {
      long var4 = mPgLcMBptz(var2, var3);
      Set var6 = this.biomes.get(var4);
      if (var6 != null) {
         return var6;
      }

      if (this.fOHeZvYgcG != null) {
         this.mhqQsXXHuZ(var1, null, var2, var3);
         Set var7 = this.fOHeZvYgcG.biomesIn(var2, var3);
         if (var7 != null) {
            this.biomes.mjgDdSiVDG(var4, var7);
            return var7;
         }
      }

      HashSet var10 = new HashSet();

      for (int var8 = this.minY >> 2; var8 < this.minY + this.height >> 2; var8++) {
         for (int var9 = 0; var9 < 16; var9++) {
            var10.add(
               this.fOHeZvYgcG != null
                  ? this.fOHeZvYgcG.noiseBiome((var2 << 2) + (var9 & 3), var8, (var3 << 2) + (var9 >> 2))
                  : var1.mDcWuJDTvg((var2 << 4) + (var9 & 3) * 4, var8 << 2, (var3 << 4) + (var9 >> 2) * 4)
            );
         }
      }

      Set var11 = Set.copyOf(var10);
      this.biomes.mjgDdSiVDG(var4, var11);
      return var11;
   }

   private CUsQkopXAk.Learned mnWaXWIzKJ(Holder<Biome> var1, CghKAJfuCN.Stored var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      List var5 = ((Biome)var1.m_203334_()).m_47536_().m_47818_();

      for (String var7 : var2.free()) {
         for (int var8 = 0; var8 < Math.min(var5.size(), this.fxgWhVLjeT.size()); var8++) {
            for (Holder var10 : (HolderSet)var5.get(var8)) {
               if (var10.m_203543_().map(var1x -> var1x.m_135782_().toString().equals(var7)).orElse(false)) {
                  int var11 = this.fxgWhVLjeT.get(var8).f_220625_().applyAsInt((PlacedFeature)var10.m_203334_());
                  if (var11 >= 0) {
                     var3.add((PlacedFeature)var10.m_203334_());
                     var4.add(new int[]{var11, var8});
                  }
               }
            }
         }
      }

      int[] var12 = var4.stream().mapToInt(var0 -> var0[0]).toArray();
      int[] var13 = var4.stream().mapToInt(var0 -> var0[1]).toArray();
      var2.cover().covered = this.fPFpJyoPyE;
      return new CUsQkopXAk.Learned(var2.cover(), List.copyOf(var3), var12, var13, "stored: " + var2.summary());
   }

   public String mLnkhkMxZm() {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.fILlpSmxyJ.entrySet()) {
         if (((FutureTask)var3.getValue()).isDone()) {
            try {
               var1.append("\n      ")
                  .append(var3.getKey())
                  .append(": ")
                  .append(((CUsQkopXAk.Learned)((FutureTask)var3.getValue()).get()).summary())
                  .append("\n        far:")
                  .append(((CUsQkopXAk.Learned)((FutureTask)var3.getValue()).get()).cover().stats());
            } catch (Exception var5) {
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "far columns %d (%.1f us each, %.1f us of it the learned cover), free runs %d, learning %.0f ms:%s",
         this.fdBKFlgdRL.get(),
         this.fEOoCupAHj.get() / 1000.0 / Math.max(1L, this.fdBKFlgdRL.get()),
         this.fqIxGSgloS.get() / 1000.0 / Math.max(1L, this.fdBKFlgdRL.get()),
         this.fjddrIHFwg.get(),
         this.fRHmbaMyLP.get() / 1000000.0,
         var1
      );
   }

   private static Object mtZYIKyAHs(Holder<Biome> var0) {
      return var0.m_203543_().map(var0x -> (Holder)var0x).orElse(var0);
   }

   private static boolean mZxPBtvoLo(Holder<Biome> var0, Holder<Biome> var1) {
      return var0 == var1 || var0 != null && var1 != null && mtZYIKyAHs(var0).equals(mtZYIKyAHs(var1));
   }

   CUsQkopXAk.Learned learned(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, Holder<Biome> var3) {
      if (var3 == null) {
         return fcDPeukfxW;
      }

      Object var4 = mtZYIKyAHs(var3);
      FutureTask var5 = this.fILlpSmxyJ.get(var4);
      if (var5 == null) {
         FutureTask var6 = new FutureTask<>(() -> {
            CghKAJfuCN.Stored var4x = fXmYJPuLUW ? null : CghKAJfuCN.load(var3, this.seed);
            return var4x != null ? this.mnWaXWIzKJ(var3, var4x) : this.learn(var1, var2, var3);
         });
         var5 = this.fILlpSmxyJ.putIfAbsent(var4, var6);
         if (var5 == null) {
            var5 = var6;
            var6.run();
         }
      }

      try {
         return (CUsQkopXAk.Learned)var5.get();
      } catch (InterruptedException var7) {
         Thread.currentThread().interrupt();
         throw new CancellationException("interrupted while " + var4 + " was learned");
      } catch (ExecutionException var8) {
         SeedGenCore.LOGGER.warn("SGVK D0030 {} {}", var4, var8.getCause().toString());
         this.fILlpSmxyJ.remove(var4, var5);
         return fcDPeukfxW;
      }
   }

   private List<long[]> mlqGicEOGF(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, Holder<Biome> var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      BlockState[] var6 = new BlockState[this.height];
      int[] var7 = this.flFPHEQHIR != null
         ? this.flFPHEQHIR
         : new int[]{this.minY + this.height / 4, this.minY + this.height / 2, this.minY + this.height * 3 / 4};

      for (int var8 = 0; var8 <= 48 && var4.size() < fgIkHOvque; var8++) {
         for (int var9 = -var8; var9 <= var8 && var4.size() < fgIkHOvque; var9++) {
            for (int var10 = -var8; var10 <= var8 && var4.size() < fgIkHOvque; var10++) {
               if (Math.max(Math.abs(var9), Math.abs(var10)) == var8) {
                  int var11 = var9 * 6;
                  int var12 = var10 * 6;
                  if (mZxPBtvoLo(var3, var1.mDcWuJDTvg(var11 + 1 << 4, var7[1], var12 + 1 << 4))) {
                     boolean var13 = true;

                     for (int var14 = 0; var14 < 4 && var13; var14++) {
                        for (int var18 : var7) {
                           if (!mZxPBtvoLo(var3, var1.mDcWuJDTvg((var11 + (var14 & 1) << 4) + 8, var18, (var12 + (var14 >> 1) << 4) + 8))) {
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
                              if (CPgIhrNNkk.solid(var19)) {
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

      for (int var20 = 0; var4.size() < fgIkHOvque && var20 < var5.size(); var20++) {
         var4.add((long[])var5.get(var20));
      }

      return var4;
   }

   private CUsQkopXAk.Learned learn(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, Holder<Biome> var3) {
      long var4 = System.nanoTime();

      try {
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();
         ArrayList var8 = new ArrayList();
         List var9 = ((Biome)var3.m_203334_()).m_47536_().m_47818_();

         for (int var10 = 0; var10 < Math.min(var9.size(), this.fxgWhVLjeT.size()); var10++) {
            StepFeatureData var11 = this.fxgWhVLjeT.get(var10);
            IntRBTreeSet var12 = new IntRBTreeSet();

            for (Holder var14 : (HolderSet)var9.get(var10)) {
               int var15 = var11.f_220625_().applyAsInt((PlacedFeature)var14.m_203334_());
               if (var15 >= 0) {
                  var12.add(var15);
               }
            }

            IntBidirectionalIterator var46 = var12.iterator();

            while (var46.hasNext()) {
               int var48 = (Integer)var46.next();
               PlacedFeature var50 = (PlacedFeature)var11.f_220624_().get(var48);
               if (!this.fPFpJyoPyE || !var50.f_191776_().stream().anyMatch(var0 -> var0 instanceof HeightmapPlacement)) {
                  var6.add(var50);
                  var8.add(new int[]{var48, var10});
                  String var16 = null;

                  for (Holder var18 : (HolderSet)var9.get(var10)) {
                     if (var18.m_203334_() == var50) {
                        var16 = var18.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse(null);
                     }
                  }

                  var7.add(var16);
               }
            }
         }

         if (var6.isEmpty()) {
            return new CUsQkopXAk.Learned(CPgIhrNNkk.NONE, List.of(), new int[0], new int[0], "no features");
         }

         List var43 = this.mlqGicEOGF(var1, var2, var3);
         if (var43.isEmpty()) {
            return new CUsQkopXAk.Learned(CPgIhrNNkk.NONE, List.of(), new int[0], new int[0], var43.isEmpty() ? "no place to learn from" : "no features");
         }

         final int[] var44 = new int[2];
         final CnXxypmTFe.NiUZMBcBMl var45 = this.terrain(var1, var2);
         CnXxypmTFe.NiUZMBcBMl var47 = new CnXxypmTFe.NiUZMBcBMl() {
            @Override
            public BlockState at(int var1, int var2x, int var3x) {
               var44[0]++;
               BlockState var4x = var45.at(var1, var2x, var3x);
               if (var4x != null && !var4x.m_60795_()) {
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
         CPgIhrNNkk.GroundAt var49 = (var1x, var2x, var3x) -> {
            BlockState var4x = var45.at(var1x, var2x, var3x);
            return var4x != null && !var4x.m_60795_() ? var4x : null;
         };
         Function var51 = CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed);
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
                  CnXxypmTFe.NsuxRlWsva var32 = CnXxypmTFe.growChunk(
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
                        .addAll(CPgIhrNNkk.piecesOf(var32.positions(), var32.states(), var49, this.minY, this.minY + this.height, this.fPFpJyoPyE));
                  }
               }

               BlockState[] var67 = new BlockState[this.height];

               for (int var70 = 0; var70 < 256; var70++) {
                  Arrays.fill(var67, null);
                  var2.fill(var1, (var28 << 4) + (var70 & 15), (var29 << 4) + (var70 >> 4), var67);
                  int var33 = this.height;

                  for (int var34 = this.height - 1; this.fPFpJyoPyE && var34 >= 0; var34--) {
                     if (CPgIhrNNkk.solid(var67[var34])) {
                        var33 = var34;
                        break;
                     }
                  }

                  for (int var76 = 1; var76 < this.height; var76++) {
                     if (CPgIhrNNkk.solid(var67[var76 - 1]) && var67[var76] == null && var76 - 1 < var33) {
                        var55++;
                        var24.computeIfAbsent(var67[var76 - 1].m_60734_(), var0 -> new long[2])[0]++;
                     }

                     if (var67[var76 - 1] == null && CPgIhrNNkk.solid(var67[var76])) {
                        var22++;
                        var24.computeIfAbsent(var67[var76].m_60734_(), var0 -> new long[2])[1]++;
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
               CnXxypmTFe.NsuxRlWsva var64 = CnXxypmTFe.growChunk(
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
            String var71 = String.valueOf(
               BuiltInRegistries.f_256810_.m_7981_(((ConfiguredFeature)((PlacedFeature)var6.get(var68)).f_191775_().m_203334_()).f_65377_())
            );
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

         CPgIhrNNkk var69 = CPgIhrNNkk.of(var57, var59, var55, var22, var24, this.seed, var66.toString());
         var69.covered = this.fPFpJyoPyE;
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
         CghKAJfuCN.save(var3, var69, var63, var79);
         return new CUsQkopXAk.Learned(var69, List.copyOf(var61), var73, var75, var79);
      } finally {
         this.fRHmbaMyLP.addAndGet(System.nanoTime() - var4);
      }
   }

   Holder<Biome> mlflHIZFBr(CHGMGBDNqn var1, int var2, int var3) {
      long var4 = mPgLcMBptz(var2, var3);
      Holder var6 = this.fCKZEZtqzu.get(var4);
      if (var6 == null) {
         var6 = var1.mDcWuJDTvg((var2 << 4) + 8, this.minY + this.height / 2, (var3 << 4) + 8);
         this.fCKZEZtqzu.mjgDdSiVDG(var4, var6);
      }

      return var6;
   }

   private CnXxypmTFe.NsuxRlWsva mOQHNXedFz(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      CnXxypmTFe.NsuxRlWsva var7 = this.fwnbqxpPAS.get(var5);
      if (var7 != null) {
         return var7;
      }

      CUsQkopXAk.Learned var8 = this.learned(var1, var2, this.mlflHIZFBr(var1, var3, var4));
      CnXxypmTFe.NsuxRlWsva var9 = var8.free().isEmpty()
         ? fgTzqucSUk
         : CnXxypmTFe.growChunk(
            var8.free(),
            var8.freeIndexes(),
            var8.freeSteps(),
            this.terrain(var1, var2),
            this.world,
            CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed),
            this.seed,
            var3,
            var4,
            List.of(),
            null,
            null
         );
      if (!var8.free().isEmpty()) {
         this.fjddrIHFwg.incrementAndGet();
      }

      this.fwnbqxpPAS.mjgDdSiVDG(var5, var9);
      return var9;
   }

   private Int2ObjectOpenHashMap<BlockState> mQUEhytial(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      Int2ObjectOpenHashMap var7 = this.fxSuEyMzVR.get(var5);
      if (var7 != null) {
         return var7;
      }

      Int2ObjectOpenHashMap var8 = null;

      for (int[] var12 : fXbyzjhNix) {
         CnXxypmTFe.NsuxRlWsva var13 = this.mOQHNXedFz(var1, var2, var3 + var12[0], var4 + var12[1]);
         List var14 = var13.states();

         for (int var15 = 0; var15 < var14.size(); var15++) {
            BlockPos var16 = var13.positions().get(var15);
            if (var16.m_123341_() >> 4 == var3
               && var16.m_123343_() >> 4 == var4
               && var16.m_123342_() >= this.minY
               && var16.m_123342_() < this.minY + this.height) {
               if (var8 == null) {
                  var8 = new Int2ObjectOpenHashMap();
               }

               var8.put(var16.m_123341_() & 15 | (var16.m_123343_() & 15) << 4 | var16.m_123342_() - this.minY << 8, (BlockState)var14.get(var15));
            }
         }
      }

      var8 = var8 == null ? fpwIFQeQqQ : var8;
      this.fxSuEyMzVR.mjgDdSiVDG(var5, var8);
      return var8;
   }

   public boolean mOjSJaCxGe(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5, int var6) {
      if (var6 > fVYxHleVgw) {
         return false;
      }

      for (int var7 = var3 >> 4; var7 <= var3 + var5 - 1 >> 4; var7++) {
         for (int var8 = var4 >> 4; var8 <= var4 + var5 - 1 >> 4; var8++) {
            if (!this.mQUEhytial(var1, var2, var7, var8).isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   public void mYEvjHSXdJ(int var1, int var2, int var3, int var4) {
      CUsQkopXAk.NznZRnVtkC var5 = this.fiQkDKqbAA.get();
      var5.id = new CUsQkopXAk.NNGhWeUGJC(var1, var2, var3, var4);
      var5.columns = Math.max(1, var3 / var4);
      synchronized (this.fGyUjCNsJc) {
         var5.kept = this.fGyUjCNsJc.remove(var5.id);
      }

      var5.faHkiLkJuV = new CUsQkopXAk.NjOIhqhVHw[var5.columns * var5.columns];
   }

   public void mgrvRgFAOl() {
      CUsQkopXAk.NznZRnVtkC var1 = this.fiQkDKqbAA.get();
      if (var1.id != null && CGhYUiugor.NpCoqGciQu.missed()) {
         synchronized (this.fGyUjCNsJc) {
            this.fGyUjCNsJc.put(var1.id, var1.faHkiLkJuV);
         }
      }

      var1.id = null;
      var1.kept = null;
      var1.faHkiLkJuV = null;
   }

   public void mgQfqVxKWy(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, Holder<Biome> var5, int var6, BlockState[] var7) {
      long var8 = System.nanoTime();
      long var10 = (long)var3 << 32 | var4 & 4294967295L;
      if (ffiENcdRts) {
         fWSEWacDwq.add(var10);
      }

      CUsQkopXAk.NznZRnVtkC var12 = this.fiQkDKqbAA.get();
      int var13 = var12.mraHtONLtM(var3, var4);
      CUsQkopXAk.NjOIhqhVHw var14 = var13 >= 0 && var12.kept != null ? var12.kept[var13] : null;
      if (var14 != null) {
         this.fgZBEqbpJt.incrementAndGet();
      } else if (fYpMbNPWsB) {
         var14 = this.fDvWuKIljM.get(var10);
         if (var14 != null) {
            this.fBNBFJDeok.incrementAndGet();
         }
      }

      if (var14 != null) {
         var14.into(var7);
      } else {
         Arrays.fill(var7, null);
         var2.fill(var1, var3, var4, var7);
         if (fYpMbNPWsB || var13 >= 0) {
            var14 = CUsQkopXAk.NjOIhqhVHw.of(var7);
            if (fYpMbNPWsB) {
               this.fDvWuKIljM.mxsFqCPAIa(var10, var14);
            }
         }
      }

      if (var13 >= 0) {
         var12.faHkiLkJuV[var13] = var14;
      }

      Int2ObjectOpenHashMap var15 = var6 <= fVYxHleVgw ? this.mQUEhytial(var1, var2, var3 >> 4, var4 >> 4) : fpwIFQeQqQ;
      if (!var15.isEmpty()) {
         int var16 = var3 & 15 | (var4 & 15) << 4;

         for (int var17 = 0; var17 < this.height; var17++) {
            BlockState var18 = (BlockState)var15.get(var16 | var17 << 8);
            if (var18 != null) {
               var7[var17] = var18.m_60795_() ? null : var18;
            }
         }
      }

      long var19 = System.nanoTime();
      this.learned(var1, var2, var5 == null ? this.mlflHIZFBr(var1, var3 >> 4, var4 >> 4) : var5).cover().decorate(var7, var3, var4);
      this.fqIxGSgloS.addAndGet(System.nanoTime() - var19);
      this.fEOoCupAHj.addAndGet(System.nanoTime() - var8);
      this.fdBKFlgdRL.incrementAndGet();
   }

   private CnXxypmTFe.NsuxRlWsva mQGDTygtZP(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, List<CnXxypmTFe.NsuxRlWsva> var5) {
      HashSet var6 = new HashSet();

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            var6.addAll(this.mBLgLDTJPc(var1, var3 + var7, var4 + var8));
         }
      }

      List var19 = this.structures == null ? List.of() : this.mywsjmVXzZ(var3, var4).starts();
      ArrayList var20 = new ArrayList();
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < this.fxgWhVLjeT.size(); var10++) {
         StepFeatureData var11 = this.fxgWhVLjeT.get(var10);
         IntRBTreeSet var12 = new IntRBTreeSet();

         for (Holder var14 : var6) {
            List var15 = ((Biome)var14.m_203334_()).m_47536_().m_47818_();
            if (var10 < var15.size()) {
               for (Holder var17 : (HolderSet)var15.get(var10)) {
                  int var18 = var11.f_220625_().applyAsInt((PlacedFeature)var17.m_203334_());
                  if (var18 >= 0) {
                     var12.add(var18);
                  }
               }
            }
         }

         IntBidirectionalIterator var25 = var12.iterator();

         while (var25.hasNext()) {
            int var26 = (Integer)var25.next();
            PlacedFeature var28 = (PlacedFeature)var11.f_220624_().get(var26);
            if (!this.fCWhRrzYIW || !var28.f_191776_().stream().anyMatch(var0 -> var0 instanceof HeightmapPlacement)) {
               var20.add(var28);
               var9.add(new int[]{var26, var10});
            }
         }
      }

      if (var20.isEmpty() && var19.isEmpty()) {
         return new CnXxypmTFe.NsuxRlWsva(List.of(), List.of());
      }

      FrameGate.await();
      int[] var21 = new int[var9.size()];
      int[] var22 = new int[var9.size()];

      for (int var23 = 0; var23 < var9.size(); var23++) {
         var21[var23] = ((int[])var9.get(var23))[0];
         var22[var23] = ((int[])var9.get(var23))[1];
      }

      long var24 = System.nanoTime();
      Function var27 = this.fOHeZvYgcG != null ? this.fQLDSvNkSL.get()::getBiome : CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed);
      CnXxypmTFe.NsuxRlWsva var29 = !this.fpuJHYxQhl && var19.isEmpty()
         ? CnXxypmTFe.growChunk(var20, var21, var22, this.terrain(var1, var2), this.world, var27, this.seed, var3, var4, var5, null, null)
         : CnXxypmTFe.growChunkWith(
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
            var19.isEmpty() ? null : this.mvdBbAGHlc(var19, var3, var4),
            this.fpuJHYxQhl
         );
      this.fGaqUVWxTg.addAndGet(System.nanoTime() - var24);
      if (fITeMHCdVN) {
         this.feTpJkVRYI.add(mPgLcMBptz(var3, var4));
      }

      this.fNfHVHmuzQ.incrementAndGet();
      this.fxGwovvCUW.addAndGet(var29.states().size());
      return var29;
   }

   private CnXxypmTFe.NsuxRlWsva mHsouRXqpt(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      return this.mFZpAqiiWG(this.fgGPBCitfx, this.fjGClgJtOH, mPgLcMBptz(var3, var4), () -> this.mxXwHQZJOq(var1, var2, var3, var4));
   }

   private CnXxypmTFe.NsuxRlWsva mxXwHQZJOq(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      CnXxypmTFe.NsuxRlWsva var7 = this.fgGPBCitfx.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.faFSVATGHU.get();
      CnXxypmTFe.NsuxRlWsva var10 = this.mQGDTygtZP(var1, var2, var3, var4, List.of());
      if (this.structures == null || !this.mHcMVmxpuw(var8, var3, var4)) {
         this.fgGPBCitfx.mjgDdSiVDG(var5, var10);
      }

      return var10;
   }

   private CnXxypmTFe.NsuxRlWsva mOOQMahwjn(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      return this.mFZpAqiiWG(this.fuXopvwUCF, this.fUbWevfetn, mPgLcMBptz(var3, var4), () -> this.mISqZXKGye(var1, var2, var3, var4));
   }

   private CnXxypmTFe.NsuxRlWsva mISqZXKGye(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      if (this.mMPsCXkrQJ(var3, var4)) {
         return this.mvdjreSTXi(var1, var2, var3, var4);
      }

      if (this.fCWhRrzYIW) {
         return this.mHsouRXqpt(var1, var2, var3, var4);
      }

      long var5 = mPgLcMBptz(var3, var4);
      CnXxypmTFe.NsuxRlWsva var7 = this.fuXopvwUCF.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.faFSVATGHU.get();
      ArrayList var10 = new ArrayList(fFNidUBiny.length);

      for (int[] var14 : fFNidUBiny) {
         var10.add(this.mHsouRXqpt(var1, var2, var3 + var14[0], var4 + var14[1]));
      }

      CnXxypmTFe.NsuxRlWsva var15 = this.mQGDTygtZP(var1, var2, var3, var4, var10);
      if (this.structures == null || !this.mHcMVmxpuw(var8, var3, var4)) {
         this.fuXopvwUCF.mjgDdSiVDG(var5, var15);
      }

      return var15;
   }

   private CnXxypmTFe.NsuxRlWsva mvdjreSTXi(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      return this.myyweISpQU(var1, var2, var3, var4, fnpuggWdzL);
   }

   private CnXxypmTFe.NsuxRlWsva myyweISpQU(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5) {
      int var6 = CcMwtYbVZc.mlgmNFdtUO(var3, var4);
      if (var5 >= var6) {
         return this.mFZpAqiiWG(this.fWCRDIumGd, this.fcFSwUViJw, mPgLcMBptz(var3, var4), () -> this.mszAIsqACu(var1, var2, var3, var4));
      }

      if (var5 <= 0) {
         return this.mHsouRXqpt(var1, var2, var3, var4);
      }

      long var7 = mPgLcMBptz(var3, var4) ^ (long)var5 << 60;
      return this.mFZpAqiiWG(this.fjwtFsKdXg, this.fcFSwUViJw, var7, () -> this.mBGBMDcJvI(var1, var2, var3, var4, var5, var7));
   }

   private CnXxypmTFe.NsuxRlWsva mBGBMDcJvI(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4, int var5, long var6) {
      CnXxypmTFe.NsuxRlWsva var8 = this.fjwtFsKdXg.get(var6);
      if (var8 != null) {
         return var8;
      }

      long var9 = this.faFSVATGHU.get();
      int[][] var11 = CcMwtYbVZc.mDBTzOGBsS(var3, var4);
      ArrayList var12 = new ArrayList(var11.length);

      for (int[] var16 : var11) {
         var12.add(this.myyweISpQU(var1, var2, var3 + var16[0], var4 + var16[1], var5 - 1));
      }

      CnXxypmTFe.NsuxRlWsva var17 = this.mQGDTygtZP(var1, var2, var3, var4, var12);
      if (this.structures == null || !this.mVdSWUdOVq(var9, var3, var4, CcMwtYbVZc.fKhOoAhMWV)) {
         this.fjwtFsKdXg.mjgDdSiVDG(var6, var17);
      }

      return var17;
   }

   private CnXxypmTFe.NsuxRlWsva mszAIsqACu(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      CnXxypmTFe.NsuxRlWsva var7 = this.fWCRDIumGd.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.faFSVATGHU.get();
      int[][] var10 = CcMwtYbVZc.mDBTzOGBsS(var3, var4);
      ArrayList var11 = new ArrayList(var10.length);

      for (int[] var15 : var10) {
         var11.add(this.myyweISpQU(var1, var2, var3 + var15[0], var4 + var15[1], Integer.MAX_VALUE));
      }

      CnXxypmTFe.NsuxRlWsva var16 = this.mQGDTygtZP(var1, var2, var3, var4, var11);
      if (this.structures == null || !this.mVdSWUdOVq(var8, var3, var4, CcMwtYbVZc.fKhOoAhMWV)) {
         this.fWCRDIumGd.mjgDdSiVDG(var5, var16);
      }

      return var16;
   }

   private Int2ObjectOpenHashMap<BlockState> mpGzzOtAun(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      return this.mFZpAqiiWG(this.fJRilQjoAb, this.fqqIQDrKtS, mPgLcMBptz(var3, var4), () -> this.mcuZxFYJNK(var1, var2, var3, var4));
   }

   private Int2ObjectOpenHashMap<BlockState> mcuZxFYJNK(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, int var3, int var4) {
      long var5 = mPgLcMBptz(var3, var4);
      Int2ObjectOpenHashMap var7 = this.fJRilQjoAb.get(var5);
      if (var7 != null) {
         return var7;
      }

      long var8 = this.faFSVATGHU.get();
      Int2ObjectOpenHashMap var10 = new Int2ObjectOpenHashMap();
      boolean var11 = this.mMPsCXkrQJ(var3, var4);

      for (int[] var15 : var11 ? CcMwtYbVZc.mbKttpsKHs(var3, var4) : fXbyzjhNix) {
         CnXxypmTFe.NsuxRlWsva var16 = var11
            ? this.mvdjreSTXi(var1, var2, var3 + var15[0], var4 + var15[1])
            : this.mOOQMahwjn(var1, var2, var3 + var15[0], var4 + var15[1]);
         List var17 = var16.states();

         for (int var18 = 0; var18 < var17.size(); var18++) {
            BlockPos var19 = var16.positions().get(var18);
            if (var19.m_123341_() >> 4 == var3
               && var19.m_123343_() >> 4 == var4
               && var19.m_123342_() >= this.minY
               && var19.m_123342_() < this.minY + this.height) {
               var10.put(var19.m_123341_() & 15 | (var19.m_123343_() & 15) << 4 | var19.m_123342_() - this.minY << 8, (BlockState)var17.get(var18));
            }
         }
      }

      if (this.fPzjtrkWZi && var3 >= -1 && var3 <= 0 && var4 >= -1 && var4 <= 0) {
         CnXxypmTFe.NsuxRlWsva var20 = this.fzjAurwEFl;
         if (var20 == null) {
            var20 = var3 == 0 && var4 == 0 ? this.mtHKAgIxtP(var1, var2, var10) : null;
            if (var20 == null) {
               this.mpGzzOtAun(var1, var2, 0, 0);
               var20 = this.fzjAurwEFl;
            }
         }

         if (var20 != null) {
            for (int var21 = 0; var21 < var20.states().size(); var21++) {
               BlockPos var22 = var20.positions().get(var21);
               if (var22.m_123341_() >> 4 == var3
                  && var22.m_123343_() >> 4 == var4
                  && var22.m_123342_() >= this.minY
                  && var22.m_123342_() < this.minY + this.height) {
                  var10.put(var22.m_123341_() & 15 | (var22.m_123343_() & 15) << 4 | var22.m_123342_() - this.minY << 8, var20.states().get(var21));
               }
            }
         }
      }

      if (this.structures == null || !this.mVdSWUdOVq(var8, var3, var4, var11 ? CcMwtYbVZc.fKhOoAhMWV + 1 : 0)) {
         this.fJRilQjoAb.mjgDdSiVDG(var5, var10);
      }

      return var10;
   }

   public void mQuanfydlD(boolean var1) {
      this.fPzjtrkWZi = var1;
   }

   private CnXxypmTFe.NsuxRlWsva mtHKAgIxtP(CHGMGBDNqn var1, CUsQkopXAk.NBHUpHtKtb var2, Int2ObjectOpenHashMap<BlockState> var3) {
      ProtoChunk var4 = this.mhqQsXXHuZ(var1, var2, 0, 0);
      MutableBlockPos var5 = new MutableBlockPos();
      int var6 = this.minY;

      for (int var7 = this.height - 1; var7 >= 0; var7--) {
         BlockState var8 = (BlockState)var3.get(var7 << 8);
         if (var8 == null) {
            var8 = var4.m_8055_(var5.m_122178_(0, this.minY + var7, 0));
         }

         if ((var8.m_280555_() || !var8.m_60819_().m_76178_()) && !(var8.m_60734_() instanceof LeavesBlock)) {
            var6 = this.minY + var7;
            break;
         }
      }

      int var10 = var6;

      while (var10 > 63 && Blocks.f_50752_.m_49966_().equals(this.mVIlucmcPv(var4, var3, var10))) {
         var10--;
      }

      BlockPos var11 = new BlockPos(0, Math.max(this.minY + 1, var10), 0);
      CnXxypmTFe.NsuxRlWsva var9 = CnXxypmTFe.build(
         var2x -> new EndPodiumFeature(false).m_225028_(FeatureConfiguration.f_67737_, var2x, this.world.generator(), RandomSource.m_216327_(), var11),
         this.terrain(var1, var2),
         this.world,
         CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed),
         this.seed,
         RandomSource.m_216335_(this.seed),
         "the exit portal"
      );
      this.fzjAurwEFl = var9;
      return var9;
   }

   private BlockState mVIlucmcPv(ProtoChunk var1, Int2ObjectOpenHashMap<BlockState> var2, int var3) {
      BlockState var4 = (BlockState)var2.get(var3 - this.minY << 8);
      return var4 != null ? var4 : var1.m_8055_(new BlockPos(0, var3, 0));
   }

   private <T> T mFZpAqiiWG(CUsQkopXAk.NKnluIUXuj<T> var1, ConcurrentHashMap<Long, CompletableFuture<Object>> var2, long var3, Supplier<T> var5) {
      Object var6 = var1.get(var3);
      if (var6 == null && fWvQPIGXpP) {
         CompletableFuture var7 = new CompletableFuture();
         CompletableFuture var8 = var2.putIfAbsent(var3, var7);
         if (var8 != null) {
            this.fsYwiLsfCi.incrementAndGet();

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

   record Learned(CPgIhrNNkk cover, List<PlacedFeature> free, int[] freeIndexes, int[] freeSteps, String summary) {
   }

   public interface NBHUpHtKtb {
      void fill(CHGMGBDNqn var1, int var2, int var3, BlockState[] var4);
   }

   public interface NGrVmApoqD {
      boolean wants(int var1, int var2);
   }

   private static final class NKnluIUXuj<T> {
      private final Long2ObjectLinkedOpenHashMap<T> fqCvqrCVzs = new Long2ObjectLinkedOpenHashMap();
      private int fqkPQYXIvP;
      private long ftqsPgPhDr;
      private long fJRZhcalAu;
      private long fiKhPeHKZE;
      private final LongOpenHashSet fGQBNDqNSy = new LongOpenHashSet();

      NKnluIUXuj(int var1) {
         this.fqkPQYXIvP = var1;
      }

      synchronized void mUesCDbqpv(int var1) {
         this.fqkPQYXIvP = var1;

         while (this.fqCvqrCVzs.size() > var1) {
            long var2 = this.fqCvqrCVzs.firstLongKey();
            this.fqCvqrCVzs.removeFirst();
            if (this.fGQBNDqNSy.size() < 1000000) {
               this.fGQBNDqNSy.add(var2);
            }
         }
      }

      synchronized boolean mRqJJcEkSN(long var1) {
         return this.fqCvqrCVzs.remove(var1) != null;
      }

      synchronized T get(long var1) {
         Object var3 = this.fqCvqrCVzs.getAndMoveToLast(var1);
         if (var3 == null) {
            this.ftqsPgPhDr++;
         }

         return (T)var3;
      }

      synchronized void mjgDdSiVDG(long var1, T var3) {
         if (this.fqCvqrCVzs.containsKey(var1)) {
            this.fiKhPeHKZE++;
         } else if (this.fGQBNDqNSy.remove(var1)) {
            this.fJRZhcalAu++;
         }

         this.fqCvqrCVzs.putAndMoveToLast(var1, var3);

         while (this.fqCvqrCVzs.size() > this.fqkPQYXIvP) {
            long var4 = this.fqCvqrCVzs.firstLongKey();
            this.fqCvqrCVzs.removeFirst();
            if (this.fGQBNDqNSy.size() < 1000000) {
               this.fGQBNDqNSy.add(var4);
            }
         }
      }

      synchronized int mNLmTXZOop() {
         return this.fqCvqrCVzs.size();
      }

      synchronized String stats() {
         return this.fJRZhcalAu + " remade, " + this.fiKhPeHKZE + " raced";
      }
   }

   private record NNGhWeUGJC(int originX, int originZ, int width, int stride) {
   }

   public static final class NODGpugBrO {
      private int fgFUhTrdWS;
      private int fwOnQbxwjg;
      private int fsiRmGeQVt;
      private int columns;
      private int ftrJWNkPTv;
      private int frWIAavzkm;
      private int height;
      private BlockState[] blocks = new BlockState[0];
      private byte[] fiFVnsYzWo = new byte[0];
      private final CcfLINwsCh fDsQJYcaWL = new CcfLINwsCh();

      void reset(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.fgFUhTrdWS = var1;
         this.fwOnQbxwjg = var2;
         this.fsiRmGeQVt = var3;
         this.columns = var4;
         this.ftrJWNkPTv = var5;
         this.frWIAavzkm = var4 + 2 * var5;
         this.height = var6;
         int var7 = this.frWIAavzkm * this.frWIAavzkm * var6;
         if (this.blocks.length < var7) {
            this.blocks = new BlockState[var7];
            this.fiFVnsYzWo = new byte[var7];
         } else {
            Arrays.fill(this.fiFVnsYzWo, 0, var7, (byte)0);
         }
      }

      public int offset(int var1, int var2) {
         int var3 = Math.floorDiv(var1 - this.fgFUhTrdWS, this.fsiRmGeQVt) + this.ftrJWNkPTv;
         int var4 = Math.floorDiv(var2 - this.fwOnQbxwjg, this.fsiRmGeQVt) + this.ftrJWNkPTv;
         return (var4 * this.frWIAavzkm + var3) * this.height;
      }

      public void mUNPuZrCMb(int var1, int var2, BlockState[] var3) {
         System.arraycopy(this.blocks, this.offset(var1, var2), var3, 0, this.height);
      }

      public byte[] mjagOIICxf() {
         return this.fDsQJYcaWL.mPjQkaDoyu();
      }

      private void mWOiuPMshz() {
         CcfLINwsCh var1 = this.fDsQJYcaWL;
         int var2 = this.height;
         var1.reset(this.frWIAavzkm, var2);

         for (int var3 = 0; var3 < this.frWIAavzkm * this.frWIAavzkm; var3++) {
            for (int var4 = 0; var4 < var2; var4++) {
               BlockState var5 = this.blocks[var3 * var2 + var4];
               if (var5 != null) {
                  var1.mLncDePXZM(var3, var4, var5.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_), var5.m_60791_());
               } else if (this.fiFVnsYzWo[var3 * var2 + var4] > 1) {
                  var1.mLncDePXZM(var3, var4, 0, this.fiFVnsYzWo[var3 * var2 + var4]);
               }
            }
         }

         var1.mUlSvPveWd(this.fsiRmGeQVt);
      }
   }

   public interface NOYJpvYbma {
      ProtoChunk make(int var1, int var2);

      default ProtoChunk make(int var1, int var2, @Nullable Beardifier var3) {
         return this.make(var1, var2);
      }

      default Holder<Biome> noiseBiome(int var1, int var2, int var3) {
         return null;
      }

      default NoiseBiomeSource cursor() {
         return this::noiseBiome;
      }

      default Set<Holder<Biome>> biomesIn(int var1, int var2) {
         return null;
      }
   }

   private static final class NafUMRGZhv<T> {
      private final CUsQkopXAk.NKnluIUXuj<T>[] fpyejpxLAf;

      NafUMRGZhv(int var1, int var2) {
         this.fpyejpxLAf = new CUsQkopXAk.NKnluIUXuj[var1];

         for (int var3 = 0; var3 < var1; var3++) {
            this.fpyejpxLAf[var3] = new CUsQkopXAk.NKnluIUXuj<>(Math.max(16, var2));
         }
      }

      private CUsQkopXAk.NKnluIUXuj<T> mVSSAsWYkY(long var1) {
         long var3 = var1 * -7046029254386353131L;
         return this.fpyejpxLAf[(int)(var3 >>> 59) & this.fpyejpxLAf.length - 1];
      }

      T get(long var1) {
         return this.mVSSAsWYkY(var1).get(var1);
      }

      void mxsFqCPAIa(long var1, T var3) {
         this.mVSSAsWYkY(var1).mjgDdSiVDG(var1, (T)var3);
      }
   }

   private static final class NbIArfGZCJ {
      private int fCqEqHlSwn;
      private int fyCBgfSJit;
      private byte[] faNHtxOapM = new byte[0];
      private byte[] fwXukGuyrC = new byte[0];
      private int[] fkiGMiSMBj = new int[0];
      private int fQZYTAfXiW;
      private int[] fsrXprSAxA = new int[0];
      byte[] fAuxbQQCLa;

      void reset(int var1, int var2) {
         this.fAuxbQQCLa = null;
         this.fCqEqHlSwn = var1;
         this.fyCBgfSJit = var2;
         int var3 = var1 * var1 * var2;
         if (this.faNHtxOapM.length < var3) {
            this.faNHtxOapM = new byte[var3];
            this.fwXukGuyrC = new byte[var3];
            this.fkiGMiSMBj = new int[var3];
         } else {
            Arrays.fill(this.faNHtxOapM, 0, var3, (byte)0);
            Arrays.fill(this.fwXukGuyrC, 0, var3, (byte)0);
         }

         this.fQZYTAfXiW = 0;
      }

      void mwQGeaWeSG(int var1, int var2, int var3, int var4, int var5) {
         int var6 = (var2 * this.fCqEqHlSwn + var3) * this.fCqEqHlSwn + var1;
         this.faNHtxOapM[var6] = (byte)var4;
         if (var5 > 0) {
            this.fwXukGuyrC[var6] = (byte)var5;
            if (var5 > 1) {
               this.fkiGMiSMBj[this.fQZYTAfXiW++] = var6;
            }
         }
      }

      void mFAyINyyXj(int var1, int var2, int var3, int var4, int var5) {
         int var6 = (var2 * this.fCqEqHlSwn + var3) * this.fCqEqHlSwn + var1;
         this.faNHtxOapM[var6] = (byte)var4;
         if (var5 > this.fwXukGuyrC[var6]) {
            this.fwXukGuyrC[var6] = (byte)var5;
            if (var5 > 1) {
               this.fkiGMiSMBj[this.fQZYTAfXiW++] = var6;
            }
         } else if (var5 == 0) {
            this.fwXukGuyrC[var6] = 0;
         }
      }

      byte mnEWPnkiQL(int var1, int var2, int var3) {
         return this.fwXukGuyrC[(var2 * this.fCqEqHlSwn + var3) * this.fCqEqHlSwn + var1];
      }

      byte[] mOyxoDsRRJ() {
         int var1 = this.fCqEqHlSwn;
         int var2 = var1 * var1;
         int var3 = var2 * this.fyCBgfSJit;
         byte[] var4 = Arrays.copyOf(this.fwXukGuyrC, var3);
         Arrays.fill(this.fwXukGuyrC, 0, var3, (byte)0);
         this.fQZYTAfXiW = 0;
         int[] var5 = this.fsrXprSAxA.length >= var2 ? this.fsrXprSAxA : (this.fsrXprSAxA = new int[var2]);

         for (int var6 = 0; var6 < var2; var6++) {
            int var7;
            for (var7 = this.fyCBgfSJit - 1; var7 >= 0; var7--) {
               int var8 = var7 * var2 + var6;
               if (this.faNHtxOapM[var8] != 0) {
                  break;
               }

               this.fwXukGuyrC[var8] = 15;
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

            for (int var10 = var5[var11]; var10 < Math.min(this.fyCBgfSJit, Math.max(var9, var5[var11] + 1)); var10++) {
               this.fkiGMiSMBj[this.fQZYTAfXiW++] = var10 * var2 + var11;
            }
         }

         return var4;
      }

      void mzasWBUazg() {
         int var1 = this.fCqEqHlSwn;
         int var2 = var1 * var1;
         int var3 = var2 * this.fyCBgfSJit;
         byte[] var4 = this.faNHtxOapM;
         byte[] var5 = this.fwXukGuyrC;
         int[] var6 = this.fkiGMiSMBj;
         byte var7 = 0;
         int var8 = this.fQZYTAfXiW;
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

   private record NjOIhqhVHw(int[] tops, BlockState[] states) {
      static CUsQkopXAk.NjOIhqhVHw of(BlockState[] var0) {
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

         return new CUsQkopXAk.NjOIhqhVHw(var6, var3);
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

   public interface NogtcItlkF {
      Holder<Biome> at(int var1, int var2);
   }

   private static final class NznZRnVtkC {
      CUsQkopXAk.NNGhWeUGJC id;
      int columns;
      CUsQkopXAk.NjOIhqhVHw[] kept;
      CUsQkopXAk.NjOIhqhVHw[] faHkiLkJuV;

      int mraHtONLtM(int var1, int var2) {
         if (this.id == null) {
            return -1;
         }

         int var3 = (var1 - this.id.originX()) / this.id.stride();
         int var4 = (var2 - this.id.originZ()) / this.id.stride();
         return var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns ? var4 * this.columns + var3 : -1;
      }
   }
}
