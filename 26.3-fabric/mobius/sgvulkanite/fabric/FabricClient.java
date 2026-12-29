package mobius.sgvulkanite.fabric;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.platform.ClientEvents;
import mobius.sgvulkanite.platform.CommandOut;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public final class FabricClient implements ClientModInitializer {
   public void onInitializeClient() {
      if (!Loader.IT.isModLoaded("sodium")) {
         throw new IllegalStateException("SeedGen Vulkanite requires Sodium on the client. Install Sodium.");
      }

      for (Net.Channel var2 : Net.channels()) {
         if (var2.toClient) {
            receive(var2);
         }
      }

      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> Events.fire(ClientEvents.TICK_END, var0));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> Events.fire(ClientEvents.STOPPING, var0));
      ClientPlayConnectionEvents.JOIN.register((Join)(var0, var1, var2x) -> Events.fire(ClientEvents.JOIN, var2x));
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> Events.fire(ClientEvents.LEAVE, var1));
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> Events.fire(ClientEvents.CHUNK_LOAD, var0, var1));
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> Events.fire(ClientEvents.CHUNK_UNLOAD, var0, var1));
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("sgvulkanite", "stats"), (var0, var1) -> Events.fire(ClientEvents.HUD, var0, var1));
      ClientCommandRegistrationCallback.EVENT.register((ClientCommandRegistrationCallback)(var0, var1) -> {
         LiteralCommandNode var2x = var0.register(CommandOut.convert(SGVulkanite.command().build(), FabricClient.Out::new));
         var0.register((LiteralArgumentBuilder)ClientCommands.literal("sgvk").redirect(var2x));
      });
      new SGVulkanite().onInitializeClient();
   }

   private static <T extends CustomPacketPayload> void receive(Net.Channel<T> var0) {
      ClientPlayNetworking.registerGlobalReceiver(var0.type, (var0x, var1) -> Net.receivedOnClient(var0x, var1.client()));
   }

   private record Out(FabricClientCommandSource source) implements CommandOut {
      @Override
      public void sendFeedback(Component var1) {
         this.source.sendFeedback(var1);
      }

      @Override
      public void sendError(Component var1) {
         this.source.sendError(var1);
      }

      @Override
      public Minecraft getClient() {
         return this.source.getClient();
      }
   }
}
