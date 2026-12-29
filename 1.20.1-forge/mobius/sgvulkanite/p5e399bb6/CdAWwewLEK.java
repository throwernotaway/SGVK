package mobius.sgvulkanite.p5e399bb6;

import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2IntSortedMap;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongRBTreeSet;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;

final class CdAWwewLEK implements AutoCloseable {
   final CmVZzDmnyo buffer;
   final int capacity;
   private final Int2IntRBTreeMap fCwjbJbQUU = new Int2IntRBTreeMap();
   private final LongRBTreeSet fabLMeflql = new LongRBTreeSet();
   private int ftVqwvpxyi;
   static final int UNIT_BYTES = 8;

   CdAWwewLEK(int var1, int var2) {
      this.capacity = var2;
      this.buffer = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite quads " + var1, 264, var2 * 8L);
      this.mFLWDPPMcD(0, var2);
   }

   private void mFLWDPPMcD(int var1, int var2) {
      this.fCwjbJbQUU.put(var1, var2);
      this.fabLMeflql.add((long)var2 << 32 | var1);
   }

   private void mlrwWAdBkM(int var1, int var2) {
      this.fCwjbJbQUU.remove(var1);
      this.fabLMeflql.remove((long)var2 << 32 | var1);
   }

   int largestFree() {
      return this.fabLMeflql.isEmpty() ? 0 : (int)(this.fabLMeflql.lastLong() >>> 32);
   }

   int allocate(int var1, int var2) {
      if (var2 <= 2) {
         return this.allocate(var1);
      }

      int var3 = var1 + 1 & -2;
      LongBidirectionalIterator var4 = this.fabLMeflql.tailSet((long)var3 << 32).iterator();

      while (var4.hasNext()) {
         long var5 = (Long)var4.next();
         int var7 = (int)(var5 >>> 32);
         int var8 = (int)var5;
         int var9 = var8 + var2 - 1 & -var2;
         if (var9 + var3 <= var8 + var7) {
            this.mlrwWAdBkM(var8, var7);
            if (var9 > var8) {
               this.mFLWDPPMcD(var8, var9 - var8);
            }

            if (var8 + var7 > var9 + var3) {
               this.mFLWDPPMcD(var9 + var3, var8 + var7 - var9 - var3);
            }

            this.ftVqwvpxyi += var3;
            return var9;
         }
      }

      return -1;
   }

   int allocate(int var1) {
      int var2 = var1 + 1 & -2;
      LongSortedSet var3 = this.fabLMeflql.tailSet((long)var2 << 32);
      if (var3.isEmpty()) {
         return -1;
      }

      long var4 = var3.firstLong();
      int var6 = (int)(var4 >>> 32);
      int var7 = (int)var4;
      this.mlrwWAdBkM(var7, var6);
      if (var6 > var2) {
         this.mFLWDPPMcD(var7 + var2, var6 - var2);
      }

      this.ftVqwvpxyi += var2;
      return var7;
   }

   void release(int var1, int var2) {
      int var3 = var2 + 1 & -2;
      this.ftVqwvpxyi -= var3;
      int var4 = var1;
      int var5 = var3;
      Int2IntSortedMap var6 = this.fCwjbJbQUU.headMap(var1);
      if (!var6.isEmpty()) {
         int var7 = var6.lastIntKey();
         int var8 = var6.get(var7);
         if (var7 + var8 == var1) {
            this.mlrwWAdBkM(var7, var8);
            var4 = var7;
            var5 += var8;
         }
      }

      if (this.fCwjbJbQUU.containsKey(var1 + var3)) {
         int var9 = this.fCwjbJbQUU.get(var1 + var3);
         this.mlrwWAdBkM(var1 + var3, var9);
         var5 += var9;
      }

      this.mFLWDPPMcD(var4, var5);
   }

   int used() {
      return this.ftVqwvpxyi;
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
