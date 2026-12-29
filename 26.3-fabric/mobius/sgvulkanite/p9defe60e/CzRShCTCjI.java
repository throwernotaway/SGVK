package mobius.sgvulkanite.p9defe60e;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.server.level.ServerLevel;

public final class CzRShCTCjI {
   private static final Path fGPIEZmEYx = Loader.IT.configDir().resolve("sgvulkanite").resolve("drawanyway.txt");
   private static final boolean fYPwdnUDod = Boolean.getBoolean("sgvulkanite.drawanyway");

   private CzRShCTCjI() {
   }

   private static String msNjhqknqm(ServerLevel var0) {
      return var0.getSeed() + " " + var0.dimension().identifier() + " " + var0.getChunkSource().getGenerator().getClass().getName();
   }

   private static synchronized Set<String> read() {
      try {
         return Files.isRegularFile(fGPIEZmEYx) ? new LinkedHashSet<>(Files.readAllLines(fGPIEZmEYx)) : new LinkedHashSet<>();
      } catch (IOException var1) {
         return new LinkedHashSet<>();
      }
   }

   public static boolean mgcWUMYXrH(ServerLevel var0) {
      return fYPwdnUDod || read().contains(msNjhqknqm(var0));
   }

   public static synchronized void mAesmXMBPx(ServerLevel var0, boolean var1) {
      Set var2 = read();
      if (var1 ? var2.add(msNjhqknqm(var0)) : var2.remove(msNjhqknqm(var0))) {
         try {
            Files.createDirectories(fGPIEZmEYx.getParent());
            Files.write(fGPIEZmEYx, var2);
         } catch (IOException var4) {
            Multiplayer.LOGGER.warn("SGVulkanite could not save the draw anyway choice", var4);
         }
      }

      WorldgenCompat.drawAnyway(var0.dimension(), var1);
   }

   public static void apply(ServerLevel var0) {
      WorldgenCompat.drawAnyway(var0.dimension(), mgcWUMYXrH(var0));
   }
}
