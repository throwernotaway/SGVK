package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Queue;
import java.util.function.BooleanSupplier;
import net.minecraft.server.level.ChunkMap;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkMap.class)
abstract class UnloadQueueMixin {
   @Shadow
   @Final
   private Queue<Runnable> f_140125_;
   @Unique
   private int sgvulkanite$unloadsLeft;

   @Inject(method = "processUnloads", at = @At("HEAD"))
   private void sgvulkanite$countUnloads(BooleanSupplier var1, CallbackInfo var2) {
      this.sgvulkanite$unloadsLeft = this.f_140125_.size();
   }

   @WrapOperation(method = "processUnloads", at = @At(value = "INVOKE", target = "Ljava/util/function/BooleanSupplier;getAsBoolean()Z", ordinal = 1))
   private boolean sgvulkanite$onlyQueuedUnloads(BooleanSupplier var1, Operation<Boolean> var2) {
      return this.sgvulkanite$unloadsLeft-- > 0 && (Boolean)var2.call(new Object[]{var1});
   }
}
