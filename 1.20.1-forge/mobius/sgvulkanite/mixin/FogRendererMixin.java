package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.FogRenderer.FogMode;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FogRenderer.class, priority = 500)
abstract class FogRendererMixin {
   private static final float EDGE_FOG_START = 0.6F;

   @Inject(method = "setupFog", at = @At("TAIL"))
   private static void sgvulkanite$fitFogToLods(Camera var0, FogMode var1, float var2, boolean var3, float var4, CallbackInfo var5) {
      if (var1 == FogMode.FOG_TERRAIN) {
         float var6 = RenderSystem.getShaderFogStart();
         float var7 = RenderSystem.getShaderFogEnd();
         boolean var8 = RenderSystem.getShaderFogShape() == FogShape.SPHERE;
         float[] var9 = RenderSystem.getShaderFogColor();
         Vector4f var10 = new Vector4f(var9[0], var9[1], var9[2], var9[3]);
         float var11 = SGVulkanite.fogEndBlocks();
         if (var11 <= 0.0F) {
            SGVulkanite.setFog(var8 ? var7 : 0.0F, var8 ? 0.0F : var7, var10);
            SGVulkanite.setLodFog(
               var10, var8 ? var6 : Float.MAX_VALUE, var8 ? var7 : Float.MAX_VALUE, var8 ? Float.MAX_VALUE : var6, var8 ? Float.MAX_VALUE : var7
            );
         } else {
            SGVulkaniteConfig.FogMode var12 = SGVulkanite.config().fogMode;
            boolean var13 = var12 == SGVulkaniteConfig.FogMode.FOG || var12 == SGVulkaniteConfig.FogMode.FOG_AND_FADE;
            boolean var14 = var12 == SGVulkaniteConfig.FogMode.FADE || var12 == SGVulkaniteConfig.FogMode.FOG_AND_FADE;
            float var15 = var11 * 0.6F;
            float var16 = var13 ? var15 : var11 * 4.0F;
            float var17 = var13 ? var11 : var11 * 8.0F;
            FogType var18 = var0.m_167685_();
            boolean var19 = var18 == FogType.NONE && !impaired(var0);
            float var20;
            float var21;
            if (!var19) {
               var20 = var6;
               var21 = var7;
            } else if (var3 && var14) {
               float var22 = Math.max(1.0F, var11 / Math.max(var2, 1.0F));
               var20 = var6 * var22;
               var21 = var7 * var22;
            } else {
               var20 = var16;
               var21 = var17;
            }

            SGVulkanite.setLodFog(var10, var20, var21, var16, var17);
            SGVulkanite.setFog(var21, var17, var10);
            if (var19) {
               if (var3) {
                  RenderSystem.setShaderFogStart(var20);
                  RenderSystem.setShaderFogEnd(var21);
               } else {
                  RenderSystem.setShaderFogStart(var16);
                  RenderSystem.setShaderFogEnd(var17);
                  RenderSystem.setShaderFogShape(FogShape.CYLINDER);
               }
            }
         }
      }
   }

   private static boolean impaired(Camera var0) {
      return !(var0.m_90592_() instanceof LivingEntity var1) ? false : var1.m_21023_(MobEffects.f_19610_) || var1.m_21023_(MobEffects.f_216964_);
   }
}
