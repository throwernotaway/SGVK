package mobius.sgvulkanite.mixin.iris;

import com.google.common.collect.ImmutableSet;
import java.util.function.Supplier;
import mobius.sgvulkanite.compat.VoxyLods;
import net.irisshaders.iris.gl.sampler.SamplerHolder;
import net.irisshaders.iris.gl.texture.TextureType;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.targets.RenderTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.irisshaders.iris.samplers.IrisSamplers", remap = false)
abstract class VoxySamplersMixin {
   @Inject(method = "addRenderTargetSamplers", at = @At("TAIL"))
   private static void sgvulkanite$voxyDepth(
      SamplerHolder var0, Supplier<ImmutableSet<Integer>> var1, RenderTargets var2, boolean var3, WorldRenderingPipeline var4, CallbackInfo var5
   ) {
      var0.addDynamicSampler(TextureType.TEXTURE_2D, () -> VoxyLods.depthTexture(var4, false), VoxyLods.nearest(), new String[]{"vxDepthTexOpaque"});
      var0.addDynamicSampler(TextureType.TEXTURE_2D, () -> VoxyLods.depthTexture(var4, true), VoxyLods.nearest(), new String[]{"vxDepthTexTrans"});
   }
}
