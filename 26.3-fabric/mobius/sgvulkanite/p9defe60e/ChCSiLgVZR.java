package mobius.sgvulkanite.p9defe60e;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import mobius.seedgen.p3e22e553.CUrHCDIWly;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NTlDtetjKA;
import mobius.seedgen.p3e22e553.CUrHCDIWly.NoUjofjHKi;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;

public final class ChCSiLgVZR {
   private static final long fztJXhshUP = -3918586636870718228L;
   private static final @Nullable Class<?> ENTITY = find("builderb0y.bigglobe.blockEntities.DelayedGenerationBlockEntity");
   private static final @Nullable Field FEATURE = field("feature");
   private static final @Nullable Field QUEUE = field("blockQueue");
   private static final @Nullable Field OLD_STATE = field("oldState");
   private static final @Nullable Method PERMUTE = permute();
   private static final ThreadLocal<Boolean> fTlJjyoIyE = new ThreadLocal<>();
   private static volatile boolean ffspnhwSGd;
   public static volatile double ORIGIN_X;
   public static volatile double ORIGIN_Z;
   public static final Map<Long, Long> GAME_TICKS = new ConcurrentHashMap<>();
   public static final List<CZMogSKtzr.NJfqdBZJll> GAME_ORDER = Collections.synchronizedList(new ArrayList<>());
   private static final boolean fmqisCTqZX = Boolean.getBoolean("sgvulkanite.bgorder");
   private static final ThreadLocal<List<BlockPos>> fxpNAlAePE = ThreadLocal.withInitial(List::of);

   private ChCSiLgVZR() {
   }

   public static boolean harvesting() {
      return CZMogSKtzr.mjWVVSDnjt();
   }

   static boolean growsLater() {
      return ENTITY != null && FEATURE != null && PERMUTE != null && OLD_STATE != null;
   }

   public static boolean replaying() {
      return fTlJjyoIyE.get() != null;
   }

   public static boolean noting() {
      return CZMogSKtzr.mSWZCyMZal();
   }

   public static boolean note(BlockPos var0, Identifier var1) {
      return CZMogSKtzr.mZyZrmEiHT(var0, var1);
   }

   public static String blocksCheck(ServerLevel var0, Map<Long, ProtoChunk> var1) {
      CESMOsnROB var2 = CESMOsnROB.of(var0.getChunkSource().getGenerator());
      if (var2 == null) {
         return "no big globe";
      }

      CZMogSKtzr var3 = new CZMogSKtzr(var0, var0.getChunkSource().getGenerator(), var2);
      int var4 = Integer.MAX_VALUE;
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MIN_VALUE;
      int var7 = Integer.MIN_VALUE;

      for (long var9 : var1.keySet()) {
         var4 = Math.min(var4, ChunkPos.getX(var9));
         var6 = Math.max(var6, ChunkPos.getX(var9));
         var5 = Math.min(var5, ChunkPos.getZ(var9));
         var7 = Math.max(var7, ChunkPos.getZ(var9));
      }

      Long2ObjectOpenHashMap var21 = new Long2ObjectOpenHashMap();
      Long2ObjectMap var22 = grow(var0, var1);

      for (ProtoChunk var11 : var1.values()) {
         int var12 = var11.getPos().x();
         int var13 = var11.getPos().z();
         if (var12 != var4 && var12 != var6 && var13 != var5 && var13 != var7) {
            LevelChunkSection[] var14 = var11.getSections();

            for (int var15 = 0; var15 < var14.length; var15++) {
               if (!var14[var15].hasOnlyAir()) {
                  int var16 = var11.getSectionYFromSectionIndex(var15) << 4;

                  for (int var17 = 0; var17 < 16; var17++) {
                     for (int var18 = 0; var18 < 16; var18++) {
                        for (int var19 = 0; var19 < 16; var19++) {
                           BlockState var20 = var14[var15].getBlockState(var19, var17, var18);
                           if (mUVlncLkoe(var20)) {
                              var21.put(BlockPos.asLong(var12 << 4 | var19, var16 + var17, var13 << 4 | var18), var20);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      ObjectIterator var23 = var22.long2ObjectEntrySet().iterator();

      while (var23.hasNext()) {
         Entry var24 = (Entry)var23.next();
         int var25 = BlockPos.getX(var24.getLongKey()) >> 4;
         int var26 = BlockPos.getZ(var24.getLongKey()) >> 4;
         if (var25 > var4 && var25 < var6 && var26 > var5 && var26 < var7) {
            if (mUVlncLkoe((BlockState)var24.getValue())) {
               var21.put(var24.getLongKey(), (BlockState)var24.getValue());
            } else {
               var21.remove(var24.getLongKey());
            }
         }
      }

      return mBqUfuCAAz(var0, var3, var1.keySet(), var21, var4, var5, var6, var7);
   }

   public static String realCheck(ServerLevel var0, Set<Long> var1, Long2ObjectMap<BlockState> var2) {
      return realCheck(var0, var1, var2, List.of());
   }

   public static String realCheck(ServerLevel var0, Set<Long> var1, Long2ObjectMap<BlockState> var2, List<BlockPos> var3) {
      fxpNAlAePE.set(var3);
      CESMOsnROB var4 = CESMOsnROB.of(var0.getChunkSource().getGenerator());
      if (var4 == null) {
         return "no big globe";
      }

      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MIN_VALUE;
      int var8 = Integer.MIN_VALUE;

      for (long var10 : var1) {
         var5 = Math.min(var5, ChunkPos.getX(var10));
         var7 = Math.max(var7, ChunkPos.getX(var10));
         var6 = Math.min(var6, ChunkPos.getZ(var10));
         var8 = Math.max(var8, ChunkPos.getZ(var10));
      }

      CZMogSKtzr var36 = new CZMogSKtzr(var0, var0.getChunkSource().getGenerator(), var4);
      String var37 = mBqUfuCAAz(var0, var36, var1, var2, var5, var6, var7, var8);
      if (!GAME_ORDER.isEmpty()) {
         ArrayList var11;
         synchronized (GAME_ORDER) {
            var11 = new ArrayList<>(GAME_ORDER);
            GAME_ORDER.clear();
         }

         LinkedHashMap var41 = new LinkedHashMap();

         for (CZMogSKtzr.NJfqdBZJll var14 : var11) {
            var41.computeIfAbsent(ChunkPos.pack(BlockPos.getX(var14.at()) >> 4, BlockPos.getZ(var14.at()) >> 4), var0x -> new ArrayList<>()).add(var14);
         }

         ArrayList var42 = new ArrayList(var41.keySet());
         var42.sort(Comparator.<Long>comparingInt(var0x -> ChunkPos.getZ(var0x)).thenComparingInt(var0x -> ChunkPos.getX(var0x)));
         ArrayList var43 = new ArrayList();

         for (long var16 : var42) {
            var43.addAll((Collection)var41.get(var16));
         }

         ArrayList var44 = new ArrayList();

         for (int var45 = var42.size() - 1; var45 >= 0; var45--) {
            var44.addAll((Collection)var41.get(var42.get(var45)));
         }

         ArrayList var46 = new ArrayList(var42);
         var46.sort(Comparator.comparingDouble(var0x -> {
            double var1x = (ChunkPos.getX(var0x) << 4) + 8 - ORIGIN_X;
            double var3x = (ChunkPos.getZ(var0x) << 4) + 8 - ORIGIN_Z;
            return var1x * var1x + var3x * var3x;
         }));
         ArrayList var17 = new ArrayList();
         ArrayList var18 = new ArrayList();

         for (long var20 : var46) {
            List var22 = var36.maCjArnNgd(ChunkPos.getX(var20), ChunkPos.getZ(var20));
            var17.addAll(var22);
            HashMap var23 = new HashMap();

            for (CZMogSKtzr.NJfqdBZJll var25 : var22) {
               var23.put(BlockPos.of(var25.at()), var25);
            }

            var18.addAll(var23.values());
         }

         int var47 = 0;

         for (java.util.Map.Entry var21 : var41.entrySet()) {
            HashMap var51 = new HashMap();

            for (CZMogSKtzr.NJfqdBZJll var55 : var36.maCjArnNgd(ChunkPos.getX((Long)var21.getKey()), ChunkPos.getZ((Long)var21.getKey()))) {
               var51.put(BlockPos.of(var55.at()), var55);
            }

            if (new ArrayList(var51.values()).equals(var21.getValue())) {
               var47++;
            }
         }

         var37 = var37 + " | chunk inner order = hash order " + var47 + "/" + var41.size();
         int var49 = (int)Math.floor(ORIGIN_X) >> 4;
         int var50 = (int)Math.floor(ORIGIN_Z) >> 4;
         ArrayList var52 = new ArrayList(var17);
         HashMap var54 = new HashMap();
         var52.sort(
            Comparator.comparingInt(
               var4x -> {
                  int var5x = var54.computeIfAbsent(var4x.feature(), var1xx -> radius(var0, var1xx));
                  int var6x = BlockPos.getX(var4x.at());
                  int var7x = BlockPos.getZ(var4x.at());
                  return Math.max(
                     Math.max(Math.abs((var6x - var5x >> 4) - var49), Math.abs((var6x + var5x >> 4) - var49)),
                     Math.max(Math.abs((var7x - var5x >> 4) - var50), Math.abs((var7x + var5x >> 4) - var50))
                  );
               }
            )
         );
         var37 = var37 + " | radii " + var54;

         for (List var58 : List.of(var43, var44, var17, var18, var52)) {
            Long2ObjectOpenHashMap var26 = var36.mlhfbuOWXd(var58);
            int var27 = 0;
            ObjectIterator var28 = var2.long2ObjectEntrySet().iterator();

            while (var28.hasNext()) {
               Entry var29 = (Entry)var28.next();
               BlockState var30 = (BlockState)var26.get(var29.getLongKey());
               if (var30 != null && var30.getBlock() == ((BlockState)var29.getValue()).getBlock()) {
                  var27++;
               }
            }

            var37 = var37 + String.format(Locale.ROOT, " | other order %.1f%%", var2.isEmpty() ? 100.0 : 100.0 * var27 / var2.size());
         }

         int var57 = 0;
         int var59 = 0;

         for (java.util.Map.Entry var62 : var41.entrySet()) {
            ArrayList var65 = new ArrayList();

            for (CZMogSKtzr.NJfqdBZJll var72 : var36.maCjArnNgd(ChunkPos.getX((Long)var62.getKey()), ChunkPos.getZ((Long)var62.getKey()))) {
               var65.add(var72.at());
            }

            ArrayList var69 = new ArrayList();

            for (CZMogSKtzr.NJfqdBZJll var31 : (List)var62.getValue()) {
               var69.add(var31.at());
            }

            if (var65.equals(var69)) {
               var57++;
            } else {
               var59++;
            }
         }

         var37 = var37 + " | chunk inner order same as noted " + var57 + ", other " + var59;
         int var61 = 0;

         for (java.util.Map.Entry var66 : var41.entrySet()) {
            if (((List)var66.getValue()).size() >= 3 && var61++ < 8) {
               StringBuilder var70 = new StringBuilder();
               StringBuilder var74 = new StringBuilder();

               for (CZMogSKtzr.NJfqdBZJll var32 : var36.maCjArnNgd(ChunkPos.getX((Long)var66.getKey()), ChunkPos.getZ((Long)var66.getKey()))) {
                  var70.append(' ').append(BlockPos.getX(var32.at()) & 15).append(',').append(BlockPos.getZ(var32.at()) & 15);
               }

               for (CZMogSKtzr.NJfqdBZJll var82 : (List)var66.getValue()) {
                  var74.append(' ')
                     .append(BlockPos.getX(var82.at()) & 15)
                     .append(',')
                     .append(BlockPos.getZ(var82.at()) & 15)
                     .append(',')
                     .append(BlockPos.getY(var82.at()))
                     .append('@')
                     .append(GAME_TICKS.get(var82.at()));
               }

               var37 = var37 + " | noted" + var70 + " game" + var74;
            }
         }

         Long2ObjectOpenHashMap var64 = var36.mlhfbuOWXd(var11);
         int var67 = 0;
         int var71 = 0;
         ObjectIterator var75 = var2.long2ObjectEntrySet().iterator();

         while (var75.hasNext()) {
            Entry var79 = (Entry)var75.next();
            BlockState var83 = (BlockState)var64.get(var79.getLongKey());
            if (var83 != null && var83.getBlock() == ((BlockState)var79.getValue()).getBlock()) {
               var67++;
            }
         }

         int var76 = 0;
         ObjectIterator var80 = var64.long2ObjectEntrySet().iterator();

         while (var80.hasNext()) {
            Entry var84 = (Entry)var80.next();
            int var33 = BlockPos.getX(var84.getLongKey()) >> 4;
            int var34 = BlockPos.getZ(var84.getLongKey()) >> 4;
            if (var33 > var5 && var33 < var7 && var34 > var6 && var34 < var8 && mUVlncLkoe((BlockState)var84.getValue())) {
               var71++;
               if (!var2.containsKey(var84.getLongKey())) {
                  var76++;
               }
            }
         }

         StringBuilder var81 = new StringBuilder();

         for (int var85 = 0; var85 < Math.min(24, var11.size()); var85++) {
            BlockPos var86 = BlockPos.of(((CZMogSKtzr.NJfqdBZJll)var11.get(var85)).at());
            var81.append(' ').append(var86.getX() >> 4).append('/').append(var86.getZ() >> 4);
         }

         var37 = var37
            + String.format(
               Locale.ROOT,
               " || in game order (%d sites): same %d (%.1f%% of game), ours %d, extra %d; first chunks%s",
               var11.size(),
               var67,
               var2.isEmpty() ? 100.0 : 100.0 * var67 / var2.size(),
               var71,
               var76,
               var81
            );
      }

      return var37;
   }

   public static boolean woodyBlock(BlockState var0) {
      return mUVlncLkoe(var0);
   }

   static int radius(ServerLevel var0, Identifier var1) {
      try {
         Object var2 = var0.registryAccess().lookupOrThrow(Registries.FEATURE).getValue(var1);

         for (Class var6 : var2.getClass().getInterfaces()) {
            if (var6.getSimpleName().equals("SizedDelayedFeature")) {
               Object var7 = var6.getMethod("getSizedDelayedConfig").invoke(var2);

               for (Method var11 : var6.getMethods()) {
                  if (var11.getName().equals("getMaxRadiusInBlocks")) {
                     return (Integer)var11.invoke(var2, var7);
                  }
               }
            }
         }

         return 16;
      } catch (ReflectiveOperationException | RuntimeException var12) {
         return -1;
      }
   }

   public static void ticked(Object var0) {
      if (fmqisCTqZX && FEATURE != null) {
         try {
            if (FEATURE.get(var0) instanceof Identifier var1) {
               GAME_ORDER.add(new CZMogSKtzr.NJfqdBZJll(((BlockEntity)var0).getBlockPos().asLong(), var1));
               BlockEntity var4 = (BlockEntity)var0;
               GAME_TICKS.put(var4.getBlockPos().asLong(), var4.getLevel() == null ? -1L : var4.getLevel().getGameTime());
            }
         } catch (ReflectiveOperationException var3) {
         }
      }
   }

   private static String mWjQyBUQug(
      List<BlockPos> var0, Long2ObjectMap<BlockState> var1, Long2ObjectMap<BlockState> var2, int var3, int var4, int var5, int var6
   ) {
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      double var11 = 0.0;
      StringBuilder var13 = new StringBuilder();

      for (BlockPos var15 : var0) {
         int var16 = var15.getX() >> 4;
         int var17 = var15.getZ() >> 4;
         if (var16 > var3 && var16 < var5 && var17 > var4 && var17 < var6) {
            int var18 = 0;
            int var19 = 0;
            int var20 = 0;

            for (int var21 = -2; var21 < 40; var21++) {
               for (int var22 = -1; var22 <= 1; var22++) {
                  for (int var23 = -1; var23 <= 1; var23++) {
                     long var24 = BlockPos.asLong(var15.getX() + var22, var15.getY() + var21, var15.getZ() + var23);
                     BlockState var26 = (BlockState)var1.get(var24);
                     BlockState var27 = (BlockState)var2.get(var24);
                     if (var26 != null) {
                        var18++;
                     }

                     if (var27 != null) {
                        var19++;
                     }

                     if (var26 != null && var27 != null && var26.getBlock() == var27.getBlock()) {
                        var20++;
                     }
                  }
               }
            }

            if (var18 > 0 && var19 > 0) {
               var7++;
               var11 += (double)var20 / Math.max(var18, var19);
               if ((double)var20 / Math.max(var18, var19) < 0.5 && var13.length() < 400) {
                  var13.append(' ')
                     .append(var15.getX())
                     .append(',')
                     .append(var15.getY())
                     .append(',')
                     .append(var15.getZ())
                     .append(" g")
                     .append(var18)
                     .append(" o")
                     .append(var19)
                     .append(" s")
                     .append(var20);
               }
            } else if (var18 > 0) {
               var8++;
               if (var13.length() < 400) {
                  var13.append(' ').append(var15.getX()).append(',').append(var15.getY()).append(',').append(var15.getZ()).append(" gameonly");
               }
            } else if (var19 > 0) {
               var9++;
               if (var13.length() < 400) {
                  var13.append(' ').append(var15.getX()).append(',').append(var15.getY()).append(',').append(var15.getZ()).append(" oursonly");
               }
            } else {
               var10++;
            }
         }
      }

      return String.format(
         Locale.ROOT,
         " | sites both %d (trunk overlap %.0f%%), game only %d, ours only %d, neither %d; odd:%s",
         var7,
         var7 == 0 ? 0.0 : 100.0 * var11 / var7,
         var8,
         var9,
         var10,
         var13
      );
   }

   private static String mBqUfuCAAz(ServerLevel var0, CZMogSKtzr var1, Set<Long> var2, Long2ObjectMap<BlockState> var3, int var4, int var5, int var6, int var7) {
      long var8 = System.nanoTime();
      Long2ObjectOpenHashMap var10 = new Long2ObjectOpenHashMap();

      for (long var12 : var2) {
         NTlDtetjKA var14 = var1.trees(ChunkPos.getX(var12), ChunkPos.getZ(var12));

         for (int var15 = 0; var15 < var14.positions().length; var15++) {
            long var16 = var14.positions()[var15];
            int var18 = BlockPos.getX(var16) >> 4;
            int var19 = BlockPos.getZ(var16) >> 4;
            if (var18 > var4 && var18 < var6 && var19 > var5 && var19 < var7 && mUVlncLkoe(var14.states()[var15])) {
               var10.put(var16, var14.states()[var15]);
            }
         }
      }

      long var22 = System.nanoTime() - var8;
      int var13 = 0;
      int var23 = 0;
      TreeMap var24 = new TreeMap();
      TreeMap var25 = new TreeMap();
      TreeSet var17 = new TreeSet();
      ObjectIterator var26 = var10.long2ObjectEntrySet().iterator();

      while (var26.hasNext()) {
         Entry var29 = (Entry)var26.next();
         if (!var3.containsKey(var29.getLongKey())) {
            var25.merge(BuiltInRegistries.BLOCK.getKey(((BlockState)var29.getValue()).getBlock()).getPath(), 1, Integer::sum);
         }
      }

      var26 = var3.long2ObjectEntrySet().iterator();

      while (var26.hasNext()) {
         Entry var30 = (Entry)var26.next();
         BlockState var20 = (BlockState)var10.get(var30.getLongKey());
         if (var20 == null) {
            var24.merge(BuiltInRegistries.BLOCK.getKey(((BlockState)var30.getValue()).getBlock()).getPath(), 1, Integer::sum);
            if (((BlockState)var30.getValue()).is(BlockTags.LOGS) && var17.size() < 12) {
               var17.add(BlockPos.asLong(BlockPos.getX(var30.getLongKey()), 0, BlockPos.getZ(var30.getLongKey())));
            }
         }

         if (var20 != null) {
            if (var20.getBlock() == ((BlockState)var30.getValue()).getBlock()) {
               var13++;
            } else {
               var23++;
            }
         }
      }

      StringBuilder var28 = new StringBuilder();

      for (long var32 : var17) {
         var28.append(' ').append(BlockPos.getX(var32)).append(',').append(BlockPos.getZ(var32));
      }

      return String.format(
            Locale.ROOT,
            "log+leaf blocks game %d, ours %d, same %d (%.1f%% of game), other block %d, %.1f ms a chunk, missed %s, extra %s, missed logs at%s",
            var3.size(),
            var10.size(),
            var13,
            var3.isEmpty() ? 100.0 : 100.0 * var13 / var3.size(),
            var23,
            var22 / 1000000.0 / var2.size(),
            var24,
            var25,
            var28
         )
         + mWjQyBUQug(fxpNAlAePE.get(), var3, var10, var4, var5, var6, var7);
   }

   private static boolean mUVlncLkoe(BlockState var0) {
      return var0.is(BlockTags.LOGS) || var0.is(BlockTags.LEAVES);
   }

   public static boolean skips(Holder<?> var0) {
      return CZMogSKtzr.mTZdUDmAqA(var0);
   }

   public static Long2ObjectMap<BlockState> grow(ServerLevel var0, Map<Long, ProtoChunk> var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      if (ENTITY != null && OLD_STATE != null && (FEATURE != null && PERMUTE != null || QUEUE != null)) {
         ChCSiLgVZR.NNuvWblNaM var3 = null;

         for (ProtoChunk var5 : var1.values()) {
            for (BlockEntity var7 : var5.getBlockEntities().values()) {
               if (ENTITY.isInstance(var7)) {
                  try {
                     BlockPos var8 = var7.getBlockPos();
                     BlockState var9 = (BlockState)OLD_STATE.get(var7);
                     if (QUEUE != null) {
                        var2.put(var8.asLong(), var9 != null ? var9 : Blocks.AIR.defaultBlockState());
                        queued(QUEUE.get(var7), var2);
                     } else if (FEATURE.get(var7) instanceof Identifier var10) {
                        if (var3 == null) {
                           var3 = new ChCSiLgVZR.NNuvWblNaM(
                              var0,
                              mLQQMpaPWK(var0, var1),
                              var2,
                              var1x -> ((ProtoChunk)var1.get(ChunkPos.pack(var1x.getX() >> 4, var1x.getZ() >> 4)))
                                 .getNoiseBiome(QuartPos.fromBlock(var1x.getX()), QuartPos.fromBlock(var1x.getY()), QuartPos.fromBlock(var1x.getZ()))
                           );
                        }

                        var3.grow(var8, var10, var9);
                     }
                  } catch (ReflectiveOperationException | RuntimeException var12) {
                     warn(var12);
                  }
               }
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   private static void queued(@Nullable Object var0, Long2ObjectOpenHashMap<BlockState> var1) throws ReflectiveOperationException {
      if (var0 != null) {
         for (String var5 : new String[]{"queuedBlocks", "queuedReplacements"}) {
            if (var0.getClass().getField(var5).get(var0) instanceof Long2ObjectMap var6) {
               ObjectIterator var11 = var6.long2ObjectEntrySet().iterator();

               while (var11.hasNext()) {
                  Entry var8 = (Entry)var11.next();
                  if (var8.getValue() instanceof BlockState var9) {
                     var1.put(var8.getLongKey(), var9);
                  }
               }
            }
         }
      }
   }

   public static String check(ServerLevel var0, Map<Long, ProtoChunk> var1) {
      CESMOsnROB var2 = CESMOsnROB.of(var0.getChunkSource().getGenerator());
      if (ENTITY != null && FEATURE != null && var2 != null) {
         CZMogSKtzr var3 = new CZMogSKtzr(var0, var0.getChunkSource().getGenerator(), var2);
         HashMap var4 = new HashMap();

         for (ProtoChunk var6 : var1.values()) {
            for (BlockEntity var8 : var6.getBlockEntities().values()) {
               try {
                  if (ENTITY.isInstance(var8) && FEATURE.get(var8) instanceof Identifier var9) {
                     var4.put(var8.getBlockPos().asLong(), var9);
                  }
               } catch (ReflectiveOperationException var33) {
                  return var33.toString();
               }
            }
         }

         HashMap var34 = new HashMap();
         long var35 = System.nanoTime();
         int var36 = 0;

         for (long var39 : var1.keySet()) {
            CZMogSKtzr.NLURhxKKkd var12 = var3.mRlNKWHJcD(ChunkPos.getX(var39), ChunkPos.getZ(var39));
            var36 += var12.placed().positions().length;

            for (CZMogSKtzr.NJfqdBZJll var14 : var12.sites()) {
               var34.put(var14.at(), var14.feature());
            }
         }

         long var38 = System.nanoTime() - var35;
         HashSet var11 = new HashSet();

         for (long var42 : var34.keySet()) {
            var11.add(ChunkPos.pack(BlockPos.getX(var42), BlockPos.getZ(var42)));
         }

         byte var41 = 0;

         for (long var45 : var4.keySet()) {
            var41 += var11.contains(ChunkPos.pack(BlockPos.getX(var45), BlockPos.getZ(var45))) ? 1 : 0;
         }

         int var44 = 0;
         int var46 = 0;
         TreeMap var15 = new TreeMap();

         for (java.util.Map.Entry var17 : var4.entrySet()) {
            Identifier var18 = (Identifier)var34.get(var17.getKey());
            var15.computeIfAbsent(((Identifier)var17.getValue()).getPath(), var0x -> new int[3])[0]++;
            if (var18 != null && var18.equals(var17.getValue())) {
               var44++;
               ((int[])var15.get(((Identifier)var17.getValue()).getPath()))[1]++;
            } else if (var18 != null) {
               var46++;
            }
         }

         for (java.util.Map.Entry var49 : var34.entrySet()) {
            var15.computeIfAbsent(((Identifier)var49.getValue()).getPath(), var0x -> new int[3])[2]++;
         }

         int var48 = 0;
         int var50 = 0;
         int var51 = 0;
         int var19 = 0;
         long var20 = 0L;
         NoUjofjHKi var22 = mLQQMpaPWK(var0, var1);

         for (java.util.Map.Entry var24 : var4.entrySet()) {
            if (var19 < 24 && ((Identifier)var24.getValue()).equals(var34.get(var24.getKey()))) {
               var19++;
               BlockPos var25 = BlockPos.of((Long)var24.getKey());
               Long2ObjectOpenHashMap var26 = new Long2ObjectOpenHashMap();

               try {
                  new ChCSiLgVZR.NNuvWblNaM(
                        var0,
                        var22,
                        var26,
                        var2x -> var1.get(ChunkPos.pack(var2x.getX() >> 4, var2x.getZ() >> 4)) == null
                           ? var3.mqMXaLgnYF(var2x)
                           : ((ProtoChunk)var1.get(ChunkPos.pack(var2x.getX() >> 4, var2x.getZ() >> 4)))
                              .getNoiseBiome(QuartPos.fromBlock(var2x.getX()), QuartPos.fromBlock(var2x.getY()), QuartPos.fromBlock(var2x.getZ()))
                     )
                     .grow(var25, (Identifier)var24.getValue(), null);
               } catch (ReflectiveOperationException var32) {
                  return var32.toString();
               }

               long var27 = System.nanoTime();
               Long2ObjectOpenHashMap var29 = var3.mhsMbijwkd(new CZMogSKtzr.NJfqdBZJll((Long)var24.getKey(), (Identifier)var24.getValue()));
               var20 += System.nanoTime() - var27;
               var50 += var26.size();
               var51 += var29.size();
               ObjectIterator var30 = var26.long2ObjectEntrySet().iterator();

               while (var30.hasNext()) {
                  Entry var31 = (Entry)var30.next();
                  if (var31.getValue() == var29.get(var31.getLongKey())) {
                     var48++;
                  }
               }
            }
         }

         StringBuilder var52 = new StringBuilder();
         var15.forEach(
            (var1x, var2x) -> var52.append(' ')
               .append(var1x.substring(var1x.lastIndexOf(47) + 1))
               .append(' ')
               .append(var2x[0])
               .append('/')
               .append(var2x[1])
               .append('/')
               .append(var2x[2])
         );
         return String.format(
            Locale.ROOT,
            "%d chunks: game %d trees, ours %d, same x z %d, same spot+kind %d, same spot other kind %d, bush blocks %d, %.2f ms a chunk; grown %d trees: game %d blocks, ours %d, same %d (%.1f%%), %.2f ms a tree; kinds game/same/ours:%s",
            var1.size(),
            var4.size(),
            var34.size(),
            Integer.valueOf(var41),
            var44,
            var46,
            var36,
            var38 / 1000000.0 / var1.size(),
            var19,
            var50,
            var51,
            var48,
            var50 == 0 ? 0.0 : 100.0 * var48 / var50,
            var19 == 0 ? 0.0 : var20 / 1000000.0 / var19,
            var52
         );
      } else {
         return "no big globe 6";
      }
   }

   public static String placeOnServer(ServerLevel var0, BlockPos var1) {
      try {
         BlockEntity var2 = var0.getBlockEntity(var1);
         if (var2 != null && ENTITY.isInstance(var2)) {
            Identifier var3 = (Identifier)FEATURE.get(var2);
            BlockState var4 = (BlockState)OLD_STATE.get(var2);
            Object var5 = var0.registryAccess().lookupOrThrow(Registries.FEATURE).getValue(var3);
            Method var6 = placer(var5);
            var0.setBlock(var1, var4 != null ? var4 : Blocks.AIR.defaultBlockState(), 18);
            RandomSource var7 = RandomSource.create((Long)PERMUTE.invoke(null, var0.getSeed() ^ -3918586636870718228L, var1));
            return var3.getPath() + " " + var6.invoke(var5, var0, var0.getChunkSource().getGenerator(), var7, var1);
         } else {
            return "no placeholder";
         }
      } catch (ReflectiveOperationException | RuntimeException var8) {
         return var8.toString();
      }
   }

   private static NoUjofjHKi mLQQMpaPWK(final ServerLevel var0, final Map<Long, ProtoChunk> var1) {
      return new NoUjofjHKi() {
         public BlockState at(int var1x, int var2, int var3) {
            ProtoChunk var4 = (ProtoChunk)var1.get(ChunkPos.pack(var1x >> 4, var3 >> 4));
            return var4 == null ? Blocks.AIR.defaultBlockState() : var4.getBlockState(new BlockPos(var1x, var2, var3));
         }

         public int surface(Types var1x, int var2, int var3) {
            ProtoChunk var4 = (ProtoChunk)var1.get(ChunkPos.pack(var2 >> 4, var3 >> 4));
            return var4 == null ? var0.getMinY() : var4.getHeight(var1x, var2 & 15, var3 & 15) + 1;
         }
      };
   }

   private static @Nullable Method placer(Object var0) {
      for (Method var4 : var0.getClass().getMethods()) {
         Class[] var5 = var4.getParameterTypes();
         if (var4.getReturnType() == boolean.class
            && var5.length == 4
            && var5[0] == WorldGenLevel.class
            && var5[1] == ChunkGenerator.class
            && var5[2] == RandomSource.class
            && var5[3] == BlockPos.class) {
            return var4;
         }
      }

      return null;
   }

   static void warn(Throwable var0) {
      if (!ffspnhwSGd) {
         ffspnhwSGd = true;
         SGVulkanite.LOGGER.warn("SGVulkanite could not grow the delayed trees of Big Globe", var0);
      }
   }

   private static @Nullable Class<?> find(String var0) {
      try {
         return Class.forName(var0, false, ChCSiLgVZR.class.getClassLoader());
      } catch (ClassNotFoundException | LinkageError var2) {
         return null;
      }
   }

   private static @Nullable Field field(String var0) {
      try {
         return ENTITY == null ? null : ENTITY.getField(var0);
      } catch (ReflectiveOperationException | LinkageError var2) {
         return null;
      }
   }

   private static @Nullable Method permute() {
      try {
         Class var0 = find("builderb0y.bigglobe.noise.Permuter");
         return var0 == null ? null : var0.getMethod("permute", long.class, Vec3i.class);
      } catch (ReflectiveOperationException | LinkageError var1) {
         return null;
      }
   }

   static final class NNuvWblNaM {
      private final ServerLevel fcHiUMdGBD;
      private final Long2ObjectOpenHashMap<BlockState> fEOsPEBaJZ;
      private final ChunkGenerator generator;
      private final CUrHCDIWly decoration;
      private final NoUjofjHKi ground;
      private final Function<BlockPos, Holder<Biome>> biomes;

      NNuvWblNaM(ServerLevel var1, NoUjofjHKi var2, Long2ObjectOpenHashMap<BlockState> var3, Function<BlockPos, Holder<Biome>> var4) {
         this(var1, new CUrHCDIWly(var1, var1.getChunkSource().getGenerator(), Set.of()), var2, var3, var4);
      }

      NNuvWblNaM(
         ServerLevel var1, CUrHCDIWly var2, final NoUjofjHKi var3, final Long2ObjectOpenHashMap<BlockState> var4, Function<BlockPos, Holder<Biome>> var5
      ) {
         this.fcHiUMdGBD = var1;
         this.fEOsPEBaJZ = var4;
         this.biomes = var5;
         this.generator = var1.getChunkSource().getGenerator();
         this.decoration = var2;
         this.ground = new NoUjofjHKi() {
            public BlockState at(int var1, int var2x, int var3x) {
               BlockState var4x = (BlockState)var4.get(BlockPos.asLong(var1, var2x, var3x));
               return var4x != null ? var4x : var3.at(var1, var2x, var3x);
            }

            public int surface(Types var1, int var2x, int var3x) {
               return var3.surface(var1, var2x, var3x);
            }
         };
      }

      @Nullable NTlDtetjKA grow(BlockPos var1, Identifier var2, @Nullable BlockState var3) throws ReflectiveOperationException {
         if (ChCSiLgVZR.PERMUTE == null) {
            return null;
         }

         Object var4 = this.fcHiUMdGBD.registryAccess().lookupOrThrow(Registries.FEATURE).getValue(var2);
         Method var5 = var4 == null ? null : ChCSiLgVZR.placer(var4);
         if (var5 == null) {
            return null;
         }

         RandomSource var6 = RandomSource.create((Long)ChCSiLgVZR.PERMUTE.invoke(null, this.fcHiUMdGBD.getSeed() ^ -3918586636870718228L, var1));
         NTlDtetjKA var7 = this.decoration.run(var1.getX() >> 4, var1.getZ() >> 4, this.ground, this.biomes, Set.of(), var6x -> {
            var6x.setBlock(var1, var3 != null ? var3 : Blocks.AIR.defaultBlockState(), 18);
            ChCSiLgVZR.fTlJjyoIyE.set(Boolean.TRUE);

            try {
               var5.invoke(var4, var6x, this.generator, var6, var1);
            } catch (ReflectiveOperationException var11) {
               throw new IllegalStateException(var11);
            } finally {
               ChCSiLgVZR.fTlJjyoIyE.remove();
            }
         });

         for (int var8 = 0; var8 < var7.positions().length; var8++) {
            this.fEOsPEBaJZ.put(var7.positions()[var8], var7.states()[var8]);
         }

         return var7;
      }
   }
}
