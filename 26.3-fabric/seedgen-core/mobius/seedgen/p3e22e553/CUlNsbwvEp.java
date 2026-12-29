package mobius.seedgen.p3e22e553;

import java.util.ArrayList;
import java.util.Random;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class CUlNsbwvEp {
   private static final int fkQyYPZMOE = 12;

   private CUlNsbwvEp() {
   }

   public static void run(ServerLevel var0, int var1) {
      ChunkGenerator var2 = var0.getChunkSource().getGenerator();
      if (var2 instanceof NoiseBasedChunkGenerator var3) {
         RandomState var4 = var0.getChunkSource().randomState();
         CsHtdNXnNq var5 = CsHtdNXnNq.create(var4, (NoiseGeneratorSettings)var3.generatorSettings().value(), var2.getBiomeSource());
         int var6 = var5.minY();
         int var7 = var5.maxY();
         int[] var8 = new int[64];
         Random var9 = new Random(3661L);
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = 0;

         for (int var15 = 0; var15 < var1; var15++) {
            double var16 = var9.nextDouble() * Math.PI * 2.0;
            int var18 = 400 + var9.nextInt(3600);
            int var19 = (int)(Math.cos(var16) * var18);
            int var20 = (int)(Math.sin(var16) * var18);
            NoiseColumn var21 = var2.getBaseColumn(var19, var20, var0, var4);
            ArrayList var22 = new ArrayList();
            int var23 = Integer.MIN_VALUE;

            for (int var24 = var6; var24 < var7; var24++) {
               boolean var25 = solid(var21.getBlock(var24));
               if (var25 && var23 == Integer.MIN_VALUE) {
                  var23 = var24;
               } else if (!var25 && var23 != Integer.MIN_VALUE) {
                  var22.add(new int[]{var23, var24 - 1});
                  var23 = Integer.MIN_VALUE;
               }
            }

            if (var23 != Integer.MIN_VALUE) {
               var22.add(new int[]{var23, var7 - 1});
            }

            int var31 = CXjotEDUDh.mYEjwUFMuG(var5, var19, var20, var6, var7, var8);
            if (!var22.isEmpty() || var31 != 0) {
               var10++;
               boolean var32 = var22.size() == var31;

               for (int var26 = 0; var32 && var26 < var31; var26++) {
                  var32 = Math.abs(((int[])var22.get(var26))[0] - var8[2 * var26]) <= 2 && Math.abs(((int[])var22.get(var26))[1] - var8[2 * var26 + 1]) <= 2;
               }

               if (var32) {
                  var11++;
               } else {
                  int var33 = var22.isEmpty() ? Integer.MIN_VALUE : ((int[])var22.get(var22.size() - 1))[1];
                  int var27 = var31 == 0 ? Integer.MIN_VALUE : var8[2 * var31 - 1];
                  if (var27 > var33) {
                     var13++;
                  } else if (var27 < var33) {
                     var14++;
                  }

                  if (var12++ < 12) {
                     StringBuilder var28 = new StringBuilder("[endcheck] ").append(var19).append(", ").append(var20).append("  real:");

                     for (int[] var30 : var22) {
                        var28.append(' ').append(var30[0]).append("..").append(var30[1]);
                     }

                     var28.append("  ours:");

                     for (int var34 = 0; var34 < var31; var34++) {
                        var28.append(' ').append(var8[2 * var34]).append("..").append(var8[2 * var34 + 1]);
                     }

                     var28.append("  density:");

                     for (int var35 = var7 - 1; var35 >= var6; var35 -= Math.max(1, (var7 - var6) / 12)) {
                        var28.append(' ')
                           .append(var35)
                           .append('=')
                           .append((char)(var5.mAzSghQgtN(var19, var35, var20) ? '#' : '.'))
                           .append((char)(solid(var21.getBlock(var35)) ? '#' : '.'));
                     }

                     SeedGenCore.LOGGER.info(var28.toString());
                  }
               }
            }
         }

         SeedGenCore.LOGGER
            .info(
               "[endcheck] {} columns, {} with terrain, {} matching within 2 blocks; of the rest our top is higher in {} and lower in {}; world y {}..{}",
               new Object[]{var1, var10, var11, var13, var14, var6, var7}
            );
      } else {
         SeedGenCore.LOGGER.info("[endcheck] the End is not noise-based: {}", var2.getClass().getName());
      }
   }

   private static boolean solid(BlockState var0) {
      return !var0.isAir() && var0.getFluidState().isEmpty();
   }
}
