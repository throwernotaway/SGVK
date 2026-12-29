package mobius.sgvulkanite.p3812cd76;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import mobius.seedgen.pc67daf3f.CMlVTAbKUC;
import mobius.seedgen.pc67daf3f.CUmYUxeaHE;
import mobius.seedgen.pc67daf3f.CrTqrOLcrt;
import mobius.seedgen.pc67daf3f.CzlsxHFkGH;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CJBEAOAuVW {
   private static final Logger ftBUgJceKE = LoggerFactory.getLogger("SGVulkanite");
   private static final ThreadLocal<List<CJBEAOAuVW.NcodwYmors>> fhQUZmDUUP = new ThreadLocal<>();
   private static final ThreadLocal<Boolean> DONE = new ThreadLocal<>();
   private final ServerLevel fEzcPzcuaF;
   private final ChunkGenerator generator;
   private final CAKGmWoCPK columns;
   private final CUmYUxeaHE decoration;
   private final StructureManager structures;
   private final Sampler fvvBiavRDK;
   private final ThreadLocal<CJBEAOAuVW.NXAbyOCmEr> terrain = ThreadLocal.withInitial(() -> new CJBEAOAuVW.NXAbyOCmEr());
   private static final ThreadLocal<Boolean> fkWSMJKymP = new ThreadLocal<>();
   private final ConcurrentHashMap<ResourceLocation, CJBEAOAuVW.NjEzrvzAVM> fODmPISRfM = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<ResourceLocation, Integer> fDvNWAtQEf = new ConcurrentHashMap<>();
   private static final CJBEAOAuVW.NjEzrvzAVM NONE = new CJBEAOAuVW.NjEzrvzAVM(null, 0.0, 0.0);
   private static final int fWiFWprTLi = 8;
   private final ConcurrentHashMap<ResourceLocation, List<int[]>> fkxMrEXdtB = new ConcurrentHashMap<>();
   volatile @Nullable Consumer<int[]> remake;
   private static final ExecutorService fLcXMSWxAF = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite big globe trees");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private final ConcurrentHashMap<Long, CompletableFuture<CUmYUxeaHE.NSnJiHIebr>> fQGsLpOURy = new ConcurrentHashMap<>();
   private static final int fPvWpkXXuC = 4;
   private final ConcurrentHashMap<Long, CompletableFuture<Void>> fDMNBjUPiA = new ConcurrentHashMap<>();
   private final Map<Long, CJBEAOAuVW.NXhEwRPUVD> chunks = Collections.synchronizedMap(new LinkedHashMap<Long, CJBEAOAuVW.NXhEwRPUVD>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, CJBEAOAuVW.NXhEwRPUVD> var1) {
         return this.size() > 1024;
      }
   });
   private final Map<Long, CUmYUxeaHE.NSnJiHIebr> fDRkIpfjnI = Collections.synchronizedMap(new LinkedHashMap<Long, CUmYUxeaHE.NSnJiHIebr>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, CUmYUxeaHE.NSnJiHIebr> var1) {
         return this.size() > 2048;
      }
   });
   private final Map<Long, List<CAKGmWoCPK.NrMJNTZDAH>[]> fQkZOfZkwp = Collections.synchronizedMap(
      new LinkedHashMap<Long, List<CAKGmWoCPK.NrMJNTZDAH>[]>(1024, 0.75F, true) {
         @Override
         protected boolean removeEldestEntry(Entry<Long, List<CAKGmWoCPK.NrMJNTZDAH>[]> var1) {
            return this.size() > 4096;
         }
      }
   );

   CJBEAOAuVW(ServerLevel var1, ChunkGenerator var2, CAKGmWoCPK var3) {
      this.fEzcPzcuaF = var1;
      this.generator = var2;
      this.columns = var3;
      this.decoration = new CUmYUxeaHE(var1, var2, Set.of());
      this.structures = new StructureManager(var1, new WorldOptions(var1.m_7328_(), false, false), null);
      this.fvvBiavRDK = CZJsdmWYOi.mfAdaGgOdd(var1.m_7726_().m_214994_());
   }

   static boolean mxEvhcSAfa() {
      return fkWSMJKymP.get() != null;
   }

   CJBEAOAuVW.@Nullable NjEzrvzAVM kind(ResourceLocation var1, int var2, int var3, int[] var4) {
      CJBEAOAuVW.NjEzrvzAVM var5 = this.fODmPISRfM.get(var1);
      if (var5 != null) {
         return var5;
      }

      boolean[] var6 = new boolean[1];
      List var7 = this.fkxMrEXdtB.computeIfAbsent(var1, var1x -> {
         var6[0] = true;
         return Collections.synchronizedList(new ArrayList<>());
      });
      synchronized (var7) {
         if (var7.isEmpty() || var7.get(var7.size() - 1) != var4) {
            var7.add(var4);
         }
      }

      if (var6[0]) {
         fLcXMSWxAF.execute(() -> {
            CJBEAOAuVW.NjEzrvzAVM var4x = this.fODmPISRfM.get(var1);

            try {
               if (var4x == null) {
                  var4x = this.harvest(var1, var2, var3);
               }
            } catch (RuntimeException | LinkageError var10) {
               ftBUgJceKE.warn("SGVK D0118 {}", var1, var10);
               var4x = NONE;
            }

            if (var4x != null) {
               this.fODmPISRfM.put(var1, var4x);
            }

            List var5x = this.fkxMrEXdtB.remove(var1);
            Consumer var6x = this.remake;
            if (var5x != null && var6x != null) {
               synchronized (var5x) {
                  var5x.forEach(var6x);
               }
            }
         });
      }

      return null;
   }

   private CJBEAOAuVW.@Nullable NjEzrvzAVM harvest(ResourceLocation var1, int var2, int var3) {
      long var4 = System.nanoTime();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      int var8 = 0;
      int var9 = 0;

      for (int var10 = 0; var10 <= 2 && var6.size() < 8; var10++) {
         for (int var11 = -var10; var11 <= var10 && var6.size() < 8; var11++) {
            for (int var12 = -var10; var12 <= var10 && var6.size() < 8; var12++) {
               if (Math.max(Math.abs(var12), Math.abs(var11)) == var10) {
                  fkWSMJKymP.set(Boolean.TRUE);

                  CJBEAOAuVW.NXhEwRPUVD var13;
                  try {
                     var13 = this.mElWOCSfbO((var2 >> 4) + var12, (var3 >> 4) + var11);
                  } finally {
                     fkWSMJKymP.remove();
                  }

                  var9++;

                  for (CJBEAOAuVW.NcodwYmors var15 : var13.sites()) {
                     if (var15.feature().equals(var1) && var6.size() < 8 && var8 < 24) {
                        var8++;
                        BlockPos var16 = BlockPos.m_122022_(var15.at());
                        ArrayList var17 = new ArrayList();
                        ArrayList var18 = new ArrayList();
                        boolean var19 = false;
                        ObjectIterator var20 = this.mTEUnmoYgV(var15).long2ObjectEntrySet().iterator();

                        while (var20.hasNext()) {
                           it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var21 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var20.next();
                           BlockPos var22 = BlockPos.m_122022_(var21.getLongKey());
                           BlockState var23 = (BlockState)var21.getValue();
                           if (var22.m_123342_() >= var16.m_123342_() && !var23.m_60795_()) {
                              var17.add(var22.m_121996_(var16));
                              var18.add(var23);
                              var19 |= var23.m_204336_(BlockTags.f_13106_);
                           }
                        }

                        if (var19) {
                           var6.add(var17);
                           var7.add(var18);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var6.isEmpty()) {
         int var27 = this.fDvNWAtQEf.merge(var1, 1, Integer::sum);
         ftBUgJceKE.debug("big globe {}: no tree in {} chunks around {} {}", new Object[]{var1, var9, var2, var3});
         return var27 >= 4 ? NONE : null;
      }

      CzlsxHFkGH.NaFksecxuS var26 = CrTqrOLcrt.ofGrown("big globe " + var1.m_135815_(), var6, var7);
      if (var26 == null) {
         return NONE;
      }

      long var28 = 0L;

      for (CMlVTAbKUC var33 : var26.variants()) {
         int var34 = var33.mUHAdTymVC();

         for (int var35 = -var34; var35 <= var34; var35++) {
            for (int var36 = -var34; var36 <= var34; var36++) {
               var28 += var33.mPizuLrstE(0, var35, var36) != null ? 1L : 0L;
            }
         }
      }

      CJBEAOAuVW.NjEzrvzAVM var30 = new CJBEAOAuVW.NjEzrvzAVM(var26, (double)var28 / var26.variants().length, (double)var6.size() / var8);
      ftBUgJceKE.info(
         "SGVulkanite: Big globe {} grown {}x in {} ms ({} chunks), {} columns a tree, {}% grew",
         new Object[]{
            var1.m_135815_(),
            var6.size(),
            (System.nanoTime() - var4) / 1000000L,
            var9,
            String.format(Locale.ROOT, "%.0f", var30.covered()),
            Math.round(100.0 * var30.grows())
         }
      );
      return var30;
   }

   public static String mNiReWANTx(ServerLevel var0, int var1, int var2, int var3) {
      ChunkGenerator var4 = var0.m_7726_().m_8481_();
      CAKGmWoCPK var5 = CAKGmWoCPK.of(var4);
      if (var5 != null && var5.readsTrees()) {
         CJBEAOAuVW var6 = new CJBEAOAuVW(var0, var4, var5);
         TreeMap var7 = new TreeMap();
         long var8 = System.nanoTime();

         for (int var10 = 0; var10 < var3; var10++) {
            for (int var11 = 0; var11 < var3; var11++) {
               fkWSMJKymP.set(Boolean.TRUE);

               CJBEAOAuVW.NXhEwRPUVD var12;
               try {
                  var12 = var6.mElWOCSfbO(var1 + var11, var2 + var10);
               } finally {
                  fkWSMJKymP.remove();
               }

               for (CJBEAOAuVW.NcodwYmors var14 : var12.sites()) {
                  boolean var15 = false;
                  ObjectIterator var16 = var6.mTEUnmoYgV(var14).values().iterator();

                  while (var16.hasNext()) {
                     BlockState var17 = (BlockState)var16.next();
                     var15 |= var17.m_204336_(BlockTags.f_13106_);
                  }

                  if (var15) {
                     var7.computeIfAbsent(var14.feature().m_135815_().replace("overworld/trees/natural/", ""), var0x -> new double[2])[0]++;
                  }
               }
            }
         }

         long var24 = System.nanoTime();
         HashMap var25 = new HashMap();

         try {
            for (int var26 = var2 << 4; var26 < var2 + var3 << 4; var26 += 4) {
               for (int var28 = var1 << 4; var28 < var1 + var3 << 4; var28 += 4) {
                  CAKGmWoCPK.NIhcJTKAUB var30 = var5.treeAt(var0, var28 + 2, var26 + 2);
                  if (var30 != null) {
                     int var31 = var28;
                     int var33 = var26;
                     CJBEAOAuVW.NjEzrvzAVM var18 = var25.computeIfAbsent(var30.tree().feature(), var3x -> {
                        CJBEAOAuVW.NjEzrvzAVM var4x = var6.harvest(var3x, var31, var33);
                        return var4x == null ? NONE : var4x;
                     });
                     if (var18.set() != null) {
                        var7.computeIfAbsent(var30.tree().feature().m_135815_().replace("overworld/trees/natural/", ""), var0x -> new double[2])[1] += 16.0
                           * var30.tree().tries()
                           / 256.0
                           * var18.grows();
                     }
                  }
               }
            }
         } catch (Throwable var23) {
            return "failed " + var23;
         }

         StringBuilder var27 = new StringBuilder();
         double var29 = 0.0;
         double var32 = 0.0;

         for (Entry var19 : var7.entrySet()) {
            var27.append(String.format(Locale.ROOT, " %s %.0f/%.1f", var19.getKey(), ((double[])var19.getValue())[0], ((double[])var19.getValue())[1]));
            var29 += Math.max(((double[])var19.getValue())[0], ((double[])var19.getValue())[1]);
            var32 += Math.min(((double[])var19.getValue())[0], ((double[])var19.getValue())[1]);
         }

         return String.format(
            Locale.ROOT,
            "tries game/far:%s | overlap %.0f%%, %d ms game, %d ms columns",
            var27,
            var29 == 0.0 ? 100.0 : 100.0 * var32 / var29,
            (var24 - var8) / 1000000L,
            (System.nanoTime() - var24) / 1000000L
         );
      } else {
         return "no big globe trees";
      }
   }

   static boolean mbjrinsiPx() {
      return fhQUZmDUUP.get() != null;
   }

   static boolean myXVfJnGQT(Holder<?> var0) {
      if (fhQUZmDUUP.get() == null) {
         return false;
      } else if (DONE.get() != null) {
         return true;
      } else {
         String var1 = var0.m_203543_().map(var0x -> var0x.m_135782_().m_135815_()).orElse("");
         if (var1.endsWith("/trees")) {
            DONE.set(Boolean.TRUE);
            return false;
         } else {
            return !CSrYOqDWTg.growsLater() && !var1.endsWith("/bushes");
         }
      }
   }

   static boolean mxujaVxCje(BlockPos var0, ResourceLocation var1) {
      List var2 = fhQUZmDUUP.get();
      if (var2 == null) {
         return false;
      }

      var2.add(new CJBEAOAuVW.NcodwYmors(var0.m_121878_(), var1));
      return true;
   }

   Holder<Biome> mqLuEbkYKw(BlockPos var1) {
      return this.generator
         .m_62218_()
         .m_203407_(QuartPos.m_175400_(var1.m_123341_()), QuartPos.m_175400_(var1.m_123342_()), QuartPos.m_175400_(var1.m_123343_()), this.fvvBiavRDK);
   }

   CJBEAOAuVW.NXhEwRPUVD mElWOCSfbO(int var1, int var2) {
      ArrayList var3 = new ArrayList();
      CUmYUxeaHE.NSnJiHIebr var4 = this.decoration.run(var1, var2, this.terrain.get(), this::mqLuEbkYKw, Set.of(), var4x -> {
         fhQUZmDUUP.set(var3);

         try {
            this.generator.m_213609_(var4x, var4x.m_6325_(var1, var2), this.structures);
         } finally {
            fhQUZmDUUP.remove();
            DONE.remove();
         }
      });
      return new CJBEAOAuVW.NXhEwRPUVD(var4, var3);
   }

   CUmYUxeaHE.NSnJiHIebr trees(int var1, int var2) {
      long var3 = ChunkPos.m_45589_(var1, var2);
      CUmYUxeaHE.NSnJiHIebr var5 = this.fDRkIpfjnI.get(var3);
      if (var5 != null) {
         return var5;
      }

      CompletableFuture var6 = new CompletableFuture();
      CompletableFuture var7 = this.fQGsLpOURy.putIfAbsent(var3, var6);
      if (var7 != null) {
         return (CUmYUxeaHE.NSnJiHIebr)var7.join();
      }

      try {
         var5 = this.fDRkIpfjnI.get(var3);
         CUmYUxeaHE.NSnJiHIebr var8 = var5 != null ? var5 : this.mNctprzlax(var1, var2, var3);
         var6.complete(var8);
         return var8;
      } catch (RuntimeException | Error var13) {
         var6.completeExceptionally(var13);
         throw var13;
      } finally {
         this.fQGsLpOURy.remove(var3);
      }
   }

   private CUmYUxeaHE.NSnJiHIebr mNctprzlax(int var1, int var2, long var3) {
      if (!CSrYOqDWTg.growsLater()) {
         CUmYUxeaHE.NSnJiHIebr var16 = this.mElWOCSfbO(var1, var2).placed();
         this.fDRkIpfjnI.put(var3, var16);
         return var16;
      }

      long var5 = ChunkPos.m_45589_(Math.floorDiv(var1, 4), Math.floorDiv(var2, 4));
      CompletableFuture var7 = new CompletableFuture();
      CompletableFuture var8 = this.fDMNBjUPiA.putIfAbsent(var5, var7);
      if (var8 != null) {
         var8.join();
         CUmYUxeaHE.NSnJiHIebr var17 = this.fDRkIpfjnI.get(var3);
         return var17 != null ? var17 : this.mJseibKvnz(var1, var2, var3);
      }

      try {
         CUmYUxeaHE.NSnJiHIebr var9 = this.mJseibKvnz(var1, var2, var3);
         var7.complete(null);
         return var9;
      } catch (RuntimeException | Error var14) {
         var7.completeExceptionally(var14);
         throw var14;
      } finally {
         this.fDMNBjUPiA.remove(var5);
      }
   }

   private CUmYUxeaHE.NSnJiHIebr mJseibKvnz(int var1, int var2, long var3) {
      int var5 = Math.floorDiv(var1, 4) * 4;
      int var6 = Math.floorDiv(var2, 4) * 4;
      ArrayList var7 = new ArrayList();
      HashMap var8 = new HashMap();

      record Planted(CJBEAOAuVW.NcodwYmors site, long chunk, int index) {
      }

      for (int var9 = var6 - 1; var9 <= var6 + 4; var9++) {
         for (int var10 = var5 - 1; var10 <= var5 + 4; var10++) {
            CJBEAOAuVW.NXhEwRPUVD var11 = this.mtAlYsqlpG(var10, var9);
            long var12 = ChunkPos.m_45589_(var10, var9);
            if (var10 >= var5 && var10 < var5 + 4 && var9 >= var6 && var9 < var6 + 4) {
               var8.put(var12, var11);
            }

            for (CJBEAOAuVW.NcodwYmors var15 : var11.sites()) {
               var7.add(new Planted(var15, var12, var7.size()));
            }
         }
      }

      double[] var20 = this.mTEpnNrsoq(var5, var6);
      var7.sort(Comparator.<Planted>comparingDouble(var1x -> {
         double var2x = (ChunkPos.m_45592_(var1x.chunk()) << 4) + 8 - var20[0];
         double var4 = (ChunkPos.m_45602_(var1x.chunk()) << 4) + 8 - var20[1];
         return var2x * var2x + var4 * var4;
      }).thenComparingInt(Planted::index));
      HashMap var21 = new HashMap();

      for (Entry var25 : var8.entrySet()) {
         Long2ObjectOpenHashMap var13 = new Long2ObjectOpenHashMap();
         CUmYUxeaHE.NSnJiHIebr var30 = ((CJBEAOAuVW.NXhEwRPUVD)var25.getValue()).placed();

         for (int var33 = 0; var33 < var30.positions().length; var33++) {
            var13.put(var30.positions()[var33], var30.states()[var33]);
         }

         var21.put((Long)var25.getKey(), var13);
      }

      if (!var7.isEmpty()) {
         Long2ObjectOpenHashMap var23 = new Long2ObjectOpenHashMap();
         CSrYOqDWTg.NTlqbBGChL var26 = new CSrYOqDWTg.NTlqbBGChL(this.fEzcPzcuaF, this.decoration, this.terrain.get(), var23, this::mqLuEbkYKw);

         for (Planted var31 : var7) {
            try {
               CUmYUxeaHE.NSnJiHIebr var34 = var26.grow(BlockPos.m_122022_(var31.site().at()), var31.site().feature(), null);
               Long2ObjectOpenHashMap var16 = (Long2ObjectOpenHashMap)var21.get(var31.chunk());
               if (var34 != null && var16 != null) {
                  for (int var17 = 0; var17 < var34.positions().length; var17++) {
                     var16.put(var34.positions()[var17], var34.states()[var17]);
                  }
               }
            } catch (ReflectiveOperationException | RuntimeException var19) {
               CSrYOqDWTg.warn(var19);
            }
         }
      }

      CUmYUxeaHE.NSnJiHIebr var24 = null;

      for (Entry var29 : var21.entrySet()) {
         long[] var32 = new long[((Long2ObjectOpenHashMap)var29.getValue()).size()];
         BlockState[] var35 = new BlockState[var32.length];
         int var36 = 0;
         ObjectIterator var37 = ((Long2ObjectOpenHashMap)var29.getValue()).long2ObjectEntrySet().iterator();

         while (var37.hasNext()) {
            it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var18 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var37.next();
            var32[var36] = var18.getLongKey();
            var35[var36++] = (BlockState)var18.getValue();
         }

         CUmYUxeaHE.NSnJiHIebr var38 = new CUmYUxeaHE.NSnJiHIebr(var32, var35);
         this.fDRkIpfjnI.put((Long)var29.getKey(), var38);
         if ((Long)var29.getKey() == var3) {
            var24 = var38;
         }
      }

      return var24;
   }

   private double[] mTEpnNrsoq(int var1, int var2) {
      double var3 = (var1 << 4) + 32;
      double var5 = (var2 << 4) + 32;

      try {
         double var7 = Double.MAX_VALUE;
         double var9 = var3;
         double var11 = var5;

         for (ServerPlayer var14 : List.copyOf(this.fEzcPzcuaF.m_6907_())) {
            double var15 = var14.m_20275_(var3, var14.m_20186_(), var5);
            if (var15 < var7) {
               var7 = var15;
               var9 = var14.m_20185_();
               var11 = var14.m_20189_();
            }
         }

         return new double[]{var9, var11};
      } catch (RuntimeException var17) {
         return new double[]{var3, var5};
      }
   }

   private CJBEAOAuVW.NXhEwRPUVD mtAlYsqlpG(int var1, int var2) {
      long var3 = ChunkPos.m_45589_(var1, var2);
      CJBEAOAuVW.NXhEwRPUVD var5 = this.chunks.get(var3);
      if (var5 == null) {
         var5 = this.mElWOCSfbO(var1, var2);
         this.chunks.put(var3, var5);
      }

      return var5;
   }

   Long2ObjectOpenHashMap<BlockState> mTEUnmoYgV(CJBEAOAuVW.NcodwYmors var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();

      try {
         new CSrYOqDWTg.NTlqbBGChL(this.fEzcPzcuaF, this.decoration, this.terrain.get(), var2, this::mqLuEbkYKw)
            .grow(BlockPos.m_122022_(var1.at()), var1.feature(), null);
      } catch (ReflectiveOperationException | RuntimeException var4) {
         CSrYOqDWTg.warn(var4);
      }

      return var2;
   }

   List<CJBEAOAuVW.NcodwYmors> mfhKrsEGMX(int var1, int var2) {
      return this.mElWOCSfbO(var1, var2).sites();
   }

   Long2ObjectOpenHashMap<BlockState> mxYyaVSCID(List<CJBEAOAuVW.NcodwYmors> var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      CSrYOqDWTg.NTlqbBGChL var3 = new CSrYOqDWTg.NTlqbBGChL(this.fEzcPzcuaF, this.decoration, this.terrain.get(), var2, this::mqLuEbkYKw);

      for (CJBEAOAuVW.NcodwYmors var5 : var1) {
         try {
            var3.grow(BlockPos.m_122022_(var5.at()), var5.feature(), null);
         } catch (ReflectiveOperationException | RuntimeException var7) {
            CSrYOqDWTg.warn(var7);
         }
      }

      return var2;
   }

   private final class NXAbyOCmEr implements CUmYUxeaHE.NvgghWVftu {
      private List<CAKGmWoCPK.NrMJNTZDAH> mftuNNHqcU(int var1, int var2) {
         long var3 = ChunkPos.m_45589_(var1 >> 4, var2 >> 4);
         List[] var5 = CJBEAOAuVW.this.fQkZOfZkwp.get(var3);
         if (var5 == null) {
            var5 = CJBEAOAuVW.this.columns
               .chunk(CJBEAOAuVW.this.fEzcPzcuaF, var1 >> 4, var2 >> 4, CJBEAOAuVW.this.fEzcPzcuaF.m_141937_(), CJBEAOAuVW.this.fEzcPzcuaF.m_151558_() - 1);
            CJBEAOAuVW.this.fQkZOfZkwp.put(var3, var5);
         }

         return var5[(var2 & 15) << 4 | var1 & 15];
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         for (CAKGmWoCPK.NrMJNTZDAH var5 : this.mftuNNHqcU(var1, var3)) {
            if (var2 >= var5.min() && var2 <= var5.max()) {
               return var5.state();
            }
         }

         return Blocks.f_50016_.m_49966_();
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         boolean var4 = var1 == Types.WORLD_SURFACE_WG || var1 == Types.WORLD_SURFACE;
         List var5 = this.mftuNNHqcU(var2, var3);

         for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
            CAKGmWoCPK.NrMJNTZDAH var7 = (CAKGmWoCPK.NrMJNTZDAH)var5.get(var6);
            if (!var7.state().m_60795_() && (var4 || var7.state().m_60819_().m_76178_())) {
               return var7.max() + 1;
            }
         }

         return CJBEAOAuVW.this.fEzcPzcuaF.m_141937_();
      }
   }

   record NXhEwRPUVD(CUmYUxeaHE.NSnJiHIebr placed, List<CJBEAOAuVW.NcodwYmors> sites) {
   }

   record NcodwYmors(long at, ResourceLocation feature) {
   }

   record NjEzrvzAVM(CzlsxHFkGH.@Nullable NaFksecxuS set, double covered, double grows) {
   }
}
