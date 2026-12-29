package mobius.sgvulkanite.net;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.SharedConstants;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import org.jspecify.annotations.Nullable;

public final class WorldgenFiles {
   public static final String FOLDER = "SGVK-server-mods-and-datapacks";
   private static final String OLD_FOLDER = "SGVK-server-mods";
   private static final Gson GSON = new Gson();

   private WorldgenFiles() {
   }

   public static Path folder() {
      Path var0 = Loader.IT.gameDir();
      Path var1 = var0.resolve("SGVK-server-mods-and-datapacks");
      Path var2 = var0.resolve("SGVK-server-mods");
      if (!Files.exists(var1) && Files.isDirectory(var2)) {
         try {
            Files.move(var2, var1);
         } catch (IOException var4) {
            return var2;
         }
      }

      return var1;
   }

   public static Path modsFolder() {
      return Loader.IT.gameDir().resolve("mods");
   }

   public static WorldgenFiles.Folder scan() {
      Path var0 = folder();
      LinkedHashMap var1 = new LinkedHashMap();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();
      if (!Files.isDirectory(var0)) {
         return new WorldgenFiles.Folder(Map.of(), List.of(), List.of(), "");
      }

      try (Stream var5 = Files.list(var0)) {
         for (Path var7 : var5.sorted().toList()) {
            String var8 = var7.getFileName().toString();
            if (!var8.startsWith(".")) {
               try {
                  var4.append(var8)
                     .append(':')
                     .append(Files.isDirectory(var7) ? 0L : Files.size(var7))
                     .append(':')
                     .append(Files.getLastModifiedTime(var7).toMillis())
                     .append('|');
                  String var9 = modId(var7);
                  if (var9 != null && Loader.IT.isModLoaded(var9)) {
                     var3.add(var8);
                  } else if (hasCode(var7)) {
                     var2.add(var7);
                  } else if (hasData(var7)) {
                     var1.put(Files.isDirectory(var7) ? var8 : var8.replaceAll("\\.(jar|zip)$", "") + ".zip", var7);
                  }
               } catch (IOException | RuntimeException var11) {
                  SGVulkanite.LOGGER.warn("SGVK D0306 {} {}", var7, var11.toString());
               }
            }
         }
      } catch (IOException var13) {
         SGVulkanite.LOGGER.warn("SGVK D0306 {} {}", var0, var13.toString());
      }

      return new WorldgenFiles.Folder(var1, var2, var3, Long.toHexString(ServerTileDisk.hash(var4.toString())));
   }

   public static @Nullable String modId(Path var0) throws IOException {
      String var1 = read(var0, "fabric.mod.json");
      if (var1 == null) {
         return null;
      }

      JsonObject var2 = (JsonObject)GSON.fromJson(var1, JsonObject.class);
      return var2 != null && var2.has("id") ? var2.get("id").getAsString() : null;
   }

   public static boolean hasCode(Path var0) throws IOException {
      if (Files.isDirectory(var0)) {
         try (Stream var8 = Files.walk(var0)) {
            return var8.anyMatch(var1x -> var1x.toString().endsWith(".class") && !var0.relativize(var1x).toString().startsWith("META-INF"));
         }
      } else {
         if (!isZip(var0)) {
            return false;
         }

         try (ZipFile var1 = new ZipFile(var0.toFile())) {
            return var1.stream().anyMatch(var0x -> var0x.getName().endsWith(".class") && !var0x.getName().startsWith("META-INF/"));
         }
      }
   }

   private static boolean hasData(Path var0) throws IOException {
      if (Files.isDirectory(var0)) {
         return Files.isDirectory(var0.resolve("data"));
      }

      if (!isZip(var0)) {
         return false;
      }

      try (ZipFile var1 = new ZipFile(var0.toFile())) {
         return var1.stream().anyMatch(var0x -> var0x.getName().startsWith("data/"));
      }
   }

   private static boolean isZip(Path var0) {
      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return Files.isRegularFile(var0) && (var1.endsWith(".zip") || var1.endsWith(".jar"));
   }

   private static @Nullable String read(Path var0, String var1) throws IOException {
      if (Files.isDirectory(var0)) {
         Path var11 = var0.resolve(var1);
         return Files.isRegularFile(var11) ? Files.readString(var11, StandardCharsets.UTF_8) : null;
      }

      if (!isZip(var0)) {
         return null;
      }

      try (ZipFile var2 = new ZipFile(var0.toFile())) {
         ZipEntry var3 = var2.getEntry(var1);
         if (var3 == null) {
            return null;
         }

         try (InputStream var4 = var2.getInputStream(var3)) {
            return new String(var4.readAllBytes(), StandardCharsets.UTF_8);
         }
      }
   }

   public static void copyAsPack(Path var0, Path var1) throws IOException {
      boolean var2 = read(var0, "pack.mcmeta") != null;
      if (var2) {
         HiddenWorld.copyTree(var0, var1);
      } else {
         PackFormat var3 = SharedConstants.getCurrentVersion().packVersion(PackType.SERVER_DATA);
         String var4 = "{\"pack\":{\"description\":\""
            + var0.getFileName()
            + "\",\"min_format\":["
            + var3.major()
            + ","
            + var3.minor()
            + "],\"max_format\":"
            + var3.major()
            + "}}";
         if (Files.isDirectory(var0)) {
            Files.createDirectories(var1);
            HiddenWorld.copyTree(var0.resolve("data"), var1.resolve("data"));
            Files.writeString(var1.resolve("pack.mcmeta"), var4, StandardCharsets.UTF_8);
         } else {
            try (
               ZipOutputStream var5 = new ZipOutputStream(Files.newOutputStream(var1));
               FileSystem var6 = FileSystems.newFileSystem(var0);
            ) {
               var5.putNextEntry(new ZipEntry("pack.mcmeta"));
               var5.write(var4.getBytes(StandardCharsets.UTF_8));
               var5.closeEntry();
               Path var7 = var6.getPath("/data");
               if (Files.isDirectory(var7)) {
                  try (Stream var8 = Files.walk(var7)) {
                     for (Path var10 : var8.filter(var0x -> Files.isRegularFile(var0x)).sorted().toList()) {
                        var5.putNextEntry(new ZipEntry(var10.toString().substring(1)));
                        Files.copy(var10, var5);
                        var5.closeEntry();
                     }
                  }
               }
            }
         }
      }
   }

   public static @Nullable Path disabledCopy(String var0) {
      Path var1 = modsFolder();
      if (!Files.isDirectory(var1)) {
         return null;
      }

      try (Stream var2 = Files.list(var1)) {
         for (Path var4 : var2.filter(var0x -> var0x.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".disabled") && Files.isRegularFile(var0x))
            .toList()) {
            try (ZipFile var5 = new ZipFile(var4.toFile())) {
               ZipEntry var6 = var5.getEntry("fabric.mod.json");
               if (var6 != null) {
                  try (InputStream var7 = var5.getInputStream(var6)) {
                     JsonObject var8 = (JsonObject)GSON.fromJson(new String(var7.readAllBytes(), StandardCharsets.UTF_8), JsonObject.class);
                     if (var8 != null && var8.has("id") && var0.equals(var8.get("id").getAsString())) {
                        return var4;
                     }
                  }
               }
            } catch (IOException | RuntimeException var15) {
            }
         }

         return null;
      } catch (IOException var17) {
         return null;
      }
   }

   public static @Nullable Path install(Path var0, String var1) throws IOException {
      String var2 = modId(var0);
      Path var3 = modsFolder();
      Files.createDirectories(var3);
      Path var4 = var2 == null ? null : disabledCopy(var2);
      if (var4 != null) {
         SGVulkanite.LOGGER.info("SGVK D0307 {} {} {}", new Object[]{var0, var4.toAbsolutePath(), var2});
         return null;
      }

      if (var2 != null) {
         try (Stream var5 = Files.list(var3)) {
            for (Path var7 : var5.filter(var0x -> var0x.getFileName().toString().endsWith(".jar")).toList()) {
               try {
                  if (var2.equals(modId(var7))) {
                     SGVulkanite.LOGGER.info("SGVK D0308 {} {} {}", new Object[]{var0, var7.toAbsolutePath(), var2});
                     return null;
                  }
               } catch (IOException | RuntimeException var10) {
               }
            }
         }
      }

      Path var12 = var3.resolve(var1.endsWith(".jar") ? var1 : var1 + ".jar");
      Files.copy(var0, var12, StandardCopyOption.REPLACE_EXISTING);
      SGVulkanite.LOGGER.info("SGVK D0309 {} {} {}", new Object[]{var0, var12.toAbsolutePath(), Files.size(var12)});
      return var12;
   }

   public record Folder(Map<String, Path> packs, List<Path> code, List<String> installed, String stamp) {
   }
}
