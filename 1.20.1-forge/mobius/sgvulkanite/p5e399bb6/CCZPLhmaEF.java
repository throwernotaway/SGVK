package mobius.sgvulkanite.p5e399bb6;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.p70db3921.CVofORlauO;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;

final class CCZPLhmaEF implements AutoCloseable {
   final int capacity;
   final int hashSize;
   private static final int ftJmJakAnV = 256;
   private static final int faubGBBkQW = 32;
   final CmVZzDmnyo grids;
   final CmVZzDmnyo hash;
   final CmVZzDmnyo light;
   private final CdAWwewLEK fbhEEXoKPT;
   private final Long2LongOpenHashMap fvdlVHbeEq = new Long2LongOpenHashMap();
   private final int[] table;
   private final Long2IntOpenHashMap forhSUjKTe = new Long2IntOpenHashMap();
   private final IntArrayList fpCmRXKvBQ = new IntArrayList();
   private int fYLJCHclUZ;
   private final IntArrayList fbxwEFssWz = new IntArrayList();
   static long shiftSteps;
   static long removes;
   private final List<Object[]> fVpWcwpqYW = new ArrayList<>();

   static int lightUnits(int var0) {
      return (int)(J17.clamp(var0 / 8L, 32L, 256L) * 1048576L / 8L);
   }

   CCZPLhmaEF(int var1, int var2) {
      this.capacity = var1;
      this.hashSize = Integer.highestOneBit(var1 * 2 - 1) << 1;
      this.table = new int[this.hashSize * 4];
      this.grids = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite biome grids", 264, var1 * 256L * 4L);
      this.hash = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite biome grid table", 264, this.hashSize * 16L);
      this.forhSUjKTe.defaultReturnValue(-1);
      this.fbhEEXoKPT = new CdAWwewLEK(-1, var2);
      this.light = this.fbhEEXoKPT.buffer;
      this.fvdlVHbeEq.defaultReturnValue(-1L);

      for (short var3 = 0; var3 < this.hashSize; var3 += 1024) {
         this.mVJqQkilxg(var3, 1024);
      }
   }

   private void mVJqQkilxg(int var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         this.fbxwEFssWz.add(var1 + var3);
      }
   }

   int bucket(int var1, int var2, int var3) {
      return (var2 * 73856093 ^ var3 * 19349663 ^ var1 * 83492791) & this.hashSize - 1;
   }

   int hashMask() {
      return this.hashSize - 1;
   }

   boolean put(long var1, byte[] var3) {
      int var4 = this.forhSUjKTe.get(var1);
      if (var4 < 0) {
         if (!this.fpCmRXKvBQ.isEmpty()) {
            var4 = this.fpCmRXKvBQ.popInt();
         } else {
            if (this.fYLJCHclUZ >= this.capacity) {
               return false;
            }

            var4 = this.fYLJCHclUZ++;
         }

         if (!this.mzMpJYcwKD(var1, var4)) {
            this.fpCmRXKvBQ.add(var4);
            return false;
         }

         this.forhSUjKTe.put(var1, var4);
      }

      int[] var5 = new int[256];

      for (int var6 = 0; var6 < 256; var6++) {
         var5[var6] = var3[var6 * 4] & 255 | (var3[var6 * 4 + 1] & 255) << 8 | (var3[var6 * 4 + 2] & 255) << 16 | (var3[var6 * 4 + 3] & 255) << 24;
      }

      this.fVpWcwpqYW.add(new Object[]{this.grids, var4 * 256L * 4L, var5});
      return true;
   }

   void putLight(long var1, int[] var3) {
      this.mHSVAzRPIP(var1);
      if (var3.length != 0) {
         int var4 = this.mpqCRdaKxg(var1);
         if (var4 >= 0) {
            if (!CVofORlauO.ON && var3.length > 2048 && var3[2048] != 0) {
               var3 = Arrays.copyOf(var3, var3[2048]);
               var3[2048] = 0;
            }

            int var5 = var3.length + 1 >> 1;
            int var6 = this.fbhEEXoKPT.allocate(var5);
            if (var6 < 0 && var3.length > 2048 && var3[2048] != 0) {
               int[] var7 = Arrays.copyOf(var3, var3[2048]);
               var7[2048] = 0;
               var3 = var7;
               var5 = var3.length + 1 >> 1;
               var6 = this.fbhEEXoKPT.allocate(var5);
            }

            if (var6 >= 0) {
               this.fvdlVHbeEq.put(var1, (long)var6 << 32 | var5);
               this.table[var4 * 4 + 3] = var6 * 2 + 1;
               this.mVJqQkilxg(var4, 1);
               this.fVpWcwpqYW.add(new Object[]{this.light, var6 * 8L, var3});
            }
         }
      }
   }

   private void mHSVAzRPIP(long var1) {
      long var3 = this.fvdlVHbeEq.remove(var1);
      if (var3 != -1L) {
         this.fbhEEXoKPT.release((int)(var3 >>> 32), (int)var3);
         int var5 = this.mpqCRdaKxg(var1);
         if (var5 >= 0) {
            this.table[var5 * 4 + 3] = 0;
            this.mVJqQkilxg(var5, 1);
         }
      }
   }

   int lightTiles() {
      return this.fvdlVHbeEq.size();
   }

   long lightBytes() {
      return this.fbhEEXoKPT.used() * 8L;
   }

   private int mpqCRdaKxg(long var1) {
      int var3 = CqDxvKXvBA.maJATEUhNT(var1);
      int var4 = CqDxvKXvBA.x(var1);
      int var5 = CqDxvKXvBA.z(var1);
      int var6 = this.bucket(var3, var4, var5);

      for (int var7 = 0; var7 < 32; var6 = var6 + 1 & this.hashSize - 1) {
         if (this.table[var6 * 4 + 2] == 0) {
            return -1;
         }

         if (this.mtaAWGuMEn(var6, var3, var4, var5)) {
            return var6;
         }

         var7++;
      }

      return -1;
   }

   void remove(long var1) {
      this.mHSVAzRPIP(var1);
      int var3 = this.forhSUjKTe.remove(var1);
      if (var3 >= 0) {
         this.fpCmRXKvBQ.add(var3);
         int var4 = CqDxvKXvBA.maJATEUhNT(var1);
         int var5 = CqDxvKXvBA.x(var1);
         int var6 = CqDxvKXvBA.z(var1);
         int var7 = this.bucket(var4, var5, var6);

         for (int var8 = 0; var8 < 32; var7 = var7 + 1 & this.hashSize - 1) {
            if (this.table[var7 * 4 + 2] == 0) {
               return;
            }

            if (this.mtaAWGuMEn(var7, var4, var5, var6)) {
               this.mFiskRbIJE(var7);
               return;
            }

            var8++;
         }
      }
   }

   private boolean mtaAWGuMEn(int var1, int var2, int var3, int var4) {
      return this.table[var1 * 4] == var3 && this.table[var1 * 4 + 1] == var4 && (this.table[var1 * 4 + 2] & 0xFF) == var2 + 1;
   }

   private boolean mzMpJYcwKD(long var1, int var3) {
      int var4 = CqDxvKXvBA.maJATEUhNT(var1);
      int var5 = CqDxvKXvBA.x(var1);
      int var6 = CqDxvKXvBA.z(var1);
      int var7 = this.bucket(var4, var5, var6);

      for (int var8 = 0; var8 < 32; var7 = var7 + 1 & this.hashSize - 1) {
         if (this.table[var7 * 4 + 2] == 0) {
            this.table[var7 * 4] = var5;
            this.table[var7 * 4 + 1] = var6;
            this.table[var7 * 4 + 2] = var4 + 1 | var3 << 8;
            this.table[var7 * 4 + 3] = 0;
            this.mVJqQkilxg(var7, 1);
            return true;
         }

         var8++;
      }

      return false;
   }

   private void mFiskRbIJE(int var1) {
      removes++;
      this.table[var1 * 4 + 2] = 0;
      this.mVJqQkilxg(var1, 1);

      for (int var2 = var1 + 1 & this.hashSize - 1; this.table[var2 * 4 + 2] != 0; shiftSteps++) {
         int var3 = this.bucket((this.table[var2 * 4 + 2] & 0xFF) - 1, this.table[var2 * 4], this.table[var2 * 4 + 1]);
         boolean var4 = var1 <= var2 ? var3 > var1 && var3 <= var2 : var3 > var1 || var3 <= var2;
         if (!var4) {
            System.arraycopy(this.table, var2 * 4, this.table, var1 * 4, 4);
            this.table[var2 * 4 + 2] = 0;
            this.mVJqQkilxg(var1, 1);
            this.mVJqQkilxg(var2, 1);
            var1 = var2;
         }

         var2 = var2 + 1 & this.hashSize - 1;
      }
   }

   void flush(CCZPLhmaEF.NapChvgype var1) {
      for (Object[] var3 : this.fVpWcwpqYW) {
         int[] var4 = (int[])var3[2];
         var1.stage((CmVZzDmnyo)var3[0], (Long)var3[1], var4, var4.length * 4L);
      }

      this.fVpWcwpqYW.clear();
      if (!this.fbxwEFssWz.isEmpty()) {
         this.fbxwEFssWz.sort(null);
         int var7 = 0;

         while (var7 < this.fbxwEFssWz.size()) {
            int var8 = this.fbxwEFssWz.getInt(var7);
            int var9 = var8;

            int var5;
            for (var5 = var7 + 1; var5 < this.fbxwEFssWz.size() && this.fbxwEFssWz.getInt(var5) <= var9 + 1; var5++) {
               var9 = this.fbxwEFssWz.getInt(var5);
            }

            int[] var6 = Arrays.copyOfRange(this.table, var8 * 4, (var9 + 1) * 4);
            var1.stage(this.hash, var8 * 16L, var6, var6.length * 4L);
            var7 = var5;
         }

         this.fbxwEFssWz.clear();
      }
   }

   int used() {
      return this.forhSUjKTe.size();
   }

   @Override
   public void close() {
      this.grids.close();
      this.hash.close();
      this.light.close();
   }

   interface NapChvgype {
      void stage(CmVZzDmnyo var1, long var2, int[] var4, long var5);
   }
}
