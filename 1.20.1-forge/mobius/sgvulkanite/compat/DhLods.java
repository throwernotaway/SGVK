package mobius.sgvulkanite.compat;

import com.google.common.primitives.Ints;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CQcDjRsAXb;
import mobius.sgvulkanite.blaze.CpszlbJAZS;
import mobius.sgvulkanite.mixin.iris.VoxyCustomUniformsAccessor;
import mobius.sgvulkanite.p5e399bb6.COgebzzMCm;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.CAjinwvcxA;
import mobius.sgvulkanite.p75891403.ChIiMGZwtV;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.gl.blending.BlendModeOverride;
import net.irisshaders.iris.gl.blending.BufferBlendOverride;
import net.irisshaders.iris.gl.framebuffer.GlFramebuffer;
import net.irisshaders.iris.gl.program.Program;
import net.irisshaders.iris.gl.program.ProgramBuilder;
import net.irisshaders.iris.gl.state.FogMode;
import net.irisshaders.iris.gl.texture.TextureType;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.TransformPatcher;
import net.irisshaders.iris.samplers.IrisSamplers;
import net.irisshaders.iris.shaderpack.programs.ProgramSource;
import net.irisshaders.iris.targets.RenderTargets;
import net.irisshaders.iris.uniforms.CommonUniforms;
import net.irisshaders.iris.uniforms.builtin.BuiltinReplacementUniforms;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL40C;

public final class DhLods implements COgebzzMCm {
   private static final float NEAR = 16.0F;
   private static final float NEAR_CLOSE = 8.0F;
   private static final float MIN_FAR = 48000.0F;
   private static final float MAX_RENDER_BLOCKS = 131072.0F;
   public static final Matrix4f PROJ = new Matrix4f();
   private static final Matrix4f MODEL_VIEW = new Matrix4f();
   private static final Matrix4f VIEW_PROJ = new Matrix4f();
   private static final Matrix4f VIEW_PROJ_INV = new Matrix4f();
   private static final Matrix4f VANILLA_VIEW_PROJ = new Matrix4f();
   private static final Matrix4f VANILLA_VIEW_PROJ_INV = new Matrix4f();
   private static float near = 16.0F;
   private static float far = 48000.0F;
   private static int renderBlocks;
   private static int emptyDepth;
   private final IrisRenderingPipeline pipeline;
   private final CustomUniforms uniforms;
   private final DhLods.Pass opaque;
   private final DhLods.@Nullable Pass translucent;
   private final DhLods.@Nullable Pass models;
   private final GlFramebuffer opaqueTarget;
   private final GlFramebuffer translucentTarget;
   private final int stencil;
   private final int stencilScale;
   private final int stencilEmpty;
   private final int emptyArray;
   private final int vertexArray;
   private final int depthSampler;
   private int opaqueDepth;
   private int translucentDepth;
   private int width;
   private int height;
   private static int atlas;
   private static int blocks;
   private final float[] matrix = new float[16];
   private final float[] matrix3 = new float[9];
   private static volatile boolean packDh;
   private int savedFramebuffer;
   private final int[] savedViewport = new int[4];
   private static final Pattern INIT_CALL = Pattern.compile("_vert_init\\s*\\(\\s*\\)\\s*;");
   private static final Pattern MAIN = Pattern.compile("void\\s+main\\s*\\(");
   private static final String VERTEX_INIT = "in vec3 sgvk_Position;\nin vec4 sgvk_Color;\nin vec2 sgvk_UV0;\nin vec2 sgvk_Light;\nin vec3 sgvk_Normal;\nin float sgvk_Material;\nuniform sampler2D sgvk_Atlas;\nvoid sgvk_dhVertex() {\n    _vert_position = sgvk_Position;\n    vec4 average = textureLod(sgvk_Atlas, sgvk_UV0, 4.0);\n    _vert_color = vec4(average.rgb * sgvk_Color.rgb, SGVK_ALPHA);\n    _vert_normal = sgvk_Normal;\n    _vert_tex_light_coord = (sgvk_Light + 8.0) / 256.0;\n    dhMaterialId = int(sgvk_Material + 0.5);\n}\n";
   private static final String MODEL_INIT = "in vec3 sgvk_Position;\nin vec4 sgvk_Color;\nin vec2 sgvk_UV0;\nin vec2 sgvk_Light;\nin vec3 sgvk_Normal;\nin float sgvk_Material;\nin vec2 sgvk_MidTex;\nuniform sampler2D sgvk_Blocks;\nout vec2 sgvk_cutUv;\nvoid sgvk_dhVertex() {\n    _vert_position = sgvk_Position;\n    vec4 average = textureLod(sgvk_Blocks, sgvk_MidTex, 4.0);\n    _vert_color = vec4(average.rgb * sgvk_Color.rgb, 1.0);\n    _vert_normal = sgvk_Normal;\n    _vert_tex_light_coord = (sgvk_Light + 8.0) / 256.0;\n    dhMaterialId = int(sgvk_Material + 0.5);\n    sgvk_cutUv = sgvk_UV0;\n}\n";
   private static final String CUT_OUT = "in vec2 sgvk_cutUv;\nuniform sampler2D sgvk_Blocks;\n";

   private DhLods(IrisRenderingPipeline var1, RenderTargets var2, CustomUniforms var3, ProgramSource var4, @Nullable ProgramSource var5) {
      this.pipeline = var1;
      this.uniforms = var3;
      this.opaque = this.pass("dh_terrain", var4, false);
      this.translucent = var5 == null ? null : this.pass("dh_water", var5, true);
      this.models = this.modelPass(var4);
      this.opaqueTarget = var2.createDHFramebuffer(var1.getFlippedAfterPrepare(), this.opaque.drawBuffers());
      DhLods.Pass var6 = this.translucent != null ? this.translucent : this.opaque;
      this.translucentTarget = var2.createDHFramebuffer(var1.getFlippedAfterTranslucent(), var6.drawBuffers());
      String var7 = CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_screen.vsh");
      this.stencil = VoxyLods.link(
         "dh_stencil", "#version 330 core\n" + var7, "#version 330 core\n" + CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/pack/voxy_stencil.fsh")
      );
      this.stencilScale = GL40C.glGetUniformLocation(this.stencil, "Scale");
      this.stencilEmpty = GL40C.glGetUniformLocation(this.stencil, "Empty");
      GlStateManager._glUseProgram(this.stencil);
      GL40C.glUniform1i(GL40C.glGetUniformLocation(this.stencil, "VanillaDepth"), 0);
      GlStateManager._glUseProgram(0);
      ChIiMGZwtV.mNHZljMNBP();
      this.emptyArray = GL40C.glGenVertexArrays();
      this.vertexArray = GL40C.glGenVertexArrays();
      this.depthSampler = GL40C.glGenSamplers();
      GL40C.glSamplerParameteri(this.depthSampler, 10241, 9728);
      GL40C.glSamplerParameteri(this.depthSampler, 10240, 9728);
      GL40C.glSamplerParameteri(this.depthSampler, 10242, 33071);
      GL40C.glSamplerParameteri(this.depthSampler, 10243, 33071);
      GL40C.glSamplerParameteri(this.depthSampler, 34892, 0);
   }

   public static @Nullable DhLods create(IrisRenderingPipeline var0, RenderTargets var1, CustomUniforms var2) {
      if (packDh && !var0.getDHTerrainShader().isEmpty()) {
         try {
            DhLods var3 = new DhLods(var0, var1, var2, (ProgramSource)var0.getDHTerrainShader().get(), (ProgramSource)var0.getDHWaterShader().orElse(null));
            SGVulkanite.LOGGER.info("Shader pack w/ Distant Horizons support, the LODs are drawn w/ its dh programs");
            return var3;
         } catch (RuntimeException var4) {
            SGVulkanite.LOGGER.warn("The dh programs of the shader pack do not work w/ the LODs, the LODs are hidden w/ it", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static @Nullable DhLods current() {
      return Iris.getPipelineManager().getPipelineNullable() instanceof VoxyHolders.DhPipeline var1 ? var1.sgvulkanite$dhLods() : null;
   }

   public static boolean packWantsDh(Path var0) {
      packDh = scan(var0);
      return packDh;
   }

   private static boolean scan(Path var0) {
      boolean var1 = false;

      try (Stream var2 = Files.walk(var0, 2)) {
         for (Path var4 : var2::iterator) {
            Path var5 = var4.getFileName();
            String var6 = var5 == null ? "" : var5.toString();
            if (var6.equals("voxy.json")) {
               return false;
            }

            if (var6.equals("dh_terrain.fsh") || var6.equals("dh_terrain.vsh")) {
               var1 = true;
            }
         }

         return var1;
      } catch (IOException | RuntimeException var10) {
         return false;
      }
   }

   public static float nearPlane() {
      return near;
   }

   public static float farPlane() {
      return far;
   }

   public static int renderDistance() {
      return renderBlocks;
   }

   public static void capture(@Nullable Matrix4fc var0, @Nullable Matrix4fc var1) {
      if (var0 != null && var1 != null) {
         near = Minecraft.m_91087_().f_91066_.m_193772_() <= 2 ? 8.0F : 16.0F;
         far = Math.max(48000.0F, SGVulkanite.fogEndBlocks() * 1.5F);
         MODEL_VIEW.set(var1);
         PROJ.set(var0);
         PROJ.m22(-(far + near) / (far - near));
         PROJ.m32(-2.0F * far * near / (far - near));
         PROJ.m23(-1.0F);
         PROJ.m33(0.0F);
         PROJ.mul(MODEL_VIEW, VIEW_PROJ);
         VIEW_PROJ.invert(VIEW_PROJ_INV);
         VANILLA_VIEW_PROJ.set(var0).mul(MODEL_VIEW);
         VANILLA_VIEW_PROJ.invert(VANILLA_VIEW_PROJ_INV);
         renderBlocks = Math.round(Math.min(SGVulkanite.fogEndBlocks(), 131072.0F));
         DhLods var2 = current();
         if (var2 != null) {
            var2.clear();
         }
      }
   }

   public static int depthTexture(boolean var0) {
      DhLods var1 = current();
      if (var1 != null && var1.opaqueDepth != 0) {
         return var0 ? var1.opaqueDepth : var1.translucentDepth;
      }

      if (emptyDepth == 0) {
         emptyDepth = depthTexture(1, 1);
         int var2 = GL40C.glGenFramebuffers();
         int var3 = GL40C.glGetInteger(36006);
         GlStateManager._glBindFramebuffer(36009, var2);
         GL40C.glFramebufferTexture2D(36009, 33306, 3553, emptyDepth, 0);
         GlStateManager._depthMask(true);
         GL40C.glClearBufferfi(34041, 0, 1.0F, 0);
         GlStateManager._glBindFramebuffer(36009, var3);
         GL40C.glDeleteFramebuffers(var2);
      }

      return emptyDepth;
   }

   public static int material(BlockState var0) {
      if (var0.m_60795_()) {
         return 14;
      } else if (var0.m_60819_().m_205070_(FluidTags.f_13131_)) {
         return 12;
      } else if (var0.m_60819_().m_205070_(FluidTags.f_13132_)) {
         return 6;
      } else if (var0.m_204336_(BlockTags.f_13035_)) {
         return 1;
      } else if (var0.m_60791_() > 0) {
         return 15;
      } else if (var0.m_60713_(Blocks.f_50440_) || var0.m_60713_(Blocks.f_50195_) || var0.m_60713_(Blocks.f_50599_)) {
         return 13;
      } else if (var0.m_204336_(BlockTags.f_144279_)
         || var0.m_60713_(Blocks.f_50125_)
         || var0.m_60713_(Blocks.f_50127_)
         || var0.m_60713_(Blocks.f_152499_)
         || var0.m_204336_(BlockTags.f_13047_)) {
         return 8;
      } else if (var0.m_204336_(BlockTags.f_13106_)
         || var0.m_204336_(BlockTags.f_13090_)
         || var0.m_204336_(BlockTags.f_13097_)
         || var0.m_204336_(BlockTags.f_13096_)) {
         return 3;
      } else if (var0.m_204336_(BlockTags.f_13029_) || var0.m_60713_(Blocks.f_50062_) || var0.m_60713_(Blocks.f_50394_)) {
         return 9;
      } else if (var0.m_204336_(BlockTags.f_198156_)) {
         return 10;
      } else {
         SoundType var1 = var0.m_60827_();
         if (var1 == SoundType.f_154677_ || var1 == SoundType.f_154678_ || var1 == SoundType.f_154679_ || var1 == SoundType.f_154680_) {
            return 7;
         } else if (var0.m_204336_(BlockTags.f_13062_)
            || var0.m_204336_(BlockTags.f_13077_)
            || var1 == SoundType.f_56720_
            || var1 == SoundType.f_56721_
            || var1 == SoundType.f_56718_) {
            return 11;
         } else if (var1 == SoundType.f_56743_ || var1 == SoundType.f_154663_ || var1 == SoundType.f_56725_) {
            return 4;
         } else if (var0.m_204336_(BlockTags.f_144274_) || var1 == SoundType.f_56739_ || var1 == SoundType.f_154672_ || var1 == SoundType.f_222469_) {
            return 5;
         } else if (var0.m_204336_(BlockTags.f_13061_) || var1 == SoundType.f_56742_) {
            return 2;
         } else {
            return var1 != SoundType.f_56736_ && var1 != SoundType.f_244244_ && var1 != SoundType.f_243772_ && var1 != SoundType.f_271497_ ? 0 : 3;
         }
      }
   }

   @Override
   public boolean voxyLayout() {
      return false;
   }

   @Override
   public boolean lateTranslucent() {
      return true;
   }

   @Override
   public void textures(int var1, int var2) {
      atlas = var1;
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
      return true;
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
      int var2 = Math.max(1, var1.f_83915_);
      int var3 = Math.max(1, var1.f_83916_);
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
      BlendModeOverride.restore();
      ChIiMGZwtV.mNHZljMNBP();
      ChIiMGZwtV.mpesJXHklI();
      GlStateManager._glBindFramebuffer(36009, this.savedFramebuffer);
      GlStateManager._viewport(this.savedViewport[0], this.savedViewport[1], this.savedViewport[2], this.savedViewport[3]);
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._depthMask(true);
      GlStateManager._enableDepthTest();
      GlStateManager._depthFunc(515);
      GlStateManager._enableBlend();
      GlStateManager._disableBlend();
      GlStateManager._blendFuncSeparate(1, 0, 1, 0);
      GlStateManager._blendFuncSeparate(770, 771, 1, 771);
   }

   @Override
   public void begin(int var1) {
      this.ensureSize();
      this.save();
      GlStateManager._glBindFramebuffer(36009, this.opaqueTarget.getId());
      GlStateManager._viewport(0, 0, this.width, this.height);
      GlStateManager._depthMask(true);
      GL40C.glStencilMask(255);
      GL40C.glClearBufferfi(34041, 0, 1.0F, 1);
      GlStateManager._glUseProgram(this.stencil);
      GL40C.glUniform1f(this.stencilEmpty, 1.0F);
      GL40C.glUniform2f(this.stencilScale, 1.0F, 1.0F);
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
      this.draw(this.opaque, this.opaqueTarget, false, var1, var2, var3);
   }

   @Override
   public boolean modelsOn() {
      return this.models != null;
   }

   @Override
   public void drawModels(int var1, int var2, Runnable var3) {
      if (this.models != null) {
         blocks = Minecraft.m_91087_().m_91097_().m_118506_(TextureAtlas.f_118259_).m_117963_();
         this.draw(this.models, this.opaqueTarget, false, var1, var2, var3);
      }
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
      this.draw(this.translucent != null ? this.translucent : this.opaque, this.translucentTarget, true, var1, var2, var3);
   }

   @Override
   public void finish(int var1, Matrix4fc var2) {
   }

   private void draw(DhLods.Pass var1, GlFramebuffer var2, boolean var3, int var4, int var5, Runnable var6) {
      this.save();
      GlStateManager._glBindFramebuffer(36009, var2.getId());
      GlStateManager._viewport(0, 0, this.width, this.height);
      Program var7 = var1.program();
      var7.use();
      Object2IntMap var8 = ((VoxyCustomUniformsAccessor)this.uniforms).sgvulkanite$locations().get(var7);
      if (var8 != null) {
         var8.forEach((var0, var1x) -> var0.push(var1x));
      }

      this.matrix(var1.modelView(), MODEL_VIEW);
      this.matrix(var1.modelViewInverse(), new Matrix4f(MODEL_VIEW).invert());
      this.matrix(var1.projection(), PROJ);
      this.matrix(var1.projectionInverse(), new Matrix4f(PROJ).invert());
      if (var1.normalMatrix() >= 0) {
         GL40C.glUniformMatrix3fv(var1.normalMatrix(), false, new Matrix4f(MODEL_VIEW).invert().transpose3x3(new Matrix3f()).get(this.matrix3));
      }

      if (var1.modelOffset() >= 0) {
         GL40C.glUniform3f(var1.modelOffset(), 0.0F, 0.0F, 0.0F);
      }

      if (var1.worldYOffset() >= 0) {
         ClientLevel var9 = Minecraft.m_91087_().f_91073_;
         GL40C.glUniform1f(var1.worldYOffset(), var9 == null ? 0.0F : var9.m_141937_());
      }

      if (var1.microOffset() >= 0) {
         GL40C.glUniform1f(var1.microOffset(), 0.01F);
      }

      if (var1.clipDistance() >= 0) {
         GL40C.glUniform1f(var1.clipDistance(), near);
      }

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
      int var14 = var1.drawBuffers().length;

      for (int var10 = 0; var10 < var14; var10++) {
         if (var3) {
            GL40C.glEnablei(3042, var10);
            VoxyLods.blendFuncSeparatei(var10, 770, 771, 1, 771);
         } else {
            GL40C.glDisablei(3042, var10);
         }
      }

      if (var1.blend() != null) {
         var1.blend().apply();
      }

      for (BufferBlendOverride var13 : var1.bufferBlends()) {
         var13.apply();
      }

      GlStateManager._glBindVertexArray(this.vertexArray);
      GL40C.glBindBuffer(34962, var4);
      byte var16 = 52;
      attribute(var1.position(), 3, 5126, false, var16, 0L);
      attribute(var1.color(), 4, 5121, true, var16, 12L);
      attribute(var1.uv0(), 2, 5126, false, var16, 16L);
      attribute(var1.light(), 2, 5123, false, var16, 24L);
      attribute(var1.normal(), 3, 5120, true, var16, 28L);
      attribute(var1.material(), 1, 5123, false, var16, 32L);
      attribute(var1.midTex(), 2, 5126, false, var16, 36L);
      GL40C.glBindBuffer(34963, var5);
      var6.run();
      GL40C.glBindBuffer(34962, 0);

      for (int var17 = 0; var17 < var14; var17++) {
         GL40C.glDisablei(3042, var17);
      }

      this.restore();
   }

   private static void attribute(int var0, int var1, int var2, boolean var3, int var4, long var5) {
      if (var0 >= 0) {
         GL40C.glEnableVertexAttribArray(var0);
         GL40C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
      }
   }

   private void matrix(int var1, Matrix4fc var2) {
      if (var1 >= 0) {
         GL40C.glUniformMatrix4fv(var1, false, var2.get(this.matrix));
      }
   }

   public void close() {
      this.opaque.program().destroy();
      if (this.models != null) {
         this.models.program().destroy();
      }

      if (this.translucent != null) {
         this.translucent.program().destroy();
      }

      GL40C.glDeleteProgram(this.stencil);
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

   private static String cutOut(String var0, String var1) {
      Matcher var2 = MAIN.matcher(var1);
      if (!var2.find()) {
         throw new IllegalStateException(var0 + ": no main in the fragment stage");
      } else {
         int var3 = var1.indexOf(123, var2.end());
         if (var3 < 0) {
            throw new IllegalStateException(var0 + ": no main in the fragment stage");
         } else {
            return var1.substring(0, var2.start())
               + "in vec2 sgvk_cutUv;\nuniform sampler2D sgvk_Blocks;\n"
               + var1.substring(var2.start(), var3 + 1)
               + " if (texture(sgvk_Blocks, sgvk_cutUv).a < 0.5) discard;"
               + var1.substring(var3 + 1);
         }
      }
   }

   private DhLods.Pass pass(String var1, ProgramSource var2, boolean var3) {
      return this.pass(var1, var2, var3, false);
   }

   private DhLods.@Nullable Pass modelPass(ProgramSource var1) {
      if (!CwjcJoXDeI.packModelsOn) {
         return null;
      }

      if (var1.getGeometrySource().isPresent()) {
         SGVulkanite.LOGGER.info("The dh_terrain program of the shader pack has a geometry stage, block models stay face tiles w/ it");
         return null;
      }

      try {
         return this.pass("dh_terrain models", var1, false, true);
      } catch (RuntimeException var3) {
         SGVulkanite.LOGGER.warn("Block models stay face tiles w/ this shader pack", var3);
         return null;
      }
   }

   private DhLods.Pass pass(String var1, ProgramSource var2, boolean var3, boolean var4) {
      if (!var2.getTessControlSource().isPresent() && !var2.getTessEvalSource().isPresent()) {
         Map var5 = TransformPatcher.patchDHTerrain(
            var1,
            (String)var2.getVertexSource().orElseThrow(),
            null,
            null,
            (String)var2.getGeometrySource().orElse(null),
            (String)var2.getFragmentSource().orElseThrow(),
            this.pipeline.getTextureMap()
         );
         String var6 = (String)var5.get(PatchShaderType.VERTEX);
         Matcher var7 = INIT_CALL.matcher(var6);
         Matcher var8 = MAIN.matcher(var6);
         if (var7.find() && var8.find() && var8.start() <= var7.start()) {
            String var9 = var4
               ? "in vec3 sgvk_Position;\nin vec4 sgvk_Color;\nin vec2 sgvk_UV0;\nin vec2 sgvk_Light;\nin vec3 sgvk_Normal;\nin float sgvk_Material;\nin vec2 sgvk_MidTex;\nuniform sampler2D sgvk_Blocks;\nout vec2 sgvk_cutUv;\nvoid sgvk_dhVertex() {\n    _vert_position = sgvk_Position;\n    vec4 average = textureLod(sgvk_Blocks, sgvk_MidTex, 4.0);\n    _vert_color = vec4(average.rgb * sgvk_Color.rgb, 1.0);\n    _vert_normal = sgvk_Normal;\n    _vert_tex_light_coord = (sgvk_Light + 8.0) / 256.0;\n    dhMaterialId = int(sgvk_Material + 0.5);\n    sgvk_cutUv = sgvk_UV0;\n}\n"
               : "in vec3 sgvk_Position;\nin vec4 sgvk_Color;\nin vec2 sgvk_UV0;\nin vec2 sgvk_Light;\nin vec3 sgvk_Normal;\nin float sgvk_Material;\nuniform sampler2D sgvk_Atlas;\nvoid sgvk_dhVertex() {\n    _vert_position = sgvk_Position;\n    vec4 average = textureLod(sgvk_Atlas, sgvk_UV0, 4.0);\n    _vert_color = vec4(average.rgb * sgvk_Color.rgb, SGVK_ALPHA);\n    _vert_normal = sgvk_Normal;\n    _vert_tex_light_coord = (sgvk_Light + 8.0) / 256.0;\n    dhMaterialId = int(sgvk_Material + 0.5);\n}\n"
                  .replace("SGVK_ALPHA", var3 ? "average.a" : "1.0");
            var6 = var6.substring(0, var8.start()) + var9 + var6.substring(var8.start(), var7.end()) + " sgvk_dhVertex();" + var6.substring(var7.end());
            String var10 = (String)var5.get(PatchShaderType.FRAGMENT);
            if (var4) {
               var10 = cutOut(var1, var10);
            }

            ProgramBuilder var11 = ProgramBuilder.begin(
               var1, var6, (String)var5.get(PatchShaderType.GEOMETRY), var10, IrisSamplers.WORLD_RESERVED_TEXTURE_UNITS
            );
            CommonUniforms.addDynamicUniforms(var11, FogMode.PER_VERTEX);
            this.uniforms.assignTo(var11);
            BuiltinReplacementUniforms.addBuiltinReplacementUniforms(var11);
            this.pipeline
               .addGbufferOrShadowSamplers(
                  var11, var11, var3 ? this.pipeline::getFlippedAfterTranslucent : this.pipeline::getFlippedAfterPrepare, false, false, true, false
               );
            if (var4) {
               var11.addDynamicSampler(TextureType.TEXTURE_2D, () -> blocks, VoxyLods.mippedNearest(), new String[]{"sgvk_Blocks"});
            } else {
               var11.addDynamicSampler(TextureType.TEXTURE_2D, () -> atlas, VoxyLods.mippedNearest(), new String[]{"sgvk_Atlas"});
            }

            Program var12 = var11.build();
            this.uniforms.mapholderToPass(var11, var12);
            int var13 = var12.getProgramId();
            ArrayList var14 = new ArrayList();
            int[] var15 = var2.getDirectives().getDrawBuffers();
            var2.getDirectives().getBufferBlendOverrides().forEach(var2x -> {
               int var3x = Ints.indexOf(var15, var2x.index());
               if (var3x > -1) {
                  var14.add(new BufferBlendOverride(var3x, var2x.blendMode()));
               }
            });
            return new DhLods.Pass(
               var12,
               var15,
               (BlendModeOverride)var2.getDirectives().getBlendModeOverride().orElse(null),
               var14.toArray(BufferBlendOverride[]::new),
               GL40C.glGetUniformLocation(var13, "iris_ModelViewMatrix"),
               GL40C.glGetUniformLocation(var13, "iris_ModelViewMatrixInverse"),
               GL40C.glGetUniformLocation(var13, "iris_ProjectionMatrix"),
               GL40C.glGetUniformLocation(var13, "iris_ProjectionMatrixInverse"),
               GL40C.glGetUniformLocation(var13, "iris_NormalMatrix"),
               GL40C.glGetUniformLocation(var13, "modelOffset"),
               GL40C.glGetUniformLocation(var13, "worldYOffset"),
               GL40C.glGetUniformLocation(var13, "mircoOffset"),
               GL40C.glGetUniformLocation(var13, "clipDistance"),
               GL40C.glGetAttribLocation(var13, "sgvk_Position"),
               GL40C.glGetAttribLocation(var13, "sgvk_Color"),
               GL40C.glGetAttribLocation(var13, "sgvk_UV0"),
               GL40C.glGetAttribLocation(var13, "sgvk_Light"),
               GL40C.glGetAttribLocation(var13, "sgvk_Normal"),
               GL40C.glGetAttribLocation(var13, "sgvk_Material"),
               GL40C.glGetAttribLocation(var13, "sgvk_MidTex")
            );
         } else {
            throw new IllegalStateException(var1 + ": no dh vertex init found after irises patch");
         }
      } else {
         throw new IllegalStateException(var1 + " uses tessellation, not supported");
      }
   }

   private record Pass(
      Program program,
      int[] drawBuffers,
      @Nullable BlendModeOverride blend,
      BufferBlendOverride[] bufferBlends,
      int modelView,
      int modelViewInverse,
      int projection,
      int projectionInverse,
      int normalMatrix,
      int modelOffset,
      int worldYOffset,
      int microOffset,
      int clipDistance,
      int position,
      int color,
      int uv0,
      int light,
      int normal,
      int material,
      int midTex
   ) {
   }
}
