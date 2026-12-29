package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class CmdfOdOidF {
   private static final int fEbfsmAkaA = 8192;
   private final ConcurrentHashMap<Long, int[]> fZZMwlnVXw = new ConcurrentHashMap<>();
   private final ConcurrentLinkedQueue<Long> fJSExBKuAW = new ConcurrentLinkedQueue<>();
   private volatile int fVQpOcnoGy;
   private static final int fukTrrxYHS = 4096;
   private final AtomicReferenceArray<CmdfOdOidF.NTHPPBZIQA> fMPSeWGfft = new AtomicReferenceArray<>(4096);
   private volatile boolean fXQlvfLpGV;

   static long mprjTLQmZL(int var0, int var1) {
      return HashCommon.mix((long)var0 << 32 | var1 & 4294967295L);
   }

   public boolean mKZodjHdPC(int var1, int var2) {
      return this.fZZMwlnVXw.containsKey(mprjTLQmZL(var1, var2));
   }

   void mDIPPeuKgM(int var1, int var2, int[] var3) {
      long var4 = mprjTLQmZL(var1, var2);
      this.fXQlvfLpGV = true;
      boolean var6 = this.fZZMwlnVXw.put(var4, var3) == null;
      this.fVQpOcnoGy++;
      if (var6) {
         this.fJSExBKuAW.add(var4);

         while (this.fZZMwlnVXw.size() > 8192) {
            Long var7 = this.fJSExBKuAW.poll();
            if (var7 == null) {
               break;
            }

            this.fZZMwlnVXw.remove(var7);
         }
      }
   }

   int get(int var1, int var2) {
      if (!this.fXQlvfLpGV) {
         return Integer.MIN_VALUE;
      }

      long var3 = mprjTLQmZL(var1 >> 5, var2 >> 5);
      int var5 = (int)var3 & 4095;
      CmdfOdOidF.NTHPPBZIQA var6 = this.fMPSeWGfft.getOpaque(var5);
      int[] var7;
      if (var6 != null && var6.key == var3 && (var6.heights != null || var6.puts == this.fVQpOcnoGy)) {
         var7 = var6.heights;
         if (var7 == null) {
            return Integer.MIN_VALUE;
         }
      } else {
         int var8 = this.fVQpOcnoGy;
         var7 = this.fZZMwlnVXw.get(var3);
         this.fMPSeWGfft.setOpaque(var5, new CmdfOdOidF.NTHPPBZIQA(var3, var7, var8));
         if (var7 == null) {
            return Integer.MIN_VALUE;
         }
      }

      return var7[(var2 & 31) << 5 | var1 & 31];
   }

   private record NTHPPBZIQA(long key, int[] heights, int puts) {
   }
}
