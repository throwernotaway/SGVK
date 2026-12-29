package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.lang.reflect.Method;
import mobius.sgvulkanite.p9defe60e.ChCSiLgVZR;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = {"builderb0y.bigglobe.features.ScriptedFeature", "builderb0y.bigglobe.features.NaturalTreeFeature"}, remap = false)
abstract class BigGlobeDelayMixin {
   private static volatile Method sgvulkanite$origin;
   private static volatile Method sgvulkanite$feature;

   @ModifyExpressionValue(
      method = "place",
      at = @At(value = "INVOKE", target = "Lbuilderb0y/bigglobe/features/ScriptedFeature$DelayPolicy;shouldDelay(I)Z"),
      require = 0
   )
   private boolean sgvulkanite$growHere(boolean var1) {
      return !ChCSiLgVZR.replaying() && (var1 || ChCSiLgVZR.harvesting());
   }

   @Inject(method = "delay", at = @At("HEAD"), cancellable = true, require = 0)
   private static void sgvulkanite$note(@Coerce Object var0, CallbackInfoReturnable<Boolean> var1) {
      if (ChCSiLgVZR.noting()) {
         try {
            if (sgvulkanite$origin == null) {
               sgvulkanite$origin = var0.getClass().getMethod("origin");
               sgvulkanite$feature = var0.getClass().getMethod("topFeature");
            }

            BlockPos var2 = (BlockPos)sgvulkanite$origin.invoke(var0);
            ResourceKey var3 = (ResourceKey)sgvulkanite$feature.invoke(var0);
            if (var3 != null && ChCSiLgVZR.note(var2, var3.identifier())) {
               var1.setReturnValue(true);
            }
         } catch (ReflectiveOperationException var4) {
         }
      }
   }
}
