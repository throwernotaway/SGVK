package mobius.sgvulkanite.platform;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LevelChunk;

public final class ClientEvents {
   public static final List<Consumer<Minecraft>> TICK_END = new CopyOnWriteArrayList<>();
   public static final List<Consumer<Minecraft>> STOPPING = new CopyOnWriteArrayList<>();
   public static final List<Consumer<Minecraft>> JOIN = new CopyOnWriteArrayList<>();
   public static final List<Consumer<Minecraft>> LEAVE = new CopyOnWriteArrayList<>();
   public static final List<Consumer<Minecraft>> SERVER_READY = new CopyOnWriteArrayList<>();
   public static final List<BiConsumer<ClientLevel, LevelChunk>> CHUNK_LOAD = new CopyOnWriteArrayList<>();
   public static final List<BiConsumer<ClientLevel, LevelChunk>> CHUNK_UNLOAD = new CopyOnWriteArrayList<>();
   public static final List<BiConsumer<GuiGraphics, Float>> HUD = new CopyOnWriteArrayList<>();

   private ClientEvents() {
   }
}
