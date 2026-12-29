package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.program.ProgramResolver.Resolution;
import java.util.Optional;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.pack.program.ProgramResolver", remap = false)
abstract class VoxyResolverMixin {
   @Inject(method = "lookup", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxy(String var1, String var2, CallbackInfoReturnable<Optional<Resolution>> var3) {
      if (VitrailVoxy.ours(var2)) {
         var3.setReturnValue(Optional.of(new Resolution(var2, var2, var2, 0)));
      }
   }
}
