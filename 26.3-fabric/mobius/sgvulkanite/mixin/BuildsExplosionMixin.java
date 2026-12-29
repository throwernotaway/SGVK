package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerExplosion.class)
abstract class BuildsExplosionMixin {
   @Inject(method = "explode", at = @At("HEAD"))
   private void sgvulkanite$acting(CallbackInfoReturnable<Integer> var1) {
      ServerBuilds.enter();
   }

   @Inject(method = "explode", at = @At("RETURN"))
   private void sgvulkanite$done(CallbackInfoReturnable<Integer> var1) {
      ServerBuilds.exit();
   }
}
