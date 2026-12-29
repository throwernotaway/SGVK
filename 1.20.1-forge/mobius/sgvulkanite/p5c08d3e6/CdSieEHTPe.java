package mobius.sgvulkanite.p5c08d3e6;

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
import mobius.sgvulkanite.p0be83a4f.CefDmIjmhc;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.p3812cd76.CGmSozTlAy;
import mobius.sgvulkanite.p3812cd76.CRzClcefCS;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;

public final class CdSieEHTPe {
   private static final int fsQBnUgmXV = 4;
   private static final int[][] fowPbixqCH = new int[][]{{0, 0}, {16, 0}, {0, 16}, {-16, 0}, {0, -16}, {24, 24}};
   private static final int[][] frgKQiMWKv = mAujgdXZQp();
   private static final int fHvVAcozAc = 64;

   private static int[][] mAujgdXZQp() {
      ArrayList var0 = new ArrayList();

      for (byte var1 = -32; var1 <= 32; var1 += 16) {
         for (byte var2 = -32; var2 <= 32; var2 += 16) {
            var0.add(new int[]{var1, var2});
         }
      }

      var0.sort(Comparator.comparingInt(var0x -> Math.abs(var0x[0]) + Math.abs(var0x[1])));
      return var0.toArray(new int[0][]);
   }

   private CdSieEHTPe() {
   }

   public static void run(CGmSozTlAy var0, int var1, int var2) {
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
         CpfqMYBwHy var11 = new CpfqMYBwHy(var3, var4);
         var11.mufnbVtXDs(true);
         ChunkGenerator var12 = var3.m_7726_().m_8481_();
         RandomState var13 = var3.m_7726_().m_214994_();

         for (int[] var17 : var0.isTellus() ? frgKQiMWKv : fowPbixqCH) {
            if (Thread.currentThread().isInterrupted()) {
               return;
            }

            var11.mCIzlwqeTa(var1 + var17[0], var2 + var17[1], 4);
            Long2ObjectOpenHashMap var18 = var11.mtsGPBiycm();
            ObjectIterator var19 = var18.long2ObjectEntrySet().iterator();

            while (var19.hasNext()) {
               Entry var20 = (Entry)var19.next();
               CefDmIjmhc.NflYDWVSYq var21 = (CefDmIjmhc.NflYDWVSYq)var20.getValue();
               if (var21.top() != Integer.MIN_VALUE) {
                  int var22 = (int)(var20.getLongKey() >> 32);
                  int var23 = (int)var20.getLongKey();
                  BlockState var24 = var11.mCIlzpklcI(var22, var21.top(), var23);
                  BlockState var25 = var11.mCIlzpklcI(var22, var21.top() - 1, var23);
                  if (var24.m_60819_().m_76178_()) {
                     var8.addTo(var21.biome(), 1);
                     var9.computeIfAbsent(var21.biome(), var0x -> new Object2IntOpenHashMap()).addTo(var24, 1);
                     BlockState var26 = var0.isTellus() ? var0.tellusTop(var22, var23, var21.top(), false) : null;
                     if (var26 != null && var26.equals(var24)) {
                        var10.addTo(var21.biome(), 1);
                     }

                     BlockState var27;
                     try {
                        var27 = CRzClcefCS.mhxRWimpmO(var12, var22, var23, var3, var13).m_183556_(var21.top());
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
         Multiplayer.LOGGER.warn("SGVK D0198 {}", var3.m_46472_().m_135782_(), var34);
         return;
      } finally {
         var4.shutdownNow();
      }

      Registry var36 = var3.m_9598_().m_175515_(Registries.f_256952_);
      int var37 = 0;

      for (java.util.Map.Entry var39 : var7.entrySet()) {
         int var40 = var8.getInt(var39.getKey());
         it.unimi.dsi.fastutil.objects.Object2IntMap.Entry var41 = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry)((Object2IntOpenHashMap)var39.getValue())
            .object2IntEntrySet()
            .stream()
            .max(java.util.Map.Entry.comparingByValue())
            .orElse(null);
         ResourceLocation var42 = ResourceLocation.m_135820_((String)var39.getKey());
         Holder var43 = var42 == null ? null : (Holder)var36.m_203636_(ResourceKey.m_135785_(var36.m_123023_(), var42)).orElse(null);
         if (var43 != null && var41 != null && var40 >= 64 && var41.getIntValue() * 2 >= var40) {
            int var44 = var9.getOrDefault(var39.getKey(), new Object2IntOpenHashMap()).getInt(((List)var41.getKey()).get(0));
            var0.useSurface(var43, (BlockState)((List)var41.getKey()).get(0), (BlockState)((List)var41.getKey()).get(1), var44 > var10.getInt(var39.getKey()));
            var37++;
         }
      }

      Multiplayer.LOGGER
         .info("SGVK D0199 {} {} {} {}", new Object[]{var37, var8.size(), var3.m_46472_().m_135782_(), (System.nanoTime() - var5) / 1000000000L});
   }
}
