package mobius.sgvulkanite.p3812cd76;

import com.yucareux.tellus.world.data.osm.OsmBuildingFeature;
import com.yucareux.tellus.world.data.osm.OsmBuildingKind;
import com.yucareux.tellus.world.data.osm.OsmQueryMode;
import com.yucareux.tellus.world.data.osm.RoadAreaFeature;
import com.yucareux.tellus.world.data.osm.RoadClass;
import com.yucareux.tellus.world.data.osm.RoadFeature;
import com.yucareux.tellus.world.data.osm.RoadSurfaceStyle;
import com.yucareux.tellus.worldgen.EarthChunkGenerator;
import com.yucareux.tellus.worldgen.EarthGeneratorSettings;
import com.yucareux.tellus.worldgen.EarthProjection;
import com.yucareux.tellus.worldgen.TellusBlockReferences;
import com.yucareux.tellus.worldgen.EarthChunkGenerator.OsmBuildingQueryResult;
import com.yucareux.tellus.worldgen.EarthChunkGenerator.OsmRoadAreaQueryResult;
import com.yucareux.tellus.worldgen.EarthChunkGenerator.OsmRoadQueryResult;
import com.yucareux.tellus.worldgen.building.BuildingBlueprint;
import com.yucareux.tellus.worldgen.building.BuildingPlacementSupport;
import com.yucareux.tellus.worldgen.building.BuildingProfile;
import com.yucareux.tellus.worldgen.building.TellusBuildingBlueprints;
import com.yucareux.tellus.worldgen.building.TellusBuildingFacade;
import com.yucareux.tellus.worldgen.building.TellusBuildingMaterials;
import com.yucareux.tellus.worldgen.building.TellusBuildingProfiles;
import com.yucareux.tellus.worldgen.building.BuildingProfile.RoofProfile;
import com.yucareux.tellus.worldgen.building.TellusBuildingMaterials.BuildingMaterialPalette;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;

final class CXvnLxlRQw {
   private static final double fNZChJyneU = 128.0;
   private static final double fzIoGBNzrV = 64.0;
   private final EarthChunkGenerator generator;
   private final BlockState fBUmqfhTes;
   private final BlockState fdTtoVBwPa = Blocks.f_50470_.m_49966_();
   private final BlockState fSvdxbXbuB = Blocks.f_152481_.m_49966_();
   private final BlockState fGBOCeDlng = Blocks.f_49994_.m_49966_();
   private final BlockState frMfmxPixs;
   static final ThreadLocal<boolean[]> fPTLzndtmH = ThreadLocal.withInitial(() -> new boolean[1]);

   private CXvnLxlRQw(EarthChunkGenerator var1) {
      this.generator = var1;
      this.fBUmqfhTes = TellusBlockReferences.concreteState("GRAY");
      this.frMfmxPixs = TellusBlockReferences.concreteState("WHITE");
   }

   static @Nullable CXvnLxlRQw of(ChunkGenerator var0) {
      return var0 instanceof EarthChunkGenerator var1 ? new CXvnLxlRQw(var1) : null;
   }

   CXvnLxlRQw.@Nullable NqrVoTeIAR apply(int[] var1, int[] var2, int var3, int var4, int[] var5, @Nullable Holder<Biome>[] var6) {
      return this.applyNow(var1, var2, var3, var4, var5, var6);
   }

   boolean mxLWBRVVYT(int var1) {
      EarthGeneratorSettings var2 = this.generator.settings();
      double var3 = var2.worldScale();
      return var3 > 0.0 && var3 <= 15.0 && (var2.enableRoads() && var1 * var3 <= 128.0 || var2.enableBuildings() && var1 * var3 <= 64.0);
   }

   private CXvnLxlRQw.@Nullable NqrVoTeIAR applyNow(int[] var1, int[] var2, int var3, int var4, int[] var5, @Nullable Holder<Biome>[] var6) {
      fPTLzndtmH.get()[0] = false;
      EarthGeneratorSettings var7 = this.generator.settings();
      double var8 = var7.worldScale();
      if (var8 > 0.0 && !(var8 > 15.0)) {
         boolean var10 = var7.enableRoads() && var4 * var8 <= 128.0;
         boolean var11 = var10 && (var4 >= 16 || 2 * var4 * var8 > 128.0);
         boolean var12 = var7.enableBuildings() && var4 * var8 <= 64.0;
         if (!var10 && !var12) {
            return null;
         }

         int var13 = var3 * var3;
         int[] var14 = new int[var13];
         Arrays.fill(var14, Integer.MIN_VALUE);
         CXvnLxlRQw.NZpJEZmBew[] var15 = var12 ? this.buildings(var1, var2, var3, var4, var5, var6, var8, var14) : null;
         BlockState[] var16 = var10 ? this.roads(var1, var2, var3, var4, var11, var8) : null;
         if (var15 == null && var16 == null) {
            return null;
         }

         if (var15 != null && var16 != null) {
            for (int var17 = 0; var17 < var13; var17++) {
               if (var15[var17] != null) {
                  var16[var17] = null;
               }
            }
         }

         return new CXvnLxlRQw.NqrVoTeIAR(var16 == null ? new BlockState[var13] : var16, var15 == null ? new CXvnLxlRQw.NZpJEZmBew[var13] : var15, var14);
      } else {
         return null;
      }
   }

   private @Nullable BlockState[] roads(int[] var1, int[] var2, int var3, int var4, boolean var5, double var6) {
      int var8 = Math.min(var1[0], var1[var3 - 1]);
      int var9 = Math.max(var1[0], var1[var3 - 1]);
      int var10 = Math.min(var2[0], var2[var3 - 1]);
      int var11 = Math.max(var2[0], var2[var3 - 1]);
      OsmRoadQueryResult var12 = this.generator.fetchOsmRoadsForAreaDetailed(var8, var10, var9, var11, 64, OsmQueryMode.NON_BLOCKING);
      List var13 = var12.features();
      List var14 = List.of();
      if (var12.hadCacheMisses()) {
         fPTLzndtmH.get()[0] = true;
      }

      if (!var5) {
         OsmRoadAreaQueryResult var15 = this.generator.fetchOsmRoadAreasForAreaDetailed(var8, var10, var9, var11, 64, OsmQueryMode.NON_BLOCKING);
         var14 = var15.features();
         if (var15.hadCacheMisses()) {
            fPTLzndtmH.get()[0] = true;
         }
      }

      if (var13.isEmpty() && var14.isEmpty()) {
         return null;
      }

      ArrayList var26 = new ArrayList();
      ArrayList var16 = new ArrayList();
      ArrayList var17 = new ArrayList();

      for (RoadFeature var19 : var13) {
         switch (var19.roadClass()) {
            case MAIN:
               var26.add(var19);
               break;
            case NORMAL:
               var16.add(var19);
               break;
            case DIRT:
               var17.add(var19);
         }
      }

      double var27 = EarthProjection.blocksPerDegree(var6);
      byte[] var20 = new byte[var3 * var3];
      byte[] var21 = new byte[var20.length];
      boolean[] var22 = new boolean[var20.length];
      myDChejZzf(var26, (byte)1, mvSzGqXAxE(RoadClass.MAIN.baseWidth(), var6), var27, var1, var2, var3, var4, var20, var21, var22);
      if (!var5) {
         myDChejZzf(var16, (byte)2, mvSzGqXAxE(RoadClass.NORMAL.baseWidth(), var6), var27, var1, var2, var3, var4, var20, var21, var22);
         myDChejZzf(var17, (byte)3, mvSzGqXAxE(RoadClass.DIRT.baseWidth(), var6), var27, var1, var2, var3, var4, var20, var21, var22);
         mSwveSmEyf(var14, var6, var1, var2, var3, var20, var21);
      }

      BlockState[] var23 = new BlockState[var20.length];
      boolean var24 = false;

      for (int var25 = 0; var25 < var20.length; var25++) {
         if (var20[var25] > 0) {
            var23[var25] = this.mNiHZDUtxB(var20[var25], var21[var25], var22[var25]);
            var24 = true;
         }
      }

      return var24 ? var23 : null;
   }

   private BlockState mNiHZDUtxB(int var1, byte var2, boolean var3) {
      if (var3) {
         return this.frMfmxPixs;
      }

      return switch (var2) {
         case 2, 3, 4, 7, 8, 9, 12 -> this.fdTtoVBwPa;
         case 5 -> this.fGBOCeDlng;
         case 6, 10, 11 -> this.fSvdxbXbuB;
         default -> var1 == 1 ? this.fBUmqfhTes : (var1 == 2 ? this.fdTtoVBwPa : this.fSvdxbXbuB);
      };
   }

   private static int mvSzGqXAxE(int var0, double var1) {
      double var3;
      if (!(var1 > 0.0)) {
         var3 = 0.25;
      } else if (var1 <= 1.0) {
         var3 = 1.8;
      } else if (var1 <= 5.0) {
         var3 = Mth.m_14139_(Mth.m_14008_((var1 - 1.0) / 4.0, 0.0, 1.0), 1.8, 1.0);
      } else if (var1 <= 10.0) {
         var3 = Mth.m_14139_(Mth.m_14008_((var1 - 5.0) / 5.0, 0.0, 1.0), 1.0, 0.5);
      } else {
         var3 = 0.25;
      }

      return Math.max(1, (int)Math.round(var0 * var3));
   }

   private static int mswVGctoct(RoadClass var0) {
      return switch (var0) {
         case MAIN -> 1;
         case NORMAL -> 2;
         case DIRT -> 3;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   private static void myDChejZzf(
      List<RoadFeature> var0, byte var1, int var2, double var3, int[] var5, int[] var6, int var7, int var8, byte[] var9, byte[] var10, boolean[] var11
   ) {
      if (!var0.isEmpty()) {
         double var12 = EarthProjection.worldScaleFromBlocksPerDegree(var3);
         double var14 = Math.min(var5[0], var5[var7 - 1]);
         double var16 = Math.min(var6[0], var6[var7 - 1]);
         double var18 = Math.max(var5[0], var5[var7 - 1]);
         double var20 = Math.max(var6[0], var6[var7 - 1]);

         for (RoadFeature var23 : var0) {
            int var24 = var23.pointCount();
            if (var24 >= 2) {
               int var25 = RoadSurfaceStyle.effectiveRoadWidth(var23, var2, var12);
               double var26 = Math.max(0.5, (var25 - 1) * 0.5) + Math.min(var8 * 0.5, 2.0);
               double var28 = var26 * var26 + 1.0E-6;
               double var30 = var23.minLon() * var3;
               double var32 = var23.maxLon() * var3;
               double var34 = EarthProjection.latToBlockZ(var23.maxLat(), var12);
               double var36 = EarthProjection.latToBlockZ(var23.minLat(), var12);
               if (!(var32 < var14 - var26) && !(var30 > var18 + var26) && !(var36 < var16 - var26) && !(var34 > var20 + var26)) {
                  double var38 = var23.lonAt(0) * var3;
                  double var40 = EarthProjection.latToBlockZ(var23.latAt(0), var12);
                  double var42 = 0.0;

                  for (int var44 = 1; var44 < var24; var44++) {
                     double var45 = var23.lonAt(var44) * var3;
                     double var47 = EarthProjection.latToBlockZ(var23.latAt(var44), var12);
                     double var49 = var45 - var38;
                     double var51 = var47 - var40;
                     double var53 = var49 * var49 + var51 * var51;
                     if (var53 <= 1.0E-6) {
                        var38 = var45;
                        var40 = var47;
                     } else {
                        double var55 = Math.sqrt(var53);
                        int var57 = Mth.m_14045_((int)Math.floor((Math.min(var38, var45) - var26 - var14) / var8), 0, var7 - 1);
                        int var58 = Mth.m_14045_((int)Math.floor((Math.max(var38, var45) + var26 - var14) / var8), 0, var7 - 1);
                        int var59 = Mth.m_14045_((int)Math.floor((Math.min(var40, var47) - var26 - var16) / var8), 0, var7 - 1);
                        int var60 = Mth.m_14045_((int)Math.floor((Math.max(var40, var47) + var26 - var16) / var8), 0, var7 - 1);

                        for (int var61 = var59; var61 <= var60; var61++) {
                           double var62 = var6[var61];
                           int var64 = var61 * var7;

                           for (int var65 = var57; var65 <= var58; var65++) {
                              int var66 = var64 + var65;
                              if (var9[var66] == 0) {
                                 double var67 = var5[var65];
                                 double var69 = Mth.m_14008_(((var67 - var38) * var49 + (var62 - var40) * var51) / var53, 0.0, 1.0);
                                 double var71 = var67 - (var38 + var69 * var49);
                                 double var73 = var62 - (var40 + var69 * var51);
                                 double var75 = var71 * var71 + var73 * var73;
                                 if (var75 <= var28) {
                                    var9[var66] = var1;
                                    var10[var66] = RoadSurfaceStyle.surfaceStyleId(var23, var5[var65], var6[var61]);
                                    double var77 = var42 + var69 * var55;
                                    double var79 = ((var67 - var38) * -var51 + (var62 - var40) * var49) / var55;
                                    var11[var66] = RoadSurfaceStyle.shouldDrawLaneMarking(
                                       var23, var25, var77, var79, Math.sqrt(var75), Math.max(0.45, var8 * 0.35)
                                    );
                                 }
                              }
                           }
                        }

                        var42 += var55;
                        var38 = var45;
                        var40 = var47;
                     }
                  }
               }
            }
         }
      }
   }

   private static void mSwveSmEyf(List<RoadAreaFeature> var0, double var1, int[] var3, int[] var4, int var5, byte[] var6, byte[] var7) {
      if (!var0.isEmpty()) {
         double var8 = EarthProjection.blocksPerDegree(var1);
         int var10 = Math.min(var3[0], var3[var5 - 1]);
         int var11 = Math.min(var4[0], var4[var5 - 1]);
         int var12 = Math.max(var3[0], var3[var5 - 1]);
         int var13 = Math.max(var4[0], var4[var5 - 1]);
         int var14 = var5 > 1 ? Math.max(1, Math.abs(var3[1] - var3[0])) : 1;
         int var15 = var5 > 1 ? Math.max(1, Math.abs(var4[1] - var4[0])) : var14;

         for (RoadAreaFeature var17 : var0) {
            int var18 = Mth.m_14045_((int)Math.floor((var17.minLon() * var8 - var10) / var14), 0, var5 - 1);
            int var19 = Mth.m_14045_((int)Math.ceil((var17.maxLon() * var8 - var10) / var14), 0, var5 - 1);
            int var20 = Mth.m_14045_((int)Math.floor((EarthProjection.latToBlockZ(var17.maxLat(), var1) - var11) / var15), 0, var5 - 1);
            int var21 = Mth.m_14045_((int)Math.ceil((EarthProjection.latToBlockZ(var17.minLat(), var1) - var11) / var15), 0, var5 - 1);
            byte var22 = (byte)mswVGctoct(var17.roadClass());
            byte var23 = RoadSurfaceStyle.surfaceStyleId(var17.roadClass(), var17.highwayTag(), var17.roadSurface(), var17.subclass(), 0, 0);
            if (var19 >= var18 && var21 >= var20 && !(var17.maxLon() * var8 < var10) && !(var17.minLon() * var8 > var12)) {
               for (int var24 = var20; var24 <= var21; var24++) {
                  double var25 = var4[var24];
                  if (!(var25 < var11) && !(var25 > var13)) {
                     for (int var27 = var18; var27 <= var19; var27++) {
                        int var28 = var24 * var5 + var27;
                        if (var6[var28] <= 0 && var17.containsLonLat(var3[var27] / var8, EarthProjection.blockZToLat(var25, var1))) {
                           var6[var28] = var22;
                           var7[var28] = var23;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private CXvnLxlRQw.@Nullable NZpJEZmBew[] buildings(
      int[] var1, int[] var2, int var3, int var4, int[] var5, @Nullable Holder<Biome>[] var6, double var7, int[] var9
   ) {
      int var10 = Math.min(var1[0], var1[var3 - 1]);
      int var11 = Math.max(var1[0], var1[var3 - 1]);
      int var12 = Math.min(var2[0], var2[var3 - 1]);
      int var13 = Math.max(var2[0], var2[var3 - 1]);
      OsmBuildingQueryResult var14 = this.generator.fetchOsmBuildingsForAreaDetailed(var10, var12, var11, var13, Math.max(8, var4), OsmQueryMode.NON_BLOCKING);
      if (var14.hadCacheMisses()) {
         fPTLzndtmH.get()[0] = true;
      }

      List var15 = var14.features();
      if (var15.isEmpty()) {
         return null;
      }

      HashMap var16 = new HashMap();
      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();

      for (OsmBuildingFeature var20 : var15) {
         String var21 = var20.kind() == OsmBuildingKind.PART
            ? (var20.buildingId() != null ? "part:" + var20.buildingId() : "part:" + var20.featureId())
            : "footprint:" + var20.featureId();
         CXvnLxlRQw.NQiVeGvwVg var22 = rasterize(var20, var21, var1, var2, var3, var4, var7);
         if (var22 != null) {
            IntArrayList[] var23 = var16.computeIfAbsent(var21, var0 -> new IntArrayList[]{new IntArrayList(), new IntArrayList()});
            boolean var24 = var20.kind() != OsmBuildingKind.PART || TellusBuildingProfiles.minHeightBlocks(var20, var7) <= 0;

            for (int var28 : var22.cells()) {
               var23[1].add(var5[var28]);
               if (var24) {
                  var23[0].add(var5[var28]);
               }
            }

            (var20.kind() == OsmBuildingKind.PART ? var17 : var18).add(var22);
         }
      }

      if (var17.isEmpty() && var18.isEmpty()) {
         return null;
      }

      HashMap var29 = new HashMap();

      for (Entry var32 : var16.entrySet()) {
         IntArrayList var34 = !((IntArrayList[])var32.getValue())[0].isEmpty() ? ((IntArrayList[])var32.getValue())[0] : ((IntArrayList[])var32.getValue())[1];
         if (!var34.isEmpty()) {
            int[] var38 = var34.toIntArray();
            Arrays.sort(var38);
            var29.put((String)var32.getKey(), var38[var38.length >> 1]);
         }
      }

      CXvnLxlRQw.NZpJEZmBew[] var31 = new CXvnLxlRQw.NZpJEZmBew[var3 * var3];
      int[] var33 = new int[var3 * var3];
      Arrays.fill(var33, Integer.MAX_VALUE);

      for (CXvnLxlRQw.NQiVeGvwVg var39 : var17) {
         this.cover(var39, var29.getOrDefault(var39.groupId(), Integer.MIN_VALUE), null, var31, var9, var33, var1, var2, var6, var4, var7);
      }

      for (CXvnLxlRQw.NQiVeGvwVg var40 : var18) {
         this.cover(var40, var29.getOrDefault(var40.groupId(), Integer.MIN_VALUE), var33, var31, var9, null, var1, var2, var6, var4, var7);
      }

      for (CXvnLxlRQw.NZpJEZmBew var43 : var31) {
         if (var43 != null && var43.fuqSuPVYbE > 0) {
            return var31;
         }
      }

      return null;
   }

   private static CXvnLxlRQw.@Nullable NQiVeGvwVg rasterize(OsmBuildingFeature var0, String var1, int[] var2, int[] var3, int var4, int var5, double var6) {
      double var8 = EarthProjection.blocksPerDegree(var6);
      double var10 = Math.min(var2[0], var2[var4 - 1]);
      double var12 = Math.max(var2[0], var2[var4 - 1]);
      double var14 = Math.min(var3[0], var3[var4 - 1]);
      double var16 = Math.max(var3[0], var3[var4 - 1]);
      double var18 = var0.minBlockX(var8);
      double var20 = var0.maxBlockX(var8);
      double var22 = var0.minBlockZ(var6);
      double var24 = var0.maxBlockZ(var6);
      if (!(var20 < var10 - var5) && !(var18 > var12 + var5) && !(var24 < var14 - var5) && !(var22 > var16 + var5)) {
         int var26 = Mth.m_14045_((int)Math.floor((var18 - var10 - var5) / var5), 0, var4 - 1);
         int var27 = Mth.m_14045_((int)Math.floor((var20 - var10 + var5) / var5), 0, var4 - 1);
         int var28 = Mth.m_14045_((int)Math.floor((var22 - var14 - var5) / var5), 0, var4 - 1);
         int var29 = Mth.m_14045_((int)Math.floor((var24 - var14 + var5) / var5), 0, var4 - 1);
         int var30 = var27 - var26 + 1;
         int var31 = var29 - var28 + 1;
         boolean[] var32 = new boolean[Math.max(1, var30 * var31)];
         IntArrayList var33 = new IntArrayList();

         for (int var34 = var28; var34 <= var29; var34++) {
            for (int var35 = var26; var35 <= var27; var35++) {
               if (var0.containsWorld(var2[var35] + 0.5, var3[var34] + 0.5, var6)) {
                  var32[var35 - var26 + (var34 - var28) * var30] = true;
                  var33.add(var34 * var4 + var35);
               }
            }
         }

         return var33.isEmpty() ? null : new CXvnLxlRQw.NQiVeGvwVg(var0, var1, var4, var26, var28, var30, var31, var32, var33.toIntArray());
      } else {
         return null;
      }
   }

   private void cover(
      CXvnLxlRQw.NQiVeGvwVg var1,
      int var2,
      int @Nullable [] var3,
      CXvnLxlRQw.NZpJEZmBew[] var4,
      int[] var5,
      int @Nullable [] var6,
      int[] var7,
      int[] var8,
      @Nullable Holder<Biome>[] var9,
      int var10,
      double var11
   ) {
      if (var2 != Integer.MIN_VALUE) {
         OsmBuildingFeature var13 = var1.feature();
         int var14 = TellusBuildingProfiles.minHeightBlocks(var13, var11);
         int var15 = var2 + var14 + 1;
         BuildingProfile var16 = TellusBuildingProfiles.resolveProfile(var13, var11, biomeOf(var1, var7, var8, var9, var11), var11 == 1.0);
         int var17 = Math.max(var2 + TellusBuildingProfiles.heightBlocks(var13, var11), var15 + var16.floorCount() * var16.storeyHeightBlocks());
         int var18 = var17 + Math.max(var16.parapetHeight(), var16.roofRise());
         BuildingBlueprint var19 = TellusBuildingBlueprints.createExterior(
            var1.groupId(), var13, var16, this.generator.worldSeed(), var2, var15, var17, var18, var11
         );
         BuildingMaterialPalette var20 = TellusBuildingMaterials.resolvePalette(var19);
         int[] var21 = mgpgqwsvdx(var1);
         int var22 = var1.cells().length;
         int[] var23 = new int[var22];
         int[] var24 = new int[var22];
         int[] var25 = new int[Math.max(1, var1.width() * var1.height())];
         Arrays.fill(var24, Integer.MIN_VALUE);
         Arrays.fill(var25, -1);
         boolean var26 = var13.kind() != OsmBuildingKind.PART || var14 <= 0;
         int var27 = var7.length;

         for (int var28 = 0; var28 < var22; var28++) {
            int var29 = var1.cells()[var28];
            int var30 = mfgmxEEtkr(var1, var29);
            if (var30 >= 0 && var30 < var25.length) {
               var25[var30] = var28;
            }

            int var31 = var10 <= 1 ? Math.max(0, var21[var28]) : Math.max(0, var21[var28] * var10 + (var10 >> 1));
            var23[var28] = var31;
            int var32 = var19.roofTopY(var7[var29 % var27], var8[var29 / var27], var31);
            if (mvikNbngdD(var16.roofProfile()) && var21[var28] == 0) {
               var32 += var16.parapetHeight();
            }

            if (var3 != null) {
               var32 = BuildingPlacementSupport.capLowerColumnTopY(var15, var32, var3[var29]);
            }

            if (var32 >= var15) {
               var24[var28] = var32;
            }
         }

         for (int var42 = 0; var42 < var22; var42++) {
            int var43 = var24[var42];
            if (var43 >= var15) {
               int var44 = var1.cells()[var42];
               int var45 = var7[var44 % var27];
               int var46 = var8[var44 / var27];
               int var33 = var23[var42];
               CXvnLxlRQw.NZpJEZmBew var34 = var4[var44];
               if (var34 == null) {
                  var4[var44] = var34 = new CXvnLxlRQw.NZpJEZmBew();
               }

               int var35 = var19.highestActiveFloor(var33);
               int var36 = Math.max(var15, var19.roofBaseY(var33));
               int var37 = Math.min(var43, var36 - 1);
               if (var37 >= var15) {
                  mrGLhhFbgJ(var34, var19, var20, var33, var45, var46, var15, var37, var35, var10);
               }

               if (var43 >= var36) {
                  int var38 = mhITxVLhdz(var19, var33, var10, var35);
                  BlockState var39 = TellusBuildingMaterials.resolveLodRoofBlock(var19, var20, var38, var45, var46);
                  if (var43 > var36) {
                     var34.add(var36, var43 - 1, var39);
                  }

                  var34.add(var43, var43, this.mRfpdXmkMX(var1, var19, var20, var23, var21, var24, var25, var42, var45, var46, var10));
                  BlockState var40 = TellusBuildingMaterials.resolveLodRoofDetailBlock(var19, var20, var33, var45, var46);
                  if (var40 != null) {
                     int var41 = TellusBuildingMaterials.resolveLodRoofDetailHeight(var19, var33, var45, var46);
                     var34.add(var43 + 1, var43 + Math.max(1, var41), var40);
                  }
               }

               if (var26 && var15 - 1 > var5[var44]) {
                  var5[var44] = var15 - 1;
               }

               if (var6 != null) {
                  var6[var44] = Math.min(var6[var44], var15);
               }
            }
         }
      }
   }

   private static @Nullable Holder<Biome> biomeOf(CXvnLxlRQw.NQiVeGvwVg var0, int[] var1, int[] var2, @Nullable Holder<Biome>[] var3, double var4) {
      if (var3 != null && var0.cells().length != 0) {
         double[] var6 = var0.feature().centroidWorld(var4);
         int var7 = var0.cells()[0];
         double var8 = Double.POSITIVE_INFINITY;
         int var10 = var1.length;

         for (int var14 : var0.cells()) {
            double var15 = var1[var14 % var10] - var6[0];
            double var17 = var2[var14 / var10] - var6[1];
            double var19 = var15 * var15 + var17 * var17;
            if (var19 < var8) {
               var8 = var19;
               var7 = var14;
            }
         }

         return var7 >= 0 && var7 < var3.length ? var3[var7] : null;
      } else {
         return null;
      }
   }

   private static void mrGLhhFbgJ(
      CXvnLxlRQw.NZpJEZmBew var0, BuildingBlueprint var1, BuildingMaterialPalette var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9
   ) {
      if (var9 <= 1) {
         var0.add(var6, var6, var2.floor());

         for (int var19 = var6 + 1; var19 <= var7; var19++) {
            int var20 = var1.floorIndexAtY(var19);
            int var21 = var1.floorBottomY(var20);
            int var22 = Math.min(var7, var1.floorTopY(var20));
            var0.add(
               var19,
               var19,
               var1.isFacadeCell(var3, var20) ? TellusBuildingFacade.resolveFacadeBlock(var1, var2, var3, var4, var5, var20, var21, var22, var19) : var2.wall()
            );
         }
      } else {
         int var10 = Math.max(1, var8 + 1);
         int var11 = var9 <= 2 ? 16 : (var9 <= 4 ? 10 : 6);
         int var12 = Math.max(1, (var10 + var11 - 1) / var11);

         for (int var13 = 0; var13 <= var8; var13 += var12) {
            int var14 = Math.min(var8, var13 + var12 - 1);
            int var15 = Math.max(var6, var1.floorBottomY(var13));
            int var16 = Math.min(var7, var1.floorTopY(var14));
            if (var16 >= var15) {
               int var17 = var13 + var14 >>> 1;
               int var18 = mhITxVLhdz(var1, var3, var9, var17);
               var0.add(var15, var16, TellusBuildingMaterials.resolveLodFacadeBlock(var1, var2, var18, var4, var5, var17));
            }
         }
      }
   }

   private BlockState mRfpdXmkMX(
      CXvnLxlRQw.NQiVeGvwVg var1,
      BuildingBlueprint var2,
      BuildingMaterialPalette var3,
      int[] var4,
      int[] var5,
      int[] var6,
      int[] var7,
      int var8,
      int var9,
      int var10,
      int var11
   ) {
      int var12 = var4[var8];
      int var13 = var2.highestActiveFloor(var12);
      BlockState var14 = TellusBuildingMaterials.resolveLodRoofBlock(var2, var3, mhITxVLhdz(var2, var12, var11, var13), var9, var10);
      if (!mUnVuiJbcF(var2.profile().roofProfile())) {
         return var14;
      }

      Direction var15 = lowerNeighbour(var1, var2, var4, var5, var6, var7, var8, var9, var10);
      return var15 == null ? var14 : TellusBuildingMaterials.resolveRoofStairBlock(var3, var15.m_122424_());
   }

   private static @Nullable Direction lowerNeighbour(
      CXvnLxlRQw.NQiVeGvwVg var0, BuildingBlueprint var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8
   ) {
      int var9 = mfgmxEEtkr(var0, var0.cells()[var6]);
      if (var9 < 0) {
         return null;
      }

      int var10 = var9 % var0.width();
      int var11 = var9 / var0.width();
      Direction var12 = null;
      int var13 = 0;

      for (Direction var15 : Plane.HORIZONTAL) {
         int var16 = var10 + var15.m_122429_();
         int var17 = var11 + var15.m_122431_();
         if (var16 >= 0 && var16 < var0.width() && var17 >= 0 && var17 < var0.height()) {
            int var18 = var5[var16 + var17 * var0.width()];
            if (var18 >= 0 && var4[var18] != Integer.MIN_VALUE) {
               int var19 = var4[var6] - var4[var18];
               if (var19 > var13) {
                  var13 = var19;
                  var12 = var15;
               }
            }
         }
      }

      if (var13 > 0) {
         return var12;
      } else {
         return var3[var6] == 0 ? slopeLower(var1, var7, var8, var2[var6]) : null;
      }
   }

   private static @Nullable Direction slopeLower(BuildingBlueprint var0, int var1, int var2, int var3) {
      int var4 = var0.setbackForFloor(var0.highestActiveFloor(var3));
      int var5 = var0.minWorldX() + var4;
      int var6 = var0.maxWorldX() - var4;
      int var7 = var0.minWorldZ() + var4;
      int var8 = var0.maxWorldZ() - var4;
      double var9 = (var5 + var6) * 0.5;
      double var11 = (var7 + var8) * 0.5;

      return switch (var0.profile().roofProfile()) {
         case GABLED_X -> var2 <= var11 ? Direction.NORTH : Direction.SOUTH;
         case GABLED_Z -> var1 <= var9 ? Direction.WEST : Direction.EAST;
         case SKILLION -> var0.width() >= var0.depth() ? Direction.WEST : Direction.NORTH;
         case HIPPED, PYRAMIDAL -> {
            int var13 = Math.abs(var1 - var5);
            int var14 = Math.abs(var6 - var1);
            int var15 = Math.abs(var2 - var7);
            int var16 = Math.abs(var8 - var2);
            int var17 = Math.min(Math.min(var13, var14), Math.min(var15, var16));
            yield var17 == var13 ? Direction.WEST : (var17 == var14 ? Direction.EAST : (var17 == var15 ? Direction.NORTH : Direction.SOUTH));
         }
         default -> null;
      };
   }

   private static int mhITxVLhdz(BuildingBlueprint var0, int var1, int var2, int var3) {
      int var4 = var0.setbackForFloor(var3);
      return Math.abs(var1 - var4) <= Math.max(0, var2 >> 1) ? var4 : var1;
   }

   private static int mfgmxEEtkr(CXvnLxlRQw.NQiVeGvwVg var0, int var1) {
      int var2 = var1 % var0.lodSize() - var0.minGridX();
      int var3 = var1 / var0.lodSize() - var0.minGridZ();
      return var2 >= 0 && var2 < var0.width() && var3 >= 0 && var3 < var0.height() ? var2 + var3 * var0.width() : -1;
   }

   private static boolean mvikNbngdD(RoofProfile var0) {
      return var0 == RoofProfile.FLAT || var0 == RoofProfile.FLAT_PARAPET || var0 == RoofProfile.FLAT_CROWN || var0 == RoofProfile.FLAT_SKYLIGHT;
   }

   private static boolean mUnVuiJbcF(RoofProfile var0) {
      return var0 == RoofProfile.GABLED_X
         || var0 == RoofProfile.GABLED_Z
         || var0 == RoofProfile.HIPPED
         || var0 == RoofProfile.PYRAMIDAL
         || var0 == RoofProfile.SKILLION;
   }

   private static int[] mgpgqwsvdx(CXvnLxlRQw.NQiVeGvwVg var0) {
      int var1 = var0.width();
      int var2 = var0.height();
      int[] var3 = new int[var1 * var2];
      Arrays.fill(var3, Integer.MAX_VALUE);
      boolean[] var4 = var0.mask();
      ArrayDeque var5 = new ArrayDeque();

      for (int var6 = 0; var6 < var2; var6++) {
         for (int var7 = 0; var7 < var1; var7++) {
            int var8 = var7 + var6 * var1;
            if (var4[var8]
               && (
                  var7 == 0
                     || var7 == var1 - 1
                     || var6 == 0
                     || var6 == var2 - 1
                     || !var4[var8 - 1]
                     || !var4[var8 + 1]
                     || !var4[var8 - var1]
                     || !var4[var8 + var1]
               )) {
               var3[var8] = 0;
               var5.add(var8);
            }
         }
      }

      while (!var5.isEmpty()) {
         int var10 = (Integer)var5.removeFirst();
         int var12 = var10 % var1;
         int var14 = var10 / var1;
         int var9 = var3[var10] + 1;
         if (var12 > 0) {
            mXztHTsKEE(var4, var3, var5, var10 - 1, var9);
         }

         if (var12 + 1 < var1) {
            mXztHTsKEE(var4, var3, var5, var10 + 1, var9);
         }

         if (var14 > 0) {
            mXztHTsKEE(var4, var3, var5, var10 - var1, var9);
         }

         if (var14 + 1 < var2) {
            mXztHTsKEE(var4, var3, var5, var10 + var1, var9);
         }
      }

      int[] var11 = new int[var0.cells().length];

      for (int var13 = 0; var13 < var11.length; var13++) {
         int var15 = var0.cells()[var13];
         int var16 = var15 % var0.lodSize() - var0.minGridX() + (var15 / var0.lodSize() - var0.minGridZ()) * var1;
         var11[var13] = var16 >= 0 && var16 < var3.length && var3[var16] != Integer.MAX_VALUE ? var3[var16] : 0;
      }

      return var11;
   }

   private static void mXztHTsKEE(boolean[] var0, int[] var1, ArrayDeque<Integer> var2, int var3, int var4) {
      if (var0[var3] && var4 < var1[var3]) {
         var1[var3] = var4;
         var2.add(var3);
      }
   }

   private record NQiVeGvwVg(
      OsmBuildingFeature feature, String groupId, int lodSize, int minGridX, int minGridZ, int width, int height, boolean[] mask, int[] cells
   ) {
   }

   static final class NZpJEZmBew {
      int[] fNwdthdPfU = new int[2];
      int[] fDVuTcblVX = new int[2];
      BlockState[] fHxtVMYtBn = new BlockState[2];
      int fuqSuPVYbE;

      void add(int var1, int var2, @Nullable BlockState var3) {
         if (var3 != null && var2 >= var1) {
            int var4 = var1;
            int var5 = var2;
            int var6 = this.fuqSuPVYbE;

            for (int var7 = 0; var7 < this.fuqSuPVYbE; var7++) {
               if (var5 + 1 < this.fNwdthdPfU[var7]) {
                  var6 = var7;
                  break;
               }

               if (this.fHxtVMYtBn[var7] == var3 && var4 <= this.fDVuTcblVX[var7] + 1 && var5 + 1 >= this.fNwdthdPfU[var7]) {
                  var4 = Math.min(var4, this.fNwdthdPfU[var7]);
                  var5 = Math.max(var5, this.fDVuTcblVX[var7]);
                  this.mDBmRACWxy(var7--);
                  var6 = var7 + 1;
               }
            }

            if (this.fuqSuPVYbE + 1 > this.fNwdthdPfU.length) {
               int var8 = Math.max(this.fuqSuPVYbE + 1, this.fNwdthdPfU.length << 1);
               this.fNwdthdPfU = Arrays.copyOf(this.fNwdthdPfU, var8);
               this.fDVuTcblVX = Arrays.copyOf(this.fDVuTcblVX, var8);
               this.fHxtVMYtBn = Arrays.copyOf(this.fHxtVMYtBn, var8);
            }

            if (var6 < this.fuqSuPVYbE) {
               System.arraycopy(this.fNwdthdPfU, var6, this.fNwdthdPfU, var6 + 1, this.fuqSuPVYbE - var6);
               System.arraycopy(this.fDVuTcblVX, var6, this.fDVuTcblVX, var6 + 1, this.fuqSuPVYbE - var6);
               System.arraycopy(this.fHxtVMYtBn, var6, this.fHxtVMYtBn, var6 + 1, this.fuqSuPVYbE - var6);
            }

            this.fNwdthdPfU[var6] = var4;
            this.fDVuTcblVX[var6] = var5;
            this.fHxtVMYtBn[var6] = var3;
            this.fuqSuPVYbE++;
         }
      }

      private void mDBmRACWxy(int var1) {
         if (var1 + 1 < this.fuqSuPVYbE) {
            System.arraycopy(this.fNwdthdPfU, var1 + 1, this.fNwdthdPfU, var1, this.fuqSuPVYbE - var1 - 1);
            System.arraycopy(this.fDVuTcblVX, var1 + 1, this.fDVuTcblVX, var1, this.fuqSuPVYbE - var1 - 1);
            System.arraycopy(this.fHxtVMYtBn, var1 + 1, this.fHxtVMYtBn, var1, this.fuqSuPVYbE - var1 - 1);
         }

         this.fuqSuPVYbE--;
      }
   }

   record NqrVoTeIAR(@Nullable BlockState[] road, CXvnLxlRQw.@Nullable NZpJEZmBew[] buildings, int[] flattened) {
   }
}
