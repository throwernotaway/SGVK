package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.client.server.IntegratedServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IntegratedServer.class)
public abstract class HiddenWorldPlayerMixin {
   @Inject(method = "updatePermissions", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$notTheRealPlayer(CallbackInfo var1) {
      if (Multiplayer.hidden((IntegratedServer)this)) {
         var1.cancel();
      }
   }
}
