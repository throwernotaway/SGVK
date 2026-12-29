package mobius.sgvulkanite.mixin.c2me;

import com.llamalad7.mixinextras.sugar.Local;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.ishland.c2me.rewrites.chunksystem.common.statuses.VanillaWorldGenerationDelegate", remap = false)
abstract class C2meFeatureOrderMixin {
   private static volatile Method sgvulkanite$lock;

   @Redirect(
      method = "*",
      at = @At(value = "INVOKE", target = "Lcom/ishland/c2me/rewrites/chunksystem/common/statuses/VanillaWorldGenerationDelegate;runTaskWithLockRadius"),
      require = 0
   )
   private CompletableFuture<Object> sgvulkanite$waitFirst(
      ChunkPos var1,
      int var2,
      @Coerce Object var3,
      Supplier<CompletableFuture<Object>> var4,
      @Local(argsOnly = true) ChunkAccess var5,
      @Local(argsOnly = true) ChunkStep var6,
      @Local(argsOnly = true) WorldGenContext var7
   ) {
      return this.sgvulkanite$inOrder("runTaskWithLockRadius", var1, var2, var3, var4, var5, var6, var7);
   }

   @Redirect(
      method = "*",
      at = @At(value = "INVOKE", target = "Lcom/ishland/c2me/rewrites/chunksystem/common/statuses/VanillaWorldGenerationDelegate;runTaskWithLock"),
      require = 0
   )
   private CompletableFuture<Object> sgvulkanite$waitFirstOld(
      ChunkPos var1,
      int var2,
      @Coerce Object var3,
      Supplier<CompletableFuture<Object>> var4,
      @Local(argsOnly = true) ChunkAccess var5,
      @Local(argsOnly = true) ChunkStep var6,
      @Local(argsOnly = true) WorldGenContext var7
   ) {
      return this.sgvulkanite$inOrder("runTaskWithLock", var1, var2, var3, var4, var5, var6, var7);
   }

   private CompletableFuture<Object> sgvulkanite$inOrder(
      String var1, ChunkPos var2, int var3, Object var4, Supplier<CompletableFuture<Object>> var5, ChunkAccess var6, ChunkStep var7, WorldGenContext var8
   ) {
      CompletableFuture var9 = CYXfLUFeOg.before(var8, var7, var6);
      return var9 == null ? this.sgvulkanite$locked(var1, var2, var3, var4, var5) : var9.thenCompose(var6x -> {
         CompletableFuture var7x = this.sgvulkanite$locked(var1, var2, var3, var4, var5);
         var7x.whenComplete((var1xx, var2xx) -> var6x.run());
         return var7x;
      });
   }

   private CompletableFuture<Object> sgvulkanite$locked(String var1, ChunkPos var2, int var3, Object var4, Supplier<CompletableFuture<Object>> var5) {
      try {
         Method var6 = sgvulkanite$lock;
         if (var6 == null || !var6.getName().equals(var1)) {
            var6 = null;

            for (Method var10 : this.getClass().getDeclaredMethods()) {
               if (var10.getName().equals(var1) && Modifier.isStatic(var10.getModifiers()) && var10.getParameterCount() == 4) {
                  var10.setAccessible(true);
                  var6 = var10;
                  break;
               }
            }

            sgvulkanite$lock = var6;
         }

         return (CompletableFuture<Object>)var6.invoke(null, var2, var3, var4, var5);
      } catch (ReflectiveOperationException | RuntimeException var11) {
         return CompletableFuture.failedFuture(var11);
      }
   }
}
