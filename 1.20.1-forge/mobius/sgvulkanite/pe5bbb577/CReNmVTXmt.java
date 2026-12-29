package mobius.sgvulkanite.pe5bbb577;

import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.io.IOException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.pc67daf3f.CGhYUiugor;
import mobius.seedgen.pc67daf3f.CMbyHNvHHS;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CdgybSMueM;
import mobius.seedgen.pc67daf3f.CrTqrOLcrt;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CgZkprwoND;
import mobius.sgvulkanite.blaze.CqNcAbhwRY;
import mobius.sgvulkanite.blaze.CzHtwrGELl;
import mobius.sgvulkanite.compat.GlaNotice;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.SodiumChunks;
import mobius.sgvulkanite.compat.terraforged.TerraForgedCompat;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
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
import mobius.sgvulkanite.p0be83a4f.COdjUeeqzs;
import mobius.sgvulkanite.p0be83a4f.CefDmIjmhc;
import mobius.sgvulkanite.p0be83a4f.CnWXvsJtqo;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.p22eee3a4.CDkoAWiPea;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p3812cd76.CAWikYNxCl;
import mobius.sgvulkanite.p3812cd76.CCkakLNotC;
import mobius.sgvulkanite.p3812cd76.CGmSozTlAy;
import mobius.sgvulkanite.p3812cd76.CIXORGIszh;
import mobius.sgvulkanite.p3812cd76.CVkqqqEKti;
import mobius.sgvulkanite.p3812cd76.CepSnOtSjj;
import mobius.sgvulkanite.p3812cd76.CgTRNVKFMm;
import mobius.sgvulkanite.p3812cd76.CkoRntwzkV;
import mobius.sgvulkanite.p3812cd76.ClwkerkvJn;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import mobius.sgvulkanite.p3812cd76.CocwYxrLIa;
import mobius.sgvulkanite.p3812cd76.CtoLeuhcCk;
import mobius.sgvulkanite.p5c08d3e6.CSJdqLvVfN;
import mobius.sgvulkanite.p5c08d3e6.CZGPGuGQve;
import mobius.sgvulkanite.p5c08d3e6.CZVsPZwkcE;
import mobius.sgvulkanite.p5c08d3e6.CdSieEHTPe;
import mobius.sgvulkanite.p5c08d3e6.CgweoRNqvB;
import mobius.sgvulkanite.p5c08d3e6.CrYiZJjtaT;
import mobius.sgvulkanite.p5e399bb6.CGJsDBSdzE;
import mobius.sgvulkanite.p5e399bb6.CKmeauQsSS;
import mobius.sgvulkanite.p5e399bb6.CWhYzmMaPD;
import mobius.sgvulkanite.p5e399bb6.CYIeNkcYDa;
import mobius.sgvulkanite.p5e399bb6.CloudDepth;
import mobius.sgvulkanite.p5e399bb6.CrnEoSvxBf;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p70db3921.CuLRvsfgOl;
import mobius.sgvulkanite.p70db3921.Quads;
import mobius.sgvulkanite.p75891403.ChIiMGZwtV;
import mobius.sgvulkanite.pf47f8a2d.CAZWbsLOMG;
import mobius.sgvulkanite.pf47f8a2d.CEhAmDUDmg;
import mobius.sgvulkanite.pf47f8a2d.CEwgbRNJzB;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer.RenderChunkInfo;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher.CompiledChunk;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher.RenderChunk;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class CReNmVTXmt implements AutoCloseable {
   private final Minecraft minecraft;
   private ClientLevel level;
   private final SGVulkaniteConfig config;
   private final CDkoAWiPea faceTiles = new CDkoAWiPea();
   private final CtsZTmlPsa models;
   private final Cikeqxiaas biomes = new Cikeqxiaas();
   private final CmNqIqOPFR realChunks;
   private final CWlQMxAogo beams;
   private long beamsReadAt;
   private final CWlQMxAogo.NjoLZRdaQf beamSink = this::mgOoPUHlOj;
   private int[] beamTexels = new int[64];
   private int beamCount;
   private final @Nullable RemoteBuilds serverBuilds;
   private final ExecutorService workers;
   private int threads;
   private boolean side;
   private final int minY;
   private final int maxY;
   private final ThreadLocal<CwXxShgCBY> buffers = ThreadLocal.withInitial(CwXxShgCBY::new);
   private final ThreadLocal<CuLRvsfgOl> meshers;
   private volatile @Nullable CgTRNVKFMm generator;
   private final Thread setup;
   private @Nullable CwjcJoXDeI renderer;
   private volatile @Nullable CutaKGufcl tiles;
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
   private volatile @Nullable CVkqqqEKti tileCache;
   private volatile boolean tileCacheTried;
   private final Object tileCacheLock = new Object();
   private static final boolean fTcHNZkdWx;
   private final AtomicLong renderedFrames = new AtomicLong();
   private volatile boolean genBenchRunning;
   private static final int fWHTtAkHHt = 6;
   private static final int fEYNJinxsT = 24;
   private static final int faIpWWXOkL = 8;
   private static final long fbSvaYVXgI = 8000000000L;
   private @Nullable CiavSMhXoO perf;
   private final Matrix4f lastViewProjection = new Matrix4f();
   private double lastCameraX;
   private static final String fYnKElWZWK;
   private static final String fAuWYXFeVP;
   private static final int fJwlxydvXh;
   private static final String fXGoTtbduZ;
   private static final double flLRSSYVkk;
   private boolean autoPlaced;
   private long autoTurnedAt;
   private long autoFlewAt;
   private static final double @Nullable [] AUTO_SHOT;
   private int autoShots;
   private long autoFlyLogged;
   private double lastCameraY;
   private double lastCameraZ;
   private long lastMoved;
   private static final String fvELlmHXKV;
   private final long startedAt = System.nanoTime();
   private boolean autoPerfDone;
   private long quadsVersion = -1L;
   long lastFlushNanos;
   private int appliedModels = -1;
   private static final boolean foStGmigBQ;
   private final long[] remakeCounts = new long[3];
   private static final boolean frCVzoqSnB;
   private static final double fzokRITPwg = 262144.0;
   private static final double fRdzGYCYAg = 200000.0;
   private static final double fXxzvLwRSq = 2048.0;
   private static final SGVulkaniteConfig.@Nullable LodResolution LOD_RESOLUTION;
   private final CefDmIjmhc.NLhdzWPcMZ checkedLive = new CefDmIjmhc.NLhdzWPcMZ();
   private final CefDmIjmhc.NLhdzWPcMZ checkedRead = new CefDmIjmhc.NLhdzWPcMZ();
   private static final long fRAbMoFbwo;
   private static final Set<String> foMtqrnswj;
   private final ConcurrentLinkedQueue<int[]> laidOut = new ConcurrentLinkedQueue<>();
   private @Nullable CgweoRNqvB realStructures;
   private static final boolean fIvzEgprjP;
   private @Nullable Thread fastPathCheck;
   private volatile @Nullable ResourceKey<Biome> playerBiome;
   private volatile long playerChunk = Long.MIN_VALUE;
   private volatile long searchedFrom = Long.MIN_VALUE;
   private long notedAt;
   private @Nullable Thread learnWatch;
   private static final long fniaCPSvSl = 5000L;
   private static final int farGyjKIJh = 640;
   private final List<CVkqqqEKti> retiredCaches = new CopyOnWriteArrayList<>();
   private int bestStrideSeen;
   private static @Nullable String buildAndMods;
   private final AtomicLongArray levelNanos = new AtomicLongArray(21);
   private final AtomicLongArray levelBuilt = new AtomicLongArray(21);
   private static final int fmGhkhtqms;
   private final AtomicInteger building = new AtomicInteger();
   private volatile boolean apu;
   private static final int fihuySUTwh = 3;
   private final ConcurrentHashMap<Long, Integer> failedFills = new ConcurrentHashMap<>();
   public static volatile CReNmVTXmt.@Nullable NOpuvMrJnX meshCheck;
   private static final long fdrUomhuDQ = 30000L;
   private final Long2LongOpenHashMap touched = new Long2LongOpenHashMap();
   private final Long2LongOpenHashMap firstTouched = new Long2LongOpenHashMap();
   private final Long2ObjectOpenHashMap<LevelChunk> touchedChunks = new Long2ObjectOpenHashMap();
   private static final long fGiOmtHPna = 1000L;
   private static final long fvvhBHfUEC = 10000L;
   private static final int fJcKCKANOx = 64;
   private long lastSave = Util.m_137550_();
   private long slowSince;
   private boolean slowSaid;
   private static final long fhuyKSWzfD = 60000L;
   private static final long fgSzVVPnjY = 5000L;
   private final LongOpenHashSet leaving = new LongOpenHashSet();
   private long leavingCheckedAt;
   private static final boolean fpGIlAyMXK;
   private static final boolean fObyXjPtxe;
   private static final byte fIvNwibXhj = 1;
   private static final byte fSAKGJueLO = 2;
   private final Long2ByteOpenHashMap held = new Long2ByteOpenHashMap();
   private final Long2LongOpenHashMap heldUnloadedAt = new Long2LongOpenHashMap();
   private static final long flbewDQIZC = 5000L;
   private long heldChanges;
   private long heldReleased;
   private long heldCheckedAt;
   private volatile @Nullable CAZWbsLOMG importJob;
   private boolean importsOffered;
   private boolean importAnnounced;
   private final boolean exploredBefore;
   private @Nullable CIXORGIszh realGen;
   private static WeakReference<Object> fxHTCPuIYE;
   private static final boolean faUYNpPrkz;
   private static final long fwFUNLBCeA = 180000L;
   private final long startedMillis = System.currentTimeMillis();
   private static final long fxEfXyQUAy = 1200L;
   private static final String fzEVAyULih = "open.time";
   private static final long fUcKTZjtZg;
   public static final boolean PORTAL_VIEWS;
   private static final int fPEYXepMjD = 2;
   private static final long ftKOqZDMlq = 10000000000L;
   private final CReNmVTXmt.View[] views = new CReNmVTXmt.View[2];
   private int viewsThisFrame;
   public static volatile int viewsMade;
   public static volatile long viewFrames;
   public static volatile String viewTrace;
   private long sideMaskAt;
   private static final double fnwXjisZpH = 1.0737418E9F;
   private double ripRadius;
   private double areaX = Double.NaN;
   private double areaZ = Double.NaN;
   private double[] areaBox;
   private long ripGrown;
   private final ByteBuffer mask = MemoryUtil.memCalloc(16384);
   private volatile boolean maskDirty = true;
   private static final boolean flWdGzgYMN;
   private static final boolean fsjJZUoKYl;
   private boolean maskPending;
   public static volatile boolean drawing;
   public static volatile boolean paused;
   private final long[] frameTimes = new long[512];
   private int frameCount;
   private long lastFrame;
   private long quadsDrawn;
   private static final long fZqouBAsOh = 750L;
   private final Long2LongOpenHashMap loadedAt = new Long2LongOpenHashMap();
   private final Long2LongOpenHashMap readySince = new Long2LongOpenHashMap();
   private int maskLoaded;
   private int maskDrawn;
   private int maskRecheck;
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
   private LongOpenHashSet drawnBefore = new LongOpenHashSet();
   private final LongArrayList goneNow = new LongArrayList();
   private LongOpenHashSet drawnNow = new LongOpenHashSet();
   private long maskHash;
   private int maskQuarterX = Integer.MIN_VALUE;
   private int maskQuarterZ = Integer.MIN_VALUE;
   private static final double fGTdcRkSKF = 32.0;
   private final Long2LongOpenHashMap handedOver = new Long2LongOpenHashMap();
   private final LongOpenHashSet animating = new LongOpenHashSet();
   private long maskWrites;
   private static final long fcgEiWvuAs;
   private final Long2IntOpenHashMap auditBefore = new Long2IntOpenHashMap();
   private int whyLogged;
   private int stackLogged;
   private int auditTick;
   private @Nullable LongOpenHashSet drawnForFaces;
   private static final int[][] flgjsGPOKr;
   public long edgeMeshes;
   public long completeDrops;
   private @Nullable LongSet completeBefore;
   private static final boolean fciGfmpNie;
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
      CVkqqqEKti var1 = this.tileCache;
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
               : " misses: " + var1.freQgGXVJi[0] + " not there, " + var1.freQgGXVJi[1] + " other explored chunks, " + var1.freQgGXVJi[2] + " other"
         );
   }

   private CReNmVTXmt(Minecraft var1, ClientLevel var2, SGVulkaniteConfig var3, boolean var4) {
      this.side = var4;
      this.minecraft = var1;
      this.level = var2;
      this.config = var3;
      this.models = new CtsZTmlPsa(var1, this.faceTiles);
      this.models.blockEntities().mKFdiUIElJ(var1);
      this.meshers = ThreadLocal.withInitial(
         () -> new CuLRvsfgOl(this.models, this.renderer != null && this.renderer.packedOpaque(), this.config.detailPixels, this.biomes)
      );
      this.realChunks = new CmNqIqOPFR(
         var3.maxRealChunks, var3.saveExplored ? exploredFolder(var1, var2) : null, this.models, this.biomes, var2.m_9598_().m_255025_(Registries.f_256952_)
      );
      this.realChunks.visitedOnly(var3.visitedOnly);
      this.beams = new CWlQMxAogo(var3.saveExplored ? exploredFolder(var1, var2) : null);
      this.serverBuilds = Replay.local(var1) == null && !Replay.active(var1)
         ? new RemoteBuilds(this.realChunks, var2.m_46472_().m_135782_().toString(), var3.saveExplored ? exploredFolder(var1, var2) : null)
         : null;
      if (!var4) {
         SeedCheck.reset();
      }

      this.exploredBefore = this.realChunks.savedRegions() > 0;
      this.minY = var2.m_141937_();
      this.maxY = var2.m_141937_() + var2.m_141928_();
      this.apu = CGJsDBSdzE.mzBjbvJROZ();
      CocwYxrLIa.fcNFGZiLmo = this.apu;
      int var5 = var3.threads <= 0 && this.apu ? Math.max(2, Runtime.getRuntime().availableProcessors() / 4) : var3.workerThreads();
      this.threads = var4 ? Math.max(2, var5 / 2) : var5;
      AtomicInteger var6 = new AtomicInteger();
      ThreadFactory var7 = var1x -> {
         int var2x = var6.incrementAndGet();
         Thread var3x = new Thread(() -> {
            FrameGate.number(var2x);
            var1x.run();
         }, "SGVulkanite worker #" + var2x);
         var3x.setDaemon(true);
         var3x.setPriority(2);
         return var3x;
      };
      int var8 = Math.min(this.threads, Math.max(2, this.threads / 4));
      this.workers = new ThreadPoolExecutor(var8, var8, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>(), var7);
      IntegratedServer var9 = Replay.local(var1);
      ServerLevel var10 = var9 == null ? null : var9.m_129880_(var2.m_46472_());
      int var11 = TerraForgedCompat.worldReady(var10);
      if (!var4) {
         CChjTdTlJe.mGAXGTlObC(var11 >= 0, var11 >= 0 ? var11 : CChjTdTlJe.fwMlxSBsKZ, CChjTdTlJe.fwMlxSBsKZ);
      }

      this.realGen = var4 ? null : this.makeRealGen(var10);
      this.setup = new Thread(this::mTWhmosKTk, "SGVulkanite generator setup");
      this.setup.setDaemon(true);
      this.setup.start();
   }

   private static @Nullable Path exploredFolder(Minecraft var0, ClientLevel var1) {
      ResourceLocation var2 = var1.m_46472_().m_135782_();
      Path var3;
      if (Replay.active(var0)) {
         var3 = Replay.folder(var0);
         if (var3 == null) {
            return null;
         }
      } else if (Replay.local(var0) != null) {
         var3 = Replay.local(var0).m_129843_(LevelResource.f_78182_);
         var3 = Migration.folder(var3);
      } else {
         var3 = MultiplayerClient.serverFolder(var0);
         if (var3 == null) {
            return null;
         }
      }

      return var3.resolve(var2.m_135827_()).resolve(var2.m_135815_());
   }

   public static CReNmVTXmt create(Minecraft var0, ClientLevel var1, SGVulkaniteConfig var2) {
      SGVulkanite.LOGGER.info("SGVK D0098 {} {} {}", new Object[]{var1.m_46472_().m_135782_(), var2.workerThreads(), var2.distanceChunks});
      return new CReNmVTXmt(var0, var1, var2, false);
   }

   public static CReNmVTXmt createSide(Minecraft var0, ClientLevel var1, SGVulkaniteConfig var2) {
      SGVulkanite.LOGGER.info("SGVK D0099 {}", var1.m_46472_().m_135782_());
      return new CReNmVTXmt(var0, var1, var2, true);
   }

   public boolean side() {
      return this.side;
   }

   private @Nullable CIXORGIszh makeRealGen(@Nullable ServerLevel var1) {
      return (this.config.realGeneration || CIXORGIszh.ON) && var1 != null && !CIXORGIszh.OFF
         ? new CIXORGIszh(var1, this.realChunks, this.config.realGenerationChunks, () -> {
            CutaKGufcl var1x = this.tiles;
            return var1x == null || var1x.mYuPNtcLev();
         })
         : null;
   }

   private void mdxqKshUqR() {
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
      if (var1 != this.level && var1.m_46472_() == this.level.m_46472_()) {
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
         ServerLevel var2 = var1 == null ? null : var1.m_129880_(this.level.m_46472_());
         int var3 = TerraForgedCompat.worldReady(var2);
         CChjTdTlJe.mGAXGTlObC(var3 >= 0, var3 >= 0 ? var3 : CChjTdTlJe.fwMlxSBsKZ, CChjTdTlJe.fwMlxSBsKZ);
         this.threads = this.config.threads <= 0 && this.apu ? Math.max(2, Runtime.getRuntime().availableProcessors() / 4) : this.config.workerThreads();
         this.mdxqKshUqR();
         this.realGen = this.makeRealGen(var2);
         if (this.realGen != null && !this.setup.isAlive()) {
            this.realGen.start();
         }

         CReNmVTXmt.View var4 = this.views[0];
         this.views[0] = null;
         if (var4 != null && var4.tiles != null) {
            this.tiles = var4.tiles;
            this.renderer = var4.ftkEjUHEbR;
         } else {
            this.renderer = null;
         }

         this.maskDirty = true;
         SGVulkanite.LOGGER.info("SGVK D0100 {}", this.level.m_46472_().m_135782_());
      }
   }

   public void demote() {
      if (!this.side) {
         this.side = true;
         if (this.realGen != null) {
            this.realGen.meFrmdBtAS();
            this.realGen = null;
         }

         this.threads = Math.max(2, this.threads / 2);
         this.mdxqKshUqR();

         for (int var1 = 0; var1 < 2; var1++) {
            if (this.views[var1] != null) {
               this.mgGfTlhEZO(this.views[var1]);
               this.views[var1] = null;
            }
         }

         if (this.renderer != null && this.tiles != null) {
            CReNmVTXmt.View var2 = new CReNmVTXmt.View();
            var2.ftkEjUHEbR = this.renderer;
            var2.tiles = this.tiles;
            var2.fWXeWjCsKN = System.nanoTime();
            this.views[0] = var2;
         } else if (this.renderer != null) {
            CPvxafAVlw.mMzjYIHQUY(this.renderer::close);
            this.renderer = null;
         }

         this.tiles = null;
         this.maskDirty = true;
         SGVulkanite.LOGGER.info("SGVK D0101 {}", this.level.m_46472_().m_135782_());
      }
   }

   public String tilesNow() {
      CutaKGufcl var1 = this.tiles;
      return var1 == null ? "none" : var1.mAnfNtwhTj() + "/" + var1.mawdqMNneQ() + "/" + var1.mWViiFxdIA();
   }

   public String viewTiles() {
      StringBuilder var1 = new StringBuilder();

      for (CReNmVTXmt.View var5 : this.views) {
         if (var5 != null && var5.tiles != null) {
            var1.append(var5.tiles.mAnfNtwhTj()).append('/').append(var5.tiles.mawdqMNneQ()).append('/').append(var5.tiles.mWViiFxdIA()).append(' ');
         }
      }

      return var1.toString().trim();
   }

   public ClientLevel level() {
      return this.level;
   }

   public String foliageDensity(int var1, int var2, int var3, int var4, String var5) {
      return this.generator() instanceof CtoLeuhcCk var6 ? var6.foliageDensity(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.treeDensity(var1, var2, var3, var4) : "not seedgen";
   }

   public Map<Long, String> trunks(int var1, int var2, int var3, String var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.trunks(var1, var2, var3, var4) : Map.of();
   }

   public Map<Long, String> trunks(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.trunks(var1, var2, var3) : Map.of();
   }

   public long exactHash(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.exactHash(var1, var2, var3) : 0L;
   }

   public String shapeCount(int var1, int var2, int var3, String var4, int var5) {
      return this.generator() instanceof CtoLeuhcCk var6 ? var6.shapeCount(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public int partialTiles() {
      return this.tiles == null ? 0 : this.tiles.mRRJjwiAGD();
   }

   public long cacheHits() {
      return this.cacheHits.get();
   }

   public int fadingTiles() {
      return this.tiles == null ? 0 : this.tiles.mkdmjDVlpA();
   }

   public String groundDiff(int var1, int var2, int var3, int[] var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.groundDiff(var1, var2, var3, var4) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3, int var4, String var5) {
      return this.generator() instanceof CtoLeuhcCk var6 ? var6.treeDensity(var1, var2, var3, var4, var5) : "not seedgen";
   }

   public String treeDensity(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.treeDensity(var1, var2, var3) : "not seedgen";
   }

   public String iceAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.iceAudit(var1, var2, var3) : "not seedgen";
   }

   public String[] biomeGrid(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.biomeGrid(var1, var2, var3) : new String[0];
   }

   public String trunkAudit(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.trunkAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String spikeAudit(int var1, int var2, int var3, int var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.spikeAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String columnProbe(int var1, int var2) {
      return this.generator() instanceof CtoLeuhcCk var3 ? var3.columnProbe(var1, var2) : "not seedgen";
   }

   public String leafAudit(int var1, int var2, int var3, String var4) {
      return this.generator() instanceof CtoLeuhcCk var5 ? var5.leafAudit(var1, var2, var3, var4) : "not seedgen";
   }

   public String startGenBench(int var1, int var2, Consumer<String> var3) {
      if (this.genBenchRunning) {
         return "SGVulkanite: Genbench is already running";
      } else if (this.generator instanceof CtoLeuhcCk var4 && var4.gpuReady()) {
         this.genBenchRunning = true;
         Thread var6 = new Thread(() -> {
            try {
               this.mUZDBfeGKb(var4, var1, var2, var3);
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

   private void mUZDBfeGKb(CtoLeuhcCk var1, int var2, int var3, Consumer<String> var4) throws Exception {
      long[][] var5 = new long[2][3456];

      for (int var6 = 0; var6 < 2; var6++) {
         int var7 = 0;

         for (int var8 = 0; var8 < 6; var8++) {
            int var9 = CqDxvKXvBA.mTGmsjlVvp(var8);
            int var10 = Math.floorDiv(var2, var9) + (var6 == 0 ? -32 : 8);
            int var11 = Math.floorDiv(var3, var9) - 12;

            for (int var12 = 0; var12 < 24; var12++) {
               for (int var13 = 0; var13 < 24; var13++) {
                  var5[var6][var7++] = CqDxvKXvBA.mTvccGlUTp(var8, (var10 + var12) * var9, (var11 + var13) * var9);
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
         int var26 = this.maSZnmPUjs(var1, var19, var34, var18, var24 + 8000000000L);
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

   private int maSZnmPUjs(CtoLeuhcCk var1, long[] var2, int var3, boolean var4, long var5) throws Exception {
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

                  CwXxShgCBY var10x = this.buffers.get();
                  var10x.mIYjgfrnRh(var2[var9x], this.minY, this.maxY);
                  this.realChunks.fill(var10x);
                  var10x.edges = this.realChunks::runsInto;
                  if (!var10x.mTeVVQZYiJ()) {
                     var1.generate(var10x, this.models, this.biomes);
                  }

                  var1.forget(var2[var9x]);
                  var10x.finish();
                  var10x.mVSLtGdlSj(Math.min(var10x.fJYJIUJYPe, 16), this.models, true);
                  this.meshers.get().mZcQxeQTvC(var2[var9x], var10x);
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

   public CwXxShgCBY[] generateTiles(long[] var1, int var2) throws Exception {
      CgTRNVKFMm var3 = this.generator();
      CwXxShgCBY[] var4 = new CwXxShgCBY[var1.length];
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

                  CwXxShgCBY var6x = this.buffers.get();
                  var6x.mIYjgfrnRh(var1[var5x], this.minY, this.maxY);
                  this.realChunks.fill(var6x);
                  var6x.edges = this.realChunks::runsInto;
                  if (!var6x.mTeVVQZYiJ()) {
                     for (int var7x = 0; var7x < 2000 && !var3.ready(var6x); var7x++) {
                        var3.prefetch(var1[var5x]);
                        Thread.sleep(5L);
                     }

                     var3.generate(var6x, this.models, this.biomes);
                  }

                  var3.forget(var1[var5x]);
                  var6x.finish();
                  CwXxShgCBY var8x = new CwXxShgCBY();
                  var8x.mvSuMNKEZv(var6x);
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

   public String tileDifference(CwXxShgCBY var1, CwXxShgCBY var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      int var5 = 0;

      for (int var6 = 0; var6 < 1024; var6++) {
         String var7 = this.mhiLunRQHF(var1, var6);
         String var8 = this.mhiLunRQHF(var2, var6);
         if (!var7.equals(var8) && var5++ < var3) {
            int var9 = var1.flTmwsbifn + var6 % 32 * var1.fJYJIUJYPe;
            int var10 = var1.fqTsxLUCjG + var6 / 32 * var1.fJYJIUJYPe;
            var4.append("\n  column ").append(var9).append(' ').append(var10).append(":\n    first  ").append(var7).append("\n    second ").append(var8);
         }
      }

      return var5 == 0 ? "" : var5 + " columns differ" + var4;
   }

   public int[] columnsWith(CwXxShgCBY var1, Predicate<BlockState> var2) {
      byte var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < 1024; var5++) {
         boolean var6 = false;
         int var7 = var1.mYubXIDqBc(var5);

         for (int var8 = var1.mjQlFnEiMu(var5); var7 < var8; var7++) {
            BlockState var9 = this.models.stateOf(var1.mzEAWjwUjf(var7));
            if (var9 != null && var2.test(var9)) {
               var6 = true;
               var4 += var1.top(var7) - var1.mYZIOOrRhy(var7);
            }
         }

         var3 += var6 ? 1 : 0;
      }

      return new int[]{var3, var4};
   }

   public BlockState stateOf(CwXxShgCBY var1, int var2) {
      return this.models.stateOf(var1.mzEAWjwUjf(var2));
   }

   public Holder<Biome> spanBiome(CwXxShgCBY var1, int var2) {
      return this.biomes.holderOf(var1.mwxkLEXWJX(var2));
   }

   private String mhiLunRQHF(CwXxShgCBY var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = var1.mYubXIDqBc(var2);

      for (int var5 = var1.mjQlFnEiMu(var2); var4 < var5; var4++) {
         BlockState var6 = this.models.stateOf(var1.mzEAWjwUjf(var4));
         Holder var7 = this.biomes.holderOf(var1.mwxkLEXWJX(var4));
         var3.append(var1.mYZIOOrRhy(var4))
            .append("..")
            .append(var1.top(var4))
            .append(' ')
            .append(var6 == null ? "air" : var6.m_60734_().m_7705_().replace("block.minecraft.", ""))
            .append(" (")
            .append(var7 == null ? "?" : var7.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("[unregistered]").replace("minecraft:", ""))
            .append(") ");
      }

      return var3.toString();
   }

   public String benchTiles(long[] var1, int var2) throws Exception {
      this.generator();

      for (long var6 : var1) {
         this.mRwiqGBWeS(var6);
      }

      Thread.sleep(Integer.getInteger("sgvulkanite.benchgpuwait", 2000).intValue());
      CuLRvsfgOl.NHvQWglPCk[] var32 = new CuLRvsfgOl.NHvQWglPCk[var1.length];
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
                              if (CqDxvKXvBA.maJATEUhNT(var1[var11x]) == 0) {
                                 for (int var14 : var38) {
                                    if (CqDxvKXvBA.maJATEUhNT(var1[var14]) == 0
                                       && Math.abs(CqDxvKXvBA.x(var1[var14]) - CqDxvKXvBA.x(var1[var11x])) <= var10
                                       && Math.abs(CqDxvKXvBA.z(var1[var14]) - CqDxvKXvBA.z(var1[var11x])) <= var10) {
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
                           var8[CqDxvKXvBA.maJATEUhNT(var1[var8x])] += System.nanoTime() - var9x;
                           var9[CqDxvKXvBA.maJATEUhNT(var1[var8x])]++;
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
               var8[CqDxvKXvBA.maJATEUhNT(var1[var39])] += System.nanoTime() - var6x;
               var9[CqDxvKXvBA.maJATEUhNT(var1[var39])]++;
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
         CuLRvsfgOl.NHvQWglPCk var18 = var32[var17];
         long var19 = var1[var17];
         if (var18 != null) {
            int var21 = Arrays.stream(var18.faceCounts()).sum();
            int[] var22 = var16
               ? Quads.expand(
                  Arrays.copyOf(var18.opaque(), var21 * 2),
                  CqDxvKXvBA.mOJNjArjJy(var19),
                  CqDxvKXvBA.myXvDAMGur(var19),
                  CqDxvKXvBA.maJATEUhNT(var19),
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
                  var30 = var30 * 31L + (var29 == null ? 0 : var29.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("[unregistered]").hashCode());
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

   public String quadsAt(int var1, int var2, int var3) {
      return this.quadsAt(0, var1, var2, var3);
   }

   public String quadsAt(int var1, int var2, int var3, int var4) {
      long var5 = CqDxvKXvBA.mTvccGlUTp(var1, var2, var4);
      CuLRvsfgOl.NHvQWglPCk var7 = this.buildTile(var5);
      if (var7 == null) {
         return "none";
      }

      boolean var8 = this.renderer != null && this.renderer.packedOpaque();
      int var9 = Arrays.stream(var7.faceCounts()).sum();
      int[] var10 = var8
         ? Quads.expand(Arrays.copyOf(var7.opaque(), var9 * 2), CqDxvKXvBA.mOJNjArjJy(var5), CqDxvKXvBA.myXvDAMGur(var5), var1, var7.packY())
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
               .append(var25 == null ? "?" : var25.m_60734_().m_7705_().replace("block.minecraft.", ""))
               .append(" light ")
               .append(Integer.toHexString(var10[var13 + 3] >>> 24 & 0xFF))
               .append(" | ");
         }
      }

      return var12.toString();
   }

   public String grassProbe(int var1, int var2, int var3) {
      CuLRvsfgOl.NHvQWglPCk var4 = this.buildTile(CqDxvKXvBA.mTvccGlUTp(var1, var2, var3));
      if (var4 == null) {
         return "none";
      }

      int var5 = this.models.idFor(Blocks.f_50034_.m_49966_());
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
      Reference var2 = this.level.m_9598_().m_255025_(Registries.f_256952_).m_255043_(var1);
      CMbyHNvHHS.NPodjheKBF var3 = CrTqrOLcrt.foliageFor(var2);
      int var4 = 0;
      TreeMap var5 = new TreeMap();

      for (int var6 = 0; var3 != null && var6 < 1000; var6++) {
         BlockState[] var7 = CMbyHNvHHS.mCQSnyzPgQ(12345L, var6 * 7, 70, var6 * 13, Blocks.f_50440_.m_49966_(), var3);
         if (var7 != null) {
            var4++;
            var5.merge(var7[0].m_60734_().toString(), 1, Integer::sum);
         }
      }

      StringBuilder var12 = new StringBuilder();

      for (int var13 = 0; var3 != null && var13 < var3.kinds().length; var13++) {
         CMbyHNvHHS.NvqBXuBnof var8 = var3.kinds()[var13];

         String var9;
         try {
            var9 = String.valueOf(var8.provider().m_213972_(RandomSource.m_216335_(var13), new BlockPos(var13, 70, var13)));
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
         + var1.m_135782_()
         + " covered "
         + CrTqrOLcrt.covers(var2)
         + " foliage "
         + (var3 == null ? "null" : var3.kinds().length + " kinds, " + var3.perColumn() + " per column")
         + " direct hits "
         + var4
         + " "
         + var5;
   }

   public String plantAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.plantAudit(var1, var2, var3) : "not seedgen";
   }

   private void mmCQXkrMgA() {
      if (fYnKElWZWK != null || fAuWYXFeVP != null || fXGoTtbduZ != null || AUTO_SHOT != null || fJwlxydvXh != 0) {
         LocalPlayer var1 = this.minecraft.f_91074_;
         if (var1 != null) {
            double var2 = (System.nanoTime() - this.startedAt) / 1.0E9;
            if (fYnKElWZWK != null && !this.autoPlaced) {
               this.autoPlaced = true;
               String[] var4 = fYnKElWZWK.split(",");
               var1.m_150110_().f_35935_ = true;
               var1.m_6034_(Double.parseDouble(var4[0]), Double.parseDouble(var4[1]), Double.parseDouble(var4[2]));
               if (var4.length > 3) {
                  var1.m_146926_(Float.parseFloat(var4[3]));
                  var1.f_19860_ = var1.m_146909_();
               }
            }

            if (fAuWYXFeVP != null) {
               String[] var11 = fAuWYXFeVP.split(":");
               long var5 = System.nanoTime();
               if (var2 >= (var11.length > 1 ? Double.parseDouble(var11[1]) : 0.0) && this.autoTurnedAt != 0L) {
                  float var7 = var1.m_146908_() + (float)(Double.parseDouble(var11[0]) * (var5 - this.autoTurnedAt) / 1.0E9);
                  var1.m_146922_(var7);
                  var1.f_19859_ = var7;
               }

               this.autoTurnedAt = var5;
            }

            if (fXGoTtbduZ != null) {
               String[] var12 = fXGoTtbduZ.split(":");
               long var13 = System.nanoTime();
               if (var2 >= (var12.length > 1 ? Double.parseDouble(var12[1]) : 0.0) && this.autoFlewAt != 0L) {
                  double var14 = Double.parseDouble(var12[0]) * (var13 - this.autoFlewAt) / 1.0E9;
                  double var9 = Math.toRadians(var1.m_146908_());
                  var1.m_6034_(var1.m_20185_() - Math.sin(var9) * var14, var1.m_20186_(), var1.m_20189_() + Math.cos(var9) * var14);
                  if (flLRSSYVkk != 0.0) {
                     SGVulkanite.testZoom = (float)(1.0 + flLRSSYVkk * Math.sin(var2 * Math.PI));
                  }

                  if ((long)var2 != this.autoFlyLogged) {
                     this.autoFlyLogged = (long)var2;
                     SGVulkanite.LOGGER
                        .info(
                           "SGVK D0102 {} {} {} {} {} {}",
                           new Object[]{
                              (int)var1.m_20185_(),
                              (int)var1.m_20186_(),
                              (int)var1.m_20189_(),
                              (int)var1.m_146908_(),
                              var1.m_150110_().f_35935_,
                              var1.m_7500_()
                           }
                        );
                  }
               }

               this.autoFlewAt = var13;
            }

            if (AUTO_SHOT != null && this.autoShots < AUTO_SHOT.length && var2 >= AUTO_SHOT[this.autoShots]) {
               this.autoShots++;
               this.minecraft
                  .execute(
                     () -> Screenshot.m_92289_(
                        this.minecraft.f_91069_,
                        this.minecraft.m_91385_(),
                        var1x -> this.minecraft.execute(() -> this.minecraft.f_91065_.m_93076_().m_93785_(var1x))
                     )
                  );
            }

            if (fJwlxydvXh > 0 && var2 >= fJwlxydvXh) {
               this.minecraft.m_91395_();
            }
         }
      }
   }

   public int drawnTopAt(int var1, int var2) {
      CutaKGufcl var3 = this.tiles;
      return var3 == null ? Integer.MIN_VALUE : var3.mPZaTENAFa(var1, var2);
   }

   public CDkoAWiPea faceTiles() {
      return this.faceTiles;
   }

   public @Nullable CutaKGufcl tiles() {
      return this.tiles;
   }

   public CmNqIqOPFR realChunks() {
      return this.realChunks;
   }

   public void startPerf(int var1) {
      this.startPerf(var1, false);
   }

   public void startPerf(int var1, boolean var2) {
      if (this.perf != null) {
         this.perf.mYtHNwfFKf();
      }

      this.perf = new CiavSMhXoO(this, var1, var2 ? CNALfNcBqE.ab() : null, false);
   }

   public int startPerfWater() {
      if (this.perf != null) {
         this.perf.mYtHNwfFKf();
      }

      List var1 = CNALfNcBqE.water();
      this.perf = new CiavSMhXoO(this, 6, var1, false);
      return var1.size() * 7;
   }

   public int startPerfFull() {
      if (this.perf != null) {
         this.perf.mYtHNwfFKf();
      }

      List var1 = CNALfNcBqE.full();
      this.perf = new CiavSMhXoO(this, 2, var1, true);
      return var1.stream().mapToInt(var0 -> var0.settleSeconds() + 2 + 1).sum();
   }

   public boolean stopPerf() {
      CiavSMhXoO var1 = this.perf;
      if (var1 == null) {
         return false;
      }

      var1.mYtHNwfFKf();
      this.perf = null;
      return true;
   }

   public boolean perfRunning() {
      return this.perf != null;
   }

   private void mcBPkKBWlt() {
      if (this.perf == null) {
         int var1 = Mth.m_14045_(this.config.blockModels, 0, ConfigValues.BLOCK_MODELS.length - 1);
         if (var1 != this.appliedModels && !foStGmigBQ) {
            float var2 = ConfigValues.BLOCK_MODELS[var1];
            CwjcJoXDeI.drawGeometry = var2 >= 0.0F;
            CwjcJoXDeI.modelFarPixels = Math.max(0.0F, var2);
         }

         this.appliedModels = var1;
      }
   }

   public @Nullable Boolean drawsTerrain() {
      CgTRNVKFMm var1 = this.generator;
      return var1 == null ? null : var1 != CgTRNVKFMm.NONE;
   }

   public @Nullable String generatorStatus() {
      CgTRNVKFMm var1 = this.generator;
      return var1 == null ? null : var1.gpuStatus();
   }

   public @Nullable String buildsStatus() {
      return this.serverBuilds == null ? null : this.serverBuilds.status();
   }

   public String generatorName() {
      CgTRNVKFMm var1 = this.generator;
      return var1 == null ? "none yet" : var1.name();
   }

   public @Nullable Boolean runsSeedGen() {
      CgTRNVKFMm var1 = this.generator;
      return var1 == null ? null : var1 instanceof CtoLeuhcCk;
   }

   public CgTRNVKFMm generatorForPerf() {
      return this.generator;
   }

   public int threads() {
      return this.threads;
   }

   public SGVulkaniteConfig config() {
      return this.config;
   }

   public String levelHistogram() {
      return this.tiles == null ? "" : this.tiles.mIcAkIROEf();
   }

   public @Nullable CHGMGBDNqn seedGenSampler() {
      return this.generator instanceof CtoLeuhcCk var1 ? var1.terrain().mAcsIPtmRR() : null;
   }

   public @Nullable COGRzFzblz seedTerrain() {
      return this.generator instanceof CtoLeuhcCk var1 ? var1.terrain() : null;
   }

   public @Nullable CGmSozTlAy customGenerator() {
      return this.generator instanceof CGmSozTlAy var1 ? var1 : null;
   }

   public int awaitingDataTiles() {
      return this.tiles == null ? 0 : this.tiles.mNnQOwQrMg();
   }

   public String remakeWhy() {
      CutaKGufcl var1 = this.tiles;
      if (var1 == null) {
         return "none";
      }

      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < 8; var3++) {
         if (var1.fvVnEuoVpj[var3] > 0L) {
            var2.append(' ')
               .append(CutaKGufcl.fPtutuFjel[var3])
               .append(' ')
               .append(var1.fvVnEuoVpj[var3])
               .append('/')
               .append(var1.feqqaXHuJh[var3])
               .append('/')
               .append(var1.fKPubTnmcn[var3]);
         }
      }

      return var2.append(" | kept same ")
         .append(var1.fnhZJFAtcZ)
         .append(" | ghosts ")
         .append(var1.fYlejpfmAe)
         .append(" | held ")
         .append(this.heldChanges)
         .append(" changes, ")
         .append(this.held.size())
         .append(" chunks, released ")
         .append(this.heldReleased)
         .toString();
   }

   public long[] remakeCounts() {
      CutaKGufcl var1 = this.tiles;
      return new long[]{
         this.remakeCounts[0], this.remakeCounts[1], this.remakeCounts[2], var1 == null ? 0L : var1.fdVgyxxwdM, var1 == null ? 0L : var1.ftCXKZJeeT
      };
   }

   public long[] buildCounters() {
      return new long[]{this.builds.get(), this.buildNanos.get(), this.threads};
   }

   private static boolean mvhVGtILvu(double var0, double var2, double var4, double var6, double[] var8) {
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

   private static double mstWfZTJTC(List<CwjcJoXDeI.NdIKjEVLJO> var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = Double.MAX_VALUE;
      double[] var15 = new double[2];

      for (CwjcJoXDeI.NdIKjEVLJO var17 : var0) {
         var15[0] = 0.0;
         var15[1] = Double.MAX_VALUE;
         if (mvhVGtILvu(var1, var7, var17.ox(), var17.ox() + var17.width(), var15)
            && mvhVGtILvu(var3, var9, var17.minY(), var17.maxY() + 1.0, var15)
            && mvhVGtILvu(var5, var11, var17.oz(), var17.oz() + var17.width(), var15)) {
            var13 = Math.min(var13, var15[0]);
         }
      }

      return var13;
   }

   @SafeVarargs
   private static double nearestLod(double var0, double var2, double var4, List<CwjcJoXDeI.NdIKjEVLJO>... var6) {
      double var7 = Double.MAX_VALUE;
      List[] var9 = var6;
      int var10 = var9.length;

      for (int var11 = 0; var11 < var10; var11++) {
         for (CwjcJoXDeI.NdIKjEVLJO var14 : var9[var11]) {
            double var15 = Math.max(0.0, Math.max(var14.ox() - var0, var0 - (var14.ox() + var14.width())));
            double var17 = Math.max(0.0, Math.max(var14.minY() - var2, var2 - (var14.maxY() + 1.0)));
            double var19 = Math.max(0.0, Math.max(var14.oz() - var4, var4 - (var14.oz() + var14.width())));
            var7 = Math.min(var7, var15 * var15 + var17 * var17 + var19 * var19);
         }
      }

      return var7 == Double.MAX_VALUE ? var7 : Math.sqrt(var7);
   }

   private CwjcJoXDeI.NjOkJYZJlv mKAbpPagBa(CwjcJoXDeI.NjOkJYZJlv var1, List<CwjcJoXDeI.NdIKjEVLJO> var2) {
      if (frCVzoqSnB && !var2.isEmpty() && !ShaderPacks.inUse() && CWhYzmMaPD.mkqzKxPRXD() == 0.0F) {
         Matrix4fc var3 = var1.projection();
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
         double var23 = mstWfZTJTC(var2, var4, var6, var8, var15, var17, var19);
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
               double var48 = mstWfZTJTC(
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
               Matrix4f var54 = new Matrix4f().scaling(var47, var47, 1.0F).mul(var3);
               Matrix4f var49 = new Matrix4f(var54).mul(var14);
               return new CwjcJoXDeI.NjOkJYZJlv(
                  var14,
                  var49,
                  var54,
                  var4 + var15 * var45,
                  var6 + var17 * var45,
                  var8 + var19 * var45,
                  var1.maskOriginX(),
                  var1.maskOriginZ(),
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
      CwjcJoXDeI var1 = this.renderer;
      return var1 == null ? "no renderer" : var1.lightStatus();
   }

   public double @Nullable [] areaBox() {
      return this.areaBox;
   }

   public int builtOutsideArea() {
      return this.areaBox == null ? 0 : this.tiles.mIRFTGCNGH(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
   }

   public int[] builtAround(double var1, double var3, double var5) {
      return this.tiles.mPzULFlDKZ(var1 - var5, var3 - var5, var1 + var5, var3 + var5);
   }

   public void remakeAllTiles() {
      if (this.tiles != null) {
         this.tiles.mnZiUYjQli();
      }
   }

   public int ghostCount() {
      return this.tiles == null ? 0 : this.tiles.myEsxSxMob();
   }

   public String ghostStats() {
      return this.tiles == null ? "" : this.tiles.fYlejpfmAe + " made, " + this.tiles.ffAHaXrcwA + " fade ins, " + this.tiles.fvqPduBxqw + " refused";
   }

   public @Nullable CwjcJoXDeI renderer() {
      return this.renderer;
   }

   public int maskOriginX() {
      return this.maskOriginX;
   }

   public int maskOriginZ() {
      return this.maskOriginZ;
   }

   public String queuedKeys() {
      return this.tiles == null ? "" : this.tiles.mdjkhSUsaO();
   }

   public String queuedList() {
      return this.tiles == null ? "" : this.tiles.mbWcNlgSPp();
   }

   public int queuedTiles() {
      return this.tiles == null ? 0 : this.tiles.mawdqMNneQ();
   }

   public long uploadedBytes() {
      return this.tiles == null ? 0L : this.tiles.fHZOVfZQSg;
   }

   public int[] leftChunk(int var1, int var2) {
      long var3 = this.realChunks.storedAt(var1, var2);
      if (var3 < 0L && this.realChunks.has(var1, var2)) {
         var3 = 0L;
      }

      return var3 >= 0L && this.tiles != null ? this.tiles.mqdFbZiETy(var1 * 16 + 8, var2 * 16 + 8, var3) : new int[]{-1, 0};
   }

   public long modelQuadsDrawn() {
      CutaKGufcl var1 = this.tiles;
      long var2 = 0L;
      if (var1 != null) {
         for (CwjcJoXDeI.NdIKjEVLJO var5 : var1.mjMfsnLGdi()) {
            var2 += var5.count() / 4;
         }
      }

      return var2;
   }

   public String meshProbe(int var1, int var2, int var3) {
      long var4 = CqDxvKXvBA.mTvccGlUTp(var1, var2, var3);
      CwXxShgCBY var6 = new CwXxShgCBY();
      var6.mIYjgfrnRh(var4, this.minY, this.maxY);
      this.realChunks.fill(var6);
      var6.edges = this.realChunks::runsInto;
      long var7 = this.realChunks.stamp(CqDxvKXvBA.mOJNjArjJy(var4), CqDxvKXvBA.myXvDAMGur(var4), 1 << CqDxvKXvBA.maJATEUhNT(var4));
      CVkqqqEKti var9 = this.tileCache();
      CuLRvsfgOl.NHvQWglPCk var10 = var9 != null && var7 != Long.MIN_VALUE ? var9.read(var4, this.meshers.get().mTFbMZNdkO(), var7) : null;
      CuLRvsfgOl.NHvQWglPCk var11 = this.buildTile(var4);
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
            + CmNqIqOPFR.onlyReal
            + ", locked "
            + var6.mTeVVQZYiJ()
      );
      if (!var6.mTeVVQZYiJ()) {
         this.generator().generate(var6, this.models, this.biomes);
      }

      var6.finish();
      var12.append(", solid columns after fill ").append(this.columnsWith(var6, var0 -> !var0.m_60795_())[0]);
      var6.mVSLtGdlSj(Math.min(var6.fJYJIUJYPe, 16), this.models, true);
      var12.append(", after coarsen ").append(this.columnsWith(var6, var0 -> !var0.m_60795_())[0]);
      int var13 = var6.mWSzykpBsJ(var2, var3);
      var12.append(", column:");

      for (int var14 = var6.mYubXIDqBc(var13); var14 < var6.mjQlFnEiMu(var13); var14++) {
         int var15 = var6.mzEAWjwUjf(var14);
         var12.append(' ')
            .append(var6.mYZIOOrRhy(var14))
            .append("..")
            .append(var6.top(var14))
            .append(" m")
            .append(var15)
            .append(this.models.hasFace(var15, 1) ? "U" : "-")
            .append(this.models.isEmpty(var15) ? "e" : "");
      }

      CuLRvsfgOl.NHvQWglPCk var16 = this.meshers.get().mZcQxeQTvC(var4, var6);
      var12.append(", faces ").append(Arrays.toString(var16.faceCounts()));
      return var12.toString();
   }

   public String whyNotDrawn(int var1, int var2) {
      return this.tiles == null ? "" : this.tiles.mVExUnSMtC(var1, var2);
   }

   public int knownTiles() {
      return this.tiles == null ? 0 : this.tiles.mWViiFxdIA();
   }

   public boolean drawsHalfSize() {
      CwjcJoXDeI var1 = this.renderer;
      return var1 != null && var1.drawsHalfSize();
   }

   public String timings() {
      return this.tiles == null
         ? ""
         : String.format(Locale.ROOT, "LOD pass %.2f ms CPU: %s, record %.2f ms", this.frameMillis, this.tiles.mtNkWuKVpz(), this.drawMs);
   }

   public String tileBench(int var1, int var2) {
      CgTRNVKFMm var3 = this.generator;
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
               CwXxShgCBY var20 = new CwXxShgCBY();
               var20.mIYjgfrnRh(CqDxvKXvBA.mBcaepbyik(var9, var18, var19), this.minY, this.maxY);
               var3.generate(var20, this.models, this.biomes);
               var20.finish();
               var13++;
               if (var9 == 0) {
                  var5.put(CqDxvKXvBA.mBcaepbyik(0, var18, var19), var20);
               } else {
                  for (byte var21 = 0; var21 < 1024; var21 += 37) {
                     int var22 = var20.flTmwsbifn + (var21 & 31) * var20.fJYJIUJYPe + var20.fJYJIUJYPe / 2;
                     int var23 = var20.fqTsxLUCjG + (var21 >> 5) * var20.fJYJIUJYPe + var20.fJYJIUJYPe / 2;
                     CwXxShgCBY var24 = (CwXxShgCBY)var5.get(CqDxvKXvBA.mBcaepbyik(0, Math.floorDiv(var22, 32), Math.floorDiv(var23, 32)));
                     if (var24 != null) {
                        int var25 = myNDZxyxZY(var20, var21);
                        int var26 = myNDZxyxZY(var24, var24.mWSzykpBsJ(var22, var23));
                        if (var25 != Integer.MIN_VALUE && var26 != Integer.MIN_VALUE) {
                           var14 += Math.abs(var25 - var26);
                           var16++;
                           var17 += mUdZOKcsZi(var20, var21) == mUdZOKcsZi(var24, var24.mWSzykpBsJ(var22, var23)) ? 1 : 0;
                        }
                     }
                  }
               }
            }
         }

         AtomicLongArray var27 = CGmSozTlAy.FAR_TIMES;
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

         AtomicLongArray var30 = CGmSozTlAy.TELLUS_TIMES;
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

   private static int mUdZOKcsZi(CwXxShgCBY var0, int var1) {
      return var0.mjQlFnEiMu(var1) > var0.mYubXIDqBc(var1) ? var0.mwxkLEXWJX(var0.mjQlFnEiMu(var1) - 1) : -1;
   }

   private static int myNDZxyxZY(CwXxShgCBY var0, int var1) {
      int var2 = Integer.MIN_VALUE;

      for (int var3 = var0.mYubXIDqBc(var1); var3 < var0.mjQlFnEiMu(var1); var3++) {
         var2 = Math.max(var2, var0.top(var3));
      }

      return var2;
   }

   public String sandboxCheck(int var1, int var2, int var3) {
      IntegratedServer var4 = Replay.local(this.minecraft);
      ServerLevel var5 = var4 == null ? null : var4.m_129880_(this.level.m_46472_());
      if (var5 == null) {
         return "no world generator here (multiplayer)";
      }

      ExecutorService var6 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         CpfqMYBwHy var7 = new CpfqMYBwHy(var5, var6);
         long var8 = System.nanoTime();
         Long2ObjectOpenHashMap var10 = var7.mCIzlwqeTa(var1, var2, var3);
         long var11 = (System.nanoTime() - var8) / 1000000L;
         Long2ObjectOpenHashMap var13 = CefDmIjmhc.real(var10);
         Long2ObjectOpenHashMap var14 = var7.mtsGPBiycm();
         CgTRNVKFMm var15 = this.generator();
         var8 = System.nanoTime();
         StringBuilder var16 = new StringBuilder();

         try {
            if (var15 instanceof CtoLeuhcCk var17) {
               CefDmIjmhc.NLhdzWPcMZ var18 = new CefDmIjmhc.NLhdzWPcMZ();
               CefDmIjmhc.NLhdzWPcMZ var19 = new CefDmIjmhc.NLhdzWPcMZ();

               for (int var23 : new int[]{2, 1}) {
                  CdgybSMueM.candidate(var23);
                  Long2ObjectOpenHashMap var24 = null;
                  long var25 = Long.MAX_VALUE;

                  for (int var27 = 0; var27 < 3; var27++) {
                     long var28 = System.nanoTime();
                     var24 = CefDmIjmhc.mCTnVZIDfN(var17.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY, true);
                     var25 = Math.min(var25, (System.nanoTime() - var28) / 1000000L);
                  }

                  (var23 == 2 ? var18 : var19).mhWtqoLkwU(var14, var24);
                  var16.append("\n  ground ")
                     .append(var23 == 2 ? "live" : "read")
                     .append(' ')
                     .append(var25)
                     .append(" ms ")
                     .append(CefDmIjmhc.mEcxFRMzrn(var14, var24));
               }

               CdgybSMueM.candidate(0);
               var16.append("\n  verdict ").append(CnWXvsJtqo.mIYTdLICBQ(var18, var19).report());
               this.checkedLive.mhWtqoLkwU(var14, var18.mIbDCCYeyp());
               this.checkedRead.mhWtqoLkwU(var14, var19.mIbDCCYeyp());
            }

            Long2ObjectOpenHashMap var42 = CefDmIjmhc.mMsKsfMcQP(var15, this.models, this.biomes, var1, var2, var3, this.minY, this.maxY);
            var16.append("\n  with features (as gated now) ").append(CefDmIjmhc.mEcxFRMzrn(var13, var42));
            if (var15 instanceof CtoLeuhcCk var44) {
               Long2ObjectOpenHashMap var45 = CefDmIjmhc.mCTnVZIDfN(var44.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY, true);
               if (var5.m_6042_().f_63856_()) {
                  Long2ObjectOpenHashMap var47 = CefDmIjmhc.mIkxTtJxWt(var10, new Long2IntOpenHashMap());
                  var16.append("\n  ")
                     .append(
                        CefDmIjmhc.mfBnKkhsVb(
                           var7.mdCbTAelcF(),
                           var47,
                           CefDmIjmhc.mtSAxoxAhc(var44.groundOnly(), this.models, this.biomes, var1, var2, var3, this.minY, this.maxY),
                           CefDmIjmhc.mtSAxoxAhc(var15, this.models, this.biomes, var1, var2, var3, this.minY, this.maxY)
                        )
                     );
               } else {
                  var16.append("\n  ").append(CefDmIjmhc.mfBnKkhsVb(var14, var13, var45, var42));
               }

               Object2IntOpenHashMap var48 = CefDmIjmhc.mCplagQBdK(var10, var14);
               Object2IntOpenHashMap var49 = CefDmIjmhc.mFaStLtoke(var15, this.models, var1, var2, var3, this.minY, this.maxY, var45, this.biomes);
               StringBuilder var50 = new StringBuilder("\n  trunks (real / fast):");
               TreeSet var51 = new TreeSet(var48.keySet());
               var51.addAll(var49.keySet());
               var51.forEach(
                  var3x -> var50.append(' ').append(var3x).append(' ').append(var48.getInt(var3x)).append('/').append(var49.getInt(var3x)).append(';')
               );
               var16.append(var50);
               var16.append("\n  ").append(CefDmIjmhc.mBMKNteRAj(var10, var14));
               var16.append("\n  ").append(CefDmIjmhc.mkxxoHBxeg(var15, this.models, var1, var2, var3, this.minY, this.maxY, var45, this.biomes));
            }
         } catch (RuntimeException | LinkageError var38) {
            SGVulkanite.LOGGER.warn("the fast path failed in the sandbox check", var38);
            var16.append("\n  the fast path failed: " + var38 + " (" + var13.size() + " real columns made)");
         } finally {
            CdgybSMueM.candidate(0);
         }

         long var43 = (System.nanoTime() - var8) / 1000000L;
         Throwable var46 = var7.lastFailure();
         return String.format(
            Locale.ROOT,
            "%s at chunk %d %d, %dx%d chunks: sandbox %d ms (%s), %s %d ms%s%s",
            this.level.m_46472_().m_135782_(),
            var1,
            var2,
            var3,
            var3,
            var11,
            var7.mdMdXRRjZZ(),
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
      ServerLevel var2 = var1 == null ? null : var1.m_129880_(this.level.m_46472_());
      if (var2 == null) {
         return "no world generator here (multiplayer)";
      }

      ExecutorService var3 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         StringBuilder var4 = new StringBuilder();

         for (CSJdqLvVfN.Line var6 : CSJdqLvVfN.run(var2, var3, this.generator(), this.models, this.biomes, this.minY, this.maxY)) {
            var4.append("\n  ").append(var6.text());
         }

         return var4.isEmpty() ? " no structure sets of mods" : var4.toString();
      } finally {
         var3.shutdownNow();
      }
   }

   public String applyCheckedVerdict() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = var1 == null ? null : var1.m_129880_(this.level.m_46472_());
      if (var2 != null && this.generator() instanceof CtoLeuhcCk var3) {
         CnWXvsJtqo.NmzscQohFw var6 = CnWXvsJtqo.mIYTdLICBQ(this.checkedLive, this.checkedRead);
         HashSet var5 = new HashSet();
         var2.m_7726_().m_8481_().m_62218_().m_207840_().forEach(var1x -> var1x.m_203543_().ifPresent(var1xx -> var5.add(var1xx.m_135782_().toString())));
         CnWXvsJtqo.apply(var3.terrain(), var6, var5);
         return var6.report().lines().findFirst().orElse("");
      } else {
         return "not seedgen";
      }
   }

   public String fastPathTiming(int var1, int var2) {
      if (this.generator() instanceof CtoLeuhcCk var3) {
         StringBuilder var24 = new StringBuilder();
         CwXxShgCBY var5 = new CwXxShgCBY();

         try {
            for (int var6 = 0; var6 <= 6; var6++) {
               var24.append(" L").append(var6);

               for (int var10 : new int[]{2, 1, 0}) {
                  CdgybSMueM.candidate(var10);
                  long var11 = Long.MAX_VALUE;

                  for (int var13 = 0; var13 < 3; var13++) {
                     long var14 = System.nanoTime();

                     for (int var16 = 0; var16 < 4; var16++) {
                        long var17 = CqDxvKXvBA.mTvccGlUTp(var6, var1 + (var16 & 1) * (32 << var6), var2 + (var16 >> 1) * (32 << var6));
                        var5.mIYjgfrnRh(var17, this.minY, this.maxY);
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
            CdgybSMueM.candidate(0);
         }

         return var24.append(" (ms per tile)").toString();
      } else {
         return "not seedgen";
      }
   }

   public String treeAudit(int var1, int var2, int var3) {
      return this.generator() instanceof CtoLeuhcCk var4 ? var4.treeAudit(var1, var2, var3) : "not seedgen";
   }

   private CgTRNVKFMm generator() {
      CgTRNVKFMm var1 = this.generator;
      if (var1 != null) {
         return var1;
      }

      synchronized (this) {
         if (this.generator == null) {
            CgTRNVKFMm var3 = this.mArmvObEbc();
            ServerLevel var4 = this.genLevel();
            CdgybSMueM.readUnchecked(var4 != null && ClwkerkvJn.is(var4));
            this.generator = var3;
         }

         return this.generator;
      }
   }

   private void mTWhmosKTk() {
      CChjTdTlJe.mJcQcdvBnb();

      try {
         long var1 = System.nanoTime();

         while ((this.side ? this.renderer : this.tiles) == null && !this.closed && System.nanoTime() - var1 < 20000000000L) {
            Thread.sleep(50L);
         }

         this.mDxjSLIYsI();
         this.generator();
         this.mDxjSLIYsI();
         if (this.generator instanceof CtoLeuhcCk var3) {
            var3.gpuCompiled(30000L);
            this.mDxjSLIYsI();
         }

         if (!this.closed) {
            this.mACpkvNdRC();
            this.mIloxzYRrc();
            this.mDxjSLIYsI();
            this.mPnuPOTpgy();
            this.mDxjSLIYsI();
            if (this.realGen != null && !this.closed) {
               this.realGen.start();
               this.mDxjSLIYsI();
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

   private void mDxjSLIYsI() throws InterruptedException {
      if (!this.closed && fRAbMoFbwo > 0L) {
         Thread.sleep(fRAbMoFbwo);
      }
   }

   private void mACpkvNdRC() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = this.genLevel();
      SGVulkanite.LOGGER.info("SGVK D0103 {} {}", this.level.m_46472_().m_135782_(), this.generator.name());
      this.tellStandAside(var2);
      ServerLevel var3 = var1 == null && SharedWorldgen.key() == null ? var2 : null;
      if (var3 != null) {
         CtoLeuhcCk var4 = this.generator instanceof CtoLeuhcCk var5 ? var5 : null;
         this.minecraft.execute(() -> {
            if (!this.closed && this.minecraft.f_91074_ != null) {
               int var3x = this.minecraft.f_91074_.m_146903_() >> 4;
               int var4x = this.minecraft.f_91074_.m_146907_() >> 4;
               int var5x = this.minecraft.f_91066_.m_193772_();

               for (int var6 = -var5x; var6 <= var5x; var6++) {
                  for (int var7 = -var5x; var7 <= var5x; var7++) {
                     if (this.level.m_7726_().m_7587_(var3x + var6, var4x + var7, ChunkStatus.f_62326_, false) instanceof LevelChunk var8) {
                        SeedCheck.chunkLoaded(var8, var3, var4);
                     }
                  }
               }
            }
         });
      }
   }

   private void tellStandAside(@Nullable ServerLevel var1) {
      CgTRNVKFMm var2 = this.generator;
      if (var1 != null
         && ("auto".equals(this.config.generator) || "seedgen".equals(this.config.generator))
         && (var2 == CgTRNVKFMm.NONE || var2 instanceof CAWikYNxCl)
         && foMtqrnswj.add(var1.m_7328_() + " " + var1.m_46472_().m_135782_())) {
         String var3 = var1.m_46472_().m_135782_().toString();
         String var4 = "Showing " + (var2 != CgTRNVKFMm.NONE ? "bare stone" : (this.realGen != null ? "explored and real chunks" : "explored chunks")) + ".";
         String var5 = WorldgenCompat.standDownReason(var1.m_46472_());
         ChunkGenerator var6 = var1.m_7726_().m_8481_();
         String var7 = var5 != null ? var5.replaceAll("\\.+$", "") : var6.getClass().getSimpleName() + ": no terrain before chunk generation";
         MutableComponent var8 = Component.m_237113_("SGVulkanite: " + var3 + " not drawn. " + var7 + ". " + var4);
         boolean var9 = Replay.local(this.minecraft) != null;
         boolean var10 = CGmSozTlAy.measuredMillis(var1) > 30.0;
         if (var5 != null && var9 && !var10) {
            String var11 = (
                  var6 instanceof NoiseBasedChunkGenerator
                     ? "Draws the terrain from the noise settings of the world, without the changes of the mod."
                     : "Draws the terrain from the generator itself, which can slow down chunk generation."
               )
               + " Real chunk generation is recommended if the drawn terrain is inaccurate.";
            var8.m_130946_(" ")
               .m_7220_(
                  Component.m_237113_("[Draw anyway]")
                     .m_130938_(
                        var1x -> var1x.m_131140_(ChatFormatting.GREEN)
                           .m_131142_(new ClickEvent(Action.RUN_COMMAND, "/sgvulkanite drawanyway"))
                           .m_131144_(
                              new HoverEvent(
                                 net.minecraft.network.chat.HoverEvent.Action.f_130831_, Component.m_237113_(var11 + " Undo: /sgvulkanite drawanyway off")
                              )
                           )
                     )
               );
         }

         if (var5 != null && var9 && this.realGen == null) {
            var8.m_130946_(" ")
               .m_7220_(
                  Component.m_237113_("[Real Chunks]")
                     .m_130938_(
                        var0 -> var0.m_131140_(ChatFormatting.GREEN)
                           .m_131142_(new ClickEvent(Action.RUN_COMMAND, "/sgvulkanite realgen"))
                           .m_131144_(
                              new HoverEvent(
                                 net.minecraft.network.chat.HoverEvent.Action.f_130831_,
                                 Component.m_237113_(
                                    "Turns on real chunk generation: real chunks are generated around you in the background. Undo: /sgvulkanite realgen off"
                                 )
                              )
                           )
                     )
               );
         }

         this.minecraft.execute(() -> {
            if (this.minecraft.f_91074_ != null) {
               this.minecraft.f_91074_.m_5661_(var8, false);
            }
         });
      }
   }

   private void mIloxzYRrc() {
      if (this.generator instanceof CGmSozTlAy var1) {
         var1.remakeWith(this.laidOut::add);
      }

      if (this.generator instanceof CGmSozTlAy var6 && var6.flatStructures() != null) {
         ServerLevel var9 = this.genLevel();
         if (var9 != null) {
            this.realStructures = new CgweoRNqvB(var9, 14, true);
            var6.flatStructures().buildForReal(this.realStructures);
            String var3 = System.getProperty("sgvulkanite.structuresdir");
            Path var4 = var3 != null ? Path.of(var3) : Loader.IT.configDir().resolve("sgvulkanite").resolve("structures");
            var6.flatStructures().layOutInBackground(() -> null, this.laidOut::add, var4.resolve(mSrgnpkEYZ(var9) + "-2.jsonl.gz"));
         }
      }

      if (this.generator instanceof CtoLeuhcCk var7 && var7.terrain().mbHZrmJmwd() != null) {
         ServerLevel var11 = this.genLevel();
         if (var11 != null) {
            this.realStructures = new CgweoRNqvB(var11);
            var7.terrain().mbHZrmJmwd().buildForReal(this.realStructures);
         }

         String var12 = System.getProperty("sgvulkanite.structuresdir");
         Path var13 = var12 != null ? Path.of(var12) : Loader.IT.configDir().resolve("sgvulkanite").resolve("structures");
         if (var11 == null) {
            return;
         }

         Path var5 = var13.resolve(mSrgnpkEYZ(var11) + "-2.jsonl.gz");
         var7.terrain().mbHZrmJmwd().layOutInBackground(var7.terrain()::mAcsIPtmRR, this.laidOut::add, var5);
      }
   }

   private void mPnuPOTpgy() {
      ServerLevel var1 = this.genLevel();
      if (!(this.generator instanceof CGmSozTlAy var2 && var2.isDiffusion())) {
         if (this.generator instanceof CGmSozTlAy var9 && var1 != null && !CZGPGuGQve.OFF) {
            long[] var14 = new long[]{System.nanoTime()};
            Runnable var15 = () -> this.minecraft.execute(() -> {
               if (SGVulkanite.session() == this) {
                  SGVulkanite.LOGGER.info("SGVK D0112 {}", this.level.m_46472_().m_135782_());
                  this.meLrvMPikj();
               }
            });
            Runnable var5 = () -> {
               if (System.nanoTime() - var14[0] > 60000000000L) {
                  var14[0] = System.nanoTime();
                  var15.run();
               }
            };
            int var6 = this.minecraft.f_91074_ == null ? 0 : this.minecraft.f_91074_.m_146902_().f_45578_;
            int var7 = this.minecraft.f_91074_ == null ? 0 : this.minecraft.f_91074_.m_146902_().f_45579_;
            Thread var8 = new Thread(() -> {
               if (!CGmSozTlAy.learned(var1)) {
                  if (!var9.hasOwnGround()) {
                     CdSieEHTPe.run(var9, var6, var7);
                  }

                  if (Thread.currentThread().isInterrupted()) {
                     return;
                  }

                  if (!var9.growsOwnTrees()) {
                     CZGPGuGQve.run(var1, null, var9, false, var5);
                  }

                  if (Thread.currentThread().isInterrupted()) {
                     return;
                  }

                  CGmSozTlAy.markLearned(var1);
                  var15.run();
               }

               while (!var9.isTellus() && !var9.growsOwnTrees() && !Thread.currentThread().isInterrupted()) {
                  try {
                     Thread.sleep(5000L);
                  } catch (InterruptedException var7x) {
                     return;
                  }

                  if (!var9.unknownBiomes().isEmpty() && CZGPGuGQve.run(var1, null, var9, true, var5)) {
                     var15.run();
                  }
               }
            }, "SGVulkanite fast path check");
            var8.setDaemon(true);
            var8.setPriority(1);
            var8.start();
            this.fastPathCheck = var8;
         } else if ((!fIvzEgprjP || !CZGPGuGQve.OFF) && var1 != null && this.generator instanceof CtoLeuhcCk var10) {
            int var13 = this.minecraft.f_91074_ == null ? 0 : this.minecraft.f_91074_.m_146902_().f_45578_;
            int var4 = this.minecraft.f_91074_ == null ? 0 : this.minecraft.f_91074_.m_146902_().f_45579_;
            this.fastPathCheck = CnWXvsJtqo.start(var1, var10, this.models, this.biomes, var13, var4, this.minY, this.maxY, !fIvzEgprjP, () -> {
               if (!CkoRntwzkV.mWGfptdScE(var1) && COdjUeeqzs.reason(var1) != null) {
                  this.minecraft.execute(() -> {
                     if (SGVulkanite.session() == this) {
                        SGVulkanite.LOGGER.info("SGVK D0111 {}", this.level.m_46472_().m_135782_());
                        SGVulkanite.rebuild();
                     }
                  });
               } else if (CnWXvsJtqo.mZnQOhcOxh(var1)) {
                  this.minecraft.execute(() -> {
                     if (SGVulkanite.session() == this) {
                        SGVulkanite.LOGGER.info("SGVK D0110 {}", this.level.m_46472_().m_135782_());
                        SGVulkanite.rebuild();
                     }
                  });
               } else {
                  if (CZGPGuGQve.run(var1, var10.terrain())) {
                     this.minecraft.execute(() -> {
                        if (SGVulkanite.session() == this) {
                           SGVulkanite.LOGGER.info("SGVK D0109 {}", this.level.m_46472_().m_135782_());
                           this.meLrvMPikj();
                        }
                     });
                  }
               }
            });
         }
      }
   }

   public String relearn() {
      ServerLevel var1 = this.genLevel();
      if (var1 == null) {
         return "SGVulkanite: Learning biomes needs the world generation here (singleplayer, or a server with shared world generation).";
      }

      COGRzFzblz var2 = this.generator instanceof CtoLeuhcCk var3 ? var3.terrain() : null;
      CGmSozTlAy var11 = this.generator instanceof CGmSozTlAy var12 ? var12 : null;
      if (var2 == null && var11 == null) {
         return "SGVulkanite: Nothing to learn for " + this.level.m_46472_().m_135782_() + ".";
      }

      Holder var13 = this.biomeHere(var1);
      List var14 = CrYiZJjtaT.missing(var1, true);
      boolean var6 = var13 != null && var14.contains(var13);
      boolean var7 = var14.stream().allMatch(CZVsPZwkcE.undergroundOnly(var1.m_7726_().m_8481_().m_62218_())::contains);
      String var8 = CZGPGuGQve.again(var1, var2, var11, var6 ? var13 : null, var13, true, this::mtTGUBBKPm);
      this.searchedFrom = this.playerChunk;
      if (var8 != null) {
         return var8;
      }

      boolean var9 = var7 && var13 != null && CrYiZJjtaT.learnable(var1).contains(var13);
      String var10 = var13 == null ? "this biome" : var13.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("this biome");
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

   private void mtTGUBBKPm() {
      this.minecraft.execute(() -> {
         if (SGVulkanite.session() == this) {
            SGVulkanite.LOGGER.info("SGVK D0108 {}", this.level.m_46472_().m_135782_());
            this.meLrvMPikj();
         }
      });
   }

   private @Nullable Holder<Biome> biomeHere(ServerLevel var1) {
      ResourceKey var2 = this.playerBiome;
      return var2 == null ? null : (Holder)var1.m_9598_().m_255025_(Registries.f_256952_).m_254902_(var2).orElse(null);
   }

   private void mDMrKPzDLk() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.notedAt >= 1000L && this.minecraft.f_91074_ != null) {
         this.notedAt = var1;
         BlockPos var3 = this.minecraft.f_91074_.m_20183_();
         this.playerBiome = (ResourceKey<Biome>)this.level.m_204166_(var3).m_203543_().orElse(null);
         this.playerChunk = ChunkPos.m_45589_(var3.m_123341_() >> 4, var3.m_123343_() >> 4);
         if (this.learnWatch == null && !CZGPGuGQve.OFF && this.generator instanceof CtoLeuhcCk) {
            this.mpHxlTGmox();
         }
      }
   }

   private void mpHxlTGmox() {
      ServerLevel var1 = this.genLevel();
      if (var1 != null && this.generator instanceof CtoLeuhcCk var2) {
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
               if ((var5x == null || !var5x.isAlive()) && !CZGPGuGQve.running() && var6 != Long.MIN_VALUE) {
                  try {
                     if (var4x == null) {
                        var4x = new HashSet<>(CrYiZJjtaT.missing(var1, true));
                     }

                     if (this.searchedFrom == Long.MIN_VALUE) {
                        this.searchedFrom = var6;
                     }

                     Holder var8 = this.biomeHere(var1);
                     String var9 = var8 == null ? null : var8.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse(null);
                     Long var10 = var9 == null ? null : (Long)var5.get(var9);
                     if (var8 == null || !var4x.contains(var8) || var10 != null && mBEzieSHVE(var10, var6) <= 64) {
                        if (mBEzieSHVE(this.searchedFrom, var6) > 640 && !var4x.isEmpty()) {
                           SGVulkanite.LOGGER.info("SGVulkanite: Far from where the unknown biomes were looked for, looking again from here.");
                           this.searchedFrom = var6;
                           CZGPGuGQve.again(var1, var2.terrain(), null, null, false, this::mtTGUBBKPm);
                           var4x = null;
                        }
                     } else {
                        var5.put(var9, var6);
                        SGVulkanite.LOGGER.info("SGVK D0107 {}", var9);
                        CZGPGuGQve.again(var1, var2.terrain(), null, var8, false, this::mtTGUBBKPm);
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

   private static int mBEzieSHVE(long var0, long var2) {
      return Math.max(Math.abs(ChunkPos.m_45592_(var0) - ChunkPos.m_45592_(var2)), Math.abs(ChunkPos.m_45602_(var0) - ChunkPos.m_45602_(var2)));
   }

   private @Nullable ServerLevel genLevel() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      return var1 != null ? var1.m_129880_(this.level.m_46472_()) : HiddenWorld.level(this.level.m_46472_());
   }

   private static String mSrgnpkEYZ(ServerLevel var0) {
      String var1 = Multiplayer.hidden(var0.m_7654_()) ? HiddenWorld.key() : null;
      String var2 = CnWXvsJtqo.mhUvXarewV(var0);
      return var1 == null ? var2 : var2 + "-" + Long.toHexString(HiddenWorld.hash(var1));
   }

   private CgTRNVKFMm mArmvObEbc() {
      String var1 = this.config.generator;
      if (!"none".equals(var1) && !this.config.visitedOnly) {
         IntegratedServer var2 = Replay.local(this.minecraft);
         ServerLevel var3 = var2 == null ? null : var2.m_129880_(this.level.m_46472_());
         if (var3 == null) {
            if (!"auto".equals(var1) && !"seedgen".equals(var1)) {
               return CgTRNVKFMm.NONE;
            }

            Multiplayer.Hello var4 = MultiplayerClient.server();
            if (Replay.active(this.minecraft)) {
               var3 = Replay.level(this.minecraft, this.level.m_46472_());
               if (var3 == null) {
                  return CgTRNVKFMm.NONE;
               }
            } else if (var4 != null && var4.protocol() == 6) {
               var3 = SharedWorldgen.level(this.level.m_46472_());
               if (var3 == null) {
                  if (SharedWorldgen.serverStreams()) {
                     MultiplayerClient.tellStreams(this.minecraft);
                     return new CCkakLNotC(this.level);
                  }

                  String var13 = WorldgenCompat.standDownReason(this.level.m_46472_());
                  if (var13 != null) {
                     MultiplayerClient.tellNotDrawn(this.minecraft, this.level.m_46472_().m_135782_().toString(), var13.replaceAll("\\.+$", ""));
                  }

                  return CgTRNVKFMm.NONE;
               }
            } else {
               var3 = ServerSeed.level(this.minecraft, this.level.m_46472_());
               if (var3 == null) {
                  return CgTRNVKFMm.NONE;
               }
            }
         }

         CkoRntwzkV.apply(var3);
         String var8 = CkoRntwzkV.mWGfptdScE(var3) ? null : COdjUeeqzs.reason(var3);
         if (var8 != null) {
            WorldgenCompat.standDown(var3.m_46472_(), var8);
         }

         if (!"none".equals(var1) && CGmSozTlAy.isTerrainDiffusion(var3)) {
            CGmSozTlAy var12 = CGmSozTlAy.tryCreate(var3);
            return var12 != null ? var12 : CgTRNVKFMm.NONE;
         }

         if (("auto".equals(var1) || "seedgen".equals(var1)) && var8 == null) {
            if (var3.m_7726_().m_8481_() instanceof NoiseBasedChunkGenerator var5 && var5.getClass() != NoiseBasedChunkGenerator.class) {
               CGmSozTlAy var14 = CGmSozTlAy.tryCreate(var3);
               if (var14 != null) {
                  return var14;
               }
            }

            CtoLeuhcCk var9 = CtoLeuhcCk.tryCreate(var3, this.config);
            if (var9 != null) {
               return var9;
            }

            if (var3.m_7726_().m_8481_() instanceof NoiseBasedChunkGenerator var15
               && var15.getClass() != NoiseBasedChunkGenerator.class
               && WorldgenCompat.standDownReason(var3.m_46472_()) != null) {
               CGmSozTlAy var16 = CGmSozTlAy.tryCreate(var3, true);
               if (var16 != null) {
                  return var16;
               }
            }
         }

         if ("vanilla".equals(var1)) {
            CAWikYNxCl var10 = CAWikYNxCl.tryCreate(var3);
            if (var10 != null) {
               return var10;
            }
         }

         if ("auto".equals(var1) || "vanilla".equals(var1) || "seedgen".equals(var1)) {
            CGmSozTlAy var11 = CGmSozTlAy.tryCreate(var3);
            if (var11 != null) {
               return var11;
            }
         }

         return CgTRNVKFMm.NONE;
      } else {
         return CgTRNVKFMm.NONE;
      }
   }

   private void mIemJoTokx(double var1, double var3) {
      double var5 = this.config.detailPixels * Math.max(var3, 16.0) / Math.max(var1, 1.0);
      int var7 = var5 <= 1.0 ? 0 : Math.min(20, (int)Math.ceil(Math.log(var5) / Math.log(2.0) - 1.0E-9));
      int var8 = 1 << var7;
      if (var8 != this.bestStrideSeen) {
         this.bestStrideSeen = var8;
         CMbyHNvHHS.favoTAlqWK = var8;
         SGVulkanite.LOGGER.info("SGVK D0104 {} {}", var7, var8);
      }
   }

   private void meLrvMPikj() {
      synchronized (this.tileCacheLock) {
         CVkqqqEKti var2 = this.tileCache;
         if (var2 != null) {
            var2.save();
            this.retiredCaches.add(var2);
         }

         this.tileCache = null;
         this.tileCacheTried = false;
      }

      if (this.tiles != null) {
         this.tiles.mnZiUYjQli();
      }
   }

   private @Nullable CVkqqqEKti tileCache() {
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

   private @Nullable CVkqqqEKti openTileCache() {
      IntegratedServer var1 = Replay.local(this.minecraft);
      ServerLevel var2 = this.genLevel();
      String var3 = var1 == null && var2 != null ? HiddenWorld.key() : null;
      Path var4 = exploredFolder(this.minecraft, this.level);
      if (fTcHNZkdWx && var4 != null) {
         SGVulkaniteConfig var5 = this.config;
         Multiplayer.Hello var6 = MultiplayerClient.server();
         String var7 = var2 == null && var6 != null && this.generator instanceof CCkakLNotC
            ? "stream-" + var6.version() + "-" + Long.toHexString(this.level.m_7062_().f_47863_) + "-" + MultiplayerClient.terrain()
            : null;
         boolean var8 = var2 != null
            && !CkoRntwzkV.mWGfptdScE(var2)
            && (COdjUeeqzs.reason(var2) != null || WorldgenCompat.standDownReason(var2.m_46472_()) != null);
         String var9 = var2 == null
            ? (var7 != null ? var7 : "none")
            : (
               var5.visitedOnly
                  ? "visited"
                  : (
                     var8
                        ? "aside"
                        : var5.generator
                           + (CkoRntwzkV.mWGfptdScE(var2) ? "-anyway" : "")
                           + (var3 == null ? "" : "-hidden-" + Long.toHexString(HiddenWorld.hash(var3)))
                  )
            );
         String var10 = String.join(
            "|",
            var9 + "-live1",
            var2 == null ? "" : String.valueOf(var2.m_7328_()),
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
                  CuLRvsfgOl.fCkWRbpDSd,
                  false
               )
            ),
            BuiltInRegistries.f_256975_.m_13562_() + "/" + Block.f_49791_.m_13562_(),
            var2 == null ? "" : "rules " + CrYiZJjtaT.stamp(),
            mcGuFxICNN()
         );
         return CVkqqqEKti.open(var4.resolve("tiles"), var10, this.models, this.biomes, this.level.m_9598_().m_255025_(Registries.f_256952_));
      } else {
         return null;
      }
   }

   private static String mcGuFxICNN() {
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

   private boolean mWDkqeJVMG(long var1, double var3) {
      CgTRNVKFMm var5 = this.generator;
      return var5 == null || var5.askData(CqDxvKXvBA.mOJNjArjJy(var1), CqDxvKXvBA.myXvDAMGur(var1), 1 << CqDxvKXvBA.maJATEUhNT(var1), var3);
   }

   private void mRwiqGBWeS(long var1) {
      CgTRNVKFMm var3 = this.generator;
      if (var3 != null) {
         var3.prefetch(var1);
      }
   }

   private boolean mOtKEowidG(long var1) {
      CgTRNVKFMm var3 = this.generator;
      return var3 == null || var3.prefetchDone(var1);
   }

   public String longSides(int var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder("level " + var1 + ":");
      int var5 = 32 << var1;

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            long var8 = CqDxvKXvBA.mTvccGlUTp(var1, var2 + var6 * var5, var3 + var7 * var5);
            CuLRvsfgOl.NHvQWglPCk var10 = this.buildTile(var8);
            if (var10 != null) {
               int var11 = CqDxvKXvBA.mOJNjArjJy(var8);
               int var12 = CqDxvKXvBA.myXvDAMGur(var8);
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
      long var5 = CqDxvKXvBA.mTvccGlUTp(var1, var2, var3);
      CuLRvsfgOl.NHvQWglPCk var7 = this.buildTile(var5);
      if (var7 == null) {
         return "none";
      }

      int var8 = CqDxvKXvBA.mOJNjArjJy(var5);
      int var9 = CqDxvKXvBA.myXvDAMGur(var5);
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

   private void mNTIavjJTz() {
      if (this.apu && fmGhkhtqms > 0) {
         long var1 = System.nanoTime() + 250000000L;

         while (CepSnOtSjj.NHFlcEDgrb.moving && this.building.get() >= fmGhkhtqms && System.nanoTime() < var1 && !this.closed) {
            LockSupport.parkNanos(2000000L);
         }
      }
   }

   private CuLRvsfgOl.@Nullable NHvQWglPCk buildTileTimed(long var1) {
      this.mNTIavjJTz();
      this.building.incrementAndGet();

      try {
         return this.buildTileCounted(var1);
      } finally {
         this.building.decrementAndGet();
      }
   }

   private CuLRvsfgOl.@Nullable NHvQWglPCk buildTileCounted(long var1) {
      long var3 = System.nanoTime();

      try {
         return this.buildTile(var1);
      } finally {
         this.levelNanos.addAndGet(CqDxvKXvBA.maJATEUhNT(var1), System.nanoTime() - var3);
         this.levelBuilt.incrementAndGet(CqDxvKXvBA.maJATEUhNT(var1));
      }
   }

   public long[] structureLayout() {
      return this.generator instanceof CtoLeuhcCk var1 && var1.terrain().mbHZrmJmwd() != null
         ? new long[]{var1.terrain().mbHZrmJmwd().waiting(), var1.terrain().mbHZrmJmwd().laidOutPlaces(), var1.terrain().mbHZrmJmwd().droppedPlaces()}
         : new long[3];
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

   private CuLRvsfgOl.@Nullable NHvQWglPCk buildTile(long var1) {
      if (this.closed) {
         return null;
      }

      long var3 = System.nanoTime();
      CuLRvsfgOl var5 = this.meshers.get();
      long var6 = this.realChunks.stamp(CqDxvKXvBA.mOJNjArjJy(var1), CqDxvKXvBA.myXvDAMGur(var1), 1 << CqDxvKXvBA.maJATEUhNT(var1));
      long var8 = System.nanoTime();
      this.stampNanos.addAndGet(var8 - var3);
      boolean var10 = CmNqIqOPFR.onlyReal;
      CVkqqqEKti var11 = var6 != Long.MIN_VALUE && !var10 ? this.tileCache() : null;
      if (var11 != null && this.generator instanceof CtoLeuhcCk) {
         int var12 = CMbyHNvHHS.mArvlaEUxA(1 << CqDxvKXvBA.maJATEUhNT(var1));
         int var13 = CqDxvKXvBA.maJATEUhNT(var1) == 0 ? 2 : 0;
         if (var12 != var13) {
            var6 ^= (var12 + 1) * -7046029254386353131L;
         }
      }

      if (var11 != null) {
         CuLRvsfgOl.NHvQWglPCk var23 = var11.read(var1, var5.mTFbMZNdkO(), var6);
         this.cacheReadNanos.addAndGet(System.nanoTime() - var8);
         if (var23 != null) {
            CgTRNVKFMm var27 = this.generator;
            if (var27 != null) {
               var27.forget(var1);
            }

            this.cacheHits.incrementAndGet();
            if (this.generator instanceof CtoLeuhcCk var28 && var28.exactAt(CqDxvKXvBA.maJATEUhNT(var1))) {
               CutaKGufcl.mcSBDuimtN(false);
            }

            return var23;
         }
      }

      CwXxShgCBY var24 = this.buffers.get();
      var24.mIYjgfrnRh(var1, this.minY, this.maxY);
      this.realChunks.fill(var24);
      var24.edges = this.realChunks::runsInto;

      try {
         if (!var24.mTeVVQZYiJ() && !var10) {
            if (this.generator == null && this.setup.isAlive()) {
               return CutaKGufcl.felKDwbnfT;
            }

            if (!this.generator().ready(var24)) {
               return CutaKGufcl.fMLfDaCiKi;
            }

            CGhYUiugor.NpCoqGciQu.takeMissed();
            this.generator().generate(var24, this.models, this.biomes);
            if (!this.generator().lastComplete()) {
               var11 = null;
            }

            if (CGhYUiugor.NpCoqGciQu.takeMissed()) {
               var11 = null;
            }
         } else {
            CgTRNVKFMm var25 = this.generator;
            if (var25 != null) {
               var25.forget(var1);
            }
         }
      } catch (RuntimeException var22) {
         int var14 = this.failedFills.merge(var1, 1, Integer::sum);
         if (var14 <= 3) {
            SGVulkanite.LOGGER.warn("Generating {} failed, trying again ({} of {})", new Object[]{CqDxvKXvBA.mDoIgfFHVn(var1), var14, 3, var22});
            return CutaKGufcl.felKDwbnfT;
         }

         SGVulkanite.LOGGER.warn("Generating {} failed", CqDxvKXvBA.mDoIgfFHVn(var1), var22);
         var11 = null;
      }

      long var26 = System.nanoTime();
      var24.finish();
      CReNmVTXmt.NOpuvMrJnX var15 = meshCheck;
      CwXxShgCBY var16 = null;
      if (var15 != null) {
         var16 = new CwXxShgCBY();
         var16.mvSuMNKEZv(var24);
      }

      boolean var17 = !(this.generator instanceof CGmSozTlAy var18 && var18.isFlat());
      var24.mVSLtGdlSj(Math.min(var24.fJYJIUJYPe, 16), this.models, var17);
      CuLRvsfgOl.NHvQWglPCk var30 = var5.mZcQxeQTvC(var1, var24);
      if (var15 != null) {
         var15.check(var16, var17, var24, var30, this.models, var5.mTFbMZNdkO(), this.config.detailPixels);
      }

      if (var11 != null) {
         var11.mYicknJNsa(var30, var5.mTFbMZNdkO(), var6);
      }

      long var31 = System.nanoTime();
      this.generateNanos.addAndGet(var26 - var3);
      this.buildNanos.addAndGet(var31 - var3);
      this.builds.incrementAndGet();
      int var21 = CqDxvKXvBA.maJATEUhNT(var1);
      this.levelBuilds.incrementAndGet(var21);
      this.levelGenerate.addAndGet(var21, var26 - var3);
      this.levelMesh.addAndGet(var21, var31 - var26);
      return var30;
   }

   public CtsZTmlPsa models() {
      return this.models;
   }

   public Registry<Biome> biomeRegistry() {
      return this.level.m_9598_().m_175515_(Registries.f_256952_);
   }

   public Cikeqxiaas biomes() {
      return this.biomes;
   }

   public ResourceKey<Level> dimension() {
      return this.level.m_46472_();
   }

   public void loadedBefore() {
      if (this.minecraft.f_91074_ != null) {
         this.loadedAround(this.minecraft.f_91074_.m_146902_().f_45578_, this.minecraft.f_91074_.m_146902_().f_45579_);
      }
   }

   public void loadedAround(int var1, int var2) {
      int var3 = Math.max(this.minecraft.f_91066_.m_193772_(), (Integer)this.minecraft.f_91066_.m_231984_().m_231551_()) + 3;

      for (int var4 = var1 - var3; var4 <= var1 + var3; var4++) {
         for (int var5 = var2 - var3; var5 <= var2 + var3; var5++) {
            LevelChunk var6 = this.level.m_7726_().m_62227_(var4, var5, false);
            if (var6 != null) {
               this.onChunkLoaded(var6);
            }
         }
      }
   }

   public void onChunkLoaded(LevelChunk var1) {
      if (this.generator != null && this.generator != CgTRNVKFMm.NONE && Replay.local(this.minecraft) == null && SharedWorldgen.key() == null) {
         ServerLevel var2 = HiddenWorld.level(this.level.m_46472_());
         if (var2 != null) {
            SeedCheck.chunkLoaded(var1, var2, this.generator instanceof CtoLeuhcCk var3 ? var3 : null);
         }
      }

      this.maskDirty = true;
      this.loadedAt.put(var1.m_7697_().m_45588_(), Util.m_137550_());
      this.touchChunk(var1.m_7697_().f_45578_, var1.m_7697_().f_45579_);
   }

   private boolean mtenrXxvlU(LevelChunk var1) {
      return this.level.m_5518_().m_284439_(SectionPos.m_123173_(var1.m_7697_().f_45578_, 0, var1.m_7697_().f_45579_));
   }

   public void chunkLeaving(LevelChunk var1) {
      this.beams.read(var1, true);
      long var2 = var1.m_7697_().m_45588_();
      if (this.touched.containsKey(var2)) {
         this.touched.remove(var2);
         this.firstTouched.remove(var2);
         this.touchedChunks.remove(var2);
         if (this.mtenrXxvlU(var1)) {
            this.realChunks.capture(var1);
         }
      }
   }

   public void touchChunk(int var1, int var2) {
      long var3 = ChunkPos.m_45589_(var1, var2);
      if (!this.touchedChunks.containsKey(var3)) {
         LevelChunk var5 = this.level.m_7726_().m_62227_(var1, var2, false);
         if (var5 == null) {
            return;
         }

         this.touchedChunks.put(var3, var5);
      }

      long var7 = Util.m_137550_();
      this.touched.put(var3, var7);
      this.firstTouched.putIfAbsent(var3, var7);
   }

   private void mCXxlIBWrf(long var1) {
      if (!this.touched.isEmpty()) {
         int var3 = 0;
         ObjectIterator var4 = this.touched.long2LongEntrySet().fastIterator();

         while (var4.hasNext() && var3 < 64) {
            Entry var5 = (Entry)var4.next();
            long var6 = var5.getLongKey();
            if (var1 - var5.getLongValue() >= 1000L || var1 - this.firstTouched.get(var6) >= 10000L) {
               LevelChunk var8 = (LevelChunk)this.touchedChunks.get(var6);
               if (var8 == null || this.mtenrXxvlU(var8)) {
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

   private void mcoVDFQfjy(long var1) {
      if (this.slowSaid || this.minecraft.f_91074_ == null || this.generator == null || this.builds.get() > 0L || this.queuedTiles() == 0) {
         this.slowSince = 0L;
      } else if (this.slowSince == 0L) {
         this.slowSince = var1;
      } else if (var1 - this.slowSince >= 60000L) {
         this.slowSaid = true;
         String var3 = null;

         label65:
         for (java.util.Map.Entry var5 : Thread.getAllStackTraces().entrySet()) {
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
         this.minecraft.f_91074_.m_5661_(Component.m_237113_(var11), false);
      }
   }

   public String beamsInfo() {
      return this.beamCount + " sections drawn, " + this.beams.count() + " beacons known";
   }

   private void mRbYIKQcGp() {
      if (this.minecraft.f_91074_ != null) {
         int var1 = this.minecraft.f_91074_.m_146902_().f_45578_;
         int var2 = this.minecraft.f_91074_.m_146902_().f_45579_;
         int var3 = this.minecraft.f_91066_.m_193772_() + 2;

         for (int var4 = var1 - var3; var4 <= var1 + var3; var4++) {
            for (int var5 = var2 - var3; var5 <= var2 + var3; var5++) {
               LevelChunk var6 = this.level.m_7726_().m_62227_(var4, var5, false);
               if (var6 != null) {
                  this.beams.read(var6, false);
               }
            }
         }
      }
   }

   private void mgOoPUHlOj(int var1, int var2, int var3, int var4, int var5) {
      if (this.beamCount * 4 + 4 > this.beamTexels.length) {
         this.beamTexels = Arrays.copyOf(this.beamTexels, this.beamTexels.length * 2);
      }

      int var6 = this.beamCount++ * 4;
      this.beamTexels[var6] = var1;
      this.beamTexels[var6 + 1] = Mth.m_14045_(var2 + 4096, 0, 8191) | Mth.m_14045_(var4, 0, 8191) << 13;
      this.beamTexels[var6 + 2] = var3;
      this.beamTexels[var6 + 3] = var5;
   }

   private void mbCAGLZWrM(CutaKGufcl var1) {
      long var2 = Util.m_137550_();
      if (!this.leaving.isEmpty() && this.minecraft.f_91074_ != null && var2 - this.leavingCheckedAt >= 100L) {
         this.leavingCheckedAt = var2;
         int var4 = this.minecraft.f_91074_.m_146902_().f_45578_;
         int var5 = this.minecraft.f_91074_.m_146902_().f_45579_;
         int var6 = this.minecraft.f_91066_.m_193772_() - 1;
         LongIterator var7 = this.leaving.iterator();

         while (var7.hasNext()) {
            long var8 = var7.nextLong();
            int var10 = ChunkPos.m_45592_(var8);
            int var11 = ChunkPos.m_45602_(var8);
            if (Math.max(Math.abs(var10 - var4), Math.abs(var11 - var5)) >= var6) {
               var7.remove();
               this.remakeCounts[0]++;
               var1.mKpZHegBpW(var10, var11);
            }
         }
      }
   }

   private boolean mKseKUVAEx(long var1) {
      return this.level != null && this.level.m_7726_().m_7587_(ChunkPos.m_45592_(var1), ChunkPos.m_45602_(var1), ChunkStatus.f_62326_, false) != null;
   }

   private boolean mwApuanpnN(long var1, byte var3) {
      if (!fObyXjPtxe || this.tiles == null) {
         return false;
      } else if (this.mKseKUVAEx(var1)) {
         this.held.put(var1, (byte)Math.max(var3, this.held.get(var1)));
         this.heldChanges++;
         return true;
      } else if (this.held.containsKey(var1)) {
         this.held.put(var1, (byte)Math.max(var3, this.held.get(var1)));
         this.mgOkeRCEAe(this.tiles, var1);
         return true;
      } else {
         return false;
      }
   }

   private void mgOkeRCEAe(CutaKGufcl var1, long var2) {
      byte var4 = this.held.remove(var2);
      this.heldUnloadedAt.remove(var2);
      this.leaving.remove(var2);
      this.heldReleased++;
      this.remakeCounts[0]++;
      int var5 = ChunkPos.m_45592_(var2);
      int var6 = ChunkPos.m_45602_(var2);
      if (var4 == 2) {
         var1.mKpZHegBpW(var5, var6);
      } else {
         var1.mKqXOKKLCY(var5, var6, 0, 0, 8);
      }
   }

   private void mpMpzMOzPe(CutaKGufcl var1, long var2) {
      if (!this.held.isEmpty() && var2 - this.heldCheckedAt >= 100L) {
         this.heldCheckedAt = var2;
         boolean var4 = this.realChunks.waitingCaptures() > 0;
         LongArrayList var5 = null;
         LongIterator var6 = this.held.keySet().iterator();

         while (var6.hasNext()) {
            long var7 = (Long)var6.next();
            if (this.mKseKUVAEx(var7)) {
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
               this.mgOkeRCEAe(var1, var5.getLong(var11));
            }
         }
      }
   }

   public String lightAudit(int var1) {
      LocalPlayer var2 = this.minecraft.f_91074_;
      if (var2 == null) {
         return "no player";
      }

      int var3 = 0;
      ObjectIterator var4 = this.touchedChunks.values().iterator();

      while (var4.hasNext()) {
         LevelChunk var5 = (LevelChunk)var4.next();
         var3 += this.mtenrXxvlU(var5) ? 1 : 0;
      }

      return this.realChunks.lightAudit(this.level, var2.m_146902_().f_45578_, var2.m_146902_().f_45579_, var1)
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
      return this.realGen == null ? -1 : this.realGen.mpQabJhovT();
   }

   public int savedRegions() {
      return this.realChunks.savedRegions();
   }

   private CEwgbRNJzB.@Nullable NwAIvSHepR importContext() {
      Path var1 = exploredFolder(this.minecraft, this.level);
      if (var1 != null && this.config.saveExplored) {
         IntegratedServer var2 = Replay.local(this.minecraft);
         Path var3 = var2 == null ? null : var2.m_129843_(LevelResource.f_78182_).toAbsolutePath().normalize();
         return new CEwgbRNJzB.NwAIvSHepR(this.minecraft, this.level, this.realChunks, var1, var3);
      } else {
         return null;
      }
   }

   public Component startImport(CReNmVTXmt.NXReetKSVx var1) {
      CAZWbsLOMG var2 = this.importJob;
      if (var2 != null && var2.running()) {
         return Component.m_237113_("SGVulkanite: Already importing, " + var2.status() + " (/sgvulkanite import cancel stops it)");
      }

      CEwgbRNJzB.NwAIvSHepR var3 = this.importContext();
      if (var3 == null) {
         return Component.m_237113_("SGVulkanite: Explored chunks are not saved here, nothing to import into. Turn on Save explored chunks first.");
      }

      CAZWbsLOMG var4;
      try {
         var4 = var1.start(var3);
      } catch (IOException | RuntimeException var6) {
         return Component.m_237113_("SGVulkanite: " + (var6.getMessage() == null ? var6.toString() : var6.getMessage()));
      }

      if (var4 == null) {
         return Component.m_237113_("SGVulkanite: Nothing to import there.");
      }

      if (this.minecraft.f_91074_ != null) {
         var4.around(this.minecraft.f_91074_.m_146903_(), this.minecraft.f_91074_.m_146907_());
      }

      this.importJob = var4;
      this.importAnnounced = false;
      Thread var5 = new Thread(var4, "SGVulkanite import");
      var5.setDaemon(true);
      var5.setPriority(1);
      var5.start();
      return Component.m_237113_(
         "SGVulkanite: Importing " + var4.what() + " into " + this.level.m_46472_().m_135782_() + ", /sgvulkanite import status shows the progress"
      );
   }

   public Component importList() {
      CEwgbRNJzB.NwAIvSHepR var1 = this.importContext();
      return (Component)(var1 == null
         ? Component.m_237113_("SGVulkanite: Explored chunks are not saved here, nothing to import into. Turn on Save explored chunks first.")
         : CEwgbRNJzB.list(var1));
   }

   public boolean importing() {
      CAZWbsLOMG var1 = this.importJob;
      return var1 != null && var1.running();
   }

   public void saveExplored() {
      this.realChunks.save();
   }

   public String importStatus() {
      CAZWbsLOMG var1 = this.importJob;
      return var1 == null ? "SGVulkanite: No import running." : "SGVulkanite import: " + var1.status();
   }

   public String cancelImport() {
      CAZWbsLOMG var1 = this.importJob;
      if (var1 != null && var1.running()) {
         var1.cancel();
         return "SGVulkanite: Import cancelled, what was imported so far stays.";
      } else {
         return "SGVulkanite: No import running.";
      }
   }

   private void mkRhtbrLJN() {
      ClientPacketListener var1 = this.minecraft.m_91403_();
      if (this.minecraft.f_91074_ != null && var1 != null && fxHTCPuIYE.get() != var1) {
         fxHTCPuIYE = new WeakReference<>(var1);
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
            .f_91074_
            .m_5661_(
               Component.m_237113_("SGVulkanite: Java uses the " + (var2 == null ? "default" : var2) + " garbage collector, which causes stutters. Adding ")
                  .m_7220_(
                     Component.m_237113_(var6)
                        .m_130938_(
                           var1x -> var1x.m_131140_(ChatFormatting.GOLD)
                              .m_131162_(true)
                              .m_131142_(new ClickEvent(Action.COPY_TO_CLIPBOARD, var6))
                              .m_131144_(new HoverEvent(net.minecraft.network.chat.HoverEvent.Action.f_130831_, Component.m_237113_("Click to copy")))
                        )
                  )
                  .m_130946_(" to the Java arguments in your launcher is recommended."),
               false
            );
      }
   }

   private void mSxpavmPxt() {
      if (this.realGen != null && !this.config.realGenerationNoticed && this.minecraft.f_91074_ != null && !WorldgenMixins.C2ME) {
         this.config.realGenerationNoticed = true;
         this.config.save();
         this.minecraft
            .f_91074_
            .m_5661_(
               Component.m_237113_("Realgen activated: Install ")
                  .m_7220_(
                     Component.m_237113_("C2ME")
                        .m_130938_(
                           var0 -> var0.m_131140_(ChatFormatting.GREEN)
                              .m_131162_(true)
                              .m_131142_(new ClickEvent(Action.OPEN_URL, "https://modrinth.com/mod/c2me-fabric"))
                        )
                  )
                  .m_130946_(" for the smoothest experience."),
               false
            );
      }
   }

   private void mpRNPLWnTJ() {
      if (!this.config.slipstreamNoticed && this.minecraft.f_91074_ != null && faUYNpPrkz && !Loader.IT.isModLoaded("slipstream")) {
         this.config.slipstreamNoticed = true;
         this.config.save();
         this.minecraft
            .f_91074_
            .m_5661_(
               Component.m_237113_("SGVulkanite: On a Mac, installing ")
                  .m_7220_(
                     Component.m_237113_("Slipstream")
                        .m_130938_(
                           var0 -> var0.m_131140_(ChatFormatting.GREEN)
                              .m_131162_(true)
                              .m_131142_(new ClickEvent(Action.OPEN_URL, "https://modrinth.com/mod/slipstream"))
                        )
                  )
                  .m_130946_(" is recommended for a much higher frame rate."),
               false
            );
      }
   }

   private @Nullable Path openMark() {
      Path var1 = exploredFolder(this.minecraft, this.level);
      return var1 != null && var1.getParent() != null && var1.getParent().getParent() != null ? var1.getParent().getParent().resolve("open.time") : null;
   }

   private void mTgqFBRAhH() {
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

   private long mZIOvHhnan() {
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

   private void mYeXiFwjmQ() {
      this.importsOffered = true;
      CEwgbRNJzB.NwAIvSHepR var1 = this.importContext();
      if (var1 != null && this.minecraft.f_91074_ != null) {
         try {
            MutableComponent var2 = Component.m_237119_();
            ArrayList var3 = new ArrayList();

            try {
               CAZWbsLOMG var4 = CEwgbRNJzB.voxyHere(var1, null);
               if (!var4.importedBefore()) {
                  var2.m_130946_(" ").m_7220_(CEwgbRNJzB.mPtfEtNFDj("[Import Voxy LODs]", "/sgvulkanite import voxy"));
                  var3.add("Voxy LODs");
               }
            } catch (IOException var15) {
            }

            try {
               CAZWbsLOMG var17 = CEwgbRNJzB.dh(var1, null);
               if (!var17.importedBefore()) {
                  var2.m_130946_(" ").m_7220_(CEwgbRNJzB.mPtfEtNFDj("[Import DH LODs]", "/sgvulkanite import dh"));
                  var3.add("Distant Horizons LODs");
               }
            } catch (IOException var14) {
            }

            CAZWbsLOMG var18 = CEwgbRNJzB.thisWorld(var1);
            IntegratedServer var5 = Replay.local(this.minecraft);
            long var6 = var5 == null ? this.level.m_46467_() : var5.m_129783_().m_46467_();
            if (var18 != null && var1.world() != null && var6 >= 1200L) {
               long var8 = CEhAmDUDmg.milayiCYIs(CEhAmDUDmg.mfjuqYJjWW(var1.world(), this.level.m_46472_()), this.startedMillis);
               long var10 = this.mZIOvHhnan();
               long var12 = Math.max(Math.max(CEhAmDUDmg.mkTujscDPf(var1.explored(), this.startedMillis), var18.importedAt()), var10);
               if (var8 > 0L && (!var18.importedBefore() && !this.exploredBefore && var10 == 0L || var8 > var12 + 180000L)) {
                  var2.m_130946_(" ").m_7220_(CEwgbRNJzB.mPtfEtNFDj("[Import world chunks]", "/sgvulkanite import world"));
                  var3.add(
                     !var18.importedBefore() && !this.exploredBefore ? "chunks saved before SGVulkanite was installed" : "chunks changed without SGVulkanite"
                  );
               }
            }

            if (var3.isEmpty()) {
               return;
            }

            this.minecraft
               .f_91074_
               .m_5661_(
                  Component.m_237113_("SGVulkanite: " + this.level.m_46472_().m_135782_() + " has " + String.join(" and ", var3) + ".")
                     .m_7220_(var2)
                     .m_130946_(" ")
                     .m_7220_(CEwgbRNJzB.mPtfEtNFDj("[More]", "/sgvulkanite import list")),
                  false
               );
         } catch (RuntimeException var16) {
            SGVulkanite.LOGGER.warn("Could not look for things to import", var16);
         }
      }
   }

   public void renderView(CzHtwrGELl var1, Matrix4fc var2, CgZkprwoND var3) {
      CqNcAbhwRY var4 = var1.fUQNkfEMVL;
      Matrix4fc var5 = SGVulkanite.renderProjection();
      if (PORTAL_VIEWS
         && !this.closed
         && !paused
         && drawing
         && (this.side || this.renderer != null && this.tiles != null)
         && var4.fjeKhYuZIs
         && var5 != null
         && this.viewsThisFrame < (this.side ? 1 : 2)
         && !ShaderPacks.inUse()) {
         CReNmVTXmt.View var6 = this.views[this.viewsThisFrame];
         if (var6 == null) {
            var6 = this.views[this.viewsThisFrame] = new CReNmVTXmt.View();
         }

         this.viewsThisFrame++;
         if (var6.ftkEjUHEbR == null) {
            var6.ftkEjUHEbR = new CwjcJoXDeI(this.config.gpuMemory(), this.minY, this.maxY);
            if (this.side) {
               this.renderer = var6.ftkEjUHEbR;
            } else {
               var6.ftkEjUHEbR.shareAtlas(this.renderer);
            }

            var6.tiles = new CutaKGufcl(
               this.workers, this.threads, this::buildTileTimed, this::mRwiqGBWeS, this::mOtKEowidG, this::mWDkqeJVMG, var6.ftkEjUHEbR, this.minY, this.maxY
            );
            if (this.side) {
               var6.tiles.mWTcZMaeMK(this::mlhvlOPOTt);
            }

            var6.tiles.mMUtLGLUfc(this::mwbgDCUdql);
            var6.tiles.mgMfzYTYYl(this::mHFZwFNYrZ);
            viewsMade++;
            SGVulkanite.LOGGER.info("SGVulkanite: A view inside the frame (a portal) gets LODs of its own.");
         }

         var6.fWXeWjCsKN = System.nanoTime();
         viewFrames++;
         CwjcJoXDeI var7 = var6.ftkEjUHEbR;
         CutaKGufcl var8 = var6.tiles;
         var7.beginFrame();
         var7.setAmbientOcclusion(this.config.ambientOcclusion);
         var7.setQuality(this.config.detailPixels);
         var7.setEdgeSmoothing(this.config.edgeSmoothing);
         var7.syncTables(this.models, this.biomes, this.faceTiles);
         Matrix4f var9 = new Matrix4f(var5);
         Matrix4f var10 = CwjcJoXDeI.reversed(var9, ChIiMGZwtV.mxzWDLsvdY());
         Matrix4f var11 = new Matrix4f(var10).mul(var2);
         double var12 = CKmeauQsSS.scale(this.minecraft);
         double var14 = var9.m11() * this.minecraft.m_91268_().m_85442_() * 0.5 * var12;
         double var16 = this.minecraft.m_91268_().m_85442_() * 0.5 * var12 / Math.tan(Math.toRadians(70.0) * 0.5);
         WorldBorder var18 = this.level.m_6857_();
         double var19 = this.config.distanceChunks > 0 ? this.config.distanceChunks * 16.0 : Double.POSITIVE_INFINITY;
         if (SGVulkanite.letItRip) {
            var8.mZhwkeAjCq(-1.0737418E9F, -1.0737418E9F, 1.0737418E9F, 1.0737418E9F);
         } else {
            var8.mZhwkeAjCq(var18.m_61955_(), var18.m_61956_(), var18.m_61957_(), var18.m_61958_());
         }

         if (this.areaBox != null) {
            var8.mzoODJsmdS(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
            var19 = Double.POSITIVE_INFINITY;
         } else {
            var8.mzoODJsmdS(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
         }

         if (this.side) {
            this.mTcEPqhxIu(var4.pos.f_82479_, var4.pos.f_82481_);
            this.mdErEslGcF(var8, Util.m_137550_());
         }

         var7.setVanillaMask(this.mask, this.maskOriginX, this.maskOriginZ, this.maskHash);
         var7.setVanillaFade(this.mask, this.maskWrites);
         double var21 = this.minecraft.f_91066_.m_193772_() * 16.0;
         CgTRNVKFMm var23 = this.generator;
         if (var23 != null) {
            var8.mppfdAJjbv(var23.queueDepth(this.threads));
         }

         var8.mLpBOGLfRj(SGVulkanite.fogSpherical(), SGVulkanite.fogCylindrical());
         double var24 = var4.pos.f_82479_;
         double var26 = var4.pos.f_82480_;
         double var28 = var4.pos.f_82481_;
         var8.mriEIkXfpX(
            var24,
            var26,
            var28,
            var11,
            var14,
            var16,
            var19,
            var21,
            this.config.detailPixels,
            this.config.uploadBudget() * 1024L * 1024L,
            (int)Math.round(this.minecraft.m_91268_().m_85441_() * var12),
            (int)Math.round(this.minecraft.m_91268_().m_85442_() * var12)
         );
         if (var23 != null) {
            var23.pump();
         }

         var7.flushUploads();
         var7.modelDraws(var8.mjMfsnLGdi());
         var7.beams(this.beamTexels, 0);
         if (!ChIiMGZwtV.mxzWDLsvdY()) {
            CwjcJoXDeI.nearestLod(nearestLod(var24, var26, var28, var8.mTXAejSvcA(), var8.mabWBdbedm(), var8.mypHvfKhSV()));
         }

         float var30 = CwjcJoXDeI.depthScale;
         CwjcJoXDeI.depthScale = 1.0F;

         try {
            CwjcJoXDeI.NjOkJYZJlv var31 = new CwjcJoXDeI.NjOkJYZJlv(var2, var11, var10, var24, var26, var28, this.maskOriginX, this.maskOriginZ);
            var7.draw(var31, var8.mTXAejSvcA(), var8.mabWBdbedm(), var8.mypHvfKhSV(), var3, var8.fPfFiNuIcC);
            viewTrace = "opaque "
               + var8.mTXAejSvcA().size()
               + " translucent "
               + var8.mypHvfKhSV().size()
               + " at "
               + (int)var24
               + " "
               + (int)var26
               + " "
               + (int)var28;
         } finally {
            CwjcJoXDeI.depthScale = var30;
         }
      }
   }

   private void mTcEPqhxIu(double var1, double var3) {
      byte var5 = 64;
      int var6 = Mth.m_14107_(var1) >> 4;
      int var7 = Mth.m_14107_(var3) >> 4;
      long var8 = Util.m_137550_();
      if (this.maskDirty || var6 - var5 != this.maskOriginX || var7 - var5 != this.maskOriginZ || var8 - this.sideMaskAt >= 500L) {
         this.maskDirty = false;
         this.sideMaskAt = var8;
         this.maskOriginX = var6 - var5;
         this.maskOriginZ = var7 - var5;
         ClientChunkCache var10 = this.level.m_7726_();
         int var11 = Math.min(this.minecraft.f_91066_.m_193772_(), var5 - 1);
         long var12 = this.maskOriginX * -7046029254386353131L ^ this.maskOriginZ * -4417276706812531889L;

         for (int var14 = 0; var14 < 128; var14++) {
            for (int var15 = 0; var15 < 128; var15++) {
               int var16 = var15 - var5;
               int var17 = var14 - var5;
               boolean var18 = var16 * var16 + var17 * var17 <= var11 * var11 && var10.m_5563_(var6 + var16, var7 + var17);
               if (var18) {
                  var12 = var12 * 1099511628211L ^ var14 * 128 + var15;
               }

               this.mask.put(var14 * 128 + var15, (byte)(var18 ? -1 : 0));
            }
         }

         this.goneSumsStale = true;
         this.maskWrites++;
         this.maskHash = var12;
      }
   }

   public void releaseViews() {
      this.viewsThisFrame = 0;
      if (!this.side) {
         long var1 = System.nanoTime();

         for (int var3 = 0; var3 < 2; var3++) {
            CReNmVTXmt.View var4 = this.views[var3];
            if (var4 != null && var4.ftkEjUHEbR != null && var1 - var4.fWXeWjCsKN > 10000000000L) {
               this.mgGfTlhEZO(var4);
               SGVulkanite.LOGGER.info("SGVK D0105 {}", 10L);
            }
         }
      }
   }

   private void mgGfTlhEZO(CReNmVTXmt.View var1) {
      if (var1.tiles != null) {
         var1.tiles.mlAPiQCXMT();
      }

      if (var1.ftkEjUHEbR != null) {
         CPvxafAVlw.mMzjYIHQUY(var1.ftkEjUHEbR::close);
      }

      var1.ftkEjUHEbR = null;
      var1.tiles = null;
   }

   private void mdErEslGcF(CutaKGufcl var1, long var2) {
      this.realChunks.drainChanged(var2x -> {
         if (!this.mwApuanpnN(var2x, (byte)2)) {
            this.remakeCounts[0]++;
            var1.mcVjOpMZSb(ChunkPos.m_45592_(var2x), ChunkPos.m_45602_(var2x));
         }
      });
      this.realChunks.drainChangedFine(var2x -> {
         if (!this.mwApuanpnN(var2x, (byte)(!this.realChunks.explored(var2x) && (this.generator instanceof CtoLeuhcCk || fpGIlAyMXK) ? 1 : 2))) {
            this.remakeCounts[0]++;
            var1.mKqXOKKLCY(ChunkPos.m_45592_(var2x), ChunkPos.m_45602_(var2x), 0, 0, 8);
            if (this.realChunks.explored(var2x)) {
               this.leaving.add(var2x);
            } else if (!(this.generator instanceof CtoLeuhcCk) && !fpGIlAyMXK) {
               var1.mKqXOKKLCY(ChunkPos.m_45592_(var2x), ChunkPos.m_45602_(var2x), 1, 20, 8);
            }
         }
      });
      this.mbCAGLZWrM(var1);
      this.mpMpzMOzPe(var1, var2);

      for (int[] var4 = this.laidOut.poll(); var4 != null; var4 = this.laidOut.poll()) {
         int var5 = var4.length > 4 ? var4[4] : 20;
         int var6 = var4.length > 5 ? var4[5] : 0;

         for (int var7 = var4[0] >> 4; var7 <= var4[2] >> 4; var7++) {
            for (int var8 = var4[1] >> 4; var8 <= var4[3] >> 4; var8++) {
               this.remakeCounts[1]++;
               var1.mKqXOKKLCY(var7, var8, var6, var5, 32);
            }
         }
      }
   }

   public void render(CzHtwrGELl var1, Matrix4fc var2, CgZkprwoND var3) {
      if (fvELlmHXKV != null && !this.autoPerfDone && System.nanoTime() - this.startedAt > Long.parseLong(fvELlmHXKV.split(":")[0]) * 1000000000L) {
         this.autoPerfDone = true;
         this.startPerf(Integer.parseInt(fvELlmHXKV.split(":")[1]), false);
      }

      this.mmCQXkrMgA();
      this.mDMrKPzDLk();
      this.renderedFrames.incrementAndGet();
      this.releaseViews();
      if (!paused && !ShaderPacks.broken() && !VulkanMod.BROKEN) {
         long var74 = Util.m_137550_();
         if (!this.importsOffered && this.tiles != null) {
            this.mYeXiFwjmQ();
            this.mTgqFBRAhH();
            this.mSxpavmPxt();
            this.mpRNPLWnTJ();
            this.mkRhtbrLJN();
         }

         CAZWbsLOMG var6 = this.importJob;
         if (var6 != null && !var6.running() && !this.importAnnounced && this.minecraft.f_91074_ != null) {
            this.importAnnounced = true;
            this.minecraft.f_91074_.m_5661_(Component.m_237113_("SGVulkanite import: " + var6.status()), false);
         }

         this.mCXxlIBWrf(var74);
         this.mcoVDFQfjy(var74);
         if (var74 - this.beamsReadAt > 5000L) {
            this.beamsReadAt = var74;
            this.mRbYIKQcGp();
         }

         if (this.realGen != null && this.minecraft.f_91074_ != null) {
            if (this.config.generatedAreaOnly && !Double.isNaN(this.areaX)) {
               this.realGen.mGamXsnCCx((int)Math.floor(this.areaX), (int)Math.floor(this.areaZ));
            } else {
               this.realGen.mGamXsnCCx(this.minecraft.f_91074_.m_146903_(), this.minecraft.f_91074_.m_146907_());
            }

            this.realGen.mfTSIgYhSh(System.nanoTime());
         }

         if (this.tiles != null) {
            this.mdErEslGcF(this.tiles, var74);
         }

         if (this.serverBuilds != null && this.minecraft.f_91074_ != null) {
            this.serverBuilds.frame(this.minecraft.f_91074_.m_20185_(), this.minecraft.f_91074_.m_20189_());
         }

         if (var74 - this.lastSave > 30000L) {
            this.lastSave = var74;
            this.realChunks.save();
            this.beams.save();
            this.mTgqFBRAhH();
            if (this.serverBuilds != null) {
               CompletableFuture.runAsync(this.serverBuilds::save);
            }

            CVkqqqEKti var7 = this.tileCache;
            if (var7 != null) {
               CompletableFuture.runAsync(var7::save);
            }
         }

         CqNcAbhwRY var75 = var1.fUQNkfEMVL;
         Matrix4fc var8 = SGVulkanite.renderProjection();
         if (!this.closed && var75.fjeKhYuZIs && var8 != null) {
            if (this.renderer == null) {
               this.renderer = new CwjcJoXDeI(this.config.gpuMemory(), this.minY, this.maxY);
               this.tiles = new CutaKGufcl(
                  this.workers, this.threads, this::buildTileTimed, this::mRwiqGBWeS, this::mOtKEowidG, this::mWDkqeJVMG, this.renderer, this.minY, this.maxY
               );
               this.tiles.mMUtLGLUfc(this::mwbgDCUdql);
               this.tiles.mgMfzYTYYl(this::mHFZwFNYrZ);
               this.tiles.mWTcZMaeMK(this::mlhvlOPOTt);
            }

            GlaNotice.check();
            long var9 = System.nanoTime();
            CgTRNVKFMm var11 = this.generator;
            CwjcJoXDeI var12 = this.renderer;
            CutaKGufcl var13 = this.tiles;
            var12.beginFrame();
            var12.setAmbientOcclusion(this.config.ambientOcclusion);
            var12.setQuality(this.config.detailPixels);
            var12.setEdgeSmoothing(this.config.edgeSmoothing);
            this.mcBPkKBWlt();
            SGVulkaniteConfig.LodResolution var14 = LOD_RESOLUTION != null ? LOD_RESOLUTION : this.config.lodResolution;
            var12.setHalfSize(var14 == SGVulkaniteConfig.LodResolution.HALF || var14 == SGVulkaniteConfig.LodResolution.AUTO && ConfigValues.autoHalfSize());
            long var15 = System.nanoTime();
            var12.syncTables(this.models, this.biomes, this.faceTiles);
            long var17 = System.nanoTime() - var15;
            Matrix4f var19 = new Matrix4f(var8);
            if (!ChIiMGZwtV.mxzWDLsvdY()) {
               CwjcJoXDeI.nearestLod(
                  nearestLod(
                     var75.pos.f_82479_, var75.pos.f_82480_, var75.pos.f_82481_, this.tiles.mTXAejSvcA(), this.tiles.mabWBdbedm(), this.tiles.mypHvfKhSV()
                  )
               );
            }

            Matrix4f var20 = CwjcJoXDeI.reversed(var19, ChIiMGZwtV.mxzWDLsvdY());
            Matrix4f var21 = new Matrix4f(var20).mul(var2);
            CsKnTvPfUv.NoxAZKPDvv var22 = CsKnTvPfUv.of(this.minecraft, var75.pos, var2, var20, var21, this.minecraft.m_91296_());
            CsKnTvPfUv.current = var22;
            Matrix4f var23 = var22 != null ? new Matrix4f(var22.viewProjection()) : var21;
            double var24 = var22 != null ? var22.x() : var75.pos.f_82479_;
            double var26 = var22 != null ? var22.y() : var75.pos.f_82480_;
            double var28 = var22 != null ? var22.z() : var75.pos.f_82481_;
            double var30 = CKmeauQsSS.scale(this.minecraft);
            double var32 = var19.m11() * this.minecraft.m_91268_().m_85442_() * 0.5 * var30;
            double var34 = this.minecraft.m_91268_().m_85442_() * 0.5 * var30 / Math.tan(Math.toRadians(70.0) * 0.5);
            WorldBorder var36 = this.level.m_6857_();
            double var37 = this.config.distanceChunks > 0 ? this.config.distanceChunks * 16.0 : Double.POSITIVE_INFINITY;
            if (SGVulkanite.letItRip) {
               SGVulkanite.ripNotice();
               var37 = this.mDWtivedpG(var37, var36, var24, var28);
               SGVulkanite.setRadiusBlocks((float)var37);
               this.tiles.mZhwkeAjCq(-1.0737418E9F, -1.0737418E9F, 1.0737418E9F, 1.0737418E9F);
            } else {
               this.ripRadius = 0.0;
               this.tiles.mZhwkeAjCq(var36.m_61955_(), var36.m_61956_(), var36.m_61957_(), var36.m_61958_());
               if (this.config.generatedAreaOnly && !Double.isInfinite(var37)) {
                  if (Double.isNaN(this.areaX)) {
                     double var39 = CqDxvKXvBA.mTGmsjlVvp(4);
                     this.areaX = var24;
                     this.areaZ = var28;
                     this.areaBox = new double[]{
                        Math.floor((this.areaX - var37) / var39) * var39,
                        Math.floor((this.areaZ - var37) / var39) * var39,
                        Math.ceil((this.areaX + var37) / var39) * var39,
                        Math.ceil((this.areaZ + var37) / var39) * var39
                     };
                     SGVulkanite.LOGGER
                        .info(
                           "SGVK D0106 {} {} {} {} {} {} {}",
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

                  this.tiles.mzoODJsmdS(this.areaBox[0], this.areaBox[1], this.areaBox[2], this.areaBox[3]);
                  double var76 = Math.hypot(
                     Math.max(Math.abs(var24 - this.areaBox[0]), Math.abs(var24 - this.areaBox[2])),
                     Math.max(Math.abs(var28 - this.areaBox[1]), Math.abs(var28 - this.areaBox[3]))
                  );
                  var37 = Double.POSITIVE_INFINITY;
                  SGVulkanite.setRadiusBlocks((float)Math.min(var76, mNhTISGPRv(var36, var24, var28)));
               } else {
                  this.tiles.mzoODJsmdS(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
                  SGVulkanite.setRadiusBlocks((float)Math.min(var37, mNhTISGPRv(var36, var24, var28)));
               }
            }

            if (this.generator instanceof CtoLeuhcCk var77 && var77.terrain().mbHZrmJmwd() != null) {
               var77.terrain()
                  .mbHZrmJmwd()
                  .focus(
                     (int)Math.floor(var24) >> 4, (int)Math.floor(var28) >> 4, Double.isInfinite(var37) ? Integer.MAX_VALUE : (int)(var37 / 16.0 * 1.25) + 128
                  );
            }

            long var78 = System.nanoTime();
            int var41 = this.minecraft.f_91066_.m_193772_();
            this.mofEiscBjj(var24, var26, var28, var41);
            var12.setVanillaMask(this.mask, this.maskOriginX, this.maskOriginZ, this.maskHash);
            this.mUNoAbdvvC();
            var12.setVanillaFade(this.mask, this.maskWrites);
            double var42 = var41 * 16.0;
            if (!fsjJZUoKYl) {
               CrnEoSvxBf.reset();
               ObjectListIterator var44 = this.minecraft.f_91060_.f_194297_.iterator();

               while (var44.hasNext()) {
                  Object var45 = var44.next();
                  RenderChunk var46 = ((RenderChunkInfo)var45).f_109839_;
                  if (var46.m_112835_() != CompiledChunk.f_112748_) {
                     BlockPos var47 = var46.m_112839_();
                     CrnEoSvxBf.mEpGzahYjS(var47.m_123341_() >> 4, var47.m_123342_() >> 4, var47.m_123343_() >> 4);
                     SGVulkanite.chunkShown(var47.m_123341_() >> 4, var47.m_123343_() >> 4);
                  }
               }
            }

            long var79 = System.nanoTime() - var78;
            double var80 = var24;
            double var48 = var26;
            double var50 = var28;
            long var52 = System.nanoTime();
            if (var11 != null) {
               var13.mppfdAJjbv(var11.queueDepth(this.threads));
            }

            var13.mLpBOGLfRj(SGVulkanite.fogSpherical(), SGVulkanite.fogCylindrical());
            this.mIemJoTokx(var34, var42);
            var13.mriEIkXfpX(
               var80,
               var48,
               var50,
               var23,
               var32,
               var34,
               var37,
               var42,
               this.config.detailPixels,
               this.config.uploadBudget() * 1024L * 1024L,
               (int)Math.round(this.minecraft.m_91268_().m_85441_() * var30),
               (int)Math.round(this.minecraft.m_91268_().m_85442_() * var30)
            );
            if (CYIeNkcYDa.mmaRJmOvRA()) {
               long var54 = System.nanoTime() + fUcKTZjtZg;

               for (byte var56 = 0;
                  (var13.mYmoytDOxy() || var56 < 2) && System.nanoTime() < var54 && !this.closed;
                  var56 = (byte)(var13.mYmoytDOxy() ? 0 : var56 + 1)
               ) {
                  LockSupport.parkNanos(2000000L);
                  if (var11 != null) {
                     var11.pump();
                     var11.remakes(var13::mdnbGostAR);
                  }

                  var13.mriEIkXfpX(
                     var80,
                     var48,
                     var50,
                     var23,
                     var32,
                     var34,
                     var37,
                     var42,
                     this.config.detailPixels,
                     Long.MAX_VALUE,
                     (int)Math.round(this.minecraft.m_91268_().m_85441_() * var30),
                     (int)Math.round(this.minecraft.m_91268_().m_85442_() * var30)
                  );
                  var12.flushUploads();
               }
            }

            long var81 = System.nanoTime() - var52;
            long var82 = System.nanoTime();
            if (this.generator instanceof CtoLeuhcCk var58) {
               var58.terrain().mjBTvqcDzU((int)Math.floor(var80), (int)Math.floor(var50));
            }

            long var83 = System.nanoTime();
            if (!var23.equals(this.lastViewProjection) || var80 != this.lastCameraX || var48 != this.lastCameraY || var50 != this.lastCameraZ) {
               this.lastMoved = var83;
               this.lastViewProjection.set(var23);
               this.lastCameraX = var80;
               this.lastCameraY = var48;
               this.lastCameraZ = var50;
            }

            CepSnOtSjj.NHFlcEDgrb.moving = var83 - this.lastMoved < 500000000L;
            if (var11 != null) {
               var11.pump();
               var11.remakes(var2x -> {
                  this.remakeCounts[2]++;
                  var13.mdnbGostAR(var2x);
               });
            }

            long var60 = System.nanoTime();
            long var62 = var60 - var82;
            var12.flushUploads();
            long var64 = System.nanoTime();
            this.lastFlushNanos = var64 - var60;
            if (this.lastFrame != 0L) {
               this.frameTimes[this.frameCount++ & this.frameTimes.length - 1] = var64 - this.lastFrame;
               FrameGate.frame(var64 - this.lastFrame, this.threads);
            }

            this.lastFrame = var64;
            if (var13.fPfFiNuIcC != this.quadsVersion) {
               long var66 = 0L;

               for (CwjcJoXDeI.NdIKjEVLJO var69 : var13.mTXAejSvcA()) {
                  var66 += var12.quadsIn(var69, true);
               }

               for (CwjcJoXDeI.NdIKjEVLJO var88 : var13.mypHvfKhSV()) {
                  var66 += var12.quadsIn(var88, false);
               }

               for (CwjcJoXDeI.NdIKjEVLJO var89 : var13.mabWBdbedm()) {
                  var66 += var12.quadsIn(var89, false);
               }

               this.quadsDrawn = var66;
               this.quadsVersion = var13.fPfFiNuIcC;
            }

            int var84 = Math.abs(this.config.curvature);
            int var67 = var84 != 0 && var84 * 50L < 1048576L ? Integer.highestOneBit(var84 * 50) : 0;
            if (var67 != CuLRvsfgOl.fViuzHgMzs) {
               CuLRvsfgOl.fViuzHgMzs = var67;
               var13.mnZiUYjQli();
            }

            if (!SGVulkanite.reloading && CuMYLDNvvn.refresh(this.biomes, this.models, Util.m_137550_())) {
               var13.mnZiUYjQli();
            }

            boolean var87 = CuLRvsfgOl.fQshkrVJBI && !ShaderPacks.inUse();
            if (var87 != CuLRvsfgOl.fqJgsxIXzj) {
               CuLRvsfgOl.fqJgsxIXzj = var87;
               var13.mnZiUYjQli();
            }

            long var90 = System.nanoTime();
            long[] var71 = new long[3];
            if (drawing) {
               CwjcJoXDeI.NjOkJYZJlv var72 = new CwjcJoXDeI.NjOkJYZJlv(
                  var2, var21, var20, var75.pos.f_82479_, var75.pos.f_82480_, var75.pos.f_82481_, this.maskOriginX, this.maskOriginZ, var24, var26, var28
               );
               CwjcJoXDeI.NjOkJYZJlv var73 = this.mKAbpPagBa(var72, var13.mTXAejSvcA());
               CwjcJoXDeI.depthScale = !VulkanMod.ON
                     && !ChIiMGZwtV.mxzWDLsvdY()
                     && !ShaderPacks.inUse()
                     && var75.pos.f_82480_ >= this.level.m_151558_() + 2048.0
                  ? CwjcJoXDeI.noClipDepthScale()
                  : 1.0F;
               CloudDepth.frame(var19, var20, ChIiMGZwtV.mxzWDLsvdY(), var73 != var72);
               var12.modelDraws(var13.mjMfsnLGdi());
               this.beamCount = 0;
               if (!this.beams.mgTIJsSNUe()) {
                  this.beams
                     .mdTyLAMXIP(
                        var80,
                        var50,
                        var1x -> this.level.m_7726_().m_62227_(ChunkPos.m_45592_(var1x), ChunkPos.m_45602_(var1x), false) != null,
                        this.maxY,
                        this.beamSink
                     );
               }

               var12.beams(this.beamTexels, this.beamCount);
               var71[0] = System.nanoTime();
               var71[1] = var71[0];
               var12.draw(var73, var13.mTXAejSvcA(), var13.mabWBdbedm(), var13.mypHvfKhSV(), var3, var13.fPfFiNuIcC);
               var71[2] = System.nanoTime();
            }

            long var91 = System.nanoTime() - var9;
            if (this.perf != null && var91 > 8000000L) {
               SGVulkanite.LOGGER
                  .info(
                     String.format(
                        Locale.ROOT,
                        "[perf] long lod frame %.1f ms: tables %.1f (model quads %.1f entities %.1f rows %.1f animated %.1f new faces %.1f), mask %.1f, tiles %.1f (upload %.1f walk %.1f pick %.1f), pump %.1f, flush %.1f, counts %.1f, beams %.1f, frame data %.1f, draw %.1f, new arena %.1f, new staging %.1f",
                        var91 / 1000000.0,
                        var17 / 1000000.0,
                        CwjcJoXDeI.SYNC_NANOS[0] / 1000000.0,
                        CwjcJoXDeI.SYNC_NANOS[1] / 1000000.0,
                        CwjcJoXDeI.SYNC_NANOS[2] / 1000000.0,
                        CwjcJoXDeI.SYNC_NANOS[3] / 1000000.0,
                        CwjcJoXDeI.SYNC_NANOS[4] / 1000000.0,
                        var79 / 1000000.0,
                        var81 / 1000000.0,
                        var13.fQTBpOBEio / 1000000.0,
                        var13.fzMDSZbzeL / 1000000.0,
                        var13.fXbqNCOsFm / 1000000.0,
                        var62 / 1000000.0,
                        this.lastFlushNanos / 1000000.0,
                        (var90 - var64) / 1000000.0,
                        drawing ? (var71[0] - var90) / 1000000.0 : 0.0,
                        drawing ? (var71[1] - var71[0]) / 1000000.0 : 0.0,
                        drawing ? (var71[2] - var71[1]) / 1000000.0 : 0.0,
                        var12.lastArenaMillis,
                        var12.lastStagingMillis
                     )
                  );
            }

            var12.lastArenaMillis = 0.0;
            var12.lastStagingMillis = 0.0;
            this.drawMs = this.drawMs * 0.95 + (System.nanoTime() - var64) / 1000000.0 * 0.05;
            if (this.perf != null && this.perf.mOkYDfsrIK(this, var13, var12, System.nanoTime() - var64, System.nanoTime() - var9, var80, var48, var50, var2)) {
               this.perf = null;
            }

            this.frameMillis = this.frameMillis * 0.95 + (System.nanoTime() - var9) / 1000000.0 * 0.05;
            this.radiusShown = this.config.distanceChunks <= 0 && !SGVulkanite.letItRip
               ? Math.max(Math.max(var24 - var36.m_61955_(), var36.m_61957_() - var24), Math.max(var28 - var36.m_61956_(), var36.m_61958_() - var28))
               : var37;
            this.fullDetailBlocks = var32 / Math.max(0.05, this.config.detailPixels);
         }
      } else {
         CqNcAbhwRY var4 = var1.fUQNkfEMVL;
         if (this.perf != null && this.tiles != null && this.renderer != null) {
            this.tiles.fQTBpOBEio = this.tiles.fzMDSZbzeL = this.tiles.fXbqNCOsFm = this.tiles.fRzFSLNrAD = 0L;
            this.lastFlushNanos = 0L;
            if (this.perf.mOkYDfsrIK(this, this.tiles, this.renderer, 0L, 0L, var4.pos.f_82479_, var4.pos.f_82480_, var4.pos.f_82481_, var2)) {
               this.perf = null;
            }
         }
      }
   }

   private static double mNhTISGPRv(WorldBorder var0, double var1, double var3) {
      return Math.max(256.0, Math.max(Math.max(var1 - var0.m_61955_(), var0.m_61957_() - var1), Math.max(var3 - var0.m_61956_(), var0.m_61958_() - var3)));
   }

   private double mDWtivedpG(double var1, WorldBorder var3, double var4, double var6) {
      long var8 = System.currentTimeMillis();
      if (this.ripRadius == 0.0) {
         double var10 = Math.max(Math.max(var4 - var3.m_61955_(), var3.m_61957_() - var4), Math.max(var6 - var3.m_61956_(), var3.m_61958_() - var6));
         this.ripRadius = Math.min(1.0737418E9F, Math.max(4096.0, Math.min(var1, var10)));
         this.ripGrown = var8;
      }

      if (!SGVulkanite.ripPaused && this.ripRadius < 1.0737418E9F && var8 - this.ripGrown >= 1000L) {
         if (this.tiles.mawdqMNneQ() <= this.threads) {
            this.ripRadius = Math.min(1.0737418E9F, this.ripRadius * 1.5);
            this.ripGrown = var8;
         } else {
            this.ripGrown = var8 - 750L;
         }
      }

      return this.ripRadius;
   }

   public String drawnAround(int var1, int var2, int var3) {
      CutaKGufcl var4 = this.tiles;
      if (var4 == null) {
         return "no tiles";
      }

      StringBuilder var5 = new StringBuilder();

      for (int var6 = -var3; var6 <= var3; var6++) {
         for (int var7 = -var3; var7 <= var3; var7++) {
            int var8 = var1 + var7 - this.maskOriginX;
            int var9 = var2 + var6 - this.maskOriginZ;
            int var10 = var8 >= 0 && var9 >= 0 && var8 < 128 && var9 < 128 ? this.mask.get(var9 * 128 + var8) & 0xFF : -1;
            var5.append("\n    ")
               .append(var7)
               .append(' ')
               .append(var6)
               .append(" mask ")
               .append(var10)
               .append(':')
               .append(var4.maSyBuaZpk(var1 + var7, var2 + var6));
            if (Math.abs(var7) <= 1 && Math.abs(var6) <= 1) {
               String var11 = this.realChunks.probe((var1 + var7) * 16 + 8, (var2 + var6) * 16 + 8);
               var5.append("\n      store at the middle: ").append(var11.length() > 300 ? var11.substring(0, 300) : var11);
            }
         }
      }

      return var5.toString();
   }

   public String facesIn(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      CutaKGufcl var8 = this.tiles;
      if (var8 == null) {
         return "no tiles";
      }

      Matcher var9 = Pattern.compile(" m(\\d+) ").matcher(var8.mKlRGtBIZv(var1, var2, var3, var4, var5, var6, var7));
      StringBuilder var10 = new StringBuilder();

      while (var9.find()) {
         BlockState var11 = this.models.stateOf(Integer.parseInt(var9.group(1)));
         var9.appendReplacement(var10, " m" + var9.group(1) + "=" + (var11 == null ? "?" : var11.m_60734_().m_7705_().replace("block.minecraft.", "")) + " ");
      }

      var9.appendTail(var10);
      return var10.toString();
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
            boolean var13 = this.minecraft.f_91073_ != null && this.minecraft.f_91073_.m_7726_().m_5563_(var7, var8);
            var4.append(var12)
               .append((char)(!var13 ? 'x' : (SGVulkanite.edgeChunk(var7, var8) ? 'e' : ' ')))
               .append((char)(var6 == 0 && var5 == 0 ? '<' : ' '));
         }
      }

      return var4.toString();
   }

   private void mlhvlOPOTt() {
      this.mask.get(0, this.walkMask);
      if (this.goneSumsStale || this.walkOriginX != this.maskOriginX || this.walkOriginZ != this.maskOriginZ) {
         this.goneSumsStale = false;
         this.walkSumsStale = true;
      }

      this.walkOriginX = this.maskOriginX;
      this.walkOriginZ = this.maskOriginZ;
   }

   private boolean mwbgDCUdql(int var1, int var2, int var3, int var4) {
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

   private boolean mHFZwFNYrZ(int var1, int var2, int var3, int var4) {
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
                  && SGVulkanite.leftAt(ChunkPos.m_45589_(this.walkOriginX + var11, this.walkOriginZ + var10)) == Long.MIN_VALUE) {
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
      long var2 = var1.m_7697_().m_45588_();
      this.loadedAt.remove(var2);
      this.readySince.remove(var2);
      SGVulkanite.chunkHidden(var1.m_7697_().f_45578_, var1.m_7697_().f_45579_);
      this.maskDirty = true;
   }

   private void mofEiscBjj(double var1, double var3, double var5, int var7) {
      int var8 = Mth.m_14107_(var1) >> 4;
      int var9 = Mth.m_14107_(var5) >> 4;
      byte var10 = 64;
      if (this.maskPending && ++this.maskRecheck % 4 == 0) {
         this.maskDirty = true;
      }

      int var11 = Mth.m_14107_(var3) >> 4;
      SGVulkanite.setRealArea(var1, var5, Math.max(16.0, var7 * 16.0 - 32.0));
      int var12 = Mth.m_14107_(var1) >> 2;
      int var13 = Mth.m_14107_(var5) >> 2;
      boolean var14 = SGVulkanite.SMOOTH_AREA && (var12 != this.maskQuarterX || var13 != this.maskQuarterZ);
      boolean var15 = SGVulkanite.takeEdgesMoved();
      if (this.maskDirty || var14 || var15 || var8 - var10 != this.maskOriginX || var9 - var10 != this.maskOriginZ || var11 != this.maskSectionY) {
         this.maskQuarterX = var12;
         this.maskQuarterZ = var13;
         this.maskDirty = false;
         this.maskSectionY = var11;
         this.maskCamY = var3;
         this.maskReachY = VulkanMod.ON ? Double.MAX_VALUE : var7 * 16.0 - 16.0;
         this.maskOriginX = var8 - var10;
         this.maskOriginZ = var9 - var10;
         ClientChunkCache var16 = this.level.m_7726_();
         int var17 = Math.min(var7, var10 - 1);
         ArrayList var18 = new ArrayList();
         boolean var19 = false;
         byte var20 = 0;
         byte var21 = 0;
         int[] var22 = new int[256];
         int var23 = 0;
         long var24 = this.maskOriginX * -7046029254386353131L ^ this.maskOriginZ * -4417276706812531889L ^ var11;
         long var26 = Util.m_137550_();
         LongOpenHashSet var28 = new LongOpenHashSet();

         for (int var29 = 0; var29 < 128; var29++) {
            for (int var30 = 0; var30 < 128; var30++) {
               int var31 = var30 - var10;
               int var32 = var29 - var10;
               boolean var33 = VulkanMod.ON ? Math.max(Math.abs(var31), Math.abs(var32)) <= var17 : var31 * var31 + var32 * var32 <= var17 * var17;
               boolean var34 = var33 && var16.m_5563_(var8 + var31, var9 + var32);
               boolean var35 = var34 && this.mfTxXHGcYd(var8 + var31, var9 + var32);
               if (var34 && (var35 || this.mykZIxCUwK(var8 + var31, var9 + var32, Math.max(Math.abs(var31), Math.abs(var32))))) {
                  var28.add(ChunkPos.m_45589_(var8 + var31, var9 + var32));
               }

               var19 |= var34 && !var35 && !this.mxmiPMkwsv(var8 + var31, var9 + var32);
               if (var35) {
                  var24 = var24 * 1099511628211L ^ var29 * 128 + var30;
               }

               var20 += var34 ? 1 : 0;
               var21 += var35 ? 1 : 0;
               byte var36 = 0;
               if (var34) {
                  long var37 = ChunkPos.m_45589_(var8 + var31, var9 + var32);
                  var36 = this.mUmggUvfCL(var37, var26, var35);
                  if (mhbACslOiy(var36)) {
                     this.animating.add(var37);
                  }

                  if (var35) {
                     this.drawnNow.add(var37);
                  }
               }

               this.mask.put(var29 * 128 + var30, var36);
               this.goneSumsStale = true;
               if (var36 == -1) {
                  int var45 = var23 * 2;
                  if (var22.length < var45 + 2) {
                     var22 = Arrays.copyOf(var22, var22.length * 2 + 64);
                  }

                  var22[var45] = var8 + var31;
                  var22[var45 + 1] = var9 + var32;
                  var23++;
               }

               if (var35) {
                  int[] var46 = Math.max(Math.abs(var31), Math.abs(var32)) <= 6 ? this.realChunks.cellGround(var8 + var31, var9 + var32) : null;
                  if (var46 != null) {
                     for (int var47 = 0; var47 < 16; var47++) {
                        int var39 = var46[var47];
                        if (var39 != Integer.MIN_VALUE && var39 != Integer.MAX_VALUE) {
                           var18.add(
                              new CfidNVoOPo.NalQXGLwbm(
                                 (var8 + var31) * 16.0 + (var47 & 3) * 4, (var9 + var32) * 16.0 + (var47 >> 2) * 4, 4.0, var39, var39, null
                              )
                           );
                        }
                     }
                  } else {
                     int var38 = this.realChunks.groundMin(var8 + var31, var9 + var32);
                     if (var38 != Integer.MIN_VALUE) {
                        var18.add(new CfidNVoOPo.NalQXGLwbm((var8 + var31) * 16.0, (var9 + var32) * 16.0, 16.0, var38, var38, null));
                     }
                  }
               }
            }
         }

         this.maskPending = var19;
         if (this.completeBefore != null) {
            LongIterator var40 = this.completeBefore.iterator();

            while (var40.hasNext()) {
               long var43 = var40.nextLong();
               if (!var28.contains(var43) && SGVulkanite.shownAt(var43) != Long.MIN_VALUE && var16.m_5563_(ChunkPos.m_45592_(var43), ChunkPos.m_45602_(var43))) {
                  this.completeDrops++;
               }
            }
         }

         this.completeBefore = var28;
         SGVulkanite.setCompleteChunks(var28);
         this.mBTEYGSatZ(var28);
         this.maskLoaded = var20;
         this.maskDrawn = var21;
         CrnEoSvxBf.mKdBMzKYnX(var22, var23, this.minY >> 4, this.maxY + 15 >> 4);
         this.tiles.mekXxFpIXQ(var18);
         if (var24 != this.maskHash) {
            this.maskHash = var24;
         }

         this.goneNow.clear();
         LongIterator var41 = this.drawnBefore.iterator();

         while (var41.hasNext()) {
            long var44 = var41.nextLong();
            if (!this.drawnNow.contains(var44)) {
               this.goneNow.add(var44);
            }
         }

         this.handedOver.keySet().removeIf(var1x -> !this.drawnNow.contains(var1x));
         this.maskWrites++;
         if (!this.goneNow.isEmpty()) {
            this.tiles.mYVoVlwYXU(this.goneNow);
         }

         LongOpenHashSet var42 = this.drawnBefore;
         this.drawnBefore = this.drawnNow;
         this.drawnNow = var42;
         this.drawnNow.clear();
      }
   }

   private static boolean mhbACslOiy(byte var0) {
      return var0 != 0 && var0 != 127 && var0 != -1;
   }

   private byte mUmggUvfCL(long var1, long var3, boolean var5) {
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

         long var12 = var3 - var10 - fcgEiWvuAs;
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
      CutaKGufcl var4 = this.tiles;
      if (var4 != null && this.maskOriginX != Integer.MIN_VALUE && this.minecraft.f_91074_ != null) {
         double var5 = Math.toRadians(this.minecraft.f_91074_.m_146908_());
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);
         Vec3 var11 = this.minecraft.f_91074_.m_20182_();
         int var12 = 0;

         for (int var13 = 0; var13 < var2; var13++) {
            for (int var14 = 0; var14 < var2; var14++) {
               int var15 = this.maskOriginX + var14;
               int var16 = this.maskOriginZ + var13;
               if (this.level.m_7726_().m_5563_(var15, var16)) {
                  int var17 = this.realChunks.top(var15, var16);
                  double var18 = var15 * 16 + 8 - var11.f_82479_;
                  double var20 = var16 * 16 + 8 - var11.f_82481_;
                  double var22 = Math.sqrt(var18 * var18 + var20 * var20);
                  if (var17 != Integer.MIN_VALUE
                     && !(var22 < 24.0)
                     && !((var18 * var7 + var20 * var9) / Math.max(1.0, var22) < 0.85)
                     && !(var17 - 1 > var11.f_82480_ + 32.0)) {
                     boolean var24 = true;
                     double var25 = var11.f_82480_ + this.minecraft.f_91074_.m_20192_();

                     for (double var27 = 16.0 / var22; var27 < 1.0 - 12.0 / var22 && var24; var27 += 4.0 / var22) {
                        int var29 = Mth.m_14107_(var11.f_82479_ + var18 * var27);
                        int var30 = Mth.m_14107_(var11.f_82481_ + var20 * var27);
                        int var31 = this.realChunks.top(var29 >> 4, var30 >> 4);
                        var24 = var31 == Integer.MIN_VALUE || var31 < var25 + (var17 - var25) * var27 - 1.0;
                     }

                     if (var24) {
                        var3[0]++;
                        int var32 = this.mask.get(var13 * var2 + var14) & 255;
                        boolean var28 = CrnEoSvxBf.mQwhwnZyxc(var15, var17 - 1 >> 4, var16);
                        if (!var28) {
                           boolean var33 = var4.drawnAt(var15 * 16 + 8, var16 * 16 + 8) != null;
                           if (var32 == 255 || !var33) {
                              var3[var32 == 255 ? 1 : 2]++;
                              if (var12++ < 10) {
                                 long var34 = ChunkPos.m_45589_(var15, var16);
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
                                          SGVulkanite.shownAt(var34) == Long.MIN_VALUE ? -1L : Util.m_137550_() - SGVulkanite.shownAt(var34),
                                          SGVulkanite.leftAt(var34) != Long.MIN_VALUE,
                                          SGVulkanite.edgeChunk(var15, var16),
                                          this.sectionsReady(var15, var16),
                                          var33 ? "" : ", why no lod:" + var4.mVExUnSMtC(var15 * 16 + 8, var16 * 16 + 8)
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
      if (this.maskOriginX != Integer.MIN_VALUE && this.minecraft.f_91074_ != null) {
         short var3 = 128;
         int var4 = this.minecraft.f_91074_.m_146903_() >> 4;
         int var5 = this.minecraft.f_91074_.m_146907_() >> 4;

         for (int var6 = var5 - var1; var6 <= var5 + var1; var6++) {
            StringBuilder var7 = new StringBuilder();

            for (int var8 = var4 - var1; var8 <= var4 + var1; var8++) {
               int var9 = var8 - this.maskOriginX;
               int var10 = var6 - this.maskOriginZ;
               if (var9 >= 0 && var10 >= 0 && var9 < var3 && var10 < var3 && this.level.m_7726_().m_5563_(var8, var6)) {
                  int var11 = this.mask.get(var10 * var3 + var9) & 255;
                  int var12 = var11 == 0 ? 46 : (var11 == 1 ? 58 : (var11 < 127 ? 102 : (var11 == 127 ? 105 : (var11 < 255 ? 104 : 35))));
                  int var13 = this.realChunks.top(var8, var6);
                  if (var13 != Integer.MIN_VALUE && CrnEoSvxBf.mQwhwnZyxc(var8, var13 - 1 >> 4, var6)) {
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

   public String sectionsReady(int var1, int var2) {
      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      LevelChunk var5 = this.level.m_7726_().m_7587_(var1, var2, ChunkStatus.f_62326_, false);
      if (var3 != Integer.MIN_VALUE && var4 != Integer.MIN_VALUE && var5 != null) {
         StringBuilder var6 = new StringBuilder();

         for (int var7 = var3 - 1 >> 4; var7 <= var4 - 1 >> 4; var7++) {
            boolean var8 = flWdGzgYMN
               ? SodiumChunks.ready(var1, var7, var2)
               : this.minecraft.f_91060_.m_202430_(new BlockPos(var1 * 16 + 8, var7 * 16 + 8, var2 * 16 + 8));
            int var9 = this.level.m_151566_(var7);
            boolean var10 = var9 >= 0 && var9 < var5.m_7103_().length && var5.m_183278_(var9).m_188008_();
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
      CutaKGufcl var4 = this.tiles;
      if (var4 != null && this.maskOriginX != Integer.MIN_VALUE) {
         if (this.minecraft.f_91074_ == null) {
            return var3;
         }

         double var5 = Math.toRadians(this.minecraft.f_91074_.m_146908_());
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);
         Vec3 var11 = this.minecraft.f_91074_.m_20182_();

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
                  double var21 = var14 * 16 + 8 - var11.f_82479_;
                  double var23 = var15 * 16 + 8 - var11.f_82481_;
                  double var25 = (var21 * var7 + var23 * var9) / Math.max(1.0, Math.sqrt(var21 * var21 + var23 * var23));
                  if (var20 != Integer.MIN_VALUE && var25 > 0.7 && CrnEoSvxBf.mQwhwnZyxc(var14, var20 - 1 >> 4, var15)) {
                     var3[var25 > 0.9 ? 9 : 10]++;
                     if (this.stackLogged++ < 8) {
                        SGVulkanite.LOGGER
                           .info(
                              "fadeaudit stacked: chunk {} {} drawn by sodium, mask 0, {} blocks away, leaving {}, edge {}",
                              new Object[]{
                                 var14,
                                 var15,
                                 (int)Math.hypot(var21, var23),
                                 SGVulkanite.leftAt(ChunkPos.m_45589_(var14, var15)) != Long.MIN_VALUE,
                                 SGVulkanite.edgeChunk(var14, var15)
                              }
                           );
                     }
                  }
               }

               if (var18 == 255) {
                  int var32 = this.realChunks.top(var14, var15);
                  double var35 = var14 * 16 + 8 - var11.f_82479_;
                  double var37 = var15 * 16 + 8 - var11.f_82481_;
                  double var38 = (var35 * var7 + var37 * var9) / Math.max(1.0, Math.sqrt(var35 * var35 + var37 * var37));
                  if (var32 != Integer.MIN_VALUE
                     && var38 > 0.7
                     && var35 * var35 + var37 * var37 > 2304.0
                     && !CrnEoSvxBf.mQwhwnZyxc(var14, var32 - 1 >> 4, var15)) {
                     var3[var38 > 0.9 ? 7 : 8]++;
                  }
               }

               if (var19 == 0 && var18 >= 64 && var18 <= 255 && this.auditTick > 0) {
                  double var33 = var14 * 16 + 8 - var11.f_82479_;
                  double var22 = var15 * 16 + 8 - var11.f_82481_;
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
                  double var30 = (this.maskOriginX + var28) * 16 + 8 - var11.f_82479_;
                  double var17 = (this.maskOriginZ + var27) * 16 + 8 - var11.f_82481_;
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
                                    (int)Math.hypot(var34 - this.minecraft.f_91074_.m_20185_(), var36 - this.minecraft.f_91074_.m_20189_()),
                                    var4.mVExUnSMtC(var34, var36)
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
      if (this.minecraft.f_91074_ != null && this.maskOriginX != Integer.MIN_VALUE) {
         double var1 = Math.toRadians(this.minecraft.f_91074_.m_146908_());
         double var3 = -Math.sin(var1);
         double var5 = Math.cos(var1);
         Vec3 var7 = this.minecraft.f_91074_.m_20182_();
         StringBuilder var8 = new StringBuilder();
         short var9 = 128;

         for (int var10 = 0; var10 < var9; var10++) {
            for (int var11 = 0; var11 < var9; var11++) {
               int var12 = this.mask.get(var10 * var9 + var11) & 255;
               if (var12 != 0) {
                  int var13 = this.maskOriginX + var11;
                  int var14 = this.maskOriginZ + var10;
                  double var15 = var13 * 16 + 8 - var7.f_82479_;
                  double var17 = var14 * 16 + 8 - var7.f_82481_;
                  if (!((var15 * var3 + var17 * var5) / Math.max(1.0, Math.sqrt(var15 * var15 + var17 * var17)) < 0.2)
                     && !(var15 * var15 + var17 * var17 < 576.0)) {
                     int var19 = this.realChunks.top(var13, var14);
                     if (var19 != Integer.MIN_VALUE && (var12 == 127 || var12 == 255) && !CrnEoSvxBf.mQwhwnZyxc(var13, var19 - 1 >> 4, var14)) {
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

   private void mBTEYGSatZ(LongSet var1) {
      LongOpenHashSet var2 = new LongOpenHashSet(var1.size());
      LongIterator var3 = var1.iterator();

      while (var3.hasNext()) {
         long var4 = var3.nextLong();
         if (!SGVulkanite.edgeChunk(ChunkPos.m_45592_(var4), ChunkPos.m_45602_(var4))) {
            var2.add(var4);
         }
      }

      LongOpenHashSet var22 = this.drawnForFaces;
      this.drawnForFaces = var2;
      SGVulkanite.setDrawnForFaces(var2);
      if (fciGfmpNie) {
         LongOpenHashSet var23 = new LongOpenHashSet();
         if (var22 == null) {
            LongIterator var5 = var2.iterator();

            while (var5.hasNext()) {
               long var6 = var5.nextLong();
               int var8 = ChunkPos.m_45592_(var6);
               int var9 = ChunkPos.m_45602_(var6);

               for (int[] var13 : flgjsGPOKr) {
                  if (!var2.contains(ChunkPos.m_45589_(var8 + var13[0], var9 + var13[1]))) {
                     var23.add(var6);
                     break;
                  }
               }
            }
         }

         for (int var24 = 0; var22 != null && var24 < 2; var24++) {
            LongOpenHashSet var26 = var24 == 0 ? var2 : var22;
            LongOpenHashSet var7 = var24 == 0 ? var22 : var2;
            LongIterator var28 = var26.iterator();

            while (var28.hasNext()) {
               long var30 = var28.nextLong();
               if (!var7.contains(var30)) {
                  int var33 = ChunkPos.m_45592_(var30);
                  int var35 = ChunkPos.m_45602_(var30);

                  for (int[] var16 : flgjsGPOKr) {
                     long var17 = ChunkPos.m_45589_(var33 + var16[0], var35 + var16[1]);
                     if (var2.contains(var17)) {
                        var23.add(var17);
                     }
                  }
               }
            }
         }

         for (LongIterator var25 = var23.iterator(); var25.hasNext(); this.edgeMeshes++) {
            long var27 = var25.nextLong();
            int var29 = ChunkPos.m_45592_(var27);
            int var31 = ChunkPos.m_45602_(var27);
            int var32 = this.realChunks.groundMin(var29, var31);
            int var34 = this.realChunks.top(var29, var31);
            if (var32 == Integer.MIN_VALUE || var34 == Integer.MIN_VALUE) {
               var32 = this.level.m_141937_() + 1;
               var34 = this.level.m_151558_();
            }

            SGVulkanite.remeshing = true;

            try {
               this.minecraft.f_91060_.m_109494_(var29 << 4, var32 - 1 >> 4 << 4, var31 << 4, var29 << 4, var34 - 1 >> 4 << 4, var31 << 4);
            } finally {
               SGVulkanite.remeshing = false;
            }
         }
      }
   }

   public int[] fadeCounts() {
      return new int[]{this.animating.size(), this.handedOver.size(), this.maskLoaded, this.maskDrawn};
   }

   private void mUNoAbdvvC() {
      SGVulkanite.drainShown(this.animating);
      if (!this.animating.isEmpty()) {
         long var1 = Util.m_137550_();
         short var3 = 128;
         boolean var4 = false;
         LongIterator var5 = this.animating.iterator();

         while (var5.hasNext()) {
            long var6 = var5.nextLong();
            byte var8 = this.mUmggUvfCL(var6, var1, this.drawnBefore.contains(var6));
            if (!mhbACslOiy(var8)) {
               var5.remove();
               var4 |= var8 == -1;
            }

            int var9 = ChunkPos.m_45592_(var6) - this.maskOriginX;
            int var10 = ChunkPos.m_45602_(var6) - this.maskOriginZ;
            if (var9 >= 0 && var10 >= 0 && var9 < var3 && var10 < var3) {
               this.mask.put(var10 * var3 + var9, var8);
               this.goneSumsStale = true;
            }
         }

         if (var4) {
            this.maskDirty = true;
            this.tiles.mlOiKOults();
         }

         this.maskWrites++;
      }
   }

   private boolean mykZIxCUwK(int var1, int var2, int var3) {
      int var4 = this.realChunks.groundMin(var1, var2);
      int var5 = this.realChunks.top(var1, var2);
      if (var3 > 1 && var4 != Integer.MIN_VALUE && var5 != Integer.MIN_VALUE && !(this.maskCamY < var4 - 8)) {
         LevelChunk var6 = this.level.m_7726_().m_7587_(var1, var2, ChunkStatus.f_62326_, false);
         if (var6 == null) {
            return true;
         }

         boolean var7 = false;

         for (int var8 = var4 - 1 >> 4; var8 <= var5 - 1 >> 4; var8++) {
            if (!(Math.abs(var8 * 16 + 8 - this.maskCamY) > this.maskReachY + 8.0)) {
               int var9 = this.level.m_151566_(var8);
               if (var9 >= 0 && var9 < var6.m_7103_().length && !var6.m_183278_(var9).m_188008_()) {
                  boolean var10 = flWdGzgYMN
                     ? SodiumChunks.ready(var1, var8, var2)
                     : this.minecraft.f_91060_.m_202430_(new BlockPos(var1 * 16 + 8, var8 * 16 + 8, var2 * 16 + 8));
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

   private boolean mxmiPMkwsv(int var1, int var2) {
      if (fsjJZUoKYl && SGVulkanite.edgeChunk(var1, var2)) {
         return true;
      }

      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      return var3 != Integer.MIN_VALUE && var4 != Integer.MIN_VALUE && (this.maskCamY - var3 > this.maskReachY || var4 - this.maskCamY > this.maskReachY);
   }

   private boolean mfTxXHGcYd(int var1, int var2) {
      int var3 = this.realChunks.groundMin(var1, var2);
      int var4 = this.realChunks.top(var1, var2);
      if (var3 == Integer.MIN_VALUE || var4 == Integer.MIN_VALUE) {
         return false;
      }

      if (fsjJZUoKYl && SGVulkanite.edgeChunk(var1, var2)) {
         return false;
      }

      if (!(this.maskCamY - var3 > this.maskReachY) && !(var4 - this.maskCamY > this.maskReachY)) {
         long var5 = ChunkPos.m_45589_(var1, var2);
         long var7 = Util.m_137550_();
         LevelChunk var9 = this.level.m_7726_().m_7587_(var1, var2, ChunkStatus.f_62326_, false);
         if (var9 == null) {
            return false;
         }

         boolean var10 = false;

         for (int var11 = var4 - 1 >> 4; var11 >= var3 - 1 >> 4; var11--) {
            boolean var12 = flWdGzgYMN
               ? SodiumChunks.ready(var1, var11, var2)
               : this.minecraft.f_91060_.m_202430_(new BlockPos(var1 * 16 + 8, var11 * 16 + 8, var2 * 16 + 8));
            boolean var13 = var12 || !flWdGzgYMN && var10;
            var10 |= var12;
            if (!var13) {
               int var14 = this.level.m_151566_(var11);
               var13 = var14 >= 0 && var14 < var9.m_7103_().length && var9.m_183278_(var14).m_188008_();
            }

            if (!var13) {
               this.readySince.remove(var5);
               return false;
            }
         }

         long var15 = this.readySince.computeIfAbsent(var5, var2x -> var7);
         return var7 - var15 >= 750L;
      } else {
         return false;
      }
   }

   private String mreEPKZVkr() {
      double[] var1 = this.areaBox;
      if (var1 != null && this.config.generatedAreaOnly) {
         return String.format(Locale.ROOT, "generated area %,.0f x %,.0f chunks", (var1[2] - var1[0]) / 16.0, (var1[3] - var1[1]) / 16.0);
      } else {
         return Double.isInfinite(this.radiusShown) ? "radius to the world border" : String.format(Locale.ROOT, "radius %,.0f chunks", this.radiusShown / 16.0);
      }
   }

   public List<String> debugLines() {
      CgTRNVKFMm var1 = this.generator;
      ArrayList var2 = new ArrayList();
      var2.add(
         String.format(
            Locale.ROOT,
            "%s, %s, full detail to %,.0f blocks, quality %.1f px",
            var1 == null ? "starting" : var1.name(),
            this.mreEPKZVkr(),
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
               this.tiles.mawdqMNneQ(),
               this.threads,
               this.renderer.usedBytes() >> 20,
               this.renderer.allocatedBytes() >> 20,
               this.renderer.drawsHalfSize() ? ", half size" : ""
            )
         );
         String var3 = this.renderer.gpuTimes();
         if (var3 != null) {
            var2.add(var3);
         }
      }

      return var2;
   }

   public List<String> statusLines(int var1) {
      CgTRNVKFMm var2 = this.generator;
      long var3 = Math.max(1L, this.builds.get());
      ArrayList var5 = new ArrayList();
      var5.add(
         String.format(
            Locale.ROOT,
            "SGVulkanite | %s generator | %d fps | LOD pass %.2f ms CPU | %s | full block detail to %,.0f blocks",
            var2 == null ? "starting" : var2.name(),
            var1,
            this.frameMillis,
            this.mreEPKZVkr(),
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
         CAZWbsLOMG var7 = this.importJob;
         if (this.realGen != null) {
            var5.add(this.realGen.status());
         }

         if (var7 != null && var7.running()) {
            var5.add("import: " + var7.status());
         }

         var5.add("LOD pass: " + this.tiles.mtNkWuKVpz() + String.format(Locale.ROOT, ", record %.2f ms", this.drawMs));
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
      return this.tiles == null ? "" : this.tiles.mlkJKOxYuP(var1, var2);
   }

   public String cullingPotential() {
      return this.tiles == null ? "" : this.tiles.mhgKksTPqv();
   }

   public void drawPackWater() {
      if (this.renderer != null) {
         this.renderer.drawPackWater();
      }
   }

   public String gpuMemory() {
      return this.renderer == null ? "" : "GPU " + (this.renderer.usedBytes() >> 20) + "/" + (this.renderer.budgetBytes() >> 20) + " MB";
   }

   public String quadBreakdown() {
      return this.tiles == null ? "" : this.tiles.mCazZBEMAi();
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
      return this.tiles == null ? "no tiles" : this.tiles.mxWOUPsXUh();
   }

   public int readyTiles() {
      return this.tiles == null ? 0 : this.tiles.mAnfNtwhTj();
   }

   public String status() {
      CgTRNVKFMm var1 = this.generator;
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
      var2.append(", seam ").append(CrnEoSvxBf.mGrINSWEUX()).append(" sections");
      long var4 = Math.max(1L, this.builds.get());
      var2.append(String.format(", %.1f ms/tile (%.1f generating)", this.buildNanos.get() / 1000000.0 / var4, this.generateNanos.get() / 1000000.0 / var4));
      if (this.tiles != null && this.renderer != null) {
         var2.append(", ")
            .append(this.tiles.status())
            .append(" | ")
            .append(this.tiles.mtNkWuKVpz())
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
         this.realGen.meFrmdBtAS();
      }

      Thread var1 = this.learnWatch;
      if (var1 != null) {
         var1.interrupt();
      }

      CZGPGuGQve.stopAgain();
      Thread var2 = this.fastPathCheck;
      if (var2 != null) {
         var2.interrupt();
      }

      if (this.generator instanceof CtoLeuhcCk var3 && var3.terrain().mbHZrmJmwd() != null) {
         var3.terrain().mbHZrmJmwd().stopLayingOut();
      }

      if (this.generator instanceof CGmSozTlAy var6 && var6.flatStructures() != null) {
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
         this.realGen.meFrmdBtAS();
      }

      Thread var1 = this.fastPathCheck;
      if (var1 != null) {
         var1.interrupt();
      }

      if (this.generator instanceof CtoLeuhcCk var2 && var2.terrain().mbHZrmJmwd() != null) {
         var2.terrain().mbHZrmJmwd().stopLayingOut();
      }

      if (this.generator instanceof CGmSozTlAy var9 && var9.flatStructures() != null) {
         var9.flatStructures().stopLayingOut();
      }

      if (this.realStructures != null) {
         this.realStructures.stop();
      }

      CAZWbsLOMG var10 = this.importJob;
      if (var10 != null) {
         var10.cancel();
      }

      if (this.minecraft.f_91074_ != null) {
         int var12 = this.minecraft.f_91074_.m_146902_().f_45578_;
         int var4 = this.minecraft.f_91074_.m_146902_().f_45579_;
         int var5 = this.minecraft.f_91066_.m_193772_() + 2;

         for (int var6 = var12 - var5; var6 <= var12 + var5; var6++) {
            for (int var7 = var4 - var5; var7 <= var4 + var5; var7++) {
               LevelChunk var8 = this.level.m_7726_().m_62227_(var6, var7, false);
               if (var8 != null && this.mtenrXxvlU(var8)) {
                  this.realChunks.capture(var8);
               }
            }
         }
      }

      ObjectIterator var13 = this.touchedChunks.values().iterator();

      while (var13.hasNext()) {
         LevelChunk var16 = (LevelChunk)var13.next();
         if (this.mtenrXxvlU(var16)) {
            this.realChunks.capture(var16);
         }
      }

      this.mRbYIKQcGp();
      this.beams.save();
      this.touchedChunks.clear();
      this.touched.clear();
      if (this.serverBuilds != null) {
         this.serverBuilds.close();
      }

      this.realChunks.close();
      this.mTgqFBRAhH();
      this.closed = true;
      if (this.workers instanceof ThreadPoolExecutor var14) {
         var14.getQueue().clear();
      }

      this.workers.shutdown();
      if (this.tiles != null) {
         this.tiles.mlAPiQCXMT();
      }

      CVkqqqEKti var15 = this.tileCache;
      if (var15 != null) {
         CompletableFuture.runAsync(() -> {
            var15.save();
            var15.close();
         });
      }

      for (CVkqqqEKti var21 : this.retiredCaches) {
         CompletableFuture.runAsync(() -> {
            var21.save();
            var21.close();
         });
      }

      for (CReNmVTXmt.View var24 : this.views) {
         if (var24 != null) {
            this.mgGfTlhEZO(var24);
         }
      }

      MemoryUtil.memFree(this.mask);
      if (this.renderer != null && !this.side) {
         CPvxafAVlw.mMzjYIHQUY(this.renderer::close);
         this.renderer = null;
      }

      CgTRNVKFMm var20 = this.generator;
      if (var20 != null) {
         var20.close();
      }
   }

   static {
      if (CuMYLDNvvn.ON) {
         CuMYLDNvvn.install();
      }

      fTcHNZkdWx = !"false".equals(System.getProperty("sgvulkanite.tilecache"));
      fYnKElWZWK = System.getProperty("sgvulkanite.autopos");
      fAuWYXFeVP = System.getProperty("sgvulkanite.autoturn");
      fJwlxydvXh = Integer.getInteger("sgvulkanite.autoquit", 0);
      fXGoTtbduZ = System.getProperty("sgvulkanite.autofly");
      flLRSSYVkk = Double.parseDouble(System.getProperty("sgvulkanite.autofov", "0"));
      AUTO_SHOT = System.getProperty("sgvulkanite.autoshot") == null
         ? null
         : Arrays.stream(System.getProperty("sgvulkanite.autoshot").split(",")).mapToDouble(Double::parseDouble).toArray();
      fvELlmHXKV = System.getProperty("sgvulkanite.autoperf");
      foStGmigBQ = System.getProperty("sgvulkanite.modelfarpx") != null || System.getProperty("sgvulkanite.drawgeometry") != null;
      frCVzoqSnB = !"false".equals(System.getProperty("sgvulkanite.farshift"));
      LOD_RESOLUTION = System.getProperty("sgvulkanite.lodresolution") == null
         ? null
         : SGVulkaniteConfig.LodResolution.valueOf(System.getProperty("sgvulkanite.lodresolution").toUpperCase(Locale.ROOT));
      fRAbMoFbwo = Long.getLong("sgvulkanite.startgap", 1000L);
      foMtqrnswj = ConcurrentHashMap.newKeySet();
      fIvzEgprjP = Boolean.getBoolean("sgvulkanite.nofastcheck");
      fmGhkhtqms = Integer.getInteger("sgvulkanite.apumovingworkers", 1);
      fpGIlAyMXK = Boolean.getBoolean("sgvulkanite.realfineonly");
      fObyXjPtxe = !"false".equals(System.getProperty("sgvulkanite.holdloaded"));
      fxHTCPuIYE = new WeakReference<>(null);
      faUYNpPrkz = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("mac");
      fUcKTZjtZg = Long.getLong("sgvulkanite.flawlessmillis", 60000L) * 1000000L;
      PORTAL_VIEWS = !"false".equals(System.getProperty("sgvulkanite.portalviews"));
      viewTrace = "";
      flWdGzgYMN = CompatMixins.on("sodium", "sodium");
      fsjJZUoKYl = flWdGzgYMN || CompatMixins.on("vulkanmod", "vulkanmod");
      drawing = true;
      fcgEiWvuAs = Long.getLong("sgvulkanite.lodfadelag", 0L);
      flgjsGPOKr = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      fciGfmpNie = !"false".equals(System.getProperty("sgvulkanite.edgemesh"));
   }

   public interface NOpuvMrJnX {
      void check(CwXxShgCBY var1, boolean var2, CwXxShgCBY var3, CuLRvsfgOl.NHvQWglPCk var4, CtsZTmlPsa var5, boolean var6, float var7);
   }

   public interface NXReetKSVx {
      CAZWbsLOMG start(CEwgbRNJzB.NwAIvSHepR var1) throws IOException;
   }

   private static final class View {
      CwjcJoXDeI ftkEjUHEbR;
      CutaKGufcl tiles;
      long fWXeWjCsKN;
   }
}
