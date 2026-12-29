package mobius.seedgen.p3e22e553;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.ChorusPlantFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class CjiHyQVZfn {
   private static final Map<Holder<Biome>, Boolean> fMdTKTtILA = new ConcurrentHashMap<>();
   private static final int fNnQxemTZX = 8;
   private static final int fvwuBcAdNS = 3;
   private static final double fybGOlBOpn = 0.5;
   private static final double fjcdlAynNt = 0.0014285714285714286;
   private static final int fipMpDHaLz = 3;
   private static final int folRkQyTKG = 9;
   private static final long fRmfOlVUFd = -7046029254386353131L;
   private static final long fOfrnBufjy = -4417276706812531889L;
   private static final long fvixnrwACm = 1609587929392839161L;
   private static final long fDALUvIdWS = 2870177450012600261L;
   private static final long fTtWawNZxD = -8796714831421723037L;
   private static final long fGeVghgXLJ = -2960836687051489901L;
   private static final long fMKOVMdXBf = -6884282663029611473L;
   private static volatile List<CmcpKDhWuF> fHZBWhBFgU = List.of();
   private static volatile CmcpKDhWuF fVhjvxaNqo;
   private static final AtomicLong fOBQIqVnwA = new AtomicLong();
   private static final AtomicLong fbQJnssHAk = new AtomicLong();
   private static final AtomicLong fcVIGcTbJI = new AtomicLong();
   private static final AtomicLong fBquLODlvA = new AtomicLong();

   static boolean mKuQRlhSwF(Holder<Biome> var0) {
      return var0 != null
         && fMdTKTtILA.computeIfAbsent(
            var0,
            var0x -> ((Biome)var0x.value())
               .getGenerationSettings()
               .features()
               .stream()
               .anyMatch(var0xx -> var0xx.stream().anyMatch(var0xxx -> ((PlacedFeature)var0xxx.value()).feature().value() instanceof ChorusPlantFeature))
         );
   }

   private CjiHyQVZfn() {
   }

   static void mkYlGjZzbB(List<CmcpKDhWuF> var0, CmcpKDhWuF var1) {
      if (!var0.isEmpty()) {
         fHZBWhBFgU = List.copyOf(var0);
      }

      if (var1 != null) {
         fVhjvxaNqo = var1;
      }
   }

   public static String mIFNSYQLRB() {
      return String.format("end features: %d cols, %d highlands, chorus %d, gateway %d", fOBQIqVnwA.get(), fbQJnssHAk.get(), fcVIGcTbJI.get(), fBquLODlvA.get());
   }

   public static boolean sample(long var0, CsHtdNXnNq var2, CEpjSsyrsg var3, int var4, int var5, CjiHyQVZfn.NVgDaNNtAz var6, boolean var7, boolean var8) {
      return sample(var0, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public static boolean sample(
      long var0, CsHtdNXnNq var2, CEpjSsyrsg var3, int var4, int var5, CjiHyQVZfn.NVgDaNNtAz var6, boolean var7, boolean var8, Holder<Biome> var9
   ) {
      var6.clear();
      if (var3.mEwHEOqxrE() && (var7 || var8)) {
         fOBQIqVnwA.incrementAndGet();
         if (var9 != null ? mKuQRlhSwF(var9) : CzAoGRkFJR.at(var2, var4, var5) == CzAoGRkFJR.HIGHLANDS) {
            fbQJnssHAk.incrementAndGet();
            return var8 && mSIGGRNENg(var0, var3, var4, var5, var6) ? true : var7 && mfvtZsdVsk(var0, var3, var4, var5, var6);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean mfvtZsdVsk(long var0, CEpjSsyrsg var2, int var3, int var4, CjiHyQVZfn.NVgDaNNtAz var5) {
      if (fHZBWhBFgU.isEmpty()) {
         return false;
      }

      int var6 = 3 + mfAFNGyhSI(fHZBWhBFgU);
      int var7 = Math.floorDiv(var3 - var6, 8);
      int var8 = Math.floorDiv(var3 + var6, 8);
      int var9 = Math.floorDiv(var4 - var6, 8);
      int var10 = Math.floorDiv(var4 + var6, 8);

      for (int var11 = var7; var11 <= var8; var11++) {
         for (int var12 = var9; var12 <= var10; var12++) {
            if (!(mgfpgbpecQ(var0, var11, var12, -7046029254386353131L) >= 0.5)) {
               int var13 = var11 * 8 + jitter(var0, var11, var12, 2870177450012600261L);
               int var14 = var12 * 8 + jitter(var0, var11, var12, -8796714831421723037L);
               CmcpKDhWuF var15 = fHZBWhBFgU.get((int)(mgfpgbpecQ(var0, var11, var12, -4417276706812531889L) * fHZBWhBFgU.size()));
               int var16 = (int)(mgfpgbpecQ(var0, var11, var12, 1609587929392839161L) * 4.0);
               CmcpKDhWuF.NoMJdZqMJx var17 = var15.mVfcbKnWiv(var16, var3 - var13, var4 - var14);
               if (var17 != null && var17.spans().length != 0) {
                  int var18 = var2.mbjzdQjdpc(var13, var14);
                  if (var18 != Integer.MIN_VALUE) {
                     var5.fjGCEcDaeo = var17;
                     var5.base = var18 + 1;
                     fcVIGcTbJI.incrementAndGet();
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean mSIGGRNENg(long var0, CEpjSsyrsg var2, int var3, int var4, CjiHyQVZfn.NVgDaNNtAz var5) {
      CmcpKDhWuF var6 = fVhjvxaNqo;
      if (var6 == null) {
         return false;
      }

      int var7 = var3 >> 4;
      int var8 = var4 >> 4;
      if (mgfpgbpecQ(var0, var7, var8, -2960836687051489901L) >= 0.0014285714285714286) {
         return false;
      }

      int var9 = (var7 << 4) + 8;
      int var10 = (var8 << 4) + 8;
      CmcpKDhWuF.NoMJdZqMJx var11 = var6.mVfcbKnWiv(0, var3 - var9, var4 - var10);
      if (var11 != null && var11.spans().length != 0) {
         int var12 = var2.mbjzdQjdpc(var9, var10);
         if (var12 == Integer.MIN_VALUE) {
            return false;
         }

         int var13 = 3 + (int)(mgfpgbpecQ(var0, var7, var8, -6884282663029611473L) * 7.0);
         var5.fjGCEcDaeo = var11;
         var5.base = var12 + 1 + var13;
         fBquLODlvA.incrementAndGet();
         return true;
      } else {
         return false;
      }
   }

   public static int mppnhzAVpa() {
      return mfAFNGyhSI(fHZBWhBFgU) + 3;
   }

   private static int mfAFNGyhSI(List<CmcpKDhWuF> var0) {
      int var1 = 0;

      for (CmcpKDhWuF var3 : var0) {
         var1 = Math.max(var1, var3.mvNbURTxcw());
      }

      return var1;
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mgfpgbpecQ(var0, var2, var3, var4) * 7.0) - 3;
   }

   private static double mgfpgbpecQ(long var0, int var2, int var3, long var4) {
      long var6 = var0 ^ var4;
      var6 ^= var2 * -7046029254386353131L;
      var6 ^= var3 * -4417276706812531889L;
      var6 ^= var6 >>> 33;
      var6 *= -49064778989728563L;
      var6 ^= var6 >>> 33;
      var6 *= -4265267296055464877L;
      var6 ^= var6 >>> 33;
      return (float)(var6 >>> 11) * 1.110223E-16F;
   }

   public static final class NVgDaNNtAz {
      public CmcpKDhWuF.NoMJdZqMJx fjGCEcDaeo;
      public int base;
      public CbYYtQCeyd.NHoXMwxlTG fBGxtVGVyc;

      void clear() {
         this.fjGCEcDaeo = null;
         this.base = 0;
         this.fBGxtVGVyc = null;
      }
   }
}
