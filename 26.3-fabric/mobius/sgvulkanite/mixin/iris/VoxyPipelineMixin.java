package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.compat.VoxyHolders;
import mobius.sgvulkanite.compat.VoxyLods;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.targets.RenderTargets;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = IrisRenderingPipeline.class, remap = false)
abstract class VoxyPipelineMixin implements VoxyHolders.Pipeline {
   @Shadow
   @Final
   private RenderTargets renderTargets;
   @Shadow
   @Final
   private CustomUniforms customUniforms;
   @Unique
   private @Nullable VoxyLods sgvulkanite$voxy;

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/uniforms/custom/CustomUniforms;optimise()V"))
   private void sgvulkanite$voxyLods(ProgramSet var1, CallbackInfo var2) {
      this.sgvulkanite$voxy = VoxyLods.create(
         ((VoxyHolders.ProgramSet)var1).sgvulkanite$voxyPatch(), (IrisRenderingPipeline)this, this.renderTargets, this.customUniforms
      );
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   private void sgvulkanite$closeVoxy(CallbackInfo var1) {
      if (this.sgvulkanite$voxy != null) {
         this.sgvulkanite$voxy.close();
         this.sgvulkanite$voxy = null;
      }
   }

   @Override
   public @Nullable VoxyLods sgvulkanite$voxyLods() {
      return this.sgvulkanite$voxy;
   }
}
