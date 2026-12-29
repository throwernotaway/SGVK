package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

final class CawnKHIKZE {
   private CawnKHIKZE() {
   }

   static void mqTzULuybO(List<PlacementModifier> var0, PlacementContext var1, RandomSource var2, BlockPos var3, Consumer<BlockPos> var4) {
      if (var0.isEmpty()) {
         var4.accept(var3);
      } else {
         ArrayList var5 = new ArrayList();
         IntArrayList var6 = new IntArrayList();
         ArrayList var7 = new ArrayList();
         var5.add(var3);
         var6.add(0);

         for (; !var5.isEmpty(); var7.clear()) {
            BlockPos var8 = (BlockPos)var5.removeLast();
            int var9 = var6.removeInt(var6.size() - 1);
            ((PlacementModifier)var0.get(var9)).modify(var1, var2, var8, var7::add);
            int var10 = var9 + 1;
            if (var10 < var0.size()) {
               for (int var13 = var7.size() - 1; var13 >= 0; var13--) {
                  var5.add((BlockPos)var7.get(var13));
                  var6.add(var10);
               }
            } else {
               for (BlockPos var12 : var7) {
                  var4.accept(var12);
               }
            }
         }
      }
   }

   static List<BlockPos> all(List<PlacementModifier> var0, PlacementContext var1, RandomSource var2, BlockPos var3) {
      ArrayList var4 = new ArrayList();
      mqTzULuybO(var0, var1, var2, var3, var4::add);
      return var4;
   }
}
