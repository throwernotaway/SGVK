package mobius.sgvulkanite.pd4f252d9;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import mobius.seedgen.p3e22e553.CSguGGThgt;
import mobius.seedgen.p3e22e553.CSguGGThgt.NRdwrsPYnI;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.p9defe60e.CHfMxHHZMX;
import mobius.sgvulkanite.p9defe60e.ChVQZCTouP;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import mobius.sgvulkanite.pf1225590.CUjChIViAv;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.Nullable;

public final class CaqYRvzONI {
   private static final int fcUlXIutla = 5;
   private static final int fqRDHrEMNU = 48;
   private static final int foHsiMKvJg = 8;

   private CaqYRvzONI() {
   }

   public static List<CaqYRvzONI.Line> run(ServerLevel var0, ExecutorService var1, ChVQZCTouP var2, CNFwdzIlkO var3, CvxQqsAFwj var4, int var5, int var6) {
      ChunkGeneratorStructureState var7 = var0.getChunkSource().getGeneratorState();
      CJhtKGBxko var8 = new CJhtKGBxko(var0, var1);
      NRdwrsPYnI.waitForLayout(true);

      try {
         return mSXNUXSpgE(var0, var7, var8, var2, var3, var4, var5, var6);
      } finally {
         NRdwrsPYnI.waitForLayout(false);
         NRdwrsPYnI.onlySet(null);
      }
   }

   private static List<CaqYRvzONI.Line> mSXNUXSpgE(
      ServerLevel var0, ChunkGeneratorStructureState var1, CJhtKGBxko var2, ChVQZCTouP var3, CNFwdzIlkO var4, CvxQqsAFwj var5, int var6, int var7
   ) {
      ArrayList var8 = new ArrayList();

      for (Holder var10 : var1.possibleStructureSets()) {
         if (Thread.currentThread().isInterrupted()) {
            break;
         }

         String var11 = var10.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?");
         boolean var12 = ((StructureSet)var10.value())
            .structures()
            .stream()
            .anyMatch(var0x -> var0x.structure().unwrapKey().map(var0xx -> !"minecraft".equals(var0xx.identifier().getNamespace())).orElse(true));
         String var13 = System.getProperty("sgvulkanite.checkonly");
         if ((var12 || CSguGGThgt.fromDefinitions(var11))
            && (var13 == null || List.of(var13.split(",")).contains(var11))
            && !CSguGGThgt.underground((StructureSet)var10.value(), var0.dimensionType().hasCeiling())) {
            long var14 = System.nanoTime();

            try {
               NRdwrsPYnI.onlySet(var11);
               var8.add(mMKYKYAlpc(var0, var1, var2, var11, (StructureSet)var10.value(), var3, var4, var5, var6, var7));
            } catch (RuntimeException | LinkageError var17) {
               var8.add(new CaqYRvzONI.Line(var11, "?", 0, 0, 0, "threw: " + var17));
            }

            Multiplayer.LOGGER
               .info(
                  "SGVK D0192 {} {} {}",
                  new Object[]{var0.dimension().identifier(), ((CaqYRvzONI.Line)var8.getLast()).text(), (System.nanoTime() - var14) / 1000000L}
               );
         }
      }

      return var8;
   }

   private static CaqYRvzONI.Line mMKYKYAlpc(
      ServerLevel var0,
      ChunkGeneratorStructureState var1,
      CJhtKGBxko var2,
      String var3,
      StructureSet var4,
      ChVQZCTouP var5,
      CNFwdzIlkO var6,
      CvxQqsAFwj var7,
      int var8,
      int var9
   ) {
      StructurePlacement var10 = var4.placement();
      ChunkGenerator var11 = var0.getChunkSource().getGenerator();
      Sampler var12 = CwNwAzyQpf.mrkrzahnkA(var0.getChunkSource().randomState());
      Predicate var13 = var4x -> {
         int var5x = var4x.getMiddleBlockX();
         int var6x = var4x.getMiddleBlockZ();
         int var7x = CHfMxHHZMX.mlkrJPnbnK(var11, var5x, var6x, Types.WORLD_SURFACE_WG, var0, var0.getChunkSource().randomState());
         if (var7x <= var0.getMinY() + 1) {
            return false;
         }

         Holder var8x = var11.getBiomeSource()
            .createResolver(var12)
            .getNoiseBiome(QuartPos.fromBlock(var5x), QuartPos.fromBlock(Math.min(var7x, var0.getMaxY() - 1)), QuartPos.fromBlock(var6x));
         return var4.structures().stream().anyMatch(var1xx -> ((Structure)var1xx.structure().value()).biomes().contains(var8x));
      };
      RandomState var14 = var0.getChunkSource().randomState();
      Predicate var15 = var4x -> var4.structures()
         .stream()
         .anyMatch(
            var4xx -> {
               try {
                  return ((Structure)var4xx.structure().value())
                     .generate(
                        var4xx.structure(),
                        var0.dimension(),
                        var0.registryAccess(),
                        var11,
                        var11.getBiomeSource(),
                        CwNwAzyQpf.mrkrzahnkA(var14),
                        var14,
                        var0.getServer().getStructureTemplateManager(),
                        var0.getSeed(),
                        var4x,
                        0,
                        var0,
                        ((Structure)var4xx.structure().value()).biomes()::contains
                     )
                     .isValid();
               } catch (RuntimeException | LinkageError var6x) {
                  return false;
               }
            }
         );
      ArrayList var16 = new ArrayList();
      int var17 = 0;
      if (var10 instanceof RandomSpreadStructurePlacement var18) {
         int var19 = Math.max(1, var18.spacing());

         for (int var20 = 0; var20 <= 48 && var16.size() < 6 && var17 < 400; var20++) {
            for (int var21 = -var20; var21 <= var20; var21++) {
               for (int var22 = -var20; var22 <= var20; var22++) {
                  if (Math.max(Math.abs(var21), Math.abs(var22)) == var20) {
                     ChunkPos var23 = var18.getPotentialStructureChunk(var1.getLevelSeed(), var21 * var19, var22 * var19);
                     if (var16.size() < 6 && var10.isStructureChunk(var1, var23.x(), var23.z()) && var13.test(var23)) {
                        var17++;
                        if (var15.test(var23)) {
                           var16.add(var23);
                        }
                     }
                  }
               }
            }
         }
      } else {
         for (int var63 = 0; var63 <= 64 && var16.size() < 6 && var17 < 400; var63++) {
            for (int var65 = -var63; var65 <= var63; var65++) {
               for (int var67 = -var63; var67 <= var63; var67++) {
                  ChunkPos var69 = new ChunkPos(var65 * 4, var67 * 4);
                  if (var16.size() < 6
                     && Math.max(Math.abs(var65), Math.abs(var67)) == var63
                     && var10.isStructureChunk(var1, var69.x(), var69.z())
                     && var13.test(var69)) {
                     var17++;
                     if (var15.test(var69)) {
                        var16.add(var69);
                     }
                  }
               }
            }
         }
      }

      int var62 = 0;

      for (ChunkPos var66 : var16) {
         if (var62++ >= 6) {
            break;
         }

         int var68 = var66.x() - 2;
         int var70 = var66.z() - 2;
         List var71 = var2.moYSuYHfGG(var68, var70, 5);
         Long2ObjectOpenHashMap var24 = (Long2ObjectOpenHashMap)var71.get(0);
         Long2ObjectOpenHashMap var25 = (Long2ObjectOpenHashMap)var71.get(1);
         ProtoChunk var26 = (ProtoChunk)var24.get(ChunkPos.pack(var66.x(), var66.z()));
         StructureStart var27 = var26 == null
            ? null
            : var26.getAllStarts()
               .values()
               .stream()
               .filter(
                  var1x -> var1x.isValid()
                     && var1x.getStructure() != null
                     && var4.structures().stream().anyMatch(var1xx -> var1xx.structure().value() == var1x.getStructure())
               )
               .findFirst()
               .orElse(null);
         if (var27 != null) {
            CaqYRvzONI.Footprint var28 = footprint(var0, var27, var2.mtbbmuZCbd());
            String var29 = var0.registryAccess().lookupOrThrow(Registries.STRUCTURE).getKey(var27.getStructure()) + "";
            BoundingBox var30 = var27.getBoundingBox();
            int var31 = Math.max(var30.minX(), var68 << 4);
            int var32 = Math.min(var30.maxX(), (var68 + 5 << 4) - 1);
            int var33 = Math.max(var30.minZ(), var70 << 4);
            int var34 = Math.min(var30.maxZ(), (var70 + 5 << 4) - 1);
            int var35 = var28 == null ? var0.getMinY() : Math.max(var30.minY(), var0.getMinY());
            int var36 = var28 == null ? var0.getMaxY() : Math.min(var30.maxY(), var0.getMaxY());
            int var37 = 0;
            int var38 = 0;
            Long2IntOpenHashMap var39 = new Long2IntOpenHashMap();
            int var40 = 0;
            int var41 = 0;
            ArrayList var42 = new ArrayList();
            MutableBlockPos var43 = new MutableBlockPos();
            ArrayList var44 = new ArrayList();
            ArrayList var45 = new ArrayList();
            Long2ObjectOpenHashMap var46 = new Long2ObjectOpenHashMap();
            long var47 = 0L;

            for (int var49 = Math.floorDiv(var33 - 8, 32); var49 * 32 <= var34 + 8; var49++) {
               for (int var50 = Math.floorDiv(var31 - 8, 32); var50 * 32 <= var32 + 8; var50++) {
                  long var51 = System.nanoTime();
                  CmsamUmyQE var53 = new CmsamUmyQE();
                  var53.mNczZFpMVv(CuwVFBfMMU.mFoFIpMatv(0, var50, var49), var8, var9);
                  var5.generate(var53, var6, var7);
                  var53.finish();
                  var47 += System.nanoTime() - var51;
                  var46.put(ChunkPos.pack(var50, var49), var53);
               }
            }

            for (int var72 = Math.floorDiv(var33, 32); var72 * 32 <= var34; var72++) {
               for (int var73 = Math.floorDiv(var31, 32); var73 * 32 <= var32; var73++) {
                  CmsamUmyQE var74 = (CmsamUmyQE)var46.get(ChunkPos.pack(var73, var72));

                  for (int var52 = Math.max(var31, var73 * 32); var52 <= Math.min(var32, var73 * 32 + 31); var52++) {
                     for (int var75 = Math.max(var33, var72 * 32); var75 <= Math.min(var34, var72 * 32 + 31); var75++) {
                        ProtoChunk var54 = (ProtoChunk)var24.get(ChunkPos.pack(var52 >> 4, var75 >> 4));
                        if (var54 != null) {
                           int var55 = var74.mhypWPXUdW(var52, var75);

                           for (int var56 = var35; var56 <= var36; var56++) {
                              BlockState var57 = var54.getBlockState(var43.set(var52, var56, var75));
                              ProtoChunk var58 = (ProtoChunk)var25.get(ChunkPos.pack(var52 >> 4, var75 >> 4));
                              boolean var59 = var57.getBlock() instanceof LiquidBlock;
                              if (!var57.isAir()
                                 && (var58 == null || !var57.equals(var58.getBlockState(var43)))
                                 && (
                                    var59
                                       ? var28 != null && var28.has(var52, var56, var75)
                                       : var57.is(BlockTags.BLOCKS_MOTION) && (var28 == null || var28.has(var52, var56, var75))
                                 )) {
                                 if (!seen(var24, var39, var0, var52, var56, var75)) {
                                    var38++;
                                 } else {
                                    var37++;
                                    Block var60 = var57.getBlock();
                                    Block var61 = blockAt(var74, var6, var55, var56);
                                    if (var61 == var60) {
                                       var40++;
                                       var41++;
                                    } else if (blockAt(var74, var6, var55, var56 - 1) != var60 && blockAt(var74, var6, var55, var56 + 1) != var60) {
                                       if (var42.size() < 6 && var37 % 97 == 0) {
                                          var42.add(
                                             String.format(
                                                Locale.ROOT, "%d %d %d %s, fast %s", var52, var56, var75, name(var60), mJaOtfysbu(var74, var6, var55, var56)
                                             )
                                          );
                                       }

                                       if (var44.size() < 1500) {
                                          var44.add(new int[]{var52, var56, var75});
                                          var45.add(var60);
                                       }
                                    } else {
                                       var41++;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var37 == 0 && var38 > 0) {
               return new CaqYRvzONI.Line(var3, var29, 0, 0, 0, "underground, none of its " + var38 + " blocks seen");
            }

            return new CaqYRvzONI.Line(
               var3,
               var29,
               var37,
               var40,
               var41,
               "fast tiles "
                  + var47 / 1000000L
                  + " ms"
                  + (var38 > 0 ? ", " + var38 + " blocks of it hidden" : "")
                  + (var62 > 1 ? ", " + (var62 - 1) + " places w/o a start before" : "")
                  + (
                     var37 > 0 && var41 * 10 < var37 * 7
                        ? ", pieces "
                           + var27.getPieces().size()
                           + " ("
                           + var27.getPieces().stream().map(var0x -> var0x.getClass().getSimpleName()).distinct().toList()
                           + "), "
                           + mxhZNRFvdp(var46, var6, var44, var45)
                           + ", e.g. "
                           + var42
                        : ""
                  )
            );
         }
      }

      return new CaqYRvzONI.Line(
         var3,
         "?",
         0,
         0,
         0,
         var17 == 0
            ? "its placement offered no start near the middle"
            : (
               var16.isEmpty()
                  ? "its own start code started in none of the " + var17 + " places its placement and biomes offered"
                  : "no start in the " + Math.min(var62, var16.size()) + " places its own start code started in, for real"
            )
      );
   }

   private static CaqYRvzONI.@Nullable Footprint footprint(ServerLevel var0, StructureStart var1, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var2) {
      CaqYRvzONI.Footprint var3 = new CaqYRvzONI.Footprint(new LongOpenHashSet(), new Long2ObjectOpenHashMap(), var2);
      RegistryOps var4 = var0.registryAccess().createSerializationContext(JsonOps.INSTANCE);

      for (StructurePiece var6 : var1.getPieces()) {
         if (!(var6 instanceof PoolElementStructurePiece var7) || !(var7.getElement() instanceof SinglePoolElement var8)) {
            return null;
         }

         JsonElement var23 = (JsonElement)SinglePoolElement.CODEC.codec().encodeStart(var4, var8).result().orElse(null);
         JsonElement var10 = var23 != null && var23.isJsonObject() ? var23.getAsJsonObject().get("location") : null;
         Identifier var11 = var10 == null ? null : Identifier.tryParse(var10.getAsString());
         StructureTemplate var12 = var11 == null ? null : (StructureTemplate)var0.getServer().getStructureTemplateManager().get(var11).orElse(null);
         if (var12 == null) {
            return null;
         }

         boolean var13 = var8.getProjection() == Projection.TERRAIN_MATCHING;
         BlockPos var14 = var7.getPosition();
         CompoundTag var15 = var12.save(new CompoundTag());
         ListTag var16 = var15.contains("palette") ? var15.getListOrEmpty("palette") : var15.getListOrEmpty("palettes").getListOrEmpty(0);
         ListTag var17 = var15.getListOrEmpty("blocks");

         for (int var18 = 0; var18 < var17.size(); var18++) {
            CompoundTag var19 = var17.getCompoundOrEmpty(var18);
            ListTag var20 = var19.getListOrEmpty("pos");
            String var21 = var16.getCompoundOrEmpty(var19.getIntOr("state", 0)).getStringOr("Name", "minecraft:air");
            if (var20.size() >= 3 && !var21.endsWith("air") && !var21.equals("minecraft:structure_void")) {
               BlockPos var22 = StructureTemplate.transform(
                     new BlockPos(var20.getIntOr(0, 0), var20.getIntOr(1, 0), var20.getIntOr(2, 0)), Mirror.NONE, var7.getRotation(), BlockPos.ZERO
                  )
                  .offset(var14);
               if (var13) {
                  ((IntOpenHashSet)var3.columns().computeIfAbsent(ChunkPos.pack(var22.getX(), var22.getZ()), var0x -> new IntOpenHashSet()))
                     .add(var20.getIntOr(1, 0));
               } else {
                  var3.blocks().add(var22.asLong());
               }
            }
         }
      }

      return var3;
   }

   private static boolean seen(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1, ServerLevel var2, int var3, int var4, int var5) {
      if (var2.dimensionType().hasCeiling()) {
         int[][] var6 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
         MutableBlockPos var7 = new MutableBlockPos();

         for (int[] var11 : var6) {
            ProtoChunk var12 = (ProtoChunk)var0.get(ChunkPos.pack(var3 + var11[0] >> 4, var5 + var11[2] >> 4));
            if (var12 != null && !var12.getBlockState(var7.set(var3 + var11[0], var4 + var11[1], var5 + var11[2])).is(BlockTags.BLOCKS_MOTION)) {
               return true;
            }
         }

         return false;
      } else {
         return var4 >= top(var0, var1, var2, var3, var5, true) - 1
            || var4 >= top(var0, var1, var2, var3 + 1, var5, true)
            || var4 >= top(var0, var1, var2, var3 - 1, var5, true)
            || var4 >= top(var0, var1, var2, var3, var5 + 1, true)
            || var4 >= top(var0, var1, var2, var3, var5 - 1, true)
            || var4 <= top(var0, var1, var2, var3, var5, false) + 1
            || var4 <= top(var0, var1, var2, var3 + 1, var5, false)
            || var4 <= top(var0, var1, var2, var3 - 1, var5, false)
            || var4 <= top(var0, var1, var2, var3, var5 + 1, false)
            || var4 <= top(var0, var1, var2, var3, var5 - 1, false);
      }
   }

   private static int top(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1, ServerLevel var2, int var3, int var4, boolean var5) {
      long var6 = ChunkPos.pack(var3, var4) * 2L + (var5 ? 1 : 0);
      if (var1.containsKey(var6)) {
         return var1.get(var6);
      }

      ProtoChunk var8 = (ProtoChunk)var0.get(ChunkPos.pack(var3 >> 4, var4 >> 4));
      int var9 = var5 ? var2.getMinY() : var2.getMaxY();
      if (var8 != null) {
         MutableBlockPos var10 = new MutableBlockPos();

         for (int var11 = 0; var11 < var2.getHeight(); var11++) {
            int var12 = var5 ? var2.getMaxY() - 1 - var11 : var2.getMinY() + var11;
            if (var8.getBlockState(var10.set(var3, var12, var4)).is(BlockTags.BLOCKS_MOTION)) {
               var9 = var12;
               break;
            }
         }
      }

      var1.put(var6, var9);
      return var9;
   }

   private static String mxhZNRFvdp(Long2ObjectOpenHashMap<CmsamUmyQE> var0, CNFwdzIlkO var1, List<int[]> var2, List<Block> var3) {
      if (var2.isEmpty()) {
         return "missed none";
      }

      int var4 = 0;
      int[] var5 = new int[]{0, 0, 0};

      for (int var6 = -8; var6 <= 8; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            for (int var8 = -8; var8 <= 8; var8++) {
               int var9 = 0;

               for (int var10 = 0; var10 < var2.size(); var10++) {
                  int[] var11 = (int[])var2.get(var10);
                  if (fastAt(var0, var1, var11[0] + var6, var11[1] + var8, var11[2] + var7) == var3.get(var10)) {
                     var9++;
                  }
               }

               if (var9 > var4) {
                  var4 = var9;
                  var5 = new int[]{var6, var8, var7};
               }
            }
         }
      }

      HashMap var12 = new HashMap();

      for (int var13 = 0; var13 < var2.size(); var13++) {
         int[] var15 = (int[])var2.get(var13);
         Block var16 = fastAt(var0, var1, var15[0], var15[1], var15[2]);
         var12.computeIfAbsent((Block)var3.get(var13), var0x -> new Object2IntOpenHashMap()).addTo(var16 == null ? "air" : name(var16), 1);
      }

      String var14 = var12.entrySet()
         .stream()
         .sorted(
            (var0x, var1x) -> Integer.compare(
               ((Object2IntOpenHashMap)var1x.getValue()).values().intStream().sum(), ((Object2IntOpenHashMap)var0x.getValue()).values().intStream().sum()
            )
         )
         .limit(4L)
         .map(
            var0x -> name((Block)var0x.getKey())
               + " "
               + ((Object2IntOpenHashMap)var0x.getValue()).values().intStream().sum()
               + " (fast "
               + ((Object2IntOpenHashMap)var0x.getValue())
                  .object2IntEntrySet()
                  .stream()
                  .sorted((var0xx, var1x) -> Integer.compare(var1x.getIntValue(), var0xx.getIntValue()))
                  .limit(2L)
                  .map(var0xx -> (String)var0xx.getKey() + " " + var0xx.getIntValue())
                  .collect(Collectors.joining(", "))
               + ")"
         )
         .collect(Collectors.joining(", "));
      return String.format(Locale.ROOT, "of the missed %.0f%% found shifted %d %d %d, missed %s", 100.0 * var4 / var2.size(), var5[0], var5[1], var5[2], var14);
   }

   private static @Nullable Block fastAt(Long2ObjectOpenHashMap<CmsamUmyQE> var0, CNFwdzIlkO var1, int var2, int var3, int var4) {
      CmsamUmyQE var5 = (CmsamUmyQE)var0.get(ChunkPos.pack(Math.floorDiv(var2, 32), Math.floorDiv(var4, 32)));
      return var5 == null ? null : blockAt(var5, var1, var5.mhypWPXUdW(var2, var4), var3);
   }

   private static String name(Block var0) {
      return BuiltInRegistries.BLOCK.getKey(var0).getPath();
   }

   private static String mJaOtfysbu(CmsamUmyQE var0, CNFwdzIlkO var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder();

      for (int var5 = var0.muodlpdBlO(var2); var5 < var0.mISYuSMBNI(var2); var5++) {
         if (var0.top(var5) > var3 - 6 && var0.mGABhJVvYP(var5) < var3 + 6) {
            BlockState var6 = var1.stateOf(var0.mkIMZiVylj(var5));
            var4.append(var4.isEmpty() ? "" : " ")
               .append(var0.mGABhJVvYP(var5))
               .append('-')
               .append(var0.top(var5))
               .append(' ')
               .append(var6 == null ? "?" : name(var6.getBlock()));
         }
      }

      return var4.isEmpty() ? "nothing near" : var4.toString();
   }

   private static @Nullable Block blockAt(CmsamUmyQE var0, CNFwdzIlkO var1, int var2, int var3) {
      for (int var4 = var0.muodlpdBlO(var2); var4 < var0.mISYuSMBNI(var2); var4++) {
         if (var0.mGABhJVvYP(var4) <= var3 && var3 < var0.top(var4)) {
            BlockState var5 = var1.stateOf(var0.mkIMZiVylj(var4));
            return var5 == null ? null : var5.getBlock();
         }
      }

      return null;
   }

   private record Footprint(LongOpenHashSet blocks, Long2ObjectOpenHashMap<IntOpenHashSet> columns, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> ground) {
      boolean has(int var1, int var2, int var3) {
         if (this.blocks.contains(BlockPos.asLong(var1, var2, var3))) {
            return true;
         }

         IntOpenHashSet var4 = (IntOpenHashSet)this.columns.get(ChunkPos.pack(var1, var3));
         CUjChIViAv.NWDunPDJjK var5 = var4 == null ? null : (CUjChIViAv.NWDunPDJjK)this.ground.get((long)var1 << 32 | var3 & 4294967295L);
         return var5 != null
            && var5.top() != Integer.MIN_VALUE
            && (var4.contains(var2 - var5.top()) || var4.contains(var2 - var5.top() - 1) || var4.contains(var2 - var5.top() + 1));
      }
   }

   public record Line(String set, String structure, int built, int drawn, int nearby, String note) {
      public String text() {
         return this.built == 0 && this.drawn == 0 && this.nearby == 0 && !this.note.isEmpty() && this.structure.equals("?")
            ? this.set + ": " + this.note
            : String.format(
               Locale.ROOT,
               "%s (%s): %d blocks built, %.0f%% drawn there, %.0f%% within a block%s",
               this.set,
               this.structure,
               this.built,
               this.built == 0 ? 0.0 : 100.0 * this.drawn / this.built,
               this.built == 0 ? 0.0 : 100.0 * this.nearby / this.built,
               this.note.isEmpty() ? "" : ", " + this.note
            );
      }
   }
}
