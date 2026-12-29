package mobius.seedgen.p3e22e553;

import java.util.Arrays;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CuqBXpKLyW {
   private static final int fwSsNdWwKg = 32;
   private final int fdJvzxDYUC;
   private final int fPkSuVKMZp;
   private final int ceiling;
   private int[] fVfavCWXaz = new int[32];
   private int[] fFiCEOejqO = new int[32];
   private BlockState[] fmJLQTyCoV = new BlockState[32];
   private Holder<Biome>[] biomes = mnTrcAANSY(32);
   private byte[] fFJgTFiDKO = new byte[32];
   private int count;
   private int[] fPMMKHrPQL = new int[0];
   private int[] fxLtcKRqQA = new int[0];
   private BlockState[] fhVfVfhzjy = new BlockState[0];
   private Holder<Biome>[] fCqfDfdyfh = mnTrcAANSY(0);
   private byte[] fLEzYHOjnX = new byte[0];

   public CuqBXpKLyW(int var1, int var2, int var3) {
      this.fdJvzxDYUC = var1;
      this.fPkSuVKMZp = var2;
      this.ceiling = var3;
   }

   public void mBzFguPWIq(int var1, int var2, BlockState var3, Holder<Biome> var4) {
      this.mbpLCfUVPZ(var1, var2, var3, var4, this.fdJvzxDYUC, this.fPkSuVKMZp);
   }

   public void miGelfblBT(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5) {
      this.mbpLCfUVPZ(var1, var2, var3, var4, this.fdJvzxDYUC, var5);
   }

   public void mbpLCfUVPZ(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5, int var6) {
      if (var2 > this.ceiling) {
         var2 = this.ceiling;
      }

      if (var2 <= var1) {
         if (var2 < var1 && var1 < this.ceiling) {
            throw new IllegalStateException("SGVulkanite built an inverted span [" + var1 + ", " + var2 + ")");
         }
      } else {
         byte var7 = (byte)(var5 << 4 | var6);
         int var8 = this.count - 1;
         if (var8 >= 0 && this.fFiCEOejqO[var8] == var1 && this.fmJLQTyCoV[var8] == var3 && this.biomes[var8] == var4 && this.fFJgTFiDKO[var8] == var7) {
            this.fFiCEOejqO[var8] = var2;
         } else {
            if (this.count == this.fVfavCWXaz.length) {
               this.mZKsvkcmIg();
            }

            this.fVfavCWXaz[this.count] = var1;
            this.fFiCEOejqO[this.count] = var2;
            this.fmJLQTyCoV[this.count] = var3;
            this.biomes[this.count] = var4;
            this.fFJgTFiDKO[this.count] = var7;
            this.count++;
         }
      }
   }

   public void meuIcZpRcN(BlockState var1) {
      if (this.count > 0) {
         this.fmJLQTyCoV[this.count - 1] = var1;
      }
   }

   public void mgPCeoARtY(int var1, BlockState var2) {
      for (int var3 = 0; var3 < this.count; var3++) {
         if (var1 >= this.fVfavCWXaz[var3] && var1 < this.fFiCEOejqO[var3]) {
            if (this.fmJLQTyCoV[var3] == var2) {
               return;
            }

            int var4 = var1 - this.fVfavCWXaz[var3];
            int var5 = this.fFiCEOejqO[var3] - var1 - 1;
            int var6 = (var4 > 0 ? 1 : 0) + (var5 > 0 ? 1 : 0);

            while (this.count + var6 > this.fVfavCWXaz.length) {
               this.mZKsvkcmIg();
            }

            System.arraycopy(this.fVfavCWXaz, var3 + 1, this.fVfavCWXaz, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fFiCEOejqO, var3 + 1, this.fFiCEOejqO, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fmJLQTyCoV, var3 + 1, this.fmJLQTyCoV, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.biomes, var3 + 1, this.biomes, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fFJgTFiDKO, var3 + 1, this.fFJgTFiDKO, var3 + 1 + var6, this.count - var3 - 1);
            BlockState var7 = this.fmJLQTyCoV[var3];
            int var8 = this.fFiCEOejqO[var3];
            int var9 = var3;
            if (var4 > 0) {
               this.fFiCEOejqO[var9] = var1;
               this.biomes[++var9] = this.biomes[var3];
               this.fFJgTFiDKO[var9] = this.fFJgTFiDKO[var3];
            }

            this.fVfavCWXaz[var9] = var1;
            this.fFiCEOejqO[var9] = var1 + 1;
            this.fmJLQTyCoV[var9] = var2;
            if (var5 > 0) {
               this.fVfavCWXaz[var9 + 1] = var1 + 1;
               this.fFiCEOejqO[var9 + 1] = var8;
               this.fmJLQTyCoV[var9 + 1] = var7;
               this.biomes[var9 + 1] = this.biomes[var3];
               this.fFJgTFiDKO[var9 + 1] = this.fFJgTFiDKO[var3];
            }

            this.count += var6;
            return;
         }
      }
   }

   public void myhRWmbBTf(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5, int var6) {
      if (var2 > this.ceiling) {
         var2 = this.ceiling;
      }

      if (var2 > var1) {
         int var7 = this.count;
         if (this.fPMMKHrPQL.length < var7) {
            int var8 = Math.max(var7, this.fVfavCWXaz.length);
            this.fPMMKHrPQL = new int[var8];
            this.fxLtcKRqQA = new int[var8];
            this.fhVfVfhzjy = new BlockState[var8];
            this.fCqfDfdyfh = mnTrcAANSY(var8);
            this.fLEzYHOjnX = new byte[var8];
         }

         System.arraycopy(this.fVfavCWXaz, 0, this.fPMMKHrPQL, 0, var7);
         System.arraycopy(this.fFiCEOejqO, 0, this.fxLtcKRqQA, 0, var7);
         System.arraycopy(this.fmJLQTyCoV, 0, this.fhVfVfhzjy, 0, var7);
         System.arraycopy(this.biomes, 0, this.fCqfDfdyfh, 0, var7);
         System.arraycopy(this.fFJgTFiDKO, 0, this.fLEzYHOjnX, 0, var7);
         this.count = 0;
         boolean var15 = false;

         for (int var9 = 0; var9 < var7; var9++) {
            int var10 = this.fPMMKHrPQL[var9];
            int var11 = this.fxLtcKRqQA[var9];
            int var12 = this.fLEzYHOjnX[var9] & 255;
            BlockState var13 = this.fhVfVfhzjy[var9];
            Holder var14 = this.fCqfDfdyfh[var9];
            if (!var15 && var10 >= var2) {
               this.mbpLCfUVPZ(var1, var2, var3, var4, var5, var6);
               var15 = true;
            }

            if (var11 > var1 && var10 < var2) {
               if (var10 < var1) {
                  this.mbpLCfUVPZ(var10, var1, var13, var14, var12 >> 4, var12 & 15);
               }

               if (!var15) {
                  this.mbpLCfUVPZ(var1, var2, var3, var4, var5, var6);
                  var15 = true;
               }

               if (var11 > var2) {
                  this.mbpLCfUVPZ(var2, var11, var13, var14, var12 >> 4, var12 & 15);
               }
            } else {
               this.mbpLCfUVPZ(var10, var11, var13, var14, var12 >> 4, var12 & 15);
            }
         }

         if (!var15) {
            this.mbpLCfUVPZ(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   public void mequLVdSuX(int var1) {
      while (this.count > 0 && this.fVfavCWXaz[this.count - 1] >= var1) {
         this.count--;
      }

      if (this.count > 0 && this.fFiCEOejqO[this.count - 1] > var1) {
         this.fFiCEOejqO[this.count - 1] = var1;
      }
   }

   public void clear() {
      this.count = 0;
   }

   public int count() {
      return this.count;
   }

   public int mUNhvbOtii(int var1) {
      return this.fVfavCWXaz[var1];
   }

   public int top(int var1) {
      return this.fFiCEOejqO[var1];
   }

   public BlockState state(int var1) {
      return this.fmJLQTyCoV[var1];
   }

   public Holder<Biome> mdFvDEYVkA(int var1) {
      return this.biomes[var1];
   }

   public int mQGtGiwAim(int var1) {
      return this.fFJgTFiDKO[var1] & 0xFF;
   }

   private void mZKsvkcmIg() {
      int var1 = this.fVfavCWXaz.length * 2;
      this.fVfavCWXaz = Arrays.copyOf(this.fVfavCWXaz, var1);
      this.fFiCEOejqO = Arrays.copyOf(this.fFiCEOejqO, var1);
      this.fmJLQTyCoV = Arrays.copyOf(this.fmJLQTyCoV, var1);
      this.biomes = Arrays.copyOf(this.biomes, var1);
      this.fFJgTFiDKO = Arrays.copyOf(this.fFJgTFiDKO, var1);
   }

   private static Holder<Biome>[] mnTrcAANSY(int var0) {
      return new Holder[var0];
   }
}
