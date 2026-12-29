package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperMain;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
abstract class PaperServerMixin {
   @Inject(method = "runServer", at = @At("HEAD"))
   private void sgvulkanite$running(CallbackInfo var1) {
      PaperMain.server = (MinecraftServer)this;
   }

   @Inject(method = "stopServer", at = @At("HEAD"))
   private void sgvulkanite$stopping(CallbackInfo var1) {
      PaperMain.stopping((MinecraftServer)this);
   }
}
