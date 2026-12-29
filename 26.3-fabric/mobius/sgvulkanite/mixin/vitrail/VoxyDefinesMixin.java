package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.option.EngineDefines.Environment;
import java.util.Map;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.pack.option.EngineDefines", remap = false)
abstract class VoxyDefinesMixin {
   @Inject(method = "table(Ldev/vitrail/pack/option/EngineDefines$Environment;)Ljava/util/Map;", at = @At("RETURN"))
   private static void sgvulkanite$voxy(Environment var0, CallbackInfoReturnable<Map<String, String>> var1) {
      if (!VitrailVoxy.OFF) {
         ((Map)var1.getReturnValue()).put("VOXY", "2");
      }
   }
}
