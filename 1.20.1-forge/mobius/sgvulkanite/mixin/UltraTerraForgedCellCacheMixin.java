package mobius.sgvulkanite.mixin;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.concurrent.atomic.LongAdder;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.pandaismyname1.ultraterraforged.world.worldgen.densityfunction.CellSampler", remap = false)
abstract class UltraTerraForgedCellCacheMixin {
   @Unique
   private static final boolean sgvulkanite$on = !"false".equals(System.getProperty("sgvulkanite.utfcells"));
   @Unique
   private static final int SIDE = 64;
   @Unique
   private static final boolean LOG = Boolean.getBoolean("sgvulkanite.utfcellslog");
   @Unique
   private static volatile MethodHandle sgvulkanite$lookup;
   @Unique
   private static volatile MethodHandle sgvulkanite$apply;
   @Unique
   private static volatile MethodHandle sgvulkanite$newCell;
   @Unique
   private static volatile MethodHandle sgvulkanite$reset;
   @Unique
   private static volatile boolean sgvulkanite$missing;
   @Unique
   private static final ThreadLocal<Object[]> sgvulkanite$cells = new ThreadLocal<>();
   @Unique
   private static final LongAdder HITS = new LongAdder();
   @Unique
   private static final LongAdder MISSES = new LongAdder();

   @Inject(method = "cell", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
   private static void sgvulkanite$keptFar(@Coerce Object var0, @Coerce Object var1, int var2, int var3, CallbackInfoReturnable<Object> var4) {
      if (sgvulkanite$on && !sgvulkanite$missing && var0 != null && var1 == null && CChjTdTlJe.mAALHZkkYU()) {
         try {
            if (sgvulkanite$apply == null) {
               ClassLoader var5 = var0.getClass().getClassLoader();
               String var6 = "com.pandaismyname1.ultraterraforged.world.worldgen.";
               Class var7 = Class.forName(var6 + "heightmap.WorldLookup", false, var5);
               Class var8 = Class.forName(var6 + "cell.Cell", false, var5);
               Lookup var9 = MethodHandles.lookup();
               sgvulkanite$newCell = var9.unreflectConstructor(var8.getConstructor());
               sgvulkanite$reset = var9.unreflect(var8.getMethod("reset"));
               sgvulkanite$lookup = var9.unreflectGetter(var0.getClass().getField("lookup"));
               sgvulkanite$apply = var9.unreflect(var7.getMethod("applyAsGenerated", var8, int.class, int.class));
            }

            int var15 = var2 >> 2;
            int var16 = var3 >> 2;
            Object[] var17 = sgvulkanite$cells.get();
            Object var18 = (Object)sgvulkanite$lookup.invoke((Object)var0);
            if (var17 == null || var17[0] != var18) {
               var17 = new Object[4098];
               long[] var19 = new long[4096];
               Arrays.fill(var19, Long.MIN_VALUE);
               var17[0] = var18;
               var17[1] = var19;
               sgvulkanite$cells.set(var17);
            }

            int var20 = var15 & 63 | (var16 & 63) * 64;
            long var10 = (long)var15 << 32 | var16 & 4294967295L;
            long[] var12 = (long[])var17[1];
            Object var13 = var17[2 + var20];
            if (var12[var20] == var10) {
               HITS.increment();
               var4.setReturnValue(var13);
               return;
            }

            MISSES.increment();
            if (LOG && MISSES.sum() % 500000L == 0L) {
               SGVulkanite.LOGGER.info("utfcells hits {} misses {}", HITS.sum(), MISSES.sum());
            }

            if (var13 == null) {
               var13 = (Object)sgvulkanite$newCell.invoke();
               var17[2 + var20] = var13;
            }

            var12[var20] = Long.MIN_VALUE;
            sgvulkanite$apply.invoke((Object)var18, (Object)(Object)sgvulkanite$reset.invoke((Object)var13), (int)(var15 << 2), (int)(var16 << 2));
            var12[var20] = var10;
            var4.setReturnValue(var13);
         } catch (Throwable var14) {
            sgvulkanite$missing = true;
            SGVulkanite.LOGGER.warn("SGVK D0228 {}", var14.toString());
         }
      }
   }
}
