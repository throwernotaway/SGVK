package mobius.sgvulkanite.forge;

import java.util.Arrays;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pe5bbb577.CReNmVTXmt;
import mobius.sgvulkanite.platform.ClientEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.tutorial.TutorialSteps;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.presets.WorldPresets;

final class ForgeDevTest {
   private static final int SECONDS = Integer.getInteger("sgvulkanite.neotest", 0);
   private static final String SERVER = System.getProperty("sgvulkanite.neoserver");
   private static int stage;
   private static long joinedAt;
   private static int shots;

   private ForgeDevTest() {
   }

   static void init() {
      if (SECONDS > 0) {
         ClientEvents.TICK_END.add(ForgeDevTest::tick);
      }
   }

   private static void tick(Minecraft var0) {
      if (stage == 0 && var0.f_91080_ != null && !(var0.f_91080_ instanceof TitleScreen)) {
         var0.f_91066_.f_263744_ = false;
         var0.f_91066_.m_92169_();
         var0.m_91152_(new TitleScreen());
      } else if (stage == 0 && var0.f_91080_ instanceof TitleScreen && SERVER != null) {
         stage = 1;
         var0.f_91066_.f_92126_ = false;
         var0.f_91066_.m_246669_(SoundSource.MASTER).m_231514_(0.0);
         SGVulkanite.config().showStats = true;
         SGVulkanite.LOGGER.info("neotest: joining {}", SERVER);
         ConnectScreen.m_278792_(var0.f_91080_, var0, ServerAddress.m_171864_(SERVER), new ServerData("neotest", SERVER, false), false);
      } else if (stage == 0 && var0.f_91080_ instanceof TitleScreen) {
         stage = 1;
         var0.f_91066_.f_92126_ = false;
         var0.f_91066_.m_246669_(SoundSource.MASTER).m_231514_(0.0);
         SGVulkanite.config().showStats = true;
         long var7 = Long.getLong("sgvulkanite.neoseed", 1234L);
         String var9 = "neotest-" + System.currentTimeMillis();
         SGVulkanite.LOGGER.info("neotest: making world {} (seed {})", var9, var7);
         LevelSettings var12 = new LevelSettings(var9, GameType.CREATIVE, false, Difficulty.PEACEFUL, true, new GameRules(), WorldDataConfiguration.f_244649_);
         var0.m_231466_()
            .m_233157_(
               var9,
               var12,
               new WorldOptions(var7, true, false),
               var0x -> ((WorldPreset)var0x.m_175515_(Registries.f_256729_).m_246971_(WorldPresets.f_226437_).m_203334_()).m_247748_()
            );
      } else if (stage == 1 && var0.f_91074_ != null && var0.f_91073_ != null) {
         stage = 2;
         joinedAt = System.nanoTime();
      } else if (stage == 2 && System.nanoTime() - joinedAt > 2000000000L) {
         stage = 3;
         joinedAt = System.nanoTime();
         var0.f_91066_.f_92030_ = TutorialSteps.NONE;
         var0.m_91301_().m_120588_(TutorialSteps.NONE);
         String[] var6 = System.getProperty("sgvulkanite.spot", "0,160,0,30,35").split(",");
         if (SERVER == null) {
            var0.f_91074_.f_108617_.m_246623_("gamemode spectator");
            var0.f_91074_.f_108617_.m_246623_("time set noon");
            var0.f_91074_.f_108617_.m_246623_("gamerule doDaylightCycle false");
            var0.f_91074_.f_108617_.m_246623_("tp @s " + var6[0] + " " + var6[1] + " " + var6[2] + " " + var6[3] + " " + var6[4]);
         }

         SGVulkanite.LOGGER.info("neotest: joined, at {}", String.join(" ", var6));
         var0.f_91074_.f_108617_.m_246623_("sgvk status");

         for (String var14 : System.getProperty("sgvulkanite.neocmd", "").split(";")) {
            if (!var14.isBlank()) {
               var0.f_91074_.f_108617_.m_246623_(var14.trim().replace('_', ' '));
            }
         }
      } else if (stage == 3) {
         double var1 = (System.nanoTime() - joinedAt) / 1.0E9;
         if (var1 >= SECONDS * (shots + 1) / 3.0) {
            shots++;
            CReNmVTXmt var3 = SGVulkanite.session();
            if (var3 != null) {
               for (String var5 : var3.statusLines(var0.m_260875_())) {
                  SGVulkanite.LOGGER.info("neotest {} s: {}", (int)var1, var5);
               }
            } else {
               SGVulkanite.LOGGER.info("neotest {} s: no lod session", (int)var1);
            }

            var0.f_91074_.f_108617_.m_246623_("sgvk status");
            if (var3 != null) {
               SGVulkanite.LOGGER.info("neotest {} s: hole audit {}", (int)var1, Arrays.toString(var3.holeAudit("neotest " + shots)));

               for (String var13 : var3.maskMap(14)) {
                  SGVulkanite.LOGGER.info("neotest mask |{}|", var13);
               }
            }

            Screenshot.m_92295_(var0.f_91069_, "neotest-" + shots + ".png", var0.m_91385_(), var0x -> SGVulkanite.LOGGER.info("neotest: {}", var0x.getString()));
            if (shots == 3) {
               stage = 4;
               SGVulkanite.LOGGER.info("neotest: done");
               var0.m_91395_();
            }
         }
      }
   }
}
