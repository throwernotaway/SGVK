package mobius.sgvulkanite.pf47f8a2d;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pe5bbb577.CWpydgVLix;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import org.jspecify.annotations.Nullable;

public final class CEhAmDUDmg {
   private static final String[] foPMPIPMOc = new String[]{"sgvulkanite", "seedlod"};

   private CEhAmDUDmg() {
   }

   public static List<CEhAmDUDmg.NXIoTEAeBg> miBUbqNFCE(Path var0) {
      Path var1 = var0.resolve("saves");
      if (!Files.isDirectory(var1)) {
         return List.of();
      }

      try (Stream var2 = Files.list(var1)) {
         return var2.filter(var0x -> Files.isRegularFile(var0x.resolve("level.dat")) || Files.isRegularFile(var0x.resolve("level.dat_old")))
            .sorted()
            .map(var0x -> new CEhAmDUDmg.NXIoTEAeBg(var0x.getFileName().toString(), var0x))
            .toList();
      } catch (IOException var7) {
         return List.of();
      }
   }

   public static CEhAmDUDmg.@Nullable NXIoTEAeBg world(Path var0, String var1) {
      for (CEhAmDUDmg.NXIoTEAeBg var3 : miBUbqNFCE(var0)) {
         if (var3.folder().equals(var1)) {
            return var3;
         }
      }

      for (CEhAmDUDmg.NXIoTEAeBg var5 : miBUbqNFCE(var0)) {
         if (var5.folder().equalsIgnoreCase(var1)) {
            return var5;
         }
      }

      return null;
   }

   public static @Nullable Long seed(Path var0) {
      CompoundTag var1 = read(var0.resolve("data").resolve("minecraft").resolve("world_gen_settings.dat"));
      if (var1 != null) {
         Optional var2 = CWpydgVLix.mUbJYmdxSx(var1, "data").flatMap(var0x -> CWpydgVLix.mzNSGYxIwL(var0x, "seed"));
         if (var2.isPresent()) {
            return (Long)var2.get();
         }
      }

      for (String var5 : new String[]{"level.dat", "level.dat_old"}) {
         CompoundTag var6 = read(var0.resolve(var5));
         Optional var7 = var6 == null ? Optional.empty() : CWpydgVLix.mUbJYmdxSx(var6, "Data");
         if (var7.isPresent()) {
            Optional var8 = CWpydgVLix.mUbJYmdxSx((CompoundTag)var7.get(), "WorldGenSettings")
               .flatMap(var0x -> CWpydgVLix.mzNSGYxIwL(var0x, "seed"))
               .or(() -> CWpydgVLix.mzNSGYxIwL((CompoundTag)var7.get(), "RandomSeed"));
            if (var8.isPresent()) {
               return (Long)var8.get();
            }
         }
      }

      return null;
   }

   public static String generator(Path var0, ResourceKey<Level> var1) {
      String var2 = var1.m_135782_().toString();
      CompoundTag var3 = read(var0.resolve("data").resolve("minecraft").resolve("world_gen_settings.dat"));
      Optional var4 = var3 == null ? Optional.empty() : CWpydgVLix.mUbJYmdxSx(var3, "data").flatMap(var0x -> CWpydgVLix.mUbJYmdxSx(var0x, "dimensions"));
      if (var4.isEmpty()) {
         CompoundTag var5 = read(var0.resolve("level.dat"));
         var4 = var5 == null
            ? Optional.empty()
            : CWpydgVLix.mUbJYmdxSx(var5, "Data")
               .flatMap(var0x -> CWpydgVLix.mUbJYmdxSx(var0x, "WorldGenSettings"))
               .flatMap(var0x -> CWpydgVLix.mUbJYmdxSx(var0x, "dimensions"));
      }

      return var4.<CompoundTag>flatMap(var1x -> CWpydgVLix.mUbJYmdxSx(var1x, var2))
         .flatMap(var0x -> CWpydgVLix.mUbJYmdxSx(var0x, "generator"))
         .flatMap(var0x -> CWpydgVLix.mnLQalZwEB(var0x, "type"))
         .orElse("minecraft:noise");
   }

   public static String mGlcHLGRIj(Path var0) {
      CompoundTag var1 = read(var0.resolve("level.dat"));
      return var1 == null
         ? var0.getFileName().toString()
         : CWpydgVLix.mUbJYmdxSx(var1, "Data").flatMap(var0x -> CWpydgVLix.mnLQalZwEB(var0x, "LevelName")).orElse(var0.getFileName().toString());
   }

   private static @Nullable CompoundTag read(Path var0) {
      if (!Files.isRegularFile(var0)) {
         return null;
      }

      try {
         return NbtIo.m_128937_(var0.toFile());
      } catch (IOException | RuntimeException var8) {
         try (InputStream var2 = Files.newInputStream(var0)) {
            return NbtIo.m_128934_(new DataInputStream(var2), NbtAccounter.f_128917_);
         } catch (IOException | RuntimeException var7) {
            return null;
         }
      }
   }

   public static List<Path> mfjuqYJjWW(Path var0, ResourceKey<Level> var1) {
      ResourceLocation var2 = var1.m_135782_();
      ArrayList var3 = new ArrayList();
      var3.add(var0.resolve("dimensions").resolve(var2.m_135827_()).resolve(var2.m_135815_()).resolve("region"));
      if (var1 == Level.f_46428_) {
         var3.add(var0.resolve("region"));
      } else if (var1 == Level.f_46429_) {
         var3.add(var0.resolve("DIM-1").resolve("region"));
      } else if (var1 == Level.f_46430_) {
         var3.add(var0.resolve("DIM1").resolve("region"));
      }

      return var3.stream().filter(CEhAmDUDmg::mfAJRQxSsz).toList();
   }

   public static boolean mfAJRQxSsz(Path var0) {
      return mFyLHvSPnS(var0, var0x -> var0x.startsWith("r.") && var0x.endsWith(".mca"));
   }

   public static boolean mkrmqOHKaR(Path var0) {
      return mFyLHvSPnS(var0, var0x -> var0x.startsWith("r.") && var0x.endsWith(".sld"));
   }

   private static boolean mFyLHvSPnS(Path var0, Predicate<String> var1) {
      if (!Files.isDirectory(var0)) {
         return false;
      }

      try (Stream var2 = Files.list(var0)) {
         return var2.anyMatch(var1x -> var1.test(var1x.getFileName().toString()));
      } catch (IOException var7) {
         return false;
      }
   }

   public static long mAeaGWlkfo(List<Path> var0) {
      return milayiCYIs(var0, Long.MAX_VALUE);
   }

   public static long milayiCYIs(List<Path> var0, long var1) {
      long var3 = 0L;

      for (Path var6 : var0) {
         var3 = Math.max(var3, mufsqInSJr(var6, ".mca", var1));
      }

      return var3;
   }

   public static long mVafLvDEDh(Path var0) {
      return mufsqInSJr(var0, ".sld", Long.MAX_VALUE);
   }

   public static long mkTujscDPf(Path var0, long var1) {
      return mufsqInSJr(var0, ".sld", var1);
   }

   private static long mufsqInSJr(Path var0, String var1, long var2) {
      long var4 = 0L;

      try (Stream var6 = Files.list(var0)) {
         for (Path var8 : var6.toList()) {
            if (var8.getFileName().toString().endsWith(var1)) {
               long var9 = Files.getLastModifiedTime(var8).toMillis();
               if (var9 < var2) {
                  var4 = Math.max(var4, var9);
               }
            }
         }
      } catch (IOException var13) {
      }

      return var4;
   }

   public static @Nullable Path explored(Path var0, ResourceKey<Level> var1) {
      ResourceLocation var2 = var1.m_135782_();

      for (String var6 : foPMPIPMOc) {
         Path var7 = var0.resolve(var6).resolve(var2.m_135827_()).resolve(var2.m_135815_());
         if (mkrmqOHKaR(var7)) {
            return var7;
         }
      }

      return null;
   }

   public static Map<String, Path> mDHBXwVhRb(Path var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (String var5 : foPMPIPMOc) {
         mMmjLLjHLm(var0.resolve(var5).resolve("servers")).forEach(var1x -> var1.putIfAbsent(var1x.getFileName().toString(), var1x));
      }

      return var1;
   }

   public static Map<String, Path> mljINXgGAy(Path var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      mMmjLLjHLm(var0.resolve(".voxy").resolve("saves")).forEach(var1x -> var1.put(var1x.getFileName().toString(), var1x));
      return var1;
   }

   public static @Nullable Path voxyBase(Path var0) {
      Path var1 = var0.resolve("voxy");
      return Files.isDirectory(var1) ? var1 : null;
   }

   public static Path voxyFolder(Path var0, Collection<Long> var1, ResourceKey<Level> var2, Collection<ResourceKey<Level>> var3, @Nullable String var4) throws IOException {
      List var5 = CdkyCbbCth.folders(var0);
      if (var5.isEmpty()) {
         throw new IOException("no voxy lods in " + var0);
      }

      if (var4 != null) {
         for (Path var15 : var5) {
            if (var15.getFileName().toString().equalsIgnoreCase(var4) || var15.getFileName().toString().startsWith(var4.toLowerCase(Locale.ROOT))) {
               return var15;
            }
         }

         throw new IOException("no voxy folder " + var4 + " in " + var0 + ", there are " + mciVgQvgnh(var5));
      } else {
         HashSet var6 = new HashSet();

         for (long var8 : var1) {
            String var10 = CdkyCbbCth.worldId(var8, var2);

            for (Path var12 : var5) {
               if (var12.getFileName().toString().equals(var10)) {
                  return var12;
               }
            }

            for (ResourceKey var17 : var3) {
               if (var17 != var2) {
                  var6.add(CdkyCbbCth.worldId(var8, var17));
               }
            }
         }

         List var14 = var5.stream().filter(var1x -> !var6.contains(var1x.getFileName().toString())).toList();
         if (var14.size() == 1) {
            return (Path)var14.get(0);
         } else if (var14.isEmpty()) {
            throw new IOException("voxy has only lods of other dimensions in " + var0);
         } else {
            throw new IOException("cant tell which voxy folder in " + var0 + " is " + var2.m_135782_() + ", name one of " + mciVgQvgnh(var14));
         }
      }
   }

   public static boolean mmBqyNIOZm(Path var0) {
      return !mQvUvbFsyJ(var0).isEmpty();
   }

   public static List<String> mQvUvbFsyJ(Path var0) {
      try {
         return CdkyCbbCth.folders(var0).stream().map(var0x -> var0x.getFileName().toString()).toList();
      } catch (IOException var2) {
         return List.of();
      }
   }

   public static long mYgofPjoob(long var0) {
      return BiomeManager.m_47877_(var0);
   }

   private static String mciVgQvgnh(List<Path> var0) {
      return String.join(", ", var0.stream().map(var0x -> var0x.getFileName().toString()).toList());
   }

   public static Map<String, Path> mGnstPuuOc(Path var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      mMmjLLjHLm(var0.resolve(".bobby")).forEach(var1x -> var1.put(var1x.getFileName().toString(), var1x));
      return var1;
   }

   public static List<Path> mxlaPEdluX(Path var0, ResourceKey<Level> var1) {
      ResourceLocation var2 = var1.m_135782_();
      ArrayList var3 = new ArrayList();

      try (Stream var4 = Files.walk(var0, 6)) {
         for (Path var6 : var4.filter(var0x -> Files.isDirectory(var0x)).toList()) {
            if (mfAJRQxSsz(var6)) {
               Path var7 = var6.getParent();
               boolean var8 = var6.getFileName().toString().equals(var2.m_135815_()) && var7 != null && var7.getFileName().toString().equals(var2.m_135827_());
               boolean var9 = var6.getFileName().toString().equals("region") && var7 != null && mfjuqYJjWW(var7, var1).contains(var6);
               boolean var10 = var6.getFileName().toString().equals("region")
                  && var7 != null
                  && var7.getFileName().toString().equals(var2.m_135815_())
                  && var7.getParent() != null
                  && var7.getParent().getFileName().toString().equals(var2.m_135827_());
               if (var8 || var9 || var10) {
                  var3.add(var6);
               }
            }
         }
      } catch (IOException var13) {
      }

      return var3;
   }

   private static List<Path> mMmjLLjHLm(Path var0) {
      if (!Files.isDirectory(var0)) {
         return List.of();
      }

      try (Stream var1 = Files.list(var0)) {
         return var1.filter(var0x -> Files.isDirectory(var0x)).sorted().toList();
      } catch (IOException var6) {
         return List.of();
      }
   }

   public static CEhAmDUDmg.NtsqXqiIDl mVuXfoFmSR(Path var0, ResourceKey<Level> var1) throws IOException {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      if (Files.isRegularFile(var0)) {
         if (var0.getFileName().toString().equalsIgnoreCase("DistantHorizons.sqlite")) {
            var6.add(var0);
         } else {
            var3.add(var0);
         }

         return new CEhAmDUDmg.NtsqXqiIDl(var2, var3, var4, var5, var6);
      } else {
         List var7;
         try (Stream var8 = Files.walk(var0, 10)) {
            var7 = var8.filter(var0x -> Files.isDirectory(var0x)).toList();
         }

         for (Path var9 : var7) {
            if (Files.isRegularFile(var9.resolve("level.dat")) || Files.isRegularFile(var9.resolve("level.dat_old"))) {
               var2.add(new CEhAmDUDmg.NXIoTEAeBg(var9.getFileName().toString(), var9));
            }
         }

         Predicate var19 = var1x -> var2.stream().anyMatch(var1xx -> var1x.startsWith(var1xx.dir()));
         ArrayList var20 = new ArrayList();

         for (Path var11 : var7) {
            if (!var19.test(var11)) {
               if (mfAJRQxSsz(var11)) {
                  var20.add(var11);
               }

               if (mkrmqOHKaR(var11)) {
                  var5.add(var11);
               }

               if (var2.stream().noneMatch(var1x -> var1x.dir().startsWith(var11))
                  && !CdkyCbbCth.folders(var11).isEmpty()
                  && var3.stream().noneMatch(var11::startsWith)) {
                  var3.add(var11);
               }
            }
         }

         if (var3.isEmpty() && var2.isEmpty() && CdkyCbbCth.storage(var0) != null) {
            var3.add(var0);
         }

         List var21 = mxlaPEdluX(var0, var1).stream().filter(var1x -> !var19.test(var1x)).toList();
         var4.addAll(!var21.isEmpty() ? var21 : (var20.size() == 1 ? var20 : List.of()));
         ResourceLocation var22 = var1.m_135782_();
         var5.removeIf(
            var2x -> var5.size() > 1
               && (
                  !var2x.getFileName().toString().equals(var22.m_135815_())
                     || var2x.getParent() == null
                     || !var2x.getParent().getFileName().toString().equals(var22.m_135827_())
               )
         );
         ArrayList var12 = new ArrayList();

         for (Path var14 : var7) {
            Path var15 = var14.resolve("DistantHorizons.sqlite");
            if (!var19.test(var14) && Files.isRegularFile(var15)) {
               var12.add(var15);
            }
         }

         List var23 = var12.stream().filter(var1x -> var1x.getParent().getFileName().toString().equals(var22.m_135827_() + "@@" + var22.m_135815_())).toList();
         var6.addAll(!var23.isEmpty() ? var23 : (var12.size() == 1 ? var12 : List.of()));
         return new CEhAmDUDmg.NtsqXqiIDl(var2, var3, var4, var5, var6);
      }
   }

   public static void mBUydKkaUe(Path var0, Path var1, LongConsumer var2) throws IOException {
      Files.createDirectories(var1);
      Path var3 = var1.toAbsolutePath().normalize();

      try (ZipFile var4 = new ZipFile(var0.toFile())) {
         Enumeration var5 = var4.entries();
         byte[] var6 = new byte[65536];

         while (var5.hasMoreElements()) {
            ZipEntry var7 = (ZipEntry)var5.nextElement();
            Path var8 = var3.resolve(var7.getName()).normalize();
            if (var8.startsWith(var3)) {
               if (var7.isDirectory()) {
                  Files.createDirectories(var8);
               } else {
                  Files.createDirectories(var8.getParent());

                  int var11;
                  try (
                     InputStream var9 = var4.getInputStream(var7);
                     OutputStream var10 = Files.newOutputStream(var8);
                  ) {
                     while ((var11 = var9.read(var6)) > 0) {
                        var10.write(var6, 0, var11);
                        var2.accept(var11);
                     }
                  }
               }
            }
         }
      }
   }

   public static void mVXKXbTcKv(Path var0) {
      if (Files.exists(var0)) {
         try (Stream var1 = Files.walk(var0)) {
            for (Path var3 : var1.sorted(Comparator.reverseOrder()).toList()) {
               Files.deleteIfExists(var3);
            }
         } catch (IOException var6) {
            SGVulkanite.LOGGER.warn("Could not delete {}", var0, var6);
         }
      }
   }

   public record NXIoTEAeBg(String folder, Path dir) {
   }

   public record NtsqXqiIDl(
      List<CEhAmDUDmg.NXIoTEAeBg> worlds, List<Path> voxyBases, List<Path> regionFolders, List<Path> exploredFolders, List<Path> dhDatabases
   ) {
   }
}
