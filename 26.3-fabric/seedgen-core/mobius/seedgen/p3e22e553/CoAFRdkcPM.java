package mobius.seedgen.p3e22e553;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class CoAFRdkcPM {
   public static final long NONE = Long.MIN_VALUE;
   private static final ThreadLocal<Set<CompletableFuture<?>>> fbMwoTnLbV = new ThreadLocal<>();
   private static volatile CoAFRdkcPM.NpsGukxrKq source;
   private static volatile long seed;

   public static boolean mJOjCaeOao() {
      return source != null;
   }

   public static void mzzbucBZoB() {
      fbMwoTnLbV.set(null);
   }

   public static void mLOkPdfMXW(CompletableFuture<?> var0) {
      Set var1 = fbMwoTnLbV.get();
      if (var1 == null) {
         var1 = new HashSet();
         fbMwoTnLbV.set(var1);
      }

      var1.add(var0);
   }

   public static CompletableFuture<Void> mmhvxoLmLg() {
      Set var0 = fbMwoTnLbV.get();
      fbMwoTnLbV.set(null);
      return var0 != null && !var0.isEmpty() ? CompletableFuture.allOf(var0.toArray(new CompletableFuture[0])) : null;
   }

   private CoAFRdkcPM() {
   }

   public static void mGTRzUJfsx(CoAFRdkcPM.NpsGukxrKq var0, long var1) {
      seed = var1;
      source = var0;
   }

   public static void clear(CoAFRdkcPM.NpsGukxrKq var0) {
      if (source == var0) {
         source = null;
      }
   }

   public static CoAFRdkcPM.NpsGukxrKq mnfIxwJkpE(long var0) {
      CoAFRdkcPM.NpsGukxrKq var2 = source;
      return var2 != null && seed == var0 ? var2 : null;
   }

   public static long mXTtuSjVNI(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public interface NpsGukxrKq {
      long at(int var1, int var2, int var3);
   }
}
