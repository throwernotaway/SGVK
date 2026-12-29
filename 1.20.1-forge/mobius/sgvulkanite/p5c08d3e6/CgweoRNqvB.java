package mobius.sgvulkanite.p5c08d3e6;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import mobius.seedgen.pc67daf3f.CGhYUiugor;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public final class CgweoRNqvB implements Function<BoundingBox, CGhYUiugor.NpCoqGciQu.NhmNtGvXmh> {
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

   public CgweoRNqvB(ServerLevel var1) {
      this(var1, 10, false);
   }

   public CgweoRNqvB(ServerLevel var1, int var2, boolean var3) {
      this.level = var1;
      this.maxChunks = var2;
      this.wholeColumn = var3;
   }

   public void stop() {
      this.threads.shutdownNow();
   }

   public CGhYUiugor.NpCoqGciQu.NhmNtGvXmh apply(BoundingBox var1) {
      int var2 = var1.m_162395_() >> 4;
      int var3 = var1.m_162398_() >> 4;
      int var4 = (var1.m_162399_() >> 4) - var2 + 1;
      int var5 = (var1.m_162401_() >> 4) - var3 + 1;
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

      CpfqMYBwHy var8 = new CpfqMYBwHy(this.level, this.threads).mFvkPDrdZs(this.noStarts);
      List var9 = var8.mAXbUzeuLA(var2, var3, var6, var7);
      Long2ObjectOpenHashMap var10 = (Long2ObjectOpenHashMap)var9.get(0);
      Long2ObjectOpenHashMap var11 = (Long2ObjectOpenHashMap)var9.get(1);
      ArrayList var12 = new ArrayList();
      ArrayList var13 = new ArrayList();
      MutableBlockPos var14 = new MutableBlockPos();
      int var15 = this.wholeColumn ? this.level.m_141937_() : Math.max(var1.m_162396_(), this.level.m_141937_());
      int var16 = this.wholeColumn ? this.level.m_151558_() - 1 : Math.min(var1.m_162400_(), this.level.m_151558_() - 1);

      for (int var17 = Math.max(var1.m_162395_(), var2 << 4); var17 <= Math.min(var1.m_162399_(), (var2 + var6 << 4) - 1); var17++) {
         for (int var18 = Math.max(var1.m_162398_(), var3 << 4); var18 <= Math.min(var1.m_162401_(), (var3 + var7 << 4) - 1); var18++) {
            long var19 = ChunkPos.m_45589_(var17 >> 4, var18 >> 4);
            ProtoChunk var21 = (ProtoChunk)var10.get(var19);
            ProtoChunk var22 = (ProtoChunk)var11.get(var19);
            if (var21 != null && var22 != null) {
               for (int var23 = var15; var23 <= var16; var23++) {
                  BlockState var24 = var21.m_8055_(var14.m_122178_(var17, var23, var18));
                  if (!var24.m_60795_() && !var24.equals(var22.m_8055_(var14))) {
                     var12.add(var14.m_7949_());
                     var13.add(var24);
                  }
               }
            }
         }
      }

      return new CGhYUiugor.NpCoqGciQu.NhmNtGvXmh(var12, var13);
   }
}
