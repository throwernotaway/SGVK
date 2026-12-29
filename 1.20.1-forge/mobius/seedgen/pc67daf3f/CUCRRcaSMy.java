package mobius.seedgen.pc67daf3f;

import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunctions.Constant;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type;

final class CUCRRcaSMy {
   private CUCRRcaSMy() {
   }

   static DensityFunction mxGAWqRtvj(RandomState var0) {
      DensityFunction var1 = var0.m_224578_().f_209391_();
      if (var1 instanceof RangeChoice var2) {
         var1 = var2.f_208826_();
      }

      for (int var8 = 0; var8 < 16; var8++) {
         if (var1 instanceof Marker var4 && var4.m_207136_() == Type.Interpolated) {
            return var4.m_207056_();
         }

         if (var1 instanceof Marker var5) {
            var1 = var5.m_207056_();
         } else if (var1 instanceof HolderHolder var6) {
            var1 = (DensityFunction)var6.f_208636_().m_203334_();
         } else if (var1 instanceof TwoArgumentSimpleFunction var7) {
            var1 = var7.m_207185_() instanceof Constant ? var7.m_207190_() : var7.m_207185_();
         } else {
            if (!(var1 instanceof Mapped var3)) {
               break;
            }

            var1 = var3.m_207305_();
         }
      }

      return var0.m_224578_().f_209391_();
   }
}
