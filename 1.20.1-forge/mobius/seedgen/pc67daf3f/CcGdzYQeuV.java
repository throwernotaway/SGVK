package mobius.seedgen.pc67daf3f;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CcGdzYQeuV {
   private static final int fktiPfUCCj = 2;
   private static final int fAGpyrZths = 1;
   private static final int fDQwzETBHv = 3;

   private CcGdzYQeuV() {
   }

   public static int mYWRELZQlC(CmPLmRFGfk.Piece var0) {
      return switch (var0) {
         case BRIDGE_STRAIGHT, BRIDGE_CROSSING, BRIDGE_END_FILLER, CASTLE_ENTRANCE, CASTLE_STALK_ROOM -> 3;
         default -> 0;
      };
   }

   public static boolean mgBbgMQeYd(CmPLmRFGfk.Piece var0) {
      return switch (var0) {
         case BRIDGE_STRAIGHT, BRIDGE_CROSSING, BRIDGE_END_FILLER -> false;
         default -> true;
      };
   }

   public static boolean mQYQjvTYro(CmPLmRFGfk.NuuiotFtZu var0, int var1, int var2) {
      return switch (var0.type()) {
         case BRIDGE_STRAIGHT -> {
            boolean var3 = var0.maxZ() - var0.minZ() > var0.maxX() - var0.minX();
            int var4 = var3 ? var2 - var0.minZ() : var1 - var0.minX();
            int var5 = var3 ? var0.maxZ() - var2 : var0.maxX() - var1;
            yield var4 < 3 || var5 < 3;
         }
         case BRIDGE_CROSSING -> var1 - var0.minX() < 3 || var0.maxX() - var1 < 3 || var2 - var0.minZ() < 3 || var0.maxZ() - var2 < 3;
         case BRIDGE_END_FILLER -> false;
         default -> true;
      };
   }

   public static int mgxjOMSlwF(CmPLmRFGfk.NuuiotFtZu var0) {
      return var0.minY() + mYWRELZQlC(var0.type());
   }

   public static int mSUWjuUaZM(CmPLmRFGfk.NuuiotFtZu var0) {
      return mgBbgMQeYd(var0.type()) ? var0.maxY() + 1 : mgxjOMSlwF(var0) + 1 + 2;
   }

   public static int mZMJPeJOal(
      CbtZMaEVcB var0,
      CmPLmRFGfk.NuuiotFtZu var1,
      boolean var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      BlockState var8,
      BlockState var9,
      Holder<Biome> var10,
      int var11,
      int var12
   ) {
      int var13 = mgxjOMSlwF(var1);
      boolean var14 = var3 - var1.minX() < 1 || var1.maxX() - var3 < 1 || var4 - var1.minZ() < 1 || var1.maxZ() - var4 < 1;
      int var15 = mgBbgMQeYd(var1.type()) ? var1.maxY() + 1 : var13 + 1 + 2;
      int var16 = mEaYHselrl(var0, var5, var2 ? var5 : var13, var13 + 1, var6, var7, var8, var9, var10, var11, var12);
      if (var14) {
         var16 = mEaYHselrl(var0, var16, var13 + 1, var15, var6, var7, var8, var9, var10, var11, var12);
      } else if (mgBbgMQeYd(var1.type())) {
         var16 = mEaYHselrl(var0, var16, var1.maxY(), var1.maxY() + 1, var6, var7, var8, var9, var10, var11, var12);
      }

      return var16;
   }

   private static int mEaYHselrl(
      CbtZMaEVcB var0, int var1, int var2, int var3, int var4, int var5, BlockState var6, BlockState var7, Holder<Biome> var8, int var9, int var10
   ) {
      int var11 = Math.max(var1, var2);
      int var12 = Math.min(var4, var3);
      if (var12 <= var11) {
         return var1;
      }

      if (var11 > var1) {
         var0.mbRjKpuDpv(var1 - var5, var11 - var5, var7, var8, var9, var10);
      }

      var0.mbRjKpuDpv(var11 - var5, var12 - var5, var6, var8, var9, var10);
      return var12;
   }
}
