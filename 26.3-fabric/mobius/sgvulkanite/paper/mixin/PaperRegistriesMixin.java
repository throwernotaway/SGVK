package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperMain;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BuiltInRegistries.class)
abstract class PaperRegistriesMixin {
   @Inject(method = "freeze", at = @At("HEAD"))
   private static void sgvulkanite$start(CallbackInfo var0) {
      PaperMain.init();
   }
}
