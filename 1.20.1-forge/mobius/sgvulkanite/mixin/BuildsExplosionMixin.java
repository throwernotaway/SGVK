package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.ServerBuilds;
import net.minecraft.world.level.Explosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Explosion.class)
abstract class BuildsExplosionMixin {
   @Inject(method = "finalizeExplosion", at = @At("HEAD"))
   private void sgvulkanite$acting(boolean var1, CallbackInfo var2) {
      ServerBuilds.enter();
   }

   @Inject(method = "finalizeExplosion", at = @At("RETURN"))
   private void sgvulkanite$done(boolean var1, CallbackInfo var2) {
      ServerBuilds.exit();
   }
}
