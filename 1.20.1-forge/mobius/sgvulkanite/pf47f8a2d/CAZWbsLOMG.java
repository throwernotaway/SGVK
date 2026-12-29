package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import org.jspecify.annotations.Nullable;

public abstract class CAZWbsLOMG implements Runnable {
   protected final String what;
   protected final CmNqIqOPFR store;
   protected final int minY;
   protected final int maxY;
   private final @Nullable Path marker;
   protected volatile CAZWbsLOMG.Phase phase = CAZWbsLOMG.Phase.READING;
   protected volatile long done;
   protected volatile long total = 1L;
   protected final AtomicInteger imported = new AtomicInteger();
   protected final AtomicInteger kept = new AtomicInteger();
   protected final AtomicInteger skipped = new AtomicInteger();
   private volatile @Nullable String error;
   protected volatile boolean cancelled;
   private volatile int flkuiBJNBs;
   private volatile int fcodFqcJDH;

   protected CAZWbsLOMG(String var1, CmNqIqOPFR var2, int var3, int var4, @Nullable Path var5) {
      this.what = var1;
      this.store = var2;
      this.minY = var3;
      this.maxY = var4;
      this.marker = var5;
   }

   public String what() {
      return this.what;
   }

   public void cancel() {
      this.cancelled = true;
   }

   public void around(int var1, int var2) {
      this.flkuiBJNBs = var1;
      this.fcodFqcJDH = var2;
   }

   protected int centerX() {
      return this.flkuiBJNBs;
   }

   protected int centerZ() {
      return this.fcodFqcJDH;
   }

   protected long regionDistance(int var1, int var2) {
      long var3 = var1 - Math.floorDiv(this.flkuiBJNBs, 512);
      long var5 = var2 - Math.floorDiv(this.fcodFqcJDH, 512);
      return var3 * var3 + var5 * var5;
   }

   protected void nearestFirst(List<Path> var1, Function<Path, int[]> var2) {
      var1.sort(Comparator.comparingLong(var2x -> {
         int[] var3 = (int[])var2.apply(var2x);
         return this.regionDistance(var3[0], var3[1]);
      }));
   }

   public boolean importedBefore() {
      return this.marker != null && Files.exists(this.marker);
   }

   public long importedAt() {
      try {
         return this.marker != null && Files.exists(this.marker) ? Files.getLastModifiedTime(this.marker).toMillis() : 0L;
      } catch (IOException var2) {
         return 0L;
      }
   }

   public CAZWbsLOMG.Phase phase() {
      return this.phase;
   }

   public boolean running() {
      return this.phase == CAZWbsLOMG.Phase.READING || this.phase == CAZWbsLOMG.Phase.BUILDING;
   }

   public int imported() {
      return this.imported.get();
   }

   public String status() {
      String var1 = String.format(Locale.ROOT, "%,d chunks imported, %,d explored here already", this.imported.get(), this.kept.get())
         + (this.skipped.get() > 0 ? String.format(Locale.ROOT, ", %,d broken parts skipped", this.skipped.get()) : "");

      return this.what + ": " + switch (this.phase) {
         case READING -> String.format(Locale.ROOT, "%s %d%%", this.reading(), this.mKsBcOgwFB());
         case BUILDING -> String.format(Locale.ROOT, "building chunks %d%% (%s)", this.mKsBcOgwFB(), var1);
         case DONE -> "done, " + var1;
         case CANCELLED -> String.format(Locale.ROOT, "cancelled, %,d chunks imported so far", this.imported.get());
         case FAILED -> "failed: " + this.error;
      };
   }

   protected String reading() {
      return "reading";
   }

   private int mKsBcOgwFB() {
      return (int)Math.min(100L, this.done * 100L / Math.max(1L, this.total));
   }

   protected void put(CmNqIqOPFR.NMRKGEREJC var1) {
      this.put(var1, false);
   }

   protected void put(CmNqIqOPFR.NMRKGEREJC var1, boolean var2) {
      (this.store.importChunk(var1, var2) ? this.imported : this.kept).incrementAndGet();
   }

   @Override
   public final void run() {
      long var1 = System.nanoTime();

      try {
         this.work();
         if (this.cancelled) {
            this.phase = CAZWbsLOMG.Phase.CANCELLED;
         } else {
            this.phase = CAZWbsLOMG.Phase.DONE;
            if (this.marker != null) {
               Files.createDirectories(this.marker.getParent());
               Files.writeString(this.marker, this.status());
            }
         }

         SGVulkanite.LOGGER.info("SGVK D0225 {} {}", this.status(), (System.nanoTime() - var1) / 1000000000L);
      } catch (IOException | RuntimeException | OutOfMemoryError var7) {
         this.error = var7.getMessage() == null ? var7.toString() : var7.getMessage();
         this.phase = CAZWbsLOMG.Phase.FAILED;
         SGVulkanite.LOGGER.warn("SGVK D0226 {}", this.what, var7);
      } finally {
         this.cleanup();
      }
   }

   protected abstract void work() throws IOException;

   protected void cleanup() {
   }

   protected static ForkJoinPool pool(String var0) {
      int var1 = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 4));
      return new ForkJoinPool(var1, var1x -> {
         ForkJoinWorkerThread var2 = ForkJoinPool.defaultForkJoinWorkerThreadFactory.newThread(var1x);
         var2.setName(var0);
         var2.setDaemon(true);
         var2.setPriority(1);
         return var2;
      }, null, false);
   }

   public static final class NElhqdaDmD extends CAZWbsLOMG {
      private final CAZWbsLOMG.NlEfxitcSZ fLbovXSDue;
      private final @Nullable Runnable after;
      private volatile List<CAZWbsLOMG> fZwIqnuYBr = List.of();
      private volatile @Nullable CAZWbsLOMG current;
      private int fiCpRjQkRE;
      private int fcXkzIGwce;

      public NElhqdaDmD(String var1, CmNqIqOPFR var2, int var3, int var4, @Nullable Path var5, CAZWbsLOMG.NlEfxitcSZ var6, @Nullable Runnable var7) {
         super(var1, var2, var3, var4, var5);
         this.fLbovXSDue = var6;
         this.after = var7;
      }

      @Override
      protected String reading() {
         return "looking through it";
      }

      @Override
      public void around(int var1, int var2) {
         super.around(var1, var2);
         this.fiCpRjQkRE = var1;
         this.fcXkzIGwce = var2;
      }

      @Override
      public void cancel() {
         super.cancel();
         CAZWbsLOMG var1 = this.current;
         if (var1 != null) {
            var1.cancel();
         }
      }

      @Override
      public int imported() {
         return this.fZwIqnuYBr.stream().mapToInt(CAZWbsLOMG::imported).sum();
      }

      @Override
      public String status() {
         CAZWbsLOMG var1 = this.current;
         if (this.phase != CAZWbsLOMG.Phase.FAILED && (var1 != null || this.phase != CAZWbsLOMG.Phase.READING)) {
            if (this.phase != CAZWbsLOMG.Phase.READING && this.phase != CAZWbsLOMG.Phase.BUILDING) {
               StringBuilder var2 = new StringBuilder(this.what).append(": ").append(this.phase == CAZWbsLOMG.Phase.CANCELLED ? "cancelled" : "done");
               if (this.fZwIqnuYBr.isEmpty()) {
                  var2.append(", nothing to import for this dimension in there");
               }

               for (CAZWbsLOMG var4 : this.fZwIqnuYBr) {
                  var2.append(" | ").append(var4.status());
               }

               return var2.toString();
            } else {
               return this.what + " (" + (this.fZwIqnuYBr.indexOf(var1) + 1) + "/" + this.fZwIqnuYBr.size() + ") " + var1.status();
            }
         } else {
            return super.status();
         }
      }

      @Override
      protected void work() throws IOException {
         this.fZwIqnuYBr = List.copyOf(this.fLbovXSDue.plan());

         for (CAZWbsLOMG var2 : this.fZwIqnuYBr) {
            if (this.cancelled) {
               return;
            }

            this.current = var2;
            this.phase = CAZWbsLOMG.Phase.BUILDING;
            var2.around(this.fiCpRjQkRE, this.fcXkzIGwce);
            var2.run();
         }
      }

      @Override
      protected void cleanup() {
         if (this.after != null) {
            this.after.run();
         }
      }
   }

   public interface NlEfxitcSZ {
      List<CAZWbsLOMG> plan() throws IOException;
   }

   public enum Phase {
      READING,
      BUILDING,
      DONE,
      FAILED,
      CANCELLED;
   }
}
