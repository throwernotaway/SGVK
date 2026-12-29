package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.pipeline.PipelineCache;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.Pending;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public final class CAcFbatBWt {
   static final BindGroupLayout LOD_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("Quads", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("ModelData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeGrid", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileHash", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("LightRuns", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileMasks", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("VanillaFade", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("FaceAtlas", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("TintMask", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("Sampler2", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   private static final Snippet fxWRRBEKEp = RenderPipeline.builder(new Snippet[0])
      .withBindGroupLayout(BindGroupLayouts.GLOBALS)
      .withBindGroupLayout(BindGroupLayouts.FOG)
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(LOD_LAYOUT)
      .withVertexShader(id("core/lod"))
      .withFragmentShader(id("core/lod"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .buildSnippet();
   static final RenderPipeline OPAQUE = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_opaque"))
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline OPAQUE_SOLID = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_opaque_solid"))
      .withShaderDefine("NO_DISCARD")
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout WATER_LAYOUT = BindGroupLayout.builder().withUniform("WaterRefs", UniformType.UNIFORM_BUFFER).build();
   static final RenderPipeline TRANSLUCENT_TILES = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_translucent_tiles"))
      .withShaderDefine("TRANSLUCENT")
      .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
      .build();
   static final RenderPipeline TRANSLUCENT = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_translucent"))
      .withBindGroupLayout(WATER_LAYOUT)
      .withShaderDefine("WATER_REFS")
      .withShaderDefine("TRANSLUCENT")
      .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
      .build();
   private static final boolean EXACT_DEPTH = !"false".equals(System.getProperty("sgvulkanite.exactdepth"));
   static final RenderPipeline OPAQUE_EXACT = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_opaque_exact"))
      .withShaderDefine("EXACT_DEPTH")
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline OPAQUE_SOLID_EXACT = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_opaque_solid_exact"))
      .withShaderDefine("NO_DISCARD")
      .withShaderDefine("EXACT_DEPTH")
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline TRANSLUCENT_TILES_EXACT = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_translucent_tiles_exact"))
      .withShaderDefine("TRANSLUCENT")
      .withShaderDefine("EXACT_DEPTH")
      .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
      .build();
   static final RenderPipeline TRANSLUCENT_EXACT = RenderPipeline.builder(new Snippet[]{fxWRRBEKEp})
      .withLocation(id("pipeline/lod_translucent_exact"))
      .withBindGroupLayout(WATER_LAYOUT)
      .withShaderDefine("WATER_REFS")
      .withShaderDefine("TRANSLUCENT")
      .withShaderDefine("EXACT_DEPTH")
      .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
      .build();
   static final BindGroupLayout ID_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("LodIds", UniformType.UNIFORM_BUFFER)
      .withUniform("Quads", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("ModelData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileMasks", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("VanillaFade", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("FaceAtlas", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   static final RenderPipeline ID = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_id"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(ID_LAYOUT)
      .withVertexShader(id("core/lod_id"))
      .withFragmentShader(id("core/lod_id"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RG32_UINT, 15))
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .build();
   static final RenderPipeline ID_EXACT = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_id_exact"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(ID_LAYOUT)
      .withVertexShader(id("core/lod_id"))
      .withFragmentShader(id("core/lod_id"))
      .withShaderDefine("EXACT_DEPTH")
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RG32_UINT, 15))
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .build();
   static final BindGroupLayout SHADE_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("LodIds", UniformType.UNIFORM_BUFFER)
      .withUniform("Quads", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("ModelData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeGrid", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileHash", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("LightRuns", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("VanillaFade", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("FaceAtlas", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("TintMask", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("Sampler2", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("LodId", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("MainDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   static final RenderPipeline SHADE = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_shade"))
      .withBindGroupLayout(BindGroupLayouts.FOG)
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(SHADE_LAYOUT)
      .withVertexShader(id("core/lod_shade"))
      .withFragmentShader(id("core/lod_shade"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout ARENA_DEPTH_LAYOUT = BindGroupLayout.builder().withUniform("LodId", UniformType.COMBINED_IMAGE_SAMPLER).build();
   static final RenderPipeline ARENA_DEPTH = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_arena_depth"))
      .withBindGroupLayout(ARENA_DEPTH_LAYOUT)
      .withVertexShader(id("core/lod_arena_depth"))
      .withFragmentShader(id("core/lod_arena_depth"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), ColorTargetState.DEFAULT.format(), 0))
      .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
      .build();
   static final RenderPipeline SHADE_ARENA = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_shade_arena"))
      .withBindGroupLayout(BindGroupLayouts.FOG)
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(SHADE_LAYOUT)
      .withVertexShader(id("core/lod_shade"))
      .withFragmentShader(id("core/lod_shade"))
      .withShaderDefine("ARENA_DEPTH")
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout MODEL_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("Quads", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("ModelData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("ModelQuads", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeData", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("BiomeGrid", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileHash", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("LightRuns", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("TileMasks", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("VanillaFade", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("Sampler0", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("Sampler2", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   private static final Snippet fTzJCdQDca = RenderPipeline.builder(new Snippet[0])
      .withBindGroupLayout(BindGroupLayouts.GLOBALS)
      .withBindGroupLayout(BindGroupLayouts.FOG)
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(BindGroupLayouts.LIGHTING)
      .withBindGroupLayout(MODEL_LAYOUT)
      .withVertexShader(id("core/lod_model"))
      .withFragmentShader(id("core/lod_model"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .buildSnippet();
   static final RenderPipeline MODEL = RenderPipeline.builder(new Snippet[]{fTzJCdQDca})
      .withLocation(id("pipeline/lod_model"))
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline MODEL_EXACT = RenderPipeline.builder(new Snippet[]{fTzJCdQDca})
      .withLocation(id("pipeline/lod_model_exact"))
      .withShaderDefine("EXACT_DEPTH")
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout BEAM_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("Beams", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("VanillaFade", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   private static final Snippet fcEWlXYzfJ = RenderPipeline.builder(new Snippet[0])
      .withBindGroupLayout(BindGroupLayouts.GLOBALS)
      .withBindGroupLayout(BindGroupLayouts.FOG)
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(BEAM_LAYOUT)
      .withVertexShader(id("core/lod_beam"))
      .withFragmentShader(id("core/lod_beam"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .buildSnippet();
   static final RenderPipeline BEAM = RenderPipeline.builder(new Snippet[]{fcEWlXYzfJ})
      .withLocation(id("pipeline/lod_beam"))
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline BEAM_EXACT = RenderPipeline.builder(new Snippet[]{fcEWlXYzfJ})
      .withLocation(id("pipeline/lod_beam_exact"))
      .withShaderDefine("EXACT_DEPTH")
      .withDepthStencilState(DepthStencilState.DEFAULT)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout DARK_LAYOUT = BindGroupLayout.builder().withUniform("LodFrame", UniformType.UNIFORM_BUFFER).build();
   static final RenderPipeline DARK = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_dark"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(DARK_LAYOUT)
      .withVertexShader(id("core/lod_dark"))
      .withFragmentShader(id("core/lod_dark"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout AO_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("MainDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("LodColor", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   static final RenderPipeline AO = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_ao"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(AO_LAYOUT)
      .withVertexShader(id("core/lod_ao"))
      .withFragmentShader(id("core/lod_ao"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout EDGE_LAYOUT = BindGroupLayout.builder()
      .withUniform("MainDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SeamDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("LodColor", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   static final RenderPipeline EDGE = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_edge"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(EDGE_LAYOUT)
      .withVertexShader(id("core/lod_edge"))
      .withFragmentShader(id("core/lod_edge"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final BindGroupLayout HALF_DEPTH_LAYOUT = BindGroupLayout.builder().withUniform("VanillaDepth", UniformType.COMBINED_IMAGE_SAMPLER).build();
   static final RenderPipeline HALF_DEPTH = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_half_depth"))
      .withBindGroupLayout(HALF_DEPTH_LAYOUT)
      .withVertexShader(id("core/lod_half_depth"))
      .withFragmentShader(id("core/lod_half_depth"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.R8_UNORM, 0))
      .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
      .build();
   static final BindGroupLayout HALF_COMPOSITE_LAYOUT = BindGroupLayout.builder()
      .withUniform("LodSmall", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("SmallDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("LodId", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("MainDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .build();
   static final RenderPipeline HALF_COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_half_composite"))
      .withBindGroupLayout(HALF_COMPOSITE_LAYOUT)
      .withVertexShader(id("core/lod_half_composite"))
      .withFragmentShader(id("core/lod_half_composite"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   static final RenderPipeline HALF_COMPOSITE_PLAIN = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_half_composite_plain"))
      .withBindGroupLayout(HALF_COMPOSITE_LAYOUT)
      .withVertexShader(id("core/lod_half_composite"))
      .withFragmentShader(id("core/lod_half_composite"))
      .withShaderDefine("PLAIN")
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   private static final ArrayDeque<RenderPipeline> fXdtezztZf = new ArrayDeque<>();
   private static final List<CAcFbatBWt.NgZNHLKQhw> fZXJLqAglA = new ArrayList<>();
   private static @Nullable Object warmCache;
   private static long fEZfoAdBnm;
   private static long fDzWcoYFRm;
   private static int compiled;
   private static boolean fNQsbkgFyu;
   private static final Field CURRENT = mtylyLMbht(RenderSystem.class, "currentPipelineCache");
   private static final Field frxaDQRmha = mtylyLMbht(PipelineCache.class, "shaderSource");

   static boolean exactDepth() {
      return EXACT_DEPTH && CvRHpTQXHG.depthScale > 1.0F;
   }

   static RenderPipeline opaque() {
      return exactDepth() ? OPAQUE_EXACT : OPAQUE;
   }

   static RenderPipeline opaqueSolid() {
      return exactDepth() ? OPAQUE_SOLID_EXACT : OPAQUE_SOLID;
   }

   static RenderPipeline translucent() {
      return exactDepth() ? TRANSLUCENT_EXACT : TRANSLUCENT;
   }

   static RenderPipeline translucentTiles() {
      return exactDepth() ? TRANSLUCENT_TILES_EXACT : TRANSLUCENT_TILES;
   }

   static RenderPipeline id() {
      return exactDepth() ? ID_EXACT : ID;
   }

   static RenderPipeline model() {
      return exactDepth() ? MODEL_EXACT : MODEL;
   }

   static RenderPipeline beam() {
      return exactDepth() ? BEAM_EXACT : BEAM;
   }

   private CAcFbatBWt() {
   }

   private static List<RenderPipeline> all() {
      ArrayList var0 = new ArrayList<>(
         List.of(OPAQUE, OPAQUE_SOLID, TRANSLUCENT, TRANSLUCENT_TILES, ID, SHADE, ARENA_DEPTH, SHADE_ARENA, AO, EDGE, HALF_DEPTH, HALF_COMPOSITE, MODEL, BEAM)
      );
      if (EXACT_DEPTH && !RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()) {
         var0.addAll(List.of(OPAQUE_EXACT, OPAQUE_SOLID_EXACT, TRANSLUCENT_EXACT, TRANSLUCENT_TILES_EXACT, ID_EXACT, MODEL_EXACT, BEAM_EXACT));
      }

      return var0;
   }

   static void precompile() {
      if (!warmUp()) {
         fXdtezztZf.clear();
         fXdtezztZf.addAll(all());
         fDzWcoYFRm = 0L;
         compiled = 0;
      }
   }

   public static boolean warmUp() {
      if (fNQsbkgFyu) {
         return false;
      }

      try {
         PipelineCache var0 = currentCache();
         if (var0 == null) {
            return false;
         }

         if (var0 == warmCache) {
            return true;
         }

         ShaderSource var1 = (ShaderSource)frxaDQRmha.get(var0);
         fZXJLqAglA.clear();
         fXdtezztZf.clear();
         warmCache = var0;
         fEZfoAdBnm = System.nanoTime();
         compiled = 0;
         GpuDevice var2 = RenderSystem.getDevice();

         for (RenderPipeline var4 : all()) {
            fZXJLqAglA.add(new CAcFbatBWt.NgZNHLKQhw(var4, var2.compilePipeline(var4, var1, Util.backgroundExecutor())));
         }

         return true;
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var5) {
         fNQsbkgFyu = true;
         SGVulkanite.LOGGER.warn("SGVulkanite: LOD pipelines cannot be compiled in the background, compiling one per frame instead", var5);
         return false;
      }
   }

   private static Field mtylyLMbht(Class<?> var0, String var1) {
      try {
         Field var2 = var0.getDeclaredField(var1);
         var2.setAccessible(true);
         return var2;
      } catch (ReflectiveOperationException | RuntimeException var3) {
         fNQsbkgFyu = true;
         return null;
      }
   }

   private static @Nullable PipelineCache currentCache() throws ReflectiveOperationException {
      return CURRENT != null && frxaDQRmha != null ? (PipelineCache)CURRENT.get(null) : null;
   }

   public static void precompileStep() {
      if (fZXJLqAglA.isEmpty()) {
         RenderPipeline var9 = fXdtezztZf.poll();
         if (var9 != null) {
            long var10 = System.nanoTime();

            try {
               RenderSystem.getCompiledPipeline(var9);
               compiled++;
            } catch (RuntimeException var8) {
               SGVulkanite.LOGGER.warn("SGVK D0328 {}", var9.getLocation(), var8);
            }

            fDzWcoYFRm = fDzWcoYFRm + (System.nanoTime() - var10);
            if (fXdtezztZf.isEmpty()) {
               SGVulkanite.LOGGER.info("SGVK D0330 {} {}", compiled, fDzWcoYFRm / 1000000L);
            }
         }
      } else {
         PipelineCache var0;
         try {
            var0 = currentCache();
         } catch (ReflectiveOperationException var7) {
            var0 = null;
         }

         if (var0 != warmCache) {
            fZXJLqAglA.clear();
            warmCache = null;
         } else {
            long var1 = System.nanoTime() + 2000000L;
            Iterator var3 = fZXJLqAglA.iterator();

            while (var3.hasNext() && System.nanoTime() < var1) {
               CAcFbatBWt.NgZNHLKQhw var4 = (CAcFbatBWt.NgZNHLKQhw)var3.next();
               if (var4.future.isDone()) {
                  var3.remove();

                  try {
                     CompiledRenderPipeline var5 = var4.future.join().finishCompile();
                     if (var5 != null) {
                        var0.insert(var4.pipeline, var5);
                        compiled++;
                     }
                  } catch (RuntimeException var6) {
                     SGVulkanite.LOGGER.warn("SGVK D0328 {}", var4.pipeline.getLocation(), var6);
                  }
               }
            }

            if (fZXJLqAglA.isEmpty()) {
               SGVulkanite.LOGGER.info("SGVK D0329 {} {}", compiled, (System.nanoTime() - fEZfoAdBnm) / 1000000L);
            }
         }
      }
   }

   private static Identifier id(String var0) {
      return Identifier.fromNamespaceAndPath("sgvulkanite", var0);
   }

   private record NgZNHLKQhw(RenderPipeline pipeline, CompletableFuture<Pending> future) {
   }
}
