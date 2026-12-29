package mobius.sgvulkanite.net;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.world.level.ChunkPos;
import org.jspecify.annotations.Nullable;

public final class RemoteBuilds {
   private static final int OUTSTANDING = 64;
   private static final long ASK_EVERY_MS = 250L;
   private static final long ASK_AGAIN_MS = 30000L;
   private static final double REACH = 16384.0;
   private static volatile @Nullable RemoteBuilds current;
   private static final ExecutorService STORER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite builds from the server");
      var1.setDaemon(true);
      var1.setPriority(2);
      return var1;
   });
   private final CmNqIqOPFR store;
   private final String dimension;
   private final @Nullable Path file;
   private long world;
   private long stamp;
   private final LongOpenHashSet wanted = new LongOpenHashSet();
   private final Long2LongOpenHashMap outstanding = new Long2LongOpenHashMap();
   private final LongOpenHashSet relisted = new LongOpenHashSet();
   private final LongOpenHashSet real = new LongOpenHashSet();
   private final AtomicLong realGot = new AtomicLong();
   private boolean started;
   private long lastAsk;
   private volatile boolean dirty;
   private final AtomicLong got = new AtomicLong();
   private final AtomicLong listed = new AtomicLong();

   public RemoteBuilds(CmNqIqOPFR var1, String var2, @Nullable Path var3) {
      this.store = var1;
      this.dimension = var2;
      this.file = var3 == null ? null : var3.resolve("builds.dat");
      this.read();
      current = this;
   }

   private void read() {
      if (this.file != null && Files.exists(this.file)) {
         try (DataInputStream var1 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.file)))) {
            this.world = var1.readLong();
            this.stamp = var1.readLong();
            int var2 = var1.readInt();

            for (int var3 = 0; var3 < var2; var3++) {
               this.wanted.add(var1.readLong());
            }
         } catch (IOException | RuntimeException var6) {
            this.world = 0L;
            this.stamp = 0L;
            this.wanted.clear();
         }
      }
   }

   public synchronized void save() {
      if (this.file != null && this.dirty) {
         this.dirty = false;

         try {
            Files.createDirectories(this.file.getParent());
            Path var1 = this.file.resolveSibling("builds.dat.tmp");

            try (DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var1)))) {
               var2.writeLong(this.world);
               var2.writeLong(this.stamp);
               var2.writeInt(this.wanted.size() - this.real.size());
               LongIterator var3 = this.wanted.iterator();

               while (var3.hasNext()) {
                  long var4 = (Long)var3.next();
                  if (!this.real.contains(var4)) {
                     var2.writeLong(var4);
                  }
               }
            }

            Files.move(var1, this.file, StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var8) {
            Multiplayer.LOGGER.warn("SGVK D0257 {}", this.file, var8);
         }
      }
   }

   public void close() {
      this.save();
      if (current == this) {
         current = null;
      }
   }

   public void frame(double var1, double var3) {
      if (Net.canSendToServer(LodStream.BuildsSince.TYPE)) {
         if (!this.started) {
            this.started = true;
            Net.sendToServer(new LodStream.BuildsSince(this.dimension, this.world, this.stamp));
         }

         long var5 = System.currentTimeMillis();
         if (var5 - this.lastAsk >= 250L) {
            this.lastAsk = var5;
            long[] var7;
            synchronized (this) {
               this.outstanding.long2LongEntrySet().removeIf(var3x -> {
                  if (var5 - var3x.getLongValue() > 30000L) {
                     this.relisted.remove(var3x.getLongKey());
                     return true;
                  } else {
                     return false;
                  }
               });
               int var9 = 64 - this.outstanding.size();
               if (var9 <= 0 || this.wanted.isEmpty()) {
                  return;
               }

               long[] var10 = new long[var9];
               double[] var11 = new double[var9];
               Arrays.fill(var11, Double.MAX_VALUE);
               int var12 = 0;
               LongIterator var13 = this.wanted.iterator();

               while (var13.hasNext()) {
                  long var14 = (Long)var13.next();
                  if (!this.outstanding.containsKey(var14)) {
                     double var16 = ChunkPos.m_45592_(var14) * 16 + 8 - var1;
                     double var18 = ChunkPos.m_45602_(var14) * 16 + 8 - var3;
                     double var20 = var16 * var16 + var18 * var18;
                     if (!(var20 > 2.6843546E8F) && !(var20 >= var11[var9 - 1])) {
                        int var22;
                        for (var22 = var9 - 1; var22 > 0 && var11[var22 - 1] > var20; var22--) {
                           var11[var22] = var11[var22 - 1];
                           var10[var22] = var10[var22 - 1];
                        }

                        var11[var22] = var20;
                        var10[var22] = var14;
                        var12 = Math.min(var9, var12 + 1);
                     }
                  }
               }

               if (var12 == 0) {
                  return;
               }

               var7 = Arrays.copyOf(var10, var12);

               for (long var27 : var7) {
                  this.outstanding.put(var27, var5);
               }
            }

            Net.sendToServer(new LodStream.BuildAsk(this.dimension, var7));
         }
      }
   }

   public static void listed(LodStream.BuildsList var0) {
      RemoteBuilds var1 = current;
      if (var1 != null && var1.dimension.equals(var0.dimension())) {
         synchronized (var1) {
            if (var0.world() != var1.world) {
               var1.wanted.clear();
               var1.world = var0.world();
               var1.stamp = 0L;
            }

            for (long var6 : var0.keys()) {
               var1.wanted.add(var6);
               var1.real.remove(var6);
               if (var1.outstanding.containsKey(var6)) {
                  var1.relisted.add(var6);
               }
            }

            if (var0.done()) {
               var1.stamp = var0.upTo();
            }

            var1.dirty = true;
         }

         var1.listed.addAndGet(var0.keys().length);
      }
   }

   public static void realListed(LodStream.RealList var0) {
      RemoteBuilds var1 = current;
      if (var1 != null && var1.dimension.equals(var0.dimension())) {
         STORER.execute(() -> {
            LongOpenHashSet var2 = new LongOpenHashSet();

            for (long var6 : var0.keys()) {
               if (!var1.store.has(ChunkPos.m_45592_(var6), ChunkPos.m_45602_(var6))) {
                  var2.add(var6);
               }
            }

            synchronized (var1) {
               LongIterator var10 = var2.iterator();

               while (var10.hasNext()) {
                  long var11 = (Long)var10.next();
                  if (var1.wanted.add(var11)) {
                     var1.real.add(var11);
                  }
               }
            }
         });
      }
   }

   public static void received(LodStream.BuildChunk var0) {
      RemoteBuilds var1 = current;
      if (var1 != null && var1.dimension.equals(var0.dimension())) {
         long var2 = var0.key();
         boolean var4;
         synchronized (var1) {
            var4 = var1.real.remove(var2);
            var1.outstanding.remove(var2);
            if (!var1.relisted.remove(var2)) {
               var1.wanted.remove(var2);
            }

            var1.dirty = true;
         }

         if (var0.data().length != 0) {
            STORER.execute(() -> {
               int var5 = var1.store.importSaved(ChunkPos.m_45592_(var2), ChunkPos.m_45602_(var2), var0.data(), !var4);
               if (var5 < 0) {
                  Multiplayer.LOGGER.warn("SGVK D0258 {} {}", ChunkPos.m_45592_(var2), ChunkPos.m_45602_(var2));
               } else {
                  long var6 = (var4 ? var1.realGot : var1.got).incrementAndGet();
                  if (var4 && (var6 == 1L || var6 % 250L == 0L)) {
                     Multiplayer.LOGGER.info("SGVK D0259 {}", var6);
                  }
               }
            });
         }
      }
   }

   public synchronized String status() {
      return "Builds: "
         + this.got.get()
         + " came ("
         + this.realGot.get()
         + " real terrain), "
         + this.listed.get()
         + " listed, "
         + this.wanted.size()
         + " wanted, "
         + this.outstanding.size()
         + " asked";
   }
}
