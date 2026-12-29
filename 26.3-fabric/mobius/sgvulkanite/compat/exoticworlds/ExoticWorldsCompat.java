package mobius.sgvulkanite.compat.exoticworlds;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.Optional;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public final class ExoticWorldsCompat {
   private static final MethodHandle WITH_FOLD = find();

   private ExoticWorldsCompat() {
   }

   private static MethodHandle find() {
      try {
         Class var0 = Class.forName("com.exoticworlds.api.v1.gen.GenerationProbe");
         return MethodHandles.publicLookup().findStatic(var0, "withFold", MethodType.methodType(void.class, ServerLevel.class, Runnable.class));
      } catch (ReflectiveOperationException | LinkageError var1) {
         return null;
      }
   }

   public static boolean present() {
      return WITH_FOLD != null;
   }

   public static ExoticWorldsCompat.@Nullable Loop loop(ClientLevel var0, @Nullable ServerLevel var1) {
      if (WITH_FOLD != null && var0 != null) {
         try {
            Class var2 = Class.forName("com.exoticworlds.api.v1.ExoticWorldsClientApi");
            Object var3 = ((Optional)var2.getMethod("shapeOf", ClientLevel.class).invoke(null, var0)).orElse(null);
            if (var3 == null) {
               var3 = ((Optional)var2.getMethod("shapeOf", ResourceKey.class).invoke(null, var0.dimension())).orElse(null);
            }

            if (var3 == null && var1 != null) {
               var3 = ((Optional)Class.forName("com.exoticworlds.api.v1.ExoticWorldsApi").getMethod("shapeOf", Level.class).invoke(null, var1)).orElse(null);
            }

            if (var3 == null) {
               SGVulkanite.LOGGER.info("SGVK D0091 {}", var0.dimension().identifier());
               return null;
            }

            Class var4 = Class.forName("com.exoticworlds.api.v1.ToroidalShape");
            Method var5 = var4.getMethod("loops", Axis.class);
            Method var6 = var4.getMethod("minBlock", Axis.class);
            Method var7 = var4.getMethod("widthBlocks", Axis.class);
            Axis var8 = Axis.X;
            Axis var9 = Axis.Z;
            boolean var10 = (Boolean)var5.invoke(var3, var8);
            boolean var11 = (Boolean)var5.invoke(var3, var9);
            if (!var10 && !var11) {
               return null;
            }

            ExoticWorldsCompat.Loop var12 = new ExoticWorldsCompat.Loop(
               var10 ? (Integer)var6.invoke(var3, var8) : 0,
               var10 ? (Integer)var7.invoke(var3, var8) : 0,
               var11 ? (Integer)var6.invoke(var3, var9) : 0,
               var11 ? (Integer)var7.invoke(var3, var9) : 0
            );
            SGVulkanite.LOGGER.info("SGVK D0092 {}", var12);
            return var12;
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var13) {
            SGVulkanite.LOGGER.warn("SGVulkanite: Could not read the Exotic Worlds shape, LODs past its edge continue like in a normal world.", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Runnable bind(ServerLevel var0, Runnable var1) {
      return WITH_FOLD != null && var0 != null ? () -> {
         try {
            WITH_FOLD.invokeExact((ServerLevel)var0, (Runnable)var1);
         } catch (RuntimeException | Error var3) {
            throw var3;
         } catch (Throwable var4) {
            throw new RuntimeException(var4);
         }
      } : var1;
   }

   public record Loop(int minX, int widthX, int minZ, int widthZ) {
      public int foldX(int var1) {
         return this.widthX == 0 ? var1 : this.minX + Math.floorMod(var1 - this.minX, this.widthX);
      }

      public int foldZ(int var1) {
         return this.widthZ == 0 ? var1 : this.minZ + Math.floorMod(var1 - this.minZ, this.widthZ);
      }
   }
}
