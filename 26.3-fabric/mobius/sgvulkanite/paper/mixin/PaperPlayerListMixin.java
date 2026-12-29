package mobius.sgvulkanite.paper.mixin;

import mobius.sgvulkanite.paper.PaperMain;
import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
abstract class PaperPlayerListMixin {
   @Inject(method = "placeNewPlayer", at = @At("TAIL"))
   private void sgvulkanite$placed(Connection var1, ServerPlayer var2, CommonListenerCookie var3, CallbackInfo var4) {
      PaperMain.placed(var2);
   }
}
