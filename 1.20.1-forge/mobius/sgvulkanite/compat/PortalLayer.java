package mobius.sgvulkanite.compat;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import mobius.seedgen.core.platform.Loader;

public final class PortalLayer {
   private static final MethodHandle LAYER = find();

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
