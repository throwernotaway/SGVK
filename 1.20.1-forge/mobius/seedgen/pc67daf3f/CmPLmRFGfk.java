package mobius.seedgen.pc67daf3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class CmPLmRFGfk {
   private static final int fYDVEhfIGp = 64;
   private static final int fyRptUwnvE = 48;
   private static final int fhKGHRaTzv = 70;
   private static final int fZZIvdEsof = 112;
   private static final int fEYmXBjDYE = 30;
   private static final int fmpIzyZbkr = 5;
   private static final int foVgOROwcJ = 10;
   public static final int fsxZbyudWc = 0;
   public static final int fCJzQsRhpM = 1;
   public static final int fHffjudAKP = 2;
   public static final int fGsEVikCje = 3;

   private CmPLmRFGfk() {
   }

   private static List<CmPLmRFGfk.NWyoGGmhyz> mApWFCooSe() {
      ArrayList var0 = new ArrayList(6);
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.BRIDGE_STRAIGHT, 30, 0, true));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.BRIDGE_CROSSING, 10, 4, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.ROOM_CROSSING, 10, 4, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.STAIRS_ROOM, 10, 3, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.MONSTER_THRONE, 5, 2, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.CASTLE_ENTRANCE, 5, 1, false));
      return var0;
   }

   private static List<CmPLmRFGfk.NWyoGGmhyz> mLKpiSzotX() {
      ArrayList var0 = new ArrayList(7);
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.SMALL_CORRIDOR, 25, 0, true));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.SMALL_CORRIDOR_CROSSING, 15, 5, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.SMALL_CORRIDOR_RIGHT, 5, 10, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.SMALL_CORRIDOR_LEFT, 5, 10, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.CORRIDOR_STAIRS, 10, 3, true));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.CORRIDOR_T_BALCONY, 7, 2, false));
      var0.add(new CmPLmRFGfk.NWyoGGmhyz(CmPLmRFGfk.Piece.CASTLE_STALK_ROOM, 5, 2, false));
      return var0;
   }

   public static CmPLmRFGfk.NWSFLhzbae mHcKuRHBVg(long var0, int var2, int var3) {
      Random var4 = mRyfIrpoym(var0, var2, var3);
      CmPLmRFGfk.NdmueIDxoZ var5 = new CmPLmRFGfk.NdmueIDxoZ(var4);
      int var6 = var2 << 4;
      int var7 = var3 << 4;
      int var8 = menVIwECoR(var4);
      CmPLmRFGfk.NuuiotFtZu var9 = new CmPLmRFGfk.NuuiotFtZu(CmPLmRFGfk.Piece.BRIDGE_CROSSING, var6, 64, var7, var6 + 18, 73, var7 + 18, var8, 0);
      var5.fgcfupvvhF = var9.minX();
      var5.fzZvmzwCCb = var9.minZ();
      var5.fIWHuShgTR.add(var9);
      mLowrhWSGK(var5, var9);

      while (!var5.fugbteylVP.isEmpty()) {
         mLowrhWSGK(var5, var5.fugbteylVP.remove(var4.nextInt(var5.fugbteylVP.size())));
      }

      mnJtmwZKrX(var5, var4);
      return new CmPLmRFGfk.NWSFLhzbae(var5.fIWHuShgTR);
   }

   private static void mLowrhWSGK(CmPLmRFGfk.NdmueIDxoZ var0, CmPLmRFGfk.NuuiotFtZu var1) {
      int var2 = var1.genDepth();
      switch (var1.type()) {
         case BRIDGE_STRAIGHT:
            mJckOSwqVO(var0, var1, var2, 1, 3, false);
            break;
         case BRIDGE_CROSSING:
            mJckOSwqVO(var0, var1, var2, 8, 3, false);
            moMshbcKev(var0, var1, var2, 3, 8, false);
            mUJLwhOleA(var0, var1, var2, 3, 8, false);
         case BRIDGE_END_FILLER:
         case MONSTER_THRONE:
         default:
            break;
         case ROOM_CROSSING:
            mJckOSwqVO(var0, var1, var2, 2, 0, false);
            moMshbcKev(var0, var1, var2, 0, 2, false);
            mUJLwhOleA(var0, var1, var2, 0, 2, false);
            break;
         case STAIRS_ROOM:
            mUJLwhOleA(var0, var1, var2, 6, 2, false);
            break;
         case CASTLE_ENTRANCE:
            mJckOSwqVO(var0, var1, var2, 5, 3, true);
            break;
         case CASTLE_STALK_ROOM:
            mJckOSwqVO(var0, var1, var2, 5, 3, true);
            mJckOSwqVO(var0, var1, var2, 5, 11, true);
            break;
         case CORRIDOR_STAIRS:
         case SMALL_CORRIDOR:
            mJckOSwqVO(var0, var1, var2, 1, 0, true);
            break;
         case CORRIDOR_T_BALCONY:
            int var3 = var1.facing() != 3 && var1.facing() != 0 ? 1 : 5;
            moMshbcKev(var0, var1, var2, 0, var3, var0.fQisObHgmF.nextInt(8) > 0);
            mUJLwhOleA(var0, var1, var2, 0, var3, var0.fQisObHgmF.nextInt(8) > 0);
            break;
         case SMALL_CORRIDOR_CROSSING:
            mJckOSwqVO(var0, var1, var2, 1, 0, true);
            moMshbcKev(var0, var1, var2, 0, 1, true);
            mUJLwhOleA(var0, var1, var2, 0, 1, true);
            break;
         case SMALL_CORRIDOR_LEFT:
            moMshbcKev(var0, var1, var2, 0, 1, true);
            break;
         case SMALL_CORRIDOR_RIGHT:
            mUJLwhOleA(var0, var1, var2, 0, 1, true);
      }
   }

   private static void mJckOSwqVO(CmPLmRFGfk.NdmueIDxoZ var0, CmPLmRFGfk.NuuiotFtZu var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
            mMEYLaquCB(var0, var1.minX() + var3, var1.minY() + var4, var1.minZ() - 1, 0, var2, var5);
            break;
         case 1:
         default:
            mMEYLaquCB(var0, var1.maxX() + 1, var1.minY() + var4, var1.minZ() + var3, 1, var2, var5);
            break;
         case 2:
            mMEYLaquCB(var0, var1.minX() + var3, var1.minY() + var4, var1.maxZ() + 1, 2, var2, var5);
            break;
         case 3:
            mMEYLaquCB(var0, var1.minX() - 1, var1.minY() + var4, var1.minZ() + var3, 3, var2, var5);
      }
   }

   private static void moMshbcKev(CmPLmRFGfk.NdmueIDxoZ var0, CmPLmRFGfk.NuuiotFtZu var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
         case 2:
            mMEYLaquCB(var0, var1.minX() - 1, var1.minY() + var3, var1.minZ() + var4, 3, var2, var5);
            break;
         default:
            mMEYLaquCB(var0, var1.minX() + var4, var1.minY() + var3, var1.minZ() - 1, 0, var2, var5);
      }
   }

   private static void mUJLwhOleA(CmPLmRFGfk.NdmueIDxoZ var0, CmPLmRFGfk.NuuiotFtZu var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
         case 2:
            mMEYLaquCB(var0, var1.maxX() + 1, var1.minY() + var3, var1.minZ() + var4, 1, var2, var5);
            break;
         default:
            mMEYLaquCB(var0, var1.minX() + var4, var1.minY() + var3, var1.maxZ() + 1, 2, var2, var5);
      }
   }

   private static void mMEYLaquCB(CmPLmRFGfk.NdmueIDxoZ var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (Math.abs(var1 - var0.fgcfupvvhF) <= 112 && Math.abs(var3 - var0.fzZvmzwCCb) <= 112) {
         List var7 = var6 ? var0.fRAbCAHZEe : var0.fhuXNpDeIG;
         CmPLmRFGfk.NuuiotFtZu var8 = mZlohPoeIj(var0, var7, var1, var2, var3, var4, var5 + 1);
         if (var8 != null) {
            var0.fugbteylVP.add(var8);
         }
      } else {
         place(var0, CmPLmRFGfk.Piece.BRIDGE_END_FILLER, var1, var2, var3, var4, var5);
      }
   }

   private static CmPLmRFGfk.NuuiotFtZu mZlohPoeIj(
      CmPLmRFGfk.NdmueIDxoZ var0, List<CmPLmRFGfk.NWyoGGmhyz> var1, int var2, int var3, int var4, int var5, int var6
   ) {
      int var7 = mFNIftWXMY(var1);
      if (var7 > 0 && var6 <= 30) {
         for (int var8 = 0; var8 < 5; var8++) {
            int var9 = var0.fQisObHgmF.nextInt(var7);

            for (CmPLmRFGfk.NWyoGGmhyz var11 : var1) {
               var9 -= var11.weight;
               if (var9 < 0) {
                  if (!var11.mQBahfjZTe() || var11 == var0.fTsvjWeLqb && !var11.fLkTVtVXdx) {
                     break;
                  }

                  CmPLmRFGfk.NuuiotFtZu var12 = place(var0, var11.type, var2, var3, var4, var5, var6);
                  if (var12 != null) {
                     var11.fjMXtrXViB++;
                     var0.fTsvjWeLqb = var11;
                     if (!var11.mQBahfjZTe()) {
                        var1.remove(var11);
                     }

                     return var12;
                  }
                  break;
               }
            }
         }
      }

      return place(var0, CmPLmRFGfk.Piece.BRIDGE_END_FILLER, var2, var3, var4, var5, var6);
   }

   private static int mFNIftWXMY(List<CmPLmRFGfk.NWyoGGmhyz> var0) {
      boolean var1 = false;
      int var2 = 0;

      for (CmPLmRFGfk.NWyoGGmhyz var4 : var0) {
         if (var4.fasvCAFhPK > 0 && var4.fjMXtrXViB < var4.fasvCAFhPK) {
            var1 = true;
         }

         var2 += var4.weight;
      }

      return var1 ? var2 : -1;
   }

   private static CmPLmRFGfk.NuuiotFtZu place(CmPLmRFGfk.NdmueIDxoZ var0, CmPLmRFGfk.Piece var1, int var2, int var3, int var4, int var5, int var6) {
      CmPLmRFGfk.NuuiotFtZu var7 = mgjlhbAaWD(var1, var2, var3, var4, var5, var6);
      if (var7.minY() <= 10) {
         return null;
      }

      for (CmPLmRFGfk.NuuiotFtZu var9 : var0.fIWHuShgTR) {
         if (mtzinBwVOF(var7, var9)) {
            return null;
         }
      }

      var0.fIWHuShgTR.add(var7);
      return var7;
   }

   private static boolean mtzinBwVOF(CmPLmRFGfk.NuuiotFtZu var0, CmPLmRFGfk.NuuiotFtZu var1) {
      return var0.maxX() >= var1.minX()
         && var0.minX() <= var1.maxX()
         && var0.maxY() >= var1.minY()
         && var0.minY() <= var1.maxY()
         && var0.maxZ() >= var1.minZ()
         && var0.minZ() <= var1.maxZ();
   }

   private static CmPLmRFGfk.NuuiotFtZu mgjlhbAaWD(CmPLmRFGfk.Piece var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var0.offsetX;
      int var7 = var0.offsetY;
      int var8 = var0.offsetZ;
      int var9 = var0.width;
      int var10 = var0.height;
      int var11 = var0.depth;

      return switch (var4) {
         case 0 -> new CmPLmRFGfk.NuuiotFtZu(
            var0, var1 + var6, var2 + var7, var3 - var11 + 1 + var8, var1 + var9 - 1 + var6, var2 + var10 - 1 + var7, var3 + var8, var4, var5
         );
         case 1 -> new CmPLmRFGfk.NuuiotFtZu(
            var0, var1 + var8, var2 + var7, var3 + var6, var1 + var11 - 1 + var8, var2 + var10 - 1 + var7, var3 + var9 - 1 + var6, var4, var5
         );
         default -> new CmPLmRFGfk.NuuiotFtZu(
            var0, var1 + var6, var2 + var7, var3 + var8, var1 + var9 - 1 + var6, var2 + var10 - 1 + var7, var3 + var11 - 1 + var8, var4, var5
         );
         case 3 -> new CmPLmRFGfk.NuuiotFtZu(
            var0, var1 - var11 + 1 + var8, var2 + var7, var3 + var6, var1 + var8, var2 + var10 - 1 + var7, var3 + var9 - 1 + var6, var4, var5
         );
      };
   }

   private static void mnJtmwZKrX(CmPLmRFGfk.NdmueIDxoZ var0, Random var1) {
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MIN_VALUE;

      for (CmPLmRFGfk.NuuiotFtZu var5 : var0.fIWHuShgTR) {
         var2 = Math.min(var2, var5.minY());
         var3 = Math.max(var3, var5.maxY());
      }

      int var9 = 23 - (var3 - var2 + 1);
      int var10 = var9 > 1 ? 48 + var1.nextInt(var9) : 48;
      int var6 = var10 - var2;
      if (var6 != 0) {
         for (int var7 = 0; var7 < var0.fIWHuShgTR.size(); var7++) {
            CmPLmRFGfk.NuuiotFtZu var8 = var0.fIWHuShgTR.get(var7);
            var0.fIWHuShgTR
               .set(
                  var7,
                  new CmPLmRFGfk.NuuiotFtZu(
                     var8.type(), var8.minX(), var8.minY() + var6, var8.minZ(), var8.maxX(), var8.maxY() + var6, var8.maxZ(), var8.facing(), var8.genDepth()
                  )
               );
         }
      }
   }

   private static Random mRyfIrpoym(long var0, int var2, int var3) {
      Random var4 = new Random(var0);
      long var5 = var4.nextLong();
      long var7 = var4.nextLong();
      var4.setSeed(var2 * var5 ^ var3 * var7 ^ var0);
      return var4;
   }

   private static int menVIwECoR(Random var0) {
      return var0.nextInt(4);
   }

   public static final class NWSFLhzbae {
      private final CmPLmRFGfk.NuuiotFtZu[] fxGONJGfiS;
      private final int fOTYxgmNnD;
      private final int fGvrbdwDkk;
      private final int fEztbzkGJL;
      private final int fUJQOgvIBN;

      NWSFLhzbae(List<CmPLmRFGfk.NuuiotFtZu> var1) {
         this.fxGONJGfiS = var1.toArray(new CmPLmRFGfk.NuuiotFtZu[0]);
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MIN_VALUE;

         for (CmPLmRFGfk.NuuiotFtZu var9 : this.fxGONJGfiS) {
            var2 = Math.min(var2, var9.minX());
            var3 = Math.min(var3, var9.minZ());
            var4 = Math.max(var4, var9.maxX());
            var5 = Math.max(var5, var9.maxZ());
         }

         this.fOTYxgmNnD = var2;
         this.fGvrbdwDkk = var3;
         this.fEztbzkGJL = var4;
         this.fUJQOgvIBN = var5;
      }

      public boolean mmtTsvpUyJ(int var1, int var2) {
         return var1 >= this.fOTYxgmNnD && var1 <= this.fEztbzkGJL && var2 >= this.fGvrbdwDkk && var2 <= this.fUJQOgvIBN;
      }

      public CmPLmRFGfk.NuuiotFtZu mzZCwfdkNM(int var1, int var2) {
         if (!this.mmtTsvpUyJ(var1, var2)) {
            return null;
         }

         for (CmPLmRFGfk.NuuiotFtZu var6 : this.fxGONJGfiS) {
            if (var6.covers(var1, var2)) {
               return var6;
            }
         }

         return null;
      }

      public int mjIQKeNnXf() {
         return this.fxGONJGfiS.length;
      }
   }

   private static final class NWyoGGmhyz {
      final CmPLmRFGfk.Piece type;
      final int weight;
      final int fasvCAFhPK;
      final boolean fLkTVtVXdx;
      int fjMXtrXViB;

      NWyoGGmhyz(CmPLmRFGfk.Piece var1, int var2, int var3, boolean var4) {
         this.type = var1;
         this.weight = var2;
         this.fasvCAFhPK = var3;
         this.fLkTVtVXdx = var4;
      }

      boolean mQBahfjZTe() {
         return this.fasvCAFhPK == 0 || this.fjMXtrXViB < this.fasvCAFhPK;
      }
   }

   private static final class NdmueIDxoZ {
      final Random fQisObHgmF;
      final List<CmPLmRFGfk.NWyoGGmhyz> fhuXNpDeIG = CmPLmRFGfk.mApWFCooSe();
      final List<CmPLmRFGfk.NWyoGGmhyz> fRAbCAHZEe = CmPLmRFGfk.mLKpiSzotX();
      final List<CmPLmRFGfk.NuuiotFtZu> fIWHuShgTR = new ArrayList<>();
      final List<CmPLmRFGfk.NuuiotFtZu> fugbteylVP = new ArrayList<>();
      CmPLmRFGfk.NWyoGGmhyz fTsvjWeLqb;
      int fgcfupvvhF;
      int fzZvmzwCCb;

      NdmueIDxoZ(Random var1) {
         this.fQisObHgmF = var1;
      }
   }

   public record NuuiotFtZu(CmPLmRFGfk.Piece type, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, int facing, int genDepth) {
      boolean covers(int var1, int var2) {
         return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
      }
   }

   public enum Piece {
      BRIDGE_STRAIGHT(-1, -3, 0, 5, 10, 19),
      BRIDGE_CROSSING(-8, -3, 0, 19, 10, 19),
      BRIDGE_END_FILLER(-1, -3, 0, 5, 10, 8),
      ROOM_CROSSING(-2, 0, 0, 7, 9, 7),
      STAIRS_ROOM(-2, 0, 0, 7, 11, 7),
      CASTLE_ENTRANCE(-5, -3, 0, 13, 14, 13),
      CASTLE_STALK_ROOM(-5, -3, 0, 13, 14, 13),
      MONSTER_THRONE(-2, 0, 0, 7, 8, 9),
      CORRIDOR_STAIRS(-1, -7, 0, 5, 14, 10),
      CORRIDOR_T_BALCONY(-3, 0, 0, 9, 7, 9),
      SMALL_CORRIDOR(-1, 0, 0, 5, 7, 5),
      SMALL_CORRIDOR_CROSSING(-1, 0, 0, 5, 7, 5),
      SMALL_CORRIDOR_LEFT(-1, 0, 0, 5, 7, 5),
      SMALL_CORRIDOR_RIGHT(-1, 0, 0, 5, 7, 5);

      final int offsetX;
      final int offsetY;
      final int offsetZ;
      final int width;
      final int height;
      final int depth;

      Piece(int var3, int var4, int var5, int var6, int var7, int var8) {
         this.offsetX = var3;
         this.offsetY = var4;
         this.offsetZ = var5;
         this.width = var6;
         this.height = var7;
         this.depth = var8;
      }
   }
}
