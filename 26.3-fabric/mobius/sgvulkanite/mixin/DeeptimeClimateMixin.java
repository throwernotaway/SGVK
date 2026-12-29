package mobius.sgvulkanite.mixin;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "mobius.deeptime.worldgen.macro.ClimateModel", remap = false)
abstract class DeeptimeClimateMixin {
   private static volatile MethodHandle sgvulkanite$compute;
   private static volatile boolean sgvulkanite$missing;

   @Inject(method = "point", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$pointFar(int var1, int var2, CallbackInfoReturnable<Float> var3) {
      if (CPxCaHxYRh.here() && !sgvulkanite$missing) {
         try {
            MethodHandle var4 = sgvulkanite$compute;
            if (var4 == null) {
               var4 = MethodHandles.privateLookupIn(this.getClass(), MethodHandles.lookup())
                  .findVirtual(this.getClass(), "computeMoisture", MethodType.methodType(double.class, double.class, double.class));
               sgvulkanite$compute = var4;
            }

            var3.setReturnValue((float)(double)var4.invoke((Object)this, (double)(var1 * 64.0), (double)(var2 * 64.0)));
         } catch (Throwable var5) {
            sgvulkanite$missing = true;
         }
      }
   }
}
