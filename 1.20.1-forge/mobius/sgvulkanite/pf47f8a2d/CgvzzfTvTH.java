package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class CgvzzfTvTH implements AutoCloseable {
   private static final int fCpExeCSYi = -1091583778;
   private static final int fDRrZMtVDj = 16;
   private static final int fidvJngffv = 1;
   private static final int fKNCkAlumE = 2;
   private static final int ftAfSAChSy = 32;
   private static final int fPuUmSvVVo = 1;
   private static final int fGFIuuPjtt = 2;
   private static final int fPhPMXoeNh = 4;
   private final CVDYwYkzsP data;
   private final int faefSFatFZ;
   private final long fNEgTfdWNc;
   private int fvaewEWeUt;

   private CgvzzfTvTH(CVDYwYkzsP var1, int var2, long var3) {
      this.data = var1;
      this.faefSFatFZ = var2;
      this.fNEgTfdWNc = var3;
   }

   public static CgvzzfTvTH open(Path var0) throws IOException {
      try (FileChannel var1 = FileChannel.open(var0, StandardOpenOption.READ)) {
         CVDYwYkzsP var2 = new CVDYwYkzsP(var1);
         if (var2.myUoRiHJsF() < 8192L || var2.mexAbIslun(16L) != -1091583778) {
            throw new IOException("not an lmdb file");
         }

         int var3 = var2.mexAbIslun(40L);
         if (var3 < 512 || var3 > 65536 || Integer.bitCount(var3) != 1) {
            throw new IOException("lmdb page size " + var3 + " makes no sense");
         }

         long var4 = -1L;
         long var6 = -1L;

         for (int var8 = 0; var8 < 2; var8++) {
            long var9 = (long)var8 * var3 + 16L;
            if (var9 + 136L <= var2.myUoRiHJsF() && var2.mexAbIslun(var9) == -1091583778) {
               long var11 = var2.mEbpQyviqs(var9 + 128L);
               if (var11 > var4) {
                  var4 = var11;
                  var6 = var2.mEbpQyviqs(var9 + 24L + 48L + 40L);
               }
            }
         }

         if (var4 < 0L) {
            throw new IOException("lmdb w/o a valid meta page");
         } else {
            return new CgvzzfTvTH(var2, var3, var6);
         }
      } catch (IOException | RuntimeException var15) {
         throw var15;
      }
   }

   private ByteBuffer mPvyXdthBn(long var1, long var3) {
      return this.data.mTFsWyPJJD(var1, var3);
   }

   public void scan(String var1, CgvzzfTvTH.NnnibOCdDm var2) throws IOException {
      long[] var3 = new long[]{-1L};
      this.mEpyNcYkoO(this.fNEgTfdWNc, 0, (var2x, var3x) -> {
         if (StandardCharsets.UTF_8.decode(var2x.duplicate()).toString().equals(var1)) {
            var3[0] = var3x.order(ByteOrder.LITTLE_ENDIAN).getLong(var3x.position() + 40);
            return false;
         } else {
            return true;
         }
      }, true);
      if (var3[0] < 0L) {
         throw new IOException("lmdb has no database " + var1);
      }

      this.mEpyNcYkoO(var3[0], 0, var2, false);
   }

   public int damaged() {
      return this.fvaewEWeUt;
   }

   private boolean mEpyNcYkoO(long var1, int var3, CgvzzfTvTH.NnnibOCdDm var4, boolean var5) throws IOException {
      if (var1 == -1L) {
         return true;
      }

      if (var1 >= 2L && var1 <= (this.data.myUoRiHJsF() - 16L) / this.faefSFatFZ && var3 <= 64) {
         try {
            return this.muFSLJKYOs(var1, var3, var4, var5);
         } catch (IndexOutOfBoundsException | IllegalArgumentException | IllegalStateException var7) {
            this.fvaewEWeUt++;
            return true;
         }
      } else {
         this.fvaewEWeUt++;
         return true;
      }
   }

   private boolean muFSLJKYOs(long var1, int var3, CgvzzfTvTH.NnnibOCdDm var4, boolean var5) throws IOException {
      long var6 = var1 * this.faefSFatFZ;
      int var8 = this.data.mBTSazVOIf(var6 + 10L) & '\uffff';
      int var9 = this.data.mBTSazVOIf(var6 + 12L) & '\uffff';
      int var10 = var9 - 16 >> 1;
      if ((var8 & 32) != 0) {
         this.fvaewEWeUt++;
         return true;
      }

      if (var10 >= 0 && 16L + 2L * var10 <= this.faefSFatFZ) {
         for (int var11 = 0; var11 < var10; var11++) {
            long var12 = var6 + (this.data.mBTSazVOIf(var6 + 16L + 2L * var11) & 65535);
            int var14 = this.data.mBTSazVOIf(var12) & '\uffff';
            int var15 = this.data.mBTSazVOIf(var12 + 2L) & '\uffff';
            int var16 = this.data.mBTSazVOIf(var12 + 4L) & '\uffff';
            int var17 = this.data.mBTSazVOIf(var12 + 6L) & '\uffff';
            if ((var8 & 1) != 0) {
               long var18 = var14 | (long)var15 << 16 | (long)var16 << 32;
               if (!this.mEpyNcYkoO(var18, var3 + 1, var4, var5)) {
                  return false;
               }
            } else if ((var8 & 2) != 0) {
               if ((var16 & 4) != 0) {
                  this.fvaewEWeUt++;
               } else if (var5 == ((var16 & 2) != 0)) {
                  ByteBuffer var24 = this.mPvyXdthBn(var12 + 8L, var17);
                  long var19 = var14 | (long)var15 << 16;
                  ByteBuffer var21;
                  if ((var16 & 1) != 0) {
                     long var22 = this.data.mEbpQyviqs(var12 + 8L + var17);
                     var21 = this.mPvyXdthBn(var22 * this.faefSFatFZ + 16L, var19);
                  } else {
                     var21 = this.mPvyXdthBn(var12 + 8L + var17, var19);
                  }

                  if (!var4.entry(var24, var21)) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         this.fvaewEWeUt++;
         return true;
      }
   }

   @Override
   public void close() {
   }

   public interface NnnibOCdDm {
      boolean entry(ByteBuffer var1, ByteBuffer var2) throws IOException;
   }
}
