package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(
   targets = {
         "raccoonman.reterraforged.world.worldgen.cell.rivermap.Rivermap",
         "etcodehome.freeterraforged.world.worldgen.cell.rivermap.Rivermap",
         "com.pandaismyname1.ultraterraforged.world.worldgen.rivermap.Rivermap"
   },
   remap = false
)
abstract class TerraForgedRiverMapMixin {
   @Inject(method = "apply", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$noRiversFar(CallbackInfo var1) {
      if (CPxCaHxYRh.here()) {
         var1.cancel();
      }
   }
}
