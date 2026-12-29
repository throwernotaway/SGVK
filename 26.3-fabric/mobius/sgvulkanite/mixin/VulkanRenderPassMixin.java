package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.backend.vulkan.Destroyable;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPass;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPipeline;
import it.unimi.dsi.fastutil.objects.ReferenceList;
import java.nio.LongBuffer;
import mobius.sgvulkanite.p07a3b245.CKvDuGgIRj;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import org.lwjgl.vulkan.VkAllocationCallbacks;
import org.lwjgl.vulkan.VkBufferViewCreateInfo;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkDevice;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VulkanRenderPass.class)
abstract class VulkanRenderPassMixin {
   @Shadow
   @Final
   private VulkanCommandEncoder encoder;
   @Shadow
   protected VulkanRenderPipeline pipeline;
   @Shadow
   private boolean anyDescriptorDirty;
   @Shadow
   @Final
   protected ReferenceList<Object> uniforms;
   @Shadow
   @Final
   private boolean hasDepth;
   @Unique
   private boolean sgvulkanite$kept;

   @WrapOperation(
      method = "pushDescriptors",
      at = @At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/VK12;vkCreateBufferView(Lorg/lwjgl/vulkan/VkDevice;Lorg/lwjgl/vulkan/VkBufferViewCreateInfo;Lorg/lwjgl/vulkan/VkAllocationCallbacks;Ljava/nio/LongBuffer;)I"
      )
   )
   private int sgvulkanite$keptView(VkDevice var1, VkBufferViewCreateInfo var2, VkAllocationCallbacks var3, LongBuffer var4, Operation<Integer> var5) {
      long var6 = var2.buffer();
      long var8 = CKvDuGgIRj.mjuLEeagXf(var6, var2.format(), var2.offset(), var2.range());
      if (var8 != 0L) {
         var4.put(0, var8);
         this.sgvulkanite$kept = true;
         return 0;
      } else {
         int var10 = (Integer)var5.call(new Object[]{var1, var2, var3, var4});
         this.sgvulkanite$kept = var10 == 0 && CKvDuGgIRj.miewstDlpA(var6, var2.format(), var2.offset(), var2.range(), var4.get(0), var1, this.encoder);
         return var10;
      }
   }

   @WrapOperation(
      method = "pushDescriptors",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/vulkan/VulkanCommandEncoder;queueForDestroy(Lcom/mojang/renderpearl/backend/vulkan/Destroyable;)V"
      )
   )
   private void sgvulkanite$keepKeptView(VulkanCommandEncoder var1, Destroyable var2, Operation<Void> var3) {
      if (this.sgvulkanite$kept) {
         this.sgvulkanite$kept = false;
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @WrapOperation(
      method = "drawIndexedIndirect",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/vulkan/VK12;vkCmdDrawIndexedIndirect(Lorg/lwjgl/vulkan/VkCommandBuffer;JJII)V")
   )
   private void sgvulkanite$meshIndirect(VkCommandBuffer var1, long var2, long var4, int var6, int var7, Operation<Void> var8) {
      if (CtsUICnAEl.mgxpkmVEAc(var1, this.pipeline, this.uniforms, this.hasDepth, this.encoder)) {
         this.anyDescriptorDirty = true;
      } else {
         var8.call(new Object[]{var1, var2, var4, var6, var7});
      }
   }

   @WrapOperation(
      method = "drawIndexed",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/vulkan/VK12;vkCmdDrawIndexed(Lorg/lwjgl/vulkan/VkCommandBuffer;IIIII)V")
   )
   private void sgvulkanite$meshDirect(VkCommandBuffer var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (CtsUICnAEl.mgxpkmVEAc(var1, this.pipeline, this.uniforms, this.hasDepth, this.encoder)) {
         this.anyDescriptorDirty = true;
      } else {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }
}
