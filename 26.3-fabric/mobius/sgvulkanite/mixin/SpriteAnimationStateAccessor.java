package mobius.sgvulkanite.mixin;

import net.minecraft.client.renderer.texture.SpriteContents.AnimationState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AnimationState.class)
public interface SpriteAnimationStateAccessor {
   @Accessor("frame")
   int sgvulkanite$frame();

   @Accessor("subFrame")
   int sgvulkanite$subFrame();
}
