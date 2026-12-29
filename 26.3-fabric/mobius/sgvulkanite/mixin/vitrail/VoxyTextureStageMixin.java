package mobius.sgvulkanite.mixin.vitrail;

import dev.vitrail.pack.model.TextureStage;
import java.util.Optional;
import mobius.sgvulkanite.compat.VitrailVoxy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.pack.model.TextureStage", remap = false)
abstract class VoxyTextureStageMixin {
   @Inject(method = "of(Ljava/lang/String;)Ljava/util/Optional;", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$voxy(String var0, CallbackInfoReturnable<Optional<TextureStage>> var1) {
      if (VitrailVoxy.ours(var0)) {
         var1.setReturnValue(Optional.of(TextureStage.GBUFFERS));
      }
   }
}
