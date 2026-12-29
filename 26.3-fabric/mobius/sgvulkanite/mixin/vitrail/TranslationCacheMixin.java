package mobius.sgvulkanite.mixin.vitrail;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.glsl.TranslationCache", remap = false)
abstract class TranslationCacheMixin {
   @Inject(method = "keyOf", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$ours(CallbackInfoReturnable<String> var0) {
      String var1 = (String)var0.getReturnValue();
      if (var1 != null) {
         var0.setReturnValue(var1 + "-sgvulkanite2");
      }
   }
}
