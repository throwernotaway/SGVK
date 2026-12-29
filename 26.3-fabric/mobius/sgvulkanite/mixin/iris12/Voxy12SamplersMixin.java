package mobius.sgvulkanite.mixin.iris12;

import com.google.common.collect.ImmutableSet;
import java.util.function.Supplier;
import mobius.sgvulkanite.compat.iris12.IrisVoxyLods;
import net.irisshaders.iris.gl.sampler.GlSampler;
import net.irisshaders.iris.gl.sampler.SamplerHolder;
import net.irisshaders.iris.gl.sampler.SamplerHolder.TextureBinding;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.targets.RenderTargetMipmapState;
import net.irisshaders.iris.targets.RenderTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.irisshaders.iris.samplers.IrisSamplers", remap = false)
abstract class Voxy12SamplersMixin {
   @Inject(
      method = "addRenderTargetSamplers(Lnet/irisshaders/iris/gl/sampler/SamplerHolder;Ljava/util/function/Supplier;Lnet/irisshaders/iris/targets/RenderTargets;ZLnet/irisshaders/iris/pipeline/WorldRenderingPipeline;Lnet/irisshaders/iris/targets/RenderTargetMipmapState;)V",
      at = @At("TAIL")
   )
   private static void sgvulkanite$voxyDepth(
      SamplerHolder var0,
      Supplier<ImmutableSet<Integer>> var1,
      RenderTargets var2,
      boolean var3,
      WorldRenderingPipeline var4,
      RenderTargetMipmapState var5,
      CallbackInfo var6
   ) {
      var0.addTextureSampler(
         new TextureBinding("sgvk/vxDepthTexOpaque", () -> IrisVoxyLods.depthView(var4, false), () -> GlSampler.NEAREST),
         false,
         new String[]{"vxDepthTexOpaque"}
      );
      var0.addTextureSampler(
         new TextureBinding("sgvk/vxDepthTexTrans", () -> IrisVoxyLods.depthView(var4, true), () -> GlSampler.NEAREST), false, new String[]{"vxDepthTexTrans"}
      );
   }
}
