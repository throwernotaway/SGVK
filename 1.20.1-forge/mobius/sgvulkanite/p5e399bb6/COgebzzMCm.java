package mobius.sgvulkanite.p5e399bb6;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public interface COgebzzMCm {
   default boolean voxyLayout() {
      return true;
   }

   default boolean lateTranslucent() {
      return false;
   }

   void textures(int var1, int var2);

   void begin(int var1);

   void drawOpaque(int var1, int var2, Runnable var3);

   default boolean modelsOn() {
      return false;
   }

   default void drawModels(int var1, int var2, Runnable var3) {
   }

   void beginTranslucent();

   void drawTranslucent(int var1, int var2, Runnable var3);

   void finish(int var1, Matrix4fc var2);

   int opaqueDepth();

   boolean reversed();

   boolean fullSize();

   Matrix4f toVanilla(Matrix4fc var1, Matrix4f var2);

   Matrix4f vanillaToCull(Matrix4fc var1, Matrix4f var2);

   Matrix4f lodToVanillaClip(Matrix4f var1);
}
