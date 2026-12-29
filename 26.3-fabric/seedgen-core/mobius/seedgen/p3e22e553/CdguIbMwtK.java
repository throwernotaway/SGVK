package mobius.seedgen.p3e22e553;

import java.util.Arrays;
import java.util.function.IntBinaryOperator;
import net.minecraft.world.level.block.state.BlockState;

final class CdguIbMwtK implements CJxzxtYSLq.NmFRzfEnyz {
   static final boolean ENABLED = !"false".equals(System.getProperty("seedgen.tilelight"));
   private CJxzxtYSLq.NmFRzfEnyz fBMXCzKNem;
   private int fQXNtLEmnY;
   private int fVownmEMbh;
   private int fWZqPiYjYE;
   private int columns;
   private int height;
   private CuqBXpKLyW[] fSPKGLNaUv = new CuqBXpKLyW[0];
   private int[] foHQjQpohc = new int[0];
   private int[] fNgXrXMtRX = new int[0];
   private int count;
   private int[] fEoWTisRHX = new int[0];
   private int fuqTPLSPIP;
   private int fdcMWiBJBp;
   private int fyegWJrClW;
   private int fmpMcFuExa;
   private int frbTIzDHgz;
   private int frDMKOcAWv;
   private final CyzKOxcDvQ fuShzmfUxl = new CyzKOxcDvQ();
   private final CyzKOxcDvQ fMEorGxTzL = new CyzKOxcDvQ();
   private final CuqBXpKLyW ftfelhqlXC;
   private CdguIbMwtK.NvsMoeiquy fEoYqENvNq;
   private int border;
   private final int[] base = new int[1];
   private CdguIbMwtK.NmLDvGyVAz fZceapkfPR;
   private int fqspBpPQid;
   private int fmUgKgIcwT;
   private int[] fuUfBSyKuc = new int[0];
   private int[] fWrYaEQuMH = new int[0];
   private int froDGjmJbB;
   private int fvBtKTgMrU;
   private boolean fyoGTksYma;
   private int[] fzTxdPgMWV = new int[0];
   private int fOaCRkiZjA;
   private int[] ffxjfpYpGS = new int[0];
   private BlockState[] fWKFFOMhik = new BlockState[0];

   CdguIbMwtK(int var1) {
      this.height = var1;
      this.ftfelhqlXC = new CuqBXpKLyW(0, 15, var1);
   }

   CdguIbMwtK begin(CJxzxtYSLq.NmFRzfEnyz var1, int var2, int var3, int var4, int var5, CdguIbMwtK.NvsMoeiquy var6, CdguIbMwtK.NmLDvGyVAz var7) {
      this.fBMXCzKNem = var1;
      this.fEoYqENvNq = var6;
      this.fZceapkfPR = var7;
      this.fqspBpPQid = var7 != null && var5 < 15 ? (14 + var5 - 1) / var5 : 0;
      this.border = var6 != null && var5 < 15 ? (14 + var5 - 1) / var5 : 0;
      this.fQXNtLEmnY = var2;
      this.fVownmEMbh = var3;
      this.fWZqPiYjYE = var5;
      this.columns = Math.max(1, var4 / var5);
      this.count = 0;
      this.fuqTPLSPIP = 0;
      this.fdcMWiBJBp = Integer.MAX_VALUE;
      this.fyegWJrClW = Integer.MIN_VALUE;
      this.fmpMcFuExa = Integer.MAX_VALUE;
      this.frbTIzDHgz = Integer.MIN_VALUE;
      this.frDMKOcAWv = Integer.MAX_VALUE;
      this.fOaCRkiZjA = 0;
      return this;
   }

   @Override
   public boolean wantsChunk(int var1, int var2) {
      return this.fBMXCzKNem.wantsChunk(var1, var2);
   }

   @Override
   public void column(int var1, int var2, int var3, CuqBXpKLyW var4) {
      if (this.count == this.fSPKGLNaUv.length) {
         int var5 = Math.max(64, this.count * 2);
         this.fSPKGLNaUv = Arrays.copyOf(this.fSPKGLNaUv, var5);
         this.foHQjQpohc = Arrays.copyOf(this.foHQjQpohc, var5);
         this.fNgXrXMtRX = Arrays.copyOf(this.fNgXrXMtRX, var5);
      }

      CuqBXpKLyW var9 = this.fSPKGLNaUv[this.count];
      if (var9 == null) {
         this.fSPKGLNaUv[this.count] = var9 = new CuqBXpKLyW(0, 15, this.height);
      }

      var9.clear();

      for (int var6 = 0; var6 < var4.count(); var6++) {
         BlockState var7 = var4.state(var6);
         var9.mbpLCfUVPZ(var4.mUNhvbOtii(var6), var4.top(var6), var7, var4.mdFvDEYVkA(var6), var4.mQGtGiwAim(var6) >> 4, var4.mQGtGiwAim(var6) & 15);
         if (var7 != null && var7.getLightEmission() > 1) {
            this.fdcMWiBJBp = Math.min(this.fdcMWiBJBp, var4.mUNhvbOtii(var6));
            this.fyegWJrClW = Math.max(this.fyegWJrClW, var4.top(var6));
         }
      }

      int var10 = mFPNQGAvco(var9);
      int var11 = 0;

      for (int var8 = var9.count() - 1; var8 >= 0; var8--) {
         if (!mjjtXUemzm(var9.state(var8))) {
            var11 = var9.top(var8);
            break;
         }
      }

      this.frDMKOcAWv = Math.min(this.frDMKOcAWv, var11);

      for (int var12 = 0; var12 < var9.count() && var9.mUNhvbOtii(var12) < var10; var12++) {
         if (mjjtXUemzm(var9.state(var12))) {
            this.fmpMcFuExa = Math.min(this.fmpMcFuExa, var9.mUNhvbOtii(var12));
            this.frbTIzDHgz = Math.max(this.frbTIzDHgz, Math.min(var10, var9.top(var12)));
         }
      }

      this.foHQjQpohc[this.count] = var1;
      this.fNgXrXMtRX[this.count] = var2;
      this.count++;
   }

   private static boolean mjjtXUemzm(BlockState var0) {
      return var0 == null || var0.isAir();
   }

   private static int mFPNQGAvco(CuqBXpKLyW var0) {
      for (int var1 = var0.count() - 1; var1 >= 0; var1--) {
         BlockState var2 = var0.state(var1);
         if (!mjjtXUemzm(var2) && var2.getLightDampening() >= 15) {
            return var0.mUNhvbOtii(var1);
         }
      }

      return 0;
   }

   @Override
   public void chunkFinished(int var1, int var2) {
      if (this.fuqTPLSPIP * 3 + 3 > this.fEoWTisRHX.length) {
         this.fEoWTisRHX = Arrays.copyOf(this.fEoWTisRHX, Math.max(48, this.fEoWTisRHX.length * 2));
      }

      this.fEoWTisRHX[this.fuqTPLSPIP * 3] = var1;
      this.fEoWTisRHX[this.fuqTPLSPIP * 3 + 1] = var2;
      this.fEoWTisRHX[this.fuqTPLSPIP * 3 + 2] = this.count;
      this.fuqTPLSPIP++;
   }

   void finish() {
      if (this.border > 0) {
         this.mRHSmpMucK();
      }

      this.fmUgKgIcwT = 0;
      if (this.fEoYqENvNq != null && this.fWZqPiYjYE > 1) {
         this.mRnbdLRdqC();
      }

      boolean var1 = this.fdcMWiBJBp != Integer.MAX_VALUE;
      int var2 = 0;
      int var3 = 0;
      if (var1) {
         var2 = Math.max(0, this.fdcMWiBJBp - 15);
         var3 = Math.min(this.height, this.fyegWJrClW + 15) - var2;
         this.mgVxTUDHaj(var2, var3);
      }

      boolean var4 = this.fmpMcFuExa != Integer.MAX_VALUE;
      int var5 = this.frDMKOcAWv == Integer.MAX_VALUE ? 0 : this.frDMKOcAWv - 15;
      if (var4 && this.frbTIzDHgz <= var5) {
         var4 = false;
      }

      if (var4) {
         this.froDGjmJbB = Math.max(0, Math.max(this.fmpMcFuExa, var5) - 15);
         this.fvBtKTgMrU = Math.min(this.height, this.frbTIzDHgz + 15) - this.froDGjmJbB;
         this.miCYlLberF();
      }

      if (var4 && !var1) {
         var2 = this.froDGjmJbB;
         var3 = 0;
      }

      var1 |= var4;
      this.fyoGTksYma = var4;
      int var6 = 0;

      for (int var7 = 0; var7 < this.fuqTPLSPIP; var7++) {
         for (int var8 = this.fEoWTisRHX[var7 * 3 + 2]; var6 < var8; var6++) {
            this.fBMXCzKNem
               .column(this.foHQjQpohc[var6], this.fNgXrXMtRX[var6], this.fWZqPiYjYE, var1 ? this.mymGtAlfql(var6, var2, var3) : this.fSPKGLNaUv[var6]);
         }

         this.fBMXCzKNem.chunkFinished(this.fEoWTisRHX[var7 * 3], this.fEoWTisRHX[var7 * 3 + 1]);
      }

      while (var6 < this.count) {
         this.fBMXCzKNem
            .column(this.foHQjQpohc[var6], this.fNgXrXMtRX[var6], this.fWZqPiYjYE, var1 ? this.mymGtAlfql(var6, var2, var3) : this.fSPKGLNaUv[var6]);
         var6++;
      }

      this.fBMXCzKNem = null;
   }

   private int cell(int var1) {
      int var2 = Math.floorDiv(this.foHQjQpohc[var1] - this.fQXNtLEmnY, this.fWZqPiYjYE);
      int var3 = Math.floorDiv(this.fNgXrXMtRX[var1] - this.fVownmEMbh, this.fWZqPiYjYE);
      int var4 = this.columns + 2 * this.border;
      return var2 >= 0 && var3 >= 0 && var2 < this.columns && var3 < this.columns ? (var3 + this.border) * var4 + var2 + this.border : -1;
   }

   private void mRHSmpMucK() {
      int var1 = this.columns + 2 * this.border;
      this.fOaCRkiZjA = 0;
      if (this.fzTxdPgMWV.length < this.columns * this.columns) {
         this.fzTxdPgMWV = new int[this.columns * this.columns];
      }

      Arrays.fill(this.fzTxdPgMWV, 0, this.columns * this.columns, -1);

      for (int var2 = 0; var2 < this.count; var2++) {
         int var3 = Math.floorDiv(this.foHQjQpohc[var2] - this.fQXNtLEmnY, this.fWZqPiYjYE);
         int var4 = Math.floorDiv(this.fNgXrXMtRX[var2] - this.fVownmEMbh, this.fWZqPiYjYE);
         CuqBXpKLyW var5 = this.fSPKGLNaUv[var2];
         if (var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns) {
            for (int var6 = var5.count() - 1; var6 >= 0; var6--) {
               if (!mjjtXUemzm(var5.state(var6))) {
                  this.fzTxdPgMWV[var4 * this.columns + var3] = var5.top(var6) - 1;
                  break;
               }
            }
         }
      }

      for (int var15 = 0; var15 < var1; var15++) {
         for (int var16 = 0; var16 < var1; var16++) {
            if (var16 >= this.border && var15 >= this.border && var16 < this.border + this.columns && var15 < this.border + this.columns) {
               var16 = this.border + this.columns - 1;
            } else {
               int var17 = this.fQXNtLEmnY + (var16 - this.border) * this.fWZqPiYjYE;
               int var18 = this.fVownmEMbh + (var15 - this.border) * this.fWZqPiYjYE;
               int var19 = this.fzTxdPgMWV[Math.clamp(var15 - this.border, 0, this.columns - 1) * this.columns
                  + Math.clamp(var16 - this.border, 0, this.columns - 1)];
               CmcpKDhWuF.NoMJdZqMJx var7 = this.fEoYqENvNq.at(var17, var18, var19 < 0 ? Integer.MIN_VALUE : var19, this.base);
               if (var7 != null) {
                  for (CmcpKDhWuF.NKsQsAJLgZ var11 : var7.spans()) {
                     BlockState var12 = var11.state();
                     if (var12 != null && !var12.isAir()) {
                        int var13 = this.base[0] + var11.bottom();
                        int var14 = this.base[0] + var11.top();
                        if (this.fOaCRkiZjA == this.fWKFFOMhik.length) {
                           this.fWKFFOMhik = Arrays.copyOf(this.fWKFFOMhik, Math.max(64, this.fWKFFOMhik.length * 2));
                           this.ffxjfpYpGS = Arrays.copyOf(this.ffxjfpYpGS, this.fWKFFOMhik.length * 3);
                        }

                        this.ffxjfpYpGS[this.fOaCRkiZjA * 3] = var15 * var1 + var16;
                        this.ffxjfpYpGS[this.fOaCRkiZjA * 3 + 1] = var13;
                        this.ffxjfpYpGS[this.fOaCRkiZjA * 3 + 2] = var14;
                        this.fWKFFOMhik[this.fOaCRkiZjA++] = var12;
                        if (var12.getLightEmission() > 1) {
                           this.fdcMWiBJBp = Math.min(this.fdcMWiBJBp, var13);
                           this.fyegWJrClW = Math.max(this.fyegWJrClW, var14);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void mRnbdLRdqC() {
      int var1 = this.columns + 2 * this.border;
      if (this.border == 0 || this.fzTxdPgMWV.length < this.columns * this.columns) {
         if (this.fzTxdPgMWV.length < this.columns * this.columns) {
            this.fzTxdPgMWV = new int[this.columns * this.columns];
         }

         Arrays.fill(this.fzTxdPgMWV, 0, this.columns * this.columns, -1);

         for (int var2 = 0; var2 < this.count; var2++) {
            int var3 = Math.floorDiv(this.foHQjQpohc[var2] - this.fQXNtLEmnY, this.fWZqPiYjYE);
            int var4 = Math.floorDiv(this.fNgXrXMtRX[var2] - this.fVownmEMbh, this.fWZqPiYjYE);
            CuqBXpKLyW var5 = this.fSPKGLNaUv[var2];
            if (var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns) {
               for (int var6 = var5.count() - 1; var6 >= 0; var6--) {
                  if (!mjjtXUemzm(var5.state(var6))) {
                     this.fzTxdPgMWV[var4 * this.columns + var3] = var5.top(var6) - 1;
                     break;
                  }
               }
            }
         }
      }

      this.fEoYqENvNq.lights(this.fQXNtLEmnY, this.fVownmEMbh, this.columns * this.fWZqPiYjYE, (var1x, var2x) -> {
         int var3x = Math.clamp(Math.floorDiv(var1x - this.fQXNtLEmnY, this.fWZqPiYjYE), 0, this.columns - 1);
         int var4x = Math.clamp(Math.floorDiv(var2x - this.fVownmEMbh, this.fWZqPiYjYE), 0, this.columns - 1);
         int var5x = this.fzTxdPgMWV[var4x * this.columns + var3x];
         return var5x < 0 ? Integer.MIN_VALUE : var5x;
      }, (var2x, var3x, var4x, var5x, var6x) -> {
         int var7 = Math.floorDiv(var2x - this.fQXNtLEmnY, this.fWZqPiYjYE);
         int var8 = Math.floorDiv(var3x - this.fVownmEMbh, this.fWZqPiYjYE);
         if (var7 >= 0 && var8 >= 0 && var7 < this.columns && var8 < this.columns && var4x < var5x) {
            if (this.fmUgKgIcwT == this.fWrYaEQuMH.length) {
               this.fWrYaEQuMH = Arrays.copyOf(this.fWrYaEQuMH, Math.max(64, this.fWrYaEQuMH.length * 2));
               this.fuUfBSyKuc = Arrays.copyOf(this.fuUfBSyKuc, this.fWrYaEQuMH.length * 3);
            }

            this.fuUfBSyKuc[this.fmUgKgIcwT * 3] = (var8 + this.border) * var1 + var7 + this.border;
            this.fuUfBSyKuc[this.fmUgKgIcwT * 3 + 1] = var4x;
            this.fuUfBSyKuc[this.fmUgKgIcwT * 3 + 2] = var5x;
            this.fWrYaEQuMH[this.fmUgKgIcwT++] = var6x.getLightEmission();
            this.fdcMWiBJBp = Math.min(this.fdcMWiBJBp, var4x);
            this.fyegWJrClW = Math.max(this.fyegWJrClW, var5x);
         }
      });
   }

   private void miCYlLberF() {
      CyzKOxcDvQ var1 = this.fMEorGxTzL;
      int var2 = this.froDGjmJbB;
      int var3 = this.fvBtKTgMrU;
      int var4 = this.fqspBpPQid;
      int var5 = this.columns + 2 * var4;
      var1.reset(var5, var3);

      for (int var6 = 0; var6 < var5 && var4 > 0; var6++) {
         for (int var7 = 0; var7 < var5; var7++) {
            if (var7 >= var4 && var6 >= var4 && var7 < var4 + this.columns && var6 < var4 + this.columns) {
               var7 = var4 + this.columns - 1;
            } else {
               int var8 = this.fZceapkfPR.openFrom(this.fQXNtLEmnY + (var7 - var4) * this.fWZqPiYjYE, this.fVownmEMbh + (var6 - var4) * this.fWZqPiYjYE);
               int var9 = var6 * var5 + var7;

               for (int var10 = var2; var10 < var2 + var3; var10++) {
                  var1.mYPGxaFWSn(var9, var10 - var2, var10 >= var8 ? 0 : 15, var10 >= var8 ? 15 : 0);
               }
            }
         }
      }

      for (int var16 = 0; var16 < this.count; var16++) {
         int var17 = Math.floorDiv(this.foHQjQpohc[var16] - this.fQXNtLEmnY, this.fWZqPiYjYE);
         int var18 = Math.floorDiv(this.fNgXrXMtRX[var16] - this.fVownmEMbh, this.fWZqPiYjYE);
         if (var17 >= 0 && var18 >= 0 && var17 < this.columns && var18 < this.columns) {
            int var19 = (var18 + var4) * var5 + var17 + var4;
            CuqBXpKLyW var20 = this.fSPKGLNaUv[var16];
            int var11 = mFPNQGAvco(var20);

            for (int var12 = 0; var12 < var20.count(); var12++) {
               BlockState var13 = var20.state(var12);
               int var14 = mjjtXUemzm(var13) ? 0 : var13.getLightDampening();

               for (int var15 = Math.max(var2, var20.mUNhvbOtii(var12)); var15 < Math.min(var2 + var3, var20.top(var12)); var15++) {
                  var1.mYPGxaFWSn(var19, var15 - var2, var14, var15 >= var11 && var14 < 15 ? 15 : 0);
               }
            }

            for (int var21 = Math.max(var2, var20.count() == 0 ? 0 : var20.top(var20.count() - 1)); var21 < var2 + var3; var21++) {
               var1.mYPGxaFWSn(var19, var21 - var2, 0, 15);
            }
         }
      }

      var1.muwnoalpts(this.fWZqPiYjYE);
   }

   private void mgVxTUDHaj(int var1, int var2) {
      CyzKOxcDvQ var3 = this.fuShzmfUxl;
      var3.reset(this.columns + 2 * this.border, var2);

      for (int var4 = 0; var4 < this.fmUgKgIcwT; var4++) {
         for (int var5 = Math.max(var1, this.fuUfBSyKuc[var4 * 3 + 1]); var5 < Math.min(var1 + var2, this.fuUfBSyKuc[var4 * 3 + 2]); var5++) {
            var3.mYPGxaFWSn(this.fuUfBSyKuc[var4 * 3], var5 - var1, 0, this.fWrYaEQuMH[var4]);
         }
      }

      for (int var12 = 0; var12 < this.fOaCRkiZjA; var12++) {
         BlockState var14 = this.fWKFFOMhik[var12];

         for (int var6 = Math.max(var1, this.ffxjfpYpGS[var12 * 3 + 1]); var6 < Math.min(var1 + var2, this.ffxjfpYpGS[var12 * 3 + 2]); var6++) {
            var3.mYPGxaFWSn(this.ffxjfpYpGS[var12 * 3], var6 - var1, var14.getLightDampening(), var14.getLightEmission());
         }
      }

      for (int var13 = 0; var13 < this.count; var13++) {
         int var15 = this.cell(var13);
         if (var15 >= 0) {
            CuqBXpKLyW var16 = this.fSPKGLNaUv[var13];

            for (int var7 = 0; var7 < var16.count(); var7++) {
               BlockState var8 = var16.state(var7);
               if (var8 != null && !var8.isAir()) {
                  int var9 = var8.getLightDampening();
                  int var10 = var8.getLightEmission();
                  if (var9 != 0 || var10 != 0) {
                     for (int var11 = Math.max(var1, var16.mUNhvbOtii(var7)); var11 < Math.min(var1 + var2, var16.top(var7)); var11++) {
                        var3.mYPGxaFWSn(var15, var11 - var1, var9, var10);
                     }
                  }
               }
            }
         }
      }

      var3.muwnoalpts(this.fWZqPiYjYE);
   }

   private CuqBXpKLyW mymGtAlfql(int var1, int var2, int var3) {
      int var4 = this.cell(var1);
      CuqBXpKLyW var5 = this.fSPKGLNaUv[var1];
      if (var4 < 0) {
         return var5;
      }

      int var6 = -1;
      int var7 = 0;
      if (this.fyoGTksYma) {
         var6 = (Math.floorDiv(this.fNgXrXMtRX[var1] - this.fVownmEMbh, this.fWZqPiYjYE) + this.fqspBpPQid) * (this.columns + 2 * this.fqspBpPQid)
            + Math.floorDiv(this.foHQjQpohc[var1] - this.fQXNtLEmnY, this.fWZqPiYjYE)
            + this.fqspBpPQid;
         var7 = mFPNQGAvco(var5);
      }

      CuqBXpKLyW var8 = this.ftfelhqlXC;
      var8.clear();
      int var9 = var3 > 0 ? var2 : Integer.MAX_VALUE;
      int var10 = var3 > 0 ? var2 + var3 : Integer.MIN_VALUE;
      if (var6 >= 0) {
         var9 = Math.min(var9, this.froDGjmJbB);
         var10 = Math.max(var10, Math.min(var7, this.froDGjmJbB + this.fvBtKTgMrU));
      }

      for (int var11 = 0; var11 < var5.count(); var11++) {
         int var12 = var5.mUNhvbOtii(var11);
         int var13 = var5.top(var11);
         int var14 = var5.mQGtGiwAim(var11);
         BlockState var15 = var5.state(var11);
         if (var13 > var9 && var12 < var10) {
            if (var12 < var9) {
               var8.mbpLCfUVPZ(var12, var9, var15, var5.mdFvDEYVkA(var11), var14 >> 4, var14 & 15);
            }

            int var16 = Math.max(var12, var9);
            int var17 = Math.min(var13, var10);

            while (var16 < var17) {
               int var18 = this.mFfFdQzDjN(var4, var15, var14, var16, var2, var3);
               int var19 = this.mXMPKXxMcR(var6, var15, var14, var16, var7);
               int var20 = var16 + 1;

               while (
                  var20 < var17 && this.mFfFdQzDjN(var4, var15, var14, var20, var2, var3) == var18 && this.mXMPKXxMcR(var6, var15, var14, var20, var7) == var19
               ) {
                  var20++;
               }

               var8.mbpLCfUVPZ(var16, var20, var15, var5.mdFvDEYVkA(var11), var18, var19);
               var16 = var20;
            }

            if (var13 > var10) {
               var8.mbpLCfUVPZ(var10, var13, var15, var5.mdFvDEYVkA(var11), var14 >> 4, var14 & 15);
            }
         } else {
            var8.mbpLCfUVPZ(var12, var13, var15, var5.mdFvDEYVkA(var11), var14 >> 4, var14 & 15);
         }
      }

      return var8;
   }

   private int mFfFdQzDjN(int var1, BlockState var2, int var3, int var4, int var5, int var6) {
      return var4 >= var5 && var4 < var5 + var6 ? Math.max(var3 >> 4, mXEVJVdlCI(var2, this.fuShzmfUxl.mFObiUqsRd(var1, var4 - var5))) : var3 >> 4;
   }

   private int mXMPKXxMcR(int var1, BlockState var2, int var3, int var4, int var5) {
      return var1 >= 0 && var4 < var5 && mjjtXUemzm(var2) && var4 >= this.froDGjmJbB && var4 < this.froDGjmJbB + this.fvBtKTgMrU
         ? this.fMEorGxTzL.mFObiUqsRd(var1, var4 - this.froDGjmJbB)
         : var3 & 15;
   }

   private static int mXEVJVdlCI(BlockState var0, int var1) {
      if (var0 != null && !var0.isAir()) {
         int var2 = var0.getLightEmission();
         return var0.getLightDampening() >= 15 ? var2 : Math.max(var2, var1);
      } else {
         return var1;
      }
   }

   interface NmLDvGyVAz {
      int openFrom(int var1, int var2);
   }

   interface NvsMoeiquy {
      CmcpKDhWuF.NoMJdZqMJx at(int var1, int var2, int var3, int[] var4);

      void lights(int var1, int var2, int var3, IntBinaryOperator var4, CShmMBuESA.NNYFznfxwX var5);
   }
}
