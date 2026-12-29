package mobius.sgvulkanite.mixin;

import com.mojang.blaze3d.platform.Window;
import com.mojang.renderpearl.api.device.GpuBackend;
import java.nio.IntBuffer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p8d138c6b.CsuPnYbFJr;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Window.class)
abstract class MacResolutionWindowMixin {
   @ModifyArg(
      method = "createWindow(Lcom/mojang/renderpearl/api/device/GpuBackend;IILjava/lang/String;)J",
      at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/device/GpuBackend;createWindow(Ljava/lang/String;IIJ)J"),
      index = 3
   )
   private long sgvulkanite$flags(long var1) {
      return CsuPnYbFJr.windowFlags(var1);
   }

   @Inject(method = "createWindow(Lcom/mojang/renderpearl/api/device/GpuBackend;IILjava/lang/String;)J", at = @At("RETURN"))
   private void sgvulkanite$made(GpuBackend var1, int var2, int var3, String var4, CallbackInfoReturnable<Long> var5) {
      MemoryStack var6 = MemoryStack.stackPush();

      try {
         IntBuffer var7 = var6.mallocInt(1);
         IntBuffer var8 = var6.mallocInt(1);
         IntBuffer var9 = var6.mallocInt(1);
         IntBuffer var10 = var6.mallocInt(1);
         SDLVideo.SDL_GetWindowSize(var5.getReturnValueJ(), var7, var8);
         SDLVideo.SDL_GetWindowSizeInPixels(var5.getReturnValueJ(), var9, var10);
         SGVulkanite.LOGGER.info("SGVK D0230 {} {} {} {}", new Object[]{var9.get(0), var10.get(0), var7.get(0), var8.get(0)});
      } catch (Throwable var12) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var6 != null) {
         var6.close();
      }
   }
}
