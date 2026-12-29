package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.HashMap;
import java.util.Map;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import mobius.sgvulkanite.mixin.LightTextureAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;

public final class CQcDjRsAXb {
   private static final Map<Long, CLeHjZxxBA> fTFZfYttlk = new HashMap<>();

   private CQcDjRsAXb() {
   }

   private static CLeHjZxxBA mSnddJdEVW(int var0, boolean var1, int var2, int var3) {
      long var4 = (long)var0 << 32 | (long)(var2 & 65535) << 16 | var3 & 65535;
      return fTFZfYttlk.computeIfAbsent(
         var4,
         var4x -> new CLeHjZxxBA(
            CpszlbJAZS.foreign(var0, var1 ? "game depth " + var0 : "game color " + var0, var1 ? CTUXqFoPcK.DEPTH32 : CTUXqFoPcK.RGBA8, var2, var3), 0, 1
         )
      );
   }

   public static CxHGaixtWg mcghaeRFHu(RenderTarget var0) {
      return VulkanMod.ON ? VulkanMod.target(var0, false) : mSnddJdEVW(var0.m_83975_(), false, var0.f_83915_, var0.f_83916_);
   }

   public static CxHGaixtWg mLdMugLOKZ(RenderTarget var0) {
      return VulkanMod.ON ? VulkanMod.target(var0, true) : mSnddJdEVW(var0.m_83980_(), true, var0.f_83915_, var0.f_83916_);
   }

   public static CpcybJLCGT color(RenderTarget var0) {
      return mcghaeRFHu(var0).texture();
   }

   public static CpcybJLCGT depth(RenderTarget var0) {
      return mLdMugLOKZ(var0).texture();
   }

   public static CxHGaixtWg mmheontgTT(int var0, int var1, int var2) {
      return VulkanMod.ON ? VulkanMod.texture(var0, var1, var2) : mSnddJdEVW(var0, false, var1, var2);
   }

   public static CxHGaixtWg mqXFXyAIHM() {
      DynamicTexture var0 = ((LightTextureAccessor)Minecraft.m_91087_().f_91063_.m_109154_()).sgvulkanite$texture();
      return mmheontgTT(var0.m_117963_(), 16, 16);
   }

   public static void mrEleObPVp(int var0) {
      if (VulkanMod.ON) {
         VulkanMod.forget(var0);
      } else {
         CyWPvCSZrq.mNKZIfItCV(var0);
         fTFZfYttlk.keySet().removeIf(var1 -> (int)(var1 >>> 32) == var0);
      }
   }
}
