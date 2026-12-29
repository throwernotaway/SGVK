package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL32;
import org.lwjgl.system.MemoryStack;

public final class CPvxafAVlw {
   static final List<WeakReference<CnVKmnXYTe>> fxTGTPinqQ = new ArrayList<>();
   private static @Nullable CuGDolpDOx device;
   private static final CMJfmMpetc fxyDltYNHs = new CMJfmMpetc();
   private static final ArrayDeque<Object[]> fJEpoEGKxc = new ArrayDeque<>();
   private static final int fGDhffAhtE = 4;
   private static final CmVZzDmnyo[] FOG = new CmVZzDmnyo[4];
   private static final CmVZzDmnyo[] focKutQfGL = new CmVZzDmnyo[4];
   private static int fLIMoZVlIo;
   private static int fzYRkDYPGF;
   private static @Nullable CgZkprwoND shaderFog;
   static int fmtyTwnmtQ;

   private CPvxafAVlw() {
   }

   public static CuGDolpDOx mMAxWgrHKK() {
      if (device == null) {
         RenderSystem.assertOnRenderThread();
         device = VulkanMod.ON ? VulkanMod.device() : new CfaUIGMxfu();
      }

      return device;
   }

   public static @Nullable CuGDolpDOx tryGetDevice() {
      return RenderSystem.isOnRenderThread() ? mMAxWgrHKK() : device;
   }

   public static CMJfmMpetc mVGYCwsAut() {
      return fxyDltYNHs;
   }

   public static boolean mufGpKBiIw() {
      return RenderSystem.isOnRenderThread();
   }

   public static void mMzjYIHQUY(Runnable var0) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall(() -> mMzjYIHQUY(var0));
      } else if (VulkanMod.ON) {
         VulkanMod.later(var0);
      } else {
         fJEpoEGKxc.add(new Object[]{GL32.glFenceSync(37143, 0), var0});
      }
   }

   public static void mGXWBwnKVF() {
      if (VulkanMod.ON) {
         VulkanMod.endFrame();
      } else {
         while (!fJEpoEGKxc.isEmpty()) {
            Object[] var0 = fJEpoEGKxc.peek();
            long var1 = (Long)var0[0];
            int var3 = GL32.glClientWaitSync(var1, 0, 0L);
            if (var3 != 37146 && var3 != 37148) {
               return;
            }

            fJEpoEGKxc.poll();
            GL32.glDeleteSync(var1);
            ((Runnable)var0[1]).run();
         }
      }
   }

   public static void msYmHrLmDy() {
      for (WeakReference var1 : fxTGTPinqQ) {
         CnVKmnXYTe var2 = (CnVKmnXYTe)var1.get();
         if (var2 != null) {
            var2.mYVxSMHDUH();
         }
      }

      fxTGTPinqQ.removeIf(var0 -> var0.get() == null);
      VulkanMod.reloadShaders();
   }

   public static void mdJYzqOCpN() {
      fmtyTwnmtQ++;
   }

   public static void miMGjenUgD(CgZkprwoND var0) {
      shaderFog = var0;
   }

   public static @Nullable CgZkprwoND getShaderFog() {
      return shaderFog;
   }

   public static CgZkprwoND fog(Vector4f var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = fLIMoZVlIo++ % 4;
      if (FOG[var7] == null) {
         FOG[var7] = mMAxWgrHKK().createBuffer(() -> "SGVulkanite fog", 136, 48L);
      }

      MemoryStack var8 = MemoryStack.stackPush();

      try {
         ByteBuffer var9 = CrllykCymp.mFpbUhcPMi(var8, 48)
            .mtMgYZIhBa(var0)
            .mTnNDakqQe(var1)
            .mTnNDakqQe(var2)
            .mTnNDakqQe(var3)
            .mTnNDakqQe(var4)
            .mTnNDakqQe(var5)
            .mTnNDakqQe(var6)
            .get();
         mMAxWgrHKK().createCommandEncoder().writeToBuffer(FOG[var7].slice(), var9);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }

      return FOG[var7].slice();
   }

   public static void mqLjKLcZDI(CKcoPstMrd var0) {
      int var1 = fzYRkDYPGF++ % 4;
      if (focKutQfGL[var1] == null) {
         focKutQfGL[var1] = mMAxWgrHKK().createBuffer(() -> "SGVulkanite projection", 136, 64L);
      }

      MemoryStack var2 = MemoryStack.stackPush();

      try {
         ByteBuffer var3 = CrllykCymp.mFpbUhcPMi(var2, 64).mYDWrBLCfY(new Matrix4f(RenderSystem.getProjectionMatrix())).get();
         mMAxWgrHKK().createCommandEncoder().writeToBuffer(focKutQfGL[var1].slice(), var3);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      var0.setUniform("Projection", focKutQfGL[var1]);
      if (shaderFog != null) {
         var0.setUniform("Fog", shaderFog);
      }
   }
}
