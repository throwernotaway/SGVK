package mobius.seedgen.pc67daf3f;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;

public final class CDmhXADREp {
   private static final String fWMTgdmqrw = "terrablender.worldgen.surface.NamespacedSurfaceRuleSource";

   private CDmhXADREp() {
   }

   public static boolean wrapped(RuleSource var0) {
      return var0 != null && "terrablender.worldgen.surface.NamespacedSurfaceRuleSource".equals(var0.getClass().getName());
   }

   public static RuleSource forNamespace(RuleSource var0, String var1) {
      for (int var2 = 0; var2 < 4 && wrapped(var0); var2++) {
         try {
            Method var3 = var0.getClass().getMethod("base");
            Method var4 = var0.getClass().getMethod("sources");
            RuleSource var5 = (RuleSource)var3.invoke(var0);
            var0 = ((Map)var4.invoke(var0)).get(var1) instanceof RuleSource var7 ? SurfaceRules.m_198272_(new RuleSource[]{var7, var5}) : var5;
         } catch (ReflectiveOperationException | ClassCastException var8) {
            return var0;
         }
      }

      return var0;
   }

   public static List<RuleSource> all(RuleSource var0) {
      if (!wrapped(var0)) {
         return List.of(var0);
      }

      LinkedHashMap var1 = new LinkedHashMap();
      var1.put("minecraft", forNamespace(var0, "minecraft"));

      try {
         for (Object var3 : ((Map)var0.getClass().getMethod("sources").invoke(var0)).keySet()) {
            var1.put(String.valueOf(var3), forNamespace(var0, String.valueOf(var3)));
         }
      } catch (ReflectiveOperationException | ClassCastException var4) {
      }

      return List.copyOf(var1.values());
   }
}
