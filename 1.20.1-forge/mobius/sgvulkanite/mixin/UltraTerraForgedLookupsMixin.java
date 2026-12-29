package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.pandaismyname1.ultraterraforged.world.worldgen.WorldGenFlags", remap = false)
abstract class UltraTerraForgedLookupsMixin {
   @Inject(method = "approximateLookups", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private static void sgvulkanite$approximateFar(CallbackInfoReturnable<Boolean> var0) {
      if (CChjTdTlJe.mAALHZkkYU()) {
         var0.setReturnValue(true);
      }
   }
}
