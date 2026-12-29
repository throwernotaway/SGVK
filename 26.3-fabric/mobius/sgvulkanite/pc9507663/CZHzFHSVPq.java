package mobius.sgvulkanite.pc9507663;

import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

class CZHzFHSVPq implements BlockAndTintGetter {
   private static final CZHzFHSVPq INSTANCE = new CZHzFHSVPq();
   private static final int fPFgbeUYOG = -16646655;
   private static final int fBRBDPhwVp = -16646654;
   private static final int fCLZJuJpZI = -16646653;
   private static final int fXvZRFIaah = -16646652;
   private static final int fvxjcImjOk = -16646912;

   static int[] classify(BlockTintSource var0, BlockState var1) {
      int var2;
      try {
         var2 = var0.colorInWorld(var1, INSTANCE, BlockPos.ZERO);
      } catch (RuntimeException var4) {
         var2 = var0.color(var1);
      }
      return switch (var2) {
         case -16646655 -> new int[]{1, -1};
         case -16646654 -> new int[]{2, -1};
         case -16646653 -> new int[]{3, -1};
         case -16646652 -> new int[]{4, -1};
         case -1 -> new int[]{0, -1};
         default -> (var2 & -256) == -16646912 && (var2 & 0xFF) < 8 ? new int[]{6, var2 & 0xFF} : new int[]{5, var2 | 0xFF000000};
      };
   }

   public int getBlockTint(BlockPos var1, ColorResolver var2) {
      if (var2 == BiomeColors.GRASS_COLOR_RESOLVER) {
         return -16646655;
      }

      if (var2 == BiomeColors.FOLIAGE_COLOR_RESOLVER) {
         return -16646654;
      }

      if (var2 == BiomeColors.DRY_FOLIAGE_COLOR_RESOLVER) {
         return -16646653;
      }

      if (var2 == BiomeColors.WATER_COLOR_RESOLVER) {
         return -16646652;
      }

      int var3 = CvxQqsAFwj.mrPVMAXJQs(var2);
      return var3 < 0 ? -1 : -16646912 | var3;
   }

   public CardinalLighting cardinalLighting() {
      return CardinalLighting.DEFAULT;
   }

   public LevelLightEngine getLightEngine() {
      return LevelLightEngine.EMPTY;
   }

   public @Nullable BlockEntity getBlockEntity(BlockPos var1) {
      return null;
   }

   public BlockState getBlockState(BlockPos var1) {
      return Blocks.AIR.defaultBlockState();
   }

   public FluidState getFluidState(BlockPos var1) {
      return Fluids.EMPTY.defaultFluidState();
   }

   public int getHeight() {
      return 384;
   }

   public int getMinY() {
      return -64;
   }
}
