package mobius.sgvulkanite.pe5bbb577;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.jspecify.annotations.Nullable;

public final class CsKnTvPfUv {
   public static volatile boolean on;
   public static volatile CsKnTvPfUv.@Nullable NoxAZKPDvv current;
   private static final Matrix4f fgOcWzLskc = new Matrix4f();
   private static final Matrix4f fbQVyqTozz = new Matrix4f();
   private static double fGtzNLjfEp = Double.NaN;
   private static double fZeIoJsTcj;
   private static double fBOWptbKio;
   public static volatile boolean fViRMAqqHn;
   static final CsKnTvPfUv.Projection fQZMrxjgab = new CsKnTvPfUv.Projection();
   public static final CsKnTvPfUv.Projection fMNZMSnlzF = new CsKnTvPfUv.Projection();

   public static void mDFYhVTNtZ(CsKnTvPfUv.NoxAZKPDvv var0, Matrix4fc var1) {
      fgOcWzLskc.set(var0.view());
      fbQVyqTozz.set(var1);
      fGtzNLjfEp = var0.eye().f_82479_;
      fZeIoJsTcj = var0.eye().f_82480_;
      fBOWptbKio = var0.eye().f_82481_;
      fViRMAqqHn = true;
   }

   public static @Nullable Matrix4fc eyesCull(CsKnTvPfUv.NoxAZKPDvv var0) {
      fViRMAqqHn = var0.eye().f_82479_ == fGtzNLjfEp
         && var0.eye().f_82480_ == fZeIoJsTcj
         && var0.eye().f_82481_ == fBOWptbKio
         && fgOcWzLskc.equals(var0.view(), 1.0E-5F);
      return fViRMAqqHn ? fbQVyqTozz : null;
   }

   public static boolean mmXFPSxDLK(Minecraft var0) {
      return var0.m_91288_() == var0.f_91074_ && var0.f_91066_.m_92176_().m_90612_();
   }

   private CsKnTvPfUv() {
   }

   public static CsKnTvPfUv.@Nullable NWUtgxvWMS eyes() {
      Minecraft var0 = Minecraft.m_91087_();
      return eyes(var0, var0.m_91296_());
   }

   public static CsKnTvPfUv.@Nullable NWUtgxvWMS eyes(Minecraft var0, float var1) {
      LocalPlayer var2 = var0.f_91074_;
      if (on && var2 != null) {
         Vec3 var3 = var2.m_20299_(var1);
         float var4 = var2.m_5675_(var1);
         float var5 = var2.m_5686_(var1);
         Quaternionf var6 = new Quaternionf().rotationYXZ((float) Math.PI - var4 * (float) (Math.PI / 180.0), -var5 * (float) (Math.PI / 180.0), 0.0F);
         return new CsKnTvPfUv.NWUtgxvWMS(var3, new Matrix4f().rotation(var6.conjugate(new Quaternionf())));
      } else {
         return null;
      }
   }

   static CsKnTvPfUv.@Nullable NoxAZKPDvv of(Minecraft var0, Vec3 var1, Matrix4fc var2, Matrix4fc var3, Matrix4fc var4, float var5) {
      CsKnTvPfUv.NWUtgxvWMS var6 = eyes(var0, var5);
      if (var6 == null) {
         return null;
      }

      Vec3 var7 = var6.pos();
      boolean var8 = var7.m_82557_(var1) > 0.0025000000000000005 || !var6.view().equals(var2, 0.001F);
      Matrix4f var9 = new Matrix4f(fQZMrxjgab.mjZdrFlwQs(!var8, var3)).mul(var6.view());
      return !var8
         ? new CsKnTvPfUv.NoxAZKPDvv(var4, var1.f_82479_, var1.f_82480_, var1.f_82481_, false, var7, var6.view())
         : new CsKnTvPfUv.NoxAZKPDvv(var9, var7.f_82479_, var7.f_82480_, var7.f_82481_, true, var7, var6.view());
   }

   public record NWUtgxvWMS(Vec3 pos, Matrix4f view) {
   }

   public record NoxAZKPDvv(Matrix4fc viewProjection, double x, double y, double z, boolean detached, Vec3 eye, Matrix4fc view) {
   }

   public static final class Projection {
      private final Matrix4f fjnHasSFbe = new Matrix4f();
      private boolean known;

      public Matrix4fc mjZdrFlwQs(boolean var1, Matrix4fc var2) {
         if (!var1 && this.known) {
            return this.fjnHasSFbe;
         }

         this.fjnHasSFbe.set(var2);
         this.known = true;
         return var2;
      }
   }
}
