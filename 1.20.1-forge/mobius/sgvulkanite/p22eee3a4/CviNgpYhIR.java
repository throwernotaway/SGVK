package mobius.sgvulkanite.p22eee3a4;

import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class CviNgpYhIR {
   private CviNgpYhIR() {
   }

   public static List<String> run(BlockColors var0, Iterable<Holder<Biome>> var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      int var3 = 0;

      for (Block var5 : BuiltInRegistries.f_256975_) {
         UnmodifiableIterator var6 = var5.m_49965_().m_61056_().iterator();

         while (var6.hasNext()) {
            BlockState var7 = (BlockState)var6.next();

            for (int var8 = 0; var8 < 4; var8++) {
               int[] var9 = CBegIwFgHg.classify(var0, var7, var8);
               if (var9[0] != 0) {
                  var3++;

                  for (Holder var11 : var1) {
                     Biome var12 = (Biome)var11.m_203334_();

                     int var13;
                     try {
                        var13 = var0.m_92577_(var7, new CviNgpYhIR.NshJSwOzES(var12), BlockPos.f_121853_, var8);
                     } catch (RuntimeException var16) {
                        var13 = var0.m_92577_(var7, null, null, var8);
                     }
                     int var14 = switch (var9[0]) {
                        case 1 -> var12.m_47464_(0.0, 0.0);
                        case 2 -> var12.m_47542_();
                        case 3 -> var12.m_47542_();
                        case 4 -> var12.m_47560_();
                        case 5 -> var9[1];
                        case 6 -> Cikeqxiaas.mBLGGtnBpg(var9[1], var11);
                        default -> -1;
                     };
                     if ((var14 & 16777215) != (var13 & 16777215)) {
                        String var15 = BuiltInRegistries.f_256975_.m_7981_(var5) + " layer " + var8;
                        var2.putIfAbsent(
                           var15,
                           String.format(
                              "%s: ours %06x (kind %d), vanilla %06x in %s",
                              var15,
                              var14 & 16777215,
                              var9[0],
                              var13 & 16777215,
                              var11.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("?")
                           )
                        );
                        break;
                     }
                  }
               }
            }
         }
      }

      ArrayList var17 = new ArrayList(var2.values());
      var17.add(0, var3 + " tinted state layers checked, " + var2.size() + " blocks differ");
      return var17;
   }

   private static final class NshJSwOzES extends CBegIwFgHg {
      private final Biome foUvLlIMVM;

      NshJSwOzES(Biome var1) {
         this.foUvLlIMVM = var1;
      }

      @Override
      public int m_6171_(BlockPos var1, ColorResolver var2) {
         return var2.m_130045_(this.foUvLlIMVM, var1.m_123341_(), var1.m_123343_());
      }
   }
}
