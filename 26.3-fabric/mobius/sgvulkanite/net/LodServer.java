package mobius.sgvulkanite.net;

import com.sun.management.GarbageCollectionNotificationInfo;
import io.netty.channel.Channel;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryManagerMXBean;
import java.lang.management.MemoryUsage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.management.NotificationEmitter;
import javax.management.openmbean.CompositeData;
import mobius.seedgen.core.HeapGate;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CGFHpkBWJI;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CoAFRdkcPM;
import mobius.seedgen.p3e22e553.CvbgvSSBvy;
import mobius.seedgen.p3e22e553.CSguGGThgt.NRdwrsPYnI;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.p9defe60e.CIGlGPfdHG;
import mobius.sgvulkanite.p9defe60e.CgdDNJEjLW;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.pc9507663.BlockIds;
import mobius.sgvulkanite.pd4f252d9.CqbaioZOlu;
import mobius.sgvulkanite.pf1225590.CbZqYuqlcK;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class LodServer {
   private static final int QUEUE = 512;
   private static final long KEPT_BYTES = 100663296L;
   private static final int FAKE_PLAYERS = Integer.getInteger("sgvulkanite.fakeplayers", 0);
   private static final long WAITING_BYTES = 67108864L;
   private static final boolean KEEP_WAITING = !"false".equals(System.getProperty("sgvulkanite.keepwaiting"));
   private static final long WAITING_NANOS = 60000000000L;
   private static final Map<ResourceKey<Level>, LinkedHashMap<Long, LodServer.Waiting>> WAITING = new ConcurrentHashMap<>();
   private static final AtomicLong WAITING_COMPLETED = new AtomicLong();
   private static final AtomicLong WAITING_AGAIN = new AtomicLong();
   private static final Map<UUID, LodServer.Player> PLAYERS = new ConcurrentHashMap<>();
   private static boolean fakesMade;
   private static final ConcurrentLinkedQueue<LodServer.Laid> LAID = new ConcurrentLinkedQueue<>();
   private static final Map<ResourceKey<Level>, LodServer.Terrain> TERRAINS = new ConcurrentHashMap<>();
   private static final CGFHpkBWJI SETTINGS = new CGFHpkBWJI(true, true, true, true);
   private static final ThreadLocal<LodStream.Writer> WRITERS = ThreadLocal.withInitial(LodStream.Writer::new);
   private static volatile @Nullable ExecutorService workers;
   private static volatile int threads;
   private static final AtomicInteger RUNNING = new AtomicInteger();
   private static volatile boolean busy;
   private static volatile int allowed;
   private static volatile @Nullable MinecraftServer current;
   private static final AtomicLong BUILT = new AtomicLong();
   private static final AtomicLong SENT_BYTES = new AtomicLong();
   private static final AtomicLong FROM_DISK = new AtomicLong();
   private static final AtomicLong QUEUE_NANOS = new AtomicLong();
   private static final AtomicLong BUILD_NANOS = new AtomicLong();
   private static final AtomicLong OUTBOX_NANOS = new AtomicLong();
   private static final AtomicLong TAKEN = new AtomicLong();
   private static final AtomicLong SENT = new AtomicLong();
   private static final AtomicLong BUDGET_STOPS = new AtomicLong();
   private static final AtomicLong AHEAD = new AtomicLong();
   private static final AtomicLong AHEAD_NANOS = new AtomicLong();
   private static final int LOG_TICKS = Integer.getInteger("sgvulkanite.streamlog", 600);
   private static volatile Multiplayer.ServerConfig config = new Multiplayer.ServerConfig();
   private static int roundRobin;
   private static long loggedBuilt;
   private static long loggedSent;
   private static int ticks;
   private static volatile boolean prepared;
   private static final boolean LINUX = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("linux");
   private static volatile boolean toldNice;
   private static boolean heapWasTight;
   private static final long MAX_HEAP = Runtime.getRuntime().maxMemory();
   private static volatile long liveAfterGc;
   private static final int CEILING_PER_TICK = 524288;
   private static int aheadTurn;
   private static final long AHEAD_TICK_NANOS = 15000000L;
   private static volatile boolean aheadRoom;
   private static final BlockIds STATE_IDS;
   private static final ThreadLocal<CmsamUmyQE> BUFFERS;
   private static volatile @Nullable String terrainStamp;

   private static long[] around(double var0, double var2, int var4) {
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 <= 6; var6++) {
         int var7 = CuwVFBfMMU.widthBlocks(var6);
         int var8 = Math.floorDiv((int)var0, var7);
         int var9 = Math.floorDiv((int)var2, var7);

         for (int var10 = -var4; var10 <= var4; var10++) {
            for (int var11 = -var4; var11 <= var4; var11++) {
               if (var10 * var10 + var11 * var11 <= var4 * var4) {
                  var5.add(new long[]{CuwVFBfMMU.mFoFIpMatv(var6, var8 + var10, var9 + var11), (long)(var10 * var10 + var11 * var11) * var7});
               }
            }
         }
      }

      var5.sort(Comparator.comparingLong(var0x -> var0x[1]));
      return var5.stream().mapToLong(var0x -> var0x[0]).toArray();
   }

   static void send(ServerPlayer var0, CustomPacketPayload var1, int var2) {
      LodServer.Player var3 = entry(var0, null);
      if (var3 != null) {
         var3.outbox.add(new LodServer.Outgoing(var1, var2));
      }
   }

   private static LodServer.@Nullable Player entry(ServerPlayer var0, @Nullable Runnable var1) {
      return var0.hasDisconnected() ? null : PLAYERS.compute(var0.getUUID(), (var2, var3) -> {
         if (var3 == null || var3.player != var0 && var3.fake == null) {
            if (var1 != null) {
               var1.run();
            }

            return new LodServer.Player(var0);
         } else {
            return (LodServer.Player)var3;
         }
      });
   }

   private static LinkedHashMap<Long, LodServer.Waiting> waitingIn(ResourceKey<Level> var0) {
      return WAITING.computeIfAbsent(var0, var0x -> new LinkedHashMap<Long, LodServer.Waiting>() {
         private long bytes;

         public LodServer.Waiting put(Long var1, LodServer.Waiting var2) {
            LodServer.Waiting var3 = super.put(var1, var2);
            this.bytes = this.bytes + (var2.data.length - (var3 == null ? 0 : var3.data.length));
            Iterator var4 = this.entrySet().iterator();

            while (this.bytes > 67108864L && var4.hasNext()) {
               this.bytes = this.bytes - ((LodServer.Waiting)((Entry)var4.next()).getValue()).data.length;
               var4.remove();
            }

            return var3;
         }

         public LodServer.Waiting remove(Object var1) {
            LodServer.Waiting var2 = (LodServer.Waiting)super.remove(var1);
            this.bytes = this.bytes - (var2 == null ? 0L : var2.data.length);
            return var2;
         }
      });
   }

   private LodServer() {
   }

   static void init(Multiplayer.ServerConfig var0) {
      config = var0;
      Events.SERVER_STARTED.add(var0x -> {
         if (!Multiplayer.hidden(var0x)) {
            HeightCheck.maybeRun(var0x);
         }

         prepared = false;
         prepare(var0x);
      });
      Net.onServer(LodStream.TileAsk.TYPE, (var0x, var1) -> asked(var1, var0x.keys()));
      Net.onServer(LodStream.MadeHere.TYPE, (var0x, var1) -> {
         LodServer.Player var2 = PLAYERS.remove(var1.getUUID());
         if (var2 != null && !var2.outbox.isEmpty()) {
            LodServer.Player var3 = entry(var1, null);
            if (var3 != null) {
               var3.outbox.addAll(var2.outbox);
            }
         }

         Multiplayer.LOGGER.info("SGVK D0251 {}", var1.getGameProfile().name());
      });
      Events.PLAYER_LEAVE.add(var0x -> {
         PLAYERS.remove(var0x.getUUID());
         PLAYERS.values().removeIf(var1 -> var1.player == var0x);
      });
      Events.SERVER_TICK_END.add(LodServer::tick);
      Events.SERVER_STOPPING.add(var0x -> {
         if (!Multiplayer.hidden(var0x)) {
            stop();
         }
      });
   }

   private static void prepare(MinecraftServer var0) {
      if (!prepared && (var0.isDedicatedServer() || var0.isPublished())) {
         prepared = true;
         if (config.streamLods && !Multiplayer.hidden(var0)) {
            ServerLevel var1 = var0.overworld();
            pool().execute(() -> TERRAINS.computeIfAbsent(var1.dimension(), var1x -> setUp(var1)));
            pool().execute(() -> {
               if (var0.isDedicatedServer()) {
                  for (ServerLevel var3 : var0.getAllLevels()) {
                     if (var3 != var1 && var3.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator) {
                        try {
                           CbZqYuqlcK.checkNow(var3);
                        } catch (RuntimeException | LinkageError var5) {
                           Multiplayer.LOGGER.warn("SGVK D0250 {}", var3.dimension().identifier(), var5);
                        }
                     }
                  }
               }
            });
         }
      }
   }

   private static void stop() {
      ExecutorService var0 = workers;
      workers = null;
      if (var0 != null) {
         var0.shutdown();

         for (LodServer.Player var2 : PLAYERS.values()) {
            synchronized (var2) {
               var2.queue.clear();
               var2.queued.clear();
            }
         }

         try {
            var0.awaitTermination(5L, TimeUnit.SECONDS);
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
         }
      }

      PLAYERS.clear();
      fakesMade = false;
      LAID.clear();

      for (LodServer.Terrain var8 : TERRAINS.values()) {
         if (var8.disk != null) {
            var8.disk.close();
         }
      }

      TERRAINS.clear();
      terrainStamp = null;
      prepared = false;
   }

   private static ExecutorService pool() {
      ExecutorService var0 = workers;
      if (var0 == null) {
         synchronized (LodServer.class) {
            var0 = workers;
            if (var0 == null) {
               long var2 = Math.max(1L, Runtime.getRuntime().maxMemory() / 335544320L);
               threads = config.streamThreads > 0 ? config.streamThreads : (int)Math.max(1L, Math.min(Runtime.getRuntime().availableProcessors() - 1, var2));
               AtomicInteger var4 = new AtomicInteger();
               ThreadPoolExecutor var5 = new ThreadPoolExecutor(threads, threads, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), var1 -> {
                  Thread var2x = new Thread(() -> {
                     niceOnLinux();
                     var1.run();
                  }, "SGVulkanite server tiles #" + var4.incrementAndGet());
                  var2x.setDaemon(true);
                  var2x.setPriority(1);
                  return var2x;
               });
               var5.allowCoreThreadTimeOut(true);
               var0 = var5;
               workers = var0;
               Multiplayer.LOGGER
                  .info(
                     "SGVK D0237 {} {} {} {}",
                     new Object[]{
                        threads,
                        Runtime.getRuntime().availableProcessors(),
                        MAX_HEAP >> 20,
                        String.join(" + ", ManagementFactory.getGarbageCollectorMXBeans().stream().map(MemoryManagerMXBean::getName).toList())
                     }
                  );
            }
         }
      }

      return var0;
   }

   private static void asked(ServerPlayer var0, long[] var1) {
      if (config.streamLods) {
         LodServer.Player var2 = entry(var0, () -> Multiplayer.LOGGER.info("SGVK D0249 {}", var0.getGameProfile().name()));
         if (var2 != null) {
            var2.streams = true;
            ask(var2, var1);
         }
      }
   }

   private static void ask(LodServer.Player var0, long[] var1) {
      ServerPlayer var2 = var0.player;
      synchronized (var0) {
         ResourceKey var4 = var2.level().dimension();
         if (!var4.equals(var0.dimension)) {
            var0.queue.clear();
            var0.queued.clear();
            var0.dimension = var4;
         }

         double var5 = var0.x();
         double var7 = var0.z();

         for (long var12 : var1) {
            int var14 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var12));
            var0.reach = Math.max(
               var0.reach, Math.hypot(CuwVFBfMMU.mawNzrERSG(var12) + var14 / 2.0 - var5, CuwVFBfMMU.mOVzPgZQHi(var12) + var14 / 2.0 - var7) + var14
            );
            if (var0.queued.remove(var12)) {
               var0.queue.remove(var12);
            }

            var0.queue.addFirst(var12);
            var0.askedAt.putIfAbsent(var12, System.nanoTime());
            var0.queued.add(var12);
         }

         while (var0.queue.size() > 512) {
            var0.queued.remove(var0.queue.removeLast());
         }
      }
   }

   private static void tick(MinecraftServer var0) {
      if (!prepared && (ticks & 63) == 0) {
         prepare(var0);
      }

      if (++ticks % LOG_TICKS == 0 && (BUILT.get() != loggedBuilt || SENT.get() != loggedSent)) {
         loggedSent = SENT.get();
         loggedBuilt = BUILT.get();
         Multiplayer.LOGGER.info("SGVK D0238 {}", status());

         for (LodServer.Terrain var2 : TERRAINS.values()) {
            if (var2.disk != null) {
               var2.disk.save();
            }
         }
      }

      if (!PLAYERS.isEmpty()) {
         ExecutorService var16 = pool();
         if (FAKE_PLAYERS > 0) {
            fakes();
         }

         LodServer.Player[] var17 = PLAYERS.values().toArray(new LodServer.Player[0]);
         boolean var3 = heapTight();
         if (var3 && !heapWasTight) {
            Multiplayer.LOGGER.warn("SGVulkanite: The server's heap is nearly full, LOD tiles wait. Give the server more memory for faster LODs.");

            for (LodServer.Terrain var5 : TERRAINS.values()) {
               var5.kept.clear();
               var5.keptBytes.set(0L);
            }
         }

         heapWasTight = var3;
         long var18 = var0.getAverageTickTimeNanos();
         busy = var3 || var18 > 40000000L;
         aheadRoom = !var3 && var18 < 15000000L;
         allowed = busy ? 0 : (var18 > 25000000L ? Math.max(1, threads / 2) : threads);
         current = var0;

         while (!busy && RUNNING.get() < allowed && (hasWork(var17) || config.buildAhead && aheadRoom && RUNNING.get() < aheadThreads() && aheadLeft(var17))) {
            RUNNING.incrementAndGet();
            var16.execute(LodServer::work);
         }

         for (LodServer.Laid var6 = LAID.poll(); var6 != null; var6 = LAID.poll()) {
            for (LodServer.Player var10 : var17) {
               if (var10.fake == null && var10.dimension.equals(var6.dimension) && near(var10, var6.box) && Net.canSend(var10.player, LodStream.Laid.TYPE)) {
                  Net.send(var10.player, var6.box);
               }
            }
         }

         int var19 = config.kilobytesPerSecondPerPlayer > 0 ? config.kilobytesPerSecondPerPlayer * 1024 / 20 : 524288;
         long var20 = config.kilobytesPerSecondTotal > 0 ? config.kilobytesPerSecondTotal * 1024L / 20L : Long.MAX_VALUE;

         label133:
         for (LodServer.Player var12 : var17) {
            int var13 = var19;
            Channel var14 = var12.fake == null ? channelOf(var12.player) : null;
            if (var12.outbox.isEmpty() || var20 > 0L && (var14 == null || var14.isWritable())) {
               while (true) {
                  LodServer.Outgoing var15;
                  while (true) {
                     if (var13 <= 0 || var20 <= 0L || var14 != null && !var14.isWritable() || (var15 = var12.outbox.poll()) == null) {
                        continue label133;
                     }

                     OUTBOX_NANOS.addAndGet(System.nanoTime() - var15.made);
                     SENT.incrementAndGet();
                     if (var12.fake != null) {
                        var12.fake.got++;
                        break;
                     }

                     if (Net.canSend(var12.player, var15.payload.type())) {
                        Net.send(var12.player, var15.payload);
                        break;
                     }
                  }

                  var13 -= var15.bytes;
                  var20 -= var15.bytes;
                  SENT_BYTES.addAndGet(var15.bytes);
               }
            } else {
               BUDGET_STOPS.incrementAndGet();
            }
         }
      }
   }

   private static void fakes() {
      if (!fakesMade) {
         LodServer.Player var0 = PLAYERS.values().stream().filter(var0x -> var0x.fake == null).findFirst().orElse(null);
         if (var0 == null) {
            return;
         }

         fakesMade = true;

         for (int var1 = 1; var1 <= FAKE_PLAYERS; var1++) {
            LodServer.Fake var2 = new LodServer.Fake(var1, var0.player.getX() + 4000.0 * var1, var0.player.getZ());
            PLAYERS.put(new UUID(1397184075L, var1), new LodServer.Player(var0.player, var2));
         }

         Multiplayer.LOGGER.info("SGVK D0239 {}", FAKE_PLAYERS);
      }

      for (LodServer.Player var9 : PLAYERS.values()) {
         LodServer.Fake var10 = var9.fake;
         if (var10 != null) {
            int var3;
            synchronized (var9) {
               var3 = var9.queue.size();
            }

            if (var3 < 128 && var10.next < var10.keys.length) {
               int var4 = Math.min(128, var10.keys.length - var10.next);
               long[] var5 = new long[var4];

               for (int var6 = 0; var6 < var4; var6++) {
                  var5[var4 - 1 - var6] = var10.keys[var10.next + var6];
               }

               var10.next += var4;
               ask(var9, var5);
            }

            if (!var10.done && var10.got >= var10.keys.length) {
               var10.done = true;
               Multiplayer.LOGGER.info("SGVK D0240 {} {} {}", new Object[]{var10.number, var10.keys.length, (System.nanoTime() - var10.started) / 1000000000L});
            }
         }
      }
   }

   private static boolean near(LodServer.Player var0, LodStream.Laid var1) {
      double var2 = var0.reach;
      double var4 = Math.max(0.0, Math.max(var1.minX() - var0.x(), var0.x() - var1.maxX()));
      double var6 = Math.max(0.0, Math.max(var1.minZ() - var0.z(), var0.z() - var1.maxZ()));
      return var4 * var4 + var6 * var6 <= var2 * var2;
   }

   private static void niceOnLinux() {
      if (LINUX) {
         try {
            String var0 = Files.readSymbolicLink(Path.of("/proc/thread-self")).getFileName().toString();
            Process var1 = new ProcessBuilder("renice", "-n", "10", "-p", var0).redirectErrorStream(true).redirectOutput(Redirect.DISCARD).start();
            boolean var2 = var1.waitFor(5L, TimeUnit.SECONDS) && var1.exitValue() == 0;
            if (!toldNice) {
               toldNice = true;
               Multiplayer.LOGGER
                  .info(
                     var2
                        ? "SGVulkanite: LOD tile threads run at a lower priority (nice 10)"
                        : "SGVulkanite: Could not lower the priority of the LOD tile threads (renice failed)"
                  );
            }
         } catch (IOException | RuntimeException var3) {
            if (!toldNice) {
               toldNice = true;
               Multiplayer.LOGGER.info("SGVK D0241 {}", var3.toString());
            }
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private static boolean heapTight() {
      long var0 = liveAfterGc;
      return heapWasTight ? var0 > MAX_HEAP / 100L * 70L : var0 > MAX_HEAP / 100L * 80L;
   }

   private static @Nullable Channel channelOf(ServerPlayer var0) {
      try {
         return var0.connection == null ? null : var0.connection.connection.channel;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private static boolean hasWork(LodServer.Player[] var0) {
      for (LodServer.Player var4 : var0) {
         synchronized (var4) {
            if (!var4.queue.isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   private static synchronized long @Nullable [] next() {
      LodServer.Player[] var0 = PLAYERS.values().toArray(new LodServer.Player[0]);

      for (int var1 = 0; var1 < var0.length; var1++) {
         LodServer.Player var2 = var0[(roundRobin + var1) % var0.length];
         synchronized (var2) {
            if (!var2.queue.isEmpty()) {
               roundRobin = (roundRobin + var1 + 1) % Math.max(1, var0.length);
               long var4 = var2.queue.removeFirst();
               var2.queued.remove(var4);
               return new long[]{var4, var1, var2.player.getUUID().getMostSignificantBits(), var2.player.getUUID().getLeastSignificantBits()};
            }
         }
      }

      return null;
   }

   private static void work() {
      try {
         while (!busy && RUNNING.get() <= allowed) {
            long[] var0 = next();
            MinecraftServer var1 = current;
            if (var1 == null) {
               return;
            }

            if (var0 != null) {
               LodServer.Player var2 = PLAYERS.get(new UUID(var0[2], var0[3]));
               ServerLevel var3 = var2 == null ? null : var1.getLevel(var2.dimension);
               if (var3 != null) {
                  try {
                     long var4 = System.nanoTime();
                     Long var6 = var2.askedAt.remove(var0[0]);
                     if (var6 != null) {
                        QUEUE_NANOS.addAndGet(var4 - var6);
                     }

                     LodStream.TileData var7 = build(var3, var2, var0[0]);
                     BUILD_NANOS.addAndGet(System.nanoTime() - var4);
                     TAKEN.incrementAndGet();
                     if (var7 != null) {
                        var2.outbox.add(new LodServer.Outgoing(var7, var7.data().length + 16));
                     }
                  } catch (RuntimeException | LinkageError | StackOverflowError var11) {
                     Multiplayer.LOGGER.warn("SGVK D0242 {}", var2.name(), var11);
                  }
               }
            } else {
               if (config.buildAhead && aheadRoom && RUNNING.get() <= aheadThreads() && ahead(var1)) {
                  return;
               }

               return;
            }
         }
      } finally {
         RUNNING.decrementAndGet();
      }
   }

   private static int aheadThreads() {
      return Math.max(1, threads / 2);
   }

   private static boolean aheadLeft(LodServer.Player[] var0) {
      for (LodServer.Player var4 : var0) {
         if (var4.fake == null && var4.streams) {
            long[] var5 = var4.ahead;
            if (var5 == null
               || var4.aheadAt < var5.length
               || !var4.dimension.equals(var4.aheadDimension)
               || Math.abs(var4.player.getX() - var4.aheadX) > 256.0
               || Math.abs(var4.player.getZ() - var4.aheadZ) > 256.0) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean ahead(MinecraftServer var0) {
      LodServer.Player[] var1 = PLAYERS.values().stream().filter(var0x -> var0x.fake == null && var0x.streams).toArray(LodServer.Player[]::new);

      for (int var2 = 0; var2 < var1.length; var2++) {
         LodServer.Player var3 = var1[Math.floorMod(aheadTurn++, var1.length)];
         long var4;
         ServerLevel var6;
         synchronized (var3) {
            double var8 = var3.player.getX();
            double var10 = var3.player.getZ();
            if (var3.ahead == null
               || !var3.dimension.equals(var3.aheadDimension)
               || Math.abs(var8 - var3.aheadX) > 256.0
               || Math.abs(var10 - var3.aheadZ) > 256.0) {
               var3.ahead = around(var8, var10, 10);
               var3.aheadAt = 0;
               var3.aheadX = var8;
               var3.aheadZ = var10;
               var3.aheadDimension = var3.dimension;
            }

            var6 = var0.getLevel(var3.dimension);
            LodServer.Terrain var12 = TERRAINS.get(var3.dimension);
            var4 = Long.MIN_VALUE;

            while (var6 != null && var3.aheadAt < var3.ahead.length) {
               long var13 = var3.ahead[var3.aheadAt++];
               if (var12 == null || !var12.kept.containsKey(var13) && (var12.disk == null || !var12.disk.has(var13))) {
                  var4 = var13;
                  break;
               }
            }
         }

         if (var4 != Long.MIN_VALUE && var6 != null) {
            try {
               long var7 = System.nanoTime();
               build(var6, var3, var4);
               AHEAD.incrementAndGet();
               AHEAD_NANOS.addAndGet(System.nanoTime() - var7);
            } catch (RuntimeException | LinkageError | StackOverflowError var16) {
               Multiplayer.LOGGER.warn("SGVulkanite: Building a LOD tile ahead failed", var16);
            }

            return true;
         }
      }

      return false;
   }

   private static LodStream.@Nullable TileData build(ServerLevel var0, LodServer.Player var1, long var2) {
      int var4 = CuwVFBfMMU.miQpAOWzgo(var2);
      int var5 = CuwVFBfMMU.widthBlocks(var4);
      int var6 = 1 << var4;
      int var7 = CuwVFBfMMU.mawNzrERSG(var2);
      int var8 = CuwVFBfMMU.mOVzPgZQHi(var2);
      double var9 = var7 + var5 / 2.0 - var1.x();
      double var11 = var8 + var5 / 2.0 - var1.z();
      if (var9 * var9 + var11 * var11 > var1.reach * var1.reach * 1.5) {
         return null;
      }

      WorldBorder var13 = var0.getWorldBorder();
      if (!(var7 >= var13.getMaxX()) && !(var8 >= var13.getMaxZ()) && !(var7 + var5 <= var13.getMinX()) && !(var8 + var5 <= var13.getMinZ())) {
         LodServer.Terrain var14 = TERRAINS.computeIfAbsent(var0.dimension(), var1x -> setUp(var0));
         if (var14.terrain == null && var14.custom != null) {
            return custom(var0, var14, var2);
         }

         if (var14.terrain == null) {
            if (var1.fake == null && var1.toldNotDrawn.add(var0.dimension()) && Net.canSend(var1.player, LodStream.NotDrawn.TYPE)) {
               send(var1.player, new LodStream.NotDrawn(var0.dimension().identifier().toString(), var14.notDrawn == null ? "" : var14.notDrawn), 256);
            }

            return new LodStream.TileData(var2, true, new byte[0]);
         } else {
            byte[] var15 = var14.kept.get(var2);
            if (var15 != null) {
               return new LodStream.TileData(var2, true, var15);
            }

            if (var14.disk != null) {
               var15 = var14.disk.read(var2);
               if (var15 != null) {
                  FROM_DISK.incrementAndGet();
                  keep(var14, var2, var15);
                  return new LodStream.TileData(var2, true, var15);
               }
            }

            NRdwrsPYnI var16 = var14.terrain.mtlQTWbJjW();
            LinkedHashMap var17 = waitingIn(var0.dimension());
            LodServer.Waiting var18;
            synchronized (var17) {
               var18 = (LodServer.Waiting)var17.get(var2);
            }

            if (var18 != null && var16 != null && KEEP_WAITING) {
               if (var16.reach(var18.places, var7, var8, var5)) {
                  synchronized (var17) {
                     var17.remove(var2);
                  }
               } else {
                  if (var16.laidOut(var18.places)) {
                     synchronized (var17) {
                        var17.remove(var2);
                     }

                     WAITING_COMPLETED.incrementAndGet();
                     keep(var14, var2, var18.data);
                     if (var14.disk != null) {
                        var14.disk.write(var2, var18.data);
                     }

                     return new LodStream.TileData(var2, true, var18.data);
                  }

                  if (System.nanoTime() - var18.since < 60000000000L) {
                     WAITING_AGAIN.incrementAndGet();
                     return new LodStream.TileData(var2, false, var18.data);
                  }

                  synchronized (var17) {
                     var17.remove(var2);
                  }
               }
            }

            HeapGate.await();
            LodStream.Writer var19 = WRITERS.get();
            var19.begin(var7, var8, var6);
            if (var4 == 0) {
               var14.terrain.mkHnOedBpa((int)Math.floor(var1.x()), (int)Math.floor(var1.z()));
            }

            NRdwrsPYnI.takeMissed();
            boolean var20 = CoAFRdkcPM.mJOjCaeOao();
            if (var20) {
               CoAFRdkcPM.mzzbucBZoB();
            }

            boolean var21 = var14.terrain.mdPoipZKCl(var7, var8, var5, var6, SETTINGS, var19);
            boolean var22 = var20 && CoAFRdkcPM.mmhvxoLmLg() != null;
            var19.edgeTopsKnown = var21 && var14.terrain.mNNgEYoPwG(var7, var8, var6, var19.edgeTops);
            long[] var23 = NRdwrsPYnI.missedPlaces();
            boolean var24 = var21 & !NRdwrsPYnI.takeMissed() & !var22;
            byte[] var25 = var19.finish();
            if (KEEP_WAITING && var21 && !var24 && var23.length > 0 && var16 != null && var25.length < 1048576) {
               synchronized (var17) {
                  var17.put(var2, new LodServer.Waiting(var25, var23, System.nanoTime()));
               }
            }

            BUILT.incrementAndGet();
            if (var24 && var25.length < 1048576) {
               keep(var14, var2, var25);
               if (var14.disk != null) {
                  var14.disk.write(var2, var25);
               }
            }

            return var25.length < 1048576 ? new LodStream.TileData(var2, var24, var25) : new LodStream.TileData(var2, true, new byte[0]);
         }
      } else {
         return new LodStream.TileData(var2, true, new byte[0]);
      }
   }

   private static void keep(LodServer.Terrain var0, long var1, byte[] var3) {
      if (var0.keptBytes.addAndGet(var3.length) > 100663296L) {
         var0.kept.clear();
         var0.keptBytes.set(var3.length);
      }

      var0.kept.put(var1, var3);
   }

   private static LodServer.Terrain setUp(ServerLevel var0) {
      long var1 = System.nanoTime();
      CJxzxtYSLq var3 = null;

      try {
         var3 = CJxzxtYSLq.mArWeNFKEu(var0);
         if (var3 != null) {
            Identifier var4 = var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var5
               ? var5.generatorSettings().unwrapKey().<Identifier>map(ResourceKey::identifier).orElse(null)
               : null;
            CqbaioZOlu.apply(
               var0.registryAccess(),
               var4 != null && !"minecraft".equals(var4.getNamespace()) && Level.OVERWORLD.equals(var0.dimension())
                  ? "-gen_" + var4.toString().replace(':', '_').replace('/', '_')
                  : ""
            );
            CvbgvSSBvy.readUnchecked(CIGlGPfdHG.is(var0));
            if (var3.mtlQTWbJjW() != null) {
               Path var13 = var0.getServer().getWorldPath(LevelResource.ROOT).resolve("sgvulkanite").resolve("structures");
               Files.createDirectories(var13);
               ResourceKey var15 = var0.dimension();
               var3.mtlQTWbJjW()
                  .layOutInBackground(
                     var3::sampler,
                     var1x -> LAID.add(new LodServer.Laid(var15, new LodStream.Laid(var1x[0], var1x[1], var1x[2], var1x[3]))),
                     var13.resolve(worldKey(var0) + "-2.jsonl.gz")
                  );
            }
         }
      } catch (Exception | LinkageError | StackOverflowError var10) {
         Multiplayer.LOGGER.warn("SGVK D0243 {}", var0.dimension().identifier(), var10);
         var3 = null;
      }

      Multiplayer.LOGGER
         .info(
            "SGVK D0244 {} {} {}",
            new Object[]{var0.dimension().identifier(), var3 == null ? "not available" : "from seedgen", (System.nanoTime() - var1) / 1000000L}
         );
      ServerTileDisk var12 = var3 == null
         ? null
         : ServerTileDisk.open(
            var0.getServer().getWorldPath(LevelResource.ROOT).resolve("sgvulkanite").resolve("tiles"),
            worldKey(var0) + "|" + terrainStamp(var0.getServer()),
            Math.max(0, config.tileCacheMegabytes) * 1048576L
         );
      String var14 = null;
      String var16 = var3 == null ? null : (var0.getServer().isDedicatedServer() ? CbZqYuqlcK.checkNow(var0) : CbZqYuqlcK.reason(var0));
      if (var3 != null && var16 != null) {
         Multiplayer.LOGGER.info("SGVK D0245 {} {}", var0.dimension().identifier(), var16);
         return new LodServer.Terrain(null, new ConcurrentHashMap<>(), new AtomicLong(), null, var16, null, null);
      }

      CnGVsaJpEC var7 = null;
      if (var3 == null) {
         try {
            var7 = CnGVsaJpEC.tryCreate(var0);
         } catch (RuntimeException | LinkageError | StackOverflowError var9) {
            Multiplayer.LOGGER.warn("SGVK D0246 {}", var0.dimension().identifier(), var9);
         }
      }

      if (var7 != null) {
         Multiplayer.LOGGER.info("SGVK D0247 {}", var0.dimension().identifier());
         return new LodServer.Terrain(null, new ConcurrentHashMap<>(), new AtomicLong(), null, null, var7, new CvxQqsAFwj());
      }

      if (var3 == null) {
         String var8 = WorldgenCompat.standDownReason(var0.dimension());
         var14 = var8 != null
            ? var8.replaceAll("\\.+$", "")
            : var0.getChunkSource().getGenerator().getClass().getSimpleName() + ": no terrain before chunk generation";
      }

      return new LodServer.Terrain(var3, new ConcurrentHashMap<>(), new AtomicLong(), var12, var14, null, null);
   }

   private static LodStream.TileData custom(ServerLevel var0, LodServer.Terrain var1, long var2) {
      byte[] var4 = var1.kept.get(var2);
      if (var4 != null) {
         return new LodStream.TileData(var2, true, var4);
      }

      HeapGate.await();
      CmsamUmyQE var5 = BUFFERS.get();
      var5.mNczZFpMVv(var2, var0.getMinY(), var0.getMinY() + var0.getHeight());
      var1.custom.generateWith(var5, STATE_IDS, var1.biomes);
      var5.finish();
      byte[] var6 = WRITERS.get()
         .fromColumns(
            var5, var0x -> var0x == 0 ? Blocks.AIR.defaultBlockState() : (BlockState)Block.BLOCK_STATE_REGISTRY.byId(var0x - 1), var1.biomes::holderOf
         );
      BUILT.incrementAndGet();
      boolean var7 = var1.custom.lastComplete();
      if (var7 && var6.length < 1048576) {
         keep(var1, var2, var6);
      }

      return var6.length < 1048576 ? new LodStream.TileData(var2, var7, var6) : new LodStream.TileData(var2, true, new byte[0]);
   }

   public static String terrainStamp(MinecraftServer var0) {
      String var1 = terrainStamp;
      if (var1 == null) {
         ServerLevel var2 = var0.overworld();
         String var3 = worldKey(var2)
            + "|"
            + CqbaioZOlu.stamp()
            + "|"
            + CgdDNJEjLW.mKKmGIrjzQ(LodServer.class, CJxzxtYSLq.class)
            + "|"
            + Block.BLOCK_STATE_REGISTRY.size();
         var1 = Long.toHexString(ServerTileDisk.hash(var3));
         terrainStamp = var1;
      }

      return var1;
   }

   private static String worldKey(ServerLevel var0) {
      StringBuilder var1 = new StringBuilder().append("server|").append(var0.getSeed()).append('|').append(var0.dimension().identifier());
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append('|').append(var1x));
      return "server-" + Integer.toHexString(var1.toString().hashCode()) + Integer.toHexString(var1.reverse().toString().hashCode());
   }

   public static String status() {
      MinecraftServer var0 = current;
      long var1 = Math.max(1L, TAKEN.get());
      long var3 = Math.max(1L, SENT.get());
      return String.format(
         Locale.ROOT,
         "%d tiles built, %d read from disk, %d answered (queue %.0f ms, build %.1f ms each), %d sent (waited %.0f ms each for the connection, held back %d ticks), %,d kb sent, %d built ahead (%.1f ms each), %d completed w/o making them again (%d sent as they were while their structures were laid out), %d players asking, %d threads, ticks %.1f ms",
         BUILT.get(),
         FROM_DISK.get(),
         TAKEN.get(),
         QUEUE_NANOS.get() / 1000000.0 / var1,
         BUILD_NANOS.get() / 1000000.0 / var1,
         SENT.get(),
         OUTBOX_NANOS.get() / 1000000.0 / var3,
         BUDGET_STOPS.get(),
         SENT_BYTES.get() / 1024L,
         AHEAD.get(),
         AHEAD_NANOS.get() / 1000000.0 / Math.max(1L, AHEAD.get()),
         WAITING_COMPLETED.get(),
         WAITING_AGAIN.get(),
         PLAYERS.values().stream().filter(var0x -> var0x.streams).count(),
         threads,
         var0 == null ? 0.0 : var0.getAverageTickTimeNanos() / 1000000.0
      );
   }

   static {
      for (GarbageCollectorMXBean var1 : ManagementFactory.getGarbageCollectorMXBeans()) {
         if (!var1.getName().contains("Pauses") && var1 instanceof NotificationEmitter var2) {
            try {
               var2.addNotificationListener(
                  (var0, var1x) -> {
                     if ("com.sun.management.gc.notification".equals(var0.getType())) {
                        GarbageCollectionNotificationInfo var2x = GarbageCollectionNotificationInfo.from((CompositeData)var0.getUserData());
                        long var3 = 0L;

                        for (MemoryUsage var6 : var2x.getGcInfo().getMemoryUsageAfterGc().values()) {
                           var3 += var6.getUsed();
                        }

                        liveAfterGc = var3;
                        if (var2x.getGcInfo().getDuration() >= 1000L
                           && !var2x.getGcAction().contains("concurrent")
                           && !var2x.getGcName().contains("Concurrent")
                           && !var2x.getGcName().contains("Cycles")) {
                           Multiplayer.LOGGER
                              .warn(
                                 "SGVK D0248 {} {} {} {} {}",
                                 new Object[]{var2x.getGcName(), var2x.getGcAction(), var2x.getGcInfo().getDuration(), var3 >> 20, MAX_HEAP >> 20}
                              );
                        }
                     }
                  },
                  null,
                  null
               );
            } catch (RuntimeException | LinkageError var4) {
            }
         }
      }

      STATE_IDS = var0 -> var0.isAir() ? 0 : Block.BLOCK_STATE_REGISTRY.getId(var0) + 1;
      BUFFERS = ThreadLocal.withInitial(CmsamUmyQE::new);
   }

   private static final class Fake {
      final int number;
      final double x;
      final double z;
      final long[] keys;
      int next;
      int got;
      final long started = System.nanoTime();
      boolean done;

      Fake(int var1, double var2, double var4) {
         this.number = var1;
         this.x = var2;
         this.z = var4;
         this.keys = LodServer.around(var2, var4, 12);
      }
   }

   private record Laid(ResourceKey<Level> dimension, LodStream.Laid box) {
   }

   private record Outgoing(CustomPacketPayload payload, int bytes, long made) {
      Outgoing(CustomPacketPayload var1, int var2) {
         this(var1, var2, System.nanoTime());
      }
   }

   private static final class Player {
      final ServerPlayer player;
      final LodServer.@Nullable Fake fake;
      final ArrayDeque<Long> queue = new ArrayDeque<>();
      final LinkedHashSet<Long> queued = new LinkedHashSet<>();
      final ConcurrentLinkedQueue<LodServer.Outgoing> outbox = new ConcurrentLinkedQueue<>();
      final AtomicInteger building = new AtomicInteger();
      final ConcurrentHashMap<Long, Long> askedAt = new ConcurrentHashMap<>();
      long @Nullable [] ahead;
      volatile boolean streams;
      int aheadAt;
      double aheadX;
      double aheadZ;
      @Nullable ResourceKey<Level> aheadDimension;
      volatile double reach = 2048.0;
      final Set<ResourceKey<Level>> toldNotDrawn = ConcurrentHashMap.newKeySet();
      ResourceKey<Level> dimension;

      Player(ServerPlayer var1) {
         this(var1, null);
      }

      Player(ServerPlayer var1, LodServer.@Nullable Fake var2) {
         this.player = var1;
         this.fake = var2;
         this.dimension = var1.level().dimension();
      }

      double x() {
         return this.fake != null ? this.fake.x : this.player.getX();
      }

      double z() {
         return this.fake != null ? this.fake.z : this.player.getZ();
      }

      String name() {
         return this.fake != null ? "stand-in " + this.fake.number : this.player.getGameProfile().name();
      }
   }

   private record Terrain(
      @Nullable CJxzxtYSLq terrain,
      ConcurrentHashMap<Long, byte[]> kept,
      AtomicLong keptBytes,
      @Nullable ServerTileDisk disk,
      @Nullable String notDrawn,
      @Nullable CnGVsaJpEC custom,
      @Nullable CvxQqsAFwj biomes
   ) {
   }

   private record Waiting(byte[] data, long[] places, long since) {
   }
}
