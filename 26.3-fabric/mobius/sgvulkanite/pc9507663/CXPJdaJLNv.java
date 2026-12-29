package mobius.sgvulkanite.pc9507663;

import com.google.common.collect.UnmodifiableIterator;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeSet;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.RenderSetupAccessor;
import mobius.sgvulkanite.mixin.RenderTypeAccessor;
import mobius.sgvulkanite.mixin.SpriteContentsAccessor;
import mobius.sgvulkanite.mixin.TextureBindingAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class CXPJdaJLNv {
   public static final int ATLAS = 2048;
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.blockentities"));
   private final Map<BlockState, List<CXPJdaJLNv.NBEVrXIKga>> fTDkAcofbK = new HashMap<>();
   private final NativeImage fWYpWVPast = new NativeImage(2048, 2048, true);
   private final Map<String, int[]> fIweSfGeEi = new HashMap<>();
   private int fjVezCdfmK;
   private int fxTyAIyoNP;
   private int ftjjAcMQlB;
   private volatile boolean fiUNgbFNhH;

   public @Nullable List<CXPJdaJLNv.NBEVrXIKga> look(BlockState var1) {
      return this.fTDkAcofbK.get(var1);
   }

   public boolean has(BlockState var1) {
      return this.fTDkAcofbK.containsKey(var1);
   }

   public NativeImage atlas() {
      return this.fWYpWVPast;
   }

   public int usedRows() {
      return Math.min(2048, this.fxTyAIyoNP + this.ftjjAcMQlB);
   }

   public int[] pixels(int var1) {
      int[] var2 = new int[var1 * 2048];

      for (int var3 = 0; var3 < var1; var3++) {
         for (int var4 = 0; var4 < 2048; var4++) {
            var2[var3 * 2048 + var4] = this.fWYpWVPast.getPixel(var4, var3);
         }
      }

      return var2;
   }

   public boolean takeDirty() {
      boolean var1 = this.fiUNgbFNhH;
      this.fiUNgbFNhH = false;
      return var1;
   }

   public int count() {
      return this.fTDkAcofbK.size();
   }

   public void captureAll(Minecraft var1) {
      if (ON) {
         long var2 = System.nanoTime();
         BlockEntityRenderDispatcher var4 = var1.getBlockEntityRenderDispatcher();
         BlockPos var5 = new BlockPos(0, var1.level == null ? -10000 : var1.level.getMinY() - 64, 0);
         int var6 = 0;
         TreeSet var7 = new TreeSet();

         for (Block var9 : BuiltInRegistries.BLOCK) {
            if (var9 instanceof EntityBlock var10) {
               UnmodifiableIterator var11 = var9.getStateDefinition().getPossibleStates().iterator();

               while (var11.hasNext()) {
                  BlockState var12 = (BlockState)var11.next();

                  try {
                     BlockEntity var13 = var10.newBlockEntity(var5, var12);
                     if (var13 != null) {
                        if (var1.level != null) {
                           var13.setLevel(var1.level);
                        }

                        BlockEntityRenderer var14 = var4.getRenderer(var13);
                        if (var14 != null) {
                           List var15 = this.miRKPTMNbG(var14, var13);
                           if (!var15.isEmpty()) {
                              this.fTDkAcofbK.put(var12, var15);
                           } else {
                              var7.add(BuiltInRegistries.BLOCK.getKey(var9).getPath());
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

         this.fiUNgbFNhH = true;
         SGVulkanite.LOGGER
            .info("SGVK D0084 {} {} {} {}", new Object[]{this.fTDkAcofbK.size(), var6, this.fIweSfGeEi.size(), (System.nanoTime() - var2) / 1000000L});
         if (!var7.isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0085 {}", var7);
         }
      }
   }

   private List<CXPJdaJLNv.NBEVrXIKga> miRKPTMNbG(BlockEntityRenderer<BlockEntity, BlockEntityRenderState> var1, BlockEntity var2) {
      BlockEntityRenderState var3 = var1.createRenderState();
      var1.extractRenderState(var2, var3, 0.0F, Vec3.ZERO, null);
      ArrayList var4 = new ArrayList();
      SubmitNodeCollector var5 = this.mOBjDswNPG(var4);
      var1.submit(var3, new PoseStack(), var5, new CameraRenderState());
      return var4;
   }

   private SubmitNodeCollector mOBjDswNPG(final List<CXPJdaJLNv.NBEVrXIKga> var1) {
      InvocationHandler var2 = new InvocationHandler() {
         @Override
         public Object invoke(Object var1x, Method var2x, Object[] var3) throws Throwable {
            if (var2x.isDefault()) {
               return InvocationHandler.invokeDefault(var1x, var2x, var3);
            }

            Class var4 = var2x.getReturnType();
            if (var4.isInstance(var1x)) {
               return var1x;
            }

            Class[] var5 = var2x.getParameterTypes();
            if (var3 != null && var5.length == 9 && var5[0] == Model.class && var5[7] == UvMapping.class) {
               Model var6 = (Model)var3[0];
               PoseStack var7 = (PoseStack)var3[2];
               RenderType var8 = (RenderType)var3[3];
               int var9 = (Integer)var3[6];
               TextureAtlasSprite var10 = var3[7] instanceof TextureAtlasSprite var11 ? var11 : null;
               var6.setupAnim(var3[1]);
               var6.renderToBuffer(var7, CXPJdaJLNv.this.consumer(var1, var8, var10, var9), 15728880, 0, var9);
            }

            if (var4 == boolean.class) {
               return false;
            } else if (var4 == int.class) {
               return 0;
            } else {
               return var4 == float.class ? 0.0F : null;
            }
         }
      };
      return (SubmitNodeCollector)Proxy.newProxyInstance(SubmitNodeCollector.class.getClassLoader(), new Class[]{SubmitNodeCollector.class}, var2);
   }

   private VertexConsumer consumer(List<CXPJdaJLNv.NBEVrXIKga> var1, RenderType var2, @Nullable TextureAtlasSprite var3, int var4) {
      int[] var5 = var3 != null ? this.place(var3) : this.place(textureOf(var2));
      boolean var6 = !var2.pipeline().isCull();
      boolean var7 = var2.pipeline().getShaderDefines().toString().contains("ALPHA_CUTOUT")
         || var2.pipeline().getColorTargetStates().stream().anyMatch(var0 -> var0.blendFunction().isPresent());
      return new CXPJdaJLNv.NazSLHfCUK(var1, var5, var6, var7);
   }

   private static @Nullable Identifier textureOf(RenderType var0) {
      Map var1 = ((RenderSetupAccessor)((RenderTypeAccessor)var0).sgvulkanite$state()).sgvulkanite$textures();
      Object var2 = var1.get("Sampler0");
      return var2 == null ? null : ((TextureBindingAccessor)var2).sgvulkanite$location();
   }

   private int @Nullable [] place(TextureAtlasSprite var1) {
      String var2 = var1.atlasLocation() + "#" + var1.contents().name();
      int[] var3 = this.fIweSfGeEi.get(var2);
      if (var3 != null) {
         return var3;
      }

      NativeImage var4 = ((SpriteContentsAccessor)var1.contents()).sgvulkanite$originalImage();
      return this.copyIn(var2, var4, var1.contents().width(), var1.contents().height());
   }

   private int @Nullable [] place(@Nullable Identifier var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.toString();
      if (this.fIweSfGeEi.containsKey(var2)) {
         return this.fIweSfGeEi.get(var2);
      }

      Optional var3 = Minecraft.getInstance().getResourceManager().getResource(var1);
      if (var3.isEmpty()) {
         this.fIweSfGeEi.put(var2, null);
         return null;
      }

      try (InputStream var4 = ((Resource)var3.get()).open()) {
         NativeImage var5 = NativeImage.read(var4);

         int[] var6;
         try {
            var6 = this.copyIn(var2, var5, var5.getWidth(), var5.getHeight());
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
         this.fIweSfGeEi.put(var2, null);
         return null;
      }
   }

   private int @Nullable [] copyIn(String var1, NativeImage var2, int var3, int var4) {
      if (this.fjVezCdfmK + var3 > 2048) {
         this.fjVezCdfmK = 0;
         this.fxTyAIyoNP = this.fxTyAIyoNP + this.ftjjAcMQlB;
         this.ftjjAcMQlB = 0;
      }

      if (var3 <= 2048 && this.fxTyAIyoNP + var4 <= 2048) {
         for (int var5 = 0; var5 < var4; var5++) {
            for (int var6 = 0; var6 < var3; var6++) {
               this.fWYpWVPast.setPixel(this.fjVezCdfmK + var6, this.fxTyAIyoNP + var5, var2.getPixel(var6, var5));
            }
         }

         int[] var7 = new int[]{this.fjVezCdfmK, this.fxTyAIyoNP, var3, var4};
         this.fjVezCdfmK += var3;
         this.ftjjAcMQlB = Math.max(this.ftjjAcMQlB, var4);
         this.fIweSfGeEi.put(var1, var7);
         this.fiUNgbFNhH = true;
         return var7;
      } else {
         this.fIweSfGeEi.put(var1, null);
         return null;
      }
   }

   public int sample(float var1, float var2) {
      int var3 = Math.clamp((int)Math.floor(var1 * 2048.0F), 0, 2047);
      int var4 = Math.clamp((int)Math.floor(var2 * 2048.0F), 0, 2047);
      return this.fWYpWVPast.getPixel(var3, var4);
   }

   public record NBEVrXIKga(float[] xyz, float[] uv, float nx, float ny, float nz, int color, boolean bothSides, boolean cutout) {
   }

   private final class NazSLHfCUK implements VertexConsumer {
      private final List<CXPJdaJLNv.NBEVrXIKga> fKhiCuaMVm;
      private final int @Nullable [] where;
      private final boolean fzPyZauaHq;
      private final boolean fdPINtcozb;
      private final float[] fKupHcSbRE = new float[12];
      private final float[] fqERDlDhjo = new float[8];
      private int n = -1;
      private int fjcwFeWbBF = -1;
      private float fVAkPmPpiK;
      private float fveermzQsF;
      private float fYnYkjgtrD;

      NazSLHfCUK(List<CXPJdaJLNv.NBEVrXIKga> nullx, int @Nullable [] nullxx, boolean nullxxx, boolean nullxxxx) {
         this.fKhiCuaMVm = nullx;
         this.where = nullxx;
         this.fzPyZauaHq = nullxxx;
         this.fdPINtcozb = nullxxxx;
      }

      private void mfGSGvmMBv() {
         if (this.n == 3) {
            this.n = -1;
            if (this.where == null) {
               return;
            }

            float[] var1 = new float[8];

            for (int var2 = 0; var2 < 4; var2++) {
               var1[var2 * 2] = (this.where[0] + this.fqERDlDhjo[var2 * 2] * this.where[2]) / 2048.0F;
               var1[var2 * 2 + 1] = (this.where[1] + this.fqERDlDhjo[var2 * 2 + 1] * this.where[3]) / 2048.0F;
            }

            this.fKhiCuaMVm
               .add(
                  new CXPJdaJLNv.NBEVrXIKga(
                     (float[])this.fKupHcSbRE.clone(),
                     var1,
                     this.fVAkPmPpiK,
                     this.fveermzQsF,
                     this.fYnYkjgtrD,
                     this.fjcwFeWbBF,
                     this.fzPyZauaHq,
                     this.fdPINtcozb
                  )
               );
         }
      }

      public VertexConsumer addVertex(float var1, float var2, float var3) {
         this.mfGSGvmMBv();
         this.n++;
         this.fKupHcSbRE[this.n * 3] = var1;
         this.fKupHcSbRE[this.n * 3 + 1] = var2;
         this.fKupHcSbRE[this.n * 3 + 2] = var3;
         return this;
      }

      public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
         this.fjcwFeWbBF = var4 << 24 | var1 << 16 | var2 << 8 | var3;
         return this;
      }

      public VertexConsumer setColor(int var1) {
         this.fjcwFeWbBF = var1;
         return this;
      }

      public VertexConsumer setUv(float var1, float var2) {
         this.fqERDlDhjo[this.n * 2] = var1;
         this.fqERDlDhjo[this.n * 2 + 1] = var2;
         return this;
      }

      public VertexConsumer setUv1(int var1, int var2) {
         return this;
      }

      public VertexConsumer setUv2(int var1, int var2) {
         return this;
      }

      public VertexConsumer setUv3(float var1, float var2) {
         return this;
      }

      public VertexConsumer setNormal(float var1, float var2, float var3) {
         this.fVAkPmPpiK = var1;
         this.fveermzQsF = var2;
         this.fYnYkjgtrD = var3;
         if (this.n == 3) {
            this.mfGSGvmMBv();
         }

         return this;
      }

      public VertexConsumer setLineWidth(float var1) {
         return this;
      }
   }
}
