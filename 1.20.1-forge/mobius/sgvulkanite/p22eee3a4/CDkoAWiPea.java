package mobius.sgvulkanite.p22eee3a4;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jspecify.annotations.Nullable;

public final class CDkoAWiPea {
   public static final int fuCNHKNgyc = 128;
   public static final int fxBWhmqmQx = 16384;
   public static final int fyYBymkGZE = 4;
   public static final int fLOcHydWwG = 15872;
   private final Long2IntOpenHashMap fxCSeewsNc = new Long2IntOpenHashMap();
   private final List<CDkoAWiPea.NHeSyGWpxg> fXSpnQhUGq = new ArrayList<>();
   private final ConcurrentLinkedQueue<CDkoAWiPea.NzwMwFGeDc> fUobLfFFYG = new ConcurrentLinkedQueue<>();
   private int count;
   private int fXcdnNiQuH;
   public static final AtomicLong fZnzJywbAa = new AtomicLong();
   public static final AtomicLong fKBQThlHIH = new AtomicLong();
   private final ArrayList<CDkoAWiPea.NQygPgizQU> fhOemkWoPD = new ArrayList<>();
   private final Map<TextureAtlasSprite, CDkoAWiPea.NQygPgizQU> fHMIsiNAcJ = new IdentityHashMap<>();
   private final ArrayList<CDkoAWiPea.NHeSyGWpxg> fHpRMAPZCE = new ArrayList<>();
   private final ArrayList<CDkoAWiPea.NHeSyGWpxg> blockQueue = new ArrayList<>();
   private int fGNuzHcnEm;
   private int fiHlTuAgjV;

   public CDkoAWiPea() {
      this.fxCSeewsNc.defaultReturnValue(-1);
      this.mwZArxubZK(new int[256], new byte[256]);
   }

   public int mwZArxubZK(int[] var1, byte[] var2) {
      return this.mQBgZHPzVr(var1, var2, false);
   }

   public int mQBgZHPzVr(int[] var1, byte[] var2, boolean var3) {
      long var4 = var3 ? 2685821657736338717L : -7046029254386353131L;

      for (int var6 = 0; var6 < 256; var6++) {
         var4 = (var4 ^ var1[var6]) * -4658895280553007687L;
         var4 = (var4 ^ var2[var6]) * -7723592293110705685L;
         var4 ^= var4 >>> 31;
      }

      return this.mmPAnUTyhD(var4, var1, var2, var3);
   }

   private synchronized int mmPAnUTyhD(long var1, int[] var3, byte[] var4, boolean var5) {
      int var6 = this.fxCSeewsNc.get(var1);
      if (var6 >= 0) {
         return var6;
      }

      if (this.count >= 15872) {
         return 0;
      }

      var6 = this.count++;
      this.fxCSeewsNc.put(var1, var6);
      this.fUobLfFFYG.add(new CDkoAWiPea.NzwMwFGeDc(var6, (int[])var3.clone(), (byte[])var4.clone(), var5));
      return var6;
   }

   public int marPAgKZhg(int[] var1, byte[] var2, boolean var3, int[] var4, List<TextureAtlasSprite> var5) {
      long var6 = var3 ? 7640891576956012809L : 4354685564936845355L;

      for (int var8 = 0; var8 < 256; var8++) {
         var6 = (var6 ^ var1[var8]) * -4658895280553007687L;
         var6 = (var6 ^ var2[var8]) * -7723592293110705685L;
         int var9 = var4[var8];
         var6 = (var6 ^ (var9 == 0 ? 0L : (long)System.identityHashCode(var5.get((var9 >>> 16) - 1)) << 16 | var9 & 65535)) * -4658895280553007687L;
         var6 ^= var6 >>> 31;
      }

      return this.mWHHjTXiUG(var6, var1, var2, var3, var4, var5);
   }

   private synchronized int mWHHjTXiUG(long var1, int[] var3, byte[] var4, boolean var5, int[] var6, List<TextureAtlasSprite> var7) {
      int var8 = this.fxCSeewsNc.get(var1);
      if (var8 >= 0) {
         return var8;
      }

      if (this.fXcdnNiQuH < 512) {
         var8 = 15872 + this.fXcdnNiQuH++;
      } else {
         if (this.count >= 15872) {
            return 0;
         }

         var8 = this.count++;
         this.fUobLfFFYG.add(new CDkoAWiPea.NzwMwFGeDc(var8, (int[])var3.clone(), (byte[])var4.clone(), var5));
      }

      this.fxCSeewsNc.put(var1, var8);
      CDkoAWiPea.NHeSyGWpxg var9 = new CDkoAWiPea.NHeSyGWpxg(
         var8, (int[])var3.clone(), (byte[])var4.clone(), var5, var7.toArray(TextureAtlasSprite[]::new), (int[])var6.clone()
      );
      this.fXSpnQhUGq.add(var9);
      if (var8 >= 15872) {
         var9.fSrjtVARrn = true;
         this.blockQueue.add(var9);
      }

      return var8;
   }

   public synchronized int mIiJZzNnty() {
      return this.fXSpnQhUGq.size();
   }

   public synchronized void mkMiGRizkK() {
      if (!this.fXSpnQhUGq.isEmpty()) {
         int var1 = ++this.fiHlTuAgjV;
         ArrayList var2 = this.fHpRMAPZCE;
         var2.clear();

         for (int var3 = this.fGNuzHcnEm; var3 < this.fXSpnQhUGq.size(); var3++) {
            CDkoAWiPea.NHeSyGWpxg var4 = this.fXSpnQhUGq.get(var3);
            var4.fBrkeXhhyK = new CDkoAWiPea.NQygPgizQU[var4.fjgUrZoKpZ.length];

            for (int var5 = 0; var5 < var4.fjgUrZoKpZ.length; var5++) {
               TextureAtlasSprite var6 = var4.fjgUrZoKpZ[var5];
               CDkoAWiPea.NQygPgizQU var7 = this.fHMIsiNAcJ.get(var6);
               if (var7 == null) {
                  var7 = new CDkoAWiPea.NQygPgizQU(var6, CgMIUGuXHQ.mEbxpyDwBS(var6.m_245424_()));
                  this.fHMIsiNAcJ.put(var6, var7);
                  this.fhOemkWoPD.add(var7);
               }

               var7.tiles.add(var4);
               var4.fBrkeXhhyK[var5] = var7;
            }

            var4.fUcOQhNBwm = var1;
            var2.add(var4);
         }

         this.fGNuzHcnEm = this.fXSpnQhUGq.size();
         int var15 = 0;

         for (int var17 = this.fhOemkWoPD.size(); var15 < var17; var15++) {
            CDkoAWiPea.NQygPgizQU var19 = this.fhOemkWoPD.get(var15);
            var19.fFZHzzIotw = false;
            CgMIUGuXHQ.NnJFVkcJKC var21 = var19.animation;
            if (var21 != null) {
               int[] var23 = CgMIUGuXHQ.maPwHTdPUH(var19.fhMtTuoAii, var21);
               int var8 = var23 == null ? var21.frames()[0] : var23[0];
               int var9 = var23 == null ? var8 : var23[1];
               int var10 = var23 == null ? 0 : var23[2];
               int var11 = var8 << 20 | var9 << 9 | var10;
               if (var11 != var19.fcoSPvyBdj) {
                  var19.fcoSPvyBdj = var11;
                  var19.fwjQqNHKLC = var8;
                  var19.fdbEoEpkkZ = var9;
                  var19.fiRUtZieIJ = var10;
                  var19.fFZHzzIotw = true;
                  int var12 = 0;

                  for (int var13 = var19.tiles.size(); var12 < var13; var12++) {
                     CDkoAWiPea.NHeSyGWpxg var14 = var19.tiles.get(var12);
                     if (var14.fUcOQhNBwm != var1) {
                        var14.fUcOQhNBwm = var1;
                        var2.add(var14);
                     }
                  }
               }
            }
         }

         if (!var2.isEmpty()) {
            fZnzJywbAa.incrementAndGet();
            var15 = 0;

            for (int var18 = var2.size(); var15 < var18; var15++) {
               CDkoAWiPea.NHeSyGWpxg var20 = (CDkoAWiPea.NHeSyGWpxg)var2.get(var15);
               boolean var22 = var20.fOgxFkKikC;
               var20.fOgxFkKikC = false;
               int[] var24 = var20.fDiWxwTYtz;
               int[] var25 = var20.source;
               boolean var26 = false;

               for (int var27 = 0; var27 < 256; var27++) {
                  int var28 = var25[var27];
                  if (var28 != 0) {
                     CDkoAWiPea.NQygPgizQU var29 = var20.fBrkeXhhyK[(var28 >>> 16) - 1];
                     if (var29.animation != null && (var22 || var29.fFZHzzIotw)) {
                        int var30 = CgMIUGuXHQ.mzIbDNCIRs(
                           var29.animation, var29.fwjQqNHKLC, var29.fdbEoEpkkZ, var29.fiRUtZieIJ, var28 & 0xFF, var28 >> 8 & 0xFF
                        );
                        if (var24[var27] != var30) {
                           var24[var27] = var30;
                           var26 = true;
                        }
                     }
                  }
               }

               if (var26) {
                  if (var20.fyMXYfcOoV >= 15872) {
                     if (!var20.fSrjtVARrn) {
                        var20.fSrjtVARrn = true;
                        this.blockQueue.add(var20);
                     }
                  } else {
                     this.fUobLfFFYG.add(new CDkoAWiPea.NzwMwFGeDc(var20.fyMXYfcOoV, (int[])var24.clone(), var20.fbIHUuBLJW, var20.leaves));
                  }

                  fKBQThlHIH.incrementAndGet();
               }
            }
         }
      }
   }

   public synchronized List<CDkoAWiPea.NzwMwFGeDc> mMRsLcxdLy() {
      if (this.blockQueue.isEmpty()) {
         return null;
      }

      ArrayList var1 = new ArrayList(this.blockQueue.size());

      for (CDkoAWiPea.NHeSyGWpxg var3 : this.blockQueue) {
         var3.fSrjtVARrn = false;
         var1.add(new CDkoAWiPea.NzwMwFGeDc(var3.fyMXYfcOoV, (int[])var3.fDiWxwTYtz.clone(), var3.fbIHUuBLJW, var3.leaves));
      }

      this.blockQueue.clear();
      return var1;
   }

   public CDkoAWiPea.NzwMwFGeDc mtMZzlyFUQ() {
      return this.fUobLfFFYG.poll();
   }

   public synchronized int count() {
      return this.count;
   }

   private static final class NHeSyGWpxg {
      final int fyMXYfcOoV;
      final int[] fDiWxwTYtz;
      final byte[] fbIHUuBLJW;
      final boolean leaves;
      final TextureAtlasSprite[] fjgUrZoKpZ;
      final int[] source;
      CDkoAWiPea.NQygPgizQU[] fBrkeXhhyK;
      int fUcOQhNBwm;
      boolean fOgxFkKikC = true;
      boolean fSrjtVARrn;

      NHeSyGWpxg(int var1, int[] var2, byte[] var3, boolean var4, TextureAtlasSprite[] var5, int[] var6) {
         this.fyMXYfcOoV = var1;
         this.fDiWxwTYtz = var2;
         this.fbIHUuBLJW = var3;
         this.leaves = var4;
         this.fjgUrZoKpZ = var5;
         this.source = var6;
      }
   }

   private static final class NQygPgizQU {
      final TextureAtlasSprite fhMtTuoAii;
      final CgMIUGuXHQ.@Nullable NnJFVkcJKC animation;
      final ArrayList<CDkoAWiPea.NHeSyGWpxg> tiles = new ArrayList<>();
      int fcoSPvyBdj = -1;
      int fwjQqNHKLC;
      int fdbEoEpkkZ;
      int fiRUtZieIJ;
      boolean fFZHzzIotw;

      NQygPgizQU(TextureAtlasSprite var1, CgMIUGuXHQ.@Nullable NnJFVkcJKC var2) {
         this.fhMtTuoAii = var1;
         this.animation = var2;
      }
   }

   public record NzwMwFGeDc(int slot, int[] argb, byte[] mask, boolean leaves) {
   }
}
