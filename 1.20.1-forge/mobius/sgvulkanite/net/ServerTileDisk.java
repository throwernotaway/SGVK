package mobius.sgvulkanite.net;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import mobius.sgvulkanite.p3812cd76.CgppvEZyyM;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import org.jspecify.annotations.Nullable;

final class ServerTileDisk {
   private static final int FORMAT = 1;
   private static final int REGION_SHIFT = 3;
   private static final int LOADED_PER_LEVEL = 8;
   private static final int KEEP_OLD = 2;
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite server tile cache writer");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final Set<Path> IN_USE = ConcurrentHashMap.newKeySet();
   private final Path folder;
   private final CgppvEZyyM[] levels = new CgppvEZyyM[21];

   private ServerTileDisk(Path var1) throws IOException {
      this.folder = var1;

      for (int var2 = 0; var2 < this.levels.length; var2++) {
         this.levels[var2] = new CgppvEZyyM(var1.resolve("l" + var2), 3, 8, WRITER, false);
      }
   }

   static @Nullable ServerTileDisk open(Path var0, String var1, long var2) {
      if (var2 <= 0L) {
         return null;
      }

      Path var4 = var0.resolve(Long.toHexString(hash(var1 + "|1")));

      try {
         synchronized (ServerTileDisk.class) {
            Files.createDirectories(var0);
            prune(var0, var4, var2);
         }

         Files.createDirectories(var4);
         Files.setLastModifiedTime(var4, FileTime.fromMillis(System.currentTimeMillis()));
         ServerTileDisk var9 = new ServerTileDisk(var4);
         IN_USE.add(var4);
         Multiplayer.LOGGER.info("SGVK D0283 {}", var4);
         return var9;
      } catch (IOException | RuntimeException var8) {
         Multiplayer.LOGGER.warn("SGVK D0284 {}", var4, var8);
         return null;
      }
   }

   static long hash(String var0) {
      long var1 = 1125899906842597L;

      for (int var3 = 0; var3 < var0.length(); var3++) {
         var1 = 31L * var1 + var0.charAt(var3);
      }

      return var1 & Long.MAX_VALUE;
   }

   byte @Nullable [] read(long var1) {
      return this.levels[CqDxvKXvBA.maJATEUhNT(var1)].read(CqDxvKXvBA.x(var1), CqDxvKXvBA.z(var1));
   }

   boolean has(long var1) {
      return this.levels[CqDxvKXvBA.maJATEUhNT(var1)].muPgoWxgBy(CqDxvKXvBA.x(var1), CqDxvKXvBA.z(var1));
   }

   void write(long var1, byte[] var3) {
      this.levels[CqDxvKXvBA.maJATEUhNT(var1)].mTkwoUkaEm(CqDxvKXvBA.x(var1), CqDxvKXvBA.z(var1), var3);
   }

   void save() {
      for (CgppvEZyyM var4 : this.levels) {
         var4.save();
      }
   }

   void close() {
      this.save();

      for (CgppvEZyyM var4 : this.levels) {
         WRITER.execute(var4::moAExzMfyc);
      }

      IN_USE.remove(this.folder);
      CountDownLatch var6 = new CountDownLatch(1);
      WRITER.execute(var6::countDown);

      try {
         if (!var6.await(20L, TimeUnit.SECONDS)) {
            Multiplayer.LOGGER.warn("SGVK D0285 {}", this.folder);
         }
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
      }
   }

   private static void prune(Path var0, Path var1, long var2) throws IOException {
      ArrayList var4 = new ArrayList();

      try (Stream var5 = Files.list(var0)) {
         var5.filter(var0x -> Files.isDirectory(var0x)).forEach(var4::add);
      }

      var4.sort(Comparator.comparingLong(ServerTileDisk::modified).reversed());
      int var17 = 0;
      ArrayList var6 = new ArrayList();

      for (Path var8 : var4) {
         if (!IN_USE.contains(var8) && !var8.equals(var1) && var17++ >= 2) {
            deleteTree(var8);
         } else {
            var6.add(var8);
         }
      }

      ArrayList var18 = new ArrayList();

      for (Path var9 : var6) {
         try (Stream var10 = Files.walk(var9)) {
            var10.filter(var0x -> Files.isRegularFile(var0x)).forEach(var18::add);
         }
      }

      long var20 = 0L;

      for (Path var11 : var18) {
         var20 += Files.size(var11);
      }

      if (var20 > var2) {
         var18.sort(Comparator.comparingLong(ServerTileDisk::modified));

         for (Path var23 : var18) {
            if (var20 <= var2 * 3L / 4L) {
               break;
            }

            if (!IN_USE.stream().anyMatch(var23::startsWith)) {
               var20 -= Files.size(var23);
               Files.deleteIfExists(var23);
            }
         }
      }
   }

   private static long modified(Path var0) {
      try {
         return Files.getLastModifiedTime(var0).toMillis();
      } catch (IOException var2) {
         return 0L;
      }
   }

   private static void deleteTree(Path var0) throws IOException {
      try (Stream var1 = Files.walk(var0)) {
         for (Path var3 : var1.sorted(Comparator.reverseOrder()).toList()) {
            Files.deleteIfExists(var3);
         }
      }
   }
}
