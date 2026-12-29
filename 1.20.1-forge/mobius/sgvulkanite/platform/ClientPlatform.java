package mobius.sgvulkanite.platform;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.Nullable;

public interface ClientPlatform {
   ClientPlatform IT = find();

   ClientPlatform.@Nullable FluidLook fluid(FluidState var1);

   default List<BakedQuad> @Nullable [] placedQuads(BakedModel var1, BlockState var2, BlockAndTintGetter var3, BlockPos var4, RandomSource var5) {
      return null;
   }

   private static ClientPlatform find() {
      String[] var0 = new String[]{
         "mobius.sgvulkanite.neoforge.NeoForgeClientPlatform", "mobius.sgvulkanite.forge.ForgeClientPlatform", "mobius.sgvulkanite.fabric.FabricClientPlatform"
      };
      int var1 = var0.length;
      int var2 = 0;

      while (var2 < var1) {
         String var3 = var0[var2];

         try {
            return (ClientPlatform)Class.forName(var3, true, ClientPlatform.class.getClassLoader()).getDeclaredConstructor().newInstance();
         } catch (ClassNotFoundException | NoClassDefFoundError var5) {
            var2++;
         } catch (ReflectiveOperationException var6) {
            throw new IllegalStateException(var3, var6);
         }
      }

      throw new IllegalStateException("no client platform for SGVulkanite");
   }

   interface FluidLook {
      TextureAtlasSprite[] sprites(FluidState var1);

      int color(@Nullable BlockAndTintGetter var1, @Nullable BlockPos var2, FluidState var3);
   }
}
