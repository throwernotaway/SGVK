package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.platform.Window;
import mobius.sgvulkanite.p5e399bb6.CtSpxoIZDu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Window.class)
abstract class MacResolutionWindowMixin {
   @Inject(
      method = "<init>",
      at = @At(value = "INVOKE", target = "Lorg/lwjgl/glfw/GLFW;glfwCreateWindow(IILjava/lang/CharSequence;JJ)J", remap = false),
      require = 0
   )
   private void sgvulkanite$hint(CallbackInfo var1) {
      CtSpxoIZDu.hint();
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void sgvulkanite$made(CallbackInfo var1) {
      Window var2 = (Window)this;
      CtSpxoIZDu.log(var2.m_85441_(), var2.m_85442_(), var2.m_85443_(), var2.m_85444_());
   }
}
