package mobius.sgvulkanite.mixin.c2me;

import com.llamalad7.mixinextras.sugar.Local;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ChunkStatus.class, priority = 1500)
abstract class C2meFeatureOrderMixin {
   private static volatile Method sgvulkanite$lock;

   @Redirect(
      method = "generate",
      at = @At(value = "INVOKE", target = "Lcom/ishland/c2me/threading/worldgen/common/ChunkStatusUtils;runChunkGenWithLock", remap = false),
      require = 0
   )
   private CompletableFuture<Object> sgvulkanite$waitFirst(
      ChunkPos var1,
      ChunkStatus var2,
      ChunkHolder var3,
      int var4,
      @Coerce Object var5,
      boolean var6,
      @Coerce Object var7,
      Supplier<CompletableFuture<Object>> var8,
      @Local(argsOnly = true) ServerLevel var9,
      @Local(argsOnly = true) List<ChunkAccess> var10
   ) {
      CompletableFuture var11 = CfGfVpCgaH.before(var9, var2, var10);
      return var11 == null ? sgvulkanite$locked(var1, var2, var3, var4, var5, var6, var7, var8) : var11.thenCompose(var8x -> {
         CompletableFuture var9x = sgvulkanite$locked(var1, var2, var3, var4, var5, var6, var7, var8);
         var9x.whenComplete((var1xx, var2xx) -> var8x.run());
         return var9x;
      });
   }

   private static CompletableFuture<Object> sgvulkanite$locked(
      ChunkPos var0, ChunkStatus var1, ChunkHolder var2, int var3, Object var4, boolean var5, Object var6, Supplier<CompletableFuture<Object>> var7
   ) {
      try {
         Method var8 = sgvulkanite$lock;
         if (var8 == null) {
            Class var9 = Class.forName("com.ishland.c2me.threading.worldgen.common.ChunkStatusUtils", false, ChunkStatus.class.getClassLoader());

            for (Method var13 : var9.getMethods()) {
               if (var13.getName().equals("runChunkGenWithLock") && var13.getParameterCount() == 8) {
                  var8 = var13;
                  break;
               }
            }

            sgvulkanite$lock = var8;
         }

         return (CompletableFuture<Object>)var8.invoke(null, var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (ReflectiveOperationException | RuntimeException var14) {
         return CompletableFuture.failedFuture(var14);
      }
   }
}
