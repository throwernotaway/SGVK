package mobius.sgvulkanite.mixin.worldgen;

import net.minecraft.world.level.levelgen.NoiseChunk.NoiseInterpolator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(NoiseInterpolator.class)
public interface NoiseInterpolatorAccessor {
   @Accessor("slice0")
   double[][] sgvulkanite$slice0();

   @Accessor("slice1")
   double[][] sgvulkanite$slice1();
}
