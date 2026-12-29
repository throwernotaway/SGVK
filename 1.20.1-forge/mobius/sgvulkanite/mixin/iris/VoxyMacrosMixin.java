package mobius.sgvulkanite.mixin.iris;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.irisshaders.iris.helpers.StringPair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.irisshaders.iris.gl.shader.StandardMacros", remap = false)
abstract class VoxyMacrosMixin {
   @ModifyReturnValue(method = "createStandardEnvironmentDefines", at = @At("RETURN"))
   private static ImmutableList<StringPair> sgvulkanite$voxy(ImmutableList<StringPair> var0) {
      return ImmutableList.builder().addAll(var0).add(new StringPair("VOXY", "2")).build();
   }
}
