package mobius.sgvulkanite.pd4f252d9;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import mobius.seedgen.p3e22e553.CSguGGThgt.NRdwrsPYnI.NbnmzpozGR;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public final class ChUNTjrlxY implements Function<BoundingBox, NbnmzpozGR> {
   private final int maxChunks;
   private final boolean wholeColumn;
   private final ServerLevel level;
   private final LongSet noStarts = LongSets.synchronize(new LongOpenHashSet());
   private final ExecutorService threads = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1x = new Thread(var0, "SGVulkanite real structure worker");
      var1x.setDaemon(true);
      var1x.setPriority(1);
      return var1x;
   });

   public ChUNTjrlxY(ServerLevel var1) {
      this(var1, 10, false);
   }

   public ChUNTjrlxY(ServerLevel var1, int var2, boolean var3) {
      this.level = var1;
      this.maxChunks = var2;
      this.wholeColumn = var3;
   }

   public void stop() {
      this.threads.shutdownNow();
   }

   public NbnmzpozGR apply(BoundingBox var1) {
      int var2 = var1.minX() >> 4;
      int var3 = var1.minZ() >> 4;
      int var4 = (var1.maxX() >> 4) - var2 + 1;
      int var5 = (var1.maxZ() >> 4) - var3 + 1;
      if (var4 > this.maxChunks) {
         var2 += (var4 - this.maxChunks) / 2;
      }

      if (var5 > this.maxChunks) {
         var3 += (var5 - this.maxChunks) / 2;
      }

      int var6 = Math.min(this.maxChunks, var4);
      int var7 = Math.min(this.maxChunks, var5);
      if (this.noStarts.size() > 2000000) {
         this.noStarts.clear();
      }

      CJhtKGBxko var8 = new CJhtKGBxko(this.level, this.threads).mdSYVloxnr(this.noStarts);
      List var9 = var8.mLLPEAiYSo(var2, var3, var6, var7);
      Long2ObjectOpenHashMap var10 = (Long2ObjectOpenHashMap)var9.get(0);
      Long2ObjectOpenHashMap var11 = (Long2ObjectOpenHashMap)var9.get(1);
      ArrayList var12 = new ArrayList();
      ArrayList var13 = new ArrayList();
      MutableBlockPos var14 = new MutableBlockPos();
      int var15 = this.wholeColumn ? this.level.getMinY() : Math.max(var1.minY(), this.level.getMinY());
      int var16 = this.wholeColumn ? this.level.getMaxY() : Math.min(var1.maxY(), this.level.getMaxY());

      for (int var17 = Math.max(var1.minX(), var2 << 4); var17 <= Math.min(var1.maxX(), (var2 + var6 << 4) - 1); var17++) {
         for (int var18 = Math.max(var1.minZ(), var3 << 4); var18 <= Math.min(var1.maxZ(), (var3 + var7 << 4) - 1); var18++) {
            long var19 = ChunkPos.pack(var17 >> 4, var18 >> 4);
            ProtoChunk var21 = (ProtoChunk)var10.get(var19);
            ProtoChunk var22 = (ProtoChunk)var11.get(var19);
            if (var21 != null && var22 != null) {
               for (int var23 = var15; var23 <= var16; var23++) {
                  BlockState var24 = var21.getBlockState(var14.set(var17, var23, var18));
                  if (!var24.isAir() && !var24.equals(var22.getBlockState(var14))) {
                     var12.add(var14.immutable());
                     var13.add(var24);
                  }
               }
            }
         }
      }

      return new NbnmzpozGR(var12, var13);
   }
}
