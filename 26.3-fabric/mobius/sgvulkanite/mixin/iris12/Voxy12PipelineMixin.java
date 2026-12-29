package mobius.sgvulkanite.mixin.iris12;

import mobius.sgvulkanite.compat.VoxyHolders;
import mobius.sgvulkanite.compat.iris12.IrisVoxyLods;
import mobius.sgvulkanite.p8d138c6b.CIBaVYmZcO;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.targets.RenderTargets;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = IrisRenderingPipeline.class, remap = false)
abstract class Voxy12PipelineMixin implements VoxyHolders.Pipeline12 {
   @Shadow
   @Final
   private RenderTargets renderTargets;
   @Unique
   private @Nullable IrisVoxyLods sgvulkanite$voxy12;

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/uniforms/custom/CustomUniforms;optimise()V"))
   private void sgvulkanite$voxyLods(ProgramSet var1, CallbackInfo var2) {
      this.sgvulkanite$voxy12 = IrisVoxyLods.create(((VoxyHolders.ProgramSet)var1).sgvulkanite$voxyPatch(), (IrisRenderingPipeline)this, this.renderTargets);
   }

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/backend/RenderBackend;finishCompilation()V"))
   private void sgvulkanite$prepareVoxy(ProgramSet var1, CallbackInfo var2) {
      IrisVoxyLods var3 = this.sgvulkanite$voxy12;
      if (var3 != null && !var3.prepare()) {
         var3.close();
         this.sgvulkanite$voxy12 = null;
      }
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   private void sgvulkanite$closeVoxy(CallbackInfo var1) {
      if (this.sgvulkanite$voxy12 != null) {
         this.sgvulkanite$voxy12.close();
         this.sgvulkanite$voxy12 = null;
      }
   }

   @Override
   public @Nullable CIBaVYmZcO sgvulkanite$voxyLods12() {
      IrisVoxyLods var1 = this.sgvulkanite$voxy12;
      return var1 != null && !var1.failed() ? var1 : null;
   }
}
