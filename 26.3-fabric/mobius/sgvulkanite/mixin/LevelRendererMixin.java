package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {
   @Shadow
   @Final
   private TextureManager textureManager;
   @Shadow
   @Final
   private LevelRenderState levelRenderState;
   @Shadow
   private GpuSampler chunkLayerSampler;
   @Unique
   private boolean sgvulkanite$opaqueDrawn;
   @Unique
   private final CameraRenderState sgvulkanite$playerCamera = new CameraRenderState();

   @WrapOperation(
      method = "lambda$addMainPass$0",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;createRenderPass(Ljava/util/function/Supplier;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/renderpearl/api/commands/RenderPass;"
      )
   )
   private RenderPass sgvulkanite$drawLods(
      CommandEncoder var1,
      Supplier<String> var2,
      GpuTextureView var3,
      Optional<Vector4fc> var4,
      GpuTextureView var5,
      OptionalDouble var6,
      Operation<RenderPass> var7,
      @Local(argsOnly = true) GpuBufferSlice var8,
      @Local(argsOnly = true) ChunkSectionsToRender var9
   ) {
      this.sgvulkanite$opaqueDrawn = false;
      if (!SGVulkanite.otherLevel()) {
         if (ShaderPacks.vitrailPack()) {
            ShaderPacks.closeVitrailPasses();
            SGVulkanite.drawLods(this.levelRenderState, var8);
            ShaderPacks.closeVitrailPasses();
            return (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         }

         if (!SGVulkanite.drawsLods()) {
            SGVulkanite.drawLods(this.levelRenderState, var8);
            return (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         }

         RenderPass var17 = (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});

         try {
            RenderSystem.bindDefaultUniforms(var17);
            GpuTextureView var18 = this.textureManager.getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView();
            var9.renderGroup(ChunkSectionLayerGroup.OPAQUE, var17, this.chunkLayerSampler, var18, this.levelRenderState.renderWireframeTerrain);
         } catch (Throwable var15) {
            if (var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var13) {
                  var15.addSuppressed(var13);
               }
            }

            throw var15;
         }

         if (var17 != null) {
            var17.close();
         }

         this.sgvulkanite$opaqueDrawn = true;
         SGVulkanite.drawLods(this.levelRenderState, var8);
         return (RenderPass)var7.call(new Object[]{RenderSystem.getDevice().createCommandEncoder(), var2, var3, Optional.empty(), var5, OptionalDouble.empty()});
      } else {
         if (!SGVulkanite.viewOfSameLevel()) {
            return (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         }

         RenderPass var10 = (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, var5, var6});

         try {
            RenderSystem.bindDefaultUniforms(var10);
            GpuTextureView var11 = this.textureManager.getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView();
            var9.renderGroup(ChunkSectionLayerGroup.OPAQUE, var10, this.chunkLayerSampler, var11, this.levelRenderState.renderWireframeTerrain);
         } catch (Throwable var16) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var14) {
                  var16.addSuppressed(var14);
               }
            }

            throw var16;
         }

         if (var10 != null) {
            var10.close();
         }

         this.sgvulkanite$opaqueDrawn = true;
         SGVulkanite.drawLodView(this.levelRenderState, var8);
         return (RenderPass)var7.call(new Object[]{RenderSystem.getDevice().createCommandEncoder(), var2, var3, Optional.empty(), var5, OptionalDouble.empty()});
      }
   }

   @Inject(
      method = "executeClassicTransparency",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/textures/GpuSampler;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Z)V",
         shift = Shift.AFTER
      )
   )
   private void sgvulkanite$drawLodWater(ChunkSectionsToRender var1, PreparedFrame var2, RenderPass var3, CallbackInfo var4) {
      SGVulkanite.drawLodWaterInto(var3);
   }

   @WrapOperation(
      method = "executeSolid",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/textures/GpuSampler;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Z)V"
      )
   )
   private void sgvulkanite$opaqueOnce(
      ChunkSectionsToRender var1, ChunkSectionLayerGroup var2, RenderPass var3, GpuSampler var4, GpuTextureView var5, boolean var6, Operation<Void> var7
   ) {
      if (!this.sgvulkanite$opaqueDrawn || var2 != ChunkSectionLayerGroup.OPAQUE) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void sgvulkanite$viewIn(CallbackInfo var1) {
      SGVulkanite.viewIn();
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void sgvulkanite$viewOut(CallbackInfo var1) {
      SGVulkanite.viewOut();
   }

   @ModifyArg(
      method = "render",
      require = 0,
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SectionOcclusionGraph;update(Lnet/minecraft/client/renderer/state/level/CameraRenderState;ILnet/minecraft/client/renderer/state/level/ChunkLoadingRenderState;)V"
      ),
      index = 0
   )
   private CameraRenderState sgvulkanite$playerViewGraph(CameraRenderState var1) {
      CUbLKSIWTX.NrPsFtSljL var2 = CUbLKSIWTX.eyes();
      if (var2 == null) {
         return var1;
      }

      CameraRenderState var3 = this.sgvulkanite$playerCamera;
      var3.pos = var2.pos();
      var3.blockPos = BlockPos.containing(var2.pos());
      var3.cullFrustum = var1.cullFrustum;
      var3.smartCull = var1.smartCull;
      var3.isFrustumCaptured = var1.isFrustumCaptured;
      var3.initialized = var1.initialized;
      return var3;
   }

   @ModifyArg(
      method = "repositionCamera",
      require = 0,
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ViewArea;repositionCamera(Lnet/minecraft/core/SectionPos;)Z"),
      index = 0
   )
   private SectionPos sgvulkanite$playerViewGrid(SectionPos var1) {
      CUbLKSIWTX.NrPsFtSljL var2 = CUbLKSIWTX.eyes();
      return var2 != null ? SectionPos.of(var2.pos()) : var1;
   }
}
