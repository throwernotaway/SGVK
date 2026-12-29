package mobius.sgvulkanite.paper.mixin;

import java.util.function.BooleanSupplier;
import mobius.sgvulkanite.paper.PaperMain;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
abstract class PaperTickMixin {
   @Inject(method = "tickServer", at = @At("HEAD"))
   private void sgvulkanite$tickStart(BooleanSupplier var1, CallbackInfo var2) {
      PaperMain.tickStart((MinecraftServer)this);
   }

   @Inject(method = "tickServer", at = @At("TAIL"))
   private void sgvulkanite$tickEnd(BooleanSupplier var1, CallbackInfo var2) {
      PaperMain.tickEnd((MinecraftServer)this);
   }
}
