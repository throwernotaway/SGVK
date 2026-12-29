package mobius.seedgen.p3e22e553;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.SequenceRule;

public final class CJzcvKreIJ {
   private static final String fBNXdJrYpw = "terrablender.worldgen.surface.NamespacedSurfaceMaterialRule";

   private CJzcvKreIJ() {
   }

   public static boolean wrapped(MaterialRule var0) {
      return var0 != null && "terrablender.worldgen.surface.NamespacedSurfaceMaterialRule".equals(var0.getClass().getName());
   }

   public static MaterialRule forNamespace(MaterialRule var0, String var1) {
      for (int var2 = 0; var2 < 4 && wrapped((MaterialRule)var0); var2++) {
         try {
            Method var3 = var0.getClass().getMethod("base");
            Method var4 = var0.getClass().getMethod("sources");
            MaterialRule var5 = (MaterialRule)var3.invoke(var0);
            var0 = ((Map)var4.invoke(var0)).get(var1) instanceof MaterialRule var7 ? new SequenceRule(List.of(var7, var5)) : var5;
         } catch (ReflectiveOperationException | ClassCastException var8) {
            return (MaterialRule)var0;
         }
      }

      return (MaterialRule)var0;
   }

   public static List<MaterialRule> all(MaterialRule var0) {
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
