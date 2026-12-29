package mobius.sgvulkanite.compat.terraforged;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CuqBXpKLyW;
import mobius.seedgen.p3e22e553.CJxzxtYSLq.NssXfgBuUD;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SpreadingSnowyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

final class TerraForgedGround implements NssXfgBuUD {
   private static volatile TerraForgedGround current;
   private static final int WINDOW = 40;
   private static final int UNERODED = Integer.getInteger("sgvulkanite.terraforgeduneroded", 2);
   private final ServerLevel level;
   private final Object cache;
   private final Method provideAtChunk;
   private final Method chunkReader;
   private final Method cellAt;
   private final Field cellHeight;
   private final Object levels;
   private final Method scale;
   private final Object erodeConfig;
   private final Method erodeColumn;
   private final Object rand;
   private final Object selector;
   private final Method selectorCompute;
   private final List<?> strata;
   private Method layerMaterial;
   private Method layerDepth;
   private final int seaLevel;
   private final ThreadLocal<TerraForgedGround.Column> columns;
   private final boolean snowSmooth;
   private final boolean snowErode;
   private final float snowSteepness;
   private final Field cellGradient;
   private final int worldHeight;

   private TerraForgedGround(ServerLevel var1, String var2) throws ReflectiveOperationException {
      this.level = var1;
      ClassLoader var3 = TerraForgedGround.class.getClassLoader();
      RandomState var4 = var1.getChunkSource().randomState();
      Object var5 = method(var4.getClass(), "generatorContext", 0).invoke(var4);
      if (var5 == null) {
         throw new IllegalStateException("no generator context");
      }

      this.cache = field(var5, "cache");
      this.provideAtChunk = method(this.cache.getClass(), "provideAtChunk", 2);

      Class var6;
      try {
         var6 = Class.forName(var2 + "world.worldgen.densityfunction.tile.Tile", false, this.cache.getClass().getClassLoader());
      } catch (ClassNotFoundException var34) {
         var6 = Class.forName(var2 + "world.worldgen.tile.Tile", false, this.cache.getClass().getClassLoader());
      }

      this.chunkReader = method(var6, "getChunkReader", 2);
      this.cellAt = method(this.chunkReader.getReturnType(), "getCell", 2);
      Class var7 = this.cellAt.getReturnType();
      this.cellHeight = var7.getField("height");

      Object var8;
      try {
         var8 = method(field(var5, "generator").getClass(), "getHeightmap", 0).invoke(field(var5, "generator"));
      } catch (NoSuchMethodException var33) {
         var8 = ((ThreadLocal)field(var5, "localHeightmap")).get();
      }

      this.levels = method(var8.getClass(), "levels", 0).invoke(var8);
      this.scale = this.levels.getClass().getMethod("scale", float.class);
      Object var9 = method(var8.getClass(), "climate", 0).invoke(var8);
      int var10 = (Integer)method(var9.getClass(), "randomSeed", 0).invoke(var9);
      Class var11 = Class.forName(var2 + "world.worldgen.noise.module.Noises", false, var7.getClassLoader());
      this.rand = var11.getMethod("white", int.class, int.class).invoke(null, var10, 1);
      Field var12 = null;

      try {
         var12 = var7.getField("gradient");
      } catch (NoSuchFieldException var32) {
      }

      this.cellGradient = var12;
      int var13 = 256;

      try {
         var13 = ((Number)field(this.levels, "worldHeight")).intValue();
      } catch (NoSuchFieldException var31) {
      }

      this.worldHeight = var13;
      NoiseBasedChunkGenerator var14 = (NoiseBasedChunkGenerator)var1.getChunkSource().getGenerator();
      this.seaLevel = var14.getSeaLevel();
      Object var15 = null;
      Method var16 = null;
      boolean var17 = false;
      boolean var18 = false;
      float var19 = Float.MAX_VALUE;

      for (PlacedFeature var21 : var1.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE)) {
         Object var22 = var21.feature().value();
         String var23 = var22.getClass().getName();
         if (var23.startsWith(var2)) {
            if (var16 == null && var23.endsWith(".ErodeFeature")) {
               var15 = method(var22.getClass(), "config", 0).invoke(var22);
               var16 = method(var22.getClass(), "erodeColumn", 8);
            } else if (!var17 && var23.endsWith(".ErodeSnowFeature")) {
               var17 = (Boolean)method(var22.getClass(), "smooth", 0).invoke(var22);
               var18 = (Boolean)method(var22.getClass(), "erode", 0).invoke(var22);
               var19 = (Float)method(var22.getClass(), "steepness", 0).invoke(var22);
            }
         }
      }

      this.snowSmooth = var17 && var12 != null;
      this.snowErode = var18;
      this.snowSteepness = var19;
      this.erodeConfig = var15;
      this.erodeColumn = var16;
      Object var35 = find(((NoiseGeneratorSettings)var14.generatorSettings().value()).materialRule().value(), new IdentityHashMap<>(), 0);
      Object var36 = null;
      Method var37 = null;
      List var38 = null;
      if (var35 != null && hasMethod(var35.getClass(), "generateStrata")) {
         Object var24 = ((Holder)method(var35.getClass(), "selector", 0).invoke(var35)).value();
         var36 = method(var4.getClass(), "seed", 1).invoke(var4, var24);
         var37 = var36.getClass().getMethod("compute", float.class, float.class, int.class);
         var37.setAccessible(true);
         Object var25 = var4.getClass().getMethod("surfaceSystem").invoke(var4);
         Method var26 = null;

         for (Class var30 : var25.getClass().getInterfaces()) {
            if (var30.getName().endsWith(".RTFSurfaceSystem")) {
               var26 = var30.getMethod("getOrCreateStrata", Identifier.class, Function.class);
            }
         }

         Method var40 = method(var35.getClass(), "generateStrata", 1);
         Object var41 = var35;
         Function var42 = var2x -> {
            try {
               return var40.invoke(var41, var2x);
            } catch (ReflectiveOperationException var4x) {
               throw new IllegalStateException(var4x);
            }
         };
         var38 = (List)var26.invoke(var25, method(var35.getClass(), "name", 0).invoke(var35), var42);
      }

      this.selector = var36;
      this.selectorCompute = var37;
      this.strata = var38;
      PalettedContainerFactory var39 = PalettedContainerFactory.create(var1.registryAccess());
      this.columns = ThreadLocal.withInitial(() -> new TerraForgedGround.Column(var1, var39));
      SGVulkanite.LOGGER
         .info(
            "SGVK D0108 {} {} {}", new Object[]{var16 != null ? "on" : "off", var38 != null ? var38.size() + " sets" : "none", this.snowSmooth ? "on" : "off"}
         );
   }

   static void worldReady(ServerLevel var0, String var1) {
      TerraForgedGround var2 = current;
      if (var2 != null) {
         CJxzxtYSLq.fXiAPrrmGN.remove(var2);
         current = null;
      }

      if (var1 != null && !Boolean.getBoolean("sgvulkanite.terraforgedground.off")) {
         try {
            TerraForgedGround var3 = new TerraForgedGround(var0, var1);
            if (var3.erodeColumn != null || var3.strata != null || var3.snowSmooth) {
               current = var3;
               CJxzxtYSLq.fXiAPrrmGN.add(var3);
            }
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var4) {
            SGVulkanite.LOGGER.warn("SGVK D0109 {}", var4.toString());
         }
      }
   }

   public boolean finish(int var1, int var2, int var3, int var4, int var5, boolean var6, Holder<Biome> var7, CuqBXpKLyW var8, BlockState var9, int var10) {
      TerraForgedGround.Column var11 = this.columns.get();

      try {
         var11.read(var8, var3, var4, var9);
         int var12 = var3 + var4;
         if (this.strata != null && var5 != Integer.MAX_VALUE) {
            this.strata(var11, var1, var2, var12, var3 - var5);
         }

         if (this.snowSmooth && var6 && var12 >= this.seaLevel - 1) {
            this.snow(var11, var1, var2, var12, var7);
         }

         if (this.erodeColumn != null && var6 && var12 >= this.seaLevel - 1 && !var7.is(Biomes.BADLANDS) && !var7.is(Biomes.WOODED_BADLANDS)) {
            Object var13 = this.cell(var11, var1, var2);
            if (var12 <= (Integer)this.scale.invoke(this.levels, this.cellHeight.getFloat(var13)) + UNERODED) {
               this.erodeColumn
                  .invoke(
                     null,
                     this.erodeConfig,
                     this.rand,
                     this.level.getChunkSource().getGenerator(),
                     var11,
                     var13,
                     new MutableBlockPos(var1, var12, var2),
                     var12,
                     var7
                  );
            }
         }

         return var11.write(var8);
      } catch (ReflectiveOperationException | RuntimeException var14) {
         if (!var11.warned) {
            var11.warned = true;
            SGVulkanite.LOGGER.warn("SGVK D0110 {} {} {}", new Object[]{var1, var2, var14.toString()});
         }

         return false;
      }
   }

   private Object cell(TerraForgedGround.Column var1, int var2, int var3) throws ReflectiveOperationException {
      int var4 = var2 >> 4;
      int var5 = var3 >> 4;
      Object var6 = var1.reader;
      if (var6 == null || var1.readerX != var4 || var1.readerZ != var5 || var1.readerOf != this) {
         var6 = this.chunkReader.invoke(this.provideAtChunk.invoke(this.cache, var4, var5), var4, var5);
         var1.reader = var6;
         var1.readerX = var4;
         var1.readerZ = var5;
         var1.readerOf = this;
      }

      return this.cellAt.invoke(var6, var2 & 15, var3 & 15);
   }

   private void snow(TerraForgedGround.Column var1, int var2, int var3, int var4, Holder<Biome> var5) throws ReflectiveOperationException {
      int var6 = var4 - var1.minY;
      if (var6 >= var1.low && var6 <= var1.high) {
         BlockState var7 = var1.states[var6 - var1.low];
         if (!var7.isAir() && !var7.is(Blocks.ICE) && !var7.is(Blocks.PACKED_ICE) && !var7.is(Blocks.BLUE_ICE) && !var7.is(Blocks.BARRIER) && var7.isSolid()) {
            Biome var8 = (Biome)var5.value();
            BlockPos var9 = new BlockPos(var2, var4 + 1, var3);
            if (var8.hasPrecipitation() && var8.coldEnoughToSnow(var9, this.seaLevel)) {
               Object var10 = this.cell(var1, var2, var3);
               float var11 = this.cellHeight.getFloat(var10);
               int var12 = (Integer)this.scale.invoke(this.levels, var11);
               if (var4 >= var12 && var4 <= var12 + UNERODED) {
                  if (!this.snowErode || !(this.cellGradient.getFloat(var10) * 0.55F > this.snowSteepness)) {
                     float var13 = var11 * this.worldHeight;
                     float var14 = var13 - (int)var13;
                     int var15 = Math.round(var14 * 8.0F);
                     if (var15 >= 1) {
                        var1.states[var6 - var1.low] = var15 > 1 && var7.getBlock() instanceof SpreadingSnowyBlock
                           ? Blocks.DIRT.defaultBlockState()
                           : Blocks.SNOW_BLOCK.defaultBlockState();
                     }
                  }
               }
            }
         }
      }
   }

   private void strata(TerraForgedGround.Column var1, int var2, int var3, int var4, int var5) throws ReflectiveOperationException {
      int var6 = this.strata.size();
      if (var6 != 0 && var5 >= var1.low) {
         float var7 = (Float)this.selectorCompute.invoke(this.selector, (float)var2, (float)var3, 0);
         List var8 = (List)this.strata.get(Math.max(0, Math.min(var6 - 1, (int)(var7 * var6))));
         int var9 = var8.size();
         if (var9 != 0) {
            if (this.layerMaterial == null) {
               this.layerMaterial = method(var8.get(0).getClass(), "material", 0);
               this.layerDepth = var8.get(0).getClass().getMethod("computeDepth", float.class, float.class);
               this.layerDepth.setAccessible(true);
            }

            float[] var10 = var1.depths(var9);
            float var11 = 0.0F;

            for (int var12 = 0; var12 < var9; var12++) {
               var10[var12] = (Float)this.layerDepth.invoke(var8.get(var12), (float)var2, (float)var3);
               var11 += var10[var12];
            }

            int var17 = var4;

            for (int var13 = 0; var13 < var9; var13++) {
               var10[var13] = var17 -= Math.round(var10[var13] / var11 * var4);
            }

            for (int var18 = Math.min(var5, var1.high); var18 >= var1.low; var18--) {
               if (var1.states[var18 - var1.low] == var1.stone) {
                  int var14 = var18 + var1.minY;
                  Object var15 = var8.get(var9 - 1);

                  for (int var16 = 0; var16 < var9; var16++) {
                     if (var14 > var10[var16]) {
                        var15 = var8.get(var16);
                        break;
                     }
                  }

                  var1.states[var18 - var1.low] = (BlockState)this.layerMaterial.invoke(var15);
               }
            }
         }
      }
   }

   private static Object find(Object var0, Map<Object, Boolean> var1, int var2) {
      if (var0 != null && var2 <= 48 && var1.size() <= 20000 && var1.put(var0, Boolean.TRUE) == null) {
         String var3 = var0.getClass().getName();
         if (var3.endsWith(".StrataRule")) {
            return var0;
         } else if (var0 instanceof Holder var13) {
            return var13.isBound() ? find(var13.value(), var1, var2 + 1) : null;
         } else if (var0 instanceof Iterable) {
            for (Object var17 : (Iterable)var0) {
               Object var19 = find(var17, var1, var2 + 1);
               if (var19 != null) {
                  return var19;
               }
            }

            return null;
         } else if (var0 instanceof Object[] var11) {
            for (Object var20 : var11) {
               Object var21 = find(var20, var1, var2 + 1);
               if (var21 != null) {
                  return var21;
               }
            }

            return null;
         } else if (!var3.startsWith("java.") && !(var0 instanceof BlockState) && !(var0 instanceof Block)) {
            for (Class var4 = var0.getClass(); var4 != null && var4 != Object.class; var4 = var4.getSuperclass()) {
               for (Field var8 : var4.getDeclaredFields()) {
                  if (!Modifier.isStatic(var8.getModifiers()) && !var8.getType().isPrimitive()) {
                     try {
                        var8.setAccessible(true);
                        Object var9 = find(var8.get(var0), var1, var2 + 1);
                        if (var9 != null) {
                           return var9;
                        }
                     } catch (ReflectiveOperationException | RuntimeException var10) {
                     }
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean hasMethod(Class<?> var0, String var1) {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         for (Method var6 : var2.getDeclaredMethods()) {
            if (var6.getName().equals(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private static Object field(Object var0, String var1) throws ReflectiveOperationException {
      for (Class var2 = var0.getClass(); var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3.get(var0);
         } catch (NoSuchFieldException var4) {
         }
      }

      throw new NoSuchFieldException(var1);
   }

   private static Method method(Class<?> var0, String var1, int var2) throws NoSuchMethodException {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         for (Method var7 : var3.getDeclaredMethods()) {
            if (var7.getName().equals(var1) && var7.getParameterCount() == var2) {
               var7.setAccessible(true);
               return var7;
            }
         }

         for (Class var15 : var3.getInterfaces()) {
            for (Method var11 : var15.getMethods()) {
               if (var11.getName().equals(var1) && var11.getParameterCount() == var2) {
                  return var11;
               }
            }
         }
      }

      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static final class Column extends ProtoChunk {
      BlockState[] states = new BlockState[41];
      final BlockState[] before = new BlockState[41];
      int low;
      int high;
      int minY;
      BlockState stone;
      float[] depths = new float[16];
      Object reader;
      int readerX;
      int readerZ;
      Object readerOf;
      boolean warned;

      Column(ServerLevel var1, PalettedContainerFactory var2) {
         super(ChunkPos.ZERO, UpgradeData.EMPTY, var1, var2, null);
      }

      float[] depths(int var1) {
         if (this.depths.length < var1) {
            this.depths = new float[var1];
         }

         return this.depths;
      }

      void read(CuqBXpKLyW var1, int var2, int var3, BlockState var4) {
         this.minY = var3;
         this.stone = var4;
         this.high = var2;
         this.low = Math.max(0, var2 - 40);
         Arrays.fill(this.states, Blocks.AIR.defaultBlockState());

         for (int var5 = 0; var5 < var1.count(); var5++) {
            for (int var6 = Math.max(this.low, var1.mUNhvbOtii(var5)); var6 < Math.min(this.high + 1, var1.top(var5)); var6++) {
               this.states[var6 - this.low] = var1.state(var5);
            }
         }

         System.arraycopy(this.states, 0, this.before, 0, this.states.length);
      }

      boolean write(CuqBXpKLyW var1) {
         boolean var2 = false;
         int var3 = this.low;

         while (var3 <= this.high) {
            BlockState var4 = this.states[var3 - this.low];
            if (var4 == this.before[var3 - this.low]) {
               var3++;
            } else {
               int var5 = var3 + 1;

               while (var5 <= this.high && this.states[var5 - this.low] == var4 && this.before[var5 - this.low] != var4) {
                  var5++;
               }

               int var6 = spanAt(var1, var3);
               if (var6 >= 0) {
                  int var7 = var1.mQGtGiwAim(var6);
                  var1.myhRWmbBTf(var3, var5, var4, var1.mdFvDEYVkA(var6), var7 >> 4, var7 & 15);
                  var2 = true;
               }

               var3 = var5;
            }
         }

         return var2;
      }

      private static int spanAt(CuqBXpKLyW var0, int var1) {
         for (int var2 = 0; var2 < var0.count(); var2++) {
            if (var1 >= var0.mUNhvbOtii(var2) && var1 < var0.top(var2)) {
               return var2;
            }
         }

         return -1;
      }

      public BlockState getBlockState(BlockPos var1) {
         int var2 = var1.getY() - this.minY;
         if (var2 < this.low) {
            return this.stone;
         } else {
            return var2 > this.high ? Blocks.AIR.defaultBlockState() : this.states[var2 - this.low];
         }
      }

      public BlockState setBlockState(BlockPos var1, BlockState var2, int var3) {
         int var4 = var1.getY() - this.minY;
         if (var4 >= this.low && var4 <= this.high) {
            BlockState var5 = this.states[var4 - this.low];
            this.states[var4 - this.low] = var2;
            return var5;
         } else {
            return var4 < this.low ? this.stone : Blocks.AIR.defaultBlockState();
         }
      }
   }
}
