package mobius.sgvulkanite.p8d138c6b;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.function.Consumer;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public interface CIBaVYmZcO {
   void begin(GpuTextureView var1, GpuTextureView var2, Matrix4fc var3);

   void drawOpaque(GpuBuffer var1, GpuBuffer var2, Consumer<CIBaVYmZcO.NhLhcYoIwK> var3);

   void afterOpaque();

   void drawTranslucent(GpuBuffer var1, GpuBuffer var2, Consumer<CIBaVYmZcO.NhLhcYoIwK> var3);

   void finish();

   @Nullable GpuTextureView opaqueDepth();

   boolean fullSize();

   Matrix4f toVanilla(Matrix4fc var1, Matrix4f var2);

   interface NhLhcYoIwK {
      void indexed(int var1, int var2, int var3);

      void indirect(GpuBufferSlice var1, int var2);
   }
}
