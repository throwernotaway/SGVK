package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
abstract class CameraMixin {
   @ModifyArg(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setupPerspective(FFFFF)V"), index = 1)
   private float sgvulkanite$extendFarPlane(float var1) {
      return SGVulkanite.otherDimension() && !SGVulkanite.sidesOn() ? var1 : Math.max(var1, SGVulkanite.farPlaneBlocks());
   }

   @ModifyArg(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setupPerspective(FFFFF)V"), index = 2)
   private float sgvulkanite$testZoom(float var1) {
      return var1 / SGVulkanite.testZoom;
   }

   @Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
   private void sgvulkanite$testZoom(CallbackInfoReturnable<Float> var1) {
      if (SGVulkanite.testZoom != 1.0F) {
         var1.setReturnValue((Float)var1.getReturnValue() / SGVulkanite.testZoom);
      }
   }

   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true)
   private Matrix4fc sgvulkanite$playerViewCullRotation(Matrix4fc var1) {
      CUbLKSIWTX.NrPsFtSljL var2 = CUbLKSIWTX.eyes();
      return (Matrix4fc)(var2 != null ? var2.view() : var1);
   }

   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true)
   private Matrix4f sgvulkanite$playerViewCullProjection(Matrix4f var1) {
      if (!CUbLKSIWTX.on) {
         return var1;
      }

      Minecraft var2 = Minecraft.getInstance();
      return new Matrix4f(CUbLKSIWTX.fBBZSqbxAh.msTiJylEgZ(CUbLKSIWTX.mBoOLvPnig(var2), var1));
   }

   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true)
   private Vec3 sgvulkanite$playerViewCullPosition(Vec3 var1) {
      CUbLKSIWTX.NrPsFtSljL var2 = CUbLKSIWTX.eyes();
      return var2 != null ? var2.pos() : var1;
   }
}
