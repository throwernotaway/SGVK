package mobius.sgvulkanite.net;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p3812cd76.CCkakLNotC;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import mobius.sgvulkanite.platform.ClientEvents;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;

public final class MultiplayerClient {
   private static final boolean NO_HELLO = Boolean.getBoolean("sgvulkanite.nohello");
   private static volatile Multiplayer.@Nullable Hello server;
   private static volatile @Nullable String terrain;
   private static final Set<String> TOLD_NOT_DRAWN = ConcurrentHashMap.newKeySet();
   private static final Set<String> TOLD_STREAMS = ConcurrentHashMap.newKeySet();

   private MultiplayerClient() {
   }

   public static Multiplayer.@Nullable Hello server() {
      return server;
   }

   public static @Nullable String terrain() {
      return terrain;
   }

   public static void init() {
      if (NO_HELLO) {
         ClientEvents.JOIN.add(var0 -> SeedCheck.newServer());
      } else {
         Net.onClient(LodStream.TileData.TYPE, (var0, var1) -> CCkakLNotC.receive(var0));
         Net.onClient(LodStream.Laid.TYPE, (var0, var1) -> CCkakLNotC.laidOut(var0));
         Net.onClient(LodStream.NotDrawn.TYPE, (var0, var1) -> {
            CCkakLNotC.notDrawn(var0);
            tellNotDrawn(var1, var0.dimension(), var0.reason());
         });
         Net.onClient(WorldgenShare.Offer.TYPE, (var0, var1) -> SharedWorldgen.offered(var1, var0));
         Net.onClient(WorldgenShare.Seed.TYPE, (var0, var1) -> SharedWorldgen.seedCame(var1, var0));
         Net.onClient(LodStream.BuildsList.TYPE, (var0, var1) -> RemoteBuilds.listed(var0));
         Net.onClient(LodStream.BuildChunk.TYPE, (var0, var1) -> RemoteBuilds.received(var0));
         Net.onClient(LodStream.RealList.TYPE, (var0, var1) -> RemoteBuilds.realListed(var0));
         Net.onClient(CfGfVpCgaH.NuGaRnCzVe.TYPE, (var0, var1) -> CfGfVpCgaH.mZSiifOiLt(var0));
         Net.onClient(Multiplayer.Terrain.TYPE, (var0, var1) -> terrain = var0.stamp());
         Net.onClient(
            Multiplayer.Hello.TYPE,
            (var0, var1) -> {
               server = var0;
               Multiplayer.LOGGER.info("SGVK D0256 {} {}", var0.version(), var0.protocol());
               if (SGVulkanite.session() != null) {
                  SGVulkanite.rebuild();
               }

               if (var0.protocol() != 6 && var1.f_91074_ != null) {
                  var1.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           "SGVulkanite: This server has SGVulkanite "
                              + var0.version()
                              + ", you have "
                              + Multiplayer.version()
                              + ". Use the same version as the server."
                        ),
                        false
                     );
               }
            }
         );
         ClientEvents.JOIN.add(var0 -> {
            server = null;
            terrain = null;
            CfGfVpCgaH.mFNOgjowjs();
            SharedWorldgen.reset();
            SeedCheck.newServer();
         });
         ClientEvents.SERVER_READY.add(var0 -> {
            if (!var0.m_91091_()) {
               if (Net.canSendToServer(Multiplayer.Hello.TYPE)) {
                  Net.sendToServer(new Multiplayer.Hello(6, Multiplayer.version()));
               } else {
                  tellOnce(var0);
               }
            }
         });
         ClientEvents.LEAVE.add(var0 -> {
            server = null;
            terrain = null;
            CfGfVpCgaH.mFNOgjowjs();
            SharedWorldgen.reset();
            HiddenWorld.stop();
         });
      }
   }

   public static void tellNotDrawn(Minecraft var0, String var1, @Nullable String var2) {
      ServerData var3 = var0.m_91089_();
      if (TOLD_NOT_DRAWN.add((var3 == null ? "" : var3.f_105363_) + "|" + var1)) {
         Multiplayer.LOGGER.info("SGVK D0253 {} {}", var1, var2);
         var0.execute(
            () -> {
               if (var0.f_91074_ != null) {
                  var0.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           "SGVulkanite: "
                              + var1
                              + " is not drawn here"
                              + (var2 != null && !var2.isBlank() ? ". " + var2 : "")
                              + ". Only visited terrain is shown."
                        ),
                        false
                     );
               }
            }
         );
      }
   }

   public static void tellStreams(Minecraft var0) {
      SharedWorldgen.Status var1 = SharedWorldgen.status();
      String var2 = SharedWorldgen.detail();
      Multiplayer.LOGGER.info("SGVK D0254 {} {}", var1.name().toLowerCase(Locale.ROOT), var2.isEmpty() ? "" : ": " + var2);

      String var3 = switch (var1) {
         case DECLINED -> "you chose Not now for its world generation";
         case NONE -> var2.isEmpty() ? null : var2;
         default -> null;
      };
      ServerData var4 = var0.m_91089_();
      if (var3 != null && TOLD_STREAMS.add(var4 == null ? "" : var4.f_105363_)) {
         var0.execute(
            () -> {
               if (var0.f_91074_ != null) {
                  var0.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           "SGVulkanite: The server builds and sends the LODs here, your game does not make them: "
                              + var3
                              + ". /sgvulkanite worldgen shows the state."
                        ),
                        false
                     );
               }
            }
         );
      }
   }

   public static @Nullable Path serverFolder(Minecraft var0) {
      ServerData var1 = var0.m_91089_();
      return var1 == null ? null : serverFolder(var1.f_105363_);
   }

   public static Path serverFolder(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
      return Migration.folder(Minecraft.m_91087_().f_91069_.toPath()).resolve("servers").resolve(var1);
   }

   private static void tellOnce(Minecraft var0) {
      Path var1 = serverFolder(var0);
      Path var2 = var1 == null ? null : var1.resolve("told-no-sgvulkanite");
      if (var2 == null || !Files.exists(var2)) {
         var0.execute(
            () -> {
               if (var0.f_91074_ != null) {
                  var0.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           "SGVulkanite: This server does not have SGVulkanite. Only visited terrain is shown: chunks you load here are kept and shown again on your next visit. If you know the server's seed, /sgvulkanite serverseed <seed> generates LODs from it like in singleplayer. The server's worldgen mods go in your mods folder, with the same versions and configs as on the server. Data packs of the server go in the SGVK-server-mods-and-datapacks folder. For a world type other than the default, add it after the seed. The LODs match the server when your worldgen mods and configs match. They are compared with the chunks the server sends and you are told if they differ."
                        ),
                        false
                     );
               }
            }
         );
         if (var2 != null) {
            try {
               Files.createDirectories(var1);
               Files.writeString(var2, "");
            } catch (IOException var4) {
               Multiplayer.LOGGER.warn("SGVK D0255 {}", var2, var4);
            }
         }
      }
   }
}
