package mobius.sgvulkanite.p3812cd76;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.server.level.ServerLevel;

public final class CkoRntwzkV {
   private static final Path fqIHIWtsxY = Loader.IT.configDir().resolve("sgvulkanite").resolve("drawanyway.txt");
   private static final boolean fyxCQPqbvF = Boolean.getBoolean("sgvulkanite.drawanyway");

   private CkoRntwzkV() {
   }

   private static String malMppEfPn(ServerLevel var0) {
      return var0.m_7328_() + " " + var0.m_46472_().m_135782_() + " " + var0.m_7726_().m_8481_().getClass().getName();
   }

   private static synchronized Set<String> read() {
      try {
         return Files.isRegularFile(fqIHIWtsxY) ? new LinkedHashSet<>(Files.readAllLines(fqIHIWtsxY)) : new LinkedHashSet<>();
      } catch (IOException var1) {
         return new LinkedHashSet<>();
      }
   }

   public static boolean mWGfptdScE(ServerLevel var0) {
      return fyxCQPqbvF || read().contains(malMppEfPn(var0));
   }

   public static synchronized void mYETeQHeYR(ServerLevel var0, boolean var1) {
      Set var2 = read();
      if (var1 ? var2.add(malMppEfPn(var0)) : var2.remove(malMppEfPn(var0))) {
         try {
            Files.createDirectories(fqIHIWtsxY.getParent());
            Files.write(fqIHIWtsxY, var2);
         } catch (IOException var4) {
            Multiplayer.LOGGER.warn("SGVulkanite could not save the draw anyway choice", var4);
         }
      }

      WorldgenCompat.drawAnyway(var0.m_46472_(), var1);
   }

   public static void apply(ServerLevel var0) {
      WorldgenCompat.drawAnyway(var0.m_46472_(), mWGfptdScE(var0));
   }
}
