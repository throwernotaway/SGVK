package mobius.sgvulkanite.pd4f252d9;

import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import mobius.seedgen.p3e22e553.CsxmmRYPJh;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.seedgen.p3e22e553.CNhGsBuggU.NewgfpTsHH;
import mobius.seedgen.p3e22e553.CNhGsBuggU.NewgfpTsHH.NgHMYgyojf;
import mobius.seedgen.p3e22e553.CygqBurAyQ.ExtractedTree;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import mobius.sgvulkanite.p9defe60e.CHfMxHHZMX;
import mobius.sgvulkanite.p9defe60e.ChCSiLgVZR;
import mobius.sgvulkanite.pf1225590.CCIkTFzDrV;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import mobius.sgvulkanite.pf1225590.CUjChIViAv;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.ParameterPoint;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.jspecify.annotations.Nullable;

public final class CgpzEpbzIA {
   private static final int fJIcWKtMCN = 4;
   private static final int fXptQXtnAD = 3;
   private static final int fCLNyhDFbw = 10;
   private static final int ftYOWwqQuK = Integer.getInteger("sgvulkanite.learnreach", 8);
   private static final int fYUAFvfuBh = 6;
   private static final int fhlzDeOLfO = 8;
   private static final int fxSINtSicY = 24;
   private static final int faomtUeCwp = 60;
   private static final int fLLvSzTiVI = 8;
   private static final int fPTVCwXZDw = 200;
   private static final int fqaHHhxAaF = 1024;
   private static final int fiTDpCHGeR = 256;
   private final ServerLevel level;
   private final CJhtKGBxko sandbox;
   private final int originX;
   private final int originZ;
   private final Set<Holder<Biome>> deep = new HashSet<>();
   public final Set<String> caves = ConcurrentHashMap.newKeySet();
   private final int minY;
   private final ExecutorService threads;
   private final @Nullable CJxzxtYSLq terrain;
   private @Nullable NewgfpTsHH runner;
   public boolean wide;
   public @Nullable Map<Holder<Biome>, Long> seen;
   private boolean runnerTried;
   private static final int fmeGkrKmef = Integer.getInteger("sgvulkanite.learnsearch", 6400);
   private static final int fIiEViAjMa = 32;
   private static final int fEZGPDTZvQ = 30;
   private static final int fZFHBdAtKU = 24;
   private static final int fEONDZnYuu = 8;
   private static final int ffBbDrAFiC = 2048;
   private static final int feFvhosoRv = 8;
   private int pureOut = 8;
   private double shareOfPlace = 0.5;
   private static final int fwNHJKQRwf = 48;

   public CgpzEpbzIA(ServerLevel var1, ExecutorService var2) {
      this(var1, var2, null);
   }

   public CgpzEpbzIA(ServerLevel var1, ExecutorService var2, @Nullable CJxzxtYSLq var3) {
      this.level = var1;
      this.sandbox = new CJhtKGBxko(var1, var2);
      long var4 = origin(var1);
      this.originX = ChunkPos.getX(var4);
      this.originZ = ChunkPos.getZ(var4);
      this.minY = var1.getMinY();
      this.threads = var2;
      this.terrain = var3;
   }

   public static Set<Holder<Biome>> undergroundOnly(BiomeSource var0) {
      HashSet var1 = new HashSet();
      if (!(var0 instanceof MultiNoiseBiomeSource)) {
         return var1;
      }

      try {
         Method var2 = MultiNoiseBiomeSource.class.getDeclaredMethod("parameters");
         var2.setAccessible(true);
         ParameterList var3 = (ParameterList)var2.invoke(var0);
         HashSet var4 = new HashSet();

         for (Pair var6 : var3.values()) {
            Parameter var7 = ((ParameterPoint)var6.getFirst()).depth();
            if (var7.min() <= 0L && var7.max() >= 0L) {
               var4.add((Holder)var6.getSecond());
            }

            var1.add((Holder)var6.getSecond());
         }

         var1.removeAll(var4);
      } catch (ReflectiveOperationException | RuntimeException var8) {
         var1.clear();
      }

      return var1;
   }

   public static long origin(ServerLevel var0) {
      BlockPos var1 = var0.players().isEmpty() ? var0.getRespawnData().pos() : ((ServerPlayer)var0.players().getFirst()).blockPosition();
      return ChunkPos.pack(var1.getX() >> 4, var1.getZ() >> 4);
   }

   private boolean mbhTYVouho() {
      return this.terrain != null && !this.level.dimensionType().hasCeiling() && this.mOPIIORoTO() != null;
   }

   public List<CgpzEpbzIA.Result> extract(String var1) {
      BiomeSource var2 = this.level.getChunkSource().getGenerator().getBiomeSource();
      List var3 = var2.possibleBiomes()
         .stream()
         .filter(var1x -> var1x.unwrapKey().map(var1xx -> var1xx.identifier().toString().startsWith(var1)).orElse(false))
         .toList();
      return this.extract(var3, var0 -> {}, var0 -> {});
   }

   public List<CgpzEpbzIA.Result> extract(List<Holder<Biome>> var1, Consumer<CgpzEpbzIA.Result> var2, Consumer<String> var3) {
      Registry var4 = this.level.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE);
      BiomeSource var5 = this.level.getChunkSource().getGenerator().getBiomeSource();
      boolean var6 = CPxCaHxYRh.mHCwKqlvRY(true);

      Map var7;
      Map var8;
      try {
         var7 = this.mbYZWSTefL(var5, var1);
         var8 = !CqbaioZOlu.generatorTag(this.level).isEmpty() && !this.wide ? Map.of() : this.mEjywaDFpJ(var5, var1);
      } finally {
         CPxCaHxYRh.mHCwKqlvRY(var6);
      }

      Map var9 = this.mbhTYVouho() ? this.mPQyMnyotD(var1) : Map.of();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList(var1);

      while (!var11.isEmpty() && !Thread.currentThread().isInterrupted()) {
         Holder var12 = this.mVaKQoWAOP(var11, var7);
         var11.remove(var12);
         String var13 = ((ResourceKey)var12.unwrapKey().get()).identifier().toString();
         long var14 = System.nanoTime();
         LongArrayList var16 = var7.getOrDefault(var12, new LongArrayList());
         CgpzEpbzIA.Found var17 = (CgpzEpbzIA.Found)var8.get(var12);
         if (var17 != null && var17.surface.isEmpty() && !var17.under.isEmpty()) {
            BlockPos var33 = var17.under.getFirst();
            String var34 = String.format(
               Locale.ROOT,
               "a cave biome (found under the ground %d times, first at %d %d %d), nothing of it on the ground",
               var17.under.size(),
               var33.getX(),
               var33.getY(),
               var33.getZ()
            );
            CgpzEpbzIA.Result var36 = new CgpzEpbzIA.Result(
               new CqbaioZOlu.Biome(var13, CqbaioZOlu.fingerprint(var12, var4), 0.0, 0, List.of(), Map.of(), 0.0, 0.0, false),
               0,
               var34,
               new LongArrayList(),
               List.of()
            );
            var10.add(var36);
            Multiplayer.LOGGER.info("SGVK D0195 {} {}", var13, var34);
            var2.accept(var36);
         } else {
            if (var17 != null && !var17.surface.isEmpty()) {
               LongArrayList var18 = new LongArrayList(var17.surface);
               var18.addAll(var16);
               var16 = var18;
            }

            this.mlnWqhbdoK(var12, var16);
            String var32 = this.terrain == null ? "no seedgen" : (!this.mbhTYVouho() ? "real ground only in this dimension" : (String)var9.get(var13));
            if (var32 == null && CsxmmRYPJh.growsByBottom(var12, this.level.registryAccess())) {
               var32 = "its features grow by what other features wrote into the world bottom";
            }

            if (var32 == null && Boolean.getBoolean("sgvulkanite.learnreal")) {
               var32 = "asked for";
            }

            CgpzEpbzIA.Grown var19 = null;
            if (var32 == null) {
               var19 = this.muoiNuqPFI(var12, var13, var16, false);
               if (var13.equals(System.getProperty("sgvulkanite.learndiff")) && var19.first != Long.MIN_VALUE) {
                  this.mPfJMVhzaB(var13, ChunkPos.getX(var19.first), ChunkPos.getZ(var19.first));
               }

               double var20 = CygqBurAyQ.readTreesPerChunk(var12);
               if (var19.columns >= 1024 && var20 >= 0.5 && var19.perChunk() < 0.05 * var20 && var19.first != Long.MIN_VALUE) {
                  var32 = this.compare(var13, ChunkPos.getX(var19.first), ChunkPos.getZ(var19.first));
               }
            }

            String var35 = "on seedgens ground";
            if (var32 != null) {
               var19 = this.muoiNuqPFI(var12, var13, var16, true);
               var35 = "for real (" + var32 + ")";
            }

            if (Thread.currentThread().isInterrupted()) {
               break;
            }

            short var21 = 256;
            if (var19.columns < 256 && !var16.isEmpty()) {
               this.pureOut = 2;
               this.shareOfPlace = 0.15;
               var19 = this.muoiNuqPFI(var12, var13, var16, true);
               this.pureOut = 8;
               this.shareOfPlace = 0.5;
               var35 = var35 + ", thin";
               var21 = 48;
            }

            if (var19.columns < var21 && var17 != null && !var17.under.isEmpty()) {
               BlockPos var40 = var17.under.getFirst();
               String var41 = String.format(
                  Locale.ROOT,
                  "a cave biome (found under the ground %d times, first at %d %d %d, %d columns of it on the ground), nothing to learn there",
                  var17.under.size(),
                  var40.getX(),
                  var40.getY(),
                  var40.getZ(),
                  var19.columns
               );
               CgpzEpbzIA.Result var43 = new CgpzEpbzIA.Result(
                  new CqbaioZOlu.Biome(var13, CqbaioZOlu.fingerprint(var12, var4), 0.0, 0, List.of(), Map.of(), 0.0, 0.0, false),
                  0,
                  var41,
                  new LongArrayList(),
                  List.of()
               );
               var10.add(var43);
               Multiplayer.LOGGER.info("SGVK D0195 {} {}", var13, var41);
               var2.accept(var43);
            } else if (var19.columns < var21) {
               boolean var39 = var16.isEmpty() && this.deep.contains(var12);
               Multiplayer.LOGGER.info("SGVK D0196 {} {} {}", new Object[]{var13, var19.columns, var39 ? ", a cave biome, only underground" : ""});
               if (var39) {
                  this.caves.add(var13);
               }

               var3.accept(var13);
            } else {
               String var22 = String.format(
                  Locale.ROOT,
                  "%d trees in %d places (%d columns of it), %.2f a chunk, %s, %d ms (looking %d, growing %d, cutting %d)",
                  var19.trees.size(),
                  var19.places,
                  var19.columns,
                  var19.perChunk(),
                  var35,
                  (System.nanoTime() - var14) / 1000000L,
                  var19.looking / 1000000L,
                  var19.growing / 1000000L,
                  var19.cutting / 1000000L
               );
               HashMap var23 = new HashMap();
               ObjectIterator var24 = var19.plants.object2IntEntrySet().iterator();

               while (var24.hasNext()) {
                  Entry var25 = (Entry)var24.next();
                  if (var25.getIntValue() * 1000L >= var19.columns) {
                     var23.put((BlockState)var25.getKey(), (double)var25.getIntValue() / var19.columns);
                  }
               }

               double var42 = (double)var19.covered / var19.columns;
               double var26 = CygqBurAyQ.coverMatched(var13, var19.perChunk(), var19.trees, var42);
               var22 = var22
                  + String.format(
                     Locale.ROOT,
                     ", %.0f%% covered, %.2f a chunk stamped for that, %.0f%% of the leaves no trunk reached",
                     var42 * 100.0,
                     var26,
                     var19.leaves == 0 ? 0.0 : 100.0 * var19.unreached / var19.leaves
                  );
               var22 = var22
                  + ", by place "
                  + var19.byPlace.doubleStream().mapToObj(var0 -> String.format(Locale.ROOT, "%.1f", var0)).collect(Collectors.joining(" "));
               boolean var28 = var32 != null || this.terrain == null || this.mOPIIORoTO().mdpRIiwJfJ(var12);
               if (var28) {
                  var22 = var22 + ", stamped near too";
               }

               CgpzEpbzIA.Result var29 = new CgpzEpbzIA.Result(
                  new CqbaioZOlu.Biome(var13, CqbaioZOlu.fingerprint(var12, var4), var19.perChunk(), var19.columns, var19.trees, var23, var42, var26, var28),
                  var19.places,
                  var22,
                  var19.spares,
                  this.mydsghASWP(var13, CqbaioZOlu.fingerprint(var12, var4), var19, var28)
               );
               var10.add(var29);
               Multiplayer.LOGGER.info("SGVK D0195 {} {}", var13, var22);
               var2.accept(var29);
            }
         }
      }

      return var10;
   }

   private Holder<Biome> mVaKQoWAOP(List<Holder<Biome>> var1, Map<Holder<Biome>, LongArrayList> var2) {
      if (this.seen == null) {
         return (Holder<Biome>)var1.getFirst();
      }

      long var3 = origin(this.level);
      Holder var5 = (Holder)var1.getFirst();
      long var6 = Long.MAX_VALUE;

      for (Holder var9 : var1) {
         Long var10 = this.seen.get(var9);
         LongArrayList var11 = (LongArrayList)var2.get(var9);
         long var12 = var10 != null ? distance(var3, var10) : (var11 != null && !var11.isEmpty() ? distance(var3, var11.getLong(0)) : Long.MAX_VALUE);
         if (var12 < var6) {
            var6 = var12;
            var5 = var9;
         }
      }

      return var5;
   }

   private static long distance(long var0, long var2) {
      long var4 = ChunkPos.getX(var0) - ChunkPos.getX(var2);
      long var6 = ChunkPos.getZ(var0) - ChunkPos.getZ(var2);
      return var4 * var4 + var6 * var6;
   }

   private void mlnWqhbdoK(Holder<Biome> var1, LongArrayList var2) {
      Long var3 = this.seen == null ? null : this.seen.remove(var1);
      if (var3 != null) {
         int var4 = ChunkPos.getX(var3) - 2;
         int var5 = ChunkPos.getZ(var3) - 2;
         int var6 = 0;

         for (int var10 : new int[]{0, -4, 4}) {
            for (int var14 : new int[]{0, -4, 4}) {
               var2.add(var6++, ChunkPos.pack(var4 + var10, var5 + var14));
            }
         }
      }
   }

   private List<CqbaioZOlu.Biome> mydsghASWP(String var1, String var2, CgpzEpbzIA.Grown var3, boolean var4) {
      ArrayList var5 = new ArrayList();
      List var6 = var3.marks.entrySet().stream().filter(var0 -> var0.getValue().columns >= 256).toList();
      if (var6.size() < 2) {
         return var5;
      }

      StringBuilder var7 = new StringBuilder();

      for (java.util.Map.Entry var9 : var6) {
         CgpzEpbzIA.Mark var10 = (CgpzEpbzIA.Mark)var9.getValue();
         HashMap var11 = new HashMap();
         ObjectIterator var12 = var10.plants.object2IntEntrySet().iterator();

         while (var12.hasNext()) {
            Entry var13 = (Entry)var12.next();
            if (var13.getIntValue() * 1000L >= var10.columns) {
               var11.put((BlockState)var13.getKey(), (double)var13.getIntValue() / var10.columns);
            }
         }

         double var15 = var10.trees.size() / (var10.columns / 256.0);
         String var14 = BuiltInRegistries.BLOCK.getKey((Block)var9.getKey()).toString();
         var5.add(new CqbaioZOlu.Biome(var1 + "@" + var14, var2, var15, var10.columns, var10.trees, var11, Double.NaN, Double.NaN, var4));
         var7.append(String.format(Locale.ROOT, " %s %d trees %.2f a chunk (%d columns),", var14, var10.trees.size(), var15, var10.columns));
      }

      Multiplayer.LOGGER.info("SGVK D0197 {} {}", var1, var7);
      return var5;
   }

   private CgpzEpbzIA.Grown muoiNuqPFI(Holder<Biome> var1, String var2, LongArrayList var3, boolean var4) {
      CgpzEpbzIA.Grown var5 = new CgpzEpbzIA.Grown();
      int var6 = var4 ? 3 : 8;
      int var7 = var4 ? 60 : 200;

      int var8;
      for (var8 = 0;
         var8 < var3.size()
            && (var5.places < var6 && var5.trees.size() < var7 || var5.columns < 1024 && var5.places < var6 * 2)
            && !Thread.currentThread().isInterrupted();
         var8++
      ) {
         int var9 = ChunkPos.getX(var3.getLong(var8));
         int var10 = ChunkPos.getZ(var3.getLong(var8));
         long var11 = System.nanoTime();
         boolean var13 = this.mVtQFLgqkp(var1, var9, var10) >= this.shareOfPlace;
         var5.looking = var5.looking + (System.nanoTime() - var11);
         if (var13) {
            var11 = System.nanoTime();
            CgpzEpbzIA.Area var14 = var4 ? this.real(var9, var10) : this.mJtbfSdofr(var9, var10, 4);
            var5.growing = var5.growing + (System.nanoTime() - var11);
            var11 = System.nanoTime();
            int[] var15 = new int[]{0, 0, 0};
            int var16 = var5.trees.size();
            int var17 = this.cut(var14, var2, var9, var10, var5.trees, var5.plants, var15, var4 ? var5.marks : null);
            var5.columns += var17;
            var5.byPlace.add(var17 == 0 ? 0.0 : (var5.trees.size() - var16) * 256.0 / var17);
            if (var2.equals(System.getProperty("sgvulkanite.learndiff"))) {
               Int2IntRBTreeMap var18 = new Int2IntRBTreeMap();
               Int2IntRBTreeMap var19 = new Int2IntRBTreeMap();

               for (int var20 = (var9 << 4) + 10; var20 < (var9 + 4 << 4) - 10; var20++) {
                  for (int var21 = (var10 << 4) + 10; var21 < (var10 + 4 << 4) - 10; var21++) {
                     CUjChIViAv.NWDunPDJjK var22 = var14.ground(var20, var21);
                     if (var22 != null && var22.top() != Integer.MIN_VALUE && this.moLQLZGVYB(var14, var2, var20, var21)) {
                        var18.merge(Math.floorDiv(var22.top(), 16) * 16, 1, Integer::sum);
                        int var23 = var14.ceiling(var20, var21) == Integer.MAX_VALUE ? 99 : var14.ceiling(var20, var21) - var22.top() - 1;
                        var19.merge(var23 < 4 ? 0 : (var23 < 8 ? 4 : (var23 < 16 ? 8 : 16)), 1, Integer::sum);
                     }
                  }
               }

               Multiplayer.LOGGER
                  .info(
                     "SGVK D0198 {} {} {} {} {} {} {} {}",
                     new Object[]{var2, var9, var10, var4 ? " for real" : "", var5.trees.size() - var16, var17, var18, var19}
                  );
            }

            var5.covered = var5.covered + var15[0];
            var5.leaves = var5.leaves + var15[1];
            var5.unreached = var5.unreached + var15[2];
            var5.cutting = var5.cutting + (System.nanoTime() - var11);
            if (var5.places++ == 0) {
               var5.first = var3.getLong(var8);
            }
         }
      }

      long var24 = System.nanoTime();

      while (var8 < var3.size() && var5.spares.size() < 3) {
         if (this.mVtQFLgqkp(var1, ChunkPos.getX(var3.getLong(var8)), ChunkPos.getZ(var3.getLong(var8))) >= this.shareOfPlace) {
            var5.spares.add(var3.getLong(var8));
         }

         var8++;
      }

      var5.looking = var5.looking + (System.nanoTime() - var24);
      return var5;
   }

   private CgpzEpbzIA.Area real(int var1, int var2) {
      final Long2ObjectOpenHashMap var3 = this.sandbox.mCtzSyNtpm(var1, var2, 4);
      final Long2ObjectOpenHashMap var4 = this.sandbox.mPrxSboAPc();
      final Long2IntOpenHashMap var5 = this.sandbox.meqyDdAJTI();
      final List var6 = this.sandbox.mcfAmFhTmW();
      final Long2ObjectMap var7 = ChCSiLgVZR.grow(this.level, var3);
      return new CgpzEpbzIA.Area() {
         @Override
         public int ceiling(int var1, int var2x) {
            return var5.isEmpty() ? Integer.MAX_VALUE : var5.get((long)var1 << 32 | var2x & 4294967295L);
         }

         @Override
         public boolean built(int var1, int var2x, int var3x) {
            for (BoundingBox var5x : var6) {
               if (var1 >= var5x.minX()
                  && var1 <= var5x.maxX()
                  && var3x >= var5x.minZ()
                  && var3x <= var5x.maxZ()
                  && var2x >= var5x.minY()
                  && var2x <= var5x.maxY()) {
                  return true;
               }
            }

            return false;
         }

         @Override
         public BlockState state(BlockPos var1) {
            BlockState var2x = var7.isEmpty() ? null : (BlockState)var7.get(var1.asLong());
            if (var2x != null) {
               return var2x;
            }

            ProtoChunk var3x = (ProtoChunk)var3.get(ChunkPos.pack(var1.getX() >> 4, var1.getZ() >> 4));
            return var3x == null ? Blocks.AIR.defaultBlockState() : var3x.getBlockState(var1);
         }

         @Override
         public CUjChIViAv.NWDunPDJjK ground(int var1, int var2x) {
            return (CUjChIViAv.NWDunPDJjK)var4.get((long)var1 << 32 | var2x & 4294967295L);
         }
      };
   }

   private CgpzEpbzIA.Area mJtbfSdofr(int var1, int var2, int var3) {
      final NewgfpTsHH var4 = this.mOPIIORoTO();
      final CJxzxtYSLq var5 = this.terrain;
      final Long2ObjectOpenHashMap var6 = new Long2ObjectOpenHashMap();
      ArrayList var7 = new ArrayList();

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var3; var9++) {
            int var10 = var1 + var8;
            int var11 = var2 + var9;
            var7.add(this.threads.submit(() -> var4.mLBeExhAqx(var5.sampler(), var10, var11)));
         }
      }

      for (Future var16 : var7) {
         try {
            NgHMYgyojf var17 = (NgHMYgyojf)var16.get();

            for (int var18 = 0; var18 < var17.positions().size(); var18++) {
               var6.putIfAbsent(((BlockPos)var17.positions().get(var18)).asLong(), (BlockState)var17.states().get(var18));
            }
         } catch (ExecutionException var12) {
            Multiplayer.LOGGER.debug("SGVulkanite rules learner: a chunk run threw", var12.getCause());
         } catch (InterruptedException var13) {
            Thread.currentThread().interrupt();
            break;
         }
      }

      final Long2ObjectOpenHashMap var15 = new Long2ObjectOpenHashMap();
      return new CgpzEpbzIA.Area() {
         @Override
         public BlockState state(BlockPos var1) {
            BlockState var2x = (BlockState)var6.get(var1.asLong());
            return var2x == null ? Blocks.AIR.defaultBlockState() : var2x;
         }

         @Override
         public CUjChIViAv.NWDunPDJjK ground(int var1, int var2x) {
            return (CUjChIViAv.NWDunPDJjK)var15.computeIfAbsent(
               (long)var1 << 32 | var2x & 4294967295L,
               var4xx -> {
                  int var6x = var4.mvLfuPnjpJ(var5.sampler(), var1, var2);
                  return new CUjChIViAv.NWDunPDJjK(
                     var6x, "", var4.mxVEkVOyBO(var5.sampler(), var1, var6x + 1, var2).unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?")
                  );
               }
            );
         }
      };
   }

   private NewgfpTsHH mOPIIORoTO() {
      if (this.runner == null && !this.runnerTried) {
         this.runnerTried = true;
         ChunkGenerator var1 = this.level.getChunkSource().getGenerator();
         this.runner = CNhGsBuggU.forLearning(
            var1, this.level, this.level.getSeed(), var1.getMinY(), var1.getGenDepth(), var1.getSeaLevel(), this.terrain != null && this.terrain.mjXNiOYrda()
         );
      }

      return this.runner;
   }

   private @Nullable String compare(String var1, int var2, int var3) {
      Object2IntOpenHashMap var4 = mJGtrBWDAX(this.real(var2, var3), var2, var3, 4);
      Object2IntOpenHashMap var5 = mJGtrBWDAX(this.mJtbfSdofr(var2, var3, 4), var2, var3, 4);
      return mHVvpaitrb(var4.getInt(var1), var5.getInt(var1))
         ? null
         : "an area of it had " + var4.getInt(var1) + " trunk blocks for real, " + var5.getInt(var1) + " on seedgens ground";
   }

   private void mPfJMVhzaB(String var1, int var2, int var3) {
      CgpzEpbzIA.Area var4 = this.real(var2, var3);
      CgpzEpbzIA.Area var5 = this.mJtbfSdofr(var2, var3, 4);
      MutableBlockPos var6 = new MutableBlockPos();
      int var7 = 0;
      ArrayList var8 = new ArrayList();
      ArrayList var9 = new ArrayList();

      for (int var10 = (var2 << 4) + 10; var10 < (var2 + 4 << 4) - 10; var10++) {
         for (int var11 = (var3 << 4) + 10; var11 < (var3 + 4 << 4) - 10; var11++) {
            CUjChIViAv.NWDunPDJjK var12 = var4.ground(var10, var11);
            CUjChIViAv.NWDunPDJjK var13 = var5.ground(var10, var11);
            if (var12 != null && var13 != null && var12.top() != Integer.MIN_VALUE && var1.equals(var12.biome())) {
               boolean var14 = var4.state(var6.set(var10, var12.top() + 1, var11)).is(BlockTags.LOGS);
               boolean var15 = var5.state(var6.set(var10, var13.top() + 1, var11)).is(BlockTags.LOGS);
               String var16 = var10
                  + " "
                  + var11
                  + ": real ground "
                  + var12.top()
                  + " "
                  + var4.state(var6.set(var10, var12.top(), var11)).getBlock()
                  + " up "
                  + var4.state(var6.set(var10, var12.top() + 1, var11)).getBlock()
                  + ", seedgen ground "
                  + var13.top()
                  + " "
                  + var13.biome()
                  + " up "
                  + var5.state(var6.set(var10, var13.top() + 1, var11)).getBlock()
                  + " "
                  + var5.state(var6.set(var10, var13.top() + 2, var11)).getBlock();
               if (var14 && var15) {
                  var7++;
               } else if (var14) {
                  var8.add(var16);
               } else if (var15) {
                  var9.add(var16);
               }
            }
         }
      }

      Multiplayer.LOGGER
         .info(
            "SGVulkanite learn diff {} at {} {}: trunks on both {}, for real only {}, on seedgen only {}\n  real only: {}\n  seedgen only: {}",
            new Object[]{
               var1,
               var2,
               var3,
               var7,
               var8.size(),
               var9.size(),
               String.join("\n    ", var8.subList(0, Math.min(20, var8.size()))),
               String.join("\n    ", var9.subList(0, Math.min(10, var9.size())))
            }
         );
   }

   private static boolean mHVvpaitrb(int var0, int var1) {
      return Math.max(var0, var1) <= 4 || var1 >= var0 * 0.6 && var1 <= var0 * 1.67;
   }

   private static Object2IntOpenHashMap<String> mJGtrBWDAX(CgpzEpbzIA.Area var0, int var1, int var2, int var3) {
      Object2IntOpenHashMap var4 = new Object2IntOpenHashMap();
      MutableBlockPos var5 = new MutableBlockPos();

      for (int var6 = var1 << 4; var6 < var1 + var3 << 4; var6++) {
         for (int var7 = var2 << 4; var7 < var2 + var3 << 4; var7++) {
            CUjChIViAv.NWDunPDJjK var8 = var0.ground(var6, var7);
            if (var8 != null && var8.top() != Integer.MIN_VALUE && var0.state(var5.set(var6, var8.top() + 1, var7)).is(BlockTags.LOGS)) {
               var4.addTo(var8.biome(), 1);
            }
         }
      }

      return var4;
   }

   private Map<String, String> mPQyMnyotD(List<Holder<Biome>> var1) {
      HashMap var2 = new HashMap();
      CCIkTFzDrV.NPuucHnYNC var3 = CCIkTFzDrV.verdict(this.level);
      CCIkTFzDrV.NIRkcZoovj var4 = CCIkTFzDrV.treeAreas(this.level);
      if (var4 == null) {
         if (var3 != null) {
            var3.offBiomes().forEach(var1x -> var2.put(var1x, "seedgens ground is off there"));
         }

         return var2;
      } else {
         HashSet var5 = new HashSet();
         var1.forEach(var1x -> var1x.unwrapKey().ifPresent(var1xx -> var5.add(var1xx.identifier().toString())));
         Object2IntOpenHashMap var6 = new Object2IntOpenHashMap();

         for (int[] var8 : var4.areas()) {
            if (Thread.currentThread().isInterrupted()) {
               return var2;
            }

            mJGtrBWDAX(this.mJtbfSdofr(var8[0], var8[1], var8[2]), var8[0], var8[1], var8[2]).forEach(var6::addTo);
         }

         for (String var12 : var5) {
            int var9 = var4.trunks().getInt(var12);
            int var10 = var6.getInt(var12);
            if (var9 >= 12) {
               if (!mHVvpaitrb(var9, var10)) {
                  var2.put(var12, "the checks real areas had " + var9 + " trunk blocks of it, seedgens ground grew " + var10);
               }
            } else if (var3 != null && var3.offBiomes().contains(var12)) {
               var2.put(var12, "seedgens ground is off there");
            }
         }

         Multiplayer.LOGGER
            .info(
               "SGVK D0199 {}",
               var5.stream()
                  .sorted()
                  .filter(var2x -> var4.trunks().getInt(var2x) > 0 || var6.getInt(var2x) > 0)
                  .map(var2x -> var2x + " " + var4.trunks().getInt(var2x) + "/" + var6.getInt(var2x))
                  .toList()
            );
         return var2;
      }
   }

   private Map<Holder<Biome>, CgpzEpbzIA.Found> mEjywaDFpJ(BiomeSource var1, List<Holder<Biome>> var2) {
      HashMap var3 = new HashMap();
      HashSet var4 = new HashSet(var2);

      for (Holder var6 : var2) {
         var3.put(var6, new CgpzEpbzIA.Found(new LongArrayList(), new ArrayList<>()));
      }

      ChunkGenerator var30 = this.level.getChunkSource().getGenerator();
      RandomState var31 = this.level.getChunkSource().randomState();
      Sampler var7 = CwNwAzyQpf.mrkrzahnkA(var31);
      int var8 = this.level.getMinY();
      int var9 = this.level.getMaxY();
      int var10 = (this.originX << 4) + 8;
      int var11 = (this.originZ << 4) + 8;
      long var12 = System.nanoTime();
      long var14 = 0L;
      int var16 = fmeGkrKmef / 32;

      for (int var17 = 0; var17 <= var16 && !var4.isEmpty() && !Thread.currentThread().isInterrupted(); var17++) {
         for (int var18 = -var17; var18 <= var17; var18++) {
            for (int var19 = -var17; var19 <= var17; var19 += var18 != -var17 && var18 != var17 ? 2 * var17 : 1) {
               int var20 = var10 + var18 * 32;
               int var21 = var11 + var19 * 32;
               int var22 = QuartPos.fromBlock(var20);
               int var23 = QuartPos.fromBlock(var21);
               int var24 = Integer.MIN_VALUE;

               for (int var25 = var8 + 8; var25 < var9; var25 += 32) {
                  Holder var26 = var1.createResolver(var7).getNoiseBiome(var22, QuartPos.fromBlock(var25), var23);
                  var14++;
                  if (var4.contains(var26) && this.mvEaDutFTU(var1, var7, var26, var20, var25, var21)) {
                     if (var24 == Integer.MIN_VALUE) {
                        var24 = CHfMxHHZMX.mlkrJPnbnK(var30, var20, var21, Types.WORLD_SURFACE_WG, this.level, var31);
                     }

                     CgpzEpbzIA.Found var27 = (CgpzEpbzIA.Found)var3.get(var26);
                     if (Math.abs(var25 - var24) <= 24) {
                        long var28 = ChunkPos.pack((var20 >> 4) - 2, (var21 >> 4) - 2);
                        if (var27.surface.size() < 9
                           && var27.surface
                              .longStream()
                              .allMatch(
                                 var2x -> Math.max(Math.abs(ChunkPos.getX(var2x) - ChunkPos.getX(var28)), Math.abs(ChunkPos.getZ(var2x) - ChunkPos.getZ(var28)))
                                    >= 4
                              )) {
                           var27.surface.add(var28);
                           if (var27.surface.size() >= 9) {
                              var4.remove(var26);
                           }
                        }
                     } else if (var25 < var24 - 24 && var27.under.size() < 8) {
                        var27.under.add(new BlockPos(var20, var25, var21));
                     }
                  }
               }

               if (var17 == 0) {
                  break;
               }
            }
         }

         if (var17 * 32 >= 2048) {
            var4.removeIf(var1x -> ((CgpzEpbzIA.Found)var3.get(var1x)).under.size() >= 8);
         }
      }

      Multiplayer.LOGGER
         .info(
            "SGVK D0200 {} {} {} {}",
            new Object[]{
               var2.size(),
               (System.nanoTime() - var12) / 1000000L,
               var14,
               var3.entrySet()
                  .stream()
                  .map(
                     var0 -> ((Holder)var0.getKey()).unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?")
                        + " "
                        + ((CgpzEpbzIA.Found)var0.getValue()).surface.size()
                        + " on the ground, "
                        + ((CgpzEpbzIA.Found)var0.getValue()).under.size()
                        + " under it"
                  )
                  .toList()
            }
         );
      return var3;
   }

   private boolean mvEaDutFTU(BiomeSource var1, Sampler var2, Holder<Biome> var3, int var4, int var5, int var6) {
      int var7 = QuartPos.fromBlock(var5);
      return var1.createResolver(var2).getNoiseBiome(QuartPos.fromBlock(var4 + 30), var7, QuartPos.fromBlock(var6)) == var3
         && var1.createResolver(var2).getNoiseBiome(QuartPos.fromBlock(var4 - 30), var7, QuartPos.fromBlock(var6)) == var3
         && var1.createResolver(var2).getNoiseBiome(QuartPos.fromBlock(var4), var7, QuartPos.fromBlock(var6 + 30)) == var3
         && var1.createResolver(var2).getNoiseBiome(QuartPos.fromBlock(var4), var7, QuartPos.fromBlock(var6 - 30)) == var3;
   }

   private Map<Holder<Biome>, LongArrayList> mbYZWSTefL(BiomeSource var1, List<Holder<Biome>> var2) {
      HashMap var3 = new HashMap();
      if (this.wide) {
         this.mRraiwYYpS(var1, new HashSet<>(var2), 4, 64, var3);
         this.mRraiwYYpS(var1, new HashSet<>(var2), 16, 120, var3);
         return var3;
      }

      if (!CqbaioZOlu.generatorTag(this.level).isEmpty()) {
         this.motvWSMrdE(var1, new HashSet<>(var2), 3, 16, var3);
         return var3;
      }

      this.motvWSMrdE(var1, new HashSet<>(var2), 3, 120, var3);
      HashSet var4 = new HashSet();

      for (Holder var6 : var2) {
         if (var3.getOrDefault(var6, new LongArrayList()).size() < 9) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         this.motvWSMrdE(var1, var4, 16, 160, var3);
      }

      return var3;
   }

   private void mRraiwYYpS(BiomeSource var1, Set<Holder<Biome>> var2, int var3, int var4, Map<Holder<Biome>, LongArrayList> var5) {
      ChunkGenerator var6 = this.level.getChunkSource().getGenerator();
      RandomState var7 = this.level.getChunkSource().randomState();
      var2.removeIf(var1x -> var5.getOrDefault(var1x, new LongArrayList()).size() >= 9);

      for (int var8 = 0; var8 <= var4 && !var2.isEmpty() && !Thread.currentThread().isInterrupted(); var8++) {
         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var8; var10 <= var8; var10 += var9 != -var8 && var9 != var8 ? 2 * var8 : 1) {
               int var11 = this.originX + var9 * var3;
               int var12 = this.originZ + var10 * var3;
               int var13 = (var11 << 4) + 32;
               int var14 = (var12 << 4) + 32;
               int var15 = CHfMxHHZMX.mlkrJPnbnK(var6, var13, var14, Types.WORLD_SURFACE_WG, this.level, var7);
               Holder var16 = var1.createResolver(CwNwAzyQpf.mrkrzahnkA(var7))
                  .getNoiseBiome(QuartPos.fromBlock(var13), QuartPos.fromBlock(var15), QuartPos.fromBlock(var14));
               if (var2.contains(var16) && CHfMxHHZMX.mlkrJPnbnK(var6, var13, var14, Types.OCEAN_FLOOR_WG, this.level, var7) == var15) {
                  LongArrayList var17 = var5.computeIfAbsent(var16, var0 -> new LongArrayList());
                  var17.add(ChunkPos.pack(var11, var12));
                  if (var17.size() >= 9) {
                     var2.remove(var16);
                  }
               }

               if (var8 == 0) {
                  break;
               }
            }
         }
      }
   }

   private void motvWSMrdE(BiomeSource var1, Set<Holder<Biome>> var2, int var3, int var4, Map<Holder<Biome>, LongArrayList> var5) {
      Sampler var6 = CwNwAzyQpf.mrkrzahnkA(this.level.getChunkSource().randomState());

      for (int var7 = 0; var7 <= var4; var7++) {
         for (int var8 = -var7; var8 <= var7; var8++) {
            for (int var9 = -var7; var9 <= var7; var9++) {
               if (Math.max(Math.abs(var8), Math.abs(var9)) == var7) {
                  int var10 = this.originX + var8 * var3;
                  int var11 = this.originZ + var9 * var3;
                  int var12 = QuartPos.fromBlock((var10 << 4) + 32);
                  int var13 = QuartPos.fromBlock((var11 << 4) + 32);

                  for (int var17 : new int[]{64, 96, 128, 170, 210, 250, 300}) {
                     if (var17 >= this.level.getMaxY()) {
                        break;
                     }

                     Holder var18 = var1.createResolver(var6).getNoiseBiome(var12, QuartPos.fromBlock(var17), var13);
                     if (var2.contains(var18)) {
                        LongArrayList var19 = var5.computeIfAbsent(var18, var0 -> new LongArrayList());
                        if (var19.size() < 40) {
                           var19.add(ChunkPos.pack(var10, var11));
                        }
                        break;
                     }
                  }

                  for (int var23 : new int[]{-40, 0, 32}) {
                     Holder var24 = var1.createResolver(var6).getNoiseBiome(var12, QuartPos.fromBlock(var23), var13);
                     if (var2.contains(var24)) {
                        this.deep.add(var24);
                     }
                  }
               }
            }
         }
      }
   }

   private double mVtQFLgqkp(Holder<Biome> var1, int var2, int var3) {
      ChunkGenerator var4 = this.level.getChunkSource().getGenerator();
      BiomeSource var5 = var4.getBiomeSource();
      Sampler var6 = CwNwAzyQpf.mrkrzahnkA(this.level.getChunkSource().randomState());
      int var7 = 0;
      int var8 = 0;

      for (int var9 = 0; var9 < 6; var9++) {
         for (int var10 = 0; var10 < 6; var10++) {
            int var11 = (var2 << 4) + 4 + var9 * 4 * 16 / 6;
            int var12 = (var3 << 4) + 4 + var10 * 4 * 16 / 6;
            int var13 = this.mbhTYVouho()
               ? this.mOPIIORoTO().mvLfuPnjpJ(this.terrain.sampler(), var11, var12) + 1
               : CHfMxHHZMX.mlkrJPnbnK(var4, var11, var12, Types.WORLD_SURFACE_WG, this.level, this.level.getChunkSource().randomState());
            var8++;
            if (var5.createResolver(var6).getNoiseBiome(QuartPos.fromBlock(var11), QuartPos.fromBlock(var13), QuartPos.fromBlock(var12)) == var1) {
               var7++;
            }
         }
      }

      return (double)var7 / var8;
   }

   private CgpzEpbzIA.Mark mEmKyXXWUX(Map<Block, CgpzEpbzIA.Mark> var1, CgpzEpbzIA.Area var2, int var3, int var4) {
      return var1.computeIfAbsent(var2.state(new BlockPos(var3, this.minY, var4)).getBlock(), var0 -> new CgpzEpbzIA.Mark());
   }

   private int cut(
      CgpzEpbzIA.Area var1,
      String var2,
      int var3,
      int var4,
      List<ExtractedTree> var5,
      Object2IntOpenHashMap<BlockState> var6,
      int[] var7,
      @Nullable Map<Block, CgpzEpbzIA.Mark> var8
   ) {
      int var9 = var3 << 4;
      int var10 = var4 << 4;
      int var11 = var9 + 64;
      int var12 = var10 + 64;
      MutableBlockPos var13 = new MutableBlockPos();
      Long2IntOpenHashMap var14 = new Long2IntOpenHashMap();
      var14.defaultReturnValue(-1);
      ArrayList var15 = new ArrayList();
      ArrayList var16 = new ArrayList();
      int var17 = 0;

      for (int var18 = var9; var18 < var11; var18++) {
         for (int var19 = var10; var19 < var12; var19++) {
            CUjChIViAv.NWDunPDJjK var20 = var1.ground(var18, var19);
            if (var20 != null && var20.top() != Integer.MIN_VALUE) {
               boolean var21 = var18 >= var9 + 10
                  && var18 < var11 - 10
                  && var19 >= var10 + 10
                  && var19 < var12 - 10
                  && this.moLQLZGVYB(var1, var2, var18, var19);
               if (var21) {
                  var17++;
                  CgpzEpbzIA.Mark var22 = var8 == null ? null : this.mEmKyXXWUX(var8, var1, var18, var19);
                  if (var22 != null) {
                     var22.columns++;
                  }

                  BlockState var23 = var1.state(var13.set(var18, var20.top() + 1, var19));
                  if (!var23.isAir() && var23.getFluidState().isEmpty() && !var23.is(Blocks.SNOW) && this.mPcWCAEbxa(var23)) {
                     var6.addTo(var23, 1);
                     if (var22 != null) {
                        var22.plants.addTo(var23, 1);
                     }
                  }
               }

               long var56 = BlockPos.asLong(var18, var20.top() + 1, var19);
               if (var14.get(var56) < 0 && var1.state(var13.set(var18, var20.top() + 1, var19)).is(BlockTags.LOGS)) {
                  int var24 = var15.size();
                  LongArrayList var25 = new LongArrayList();
                  LongArrayFIFOQueue var26 = new LongArrayFIFOQueue();
                  var26.enqueue(var56);
                  var14.put(var56, var24);

                  while (!var26.isEmpty()) {
                     long var27 = var26.dequeueLong();
                     var25.add(var27);

                     for (int var29 = -1; var29 <= 1; var29++) {
                        for (int var30 = -1; var30 <= 1; var30++) {
                           int var31 = BlockPos.getX(var27) + var29;
                           int var32 = BlockPos.getZ(var27) + var30;
                           CUjChIViAv.NWDunPDJjK var33 = var1.ground(var31, var32);
                           if (var33 != null && var33.top() != Integer.MIN_VALUE) {
                              long var34 = BlockPos.asLong(var31, var33.top() + 1, var32);
                              if (var14.get(var34) < 0
                                 && Math.abs(var33.top() + 1 - BlockPos.getY(var27)) <= 1
                                 && var1.state(var13.set(var34)).is(BlockTags.LOGS)) {
                                 var14.put(var34, var24);
                                 var26.enqueue(var34);
                              }
                           }
                        }
                     }
                  }

                  var15.add(var25);
                  var16.add(var21);
               }
            }
         }
      }

      LongArrayFIFOQueue var47 = new LongArrayFIFOQueue();

      for (LongArrayList var51 : var15) {
         LongListIterator var53 = var51.iterator();

         while (var53.hasNext()) {
            long var57 = (Long)var53.next();
            var47.enqueue(var57);
         }
      }

      while (!var47.isEmpty()) {
         long var49 = var47.dequeueLong();
         int var54 = var14.get(var49);
         long var58 = ((LongArrayList)var15.get(var54)).getLong(0);

         for (int var69 = -1; var69 <= 1; var69++) {
            for (int var77 = -1; var77 <= 1; var77++) {
               for (int var84 = -1; var84 <= 1; var84++) {
                  long var90 = BlockPos.offset(var49, var69, var77, var84);
                  int var100 = BlockPos.getX(var90);
                  int var106 = BlockPos.getZ(var90);
                  if (var14.get(var90) < 0 && Math.abs(var100 - BlockPos.getX(var58)) <= 12 && Math.abs(var106 - BlockPos.getZ(var58)) <= 12) {
                     CUjChIViAv.NWDunPDJjK var110 = var1.ground(var100, var106);
                     if (var110 != null
                        && BlockPos.getY(var90) > var110.top()
                        && BlockPos.getY(var90) < var1.ceiling(var100, var106)
                        && var1.state(var13.set(var90)).is(BlockTags.LOGS)) {
                        var14.put(var90, var54);
                        ((LongArrayList)var15.get(var54)).add(var90);
                        var47.enqueue(var90);
                     }
                  }
               }
            }
         }
      }

      LongArrayFIFOQueue var50 = new LongArrayFIFOQueue();
      Long2IntOpenHashMap var52 = new Long2IntOpenHashMap();
      ArrayList var55 = new ArrayList();

      for (int var59 = 0; var59 < var15.size(); var59++) {
         var55.add(new LongArrayList((LongList)var15.get(var59)));
         LongListIterator var63 = ((LongArrayList)var15.get(var59)).iterator();

         while (var63.hasNext()) {
            long var70 = (Long)var63.next();
            var50.enqueue(var70);
            var52.put(var70, 0);
         }
      }

      while (!var50.isEmpty()) {
         long var60 = var50.dequeueLong();
         int var71 = var14.get(var60);
         int var78 = var52.get(var60);
         if (var78 < ftYOWwqQuK) {
            for (int var85 = -1; var85 <= 1; var85++) {
               for (int var91 = -1; var91 <= 1; var91++) {
                  for (int var28 = -1; var28 <= 1; var28++) {
                     long var101 = BlockPos.offset(var60, var85, var91, var28);
                     if (var14.get(var101) < 0) {
                        int var111 = BlockPos.getX(var101);
                        int var115 = BlockPos.getZ(var101);
                        CUjChIViAv.NWDunPDJjK var118 = var1.ground(var111, var115);
                        if (var118 != null && BlockPos.getY(var101) > var118.top() && BlockPos.getY(var101) < var1.ceiling(var111, var115)) {
                           BlockState var121 = var1.state(var13.set(var101));
                           if (this.mqQvPJtLNp(var121) && (BlockPos.getY(var101) != var118.top() + 1 || !this.mPcWCAEbxa(var121))) {
                              var14.put(var101, var71);
                              var52.put(var101, var78 + 1);
                              ((LongArrayList)var55.get(var71)).add(var101);
                              var50.enqueue(var101);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      for (int var61 = var9 + 10; var61 < var11 - 10; var61++) {
         for (int var64 = var10 + 10; var64 < var12 - 10; var64++) {
            CUjChIViAv.NWDunPDJjK var72 = var1.ground(var61, var64);
            if (var72 != null && var72.top() != Integer.MIN_VALUE && this.moLQLZGVYB(var1, var2, var61, var64)) {
               long var79 = BlockPos.asLong(var61, var72.top() + 1, var64);
               BlockState var92 = var1.state(var13.set(var79));
               if (var14.get(var79) < 0 && this.mqQvPJtLNp(var92) && !this.mPcWCAEbxa(var92)) {
                  int var96 = var15.size();
                  LongArrayList var102 = new LongArrayList();
                  LongArrayFIFOQueue var107 = new LongArrayFIFOQueue();
                  var107.enqueue(var79);
                  var14.put(var79, var96);

                  while (!var107.isEmpty() && var102.size() < 4096) {
                     long var112 = var107.dequeueLong();
                     var102.add(var112);

                     for (int var119 = -1; var119 <= 1; var119++) {
                        for (int var122 = -1; var122 <= 1; var122++) {
                           for (int var35 = -1; var35 <= 1; var35++) {
                              long var36 = BlockPos.offset(var112, var119, var122, var35);
                              int var38 = BlockPos.getX(var36);
                              int var39 = BlockPos.getZ(var36);
                              if (var14.get(var36) < 0 && Math.abs(var38 - var61) <= ftYOWwqQuK * 2 && Math.abs(var39 - var64) <= ftYOWwqQuK * 2) {
                                 CUjChIViAv.NWDunPDJjK var40 = var1.ground(var38, var39);
                                 if (var40 != null
                                    && BlockPos.getY(var36) > var40.top()
                                    && BlockPos.getY(var36) < var1.ceiling(var38, var39)
                                    && this.mqQvPJtLNp(var1.state(var13.set(var36)))) {
                                    var14.put(var36, var96);
                                    var107.enqueue(var36);
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var102.size() == 1) {
                     var6.addTo(var92, 1);
                     if (var8 != null) {
                        this.mEmKyXXWUX(var8, var1, var61, var64).plants.addTo(var92, 1);
                     }
                  } else {
                     var15.add(var102);
                     var55.add(var102);
                     var16.add(true);
                  }
               }
            }
         }
      }

      Int2IntOpenHashMap var62 = new Int2IntOpenHashMap();
      if (var1.ceiling(var9, var10) == Integer.MAX_VALUE) {
         int var65 = this.level.getMaxY();

         for (int var73 = var9 + 10; var73 < var11 - 10; var73++) {
            for (int var80 = var10 + 10; var80 < var12 - 10; var80++) {
               CUjChIViAv.NWDunPDJjK var86 = var1.ground(var73, var80);
               if (var86 != null && var86.top() != Integer.MIN_VALUE && this.moLQLZGVYB(var1, var2, var73, var80)) {
                  for (int var93 = var86.top() + 6; var93 <= var65; var93++) {
                     long var97 = BlockPos.asLong(var73, var93, var80);
                     if (var14.get(var97) < 0 && this.mqQvPJtLNp(var1.state(var13.set(var97)))) {
                        int var108 = var15.size();
                        LongArrayList var113 = new LongArrayList();
                        LongArrayFIFOQueue var116 = new LongArrayFIFOQueue();
                        var116.enqueue(var97);
                        var14.put(var97, var108);
                        int var120 = var93;
                        byte var123 = 0;
                        boolean var124 = false;

                        while (!var116.isEmpty() && !var124) {
                           long var125 = var116.dequeueLong();
                           BlockState var127 = var1.state(var13.set(var125));
                           var123 += !var127.is(BlockTags.LEAVES) && !var127.is(BlockTags.LOGS) && !this.mPcWCAEbxa(var127) ? 0 : 1;
                           var124 |= var127.is(Blocks.BEDROCK);
                           var113.add(var125);
                           var120 = Math.min(var120, BlockPos.getY(var125));

                           for (int var128 = -1; var128 <= 1; var128++) {
                              for (int var129 = -1; var129 <= 1; var129++) {
                                 for (int var41 = -1; var41 <= 1; var41++) {
                                    long var42 = BlockPos.offset(var125, var128, var129, var41);
                                    int var44 = BlockPos.getX(var42);
                                    int var45 = BlockPos.getZ(var42);
                                    CUjChIViAv.NWDunPDJjK var46 = var1.ground(var44, var45);
                                    if (var46 != null && BlockPos.getY(var42) > var46.top() && this.mqQvPJtLNp(var1.state(var13.set(var42)))) {
                                       if (var14.get(var42) >= 0) {
                                          var124 |= var14.get(var42) != var108;
                                       } else if (Math.abs(var44 - var73) <= 24
                                          && Math.abs(var45 - var80) <= 24
                                          && var44 >= var9
                                          && var44 < var11
                                          && var45 >= var10
                                          && var45 < var12
                                          && var113.size() < 4096) {
                                          var14.put(var42, var108);
                                          var116.enqueue(var42);
                                       } else {
                                          var124 = true;
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        if (!var124 && var113.size() >= 8 && var123 * 2 < var113.size() && var120 >= var86.top() + 6) {
                           var62.put(var108, var120 - var86.top() - 1);
                           var15.add(var113);
                           var55.add(var113);
                           var16.add(true);
                        } else {
                           var14.put(var97, Integer.MAX_VALUE);
                           LongListIterator var126 = var113.iterator();

                           while (var126.hasNext()) {
                              long var37 = (Long)var126.next();
                              var14.put(var37, Integer.MAX_VALUE);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      for (int var66 = 0; var66 < var15.size(); var66++) {
         if ((Boolean)var16.get(var66)) {
            ArrayList var74 = new ArrayList();
            ArrayList var81 = new ArrayList();
            ArrayList var87 = new ArrayList();
            boolean var94 = false;
            LongListIterator var98 = ((LongArrayList)var55.get(var66)).iterator();

            while (var98.hasNext()) {
               long var103 = (Long)var98.next();
               BlockState var114 = var1.state(var13.set(var103));
               var94 |= var114.is(BlockTags.PLANKS)
                  || var114.is(BlockTags.STAIRS)
                  || var114.is(BlockTags.SLABS)
                  || var114.is(BlockTags.DOORS)
                  || var1.built(BlockPos.getX(var103), BlockPos.getY(var103), BlockPos.getZ(var103));
               var74.add(BlockPos.of(var103));
               var81.add(var114);
               CUjChIViAv.NWDunPDJjK var117 = var114.is(BlockTags.LOGS) ? var1.ground(BlockPos.getX(var103), BlockPos.getZ(var103)) : null;
               if (var117 != null && BlockPos.getY(var103) == var117.top() + 1) {
                  var87.add(BlockPos.of(var103));
               }
            }

            if (!var94 && !var74.isEmpty()) {
               ExtractedTree var99 = new ExtractedTree(var74, var81, var87, var62.get(var66));
               var5.add(var99);
               if (var8 != null) {
                  BlockPos var104 = var87.isEmpty() ? (BlockPos)var74.getFirst() : (BlockPos)var87.getFirst();
                  this.mEmKyXXWUX(var8, var1, var104.getX(), var104.getZ()).trees.add(var99);
               }
            }
         }
      }

      for (int var67 = var9 + 10; var67 < var11 - 10; var67++) {
         for (int var75 = var10 + 10; var75 < var12 - 10; var75++) {
            CUjChIViAv.NWDunPDJjK var82 = var1.ground(var67, var75);
            if (var82 != null && var82.top() != Integer.MIN_VALUE) {
               for (int var88 = var82.top() + 1; var88 < Math.min(var82.top() + 48, var1.ceiling(var67, var75)); var88++) {
                  if (var1.state(var13.set(var67, var88, var75)).is(BlockTags.LEAVES)) {
                     var7[1]++;
                     if (var14.get(BlockPos.asLong(var67, var88, var75)) < 0) {
                        var7[2]++;
                     }
                  }
               }
            }
         }
      }

      LongOpenHashSet var68 = new LongOpenHashSet();

      for (LongArrayList var83 : var55) {
         LongListIterator var89 = var83.iterator();

         while (var89.hasNext()) {
            long var95 = (Long)var89.next();
            int var105 = BlockPos.getX(var95);
            int var109 = BlockPos.getZ(var95);
            if (var105 >= var9 + 10
               && var105 < var11 - 10
               && var109 >= var10 + 10
               && var109 < var12 - 10
               && var68.add(ChunkPos.pack(var105, var109))
               && this.moLQLZGVYB(var1, var2, var105, var109)) {
               var7[0]++;
            }
         }
      }

      return var17;
   }

   private boolean moLQLZGVYB(CgpzEpbzIA.Area var1, String var2, int var3, int var4) {
      int var5 = this.pureOut;
      return var2.equals(biomeAt(var1, var3, var4))
         && var2.equals(biomeAt(var1, var3 + var5, var4))
         && var2.equals(biomeAt(var1, var3 - var5, var4))
         && var2.equals(biomeAt(var1, var3, var4 + var5))
         && var2.equals(biomeAt(var1, var3, var4 - var5));
   }

   private static @Nullable String biomeAt(CgpzEpbzIA.Area var0, int var1, int var2) {
      CUjChIViAv.NWDunPDJjK var3 = var0.ground(var1, var2);
      return var3 == null ? null : var3.biome();
   }

   private boolean mqQvPJtLNp(BlockState var1) {
      return !var1.isAir() && !var1.is(Blocks.WATER) && !var1.is(Blocks.LAVA) && !var1.is(Blocks.SNOW)
         ? var1.is(BlockTags.LEAVES) || var1.is(BlockTags.LOGS) || !var1.is(BlockTags.REPLACEABLE_BY_TREES)
         : false;
   }

   private boolean mPcWCAEbxa(BlockState var1) {
      return !var1.is(BlockTags.BLOCKS_MOTION) && !var1.is(BlockTags.LEAVES);
   }

   private interface Area {
      BlockState state(BlockPos var1);

      CUjChIViAv.@Nullable NWDunPDJjK ground(int var1, int var2);

      default int ceiling(int var1, int var2) {
         return Integer.MAX_VALUE;
      }

      default boolean built(int var1, int var2, int var3) {
         return false;
      }
   }

   private record Found(LongArrayList surface, List<BlockPos> under) {
   }

   private static final class Grown {
      final Map<Block, CgpzEpbzIA.Mark> marks = new HashMap<>();
      final List<ExtractedTree> trees = new ArrayList<>();
      final Object2IntOpenHashMap<BlockState> plants = new Object2IntOpenHashMap();
      int columns;
      int covered;
      int leaves;
      int unreached;
      int places;
      long first = Long.MIN_VALUE;
      final LongArrayList spares = new LongArrayList();
      final DoubleArrayList byPlace = new DoubleArrayList();
      long looking;
      long growing;
      long cutting;

      double perChunk() {
         return this.columns == 0 ? 0.0 : this.trees.size() / (this.columns / 256.0);
      }
   }

   private static final class Mark {
      final List<ExtractedTree> trees = new ArrayList<>();
      final Object2IntOpenHashMap<BlockState> plants = new Object2IntOpenHashMap();
      int columns;
   }

   public record Result(CqbaioZOlu.Biome biome, int places, String note, LongList spares, List<CqbaioZOlu.Biome> marked) {
   }
}
