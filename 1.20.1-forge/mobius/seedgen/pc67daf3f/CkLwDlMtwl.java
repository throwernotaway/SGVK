package mobius.seedgen.pc67daf3f;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class CkLwDlMtwl {
   private static final Map<Holder<Biome>, Boolean> fpwqLNezMp = new ConcurrentHashMap<>();
   private static final int flddxTHzxx = 8;
   private static final int fasAoOmCun = 3;
   private static final double ftXTJuUbst = 0.5;
   private static final double fLpSsTBrCk = 0.0014285714285714286;
   private static final int fqKbwkdEcM = 3;
   private static final int fUrnEgfUwf = 9;
   private static final long fQLlmMtcbw = -7046029254386353131L;
   private static final long fsdUtrlnvu = -4417276706812531889L;
   private static final long fNaiDMvOpN = 1609587929392839161L;
   private static final long fOSwXswfwX = 2870177450012600261L;
   private static final long fuQoMTBxED = -8796714831421723037L;
   private static final long fmabQBPzQU = -2960836687051489901L;
   private static final long fDiPsPVmoh = -6884282663029611473L;
   private static volatile List<CMlVTAbKUC> fVLjeIxJXb = List.of();
   private static volatile CMlVTAbKUC fziULcIdjv;
   private static final AtomicLong fSGFvRUBAd = new AtomicLong();
   private static final AtomicLong flikqjHZkC = new AtomicLong();
   private static final AtomicLong fVYYdZAvAU = new AtomicLong();
   private static final AtomicLong flDVMzVLZg = new AtomicLong();

   static boolean mgSvJggfFO(Holder<Biome> var0) {
      return var0 != null
         && fpwqLNezMp.computeIfAbsent(
            var0,
            var0x -> ((Biome)var0x.m_203334_())
               .m_47536_()
               .m_47818_()
               .stream()
               .anyMatch(
                  var0xx -> var0xx.m_203614_()
                     .anyMatch(var0xxx -> ((ConfiguredFeature)((PlacedFeature)var0xxx.m_203334_()).f_191775_().m_203334_()).f_65377_() == Feature.f_65766_)
               )
         );
   }

   private CkLwDlMtwl() {
   }

   static void mdWVlhahch(List<CMlVTAbKUC> var0, CMlVTAbKUC var1) {
      if (!var0.isEmpty()) {
         fVLjeIxJXb = List.copyOf(var0);
      }

      if (var1 != null) {
         fziULcIdjv = var1;
      }
   }

   public static String mSuHQhTTTg() {
      return String.format("end features: %d cols, %d highlands, chorus %d, gateway %d", fSGFvRUBAd.get(), flikqjHZkC.get(), fVYYdZAvAU.get(), flDVMzVLZg.get());
   }

   public static boolean sample(long var0, CHGMGBDNqn var2, CxhOUXETll var3, int var4, int var5, CkLwDlMtwl.NzfELDLRPk var6, boolean var7, boolean var8) {
      return sample(var0, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public static boolean sample(
      long var0, CHGMGBDNqn var2, CxhOUXETll var3, int var4, int var5, CkLwDlMtwl.NzfELDLRPk var6, boolean var7, boolean var8, Holder<Biome> var9
   ) {
      var6.clear();
      if (var3.mmeQeqkRZG() && (var7 || var8)) {
         fSGFvRUBAd.incrementAndGet();
         if (var9 != null ? mgSvJggfFO(var9) : CIxLBYhiDa.at(var2, var4, var5) == CIxLBYhiDa.HIGHLANDS) {
            flikqjHZkC.incrementAndGet();
            return var8 && mFvrvNMleg(var0, var3, var4, var5, var6) ? true : var7 && moeXVPWmJu(var0, var3, var4, var5, var6);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean moeXVPWmJu(long var0, CxhOUXETll var2, int var3, int var4, CkLwDlMtwl.NzfELDLRPk var5) {
      if (fVLjeIxJXb.isEmpty()) {
         return false;
      }

      int var6 = 3 + mvmbhcRTvk(fVLjeIxJXb);
      int var7 = Math.floorDiv(var3 - var6, 8);
      int var8 = Math.floorDiv(var3 + var6, 8);
      int var9 = Math.floorDiv(var4 - var6, 8);
      int var10 = Math.floorDiv(var4 + var6, 8);

      for (int var11 = var7; var11 <= var8; var11++) {
         for (int var12 = var9; var12 <= var10; var12++) {
            if (!(mYhYriQZQE(var0, var11, var12, -7046029254386353131L) >= 0.5)) {
               int var13 = var11 * 8 + jitter(var0, var11, var12, 2870177450012600261L);
               int var14 = var12 * 8 + jitter(var0, var11, var12, -8796714831421723037L);
               CMlVTAbKUC var15 = fVLjeIxJXb.get((int)(mYhYriQZQE(var0, var11, var12, -4417276706812531889L) * fVLjeIxJXb.size()));
               int var16 = (int)(mYhYriQZQE(var0, var11, var12, 1609587929392839161L) * 4.0);
               CMlVTAbKUC.NhSOjnmmxT var17 = var15.mPizuLrstE(var16, var3 - var13, var4 - var14);
               if (var17 != null && var17.spans().length != 0) {
                  int var18 = var2.mqMkWSxvvf(var13, var14);
                  if (var18 != Integer.MIN_VALUE) {
                     var5.fvyKYvxzHV = var17;
                     var5.base = var18 + 1;
                     fVYYdZAvAU.incrementAndGet();
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean mFvrvNMleg(long var0, CxhOUXETll var2, int var3, int var4, CkLwDlMtwl.NzfELDLRPk var5) {
      CMlVTAbKUC var6 = fziULcIdjv;
      if (var6 == null) {
         return false;
      }

      int var7 = var3 >> 4;
      int var8 = var4 >> 4;
      if (mYhYriQZQE(var0, var7, var8, -2960836687051489901L) >= 0.0014285714285714286) {
         return false;
      }

      int var9 = (var7 << 4) + 8;
      int var10 = (var8 << 4) + 8;
      CMlVTAbKUC.NhSOjnmmxT var11 = var6.mPizuLrstE(0, var3 - var9, var4 - var10);
      if (var11 != null && var11.spans().length != 0) {
         int var12 = var2.mqMkWSxvvf(var9, var10);
         if (var12 == Integer.MIN_VALUE) {
            return false;
         }

         int var13 = 3 + (int)(mYhYriQZQE(var0, var7, var8, -6884282663029611473L) * 7.0);
         var5.fvyKYvxzHV = var11;
         var5.base = var12 + 1 + var13;
         flDVMzVLZg.incrementAndGet();
         return true;
      } else {
         return false;
      }
   }

   public static int mvLojHUobj() {
      return mvmbhcRTvk(fVLjeIxJXb) + 3;
   }

   private static int mvmbhcRTvk(List<CMlVTAbKUC> var0) {
      int var1 = 0;

      for (CMlVTAbKUC var3 : var0) {
         var1 = Math.max(var1, var3.mUHAdTymVC());
      }

      return var1;
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mYhYriQZQE(var0, var2, var3, var4) * 7.0) - 3;
   }

   private static double mYhYriQZQE(long var0, int var2, int var3, long var4) {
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

   public static final class NzfELDLRPk {
      public CMlVTAbKUC.NhSOjnmmxT fvyKYvxzHV;
      public int base;
      public ChCnTdxhgr.NbSwRQLmwp fSZVHjgjwF;

      void clear() {
         this.fvyKYvxzHV = null;
         this.base = 0;
         this.fSZVHjgjwF = null;
      }
   }
}
