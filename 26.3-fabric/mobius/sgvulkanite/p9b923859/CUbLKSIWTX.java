package mobius.sgvulkanite.p9b923859;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;

public final class CUbLKSIWTX {
   public static volatile boolean on;
   @Nullable
   public static volatile CUbLKSIWTX.Frame current;
   private static final Matrix4f fbOFPUxbBR = new Matrix4f();
   private static final Matrix4f fXxqGoMIRQ = new Matrix4f();
   private static double faJrKlhqky = Double.NaN;
   private static double fgoxsaouys;
   private static double fvOuGfRCTP;
   public static volatile boolean fcFhRqPyil;
   static final CUbLKSIWTX.NAJrenuRjy fGboNNWmio = new CUbLKSIWTX.NAJrenuRjy();
   public static final CUbLKSIWTX.NAJrenuRjy fBBZSqbxAh = new CUbLKSIWTX.NAJrenuRjy();

   public static void mGUXqcKEkf(CUbLKSIWTX.Frame var0, Matrix4fc var1) {
      fbOFPUxbBR.set(var0.view());
      fXxqGoMIRQ.set(var1);
      faJrKlhqky = var0.eye().x;
      fgoxsaouys = var0.eye().y;
      fvOuGfRCTP = var0.eye().z;
      fcFhRqPyil = true;
   }

   @Nullable
   public static Matrix4fc eyesCull(CUbLKSIWTX.Frame var0) {
      fcFhRqPyil = var0.eye().x == faJrKlhqky && var0.eye().y == fgoxsaouys && var0.eye().z == fvOuGfRCTP && fbOFPUxbBR.equals(var0.view(), 1.0E-5F);
      return fcFhRqPyil ? fXxqGoMIRQ : null;
   }

   public static boolean mBoOLvPnig(Minecraft var0) {
      return var0.getCameraEntity() == var0.player && var0.options.getCameraType().isFirstPerson();
   }

   private CUbLKSIWTX() {
   }

   @Nullable
   public static CUbLKSIWTX.NrPsFtSljL eyes() {
      Minecraft var0 = Minecraft.getInstance();
      return eyes(var0, var0.getDeltaTracker().getGameTimeDeltaPartialTick(true));
   }

   @Nullable
   public static CUbLKSIWTX.NrPsFtSljL eyes(Minecraft var0, float var1) {
      LocalPlayer var2 = var0.player;
      if (on && var2 != null) {
         Vec3 var3 = var2.getEyePosition(var1);
         float var4 = var2.getViewYRot(var1);
         float var5 = var2.getViewXRot(var1);
         Quaternionf var6 = new Quaternionf().rotationYXZ((float) Math.PI - var4 * (float) (Math.PI / 180.0), -var5 * (float) (Math.PI / 180.0), 0.0F);
         return new CUbLKSIWTX.NrPsFtSljL(var3, new Matrix4f().rotation(var6.conjugate(new Quaternionf())));
      } else {
         return null;
      }
   }

   @Nullable
   static CUbLKSIWTX.Frame of(Minecraft var0, Vec3 var1, Matrix4fc var2, Matrix4fc var3, Matrix4fc var4, float var5) {
      CUbLKSIWTX.NrPsFtSljL var6 = eyes(var0, var5);
      if (var6 == null) {
         return null;
      }

      Vec3 var7 = var6.pos();
      boolean var8 = var7.distanceToSqr(var1) > 0.0025000000000000005 || !var6.view().equals(var2, 0.001F);
      Matrix4f var9 = new Matrix4f(fGboNNWmio.msTiJylEgZ(!var8, var3)).mul(var6.view());
      return !var8
         ? new CUbLKSIWTX.Frame(var4, var1.x, var1.y, var1.z, false, var7, var6.view())
         : new CUbLKSIWTX.Frame(var9, var7.x, var7.y, var7.z, true, var7, var6.view());
   }

   public record Frame(Matrix4fc viewProjection, double x, double y, double z, boolean detached, Vec3 eye, Matrix4fc view) {
   }

   public static final class NAJrenuRjy {
      private final Matrix4f fZIPLVSVTB = new Matrix4f();
      private boolean known;

      public Matrix4fc msTiJylEgZ(boolean var1, Matrix4fc var2) {
         if (!var1 && this.known) {
            return this.fZIPLVSVTB;
         }

         this.fZIPLVSVTB.set(var2);
         this.known = true;
         return var2;
      }
   }

   public record NrPsFtSljL(Vec3 pos, Matrix4f view) {
   }
}
