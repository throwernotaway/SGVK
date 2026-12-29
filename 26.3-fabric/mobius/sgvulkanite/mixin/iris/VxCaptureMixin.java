package mobius.sgvulkanite.mixin.iris;

import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import mobius.sgvulkanite.compat.ShaderPacks;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LevelRenderer.class, priority = 100)
abstract class VxCaptureMixin {
   @Inject(method = "render", at = @At("HEAD"), order = 100)
   private void sgvulkanite$captureVoxy(
      GraphicsResourceAllocator var1, boolean var2, CameraRenderState var3, GpuBufferSlice var4, Vector4f var5, boolean var6, boolean var7, CallbackInfo var8
   ) {
      ShaderPacks.captureVoxy(var3.projectionMatrix, var3.viewRotationMatrix);
   }
}
