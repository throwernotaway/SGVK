package mobius.sgvulkanite.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import com.mojang.renderpearl.api.commands.RenderPass.RenderArea;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import dev.vitrail.glsl.LegacyGlsl;
import dev.vitrail.pack.model.BlendMode;
import dev.vitrail.pack.model.ProgramStage;
import dev.vitrail.pack.model.TargetName;
import dev.vitrail.pack.model.TargetSize;
import dev.vitrail.pack.source.ExpansionStats;
import dev.vitrail.pack.source.IncludeExpander;
import dev.vitrail.pack.source.ShaderPackSource;
import dev.vitrail.pack.source.IncludeExpander.ExpandedUnit;
import dev.vitrail.pack.target.TargetPlan;
import dev.vitrail.pack.target.TargetSchedule;
import dev.vitrail.pack.target.ChainPlan.Attachment;
import dev.vitrail.pack.target.TargetSchedule.Bound;
import dev.vitrail.uniform.UniformCatalog;
import dev.vitrail.uniform.UniformShape;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class VitrailVoxy {
   public static final String OPAQUE = "sgvulkanite_voxy_opaque";
   public static final String TRANSLUCENT = "sgvulkanite_voxy_translucent";
   private static final String VERSION = "460 compatibility";
   private static final String[] TERRAIN = new String[]{"gbuffers_terrain", "gbuffers_textured_lit", "gbuffers_textured", "gbuffers_basic"};
   private static final String[] DEFAULT_BLEND = new String[]{"SRC_ALPHA", "ONE_MINUS_SRC_ALPHA", "ONE", "ONE_MINUS_SRC_ALPHA"};
   public static final RenderPipeline OPAQUE_PIPELINE = lodPipeline("pack_voxy_opaque");
   public static final RenderPipeline TRANSLUCENT_PIPELINE = lodPipeline("pack_voxy_translucent");
   private static final BindGroupLayout DEPTH_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("VanillaDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("VoxyDepth", UniformType.UNIFORM_BUFFER)
      .build();
   private static final BindGroupLayout MERGE_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("VoxyDepth", UniformType.UNIFORM_BUFFER)
      .build();
   private static final RenderPipeline DEPTH_OUT = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/voxy_depth_out"))
      .withBindGroupLayout(DEPTH_LAYOUT)
      .withVertexShader(id("core/voxy_depth_out"))
      .withFragmentShader(id("core/voxy_depth_out"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.R32_FLOAT, 15))
      .build();
   private static final RenderPipeline MERGE = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/voxy_merge"))
      .withBindGroupLayout(MERGE_LAYOUT)
      .withVertexShader(id("core/voxy_merge"))
      .withFragmentShader(id("core/voxy_merge"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, 0))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN, true))
      .build();
   private static final Map<String, VitrailVoxy.Read> READS = new ConcurrentHashMap<>();
   private static volatile VitrailVoxy.@Nullable Read lastRead;
   private static final Pattern UNIFORM = Pattern.compile(
      "^\\s*uniform\\s+(?:(?:lowp|mediump|highp)\\s+)?([A-Za-z_]\\w*)\\s+([A-Za-z_][\\w\\s,\\[\\]]*?)\\s*(?:=[^;]*)?;"
   );
   private static final Pattern PROPERTY_UNIFORM = Pattern.compile("^\\s*uniform\\.([A-Za-z_]\\w*)\\.([A-Za-z_]\\w*)\\s*=");
   private static final Pattern DIRECTIVE = Pattern.compile("^\\s*#");
   private static final Pattern DEFINE = Pattern.compile("^\\s*#\\s*define\\s+[A-Za-z_]\\w*.*$");
   private static final Object TYPES = new Object();
   private static @Nullable MethodHandle entities;
   private static boolean entitiesBroken;
   private static @Nullable GpuTexture lodDepth;
   private static @Nullable GpuTextureView lodDepthView;
   private static @Nullable GpuTexture opaqueOut;
   private static @Nullable GpuTextureView opaqueOutView;
   private static @Nullable GpuTexture transOut;
   private static @Nullable GpuTextureView transOutView;
   private static int width;
   private static int height;
   private static @Nullable GpuBuffer depthUniforms;
   private static @Nullable GpuTextureView tintMask;
   private static @Nullable VoxyPatch drawing;
   public static final boolean OFF = Boolean.getBoolean("sgvulkanite.novoxy");
   private static final String FALLBACK_TRANSLUCENT = "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n";
   private static final Pattern OLD_NAME = Pattern.compile("^\\s*#\\s*define\\s+([A-Za-z_]\\w*)\\s+(texture|textureLod)\\s*(//.*)?$");

   private VitrailVoxy() {
   }

   public static boolean ours(String var0) {
      String var1 = TargetName.bareName(var0);
      return var1.equals("sgvulkanite_voxy_opaque") || var1.equals("sgvulkanite_voxy_translucent");
   }

   public static boolean isLodPipeline(RenderPipeline var0) {
      return var0 == OPAQUE_PIPELINE || var0 == TRANSLUCENT_PIPELINE;
   }

   public static @Nullable VoxyPatch current() {
      return entities() instanceof VitrailVoxy.Holder var1 ? var1.sgvulkanite$voxy() : null;
   }

   private static @Nullable Object entities() {
      if (entitiesBroken) {
         return null;
      }

      try {
         if (entities == null) {
            Method var0 = Class.forName("dev.vitrail.render.PackChain").getDeclaredMethod("entities");
            var0.setAccessible(true);
            entities = MethodHandles.lookup().unreflect(var0);
         }

         return (Object)entities.invoke();
      } catch (Throwable var1) {
         entitiesBroken = true;
         SGVulkanite.LOGGER.warn("Unsupported Vitrail version, LODs are not drawn through the voxy programs of shader packs", var1);
         return null;
      }
   }

   public static @Nullable VoxyPatch patchFor(Path var0, String var1) {
      VitrailVoxy.Read var2 = READS.get(key(ShaderPackSource.nameOf(var0), var1));
      return var2 != null && !var2.refused[0] ? var2.patch : null;
   }

   private static String key(String var0, String var1) {
      return var0 + "|" + var1;
   }

   public static Map<ProgramStage, ExpandedUnit> units(ShaderPackSource var0, IncludeExpander var1, String var2) {
      if (OFF) {
         return Map.of();
      }

      String var3 = TargetName.bareName(var2);
      boolean var4 = var3.equals("sgvulkanite_voxy_translucent");
      String var5 = var2.length() > var3.length() ? var2.substring(0, var2.length() - var3.length() - 1) : "";

      VitrailVoxy.Read var6;
      try {
         var6 = read(var0, var1, var5);
      } catch (IOException | RuntimeException var10) {
         SGVulkanite.LOGGER
            .warn("The voxy.json of the shader pack in {} could not be read, LODs use its terrain programs instead", var5.isEmpty() ? "its root" : var5, var10);
         return Map.of();
      }

      if (var6 == null) {
         return Map.of();
      }

      LinkedHashMap var7 = new LinkedHashMap();
      var7.put(ProgramStage.VERTEX, unit(var2 + ".vsh", var6.vertex, null, var6.stats));
      String var8 = var6.fragment.replace("const bool SGVK_TRANSLUCENT = false;", "const bool SGVK_TRANSLUCENT = " + var4 + ";");
      ExpandedUnit var9 = var4 ? var6.translucent : var6.opaque;
      if (var4 && var9 == null) {
         var8 = var8
            + "\nlayout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n";
      }

      var7.put(
         ProgramStage.FRAGMENT,
         unit(
            var2 + ".fsh",
            var8.replace("SGVK_RENDERTARGETS", targets(var4 ? var6.patch.translucentDrawBuffers() : var6.patch.opaqueDrawBuffers())),
            var9,
            var6.stats
         )
      );
      return var7;
   }

   private static String targets(int[] var0) {
      StringBuilder var1 = new StringBuilder("/* RENDERTARGETS: ");

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.append(var2 == 0 ? "" : ",").append(var0[var2]);
      }

      return var1.append(" */").toString();
   }

   private static VitrailVoxy.@Nullable Read read(ShaderPackSource var0, IncludeExpander var1, String var2) throws IOException {
      Optional var3 = var0.file(relative(var2, "voxy.json"));
      if (var3.isEmpty()) {
         return null;
      }

      ExpandedUnit var4 = var1.expand((Path)var3.get());
      ExpandedUnit var5 = expanded(var0, var1, var2, "voxy_opaque.glsl");
      ExpandedUnit var6 = expanded(var0, var1, var2, "voxy_translucent.glsl");
      ExpandedUnit var7 = expanded(var0, var1, var2, "voxy_taa.glsl");
      VoxyPatch var8 = VoxyPatch.read(
         macros(resolved(var4), var4.defines()),
         var5 == null ? null : resolved(var5),
         var6 == null ? null : resolved(var6),
         var7 == null ? null : resolved(var7)
      );
      if (var8 == null) {
         return null;
      }

      if (var5 == null) {
         var5 = plain(relative(var2, "voxy_opaque.glsl"), var8.opaque());
      }

      if (var6 == null && var8.translucent() != null) {
         var6 = plain(relative(var2, "voxy_translucent.glsl"), var8.translucent());
      }

      Map var9 = types(var0);
      String var10 = uniforms(var8, var9);
      StringBuilder var11 = new StringBuilder();
      var11.append("#version ").append("460 compatibility").append('\n');
      var11.append("#define PATCHED_SHADER\n");
      var11.append(
         "#define UP_FACE_TINT 1.0\n#define DOWN_FACE_TINT 0.5\n#define Z_AXIS_FACE_TINT 0.8\n#define X_AXIS_FACE_TINT 0.6\n#define NO_SHADE_FACE_TINT 1.0\n"
      );
      String var12 = var8.taaOffset();
      if (var12 != null) {
         var11.append("#define TAA_PATCH\n");
      }

      StringBuilder var13 = new StringBuilder(var11);
      if (var12 != null) {
         for (int var14 = 0; var14 < var4.lines().size(); var14++) {
            String var15 = (String)var4.lines().get(var14);
            if (var4.isLive(var14) && DEFINE.matcher(var15).matches() && !var15.endsWith("\\")) {
               var13.append(var15).append('\n');
            }
         }
      }

      var13.append(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/voxy_vitrail.vsh")).append('\n').append(var10).append('\n');
      var13.append(var12 != null ? "vec2 taaShift() " + var12 + "\n" : "vec2 taaShift() { return vec2(0.0); }\n");
      String var16 = var11
         + "const bool SGVK_TRANSLUCENT = false;\nSGVK_RENDERTARGETS\n"
         + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/voxy_vitrail.fsh")
         + "\n"
         + var10
         + samplers(var8);
      VitrailVoxy.Read var17 = new VitrailVoxy.Read(var8, var13.toString(), var16, var5, var6, var4.stats(), new boolean[1]);
      READS.put(key(var0.packName(), var2), var17);
      lastRead = var17;
      SGVulkanite.LOGGER.info("SGVK D0088 {} {}", Arrays.toString(var8.opaqueDrawBuffers()), Arrays.toString(var8.translucentDrawBuffers()));
      return var17;
   }

   private static String relative(String var0, String var1) {
      return var0.isEmpty() ? var1 : var0 + "/" + var1;
   }

   private static @Nullable ExpandedUnit expanded(ShaderPackSource var0, IncludeExpander var1, String var2, String var3) throws IOException {
      Optional var4 = var0.file(relative(var2, var3));
      return var4.isEmpty() ? null : var1.expand((Path)var4.get());
   }

   private static String resolved(ExpandedUnit var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.lines().size(); var2++) {
         String var3 = (String)var0.lines().get(var2);
         if (var0.isLive(var2) && !DIRECTIVE.matcher(var3).find()) {
            var1.append(var3).append('\n');
         }
      }

      return var1.toString();
   }

   private static String macros(String var0, Map<String, String> var1) {
      String var2 = var0;

      for (int var3 = 0; var3 < 8; var3++) {
         StringBuilder var4 = new StringBuilder(var2.length());
         boolean var5 = false;
         boolean var6 = false;
         int var7 = 0;

         while (var7 < var2.length()) {
            char var8 = var2.charAt(var7);
            if (var8 == '"' && (var7 == 0 || var2.charAt(var7 - 1) != '\\')) {
               var6 = !var6;
               var4.append(var8);
               var7++;
            } else if (!var6
               && (Character.isLetter(var8) || var8 == '_')
               && (var7 == 0 || !Character.isLetterOrDigit(var2.charAt(var7 - 1)) && var2.charAt(var7 - 1) != '_')) {
               int var9 = var7;

               while (var9 < var2.length() && (Character.isLetterOrDigit(var2.charAt(var9)) || var2.charAt(var9) == '_')) {
                  var9++;
               }

               String var10 = var2.substring(var7, var9);
               String var11 = (String)var1.get(var10);
               int var12 = var9;

               while (var12 < var2.length() && var2.charAt(var12) == ' ') {
                  var12++;
               }

               boolean var13 = var12 < var2.length() && var2.charAt(var12) == '(';
               if (var11 != null && !var11.isEmpty() && !var13 && !var11.equals(var10)) {
                  var4.append(var11);
                  var5 = true;
               } else {
                  var4.append(var10);
               }

               var7 = var9;
            } else {
               var4.append(var8);
               var7++;
            }
         }

         var2 = var4.toString();
         if (!var5) {
            break;
         }
      }

      return var2;
   }

   private static ExpandedUnit plain(String var0, String var1) {
      List var2 = List.of(var1.split("\n", -1));
      BitSet var3 = new BitSet();
      var3.set(0, var2.size());
      return new ExpandedUnit(var0, var2, "460 compatibility", ExpansionStats.NONE, var3, Map.of());
   }

   private static ExpandedUnit unit(String var0, String var1, @Nullable ExpandedUnit var2, ExpansionStats var3) {
      ArrayList var4 = new ArrayList<>(List.of(var1.split("\n", -1)));
      BitSet var5 = new BitSet();
      var5.set(0, var4.size());
      LinkedHashMap var6 = new LinkedHashMap();
      if (var2 != null) {
         for (int var7 = 0; var7 < var2.lines().size(); var7++) {
            if (var2.isLive(var7)) {
               var5.set(var4.size());
            }

            var4.add(oldName((String)var2.lines().get(var7)));
         }

         var6.putAll(var2.defines());
         var6.entrySet()
            .removeIf(
               var0x -> LegacyGlsl.DEPRECATED_FUNCTIONS.containsKey(var0x.getKey())
                  && (((String)var0x.getValue()).equals("texture") || ((String)var0x.getValue()).equals("textureLod"))
            );
      }

      return new ExpandedUnit(var0, var4, "460 compatibility", var3, var5, var6);
   }

   private static String oldName(String var0) {
      Matcher var1 = OLD_NAME.matcher(var0);
      return var1.matches() && LegacyGlsl.DEPRECATED_FUNCTIONS.containsKey(var1.group(1)) ? "// " + var0.trim() : var0;
   }

   private static String uniforms(VoxyPatch var0, Map<String, String> var1) {
      StringBuilder var2 = new StringBuilder();

      for (String var4 : var0.uniforms()) {
         String var5 = (String)var1.get(var4);
         if (var5 == null) {
            var5 = glsl(UniformCatalog.engine().natural(var4));
         }

         if (var5 == null) {
            SGVulkanite.LOGGER.warn("The voxy.json of the shader pack asks for uniform {} of an unknown type", var4);
         } else {
            var2.append("uniform ").append(var5).append(' ').append(var4).append(";\n");
         }
      }

      if (!var0.ssbos().isEmpty()) {
         SGVulkanite.LOGGER.warn("The voxy.json of the shader pack asks for buffer objects, which are not supported");
      }

      return var2.toString();
   }

   private static String samplers(VoxyPatch var0) {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.samplers().entrySet()) {
         String var4 = (String)var3.getKey();
         if (!var4.equals("blockModelAtlas") && !var4.equals("gtexture")) {
            var1.append("uniform ").append((String)var3.getValue()).append(' ').append(var4).append(";\n");
         }
      }

      return var1.toString();
   }

   private static @Nullable String glsl(@Nullable UniformShape var0) {
      if (var0 == null) {
         return null;
      }

      return switch (var0) {
         case FLOAT -> "float";
         case INT -> "int";
         case VEC2 -> "vec2";
         case VEC3 -> "vec3";
         case VEC4 -> "vec4";
         case IVEC2 -> "ivec2";
         case IVEC3 -> "ivec3";
         case IVEC4 -> "ivec4";
         case MAT3 -> "mat3";
         case MAT4 -> "mat4";
         default -> null;
      };
   }

   private static Map<String, String> types(ShaderPackSource var0) throws IOException {
      return (Map<String, String>)var0.derived(
         TYPES,
         () -> {
            LinkedHashMap var1 = new LinkedHashMap();
            var1.put("vxRenderDistance", "int");

            for (String var5 : new String[]{
               "vxViewProj", "vxViewProjInv", "vxViewProjPrev", "vxModelView", "vxModelViewInv", "vxModelViewPrev", "vxProj", "vxProjInv", "vxProjPrev"
            }) {
               var1.put(var5, "mat4");
            }

            Optional var14 = var0.file("shaders.properties");
            if (var14.isPresent()) {
               for (String var17 : var0.readLines((Path)var14.get())) {
                  Matcher var19 = PROPERTY_UNIFORM.matcher(var17);
                  if (var19.find()) {
                     var1.putIfAbsent(var19.group(2), var19.group(1));
                  }
               }
            }

            for (Path var18 : var0.sourceFiles()) {
               for (String var6 : var0.readLines(var18)) {
                  if (var6.contains("uniform")) {
                     Matcher var7 = UNIFORM.matcher(var6);
                     if (var7.find() && !var7.group(1).contains("sampler") && !var7.group(1).contains("image")) {
                        for (String var11 : var7.group(2).split(",")) {
                           String var12 = var11.trim();
                           int var13 = var12.indexOf(91);
                           if (var13 < 0 && !var12.isEmpty()) {
                              var1.putIfAbsent(var12, var7.group(1));
                           }
                        }
                     }
                  }
               }
            }

            return var1;
         }
      );
   }

   public static Optional<Bound> terrainStep(TargetSchedule var0) {
      for (String var4 : TERRAIN) {
         Optional var5 = var0.step(var4);
         if (var5.isPresent()) {
            return var5;
         }
      }

      return Optional.empty();
   }

   public static List<Attachment> writes(TargetPlan var0, Path var1, String var2, String var3) {
      VitrailVoxy.Read var4 = READS.get(key(ShaderPackSource.nameOf(var1), var2));
      if (var4 == null) {
         return List.of();
      }

      int[] var5 = TargetName.bareName(var3).equals("sgvulkanite_voxy_translucent") ? var4.patch.translucentDrawBuffers() : var4.patch.opaqueDrawBuffers();
      Optional var6 = terrainStep(var0.schedule());
      ArrayList var7 = new ArrayList();
      String var8 = null;
      if (var6.isEmpty()) {
         var8 = "no pack program draws terrain";
      } else if (var5.length != 0 && var5.length <= 8) {
         for (int var12 : var5) {
            if (!var0.allocated().contains(var12)) {
               var8 = "colortex" + var12 + " is never created";
               break;
            }

            if (!var0.directives().size(var12).equals(TargetSize.ofScreen())) {
               var8 = "colortex" + var12 + " is not screen sized";
               break;
            }

            Bound var13 = (Bound)var6.get();
            var7.add(new Attachment(var12, var13.writes().contains(var12) ? var13.write(var12) : var13.read(var12)));
         }
      } else {
         var8 = "it lists " + var5.length + " buffers";
      }

      if (var8 != null) {
         if (!var4.refused[0]) {
            SGVulkanite.LOGGER.warn("The voxy.json of the shader pack cannot be drawn through Vitrail ({}), LODs use its terrain programs instead", var8);
         }

         var4.refused[0] = true;
         return List.of();
      } else {
         return var7;
      }
   }

   public static @Nullable BlendMode blend(String var0, int var1) {
      if (!ours(var0)) {
         return null;
      }

      VitrailVoxy.Read var2 = lastRead;
      if (!TargetName.bareName(var0).equals("sgvulkanite_voxy_opaque") && var2 != null) {
         Map var3 = var2.patch.blending();
         String[] var4 = DEFAULT_BLEND;
         if (var3 != null) {
            if (var1 >= 0 && var3.containsKey(var1)) {
               var4 = (String[])var3.get(var1);
            } else if (var3.containsKey(-1)) {
               var4 = (String[])var3.get(-1);
            }
         }

         return var4 == null ? BlendMode.OFF : new BlendMode(false, factor(var4[0]), factor(var4[1]), factor(var4[2]), factor(var4[3]));
      } else {
         return BlendMode.OFF;
      }
   }

   private static String factor(String var0) {
      String var1 = var0.trim().toUpperCase(Locale.ROOT);
      return var1.startsWith("GL_") ? var1.substring(3) : var1;
   }

   public static @Nullable GpuTextureView sampled(String var0) {
      return switch (var0) {
         case "sgvk_TintMask" -> tintMask;
         case "sgvk_VanillaDepth" -> Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
         case "vxDepthTexOpaque" -> opaqueOutView;
         case "vxDepthTexTrans" -> transOutView;
         default -> null;
      };
   }

   public static boolean depthSampler(String var0) {
      return var0.equals("vxDepthTexOpaque") || var0.equals("vxDepthTexTrans");
   }

   public static void begin(RenderTarget var0, VoxyPatch var1, GpuTextureView var2, Matrix4fc var3) {
      drawing = var1;
      tintMask = var2;
      GpuDevice var4 = RenderSystem.getDevice();
      if (lodDepth == null || width != var0.width || height != var0.height) {
         close();
         width = var0.width;
         height = var0.height;
         lodDepth = var4.createTexture(() -> "SGVulkanite voxy lod depth", 13, GpuFormat.D32_FLOAT, width, height, 1, 1);
         lodDepthView = var4.createTextureView(lodDepth);
         opaqueOut = var4.createTexture(() -> "SGVulkanite vxDepthTexOpaque", 13, GpuFormat.R32_FLOAT, width, height, 1, 1);
         opaqueOutView = var4.createTextureView(opaqueOut);
         transOut = var4.createTexture(() -> "SGVulkanite vxDepthTexTrans", 13, GpuFormat.R32_FLOAT, width, height, 1, 1);
         transOutView = var4.createTextureView(transOut);
         var4.createCommandEncoder().clearColorTexture(opaqueOut, new Vector4f(1.0F));
         var4.createCommandEncoder().clearColorTexture(transOut, new Vector4f(1.0F));
      }

      if (depthUniforms == null) {
         depthUniforms = var4.createBuffer(() -> "SGVulkanite voxy depth", 136, 80L);
      }

      CommandEncoder var5 = var4.createCommandEncoder();
      var5.clearDepthTexture(lodDepth, 0.0);
      ByteBuffer var6 = MemoryUtil.memAlloc(80);

      try {
         var3.get(0, var6);
         var6.putFloat(64, var1.skipShaderDepthHackFix() ? 1.0F : 0.0F).putFloat(68, 0.0F).putFloat(72, 0.0F).putFloat(76, 0.0F);
         var5.writeToBuffer(depthUniforms.slice(0L, 80L), var6);
      } finally {
         MemoryUtil.memFree(var6);
      }
   }

   public static @Nullable GpuTextureView lodDepth() {
      return lodDepthView;
   }

   public static void afterOpaque() {
      depthOut(opaqueOut, opaqueOutView, "SGVulkanite vxDepthTexOpaque");
   }

   public static void finish() {
      depthOut(transOut, transOutView, "SGVulkanite vxDepthTexTrans");
      VoxyPatch var0 = drawing;
      drawing = null;
      if (var0 != null && !var0.excludeLodsFromVanillaDepth() && lodDepthView != null && depthUniforms != null) {
         RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         RenderPass var2 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(
               RenderPassDescriptor.builder(() -> "SGVulkanite voxy merge")
                  .withColorAttachment(var1.getColorTextureView())
                  .withRenderArea(new RenderArea(0, 0, var1.width, var1.height))
                  .withDepthAttachment(var1.getDepthTextureView(), OptionalDouble.empty())
                  .build()
            );

         try {
            var2.setPipeline(RenderSystem.getCompiledPipeline(MERGE));
            var2.setUniform("LodDepth", lodDepthView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var2.setUniform("VoxyDepth", depthUniforms.slice(0L, 80L));
            var2.draw(3, 1, 0, 0);
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }
      }
   }

   private static void depthOut(@Nullable GpuTexture var0, @Nullable GpuTextureView var1, String var2) {
      if (var0 != null && var1 != null && lodDepthView != null && depthUniforms != null) {
         RenderTarget var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         RenderPass var4 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(
               RenderPassDescriptor.builder(() -> var2)
                  .withColorAttachment(var1, Optional.of(new Vector4f(1.0F)))
                  .withRenderArea(new RenderArea(0, 0, width, height))
                  .build()
            );

         try {
            var4.setPipeline(RenderSystem.getCompiledPipeline(DEPTH_OUT));
            var4.setUniform("LodDepth", lodDepthView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var4.setUniform("VanillaDepth", var3.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var4.setUniform("VoxyDepth", depthUniforms.slice(0L, 80L));
            var4.draw(3, 1, 0, 0);
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            var4.close();
         }
      }
   }

   public static void close() {
      for (GpuTextureView var3 : new GpuTextureView[]{lodDepthView, opaqueOutView, transOutView}) {
         if (var3 != null) {
            var3.close();
         }
      }

      for (GpuTexture var7 : new GpuTexture[]{lodDepth, opaqueOut, transOut}) {
         if (var7 != null) {
            var7.close();
         }
      }

      lodDepth = null;
      lodDepthView = null;
      opaqueOut = null;
      opaqueOutView = null;
      transOut = null;
      transOutView = null;
   }

   private static RenderPipeline lodPipeline(String var0) {
      return RenderPipeline.builder(new Snippet[]{RenderPipelines.BLOCK_SNIPPET})
         .withLocation(id("pipeline/" + var0))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN, true))
         .withCull(false)
         .withColorTargetState(ColorTargetState.DEFAULT)
         .build();
   }

   private static Identifier id(String var0) {
      return Identifier.fromNamespaceAndPath("sgvulkanite", var0);
   }

   public interface Holder {
      @Nullable VoxyPatch sgvulkanite$voxy();
   }

   private record Read(
      VoxyPatch patch,
      String vertex,
      String fragment,
      @Nullable ExpandedUnit opaque,
      @Nullable ExpandedUnit translucent,
      ExpansionStats stats,
      boolean[] refused
   ) {
   }
}
