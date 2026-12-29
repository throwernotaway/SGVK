package mobius.sgvulkanite.p5c08d3e6;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import mobius.seedgen.core.J17;
import mobius.seedgen.pc67daf3f.CGhYUiugor;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p0be83a4f.CefDmIjmhc;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p3812cd76.CRzClcefCS;
import mobius.sgvulkanite.p3812cd76.CgTRNVKFMm;
import mobius.sgvulkanite.pe5bbb577.CWpydgVLix;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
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
import net.minecraft.world.level.levelgen.structure.pools.EmptyPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.FeaturePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.ListPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.Nullable;

public final class CSJdqLvVfN {
   private static final int fmPjTqwZFo = 5;
   private static final int fHaWExUDxU = 48;
   private static final int fbZOnZvJUB = 8;

   private CSJdqLvVfN() {
   }

   public static List<CSJdqLvVfN.Line> run(ServerLevel var0, ExecutorService var1, CgTRNVKFMm var2, CtsZTmlPsa var3, Cikeqxiaas var4, int var5, int var6) {
      ChunkGeneratorStructureState var7 = var0.m_7726_().m_255415_();
      CpfqMYBwHy var8 = new CpfqMYBwHy(var0, var1);
      CGhYUiugor.NpCoqGciQu.waitForLayout(true);

      try {
         return mvLzlzHLWk(var0, var7, var8, var2, var3, var4, var5, var6);
      } finally {
         CGhYUiugor.NpCoqGciQu.waitForLayout(false);
         CGhYUiugor.NpCoqGciQu.onlySet(null);
      }
   }

   private static List<CSJdqLvVfN.Line> mvLzlzHLWk(
      ServerLevel var0, ChunkGeneratorStructureState var1, CpfqMYBwHy var2, CgTRNVKFMm var3, CtsZTmlPsa var4, Cikeqxiaas var5, int var6, int var7
   ) {
      ArrayList var8 = new ArrayList();

      for (Holder var10 : var1.m_255252_()) {
         if (Thread.currentThread().isInterrupted()) {
            break;
         }

         String var11 = var10.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("?");
         boolean var12 = ((StructureSet)var10.m_203334_())
            .f_210003_()
            .stream()
            .anyMatch(var0x -> var0x.f_210026_().m_203543_().map(var0xx -> !"minecraft".equals(var0xx.m_135782_().m_135827_())).orElse(true));
         String var13 = System.getProperty("sgvulkanite.checkonly");
         if ((var12 || CGhYUiugor.fromDefinitions(var11))
            && (var13 == null || List.of(var13.split(",")).contains(var11))
            && !CGhYUiugor.underground((StructureSet)var10.m_203334_(), var0.m_6042_().f_63856_())) {
            long var14 = System.nanoTime();

            try {
               CGhYUiugor.NpCoqGciQu.onlySet(var11);
               var8.add(maHCQmXpvR(var0, var1, var2, var11, (StructureSet)var10.m_203334_(), var3, var4, var5, var6, var7));
            } catch (RuntimeException | LinkageError var17) {
               var8.add(new CSJdqLvVfN.Line(var11, "?", 0, 0, 0, "threw: " + var17));
            }

            Multiplayer.LOGGER
               .info("SGVK D0197 {} {} {}", new Object[]{var0.m_46472_().m_135782_(), J17.last(var8).text(), (System.nanoTime() - var14) / 1000000L});
         }
      }

      return var8;
   }

   private static CSJdqLvVfN.Line maHCQmXpvR(
      ServerLevel var0,
      ChunkGeneratorStructureState var1,
      CpfqMYBwHy var2,
      String var3,
      StructureSet var4,
      CgTRNVKFMm var5,
      CtsZTmlPsa var6,
      Cikeqxiaas var7,
      int var8,
      int var9
   ) {
      StructurePlacement var10 = var4.f_210004_();
      ChunkGenerator var11 = var0.m_7726_().m_8481_();
      Sampler var12 = var0.m_7726_().m_214994_().m_224579_();
      Predicate var13 = var4x -> {
         int var5x = var4x.m_151390_();
         int var6x = var4x.m_151393_();
         int var7x = CRzClcefCS.mFFRfJjUYB(var11, var5x, var6x, Types.WORLD_SURFACE_WG, var0, var0.m_7726_().m_214994_());
         if (var7x <= var0.m_141937_() + 1) {
            return false;
         }

         Holder var8x = var11.m_62218_()
            .m_203407_(QuartPos.m_175400_(var5x), QuartPos.m_175400_(Math.min(var7x, var0.m_151558_() - 1 - 1)), QuartPos.m_175400_(var6x), var12);
         return var4.f_210003_().stream().anyMatch(var1xx -> ((Structure)var1xx.f_210026_().m_203334_()).m_226559_().m_203333_(var8x));
      };
      RandomState var14 = var0.m_7726_().m_214994_();
      Predicate var15 = var4x -> var4.f_210003_()
         .stream()
         .anyMatch(
            var4xx -> {
               try {
                  return ((Structure)var4xx.f_210026_().m_203334_())
                     .m_226596_(
                        var0.m_9598_(),
                        var11,
                        var11.m_62218_(),
                        var14,
                        var0.m_215082_(),
                        var0.m_7328_(),
                        var4x,
                        0,
                        var0,
                        ((Structure)var4xx.f_210026_().m_203334_()).m_226559_()::m_203333_
                     )
                     .m_73603_();
               } catch (RuntimeException | LinkageError var6x) {
                  return false;
               }
            }
         );
      ArrayList var16 = new ArrayList();
      int var17 = 0;
      if (var10 instanceof RandomSpreadStructurePlacement var18) {
         int var19 = Math.max(1, var18.m_205003_());

         for (int var20 = 0; var20 <= 48 && var16.size() < 6 && var17 < 400; var20++) {
            for (int var21 = -var20; var21 <= var20; var21++) {
               for (int var22 = -var20; var22 <= var20; var22++) {
                  if (Math.max(Math.abs(var21), Math.abs(var22)) == var20) {
                     ChunkPos var23 = var18.m_227008_(var1.m_254887_(), var21 * var19, var22 * var19);
                     if (var16.size() < 6 && var10.m_255071_(var1, var23.f_45578_, var23.f_45579_) && var13.test(var23)) {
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
                     && var10.m_255071_(var1, var69.f_45578_, var69.f_45579_)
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

         int var68 = var66.f_45578_ - 2;
         int var70 = var66.f_45579_ - 2;
         List var71 = var2.mQVNTZcsAb(var68, var70, 5);
         Long2ObjectOpenHashMap var24 = (Long2ObjectOpenHashMap)var71.get(0);
         Long2ObjectOpenHashMap var25 = (Long2ObjectOpenHashMap)var71.get(1);
         ProtoChunk var26 = (ProtoChunk)var24.get(ChunkPos.m_45589_(var66.f_45578_, var66.f_45579_));
         StructureStart var27 = var26 == null
            ? null
            : var26.m_6633_()
               .values()
               .stream()
               .filter(
                  var1x -> var1x.m_73603_()
                     && var1x.m_226861_() != null
                     && var4.f_210003_().stream().anyMatch(var1xx -> var1xx.f_210026_().m_203334_() == var1x.m_226861_())
               )
               .findFirst()
               .orElse(null);
         if (var27 != null) {
            CSJdqLvVfN.Footprint var28 = footprint(var0, var27, var2.mtsGPBiycm());
            String var29 = var0.m_9598_().m_175515_(Registries.f_256944_).m_7981_(var27.m_226861_()) + "";
            BoundingBox var30 = var27.m_73601_();
            int var31 = Math.max(var30.m_162395_(), var68 << 4);
            int var32 = Math.min(var30.m_162399_(), (var68 + 5 << 4) - 1);
            int var33 = Math.max(var30.m_162398_(), var70 << 4);
            int var34 = Math.min(var30.m_162401_(), (var70 + 5 << 4) - 1);
            int var35 = var28 == null ? var0.m_141937_() : Math.max(var30.m_162396_(), var0.m_141937_());
            int var36 = var28 == null ? var0.m_151558_() - 1 : Math.min(var30.m_162400_(), var0.m_151558_() - 1);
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
                  CwXxShgCBY var53 = new CwXxShgCBY();
                  var53.mIYjgfrnRh(CqDxvKXvBA.mBcaepbyik(0, var50, var49), var8, var9);
                  var5.generate(var53, var6, var7);
                  var53.finish();
                  var47 += System.nanoTime() - var51;
                  var46.put(ChunkPos.m_45589_(var50, var49), var53);
               }
            }

            for (int var72 = Math.floorDiv(var33, 32); var72 * 32 <= var34; var72++) {
               for (int var73 = Math.floorDiv(var31, 32); var73 * 32 <= var32; var73++) {
                  CwXxShgCBY var74 = (CwXxShgCBY)var46.get(ChunkPos.m_45589_(var73, var72));

                  for (int var52 = Math.max(var31, var73 * 32); var52 <= Math.min(var32, var73 * 32 + 31); var52++) {
                     for (int var75 = Math.max(var33, var72 * 32); var75 <= Math.min(var34, var72 * 32 + 31); var75++) {
                        ProtoChunk var54 = (ProtoChunk)var24.get(ChunkPos.m_45589_(var52 >> 4, var75 >> 4));
                        if (var54 != null) {
                           int var55 = var74.mWSzykpBsJ(var52, var75);

                           for (int var56 = var35; var56 <= var36; var56++) {
                              BlockState var57 = var54.m_8055_(var43.m_122178_(var52, var56, var75));
                              ProtoChunk var58 = (ProtoChunk)var25.get(ChunkPos.m_45589_(var52 >> 4, var75 >> 4));
                              boolean var59 = var57.m_60734_() instanceof LiquidBlock;
                              if (!var57.m_60795_()
                                 && (var58 == null || !var57.equals(var58.m_8055_(var43)))
                                 && (
                                    var59
                                       ? var28 != null && var28.has(var52, var56, var75)
                                       : var57.m_280555_() && (var28 == null || var28.has(var52, var56, var75))
                                 )) {
                                 if (!mygiWsrsep(var24, var39, var0, var52, var56, var75)) {
                                    var38++;
                                 } else {
                                    var37++;
                                    Block var60 = var57.m_60734_();
                                    Block var61 = blockAt(var74, var6, var55, var56);
                                    if (var61 == var60) {
                                       var40++;
                                       var41++;
                                    } else if (blockAt(var74, var6, var55, var56 - 1) != var60 && blockAt(var74, var6, var55, var56 + 1) != var60) {
                                       if (var42.size() < 6 && var37 % 97 == 0) {
                                          var42.add(
                                             String.format(
                                                Locale.ROOT, "%d %d %d %s, fast %s", var52, var56, var75, name(var60), mfORqyffFK(var74, var6, var55, var56)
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
               return new CSJdqLvVfN.Line(var3, var29, 0, 0, 0, "underground, none of its " + var38 + " blocks seen");
            }

            return new CSJdqLvVfN.Line(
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
                           + var27.m_73602_().size()
                           + " ("
                           + var27.m_73602_().stream().map(var0x -> var0x.getClass().getSimpleName()).distinct().toList()
                           + "), "
                           + meUWvFtlYW(var46, var6, var44, var45)
                           + ", e.g. "
                           + var42
                        : ""
                  )
            );
         }
      }

      return new CSJdqLvVfN.Line(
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

   private static CSJdqLvVfN.@Nullable Footprint footprint(ServerLevel var0, StructureStart var1, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var2) {
      CSJdqLvVfN.Footprint var3 = new CSJdqLvVfN.Footprint(new LongOpenHashSet(), new Long2ObjectOpenHashMap(), var2);
      RegistryOps var4 = RegistryOps.m_255058_(JsonOps.INSTANCE, var0.m_9598_());

      for (StructurePiece var6 : var1.m_73602_()) {
         if (!(var6 instanceof PoolElementStructurePiece var7)) {
            return null;
         }

         ArrayList var8 = new ArrayList();
         if (!mSuPxkdNck(var7.m_209918_(), var8)) {
            return null;
         }

         for (SinglePoolElement var10 : var8) {
            JsonElement var11 = (JsonElement)SinglePoolElement.f_210410_.encodeStart(var4, var10).result().orElse(null);
            JsonElement var12 = var11 != null && var11.isJsonObject() ? var11.getAsJsonObject().get("location") : null;
            ResourceLocation var13 = var12 == null ? null : ResourceLocation.m_135820_(var12.getAsString());
            StructureTemplate var14 = var13 == null ? null : (StructureTemplate)var0.m_215082_().m_230407_(var13).orElse(null);
            if (var14 == null) {
               return null;
            }

            boolean var15 = var10.m_210539_() == Projection.TERRAIN_MATCHING;
            BlockPos var16 = var7.m_72646_();
            CompoundTag var17 = var14.m_74618_(new CompoundTag());
            ListTag var18 = var17.m_128441_("palette") ? CWpydgVLix.list(var17, "palette") : CWpydgVLix.list(CWpydgVLix.list(var17, "palettes"), 0);
            ListTag var19 = CWpydgVLix.list(var17, "blocks");

            for (int var20 = 0; var20 < var19.size(); var20++) {
               CompoundTag var21 = var19.m_128728_(var20);
               ListTag var22 = CWpydgVLix.list(var21, "pos");
               String var23 = CWpydgVLix.mnLQalZwEB(var18.m_128728_(var21.m_128451_("state")), "Name").orElse("minecraft:air");
               if (var22.size() >= 3 && !var23.endsWith("air") && !var23.equals("minecraft:structure_void")) {
                  BlockPos var24 = StructureTemplate.m_74593_(
                        new BlockPos(var22.m_128763_(0), var22.m_128763_(1), var22.m_128763_(2)), Mirror.NONE, var7.m_6830_(), BlockPos.f_121853_
                     )
                     .m_121955_(var16);
                  if (var15) {
                     ((IntOpenHashSet)var3.columns().computeIfAbsent(ChunkPos.m_45589_(var24.m_123341_(), var24.m_123343_()), var0x -> new IntOpenHashSet()))
                        .add(var22.m_128763_(1));
                  } else {
                     var3.blocks().add(var24.m_121878_());
                  }
               }
            }
         }
      }

      return var3;
   }

   private static boolean mSuPxkdNck(StructurePoolElement var0, List<SinglePoolElement> var1) {
      if (var0 instanceof SinglePoolElement var7) {
         var1.add(var7);
         return true;
      } else {
         if (var0 instanceof FeaturePoolElement || var0 instanceof EmptyPoolElement) {
            return true;
         }

         if (var0 instanceof ListPoolElement var2) {
            try {
               Field var3 = ListPoolElement.class.getDeclaredField("elements");
               var3.setAccessible(true);

               for (Object var5 : (List)var3.get(var2)) {
                  if (!mSuPxkdNck((StructurePoolElement)var5, var1)) {
                     return false;
                  }
               }

               return true;
            } catch (ReflectiveOperationException var6) {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private static boolean mygiWsrsep(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1, ServerLevel var2, int var3, int var4, int var5) {
      if (var2.m_6042_().f_63856_()) {
         int[][] var6 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
         MutableBlockPos var7 = new MutableBlockPos();

         for (int[] var11 : var6) {
            ProtoChunk var12 = (ProtoChunk)var0.get(ChunkPos.m_45589_(var3 + var11[0] >> 4, var5 + var11[2] >> 4));
            if (var12 != null && !var12.m_8055_(var7.m_122178_(var3 + var11[0], var4 + var11[1], var5 + var11[2])).m_280555_()) {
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
      long var6 = ChunkPos.m_45589_(var3, var4) * 2L + (var5 ? 1 : 0);
      if (var1.containsKey(var6)) {
         return var1.get(var6);
      }

      ProtoChunk var8 = (ProtoChunk)var0.get(ChunkPos.m_45589_(var3 >> 4, var4 >> 4));
      int var9 = var5 ? var2.m_141937_() : var2.m_151558_() - 1;
      if (var8 != null) {
         MutableBlockPos var10 = new MutableBlockPos();

         for (int var11 = 0; var11 < var2.m_141928_(); var11++) {
            int var12 = var5 ? var2.m_151558_() - 1 - 1 - var11 : var2.m_141937_() + var11;
            if (var8.m_8055_(var10.m_122178_(var3, var12, var4)).m_280555_()) {
               var9 = var12;
               break;
            }
         }
      }

      var1.put(var6, var9);
      return var9;
   }

   private static String meUWvFtlYW(Long2ObjectOpenHashMap<CwXxShgCBY> var0, CtsZTmlPsa var1, List<int[]> var2, List<Block> var3) {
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

   private static @Nullable Block fastAt(Long2ObjectOpenHashMap<CwXxShgCBY> var0, CtsZTmlPsa var1, int var2, int var3, int var4) {
      CwXxShgCBY var5 = (CwXxShgCBY)var0.get(ChunkPos.m_45589_(Math.floorDiv(var2, 32), Math.floorDiv(var4, 32)));
      return var5 == null ? null : blockAt(var5, var1, var5.mWSzykpBsJ(var2, var4), var3);
   }

   private static String name(Block var0) {
      return BuiltInRegistries.f_256975_.m_7981_(var0).m_135815_();
   }

   private static String mfORqyffFK(CwXxShgCBY var0, CtsZTmlPsa var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder();

      for (int var5 = var0.mYubXIDqBc(var2); var5 < var0.mjQlFnEiMu(var2); var5++) {
         if (var0.top(var5) > var3 - 6 && var0.mYZIOOrRhy(var5) < var3 + 6) {
            BlockState var6 = var1.stateOf(var0.mzEAWjwUjf(var5));
            var4.append(var4.isEmpty() ? "" : " ")
               .append(var0.mYZIOOrRhy(var5))
               .append('-')
               .append(var0.top(var5))
               .append(' ')
               .append(var6 == null ? "?" : name(var6.m_60734_()));
         }
      }

      return var4.isEmpty() ? "nothing near" : var4.toString();
   }

   private static @Nullable Block blockAt(CwXxShgCBY var0, CtsZTmlPsa var1, int var2, int var3) {
      for (int var4 = var0.mYubXIDqBc(var2); var4 < var0.mjQlFnEiMu(var2); var4++) {
         if (var0.mYZIOOrRhy(var4) <= var3 && var3 < var0.top(var4)) {
            BlockState var5 = var1.stateOf(var0.mzEAWjwUjf(var4));
            return var5 == null ? null : var5.m_60734_();
         }
      }

      return null;
   }

   private record Footprint(LongOpenHashSet blocks, Long2ObjectOpenHashMap<IntOpenHashSet> columns, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> ground) {
      boolean has(int var1, int var2, int var3) {
         if (this.blocks.contains(BlockPos.m_121882_(var1, var2, var3))) {
            return true;
         }

         IntOpenHashSet var4 = (IntOpenHashSet)this.columns.get(ChunkPos.m_45589_(var1, var3));
         CefDmIjmhc.NflYDWVSYq var5 = var4 == null ? null : (CefDmIjmhc.NflYDWVSYq)this.ground.get((long)var1 << 32 | var3 & 4294967295L);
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
