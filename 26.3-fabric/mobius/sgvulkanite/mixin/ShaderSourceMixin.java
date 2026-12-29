package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.client.renderer.ShaderManager$Configs")
abstract class ShaderSourceMixin {
   private static final Pattern SODIUM_FADE_OUT = Pattern.compile("(\\w+)\\s*=\\s*\\(chunkFade < 0\\) \\? 1\\.0 : fade;");
   private static final Pattern SODIUM_FADE_IN = Pattern.compile("float factor = (\\w*[fF]ade\\w*);");

   @ModifyReturnValue(method = "getShader", at = @At("RETURN"))
   private String sgvulkanite$ditherFadeIn(String var1, Identifier var2, ShaderType var3) {
      if (var3 == ShaderType.VERTEX && "sodium".equals(var2.getNamespace()) && "blocks/block_layer_opaque".equals(var2.getPath())) {
         Matcher var5 = SODIUM_FADE_OUT.matcher(var1 == null ? "" : var1);
         if (!var5.find()) {
            SGVulkanite.patchMissed("sodium fade out", SODIUM_FADE_OUT.pattern());
            return var1;
         } else {
            return var1.substring(0, var5.start())
               + var5.group(1)
               + " = (chunkFade == -1) ? 1.0 : (chunkFade < -1 ? 1.0 - clamp(float(u_CurrentTime - (-chunkFade - 2)) * u_FadePeriodInv, 0.0, 1.0) : fade);"
               + var1.substring(var5.end());
         }
      } else {
         if (var3 != ShaderType.FRAGMENT) {
            return var1;
         }

         if ("minecraft".equals(var2.getNamespace()) && "core/terrain".equals(var2.getPath())) {
            return SGVulkanite.ditherFadeIn(var1, "color = mix(FogColor * vec4(1, 1, 1, color.a), color, chunkVisibility);", "chunkVisibility", "");
         }

         if ("sodium".equals(var2.getNamespace()) && "blocks/block_layer_opaque".equals(var2.getPath())) {
            Matcher var4 = SODIUM_FADE_IN.matcher(var1 == null ? "" : var1);
            if (!var4.find()) {
               SGVulkanite.patchMissed("chunk fade in", SODIUM_FADE_IN.pattern());
               return var1;
            } else {
               return SGVulkanite.ditherFadeIn(var1, var4.group(), var4.group(1), "float factor = 1.0;");
            }
         } else {
            return var1;
         }
      }
   }
}
