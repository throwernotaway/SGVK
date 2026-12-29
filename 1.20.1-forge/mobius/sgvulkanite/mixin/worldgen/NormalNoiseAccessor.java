package mobius.sgvulkanite.mixin.worldgen;

import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(NormalNoise.class)
public interface NormalNoiseAccessor {
   @Accessor("valueFactor")
   double sgvulkanite$valueFactor();

   @Accessor("first")
   PerlinNoise sgvulkanite$first();

   @Accessor("second")
   PerlinNoise sgvulkanite$second();
}
