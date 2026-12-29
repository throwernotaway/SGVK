package mobius.sgvulkanite.fabric;

import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.Unload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStarted;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopping;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.StartTick;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;

public final class FabricMain implements ModInitializer {
   public void onInitialize() {
      Net.backend(new FabricNet());
      ServerLifecycleEvents.SERVER_STARTED.register((ServerStarted)var0 -> Events.fire(Events.SERVER_STARTED, var0));
      ServerLifecycleEvents.SERVER_STOPPING.register((ServerStopping)var0 -> Events.fire(Events.SERVER_STOPPING, var0));
      ServerTickEvents.START_SERVER_TICK.register((StartTick)var0 -> Events.fire(Events.SERVER_TICK_START, var0));
      ServerTickEvents.END_SERVER_TICK.register((EndTick)var0 -> Events.fire(Events.SERVER_TICK_END, var0));
      ServerChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> Events.fire(Events.SERVER_CHUNK_UNLOAD, var0, var1));
      ServerPlayConnectionEvents.JOIN.register((Join)(var0, var1, var2) -> Events.fire(Events.PLAYER_JOIN, var0.player));
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> Events.fire(Events.PLAYER_LEAVE, var0.player));
      new Multiplayer().onInitialize();
   }
}
