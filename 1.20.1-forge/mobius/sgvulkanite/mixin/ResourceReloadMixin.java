package mobius.sgvulkanite.mixin;

import java.util.concurrent.CompletableFuture;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class ResourceReloadMixin {
   @Inject(method = "reloadResourcePacks()Ljava/util/concurrent/CompletableFuture;", at = @At("RETURN"))
   private void sgvulkanite$reload(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      SGVulkanite.resourcesReloading((CompletableFuture<Void>)var1.getReturnValue());
   }
}
