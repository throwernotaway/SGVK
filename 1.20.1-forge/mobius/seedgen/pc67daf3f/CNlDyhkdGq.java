package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class CNlDyhkdGq {
   private static final int fIqScROoMc = 8192;
   private final ConcurrentHashMap<Long, int[]> faRjVCsdUG = new ConcurrentHashMap<>();
   private final ConcurrentLinkedQueue<Long> fTTIxlZlyo = new ConcurrentLinkedQueue<>();
   private volatile int foFgFerWPp;
   private static final int fIJkUUCFpf = 4096;
   private final AtomicReferenceArray<CNlDyhkdGq.NxCopGEikl> feTGAhqmeo = new AtomicReferenceArray<>(4096);
   private volatile boolean fTyaseSFqf;

   static long mNEuLqrnoK(int var0, int var1) {
      return HashCommon.mix((long)var0 << 32 | var1 & 4294967295L);
   }

   public boolean mZWvkNfYuz(int var1, int var2) {
      return this.faRjVCsdUG.containsKey(mNEuLqrnoK(var1, var2));
   }

   void mCjTjJrKdV(int var1, int var2, int[] var3) {
      long var4 = mNEuLqrnoK(var1, var2);
      this.fTyaseSFqf = true;
      boolean var6 = this.faRjVCsdUG.put(var4, var3) == null;
      this.foFgFerWPp++;
      if (var6) {
         this.fTTIxlZlyo.add(var4);

         while (this.faRjVCsdUG.size() > 8192) {
            Long var7 = this.fTTIxlZlyo.poll();
            if (var7 == null) {
               break;
            }

            this.faRjVCsdUG.remove(var7);
         }
      }
   }

   int get(int var1, int var2) {
      if (!this.fTyaseSFqf) {
         return Integer.MIN_VALUE;
      }

      long var3 = mNEuLqrnoK(var1 >> 5, var2 >> 5);
      int var5 = (int)var3 & 4095;
      CNlDyhkdGq.NxCopGEikl var6 = this.feTGAhqmeo.getOpaque(var5);
      int[] var7;
      if (var6 != null && var6.key == var3 && (var6.heights != null || var6.puts == this.foFgFerWPp)) {
         var7 = var6.heights;
         if (var7 == null) {
            return Integer.MIN_VALUE;
         }
      } else {
         int var8 = this.foFgFerWPp;
         var7 = this.faRjVCsdUG.get(var3);
         this.feTGAhqmeo.setOpaque(var5, new CNlDyhkdGq.NxCopGEikl(var3, var7, var8));
         if (var7 == null) {
            return Integer.MIN_VALUE;
         }
      }

      return var7[(var2 & 31) << 5 | var1 & 31];
   }

   private record NxCopGEikl(long key, int[] heights, int puts) {
   }
}
