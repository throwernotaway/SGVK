package mobius.seedgen.pc67daf3f;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BambooLeaves;

public final class CDKJhXGusA {
   private static final BlockState fVRKvXlAki = (BlockState)Blocks.f_50571_.m_49966_().m_61124_(BambooStalkBlock.f_260603_, 1);
   private static final BlockState fMMpcYZdUr = (BlockState)fVRKvXlAki.m_61124_(BambooStalkBlock.f_260716_, BambooLeaves.SMALL);
   private static final BlockState flcJVDXdoK = (BlockState)fVRKvXlAki.m_61124_(BambooStalkBlock.f_260716_, BambooLeaves.LARGE);
   private static final BlockState fxWfWkxCtV = (BlockState)flcJVDXdoK.m_61124_(BambooStalkBlock.f_260694_, 1);

   private CDKJhXGusA() {
   }

   public static BlockState[] mfZiLByfEp(int var0) {
      BlockState[] var1 = new BlockState[var0];

      for (int var2 = 0; var2 < var0; var2++) {
         int var3 = var0 - 1 - var2;
         var1[var2] = var0 < 3 ? fVRKvXlAki : (var3 == 0 ? fxWfWkxCtV : (var3 == 1 ? flcJVDXdoK : (var3 == 2 ? fMMpcYZdUr : fVRKvXlAki)));
      }

      return var1;
   }

   public static void mHtFbmmMgu(CbtZMaEVcB var0, int var1, int var2, Holder<Biome> var3) {
      if (var2 > var1) {
         if (var2 - var1 < 3) {
            var0.mIKjlzIxNE(var1, var2, fVRKvXlAki, var3);
         } else {
            var0.mIKjlzIxNE(var1, var2 - 3, fVRKvXlAki, var3);
            var0.mIKjlzIxNE(var2 - 3, var2 - 2, fMMpcYZdUr, var3);
            var0.mIKjlzIxNE(var2 - 2, var2 - 1, flcJVDXdoK, var3);
            var0.mIKjlzIxNE(var2 - 1, var2, fxWfWkxCtV, var3);
         }
      }
   }
}
