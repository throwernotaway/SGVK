package mobius.sgvulkanite.mixin.sodium;

import me.jellysquid.mods.sodium.client.render.chunk.shader.ChunkShaderInterface;
import mobius.sgvulkanite.compat.SodiumFade;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ChunkShaderInterface.class, remap = false)
abstract class DefaultShaderInterfaceMixin {
   @Inject(method = "setupState", at = @At("TAIL"))
   private void sgvulkanite$fade(CallbackInfo var1) {
      SodiumFade.setup();
   }
}
