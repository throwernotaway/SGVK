package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import mobius.sgvulkanite.pe5bbb577.CsKnTvPfUv;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LevelRenderer.class)
abstract class PlayerViewCullMixin {
   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true)
   private PoseStack sgvulkanite$playerViewCullRotation(PoseStack var1) {
      CsKnTvPfUv.NWUtgxvWMS var2 = CsKnTvPfUv.eyes();
      if (var2 == null) {
         return var1;
      }

      PoseStack var3 = new PoseStack();
      var3.m_85850_().m_252922_().set(var2.view());
      return var3;
   }

   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private Matrix4f sgvulkanite$playerViewCullProjection(Matrix4f var1) {
      if (!CsKnTvPfUv.on) {
         return var1;
      }

      Minecraft var2 = Minecraft.m_91087_();
      return new Matrix4f(CsKnTvPfUv.fMNZMSnlzF.mjZdrFlwQs(CsKnTvPfUv.mmXFPSxDLK(var2), var1));
   }

   @ModifyVariable(method = "prepareCullFrustum", at = @At("HEAD"), argsOnly = true)
   private Vec3 sgvulkanite$playerViewCullPosition(Vec3 var1) {
      CsKnTvPfUv.NWUtgxvWMS var2 = CsKnTvPfUv.eyes();
      return var2 != null ? var2.pos() : var1;
   }
}
