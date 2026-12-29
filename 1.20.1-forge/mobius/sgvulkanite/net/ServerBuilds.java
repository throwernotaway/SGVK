package mobius.sgvulkanite.net;

import com.mojang.datafixers.DataFixer;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.p3812cd76.CAZXXPDWcA;
import mobius.sgvulkanite.p3812cd76.CgppvEZyyM;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class ServerBuilds {
   private static final long QUIET_MS = 10000L;
   private static final long AT_MOST_MS = 60000L;
   private static final int CAPTURES_PER_ROUND = 16;
   private static volatile @Nullable MinecraftServer server;
   private static volatile Multiplayer.ServerConfig config = new Multiplayer.ServerConfig();
   private static final boolean DEBUG = Boolean.getBoolean("sgvulkanite.buildsdebug");
   private static final ThreadLocal<int[]> ACTING = ThreadLocal.withInitial(() -> new int[1]);
   private static final Map<ResourceKey<Level>, ServerBuilds.Store> STORES = new ConcurrentHashMap<>();
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite builds");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final ConcurrentLinkedQueue<ServerBuilds.Push> PUSHES = new ConcurrentLinkedQueue<>();
   private static final Map<UUID, ServerBuilds.Synced> SYNCED = new ConcurrentHashMap<>();
   private static int ticks;
   private static final String SAVED_MARKER = "saved-chunks-1";
   private static volatile boolean savedStop;
   private static final int FORMAT = 2;
   private static final int FORMAT_GENERATED = 3;

   private ServerBuilds() {
   }

   static void init(Multiplayer.ServerConfig var0) {
      config = var0;
      Events.SERVER_STARTED.add(var0x -> {
         if (!Multiplayer.hidden(var0x)) {
            server = var0x;
            if (var0x.m_6982_()) {
               savedPass(var0x);
            }
         }
      });
      Events.SERVER_STOPPING.add(var0x -> {
         if (!Multiplayer.hidden(var0x)) {
            savedStop = true;
            stop(var0x);
         }
      });
      Events.SERVER_TICK_START.add(var0x -> ACTING.get()[0] = 0);
      Events.SERVER_TICK_END.add(ServerBuilds::tick);
      Events.SERVER_CHUNK_UNLOAD.add(ServerBuilds::unloaded);
      Events.PLAYER_LEAVE.add(var0x -> SYNCED.remove(var0x.m_20148_()));
      Net.onServer(LodStream.BuildsSince.TYPE, (var0x, var1) -> since(var1, var0x));
      Net.onServer(LodStream.BuildAsk.TYPE, (var0x, var1) -> asked(var1, var0x));
   }

   public static void enter() {
      MinecraftServer var0 = server;
      if (var0 != null && ServerThreads.onTickThread(var0)) {
         ACTING.get()[0]++;
      }
   }

   public static void exit() {
      MinecraftServer var0 = server;
      int[] var1 = ACTING.get();
      if (var0 != null && ServerThreads.onTickThread(var0) && var1[0] > 0) {
         var1[0]--;
      }
   }

   public static <T> Consumer<T> carry(Consumer<T> var0) {
      return ((int[])ACTING.get())[0] <= 0 ? var0 : var1 -> {
         enter();

         try {
            var0.accept(var1);
         } finally {
            exit();
         }
      };
   }

   public static void blockChanged(ServerLevel var0, BlockPos var1) {
      if (DEBUG && ACTING.get()[0] <= 0 && config.shareBuilds && var0.m_8055_(var1).m_60713_(Blocks.f_50074_)) {
         Multiplayer.LOGGER.info("SGVK D0269 {} {}", var1, Thread.currentThread().getName());
      }

      if (ACTING.get()[0] > 0 && config.shareBuilds) {
         MinecraftServer var2 = server;
         if (var2 != null && ServerThreads.onTickThread(var2) && (var2.m_6982_() || var2.m_6992_())) {
            ServerBuilds.Store var3 = store(var0);
            if (var3 != null) {
               long var4 = ChunkPos.m_45589_(var1.m_123341_() >> 4, var1.m_123343_() >> 4);
               long var6 = System.currentTimeMillis();
               synchronized (var3) {
                  var3.lastMarked.put(var4, var6);
                  if (!var3.firstMarked.containsKey(var4)) {
                     var3.firstMarked.put(var4, var6);
                     if (DEBUG) {
                        Multiplayer.LOGGER
                           .info("SGVK D0270 {} {} {}", new Object[]{var1.m_123341_() >> 4, var1.m_123343_() >> 4, Thread.currentThread().getName()});
                     }
                  }
               }
            }
         }
      }
   }

   private static ServerBuilds.@Nullable Store store(ServerLevel var0) {
      ServerBuilds.Store var1 = STORES.computeIfAbsent(var0.m_46472_(), var1x -> ServerBuilds.Store.open(var0));
      return var1.disk == null ? null : var1;
   }

   private static void tick(MinecraftServer var0) {
      if (++ticks % 20 == 0 && config.shareBuilds) {
         long var1 = System.currentTimeMillis();

         for (ServerBuilds.Store var4 : STORES.values()) {
            if (!var4.firstMarked.isEmpty()) {
               ServerLevel var5 = var0.m_129880_(var4.dimension);
               LongArrayList var6 = new LongArrayList();
               synchronized (var4) {
                  ObjectIterator var8 = var4.firstMarked.long2LongEntrySet().iterator();

                  while (var8.hasNext()) {
                     Entry var9 = (Entry)var8.next();
                     if (var6.size() >= 16) {
                        break;
                     }

                     long var10 = var9.getLongKey();
                     if ((var1 - var4.lastMarked.get(var10) >= 10000L || var1 - var9.getLongValue() >= 60000L) && var4.capturing.add(var10)) {
                        var6.add(var10);
                     }
                  }
               }

               if (var5 != null) {
                  LongListIterator var7 = var6.iterator();

                  while (var7.hasNext()) {
                     long var18 = (Long)var7.next();
                     int var19 = ChunkPos.m_45592_(var18);
                     int var11 = ChunkPos.m_45602_(var18);
                     if (ServerThreads.owns(var5, var19, var11)) {
                        captureMarked(var4, var5, var18);
                     } else {
                        ServerThreads.runAt(var5, var19, var11, () -> captureMarked(var4, var5, var18));
                     }
                  }
               }
            }
         }

         if (ticks % 600 == 0) {
            IO.execute(() -> STORES.values().forEach(ServerBuilds.Store::save));
         }
      }

      for (ServerBuilds.Push var14 = PUSHES.poll(); var14 != null; var14 = PUSHES.poll()) {
         ServerBuilds.Store var2 = STORES.get(var14.dimension);

         for (ServerPlayer var16 : var0.m_6846_().m_11314_()) {
            ServerBuilds.Synced var17 = SYNCED.get(var16.m_20148_());
            if (var2 != null
               && var17 != null
               && var17.dimension.equals(var14.dimension)
               && var14.stamp > var17.upTo
               && Net.canSend(var16, LodStream.BuildsList.TYPE)) {
               Net.send(var16, new LodStream.BuildsList(var14.dimension.m_135782_().toString(), var2.world, var14.stamp, true, new long[]{var14.key}));
               var17.upTo = var14.stamp;
            }
         }
      }
   }

   private static void captureMarked(ServerBuilds.Store var0, ServerLevel var1, long var2) {
      LevelChunk var4;
      synchronized (var0) {
         var0.capturing.remove(var2);
         if (!var0.firstMarked.containsKey(var2)) {
            return;
         }

         var4 = var1.m_7726_().m_7131_(ChunkPos.m_45592_(var2), ChunkPos.m_45602_(var2));
         if (var4 == null) {
            return;
         }

         var0.firstMarked.remove(var2);
         var0.lastMarked.remove(var2);
      }

      capture(var0, var4);
   }

   private static void unloaded(ServerLevel var0, LevelChunk var1) {
      ServerBuilds.Store var2 = STORES.get(var0.m_46472_());
      if (var2 != null) {
         long var3 = var1.m_7697_().m_45588_();
         synchronized (var2) {
            if (!var2.firstMarked.containsKey(var3)) {
               return;
            }

            var2.firstMarked.remove(var3);
            var2.lastMarked.remove(var3);
         }

         capture(var2, var1);
      }
   }

   private static void stop(MinecraftServer var0) {
      for (ServerBuilds.Store var2 : STORES.values()) {
         ServerLevel var3 = var0.m_129880_(var2.dimension);

         for (long var7 : var2.firstMarked.keySet().toLongArray()) {
            LevelChunk var9 = var3 == null ? null : var3.m_7726_().m_7131_(ChunkPos.m_45592_(var7), ChunkPos.m_45602_(var7));
            if (var9 != null) {
               capture(var2, var9);
            }
         }

         var2.firstMarked.clear();
         var2.lastMarked.clear();
      }

      CountDownLatch var11 = new CountDownLatch(1);
      IO.execute(() -> {
         STORES.values().forEach(ServerBuilds.Store::close);
         STORES.clear();
         var11.countDown();
      });

      try {
         if (!var11.await(20L, TimeUnit.SECONDS)) {
            Multiplayer.LOGGER.warn("SGVulkanite: Builds still being saved");
         }
      } catch (InterruptedException var10) {
         Thread.currentThread().interrupt();
      }

      SYNCED.clear();
      PUSHES.clear();
      server = null;
   }

   private static void capture(ServerBuilds.Store var0, LevelChunk var1) {
      if (DEBUG) {
         Multiplayer.LOGGER.info("SGVK D0271 {} {}", var1.m_7697_(), Thread.currentThread().getName());
      }

      ServerBuilds.Snapshot var2 = snapshot(var1);
      IO.execute(() -> {
         try {
            long var2x = var0.put(var2.key, encode(var2, false));
            PUSHES.add(new ServerBuilds.Push(var0.dimension, var2.key, var2x));
         } catch (IOException | RuntimeException var4) {
            Multiplayer.LOGGER.warn("SGVK D0277 {}", ChunkPos.m_45592_(var2.key) + " " + ChunkPos.m_45602_(var2.key), var4);
         }
      });
   }

   static ServerBuilds.Snapshot snapshot(LevelChunk var0) {
      LevelChunkSection[] var1 = var0.m_7103_();
      LevelChunkSection[] var2 = new LevelChunkSection[var1.length];
      DataLayer[] var3 = new DataLayer[var1.length];
      DataLayer[] var4 = new DataLayer[var1.length];
      LevelLightEngine var5 = var0.m_62953_().m_5518_();
      int var6 = var0.m_151560_();
      int[] var7 = new int[256];

      for (int var8 = 0; var8 < 256; var8++) {
         var7[var8] = var0.m_5885_(Types.WORLD_SURFACE, var8 & 15, var8 >> 4) + 1;
      }

      for (int var12 = 0; var12 < var1.length; var12++) {
         if (var1[var12] != null && !var1[var12].m_188008_()) {
            var2[var12] = CpfqMYBwHy.mjZEpZZrFH(var1[var12]);
         }

         SectionPos var9 = SectionPos.m_123173_(var0.m_7697_().f_45578_, var6 + var12, var0.m_7697_().f_45579_);
         DataLayer var10 = var5.m_75814_(LightLayer.SKY).m_8079_(var9);
         DataLayer var11 = var5.m_75814_(LightLayer.BLOCK).m_8079_(var9);
         var3[var12] = var10 == null ? null : var10.m_62569_();
         var4[var12] = var11 == null ? null : var11.m_62569_();
      }

      return new ServerBuilds.Snapshot(var0.m_7697_().m_45588_(), var0.m_141937_(), var6, var2, var3, var4, var7);
   }

   private static void savedPass(MinecraftServer var0) {
      if (config.savedChunksMinutes > 0 && config.shareBuilds) {
         savedStop = false;
         ArrayList var1 = new ArrayList();
         var0.m_129785_().forEach(var1::add);
         Thread var2 = new Thread(() -> {
            for (ServerLevel var3 : var1) {
               if (savedStop) {
                  return;
               }

               try {
                  savedPass(var0, var3);
               } catch (IOException | RuntimeException | LinkageError var5) {
                  Multiplayer.LOGGER.warn("SGVK D0276 {}", var3.m_46472_().m_135782_(), var5);
               }
            }
         }, "SGVulkanite saved chunks");
         var2.setDaemon(true);
         var2.setPriority(1);
         var2.start();
      }
   }

   private static void savedPass(MinecraftServer var0, ServerLevel var1) throws IOException {
      ServerBuilds.Store var2 = store(var1);
      if (var2 != null && var2.stampsFile != null) {
         Path var3 = var2.stampsFile.resolveSibling("saved-chunks-1");
         if (!Files.exists(var3)) {
            Path var4 = DimensionType.m_196975_(var1.m_46472_(), var0.m_129843_(LevelResource.f_78182_)).resolve("region");
            ArrayList var5 = new ArrayList();
            if (Files.isDirectory(var4)) {
               try (Stream var6 = Files.list(var4)) {
                  var6.filter(var0x -> CAZXXPDWcA.regionOf(var0x) != null).sorted().forEach(var5::add);
               }
            }

            long var19 = config.savedChunksMinutes * 60L * 20L;
            String var8 = var1.m_7726_().m_8481_().m_187743_().map(Object::toString).orElse("minecraft:noise");
            Registry var9 = var1.m_9598_().m_175515_(Registries.f_256952_);
            DataFixer var10 = var0.m_129933_();
            long var11 = System.nanoTime();
            long[] var13 = new long[3];
            long[] var14 = new long[]{var11};
            Multiplayer.LOGGER.info("SGVK D0272 {} {} {}", new Object[]{var1.m_46472_().m_135782_(), var5.size(), config.savedChunksMinutes});

            for (Path var16 : var5) {
               if (savedStop) {
                  return;
               }

               CAZXXPDWcA.forEach(
                  var16,
                  () -> savedStop,
                  (var9x, var10x, var11x) -> {
                     roomToRead(var0);
                     var13[0]++;
                     if (CAZXXPDWcA.inhabitedTicks(var9x) >= var19) {
                        long var12 = ChunkPos.m_45589_(var10x, var11x);
                        synchronized (var2) {
                           if (var2.stamps.containsKey(var12)) {
                              return;
                           }
                        }

                        CAZXXPDWcA.NqqDwgJzit var14x = CAZXXPDWcA.parse(var9x, var10x, var11x, var1.m_46472_(), var8, var10, var1, var9);
                        if (var14x != null) {
                           byte[] var15 = encode(
                              new ServerBuilds.Snapshot(
                                 var12, var1.m_141937_(), var14x.minSection(), var14x.sections(), var14x.sky(), var14x.block(), var14x.surface()
                              ),
                              false
                           );

                           try {
                              IO.submit(() -> {
                                 long var4xx = var2.put(var12, var15);
                                 PUSHES.add(new ServerBuilds.Push(var2.dimension, var12, var4xx));
                                 return null;
                              }).get();
                           } catch (InterruptedException var17) {
                              Thread.currentThread().interrupt();
                              savedStop = true;
                              return;
                           } catch (ExecutionException | RejectedExecutionException var18x) {
                              throw new IOException(var18x);
                           }

                           var13[1]++;
                        }
                     }
                  },
                  (var1x, var2x) -> var13[2]++
               );
               if (System.nanoTime() - var14[0] > 30000000000L) {
                  var14[0] = System.nanoTime();
                  Multiplayer.LOGGER.info("SGVK D0273 {} {} {}", new Object[]{var1.m_46472_().m_135782_(), var13[0], var13[1]});
               }
            }

            if (!savedStop) {
               Files.writeString(var3, var13[0] + " read, " + var13[1] + " kept, " + var13[2] + " unreadable\n");
               Multiplayer.LOGGER
                  .info(
                     "SGVK D0274 {} {} {} {} {} {}",
                     new Object[]{
                        var1.m_46472_().m_135782_(),
                        (System.nanoTime() - var11) / 1000000000L,
                        var13[0],
                        var13[1],
                        config.savedChunksMinutes,
                        var13[2] > 0L ? ", " + var13[2] + " unreadable" : ""
                     }
                  );
            }
         }
      }
   }

   private static void roomToRead(MinecraftServer var0) {
      while (!savedStop) {
         Runtime var1 = Runtime.getRuntime();
         boolean var2 = var1.totalMemory() - var1.freeMemory() > var1.maxMemory() * 0.8;
         if ((long)(var0.m_129903_() * 1000000.0) < 25000000L && !var2) {
            return;
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
            savedStop = true;
         }
      }
   }

   private static void since(ServerPlayer var0, LodStream.BuildsSince var1) {
      if (config.shareBuilds && var0.m_9236_() instanceof ServerLevel var2 && var2.m_46472_().m_135782_().toString().equals(var1.dimension())) {
         ServerBuilds.Store var12 = store(var2);
         if (var12 != null) {
            long var4 = var1.world() == var12.world ? var1.stamp() : 0L;
            long[] var6;
            long var7;
            synchronized (var12) {
               var6 = var12.since(var4);
               var7 = var12.last;
            }

            for (short var9 = 0; var9 < var6.length || var9 == 0; var9 += 2048) {
               long[] var10 = Arrays.copyOfRange(var6, var9, Math.min(var6.length, var9 + 2048));
               Net.send(var0, new LodStream.BuildsList(var1.dimension(), var12.world, var7, var9 + 2048 >= var6.length, var10));
            }

            SYNCED.put(var0.m_20148_(), new ServerBuilds.Synced(var2.m_46472_(), var7));
            if (var6.length > 0) {
               Multiplayer.LOGGER.info("SGVK D0275 {} {} {}", new Object[]{var0.m_36316_().getName(), var6.length, var2.m_46472_().m_135782_()});
            }
         }
      }
   }

   private static void asked(ServerPlayer var0, LodStream.BuildAsk var1) {
      if (var0.m_9236_() instanceof ServerLevel var2 && var2.m_46472_().m_135782_().toString().equals(var1.dimension())) {
         ServerBuilds.Store var6 = config.shareBuilds ? store(var2) : null;
         ServerRealTerrain.Store var4 = ServerRealTerrain.store(var2);
         if (var6 != null || var4 != null) {
            long[] var5 = (long[])var1.keys().clone();
            IO.execute(
               () -> {
                  for (long var8 : var5) {
                     byte[] var10 = var6 == null ? null : var6.disk.read(ChunkPos.m_45592_(var8), ChunkPos.m_45602_(var8));
                     if (var10 == null && var4 != null) {
                        var10 = var4.read(var8);
                     }

                     LodServer.send(
                        var0, new LodStream.BuildChunk(var1.dimension(), var8, var10 == null ? new byte[0] : var10), var10 == null ? 32 : var10.length + 32
                     );
                  }
               }
            );
         }
      }
   }

   static byte[] encode(ServerBuilds.Snapshot var0, boolean var1) throws IOException {
      int[] var2 = new int[257];
      int[] var3 = new int[4096];
      int[] var4 = new int[var3.length];
      int[] var5 = new int[var3.length];
      byte[] var6 = new byte[var3.length];
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();
      IdentityHashMap var9 = new IdentityHashMap();
      IdentityHashMap var10 = new IdentityHashMap();
      var7.add("");
      var8.add("");
      int var11 = 0;
      int var12 = Integer.MAX_VALUE;
      int var13 = Integer.MIN_VALUE;
      int[] var14 = new int[16];
      Arrays.fill(var14, Integer.MAX_VALUE);
      int var15 = var0.minY + var0.sections.length * 16;

      for (int var16 = 0; var16 < 256; var16++) {
         var2[var16] = var11;
         int var17 = var16 & 15;
         int var18 = var16 >> 4;
         int var19 = var0.surface[var16];
         var13 = Math.max(var13, var19);
         int var20 = Integer.MIN_VALUE;
         int var21 = -1;
         int var22 = -1;
         int var23 = -1;

         for (int var24 = Math.min(var19, var15 - 1); var24 >= var0.minY; var24--) {
            int var25 = (var24 >> 4) - var0.minSection;
            LevelChunkSection var26 = var0.sections[var25];
            BlockState var27 = var26 == null ? null : (BlockState)var26.m_63019_().m_63087_(var17, var24 & 15, var18);
            int var28 = 0;
            int var29 = 0;
            if (var27 != null && !var27.m_60795_()) {
               var28 = var9.computeIfAbsent(var27, var1x -> {
                  var7.add(BlockStateParser.m_116769_(var1x));
                  return var7.size() - 1;
               });
               Holder var30 = var26.m_204433_(var17 >> 2, (var24 & 15) >> 2, var18 >> 2);
               var29 = var10.computeIfAbsent(var30, var1x -> {
                  var8.add(var1x.m_203543_().map(var0xx -> var0xx.m_135782_().toString()).orElse(""));
                  return var8.size() - 1;
               });
               if (var20 == Integer.MIN_VALUE
                  && (var27.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) || var27.m_204336_(BlockTags.f_13035_))
                  && !var27.m_278721_()) {
                  var20 = var24 + 1;
               }
            }

            int var56 = var0.block[var25] == null ? 0 : var0.block[var25].m_62560_(var17, var24 & 15, var18);
            int var31 = var56 << 4 | skyAt(var0.sky, var25, var17, var24 & 15, var18);
            if (var28 != var21 || var29 != var22 || var31 != var23) {
               if (var11 == var3.length) {
                  var3 = Arrays.copyOf(var3, var11 * 2);
                  var4 = Arrays.copyOf(var4, var11 * 2);
                  var5 = Arrays.copyOf(var5, var11 * 2);
                  var6 = Arrays.copyOf(var6, var11 * 2);
               }

               var3[var11] = var24 + 1;
               var4[var11] = var28;
               var5[var11] = var29;
               var6[var11] = (byte)var31;
               var11++;
               var21 = var28;
               var22 = var29;
               var23 = var31;
            }
         }

         var12 = Math.min(var12, var20);
         int var55 = var18 >> 2 << 2 | var17 >> 2;
         var14[var55] = Math.min(var14[var55], var20);
      }

      var2[256] = var11;
      ByteArrayOutputStream var39 = new ByteArrayOutputStream(4096);
      Deflater var40 = new Deflater(1);

      try (DataOutputStream var41 = new DataOutputStream(new BufferedOutputStream(new DeflaterOutputStream(var39, var40), 8192))) {
         var41.writeByte(var1 ? 3 : 2);
         var41.writeInt(var0.minY);
         var41.writeInt(var12 == Integer.MAX_VALUE ? Integer.MIN_VALUE : var12);
         var41.writeInt(var13);

         for (int var53 : var14) {
            var41.writeInt(var53);
         }

         var41.writeShort(var7.size());

         for (String var48 : var7) {
            var41.writeUTF(var48);
         }

         var41.writeShort(var8.size());

         for (String var49 : var8) {
            var41.writeUTF(var49);
         }

         for (int var54 : var2) {
            var41.writeInt(var54);
         }

         for (int var46 = 0; var46 < var11; var46++) {
            var41.writeShort(var3[var46] + 2048);
            var41.writeShort(var4[var46]);
            var41.writeByte(var5[var46]);
            var41.writeByte(var6[var46]);
         }
      } finally {
         var40.end();
      }

      return var39.toByteArray();
   }

   private static int skyAt(DataLayer[] var0, int var1, int var2, int var3, int var4) {
      if (var0[var1] != null) {
         return var0[var1].m_62560_(var2, var3, var4);
      }

      for (int var5 = var1 + 1; var5 < var0.length; var5++) {
         if (var0[var5] != null) {
            return var0[var5].m_62560_(var2, 0, var4);
         }
      }

      return 15;
   }

   private record Push(ResourceKey<Level> dimension, long key, long stamp) {
   }

   record Snapshot(long key, int minY, int minSection, LevelChunkSection[] sections, DataLayer[] sky, DataLayer[] block, int[] surface) {
   }

   private static final class Store {
      final ResourceKey<Level> dimension;
      final @Nullable CgppvEZyyM disk;
      final @Nullable Path stampsFile;
      final Long2LongOpenHashMap stamps = new Long2LongOpenHashMap();
      long world;
      long last;
      @Nullable DataOutputStream stampsOut;
      final Long2LongOpenHashMap firstMarked = new Long2LongOpenHashMap();
      final Long2LongOpenHashMap lastMarked = new Long2LongOpenHashMap();
      final LongOpenHashSet capturing = new LongOpenHashSet();

      private Store(ResourceKey<Level> var1, @Nullable CgppvEZyyM var2, @Nullable Path var3) {
         this.dimension = var1;
         this.disk = var2;
         this.stampsFile = var3;
      }

      static ServerBuilds.Store open(ServerLevel var0) {
         Path var1 = var0.m_7654_()
            .m_129843_(LevelResource.f_78182_)
            .resolve("sgvulkanite")
            .resolve("builds")
            .resolve(var0.m_46472_().m_135782_().toString().replace(':', '_').replace('/', '_'));

         try {
            CgppvEZyyM var2 = new CgppvEZyyM(var1, 5, 16, null, false);
            ServerBuilds.Store var3 = new ServerBuilds.Store(var0.m_46472_(), var2, var1.resolve("stamps.bin"));
            var3.readStamps();
            Multiplayer.LOGGER.info("SGVK D0266 {} {} {}", new Object[]{var0.m_46472_().m_135782_(), var1, var3.stamps.size()});
            return var3;
         } catch (IOException | RuntimeException var4) {
            Multiplayer.LOGGER.warn("SGVK D0267 {}", var1, var4);
            return new ServerBuilds.Store(var0.m_46472_(), null, null);
         }
      }

      private void readStamps() throws IOException {
         int var1 = 0;
         if (Files.exists(this.stampsFile)) {
            try (DataInputStream var2 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.stampsFile)))) {
               this.world = var2.readLong();

               while (true) {
                  long var15;
                  long var16;
                  try {
                     var15 = var2.readLong();
                     var16 = var2.readLong();
                  } catch (EOFException var11) {
                     break;
                  }

                  this.stamps.put(var15, var16);
                  this.last = Math.max(this.last, var16);
                  var1++;
               }
            } catch (EOFException var13) {
               this.world = 0L;
            }
         }

         if (this.world == 0L) {
            this.world = new SecureRandom().nextLong() | 1L;
            var1 = Integer.MAX_VALUE;
         }

         if (var1 > this.stamps.size() * 2 + 64) {
            Path var14 = this.stampsFile.resolveSibling("stamps.bin.tmp");

            try (DataOutputStream var3 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var14)))) {
               var3.writeLong(this.world);
               ObjectIterator var4 = this.stamps.long2LongEntrySet().iterator();

               while (var4.hasNext()) {
                  Entry var5 = (Entry)var4.next();
                  var3.writeLong(var5.getLongKey());
                  var3.writeLong(var5.getLongValue());
               }
            }

            Files.move(var14, this.stampsFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         }

         this.stampsOut = new DataOutputStream(
            new BufferedOutputStream(Files.newOutputStream(this.stampsFile, StandardOpenOption.CREATE, StandardOpenOption.APPEND))
         );
      }

      synchronized long put(long var1, byte[] var3) throws IOException {
         this.disk.mTkwoUkaEm(ChunkPos.m_45592_(var1), ChunkPos.m_45602_(var1), var3);
         long var4 = ++this.last;
         this.stamps.put(var1, var4);
         if (this.stampsOut != null) {
            this.stampsOut.writeLong(var1);
            this.stampsOut.writeLong(var4);
            this.stampsOut.flush();
         }

         return var4;
      }

      synchronized long[] since(long var1) {
         long[] var3 = new long[this.stamps.size()];
         int var4 = 0;
         ObjectIterator var5 = this.stamps.long2LongEntrySet().iterator();

         while (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            if (var6.getLongValue() > var1) {
               var3[var4++] = var6.getLongKey();
            }
         }

         return Arrays.copyOf(var3, var4);
      }

      void save() {
         if (this.disk != null) {
            this.disk.save();
         }
      }

      synchronized void close() {
         this.save();
         if (this.disk != null) {
            this.disk.moAExzMfyc();
         }

         try {
            if (this.stampsOut != null) {
               this.stampsOut.close();
               this.stampsOut = null;
            }
         } catch (IOException var2) {
            Multiplayer.LOGGER.warn("SGVK D0268 {}", this.stampsFile, var2);
         }
      }
   }

   private static final class Synced {
      final ResourceKey<Level> dimension;
      long upTo;

      Synced(ResourceKey<Level> var1, long var2) {
         this.dimension = var1;
         this.upTo = var2;
      }
   }
}
