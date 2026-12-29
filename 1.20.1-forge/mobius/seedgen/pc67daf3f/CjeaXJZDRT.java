package mobius.seedgen.pc67daf3f;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceRules.ConditionSource;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;

public final class CjeaXJZDRT {
   private static final String ferNhoBWiQ = "dev.worldgen.lithostitched.impl.worldgen.surface.rule.TransientMergedRule";

   private CjeaXJZDRT() {
   }

   public static RuleSource unwrap(RuleSource var0) {
      return mXtUKGWgnR(var0, 0);
   }

   private static RuleSource mXtUKGWgnR(RuleSource var0, int var1) {
      if (var0 != null && var1 <= 64) {
         try {
            if ("dev.worldgen.lithostitched.impl.worldgen.surface.rule.TransientMergedRule".equals(var0.getClass().getName())) {
               ArrayList var10 = new ArrayList();

               for (Object var14 : (List)mYOFLjHYbk(var0, "rules")) {
                  var10.add(mXtUKGWgnR((RuleSource)var14, var1 + 1));
               }

               return var10.size() == 1 ? (RuleSource)var10.get(0) : SurfaceRules.m_198272_(var10.toArray(RuleSource[]::new));
            }

            if (!var0.getClass().isRecord()) {
               return var0;
            }

            RecordComponent[] var2 = var0.getClass().getRecordComponents();
            if (var2.length == 1 && List.class.isAssignableFrom(var2[0].getType())) {
               ArrayList var11 = new ArrayList();
               boolean var13 = false;

               for (Object var6 : (List)value(var0, var2[0])) {
                  if (!(var6 instanceof RuleSource var7)) {
                     return var0;
                  }

                  RuleSource var8 = mXtUKGWgnR(var7, var1 + 1);
                  var13 |= var8 != var6;
                  var11.add(var8);
               }

               return var13 ? SurfaceRules.m_198272_(var11.toArray(RuleSource[]::new)) : var0;
            }

            if (var2.length == 2 && var2[0].getType() == ConditionSource.class && var2[1].getType() == RuleSource.class) {
               RuleSource var3 = (RuleSource)value(var0, var2[1]);
               RuleSource var4 = mXtUKGWgnR(var3, var1 + 1);
               return var4 != var3 ? SurfaceRules.m_189394_((ConditionSource)value(var0, var2[0]), var4) : var0;
            }
         } catch (ReflectiveOperationException | ClassCastException var9) {
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static Object mYOFLjHYbk(Object var0, String var1) throws ReflectiveOperationException {
      for (RecordComponent var5 : var0.getClass().getRecordComponents()) {
         if (var5.getName().equals(var1)) {
            return value(var0, var5);
         }
      }

      throw new NoSuchFieldException(var1);
   }

   private static Object value(Object var0, RecordComponent var1) throws ReflectiveOperationException {
      Method var2 = var1.getAccessor();
      if (var2 != null) {
         var2.setAccessible(true);
         return var2.invoke(var0);
      }

      RecordComponent[] var3 = var0.getClass().getRecordComponents();
      int var4 = Arrays.asList(var3).indexOf(var1);
      int var5 = 0;

      for (Field var9 : var0.getClass().getDeclaredFields()) {
         if (!Modifier.isStatic(var9.getModifiers()) && var5++ == var4) {
            var9.setAccessible(true);
            return var9.get(var0);
         }
      }

      throw new NoSuchFieldException(var1.getName());
   }
}
