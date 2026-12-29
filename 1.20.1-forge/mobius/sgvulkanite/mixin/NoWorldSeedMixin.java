package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.OptionalLong;
import mobius.seedgen.pc67daf3f.CGhYUiugor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.CappedProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CappedProcessor.class)
abstract class NoWorldSeedMixin {
   @WrapOperation(method = "finalizeProcessing", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getSeed()J"))
   private long sgvulkanite$standInSeed(ServerLevel var1, Operation<Long> var2, @Local(argsOnly = true) ServerLevelAccessor var3) {
      if (var1 == null) {
         OptionalLong var4 = CGhYUiugor.worldSeedOf(var3);
         if (var4.isPresent()) {
            return var4.getAsLong();
         }
      }

      return (Long)var2.call(new Object[]{var1});
   }
}
