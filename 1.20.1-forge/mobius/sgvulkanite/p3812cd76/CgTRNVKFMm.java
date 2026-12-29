package mobius.sgvulkanite.p3812cd76;

import java.util.function.LongConsumer;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import org.jspecify.annotations.Nullable;

public interface CgTRNVKFMm extends AutoCloseable {
   CgTRNVKFMm NONE = new CgTRNVKFMm() {
      @Override
      public String name() {
         return "none (real chunks only)";
      }

      @Override
      public boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
         return true;
      }
   };

   String name();

   boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3);

   default boolean ready(CwXxShgCBY var1) {
      return true;
   }

   default boolean askData(int var1, int var2, int var3, double var4) {
      return true;
   }

   default boolean lastComplete() {
      return true;
   }

   default void remakes(LongConsumer var1) {
   }

   default void prefetch(long var1) {
   }

   default boolean prefetchDone(long var1) {
      return true;
   }

   default void forget(long var1) {
   }

   default int queueDepth(int var1) {
      return var1 * 3;
   }

   default void pump() {
   }

   default @Nullable String gpuStatus() {
      return null;
   }

   @Override
   default void close() {
   }
}
