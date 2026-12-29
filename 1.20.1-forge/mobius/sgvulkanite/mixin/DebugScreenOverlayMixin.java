package mobius.sgvulkanite.mixin;

import java.util.List;
import mobius.sgvulkanite.p5e399bb6.CxkBrSvvlF;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DebugScreenOverlay.class)
abstract class DebugScreenOverlayMixin {
   @Inject(method = "getGameInformation", at = @At("RETURN"))
   private void sgvulkanite$lodLines(CallbackInfoReturnable<List<String>> var1) {
      List var2 = (List)var1.getReturnValue();
      var2.addAll(CxkBrSvvlF.mSthDMzvQN());
   }
}
