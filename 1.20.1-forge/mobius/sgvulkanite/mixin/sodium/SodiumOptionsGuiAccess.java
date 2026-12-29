package mobius.sgvulkanite.mixin.sodium;

import java.util.List;
import me.jellysquid.mods.sodium.client.gui.SodiumOptionsGUI;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = SodiumOptionsGUI.class, remap = false)
public interface SodiumOptionsGuiAccess {
   @Accessor("pages")
   List<OptionPage> sgvulkanite$pages();

   @Accessor("currentPage")
   void sgvulkanite$setCurrentPage(OptionPage var1);
}
