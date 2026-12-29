package mobius.sgvulkanite.compat;

import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public final class VoxyView {
   private static final float NEAR = 16.0F;
   private static final float NEAR_CLOSE = 8.0F;
   private static final float MIN_FAR = 48000.0F;
   public static final Matrix4f MODEL_VIEW = new Matrix4f();
   public static final Matrix4f MODEL_VIEW_INV = new Matrix4f();
   public static final Matrix4f MODEL_VIEW_PREV = new Matrix4f();
   public static final Matrix4f PROJ = new Matrix4f();
   public static final Matrix4f PROJ_INV = new Matrix4f();
   public static final Matrix4f PROJ_PREV = new Matrix4f();
   public static final Matrix4f VIEW_PROJ = new Matrix4f();
   public static final Matrix4f VIEW_PROJ_INV = new Matrix4f();
   public static final Matrix4f VIEW_PROJ_PREV = new Matrix4f();
   public static final Matrix4f VANILLA_VIEW_PROJ = new Matrix4f();
   public static final Matrix4f VANILLA_VIEW_PROJ_INV = new Matrix4f();
   private static int renderDistance;

   private VoxyView() {
   }

   public static int renderDistance() {
      return renderDistance;
   }

   public static void capture(@Nullable Matrix4fc var0, @Nullable Matrix4fc var1) {
      if (var0 != null && var1 != null) {
         MODEL_VIEW_PREV.set(MODEL_VIEW);
         PROJ_PREV.set(PROJ);
         VIEW_PROJ_PREV.set(VIEW_PROJ);
         MODEL_VIEW.set(var1);
         MODEL_VIEW.invert(MODEL_VIEW_INV);
         float var2 = Minecraft.getInstance().options.getEffectiveRenderDistance() <= 2 ? 8.0F : 16.0F;
         float var3 = Math.max(48000.0F, SGVulkanite.fogEndBlocks() * 1.5F);
         standard(var0, var2, var3, PROJ);
         VANILLA_VIEW_PROJ.set(var0).mul(MODEL_VIEW);
         VANILLA_VIEW_PROJ.invert(VANILLA_VIEW_PROJ_INV);
         PROJ.invert(PROJ_INV);
         PROJ.mul(MODEL_VIEW, VIEW_PROJ);
         VIEW_PROJ.invert(VIEW_PROJ_INV);
         renderDistance = Math.round(Math.min(SGVulkanite.fogEndBlocks(), SGVulkanite.PACK_FAR) / 16.0F);
      }
   }

   private static void standard(Matrix4fc var0, float var1, float var2, Matrix4f var3) {
      var3.set(var0);
      var3.m22(-(var2 + var1) / (var2 - var1));
      var3.m32(-2.0F * var2 * var1 / (var2 - var1));
      var3.m23(-1.0F);
      var3.m33(0.0F);
   }
}
