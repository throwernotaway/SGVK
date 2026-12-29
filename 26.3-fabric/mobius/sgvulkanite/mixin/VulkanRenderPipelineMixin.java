package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.backend.api.BackendRenderPipeline.CreateInfo;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPipeline;
import java.nio.LongBuffer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import org.lwjgl.vulkan.VkAllocationCallbacks;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo.Buffer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VulkanRenderPipeline.class)
abstract class VulkanRenderPipelineMixin {
   @Shadow
   @Final
   private VulkanDevice device;
   @Shadow
   @Final
   private long withDepthPipeline;
   @Shadow
   @Final
   private long withoutDepthPipeline;

   @WrapOperation(
      method = "compile",
      at = @At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/VK12;vkCreateGraphicsPipelines(Lorg/lwjgl/vulkan/VkDevice;JLorg/lwjgl/vulkan/VkGraphicsPipelineCreateInfo$Buffer;Lorg/lwjgl/vulkan/VkAllocationCallbacks;Ljava/nio/LongBuffer;)I"
      )
   )
   private static int sgvulkanite$meshTwin(
      VkDevice var0,
      long var1,
      Buffer var3,
      VkAllocationCallbacks var4,
      LongBuffer var5,
      Operation<Integer> var6,
      @Local(argsOnly = true) VulkanDevice var7,
      @Local(argsOnly = true) CreateInfo var8
   ) {
      int var9 = (Integer)var6.call(new Object[]{var0, var1, var3, var4, var5});
      if (var9 == 0) {
         try {
            CtsUICnAEl.mKnShdqDLH(var7, var8.name(), var3, var5.get(0));
         } catch (RuntimeException | LinkageError var11) {
            SGVulkanite.LOGGER.warn("SGVK D0232 {}", var8.name(), var11);
         }
      }

      return var9;
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   private void sgvulkanite$meshTwinsToo(CallbackInfo var1) {
      CtsUICnAEl.momPYZltEz(this.device.vkDevice(), this.withDepthPipeline);
      CtsUICnAEl.momPYZltEz(this.device.vkDevice(), this.withoutDepthPipeline);
   }
}
