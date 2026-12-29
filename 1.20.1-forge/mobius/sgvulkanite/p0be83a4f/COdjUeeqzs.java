package mobius.sgvulkanite.p0be83a4f;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.p3812cd76.CocwYxrLIa;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class COdjUeeqzs {
   private static final Logger fBNkbgMnZS = LoggerFactory.getLogger("sgvulkanite");
   private static final int fGFgViagoh = 8;
   static final double fShRfQEPrs = Double.parseDouble(System.getProperty("sgvulkanite.rebuiltline", "0.10"));
   static final int fEkucLmTlX = 4;
   static final int fzLXstKAwp = 6;
   private static final int fzpZcPYyct = 2;
   private static final int frWIqcGRLb = 4;
   private static final int[][] fsjYeVgOkT = new int[][]{
      {0, 0}, {48, 0}, {-48, 32}, {16, -56}, {96, 96}, {-112, -40}, {40, 128}, {-80, -136}, {176, -24}, {-184, 88}, {24, 200}, {136, -168}
   };
   private static final ConcurrentHashMap<Path, CompletableFuture<String>> fuxSapmYKq = new ConcurrentHashMap<>();

   private COdjUeeqzs() {
   }

   public static COdjUeeqzs.NAxgvRqGTJ count(
      Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var2, List<BoundingBox> var3
   ) {
      int var4 = 0;
      int var5 = 0;
      MutableBlockPos var6 = new MutableBlockPos();
      ObjectIterator var7 = var0.values().iterator();

      while (var7.hasNext()) {
         ProtoChunk var8 = (ProtoChunk)var7.next();
         ChunkPos var9 = var8.m_7697_();

         for (int var10 = 0; var10 < 16; var10++) {
            for (int var11 = 0; var11 < 16; var11++) {
               int var12 = var9.m_45604_() + var10;
               int var13 = var9.m_45605_() + var11;
               CefDmIjmhc.NflYDWVSYq var14 = (CefDmIjmhc.NflYDWVSYq)var2.get((long)var12 << 32 | var13 & 4294967295L);
               if (var14 != null && var14.top() != Integer.MIN_VALUE && !mabBoLyMGQ(var3, var12, var13)) {
                  long var15 = (long)var12 << 32 | var13 & 4294967295L;
                  int var17 = var1.getOrDefault(var15, Integer.MIN_VALUE);
                  if (var17 != Integer.MIN_VALUE) {
                     var4++;
                     int var18 = mjXGEzJmec(var8, var6, var12, var13);
                     if (var18 == Integer.MIN_VALUE || Math.abs(var18 - var17) > 8) {
                        var5++;
                     }
                  }
               }
            }
         }
      }

      return new COdjUeeqzs.NAxgvRqGTJ(var4, var5);
   }

   public static Long2IntOpenHashMap mVwNdlQJoo(Long2ObjectOpenHashMap<ProtoChunk> var0) {
      Long2IntOpenHashMap var1 = new Long2IntOpenHashMap();
      var1.defaultReturnValue(Integer.MIN_VALUE);
      MutableBlockPos var2 = new MutableBlockPos();
      ObjectIterator var3 = var0.values().iterator();

      while (var3.hasNext()) {
         ProtoChunk var4 = (ProtoChunk)var3.next();
         ChunkPos var5 = var4.m_7697_();

         for (int var6 = 0; var6 < 16; var6++) {
            for (int var7 = 0; var7 < 16; var7++) {
               int var8 = var5.m_45604_() + var6;
               int var9 = var5.m_45605_() + var7;
               int var10 = mjXGEzJmec(var4, var2, var8, var9);
               if (var10 != Integer.MIN_VALUE) {
                  var1.put((long)var8 << 32 | var9 & 4294967295L, var10);
               }
            }
         }
      }

      return var1;
   }

   private static int mjXGEzJmec(ProtoChunk var0, MutableBlockPos var1, int var2, int var3) {
      for (int var4 = var0.m_151558_() - 1; var4 >= var0.m_141937_(); var4--) {
         BlockState var5 = var0.m_8055_(var1.m_122178_(var2, var4, var3));
         if (!var5.m_60795_()
            && !var5.m_204336_(BlockTags.f_13035_)
            && !var5.m_204336_(BlockTags.f_13106_)
            && !var5.m_204336_(BlockTags.f_13078_)
            && !var5.m_60713_(Blocks.f_50701_)
            && !(var5.m_60734_() instanceof HugeMushroomBlock)
            && (!var5.m_60819_().m_76178_() || var5.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_))) {
            return var4;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static boolean mabBoLyMGQ(List<BoundingBox> var0, int var1, int var2) {
      for (BoundingBox var4 : var0) {
         if (var1 >= var4.m_162395_() - 8 && var1 <= var4.m_162399_() + 8 && var2 >= var4.m_162398_() - 8 && var2 <= var4.m_162401_() + 8) {
            return true;
         }
      }

      return false;
   }

   public static @Nullable String known(ServerLevel var0) {
      Path var1 = file(var0);

      try {
         return Files.isRegularFile(var1) ? Files.readString(var1, StandardCharsets.UTF_8).trim() : null;
      } catch (IOException var3) {
         return null;
      }
   }

   public static @Nullable String reason(ServerLevel var0) {
      String var1 = known(var0);
      return var1 != null && !var1.isEmpty() ? var1 : null;
   }

   public static String mkDzwRfGbo(COdjUeeqzs.NAxgvRqGTJ var0) {
      return String.format(Locale.ROOT, "Its features rebuild %.0f%% of the terrain while chunks are made", var0.share() * 100.0);
   }

   public static void note(ServerLevel var0, @Nullable String var1) {
      try {
         Files.createDirectories(file(var0).getParent());
         Files.writeString(file(var0), var1 == null ? "" : var1, StandardCharsets.UTF_8);
      } catch (IOException var3) {
         fBNkbgMnZS.warn("SGVulkanite could not save the rebuilt check of {}", var0.m_46472_().m_135782_(), var3);
      }
   }

   public static @Nullable String checkNow(ServerLevel var0) {
      String var1 = known(var0);
      if (var1 != null) {
         return var1.isEmpty() ? null : var1;
      }

      if (var0.m_6042_().f_63856_()) {
         return null;
      }

      CompletableFuture var2 = new CompletableFuture();
      CompletableFuture var3 = fuxSapmYKq.putIfAbsent(file(var0), var2);
      if (var3 != null) {
         return (String)var3.join();
      }

      try {
         String var4 = check(var0);
         var2.complete(var4);
         return var4;
      } catch (RuntimeException | Error var9) {
         var2.complete(null);
         throw var9;
      } finally {
         fuxSapmYKq.remove(file(var0));
      }
   }

   private static @Nullable String check(ServerLevel var0) {
      long var1 = System.nanoTime();
      ExecutorService var3 = Executors.newFixedThreadPool(CocwYxrLIa.mslskjMYDh(Math.max(2, Runtime.getRuntime().availableProcessors() / 3)), var0x -> {
         Thread var1x = new Thread(var0x, "SGVulkanite rebuilt check worker");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         return var1x;
      });

      try {
         CpfqMYBwHy var4 = new CpfqMYBwHy(var0, var3);
         ChunkPos var5 = new ChunkPos(var0.m_220360_());
         COdjUeeqzs.NAxgvRqGTJ var6 = new COdjUeeqzs.NAxgvRqGTJ(0, 0);
         int var7 = 0;

         for (int[] var11 : fsjYeVgOkT) {
            var7++;
            Long2ObjectOpenHashMap var12 = var4.mCIzlwqeTa(var5.f_45578_ + var11[0], var5.f_45579_ + var11[1], 4);
            COdjUeeqzs.NAxgvRqGTJ var13 = count(var12, var4.mZHrKeoXJH(), var4.mtsGPBiycm(), var4.mNrZyxdxMM());
            var6 = var6.plus(var13);
            fBNkbgMnZS.info("SGVK D0206 {} {}", var0.m_46472_().m_135782_(), var13);
            if (var6.clearlyOver(var7) || var6.clearlyUnder(var7)) {
               break;
            }
         }

         String var19 = var6.over() ? mkDzwRfGbo(var6) : null;
         fBNkbgMnZS.info(
            "SGVK D0213 {} {} {} {}",
            new Object[]{var0.m_46472_().m_135782_(), (System.nanoTime() - var1) / 1000000L, var6, var19 == null ? "" : ", seedgen stands aside"}
         );
         note(var0, var19);
         return var19;
      } catch (RuntimeException | LinkageError var17) {
         fBNkbgMnZS.warn("SGVK D0214 {}", var0.m_46472_().m_135782_(), var17);
         return null;
      } finally {
         var3.shutdownNow();
      }
   }

   private static Path file(ServerLevel var0) {
      StringBuilder var1 = new StringBuilder().append(2).append('|').append(var0.m_7328_()).append('|').append(var0.m_46472_().m_135782_());
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append('|').append(var1x));
      String var2 = Integer.toHexString(var1.toString().hashCode()) + Integer.toHexString(var1.reverse().toString().hashCode());
      return Loader.IT.configDir().resolve("sgvulkanite").resolve("verified").resolve(var2 + "-rebuilt.txt");
   }

   public record NAxgvRqGTJ(int columns, int rebuilt) {
      public COdjUeeqzs.NAxgvRqGTJ plus(COdjUeeqzs.NAxgvRqGTJ var1) {
         return new COdjUeeqzs.NAxgvRqGTJ(this.columns + var1.columns, this.rebuilt + var1.rebuilt);
      }

      public double share() {
         return this.columns == 0 ? 0.0 : (double)this.rebuilt / this.columns;
      }

      public boolean over() {
         return this.columns > 0 && this.share() >= COdjUeeqzs.fShRfQEPrs;
      }

      public boolean clearlyOver(int var1) {
         return var1 >= 4 && this.share() >= 2.0 * COdjUeeqzs.fShRfQEPrs;
      }

      public boolean clearlyUnder(int var1) {
         return var1 >= 6 && this.share() < COdjUeeqzs.fShRfQEPrs / 4.0;
      }

      @Override
      public String toString() {
         return String.format(Locale.ROOT, "%d of %d columns (%.1f%%)", this.rebuilt, this.columns, this.share() * 100.0);
      }
   }
}
