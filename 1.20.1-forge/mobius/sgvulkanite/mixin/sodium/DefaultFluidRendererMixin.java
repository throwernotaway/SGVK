package mobius.sgvulkanite.mixin.sodium;

import me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.FluidRenderer;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FluidRenderer.class, remap = false)
abstract class DefaultFluidRendererMixin {
   @Inject(method = "isSideExposed", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$sideExposed(BlockAndTintGetter var1, int var2, int var3, int var4, Direction var5, float var6, CallbackInfoReturnable<Boolean> var7) {
      if (var5.m_122434_().m_122479_()) {
         int var8 = var2 + var5.m_122429_() >> 4;
         int var9 = var4 + var5.m_122431_() >> 4;
         if ((var8 != var2 >> 4 || var9 != var4 >> 4) && SGVulkanite.vanillaSkipsChunk(var8, var9)) {
            if (!SGVulkanite.lodsCoverChunk(var8, var9)
               && !var1.m_8055_(new BlockPos(var2 + var5.m_122429_(), var3, var4 + var5.m_122431_())).m_60819_().m_205070_(FluidTags.f_13131_)) {
               SGVulkanite.facesToUndrawn.incrementAndGet();
            }

            var7.setReturnValue(false);
         }
      }
   }

   @Inject(method = "isFluidOccluded", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$occluded(BlockAndTintGetter var1, int var2, int var3, int var4, Direction var5, Fluid var6, CallbackInfoReturnable<Boolean> var7) {
      if (var5.m_122434_().m_122479_()) {
         int var8 = var2 + var5.m_122429_() >> 4;
         int var9 = var4 + var5.m_122431_() >> 4;
         if ((var8 != var2 >> 4 || var9 != var4 >> 4) && SGVulkanite.vanillaSkipsChunk(var8, var9)) {
            var7.setReturnValue(true);
         }
      }
   }

   @Inject(method = "fluidHeight", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$unloadedHeight(BlockAndTintGetter var1, Fluid var2, BlockPos var3, Direction var4, CallbackInfoReturnable<Float> var5) {
      if (SGVulkanite.lodsCoverChunk(var3.m_123341_() >> 4, var3.m_123343_() >> 4)) {
         var5.setReturnValue(-1.0F);
      }
   }
}
