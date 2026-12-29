package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CpgUtXYdRa extends CAZWbsLOMG {
   private final Path fZVzdehWfU;
   private final HolderGetter<Biome> biomes;

   public CpgUtXYdRa(String var1, Path var2, HolderGetter<Biome> var3, CmNqIqOPFR var4, int var5, int var6, @Nullable Path var7) {
      super(var1, var4, var5, var6, var7);
      this.fZVzdehWfU = var2;
      this.biomes = var3;
   }

   @Override
   protected String reading() {
      return "reading the dh database";
   }

   @Override
   protected void work() throws IOException {
      try (CFoYtUrgnf var1 = CFoYtUrgnf.open(this.fZVzdehWfU, this.biomes)) {
         ArrayList var2 = new ArrayList<>(var1.fullDetail());
         int var3 = Math.floorDiv(this.centerX(), 64);
         int var4 = Math.floorDiv(this.centerZ(), 64);
         var2.sort(Comparator.comparingLong(var2x -> {
            long var3x = var2x.x() - var3;
            long var5x = var2x.z() - var4;
            return var3x * var3x + var5x * var5x;
         }));
         this.total = Math.max(1, var2.size());
         this.phase = CAZWbsLOMG.Phase.BUILDING;
         ForkJoinPool var5 = pool("SGVulkanite dh import worker");
         AtomicInteger var6 = new AtomicInteger();
         AtomicLong var7 = new AtomicLong();
         Runnable var8 = () -> {
            int var5x;
            while (!this.cancelled && (var5x = var6.getAndIncrement()) < var2.size()) {
               try {
                  CFoYtUrgnf.NDpvxYNxMr var6x = var1.read((CFoYtUrgnf.NIoYKVbKjA)var2.get(var5x));
                  if (var6x != null) {
                     this.mBtVyiJZAP(var6x);
                  }
               } catch (IOException | RuntimeException var7x) {
                  if (this.skipped.incrementAndGet() <= 3) {
                     SGVulkanite.LOGGER
                        .warn(
                           "SGVK D0224 {} {} {}",
                           new Object[]{((CFoYtUrgnf.NIoYKVbKjA)var2.get(var5x)).x(), ((CFoYtUrgnf.NIoYKVbKjA)var2.get(var5x)).z(), var7x.toString()}
                        );
                  }
               }

               this.done = var7.incrementAndGet();
            }
         };

         try {
            ArrayList var9 = new ArrayList();

            for (int var10 = 0; var10 < var5.getParallelism(); var10++) {
               var9.add(var5.submit(var8));
            }

            for (Future var11 : var9) {
               var11.get();
            }
         } catch (InterruptedException var19) {
            Thread.currentThread().interrupt();
            this.cancelled = true;
         } catch (ExecutionException var20) {
            throw new IOException(var20.getCause());
         } finally {
            var5.shutdown();
         }

         if (!var1.unknownBlocks().isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0223 {}", var1.unknownBlocks());
         }
      }
   }

   private void mBtVyiJZAP(CFoYtUrgnf.NDpvxYNxMr var1) {
      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = (var2 & 3) * 16;
         int var4 = (var2 >> 2) * 16;
         if (mqVipjKkRX(var1, var3, var4)) {
            this.put(new CpgUtXYdRa.NOrUHhOUay(var1, var3, var4, this.minY, this.maxY));
         }
      }
   }

   private static boolean mqVipjKkRX(CFoYtUrgnf.NDpvxYNxMr var0, int var1, int var2) {
      for (int var3 = var1; var3 < var1 + 16; var3++) {
         for (int var4 = var2; var4 < var2 + 16; var4++) {
            int var5 = var3 * 64 + var4;
            if (var0.steps()[var5] == 0 || var0.columns()[var5] == null) {
               return false;
            }
         }
      }

      return true;
   }

   private static final class NOrUHhOUay implements CmNqIqOPFR.NMRKGEREJC {
      private final CFoYtUrgnf.NDpvxYNxMr fQtVyvhLfQ;
      private final int frnoTYuvGF;
      private final int fvWkCESTLk;
      private final int minY;
      private final int maxY;
      private final int[] ids;
      private final byte[] fshECaazvP;
      private final int[] biomeIds;
      private int fVhKZYcQjr = -1;
      private int ffRMbHtcOO;

      NOrUHhOUay(CFoYtUrgnf.NDpvxYNxMr var1, int var2, int var3, int var4, int var5) {
         this.fQtVyvhLfQ = var1;
         this.frnoTYuvGF = var2;
         this.fvWkCESTLk = var3;
         this.minY = var4;
         this.maxY = var5;
         this.ids = new int[var5 - var4];
         this.fshECaazvP = new byte[var5 - var4];
         this.biomeIds = new int[var5 - var4];
      }

      private void mYhVTcWACZ(int var1) {
         if (var1 != this.fVhKZYcQjr) {
            this.fVhKZYcQjr = var1;
            int var2 = this.frnoTYuvGF + (var1 & 15);
            int var3 = this.fvWkCESTLk + (var1 >> 4);
            long[] var4 = this.fQtVyvhLfQ.columns()[var2 * 64 + var3];
            Arrays.fill(this.ids, 0);
            Arrays.fill(this.fshECaazvP, (byte)0);
            Arrays.fill(this.biomeIds, -1);
            this.ffRMbHtcOO = this.minY;
            int var5 = Integer.MIN_VALUE;
            byte var6 = -1;
            int var7 = Integer.MAX_VALUE;
            byte var8 = -1;
            if (var4 != null) {
               for (long var12 : var4) {
                  int var14 = CFoYtUrgnf.id(var12);
                  int var15 = this.minY + CFoYtUrgnf.bottom(var12);
                  int var16 = CFoYtUrgnf.height(var12);
                  boolean var17 = var14 < this.fQtVyvhLfQ.states().length;
                  BlockState var18 = var17 ? this.fQtVyvhLfQ.states()[var14] : null;
                  byte var19 = (byte)(CFoYtUrgnf.block(var12) << 4 | CFoYtUrgnf.sky(var12));

                  for (int var20 = Math.max(var15, this.minY); var20 < Math.min(var15 + var16, this.maxY); var20++) {
                     this.ids[var20 - this.minY] = var18 == null ? 0 : var14 + 1;
                     this.fshECaazvP[var20 - this.minY] = var19;
                     this.biomeIds[var20 - this.minY] = var17 ? var14 : -1;
                  }

                  if (var18 != null) {
                     this.ffRMbHtcOO = Math.max(this.ffRMbHtcOO, Math.min(var15 + var16, this.maxY));
                  }

                  if (var15 + var16 > var5) {
                     var5 = var15 + var16;
                     var6 = (byte)(var17 ? var14 : -1);
                  }

                  if (var15 < var7) {
                     var7 = var15;
                     var8 = (byte)(var17 ? var14 : -1);
                  }
               }
            }

            for (int var21 = Math.max(var5, this.minY); var21 < this.maxY; var21++) {
               this.fshECaazvP[var21 - this.minY] = 15;
               this.biomeIds[var21 - this.minY] = var6;
            }

            for (int var22 = this.minY; var22 < Math.min(var7, this.maxY); var22++) {
               this.biomeIds[var22 - this.minY] = var8;
            }
         }
      }

      @Override
      public long key() {
         return ChunkPos.m_45589_(this.chunkX(), this.chunkZ());
      }

      @Override
      public int chunkX() {
         return this.fQtVyvhLfQ.blockX() + this.frnoTYuvGF >> 4;
      }

      @Override
      public int chunkZ() {
         return this.fQtVyvhLfQ.blockZ() + this.fvWkCESTLk >> 4;
      }

      @Override
      public int minY() {
         return this.minY;
      }

      @Override
      public int maxY() {
         return this.maxY;
      }

      @Override
      public int surface(int var1) {
         this.mYhVTcWACZ(var1);
         return this.ffRMbHtcOO;
      }

      @Override
      public @Nullable BlockState state(int var1, int var2, int var3) {
         this.mYhVTcWACZ(var3 << 4 | var1);
         int var4 = this.ids[var2 - this.minY];
         return var4 == 0 ? null : this.fQtVyvhLfQ.states()[var4 - 1];
      }

      @Override
      public @Nullable Holder<Biome> biome(int var1, int var2, int var3) {
         this.mYhVTcWACZ(var3 << 4 | var1);
         int var4 = this.biomeIds[var2 - this.minY];
         return var4 < 0 ? null : this.fQtVyvhLfQ.biomes()[var4];
      }

      @Override
      public int light(int var1, int var2, int var3) {
         this.mYhVTcWACZ(var3 << 4 | var1);
         return this.fshECaazvP[var2 - this.minY];
      }
   }
}
