package mobius.sgvulkanite.mixin.worldgen;

import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BlendedNoise.class)
public interface BlendedNoiseAccessor {
   @Accessor("minLimitNoise")
   PerlinNoise sgvulkanite$minLimitNoise();

   @Accessor("maxLimitNoise")
   PerlinNoise sgvulkanite$maxLimitNoise();

   @Accessor("mainNoise")
   PerlinNoise sgvulkanite$mainNoise();

   @Accessor("xzMultiplier")
   double sgvulkanite$xzMultiplier();

   @Accessor("yMultiplier")
   double sgvulkanite$yMultiplier();

   @Accessor("xzFactor")
   double sgvulkanite$xzFactor();

   @Accessor("yFactor")
   double sgvulkanite$yFactor();

   @Accessor("smearScaleMultiplier")
   double sgvulkanite$smearScaleMultiplier();
}
