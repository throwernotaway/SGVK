package mobius.sgvulkanite.p22eee3a4;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.jspecify.annotations.Nullable;

public final class CODlZIDFvD {
   private static final Map<SpriteContents, Object> fwSkbwDhTM = new WeakHashMap<>();

   private CODlZIDFvD() {
   }

   public static boolean moDUSLeghP(SpriteContents var0) {
      return var0.f_244575_ != null;
   }

   public static int mVSUosPTAC(NativeImage var0, int var1, int var2) {
      int var3 = var0.m_84985_(var1, var2);
      return var3 & -16711936 | (var3 & 0xFF) << 16 | var3 >> 16 & 0xFF;
   }

   public static void mNGNZodWOD(SpriteContents var0, Object var1) {
      synchronized (fwSkbwDhTM) {
         fwSkbwDhTM.put(var0, var1);
      }
   }

   public static @Nullable Object ticker(SpriteContents var0) {
      synchronized (fwSkbwDhTM) {
         return fwSkbwDhTM.get(var0);
      }
   }
}
