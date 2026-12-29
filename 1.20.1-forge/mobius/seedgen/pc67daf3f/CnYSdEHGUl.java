package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.Aquifer.FluidStatus;
import net.minecraft.world.level.levelgen.GenerationStep.Carving;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;

final class CnYSdEHGUl {
   static final boolean fiiRddPmiu = !"false".equals(System.getProperty("seedgen.carved"));
   private static final int fybobhfMlI = 8;
   static final int fxZGCZudfy = 40;
   private final NoiseBasedChunkGenerator generator;
   private final LevelHeightAccessor height;
   private final RegistryAccess fSLXJuMBoD;
   private final RandomState froyQODPlz;
   private final Registry<Biome> fvReboEKqJ;
   private final long seed;
   private final int fugQzaHlpj;
   private final CnYSdEHGUl.NKWjVXwvSy fXsuGkAoYD = new CnYSdEHGUl.NKWjVXwvSy(1024);
   private final CnYSdEHGUl.NvmHAhexat fPNhKrIthn = new CnYSdEHGUl.NvmHAhexat(1024);
   private final AtomicReferenceArray<List<Holder<ConfiguredWorldCarver<?>>>> fAMUeOSZyB = new AtomicReferenceArray<>(Carving.values().length);
   private volatile boolean[] fxQeULjbcC = new boolean[Carving.values().length];
   private final Long2ObjectLinkedOpenHashMap<Holder<Biome>> sources = new Long2ObjectLinkedOpenHashMap();
   private final CnYSdEHGUl.NONFGcnaBt[] fCGufLEGAm = new CnYSdEHGUl.NONFGcnaBt[4096];

   private CnYSdEHGUl(NoiseBasedChunkGenerator var1, CnXxypmTFe.NkTivPtgyD var2) {
      this.generator = var1;
      this.height = (LevelHeightAccessor)(var2.level() != null ? var2.level() : LevelHeightAccessor.m_186487_(var2.minY(), var2.height()));
      this.fSLXJuMBoD = var2.registries();
      this.froyQODPlz = var2.randomState();
      this.fvReboEKqJ = var2.registries().m_175515_(Registries.f_256952_);
      this.seed = var2.seed();
      this.fugQzaHlpj = var1.m_6337_();
   }

   static CnYSdEHGUl mepoaxIyjG(CnXxypmTFe.NkTivPtgyD var0) {
      return var0.registries() != null && var0.randomState() != null && var0.generator() instanceof NoiseBasedChunkGenerator var1
         ? new CnYSdEHGUl(var1, var0)
         : null;
   }

   int mOaUVixYny(int var1, int var2, int var3) {
      CarvingMask var4 = this.mgXRQZZYFk(var1 >> 4, var2 >> 4);
      if (var4 == null) {
         return var3;
      }

      int var5 = var3;
      int var6 = var3 - 40;

      while (var5 > var6 && var4.m_187594_(var1 & 15, var5, var2 & 15)) {
         var5--;
      }

      return var5;
   }

   CarvingMask mrZiBtdMHg(int var1, int var2) {
      return this.mgXRQZZYFk(var1, var2);
   }

   int[] mtHCAeZIZY(int var1, int var2) {
      long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
      int[][] var5 = this.fPNhKrIthn.get(var3);
      if (var5 == null) {
         CarvingMask var6 = this.mgXRQZZYFk(var1 >> 4, var2 >> 4);
         if (var6 == null) {
            return null;
         }

         var5 = new int[256][];
         int var7 = this.height.m_141937_();
         int var8 = this.height.m_151558_() - 1;
         int[] var9 = new int[64];

         for (int var10 = 0; var10 < 256; var10++) {
            int var11 = 0;

            for (int var12 = var7; var12 < var8 && var11 + 2 <= var9.length; var12++) {
               if (var6.m_187594_(var10 & 15, var12, var10 >> 4)) {
                  int var13 = var12;

                  while (var12 < var8 && var6.m_187594_(var10 & 15, var12, var10 >> 4)) {
                     var12++;
                  }

                  var9[var11++] = var13;
                  var9[var11++] = var12;
               }
            }

            var5[var10] = Arrays.copyOf(var9, var11);
         }

         this.fPNhKrIthn.mLMgmGUPLA(var3, var5);
      }

      return var5[(var2 & 15) << 4 | var1 & 15];
   }

   private CarvingMask mgXRQZZYFk(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      CarvingMask var5 = this.fXsuGkAoYD.get(var3);
      if (var5 != null) {
         return var5;
      }

      CarvingMask var6;
      try {
         var6 = this.mrkpWhAQXh(var1, var2);
      } catch (RuntimeException | LinkageError var8) {
         var6 = null;
      }

      if (var6 != null) {
         this.fXsuGkAoYD.miqkJsZmTQ(var3, var6);
      }

      return var6;
   }

   private CarvingMask mrkpWhAQXh(int var1, int var2) {
      ProtoChunk var3 = new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.f_63320_, this.height, this.fvReboEKqJ, null);
      CarvingMask var4 = var3.m_183613_(Carving.AIR);
      CarvingContext var5 = new CarvingContext(
         this.generator, this.fSLXJuMBoD, this.height, null, this.froyQODPlz, ((NoiseGeneratorSettings)this.generator.m_224341_().m_203334_()).f_188871_()
      );
      FluidStatus var6 = new FluidStatus(this.fugQzaHlpj, Blocks.f_49990_.m_49966_());
      Aquifer var7 = Aquifer.m_188374_((var1x, var2x, var3x) -> var6);
      WorldgenRandom var8 = new WorldgenRandom(new LegacyRandomSource(0L));

      for (int var9 = -8; var9 <= 8; var9++) {
         for (int var10 = -8; var10 <= 8; var10++) {
            int var11 = var1 + var9;
            int var12 = var2 + var10;
            Function var13 = var3x -> this.mTqFTZbPGr(var11, var12);
            ChunkPos var14 = new ChunkPos(var11, var12);

            for (Carving var18 : Carving.values()) {
               int var19 = 0;
               List var20 = this.mVOHXlbygx(var18);

               for (Holder var23 : var20 != null ? var20 : ((Biome)this.mTqFTZbPGr(var11, var12).m_203334_()).m_47536_().m_204187_(var18)) {
                  ConfiguredWorldCarver var24 = (ConfiguredWorldCarver)var23.m_203334_();
                  var8.m_190068_(this.seed + var19, var11, var12);
                  if (var24.m_224896_(var8)) {
                     var24.m_224898_(var5, var3, var13, var8, var7, var14, var4);
                  }

                  var19++;
               }
            }
         }
      }

      return var4;
   }

   void mZflfeWVjQ(ProtoChunk var1) {
      FluidStatus var2 = new FluidStatus(this.fugQzaHlpj, ((NoiseGeneratorSettings)this.generator.m_224341_().m_203334_()).f_64441_());
      this.miwnzsbYbj(var1, null, Aquifer.m_188374_((var1x, var2x, var3) -> var2), null);
   }

   void miwnzsbYbj(ProtoChunk var1, NoiseChunk var2, Aquifer var3, Function<BlockPos, Holder<Biome>> var4) {
      int var5 = var1.m_7697_().f_45578_;
      int var6 = var1.m_7697_().f_45579_;
      CarvingContext var7 = new CarvingContext(
         this.generator, this.fSLXJuMBoD, this.height, var2, this.froyQODPlz, ((NoiseGeneratorSettings)this.generator.m_224341_().m_203334_()).f_188871_()
      );
      WorldgenRandom var8 = new WorldgenRandom(new LegacyRandomSource(0L));

      for (Carving var12 : Carving.values()) {
         CarvingMask var13 = var1.m_183613_(var12);

         for (int var14 = -8; var14 <= 8; var14++) {
            for (int var15 = -8; var15 <= 8; var15++) {
               int var16 = var5 + var14;
               int var17 = var6 + var15;
               ChunkPos var18 = new ChunkPos(var16, var17);
               int var19 = 0;
               List var20 = this.mVOHXlbygx(var12);

               for (Holder var23 : var20 != null ? var20 : ((Biome)this.mTqFTZbPGr(var16, var17).m_203334_()).m_47536_().m_204187_(var12)) {
                  ConfiguredWorldCarver var24 = (ConfiguredWorldCarver)var23.m_203334_();
                  var8.m_190068_(this.seed + var19, var16, var17);
                  if (var24.m_224896_(var8)) {
                     var24.m_224898_(var7, var1, var4 != null ? var4 : var3x -> this.mTqFTZbPGr(var16, var17), var8, var3, var18, var13);
                  }

                  var19++;
               }
            }
         }
      }
   }

   private List<Holder<ConfiguredWorldCarver<?>>> mVOHXlbygx(Carving var1) {
      int var2 = var1.ordinal();
      if (!this.fxQeULjbcC[var2]) {
         ArrayList var3 = null;
         boolean var4 = false;

         for (Holder var6 : this.generator.m_62218_().m_207840_()) {
            ArrayList var7 = new ArrayList();
            ((Biome)var6.m_203334_()).m_47536_().m_204187_(var1).forEach(var7::add);
            if (var3 == null) {
               var3 = var7;
            } else if (!var3.equals(var7)) {
               var4 = true;
               break;
            }
         }

         this.fAMUeOSZyB.set(var2, !var4 && var3 != null ? List.copyOf(var3) : null);
         boolean[] var8 = (boolean[])this.fxQeULjbcC.clone();
         var8[var2] = true;
         this.fxQeULjbcC = var8;
      }

      return this.fAMUeOSZyB.get(var2);
   }

   private static int mEGrqNbXcQ(long var0, int var2) {
      long var3 = var0 * -7046029254386353131L;
      return (int)(var3 >>> 40) & var2;
   }

   private Holder<Biome> mTqFTZbPGr(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      int var5 = mEGrqNbXcQ(var3, 4095);
      CnYSdEHGUl.NONFGcnaBt var6 = this.fCGufLEGAm[var5];
      if (var6 != null && var6.key == var3) {
         return var6.value;
      }

      Holder var7 = this.mJivUarZHQ(var1, var2, var3);
      this.fCGufLEGAm[var5] = new CnYSdEHGUl.NONFGcnaBt(var3, var7);
      return var7;
   }

   private Holder<Biome> mJivUarZHQ(int var1, int var2, long var3) {
      synchronized (this.sources) {
         Holder var6 = (Holder)this.sources.getAndMoveToLast(var3);
         if (var6 != null) {
            return var6;
         }
      }

      Holder var11 = this.generator.m_62218_().m_203407_(QuartPos.m_175400_(var1 << 4), 0, QuartPos.m_175400_(var2 << 4), this.froyQODPlz.m_224579_());
      synchronized (this.sources) {
         this.sources.putAndMoveToLast(var3, var11);

         while (this.sources.size() > 65536) {
            this.sources.removeFirst();
         }

         return var11;
      }
   }

   private static final class NKWjVXwvSy {
      private final Long2ObjectLinkedOpenHashMap<CarvingMask> fVAVcdBqLS = new Long2ObjectLinkedOpenHashMap();
      private final int fcZjlAgdtS;

      NKWjVXwvSy(int var1) {
         this.fcZjlAgdtS = var1;
      }

      synchronized CarvingMask get(long var1) {
         return (CarvingMask)this.fVAVcdBqLS.getAndMoveToLast(var1);
      }

      synchronized void miqkJsZmTQ(long var1, CarvingMask var3) {
         this.fVAVcdBqLS.putAndMoveToLast(var1, var3);

         while (this.fVAVcdBqLS.size() > this.fcZjlAgdtS) {
            this.fVAVcdBqLS.removeFirst();
         }
      }
   }

   private record NONFGcnaBt(long key, Holder<Biome> value) {
   }

   private static final class NvmHAhexat {
      private final Long2ObjectLinkedOpenHashMap<int[][]> feKulIpbkd = new Long2ObjectLinkedOpenHashMap();
      private final int fencUhJisw;
      private final CnYSdEHGUl.NvmHAhexat.NVGWixXIlP[] fHayMYVRBk = new CnYSdEHGUl.NvmHAhexat.NVGWixXIlP[2048];

      NvmHAhexat(int var1) {
         this.fencUhJisw = var1;
      }

      int[][] get(long var1) {
         int var3 = CnYSdEHGUl.mEGrqNbXcQ(var1, 2047);
         CnYSdEHGUl.NvmHAhexat.NVGWixXIlP var4 = this.fHayMYVRBk[var3];
         if (var4 != null && var4.key == var1) {
            return var4.value;
         }

         int[][] var5;
         synchronized (this) {
            var5 = (int[][])this.feKulIpbkd.getAndMoveToLast(var1);
         }

         if (var5 != null) {
            this.fHayMYVRBk[var3] = new CnYSdEHGUl.NvmHAhexat.NVGWixXIlP(var1, var5);
         }

         return var5;
      }

      void mLMgmGUPLA(long var1, int[][] var3) {
         synchronized (this) {
            this.feKulIpbkd.putAndMoveToLast(var1, var3);

            while (this.feKulIpbkd.size() > this.fencUhJisw) {
               this.feKulIpbkd.removeFirst();
            }
         }

         this.fHayMYVRBk[CnYSdEHGUl.mEGrqNbXcQ(var1, 2047)] = new CnYSdEHGUl.NvmHAhexat.NVGWixXIlP(var1, var3);
      }

      private record NVGWixXIlP(long key, int[][] value) {
      }
   }
}
