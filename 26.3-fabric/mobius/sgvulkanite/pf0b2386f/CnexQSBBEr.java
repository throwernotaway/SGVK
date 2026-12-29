package mobius.sgvulkanite.pf0b2386f;

import com.mojang.datafixers.DataFixer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import mobius.sgvulkanite.p9defe60e.CoEZWaEgez;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import org.jspecify.annotations.Nullable;

public final class CnexQSBBEr extends CvzwRtBnYg {
   private final List<Path> fjxoOaMOzU;
   private final ResourceKey<Level> dimension;
   private final LevelHeightAccessor height;
   private final PalettedContainerFactory fWWWirkGyF;
   private final DataFixer fFaBCvhbpc;
   private final @Nullable Runnable before;
   private boolean fFADLairak;
   private final String generator;

   public CnexQSBBEr(
      String var1,
      List<Path> var2,
      ResourceKey<Level> var3,
      String var4,
      LevelHeightAccessor var5,
      RegistryAccess var6,
      DataFixer var7,
      CMgnelgVHr var8,
      @Nullable Path var9,
      @Nullable Runnable var10
   ) {
      super(var1, var8, var5.getMinY(), var5.getMinY() + var5.getHeight(), var9);
      this.fjxoOaMOzU = var2;
      this.dimension = var3;
      this.generator = var4;
      this.height = var5;
      this.fWWWirkGyF = PalettedContainerFactory.create(var6);
      this.fFaBCvhbpc = var7;
      this.before = var10;
   }

   public CnexQSBBEr newerReplaces() {
      this.fFADLairak = true;
      return this;
   }

   @Override
   protected String reading() {
      return "reading region files";
   }

   @Override
   protected void work() throws IOException {
      if (this.before != null) {
         this.before.run();
      }

      ArrayList var1 = new ArrayList();

      for (Path var3 : this.fjxoOaMOzU) {
         try (Stream var4 = Files.list(var3)) {
            var4.filter(var0 -> regionOf(var0) != null).sorted().forEach(var1::add);
         }
      }

      this.nearestFirst(var1, CnexQSBBEr::regionOf);
      this.total = Math.max(1, var1.size());
      this.phase = CvzwRtBnYg.Phase.BUILDING;
      ForkJoinPool var20 = pool("SGVulkanite region import worker");
      AtomicLong var21 = new AtomicLong();
      AtomicInteger var22 = new AtomicInteger();
      Runnable var5 = () -> {
         int var4x;
         while (!this.cancelled && (var4x = var22.getAndIncrement()) < var1.size()) {
            try {
               this.msmMcWbCNL((Path)var1.get(var4x));
            } catch (IOException | RuntimeException var6x) {
               this.skipped.incrementAndGet();
            }

            this.done = var21.incrementAndGet();
         }
      };

      try {
         ArrayList var6 = new ArrayList();

         for (int var7 = 0; var7 < var20.getParallelism(); var7++) {
            var6.add(var20.submit(var5));
         }

         for (Future var8 : var6) {
            var8.get();
         }
      } catch (InterruptedException var17) {
         Thread.currentThread().interrupt();
         this.cancelled = true;
      } catch (ExecutionException var18) {
         throw new IOException(var18.getCause());
      } finally {
         var20.shutdown();
      }
   }

   static int @Nullable [] regionOf(Path var0) {
      return CoEZWaEgez.regionOf(var0);
   }

   private void msmMcWbCNL(Path var1) throws IOException {
      CoEZWaEgez.forEach(var1, () -> this.cancelled, this::mIsPXYCutr, (var1x, var2) -> {
         if (this.skipped.incrementAndGet() <= 3) {
            SGVulkanite.LOGGER.warn("Chunk {} unreadable, skipped: {}", var1x, var2.toString());
         }
      });
   }

   private void mIsPXYCutr(CompoundTag var1, int var2, int var3) throws IOException {
      CoEZWaEgez.NZBmVXEbfx var4 = CoEZWaEgez.parse(var1, var2, var3, this.dimension, this.generator, this.fFaBCvhbpc, this.height, this.fWWWirkGyF);
      if (var4 != null) {
         boolean var5 = this.fFADLairak && !this.store.seenThisSession(var2, var3);
         this.put(CMgnelgVHr.columns(var2, var3, this.minY, var4.minSection(), var4.sections(), var4.sky(), var4.block(), var4.surface()), var5);
      }
   }
}
