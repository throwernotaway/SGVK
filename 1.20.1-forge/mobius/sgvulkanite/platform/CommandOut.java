package mobius.sgvulkanite.platform;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public interface CommandOut {
   void sendFeedback(Component var1);

   void sendError(Component var1);

   Minecraft getClient();

   static LiteralArgumentBuilder<CommandOut> literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   static <T> RequiredArgumentBuilder<CommandOut, T> argument(String var0, ArgumentType<T> var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   static <S> LiteralArgumentBuilder<S> convert(LiteralCommandNode<CommandOut> var0, Function<S, CommandOut> var1) {
      return (LiteralArgumentBuilder<S>)copy(var0, var1, new IdentityHashMap<>());
   }

   private static <S> ArgumentBuilder<S, ?> copy(CommandNode<CommandOut> var0, Function<S, CommandOut> var1, Map<CommandNode<CommandOut>, CommandNode<S>> var2) {
      Object var3;
      if (var0 instanceof LiteralCommandNode var5) {
         var3 = LiteralArgumentBuilder.literal(var5.getLiteral());
      } else {
         if (!(var0 instanceof ArgumentCommandNode var4)) {
            throw new IllegalArgumentException("command node " + var0);
         }

         RequiredArgumentBuilder var6 = RequiredArgumentBuilder.argument(var4.getName(), var4.getType());
         SuggestionProvider var7 = var4.getCustomSuggestions();
         if (var7 != null) {
            var6.suggests((var2x, var3x) -> var7.getSuggestions(onOurs(var2x, var1), var3x));
         }

         var3 = var6;
      }

      Command var8 = var0.getCommand();
      if (var8 != null) {
         var3.executes(var2x -> var8.run(onOurs(var2x, var1)));
      }

      for (CommandNode var11 : var0.getChildren()) {
         var3.then(copy(var11, var1, var2));
      }

      if (var0.getRedirect() != null) {
         CommandNode var10 = (CommandNode)var2.get(var0.getRedirect());
         if (var10 != null) {
            var3.redirect(var10);
         }
      }

      return (ArgumentBuilder<S, ?>)var3;
   }

   private static <S> CommandContext<CommandOut> onOurs(CommandContext<S> var0, Function<S, CommandOut> var1) {
      return var0.copyFor(var1.apply(var0.getSource()));
   }
}
