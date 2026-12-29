package mobius.sgvulkanite.pf0b2386f;

import com.mojang.brigadier.arguments.StringArgumentType;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public final class CeBZoWXXxt {
   private CeBZoWXXxt() {
   }

   public static CvzwRtBnYg voxy(CeBZoWXXxt.NanNkmMaEG var0, String var1, Path var2, List<Long> var3, @Nullable String var4, String var5) throws IOException {
      Path var6;
      Path var7;
      if (Files.isRegularFile(var2)) {
         var6 = var2;
         var7 = var2.getParent();
      } else {
         ArrayList var8 = new ArrayList();

         for (long var10 : var3) {
            var8.add(CRXqmwWauI.mpNiTHzQnp(var10));
         }

         var8.add(CrYUQCIKGh.hashedSeed(var0.level()));
         var7 = CRXqmwWauI.voxyFolder(var2, var8, var0.dimension(), var0.dimensions(), var4);
         var6 = CrYUQCIKGh.storage(var7);
         if (var6 == null) {
            throw new IOException("no voxy db in " + var7);
         }
      }

      String var12 = var7.getFileName().toString();
      return new CgPaJOKCtq(
         var1,
         Files.isRegularFile(var2) ? var7 : var2,
         var6,
         var0.temp("voxy-" + var12 + ".tmp"),
         var0.marker("voxy", var5.isEmpty() ? var12 : var5 + "-" + var12),
         var0.store(),
         var0.level().registryAccess().lookupOrThrow(Registries.BIOME),
         var0.minY(),
         var0.maxY()
      );
   }

   public static CvzwRtBnYg mfBZXQRGyp(CeBZoWXXxt.NanNkmMaEG var0, String var1, Path var2, String var3) {
      return new CCmTPqIlYZ(
         var1, var2, var0.level().registryAccess().lookupOrThrow(Registries.BIOME), var0.store(), var0.minY(), var0.maxY(), var0.marker("dh", var3)
      );
   }

   public static @Nullable Path dhHere(CeBZoWXXxt.NanNkmMaEG var0) {
      if (var0.world() != null) {
         return CUyCabLFBl.inWorld(var0.world(), var0.dimension());
      }

      ServerData var1 = var0.minecraft().getCurrentServer();
      if (var1 == null) {
         return null;
      }

      String var2 = var1.ip.replaceAll("[\\\\/:*?\"<>|]", "");
      String var3 = var1.ip.contains(":") ? var1.ip.substring(0, var1.ip.lastIndexOf(58)).replaceAll("[\\\\/:*?\"<>|]", "") : var2;
      Path var4 = null;

      for (Entry var6 : CUyCabLFBl.servers(var0.gameDir()).entrySet()) {
         String var7 = (String)var6.getKey();
         Path var8 = CUyCabLFBl.inServer((Path)var6.getValue(), var0.dimension());
         if (var8 != null
            && (var7.contains(", IP " + var2) || var7.contains(", IP " + var3 + ",") || var7.endsWith(", IP " + var3) || var7.contains(", IP " + var3 + "-"))
            && (var4 == null || muokUscaYy(var8, var4))) {
            var4 = var8;
         }
      }

      return var4;
   }

   private static boolean muokUscaYy(Path var0, Path var1) {
      try {
         return Files.getLastModifiedTime(var0).compareTo(Files.getLastModifiedTime(var1)) > 0;
      } catch (IOException var3) {
         return false;
      }
   }

   public static CvzwRtBnYg dh(CeBZoWXXxt.NanNkmMaEG var0, @Nullable String var1) throws IOException {
      if (var1 != null && !var1.equalsIgnoreCase("here")) {
         CRXqmwWauI.NtraTBQbpe var5 = CRXqmwWauI.world(var0.gameDir(), var1);
         if (var5 != null) {
            Path var6 = CUyCabLFBl.inWorld(var5.dir(), var0.dimension());
            if (var6 == null) {
               throw new IOException("the world " + var1 + " has no distant horizons lods of " + var0.dimension().identifier());
            } else {
               return mfBZXQRGyp(var0, "dh lods of " + var1, var6, "world-" + var1);
            }
         } else {
            Path var3 = CUyCabLFBl.servers(var0.gameDir()).get(var1);
            if (var3 != null) {
               Path var4 = CUyCabLFBl.inServer(var3, var0.dimension());
               if (var4 == null) {
                  throw new IOException("distant horizons has no lods of " + var0.dimension().identifier() + " for " + var1);
               } else {
                  return mfBZXQRGyp(var0, "dh lods of " + var1, var4, "server-" + var1);
               }
            } else {
               throw new IOException("no world in saves and no distant horizons server folder named " + var1);
            }
         }
      } else {
         Path var2 = dhHere(var0);
         if (var2 == null) {
            throw new IOException(
               "distant horizons saved nothing for " + var0.dimension().identifier() + " of this " + (var0.world() != null ? "world" : "server")
            );
         } else {
            return mfBZXQRGyp(var0, "dh lods", var2, "here");
         }
      }
   }

   public static CvzwRtBnYg regions(CeBZoWXXxt.NanNkmMaEG var0, String var1, List<Path> var2, String var3, String var4, @Nullable Runnable var5) {
      return new CnexQSBBEr(
         var1,
         var2,
         var0.dimension(),
         var3,
         var0.level(),
         var0.level().registryAccess(),
         var0.minecraft().getFixerUpper(),
         var0.store(),
         var0.marker("world", var4),
         var5
      );
   }

   public static CvzwRtBnYg explored(CeBZoWXXxt.NanNkmMaEG var0, String var1, Path var2, String var3) {
      return new CiikpYHXAx(var1, var2, var0.store(), var0.minY(), var0.maxY(), var0.marker("explored", var3));
   }

   public static @Nullable CvzwRtBnYg thisWorld(CeBZoWXXxt.NanNkmMaEG var0) {
      if (var0.world() == null) {
         return null;
      }

      List var1 = CRXqmwWauI.mSCCXRtPKB(var0.world(), var0.dimension());
      if (var1.isEmpty()) {
         return null;
      }

      IntegratedServer var2 = var0.minecraft().getSingleplayerServer();
      Runnable var3 = var2 == null ? null : () -> {
         try {
            var2.submit(() -> var2.saveEverything(true, true, false)).get(2L, TimeUnit.MINUTES);
         } catch (Exception var2x) {
            SGVulkanite.LOGGER.warn("SGVulkanite could not save the world before importing it", var2x);
         }
      };
      return ((CnexQSBBEr)regions(var0, "this worlds chunks", var1, CRXqmwWauI.generator(var0.world(), var0.dimension()), "this", var3)).newerReplaces();
   }

   public static CvzwRtBnYg voxyHere(CeBZoWXXxt.NanNkmMaEG var0, @Nullable String var1) throws IOException {
      Path var2 = CrYUQCIKGh.base(var0.minecraft());
      if (var2 != null && Files.isDirectory(var2)) {
         ArrayList var3 = new ArrayList();
         if (var0.world() != null) {
            Long var4 = CRXqmwWauI.seed(var0.world());
            if (var4 != null) {
               var3.add(var4);
            }
         }

         return voxy(var0, "voxy lods", var2, var3, var1, "");
      } else {
         throw new IOException("voxy saved nothing for this " + (var0.world() != null ? "world" : "server"));
      }
   }

   public static CvzwRtBnYg voxySource(CeBZoWXXxt.NanNkmMaEG var0, String var1, @Nullable String var2) throws IOException {
      if (var1.equalsIgnoreCase("here")) {
         return voxyHere(var0, var2);
      }

      CRXqmwWauI.NtraTBQbpe var3 = CRXqmwWauI.world(var0.gameDir(), var1);
      if (var3 != null) {
         Path var6 = CRXqmwWauI.voxyBase(var3.dir());
         if (var6 == null) {
            throw new IOException("the world " + var1 + " has no voxy lods");
         }

         Long var5 = CRXqmwWauI.seed(var3.dir());
         return voxy(var0, "voxy lods of " + var1, var6, var5 == null ? List.of() : List.of(var5), var2, "world-" + var1);
      } else {
         Path var4 = CRXqmwWauI.mCBwZBAzSn(var0.gameDir()).get(var1);
         if (var4 != null) {
            return voxy(var0, "voxy lods of " + var1, var4, List.of(), var2, "server-" + var1);
         } else {
            throw new IOException("no world in saves and no voxy server folder named " + var1);
         }
      }
   }

   public static CvzwRtBnYg world(CeBZoWXXxt.NanNkmMaEG var0, String var1) throws IOException {
      CRXqmwWauI.NtraTBQbpe var2 = CRXqmwWauI.world(var0.gameDir(), var1);
      if (var2 == null) {
         throw new IOException("no world " + var1 + " in saves");
      }

      if (var0.world() != null && Files.isSameFile(var2.dir(), var0.world())) {
         CvzwRtBnYg var4 = thisWorld(var0);
         if (var4 == null) {
            throw new IOException("this world has no saved chunks in " + var0.dimension().identifier() + " yet");
         } else {
            return var4;
         }
      } else {
         List var3 = CRXqmwWauI.mSCCXRtPKB(var2.dir(), var0.dimension());
         if (var3.isEmpty()) {
            throw new IOException("the world " + var1 + " has no chunks in " + var0.dimension().identifier());
         } else {
            return regions(var0, "chunks of " + var1, var3, CRXqmwWauI.generator(var2.dir(), var0.dimension()), var1, null);
         }
      }
   }

   public static CvzwRtBnYg bobby(CeBZoWXXxt.NanNkmMaEG var0, String var1) throws IOException {
      Path var2 = CRXqmwWauI.mKZeTddWVo(var0.gameDir()).get(var1);
      if (var2 == null) {
         throw new IOException("bobby has no folder " + var1);
      } else {
         List var3 = CRXqmwWauI.mvshNdArZq(var2, var0.dimension());
         if (var3.isEmpty()) {
            throw new IOException("bobby has no chunks of " + var0.dimension().identifier() + " for " + var1);
         } else {
            return regions(var0, "bobbys chunks of " + var1, var3, "minecraft:noise", "bobby-" + var1, null);
         }
      }
   }

   public static CvzwRtBnYg mWyqIljHXc(CeBZoWXXxt.NanNkmMaEG var0, String var1) throws IOException {
      CRXqmwWauI.NtraTBQbpe var2 = CRXqmwWauI.world(var0.gameDir(), var1);
      Path var3 = var2 != null ? CRXqmwWauI.explored(var2.dir(), var0.dimension()) : null;
      if (var3 == null) {
         Path var4 = CRXqmwWauI.mnJCBIVyBp(var0.gameDir()).get(var1);
         var3 = var4 == null ? null : var4.resolve(var0.dimension().identifier().getNamespace()).resolve(var0.dimension().identifier().getPath());
      }

      if (var3 == null || !CRXqmwWauI.mlGaCeOUQv(var3)) {
         throw new IOException("no explored chunks of " + var0.dimension().identifier() + " saved for " + var1);
      } else if (Files.isSameFile(var3, var0.explored())) {
         throw new IOException("this world's explored chunks are already there");
      } else {
         return explored(var0, "explored chunks of " + var1, var3, var1);
      }
   }

   public static CvzwRtBnYg path(CeBZoWXXxt.NanNkmMaEG var0, Path var1) throws IOException {
      if (!Files.exists(var1)) {
         throw new IOException("there is nothing at " + var1);
      }

      boolean var2 = Files.isRegularFile(var1) && var1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".zip");
      Path var3 = var0.temp("unzipped-" + Long.toHexString(System.nanoTime()));
      String var4 = var1.getFileName().toString();
      CvzwRtBnYg.NMahDyhwiD[] var5 = new CvzwRtBnYg.NMahDyhwiD[]{null};
      CvzwRtBnYg.NMahDyhwiD var6 = new CvzwRtBnYg.NMahDyhwiD(var4, var0.store(), var0.minY(), var0.maxY(), null, () -> {
         Path var6x = var1;
         if (var2) {
            long var7 = Files.size(var1);
            long[] var9 = new long[]{0L};
            var5[0].total = Math.max(1L, var7 * 2L);
            CRXqmwWauI.mlnofnkCxB(var1, var3, var2xx -> var5[0].done = var9[0] += var2xx);
            var6x = var3;
         }

         return mnbIKzAxWx(var0, var6x, var4);
      }, var2 ? () -> CRXqmwWauI.mtWZAfetlm(var3) : null);
      var5[0] = var6;
      return var6;
   }

   private static List<CvzwRtBnYg> mnbIKzAxWx(CeBZoWXXxt.NanNkmMaEG var0, Path var1, String var2) throws IOException {
      CRXqmwWauI.NHqOAqHWWP var3 = CRXqmwWauI.mxCTKrdLXr(var1, var0.dimension());
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (Path var10 : var3.dhDatabases()) {
         var7.add(mfBZXQRGyp(var0, "dh lods in " + var10.getParent().getFileName(), var10, "path-" + var2 + "-" + var10.getParent().getFileName()));
      }

      for (CRXqmwWauI.NtraTBQbpe var24 : var3.worlds()) {
         Path var11 = CUyCabLFBl.inWorld(var24.dir(), var0.dimension());
         if (var11 != null) {
            var7.add(mfBZXQRGyp(var0, "dh lods of " + var24.folder(), var11, "path-" + var24.folder()));
         }

         List var12 = CRXqmwWauI.mSCCXRtPKB(var24.dir(), var0.dimension());
         if (!var12.isEmpty()) {
            var4.add(regions(var0, "chunks of " + var24.folder(), var12, CRXqmwWauI.generator(var24.dir(), var0.dimension()), "path-" + var24.folder(), null));
         }

         Path var13 = CRXqmwWauI.explored(var24.dir(), var0.dimension());
         if (var13 != null && !Files.isSameFile(var13, var0.explored())) {
            var5.add(explored(var0, "explored chunks of " + var24.folder(), var13, "path-" + var24.folder()));
         }

         Path var14 = CRXqmwWauI.voxyBase(var24.dir());
         if (var14 != null) {
            Long var15 = CRXqmwWauI.seed(var24.dir());

            try {
               var6.add(voxy(var0, "voxy lods of " + var24.folder(), var14, var15 == null ? List.of() : List.of(var15), null, "path-" + var24.folder()));
            } catch (IOException var18) {
               var8.add(var18.getMessage());
            }
         }
      }

      for (Path var25 : var3.regionFolders()) {
         var4.add(regions(var0, "chunks in " + var25.getFileName(), List.of(var25), "minecraft:noise", "path-" + var2, null));
      }

      for (Path var26 : var3.exploredFolders()) {
         var5.add(explored(var0, "explored chunks in " + var26.getFileName(), var26, "path-" + var2));
      }

      for (Path var27 : var3.voxyBases()) {
         try {
            var6.add(voxy(var0, "voxy lods in " + var27.getFileName(), var27, List.of(), null, "path-" + var2));
         } catch (IOException var17) {
            var8.add(var17.getMessage());
         }
      }

      ArrayList var23 = new ArrayList(var4);
      var23.addAll(var5);
      var23.addAll(var6);
      var23.addAll(var7);
      if (var23.isEmpty() && !var8.isEmpty()) {
         throw new IOException(String.join("; ", var8));
      } else {
         return var23;
      }
   }

   public static Component list(CeBZoWXXxt.NanNkmMaEG var0) {
      MutableComponent var1 = Component.literal("SGVulkanite: What can be imported into " + var0.dimension().identifier() + " here:");
      int var2 = 0;
      ResourceKey var3 = var0.dimension();
      Path var4 = CrYUQCIKGh.base(var0.minecraft());
      if (var4 != null && CRXqmwWauI.mGzvNrgzcI(var4)) {
         var2 += meHfbIpHfX(var1, "Voxy LODs of this " + (var0.world() != null ? "world" : "server"), "/sgvulkanite import voxy");
      }

      if (dhHere(var0) != null) {
         var2 += meHfbIpHfX(var1, "Distant Horizons LODs of this " + (var0.world() != null ? "world" : "server"), "/sgvulkanite import dh");
      }

      if (var0.world() != null && !CRXqmwWauI.mSCCXRtPKB(var0.world(), var3).isEmpty()) {
         var2 += meHfbIpHfX(var1, "this worlds own chunks", "/sgvulkanite import world " + mETzLBCWEz(var0.world().getFileName().toString()));
      }

      for (CRXqmwWauI.NtraTBQbpe var6 : CRXqmwWauI.mvHdWSXtDx(var0.gameDir())) {
         boolean var7 = var0.world() != null && var6.dir().toAbsolutePath().normalize().equals(var0.world().toAbsolutePath().normalize());
         if (!var7) {
            String var8 = mETzLBCWEz(var6.folder());
            if (!CRXqmwWauI.mSCCXRtPKB(var6.dir(), var3).isEmpty()) {
               var2 += meHfbIpHfX(var1, "chunks of the world " + var6.folder(), "/sgvulkanite import world " + var8);
            }

            Path var9 = CRXqmwWauI.voxyBase(var6.dir());
            if (var9 != null && CRXqmwWauI.mGzvNrgzcI(var9)) {
               var2 += meHfbIpHfX(var1, "Voxy LODs of the world " + var6.folder(), "/sgvulkanite import voxy " + var8);
            }

            if (CRXqmwWauI.explored(var6.dir(), var3) != null) {
               var2 += meHfbIpHfX(var1, "SGVulkanite LODs of the world " + var6.folder(), "/sgvulkanite import sgvulkanite " + var8);
            }

            if (CUyCabLFBl.inWorld(var6.dir(), var3) != null) {
               var2 += meHfbIpHfX(var1, "Distant Horizons LODs of the world " + var6.folder(), "/sgvulkanite import dh " + var8);
            }
         }
      }

      Path var10 = dhHere(var0);

      for (Entry var15 : CUyCabLFBl.servers(var0.gameDir()).entrySet()) {
         Path var19 = CUyCabLFBl.inServer((Path)var15.getValue(), var3);
         if (var19 != null && !var19.equals(var10)) {
            var2 += meHfbIpHfX(var1, "Distant Horizons LODs of " + (String)var15.getKey(), "/sgvulkanite import dh " + mETzLBCWEz((String)var15.getKey()));
         }
      }

      for (Entry var16 : CRXqmwWauI.mCBwZBAzSn(var0.gameDir()).entrySet()) {
         if ((var4 == null || !((Path)var16.getValue()).toAbsolutePath().normalize().equals(var4.toAbsolutePath().normalize()))
            && CRXqmwWauI.mGzvNrgzcI((Path)var16.getValue())) {
            var2 += meHfbIpHfX(var1, "Voxy LODs of " + (String)var16.getKey(), "/sgvulkanite import voxy " + mETzLBCWEz((String)var16.getKey()));
         }
      }

      for (Entry var17 : CRXqmwWauI.mnJCBIVyBp(var0.gameDir()).entrySet()) {
         Path var20 = ((Path)var17.getValue()).resolve(var3.identifier().getNamespace()).resolve(var3.identifier().getPath());
         if (CRXqmwWauI.mlGaCeOUQv(var20) && !var20.toAbsolutePath().normalize().equals(var0.explored().toAbsolutePath().normalize())) {
            var2 += meHfbIpHfX(var1, "SGVulkanite LODs of " + (String)var17.getKey(), "/sgvulkanite import sgvulkanite " + mETzLBCWEz((String)var17.getKey()));
         }
      }

      for (Entry var18 : CRXqmwWauI.mKZeTddWVo(var0.gameDir()).entrySet()) {
         if (!CRXqmwWauI.mvshNdArZq((Path)var18.getValue(), var3).isEmpty()) {
            var2 += meHfbIpHfX(var1, "Bobby chunks of " + (String)var18.getKey(), "/sgvulkanite import bobby " + mETzLBCWEz((String)var18.getKey()));
         }
      }

      if (var2 == 0) {
         var1.append("\n  Nothing found. To import any folder or zip: /sgvulkanite import path <path>");
      } else {
         var1.append("\n  or any folder or zip: /sgvulkanite import path <path>");
      }

      return var1;
   }

   private static int meHfbIpHfX(MutableComponent var0, String var1, String var2) {
      var0.append("\n  ").append(mDTnOzpsqA("[Import]", var2)).append(" " + var1);
      return 1;
   }

   public static MutableComponent mDTnOzpsqA(String var0, String var1) {
      return Component.literal(var0)
         .withStyle(var1x -> var1x.withColor(ChatFormatting.GREEN).withClickEvent(new RunCommand(var1)).withHoverEvent(new ShowText(Component.literal(var1))));
   }

   public static String mETzLBCWEz(String var0) {
      return StringArgumentType.escapeIfRequired(var0);
   }

   public static List<String> mAUNRmrQeF(Minecraft var0) {
      return CRXqmwWauI.mvHdWSXtDx(var0.gameDirectory.toPath()).stream().map(CRXqmwWauI.NtraTBQbpe::folder).toList();
   }

   public static List<String> mwwMCNdADA(Minecraft var0) {
      Path var1 = var0.gameDirectory.toPath();
      ArrayList var2 = new ArrayList<>(List.of("here"));

      for (CRXqmwWauI.NtraTBQbpe var4 : CRXqmwWauI.mvHdWSXtDx(var1)) {
         if (CRXqmwWauI.voxyBase(var4.dir()) != null) {
            var2.add(var4.folder());
         }
      }

      var2.addAll(CRXqmwWauI.mCBwZBAzSn(var1).keySet());
      return var2;
   }

   public static List<String> mIITthqRvF(Minecraft var0, String var1) {
      Path var2 = var0.gameDirectory.toPath();
      Path var3;
      if (var1.equalsIgnoreCase("here")) {
         var3 = CrYUQCIKGh.base(var0);
      } else {
         CRXqmwWauI.NtraTBQbpe var4 = CRXqmwWauI.world(var2, var1);
         var3 = var4 != null ? CRXqmwWauI.voxyBase(var4.dir()) : CRXqmwWauI.mCBwZBAzSn(var2).get(var1);
      }

      return var3 == null ? List.of() : CRXqmwWauI.mvJfcSfDZJ(var3);
   }

   public static List<String> mHxsZNSJln(Minecraft var0) {
      Path var1 = var0.gameDirectory.toPath();
      ArrayList var2 = new ArrayList<>(List.of("here"));

      for (CRXqmwWauI.NtraTBQbpe var4 : CRXqmwWauI.mvHdWSXtDx(var1)) {
         for (ResourceKey var6 : List.of(Level.OVERWORLD, Level.NETHER, Level.END)) {
            if (CUyCabLFBl.inWorld(var4.dir(), var6) != null) {
               var2.add(var4.folder());
               break;
            }
         }
      }

      var2.addAll(CUyCabLFBl.servers(var1).keySet());
      return var2;
   }

   public static List<String> mbipCcETFA(Minecraft var0) {
      return List.copyOf(CRXqmwWauI.mKZeTddWVo(var0.gameDirectory.toPath()).keySet());
   }

   public static List<String> mAwXpOvfmr(Minecraft var0) {
      Path var1 = var0.gameDirectory.toPath();
      ArrayList var2 = new ArrayList();

      for (CRXqmwWauI.NtraTBQbpe var4 : CRXqmwWauI.mvHdWSXtDx(var1)) {
         for (String var8 : new String[]{"sgvulkanite", "seedlod"}) {
            if (Files.isDirectory(var4.dir().resolve(var8))) {
               var2.add(var4.folder());
               break;
            }
         }
      }

      var2.addAll(CRXqmwWauI.mnJCBIVyBp(var1).keySet());
      return var2;
   }

   public record NanNkmMaEG(Minecraft minecraft, ClientLevel level, CMgnelgVHr store, Path explored, @Nullable Path world) {
      Path gameDir() {
         return this.minecraft.gameDirectory.toPath();
      }

      ResourceKey<Level> dimension() {
         return this.level.dimension();
      }

      int minY() {
         return this.level.getMinY();
      }

      int maxY() {
         return this.level.getMinY() + this.level.getHeight();
      }

      Set<ResourceKey<Level>> dimensions() {
         LinkedHashSet var1 = new LinkedHashSet<>(List.of(Level.OVERWORLD, Level.NETHER, Level.END));
         if (this.minecraft.getConnection() != null) {
            var1.addAll(this.minecraft.getConnection().levels());
         }

         return var1;
      }

      Path marker(String var1, String var2) {
         return this.explored.resolve("imported").resolve(var1 + "-" + var2.replaceAll("[^A-Za-z0-9._-]", "_") + ".txt");
      }

      Path temp(String var1) {
         return this.explored.resolve("import-temp").resolve(var1);
      }
   }
}
