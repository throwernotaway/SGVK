package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.FeatureSorter.StepFeatureData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class CskULpKKIo {
   private static final int fsSeZtQqdN = 16384;
   private static final CmcpKDhWuF fgZKeGiVTI = null;
   static final boolean fsQpTZzPiw = !"false".equals(System.getProperty("seedgen.cavecut"));
   static final boolean fHIwDfMsRI = !"false".equals(System.getProperty("seedgen.shareground"));
   private static final int fSFEgGuSZt = 24;
   static final boolean fBwFuNRDxk = !"false".equals(System.getProperty("seedgen.insidestructures"));

   private CskULpKKIo() {
   }

   static int muFQUrjGWv(CsHtdNXnNq var0, int var1, int var2, int var3) {
      int var4 = var3;
      int var5 = Math.max(var0.minY(), var3 - 24);

      while (var4 > var5 && !var0.mAzSghQgtN(var1, var4, var2)) {
         var4--;
      }

      return var4 > var5 ? var4 : var3;
   }

   static CnYqTtyctg.NqfOJIFrPA terrain(CsHtdNXnNq var0, int var1) {
      return new CskULpKKIo.NlNaHwdUwE(var0, var1, false, null, false);
   }

   static CnYqTtyctg.NqfOJIFrPA terrain(CsHtdNXnNq var0, int var1, CskULpKKIo.NIUbAamgIj var2) {
      return terrain(var0, var1, false, var2);
   }

   static CnYqTtyctg.NqfOJIFrPA terrain(CsHtdNXnNq var0, int var1, boolean var2, CskULpKKIo.NIUbAamgIj var3) {
      return terrain(var0, var1, var2, var3, true);
   }

   static CnYqTtyctg.NqfOJIFrPA mBhTibGjTS(CsHtdNXnNq var0, int var1, BlockState var2) {
      CskULpKKIo.NlNaHwdUwE var3 = new CskULpKKIo.NlNaHwdUwE(var0, var1, false, null, false);
      var3.fAlTSwjreE = true;
      var3.fJedODikop = var2;
      return var3;
   }

   static CnYqTtyctg.NqfOJIFrPA terrain(CsHtdNXnNq var0, int var1, boolean var2, CskULpKKIo.NIUbAamgIj var3, boolean var4) {
      return new CskULpKKIo.NlNaHwdUwE(var0, var1, var2, var3, var4);
   }

   public static CskULpKKIo.NxYEqxajNf read(CeUEiMtqEF var0, ChunkGenerator var1, Iterable<Holder<Biome>> var2, int var3, int var4, int var5, boolean var6) {
      int var7 = 0;

      for (Holder var9 : var2) {
         var7 += CygqBurAyQ.paintingFor(var9).size();
      }

      if (var7 == 0) {
         return null;
      }

      SeedGenCore.LOGGER.info("SGVK D0059 {} {}", var7, var0.dimensionName());
      CskULpKKIo.NxYEqxajNf var10 = new CskULpKKIo.NxYEqxajNf(CnYqTtyctg.NIENYyMsQF.of(var1, var3, var4, var0), var5, var3, var0.seed(), var6);
      var10.fDHeMPHobc = mfyTEifMBY(var1, var2);
      return var10;
   }

   private static Map<PlacedFeature, int[]> mfyTEifMBY(ChunkGenerator var0, Iterable<Holder<Biome>> var1) {
      List var2 = CNhGsBuggU.featuresPerStep(var0);
      IdentityHashMap var3 = new IdentityHashMap();
      if (var2 == null) {
         return var3;
      }

      for (Holder var5 : var1) {
         List var6 = ((Biome)var5.value()).getGenerationSettings().features();

         for (Holder var8 : CygqBurAyQ.paintingFor(var5)) {
            if (!var3.containsKey(var8.value())) {
               for (int var9 = 0; var9 < var6.size() && var9 < var2.size(); var9++) {
                  if (((HolderSet)var6.get(var9)).contains(var8)) {
                     int var10 = ((StepFeatureData)var2.get(var9)).indexMapping().applyAsInt((PlacedFeature)var8.value());
                     if (var10 >= 0) {
                        var3.put((PlacedFeature)var8.value(), new int[]{var9, var10});
                     }
                     break;
                  }
               }
            }
         }
      }

      return var3;
   }

   static final class NIUbAamgIj {
      private static final int fYtiiNQBfg = 1048576;
      private final long[] furwRWRukj = new long[1048576];
      volatile CUYnAqPJML fluxdnGcVa;
      final CmdfOdOidF ffPphIeHKP = new CmdfOdOidF();

      private static int mtMgXNDHMR(int var0, int var1) {
         return (int)(HashCommon.mix(var0 * 31L + var1) & 1048575L);
      }

      int get(int var1, int var2) {
         int var3 = this.ffPphIeHKP.get(var1, var2);
         if (var3 != Integer.MIN_VALUE) {
            return var3;
         }

         long var4 = this.furwRWRukj[mtMgXNDHMR(var1, var2)];
         long var6 = (long)(var1 & 67108863) << 38 | (long)(var2 & 67108863) << 12;
         return var4 != 0L && (var4 & -4096L) == var6 ? (int)(var4 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mfUOiaJQXE(int var1, int var2, int var3) {
         this.furwRWRukj[mtMgXNDHMR(var1, var2)] = (long)(var1 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var3 + 2048 & 4095;
      }
   }

   private static final class NlNaHwdUwE implements CnYqTtyctg.NqfOJIFrPA {
      private static final BlockState fqpCwEpQve = Blocks.STONE.defaultBlockState();
      private static final BlockState faRZPasgFJ = Blocks.WATER.defaultBlockState();
      private static final BlockState AIR = Blocks.AIR.defaultBlockState();
      private final CsHtdNXnNq sampler;
      private final int fPWARcqZLY;
      private final boolean fFPyBGcXrL;
      private static final int fFLspjyelx = 65536;
      private final Long2IntOpenHashMap fjVknbRYMW = new Long2IntOpenHashMap();
      private final Long2IntOpenHashMap fHRrivNIVz = new Long2IntOpenHashMap();
      private final CskULpKKIo.NIUbAamgIj fvzONBWbrx;
      private final boolean fcXvDgGrTt;
      private boolean fAlTSwjreE;
      private BlockState fJedODikop;
      private int fPQihXmRuN = Integer.MIN_VALUE;
      private int fJQTtDplps;
      private int fFDvcrMSKe;
      private static final BlockState fLDzXXbhye = Blocks.LAVA.defaultBlockState();
      private final Long2IntOpenHashMap fnAdJCPemk = new Long2IntOpenHashMap();

      NlNaHwdUwE(CsHtdNXnNq var1, int var2, boolean var3, CskULpKKIo.NIUbAamgIj var4, boolean var5) {
         this.fnAdJCPemk.defaultReturnValue(Integer.MIN_VALUE);
         this.fvzONBWbrx = var4;
         this.fcXvDgGrTt = var5;
         this.sampler = var1;
         this.fPWARcqZLY = var2;
         this.fFPyBGcXrL = var3;
         this.fjVknbRYMW.defaultReturnValue(Integer.MIN_VALUE);
      }

      private int meBeLzegSW(int var1, int var2) {
         if (var1 == this.fPQihXmRuN && var2 == this.fJQTtDplps) {
            return this.fFDvcrMSKe;
         }

         this.fPQihXmRuN = var1;
         this.fJQTtDplps = var2;
         return this.fFDvcrMSKe = this.mXIXmohjIy(var1, var2);
      }

      private int mXIXmohjIy(int var1, int var2) {
         long var3 = BlockPos.asLong(var1, 0, var2);
         int var5 = this.fjVknbRYMW.get(var3);
         if (var5 != Integer.MIN_VALUE) {
            return var5;
         }

         int var6;
         if (this.fFPyBGcXrL) {
            var6 = this.sampler.mtNgKRcndE(var1, var2);
         } else if (this.fvzONBWbrx != null) {
            var6 = this.fvzONBWbrx.get(var1, var2);
            if (var6 == Integer.MIN_VALUE) {
               var6 = this.sampler.mYDNvUxeWR(var1, var2, CClxoHvmmM.STANDARD, 1);
               this.fvzONBWbrx.mfUOiaJQXE(var1, var2, var6);
            }
         } else {
            var6 = this.sampler.mYDNvUxeWR(var1, var2, CClxoHvmmM.STANDARD, 1);
         }

         if (!this.fFPyBGcXrL) {
            if (CskULpKKIo.fsQpTZzPiw && this.fcXvDgGrTt) {
               var6 = CskULpKKIo.muFQUrjGWv(this.sampler, var1, var2, var6);
            }

            CUYnAqPJML var7 = this.fvzONBWbrx != null && this.fcXvDgGrTt ? this.fvzONBWbrx.fluxdnGcVa : null;
            if (var7 != null) {
               int var8 = var7.mnBLwjiLXD(var1, var2, var6);
               if (var8 < var6) {
                  if (this.fHRrivNIVz.size() >= 65536) {
                     this.fHRrivNIVz.clear();
                  }

                  this.fHRrivNIVz.put(var3, var6);
               }

               var6 = var8;
            }
         }

         if (this.fjVknbRYMW.size() >= 65536) {
            this.fjVknbRYMW.clear();
         }

         this.fjVknbRYMW.put(var3, var6);
         return var6;
      }

      @Override
      public int beforeCarvers(int var1, int var2) {
         long var3 = BlockPos.asLong(var1, 0, var2);
         this.meBeLzegSW(var1, var2);
         return this.fHRrivNIVz.containsKey(var3) ? this.fHRrivNIVz.get(var3) : Integer.MIN_VALUE;
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         if (this.fFPyBGcXrL) {
            return this.sampler.mAzSghQgtN(var1, var2, var3) ? fqpCwEpQve : AIR;
         }

         if (!this.fAlTSwjreE) {
            if (var2 <= this.meBeLzegSW(var1, var3)) {
               return fqpCwEpQve;
            } else {
               return var2 < this.waterTop(var1, var3) ? faRZPasgFJ : AIR;
            }
         } else {
            return this.sampler.mAzSghQgtN(var1, var2, var3) ? fqpCwEpQve : (var2 < this.fPWARcqZLY && this.fJedODikop != null ? this.fJedODikop : AIR);
         }
      }

      @Override
      public int airFrom(int var1, int var2) {
         return this.fFPyBGcXrL ? Integer.MAX_VALUE : Math.max(this.meBeLzegSW(var1, var2) + 1, this.waterTop(var1, var2));
      }

      private boolean mXfXxgqZpA(int var1, int var2, int var3) {
         CUYnAqPJML var4 = this.fvzONBWbrx == null ? null : this.fvzONBWbrx.fluxdnGcVa;
         int[] var5 = var4 == null ? null : var4.mnrHETXeGz(var1, var3);
         if (var5 != null) {
            for (byte var6 = 0; var6 < var5.length; var6 += 2) {
               if (var5[var6] <= var2 && var2 < var5[var6 + 1]) {
                  return true;
               }
            }
         }

         return false;
      }

      @Override
      public BlockState caveUnder(int var1, int var2, int var3) {
         if (!this.fcXvDgGrTt || this.fFPyBGcXrL) {
            return null;
         } else if (this.sampler.mAzSghQgtN(var1, var2, var3) && !this.mXfXxgqZpA(var1, var2, var3)) {
            return null;
         } else {
            int var4 = this.sampler.msUZMFIWmF(var1, var2, var3);
            if (var4 == Integer.MAX_VALUE) {
               return null;
            } else {
               return var4 == Integer.MIN_VALUE ? AIR : ((var4 & 1) == 1 ? fLDzXXbhye : faRZPasgFJ);
            }
         }
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         int var4 = this.meBeLzegSW(var2, var3) + 1;

         return switch (var1) {
            case OCEAN_FLOOR, OCEAN_FLOOR_WG -> var4;
            default -> Math.max(var4, this.waterTop(var2, var3));
         };
      }

      @Override
      public int waterTop(int var1, int var2) {
         int var3 = this.meBeLzegSW(var1, var2);
         if (!this.fFPyBGcXrL && var3 + 1 < this.fPWARcqZLY) {
            long var4 = BlockPos.asLong(var1, 0, var2);
            int var6 = this.fnAdJCPemk.get(var4);
            if (var6 != Integer.MIN_VALUE) {
               return var6;
            }

            int var7 = this.sampler.mybcbdvZZf(var1, var3, var2, this.sampler.mcTLXXrWRF(var1, this.fPWARcqZLY, var2));
            if (this.fnAdJCPemk.size() >= 65536) {
               this.fnAdJCPemk.clear();
            }

            this.fnAdJCPemk.put(var4, var7);
            return var7;
         } else {
            return this.fPWARcqZLY;
         }
      }
   }

   public static final class NxYEqxajNf {
      private final CnYqTtyctg.NIENYyMsQF world;
      private final int fVsWWSavjz;
      private final int minY;
      private final long seed;
      private final ConcurrentHashMap<Long, Optional<CmcpKDhWuF>> fVXKuGpxTb = new ConcurrentHashMap<>();
      private final Object fGmsvxZXsS = new Object();
      private CskULpKKIo.NIUbAamgIj feEGYJjKzP = new CskULpKKIo.NIUbAamgIj();
      private static final boolean feQsrDVngB = "all".equalsIgnoreCase(System.getProperty("seedgen.paintLock", ""));
      private final boolean fgmYwLMsBM;
      private static final AtomicLong faYGqldHen = new AtomicLong();
      private static final AtomicLong fBaVJNRMGL = new AtomicLong();
      private static final AtomicLong fXtsNtdCLB = new AtomicLong();
      private static final long fPmMmyUCGL = 4096L;
      private static final boolean fqFaZMgkTs = Boolean.getBoolean("seedgen.paintProbe");
      private Map<PlacedFeature, int[]> fDHeMPHobc = Map.of();
      private final ThreadLocal<CskULpKKIo.NxYEqxajNf.NFknssCxWO> ground = new ThreadLocal<>();
      private static final boolean fDfTfTwYtH = Boolean.getBoolean("seedgen.paintmarkers");

      void mpkoTrPWua(CskULpKKIo.NIUbAamgIj var1) {
         if (CskULpKKIo.fHIwDfMsRI) {
            this.feEGYJjKzP = var1;
         }
      }

      private CskULpKKIo.NxYEqxajNf.NFknssCxWO muTiOKmUVe(CsHtdNXnNq var1) {
         CskULpKKIo.NxYEqxajNf.NFknssCxWO var2 = this.ground.get();
         if (var2 == null || var2.sampler() != var1) {
            Function var3 = CNhGsBuggU.biomesAsTheGameAsks(var1, this.seed);
            var2 = new CskULpKKIo.NxYEqxajNf.NFknssCxWO(
               var1,
               new CNhGsBuggU.NkXbmjTFVg(
                  new CskULpKKIo.NlNaHwdUwE(var1, this.fVsWWSavjz, false, this.feEGYJjKzP, false), var1, new CZlnhblvMF(), this.seed, this.fVsWWSavjz, var3
               ),
               var3
            );
            this.ground.set(var2);
         }

         return var2;
      }

      NxYEqxajNf(CnYqTtyctg.NIENYyMsQF var1, int var2, int var3, long var4, boolean var6) {
         this.world = var1;
         this.fgmYwLMsBM = var6;
         this.fVsWWSavjz = var2;
         this.minY = var3;
         this.seed = var4;
      }

      CmcpKDhWuF moKIHoRGep(CsHtdNXnNq var1, int var2, int var3) {
         return this.mpOXvSKrRe(var1, var2, var3, false);
      }

      CmcpKDhWuF mpOXvSKrRe(CsHtdNXnNq var1, int var2, int var3, boolean var4) {
         long var5 = (long)var2 << 32 | var3 & 4294967295L;
         Optional var7 = this.fVXKuGpxTb.get(var5);
         if (var7 != null) {
            return var7.orElse(CskULpKKIo.fgZKeGiVTI);
         }

         Holder var8 = this.mEzoFGOTNS(var1, var2, var3);
         List var9 = var8 == null ? List.of() : CygqBurAyQ.paintingFor(var8);
         if (!var4 || var9.isEmpty() || !feQsrDVngB && !CygqBurAyQ.paintingIsAMods(var8)) {
            if (var9.isEmpty()) {
               this.msafnOsotN(var5, Optional.empty());
               mpHToeezIj(false);
               return CskULpKKIo.fgZKeGiVTI;
            }

            if (!feQsrDVngB && !CygqBurAyQ.paintingIsAMods(var8)) {
               var7 = Optional.ofNullable(this.mBCgRSkedG(var1, var9, var2, var3));
               this.msafnOsotN(var5, var7);
               mpHToeezIj(false);
               return var7.orElse(CskULpKKIo.fgZKeGiVTI);
            }

            synchronized (this.fGmsvxZXsS) {
               var7 = this.fVXKuGpxTb.get(var5);
               if (var7 == null) {
                  var7 = Optional.ofNullable(this.mXfOGaiCxe(var1, var9, var2, var3));
                  this.msafnOsotN(var5, var7);
               }

               mpHToeezIj(true);
            }

            return var7.orElse(CskULpKKIo.fgZKeGiVTI);
         } else {
            return CskULpKKIo.fgZKeGiVTI;
         }
      }

      private Holder<Biome> mEzoFGOTNS(CsHtdNXnNq var1, int var2, int var3) {
         int var4 = (var2 << 4) + 8;
         int var5 = (var3 << 4) + 8;
         int var6 = this.fgmYwLMsBM
            ? Math.max(var1.mtNgKRcndE(var4, var5), this.minY)
            : Math.max(var1.mYDNvUxeWR(var4, var5, CClxoHvmmM.STANDARD, 1), this.fVsWWSavjz);
         return var1.mcTLXXrWRF(var4, var6, var5);
      }

      private static void mpHToeezIj(boolean var0) {
         if (fqFaZMgkTs) {
            if (var0) {
               fBaVJNRMGL.incrementAndGet();
            }

            long var1 = faYGqldHen.incrementAndGet();
            long var3 = fXtsNtdCLB.get();
            if (var3 == 0L) {
               fXtsNtdCLB.compareAndSet(0L, System.nanoTime());
            } else if (var1 % 4096L == 0L) {
               long var5 = System.nanoTime();
               double var7 = Math.max(1.0E-9, (var5 - var3) / 1.0E9);
               fXtsNtdCLB.set(var5);
               SeedGenCore.LOGGER
                  .info(
                     "[paint] {} chunks asked, {} painted one at a time ({}%), {} a second just now",
                     new Object[]{var1, fBaVJNRMGL.get(), Math.round(100.0 * fBaVJNRMGL.get() / var1), Math.round(4096.0 / var7)}
                  );
            }
         }
      }

      private void msafnOsotN(long var1, Optional<CmcpKDhWuF> var3) {
         if (this.fVXKuGpxTb.size() >= 16384) {
            this.fVXKuGpxTb.clear();
         }

         this.fVXKuGpxTb.put(var1, var3);
      }

      private CmcpKDhWuF mBCgRSkedG(CsHtdNXnNq var1, List<Holder<PlacedFeature>> var2, int var3, int var4) {
         if (this.fgmYwLMsBM) {
            return this.mXfOGaiCxe(var1, var2, var3, var4);
         }

         int[][] var5 = new int[var2.size()][];

         for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = this.fDHeMPHobc.get(((Holder)var2.get(var6)).value());
         }

         CskULpKKIo.NxYEqxajNf.NFknssCxWO var7 = this.muTiOKmUVe(var1);
         return this.msNmOMezcp(
            CnYqTtyctg.paint(var2, var5, this.maoGpvmCpq(var1, var7.terrain()), this.world, var7.biomes(), this.seed, var3, var4), var3, var4
         );
      }

      private CmcpKDhWuF msNmOMezcp(CnYqTtyctg.NqMSAOpRZx var1, int var2, int var3) {
         if (var1.isEmpty()) {
            return CskULpKKIo.fgZKeGiVTI;
         }

         ArrayList var4 = new ArrayList(var1.positions().size());

         for (BlockPos var6 : var1.positions()) {
            var4.add(new BlockPos(var6.getX() - (var2 << 4), var6.getY() - this.minY, var6.getZ() - (var3 << 4)));
         }

         return CmcpKDhWuF.mbXAOBsxSz("painted chunk", var4, var1.states());
      }

      private CnYqTtyctg.NqfOJIFrPA maoGpvmCpq(CsHtdNXnNq var1, CnYqTtyctg.NqfOJIFrPA var2) {
         CsxmmRYPJh var3 = CsxmmRYPJh.active;
         return fDfTfTwYtH && var3 != null && !this.fgmYwLMsBM ? var3.under(var2, var1) : var2;
      }

      private CmcpKDhWuF mXfOGaiCxe(CsHtdNXnNq var1, List<Holder<PlacedFeature>> var2, int var3, int var4) {
         CnYqTtyctg.NqMSAOpRZx var5 = CnYqTtyctg.paint(
            var2,
            this.maoGpvmCpq(var1, new CskULpKKIo.NlNaHwdUwE(var1, this.fVsWWSavjz, this.fgmYwLMsBM, this.fgmYwLMsBM ? null : this.feEGYJjKzP, false)),
            this.world,
            var1x -> var1.mcTLXXrWRF(var1x.getX(), var1x.getY(), var1x.getZ()),
            this.seed,
            var3,
            var4
         );
         if (var5.isEmpty()) {
            return CskULpKKIo.fgZKeGiVTI;
         }

         ArrayList var6 = new ArrayList(var5.positions().size());

         for (BlockPos var8 : var5.positions()) {
            var6.add(new BlockPos(var8.getX() - (var3 << 4), var8.getY() - this.minY, var8.getZ() - (var4 << 4)));
         }

         return CmcpKDhWuF.mbXAOBsxSz("painted chunk", var6, var5.states());
      }

      private record NFknssCxWO(CsHtdNXnNq sampler, CnYqTtyctg.NqfOJIFrPA terrain, Function<BlockPos, Holder<Biome>> biomes) {
      }
   }
}
