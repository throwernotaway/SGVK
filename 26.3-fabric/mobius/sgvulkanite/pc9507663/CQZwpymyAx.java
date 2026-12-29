package mobius.sgvulkanite.pc9507663;

import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class CQZwpymyAx {
   private CQZwpymyAx() {
   }

   public static List<String> run(BlockColors var0, Iterable<Holder<Biome>> var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      int var3 = 0;

      for (Block var5 : BuiltInRegistries.BLOCK) {
         UnmodifiableIterator var6 = var5.getStateDefinition().getPossibleStates().iterator();

         while (var6.hasNext()) {
            BlockState var7 = (BlockState)var6.next();

            for (int var8 = 0; var8 < 4; var8++) {
               BlockTintSource var9 = var0.getTintSource(var7, var8);
               if (var9 != null) {
                  var3++;
                  int[] var10 = CZHzFHSVPq.classify(var9, var7);

                  for (Holder var12 : var1) {
                     Biome var13 = (Biome)var12.value();

                     int var14;
                     try {
                        var14 = var9.colorInWorld(var7, new CQZwpymyAx.NVTPGHxSct(var13), BlockPos.ZERO);
                     } catch (RuntimeException var17) {
                        var14 = var9.color(var7);
                     }
                     int var15 = switch (var10[0]) {
                        case 1 -> var13.getGrassColor(0.0, 0.0);
                        case 2 -> var13.getFoliageColor();
                        case 3 -> var13.getDryFoliageColor();
                        case 4 -> var13.getWaterColor();
                        case 5 -> var10[1];
                        case 6 -> CvxQqsAFwj.mTThpNKGHO(var10[1], var12);
                        default -> -1;
                     };
                     if ((var15 & 16777215) != (var14 & 16777215)) {
                        String var16 = BuiltInRegistries.BLOCK.getKey(var5) + " layer " + var8;
                        var2.putIfAbsent(
                           var16,
                           String.format(
                              "%s: ours %06x (kind %d), vanilla %06x in %s",
                              var16,
                              var15 & 16777215,
                              var10[0],
                              var14 & 16777215,
                              var12.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?")
                           )
                        );
                        break;
                     }
                  }
               }
            }
         }
      }

      ArrayList var18 = new ArrayList(var2.values());
      var18.add(0, var3 + " tinted state layers checked, " + var2.size() + " blocks differ");
      return var18;
   }

   public static final class NVTPGHxSct extends CZHzFHSVPq {
      private final Biome fHHVtunRSS;

      public NVTPGHxSct(Biome var1) {
         this.fHHVtunRSS = var1;
      }

      @Override
      public int getBlockTint(BlockPos var1, ColorResolver var2) {
         return var2.getColor(this.fHHVtunRSS, var1.getX(), var1.getZ());
      }
   }
}
