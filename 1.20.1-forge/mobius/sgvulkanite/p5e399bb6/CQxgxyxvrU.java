package mobius.sgvulkanite.p5e399bb6;

import java.nio.ByteBuffer;
import java.util.List;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;

public interface CQxgxyxvrU extends AutoCloseable {
   CmVZzDmnyo vertices(int var1);

   int capacity(int var1);

   void reserve(int var1, int var2);

   void beginFrame();

   default void voxyLayout(boolean var1) {
   }

   void syncIds(CtsZTmlPsa var1);

   void syncMask(ByteBuffer var1, long var2);

   void expandRuns(CQxgxyxvrU.NRZdFcwvOj var1, int var2, List<CmVZzDmnyo> var3, int[] var4, int var5);

   default boolean modelsOn() {
      return false;
   }

   default void expandModels(CQxgxyxvrU.NRZdFcwvOj var1, List<CmVZzDmnyo> var2, int[] var3, int var4, CmVZzDmnyo var5) {
   }

   void expandVisible(CQxgxyxvrU.NRZdFcwvOj var1, CmVZzDmnyo var2, CmVZzDmnyo var3);

   @Override
   void close();

   record NRZdFcwvOj(
      CmVZzDmnyo modelData,
      CmVZzDmnyo biomeData,
      CmVZzDmnyo tileMasks,
      CxHGaixtWg tintMask,
      double camX,
      double camY,
      double camZ,
      int maskX,
      int maskZ,
      boolean maskValid,
      float[] modelFar
   ) {
   }
}
