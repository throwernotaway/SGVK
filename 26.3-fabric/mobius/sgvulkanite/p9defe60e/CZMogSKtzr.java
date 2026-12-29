package mobius.sgvulkanite.p9defe60e;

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
import mobius.seedgen.p3e22e553.CUrHCDIWly;
import mobius.seedgen.p3e22e553.CmcpKDhWuF;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.seedgen.p3e22e553.CGuRROLzxf.NjHhJotulO;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NTlDtetjKA;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NoUjofjHKi;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.resources.Identifier;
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

public final class CZMogSKtzr {
   private static final Logger fsrGfQAseG = LoggerFactory.getLogger("SGVulkanite");
   private static final ThreadLocal<List<CZMogSKtzr.NJfqdBZJll>> fDmOBinDbJ = new ThreadLocal<>();
   private static final ThreadLocal<Boolean> DONE = new ThreadLocal<>();
   private final ServerLevel fuBooCjSOm;
   private final ChunkGenerator generator;
   private final CESMOsnROB columns;
   private final CUrHCDIWly decoration;
   private final StructureManager structures;
   private final Sampler sampler;
   private final ThreadLocal<CZMogSKtzr.NoKztZPOYv> terrain = ThreadLocal.withInitial(() -> new CZMogSKtzr.NoKztZPOYv());
   private static final ThreadLocal<Boolean> fkcAkoZnQM = new ThreadLocal<>();
   private final ConcurrentHashMap<Identifier, CZMogSKtzr.NhjddszgXk> fsQmOdjoqr = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Identifier, Integer> fRVhjDeqHP = new ConcurrentHashMap<>();
   private static final CZMogSKtzr.NhjddszgXk NONE = new CZMogSKtzr.NhjddszgXk(null, 0.0, 0.0);
   private static final int flfXdKvmlb = 8;
   private final ConcurrentHashMap<Identifier, List<int[]>> fooNmwlzwv = new ConcurrentHashMap<>();
   volatile @Nullable Consumer<int[]> remake;
   private static final ExecutorService fuXlYeriAe = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite big globe trees");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private final ConcurrentHashMap<Long, CompletableFuture<NTlDtetjKA>> fxCFdJskSM = new ConcurrentHashMap<>();
   private static final int feGcJvsufI = 4;
   private final ConcurrentHashMap<Long, CompletableFuture<Void>> fUZPllzYZW = new ConcurrentHashMap<>();
   private final Map<Long, CZMogSKtzr.NLURhxKKkd> chunks = Collections.synchronizedMap(new LinkedHashMap<Long, CZMogSKtzr.NLURhxKKkd>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, CZMogSKtzr.NLURhxKKkd> var1) {
         return this.size() > 1024;
      }
   });
   private final Map<Long, NTlDtetjKA> fNEUcRJBbn = Collections.synchronizedMap(new LinkedHashMap<Long, NTlDtetjKA>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, NTlDtetjKA> var1) {
         return this.size() > 2048;
      }
   });
   private final Map<Long, List<CESMOsnROB.NxhkViraWt>[]> fEvmsovgkz = Collections.synchronizedMap(
      new LinkedHashMap<Long, List<CESMOsnROB.NxhkViraWt>[]>(1024, 0.75F, true) {
         @Override
         protected boolean removeEldestEntry(Entry<Long, List<CESMOsnROB.NxhkViraWt>[]> var1) {
            return this.size() > 4096;
         }
      }
   );

   CZMogSKtzr(ServerLevel var1, ChunkGenerator var2, CESMOsnROB var3) {
      this.fuBooCjSOm = var1;
      this.generator = var2;
      this.columns = var3;
      this.decoration = new CUrHCDIWly(var1, var2, Set.of());
      this.structures = new StructureManager(var1, new WorldOptions(var1.getSeed(), false, false), null);
      this.sampler = CwNwAzyQpf.mrkrzahnkA(var1.getChunkSource().randomState());
   }

   static boolean mjWVVSDnjt() {
      return fkcAkoZnQM.get() != null;
   }

   CZMogSKtzr.@Nullable NhjddszgXk kind(Identifier var1, int var2, int var3, int[] var4) {
      CZMogSKtzr.NhjddszgXk var5 = this.fsQmOdjoqr.get(var1);
      if (var5 != null) {
         return var5;
      }

      boolean[] var6 = new boolean[1];
      List var7 = this.fooNmwlzwv.computeIfAbsent(var1, var1x -> {
         var6[0] = true;
         return Collections.synchronizedList(new ArrayList<>());
      });
      synchronized (var7) {
         if (var7.isEmpty() || var7.get(var7.size() - 1) != var4) {
            var7.add(var4);
         }
      }

      if (var6[0]) {
         fuXlYeriAe.execute(() -> {
            CZMogSKtzr.NhjddszgXk var4x = this.fsQmOdjoqr.get(var1);

            try {
               if (var4x == null) {
                  var4x = this.harvest(var1, var2, var3);
               }
            } catch (RuntimeException | LinkageError var10) {
               fsrGfQAseG.warn("SGVK D0135 {}", var1, var10);
               var4x = NONE;
            }

            if (var4x != null) {
               this.fsQmOdjoqr.put(var1, var4x);
            }

            List var5x = this.fooNmwlzwv.remove(var1);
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

   private CZMogSKtzr.@Nullable NhjddszgXk harvest(Identifier var1, int var2, int var3) {
      long var4 = System.nanoTime();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      int var8 = 0;
      int var9 = 0;

      for (int var10 = 0; var10 <= 2 && var6.size() < 8; var10++) {
         for (int var11 = -var10; var11 <= var10 && var6.size() < 8; var11++) {
            for (int var12 = -var10; var12 <= var10 && var6.size() < 8; var12++) {
               if (Math.max(Math.abs(var12), Math.abs(var11)) == var10) {
                  fkcAkoZnQM.set(Boolean.TRUE);

                  CZMogSKtzr.NLURhxKKkd var13;
                  try {
                     var13 = this.mRlNKWHJcD((var2 >> 4) + var12, (var3 >> 4) + var11);
                  } finally {
                     fkcAkoZnQM.remove();
                  }

                  var9++;

                  for (CZMogSKtzr.NJfqdBZJll var15 : var13.sites()) {
                     if (var15.feature().equals(var1) && var6.size() < 8 && var8 < 24) {
                        var8++;
                        BlockPos var16 = BlockPos.of(var15.at());
                        ArrayList var17 = new ArrayList();
                        ArrayList var18 = new ArrayList();
                        boolean var19 = false;
                        ObjectIterator var20 = this.mhsMbijwkd(var15).long2ObjectEntrySet().iterator();

                        while (var20.hasNext()) {
                           it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var21 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var20.next();
                           BlockPos var22 = BlockPos.of(var21.getLongKey());
                           BlockState var23 = (BlockState)var21.getValue();
                           if (var22.getY() >= var16.getY() && !var23.isAir()) {
                              var17.add(var22.subtract(var16));
                              var18.add(var23);
                              var19 |= var23.is(BlockTags.LOGS);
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
         int var27 = this.fRVhjDeqHP.merge(var1, 1, Integer::sum);
         fsrGfQAseG.debug("big globe {}: no tree in {} chunks around {} {}", new Object[]{var1, var9, var2, var3});
         return var27 >= 4 ? NONE : null;
      }

      NjHhJotulO var26 = CygqBurAyQ.ofGrown("big globe " + var1.getPath(), var6, var7);
      if (var26 == null) {
         return NONE;
      }

      long var28 = 0L;

      for (CmcpKDhWuF var33 : var26.variants()) {
         int var34 = var33.mvNbURTxcw();

         for (int var35 = -var34; var35 <= var34; var35++) {
            for (int var36 = -var34; var36 <= var34; var36++) {
               var28 += var33.mVfcbKnWiv(0, var35, var36) != null ? 1L : 0L;
            }
         }
      }

      CZMogSKtzr.NhjddszgXk var30 = new CZMogSKtzr.NhjddszgXk(var26, (double)var28 / var26.variants().length, (double)var6.size() / var8);
      fsrGfQAseG.info(
         "SGVulkanite: Big globe {} grown {}x in {} ms ({} chunks), {} columns a tree, {}% grew",
         new Object[]{
            var1.getPath(),
            var6.size(),
            (System.nanoTime() - var4) / 1000000L,
            var9,
            String.format(Locale.ROOT, "%.0f", var30.covered()),
            Math.round(100.0 * var30.grows())
         }
      );
      return var30;
   }

   public static String mOJCmejeea(ServerLevel var0, int var1, int var2, int var3) {
      ChunkGenerator var4 = var0.getChunkSource().getGenerator();
      CESMOsnROB var5 = CESMOsnROB.of(var4);
      if (var5 != null && var5.readsTrees()) {
         CZMogSKtzr var6 = new CZMogSKtzr(var0, var4, var5);
         TreeMap var7 = new TreeMap();
         long var8 = System.nanoTime();

         for (int var10 = 0; var10 < var3; var10++) {
            for (int var11 = 0; var11 < var3; var11++) {
               fkcAkoZnQM.set(Boolean.TRUE);

               CZMogSKtzr.NLURhxKKkd var12;
               try {
                  var12 = var6.mRlNKWHJcD(var1 + var11, var2 + var10);
               } finally {
                  fkcAkoZnQM.remove();
               }

               for (CZMogSKtzr.NJfqdBZJll var14 : var12.sites()) {
                  boolean var15 = false;
                  ObjectIterator var16 = var6.mhsMbijwkd(var14).values().iterator();

                  while (var16.hasNext()) {
                     BlockState var17 = (BlockState)var16.next();
                     var15 |= var17.is(BlockTags.LOGS);
                  }

                  if (var15) {
                     var7.computeIfAbsent(var14.feature().getPath().replace("overworld/trees/natural/", ""), var0x -> new double[2])[0]++;
                  }
               }
            }
         }

         long var24 = System.nanoTime();
         HashMap var25 = new HashMap();

         try {
            for (int var26 = var2 << 4; var26 < var2 + var3 << 4; var26 += 4) {
               for (int var28 = var1 << 4; var28 < var1 + var3 << 4; var28 += 4) {
                  CESMOsnROB.NSDeWMfPZn var30 = var5.treeAt(var0, var28 + 2, var26 + 2);
                  if (var30 != null) {
                     int var31 = var28;
                     int var33 = var26;
                     CZMogSKtzr.NhjddszgXk var18 = var25.computeIfAbsent(var30.tree().feature(), var3x -> {
                        CZMogSKtzr.NhjddszgXk var4x = var6.harvest(var3x, var31, var33);
                        return var4x == null ? NONE : var4x;
                     });
                     if (var18.set() != null) {
                        var7.computeIfAbsent(var30.tree().feature().getPath().replace("overworld/trees/natural/", ""), var0x -> new double[2])[1] += 16.0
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

   static boolean mSWZCyMZal() {
      return fDmOBinDbJ.get() != null;
   }

   static boolean mTZdUDmAqA(Holder<?> var0) {
      if (fDmOBinDbJ.get() == null) {
         return false;
      } else if (DONE.get() != null) {
         return true;
      } else {
         String var1 = var0.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
         if (var1.endsWith("/trees")) {
            DONE.set(Boolean.TRUE);
            return false;
         } else {
            return !ChCSiLgVZR.growsLater() && !var1.endsWith("/bushes");
         }
      }
   }

   static boolean mZyZrmEiHT(BlockPos var0, Identifier var1) {
      List var2 = fDmOBinDbJ.get();
      if (var2 == null) {
         return false;
      }

      var2.add(new CZMogSKtzr.NJfqdBZJll(var0.asLong(), var1));
      return true;
   }

   Holder<Biome> mqMXaLgnYF(BlockPos var1) {
      return this.generator
         .getBiomeSource()
         .createResolver(this.sampler)
         .getNoiseBiome(QuartPos.fromBlock(var1.getX()), QuartPos.fromBlock(var1.getY()), QuartPos.fromBlock(var1.getZ()));
   }

   CZMogSKtzr.NLURhxKKkd mRlNKWHJcD(int var1, int var2) {
      ArrayList var3 = new ArrayList();
      NTlDtetjKA var4 = this.decoration.run(var1, var2, this.terrain.get(), this::mqMXaLgnYF, Set.of(), var4x -> {
         fDmOBinDbJ.set(var3);

         try {
            this.generator.applyBiomeDecoration(var4x, var4x.getChunk(var1, var2), this.structures);
         } finally {
            fDmOBinDbJ.remove();
            DONE.remove();
         }
      });
      return new CZMogSKtzr.NLURhxKKkd(var4, var3);
   }

   NTlDtetjKA trees(int var1, int var2) {
      long var3 = ChunkPos.pack(var1, var2);
      NTlDtetjKA var5 = this.fNEUcRJBbn.get(var3);
      if (var5 != null) {
         return var5;
      }

      CompletableFuture var6 = new CompletableFuture();
      CompletableFuture var7 = this.fxCFdJskSM.putIfAbsent(var3, var6);
      if (var7 != null) {
         return (NTlDtetjKA)var7.join();
      }

      try {
         var5 = this.fNEUcRJBbn.get(var3);
         NTlDtetjKA var8 = var5 != null ? var5 : this.mzjimeDboB(var1, var2, var3);
         var6.complete(var8);
         return var8;
      } catch (RuntimeException | Error var13) {
         var6.completeExceptionally(var13);
         throw var13;
      } finally {
         this.fxCFdJskSM.remove(var3);
      }
   }

   private NTlDtetjKA mzjimeDboB(int var1, int var2, long var3) {
      if (!ChCSiLgVZR.growsLater()) {
         NTlDtetjKA var16 = this.mRlNKWHJcD(var1, var2).placed();
         this.fNEUcRJBbn.put(var3, var16);
         return var16;
      }

      long var5 = ChunkPos.pack(Math.floorDiv(var1, 4), Math.floorDiv(var2, 4));
      CompletableFuture var7 = new CompletableFuture();
      CompletableFuture var8 = this.fUZPllzYZW.putIfAbsent(var5, var7);
      if (var8 != null) {
         var8.join();
         NTlDtetjKA var17 = this.fNEUcRJBbn.get(var3);
         return var17 != null ? var17 : this.mrIuiZRVjQ(var1, var2, var3);
      }

      try {
         NTlDtetjKA var9 = this.mrIuiZRVjQ(var1, var2, var3);
         var7.complete(null);
         return var9;
      } catch (RuntimeException | Error var14) {
         var7.completeExceptionally(var14);
         throw var14;
      } finally {
         this.fUZPllzYZW.remove(var5);
      }
   }

   private NTlDtetjKA mrIuiZRVjQ(int var1, int var2, long var3) {
      int var5 = Math.floorDiv(var1, 4) * 4;
      int var6 = Math.floorDiv(var2, 4) * 4;
      ArrayList var7 = new ArrayList();
      HashMap var8 = new HashMap();

      record Planted(CZMogSKtzr.NJfqdBZJll site, long chunk, int index) {
      }

      for (int var9 = var6 - 1; var9 <= var6 + 4; var9++) {
         for (int var10 = var5 - 1; var10 <= var5 + 4; var10++) {
            CZMogSKtzr.NLURhxKKkd var11 = this.mpALVGGWCW(var10, var9);
            long var12 = ChunkPos.pack(var10, var9);
            if (var10 >= var5 && var10 < var5 + 4 && var9 >= var6 && var9 < var6 + 4) {
               var8.put(var12, var11);
            }

            for (CZMogSKtzr.NJfqdBZJll var15 : var11.sites()) {
               var7.add(new Planted(var15, var12, var7.size()));
            }
         }
      }

      double[] var20 = this.mPvolkGVNK(var5, var6);
      var7.sort(Comparator.<Planted>comparingDouble(var1x -> {
         double var2x = (ChunkPos.getX(var1x.chunk()) << 4) + 8 - var20[0];
         double var4 = (ChunkPos.getZ(var1x.chunk()) << 4) + 8 - var20[1];
         return var2x * var2x + var4 * var4;
      }).thenComparingInt(Planted::index));
      HashMap var21 = new HashMap();

      for (Entry var25 : var8.entrySet()) {
         Long2ObjectOpenHashMap var13 = new Long2ObjectOpenHashMap();
         NTlDtetjKA var30 = ((CZMogSKtzr.NLURhxKKkd)var25.getValue()).placed();

         for (int var33 = 0; var33 < var30.positions().length; var33++) {
            var13.put(var30.positions()[var33], var30.states()[var33]);
         }

         var21.put((Long)var25.getKey(), var13);
      }

      if (!var7.isEmpty()) {
         Long2ObjectOpenHashMap var23 = new Long2ObjectOpenHashMap();
         ChCSiLgVZR.NNuvWblNaM var26 = new ChCSiLgVZR.NNuvWblNaM(this.fuBooCjSOm, this.decoration, this.terrain.get(), var23, this::mqMXaLgnYF);

         for (Planted var31 : var7) {
            try {
               NTlDtetjKA var34 = var26.grow(BlockPos.of(var31.site().at()), var31.site().feature(), null);
               Long2ObjectOpenHashMap var16 = (Long2ObjectOpenHashMap)var21.get(var31.chunk());
               if (var34 != null && var16 != null) {
                  for (int var17 = 0; var17 < var34.positions().length; var17++) {
                     var16.put(var34.positions()[var17], var34.states()[var17]);
                  }
               }
            } catch (ReflectiveOperationException | RuntimeException var19) {
               ChCSiLgVZR.warn(var19);
            }
         }
      }

      NTlDtetjKA var24 = null;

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

         NTlDtetjKA var38 = new NTlDtetjKA(var32, var35);
         this.fNEUcRJBbn.put((Long)var29.getKey(), var38);
         if ((Long)var29.getKey() == var3) {
            var24 = var38;
         }
      }

      return var24;
   }

   private double[] mPvolkGVNK(int var1, int var2) {
      double var3 = (var1 << 4) + 32;
      double var5 = (var2 << 4) + 32;

      try {
         double var7 = Double.MAX_VALUE;
         double var9 = var3;
         double var11 = var5;

         for (ServerPlayer var14 : List.copyOf(this.fuBooCjSOm.players())) {
            double var15 = var14.distanceToSqr(var3, var14.getY(), var5);
            if (var15 < var7) {
               var7 = var15;
               var9 = var14.getX();
               var11 = var14.getZ();
            }
         }

         return new double[]{var9, var11};
      } catch (RuntimeException var17) {
         return new double[]{var3, var5};
      }
   }

   private CZMogSKtzr.NLURhxKKkd mpALVGGWCW(int var1, int var2) {
      long var3 = ChunkPos.pack(var1, var2);
      CZMogSKtzr.NLURhxKKkd var5 = this.chunks.get(var3);
      if (var5 == null) {
         var5 = this.mRlNKWHJcD(var1, var2);
         this.chunks.put(var3, var5);
      }

      return var5;
   }

   Long2ObjectOpenHashMap<BlockState> mhsMbijwkd(CZMogSKtzr.NJfqdBZJll var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();

      try {
         new ChCSiLgVZR.NNuvWblNaM(this.fuBooCjSOm, this.decoration, this.terrain.get(), var2, this::mqMXaLgnYF)
            .grow(BlockPos.of(var1.at()), var1.feature(), null);
      } catch (ReflectiveOperationException | RuntimeException var4) {
         ChCSiLgVZR.warn(var4);
      }

      return var2;
   }

   List<CZMogSKtzr.NJfqdBZJll> maCjArnNgd(int var1, int var2) {
      return this.mRlNKWHJcD(var1, var2).sites();
   }

   Long2ObjectOpenHashMap<BlockState> mlhfbuOWXd(List<CZMogSKtzr.NJfqdBZJll> var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      ChCSiLgVZR.NNuvWblNaM var3 = new ChCSiLgVZR.NNuvWblNaM(this.fuBooCjSOm, this.decoration, this.terrain.get(), var2, this::mqMXaLgnYF);

      for (CZMogSKtzr.NJfqdBZJll var5 : var1) {
         try {
            var3.grow(BlockPos.of(var5.at()), var5.feature(), null);
         } catch (ReflectiveOperationException | RuntimeException var7) {
            ChCSiLgVZR.warn(var7);
         }
      }

      return var2;
   }

   record NJfqdBZJll(long at, Identifier feature) {
   }

   record NLURhxKKkd(NTlDtetjKA placed, List<CZMogSKtzr.NJfqdBZJll> sites) {
   }

   record NhjddszgXk(@Nullable NjHhJotulO set, double covered, double grows) {
   }

   private final class NoKztZPOYv implements NoUjofjHKi {
      private List<CESMOsnROB.NxhkViraWt> mSoBhAmfpe(int var1, int var2) {
         long var3 = ChunkPos.pack(var1 >> 4, var2 >> 4);
         List[] var5 = CZMogSKtzr.this.fEvmsovgkz.get(var3);
         if (var5 == null) {
            var5 = CZMogSKtzr.this.columns
               .chunk(CZMogSKtzr.this.fuBooCjSOm, var1 >> 4, var2 >> 4, CZMogSKtzr.this.fuBooCjSOm.getMinY(), CZMogSKtzr.this.fuBooCjSOm.getMaxY());
            CZMogSKtzr.this.fEvmsovgkz.put(var3, var5);
         }

         return var5[(var2 & 15) << 4 | var1 & 15];
      }

      public BlockState at(int var1, int var2, int var3) {
         for (CESMOsnROB.NxhkViraWt var5 : this.mSoBhAmfpe(var1, var3)) {
            if (var2 >= var5.min() && var2 <= var5.max()) {
               return var5.state();
            }
         }

         return Blocks.AIR.defaultBlockState();
      }

      public int surface(Types var1, int var2, int var3) {
         boolean var4 = var1 == Types.WORLD_SURFACE_WG || var1 == Types.WORLD_SURFACE;
         List var5 = this.mSoBhAmfpe(var2, var3);

         for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
            CESMOsnROB.NxhkViraWt var7 = (CESMOsnROB.NxhkViraWt)var5.get(var6);
            if (!var7.state().isAir() && (var4 || var7.state().getFluidState().isEmpty())) {
               return var7.max() + 1;
            }
         }

         return CZMogSKtzr.this.fuBooCjSOm.getMinY();
      }
   }
}
