package mobius.seedgen.p3e22e553;

import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public final class CsjTOKJYhP {
   private static final int[] fgaDhHYVvO = new int[]{0, 1, 2, 7, 6, 3, 8, 5, 4};
   private static final int[][][] fYAVtSZoSS = new int[9][][];
   private static final int[][][] fAhjioXZrE = new int[9][][];
   public static final int fsSUweTOuI;
   public static volatile CsjTOKJYhP.NhLRQcnkeD source;
   private static final String fRQgrNARCt;

   private CsjTOKJYhP() {
   }

   private static int mOpKzHWENh(int var0, int var1, int var2, int var3) {
      int var4 = Math.max(Math.abs(var2), Math.abs(var3));

      for (int[] var8 : mNopgSRAxZ(var0 + var2, var1 + var3)) {
         var4 = Math.max(var4, mOpKzHWENh(var0, var1, var2 + var8[0], var3 + var8[1]));
      }

      return var4;
   }

   public static int mNJXnSJTvm(int var0, int var1) {
      return fgaDhHYVvO[Math.floorMod(var0, 3) + 3 * Math.floorMod(var1, 3)];
   }

   public static int[][] mNopgSRAxZ(int var0, int var1) {
      return fYAVtSZoSS[Math.floorMod(var0, 3) + 3 * Math.floorMod(var1, 3)];
   }

   public static int[][] mqOgdHjnNw(int var0, int var1) {
      return fAhjioXZrE[Math.floorMod(var0, 3) + 3 * Math.floorMod(var1, 3)];
   }

   public static boolean on(ResourceKey<Level> var0) {
      if (fRQgrNARCt != null) {
         return Boolean.parseBoolean(fRQgrNARCt);
      }

      CsjTOKJYhP.NhLRQcnkeD var1 = source;
      return var1 != null && var0 != null && var1.on(var0);
   }

   public static boolean mcconJpJnH(ResourceKey<Level> var0, int var1, int var2) {
      if (fRQgrNARCt != null) {
         return Boolean.parseBoolean(fRQgrNARCt);
      }

      CsjTOKJYhP.NhLRQcnkeD var3 = source;
      return var3 != null && var0 != null && var3.ordered(var0, var1, var2);
   }

   static {
      for (int var0 = 0; var0 < 9; var0++) {
         int var1 = var0 % 3;
         int var2 = var0 / 3;
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();

         for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -2; var6 <= 2; var6++) {
               if ((var5 != 0 || var6 != 0) && mNJXnSJTvm(var1 + var5, var2 + var6) < mNJXnSJTvm(var1, var2)) {
                  var3.add(new int[]{var5, var6});
               }

               if (Math.abs(var5) <= 1 && Math.abs(var6) <= 1) {
                  var4.add(new int[]{var5, var6});
               }
            }
         }

         Comparator var9 = Comparator.comparingInt(var2x -> mNJXnSJTvm(var1 + var2x[0], var2 + var2x[1]));
         var3.sort(var9);
         var4.sort(var9);
         fYAVtSZoSS[var0] = var3.toArray(int[][]::new);
         fAhjioXZrE[var0] = var4.toArray(int[][]::new);
      }

      int var7 = 0;

      for (int var8 = 0; var8 < 9; var8++) {
         var7 = Math.max(var7, mOpKzHWENh(var8 % 3, var8 / 3, 0, 0));
      }

      fsSUweTOuI = var7;
      fRQgrNARCt = System.getProperty("seedgen.featureorder");
   }

   public interface NhLRQcnkeD {
      boolean ordered(ResourceKey<Level> var1, int var2, int var3);

      boolean on(ResourceKey<Level> var1);
   }
}
