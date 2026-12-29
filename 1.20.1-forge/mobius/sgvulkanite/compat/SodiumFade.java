package mobius.sgvulkanite.compat;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CPgGREahnH;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.pe5bbb577.CReNmVTXmt;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL31;

public final class SodiumFade {
   private static final int UNIT = 8;
   private static final Int2ObjectOpenHashMap<int[]> LOCATIONS = new Int2ObjectOpenHashMap();
   public static int patched;
   private static volatile boolean vertexPatched;
   private static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.sodiumfade"));

   private SodiumFade() {
   }

   public static String patch(String var0, String var1) {
      if (var1 == null) {
         return null;
      }

      if ("blocks/block_layer_opaque.vsh".equals(var0)) {
         String var5 = "uniform vec3 u_RegionOffset;";
         String var6 = "vec3 position = _vert_position + translation;";
         if (var1.contains(var5) && var1.contains(var6)) {
            vertexPatched = true;
            patched++;
            return var1.replace(var5, var5 + "\nuniform ivec3 sgvk_CameraBlock;\nuniform vec3 sgvk_CameraFrac;\nflat out ivec2 sgvk_Chunk;")
               .replace(
                  var6,
                  var6
                     + "\n    vec3 sgvkSection = u_RegionOffset + _get_draw_translation(_draw_id) + sgvk_CameraFrac + vec3(8.0);\n    sgvk_Chunk = (ivec2(floor(sgvkSection.xz)) + sgvk_CameraBlock.xz) >> 4;"
               );
         } else {
            SGVulkanite.patchMissed("sodium fade vertex", !var1.contains(var5) ? var5 : var6);
            SGVulkanite.LOGGER.warn("SGVulkanite: The chunk vertex shader of Sodium is not the expected one, its sections will not fade");
            vertexPatched = false;
            return var1;
         }
      } else if ("blocks/block_layer_opaque.fsh".equals(var0)) {
         String var2 = "uniform sampler2D u_BlockTex;";
         String var3 = "fragColor = _linearFog(";
         if (vertexPatched && var1.contains(var2) && var1.contains(var3)) {
            patched++;
            String var4 = "if (sgvk_FadeOn != 0) {\n        ivec2 sgvkM = sgvk_Chunk - sgvk_FadeOrigin;\n        if (sgvkM.x >= 0 && sgvkM.y >= 0 && sgvkM.x < 128 && sgvkM.y < 128) {\n            int sgvkI = sgvkM.y * 128 + sgvkM.x;\n            uint sgvkState = (texelFetch(sgvk_Fade, sgvkI >> 4)[(sgvkI >> 2) & 3] >> uint((sgvkI & 3) * 8)) & 255u;\n            float sgvkFade = sgvkState >= 127u ? 1.0 : float(sgvkState) / 127.0;\n            uvec2 sgvkP = uvec2(gl_FragCoord.xy) & 3u;\n            uint sgvkV = sgvkP.x ^ sgvkP.y;\n            float sgvkD = (float((sgvkV & 1u) << 3 | (sgvkP.y & 1u) << 2 | (sgvkV & 2u) | (sgvkP.y & 2u) >> 1) + 0.5) / 16.0;\n            if (sgvkFade < 1.0 && sgvkD >= sgvkFade) discard;\n        }\n    }\n    ";
            return var1.replace(
                  var2, var2 + "\nflat in ivec2 sgvk_Chunk;\nuniform usamplerBuffer sgvk_Fade;\nuniform ivec2 sgvk_FadeOrigin;\nuniform int sgvk_FadeOn;"
               )
               .replace(var3, var4 + var3);
         }

         if (!var1.contains(var2) || !var1.contains(var3)) {
            SGVulkanite.patchMissed("sodium fade fragment", !var1.contains(var2) ? var2 : var3);
         }

         SGVulkanite.LOGGER.warn("SGVulkanite: The chunk fragment shader of Sodium is not the expected one, its sections will not fade");
         return var1;
      } else {
         return var1;
      }
   }

   public static void setup() {
      int var0 = GL31.glGetInteger(35725);
      if (var0 != 0) {
         int[] var1 = (int[])LOCATIONS.computeIfAbsent(
            var0,
            var0x -> new int[]{
               GL31.glGetUniformLocation(var0x, "sgvk_CameraBlock"),
               GL31.glGetUniformLocation(var0x, "sgvk_CameraFrac"),
               GL31.glGetUniformLocation(var0x, "sgvk_Fade"),
               GL31.glGetUniformLocation(var0x, "sgvk_FadeOrigin"),
               GL31.glGetUniformLocation(var0x, "sgvk_FadeOn")
            }
         );
         if (var1[4] >= 0) {
            CReNmVTXmt var2 = SGVulkanite.session();
            CwjcJoXDeI var3 = var2 == null ? null : var2.renderer();
            CmVZzDmnyo var4 = var3 == null ? null : var3.vanillaFadeBuffer();
            boolean var5 = ON && var4 != null && SGVulkanite.config().enabled && SGVulkanite.config().borderFade && SGVulkanite.FADE_MILLIS > 0L;
            GL31.glUniform1i(var1[4], var5 ? 1 : 0);
            GL31.glUniform1i(var1[2], 8);
            if (var5) {
               Vec3 var6 = Minecraft.m_91087_().f_91063_.m_109153_().m_90583_();
               int var7 = Mth.m_14107_(var6.f_82479_);
               int var8 = Mth.m_14107_(var6.f_82480_);
               int var9 = Mth.m_14107_(var6.f_82481_);
               GL31.glUniform3i(var1[0], var7, var8, var9);
               GL31.glUniform3f(var1[1], (float)(var6.f_82479_ - var7), (float)(var6.f_82480_ - var8), (float)(var6.f_82481_ - var9));
               GL31.glUniform2i(var1[3], var2.maskOriginX(), var2.maskOriginZ());
               int var10 = GL31.glGetInteger(34016);
               GL31.glActiveTexture(33992);
               GL31.glBindTexture(35882, ((CPgGREahnH)var4).texelsId());
               GL31.glActiveTexture(var10);
            }
         }
      }
   }
}
