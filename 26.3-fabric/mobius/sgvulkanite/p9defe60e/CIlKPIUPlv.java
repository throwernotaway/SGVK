package mobius.sgvulkanite.p9defe60e;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CIlKPIUPlv {
   private static final Logger fCNJxDUakC = LoggerFactory.getLogger("SGVulkanite");
   private static final String fqbechBFvP = "dev.terraalpina.minecraft.AlpinaChunkGenerator";
   private static final Map<ChunkGenerator, Optional<CIlKPIUPlv>> fsRmfqWFsH = Collections.synchronizedMap(new WeakHashMap<>());
   private final Object mountains;
   private final Method sampleGrid;
   private final Object world;
   private final Object climate;
   private final Method snowLine;
   private final Method moisture;
   private final Method elevationBand;
   private final long seed;
   private final Method noise;
   private final Method forestCover;
   private final @Nullable Method openField;
   private final @Nullable Holder<Biome> snowfield;
   private final @Nullable Holder<Biome> windswept;
   private final @Nullable Holder<Biome> flowers;
   private final @Nullable Holder<Biome> scree;
   private final boolean windingKarst;
   private final Holder<Biome> taiga;
   private final Holder<Biome> summit;
   private final Holder<Biome> grove;
   private final Holder<Biome> rock;
   private final Holder<Biome> meadow;
   private final Holder<Biome> forest;
   private final Holder<Biome> plains;
   private final ChunkGenerator generator;
   private final @Nullable Method decorate;
   private volatile @Nullable StructureManager noStructures;
   private final Object hydrology;
   private final Method carveLakes;
   private final @Nullable Object lakeBands;
   private final @Nullable Method byDepth;
   private final Holder<Biome> lake;
   private final Method hash;
   private final Method unit;
   private final Method smooth;
   private final Method fcqBgaBqkc;
   private final @Nullable Method composedTree;
   private final boolean fYrGqhyMcK;
   private final boolean highlands;
   private final boolean layered;
   private final Object fvnTEZperD;
   private final Method regionAt;
   private final Method rockTop;
   private final Method waterAt;
   private final Method skin;
   private final Method strataAt;
   private final Method bedrockDepth;
   private final Method ground;
   public static final List<String> TREE_KINDS = List.of(
      "alpine_spruce",
      "ridge_pine",
      "valley_birch",
      "branched_spruce",
      "open_pine",
      "dense_spruce",
      "crowned_pine",
      "bent_birch",
      "meadow_oak",
      "valley_aspen",
      "autumn_maple",
      "young_spruce",
      "tower_spruce",
      "autumn_larch",
      "golden_larch",
      "golden_poplar"
   );
   private static final int fwFEWSIBiT = 1024;
   private static final int fhaNnvMydG = 16;
   private static final int fSEDjazLxt = 7919;

   private CIlKPIUPlv(ChunkGenerator var1) throws ReflectiveOperationException {
      Object var2 = mOIqfFBOpL(var1.getClass(), "biomes").get(var1);
      Method var3 = var2.getClass().getDeclaredMethod("world");
      var3.setAccessible(true);
      this.world = var3.invoke(var2);
      Object var4 = mYJJeYOAnG(this.world, "terrain");
      this.climate = mYJJeYOAnG(this.world, "climate");
      long var5 = (Long)mYJJeYOAnG(this.world, "seed");
      this.seed = var5;
      Object var7 = mOIqfFBOpL(var4.getClass(), "config").get(var4);
      Object var8 = var4.getClass().getConstructor(long.class, var7.getClass()).newInstance(var5, var7);
      this.mountains = mOIqfFBOpL(var8.getClass(), "mountains").get(var8);
      this.sampleGrid = muxUUvjYXq(this.mountains.getClass(), "sampleGrid", int.class, int.class, int.class, int.class, float[].class);
      this.snowLine = muxUUvjYXq(this.climate.getClass(), "snowLine", int.class, int.class);
      this.moisture = muxUUvjYXq(this.climate.getClass(), "moisture", int.class, int.class);
      this.elevationBand = muxUUvjYXq(this.climate.getClass(), "elevationBand", int.class);
      Class var9 = var2.getClass();
      this.summit = (Holder<Biome>)mOIqfFBOpL(var9, "summit").get(var2);
      this.grove = (Holder<Biome>)mOIqfFBOpL(var9, "grove").get(var2);
      this.rock = (Holder<Biome>)mOIqfFBOpL(var9, "rock").get(var2);
      this.meadow = (Holder<Biome>)mOIqfFBOpL(var9, "meadow").get(var2);
      this.forest = (Holder<Biome>)mOIqfFBOpL(var9, "forest").get(var2);
      this.plains = (Holder<Biome>)mOIqfFBOpL(var9, "plains").get(var2);
      this.taiga = (Holder<Biome>)mOIqfFBOpL(var9, "taiga").get(var2);
      this.noise = muxUUvjYXq(
         Class.forName("dev.terraalpina.terrain.TerrainNoise", false, var9.getClassLoader()), "sample", long.class, double.class, double.class, double.class
      );
      this.forestCover = muxUUvjYXq(this.climate.getClass(), "forestCover", int.class, int.class, int.class);
      boolean var10 = (Boolean)muxUUvjYXq(var9, "regionalBiomes").invoke(var2);
      Optional var11 = (Optional)mOIqfFBOpL(var9, "regions").get(var2);
      Object var12 = var10 && var11.isPresent() ? mYJJeYOAnG(var11.get(), "surface") : null;
      this.snowfield = var12 == null ? null : (Holder)mYJJeYOAnG(var12, "snowfield");
      this.windswept = var12 == null ? null : (Holder)mYJJeYOAnG(var12, "windswept");
      this.flowers = var12 == null ? null : (Holder)mYJJeYOAnG(var12, "flowers");
      Optional var13 = var12 == null ? Optional.empty() : (Optional)mYJJeYOAnG(var12, "variety");
      this.scree = var13.isPresent() ? (Holder)mYJJeYOAnG(var13.get(), "scree") : null;
      this.windingKarst = (Boolean)muxUUvjYXq(var9, "windingKarst").invoke(var2);
      this.openField = var12 == null ? null : muxUUvjYXq(var9, "openField", long.class, int.class, int.class);
      this.generator = var1;
      ClassLoader var14 = var9.getClassLoader();
      Class var15 = Class.forName("dev.terraalpina.minecraft.AlpinaVegetation", false, var14);
      boolean var16 = (Boolean)muxUUvjYXq(var9, "alpineRevision").invoke(var2);
      this.decorate = var16 ? mKsVMJPmRf(var15, "decorate", 5) : null;
      this.hydrology = mOIqfFBOpL(var8.getClass(), "hydrology").get(var8);
      mxZWVFGRsa(this.hydrology);
      this.carveLakes = muxUUvjYXq(this.hydrology.getClass(), "carveLakes", int.class, int.class, int.class, int.class, float[].class, short[].class);
      Optional var17 = (Optional)mOIqfFBOpL(var9, "lakeBands").get(var2);
      boolean var18 = (Boolean)muxUUvjYXq(var9, "usesLakeBands").invoke(var2);
      this.lakeBands = var18 && var17.isPresent() ? var17.get() : null;
      this.byDepth = this.lakeBands == null ? null : muxUUvjYXq(this.lakeBands.getClass(), "byDepth", double.class);
      this.lake = (Holder<Biome>)mOIqfFBOpL(var9, "lake").get(var2);
      Class var19 = Class.forName("dev.terraalpina.terrain.TerrainNoise", false, var14);
      this.hash = muxUUvjYXq(var19, "hash", long.class, long.class, long.class);
      this.unit = muxUUvjYXq(var19, "unit", long.class);
      this.smooth = muxUUvjYXq(var19, "smooth", double.class, double.class, double.class);
      this.fcqBgaBqkc = muxUUvjYXq(var9, "openField", long.class, int.class, int.class);
      this.fYrGqhyMcK = (Boolean)muxUUvjYXq(this.climate.getClass(), "broadMassifs").invoke(this.climate);
      this.highlands = (Boolean)muxUUvjYXq(this.climate.getClass(), "highlands").invoke(this.climate);
      this.layered = (Boolean)muxUUvjYXq(this.climate.getClass(), "layered").invoke(this.climate);
      this.composedTree = this.layered ? mKsVMJPmRf(var15, "composedTree", 9) : null;
      this.fvnTEZperD = var4;
      this.regionAt = muxUUvjYXq(var4.getClass(), "regionAt", int.class, int.class);
      Class var20 = this.regionAt.getReturnType();
      Class var21 = Class.forName("dev.terraalpina.minecraft.SurfaceGenerator", false, var14);
      this.rockTop = muxUUvjYXq(var21, "rockTop", var20, int.class, int.class);
      this.waterAt = muxUUvjYXq(var20, "waterAt", int.class, int.class);
      this.skin = mKsVMJPmRf(var21, "skin", 7);
      this.strataAt = mKsVMJPmRf(var21, "strataAt", 7);
      this.bedrockDepth = muxUUvjYXq(var21, "bedrockDepth", long.class, int.class, int.class);
      this.ground = mKsVMJPmRf(var21, "ground", 6);
   }

   public CIlKPIUPlv.NsSsMvmxzg column(int var1, int var2, int var3) {
      try {
         Object var4 = this.regionAt.invoke(this.fvnTEZperD, var1, var2);
         int var5 = (Integer)this.rockTop.invoke(null, var4, var1, var2);
         int var6 = (Integer)this.waterAt.invoke(var4, var1, var2);
         BlockState var7 = (BlockState)this.skin.invoke(null, var4, this.climate, this.seed, var1, var2, var5, var6);
         int var8 = (Integer)this.strataAt.invoke(null, var4, this.climate, this.seed, var1, var2, var5, var7);
         int var9 = (Integer)this.bedrockDepth.invoke(null, this.seed, var1, var2);
         return new CIlKPIUPlv.NsSsMvmxzg(var5, var6, var7, var8, var9, Math.max(-64, var3));
      } catch (ReflectiveOperationException var10) {
         throw mClgEckesz(var10);
      }
   }

   private static void mxZWVFGRsa(Object var0) {
      try {
         muLwjhobrC(var0, "basins", 1024);
         Object var1 = mOIqfFBOpL(var0.getClass(), "expanded").get(var0);
         if (var1 != null) {
            muLwjhobrC(var1, "megaLakes", 64);
            muLwjhobrC(var1, "majorLakes", 256);
            muLwjhobrC(var1, "riftLakes", 1024);
         }
      } catch (ReflectiveOperationException | RuntimeException var2) {
         fCNJxDUakC.info("SGVK D0174 {}", var2.toString());
      }
   }

   private static void muLwjhobrC(Object var0, String var1, int var2) throws ReflectiveOperationException {
      Field var3 = mOIqfFBOpL(var0.getClass(), var1);
      Object var4 = var3.get(var0);
      Object var5 = mOIqfFBOpL(var4.getClass(), "builder").get(var4);
      Constructor var6 = var4.getClass().getDeclaredConstructor(int.class, var5.getClass().getInterfaces()[0]);
      var6.setAccessible(true);
      var3.set(var0, var6.newInstance(var2, var5));
   }

   private static Method mKsVMJPmRf(Class<?> var0, String var1, int var2) throws NoSuchMethodException {
      for (Method var6 : var0.getDeclaredMethods()) {
         if (var6.getName().equals(var1) && var6.getParameterCount() == var2) {
            var6.setAccessible(true);
            return var6;
         }
      }

      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static RuntimeException mClgEckesz(ReflectiveOperationException var0) {
      return var0 instanceof InvocationTargetException var1 && var1.getCause() instanceof RuntimeException var2 ? var2 : new IllegalStateException(var0);
   }

   public boolean decorates() {
      return this.decorate != null;
   }

   public void decorate(WorldGenLevel var1, ServerLevel var2, int var3, int var4) {
      if (this.decorate != null) {
         StructureManager var5 = this.noStructures;
         if (var5 == null) {
            var5 = new StructureManager(var2, new WorldOptions(this.seed, false, false), null);
            this.noStructures = var5;
         }

         try {
            this.decorate.invoke(null, var1, new ChunkPos(var3, var4), var5, this.generator, this.world);
         } catch (ReflectiveOperationException var7) {
            throw mClgEckesz(var7);
         }
      }
   }

   public short[] lakes(int var1, int var2, int var3, float[] var4) {
      short[] var5 = new short[1024];
      int var6 = var3 >> 1;

      try {
         this.carveLakes.invoke(this.hydrology, var1 + var6, var2 + var6, var3, 32, var4, var5);
         return var5;
      } catch (ReflectiveOperationException var8) {
         throw mClgEckesz(var8);
      }
   }

   public Holder<Biome> lakeBiome(double var1) {
      if (this.byDepth == null) {
         return this.lake;
      }

      try {
         return (Holder<Biome>)this.byDepth.invoke(this.lakeBands, var1);
      } catch (ReflectiveOperationException var4) {
         throw mClgEckesz(var4);
      }
   }

   public int treeCell() {
      return this.fYrGqhyMcK ? 6 : 11;
   }

   public boolean treeSoil(BlockState var1) {
      return var1.is(Blocks.GRASS_BLOCK) || this.fYrGqhyMcK && (var1.is(Blocks.PODZOL) || var1.is(Blocks.MOSS_BLOCK));
   }

   public double treeChance(int var1, int var2, int var3, double var4) {
      if ((long)var1 * var1 + (long)var2 * var2 >= 6400L && !(var4 > (this.fYrGqhyMcK ? 0.84 : 0.72))) {
         try {
            double var6 = (Double)this.forestCover.invoke(this.climate, var1, var2, var3);
            double var8 = this.fYrGqhyMcK ? 0.96 * this.smooth(-0.02, 0.3, var6) : 0.04 + 0.95 * this.smooth(-0.23, 0.25, var6);
            if (this.fYrGqhyMcK && (Integer)this.elevationBand.invoke(this.climate, var3) < 146 && var4 < 0.54) {
               double var10 = (Double)this.fcqBgaBqkc.invoke(null, this.seed, var1, var2);
               var8 = var10 > 0.25 ? 0.0 : (var10 > 0.1 ? var8 * (1.0 - this.smooth(0.1, 0.25, var10)) : var8);
            }

            double var13 = this.mRGtDBWKEs(var1, var2);
            return var8 * (1.0 - this.smooth(var13 - 24.0, var13 + 6.0, var3));
         } catch (ReflectiveOperationException var12) {
            throw mClgEckesz(var12);
         }
      } else {
         return 0.0;
      }
   }

   private double mRGtDBWKEs(int var1, int var2) throws ReflectiveOperationException {
      return (Double)this.snowLine.invoke(this.climate, var1, var2) - (this.fYrGqhyMcK ? 28 : (this.highlands ? 64 : 31));
   }

   private double smooth(double var1, double var3, double var5) throws ReflectiveOperationException {
      return (Double)this.smooth.invoke(null, var1, var3, var5);
   }

   public double roll(long var1, int var3, int var4) {
      try {
         return (Double)this.unit.invoke(null, (Long)this.hash.invoke(null, this.seed + var1, (long)var3, (long)var4));
      } catch (ReflectiveOperationException var6) {
         throw mClgEckesz(var6);
      }
   }

   public int[] treeSpot(int var1, int var2) {
      try {
         long var3 = (Long)this.hash.invoke(null, this.seed + 1643L, (long)var1, (long)var2);
         int var5 = this.treeCell();
         int var6 = this.fYrGqhyMcK ? 3 : 5;
         int var7 = this.fYrGqhyMcK ? 1 : 3;
         return new int[]{var1 * var5 + var7 + (int)Long.remainderUnsigned(var3, var6), var2 * var5 + var7 + (int)Long.remainderUnsigned(var3 >>> 16, var6)};
      } catch (ReflectiveOperationException var8) {
         throw mClgEckesz(var8);
      }
   }

   public double spotRoll(int var1, int var2) {
      try {
         long var3 = (Long)this.hash.invoke(null, this.seed + 1643L, (long)var1, (long)var2);
         return (Double)this.unit.invoke(null, (Long)this.hash.invoke(null, var3, 1L, 0L));
      } catch (ReflectiveOperationException var5) {
         throw mClgEckesz(var5);
      }
   }

   public String treeKind(Holder<Biome> var1, int var2, int var3, int var4, double var5, double var7) {
      try {
         double var9 = this.mRGtDBWKEs(var2, var4);
         if (this.composedTree != null) {
            double var11 = (Double)this.forestCover.invoke(this.climate, var2, var4, var3);
            Object var13 = this.composedTree.invoke(null, this.world, var1, var2, var3, var4, var5, var7, var9, var11);
            return ((ResourceKey)var13).identifier().getPath();
         } else if (this.highlands) {
            return var3 < 151 && var5 < 0.12
               ? "valley_birch"
               : (!(var3 >= var9 - 33.0) && (!(var7 > 0.46) || !(var5 < 0.32)) ? (var5 < 0.52 ? "open_pine" : "branched_spruce") : "young_spruce");
         } else {
            return var3 < 111 && var5 < 0.22 ? "valley_birch" : (var5 < 0.56 ? "ridge_pine" : "alpine_spruce");
         }
      } catch (ReflectiveOperationException var14) {
         throw mClgEckesz(var14);
      }
   }

   public void growTree(WorldGenLevel var1, String var2, long var3) {
      Feature var5 = (Feature)var1.registryAccess().lookupOrThrow(Registries.FEATURE).getValue(Identifier.fromNamespaceAndPath("terra_alpina", var2));
      if (var5 != null) {
         var5.place(var1, this.generator, RandomSource.create(var3), BlockPos.ZERO);
      }
   }

   public static @Nullable CIlKPIUPlv of(ChunkGenerator var0) {
      return !var0.getClass().getName().equals("dev.terraalpina.minecraft.AlpinaChunkGenerator") ? null : fsRmfqWFsH.computeIfAbsent(var0, var0x -> {
         try {
            return Optional.of(new CIlKPIUPlv(var0x));
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var2) {
            fCNJxDUakC.warn("SGVulkanite could not read the Terra Alpina terrain ({}), it is drawn like any other generator", var2.toString());
            return Optional.empty();
         }
      }).orElse(null);
   }

   public float[] heights(int var1, int var2, int var3) {
      float[] var4 = new float[1024];
      int var5 = var3 >> 1;

      try {
         if (var3 <= 1024) {
            this.sampleGrid.invoke(this.mountains, var1 + var5, var2 + var5, var3, 32, var4);
         } else {
            float[] var6 = new float[1];
            byte var7 = 3;
            float[] var8 = new float[var7 * var7];

            for (int var9 = 0; var9 < var7; var9++) {
               for (int var10 = 0; var10 < var7; var10++) {
                  int var11 = var1 + var10 * 16 * var3 + var5;
                  int var12 = var2 + var9 * 16 * var3 + var5;
                  if (Math.floorMod(var11, 7919) == 0 && Math.floorMod(var12, 7919) == 0) {
                     var11++;
                  }

                  this.sampleGrid.invoke(this.mountains, var11, var12, 7919, 1, var6);
                  var8[var9 * var7 + var10] = var6[0];
               }
            }

            for (int var19 = 0; var19 < 1024; var19++) {
               int var20 = var19 & 31;
               int var21 = var19 >> 5;
               int var22 = var20 / 16;
               int var13 = var21 / 16;
               float var14 = var20 % 16 / 16.0F;
               float var15 = var21 % 16 / 16.0F;
               float var16 = var8[var13 * var7 + var22] + (var8[var13 * var7 + var22 + 1] - var8[var13 * var7 + var22]) * var14;
               float var17 = var8[(var13 + 1) * var7 + var22] + (var8[(var13 + 1) * var7 + var22 + 1] - var8[(var13 + 1) * var7 + var22]) * var14;
               var4[var19] = var16 + (var17 - var16) * var15;
            }
         }

         return var4;
      } catch (ReflectiveOperationException var18) {
         throw new IllegalStateException(var18);
      }
   }

   public Holder<Biome> biome(int var1, int var2, int var3, double var4) {
      try {
         double var6 = (Double)this.snowLine.invoke(this.climate, var1, var3);
         double var8 = (Double)this.moisture.invoke(this.climate, var1, var3);
         int var10 = (Integer)this.elevationBand.invoke(this.climate, var2);
         if (this.snowfield != null && this.openField != null) {
            double var11 = (Double)this.noise.invoke(null, this.seed ^ 5474810158751707361L, (double)var1, (double)var3, 116.0);
            double var13 = var6 + 14.0 * var11;
            double var15 = (Double)this.forestCover.invoke(this.climate, var1, var3, var2);
            double var17 = var4 + 0.09 * var11;
            if (var2 > var13 + 43.0) {
               return this.summit;
            } else if (var2 >= var13 - 10.0) {
               return var17 > 1.15 ? this.summit : this.snowfield;
            } else if (this.windingKarst && this.scree != null && var17 > 0.76 && var10 > 127 && var8 < -0.08) {
               return this.scree;
            } else if (var17 > 0.96 && var10 > 124) {
               return this.rock;
            } else if (var2 > var13 - 51.0) {
               return this.grove;
            } else if ((long)var1 * var1 + (long)var3 * var3 < 8100L) {
               return this.meadow;
            } else {
               double var19 = 0.58 * var8 + 0.42 * var11;
               if (var10 > 116 && var17 > 0.57 && var2 > var13 - 154.0) {
                  return this.windswept;
               } else {
                  double var21 = (Double)this.openField.invoke(null, this.seed, var1, var3);
                  if (var21 > 0.13 && var10 < 144 && var17 < 0.52) {
                     return var21 > 0.25
                        ? (var10 > 95 ? this.meadow : this.plains)
                        : (var19 > 0.06 && var10 < 136 ? this.flowers : (var10 > 94 ? this.meadow : this.plains));
                  } else if (var15 > 0.24 + 0.08 * var11 && var10 > 94) {
                     return this.taiga;
                  } else if (var10 < 120 && var15 >= 0.14) {
                     return this.forest;
                  } else if (var10 < 142 && var15 > -0.34 && var19 > 0.04 && var17 < 0.52) {
                     return this.flowers;
                  } else {
                     return var10 > 94 ? this.meadow : this.plains;
                  }
               }
            }
         } else if (var2 >= var6) {
            return this.summit;
         } else if (var4 > 0.9 && var10 > 128) {
            return this.rock;
         } else if (var2 > var6 - 43.0) {
            return this.grove;
         } else {
            return var2 > 122 ? this.meadow : (var8 > 0.02 ? this.forest : this.plains);
         }
      } catch (ReflectiveOperationException var23) {
         throw new IllegalStateException(var23);
      }
   }

   public static double slope(float[] var0, int var1, int var2) {
      int var3 = var1 & 31;
      int var4 = var1 >> 5;
      int var5 = Math.max(0, var3 - 1);
      int var6 = Math.min(31, var3 + 1);
      int var7 = Math.max(0, var4 - 1);
      int var8 = Math.min(31, var4 + 1);
      double var9 = (var0[var4 << 5 | var6] - var0[var4 << 5 | var5]) / ((double)(var6 - var5) * var2);
      double var11 = (var0[var8 << 5 | var3] - var0[var7 << 5 | var3]) / ((double)(var8 - var7) * var2);
      return Math.sqrt(var9 * var9 + var11 * var11);
   }

   private static Field mOIqfFBOpL(Class<?> var0, String var1) throws NoSuchFieldException {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3;
         } catch (NoSuchFieldException var4) {
         }
      }

      throw new NoSuchFieldException(var0.getName() + "." + var1);
   }

   private static Method muxUUvjYXq(Class<?> var0, String var1, Class<?>... var2) throws NoSuchMethodException {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         try {
            Method var4 = var3.getDeclaredMethod(var1, var2);
            var4.setAccessible(true);
            return var4;
         } catch (NoSuchMethodException var5) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static Object mYJJeYOAnG(Object var0, String var1) throws ReflectiveOperationException {
      Method var2 = var0.getClass().getDeclaredMethod(var1);
      var2.setAccessible(true);
      return var2.invoke(var0);
   }

   public List<int[]> forestSpots(int var1) {
      ArrayList var2 = new ArrayList();

      for (short var3 = -4096; var3 < 4096; var3 += 2048) {
         for (short var4 = -4096; var4 < 4096; var4 += 2048) {
            float[] var5 = this.heights(var4, var3, 64);

            for (byte var6 = 0; var6 < 1024; var6 += 3) {
               int var7 = var4 + (var6 & 31) * 64 + 32;
               int var8 = var3 + (var6 >> 5) * 64 + 32;
               double var9 = this.treeChance(var7, var8, (int)var5[var6] + 1, slope(var5, var6, 64));
               if (var9 > 0.3) {
                  var2.add(new double[]{var9, var7, var8});
               }
            }
         }
      }

      var2.sort((var0, var1x) -> Double.compare(var1x[0], var0[0]));
      ArrayList var11 = new ArrayList();

      for (double[] var13 : var2) {
         boolean var14 = true;

         for (int[] var16 : var11) {
            var14 &= Math.abs(var16[0] - var13[1]) + Math.abs(var16[1] - var13[2]) > 1500.0;
         }

         if (var14) {
            var11.add(new int[]{(int)var13[1], (int)var13[2]});
            if (var11.size() == var1) {
               break;
            }
         }
      }

      return var11;
   }

   public String columnCheck(ServerLevel var1) {
      int var2 = 0;
      int var3 = 0;

      for (int var4 = 0; var4 < 400; var4++) {
         int var5 = -3000 + var4 * 37;
         int var6 = 2000 - var4 * 53;
         NoiseColumn var7 = this.generator.getBaseColumn(var5, var6, var1, var1.getChunkSource().randomState());
         CIlKPIUPlv.NsSsMvmxzg var8 = this.column(var5, var6, var1.getMinY());

         for (int var9 = var1.getMinY(); var9 < var1.getMaxY(); var9++) {
            var3++;
            var2 += var7.getBlock(var9) != var8.block(var9) ? 1 : 0;
         }
      }

      return var2 + " of " + var3;
   }

   public int[] testSpots() {
      int[] var1 = new int[]{300, 120, 300};
      double var2 = 0.0;
      int[] var4 = null;
      int var5 = 3;

      for (short var6 = -4096; var6 < 4096; var6 += 2048) {
         for (short var7 = -4096; var7 < 4096; var7 += 2048) {
            float[] var8 = this.heights(var7, var6, 64);
            float[] var9 = (float[])var8.clone();
            short[] var10 = this.lakes(var7, var6, 64, var9);

            for (int var11 = 0; var11 < 1024; var11++) {
               int var12 = var7 + (var11 & 31) * 64 + 32;
               int var13 = var6 + (var11 >> 5) * 64 + 32;
               if (var10[var11] - var9[var11] > var5) {
                  var5 = (int)(var10[var11] - var9[var11]);
                  var4 = new int[]{var12, var10[var11], var13};
               }

               double var14 = slope(var8, var11, 64);
               if (var10[var11] <= 0 && !(var14 > 0.3)) {
                  String var16 = this.biome(var12, (int)var8[var11], var13, var14).unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("");
                  double var17 = !var16.contains("forest") && !var16.contains("taiga") ? 0.0 : this.treeChance(var12, var13, (int)var8[var11] + 1, var14);
                  if (var17 > var2 + 0.02) {
                     var2 = var17;
                     var1 = new int[]{var12, (int)var8[var11], var13};
                  }
               }
            }
         }
      }

      return var4 == null ? var1 : new int[]{var1[0], var1[1], var1[2], var4[0], var4[1], var4[2]};
   }

   public String check(ServerLevel var1, ChunkGenerator var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var7 : new int[]{8, 64, 1024, 65536}) {
         long var8 = System.nanoTime();
         float[] var10 = this.heights(100000, -60000, var7);
         int var11 = 0;

         for (byte var12 = 0; var12 < 1024; var12 += 97) {
            this.biome(100000 + (var12 & 31) * var7, (int)var10[var12], -60000 + (var12 >> 5) * var7, slope(var10, var12, var7));
            var11++;
         }

         var3.append(String.format(Locale.ROOT, " stride %d: %.1f ms a tile (%d biomes)", var7, (System.nanoTime() - var8) / 1000000.0, var11));
      }

      for (int[] var28 : new int[][]{{-256, -256}, {11800, 11800}, {-30000, 20000}}) {
         float[] var29 = this.heights(var28[0], var28[1], 16);
         double var9 = 0.0;
         double var30 = 0.0;
         double var13 = 0.0;
         int var15 = 0;
         int var16 = Integer.MAX_VALUE;
         int var17 = Integer.MIN_VALUE;

         for (byte var18 = 0; var18 < 1024; var18 += 7) {
            int var19 = var28[0] + (var18 & 31) * 16 + 8;
            int var20 = var28[1] + (var18 >> 5) * 16 + 8;
            int var21 = var2.getBaseHeight(var19, var20, Types.OCEAN_FLOOR_WG, var1, var1.getChunkSource().randomState()) - 1;
            var9 += Math.abs(var29[var18] - var21);
            var30 += var29[var18] - var21;
            var13 = Math.max(var13, Math.abs(var29[var18] - var21));
            var16 = Math.min(var16, var21);
            var17 = Math.max(var17, var21);
            var15++;
         }

         byte var31 = 0;
         BiomeResolver var32 = var2.getBiomeSource().createResolver(CwNwAzyQpf.mrkrzahnkA(var1.getChunkSource().randomState()));

         for (byte var33 = 0; var33 < 1024; var33 += 7) {
            int var34 = var28[0] + (var33 & 31) * 16 + 8;
            int var22 = var28[1] + (var33 >> 5) * 16 + 8;
            int var23 = (int)Math.floor(var29[var33]);
            Holder var24 = var32.getNoiseBiome(var34 >> 2, var23 + 1 >> 2, var22 >> 2);
            var31 += var24.equals(this.biome(var34, var23, var22, slope(var29, var33, 16))) ? 1 : 0;
         }

         var3.append(
            String.format(
               Locale.ROOT,
               " | raw vs exact at %d %d (ground %d to %d): %.1f blocks off, %.1f higher on average, worst %.0f, biome the same %d of %d",
               var28[0],
               var28[1],
               var16,
               var17,
               var9 / var15,
               var30 / var15,
               var13,
               Integer.valueOf(var31),
               var15
            )
         );
      }

      return var3.toString();
   }

   public final class NsSsMvmxzg {
      final int top;
      final int water;
      final BlockState skinState;
      final int strata;
      final int bedrock;
      final int bottom;

      NsSsMvmxzg(int nullx, int nullxx, BlockState nullxxx, int nullxxxx, int nullxxxxx, int nullxxxxxx) {
         this.top = nullx;
         this.water = nullxx;
         this.skinState = nullxxx;
         this.strata = nullxxxx;
         this.bedrock = nullxxxxx;
         this.bottom = nullxxxxxx;
      }

      public BlockState block(int var1) {
         if (var1 < this.bottom || var1 > Math.max(this.top, this.water)) {
            return Blocks.AIR.defaultBlockState();
         }

         if (var1 > this.top) {
            return Blocks.WATER.defaultBlockState();
         }

         try {
            return (BlockState)CIlKPIUPlv.this.ground.invoke(null, this.skinState, this.top - var1, var1, this.bedrock, this.bottom, this.strata);
         } catch (ReflectiveOperationException var3) {
            throw CIlKPIUPlv.mClgEckesz(var3);
         }
      }
   }

   private static final class NyFUJHLPtJ {
      static final int fbkxltHqRa = 32;
      static final int fVxsYyuynt = 1024;
   }
}
