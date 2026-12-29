package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import net.minecraft.util.thread.AbstractConsecutiveExecutor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractConsecutiveExecutor.class)
abstract class ConsecutiveExecutorMixin {
   private static final ThreadLocal<IdentityHashMap<Runnable, boolean[]>> INLINE = ThreadLocal.withInitial(IdentityHashMap::new);

   @WrapOperation(
      method = "registerForExecution",
      at = @At(value = "INVOKE", target = "Ljava/util/concurrent/Executor;execute(Ljava/lang/Runnable;)V", ordinal = 0)
   )
   private void sgvulkanite$oneAfterTheOther(Executor var1, Runnable var2, Operation<Void> var3) {
      IdentityHashMap var4 = INLINE.get();
      boolean[] var5 = (boolean[])var4.get(var2);
      if (var5 != null) {
         var5[0] = true;
      } else {
         var5 = new boolean[1];
         var4.put(var2, var5);

         try {
            do {
               var5[0] = false;
               var3.call(new Object[]{var1, var2});
            } while (var5[0]);
         } finally {
            var4.remove(var2);
         }
      }
   }
}
