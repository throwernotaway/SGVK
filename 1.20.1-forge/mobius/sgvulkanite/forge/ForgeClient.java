package mobius.sgvulkanite.forge;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.config.ConfigScreens;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.platform.ClientEvents;
import mobius.sgvulkanite.platform.CommandOut;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;

public final class ForgeClient {
   private ForgeClient() {
   }

   static void init(IEventBus var0) {
      if (!Loader.IT.isModLoaded("sodium")) {
         throw new IllegalStateException("SGVulkanite requires Embeddium on the client.");
      }

      IEventBus var1 = MinecraftForge.EVENT_BUS;
      var1.addListener(var0x -> {
         if (var0x.phase == Phase.END) {
            Events.fire(ClientEvents.TICK_END, Minecraft.m_91087_());
         }
      });
      var1.addListener(var0x -> Events.fire(ClientEvents.STOPPING, Minecraft.m_91087_()));
      var1.addListener(var0x -> {
         Events.fire(ClientEvents.JOIN, Minecraft.m_91087_());
         Events.fire(ClientEvents.SERVER_READY, Minecraft.m_91087_());
      });
      var1.addListener(var0x -> Events.fire(ClientEvents.LEAVE, Minecraft.m_91087_()));
      var1.addListener(var0x -> {
         if (var0x.getLevel() instanceof ClientLevel var1x && var0x.getChunk() instanceof LevelChunk var2) {
            Events.fire(ClientEvents.CHUNK_LOAD, var1x, var2);
         }
      });
      var1.addListener(var0x -> {
         if (var0x.getLevel() instanceof ClientLevel var1x && var0x.getChunk() instanceof LevelChunk var2) {
            Events.fire(ClientEvents.CHUNK_UNLOAD, var1x, var2);
         }
      });
      var0.addListener(var0x -> var0x.registerAboveAll("stats", (var0xx, var1x, var2, var3, var4) -> Events.fire(ClientEvents.HUD, var1x, var2)));
      var1.addListener(var0x -> {
         LiteralCommandNode var1x = var0x.getDispatcher().register(CommandOut.convert(SGVulkanite.command().build(), ForgeClient.Out::new));
         var0x.getDispatcher().register((LiteralArgumentBuilder)Commands.m_82127_("sgvk").redirect(var1x));
      });
      ModLoadingContext.get().registerExtensionPoint(ConfigScreenFactory.class, () -> new ConfigScreenFactory((var0x, var1x) -> ConfigScreens.create(var1x)));
      new SGVulkanite().onInitializeClient();
      ForgeDevTest.init();
   }

   static void received(CustomPacketPayload var0) {
      Net.receivedOnClient(var0, Minecraft.m_91087_());
   }

   private record Out(CommandSourceStack source) implements CommandOut {
      @Override
      public void sendFeedback(Component var1) {
         this.source.m_288197_(() -> var1, false);
      }

      @Override
      public void sendError(Component var1) {
         this.source.m_81352_(var1);
      }

      @Override
      public Minecraft getClient() {
         return Minecraft.m_91087_();
      }
   }
}
