package mobius.seedgen.p3e22e553;

import mobius.seedgen.paf941fad.COudKVGYUK;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

final class CazcIHquIQ {
   private CazcIHquIQ() {
   }

   static CsFjBlYQJR mGDlPidhhc(RandomState var0, NoiseGeneratorSettings var1) {
      CsFjBlYQJR var2 = COudKVGYUK.router(var0, var1).finalDensity();
      if (var2 instanceof CizXnjqYkI.NTCQFBdrPB var3) {
         var2 = var3.whenInRange();
      }

      for (int var8 = 0; var8 < 16; var8++) {
         if (var2 instanceof CizXnjqYkI.NQiqidfbHk var5 && var5.type() == CizXnjqYkI.NQiqidfbHk.Type.Interpolated) {
            return var5.wrapped();
         }

         if (var2 instanceof CizXnjqYkI.NQiqidfbHk var6) {
            var2 = var6.wrapped();
         } else if (var2 instanceof CizXnjqYkI.NNnzuPlvkz var7) {
            var2 = var7.argument1() instanceof CizXnjqYkI.NxxLOreVZm ? var7.argument2() : var7.argument1();
         } else {
            if (!(var2 instanceof CizXnjqYkI.NRaXuCmJGC var4)) {
               break;
            }

            var2 = var4.input();
         }
      }

      return COudKVGYUK.router(var0, var1).finalDensity();
   }
}
