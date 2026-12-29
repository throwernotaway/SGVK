package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jspecify.annotations.Nullable;

final class CcqaHqwHIo implements AutoCloseable {
   private final FileChannel file;
   private final int fdliJwKWod;
   private final int fQXzVJSnpJ;
   private final Map<Integer, Long> fLbwOtzhdc = new HashMap<>();
   private final @Nullable FileChannel wal;

   private CcqaHqwHIo(FileChannel var1, int var2, int var3, @Nullable FileChannel var4) {
      this.file = var1;
      this.fdliJwKWod = var2;
      this.fQXzVJSnpJ = var3;
      this.wal = var4;
   }

   static CcqaHqwHIo open(Path var0) throws IOException {
      FileChannel var1 = FileChannel.open(var0, StandardOpenOption.READ);

      try {
         ByteBuffer var2 = ByteBuffer.allocate(100);
         mIMBguWxRc(var1, var2, 0L);
         byte[] var3 = new byte[16];
         var2.get(0, var3);
         if (!new String(var3, 0, 15, StandardCharsets.US_ASCII).equals("SQLite format 3")) {
            throw new IOException(var0.getFileName() + " is no sqlite database");
         }

         int var4 = var2.getShort(16) & '\uffff';
         if (var4 == 1) {
            var4 = 65536;
         }

         int var5 = var2.get(20) & 255;
         Path var6 = var0.resolveSibling(var0.getFileName() + "-wal");
         FileChannel var7 = Files.isRegularFile(var6) && Files.size(var6) > 32L ? FileChannel.open(var6, StandardOpenOption.READ) : null;
         CcqaHqwHIo var8 = new CcqaHqwHIo(var1, var4, var4 - var5, var7);
         if (var7 != null) {
            var8.mmiGxqmLdG();
         }

         return var8;
      } catch (IOException | RuntimeException var9) {
         var1.close();
         throw var9;
      }
   }

   private void mmiGxqmLdG() throws IOException {
      FileChannel var1 = this.wal;
      ByteBuffer var2 = ByteBuffer.allocate(32);
      mIMBguWxRc(var1, var2, 0L);
      int var3 = var2.getInt(0);
      if ((var3 == 931071618 || var3 == 931071619) && var2.getInt(8) == this.fdliJwKWod) {
         boolean var4 = var3 == 931071619;
         int var5 = var2.getInt(16);
         int var6 = var2.getInt(20);
         int[] var7 = mbeJPzZEMh(var2.array(), 0, 24, var4, 0, 0);
         if (var7[0] == var2.getInt(24) && var7[1] == var2.getInt(28)) {
            long var8 = var1.size();
            HashMap var10 = new HashMap();
            ByteBuffer var11 = ByteBuffer.allocate(24 + this.fdliJwKWod);

            for (long var12 = 32L; var12 + 24L + this.fdliJwKWod <= var8; var12 += 24 + this.fdliJwKWod) {
               var11.clear();
               mIMBguWxRc(var1, var11, var12);
               if (var11.getInt(8) != var5 || var11.getInt(12) != var6) {
                  break;
               }

               var7 = mbeJPzZEMh(var11.array(), 0, 8, var4, var7[0], var7[1]);
               var7 = mbeJPzZEMh(var11.array(), 24, this.fdliJwKWod, var4, var7[0], var7[1]);
               if (var7[0] != var11.getInt(16) || var7[1] != var11.getInt(20)) {
                  break;
               }

               var10.put(var11.getInt(0), var12 + 24L);
               if (var11.getInt(4) != 0) {
                  this.fLbwOtzhdc.putAll(var10);
                  var10.clear();
               }
            }
         }
      }
   }

   private static int[] mbeJPzZEMh(byte[] var0, int var1, int var2, boolean var3, int var4, int var5) {
      ByteBuffer var6 = ByteBuffer.wrap(var0, var1, var2).order(var3 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);

      for (int var7 = var1; var7 + 8 <= var1 + var2; var7 += 8) {
         var4 += var6.getInt(var7) + var5;
         var5 += var6.getInt(var7 + 4) + var4;
      }

      return new int[]{var4, var5};
   }

   private static void mIMBguWxRc(FileChannel var0, ByteBuffer var1, long var2) throws IOException {
      while (var1.hasRemaining()) {
         if (var0.read(var1, var2 + var1.position()) < 0) {
            throw new IOException("sqlite file ended early");
         }
      }

      var1.flip();
   }

   ByteBuffer page(int var1) throws IOException {
      if (var1 < 1) {
         throw new IOException("sqlite page " + var1);
      }

      ByteBuffer var2 = ByteBuffer.allocate(this.fdliJwKWod);
      Long var3 = this.fLbwOtzhdc.get(var1);
      if (var3 != null) {
         mIMBguWxRc(this.wal, var2, var3);
      } else {
         mIMBguWxRc(this.file, var2, (long)(var1 - 1) * this.fdliJwKWod);
      }

      return var2;
   }

   int rootPage(String var1) throws IOException {
      int[] var2 = new int[]{-1};
      this.rows(1, var3 -> {
         List var4 = this.columns(var3, 4);
         if ("table".equals(var4.get(0)) && var1.equalsIgnoreCase(String.valueOf(var4.get(1))) && var4.get(3) instanceof Long var5) {
            var2[0] = (int)var5.longValue();
            return false;
         } else {
            return true;
         }
      });
      if (var2[0] < 1) {
         throw new IOException("no table " + var1 + " in the database");
      } else {
         return var2[0];
      }
   }

   void rows(int var1, CcqaHqwHIo.NqATliPjdx var2) throws IOException {
      this.mhvzEIcPRf(var1, var2, 0);
   }

   private boolean mhvzEIcPRf(int var1, CcqaHqwHIo.NqATliPjdx var2, int var3) throws IOException {
      if (var3 > 40) {
         throw new IOException("sqlite tree too deep (broken)");
      }

      ByteBuffer var4 = this.page(var1);
      int var5 = var1 == 1 ? 100 : 0;
      int var6 = var4.get(var5) & 255;
      int var7 = var4.getShort(var5 + 3) & '\uffff';
      if (var6 == 5) {
         int var19 = var5 + 12;

         for (int var20 = 0; var20 < var7; var20++) {
            int var21 = var4.getShort(var19 + var20 * 2) & '\uffff';
            if (!this.mhvzEIcPRf(var4.getInt(var21), var2, var3 + 1)) {
               return false;
            }
         }

         return this.mhvzEIcPRf(var4.getInt(var5 + 8), var2, var3 + 1);
      } else {
         if (var6 != 13) {
            throw new IOException("sqlite page " + var1 + " is no table page (" + var6 + ")");
         }

         int var8 = var5 + 8;
         long[] var9 = new long[2];

         for (int var10 = 0; var10 < var7; var10++) {
            int var11 = var4.getShort(var8 + var10 * 2) & '\uffff';
            var11 = mDnwjFPtmm(var4, var11, var9);
            long var12 = var9[0];
            var11 = mDnwjFPtmm(var4, var11, var9);
            long var14 = var9[0];
            if (var12 < 0L || var12 > 2147483647L) {
               throw new IOException("sqlite row size " + var12);
            }

            int var16 = this.mfCFDVkwLZ((int)var12);
            byte[] var17 = new byte[var16];
            var4.get(var11, var17);
            int var18 = var16 < var12 ? var4.getInt(var11 + var16) : 0;
            if (!var2.row(new CcqaHqwHIo.NkzIBfOkqE(var14, var17, (int)var12, var18))) {
               return false;
            }
         }

         return true;
      }
   }

   CcqaHqwHIo.@Nullable NkzIBfOkqE find(int var1, long var2) throws IOException {
      int var4 = var1;
      long[] var5 = new long[2];

      for (int var6 = 0; var6 < 40; var6++) {
         ByteBuffer var7 = this.page(var4);
         int var8 = var4 == 1 ? 100 : 0;
         int var9 = var7.get(var8) & 255;
         int var10 = var7.getShort(var8 + 3) & '\uffff';
         if (var9 != 5) {
            if (var9 != 13) {
               throw new IOException("sqlite page " + var4 + " is no table page (" + var9 + ")");
            }

            for (int var17 = 0; var17 < var10; var17++) {
               int var18 = var7.getShort(var8 + 8 + var17 * 2) & '\uffff';
               var18 = mDnwjFPtmm(var7, var18, var5);
               long var21 = var5[0];
               var18 = mDnwjFPtmm(var7, var18, var5);
               if (var5[0] == var2) {
                  int var22 = this.mfCFDVkwLZ((int)var21);
                  byte[] var16 = new byte[var22];
                  var7.get(var18, var16);
                  return new CcqaHqwHIo.NkzIBfOkqE(var2, var16, (int)var21, var22 < var21 ? var7.getInt(var18 + var22) : 0);
               }
            }

            return null;
         }

         int var11 = var7.getInt(var8 + 8);
         int var12 = 0;
         int var13 = var10 - 1;

         while (var12 <= var13) {
            int var14 = var12 + var13 >>> 1;
            int var15 = var7.getShort(var8 + 12 + var14 * 2) & '\uffff';
            mDnwjFPtmm(var7, var15 + 4, var5);
            if (var5[0] >= var2) {
               var11 = var7.getInt(var15);
               var13 = var14 - 1;
            } else {
               var12 = var14 + 1;
            }
         }

         var4 = var11;
      }

      throw new IOException("sqlite tree too deep (broken)");
   }

   List<String> columnNames(String var1) throws IOException {
      String[] var2 = new String[]{null};
      this.rows(1, var3x -> {
         List var4x = this.columns(var3x, 5);
         if ("table".equals(var4x.get(0)) && var1.equalsIgnoreCase(String.valueOf(var4x.get(1)))) {
            var2[0] = String.valueOf(var4x.get(4));
            return false;
         } else {
            return true;
         }
      });
      if (var2[0] == null) {
         throw new IOException("no table " + var1 + " in the database");
      }

      String var3 = var2[0].replaceAll("--[^\n]*", " ");
      int var4 = var3.indexOf(40);
      int var5 = var3.lastIndexOf(41);
      ArrayList var6 = new ArrayList();
      int var7 = 0;
      int var8 = var4 + 1;

      for (int var9 = var4 + 1; var9 <= var5; var9++) {
         char var10 = var9 == var5 ? ',' : var3.charAt(var9);
         if (var10 == '(') {
            var7++;
         } else if (var10 == ')') {
            var7--;
         } else if (var10 == ',' && var7 == 0) {
            String var11 = var3.substring(var8, var9).strip();
            var8 = var9 + 1;
            if (!var11.isEmpty()) {
               String var12 = var11.split("\\s+")[0].replace("\"", "").replace("`", "").replace("[", "").replace("]", "");
               String var13 = var12.toUpperCase(Locale.ROOT);
               if (!var13.equals("PRIMARY") && !var13.equals("UNIQUE") && !var13.equals("CHECK") && !var13.equals("CONSTRAINT") && !var13.equals("FOREIGN")) {
                  var6.add(var12);
               }
            }
         }
      }

      return var6;
   }

   private int mfCFDVkwLZ(int var1) {
      int var2 = this.fQXzVJSnpJ - 35;
      if (var1 <= var2) {
         return var1;
      }

      int var3 = (this.fQXzVJSnpJ - 12) * 32 / 255 - 23;
      int var4 = var3 + (var1 - var3) % (this.fQXzVJSnpJ - 4);
      return var4 <= var2 ? var4 : var3;
   }

   byte[] payload(CcqaHqwHIo.NkzIBfOkqE var1) throws IOException {
      if (var1.overflow == 0) {
         return var1.local;
      }

      byte[] var2 = new byte[var1.payload];
      System.arraycopy(var1.local, 0, var2, 0, var1.local.length);
      int var3 = var1.local.length;
      int var4 = var1.overflow;
      int var5 = 0;

      while (var3 < var2.length) {
         if (var4 < 1 || ++var5 > var2.length / Math.max(1, this.fQXzVJSnpJ - 4) + 2) {
            throw new IOException("sqlite overflow chain broken");
         }

         ByteBuffer var6 = this.page(var4);
         var4 = var6.getInt(0);
         int var7 = Math.min(this.fQXzVJSnpJ - 4, var2.length - var3);
         var6.get(4, var2, var3, var7);
         var3 += var7;
      }

      return var2;
   }

   List<Object> columns(CcqaHqwHIo.NkzIBfOkqE var1, int var2) throws IOException {
      byte[] var3 = var1.local;
      List var4 = decode(var3, var2, true);
      if (var4 == null) {
         var4 = decode(this.payload(var1), var2, false);
      }

      return var4;
   }

   private static @Nullable List<Object> decode(byte[] var0, int var1, boolean var2) throws IOException {
      ByteBuffer var3 = ByteBuffer.wrap(var0);
      long[] var4 = new long[2];
      int var5 = mDnwjFPtmm(var3, 0, var4);
      int var6 = (int)var4[0];
      if (var6 > var0.length) {
         if (var2) {
            return null;
         } else {
            throw new IOException("sqlite record header too long");
         }
      } else {
         ArrayList var7 = new ArrayList(var1);
         int var8 = var6;

         while (var5 < var6 && var7.size() < var1) {
            var5 = mDnwjFPtmm(var3, var5, var4);
            long var9 = var4[0];
            int var11 = mhPjVNOHfO(var9);
            if (var8 + var11 > var0.length) {
               if (var2) {
                  return null;
               }

               throw new IOException("sqlite record shorter than its header says");
            }

            var7.add(value(var3, var8, var9, var11));
            var8 += var11;
         }

         while (var7.size() < var1) {
            var7.add(null);
         }

         return var7;
      }
   }

   private static int mhPjVNOHfO(long var0) throws IOException {
      if (var0 >= 12L) {
         return (int)((var0 - (var0 % 2L == 0L ? 12 : 13)) / 2L);
      }

      return switch ((int)var0) {
         case 0, 8, 9 -> 0;
         case 1 -> 1;
         case 2 -> 2;
         case 3 -> 3;
         case 4 -> 4;
         case 5 -> 6;
         case 6, 7 -> 8;
         default -> throw new IOException("sqlite serial type " + var0);
      };
   }

   private static @Nullable Object value(ByteBuffer var0, int var1, long var2, int var4) {
      if (var2 >= 12L) {
         byte[] var8 = new byte[var4];
         var0.get(var1, var8);
         return var2 % 2L == 0L ? var8 : new String(var8, StandardCharsets.UTF_8);
      }

      return switch ((int)var2) {
         case 0 -> null;
         default -> {
            long var5 = var0.get(var1);

            for (int var7 = 1; var7 < var4; var7++) {
               var5 = var5 << 8 | var0.get(var1 + var7) & 0xFF;
            }

            yield var5;
         }
         case 7 -> Double.longBitsToDouble(var0.getLong(var1));
         case 8 -> 0L;
         case 9 -> 1L;
      };
   }

   private static int mDnwjFPtmm(ByteBuffer var0, int var1, long[] var2) {
      long var3 = 0L;

      for (int var5 = 0; var5 < 8; var5++) {
         int var6 = var0.get(var1 + var5) & 255;
         var3 = var3 << 7 | var6 & 127;
         if ((var6 & 128) == 0) {
            var2[0] = var3;
            return var1 + var5 + 1;
         }
      }

      var2[0] = var3 << 8 | var0.get(var1 + 8) & 0xFF;
      return var1 + 9;
   }

   @Override
   public void close() throws IOException {
      try {
         this.file.close();
      } finally {
         if (this.wal != null) {
            this.wal.close();
         }
      }
   }

   record NkzIBfOkqE(long rowid, byte[] local, int payload, int overflow) {
   }

   interface NqATliPjdx {
      boolean row(CcqaHqwHIo.NkzIBfOkqE var1) throws IOException;
   }
}
