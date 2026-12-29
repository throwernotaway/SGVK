package mobius.sgvulkanite.p9b923859;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.io.IOException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;
import java.util.function.Predicate;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.ClGzyzFDqt;
import mobius.seedgen.p3e22e553.CvbgvSSBvy;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.seedgen.p3e22e553.CSguGGThgt.NRdwrsPYnI;
import mobius.seedgen.p3e22e553.ClGzyzFDqt.NYweHKnPOd;
import mobius.seedgen.p3e22e553.ClGzyzFDqt.NyZRFbJxgG;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.compat.GlaNotice;
import mobius.sgvulkanite.compat.PortalLayer;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.SodiumChunks;
import mobius.sgvulkanite.compat.deeptime.DeeptimeCompat;
import mobius.sgvulkanite.compat.exoticworlds.ExoticWorldsCompat;
import mobius.sgvulkanite.compat.terraforged.TerraForgedCompat;
import mobius.sgvulkanite.config.ConfigValues;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.mixin.worldgen.WorldgenMixins;
import mobius.sgvulkanite.net.HiddenWorld;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.MultiplayerClient;
import mobius.sgvulkanite.net.RemoteBuilds;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.net.SeedCheck;
import mobius.sgvulkanite.net.ServerSeed;
import mobius.sgvulkanite.net.SharedWorldgen;
import mobius.sgvulkanite.p8d138c6b.CQVjfwLfYK;
import mobius.sgvulkanite.p8d138c6b.CQaPjPsCfs;
import mobius.sgvulkanite.p8d138c6b.CYoiRvWtEq;
import mobius.sgvulkanite.p8d138c6b.CbazvQOycl;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.p980364eb.CNBtxeUJKp;
import mobius.sgvulkanite.p980364eb.Quads;
import mobius.sgvulkanite.p9defe60e.CIGlGPfdHG;
import mobius.sgvulkanite.p9defe60e.CJQLlfAXcW;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import mobius.sgvulkanite.p9defe60e.CRGVAdpMFZ;
import mobius.sgvulkanite.p9defe60e.ChVQZCTouP;
import mobius.sgvulkanite.p9defe60e.CkSaBBfIbf;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.p9defe60e.CpXfHwNAKQ;
import mobius.sgvulkanite.p9defe60e.CtmDKEAmhZ;
import mobius.sgvulkanite.p9defe60e.CuFAnVwciQ;
import mobius.sgvulkanite.p9defe60e.CwtiXPjWMI;
import mobius.sgvulkanite.p9defe60e.CzRShCTCjI;
import mobius.sgvulkanite.pc9507663.CAbkHtDDTE;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.pd4f252d9.CEiuPcBuSN;
import mobius.sgvulkanite.pd4f252d9.CQefVwULzz;
import mobius.sgvulkanite.pd4f252d9.CaqYRvzONI;
import mobius.sgvulkanite.pd4f252d9.CgpzEpbzIA;
import mobius.sgvulkanite.pd4f252d9.ChUNTjrlxY;
import mobius.sgvulkanite.pd4f252d9.CqbaioZOlu;
import mobius.sgvulkanite.pf0b2386f.CRXqmwWauI;
import mobius.sgvulkanite.pf0b2386f.CeBZoWXXxt;
import mobius.sgvulkanite.pf0b2386f.CvzwRtBnYg;
import mobius.sgvulkanite.pf1225590.CCIkTFzDrV;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import mobius.sgvulkanite.pf1225590.CUjChIViAv;
import mobius.sgvulkanite.pf1225590.CbZqYuqlcK;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.chunk.CompiledSectionMesh;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.CopyToClipboard;
import net.minecraft.network.chat.ClickEvent.OpenUrl;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class CAAbNRWDTB implements AutoCloseable {
   private final Minecraft minecraft;
   private ClientLevel level;
   private final ExoticWorldsCompat.@Nullable Loop loop;
   private final SGVulkaniteConfig config;
   private final CAbkHtDDTE faceTiles = new CAbkHtDDTE();
   private final CNFwdzIlkO models;
   private final CvxQqsAFwj biomes = new CvxQqsAFwj();
   private final CMgnelgVHr realChunks;
   private final ChNvkHBICC beams;
   private long beamsReadAt;
   private final ChNvkHBICC.NbdUnVdkXr beamSink = this::mqoGNnhsFd;
   private int[] beamTexels = new int[64];
   private int beamCount;
   private final @Nullable RemoteBuilds serverBuilds;
   private final ExecutorService workers;
   private int threads;
   private boolean side;
   private final int minY;
   private final int maxY;
   private final ThreadLocal<CmsamUmyQE> buffers = ThreadLocal.withInitial(CmsamUmyQE::new);
   private final ThreadLocal<CNBtxeUJKp> meshers;
   private volatile @Nullable ChVQZCTouP generator;
   private final Thread setup;
   private @Nullable CvRHpTQXHG renderer;
   private volatile @Nullable CQcLIIrVsI tiles;
   private volatile boolean closed;
   private final AtomicLong buildNanos = new AtomicLong();
   private final AtomicLong generateNanos = new AtomicLong();
   private final AtomicLongArray levelBuilds = new AtomicLongArray(21);
   private final AtomicLongArray levelGenerate = new AtomicLongArray(21);
   private final AtomicLongArray levelMesh = new AtomicLongArray(21);
   private final AtomicLong builds = new AtomicLong();
   private final AtomicLong cacheHits = new AtomicLong();
   private final AtomicLong stampNanos = new AtomicLong();
   private final AtomicLong cacheReadNanos = new AtomicLong();
   private volatile @Nullable CJQLlfAXcW tileCache;
   private volatile boolean tileCacheTried;
   private final Object tileCacheLock = new Object();
   private static final boolean fXtlmdaQKX;
   private final AtomicLong renderedFrames = new AtomicLong();
   private volatile boolean genBenchRunning;
   private static final int fjESefROTg = 6;
   private static final int fnCFPKkBGf = 24;
   private static final int fIokrnBmYd = 8;
   private static final long fwsjyvwCrh = 8000000000L;
   private @Nullable CnxRTNRyLT perf;
   private static final String fNvLJHDTQS;
   private static final String fXwtmOVQUZ;
   private static final int fXaxYAvFMW;
   private static final String fKGfSfKzqK;
   private static final double fcVkoWxbSa;
   private boolean autoPlaced;
   private long autoTurnedAt;
   private long autoFlewAt;
   private static final double @Nullable [] AUTO_SHOT;
   private int autoShots;
   private long autoFlyLogged;
   private final Matrix4f lastViewProjection = new Matrix4f();
   private double lastCameraX;
   private double lastCameraY;
   private double lastCameraZ;
   private long lastMoved;
   private static final String fMUebGEWsw;
   private final long startedAt = System.nanoTime();
   private boolean autoPerfDone;
   private long quadsVersion = -1L;
   long lastFlushNanos;
   private int appliedModels = -1;
   private static final boolean fkPrJORSsM;
   private final long[] remakeCounts = new long[3];
   private static final boolean fXLBAovXpo;
   private static final double fHhnFDfMTO = 262144.0;
   private static final double fWBfdmlAqk = 200000.0;
   private static final boolean fecQYkjtjn;
   private static final double fWtDZLdWsV = 2048.0;
   private static final double fmwvKKISlE = 16.0;
   private final CUjChIViAv.NxLGxlQitU checkedLive = new CUjChIViAv.NxLGxlQitU();
   private final CUjChIViAv.NxLGxlQitU checkedRead = new CUjChIViAv.NxLGxlQitU();
   private static final long fEyyQtZYlv;
   private static final Set<String> fNSQkVpJWq;
   private final ConcurrentLinkedQueue<int[]> laidOut = new ConcurrentLinkedQueue<>();
   private @Nullable ChUNTjrlxY realStructures;
   private static final boolean fzSygAsMOQ;
   private @Nullable Thread fastPathCheck;
   private volatile @Nullable ResourceKey<Biome> playerBiome;
   private volatile long playerChunk = Long.MIN_VALUE;
   private volatile long searchedFrom = Long.MIN_VALUE;
   private long notedAt;
   private @Nullable Thread learnWatch;
   private static final long fcxmZcEviO = 5000L;
   private static final int fFVgjLYLXY = 640;
   private final List<CJQLlfAXcW> retiredCaches = new CopyOnWriteArrayList<>();
   private int bestStrideSeen;
   private static @Nullable String buildAndMods;
   private final AtomicLongArray levelNanos = new AtomicLongArray(21);
   private final AtomicLongArray levelBuilt = new AtomicLongArray(21);
   private static final SGVulkaniteConfig.@Nullable LodResolution LOD_RESOLUTION;
   private static final int fAvuhrAopA;
   private final AtomicInteger building = new AtomicInteger();
   private volatile boolean apu;
   private static final int ffOruZHtqP = 0;
   private static final int fTWkltluhg = 1;
   private static final int fUdCDYfTTK = 2;
   private static final int fzXSdbsQTE = 3;
   private static final int fUUljNPSWZ = 3;
   private final ConcurrentHashMap<Long, Integer> failedFills = new ConcurrentHashMap<>();
   private static final int fDcaZZsjpY = 0;
   private static final int fcUVjWsJFI = 1;
   private static final int fwNtvzKfkq = 2;
   private final Map<Long, CmsamUmyQE> loopSources = Collections.synchronizedMap(new LinkedHashMap<Long, CmsamUmyQE>(16, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, CmsamUmyQE> var1) {
         return this.size() > 32;
      }
   });
   public static volatile CAAbNRWDTB.@Nullable NvweAHWFRA meshCheck;
   private static final long fPKfnWovIO = 30000L;
   private final Long2LongOpenHashMap touched = new Long2LongOpenHashMap();
   private final Long2LongOpenHashMap firstTouched = new Long2LongOpenHashMap();
   private final Long2ObjectOpenHashMap<LevelChunk> touchedChunks = new Long2ObjectOpenHashMap();
   private static final long feGfMFIbpM = 1000L;
   private static final long fFSkPlgyLh = 10000L;
   private static final int fpajiUnmHm = 64;
   private long lastSave = Util.getMillis();
   private long slowSince;
   private boolean slowSaid;
   private static final long fwUgCMReLg = 60000L;
   private static final long fAhPScwduo = 5000L;
   private final LongOpenHashSet leaving = new LongOpenHashSet();
   private long leavingCheckedAt;
   private static final boolean fIsHDPavhu;
   private static final boolean fmejWpmpHs;
   private static final byte fmmiTOvMrA = 1;
   private static final byte fhNENGIczo = 2;
   private final Long2ByteOpenHashMap held = new Long2ByteOpenHashMap();
   private final Long2LongOpenHashMap heldUnloadedAt = new Long2LongOpenHashMap();
   private static final long fWBjhDuCkB = 5000L;
   private long heldChanges;
   private long heldReleased;
   private long heldCheckedAt;
   private volatile @Nullable CvzwRtBnYg importJob;
   private boolean importsOffered;
   private boolean importAnnounced;
   private final boolean exploredBefore;
   private @Nullable CuFAnVwciQ realGen;
   private static WeakReference<Object> fvqqMDlnxd;
   private static final boolean fjMJxTbBuC;
   private static final long fOVprcnGZg = 180000L;
   private final long startedMillis = System.currentTimeMillis();
   private static final long fyHpEzkbiO = 1200L;
   private static final String fpfNHJmyMM = "open.time";
   private static final long fmOaWNYtNG;
   public static final boolean PORTAL_VIEWS;
   private static final int fbIrUfDbii = 2;
   private static final long foVZnJVUzv = 10000000000L;
   private final CAAbNRWDTB.View[] views = new CAAbNRWDTB.View[2];
   private int viewsThisFrame;
   public static volatile int viewsMade;
   public static volatile long viewFrames;
   public static volatile String viewTrace;
   public static final Map<String, String> viewTraces;
   private long sideMaskAt;
   private static final double flyTlCfLpx = 1.0737418E9F;
   private double ripRadius;
   private double areaX = Double.NaN;
   private double areaZ = Double.NaN;
   private double[] areaBox;
   private long ripGrown;
   private final ByteBuffer mask = MemoryUtil.memCalloc(16384);
   private volatile boolean maskDirty = true;
   private static final boolean fsczXKaxkM;
   private boolean maskPending;
   public static volatile boolean drawing;
   public static volatile boolean paused;
   private final long[] frameTimes = new long[512];
   private int frameCount;
   private long lastFrame;
   private long quadsDrawn;
   private static final long frisBDvoHE = 750L;
   private final Long2LongOpenHashMap loadedAt = new Long2LongOpenHashMap();
   private final Long2LongOpenHashMap readySince = new Long2LongOpenHashMap();
   private int maskLoaded;
   private int maskDrawn;
   private int maskRecheck;
   public static final boolean PACK_VIEWS;
   private @Nullable CvRHpTQXHG viewDrawn;
   private int maskOriginX = Integer.MIN_VALUE;
   private int maskOriginZ = Integer.MIN_VALUE;
   private int maskSectionY = Integer.MIN_VALUE;
   private double maskCamY;
   private double maskReachY;
   private double frameMillis;
   private final int[] goneSums = new int[16641];
   private boolean goneSumsStale = true;
   private final byte[] walkMask = new byte[16384];
   private final int[] walkSums = new int[16641];
   private boolean walkSumsStale = true;
   private int walkOriginX = Integer.MIN_VALUE;
   private int walkOriginZ = Integer.MIN_VALUE;
   private long maskHash;
   private int maskQuarterX = Integer.MIN_VALUE;
   private int maskQuarterZ = Integer.MIN_VALUE;
   private static final double fjBXPZVPEC = 32.0;
   private LongOpenHashSet drawnBefore = new LongOpenHashSet();
   private final LongArrayList goneNow = new LongArrayList();
   private LongOpenHashSet drawnNow = new LongOpenHashSet();
   private final Long2LongOpenHashMap handedOver = new Long2LongOpenHashMap();
   private final LongOpenHashSet animating = new LongOpenHashSet();
   private long maskWrites;
   private static final long frYmIOWsVw;
   private final Long2IntOpenHashMap auditBefore = new Long2IntOpenHashMap();
   private int auditTick;
   private int whyLogged;
   private int stackLogged;
   private @Nullable LongOpenHashSet drawnForFaces;
   private static final int[][] fWbnWLqQrh;
   public long edgeMeshes;
   public long completeDrops;
   private @Nullable LongSet completeBefore;
   private static final boolean fJfrCDPbQw;
   private double radiusShown;
   private double fullDetailBlocks;
   private double drawMs;

   long[][] levelCounters() {
      long[][] var1 = new long[3][21];

      for (int var2 = 0; var2 <= 20; var2++) {
         var1[0][var2] = this.levelBuilds.get(var2);
         var1[1][var2] = this.levelGenerate.get(var2);
         var1[2][var2] = this.levelMesh.get(var2);
      }

      return var1;
   }

   public String jobTimes() {
      CJQLlfAXcW var1 = this.tileCache;
      return String.format(
            Locale.ROOT,
            "stamps %d ms, cache reads %d ms, builds %d ms (%d builds, %d cache hits)",
            this.stampNanos.get() / 1000000L,
            this.cacheReadNanos.get() / 1000000L,
            this.buildNanos.get() / 1000000L,
            this.builds.get(),
            this.cacheHits.get()
         )
         + (
            var1 == null
               ? ""
               : " misses: " + var1.fIVWqReWst[0] + " not there, " + var1.fIVWqReWst[1] + " other explored chunks, " + var1.fIVWqReWst[2] + " other"
         );
   }

   private CAAbNRWDTB(Minecraft var1, ClientLevel var2, SGVulkaniteConfig var3, boolean var4) {
      this.side = var4;
      this.minecraft = var1;
      this.level = var2;
      this.config = var3;
      this.models = new CNFwdzIlkO(var1, this.faceTiles);
      this.models.blockEntities().captureAll(var1);
      this.meshers = ThreadLocal.withInitial(
         () -> new CNBtxeUJKp(this.models, this.renderer != null && this.renderer.packedOpaque(), this.config.detailPixels, this.biomes)
      );
      this.realChunks = new CMgnelgVHr(
         var3.maxRealChunks,
         var3.saveExplored ? exploredFolder(var1, var2) : null,
         this.models,
         this.biomes,
         var2.registryAccess().lookupOrThrow(Registries.BIOME)
      );
      this.realChunks.visitedOnly(var3.visitedOnly);
      this.beams = new ChNvkHBICC(var3.saveExplored ? exploredFolder(var1, var2) : null);
      this.serverBuilds = Replay.local(var1) == null && !Replay.active(var1)
         ? new RemoteBuilds(this.realChunks, var2.dimension().identifier().toString(), var3.saveExplored ? exploredFolder(var1, var2) : null)
         : null;
      if (!var4) {
         SeedCheck.reset();
      }

      this.exploredBefore = this.realChunks.savedRegions() > 0;
      this.minY = var2.getMinY();
      this.maxY = var2.getMinY() + var2.getHeight();
      this.apu = CYoiRvWtEq.meqsTApboU();
      CkSaBBfIbf.fIsXmhECEi = this.apu;
      int var5 = var3.threads <= 0 && this.apu ? Math.max(2, Runtime.getRuntime().availableProcessors() / 4) : var3.workerThreads();
      this.threads = var4 ? Math.max(2, var5 / 2) : var5;
      AtomicInteger var6 = new AtomicInteger();
      IntegratedServer var7 = Replay.local(var1);
      ServerLevel var8 = var7 == null ? null : var7.getLevel(var2.dimension());
      this.loop = ExoticWorldsCompat.loop(var2, var8);
      ThreadFactory var9 = var2x -> {
         int var3x = var6.incrementAndGet();
         Thread var4x = new Thread(ExoticWorldsCompat.bind(var8, () -> {
            FrameGate.number(var3x);
            var2x.run();
         }), "SGVulkanite worker #" + var3x);
         var4x.setDaemon(true);
         var4x.setPriority(2);
         return var4x;
      };
      int var10 = Math.min(this.threads, Math.max(2, this.threads / 4));
      this.workers = new ThreadPoolExecutor(var10, var10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>(), var9);
      int var11 = TerraForgedCompat.worldReady(var8);
      int var12 = DeeptimeCompat.worldReady(var8);
      if (!var4) {
         CPxCaHxYRh.mzxtKpqUoP(var12 >= 0 || var11 >= 0, var11 >= 0 ? var11 : CPxCaHxYRh.foPtRrITXc, var12 >= 0 ? var12 : CPxCaHxYRh.foPtRrITXc);
      }

      this.realGen = var4 ? null : this.makeRealGen(var8);
      this.setup = new Thread(ExoticWorldsCompat.bind(var8, this::mOMguBOzVz), "SGVulkanite generator setup");
      this.setup.setDaemon(true);
      this.setup.start();
   }

   private static @Nullable Path exploredFolder(Minecraft var0, ClientLevel var1) {
      Identifier var2 = var1.dimension().identifier();
      Path var3;
      if (Replay.active(var0)) {
         var3 = Replay.folder(var0);
         if (var3 == null) {
            return null;
         }
      } else if (Replay.local(var0) != null) {
         var3 = Replay.local(var0).getWorldPath(LevelResource.ROOT);
         var3 = Migration.folder(var3);
      } else {
         var3 = MultiplayerClient.serverFolder(var0);
         if (var3 == null) {
            return null;
         }
      }

      return var3.resolve(var2.getNamespace()).resolve(var2.getPath());
   }

   public static CAAbNRWDTB create(Minecraft var0, ClientLevel var1, SGVulkaniteConfig var2) {
      SGVulkanite.LOGGER.info("SGVK D0115 {} {} {}", new Object[]{var1.dimension().identifier(), var2.workerThreads(), var2.distanceChunks});
      return new CAAbNRWDTB(var0, var1, var2, false);
   }

   public static CAAbNRWDTB createSide(Minecraft var0, ClientLevel var1, SGVulkaniteConfig var2) {
      SGVulkanite.LOGGER.info("SGVK D0116 {}", var1.dimension().identifier());
      return new CAAbNRWDTB(var0, var1, var2, true);
   }

   public boolean side() {
      return this.side;
   }

   private @Nullable CuFAnVwciQ makeRealGen(@Nullable ServerLevel var1) {
      return (this.config.realGeneration || CuFAnVwciQ.ON) && var1 != null && !CuFAnVwciQ.OFF
         ? new CuFAnVwciQ(var1, this.realChunks, this.config.realGenerationChunks, () -> {
            CQcLIIrVsI var1x = this.tiles;
            return var1x == null || var1x.mckTSTUxEa();
         })
         : null;
   }

   private void mufshMyWEA() {
      if (this.workers instanceof ThreadPoolExecutor var1 && !this.closed && !this.setup.isAlive()) {
         if (this.threads >= var1.getMaximumPoolSize()) {
            var1.setMaximumPoolSize(this.threads);
            var1.setCorePoolSize(this.threads);
         } else {
            var1.setCorePoolSize(this.threads);
            var1.setMaximumPoolSize(this.threads);
         }
      }
   }

   public void rebind(ClientLevel var1) {
      if (var1 != this.level && var1.dimension() == this.level.dimension()) {
         this.level = var1;
         this.loadedAt.clear();
         this.readySince.clear();
         this.maskDirty = true;
      }
   }

   public void promote() {
      if (this.side) {
         this.side = false;
         SeedCheck.reset();
         IntegratedServer var1 = Replay.local(this.minecraft);
         ServerLevel var2 = var1 == null ? null : var1.getLevel(this.level.dimension());
         int var3 = TerraForgedCompat.worldReady(var2);
         int var4 = DeeptimeCompat.worldReady(var2);
         CPxCaHxYRh.mzxtKpqUoP(var4 >= 0 || var3 >= 0, var3 >= 0 ? var3 : CPxCaHxYRh.foPtRrITXc, var4 >= 0 ? var4 : CPxCaHxYRh.foPtRrITXc);
         this.threads = this.config.threads <= 0 && this.apu ? Math.max(2, Runtime.getRuntime().availableProcessors() / 4) : this.config.workerThreads();
         this.mufshMyWEA();
         this.realGen = this.makeRealGen(var2);
         if (this.realGen != null && !this.setup.isAlive()) {
            this.realGen.start();
         }

         CAAbNRWDTB.View var5 = this.views[0];
         this.views[0] = null;
         if (var5 != null && var5.tiles != null) {
            this.tiles = var5.tiles;
            this.renderer = var5.ftexMikCKy;
         } else {
            this.renderer = null;
         }

         this.maskDirty = true;
         SGVulkanite.LOGGER.info("SGVK D0117 {}", this.level.dimension().identifier());
      }
   }

   public void demote() {
      if (!this.side) {
         this.side = true;
         if (this.realGen != null) {
            this.realGen.mBcJOfMFFN();
            this.realGen = null;
         }

         this.threads = Math.max(2, this.threads / 2);
         this.mufshMyWEA();

         for (int var1 = 0; var1 < 2; var1++) {
            if (this.views[var1] != null) {
               this.muiiiiXmTh(this.views[var1]);
               this.views[var1] = null;
            }
         }

         if (this.renderer != null && this.tiles != null) {
            CAAbNRWDTB.View var2 = new CAAbNRWDTB.View();
            var2.ftexMikCKy = this.renderer;
            var2.tiles = this.tiles;
            var2.fLScyjavXr = System.nanoTime();
            this.views[0] = var2;
         } else if (this.renderer != null) {
            RenderSystem.queueFencedTask(this.renderer::close);
            this.renderer = null;
         }

         this.tiles = null;
         this.maskDirty = true;
         SGVulkanite.LOGGER.info("SGVK D0118 {}", this.level.dimension().identifier());
      }
   }

   public ClientLevel level() {
      return this.level;
   }

   public String foliageDensity(int var1, int var2, int var3, int var4, String var5) {
      return this.generator() instanceof CtmDKEAmhZ var6 ? var6.foliageDensity(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.treeDensity(var1, var2, var3, var4) : "not seedgen";
   }

   public Map<Long, String> trunks(int var1, int var2, int var3, String var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.trunks(var1, var2, var3, var4) : Map.of();
   }

   public Map<Long, String> trunks(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.trunks(var1, var2, var3) : Map.of();
   }

   public long exactHash(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.exactHash(var1, var2, var3) : 0L;
   }

   public String shapeCount(int var1, int var2, int var3, String var4, int var5) {
      return this.generator() instanceof CtmDKEAmhZ var6 ? var6.shapeCount(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public int partialTiles() {
      return this.tiles == null ? 0 : this.tiles.mQnzsJhxap();
   }

   public long cacheHits() {
      return this.cacheHits.get();
   }

   public int fadingTiles() {
      return this.tiles == null ? 0 : this.tiles.mWqujZviTe();
   }

   public String groundDiff(int var1, int var2, int var3, int[] var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.groundDiff(var1, var2, var3, var4) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3, int var4, String var5) {
      return this.generator() instanceof CtmDKEAmhZ var6 ? var6.treeDensity(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.treeDensity(var1, var2, var3) : "not seedgen";
   }

   public String iceAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.iceAudit(var1, var2, var3) : "not seedgen";
   }

   public String[] biomeGrid(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.biomeGrid(var1, var2, var3) : new String[0];
   }

   public String trunkAudit(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.trunkAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String spikeAudit(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.spikeAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String columnProbe(int var1, int var2) {
      return this.generator() instanceof CtmDKEAmhZ var3 ? var3.columnProbe(var1, var2) : "not seedgen";
   }

   public int groundProbe(int var1, int var2) {
      return this.generator() instanceof CtmDKEAmhZ var3 ? var3.groundProbe(var1, var2) : Integer.MIN_VALUE;
   }

   public String leafAudit(int var1, int var2, int var3, String var4) {
      return this.generator() instanceof CtmDKEAmhZ var5 ? var5.leafAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String startGenBench(int var1, int var2, Consumer<String> var3) {
      if (this.genBenchRunning) {
         return "SGVulkanite: Genbench is already running";
      } else if (this.generator instanceof CtmDKEAmhZ var4 && var4.gpuReady()) {
         this.genBenchRunning = true;
         Thread var6 = new Thread(() -> {
            try {
               this.mZgmXXEXMb(var4, var1, var2, var3);
            } catch (Exception var9) {
               SGVulkanite.LOGGER.warn("genbench failed", var9);
               var3.accept("SGVulkanite: Genbench failed, see latest.log");
            } finally {
               this.genBenchRunning = false;
            }
         }, "SGVulkanite genbench");
         var6.setDaemon(true);
         var6.start();
         return "SGVulkanite: Genbench is running, stand still for up to a minute. The result goes to chat and latest.log.";
      } else {
         return "SGVulkanite: Genbench needs GPU generation set to On.";
      }
   }

   public boolean genBenchRunning() {
      return this.genBenchRunning;
   }

   private void mZgmXXEXMb(CtmDKEAmhZ var1, int var2, int var3, Consumer<String> var4) throws Exception {
      long[][] var5 = new long[2][3456];

      for (int var6 = 0; var6 < 2; var6++) {
         int var7 = 0;

         for (int var8 = 0; var8 < 6; var8++) {
            int var9 = CuwVFBfMMU.widthBlocks(var8);
            int var10 = Math.floorDiv(var2, var9) + (var6 == 0 ? -32 : 8);
            int var11 = Math.floorDiv(var3, var9) - 12;

            for (int var12 = 0; var12 < 24; var12++) {
               for (int var13 = 0; var13 < 24; var13++) {
                  var5[var6][var7++] = CuwVFBfMMU.mREJRjUjvl(var8, (var10 + var12) * var9, (var11 + var13) * var9);
               }
            }
         }

         Random var36 = new Random(var6);

         for (int var37 = var5[var6].length - 1; var37 > 0; var37--) {
            int var39 = var36.nextInt(var37 + 1);
            long var40 = var5[var6][var37];
            var5[var6][var37] = var5[var6][var39];
            var5[var6][var39] = var40;
         }
      }

      int var34 = this.config.workerThreads();
      Thread.sleep(1000L);
      long var35 = this.renderedFrames.get();
      long var38 = System.nanoTime();
      Thread.sleep(3000L);
      double var41 = (this.renderedFrames.get() - var35) / ((System.nanoTime() - var38) / 1.0E9);
      StringBuilder var42 = new StringBuilder(
         String.format(Locale.ROOT, "genbench: up to %d tiles or %d s a run (levels 0-%d), %d threads, %.0f fps before", var5[0].length, 8L, 5, var34, var41)
      );
      double[][] var14 = new double[2][3];
      boolean[] var15 = new boolean[]{false, true, false, true};
      int[] var16 = new int[]{0, 1, 1, 0};

      for (int var17 = 0; var17 < 4; var17++) {
         boolean var18 = var15[var17];
         long[] var19 = var5[var16[var17]];
         long var20 = this.renderedFrames.get();
         long var22 = var1.gpuWaitNanos();
         long var24 = System.nanoTime();
         int var26 = this.mYaZEGyCVZ(var1, var19, var34, var18, var24 + 8000000000L);
         double var27 = (System.nanoTime() - var24) / 1.0E9;
         double var29 = (this.renderedFrames.get() - var20) / var27;
         double var31 = (var1.gpuWaitNanos() - var22) / 1000000.0 / Math.max(1, var26);
         String var33 = String.format(
            Locale.ROOT,
            "genbench %s set %d: %d tiles in %.1f s, %.0f tiles/s, %.1f ms/tile/thread%s, %.0f fps",
            var18 ? "gpu" : "cpu",
            var16[var17] + 1,
            var26,
            var27,
            var26 / var27,
            var27 * 1000.0 * var34 / Math.max(1, var26),
            var18 ? String.format(Locale.ROOT, " (waited on the gpu %.2f ms/tile)", var31) : "",
            var29
         );
         SGVulkanite.LOGGER.info(var33);
         var14[var18 ? 1 : 0][0] = var14[var18 ? 1 : 0][0] + var26;
         var14[var18 ? 1 : 0][1] = var14[var18 ? 1 : 0][1] + var27;
         var14[var18 ? 1 : 0][2] = var14[var18 ? 1 : 0][2] + var29 * var27;
         Thread.sleep(1000L);
      }

      for (int var43 = 0; var43 < 2; var43++) {
         var42.append(
            String.format(
               Locale.ROOT,
               " | %s: %.0f tiles/s, %.0f fps",
               var43 == 1 ? "gpu heights" : "cpu only",
               var14[var43][0] / var14[var43][1],
               var14[var43][2] / var14[var43][1]
            )
         );
      }

      SGVulkanite.LOGGER.info(var42.toString());
      var4.accept("SGVulkanite " + var42);
   }

   private int mYaZEGyCVZ(CtmDKEAmhZ var1, long[] var2, int var3, boolean var4, long var5) throws Exception {
      int var7 = var1.queueDepth(var3);
      if (var4) {
         for (int var8 = 0; var8 < Math.min(var7, var2.length); var8++) {
            var1.prefetch(var2[var8]);
         }
      }

      AtomicInteger var24 = new AtomicInteger();
      AtomicInteger var9 = new AtomicInteger();
      ExecutorService var10 = Executors.newFixedThreadPool(var3);

      try {
         ArrayList var11 = new ArrayList();

         for (int var12 = 0; var12 < var3; var12++) {
            var11.add(var10.submit(() -> {
               for (int var9x = var24.getAndIncrement(); var9x < var2.length && !this.closed && System.nanoTime() < var5; var9x = var24.getAndIncrement()) {
                  if (var4 && var9x + var7 < var2.length) {
                     var1.prefetch(var2[var9x + var7]);
                  }

                  CmsamUmyQE var10x = this.buffers.get();
                  var10x.mNczZFpMVv(var2[var9x], this.minY, this.maxY);
                  this.realChunks.fill(var10x);
                  var10x.edges = this.realChunks::runsInto;
                  if (!var10x.mabHGKoCOU()) {
                     var1.generate(var10x, this.models, this.biomes);
                  }

                  var1.forget(var2[var9x]);
                  var10x.finish();
                  var10x.mGsxfEKdKp(Math.min(var10x.frSateMnxE, 16), this.models, true);
                  this.meshers.get().mesh(var2[var9x], var10x);
                  var9.incrementAndGet();
               }
            }));
         }

         for (Future var13 : var11) {
            var13.get();
         }
      } finally {
         var10.shutdown();

         for (long var20 : var2) {
            var1.forget(var20);
         }
      }

      return var9.get();
   }

   public CmsamUmyQE[] generateTiles(long[] var1, int var2) throws Exception {
      ChVQZCTouP var3 = this.generator();
      CmsamUmyQE[] var4 = new CmsamUmyQE[var1.length];
      ExecutorService var5 = Executors.newFixedThreadPool(var2);
      AtomicInteger var6 = new AtomicInteger();

      try {
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var2; var8++) {
            var7.add(var5.submit(() -> {
               for (int var5x = var6.getAndIncrement(); var5x < var1.length && !this.closed; var5x = var6.getAndIncrement()) {
                  if (var5x + 4 < var1.length) {
                     var3.prefetch(var1[var5x + 4]);
                  }

                  CmsamUmyQE var6x = this.buffers.get();
                  var6x.mNczZFpMVv(var1[var5x], this.minY, this.maxY);
                  this.realChunks.fill(var6x);
                  var6x.edges = this.realChunks::runsInto;
                  if (!var6x.mabHGKoCOU()) {
                     for (int var7x = 0; var7x < 2000 && !var3.ready(var6x); var7x++) {
                        var3.prefetch(var1[var5x]);
                        Thread.sleep(5L);
                     }

                     var3.generate(var6x, this.models, this.biomes);
                  }

                  var3.forget(var1[var5x]);
                  var6x.finish();
                  CmsamUmyQE var8x = new CmsamUmyQE();
                  var8x.myyBIMiQMA(var6x);
                  var4[var5x] = var8x;
               }

               return null;
            }));
         }

         for (Future var9 : var7) {
            var9.get();
         }
      } finally {
         var5.shutdown();
      }

      return var4;
   }

   public String tileDifference(CmsamUmyQE var1, CmsamUmyQE var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      int var5 = 0;

      for (int var6 = 0; var6 < 1024; var6++) {
         String var7 = this.mXaEADgXWF(var1, var6);
         String var8 = this.mXaEADgXWF(var2, var6);
         if (!var7.equals(var8) && var5++ < var3) {
            int var9 = var1.fHkdkoLqPE + var6 % 32 * var1.frSateMnxE;
            int var10 = var1.frKRHudmzb + var6 / 32 * var1.frSateMnxE;
            var4.append("\n  column ").append(var9).append(' ').append(var10).append(":\n    first  ").append(var7).append("\n    second ").append(var8);
         }
      }

      return var5 == 0 ? "" : var5 + " columns differ" + var4;
   }

   public int[] columnsWith(CmsamUmyQE var1, Predicate<BlockState> var2) {
      byte var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < 1024; var5++) {
         boolean var6 = false;
         int var7 = var1.muodlpdBlO(var5);

         for (int var8 = var1.mISYuSMBNI(var5); var7 < var8; var7++) {
            BlockState var9 = this.models.stateOf(var1.mkIMZiVylj(var7));
            if (var9 != null && var2.test(var9)) {
               var6 = true;
               var4 += var1.top(var7) - var1.mGABhJVvYP(var7);
            }
         }

         var3 += var6 ? 1 : 0;
      }

      return new int[]{var3, var4};
   }

   public BlockState stateOf(CmsamUmyQE var1, int var2) {
      return this.models.stateOf(var1.mkIMZiVylj(var2));
   }

   public Holder<Biome> spanBiome(CmsamUmyQE var1, int var2) {
      return this.biomes.holderOf(var1.mnjdsSmVKZ(var2));
   }

   private String mXaEADgXWF(CmsamUmyQE var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = var1.muodlpdBlO(var2);

      for (int var5 = var1.mISYuSMBNI(var2); var4 < var5; var4++) {
         BlockState var6 = this.models.stateOf(var1.mkIMZiVylj(var4));
         Holder var7 = this.biomes.holderOf(var1.mnjdsSmVKZ(var4));
         var3.append(var1.mGABhJVvYP(var4))
            .append("..")
            .append(var1.top(var4))
            .append(' ')
            .append(var6 == null ? "air" : var6.getBlock().getDescriptionId().replace("block.minecraft.", ""))
            .append(" (")
            .append(var7 == null ? "?" : var7.getRegisteredName().replace("minecraft:", ""))
            .append(") ");
      }

      return var3.toString();
   }

   public String benchTiles(long[] var1, int var2) throws Exception {
      this.generator();

      for (long var6 : var1) {
         this.mAzTiPTGOc(var6);
      }

      Thread.sleep(Integer.getInteger("sgvulkanite.benchgpuwait", 2000).intValue());
      CNBtxeUJKp.NGTdjjJhPb[] var32 = new CNBtxeUJKp.NGTdjjJhPb[var1.length];
      ExecutorService var33 = Executors.newFixedThreadPool(var2);
      long var34 = System.nanoTime();
      ArrayList var7 = new ArrayList();
      long[] var8 = new long[21];
      int[] var9 = new int[21];
      int var10 = Integer.getInteger("sgvulkanite.benchspread", -1);
      if (var10 >= 0) {
         ArrayList var11 = new ArrayList();

         for (int var12 = 0; var12 < var1.length; var12++) {
            var11.add(var12);
         }

         HashSet var38 = new HashSet();

         for (int var13 = 0; var13 < var2; var13++) {
            var7.add(
               var33.submit(
                  () -> {
                     while (true) {
                        int var8x = -1;
                        synchronized (var11) {
                           if (var11.isEmpty()) {
                              return;
                           }

                           for (int var10x = 0; var10x < var11.size() && var8x < 0; var10x++) {
                              int var11x = (Integer)var11.get(var10x);
                              boolean var12x = false;
                              if (CuwVFBfMMU.miQpAOWzgo(var1[var11x]) == 0) {
                                 for (int var14 : var38) {
                                    if (CuwVFBfMMU.miQpAOWzgo(var1[var14]) == 0
                                       && Math.abs(CuwVFBfMMU.x(var1[var14]) - CuwVFBfMMU.x(var1[var11x])) <= var10
                                       && Math.abs(CuwVFBfMMU.z(var1[var14]) - CuwVFBfMMU.z(var1[var11x])) <= var10) {
                                       var12x = true;
                                       break;
                                    }
                                 }
                              }

                              if (!var12x) {
                                 var8x = var10x;
                              }
                           }

                           var8x = (Integer)var11.remove(Math.max(0, var8x));
                           var38.add(var8x);
                        }

                        long var9x = System.nanoTime();
                        var32[var8x] = this.buildTile(var1[var8x]);
                        synchronized (var8) {
                           var8[CuwVFBfMMU.miQpAOWzgo(var1[var8x])] += System.nanoTime() - var9x;
                           var9[CuwVFBfMMU.miQpAOWzgo(var1[var8x])]++;
                        }

                        synchronized (var11) {
                           var38.remove(var8x);
                        }
                     }
                  }
               )
            );
         }
      }

      for (int var35 = 0; var10 < 0 && var35 < var1.length; var35++) {
         int var39 = var35;
         var7.add(var33.submit(() -> {
            long var6x = System.nanoTime();
            var32[var39] = this.buildTile(var1[var39]);
            synchronized (var8) {
               var8[CuwVFBfMMU.miQpAOWzgo(var1[var39])] += System.nanoTime() - var6x;
               var9[CuwVFBfMMU.miQpAOWzgo(var1[var39])]++;
            }
         }));
      }

      for (Future var40 : var7) {
         var40.get();
      }

      long var37 = System.nanoTime() - var34;
      var33.shutdown();
      long var41 = 0L;
      int var15 = 0;
      boolean var16 = this.renderer != null && this.renderer.packedOpaque();

      for (int var17 = 0; var17 < var1.length; var17++) {
         CNBtxeUJKp.NGTdjjJhPb var18 = var32[var17];
         long var19 = var1[var17];
         if (var18 != null) {
            int var21 = Arrays.stream(var18.faceCounts()).sum();
            int[] var22 = var16
               ? Quads.expand(
                  Arrays.copyOf(var18.opaque(), var21 * 2),
                  CuwVFBfMMU.mawNzrERSG(var19),
                  CuwVFBfMMU.mOVzPgZQHi(var19),
                  CuwVFBfMMU.miQpAOWzgo(var19),
                  var18.packY()
               )
               : Arrays.copyOf(var18.opaque(), var21 * 4);

            for (int[] var26 : new int[][]{var22, var18.translucent()}) {
               for (byte var27 = 0; var27 + 3 < var26.length; var27 += 4) {
                  BlockState var28 = this.models.stateOf(var26[var27 + 3] & 16383);
                  Holder var29 = this.biomes.holderOf(var26[var27 + 3] >>> 16 & 0xFF);
                  long var30 = var26[var27];
                  var30 = var30 * 31L + var26[var27 + 1];
                  var30 = var30 * 31L + var26[var27 + 2];
                  var30 = var30 * 31L + (var26[var27 + 3] & -16744448);
                  var30 = var30 * 31L + String.valueOf(var28).hashCode();
                  var30 = var30 * 31L + (var29 == null ? 0 : var29.getRegisteredName().hashCode());
                  var30 *= -7046029254386353131L;
                  var41 += var30 ^ var30 >>> 29;
                  var15++;
               }
            }

            var41 += (var19 * 31L + var18.minY()) * 7919L + var18.maxY();
         }
      }

      StringBuilder var42 = new StringBuilder();

      for (int var43 = 0; var43 < var9.length; var43++) {
         if (var9[var43] > 0) {
            var42.append(String.format(Locale.ROOT, " L%d %.1f", var43, var8[var43] / 1000000.0 / var9[var43]));
         }
      }

      return String.format(
         Locale.ROOT,
         "%d tiles on %d threads, %.0f tiles/s (%.2f ms/tile/thread), %,d quads, hash %016x, ms a tile by level%s",
         var1.length,
         var2,
         var1.length / (var37 / 1.0E9),
         var37 / 1000000.0 * var2 / var1.length,
         var15,
         var41,
         var42
      );
   }

   public int drawnTopAt(int var1, int var2) {
      CQcLIIrVsI var3 = this.tiles;
      return var3 == null ? Integer.MIN_VALUE : var3.mDsbTlVcyi(var1, var2);
   }

   public String quadsAt(int var1, int var2, int var3) {
      return this.quadsAt(0, var1, var2, var3);
   }

   public String quadsAt(int var1, int var2, int var3, int var4) {
      long var5 = CuwVFBfMMU.mREJRjUjvl(var1, var2, var4);
      CNBtxeUJKp.NGTdjjJhPb var7 = this.buildTile(var5);
      if (var7 == null) {
         return "none";
      }

      boolean var8 = this.renderer != null && this.renderer.packedOpaque();
      int var9 = Arrays.stream(var7.faceCounts()).sum();
      int[] var10 = var8
         ? Quads.expand(Arrays.copyOf(var7.opaque(), var9 * 2), CuwVFBfMMU.mawNzrERSG(var5), CuwVFBfMMU.mOVzPgZQHi(var5), var1, var7.packY())
         : var7.opaque();
      String[] var11 = new String[]{"down", "up", "north", "south", "west", "east"};
      StringBuilder var12 = new StringBuilder();

      for (byte var13 = 0; var13 + 3 < Math.min(var10.length, var9 * 4); var13 += 4) {
         int var14 = var10[var13];
         int var15 = var10[var13 + 1];
         int var16 = (var10[var13 + 2] & 16383) - 4096;
         int var17 = var10[var13 + 2] >>> 14 & 7;
         int var18 = (var10[var13 + 2] >>> 17 & 31) + 1;
         int var19 = (var10[var13 + 2] >>> 22 & 31) + 1;
         int var20 = 1 << var1;
         int var21 = var17 != 4 && var17 != 5 ? var14 + var18 * var20 : var14 + var20;
         int var22 = var17 < 2 ? var15 + var19 * var20 : (var17 < 4 ? var15 + var20 : var15 + var18 * var20);
         int var23 = var17 < 2 ? var16 - 1 : var16;
         int var24 = var17 < 2 ? var16 + 1 : var16 + var19;
         if (var2 >= var14 - 1 && var2 < var21 + 1 && var4 >= var15 - 1 && var4 < var22 + 1 && var3 >= var23 - 1 && var3 < var24 + 1) {
            BlockState var25 = this.models.stateOf(var10[var13 + 3] & 16383);
            var12.append(var11[var17])
               .append(" @")
               .append(var14)
               .append(',')
               .append(var16)
               .append(',')
               .append(var15)
               .append(' ')
               .append(var18)
               .append('x')
               .append(var19)
               .append(' ')
               .append(var25 == null ? "?" : var25.getBlock().getDescriptionId().replace("block.minecraft.", ""))
               .append(" light ")
               .append(Integer.toHexString(var10[var13 + 3] >>> 24 & 0xFF))
               .append(" | ");
         }
      }

      return var12.toString();
   }

   public String grassProbe(int var1, int var2, int var3) {
      CNBtxeUJKp.NGTdjjJhPb var4 = this.buildTile(CuwVFBfMMU.mREJRjUjvl(var1, var2, var3));
      if (var4 == null) {
         return "none";
      }

      int var5 = this.models.idFor(Blocks.SHORT_GRASS.defaultBlockState());
      int[] var6 = new int[6];
      int[] var7 = var4.opaque();
      boolean var8 = this.renderer != null && this.renderer.packedOpaque();
      int var9 = var8 ? 2 : 4;
      int var10 = Arrays.stream(var4.faceCounts()).sum() * var9;

      for (int var11 = 0; var11 + var9 - 1 < var10; var11 += var9) {
         int var12 = var8 ? var7[var11 + 1] >>> 18 : var7[var11 + 3] & 16383;
         int var13 = var8 ? var7[var11] >>> 21 & 7 : var7[var11 + 2] >>> 14 & 7;
         if (var12 == var5) {
            var6[var13]++;
         }
      }

      return "level " + var1 + " grass faces D U N S W E " + Arrays.toString(var6) + " of " + var10 / var9;
   }

   public String foliageCover(ResourceKey<Biome> var1) {
      Reference var2 = this.level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(var1);
      NyZRFbJxgG var3 = CygqBurAyQ.foliageFor(var2);
      int var4 = 0;
      TreeMap var5 = new TreeMap();

      for (int var6 = 0; var3 != null && var6 < 1000; var6++) {
         BlockState[] var7 = ClGzyzFDqt.masZbgTIqB(12345L, var6 * 7, 70, var6 * 13, Blocks.GRASS_BLOCK.defaultBlockState(), var3);
         if (var7 != null) {
            var4++;
            var5.merge(var7[0].getBlock().toString(), 1, Integer::sum);
         }
      }

      StringBuilder var12 = new StringBuilder();

      for (int var13 = 0; var3 != null && var13 < var3.kinds().length; var13++) {
         NYweHKnPOd var8 = var3.kinds()[var13];

         String var9;
         try {
            var9 = String.valueOf(var8.provider().getState(null, RandomSource.create(var13), new BlockPos(var13, 70, var13)));
         } catch (Throwable var11) {
            var9 = var11.toString();
         }

         var12.append(" [")
            .append(var8.provider().getClass().getSimpleName())
            .append(" share ")
            .append(String.format(Locale.ROOT, "%.3f", var8.share()))
            .append(" -> ")
            .append(var9.length() > 120 ? var9.substring(0, 120) : var9)
            .append(']');
      }

      return var12
         + " | "
         + var1.identifier()
         + " covered "
         + CygqBurAyQ.covers(var2)
         + " foliage "
         + (var3 == null ? "null" : var3.kinds().length + " kinds, " + var3.perColumn() + " per column")
         + " direct hits "
         + var4
         + " "
         + var5;
   }

   public String plantAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.plantAudit(var1, var2, var3) : "not seedgen";
   }

   private void mXQXhXEbuz() {
      if (fNvLJHDTQS != null || fXwtmOVQUZ != null || fKGfSfKzqK != null || AUTO_SHOT != null || fXaxYAvFMW != 0) {
         LocalPlayer var1 = this.minecraft.player;
         if (var1 != null) {
            double var2 = (System.nanoTime() - this.startedAt) / 1.0E9;
            if (fNvLJHDTQS != null && !this.autoPlaced) {
               this.autoPlaced = true;
               String[] var4 = fNvLJHDTQS.split(",");
               var1.getAbilities().flying = true;
               var1.setPos(Double.parseDouble(var4[0]), Double.parseDouble(var4[1]), Double.parseDouble(var4[2]));
               if (var4.length > 3) {
                  var1.setXRot(Float.parseFloat(var4[3]));
                  var1.xRotO = var1.getXRot();
               }
            }

            if (fXwtmOVQUZ != null) {
               String[] var11 = fXwtmOVQUZ.split(":");
               long var5 = System.nanoTime();
               if (var2 >= (var11.length > 1 ? Double.parseDouble(var11[1]) : 0.0) && this.autoTurnedAt != 0L) {
                  float var7 = var1.getYRot() + (float)(Double.parseDouble(var11[0]) * (var5 - this.autoTurnedAt) / 1.0E9);
                  var1.setYRot(var7);
                  var1.yRotO = var7;
               }

               this.autoTurnedAt = var5;
            }

            if (fKGfSfKzqK != null) {
               String[] var12 = fKGfSfKzqK.split(":");
               long var13 = System.nanoTime();
               if (var2 >= (var12.length > 1 ? Double.parseDouble(var12[1]) : 0.0) && this.autoFlewAt != 0L) {
                  double var14 = Double.parseDouble(var12[0]) * (var13 - this.autoFlewAt) / 1.0E9;
                  double var9 = Math.toRadians(var1.getYRot());
                  var1.setPos(var1.getX() - Math.sin(var9) * var14, var1.getY(), var1.getZ() + Math.cos(var9) * var14);
                  if (fcVkoWxbSa != 0.0) {
                     SGVulkanite.testZoom = (float)(1.0 + fcVkoWxbSa * Math.sin(var2 * Math.PI));
                  }

                  if ((long)var2 != this.autoFlyLogged) {
                     this.autoFlyLogged = (long)var2;
                     SGVulkanite.LOGGER
                        .info(
                           "SGVK D0119 {} {} {} {} {} {}",
                           new Object[]{
                              (int)var1.getX(), (int)var1.getY(), (int)var1.getZ(), (int)var1.getYRot(), var1.getAbilities().flying, var1.isCreative()
                           }
                        );
                  }
               }

               this.autoFlewAt = var13;
            }

            if (AUTO_SHOT != null && this.autoShots < AUTO_SHOT.length && var2 >= AUTO_SHOT[this.autoShots]) {
               this.autoShots++;
               this.minecraft.execute(() -> Screenshot.grab(this.minecraft, false));
            }

            if (fXaxYAvFMW > 0 && var2 >= fXaxYAvFMW) {
               this.minecraft.stop();
            }
         }
      }
   }

   public @Nullable CQcLIIrVsI tiles() {
      return this.tiles;
   }

   public CMgnelgVHr realChunks() {
      return this.realChunks;
   }

   public void startPerf(int var1) {
      this.startPerf(var1, false);
   }

   public void startPerf(int var1, boolean var2) {
      if (this.perf != null) {
         this.perf.mBrDPUQbax();
      }

      this.perf = new CnxRTNRyLT(this, var1, var2 ? CeyEwvjmkl.ab() : null, false);
   }

   public int startPerfWater() {
      if (this.perf != null) {
         this.perf.mBrDPUQbax();
      }

      List var1 = CeyEwvjmkl.water();
      this.perf = new CnxRTNRyLT(this, 6, var1, false);
      return var1.size() * 7;
   }

   public int startPerfMesh() {
      if (this.perf != null) {
         this.perf.mBrDPUQbax();
      }

      List var1 = CeyEwvjmkl.mesh();
      this.perf = new CnxRTNRyLT(this, 6, var1, false);
      return var1.size() * 7;
   }

   public int startPerfFull() {
      if (this.perf != null) {
         this.perf.mBrDPUQbax();
      }

      List var1 = CeyEwvjmkl.full();
      this.perf = new CnxRTNRyLT(this, 2, var1, true);
      return var1.stream().mapToInt(var0 -> var0.settleSeconds() + 2 + 1).sum();
   }

   public boolean stopPerf() {
      CnxRTNRyLT var1 = this.perf;
      if (var1 == null) {
         return false;
      }

      var1.mBrDPUQbax();
      this.perf = null;
      return true;
   }

   public boolean perfRunning() {
      return this.perf != null;
   }

   private void mAegpdRpKT() {
      if (this.perf == null) {
         int var1 = Math.clamp(this.config.blockModels, 0, ConfigValues.BLOCK_MODELS.length - 1);
         if (var1 != this.appliedModels && !fkPrJORSsM) {
            float var2 = ConfigValues.BLOCK_MODELS[var1];
            CvRHpTQXHG.drawGeometry = var2 >= 0.0F;
            CvRHpTQXHG.modelFarPixels = Math.max(0.0F, var2);
         }

         this.appliedModels = var1;
      }
   }

   public @Nullable Boolean drawsTerrain() {
      ChVQZCTouP var1 = this.generator;
      return var1 == null ? null : var1 != ChVQZCTouP.NONE;
   }

   public @Nullable String generatorStatus() {
      ChVQZCTouP var1 = this.generator;
      return var1 == null ? null : var1.gpuStatus();
   }

   public @Nullable String buildsStatus() {
      return this.serverBuilds == null ? null : this.serverBuilds.status();
   }

   public String generatorName() {
      ChVQZCTouP var1 = this.generator;
      return var1 == null ? "none yet" : var1.name();
   }

   public @Nullable Boolean runsSeedGen() {
      ChVQZCTouP var1 = this.generator;
      return var1 == null ? null : var1 instanceof CtmDKEAmhZ;
   }

   public ChVQZCTouP generatorForPerf() {
      return this.generator;
   }

   public int threads() {
      return this.threads;
   }

   public SGVulkaniteConfig config() {
      return this.config;
   }

   public String levelHistogram() {
      return this.tiles == null ? "" : this.tiles.mdTefWQwhu();
   }

   public @Nullable CsHtdNXnNq seedGenSampler() {
      return this.generator instanceof CtmDKEAmhZ var1 ? var1.terrain().sampler() : null;
   }

   public @Nullable CJxzxtYSLq seedTerrain() {
      return this.generator instanceof CtmDKEAmhZ var1 ? var1.terrain() : null;
   }

   public @Nullable CnGVsaJpEC customGenerator() {
      return this.generator instanceof CnGVsaJpEC var1 ? var1 : null;
   }

   public int awaitingDataTiles() {
      return this.tiles == null ? 0 : this.tiles.mhixzOUscQ();
   }

   public String remakeWhy() {
      CQcLIIrVsI var1 = this.tiles;
      if (var1 == null) {
         return "none";
      }

      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < 8; var3++) {
         if (var1.fPzqojuHpd[var3] > 0L) {
            var2.append(' ')
               .append(CQcLIIrVsI.fPBfANhXOJ[var3])
               .append(' ')
               .append(var1.fPzqojuHpd[var3])
               .append('/')
               .append(var1.fBaGfqURUk[var3])
               .append('/')
               .append(var1.fsbXCTvVrX[var3]);
         }
      }

      return var2.append(" | kept same ")
         .append(var1.fiscUxiVHH)
         .append(" | ghosts ")
         .append(var1.fCEBWdWpKz)
         .append(" | held ")
         .append(this.heldChanges)
         .append(" changes, ")
         .append(this.held.size())
         .append(" chunks, released ")
         .append(this.heldReleased)
         .toString();
   }

   public long[] remakeCounts() {
      CQcLIIrVsI var1 = this.tiles;
      return new long[]{
         this.remakeCounts[0], this.remakeCounts[1], this.remakeCounts[2], var1 == null ? 0L : var1.fdsrHfNjQy, var1 == null ? 0L : var1.fKkchEgvUu
      };
   }

   public long[] buildCounters() {
      return new long[]{this.builds.get(), this.buildNanos.get(), this.threads};
   }

   private CvRHpTQXHG.NoNEoQlwsY mFKfNIjlUO(
      CvRHpTQXHG.NoNEoQlwsY var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, List<CvRHpTQXHG.NbQyEZYGHw> var3, List<CvRHpTQXHG.NbQyEZYGHw> var4
   ) {
      CvRHpTQXHG.depthScale = 1.0F;
      if (fecQYkjtjn && !RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() && !ShaderPacks.inUse() && !(var1.realY() < this.level.getMaxY() + 2048.0)) {
         double var5 = var1.cameraX();
         double var7 = var1.cameraY();
         double var9 = var1.cameraZ();
         double var11 = Double.MAX_VALUE;

         for (List var14 : List.of(var2, var3, var4)) {
            for (CvRHpTQXHG.NbQyEZYGHw var16 : var14) {
               double var17 = Math.max(0.0, Math.max(var16.ox() - var5, var5 - (var16.ox() + var16.width())));
               double var19 = Math.max(0.0, Math.max(var16.minY() - var7, var7 - (var16.maxY() + 1.0)));
               double var21 = Math.max(0.0, Math.max(var16.oz() - var9, var9 - (var16.oz() + var16.width())));
               var11 = Math.min(var11, var17 * var17 + var19 * var19 + var21 * var21);
            }
         }

         if (var11 == Double.MAX_VALUE) {
            return var1;
         }

         float var23 = (float)Math.pow(2.0, Math.floor(Math.log(Math.sqrt(var11) / 16.0) / Math.log(2.0)));
         if (var23 <= 1.0F) {
            return var1;
         }

         CvRHpTQXHG.depthScale = var23;
         Matrix4f var24 = CvRHpTQXHG.scaleDepth(var1.viewProjection(), var23);
         return new CvRHpTQXHG.NoNEoQlwsY(
            var1.viewRotation(), var24, var5, var7, var9, var1.maskOriginX(), var1.maskOriginZ(), true, var1.realX(), var1.realY(), var1.realZ()
         );
      } else {
         return var1;
      }
   }

   private static boolean mrgMDZATHQ(double var0, double var2, double var4, double var6, double[] var8) {
      if (!(Math.abs(var2) < 1.0E-12)) {
         double var9 = (var4 - var0) / var2;
         double var11 = (var6 - var0) / var2;
         var8[0] = Math.max(var8[0], Math.min(var9, var11));
         var8[1] = Math.min(var8[1], Math.max(var9, var11));
         return var8[0] <= var8[1];
      } else {
         return var0 >= var4 && var0 <= var6;
      }
   }

   private static double mlUaqOSXpR(List<CvRHpTQXHG.NbQyEZYGHw> var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = Double.MAX_VALUE;
      double[] var15 = new double[2];

      for (CvRHpTQXHG.NbQyEZYGHw var17 : var0) {
         var15[0] = 0.0;
         var15[1] = Double.MAX_VALUE;
         if (mrgMDZATHQ(var1, var7, var17.ox(), var17.ox() + var17.width(), var15)
            && mrgMDZATHQ(var3, var9, var17.minY(), var17.maxY() + 1.0, var15)
            && mrgMDZATHQ(var5, var11, var17.oz(), var17.oz() + var17.width(), var15)) {
            var13 = Math.min(var13, var15[0]);
         }
      }

      return var13;
   }

   private CvRHpTQXHG.NoNEoQlwsY mzYBUFkIen(CvRHpTQXHG.NoNEoQlwsY var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, Matrix4fc var3) {
      if (fXLBAovXpo && !var2.isEmpty() && !ShaderPacks.inUse() && CyirrmtdLu.mDETAOOocU() == 0.0F) {
         double var4 = var1.cameraX();
         double var6 = var1.cameraY();
         double var8 = var1.cameraZ();
         double var10 = 1.0 / Math.max(1.0E-12, Math.min(Math.abs(var3.m00()), Math.abs(var3.m11())));
         double var12 = 200000.0 / var10;
         if (var12 < 262144.0) {
            return var1;
         }

         Matrix4fc var14 = var1.viewRotation();
         double var15 = -var14.m02();
         double var17 = -var14.m12();
         double var19 = -var14.m22();
         double var21 = Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19);
         var15 /= var21;
         var17 /= var21;
         var19 /= var21;
         double var23 = mlUaqOSXpR(var2, var4, var6, var8, var15, var17, var19);
         if (!(var23 < 262144.0) && !(var23 > var12)) {
            double var25 = var14.m00();
            double var27 = var14.m10();
            double var29 = var14.m20();
            double var31 = var14.m01();
            double var33 = var14.m11();
            double var35 = var14.m21();
            double var37 = 1.0 / Math.max(1.0E-12, Math.abs(var3.m00()));
            double var39 = 1.0 / Math.max(1.0E-12, Math.abs(var3.m11()));
            double var41 = 0.0;

            for (int var43 = 0; var43 < 4; var43++) {
               double var44 = (var43 & 1) == 0 ? -var37 : var37;
               double var46 = (var43 & 2) == 0 ? -var39 : var39;
               double var48 = mlUaqOSXpR(
                  var2, var4, var6, var8, var15 + var25 * var44 + var31 * var46, var17 + var27 * var44 + var33 * var46, var19 + var29 * var44 + var35 * var46
               );
               if (var48 == Double.MAX_VALUE) {
                  return var1;
               }

               var41 = Math.max(var41, Math.abs(var48 - var23));
            }

            double var53 = Math.max(200000.0, var41 * 200.0);
            if (!(var53 > var23 * 0.5) && !(var23 * var10 > var53)) {
               double var45 = var23 - var53;
               float var47 = (float)(var53 / var23);
               Matrix4f var54 = new Matrix4f().scaling(var47, var47, 1.0F).mul(var3).mul(var14);
               return new CvRHpTQXHG.NoNEoQlwsY(
                  var14,
                  var54,
                  var4 + var15 * var45,
                  var6 + var17 * var45,
                  var8 + var19 * var45,
                  var1.maskOriginX(),
                  var1.maskOriginZ(),
                  true,
                  var1.realX(),
                  var1.realY(),
                  var1.realZ()
               );
            } else {
               return var1;
            }
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   public String lightStatus() {
      CvRHpTQXHG var1 = this.renderer;
      return var1 == null ? "no renderer" : var1.lightStatus();
   }

   public double @Nullable [] areaBox() {
      return this.areaBox;
   }

   public int builtOutsideArea() {
      return this.areaBox == null ? 0 : this.tiles.mBCDoLOEIO(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
   }

   public int[] builtAround(double var1, double var3, double var5) {
      return this.tiles.mufHJEwohs(var1 - var5, var3 - var5, var1 + var5, var3 + var5);
   }

   public void remakeAllTiles() {
      if (this.tiles != null) {
         this.tiles.mLouWlVkOw();
      }
   }

   public int ghostCount() {
      return this.tiles == null ? 0 : this.tiles.mPOERLnTBf();
   }

   public String ghostStats() {
      return this.tiles == null ? "" : this.tiles.fCEBWdWpKz + " made, " + this.tiles.fdFrRjYwAb + " fade ins, " + this.tiles.fsMwQUhkrN + " refused";
   }

   public String queuedList() {
      return this.tiles == null ? "" : this.tiles.mveSOfNhPn();
   }

   public String tilesNow() {
      CQcLIIrVsI var1 = this.tiles;
      return var1 == null ? "none" : var1.mJbnsuHJma() + "/" + var1.mmHDGGjbSN() + "/" + var1.mCOAsBRWhR();
   }

   public String viewTiles() {
      StringBuilder var1 = new StringBuilder();

      for (CAAbNRWDTB.View var5 : this.views) {
         if (var5 != null && var5.tiles != null) {
            var1.append(var5.tiles.mJbnsuHJma()).append('/').append(var5.tiles.mmHDGGjbSN()).append('/').append(var5.tiles.mCOAsBRWhR()).append(' ');
         }
      }

      return var1.toString().trim();
   }

   public int queuedTiles() {
      return this.tiles == null ? 0 : this.tiles.mmHDGGjbSN();
   }

   public long uploadedBytes() {
      return this.tiles == null ? 0L : this.tiles.fcDuQlqUVD;
   }

   public long modelQuadsDrawn() {
      CQcLIIrVsI var1 = this.tiles;
      long var2 = 0L;
      if (var1 != null) {
         for (CvRHpTQXHG.NbQyEZYGHw var5 : var1.mjhDzdQmzl()) {
            var2 += var5.count() / 4;
         }
      }

      return var2;
   }

   public String timings() {
      return this.tiles == null
         ? ""
         : String.format(Locale.ROOT, "LOD pass %.2f ms CPU: %s, record %.2f ms", this.frameMillis, this.tiles.msNSczDHQK(), this.drawMs);
   }

   public String tileBench(int var1, int var2) {
      ChVQZCTouP var3 = this.generator;
      if (var3 == null) {
         return "no generator";
      }

      StringBuilder var4 = new StringBuilder();
      HashMap var5 = new HashMap();

      for (int var9 : new int[]{0, 2, 3, 5}) {
         int var10 = 32 << var9;
         long var11 = System.nanoTime();
         int var13 = 0;
         double var14 = 0.0;
         int var16 = 0;
         byte var17 = 0;

         for (int var18 = Math.floorDiv(var1, var10) - 1; var18 <= Math.floorDiv(var1, var10) + 1; var18++) {
            for (int var19 = Math.floorDiv(var2, var10) - 1; var19 <= Math.floorDiv(var2, var10) + 1; var19++) {
               CmsamUmyQE var20 = new CmsamUmyQE();
               var20.mNczZFpMVv(CuwVFBfMMU.mFoFIpMatv(var9, var18, var19), this.minY, this.maxY);
               var3.generate(var20, this.models, this.biomes);
               var20.finish();
               var13++;
               if (var9 == 0) {
                  var5.put(CuwVFBfMMU.mFoFIpMatv(0, var18, var19), var20);
               } else {
                  for (byte var21 = 0; var21 < 1024; var21 += 37) {
                     int var22 = var20.fHkdkoLqPE + (var21 & 31) * var20.frSateMnxE + var20.frSateMnxE / 2;
                     int var23 = var20.frKRHudmzb + (var21 >> 5) * var20.frSateMnxE + var20.frSateMnxE / 2;
                     CmsamUmyQE var24 = (CmsamUmyQE)var5.get(CuwVFBfMMU.mFoFIpMatv(0, Math.floorDiv(var22, 32), Math.floorDiv(var23, 32)));
                     if (var24 != null) {
                        int var25 = mOBanDvFpA(var20, var21);
                        int var26 = mOBanDvFpA(var24, var24.mhypWPXUdW(var22, var23));
                        if (var25 != Integer.MIN_VALUE && var26 != Integer.MIN_VALUE) {
                           var14 += Math.abs(var25 - var26);
                           var16++;
                           var17 += mMqFLbJLYm(var20, var21) == mMqFLbJLYm(var24, var24.mhypWPXUdW(var22, var23)) ? 1 : 0;
                        }
                     }
                  }
               }
            }
         }

         AtomicLongArray var27 = CnGVsaJpEC.FAR_TIMES;
         String var28 = String.format(
            Locale.ROOT,
            " (far columns: heights %d ms, biomes %d ms, surfaces %d ms, cover %d ms)",
            var27.get(0) / 1000000L,
            var27.get(1) / 1000000L,
            var27.get(2) / 1000000L,
            var27.get(3) / 1000000L
         );

         for (int var29 = 0; var29 < var27.length(); var29++) {
            var27.set(var29, 0L);
         }

         AtomicLongArray var30 = CnGVsaJpEC.TELLUS_TIMES;
         if (var30.get(0) + var30.get(1) + var30.get(2) + var30.get(3) + var30.get(4) > 0L) {
            var28 = var28
               + String.format(
                  Locale.ROOT,
                  " (tellus tiles: fetch %d ms, heights %d ms, water %d ms, biomes %d ms, surfaces %d ms)",
                  var30.get(0) / 1000000L,
                  var30.get(1) / 1000000L,
                  var30.get(2) / 1000000L,
                  var30.get(3) / 1000000L,
                  var30.get(4) / 1000000L
               );

            for (int var31 = 0; var31 < var30.length(); var31++) {
               var30.set(var31, 0L);
            }
         }

         var4.append(
            String.format(
               Locale.ROOT,
               "\n  level %d: %.1f ms a tile%s" + var28,
               var9,
               (System.nanoTime() - var11) / 1000000.0 / var13,
               var16 == 0
                  ? ""
                  : String.format(
                     Locale.ROOT, ", tops %.2f blocks off the finest, biome the same in %d of %d columns", var14 / var16, Integer.valueOf(var17), var16
                  )
            )
         );
      }

      return var4.toString();
   }

   private static int mMqFLbJLYm(CmsamUmyQE var0, int var1) {
      return var0.mISYuSMBNI(var1) > var0.muodlpdBlO(var1) ? var0.mnjdsSmVKZ(var0.mISYuSMBNI(var1) - 1) : -1;
   }

   private static int mOBanDvFpA(CmsamUmyQE var0, int var1) {
      int var2 = Integer.MIN_VALUE;

      for (int var3 = var0.muodlpdBlO(var1); var3 < var0.mISYuSMBNI(var1); var3++) {
         var2 = Math.max(var2, var0.top(var3));
      }

      return var2;
   }

   public String sandboxCheck(int var1, int var2, int var3) {
      IntegratedServer var4 = Replay.local(this.minecraft);
      ServerLevel var5 = var4 == null ? null : var4.getLevel(this.level.dimension());
      if (var5 == null) {
         return "no world generator here (multiplayer)";
      }

      ExecutorService var6 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         CJhtKGBxko var7 = new CJhtKGBxko(var5, var6);
         long var8 = System.nanoTime();
         Long2ObjectOpenHashMap var10 = var7.mCtzSyNtpm(var1, var2, var3);
         long var11 = (System.nanoTime() - var8) / 1000000L;
         Long2ObjectOpenHashMap var13 = CUjChIViAv.real(var10);
         Long2ObjectOpenHashMap var14 = var7.mtbbmuZCbd();
         ChVQZCTouP var15 = this.generator();
         var8 = System.nanoTime();
         StringBuilder var16 = new StringBuilder();

         try {
            if (var15 instanceof CtmDKEAmhZ var17) {
               CUjChIViAv.NxLGxlQitU var18 = new CUjChIViAv.NxLGxlQitU();
               CUjChIViAv.NxLGxlQitU var19 = new CUjChIViAv.NxLGxlQitU();

               for (int var23 : new int[]{2, 1}) {
                  CvbgvSSBvy.candidate(var23);
                  Long2ObjectOpenHashMap var24 = null;
                  long var25 = Long.MAX_VALUE;

                  for (int var27 = 0; var27 < 3; var27++) {
                     long var28 = System.nanoTime();
                     var24 = CUjChIViAv.mjSMjUPZMg(var17.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY, true);
                     var25 = Math.min(var25, (System.nanoTime() - var28) / 1000000L);
                  }

                  (var23 == 2 ? var18 : var19).mDLIHLeIfT(var14, var24);
                  var16.append("\n  ground ")
                     .append(var23 == 2 ? "live" : "read")
                     .append(' ')
                     .append(var25)
                     .append(" ms ")
                     .append(CUjChIViAv.mUhSraSmsc(var14, var24));
               }

               CvbgvSSBvy.candidate(0);
               var16.append("\n  verdict ").append(CCIkTFzDrV.mDcbfXvqjY(var18, var19).report());
               this.checkedLive.mDLIHLeIfT(var14, var18.mGQlDdBZnj());
               this.checkedRead.mDLIHLeIfT(var14, var19.mGQlDdBZnj());
            }

            Long2ObjectOpenHashMap var42 = CUjChIViAv.mCnYZqtszB(var15, this.models, this.biomes, var1, var2, var3, this.minY, this.maxY);
            var16.append("\n  with features (as gated now) ").append(CUjChIViAv.mUhSraSmsc(var13, var42));
            if (var15 instanceof CtmDKEAmhZ var44) {
               Long2ObjectOpenHashMap var45 = CUjChIViAv.mjSMjUPZMg(var44.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY, true);
               if (var5.dimensionType().hasCeiling()) {
                  Long2ObjectOpenHashMap var47 = CUjChIViAv.mZBetMWMZq(var10, new Long2IntOpenHashMap());
                  var16.append("\n  ")
                     .append(
                        CUjChIViAv.mkVqGvhtJh(
                           var7.mPrxSboAPc(),
                           var47,
                           CUjChIViAv.mEKqbXqPow(var44.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY),
                           CUjChIViAv.mEKqbXqPow(var15, this.models, this.biomes, var1, var2, var3, this.minY, this.maxY)
                        )
                     );
               } else {
                  var16.append("\n  ").append(CUjChIViAv.mkVqGvhtJh(var14, var13, var45, var42));
               }

               Object2IntOpenHashMap var48 = CUjChIViAv.mlVtWzMPgu(var10, var14);
               Object2IntOpenHashMap var49 = CUjChIViAv.mTkSBxsSnm(var15, this.models, var1, var2, var3, this.minY, this.maxY, var45, this.biomes);
               StringBuilder var50 = new StringBuilder("\n  trunks (real / fast):");
               TreeSet var51 = new TreeSet(var48.keySet());
               var51.addAll(var49.keySet());
               var51.forEach(
                  var3x -> var50.append(' ').append(var3x).append(' ').append(var48.getInt(var3x)).append('/').append(var49.getInt(var3x)).append(';')
               );
               var16.append(var50);
               var16.append("\n  ").append(CUjChIViAv.mNLDFjoEMb(var10, var14));
               var16.append("\n  ").append(CUjChIViAv.mgcVfeKpFv(var15, this.models, var1, var2, var3, this.minY, this.maxY, var45, this.biomes));
            }
         } catch (RuntimeException | LinkageError var38) {
            SGVulkanite.LOGGER.warn("the fast path failed in the sandbox check", var38);
            var16.append("\n  the fast path failed: " + var38 + " (" + var13.size() + " real columns made)");
         } finally {
            CvbgvSSBvy.candidate(0);
         }

         long var43 = (System.nanoTime() - var8) / 1000000L;
         Throwable var46 = var7.lastFailure();
         return String.format(
            Locale.ROOT,
            "%s at chunk %d %d, %dx%d chunks: sandbox %d ms (%s), %s %d ms%s%s",
            this.level.dimension().identifier(),
            var1,
            var2,
            var3,
            var3,
            var11,
            var7.mlZMwMngNg(),
            var15.name(),
            var43,
            var46 == null ? "" : ", a mod threw: " + var46,
            var16
         );
      } finally {
         var6.shutdown();
      }
   }

   public String structureCheck() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = var1 == null ? null : var1.getLevel(this.level.dimension());
      if (var2 == null) {
         return "no world generator here (multiplayer)";
      }

      ExecutorService var3 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         StringBuilder var4 = new StringBuilder();

         for (CaqYRvzONI.Line var6 : CaqYRvzONI.run(var2, var3, this.generator(), this.models, this.biomes, this.minY, this.maxY)) {
            var4.append("\n  ").append(var6.text());
         }

         return var4.isEmpty() ? " no structure sets of mods" : var4.toString();
      } finally {
         var3.shutdownNow();
      }
   }

   public String applyCheckedVerdict() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = var1 == null ? null : var1.getLevel(this.level.dimension());
      if (var2 != null && this.generator() instanceof CtmDKEAmhZ var3) {
         CCIkTFzDrV.NPuucHnYNC var6 = CCIkTFzDrV.mDcbfXvqjY(this.checkedLive, this.checkedRead);
         HashSet var5 = new HashSet();
         var2.getChunkSource()
            .getGenerator()
            .getBiomeSource()
            .possibleBiomes()
            .forEach(var1x -> var1x.unwrapKey().ifPresent(var1xx -> var5.add(var1xx.identifier().toString())));
         CCIkTFzDrV.apply(var3.terrain(), var6, var5);
         return var6.report().lines().findFirst().orElse("");
      } else {
         return "not seedgen";
      }
   }

   public String fastPathTiming(int var1, int var2) {
      if (this.generator() instanceof CtmDKEAmhZ var3) {
         StringBuilder var24 = new StringBuilder();
         CmsamUmyQE var5 = new CmsamUmyQE();

         try {
            for (int var6 = 0; var6 <= 6; var6++) {
               var24.append(" L").append(var6);

               for (int var10 : new int[]{2, 1, 0}) {
                  CvbgvSSBvy.candidate(var10);
                  long var11 = Long.MAX_VALUE;

                  for (int var13 = 0; var13 < 3; var13++) {
                     long var14 = System.nanoTime();

                     for (int var16 = 0; var16 < 4; var16++) {
                        long var17 = CuwVFBfMMU.mREJRjUjvl(var6, var1 + (var16 & 1) * (32 << var6), var2 + (var16 >> 1) * (32 << var6));
                        var5.mNczZFpMVv(var17, this.minY, this.maxY);
                        var3.generate(var5, this.models, this.biomes);
                        var5.finish();
                     }

                     var11 = Math.min(var11, System.nanoTime() - var14);
                  }

                  var24.append(String.format(Locale.ROOT, " %s %.1f", var10 == 2 ? "live" : (var10 == 1 ? "read" : "gated"), var11 / 4L / 1000000.0));
               }
            }
         } catch (RuntimeException var22) {
            SGVulkanite.LOGGER.warn("the fast path failed in the timing", var22);
            var24.append(" failed: ").append(var22);
         } finally {
            CvbgvSSBvy.candidate(0);
         }

         return var24.append(" (ms per tile)").toString();
      } else {
         return "not seedgen";
      }
   }

   public String treeAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtmDKEAmhZ var4 ? var4.treeAudit(var1, var2, var3) : "not seedgen";
   }

   private ChVQZCTouP generator() {
      ChVQZCTouP var1 = this.generator;
      if (var1 != null) {
         return var1;
      }

      synchronized (this) {
         if (this.generator == null) {
            ChVQZCTouP var3 = this.mNuidjfGyV();
            ServerLevel var4 = this.genLevel();
            CvbgvSSBvy.readUnchecked(var4 != null && CIGlGPfdHG.is(var4));
            this.generator = var3;
         }

         return this.generator;
      }
   }

   private void mOMguBOzVz() {
      CPxCaHxYRh.mDZDJzruHa();

      try {
         long var1 = System.nanoTime();

         while ((this.side ? this.renderer : this.tiles) == null && !this.closed && System.nanoTime() - var1 < 20000000000L) {
            Thread.sleep(50L);
         }

         this.mZonoWpetr();
         this.generator();
         this.mZonoWpetr();
         if (this.generator instanceof CtmDKEAmhZ var3) {
            var3.gpuCompiled(30000L);
            this.mZonoWpetr();
         }

         if (!this.closed) {
            this.merXUzlPpB();
            this.mGmVjypOhV();
            this.mZonoWpetr();
            this.mdUNcFFAvR();
            this.mZonoWpetr();
            if (this.realGen != null && !this.closed) {
               this.realGen.start();
               this.mZonoWpetr();
            }

            return;
         }
      } catch (InterruptedException var11) {
         Thread.currentThread().interrupt();
         return;
      } catch (RuntimeException | LinkageError var12) {
         SGVulkanite.LOGGER.warn("SGVulkanite start failed partway", var12);
         return;
      } finally {
         if (this.workers instanceof ThreadPoolExecutor var6 && !this.closed) {
            var6.setMaximumPoolSize(this.threads);
            var6.setCorePoolSize(this.threads);
         }
      }
   }

   private void mZonoWpetr() throws InterruptedException {
      if (!this.closed && fEyyQtZYlv > 0L) {
         Thread.sleep(fEyyQtZYlv);
      }
   }

   private void merXUzlPpB() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = this.genLevel();
      SGVulkanite.LOGGER.info("SGVK D0120 {} {}", this.level.dimension().identifier(), this.generator.name());
      this.tellStandAside(var2);
      ServerLevel var3 = var1 == null && SharedWorldgen.key() == null ? var2 : null;
      if (var3 != null) {
         CtmDKEAmhZ var4 = this.generator instanceof CtmDKEAmhZ var5 ? var5 : null;
         this.minecraft.execute(() -> {
            if (!this.closed && this.minecraft.player != null) {
               int var3x = this.minecraft.player.getBlockX() >> 4;
               int var4x = this.minecraft.player.getBlockZ() >> 4;
               int var5x = this.minecraft.options.getEffectiveRenderDistance();

               for (int var6 = -var5x; var6 <= var5x; var6++) {
                  for (int var7 = -var5x; var7 <= var5x; var7++) {
                     if (this.level.getChunkSource().getChunk(var3x + var6, var4x + var7, ChunkStatus.FULL, false) instanceof LevelChunk var8) {
                        SeedCheck.chunkLoaded(var8, var3, var4);
                     }
                  }
               }
            }
         });
      }
   }

   private void tellStandAside(@Nullable ServerLevel var1) {
      ChVQZCTouP var2 = this.generator;
      if (var1 != null
         && ("auto".equals(this.config.generator) || "seedgen".equals(this.config.generator))
         && (var2 == ChVQZCTouP.NONE || var2 instanceof CwtiXPjWMI)
         && fNSQkVpJWq.add(var1.getSeed() + " " + var1.dimension().identifier())) {
         String var3 = var1.dimension().identifier().toString();
         String var4 = "Showing " + (var2 != ChVQZCTouP.NONE ? "bare stone" : (this.realGen != null ? "explored and real chunks" : "explored chunks")) + ".";
         String var5 = WorldgenCompat.standDownReason(var1.dimension());
         ChunkGenerator var6 = var1.getChunkSource().getGenerator();
         String var7 = var5 != null ? var5.replaceAll("\\.+$", "") : var6.getClass().getSimpleName() + ": no terrain before chunk generation";
         MutableComponent var8 = Component.literal("SGVulkanite: " + var3 + " not drawn. " + var7 + ". " + var4);
         boolean var9 = Replay.local(this.minecraft) != null;
         boolean var10 = CnGVsaJpEC.measuredMillis(var1) > 30.0;
         if (var5 != null && var9 && !var10) {
            String var11 = (
                  var6 instanceof NoiseBasedChunkGenerator
                     ? "Draws the terrain from the noise settings of the world, without the changes of the mod."
                     : "Draws the terrain from the generator itself, which can slow down chunk generation."
               )
               + " Real chunk generation is recommended if the drawn terrain is inaccurate.";
            var8.append(" ")
               .append(
                  Component.literal("[Draw anyway]")
                     .withStyle(
                        var1x -> var1x.withColor(ChatFormatting.GREEN)
                           .withClickEvent(new RunCommand("/sgvulkanite drawanyway"))
                           .withHoverEvent(new ShowText(Component.literal(var11 + " Undo: /sgvulkanite drawanyway off")))
                     )
               );
         }

         if (var5 != null && var9 && this.realGen == null) {
            var8.append(" ")
               .append(
                  Component.literal("[Real Chunks]")
                     .withStyle(
                        var0 -> var0.withColor(ChatFormatting.GREEN)
                           .withClickEvent(new RunCommand("/sgvulkanite realgen"))
                           .withHoverEvent(
                              new ShowText(
                                 Component.literal(
                                    "Turns on real chunk generation: real chunks are generated around you in the background. Undo: /sgvulkanite realgen off"
                                 )
                              )
                           )
                     )
               );
         }

         this.minecraft.execute(() -> {
            if (this.minecraft.player != null) {
               this.minecraft.player.sendSystemMessage(var8);
            }
         });
      }
   }

   private void mGmVjypOhV() {
      if (this.generator instanceof CnGVsaJpEC var1) {
         var1.remakeWith(this.laidOut::add);
      }

      if (this.generator instanceof CnGVsaJpEC var6 && var6.flatStructures() != null) {
         ServerLevel var9 = this.genLevel();
         if (var9 != null) {
            this.realStructures = new ChUNTjrlxY(var9, 14, true);
            var6.flatStructures().buildForReal(this.realStructures);
            String var3 = System.getProperty("sgvulkanite.structuresdir");
            Path var4 = var3 != null ? Path.of(var3) : Loader.IT.configDir().resolve("sgvulkanite").resolve("structures");
            var6.flatStructures().layOutInBackground(() -> null, this.laidOut::add, var4.resolve(miQjEEmueT(var9) + "-2.jsonl.gz"));
         }
      }

      if (this.generator instanceof CtmDKEAmhZ var7 && var7.terrain().mtlQTWbJjW() != null) {
         ServerLevel var11 = this.genLevel();
         if (var11 != null) {
            this.realStructures = new ChUNTjrlxY(var11);
            var7.terrain().mtlQTWbJjW().buildForReal(this.realStructures);
         }

         String var12 = System.getProperty("sgvulkanite.structuresdir");
         Path var13 = var12 != null ? Path.of(var12) : Loader.IT.configDir().resolve("sgvulkanite").resolve("structures");
         if (var11 == null) {
            return;
         }

         Path var5 = var13.resolve(miQjEEmueT(var11) + "-2.jsonl.gz");
         var7.terrain().mtlQTWbJjW().layOutInBackground(var7.terrain()::sampler, this.laidOut::add, var5);
      }
   }

   private void mdUNcFFAvR() {
      ServerLevel var1 = this.genLevel();
      if (this.generator instanceof CnGVsaJpEC var2 && var1 != null && !CEiuPcBuSN.OFF) {
         long[] var12 = new long[]{System.nanoTime()};
         Runnable var13 = () -> this.minecraft.execute(() -> {
            if (SGVulkanite.session() == this) {
               SGVulkanite.LOGGER.info("SGVK D0129 {}", this.level.dimension().identifier());
               this.mSGhPZAXNw();
            }
         });
         Runnable var5 = () -> {
            if (System.nanoTime() - var12[0] > 60000000000L) {
               var12[0] = System.nanoTime();
               var13.run();
            }
         };
         int var6 = this.minecraft.player == null ? 0 : this.minecraft.player.chunkPosition().x();
         int var7 = this.minecraft.player == null ? 0 : this.minecraft.player.chunkPosition().z();
         Thread var8 = new Thread(() -> {
            if (!CnGVsaJpEC.learned(var1)) {
               if (!var2.hasOwnGround()) {
                  CQefVwULzz.run(var2, var6, var7);
               }

               if (Thread.currentThread().isInterrupted()) {
                  return;
               }

               if (!var2.growsOwnTrees()) {
                  CEiuPcBuSN.run(var1, null, var2, false, var5);
               }

               if (Thread.currentThread().isInterrupted()) {
                  return;
               }

               CnGVsaJpEC.markLearned(var1);
               var13.run();
            }

            while (!var2.isTellus() && !var2.growsOwnTrees() && !Thread.currentThread().isInterrupted()) {
               try {
                  Thread.sleep(5000L);
               } catch (InterruptedException var7x) {
                  return;
               }

               if (!var2.unknownBiomes().isEmpty() && CEiuPcBuSN.run(var1, null, var2, true, var5)) {
                  var13.run();
               }
            }
         }, "SGVulkanite fast path check");
         var8.setDaemon(true);
         var8.setPriority(1);
         var8.start();
         this.fastPathCheck = var8;
      } else if ((!fzSygAsMOQ || !CEiuPcBuSN.OFF) && var1 != null && this.generator instanceof CtmDKEAmhZ var9) {
         int var11 = this.minecraft.player == null ? 0 : this.minecraft.player.chunkPosition().x();
         int var4 = this.minecraft.player == null ? 0 : this.minecraft.player.chunkPosition().z();
         this.fastPathCheck = CCIkTFzDrV.start(var1, var9, this.models, this.biomes, var11, var4, this.minY, this.maxY, !fzSygAsMOQ, () -> {
            if (!CzRShCTCjI.mgcWUMYXrH(var1) && CbZqYuqlcK.reason(var1) != null) {
               this.minecraft.execute(() -> {
                  if (SGVulkanite.session() == this) {
                     SGVulkanite.LOGGER.info("SGVK D0128 {}", this.level.dimension().identifier());
                     SGVulkanite.rebuild();
                  }
               });
            } else if (CCIkTFzDrV.mXMjAoczYp(var1)) {
               this.minecraft.execute(() -> {
                  if (SGVulkanite.session() == this) {
                     SGVulkanite.LOGGER.info("SGVK D0127 {}", this.level.dimension().identifier());
                     SGVulkanite.rebuild();
                  }
               });
            } else {
               if (CEiuPcBuSN.run(var1, var9.terrain())) {
                  this.minecraft.execute(() -> {
                     if (SGVulkanite.session() == this) {
                        SGVulkanite.LOGGER.info("SGVK D0126 {}", this.level.dimension().identifier());
                        this.mSGhPZAXNw();
                     }
                  });
               }
            }
         });
      }
   }

   public String relearn() {
      ServerLevel var1 = this.genLevel();
      if (var1 == null) {
         return "SGVulkanite: Learning biomes needs the world generation here (singleplayer, or a server with shared world generation).";
      }

      CJxzxtYSLq var2 = this.generator instanceof CtmDKEAmhZ var3 ? var3.terrain() : null;
      CnGVsaJpEC var11 = this.generator instanceof CnGVsaJpEC var12 ? var12 : null;
      if (var2 == null && var11 == null) {
         return "SGVulkanite: Nothing to learn for " + this.level.dimension().identifier() + ".";
      }

      Holder var13 = this.biomeHere(var1);
      List var14 = CqbaioZOlu.missing(var1, true);
      boolean var6 = var13 != null && var14.contains(var13);
      boolean var7 = var14.stream().allMatch(CgpzEpbzIA.undergroundOnly(var1.getChunkSource().getGenerator().getBiomeSource())::contains);
      String var8 = CEiuPcBuSN.again(var1, var2, var11, var6 ? var13 : null, var13, true, this::meexbclyef);
      this.searchedFrom = this.playerChunk;
      if (var8 != null) {
         return var8;
      }

      boolean var9 = var7 && var13 != null && CqbaioZOlu.learnable(var1).contains(var13);
      String var10 = var13 == null ? "this biome" : var13.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("this biome");
      return "SGVulkanite: "
         + (
            var6
               ? "looking for " + var10 + " right here"
               : (
                  var9
                     ? "every biome is known, learning " + var10 + " again from here"
                     : (var7 ? "every biome is known, learning them all again from here" : "looking for the biomes still unknown from here")
               )
         )
         + ", the terrain updates when it is done.";
   }

   private void meexbclyef() {
      this.minecraft.execute(() -> {
         if (SGVulkanite.session() == this) {
            SGVulkanite.LOGGER.info("SGVK D0125 {}", this.level.dimension().identifier());
            this.mSGhPZAXNw();
         }
      });
   }

   private @Nullable Holder<Biome> biomeHere(ServerLevel var1) {
      ResourceKey var2 = this.playerBiome;
      return var2 == null ? null : (Holder)var1.registryAccess().lookupOrThrow(Registries.BIOME).get(var2).orElse(null);
   }

   private void mOPYWHSSMO() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.notedAt >= 1000L && this.minecraft.player != null) {
         this.notedAt = var1;
         BlockPos var3 = this.minecraft.player.blockPosition();
         this.playerBiome = (ResourceKey<Biome>)this.level.getBiome(var3).unwrapKey().orElse(null);
         this.playerChunk = ChunkPos.pack(var3.getX() >> 4, var3.getZ() >> 4);
         if (this.learnWatch == null && !CEiuPcBuSN.OFF && this.generator instanceof CtmDKEAmhZ) {
            this.mWdnDKzgKS();
         }
      }
   }

   private void mWdnDKzgKS() {
      ServerLevel var1 = this.genLevel();
      if (var1 != null && this.generator instanceof CtmDKEAmhZ var2) {
         HashMap var5 = new HashMap();
         Thread var4 = new Thread(() -> {
            HashSet var4x = null;

            while (!Thread.currentThread().isInterrupted()) {
               try {
                  Thread.sleep(5000L);
               } catch (InterruptedException var11) {
                  return;
               }

               Thread var5x = this.fastPathCheck;
               long var6 = this.playerChunk;
               if ((var5x == null || !var5x.isAlive()) && !CEiuPcBuSN.running() && var6 != Long.MIN_VALUE) {
                  try {
                     if (var4x == null) {
                        var4x = new HashSet<>(CqbaioZOlu.missing(var1, true));
                     }

                     if (this.searchedFrom == Long.MIN_VALUE) {
                        this.searchedFrom = var6;
                     }

                     Holder var8 = this.biomeHere(var1);
                     String var9 = var8 == null ? null : var8.unwrapKey().map(var0 -> var0.identifier().toString()).orElse(null);
                     Long var10 = var9 == null ? null : (Long)var5.get(var9);
                     if (var8 == null || !var4x.contains(var8) || var10 != null && mqiOtPrrZJ(var10, var6) <= 64) {
                        if (mqiOtPrrZJ(this.searchedFrom, var6) > 640 && !var4x.isEmpty()) {
                           SGVulkanite.LOGGER.info("SGVulkanite: Far from where the unknown biomes were looked for, looking again from here.");
                           this.searchedFrom = var6;
                           CEiuPcBuSN.again(var1, var2.terrain(), null, null, false, this::meexbclyef);
                           var4x = null;
                        }
                     } else {
                        var5.put(var9, var6);
                        SGVulkanite.LOGGER.info("SGVK D0124 {}", var9);
                        CEiuPcBuSN.again(var1, var2.terrain(), null, var8, false, this::meexbclyef);
                        var4x = null;
                     }
                  } catch (RuntimeException var12) {
                     SGVulkanite.LOGGER.warn("SGVulkanite could not check for biomes to learn", var12);
                  }
               } else {
                  var4x = null;
               }
            }
         }, "SGVulkanite learn watch");
         var4.setDaemon(true);
         var4.setPriority(1);
         this.learnWatch = var4;
         var4.start();
      }
   }

   private static int mqiOtPrrZJ(long var0, long var2) {
      return Math.max(Math.abs(ChunkPos.getX(var0) - ChunkPos.getX(var2)), Math.abs(ChunkPos.getZ(var0) - ChunkPos.getZ(var2)));
   }

   private @Nullable ServerLevel genLevel() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      return var1 != null ? var1.getLevel(this.level.dimension()) : HiddenWorld.level(this.level.dimension());
   }

   private static String miQjEEmueT(ServerLevel var0) {
      String var1 = Multiplayer.hidden(var0.getServer()) ? HiddenWorld.key() : null;
      String var2 = CCIkTFzDrV.mRhkIzRfdR(var0);
      return var1 == null ? var2 : var2 + "-" + Long.toHexString(HiddenWorld.hash(var1));
   }

   private ChVQZCTouP mNuidjfGyV() {
      String var1 = this.config.generator;
      if (!"none".equals(var1) && !this.config.visitedOnly) {
         IntegratedServer var2 = Replay.local(this.minecraft);
         ServerLevel var3 = var2 == null ? null : var2.getLevel(this.level.dimension());
         if (var3 == null) {
            if (!"auto".equals(var1) && !"seedgen".equals(var1)) {
               return ChVQZCTouP.NONE;
            }

            Multiplayer.Hello var4 = MultiplayerClient.server();
            if (Replay.active(this.minecraft)) {
               var3 = Replay.level(this.minecraft, this.level.dimension());
               if (var3 == null) {
                  return ChVQZCTouP.NONE;
               }
            } else if (var4 != null && var4.protocol() == 6) {
               var3 = SharedWorldgen.level(this.level.dimension());
               if (var3 == null) {
                  if (SharedWorldgen.serverStreams()) {
                     MultiplayerClient.tellStreams(this.minecraft);
                     return new CpXfHwNAKQ(this.level);
                  }

                  String var12 = WorldgenCompat.standDownReason(this.level.dimension());
                  if (var12 != null) {
                     MultiplayerClient.tellNotDrawn(this.minecraft, this.level.dimension().identifier().toString(), var12.replaceAll("\\.+$", ""));
                  }

                  return ChVQZCTouP.NONE;
               }
            } else {
               var3 = ServerSeed.level(this.minecraft, this.level.dimension());
               if (var3 == null) {
                  return ChVQZCTouP.NONE;
               }
            }
         }

         CzRShCTCjI.apply(var3);
         String var8 = CzRShCTCjI.mgcWUMYXrH(var3) ? null : CbZqYuqlcK.reason(var3);
         if (var8 != null) {
            WorldgenCompat.standDown(var3.dimension(), var8);
         }

         if (("auto".equals(var1) || "seedgen".equals(var1)) && var8 == null) {
            if (var3.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var5 && var5.getClass() != NoiseBasedChunkGenerator.class) {
               CnGVsaJpEC var13 = CnGVsaJpEC.tryCreate(var3);
               if (var13 != null) {
                  return var13;
               }
            }

            CtmDKEAmhZ var9 = CtmDKEAmhZ.tryCreate(var3, this.config);
            if (var9 != null) {
               return var9;
            }

            if (var3.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var14
               && var14.getClass() != NoiseBasedChunkGenerator.class
               && WorldgenCompat.standDownReason(var3.dimension()) != null) {
               CnGVsaJpEC var15 = CnGVsaJpEC.tryCreate(var3, true);
               if (var15 != null) {
                  return var15;
               }
            }
         }

         if ("vanilla".equals(var1)) {
            CwtiXPjWMI var10 = CwtiXPjWMI.tryCreate(var3);
            if (var10 != null) {
               return var10;
            }
         }

         if ("auto".equals(var1) || "vanilla".equals(var1) || "seedgen".equals(var1)) {
            CnGVsaJpEC var11 = CnGVsaJpEC.tryCreate(var3);
            if (var11 != null) {
               return var11;
            }
         }

         return ChVQZCTouP.NONE;
      } else {
         return ChVQZCTouP.NONE;
      }
   }

   private void mrslWHfFTD(double var1, double var3) {
      double var5 = this.config.detailPixels * Math.max(var3, 16.0) / Math.max(var1, 1.0);
      int var7 = var5 <= 1.0 ? 0 : Math.min(20, (int)Math.ceil(Math.log(var5) / Math.log(2.0) - 1.0E-9));
      int var8 = 1 << var7;
      if (var8 != this.bestStrideSeen) {
         this.bestStrideSeen = var8;
         ClGzyzFDqt.fDRVDkdPEr = var8;
         SGVulkanite.LOGGER.info("SGVK D0121 {} {}", var7, var8);
      }
   }

   private void mSGhPZAXNw() {
      synchronized (this.tileCacheLock) {
         CJQLlfAXcW var2 = this.tileCache;
         if (var2 != null) {
            var2.save();
            this.retiredCaches.add(var2);
         }

         this.tileCache = null;
         this.tileCacheTried = false;
      }

      if (this.tiles != null) {
         this.tiles.mLouWlVkOw();
      }
   }

   private @Nullable CJQLlfAXcW tileCache() {
      if (this.tileCacheTried) {
         return this.tileCache;
      }

      if (this.generator != null
         || Replay.local(this.minecraft) != null
         || !Replay.active(this.minecraft) && ServerSeed.current(this.minecraft) == null && MultiplayerClient.server() == null) {
         synchronized (this.tileCacheLock) {
            if (!this.tileCacheTried) {
               this.tileCache = this.openTileCache();
               this.tileCacheTried = true;
            }

            return this.tileCache;
         }
      } else {
         return null;
      }
   }

   private @Nullable CJQLlfAXcW openTileCache() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = this.genLevel();
      String var3 = var1 == null && var2 != null ? HiddenWorld.key() : null;
      Path var4 = exploredFolder(this.minecraft, this.level);
      if (fXtlmdaQKX && var4 != null) {
         SGVulkaniteConfig var5 = this.config;
         Multiplayer.Hello var6 = MultiplayerClient.server();
         String var7 = var2 == null && var6 != null && this.generator instanceof CpXfHwNAKQ
            ? "stream-" + var6.version() + "-" + Long.toHexString(this.level.getBiomeManager().biomeZoomSeed) + "-" + MultiplayerClient.terrain()
            : null;
         boolean var8 = var2 != null
            && !CzRShCTCjI.mgcWUMYXrH(var2)
            && (CbZqYuqlcK.reason(var2) != null || WorldgenCompat.standDownReason(var2.dimension()) != null);
         String var9 = var2 == null
            ? (var7 != null ? var7 : "none")
            : (
               var5.visitedOnly
                  ? "visited"
                  : (
                     var8
                        ? "aside"
                        : var5.generator
                           + (CzRShCTCjI.mgcWUMYXrH(var2) ? "-anyway" : "")
                           + (var3 == null ? "" : "-hidden-" + Long.toHexString(HiddenWorld.hash(var3)))
                  )
            );
         String var10 = String.join(
            "|",
            var9 + "-live1",
            var2 == null ? "" : String.valueOf(var2.getSeed()),
            this.minY + "/" + this.maxY,
            String.valueOf(
               List.of(
                  true,
                  var5.detailPixels,
                  var5.seedGenStructures,
                  var5.seedGenTrees,
                  var5.seedGenWaterFeatures,
                  var5.seedGenFoliage,
                  var5.seedGenExactTrees,
                  var5.caves,
                  var5.gpuGeneration(),
                  CNBtxeUJKp.fqaHNYQyZR,
                  false
               )
            ),
            BuiltInRegistries.BLOCK.size() + "/" + Block.BLOCK_STATE_REGISTRY.size(),
            var2 == null ? "" : "rules " + CqbaioZOlu.stamp(),
            mKVSoRyJkW()
         );
         return CJQLlfAXcW.open(var4.resolve("tiles"), var10, this.models, this.biomes, this.level.registryAccess().lookupOrThrow(Registries.BIOME));
      } else {
         return null;
      }
   }

   private static String mKVSoRyJkW() {
      String var0 = buildAndMods;
      if (var0 == null) {
         StringBuilder var1 = new StringBuilder();
         Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append(var1x).append(','));
         Loader.IT.mod("sgvulkanite").ifPresent(var1x -> var1x.origin().forEach(var1xx -> {
            try {
               var1.append(Files.size(var1xx)).append('/').append(Files.getLastModifiedTime(var1xx).toMillis()).append(';');
            } catch (IOException | RuntimeException var3) {
               var1.append(var1xx).append(';');
            }
         }));
         var0 = Integer.toHexString(var1.toString().hashCode());
         buildAndMods = var0;
      }

      return var0;
   }

   private boolean mDCSLOUaaN(long var1, double var3) {
      ChVQZCTouP var5 = this.generator;
      return var5 == null || var5.askData(CuwVFBfMMU.mawNzrERSG(var1), CuwVFBfMMU.mOVzPgZQHi(var1), 1 << CuwVFBfMMU.miQpAOWzgo(var1), var3);
   }

   private void mAzTiPTGOc(long var1) {
      ChVQZCTouP var3 = this.generator;
      if (var3 != null) {
         var3.prefetch(var1);
      }
   }

   private boolean mPwEJGFikF(long var1) {
      ChVQZCTouP var3 = this.generator;
      return var3 == null || var3.prefetchDone(var1);
   }

   public String longSides(int var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder("level " + var1 + ":");
      int var5 = 32 << var1;

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            long var8 = CuwVFBfMMU.mREJRjUjvl(var1, var2 + var6 * var5, var3 + var7 * var5);
            CNBtxeUJKp.NGTdjjJhPb var10 = this.buildTile(var8);
            if (var10 != null) {
               int var11 = CuwVFBfMMU.mawNzrERSG(var8);
               int var12 = CuwVFBfMMU.mOVzPgZQHi(var8);
               int var13 = 1 << var1;
               int[] var14 = var10.translucent();

               for (byte var15 = 0; var15 + 3 < var14.length; var15 += 4) {
                  int var16 = var14[var15 + 2] >>> 14 & 7;
                  int var17 = (var14[var15 + 2] >>> 17 & 31) + 1;
                  int var18 = (var14[var15 + 2] >>> 22 & 31) + 1;
                  if (var16 >= 2 && var17 >= 8) {
                     var4.append(
                        String.format(
                           " [f%d m%d y%d h%d w%d at col %d,%d]",
                           var16,
                           var14[var15 + 3] & 16383,
                           (var14[var15 + 2] & 16383) - 4096,
                           var18,
                           var17,
                           (var14[var15] - var11) / var13,
                           (var14[var15 + 1] - var12) / var13
                        )
                     );
                  }
               }
            }
         }
      }

      return var4.toString();
   }

   public String translucentProbe(int var1, int var2, int var3, int var4) {
      long var5 = CuwVFBfMMU.mREJRjUjvl(var1, var2, var3);
      CNBtxeUJKp.NGTdjjJhPb var7 = this.buildTile(var5);
      if (var7 == null) {
         return "none";
      }

      int var8 = CuwVFBfMMU.mawNzrERSG(var5);
      int var9 = CuwVFBfMMU.mOVzPgZQHi(var5);
      int var10 = 1 << var1;
      TreeMap var11 = new TreeMap();
      TreeMap var12 = new TreeMap();
      int[] var13 = var7.translucent();

      for (byte var14 = 0; var14 + 3 < var13.length; var14 += 4) {
         int var15 = (var13[var14 + 2] & 16383) - 4096;
         if (Math.abs(var15 - var4) <= 3) {
            int var16 = var13[var14 + 2] >>> 14 & 7;
            int var17 = (var13[var14 + 2] >>> 17 & 31) + 1;
            int var18 = (var13[var14 + 2] >>> 22 & 31) + 1;
            int var19 = (var13[var14] - var8) / var10;
            int var20 = (var13[var14 + 1] - var9) / var10;
            boolean var21 = var19 == 0 || var20 == 0 || var19 + (var16 >= 2 && (var16 < 2 || var16 >= 4) ? 1 : var17) >= 32 || var20 >= 31;
            String var22 = "f" + var16 + " y" + var15 + " h" + var18 + " m" + (var13[var14 + 3] & 16383) + " l" + (var13[var14 + 3] >>> 24);
            (var21 ? var11 : var12).merge(var22, 1, Integer::sum);
         }
      }

      return "level " + var1 + " under " + var7.translucentUnder() + " edge " + var11 + " | inner " + var12;
   }

   private void mftHfvWNzu() {
      if (this.apu && fAvuhrAopA > 0) {
         long var1 = System.nanoTime() + 250000000L;

         while (CRGVAdpMFZ.NyZgbJMtzR.moving && this.building.get() >= fAvuhrAopA && System.nanoTime() < var1 && !this.closed) {
            LockSupport.parkNanos(2000000L);
         }
      }
   }

   private CNBtxeUJKp.@Nullable NGTdjjJhPb buildTileTimed(long var1) {
      this.mftHfvWNzu();
      this.building.incrementAndGet();

      try {
         return this.buildTileCounted(var1);
      } finally {
         this.building.decrementAndGet();
      }
   }

   private CNBtxeUJKp.@Nullable NGTdjjJhPb buildTileCounted(long var1) {
      long var3 = System.nanoTime();

      try {
         return this.buildTile(var1);
      } finally {
         this.levelNanos.addAndGet(CuwVFBfMMU.miQpAOWzgo(var1), System.nanoTime() - var3);
         this.levelBuilt.incrementAndGet(CuwVFBfMMU.miQpAOWzgo(var1));
      }
   }

   public long[] structureLayout() {
      return this.generator instanceof CtmDKEAmhZ var1 && var1.terrain().mtlQTWbJjW() != null
         ? new long[]{var1.terrain().mtlQTWbJjW().waiting(), var1.terrain().mtlQTWbJjW().laidOutPlaces(), var1.terrain().mtlQTWbJjW().droppedPlaces()}
         : new long[3];
   }

   public String stuckReport() {
      if (this.tiles == null) {
         return "";
      }

      StringBuilder var1 = new StringBuilder();
      int[] var2 = (int[])this.tiles.stuck.clone();

      for (int var3 = 0; var3 < var2.length; var3++) {
         if (var2[var3] != 0) {
            var1.append(' ').append(CQcLIIrVsI.fYMLCXRukP[var3]).append(' ').append(var2[var3]);
         }
      }

      return var1.length() == 0 ? "none" : var1 + " |" + this.tiles.fOVPGUgHHX;
   }

   public long zoomSkipped() {
      return this.tiles == null ? 0L : this.tiles.ffPrWnEBTt.get();
   }

   public double buildSeconds() {
      long var1 = 0L;

      for (int var3 = 0; var3 < this.levelNanos.length(); var3++) {
         var1 += this.levelNanos.get(var3);
      }

      return var1 / 1.0E9;
   }

   public String levelTimes() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.levelBuilt.length(); var2++) {
         long var3 = this.levelBuilt.get(var2);
         if (var3 > 0L) {
            var1.append(
               String.format(
                  Locale.ROOT, " L%d %d x %.1f = %.0f s", var2, var3, this.levelNanos.get(var2) / 1000000.0 / var3, this.levelNanos.get(var2) / 1.0E9
               )
            );
         }
      }

      return var1.toString();
   }

   private int mOVWmEJBYy(CmsamUmyQE var1, long var2, boolean var4) {
      boolean var5 = true;
      var1.mNczZFpMVv(var2, this.minY, this.maxY);
      this.realChunks.fill(var1);
      var1.edges = this.realChunks::runsInto;

      try {
         if (!var1.mabHGKoCOU() && !var4) {
            if (this.generator == null && this.setup.isAlive()) {
               return 2;
            }

            if (!this.generator().ready(var1)) {
               return 3;
            }

            NRdwrsPYnI.takeMissed();
            this.generator().generate(var1, this.models, this.biomes);
            if (!this.generator().lastComplete()) {
               var5 = false;
            }

            if (NRdwrsPYnI.takeMissed()) {
               var5 = false;
            }
         } else {
            ChVQZCTouP var6 = this.generator;
            if (var6 != null) {
               var6.forget(var2);
            }
         }
      } catch (RuntimeException var8) {
         int var7 = this.failedFills.merge(var2, 1, Integer::sum);
         if (var7 <= 3) {
            SGVulkanite.LOGGER.warn("Generating {} failed, trying again ({} of {})", new Object[]{CuwVFBfMMU.mHaqqLmRgt(var2), var7, 3, var8});
            return 2;
         }

         SGVulkanite.LOGGER.warn("Generating {} failed", CuwVFBfMMU.mHaqqLmRgt(var2), var8);
         var5 = false;
      }

      var1.finish();
      return var5 ? 0 : 1;
   }

   private int mJIyLsQTJx(long var1) {
      ExoticWorldsCompat.Loop var3 = this.loop;
      if (var3 == null) {
         return 0;
      }

      int var4 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var1));
      int var5 = CuwVFBfMMU.mawNzrERSG(var1);
      int var6 = CuwVFBfMMU.mOVzPgZQHi(var1);
      boolean var7 = var3.widthX() == 0 || var5 >= var3.minX() && var5 + var4 <= var3.minX() + var3.widthX();
      boolean var8 = var3.widthZ() == 0 || var6 >= var3.minZ() && var6 + var4 <= var3.minZ() + var3.widthZ();
      if (var7 && var8) {
         return 0;
      }

      boolean var9 = var7 || var3.widthX() % var4 == 0 && Math.floorMod(var3.minX(), var4) == 0;
      boolean var10 = var8 || var3.widthZ() % var4 == 0 && Math.floorMod(var3.minZ(), var4) == 0;
      return var9 && var10 ? 1 : 2;
   }

   private long mFnQjLszEV(long var1) {
      int var3 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var4 = CuwVFBfMMU.widthBlocks(var3);
      return CuwVFBfMMU.mFoFIpMatv(
         var3, Math.floorDiv(this.loop.foldX(CuwVFBfMMU.mawNzrERSG(var1)), var4), Math.floorDiv(this.loop.foldZ(CuwVFBfMMU.mOVzPgZQHi(var1)), var4)
      );
   }

   private int myBVibhRgs(CmsamUmyQE var1, long var2, boolean var4) {
      ExoticWorldsCompat.Loop var5 = this.loop;
      int var6 = CuwVFBfMMU.miQpAOWzgo(var2);
      int var7 = 1 << var6;
      int var8 = CuwVFBfMMU.widthBlocks(var6);
      var1.mNczZFpMVv(var2, this.minY, this.maxY);
      HashMap var9 = new HashMap();
      boolean var10 = true;

      for (int var11 = 0; var11 < 32; var11++) {
         for (int var12 = 0; var12 < 32; var12++) {
            int var13 = var5.foldX(var1.fHkdkoLqPE + var12 * var7);
            int var14 = var5.foldZ(var1.frKRHudmzb + var11 * var7);
            long var15 = CuwVFBfMMU.mFoFIpMatv(var6, Math.floorDiv(var13, var8), Math.floorDiv(var14, var8));
            CmsamUmyQE var17 = (CmsamUmyQE)var9.get(var15);
            if (var17 == null) {
               var17 = this.loopSources.get(var15);
               if (var17 == null) {
                  var17 = new CmsamUmyQE();
                  int var18 = this.mOVWmEJBYy(var17, var15, var4);
                  if (var18 == 2 || var18 == 3) {
                     return var18;
                  }

                  if (var18 == 0) {
                     this.loopSources.put(var15, var17);
                  } else {
                     var10 = false;
                  }
               }

               var9.put(var15, var17);
            }

            var1.mGulNxfABu(var17, var17.mhypWPXUdW(var13, var14), var11 << 5 | var12);
         }
      }

      var1.finish();
      return var10 ? 0 : 1;
   }

   private CNBtxeUJKp.@Nullable NGTdjjJhPb buildTile(long var1) {
      if (this.closed) {
         return null;
      }

      long var3 = System.nanoTime();
      CNBtxeUJKp var5 = this.meshers.get();
      long var6 = this.realChunks.stamp(CuwVFBfMMU.mawNzrERSG(var1), CuwVFBfMMU.mOVzPgZQHi(var1), 1 << CuwVFBfMMU.miQpAOWzgo(var1));
      long var8 = System.nanoTime();
      this.stampNanos.addAndGet(var8 - var3);
      boolean var10 = CMgnelgVHr.onlyReal;
      CJQLlfAXcW var11 = var6 != Long.MIN_VALUE && !var10 ? this.tileCache() : null;
      if (var11 != null && this.generator instanceof CtmDKEAmhZ) {
         int var12 = ClGzyzFDqt.mjjrEJeatd(1 << CuwVFBfMMU.miQpAOWzgo(var1));
         int var13 = CuwVFBfMMU.miQpAOWzgo(var1) == 0 ? 2 : 0;
         if (var12 != var13) {
            var6 ^= (var12 + 1) * -7046029254386353131L;
         }
      }

      if (var11 != null) {
         CNBtxeUJKp.NGTdjjJhPb var24 = var11.read(var1, var5.mItRqPNfCu(), var6);
         this.cacheReadNanos.addAndGet(System.nanoTime() - var8);
         if (var24 != null) {
            ChVQZCTouP var27 = this.generator;
            if (var27 != null) {
               var27.forget(var1);
            }

            this.cacheHits.incrementAndGet();
            if (this.generator instanceof CtmDKEAmhZ var28 && var28.exactAt(CuwVFBfMMU.miQpAOWzgo(var1))) {
               CQcLIIrVsI.mFLdYwcTRD(false);
            }

            return var24;
         }
      }

      CmsamUmyQE var25 = this.buffers.get();
      int var26 = this.mJIyLsQTJx(var1);
      int var14 = var26 == 2 ? this.myBVibhRgs(var25, var1, var10) : this.mOVWmEJBYy(var25, var26 == 1 ? this.mFnQjLszEV(var1) : var1, var10);
      if (var14 == 2) {
         return CQcLIIrVsI.feMvEBnjee;
      }

      if (var14 == 3) {
         return CQcLIIrVsI.fEfEaPAZGp;
      }

      if (var14 == 1) {
         var11 = null;
      }

      if (var26 == 1) {
         var25.myJuKlBXlz(var1);
      }

      long var15 = System.nanoTime();
      CAAbNRWDTB.NvweAHWFRA var17 = meshCheck;
      CmsamUmyQE var18 = null;
      if (var17 != null) {
         var18 = new CmsamUmyQE();
         var18.myyBIMiQMA(var25);
      }

      boolean var19 = !(this.generator instanceof CnGVsaJpEC var20 && var20.isFlat());
      var25.mGsxfEKdKp(Math.min(var25.frSateMnxE, 16), this.models, var19);
      CNBtxeUJKp.NGTdjjJhPb var30 = var5.mesh(var1, var25);
      if (var17 != null) {
         var17.check(var18, var19, var25, var30, this.models, var5.mItRqPNfCu(), this.config.detailPixels);
      }

      if (var11 != null) {
         var11.mGFVwIXkaW(var30, var5.mItRqPNfCu(), var6);
      }

      long var31 = System.nanoTime();
      this.generateNanos.addAndGet(var15 - var3);
      this.buildNanos.addAndGet(var31 - var3);
      this.builds.incrementAndGet();
      int var23 = CuwVFBfMMU.miQpAOWzgo(var1);
      this.levelBuilds.incrementAndGet(var23);
      this.levelGenerate.addAndGet(var23, var15 - var3);
      this.levelMesh.addAndGet(var23, var31 - var15);
      return var30;
   }

   public CNFwdzIlkO models() {
      return this.models;
   }

   public Registry<Biome> biomeRegistry() {
      return this.level.registryAccess().lookupOrThrow(Registries.BIOME);
   }

   public CvxQqsAFwj biomes() {
      return this.biomes;
   }

   public ResourceKey<Level> dimension() {
      return this.level.dimension();
   }

   public void loadedBefore() {
      if (this.minecraft.player != null) {
         this.loadedAround(this.minecraft.player.chunkPosition().x(), this.minecraft.player.chunkPosition().z());
      }
   }

   public void loadedAround(int var1, int var2) {
      int var3 = Math.max(this.minecraft.options.getEffectiveRenderDistance(), (Integer)this.minecraft.options.renderDistance().get()) + 3;

      for (int var4 = var1 - var3; var4 <= var1 + var3; var4++) {
         for (int var5 = var2 - var3; var5 <= var2 + var3; var5++) {
            LevelChunk var6 = this.level.getChunkSource().getChunk(var4, var5, false);
            if (var6 != null) {
               this.onChunkLoaded(var6);
            }
         }
      }
   }

   public void onChunkLoaded(LevelChunk var1) {
      if (this.generator != null && this.generator != ChVQZCTouP.NONE && Replay.local(this.minecraft) == null && SharedWorldgen.key() == null) {
         ServerLevel var2 = HiddenWorld.level(this.level.dimension());
         if (var2 != null) {
            SeedCheck.chunkLoaded(var1, var2, this.generator instanceof CtmDKEAmhZ var3 ? var3 : null);
         }
      }

      this.maskDirty = true;
      this.loadedAt.put(var1.getPos().pack(), Util.getMillis());
      this.touchChunk(var1.getPos().x(), var1.getPos().z());
   }

   private boolean mmFikDlCXZ(LevelChunk var1) {
      return this.level.getLightEngine().lightOnInColumn(SectionPos.asLong(var1.getPos().x(), 0, var1.getPos().z()));
   }

   public void chunkLeaving(LevelChunk var1) {
      this.beams.read(var1, true);
      long var2 = var1.getPos().pack();
      if (this.touched.containsKey(var2)) {
         this.touched.remove(var2);
         this.firstTouched.remove(var2);
         this.touchedChunks.remove(var2);
         if (this.mmFikDlCXZ(var1)) {
            this.realChunks.capture(var1);
         }
      }
   }

   public void touchChunk(int var1, int var2) {
      long var3 = ChunkPos.pack(var1, var2);
      if (!this.touchedChunks.containsKey(var3)) {
         LevelChunk var5 = this.level.getChunkSource().getChunk(var1, var2, ChunkStatus.FULL, false);
         if (var5 == null) {
            return;
         }

         this.touchedChunks.put(var3, var5);
      }

      long var7 = Util.getMillis();
      this.touched.put(var3, var7);
      this.firstTouched.putIfAbsent(var3, var7);
   }

   private void mVNykZMkuc(long var1) {
      if (!this.touched.isEmpty()) {
         int var3 = 0;
         ObjectIterator var4 = this.touched.long2LongEntrySet().fastIterator();

         while (var4.hasNext() && var3 < 64) {
            it.unimi.dsi.fastutil.longs.Long2LongMap.Entry var5 = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)var4.next();
            long var6 = var5.getLongKey();
            if (var1 - var5.getLongValue() >= 1000L || var1 - this.firstTouched.get(var6) >= 10000L) {
               LevelChunk var8 = (LevelChunk)this.touchedChunks.get(var6);
               if (var8 == null || this.mmFikDlCXZ(var8)) {
                  var4.remove();
                  this.firstTouched.remove(var6);
                  this.touchedChunks.remove(var6);
                  if (var8 != null) {
                     this.realChunks.capture(var8);
                     var3++;
                  }
               }
            }
         }
      }
   }

   private void mRXgEuOPsF(long var1) {
      if (this.slowSaid || this.minecraft.player == null || this.generator == null || this.builds.get() > 0L || this.queuedTiles() == 0) {
         this.slowSince = 0L;
      } else if (this.slowSince == 0L) {
         this.slowSince = var1;
      } else if (var1 - this.slowSince >= 60000L) {
         this.slowSaid = true;
         String var3 = null;

         label65:
         for (Entry var5 : Thread.getAllStackTraces().entrySet()) {
            if (((Thread)var5.getKey()).getName().startsWith("SGVulkanite worker")) {
               StackTraceElement[] var6 = (StackTraceElement[])var5.getValue();
               int var7 = var6.length;
               int var8 = 0;

               while (true) {
                  if (var8 < var7) {
                     StackTraceElement var9 = var6[var8];
                     String var10 = var9.getClassName();
                     if (var10.startsWith("java.")
                        || var10.startsWith("jdk.")
                        || var10.startsWith("sun.")
                        || var10.startsWith("mobius.sgvulkanite.")
                        || var10.startsWith("mobius.seedgen.")
                        || var10.startsWith("net.minecraft.")
                        || var10.startsWith("com.mojang.")
                        || var10.startsWith("it.unimi.")) {
                        var8++;
                        continue;
                     }

                     var3 = var10;
                  }

                  if (var3 != null) {
                     break label65;
                  }
                  break;
               }
            }
         }

         String var11 = "SGVulkanite: No LOD tile finished in a minute, the terrain of this world is slow to compute far out"
            + (var3 == null ? "" : " (" + var3 + ")")
            + ". The LODs appear once it is done.";
         SGVulkanite.LOGGER.warn(var11);
         this.minecraft.player.sendSystemMessage(Component.literal(var11));
      }
   }

   public String beamsInfo() {
      return this.beamCount + " sections drawn, " + this.beams.count() + " beacons known";
   }

   private void mPGKSgVKuo() {
      if (this.minecraft.player != null) {
         int var1 = this.minecraft.player.chunkPosition().x();
         int var2 = this.minecraft.player.chunkPosition().z();
         int var3 = this.minecraft.options.getEffectiveRenderDistance() + 2;

         for (int var4 = var1 - var3; var4 <= var1 + var3; var4++) {
            for (int var5 = var2 - var3; var5 <= var2 + var3; var5++) {
               LevelChunk var6 = this.level.getChunkSource().getChunk(var4, var5, false);
               if (var6 != null) {
                  this.beams.read(var6, false);
               }
            }
         }
      }
   }

   private void mqoGNnhsFd(int var1, int var2, int var3, int var4, int var5) {
      if (this.beamCount * 4 + 4 > this.beamTexels.length) {
         this.beamTexels = Arrays.copyOf(this.beamTexels, this.beamTexels.length * 2);
      }

      int var6 = this.beamCount++ * 4;
      this.beamTexels[var6] = var1;
      this.beamTexels[var6 + 1] = Math.clamp(var2 + 4096, 0, 8191) | Math.clamp(var4, 0, 8191) << 13;
      this.beamTexels[var6 + 2] = var3;
      this.beamTexels[var6 + 3] = var5;
   }

   private void myNxkGImLG(CQcLIIrVsI var1) {
      long var2 = Util.getMillis();
      if (!this.leaving.isEmpty() && this.minecraft.player != null && var2 - this.leavingCheckedAt >= 100L) {
         this.leavingCheckedAt = var2;
         int var4 = this.minecraft.player.chunkPosition().x();
         int var5 = this.minecraft.player.chunkPosition().z();
         int var6 = this.minecraft.options.getEffectiveRenderDistance() - 1;
         LongIterator var7 = this.leaving.iterator();

         while (var7.hasNext()) {
            long var8 = var7.nextLong();
            int var10 = ChunkPos.getX(var8);
            int var11 = ChunkPos.getZ(var8);
            if (Math.max(Math.abs(var10 - var4), Math.abs(var11 - var5)) >= var6) {
               var7.remove();
               this.remakeCounts[0]++;
               var1.mkNQMWodqN(var10, var11);
            }
         }
      }
   }

   private boolean mWzCozIdnu(long var1) {
      return this.level != null && this.level.getChunkSource().getChunk(ChunkPos.getX(var1), ChunkPos.getZ(var1), ChunkStatus.FULL, false) != null;
   }

   private boolean mMRbztrfTh(long var1, byte var3) {
      if (!fmejWpmpHs || this.tiles == null) {
         return false;
      } else if (this.mWzCozIdnu(var1)) {
         this.held.put(var1, (byte)Math.max(var3, this.held.get(var1)));
         this.heldChanges++;
         return true;
      } else if (this.held.containsKey(var1)) {
         this.held.put(var1, (byte)Math.max(var3, this.held.get(var1)));
         this.mRYCgCGCgx(this.tiles, var1);
         return true;
      } else {
         return false;
      }
   }

   private void mRYCgCGCgx(CQcLIIrVsI var1, long var2) {
      byte var4 = this.held.remove(var2);
      this.heldUnloadedAt.remove(var2);
      this.leaving.remove(var2);
      this.heldReleased++;
      this.remakeCounts[0]++;
      int var5 = ChunkPos.getX(var2);
      int var6 = ChunkPos.getZ(var2);
      if (var4 == 2) {
         var1.mkNQMWodqN(var5, var6);
      } else {
         var1.mpXFGmsOlO(var5, var6, 0, 0, 8);
      }
   }

   private void mrrDcvAdQS(CQcLIIrVsI var1, long var2) {
      if (!this.held.isEmpty() && var2 - this.heldCheckedAt >= 100L) {
         this.heldCheckedAt = var2;
         boolean var4 = this.realChunks.waitingCaptures() > 0;
         LongArrayList var5 = null;
         LongIterator var6 = this.held.keySet().iterator();

         while (var6.hasNext()) {
            long var7 = (Long)var6.next();
            if (this.mWzCozIdnu(var7)) {
               this.heldUnloadedAt.remove(var7);
            } else {
               long var9 = this.heldUnloadedAt.getOrDefault(var7, Long.MIN_VALUE);
               if (var9 == Long.MIN_VALUE) {
                  this.heldUnloadedAt.put(var7, var2);
                  var9 = var2;
               }

               if (!this.touched.containsKey(var7) && (!var4 || var2 - var9 >= 5000L)) {
                  if (var5 == null) {
                     var5 = new LongArrayList();
                  }

                  var5.add(var7);
               }
            }
         }

         if (var5 != null) {
            for (int var11 = 0; var11 < var5.size(); var11++) {
               this.mRYCgCGCgx(var1, var5.getLong(var11));
            }
         }
      }
   }

   public String lightAudit(int var1) {
      LocalPlayer var2 = this.minecraft.player;
      if (var2 == null) {
         return "no player";
      }

      int var3 = 0;
      ObjectIterator var4 = this.touchedChunks.values().iterator();

      while (var4.hasNext()) {
         LevelChunk var5 = (LevelChunk)var4.next();
         var3 += this.mmFikDlCXZ(var5) ? 1 : 0;
      }

      return this.realChunks.lightAudit(this.level, var2.chunkPosition().x(), var2.chunkPosition().z(), var1)
         + " | pending "
         + this.touched.size()
         + " ("
         + var3
         + " lit)";
   }

   public @Nullable String exploredCell(int var1, int var2, int var3) {
      return this.realChunks.cell(var1, var2, var3);
   }

   public String exploredProbe(int var1, int var2) {
      return this.realChunks.probe(var1, var2);
   }

   public int waitingCaptures() {
      return this.realChunks.waitingCaptures();
   }

   public String realGenStatus() {
      return (this.realGen == null ? "real chunks off" : this.realGen.status())
         + " | store "
         + this.realChunks.storeStats()
         + " | tiles queued "
         + this.queuedTiles();
   }

   public int[] realCoverage(int var1, int var2, int var3) {
      byte var4 = 0;
      int var5 = 0;

      for (int var6 = -var3; var6 <= var3; var6++) {
         for (int var7 = -var3; var7 <= var3; var7++) {
            if (var6 * var6 + var7 * var7 <= var3 * var3) {
               var5++;
               var4 += this.realChunks.has(var1 + var6, var2 + var7) ? 1 : 0;
            }
         }
      }

      return new int[]{var4, var5};
   }

   public int[] leftChunk(int var1, int var2) {
      long var3 = this.realChunks.storedAt(var1, var2);
      if (var3 < 0L && this.realChunks.has(var1, var2)) {
         var3 = 0L;
      }

      return var3 >= 0L && this.tiles != null ? this.tiles.muSibsiJnE(var1 * 16 + 8, var2 * 16 + 8, var3) : new int[]{-1, 0};
   }

   public int[] realShown(int var1, int var2, int var3) {
      byte var4 = 0;
      byte var5 = 0;

      for (int var6 = -var3; var6 <= var3; var6++) {
         for (int var7 = -var3; var7 <= var3; var7++) {
            if (var6 * var6 + var7 * var7 <= var3 * var3) {
               var4 += this.realChunks.has(var1 + var6, var2 + var7) ? 1 : 0;
               var5 += this.realChunks.shows(var1 + var6, var2 + var7) ? 1 : 0;
            }
         }
      }

      return new int[]{var4, var5};
   }

   public String realCoverageMap(int var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder();

      for (int var5 = -var3; var5 <= var3; var5 += 4) {
         var4.append('\n');

         for (int var6 = -var3; var6 <= var3; var6 += 4) {
            byte var7 = 0;
            int var8 = 0;

            for (int var9 = var6; var9 < var6 + 4; var9++) {
               for (int var10 = var5; var10 < var5 + 4; var10++) {
                  if (var9 * var9 + var10 * var10 <= var3 * var3) {
                     var8++;
                     var7 += this.realChunks.has(var1 + var9, var2 + var10) ? 1 : 0;
                  }
               }
            }

            var4.append((char)(var8 == 0 ? ' ' : (var7 == var8 ? '#' : (var7 == 0 ? '.' : '+'))));
         }
      }

      return var4.toString();
   }

   public int realGenerated() {
      return this.realGen == null ? -1 : this.realGen.mcsivXviGa();
   }

   public int savedRegions() {
      return this.realChunks.savedRegions();
   }

   private CeBZoWXXxt.@Nullable NanNkmMaEG importContext() {
      Path var1 = exploredFolder(this.minecraft, this.level);
      if (var1 != null && this.config.saveExplored) {
         IntegratedServer var2 = Replay.local(this.minecraft);
         Path var3 = var2 == null ? null : var2.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
         return new CeBZoWXXxt.NanNkmMaEG(this.minecraft, this.level, this.realChunks, var1, var3);
      } else {
         return null;
      }
   }

   public Component startImport(CAAbNRWDTB.NDibymkdPA var1) {
      CvzwRtBnYg var2 = this.importJob;
      if (var2 != null && var2.running()) {
         return Component.literal("SGVulkanite: Already importing, " + var2.status() + " (/sgvulkanite import cancel stops it)");
      }

      CeBZoWXXxt.NanNkmMaEG var3 = this.importContext();
      if (var3 == null) {
         return Component.literal("SGVulkanite: Explored chunks are not saved here, nothing to import into. Turn on Save explored chunks first.");
      }

      CvzwRtBnYg var4;
      try {
         var4 = var1.start(var3);
      } catch (IOException | RuntimeException var6) {
         return Component.literal("SGVulkanite: " + (var6.getMessage() == null ? var6.toString() : var6.getMessage()));
      }

      if (var4 == null) {
         return Component.literal("SGVulkanite: Nothing to import there.");
      }

      if (this.minecraft.player != null) {
         var4.around(this.minecraft.player.getBlockX(), this.minecraft.player.getBlockZ());
      }

      this.importJob = var4;
      this.importAnnounced = false;
      Thread var5 = new Thread(var4, "SGVulkanite import");
      var5.setDaemon(true);
      var5.setPriority(1);
      var5.start();
      return Component.literal(
         "SGVulkanite: Importing " + var4.what() + " into " + this.level.dimension().identifier() + ", /sgvulkanite import status shows the progress"
      );
   }

   public Component importList() {
      CeBZoWXXxt.NanNkmMaEG var1 = this.importContext();
      return (Component)(var1 == null
         ? Component.literal("SGVulkanite: Explored chunks are not saved here, nothing to import into. Turn on Save explored chunks first.")
         : CeBZoWXXxt.list(var1));
   }

   public boolean importing() {
      CvzwRtBnYg var1 = this.importJob;
      return var1 != null && var1.running();
   }

   public void saveExplored() {
      this.realChunks.save();
   }

   public String importStatus() {
      CvzwRtBnYg var1 = this.importJob;
      return var1 == null ? "SGVulkanite: No import running." : "SGVulkanite import: " + var1.status();
   }

   public String cancelImport() {
      CvzwRtBnYg var1 = this.importJob;
      if (var1 != null && var1.running()) {
         var1.cancel();
         return "SGVulkanite: Import cancelled, what was imported so far stays.";
      } else {
         return "SGVulkanite: No import running.";
      }
   }

   private void mOwxzUkENC() {
      ClientPacketListener var1 = this.minecraft.getConnection();
      if (this.minecraft.player != null && var1 != null && fvqqMDlnxd.get() != var1) {
         fvqqMDlnxd = new WeakReference<>(var1);
         String var2 = null;

         for (GarbageCollectorMXBean var4 : ManagementFactory.getGarbageCollectorMXBeans()) {
            String var5 = var4.getName();
            if (var5.startsWith("ZGC") || var5.startsWith("Shenandoah")) {
               return;
            }

            if (var2 == null) {
               var2 = var5.split(" ")[0];
            }
         }

         String var6 = Runtime.version().feature() < 23 ? "-XX:+UseZGC -XX:+ZGenerational" : "-XX:+UseZGC";
         this.minecraft
            .player
            .sendSystemMessage(
               Component.literal("SGVulkanite: Java uses the " + (var2 == null ? "default" : var2) + " garbage collector, which causes stutters. Adding ")
                  .append(
                     Component.literal(var6)
                        .withStyle(
                           var1x -> var1x.withColor(ChatFormatting.GOLD)
                              .withUnderlined(true)
                              .withClickEvent(new CopyToClipboard(var6))
                              .withHoverEvent(new ShowText(Component.literal("Click to copy")))
                        )
                  )
                  .append(" to the Java arguments in your launcher is recommended.")
            );
      }
   }

   private void mpLyDzpxyA() {
      if (this.realGen != null && !this.config.realGenerationNoticed && this.minecraft.player != null && !WorldgenMixins.C2ME) {
         this.config.realGenerationNoticed = true;
         this.config.save();
         this.minecraft
            .player
            .sendSystemMessage(
               Component.literal("Realgen activated: Install ")
                  .append(
                     Component.literal("C2ME")
                        .withStyle(
                           var0 -> var0.withColor(ChatFormatting.GREEN)
                              .withUnderlined(true)
                              .withClickEvent(new OpenUrl(URI.create("https://modrinth.com/mod/c2me-fabric")))
                        )
                  )
                  .append(" for the smoothest experience.")
            );
      }
   }

   private void mVwaolzvzu() {
      if (!this.config.slipstreamNoticed && this.minecraft.player != null && fjMJxTbBuC && !Loader.IT.isModLoaded("slipstream")) {
         this.config.slipstreamNoticed = true;
         this.config.save();
         this.minecraft
            .player
            .sendSystemMessage(
               Component.literal("SGVulkanite: On a Mac, installing ")
                  .append(
                     Component.literal("Slipstream")
                        .withStyle(
                           var0 -> var0.withColor(ChatFormatting.GREEN)
                              .withUnderlined(true)
                              .withClickEvent(new OpenUrl(URI.create("https://modrinth.com/mod/slipstream")))
                        )
                  )
                  .append(" is recommended for a much higher frame rate.")
            );
      }
   }

   private @Nullable Path openMark() {
      Path var1 = exploredFolder(this.minecraft, this.level);
      return var1 != null && var1.getParent() != null && var1.getParent().getParent() != null ? var1.getParent().getParent().resolve("open.time") : null;
   }

   private void muBKzSOlbn() {
      Path var1 = this.openMark();
      if (var1 != null && this.config.saveExplored) {
         try {
            Files.createDirectories(var1.getParent());
            Files.writeString(var1, Long.toString(System.currentTimeMillis()));
         } catch (IOException | RuntimeException var3) {
            SGVulkanite.LOGGER.debug("Could not mark the world open", var3);
         }
      }
   }

   private long mWaVMGevLx() {
      if (Boolean.getBoolean("sgvulkanite.noopenmark")) {
         return 0L;
      }

      Path var1 = this.openMark();

      try {
         return var1 == null ? 0L : Long.parseLong(Files.readString(var1).trim());
      } catch (IOException | RuntimeException var3) {
         return 0L;
      }
   }

   private void mfquqvqqgE() {
      this.importsOffered = true;
      CeBZoWXXxt.NanNkmMaEG var1 = this.importContext();
      if (var1 != null && this.minecraft.player != null) {
         try {
            MutableComponent var2 = Component.empty();
            ArrayList var3 = new ArrayList();

            try {
               CvzwRtBnYg var4 = CeBZoWXXxt.voxyHere(var1, null);
               if (!var4.importedBefore()) {
                  var2.append(" ").append(CeBZoWXXxt.mDTnOzpsqA("[Import Voxy LODs]", "/sgvulkanite import voxy"));
                  var3.add("Voxy LODs");
               }
            } catch (IOException var15) {
            }

            try {
               CvzwRtBnYg var17 = CeBZoWXXxt.dh(var1, null);
               if (!var17.importedBefore()) {
                  var2.append(" ").append(CeBZoWXXxt.mDTnOzpsqA("[Import DH LODs]", "/sgvulkanite import dh"));
                  var3.add("Distant Horizons LODs");
               }
            } catch (IOException var14) {
            }

            CvzwRtBnYg var18 = CeBZoWXXxt.thisWorld(var1);
            IntegratedServer var5 = Replay.local(this.minecraft);
            long var6 = var5 == null ? this.level.getGameTime() : var5.overworld().getGameTime();
            if (var18 != null && var1.world() != null && var6 >= 1200L) {
               long var8 = CRXqmwWauI.mZbdsyVghi(CRXqmwWauI.mSCCXRtPKB(var1.world(), this.level.dimension()), this.startedMillis);
               long var10 = this.mWaVMGevLx();
               long var12 = Math.max(Math.max(CRXqmwWauI.mnlzIDJFjE(var1.explored(), this.startedMillis), var18.importedAt()), var10);
               if (var8 > 0L && (!var18.importedBefore() && !this.exploredBefore && var10 == 0L || var8 > var12 + 180000L)) {
                  var2.append(" ").append(CeBZoWXXxt.mDTnOzpsqA("[Import world chunks]", "/sgvulkanite import world"));
                  var3.add(
                     !var18.importedBefore() && !this.exploredBefore ? "chunks saved before SGVulkanite was installed" : "chunks changed without SGVulkanite"
                  );
               }
            }

            if (var3.isEmpty()) {
               return;
            }

            this.minecraft
               .player
               .sendSystemMessage(
                  Component.literal("SGVulkanite: " + this.level.dimension().identifier() + " has " + String.join(" and ", var3) + ".")
                     .append(var2)
                     .append(" ")
                     .append(CeBZoWXXxt.mDTnOzpsqA("[More]", "/sgvulkanite import list"))
               );
         } catch (RuntimeException var16) {
            SGVulkanite.LOGGER.warn("Could not look for things to import", var16);
         }
      }
   }

   public void renderView(LevelRenderState var1, GpuBufferSlice var2) {
      CameraRenderState var3 = var1.cameraRenderState;
      if (PORTAL_VIEWS
         && !this.closed
         && !paused
         && drawing
         && (this.side || this.renderer != null && this.tiles != null)
         && var3.initialized
         && var3.projectionMatrix != null
         && var3.viewRotationMatrix != null
         && this.viewsThisFrame < (this.side ? 1 : 2)
         && (PACK_VIEWS || !ShaderPacks.inUse())) {
         CAAbNRWDTB.View var4 = this.views[this.viewsThisFrame];
         if (var4 == null) {
            var4 = this.views[this.viewsThisFrame] = new CAAbNRWDTB.View();
         }

         this.viewsThisFrame++;
         if (var4.ftexMikCKy == null) {
            var4.ftexMikCKy = new CvRHpTQXHG(this.config.gpuMemory(), this.minY, this.maxY);
            if (this.side) {
               this.renderer = var4.ftexMikCKy;
            } else {
               var4.ftexMikCKy.shareAtlas(this.renderer);
            }

            var4.tiles = new CQcLIIrVsI(
               this.workers, this.threads, this::buildTileTimed, this::mAzTiPTGOc, this::mPwEJGFikF, this::mDCSLOUaaN, var4.ftexMikCKy, this.minY, this.maxY
            );
            if (this.side) {
               var4.tiles.myuRyhKKDj(this::mWOavjOynW);
            }

            var4.tiles.mUNpzNjRKI(this::mQHWNPpuqN);
            var4.tiles.mYzvrIKckd(this::mfisMGMgDU);
            viewsMade++;
            SGVulkanite.LOGGER.info("SGVulkanite: A view inside the frame (a portal) gets LODs of its own.");
         }

         var4.fLScyjavXr = System.nanoTime();
         viewFrames++;
         CvRHpTQXHG var5 = var4.ftexMikCKy;
         CQcLIIrVsI var6 = var4.tiles;
         this.viewDrawn = var5;
         var5.beginFrame();
         var5.setAmbientOcclusion(this.config.ambientOcclusion);
         var5.setQuality(this.config.detailPixels);
         var5.setHalfSize(this.renderer.halfSize());
         var5.setEdgeSmoothing(this.config.edgeSmoothing);
         var5.syncTables(this.models, this.biomes, this.faceTiles);
         Matrix4f var7 = var3.projectionMatrix;
         Matrix4f var8 = new Matrix4f(var7).mul(var3.viewRotationMatrix);
         double var9 = CQVjfwLfYK.scale(this.minecraft);
         double var11 = var7.m11() * this.minecraft.getWindow().getHeight() * 0.5 * var9;
         double var13 = this.minecraft.getWindow().getHeight() * 0.5 * var9 / Math.tan(Math.toRadians(70.0) * 0.5);
         WorldBorder var15 = this.level.getWorldBorder();
         double var16 = this.config.distanceChunks > 0 ? this.config.distanceChunks * 16.0 : Double.POSITIVE_INFINITY;
         if (SGVulkanite.letItRip) {
            var6.mpfXRSCuOn(-1.0737418E9F, -1.0737418E9F, 1.0737418E9F, 1.0737418E9F);
         } else {
            var6.mpfXRSCuOn(var15.getMinX(), var15.getMinZ(), var15.getMaxX(), var15.getMaxZ());
         }

         if (this.areaBox != null) {
            var6.mVgiKpNiTO(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
            var16 = Double.POSITIVE_INFINITY;
         } else {
            var6.mVgiKpNiTO(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
         }

         if (this.side) {
            this.mxSdqmQCUE(var3.pos.x, var3.pos.y, var3.pos.z);
            this.moqcxoQWpN(var6, Util.getMillis());
         }

         var5.setVanillaMask(this.mask, this.maskOriginX, this.maskOriginZ, this.maskHash);
         var5.setVanillaFade(this.mask, this.maskWrites);
         double var18 = this.minecraft.options.getEffectiveRenderDistance() * 16.0;
         ChVQZCTouP var20 = this.generator;
         if (var20 != null) {
            var6.mQvpYpOKGT(var20.queueDepth(this.threads));
         }

         var6.mEkmNUxOpT(SGVulkanite.fogSpherical(), SGVulkanite.fogCylindrical());
         double var21 = var3.pos.x;
         double var23 = var3.pos.y;
         double var25 = var3.pos.z;
         var6.mVjWkgIBpV(
            var21,
            var23,
            var25,
            var8,
            var11,
            var13,
            var16,
            var18,
            this.config.detailPixels,
            this.config.uploadBudget() * 1024L * 1024L,
            (int)Math.round(this.minecraft.getWindow().getWidth() * var9),
            (int)Math.round(this.minecraft.getWindow().getHeight() * var9)
         );
         if (var20 != null) {
            var20.pump();
         }

         var5.flushUploads();
         var5.modelDraws(var6.mjhDzdQmzl());
         var5.beams(this.beamTexels, 0);
         float var27 = CvRHpTQXHG.depthScale;
         CvRHpTQXHG.depthScale = 1.0F;

         try {
            CvRHpTQXHG.NoNEoQlwsY var28 = new CvRHpTQXHG.NoNEoQlwsY(
               var3.viewRotationMatrix, var8, var21, var23, var25, this.maskOriginX, this.maskOriginZ, false, var21, var23, var25
            );
            var5.draw(var28, var6.mYQHJchdMt(), var6.mJxHNmgfku(), var6.mqdgHeWNiz(), var2, var6.fyIYaRwzam);
            viewTrace = "opaque "
               + var6.mYQHJchdMt().size()
               + " translucent "
               + var6.mqdgHeWNiz().size()
               + " at "
               + (int)var21
               + " "
               + (int)var23
               + " "
               + (int)var25
               + " half "
               + var5.halfSize()
               + " fog "
               + SGVulkanite.fogTrace;
            viewTraces.put(
               this.level.dimension().identifier().getPath(),
               "opaque " + var6.mYQHJchdMt().size() + " at " + (int)var21 + " " + (int)var23 + " " + (int)var25 + " frame " + viewFrames
            );
         } finally {
            CvRHpTQXHG.depthScale = var27;
         }
      }
   }

   private void mxSdqmQCUE(double var1, double var3, double var5) {
      byte var7 = 64;
      int var8 = Mth.floor(var1) >> 4;
      int var9 = Mth.floor(var5) >> 4;
      long var10 = Util.getMillis();
      if (this.maskDirty || var8 - var7 != this.maskOriginX || var9 - var7 != this.maskOriginZ || var10 - this.sideMaskAt >= 250L) {
         this.maskDirty = false;
         this.sideMaskAt = var10;
         this.maskOriginX = var8 - var7;
         this.maskOriginZ = var9 - var7;
         ClientChunkCache var12 = this.level.getChunkSource();
         int var13 = PortalLayer.renderDistance(this.minecraft.options.getEffectiveRenderDistance());
         int var14 = Math.min(var13, var7 - 1);
         this.maskCamY = var3;
         this.maskReachY = var13 * 16.0 - 16.0;
         long var15 = this.maskOriginX * -7046029254386353131L ^ this.maskOriginZ * -4417276706812531889L;

         for (int var17 = 0; var17 < 128; var17++) {
            for (int var18 = 0; var18 < 128; var18++) {
               int var19 = var18 - var7;
               int var20 = var17 - var7;
               boolean var21 = var19 * var19 + var20 * var20 <= var14 * var14
                  && var12.hasChunk(var8 + var19, var9 + var20)
                  && this.mJzbVLxtAq(var8 + var19, var9 + var20);
               if (var21) {
                  var15 = var15 * 1099511628211L ^ var17 * 128 + var18;
               }

               this.mask.put(var17 * 128 + var18, (byte)(var21 ? -1 : 0));
            }
         }

         this.goneSumsStale = true;
         this.maskWrites++;
         this.maskHash = var15;
      }
   }

   private void moqcxoQWpN(CQcLIIrVsI var1, long var2) {
      this.realChunks.drainChanged(var2x -> {
         if (!this.mMRbztrfTh(var2x, (byte)2)) {
            this.remakeCounts[0]++;
            var1.mIRyQtDhps(ChunkPos.getX(var2x), ChunkPos.getZ(var2x));
         }
      });
      this.realChunks.drainChangedFine(var2x -> {
         if (!this.mMRbztrfTh(var2x, (byte)(!this.realChunks.explored(var2x) && (this.generator instanceof CtmDKEAmhZ || fIsHDPavhu) ? 1 : 2))) {
            this.remakeCounts[0]++;
            var1.mpXFGmsOlO(ChunkPos.getX(var2x), ChunkPos.getZ(var2x), 0, 0, 8);
            if (this.realChunks.explored(var2x)) {
               this.leaving.add(var2x);
            } else if (!(this.generator instanceof CtmDKEAmhZ) && !fIsHDPavhu) {
               var1.mpXFGmsOlO(ChunkPos.getX(var2x), ChunkPos.getZ(var2x), 1, 20, 8);
            }
         }
      });
      this.myNxkGImLG(var1);
      this.mrrDcvAdQS(var1, var2);

      for (int[] var4 = this.laidOut.poll(); var4 != null; var4 = this.laidOut.poll()) {
         int var5 = var4.length > 4 ? var4[4] : 20;
         int var6 = var4.length > 5 ? var4[5] : 0;

         for (int var7 = var4[0] >> 4; var7 <= var4[2] >> 4; var7++) {
            for (int var8 = var4[1] >> 4; var8 <= var4[3] >> 4; var8++) {
               this.remakeCounts[1]++;
               var1.mpXFGmsOlO(var7, var8, var6, var5, 32);
            }
         }
      }
   }

   public void releaseViews() {
      this.viewsThisFrame = 0;
      if (!this.side) {
         long var1 = System.nanoTime();

         for (int var3 = 0; var3 < 2; var3++) {
            CAAbNRWDTB.View var4 = this.views[var3];
            if (var4 != null && var4.ftexMikCKy != null && var1 - var4.fLScyjavXr > 10000000000L) {
               this.muiiiiXmTh(var4);
               SGVulkanite.LOGGER.info("SGVK D0122 {}", 10L);
            }
         }
      }
   }

   private void muiiiiXmTh(CAAbNRWDTB.View var1) {
      if (var1.tiles != null) {
         var1.tiles.mkErvSXOTH();
      }

      if (var1.ftexMikCKy != null) {
         RenderSystem.queueFencedTask(var1.ftexMikCKy::close);
      }

      var1.ftexMikCKy = null;
      var1.tiles = null;
   }

   public void render(LevelRenderState var1, GpuBufferSlice var2) {
      if (fMUebGEWsw != null && !this.autoPerfDone && System.nanoTime() - this.startedAt > Long.parseLong(fMUebGEWsw.split(":")[0]) * 1000000000L) {
         this.autoPerfDone = true;
         this.startPerf(Integer.parseInt(fMUebGEWsw.split(":")[1]), false);
      }

      this.mXQXhXEbuz();
      this.mOPYWHSSMO();
      this.renderedFrames.incrementAndGet();
      this.releaseViews();
      if (!paused && !ShaderPacks.broken()) {
         long var72 = Util.getMillis();
         if (!this.importsOffered && this.tiles != null) {
            this.mfquqvqqgE();
            this.muBKzSOlbn();
            this.mpLyDzpxyA();
            this.mVwaolzvzu();
            this.mOwxzUkENC();
         }

         CvzwRtBnYg var5 = this.importJob;
         if (var5 != null && !var5.running() && !this.importAnnounced && this.minecraft.player != null) {
            this.importAnnounced = true;
            this.minecraft.player.sendSystemMessage(Component.literal("SGVulkanite import: " + var5.status()));
         }

         this.mVNykZMkuc(var72);
         this.mRXgEuOPsF(var72);
         if (var72 - this.beamsReadAt > 5000L) {
            this.beamsReadAt = var72;
            this.mPGKSgVKuo();
         }

         if (this.realGen != null && this.minecraft.player != null) {
            if (this.config.generatedAreaOnly && !Double.isNaN(this.areaX)) {
               this.realGen.mtRgkkKyed((int)Math.floor(this.areaX), (int)Math.floor(this.areaZ));
            } else {
               this.realGen.mtRgkkKyed(this.minecraft.player.getBlockX(), this.minecraft.player.getBlockZ());
            }

            this.realGen.mPrQjVnmlR(System.nanoTime());
         }

         if (this.tiles != null) {
            this.moqcxoQWpN(this.tiles, var72);
         }

         if (this.serverBuilds != null && this.minecraft.player != null) {
            this.serverBuilds.frame(this.minecraft.player.getX(), this.minecraft.player.getZ());
         }

         if (var72 - this.lastSave > 30000L) {
            this.lastSave = var72;
            this.realChunks.save();
            this.beams.save();
            this.muBKzSOlbn();
            if (this.serverBuilds != null) {
               CompletableFuture.runAsync(this.serverBuilds::save);
            }

            CJQLlfAXcW var6 = this.tileCache;
            if (var6 != null) {
               CompletableFuture.runAsync(var6::save);
            }
         }

         CameraRenderState var73 = var1.cameraRenderState;
         if (!this.closed && var73.initialized && var73.projectionMatrix != null && var73.viewRotationMatrix != null) {
            if (this.renderer == null) {
               this.renderer = new CvRHpTQXHG(this.config.gpuMemory(), this.minY, this.maxY);
               this.tiles = new CQcLIIrVsI(
                  this.workers, this.threads, this::buildTileTimed, this::mAzTiPTGOc, this::mPwEJGFikF, this::mDCSLOUaaN, this.renderer, this.minY, this.maxY
               );
               this.tiles.mUNpzNjRKI(this::mQHWNPpuqN);
               this.tiles.mYzvrIKckd(this::mfisMGMgDU);
               this.tiles.myuRyhKKDj(this::mWOavjOynW);
            }

            GlaNotice.check();
            long var7 = System.nanoTime();
            ChVQZCTouP var9 = this.generator;
            CvRHpTQXHG var10 = this.renderer;
            CQcLIIrVsI var11 = this.tiles;
            var10.beginFrame();
            var10.setAmbientOcclusion(this.config.ambientOcclusion);
            var10.setQuality(this.config.detailPixels);
            SGVulkaniteConfig.LodResolution var12 = LOD_RESOLUTION != null ? LOD_RESOLUTION : this.config.lodResolution;
            var10.setHalfSize(var12 == SGVulkaniteConfig.LodResolution.HALF || var12 == SGVulkaniteConfig.LodResolution.AUTO && ConfigValues.autoHalfSize());
            var10.setEdgeSmoothing(this.config.edgeSmoothing);
            this.mAegpdRpKT();
            long var13 = System.nanoTime();
            var10.syncTables(this.models, this.biomes, this.faceTiles);
            long var15 = System.nanoTime() - var13;
            Matrix4f var17 = var73.projectionMatrix;
            Matrix4fc var18 = SGVulkanite.renderProjection();
            Matrix4f var19 = new Matrix4f((Matrix4fc)(var18 != null ? var18 : var17)).mul(var73.viewRotationMatrix);
            CUbLKSIWTX.Frame var20 = CUbLKSIWTX.of(
               this.minecraft, var73.pos, var73.viewRotationMatrix, (Matrix4fc)(var18 != null ? var18 : var17), var19, var73.cameraEntityPartialTicks
            );
            CUbLKSIWTX.current = var20;
            Matrix4f var21 = var20 != null ? new Matrix4f(var20.viewProjection()) : var19;
            double var22 = var20 != null ? var20.x() : var73.pos.x;
            double var24 = var20 != null ? var20.y() : var73.pos.y;
            double var26 = var20 != null ? var20.z() : var73.pos.z;
            double var28 = CQVjfwLfYK.scale(this.minecraft);
            double var30 = var17.m11() * this.minecraft.getWindow().getHeight() * 0.5 * var28;
            double var32 = this.minecraft.getWindow().getHeight() * 0.5 * var28 / Math.tan(Math.toRadians(70.0) * 0.5);
            WorldBorder var34 = this.level.getWorldBorder();
            double var35 = this.config.distanceChunks > 0 ? this.config.distanceChunks * 16.0 : Double.POSITIVE_INFINITY;
            if (SGVulkanite.letItRip) {
               SGVulkanite.ripNotice();
               var35 = this.mGudjOXVhH(var35, var34, var22, var26);
               SGVulkanite.setRadiusBlocks((float)var35);
               this.tiles.mpfXRSCuOn(-1.0737418E9F, -1.0737418E9F, 1.0737418E9F, 1.0737418E9F);
            } else {
               this.ripRadius = 0.0;
               this.tiles.mpfXRSCuOn(var34.getMinX(), var34.getMinZ(), var34.getMaxX(), var34.getMaxZ());
               if (this.config.generatedAreaOnly && !Double.isInfinite(var35)) {
                  if (Double.isNaN(this.areaX)) {
                     double var37 = CuwVFBfMMU.widthBlocks(4);
                     this.areaX = var22;
                     this.areaZ = var26;
                     this.areaBox = new double[]{
                        Math.floor((this.areaX - var35) / var37) * var37,
                        Math.floor((this.areaZ - var35) / var37) * var37,
                        Math.ceil((this.areaX + var35) / var37) * var37,
                        Math.ceil((this.areaZ + var35) / var37) * var37
                     };
                     SGVulkanite.LOGGER
                        .info(
                           "SGVK D0123 {} {} {} {} {} {} {}",
                           new Object[]{
                              this.config.distanceChunks,
                              (int)this.areaX,
                              (int)this.areaZ,
                              (int)this.areaBox[0],
                              (int)this.areaBox[1],
                              (int)this.areaBox[2],
                              (int)this.areaBox[3]
                           }
                        );
                  }

                  this.tiles.mVgiKpNiTO(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
                  double var74 = Math.hypot(
                     Math.max(Math.abs(var22 - this.areaBox[0]), Math.abs(var22 - this.areaBox[2])),
                     Math.max(Math.abs(var26 - this.areaBox[1]), Math.abs(var26 - this.areaBox[3]))
                  );
                  var35 = Double.POSITIVE_INFINITY;
                  SGVulkanite.setRadiusBlocks((float)Math.min(var74, moEsucyGrE(var34, var22, var26)));
               } else {
                  this.tiles.mVgiKpNiTO(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
                  SGVulkanite.setRadiusBlocks((float)Math.min(var35, moEsucyGrE(var34, var22, var26)));
               }
            }

            if (this.generator instanceof CtmDKEAmhZ var75 && var75.terrain().mtlQTWbJjW() != null) {
               var75.terrain()
                  .mtlQTWbJjW()
                  .focus(
                     (int)Math.floor(var22) >> 4, (int)Math.floor(var26) >> 4, Double.isInfinite(var35) ? Integer.MAX_VALUE : (int)(var35 / 16.0 * 1.25) + 128
                  );
            }

            long var76 = System.nanoTime();
            int var39 = this.minecraft.options.getEffectiveRenderDistance();
            this.mgyWzUOreX(var22, var24, var26, var39);
            var10.setVanillaMask(this.mask, this.maskOriginX, this.maskOriginZ, this.maskHash);
            this.mcXsnUFKOC();
            var10.setVanillaFade(this.mask, this.maskWrites);
            double var40 = var39 * 16.0;
            if (!fsczXKaxkM) {
               CbazvQOycl.reset();
               ObjectListIterator var42 = this.minecraft.levelRenderer.visibleSections().iterator();

               while (var42.hasNext()) {
                  RenderSection var43 = (RenderSection)var42.next();
                  if (var43.getSectionMesh() != CompiledSectionMesh.UNCOMPILED) {
                     BlockPos var44 = var43.getRenderOrigin();
                     CbazvQOycl.mvrXdrLKWh(var44.getX() >> 4, var44.getY() >> 4, var44.getZ() >> 4);
                     SGVulkanite.chunkShown(var44.getX() >> 4, var44.getZ() >> 4);
                  }
               }
            }

            long var77 = System.nanoTime() - var76;
            double var78 = var22;
            double var46 = var24;
            double var48 = var26;
            long var50 = System.nanoTime();
            if (var9 != null) {
               var11.mQvpYpOKGT(var9.queueDepth(this.threads));
            }

            var11.mEkmNUxOpT(SGVulkanite.fogSpherical(), SGVulkanite.fogCylindrical());
            this.mrslWHfFTD(var32, var40);
            var11.mVjWkgIBpV(
               var78,
               var46,
               var48,
               var21,
               var30,
               var32,
               var35,
               var40,
               this.config.detailPixels,
               this.config.uploadBudget() * 1024L * 1024L,
               (int)Math.round(this.minecraft.getWindow().getWidth() * var28),
               (int)Math.round(this.minecraft.getWindow().getHeight() * var28)
            );
            if (CQaPjPsCfs.mwrRdFPsYG()) {
               long var52 = System.nanoTime() + fmOaWNYtNG;

               for (byte var54 = 0;
                  (var11.mXYxchIshg() || var54 < 2) && System.nanoTime() < var52 && !this.closed;
                  var54 = (byte)(var11.mXYxchIshg() ? 0 : var54 + 1)
               ) {
                  LockSupport.parkNanos(2000000L);
                  if (var9 != null) {
                     var9.pump();
                     var9.remakes(var11::mrcpHCpGEg);
                  }

                  var11.mVjWkgIBpV(
                     var78,
                     var46,
                     var48,
                     var21,
                     var30,
                     var32,
                     var35,
                     var40,
                     this.config.detailPixels,
                     Long.MAX_VALUE,
                     (int)Math.round(this.minecraft.getWindow().getWidth() * var28),
                     (int)Math.round(this.minecraft.getWindow().getHeight() * var28)
                  );
                  var10.flushUploads();
               }
            }

            long var79 = System.nanoTime() - var50;
            long var80 = System.nanoTime();
            if (this.generator instanceof CtmDKEAmhZ var56) {
               var56.terrain().mkHnOedBpa((int)Math.floor(var78), (int)Math.floor(var48));
            }

            long var81 = System.nanoTime();
            if (!var21.equals(this.lastViewProjection) || var78 != this.lastCameraX || var46 != this.lastCameraY || var48 != this.lastCameraZ) {
               this.lastMoved = var81;
               this.lastViewProjection.set(var21);
               this.lastCameraX = var78;
               this.lastCameraY = var46;
               this.lastCameraZ = var48;
            }

            CRGVAdpMFZ.NyZgbJMtzR.moving = var81 - this.lastMoved < 500000000L;
            if (var9 != null) {
               var9.pump();
               var9.remakes(var2x -> {
                  this.remakeCounts[2]++;
                  var11.mrcpHCpGEg(var2x);
               });
            }

            long var58 = System.nanoTime();
            long var60 = var58 - var80;
            var10.flushUploads();
            long var62 = System.nanoTime();
            this.lastFlushNanos = var62 - var58;
            if (this.lastFrame != 0L) {
               this.frameTimes[this.frameCount++ & this.frameTimes.length - 1] = var62 - this.lastFrame;
               FrameGate.frame(var62 - this.lastFrame, this.threads);
            }

            this.lastFrame = var62;
            if (var11.fyIYaRwzam != this.quadsVersion) {
               long var64 = 0L;

               for (CvRHpTQXHG.NbQyEZYGHw var67 : var11.mYQHJchdMt()) {
                  var64 += var10.quadsIn(var67, true);
               }

               for (CvRHpTQXHG.NbQyEZYGHw var86 : var11.mqdgHeWNiz()) {
                  var64 += var10.quadsIn(var86, false);
               }

               for (CvRHpTQXHG.NbQyEZYGHw var87 : var11.mJxHNmgfku()) {
                  var64 += var10.quadsIn(var87, false);
               }

               this.quadsDrawn = var64;
               this.quadsVersion = var11.fyIYaRwzam;
            }

            int var82 = Math.abs(this.config.curvature);
            int var65 = var82 != 0 && var82 * 50L < 1048576L ? Integer.highestOneBit(var82 * 50) : 0;
            if (var65 != CNBtxeUJKp.fMKxwafCkX) {
               CNBtxeUJKp.fMKxwafCkX = var65;
               var11.mLouWlVkOw();
            }

            if (!SGVulkanite.reloading && CnvPBNQPyk.refresh(this.biomes, this.models, Util.getMillis())) {
               var11.mLouWlVkOw();
            }

            boolean var85 = CNBtxeUJKp.fdgcGgGuFi && !ShaderPacks.inUse();
            if (var85 != CNBtxeUJKp.fzcbKPandl) {
               CNBtxeUJKp.fzcbKPandl = var85;
               var11.mLouWlVkOw();
            }

            long var88 = System.nanoTime();
            long[] var69 = new long[3];
            if (drawing) {
               var10.modelDraws(var11.mjhDzdQmzl());
               this.beamCount = 0;
               if (!this.beams.mUUoAdEkuR()) {
                  this.beams
                     .mRjXJNknVy(
                        var78,
                        var48,
                        var1x -> this.level.getChunkSource().getChunk(ChunkPos.getX(var1x), ChunkPos.getZ(var1x), false) != null,
                        this.maxY,
                        this.beamSink
                     );
               }

               var10.beams(this.beamTexels, this.beamCount);
               CvRHpTQXHG.blockPixelsAtOne = (var18 != null ? var18 : var17).m11() * 0.5F * this.minecraft.gameRenderer.mainRenderTarget().height;
               var69[0] = System.nanoTime();
               CvRHpTQXHG.NoNEoQlwsY var70 = this.mFKfNIjlUO(
                  this.mzYBUFkIen(
                     new CvRHpTQXHG.NoNEoQlwsY(
                        var73.viewRotationMatrix, var19, var73.pos.x, var73.pos.y, var73.pos.z, this.maskOriginX, this.maskOriginZ, false, var22, var24, var26
                     ),
                     var11.mYQHJchdMt(),
                     (Matrix4fc)(var18 != null ? var18 : var17)
                  ),
                  var11.mYQHJchdMt(),
                  var11.mJxHNmgfku(),
                  var11.mqdgHeWNiz()
               );
               var69[1] = System.nanoTime();
               var10.draw(var70, var11.mYQHJchdMt(), var11.mJxHNmgfku(), var11.mqdgHeWNiz(), var2, var11.fyIYaRwzam);
               var69[2] = System.nanoTime();
            }

            long var89 = System.nanoTime() - var7;
            if (this.perf != null && var89 > 8000000L) {
               SGVulkanite.LOGGER
                  .info(
                     String.format(
                        Locale.ROOT,
                        "[perf] long lod frame %.1f ms: tables %.1f (model quads %.1f entities %.1f rows %.1f animated %.1f new faces %.1f), mask %.1f, tiles %.1f (upload %.1f walk %.1f pick %.1f), pump %.1f, flush %.1f, counts %.1f, beams %.1f, frame data %.1f, draw %.1f, new arena %.1f, new staging %.1f",
                        var89 / 1000000.0,
                        var15 / 1000000.0,
                        CvRHpTQXHG.SYNC_NANOS[0] / 1000000.0,
                        CvRHpTQXHG.SYNC_NANOS[1] / 1000000.0,
                        CvRHpTQXHG.SYNC_NANOS[2] / 1000000.0,
                        CvRHpTQXHG.SYNC_NANOS[3] / 1000000.0,
                        CvRHpTQXHG.SYNC_NANOS[4] / 1000000.0,
                        var77 / 1000000.0,
                        var79 / 1000000.0,
                        var11.fDvCeEIOGg / 1000000.0,
                        var11.fqKdnzihrM / 1000000.0,
                        var11.fzXANFMRmp / 1000000.0,
                        var60 / 1000000.0,
                        this.lastFlushNanos / 1000000.0,
                        (var88 - var62) / 1000000.0,
                        drawing ? (var69[0] - var88) / 1000000.0 : 0.0,
                        drawing ? (var69[1] - var69[0]) / 1000000.0 : 0.0,
                        drawing ? (var69[2] - var69[1]) / 1000000.0 : 0.0,
                        var10.lastArenaMillis,
                        var10.lastStagingMillis
                     )
                  );
            }

            var10.lastArenaMillis = 0.0;
            var10.lastStagingMillis = 0.0;
            this.drawMs = this.drawMs * 0.95 + (System.nanoTime() - var62) / 1000000.0 * 0.05;
            if (this.perf != null
               && this.perf.mrJcCBYCgO(this, var11, var10, System.nanoTime() - var62, System.nanoTime() - var7, var78, var46, var48, var73.viewRotationMatrix)) {
               this.perf = null;
            }

            this.frameMillis = this.frameMillis * 0.95 + (System.nanoTime() - var7) / 1000000.0 * 0.05;
            this.radiusShown = this.config.distanceChunks <= 0 && !SGVulkanite.letItRip
               ? Math.max(Math.max(var22 - var34.getMinX(), var34.getMaxX() - var22), Math.max(var26 - var34.getMinZ(), var34.getMaxZ() - var26))
               : var35;
            this.fullDetailBlocks = var30 / Math.max(0.05, this.config.detailPixels);
         }
      } else {
         CameraRenderState var3 = var1.cameraRenderState;
         if (this.perf != null && this.tiles != null && this.renderer != null && var3.viewRotationMatrix != null) {
            this.tiles.fDvCeEIOGg = this.tiles.fqKdnzihrM = this.tiles.fzXANFMRmp = this.tiles.fFkFSXPMua = 0L;
            this.lastFlushNanos = 0L;
            if (this.perf.mrJcCBYCgO(this, this.tiles, this.renderer, 0L, 0L, var3.pos.x, var3.pos.y, var3.pos.z, var3.viewRotationMatrix)) {
               this.perf = null;
            }
         }
      }
   }

   private static double moEsucyGrE(WorldBorder var0, double var1, double var3) {
      return Math.max(256.0, Math.max(Math.max(var1 - var0.getMinX(), var0.getMaxX() - var1), Math.max(var3 - var0.getMinZ(), var0.getMaxZ() - var3)));
   }

   private double mGudjOXVhH(double var1, WorldBorder var3, double var4, double var6) {
      long var8 = System.currentTimeMillis();
      if (this.ripRadius == 0.0) {
         double var10 = Math.max(Math.max(var4 - var3.getMinX(), var3.getMaxX() - var4), Math.max(var6 - var3.getMinZ(), var3.getMaxZ() - var6));
         this.ripRadius = Math.min(1.0737418E9F, Math.max(4096.0, Math.min(var1, var10)));
         this.ripGrown = var8;
      }

      if (!SGVulkanite.ripPaused && this.ripRadius < 1.0737418E9F && var8 - this.ripGrown >= 1000L) {
         if (this.tiles.mmHDGGjbSN() <= this.threads) {
            this.ripRadius = Math.min(1.0737418E9F, this.ripRadius * 1.5);
            this.ripGrown = var8;
         } else {
            this.ripGrown = var8 - 750L;
         }
      }

      return this.ripRadius;
   }

   public void renderViewPackWaterInto(RenderPass var1) {
      CvRHpTQXHG var2 = this.viewDrawn;
      if (var2 != null) {
         var2.drawPackWaterInto(var1);
      }
   }

   public void renderViewPackWater() {
      CvRHpTQXHG var1 = this.viewDrawn;
      if (var1 != null) {
         var1.drawPackWater();
      }
   }

   public void renderPackWaterInto(RenderPass var1) {
      if (this.renderer != null) {
         this.renderer.drawPackWaterInto(var1);
      }
   }

   public void renderPackWater() {
      if (this.renderer != null) {
         this.renderer.drawPackWater();
      }
   }

   public String maskAround(int var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder();

      for (int var5 = -var3; var5 <= var3; var5++) {
         var4.append("\n    ");

         for (int var6 = -var3; var6 <= var3; var6++) {
            int var7 = var1 + var6;
            int var8 = var2 + var5;
            int var9 = var7 - this.maskOriginX;
            int var10 = var8 - this.maskOriginZ;
            int var11 = var9 >= 0 && var10 >= 0 && var9 < 128 && var10 < 128 ? this.mask.get(var10 * 128 + var9) & 0xFF : -1;
            char var12 = var11 == 255 ? '#' : (var11 <= 0 ? '.' : (char)(48 + Math.min(9, var11 / 26)));
            boolean var13 = this.minecraft.level != null && this.minecraft.level.getChunkSource().hasChunk(var7, var8);
            var4.append(var12)
               .append((char)(!var13 ? 'x' : (SGVulkanite.edgeChunk(var7, var8) ? 'e' : ' ')))
               .append((char)(var6 == 0 && var5 == 0 ? '<' : ' '));
         }
      }

      return var4.toString();
   }

   private void mWOavjOynW() {
      this.mask.get(0, this.walkMask);
      if (this.goneSumsStale || this.walkOriginX != this.maskOriginX || this.walkOriginZ != this.maskOriginZ) {
         this.goneSumsStale = false;
         this.walkSumsStale = true;
      }

      this.walkOriginX = this.maskOriginX;
      this.walkOriginZ = this.maskOriginZ;
   }

   private boolean mQHWNPpuqN(int var1, int var2, int var3, int var4) {
      short var5 = 128;
      int var6 = var1 - this.walkOriginX;
      int var7 = var2 - this.walkOriginZ;
      int var8 = var3 - this.walkOriginX;
      int var9 = var4 - this.walkOriginZ;
      if (var6 >= 0 && var7 >= 0 && var8 < var5 && var9 < var5 && var8 >= var6 && var9 >= var7) {
         int var10 = var5 + 1;
         int[] var11 = this.walkSums;
         if (this.walkSumsStale) {
            this.walkSumsStale = false;

            for (int var12 = 0; var12 < var5; var12++) {
               byte var13 = 0;

               for (int var14 = 0; var14 < var5; var14++) {
                  var13 += this.walkMask[var12 * var5 + var14] == -1 ? 1 : 0;
                  var11[(var12 + 1) * var10 + var14 + 1] = var11[var12 * var10 + var14 + 1] + var13;
               }
            }
         }

         int var15 = var11[(var9 + 1) * var10 + var8 + 1] - var11[var7 * var10 + var8 + 1] - var11[(var9 + 1) * var10 + var6] + var11[var7 * var10 + var6];
         return var15 == (var8 - var6 + 1) * (var9 - var7 + 1);
      } else {
         return var8 < var6 || var9 < var7;
      }
   }

   private boolean mfisMGMgDU(int var1, int var2, int var3, int var4) {
      short var5 = 128;
      int var6 = Math.max(0, var1 - this.walkOriginX);
      int var7 = Math.max(0, var2 - this.walkOriginZ);
      int var8 = Math.min(var5 - 1, var3 - this.walkOriginX);
      int var9 = Math.min(var5 - 1, var4 - this.walkOriginZ);
      if (this.walkOriginX != Integer.MIN_VALUE && var8 >= var6 && var9 >= var7) {
         for (int var10 = var7; var10 <= var9; var10++) {
            for (int var11 = var6; var11 <= var8; var11++) {
               byte var12 = this.walkMask[var10 * var5 + var11];
               if (var12 != 0
                  && var12 != 127
                  && var12 != -1
                  && SGVulkanite.leftAt(ChunkPos.pack(this.walkOriginX + var11, this.walkOriginZ + var10)) == Long.MIN_VALUE) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void markMaskDirty() {
      this.maskDirty = true;
   }

   public void onChunkUnloaded(LevelChunk var1) {
      this.chunkLeaving(var1);
      long var2 = var1.getPos().pack();
      this.loadedAt.remove(var2);
      this.readySince.remove(var2);
      SGVulkanite.chunkHidden(var1.getPos().x(), var1.getPos().z());
      this.maskDirty = true;
   }

   private void mgyWzUOreX(double var1, double var3, double var5, int var7) {
      int var8 = Mth.floor(var1) >> 4;
      int var9 = Mth.floor(var5) >> 4;
      byte var10 = 64;
      if (this.maskPending && ++this.maskRecheck % 4 == 0) {
         this.maskDirty = true;
      }

      int var11 = Mth.floor(var3) >> 4;
      SGVulkanite.setRealArea(var1, var5, Math.max(16.0, var7 * 16.0 - 32.0));
      int var12 = Mth.floor(var1) >> 2;
      int var13 = Mth.floor(var5) >> 2;
      boolean var14 = SGVulkanite.SMOOTH_AREA && (var12 != this.maskQuarterX || var13 != this.maskQuarterZ);
      boolean var15 = SGVulkanite.takeEdgesMoved();
      if (this.maskDirty || var14 || var15 || var8 - var10 != this.maskOriginX || var9 - var10 != this.maskOriginZ || var11 != this.maskSectionY) {
         this.maskQuarterX = var12;
         this.maskQuarterZ = var13;
         this.maskDirty = false;
         this.maskSectionY = var11;
         this.maskCamY = var3;
         this.maskReachY = var7 * 16.0 - 16.0;
         this.maskOriginX = var8 - var10;
         this.maskOriginZ = var9 - var10;
         ClientChunkCache var16 = this.level.getChunkSource();
         int var17 = Math.min(var7, var10 - 1);
         ArrayList var18 = new ArrayList();
         boolean var19 = false;
         byte var20 = 0;
         byte var21 = 0;
         int[] var22 = new int[256];
         int var23 = 0;
         long var24 = this.maskOriginX * -7046029254386353131L ^ this.maskOriginZ * -4417276706812531889L ^ var11;
         long var26 = Util.getMillis();
         LongOpenHashSet var28 = new LongOpenHashSet();

         for (int var29 = 0; var29 < 128; var29++) {
            for (int var30 = 0; var30 < 128; var30++) {
               int var31 = var30 - var10;
               int var32 = var29 - var10;
               boolean var33 = var31 * var31 + var32 * var32 <= var17 * var17 && var16.hasChunk(var8 + var31, var9 + var32);
               boolean var34 = var33 && this.mJzbVLxtAq(var8 + var31, var9 + var32);
               if (var33 && (var34 || this.myePAUqWcW(var8 + var31, var9 + var32, Math.max(Math.abs(var31), Math.abs(var32))))) {
                  var28.add(ChunkPos.pack(var8 + var31, var9 + var32));
               }

               var19 |= var33 && !var34 && !this.muMROFieae(var8 + var31, var9 + var32);
               if (var34) {
                  var24 = var24 * 1099511628211L ^ var29 * 128 + var30;
               }

               var20 += var33 ? 1 : 0;
               var21 += var34 ? 1 : 0;
               byte var35 = 0;
               if (var33) {
                  long var36 = ChunkPos.pack(var8 + var31, var9 + var32);
                  var35 = this.mzaaPiHCbX(var36, var26, var34);
                  if (mZMxaMdUnw(var35)) {
                     this.animating.add(var36);
                  }

                  if (var34) {
                     this.drawnNow.add(var36);
                  }
               }

               this.mask.put(var29 * 128 + var30, var35);
               this.goneSumsStale = true;
               if (var35 == -1) {
                  int var44 = var23 * 2;
                  if (var22.length < var44 + 2) {
                     var22 = Arrays.copyOf(var22, var22.length * 2 + 64);
                  }

                  var22[var44] = var8 + var31;
                  var22[var44 + 1] = var9 + var32;
                  var23++;
               }

               if (var34) {
                  int[] var45 = Math.max(Math.abs(var31), Math.abs(var32)) <= 6 ? this.realChunks.cellGround(var8 + var31, var9 + var32) : null;
                  if (var45 != null) {
                     for (int var46 = 0; var46 < 16; var46++) {
                        int var38 = var45[var46];
                        if (var38 != Integer.MIN_VALUE && var38 != Integer.MAX_VALUE) {
                           var18.add(
                              new CYNTrjNFiB.NmvyZVNFcK(
                                 (var8 + var31) * 16.0 + (var46 & 3) * 4, (var9 + var32) * 16.0 + (var46 >> 2) * 4, 4.0, var38, var38, null
                              )
                           );
                        }
                     }
                  } else {
                     int var37 = this.realChunks.groundMin(var8 + var31, var9 + var32);
                     if (var37 != Integer.MIN_VALUE) {
                        var18.add(new CYNTrjNFiB.NmvyZVNFcK((var8 + var31) * 16.0, (var9 + var32) * 16.0, 16.0, var37, var37, null));
                     }
                  }
               }
            }
         }

         this.maskPending = var19;
         if (this.completeBefore != null) {
            LongIterator var39 = this.completeBefore.iterator();

            while (var39.hasNext()) {
               long var42 = var39.nextLong();
               if (!var28.contains(var42) && SGVulkanite.shownAt(var42) != Long.MIN_VALUE && var16.hasChunk(ChunkPos.getX(var42), ChunkPos.getZ(var42))) {
                  this.completeDrops++;
               }
            }
         }

         this.completeBefore = var28;
         SGVulkanite.setCompleteChunks(var28);
         this.mgbzFBnGwW(var28);
         this.maskLoaded = var20;
         this.maskDrawn = var21;
         CbazvQOycl.mFMZRwjIaM(var22, var23, this.minY >> 4, this.maxY + 15 >> 4);
         this.tiles.maHkDosdHk(var18);
         if (var24 != this.maskHash) {
            this.maskHash = var24;
         }

         this.goneNow.clear();
         LongIterator var40 = this.drawnBefore.iterator();

         while (var40.hasNext()) {
            long var43 = var40.nextLong();
            if (!this.drawnNow.contains(var43)) {
               this.goneNow.add(var43);
            }
         }

         this.handedOver.keySet().removeIf(var1x -> !this.drawnNow.contains(var1x));
         this.maskWrites++;
         if (!this.goneNow.isEmpty()) {
            this.tiles.malpKvzBHl(this.goneNow);
         }

         LongOpenHashSet var41 = this.drawnBefore;
         this.drawnBefore = this.drawnNow;
         this.drawnNow = var41;
         this.drawnNow.clear();
      }
   }

   private static boolean mZMxaMdUnw(byte var0) {
      return var0 != 0 && var0 != 127 && var0 != -1;
   }

   private byte mzaaPiHCbX(long var1, long var3, boolean var5) {
      long var6 = SGVulkanite.FADE_MILLIS;
      if (this.config.borderFade && var6 > 0L) {
         long var8 = var5 ? Long.MIN_VALUE : SGVulkanite.leftAt(var1);
         if (var8 != Long.MIN_VALUE) {
            long var14 = var3 - var8;
            return var14 >= var6 ? 0 : (byte)Math.max(1L, Math.min(126L, 1L + 126L * (var6 - var14) / var6));
         }

         long var10 = SGVulkanite.shownAt(var1);
         if (var10 == Long.MIN_VALUE) {
            if (!var5) {
               return 0;
            }

            SGVulkanite.markShown(var1, var3);
            var10 = var3;
         }

         long var12 = var3 - var10 - frYmIOWsVw;
         if (var12 < 0L) {
            return 1;
         }

         if (var12 < var6) {
            return (byte)Math.min(126L, 1L + 126L * var12 / var6);
         }

         if (!var5) {
            return 127;
         }

         this.handedOver.putIfAbsent(var1, var3);
         return -1;
      } else {
         return (byte)(!var5 && SGVulkanite.shownAt(var1) == Long.MIN_VALUE ? 0 : -1);
      }
   }

   public int[] holeAudit(String var1) {
      short var2 = 128;
      int[] var3 = new int[3];
      CQcLIIrVsI var4 = this.tiles;
      if (var4 != null && this.maskOriginX != Integer.MIN_VALUE && this.minecraft.player != null) {
         double var5 = Math.toRadians(this.minecraft.player.getYRot());
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);
         Vec3 var11 = this.minecraft.player.position();
         int var12 = 0;

         for (int var13 = 0; var13 < var2; var13++) {
            for (int var14 = 0; var14 < var2; var14++) {
               int var15 = this.maskOriginX + var14;
               int var16 = this.maskOriginZ + var13;
               if (this.level.getChunkSource().hasChunk(var15, var16)) {
                  int var17 = this.realChunks.top(var15, var16);
                  double var18 = var15 * 16 + 8 - var11.x;
                  double var20 = var16 * 16 + 8 - var11.z;
                  double var22 = Math.sqrt(var18 * var18 + var20 * var20);
                  if (var17 != Integer.MIN_VALUE
                     && !(var22 < 24.0)
                     && !((var18 * var7 + var20 * var9) / Math.max(1.0, var22) < 0.85)
                     && !(var17 - 1 > var11.y + 32.0)) {
                     boolean var24 = true;
                     double var25 = var11.y + this.minecraft.player.getEyeHeight();

                     for (double var27 = 16.0 / var22; var27 < 1.0 - 12.0 / var22 && var24; var27 += 4.0 / var22) {
                        int var29 = Mth.floor(var11.x + var18 * var27);
                        int var30 = Mth.floor(var11.z + var20 * var27);
                        int var31 = this.realChunks.top(var29 >> 4, var30 >> 4);
                        var24 = var31 == Integer.MIN_VALUE || var31 < var25 + (var17 - var25) * var27 - 1.0;
                     }

                     if (var24) {
                        var3[0]++;
                        int var32 = this.mask.get(var13 * var2 + var14) & 255;
                        boolean var28 = CbazvQOycl.mSeyGnQOKg(var15, var17 - 1 >> 4, var16);
                        if (!var28) {
                           boolean var33 = var4.drawnAt(var15 * 16 + 8, var16 * 16 + 8) != null;
                           if (var32 == 255 || !var33) {
                              var3[var32 == 255 ? 1 : 2]++;
                              if (var12++ < 10) {
                                 long var34 = ChunkPos.pack(var15, var16);
                                 SGVulkanite.LOGGER
                                    .info(
                                       "holeaudit {}: chunk {} {} {} blocks away, top {}, mask {}, lod tile {}, complete {}, shown {} ms ago, leaving {}, edge {}, ready {}{}",
                                       new Object[]{
                                          var1,
                                          var15,
                                          var16,
                                          (int)var22,
                                          var17,
                                          var32,
                                          var33,
                                          SGVulkanite.chunkComplete(var15, var16),
                                          SGVulkanite.shownAt(var34) == Long.MIN_VALUE ? -1L : Util.getMillis() - SGVulkanite.shownAt(var34),
                                          SGVulkanite.leftAt(var34) != Long.MIN_VALUE,
                                          SGVulkanite.edgeChunk(var15, var16),
                                          this.mIaDEXFYmG(var15, var16),
                                          var33 ? "" : ", why no lod:" + var4.mARsTzEMQh(var15 * 16 + 8, var16 * 16 + 8)
                                       }
                                    );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public List<String> maskMap(int var1) {
      ArrayList var2 = new ArrayList();
      if (this.maskOriginX != Integer.MIN_VALUE && this.minecraft.player != null) {
         short var3 = 128;
         int var4 = this.minecraft.player.getBlockX() >> 4;
         int var5 = this.minecraft.player.getBlockZ() >> 4;

         for (int var6 = var5 - var1; var6 <= var5 + var1; var6++) {
            StringBuilder var7 = new StringBuilder();

            for (int var8 = var4 - var1; var8 <= var4 + var1; var8++) {
               int var9 = var8 - this.maskOriginX;
               int var10 = var6 - this.maskOriginZ;
               if (var9 >= 0 && var10 >= 0 && var9 < var3 && var10 < var3 && this.level.getChunkSource().hasChunk(var8, var6)) {
                  int var11 = this.mask.get(var10 * var3 + var9) & 255;
                  int var12 = var11 == 0 ? 46 : (var11 == 1 ? 58 : (var11 < 127 ? 102 : (var11 == 127 ? 105 : (var11 < 255 ? 104 : 35))));
                  int var13 = this.realChunks.top(var8, var6);
                  if (var13 != Integer.MIN_VALUE && CbazvQOycl.mSeyGnQOKg(var8, var13 - 1 >> 4, var6)) {
                     var12 = Character.toUpperCase((char)(var12 == 46 ? 'o' : (var12 == 58 ? 'c' : var12)));
                  }

                  var7.append((char)(var8 == var4 && var6 == var5 ? '@' : var12));
               } else {
                  var7.append((char)(var8 == var4 && var6 == var5 ? '@' : ' '));
               }
            }

            var2.add(var7.toString());
         }

         return var2;
      } else {
         return var2;
      }
   }

   private String mIaDEXFYmG(int var1, int var2) {
      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      LevelChunk var5 = this.level.getChunkSource().getChunk(var1, var2, ChunkStatus.FULL, false);
      if (var3 != Integer.MIN_VALUE && var4 != Integer.MIN_VALUE && var5 != null) {
         StringBuilder var6 = new StringBuilder();

         for (int var7 = var3 - 1 >> 4; var7 <= var4 - 1 >> 4; var7++) {
            boolean var8 = fsczXKaxkM
               ? SodiumChunks.ready(var1, var7, var2)
               : this.minecraft
                  .levelRenderer
                  .isSectionCompiledAndVisible(
                     new BlockPos(var1 * 16 + 8, var7 * 16 + 8, var2 * 16 + 8), Util.toMillis((Double)this.minecraft.options.chunkSectionFadeInTime().get())
                  );
            int var9 = this.level.getSectionIndexFromSectionY(var7);
            boolean var10 = var9 >= 0 && var9 < var5.getSections().length && var5.getSection(var9).hasOnlyAir();
            var6.append((char)(var8 ? 'b' : (var10 ? '.' : 'x')));
         }

         return var6.toString();
      } else {
         return "?";
      }
   }

   public int[] fadeAudit() {
      short var1 = 128;
      int var2 = Integer.numberOfTrailingZeros(Math.max(1, this.bestStrideSeen));
      int[] var3 = new int[11];
      var3[4] = var2;
      CQcLIIrVsI var4 = this.tiles;
      if (var4 != null && this.maskOriginX != Integer.MIN_VALUE) {
         if (this.minecraft.player == null) {
            return var3;
         }

         double var5 = Math.toRadians(this.minecraft.player.getYRot());
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);
         Vec3 var11 = this.minecraft.player.position();

         for (int var12 = 0; var12 < var1; var12++) {
            for (int var13 = 0; var13 < var1; var13++) {
               int var14 = this.maskOriginX + var13;
               int var15 = this.maskOriginZ + var12;
               long var16 = (long)var15 << 32 | var14 & 4294967295L;
               int var18 = this.mask.get(var12 * var1 + var13) & 255;
               int var19 = this.auditBefore.getOrDefault(var16, -1);
               this.auditBefore.put(var16, var18);
               if (var18 == 0) {
                  int var20 = this.realChunks.top(var14, var15);
                  double var21 = var14 * 16 + 8 - var11.x;
                  double var23 = var15 * 16 + 8 - var11.z;
                  double var25 = (var21 * var7 + var23 * var9) / Math.max(1.0, Math.sqrt(var21 * var21 + var23 * var23));
                  if (var20 != Integer.MIN_VALUE && var25 > 0.7 && CbazvQOycl.mSeyGnQOKg(var14, var20 - 1 >> 4, var15)) {
                     var3[var25 > 0.9 ? 9 : 10]++;
                     if (this.stackLogged++ < 8) {
                        SGVulkanite.LOGGER
                           .info(
                              "fadeaudit stacked: chunk {} {} drawn by sodium, mask 0, {} blocks away, leaving {}, edge {}",
                              new Object[]{
                                 var14,
                                 var15,
                                 (int)Math.hypot(var21, var23),
                                 SGVulkanite.leftAt(ChunkPos.pack(var14, var15)) != Long.MIN_VALUE,
                                 SGVulkanite.edgeChunk(var14, var15)
                              }
                           );
                     }
                  }
               }

               if (var18 == 255) {
                  int var32 = this.realChunks.top(var14, var15);
                  double var35 = var14 * 16 + 8 - var11.x;
                  double var37 = var15 * 16 + 8 - var11.z;
                  double var38 = (var35 * var7 + var37 * var9) / Math.max(1.0, Math.sqrt(var35 * var35 + var37 * var37));
                  if (var32 != Integer.MIN_VALUE
                     && var38 > 0.7
                     && var35 * var35 + var37 * var37 > 2304.0
                     && !CbazvQOycl.mSeyGnQOKg(var14, var32 - 1 >> 4, var15)) {
                     var3[var38 > 0.9 ? 7 : 8]++;
                  }
               }

               if (var19 == 0 && var18 >= 64 && var18 <= 255 && this.auditTick > 0) {
                  double var33 = var14 * 16 + 8 - var11.x;
                  double var22 = var15 * 16 + 8 - var11.z;
                  double var24 = (var33 * var7 + var22 * var9) / Math.max(1.0, Math.sqrt(var33 * var33 + var22 * var22));
                  if (var24 > 0.85) {
                     var3[5]++;
                  } else if (var24 > 0.3) {
                     var3[6]++;
                  }
               }
            }
         }

         this.auditTick++;

         for (int var27 = 0; var27 < var1; var27++) {
            for (int var28 = 0; var28 < var1; var28++) {
               byte var29 = this.mask.get(var27 * var1 + var28);
               if (var29 != 0 && var29 != -1 && var29 != 127) {
                  double var30 = (this.maskOriginX + var28) * 16 + 8 - var11.x;
                  double var17 = (this.maskOriginZ + var27) * 16 + 8 - var11.z;
                  if (!((var30 * var7 + var17 * var9) / Math.max(1.0, Math.sqrt(var30 * var30 + var17 * var17)) < 0.7)
                     && !(var30 * var30 + var17 * var17 < 1024.0)) {
                     var3[0]++;
                     long[] var31 = var4.drawnAt((this.maskOriginX + var28) * 16 + 8, (this.maskOriginZ + var27) * 16 + 8);
                     if (var31 == null) {
                        var3[1]++;
                        if (this.whyLogged++ < 12) {
                           int var34 = (this.maskOriginX + var28) * 16 + 8;
                           int var36 = (this.maskOriginZ + var27) * 16 + 8;
                           SGVulkanite.LOGGER
                              .info(
                                 "fadeaudit no lod under chunk {} {} (state {}, {} blocks away):{}",
                                 new Object[]{
                                    this.maskOriginX + var28,
                                    this.maskOriginZ + var27,
                                    var29 & 255,
                                    (int)Math.hypot(var34 - this.minecraft.player.getX(), var36 - this.minecraft.player.getZ()),
                                    var4.mARsTzEMQh(var34, var36)
                                 }
                              );
                        }
                     } else {
                        var3[2] += var31[0] > var2 ? 1 : 0;
                        var3[3] += var31[1] < SGVulkanite.FADE_MILLIS ? 1 : 0;
                     }
                  }
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public String holesNow() {
      if (this.minecraft.player != null && this.maskOriginX != Integer.MIN_VALUE) {
         double var1 = Math.toRadians(this.minecraft.player.getYRot());
         double var3 = -Math.sin(var1);
         double var5 = Math.cos(var1);
         Vec3 var7 = this.minecraft.player.position();
         StringBuilder var8 = new StringBuilder();
         short var9 = 128;

         for (int var10 = 0; var10 < var9; var10++) {
            for (int var11 = 0; var11 < var9; var11++) {
               int var12 = this.mask.get(var10 * var9 + var11) & 255;
               if (var12 != 0) {
                  int var13 = this.maskOriginX + var11;
                  int var14 = this.maskOriginZ + var10;
                  double var15 = var13 * 16 + 8 - var7.x;
                  double var17 = var14 * 16 + 8 - var7.z;
                  if (!((var15 * var3 + var17 * var5) / Math.max(1.0, Math.sqrt(var15 * var15 + var17 * var17)) < 0.2)
                     && !(var15 * var15 + var17 * var17 < 576.0)) {
                     int var19 = this.realChunks.top(var13, var14);
                     if (var19 != Integer.MIN_VALUE && (var12 == 127 || var12 == 255) && !CbazvQOycl.mSeyGnQOKg(var13, var19 - 1 >> 4, var14)) {
                        var8.append(' ').append(var13).append(',').append(var14).append(':').append(var12);
                     }
                  }
               }
            }
         }

         return var8.toString();
      } else {
         return "";
      }
   }

   private void mgbzFBnGwW(LongSet var1) {
      LongOpenHashSet var2 = new LongOpenHashSet(var1.size());
      LongIterator var3 = var1.iterator();

      while (var3.hasNext()) {
         long var4 = var3.nextLong();
         if (!SGVulkanite.edgeChunk(ChunkPos.getX(var4), ChunkPos.getZ(var4))) {
            var2.add(var4);
         }
      }

      LongOpenHashSet var22 = this.drawnForFaces;
      this.drawnForFaces = var2;
      SGVulkanite.setDrawnForFaces(var2);
      if (var22 != null && fJfrCDPbQw) {
         LongOpenHashSet var23 = new LongOpenHashSet();

         for (int var5 = 0; var5 < 2; var5++) {
            LongOpenHashSet var6 = var5 == 0 ? var2 : var22;
            LongOpenHashSet var7 = var5 == 0 ? var22 : var2;
            LongIterator var8 = var6.iterator();

            while (var8.hasNext()) {
               long var9 = var8.nextLong();
               if (!var7.contains(var9)) {
                  int var11 = ChunkPos.getX(var9);
                  int var12 = ChunkPos.getZ(var9);

                  for (int[] var16 : fWbnWLqQrh) {
                     long var17 = ChunkPos.pack(var11 + var16[0], var12 + var16[1]);
                     if (var2.contains(var17)) {
                        var23.add(var17);
                     }
                  }
               }
            }
         }

         LongIterator var24 = var23.iterator();

         while (var24.hasNext()) {
            long var25 = var24.nextLong();
            int var26 = ChunkPos.getX(var25);
            int var27 = ChunkPos.getZ(var25);
            int var10 = this.realChunks.groundMin(var26, var27);
            int var28 = this.realChunks.top(var26, var27);
            if (var10 != Integer.MIN_VALUE && var28 != Integer.MIN_VALUE) {
               SGVulkanite.remeshing = true;

               try {
                  this.level.setSectionRangeDirty(var26, var10 - 1 >> 4, var27, var26, var28 - 1 >> 4, var27);
               } finally {
                  SGVulkanite.remeshing = false;
               }

               this.edgeMeshes++;
            }
         }
      }
   }

   public int[] fadeCounts() {
      return new int[]{this.animating.size(), this.handedOver.size(), this.maskLoaded, this.maskDrawn};
   }

   private void mcXsnUFKOC() {
      SGVulkanite.drainShown(this.animating);
      if (!this.animating.isEmpty()) {
         long var1 = Util.getMillis();
         short var3 = 128;
         boolean var4 = false;
         LongIterator var5 = this.animating.iterator();

         while (var5.hasNext()) {
            long var6 = var5.nextLong();
            byte var8 = this.mzaaPiHCbX(var6, var1, this.drawnBefore.contains(var6));
            if (!mZMxaMdUnw(var8)) {
               var5.remove();
               var4 |= var8 == -1;
            }

            int var9 = ChunkPos.getX(var6) - this.maskOriginX;
            int var10 = ChunkPos.getZ(var6) - this.maskOriginZ;
            if (var9 >= 0 && var10 >= 0 && var9 < var3 && var10 < var3) {
               this.mask.put(var10 * var3 + var9, var8);
               this.goneSumsStale = true;
            }
         }

         if (var4) {
            this.maskDirty = true;
            this.tiles.mBLWbDkulY();
         }

         this.maskWrites++;
      }
   }

   private boolean myePAUqWcW(int var1, int var2, int var3) {
      int var4 = this.realChunks.groundMin(var1, var2);
      int var5 = this.realChunks.top(var1, var2);
      if (var3 > 1 && var4 != Integer.MIN_VALUE && var5 != Integer.MIN_VALUE && !(this.maskCamY < var4 - 8)) {
         LevelChunk var6 = this.level.getChunkSource().getChunk(var1, var2, ChunkStatus.FULL, false);
         if (var6 == null) {
            return true;
         }

         boolean var7 = false;

         for (int var8 = var4 - 1 >> 4; var8 <= var5 - 1 >> 4; var8++) {
            if (!(Math.abs(var8 * 16 + 8 - this.maskCamY) > this.maskReachY + 8.0)) {
               int var9 = this.level.getSectionIndexFromSectionY(var8);
               if (var9 >= 0 && var9 < var6.getSections().length && !var6.getSection(var9).hasOnlyAir()) {
                  boolean var10 = fsczXKaxkM
                     ? SodiumChunks.ready(var1, var8, var2)
                     : this.minecraft
                        .levelRenderer
                        .isSectionCompiledAndVisible(
                           new BlockPos(var1 * 16 + 8, var8 * 16 + 8, var2 * 16 + 8),
                           Util.toMillis((Double)this.minecraft.options.chunkSectionFadeInTime().get())
                        );
                  if (var10) {
                     var7 = true;
                  } else if (var7) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return true;
      }
   }

   private boolean muMROFieae(int var1, int var2) {
      if (fsczXKaxkM && SGVulkanite.edgeChunk(var1, var2)) {
         return true;
      }

      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      return var3 != Integer.MIN_VALUE && var4 != Integer.MIN_VALUE && (this.maskCamY - var3 > this.maskReachY || var4 - this.maskCamY > this.maskReachY);
   }

   private boolean mJzbVLxtAq(int var1, int var2) {
      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      if (var3 == Integer.MIN_VALUE || var4 == Integer.MIN_VALUE) {
         return false;
      }

      if (fsczXKaxkM && !this.side && SGVulkanite.edgeChunk(var1, var2)) {
         return false;
      }

      if (!(this.maskCamY - var3 > this.maskReachY) && !(var4 - this.maskCamY > this.maskReachY)) {
         long var5 = ChunkPos.pack(var1, var2);
         long var7 = Util.getMillis();
         LevelChunk var9 = this.level.getChunkSource().getChunk(var1, var2, ChunkStatus.FULL, false);
         if (var9 == null) {
            return false;
         }

         for (int var10 = var3 - 1 >> 4; var10 <= var4 - 1 >> 4; var10++) {
            boolean var11 = fsczXKaxkM
               ? SodiumChunks.ready(var1, var10, var2)
               : this.minecraft
                  .levelRenderer
                  .isSectionCompiledAndVisible(
                     new BlockPos(var1 * 16 + 8, var10 * 16 + 8, var2 * 16 + 8), Util.toMillis((Double)this.minecraft.options.chunkSectionFadeInTime().get())
                  );
            if (!var11) {
               int var12 = this.level.getSectionIndexFromSectionY(var10);
               var11 = var12 >= 0 && var12 < var9.getSections().length && var9.getSection(var12).hasOnlyAir();
            }

            if (!var11) {
               this.readySince.remove(var5);
               return false;
            }
         }

         long var13 = this.readySince.computeIfAbsent(var5, var2x -> var7);
         return var7 - var13 >= 750L;
      } else {
         return false;
      }
   }

   public List<String> statusLines(int var1) {
      ChVQZCTouP var2 = this.generator;
      long var3 = Math.max(1L, this.builds.get());
      ArrayList var5 = new ArrayList();
      var5.add(
         String.format(
            Locale.ROOT,
            "SGVulkanite | %s generator | %d fps | LOD pass %.2f ms CPU | %s | full block detail to %,.0f blocks",
            var2 == null ? "starting" : var2.name(),
            var1,
            this.frameMillis,
            this.mzUikixTyS(),
            this.fullDetailBlocks
         )
      );
      var5.add(
         String.format(
            Locale.ROOT,
            "build %.1f ms/tile (%.1f generating) on %d threads | %,d tiles built",
            this.buildNanos.get() / 1000000.0 / var3,
            this.generateNanos.get() / 1000000.0 / var3,
            this.threads,
            this.builds.get()
         )
      );
      String var6 = var2 == null ? null : var2.gpuStatus();
      if (var6 != null) {
         var5.add(var6);
      }

      if (this.tiles != null && this.renderer != null) {
         var5.add(this.tiles.status());
         CvzwRtBnYg var7 = this.importJob;
         if (this.realGen != null) {
            var5.add(this.realGen.status());
         }

         if (var7 != null && var7.running()) {
            var5.add("import: " + var7.status());
         }

         var5.add("LOD pass: " + this.tiles.msNSczDHQK() + String.format(Locale.ROOT, ", record %.2f ms", this.drawMs));
         String var8 = this.renderer.gpuTimes();
         if (var8 != null) {
            var5.add(var8);
         }

         var5.add(
            String.format(
               Locale.ROOT,
               "GPU %d / %d MB | %d models, %d face tiles, %d explored chunks, %d tiles from disk",
               this.renderer.usedBytes() >> 20,
               this.renderer.allocatedBytes() >> 20,
               this.models.count(),
               this.faceTiles.count(),
               this.realChunks.size(),
               this.cacheHits.get()
            )
         );
      }

      return var5;
   }

   private String mzUikixTyS() {
      double[] var1 = this.areaBox;
      if (var1 != null && this.config.generatedAreaOnly) {
         return String.format(Locale.ROOT, "generated area %,.0f x %,.0f chunks", (var1[2] - var1[0]) / 16.0, (var1[3] - var1[1]) / 16.0);
      } else {
         return Double.isInfinite(this.radiusShown) ? "radius to the world border" : String.format(Locale.ROOT, "radius %,.0f chunks", this.radiusShown / 16.0);
      }
   }

   public List<String> debugLines() {
      ChVQZCTouP var1 = this.generator;
      ArrayList var2 = new ArrayList();
      var2.add(
         String.format(
            Locale.ROOT,
            "%s, %s, full detail to %,.0f blocks, quality %.1f px",
            var1 == null ? "starting" : var1.name(),
            this.mzUikixTyS(),
            this.fullDetailBlocks,
            this.config.detailPixels
         )
      );
      if (this.tiles != null && this.renderer != null) {
         var2.add(
            String.format(
               Locale.ROOT,
               "LOD %.2f ms CPU a frame, %,d tiles queued, %d workers, GPU %d / %d MB%s",
               this.frameMillis,
               this.tiles.mmHDGGjbSN(),
               this.threads,
               this.renderer.usedBytes() >> 20,
               this.renderer.allocatedBytes() >> 20,
               this.renderer.halfSize() ? ", half size" : ""
            )
         );
         String var3 = this.renderer.gpuTimes();
         if (var3 != null) {
            var2.add(var3);
         }
      }

      return var2;
   }

   public boolean drawsHalfSize() {
      CvRHpTQXHG var1 = this.renderer;
      return var1 != null && var1.halfSize();
   }

   public double[] frameStats(int var1) {
      int var2 = Math.min(var1, Math.min(this.frameCount, this.frameTimes.length));
      long[] var3 = new long[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.frameTimes[this.frameCount - 1 - var4 & this.frameTimes.length - 1];
      }

      Arrays.sort(var3);
      double var11 = 0.0;

      for (long var9 : var3) {
         var11 += var9;
      }

      return var2 == 0
         ? new double[3]
         : new double[]{var11 / var2 / 1000000.0, var3[Math.min(var2 - 1, (int)(var2 * 0.99))] / 1000000.0, var3[var2 - 1] / 1000000.0};
   }

   public String visibilityPotential(int var1, int var2) {
      return this.tiles == null ? "" : this.tiles.miRbnKiPDk(var1, var2);
   }

   public String cullingPotential() {
      return this.tiles == null ? "" : this.tiles.mtTnGLlxvh();
   }

   public String gpuMemory() {
      return this.renderer == null ? "" : "GPU " + (this.renderer.usedBytes() >> 20) + "/" + (this.renderer.budgetBytes() >> 20) + " MB";
   }

   public String meshProbe(int var1, int var2, int var3) {
      long var4 = CuwVFBfMMU.mREJRjUjvl(var1, var2, var3);
      CmsamUmyQE var6 = new CmsamUmyQE();
      var6.mNczZFpMVv(var4, this.minY, this.maxY);
      this.realChunks.fill(var6);
      var6.edges = this.realChunks::runsInto;
      long var7 = this.realChunks.stamp(CuwVFBfMMU.mawNzrERSG(var4), CuwVFBfMMU.mOVzPgZQHi(var4), 1 << CuwVFBfMMU.miQpAOWzgo(var4));
      CJQLlfAXcW var9 = this.tileCache();
      CNBtxeUJKp.NGTdjjJhPb var10 = var9 != null && var7 != Long.MIN_VALUE ? var9.read(var4, this.meshers.get().mItRqPNfCu(), var7) : null;
      CNBtxeUJKp.NGTdjjJhPb var11 = this.buildTile(var4);
      StringBuilder var12 = new StringBuilder(
         "stamp "
            + Long.toHexString(var7)
            + " cache "
            + (var9 != null)
            + " cached "
            + (var10 == null ? "none" : Arrays.toString(var10.faceCounts()))
            + " buildTile "
            + (var11 == null ? "null" : Arrays.toString(var11.faceCounts()))
            + " generator "
            + this.generator
            + " onlyReal "
            + CMgnelgVHr.onlyReal
            + ", locked "
            + var6.mabHGKoCOU()
      );
      if (!var6.mabHGKoCOU()) {
         this.generator().generate(var6, this.models, this.biomes);
      }

      var6.finish();
      var12.append(", solid columns after fill ").append(this.columnsWith(var6, var0 -> !var0.isAir())[0]);
      var6.mGsxfEKdKp(Math.min(var6.frSateMnxE, 16), this.models, true);
      var12.append(", after coarsen ").append(this.columnsWith(var6, var0 -> !var0.isAir())[0]);
      int var13 = var6.mhypWPXUdW(var2, var3);
      var12.append(", column:");

      for (int var14 = var6.muodlpdBlO(var13); var14 < var6.mISYuSMBNI(var13); var14++) {
         int var15 = var6.mkIMZiVylj(var14);
         var12.append(' ')
            .append(var6.mGABhJVvYP(var14))
            .append("..")
            .append(var6.top(var14))
            .append(" m")
            .append(var15)
            .append(this.models.hasFace(var15, 1) ? "U" : "-")
            .append(this.models.isEmpty(var15) ? "e" : "");
      }

      CNBtxeUJKp.NGTdjjJhPb var16 = this.meshers.get().mesh(var4, var6);
      var12.append(", faces ").append(Arrays.toString(var16.faceCounts()));
      return var12.toString();
   }

   public String whyNotDrawn(int var1, int var2) {
      return this.tiles == null ? "" : this.tiles.mARsTzEMQh(var1, var2);
   }

   public String quadBreakdown() {
      return this.tiles == null ? "" : this.tiles.moMoRHLMzQ();
   }

   public String gpuTimes() {
      return this.renderer == null ? null : this.renderer.gpuTimes();
   }

   public double @Nullable [] gpuFrame() {
      return this.renderer == null ? null : this.renderer.gpuFrame();
   }

   public int[] waterKept() {
      return this.renderer == null ? new int[]{0, 0} : this.renderer.waterKept();
   }

   public int visibleQuads() {
      return this.renderer == null ? -1 : this.renderer.visibleQuads();
   }

   public long quadsDrawn() {
      return this.quadsDrawn;
   }

   public String tilesByLevel() {
      return this.tiles == null ? "no tiles" : this.tiles.mdDOIhOcVG();
   }

   public long[] drawnNow() {
      return this.tiles == null ? null : this.tiles.mENLWFPAqe();
   }

   public int coarserNow(long[] var1) {
      return this.tiles == null ? -1 : this.tiles.mDINBnFluu(var1);
   }

   public int[] builtNear(double var1) {
      return this.tiles == null ? null : this.tiles.mDRKpVDVIy(var1);
   }

   public int readyTiles() {
      return this.tiles == null ? 0 : this.tiles.mJbnsuHJma();
   }

   public int knownTiles() {
      return this.tiles == null ? 0 : this.tiles.mCOAsBRWhR();
   }

   public String status() {
      ChVQZCTouP var1 = this.generator;
      StringBuilder var2 = new StringBuilder("SGVulkanite: Generator ")
         .append(var1 == null ? "not started" : var1.name())
         .append(", ")
         .append(this.models.count())
         .append(" models, ")
         .append(this.faceTiles.count())
         .append(" face tiles, ")
         .append(this.realChunks.size())
         .append(" explored chunks, ")
         .append(this.realGen == null ? "" : this.realGen.status() + ", ")
         .append(this.cacheHits.get())
         .append(" tiles from the disk cache");
      String var3 = var1 == null ? null : var1.gpuStatus();
      if (var3 != null) {
         var2.append(", ").append(var3);
      }

      var2.append(", vanilla chunks ").append(this.maskDrawn).append('/').append(this.maskLoaded).append(" drawn");
      var2.append(", seam ").append(CbazvQOycl.mjHgXkcswe()).append(" sections");
      long var4 = Math.max(1L, this.builds.get());
      var2.append(String.format(", %.1f ms/tile (%.1f generating)", this.buildNanos.get() / 1000000.0 / var4, this.generateNanos.get() / 1000000.0 / var4));
      if (this.tiles != null && this.renderer != null) {
         var2.append(", ")
            .append(this.tiles.status())
            .append(" | ")
            .append(this.tiles.msNSczDHQK())
            .append(String.format(Locale.ROOT, ", record %.2f ms, pass %.2f ms", this.drawMs, this.frameMillis))
            .append(", GPU ")
            .append(this.renderer.usedBytes() >> 20)
            .append('/')
            .append(this.renderer.allocatedBytes() >> 20)
            .append(" MB");
      }

      return var2.toString();
   }

   public void stopBackgroundWork() {
      if (this.realGen != null) {
         this.realGen.mBcJOfMFFN();
      }

      Thread var1 = this.learnWatch;
      if (var1 != null) {
         var1.interrupt();
      }

      CEiuPcBuSN.stopAgain();
      Thread var2 = this.fastPathCheck;
      if (var2 != null) {
         var2.interrupt();
      }

      if (this.generator instanceof CtmDKEAmhZ var3 && var3.terrain().mtlQTWbJjW() != null) {
         var3.terrain().mtlQTWbJjW().stopLayingOut();
      }

      if (this.generator instanceof CnGVsaJpEC var6 && var6.flatStructures() != null) {
         var6.flatStructures().stopLayingOut();
      }

      if (this.realStructures != null) {
         this.realStructures.stop();
      }

      if (var2 != null) {
         try {
            var2.join(5000L);
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @Override
   public void close() {
      if (this.realGen != null) {
         this.realGen.mBcJOfMFFN();
      }

      Thread var1 = this.fastPathCheck;
      if (var1 != null) {
         var1.interrupt();
      }

      if (this.generator instanceof CtmDKEAmhZ var2 && var2.terrain().mtlQTWbJjW() != null) {
         var2.terrain().mtlQTWbJjW().stopLayingOut();
      }

      if (this.generator instanceof CnGVsaJpEC var9 && var9.flatStructures() != null) {
         var9.flatStructures().stopLayingOut();
      }

      if (this.realStructures != null) {
         this.realStructures.stop();
      }

      CvzwRtBnYg var10 = this.importJob;
      if (var10 != null) {
         var10.cancel();
      }

      if (this.minecraft.player != null) {
         int var12 = this.minecraft.player.chunkPosition().x();
         int var4 = this.minecraft.player.chunkPosition().z();
         int var5 = this.minecraft.options.getEffectiveRenderDistance() + 2;

         for (int var6 = var12 - var5; var6 <= var12 + var5; var6++) {
            for (int var7 = var4 - var5; var7 <= var4 + var5; var7++) {
               LevelChunk var8 = this.level.getChunkSource().getChunk(var6, var7, false);
               if (var8 != null && this.mmFikDlCXZ(var8)) {
                  this.realChunks.capture(var8);
               }
            }
         }
      }

      ObjectIterator var13 = this.touchedChunks.values().iterator();

      while (var13.hasNext()) {
         LevelChunk var16 = (LevelChunk)var13.next();
         if (this.mmFikDlCXZ(var16)) {
            this.realChunks.capture(var16);
         }
      }

      this.mPGKSgVKuo();
      this.beams.save();
      this.touchedChunks.clear();
      this.touched.clear();
      if (this.serverBuilds != null) {
         this.serverBuilds.close();
      }

      this.realChunks.close();
      this.muBKzSOlbn();
      this.closed = true;
      if (this.workers instanceof ThreadPoolExecutor var14) {
         var14.getQueue().clear();
      }

      this.workers.shutdown();
      if (this.tiles != null) {
         this.tiles.mkErvSXOTH();
      }

      CJQLlfAXcW var15 = this.tileCache;
      if (var15 != null) {
         CompletableFuture.runAsync(() -> {
            var15.save();
            var15.close();
         });
      }

      for (CJQLlfAXcW var21 : this.retiredCaches) {
         CompletableFuture.runAsync(() -> {
            var21.save();
            var21.close();
         });
      }

      for (CAAbNRWDTB.View var24 : this.views) {
         if (var24 != null) {
            this.muiiiiXmTh(var24);
         }
      }

      MemoryUtil.memFree(this.mask);
      if (this.renderer != null && !this.side) {
         RenderSystem.queueFencedTask(this.renderer::close);
         this.renderer = null;
      }

      ChVQZCTouP var20 = this.generator;
      if (var20 != null) {
         var20.close();
      }
   }

   static {
      if (CnvPBNQPyk.ON) {
         CnvPBNQPyk.install();
      }

      fXtlmdaQKX = !"false".equals(System.getProperty("sgvulkanite.tilecache"));
      fNvLJHDTQS = System.getProperty("sgvulkanite.autopos");
      fXwtmOVQUZ = System.getProperty("sgvulkanite.autoturn");
      fXaxYAvFMW = Integer.getInteger("sgvulkanite.autoquit", 0);
      fKGfSfKzqK = System.getProperty("sgvulkanite.autofly");
      fcVkoWxbSa = Double.parseDouble(System.getProperty("sgvulkanite.autofov", "0"));
      AUTO_SHOT = System.getProperty("sgvulkanite.autoshot") == null
         ? null
         : Arrays.stream(System.getProperty("sgvulkanite.autoshot").split(",")).mapToDouble(Double::parseDouble).toArray();
      fMUebGEWsw = System.getProperty("sgvulkanite.autoperf");
      fkPrJORSsM = System.getProperty("sgvulkanite.modelfarpx") != null || System.getProperty("sgvulkanite.drawgeometry") != null;
      fXLBAovXpo = !"false".equals(System.getProperty("sgvulkanite.farshift"));
      fecQYkjtjn = !"false".equals(System.getProperty("sgvulkanite.coarsedepth"));
      fEyyQtZYlv = Long.getLong("sgvulkanite.startgap", 1000L);
      fNSQkVpJWq = ConcurrentHashMap.newKeySet();
      fzSygAsMOQ = Boolean.getBoolean("sgvulkanite.nofastcheck");
      LOD_RESOLUTION = System.getProperty("sgvulkanite.lodresolution") == null
         ? null
         : SGVulkaniteConfig.LodResolution.valueOf(System.getProperty("sgvulkanite.lodresolution").toUpperCase(Locale.ROOT));
      fAvuhrAopA = Integer.getInteger("sgvulkanite.apumovingworkers", 1);
      fIsHDPavhu = Boolean.getBoolean("sgvulkanite.realfineonly");
      fmejWpmpHs = !"false".equals(System.getProperty("sgvulkanite.holdloaded"));
      fvqqMDlnxd = new WeakReference<>(null);
      fjMJxTbBuC = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("mac");
      fmOaWNYtNG = Long.getLong("sgvulkanite.flawlessmillis", 60000L) * 1000000L;
      PORTAL_VIEWS = !"false".equals(System.getProperty("sgvulkanite.portalviews"));
      viewTrace = "";
      viewTraces = new ConcurrentHashMap<>();
      fsczXKaxkM = CompatMixins.on("sodium", "sodium");
      drawing = true;
      PACK_VIEWS = !"false".equals(System.getProperty("sgvulkanite.packviews"));
      frYmIOWsVw = Long.getLong("sgvulkanite.lodfadelag", 0L);
      fWbnWLqQrh = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      fJfrCDPbQw = !"false".equals(System.getProperty("sgvulkanite.edgemesh"));
   }

   public interface NDibymkdPA {
      CvzwRtBnYg start(CeBZoWXXxt.NanNkmMaEG var1) throws IOException;
   }

   public interface NvweAHWFRA {
      void check(CmsamUmyQE var1, boolean var2, CmsamUmyQE var3, CNBtxeUJKp.NGTdjjJhPb var4, CNFwdzIlkO var5, boolean var6, float var7);
   }

   private static final class View {
      CvRHpTQXHG ftexMikCKy;
      CQcLIIrVsI tiles;
      long fLScyjavXr;
   }
}
