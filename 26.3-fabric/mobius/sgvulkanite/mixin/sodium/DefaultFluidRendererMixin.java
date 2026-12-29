package mobius.sgvulkanite.mixin.sodium;

import mobius.sgvulkanite.SGVulkanite;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = DefaultFluidRenderer.class, remap = false)
abstract class DefaultFluidRendererMixin {
   private static volatile boolean sgvulkanite$nanSaid;

   @Inject(
      method = "isFluidSideExposed(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;F)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private void sgvulkanite$sideExposed(
      BlockAndTintGetter var1, BlockState var2, BlockPos var3, Direction var4, float var5, CallbackInfoReturnable<Boolean> var6
   ) {
      if (var4.getAxis().isHorizontal()
         && (var3.getX() - var4.getStepX() >> 4 != var3.getX() >> 4 || var3.getZ() - var4.getStepZ() >> 4 != var3.getZ() >> 4)
         && SGVulkanite.vanillaSkipsChunk(var3.getX() >> 4, var3.getZ() >> 4)) {
         if (!SGVulkanite.lodsCoverChunk(var3.getX() >> 4, var3.getZ() >> 4) && !var1.getBlockState(var3).getFluidState().is(FluidTags.WATER)) {
            SGVulkanite.facesToUndrawn.incrementAndGet();
         }

         var6.setReturnValue(false);
      }
   }

   @Inject(method = "isFullBlockFluidVisible", at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$fullBlockVisible(
      BlockAndTintGetter var1, BlockPos var2, Direction var3, BlockState var4, FluidState var5, CallbackInfoReturnable<Boolean> var6
   ) {
      sgvulkanite$hideEdge(var2, var3, var6);
   }

   @Inject(method = "isFullBlockFluidSideVisible", at = @At("HEAD"), cancellable = true, require = 0)
   private void sgvulkanite$fullBlockSideVisible(BlockGetter var1, BlockPos var2, Direction var3, FluidState var4, CallbackInfoReturnable<Boolean> var5) {
      sgvulkanite$hideEdge(var2, var3, var5);
   }

   private static void sgvulkanite$hideEdge(BlockPos var0, Direction var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1.getAxis().isHorizontal()) {
         int var3 = var0.getX() + var1.getStepX() >> 4;
         int var4 = var0.getZ() + var1.getStepZ() >> 4;
         if ((var3 != var0.getX() >> 4 || var4 != var0.getZ() >> 4) && SGVulkanite.vanillaSkipsChunk(var3, var4)) {
            var2.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = "sampleFluidHeight(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/world/level/material/Fluid;Lnet/minecraft/core/BlockPos;)F",
      at = @At("HEAD"),
      cancellable = true
   )
   private void sgvulkanite$unloadedHeight(BlockAndTintGetter var1, Fluid var2, BlockPos var3, CallbackInfoReturnable<Float> var4) {
      if (SGVulkanite.lodsCoverChunk(var3.getX() >> 4, var3.getZ() >> 4) && var1.getBlockState(var3).isAir()) {
         var4.setReturnValue(-1.0F);
      }
   }

   @Inject(method = "fluidCornerHeight", at = @At("RETURN"), cancellable = true, require = 0)
   private void sgvulkanite$noNanCorner(
      BlockAndTintGetter var1,
      BlockPos var2,
      Fluid var3,
      float var4,
      Direction var5,
      Direction var6,
      float var7,
      float var8,
      boolean var9,
      boolean var10,
      CallbackInfoReturnable<Float> var11
   ) {
      if (Float.isNaN(var11.getReturnValueF())) {
         if (!sgvulkanite$nanSaid) {
            sgvulkanite$nanSaid = true;
            SGVulkanite.LOGGER.info("SGVK D0233 {}", var2);
         }

         var11.setReturnValue(Math.max(var4, 0.0F));
      }
   }
}
