package mobius.sgvulkanite.compat;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import dev.vitrail.render.BlockStateIds;
import dev.vitrail.render.EntityDraw;
import dev.vitrail.render.GeometryHold;
import dev.vitrail.render.LevelPass;
import dev.vitrail.render.PackChain;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.List;
import java.util.function.Consumer;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.p8d138c6b.CIBaVYmZcO;
import mobius.sgvulkanite.p8d138c6b.CVaWVUWQYb;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.pipeline.IrisPipelines;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class ShaderPacks {
   private static final boolean IRIS = CompatMixins.on("iris", "iris");
   private static final boolean VITRAIL = CompatMixins.on("vitrail", "vitrail");
   private static boolean saidBroken;
   private static final boolean IRIS_LOADED = Loader.IT.isModLoaded("iris");
   private static final boolean VITRAIL_LOADED = Loader.IT.isModLoaded("vitrail");
   public static @Nullable Consumer<RenderPass> vitrailDraws;

   private ShaderPacks() {
   }

   public static boolean voxyRouteOn() {
      return !CompatMixins.failed("irisvoxy");
   }

   public static boolean voxy12RouteOn() {
      return CompatMixins.failed("irisvoxy") && !CompatMixins.failed("irisvoxy12");
   }

   public static boolean voxyLodsActive() {
      return IRIS && (voxyRouteOn() ? ShaderPacks.Iris.voxy() != null : voxy12RouteOn() && ShaderPacks.Iris.voxy12() != null);
   }

   public static void captureVoxy(@Nullable Matrix4fc var0, @Nullable Matrix4fc var1) {
      if (var0 != null && var1 != null) {
         if (voxyRouteOn()) {
            VoxyLods.capture(var0, var1);
         } else {
            VoxyView.capture(var0, var1);
         }
      }
   }

   public static boolean inUse() {
      return IRIS && ShaderPacks.Iris.inUse() || VITRAIL && ShaderPacks.Vitrail.inUse();
   }

   public static boolean broken() {
      boolean var0 = IRIS_LOADED && CompatMixins.failed("iris") && packOn(true) || VITRAIL_LOADED && CompatMixins.failed("vitrail") && packOn(false);
      if (var0 && !saidBroken && Minecraft.getInstance().player != null) {
         saidBroken = true;
         Minecraft.getInstance()
            .player
            .sendSystemMessage(Component.literal("SGVulkanite: This shader mod version is not supported yet. LODs are hidden while a shader pack is on."));
      }

      return var0;
   }

   private static boolean packOn(boolean var0) {
      try {
         return var0 ? ShaderPacks.Iris.inUse() : ShaderPacks.Vitrail.inUse();
      } catch (LinkageError | RuntimeException var2) {
         return false;
      }
   }

   public static boolean drawVitrail(boolean var0, GpuBuffer var1, GpuBuffer var2, GpuTextureView var3, Matrix4fc var4, Consumer<RenderPass> var5) {
      return VITRAIL && ShaderPacks.Vitrail.draw(var0 ? ShaderPacks.Vitrail.WATER : RenderPipelines.SOLID_BLOCK, var0, var1, var2, var3, false, var4, var5);
   }

   public static void closeHeldPass() {
      if (VITRAIL) {
         ShaderPacks.Vitrail.closePass();
      }
   }

   public static void closeVitrailPasses() {
      if (VITRAIL) {
         ShaderPacks.Vitrail.closeAll();
      }
   }

   public static boolean vitrailPack() {
      return VITRAIL && ShaderPacks.Vitrail.inUse();
   }

   public static boolean isVitrailLod(RenderPipeline var0) {
      return VITRAIL && (var0 == ShaderPacks.Vitrail.WATER || VitrailVoxy.isLodPipeline(var0));
   }

   public static @Nullable VoxyPatch vitrailVoxy() {
      return VITRAIL ? VitrailVoxy.current() : null;
   }

   public static boolean drawVitrailVoxy(boolean var0, GpuBuffer var1, GpuBuffer var2, GpuTextureView var3, Matrix4fc var4, Consumer<RenderPass> var5) {
      if (!VITRAIL) {
         return false;
      }

      GpuTextureView var6 = VitrailVoxy.lodDepth();
      return var6 == null
         ? false
         : ShaderPacks.Vitrail.draw(var0 ? VitrailVoxy.TRANSLUCENT_PIPELINE : VitrailVoxy.OPAQUE_PIPELINE, false, var1, var2, var3, true, var4, var5);
   }

   public static RenderPipeline vitrailWater() {
      return ShaderPacks.Vitrail.WATER;
   }

   public static void register() {
      if (IRIS) {
         ShaderPacks.Iris.register();
      }
   }

   public static @Nullable CVaWVUWQYb voxyLods() {
      return IRIS ? ShaderPacks.Iris.voxy() : null;
   }

   public static @Nullable CIBaVYmZcO neutralVoxyLods() {
      return IRIS && voxy12RouteOn() ? ShaderPacks.Iris.voxy12() : null;
   }

   public static RenderPipeline terrain() {
      return ShaderPacks.Iris.SOLID;
   }

   public static RenderPipeline water() {
      return ShaderPacks.Iris.WATER;
   }

   public static @Nullable Object blockIdSource() {
      return IRIS ? ShaderPacks.Iris.ids() : (VITRAIL ? ShaderPacks.Vitrail.idGeneration() : null);
   }

   public static void blockIds(CNFwdzIlkO var0, int var1, int var2, int[] var3) {
      for (int var4 = var1; var4 < var2; var4++) {
         BlockState var5 = var0.stateOf(var4);
         int var6 = var5 == null ? -1 : (IRIS ? ShaderPacks.Iris.id(var5) : (VITRAIL ? ShaderPacks.Vitrail.id(var5) : -1));
         int var7 = var5 == null ? 0 : var5.getLightEmission();
         boolean var8 = var5 != null && !var5.getFluidState().isEmpty();
         var3[var4] = var6 & 65535 | var7 << 16 | (var8 ? 1048576 : 0);
      }
   }

   private static final class Iris {
      static final RenderPipeline SOLID = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("sgvulkanite", "pipeline/pack_terrain"))
         .withVertexShader("core/block")
         .withFragmentShader("core/block")
         .withBindGroupLayout(BindGroupLayouts.GLOBALS)
         .withBindGroupLayout(BindGroupLayouts.FOG)
         .withBindGroupLayout(BindGroupLayouts.SAMPLER0_SAMPLER2)
         .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
         .withBindGroupLayout(BindGroupLayouts.PROJECTION)
         .withVertexBinding(0, IrisVertexFormats.TERRAIN)
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withDepthStencilState(DepthStencilState.DEFAULT)
         .withCull(false)
         .withColorTargetState(ColorTargetState.DEFAULT)
         .build();
      static final RenderPipeline WATER = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("sgvulkanite", "pipeline/pack_water"))
         .withVertexShader("core/block")
         .withFragmentShader("core/block")
         .withBindGroupLayout(BindGroupLayouts.GLOBALS)
         .withBindGroupLayout(BindGroupLayouts.FOG)
         .withBindGroupLayout(BindGroupLayouts.SAMPLER0_SAMPLER2)
         .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
         .withBindGroupLayout(BindGroupLayouts.PROJECTION)
         .withVertexBinding(0, IrisVertexFormats.TERRAIN)
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withDepthStencilState(DepthStencilState.DEFAULT)
         .withCull(false)
         .build();

      static boolean inUse() {
         return IrisApi.getInstance().isShaderPackInUse();
      }

      static @Nullable CVaWVUWQYb voxy() {
         return ShaderPacks.voxyRouteOn() ? VoxyLods.current() : null;
      }

      static @Nullable CIBaVYmZcO voxy12() {
         return net.irisshaders.iris.Iris.getPipelineManager().getPipelineNullable() instanceof VoxyHolders.Pipeline12 var1
            ? var1.sgvulkanite$voxyLods12()
            : null;
      }

      static void register() {
         IrisPipelines.assignPipeline(SOLID, ShaderKey.TERRAIN_SOLID);
         IrisPipelines.assignPipeline(WATER, ShaderKey.TERRAIN_TRANSLUCENT);
      }

      static @Nullable Object ids() {
         return WorldRenderingSettings.INSTANCE.getBlockStateIds();
      }

      static int id(BlockState var0) {
         Object2IntMap var1 = WorldRenderingSettings.INSTANCE.getBlockStateIds();
         return var1 == null ? -1 : var1.getOrDefault(var0, -1);
      }
   }

   private static final class Vitrail {
      static final RenderPipeline WATER = RenderPipeline.builder(new Snippet[]{RenderPipelines.BLOCK_SNIPPET})
         .withLocation(Identifier.fromNamespaceAndPath("sgvulkanite", "pipeline/pack_water_vitrail"))
         .withShaderDefine("ALPHA_CUTOUT", 0.1F)
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withDepthStencilState(DepthStencilState.DEFAULT)
         .build();

      static boolean inUse() {
         return PackChain.drawingPack();
      }

      static Object idGeneration() {
         return BlockStateIds.generation();
      }

      static int id(BlockState var0) {
         return BlockStateIds.id(var0);
      }

      static boolean draw(
         RenderPipeline var0, boolean var1, GpuBuffer var2, GpuBuffer var3, GpuTextureView var4, boolean var5, Matrix4fc var6, Consumer<RenderPass> var7
      ) {
         Minecraft var8 = Minecraft.getInstance();
         GpuBufferSlice var9 = RenderSystem.getDynamicUniforms()
            .writeTransform(new Matrix4f(var6), new Vector4f(1.0F, 1.0F, 1.0F, 1.0F), new Vector3f(), new Matrix4f());
         PreparedRenderType var10 = new PreparedRenderType(
            "sgvulkanite lods",
            var0,
            null,
            var9,
            new ScissorState(),
            List.of(
               new Texture("Sampler0", var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, var5)),
               new Texture("Sampler2", var8.gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR))
            )
         );
         ExecuteInfo var11 = new ExecuteInfo(var2, var3, IndexType.INT, 0, 0, 6, PrimitiveTopology.TRIANGLES);
         ShaderPacks.vitrailDraws = var7;
         if (var1) {
            EntityDraw.translucentFeatures(true);
         } else {
            EntityDraw.opaqueFeatures(true);
         }

         try {
            return EntityDraw.draw(var10, var11);
         } finally {
            ShaderPacks.vitrailDraws = null;
            if (var1) {
               EntityDraw.translucentFeatures(false);
            } else {
               EntityDraw.opaqueFeatures(false);
            }

            closePass();
         }
      }

      static void closePass() {
         GeometryHold.flushIdle(() -> "SGVulkanite lods");
      }

      static void closeAll() {
         GeometryHold.flush(() -> "SGVulkanite lods");
         LevelPass.suspendCurrent();
      }
   }
}
