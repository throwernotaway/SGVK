package mobius.sgvulkanite.mixin;

import mobius.sgvulkanite.p22eee3a4.CODlZIDFvD;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.renderer.texture.SpriteContents$Ticker")
public abstract class SpriteTickerMixin {
   @Inject(method = "<init>", at = @At("RETURN"))
   private void sgvulkanite$keep(SpriteContents var1, @Coerce Object var2, @Coerce Object var3, CallbackInfo var4) {
      CODlZIDFvD.mNGNZodWOD(var1, this);
   }
}
