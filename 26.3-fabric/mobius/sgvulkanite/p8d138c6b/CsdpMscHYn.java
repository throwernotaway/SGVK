package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import com.mojang.renderpearl.api.commands.RenderPass.RenderArea;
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
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class CsdpMscHYn implements AutoCloseable {
   private static final BindGroupLayout fkxZMNpLwm = BindGroupLayout.builder().withUniform("VanillaDepth", UniformType.COMBINED_IMAGE_SAMPLER).build();
   private static final BindGroupLayout fRFIjdtduC = BindGroupLayout.builder()
      .withUniform("LodFrame", UniformType.UNIFORM_BUFFER)
      .withUniform("Boxes", UniformType.TEXEL_BUFFER, GpuFormat.RGBA32_UINT)
      .build();
   private static final ColorTargetState fDSEaGqcip = new ColorTargetState(Optional.empty(), GpuFormat.R8_UNORM, 0);
   private static final RenderPipeline VANILLA = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_seam_vanilla"))
      .withBindGroupLayout(fkxZMNpLwm)
      .withVertexShader(id("core/lod_seam"))
      .withFragmentShader(id("core/lod_seam"))
      .withShaderDefine("VANILLA")
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(fDSEaGqcip)
      .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
      .build();
   private static final RenderPipeline fpZxwUamJv = RenderPipeline.builder(new Snippet[0])
      .withLocation(id("pipeline/lod_seam_boxes"))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(fRFIjdtduC)
      .withVertexShader(id("core/lod_seam"))
      .withFragmentShader(id("core/lod_seam"))
      .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
      .withCull(false)
      .withColorTargetState(fDSEaGqcip)
      .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN, true))
      .build();
   public static volatile boolean useBoxes = true;
   private @Nullable GpuTexture depth;
   private @Nullable GpuTextureView depthView;
   private @Nullable GpuTexture color;
   private @Nullable GpuTextureView colorView;
   private @Nullable GpuBuffer boxes;
   private int fxkoZUeYQh;
   private long fOgcudLxVX;

   @Nullable GpuTextureView run(CommandEncoder var1, RenderTarget var2, GpuBuffer var3) {
      GpuTextureView var4 = var2.getDepthTextureView();
      if (var4 == null) {
         return null;
      }

      if (this.depth == null || this.depth.getWidth(0) != var2.width || this.depth.getHeight(0) != var2.height) {
         this.mLWabgzqwn();
         this.depth = RenderSystem.getDevice().createTexture("SGVulkanite seam", 13, GpuFormat.D32_FLOAT, var2.width, var2.height, 1, 1);
         this.depthView = RenderSystem.getDevice().createTextureView(this.depth);
         this.color = RenderSystem.getDevice().createTexture("SGVulkanite seam color", 8, GpuFormat.R8_UNORM, var2.width, var2.height, 1, 1);
         this.colorView = RenderSystem.getDevice().createTextureView(this.color);
      }

      if (CbazvQOycl.mAQZTWTfqa()) {
         int var5 = CbazvQOycl.mHGvdCNpgp();
         if (CbazvQOycl.maGatMFMAh() != this.fOgcudLxVX || this.boxes == null) {
            this.fOgcudLxVX = CbazvQOycl.maGatMFMAh();
            this.mDIFWzlYxK(var1, CbazvQOycl.mFaNjRcPrq(), var5);
         }
      }

      RenderPass var10 = var1.createRenderPass(
         RenderPassDescriptor.builder(() -> "SGVulkanite seam")
            .withColorAttachment(this.colorView)
            .withRenderArea(new RenderArea(0, 0, var2.width, var2.height))
            .withDepthAttachment(this.depthView, OptionalDouble.of(1.0))
            .build()
      );

      try {
         var10.setPipeline(RenderSystem.getCompiledPipeline(VANILLA));
         var10.setUniform("VanillaDepth", var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var10.draw(3, 1, 0, 0);
         if (this.fxkoZUeYQh > 0 && useBoxes) {
            var10.setPipeline(RenderSystem.getCompiledPipeline(fpZxwUamJv));
            RenderSystem.bindDefaultUniforms(var10);
            var10.setUniform("LodFrame", var3);
            var10.setUniform("Boxes", this.boxes);
            var10.draw(this.fxkoZUeYQh * 36, 1, 0, 0);
         }
      } catch (Throwable var9) {
         if (var10 != null) {
            try {
               var10.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var10 != null) {
         var10.close();
      }

      return this.depthView;
   }

   private void mDIFWzlYxK(CommandEncoder var1, int[] var2, int var3) {
      this.fxkoZUeYQh = var3 / 4;
      if (this.fxkoZUeYQh != 0) {
         long var4 = var3 * 4L;
         if (this.boxes == null || this.boxes.size() < var4) {
            if (this.boxes != null) {
               GpuBuffer var6 = this.boxes;
               RenderSystem.queueFencedTask(var6::close);
            }

            this.boxes = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite seam boxes", 264, Math.max(65536L, Long.highestOneBit(var4) << 1));
         }

         ByteBuffer var10 = MemoryUtil.memAlloc(var3 * 4);

         try {
            var10.asIntBuffer().put(var2, 0, var3);
            var1.writeToBuffer(this.boxes.slice(0L, var4), var10);
         } finally {
            MemoryUtil.memFree(var10);
         }
      }
   }

   private void mLWabgzqwn() {
      if (this.depth != null) {
         GpuTexture var1 = this.depth;
         GpuTextureView var2 = this.depthView;
         GpuTexture var3 = this.color;
         GpuTextureView var4 = this.colorView;
         RenderSystem.queueFencedTask(() -> {
            var2.close();
            var1.close();
            var4.close();
            var3.close();
         });
         this.depth = null;
         this.depthView = null;
         this.color = null;
         this.colorView = null;
      }
   }

   @Override
   public void close() {
      this.mLWabgzqwn();
      if (this.boxes != null) {
         this.boxes.close();
         this.boxes = null;
      }
   }

   private static Identifier id(String var0) {
      return Identifier.fromNamespaceAndPath("sgvulkanite", var0);
   }
}
