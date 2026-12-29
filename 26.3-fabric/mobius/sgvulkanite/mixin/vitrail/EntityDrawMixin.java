package mobius.sgvulkanite.mixin.vitrail;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import dev.vitrail.glsl.PackProgram.Loaded;
import dev.vitrail.pack.target.TargetPlan;
import dev.vitrail.pack.target.ChainPlan.Attachment;
import java.lang.reflect.Constructor;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.VitrailVoxy;
import mobius.sgvulkanite.compat.VoxyPatch;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.render.EntityDraw", remap = false)
abstract class EntityDrawMixin implements VitrailVoxy.Holder {
   @Shadow
   @Final
   private static Map<Object, Object> FIXED;
   @Shadow
   @Final
   private Path packPath;
   @Shadow
   @Final
   private String place;
   @Shadow
   @Final
   private TargetPlan chainTargets;
   @Shadow
   @Final
   private Map<String, Object> programs;

   @Inject(method = "<clinit>", at = @At("RETURN"))
   private static void sgvulkanite$lodWater(CallbackInfo var0) {
      sgvulkanite$fixed();
   }

   @Inject(method = "rotate", at = @At("TAIL"))
   private void sgvulkanite$lodWaterAgain(CallbackInfo var1) {
      sgvulkanite$fixed();
   }

   @Unique
   private static void sgvulkanite$fixed() {
      try {
         Class var0 = Class.forName("dev.vitrail.render.EntityDraw$Element");
         Class var1 = Class.forName("dev.vitrail.pack.model.AlphaTest");
         Constructor var2 = var0.getDeclaredConstructor(RenderPipeline.class, String.class, String.class, var1);
         var2.setAccessible(true);
         Object var3 = var1.getField("ONE_TENTH").get(null);
         Object var4 = var1.getField("OFF").get(null);
         FIXED.put(ShaderPacks.vitrailWater(), var2.newInstance(ShaderPacks.vitrailWater(), "sgvulkanite_lod_water", "gbuffers_water", var3));
         FIXED.put(VitrailVoxy.OPAQUE_PIPELINE, var2.newInstance(VitrailVoxy.OPAQUE_PIPELINE, "sgvulkanite_voxy_opaque", "sgvulkanite_voxy_opaque", var4));
         FIXED.put(
            VitrailVoxy.TRANSLUCENT_PIPELINE,
            var2.newInstance(VitrailVoxy.TRANSLUCENT_PIPELINE, "sgvulkanite_voxy_translucent", "sgvulkanite_voxy_translucent", var4)
         );
      } catch (ReflectiveOperationException var5) {
         SGVulkanite.LOGGER.warn("Vitrail changed, the LOD water stays without the pack's water program", var5);
      }
   }

   @Inject(method = "writes", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$voxyWrites(@Coerce Object var1, Loaded var2, CallbackInfoReturnable<List<Attachment>> var3) {
      if (VitrailVoxy.ours(var2.path())) {
         var3.setReturnValue(VitrailVoxy.writes(this.chainTargets, this.packPath, this.place, var2.path()));
      }
   }

   @Override
   public @Nullable VoxyPatch sgvulkanite$voxy() {
      return this.programs.containsKey("sgvulkanite_voxy_opaque") ? VitrailVoxy.patchFor(this.packPath, this.place) : null;
   }

   @WrapOperation(method = "record", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;drawIndexed(IIIII)V"))
   private void sgvulkanite$lodDraws(RenderPass var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      Consumer var8 = ShaderPacks.vitrailDraws;
      if (var8 != null) {
         var8.accept(var1);
      } else {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }
}
