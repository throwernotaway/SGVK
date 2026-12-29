package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;

final class TileMasks implements AutoCloseable {
   static final int SIZE = 4096;
   private static final int MAX_PROBE = 32;
   final GpuBuffer buffer;
   private final int[] table = new int[16384];
   private final Long2IntOpenHashMap current = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap currentStarts = new Long2IntOpenHashMap();
   private boolean dirty = true;

   TileMasks() {
      this.buffer = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite tile masks", 264, 65536L);
   }

   static int bucket(int var0, int var1, int var2) {
      return (var1 * 73856093 ^ var2 * 19349663 ^ var0 * 83492791) & 4095;
   }

   boolean set(Long2IntMap var1, Long2IntMap var2) {
      if (var1.equals(this.current) && var2.equals(this.currentStarts)) {
         return true;
      }

      this.current.clear();
      this.current.putAll(var1);
      this.currentStarts.clear();
      this.currentStarts.putAll(var2);
      Arrays.fill(this.table, 0);
      this.dirty = true;
      boolean var3 = true;
      ObjectIterator var4 = var1.long2IntEntrySet().iterator();

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         long var6 = var5.getLongKey();
         int var8 = CuwVFBfMMU.miQpAOWzgo(var6);
         int var9 = CuwVFBfMMU.x(var6);
         int var10 = CuwVFBfMMU.z(var6);
         int var11 = bucket(var8, var9, var10);
         boolean var12 = false;

         for (int var13 = 0; var13 < 32 && !var12; var11 = var11 + 1 & 4095) {
            if (this.table[var11 * 4 + 2] == 0) {
               this.table[var11 * 4] = var9;
               this.table[var11 * 4 + 1] = var10;
               this.table[var11 * 4 + 2] = var8 + 1 | var5.getIntValue() << 8;
               this.table[var11 * 4 + 3] = var2.get(var6);
               var12 = true;
            }

            var13++;
         }

         var3 &= var12;
      }

      return var3;
   }

   boolean has(long var1) {
      return this.current.containsKey(var1);
   }

   void flush(CscKGHNhyl.NSBZrkYOSd var1) {
      if (this.dirty) {
         var1.stage(this.buffer, 0L, this.table, this.table.length * 4L);
         this.dirty = false;
      }
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
