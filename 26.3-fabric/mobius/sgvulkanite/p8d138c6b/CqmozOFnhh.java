package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2IntSortedMap;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongRBTreeSet;
import it.unimi.dsi.fastutil.longs.LongSortedSet;

final class CqmozOFnhh implements AutoCloseable {
   final GpuBuffer buffer;
   final int capacity;
   private final Int2IntRBTreeMap fpTmnhCtcu = new Int2IntRBTreeMap();
   private final LongRBTreeSet fdcQhVtoSN = new LongRBTreeSet();
   private int faCglffgop;
   static final int UNIT_BYTES = 8;

   CqmozOFnhh(int var1, int var2) {
      this(newBuffer(var1, var2), var2);
   }

   CqmozOFnhh(GpuBuffer var1, int var2) {
      this.capacity = var2;
      this.buffer = var1;
      this.mZrWKDspDH(0, var2);
   }

   static GpuBuffer newBuffer(int var0, int var1) {
      return RenderSystem.getDevice().createBuffer(() -> "SGVulkanite quads " + var0, 264, var1 * 8L);
   }

   private void mZrWKDspDH(int var1, int var2) {
      this.fpTmnhCtcu.put(var1, var2);
      this.fdcQhVtoSN.add((long)var2 << 32 | var1);
   }

   private void mzXbsZIgIX(int var1, int var2) {
      this.fpTmnhCtcu.remove(var1);
      this.fdcQhVtoSN.remove((long)var2 << 32 | var1);
   }

   int largestFree() {
      return this.fdcQhVtoSN.isEmpty() ? 0 : (int)(this.fdcQhVtoSN.lastLong() >>> 32);
   }

   int allocate(int var1, int var2) {
      if (var2 <= 2) {
         return this.allocate(var1);
      }

      int var3 = var1 + 1 & -2;
      LongBidirectionalIterator var4 = this.fdcQhVtoSN.tailSet((long)var3 << 32).iterator();

      while (var4.hasNext()) {
         long var5 = (Long)var4.next();
         int var7 = (int)(var5 >>> 32);
         int var8 = (int)var5;
         int var9 = var8 + var2 - 1 & -var2;
         if (var9 + var3 <= var8 + var7) {
            this.mzXbsZIgIX(var8, var7);
            if (var9 > var8) {
               this.mZrWKDspDH(var8, var9 - var8);
            }

            if (var8 + var7 > var9 + var3) {
               this.mZrWKDspDH(var9 + var3, var8 + var7 - var9 - var3);
            }

            this.faCglffgop += var3;
            return var9;
         }
      }

      return -1;
   }

   int allocate(int var1) {
      int var2 = var1 + 1 & -2;
      LongSortedSet var3 = this.fdcQhVtoSN.tailSet((long)var2 << 32);
      if (var3.isEmpty()) {
         return -1;
      }

      long var4 = var3.firstLong();
      int var6 = (int)(var4 >>> 32);
      int var7 = (int)var4;
      this.mzXbsZIgIX(var7, var6);
      if (var6 > var2) {
         this.mZrWKDspDH(var7 + var2, var6 - var2);
      }

      this.faCglffgop += var2;
      return var7;
   }

   void release(int var1, int var2) {
      int var3 = var2 + 1 & -2;
      this.faCglffgop -= var3;
      int var4 = var1;
      int var5 = var3;
      Int2IntSortedMap var6 = this.fpTmnhCtcu.headMap(var1);
      if (!var6.isEmpty()) {
         int var7 = var6.lastIntKey();
         int var8 = var6.get(var7);
         if (var7 + var8 == var1) {
            this.mzXbsZIgIX(var7, var8);
            var4 = var7;
            var5 += var8;
         }
      }

      if (this.fpTmnhCtcu.containsKey(var1 + var3)) {
         int var9 = this.fpTmnhCtcu.get(var1 + var3);
         this.mzXbsZIgIX(var1 + var3, var9);
         var5 += var9;
      }

      this.mZrWKDspDH(var4, var5);
   }

   int used() {
      return this.faCglffgop;
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
