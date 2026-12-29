package mobius.seedgen.p3e22e553;

import java.util.Arrays;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensitySamplerSet;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import org.jspecify.annotations.Nullable;

public final class CONoFhLJcr {
   private final MaterialRule fOEbPRZGmP;
   private final RandomState foLGnEZphP;
   private final NoiseGeneratorSettings settings;
   private final LevelHeightAccessor fzNKZdkfgu;
   private final RegistryAccess fiRAqGCkKM;
   private final PalettedContainerFactory fqPpiuSlSv;
   private final NoiseBasedChunkGenerator generator;
   private final BiomeResolver fSpyEtwdbT;
   private final boolean fctPlBPTmw;
   private final Sampler climate;
   private final long fWEEJsYQbz;
   private final int fQNrvGYhbx;
   private final DensityFunction fWwpzplnrY;
   private final ThreadLocal<CONoFhLJcr.NVgpdJozXs> columns = ThreadLocal.withInitial(this::newColumn);
   public static final int fZzvSTiCYF = 24;
   private static final ThreadLocal<CONoFhLJcr.NYyeqGOZKA> fOgiqJhmtj = new ThreadLocal<>();

   private CONoFhLJcr(
      LevelHeightAccessor var1,
      RegistryAccess var2,
      PalettedContainerFactory var3,
      RandomState var4,
      long var5,
      NoiseBasedChunkGenerator var7,
      @Nullable StructureManager var8
   ) {
      this.fzNKZdkfgu = var1;
      this.fiRAqGCkKM = var2;
      this.fqPpiuSlSv = var3;
      this.generator = var7;
      this.settings = (NoiseGeneratorSettings)var7.generatorSettings().value();
      this.fOEbPRZGmP = (MaterialRule)this.settings.materialRule().value();
      this.foLGnEZphP = var4;
      this.climate = CwNwAzyQpf.mrkrzahnkA(this.foLGnEZphP);
      this.fctPlBPTmw = true;
      this.fSpyEtwdbT = var7.getBiomeSource().createResolver(this.climate);
      this.fWEEJsYQbz = BiomeManager.obfuscateSeed(var5);
      this.fQNrvGYhbx = this.settings.seaLevel();
      this.fWwpzplnrY = this.foLGnEZphP.surfaceSystem().preliminarySurfaceFunction();
   }

   public static CONoFhLJcr myCEOzNUtv(ServerLevel var0, NoiseBasedChunkGenerator var1) {
      try {
         return new CONoFhLJcr(
            var0, var0.registryAccess(), var0.palettedContainerFactory(), var0.getChunkSource().randomState(), var0.getSeed(), var1, var0.structureManager()
         );
      } catch (RuntimeException | LinkageError var3) {
         SeedGenCore.LOGGER.warn("SGVK D0036 {} {}", var0.dimension().identifier(), var3.toString());
         return null;
      }
   }

   public static CONoFhLJcr mRvHuFsoCF(CeUEiMtqEF var0, NoiseBasedChunkGenerator var1) {
      try {
         NoiseGeneratorSettings var2 = (NoiseGeneratorSettings)var1.generatorSettings().value();
         return new CONoFhLJcr(
            LevelHeightAccessor.create(var2.noiseSettings().minY(), var2.noiseSettings().height()),
            var0.registries(),
            PalettedContainerFactory.create(var0.registries()),
            var0.randomState(),
            var0.seed(),
            var1,
            null
         );
      } catch (RuntimeException | LinkageError var3) {
         SeedGenCore.LOGGER.warn("SGVK D0037 {} {}", var0.dimension().identifier(), var3.toString());
         return null;
      }
   }

   public static void source(CONoFhLJcr.NYyeqGOZKA var0) {
      fOgiqJhmtj.set(var0);
   }

   public BlockState mnflbewBJH(int var1, int var2, int var3, int var4, int var5, int var6) {
      CONoFhLJcr.NVgpdJozXs var7 = this.columns.get();
      var7.mvrwENsGaw(var1, var3);
      var7.fKwKWYNVII.updateY(var4, var5, var6, var2);
      return var7.surface.tryApply(var1, var2, var3);
   }

   public int mkyGENfawt(int var1, int var2, int var3, int var4, BlockState[] var5) {
      CONoFhLJcr.NVgpdJozXs var6 = this.columns.get();
      var6.mvrwENsGaw(var1, var3);
      int var7 = 0;

      while (var7 < var5.length) {
         int var8 = var2 - var7;
         var6.fKwKWYNVII.updateY(var7 + 1, 256 - var7, var4, var8);
         BlockState var9 = var6.surface.tryApply(var1, var8, var3);
         if (var9 == null) {
            break;
         }

         var5[var7++] = var9;
      }

      return var7;
   }

   public BiomeResolver mwWjIyWaOv() {
      return this.fSpyEtwdbT;
   }

   public BiomeResolver mQoHWakiQa(Sampler var1) {
      return this.fctPlBPTmw ? this.generator.getBiomeSource().createResolver(var1) : null;
   }

   public Sampler climate() {
      return this.climate;
   }

   public Holder<Biome> msDXjOeDIZ(int var1, int var2, int var3) {
      return this.columns.get().biomes.mxJBRKqSCI(var1, var2, var3);
   }

   private CONoFhLJcr.NVgpdJozXs newColumn() {
      return new CONoFhLJcr.NVgpdJozXs();
   }

   private static final class NPuoyEAUAN implements BiomeResolver {
      private static final int foxAUNinCS = 512;
      private final BiomeResolver fZfVdqTqJn;
      private final long[] keys = new long[512];
      private final Holder<Biome>[] biomes = new Holder[512];
      CONoFhLJcr.NYyeqGOZKA source;

      NPuoyEAUAN(BiomeResolver var1) {
         this.fZfVdqTqJn = var1;
      }

      public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
         long var4 = (var1 & 4194303L) << 42 | (var3 & 4194303L) << 20 | var2 & 1048575L;
         int var6 = (int)(var4 * -7046029254386353131L >>> 55);
         Holder var7 = this.biomes[var6];
         if (var7 != null && this.keys[var6] == var4) {
            return var7;
         }

         Holder var8 = this.source != null
            ? this.source.noiseBiome(QuartPos.toBlock(var1), QuartPos.toBlock(var2), QuartPos.toBlock(var3))
            : this.fZfVdqTqJn.getNoiseBiome(var1, var2, var3);
         this.keys[var6] = var4;
         this.biomes[var6] = var8;
         return var8;
      }
   }

   private final class NVgpdJozXs {
      final CONoFhLJcr.NPuoyEAUAN fhzctHZoIu = new CONoFhLJcr.NPuoyEAUAN(CONoFhLJcr.this.fSpyEtwdbT);
      final CVrFKJqXKS biomes = new CVrFKJqXKS(this.fhzctHZoIu, CONoFhLJcr.this.fWEEJsYQbz);
      final CONoFhLJcr.NnpLCmHush fEroIJrTJw = new CONoFhLJcr.NnpLCmHush(CONoFhLJcr.this);
      final MaterialRuleContext fKwKWYNVII;
      final RuleEvaluator surface;
      private CONoFhLJcr.NYyeqGOZKA source;
      private int fZpzMqHzux;
      private int ffPgFZQsHC;

      NVgpdJozXs() {
         DensitySamplerSet var2 = var2x -> var2x == CONoFhLJcr.this.fWwpzplnrY
            ? this.fEroIJrTJw.bind(SamplerContext.EMPTY_UNCACHED)
            : CONoFhLJcr.this.foLGnEZphP.getSampler(var2x).bind(SamplerContext.EMPTY_UNCACHED);
         this.fKwKWYNVII = new MaterialRuleContext(
            CONoFhLJcr.this.foLGnEZphP.surfaceSystem(),
            CONoFhLJcr.this.foLGnEZphP,
            new DensityVolume(1, 1, 1, 0, 0, 0),
            var2,
            this.biomes::getBiome,
            new WorldGenerationContext(CONoFhLJcr.this.generator, CONoFhLJcr.this.fzNKZdkfgu),
            null
         );
         this.surface = CONoFhLJcr.this.fOEbPRZGmP.compile(this.fKwKWYNVII);
      }

      void mvrwENsGaw(int var1, int var2) {
         CONoFhLJcr.NYyeqGOZKA var3 = CONoFhLJcr.fOgiqJhmtj.get();
         this.source = var3;
         this.fZpzMqHzux = var1 & -16;
         this.ffPgFZQsHC = var2 & -16;
         this.fhzctHZoIu.source = var3;
         this.fEroIJrTJw.source = var3;
         this.fKwKWYNVII.updateXZ(var1, var2, this.mYcNJFNvwZ(var1 & 15, var2 & 15), this.mTSptzlQyE(var1 & 15, var2 & 15));
      }

      private int mYcNJFNvwZ(int var1, int var2) {
         return this.top(Math.min(var1 + 1, 15), var2) - this.top(Math.max(var1 - 1, 0), var2);
      }

      private int mTSptzlQyE(int var1, int var2) {
         return this.top(var1, Math.min(var2 + 1, 15)) - this.top(var1, Math.max(var2 - 1, 0));
      }

      private int top(int var1, int var2) {
         return this.source == null ? 0 : this.source.topBlock(this.fZpzMqHzux + var1, this.ffPgFZQsHC + var2);
      }
   }

   public interface NYyeqGOZKA {
      int topBlock(int var1, int var2);

      Holder<Biome> noiseBiome(int var1, int var2, int var3);

      int preliminarySurface(int var1, int var2);
   }

   private static final class NnpLCmHush implements DensitySampler {
      private static final int fXhUiNVVmK = 256;
      private final DensityFunction fVGKdIrufK;
      private final RandomState fQyDeklfkN;
      private final long[] keys = new long[256];
      private final int[] values = new int[256];
      CONoFhLJcr.NYyeqGOZKA source;

      NnpLCmHush(CONoFhLJcr var1) {
         this.fQyDeklfkN = var1.foLGnEZphP;
         this.fVGKdIrufK = var1.settings.aquifers().map(var0 -> var0.surfaceLevel()).orElse(null);
         Arrays.fill(this.keys, Long.MIN_VALUE);
      }

      public float sampleValue(SamplerContext var1, int var2, int var3, int var4) {
         int var5 = var2 & -16;
         int var6 = var4 & -16;
         int var7 = var2 - var5;
         int var8 = var4 - var6;
         float var9 = this.mkNyZQLsAw(var5, var6);
         float var10 = var8 == 0 ? var9 : this.mkNyZQLsAw(var5, var6 + 16);
         float var11 = var7 == 0 ? var9 : this.mkNyZQLsAw(var5 + 16, var6);
         float var12 = var7 == 0 ? var10 : (var8 == 0 ? var11 : this.mkNyZQLsAw(var5 + 16, var6 + 16));
         return CizXnjqYkI.mDUbLHJybs(var7, 0, var8, 0.0625F, 1.0F, var9, var11, 0.0F, 0.0F, var10, var12, 0.0F, 0.0F);
      }

      public void sampleVolume(SamplerContext var1, DensityBuffer var2, DensityVolume var3) {
         DensitySampler.sampleVolumeNaive(var1, var2, var3, this);
      }

      private float mkNyZQLsAw(int var1, int var2) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         int var5 = (int)(var3 * -7046029254386353131L >>> 56);
         if (this.keys[var5] == var3) {
            return this.values[var5];
         }

         int var6 = this.source != null
            ? this.source.preliminarySurface(var1, var2)
            : (this.fVGKdIrufK == null ? 0 : Mth.floor(this.fQyDeklfkN.getSampler(this.fVGKdIrufK).sampleValue(SamplerContext.EMPTY_UNCACHED, var1, 0, var2)));
         this.keys[var5] = var3;
         this.values[var5] = var6;
         return var6;
      }
   }
}
