package mobius.sgvulkanite.mixin.iris;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.nio.file.Path;
import mobius.sgvulkanite.compat.DhLods;
import net.irisshaders.iris.helpers.StringPair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.irisshaders.iris.shaderpack.ShaderPack", remap = false)
abstract class DhMacrosMixin {
   @ModifyExpressionValue(
      method = "<init>(Ljava/nio/file/Path;Ljava/util/Map;Lcom/google/common/collect/ImmutableList;)V",
      at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/IrisDefines;createIrisReplacements()Lcom/google/common/collect/ImmutableList;")
   )
   private ImmutableList<StringPair> sgvulkanite$dh(ImmutableList<StringPair> var1, @Local(argsOnly = true) Path var2) {
      return !DhLods.packWantsDh(var2) ? var1 : ImmutableList.builder().addAll(var1).add(new StringPair("DISTANT_HORIZONS", "")).build();
   }
}
