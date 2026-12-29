package mobius.sgvulkanite.compat;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.jspecify.annotations.Nullable;

public record VoxyPatch(
   int[] opaqueDrawBuffers,
   int[] translucentDrawBuffers,
   List<String> uniforms,
   Map<String, String> samplers,
   Map<Integer, String> ssbos,
   @Nullable Map<Integer, String[]> blending,
   @Nullable String taaOffset,
   boolean excludeLodsFromVanillaDepth,
   float renderScaleX,
   float renderScaleY,
   boolean useViewportDims,
   boolean skipShaderDepthHackFix,
   String opaque,
   @Nullable String translucent
) {
   public static final int VERSION = 1;
   public static final String JSON = "voxy.json";
   public static final String OPAQUE = "voxy_opaque.glsl";
   public static final String TRANSLUCENT = "voxy_translucent.glsl";
   public static final String TAA = "voxy_taa.glsl";

   public static @Nullable VoxyPatch read(@Nullable String var0, @Nullable String var1, @Nullable String var2, @Nullable String var3) {
      if (var0 != null && !var0.isBlank()) {
         JsonObject var4 = parse(var0);
         int var5 = var4.has("version") ? var4.get("version").getAsInt() : 0;
         if (var5 != 1) {
            throw new IllegalStateException("voxy.json version " + var5 + ", only 1 is known");
         }

         if (var1 == null) {
            var1 = string(var4, "opaquePatchData");
         }

         if (var2 == null) {
            var2 = string(var4, "translucentPatchData");
         }

         String var6 = var3 != null ? var3 : string(var4, "taaOffset");
         int[] var7 = ints(var4, "opaqueDrawBuffers");
         int[] var8 = ints(var4, "translucentDrawBuffers");
         if (var1 != null && var7 != null && var8 != null && var4.has("uniforms")) {
            ArrayList var9 = new ArrayList();

            for (JsonElement var11 : var4.getAsJsonArray("uniforms")) {
               var9.add(var11.getAsString());
            }

            LinkedHashMap var19 = new LinkedHashMap();
            JsonElement var20 = var4.get("samplers");
            if (var20 != null && var20.isJsonArray()) {
               for (JsonElement var23 : var20.getAsJsonArray()) {
                  var19.put(var23.getAsString(), defaultSamplerType(var23.getAsString()));
               }
            } else if (var20 != null && var20.isJsonObject()) {
               for (Entry var13 : var20.getAsJsonObject().entrySet()) {
                  var19.put(
                     (String)var13.getKey(),
                     ((JsonElement)var13.getValue()).isJsonNull() ? defaultSamplerType((String)var13.getKey()) : ((JsonElement)var13.getValue()).getAsString()
                  );
               }
            }

            LinkedHashMap var22 = new LinkedHashMap();
            if (var4.has("ssbos") && var4.get("ssbos").isJsonObject()) {
               for (Entry var14 : var4.getAsJsonObject("ssbos").entrySet()) {
                  var22.put(Integer.parseInt(((String)var14.getKey()).trim()), ((JsonElement)var14.getValue()).getAsString());
               }
            }

            LinkedHashMap var25 = null;
            JsonElement var26 = var4.get("blending");
            if (var26 != null && var26.isJsonObject()) {
               var25 = new LinkedHashMap();

               for (Entry var16 : var26.getAsJsonObject().entrySet()) {
                  int var17 = Integer.parseInt(((String)var16.getKey()).trim());
                  if (var17 != -1 && (var17 < 0 || var17 >= var8.length)) {
                     throw new IllegalStateException("voxy.json blending for buffer " + var17 + ", only " + var8.length + " translucent buffers");
                  }

                  var25.put(var17, factors((JsonElement)var16.getValue()));
               }
            } else if (var26 != null && var26.isJsonPrimitive()) {
               var25 = new LinkedHashMap();
               var25.put(-1, factors(var26));
            }

            float var27 = 1.0F;
            float var28 = 1.0F;
            JsonElement var29 = var4.get("renderScale");
            if (var29 != null && var29.isJsonArray()) {
               JsonArray var18 = var29.getAsJsonArray();
               if (var18.size() == 1) {
                  var27 = var28 = var18.get(0).getAsFloat();
               } else if (var18.size() >= 2) {
                  var27 = Math.max(0.01F, var18.get(0).getAsFloat());
                  var28 = Math.max(0.01F, var18.get(1).getAsFloat());
               }
            }

            return new VoxyPatch(
               var7,
               var8,
               var9,
               var19,
               var22,
               var25,
               var6,
               bool(var4, "excludeLodsFromVanillaDepth"),
               var27,
               var28,
               bool(var4, "useViewportDims"),
               bool(var4, "skipShaderDepthHackFix"),
               var1,
               var2
            );
         } else {
            throw new IllegalStateException("voxy.json needs opaqueDrawBuffers, translucentDrawBuffers, uniforms and an opaque patch");
         }
      } else {
         return null;
      }
   }

   private static String @Nullable [] factors(JsonElement var0) {
      if (var0.isJsonArray()) {
         JsonArray var3 = var0.getAsJsonArray();
         return var3.size() < 4
            ? null
            : new String[]{var3.get(0).getAsString(), var3.get(1).getAsString(), var3.get(2).getAsString(), var3.get(3).getAsString()};
      }

      String var1 = var0.getAsString().trim();
      if (var1.equalsIgnoreCase("off")) {
         return null;
      }

      String[] var2 = var1.split("\\s+");
      return var2.length < 4 ? null : new String[]{var2[0], var2[1], var2[2], var2[3]};
   }

   private static String defaultSamplerType(String var0) {
      return var0.equals("shadowtex") ? "sampler2DShadow" : "sampler2D";
   }

   private static JsonObject parse(String var0) {
      String var1 = var0.replace("\\", "\\\\").replace("void _cfi_ignoreMarker() {}", "");
      StringBuilder var2 = new StringBuilder(var1.length() + 64);

      for (String var6 : var1.split("\n", -1)) {
         int var7 = var6.indexOf("//");
         if (var7 >= 0) {
            var2.append(var6, 0, var7).append(var6.substring(var7).replace("\"", "\\\""));
         } else {
            var2.append(var6);
         }

         var2.append('\n');
      }

      JsonReader var8 = new JsonReader(new StringReader(var2.toString()));
      var8.setLenient(true);
      return JsonParser.parseReader(var8).getAsJsonObject();
   }

   private static @Nullable String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsString() : null;
   }

   private static boolean bool(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() && var2.getAsBoolean();
   }

   private static int @Nullable [] ints(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonArray()) {
         JsonArray var3 = var2.getAsJsonArray();
         int[] var4 = new int[var3.size()];

         for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = var3.get(var5).getAsInt();
         }

         return var4;
      } else {
         return null;
      }
   }
}
