package mobius.sgvulkanite.p9b923859;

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

public final class CvxQqsAFwj {
   public static final int MAX = 256;
   public static final int fzdwAQmNTt = 8;
   public static final int fIcKOWCmja = 3072;
   private static final List<ColorResolver> fiUtomgepP = new CopyOnWriteArrayList<>();
   public static volatile CvxQqsAFwj.NahhSpTVYC source = new CvxQqsAFwj.NahhSpTVYC() {
      @Override
      public int grass(Biome var1, double var2, double var4) {
         return var1.getGrassColor(var2, var4);
      }

      @Override
      public int foliage(Biome var1, double var2, double var4) {
         return var1.getFoliageColor();
      }

      @Override
      public int dryFoliage(Biome var1, double var2, double var4) {
         return var1.getDryFoliageColor();
      }

      @Override
      public int water(Biome var1, double var2, double var4) {
         return var1.getWaterColor();
      }
   };
   private int fNytmSLiJp;
   private final Reference2IntOpenHashMap<Holder<Biome>> fQRZbuAyVt = new Reference2IntOpenHashMap();
   private final int[] colors = new int[3072];
   private final Holder<Biome>[] fWHdulnweI = new Holder[256];
   private int count;
   private volatile boolean fXMkyYXIVZ;
   private final byte[] fztapbLAId = new byte[256];
   private static final boolean fjEOPCmodd = !Boolean.getBoolean("sgvulkanite.noplacetints");
   private final Long2IntOpenHashMap fxRoiaoMYU = new Long2IntOpenHashMap();
   private final double[] fWqjUWBZhW = new double[256];
   private final double[] fyIzvFHYBS = new double[256];
   public static final int fOqexXEkwv = 12;
   private volatile int[] fjOvHcfCFA = myofvWLIpz();
   private int fGeGyXmpPY;
   private int fhuZHgDaBu;
   private long fbroPKPIrB = 1L;

   public static synchronized int mrPVMAXJQs(ColorResolver var0) {
      int var1 = fiUtomgepP.indexOf(var0);
      if (var1 >= 0) {
         return var1;
      } else if (fiUtomgepP.size() >= 8) {
         SGVulkanite.LOGGER.warn("SGVK D0113 {} {}", 8, var0);
         return -1;
      } else {
         fiUtomgepP.add(var0);
         return fiUtomgepP.size() - 1;
      }
   }

   public static int mTThpNKGHO(int var0, Holder<Biome> var1) {
      if (var0 >= 0 && var0 < fiUtomgepP.size()) {
         try {
            return fiUtomgepP.get(var0).getColor((Biome)var1.value(), 0.0, 0.0) | 0xFF000000;
         } catch (RuntimeException var3) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private void mpaqNYGIfd(int var1) {
      Holder var2 = this.fWHdulnweI[var1];

      for (int var3 = 0; var3 < fiUtomgepP.size(); var3++) {
         this.colors[1024 + var1 * 8 + var3] = var2 == null ? -1 : mTThpNKGHO(var3, var2);
      }
   }

   public CvxQqsAFwj() {
      this.fQRZbuAyVt.defaultReturnValue(-1);
      this.colors[0] = -7226023;
      this.colors[1] = -8934609;
      this.colors[2] = -8694988;
      this.colors[3] = -12618012;
      this.count = 1;
      this.fXMkyYXIVZ = true;
   }

   public synchronized int mlqIFTRVjG(Holder<Biome> var1) {
      if (var1 == null) {
         return 0;
      }

      int var2 = this.fQRZbuAyVt.getInt(var1);
      if (var2 >= 0) {
         return var2;
      }

      if (this.count >= 256) {
         return 0;
      }

      var2 = this.count++;
      this.fQRZbuAyVt.put(var1, var2);
      this.fWHdulnweI[var2] = var1;
      this.fWqjUWBZhW[var2] = 0.0;
      this.fyIzvFHYBS[var2] = 0.0;
      this.mpcheIJmiy(var2);
      this.mpaqNYGIfd(var2);
      this.mORuMGxyWA();
      this.fXMkyYXIVZ = true;
      return var2;
   }

   public synchronized boolean mLdZqoELdc(int var1) {
      if (var1 > 0 && var1 < this.count && this.fWHdulnweI[var1] != null && this.fWqjUWBZhW[var1] == 0.0 && this.fyIzvFHYBS[var1] == 0.0) {
         if (this.fztapbLAId[var1] == 0) {
            Biome var2 = (Biome)this.fWHdulnweI[var1].value();
            CvxQqsAFwj.NahhSpTVYC var3 = source;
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

            this.fztapbLAId[var1] = (byte)(var4 ? 2 : 1);
         }

         return this.fztapbLAId[var1] == 2;
      } else {
         return false;
      }
   }

   public int mExieVgQEy(Holder<Biome> var1, int var2, int var3, int var4) {
      if (this.mLdZqoELdc(var2) && (fjEOPCmodd || Math.abs(var3) + Math.abs(var4) < 0)) {
         Biome var5 = (Biome)var1.value();
         CvxQqsAFwj.NahhSpTVYC var6 = source;

         try {
            return this.mfSfjzyjQA(var1, var3, var4, var6.grass(var5, var3, var4), var6.foliage(var5, var3, var4), var6.water(var5, var3, var4));
         } catch (RuntimeException var8) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   public int mZoVdJMefp(Holder<Biome> var1, int var2, int var3, int var4) {
      return this.mfSfjzyjQA(var1, Double.NaN, Double.NaN, var2, var3, var4);
   }

   public synchronized int mfSfjzyjQA(Holder<Biome> var1, double var2, double var4, int var6, int var7, int var8) {
      long var9 = mXcycHIphH(var6) | (long)mXcycHIphH(var7) << 15 | (long)mXcycHIphH(var8) << 30;
      int var11 = this.fxRoiaoMYU.getOrDefault(var9, -1);
      if (var11 >= 0) {
         return var11;
      }

      if (this.count >= 256) {
         return this.mMeZxRmLSe(var6);
      }

      var11 = this.count++;
      this.fWHdulnweI[var11] = var1;
      this.fWqjUWBZhW[var11] = var2;
      this.fyIzvFHYBS[var11] = var4;
      this.colors[var11 * 4] = var6;
      this.colors[var11 * 4 + 1] = var7;
      this.colors[var11 * 4 + 2] = ((Biome)var1.value()).getDryFoliageColor();
      this.colors[var11 * 4 + 3] = var8;
      this.mpcheIJmiy(var11);
      this.fxRoiaoMYU.put(var9, var11);
      this.mpaqNYGIfd(var11);
      this.mORuMGxyWA();
      this.fXMkyYXIVZ = true;
      return var11;
   }

   private boolean mpcheIJmiy(int var1) {
      Holder var2 = this.fWHdulnweI[var1];
      if (var2 == null) {
         return false;
      }

      double var3 = this.fWqjUWBZhW[var1];
      double var5 = this.fyIzvFHYBS[var1];
      if (Double.isNaN(var3)) {
         return false;
      }

      Biome var7 = (Biome)var2.value();
      CvxQqsAFwj.NahhSpTVYC var8 = source;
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

   public synchronized int mRDRmyaSrP() {
      boolean var1 = false;

      for (int var2 = 1; var2 < this.count; var2++) {
         var1 |= this.mpcheIJmiy(var2);
         if (this.fNytmSLiJp == fiUtomgepP.size()) {
            for (int var3 = 0; var3 < fiUtomgepP.size(); var3++) {
               int var4 = 1024 + var2 * 8 + var3;
               int var5 = mTThpNKGHO(var3, this.fWHdulnweI[var2]);
               if (this.fWHdulnweI[var2] != null && this.colors[var4] != var5) {
                  this.colors[var4] = var5;
                  var1 = true;
               }
            }
         }
      }

      if (!var1) {
         return 0;
      }

      this.fXMkyYXIVZ = true;
      boolean var6 = false;

      for (int var7 = 1; var7 < this.count; var7++) {
         if (this.fztapbLAId[var7] == 1) {
            this.fztapbLAId[var7] = 0;
            var6 |= this.mLdZqoELdc(var7);
         }
      }

      if (var6) {
         SGVulkanite.LOGGER.info("SGVulkanite: A biome color now changes by place (live tints).");
      }

      return this.mORuMGxyWA() | var6 ? 2 : 1;
   }

   private static int mXcycHIphH(int var0) {
      return (var0 >> 19 & 31) << 10 | (var0 >> 11 & 31) << 5 | var0 >> 3 & 31;
   }

   private int mMeZxRmLSe(int var1) {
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

   private static int[] myofvWLIpz() {
      int[] var0 = new int[3072];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = var1 % 256;
      }

      return var0;
   }

   public int[] mujDthwyoJ() {
      return this.fjOvHcfCFA;
   }

   private int mZXoZkJjYE(int var1, int var2) {
      return var1 < 4 ? this.colors[var2 * 4 + var1] : this.colors[1024 + var2 * 8 + var1 - 4];
   }

   private boolean mORuMGxyWA() {
      int[] var1 = this.fjOvHcfCFA;
      int[] var2 = myofvWLIpz();
      boolean var3 = false;
      Long2IntOpenHashMap var4 = new Long2IntOpenHashMap();
      Int2IntOpenHashMap var5 = new Int2IntOpenHashMap();

      for (int var6 = 0; var6 < 4 + Math.min(this.fNytmSLiJp, fiUtomgepP.size()); var6++) {
         var4.clear();
         var5.clear();

         for (int var7 = 0; var7 < this.count; var7++) {
            int var8 = this.mZXoZkJjYE(var6, var7);
            int var9 = var1[var6 * 256 + var7];
            boolean var10 = var7 >= this.fGeGyXmpPY || var6 >= this.fhuZHgDaBu;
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

      this.fGeGyXmpPY = this.count;
      this.fhuZHgDaBu = 4 + Math.min(this.fNytmSLiJp, fiUtomgepP.size());
      this.fjOvHcfCFA = var2;
      return var3;
   }

   public synchronized @Nullable Holder<Biome> holderOf(int var1) {
      return var1 > 0 && var1 < 256 ? this.fWHdulnweI[var1] : null;
   }

   public synchronized int[] mTzwAZFqDu() {
      if (this.fNytmSLiJp != fiUtomgepP.size()) {
         this.fNytmSLiJp = fiUtomgepP.size();

         for (int var1 = 1; var1 < this.count; var1++) {
            this.mpaqNYGIfd(var1);
         }

         this.mORuMGxyWA();
         this.fXMkyYXIVZ = true;
      }

      if (!this.fXMkyYXIVZ) {
         return null;
      }

      this.fXMkyYXIVZ = false;
      return (int[])this.colors.clone();
   }

   public synchronized int @Nullable [] colorsAfter(long[] var1) {
      if (this.mTzwAZFqDu() != null) {
         this.fbroPKPIrB++;
      }

      if (var1[0] == this.fbroPKPIrB) {
         return null;
      }

      var1[0] = this.fbroPKPIrB;
      return (int[])this.colors.clone();
   }

   public synchronized int mjFiAPqDNU() {
      return this.count;
   }

   public interface NahhSpTVYC {
      int grass(Biome var1, double var2, double var4);

      int foliage(Biome var1, double var2, double var4);

      int dryFoliage(Biome var1, double var2, double var4);

      int water(Biome var1, double var2, double var4);
   }
}
