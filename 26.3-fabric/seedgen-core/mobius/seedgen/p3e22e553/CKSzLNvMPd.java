package mobius.seedgen.p3e22e553;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;

public final class CKSzLNvMPd implements RandomSource {
   private final RandomSource frDlAwzsSR;
   public final List<String> draws = new ArrayList<>();

   public CKSzLNvMPd(RandomSource var1) {
      this.frDlAwzsSR = var1;
   }

   private <T> T mWmklBXBoZ(String var1, T var2) {
      this.draws.add(var1 + "=" + var2);
      return (T)var2;
   }

   public void begin() {
      CPwPvXJpSu.CURRENT.set(this.draws);
   }

   public void end() {
      CPwPvXJpSu.CURRENT.remove();
   }

   public RandomSource fork() {
      return this.mWmklBXBoZ("fork", this.frDlAwzsSR.fork());
   }

   public PositionalRandomFactory forkPositional() {
      return this.mWmklBXBoZ("forkPositional", this.frDlAwzsSR.forkPositional());
   }

   public void setSeed(long var1) {
      this.mWmklBXBoZ("setSeed", var1);
      this.frDlAwzsSR.setSeed(var1);
   }

   public int nextInt() {
      return this.mWmklBXBoZ("int", this.frDlAwzsSR.nextInt());
   }

   public int nextInt(int var1) {
      return this.mWmklBXBoZ("int" + var1, this.frDlAwzsSR.nextInt(var1));
   }

   public int nextIntBetweenInclusive(int var1, int var2) {
      return this.mWmklBXBoZ("incl" + var1 + "_" + var2, this.frDlAwzsSR.nextIntBetweenInclusive(var1, var2));
   }

   public long nextLong() {
      return this.mWmklBXBoZ("long", this.frDlAwzsSR.nextLong());
   }

   public boolean nextBoolean() {
      return this.mWmklBXBoZ("bool", this.frDlAwzsSR.nextBoolean());
   }

   public float nextFloat() {
      return this.mWmklBXBoZ("float", this.frDlAwzsSR.nextFloat());
   }

   public double nextDouble() {
      return this.mWmklBXBoZ("double", this.frDlAwzsSR.nextDouble());
   }

   public double nextGaussian() {
      return this.mWmklBXBoZ("gauss", this.frDlAwzsSR.nextGaussian());
   }

   public double triangle(double var1, double var3) {
      return this.mWmklBXBoZ("tri", this.frDlAwzsSR.triangle(var1, var3));
   }

   public float triangle(float var1, float var2) {
      return this.mWmklBXBoZ("trif", this.frDlAwzsSR.triangle(var1, var2));
   }

   public void consumeCount(int var1) {
      this.mWmklBXBoZ("consume", var1);
      this.frDlAwzsSR.consumeCount(var1);
   }

   public int nextInt(int var1, int var2) {
      return this.mWmklBXBoZ("int" + var1 + "_" + var2, this.frDlAwzsSR.nextInt(var1, var2));
   }
}
