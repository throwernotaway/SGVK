package mobius.sgvulkanite.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Map.Entry;
import java.util.function.Function;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CQcDjRsAXb;
import mobius.sgvulkanite.blaze.CpszlbJAZS;
import mobius.sgvulkanite.mixin.iris.VoxyCustomUniformsAccessor;
import mobius.sgvulkanite.p5e399bb6.COgebzzMCm;
import mobius.sgvulkanite.p60b7ed69.CAjinwvcxA;
import mobius.sgvulkanite.p75891403.ChIiMGZwtV;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.gl.framebuffer.GlFramebuffer;
import net.irisshaders.iris.gl.program.Program;
import net.irisshaders.iris.gl.program.ProgramBuilder;
import net.irisshaders.iris.gl.sampler.GlSampler;
import net.irisshaders.iris.gl.shader.ShaderType;
import net.irisshaders.iris.gl.state.FogMode;
import net.irisshaders.iris.gl.state.ValueUpdateNotifier;
import net.irisshaders.iris.gl.texture.TextureType;
import net.irisshaders.iris.gl.uniform.DynamicLocationalUniformHolder;
import net.irisshaders.iris.gl.uniform.LocationalUniformHolder;
import net.irisshaders.iris.gl.uniform.Uniform;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.gl.uniform.UniformType;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.samplers.IrisSamplers;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import net.irisshaders.iris.targets.RenderTargets;
import net.irisshaders.iris.uniforms.CommonUniforms;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.ARBDrawBuffersBlend;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL40C;
import org.lwjgl.opengl.GLCapabilities;

public final class VoxyLods implements COgebzzMCm {
   private static GlSampler mippedNearest;
   private static GlSampler nearest;
   private static final float NEAR = 16.0F;
   private static final float NEAR_CLOSE = 8.0F;
   private static final float MIN_FAR = 48000.0F;
   private static final boolean REVERSED = false;
   private static final float EMPTY = 1.0F;
   public static final Matrix4f MODEL_VIEW = new Matrix4f();
   public static final Matrix4f MODEL_VIEW_INV = new Matrix4f();
   public static final Matrix4f MODEL_VIEW_PREV = new Matrix4f();
   public static final Matrix4f PROJ = new Matrix4f();
   public static final Matrix4f PROJ_INV = new Matrix4f();
   public static final Matrix4f PROJ_PREV = new Matrix4f();
   public static final Matrix4f VIEW_PROJ = new Matrix4f();
   public static final Matrix4f VIEW_PROJ_INV = new Matrix4f();
   public static final Matrix4f VIEW_PROJ_PREV = new Matrix4f();
   private static final Matrix4f VANILLA_VIEW_PROJ = new Matrix4f();
   private static final Matrix4f VANILLA_VIEW_PROJ_INV = new Matrix4f();
   private static int renderDistance;
   private static final float MAX_RENDER_BLOCKS = 131072.0F;
   private final VoxyPatch patch;
   private final IrisRenderingPipeline pipeline;
   private final RenderTargets targets;
   private final CustomUniforms uniforms;
   private final Program opaque;
   private final Program translucent;
   private final int opaqueViewProj;
   private final int translucentViewProj;
   private final GlFramebuffer opaqueTarget;
   private final GlFramebuffer translucentTarget;
   private int opaqueBuffers;
   private int translucentBuffers;
   private boolean translucentPackBlending = true;
   private final int stencil;
   private final int stencilScale;
   private final int stencilEmpty;
   private final int mergeReversed;
   private final int merge;
   private final int mergeMatrix;
   private final int mergeSize;
   private final int mergeTarget;
   private final int emptyArray;
   private final int vertexArray;
   private final int depthSampler;
   private int opaqueDepth;
   private int translucentDepth;
   private int width;
   private int height;
   private static int atlas;
   private static int tintMask;
   private final float[] matrix = new float[16];
   private static final String FALLBACK_OPAQUE = "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, 1.0);\n}\n";
   private static final String FALLBACK_TRANSLUCENT = "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n";
   private int savedFramebuffer;
   private final int[] savedViewport = new int[4];
   private static final String IRIS_VERSION_MARK = "#warning IRIS_JCPP_GLSL_VERSION";
   private static final String IRIS_EXTENSION_MARK = "#warning IRIS_JCPP_GLSL_EXTENSION";

   static GlSampler mippedNearest() {
      if (mippedNearest == null) {
         mippedNearest = new GlSampler(false, true, false, false);
      }

      return mippedNearest;
   }

   public static GlSampler nearest() {
      if (nearest == null) {
         nearest = new GlSampler(false, false, false, false);
      }

      return nearest;
   }

   private VoxyLods(VoxyPatch var1, IrisRenderingPipeline var2, RenderTargets var3, CustomUniforms var4) {
      this.patch = var1;
      this.pipeline = var2;
      this.targets = var3;
      this.uniforms = var4;
      Map var5 = uniformTypes(var4);
      String var6 = header(var1, var5);
      String var7 = glslVersion();
      GlFramebuffer var8 = this.target(var1.opaqueDrawBuffers(), "sgvulkanite_voxy_opaque");
      GlFramebuffer var9 = this.target(var1.translucentDrawBuffers(), "sgvulkanite_voxy_translucent");
      this.opaque = var8 != null
         ? this.programOrPlain(
            "sgvulkanite_voxy_opaque",
            var7,
            var6,
            var1.opaque(),
            "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, 1.0);\n}\n",
            false
         )
         : this.program(
            "sgvulkanite_voxy_opaque",
            var7,
            "",
            "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, 1.0);\n}\n",
            false,
            true
         );
      this.translucent = var9 != null
         ? this.programOrPlain(
            "sgvulkanite_voxy_translucent",
            var7,
            var6,
            var1.translucent(),
            "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n",
            true
         )
         : this.program(
            "sgvulkanite_voxy_translucent",
            var7,
            "",
            "layout(location = 0) out vec4 sgvk_out;\nuniform sampler2D lightmap;\nvoid voxy_emitFragment(VoxyFragmentParameters parameters) {\n    vec3 light = textureLod(lightmap, parameters.lightMap, 0.0).rgb;\n    sgvk_out = vec4(parameters.sampledColour.rgb * parameters.tinting.rgb * light, parameters.sampledColour.a);\n}\n",
            true,
            true
         );
      this.opaqueBuffers = var8 != null ? var1.opaqueDrawBuffers().length : 1;
      this.translucentBuffers = var9 != null ? var1.translucentDrawBuffers().length : 1;
      this.translucentPackBlending = var9 != null;
      this.opaqueViewProj = GL40C.glGetUniformLocation(this.opaque.getProgramId(), "sgvk_ViewProj");
      this.translucentViewProj = GL40C.glGetUniformLocation(this.translucent.getProgramId(), "sgvk_ViewProj");
      this.opaqueTarget = var8 != null ? var8 : var3.createDHFramebuffer(var2.getFlippedAfterPrepare(), new int[]{0});
      this.translucentTarget = var9 != null ? var9 : var3.createDHFramebuffer(var2.getFlippedAfterPrepare(), new int[]{0});
      String var10 = CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_screen.vsh");
      this.stencil = link(
         "voxy_stencil", "#version 330 core\n" + var10, "#version 330 core\n" + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_stencil.fsh")
      );
      this.stencilScale = GL40C.glGetUniformLocation(this.stencil, "Scale");
      this.stencilEmpty = GL40C.glGetUniformLocation(this.stencil, "Empty");
      this.merge = link("voxy_merge", "#version 330 core\n" + var10, "#version 330 core\n" + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_merge.fsh"));
      this.mergeMatrix = GL40C.glGetUniformLocation(this.merge, "ToVanilla");
      this.mergeSize = GL40C.glGetUniformLocation(this.merge, "Size");
      this.mergeReversed = GL40C.glGetUniformLocation(this.merge, "Reversed");
      GlStateManager._glUseProgram(this.stencil);
      GL40C.glUniform1i(GL40C.glGetUniformLocation(this.stencil, "VanillaDepth"), 0);
      GlStateManager._glUseProgram(this.merge);
      GL40C.glUniform1i(GL40C.glGetUniformLocation(this.merge, "LodDepth"), 0);
      GlStateManager._glUseProgram(0);
      ChIiMGZwtV.mNHZljMNBP();
      this.mergeTarget = GL40C.glGenFramebuffers();
      this.emptyArray = GL40C.glGenVertexArrays();
      this.vertexArray = GL40C.glGenVertexArrays();
      this.depthSampler = GL40C.glGenSamplers();
      GL40C.glSamplerParameteri(this.depthSampler, 10241, 9728);
      GL40C.glSamplerParameteri(this.depthSampler, 10240, 9728);
      GL40C.glSamplerParameteri(this.depthSampler, 10242, 33071);
      GL40C.glSamplerParameteri(this.depthSampler, 10243, 33071);
      GL40C.glSamplerParameteri(this.depthSampler, 34892, 0);
   }

   private @Nullable GlFramebuffer target(int[] var1, String var2) {
      try {
         return this.targets.createDHFramebuffer(this.pipeline.getFlippedAfterPrepare(), var1);
      } catch (IllegalStateException var4) {
         SGVulkanite.LOGGER
            .warn(
               "The {} program of the shader pack writes buffers {} this Iris does not have ({}), it gets a plain lit color in buffer 0",
               new Object[]{var2, Arrays.toString(var1), var4.getMessage()}
            );
         return null;
      }
   }

   private Program programOrPlain(String var1, String var2, String var3, @Nullable String var4, String var5, boolean var6) {
      if (var4 != null) {
         try {
            return this.program(var1, var2, var3, var4, var6, false);
         } catch (RuntimeException var8) {
            SGVulkanite.LOGGER.warn("The {} program of the shader pack does not compile w/ the LODs, they are drawn in a plain lit color instead", var1, var8);
         }
      }

      return this.program(var1, var2, "", var5, var6, true);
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
         SGVulkanite.LOGGER.warn("The voxy.json of the shader pack in {} could not be read, the LODs are hidden w/ it", var0.getPathString(), var3);
         return null;
      }
   }

   public static @Nullable VoxyLods create(@Nullable VoxyPatch var0, IrisRenderingPipeline var1, RenderTargets var2, CustomUniforms var3) {
      if (var0 == null) {
         return null;
      }

      try {
         VoxyLods var4 = new VoxyLods(var0, var1, var2, var3);
         SGVulkanite.LOGGER.info("SGVK D0085 {} {}", Arrays.toString(var0.opaqueDrawBuffers()), Arrays.toString(var0.translucentDrawBuffers()));
         return var4;
      } catch (RuntimeException var5) {
         SGVulkanite.LOGGER.warn("The voxy programs of the shader pack do not work w/ the LODs, the LODs are hidden w/ it", var5);
         return null;
      }
   }

   public static @Nullable VoxyLods current() {
      return Iris.getPipelineManager().getPipelineNullable() instanceof VoxyHolders.Pipeline var1 ? var1.sgvulkanite$voxyLods() : null;
   }

   public static int renderDistance() {
      return renderDistance;
   }

   public static void capture(@Nullable Matrix4fc var0, @Nullable Matrix4fc var1) {
      if (var0 != null && var1 != null) {
         MODEL_VIEW_PREV.set(MODEL_VIEW);
         PROJ_PREV.set(PROJ);
         VIEW_PROJ_PREV.set(VIEW_PROJ);
         MODEL_VIEW.set(var1);
         MODEL_VIEW.invert(MODEL_VIEW_INV);
         float var2 = Minecraft.m_91087_().f_91066_.m_193772_() <= 2 ? 8.0F : 16.0F;
         float var3 = Math.max(48000.0F, SGVulkanite.fogEndBlocks() * 1.5F);
         standard(var0, var2, var3, PROJ);
         VANILLA_VIEW_PROJ.set(var0).mul(MODEL_VIEW);
         VANILLA_VIEW_PROJ.invert(VANILLA_VIEW_PROJ_INV);
         PROJ.invert(PROJ_INV);
         PROJ.mul(MODEL_VIEW, VIEW_PROJ);
         VIEW_PROJ.invert(VIEW_PROJ_INV);
         renderDistance = Math.round(Math.min(SGVulkanite.fogEndBlocks(), 131072.0F) / 16.0F);
         VoxyLods var4 = current();
         if (var4 != null) {
            var4.clear();
         }
      }
   }

   private static void standard(Matrix4fc var0, float var1, float var2, Matrix4f var3) {
      var3.set(var0);
      var3.m22(-(var2 + var1) / (var2 - var1));
      var3.m32(-2.0F * var2 * var1 / (var2 - var1));
      var3.m23(-1.0F);
      var3.m33(0.0F);
   }

   @Override
   public void textures(int var1, int var2) {
      atlas = var1;
      tintMask = var2;
   }

   public static int depthTexture(Object var0, boolean var1) {
      VoxyLods var2 = var0 instanceof VoxyHolders.Pipeline var3 ? var3.sgvulkanite$voxyLods() : null;
      return var2 == null ? 0 : (var1 ? var2.translucentDepth : var2.opaqueDepth);
   }

   @Override
   public boolean reversed() {
      return false;
   }

   @Override
   public int opaqueDepth() {
      return this.opaqueDepth;
   }

   @Override
   public boolean fullSize() {
      RenderTarget var1 = Minecraft.m_91087_().m_91385_();
      return this.width == var1.f_83915_ && this.height == var1.f_83916_;
   }

   @Override
   public Matrix4f toVanilla(Matrix4fc var1, Matrix4f var2) {
      return var2.set(var1).mul(VIEW_PROJ_INV);
   }

   @Override
   public Matrix4f vanillaToCull(Matrix4fc var1, Matrix4f var2) {
      return var2.set(var1).mul(VANILLA_VIEW_PROJ_INV);
   }

   @Override
   public Matrix4f lodToVanillaClip(Matrix4f var1) {
      return var1.set(VANILLA_VIEW_PROJ).mul(VIEW_PROJ_INV);
   }

   private void ensureSize() {
      RenderTarget var1 = Minecraft.m_91087_().m_91385_();
      int var2 = Math.max(1, Math.round(var1.f_83915_ * this.patch.renderScaleX()));
      int var3 = Math.max(1, Math.round(var1.f_83916_ * this.patch.renderScaleY()));
      if (var2 != this.width || var3 != this.height || this.opaqueDepth == 0) {
         this.width = var2;
         this.height = var3;
         if (this.opaqueDepth != 0) {
            GL40C.glDeleteTextures(this.opaqueDepth);
            GL40C.glDeleteTextures(this.translucentDepth);
         }

         this.opaqueDepth = depthTexture(var2, var3);
         this.translucentDepth = depthTexture(var2, var3);
         attach(this.opaqueTarget, this.opaqueDepth);
         attach(this.translucentTarget, this.translucentDepth);
      }
   }

   private static int depthTexture(int var0, int var1) {
      int var2 = GL40C.glGenTextures();
      GlStateManager._activeTexture(33984);
      GlStateManager._bindTexture(var2);
      GL40C.glTexImage2D(3553, 0, 36013, var0, var1, 0, 34041, 36269, (ByteBuffer)null);
      GL40C.glTexParameteri(3553, 10241, 9728);
      GL40C.glTexParameteri(3553, 10240, 9728);
      GL40C.glTexParameteri(3553, 10242, 33071);
      GL40C.glTexParameteri(3553, 10243, 33071);
      GL40C.glTexParameteri(3553, 33085, 0);
      GL40C.glTexParameteri(3553, 34892, 0);
      GlStateManager._bindTexture(0);
      return var2;
   }

   private static void attach(GlFramebuffer var0, int var1) {
      int var2 = GL40C.glGetInteger(36006);
      GlStateManager._glBindFramebuffer(36009, var0.getId());
      GL40C.glFramebufferTexture2D(36009, 33306, 3553, var1, 0);
      GlStateManager._glBindFramebuffer(36009, var2);
   }

   private void clear() {
      this.ensureSize();
      int var1 = GL40C.glGetInteger(36006);
      GlStateManager._depthMask(true);
      GL40C.glStencilMask(255);

      for (GlFramebuffer var5 : new GlFramebuffer[]{this.opaqueTarget, this.translucentTarget}) {
         GlStateManager._glBindFramebuffer(36009, var5.getId());
         GL40C.glClearBufferfi(34041, 0, 1.0F, 1);
      }

      GlStateManager._glBindFramebuffer(36009, var1);
   }

   private void save() {
      this.savedFramebuffer = GL40C.glGetInteger(36006);
      GL40C.glGetIntegerv(2978, this.savedViewport);
   }

   private void restore() {
      GL40C.glDisable(2960);
      GL40C.glStencilMask(255);
      GL40C.glBindSampler(0, 0);
      GlStateManager._glBindVertexArray(0);
      Program.unbind();
      ChIiMGZwtV.mNHZljMNBP();
      ChIiMGZwtV.mpesJXHklI();
      GlStateManager._glBindFramebuffer(36009, this.savedFramebuffer);
      GlStateManager._viewport(this.savedViewport[0], this.savedViewport[1], this.savedViewport[2], this.savedViewport[3]);
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._depthMask(true);
      GlStateManager._enableDepthTest();
      GlStateManager._enableBlend();
      GlStateManager._disableBlend();
      GlStateManager._blendFuncSeparate(1, 0, 1, 0);
      GlStateManager._blendFuncSeparate(770, 771, 1, 771);
   }

   @Override
   public void begin(int var1) {
      this.ensureSize();
      this.save();
      RenderTarget var2 = Minecraft.m_91087_().m_91385_();
      GlStateManager._glBindFramebuffer(36009, this.opaqueTarget.getId());
      GlStateManager._viewport(0, 0, this.width, this.height);
      GlStateManager._depthMask(true);
      GL40C.glStencilMask(255);
      GL40C.glClearBufferfi(34041, 0, 1.0F, 1);
      GlStateManager._glUseProgram(this.stencil);
      boolean var3 = this.patch.useViewportDims() || var2.f_83915_ == this.width && var2.f_83916_ == this.height;
      GL40C.glUniform1f(this.stencilEmpty, 1.0F);
      GL40C.glUniform2f(this.stencilScale, var3 ? 1.0F : (float)var2.f_83915_ / this.width, var3 ? 1.0F : (float)var2.f_83916_ / this.height);
      GlStateManager._activeTexture(33984);
      GlStateManager._bindTexture(var1);
      GL40C.glBindSampler(0, this.depthSampler);
      GlStateManager._disableDepthTest();
      GlStateManager._colorMask(false, false, false, false);
      GL40C.glEnable(2960);
      GL40C.glStencilFunc(519, 0, 255);
      GL40C.glStencilOp(7680, 7680, 7681);
      GlStateManager._glBindVertexArray(this.emptyArray);
      GL40C.glDrawArrays(4, 0, 3);
      GlStateManager._bindTexture(0);
      this.restore();
   }

   @Override
   public void drawOpaque(int var1, int var2, Runnable var3) {
      this.draw(this.opaque, this.opaqueViewProj, this.opaqueTarget, false, var1, var2, var3);
   }

   @Override
   public void beginTranslucent() {
      int var1 = GL40C.glGetInteger(36010);
      int var2 = GL40C.glGetInteger(36006);
      GlStateManager._glBindFramebuffer(36008, this.opaqueTarget.getId());
      GlStateManager._glBindFramebuffer(36009, this.translucentTarget.getId());
      GL40C.glBlitFramebuffer(0, 0, this.width, this.height, 0, 0, this.width, this.height, 1280, 9728);
      GlStateManager._glBindFramebuffer(36008, var1);
      GlStateManager._glBindFramebuffer(36009, var2);
   }

   @Override
   public void drawTranslucent(int var1, int var2, Runnable var3) {
      this.draw(this.translucent, this.translucentViewProj, this.translucentTarget, true, var1, var2, var3);
   }

   private void draw(Program var1, int var2, GlFramebuffer var3, boolean var4, int var5, int var6, Runnable var7) {
      this.save();
      GlStateManager._glBindFramebuffer(36009, var3.getId());
      GlStateManager._viewport(0, 0, this.width, this.height);
      var1.use();
      Object2IntMap var8 = ((VoxyCustomUniformsAccessor)this.uniforms).sgvulkanite$locations().get(var1);
      if (var8 != null) {
         var8.forEach((var0, var1x) -> var0.push(var1x));
      }

      GL40C.glUniformMatrix4fv(var2, false, VIEW_PROJ.get(this.matrix));
      GlStateManager._activeTexture(33986);
      GlStateManager._bindTexture(((CpszlbJAZS)CQcDjRsAXb.mqXFXyAIHM().texture()).glId());
      GlStateManager._activeTexture(33984);
      GlStateManager._enableDepthTest();
      GlStateManager._depthFunc(515);
      GlStateManager._depthMask(true);
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._disableCull();
      GL40C.glEnable(2960);
      GL40C.glStencilFunc(514, 1, 255);
      GL40C.glStencilOp(7680, 7680, 7680);
      GL40C.glStencilMask(0);
      int var9 = var4 ? this.translucentBuffers : this.opaqueBuffers;

      for (int var10 = 0; var10 < var9; var10++) {
         if (var4) {
            GL40C.glEnablei(3042, var10);
            blendFuncSeparatei(var10, 770, 771, 1, 771);
         } else {
            GL40C.glDisablei(3042, var10);
         }
      }

      if (var4 && this.translucentPackBlending && this.patch.blending() != null) {
         String[] var13 = this.patch.blending().get(-1);
         if (this.patch.blending().containsKey(-1)) {
            for (int var11 = 0; var11 < var9; var11++) {
               blend(var11, var13);
            }
         }

         for (Entry var12 : this.patch.blending().entrySet()) {
            if ((Integer)var12.getKey() >= 0) {
               blend((Integer)var12.getKey(), (String[])var12.getValue());
            }
         }
      }

      GlStateManager._glBindVertexArray(this.vertexArray);
      GL40C.glBindBuffer(34962, var5);
      byte var14 = 52;
      GL40C.glEnableVertexAttribArray(0);
      GL40C.glVertexAttribPointer(0, 3, 5126, false, var14, 0L);
      GL40C.glEnableVertexAttribArray(1);
      GL40C.glVertexAttribIPointer(1, 1, 5125, var14, 12L);
      GL40C.glEnableVertexAttribArray(2);
      GL40C.glVertexAttribPointer(2, 2, 5126, false, var14, 16L);
      GL40C.glEnableVertexAttribArray(3);
      GL40C.glVertexAttribIPointer(3, 1, 5125, var14, 24L);
      GL40C.glEnableVertexAttribArray(4);
      GL40C.glVertexAttribIPointer(4, 1, 5125, var14, 28L);
      GL40C.glEnableVertexAttribArray(5);
      GL40C.glVertexAttribIPointer(5, 1, 5125, var14, 32L);
      GL40C.glEnableVertexAttribArray(6);
      GL40C.glVertexAttribPointer(6, 2, 5126, false, var14, 36L);
      GL40C.glBindBuffer(34963, var6);
      var7.run();
      GL40C.glBindBuffer(34962, 0);

      for (int var16 = 0; var16 < var9; var16++) {
         GL40C.glDisablei(3042, var16);
      }

      this.restore();
   }

   private static void blend(int var0, String @Nullable [] var1) {
      if (var1 == null) {
         GL40C.glDisablei(3042, var0);
      } else {
         GL40C.glEnablei(3042, var0);
         blendFuncSeparatei(var0, factor(var1[0]), factor(var1[1]), factor(var1[2]), factor(var1[3]));
      }
   }

   static void blendFuncSeparatei(int var0, int var1, int var2, int var3, int var4) {
      GLCapabilities var5 = GL.getCapabilities();
      if (var5.glBlendFuncSeparatei != 0L) {
         GL40C.glBlendFuncSeparatei(var0, var1, var2, var3, var4);
      } else if (var5.glBlendFuncSeparateiARB != 0L) {
         ARBDrawBuffersBlend.glBlendFuncSeparateiARB(var0, var1, var2, var3, var4);
      } else {
         GL40C.glBlendFuncSeparate(var1, var2, var3, var4);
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

   @Override
   public void finish(int var1, Matrix4fc var2) {
      if (!this.patch.excludeLodsFromVanillaDepth()) {
         RenderTarget var3 = Minecraft.m_91087_().m_91385_();
         if (this.patch.useViewportDims() || var3.f_83915_ == this.width && var3.f_83916_ == this.height) {
            this.save();
            GlStateManager._glBindFramebuffer(36009, this.mergeTarget);
            GL40C.glFramebufferTexture2D(36009, 36096, 3553, var1, 0);
            GL40C.glDrawBuffer(0);
            GlStateManager._viewport(0, 0, this.width, this.height);
            GlStateManager._glUseProgram(this.merge);
            GL40C.glUniformMatrix4fv(this.mergeMatrix, false, var2.get(this.matrix));
            GL40C.glUniform2f(this.mergeSize, this.width, this.height);
            GL40C.glUniform1i(this.mergeReversed, 0);
            GlStateManager._activeTexture(33984);
            GlStateManager._bindTexture(this.translucentDepth);
            GL40C.glBindSampler(0, this.depthSampler);
            GlStateManager._enableDepthTest();
            GlStateManager._depthFunc(515);
            GlStateManager._depthMask(true);
            GlStateManager._colorMask(false, false, false, false);
            GlStateManager._glBindVertexArray(this.emptyArray);
            GL40C.glDrawArrays(4, 0, 3);
            GlStateManager._bindTexture(0);
            this.restore();
         }
      }
   }

   public void close() {
      this.opaque.destroy();
      this.translucent.destroy();
      GL40C.glDeleteProgram(this.stencil);
      GL40C.glDeleteProgram(this.merge);
      GL40C.glDeleteFramebuffers(this.mergeTarget);
      GL40C.glDeleteVertexArrays(this.emptyArray);
      GL40C.glDeleteVertexArrays(this.vertexArray);
      GL40C.glDeleteSamplers(this.depthSampler);
      if (this.opaqueDepth != 0) {
         GL40C.glDeleteTextures(this.opaqueDepth);
         GL40C.glDeleteTextures(this.translucentDepth);
      }

      this.opaqueDepth = 0;
      this.translucentDepth = 0;
   }

   private Program program(String var1, String var2, String var3, String var4, boolean var5, boolean var6) {
      StringBuilder var7 = new StringBuilder(var2).append('\n');
      StringBuilder var8 = new StringBuilder();
      StringBuilder var9 = new StringBuilder();

      for (String var13 : var4.split("\n", -1)) {
         String var14 = var13.trim();
         if (!var14.startsWith("#warning IRIS_JCPP_GLSL_VERSION")) {
            if (var14.startsWith("#warning IRIS_JCPP_GLSL_EXTENSION")) {
               var14 = "#extension" + var14.substring("#warning IRIS_JCPP_GLSL_EXTENSION".length());
            }

            if (!var14.startsWith("#version")) {
               if (var14.startsWith("#extension")) {
                  var8.append(var14).append('\n');
               } else {
                  var9.append(var13).append('\n');
               }
            }
         }
      }

      var7.append(var8);
      var7.append("#define PATCHED_SHADER\n");
      if (var5) {
         var7.append("#define TRANSLUCENT\n");
      }

      var7.append(
         "#define UP_FACE_TINT 1.0\n#define DOWN_FACE_TINT 0.5\n#define Z_AXIS_FACE_TINT 0.8\n#define X_AXIS_FACE_TINT 0.6\n#define NO_SHADE_FACE_TINT 1.0\n"
      );
      String var17 = var6 ? null : this.patch.taaOffset();
      if (var17 != null) {
         var7.append("#define TAA_PATCH\n");
      }

      String var18 = var7
         + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_lod.vsh")
         + "\n"
         + (var17 != null ? var3 + "\nvec2 taaShift() " + var17 + "\n" : "vec2 taaShift() { return vec2(0.0); }\n");
      String var20 = var7 + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_lod.fsh") + "\n" + var3 + "\n" + var9;
      var18 = depthPatched(var18, ShaderType.VERTEX);

      ProgramBuilder var21;
      try {
         var21 = ProgramBuilder.begin(var1, var18, null, depthPatched(var20, ShaderType.FRAGMENT), IrisSamplers.WORLD_RESERVED_TEXTURE_UNITS);
      } catch (RuntimeException var16) {
         String var15 = var20.replaceFirst("#define PATCHED_SHADER\n", "#define PATCHED_SHADER\n#define SGVK_FACE int\n");
         var21 = ProgramBuilder.begin(var1, var18, null, depthPatched(var15, ShaderType.FRAGMENT), IrisSamplers.WORLD_RESERVED_TEXTURE_UNITS);
         SGVulkanite.LOGGER.info("The voxy program of the shader pack needs face as an int here ({})", var16.getMessage().lines().findFirst().orElse(""));
      }

      CommonUniforms.addDynamicUniforms(var21, FogMode.PER_FRAGMENT);
      this.uniforms.assignTo(var21);
      this.pipeline.addGbufferOrShadowSamplers(var21, var21, this.pipeline::getFlippedAfterPrepare, false, false, true, false);
      var21.addDynamicSampler(TextureType.TEXTURE_2D, () -> atlas, mippedNearest(), new String[]{"sgvk_Atlas", "blockModelAtlas"});
      var21.addDynamicSampler(TextureType.TEXTURE_2D, () -> tintMask, mippedNearest(), new String[]{"sgvk_TintMask"});
      Program var22 = var21.build();
      this.uniforms.mapholderToPass(var21, var22);
      return var22;
   }

   private static String depthPatched(String var0, ShaderType var1) {
      return var0;
   }

   private static String header(VoxyPatch var0, Map<String, UniformType> var1) {
      StringBuilder var2 = new StringBuilder();

      for (String var4 : var0.uniforms()) {
         UniformType var5 = (UniformType)var1.get(var4);
         if (var5 == null) {
            SGVulkanite.LOGGER.warn("The voxy.json of the shader pack asks for uniform {}, which Iris does not have", var4);
         } else {
            var2.append("uniform ").append(glsl(var5)).append(' ').append(var4).append(";\n");
         }
      }

      for (Entry var7 : var0.samplers().entrySet()) {
         if (!((String)var7.getKey()).equals("blockModelAtlas")) {
            var2.append("uniform ").append((String)var7.getValue()).append(' ').append((String)var7.getKey()).append(";\n");
         }
      }

      if (!var0.ssbos().isEmpty()) {
         SGVulkanite.LOGGER.warn("The voxy.json of the shader pack asks for buffer objects, which are not supported");
      }

      return var2.toString();
   }

   private static String glsl(UniformType var0) {
      return switch (var0) {
         case INT -> "int";
         case FLOAT -> "float";
         case MAT3 -> "mat3";
         case MAT4 -> "mat4";
         case VEC2 -> "vec2";
         case VEC2I -> "ivec2";
         case VEC3 -> "vec3";
         case VEC3I -> "ivec3";
         case VEC4 -> "vec4";
         case VEC4I -> "ivec4";
         default -> throw new IncompatibleClassChangeError();
      };
   }

   private static String glslVersion() {
      GLCapabilities var0 = GL.getCapabilities();
      return var0.OpenGL46
         ? "#version 460 core"
         : (
            var0.OpenGL45
               ? "#version 450 core"
               : (var0.OpenGL43 ? "#version 430 core" : (var0.OpenGL42 ? "#version 420 core" : (var0.OpenGL41 ? "#version 410 core" : "#version 330 core")))
         );
   }

   static int link(String var0, String var1, String var2) {
      int var3 = GL40C.glCreateProgram();

      for (int[] var7 : new int[][]{{35633}, {35632}}) {
         int var8 = GL40C.glCreateShader(var7[0]);
         GL40C.glShaderSource(var8, var7[0] == 35633 ? var1 : var2);
         GL40C.glCompileShader(var8);
         if (GL40C.glGetShaderi(var8, 35713) == 0) {
            String var9 = GL40C.glGetShaderInfoLog(var8);
            GL40C.glDeleteShader(var8);
            GL40C.glDeleteProgram(var3);
            throw new IllegalStateException("Compiling " + var0 + ": " + var9);
         }

         GL40C.glAttachShader(var3, var8);
         GL40C.glDeleteShader(var8);
      }

      GL40C.glLinkProgram(var3);
      if (GL40C.glGetProgrami(var3, 35714) == 0) {
         String var10 = GL40C.glGetProgramInfoLog(var3);
         GL40C.glDeleteProgram(var3);
         throw new IllegalStateException("Linking " + var0 + ": " + var10);
      } else {
         return var3;
      }
   }

   private static Map<String, UniformType> uniformTypes(CustomUniforms var0) {
      VoxyLods.Recorder var1 = new VoxyLods.Recorder();
      CommonUniforms.addDynamicUniforms(var1, FogMode.PER_FRAGMENT);
      var0.assignTo(var1);
      return var1.types;
   }

   private static final class Recorder implements DynamicLocationalUniformHolder {
      final Map<String, UniformType> types = new HashMap<>();

      public LocationalUniformHolder addUniform(UniformUpdateFrequency var1, Uniform var2) {
         return this;
      }

      public OptionalInt location(String var1, UniformType var2) {
         this.types.putIfAbsent(var1, var2);
         return OptionalInt.empty();
      }

      public DynamicLocationalUniformHolder addDynamicUniform(Uniform var1, ValueUpdateNotifier var2) {
         return this;
      }

      public UniformHolder externallyManagedUniform(String var1, UniformType var2) {
         this.types.putIfAbsent(var1, var2);
         return this;
      }
   }
}
