package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CbtZMaEVcB {
   private static final int fEYuWvCIMB = 32;
   private final int fjyeBfdIjU;
   private final int fQwkuokdEw;
   private final int ceiling;
   private int[] fWKxFEANne = new int[32];
   private int[] fWbdlTqgLP = new int[32];
   private BlockState[] fynDEyUCyr = new BlockState[32];
   private Holder<Biome>[] biomes = moMZLroaBb(32);
   private byte[] fgSylrMCXV = new byte[32];
   private int count;
   private int[] fnIypHSKGw = new int[0];
   private int[] fNhpeKFIem = new int[0];
   private BlockState[] flImBNEXDC = new BlockState[0];
   private Holder<Biome>[] fhzlCsHsFZ = moMZLroaBb(0);
   private byte[] fCIKHTGlTc = new byte[0];

   public CbtZMaEVcB(int var1, int var2, int var3) {
      this.fjyeBfdIjU = var1;
      this.fQwkuokdEw = var2;
      this.ceiling = var3;
   }

   public void mIKjlzIxNE(int var1, int var2, BlockState var3, Holder<Biome> var4) {
      this.mbRjKpuDpv(var1, var2, var3, var4, this.fjyeBfdIjU, this.fQwkuokdEw);
   }

   public void mEURCnSIDV(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5) {
      this.mbRjKpuDpv(var1, var2, var3, var4, this.fjyeBfdIjU, var5);
   }

   public void mbRjKpuDpv(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5, int var6) {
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
         if (var8 >= 0 && this.fWbdlTqgLP[var8] == var1 && this.fynDEyUCyr[var8] == var3 && this.biomes[var8] == var4 && this.fgSylrMCXV[var8] == var7) {
            this.fWbdlTqgLP[var8] = var2;
         } else {
            if (this.count == this.fWKxFEANne.length) {
               this.mhYpfYKjix();
            }

            this.fWKxFEANne[this.count] = var1;
            this.fWbdlTqgLP[this.count] = var2;
            this.fynDEyUCyr[this.count] = var3;
            this.biomes[this.count] = var4;
            this.fgSylrMCXV[this.count] = var7;
            this.count++;
         }
      }
   }

   public void mkGwmryOvw(BlockState var1) {
      if (this.count > 0) {
         this.fynDEyUCyr[this.count - 1] = var1;
      }
   }

   public void mBhCzrWpRp(int var1, BlockState var2) {
      for (int var3 = 0; var3 < this.count; var3++) {
         if (var1 >= this.fWKxFEANne[var3] && var1 < this.fWbdlTqgLP[var3]) {
            if (this.fynDEyUCyr[var3] == var2) {
               return;
            }

            int var4 = var1 - this.fWKxFEANne[var3];
            int var5 = this.fWbdlTqgLP[var3] - var1 - 1;
            int var6 = (var4 > 0 ? 1 : 0) + (var5 > 0 ? 1 : 0);

            while (this.count + var6 > this.fWKxFEANne.length) {
               this.mhYpfYKjix();
            }

            System.arraycopy(this.fWKxFEANne, var3 + 1, this.fWKxFEANne, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fWbdlTqgLP, var3 + 1, this.fWbdlTqgLP, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fynDEyUCyr, var3 + 1, this.fynDEyUCyr, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.biomes, var3 + 1, this.biomes, var3 + 1 + var6, this.count - var3 - 1);
            System.arraycopy(this.fgSylrMCXV, var3 + 1, this.fgSylrMCXV, var3 + 1 + var6, this.count - var3 - 1);
            BlockState var7 = this.fynDEyUCyr[var3];
            int var8 = this.fWbdlTqgLP[var3];
            int var9 = var3;
            if (var4 > 0) {
               this.fWbdlTqgLP[var9] = var1;
               this.biomes[++var9] = this.biomes[var3];
               this.fgSylrMCXV[var9] = this.fgSylrMCXV[var3];
            }

            this.fWKxFEANne[var9] = var1;
            this.fWbdlTqgLP[var9] = var1 + 1;
            this.fynDEyUCyr[var9] = var2;
            if (var5 > 0) {
               this.fWKxFEANne[var9 + 1] = var1 + 1;
               this.fWbdlTqgLP[var9 + 1] = var8;
               this.fynDEyUCyr[var9 + 1] = var7;
               this.biomes[var9 + 1] = this.biomes[var3];
               this.fgSylrMCXV[var9 + 1] = this.fgSylrMCXV[var3];
            }

            this.count += var6;
            return;
         }
      }
   }

   public void mbIimHZSCn(int var1, int var2, BlockState var3, Holder<Biome> var4, int var5, int var6) {
      if (var2 > this.ceiling) {
         var2 = this.ceiling;
      }

      if (var2 > var1) {
         int var7 = this.count;
         if (this.fnIypHSKGw.length < var7) {
            int var8 = Math.max(var7, this.fWKxFEANne.length);
            this.fnIypHSKGw = new int[var8];
            this.fNhpeKFIem = new int[var8];
            this.flImBNEXDC = new BlockState[var8];
            this.fhzlCsHsFZ = moMZLroaBb(var8);
            this.fCIKHTGlTc = new byte[var8];
         }

         System.arraycopy(this.fWKxFEANne, 0, this.fnIypHSKGw, 0, var7);
         System.arraycopy(this.fWbdlTqgLP, 0, this.fNhpeKFIem, 0, var7);
         System.arraycopy(this.fynDEyUCyr, 0, this.flImBNEXDC, 0, var7);
         System.arraycopy(this.biomes, 0, this.fhzlCsHsFZ, 0, var7);
         System.arraycopy(this.fgSylrMCXV, 0, this.fCIKHTGlTc, 0, var7);
         this.count = 0;
         boolean var15 = false;

         for (int var9 = 0; var9 < var7; var9++) {
            int var10 = this.fnIypHSKGw[var9];
            int var11 = this.fNhpeKFIem[var9];
            int var12 = this.fCIKHTGlTc[var9] & 255;
            BlockState var13 = this.flImBNEXDC[var9];
            Holder var14 = this.fhzlCsHsFZ[var9];
            if (!var15 && var10 >= var2) {
               this.mbRjKpuDpv(var1, var2, var3, var4, var5, var6);
               var15 = true;
            }

            if (var11 > var1 && var10 < var2) {
               if (var10 < var1) {
                  this.mbRjKpuDpv(var10, var1, var13, var14, var12 >> 4, var12 & 15);
               }

               if (!var15) {
                  this.mbRjKpuDpv(var1, var2, var3, var4, var5, var6);
                  var15 = true;
               }

               if (var11 > var2) {
                  this.mbRjKpuDpv(var2, var11, var13, var14, var12 >> 4, var12 & 15);
               }
            } else {
               this.mbRjKpuDpv(var10, var11, var13, var14, var12 >> 4, var12 & 15);
            }
         }

         if (!var15) {
            this.mbRjKpuDpv(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   public void moaNYXrzoP(int var1) {
      while (this.count > 0 && this.fWKxFEANne[this.count - 1] >= var1) {
         this.count--;
      }

      if (this.count > 0 && this.fWbdlTqgLP[this.count - 1] > var1) {
         this.fWbdlTqgLP[this.count - 1] = var1;
      }
   }

   public void clear() {
      this.count = 0;
   }

   public int count() {
      return this.count;
   }

   public int maXKElgpKA(int var1) {
      return this.fWKxFEANne[var1];
   }

   public int top(int var1) {
      return this.fWbdlTqgLP[var1];
   }

   public BlockState state(int var1) {
      return this.fynDEyUCyr[var1];
   }

   public Holder<Biome> mRrcQXCDOe(int var1) {
      return this.biomes[var1];
   }

   public int mbifFCStvl(int var1) {
      return this.fgSylrMCXV[var1] & 0xFF;
   }

   private void mhYpfYKjix() {
      int var1 = this.fWKxFEANne.length * 2;
      this.fWKxFEANne = Arrays.copyOf(this.fWKxFEANne, var1);
      this.fWbdlTqgLP = Arrays.copyOf(this.fWbdlTqgLP, var1);
      this.fynDEyUCyr = Arrays.copyOf(this.fynDEyUCyr, var1);
      this.biomes = Arrays.copyOf(this.biomes, var1);
      this.fgSylrMCXV = Arrays.copyOf(this.fgSylrMCXV, var1);
   }

   private static Holder<Biome>[] moMZLroaBb(int var0) {
      return new Holder[var0];
   }
}
