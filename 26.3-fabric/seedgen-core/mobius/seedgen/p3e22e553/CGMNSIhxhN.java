package mobius.seedgen.p3e22e553;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CGMNSIhxhN {
   private static final int fWhJMwijGp = 2;
   private static final int flcwZcoYBu = 1;
   private static final int fVywRtZJhQ = 3;

   private CGMNSIhxhN() {
   }

   public static int mapMrVLhjx(CTEFAUumhQ.Piece var0) {
      return switch (var0) {
         case BRIDGE_STRAIGHT, BRIDGE_CROSSING, BRIDGE_END_FILLER, CASTLE_ENTRANCE, CASTLE_STALK_ROOM -> 3;
         default -> 0;
      };
   }

   public static boolean mxUqyrUPRH(CTEFAUumhQ.Piece var0) {
      return switch (var0) {
         case BRIDGE_STRAIGHT, BRIDGE_CROSSING, BRIDGE_END_FILLER -> false;
         default -> true;
      };
   }

   public static boolean mQrWPRrirH(CTEFAUumhQ.NeMSmxcfTm var0, int var1, int var2) {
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

   public static int mMBaThxqMU(CTEFAUumhQ.NeMSmxcfTm var0) {
      return var0.minY() + mapMrVLhjx(var0.type());
   }

   public static int meMIIYxUht(CTEFAUumhQ.NeMSmxcfTm var0) {
      return mxUqyrUPRH(var0.type()) ? var0.maxY() + 1 : mMBaThxqMU(var0) + 1 + 2;
   }

   public static int mqcgFpCXtl(
      CuqBXpKLyW var0,
      CTEFAUumhQ.NeMSmxcfTm var1,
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
      int var13 = mMBaThxqMU(var1);
      boolean var14 = var3 - var1.minX() < 1 || var1.maxX() - var3 < 1 || var4 - var1.minZ() < 1 || var1.maxZ() - var4 < 1;
      int var15 = mxUqyrUPRH(var1.type()) ? var1.maxY() + 1 : var13 + 1 + 2;
      int var16 = mUooioFExM(var0, var5, var2 ? var5 : var13, var13 + 1, var6, var7, var8, var9, var10, var11, var12);
      if (var14) {
         var16 = mUooioFExM(var0, var16, var13 + 1, var15, var6, var7, var8, var9, var10, var11, var12);
      } else if (mxUqyrUPRH(var1.type())) {
         var16 = mUooioFExM(var0, var16, var1.maxY(), var1.maxY() + 1, var6, var7, var8, var9, var10, var11, var12);
      }

      return var16;
   }

   private static int mUooioFExM(
      CuqBXpKLyW var0, int var1, int var2, int var3, int var4, int var5, BlockState var6, BlockState var7, Holder<Biome> var8, int var9, int var10
   ) {
      int var11 = Math.max(var1, var2);
      int var12 = Math.min(var4, var3);
      if (var12 <= var11) {
         return var1;
      }

      if (var11 > var1) {
         var0.mbpLCfUVPZ(var1 - var5, var11 - var5, var7, var8, var9, var10);
      }

      var0.mbpLCfUVPZ(var11 - var5, var12 - var5, var6, var8, var9, var10);
      return var12;
   }
}
