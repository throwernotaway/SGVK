package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mobius.sgvulkanite.p980364eb.CYVmyFzZoT;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;

final class CscKGHNhyl implements AutoCloseable {
   final int capacity;
   final int hashSize;
   private static final int fnVeXirKZZ = 256;
   private static final int fFsRfymIFH = 32;
   final GpuBuffer grids;
   final GpuBuffer hash;
   final GpuBuffer light;
   private final CqmozOFnhh fgamPvJOeP;
   private final Long2LongOpenHashMap feemxNIrhb = new Long2LongOpenHashMap();
   private final int[] table;
   private final Long2IntOpenHashMap fSEzIgrdxH = new Long2IntOpenHashMap();
   private final IntArrayList fiLPiefBjB = new IntArrayList();
   private int fGTUqiksCy;
   private final IntArrayList fQBNlKMcWE = new IntArrayList();
   static long shiftSteps;
   static long removes;
   private final List<Object[]> fdkDUXyFpE = new ArrayList<>();

   static int lightUnits(int var0) {
      return (int)(Math.clamp(var0 / 8L, 32L, 256L) * 1048576L / 8L);
   }

   CscKGHNhyl(int var1, int var2) {
      this.capacity = var1;
      this.hashSize = Integer.highestOneBit(var1 * 2 - 1) << 1;
      this.table = new int[this.hashSize * 4];
      this.grids = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite biome grids", 264, var1 * 256L * 4L);
      this.hash = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite biome grid table", 264, this.hashSize * 16L);
      this.fSEzIgrdxH.defaultReturnValue(-1);
      this.light = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite light runs", 264, var2 * 8L);
      this.fgamPvJOeP = new CqmozOFnhh(this.light, var2);
      this.feemxNIrhb.defaultReturnValue(-1L);

      for (short var3 = 0; var3 < this.hashSize; var3 += 1024) {
         this.mnbrbRNBhJ(var3, 1024);
      }
   }

   private void mnbrbRNBhJ(int var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         this.fQBNlKMcWE.add(var1 + var3);
      }
   }

   int bucket(int var1, int var2, int var3) {
      return (var2 * 73856093 ^ var3 * 19349663 ^ var1 * 83492791) & this.hashSize - 1;
   }

   int hashMask() {
      return this.hashSize - 1;
   }

   boolean put(long var1, byte[] var3) {
      int var4 = this.fSEzIgrdxH.get(var1);
      if (var4 < 0) {
         if (!this.fiLPiefBjB.isEmpty()) {
            var4 = this.fiLPiefBjB.popInt();
         } else {
            if (this.fGTUqiksCy >= this.capacity) {
               return false;
            }

            var4 = this.fGTUqiksCy++;
         }

         if (!this.mfYdiSLmOE(var1, var4)) {
            this.fiLPiefBjB.add(var4);
            return false;
         }

         this.fSEzIgrdxH.put(var1, var4);
      }

      int[] var5 = new int[256];

      for (int var6 = 0; var6 < 256; var6++) {
         var5[var6] = var3[var6 * 4] & 255 | (var3[var6 * 4 + 1] & 255) << 8 | (var3[var6 * 4 + 2] & 255) << 16 | (var3[var6 * 4 + 3] & 255) << 24;
      }

      this.fdkDUXyFpE.add(new Object[]{this.grids, var4 * 256L * 4L, var5});
      return true;
   }

   void putLight(long var1, int[] var3) {
      this.mShqqKVhiP(var1);
      if (var3.length != 0) {
         int var4 = this.mRgXavfznv(var1);
         if (var4 >= 0) {
            if (!CYVmyFzZoT.ON && var3.length > 2048 && var3[2048] != 0) {
               var3 = Arrays.copyOf(var3, var3[2048]);
               var3[2048] = 0;
            }

            int var5 = var3.length + 1 >> 1;
            int var6 = this.fgamPvJOeP.allocate(var5);
            if (var6 < 0 && var3.length > 2048 && var3[2048] != 0) {
               int[] var7 = Arrays.copyOf(var3, var3[2048]);
               var7[2048] = 0;
               var3 = var7;
               var5 = var3.length + 1 >> 1;
               var6 = this.fgamPvJOeP.allocate(var5);
            }

            if (var6 >= 0) {
               this.feemxNIrhb.put(var1, (long)var6 << 32 | var5);
               this.table[var4 * 4 + 3] = var6 * 2 + 1;
               this.mnbrbRNBhJ(var4, 1);
               this.fdkDUXyFpE.add(new Object[]{this.light, var6 * 8L, var3});
            }
         }
      }
   }

   private void mShqqKVhiP(long var1) {
      long var3 = this.feemxNIrhb.remove(var1);
      if (var3 != -1L) {
         this.fgamPvJOeP.release((int)(var3 >>> 32), (int)var3);
         int var5 = this.mRgXavfznv(var1);
         if (var5 >= 0) {
            this.table[var5 * 4 + 3] = 0;
            this.mnbrbRNBhJ(var5, 1);
         }
      }
   }

   int lightTiles() {
      return this.feemxNIrhb.size();
   }

   long lightBytes() {
      return this.fgamPvJOeP.used() * 8L;
   }

   private int mRgXavfznv(long var1) {
      int var3 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var4 = CuwVFBfMMU.x(var1);
      int var5 = CuwVFBfMMU.z(var1);
      int var6 = this.bucket(var3, var4, var5);

      for (int var7 = 0; var7 < 32; var6 = var6 + 1 & this.hashSize - 1) {
         if (this.table[var6 * 4 + 2] == 0) {
            return -1;
         }

         if (this.mYDxJtMwRo(var6, var3, var4, var5)) {
            return var6;
         }

         var7++;
      }

      return -1;
   }

   void remove(long var1) {
      this.mShqqKVhiP(var1);
      int var3 = this.fSEzIgrdxH.remove(var1);
      if (var3 >= 0) {
         this.fiLPiefBjB.add(var3);
         int var4 = CuwVFBfMMU.miQpAOWzgo(var1);
         int var5 = CuwVFBfMMU.x(var1);
         int var6 = CuwVFBfMMU.z(var1);
         int var7 = this.bucket(var4, var5, var6);

         for (int var8 = 0; var8 < 32; var7 = var7 + 1 & this.hashSize - 1) {
            if (this.table[var7 * 4 + 2] == 0) {
               return;
            }

            if (this.mYDxJtMwRo(var7, var4, var5, var6)) {
               this.mqjivGqZpK(var7);
               return;
            }

            var8++;
         }
      }
   }

   private boolean mYDxJtMwRo(int var1, int var2, int var3, int var4) {
      return this.table[var1 * 4] == var3 && this.table[var1 * 4 + 1] == var4 && (this.table[var1 * 4 + 2] & 0xFF) == var2 + 1;
   }

   private boolean mfYdiSLmOE(long var1, int var3) {
      int var4 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var5 = CuwVFBfMMU.x(var1);
      int var6 = CuwVFBfMMU.z(var1);
      int var7 = this.bucket(var4, var5, var6);

      for (int var8 = 0; var8 < 32; var7 = var7 + 1 & this.hashSize - 1) {
         if (this.table[var7 * 4 + 2] == 0) {
            this.table[var7 * 4] = var5;
            this.table[var7 * 4 + 1] = var6;
            this.table[var7 * 4 + 2] = var4 + 1 | var3 << 8;
            this.table[var7 * 4 + 3] = 0;
            this.mnbrbRNBhJ(var7, 1);
            return true;
         }

         var8++;
      }

      return false;
   }

   private void mqjivGqZpK(int var1) {
      removes++;
      this.table[var1 * 4 + 2] = 0;
      this.mnbrbRNBhJ(var1, 1);

      for (int var2 = var1 + 1 & this.hashSize - 1; this.table[var2 * 4 + 2] != 0; shiftSteps++) {
         int var3 = this.bucket((this.table[var2 * 4 + 2] & 0xFF) - 1, this.table[var2 * 4], this.table[var2 * 4 + 1]);
         boolean var4 = var1 <= var2 ? var3 > var1 && var3 <= var2 : var3 > var1 || var3 <= var2;
         if (!var4) {
            System.arraycopy(this.table, var2 * 4, this.table, var1 * 4, 4);
            this.table[var2 * 4 + 2] = 0;
            this.mnbrbRNBhJ(var1, 1);
            this.mnbrbRNBhJ(var2, 1);
            var1 = var2;
         }

         var2 = var2 + 1 & this.hashSize - 1;
      }
   }

   void flush(CscKGHNhyl.NSBZrkYOSd var1) {
      for (Object[] var3 : this.fdkDUXyFpE) {
         int[] var4 = (int[])var3[2];
         var1.stage((GpuBuffer)var3[0], (Long)var3[1], var4, var4.length * 4L);
      }

      this.fdkDUXyFpE.clear();
      if (!this.fQBNlKMcWE.isEmpty()) {
         this.fQBNlKMcWE.sort(null);
         int var7 = 0;

         while (var7 < this.fQBNlKMcWE.size()) {
            int var8 = this.fQBNlKMcWE.getInt(var7);
            int var9 = var8;

            int var5;
            for (var5 = var7 + 1; var5 < this.fQBNlKMcWE.size() && this.fQBNlKMcWE.getInt(var5) <= var9 + 1; var5++) {
               var9 = this.fQBNlKMcWE.getInt(var5);
            }

            int[] var6 = Arrays.copyOfRange(this.table, var8 * 4, (var9 + 1) * 4);
            var1.stage(this.hash, var8 * 16L, var6, var6.length * 4L);
            var7 = var5;
         }

         this.fQBNlKMcWE.clear();
      }
   }

   int used() {
      return this.fSEzIgrdxH.size();
   }

   @Override
   public void close() {
      this.grids.close();
      this.hash.close();
      this.light.close();
   }

   interface NSBZrkYOSd {
      void stage(GpuBuffer var1, long var2, int[] var4, long var5);
   }
}
