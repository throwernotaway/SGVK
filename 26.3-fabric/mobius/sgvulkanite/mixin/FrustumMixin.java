package mobius.sgvulkanite.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Frustum.class)
abstract class FrustumMixin {
   @ModifyVariable(method = "calculateFrustum", at = @At("HEAD"), argsOnly = true)
   private Matrix4f sgvulkanite$finitePlanes(Matrix4f var1) {
      return var1.m22() == 1.0F && var1.m23() == -1.0F ? new Matrix4f(var1).m22(Math.nextUp(1.0F)) : var1;
   }
}
