package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LightLayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(WorldGenRegion.class)
abstract class WorldGenRegionLightMixin {
   public int getRawBrightness(BlockPos var1, int var2) {
      return CYXfLUFeOg.mfmsEecQZo() ? Math.max(15 - var2, 0) : ((WorldGenRegion)this).getLightEngine().getRawBrightness(var1, var2);
   }

   public int getBrightness(LightLayer var1, BlockPos var2) {
      if (CYXfLUFeOg.mfmsEecQZo()) {
         return var1 == LightLayer.SKY ? 15 : 0;
      } else {
         return ((WorldGenRegion)this).getLightEngine().getLayerListener(var1).getLightValue(var2);
      }
   }
}
