package mobius.sgvulkanite.p22eee3a4;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.mixin.SpriteAnimationStateAccessor;
import mobius.sgvulkanite.mixin.SpriteContentsAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.resources.ResourceLocation;

final class CgMIUGuXHQ {
   private static final Map<SpriteContents, Optional<CgMIUGuXHQ.NnJFVkcJKC>> fNDJEHLtPb = new IdentityHashMap<>();

   private CgMIUGuXHQ() {
   }

   static boolean mbjhtXyqql(TextureAtlasSprite var0) {
      return var0 != null && CODlZIDFvD.moDUSLeghP(var0.m_245424_());
   }

   static synchronized CgMIUGuXHQ.NnJFVkcJKC mEbxpyDwBS(SpriteContents var0) {
      return fNDJEHLtPb.computeIfAbsent(var0, CgMIUGuXHQ::read).orElse(null);
   }

   private static Optional<CgMIUGuXHQ.NnJFVkcJKC> read(SpriteContents var0) {
      try {
         ResourceLocation var1 = var0.m_246162_();
         ResourceLocation var2 = new ResourceLocation(var1.m_135827_(), "textures/" + var1.m_135815_() + ".png");
         Optional var3 = Minecraft.m_91087_().m_91098_().m_213713_(var2).flatMap(var0x -> {
            try {
               return var0x.m_215509_().m_214059_(AnimationMetadataSection.f_119011_);
            } catch (IOException var2x) {
               return Optional.empty();
            }
         });
         if (var3.isEmpty()) {
            return Optional.empty();
         }

         NativeImage var4 = ((SpriteContentsAccessor)var0).sgvulkanite$originalImage();
         int var5 = Math.max(1, var4.m_84982_() / var0.m_246492_());
         int var6 = var5 * Math.max(1, var4.m_85084_() / var0.m_245330_());
         AnimationMetadataSection var7 = (AnimationMetadataSection)var3.get();
         ArrayList var10 = new ArrayList();
         var7.m_174861_((var1x, var2x) -> var10.add(new int[]{var1x, var2x}));
         int[] var8;
         int[] var9;
         if (var10.isEmpty()) {
            var8 = new int[var6];
            var9 = new int[var6];

            for (int var11 = 0; var11 < var6; var11++) {
               var8[var11] = var11;
               var9[var11] = var7.m_119030_();
            }
         } else {
            List var13 = var10.stream().filter(var1x -> var1x[0] >= 0 && var1x[0] < var6 && var1x[1] > 0).toList();
            var8 = var13.stream().mapToInt(var0x -> var0x[0]).toArray();
            var9 = var13.stream().mapToInt(var0x -> var0x[1]).toArray();
         }

         return var8.length <= 1
            ? Optional.empty()
            : Optional.of(new CgMIUGuXHQ.NnJFVkcJKC(var8, var9, var7.m_119036_(), var5, var0.m_246492_(), var0.m_245330_(), var4));
      } catch (RuntimeException var12) {
         return Optional.empty();
      }
   }

   private static Object mYXaXZTwQz(TextureAtlasSprite var0) {
      return CODlZIDFvD.ticker(var0.m_245424_());
   }

   static int[] maPwHTdPUH(TextureAtlasSprite var0, CgMIUGuXHQ.NnJFVkcJKC var1) {
      if (mYXaXZTwQz(var0) instanceof SpriteAnimationStateAccessor var3) {
         int var4 = Math.floorMod(var3.sgvulkanite$frame(), var1.frames().length);
         int var5 = var1.frames()[var4];
         if (!var1.interpolate()) {
            return new int[]{var5, var5, 0};
         }

         int var6 = var1.frames()[(var4 + 1) % var1.frames().length];
         return new int[]{var5, var6, J17.clamp(var3.sgvulkanite$subFrame() * 256 / var1.times()[var4], 0, 256)};
      } else {
         return null;
      }
   }

   static int mzIbDNCIRs(CgMIUGuXHQ.NnJFVkcJKC var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = CODlZIDFvD.mVSUosPTAC(var0.image(), var1 % var0.columns() * var0.width() + var4, var1 / var0.columns() * var0.height() + var5);
      if (var3 != 0 && var2 != var1) {
         int var7 = CODlZIDFvD.mVSUosPTAC(var0.image(), var2 % var0.columns() * var0.width() + var4, var2 / var0.columns() * var0.height() + var5);
         int var8 = 0;

         for (byte var9 = 0; var9 < 32; var9 += 8) {
            int var10 = var6 >>> var9 & 0xFF;
            int var11 = var7 >>> var9 & 0xFF;
            var8 |= var10 + (var11 - var10) * var3 / 256 << var9;
         }

         return var8;
      } else {
         return var6;
      }
   }

   record NnJFVkcJKC(int[] frames, int[] times, boolean interpolate, int columns, int width, int height, NativeImage image) {
   }
}
