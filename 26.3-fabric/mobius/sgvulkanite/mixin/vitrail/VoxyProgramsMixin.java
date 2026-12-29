package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.model.ProgramStage;
import dev.vitrail.pack.source.IncludeExpander;
import dev.vitrail.pack.source.ShaderPackSource;
import dev.vitrail.pack.source.IncludeExpander.ExpandedUnit;
import java.util.Map;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.glsl.PackProgram", remap = false)
abstract class VoxyProgramsMixin {
   @Inject(method = "read", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$voxy(ShaderPackSource var0, IncludeExpander var1, String var2, CallbackInfoReturnable<Map<ProgramStage, ExpandedUnit>> var3) {
      if (VitrailVoxy.ours(var2)) {
         var3.setReturnValue(VitrailVoxy.units(var0, var1, var2));
      }
   }
}
