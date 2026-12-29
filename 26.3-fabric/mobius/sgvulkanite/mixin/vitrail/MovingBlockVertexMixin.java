package mobius.sgvulkanite.mixin.vitrail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.vitrail.glsl.MovingBlockVertex", remap = false)
abstract class MovingBlockVertexMixin {
   @Inject(method = "prologue", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$fadedIn(CallbackInfoReturnable<List<String>> var0) {
      ArrayList var1 = new ArrayList((Collection)var0.getReturnValue());
      String var2 = "float(int(round(Color.a * 255.0)) + 256 * (int(round(-Normal.w * 127.0)) - 1))";
      var1.replaceAll(var1x -> {
         if (var1x.startsWith("float mc_chunkFade = ")) {
            return "float mc_chunkFade = 1.0;";
         }

         if (var1x.equals("#define of_Color Color")) {
            return "#define of_Color (Normal.w < -0.004 ? vec4(Color.rgb, 1.0) : Color)";
         }

         int var2x = var1x.indexOf(" mc_Entity = ");
         if (var2x > 0 && var1x.endsWith(";")) {
            String var3 = var1x.substring(0, var2x);
            String var4 = var1x.substring(var2x + " mc_Entity = ".length(), var1x.length() - 1);

            String var5 = switch (var3) {
               case "float" -> var2;
               case "int" -> "int(" + var2 + ")";
               case "vec2" -> "vec2(" + var2 + ", -1.0)";
               case "vec3" -> "vec3(" + var2 + ", -1.0, 0.0)";
               case "vec4" -> "vec4(" + var2 + ", -1.0, 0.0, 1.0)";
               case "ivec2" -> "ivec2(int(" + var2 + "), -1)";
               case "ivec3" -> "ivec3(int(" + var2 + "), -1, 0)";
               case "ivec4" -> "ivec4(int(" + var2 + "), -1, 0, 1)";
               default -> null;
            };
            return var5 == null ? var1x : "#define mc_Entity (Normal.w < -0.004 ? " + var5 + " : " + var4 + ")";
         } else {
            return var1x;
         }
      });
      var0.setReturnValue(List.copyOf(var1));
   }
}
