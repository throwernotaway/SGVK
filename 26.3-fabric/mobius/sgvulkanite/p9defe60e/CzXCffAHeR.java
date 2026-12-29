package mobius.sgvulkanite.p9defe60e;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class CzXCffAHeR {
   private static final Logger fyZopgfMvg = LoggerFactory.getLogger("SGVulkanite");
   private static final String fMRDBPGUis = "com.yucareux.tellus.worldgen.EarthChunkGenerator";
   private static final String fDBxtESfKz = "com.yucareux.tellus.worldgen.EarthProjection";
   private static volatile boolean ffqudDDDhV;
   private final ChunkGenerator generator;
   private final MethodHandle top;
   private final MethodHandle filler;
   private final @Nullable Method preview;
   private @Nullable Method cellSize;
   private @Nullable Method anchor;
   private @Nullable Method cover;
   private @Nullable Method placesTree;
   private @Nullable Method anchorX;
   private @Nullable Method anchorZ;
   private @Nullable Method anchorSeed;
   private @Nullable Method grower;
   private @Nullable Method biomeTrees;
   private @Nullable Method coarseCover;
   private @Nullable Method lodBiome;
   private @Nullable Method coverSample;
   private @Nullable Object coverSource;
   private @Nullable Object blocking;
   private @Nullable Method available;
   private @Nullable Method coverClass;
   private @Nullable Method perDegree;
   private @Nullable Method zToLat;
   private static final double fRurQSuQgM = 200.0;
   private @Nullable ThreadLocal<?> reliefCaches;
   private @Nullable Field reliefCellX;
   private @Nullable Field reliefCellZ;
   private @Nullable Field reliefValue;
   private @Nullable Method reliefCell;
   private @Nullable Method dryCover;
   private @Nullable Method elevation;
   private @Nullable Object elevationSource;
   private @Nullable Object demSelection;
   private @Nullable Method oceanElevation;
   private @Nullable Method scaleElevation;
   private @Nullable Method fitFloor;
   private int fTHpzucqdw;
   private int fHYJgQAKYg;
   private @Nullable Object landMasks;
   private @Nullable Method landMask;
   private @Nullable Method maskKnown;
   private @Nullable Method maskLand;
   private double scale = 1.0;
   private static final int fmpYetlUNW = 8;
   private static final double fhCFqOPhse = 30.0;

   private CzXCffAHeR(ChunkGenerator var1, MethodHandle var2, MethodHandle var3, @Nullable Method var4) {
      this.generator = var1;
      this.top = var2;
      this.filler = var3;
      this.preview = var4;
   }

   private void mYpWvhJOtV() {
      try {
         Class var1 = this.generator.getClass();
         this.cellSize = var1.getDeclaredMethod("treePlacementCellSize");
         this.anchor = var1.getDeclaredMethod("treeAnchorForCell", int.class, int.class, long.class);
         this.cover = var1.getMethod("sampleCoverClass", int.class, int.class);
         this.placesTree = var1.getDeclaredMethod("shouldPlaceTreesForCover", int.class, Holder.class, int.class, int.class, long.class);

         for (Method var5 : new Method[]{this.cellSize, this.anchor, this.placesTree}) {
            var5.setAccessible(true);
         }

         Class var7 = this.anchor.getReturnType();
         this.anchorX = var7.getMethod("worldX");
         this.anchorZ = var7.getMethod("worldZ");
         this.anchorSeed = var7.getMethod("seed");
      } catch (ReflectiveOperationException | RuntimeException var6) {
         this.cellSize = null;
         fyZopgfMvg.info("SGVulkanite: Tellus tree grid not found, its trees come from learned rules only");
      }
   }

   private void moLaXnaKei() {
      try {
         Object var1 = this.generator.getClass().getMethod("settings").invoke(this.generator);
         this.biomeTrees = this.generator.getClass().getDeclaredMethod("treeFeaturesForBiome", Holder.class, boolean.class);
         this.biomeTrees.setAccessible(true);
         if ((Boolean)var1.getClass().getMethod("customTrees").invoke(var1)) {
            Class var2 = Class.forName("com.yucareux.tellus.worldgen.tree.TellusProceduralTreeGenerator", true, this.generator.getClass().getClassLoader());
            Class var3 = Class.forName(
               "com.yucareux.tellus.world.data.canopy.TellusCanopyHeightSource$CanopySample", false, this.generator.getClass().getClassLoader()
            );
            this.grower = var2.getMethod("place", WorldGenLevel.class, BlockPos.class, Holder.class, var3, long.class);
         }
      } catch (ReflectiveOperationException | RuntimeException var4) {
         this.grower = null;
         fyZopgfMvg.info("SGVK D0169 {}", var4.toString());
      }
   }

   boolean growsOwnTrees() {
      return this.grower != null;
   }

   boolean biomeHasTrees(Holder<Biome> var1) {
      try {
         return this.biomeTrees == null || !((List)this.biomeTrees.invoke(null, var1, true)).isEmpty();
      } catch (ReflectiveOperationException | RuntimeException var3) {
         return true;
      }
   }

   void growTree(WorldGenLevel var1, BlockPos var2, Holder<Biome> var3, long var4) {
      try {
         this.grower.invoke(null, var1, var2, var3, null, var4);
      } catch (InvocationTargetException var7) {
         throw new IllegalStateException(var7.getCause());
      } catch (ReflectiveOperationException var8) {
         throw new IllegalStateException(var8);
      }
   }

   private void mIArJVWZZl() {
      try {
         this.coarseCover = this.generator.getClass().getMethod("sampleCoverClass", int.class, int.class, double.class);
         this.lodBiome = this.generator
            .getBiomeSource()
            .getClass()
            .getMethod("getLodBiomeAtBlock", int.class, int.class, int.class, int.class, boolean.class, boolean.class, double.class);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         this.coarseCover = null;
         this.lodBiome = null;
      }
   }

   int coarseCover(int var1, int var2, double var3) {
      try {
         return this.coarseCover == null ? -1 : (Integer)this.coarseCover.invoke(this.generator, var1, var2, this.mOezvILsDz(var3));
      } catch (ReflectiveOperationException | RuntimeException var6) {
         return -1;
      }
   }

   private void muzpgYtHqy() {
      try {
         Field var1 = this.generator.getClass().getDeclaredField("LAND_COVER_SOURCE");
         var1.setAccessible(true);
         Object var2 = var1.get(null);
         Field var3 = var2.getClass().getDeclaredField("worldCoverSource");
         var3.setAccessible(true);
         this.coverSource = var3.get(var2);
         Class var4 = var3.getType();
         Class var5 = Class.forName(var4.getName() + "$LookupMode", true, var4.getClassLoader());
         Method var6 = var4.getDeclaredMethod("sample", double.class, double.class, double.class, var5);
         var6.setAccessible(true);

         for (Object var10 : var5.getEnumConstants()) {
            if ("BLOCKING".equals(((Enum)var10).name())) {
               this.blocking = var10;
            }
         }

         this.available = var6.getReturnType().getDeclaredMethod("available");
         this.available.setAccessible(true);
         this.coverClass = var6.getReturnType().getDeclaredMethod("coverClass");
         this.coverClass.setAccessible(true);
         Class var12 = Class.forName("com.yucareux.tellus.worldgen.EarthProjection", true, var4.getClassLoader());
         this.perDegree = var12.getMethod("blocksPerDegree", double.class);
         this.zToLat = var12.getMethod("blockZToLat", double.class, double.class);
         this.coverSample = this.blocking == null ? null : var6;
      } catch (ReflectiveOperationException | RuntimeException var11) {
         this.coverSample = null;
         fyZopgfMvg.info("SGVK D0170 {}", var11.toString());
      }
   }

   int worldCover(int var1, int var2, double var3) {
      if (this.coverSample == null) {
         return -1;
      }

      try {
         double var5 = var1 / (Double)this.perDegree.invoke(null, this.scale);
         double var7 = (Double)this.zToLat.invoke(null, (double)var2, this.scale);
         Object var9 = this.coverSample.invoke(this.coverSource, var5, var7, this.mOezvILsDz(var3), this.blocking);
         return this.available.invoke(var9) ? (Integer)this.coverClass.invoke(var9) : -1;
      } catch (ReflectiveOperationException | RuntimeException var10) {
         return -1;
      }
   }

   private void mJmBaUQpen() {
      try {
         Class var1 = this.generator.getBiomeSource().getClass();
         Field var2 = var1.getDeclaredField("badlandsReliefCache");
         var2.setAccessible(true);
         ThreadLocal var3 = (ThreadLocal)var2.get(this.generator.getBiomeSource());
         Class var4 = var3.get().getClass();
         this.reliefCellX = var4.getDeclaredField("cellX");
         this.reliefCellZ = var4.getDeclaredField("cellZ");
         this.reliefValue = var4.getDeclaredField("reliefMeters");
         this.reliefCellX.setAccessible(true);
         this.reliefCellZ.setAccessible(true);
         this.reliefValue.setAccessible(true);
         Class var5 = Class.forName("com.yucareux.tellus.worldgen.BadlandsTerrainPolicy", true, var1.getClassLoader());
         this.reliefCell = var5.getMethod("regionalSampleCellBlocks", double.class);
         this.dryCover = var5.getMethod("isDryCanyonCover", int.class);
         Field var6 = var1.getDeclaredField("ELEVATION_SOURCE");
         var6.setAccessible(true);
         this.elevationSource = var6.get(null);
         Object var7 = this.generator.getClass().getMethod("settings").invoke(this.generator);
         this.demSelection = var7.getClass().getMethod("demSelection").invoke(var7);
         this.elevation = this.elevationSource
            .getClass()
            .getMethod("samplePreviewElevationMeters", double.class, double.class, double.class, boolean.class, this.demSelection.getClass(), double.class);
         this.reliefCaches = var3;
      } catch (ReflectiveOperationException | RuntimeException var8) {
         this.reliefCaches = null;
         fyZopgfMvg.info("SGVK D0171 {}", var8.toString());
      }
   }

   void seedRelief(int var1, int var2, int var3, double var4) {
      if (this.reliefCaches != null) {
         try {
            if (!(Boolean)this.dryCover.invoke(null, var3)) {
               return;
            }

            Object var6 = this.reliefCaches.get();
            int var7 = (Integer)this.reliefCell.invoke(null, this.scale);
            int var8 = Math.floorDiv(var1, var7);
            int var9 = Math.floorDiv(var2, var7);
            if (this.reliefCellX.getInt(var6) == var8 && this.reliefCellZ.getInt(var6) == var9) {
               return;
            }

            int var10 = var8 * var7 + var7 / 2;
            int var11 = var9 * var7 + var7 / 2;
            int var12 = Math.max(4, (int)Math.ceil(1600.0 / this.scale));
            double var13 = Double.POSITIVE_INFINITY;
            double var15 = Double.NEGATIVE_INFINITY;
            int var17 = 0;
            int[][] var18 = new int[][]{{0, 0}, {var12, 0}, {-var12, 0}, {0, var12}, {0, -var12}};

            for (int[] var22 : var18) {
               double var23 = (Double)this.elevation
                  .invoke(
                     this.elevationSource,
                     (double)(var10 + var22[0]),
                     (double)(var11 + var22[1]),
                     this.scale,
                     false,
                     this.demSelection,
                     Math.max(200.0, this.mOezvILsDz(var4))
                  );
               if (Double.isFinite(var23)) {
                  var13 = Math.min(var13, var23);
                  var15 = Math.max(var15, var23);
                  var17++;
               }
            }

            this.reliefCellX.setInt(var6, var8);
            this.reliefCellZ.setInt(var6, var9);
            this.reliefValue.setDouble(var6, var17 >= 3 ? var15 - var13 : Double.NaN);
         } catch (ReflectiveOperationException | RuntimeException var25) {
         }
      }
   }

   @Nullable Holder<Biome> coarseBiome(int var1, int var2, int var3, boolean var4, boolean var5, double var6) {
      try {
         this.seedRelief(var1, var2, var3, var6);
         return this.lodBiome != null && var3 >= 0
            ? (Holder)this.lodBiome.invoke(this.generator.getBiomeSource(), var1, var2, var3, var3, var4, var5, this.mOezvILsDz(var6))
            : null;
      } catch (ReflectiveOperationException | RuntimeException var9) {
         return null;
      }
   }

   private void mlubdTogRN() {
      try {
         if (this.elevationSource == null) {
            throw new NoSuchFieldException("elevation source");
         }

         this.oceanElevation = this.elevationSource
            .getClass()
            .getMethod("samplePreviewOceanElevationMeters", double.class, double.class, double.class, this.demSelection.getClass(), double.class);
         this.scaleElevation = this.generator.getClass().getDeclaredMethod("scaleElevationToHeight", double.class, double.class);
         this.scaleElevation.setAccessible(true);
         Field var1 = this.generator.getClass().getDeclaredField("waterResolver");
         var1.setAccessible(true);
         Object var2 = var1.get(this.generator);
         Field var3 = var2.getClass().getDeclaredField("minimumOceanFloor");
         Field var4 = var2.getClass().getDeclaredField("expectedMaximumOceanDepth");
         var3.setAccessible(true);
         var4.setAccessible(true);
         this.fTHpzucqdw = var3.getInt(var2);
         this.fHYJgQAKYg = var4.getInt(var2);
         this.fitFloor = Class.forName("com.yucareux.tellus.worldgen.OceanFloorProfile", true, this.generator.getClass().getClassLoader())
            .getMethod("fitFloorToWorld", int.class, int.class, int.class, int.class);
      } catch (ReflectiveOperationException | RuntimeException var6) {
         this.fitFloor = null;
         fyZopgfMvg.info("SGVK D0172 {}", var6.toString());
      }

      try {
         Field var7 = this.generator.getClass().getDeclaredField("LAND_MASK_SOURCE");
         var7.setAccessible(true);
         this.landMasks = var7.get(null);
         this.landMask = this.landMasks.getClass().getMethod("sampleLandMask", double.class, double.class, double.class);
         this.maskKnown = this.landMask.getReturnType().getMethod("known");
         this.maskLand = this.landMask.getReturnType().getMethod("land");
      } catch (ReflectiveOperationException | RuntimeException var5) {
         this.landMask = null;
         fyZopgfMvg.info("SGVK D0173 {}", var5.toString());
      }
   }

   int seaFloor(int var1, int var2, int var3, double var4) {
      if (this.fitFloor == null) {
         return Integer.MIN_VALUE;
      }

      try {
         double var6 = (Double)this.oceanElevation
            .invoke(this.elevationSource, (double)var1, (double)var2, this.scale, this.demSelection, this.mOezvILsDz(var4));
         if (!(var6 < 0.0)) {
            return Integer.MIN_VALUE;
         }

         int var8 = Math.min((Integer)this.scaleElevation.invoke(this.generator, var6, (double)var2), var3 - 1);
         return (Integer)this.fitFloor.invoke(null, var3, var8, this.fTHpzucqdw, this.fHYJgQAKYg);
      } catch (ReflectiveOperationException | RuntimeException var9) {
         return Integer.MIN_VALUE;
      }
   }

   boolean maskSaysSea(int var1, int var2) {
      if (this.landMask == null) {
         return false;
      }

      try {
         Object var3 = this.landMask.invoke(this.landMasks, (double)var1, (double)var2, this.scale);
         return (Boolean)this.maskKnown.invoke(var3) && !(Boolean)this.maskLand.invoke(var3);
      } catch (ReflectiveOperationException | RuntimeException var4) {
         return false;
      }
   }

   double metersPerBlock() {
      return this.scale;
   }

   double latitude(int var1) {
      try {
         return this.zToLat == null ? 45.0 : (Double)this.zToLat.invoke(null, (double)var1, this.scale);
      } catch (ReflectiveOperationException | RuntimeException var3) {
         return 45.0;
      }
   }

   int[] blockAt(double var1, double var3) {
      try {
         Class var5 = Class.forName("com.yucareux.tellus.worldgen.EarthProjection", true, this.generator.getClass().getClassLoader());
         double var6 = (Double)var5.getMethod("latToBlockZ", double.class, double.class).invoke(null, var1, this.scale);
         double var8 = var3 * (Double)var5.getMethod("blocksPerDegree", double.class).invoke(null, this.scale);
         return new int[]{(int)var8, (int)var6};
      } catch (ReflectiveOperationException var10) {
         throw new IllegalStateException(var10);
      }
   }

   boolean hasTrees() {
      return this.cellSize != null;
   }

   int cellSize() {
      try {
         return this.cellSize == null ? 5 : (Integer)this.cellSize.invoke(this.generator);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         return 5;
      }
   }

   long @Nullable [] anchor(int var1, int var2, long var3) {
      try {
         Object var5 = this.anchor.invoke(this.generator, var1, var2, var3);
         return new long[]{
            ((Integer)this.anchorX.invoke(var5)).intValue(), ((Integer)this.anchorZ.invoke(var5)).intValue(), (Long)this.anchorSeed.invoke(var5)
         };
      } catch (ReflectiveOperationException | RuntimeException var6) {
         return null;
      }
   }

   int cover(int var1, int var2) {
      try {
         return (Integer)this.cover.invoke(this.generator, var1, var2);
      } catch (ReflectiveOperationException | RuntimeException var4) {
         return -1;
      }
   }

   boolean placesTree(int var1, Holder<Biome> var2, int var3, int var4, long var5) {
      try {
         return (Boolean)this.placesTree.invoke(this.generator, var1, var2, var3, var4, var5);
      } catch (ReflectiveOperationException | RuntimeException var8) {
         return false;
      }
   }

   private void mNWJtiNgdD() {
      try {
         Object var1 = this.generator.getClass().getMethod("settings").invoke(this.generator);
         this.scale = (Double)var1.getClass().getMethod("worldScale").invoke(var1);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         this.scale = 1.0;
      }
   }

   int seaDepth() {
      return Math.max(3, Math.min(32, (int)Math.round(480.0 / this.scale)));
   }

   private double mOezvILsDz(double var1) {
      return Math.max(this.scale, this.scale * var1);
   }

   int farHeight(int var1, int var2, double var3) {
      if (this.preview == null) {
         return Integer.MIN_VALUE;
      }

      try {
         double var5 = var3 >= 8.0 ? Math.max(30.0, this.mOezvILsDz(var3)) : this.mOezvILsDz(var3);
         return (Integer)this.preview.invoke(this.generator, var1, var2, var5);
      } catch (ReflectiveOperationException | RuntimeException var7) {
         return Integer.MIN_VALUE;
      }
   }

   static @Nullable CzXCffAHeR of(ChunkGenerator var0) {
      if (!"com.yucareux.tellus.worldgen.EarthChunkGenerator".equals(var0.getClass().getName())) {
         return null;
      }

      try {
         MethodType var1 = MethodType.methodType(BlockState.class, int.class, int.class, int.class, boolean.class);
         Lookup var2 = MethodHandles.publicLookup();
         Method var3 = null;

         try {
            var3 = var0.getClass().getDeclaredMethod("sampleSurfaceHeight", int.class, int.class, double.class);
            var3.setAccessible(true);
         } catch (ReflectiveOperationException | RuntimeException var5) {
            fyZopgfMvg.info("SGVulkanite: Tellus preview heights not found, far LODs use its full columns");
         }

         CzXCffAHeR var4 = new CzXCffAHeR(
            var0, var2.findVirtual(var0.getClass(), "resolveLodSurfaceBlock", var1), var2.findVirtual(var0.getClass(), "resolveLodFillerBlock", var1), var3
         );
         var4.mYpWvhJOtV();
         var4.moLaXnaKei();
         var4.mIArJVWZZl();
         var4.mNWJtiNgdD();
         var4.muzpgYtHqy();
         var4.mJmBaUQpen();
         var4.mlubdTogRN();
         return var4;
      } catch (ReflectiveOperationException | RuntimeException var6) {
         fyZopgfMvg.warn("SGVulkanite: Tellus LOD surface not found, its columns are used as they are", var6);
         return null;
      }
   }

   BlockState @Nullable [] surface(int var1, int var2, int var3, boolean var4) {
      try {
         return new BlockState[]{
            (BlockState)this.top.invoke((ChunkGenerator)this.generator, (int)var1, (int)var2, (int)var3, (boolean)var4),
            (BlockState)this.filler.invoke((ChunkGenerator)this.generator, (int)var1, (int)var2, (int)var3, (boolean)var4)
         };
      } catch (Throwable var6) {
         if (!ffqudDDDhV) {
            ffqudDDDhV = true;
            fyZopgfMvg.warn("SGVulkanite could not read the Tellus surface", var6);
         }

         return null;
      }
   }
}
