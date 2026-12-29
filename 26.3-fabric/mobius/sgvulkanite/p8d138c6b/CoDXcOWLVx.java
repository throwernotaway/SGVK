package mobius.sgvulkanite.p8d138c6b;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.List;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;

public interface CoDXcOWLVx extends AutoCloseable {
   GpuBuffer vertices(int var1);

   int capacity(int var1);

   void reserve(int var1, int var2);

   void beginFrame();

   default void voxyLayout(boolean var1) {
   }

   void syncIds(CNFwdzIlkO var1);

   void syncMask(ByteBuffer var1, long var2);

   void expandRuns(CoDXcOWLVx.Frame var1, int var2, List<GpuBuffer> var3, int[] var4, int var5);

   default boolean modelsOn() {
      return false;
   }

   default void expandModels(CoDXcOWLVx.Frame var1, List<GpuBuffer> var2, int[] var3, int var4, GpuBuffer var5) {
   }

   void expandVisible(CoDXcOWLVx.Frame var1, GpuBuffer var2, GpuBuffer var3);

   @Override
   void close();

   record Frame(
      GpuBuffer modelData,
      GpuBuffer biomeData,
      GpuBuffer tileMasks,
      GpuTextureView tintMask,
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
