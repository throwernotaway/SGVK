package mobius.sgvulkanite.mixin.iris;

import com.google.common.collect.ImmutableList.Builder;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.irisshaders.iris.shaderpack.include.ShaderPackSourceNames", remap = false)
abstract class VoxySourceNamesMixin {
   @WrapOperation(
      method = "findPotentialStarts",
      at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableList;builder()Lcom/google/common/collect/ImmutableList$Builder;")
   )
   private static Builder<String> sgvulkanite$voxyFiles(Operation<Builder<String>> var0) {
      Builder var1 = (Builder)var0.call(new Object[0]);
      var1.add(new String[]{"voxy.json", "voxy_opaque.glsl", "voxy_translucent.glsl"});
      return var1;
   }
}
