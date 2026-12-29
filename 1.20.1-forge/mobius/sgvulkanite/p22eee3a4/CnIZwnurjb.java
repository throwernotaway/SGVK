package mobius.sgvulkanite.p22eee3a4;

import com.google.common.collect.UnmodifiableIterator;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeSet;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.BooleanStateShardAccessor;
import mobius.sgvulkanite.mixin.CompositeRenderTypeAccessor;
import mobius.sgvulkanite.mixin.CompositeStateAccessor;
import mobius.sgvulkanite.mixin.EmptyTextureStateShardAccessor;
import mobius.sgvulkanite.mixin.SpriteContentsAccessor;
import mobius.sgvulkanite.mixin.TextureAtlasSpritesAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class CnIZwnurjb {
   public static final int fpzCjpemDP = 2048;
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.blockentities"));
   private final Map<BlockState, List<CnIZwnurjb.NbmUZByzfF>> fQbDRKbjSz = new HashMap<>();
   private final int[] faCdLNpSZS = new int[4194304];
   private final Map<String, int[]> fUWsRzzgdw = new HashMap<>();
   private int fJENGvhoZb;
   private int fBNhfoANtk;
   private int fqRrtziypj;
   private volatile boolean fcIMoigPDH;

   @Nullable
   public List<CnIZwnurjb.NbmUZByzfF> look(BlockState var1) {
      return this.fQbDRKbjSz.get(var1);
   }

   public boolean mnqhdIywgf(BlockState var1) {
      return this.fQbDRKbjSz.containsKey(var1);
   }

   public int mkAruRtPYY() {
      return Math.min(2048, this.fBNhfoANtk + this.fqRrtziypj);
   }

   public int[] pixels(int var1) {
      return Arrays.copyOf(this.faCdLNpSZS, var1 * 2048);
   }

   public boolean mTDAAxnVwF() {
      boolean var1 = this.fcIMoigPDH;
      this.fcIMoigPDH = false;
      return var1;
   }

   public int count() {
      return this.fQbDRKbjSz.size();
   }

   public void mKFdiUIElJ(Minecraft var1) {
      if (ON) {
         long var2 = System.nanoTime();
         BlockEntityRenderDispatcher var4 = var1.m_167982_();
         BlockPos var5 = new BlockPos(0, var1.f_91073_ == null ? -10000 : var1.f_91073_.m_141937_() - 64, 0);
         int var6 = 0;
         TreeSet var7 = new TreeSet();

         for (Block var9 : BuiltInRegistries.f_256975_) {
            if (var9 instanceof EntityBlock var10) {
               UnmodifiableIterator var11 = var9.m_49965_().m_61056_().iterator();

               while (var11.hasNext()) {
                  BlockState var12 = (BlockState)var11.next();

                  try {
                     BlockEntity var13 = var10.m_142194_(var5, var12);
                     if (var13 != null) {
                        if (var1.f_91073_ != null) {
                           var13.m_142339_(var1.f_91073_);
                        }

                        BlockEntityRenderer var14 = var4.m_112265_(var13);
                        if (var14 != null) {
                           List var15 = this.mOYMjTguBN(var14, var13);
                           if (!var15.isEmpty()) {
                              this.fQbDRKbjSz.put(var12, var15);
                           } else {
                              var7.add(BuiltInRegistries.f_256975_.m_7981_(var9).m_135815_());
                           }
                        }
                     }
                  } catch (Throwable var16) {
                     if (var6++ < 5) {
                        SGVulkanite.LOGGER.info("Could not capture the block entity look of {}", var12, var16);
                     }
                  }
               }
            }
         }

         this.fcIMoigPDH = true;
         SGVulkanite.LOGGER
            .info("SGVK D0081 {} {} {} {}", new Object[]{this.fQbDRKbjSz.size(), var6, this.fUWsRzzgdw.size(), (System.nanoTime() - var2) / 1000000L});
         if (!var7.isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0082 {}", var7);
         }
      }
   }

   private List<CnIZwnurjb.NbmUZByzfF> mOYMjTguBN(BlockEntityRenderer<BlockEntity> var1, BlockEntity var2) {
      ArrayList var3 = new ArrayList();
      MultiBufferSource var4 = var2x -> this.mannzKFBuo(var3, var2x);
      var1.m_6922_(var2, 0.0F, new PoseStack(), var4, 15728880, OverlayTexture.f_118083_);
      return var3;
   }

   private VertexConsumer mannzKFBuo(List<CnIZwnurjb.NbmUZByzfF> var1, RenderType var2) {
      ResourceLocation var3 = null;
      boolean var4 = false;
      if (var2 instanceof CompositeRenderTypeAccessor var5) {
         CompositeStateAccessor var6 = (CompositeStateAccessor)var5.sgvulkanite$state();
         var3 = ((EmptyTextureStateShardAccessor)var6.sgvulkanite$textureState()).sgvulkanite$texture().orElse(null);
         var4 = !((BooleanStateShardAccessor)var6.sgvulkanite$cullState()).sgvulkanite$enabled();
      }

      boolean var8 = !var2.toString().contains("entity_solid");
      return var3 != null && Minecraft.m_91087_().m_91097_().m_118506_(var3) instanceof TextureAtlas var9
         ? new CnIZwnurjb.NobtqdBRkk(var1, null, var9, var4, var8)
         : new CnIZwnurjb.NobtqdBRkk(var1, this.place(var3), null, var4, var8);
   }

   @Nullable
   private static TextureAtlasSprite spriteAt(TextureAtlas var0, float var1, float var2) {
      for (TextureAtlasSprite var4 : ((TextureAtlasSpritesAccessor)var0).sgvulkanite$sprites().values()) {
         if (var1 >= var4.m_118409_() && var1 <= var4.m_118410_() && var2 >= var4.m_118411_() && var2 <= var4.m_118412_()) {
            return var4;
         }
      }

      return null;
   }

   private int @Nullable [] place(TextureAtlasSprite var1) {
      String var2 = var1.m_247685_() + "#" + var1.m_245424_().m_246162_();
      int[] var3 = this.fUWsRzzgdw.get(var2);
      if (var3 != null) {
         return var3;
      }

      NativeImage var4 = ((SpriteContentsAccessor)var1.m_245424_()).sgvulkanite$originalImage();
      return this.copyIn(var2, var4, var1.m_245424_().m_246492_(), var1.m_245424_().m_245330_());
   }

   private int @Nullable [] place(@Nullable ResourceLocation var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.toString();
      if (this.fUWsRzzgdw.containsKey(var2)) {
         return this.fUWsRzzgdw.get(var2);
      }

      Optional var3 = Minecraft.m_91087_().m_91098_().m_213713_(var1);
      if (var3.isEmpty()) {
         this.fUWsRzzgdw.put(var2, null);
         return null;
      }

      try (InputStream var4 = ((Resource)var3.get()).m_215507_()) {
         NativeImage var5 = NativeImage.m_85058_(var4);

         int[] var6;
         try {
            var6 = this.copyIn(var2, var5, var5.m_84982_(), var5.m_85084_());
         } catch (Throwable var10) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var5 != null) {
            var5.close();
         }

         return var6;
      } catch (Exception var12) {
         this.fUWsRzzgdw.put(var2, null);
         return null;
      }
   }

   private int @Nullable [] copyIn(String var1, NativeImage var2, int var3, int var4) {
      if (this.fJENGvhoZb + var3 > 2048) {
         this.fJENGvhoZb = 0;
         this.fBNhfoANtk = this.fBNhfoANtk + this.fqRrtziypj;
         this.fqRrtziypj = 0;
      }

      if (var3 <= 2048 && this.fBNhfoANtk + var4 <= 2048) {
         for (int var5 = 0; var5 < var4; var5++) {
            for (int var6 = 0; var6 < var3; var6++) {
               int var7 = var2.m_84985_(var6, var5);
               this.faCdLNpSZS[(this.fBNhfoANtk + var5) * 2048 + this.fJENGvhoZb + var6] = var7 & -16711936 | (var7 & 0xFF) << 16 | var7 >> 16 & 0xFF;
            }
         }

         int[] var8 = new int[]{this.fJENGvhoZb, this.fBNhfoANtk, var3, var4};
         this.fJENGvhoZb += var3;
         this.fqRrtziypj = Math.max(this.fqRrtziypj, var4);
         this.fUWsRzzgdw.put(var1, var8);
         this.fcIMoigPDH = true;
         return var8;
      } else {
         this.fUWsRzzgdw.put(var1, null);
         return null;
      }
   }

   public int sample(float var1, float var2) {
      int var3 = J17.clamp((int)Math.floor(var1 * 2048.0F), 0, 2047);
      int var4 = J17.clamp((int)Math.floor(var2 * 2048.0F), 0, 2047);
      return this.faCdLNpSZS[var4 * 2048 + var3];
   }

   public record NbmUZByzfF(float[] xyz, float[] uv, float nx, float ny, float nz, int color, boolean bothSides, boolean cutout) {
   }

   private final class NobtqdBRkk implements VertexConsumer {
      private final List<CnIZwnurjb.NbmUZByzfF> fOOlcWHyDt;
      private final int @Nullable [] where;
      @Nullable
      private final TextureAtlas atlas;
      private final boolean fPSMucZFRw;
      private final boolean fpfkuKzRAd;
      private final float[] fwClbVJFFe = new float[12];
      private final float[] fkMxKtwsGU = new float[8];
      private int n = -1;
      private int color = -1;
      private float fTnEENeyPh;
      private float ffeUPMGbBU;
      private float ftDjWUXpEQ;

      NobtqdBRkk(List<CnIZwnurjb.NbmUZByzfF> var2, int @Nullable [] var3, @Nullable TextureAtlas var4, boolean var5, boolean var6) {
         this.fOOlcWHyDt = var2;
         this.where = var3;
         this.atlas = var4;
         this.fPSMucZFRw = var5;
         this.fpfkuKzRAd = var6;
      }

      private void mqYjLEyWih() {
         if (this.n == 3) {
            this.n = -1;
            int[] var1 = this.where;
            float var2 = 0.0F;
            float var3 = 0.0F;
            float var4 = 1.0F;
            float var5 = 1.0F;
            if (this.atlas != null) {
               float var6 = (this.fkMxKtwsGU[0] + this.fkMxKtwsGU[2] + this.fkMxKtwsGU[4] + this.fkMxKtwsGU[6]) * 0.25F;
               float var7 = (this.fkMxKtwsGU[1] + this.fkMxKtwsGU[3] + this.fkMxKtwsGU[5] + this.fkMxKtwsGU[7]) * 0.25F;
               TextureAtlasSprite var8 = CnIZwnurjb.spriteAt(this.atlas, var6, var7);
               if (var8 == null) {
                  return;
               }

               var1 = CnIZwnurjb.this.place(var8);
               var2 = var8.m_118409_();
               var3 = var8.m_118411_();
               var4 = var8.m_118410_() - var8.m_118409_();
               var5 = var8.m_118412_() - var8.m_118411_();
            }

            if (var1 == null) {
               return;
            }

            float[] var9 = new float[8];

            for (int var10 = 0; var10 < 4; var10++) {
               var9[var10 * 2] = (var1[0] + (this.fkMxKtwsGU[var10 * 2] - var2) / var4 * var1[2]) / 2048.0F;
               var9[var10 * 2 + 1] = (var1[1] + (this.fkMxKtwsGU[var10 * 2 + 1] - var3) / var5 * var1[3]) / 2048.0F;
            }

            this.fOOlcWHyDt
               .add(
                  new CnIZwnurjb.NbmUZByzfF(
                     (float[])this.fwClbVJFFe.clone(), var9, this.fTnEENeyPh, this.ffeUPMGbBU, this.ftDjWUXpEQ, this.color, this.fPSMucZFRw, this.fpfkuKzRAd
                  )
               );
         }
      }

      public VertexConsumer m_5483_(double var1, double var3, double var5) {
         this.n++;
         this.fwClbVJFFe[this.n * 3] = (float)var1;
         this.fwClbVJFFe[this.n * 3 + 1] = (float)var3;
         this.fwClbVJFFe[this.n * 3 + 2] = (float)var5;
         return this;
      }

      public VertexConsumer m_6122_(int var1, int var2, int var3, int var4) {
         this.color = var4 << 24 | var1 << 16 | var2 << 8 | var3;
         return this;
      }

      public VertexConsumer m_7421_(float var1, float var2) {
         this.fkMxKtwsGU[this.n * 2] = var1;
         this.fkMxKtwsGU[this.n * 2 + 1] = var2;
         return this;
      }

      public VertexConsumer m_7122_(int var1, int var2) {
         return this;
      }

      public VertexConsumer m_7120_(int var1, int var2) {
         return this;
      }

      public VertexConsumer m_5601_(float var1, float var2, float var3) {
         this.fTnEENeyPh = var1;
         this.ffeUPMGbBU = var2;
         this.ftDjWUXpEQ = var3;
         return this;
      }

      public void m_5752_() {
         this.mqYjLEyWih();
      }

      public void m_7404_(int var1, int var2, int var3, int var4) {
      }

      public void m_141991_() {
      }
   }
}
