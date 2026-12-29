package mobius.sgvulkanite.pf0b2386f;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.foreign.Arena;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Map.Entry;
import java.util.function.LongConsumer;
import java.util.stream.Stream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import mobius.sgvulkanite.SGVulkanite;
import org.jspecify.annotations.Nullable;

public final class CQYRrbmGSr implements AutoCloseable {
   private static final long fwZyxxIULM = -8583225683332509705L;
   private static final long fzFVerNFKo = -2646017456237118633L;
   private static final int fuOfiXgeeg = 0;
   private static final int fjMfdgtZrQ = 1;
   private static final int ftTxbmlfhn = 7;
   private static final int fuItKelfpn = 15;
   private final Path dir;
   private final Map<Integer, CQYRrbmGSr.NXVRekYVDu> fMpGvyheCp = new LinkedHashMap<>();
   private final Arena fqXLHMyWfK = Arena.ofShared();
   private boolean fmHCoZqHNO;
   private int fecvpmcUJb;

   private CQYRrbmGSr(Path var1) {
      this.dir = var1;
      this.fMpGvyheCp.put(0, new CQYRrbmGSr.NXVRekYVDu(0, "default"));
   }

   public static CQYRrbmGSr open(Path var0) throws IOException {
      CQYRrbmGSr var1 = new CQYRrbmGSr(var0);

      try {
         Path var2 = null;
         Path var3 = var0.resolve("CURRENT");
         if (Files.isRegularFile(var3)) {
            var2 = var0.resolve(Files.readString(var3, StandardCharsets.US_ASCII).trim());
         }

         if (var2 == null || !Files.isRegularFile(var2)) {
            var2 = mYsssKHxMu(var0, "MANIFEST-");
         }

         if (var2 == null) {
            throw new IOException("no manifest");
         }

         for (byte[] var5 : mBJWgbdtVa(var2)) {
            var1.mNviiXzyrJ(ByteBuffer.wrap(var5).order(ByteOrder.LITTLE_ENDIAN));
         }
      } catch (IOException | RuntimeException var6) {
         SGVulkanite.LOGGER.warn("Rocksdb manifest in {} unreadable ({}), reading every table file there", var0, var6.toString());
         var1.fMpGvyheCp.clear();
         var1.fMpGvyheCp.put(0, new CQYRrbmGSr.NXVRekYVDu(0, "default"));
         var1.fmHCoZqHNO = true;
      }

      return var1;
   }

   private static Path mYsssKHxMu(Path var0, String var1) throws IOException {
      try (Stream var2 = Files.list(var0)) {
         return var2.filter(var1x -> var1x.getFileName().toString().startsWith(var1))
            .max(Comparator.comparing(var0x -> var0x.getFileName().toString()))
            .orElse(null);
      }
   }

   public int damaged() {
      return this.fecvpmcUJb;
   }

   public List<String> familyNames() {
      return this.fMpGvyheCp.values().stream().map(var0 -> var0.name).toList();
   }

   public long bytes(String var1) throws IOException {
      if (!this.fmHCoZqHNO) {
         CQYRrbmGSr.NXVRekYVDu var6 = this.mvpazzprHg(var1);
         return var6 == null ? 0L : var6.files.values().stream().mapToLong(Long::longValue).sum();
      }

      long var2 = 0L;

      for (Path var5 : this.mIdyMpFAIz()) {
         var2 += Files.size(var5);
      }

      return var2;
   }

   private CQYRrbmGSr.NXVRekYVDu mvpazzprHg(String var1) {
      for (CQYRrbmGSr.NXVRekYVDu var3 : this.fMpGvyheCp.values()) {
         if (var1.equals(var3.name)) {
            return var3;
         }
      }

      return null;
   }

   private List<Path> mIdyMpFAIz() throws IOException {
      try (Stream var1 = Files.list(this.dir)) {
         return var1.filter(var0 -> var0.getFileName().toString().endsWith(".sst")).sorted().toList();
      }
   }

   private void mNviiXzyrJ(ByteBuffer var1) throws IOException {
      CQYRrbmGSr.NXVRekYVDu var2 = this.fMpGvyheCp.get(0);
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      String var5 = null;
      boolean var6 = false;
      Long var7 = null;

      while (var1.hasRemaining()) {
         int var8 = varint32(var1);
         switch (var8) {
            case 1:
               String var18 = new String(myypgbKyLE(var1), StandardCharsets.US_ASCII);
               if (!var18.equals("leveldb.BytewiseComparator")) {
                  throw new IOException("rocksdb comparator " + var18 + " isnt bytewise");
               }
               break;
            case 2:
               var7 = varint64(var1);
               break;
            case 3:
            case 4:
            case 9:
            case 10:
               varint64(var1);
               break;
            case 5:
               varint32(var1);
               myypgbKyLE(var1);
               break;
            case 6:
               varint32(var1);
               var4.add(varint64(var1));
               break;
            case 7:
               varint32(var1);
               long var17 = varint64(var1);
               long var21 = varint64(var1);
               myypgbKyLE(var1);
               myypgbKyLE(var1);
               var3.add(new long[]{var17, var21});
               break;
            case 100:
            case 102:
            case 103:
               varint32(var1);
               long var16 = varint64(var1);
               if (var8 == 102) {
                  varint32(var1);
               }

               long var11 = varint64(var1);
               myypgbKyLE(var1);
               myypgbKyLE(var1);
               varint64(var1);
               varint64(var1);
               if (var8 == 103) {
                  while (true) {
                     int var13 = varint32(var1);
                     if (var13 == 1) {
                        break;
                     }

                     myypgbKyLE(var1);
                  }
               }

               var3.add(new long[]{var16, var11});
               break;
            case 200:
               int var9 = varint32(var1);
               var2 = this.fMpGvyheCp.computeIfAbsent(var9, var0 -> new CQYRrbmGSr.NXVRekYVDu(var0, null));
               break;
            case 201:
               var5 = new String(myypgbKyLE(var1), StandardCharsets.UTF_8);
               break;
            case 202:
               var6 = true;
               break;
            case 203:
            case 300:
               varint32(var1);
               break;
            case 400:
               varint64(var1);
               varint64(var1);
               varint64(var1);
               myypgbKyLE(var1);
               myypgbKyLE(var1);
               break;
            case 401:
               varint64(var1);
               varint64(var1);
               varint64(var1);
               break;
            default:
               if ((var8 & 8192) == 0) {
                  throw new IOException("rocksdb manifest has an unknown entry " + var8);
               }

               myypgbKyLE(var1);
         }
      }

      if (var5 != null) {
         var2.name = var5;
      }

      if (var6) {
         this.fMpGvyheCp.remove(var2.id);
      } else {
         for (Long var19 : var4) {
            var2.files.remove(var19);
         }

         for (long[] var20 : var3) {
            var2.files.put(var20[0], var20[1]);
         }

         if (var7 != null) {
            var2.fTFsvBospD = var7;
         }
      }
   }

   public void scan(String var1, CQYRrbmGSr.NkJusMESPt var2, LongConsumer var3) throws IOException {
      CQYRrbmGSr.NXKeJXBqTc var4 = this.open(var1, var3);
      PriorityQueue var5 = new PriorityQueue<>(CQYRrbmGSr.NMpVYditqa.ORDER);

      for (CQYRrbmGSr.NMpVYditqa var7 : var4.sources) {
         if (var7.next()) {
            var5.add(var7);
         }
      }

      this.merge(var5, var4.tombstones, var2, null);
   }

   private CQYRrbmGSr.NXKeJXBqTc open(String var1, @Nullable LongConsumer var2) throws IOException {
      CQYRrbmGSr.NXVRekYVDu var3 = this.mvpazzprHg(var1);
      if (var3 == null && !this.fmHCoZqHNO) {
         throw new IOException("rocksdb has no column family " + var1);
      }

      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      if (this.fmHCoZqHNO) {
         for (Path var9 : this.mIdyMpFAIz()) {
            var6.add(var9);
            var7.add(Files.size(var9));
         }
      } else {
         for (Entry var14 : var3.files.entrySet()) {
            Path var10 = this.dir.resolve(String.format("%06d.sst", var14.getKey()));
            var6.add(Files.exists(var10) ? var10 : this.dir.resolve(var14.getKey() + ".sst"));
            var7.add((Long)var14.getValue());
         }
      }

      for (int var13 = 0; var13 < var6.size(); var13++) {
         try {
            CQYRrbmGSr.NmflFuFGkp var15 = this.table((Path)var6.get(var13));
            if (!this.fmHCoZqHNO || var1.equals(var15.fHHUpUuTcB)) {
               var4.addAll(var15.ffKxUusAnn);
               var5.add(new CQYRrbmGSr.NxCtLKiBmi(var15, (Long)var7.get(var13), var2));
            }
         } catch (IOException | RuntimeException var11) {
            this.fecvpmcUJb++;
            SGVulkanite.LOGGER.warn("Rocksdb table {} unreadable, left out", var6.get(var13), var11);
         }
      }

      var5.add(this.mnCpbCpzsb(var3 == null ? -1 : var3.id, var3 == null ? 0L : var3.fTFsvBospD, var1, var4));
      return new CQYRrbmGSr.NXKeJXBqTc(var5, var4);
   }

   private void merge(PriorityQueue<CQYRrbmGSr.NMpVYditqa> var1, List<CQYRrbmGSr.NseKJbKoRI> var2, CQYRrbmGSr.NkJusMESPt var3, byte @Nullable [] var4) throws IOException {
      byte[] var5 = null;

      while (!var1.isEmpty()) {
         CQYRrbmGSr.NMpVYditqa var6 = (CQYRrbmGSr.NMpVYditqa)var1.poll();
         byte[] var7 = var6.key();
         if (var4 != null && Arrays.compareUnsigned(var7, var4) >= 0) {
            return;
         }

         if (var5 == null || !Arrays.equals(var5, var7)) {
            var5 = var7;
            if (var6.type() == 1 && !mgtNBeNyJU(var2, var7, var6.sequence()) && !var3.entry(var7, var6.value())) {
               return;
            }
         }

         boolean var8;
         try {
            var8 = var6.next();
         } catch (IOException | RuntimeException var10) {
            this.fecvpmcUJb++;
            SGVulkanite.LOGGER.warn("Rocksdb table in {} damaged, the rest of it is left out", this.dir, var10);
            var8 = false;
         }

         if (var8) {
            var1.add(var6);
         }
      }
   }

   public CQYRrbmGSr.NkGcynQeOz ranges(String var1) throws IOException {
      return new CQYRrbmGSr.NkGcynQeOz(this.open(var1, null));
   }

   private static boolean mgtNBeNyJU(List<CQYRrbmGSr.NseKJbKoRI> var0, byte[] var1, long var2) {
      for (CQYRrbmGSr.NseKJbKoRI var5 : var0) {
         if (Long.compareUnsigned(var5.sequence, var2) > 0 && Arrays.compareUnsigned(var5.start, var1) <= 0 && Arrays.compareUnsigned(var1, var5.end) < 0) {
            return true;
         }
      }

      return false;
   }

   private CQYRrbmGSr.NmflFuFGkp table(Path var1) throws IOException {
      ByteBuffer var2;
      try (FileChannel var3 = FileChannel.open(var1, StandardOpenOption.READ)) {
         var2 = var3.map(MapMode.READ_ONLY, 0L, var3.size(), this.fqXLHMyWfK).asByteBuffer();
      } catch (UnsupportedOperationException var8) {
         throw new IOException("rocksdb table " + var1.getFileName() + " is over 2 gb", var8);
      }

      var2.order(ByteOrder.LITTLE_ENDIAN);
      return new CQYRrbmGSr.NmflFuFGkp(var2, this);
   }

   private static int msSyWCGDnV(int var0) throws IOException {
      if (var0 >= 0 && var0 <= 67108864) {
         return var0;
      } else {
         throw new IOException("rocksdb block size " + var0 + " makes no sense");
      }
   }

   private static byte[] mkByetZuOh(ByteBuffer var0) {
      byte[] var1 = new byte[var0.remaining()];
      var0.get(var1);
      return var1;
   }

   private static byte[] mKbENhUAOH(byte[] var0, int var1) throws IOException {
      for (boolean var5 : new boolean[]{true, false}) {
         Inflater var6 = new Inflater(var5);

         try {
            var6.setInput(var0);
            ByteArrayOutputStream var7 = new ByteArrayOutputStream(var1 > 0 ? var1 : var0.length * 4);
            byte[] var8 = new byte[65536];

            while (!var6.finished()) {
               int var9 = var6.inflate(var8);
               if (var9 == 0 && (var6.needsInput() || var6.needsDictionary())) {
                  break;
               }

               var7.write(var8, 0, var9);
            }

            if (var6.finished() && (var1 < 0 || var7.size() == var1)) {
               return var7.toByteArray();
            }
         } catch (DataFormatException var13) {
         } finally {
            var6.end();
         }
      }

      throw new IOException("rocksdb zlib block unreadable");
   }

   private static int mzQDxrqSTh(ByteBuffer var0) {
      int var1 = var0.limit();
      int var2 = var0.getInt(var1 - 4);
      int var3 = var2 & 2147483647;
      int var4 = var1 - 4;
      if (var2 < 0) {
         int var5 = var0.getShort(var4 - 2) & '\uffff';
         var4 -= 2 + var5;
      }

      return var4 - 4 * var3;
   }

   private static void mgzyMvmNXI(ByteBuffer var0, CQYRrbmGSr.NJLYuNEPqm var1) throws IOException {
      int var2 = mzQDxrqSTh(var0);
      ByteBuffer var3 = var0.duplicate().order(ByteOrder.LITTLE_ENDIAN);
      var3.position(0);
      byte[] var4 = new byte[0];

      while (var3.position() < var2) {
         int var5 = varint32(var3);
         int var6 = varint32(var3);
         int var7 = varint32(var3);
         var4 = Arrays.copyOf(var4, var5 + var6);
         var3.get(var4, var5, var6);
         ByteBuffer var8 = var3.slice(var3.position(), var7).order(ByteOrder.LITTLE_ENDIAN);
         var3.position(var3.position() + var7);
         if (!var1.entry((byte[])var4.clone(), var8)) {
            return;
         }
      }
   }

   private static void maKMmaggrQ(ByteBuffer var0, boolean var1, boolean var2, List<long[]> var3, List<byte[]> var4) throws IOException {
      int var5 = mzQDxrqSTh(var0);
      ByteBuffer var6 = var0.duplicate().order(ByteOrder.LITTLE_ENDIAN);
      var6.position(0);
      long var7 = -1L;
      long var9 = 0L;
      byte[] var11 = new byte[0];

      while (var6.position() < var5) {
         int var12 = varint32(var6);
         int var13 = varint32(var6);
         int var14 = var1 ? -1 : varint32(var6);
         if (var12 > var11.length || var13 > var6.remaining()) {
            throw new IOException("rocksdb index entry makes no sense");
         }

         var11 = Arrays.copyOf(var11, var12 + var13);
         var6.get(var11, var12, var13);
         var4.add(var11);
         int var15 = var6.position();
         long var16;
         long var18;
         if (var1 && var12 != 0) {
            long var20 = maxgGUTMKy(var6);
            var16 = var7 + var9 + 5L;
            var18 = var9 + var20;
         } else {
            var16 = varint64(var6);
            var18 = varint64(var6);
         }

         if (var2) {
            myypgbKyLE(var6);
         }

         if (var14 >= 0) {
            var6.position(var15 + var14);
         }

         var7 = var16;
         var9 = var18;
         var3.add(new long[]{var16, var18});
      }
   }

   private CQYRrbmGSr.NMpVYditqa mnCpbCpzsb(int var1, long var2, String var4, List<CQYRrbmGSr.NseKJbKoRI> var5) throws IOException {
      final ArrayList var6 = new ArrayList();

      List var7;
      try (Stream var8 = Files.list(this.dir)) {
         var7 = var8.filter(var0 -> var0.getFileName().toString().endsWith(".log")).sorted().toList();
      }

      int var20 = var1 >= 0 ? var1 : (var4.equals("default") ? 0 : -2);

      for (Path var10 : var7) {
         long var11;
         try {
            var11 = Long.parseLong(var10.getFileName().toString().replace(".log", ""));
         } catch (NumberFormatException var19) {
            continue;
         }

         if (var11 >= var2 && var20 != -2) {
            for (byte[] var14 : mBJWgbdtVa(var10)) {
               try {
                  mENpUNSPnd(ByteBuffer.wrap(var14).order(ByteOrder.LITTLE_ENDIAN), var20, var6, var5);
               } catch (IOException | RuntimeException var17) {
                  this.fecvpmcUJb++;
                  SGVulkanite.LOGGER.warn("Rocksdb wal record in {} unreadable, left out", var10, var17);
               }
            }
         }
      }

      var6.sort((var0, var1x) -> {
         int var2x = Arrays.compareUnsigned(var0.key, var1x.key);
         return var2x != 0 ? var2x : Long.compareUnsigned(var1x.sequence, var0.sequence);
      });
      return new CQYRrbmGSr.NMpVYditqa() {
         private int flpADCEHnF = -1;

         @Override
         boolean next() {
            return ++this.flpADCEHnF < var6.size();
         }

         @Override
         boolean seek(byte[] var1) {
            int var2x = 0;
            int var3 = var6.size();

            while (var2x < var3) {
               int var4x = var2x + var3 >>> 1;
               if (Arrays.compareUnsigned(((CQYRrbmGSr.NSRCzTjrEu)var6.get(var4x)).key, var1) < 0) {
                  var2x = var4x + 1;
               } else {
                  var3 = var4x;
               }
            }

            this.flpADCEHnF = var2x;
            return var2x < var6.size();
         }

         @Override
         byte[] key() {
            return ((CQYRrbmGSr.NSRCzTjrEu)var6.get(this.flpADCEHnF)).key;
         }

         @Override
         long sequence() {
            return ((CQYRrbmGSr.NSRCzTjrEu)var6.get(this.flpADCEHnF)).sequence;
         }

         @Override
         int type() {
            return ((CQYRrbmGSr.NSRCzTjrEu)var6.get(this.flpADCEHnF)).type;
         }

         @Override
         ByteBuffer value() {
            return ByteBuffer.wrap(((CQYRrbmGSr.NSRCzTjrEu)var6.get(this.flpADCEHnF)).value);
         }
      };
   }

   private static void mENpUNSPnd(ByteBuffer var0, int var1, List<CQYRrbmGSr.NSRCzTjrEu> var2, List<CQYRrbmGSr.NseKJbKoRI> var3) throws IOException {
      if (var0.remaining() >= 12) {
         long var4 = var0.getLong();
         var0.getInt();

         while (var0.hasRemaining()) {
            int var6 = var0.get() & 255;
            int var7 = 0;
            switch (var6) {
               case 4:
               case 5:
               case 6:
               case 8:
               case 14:
               case 16:
               case 23:
               case 25:
                  var7 = varint32(var0);
               case 7:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 15:
               case 17:
               case 18:
               case 19:
               case 20:
               case 21:
               case 22:
               case 24:
            }

            switch (var6) {
               case 0:
               case 4:
               case 7:
               case 8:
                  byte[] var11 = myypgbKyLE(var0);
                  if (var7 == var1) {
                     var2.add(new CQYRrbmGSr.NSRCzTjrEu(var11, var4, 0, null));
                  }

                  var4++;
                  break;
               case 1:
               case 5:
                  byte[] var10 = myypgbKyLE(var0);
                  byte[] var12 = myypgbKyLE(var0);
                  if (var7 == var1) {
                     var2.add(new CQYRrbmGSr.NSRCzTjrEu(var10, var4, 1, var12));
                  }

                  var4++;
                  break;
               case 2:
               case 6:
               case 16:
               case 17:
               case 22:
               case 23:
               case 24:
               case 25:
                  myypgbKyLE(var0);
                  myypgbKyLE(var0);
                  var4++;
                  break;
               case 3:
               case 10:
               case 11:
               case 12:
                  myypgbKyLE(var0);
               case 9:
               case 13:
               case 18:
               case 19:
                  break;
               case 14:
               case 15:
                  byte[] var8 = myypgbKyLE(var0);
                  byte[] var9 = myypgbKyLE(var0);
                  if (var7 == var1) {
                     var3.add(new CQYRrbmGSr.NseKJbKoRI(var8, var9, var4));
                  }

                  var4++;
                  break;
               case 20:
                  myypgbKyLE(var0);
                  var4++;
                  break;
               case 21:
                  myypgbKyLE(var0);
                  myypgbKyLE(var0);
                  break;
               default:
                  throw new IOException("rocksdb wal entry " + var6 + " unknown");
            }
         }
      }
   }

   private static List<byte[]> mBJWgbdtVa(Path var0) throws IOException {
      byte[] var1 = Files.readAllBytes(var0);
      ArrayList var2 = new ArrayList();
      ByteArrayOutputStream var3 = null;
      char var4 = '耀';

      for (char var5 = 0; var5 < var1.length; var5 += var4) {
         int var6 = var5;
         int var7 = Math.min(var5 + var4, var1.length);

         while (var6 + 7 <= var7) {
            int var8 = var1[var6 + 4] & 255 | (var1[var6 + 5] & 255) << 8;
            int var9 = var1[var6 + 6] & 255;
            int var10 = (var9 < 5 || var9 > 8) && var9 != 11 ? 7 : 11;
            if (var9 == 0 && var8 == 0) {
               break;
            }

            if (var6 + var10 + var8 > var7) {
               return var2;
            }

            int var11 = var6 + var10;
            int var12 = var9 >= 5 && var9 <= 8 ? var9 - 4 : var9;
            switch (var12) {
               case 1:
                  var2.add(Arrays.copyOfRange(var1, var11, var11 + var8));
                  break;
               case 2:
                  var3 = new ByteArrayOutputStream();
                  var3.write(var1, var11, var8);
                  break;
               case 3:
                  if (var3 != null) {
                     var3.write(var1, var11, var8);
                  }
                  break;
               case 4:
                  if (var3 != null) {
                     var3.write(var1, var11, var8);
                     var2.add(var3.toByteArray());
                     var3 = null;
                  }
               case 5:
               case 6:
               case 7:
               case 8:
               default:
                  break;
               case 9:
                  if (var8 > 0 && var1[var11] != 0) {
                     SGVulkanite.LOGGER.warn("Rocksdb wal {} is compressed, whats only in it is left out", var0);
                     return var2;
                  }
            }

            var6 += var10 + var8;
         }
      }

      return var2;
   }

   private static long[] mPzRseASwm(ByteBuffer var0) {
      return new long[]{varint64(var0), varint64(var0)};
   }

   static int varint32(ByteBuffer var0) {
      return (int)varint64(var0);
   }

   static long varint64(ByteBuffer var0) {
      long var1 = 0L;

      for (byte var3 = 0; var3 < 64; var3 += 7) {
         int var4 = var0.get() & 255;
         var1 |= (long)(var4 & 127) << var3;
         if ((var4 & 128) == 0) {
            return var1;
         }
      }

      throw new IllegalArgumentException("varint too long");
   }

   private static long maxgGUTMKy(ByteBuffer var0) {
      long var1 = varint64(var0);
      return var1 >>> 1 ^ -(var1 & 1L);
   }

   private static byte[] myypgbKyLE(ByteBuffer var0) {
      int var1 = varint32(var0);
      if (var1 >= 0 && var1 <= var0.remaining()) {
         byte[] var2 = new byte[var1];
         var0.get(var2);
         return var2;
      } else {
         throw new IllegalArgumentException("rocksdb slice longer than whats left");
      }
   }

   @Override
   public void close() throws IOException {
      this.fqXLHMyWfK.close();
   }

   private interface NJLYuNEPqm {
      boolean entry(byte[] var1, ByteBuffer var2) throws IOException;
   }

   private abstract static class NMpVYditqa {
      static final Comparator<CQYRrbmGSr.NMpVYditqa> ORDER = (var0, var1) -> {
         int var2 = Arrays.compareUnsigned(var0.key(), var1.key());
         return var2 != 0 ? var2 : Long.compareUnsigned(var1.sequence(), var0.sequence());
      };

      abstract boolean next() throws IOException;

      abstract boolean seek(byte[] var1) throws IOException;

      abstract byte[] key();

      abstract long sequence();

      abstract int type();

      abstract ByteBuffer value();
   }

   private record NSRCzTjrEu(byte[] key, long sequence, int type, byte[] value) {
   }

   private record NXKeJXBqTc(List<CQYRrbmGSr.NMpVYditqa> sources, List<CQYRrbmGSr.NseKJbKoRI> tombstones) {
   }

   private static final class NXVRekYVDu {
      final int id;
      String name;
      final Map<Long, Long> files = new LinkedHashMap<>();
      long fTFsvBospD;

      NXVRekYVDu(int var1, String var2) {
         this.id = var1;
         this.name = var2;
      }
   }

   public final class NkGcynQeOz {
      private final CQYRrbmGSr.NXKeJXBqTc fQsxRpiWOJ;

      private NkGcynQeOz(CQYRrbmGSr.NXKeJXBqTc nullx) {
         this.fQsxRpiWOJ = nullx;
      }

      public void mNlATxYGGV(byte[] var1, byte[] var2, CQYRrbmGSr.NkJusMESPt var3) throws IOException {
         PriorityQueue var4 = new PriorityQueue<>(CQYRrbmGSr.NMpVYditqa.ORDER);

         for (CQYRrbmGSr.NMpVYditqa var6 : this.fQsxRpiWOJ.sources) {
            try {
               if (var6.seek(var1)) {
                  var4.add(var6);
               }
            } catch (IOException | RuntimeException var8) {
               CQYRrbmGSr.this.fecvpmcUJb++;
            }
         }

         CQYRrbmGSr.this.merge(var4, this.fQsxRpiWOJ.tombstones, var3, var2);
      }
   }

   public interface NkJusMESPt {
      boolean entry(byte[] var1, ByteBuffer var2) throws IOException;
   }

   private static final class NmflFuFGkp {
      final ByteBuffer data;
      final int fjtWZZdrvD;
      final long[] fgOckuXGcQ;
      final long[] fCwOjNclVR;
      final byte[][] fiftAurkxf;
      final List<CQYRrbmGSr.NseKJbKoRI> ffKxUusAnn = new ArrayList<>();
      String fHHUpUuTcB;

      NmflFuFGkp(ByteBuffer var1, CQYRrbmGSr var2) throws IOException {
         this.data = var1;
         int var3 = var1.limit();
         long var4 = var1.getLong(var3 - 8);
         long[] var7 = null;
         long[] var6;
         if (var4 == -2646017456237118633L) {
            this.fjtWZZdrvD = 0;
            ByteBuffer var8 = var1.slice(var3 - 48, 40).order(ByteOrder.LITTLE_ENDIAN);
            var6 = CQYRrbmGSr.mPzRseASwm(var8);
            var7 = CQYRrbmGSr.mPzRseASwm(var8);
         } else {
            if (var4 != -8583225683332509705L) {
               throw new IOException("not a rocksdb block based table");
            }

            this.fjtWZZdrvD = var1.getInt(var3 - 12);
            int var21 = var3 - 53;
            if (this.fjtWZZdrvD >= 6) {
               int var9 = var1.getInt(var21 + 1 + 12);
               var6 = new long[]{var21 - 5 - var9, var9};
            } else {
               ByteBuffer var23 = var1.slice(var21 + 1, 40).order(ByteOrder.LITTLE_ENDIAN);
               var6 = CQYRrbmGSr.mPzRseASwm(var23);
               var7 = CQYRrbmGSr.mPzRseASwm(var23);
            }
         }

         long[] var22 = new long[]{-1L, -1L};
         ArrayList var24 = new ArrayList();
         ArrayList var10 = new ArrayList();
         CQYRrbmGSr.mgzyMvmNXI(this.mynaTKiExT(var6), (var3x, var4x) -> {
            String var5 = new String(var3x, StandardCharsets.UTF_8);
            switch (var5) {
               case "rocksdb.index":
                  long[] var8x = CQYRrbmGSr.mPzRseASwm(var4x);
                  var22[0] = var8x[0];
                  var22[1] = var8x[1];
                  break;
               case "rocksdb.range_del":
                  var24.add(CQYRrbmGSr.mPzRseASwm(var4x));
                  break;
               case "rocksdb.properties":
                  var10.add(CQYRrbmGSr.mPzRseASwm(var4x));
            }

            return true;
         });
         boolean[] var11 = new boolean[]{this.fjtWZZdrvD >= 4};
         boolean[] var12 = new boolean[]{false};
         int[] var13 = new int[]{0};
         if (!var10.isEmpty()) {
            CQYRrbmGSr.mgzyMvmNXI(this.mynaTKiExT((long[])var10.get(0)), (var4x, var5) -> {
               String var6x = new String(var4x, StandardCharsets.UTF_8);
               switch (var6x) {
                  case "rocksdb.index.value.is.delta.encoded":
                     var11[0] = CQYRrbmGSr.varint64(var5) != 0L;
                     break;
                  case "rocksdb.index.key.is.user.key":
                     var12[0] = CQYRrbmGSr.varint64(var5) != 0L;
                     break;
                  case "rocksdb.block.based.table.index.type":
                     if (var5.remaining() >= 4) {
                        var13[0] = var5.order(ByteOrder.LITTLE_ENDIAN).getInt(var5.position());
                     }
                     break;
                  case "rocksdb.column.family.name":
                     byte[] var9x = new byte[var5.remaining()];
                     var5.duplicate().get(var9x);
                     this.fHHUpUuTcB = new String(var9x, StandardCharsets.UTF_8);
               }

               return true;
            });
         }

         if (var7 == null) {
            if (var22[0] < 0L) {
               throw new IOException("rocksdb table w/o an index");
            }

            var7 = var22;
         }

         for (long[] var15 : var24) {
            CQYRrbmGSr.mgzyMvmNXI(this.mynaTKiExT(var15), (var1x, var2x) -> {
               byte[] var3x = Arrays.copyOf(var1x, var1x.length - 8);
               long var4x = ByteBuffer.wrap(var1x, var1x.length - 8, 8).order(ByteOrder.LITTLE_ENDIAN).getLong();
               byte[] var6x = new byte[var2x.remaining()];
               var2x.duplicate().get(var6x);
               this.ffKxUusAnn.add(new CQYRrbmGSr.NseKJbKoRI(var3x, var6x, var4x >>> 8));
               return true;
            });
         }

         ArrayList var25 = new ArrayList();
         ArrayList var26 = new ArrayList();
         if (var13[0] == 2) {
            ArrayList var16 = new ArrayList();
            CQYRrbmGSr.maKMmaggrQ(this.mynaTKiExT(var7), var11[0], false, var16, new ArrayList<>());

            for (long[] var18 : var16) {
               try {
                  CQYRrbmGSr.maKMmaggrQ(this.mynaTKiExT(var18), var11[0], false, var25, var26);
               } catch (IOException | RuntimeException var20) {
                  var2.fecvpmcUJb++;
                  SGVulkanite.LOGGER.warn("Rocksdb index partition unreadable, its blocks are left out", var20);
               }
            }
         } else {
            CQYRrbmGSr.maKMmaggrQ(this.mynaTKiExT(var7), var11[0], var13[0] == 3, var25, var26);
         }

         this.fgOckuXGcQ = var25.stream().mapToLong(var0 -> var0[0]).toArray();
         this.fCwOjNclVR = var25.stream().mapToLong(var0 -> var0[1]).toArray();
         this.fiftAurkxf = new byte[var26.size()][];

         for (int var27 = 0; var27 < var26.size(); var27++) {
            byte[] var28 = (byte[])var26.get(var27);
            this.fiftAurkxf[var27] = !var12[0] && var28.length >= 8 ? Arrays.copyOf(var28, var28.length - 8) : var28;
         }
      }

      ByteBuffer mynaTKiExT(long[] var1) throws IOException {
         int var2 = (int)var1[0];
         int var3 = (int)var1[1];
         int var4 = this.data.get(var2 + var3) & 255;
         ByteBuffer var5 = this.data.slice(var2, var3).order(ByteOrder.LITTLE_ENDIAN);
         if (var4 == 0) {
            return var5;
         }

         byte[] var6 = switch (var4) {
            case 1 -> CAFBkUuNDC.mXsmpUvUTa(CQYRrbmGSr.mkByetZuOh(var5));
            case 2 -> {
               int var10 = this.fjtWZZdrvD >= 2 ? CQYRrbmGSr.msSyWCGDnV(CQYRrbmGSr.varint32(var5)) : -1;
               yield CQYRrbmGSr.mKbENhUAOH(CQYRrbmGSr.mkByetZuOh(var5), var10);
            }
            case 4, 5 -> {
               int var9 = CQYRrbmGSr.msSyWCGDnV(CQYRrbmGSr.varint32(var5));
               yield CBOzTBrObt.mZXknkYTYs(CQYRrbmGSr.mkByetZuOh(var5), var9);
            }
            case 7, 64 -> {
               int var7 = CQYRrbmGSr.varint32(var5);
               byte[] var8 = CimrTkITfL.decompress(CQYRrbmGSr.mkByetZuOh(var5));
               if (var8.length != var7) {
                  throw new IOException("rocksdb zstd block size mismatch");
               }

               yield var8;
            }
            default -> throw new IOException("rocksdb block compression " + var4 + " (bzip2 or xpress) cant be read");
         };
         return ByteBuffer.wrap(var6).order(ByteOrder.LITTLE_ENDIAN);
      }
   }

   private record NseKJbKoRI(byte[] start, byte[] end, long sequence) {
   }

   private final class NxCtLKiBmi extends CQYRrbmGSr.NMpVYditqa {
      private final CQYRrbmGSr.NmflFuFGkp table;
      private final long fSbQLRKkeh;
      private final LongConsumer fLHJMzkTyE;
      private int fgfMWNCDLj = -1;
      private ByteBuffer fiHwhgQHhR;
      private int fyoZQOYytt;
      private byte[] fkSEwgfhyS = new byte[0];
      private byte[] fCWDXRtPLB;
      private long sequence;
      private int type;
      private ByteBuffer value;

      NxCtLKiBmi(CQYRrbmGSr.NmflFuFGkp nullx, long nullxx, LongConsumer nullxxx) {
         this.table = nullx;
         this.fSbQLRKkeh = nullxx;
         this.fLHJMzkTyE = nullxxx;
      }

      @Override
      boolean seek(byte[] var1) throws IOException {
         byte[][] var2 = this.table.fiftAurkxf;
         int var3 = 0;
         int var4 = var2.length;
         if (var2.length == this.table.fgOckuXGcQ.length) {
            while (var3 < var4) {
               int var5 = var3 + var4 >>> 1;
               if (Arrays.compareUnsigned(var2[var5], var1) < 0) {
                  var3 = var5 + 1;
               } else {
                  var4 = var5;
               }
            }
         } else {
            var3 = 0;
         }

         this.fgfMWNCDLj = var3 - 1;
         this.fiHwhgQHhR = null;

         while (this.next()) {
            if (Arrays.compareUnsigned(this.fCWDXRtPLB, var1) >= 0) {
               return true;
            }
         }

         return false;
      }

      @Override
      boolean next() throws IOException {
         while (this.fiHwhgQHhR == null || this.fiHwhgQHhR.position() >= this.fyoZQOYytt) {
            int var1 = this.table.fgOckuXGcQ.length;
            if (++this.fgfMWNCDLj >= var1) {
               if (this.fLHJMzkTyE != null && var1 > 0) {
                  this.fLHJMzkTyE.accept(this.fSbQLRKkeh / var1 + this.fSbQLRKkeh % var1);
               }

               return false;
            }

            if (this.fLHJMzkTyE != null && this.fgfMWNCDLj > 0) {
               this.fLHJMzkTyE.accept(this.fSbQLRKkeh / var1);
            }

            try {
               ByteBuffer var2 = this.table.mynaTKiExT(new long[]{this.table.fgOckuXGcQ[this.fgfMWNCDLj], this.table.fCwOjNclVR[this.fgfMWNCDLj]});
               this.fyoZQOYytt = CQYRrbmGSr.mzQDxrqSTh(var2);
               this.fiHwhgQHhR = var2.duplicate().order(ByteOrder.LITTLE_ENDIAN);
               this.fiHwhgQHhR.position(0);
               this.fkSEwgfhyS = new byte[0];
            } catch (IOException | RuntimeException var7) {
               CQYRrbmGSr.this.fecvpmcUJb++;
               SGVulkanite.LOGGER.warn("Rocksdb data block unreadable, left out", var7);
               this.fiHwhgQHhR = null;
            }
         }

         int var8 = CQYRrbmGSr.varint32(this.fiHwhgQHhR);
         int var9 = CQYRrbmGSr.varint32(this.fiHwhgQHhR);
         int var3 = CQYRrbmGSr.varint32(this.fiHwhgQHhR);
         this.fkSEwgfhyS = Arrays.copyOf(this.fkSEwgfhyS, var8 + var9);
         this.fiHwhgQHhR.get(this.fkSEwgfhyS, var8, var9);
         this.value = this.fiHwhgQHhR.slice(this.fiHwhgQHhR.position(), var3);
         this.fiHwhgQHhR.position(this.fiHwhgQHhR.position() + var3);
         int var4 = this.fkSEwgfhyS.length - 8;
         this.fCWDXRtPLB = Arrays.copyOf(this.fkSEwgfhyS, var4);
         long var5 = ByteBuffer.wrap(this.fkSEwgfhyS, var4, 8).order(ByteOrder.LITTLE_ENDIAN).getLong();
         this.sequence = var5 >>> 8;
         this.type = (int)(var5 & 255L);
         return true;
      }

      @Override
      byte[] key() {
         return this.fCWDXRtPLB;
      }

      @Override
      long sequence() {
         return this.sequence;
      }

      @Override
      int type() {
         return this.type;
      }

      @Override
      ByteBuffer value() {
         return this.value;
      }
   }
}
