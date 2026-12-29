package mobius.sgvulkanite.mixin;

import net.minecraft.client.renderer.RenderStateShard.CullStateShard;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CompositeState.class)
public interface CompositeStateAccessor {
   @Accessor("textureState")
   EmptyTextureStateShard sgvulkanite$textureState();

   @Accessor("cullState")
   CullStateShard sgvulkanite$cullState();
}
