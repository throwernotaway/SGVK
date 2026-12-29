package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;

final class CVDYwYkzsP {
   private static final long fVGrYGSREh = 1073741824L;
   private static final long ffnMojCEev = 16777216L;
   private final MappedByteBuffer[] fiDFhMiHwY;
   private final long flpeaJSwPZ;

   CVDYwYkzsP(FileChannel var1) throws IOException {
      this.flpeaJSwPZ = var1.size();
      int var2 = (int)Math.max(1L, (this.flpeaJSwPZ + 1073741824L - 1L) / 1073741824L);
      this.fiDFhMiHwY = new MappedByteBuffer[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         long var4 = var3 * 1073741824L;
         this.fiDFhMiHwY[var3] = var1.map(MapMode.READ_ONLY, var4, Math.min(this.flpeaJSwPZ - var4, 1090519040L));
         this.fiDFhMiHwY[var3].order(ByteOrder.LITTLE_ENDIAN);
      }
   }

   long myUoRiHJsF() {
      return this.flpeaJSwPZ;
   }

   private ByteBuffer mDNVKgLJmY(long var1) {
      return this.fiDFhMiHwY[(int)(var1 / 1073741824L)];
   }

   int mexAbIslun(long var1) {
      return this.mDNVKgLJmY(var1).getInt((int)(var1 % 1073741824L));
   }

   long mEbpQyviqs(long var1) {
      return this.mDNVKgLJmY(var1).getLong((int)(var1 % 1073741824L));
   }

   short mBTSazVOIf(long var1) {
      return this.mDNVKgLJmY(var1).getShort((int)(var1 % 1073741824L));
   }

   ByteBuffer mTFsWyPJJD(long var1, long var3) {
      int var5 = (int)(var1 % 1073741824L);
      ByteBuffer var6 = this.mDNVKgLJmY(var1);
      if (var5 + var3 <= var6.capacity()) {
         return var6.slice(var5, (int)var3).order(ByteOrder.LITTLE_ENDIAN);
      }

      if (var3 > 2147483647L) {
         throw new IllegalArgumentException("value larger than 2 GB");
      }

      ByteBuffer var7 = ByteBuffer.allocate((int)var3).order(ByteOrder.LITTLE_ENDIAN);
      long var8 = 0L;

      while (var8 < var3) {
         long var10 = var1 + var8;
         int var12 = (int)(var10 % 1073741824L);
         int var13 = (int)Math.min(var3 - var8, 1073741824L - var12);
         var7.put(this.mDNVKgLJmY(var10).slice(var12, var13));
         var8 += var13;
      }

      return var7.flip();
   }
}
