package mobius.seedgen.core.platform;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public interface Loader {
   Loader IT = Loader.Find.loader();

   String name();

   boolean isModLoaded(String var1);

   Path gameDir();

   Path configDir();

   boolean dedicatedServer();

   List<Loader.Mod> mods();

   default Optional<Loader.Mod> mod(String var1) {
      for (Loader.Mod var3 : this.mods()) {
         if (var3.id().equals(var1)) {
            return Optional.of(var3);
         }
      }

      return Optional.empty();
   }

   <T> List<T> entrypoints(String var1, Class<T> var2);

   final class Find {
      private static final String[] KNOWN = new String[]{
         "mobius.seedgen.core.platform.paper.PaperLoader",
         "mobius.seedgen.core.platform.neoforge.NeoForgeLoader",
         "mobius.seedgen.core.platform.forge.ForgeLoader",
         "mobius.seedgen.core.platform.fabric.FabricLoaderImpl"
      };

      private Find() {
      }

      static Loader loader() {
         String[] var0 = KNOWN;
         int var1 = var0.length;
         int var2 = 0;

         while (var2 < var1) {
            String var3 = var0[var2];

            try {
               return (Loader)Class.forName(var3, true, Loader.class.getClassLoader()).getDeclaredConstructor().newInstance();
            } catch (ClassNotFoundException | NoClassDefFoundError var5) {
               var2++;
            } catch (ReflectiveOperationException var6) {
               throw new IllegalStateException("loader " + var3, var6);
            }
         }

         throw new IllegalStateException("no mod loader found for SeedGen");
      }
   }

   record Mod(String id, String name, String version, List<Path> roots, List<Path> origin, @Nullable Path file, @Nullable String parent, List<String> depends) {
      public String idVersion() {
         return this.id + "@" + this.version;
      }
   }
}
