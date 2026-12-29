package mobius.sgvulkanite.pf47f8a2d;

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
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public final class CEwgbRNJzB {
   private CEwgbRNJzB() {
   }

   public static CAZWbsLOMG voxy(CEwgbRNJzB.NwAIvSHepR var0, String var1, Path var2, List<Long> var3, @Nullable String var4, String var5) throws IOException {
      Path var6;
      Path var7;
      if (Files.isRegularFile(var2)) {
         var6 = var2;
         var7 = var2.getParent();
      } else {
         ArrayList var8 = new ArrayList();

         for (long var10 : var3) {
            var8.add(CEhAmDUDmg.mYgofPjoob(var10));
         }

         var8.add(CdkyCbbCth.hashedSeed(var0.level()));
         var7 = CEhAmDUDmg.voxyFolder(var2, var8, var0.dimension(), var0.dimensions(), var4);
         var6 = CdkyCbbCth.storage(var7);
         if (var6 == null) {
            throw new IOException("no voxy db in " + var7);
         }
      }

      String var12 = var7.getFileName().toString();
      return new CLDxiaSqok(
         var1,
         Files.isRegularFile(var2) ? var7 : var2,
         var6,
         var0.temp("voxy-" + var12 + ".tmp"),
         var0.marker("voxy", var5.isEmpty() ? var12 : var5 + "-" + var12),
         var0.store(),
         var0.level().m_9598_().m_255025_(Registries.f_256952_),
         var0.minY(),
         var0.maxY()
      );
   }

   public static CAZWbsLOMG makciOhlVJ(CEwgbRNJzB.NwAIvSHepR var0, String var1, Path var2, String var3) {
      return new CpgUtXYdRa(var1, var2, var0.level().m_9598_().m_255025_(Registries.f_256952_), var0.store(), var0.minY(), var0.maxY(), var0.marker("dh", var3));
   }

   public static @Nullable Path dhHere(CEwgbRNJzB.NwAIvSHepR var0) {
      if (var0.world() != null) {
         return CFoYtUrgnf.inWorld(var0.world(), var0.dimension());
      }

      ServerData var1 = var0.minecraft().m_91089_();
      if (var1 == null) {
         return null;
      }

      String var2 = var1.f_105363_.replaceAll("[\\\\/:*?\"<>|]", "");
      String var3 = var1.f_105363_.contains(":") ? var1.f_105363_.substring(0, var1.f_105363_.lastIndexOf(58)).replaceAll("[\\\\/:*?\"<>|]", "") : var2;
      Path var4 = null;

      for (Entry var6 : CFoYtUrgnf.servers(var0.gameDir()).entrySet()) {
         String var7 = (String)var6.getKey();
         Path var8 = CFoYtUrgnf.inServer((Path)var6.getValue(), var0.dimension());
         if (var8 != null
            && (var7.contains(", IP " + var2) || var7.contains(", IP " + var3 + ",") || var7.endsWith(", IP " + var3) || var7.contains(", IP " + var3 + "-"))
            && (var4 == null || mjuZpoXNeE(var8, var4))) {
            var4 = var8;
         }
      }

      return var4;
   }

   private static boolean mjuZpoXNeE(Path var0, Path var1) {
      try {
         return Files.getLastModifiedTime(var0).compareTo(Files.getLastModifiedTime(var1)) > 0;
      } catch (IOException var3) {
         return false;
      }
   }

   public static CAZWbsLOMG dh(CEwgbRNJzB.NwAIvSHepR var0, @Nullable String var1) throws IOException {
      if (var1 != null && !var1.equalsIgnoreCase("here")) {
         CEhAmDUDmg.NXIoTEAeBg var5 = CEhAmDUDmg.world(var0.gameDir(), var1);
         if (var5 != null) {
            Path var6 = CFoYtUrgnf.inWorld(var5.dir(), var0.dimension());
            if (var6 == null) {
               throw new IOException("the world " + var1 + " has no distant horizons lods of " + var0.dimension().m_135782_());
            } else {
               return makciOhlVJ(var0, "dh lods of " + var1, var6, "world-" + var1);
            }
         } else {
            Path var3 = CFoYtUrgnf.servers(var0.gameDir()).get(var1);
            if (var3 != null) {
               Path var4 = CFoYtUrgnf.inServer(var3, var0.dimension());
               if (var4 == null) {
                  throw new IOException("distant horizons has no lods of " + var0.dimension().m_135782_() + " for " + var1);
               } else {
                  return makciOhlVJ(var0, "dh lods of " + var1, var4, "server-" + var1);
               }
            } else {
               throw new IOException("no world in saves and no distant horizons server folder named " + var1);
            }
         }
      } else {
         Path var2 = dhHere(var0);
         if (var2 == null) {
            throw new IOException(
               "distant horizons saved nothing for " + var0.dimension().m_135782_() + " of this " + (var0.world() != null ? "world" : "server")
            );
         } else {
            return makciOhlVJ(var0, "dh lods", var2, "here");
         }
      }
   }

   public static CAZWbsLOMG regions(CEwgbRNJzB.NwAIvSHepR var0, String var1, List<Path> var2, String var3, String var4, @Nullable Runnable var5) {
      return new CYVEbSsYsw(
         var1, var2, var0.dimension(), var3, var0.level(), var0.level().m_9598_(), var0.minecraft().m_91295_(), var0.store(), var0.marker("world", var4), var5
      );
   }

   public static CAZWbsLOMG explored(CEwgbRNJzB.NwAIvSHepR var0, String var1, Path var2, String var3) {
      return new CRESWXicEi(var1, var2, var0.store(), var0.minY(), var0.maxY(), var0.marker("explored", var3));
   }

   public static @Nullable CAZWbsLOMG thisWorld(CEwgbRNJzB.NwAIvSHepR var0) {
      if (var0.world() == null) {
         return null;
      }

      List var1 = CEhAmDUDmg.mfjuqYJjWW(var0.world(), var0.dimension());
      if (var1.isEmpty()) {
         return null;
      }

      IntegratedServer var2 = var0.minecraft().m_91092_();
      Runnable var3 = var2 == null ? null : () -> {
         try {
            var2.m_18691_(() -> var2.m_195514_(true, true, false)).get(2L, TimeUnit.MINUTES);
         } catch (Exception var2x) {
            SGVulkanite.LOGGER.warn("SGVulkanite could not save the world before importing it", var2x);
         }
      };
      return ((CYVEbSsYsw)regions(var0, "this worlds chunks", var1, CEhAmDUDmg.generator(var0.world(), var0.dimension()), "this", var3)).newerReplaces();
   }

   public static CAZWbsLOMG voxyHere(CEwgbRNJzB.NwAIvSHepR var0, @Nullable String var1) throws IOException {
      Path var2 = CdkyCbbCth.base(var0.minecraft());
      if (var2 != null && Files.isDirectory(var2)) {
         ArrayList var3 = new ArrayList();
         if (var0.world() != null) {
            Long var4 = CEhAmDUDmg.seed(var0.world());
            if (var4 != null) {
               var3.add(var4);
            }
         }

         return voxy(var0, "voxy lods", var2, var3, var1, "");
      } else {
         throw new IOException("voxy saved nothing for this " + (var0.world() != null ? "world" : "server"));
      }
   }

   public static CAZWbsLOMG voxySource(CEwgbRNJzB.NwAIvSHepR var0, String var1, @Nullable String var2) throws IOException {
      if (var1.equalsIgnoreCase("here")) {
         return voxyHere(var0, var2);
      }

      CEhAmDUDmg.NXIoTEAeBg var3 = CEhAmDUDmg.world(var0.gameDir(), var1);
      if (var3 != null) {
         Path var6 = CEhAmDUDmg.voxyBase(var3.dir());
         if (var6 == null) {
            throw new IOException("the world " + var1 + " has no voxy lods");
         }

         Long var5 = CEhAmDUDmg.seed(var3.dir());
         return voxy(var0, "voxy lods of " + var1, var6, var5 == null ? List.of() : List.of(var5), var2, "world-" + var1);
      } else {
         Path var4 = CEhAmDUDmg.mljINXgGAy(var0.gameDir()).get(var1);
         if (var4 != null) {
            return voxy(var0, "voxy lods of " + var1, var4, List.of(), var2, "server-" + var1);
         } else {
            throw new IOException("no world in saves and no voxy server folder named " + var1);
         }
      }
   }

   public static CAZWbsLOMG world(CEwgbRNJzB.NwAIvSHepR var0, String var1) throws IOException {
      CEhAmDUDmg.NXIoTEAeBg var2 = CEhAmDUDmg.world(var0.gameDir(), var1);
      if (var2 == null) {
         throw new IOException("no world " + var1 + " in saves");
      }

      if (var0.world() != null && Files.isSameFile(var2.dir(), var0.world())) {
         CAZWbsLOMG var4 = thisWorld(var0);
         if (var4 == null) {
            throw new IOException("this world has no saved chunks in " + var0.dimension().m_135782_() + " yet");
         } else {
            return var4;
         }
      } else {
         List var3 = CEhAmDUDmg.mfjuqYJjWW(var2.dir(), var0.dimension());
         if (var3.isEmpty()) {
            throw new IOException("the world " + var1 + " has no chunks in " + var0.dimension().m_135782_());
         } else {
            return regions(var0, "chunks of " + var1, var3, CEhAmDUDmg.generator(var2.dir(), var0.dimension()), var1, null);
         }
      }
   }

   public static CAZWbsLOMG bobby(CEwgbRNJzB.NwAIvSHepR var0, String var1) throws IOException {
      Path var2 = CEhAmDUDmg.mGnstPuuOc(var0.gameDir()).get(var1);
      if (var2 == null) {
         throw new IOException("bobby has no folder " + var1);
      } else {
         List var3 = CEhAmDUDmg.mxlaPEdluX(var2, var0.dimension());
         if (var3.isEmpty()) {
            throw new IOException("bobby has no chunks of " + var0.dimension().m_135782_() + " for " + var1);
         } else {
            return regions(var0, "bobbys chunks of " + var1, var3, "minecraft:noise", "bobby-" + var1, null);
         }
      }
   }

   public static CAZWbsLOMG mPrrBeVMBN(CEwgbRNJzB.NwAIvSHepR var0, String var1) throws IOException {
      CEhAmDUDmg.NXIoTEAeBg var2 = CEhAmDUDmg.world(var0.gameDir(), var1);
      Path var3 = var2 != null ? CEhAmDUDmg.explored(var2.dir(), var0.dimension()) : null;
      if (var3 == null) {
         Path var4 = CEhAmDUDmg.mDHBXwVhRb(var0.gameDir()).get(var1);
         var3 = var4 == null ? null : var4.resolve(var0.dimension().m_135782_().m_135827_()).resolve(var0.dimension().m_135782_().m_135815_());
      }

      if (var3 == null || !CEhAmDUDmg.mkrmqOHKaR(var3)) {
         throw new IOException("no explored chunks of " + var0.dimension().m_135782_() + " saved for " + var1);
      } else if (Files.isSameFile(var3, var0.explored())) {
         throw new IOException("this world's explored chunks are already there");
      } else {
         return explored(var0, "explored chunks of " + var1, var3, var1);
      }
   }

   public static CAZWbsLOMG path(CEwgbRNJzB.NwAIvSHepR var0, Path var1) throws IOException {
      if (!Files.exists(var1)) {
         throw new IOException("there is nothing at " + var1);
      }

      boolean var2 = Files.isRegularFile(var1) && var1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".zip");
      Path var3 = var0.temp("unzipped-" + Long.toHexString(System.nanoTime()));
      String var4 = var1.getFileName().toString();
      CAZWbsLOMG.NElhqdaDmD[] var5 = new CAZWbsLOMG.NElhqdaDmD[]{null};
      CAZWbsLOMG.NElhqdaDmD var6 = new CAZWbsLOMG.NElhqdaDmD(var4, var0.store(), var0.minY(), var0.maxY(), null, () -> {
         Path var6x = var1;
         if (var2) {
            long var7 = Files.size(var1);
            long[] var9 = new long[]{0L};
            var5[0].total = Math.max(1L, var7 * 2L);
            CEhAmDUDmg.mBUydKkaUe(var1, var3, var2xx -> var5[0].done = var9[0] += var2xx);
            var6x = var3;
         }

         return mNNueynPup(var0, var6x, var4);
      }, var2 ? () -> CEhAmDUDmg.mVXKXbTcKv(var3) : null);
      var5[0] = var6;
      return var6;
   }

   private static List<CAZWbsLOMG> mNNueynPup(CEwgbRNJzB.NwAIvSHepR var0, Path var1, String var2) throws IOException {
      CEhAmDUDmg.NtsqXqiIDl var3 = CEhAmDUDmg.mVuXfoFmSR(var1, var0.dimension());
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (Path var10 : var3.dhDatabases()) {
         var7.add(makciOhlVJ(var0, "dh lods in " + var10.getParent().getFileName(), var10, "path-" + var2 + "-" + var10.getParent().getFileName()));
      }

      for (CEhAmDUDmg.NXIoTEAeBg var24 : var3.worlds()) {
         Path var11 = CFoYtUrgnf.inWorld(var24.dir(), var0.dimension());
         if (var11 != null) {
            var7.add(makciOhlVJ(var0, "dh lods of " + var24.folder(), var11, "path-" + var24.folder()));
         }

         List var12 = CEhAmDUDmg.mfjuqYJjWW(var24.dir(), var0.dimension());
         if (!var12.isEmpty()) {
            var4.add(regions(var0, "chunks of " + var24.folder(), var12, CEhAmDUDmg.generator(var24.dir(), var0.dimension()), "path-" + var24.folder(), null));
         }

         Path var13 = CEhAmDUDmg.explored(var24.dir(), var0.dimension());
         if (var13 != null && !Files.isSameFile(var13, var0.explored())) {
            var5.add(explored(var0, "explored chunks of " + var24.folder(), var13, "path-" + var24.folder()));
         }

         Path var14 = CEhAmDUDmg.voxyBase(var24.dir());
         if (var14 != null) {
            Long var15 = CEhAmDUDmg.seed(var24.dir());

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

   public static Component list(CEwgbRNJzB.NwAIvSHepR var0) {
      MutableComponent var1 = Component.m_237113_("SGVulkanite: What can be imported into " + var0.dimension().m_135782_() + " here:");
      int var2 = 0;
      ResourceKey var3 = var0.dimension();
      Path var4 = CdkyCbbCth.base(var0.minecraft());
      if (var4 != null && CEhAmDUDmg.mmBqyNIOZm(var4)) {
         var2 += muZbPgqbjW(var1, "Voxy LODs of this " + (var0.world() != null ? "world" : "server"), "/sgvulkanite import voxy");
      }

      if (dhHere(var0) != null) {
         var2 += muZbPgqbjW(var1, "Distant Horizons LODs of this " + (var0.world() != null ? "world" : "server"), "/sgvulkanite import dh");
      }

      if (var0.world() != null && !CEhAmDUDmg.mfjuqYJjWW(var0.world(), var3).isEmpty()) {
         var2 += muZbPgqbjW(var1, "this worlds own chunks", "/sgvulkanite import world " + mVvQwzJuFH(var0.world().getFileName().toString()));
      }

      for (CEhAmDUDmg.NXIoTEAeBg var6 : CEhAmDUDmg.miBUbqNFCE(var0.gameDir())) {
         boolean var7 = var0.world() != null && var6.dir().toAbsolutePath().normalize().equals(var0.world().toAbsolutePath().normalize());
         if (!var7) {
            String var8 = mVvQwzJuFH(var6.folder());
            if (!CEhAmDUDmg.mfjuqYJjWW(var6.dir(), var3).isEmpty()) {
               var2 += muZbPgqbjW(var1, "chunks of the world " + var6.folder(), "/sgvulkanite import world " + var8);
            }

            Path var9 = CEhAmDUDmg.voxyBase(var6.dir());
            if (var9 != null && CEhAmDUDmg.mmBqyNIOZm(var9)) {
               var2 += muZbPgqbjW(var1, "Voxy LODs of the world " + var6.folder(), "/sgvulkanite import voxy " + var8);
            }

            if (CEhAmDUDmg.explored(var6.dir(), var3) != null) {
               var2 += muZbPgqbjW(var1, "SGVulkanite LODs of the world " + var6.folder(), "/sgvulkanite import sgvulkanite " + var8);
            }

            if (CFoYtUrgnf.inWorld(var6.dir(), var3) != null) {
               var2 += muZbPgqbjW(var1, "Distant Horizons LODs of the world " + var6.folder(), "/sgvulkanite import dh " + var8);
            }
         }
      }

      Path var10 = dhHere(var0);

      for (Entry var15 : CFoYtUrgnf.servers(var0.gameDir()).entrySet()) {
         Path var19 = CFoYtUrgnf.inServer((Path)var15.getValue(), var3);
         if (var19 != null && !var19.equals(var10)) {
            var2 += muZbPgqbjW(var1, "Distant Horizons LODs of " + (String)var15.getKey(), "/sgvulkanite import dh " + mVvQwzJuFH((String)var15.getKey()));
         }
      }

      for (Entry var16 : CEhAmDUDmg.mljINXgGAy(var0.gameDir()).entrySet()) {
         if ((var4 == null || !((Path)var16.getValue()).toAbsolutePath().normalize().equals(var4.toAbsolutePath().normalize()))
            && CEhAmDUDmg.mmBqyNIOZm((Path)var16.getValue())) {
            var2 += muZbPgqbjW(var1, "Voxy LODs of " + (String)var16.getKey(), "/sgvulkanite import voxy " + mVvQwzJuFH((String)var16.getKey()));
         }
      }

      for (Entry var17 : CEhAmDUDmg.mDHBXwVhRb(var0.gameDir()).entrySet()) {
         Path var20 = ((Path)var17.getValue()).resolve(var3.m_135782_().m_135827_()).resolve(var3.m_135782_().m_135815_());
         if (CEhAmDUDmg.mkrmqOHKaR(var20) && !var20.toAbsolutePath().normalize().equals(var0.explored().toAbsolutePath().normalize())) {
            var2 += muZbPgqbjW(var1, "SGVulkanite LODs of " + (String)var17.getKey(), "/sgvulkanite import sgvulkanite " + mVvQwzJuFH((String)var17.getKey()));
         }
      }

      for (Entry var18 : CEhAmDUDmg.mGnstPuuOc(var0.gameDir()).entrySet()) {
         if (!CEhAmDUDmg.mxlaPEdluX((Path)var18.getValue(), var3).isEmpty()) {
            var2 += muZbPgqbjW(var1, "Bobby chunks of " + (String)var18.getKey(), "/sgvulkanite import bobby " + mVvQwzJuFH((String)var18.getKey()));
         }
      }

      if (var2 == 0) {
         var1.m_130946_("\n  Nothing found. To import any folder or zip: /sgvulkanite import path <path>");
      } else {
         var1.m_130946_("\n  or any folder or zip: /sgvulkanite import path <path>");
      }

      return var1;
   }

   private static int muZbPgqbjW(MutableComponent var0, String var1, String var2) {
      var0.m_130946_("\n  ").m_7220_(mPtfEtNFDj("[Import]", var2)).m_130946_(" " + var1);
      return 1;
   }

   public static MutableComponent mPtfEtNFDj(String var0, String var1) {
      return Component.m_237113_(var0)
         .m_130938_(
            var1x -> var1x.m_131140_(ChatFormatting.GREEN)
               .m_131142_(new ClickEvent(Action.RUN_COMMAND, var1))
               .m_131144_(new HoverEvent(net.minecraft.network.chat.HoverEvent.Action.f_130831_, Component.m_237113_(var1)))
         );
   }

   public static String mVvQwzJuFH(String var0) {
      return StringArgumentType.escapeIfRequired(var0);
   }

   public static List<String> mcFFomPufr(Minecraft var0) {
      return CEhAmDUDmg.miBUbqNFCE(var0.f_91069_.toPath()).stream().map(CEhAmDUDmg.NXIoTEAeBg::folder).toList();
   }

   public static List<String> mqPhWcSEgB(Minecraft var0) {
      Path var1 = var0.f_91069_.toPath();
      ArrayList var2 = new ArrayList<>(List.of("here"));

      for (CEhAmDUDmg.NXIoTEAeBg var4 : CEhAmDUDmg.miBUbqNFCE(var1)) {
         if (CEhAmDUDmg.voxyBase(var4.dir()) != null) {
            var2.add(var4.folder());
         }
      }

      var2.addAll(CEhAmDUDmg.mljINXgGAy(var1).keySet());
      return var2;
   }

   public static List<String> mLFWVBgbOz(Minecraft var0, String var1) {
      Path var2 = var0.f_91069_.toPath();
      Path var3;
      if (var1.equalsIgnoreCase("here")) {
         var3 = CdkyCbbCth.base(var0);
      } else {
         CEhAmDUDmg.NXIoTEAeBg var4 = CEhAmDUDmg.world(var2, var1);
         var3 = var4 != null ? CEhAmDUDmg.voxyBase(var4.dir()) : CEhAmDUDmg.mljINXgGAy(var2).get(var1);
      }

      return var3 == null ? List.of() : CEhAmDUDmg.mQvUvbFsyJ(var3);
   }

   public static List<String> mScYfwJvcB(Minecraft var0) {
      Path var1 = var0.f_91069_.toPath();
      ArrayList var2 = new ArrayList<>(List.of("here"));

      for (CEhAmDUDmg.NXIoTEAeBg var4 : CEhAmDUDmg.miBUbqNFCE(var1)) {
         for (ResourceKey var6 : List.of(Level.f_46428_, Level.f_46429_, Level.f_46430_)) {
            if (CFoYtUrgnf.inWorld(var4.dir(), var6) != null) {
               var2.add(var4.folder());
               break;
            }
         }
      }

      var2.addAll(CFoYtUrgnf.servers(var1).keySet());
      return var2;
   }

   public static List<String> mdSrsdZVoj(Minecraft var0) {
      return List.copyOf(CEhAmDUDmg.mGnstPuuOc(var0.f_91069_.toPath()).keySet());
   }

   public static List<String> mpkdnaWfcO(Minecraft var0) {
      Path var1 = var0.f_91069_.toPath();
      ArrayList var2 = new ArrayList();

      for (CEhAmDUDmg.NXIoTEAeBg var4 : CEhAmDUDmg.miBUbqNFCE(var1)) {
         for (String var8 : new String[]{"sgvulkanite", "seedlod"}) {
            if (Files.isDirectory(var4.dir().resolve(var8))) {
               var2.add(var4.folder());
               break;
            }
         }
      }

      var2.addAll(CEhAmDUDmg.mDHBXwVhRb(var1).keySet());
      return var2;
   }

   public record NwAIvSHepR(Minecraft minecraft, ClientLevel level, CmNqIqOPFR store, Path explored, @Nullable Path world) {
      Path gameDir() {
         return this.minecraft.f_91069_.toPath();
      }

      ResourceKey<Level> dimension() {
         return this.level.m_46472_();
      }

      int minY() {
         return this.level.m_141937_();
      }

      int maxY() {
         return this.level.m_141937_() + this.level.m_141928_();
      }

      Set<ResourceKey<Level>> dimensions() {
         LinkedHashSet var1 = new LinkedHashSet<>(List.of(Level.f_46428_, Level.f_46429_, Level.f_46430_));
         if (this.minecraft.m_91403_() != null) {
            var1.addAll(this.minecraft.m_91403_().m_105151_());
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
