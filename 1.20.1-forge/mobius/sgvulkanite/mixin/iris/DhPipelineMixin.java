package mobius.sgvulkanite.mixin.iris;

import mobius.sgvulkanite.compat.DhLods;
import mobius.sgvulkanite.compat.VoxyHolders;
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
abstract class DhPipelineMixin implements VoxyHolders.DhPipeline {
   @Shadow
   @Final
   private RenderTargets renderTargets;
   @Shadow
   @Final
   private CustomUniforms customUniforms;
   @Unique
   private @Nullable DhLods sgvulkanite$dh;

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/uniforms/custom/CustomUniforms;optimise()V"))
   private void sgvulkanite$dhLods(ProgramSet var1, CallbackInfo var2) {
      this.sgvulkanite$dh = DhLods.create((IrisRenderingPipeline)this, this.renderTargets, this.customUniforms);
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   private void sgvulkanite$closeDh(CallbackInfo var1) {
      if (this.sgvulkanite$dh != null) {
         this.sgvulkanite$dh.close();
         this.sgvulkanite$dh = null;
      }
   }

   @Override
   public @Nullable DhLods sgvulkanite$dhLods() {
      return this.sgvulkanite$dh;
   }
}
