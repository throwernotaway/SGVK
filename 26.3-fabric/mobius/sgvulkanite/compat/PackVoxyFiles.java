package mobius.sgvulkanite.compat;

import java.util.function.Function;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL11C;

public final class PackVoxyFiles {
   private static boolean saidOff;
   private static int samplerUnits = -1;
   private static boolean saidSamplers;

   private PackVoxyFiles() {
   }

   public static @Nullable VoxyPatch readPatch(AbsolutePackPath var0, Function<AbsolutePackPath, String> var1) {
      try {
         return VoxyPatch.read(
            (String)var1.apply(var0.resolve("voxy.json")),
            (String)var1.apply(var0.resolve("voxy_opaque.glsl")),
            (String)var1.apply(var0.resolve("voxy_translucent.glsl")),
            (String)var1.apply(var0.resolve("voxy_taa.glsl"))
         );
      } catch (RuntimeException var3) {
         SGVulkanite.LOGGER.warn("The voxy.json of the shader pack in {} could not be read, LODs use its terrain programs instead", var0.getPathString(), var3);
         return null;
      }
   }

   public static boolean enoughSamplers() {
      if (CVoUnjoBDF.device() != null || Boolean.getBoolean("sgvulkanite.voxyanysamplers")) {
         return true;
      }

      if (samplerUnits < 0) {
         try {
            samplerUnits = GL11C.glGetInteger(34930);
         } catch (RuntimeException var1) {
            return true;
         }
      }

      if (samplerUnits <= 16 && !saidSamplers) {
         saidSamplers = true;
         SGVulkanite.LOGGER.info("SGVK D0087 {}", samplerUnits);
      }

      return samplerUnits > 16;
   }

   public static boolean usable() {
      if (!Boolean.getBoolean("sgvulkanite.novoxy")) {
         return true;
      }

      if (!saidOff) {
         saidOff = true;
         SGVulkanite.LOGGER.info("Shader packs w/ voxy support take the old path (-Dsgvulkanite.novoxy)");
      }

      return false;
   }
}
