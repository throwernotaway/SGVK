package mobius.seedgen.p3e22e553;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

final class CmgiubucuR {
   private static Provider vanilla;
   private final Provider registries;
   private final DynamicOps<JsonElement> ops;
   private final Map<String, JsonElement> rules = new HashMap<>();
   private final Map<String, JsonElement> conditions = new HashMap<>();

   CmgiubucuR(Provider var1) {
      this.registries = var1;
      this.ops = var1.createSerializationContext(JsonOps.INSTANCE);
   }

   DynamicOps<JsonElement> ops() {
      return this.ops;
   }

   static JsonElement vanilla(ResourceKey<MaterialRule> var0) {
      try {
         synchronized (CmgiubucuR.class) {
            if (vanilla == null) {
               vanilla = VanillaRegistries.createWorldLookup();
            }
         }

         return new CmgiubucuR(vanilla).mYOhGYNhJT(var0.identifier().toString());
      } catch (RuntimeException var4) {
         SeedGenCore.LOGGER.warn("SGVK D0038 {}", var4.toString());
         return null;
      }
   }

   JsonElement rule(MaterialRule var1) {
      Optional var2 = MaterialRule.CODEC
         .encodeStart(this.ops, var1)
         .resultOrPartial(var0 -> SeedGenCore.LOGGER.warn("SGVulkanite could not read this worlds material rule: {}", var0));
      return var2.map(this::mWSbhPxSCz).orElse(null);
   }

   private JsonElement mYOhGYNhJT(String var1) {
      JsonElement var2 = this.rules.get(var1);
      if (var2 != null) {
         return var2;
      }

      Identifier var3 = Identifier.tryParse(var1);
      JsonElement var4 = var3 == null
         ? null
         : this.registries
            .lookupOrThrow(Registries.MATERIAL_RULE)
            .get(ResourceKey.create(Registries.MATERIAL_RULE, var3))
            .flatMap(var1x -> MaterialRule.DIRECT_CODEC.encodeStart(this.ops, (MaterialRule)var1x.value()).result())
            .map(this::mWSbhPxSCz)
            .orElse(null);
      if (var4 != null) {
         this.rules.put(var1, var4);
      }

      return var4;
   }

   private JsonElement mMHPQKnhEg(String var1) {
      JsonElement var2 = this.conditions.get(var1);
      if (var2 != null) {
         return var2;
      }

      Identifier var3 = Identifier.tryParse(var1);
      JsonElement var4 = var3 == null
         ? null
         : this.registries
            .lookupOrThrow(Registries.MATERIAL_CONDITION)
            .get(ResourceKey.create(Registries.MATERIAL_CONDITION, var3))
            .flatMap(var1x -> MaterialCondition.DIRECT_CODEC.encodeStart(this.ops, (MaterialCondition)var1x.value()).result())
            .map(this::mxtiPJmOul)
            .orElse(null);
      if (var4 != null) {
         this.conditions.put(var1, var4);
      }

      return var4;
   }

   private JsonElement mWSbhPxSCz(JsonElement var1) {
      if (var1 == null) {
         return null;
      }

      if (var1.isJsonPrimitive()) {
         return this.mYOhGYNhJT(var1.getAsString());
      }

      if (!var1.isJsonObject()) {
         return (JsonElement)var1;
      }

      JsonObject var2 = var1.getAsJsonObject().deepCopy();
      String var3 = var2.has("type") ? var2.get("type").getAsString() : "";
      switch (var3) {
         case "minecraft:sequence":
            JsonArray var11 = new JsonArray();
            JsonElement var8 = var2.get("sequence");
            if (var8 instanceof JsonArray) {
               for (JsonElement var9 : (JsonArray)var8) {
                  JsonElement var10 = this.mWSbhPxSCz(var9);
                  if (var10 != null) {
                     var11.add(var10);
                  }
               }
            }

            var2.add("sequence", var11);
            break;
         case "minecraft:condition":
            JsonElement var6 = this.mxtiPJmOul(var2.get("if_true"));
            JsonElement var7 = this.mWSbhPxSCz(var2.get("then_run"));
            if (var6 == null || var7 == null) {
               return null;
            }

            var2.add("if_true", var6);
            var2.add("then_run", var7);
      }

      return var2;
   }

   private JsonElement mxtiPJmOul(JsonElement var1) {
      if (var1 == null) {
         return null;
      }

      if (var1.isJsonPrimitive()) {
         return this.mMHPQKnhEg(var1.getAsString());
      }

      if (!var1.isJsonObject()) {
         return (JsonElement)var1;
      }

      JsonObject var2 = var1.getAsJsonObject().deepCopy();
      if ("minecraft:not".equals(var2.has("type") ? var2.get("type").getAsString() : "")) {
         JsonElement var3 = this.mxtiPJmOul(var2.get("invert"));
         if (var3 == null) {
            return null;
         }

         var2.add("invert", var3);
      }

      return var2;
   }
}
