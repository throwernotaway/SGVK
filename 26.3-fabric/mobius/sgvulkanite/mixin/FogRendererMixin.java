package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FogRenderer.class, priority = 500)
abstract class FogRendererMixin {
   private static final float EDGE_FOG_START = 0.6F;
   private static final float VANILLA_FOG_END = 1024.0F;

   @Inject(method = "setupFog", at = @At("RETURN"))
   private void sgvulkanite$fitFogToLods(Camera var1, int var2, DeltaTracker var3, float var4, ClientLevel var5, CallbackInfoReturnable<FogData> var6) {
      FogData var7 = (FogData)var6.getReturnValue();
      SGVulkanite.fogTrace = "level "
         + (var5 == null ? "none" : var5.dimension().identifier().getPath())
         + " depth "
         + SGVulkanite.viewDepth
         + " rd "
         + var7.renderDistanceStart
         + ".."
         + var7.renderDistanceEnd
         + " env "
         + var7.environmentalStart
         + ".."
         + var7.environmentalEnd
         + " sky "
         + var7.skyEnd
         + " | "
         + SGVulkanite.fogTrace.split(" \\| ")[0];
      if (!SGVulkanite.otherDimension() || SGVulkanite.sidesOn()) {
         float var8 = SGVulkanite.fogEndBlocks();
         FogData var9 = (FogData)var6.getReturnValue();
         if (var8 <= 0.0F) {
            SGVulkanite.setFog(var9);
         } else {
            SGVulkaniteConfig.FogMode var10 = SGVulkanite.config().fogMode;
            boolean var11 = var10 == SGVulkaniteConfig.FogMode.FOG || var10 == SGVulkaniteConfig.FogMode.FOG_AND_FADE;
            boolean var12 = var10 == SGVulkaniteConfig.FogMode.FADE || var10 == SGVulkaniteConfig.FogMode.FOG_AND_FADE;
            float var13 = var8 * 0.6F;
            var9.renderDistanceStart = var11 ? var13 : var8 * 4.0F;
            var9.renderDistanceEnd = var11 ? var8 : var8 * 8.0F;
            FogType var14 = var1.getFluidInCamera();
            boolean var15 = (var14 == FogType.NONE || var14 == FogType.ATMOSPHERIC) && !impaired(var1);
            if (var15 && var12) {
               float var16 = var8 / 1024.0F;
               if (var16 > 1.0F) {
                  var9.environmentalStart *= var16;
                  var9.environmentalEnd *= var16;
                  var9.skyEnd *= var16;
                  var9.cloudEnd *= var16;
               }
            } else if (var15) {
               var9.environmentalStart = var11 ? var13 : var8 * 4.0F;
               var9.environmentalEnd = var11 ? var8 : var8 * 8.0F;
               var9.skyEnd = Math.max(var9.skyEnd, var9.environmentalEnd);
               var9.cloudEnd = Math.max(var9.cloudEnd, var9.environmentalEnd);
            }

            SGVulkanite.setFog(var9);
         }
      }
   }

   private static boolean impaired(Camera var0) {
      if (!(var0.entity() instanceof LivingEntity var1)) {
         return false;
      } else {
         Holder var3 = MobEffects.BLINDNESS;
         return var1.hasEffect(var3) || var1.hasEffect(MobEffects.DARKNESS);
      }
   }
}
