package mobius.sgvulkanite.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net.minecraft.client.renderer.texture.SpriteContents$Ticker")
public interface SpriteAnimationStateAccessor {
   @Accessor("frame")
   int sgvulkanite$frame();

   @Accessor("subFrame")
   int sgvulkanite$subFrame();
}
