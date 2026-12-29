package mobius.sgvulkanite.mixin;

import java.util.concurrent.ExecutorService;
import mobius.sgvulkanite.p0be83a4f.CGufiIhaVt;
import net.minecraft.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Util.class)
abstract class UtilMixin {
   @Inject(method = "backgroundExecutor", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$inlineOnSandboxThreads(CallbackInfoReturnable<ExecutorService> var0) {
      if (CGufiIhaVt.mggLifhQfD()) {
         var0.setReturnValue(CGufiIhaVt.fiwWtZbjCI);
      }
   }
}
