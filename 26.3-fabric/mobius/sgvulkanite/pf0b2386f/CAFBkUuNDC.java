package mobius.sgvulkanite.pf0b2386f;

final class CAFBkUuNDC {
   private CAFBkUuNDC() {
   }

   static byte[] mXsmpUvUTa(byte[] var0) {
      int var1 = 0;
      int var2 = 0;
      byte var3 = 0;

      while (true) {
         int var4 = var0[var1++] & 255;
         var2 |= (var4 & 127) << var3;
         if ((var4 & 128) == 0) {
            if (var2 >= 0 && var2 <= 67108864) {
               byte[] var10 = new byte[var2];
               var4 = 0;

               while (var1 < var0.length) {
                  int var5 = var0[var1++] & 255;
                  switch (var5 & 3) {
                     case 0:
                        int var14 = var5 >>> 2;
                        if (var14 >= 60) {
                           int var18 = var14 - 59;
                           var14 = 0;

                           for (int var8 = 0; var8 < var18; var8++) {
                              var14 |= (var0[var1++] & 255) << 8 * var8;
                           }
                        }

                        System.arraycopy(var0, var1, var10, var4, ++var14);
                        var1 += var14;
                        var4 += var14;
                        break;
                     case 1:
                        int var13 = (var5 >>> 2 & 7) + 4;
                        int var17 = (var5 & 224) << 3 | var0[var1++] & 255;
                        var4 = mwLyjnlByo(var10, var4, var17, var13);
                        break;
                     case 2:
                        int var12 = (var5 >>> 2) + 1;
                        int var16 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8;
                        var1 += 2;
                        var4 = mwLyjnlByo(var10, var4, var16, var12);
                        break;
                     default:
                        int var6 = (var5 >>> 2) + 1;
                        int var7 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8 | (var0[var1 + 2] & 255) << 16 | (var0[var1 + 3] & 255) << 24;
                        var1 += 4;
                        var4 = mwLyjnlByo(var10, var4, var7, var6);
                  }
               }

               return var10;
            } else {
               throw new IllegalArgumentException("snappy length " + var2);
            }
         }

         var3 += 7;
      }
   }

   private static int mwLyjnlByo(byte[] var0, int var1, int var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         var0[var1 + var4] = var0[var1 - var2 + var4];
      }

      return var1 + var3;
   }
}
