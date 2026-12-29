package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p3812cd76.CSrYOqDWTg;
import net.minecraft.core.Holder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.features.dispatch.ScriptedFeatureDispatcher", remap = false)
abstract class BigGlobeDispatchMixin {
   @Inject(method = "generate", at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$treesOnly(@Coerce Object var1, @Coerce Object var2, long var3, Holder<?> var5, CallbackInfo var6) {
      if (CSrYOqDWTg.skips(var5)) {
         var6.cancel();
      }
   }
}
