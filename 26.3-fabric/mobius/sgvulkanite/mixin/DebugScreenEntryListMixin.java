package mobius.sgvulkanite.mixin;

import java.util.Map;
import mobius.sgvulkanite.p8d138c6b.CWYRLoJDtx;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenEntryList.class)
abstract class DebugScreenEntryListMixin {
   @Shadow
   @Final
   private Map<Identifier, DebugScreenEntryStatus> allStatuses;

   @Inject(method = "rebuildCurrentList", at = @At("HEAD"))
   private void sgvulkanite$showLods(CallbackInfo var1) {
      this.allStatuses.putIfAbsent(CWYRLoJDtx.ID, DebugScreenEntryStatus.IN_OVERLAY);
   }
}
