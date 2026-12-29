package mobius.sgvulkanite.compat;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import mobius.seedgen.core.platform.Loader;

public final class PortalLayer {
   private static final MethodHandle LAYER = find();
   private static final MethodHandle DISTANCE = findDistance();

   private PortalLayer() {
   }

   private static MethodHandle find() {
      if (!Loader.IT.isModLoaded("immersive_portals") && !Loader.IT.isModLoaded("imm_ptl_core")) {
         return null;
      }

      try {
         Class var0 = Class.forName("qouteall.imm_ptl.core.render.context_management.PortalRendering");
         return MethodHandles.publicLookup().findStatic(var0, "getPortalLayer", MethodType.methodType(int.class));
      } catch (ReflectiveOperationException | LinkageError var1) {
         return null;
      }
   }

   private static MethodHandle findDistance() {
      if (LAYER == null) {
         return null;
      }

      try {
         Class var0 = Class.forName("qouteall.imm_ptl.core.render.context_management.WorldRenderInfo");
         return MethodHandles.publicLookup().findStatic(var0, "getRenderDistance", MethodType.methodType(int.class));
      } catch (ReflectiveOperationException | LinkageError var1) {
         return null;
      }
   }

   public static int renderDistance(int var0) {
      if (DISTANCE == null) {
         return var0;
      }

      try {
         int var1 = (int)DISTANCE.invokeExact();
         return var1 > 0 ? Math.min(var1, var0) : var0;
      } catch (Throwable var2) {
         return var0;
      }
   }

   public static int get() {
      if (LAYER == null) {
         return 0;
      }

      try {
         return Math.max(0, (int)LAYER.invokeExact());
      } catch (Throwable var1) {
         return 0;
      }
   }
}
