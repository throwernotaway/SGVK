package mobius.sgvulkanite.pc9507663;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jspecify.annotations.Nullable;

public final class CAbkHtDDTE {
   public static final int fLGnPAoLym = 128;
   public static final int ftoMjUavZD = 16384;
   public static final int frbNmrWtYs = 4;
   public static final int fFNpcQhbEu = 15872;
   private final Long2IntOpenHashMap fXsxZIuXzZ = new Long2IntOpenHashMap();
   private final List<CAbkHtDDTE.NFkKqrFCnu> fGJOqrNqQY = new ArrayList<>();
   private final ConcurrentLinkedQueue<CAbkHtDDTE.NObgveQsED> fLrxiqleMK = new ConcurrentLinkedQueue<>();
   private int count;
   private int fSVrPnXhsg;
   public static final AtomicLong fTZQMEWCIH = new AtomicLong();
   public static final AtomicLong fiSAYUVyje = new AtomicLong();
   private final ArrayList<CAbkHtDDTE.NwBsPiXlgw> fmsplGOMzn = new ArrayList<>();
   private final Map<TextureAtlasSprite, CAbkHtDDTE.NwBsPiXlgw> fXvvBWjwPP = new IdentityHashMap<>();
   private final ArrayList<CAbkHtDDTE.NFkKqrFCnu> fPuSWZKseH = new ArrayList<>();
   private final ArrayList<CAbkHtDDTE.NFkKqrFCnu> blockQueue = new ArrayList<>();
   private int fkBXMroyOJ;
   private int feomufdNVH;

   public CAbkHtDDTE() {
      this.fXsxZIuXzZ.defaultReturnValue(-1);
      this.mEpWXFJJTn(new int[256], new byte[256]);
   }

   public int mEpWXFJJTn(int[] var1, byte[] var2) {
      return this.msUSovxfBH(var1, var2, false);
   }

   public int msUSovxfBH(int[] var1, byte[] var2, boolean var3) {
      long var4 = var3 ? 2685821657736338717L : -7046029254386353131L;

      for (int var6 = 0; var6 < 256; var6++) {
         var4 = (var4 ^ var1[var6]) * -4658895280553007687L;
         var4 = (var4 ^ var2[var6]) * -7723592293110705685L;
         var4 ^= var4 >>> 31;
      }

      return this.mWCFkRTXMy(var4, var1, var2, var3);
   }

   private synchronized int mWCFkRTXMy(long var1, int[] var3, byte[] var4, boolean var5) {
      int var6 = this.fXsxZIuXzZ.get(var1);
      if (var6 >= 0) {
         return var6;
      }

      if (this.count >= 15872) {
         return 0;
      }

      var6 = this.count++;
      this.fXsxZIuXzZ.put(var1, var6);
      this.fLrxiqleMK.add(new CAbkHtDDTE.NObgveQsED(var6, (int[])var3.clone(), (byte[])var4.clone(), var5));
      return var6;
   }

   public int mOflzWRwHp(int[] var1, byte[] var2, boolean var3, int[] var4, List<TextureAtlasSprite> var5) {
      long var6 = var3 ? 7640891576956012809L : 4354685564936845355L;

      for (int var8 = 0; var8 < 256; var8++) {
         var6 = (var6 ^ var1[var8]) * -4658895280553007687L;
         var6 = (var6 ^ var2[var8]) * -7723592293110705685L;
         int var9 = var4[var8];
         var6 = (var6 ^ (var9 == 0 ? 0L : (long)System.identityHashCode(var5.get((var9 >>> 16) - 1)) << 16 | var9 & 65535)) * -4658895280553007687L;
         var6 ^= var6 >>> 31;
      }

      return this.mZkrfTSkyL(var6, var1, var2, var3, var4, var5);
   }

   private synchronized int mZkrfTSkyL(long var1, int[] var3, byte[] var4, boolean var5, int[] var6, List<TextureAtlasSprite> var7) {
      int var8 = this.fXsxZIuXzZ.get(var1);
      if (var8 >= 0) {
         return var8;
      }

      if (this.fSVrPnXhsg < 512) {
         var8 = 15872 + this.fSVrPnXhsg++;
      } else {
         if (this.count >= 15872) {
            return 0;
         }

         var8 = this.count++;
         this.fLrxiqleMK.add(new CAbkHtDDTE.NObgveQsED(var8, (int[])var3.clone(), (byte[])var4.clone(), var5));
      }

      this.fXsxZIuXzZ.put(var1, var8);
      CAbkHtDDTE.NFkKqrFCnu var9 = new CAbkHtDDTE.NFkKqrFCnu(
         var8, (int[])var3.clone(), (byte[])var4.clone(), var5, var7.toArray(TextureAtlasSprite[]::new), (int[])var6.clone()
      );
      this.fGJOqrNqQY.add(var9);
      if (var8 >= 15872) {
         var9.queued = true;
         this.blockQueue.add(var9);
      }

      return var8;
   }

   public synchronized int mWvmpnymmu() {
      return this.fGJOqrNqQY.size();
   }

   public synchronized void mYrwKoqmll() {
      if (!this.fGJOqrNqQY.isEmpty()) {
         int var1 = ++this.feomufdNVH;
         ArrayList var2 = this.fPuSWZKseH;
         var2.clear();

         for (int var3 = this.fkBXMroyOJ; var3 < this.fGJOqrNqQY.size(); var3++) {
            CAbkHtDDTE.NFkKqrFCnu var4 = this.fGJOqrNqQY.get(var3);
            var4.ftVJZwwgOp = new CAbkHtDDTE.NwBsPiXlgw[var4.fskgqmMWlk.length];

            for (int var5 = 0; var5 < var4.fskgqmMWlk.length; var5++) {
               TextureAtlasSprite var6 = var4.fskgqmMWlk[var5];
               CAbkHtDDTE.NwBsPiXlgw var7 = this.fXvvBWjwPP.get(var6);
               if (var7 == null) {
                  var7 = new CAbkHtDDTE.NwBsPiXlgw(var6, CyQrOdxEIL.mcQctnawMn(var6.contents()));
                  this.fXvvBWjwPP.put(var6, var7);
                  this.fmsplGOMzn.add(var7);
               }

               var7.tiles.add(var4);
               var4.ftVJZwwgOp[var5] = var7;
            }

            var4.fSzEBONUOB = var1;
            var2.add(var4);
         }

         this.fkBXMroyOJ = this.fGJOqrNqQY.size();
         int var15 = 0;

         for (int var17 = this.fmsplGOMzn.size(); var15 < var17; var15++) {
            CAbkHtDDTE.NwBsPiXlgw var19 = this.fmsplGOMzn.get(var15);
            var19.fMtollsBzK = false;
            CyQrOdxEIL.NHmvcjPNCI var21 = var19.animation;
            if (var21 != null) {
               int[] var23 = CyQrOdxEIL.mKtCryGKow(var19.fYxZjMZNfg, var21);
               int var8 = var23 == null ? var21.frames()[0] : var23[0];
               int var9 = var23 == null ? var8 : var23[1];
               int var10 = var23 == null ? 0 : var23[2];
               int var11 = var8 << 20 | var9 << 9 | var10;
               if (var11 != var19.fCsHQVtEMy) {
                  var19.fCsHQVtEMy = var11;
                  var19.fLIOlGkrnA = var8;
                  var19.fbChaNqgSu = var9;
                  var19.fHlzqXbgTp = var10;
                  var19.fMtollsBzK = true;
                  int var12 = 0;

                  for (int var13 = var19.tiles.size(); var12 < var13; var12++) {
                     CAbkHtDDTE.NFkKqrFCnu var14 = var19.tiles.get(var12);
                     if (var14.fSzEBONUOB != var1) {
                        var14.fSzEBONUOB = var1;
                        var2.add(var14);
                     }
                  }
               }
            }
         }

         if (!var2.isEmpty()) {
            fTZQMEWCIH.incrementAndGet();
            var15 = 0;

            for (int var18 = var2.size(); var15 < var18; var15++) {
               CAbkHtDDTE.NFkKqrFCnu var20 = (CAbkHtDDTE.NFkKqrFCnu)var2.get(var15);
               boolean var22 = var20.fGNCZNABdF;
               var20.fGNCZNABdF = false;
               int[] var24 = var20.fGthJhEQgQ;
               int[] var25 = var20.source;
               boolean var26 = false;

               for (int var27 = 0; var27 < 256; var27++) {
                  int var28 = var25[var27];
                  if (var28 != 0) {
                     CAbkHtDDTE.NwBsPiXlgw var29 = var20.ftVJZwwgOp[(var28 >>> 16) - 1];
                     if (var29.animation != null && (var22 || var29.fMtollsBzK)) {
                        int var30 = CyQrOdxEIL.mIPCbzXiIV(
                           var29.animation, var29.fLIOlGkrnA, var29.fbChaNqgSu, var29.fHlzqXbgTp, var28 & 0xFF, var28 >> 8 & 0xFF
                        );
                        if (var24[var27] != var30) {
                           var24[var27] = var30;
                           var26 = true;
                        }
                     }
                  }
               }

               if (var26) {
                  if (var20.fKcpreaLUo >= 15872) {
                     if (!var20.queued) {
                        var20.queued = true;
                        this.blockQueue.add(var20);
                     }
                  } else {
                     this.fLrxiqleMK.add(new CAbkHtDDTE.NObgveQsED(var20.fKcpreaLUo, (int[])var24.clone(), var20.fLbznXCYIA, var20.leaves));
                  }

                  fiSAYUVyje.incrementAndGet();
               }
            }
         }
      }
   }

   public synchronized List<CAbkHtDDTE.NObgveQsED> mpInLArvii() {
      if (this.blockQueue.isEmpty()) {
         return null;
      }

      ArrayList var1 = new ArrayList(this.blockQueue.size());

      for (CAbkHtDDTE.NFkKqrFCnu var3 : this.blockQueue) {
         var3.queued = false;
         var1.add(new CAbkHtDDTE.NObgveQsED(var3.fKcpreaLUo, (int[])var3.fGthJhEQgQ.clone(), var3.fLbznXCYIA, var3.leaves));
      }

      this.blockQueue.clear();
      return var1;
   }

   public CAbkHtDDTE.NObgveQsED mKVPHtGoDb() {
      return this.fLrxiqleMK.poll();
   }

   public synchronized int count() {
      return this.count;
   }

   private static final class NFkKqrFCnu {
      final int fKcpreaLUo;
      final int[] fGthJhEQgQ;
      final byte[] fLbznXCYIA;
      final boolean leaves;
      final TextureAtlasSprite[] fskgqmMWlk;
      final int[] source;
      CAbkHtDDTE.NwBsPiXlgw[] ftVJZwwgOp;
      int fSzEBONUOB;
      boolean fGNCZNABdF = true;
      boolean queued;

      NFkKqrFCnu(int var1, int[] var2, byte[] var3, boolean var4, TextureAtlasSprite[] var5, int[] var6) {
         this.fKcpreaLUo = var1;
         this.fGthJhEQgQ = var2;
         this.fLbznXCYIA = var3;
         this.leaves = var4;
         this.fskgqmMWlk = var5;
         this.source = var6;
      }
   }

   public record NObgveQsED(int slot, int[] argb, byte[] mask, boolean leaves) {
   }

   private static final class NwBsPiXlgw {
      final TextureAtlasSprite fYxZjMZNfg;
      final CyQrOdxEIL.@Nullable NHmvcjPNCI animation;
      final ArrayList<CAbkHtDDTE.NFkKqrFCnu> tiles = new ArrayList<>();
      int fCsHQVtEMy = -1;
      int fLIOlGkrnA;
      int fbChaNqgSu;
      int fHlzqXbgTp;
      boolean fMtollsBzK;

      NwBsPiXlgw(TextureAtlasSprite var1, CyQrOdxEIL.@Nullable NHmvcjPNCI var2) {
         this.fYxZjMZNfg = var1;
         this.animation = var2;
      }
   }
}
