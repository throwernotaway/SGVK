package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Commands.class)
abstract class BuildsCommandMixin {
   @Inject(method = "performCommand", at = @At("HEAD"))
   private void sgvulkanite$acting(CallbackInfoReturnable<Integer> var1) {
      ServerBuilds.enter();
   }

   @Inject(method = "performCommand", at = @At("RETURN"))
   private void sgvulkanite$done(CallbackInfoReturnable<Integer> var1) {
      ServerBuilds.exit();
   }
}
