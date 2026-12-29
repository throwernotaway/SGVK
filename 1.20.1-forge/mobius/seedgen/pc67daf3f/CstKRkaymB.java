package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import java.util.function.IntBinaryOperator;
import mobius.seedgen.core.J17;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.state.BlockState;

final class CstKRkaymB implements COGRzFzblz.NZKBScwbjs {
   static final boolean ENABLED = !"false".equals(System.getProperty("seedgen.tilelight"));
   private COGRzFzblz.NZKBScwbjs fPOeVTkGbE;
   private int fkwoJlyzEw;
   private int fPHLrPGSSr;
   private int fUzvLFQxpM;
   private int columns;
   private int height;
   private CbtZMaEVcB[] fFPWFcUwDo = new CbtZMaEVcB[0];
   private int[] fGRGKxydOl = new int[0];
   private int[] fweQfLJmub = new int[0];
   private int count;
   private int[] finished = new int[0];
   private int ftSbpBItHq;
   private int fUAksLIyaB;
   private int fLeeEMDUkd;
   private int fZVrGyXEit;
   private int fGBJkTRyUF;
   private int fRVBApPvNW;
   private final CcfLINwsCh fWMMlTjGpu = new CcfLINwsCh();
   private final CcfLINwsCh fPRCBXXZFn = new CcfLINwsCh();
   private final CbtZMaEVcB fZCGvDycTE;
   private CstKRkaymB.NHFAixNgeo fdyPVYAppr;
   private int fjlDWoQrJB;
   private final int[] base = new int[1];
   private CstKRkaymB.NKbaciLZIe fooIxZSBhY;
   private int flXFZSlgGF;
   private int ftZasPdgxX;
   private int[] fzSrksLMkX = new int[0];
   private int[] fRTOZYlmdR = new int[0];
   private int fDAokikNvQ;
   private int feiuPesWCL;
   private boolean fXECYCNOeJ;
   private int[] fHzXloNciT = new int[0];
   private int fbOpqjijHC;
   private int[] fogKBvNpYT = new int[0];
   private BlockState[] fADkCVqkxq = new BlockState[0];

   CstKRkaymB(int var1) {
      this.height = var1;
      this.fZCGvDycTE = new CbtZMaEVcB(0, 15, var1);
   }

   CstKRkaymB begin(COGRzFzblz.NZKBScwbjs var1, int var2, int var3, int var4, int var5, CstKRkaymB.NHFAixNgeo var6, CstKRkaymB.NKbaciLZIe var7) {
      this.fPOeVTkGbE = var1;
      this.fdyPVYAppr = var6;
      this.fooIxZSBhY = var7;
      this.flXFZSlgGF = var7 != null && var5 < 15 ? (14 + var5 - 1) / var5 : 0;
      this.fjlDWoQrJB = var6 != null && var5 < 15 ? (14 + var5 - 1) / var5 : 0;
      this.fkwoJlyzEw = var2;
      this.fPHLrPGSSr = var3;
      this.fUzvLFQxpM = var5;
      this.columns = Math.max(1, var4 / var5);
      this.count = 0;
      this.ftSbpBItHq = 0;
      this.fUAksLIyaB = Integer.MAX_VALUE;
      this.fLeeEMDUkd = Integer.MIN_VALUE;
      this.fZVrGyXEit = Integer.MAX_VALUE;
      this.fGBJkTRyUF = Integer.MIN_VALUE;
      this.fRVBApPvNW = Integer.MAX_VALUE;
      this.fbOpqjijHC = 0;
      return this;
   }

   @Override
   public boolean wantsChunk(int var1, int var2) {
      return this.fPOeVTkGbE.wantsChunk(var1, var2);
   }

   @Override
   public void column(int var1, int var2, int var3, CbtZMaEVcB var4) {
      if (this.count == this.fFPWFcUwDo.length) {
         int var5 = Math.max(64, this.count * 2);
         this.fFPWFcUwDo = Arrays.copyOf(this.fFPWFcUwDo, var5);
         this.fGRGKxydOl = Arrays.copyOf(this.fGRGKxydOl, var5);
         this.fweQfLJmub = Arrays.copyOf(this.fweQfLJmub, var5);
      }

      CbtZMaEVcB var9 = this.fFPWFcUwDo[this.count];
      if (var9 == null) {
         this.fFPWFcUwDo[this.count] = var9 = new CbtZMaEVcB(0, 15, this.height);
      }

      var9.clear();

      for (int var6 = 0; var6 < var4.count(); var6++) {
         BlockState var7 = var4.state(var6);
         var9.mbRjKpuDpv(var4.maXKElgpKA(var6), var4.top(var6), var7, var4.mRrcQXCDOe(var6), var4.mbifFCStvl(var6) >> 4, var4.mbifFCStvl(var6) & 15);
         if (var7 != null && var7.m_60791_() > 1) {
            this.fUAksLIyaB = Math.min(this.fUAksLIyaB, var4.maXKElgpKA(var6));
            this.fLeeEMDUkd = Math.max(this.fLeeEMDUkd, var4.top(var6));
         }
      }

      int var10 = mlzehbcuBM(var9);
      int var11 = 0;

      for (int var8 = var9.count() - 1; var8 >= 0; var8--) {
         if (!mHvkNtxwYq(var9.state(var8))) {
            var11 = var9.top(var8);
            break;
         }
      }

      this.fRVBApPvNW = Math.min(this.fRVBApPvNW, var11);

      for (int var12 = 0; var12 < var9.count() && var9.maXKElgpKA(var12) < var10; var12++) {
         if (mHvkNtxwYq(var9.state(var12))) {
            this.fZVrGyXEit = Math.min(this.fZVrGyXEit, var9.maXKElgpKA(var12));
            this.fGBJkTRyUF = Math.max(this.fGBJkTRyUF, Math.min(var10, var9.top(var12)));
         }
      }

      this.fGRGKxydOl[this.count] = var1;
      this.fweQfLJmub[this.count] = var2;
      this.count++;
   }

   private static boolean mHvkNtxwYq(BlockState var0) {
      return var0 == null || var0.m_60795_();
   }

   private static int mlzehbcuBM(CbtZMaEVcB var0) {
      for (int var1 = var0.count() - 1; var1 >= 0; var1--) {
         BlockState var2 = var0.state(var1);
         if (!mHvkNtxwYq(var2) && var2.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) >= 15) {
            return var0.maXKElgpKA(var1);
         }
      }

      return 0;
   }

   @Override
   public void chunkFinished(int var1, int var2) {
      if (this.ftSbpBItHq * 3 + 3 > this.finished.length) {
         this.finished = Arrays.copyOf(this.finished, Math.max(48, this.finished.length * 2));
      }

      this.finished[this.ftSbpBItHq * 3] = var1;
      this.finished[this.ftSbpBItHq * 3 + 1] = var2;
      this.finished[this.ftSbpBItHq * 3 + 2] = this.count;
      this.ftSbpBItHq++;
   }

   void finish() {
      if (this.fjlDWoQrJB > 0) {
         this.meowatiKab();
      }

      this.ftZasPdgxX = 0;
      if (this.fdyPVYAppr != null && this.fUzvLFQxpM > 1) {
         this.mOTIQweHCS();
      }

      boolean var1 = this.fUAksLIyaB != Integer.MAX_VALUE;
      int var2 = 0;
      int var3 = 0;
      if (var1) {
         var2 = Math.max(0, this.fUAksLIyaB - 15);
         var3 = Math.min(this.height, this.fLeeEMDUkd + 15) - var2;
         this.mtSrKKkBih(var2, var3);
      }

      boolean var4 = this.fZVrGyXEit != Integer.MAX_VALUE;
      int var5 = this.fRVBApPvNW == Integer.MAX_VALUE ? 0 : this.fRVBApPvNW - 15;
      if (var4 && this.fGBJkTRyUF <= var5) {
         var4 = false;
      }

      if (var4) {
         this.fDAokikNvQ = Math.max(0, Math.max(this.fZVrGyXEit, var5) - 15);
         this.feiuPesWCL = Math.min(this.height, this.fGBJkTRyUF + 15) - this.fDAokikNvQ;
         this.mjbNXFkevk();
      }

      if (var4 && !var1) {
         var2 = this.fDAokikNvQ;
         var3 = 0;
      }

      var1 |= var4;
      this.fXECYCNOeJ = var4;
      int var6 = 0;

      for (int var7 = 0; var7 < this.ftSbpBItHq; var7++) {
         for (int var8 = this.finished[var7 * 3 + 2]; var6 < var8; var6++) {
            this.fPOeVTkGbE
               .column(this.fGRGKxydOl[var6], this.fweQfLJmub[var6], this.fUzvLFQxpM, var1 ? this.mEtKQvVely(var6, var2, var3) : this.fFPWFcUwDo[var6]);
         }

         this.fPOeVTkGbE.chunkFinished(this.finished[var7 * 3], this.finished[var7 * 3 + 1]);
      }

      while (var6 < this.count) {
         this.fPOeVTkGbE
            .column(this.fGRGKxydOl[var6], this.fweQfLJmub[var6], this.fUzvLFQxpM, var1 ? this.mEtKQvVely(var6, var2, var3) : this.fFPWFcUwDo[var6]);
         var6++;
      }

      this.fPOeVTkGbE = null;
   }

   private int cell(int var1) {
      int var2 = Math.floorDiv(this.fGRGKxydOl[var1] - this.fkwoJlyzEw, this.fUzvLFQxpM);
      int var3 = Math.floorDiv(this.fweQfLJmub[var1] - this.fPHLrPGSSr, this.fUzvLFQxpM);
      int var4 = this.columns + 2 * this.fjlDWoQrJB;
      return var2 >= 0 && var3 >= 0 && var2 < this.columns && var3 < this.columns ? (var3 + this.fjlDWoQrJB) * var4 + var2 + this.fjlDWoQrJB : -1;
   }

   private void meowatiKab() {
      int var1 = this.columns + 2 * this.fjlDWoQrJB;
      this.fbOpqjijHC = 0;
      if (this.fHzXloNciT.length < this.columns * this.columns) {
         this.fHzXloNciT = new int[this.columns * this.columns];
      }

      Arrays.fill(this.fHzXloNciT, 0, this.columns * this.columns, -1);

      for (int var2 = 0; var2 < this.count; var2++) {
         int var3 = Math.floorDiv(this.fGRGKxydOl[var2] - this.fkwoJlyzEw, this.fUzvLFQxpM);
         int var4 = Math.floorDiv(this.fweQfLJmub[var2] - this.fPHLrPGSSr, this.fUzvLFQxpM);
         CbtZMaEVcB var5 = this.fFPWFcUwDo[var2];
         if (var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns) {
            for (int var6 = var5.count() - 1; var6 >= 0; var6--) {
               if (!mHvkNtxwYq(var5.state(var6))) {
                  this.fHzXloNciT[var4 * this.columns + var3] = var5.top(var6) - 1;
                  break;
               }
            }
         }
      }

      for (int var15 = 0; var15 < var1; var15++) {
         for (int var16 = 0; var16 < var1; var16++) {
            if (var16 >= this.fjlDWoQrJB && var15 >= this.fjlDWoQrJB && var16 < this.fjlDWoQrJB + this.columns && var15 < this.fjlDWoQrJB + this.columns) {
               var16 = this.fjlDWoQrJB + this.columns - 1;
            } else {
               int var17 = this.fkwoJlyzEw + (var16 - this.fjlDWoQrJB) * this.fUzvLFQxpM;
               int var18 = this.fPHLrPGSSr + (var15 - this.fjlDWoQrJB) * this.fUzvLFQxpM;
               int var19 = this.fHzXloNciT[J17.clamp(var15 - this.fjlDWoQrJB, 0, this.columns - 1) * this.columns
                  + J17.clamp(var16 - this.fjlDWoQrJB, 0, this.columns - 1)];
               CMlVTAbKUC.NhSOjnmmxT var7 = this.fdyPVYAppr.at(var17, var18, var19 < 0 ? Integer.MIN_VALUE : var19, this.base);
               if (var7 != null) {
                  for (CMlVTAbKUC.NPFGPetUSB var11 : var7.spans()) {
                     BlockState var12 = var11.state();
                     if (var12 != null && !var12.m_60795_()) {
                        int var13 = this.base[0] + var11.bottom();
                        int var14 = this.base[0] + var11.top();
                        if (this.fbOpqjijHC == this.fADkCVqkxq.length) {
                           this.fADkCVqkxq = Arrays.copyOf(this.fADkCVqkxq, Math.max(64, this.fADkCVqkxq.length * 2));
                           this.fogKBvNpYT = Arrays.copyOf(this.fogKBvNpYT, this.fADkCVqkxq.length * 3);
                        }

                        this.fogKBvNpYT[this.fbOpqjijHC * 3] = var15 * var1 + var16;
                        this.fogKBvNpYT[this.fbOpqjijHC * 3 + 1] = var13;
                        this.fogKBvNpYT[this.fbOpqjijHC * 3 + 2] = var14;
                        this.fADkCVqkxq[this.fbOpqjijHC++] = var12;
                        if (var12.m_60791_() > 1) {
                           this.fUAksLIyaB = Math.min(this.fUAksLIyaB, var13);
                           this.fLeeEMDUkd = Math.max(this.fLeeEMDUkd, var14);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void mOTIQweHCS() {
      int var1 = this.columns + 2 * this.fjlDWoQrJB;
      if (this.fjlDWoQrJB == 0 || this.fHzXloNciT.length < this.columns * this.columns) {
         if (this.fHzXloNciT.length < this.columns * this.columns) {
            this.fHzXloNciT = new int[this.columns * this.columns];
         }

         Arrays.fill(this.fHzXloNciT, 0, this.columns * this.columns, -1);

         for (int var2 = 0; var2 < this.count; var2++) {
            int var3 = Math.floorDiv(this.fGRGKxydOl[var2] - this.fkwoJlyzEw, this.fUzvLFQxpM);
            int var4 = Math.floorDiv(this.fweQfLJmub[var2] - this.fPHLrPGSSr, this.fUzvLFQxpM);
            CbtZMaEVcB var5 = this.fFPWFcUwDo[var2];
            if (var3 >= 0 && var4 >= 0 && var3 < this.columns && var4 < this.columns) {
               for (int var6 = var5.count() - 1; var6 >= 0; var6--) {
                  if (!mHvkNtxwYq(var5.state(var6))) {
                     this.fHzXloNciT[var4 * this.columns + var3] = var5.top(var6) - 1;
                     break;
                  }
               }
            }
         }
      }

      this.fdyPVYAppr.lights(this.fkwoJlyzEw, this.fPHLrPGSSr, this.columns * this.fUzvLFQxpM, (var1x, var2x) -> {
         int var3x = J17.clamp(Math.floorDiv(var1x - this.fkwoJlyzEw, this.fUzvLFQxpM), 0, this.columns - 1);
         int var4x = J17.clamp(Math.floorDiv(var2x - this.fPHLrPGSSr, this.fUzvLFQxpM), 0, this.columns - 1);
         int var5x = this.fHzXloNciT[var4x * this.columns + var3x];
         return var5x < 0 ? Integer.MIN_VALUE : var5x;
      }, (var2x, var3x, var4x, var5x, var6x) -> {
         int var7 = Math.floorDiv(var2x - this.fkwoJlyzEw, this.fUzvLFQxpM);
         int var8 = Math.floorDiv(var3x - this.fPHLrPGSSr, this.fUzvLFQxpM);
         if (var7 >= 0 && var8 >= 0 && var7 < this.columns && var8 < this.columns && var4x < var5x) {
            if (this.ftZasPdgxX == this.fRTOZYlmdR.length) {
               this.fRTOZYlmdR = Arrays.copyOf(this.fRTOZYlmdR, Math.max(64, this.fRTOZYlmdR.length * 2));
               this.fzSrksLMkX = Arrays.copyOf(this.fzSrksLMkX, this.fRTOZYlmdR.length * 3);
            }

            this.fzSrksLMkX[this.ftZasPdgxX * 3] = (var8 + this.fjlDWoQrJB) * var1 + var7 + this.fjlDWoQrJB;
            this.fzSrksLMkX[this.ftZasPdgxX * 3 + 1] = var4x;
            this.fzSrksLMkX[this.ftZasPdgxX * 3 + 2] = var5x;
            this.fRTOZYlmdR[this.ftZasPdgxX++] = var6x.m_60791_();
            this.fUAksLIyaB = Math.min(this.fUAksLIyaB, var4x);
            this.fLeeEMDUkd = Math.max(this.fLeeEMDUkd, var5x);
         }
      });
   }

   private void mjbNXFkevk() {
      CcfLINwsCh var1 = this.fPRCBXXZFn;
      int var2 = this.fDAokikNvQ;
      int var3 = this.feiuPesWCL;
      int var4 = this.flXFZSlgGF;
      int var5 = this.columns + 2 * var4;
      var1.reset(var5, var3);

      for (int var6 = 0; var6 < var5 && var4 > 0; var6++) {
         for (int var7 = 0; var7 < var5; var7++) {
            if (var7 >= var4 && var6 >= var4 && var7 < var4 + this.columns && var6 < var4 + this.columns) {
               var7 = var4 + this.columns - 1;
            } else {
               int var8 = this.fooIxZSBhY.openFrom(this.fkwoJlyzEw + (var7 - var4) * this.fUzvLFQxpM, this.fPHLrPGSSr + (var6 - var4) * this.fUzvLFQxpM);
               int var9 = var6 * var5 + var7;

               for (int var10 = var2; var10 < var2 + var3; var10++) {
                  var1.mLncDePXZM(var9, var10 - var2, var10 >= var8 ? 0 : 15, var10 >= var8 ? 15 : 0);
               }
            }
         }
      }

      for (int var16 = 0; var16 < this.count; var16++) {
         int var17 = Math.floorDiv(this.fGRGKxydOl[var16] - this.fkwoJlyzEw, this.fUzvLFQxpM);
         int var18 = Math.floorDiv(this.fweQfLJmub[var16] - this.fPHLrPGSSr, this.fUzvLFQxpM);
         if (var17 >= 0 && var18 >= 0 && var17 < this.columns && var18 < this.columns) {
            int var19 = (var18 + var4) * var5 + var17 + var4;
            CbtZMaEVcB var20 = this.fFPWFcUwDo[var16];
            int var11 = mlzehbcuBM(var20);

            for (int var12 = 0; var12 < var20.count(); var12++) {
               BlockState var13 = var20.state(var12);
               int var14 = mHvkNtxwYq(var13) ? 0 : var13.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);

               for (int var15 = Math.max(var2, var20.maXKElgpKA(var12)); var15 < Math.min(var2 + var3, var20.top(var12)); var15++) {
                  var1.mLncDePXZM(var19, var15 - var2, var14, var15 >= var11 && var14 < 15 ? 15 : 0);
               }
            }

            for (int var21 = Math.max(var2, var20.count() == 0 ? 0 : var20.top(var20.count() - 1)); var21 < var2 + var3; var21++) {
               var1.mLncDePXZM(var19, var21 - var2, 0, 15);
            }
         }
      }

      var1.mUlSvPveWd(this.fUzvLFQxpM);
   }

   private void mtSrKKkBih(int var1, int var2) {
      CcfLINwsCh var3 = this.fWMMlTjGpu;
      var3.reset(this.columns + 2 * this.fjlDWoQrJB, var2);

      for (int var4 = 0; var4 < this.ftZasPdgxX; var4++) {
         for (int var5 = Math.max(var1, this.fzSrksLMkX[var4 * 3 + 1]); var5 < Math.min(var1 + var2, this.fzSrksLMkX[var4 * 3 + 2]); var5++) {
            var3.mLncDePXZM(this.fzSrksLMkX[var4 * 3], var5 - var1, 0, this.fRTOZYlmdR[var4]);
         }
      }

      for (int var12 = 0; var12 < this.fbOpqjijHC; var12++) {
         BlockState var14 = this.fADkCVqkxq[var12];

         for (int var6 = Math.max(var1, this.fogKBvNpYT[var12 * 3 + 1]); var6 < Math.min(var1 + var2, this.fogKBvNpYT[var12 * 3 + 2]); var6++) {
            var3.mLncDePXZM(this.fogKBvNpYT[var12 * 3], var6 - var1, var14.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_), var14.m_60791_());
         }
      }

      for (int var13 = 0; var13 < this.count; var13++) {
         int var15 = this.cell(var13);
         if (var15 >= 0) {
            CbtZMaEVcB var16 = this.fFPWFcUwDo[var13];

            for (int var7 = 0; var7 < var16.count(); var7++) {
               BlockState var8 = var16.state(var7);
               if (var8 != null && !var8.m_60795_()) {
                  int var9 = var8.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
                  int var10 = var8.m_60791_();
                  if (var9 != 0 || var10 != 0) {
                     for (int var11 = Math.max(var1, var16.maXKElgpKA(var7)); var11 < Math.min(var1 + var2, var16.top(var7)); var11++) {
                        var3.mLncDePXZM(var15, var11 - var1, var9, var10);
                     }
                  }
               }
            }
         }
      }

      var3.mUlSvPveWd(this.fUzvLFQxpM);
   }

   private CbtZMaEVcB mEtKQvVely(int var1, int var2, int var3) {
      int var4 = this.cell(var1);
      CbtZMaEVcB var5 = this.fFPWFcUwDo[var1];
      if (var4 < 0) {
         return var5;
      }

      int var6 = -1;
      int var7 = 0;
      if (this.fXECYCNOeJ) {
         var6 = (Math.floorDiv(this.fweQfLJmub[var1] - this.fPHLrPGSSr, this.fUzvLFQxpM) + this.flXFZSlgGF) * (this.columns + 2 * this.flXFZSlgGF)
            + Math.floorDiv(this.fGRGKxydOl[var1] - this.fkwoJlyzEw, this.fUzvLFQxpM)
            + this.flXFZSlgGF;
         var7 = mlzehbcuBM(var5);
      }

      CbtZMaEVcB var8 = this.fZCGvDycTE;
      var8.clear();
      int var9 = var3 > 0 ? var2 : Integer.MAX_VALUE;
      int var10 = var3 > 0 ? var2 + var3 : Integer.MIN_VALUE;
      if (var6 >= 0) {
         var9 = Math.min(var9, this.fDAokikNvQ);
         var10 = Math.max(var10, Math.min(var7, this.fDAokikNvQ + this.feiuPesWCL));
      }

      for (int var11 = 0; var11 < var5.count(); var11++) {
         int var12 = var5.maXKElgpKA(var11);
         int var13 = var5.top(var11);
         int var14 = var5.mbifFCStvl(var11);
         BlockState var15 = var5.state(var11);
         if (var13 > var9 && var12 < var10) {
            if (var12 < var9) {
               var8.mbRjKpuDpv(var12, var9, var15, var5.mRrcQXCDOe(var11), var14 >> 4, var14 & 15);
            }

            int var16 = Math.max(var12, var9);
            int var17 = Math.min(var13, var10);

            while (var16 < var17) {
               int var18 = this.mlZWhjLvpW(var4, var15, var14, var16, var2, var3);
               int var19 = this.mOSJkqFOEQ(var6, var15, var14, var16, var7);
               int var20 = var16 + 1;

               while (
                  var20 < var17 && this.mlZWhjLvpW(var4, var15, var14, var20, var2, var3) == var18 && this.mOSJkqFOEQ(var6, var15, var14, var20, var7) == var19
               ) {
                  var20++;
               }

               var8.mbRjKpuDpv(var16, var20, var15, var5.mRrcQXCDOe(var11), var18, var19);
               var16 = var20;
            }

            if (var13 > var10) {
               var8.mbRjKpuDpv(var10, var13, var15, var5.mRrcQXCDOe(var11), var14 >> 4, var14 & 15);
            }
         } else {
            var8.mbRjKpuDpv(var12, var13, var15, var5.mRrcQXCDOe(var11), var14 >> 4, var14 & 15);
         }
      }

      return var8;
   }

   private int mlZWhjLvpW(int var1, BlockState var2, int var3, int var4, int var5, int var6) {
      return var4 >= var5 && var4 < var5 + var6 ? Math.max(var3 >> 4, mBSWKLjSzq(var2, this.fWMMlTjGpu.myfxeCDcjb(var1, var4 - var5))) : var3 >> 4;
   }

   private int mOSJkqFOEQ(int var1, BlockState var2, int var3, int var4, int var5) {
      return var1 >= 0 && var4 < var5 && mHvkNtxwYq(var2) && var4 >= this.fDAokikNvQ && var4 < this.fDAokikNvQ + this.feiuPesWCL
         ? this.fPRCBXXZFn.myfxeCDcjb(var1, var4 - this.fDAokikNvQ)
         : var3 & 15;
   }

   private static int mBSWKLjSzq(BlockState var0, int var1) {
      if (var0 != null && !var0.m_60795_()) {
         int var2 = var0.m_60791_();
         return var0.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) >= 15 ? var2 : Math.max(var2, var1);
      } else {
         return var1;
      }
   }

   interface NHFAixNgeo {
      CMlVTAbKUC.NhSOjnmmxT at(int var1, int var2, int var3, int[] var4);

      void lights(int var1, int var2, int var3, IntBinaryOperator var4, CmjykoJkRL.NrZMzqZlXA var5);
   }

   interface NKbaciLZIe {
      int openFrom(int var1, int var2);
   }
}
