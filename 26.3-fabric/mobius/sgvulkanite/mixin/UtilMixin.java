package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.pf1225590.CoUFXitWzo;
import net.minecraft.TracingExecutor;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Util.class)
abstract class UtilMixin {
   @Inject(method = "backgroundExecutor", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$inlineOnSandboxThreads(CallbackInfoReturnable<TracingExecutor> var0) {
      if (CoUFXitWzo.myimGhGuDR()) {
         var0.setReturnValue(CoUFXitWzo.fbVKYNzUNe);
      }
   }
}
