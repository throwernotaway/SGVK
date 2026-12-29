package mobius.sgvulkanite.mixin.sodium;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.NvidiumSections;
import mobius.sgvulkanite.compat.SodiumFade;
import mobius.sgvulkanite.p8d138c6b.CbazvQOycl;
import net.caffeinemc.mods.sodium.client.render.chunk.LocalSectionIndex;
import net.caffeinemc.mods.sodium.client.render.chunk.lists.VisibleChunkCollector;
import net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = VisibleChunkCollector.class, remap = false)
abstract class VisibleChunkCollectorMixin {
   @Inject(method = "<init>", at = @At("TAIL"))
   private void sgvulkanite$newPass(CallbackInfo var1) {
      NvidiumSections.newPass();
   }

   @ModifyExpressionValue(
      method = "visit",
      at = @At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegionManager;getForChunk(III)Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;"
      )
   )
   private RenderRegion sgvulkanite$collect(
      RenderRegion var1,
      @Local(argsOnly = true, ordinal = 0) int var2,
      @Local(argsOnly = true, ordinal = 1) int var3,
      @Local(argsOnly = true, ordinal = 2) int var4
   ) {
      if (SGVulkanite.otherLevel()) {
         return var1;
      }

      int var5 = LocalSectionIndex.pack(var2 & 7, var3 & 3, var4 & 7);
      if (var1 != null && SGVulkanite.edgeChunk(var2, var4)) {
         if (SGVulkanite.leavingChunk(var2, var4)) {
            if ((var1.getSectionFlags(var5) & 8) != 0) {
               SodiumFade.leaving(var1, var5, var2, var4);
            }

            NvidiumSections.show(var2, var3, var4);
            return var1;
         } else {
            SGVulkanite.chunkHidden(var2, var4);
            NvidiumSections.hide(var2, var3, var4);
            return null;
         }
      } else if (var1 != null && !SGVulkanite.chunkComplete(var2, var4)) {
         if (SGVulkanite.shownAt(ChunkPos.pack(var2, var4)) != Long.MIN_VALUE) {
            SGVulkanite.shownSkipped.incrementAndGet();
         }

         NvidiumSections.hide(var2, var3, var4);
         return null;
      } else {
         if (var1 != null) {
            NvidiumSections.show(var2, var3, var4);
         }

         if (var1 != null && (var1.getSectionFlags(var5) & 8) != 0) {
            if (SGVulkanite.stopLeaving(var2, var4)) {
               SodiumFade.returned(var2, var4, (long)var1.getId() << 8 | var5);
            }

            if (SodiumFade.collected(var1, var5, var2, var3, var4)) {
               CbazvQOycl.mvrXdrLKWh(var2, var3, var4);
            }
         }

         return var1;
      }
   }
}
