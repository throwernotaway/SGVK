package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {
         "raccoonman.reterraforged.world.worldgen.cell.rivermap.RiverCache",
         "raccoonman.reterraforged.world.worldgen.cell.rivermap.LegacyRiverCache",
         "etcodehome.freeterraforged.world.worldgen.cell.rivermap.RiverCache",
         "etcodehome.freeterraforged.world.worldgen.cell.rivermap.LegacyRiverCache",
         "com.pandaismyname1.ultraterraforged.world.worldgen.rivermap.RiverCache",
         "com.pandaismyname1.ultraterraforged.world.worldgen.rivermap.LegacyRiverCache"
   },
   remap = false
)
abstract class TerraForgedRiversMixin {
   @Unique
   private volatile Object sgvulkanite$last;

   @Inject(method = "getRivers", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$noRiversFar(int var1, int var2, CallbackInfoReturnable<Object> var3) {
      Object var4 = this.sgvulkanite$last;
      if (var4 != null && CChjTdTlJe.here()) {
         var3.setReturnValue(var4);
      }
   }

   @Inject(method = "getRivers", at = @At("RETURN"), remap = false, require = 0)
   private void sgvulkanite$keepLast(int var1, int var2, CallbackInfoReturnable<Object> var3) {
      this.sgvulkanite$last = var3.getReturnValue();
   }
}
