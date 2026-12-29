package mobius.seedgen.p3e22e553;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class CsxmmRYPJh {
   public static volatile CsxmmRYPJh active;
   private static final BlockState ftMAWzLfHy = Blocks.BEDROCK.defaultBlockState();
   private final Map<ResourceKey<Biome>, List<CsxmmRYPJh.NiOrbgnGgR>> writers;
   private final CnYqTtyctg.NIENYyMsQF world;
   private final long seed;
   private final int minY;
   private final int seaLevel;
   private final ConcurrentHashMap<ResourceKey<Biome>, Block> typical = new ConcurrentHashMap<>();
   private final ThreadLocal<Long2ObjectOpenHashMap<Block>> bottoms = ThreadLocal.withInitial(Long2ObjectOpenHashMap::new);

   private CsxmmRYPJh(Map<ResourceKey<Biome>, List<CsxmmRYPJh.NiOrbgnGgR>> var1, CnYqTtyctg.NIENYyMsQF var2, long var3, int var5, int var6) {
      this.writers = var1;
      this.world = var2;
      this.seed = var3;
      this.minY = var5;
      this.seaLevel = var6;
   }

   static CsxmmRYPJh read(Iterable<Holder<Biome>> var0, List<StepFeatureData> var1, CnYqTtyctg.NIENYyMsQF var2, long var3, int var5, int var6) {
      if (var2.registries() == null) {
         return null;
      }

      RegistryAccess var7 = var2.registries();
      RegistryOps var8 = var7.createSerializationContext(JsonOps.INSTANCE);
      HashMap var9 = new HashMap();
      HashMap var10 = new HashMap();
      byte var11 = 0;
      byte var12 = 0;

      for (Holder var14 : var0) {
         ResourceKey var15 = (ResourceKey)var14.unwrapKey().orElse(null);
         if (var15 != null) {
            List var16 = ((Biome)var14.value()).getGenerationSettings().features();

            for (int var17 = 0; var17 < var16.size() && var17 < var1.size(); var17++) {
               for (Holder var19 : (HolderSet)var16.get(var17)) {
                  PlacedFeature var20 = (PlacedFeature)var19.value();
                  if (!var19.unwrapKey().map(var0x -> "minecraft".equals(var0x.identifier().getNamespace())).orElse(false)) {
                     int[] var21 = var9.computeIfAbsent(var20, var1x -> new int[]{mjUSwihxqO(var1x, var8)});
                     if (var21[0] == 1) {
                        var10.computeIfAbsent(var15, var0x -> new ArrayList<>())
                           .add(new CsxmmRYPJh.NiOrbgnGgR(var20, var17, ((StepFeatureData)var1.get(var17)).indexMapping().applyAsInt(var20)));
                     }
                  }
               }
            }
         }
      }

      for (int[] var23 : var9.values()) {
         var11 += var23[0] == 2 ? 1 : 0;
         var12 += var23[0] == 1 ? 1 : 0;
      }

      if (var11 != 0 && var12 != 0) {
         SeedGenCore.LOGGER.info("SGVK D0020 {} {}", Integer.valueOf(var11), Integer.valueOf(var12));
         return new CsxmmRYPJh(var10, var2, var3, var5, var6);
      } else {
         return null;
      }
   }

   public static boolean growsByBottom(Holder<Biome> var0, RegistryAccess var1) {
      RegistryOps var2 = var1.createSerializationContext(JsonOps.INSTANCE);

      for (HolderSet var4 : ((Biome)var0.value()).getGenerationSettings().features()) {
         for (Holder var6 : var4) {
            if (mjUSwihxqO((PlacedFeature)var6.value(), var2) == 2) {
               return true;
            }
         }
      }

      return false;
   }

   private static int mjUSwihxqO(PlacedFeature var0, RegistryOps<JsonElement> var1) {
      boolean var2 = false;
      boolean var3 = false;

      for (PlacementModifier var5 : var0.placement()) {
         String var6 = PlacementModifier.CODEC.encodeStart(var1, var5).result().<String>map(JsonElement::toString).orElse("");
         if (var6.contains("\"above_bottom\":0") && var6.contains("height_range")) {
            var2 = true;
         } else if (var2 && var6.contains("block_predicate_filter")) {
            var3 = true;
         }
      }

      return !var2 ? 0 : (var3 ? 2 : 1);
   }

   public BlockState exact(CsHtdNXnNq var1, int var2, int var3) {
      return this.at(var1, var2, var3).defaultBlockState();
   }

   public Block at(CsHtdNXnNq var1, int var2, int var3) {
      Long2ObjectOpenHashMap var4 = this.bottoms.get();
      long var5 = (long)(var2 >> 2) << 32 | var3 >> 2 & 4294967295L;
      Block var7 = (Block)var4.get(var5);
      if (var7 == null) {
         if (var4.size() > 65536) {
            var4.clear();
         }

         var7 = this.far(var1.mQtAcluupD(var2, this.minY, var3));
         var4.put(var5, var7);
      }

      return var7;
   }

   private void mLpxLCdguP(
      TreeSet<CsxmmRYPJh.NiOrbgnGgR> var1,
      CnYqTtyctg.NqfOJIFrPA var2,
      Function<BlockPos, Holder<Biome>> var3,
      int var4,
      int var5,
      Long2ObjectOpenHashMap<BlockState> var6
   ) {
      ArrayList var7 = new ArrayList(var1.size());
      int[] var8 = new int[var1.size()];
      int[] var9 = new int[var1.size()];
      int var10 = 0;

      for (CsxmmRYPJh.NiOrbgnGgR var12 : var1) {
         var7.add(var12.feature());
         var8[var10] = var12.index();
         var9[var10++] = var12.step();
      }

      CnYqTtyctg.NqMSAOpRZx var14 = CnYqTtyctg.growChunk(var7, var8, var9, var2, this.world, var3, this.seed, var4, var5, List.of(), null, null);

      for (int var15 = 0; var15 < var14.positions().size(); var15++) {
         BlockPos var13 = var14.positions().get(var15);
         if (var13.getY() == this.minY) {
            var6.put(BlockPos.asLong(var13.getX(), 0, var13.getZ()), var14.states().get(var15));
         }
      }
   }

   public CnYqTtyctg.NqfOJIFrPA under(final CnYqTtyctg.NqfOJIFrPA var1, final CsHtdNXnNq var2) {
      return new CnYqTtyctg.NqfOJIFrPA() {
         @Override
         public BlockState at(int var1x, int var2x, int var3) {
            return var2x == CsxmmRYPJh.this.minY ? CsxmmRYPJh.this.exact(var2, var1x, var3) : var1.at(var1x, var2x, var3);
         }

         @Override
         public int surface(Types var1x, int var2x, int var3) {
            return var1.surface(var1x, var2x, var3);
         }
      };
   }

   public Block far(Holder<Biome> var1) {
      ResourceKey var2 = (ResourceKey)var1.unwrapKey().orElse(null);
      return var2 != null && this.writers.containsKey(var2)
         ? this.typical
            .computeIfAbsent(
               var2,
               var2x -> {
                  TreeSet var3 = new TreeSet<>(Comparator.comparingInt(CsxmmRYPJh.NiOrbgnGgR::step).thenComparingInt(CsxmmRYPJh.NiOrbgnGgR::index));
                  var3.addAll(this.writers.get(var2x));
                  final Long2ObjectOpenHashMap var4 = new Long2ObjectOpenHashMap();
                  CnYqTtyctg.NqfOJIFrPA var5 = new CnYqTtyctg.NqfOJIFrPA() {
                     @Override
                     public BlockState at(int var1, int var2x, int var3x) {
                        return var2x == CsxmmRYPJh.this.minY
                           ? (BlockState)var4.getOrDefault(BlockPos.asLong(var1, 0, var3x), CsxmmRYPJh.ftMAWzLfHy)
                           : (var2x <= CsxmmRYPJh.this.seaLevel + 4 ? Blocks.STONE.defaultBlockState() : Blocks.AIR.defaultBlockState());
                     }

                     @Override
                     public int surface(Types var1, int var2x, int var3x) {
                        return CsxmmRYPJh.this.seaLevel + 5;
                     }
                  };

                  for (int var6 = -1; var6 <= 1; var6++) {
                     for (int var7 = -1; var7 <= 1; var7++) {
                        this.mLpxLCdguP(var3, var5, var1xx -> var1, 4096 + var6, 4096 + var7, var4);
                     }
                  }

                  HashMap var9 = new HashMap();

                  for (int var10 = 65536; var10 < 65552; var10++) {
                     for (int var8 = 65536; var8 < 65552; var8++) {
                        var9.merge(((BlockState)var4.getOrDefault(BlockPos.asLong(var10, 0, var8), ftMAWzLfHy)).getBlock(), 1, Integer::sum);
                     }
                  }

                  return var9.entrySet().stream().max(Entry.comparingByValue()).map(Entry::getKey).orElse(Blocks.BEDROCK);
               }
            )
         : Blocks.BEDROCK;
   }

   public int minY() {
      return this.minY;
   }

   private record NiOrbgnGgR(PlacedFeature feature, int step, int index) {
   }
}
