package mobius.sgvulkanite.net.wire;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public interface StreamCodec<B, V> {
   void encode(B var1, V var2);

   V decode(B var1);

   static <B, V> StreamCodec<B, V> of(final BiConsumer<B, V> var0, final Function<B, V> var1) {
      return new StreamCodec<B, V>() {
         @Override
         public void encode(B var1x, V var2) {
            var0.accept(var1x, var2);
         }

         @Override
         public V decode(B var1x) {
            return (V)var1.apply(var1x);
         }
      };
   }

   static <B, V, A1> StreamCodec<B, V> composite(StreamCodec<? super B, A1> var0, Function<V, A1> var1, Function<A1, V> var2) {
      return of((var2x, var3) -> var0.encode(var2x, var1.apply(var3)), var2x -> (V)var2.apply(var0.decode(var2x)));
   }

   static <B, V, A1, A2> StreamCodec<B, V> composite(
      StreamCodec<? super B, A1> var0, Function<V, A1> var1, StreamCodec<? super B, A2> var2, Function<V, A2> var3, BiFunction<A1, A2, V> var4
   ) {
      return of((var4x, var5) -> {
         var0.encode(var4x, var1.apply(var5));
         var2.encode(var4x, var3.apply(var5));
      }, var3x -> (V)var4.apply(var0.decode(var3x), var2.decode(var3x)));
   }
}
