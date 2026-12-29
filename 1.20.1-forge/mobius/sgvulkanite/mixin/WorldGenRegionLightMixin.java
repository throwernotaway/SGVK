package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LightLayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(WorldGenRegion.class)
abstract class WorldGenRegionLightMixin {
   public int getRawBrightness(BlockPos var1, int var2) {
      return CfGfVpCgaH.mmNPUmJzDg() ? Math.max(15 - var2, 0) : ((WorldGenRegion)this).m_5518_().m_75831_(var1, var2);
   }

   public int getBrightness(LightLayer var1, BlockPos var2) {
      if (CfGfVpCgaH.mmNPUmJzDg()) {
         return var1 == LightLayer.SKY ? 15 : 0;
      } else {
         return ((WorldGenRegion)this).m_5518_().m_75814_(var1).m_7768_(var2);
      }
   }
}
