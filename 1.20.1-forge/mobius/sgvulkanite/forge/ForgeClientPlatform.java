package mobius.sgvulkanite.forge;

import java.util.List;
import mobius.sgvulkanite.platform.ClientPlatform;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.client.model.data.ModelData;
import org.jspecify.annotations.Nullable;

public final class ForgeClientPlatform implements ClientPlatform {
   @Override
   public ClientPlatform.@Nullable FluidLook fluid(FluidState var1) {
      if (var1.m_76178_()) {
         return null;
      }

      final IClientFluidTypeExtensions var2 = IClientFluidTypeExtensions.of(var1);
      return var2.getStillTexture() == null ? null : new ClientPlatform.FluidLook() {
         @Override
         public TextureAtlasSprite[] sprites(FluidState var1) {
            ResourceLocation var2x = var2.getFlowingTexture();
            return new TextureAtlasSprite[]{ForgeClientPlatform.sprite(var2.getStillTexture()), var2x == null ? null : ForgeClientPlatform.sprite(var2x)};
         }

         @Override
         public int color(@Nullable BlockAndTintGetter var1, @Nullable BlockPos var2x, FluidState var3) {
            return var1 != null && var2x != null ? var2.getTintColor(var3, var1, var2x) : var2.getTintColor();
         }
      };
   }

   private static TextureAtlasSprite sprite(ResourceLocation var0) {
      return (TextureAtlasSprite)Minecraft.m_91087_().m_91258_(InventoryMenu.f_39692_).apply(var0);
   }

   @Override
   public List<BakedQuad> @Nullable [] placedQuads(BakedModel var1, BlockState var2, BlockAndTintGetter var3, BlockPos var4, RandomSource var5) {
      ModelData var6 = var1.getModelData(var3, var4, var2, ModelData.EMPTY);
      List[] var7 = new List[7];

      for (int var8 = 0; var8 < 7; var8++) {
         var7[var8] = var1.getQuads(var2, var8 == 6 ? null : Direction.m_122376_(var8), var5, var6, null);
      }

      return var7;
   }
}
