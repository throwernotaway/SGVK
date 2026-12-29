package mobius.seedgen.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public final class J17 {
   private J17() {
   }

   public static int clamp(long var0, int var2, int var3) {
      if (var2 > var3) {
         throw new IllegalArgumentException(var2 + " > " + var3);
      } else {
         return (int)Math.min(var3, Math.max(var0, var2));
      }
   }

   public static long clamp(long var0, long var2, long var4) {
      if (var2 > var4) {
         throw new IllegalArgumentException(var2 + " > " + var4);
      } else {
         return Math.min(var4, Math.max(var0, var2));
      }
   }

   public static double clamp(double var0, double var2, double var4) {
      if (var2 > var4) {
         throw new IllegalArgumentException(var2 + " > " + var4);
      } else {
         return Math.min(var4, Math.max(var0, var2));
      }
   }

   public static float clamp(float var0, float var1, float var2) {
      if (var1 > var2) {
         throw new IllegalArgumentException(var1 + " > " + var2);
      } else {
         return Math.min(var2, Math.max(var0, var1));
      }
   }

   public static int ceilDiv(int var0, int var1) {
      return -Math.floorDiv(-var0, var1);
   }

   public static long ceilDiv(long var0, long var2) {
      return -Math.floorDiv(-var0, var2);
   }

   public static <T> T first(List<T> var0) {
      if (var0.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return (T)var0.get(0);
      }
   }

   public static <T> T last(List<T> var0) {
      if (var0.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return (T)var0.get(var0.size() - 1);
      }
   }

   public static <T> T removeFirst(List<T> var0) {
      if (var0.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return (T)var0.remove(0);
      }
   }

   public static <T> T removeLast(List<T> var0) {
      if (var0.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         return (T)var0.remove(var0.size() - 1);
      }
   }

   public static <T> void addFirst(List<T> var0, T var1) {
      var0.add(0, var1);
   }

   public static <T> void addLast(List<T> var0, T var1) {
      var0.add(var1);
   }

   public static <T> List<T> reversed(List<T> var0) {
      ArrayList var1 = new ArrayList(var0);
      Collections.reverse(var1);
      return var1;
   }

   public static int compress(int var0, int var1) {
      int var2 = 0;
      int var3 = 0;

      for (int var4 = var1; var4 != 0; var4 &= var4 - 1) {
         int var5 = var4 & -var4;
         if ((var0 & var5) != 0) {
            var2 |= 1 << var3;
         }

         var3++;
      }

      return var2;
   }

   public static int expand(int var0, int var1) {
      int var2 = 0;
      int var3 = 0;

      for (int var4 = var1; var4 != 0; var4 &= var4 - 1) {
         int var5 = var4 & -var4;
         if ((var0 & 1 << var3) != 0) {
            var2 |= var5;
         }

         var3++;
      }

      return var2;
   }
}
