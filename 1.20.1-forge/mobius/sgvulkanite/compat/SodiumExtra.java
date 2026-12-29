package mobius.sgvulkanite.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import mobius.seedgen.core.platform.Loader;

public final class SodiumExtra {
   private static final boolean LOADED = Loader.IT.isModLoaded("sodium-extra");
   private static Method options;
   private static Field renderSettings;
   private static Field beaconBeam;
   private static Field limitHeight;
   private static boolean failed;
   private static long readAt;
   private static boolean beams = true;
   private static boolean limited;

   private SodiumExtra() {
   }

   public static boolean beaconBeams() {
      read();
      return beams;
   }

   public static boolean limitBeaconHeight() {
      read();
      return limited;
   }

   private static void read() {
      if (LOADED && !failed) {
         long var0 = System.nanoTime();
         if (var0 - readAt >= 1000000000L || readAt == 0L) {
            readAt = var0;

            try {
               if (options == null) {
                  Class var2 = Class.forName("me.flashyreese.mods.sodiumextra.client.SodiumExtraClientMod");
                  options = var2.getMethod("options");
                  renderSettings = options.getReturnType().getField("renderSettings");
                  beaconBeam = renderSettings.getType().getField("beaconBeam");
                  limitHeight = renderSettings.getType().getField("limitBeaconBeamHeight");
               }

               Object var4 = renderSettings.get(options.invoke(null));
               beams = beaconBeam.getBoolean(var4);
               limited = limitHeight.getBoolean(var4);
            } catch (ReflectiveOperationException | LinkageError | RuntimeException var3) {
               failed = true;
               beams = true;
               limited = false;
            }
         }
      }
   }
}
