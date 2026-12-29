package mobius.sgvulkanite.compat;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.Arrays;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p5e399bb6.COgebzzMCm;
import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class ShaderPacks {
   private static final boolean IRIS = CompatMixins.on("iris", "iris");
   private static final boolean IRIS_LOADED = Loader.IT.isModLoaded("iris");
   private static boolean saidBroken;

   private ShaderPacks() {
   }

   public static boolean broken() {
      boolean var0 = IRIS_LOADED && CompatMixins.failed("iris") && packOn();
      if (var0 && !saidBroken && Minecraft.m_91087_().f_91074_ != null) {
         saidBroken = true;
         Minecraft.m_91087_()
            .f_91074_
            .m_5661_(Component.m_237113_("SGVulkanite: This shader mod version is not supported yet. LODs are hidden while a shader pack is on."), false);
      }

      return var0;
   }

   private static boolean packOn() {
      try {
         return IrisApi.getInstance().isShaderPackInUse();
      } catch (LinkageError | RuntimeException var1) {
         return false;
      }
   }

   public static boolean inUse() {
      return IRIS && IrisApi.getInstance().isShaderPackInUse();
   }

   public static @Nullable COgebzzMCm voxyLods() {
      return IRIS ? ShaderPacks.Iris.lods() : null;
   }

   public static @Nullable Object blockIdSource() {
      return IRIS ? Arrays.asList(ShaderPacks.Iris.ids(), ShaderPacks.Iris.dh()) : null;
   }

   public static void blockIds(CtsZTmlPsa var0, int var1, int var2, int[] var3) {
      for (int var4 = var1; var4 < var2; var4++) {
         BlockState var5 = var0.stateOf(var4);
         int var6 = var5 != null && IRIS ? (ShaderPacks.Iris.dh() ? DhLods.material(var5) : ShaderPacks.Iris.id(var5)) : -1;
         int var7 = var5 == null ? 0 : var5.m_60791_();
         boolean var8 = var5 != null && !var5.m_60819_().m_76178_();
         var3[var4] = var6 & 65535 | var7 << 16 | (var8 ? 1048576 : 0);
      }
   }

   private static final class Iris {
      static @Nullable COgebzzMCm lods() {
         VoxyLods var0 = VoxyLods.current();
         return var0 != null ? var0 : DhLods.current();
      }

      static boolean dh() {
         return DhLods.current() != null;
      }

      static @Nullable Object ids() {
         return WorldRenderingSettings.INSTANCE.getBlockStateIds();
      }

      static int id(BlockState var0) {
         Object2IntMap var1 = WorldRenderingSettings.INSTANCE.getBlockStateIds();
         return var1 == null ? -1 : var1.getOrDefault(var0, -1);
      }
   }
}
