package mobius.sgvulkanite.blaze;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public final class CfaUIGMxfu implements CuGDolpDOx {
   private final CPItwXjacJ fqYMSalTqA = new CPItwXjacJ();
   private List<String> fqQcpgitGd;

   @Override
   public CtCLYdDNsl createCommandEncoder() {
      return this.fqYMSalTqA;
   }

   @Override
   public CjuoFkJrwm createSampler(ClCHfbJNLR var1, ClCHfbJNLR var2, CFIeSHNwFF var3, CFIeSHNwFF var4, int var5, OptionalDouble var6) {
      return new CjuoFkJrwm(var1, var2, var3, var4, var5, var6, var6.isEmpty() || var6.getAsDouble() > 0.25);
   }

   @Override
   public CpcybJLCGT createTexture(Supplier<String> var1, int var2, CTUXqFoPcK var3, int var4, int var5, int var6, int var7) {
      return this.createTexture((String)var1.get(), var2, var3, var4, var5, var6, var7);
   }

   @Override
   public CpcybJLCGT createTexture(String var1, int var2, CTUXqFoPcK var3, int var4, int var5, int var6, int var7) {
      if (var6 != 1) {
         throw new IllegalArgumentException("SGVulkanite makes only 2d textures on 1.21.1, " + var1 + " asked " + var6 + " layers");
      } else {
         return new CpszlbJAZS(var2, var1, var3, var4, var5, Math.max(1, var7));
      }
   }

   @Override
   public CxHGaixtWg createTextureView(CpcybJLCGT var1) {
      return new CLeHjZxxBA((CpszlbJAZS)var1, 0, var1.getMipLevels());
   }

   @Override
   public CxHGaixtWg createTextureView(CpcybJLCGT var1, int var2, int var3) {
      return new CLeHjZxxBA((CpszlbJAZS)var1, var2, var3);
   }

   @Override
   public CmVZzDmnyo createBuffer(Supplier<String> var1, int var2, long var3) {
      return new CPgGREahnH(var1, var2, var3, null);
   }

   @Override
   public CmVZzDmnyo createBuffer(Supplier<String> var1, int var2, ByteBuffer var3) {
      return new CPgGREahnH(var1, var2, var3.remaining(), var3);
   }

   @Override
   public String getImplementationInformation() {
      return this.getBackendName() + " " + this.getVersion() + ", " + this.getRenderer() + ", " + this.getVendor();
   }

   @Override
   public String getVendor() {
      return String.valueOf(GL31.glGetString(7936));
   }

   @Override
   public String getBackendName() {
      return "OpenGL";
   }

   @Override
   public String getVersion() {
      return String.valueOf(GL31.glGetString(7938));
   }

   @Override
   public String getRenderer() {
      return String.valueOf(GL31.glGetString(7937));
   }

   @Override
   public int getMaxTextureSize() {
      return GL31.glGetInteger(3379);
   }

   @Override
   public int getUniformOffsetAlignment() {
      return GL31.glGetInteger(35380);
   }

   @Override
   public List<String> getEnabledExtensions() {
      if (this.fqQcpgitGd == null) {
         ArrayList var1 = new ArrayList();
         int var2 = GL31.glGetInteger(33309);

         for (int var3 = 0; var3 < var2; var3++) {
            var1.add(GL30.glGetStringi(7939, var3));
         }

         this.fqQcpgitGd = List.copyOf(var1);
      }

      return this.fqQcpgitGd;
   }
}
