package mobius.sgvulkanite.p9defe60e;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import mobius.seedgen.p3e22e553.CmcpKDhWuF.NoMJdZqMJx;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class CEMTNVfhcq {
   private static final Logger fCVjtprwTs = LoggerFactory.getLogger("SGVulkanite");
   private static final Lookup fNHrddBKAi = MethodHandles.publicLookup();
   private static final long frUHMYVUrU = 30L;
   private static final boolean flRmLhwyAs = Boolean.getBoolean("sgvulkanite.tellusprefetch");
   private static final int ffffGxobNh = 8;
   private final ChunkGenerator generator;
   private final BiomeSource fYGsIdaLwu;
   private final double scale;
   private final boolean water;
   private final MethodHandle fQyKTsTYNt;
   private final MethodHandle cover;
   private final MethodHandle height;
   private final @Nullable MethodHandle snowTerrain;
   private final MethodHandle fZuqHYrHhH;
   private final MethodHandle fddOUSftuw;
   private final MethodHandle surface;
   private final MethodHandle top;
   private final MethodHandle filler;
   private final Object fDRjGLPkEW;
   private final @Nullable Object waterResolver;
   private final @Nullable MethodHandle resolveArea;
   private final @Nullable MethodHandle terrainSurface;
   private final @Nullable MethodHandle waterSurface;
   private final @Nullable MethodHandle hasWater;
   private final @Nullable MethodHandle ocean;
   @Nullable CzXCffAHeR relief;
   private static volatile boolean fXCCmPjwaD;
   private static final ExecutorService fQrYvLeFkk = Executors.newFixedThreadPool(48, var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite tellus rows");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });

   private CEMTNVfhcq(ChunkGenerator var1) throws ReflectiveOperationException {
      this.generator = var1;
      this.fYGsIdaLwu = var1.getBiomeSource();
      Class var2 = var1.getClass();
      Object var3 = var2.getMethod("settings").invoke(var1);
      this.scale = (Double)var3.getClass().getMethod("worldScale").invoke(var3);
      this.water = (Boolean)var3.getClass().getMethod("enableWater").invoke(var3);
      this.fQyKTsTYNt = fNHrddBKAi.findVirtual(
         var2,
         "prefetchForArea",
         MethodType.methodType(CompletableFuture.class, int.class, int.class, int.class, int.class, boolean.class, boolean.class, double.class)
      );
      this.cover = fNHrddBKAi.findVirtual(var2, "sampleCoverClass", MethodType.methodType(int.class, int.class, int.class, double.class));
      this.height = fNHrddBKAi.findVirtual(var2, "resolveLodTerrainSurface", MethodType.methodType(int.class, int.class, int.class, int.class, double.class));
      this.fZuqHYrHhH = fNHrddBKAi.findVirtual(var2, "repairLodTerrainSurfaceGrid", MethodType.methodType(void.class, int[].class, int[].class, int.class));
      this.fddOUSftuw = fNHrddBKAi.findVirtual(
         this.fYGsIdaLwu.getClass(),
         "getLodBiomeAtBlock",
         MethodType.methodType(Holder.class, int.class, int.class, int.class, int.class, boolean.class, boolean.class, double.class)
      );
      Class var4 = Class.forName("com.yucareux.tellus.world.data.osm.OsmQueryMode");
      this.fDRjGLPkEW = var4.getField("NON_BLOCKING").get(null);
      Class var5 = Class.forName("com.yucareux.tellus.worldgen.EarthChunkGenerator$LodSurface");
      this.surface = fNHrddBKAi.findVirtual(
         var2,
         "resolveUltraFastLodSurface",
         MethodType.methodType(
            var5, Holder.class, int.class, int.class, int.class, boolean.class, int.class, int.class, int.class, int.class, boolean.class, var4, boolean.class
         )
      );
      this.top = fNHrddBKAi.findVirtual(var5, "top", MethodType.methodType(BlockState.class));
      Object var6 = null;

      try {
         Method var7 = var2.getDeclaredMethod("isAntarcticSnowTerrain", int.class, int.class);
         var7.setAccessible(true);
         var6 = fNHrddBKAi.unreflect(var7);
      } catch (ReflectiveOperationException | RuntimeException var16) {
         var6 = null;
      }

      this.snowTerrain = (MethodHandle)var6;
      this.filler = fNHrddBKAi.findVirtual(var5, "filler", MethodType.methodType(BlockState.class));
      Object var18 = null;
      MethodHandle var8 = null;
      MethodHandle var9 = null;
      MethodHandle var10 = null;
      MethodHandle var11 = null;
      MethodHandle var12 = null;

      try {
         Class var13 = Class.forName("com.yucareux.tellus.worldgen.DhLodWaterResolver");
         var18 = var13.getConstructor(var2).newInstance(var1);
         Class var14 = Class.forName("com.yucareux.tellus.worldgen.DhLodWaterResolver$AreaResult");
         var8 = fNHrddBKAi.findVirtual(
            var13,
            "resolveArea",
            MethodType.methodType(var14, int.class, int.class, int.class, int.class, int[].class, int[].class, int[].class, int[].class, boolean.class)
         );
         var9 = fNHrddBKAi.findVirtual(var14, "terrainSurface", MethodType.methodType(int[].class));
         var10 = fNHrddBKAi.findVirtual(var14, "waterSurface", MethodType.methodType(int[].class));
         var11 = fNHrddBKAi.findVirtual(var14, "hasWater", MethodType.methodType(boolean[].class));
         var12 = fNHrddBKAi.findVirtual(var14, "ocean", MethodType.methodType(boolean[].class));
      } catch (ReflectiveOperationException | RuntimeException var15) {
         var18 = null;
         fCVjtprwTs.info("SGVulkanite: Tellus LOD water resolver not found, only the sea is drawn");
      }

      this.waterResolver = var18;
      this.resolveArea = var8;
      this.terrainSurface = var9;
      this.waterSurface = var10;
      this.hasWater = var11;
      this.ocean = var12;
   }

   static @Nullable CEMTNVfhcq of(ChunkGenerator var0) {
      try {
         return new CEMTNVfhcq(var0);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         fCVjtprwTs.info("SGVulkanite: Tellus LOD path not found, its columns are asked one by one", var2);
         return null;
      }
   }

   CEMTNVfhcq.@Nullable NzHSVLMYBt build(int var1, int var2, int var3, int var4) {
      double var5 = Math.max(this.scale, this.scale * var3);
      int var7 = var4 * var4;
      int[] var8 = new int[var4];
      int[] var9 = new int[var4];

      for (int var10 = 0; var10 < var4; var10++) {
         var8[var10] = var1 + var10 * var3 + (var3 >> 1);
         var9[var10] = var2 + var10 * var3 + (var3 >> 1);
      }

      long var39 = System.nanoTime();

      try {
         if (flRmLhwyAs) {
            CompletableFuture var12 = (CompletableFuture)this.fQyKTsTYNt
               .invoke(
                  (ChunkGenerator)this.generator,
                  (int)var1,
                  (int)var2,
                  (int)(var1 + var4 * var3 - 1),
                  (int)(var2 + var4 * var3 - 1),
                  (boolean)false,
                  (boolean)false,
                  (double)var5
               );

            try {
               var12.get(30L, TimeUnit.SECONDS);
            } catch (TimeoutException | ExecutionException var36) {
            }
         }

         long var40 = System.nanoTime();
         int[] var14 = new int[var7];
         int[] var15 = new int[var7];
         mxcoluPwDq(var4, var8x -> {
            for (int var9x = 0; var9x < var4; var9x++) {
               int var10x = var8x * var4 + var9x;
               var14[var10x] = (int)this.cover.invoke((ChunkGenerator)this.generator, (int)var8[var9x], (int)var9[var8x], (double)var5);
               var15[var10x] = (int)this.height.invoke((ChunkGenerator)this.generator, (int)var8[var9x], (int)var9[var8x], (int)var14[var10x], (double)var5);
            }
         });
         this.fZuqHYrHhH.invoke((ChunkGenerator)this.generator, (int[])var15, (int[])var14, (int)var4);
         long var16 = System.nanoTime();
         int[] var18 = var15;
         int[] var19 = new int[var7];
         boolean[] var20 = new boolean[var7];
         boolean[] var21 = new boolean[var7];
         Arrays.fill(var19, Integer.MIN_VALUE);
         if (this.water && this.waterResolver != null && var3 <= 8) {
            Object var41 = (Object)this.resolveArea
               .invoke(
                  (Object)this.waterResolver, (int)var1, (int)var2, (int)var4, (int)var3, (int[])var8, (int[])var9, (int[])var15, (int[])var14, (boolean)false
               );
            var18 = (int[])this.terrainSurface.invoke((Object)var41);
            int[] var43 = (int[])this.waterSurface.invoke((Object)var41);
            boolean[] var24 = (boolean[])this.hasWater.invoke((Object)var41);
            var21 = (boolean[])this.ocean.invoke((Object)var41);

            for (int var25 = 0; var25 < var7; var25++) {
               var20[var25] = var24[var25] && var43[var25] > var18[var25];
               var19[var25] = var20[var25] ? var43[var25] : Integer.MIN_VALUE;
            }
         } else if (this.water) {
            int var22 = this.generator.getSeaLevel() - 1;

            for (int var23 = 0; var23 < var7; var23++) {
               var20[var23] = var22 > var18[var23];
               var21[var23] = var20[var23];
               var19[var23] = var20[var23] ? var22 : Integer.MIN_VALUE;
            }
         }

         long var42 = System.nanoTime();
         AtomicLong var44 = new AtomicLong();
         Holder[] var45 = new Holder[var7];
         BlockState[] var26 = new BlockState[var7];
         BlockState[] var27 = new BlockState[var7];
         int[] var28 = var18;
         boolean[] var29 = var20;
         boolean[] var30 = var21;
         mxcoluPwDq(
            var4,
            var15x -> {
               for (int var16x = 0; var16x < var4; var16x++) {
                  int var17 = var15x * var4 + var16x;
                  long var18x = System.nanoTime();
                  if (this.relief != null) {
                     this.relief.seedRelief(var8[var16x], var9[var15x], var14[var17], var3);
                  }

                  var45[var17] = (Holder)this.fddOUSftuw
                     .invoke(
                        (BiomeSource)this.fYGsIdaLwu,
                        (int)var8[var16x],
                        (int)var9[var15x],
                        (int)var14[var17],
                        (int)var14[var17],
                        (boolean)var29[var17],
                        (boolean)var30[var17],
                        (double)var5
                     );
                  var44.addAndGet(System.nanoTime() - var18x);
                  boolean var20x = !var29[var17]
                     && this.snowTerrain != null
                     && (boolean)this.snowTerrain.invoke((ChunkGenerator)this.generator, (int)var14[var17], (int)var9[var15x]);
                  Object var21x = (Object)this.surface
                     .invoke(
                        (ChunkGenerator)this.generator,
                        (Holder)var45[var17],
                        (int)var8[var16x],
                        (int)var9[var15x],
                        (int)var28[var17],
                        (boolean)var29[var17],
                        (int)var14[var17],
                        (int)var14[var17],
                        (int)msvEXyaYjn(var28, var4, var16x, var15x, var3),
                        (int)msokuFHeeG(var28, var4, var16x, var15x, var3),
                        (boolean)var20x,
                        (Object)this.fDRjGLPkEW,
                        (boolean)false
                     );
                  var26[var17] = (BlockState)this.top.invoke((Object)var21x);
                  var27[var17] = (BlockState)this.filler.invoke((Object)var21x);
               }
            }
         );
         long var31 = var44.get();
         long var33 = System.nanoTime();
         AtomicLongArray var35 = CnGVsaJpEC.TELLUS_TIMES;
         var35.addAndGet(0, var40 - var39);
         var35.addAndGet(1, var16 - var40);
         var35.addAndGet(2, var42 - var16);
         var35.addAndGet(3, var31);
         var35.addAndGet(4, var33 - var42 - var31);
         return new CEMTNVfhcq.NzHSVLMYBt(var18, var19, var14, var45, var26, var27);
      } catch (InterruptedException | CancellationException var37) {
         Thread.currentThread().interrupt();
         return null;
      } catch (Throwable var38) {
         if (!fXCCmPjwaD) {
            fXCCmPjwaD = true;
            fCVjtprwTs.warn("SGVulkanite could not read a Tellus tile, its columns are asked one by one", var38);
         }

         return null;
      }
   }

   private static void mxcoluPwDq(int var0, CEMTNVfhcq.NAkXEAXQDB var1) throws Throwable {
      ArrayList var2 = new ArrayList(var0);

      for (int var3 = 0; var3 < var0; var3++) {
         int var4 = var3;
         var2.add(fQrYvLeFkk.submit(() -> {
            try {
               var1.run(var4);
               return null;
            } catch (Throwable var3x) {
               throw new CompletionException(var3x);
            }
         }));
      }

      try {
         for (Future var15 : var2) {
            var15.get();
         }
      } catch (ExecutionException var11) {
         throw var11.getCause() instanceof CompletionException var14 && var14.getCause() != null ? var14.getCause() : var11.getCause();
      } finally {
         for (Future var8 : var2) {
            var8.cancel(true);
         }
      }
   }

   private static int msvEXyaYjn(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = var0[var3 * var1 + var2];
      int var6 = var0[var3 * var1 + Math.min(var1 - 1, var2 + 1)];
      int var7 = var0[var3 * var1 + Math.max(0, var2 - 1)];
      int var8 = var0[Math.max(0, var3 - 1) * var1 + var2];
      int var9 = var0[Math.min(var1 - 1, var3 + 1) * var1 + var2];
      int var10 = Math.max(Math.max(Math.abs(var6 - var5), Math.abs(var7 - var5)), Math.max(Math.abs(var8 - var5), Math.abs(var9 - var5)));
      return var10 * 4 / Math.max(4, var4);
   }

   private static int msokuFHeeG(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = var0[var3 * var1 + var2];
      int var6 = (
            var0[var3 * var1 + Math.min(var1 - 1, var2 + 1)]
               + var0[var3 * var1 + Math.max(0, var2 - 1)]
               + var0[Math.max(0, var3 - 1) * var1 + var2]
               + var0[Math.min(var1 - 1, var3 + 1) * var1 + var2]
         )
         / 4;
      return (var6 - var5) * 4 / Math.max(4, var4);
   }

   private interface NAkXEAXQDB {
      void run(int var1) throws Throwable;
   }

   record NzHSVLMYBt(
      int[] ground,
      int[] water,
      int[] cover,
      Holder<Biome>[] biome,
      BlockState[] top,
      BlockState[] filler,
      @Nullable NoMJdZqMJx[] tree,
      int[] treeBase,
      boolean[] paved,
      CvlNxrUdEG.@Nullable NwydSaPwAT[] building
   ) {
      NzHSVLMYBt(int[] var1, int[] var2, int[] var3, Holder<Biome>[] var4, BlockState[] var5, BlockState[] var6) {
         this(
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            new NoMJdZqMJx[var1.length],
            new int[var1.length],
            new boolean[var1.length],
            new CvlNxrUdEG.NwydSaPwAT[var1.length]
         );
      }
   }
}
