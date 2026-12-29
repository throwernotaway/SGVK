package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.IntBinaryOperator;
import java.util.function.IntSupplier;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.world.level.block.state.BlockState;

public final class CmjykoJkRL {
   public static final int fWiWFvmLUa = Integer.MIN_VALUE;
   private final CHGMGBDNqn fYnmLXwKNA;
   private final int minY;
   private final CGhYUiugor.NpCoqGciQu mods;
   private final List<CGhYUiugor.NBjzzXVBXF> fnZWHRWvNi = new ArrayList<>();
   private final CmjykoJkRL.NYfaLYwITc ffgQAmLkRG = new CmjykoJkRL.NYfaLYwITc();
   private static final int frkSejIruI = 16;
   private int fElNLMWHCO;
   private int fCMjMiAbnr;
   private int fLlaEsGFiu;
   private int fngOfJXzrR;
   private final List<IntArrayList> fhhhUWMwny = new ArrayList<>();

   public CmjykoJkRL(CHGMGBDNqn var1, int var2, CGhYUiugor.NpCoqGciQu var3) {
      this.fYnmLXwKNA = var1;
      this.minY = var2;
      this.mods = var3;
   }

   public void mTLGJTqBCU(int var1, int var2, int var3) {
      this.fnZWHRWvNi.clear();
      if (this.mods != null) {
         this.mods.collect(this.fYnmLXwKNA, var1, var2, var3, this.fnZWHRWvNi);
         this.mlkyMDjKeg(var1, var2, var3);
      }
   }

   public void clear() {
      this.fnZWHRWvNi.clear();
   }

   public void mIYncPYSRz(int var1, int var2, int var3, IntBinaryOperator var4, CmjykoJkRL.NrZMzqZlXA var5) {
      for (CGhYUiugor.NBjzzXVBXF var7 : this.fnZWHRWvNi) {
         if (var7.reaches(var1, var2, var3)) {
            CMlVTAbKUC.NXcJdiPQAa[] var8 = var7.capture().mrZmRsqgxC();
            int var9 = var7.y() - this.minY;

            for (CMlVTAbKUC.NXcJdiPQAa var13 : var8) {
               int var14 = var7.x() + var13.x();
               int var15 = var7.z() + var13.z();
               if (var14 >= var1 && var15 >= var2 && var14 < var1 + var3 && var15 < var2 + var3 && var7.covers(var14, var15)) {
                  int var16 = var9;
                  if (var7.followsGround()) {
                     var16 = var4.applyAsInt(var14, var15);
                     if (var16 == Integer.MIN_VALUE) {
                        continue;
                     }
                  }

                  var5.light(var14, var15, var16 + var13.bottom(), var16 + var13.top(), var13.state());
               }
            }
         }
      }
   }

   public CHGMGBDNqn mhMRKrHxUO() {
      return this.fYnmLXwKNA;
   }

   public boolean msTFWNmkuU() {
      return this.fnZWHRWvNi.isEmpty();
   }

   public CMlVTAbKUC.NhSOjnmmxT mTclOaLlIf(int var1, int var2, int var3, int[] var4) {
      return this.mBUQVjsNJy(var1, var2, () -> var3, var4);
   }

   public CMlVTAbKUC.NhSOjnmmxT mBUQVjsNJy(int var1, int var2, IntSupplier var3, int[] var4) {
      IntArrayList var5 = this.fnZWHRWvNi.isEmpty() ? null : this.mGdgkxmTJK(var1, var2);
      if (var5 != null && !var5.isEmpty()) {
         this.ffgQAmLkRG.clear();

         for (int var6 = 0; var6 < var5.size(); var6++) {
            CGhYUiugor.NBjzzXVBXF var7 = this.fnZWHRWvNi.get(var5.getInt(var6));
            if (var7.covers(var1, var2)) {
               int var8 = var7.y() - this.minY;
               if (var7.followsGround()) {
                  var8 = var3.getAsInt();
                  if (var8 == Integer.MIN_VALUE) {
                     continue;
                  }
               }

               CMlVTAbKUC.NhSOjnmmxT var9 = var7.capture().mPizuLrstE(0, var1 - var7.x(), var2 - var7.z());
               if (var9 != null) {
                  this.ffgQAmLkRG.mqNFLvmtXO(var9, var8);
               }
            }
         }

         if (this.ffgQAmLkRG.mbyMjvAMfv()) {
            return null;
         }

         var4[0] = 0;
         return this.ffgQAmLkRG.mwEYhvKBcP();
      } else {
         return null;
      }
   }

   private void mlkyMDjKeg(int var1, int var2, int var3) {
      this.fElNLMWHCO = var1;
      this.fCMjMiAbnr = var2;
      this.fLlaEsGFiu = Math.max(1, (var3 + 16 - 1) / 16);
      this.fngOfJXzrR = this.fLlaEsGFiu;

      while (this.fhhhUWMwny.size() < this.fLlaEsGFiu * this.fngOfJXzrR) {
         this.fhhhUWMwny.add(new IntArrayList());
      }

      for (int var4 = 0; var4 < this.fLlaEsGFiu * this.fngOfJXzrR; var4++) {
         this.fhhhUWMwny.get(var4).clear();
      }

      for (int var12 = 0; var12 < this.fnZWHRWvNi.size(); var12++) {
         CGhYUiugor.NBjzzXVBXF var5 = this.fnZWHRWvNi.get(var12);
         int var6 = Math.max(0, (var5.minX() - this.fElNLMWHCO) / 16);
         int var7 = Math.min(this.fLlaEsGFiu - 1, (var5.maxX() - this.fElNLMWHCO) / 16);
         int var8 = Math.max(0, (var5.minZ() - this.fCMjMiAbnr) / 16);
         int var9 = Math.min(this.fngOfJXzrR - 1, (var5.maxZ() - this.fCMjMiAbnr) / 16);
         if (var5.maxX() >= this.fElNLMWHCO && var5.maxZ() >= this.fCMjMiAbnr) {
            for (int var10 = var8; var10 <= var9; var10++) {
               for (int var11 = var6; var11 <= var7; var11++) {
                  this.fhhhUWMwny.get(var10 * this.fLlaEsGFiu + var11).add(var12);
               }
            }
         }
      }
   }

   private IntArrayList mGdgkxmTJK(int var1, int var2) {
      int var3 = (var1 - this.fElNLMWHCO) / 16;
      int var4 = (var2 - this.fCMjMiAbnr) / 16;
      return var1 >= this.fElNLMWHCO && var2 >= this.fCMjMiAbnr && var3 < this.fLlaEsGFiu && var4 < this.fngOfJXzrR
         ? this.fhhhUWMwny.get(var4 * this.fLlaEsGFiu + var3)
         : null;
   }

   private static final class NYfaLYwITc {
      private final TreeMap<Integer, BlockState> blocks = new TreeMap<>();

      void clear() {
         this.blocks.clear();
      }

      boolean mbyMjvAMfv() {
         return this.blocks.isEmpty();
      }

      void mqNFLvmtXO(CMlVTAbKUC.NhSOjnmmxT var1, int var2) {
         for (CMlVTAbKUC.NPFGPetUSB var6 : var1.spans()) {
            for (int var7 = var2 + var6.bottom(); var7 < var2 + var6.top(); var7++) {
               this.blocks.put(var7, var6.state());
            }
         }
      }

      CMlVTAbKUC.NhSOjnmmxT mwEYhvKBcP() {
         ArrayList var1 = new ArrayList();
         int var2 = Integer.MIN_VALUE;
         int var3 = Integer.MIN_VALUE;
         BlockState var4 = null;

         for (Entry var6 : this.blocks.entrySet()) {
            int var7 = (Integer)var6.getKey();
            if (var4 == null) {
               var2 = var7;
            } else if (var7 != var3 + 1 || var6.getValue() != var4) {
               var1.add(new CMlVTAbKUC.NPFGPetUSB(var2, var3 + 1, var4));
               var2 = var7;
            }

            var4 = (BlockState)var6.getValue();
            var3 = var7;
         }

         var1.add(new CMlVTAbKUC.NPFGPetUSB(var2, var3 + 1, var4));
         return new CMlVTAbKUC.NhSOjnmmxT(var1.toArray(new CMlVTAbKUC.NPFGPetUSB[0]), var3 + 1);
      }
   }

   public interface NrZMzqZlXA {
      void light(int var1, int var2, int var3, int var4, BlockState var5);
   }
}
