package mobius.sgvulkanite.net;

import com.google.gson.JsonElement;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Stream;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pf0b2386f.CRXqmwWauI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import org.jspecify.annotations.Nullable;

public final class Replay {
   private Replay() {
   }

   public static boolean is(@Nullable MinecraftServer var0) {
      return var0 != null && var0.getClass().getName().equals("com.moulberry.flashback.playback.ReplayServer");
   }

   public static boolean active(Minecraft var0) {
      return is(var0.getSingleplayerServer());
   }

   public static @Nullable IntegratedServer local(Minecraft var0) {
      IntegratedServer var1 = var0.getSingleplayerServer();
      return is(var1) ? null : var1;
   }

   private static @Nullable Object meta(Minecraft var0) {
      IntegratedServer var1 = var0.getSingleplayerServer();
      if (!is(var1)) {
         return null;
      }

      try {
         return var1.getClass().getMethod("getMetadata").invoke(var1);
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var3) {
         return null;
      }
   }

   private static @Nullable Object field(@Nullable Object var0, String var1) {
      if (var0 == null) {
         return null;
      }

      try {
         return var0.getClass().getField(var1).get(var0);
      } catch (ReflectiveOperationException | RuntimeException var3) {
         return null;
      }
   }

   public static @Nullable Path folder(Minecraft var0) {
      Object var1 = field(meta(var0), "replayIdentifier");
      return var1 == null ? null : Migration.folder(var0.gameDirectory.toPath()).resolve("replays").resolve(var1.toString().replaceAll("[^A-Za-z0-9-]", "_"));
   }

   public static @Nullable Path save(Minecraft var0) {
      if (var0.level == null) {
         return null;
      }

      long var1 = var0.level.getBiomeManager().biomeZoomSeed;
      Path var3 = var0.getLevelSource().getBaseDir();
      if (field(meta(var0), "worldName") instanceof String var5 && !var5.isBlank() && !var5.contains("/") && !var5.contains("\\") && !var5.contains("..")) {
         Path var6 = var3.resolve(var5);
         if (Files.isRegularFile(var6.resolve("level.dat")) && sameSeed(var6, var1)) {
            return var6;
         }
      }

      Path var16 = null;
      long var17 = Long.MIN_VALUE;
      if (Files.isDirectory(var3)) {
         try (Stream var8 = Files.list(var3)) {
            for (Path var10 : var8.toList()) {
               if (Files.isRegularFile(var10.resolve("level.dat")) && sameSeed(var10, var1)) {
                  long var11 = Files.getLastModifiedTime(var10.resolve("level.dat")).toMillis();
                  if (var11 > var17) {
                     var16 = var10;
                     var17 = var11;
                  }
               }
            }
         } catch (IOException var15) {
            SGVulkanite.LOGGER.warn("SGVK D0263 {}", var3, var15);
         }
      }

      return var16;
   }

   private static boolean sameSeed(Path var0, long var1) {
      Long var3 = CRXqmwWauI.seed(var0);
      return var3 != null && BiomeManager.obfuscateSeed(var3) == var1;
   }

   public static @Nullable Path serverFolder(Minecraft var0) {
      if (field(meta(var0), "worldName") instanceof String var2 && save(var0) == null) {
         ServerList var3 = new ServerList(var0);
         var3.load();

         for (int var4 = 0; var4 < var3.size(); var4++) {
            ServerData var5 = var3.get(var4);
            if (var2.equals(var5.name)) {
               return MultiplayerClient.serverFolder(var5.ip);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static @Nullable ServerLevel level(Minecraft var0, ResourceKey<Level> var1) {
      Path var2 = save(var0);
      if (var2 == null) {
         Path var5 = serverFolder(var0);
         return var5 == null ? null : ServerSeed.level(var0, var1, var5);
      } else {
         HiddenWorld.Spec var3 = spec(var2);
         if (var3 == null) {
            SGVulkanite.LOGGER.warn("SGVK D0264 {}", var2);
            return null;
         } else {
            HiddenWorld var4 = HiddenWorld.get(var3);
            if (var4 == null) {
               SGVulkanite.LOGGER.warn("SGVK D0265 {} {}", var2, HiddenWorld.problem());
               return null;
            } else {
               return var4.getLevel(var1);
            }
         }
      }
   }

   static HiddenWorld.@Nullable Spec spec(Path var0) {
      Long var1 = CRXqmwWauI.seed(var0);
      if (var1 == null) {
         return null;
      }

      CompoundTag var2 = read(var0.resolve("level.dat"));
      CompoundTag var3 = var2 == null ? new CompoundTag() : var2.getCompound("Data").orElse(new CompoundTag());
      CompoundTag var4 = read(var0.resolve("data").resolve("minecraft").resolve("world_gen_settings.dat"));
      CompoundTag var5 = var4 == null ? null : var4.getCompound("data").flatMap(var0x -> var0x.getCompound("dimensions")).orElse(null);
      if (var5 == null) {
         var5 = var3.getCompound("WorldGenSettings").flatMap(var0x -> var0x.getCompound("dimensions")).orElse(null);
      }

      LinkedHashMap var6 = null;
      if (var5 != null && !var5.isEmpty()) {
         var6 = new LinkedHashMap();

         for (String var8 : var5.keySet()) {
            Tag var9 = var5.get(var8);
            JsonElement var10 = (JsonElement)new Dynamic(NbtOps.INSTANCE, var9).convert(JsonOps.INSTANCE).getValue();
            var6.put(var8, var10.toString());
         }
      }

      List var20 = var3.getCompound("DataPacks")
         .flatMap(var0x -> var0x.getList("Enabled"))
         .map(var0x -> var0x.stream().map(var0xx -> var0xx.asString().orElse("")).filter(var0xx -> !var0xx.isEmpty()).toList())
         .orElse(null);
      List var21 = var3.getList("enabled_features")
         .map(var0x -> var0x.stream().map(var0xx -> var0xx.asString().orElse("")).filter(var0xx -> !var0xx.isEmpty()).toList())
         .orElse(List.of());
      FeatureFlagSet var22 = FeatureFlags.DEFAULT_FLAGS;
      if (!var21.isEmpty()) {
         ArrayList var23 = new ArrayList();

         for (String var12 : var21) {
            Identifier var13 = Identifier.tryParse(var12);
            if (var13 != null) {
               var23.add(var13);
            }
         }

         var22 = FeatureFlags.REGISTRY.fromNames(var23, var0x -> {});
      }

      LinkedHashMap var24 = new LinkedHashMap();
      Path var25 = var0.resolve("datapacks");
      if (Files.isDirectory(var25)) {
         try (Stream var26 = Files.list(var25)) {
            for (Path var14 : var26.sorted().toList()) {
               var24.put(var14.getFileName().toString(), var14);
            }
         } catch (IOException var19) {
            SGVulkanite.LOGGER.warn("SGVK D0266 {}", var0, var19);
         }
      }

      StringBuilder var27 = new StringBuilder("replay|")
         .append(var0.toAbsolutePath())
         .append('|')
         .append(var1)
         .append('|')
         .append(var6)
         .append('|')
         .append(var20)
         .append('|')
         .append(var21);

      for (Entry var30 : var24.entrySet()) {
         try {
            var27.append('|').append((String)var30.getKey()).append('@').append(Files.getLastModifiedTime((Path)var30.getValue()).toMillis());
         } catch (IOException var16) {
            var27.append('|').append((String)var30.getKey());
         }
      }

      return new HiddenWorld.Spec(var27.toString(), var1, var6, null, var20, var24, var22);
   }

   private static @Nullable CompoundTag read(Path var0) {
      if (!Files.isRegularFile(var0)) {
         return null;
      }

      try {
         return NbtIo.readCompressed(var0, NbtAccounter.unlimitedHeap());
      } catch (IOException | RuntimeException var2) {
         return null;
      }
   }
}
