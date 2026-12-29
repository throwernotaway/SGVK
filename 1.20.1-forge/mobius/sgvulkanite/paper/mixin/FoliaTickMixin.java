package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperMain;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "io.papermc.paper.threadedregions.RegionizedServer")
abstract class FoliaTickMixin {
   @Inject(method = "globalTick(J)V", at = @At("HEAD"))
   private void sgvulkanite$tickStart(long var1, CallbackInfo var3) {
      PaperMain.tickStart(PaperMain.server);
   }

   @Inject(method = "globalTick(J)V", at = @At("TAIL"))
   private void sgvulkanite$tickEnd(long var1, CallbackInfo var3) {
      PaperMain.tickEnd(PaperMain.server);
   }
}
