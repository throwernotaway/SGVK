package mobius.sgvulkanite.mixin.sodium;

import java.util.List;
import me.jellysquid.mods.sodium.client.SodiumClientMod;
import me.jellysquid.mods.sodium.client.gui.SodiumOptionsGUI;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.util.Dim2i;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.config.SodiumPages;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SodiumOptionsGUI.class, remap = false)
abstract class SodiumOptionsGuiMixin extends Screen {
   @Shadow
   @Final
   private List<OptionPage> pages;
   @Unique
   private int sgvulkanite$tabX;
   @Unique
   private int sgvulkanite$tabY;

   private SodiumOptionsGuiMixin(Component var1) {
      super(var1);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void sgvulkanite$pages(CallbackInfo var1) {
      try {
         this.pages.addAll(SodiumPages.create());
      } catch (LinkageError | RuntimeException var3) {
         SGVulkanite.LOGGER.warn("SGVK D0230 {}", var3.toString());
      }
   }

   @Inject(method = "rebuildGUIPages", at = @At("HEAD"))
   private void sgvulkanite$tabsStart(CallbackInfo var1) {
      this.sgvulkanite$tabX = 6;
      this.sgvulkanite$tabY = 6;
   }

   @Redirect(method = "rebuildGUIPages", at = @At(value = "NEW", target = "me/jellysquid/mods/sodium/client/util/Dim2i"))
   private Dim2i sgvulkanite$tab(int var1, int var2, int var3, int var4) {
      int var5 = this.f_96543_ - (SodiumClientMod.options().notifications.hasClearedDonationButton ? 6 : 134);
      if (this.sgvulkanite$tabX > 6 && this.sgvulkanite$tabX + var3 > var5) {
         this.sgvulkanite$tabX = 6;
         this.sgvulkanite$tabY += var4 + 4;
      }

      Dim2i var6 = new Dim2i(this.sgvulkanite$tabX, this.sgvulkanite$tabY, var3, var4);
      this.sgvulkanite$tabX += var3 + 6;
      return var6;
   }

   @ModifyConstant(method = "rebuildGUIOptions", constant = @Constant(intValue = 28))
   private int sgvulkanite$optionsTop(int var1) {
      return var1 + this.sgvulkanite$tabY - 6;
   }
}
