package mobius.sgvulkanite.mixin;

import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.platform.Loader;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.mixin.extensibility.IMixinConfig;
import org.spongepowered.asm.mixin.extensibility.IMixinErrorHandler;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.extensibility.IMixinErrorHandler.ErrorAction;

public final class CompatMixins implements IMixinErrorHandler {
   private static final Set<String> FAILED = ConcurrentHashMap.newKeySet();
   private static boolean registered;

   public static synchronized void register() {
      if (!registered) {
         registered = true;
         Mixins.registerErrorHandlerClass(CompatMixins.class.getName());

         try {
            for (Entry var1 : CompatLink.check(CompatMixins.class.getClassLoader()).entrySet()) {
               FAILED.add((String)var1.getKey());
               LoggerFactory.getLogger("sgvulkanite")
                  .warn(
                     "sgvulkanite: {} compat off, the installed version lacks {} parts it needs: {}",
                     new Object[]{
                        var1.getKey(), ((List)var1.getValue()).size(), ((List)var1.getValue()).subList(0, Math.min(8, ((List)var1.getValue()).size()))
                     }
                  );
            }
         } catch (Throwable var2) {
            LoggerFactory.getLogger("sgvulkanite").warn("sgvulkanite: could not check the versions of other mods: {}", var2.toString());
         }
      }
   }

   public static boolean on(String var0, String var1) {
      return Loader.IT.isModLoaded(var1) && !FAILED.contains(var0);
   }

   public static boolean failed(String var0) {
      return FAILED.contains(var0);
   }

   public static Set<String> failures() {
      return Set.copyOf(FAILED);
   }

   private static String compatOf(IMixinConfig var0) {
      String var1 = var0.getName();
      if (var1.startsWith("sgvulkanite.") && var1.endsWith(".mixins.json") && var1.length() > "sgvulkanite.".length() + ".mixins.json".length()) {
         String var2 = var1.substring("sgvulkanite.".length(), var1.length() - ".mixins.json".length());
         return !var2.isEmpty() && !var2.equals("mixins") ? var2 : null;
      } else {
         return null;
      }
   }

   private static ErrorAction handle(IMixinInfo var0, String var1, Throwable var2, ErrorAction var3) {
      String var4 = compatOf(var0.getConfig());
      if (var4 == null) {
         return var3;
      }

      if (FAILED.add(var4)) {
         LoggerFactory.getLogger("sgvulkanite")
            .warn("sgvulkanite: {} compat off, the hook {} does not fit {}: {}", new Object[]{var4, var0.getName(), var1, var2.getMessage()});
      }

      return ErrorAction.WARN;
   }

   public ErrorAction onPrepareError(IMixinConfig var1, Throwable var2, IMixinInfo var3, ErrorAction var4) {
      return handle(var3, "its target", var2, var4);
   }

   public ErrorAction onApplyError(String var1, Throwable var2, IMixinInfo var3, ErrorAction var4) {
      return handle(var3, var1, var2, var4);
   }
}
