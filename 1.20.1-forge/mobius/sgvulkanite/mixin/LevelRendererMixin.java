package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CgZkprwoND;
import mobius.sgvulkanite.blaze.CqNcAbhwRY;
import mobius.sgvulkanite.blaze.CzHtwrGELl;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import mobius.sgvulkanite.pe5bbb577.CReNmVTXmt;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {
   @Shadow
   private ClientLevel f_109465_;
   private static final String SECTION_LAYER = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V";

   private boolean sgvulkanite$ours() {
      CReNmVTXmt var1 = SGVulkanite.session();
      return this.f_109465_ != null && var1 != null && var1.dimension() == this.f_109465_.m_46472_() && !SGVulkanite.otherLevel();
   }

   @Inject(method = "renderLevel", at = @At("HEAD"))
   private void sgvulkanite$viewIn(CallbackInfo var1) {
      SGVulkanite.viewIn();
   }

   @Inject(method = "renderLevel", at = @At("RETURN"))
   private void sgvulkanite$viewOut(CallbackInfo var1) {
      SGVulkanite.viewOut();
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
         ordinal = 0
      )
   )
   private void sgvulkanite$drawLods(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      CgZkprwoND var11 = SGVulkanite.lodFog();
      if (var11 != null && this.sgvulkanite$ours()) {
         try {
            SGVulkanite.drawLods(new CzHtwrGELl(CqNcAbhwRY.mdeHKiAgHw(var6)), new Matrix4f(var1.m_85850_().m_252922_()), var11);
         } finally {
            VulkanMod.settle();
         }
      } else if (var11 != null && this.f_109465_ != null && SGVulkanite.viewWithLods()) {
         SGVulkanite.drawLodView(new CzHtwrGELl(CqNcAbhwRY.mdeHKiAgHw(var6)), new Matrix4f(var1.m_85850_().m_252922_()), var11);
      }
   }

   @Inject(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
         ordinal = 2,
         shift = Shift.AFTER
      )
   )
   private void sgvulkanite$drawVoxyLods(CallbackInfo var1) {
      if (this.sgvulkanite$ours()) {
         SGVulkanite.drawVoxyLods();
      }
   }

   @Inject(
      method = "renderLevel",
      at = {
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
               ordinal = 3,
               shift = Shift.AFTER
            ),
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
               ordinal = 5,
               shift = Shift.AFTER
            )
      }
   )
   private void sgvulkanite$drawPackWater(CallbackInfo var1) {
      if (this.sgvulkanite$ours()) {
         SGVulkanite.drawPackWater();
      }
   }
}
