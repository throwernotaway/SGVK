package mobius.seedgen.pc67daf3f;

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
import mobius.seedgen.p548468a6.CHGMGBDNqn;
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

public final class CBTUavzduv {
   public static volatile CBTUavzduv active;
   private static final BlockState felqqJNwaz = Blocks.f_50752_.m_49966_();
   private final Map<ResourceKey<Biome>, List<CBTUavzduv.NEcREKmdcI>> writers;
   private final CnXxypmTFe.NkTivPtgyD world;
   private final long seed;
   private final int minY;
   private final int seaLevel;
   private final ConcurrentHashMap<ResourceKey<Biome>, Block> typical = new ConcurrentHashMap<>();
   private final ThreadLocal<Long2ObjectOpenHashMap<Block>> bottoms = ThreadLocal.withInitial(Long2ObjectOpenHashMap::new);

   private CBTUavzduv(Map<ResourceKey<Biome>, List<CBTUavzduv.NEcREKmdcI>> var1, CnXxypmTFe.NkTivPtgyD var2, long var3, int var5, int var6) {
      this.writers = var1;
      this.world = var2;
      this.seed = var3;
      this.minY = var5;
      this.seaLevel = var6;
   }

   static CBTUavzduv read(Iterable<Holder<Biome>> var0, List<StepFeatureData> var1, CnXxypmTFe.NkTivPtgyD var2, long var3, int var5, int var6) {
      if (var2.registries() == null) {
         return null;
      }

      RegistryAccess var7 = var2.registries();
      RegistryOps var8 = RegistryOps.m_255058_(JsonOps.INSTANCE, var7);
      HashMap var9 = new HashMap();
      HashMap var10 = new HashMap();
      byte var11 = 0;
      byte var12 = 0;

      for (Holder var14 : var0) {
         ResourceKey var15 = (ResourceKey)var14.m_203543_().orElse(null);
         if (var15 != null) {
            List var16 = ((Biome)var14.m_203334_()).m_47536_().m_47818_();

            for (int var17 = 0; var17 < var16.size() && var17 < var1.size(); var17++) {
               for (Holder var19 : (HolderSet)var16.get(var17)) {
                  PlacedFeature var20 = (PlacedFeature)var19.m_203334_();
                  if (!var19.m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false)) {
                     int[] var21 = var9.computeIfAbsent(var20, var1x -> new int[]{miTdkthXbL(var1x, var8)});
                     if (var21[0] == 1) {
                        var10.computeIfAbsent(var15, var0x -> new ArrayList<>())
                           .add(new CBTUavzduv.NEcREKmdcI(var20, var17, ((StepFeatureData)var1.get(var17)).f_220625_().applyAsInt(var20)));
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
         SeedGenCore.LOGGER.info("SGVK D0019 {} {}", Integer.valueOf(var11), Integer.valueOf(var12));
         return new CBTUavzduv(var10, var2, var3, var5, var6);
      } else {
         return null;
      }
   }

   public static boolean growsByBottom(Holder<Biome> var0, RegistryAccess var1) {
      RegistryOps var2 = RegistryOps.m_255058_(JsonOps.INSTANCE, var1);

      for (HolderSet var4 : ((Biome)var0.m_203334_()).m_47536_().m_47818_()) {
         for (Holder var6 : var4) {
            if (miTdkthXbL((PlacedFeature)var6.m_203334_(), var2) == 2) {
               return true;
            }
         }
      }

      return false;
   }

   private static int miTdkthXbL(PlacedFeature var0, RegistryOps<JsonElement> var1) {
      boolean var2 = false;
      boolean var3 = false;

      for (PlacementModifier var5 : var0.f_191776_()) {
         String var6 = PlacementModifier.f_191842_.encodeStart(var1, var5).result().<String>map(JsonElement::toString).orElse("");
         if (var6.contains("\"above_bottom\":0") && var6.contains("height_range")) {
            var2 = true;
         } else if (var2 && var6.contains("block_predicate_filter")) {
            var3 = true;
         }
      }

      return !var2 ? 0 : (var3 ? 2 : 1);
   }

   public BlockState exact(CHGMGBDNqn var1, int var2, int var3) {
      return this.at(var1, var2, var3).m_49966_();
   }

   public Block at(CHGMGBDNqn var1, int var2, int var3) {
      Long2ObjectOpenHashMap var4 = this.bottoms.get();
      long var5 = (long)(var2 >> 2) << 32 | var3 >> 2 & 4294967295L;
      Block var7 = (Block)var4.get(var5);
      if (var7 == null) {
         if (var4.size() > 65536) {
            var4.clear();
         }

         var7 = this.far(var1.mTNyUTnoWW(var2, this.minY, var3));
         var4.put(var5, var7);
      }

      return var7;
   }

   private void mDvxFLTsBr(
      TreeSet<CBTUavzduv.NEcREKmdcI> var1,
      CnXxypmTFe.NiUZMBcBMl var2,
      Function<BlockPos, Holder<Biome>> var3,
      int var4,
      int var5,
      Long2ObjectOpenHashMap<BlockState> var6
   ) {
      ArrayList var7 = new ArrayList(var1.size());
      int[] var8 = new int[var1.size()];
      int[] var9 = new int[var1.size()];
      int var10 = 0;

      for (CBTUavzduv.NEcREKmdcI var12 : var1) {
         var7.add(var12.feature());
         var8[var10] = var12.index();
         var9[var10++] = var12.step();
      }

      CnXxypmTFe.NsuxRlWsva var14 = CnXxypmTFe.growChunk(var7, var8, var9, var2, this.world, var3, this.seed, var4, var5, List.of(), null, null);

      for (int var15 = 0; var15 < var14.positions().size(); var15++) {
         BlockPos var13 = var14.positions().get(var15);
         if (var13.m_123342_() == this.minY) {
            var6.put(BlockPos.m_121882_(var13.m_123341_(), 0, var13.m_123343_()), var14.states().get(var15));
         }
      }
   }

   public CnXxypmTFe.NiUZMBcBMl under(final CnXxypmTFe.NiUZMBcBMl var1, final CHGMGBDNqn var2) {
      return new CnXxypmTFe.NiUZMBcBMl() {
         @Override
         public BlockState at(int var1x, int var2x, int var3) {
            return var2x == CBTUavzduv.this.minY ? CBTUavzduv.this.exact(var2, var1x, var3) : var1.at(var1x, var2x, var3);
         }

         @Override
         public int surface(Types var1x, int var2x, int var3) {
            return var1.surface(var1x, var2x, var3);
         }
      };
   }

   public Block far(Holder<Biome> var1) {
      ResourceKey var2 = (ResourceKey)var1.m_203543_().orElse(null);
      return var2 != null && this.writers.containsKey(var2)
         ? this.typical
            .computeIfAbsent(
               var2,
               var2x -> {
                  TreeSet var3 = new TreeSet<>(Comparator.comparingInt(CBTUavzduv.NEcREKmdcI::step).thenComparingInt(CBTUavzduv.NEcREKmdcI::index));
                  var3.addAll(this.writers.get(var2x));
                  final Long2ObjectOpenHashMap var4 = new Long2ObjectOpenHashMap();
                  CnXxypmTFe.NiUZMBcBMl var5 = new CnXxypmTFe.NiUZMBcBMl() {
                     @Override
                     public BlockState at(int var1, int var2x, int var3x) {
                        return var2x == CBTUavzduv.this.minY
                           ? (BlockState)var4.getOrDefault(BlockPos.m_121882_(var1, 0, var3x), CBTUavzduv.felqqJNwaz)
                           : (var2x <= CBTUavzduv.this.seaLevel + 4 ? Blocks.f_50069_.m_49966_() : Blocks.f_50016_.m_49966_());
                     }

                     @Override
                     public int surface(Types var1, int var2x, int var3x) {
                        return CBTUavzduv.this.seaLevel + 5;
                     }
                  };

                  for (int var6 = -1; var6 <= 1; var6++) {
                     for (int var7 = -1; var7 <= 1; var7++) {
                        this.mDvxFLTsBr(var3, var5, var1xx -> var1, 4096 + var6, 4096 + var7, var4);
                     }
                  }

                  HashMap var9 = new HashMap();

                  for (int var10 = 65536; var10 < 65552; var10++) {
                     for (int var8 = 65536; var8 < 65552; var8++) {
                        var9.merge(((BlockState)var4.getOrDefault(BlockPos.m_121882_(var10, 0, var8), felqqJNwaz)).m_60734_(), 1, Integer::sum);
                     }
                  }

                  return var9.entrySet().stream().max(Entry.comparingByValue()).map(Entry::getKey).orElse(Blocks.f_50752_);
               }
            )
         : Blocks.f_50752_;
   }

   public int minY() {
      return this.minY;
   }

   private record NEcREKmdcI(PlacedFeature feature, int step, int index) {
   }
}
