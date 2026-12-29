package mobius.sgvulkanite.pd4f252d9;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9defe60e.CHfMxHHZMX;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import mobius.sgvulkanite.pf1225590.CUjChIViAv;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;

public final class CQefVwULzz {
   private static final int fDFZkrBdTI = 4;
   private static final int[][] fIRWfVquZe = new int[][]{{0, 0}, {16, 0}, {0, 16}, {-16, 0}, {0, -16}, {24, 24}};
   private static final int[][] fzCHXMsiMB = mMTqQMSerw();
   private static final int ffOsrWKtgY = 64;

   private static int[][] mMTqQMSerw() {
      ArrayList var0 = new ArrayList();

      for (byte var1 = -32; var1 <= 32; var1 += 16) {
         for (byte var2 = -32; var2 <= 32; var2 += 16) {
            var0.add(new int[]{var1, var2});
         }
      }

      var0.sort(Comparator.comparingInt(var0x -> Math.abs(var0x[0]) + Math.abs(var0x[1])));
      return var0.toArray(new int[0][]);
   }

   private CQefVwULzz() {
   }

   public static void run(CnGVsaJpEC var0, int var1, int var2) {
      ServerLevel var3 = var0.level();
      ExecutorService var4 = Executors.newFixedThreadPool(1, var0x -> {
         Thread var1x = new Thread(var0x, "SGVulkanite surface learner worker");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         return var1x;
      });
      long var5 = System.nanoTime();
      HashMap var7 = new HashMap();
      Object2IntOpenHashMap var8 = new Object2IntOpenHashMap();
      HashMap var9 = new HashMap();
      Object2IntOpenHashMap var10 = new Object2IntOpenHashMap();

      try {
         CJhtKGBxko var11 = new CJhtKGBxko(var3, var4);
         var11.mchElpuGJC(true);
         ChunkGenerator var12 = var3.getChunkSource().getGenerator();
         RandomState var13 = var3.getChunkSource().randomState();

         for (int[] var17 : var0.isTellus() ? fzCHXMsiMB : fIRWfVquZe) {
            if (Thread.currentThread().isInterrupted()) {
               return;
            }

            var11.mCtzSyNtpm(var1 + var17[0], var2 + var17[1], 4);
            Long2ObjectOpenHashMap var18 = var11.mtbbmuZCbd();
            ObjectIterator var19 = var18.long2ObjectEntrySet().iterator();

            while (var19.hasNext()) {
               Entry var20 = (Entry)var19.next();
               CUjChIViAv.NWDunPDJjK var21 = (CUjChIViAv.NWDunPDJjK)var20.getValue();
               if (var21.top() != Integer.MIN_VALUE) {
                  int var22 = (int)(var20.getLongKey() >> 32);
                  int var23 = (int)var20.getLongKey();
                  BlockState var24 = var11.mRHEKyxQwW(var22, var21.top(), var23);
                  BlockState var25 = var11.mRHEKyxQwW(var22, var21.top() - 1, var23);
                  if (var24.getFluidState().isEmpty()) {
                     var8.addTo(var21.biome(), 1);
                     var9.computeIfAbsent(var21.biome(), var0x -> new Object2IntOpenHashMap()).addTo(var24, 1);
                     BlockState var26 = var0.isTellus() ? var0.tellusTop(var22, var23, var21.top(), false) : null;
                     if (var26 != null && var26.equals(var24)) {
                        var10.addTo(var21.biome(), 1);
                     }

                     BlockState var27;
                     try {
                        var27 = CHfMxHHZMX.mqZVxULNvP(var12, var22, var23, var3, var13).getBlock(var21.top());
                     } catch (RuntimeException var33) {
                        continue;
                     }

                     if (!var27.equals(var24)) {
                        var7.computeIfAbsent(var21.biome(), var0x -> new Object2IntOpenHashMap()).addTo(List.of(var24, var25), 1);
                     }
                  }
               }
            }
         }
      } catch (RuntimeException | LinkageError var34) {
         Multiplayer.LOGGER.warn("SGVK D0193 {}", var3.dimension().identifier(), var34);
         return;
      } finally {
         var4.shutdownNow();
      }

      Registry var36 = var3.registryAccess().lookupOrThrow(Registries.BIOME);
      int var37 = 0;

      for (java.util.Map.Entry var39 : var7.entrySet()) {
         int var40 = var8.getInt(var39.getKey());
         it.unimi.dsi.fastutil.objects.Object2IntMap.Entry var41 = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry)((Object2IntOpenHashMap)var39.getValue())
            .object2IntEntrySet()
            .stream()
            .max(java.util.Map.Entry.comparingByValue())
            .orElse(null);
         Identifier var42 = Identifier.tryParse((String)var39.getKey());
         Holder var43 = var42 == null ? null : (Holder)var36.get(var42).orElse(null);
         if (var43 != null && var41 != null && var40 >= 64 && var41.getIntValue() * 2 >= var40) {
            int var44 = var9.getOrDefault(var39.getKey(), new Object2IntOpenHashMap()).getInt(((List)var41.getKey()).get(0));
            var0.useSurface(var43, (BlockState)((List)var41.getKey()).get(0), (BlockState)((List)var41.getKey()).get(1), var44 > var10.getInt(var39.getKey()));
            var37++;
         }
      }

      Multiplayer.LOGGER
         .info("SGVK D0194 {} {} {} {}", new Object[]{var37, var8.size(), var3.dimension().identifier(), (System.nanoTime() - var5) / 1000000000L});
   }
}
