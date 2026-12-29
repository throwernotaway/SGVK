package mobius.sgvulkanite.mixin.sodium;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.jellysquid.mods.sodium.client.gl.shader.ShaderLoader;
import mobius.sgvulkanite.compat.SodiumFade;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ShaderLoader.class, remap = false)
abstract class ShaderLoaderMixin {
   @ModifyReturnValue(method = "getShaderSource", at = @At("RETURN"))
   private static String sgvulkanite$fade(String var0, ResourceLocation var1) {
      return SodiumFade.patch(var1.m_135815_(), var0);
   }
}
