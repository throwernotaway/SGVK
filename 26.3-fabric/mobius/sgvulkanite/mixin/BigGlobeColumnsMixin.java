package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator", remap = false)
abstract class BigGlobeColumnsMixin {
   private static final int COLUMNS = 256;
   private static volatile boolean sgvulkanite$broken;

   @WrapOperation(
      method = {"lambda$populateNoise$0", "lambda$generateRawTerrain$0", "method_12102", "applyBiomeDecoration"},
      at = @At(value = "INVOKE", target = "Ljava/util/concurrent/LinkedBlockingQueue;take()Ljava/lang/Object;"),
      require = 0
   )
   private Object sgvulkanite$anotherSet(LinkedBlockingQueue<Object> var1, Operation<Object> var2) throws Exception {
      Object var3 = var1.poll();
      if (var3 != null) {
         return var3;
      }

      if (!sgvulkanite$broken) {
         try {
            return this.sgvulkanite$newSet();
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var5) {
            sgvulkanite$broken = true;
            LoggerFactory.getLogger("SGVulkanite").warn("SGVK D0229 {}", var5.toString());
         }
      }

      return var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"lambda$populateNoise$0", "lambda$generateRawTerrain$0", "method_12102", "applyBiomeDecoration"},
      at = @At(value = "INVOKE", target = "Ljava/util/concurrent/LinkedBlockingQueue;add(Ljava/lang/Object;)Z"),
      require = 0
   )
   private boolean sgvulkanite$setDone(LinkedBlockingQueue<Object> var1, Object var2, Operation<Boolean> var3) {
      return var1.offer(var2);
   }

   private Object sgvulkanite$newSet() throws Exception {
      Object var1 = this.getClass().getField("columnEntryRegistry").get(this);
      Object var2 = var1.getClass().getField("columnFactory").get(var1);
      ClassLoader var3 = this.getClass().getClassLoader();

      Class var4;
      try {
         var4 = Class.forName("builderb0y.bigglobe.columns.ScriptedColumn", true, var3);
      } catch (ClassNotFoundException var13) {
         var4 = Class.forName("builderb0y.bigglobe.columns.scripted.ScriptedColumn", true, var3);
      }

      Class var5 = Class.forName(var4.getName() + "$ColumnUsage", true, var3);
      Class var6 = Class.forName(var4.getName() + "$Params", true, var3);
      Object var7 = var5.getMethod("normalHints").invoke(var5.getField("GENERIC").get(null));
      Constructor var8 = null;

      for (Constructor var12 : var6.getConstructors()) {
         if (var12.getParameterCount() == 7 && var12.getParameterTypes()[0] == long.class) {
            var8 = var12;
         }
      }

      Method var14 = Class.forName(var4.getName() + "$Factory", true, var3).getMethod("create", var6);
      Object var15 = Array.newInstance(var4, 256);

      for (int var16 = 0; var16 < 256; var16++) {
         Array.set(var15, var16, var14.invoke(var2, var8.newInstance(0L, 0, 0, 0, 0, var7, null)));
      }

      return var15;
   }
}
