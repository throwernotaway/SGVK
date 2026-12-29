package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import mobius.sgvulkanite.p3812cd76.CSrYOqDWTg;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.features.NaturalTreeFeature", remap = false)
abstract class BigGlobe5TreesMixin {
   @ModifyExpressionValue(
      method = {"place", "method_13151"},
      at = @At(value = "FIELD", target = "Lbuilderb0y/bigglobe/features/NaturalTreeFeature$Config;delay_generation:Z"),
      require = 0
   )
   private boolean sgvulkanite$growHere(boolean var1) {
      return var1 && !CSrYOqDWTg.inStandIn();
   }

   @Inject(method = {"place", "method_13151"}, at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$note(FeaturePlaceContext<?> var1, CallbackInfoReturnable<Boolean> var2) {
      if (CSrYOqDWTg.harvesting() && !CSrYOqDWTg.replaying() && CSrYOqDWTg.noteConfig(var1.m_159774_(), var1.m_159777_(), var1.m_159778_())) {
         var2.setReturnValue(true);
      }
   }
}
