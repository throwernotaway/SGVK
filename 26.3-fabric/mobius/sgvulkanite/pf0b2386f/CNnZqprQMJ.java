package mobius.sgvulkanite.pf0b2386f;

import java.io.IOException;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
import java.lang.foreign.ValueLayout.OfLong;
import java.lang.foreign.ValueLayout.OfShort;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class CNnZqprQMJ implements AutoCloseable {
   private static final int fkfJDKYKAt = -1091583778;
   private static final int fZGaQxqOtI = 16;
   private static final int fDqZUNsXQL = 1;
   private static final int fYpEPRQFNt = 2;
   private static final int fCCnLXCckY = 32;
   private static final int fqZCpbOnhr = 1;
   private static final int fJxaSieJiN = 2;
   private static final int fJVCfMxCNF = 4;
   private static final OfInt faNyfNEToo = ValueLayout.JAVA_INT_UNALIGNED.withOrder(ByteOrder.LITTLE_ENDIAN);
   private static final OfLong fffCaLeOfU = ValueLayout.JAVA_LONG_UNALIGNED.withOrder(ByteOrder.LITTLE_ENDIAN);
   private static final OfShort fdiJWvVdjf = ValueLayout.JAVA_SHORT_UNALIGNED.withOrder(ByteOrder.LITTLE_ENDIAN);
   private final Arena fDRMnbPDid;
   private final MemorySegment data;
   private final int fgmrZaeopv;
   private final long fRkfIVABCT;
   private int fdeaQbjHNc;

   private CNnZqprQMJ(Arena var1, MemorySegment var2, int var3, long var4) {
      this.fDRMnbPDid = var1;
      this.data = var2;
      this.fgmrZaeopv = var3;
      this.fRkfIVABCT = var4;
   }

   public static CNnZqprQMJ open(Path var0) throws IOException {
      Arena var1 = Arena.ofShared();

      try (FileChannel var2 = FileChannel.open(var0, StandardOpenOption.READ)) {
         MemorySegment var3 = var2.map(MapMode.READ_ONLY, 0L, var2.size(), var1);
         if (var3.byteSize() < 8192L || var3.get(faNyfNEToo, 16L) != -1091583778) {
            throw new IOException("not an lmdb file");
         }

         int var4 = var3.get(faNyfNEToo, 40L);
         if (var4 < 512 || var4 > 65536 || Integer.bitCount(var4) != 1) {
            throw new IOException("lmdb page size " + var4 + " makes no sense");
         }

         long var5 = -1L;
         long var7 = -1L;

         for (int var9 = 0; var9 < 2; var9++) {
            long var10 = (long)var9 * var4 + 16L;
            if (var10 + 136L <= var3.byteSize() && var3.get(faNyfNEToo, var10) == -1091583778) {
               long var12 = var3.get(fffCaLeOfU, var10 + 128L);
               if (var12 > var5) {
                  var5 = var12;
                  var7 = var3.get(fffCaLeOfU, var10 + 24L + 48L + 40L);
               }
            }
         }

         if (var5 < 0L) {
            throw new IOException("lmdb w/o a valid meta page");
         } else {
            return new CNnZqprQMJ(var1, var3, var4, var7);
         }
      } catch (IOException | RuntimeException var16) {
         var1.close();
         throw var16;
      }
   }

   private ByteBuffer mFUChuCBlo(long var1, long var3) {
      return this.data.asSlice(var1, var3).asByteBuffer().order(ByteOrder.LITTLE_ENDIAN);
   }

   public void scan(String var1, CNnZqprQMJ.NXkUGNzPPd var2) throws IOException {
      long[] var3 = new long[]{-1L};
      this.mAZxVBHAjV(this.fRkfIVABCT, 0, (var2x, var3x) -> {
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

      this.mAZxVBHAjV(var3[0], 0, var2, false);
   }

   public int damaged() {
      return this.fdeaQbjHNc;
   }

   private boolean mAZxVBHAjV(long var1, int var3, CNnZqprQMJ.NXkUGNzPPd var4, boolean var5) throws IOException {
      if (var1 == -1L) {
         return true;
      }

      if (var1 >= 2L && var1 <= (this.data.byteSize() - 16L) / this.fgmrZaeopv && var3 <= 64) {
         try {
            return this.mAEFpUvxak(var1, var3, var4, var5);
         } catch (IndexOutOfBoundsException | IllegalArgumentException | IllegalStateException var7) {
            this.fdeaQbjHNc++;
            return true;
         }
      } else {
         this.fdeaQbjHNc++;
         return true;
      }
   }

   private boolean mAEFpUvxak(long var1, int var3, CNnZqprQMJ.NXkUGNzPPd var4, boolean var5) throws IOException {
      long var6 = var1 * this.fgmrZaeopv;
      int var8 = this.data.get(fdiJWvVdjf, var6 + 10L) & '\uffff';
      int var9 = this.data.get(fdiJWvVdjf, var6 + 12L) & '\uffff';
      int var10 = var9 - 16 >> 1;
      if ((var8 & 32) != 0) {
         this.fdeaQbjHNc++;
         return true;
      }

      if (var10 >= 0 && 16L + 2L * var10 <= this.fgmrZaeopv) {
         for (int var11 = 0; var11 < var10; var11++) {
            long var12 = var6 + (this.data.get(fdiJWvVdjf, var6 + 16L + 2L * var11) & 65535);
            int var14 = this.data.get(fdiJWvVdjf, var12) & '\uffff';
            int var15 = this.data.get(fdiJWvVdjf, var12 + 2L) & '\uffff';
            int var16 = this.data.get(fdiJWvVdjf, var12 + 4L) & '\uffff';
            int var17 = this.data.get(fdiJWvVdjf, var12 + 6L) & '\uffff';
            if ((var8 & 1) != 0) {
               long var18 = var14 | (long)var15 << 16 | (long)var16 << 32;
               if (!this.mAZxVBHAjV(var18, var3 + 1, var4, var5)) {
                  return false;
               }
            } else if ((var8 & 2) != 0) {
               if ((var16 & 4) != 0) {
                  this.fdeaQbjHNc++;
               } else if (var5 == ((var16 & 2) != 0)) {
                  ByteBuffer var24 = this.mFUChuCBlo(var12 + 8L, var17);
                  long var19 = var14 | (long)var15 << 16;
                  ByteBuffer var21;
                  if ((var16 & 1) != 0) {
                     long var22 = this.data.get(fffCaLeOfU, var12 + 8L + var17);
                     var21 = this.mFUChuCBlo(var22 * this.fgmrZaeopv + 16L, var19);
                  } else {
                     var21 = this.mFUChuCBlo(var12 + 8L + var17, var19);
                  }

                  if (!var4.entry(var24, var21)) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         this.fdeaQbjHNc++;
         return true;
      }
   }

   @Override
   public void close() {
      this.fDRMnbPDid.close();
   }

   public interface NXkUGNzPPd {
      boolean entry(ByteBuffer var1, ByteBuffer var2) throws IOException;
   }
}
