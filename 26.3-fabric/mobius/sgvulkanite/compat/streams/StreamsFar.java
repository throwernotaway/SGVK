package mobius.sgvulkanite.compat.streams;

import dev.reflowing.api.v1.LakeRef;
import dev.reflowing.api.v1.PlateRef;
import dev.reflowing.api.v1.Plates;
import dev.reflowing.api.v1.Reflowing;
import dev.reflowing.api.v1.StreamPlan;
import dev.reflowing.api.v1.Streams;
import dev.reflowing.api.v1.Waters;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;
import mobius.seedgen.p3e22e553.CoAFRdkcPM;
import mobius.seedgen.p3e22e553.CoAFRdkcPM.NpsGukxrKq;
import net.minecraft.server.MinecraftServer;
import org.slf4j.LoggerFactory;

final class StreamsFar implements NpsGukxrKq {
   private static final int MAX_STRIDE = Integer.getInteger("sgvulkanite.streamsmaxstride", 8);
   private final LongAdder asked = new LongAdder();
   private final LongAdder carved = new LongAdder();
   private final LongAdder waitedNanos = new LongAdder();
   private final LongAdder later = new LongAdder();
   private final LongAdder spentNanos = new LongAdder();
   private final Plates plates;
   private final Streams streams;
   private final double reach;
   private final double bank;
   private final ThreadLocal<StreamsFar.Cell> cells = ThreadLocal.withInitial(StreamsFar.Cell::new);
   private final ConcurrentHashMap<List<PlateRef>, CompletableFuture<Void>> building = new ConcurrentHashMap<>();
   private final Set<List<PlateRef>> failed = ConcurrentHashMap.newKeySet();
   private static volatile StreamsFar current;

   StreamsFar(Waters var1) {
      this.plates = var1.plates();
      this.streams = var1.streams();
      this.reach = var1.shape().maxWidth() + var1.shape().bankWidth() + 2.0;
      this.bank = var1.shape().bankWidth();
   }

   public long at(int var1, int var2, int var3) {
      if (var3 > MAX_STRIDE) {
         return Long.MIN_VALUE;
      }

      this.asked.increment();
      long var4 = System.nanoTime();

      try {
         return this.plan(var1, var2, var3);
      } finally {
         this.spentNanos.add(System.nanoTime() - var4);
      }
   }

   private long plan(int var1, int var2, int var3) {
      StreamsFar.Cell var4 = this.cells.get();
      long var5 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
      if (var4.key != var5) {
         var4.key = var5;
         var4.near = this.plates.near((var1 & -16) + 8, (var2 & -16) + 8, this.reach + 12.0);
         var4.ready = this.plates.ready(var4.near);
      }

      if (!var4.ready) {
         var4.ready = this.plates.ready(var4.near);
      }

      if (!var4.ready) {
         long var16 = System.nanoTime();
         List var17 = List.of(var4.near);
         if (this.failed.contains(var17)) {
            return Long.MIN_VALUE;
         }

         CompletableFuture var18 = this.building.computeIfAbsent(var17, var1x -> {
            CompletableFuture var2x = this.plates.whenReady(var1x.toArray(new PlateRef[0]));
            var2x.whenComplete((var2xx, var3x) -> {
               if (var3x != null && this.failed.size() < 4096) {
                  this.failed.add((List<PlateRef>)var1x);
               }

               this.building.remove(var1x);
            });
            return var2x;
         });
         this.waitedNanos.add(System.nanoTime() - var16);
         this.later.increment();
         CoAFRdkcPM.mLOkPdfMXW(var18);
         return Long.MIN_VALUE;
      } else {
         PlateRef[] var7 = var4.near;
         int var8 = Integer.MAX_VALUE;
         int var9 = Integer.MIN_VALUE;
         StreamPlan var10 = null;

         for (PlateRef var14 : var7) {
            StreamPlan var15 = this.streams.planWithin(var14, var1, var2);
            if (!var15.none() && (var15.inChannel() || var15.inCorridor()) && (var10 == null || var15.distance() < var10.distance())) {
               var10 = var15;
            }
         }

         double var19 = var3 > 1 ? var3 * 0.5 : 0.0;
         if (var10 != null) {
            if (var10.inChannel() && var10.distance() + var19 <= var10.width() + 0.5) {
               var8 = var10.bedY();
               var9 = var10.waterSurfaceY();
            } else if (var10.inChannel() || var10.distance() + var19 <= var10.width() + this.bank + 0.5) {
               var8 = var10.waterSurfaceY();
            }
         }

         LakeRef var20 = this.streams.lakeAt(var7, var1, var2);
         if (var20 != null) {
            var9 = Math.max(var9, var20.level());
            var8 = Math.min(var8, var20.level() - 2);
         }

         if (var8 == Integer.MAX_VALUE && var9 == Integer.MIN_VALUE) {
            return Long.MIN_VALUE;
         }

         this.carved.increment();
         return CoAFRdkcPM.mXTtuSjVNI(var8, var9);
      }
   }

   static void serverStopping(MinecraftServer var0) {
      StreamsFar var1 = current;
      if (var1 != null) {
         LoggerFactory.getLogger("SGVulkanite")
            .info(
               "SGVK D0097 {} {} {} {} {} {}",
               new Object[]{
                  var1.asked.sum(),
                  var1.carved.sum(),
                  var1.later.sum(),
                  var1.waitedNanos.sum() / 1000000L,
                  var1.spentNanos.sum() / 1000000L,
                  var1.spentNanos.sum() / Math.max(1L, var1.asked.sum())
               }
            );
         CoAFRdkcPM.clear(var1);
         current = null;
      }
   }

   static void serverStarted(MinecraftServer var0) {
      if (Reflowing.api().streamsCarved()) {
         Waters var1 = Reflowing.api().waters(var0.overworld());
         if (var1 == null) {
            var1 = Reflowing.api().watersFor(var0.overworld());
         }

         if (var1 != null) {
            current = new StreamsFar(var1);
            CoAFRdkcPM.mGTRzUJfsx(current, var0.overworld().getSeed());
         }
      }
   }

   private static final class Cell {
      long key = Long.MIN_VALUE;
      PlateRef[] near;
      boolean ready;
   }
}
