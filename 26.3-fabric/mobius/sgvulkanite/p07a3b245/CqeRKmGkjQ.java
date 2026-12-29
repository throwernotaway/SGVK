package mobius.sgvulkanite.p07a3b245;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public final class CqeRKmGkjQ {
   private static final int fmGkXiYgjm = 5;
   private static final int fTrvabMyLo = 25;
   private static final int fRYucFjubT = 26;
   private static final int fPpxkwhxHi = 27;
   private static final int faiSsghtKh = 28;
   private static final int fonBagcLms = 30;
   private static final int fNfRQFTwiT = 32;
   private static final int fpTZHkKSWk = 59;
   private static final int fzWQZqmPRn = 71;
   private static final int fLPcNOmVIL = 2;
   private static final int fEoxaZCiQL = 3;
   private static final int fNDxyYwWtU = 33;
   private static final int fUyCjwHHhV = 34;
   private static final int fBrGXKfaun = 0;
   private static final int fSohZfYnlp = 2;
   private static final int fqylDalamo = 12;
   private static final int ftItLbrAmF = 5;

   private CqeRKmGkjQ() {
   }

   public static List<CqeRKmGkjQ.NKsvChaSwj> mDlImXDjWh(ByteBuffer var0) {
      IntBuffer var1 = var0.duplicate().order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      HashMap var4 = new HashMap();
      HashMap var5 = new HashMap();
      HashMap var6 = new HashMap();
      HashMap var7 = new HashMap();
      HashMap var8 = new HashMap();
      HashSet var9 = new HashSet();
      HashSet var10 = new HashSet();
      ArrayList var11 = new ArrayList();
      int var12 = 5;
      int var13 = var1.limit();

      while (var12 < var13) {
         int var14 = var1.get(var12);
         int var15 = var14 >>> 16;
         int var16 = var14 & 65535;
         if (var15 == 0) {
            break;
         }

         switch (var16) {
            case 5:
               var2.put(var1.get(var12 + 1), mVRbwkSuCq(var1, var12 + 2, var12 + var15));
               break;
            case 25:
               var6.put(var1.get(var12 + 1), new int[]{var1.get(var12 + 3), var1.get(var12 + 7)});
               break;
            case 26:
               var9.add(var1.get(var12 + 1));
               break;
            case 27:
               var7.put(var1.get(var12 + 1), var1.get(var12 + 2));
               break;
            case 28:
               var8.put(var1.get(var12 + 1), var1.get(var12 + 2));
               break;
            case 30:
               var10.add(var1.get(var12 + 1));
               break;
            case 32:
               var5.put(var1.get(var12 + 1), new int[]{var1.get(var12 + 2), var1.get(var12 + 3)});
               break;
            case 59:
               var11.add(new int[]{var1.get(var12 + 1), var1.get(var12 + 2), var1.get(var12 + 3)});
               break;
            case 71:
               int var17 = var1.get(var12 + 1);
               int var18 = var1.get(var12 + 2);
               if (var18 == 33) {
                  var3.put(var17, var12 + 3);
               } else if (var18 == 2 || var18 == 3) {
                  var4.put(var17, var18);
               }
         }

         var12 += var15;
      }

      ArrayList var23 = new ArrayList();

      for (int[] var25 : var11) {
         int var26 = var25[2];
         if (var26 == 0 || var26 == 2 || var26 == 12) {
            Integer var27 = (Integer)var3.get(var25[1]);
            int[] var19 = (int[])var5.get(var25[0]);
            if (var27 != null && var19 != null) {
               int var20 = var19[1];

               while (var8.containsKey(var20)) {
                  var20 = (Integer)var8.get(var20);
               }

               byte var21;
               if (var26 == 12) {
                  var21 = 7;
               } else if (var26 == 2) {
                  var21 = (byte)(var4.getOrDefault(var20, 2) == 3 ? 7 : 6);
               } else if (var7.containsKey(var20)) {
                  int[] var22 = (int[])var6.get(var7.get(var20));
                  var21 = (byte)(var22 != null && var22[0] == 5 ? 4 : 1);
               } else if (var6.containsKey(var20)) {
                  int[] var28 = (int[])var6.get(var20);
                  var21 = (byte)(var28[0] == 5 ? (var28[1] == 2 ? 5 : 4) : (var28[1] == 2 ? 3 : 2));
               } else {
                  if (!var9.contains(var20)) {
                     continue;
                  }

                  var21 = 0;
               }

               String var29 = var2.getOrDefault(var25[1], "");
               if (var29.isEmpty() && var10.contains(var20)) {
                  var29 = var2.getOrDefault(var20, "");
               }

               var23.add(new CqeRKmGkjQ.NKsvChaSwj(var29, var21, var1.get(var27), var27));
            }
         }
      }

      return var23;
   }

   public static void mNsfWqldEA(ByteBuffer var0, List<CqeRKmGkjQ.NKsvChaSwj> var1, Map<String, Integer> var2) {
      IntBuffer var3 = var0.duplicate().order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();

      for (CqeRKmGkjQ.NKsvChaSwj var5 : var1) {
         Integer var6 = (Integer)var2.get(var5.name());
         if (var6 != null) {
            var3.put(var5.word(), var6);
         }
      }

      int var7 = 5;

      while (var7 < var3.limit()) {
         int var8 = var3.get(var7);
         int var9 = var8 >>> 16;
         if (var9 == 0) {
            break;
         }

         if ((var8 & 65535) == 71 && var3.get(var7 + 2) == 34) {
            var3.put(var7 + 3, 0);
         }

         var7 += var9;
      }
   }

   private static String mVRbwkSuCq(IntBuffer var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = var1; var4 < var2; var4++) {
         int var5 = var0.get(var4);

         for (int var6 = 0; var6 < 4; var6++) {
            int var7 = var5 >>> 8 * var6 & 0xFF;
            if (var7 == 0) {
               return var3.toString();
            }

            var3.append((char)var7);
         }
      }

      return var3.toString();
   }

   public record NKsvChaSwj(String name, int type, int binding, int word) {
   }
}
