package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CXwsssHZTx;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeManager.NoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.Aquifer.FluidStatus;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.SurfaceRules.Context;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;
import net.minecraft.world.level.levelgen.SurfaceRules.SurfaceRule;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.jspecify.annotations.Nullable;

public final class CQQxfzzEEG {
   private final RuleSource fjMgkPHzbK;
   private final RandomState fumGyWGzJz;
   private final NoiseGeneratorSettings settings;
   private final LevelHeightAccessor foVjGddPYU;
   private final RegistryAccess fliWDjGqOf;
   private final Registry<Biome> fMYVAVHoRi;
   private final NoiseBasedChunkGenerator generator;
   private final BiomeResolver fsNftCuquD;
   private final Sampler climate;
   private final long fGbWdZTBuu;
   private final int fMwhOaPspZ;
   private final DensityFunction fPoyTgioXK;
   private final ThreadLocal<CQQxfzzEEG.NEFmARiznK> columns = ThreadLocal.withInitial(this::newColumn);
   public static final int fRBtIdneHc = 24;
   private static final ThreadLocal<CQQxfzzEEG.NQZDqlxlws> fIRFDzRwhk = new ThreadLocal<>();

   private CQQxfzzEEG(
      LevelHeightAccessor var1,
      RegistryAccess var2,
      Registry<Biome> var3,
      RandomState var4,
      long var5,
      NoiseBasedChunkGenerator var7,
      @Nullable StructureManager var8
   ) {
      this.foVjGddPYU = var1;
      this.fliWDjGqOf = var2;
      this.fMYVAVHoRi = var3;
      this.generator = var7;
      this.settings = (NoiseGeneratorSettings)var7.m_224341_().m_203334_();
      this.fjMgkPHzbK = this.settings.f_188871_();
      this.fumGyWGzJz = var4;
      this.fsNftCuquD = this.resolverOf(var8);
      this.climate = CZJsdmWYOi.mfAdaGgOdd(this.fumGyWGzJz);
      this.fGbWdZTBuu = BiomeManager.m_47877_(var5);
      this.fMwhOaPspZ = this.settings.f_64444_();
      this.fPoyTgioXK = CXwsssHZTx.of(this.fumGyWGzJz.m_224578_(), this.settings.f_64439_());
   }

   public static CQQxfzzEEG mSUYmmWYVA(ServerLevel var0, NoiseBasedChunkGenerator var1) {
      try {
         return new CQQxfzzEEG(
            var0, var0.m_9598_(), var0.m_9598_().m_175515_(Registries.f_256952_), var0.m_7726_().m_214994_(), var0.m_7328_(), var1, var0.m_215010_()
         );
      } catch (RuntimeException | LinkageError var3) {
         SeedGenCore.LOGGER.warn("SGVK D0035 {} {}", var0.m_46472_().m_135782_(), var3.toString());
         return null;
      }
   }

   public static CQQxfzzEEG mSDBhxaFPF(CpPlackNGF var0, NoiseBasedChunkGenerator var1) {
      try {
         NoiseGeneratorSettings var2 = (NoiseGeneratorSettings)var1.m_224341_().m_203334_();
         return new CQQxfzzEEG(
            LevelHeightAccessor.m_186487_(var2.f_64439_().f_158688_(), var2.f_64439_().f_64508_()),
            var0.registries(),
            var0.registries().m_175515_(Registries.f_256952_),
            var0.randomState(),
            var0.seed(),
            var1,
            null
         );
      } catch (RuntimeException | LinkageError var3) {
         SeedGenCore.LOGGER.warn("SGVK D0036 {} {}", var0.dimension().m_135782_(), var3.toString());
         return null;
      }
   }

   private BiomeResolver resolverOf(@Nullable StructureManager var1) {
      try {
         CQQxfzzEEG.NvLaHffhxE var2 = new CQQxfzzEEG.NvLaHffhxE(this);
         CompletableFuture var3 = this.generator.m_213908_(Util.m_183991_(), this.fumGyWGzJz, Blender.m_190153_(), var1, var2);
         var3.join();
         return (BiomeResolver)(var2.resolver != null ? var2.resolver : this.generator.m_62218_());
      } catch (RuntimeException var4) {
         if (var1 != null) {
            throw var4;
         }

         SeedGenCore.LOGGER.info("SGVK D0037 {}", var4.toString());
         return this.generator.m_62218_();
      }
   }

   public static void source(CQQxfzzEEG.NQZDqlxlws var0) {
      fIRFDzRwhk.set(var0);
   }

   public BlockState mgyggvSUmo(int var1, int var2, int var3, int var4, int var5, int var6) {
      CQQxfzzEEG.NEFmARiznK var7 = this.columns.get();
      var7.mgZjhRszow(var1, var3);
      var7.fVGeiWXEeT.m_189576_(var4, var5, var6, var1, var2, var3);
      return var7.surface.m_183550_(var1, var2, var3);
   }

   public int mDDAawgbdR(int var1, int var2, int var3, int var4, BlockState[] var5) {
      CQQxfzzEEG.NEFmARiznK var6 = this.columns.get();
      var6.mgZjhRszow(var1, var3);
      int var7 = 0;

      while (var7 < var5.length) {
         int var8 = var2 - var7;
         var6.fVGeiWXEeT.m_189576_(var7 + 1, 256 - var7, var4, var1, var8, var3);
         BlockState var9 = var6.surface.m_183550_(var1, var8, var3);
         if (var9 == null) {
            break;
         }

         var5[var7++] = var9;
      }

      return var7;
   }

   public BiomeResolver mrgDiaHSEH() {
      return this.fsNftCuquD;
   }

   public Sampler climate() {
      return this.climate;
   }

   public Holder<Biome> mpXQXRuZYU(int var1, int var2, int var3) {
      return this.columns.get().biomes.mSSOnmlUql(var1, var2, var3);
   }

   private CQQxfzzEEG.NEFmARiznK newColumn() {
      return new CQQxfzzEEG.NEFmARiznK();
   }

   private static final class NCuAXCDnMV implements NoiseBiomeSource {
      private static final int fWOYCsPeLY = 512;
      private final BiomeResolver fXLTWtHREP;
      private final Sampler climate;
      private final long[] keys = new long[512];
      private final Holder<Biome>[] biomes = new Holder[512];
      CQQxfzzEEG.NQZDqlxlws source;

      NCuAXCDnMV(BiomeResolver var1, Sampler var2) {
         this.fXLTWtHREP = var1;
         this.climate = var2;
      }

      public Holder<Biome> m_203495_(int var1, int var2, int var3) {
         long var4 = (var1 & 4194303L) << 42 | (var3 & 4194303L) << 20 | var2 & 1048575L;
         int var6 = (int)(var4 * -7046029254386353131L >>> 55);
         Holder var7 = this.biomes[var6];
         if (var7 != null && this.keys[var6] == var4) {
            return var7;
         }

         Holder var8 = this.source != null
            ? this.source.noiseBiome(QuartPos.m_175402_(var1), QuartPos.m_175402_(var2), QuartPos.m_175402_(var3))
            : this.fXLTWtHREP.m_203407_(var1, var2, var3, this.climate);
         this.keys[var6] = var4;
         this.biomes[var6] = var8;
         return var8;
      }
   }

   private final class NEFmARiznK {
      final CQQxfzzEEG.NlJtPCUuoo fWhqGTeUSU = new CQQxfzzEEG.NlJtPCUuoo(CQQxfzzEEG.this);
      final CQQxfzzEEG.NRWUDIGFnV noise = new CQQxfzzEEG.NRWUDIGFnV(CQQxfzzEEG.this);
      final CQQxfzzEEG.NCuAXCDnMV fmjbSnVfsK = new CQQxfzzEEG.NCuAXCDnMV(CQQxfzzEEG.this.fsNftCuquD, CQQxfzzEEG.this.climate);
      final CzYqXsuMFk biomes = new CzYqXsuMFk(this.fmjbSnVfsK, CQQxfzzEEG.this.fGbWdZTBuu);
      final Context fVGeiWXEeT = new Context(
         CQQxfzzEEG.this.fumGyWGzJz.m_224580_(),
         CQQxfzzEEG.this.fumGyWGzJz,
         this.fWhqGTeUSU,
         this.noise,
         this.biomes::getBiome,
         CQQxfzzEEG.this.fliWDjGqOf.m_175515_(Registries.f_256952_),
         new WorldGenerationContext(CQQxfzzEEG.this.generator, CQQxfzzEEG.this.foVjGddPYU)
      );
      final SurfaceRule surface = (SurfaceRule)CQQxfzzEEG.this.fjMgkPHzbK.apply(this.fVGeiWXEeT);

      NEFmARiznK() {
      }

      void mgZjhRszow(int var1, int var2) {
         CQQxfzzEEG.NQZDqlxlws var3 = CQQxfzzEEG.fIRFDzRwhk.get();
         this.fWhqGTeUSU.at(var1, var2, var3);
         this.fmjbSnVfsK.source = var3;
         this.noise.source = var3;
         this.noise.columnX = var1;
         this.noise.columnZ = var2;
         if (this.noise.skipped) {
            this.fVGeiWXEeT.f_198278_ = Long.MAX_VALUE;
            this.noise.skipped = false;
         }

         this.fVGeiWXEeT.m_189569_(var1, var2);
      }
   }

   public interface NQZDqlxlws {
      int topBlock(int var1, int var2);

      Holder<Biome> noiseBiome(int var1, int var2, int var3);

      int preliminarySurface(int var1, int var2);
   }

   private static final class NRWUDIGFnV extends NoiseChunk {
      private static final int ftMzncBTtt = 256;
      private final DensityFunction fLtiwYWaSr;
      private final long[] keys = new long[256];
      private final int[] values = new int[256];
      CQQxfzzEEG.NQZDqlxlws source;
      int columnX;
      int columnZ;
      boolean skipped;

      NRWUDIGFnV(CQQxfzzEEG var1) {
         super(
            16 / var1.settings.f_64439_().m_189213_(),
            var1.fumGyWGzJz,
            0,
            0,
            var1.settings.f_64439_().m_224530_(var1.foVjGddPYU),
            BeardifierMarker.INSTANCE,
            var1.settings,
            (var1x, var2, var3) -> new FluidStatus(var1.fMwhOaPspZ, var1.settings.f_64441_()),
            Blender.m_190153_()
         );
         this.fLtiwYWaSr = var1.fPoyTgioXK;
         Arrays.fill(this.keys, Long.MIN_VALUE);
      }

      public int m_198256_(int var1, int var2) {
         if (this.keys == null) {
            return super.m_198256_(var1, var2);
         }

         if (((this.columnX & 15) != 0 || var1 != this.columnX + 16) && ((this.columnZ & 15) != 0 || var2 != this.columnZ + 16)) {
            int var3 = QuartPos.m_175402_(QuartPos.m_175400_(var1));
            int var4 = QuartPos.m_175402_(QuartPos.m_175400_(var2));
            long var5 = (long)var3 << 32 | var4 & 4294967295L;
            int var7 = (int)(var5 * -7046029254386353131L >>> 56);
            if (this.keys[var7] == var5) {
               return this.values[var7];
            }

            int var8 = this.source != null
               ? this.source.preliminarySurface(var3, var4)
               : Mth.m_14107_(this.fLtiwYWaSr.m_207386_(new SinglePointContext(var3, 0, var4)));
            this.keys[var7] = var5;
            this.values[var7] = var8;
            return var8;
         } else {
            this.skipped = true;
            return 0;
         }
      }
   }

   private static final class NlJtPCUuoo extends ProtoChunk {
      private int ftWFEDDgra;
      private int flfulKmxfS;
      private CQQxfzzEEG.NQZDqlxlws fMafofJAzL;

      NlJtPCUuoo(CQQxfzzEEG var1) {
         super(new ChunkPos(0, 0), UpgradeData.f_63320_, var1.foVjGddPYU, var1.fMYVAVHoRi, null);
      }

      void at(int var1, int var2, CQQxfzzEEG.NQZDqlxlws var3) {
         this.ftWFEDDgra = var1 & -16;
         this.flfulKmxfS = var2 & -16;
         this.fMafofJAzL = var3;
      }

      public int m_5885_(Types var1, int var2, int var3) {
         return this.fMafofJAzL == null ? 0 : this.fMafofJAzL.topBlock(this.ftWFEDDgra + (var2 & 15), this.flfulKmxfS + (var3 & 15));
      }
   }

   private static final class NvLaHffhxE extends ProtoChunk {
      private final CQQxfzzEEG fcLRxcjrIL;
      BiomeResolver resolver;

      NvLaHffhxE(CQQxfzzEEG var1) {
         super(new ChunkPos(0, 0), UpgradeData.f_63320_, var1.foVjGddPYU, var1.fMYVAVHoRi, null);
         this.fcLRxcjrIL = var1;
      }

      public NoiseChunk m_223012_(Function<ChunkAccess, NoiseChunk> var1) {
         return NoiseChunk.m_224352_(
            this,
            this.fcLRxcjrIL.fumGyWGzJz,
            BeardifierMarker.INSTANCE,
            this.fcLRxcjrIL.settings,
            (FluidPicker)this.fcLRxcjrIL.generator.f_188607_.get(),
            Blender.m_190153_()
         );
      }

      public void m_183442_(BiomeResolver var1, Sampler var2) {
         this.resolver = var1;
      }
   }
}
