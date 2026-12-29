package mobius.seedgen.paf941fad;

import java.lang.reflect.Field;
import java.lang.reflect.RecordComponent;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NoiseStack;

public final class CzTYFtkXNe {
   private static final Field fmNQsRzuuw = mxciaRuOVq();
   private final Noise noise;
   private final String name;
   private final Noise[] layers;
   private final double[] frequency;
   private final float[] amplitude;
   private final double min;
   private final double max;

   public CzTYFtkXNe(Noise var1, String var2) {
      this.noise = var1;
      this.name = var2;
      this.min = var1.range().min();
      this.max = var1.range().max();
      Object[] var3 = mIvPJHfnuj(var1);
      if (var3 == null) {
         this.layers = null;
         this.frequency = null;
         this.amplitude = null;
      } else {
         this.layers = new Noise[var3.length];
         this.frequency = new double[var3.length];
         this.amplitude = new float[var3.length];

         try {
            for (int var4 = 0; var4 < var3.length; var4++) {
               RecordComponent[] var5 = var3[var4].getClass().getRecordComponents();

               for (RecordComponent var9 : var5) {
                  var9.getAccessor().setAccessible(true);
                  Object var10 = var9.getAccessor().invoke(var3[var4]);
                  switch (var9.getName()) {
                     case "noise":
                        this.layers[var4] = (Noise)var10;
                        break;
                     case "frequency":
                        this.frequency[var4] = (Double)var10;
                        break;
                     case "amplitude":
                        this.amplitude[var4] = (Float)var10;
                  }
               }
            }
         } catch (ReflectiveOperationException var13) {
            throw new IllegalStateException("cannot read the layers of " + var2, var13);
         }
      }
   }

   public Noise noise() {
      return this.noise;
   }

   public String name() {
      return this.name;
   }

   public double minValue() {
      return this.min;
   }

   public double maxValue() {
      return this.max;
   }

   public float point(double var1, double var3, double var5) {
      return this.noise.get(var1, var3, var5);
   }

   public float volume(int var1, int var2, int var3, double var4, double var6) {
      if (this.layers == null) {
         return this.noise.get(var1 * var4, var2 * var6, var3 * var4);
      }

      float var8 = 0.0F;

      for (int var9 = 0; var9 < this.layers.length; var9++) {
         double var10 = this.frequency[var9];
         double var12 = var4 * var10;
         var8 += this.amplitude[var9] * this.layers[var9].get(var1 * var12, var2 * (var6 * var10), var3 * var12);
      }

      return var8;
   }

   public Noise[] layers() {
      return this.layers;
   }

   public double frequency(int var1) {
      return this.frequency[var1];
   }

   public float amplitude(int var1) {
      return this.amplitude[var1];
   }

   public boolean volumeIsPoint(double var1, double var3) {
      if (this.layers == null) {
         return true;
      }

      for (double var8 : this.frequency) {
         if (!exact(var1, var8) || !exact(var3, var8)) {
            return false;
         }
      }

      return true;
   }

   private static boolean exact(double var0, double var2) {
      return var0 == 0.0 || mvjXJqbIYt(var0) || mvjXJqbIYt(var2);
   }

   private static boolean mvjXJqbIYt(double var0) {
      return var0 != 0.0 && Double.isFinite(var0) && (Double.doubleToRawLongBits(Math.abs(var0)) & 4503599627370495L) == 0L;
   }

   private static Object[] mIvPJHfnuj(Noise var0) {
      if (var0 instanceof NoiseStack && fmNQsRzuuw != null) {
         try {
            return (Object[])fmNQsRzuuw.get(var0);
         } catch (ReflectiveOperationException | RuntimeException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static Field mxciaRuOVq() {
      try {
         Field var0 = NoiseStack.class.getDeclaredField("layers");
         var0.setAccessible(true);
         return var0;
      } catch (ReflectiveOperationException | RuntimeException var1) {
         return null;
      }
   }

   @Override
   public String toString() {
      return this.name;
   }
}
