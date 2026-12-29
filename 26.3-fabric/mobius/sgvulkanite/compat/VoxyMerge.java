package mobius.sgvulkanite.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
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
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class VoxyMerge implements AutoCloseable {
   private static final BindGroupLayout LAYOUT = BindGroupLayout.builder()
      .withUniform("LodDepth", UniformType.COMBINED_IMAGE_SAMPLER)
      .withUniform("VoxyDepth", UniformType.UNIFORM_BUFFER)
      .build();
   private static final RenderPipeline MERGE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Identifier.fromNamespaceAndPath("sgvulkanite", "pipeline/voxy_merge_iris"))
      .withBindGroupLayout(LAYOUT)
      .withVertexShader(Identifier.fromNamespaceAndPath("sgvulkanite", "core/voxy_merge"))
      .withFragmentShader(Identifier.fromNamespaceAndPath("sgvulkanite", "core/voxy_merge"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, 0))
      .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN, true))
      .build();
   private @Nullable GpuBuffer uniforms;

   public void merge(GpuTextureView var1, Matrix4fc var2) {
      RenderTarget var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      GpuDevice var4 = RenderSystem.getDevice();
      if (this.uniforms == null) {
         this.uniforms = var4.createBuffer(() -> "SGVulkanite voxy merge", 136, 80L);
      }

      ByteBuffer var5 = MemoryUtil.memAlloc(80);

      try {
         MemoryUtil.memSet(var5, 0);
         var2.get(0, var5);
         var4.createCommandEncoder().writeToBuffer(this.uniforms.slice(0L, 80L), var5);
      } finally {
         MemoryUtil.memFree(var5);
      }

      RenderPass var6 = var4.createCommandEncoder()
         .createRenderPass(
            RenderPassDescriptor.builder(() -> "SGVulkanite voxy merge")
               .withColorAttachment(var3.getColorTextureView())
               .withRenderArea(new RenderArea(0, 0, var3.width, var3.height))
               .withDepthAttachment(var3.getDepthTextureView(), OptionalDouble.empty())
               .build()
         );

      try {
         var6.setPipeline(RenderSystem.getCompiledPipeline(MERGE));
         var6.setUniform("LodDepth", var1, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var6.setUniform("VoxyDepth", this.uniforms.slice(0L, 80L));
         var6.draw(3, 1, 0, 0);
      } catch (Throwable var14) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var12) {
               var14.addSuppressed(var12);
            }
         }

         throw var14;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   @Override
   public void close() {
      if (this.uniforms != null) {
         this.uniforms.close();
         this.uniforms = null;
      }
   }
}
