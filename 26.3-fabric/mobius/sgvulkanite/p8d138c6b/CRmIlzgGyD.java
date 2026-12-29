package mobius.sgvulkanite.p8d138c6b;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.List;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public interface CRmIlzgGyD extends AutoCloseable {
   boolean cullEarly(
      List<CvRHpTQXHG.NbQyEZYGHw> var1,
      List<GpuBuffer> var2,
      boolean var3,
      int var4,
      boolean var5,
      Matrix4fc var6,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      long var15
   );

   void cullLate(GpuTextureView var1);

   void afterDraw();

   default void limitVisible(int var1) {
   }

   default boolean cullWater(GpuBuffer var1, int[][] var2, int var3, int var4, int var5, int var6, List<GpuBuffer> var7, boolean var8) {
      return false;
   }

   default int[] lastWater() {
      return new int[]{0, 0};
   }

   default @Nullable GpuBuffer waterOut() {
      return null;
   }

   default @Nullable GpuBuffer waterArgs() {
      return null;
   }

   GpuBuffer visible();

   GpuBuffer cullArgs();

   GpuBuffer drawArgs();

   GpuBuffer lateDrawArgs();

   int drawCommands();

   void takeResults(CRmIlzgGyD.NxYUCwJxsR var1);

   int lastVisible();

   int lastDeferred();

   int[] lastFails();

   int lastGroups();

   int lastGroupsTested();

   double cullMillis();

   String cullSplit();

   double drawMillis();

   double rawEarly();

   double rawLate();

   double rawDraw();

   @Override
   void close();

   interface NxYUCwJxsR {
      void result(Object var1, boolean var2);
   }
}
