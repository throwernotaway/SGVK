package mobius.seedgen.p3e22e553;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BambooLeaves;

public final class CsjusCgOAY {
   private static final BlockState fZbpvSCGBD = (BlockState)Blocks.BAMBOO.defaultBlockState().setValue(BambooStalkBlock.AGE, 1);
   private static final BlockState fNojlhsHWf = (BlockState)fZbpvSCGBD.setValue(BambooStalkBlock.LEAVES, BambooLeaves.SMALL);
   private static final BlockState fWXfKonhzj = (BlockState)fZbpvSCGBD.setValue(BambooStalkBlock.LEAVES, BambooLeaves.LARGE);
   private static final BlockState fzqjrCSSOB = (BlockState)fWXfKonhzj.setValue(BambooStalkBlock.STAGE, 1);

   private CsjusCgOAY() {
   }

   public static BlockState[] mASmMZtWMF(int var0) {
      BlockState[] var1 = new BlockState[var0];

      for (int var2 = 0; var2 < var0; var2++) {
         int var3 = var0 - 1 - var2;
         var1[var2] = var0 < 3 ? fZbpvSCGBD : (var3 == 0 ? fzqjrCSSOB : (var3 == 1 ? fWXfKonhzj : (var3 == 2 ? fNojlhsHWf : fZbpvSCGBD)));
      }

      return var1;
   }

   public static void mgrhQYUcMD(CuqBXpKLyW var0, int var1, int var2, Holder<Biome> var3) {
      if (var2 > var1) {
         if (var2 - var1 < 3) {
            var0.mBzFguPWIq(var1, var2, fZbpvSCGBD, var3);
         } else {
            var0.mBzFguPWIq(var1, var2 - 3, fZbpvSCGBD, var3);
            var0.mBzFguPWIq(var2 - 3, var2 - 2, fNojlhsHWf, var3);
            var0.mBzFguPWIq(var2 - 2, var2 - 1, fWXfKonhzj, var3);
            var0.mBzFguPWIq(var2 - 1, var2, fzqjrCSSOB, var3);
         }
      }
   }
}
