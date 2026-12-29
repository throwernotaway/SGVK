package mobius.sgvulkanite.mixin;

import com.mojang.datafixers.util.Either;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import mobius.seedgen.pc67daf3f.CPUzJxxXpn;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.server.level.ChunkHolder.ChunkLoadingFailure;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkStatus.class)
abstract class FeatureOrderMixin {
   @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$inOrder(
      Executor var1,
      ServerLevel var2,
      ChunkGenerator var3,
      StructureTemplateManager var4,
      ThreadedLevelLightEngine var5,
      Function<ChunkAccess, CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var6,
      List<ChunkAccess> var7,
      CallbackInfoReturnable<CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var8
   ) {
      if (this == ChunkStatus.f_62322_) {
         CompletableFuture var9 = CfGfVpCgaH.gate(var1, var2, var3, var4, var5, var6, var7);
         if (var9 != null) {
            var8.setReturnValue(var9);
         }
      }
   }

   @Inject(method = "generate", at = @At("RETURN"), cancellable = true)
   private void sgvulkanite$groundMade(
      Executor var1,
      ServerLevel var2,
      ChunkGenerator var3,
      StructureTemplateManager var4,
      ThreadedLevelLightEngine var5,
      Function<ChunkAccess, CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var6,
      List<ChunkAccess> var7,
      CallbackInfoReturnable<CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var8
   ) {
      if (this == ChunkStatus.f_62320_ && CPUzJxxXpn.wanted(var2)) {
         var8.setReturnValue(((CompletableFuture)var8.getReturnValue()).thenApply(var1x -> {
            var1x.left().ifPresent(var1xx -> CPUzJxxXpn.made(var2, var1xx));
            return (Either)var1x;
         }));
      }
   }

   @Inject(method = "generate", at = @At("RETURN"))
   private void sgvulkanite$decorated(
      Executor var1,
      ServerLevel var2,
      ChunkGenerator var3,
      StructureTemplateManager var4,
      ThreadedLevelLightEngine var5,
      Function<ChunkAccess, CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var6,
      List<ChunkAccess> var7,
      CallbackInfoReturnable<CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var8
   ) {
      if (this == ChunkStatus.f_62322_) {
         CfGfVpCgaH.mEEmbVHSdR();
      }
   }
}
