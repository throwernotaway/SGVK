package mobius.sgvulkanite.p9defe60e;

import java.util.function.LongConsumer;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import org.jspecify.annotations.Nullable;

public interface ChVQZCTouP extends AutoCloseable {
   ChVQZCTouP NONE = new ChVQZCTouP() {
      @Override
      public String name() {
         return "none (real chunks only)";
      }

      @Override
      public boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
         return true;
      }
   };

   String name();

   boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3);

   default boolean ready(CmsamUmyQE var1) {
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
