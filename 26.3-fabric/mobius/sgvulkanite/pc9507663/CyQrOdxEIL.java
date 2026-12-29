package mobius.sgvulkanite.pc9507663;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import mobius.sgvulkanite.mixin.SpriteAnimationStateAccessor;
import mobius.sgvulkanite.mixin.SpriteContentsAccessor;
import mobius.sgvulkanite.mixin.TextureAtlasAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.animation.AnimationFrame;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.resources.Identifier;

final class CyQrOdxEIL {
   private static final Map<SpriteContents, Optional<CyQrOdxEIL.NHmvcjPNCI>> fsDKAfSHZu = new IdentityHashMap<>();
   private static final Map<SpriteContents, Object> fUFHcypUKC = new IdentityHashMap<>();
   private static List<?> ffglEyrYrZ;

   private CyQrOdxEIL() {
   }

   static boolean mleDJLAidK(TextureAtlasSprite var0) {
      return var0 != null && var0.contents().isAnimated();
   }

   static synchronized CyQrOdxEIL.NHmvcjPNCI mcQctnawMn(SpriteContents var0) {
      return fsDKAfSHZu.computeIfAbsent(var0, CyQrOdxEIL::read).orElse(null);
   }

   private static Optional<CyQrOdxEIL.NHmvcjPNCI> read(SpriteContents var0) {
      try {
         Identifier var1 = var0.name();
         Identifier var2 = Identifier.fromNamespaceAndPath(var1.getNamespace(), "textures/" + var1.getPath() + ".png");
         Optional var3 = Minecraft.getInstance().getResourceManager().getResource(var2).flatMap(var0x -> {
            try {
               return var0x.metadata().getSection(AnimationMetadataSection.TYPE);
            } catch (IOException var2x) {
               return Optional.empty();
            }
         });
         if (var3.isEmpty()) {
            return Optional.empty();
         }

         NativeImage var4 = ((SpriteContentsAccessor)var0).sgvulkanite$originalImage();
         int var5 = Math.max(1, var4.getWidth() / var0.width());
         int var6 = var5 * Math.max(1, var4.getHeight() / var0.height());
         AnimationMetadataSection var7 = (AnimationMetadataSection)var3.get();
         int[] var8;
         int[] var9;
         if (var7.frames().isEmpty()) {
            var8 = new int[var6];
            var9 = new int[var6];

            for (int var10 = 0; var10 < var6; var10++) {
               var8[var10] = var10;
               var9[var10] = var7.defaultFrameTime();
            }
         } else {
            List var12 = ((List)var7.frames().get())
               .stream()
               .filter(var2x -> var2x.index() >= 0 && var2x.index() < var6 && var2x.timeOr(var7.defaultFrameTime()) > 0)
               .toList();
            var8 = var12.stream().mapToInt(AnimationFrame::index).toArray();
            var9 = var12.stream().mapToInt(var1x -> var1x.timeOr(var7.defaultFrameTime())).toArray();
         }

         return var8.length <= 1
            ? Optional.empty()
            : Optional.of(new CyQrOdxEIL.NHmvcjPNCI(var8, var9, var7.interpolatedFrames(), var5, var0.width(), var0.height(), var4));
      } catch (RuntimeException var11) {
         return Optional.empty();
      }
   }

   private static synchronized Object mvDeDzzmrA(TextureAtlasSprite var0) {
      if (!(Minecraft.getInstance().getTextureManager().getTexture(var0.atlasLocation()) instanceof TextureAtlas var1)) {
         return null;
      } else {
         TextureAtlasAccessor var6 = (TextureAtlasAccessor)var1;
         List var3 = var6.sgvulkanite$animationStates();
         if (var3 != ffglEyrYrZ) {
            ffglEyrYrZ = var3;
            fUFHcypUKC.clear();
            List var4 = var6.sgvulkanite$sprites().stream().filter(var0x -> var0x.contents().isAnimated()).toList();
            if (var4.size() == var3.size()) {
               for (int var5 = 0; var5 < var4.size(); var5++) {
                  fUFHcypUKC.put(((TextureAtlasSprite)var4.get(var5)).contents(), var3.get(var5));
               }
            }
         }

         return fUFHcypUKC.get(var0.contents());
      }
   }

   static int[] mKtCryGKow(TextureAtlasSprite var0, CyQrOdxEIL.NHmvcjPNCI var1) {
      if (mvDeDzzmrA(var0) instanceof SpriteAnimationStateAccessor var3) {
         int var4 = Math.floorMod(var3.sgvulkanite$frame(), var1.frames().length);
         int var5 = var1.frames()[var4];
         if (!var1.interpolate()) {
            return new int[]{var5, var5, 0};
         }

         int var6 = var1.frames()[(var4 + 1) % var1.frames().length];
         return new int[]{var5, var6, Math.clamp(var3.sgvulkanite$subFrame() * 256 / var1.times()[var4], 0, 256)};
      } else {
         return null;
      }
   }

   static int mIPCbzXiIV(CyQrOdxEIL.NHmvcjPNCI var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var0.image().getPixel(var1 % var0.columns() * var0.width() + var4, var1 / var0.columns() * var0.height() + var5);
      if (var3 != 0 && var2 != var1) {
         int var7 = var0.image().getPixel(var2 % var0.columns() * var0.width() + var4, var2 / var0.columns() * var0.height() + var5);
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

   record NHmvcjPNCI(int[] frames, int[] times, boolean interpolate, int columns, int width, int height, NativeImage image) {
   }
}
