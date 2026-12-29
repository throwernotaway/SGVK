package mobius.seedgen.p3e22e553;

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

public final class CUrHCDIWly {
   private final ChunkGenerator generator;
   private final CnYqTtyctg.NIENYyMsQF world;
   private final List<StepFeatureData> fyAoTsbGaR;
   private final long seed;
   private final Set<Integer> fLSOqqoqpZ;

   public CUrHCDIWly(ServerLevel var1, ChunkGenerator var2, Set<Integer> var3) {
      this.generator = var2;
      this.world = new CnYqTtyctg.NIENYyMsQF(var2, var1.getMinY(), var1.getHeight(), var1);
      List var4 = CNhGsBuggU.featuresPerStep(var2);
      this.fyAoTsbGaR = var4 == null ? List.of() : var4;
      this.seed = var1.getSeed();
      this.fLSOqqoqpZ = var3;
   }

   public CUrHCDIWly.NTlDtetjKA run(
      int var1, int var2, final CUrHCDIWly.NoUjofjHKi var3, Function<BlockPos, Holder<Biome>> var4, Set<Holder<Biome>> var5, Consumer<WorldGenLevel> var6
   ) {
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (int var9 = 0; var9 < this.fyAoTsbGaR.size(); var9++) {
         if (this.fLSOqqoqpZ.contains(var9)) {
            StepFeatureData var10 = this.fyAoTsbGaR.get(var9);
            IntRBTreeSet var11 = new IntRBTreeSet();

            for (Holder var13 : var5) {
               List var14 = this.generator.getBiomeGenerationSettings(var13).features();
               if (var9 < var14.size()) {
                  for (Holder var16 : (HolderSet)var14.get(var9)) {
                     int var17 = var10.indexMapping().applyAsInt((PlacedFeature)var16.value());
                     if (var17 >= 0) {
                        var11.add(var17);
                     }
                  }
               }
            }

            IntBidirectionalIterator var22 = var11.iterator();

            while (var22.hasNext()) {
               int var24 = (Integer)var22.next();
               var7.add((PlacedFeature)var10.features().get(var24));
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

      CnYqTtyctg.NqfOJIFrPA var21 = new CnYqTtyctg.NqfOJIFrPA() {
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
      CnYqTtyctg.NqMSAOpRZx var23 = CnYqTtyctg.growChunkThen(var7, var18, var19, var21, this.world, var4, this.seed, var1, var2, var6);
      if (var23.isEmpty()) {
         return CUrHCDIWly.NTlDtetjKA.NONE;
      }

      long[] var25 = new long[var23.positions().size()];
      if (var23.positions() instanceof CnYqTtyctg.NocTxeMmCY var26) {
         for (int var28 = 0; var28 < var25.length; var28++) {
            var25[var28] = var26.packed(var28);
         }
      } else {
         for (int var29 = 0; var29 < var25.length; var29++) {
            var25[var29] = var23.positions().get(var29).asLong();
         }
      }

      return new CUrHCDIWly.NTlDtetjKA(var25, var23.states().toArray(new BlockState[0]));
   }

   public record NTlDtetjKA(long[] positions, BlockState[] states) {
      public static final CUrHCDIWly.NTlDtetjKA NONE = new CUrHCDIWly.NTlDtetjKA(new long[0], new BlockState[0]);
   }

   public interface NoUjofjHKi {
      BlockState at(int var1, int var2, int var3);

      int surface(Types var1, int var2, int var3);
   }
}
