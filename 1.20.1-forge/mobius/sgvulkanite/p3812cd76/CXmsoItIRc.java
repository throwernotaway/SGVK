package mobius.sgvulkanite.p3812cd76;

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
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class CXmsoItIRc {
   private static final Logger feXUleYknk = LoggerFactory.getLogger("SGVulkanite");
   private static final int fBvJQTgAmL = 24;
   private static final int fvhHornZeZ = 64;
   private static final int fBtocxejGt = 12;
   private static final long fDzmOMplwD = 3000000000L;
   private static final int fPUkaJkjfi = 1024;
   static final AtomicLong fzOpNeICZa = new AtomicLong();
   private final CXmsoItIRc.NHLYAwbrnT builder;
   private final int fNlQNkEBrx;
   private final ThreadPoolExecutor fINKSoAseT;
   private final ThreadPoolExecutor fglkkDRbTf;
   private final ThreadPoolExecutor fDvHrejDJO;
   private final Map<Long, Long> fyMLeMlpwn = new ConcurrentHashMap<>();
   private final Map<Long, CCRphoHVgo.NKppKJwlVn> built = new ConcurrentHashMap<>();
   private final Set<Long> fXusHwupvd = ConcurrentHashMap.newKeySet();

   CXmsoItIRc(CXmsoItIRc.NHLYAwbrnT var1, int var2) {
      this.builder = var1;
      this.fNlQNkEBrx = var2;
      this.fINKSoAseT = mMmmWgCPas(24, "SGVulkanite tellus far tiles");
      this.fglkkDRbTf = mMmmWgCPas(12, "SGVulkanite tellus near tiles");
      this.fDvHrejDJO = new ThreadPoolExecutor(64, 64, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), var0 -> {
         Thread var1x = new Thread(var0, "SGVulkanite tellus fetches");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         return var1x;
      });
      this.fDvHrejDJO.allowCoreThreadTimeOut(true);
   }

   private static ThreadPoolExecutor mMmmWgCPas(int var0, String var1) {
      ThreadPoolExecutor var2 = new ThreadPoolExecutor(var0, var0, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue<>(), var1x -> {
         Thread var2x = new Thread(var1x, var1);
         var2x.setDaemon(true);
         var2x.setPriority(1);
         return var2x;
      });
      var2.allowCoreThreadTimeOut(true);
      return var2;
   }

   boolean myRPVnKUgl(int var1, int var2, int var3) {
      long var4 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      return this.built.containsKey(var4) || this.fXusHwupvd.contains(var4);
   }

   boolean mLquIEEfrK(int var1, int var2, int var3, double var4) {
      long var6 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      if (!this.built.containsKey(var6) && !this.fXusHwupvd.contains(var6)) {
         if (this.fyMLeMlpwn.put(var6, System.nanoTime()) == null) {
            (var3 < this.fNlQNkEBrx ? this.fglkkDRbTf : this.fINKSoAseT).execute(new CXmsoItIRc.NwYoOAeONC(var6, var1, var2, var3, var4));
         }

         return false;
      } else {
         return true;
      }
   }

   CCRphoHVgo.@Nullable NKppKJwlVn take(int var1, int var2, int var3) {
      long var4 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      this.fXusHwupvd.remove(var4);
      return this.built.remove(var4);
   }

   void mzoqWJqbVv(List<Callable<Object>> var1) {
      try {
         this.fDvHrejDJO.invokeAll(var1);
      } catch (InterruptedException | RejectedExecutionException var3) {
         Thread.currentThread().interrupt();
      }
   }

   void close() {
      this.fDvHrejDJO.shutdownNow();
      this.fINKSoAseT.shutdownNow();
      this.fglkkDRbTf.shutdownNow();
   }

   interface NHLYAwbrnT {
      CCRphoHVgo.@Nullable NKppKJwlVn build(int var1, int var2, int var3);
   }

   private final class NwYoOAeONC implements Runnable, Comparable<CXmsoItIRc.NwYoOAeONC> {
      private final long frAgnAVuPt;
      private final int fytVpMqtki;
      private final int fQPwxFQZiz;
      private final int fykpHfyJkw;
      private final double fwRNOzdcfc;

      NwYoOAeONC(long var2, int var4, int var5, int var6, double var7) {
         this.frAgnAVuPt = var2;
         this.fytVpMqtki = var4;
         this.fQPwxFQZiz = var5;
         this.fykpHfyJkw = var6;
         this.fwRNOzdcfc = var7;
      }

      public int compareTo(CXmsoItIRc.NwYoOAeONC var1) {
         return this.fykpHfyJkw != var1.fykpHfyJkw ? Integer.compare(this.fykpHfyJkw, var1.fykpHfyJkw) : Double.compare(this.fwRNOzdcfc, var1.fwRNOzdcfc);
      }

      @Override
      public void run() {
         Long var1 = CXmsoItIRc.this.fyMLeMlpwn.get(this.frAgnAVuPt);
         if (var1 != null && System.nanoTime() - var1 <= 3000000000L) {
            CCRphoHVgo.NKppKJwlVn var2 = null;

            try {
               var2 = CXmsoItIRc.this.builder.build(this.fytVpMqtki, this.fQPwxFQZiz, this.fykpHfyJkw);
            } catch (RuntimeException var7) {
               CXmsoItIRc.feXUleYknk.warn("SGVulkanite could not work out a tellus tile", var7);
            } finally {
               CXmsoItIRc.fzOpNeICZa.incrementAndGet();
               if (var2 != null) {
                  if (CXmsoItIRc.this.built.size() > 1024) {
                     CXmsoItIRc.this.built.clear();
                  }

                  CXmsoItIRc.this.built.put(this.frAgnAVuPt, var2);
               } else if (!Thread.currentThread().isInterrupted()) {
                  if (CXmsoItIRc.this.fXusHwupvd.size() > 1024) {
                     CXmsoItIRc.this.fXusHwupvd.clear();
                  }

                  CXmsoItIRc.this.fXusHwupvd.add(this.frAgnAVuPt);
               }

               CXmsoItIRc.this.fyMLeMlpwn.remove(this.frAgnAVuPt);
            }
         } else {
            CXmsoItIRc.this.fyMLeMlpwn.remove(this.frAgnAVuPt);
         }
      }
   }
}
