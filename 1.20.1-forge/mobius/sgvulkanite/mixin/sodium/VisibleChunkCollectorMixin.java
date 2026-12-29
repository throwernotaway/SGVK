package mobius.sgvulkanite.mixin.sodium;

import me.jellysquid.mods.sodium.client.render.chunk.RenderSection;
import me.jellysquid.mods.sodium.client.render.chunk.lists.VisibleChunkCollector;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.NvidiumSections;
import mobius.sgvulkanite.p5e399bb6.CrnEoSvxBf;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = VisibleChunkCollector.class, remap = false)
abstract class VisibleChunkCollectorMixin {
   @Inject(method = "<init>", at = @At("TAIL"))
   private void sgvulkanite$newPass(CallbackInfo var1) {
      NvidiumSections.newPass();
   }

   @ModifyVariable(method = "visit(Lme/jellysquid/mods/sodium/client/render/chunk/RenderSection;Z)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private boolean sgvulkanite$collect(boolean var1, RenderSection var2) {
      if (SGVulkanite.edgeChunk(var2.getChunkX(), var2.getChunkZ())) {
         if (var1 && SGVulkanite.leavingChunk(var2.getChunkX(), var2.getChunkZ())) {
            NvidiumSections.show(var2.getChunkX(), var2.getChunkY(), var2.getChunkZ());
            return true;
         } else {
            SGVulkanite.chunkHidden(var2.getChunkX(), var2.getChunkZ());
            NvidiumSections.hide(var2.getChunkX(), var2.getChunkY(), var2.getChunkZ());
            return false;
         }
      } else if (var1 && var2.isBuilt()) {
         if (!SGVulkanite.chunkComplete(var2.getChunkX(), var2.getChunkZ())) {
            if (SGVulkanite.shownAt(ChunkPos.m_45589_(var2.getChunkX(), var2.getChunkZ())) != Long.MIN_VALUE) {
               SGVulkanite.shownSkipped.incrementAndGet();
            }

            NvidiumSections.hide(var2.getChunkX(), var2.getChunkY(), var2.getChunkZ());
            return false;
         } else {
            NvidiumSections.show(var2.getChunkX(), var2.getChunkY(), var2.getChunkZ());
            SGVulkanite.stopLeaving(var2.getChunkX(), var2.getChunkZ());
            CrnEoSvxBf.mEpGzahYjS(var2.getChunkX(), var2.getChunkY(), var2.getChunkZ());
            SGVulkanite.chunkShown(var2.getChunkX(), var2.getChunkZ());
            return true;
         }
      } else {
         return var1;
      }
   }
}
