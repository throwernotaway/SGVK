package mobius.sgvulkanite.mixin.iris;

import com.mojang.blaze3d.vertex.PoseStack;
import mobius.sgvulkanite.compat.VoxyLods;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class VoxyCaptureMixin {
   @Inject(method = "renderLevel", at = @At("HEAD"), order = 100)
   private void sgvulkanite$captureVoxy(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      VoxyLods.capture(var9, new Matrix4f(var1.m_85850_().m_252922_()));
   }
}
