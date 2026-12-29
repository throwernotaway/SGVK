package mobius.sgvulkanite.p3812cd76;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Stream;
import java.util.zip.CRC32C;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CgppvEZyyM {
   private static final Logger fWDObGFKnW = LoggerFactory.getLogger("SGVulkanite");
   private static final int frNQZfOsMl = 1397507121;
   private final Path dir;
   private final int fokUBpUsTN;
   private final int frhiWJNXDs;
   private final @Nullable Executor writer;
   private final Long2ObjectOpenHashMap<byte[][]> fqUUOBCRUs = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet fwdexpdVlw = new LongOpenHashSet();
   private final Long2ObjectLinkedOpenHashMap<CgppvEZyyM.NqhUoAJzQA> fxIYNArCqI = new Long2ObjectLinkedOpenHashMap();
   private volatile LongOpenHashSet known = new LongOpenHashSet();
   private final boolean fNxXUVbfiu;
   private static final int fOOFRoBFoE = 64;
   private final ConcurrentHashMap<Long, FileChannel> fLeMHXnvny = new ConcurrentHashMap<>();
   private volatile Long2ObjectOpenHashMap<CgppvEZyyM.NNbGHcDNrF> fszmPHnHQk = new Long2ObjectOpenHashMap();
   private final Object fIfNqELzmr = new Object();
   private final ReentrantReadWriteLock files = new ReentrantReadWriteLock();

   CgppvEZyyM(Path var1) throws IOException {
      this(var1, 5, 24, null, true);
   }

   public CgppvEZyyM(Path var1, int var2, int var3, @Nullable Executor var4, boolean var5) throws IOException {
      this.dir = var1;
      this.fNxXUVbfiu = var5;
      this.fokUBpUsTN = var2;
      this.frhiWJNXDs = var3;
      this.writer = var4;
      Files.createDirectories(var1);

      try (Stream var6 = Files.list(var1)) {
         var6.forEach(var1x -> {
            String[] var2x = var1x.getFileName().toString().split("\\.");
            if (var2x.length == 4 && var2x[0].equals("r") && var2x[3].equals("sld")) {
               try {
                  long var3x = msNTtVVHuP(Integer.parseInt(var2x[1]), Integer.parseInt(var2x[2]));
                  this.fwdexpdVlw.add(var3x);
                  this.mNzxKWNayk(var3x);
               } catch (NumberFormatException var5x) {
               }
            }
         });
      }
   }

   private synchronized void mNzxKWNayk(long var1) {
      if (!this.known.contains(var1)) {
         LongOpenHashSet var3 = new LongOpenHashSet(this.known);
         var3.add(var1);
         this.known = var3;
      }
   }

   private static long msNTtVVHuP(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   long version(int var1, int var2) {
      long var3 = msNTtVVHuP(var1 >> this.fokUBpUsTN, var2 >> this.fokUBpUsTN);
      if (!this.known.contains(var3)) {
         return 0L;
      }

      int var5 = this.mMERDJzlUl(var1, var2);
      synchronized (this) {
         CgppvEZyyM.NqhUoAJzQA var7 = (CgppvEZyyM.NqhUoAJzQA)this.fxIYNArCqI.get(var3);
         byte[][] var8 = var7 == null ? (byte[][])this.fqUUOBCRUs.get(var3) : null;
         if (var7 != null || var8 != null) {
            byte[] var9 = var7 != null ? var7.chunks[var5] : var8[var5];
            if (var9 == null) {
               return 0L;
            }

            if (var7 == null) {
               return version(var9);
            }

            if (var7.versions == null) {
               var7.versions = new long[var7.chunks.length];
            }

            if (var7.versions[var5] == 0L) {
               var7.versions[var5] = version(var9);
            }

            return var7.versions[var5];
         }

         if (!this.fwdexpdVlw.contains(var3)) {
            return 0L;
         }
      }

      this.files.readLock().lock();

      try {
         CgppvEZyyM.NNbGHcDNrF var6 = this.places(var3);
         return var6 == null ? 0L : var6.version[var5];
      } finally {
         this.files.readLock().unlock();
      }
   }

   boolean mINbWYuyXI() {
      return this.known.isEmpty();
   }

   synchronized int mWkYhnvrhH() {
      return this.fwdexpdVlw.size();
   }

   private void putPlaces(long var1, CgppvEZyyM.@Nullable NNbGHcDNrF var3) {
      synchronized (this.fIfNqELzmr) {
         Long2ObjectOpenHashMap var5 = new Long2ObjectOpenHashMap(this.fszmPHnHQk);
         if (var3 == null) {
            var5.remove(var1);
         } else {
            var5.put(var1, var3);
         }

         this.fszmPHnHQk = var5;
      }
   }

   public boolean mBVgtSWjtA(int var1, int var2) {
      return this.known.contains(msNTtVVHuP(var1, var2));
   }

   public boolean muPgoWxgBy(int var1, int var2) {
      long var3 = msNTtVVHuP(var1 >> this.fokUBpUsTN, var2 >> this.fokUBpUsTN);
      if (!this.known.contains(var3)) {
         return false;
      }

      int var5 = this.mMERDJzlUl(var1, var2);
      synchronized (this) {
         CgppvEZyyM.NqhUoAJzQA var7 = (CgppvEZyyM.NqhUoAJzQA)this.fxIYNArCqI.get(var3);
         if (var7 != null) {
            return var7.chunks[var5] != null;
         }

         byte[][] var8 = (byte[][])this.fqUUOBCRUs.get(var3);
         if (var8 != null) {
            return var8[var5] != null;
         }

         if (!this.fwdexpdVlw.contains(var3)) {
            return false;
         }
      }

      this.files.readLock().lock();

      try {
         CgppvEZyyM.NNbGHcDNrF var6 = this.places(var3);
         return var6 != null && var6.length[var5] > 0;
      } finally {
         this.files.readLock().unlock();
      }
   }

   public byte @Nullable [] read(int var1, int var2) {
      long var3 = msNTtVVHuP(var1 >> this.fokUBpUsTN, var2 >> this.fokUBpUsTN);
      if (!this.known.contains(var3)) {
         return null;
      }

      int var5 = this.mMERDJzlUl(var1, var2);
      synchronized (this) {
         CgppvEZyyM.NqhUoAJzQA var7 = (CgppvEZyyM.NqhUoAJzQA)this.fxIYNArCqI.get(var3);
         if (var7 != null) {
            return var7.chunks[var5];
         }

         byte[][] var8 = (byte[][])this.fqUUOBCRUs.get(var3);
         if (var8 != null) {
            return var8[var5];
         }

         if (!this.fwdexpdVlw.contains(var3)) {
            return null;
         }
      }

      this.files.readLock().lock();

      try {
         CgppvEZyyM.NNbGHcDNrF var6 = this.places(var3);
         if (var6 == null || var6.length[var5] == 0) {
            return null;
         }

         byte[] var25 = new byte[var6.length[var5]];

         try {
            return milAJIfxaN(this.mSKiZFkWqI(var3), var25, var6.at[var5]) ? var25 : null;
         } catch (ClosedChannelException var21) {
            try (FileChannel var9 = FileChannel.open(this.file((int)(var3 >> 32), (int)var3))) {
               return milAJIfxaN(var9, var25, var6.at[var5]) ? var25 : null;
            }
         }
      } catch (IOException var22) {
         if (!(var22 instanceof ClosedByInterruptException) && !Thread.currentThread().isInterrupted()) {
            fWDObGFKnW.warn("Could not read {}", this.file((int)(var3 >> 32), (int)var3), var22);
         }

         return null;
      } finally {
         this.files.readLock().unlock();
      }
   }

   private static boolean milAJIfxaN(FileChannel var0, byte[] var1, long var2) throws IOException {
      ByteBuffer var4 = ByteBuffer.wrap(var1);

      while (var4.hasRemaining()) {
         if (var0.read(var4, var2 + var4.position()) < 0) {
            return false;
         }
      }

      return true;
   }

   private FileChannel mSKiZFkWqI(long var1) throws IOException {
      FileChannel var3 = this.fLeMHXnvny.get(var1);
      if (var3 != null && var3.isOpen()) {
         return var3;
      }

      if (this.fLeMHXnvny.size() >= 64) {
         this.mhaKBnivqn();
      }

      try {
         return this.fLeMHXnvny.compute(var1, (var1x, var2) -> {
            if (var2 != null && var2.isOpen()) {
               return (FileChannel)var2;
            }

            try {
               return FileChannel.open(this.file((int)(var1x >> 32), (int)var1x.longValue()));
            } catch (IOException var4) {
               throw new UncheckedIOException(var4);
            }
         });
      } catch (UncheckedIOException var5) {
         throw var5.getCause();
      }
   }

   private void mhaKBnivqn() {
      for (Long var2 : this.fLeMHXnvny.keySet()) {
         FileChannel var3 = this.fLeMHXnvny.remove(var2);
         if (var3 != null) {
            try {
               var3.close();
            } catch (IOException var5) {
            }
         }
      }
   }

   void mwKUrlBpWJ(int var1, int var2) {
      long var3 = msNTtVVHuP(var1 >> this.fokUBpUsTN, var2 >> this.fokUBpUsTN);
      this.files.writeLock().lock();

      try {
         this.putPlaces(var3, null);
         FileChannel var5 = this.fLeMHXnvny.remove(var3);
         if (var5 != null) {
            try {
               var5.close();
            } catch (IOException var10) {
            }
         }
      } finally {
         this.files.writeLock().unlock();
      }
   }

   public void moAExzMfyc() {
      this.files.writeLock().lock();

      try {
         this.mhaKBnivqn();
      } finally {
         this.files.writeLock().unlock();
      }
   }

   private CgppvEZyyM.@Nullable NNbGHcDNrF places(long var1) {
      CgppvEZyyM.NNbGHcDNrF var3 = (CgppvEZyyM.NNbGHcDNrF)this.fszmPHnHQk.get(var1);
      if (var3 != null) {
         return var3;
      }

      synchronized (this.fIfNqELzmr) {
         var3 = (CgppvEZyyM.NNbGHcDNrF)this.fszmPHnHQk.get(var1);
         if (var3 != null) {
            return var3;
         }

         var3 = this.readPlaces(var1);
         if (var3 != null) {
            this.putPlaces(var1, var3);
         }

         return var3;
      }
   }

   private CgppvEZyyM.@Nullable NNbGHcDNrF readPlaces(long var1) {
      int var3 = 1 << this.fokUBpUsTN * 2;
      CgppvEZyyM.NNbGHcDNrF var4 = new CgppvEZyyM.NNbGHcDNrF(new long[var3], new int[var3], new long[var3]);
      Path var5 = this.file((int)(var1 >> 32), (int)var1);

      try (DataInputStream var6 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var5), 65536))) {
         if (var6.readInt() != 1397507121) {
            throw new IOException("not a sgvulkanite region");
         }

         long var7 = 8L;
         int var9 = var6.readInt();

         for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var6.readUnsignedShort();
            int var12 = var6.readInt();
            if (var12 < 0 || var12 > 67108864) {
               throw new IOException("broken chunk length " + var12);
            }

            var7 += 6L;
            if (this.fNxXUVbfiu) {
               byte[] var13 = new byte[var12];
               var6.readFully(var13);
               if (var11 < var3) {
                  var4.version[var11] = version(var13);
               }
            } else {
               var6.skipNBytes(var12);
            }

            if (var11 < var3) {
               var4.at[var11] = var7;
               var4.length[var11] = var12;
            }

            var7 += var12;
         }
      } catch (IOException var16) {
         fWDObGFKnW.warn("Could not read explored chunks {}", var5, var16);
      }

      return var4;
   }

   private static long version(byte[] var0) {
      CRC32C var1 = new CRC32C();
      var1.update(var0);
      return var1.getValue() << 32 | var0.length | 1L;
   }

   public synchronized void mTkwoUkaEm(int var1, int var2, byte[] var3) {
      CgppvEZyyM.NqhUoAJzQA var4 = this.region(var1 >> this.fokUBpUsTN, var2 >> this.fokUBpUsTN, true);
      var4.chunks[this.mMERDJzlUl(var1, var2)] = var3;
      var4.fgVqkatJRC = true;
      if (var4.versions != null) {
         var4.versions[this.mMERDJzlUl(var1, var2)] = 0L;
      }
   }

   private int mMERDJzlUl(int var1, int var2) {
      int var3 = (1 << this.fokUBpUsTN) - 1;
      return (var2 & var3) << this.fokUBpUsTN | var1 & var3;
   }

   private CgppvEZyyM.@Nullable NqhUoAJzQA region(int var1, int var2, boolean var3) {
      long var4 = msNTtVVHuP(var1, var2);
      CgppvEZyyM.NqhUoAJzQA var6 = (CgppvEZyyM.NqhUoAJzQA)this.fxIYNArCqI.getAndMoveToLast(var4);
      if (var6 != null) {
         return var6;
      }

      byte[][] var7 = (byte[][])this.fqUUOBCRUs.get(var4);
      if (var7 != null) {
         var6 = new CgppvEZyyM.NqhUoAJzQA(this.fokUBpUsTN);
         System.arraycopy(var7, 0, var6.chunks, 0, var7.length);
         var6.fgVqkatJRC = true;
      } else if (this.fwdexpdVlw.contains(var4)) {
         var6 = this.maXrRzVXGd(var1, var2);
      } else {
         if (!var3) {
            return null;
         }

         var6 = new CgppvEZyyM.NqhUoAJzQA(this.fokUBpUsTN);
         this.mNzxKWNayk(var4);
      }

      this.fxIYNArCqI.putAndMoveToLast(var4, var6);

      while (this.fxIYNArCqI.size() > this.frhiWJNXDs) {
         long var8 = this.fxIYNArCqI.firstLongKey();
         CgppvEZyyM.NqhUoAJzQA var10 = (CgppvEZyyM.NqhUoAJzQA)this.fxIYNArCqI.removeFirst();
         if (var10.fgVqkatJRC) {
            this.mRGcYbxWWo(var8, (byte[][])var10.chunks.clone());
         }
      }

      return var6;
   }

   private void mRGcYbxWWo(long var1, byte[][] var3) {
      if (this.writer == null) {
         this.mDpCToVthK((int)(var1 >> 32), (int)var1, var3);
      } else {
         this.fqUUOBCRUs.put(var1, var3);
         this.writer.execute(() -> {
            this.mDpCToVthK((int)(var1 >> 32), (int)var1, var3);
            synchronized (this) {
               if (this.fqUUOBCRUs.get(var1) == var3) {
                  this.fqUUOBCRUs.remove(var1);
               }
            }
         });
      }
   }

   private Path file(int var1, int var2) {
      return this.dir.resolve("r." + var1 + "." + var2 + ".sld");
   }

   private CgppvEZyyM.NqhUoAJzQA maXrRzVXGd(int var1, int var2) {
      CgppvEZyyM.NqhUoAJzQA var3 = new CgppvEZyyM.NqhUoAJzQA(this.fokUBpUsTN);
      Path var4 = this.file(var1, var2);

      try {
         read(var4, var3.chunks);
      } catch (IOException var6) {
         fWDObGFKnW.warn("Could not read explored chunks {}", var4, var6);
      }

      return var3;
   }

   static void read(Path var0, byte[][] var1) throws IOException {
      try (DataInputStream var2 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var0)))) {
         if (var2.readInt() != 1397507121) {
            throw new IOException("not a sgvulkanite region");
         }

         int var3 = var2.readInt();

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var2.readUnsignedShort();
            int var6 = var2.readInt();
            if (var6 < 0 || var6 > 67108864) {
               throw new IOException("broken chunk length " + var6);
            }

            byte[] var7 = new byte[var6];
            var2.readFully(var7);
            if (var5 < var1.length) {
               var1[var5] = var7;
            }
         }
      }
   }

   private void mDpCToVthK(int var1, int var2, byte[][] var3) {
      Path var4 = this.file(var1, var2);
      Path var5 = this.dir.resolve(var4.getFileName() + ".tmp");

      try {
         int var6 = 0;

         for (byte[] var10 : var3) {
            if (var10 != null) {
               var6++;
            }
         }

         CgppvEZyyM.NNbGHcDNrF var24 = new CgppvEZyyM.NNbGHcDNrF(new long[var3.length], new int[var3.length], new long[var3.length]);

         try (DataOutputStream var25 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var5)))) {
            var25.writeInt(1397507121);
            var25.writeInt(var6);
            long var27 = 8L;

            for (int var11 = 0; var11 < var3.length; var11++) {
               if (var3[var11] != null) {
                  var25.writeShort(var11);
                  var25.writeInt(var3[var11].length);
                  var25.write(var3[var11]);
                  var24.at[var11] = var27 + 6L;
                  var24.length[var11] = var3[var11].length;
                  var24.version[var11] = this.fNxXUVbfiu ? version(var3[var11]) : 0L;
                  var27 += 6 + var3[var11].length;
               }
            }
         }

         this.files.writeLock().lock();

         try {
            FileChannel var26 = this.fLeMHXnvny.remove(msNTtVVHuP(var1, var2));
            if (var26 != null) {
               var26.close();
            }

            Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            this.putPlaces(msNTtVVHuP(var1, var2), var24);
         } finally {
            this.files.writeLock().unlock();
         }

         synchronized (this) {
            this.fwdexpdVlw.add(msNTtVVHuP(var1, var2));
         }
      } catch (IOException var23) {
         fWDObGFKnW.warn("Could not save explored chunks {}", var4, var23);
      }
   }

   public synchronized int save() {
      int var1 = 0;
      ObjectBidirectionalIterator var2 = this.fxIYNArCqI.long2ObjectEntrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         CgppvEZyyM.NqhUoAJzQA var4 = (CgppvEZyyM.NqhUoAJzQA)var3.getValue();
         if (var4.fgVqkatJRC) {
            var4.fgVqkatJRC = false;
            this.mRGcYbxWWo(var3.getLongKey(), (byte[][])var4.chunks.clone());
            var1++;
         }
      }

      return var1;
   }

   public static String mSiqoxoWUU(Class<?>... var0) {
      StringBuilder var1 = new StringBuilder();

      for (Class var5 : var0) {
         try {
            Path var6 = Path.of(var5.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (Files.isDirectory(var6)) {
               try (Stream var7 = Files.walk(var6)) {
                  var1.append(var7.filter(var0x -> Files.isRegularFile(var0x)).mapToLong(var0x -> {
                     try {
                        return Files.getLastModifiedTime(var0x).toMillis();
                     } catch (IOException var2) {
                        return 0L;
                     }
                  }).max().orElse(0L));
               }
            } else {
               var1.append(Files.size(var6)).append('/').append(Files.getLastModifiedTime(var6).toMillis());
            }
         } catch (Exception var12) {
            var1.append(var5.getName()).append(System.nanoTime());
         }

         var1.append(';');
      }

      return var1.toString();
   }

   private record NNbGHcDNrF(long[] at, int[] length, long[] version) {
   }

   private static final class NqhUoAJzQA {
      final byte[][] chunks;
      boolean fgVqkatJRC;
      long @Nullable [] versions;

      NqhUoAJzQA(int var1) {
         this.chunks = new byte[1 << var1 * 2][];
      }
   }
}
