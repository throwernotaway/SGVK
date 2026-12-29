package mobius.sgvulkanite.mixin.iris;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.EnumMap;
import java.util.Map;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.irisshaders.iris.pipeline.programs.ShaderCreator", remap = false)
abstract class ShaderCreatorMixin {
   @ModifyExpressionValue(
      method = "create",
      at = @At(
         value = "INVOKE",
         target = "Lnet/irisshaders/iris/pipeline/transform/TransformPatcher;patchVanilla(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/irisshaders/iris/gl/blending/AlphaTest;ZZZLnet/irisshaders/iris/gl/state/ShaderAttributeInputs;Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;Ljava/util/Set;)Ljava/util/Map;"
      )
   )
   private static Map<PatchShaderType, String> sgvulkanite$terrainFadedIn(Map<PatchShaderType, String> var0, @Local(argsOnly = true) ShaderKey var1) {
      if (var1 != ShaderKey.TERRAIN_SOLID && var1 != ShaderKey.TERRAIN_CUTOUT && var1 != ShaderKey.TERRAIN_TRANSLUCENT) {
         return var0;
      }

      EnumMap var2 = new EnumMap(PatchShaderType.class);
      var0.forEach(
         (var1x, var2x) -> var2.put(
            var1x, var2x == null ? null : var2x.replaceAll("const\\s+float\\s+mc_chunkFade\\s*=[^;]*;", "const float mc_chunkFade = 1.0;")
         )
      );
      return var2;
   }
}
