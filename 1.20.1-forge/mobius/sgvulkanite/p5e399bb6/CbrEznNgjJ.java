package mobius.sgvulkanite.p5e399bb6;

import java.util.List;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public interface CbrEznNgjJ extends AutoCloseable {
   boolean cullEarly(
      List<CwjcJoXDeI.NdIKjEVLJO> var1,
      List<CmVZzDmnyo> var2,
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

   void cullLate(CxHGaixtWg var1);

   void afterDraw();

   default void limitVisible(int var1) {
   }

   default boolean cullWater(CmVZzDmnyo var1, int[][] var2, int var3, int var4, int var5, int var6, List<CmVZzDmnyo> var7, boolean var8) {
      return false;
   }

   default int[] lastWater() {
      return new int[]{0, 0};
   }

   default @Nullable CmVZzDmnyo waterOut() {
      return null;
   }

   default @Nullable CmVZzDmnyo waterArgs() {
      return null;
   }

   CmVZzDmnyo visible();

   CmVZzDmnyo cullArgs();

   CmVZzDmnyo drawArgs();

   CmVZzDmnyo lateDrawArgs();

   int drawCommands();

   void takeResults(CbrEznNgjJ.NZXVUGUitM var1);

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

   interface NZXVUGUitM {
      void result(Object var1, boolean var2);
   }
}
