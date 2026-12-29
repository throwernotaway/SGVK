package mobius.sgvulkanite.p60b7ed69;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.jspecify.annotations.Nullable;

public final class CAjinwvcxA {
   private CAjinwvcxA() {
   }

   public static @Nullable Object device() {
      return null;
   }

   public static String moUaloeFhc(String var0) {
      try (InputStream var1 = CAjinwvcxA.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            throw new IllegalStateException("Missing " + var0);
         } else {
            return new String(var1.readAllBytes(), StandardCharsets.UTF_8);
         }
      } catch (IOException var6) {
         throw new IllegalStateException(var6);
      }
   }
}
