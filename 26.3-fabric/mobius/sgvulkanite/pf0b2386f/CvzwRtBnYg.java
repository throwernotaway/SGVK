package mobius.sgvulkanite.pf0b2386f;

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
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import org.jspecify.annotations.Nullable;

public abstract class CvzwRtBnYg implements Runnable {
   protected final String what;
   protected final CMgnelgVHr store;
   protected final int minY;
   protected final int maxY;
   private final @Nullable Path marker;
   protected volatile CvzwRtBnYg.Phase phase = CvzwRtBnYg.Phase.READING;
   protected volatile long done;
   protected volatile long total = 1L;
   protected final AtomicInteger imported = new AtomicInteger();
   protected final AtomicInteger kept = new AtomicInteger();
   protected final AtomicInteger skipped = new AtomicInteger();
   private volatile @Nullable String error;
   protected volatile boolean cancelled;
   private volatile int fzTYmseckn;
   private volatile int foJrogoKOn;

   protected CvzwRtBnYg(String var1, CMgnelgVHr var2, int var3, int var4, @Nullable Path var5) {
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
      this.fzTYmseckn = var1;
      this.foJrogoKOn = var2;
   }

   protected int centerX() {
      return this.fzTYmseckn;
   }

   protected int centerZ() {
      return this.foJrogoKOn;
   }

   protected long regionDistance(int var1, int var2) {
      long var3 = var1 - Math.floorDiv(this.fzTYmseckn, 512);
      long var5 = var2 - Math.floorDiv(this.foJrogoKOn, 512);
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

   public CvzwRtBnYg.Phase phase() {
      return this.phase;
   }

   public boolean running() {
      return this.phase == CvzwRtBnYg.Phase.READING || this.phase == CvzwRtBnYg.Phase.BUILDING;
   }

   public int imported() {
      return this.imported.get();
   }

   public String status() {
      String var1 = String.format(Locale.ROOT, "%,d chunks imported, %,d explored here already", this.imported.get(), this.kept.get())
         + (this.skipped.get() > 0 ? String.format(Locale.ROOT, ", %,d broken parts skipped", this.skipped.get()) : "");

      return this.what + ": " + switch (this.phase) {
         case READING -> String.format(Locale.ROOT, "%s %d%%", this.reading(), this.mjXFhaVZHb());
         case BUILDING -> String.format(Locale.ROOT, "building chunks %d%% (%s)", this.mjXFhaVZHb(), var1);
         case DONE -> "done, " + var1;
         case FAILED -> "failed: " + this.error;
         case CANCELLED -> String.format(Locale.ROOT, "cancelled, %,d chunks imported so far", this.imported.get());
      };
   }

   protected String reading() {
      return "reading";
   }

   private int mjXFhaVZHb() {
      return (int)Math.min(100L, this.done * 100L / Math.max(1L, this.total));
   }

   protected void put(CMgnelgVHr.NywoeAbelY var1) {
      this.put(var1, false);
   }

   protected void put(CMgnelgVHr.NywoeAbelY var1, boolean var2) {
      (this.store.importChunk(var1, var2) ? this.imported : this.kept).incrementAndGet();
   }

   @Override
   public final void run() {
      long var1 = System.nanoTime();

      try {
         this.work();
         if (this.cancelled) {
            this.phase = CvzwRtBnYg.Phase.CANCELLED;
         } else {
            this.phase = CvzwRtBnYg.Phase.DONE;
            if (this.marker != null) {
               Files.createDirectories(this.marker.getParent());
               Files.writeString(this.marker, this.status());
            }
         }

         SGVulkanite.LOGGER.info("SGVK D0227 {} {}", this.status(), (System.nanoTime() - var1) / 1000000000L);
      } catch (IOException | RuntimeException | OutOfMemoryError var7) {
         this.error = var7.getMessage() == null ? var7.toString() : var7.getMessage();
         this.phase = CvzwRtBnYg.Phase.FAILED;
         SGVulkanite.LOGGER.warn("SGVK D0228 {}", this.what, var7);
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

   public static final class NMahDyhwiD extends CvzwRtBnYg {
      private final CvzwRtBnYg.NcmEziltgc fjOGWMGzxC;
      private final @Nullable Runnable after;
      private volatile List<CvzwRtBnYg> fpQHnyinKM = List.of();
      private volatile @Nullable CvzwRtBnYg current;
      private int fPmpKAEEIF;
      private int fxfZlITNMZ;

      public NMahDyhwiD(String var1, CMgnelgVHr var2, int var3, int var4, @Nullable Path var5, CvzwRtBnYg.NcmEziltgc var6, @Nullable Runnable var7) {
         super(var1, var2, var3, var4, var5);
         this.fjOGWMGzxC = var6;
         this.after = var7;
      }

      @Override
      protected String reading() {
         return "looking through it";
      }

      @Override
      public void around(int var1, int var2) {
         super.around(var1, var2);
         this.fPmpKAEEIF = var1;
         this.fxfZlITNMZ = var2;
      }

      @Override
      public void cancel() {
         super.cancel();
         CvzwRtBnYg var1 = this.current;
         if (var1 != null) {
            var1.cancel();
         }
      }

      @Override
      public int imported() {
         return this.fpQHnyinKM.stream().mapToInt(CvzwRtBnYg::imported).sum();
      }

      @Override
      public String status() {
         CvzwRtBnYg var1 = this.current;
         if (this.phase != CvzwRtBnYg.Phase.FAILED && (var1 != null || this.phase != CvzwRtBnYg.Phase.READING)) {
            if (this.phase != CvzwRtBnYg.Phase.READING && this.phase != CvzwRtBnYg.Phase.BUILDING) {
               StringBuilder var2 = new StringBuilder(this.what).append(": ").append(this.phase == CvzwRtBnYg.Phase.CANCELLED ? "cancelled" : "done");
               if (this.fpQHnyinKM.isEmpty()) {
                  var2.append(", nothing to import for this dimension in there");
               }

               for (CvzwRtBnYg var4 : this.fpQHnyinKM) {
                  var2.append(" | ").append(var4.status());
               }

               return var2.toString();
            } else {
               return this.what + " (" + (this.fpQHnyinKM.indexOf(var1) + 1) + "/" + this.fpQHnyinKM.size() + ") " + var1.status();
            }
         } else {
            return super.status();
         }
      }

      @Override
      protected void work() throws IOException {
         this.fpQHnyinKM = List.copyOf(this.fjOGWMGzxC.plan());

         for (CvzwRtBnYg var2 : this.fpQHnyinKM) {
            if (this.cancelled) {
               return;
            }

            this.current = var2;
            this.phase = CvzwRtBnYg.Phase.BUILDING;
            var2.around(this.fPmpKAEEIF, this.fxfZlITNMZ);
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

   public interface NcmEziltgc {
      List<CvzwRtBnYg> plan() throws IOException;
   }

   public enum Phase {
      READING,
      BUILDING,
      DONE,
      FAILED,
      CANCELLED;
   }
}
