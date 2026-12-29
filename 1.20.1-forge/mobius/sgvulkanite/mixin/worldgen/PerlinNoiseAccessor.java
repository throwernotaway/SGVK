package mobius.sgvulkanite.mixin.worldgen;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PerlinNoise.class)
public interface PerlinNoiseAccessor {
   @Accessor("noiseLevels")
   ImprovedNoise[] sgvulkanite$noiseLevels();

   @Accessor("amplitudes")
   DoubleList sgvulkanite$amplitudes();

   @Accessor("lowestFreqValueFactor")
   double sgvulkanite$lowestFreqValueFactor();

   @Accessor("lowestFreqInputFactor")
   double sgvulkanite$lowestFreqInputFactor();
}
