package mobius.sgvulkanite.platform;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public final class Registration {
   private static final List<Registration.Entry<?>> WAITING = new CopyOnWriteArrayList<>();
   private static volatile boolean deferred;

   private Registration() {
   }

   public static void defer() {
      deferred = true;
   }

   public static <T> void add(Registry<T> var0, Identifier var1, Supplier<T> var2, Consumer<T> var3) {
      if (deferred) {
         WAITING.add(new Registration.Entry(var0, var1, var2, var3));
      } else {
         var3.accept(Registry.register(var0, var1, var2.get()));
      }
   }

   public static List<Registration.Entry<?>> waiting() {
      return WAITING;
   }

   public record Entry<T>(Registry<T> registry, Identifier id, Supplier<T> value, Consumer<T> done) {
      public void register(T var1) {
         this.done.accept((T)var1);
      }
   }
}
