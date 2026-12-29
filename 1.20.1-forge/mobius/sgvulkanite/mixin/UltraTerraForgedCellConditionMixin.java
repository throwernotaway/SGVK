package mobius.sgvulkanite.mixin;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.pandaismyname1.ultraterraforged.world.worldgen.surface.condition.CellCondition", remap = false)
abstract class UltraTerraForgedCellConditionMixin {
   @Unique
   private static volatile Field sgvulkanite$context;
   @Unique
   private static volatile MethodHandle sgvulkanite$cell;
   @Unique
   private static volatile MethodHandle sgvulkanite$provide;
   @Unique
   private static volatile MethodHandle sgvulkanite$read;
   @Unique
   private static volatile boolean sgvulkanite$missing;

   @Redirect(
      method = "<init>",
      at = @At(
         value = "INVOKE",
         target = "Lcom/pandaismyname1/ultraterraforged/world/worldgen/tile/TileCache;provideChunk(II)Lcom/pandaismyname1/ultraterraforged/world/worldgen/tile/Tile$Chunk;",
         remap = false
      ),
      remap = false,
      require = 0
   )
   @Coerce
   private Object sgvulkanite$noTileLooking(@Coerce Object var1, int var2, int var3) throws Throwable {
      if (!sgvulkanite$missing && CChjTdTlJe.mAALHZkkYU() && this.sgvulkanite$ready()) {
         return null;
      }

      MethodHandle var4 = sgvulkanite$provide;
      if (var4 == null) {
         Method var5 = var1.getClass().getMethod("provideChunk", int.class, int.class);
         var4 = MethodHandles.lookup().unreflect(var5);
         sgvulkanite$provide = var4;
      }

      return (Object)var4.invoke((Object)var1, (int)var2, (int)var3);
   }

   @Redirect(
      method = {"compute", "method_39074", "m_183479_"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/pandaismyname1/ultraterraforged/world/worldgen/tile/Tile$Chunk;getCell(II)Lcom/pandaismyname1/ultraterraforged/world/worldgen/cell/Cell;",
         remap = false
      ),
      remap = false,
      require = 0
   )
   @Coerce
   private Object sgvulkanite$cellLooking(@Coerce Object var1, int var2, int var3) throws Throwable {
      if (var1 == null) {
         return (Object)sgvulkanite$cell.invoke((Object)sgvulkanite$context.get(this), (Void)null, (int)var2, (int)var3);
      }

      MethodHandle var4 = sgvulkanite$read;
      if (var4 == null) {
         var4 = MethodHandles.lookup().unreflect(var1.getClass().getMethod("getCell", int.class, int.class));
         sgvulkanite$read = var4;
      }

      return (Object)var4.invoke((Object)var1, (int)var2, (int)var3);
   }

   @Unique
   private boolean sgvulkanite$ready() {
      if (sgvulkanite$cell != null) {
         return true;
      }

      try {
         Field var1 = null;

         for (Class var2 = this.getClass(); var2 != null && var1 == null; var2 = var2.getSuperclass()) {
            try {
               var1 = var2.getDeclaredField("generatorContext");
            } catch (NoSuchFieldException var6) {
            }
         }

         if (var1 == null) {
            throw new NoSuchFieldException("generatorContext");
         }

         var1.setAccessible(true);
         ClassLoader var8 = this.getClass().getClassLoader();
         Class var3 = Class.forName("com.pandaismyname1.ultraterraforged.world.worldgen.densityfunction.CellSampler", false, var8);
         Class var4 = Class.forName("com.pandaismyname1.ultraterraforged.world.worldgen.densityfunction.CellSampler$ChunkCells", false, var8);
         Method var5 = var3.getMethod("cell", var1.getType(), var4, int.class, int.class);
         sgvulkanite$context = var1;
         sgvulkanite$cell = MethodHandles.lookup().unreflect(var5);
         return true;
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var7) {
         sgvulkanite$missing = true;
         SGVulkanite.LOGGER.warn("SGVK D0229 {}", var7.toString());
         return false;
      }
   }
}
