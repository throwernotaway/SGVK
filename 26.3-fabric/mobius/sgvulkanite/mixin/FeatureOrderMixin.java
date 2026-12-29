package mobius.sgvulkanite.mixin;

import java.util.concurrent.CompletableFuture;
import mobius.seedgen.p3e22e553.CAzPdnupkt;
import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import net.minecraft.server.level.GenerationChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StaticCache2D;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatusTasks;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkStatusTasks.class)
abstract class FeatureOrderMixin {
   @Inject(method = "generateFeatures", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$inOrder(
      WorldGenContext var0,
      ChunkStep var1,
      StaticCache2D<GenerationChunkHolder> var2,
      ChunkAccess var3,
      CallbackInfoReturnable<CompletableFuture<ChunkAccess>> var4
   ) {
      CompletableFuture var5 = CYXfLUFeOg.gate(var0, var1, var2, var3);
      if (var5 != null) {
         var4.setReturnValue(var5);
      }
   }

   @Inject(method = "buildTerrain", at = @At("RETURN"), cancellable = true)
   private static void sgvulkanite$terrainMade(
      WorldGenContext var0,
      ChunkStep var1,
      StaticCache2D<GenerationChunkHolder> var2,
      ChunkAccess var3,
      CallbackInfoReturnable<CompletableFuture<ChunkAccess>> var4
   ) {
      ServerLevel var5 = var0.level();
      if (CAzPdnupkt.wanted(var5)) {
         var4.setReturnValue(((CompletableFuture)var4.getReturnValue()).thenApply(var1x -> {
            CAzPdnupkt.made(var5, var1x);
            return (ChunkAccess)var1x;
         }));
      }
   }

   @Inject(method = "generateFeatures", at = @At("RETURN"))
   private static void sgvulkanite$decorated(
      WorldGenContext var0,
      ChunkStep var1,
      StaticCache2D<GenerationChunkHolder> var2,
      ChunkAccess var3,
      CallbackInfoReturnable<CompletableFuture<ChunkAccess>> var4
   ) {
      CYXfLUFeOg.mVmnVnJnoW();
   }
}
