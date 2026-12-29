package mobius.seedgen.core.platform.forge;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import mobius.seedgen.core.platform.Loader;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import net.minecraftforge.forgespi.language.IModInfo;
import net.minecraftforge.forgespi.language.IModInfo.ModVersion;

public final class ForgeLoader implements Loader {
   private volatile List<Loader.Mod> mods;

   @Override
   public String name() {
      return "forge";
   }

   @Override
   public boolean isModLoaded(String var1) {
      String var2 = switch (var1) {
         case "sodium" -> "embeddium";
         case "iris" -> "oculus";
         default -> var1;
      };
      return FMLLoader.getLoadingModList().getModFileById(var2) != null;
   }

   @Override
   public Path gameDir() {
      return FMLPaths.GAMEDIR.get();
   }

   @Override
   public Path configDir() {
      return FMLPaths.CONFIGDIR.get();
   }

   @Override
   public boolean dedicatedServer() {
      return FMLEnvironment.dist == Dist.DEDICATED_SERVER;
   }

   @Override
   public List<Loader.Mod> mods() {
      List var1 = this.mods;
      if (var1 == null) {
         ArrayList var2 = new ArrayList();

         for (ModFileInfo var4 : FMLLoader.getLoadingModList().getModFiles()) {
            Path var5 = var4.getFile().getFilePath();
            Path var6 = var4.getFile().getSecureJar().getRootPath();

            for (IModInfo var8 : var4.getMods()) {
               ArrayList var9 = new ArrayList();

               for (ModVersion var11 : var8.getDependencies()) {
                  if (var11.isMandatory()) {
                     var9.add(var11.getModId());
                  }
               }

               var2.add(
                  new Loader.Mod(
                     var8.getModId(),
                     var8.getDisplayName(),
                     var8.getVersion().toString(),
                     List.of(var6),
                     List.of(var5),
                     Files.isRegularFile(var5) ? var5 : null,
                     null,
                     List.copyOf(var9)
                  )
               );
            }
         }

         var1 = this.mods = List.copyOf(var2);
      }

      return var1;
   }

   @Override
   public <T> List<T> entrypoints(String var1, Class<T> var2) {
      return List.of();
   }
}
