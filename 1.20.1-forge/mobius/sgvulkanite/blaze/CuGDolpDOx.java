package mobius.sgvulkanite.blaze;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalDouble;
import java.util.function.Supplier;

public interface CuGDolpDOx {
   CtCLYdDNsl createCommandEncoder();

   CjuoFkJrwm createSampler(ClCHfbJNLR var1, ClCHfbJNLR var2, CFIeSHNwFF var3, CFIeSHNwFF var4, int var5, OptionalDouble var6);

   CpcybJLCGT createTexture(Supplier<String> var1, int var2, CTUXqFoPcK var3, int var4, int var5, int var6, int var7);

   CpcybJLCGT createTexture(String var1, int var2, CTUXqFoPcK var3, int var4, int var5, int var6, int var7);

   CxHGaixtWg createTextureView(CpcybJLCGT var1);

   CxHGaixtWg createTextureView(CpcybJLCGT var1, int var2, int var3);

   CmVZzDmnyo createBuffer(Supplier<String> var1, int var2, long var3);

   CmVZzDmnyo createBuffer(Supplier<String> var1, int var2, ByteBuffer var3);

   String getImplementationInformation();

   String getVendor();

   String getBackendName();

   String getVersion();

   String getRenderer();

   int getMaxTextureSize();

   int getUniformOffsetAlignment();

   List<String> getEnabledExtensions();
}
