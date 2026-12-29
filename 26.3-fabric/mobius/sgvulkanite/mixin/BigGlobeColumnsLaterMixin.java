package mobius.sgvulkanite.mixin;

import java.util.function.Supplier;
import mobius.sgvulkanite.p9defe60e.ChCSiLgVZR;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.util.AsyncConsumer", remap = false)
abstract class BigGlobeColumnsLaterMixin {
   @Inject(method = "submit", at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$later(Supplier<?> var1, CallbackInfo var2) {
      if (ChCSiLgVZR.noting()) {
         var2.cancel();
      }
   }
}
