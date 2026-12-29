package mobius.sgvulkanite.mixin;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.pandaismyname1.ultraterraforged.world.worldgen.surface.condition.ChunkCellReader", remap = false)
abstract class UltraTerraForgedCellsMixin {
   @Unique
   private static volatile Field sgvulkanite$context;
   @Unique
   private static volatile MethodHandle sgvulkanite$cell;
   @Unique
   private static volatile boolean sgvulkanite$missing;

   @Inject(method = "getCell", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private void sgvulkanite$quickFar(int var1, int var2, CallbackInfoReturnable<Object> var3) {
      if (!sgvulkanite$missing && CChjTdTlJe.mAALHZkkYU()) {
         try {
            if (sgvulkanite$cell == null) {
               Field var4 = this.getClass().getDeclaredField("generatorContext");
               var4.setAccessible(true);
               ClassLoader var5 = this.getClass().getClassLoader();
               Class var6 = Class.forName("com.pandaismyname1.ultraterraforged.world.worldgen.densityfunction.CellSampler", false, var5);
               Class var7 = Class.forName("com.pandaismyname1.ultraterraforged.world.worldgen.densityfunction.CellSampler$ChunkCells", false, var5);
               Method var8 = var6.getMethod("cell", var4.getType(), var7, int.class, int.class);
               sgvulkanite$context = var4;
               sgvulkanite$cell = MethodHandles.lookup().unreflect(var8);
            }

            var3.setReturnValue((Object)sgvulkanite$cell.invoke((Object)sgvulkanite$context.get(this), (Void)null, (int)var1, (int)var2));
         } catch (Throwable var9) {
            sgvulkanite$missing = true;
         }
      }
   }
}
