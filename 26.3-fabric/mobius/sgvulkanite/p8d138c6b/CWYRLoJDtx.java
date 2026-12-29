package mobius.sgvulkanite.p8d138c6b;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.NvidiumSections;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import mobius.sgvulkanite.p9b923859.CAAbNRWDTB;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

public final class CWYRLoJDtx implements DebugScreenEntry {
   public static final Identifier ID = Identifier.fromNamespaceAndPath("sgvulkanite", "lods");

   public void display(DebugScreenDisplayer var1, @Nullable Level var2, @Nullable LevelChunk var3, @Nullable LevelChunk var4) {
      CAAbNRWDTB var5 = SGVulkanite.session();
      ArrayList var6 = new ArrayList();
      var6.add("[SGVulkanite]");
      if (var5 == null) {
         var6.add(SGVulkanite.config().enabled ? "no world" : "off");
      } else {
         var6.addAll(var5.debugLines());
      }

      if (CWMLfxCjFb.enabled) {
         Map var7 = CWMLfxCjFb.lastFrame();
         StringBuilder var8 = new StringBuilder("lod gpu ms:");
         double var9 = 0.0;

         for (Entry var12 : var7.entrySet()) {
            var8.append(String.format(Locale.ROOT, " %s %.2f,", var12.getKey(), var12.getValue()));
            var9 += var12.getValue();
         }

         var6.add(var7.isEmpty() ? "lod gpu ms: (waiting)" : var8.append(String.format(Locale.ROOT, " total %.2f", var9)).toString());
      }

      String var13 = CtsUICnAEl.mftYHqrXmw();
      if (!var13.isEmpty()) {
         var6.add(var13);
      }

      String var14 = NvidiumSections.debug();
      if (!var14.isEmpty()) {
         var6.add(var14);
      }

      var1.addToGroup(ID, var6);
   }
}
