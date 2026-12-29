package mobius.sgvulkanite.pf1225590;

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
import mobius.sgvulkanite.p9defe60e.CkSaBBfIbf;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CbZqYuqlcK {
   private static final Logger ftTrZPoAaH = LoggerFactory.getLogger("sgvulkanite");
   private static final int fjkwDnoMwc = 8;
   static final double fHuJtNAvwH = Double.parseDouble(System.getProperty("sgvulkanite.rebuiltline", "0.10"));
   static final int fTksuyQaTw = 4;
   static final int fWKYDkxlzT = 6;
   private static final int fNWWsgsrnw = 2;
   private static final int fegyfVaQnj = 4;
   private static final int[][] fIYnjAfIll = new int[][]{
      {0, 0}, {48, 0}, {-48, 32}, {16, -56}, {96, 96}, {-112, -40}, {40, 128}, {-80, -136}, {176, -24}, {-184, 88}, {24, 200}, {136, -168}
   };
   private static final ConcurrentHashMap<Path, CompletableFuture<String>> faObEkzRgT = new ConcurrentHashMap<>();

   private CbZqYuqlcK() {
   }

   public static CbZqYuqlcK.NKWvXcpzFy count(
      Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var2, List<BoundingBox> var3
   ) {
      int var4 = 0;
      int var5 = 0;
      MutableBlockPos var6 = new MutableBlockPos();
      ObjectIterator var7 = var0.values().iterator();

      while (var7.hasNext()) {
         ProtoChunk var8 = (ProtoChunk)var7.next();
         ChunkPos var9 = var8.getPos();

         for (int var10 = 0; var10 < 16; var10++) {
            for (int var11 = 0; var11 < 16; var11++) {
               int var12 = var9.getMinBlockX() + var10;
               int var13 = var9.getMinBlockZ() + var11;
               CUjChIViAv.NWDunPDJjK var14 = (CUjChIViAv.NWDunPDJjK)var2.get((long)var12 << 32 | var13 & 4294967295L);
               if (var14 != null && var14.top() != Integer.MIN_VALUE && !mUkrAvTTjy(var3, var12, var13)) {
                  long var15 = (long)var12 << 32 | var13 & 4294967295L;
                  int var17 = var1.getOrDefault(var15, Integer.MIN_VALUE);
                  if (var17 != Integer.MIN_VALUE) {
                     var4++;
                     int var18 = mwgZwqNLqz(var8, var6, var12, var13);
                     if (var18 == Integer.MIN_VALUE || Math.abs(var18 - var17) > 8) {
                        var5++;
                     }
                  }
               }
            }
         }
      }

      return new CbZqYuqlcK.NKWvXcpzFy(var4, var5);
   }

   public static Long2IntOpenHashMap mwrDYCFgzr(Long2ObjectOpenHashMap<ProtoChunk> var0) {
      Long2IntOpenHashMap var1 = new Long2IntOpenHashMap();
      var1.defaultReturnValue(Integer.MIN_VALUE);
      MutableBlockPos var2 = new MutableBlockPos();
      ObjectIterator var3 = var0.values().iterator();

      while (var3.hasNext()) {
         ProtoChunk var4 = (ProtoChunk)var3.next();
         ChunkPos var5 = var4.getPos();

         for (int var6 = 0; var6 < 16; var6++) {
            for (int var7 = 0; var7 < 16; var7++) {
               int var8 = var5.getMinBlockX() + var6;
               int var9 = var5.getMinBlockZ() + var7;
               int var10 = mwgZwqNLqz(var4, var2, var8, var9);
               if (var10 != Integer.MIN_VALUE) {
                  var1.put((long)var8 << 32 | var9 & 4294967295L, var10);
               }
            }
         }
      }

      return var1;
   }

   private static int mwgZwqNLqz(ProtoChunk var0, MutableBlockPos var1, int var2, int var3) {
      for (int var4 = var0.getMaxY(); var4 >= var0.getMinY(); var4--) {
         BlockState var5 = var0.getBlockState(var1.set(var2, var4, var3));
         if (!var5.isAir()
            && !var5.is(BlockTags.LEAVES)
            && !var5.is(BlockTags.LOGS)
            && !var5.is(BlockTags.WART_BLOCKS)
            && !var5.is(Blocks.SHROOMLIGHT)
            && !(var5.getBlock() instanceof HugeMushroomBlock)
            && (!var5.getFluidState().isEmpty() || var5.isSolidRender())) {
            return var4;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static boolean mUkrAvTTjy(List<BoundingBox> var0, int var1, int var2) {
      for (BoundingBox var4 : var0) {
         if (var1 >= var4.minX() - 8 && var1 <= var4.maxX() + 8 && var2 >= var4.minZ() - 8 && var2 <= var4.maxZ() + 8) {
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

   public static String mOMPxzCnhY(CbZqYuqlcK.NKWvXcpzFy var0) {
      return String.format(Locale.ROOT, "Its features rebuild %.0f%% of the terrain while chunks are made", var0.share() * 100.0);
   }

   public static void note(ServerLevel var0, @Nullable String var1) {
      try {
         Files.createDirectories(file(var0).getParent());
         Files.writeString(file(var0), var1 == null ? "" : var1, StandardCharsets.UTF_8);
      } catch (IOException var3) {
         ftTrZPoAaH.warn("SGVulkanite could not save the rebuilt check of {}", var0.dimension().identifier(), var3);
      }
   }

   public static @Nullable String checkNow(ServerLevel var0) {
      String var1 = known(var0);
      if (var1 != null) {
         return var1.isEmpty() ? null : var1;
      }

      if (var0.dimensionType().hasCeiling()) {
         return null;
      }

      CompletableFuture var2 = new CompletableFuture();
      CompletableFuture var3 = faObEkzRgT.putIfAbsent(file(var0), var2);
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
         faObEkzRgT.remove(file(var0));
      }
   }

   private static @Nullable String check(ServerLevel var0) {
      long var1 = System.nanoTime();
      ExecutorService var3 = Executors.newFixedThreadPool(CkSaBBfIbf.mXUmqOEQvj(Math.max(2, Runtime.getRuntime().availableProcessors() / 3)), var0x -> {
         Thread var1x = new Thread(var0x, "SGVulkanite rebuilt check worker");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         return var1x;
      });

      try {
         CJhtKGBxko var4 = new CJhtKGBxko(var0, var3);
         ChunkPos var5 = ChunkPos.containing(var0.getRespawnData().pos());
         CbZqYuqlcK.NKWvXcpzFy var6 = new CbZqYuqlcK.NKWvXcpzFy(0, 0);
         int var7 = 0;

         for (int[] var11 : fIYnjAfIll) {
            var7++;
            Long2ObjectOpenHashMap var12 = var4.mCtzSyNtpm(var5.x() + var11[0], var5.z() + var11[1], 4);
            CbZqYuqlcK.NKWvXcpzFy var13 = count(var12, var4.mgsVjlwAdk(), var4.mtbbmuZCbd(), var4.mcfAmFhTmW());
            var6 = var6.plus(var13);
            ftTrZPoAaH.info("SGVK D0201 {} {}", var0.dimension().identifier(), var13);
            if (var6.clearlyOver(var7) || var6.clearlyUnder(var7)) {
               break;
            }
         }

         String var19 = var6.over() ? mOMPxzCnhY(var6) : null;
         ftTrZPoAaH.info(
            "SGVK D0208 {} {} {} {}",
            new Object[]{var0.dimension().identifier(), (System.nanoTime() - var1) / 1000000L, var6, var19 == null ? "" : ", seedgen stands aside"}
         );
         note(var0, var19);
         return var19;
      } catch (RuntimeException | LinkageError var17) {
         ftTrZPoAaH.warn("SGVK D0209 {}", var0.dimension().identifier(), var17);
         return null;
      } finally {
         var3.shutdownNow();
      }
   }

   private static Path file(ServerLevel var0) {
      StringBuilder var1 = new StringBuilder().append(2).append('|').append(var0.getSeed()).append('|').append(var0.dimension().identifier());
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append('|').append(var1x));
      String var2 = Integer.toHexString(var1.toString().hashCode()) + Integer.toHexString(var1.reverse().toString().hashCode());
      return Loader.IT.configDir().resolve("sgvulkanite").resolve("verified").resolve(var2 + "-rebuilt.txt");
   }

   public record NKWvXcpzFy(int columns, int rebuilt) {
      public CbZqYuqlcK.NKWvXcpzFy plus(CbZqYuqlcK.NKWvXcpzFy var1) {
         return new CbZqYuqlcK.NKWvXcpzFy(this.columns + var1.columns, this.rebuilt + var1.rebuilt);
      }

      public double share() {
         return this.columns == 0 ? 0.0 : (double)this.rebuilt / this.columns;
      }

      public boolean over() {
         return this.columns > 0 && this.share() >= CbZqYuqlcK.fHuJtNAvwH;
      }

      public boolean clearlyOver(int var1) {
         return var1 >= 4 && this.share() >= 2.0 * CbZqYuqlcK.fHuJtNAvwH;
      }

      public boolean clearlyUnder(int var1) {
         return var1 >= 6 && this.share() < CbZqYuqlcK.fHuJtNAvwH / 4.0;
      }

      @Override
      public String toString() {
         return String.format(Locale.ROOT, "%d of %d columns (%.1f%%)", this.rebuilt, this.columns, this.share() * 100.0);
      }
   }
}
