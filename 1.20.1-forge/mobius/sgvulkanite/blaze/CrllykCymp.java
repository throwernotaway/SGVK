package mobius.sgvulkanite.blaze;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4fc;
import org.joml.Vector2fc;
import org.joml.Vector2ic;
import org.joml.Vector3fc;
import org.joml.Vector3ic;
import org.joml.Vector4fc;
import org.joml.Vector4ic;
import org.lwjgl.system.MemoryStack;

public final class CrllykCymp {
   private final ByteBuffer fZGbHyoiQZ;
   private final int start;

   private CrllykCymp(ByteBuffer var1) {
      this.fZGbHyoiQZ = var1.order(ByteOrder.nativeOrder());
      this.start = var1.position();
   }

   public static CrllykCymp mpRJQcrjjl(ByteBuffer var0) {
      return new CrllykCymp(var0);
   }

   public static CrllykCymp mFpbUhcPMi(MemoryStack var0, int var1) {
      return new CrllykCymp(var0.calloc(var1));
   }

   public ByteBuffer get() {
      return this.fZGbHyoiQZ.flip();
   }

   public CrllykCymp mlgITTLmzZ(int var1) {
      int var2 = this.fZGbHyoiQZ.position() - this.start;
      int var3 = (var2 + var1 - 1) / var1 * var1;

      for (int var4 = var2; var4 < var3; var4++) {
         this.fZGbHyoiQZ.put((byte)0);
      }

      return this;
   }

   public CrllykCymp mTnNDakqQe(float var1) {
      this.mlgITTLmzZ(4);
      this.fZGbHyoiQZ.putFloat(var1);
      return this;
   }

   public CrllykCymp mgGAyniKKo(int var1) {
      this.mlgITTLmzZ(4);
      this.fZGbHyoiQZ.putInt(var1);
      return this;
   }

   public CrllykCymp mAVGdaCwVx(float var1, float var2) {
      this.mlgITTLmzZ(8);
      this.fZGbHyoiQZ.putFloat(var1).putFloat(var2);
      return this;
   }

   public CrllykCymp mXyyjKtcAF(Vector2fc var1) {
      return this.mAVGdaCwVx(var1.x(), var1.y());
   }

   public CrllykCymp mxRHQhVajl(int var1, int var2) {
      this.mlgITTLmzZ(8);
      this.fZGbHyoiQZ.putInt(var1).putInt(var2);
      return this;
   }

   public CrllykCymp mzXLLGRfTc(Vector2ic var1) {
      return this.mxRHQhVajl(var1.x(), var1.y());
   }

   public CrllykCymp mLrAJTnXYb(float var1, float var2, float var3) {
      this.mlgITTLmzZ(16);
      this.fZGbHyoiQZ.putFloat(var1).putFloat(var2).putFloat(var3);
      return this;
   }

   public CrllykCymp mWPpNPyYUO(Vector3fc var1) {
      return this.mLrAJTnXYb(var1.x(), var1.y(), var1.z());
   }

   public CrllykCymp mvmnRMIECW(int var1, int var2, int var3) {
      this.mlgITTLmzZ(16);
      this.fZGbHyoiQZ.putInt(var1).putInt(var2).putInt(var3);
      return this;
   }

   public CrllykCymp mgrFHeqcTT(Vector3ic var1) {
      return this.mvmnRMIECW(var1.x(), var1.y(), var1.z());
   }

   public CrllykCymp mnbCXTbidV(float var1, float var2, float var3, float var4) {
      this.mlgITTLmzZ(16);
      this.fZGbHyoiQZ.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
      return this;
   }

   public CrllykCymp mtMgYZIhBa(Vector4fc var1) {
      return this.mnbCXTbidV(var1.x(), var1.y(), var1.z(), var1.w());
   }

   public CrllykCymp mTOYwUIuNg(int var1, int var2, int var3, int var4) {
      this.mlgITTLmzZ(16);
      this.fZGbHyoiQZ.putInt(var1).putInt(var2).putInt(var3).putInt(var4);
      return this;
   }

   public CrllykCymp mnhdCHKveQ(Vector4ic var1) {
      return this.mTOYwUIuNg(var1.x(), var1.y(), var1.z(), var1.w());
   }

   public CrllykCymp mYDWrBLCfY(Matrix4fc var1) {
      this.mlgITTLmzZ(16);
      var1.get(this.fZGbHyoiQZ.position(), this.fZGbHyoiQZ);
      this.fZGbHyoiQZ.position(this.fZGbHyoiQZ.position() + 64);
      return this;
   }
}
