package mobius.sgvulkanite.net;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.p3812cd76.CIXORGIszh;
import mobius.sgvulkanite.p3812cd76.CgppvEZyyM;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class ServerRealTerrain {
   private static final int LIST_EVERY_TICKS = 20;
   private static final long SAVE_EVERY_NANOS = 60000000000L;
   private static volatile Multiplayer.ServerConfig config = new Multiplayer.ServerConfig();
   private static final Map<ResourceKey<Level>, ServerRealTerrain.Dimension> DIMENSIONS = new ConcurrentHashMap<>();
   private static final Map<UUID, ServerRealTerrain.Listed> LISTED = new ConcurrentHashMap<>();
   private static final ExecutorService LISTER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite real terrain lists");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final AtomicLong LISTED_CHUNKS = new AtomicLong();
   private static int ticks;
   private static volatile boolean listing;

   private ServerRealTerrain() {
   }

   static void init(Multiplayer.ServerConfig var0) {
      config = var0;
      Events.SERVER_TICK_END.add(ServerRealTerrain::tick);
      Events.SERVER_STOPPING.add(ServerRealTerrain::stop);
      Events.PLAYER_LEAVE.add(var0x -> LISTED.remove(var0x.m_20148_()));
   }

   static ServerRealTerrain.@Nullable Store store(ServerLevel var0) {
      ServerRealTerrain.Dimension var1 = DIMENSIONS.get(var0.m_46472_());
      return var1 == null ? null : var1.store;
   }

   private static boolean on(MinecraftServer var0) {
      return config.realTerrain && var0.m_6982_() && !Multiplayer.hidden(var0) && !CIXORGIszh.OFF;
   }

   private static boolean wants(ServerPlayer var0) {
      return Net.canSend(var0, LodStream.RealList.TYPE);
   }

   private static void tick(MinecraftServer var0) {
      if (++ticks % 20 == 0 && on(var0)) {
         if (ticks % 600 == 0 && !DIMENSIONS.isEmpty()) {
            Multiplayer.LOGGER.info("SGVulkanite: {}", status());
         }

         HashMap var1 = new HashMap();
         ArrayList var2 = new ArrayList();
         int var3 = Math.max(1, config.realTerrainChunks);

         for (ServerPlayer var5 : var0.m_6846_().m_11314_()) {
            if (wants(var5)) {
               ServerLevel var6 = var5.m_284548_();
               var1.computeIfAbsent(var6.m_46472_(), var0x -> new LongArrayList()).add(ChunkPos.m_45589_(var5.m_146903_() >> 4, var5.m_146907_() >> 4));
               var2.add(new Object[]{var5, var6.m_46472_(), var5.m_146903_() >> 4, var5.m_146907_() >> 4});
            }
         }

         for (ServerLevel var10 : var0.m_129785_()) {
            LongArrayList var11 = (LongArrayList)var1.get(var10.m_46472_());
            ServerRealTerrain.Dimension var7 = DIMENSIONS.get(var10.m_46472_());
            if (var7 == null && var11 != null) {
               var7 = start(var10, var3);
            }

            if (var7 != null) {
               var7.service.mjrrgzJyUv(var11 == null ? new long[0] : var11.toLongArray());
               if (System.nanoTime() - var7.store.savedAt > 60000000000L) {
                  ServerRealTerrain.Store var8 = var7.store;
                  LISTER.execute(var8::save);
               }
            }
         }

         if (!listing && !var2.isEmpty()) {
            listing = true;
            LISTER.execute(() -> {
               try {
                  for (Object[] var3x : var2) {
                     list((ServerPlayer)var3x[0], (ResourceKey<Level>)var3x[1], (Integer)var3x[2], (Integer)var3x[3], var3);
                  }
               } finally {
                  listing = false;
               }
            });
         }
      }
   }

   private static ServerRealTerrain.@Nullable Dimension start(ServerLevel var0, int var1) {
      Path var2 = var0.m_7654_()
         .m_129843_(LevelResource.f_78182_)
         .resolve("sgvulkanite")
         .resolve("real")
         .resolve(var0.m_46472_().m_135782_().toString().replace(':', '_').replace('/', '_'));

      try {
         ServerRealTerrain.Store var3 = new ServerRealTerrain.Store(var0, new CgppvEZyyM(var2, 5, 32, null, false));
         int var4 = Runtime.getRuntime().availableProcessors();
         int var5 = config.realTerrainThreads > 0 ? config.realTerrainThreads : Math.max(2, var4 / 4);
         CIXORGIszh var6 = new CIXORGIszh(var0, var3, var1, () -> false, var5);
         ServerRealTerrain.Dimension var7 = new ServerRealTerrain.Dimension(var3, var6);
         DIMENSIONS.put(var0.m_46472_(), var7);
         var6.start();
         Multiplayer.LOGGER.info("SGVK D0279 {} {} {} {}", new Object[]{var0.m_46472_().m_135782_(), var5, var1, var2});
         return var7;
      } catch (IOException | RuntimeException var8) {
         Multiplayer.LOGGER.warn("SGVK D0280 {} {}", new Object[]{var0.m_46472_().m_135782_(), var2, var8});
         return null;
      }
   }

   private static void list(ServerPlayer var0, ResourceKey<Level> var1, int var2, int var3, int var4) {
      ServerRealTerrain.Dimension var5 = DIMENSIONS.get(var1);
      if (var5 != null && !var0.m_9232_()) {
         ServerRealTerrain.Listed var6 = LISTED.compute(
            var0.m_20148_(),
            (var1x, var2x) -> (ServerRealTerrain.Listed)(var2x != null && var2x.dimension.equals(var1)
               ? var2x
               : new ServerRealTerrain.Listed(var1, new LongOpenHashSet()))
         );
         LongArrayList var7 = new LongArrayList();
         long var8 = (long)var4 * var4;

         for (int var10 = 0; var10 <= var4; var10++) {
            for (int var11 = -var10; var11 <= var10; var11++) {
               for (int var12 = -var10; var12 <= var10; var12++) {
                  if (Math.max(Math.abs(var11), Math.abs(var12)) == var10 && (long)var11 * var11 + (long)var12 * var12 <= var8) {
                     long var13 = ChunkPos.m_45589_(var2 + var11, var3 + var12);
                     if (!var6.keys.contains(var13) && var5.store.has(var2 + var11, var3 + var12)) {
                        var6.keys.add(var13);
                        var7.add(var13);
                     }
                  }
               }
            }
         }

         String var15 = var1.m_135782_().toString();

         for (short var16 = 0; var16 < var7.size(); var16 += 2048) {
            long[] var17 = var7.subList(var16, Math.min(var7.size(), var16 + 2048)).toLongArray();
            LodServer.send(var0, new LodStream.RealList(var15, var17), 64 + var17.length * 8);
         }

         LISTED_CHUNKS.addAndGet(var7.size());
      }
   }

   private static void stop(MinecraftServer var0) {
      for (ServerRealTerrain.Dimension var2 : DIMENSIONS.values()) {
         var2.service.meFrmdBtAS();
         var2.store.save();
         var2.store.disk.moAExzMfyc();
      }

      DIMENSIONS.clear();
      LISTED.clear();
   }

   public static String status() {
      StringBuilder var0 = new StringBuilder();

      for (Entry var2 : DIMENSIONS.entrySet()) {
         var0.append(((ResourceKey)var2.getKey()).m_135782_())
            .append(": ")
            .append(((ServerRealTerrain.Dimension)var2.getValue()).service.status())
            .append(", ")
            .append(((ServerRealTerrain.Dimension)var2.getValue()).store.stored.get())
            .append(" kept this run; ");
      }

      return var0.append(LISTED_CHUNKS.get()).append(" listed").toString();
   }

   private record Dimension(ServerRealTerrain.Store store, CIXORGIszh service) {
   }

   private record Listed(ResourceKey<Level> dimension, LongOpenHashSet keys) {
   }

   public static final class Store implements CIXORGIszh.NUinAilgRX {
      private final ServerLevel level;
      private final CgppvEZyyM disk;
      private final AtomicLong stored = new AtomicLong();
      private volatile long savedAt = System.nanoTime();

      Store(ServerLevel var1, CgppvEZyyM var2) {
         this.level = var1;
         this.disk = var2;
      }

      @Override
      public boolean has(int var1, int var2) {
         return this.disk.muPgoWxgBy(var1, var2);
      }

      @Override
      public boolean storeGenerated(int var1, int var2, int var3, int var4, LevelChunkSection[] var5, DataLayer[] var6, DataLayer[] var7, int[] var8) {
         return this.keep(new ServerBuilds.Snapshot(ChunkPos.m_45589_(var1, var2), var3, var4, var5, var6, var7, var8));
      }

      @Override
      public void capture(LevelChunk var1, boolean var2) {
         this.keep(ServerBuilds.snapshot(var1));
      }

      private boolean keep(ServerBuilds.Snapshot var1) {
         try {
            byte[] var2 = ServerBuilds.encode(var1, true);
            this.disk.mTkwoUkaEm(ChunkPos.m_45592_(var1.key()), ChunkPos.m_45602_(var1.key()), var2);
            this.stored.incrementAndGet();
            return true;
         } catch (IOException | RuntimeException var3) {
            Multiplayer.LOGGER.warn("SGVK D0278 {} {}", new Object[]{ChunkPos.m_45592_(var1.key()), ChunkPos.m_45602_(var1.key()), var3});
            return false;
         }
      }

      byte @Nullable [] read(long var1) {
         return this.disk.read(ChunkPos.m_45592_(var1), ChunkPos.m_45602_(var1));
      }

      void save() {
         this.savedAt = System.nanoTime();
         this.disk.save();
      }
   }
}
