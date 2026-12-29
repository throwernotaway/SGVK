package mobius.seedgen.core.platform.paper;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mobius.seedgen.core.platform.Loader;
import net.minecraft.SharedConstants;

public final class PaperLoader implements Loader {
   private volatile List<Loader.Mod> mods;

   @Override
   public String name() {
      return "paper";
   }

   @Override
   public boolean isModLoaded(String var1) {
      return this.mod(var1).isPresent();
   }

   @Override
   public Path gameDir() {
      return Path.of("").toAbsolutePath();
   }

   @Override
   public Path configDir() {
      return this.gameDir().resolve("config");
   }

   @Override
   public boolean dedicatedServer() {
      return true;
   }

   @Override
   public List<Loader.Mod> mods() {
      List var1 = this.mods;
      if (var1 == null) {
         ArrayList var2 = new ArrayList();

         String var3;
         try {
            var3 = SharedConstants.getCurrentVersion().name();
         } catch (Throwable var7) {
            var3 = null;
         }

         var2.add(new Loader.Mod("minecraft", "Minecraft", var3 == null ? "?" : var3, List.of(), List.of(), null, null, List.of()));
         Path var4 = ownJar();
         List var5 = var4 == null ? List.of() : List.of(root(var4));
         String var6 = ownVersion();
         var2.add(new Loader.Mod("sgvulkanite", "SGVulkanite", var6, var5, var4 == null ? List.of() : List.of(var4), var4, null, List.of()));
         var2.add(new Loader.Mod("seedgen_core", "SGVulkanite Core", var6, var5, List.of(), null, "sgvulkanite", List.of()));
         var1 = List.copyOf(var2);
         if (var3 != null) {
            this.mods = var1;
         }
      }

      return var1;
   }

   @Override
   public <T> List<T> entrypoints(String var1, Class<T> var2) {
      return List.of();
   }

   private static Path ownJar() {
      try {
         Path var0 = Path.of(PaperLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
         return Files.isRegularFile(var0) ? var0 : null;
      } catch (Exception var1) {
         return null;
      }
   }

   private static Path root(Path var0) {
      try {
         URI var1 = URI.create("jar:" + var0.toUri());

         FileSystem var2;
         try {
            var2 = FileSystems.getFileSystem(var1);
         } catch (FileSystemNotFoundException var4) {
            var2 = FileSystems.newFileSystem(var1, Map.of());
         }

         return var2.getPath("/");
      } catch (Exception var5) {
         return var0;
      }
   }

   private static String ownVersion() {
      try (InputStream var0 = PaperLoader.class.getClassLoader().getResourceAsStream("ignite.mod.json")) {
         if (var0 != null) {
            JsonObject var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            return var1.get("version").getAsString();
         }
      } catch (Exception var5) {
      }

      return "?";
   }

   static {
      try {
         Class.forName("org.bukkit.Bukkit", false, PaperLoader.class.getClassLoader());
      } catch (ClassNotFoundException var1) {
         throw new NoClassDefFoundError("no bukkit server");
      }
   }
}
