package mobius.sgvulkanite.compat.iris12;

import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Supplier;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.PackVoxyFiles;
import mobius.sgvulkanite.compat.VoxyHolders;
import mobius.sgvulkanite.compat.VoxyMerge;
import mobius.sgvulkanite.compat.VoxyPatch;
import mobius.sgvulkanite.compat.VoxyView;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p8d138c6b.CIBaVYmZcO;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.backend.FramebufferDescription;
import net.irisshaders.iris.backend.GraphicsPipeline;
import net.irisshaders.iris.backend.GraphicsShader;
import net.irisshaders.iris.backend.IrisRenderPass;
import net.irisshaders.iris.backend.PipelineState;
import net.irisshaders.iris.backend.RenderBackend;
import net.irisshaders.iris.gl.blending.BlendMode;
import net.irisshaders.iris.gl.sampler.GlSampler;
import net.irisshaders.iris.gl.sampler.SamplerHolder.TextureBinding;
import net.irisshaders.iris.gl.shader.ShaderType;
import net.irisshaders.iris.gl.uniform.UniformType;
import net.irisshaders.iris.layer.GbufferPrograms;
import net.irisshaders.iris.pipeline.GraphicsBackend;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.PatchedShader;
import net.irisshaders.iris.pipeline.transform.ShaderResourceLayout;
import net.irisshaders.iris.pipeline.transform.TransformPatcher;
import net.irisshaders.iris.pipeline.transform.WorldShaderTransformer;
import net.irisshaders.iris.pipeline.transform.vulkan.VulkanShaderPatcher;
import net.irisshaders.iris.samplers.ProgramSamplers;
import net.irisshaders.iris.shaderpack.preprocessor.JcppProcessor;
import net.irisshaders.iris.targets.RenderFramebuffer;
import net.irisshaders.iris.targets.RenderTargets;
import net.irisshaders.iris.targets.ColorAttachmentPlan.Builder;
import net.irisshaders.iris.targets.WorldRenderTargets.Phase;
import net.irisshaders.iris.uniforms.CommonUniforms;
import net.irisshaders.iris.uniforms.buffer.DrawUniforms;
import net.irisshaders.iris.vertices.ImmediateState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2i;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryUtil;

public final class IrisVoxyLods implements CIBaVYmZcO {
   private static final VertexFormat FORMAT = VertexFormat.builder(0)
      .addAttribute("sgvk_Position", GpuFormat.RGB32_FLOAT)
      .addAttribute("sgvk_Color", GpuFormat.R32_UINT)
      .addAttribute("sgvk_TileUV", GpuFormat.RG32_FLOAT)
      .addAttribute("sgvk_Light", GpuFormat.R32_UINT)
      .addAttribute("sgvk_Normal", GpuFormat.R32_UINT)
      .addAttribute("sgvk_Entity", GpuFormat.R32_UINT)
      .addAttribute("sgvk_CellUV", GpuFormat.RG32_FLOAT)
      .addAttribute("sgvk_Tangent", GpuFormat.R32_UINT)
      .addAttribute("sgvk_MidBlock", GpuFormat.R32_UINT)
      .build();
   private static final int VERTEX_BYTES = 52;
   private static final Map<String, String> DRAW_TYPES = Map.of(
      "atlasSize",
      "ivec2",
      "entityId",
      "int",
      "iris_currentAlphaTest",
      "float",
      "alphaTestRef",
      "float",
      "renderStage",
      "int",
      "gtextureId",
      "int",
      "gtextureSize",
      "ivec2",
      "blendFunc",
      "ivec4"
   );
   private static final String FALLBACK_OPAQUE = "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, 1.0);\n}\n";
   private static final String FALLBACK_TRANSLUCENT = "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n";
   private static final String IRIS_VERSION_MARK = "#warning IRIS_JCPP_GLSL_VERSION";
   private static final String IRIS_EXTENSION_MARK = "#warning IRIS_JCPP_GLSL_EXTENSION";
   private static @Nullable GpuTextureView atlas;
   private static @Nullable GpuTextureView tintMask;
   private final VoxyPatch patch;
   private final IrisRenderingPipeline parent;
   private final IrisVoxyLods.Program opaque;
   private final IrisVoxyLods.Program translucent;
   private final VoxyMerge merge = new VoxyMerge();
   private @Nullable GpuTexture depth;
   private @Nullable GpuTextureView depthView;
   private @Nullable GpuTexture opaqueDepth;
   private @Nullable GpuTextureView opaqueDepthView;
   private int width;
   private int height;
   private final Matrix4f toVanilla = new Matrix4f();
   private boolean failed;
   private final IrisVoxyLods.Program opaquePlain;
   private final IrisVoxyLods.Program translucentPlain;
   private boolean prepared;
   private boolean ready;

   private IrisVoxyLods(VoxyPatch var1, IrisRenderingPipeline var2, RenderTargets var3) {
      this.patch = var1;
      this.parent = var2;
      this.ensureDepth();
      String var4 = this.header();
      int[] var5 = new int[]{var1.opaqueDrawBuffers().length > 0 ? var1.opaqueDrawBuffers()[0] : 0};
      int[] var6 = new int[]{var1.translucentDrawBuffers().length > 0 ? var1.translucentDrawBuffers()[0] : 0};
      this.opaque = this.programOrNull("sgvulkanite_voxy_opaque", false, var4, var1.opaque(), var1.opaqueDrawBuffers(), var3);
      this.translucent = this.programOrNull("sgvulkanite_voxy_translucent", true, var4, var1.translucent(), var1.translucentDrawBuffers(), var3);
      this.opaquePlain = new IrisVoxyLods.Program(
         "sgvulkanite_voxy_opaque_plain",
         false,
         "",
         "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, 1.0);\n}\n",
         var5,
         true,
         var3
      );
      this.translucentPlain = new IrisVoxyLods.Program(
         "sgvulkanite_voxy_translucent_plain",
         true,
         "",
         "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n",
         var6,
         true,
         var3
      );
   }

   private IrisVoxyLods.@Nullable Program programOrNull(String var1, boolean var2, String var3, @Nullable String var4, int[] var5, RenderTargets var6) {
      if (var4 != null && var5.length != 0) {
         try {
            return new IrisVoxyLods.Program(var1, var2, var3, var4, var5, false, var6);
         } catch (RuntimeException var8) {
            SGVulkanite.LOGGER.warn("The shader pack's {} does not take SGVK LODs, they get a plain lit color in its first buffer", var1, var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static @Nullable IrisVoxyLods create(@Nullable VoxyPatch var0, IrisRenderingPipeline var1, RenderTargets var2) {
      if (var0 != null && PackVoxyFiles.usable() && PackVoxyFiles.enoughSamplers()) {
         if (FORMAT.getVertexSize() != 52) {
            SGVulkanite.LOGGER.warn("SGVK D0349 {} {}", FORMAT.getVertexSize(), 52);
            return null;
         }

         try {
            return new IrisVoxyLods(var0, var1, var2);
         } catch (RuntimeException var4) {
            SGVulkanite.LOGGER.warn("The shader pack's voxy programs do not work with SGVK LODs, they use its terrain programs", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean prepare() {
      if (this.prepared) {
         return this.ready;
      }

      this.prepared = true;
      this.ready = this.prepareOnce();
      return this.ready;
   }

   private boolean prepareOnce() {
      boolean var1 = this.opaque != null && this.opaque.prepare();
      boolean var2 = this.translucent != null && this.translucent.prepare();
      boolean var3 = var1 || this.opaquePlain.prepare();
      boolean var4 = var2 || this.translucentPlain.prepare();
      if (var3 && var4) {
         SGVulkanite.LOGGER
            .info(
               "SGVK D0350 {} {} {} {} {}",
               new Object[]{
                  GraphicsBackend.isVulkan() ? "vulkan" : "opengl",
                  var1 ? "the packs" : "plain",
                  var2 ? "the packs" : "plain",
                  Arrays.toString(this.patch.opaqueDrawBuffers()),
                  Arrays.toString(this.patch.translucentDrawBuffers())
               }
            );
         return true;
      } else {
         SGVulkanite.LOGGER.warn("Shader pack with Voxy support: the plain voxy programs do not compile either, the LODs take its terrain route");
         return false;
      }
   }

   private IrisVoxyLods.Program opaqueProgram() {
      return this.opaque != null && this.opaque.pipeline != null ? this.opaque : this.opaquePlain;
   }

   private IrisVoxyLods.Program translucentProgram() {
      return this.translucent != null && this.translucent.pipeline != null ? this.translucent : this.translucentPlain;
   }

   public boolean failed() {
      return this.failed;
   }

   private static GpuTextureView atlasView() {
      GpuTextureView var0 = atlas;
      return var0 != null && !var0.isClosed() ? var0 : Minecraft.getInstance().getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView();
   }

   private static GpuTextureView tintView() {
      GpuTextureView var0 = tintMask;
      return var0 != null && !var0.isClosed() ? var0 : atlasView();
   }

   public static GpuTextureView depthView(Object var0, boolean var1) {
      if (var0 instanceof VoxyHolders.Pipeline12 var2 && var2.sgvulkanite$voxyLods12() instanceof IrisVoxyLods var3) {
         GpuTextureView var5 = var1 ? var3.depthView : var3.opaqueDepthView;
         if (var5 != null && !var5.isClosed()) {
            return var5;
         }
      }

      return Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
   }

   private void ensureDepth() {
      RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      int var2 = Math.max(1, Math.round(var1.width * this.patch.renderScaleX()));
      int var3 = Math.max(1, Math.round(var1.height * this.patch.renderScaleY()));
      if (var2 != this.width || var3 != this.height || this.depth == null) {
         this.closeDepth();
         this.width = var2;
         this.height = var3;
         GpuDevice var4 = RenderSystem.getDevice();
         byte var5 = 15;
         this.depth = var4.createTexture(() -> "SGVulkanite voxy lod depth", var5, GpuFormat.D32_FLOAT, var2, var3, 1, 1);
         this.opaqueDepth = var4.createTexture(() -> "SGVulkanite voxy lod depth opaque", var5, GpuFormat.D32_FLOAT, var2, var3, 1, 1);
         this.depthView = var4.createTextureView(this.depth);
         this.opaqueDepthView = var4.createTextureView(this.opaqueDepth);
         CommandEncoder var6 = var4.createCommandEncoder();
         var6.clearDepthTexture(this.depth, 0.0);
         var6.clearDepthTexture(this.opaqueDepth, 0.0);
      }
   }

   private void closeDepth() {
      GpuTextureView[] var1 = new GpuTextureView[]{this.depthView, this.opaqueDepthView};
      GpuTexture[] var2 = new GpuTexture[]{this.depth, this.opaqueDepth};
      this.depth = null;
      this.opaqueDepth = null;
      this.depthView = null;
      this.opaqueDepthView = null;
      if (var2[0] != null) {
         Iris.getRenderBackend().retire(() -> {
            for (GpuTextureView var5 : var1) {
               if (var5 != null) {
                  var5.close();
               }
            }

            for (GpuTexture var9 : var2) {
               if (var9 != null) {
                  var9.close();
               }
            }
         });
      }
   }

   @Override
   public void begin(GpuTextureView var1, GpuTextureView var2, Matrix4fc var3) {
      atlas = var1;
      tintMask = var2;
      this.toVanilla.set(var3);
      this.ensureDepth();
      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      var4.clearDepthTexture(this.depth, 0.0);
      var4.clearDepthTexture(this.opaqueDepth, 0.0);
   }

   @Override
   public void drawOpaque(GpuBuffer var1, GpuBuffer var2, Consumer<CIBaVYmZcO.NhLhcYoIwK> var3) {
      this.draw(this.opaqueProgram(), var1, var2, var3);
   }

   @Override
   public void afterOpaque() {
      if (!this.failed && this.depth != null && this.opaqueDepth != null) {
         RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(this.depth, this.opaqueDepth, 0, 0, 0, 0, 0, this.width, this.height);
      }
   }

   @Override
   public void drawTranslucent(GpuBuffer var1, GpuBuffer var2, Consumer<CIBaVYmZcO.NhLhcYoIwK> var3) {
      this.draw(this.translucentProgram(), var1, var2, var3);
   }

   private void draw(IrisVoxyLods.Program var1, GpuBuffer var2, GpuBuffer var3, Consumer<CIBaVYmZcO.NhLhcYoIwK> var4) {
      if (!this.failed && this.depthView != null) {
         try {
            var1.draw(var2, var3, var4, this.depthView);
         } catch (RuntimeException var6) {
            this.failed = true;
            SGVulkanite.LOGGER.warn("The shader pack's voxy program {} failed at its first draw, the LODs take its terrain route", var1.name, var6);
         }
      }
   }

   @Override
   public void finish() {
      if (!this.failed && !this.patch.excludeLodsFromVanillaDepth() && this.depthView != null && this.fullSize()) {
         this.merge.merge(this.depthView, this.toVanilla);
      }
   }

   @Override
   public @Nullable GpuTextureView opaqueDepth() {
      return this.depthView;
   }

   @Override
   public boolean fullSize() {
      RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      return this.width == var1.width && this.height == var1.height;
   }

   @Override
   public Matrix4f toVanilla(Matrix4fc var1, Matrix4f var2) {
      return var2.set(var1).mul(VoxyView.VIEW_PROJ_INV);
   }

   public void close() {
      for (IrisVoxyLods.Program var4 : new IrisVoxyLods.Program[]{this.opaque, this.translucent, this.opaquePlain, this.translucentPlain}) {
         if (var4 != null) {
            var4.close();
         }
      }

      this.merge.close();
      this.closeDepth();
   }

   private List<BlendMode> blends(int var1, boolean var2) {
      ArrayList var3 = new ArrayList(Collections.nCopies(var1, (BlendMode)null));
      if (!var2) {
         return var3;
      }

      BlendMode var4 = new BlendMode(factor("SRC_ALPHA"), factor("ONE_MINUS_SRC_ALPHA"), factor("ONE"), factor("ONE_MINUS_SRC_ALPHA"));

      for (int var5 = 0; var5 < var1; var5++) {
         var3.set(var5, var4);
      }

      Map var8 = this.patch.blending();
      if (var8 != null) {
         if (var8.containsKey(-1)) {
            for (int var6 = 0; var6 < var1; var6++) {
               var3.set(var6, blend((String[])var8.get(-1)));
            }
         }

         for (Entry var7 : var8.entrySet()) {
            if ((Integer)var7.getKey() >= 0 && (Integer)var7.getKey() < var1) {
               var3.set((Integer)var7.getKey(), blend((String[])var7.getValue()));
            }
         }
      }

      return var3;
   }

   private static @Nullable BlendMode blend(String @Nullable [] var0) {
      return var0 == null ? null : new BlendMode(factor(var0[0]), factor(var0[1]), factor(var0[2]), factor(var0[3]));
   }

   private static void trialCompile(String var0, Map<PatchShaderType, String> var1) {
      int var2 = GL20C.glCreateProgram();
      ArrayList var3 = new ArrayList();

      try {
         for (Entry var5 : var1.entrySet()) {
            if (var5.getValue() != null) {
               char var6 = switch ((PatchShaderType)var5.getKey()) {
                  case VERTEX -> '謱';
                  case FRAGMENT -> '謰';
                  default -> throw new IllegalStateException("unexpected stage " + var5.getKey());
               };
               int var7 = GL20C.glCreateShader(var6);
               var3.add(var7);
               GL20C.glShaderSource(var7, (CharSequence)var5.getValue());
               GL20C.glCompileShader(var7);
               if (GL20C.glGetShaderi(var7, 35713) == 0) {
                  throw new IllegalStateException(
                     "failed to compile " + var0 + ((PatchShaderType)var5.getKey()).extension + ": " + GL20C.glGetShaderInfoLog(var7)
                  );
               }

               GL20C.glAttachShader(var2, var7);
            }
         }

         GL20C.glLinkProgram(var2);
         if (GL20C.glGetProgrami(var2, 35714) == 0) {
            throw new IllegalStateException("failed to link " + var0 + ": " + GL20C.glGetProgramInfoLog(var2));
         }
      } finally {
         for (int var10 : var3) {
            GL20C.glDeleteShader(var10);
         }

         GL20C.glDeleteProgram(var2);
      }
   }

   private static int factor(String var0) {
      String var1 = var0.trim().toUpperCase(Locale.ROOT);
      if (var1.startsWith("GL_")) {
         var1 = var1.substring(3);
      }
      return switch (var1) {
         case "ZERO" -> 0;
         case "ONE" -> 1;
         case "SRC_COLOR" -> 768;
         case "ONE_MINUS_SRC_COLOR" -> 769;
         case "SRC_ALPHA" -> 770;
         case "ONE_MINUS_SRC_ALPHA" -> 771;
         case "DST_ALPHA" -> 772;
         case "ONE_MINUS_DST_ALPHA" -> 773;
         case "DST_COLOR" -> 774;
         case "ONE_MINUS_DST_COLOR" -> 775;
         case "SRC_ALPHA_SATURATE" -> 776;
         case "SRC1_COLOR" -> 35065;
         case "ONE_MINUS_SRC1_COLOR" -> 35066;
         case "ONE_MINUS_SRC1_ALPHA" -> 35067;
         default -> 1;
      };
   }

   private Map<PatchShaderType, String> sources(String var1, String var2, boolean var3, boolean var4, boolean var5) {
      StringBuilder var6 = new StringBuilder(version()).append('\n');
      StringBuilder var7 = new StringBuilder();
      StringBuilder var8 = new StringBuilder();

      for (String var12 : var2.split("\n", -1)) {
         String var13 = var12.trim();
         if (!var13.startsWith("#warning IRIS_JCPP_GLSL_VERSION") && !var13.startsWith("#version")) {
            if (var13.startsWith("#warning IRIS_JCPP_GLSL_EXTENSION")) {
               var13 = "#extension" + var13.substring("#warning IRIS_JCPP_GLSL_EXTENSION".length());
            }

            if (var13.startsWith("#extension")) {
               var7.append(var13).append('\n');
            } else {
               var8.append(var12).append('\n');
            }
         }
      }

      var6.append(var7);
      var6.append("#define PATCHED_SHADER\n#define SGVK_IRIS12\n");
      if (var5) {
         var6.append("#define SGVK_FACE int\n");
      }

      if (var3) {
         var6.append("#define TRANSLUCENT\n");
      }

      var6.append(
         "#define UP_FACE_TINT 1.0\n#define DOWN_FACE_TINT 0.5\n#define Z_AXIS_FACE_TINT 0.8\n#define X_AXIS_FACE_TINT 0.6\n#define NO_SHADE_FACE_TINT 1.0\n"
      );
      String var14 = var4 ? null : this.patch.taaOffset();
      if (var14 != null) {
         var6.append("#define TAA_PATCH\n");
      }

      String var15 = var1.lines().filter(var0 -> !var0.matches("uniform \\w+ vxViewProj;")).reduce("", (var0, var1x) -> var0 + var1x + "\n");
      String var16 = var6
         + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/voxy_lod.vsh")
         + "\n"
         + (var14 != null ? var15 + "\nvec2 taaShift() " + var14 + "\n" : "vec2 taaShift() { return vec2(0.0); }\n");
      String var17 = var6 + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/voxy_lod.fsh") + "\n" + var1 + "\n" + var8;
      EnumMap var18 = new EnumMap(PatchShaderType.class);
      var18.put(PatchShaderType.VERTEX, depthPatched(var16, ShaderType.VERTEX));
      var18.put(PatchShaderType.FRAGMENT, depthPatched(var17, ShaderType.FRAGMENT));
      return WorldShaderTransformer.vertexInputs(var18, WorldShaderTransformer.availableFormats(List.of(FORMAT)));
   }

   private static String depthPatched(String var0, ShaderType var1) {
      String var2 = JcppProcessor.glslPreprocessSource(var0, List.of());
      return TransformPatcher.patchDepth(var2, var1);
   }

   private static String version() {
      if (GraphicsBackend.isVulkan()) {
         return "#version 460 core";
      }

      GLCapabilities var0 = GL.getCapabilities();
      return var0.OpenGL46
         ? "#version 460 core"
         : (
            var0.OpenGL45
               ? "#version 450 core"
               : (var0.OpenGL43 ? "#version 430 core" : (var0.OpenGL42 ? "#version 420 core" : (var0.OpenGL41 ? "#version 410 core" : "#version 330 core")))
         );
   }

   private String header() {
      HashMap var1 = new HashMap<>(DRAW_TYPES);
      this.parent.getFrameUniforms().getLayout().uniforms().forEach((var1x, var2x) -> var1.putIfAbsent(var1x, var2x.type().glsl()));
      StringBuilder var2 = new StringBuilder();

      for (String var4 : this.patch.uniforms()) {
         String var5 = (String)var1.get(var4);
         if (var5 == null) {
            SGVulkanite.LOGGER.warn("The shader pack's voxy.json asks for uniform {}, which Iris does not have", var4);
         } else {
            var2.append("uniform ").append(var5).append(' ').append(var4).append(";\n");
         }
      }

      for (Entry var7 : this.patch.samplers().entrySet()) {
         if (!((String)var7.getKey()).equals("blockModelAtlas")) {
            var2.append("uniform ").append((String)var7.getValue()).append(' ').append((String)var7.getKey()).append(";\n");
         }
      }

      if (!this.patch.ssbos().isEmpty()) {
         SGVulkanite.LOGGER.warn("The shader pack's voxy.json asks for buffer objects, which are not supported");
      }

      return var2.toString();
   }

   private final class Program {
      final String name;
      final boolean translucent;
      final List<Map<PatchShaderType, String>> variants;
      final DrawUniforms uniforms;
      final ProgramSamplers samplers;
      final net.irisshaders.iris.targets.ColorAttachmentPlan.Program outputs;
      final int[] drawBuffers;
      final RenderFramebuffer framebuffer;
      final List<BlendMode> blends;
      @Nullable GraphicsShader shader;
      @Nullable GraphicsPipeline pipeline;
      @Nullable GpuBuffer zeroVertices;

      Program(String nullx, boolean nullxx, String nullxxx, String nullxxxx, int[] nullxxxxx, boolean nullxxxxxx, RenderTargets nullxxxxxxx) {
         this.name = nullx;
         this.translucent = nullxx;
         this.drawBuffers = nullxxxxx;
         this.variants = new ArrayList<>();
         Map var9 = IrisVoxyLods.this.sources(nullxxx, nullxxxx, nullxx, nullxxxxxx, false);
         this.variants.add(var9);
         if (!nullxxxxxx) {
            this.variants.add(IrisVoxyLods.this.sources(nullxxx, nullxxxx, nullxx, false, true));
         }

         ShaderResourceLayout var10 = VulkanShaderPatcher.discover(var9).layout();
         this.uniforms = new DrawUniforms(var10);

         try {
            this.uniforms.useFrameUniforms(IrisVoxyLods.this.parent.getFrameUniforms());
            CommonUniforms.addDrawUniforms(this.uniforms);
            this.uniforms.drawUniform("sgvk_DepthScale", UniformType.VEC3);
            this.samplers = new ProgramSamplers(IrisVoxyLods.this.parent.getPackSamplers(), var10);
            this.samplers
               .setExternalBindings(
                  var0 -> var0 == 0
                     ? new TextureBinding("sgvk/atlas", IrisVoxyLods::atlasView, () -> GlSampler.MIPPED_NEAREST)
                     : new TextureBinding("sgvk/lightmap", () -> Minecraft.getInstance().gameRenderer.levelLightmap(), () -> GlSampler.LINEAR)
               );
            this.samplers
               .addTextureSampler(
                  new TextureBinding("sgvk/atlas", IrisVoxyLods::atlasView, () -> GlSampler.MIPPED_NEAREST),
                  false,
                  new String[]{"sgvk_Atlas", "blockModelAtlas"}
               );
            this.samplers
               .addTextureSampler(
                  new TextureBinding("sgvk/tintmask", IrisVoxyLods::tintView, () -> GlSampler.MIPPED_NEAREST), false, new String[]{"sgvk_TintMask"}
               );
            this.samplers
               .addTextureSampler(
                  new TextureBinding(
                     "sgvk/vanilladepth", () -> Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView(), () -> GlSampler.NEAREST
                  ),
                  false,
                  new String[]{"sgvk_VanillaDepth"}
               );
            Supplier var11 = IrisVoxyLods.this.parent::getFlippedAfterPrepare;
            IrisVoxyLods.this.parent
               .addGbufferOrShadowSamplers(this.samplers, this.samplers, var11, false, true, true, false, nullxx ? Phase.TRANSLUCENT : Phase.OPAQUE);
            this.samplers.finish();
            this.outputs = new Builder().program(nullx, nullxxxxx, Set.of()).build(32).program(nullx);
            this.framebuffer = nullxxxxxxx.createDHFramebuffer((ImmutableSet)var11.get(), Arrays.stream(nullxxxxx).sorted().toArray());
            this.blends = this.outputs.remapBlends(IrisVoxyLods.this.blends(nullxxxxx.length, nullxx));
         } catch (RuntimeException | Error var12) {
            this.uniforms.close();
            throw var12;
         }
      }

      boolean prepare() {
         RuntimeException var1 = null;

         for (int var2 = 0; var2 < this.variants.size(); var2++) {
            GraphicsShader var3 = null;

            try {
               PatchedShader var4 = TransformPatcher.patchProgram(this.name, this.variants.get(var2), this.samplers, this.uniforms, this.outputs);
               if (!GraphicsBackend.isVulkan()) {
                  IrisVoxyLods.trialCompile(this.name, var4.sources());
               }

               var3 = Iris.getRenderBackend().createGraphicsShader(this.name, var4, this.samplers, this.uniforms);
               this.uniforms.resolveLayout(var3.getSource().layout());
               RenderPipeline var5 = RenderPipeline.builder(new Snippet[0])
                  .withLocation("sgvulkanite/" + this.name)
                  .withVertexShader("core/screenquad")
                  .withFragmentShader("core/blit_screen")
                  .withVertexBinding(0, IrisVoxyLods.FORMAT)
                  .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                  .withCull(false)
                  .withColorTargetState(ColorTargetState.DEFAULT)
                  .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN, true))
                  .build();
               List var6 = WorldShaderTransformer.attributes((String)var3.getSource().sources().get(PatchShaderType.VERTEX), List.of(IrisVoxyLods.FORMAT));
               if (this.zeroVertices == null && var6.stream().anyMatch(var0 -> var0.binding() == 1)) {
                  ByteBuffer var7 = MemoryUtil.memCalloc(32);

                  try {
                     this.zeroVertices = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite voxy zero vertex attributes", 32, var7);
                  } finally {
                     MemoryUtil.memFree(var7);
                  }
               }

               FramebufferDescription var13 = new FramebufferDescription(this.framebuffer.getColorViews(), GpuFormat.D32_FLOAT);
               this.pipeline = var3.createPipeline(new PipelineState(var13, this.blends, var6, 52, var5, false, this.zeroVertices));
               this.shader = var3;
               if (var2 > 0) {
                  SGVulkanite.LOGGER
                     .info(
                        "The shader packs voxy program {} needs face as an int here ({})",
                        this.name,
                        var1 == null ? "" : String.valueOf(var1.getMessage()).lines().findFirst().orElse("")
                     );
               }

               return true;
            } catch (RuntimeException var12) {
               var1 = var12;
               if (var3 != null) {
                  var3.close();
               }
            }
         }

         SGVulkanite.LOGGER.warn("The shader pack's voxy program {} does not compile with SGVK LODs", this.name, var1);
         return false;
      }

      void draw(GpuBuffer var1, GpuBuffer var2, Consumer<CIBaVYmZcO.NhLhcYoIwK> var3, GpuTextureView var4) {
         if (this.pipeline != null) {
            RenderTarget var5 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            boolean var6 = IrisVoxyLods.this.patch.useViewportDims() || var5.width == IrisVoxyLods.this.width && var5.height == IrisVoxyLods.this.height;
            this.uniforms
               .set3f(
                  "sgvk_DepthScale",
                  var6 ? 1.0F : (float)var5.width / IrisVoxyLods.this.width,
                  var6 ? 1.0F : (float)var5.height / IrisVoxyLods.this.height,
                  0.0F
               );
            GbufferPrograms.setOverridePhase(this.translucent ? WorldRenderingPhase.TERRAIN_TRANSLUCENT : WorldRenderingPhase.TERRAIN_SOLID);
            boolean var7 = ImmediateState.temporarilyIgnorePass;
            ImmediateState.temporarilyIgnorePass = true;

            try {
               CommonUniforms.writeDrawUniforms(this.uniforms);
               RenderBackend var8 = Iris.getRenderBackend();
               Vector2i var9 = new Vector2i(IrisVoxyLods.this.width, IrisVoxyLods.this.height);
               final IrisRenderPass var10 = var8.createRenderPass(this.name, this.pipeline.framebuffer(), this.framebuffer.getColorViews(), var4, var9);

               try {
                  var10.setViewport(0, 0, var9.x, var9.y);
                  var10.setVertexBuffer(0, var1.slice(0L, var1.size()));
                  var10.setIndexBuffer(var2, IndexType.INT);
                  var10.bindPipeline(this.pipeline);
                  var3.accept(new CIBaVYmZcO.NhLhcYoIwK() {
                     @Override
                     public void indexed(int var1, int var2x, int var3x) {
                        var10.drawIndexed(var1, 1, var2x, var3x, 0);
                     }

                     @Override
                     public void indirect(GpuBufferSlice var1, int var2x) {
                        var10.drawIndexedIndirect(var1, var2x);
                     }
                  });
               } catch (Throwable var18) {
                  if (var10 != null) {
                     try {
                        var10.close();
                     } catch (Throwable var17) {
                        var18.addSuppressed(var17);
                     }
                  }

                  throw var18;
               }

               if (var10 != null) {
                  var10.close();
               }
            } finally {
               ImmediateState.temporarilyIgnorePass = var7;
               GbufferPrograms.setOverridePhase(null);
            }
         }
      }

      void close() {
         this.uniforms.close();
         this.framebuffer.destroy();
         GraphicsPipeline var1 = this.pipeline;
         GraphicsShader var2 = this.shader;
         if (var1 != null) {
            Iris.getRenderBackend().retire(var1::close);
         }

         if (var2 != null) {
            Iris.getRenderBackend().retire(var2::close);
         }

         if (this.zeroVertices != null) {
            GpuBuffer var3 = this.zeroVertices;
            Iris.getRenderBackend().retire(var3::close);
         }

         this.pipeline = null;
         this.shader = null;
         this.zeroVertices = null;
      }
   }
}
