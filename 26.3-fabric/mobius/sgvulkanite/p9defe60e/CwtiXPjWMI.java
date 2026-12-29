package mobius.sgvulkanite.p9defe60e;

import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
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

public final class CwtiXPjWMI implements ChVQZCTouP {
   private static final int fedclpaXnT = 15;
   private final ServerLevel frWzjiCJVg;
   private final NoiseBasedChunkGenerator generator;
   private final RandomState random;
   private final BiomeSource frqHjwYXBm;
   private final Sampler sampler;
   private final int fXQhePsubv;
   private final boolean ftgKdQWDwr;

   private CwtiXPjWMI(ServerLevel var1, NoiseBasedChunkGenerator var2) {
      this.frWzjiCJVg = var1;
      this.generator = var2;
      this.random = var1.getChunkSource().randomState();
      this.frqHjwYXBm = var2.getBiomeSource();
      this.sampler = CwNwAzyQpf.mrkrzahnkA(this.random);
      this.fXQhePsubv = var2.getSeaLevel();
      this.ftgKdQWDwr = var1.dimension() == Level.END;
   }

   public static @Nullable CwtiXPjWMI tryCreate(ServerLevel var0) {
      return var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var2 && var0.dimension() != Level.NETHER
         ? new CwtiXPjWMI(var0, var2)
         : null;
   }

   @Override
   public String name() {
      return "vanilla noise (bare stone, SGVulkanite stands aside)";
   }

   @Override
   public boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
      int var4 = var1.frSateMnxE;
      int var5 = var4 >> 1;
      int var6 = var2.idFor((this.ftgKdQWDwr ? Blocks.END_STONE : Blocks.STONE).defaultBlockState());
      int var7 = var2.idFor(Blocks.DEEPSLATE.defaultBlockState());
      int var8 = var2.idFor(Blocks.WATER.defaultBlockState());

      for (int var9 = 0; var9 < 1024; var9++) {
         if (!var1.mRTSrzhtWT(var9)) {
            int var10 = var1.fHkdkoLqPE + (var9 & 31) * var4 + var5;
            int var11 = var1.frKRHudmzb + (var9 >> 5) * var4 + var5;
            int var12 = this.generator.getBaseHeight(var10, var11, Types.OCEAN_FLOOR_WG, this.frWzjiCJVg, this.random);
            if (var12 > var1.minY) {
               int var13 = Math.max(var12, this.fXQhePsubv);
               Holder var14 = this.frqHjwYXBm
                  .createResolver(this.sampler)
                  .getNoiseBiome(QuartPos.fromBlock(var10), QuartPos.fromBlock(var13), QuartPos.fromBlock(var11));
               int var15 = var3.mlqIFTRVjG(var14);
               if (this.ftgKdQWDwr) {
                  var1.mOWLyGFBsx(var9, Math.max(var1.minY, var12 - 48), var12, var6, var15, 15);
               } else {
                  boolean var16 = var12 < this.fXQhePsubv;
                  BlockState[] var17 = mZZyIKEdpB(var14, var16, ((Biome)var14.value()).coldEnoughToSnow(new BlockPos(var10, var12, var11), this.fXQhePsubv));
                  int var18 = var2.idFor(var17[0]);
                  int var19 = var2.idFor(var17[1]);
                  var1.mOWLyGFBsx(var9, var1.minY, Math.min(0, var12 - 4), var7, var15, 15);
                  var1.mOWLyGFBsx(var9, Math.max(0, var1.minY), var12 - 4, var6, var15, 15);
                  var1.mOWLyGFBsx(var9, var12 - 4, var12 - 1, var19, var15, 15);
                  var1.mOWLyGFBsx(var9, var12 - 1, var12, var18, var15, 15);
                  if (var16) {
                     var1.mOWLyGFBsx(var9, var12, this.fXQhePsubv, var8, var15, 15);
                  }
               }
            }
         }
      }

      return true;
   }

   private static BlockState[] mZZyIKEdpB(Holder<Biome> var0, boolean var1, boolean var2) {
      String var3 = var0.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("");
      if (!var1) {
         if (var3.contains("desert") || var3.contains("beach")) {
            return new BlockState[]{Blocks.SAND.defaultBlockState(), Blocks.SANDSTONE.defaultBlockState()};
         } else if (var3.contains("badlands")) {
            return new BlockState[]{Blocks.RED_SAND.defaultBlockState(), Blocks.TERRACOTTA.defaultBlockState()};
         } else if (var3.contains("mushroom")) {
            return new BlockState[]{Blocks.MYCELIUM.defaultBlockState(), Blocks.DIRT.defaultBlockState()};
         } else if (var3.contains("peaks") || var3.contains("stony")) {
            return new BlockState[]{(var2 ? Blocks.SNOW_BLOCK : Blocks.STONE).defaultBlockState(), Blocks.STONE.defaultBlockState()};
         } else {
            return var2
               ? new BlockState[]{Blocks.SNOW_BLOCK.defaultBlockState(), Blocks.DIRT.defaultBlockState()}
               : new BlockState[]{Blocks.GRASS_BLOCK.defaultBlockState(), Blocks.DIRT.defaultBlockState()};
         }
      } else {
         return !var3.contains("warm") && !var3.contains("beach")
            ? new BlockState[]{Blocks.GRAVEL.defaultBlockState(), Blocks.DIRT.defaultBlockState()}
            : new BlockState[]{Blocks.SAND.defaultBlockState(), Blocks.SAND.defaultBlockState()};
      }
   }
}
