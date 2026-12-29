package mobius.seedgen.p3e22e553;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class CTEFAUumhQ {
   private static final int fwfVaTSnCJ = 64;
   private static final int fFWNNbNHvz = 48;
   private static final int fsYpsvCxxG = 70;
   private static final int fVPemVHoyr = 112;
   private static final int fpCHUnuWvY = 30;
   private static final int fXqiytUPlH = 5;
   private static final int ftXunWtzZF = 10;
   public static final int fFdAQWczZK = 0;
   public static final int fbFIPaNtcG = 1;
   public static final int fPuBvfAuYz = 2;
   public static final int fGpetRjHSj = 3;

   private CTEFAUumhQ() {
   }

   private static List<CTEFAUumhQ.NwWgqTjWCn> mzpVcGPban() {
      ArrayList var0 = new ArrayList(6);
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.BRIDGE_STRAIGHT, 30, 0, true));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.BRIDGE_CROSSING, 10, 4, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.ROOM_CROSSING, 10, 4, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.STAIRS_ROOM, 10, 3, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.MONSTER_THRONE, 5, 2, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.CASTLE_ENTRANCE, 5, 1, false));
      return var0;
   }

   private static List<CTEFAUumhQ.NwWgqTjWCn> mOxnJQxrzD() {
      ArrayList var0 = new ArrayList(7);
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.SMALL_CORRIDOR, 25, 0, true));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.SMALL_CORRIDOR_CROSSING, 15, 5, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.SMALL_CORRIDOR_RIGHT, 5, 10, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.SMALL_CORRIDOR_LEFT, 5, 10, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.CORRIDOR_STAIRS, 10, 3, true));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.CORRIDOR_T_BALCONY, 7, 2, false));
      var0.add(new CTEFAUumhQ.NwWgqTjWCn(CTEFAUumhQ.Piece.CASTLE_STALK_ROOM, 5, 2, false));
      return var0;
   }

   public static CTEFAUumhQ.NjjftppPxu mjWXZcSwHe(long var0, int var2, int var3) {
      Random var4 = mKXUIpPbGe(var0, var2, var3);
      CTEFAUumhQ.NDCfViHhKY var5 = new CTEFAUumhQ.NDCfViHhKY(var4);
      int var6 = var2 << 4;
      int var7 = var3 << 4;
      int var8 = mTKfXIKjHq(var4);
      CTEFAUumhQ.NeMSmxcfTm var9 = new CTEFAUumhQ.NeMSmxcfTm(CTEFAUumhQ.Piece.BRIDGE_CROSSING, var6, 64, var7, var6 + 18, 73, var7 + 18, var8, 0);
      var5.fuymseolBt = var9.minX();
      var5.foXtFTqcXT = var9.minZ();
      var5.fjARJQKugP.add(var9);
      mYYthwkKLo(var5, var9);

      while (!var5.fbFuCQkYEJ.isEmpty()) {
         mYYthwkKLo(var5, var5.fbFuCQkYEJ.remove(var4.nextInt(var5.fbFuCQkYEJ.size())));
      }

      mqbEnnVZXr(var5, var4);
      return new CTEFAUumhQ.NjjftppPxu(var5.fjARJQKugP);
   }

   private static void mYYthwkKLo(CTEFAUumhQ.NDCfViHhKY var0, CTEFAUumhQ.NeMSmxcfTm var1) {
      int var2 = var1.genDepth();
      switch (var1.type()) {
         case BRIDGE_STRAIGHT:
            mucfSxahqe(var0, var1, var2, 1, 3, false);
            break;
         case BRIDGE_CROSSING:
            mucfSxahqe(var0, var1, var2, 8, 3, false);
            mTqNTlOZuM(var0, var1, var2, 3, 8, false);
            muLAjnNjPw(var0, var1, var2, 3, 8, false);
         case BRIDGE_END_FILLER:
         case MONSTER_THRONE:
         default:
            break;
         case ROOM_CROSSING:
            mucfSxahqe(var0, var1, var2, 2, 0, false);
            mTqNTlOZuM(var0, var1, var2, 0, 2, false);
            muLAjnNjPw(var0, var1, var2, 0, 2, false);
            break;
         case STAIRS_ROOM:
            muLAjnNjPw(var0, var1, var2, 6, 2, false);
            break;
         case CASTLE_ENTRANCE:
            mucfSxahqe(var0, var1, var2, 5, 3, true);
            break;
         case CASTLE_STALK_ROOM:
            mucfSxahqe(var0, var1, var2, 5, 3, true);
            mucfSxahqe(var0, var1, var2, 5, 11, true);
            break;
         case CORRIDOR_STAIRS:
         case SMALL_CORRIDOR:
            mucfSxahqe(var0, var1, var2, 1, 0, true);
            break;
         case CORRIDOR_T_BALCONY:
            int var3 = var1.facing() != 3 && var1.facing() != 0 ? 1 : 5;
            mTqNTlOZuM(var0, var1, var2, 0, var3, var0.random.nextInt(8) > 0);
            muLAjnNjPw(var0, var1, var2, 0, var3, var0.random.nextInt(8) > 0);
            break;
         case SMALL_CORRIDOR_CROSSING:
            mucfSxahqe(var0, var1, var2, 1, 0, true);
            mTqNTlOZuM(var0, var1, var2, 0, 1, true);
            muLAjnNjPw(var0, var1, var2, 0, 1, true);
            break;
         case SMALL_CORRIDOR_LEFT:
            mTqNTlOZuM(var0, var1, var2, 0, 1, true);
            break;
         case SMALL_CORRIDOR_RIGHT:
            muLAjnNjPw(var0, var1, var2, 0, 1, true);
      }
   }

   private static void mucfSxahqe(CTEFAUumhQ.NDCfViHhKY var0, CTEFAUumhQ.NeMSmxcfTm var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
            mUZXvvotRH(var0, var1.minX() + var3, var1.minY() + var4, var1.minZ() - 1, 0, var2, var5);
            break;
         case 1:
         default:
            mUZXvvotRH(var0, var1.maxX() + 1, var1.minY() + var4, var1.minZ() + var3, 1, var2, var5);
            break;
         case 2:
            mUZXvvotRH(var0, var1.minX() + var3, var1.minY() + var4, var1.maxZ() + 1, 2, var2, var5);
            break;
         case 3:
            mUZXvvotRH(var0, var1.minX() - 1, var1.minY() + var4, var1.minZ() + var3, 3, var2, var5);
      }
   }

   private static void mTqNTlOZuM(CTEFAUumhQ.NDCfViHhKY var0, CTEFAUumhQ.NeMSmxcfTm var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
         case 2:
            mUZXvvotRH(var0, var1.minX() - 1, var1.minY() + var3, var1.minZ() + var4, 3, var2, var5);
            break;
         default:
            mUZXvvotRH(var0, var1.minX() + var4, var1.minY() + var3, var1.minZ() - 1, 0, var2, var5);
      }
   }

   private static void muLAjnNjPw(CTEFAUumhQ.NDCfViHhKY var0, CTEFAUumhQ.NeMSmxcfTm var1, int var2, int var3, int var4, boolean var5) {
      switch (var1.facing()) {
         case 0:
         case 2:
            mUZXvvotRH(var0, var1.maxX() + 1, var1.minY() + var3, var1.minZ() + var4, 1, var2, var5);
            break;
         default:
            mUZXvvotRH(var0, var1.minX() + var4, var1.minY() + var3, var1.maxZ() + 1, 2, var2, var5);
      }
   }

   private static void mUZXvvotRH(CTEFAUumhQ.NDCfViHhKY var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (Math.abs(var1 - var0.fuymseolBt) <= 112 && Math.abs(var3 - var0.foXtFTqcXT) <= 112) {
         List var7 = var6 ? var0.fegcRaqzqL : var0.fdKNIHqnxp;
         CTEFAUumhQ.NeMSmxcfTm var8 = mjrJHkhTFE(var0, var7, var1, var2, var3, var4, var5 + 1);
         if (var8 != null) {
            var0.fbFuCQkYEJ.add(var8);
         }
      } else {
         place(var0, CTEFAUumhQ.Piece.BRIDGE_END_FILLER, var1, var2, var3, var4, var5);
      }
   }

   private static CTEFAUumhQ.NeMSmxcfTm mjrJHkhTFE(
      CTEFAUumhQ.NDCfViHhKY var0, List<CTEFAUumhQ.NwWgqTjWCn> var1, int var2, int var3, int var4, int var5, int var6
   ) {
      int var7 = miBVLDiftk(var1);
      if (var7 > 0 && var6 <= 30) {
         for (int var8 = 0; var8 < 5; var8++) {
            int var9 = var0.random.nextInt(var7);

            for (CTEFAUumhQ.NwWgqTjWCn var11 : var1) {
               var9 -= var11.weight;
               if (var9 < 0) {
                  if (!var11.mnvcDEiWSE() || var11 == var0.fFXjsnwrrQ && !var11.fDBDdUHPmg) {
                     break;
                  }

                  CTEFAUumhQ.NeMSmxcfTm var12 = place(var0, var11.type, var2, var3, var4, var5, var6);
                  if (var12 != null) {
                     var11.foPbISKJYc++;
                     var0.fFXjsnwrrQ = var11;
                     if (!var11.mnvcDEiWSE()) {
                        var1.remove(var11);
                     }

                     return var12;
                  }
                  break;
               }
            }
         }
      }

      return place(var0, CTEFAUumhQ.Piece.BRIDGE_END_FILLER, var2, var3, var4, var5, var6);
   }

   private static int miBVLDiftk(List<CTEFAUumhQ.NwWgqTjWCn> var0) {
      boolean var1 = false;
      int var2 = 0;

      for (CTEFAUumhQ.NwWgqTjWCn var4 : var0) {
         if (var4.fwjKRAjOkp > 0 && var4.foPbISKJYc < var4.fwjKRAjOkp) {
            var1 = true;
         }

         var2 += var4.weight;
      }

      return var1 ? var2 : -1;
   }

   private static CTEFAUumhQ.NeMSmxcfTm place(CTEFAUumhQ.NDCfViHhKY var0, CTEFAUumhQ.Piece var1, int var2, int var3, int var4, int var5, int var6) {
      CTEFAUumhQ.NeMSmxcfTm var7 = mbbxRPueNa(var1, var2, var3, var4, var5, var6);
      if (var7.minY() <= 10) {
         return null;
      }

      for (CTEFAUumhQ.NeMSmxcfTm var9 : var0.fjARJQKugP) {
         if (mzUOCjihcG(var7, var9)) {
            return null;
         }
      }

      var0.fjARJQKugP.add(var7);
      return var7;
   }

   private static boolean mzUOCjihcG(CTEFAUumhQ.NeMSmxcfTm var0, CTEFAUumhQ.NeMSmxcfTm var1) {
      return var0.maxX() >= var1.minX()
         && var0.minX() <= var1.maxX()
         && var0.maxY() >= var1.minY()
         && var0.minY() <= var1.maxY()
         && var0.maxZ() >= var1.minZ()
         && var0.minZ() <= var1.maxZ();
   }

   private static CTEFAUumhQ.NeMSmxcfTm mbbxRPueNa(CTEFAUumhQ.Piece var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var0.offsetX;
      int var7 = var0.offsetY;
      int var8 = var0.offsetZ;
      int var9 = var0.width;
      int var10 = var0.height;
      int var11 = var0.depth;

      return switch (var4) {
         case 0 -> new CTEFAUumhQ.NeMSmxcfTm(
            var0, var1 + var6, var2 + var7, var3 - var11 + 1 + var8, var1 + var9 - 1 + var6, var2 + var10 - 1 + var7, var3 + var8, var4, var5
         );
         case 1 -> new CTEFAUumhQ.NeMSmxcfTm(
            var0, var1 + var8, var2 + var7, var3 + var6, var1 + var11 - 1 + var8, var2 + var10 - 1 + var7, var3 + var9 - 1 + var6, var4, var5
         );
         default -> new CTEFAUumhQ.NeMSmxcfTm(
            var0, var1 + var6, var2 + var7, var3 + var8, var1 + var9 - 1 + var6, var2 + var10 - 1 + var7, var3 + var11 - 1 + var8, var4, var5
         );
         case 3 -> new CTEFAUumhQ.NeMSmxcfTm(
            var0, var1 - var11 + 1 + var8, var2 + var7, var3 + var6, var1 + var8, var2 + var10 - 1 + var7, var3 + var9 - 1 + var6, var4, var5
         );
      };
   }

   private static void mqbEnnVZXr(CTEFAUumhQ.NDCfViHhKY var0, Random var1) {
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MIN_VALUE;

      for (CTEFAUumhQ.NeMSmxcfTm var5 : var0.fjARJQKugP) {
         var2 = Math.min(var2, var5.minY());
         var3 = Math.max(var3, var5.maxY());
      }

      int var9 = 23 - (var3 - var2 + 1);
      int var10 = var9 > 1 ? 48 + var1.nextInt(var9) : 48;
      int var6 = var10 - var2;
      if (var6 != 0) {
         for (int var7 = 0; var7 < var0.fjARJQKugP.size(); var7++) {
            CTEFAUumhQ.NeMSmxcfTm var8 = var0.fjARJQKugP.get(var7);
            var0.fjARJQKugP
               .set(
                  var7,
                  new CTEFAUumhQ.NeMSmxcfTm(
                     var8.type(), var8.minX(), var8.minY() + var6, var8.minZ(), var8.maxX(), var8.maxY() + var6, var8.maxZ(), var8.facing(), var8.genDepth()
                  )
               );
         }
      }
   }

   private static Random mKXUIpPbGe(long var0, int var2, int var3) {
      Random var4 = new Random(var0);
      long var5 = var4.nextLong();
      long var7 = var4.nextLong();
      var4.setSeed(var2 * var5 ^ var3 * var7 ^ var0);
      return var4;
   }

   private static int mTKfXIKjHq(Random var0) {
      return var0.nextInt(4);
   }

   private static final class NDCfViHhKY {
      final Random random;
      final List<CTEFAUumhQ.NwWgqTjWCn> fdKNIHqnxp = CTEFAUumhQ.mzpVcGPban();
      final List<CTEFAUumhQ.NwWgqTjWCn> fegcRaqzqL = CTEFAUumhQ.mOxnJQxrzD();
      final List<CTEFAUumhQ.NeMSmxcfTm> fjARJQKugP = new ArrayList<>();
      final List<CTEFAUumhQ.NeMSmxcfTm> fbFuCQkYEJ = new ArrayList<>();
      CTEFAUumhQ.NwWgqTjWCn fFXjsnwrrQ;
      int fuymseolBt;
      int foXtFTqcXT;

      NDCfViHhKY(Random var1) {
         this.random = var1;
      }
   }

   public record NeMSmxcfTm(CTEFAUumhQ.Piece type, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, int facing, int genDepth) {
      boolean covers(int var1, int var2) {
         return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
      }
   }

   public static final class NjjftppPxu {
      private final CTEFAUumhQ.NeMSmxcfTm[] fCBVACPuXL;
      private final int fppvBhZQHk;
      private final int fOsoistkKc;
      private final int fcFACcJOgF;
      private final int fywPCwKGFT;

      NjjftppPxu(List<CTEFAUumhQ.NeMSmxcfTm> var1) {
         this.fCBVACPuXL = var1.toArray(new CTEFAUumhQ.NeMSmxcfTm[0]);
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MIN_VALUE;

         for (CTEFAUumhQ.NeMSmxcfTm var9 : this.fCBVACPuXL) {
            var2 = Math.min(var2, var9.minX());
            var3 = Math.min(var3, var9.minZ());
            var4 = Math.max(var4, var9.maxX());
            var5 = Math.max(var5, var9.maxZ());
         }

         this.fppvBhZQHk = var2;
         this.fOsoistkKc = var3;
         this.fcFACcJOgF = var4;
         this.fywPCwKGFT = var5;
      }

      public boolean mAhmZsocit(int var1, int var2) {
         return var1 >= this.fppvBhZQHk && var1 <= this.fcFACcJOgF && var2 >= this.fOsoistkKc && var2 <= this.fywPCwKGFT;
      }

      public CTEFAUumhQ.NeMSmxcfTm miDHyPPvUO(int var1, int var2) {
         if (!this.mAhmZsocit(var1, var2)) {
            return null;
         }

         for (CTEFAUumhQ.NeMSmxcfTm var6 : this.fCBVACPuXL) {
            if (var6.covers(var1, var2)) {
               return var6;
            }
         }

         return null;
      }

      public int mZDGjsxbFY() {
         return this.fCBVACPuXL.length;
      }
   }

   private static final class NwWgqTjWCn {
      final CTEFAUumhQ.Piece type;
      final int weight;
      final int fwjKRAjOkp;
      final boolean fDBDdUHPmg;
      int foPbISKJYc;

      NwWgqTjWCn(CTEFAUumhQ.Piece var1, int var2, int var3, boolean var4) {
         this.type = var1;
         this.weight = var2;
         this.fwjKRAjOkp = var3;
         this.fDBDdUHPmg = var4;
      }

      boolean mnvcDEiWSE() {
         return this.fwjKRAjOkp == 0 || this.foPbISKJYc < this.fwjKRAjOkp;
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

      Piece(int nullxx, int nullxxx, int nullxxxx, int nullxxxxx, int nullxxxxxx, int nullxxxxxxx) {
         this.offsetX = nullxx;
         this.offsetY = nullxxx;
         this.offsetZ = nullxxxx;
         this.width = nullxxxxx;
         this.height = nullxxxxxx;
         this.depth = nullxxxxxxx;
      }
   }
}
