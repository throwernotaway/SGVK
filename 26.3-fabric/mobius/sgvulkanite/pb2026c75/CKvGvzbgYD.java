package mobius.sgvulkanite.pb2026c75;

import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CKvGvzbgYD {
   private static final Pattern fSzMhkbOFv = Pattern.compile("#include <([a-z0-9_]+):([^>]+)>");

   private CKvGvzbgYD() {
   }

   public static String mobVxJjUYv(CKvGvzbgYD.Api var0, CKvGvzbgYD.Stage var1, String var2, String var3, Function<String, String> var4) {
      StringBuilder var5 = new StringBuilder("#version 460\n");
      if (var0.nv()) {
         var5.append("#define MESH_NV\n");
      }

      if (var0.vulkan()) {
         var5.append("#define MESH_VULKAN\n");
      }

      if (var1 == CKvGvzbgYD.Stage.TASK) {
         var5.append("#define MESH_TASK_OUT\n");
      }

      if (var1 == CKvGvzbgYD.Stage.FRAGMENT) {
         var5.append("#define SGVK_MESH\n#define MESH_FRAGMENT\n");
      } else {
         var5.append("#extension GL_KHR_shader_subgroup_basic : require\n#extension GL_KHR_shader_subgroup_ballot : require\n");
      }

      var5.append(var3);
      var5.append(mTQuYCrQKV("#include <sgvulkanite:meshapi.glsl>\n", var4, 0));
      if (var1 == CKvGvzbgYD.Stage.MESH) {
         var5.append(mTQuYCrQKV("#include <minecraft:projection.glsl>\n#include <sgvulkanite:lodframe.glsl>\n", var4, 0));
      }

      String var6 = (String)var4.apply(var2);
      if (var1 == CKvGvzbgYD.Stage.FRAGMENT) {
         var6 = mvDqJAjLyj(var6);
      }

      return var5 + mTQuYCrQKV(var6, var4, 0);
   }

   static String mTQuYCrQKV(String var0, Function<String, String> var1, int var2) {
      if (var2 > 8) {
         return var0;
      }

      Matcher var3 = fSzMhkbOFv.matcher(var0);
      StringBuilder var4 = new StringBuilder();

      while (var3.find()) {
         String var5 = "/assets/" + var3.group(1) + "/shaders/include/" + var3.group(2);
         var3.appendReplacement(var4, Matcher.quoteReplacement(mTQuYCrQKV((String)var1.apply(var5), var1, var2 + 1)));
      }

      var3.appendTail(var4);
      return var4.toString();
   }

   static String mvDqJAjLyj(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var5 : var0.split("\n", -1)) {
         if (!var5.startsWith("#version") && !var5.contains("GL_ARB_separate_shader_objects")) {
            var1.append(var5).append('\n');
         }
      }

      return var1.toString();
   }

   public enum Api {
      NV_GL,
      EXT_GL,
      EXT_VULKAN;

      boolean nv() {
         return this == NV_GL;
      }

      boolean vulkan() {
         return this == EXT_VULKAN;
      }
   }

   public enum Stage {
      TASK,
      MESH,
      FRAGMENT;
   }
}
