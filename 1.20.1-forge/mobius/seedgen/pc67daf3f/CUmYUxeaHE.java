package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class CUmYUxeaHE {
   private final ChunkGenerator generator;
   private final CnXxypmTFe.NkTivPtgyD world;
   private final List<StepFeatureData> fzFjpPqSvF;
   private final long seed;
   private final Set<Integer> fhrFpHIeMS;

   public CUmYUxeaHE(ServerLevel var1, ChunkGenerator var2, Set<Integer> var3) {
      this.generator = var2;
      this.world = new CnXxypmTFe.NkTivPtgyD(var2, var1.m_141937_(), var1.m_141928_(), var1);
      List var4 = CqJHARWxaT.featuresPerStep(var2);
      this.fzFjpPqSvF = var4 == null ? List.of() : var4;
      this.seed = var1.m_7328_();
      this.fhrFpHIeMS = var3;
   }

   public CUmYUxeaHE.NSnJiHIebr run(
      int var1, int var2, final CUmYUxeaHE.NvgghWVftu var3, Function<BlockPos, Holder<Biome>> var4, Set<Holder<Biome>> var5, Consumer<WorldGenLevel> var6
   ) {
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (int var9 = 0; var9 < this.fzFjpPqSvF.size(); var9++) {
         if (this.fhrFpHIeMS.contains(var9)) {
            StepFeatureData var10 = this.fzFjpPqSvF.get(var9);
            IntRBTreeSet var11 = new IntRBTreeSet();

            for (Holder var13 : var5) {
               List var14 = this.generator.m_223131_(var13).m_47818_();
               if (var9 < var14.size()) {
                  for (Holder var16 : (HolderSet)var14.get(var9)) {
                     int var17 = var10.f_220625_().applyAsInt((PlacedFeature)var16.m_203334_());
                     if (var17 >= 0) {
                        var11.add(var17);
                     }
                  }
               }
            }

            IntBidirectionalIterator var22 = var11.iterator();

            while (var22.hasNext()) {
               int var24 = (Integer)var22.next();
               var7.add((PlacedFeature)var10.f_220624_().get(var24));
               var8.add(new int[]{var24, var9});
            }
         }
      }

      int[] var18 = new int[var8.size()];
      int[] var19 = new int[var8.size()];

      for (int var20 = 0; var20 < var8.size(); var20++) {
         var18[var20] = ((int[])var8.get(var20))[0];
         var19[var20] = ((int[])var8.get(var20))[1];
      }

      CnXxypmTFe.NiUZMBcBMl var21 = new CnXxypmTFe.NiUZMBcBMl() {
         @Override
         public BlockState at(int var1, int var2x, int var3x) {
            return var3.at(var1, var2x, var3x);
         }

         @Override
         public int surface(Types var1, int var2x, int var3x) {
            return var3.surface(var1 != Types.OCEAN_FLOOR && var1 != Types.OCEAN_FLOOR_WG ? Types.WORLD_SURFACE_WG : Types.OCEAN_FLOOR_WG, var2x, var3x);
         }

         @Override
         public int airFrom(int var1, int var2x) {
            return var3.surface(Types.WORLD_SURFACE_WG, var1, var2x);
         }
      };
      CnXxypmTFe.NsuxRlWsva var23 = CnXxypmTFe.growChunkThen(var7, var18, var19, var21, this.world, var4, this.seed, var1, var2, var6);
      if (var23.isEmpty()) {
         return CUmYUxeaHE.NSnJiHIebr.NONE;
      }

      long[] var25 = new long[var23.positions().size()];
      if (var23.positions() instanceof CnXxypmTFe.NWhyAPhhqz var26) {
         for (int var28 = 0; var28 < var25.length; var28++) {
            var25[var28] = var26.packed(var28);
         }
      } else {
         for (int var29 = 0; var29 < var25.length; var29++) {
            var25[var29] = var23.positions().get(var29).m_121878_();
         }
      }

      return new CUmYUxeaHE.NSnJiHIebr(var25, var23.states().toArray(new BlockState[0]));
   }

   public record NSnJiHIebr(long[] positions, BlockState[] states) {
      public static final CUmYUxeaHE.NSnJiHIebr NONE = new CUmYUxeaHE.NSnJiHIebr(new long[0], new BlockState[0]);
   }

   public interface NvgghWVftu {
      BlockState at(int var1, int var2, int var3);

      int surface(Types var1, int var2, int var3);
   }
}
