package mobius.sgvulkanite.pf47f8a2d;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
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

public final class CtDTSgEczA implements AutoCloseable {
   private static final long fTlAklooZf = -8583225683332509705L;
   private static final long fJHbkDndHM = -2646017456237118633L;
   private static final int fKminBMawu = 0;
   private static final int fNOrLRWreV = 1;
   private static final int fszVlCWMAO = 7;
   private static final int fiPHhVotel = 15;
   private final Path dir;
   private final Map<Integer, CtDTSgEczA.NhdryjkVAX> flfngMJlLl = new LinkedHashMap<>();
   private boolean fsikHuTmQp;
   private int fhSanEnPTk;

   private CtDTSgEczA(Path var1) {
      this.dir = var1;
      this.flfngMJlLl.put(0, new CtDTSgEczA.NhdryjkVAX(0, "default"));
   }

   public static CtDTSgEczA open(Path var0) throws IOException {
      CtDTSgEczA var1 = new CtDTSgEczA(var0);

      try {
         Path var2 = null;
         Path var3 = var0.resolve("CURRENT");
         if (Files.isRegularFile(var3)) {
            var2 = var0.resolve(Files.readString(var3, StandardCharsets.US_ASCII).trim());
         }

         if (var2 == null || !Files.isRegularFile(var2)) {
            var2 = mntbyLLaVW(var0, "MANIFEST-");
         }

         if (var2 == null) {
            throw new IOException("no manifest");
         }

         for (byte[] var5 : myebDvkFEV(var2)) {
            var1.mgoVzHxfXd(ByteBuffer.wrap(var5).order(ByteOrder.LITTLE_ENDIAN));
         }
      } catch (IOException | RuntimeException var6) {
         SGVulkanite.LOGGER.warn("Rocksdb manifest in {} unreadable ({}), reading every table file there", var0, var6.toString());
         var1.flfngMJlLl.clear();
         var1.flfngMJlLl.put(0, new CtDTSgEczA.NhdryjkVAX(0, "default"));
         var1.fsikHuTmQp = true;
      }

      return var1;
   }

   private static Path mntbyLLaVW(Path var0, String var1) throws IOException {
      try (Stream var2 = Files.list(var0)) {
         return var2.filter(var1x -> var1x.getFileName().toString().startsWith(var1))
            .max(Comparator.comparing(var0x -> var0x.getFileName().toString()))
            .orElse(null);
      }
   }

   public int damaged() {
      return this.fhSanEnPTk;
   }

   public List<String> familyNames() {
      return this.flfngMJlLl.values().stream().map(var0 -> var0.name).toList();
   }

   public long bytes(String var1) throws IOException {
      if (!this.fsikHuTmQp) {
         CtDTSgEczA.NhdryjkVAX var6 = this.mqNxnRQPXP(var1);
         return var6 == null ? 0L : var6.files.values().stream().mapToLong(Long::longValue).sum();
      }

      long var2 = 0L;

      for (Path var5 : this.mABomLNbyW()) {
         var2 += Files.size(var5);
      }

      return var2;
   }

   private CtDTSgEczA.NhdryjkVAX mqNxnRQPXP(String var1) {
      for (CtDTSgEczA.NhdryjkVAX var3 : this.flfngMJlLl.values()) {
         if (var1.equals(var3.name)) {
            return var3;
         }
      }

      return null;
   }

   private List<Path> mABomLNbyW() throws IOException {
      try (Stream var1 = Files.list(this.dir)) {
         return var1.filter(var0 -> var0.getFileName().toString().endsWith(".sst")).sorted().toList();
      }
   }

   private void mgoVzHxfXd(ByteBuffer var1) throws IOException {
      CtDTSgEczA.NhdryjkVAX var2 = this.flfngMJlLl.get(0);
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      String var5 = null;
      boolean var6 = false;
      Long var7 = null;

      while (var1.hasRemaining()) {
         int var8 = varint32(var1);
         switch (var8) {
            case 1:
               String var18 = new String(mBYAswlPpA(var1), StandardCharsets.US_ASCII);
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
               mBYAswlPpA(var1);
               break;
            case 6:
               varint32(var1);
               var4.add(varint64(var1));
               break;
            case 7:
               varint32(var1);
               long var17 = varint64(var1);
               long var21 = varint64(var1);
               mBYAswlPpA(var1);
               mBYAswlPpA(var1);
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
               mBYAswlPpA(var1);
               mBYAswlPpA(var1);
               varint64(var1);
               varint64(var1);
               if (var8 == 103) {
                  while (true) {
                     int var13 = varint32(var1);
                     if (var13 == 1) {
                        break;
                     }

                     mBYAswlPpA(var1);
                  }
               }

               var3.add(new long[]{var16, var11});
               break;
            case 200:
               int var9 = varint32(var1);
               var2 = this.flfngMJlLl.computeIfAbsent(var9, var0 -> new CtDTSgEczA.NhdryjkVAX(var0, null));
               break;
            case 201:
               var5 = new String(mBYAswlPpA(var1), StandardCharsets.UTF_8);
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
               mBYAswlPpA(var1);
               mBYAswlPpA(var1);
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

               mBYAswlPpA(var1);
         }
      }

      if (var5 != null) {
         var2.name = var5;
      }

      if (var6) {
         this.flfngMJlLl.remove(var2.id);
      } else {
         for (Long var19 : var4) {
            var2.files.remove(var19);
         }

         for (long[] var20 : var3) {
            var2.files.put(var20[0], var20[1]);
         }

         if (var7 != null) {
            var2.fSQogNYdoJ = var7;
         }
      }
   }

   public void scan(String var1, CtDTSgEczA.NSCXsEhgjE var2, LongConsumer var3) throws IOException {
      CtDTSgEczA.NyzqxCiwbP var4 = this.open(var1, var3);
      PriorityQueue var5 = new PriorityQueue<>(CtDTSgEczA.NszgJKswjs.ORDER);

      for (CtDTSgEczA.NszgJKswjs var7 : var4.sources) {
         if (var7.next()) {
            var5.add(var7);
         }
      }

      this.merge(var5, var4.tombstones, var2, null);
   }

   private CtDTSgEczA.NyzqxCiwbP open(String var1, @Nullable LongConsumer var2) throws IOException {
      CtDTSgEczA.NhdryjkVAX var3 = this.mqNxnRQPXP(var1);
      if (var3 == null && !this.fsikHuTmQp) {
         throw new IOException("rocksdb has no column family " + var1);
      }

      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      if (this.fsikHuTmQp) {
         for (Path var9 : this.mABomLNbyW()) {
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
            CtDTSgEczA.NGelnAVvHL var15 = this.table((Path)var6.get(var13));
            if (!this.fsikHuTmQp || var1.equals(var15.fRYjDEhMrw)) {
               var4.addAll(var15.fexVAGvqfV);
               var5.add(new CtDTSgEczA.NUgSmngFYR(var15, (Long)var7.get(var13), var2));
            }
         } catch (IOException | RuntimeException var11) {
            this.fhSanEnPTk++;
            SGVulkanite.LOGGER.warn("Rocksdb table {} unreadable, left out", var6.get(var13), var11);
         }
      }

      var5.add(this.mwolNgfFFu(var3 == null ? -1 : var3.id, var3 == null ? 0L : var3.fSQogNYdoJ, var1, var4));
      return new CtDTSgEczA.NyzqxCiwbP(var5, var4);
   }

   private void merge(PriorityQueue<CtDTSgEczA.NszgJKswjs> var1, List<CtDTSgEczA.NxRKrNxGbj> var2, CtDTSgEczA.NSCXsEhgjE var3, byte @Nullable [] var4) throws IOException {
      byte[] var5 = null;

      while (!var1.isEmpty()) {
         CtDTSgEczA.NszgJKswjs var6 = (CtDTSgEczA.NszgJKswjs)var1.poll();
         byte[] var7 = var6.key();
         if (var4 != null && Arrays.compareUnsigned(var7, var4) >= 0) {
            return;
         }

         if (var5 == null || !Arrays.equals(var5, var7)) {
            var5 = var7;
            if (var6.type() == 1 && !mzuDDkEHXI(var2, var7, var6.sequence()) && !var3.entry(var7, var6.value())) {
               return;
            }
         }

         boolean var8;
         try {
            var8 = var6.next();
         } catch (IOException | RuntimeException var10) {
            this.fhSanEnPTk++;
            SGVulkanite.LOGGER.warn("Rocksdb table in {} damaged, the rest of it is left out", this.dir, var10);
            var8 = false;
         }

         if (var8) {
            var1.add(var6);
         }
      }
   }

   public CtDTSgEczA.NcAzNpOBHP ranges(String var1) throws IOException {
      return new CtDTSgEczA.NcAzNpOBHP(this.open(var1, null));
   }

   private static boolean mzuDDkEHXI(List<CtDTSgEczA.NxRKrNxGbj> var0, byte[] var1, long var2) {
      for (CtDTSgEczA.NxRKrNxGbj var5 : var0) {
         if (Long.compareUnsigned(var5.sequence, var2) > 0 && Arrays.compareUnsigned(var5.start, var1) <= 0 && Arrays.compareUnsigned(var1, var5.end) < 0) {
            return true;
         }
      }

      return false;
   }

   private CtDTSgEczA.NGelnAVvHL table(Path var1) throws IOException {
      MappedByteBuffer var2;
      try (FileChannel var3 = FileChannel.open(var1, StandardOpenOption.READ)) {
         var2 = var3.map(MapMode.READ_ONLY, 0L, var3.size());
      } catch (IllegalArgumentException var8) {
         throw new IOException("rocksdb table " + var1.getFileName() + " is over 2 gb", var8);
      }

      var2.order(ByteOrder.LITTLE_ENDIAN);
      return new CtDTSgEczA.NGelnAVvHL(var2, this);
   }

   private static int msBaQoCBZp(int var0) throws IOException {
      if (var0 >= 0 && var0 <= 67108864) {
         return var0;
      } else {
         throw new IOException("rocksdb block size " + var0 + " makes no sense");
      }
   }

   private static byte[] mhxZpovYrM(ByteBuffer var0) {
      byte[] var1 = new byte[var0.remaining()];
      var0.get(var1);
      return var1;
   }

   private static byte[] mnSPdFbBkj(byte[] var0, int var1) throws IOException {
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

   private static int mhgAXrtMvU(ByteBuffer var0) {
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

   private static void mQLiAckXNe(ByteBuffer var0, CtDTSgEczA.NXRHkfczUC var1) throws IOException {
      int var2 = mhgAXrtMvU(var0);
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

   private static void mBDuvqNUOb(ByteBuffer var0, boolean var1, boolean var2, List<long[]> var3, List<byte[]> var4) throws IOException {
      int var5 = mhgAXrtMvU(var0);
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
            long var20 = mNvAajnfmy(var6);
            var16 = var7 + var9 + 5L;
            var18 = var9 + var20;
         } else {
            var16 = varint64(var6);
            var18 = varint64(var6);
         }

         if (var2) {
            mBYAswlPpA(var6);
         }

         if (var14 >= 0) {
            var6.position(var15 + var14);
         }

         var7 = var16;
         var9 = var18;
         var3.add(new long[]{var16, var18});
      }
   }

   private CtDTSgEczA.NszgJKswjs mwolNgfFFu(int var1, long var2, String var4, List<CtDTSgEczA.NxRKrNxGbj> var5) throws IOException {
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
            for (byte[] var14 : myebDvkFEV(var10)) {
               try {
                  mYAARtbRZu(ByteBuffer.wrap(var14).order(ByteOrder.LITTLE_ENDIAN), var20, var6, var5);
               } catch (IOException | RuntimeException var17) {
                  this.fhSanEnPTk++;
                  SGVulkanite.LOGGER.warn("Rocksdb wal record in {} unreadable, left out", var10, var17);
               }
            }
         }
      }

      var6.sort((var0, var1x) -> {
         int var2x = Arrays.compareUnsigned(var0.key, var1x.key);
         return var2x != 0 ? var2x : Long.compareUnsigned(var1x.sequence, var0.sequence);
      });
      return new CtDTSgEczA.NszgJKswjs() {
         private int fQEDzPZhwG = -1;

         @Override
         boolean next() {
            return ++this.fQEDzPZhwG < var6.size();
         }

         @Override
         boolean seek(byte[] var1) {
            int var2x = 0;
            int var3 = var6.size();

            while (var2x < var3) {
               int var4x = var2x + var3 >>> 1;
               if (Arrays.compareUnsigned(((CtDTSgEczA.NzypElPSBK)var6.get(var4x)).key, var1) < 0) {
                  var2x = var4x + 1;
               } else {
                  var3 = var4x;
               }
            }

            this.fQEDzPZhwG = var2x;
            return var2x < var6.size();
         }

         @Override
         byte[] key() {
            return ((CtDTSgEczA.NzypElPSBK)var6.get(this.fQEDzPZhwG)).key;
         }

         @Override
         long sequence() {
            return ((CtDTSgEczA.NzypElPSBK)var6.get(this.fQEDzPZhwG)).sequence;
         }

         @Override
         int type() {
            return ((CtDTSgEczA.NzypElPSBK)var6.get(this.fQEDzPZhwG)).type;
         }

         @Override
         ByteBuffer value() {
            return ByteBuffer.wrap(((CtDTSgEczA.NzypElPSBK)var6.get(this.fQEDzPZhwG)).value);
         }
      };
   }

   private static void mYAARtbRZu(ByteBuffer var0, int var1, List<CtDTSgEczA.NzypElPSBK> var2, List<CtDTSgEczA.NxRKrNxGbj> var3) throws IOException {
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
                  byte[] var11 = mBYAswlPpA(var0);
                  if (var7 == var1) {
                     var2.add(new CtDTSgEczA.NzypElPSBK(var11, var4, 0, null));
                  }

                  var4++;
                  break;
               case 1:
               case 5:
                  byte[] var10 = mBYAswlPpA(var0);
                  byte[] var12 = mBYAswlPpA(var0);
                  if (var7 == var1) {
                     var2.add(new CtDTSgEczA.NzypElPSBK(var10, var4, 1, var12));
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
                  mBYAswlPpA(var0);
                  mBYAswlPpA(var0);
                  var4++;
                  break;
               case 3:
               case 10:
               case 11:
               case 12:
                  mBYAswlPpA(var0);
               case 9:
               case 13:
               case 18:
               case 19:
                  break;
               case 14:
               case 15:
                  byte[] var8 = mBYAswlPpA(var0);
                  byte[] var9 = mBYAswlPpA(var0);
                  if (var7 == var1) {
                     var3.add(new CtDTSgEczA.NxRKrNxGbj(var8, var9, var4));
                  }

                  var4++;
                  break;
               case 20:
                  mBYAswlPpA(var0);
                  var4++;
                  break;
               case 21:
                  mBYAswlPpA(var0);
                  mBYAswlPpA(var0);
                  break;
               default:
                  throw new IOException("rocksdb wal entry " + var6 + " unknown");
            }
         }
      }
   }

   private static List<byte[]> myebDvkFEV(Path var0) throws IOException {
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

   private static long[] mRsLfjAjfj(ByteBuffer var0) {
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

   private static long mNvAajnfmy(ByteBuffer var0) {
      long var1 = varint64(var0);
      return var1 >>> 1 ^ -(var1 & 1L);
   }

   private static byte[] mBYAswlPpA(ByteBuffer var0) {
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
   }

   private static final class NGelnAVvHL {
      final ByteBuffer data;
      final int fIwvBNOano;
      final long[] fUNjnYoBAJ;
      final long[] fMLMytDSVY;
      final byte[][] fQxtEBpAzU;
      final List<CtDTSgEczA.NxRKrNxGbj> fexVAGvqfV = new ArrayList<>();
      String fRYjDEhMrw;

      NGelnAVvHL(ByteBuffer var1, CtDTSgEczA var2) throws IOException {
         this.data = var1;
         int var3 = var1.limit();
         long var4 = var1.getLong(var3 - 8);
         long[] var7 = null;
         long[] var6;
         if (var4 == -2646017456237118633L) {
            this.fIwvBNOano = 0;
            ByteBuffer var8 = var1.slice(var3 - 48, 40).order(ByteOrder.LITTLE_ENDIAN);
            var6 = CtDTSgEczA.mRsLfjAjfj(var8);
            var7 = CtDTSgEczA.mRsLfjAjfj(var8);
         } else {
            if (var4 != -8583225683332509705L) {
               throw new IOException("not a rocksdb block based table");
            }

            this.fIwvBNOano = var1.getInt(var3 - 12);
            int var21 = var3 - 53;
            if (this.fIwvBNOano >= 6) {
               int var9 = var1.getInt(var21 + 1 + 12);
               var6 = new long[]{var21 - 5 - var9, var9};
            } else {
               ByteBuffer var23 = var1.slice(var21 + 1, 40).order(ByteOrder.LITTLE_ENDIAN);
               var6 = CtDTSgEczA.mRsLfjAjfj(var23);
               var7 = CtDTSgEczA.mRsLfjAjfj(var23);
            }
         }

         long[] var22 = new long[]{-1L, -1L};
         ArrayList var24 = new ArrayList();
         ArrayList var10 = new ArrayList();
         CtDTSgEczA.mQLiAckXNe(this.mrFRHdtcaJ(var6), (var3x, var4x) -> {
            String var5 = new String(var3x, StandardCharsets.UTF_8);
            switch (var5) {
               case "rocksdb.index":
                  long[] var8x = CtDTSgEczA.mRsLfjAjfj(var4x);
                  var22[0] = var8x[0];
                  var22[1] = var8x[1];
                  break;
               case "rocksdb.range_del":
                  var24.add(CtDTSgEczA.mRsLfjAjfj(var4x));
                  break;
               case "rocksdb.properties":
                  var10.add(CtDTSgEczA.mRsLfjAjfj(var4x));
            }

            return true;
         });
         boolean[] var11 = new boolean[]{this.fIwvBNOano >= 4};
         boolean[] var12 = new boolean[]{false};
         int[] var13 = new int[]{0};
         if (!var10.isEmpty()) {
            CtDTSgEczA.mQLiAckXNe(this.mrFRHdtcaJ((long[])var10.get(0)), (var4x, var5) -> {
               String var6x = new String(var4x, StandardCharsets.UTF_8);
               switch (var6x) {
                  case "rocksdb.index.value.is.delta.encoded":
                     var11[0] = CtDTSgEczA.varint64(var5) != 0L;
                     break;
                  case "rocksdb.index.key.is.user.key":
                     var12[0] = CtDTSgEczA.varint64(var5) != 0L;
                     break;
                  case "rocksdb.block.based.table.index.type":
                     if (var5.remaining() >= 4) {
                        var13[0] = var5.order(ByteOrder.LITTLE_ENDIAN).getInt(var5.position());
                     }
                     break;
                  case "rocksdb.column.family.name":
                     byte[] var9x = new byte[var5.remaining()];
                     var5.duplicate().get(var9x);
                     this.fRYjDEhMrw = new String(var9x, StandardCharsets.UTF_8);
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
            CtDTSgEczA.mQLiAckXNe(this.mrFRHdtcaJ(var15), (var1x, var2x) -> {
               byte[] var3x = Arrays.copyOf(var1x, var1x.length - 8);
               long var4x = ByteBuffer.wrap(var1x, var1x.length - 8, 8).order(ByteOrder.LITTLE_ENDIAN).getLong();
               byte[] var6x = new byte[var2x.remaining()];
               var2x.duplicate().get(var6x);
               this.fexVAGvqfV.add(new CtDTSgEczA.NxRKrNxGbj(var3x, var6x, var4x >>> 8));
               return true;
            });
         }

         ArrayList var25 = new ArrayList();
         ArrayList var26 = new ArrayList();
         if (var13[0] == 2) {
            ArrayList var16 = new ArrayList();
            CtDTSgEczA.mBDuvqNUOb(this.mrFRHdtcaJ(var7), var11[0], false, var16, new ArrayList<>());

            for (long[] var18 : var16) {
               try {
                  CtDTSgEczA.mBDuvqNUOb(this.mrFRHdtcaJ(var18), var11[0], false, var25, var26);
               } catch (IOException | RuntimeException var20) {
                  var2.fhSanEnPTk++;
                  SGVulkanite.LOGGER.warn("Rocksdb index partition unreadable, its blocks are left out", var20);
               }
            }
         } else {
            CtDTSgEczA.mBDuvqNUOb(this.mrFRHdtcaJ(var7), var11[0], var13[0] == 3, var25, var26);
         }

         this.fUNjnYoBAJ = var25.stream().mapToLong(var0 -> var0[0]).toArray();
         this.fMLMytDSVY = var25.stream().mapToLong(var0 -> var0[1]).toArray();
         this.fQxtEBpAzU = new byte[var26.size()][];

         for (int var27 = 0; var27 < var26.size(); var27++) {
            byte[] var28 = (byte[])var26.get(var27);
            this.fQxtEBpAzU[var27] = !var12[0] && var28.length >= 8 ? Arrays.copyOf(var28, var28.length - 8) : var28;
         }
      }

      ByteBuffer mrFRHdtcaJ(long[] var1) throws IOException {
         int var2 = (int)var1[0];
         int var3 = (int)var1[1];
         int var4 = this.data.get(var2 + var3) & 255;
         ByteBuffer var5 = this.data.slice(var2, var3).order(ByteOrder.LITTLE_ENDIAN);
         if (var4 == 0) {
            return var5;
         }

         byte[] var6 = switch (var4) {
            case 1 -> CKTEpklqWD.mZLbNEYtup(CtDTSgEczA.mhxZpovYrM(var5));
            case 2 -> {
               int var10 = this.fIwvBNOano >= 2 ? CtDTSgEczA.msBaQoCBZp(CtDTSgEczA.varint32(var5)) : -1;
               yield CtDTSgEczA.mnSPdFbBkj(CtDTSgEczA.mhxZpovYrM(var5), var10);
            }
            case 4, 5 -> {
               int var9 = CtDTSgEczA.msBaQoCBZp(CtDTSgEczA.varint32(var5));
               yield CmEitUntEO.mtEzVhijCZ(CtDTSgEczA.mhxZpovYrM(var5), var9);
            }
            case 7, 64 -> {
               int var7 = CtDTSgEczA.varint32(var5);
               byte[] var8 = CVeFACpZue.decompress(CtDTSgEczA.mhxZpovYrM(var5));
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

   public interface NSCXsEhgjE {
      boolean entry(byte[] var1, ByteBuffer var2) throws IOException;
   }

   private final class NUgSmngFYR extends CtDTSgEczA.NszgJKswjs {
      private final CtDTSgEczA.NGelnAVvHL table;
      private final long fABHPklctQ;
      private final LongConsumer fwZBNcmkKT;
      private int fsIyprmfvM = -1;
      private ByteBuffer fqTYSFDMgk;
      private int fPRWEZsOoo;
      private byte[] fXCiMkQZTp = new byte[0];
      private byte[] fCDPRYGcfn;
      private long sequence;
      private int type;
      private ByteBuffer value;

      NUgSmngFYR(CtDTSgEczA.NGelnAVvHL var2, long var3, LongConsumer var5) {
         this.table = var2;
         this.fABHPklctQ = var3;
         this.fwZBNcmkKT = var5;
      }

      @Override
      boolean seek(byte[] var1) throws IOException {
         byte[][] var2 = this.table.fQxtEBpAzU;
         int var3 = 0;
         int var4 = var2.length;
         if (var2.length == this.table.fUNjnYoBAJ.length) {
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

         this.fsIyprmfvM = var3 - 1;
         this.fqTYSFDMgk = null;

         while (this.next()) {
            if (Arrays.compareUnsigned(this.fCDPRYGcfn, var1) >= 0) {
               return true;
            }
         }

         return false;
      }

      @Override
      boolean next() throws IOException {
         while (this.fqTYSFDMgk == null || this.fqTYSFDMgk.position() >= this.fPRWEZsOoo) {
            int var1 = this.table.fUNjnYoBAJ.length;
            if (++this.fsIyprmfvM >= var1) {
               if (this.fwZBNcmkKT != null && var1 > 0) {
                  this.fwZBNcmkKT.accept(this.fABHPklctQ / var1 + this.fABHPklctQ % var1);
               }

               return false;
            }

            if (this.fwZBNcmkKT != null && this.fsIyprmfvM > 0) {
               this.fwZBNcmkKT.accept(this.fABHPklctQ / var1);
            }

            try {
               ByteBuffer var2 = this.table.mrFRHdtcaJ(new long[]{this.table.fUNjnYoBAJ[this.fsIyprmfvM], this.table.fMLMytDSVY[this.fsIyprmfvM]});
               this.fPRWEZsOoo = CtDTSgEczA.mhgAXrtMvU(var2);
               this.fqTYSFDMgk = var2.duplicate().order(ByteOrder.LITTLE_ENDIAN);
               this.fqTYSFDMgk.position(0);
               this.fXCiMkQZTp = new byte[0];
            } catch (IOException | RuntimeException var7) {
               CtDTSgEczA.this.fhSanEnPTk++;
               SGVulkanite.LOGGER.warn("Rocksdb data block unreadable, left out", var7);
               this.fqTYSFDMgk = null;
            }
         }

         int var8 = CtDTSgEczA.varint32(this.fqTYSFDMgk);
         int var9 = CtDTSgEczA.varint32(this.fqTYSFDMgk);
         int var3 = CtDTSgEczA.varint32(this.fqTYSFDMgk);
         this.fXCiMkQZTp = Arrays.copyOf(this.fXCiMkQZTp, var8 + var9);
         this.fqTYSFDMgk.get(this.fXCiMkQZTp, var8, var9);
         this.value = this.fqTYSFDMgk.slice(this.fqTYSFDMgk.position(), var3);
         this.fqTYSFDMgk.position(this.fqTYSFDMgk.position() + var3);
         int var4 = this.fXCiMkQZTp.length - 8;
         this.fCDPRYGcfn = Arrays.copyOf(this.fXCiMkQZTp, var4);
         long var5 = ByteBuffer.wrap(this.fXCiMkQZTp, var4, 8).order(ByteOrder.LITTLE_ENDIAN).getLong();
         this.sequence = var5 >>> 8;
         this.type = (int)(var5 & 255L);
         return true;
      }

      @Override
      byte[] key() {
         return this.fCDPRYGcfn;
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

   private interface NXRHkfczUC {
      boolean entry(byte[] var1, ByteBuffer var2) throws IOException;
   }

   public final class NcAzNpOBHP {
      private final CtDTSgEczA.NyzqxCiwbP fnlvgJouNf;

      private NcAzNpOBHP(CtDTSgEczA.NyzqxCiwbP var2) {
         this.fnlvgJouNf = var2;
      }

      public void mCZxpSQfqd(byte[] var1, byte[] var2, CtDTSgEczA.NSCXsEhgjE var3) throws IOException {
         PriorityQueue var4 = new PriorityQueue<>(CtDTSgEczA.NszgJKswjs.ORDER);

         for (CtDTSgEczA.NszgJKswjs var6 : this.fnlvgJouNf.sources) {
            try {
               if (var6.seek(var1)) {
                  var4.add(var6);
               }
            } catch (IOException | RuntimeException var8) {
               CtDTSgEczA.this.fhSanEnPTk++;
            }
         }

         CtDTSgEczA.this.merge(var4, this.fnlvgJouNf.tombstones, var3, var2);
      }
   }

   private static final class NhdryjkVAX {
      final int id;
      String name;
      final Map<Long, Long> files = new LinkedHashMap<>();
      long fSQogNYdoJ;

      NhdryjkVAX(int var1, String var2) {
         this.id = var1;
         this.name = var2;
      }
   }

   private abstract static class NszgJKswjs {
      static final Comparator<CtDTSgEczA.NszgJKswjs> ORDER = (var0, var1) -> {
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

   private record NxRKrNxGbj(byte[] start, byte[] end, long sequence) {
   }

   private record NyzqxCiwbP(List<CtDTSgEczA.NszgJKswjs> sources, List<CtDTSgEczA.NxRKrNxGbj> tombstones) {
   }

   private record NzypElPSBK(byte[] key, long sequence, int type, byte[] value) {
   }
}
