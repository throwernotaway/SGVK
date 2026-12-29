package mobius.sgvulkanite.p5e399bb6;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.NvidiumSections;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.pe5bbb577.CReNmVTXmt;

public final class CxkBrSvvlF {
   private CxkBrSvvlF() {
   }

   public static List<String> mSthDMzvQN() {
      CReNmVTXmt var0 = SGVulkanite.session();
      ArrayList var1 = new ArrayList();
      var1.add("");
      var1.add("[SGVulkanite]");
      if (var0 == null) {
         var1.add(SGVulkanite.config().enabled ? "no world" : "off");
      } else {
         var1.addAll(var0.debugLines());
      }

      if (ChUJOBkqqg.enabled) {
         Map var2 = ChUJOBkqqg.mqQRVQkdjy();
         StringBuilder var3 = new StringBuilder("lod gpu ms:");
         double var4 = 0.0;

         for (Entry var7 : var2.entrySet()) {
            var3.append(String.format(Locale.ROOT, " %s %.2f,", var7.getKey(), var7.getValue()));
            var4 += var7.getValue();
         }

         var1.add(var2.isEmpty() ? "lod gpu ms: (waiting)" : var3.append(String.format(Locale.ROOT, " total %.2f", var4)).toString());
      }

      String var8 = NvidiumSections.debug();
      if (!var8.isEmpty()) {
         var1.add(var8);
      }

      return var1;
   }
}
