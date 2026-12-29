package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

public interface CtCLYdDNsl {
   CKcoPstMrd createRenderPass(Supplier<String> var1, CxHGaixtWg var2, OptionalInt var3);

   CKcoPstMrd createRenderPass(Supplier<String> var1, @Nullable CxHGaixtWg var2, OptionalInt var3, @Nullable CxHGaixtWg var4, OptionalDouble var5);

   void clearColorTexture(CpcybJLCGT var1, int var2);

   void clearColorAndDepthTextures(CpcybJLCGT var1, int var2, CpcybJLCGT var3, double var4);

   void clearColorAndDepthTextures(CpcybJLCGT var1, int var2, CpcybJLCGT var3, double var4, int var6, int var7, int var8, int var9);

   void clearDepthTexture(CpcybJLCGT var1, double var2);

   void writeToBuffer(CgZkprwoND var1, ByteBuffer var2);

   void copyToBuffer(CgZkprwoND var1, CgZkprwoND var2);

   void writeToTexture(CpcybJLCGT var1, NativeImage var2);

   void writeToTexture(CpcybJLCGT var1, NativeImage var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

   void writeToTexture(CpcybJLCGT var1, ByteBuffer var2, Format var3, int var4, int var5, int var6, int var7, int var8, int var9);

   void copyTextureToTexture(CpcybJLCGT var1, CpcybJLCGT var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

   void presentTexture(CxHGaixtWg var1);
}
