package mobius.sgvulkanite.compat;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.core.SectionPos;

public final class NvidiumSections {
   public static volatile boolean enabled = !"false".equals(System.getProperty("sgvulkanite.nvidiumhide"));
   private static final MethodHandle HIDE;
   private static final MethodHandle SHOW;
   private static long hidden;
   private static long shown;
   private static final Long2IntOpenHashMap HIDDEN = new Long2IntOpenHashMap();
   private static int pass;
   private static long released;

   private NvidiumSections() {
   }

   public static boolean present() {
      return HIDE != null;
   }

   public static void hide(int var0, int var1, int var2) {
      if (HIDE != null) {
         if (!enabled) {
            show(var0, var1, var2);
         } else {
            HIDDEN.put(SectionPos.m_123209_(var0, var1, var2), pass);

            try {
               HIDE.invokeExact((int)var0, (int)var1, (int)var2);
               hidden++;
            } catch (Throwable var4) {
               fail(var4);
            }
         }
      }
   }

   public static void show(int var0, int var1, int var2) {
      if (SHOW != null) {
         HIDDEN.remove(SectionPos.m_123209_(var0, var1, var2));
         showRaw(var0, var1, var2);
      }
   }

   public static void newPass() {
      if (SHOW != null && !HIDDEN.isEmpty()) {
         int var0 = pass++;
         ObjectIterator var1 = HIDDEN.long2IntEntrySet().fastIterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            if (var2.getIntValue() < var0) {
               long var3 = var2.getLongKey();
               var1.remove();
               showRaw(SectionPos.m_123213_(var3), SectionPos.m_123225_(var3), SectionPos.m_123230_(var3));
               released++;
            }
         }
      } else {
         pass++;
      }
   }

   private static void showRaw(int var0, int var1, int var2) {
      try {
         SHOW.invokeExact((int)var0, (int)var1, (int)var2);
         shown++;
      } catch (Throwable var4) {
         fail(var4);
      }
   }

   public static String debug() {
      return HIDE == null
         ? ""
         : "nvidium hide "
            + (enabled ? "on" : "off")
            + ", calls hide "
            + hidden
            + " show "
            + shown
            + ", hidden now "
            + HIDDEN.size()
            + ", released "
            + released;
   }

   private static void fail(Throwable var0) {
      enabled = false;
      SGVulkanite.LOGGER.warn("Nvidium API call failed, the outer chunk ring is no longer hidden", var0);
   }

   static {
      MethodHandle var0 = null;
      MethodHandle var1 = null;

      try {
         Class var2 = Class.forName("me.cortex.nvidium.api0.NvidiumAPI");
         Object var3 = var2.getConstructor(String.class).newInstance("sgvulkanite");
         MethodType var4 = MethodType.methodType(void.class, int.class, int.class, int.class);
         var0 = MethodHandles.publicLookup().findVirtual(var2, "hideSection", var4).bindTo(var3);
         var1 = MethodHandles.publicLookup().findVirtual(var2, "showSection", var4).bindTo(var3);
         SGVulkanite.LOGGER.info("Nvidium found, the outer chunk ring is hidden through its API (-Dsgvulkanite.nvidiumhide=false turns this off)");
      } catch (ClassNotFoundException var5) {
      } catch (Throwable var6) {
         SGVulkanite.LOGGER.warn("Nvidium API not usable, the outer chunk ring stays visible", var6);
         var0 = null;
         var1 = null;
      }

      HIDE = var0;
      SHOW = var1;
   }
}
