package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.mojang.renderpearl.backend.opengl.GlCommandEncoder")
abstract class GlCommandEncoderMeshMixin {
   @WrapOperation(
      method = "executeDrawIndirect",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/ARBMultiDrawIndirect;glMultiDrawElementsIndirect(IIJII)V"),
      require = 0
   )
   private void sgvulkanite$meshDraws(int var1, int var2, long var3, int var5, int var6, Operation<Void> var7) {
      CZnSWhZpSJ.dump();
      if (!CZnSWhZpSJ.runPending()) {
         var7.call(new Object[]{var1, var2, var3, var5, var6});
      }
   }

   @WrapOperation(
      method = "executeDrawIndirect",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/ARBDrawIndirect;glDrawElementsIndirect(IIJ)V"),
      require = 0
   )
   private void sgvulkanite$meshDraw(int var1, int var2, long var3, Operation<Void> var5) {
      CZnSWhZpSJ.dump();
      if (!CZnSWhZpSJ.runPending()) {
         var5.call(new Object[]{var1, var2, var3});
      }
   }

   @WrapOperation(
      method = "executeDraw",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL33C;glDrawElementsInstancedBaseVertex(IIIJII)V"),
      require = 0
   )
   private void sgvulkanite$meshWater(int var1, int var2, int var3, long var4, int var6, int var7, Operation<Void> var8) {
      if (!CZnSWhZpSJ.runPending()) {
         var8.call(new Object[]{var1, var2, var3, var4, var6, var7});
      }
   }

   @WrapOperation(
      method = "executeDraw",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/ARBBaseInstance;glDrawElementsInstancedBaseVertexBaseInstance(IIIJIII)V"),
      require = 0
   )
   private void sgvulkanite$meshWaterBase(int var1, int var2, int var3, long var4, int var6, int var7, int var8, Operation<Void> var9) {
      if (!CZnSWhZpSJ.runPending()) {
         var9.call(new Object[]{var1, var2, var3, var4, var6, var7, var8});
      }
   }
}
