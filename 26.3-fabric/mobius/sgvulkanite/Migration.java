package mobius.sgvulkanite;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Migration {
   public static final String OLD = "seedlod";

   private Migration() {
   }

   public static void config(Path var0) {
      move(var0.resolveSibling("seedlod.json"), var0);
   }

   public static Path folder(Path var0) {
      Path var1 = var0.resolve("sgvulkanite");
      move(var0.resolve("seedlod"), var1);
      return var1;
   }

   public static void keys(Path var0) {
      Path var1 = var0.resolve("options.txt");

      try {
         if (!Files.exists(var1)) {
            return;
         }

         String var2 = Files.readString(var1);
         String var3 = "key_key.seedlod.";
         String var4 = "key_key.sgvulkanite.";
         if (var2.contains(var3) && !var2.contains(var4)) {
            Files.writeString(var1, var2.replace(var3, var4));
            SGVulkanite.LOGGER.info("Moved key bindings in {} to the new mod name", var1);
         }
      } catch (IOException var5) {
         SGVulkanite.LOGGER.warn("Could not move key bindings in {}", var1, var5);
      }
   }

   private static void move(Path var0, Path var1) {
      if (!Files.exists(var1) && Files.exists(var0)) {
         try {
            Files.move(var0, var1);
            SGVulkanite.LOGGER.info("Moved {} to {} (renamed mod)", var0, var1);
         } catch (IOException var3) {
            SGVulkanite.LOGGER.warn("Could not move {} to {}, starting fresh there", new Object[]{var0, var1, var3});
         }
      }
   }
}
