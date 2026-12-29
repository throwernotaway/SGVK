package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderSystem.class)
abstract class RenderSystemMixin {
   @Inject(method = "flipFrame", at = @At("TAIL"), remap = false)
   private static void sgvulkanite$endFrame(long var0, CallbackInfo var2) {
      CPvxafAVlw.mGXWBwnKVF();
   }
}
