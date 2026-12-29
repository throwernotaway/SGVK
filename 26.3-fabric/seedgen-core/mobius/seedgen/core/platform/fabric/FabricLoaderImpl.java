package mobius.seedgen.core.platform.fabric;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import mobius.seedgen.core.platform.Loader;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.ModDependency;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.api.metadata.ModOrigin.Kind;

public final class FabricLoaderImpl implements Loader {
   private volatile List<Loader.Mod> mods;

   @Override
   public String name() {
      return "fabric";
   }

   @Override
   public boolean isModLoaded(String var1) {
      return FabricLoader.getInstance().isModLoaded(var1);
   }

   @Override
   public Path gameDir() {
      return FabricLoader.getInstance().getGameDir();
   }

   @Override
   public Path configDir() {
      return FabricLoader.getInstance().getConfigDir();
   }

   @Override
   public boolean dedicatedServer() {
      return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
   }

   @Override
   public List<Loader.Mod> mods() {
      List var1 = this.mods;
      if (var1 == null) {
         ArrayList var2 = new ArrayList();

         for (ModContainer var4 : FabricLoader.getInstance().getAllMods()) {
            var2.add(of(var4));
         }

         var1 = this.mods = List.copyOf(var2);
      }

      return var1;
   }

   private static Loader.Mod of(ModContainer var0) {
      ModMetadata var1 = var0.getMetadata();
      ModOrigin var2 = var0.getOrigin();
      List var3 = var2.getKind() == Kind.PATH ? var2.getPaths() : List.of();
      Path var4 = var3.size() == 1 && Files.isRegularFile((Path)var3.get(0)) ? (Path)var3.get(0) : null;
      String var5 = var2.getKind() == Kind.NESTED ? var2.getParentModId() : null;
      ArrayList var6 = new ArrayList();

      for (ModDependency var8 : var1.getDependencies()) {
         if (var8.getKind() == net.fabricmc.loader.api.metadata.ModDependency.Kind.DEPENDS) {
            var6.add(var8.getModId());
         }
      }

      return new Loader.Mod(var1.getId(), var1.getName(), var1.getVersion().getFriendlyString(), var0.getRootPaths(), var3, var4, var5, List.copyOf(var6));
   }

   @Override
   public <T> List<T> entrypoints(String var1, Class<T> var2) {
      ArrayList var3 = new ArrayList();

      for (EntrypointContainer var5 : FabricLoader.getInstance().getEntrypointContainers(var1, var2)) {
         var3.add(var5.getEntrypoint());
      }

      return var3;
   }
}
