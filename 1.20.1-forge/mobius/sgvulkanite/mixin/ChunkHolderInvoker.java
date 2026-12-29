package mobius.sgvulkanite.mixin;

import java.util.concurrent.CompletableFuture;
import net.minecraft.server.level.ChunkHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChunkHolder.class)
public interface ChunkHolderInvoker {
   @Invoker("addSaveDependency")
   void sgvulkanite$holdFor(String var1, CompletableFuture<?> var2);
}
