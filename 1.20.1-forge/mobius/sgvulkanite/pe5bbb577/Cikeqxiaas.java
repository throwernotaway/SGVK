package mobius.sgvulkanite.pe5bbb577;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;

public final class Cikeqxiaas {
   public static final int fMHptWAFHo = 256;
   public static final int fuvPJIYevd = 8;
   public static final int fGArRiGcys = 3072;
   private static final List<ColorResolver> fgMjKxDjed = new CopyOnWriteArrayList<>();
   public static volatile Cikeqxiaas.NLBNtRNrgp source = new Cikeqxiaas.NLBNtRNrgp() {
      @Override
      public int grass(Biome var1, double var2, double var4) {
         return var1.m_47464_(var2, var4);
      }

      @Override
      public int foliage(Biome var1, double var2, double var4) {
         return var1.m_47542_();
      }

      @Override
      public int dryFoliage(Biome var1, double var2, double var4) {
         return var1.m_47542_();
      }

      @Override
      public int water(Biome var1, double var2, double var4) {
         return var1.m_47560_();
      }
   };
   private int fpoWRcVOTv;
   private final Reference2IntOpenHashMap<Holder<Biome>> ids = new Reference2IntOpenHashMap();
   private final int[] colors = new int[3072];
   private final Holder<Biome>[] fMyRquRFzk = new Holder[256];
   private int count;
   private volatile boolean ffZTqROiWL;
   private final byte[] fVKCvpzdGU = new byte[256];
   private static final boolean fmuEYrhbJW = !Boolean.getBoolean("sgvulkanite.noplacetints");
   private final Long2IntOpenHashMap fhODJzxemm = new Long2IntOpenHashMap();
   private final double[] fNHivGJwlr = new double[256];
   private final double[] fItfzTmQLY = new double[256];
   public static final int fJnXdzrQjP = 12;
   private volatile int[] faaUSdcVBE = mTgZMxEMZb();
   private int fDOHWcOQTb;
   private int fXBaWYXLSy;
   private long fClbmKjwJR = 1L;

   public static synchronized int mAotCLJZuQ(ColorResolver var0) {
      int var1 = fgMjKxDjed.indexOf(var0);
      if (var1 >= 0) {
         return var1;
      } else if (fgMjKxDjed.size() >= 8) {
         SGVulkanite.LOGGER.warn("SGVK D0096 {} {}", 8, var0);
         return -1;
      } else {
         fgMjKxDjed.add(var0);
         return fgMjKxDjed.size() - 1;
      }
   }

   public static int mBLGGtnBpg(int var0, Holder<Biome> var1) {
      if (var0 >= 0 && var0 < fgMjKxDjed.size()) {
         try {
            return fgMjKxDjed.get(var0).m_130045_((Biome)var1.m_203334_(), 0.0, 0.0) | 0xFF000000;
         } catch (RuntimeException var3) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private void mkTOOrgHRP(int var1) {
      Holder var2 = this.fMyRquRFzk[var1];

      for (int var3 = 0; var3 < fgMjKxDjed.size(); var3++) {
         this.colors[1024 + var1 * 8 + var3] = var2 == null ? -1 : mBLGGtnBpg(var3, var2);
      }
   }

   public Cikeqxiaas() {
      this.ids.defaultReturnValue(-1);
      this.colors[0] = -7226023;
      this.colors[1] = -8934609;
      this.colors[2] = -8694988;
      this.colors[3] = -12618012;
      this.count = 1;
      this.ffZTqROiWL = true;
   }

   public synchronized int mxDiFndUXe(Holder<Biome> var1) {
      if (var1 == null) {
         return 0;
      }

      int var2 = this.ids.getInt(var1);
      if (var2 >= 0) {
         return var2;
      }

      if (this.count >= 256) {
         return 0;
      }

      var2 = this.count++;
      this.ids.put(var1, var2);
      this.fMyRquRFzk[var2] = var1;
      this.fNHivGJwlr[var2] = 0.0;
      this.fItfzTmQLY[var2] = 0.0;
      this.msOiCAgsCX(var2);
      this.mkTOOrgHRP(var2);
      this.mJGyQOSsoJ();
      this.ffZTqROiWL = true;
      return var2;
   }

   public synchronized boolean mFqeWvjExb(int var1) {
      if (var1 > 0 && var1 < this.count && this.fMyRquRFzk[var1] != null && this.fNHivGJwlr[var1] == 0.0 && this.fItfzTmQLY[var1] == 0.0) {
         if (this.fVKCvpzdGU[var1] == 0) {
            Biome var2 = (Biome)this.fMyRquRFzk[var1].m_203334_();
            Cikeqxiaas.NLBNtRNrgp var3 = source;
            boolean var4 = false;

            try {
               int var5 = var3.grass(var2, 0.0, 0.0);
               int var6 = var3.foliage(var2, 0.0, 0.0);

               for (int var7 = 1; var7 < 64 && !var4; var7++) {
                  double var8 = var7 * 97.0 - 3000.0;
                  double var10 = var7 * 61.0 - 2000.0;
                  var4 = var3.grass(var2, var8, var10) != var5 || var3.foliage(var2, var8, var10) != var6;
               }
            } catch (RuntimeException var12) {
               return false;
            }

            this.fVKCvpzdGU[var1] = (byte)(var4 ? 2 : 1);
         }

         return this.fVKCvpzdGU[var1] == 2;
      } else {
         return false;
      }
   }

   public int mfutIYgmOA(Holder<Biome> var1, int var2, int var3, int var4) {
      if (this.mFqeWvjExb(var2) && (fmuEYrhbJW || Math.abs(var3) + Math.abs(var4) < 0)) {
         Biome var5 = (Biome)var1.m_203334_();
         Cikeqxiaas.NLBNtRNrgp var6 = source;

         try {
            return this.mDTqgQaFLE(var1, var3, var4, var6.grass(var5, var3, var4), var6.foliage(var5, var3, var4), var6.water(var5, var3, var4));
         } catch (RuntimeException var8) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   public int mYqaVNEloe(Holder<Biome> var1, int var2, int var3, int var4) {
      return this.mDTqgQaFLE(var1, Double.NaN, Double.NaN, var2, var3, var4);
   }

   public synchronized int mDTqgQaFLE(Holder<Biome> var1, double var2, double var4, int var6, int var7, int var8) {
      long var9 = mjoPHbjTTw(var6) | (long)mjoPHbjTTw(var7) << 15 | (long)mjoPHbjTTw(var8) << 30;
      int var11 = this.fhODJzxemm.getOrDefault(var9, -1);
      if (var11 >= 0) {
         return var11;
      }

      if (this.count >= 256) {
         return this.mgIrzbqeMV(var6);
      }

      var11 = this.count++;
      this.fMyRquRFzk[var11] = var1;
      this.fNHivGJwlr[var11] = var2;
      this.fItfzTmQLY[var11] = var4;
      this.colors[var11 * 4] = var6;
      this.colors[var11 * 4 + 1] = var7;
      this.colors[var11 * 4 + 2] = ((Biome)var1.m_203334_()).m_47542_();
      this.colors[var11 * 4 + 3] = var8;
      this.msOiCAgsCX(var11);
      this.fhODJzxemm.put(var9, var11);
      this.mkTOOrgHRP(var11);
      this.mJGyQOSsoJ();
      this.ffZTqROiWL = true;
      return var11;
   }

   private boolean msOiCAgsCX(int var1) {
      Holder var2 = this.fMyRquRFzk[var1];
      if (var2 == null) {
         return false;
      }

      double var3 = this.fNHivGJwlr[var1];
      double var5 = this.fItfzTmQLY[var1];
      if (Double.isNaN(var3)) {
         return false;
      }

      Biome var7 = (Biome)var2.m_203334_();
      Cikeqxiaas.NLBNtRNrgp var8 = source;
      boolean var9 = false;

      for (int var10 = 0; var10 < 4; var10++) {
         int var11;
         try {
            var11 = switch (var10) {
               case 0 -> var8.grass(var7, var3, var5);
               case 1 -> var8.foliage(var7, var3, var5);
               case 2 -> var8.dryFoliage(var7, var3, var5);
               default -> var8.water(var7, var3, var5);
            };
         } catch (RuntimeException var13) {
            continue;
         }

         var11 |= -16777216;
         if (this.colors[var1 * 4 + var10] != var11) {
            this.colors[var1 * 4 + var10] = var11;
            var9 = true;
         }
      }

      return var9;
   }

   public synchronized int mIWsOPeMVC() {
      boolean var1 = false;

      for (int var2 = 1; var2 < this.count; var2++) {
         var1 |= this.msOiCAgsCX(var2);
         if (this.fpoWRcVOTv == fgMjKxDjed.size()) {
            for (int var3 = 0; var3 < fgMjKxDjed.size(); var3++) {
               int var4 = 1024 + var2 * 8 + var3;
               int var5 = mBLGGtnBpg(var3, this.fMyRquRFzk[var2]);
               if (this.fMyRquRFzk[var2] != null && this.colors[var4] != var5) {
                  this.colors[var4] = var5;
                  var1 = true;
               }
            }
         }
      }

      if (!var1) {
         return 0;
      }

      this.ffZTqROiWL = true;
      boolean var6 = false;

      for (int var7 = 1; var7 < this.count; var7++) {
         if (this.fVKCvpzdGU[var7] == 1) {
            this.fVKCvpzdGU[var7] = 0;
            var6 |= this.mFqeWvjExb(var7);
         }
      }

      if (var6) {
         SGVulkanite.LOGGER.info("SGVulkanite: A biome color now changes by place (live tints).");
      }

      return this.mJGyQOSsoJ() | var6 ? 2 : 1;
   }

   private static int mjoPHbjTTw(int var0) {
      return (var0 >> 19 & 31) << 10 | (var0 >> 11 & 31) << 5 | var0 >> 3 & 31;
   }

   private int mgIrzbqeMV(int var1) {
      int var2 = 0;
      int var3 = Integer.MAX_VALUE;

      for (int var4 = 1; var4 < this.count; var4++) {
         int var5 = this.colors[var4 * 4];
         int var6 = (var5 >> 16 & 0xFF) - (var1 >> 16 & 0xFF);
         int var7 = (var5 >> 8 & 0xFF) - (var1 >> 8 & 0xFF);
         int var8 = (var5 & 0xFF) - (var1 & 0xFF);
         int var9 = var6 * var6 + var7 * var7 + var8 * var8;
         if (var9 < var3) {
            var3 = var9;
            var2 = var4;
         }
      }

      return var2;
   }

   private static int[] mTgZMxEMZb() {
      int[] var0 = new int[3072];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = var1 % 256;
      }

      return var0;
   }

   public int[] mBVVwmPxfW() {
      return this.faaUSdcVBE;
   }

   private int mirfmDScak(int var1, int var2) {
      return var1 < 4 ? this.colors[var2 * 4 + var1] : this.colors[1024 + var2 * 8 + var1 - 4];
   }

   private boolean mJGyQOSsoJ() {
      int[] var1 = this.faaUSdcVBE;
      int[] var2 = mTgZMxEMZb();
      boolean var3 = false;
      Long2IntOpenHashMap var4 = new Long2IntOpenHashMap();
      Int2IntOpenHashMap var5 = new Int2IntOpenHashMap();

      for (int var6 = 0; var6 < 4 + Math.min(this.fpoWRcVOTv, fgMjKxDjed.size()); var6++) {
         var4.clear();
         var5.clear();

         for (int var7 = 0; var7 < this.count; var7++) {
            int var8 = this.mirfmDScak(var6, var7);
            int var9 = var1[var6 * 256 + var7];
            boolean var10 = var7 >= this.fDOHWcOQTb || var6 >= this.fXBaWYXLSy;
            long var11 = var10 ? -1L : (long)var9 << 32 | var8 & 4294967295L;
            int var13 = var10 ? var5.getOrDefault(var8, -1) : var4.getOrDefault(var11, -1);
            if (var13 < 0) {
               if (!var10) {
                  var4.put(var11, var7);
               }

               var5.putIfAbsent(var8, var7);
            } else {
               var2[var6 * 256 + var7] = var13;
            }

            if (!var10 && var9 != var7 && var2[var6 * 256 + var7] != var2[var6 * 256 + var9]) {
               var3 = true;
            }
         }
      }

      this.fDOHWcOQTb = this.count;
      this.fXBaWYXLSy = 4 + Math.min(this.fpoWRcVOTv, fgMjKxDjed.size());
      this.faaUSdcVBE = var2;
      return var3;
   }

   public synchronized @Nullable Holder<Biome> holderOf(int var1) {
      return var1 > 0 && var1 < 256 ? this.fMyRquRFzk[var1] : null;
   }

   public synchronized int[] mNKDjWgznz() {
      if (this.fpoWRcVOTv != fgMjKxDjed.size()) {
         this.fpoWRcVOTv = fgMjKxDjed.size();

         for (int var1 = 1; var1 < this.count; var1++) {
            this.mkTOOrgHRP(var1);
         }

         this.mJGyQOSsoJ();
         this.ffZTqROiWL = true;
      }

      if (!this.ffZTqROiWL) {
         return null;
      }

      this.ffZTqROiWL = false;
      return (int[])this.colors.clone();
   }

   public synchronized int @Nullable [] colorsAfter(long[] var1) {
      if (this.mNKDjWgznz() != null) {
         this.fClbmKjwJR++;
      }

      if (var1[0] == this.fClbmKjwJR) {
         return null;
      }

      var1[0] = this.fClbmKjwJR;
      return (int[])this.colors.clone();
   }

   public synchronized int mNqePqISis() {
      return this.count;
   }

   public interface NLBNtRNrgp {
      int grass(Biome var1, double var2, double var4);

      int foliage(Biome var1, double var2, double var4);

      int dryFoliage(Biome var1, double var2, double var4);

      int water(Biome var1, double var2, double var4);
   }
}
