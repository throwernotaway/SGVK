package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

public interface CKcoPstMrd extends AutoCloseable {
   void pushDebugGroup(Supplier<String> var1);

   void popDebugGroup();

   void setPipeline(CnVKmnXYTe var1);

   void bindTexture(String var1, @Nullable CxHGaixtWg var2, @Nullable CjuoFkJrwm var3);

   void setUniform(String var1, CmVZzDmnyo var2);

   void setUniform(String var1, CgZkprwoND var2);

   void enableScissor(int var1, int var2, int var3, int var4);

   void disableScissor();

   void setVertexBuffer(int var1, CmVZzDmnyo var2);

   void setIndexBuffer(CmVZzDmnyo var1, IndexType var2);

   void drawIndexed(int var1, int var2, int var3, int var4);

   void draw(int var1, int var2);

   @Override
   void close();
}
