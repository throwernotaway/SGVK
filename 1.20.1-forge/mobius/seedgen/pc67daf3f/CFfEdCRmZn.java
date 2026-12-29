package mobius.seedgen.pc67daf3f;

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
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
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

public final class CFfEdCRmZn {
   private static final int fKqleGHTOT = 16384;
   private static final CMlVTAbKUC fycSBdNsDY = null;
   static final boolean fINZjUFMph = !"false".equals(System.getProperty("seedgen.cavecut"));
   static final boolean fcbAbUZMWa = !"false".equals(System.getProperty("seedgen.shareground"));
   private static final int fMkIgXklqO = 24;
   static final boolean fZuStLqJEq = !"false".equals(System.getProperty("seedgen.insidestructures"));

   private CFfEdCRmZn() {
   }

   static int mJBmigdQHS(CHGMGBDNqn var0, int var1, int var2, int var3) {
      int var4 = var3;
      int var5 = Math.max(var0.minY(), var3 - 24);

      while (var4 > var5 && !var0.mwDwlsQVPm(var1, var4, var2)) {
         var4--;
      }

      return var4 > var5 ? var4 : var3;
   }

   static CnXxypmTFe.NiUZMBcBMl terrain(CHGMGBDNqn var0, int var1) {
      return new CFfEdCRmZn.NUjqfPHIvu(var0, var1, false, null, false);
   }

   static CnXxypmTFe.NiUZMBcBMl terrain(CHGMGBDNqn var0, int var1, CFfEdCRmZn.NbefvdfSnT var2) {
      return terrain(var0, var1, false, var2);
   }

   static CnXxypmTFe.NiUZMBcBMl terrain(CHGMGBDNqn var0, int var1, boolean var2, CFfEdCRmZn.NbefvdfSnT var3) {
      return terrain(var0, var1, var2, var3, true);
   }

   static CnXxypmTFe.NiUZMBcBMl mtUBFXacRz(CHGMGBDNqn var0, int var1, BlockState var2) {
      CFfEdCRmZn.NUjqfPHIvu var3 = new CFfEdCRmZn.NUjqfPHIvu(var0, var1, false, null, false);
      var3.fppJXfMjGE = true;
      var3.fMuvhmwipo = var2;
      return var3;
   }

   static CnXxypmTFe.NiUZMBcBMl terrain(CHGMGBDNqn var0, int var1, boolean var2, CFfEdCRmZn.NbefvdfSnT var3, boolean var4) {
      return new CFfEdCRmZn.NUjqfPHIvu(var0, var1, var2, var3, var4);
   }

   public static CFfEdCRmZn.NhBXfQqNfM read(CpPlackNGF var0, ChunkGenerator var1, Iterable<Holder<Biome>> var2, int var3, int var4, int var5, boolean var6) {
      int var7 = 0;

      for (Holder var9 : var2) {
         var7 += CrTqrOLcrt.paintingFor(var9).size();
      }

      if (var7 == 0) {
         return null;
      }

      SeedGenCore.LOGGER.info("SGVK D0058 {} {}", var7, var0.dimensionName());
      CFfEdCRmZn.NhBXfQqNfM var10 = new CFfEdCRmZn.NhBXfQqNfM(CnXxypmTFe.NkTivPtgyD.of(var1, var3, var4, var0), var5, var3, var0.seed(), var6);
      var10.fuyrgdxjmb = mxiTehyFoK(var1, var2);
      return var10;
   }

   private static Map<PlacedFeature, int[]> mxiTehyFoK(ChunkGenerator var0, Iterable<Holder<Biome>> var1) {
      List var2 = CqJHARWxaT.featuresPerStep(var0);
      IdentityHashMap var3 = new IdentityHashMap();
      if (var2 == null) {
         return var3;
      }

      for (Holder var5 : var1) {
         List var6 = ((Biome)var5.m_203334_()).m_47536_().m_47818_();

         for (Holder var8 : CrTqrOLcrt.paintingFor(var5)) {
            if (!var3.containsKey(var8.m_203334_())) {
               for (int var9 = 0; var9 < var6.size() && var9 < var2.size(); var9++) {
                  if (((HolderSet)var6.get(var9)).m_203333_(var8)) {
                     int var10 = ((StepFeatureData)var2.get(var9)).f_220625_().applyAsInt((PlacedFeature)var8.m_203334_());
                     if (var10 >= 0) {
                        var3.put((PlacedFeature)var8.m_203334_(), new int[]{var9, var10});
                     }
                     break;
                  }
               }
            }
         }
      }

      return var3;
   }

   private static final class NUjqfPHIvu implements CnXxypmTFe.NiUZMBcBMl {
      private static final BlockState fVTnRKzQRa = Blocks.f_50069_.m_49966_();
      private static final BlockState fRceZhUakf = Blocks.f_49990_.m_49966_();
      private static final BlockState AIR = Blocks.f_50016_.m_49966_();
      private final CHGMGBDNqn fRSWANhwVD;
      private final int fILRvAybfO;
      private final boolean fPJCQQhOof;
      private static final int fhedhSwuof = 65536;
      private final Long2IntOpenHashMap fHjlanakZD = new Long2IntOpenHashMap();
      private final Long2IntOpenHashMap fjLziEQneQ = new Long2IntOpenHashMap();
      private final CFfEdCRmZn.NbefvdfSnT fINbZScxSj;
      private final boolean fjhWTqNMIx;
      private boolean fppJXfMjGE;
      private BlockState fMuvhmwipo;
      private int fvyfjwkoNJ = Integer.MIN_VALUE;
      private int fNBBWrDtFE;
      private int fiRNMlNvQv;
      private static final BlockState fHIIJNZurb = Blocks.f_49991_.m_49966_();
      private final Long2IntOpenHashMap fxzkOUACzl = new Long2IntOpenHashMap();

      NUjqfPHIvu(CHGMGBDNqn var1, int var2, boolean var3, CFfEdCRmZn.NbefvdfSnT var4, boolean var5) {
         this.fxzkOUACzl.defaultReturnValue(Integer.MIN_VALUE);
         this.fINbZScxSj = var4;
         this.fjhWTqNMIx = var5;
         this.fRSWANhwVD = var1;
         this.fILRvAybfO = var2;
         this.fPJCQQhOof = var3;
         this.fHjlanakZD.defaultReturnValue(Integer.MIN_VALUE);
      }

      private int malyXwQYjG(int var1, int var2) {
         if (var1 == this.fvyfjwkoNJ && var2 == this.fNBBWrDtFE) {
            return this.fiRNMlNvQv;
         }

         this.fvyfjwkoNJ = var1;
         this.fNBBWrDtFE = var2;
         return this.fiRNMlNvQv = this.mXMhpXxVai(var1, var2);
      }

      private int mXMhpXxVai(int var1, int var2) {
         long var3 = BlockPos.m_121882_(var1, 0, var2);
         int var5 = this.fHjlanakZD.get(var3);
         if (var5 != Integer.MIN_VALUE) {
            return var5;
         }

         int var6;
         if (this.fPJCQQhOof) {
            var6 = this.fRSWANhwVD.mlGqtPQjGx(var1, var2);
         } else if (this.fINbZScxSj != null) {
            var6 = this.fINbZScxSj.get(var1, var2);
            if (var6 == Integer.MIN_VALUE) {
               var6 = this.fRSWANhwVD.mLcUiNhgwD(var1, var2, CdxjPhsaIm.STANDARD, 1);
               this.fINbZScxSj.mvxLmrCcEr(var1, var2, var6);
            }
         } else {
            var6 = this.fRSWANhwVD.mLcUiNhgwD(var1, var2, CdxjPhsaIm.STANDARD, 1);
         }

         if (!this.fPJCQQhOof) {
            if (CFfEdCRmZn.fINZjUFMph && this.fjhWTqNMIx) {
               var6 = CFfEdCRmZn.mJBmigdQHS(this.fRSWANhwVD, var1, var2, var6);
            }

            CnYSdEHGUl var7 = this.fINbZScxSj != null && this.fjhWTqNMIx ? this.fINbZScxSj.fIJMTpljwk : null;
            if (var7 != null) {
               int var8 = var7.mOaUVixYny(var1, var2, var6);
               if (var8 < var6) {
                  if (this.fjLziEQneQ.size() >= 65536) {
                     this.fjLziEQneQ.clear();
                  }

                  this.fjLziEQneQ.put(var3, var6);
               }

               var6 = var8;
            }
         }

         if (this.fHjlanakZD.size() >= 65536) {
            this.fHjlanakZD.clear();
         }

         this.fHjlanakZD.put(var3, var6);
         return var6;
      }

      @Override
      public int beforeCarvers(int var1, int var2) {
         long var3 = BlockPos.m_121882_(var1, 0, var2);
         this.malyXwQYjG(var1, var2);
         return this.fjLziEQneQ.containsKey(var3) ? this.fjLziEQneQ.get(var3) : Integer.MIN_VALUE;
      }

      @Override
      public BlockState at(int var1, int var2, int var3) {
         if (this.fPJCQQhOof) {
            return this.fRSWANhwVD.mwDwlsQVPm(var1, var2, var3) ? fVTnRKzQRa : AIR;
         }

         if (!this.fppJXfMjGE) {
            if (var2 <= this.malyXwQYjG(var1, var3)) {
               return fVTnRKzQRa;
            } else {
               return var2 < this.waterTop(var1, var3) ? fRceZhUakf : AIR;
            }
         } else {
            return this.fRSWANhwVD.mwDwlsQVPm(var1, var2, var3) ? fVTnRKzQRa : (var2 < this.fILRvAybfO && this.fMuvhmwipo != null ? this.fMuvhmwipo : AIR);
         }
      }

      @Override
      public int airFrom(int var1, int var2) {
         return this.fPJCQQhOof ? Integer.MAX_VALUE : Math.max(this.malyXwQYjG(var1, var2) + 1, this.waterTop(var1, var2));
      }

      private boolean mNpgOrekmy(int var1, int var2, int var3) {
         CnYSdEHGUl var4 = this.fINbZScxSj == null ? null : this.fINbZScxSj.fIJMTpljwk;
         int[] var5 = var4 == null ? null : var4.mtHCAeZIZY(var1, var3);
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
         if (!this.fjhWTqNMIx || this.fPJCQQhOof) {
            return null;
         } else if (this.fRSWANhwVD.mwDwlsQVPm(var1, var2, var3) && !this.mNpgOrekmy(var1, var2, var3)) {
            return null;
         } else {
            int var4 = this.fRSWANhwVD.mJtJnLOsBY(var1, var2, var3);
            if (var4 == Integer.MAX_VALUE) {
               return null;
            } else {
               return var4 == Integer.MIN_VALUE ? AIR : ((var4 & 1) == 1 ? fHIIJNZurb : fRceZhUakf);
            }
         }
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         int var4 = this.malyXwQYjG(var2, var3) + 1;

         return switch (var1) {
            case OCEAN_FLOOR, OCEAN_FLOOR_WG -> var4;
            default -> Math.max(var4, this.waterTop(var2, var3));
         };
      }

      @Override
      public int waterTop(int var1, int var2) {
         int var3 = this.malyXwQYjG(var1, var2);
         if (!this.fPJCQQhOof && var3 + 1 < this.fILRvAybfO) {
            long var4 = BlockPos.m_121882_(var1, 0, var2);
            int var6 = this.fxzkOUACzl.get(var4);
            if (var6 != Integer.MIN_VALUE) {
               return var6;
            }

            int var7 = this.fRSWANhwVD.mgXVSiwPNQ(var1, var3, var2, this.fRSWANhwVD.mDcWuJDTvg(var1, this.fILRvAybfO, var2));
            if (this.fxzkOUACzl.size() >= 65536) {
               this.fxzkOUACzl.clear();
            }

            this.fxzkOUACzl.put(var4, var7);
            return var7;
         } else {
            return this.fILRvAybfO;
         }
      }
   }

   static final class NbefvdfSnT {
      private static final int fozfOEVocK = 1048576;
      private final long[] fdIgJWAyNB = new long[1048576];
      volatile CnYSdEHGUl fIJMTpljwk;
      final CNlDyhkdGq fYmtdZYHHY = new CNlDyhkdGq();

      private static int mzHajbHSfk(int var0, int var1) {
         return (int)(HashCommon.mix(var0 * 31L + var1) & 1048575L);
      }

      int get(int var1, int var2) {
         int var3 = this.fYmtdZYHHY.get(var1, var2);
         if (var3 != Integer.MIN_VALUE) {
            return var3;
         }

         long var4 = this.fdIgJWAyNB[mzHajbHSfk(var1, var2)];
         long var6 = (long)(var1 & 67108863) << 38 | (long)(var2 & 67108863) << 12;
         return var4 != 0L && (var4 & -4096L) == var6 ? (int)(var4 & 4095L) - 2048 : Integer.MIN_VALUE;
      }

      void mvxLmrCcEr(int var1, int var2, int var3) {
         this.fdIgJWAyNB[mzHajbHSfk(var1, var2)] = (long)(var1 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var3 + 2048 & 4095;
      }
   }

   public static final class NhBXfQqNfM {
      private final CnXxypmTFe.NkTivPtgyD world;
      private final int fQhOjRgodL;
      private final int minY;
      private final long seed;
      private final ConcurrentHashMap<Long, Optional<CMlVTAbKUC>> frrxCfYUgZ = new ConcurrentHashMap<>();
      private final Object fIKNrPcdba = new Object();
      private CFfEdCRmZn.NbefvdfSnT fUEsFBmjzo = new CFfEdCRmZn.NbefvdfSnT();
      private static final boolean fkbuvISgwy = "all".equalsIgnoreCase(System.getProperty("seedgen.paintLock", ""));
      private final boolean fRKdjIjDTb;
      private static final AtomicLong fwJkSlNnIz = new AtomicLong();
      private static final AtomicLong fDIIfIEDtc = new AtomicLong();
      private static final AtomicLong fqdoBDCyQR = new AtomicLong();
      private static final long fmEpAloKwP = 4096L;
      private static final boolean feQkRIdcpm = Boolean.getBoolean("seedgen.paintProbe");
      private Map<PlacedFeature, int[]> fuyrgdxjmb = Map.of();
      private final ThreadLocal<CFfEdCRmZn.NhBXfQqNfM.NUzTVAZWRV> ground = new ThreadLocal<>();

      void mIUSWmgxQj(CFfEdCRmZn.NbefvdfSnT var1) {
         if (CFfEdCRmZn.fcbAbUZMWa) {
            this.fUEsFBmjzo = var1;
         }
      }

      private CFfEdCRmZn.NhBXfQqNfM.NUzTVAZWRV mOmItuCkFx(CHGMGBDNqn var1) {
         CFfEdCRmZn.NhBXfQqNfM.NUzTVAZWRV var2 = this.ground.get();
         if (var2 == null || var2.sampler() != var1) {
            Function var3 = CqJHARWxaT.biomesAsTheGameAsks(var1, this.seed);
            var2 = new CFfEdCRmZn.NhBXfQqNfM.NUzTVAZWRV(
               var1,
               new CqJHARWxaT.NYVnvmrqJx(
                  new CFfEdCRmZn.NUjqfPHIvu(var1, this.fQhOjRgodL, false, this.fUEsFBmjzo, false), var1, new COOcuACjjM(), this.seed, this.fQhOjRgodL, var3
               ),
               var3
            );
            this.ground.set(var2);
         }

         return var2;
      }

      NhBXfQqNfM(CnXxypmTFe.NkTivPtgyD var1, int var2, int var3, long var4, boolean var6) {
         this.world = var1;
         this.fRKdjIjDTb = var6;
         this.fQhOjRgodL = var2;
         this.minY = var3;
         this.seed = var4;
      }

      CMlVTAbKUC mlbvPwCCgf(CHGMGBDNqn var1, int var2, int var3) {
         return this.mPSezJpPZs(var1, var2, var3, false);
      }

      CMlVTAbKUC mPSezJpPZs(CHGMGBDNqn var1, int var2, int var3, boolean var4) {
         long var5 = (long)var2 << 32 | var3 & 4294967295L;
         Optional var7 = this.frrxCfYUgZ.get(var5);
         if (var7 != null) {
            return var7.orElse(CFfEdCRmZn.fycSBdNsDY);
         }

         Holder var8 = this.mNhJSbfzDG(var1, var2, var3);
         List var9 = var8 == null ? List.of() : CrTqrOLcrt.paintingFor(var8);
         if (!var4 || var9.isEmpty() || !fkbuvISgwy && !CrTqrOLcrt.paintingIsAMods(var8)) {
            if (var9.isEmpty()) {
               this.mhbzrjuJaR(var5, Optional.empty());
               mxAehNRnej(false);
               return CFfEdCRmZn.fycSBdNsDY;
            }

            if (!fkbuvISgwy && !CrTqrOLcrt.paintingIsAMods(var8)) {
               var7 = Optional.ofNullable(this.mVdfGkXZZN(var1, var9, var2, var3));
               this.mhbzrjuJaR(var5, var7);
               mxAehNRnej(false);
               return var7.orElse(CFfEdCRmZn.fycSBdNsDY);
            }

            synchronized (this.fIKNrPcdba) {
               var7 = this.frrxCfYUgZ.get(var5);
               if (var7 == null) {
                  var7 = Optional.ofNullable(this.mKowORBPqk(var1, var9, var2, var3));
                  this.mhbzrjuJaR(var5, var7);
               }

               mxAehNRnej(true);
            }

            return var7.orElse(CFfEdCRmZn.fycSBdNsDY);
         } else {
            return CFfEdCRmZn.fycSBdNsDY;
         }
      }

      private Holder<Biome> mNhJSbfzDG(CHGMGBDNqn var1, int var2, int var3) {
         int var4 = (var2 << 4) + 8;
         int var5 = (var3 << 4) + 8;
         int var6 = this.fRKdjIjDTb
            ? Math.max(var1.mlGqtPQjGx(var4, var5), this.minY)
            : Math.max(var1.mLcUiNhgwD(var4, var5, CdxjPhsaIm.STANDARD, 1), this.fQhOjRgodL);
         return var1.mDcWuJDTvg(var4, var6, var5);
      }

      private static void mxAehNRnej(boolean var0) {
         if (feQkRIdcpm) {
            if (var0) {
               fDIIfIEDtc.incrementAndGet();
            }

            long var1 = fwJkSlNnIz.incrementAndGet();
            long var3 = fqdoBDCyQR.get();
            if (var3 == 0L) {
               fqdoBDCyQR.compareAndSet(0L, System.nanoTime());
            } else if (var1 % 4096L == 0L) {
               long var5 = System.nanoTime();
               double var7 = Math.max(1.0E-9, (var5 - var3) / 1.0E9);
               fqdoBDCyQR.set(var5);
               SeedGenCore.LOGGER
                  .info(
                     "[paint] {} chunks asked, {} painted one at a time ({}%), {} a second just now",
                     new Object[]{var1, fDIIfIEDtc.get(), Math.round(100.0 * fDIIfIEDtc.get() / var1), Math.round(4096.0 / var7)}
                  );
            }
         }
      }

      private void mhbzrjuJaR(long var1, Optional<CMlVTAbKUC> var3) {
         if (this.frrxCfYUgZ.size() >= 16384) {
            this.frrxCfYUgZ.clear();
         }

         this.frrxCfYUgZ.put(var1, var3);
      }

      private CMlVTAbKUC mVdfGkXZZN(CHGMGBDNqn var1, List<Holder<PlacedFeature>> var2, int var3, int var4) {
         if (this.fRKdjIjDTb) {
            return this.mKowORBPqk(var1, var2, var3, var4);
         }

         int[][] var5 = new int[var2.size()][];

         for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = this.fuyrgdxjmb.get(((Holder)var2.get(var6)).m_203334_());
         }

         CFfEdCRmZn.NhBXfQqNfM.NUzTVAZWRV var7 = this.mOmItuCkFx(var1);
         return this.mZVBUTSiwT(CnXxypmTFe.paint(var2, var5, var7.terrain(), this.world, var7.biomes(), this.seed, var3, var4), var3, var4);
      }

      private CMlVTAbKUC mZVBUTSiwT(CnXxypmTFe.NsuxRlWsva var1, int var2, int var3) {
         if (var1.isEmpty()) {
            return CFfEdCRmZn.fycSBdNsDY;
         }

         ArrayList var4 = new ArrayList(var1.positions().size());

         for (BlockPos var6 : var1.positions()) {
            var4.add(new BlockPos(var6.m_123341_() - (var2 << 4), var6.m_123342_() - this.minY, var6.m_123343_() - (var3 << 4)));
         }

         return CMlVTAbKUC.mGBRPpPAUz("painted chunk", var4, var1.states());
      }

      private CMlVTAbKUC mKowORBPqk(CHGMGBDNqn var1, List<Holder<PlacedFeature>> var2, int var3, int var4) {
         CnXxypmTFe.NsuxRlWsva var5 = CnXxypmTFe.paint(
            var2,
            new CFfEdCRmZn.NUjqfPHIvu(var1, this.fQhOjRgodL, this.fRKdjIjDTb, this.fRKdjIjDTb ? null : this.fUEsFBmjzo, false),
            this.world,
            var1x -> var1.mDcWuJDTvg(var1x.m_123341_(), var1x.m_123342_(), var1x.m_123343_()),
            this.seed,
            var3,
            var4
         );
         if (var5.isEmpty()) {
            return CFfEdCRmZn.fycSBdNsDY;
         }

         ArrayList var6 = new ArrayList(var5.positions().size());

         for (BlockPos var8 : var5.positions()) {
            var6.add(new BlockPos(var8.m_123341_() - (var3 << 4), var8.m_123342_() - this.minY, var8.m_123343_() - (var4 << 4)));
         }

         return CMlVTAbKUC.mGBRPpPAUz("painted chunk", var6, var5.states());
      }

      private record NUzTVAZWRV(CHGMGBDNqn sampler, CnXxypmTFe.NiUZMBcBMl terrain, Function<BlockPos, Holder<Biome>> biomes) {
      }
   }
}
