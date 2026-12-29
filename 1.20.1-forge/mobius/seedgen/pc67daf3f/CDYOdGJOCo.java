package mobius.seedgen.pc67daf3f;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class CDYOdGJOCo {
   public static final long NONE = Long.MIN_VALUE;
   private static final ThreadLocal<Set<CompletableFuture<?>>> PENDING = new ThreadLocal<>();
   private static volatile CDYOdGJOCo.NrdUEYCgqP source;
   private static volatile long seed;

   public static boolean mfMhieiTPw() {
      return source != null;
   }

   public static void mFJunWmrCc() {
      PENDING.set(null);
   }

   public static void mCeltwCZPV(CompletableFuture<?> var0) {
      Set var1 = PENDING.get();
      if (var1 == null) {
         var1 = new HashSet();
         PENDING.set(var1);
      }

      var1.add(var0);
   }

   public static CompletableFuture<Void> mMvVkaHjxq() {
      Set var0 = PENDING.get();
      PENDING.set(null);
      return var0 != null && !var0.isEmpty() ? CompletableFuture.allOf(var0.toArray(new CompletableFuture[0])) : null;
   }

   private CDYOdGJOCo() {
   }

   public static void mYsGqpGyQe(CDYOdGJOCo.NrdUEYCgqP var0, long var1) {
      seed = var1;
      source = var0;
   }

   public static void clear(CDYOdGJOCo.NrdUEYCgqP var0) {
      if (source == var0) {
         source = null;
      }
   }

   public static CDYOdGJOCo.NrdUEYCgqP mFrHGvjBRk(long var0) {
      CDYOdGJOCo.NrdUEYCgqP var2 = source;
      return var2 != null && seed == var0 ? var2 : null;
   }

   public static long mrvCNQNceF(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public interface NrdUEYCgqP {
      long at(int var1, int var2, int var3);
   }
}
