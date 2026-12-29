package mobius.sgvulkanite.p9defe60e;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class ChUOfnxTLB {
   private static final Logger fjtNBLIGix = LoggerFactory.getLogger("SGVulkanite");
   private static final int fWYeIJedeD = 24;
   private static final int fhDwFBPIoK = 64;
   private static final int fbdHsIQQhw = 12;
   private static final long fVjsnjcXDL = 3000000000L;
   private static final int fNIiexePmw = 1024;
   static final AtomicLong fvVnNGtLLB = new AtomicLong();
   private final ChUOfnxTLB.NALRCCSpqu builder;
   private final int fBGajUwvcx;
   private final ThreadPoolExecutor fyqIYywFRZ;
   private final ThreadPoolExecutor fIzeWIgJGR;
   private final ThreadPoolExecutor fasdbxUMOM;
   private final Map<Long, Long> fOsJZBwHkX = new ConcurrentHashMap<>();
   private final Map<Long, CEMTNVfhcq.NzHSVLMYBt> built = new ConcurrentHashMap<>();
   private final Set<Long> failed = ConcurrentHashMap.newKeySet();

   ChUOfnxTLB(ChUOfnxTLB.NALRCCSpqu var1, int var2) {
      this.builder = var1;
      this.fBGajUwvcx = var2;
      this.fyqIYywFRZ = mipEUUeyfQ(24, "SGVulkanite tellus far tiles");
      this.fIzeWIgJGR = mipEUUeyfQ(12, "SGVulkanite tellus near tiles");
      this.fasdbxUMOM = new ThreadPoolExecutor(64, 64, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), var0 -> {
         Thread var1x = new Thread(var0, "SGVulkanite tellus fetches");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         return var1x;
      });
      this.fasdbxUMOM.allowCoreThreadTimeOut(true);
   }

   private static ThreadPoolExecutor mipEUUeyfQ(int var0, String var1) {
      ThreadPoolExecutor var2 = new ThreadPoolExecutor(var0, var0, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue<>(), var1x -> {
         Thread var2x = new Thread(var1x, var1);
         var2x.setDaemon(true);
         var2x.setPriority(1);
         return var2x;
      });
      var2.allowCoreThreadTimeOut(true);
      return var2;
   }

   boolean mfGizXspcb(int var1, int var2, int var3) {
      long var4 = CuwVFBfMMU.mREJRjUjvl(Integer.numberOfTrailingZeros(var3), var1, var2);
      return this.built.containsKey(var4) || this.failed.contains(var4);
   }

   boolean mqznnEwiyn(int var1, int var2, int var3, double var4) {
      long var6 = CuwVFBfMMU.mREJRjUjvl(Integer.numberOfTrailingZeros(var3), var1, var2);
      if (!this.built.containsKey(var6) && !this.failed.contains(var6)) {
         if (this.fOsJZBwHkX.put(var6, System.nanoTime()) == null) {
            (var3 < this.fBGajUwvcx ? this.fIzeWIgJGR : this.fyqIYywFRZ).execute(new ChUOfnxTLB.NrLhjJvqzU(var6, var1, var2, var3, var4));
         }

         return false;
      } else {
         return true;
      }
   }

   CEMTNVfhcq.@Nullable NzHSVLMYBt take(int var1, int var2, int var3) {
      long var4 = CuwVFBfMMU.mREJRjUjvl(Integer.numberOfTrailingZeros(var3), var1, var2);
      this.failed.remove(var4);
      return this.built.remove(var4);
   }

   void mxmykNymAw(List<Callable<Object>> var1) {
      try {
         this.fasdbxUMOM.invokeAll(var1);
      } catch (InterruptedException | RejectedExecutionException var3) {
         Thread.currentThread().interrupt();
      }
   }

   void close() {
      this.fasdbxUMOM.shutdownNow();
      this.fyqIYywFRZ.shutdownNow();
      this.fIzeWIgJGR.shutdownNow();
   }

   interface NALRCCSpqu {
      CEMTNVfhcq.@Nullable NzHSVLMYBt build(int var1, int var2, int var3);
   }

   private final class NrLhjJvqzU implements Runnable, Comparable<ChUOfnxTLB.NrLhjJvqzU> {
      private final long faIfsKNheV;
      private final int ftRhnGHQyt;
      private final int fVOJPRBVea;
      private final int focAbeVIip;
      private final double fVKmbqythf;

      NrLhjJvqzU(long nullx, int nullxx, int nullxxx, int nullxxxx, double nullxxxxx) {
         this.faIfsKNheV = nullx;
         this.ftRhnGHQyt = nullxx;
         this.fVOJPRBVea = nullxxx;
         this.focAbeVIip = nullxxxx;
         this.fVKmbqythf = nullxxxxx;
      }

      public int compareTo(ChUOfnxTLB.NrLhjJvqzU var1) {
         return this.focAbeVIip != var1.focAbeVIip ? Integer.compare(this.focAbeVIip, var1.focAbeVIip) : Double.compare(this.fVKmbqythf, var1.fVKmbqythf);
      }

      @Override
      public void run() {
         Long var1 = ChUOfnxTLB.this.fOsJZBwHkX.get(this.faIfsKNheV);
         if (var1 != null && System.nanoTime() - var1 <= 3000000000L) {
            CEMTNVfhcq.NzHSVLMYBt var2 = null;

            try {
               var2 = ChUOfnxTLB.this.builder.build(this.ftRhnGHQyt, this.fVOJPRBVea, this.focAbeVIip);
            } catch (RuntimeException var7) {
               ChUOfnxTLB.fjtNBLIGix.warn("SGVulkanite could not work out a tellus tile", var7);
            } finally {
               ChUOfnxTLB.fvVnNGtLLB.incrementAndGet();
               if (var2 != null) {
                  if (ChUOfnxTLB.this.built.size() > 1024) {
                     ChUOfnxTLB.this.built.clear();
                  }

                  ChUOfnxTLB.this.built.put(this.faIfsKNheV, var2);
               } else if (!Thread.currentThread().isInterrupted()) {
                  if (ChUOfnxTLB.this.failed.size() > 1024) {
                     ChUOfnxTLB.this.failed.clear();
                  }

                  ChUOfnxTLB.this.failed.add(this.faIfsKNheV);
               }

               ChUOfnxTLB.this.fOsJZBwHkX.remove(this.faIfsKNheV);
            }
         } else {
            ChUOfnxTLB.this.fOsJZBwHkX.remove(this.faIfsKNheV);
         }
      }
   }
}
