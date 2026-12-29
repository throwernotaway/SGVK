package mobius.sgvulkanite.forge;

import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod("sgvulkanite")
public final class ForgeMod {
   public ForgeMod() {
      IEventBus var1 = FMLJavaModLoadingContext.get().getModEventBus();
      ForgeNet var2 = new ForgeNet();
      Net.backend(var2);
      IEventBus var3 = MinecraftForge.EVENT_BUS;
      var3.addListener(var0 -> Events.fire(Events.SERVER_STARTED, var0.getServer()));
      var3.addListener(var0 -> Events.fire(Events.SERVER_STOPPING, var0.getServer()));
      var3.addListener(var0 -> {
         MinecraftServer var1x = ServerLifecycleHooks.getCurrentServer();
         if (var1x != null) {
            Events.fire(var0.phase == Phase.START ? Events.SERVER_TICK_START : Events.SERVER_TICK_END, var1x);
         }
      });
      var3.addListener(var0 -> {
         if (var0.getLevel() instanceof ServerLevel var1x && var0.getChunk() instanceof LevelChunk var2x) {
            Events.fire(Events.SERVER_CHUNK_UNLOAD, var1x, var2x);
         }
      });
      var3.addListener(var0 -> {
         if (var0.getEntity() instanceof ServerPlayer var1x) {
            Events.fire(Events.PLAYER_JOIN, var1x);
         }
      });
      var3.addListener(var0 -> {
         if (var0.getEntity() instanceof ServerPlayer var1x) {
            Events.fire(Events.PLAYER_LEAVE, var1x);
         }
      });
      new Multiplayer().onInitialize();
      if (FMLEnvironment.dist.isClient()) {
         ForgeClient.init(var1);
      }
   }
}
