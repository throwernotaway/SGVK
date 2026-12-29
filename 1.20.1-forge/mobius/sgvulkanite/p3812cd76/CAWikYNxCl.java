package mobius.sgvulkanite.p3812cd76;

import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;

public final class CAWikYNxCl implements CgTRNVKFMm {
   private static final int fIXGhYNTJg = 15;
   private final ServerLevel fJqrCImOXD;
   private final NoiseBasedChunkGenerator generator;
   private final RandomState fyROBcBZHC;
   private final BiomeSource fiLlfbizim;
   private final Sampler fYOztdZOqh;
   private final int fSkVcGFAtz;
   private final boolean fmkKOpKrzm;

   private CAWikYNxCl(ServerLevel var1, NoiseBasedChunkGenerator var2) {
      this.fJqrCImOXD = var1;
      this.generator = var2;
      this.fyROBcBZHC = var1.m_7726_().m_214994_();
      this.fiLlfbizim = var2.m_62218_();
      this.fYOztdZOqh = this.fyROBcBZHC.m_224579_();
      this.fSkVcGFAtz = var2.m_6337_();
      this.fmkKOpKrzm = var1.m_46472_() == Level.f_46430_;
   }

   public static @Nullable CAWikYNxCl tryCreate(ServerLevel var0) {
      return var0.m_7726_().m_8481_() instanceof NoiseBasedChunkGenerator var2 && var0.m_46472_() != Level.f_46429_ ? new CAWikYNxCl(var0, var2) : null;
   }

   @Override
   public String name() {
      return "vanilla noise (bare stone, SGVulkanite stands aside)";
   }

   @Override
   public boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
      int var4 = var1.fJYJIUJYPe;
      int var5 = var4 >> 1;
      int var6 = var2.idFor((this.fmkKOpKrzm ? Blocks.f_50259_ : Blocks.f_50069_).m_49966_());
      int var7 = var2.idFor(Blocks.f_152550_.m_49966_());
      int var8 = var2.idFor(Blocks.f_49990_.m_49966_());

      for (int var9 = 0; var9 < 1024; var9++) {
         if (!var1.mVtdYfdCBB(var9)) {
            int var10 = var1.flTmwsbifn + (var9 & 31) * var4 + var5;
            int var11 = var1.fqTsxLUCjG + (var9 >> 5) * var4 + var5;
            int var12 = this.generator.m_214096_(var10, var11, Types.OCEAN_FLOOR_WG, this.fJqrCImOXD, this.fyROBcBZHC);
            if (var12 > var1.minY) {
               int var13 = Math.max(var12, this.fSkVcGFAtz);
               Holder var14 = this.fiLlfbizim.m_203407_(QuartPos.m_175400_(var10), QuartPos.m_175400_(var13), QuartPos.m_175400_(var11), this.fYOztdZOqh);
               int var15 = var3.mxDiFndUXe(var14);
               if (this.fmkKOpKrzm) {
                  var1.mUCswTbKRc(var9, Math.max(var1.minY, var12 - 48), var12, var6, var15, 15);
               } else {
                  boolean var16 = var12 < this.fSkVcGFAtz;
                  BlockState[] var17 = maYPLIUFJx(var14, var16, ((Biome)var14.m_203334_()).m_198904_(new BlockPos(var10, var12, var11)));
                  int var18 = var2.idFor(var17[0]);
                  int var19 = var2.idFor(var17[1]);
                  var1.mUCswTbKRc(var9, var1.minY, Math.min(0, var12 - 4), var7, var15, 15);
                  var1.mUCswTbKRc(var9, Math.max(0, var1.minY), var12 - 4, var6, var15, 15);
                  var1.mUCswTbKRc(var9, var12 - 4, var12 - 1, var19, var15, 15);
                  var1.mUCswTbKRc(var9, var12 - 1, var12, var18, var15, 15);
                  if (var16) {
                     var1.mUCswTbKRc(var9, var12, this.fSkVcGFAtz, var8, var15, 15);
                  }
               }
            }
         }
      }

      return true;
   }

   private static BlockState[] maYPLIUFJx(Holder<Biome> var0, boolean var1, boolean var2) {
      String var3 = var0.m_203543_().map(var0x -> var0x.m_135782_().m_135815_()).orElse("");
      if (!var1) {
         if (var3.contains("desert") || var3.contains("beach")) {
            return new BlockState[]{Blocks.f_49992_.m_49966_(), Blocks.f_50062_.m_49966_()};
         } else if (var3.contains("badlands")) {
            return new BlockState[]{Blocks.f_49993_.m_49966_(), Blocks.f_50352_.m_49966_()};
         } else if (var3.contains("mushroom")) {
            return new BlockState[]{Blocks.f_50195_.m_49966_(), Blocks.f_50493_.m_49966_()};
         } else if (var3.contains("peaks") || var3.contains("stony")) {
            return new BlockState[]{(var2 ? Blocks.f_50127_ : Blocks.f_50069_).m_49966_(), Blocks.f_50069_.m_49966_()};
         } else {
            return var2
               ? new BlockState[]{Blocks.f_50127_.m_49966_(), Blocks.f_50493_.m_49966_()}
               : new BlockState[]{Blocks.f_50440_.m_49966_(), Blocks.f_50493_.m_49966_()};
         }
      } else {
         return !var3.contains("warm") && !var3.contains("beach")
            ? new BlockState[]{Blocks.f_49994_.m_49966_(), Blocks.f_50493_.m_49966_()}
            : new BlockState[]{Blocks.f_49992_.m_49966_(), Blocks.f_49992_.m_49966_()};
      }
   }
}
