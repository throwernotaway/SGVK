package mobius.sgvulkanite.mixin;

import net.minecraft.client.resources.model.WeightedBakedModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WeightedBakedModel.class)
public interface WeightedBakedModelAccessor {
   @Accessor("totalWeight")
   int sgvulkanite$totalWeight();
}
