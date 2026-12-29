package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.IntBinaryOperator;
import java.util.function.IntSupplier;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.world.level.block.state.BlockState;

public final class CShmMBuESA {
   public static final int fuEgUmBypI = Integer.MIN_VALUE;
   private final CsHtdNXnNq sampler;
   private final int minY;
   private final CSguGGThgt.NRdwrsPYnI mods;
   private final List<CSguGGThgt.NtspmvvbTh> fpTfpwXoYB = new ArrayList<>();
   private final CShmMBuESA.NnjLXBTRPJ fwPgpnVpIF = new CShmMBuESA.NnjLXBTRPJ();
   private static final int fiRrPpbSeX = 16;
   private int fUubCcreJT;
   private int fClDHZLfjH;
   private int fUppqpUaau;
   private int fkuaGcZqgU;
   private final List<IntArrayList> fVzhirfFHO = new ArrayList<>();

   public CShmMBuESA(CsHtdNXnNq var1, int var2, CSguGGThgt.NRdwrsPYnI var3) {
      this.sampler = var1;
      this.minY = var2;
      this.mods = var3;
   }

   public void mnHYNauRLZ(int var1, int var2, int var3) {
      this.fpTfpwXoYB.clear();
      if (this.mods != null) {
         this.mods.collect(this.sampler, var1, var2, var3, this.fpTfpwXoYB);
         this.index(var1, var2, var3);
      }
   }

   public void clear() {
      this.fpTfpwXoYB.clear();
   }

   public void mZalRTiluD(int var1, int var2, int var3, IntBinaryOperator var4, CShmMBuESA.NNYFznfxwX var5) {
      for (CSguGGThgt.NtspmvvbTh var7 : this.fpTfpwXoYB) {
         if (var7.reaches(var1, var2, var3)) {
            CmcpKDhWuF.NpmSByoWNa[] var8 = var7.capture().mYMAZlATEX();
            int var9 = var7.y() - this.minY;

            for (CmcpKDhWuF.NpmSByoWNa var13 : var8) {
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

   public CsHtdNXnNq sampler() {
      return this.sampler;
   }

   public boolean mghVlEeoqI() {
      return this.fpTfpwXoYB.isEmpty();
   }

   public CmcpKDhWuF.NoMJdZqMJx manalFwtwO(int var1, int var2, int var3, int[] var4) {
      return this.mUiCNrBktQ(var1, var2, () -> var3, var4);
   }

   public CmcpKDhWuF.NoMJdZqMJx mUiCNrBktQ(int var1, int var2, IntSupplier var3, int[] var4) {
      IntArrayList var5 = this.fpTfpwXoYB.isEmpty() ? null : this.meOXhaevtF(var1, var2);
      if (var5 != null && !var5.isEmpty()) {
         this.fwPgpnVpIF.clear();

         for (int var6 = 0; var6 < var5.size(); var6++) {
            CSguGGThgt.NtspmvvbTh var7 = this.fpTfpwXoYB.get(var5.getInt(var6));
            if (var7.covers(var1, var2)) {
               int var8 = var7.y() - this.minY;
               if (var7.followsGround()) {
                  var8 = var3.getAsInt();
                  if (var8 == Integer.MIN_VALUE) {
                     continue;
                  }
               }

               CmcpKDhWuF.NoMJdZqMJx var9 = var7.capture().mVfcbKnWiv(0, var1 - var7.x(), var2 - var7.z());
               if (var9 != null) {
                  this.fwPgpnVpIF.mNPwQWCpgj(var9, var8);
               }
            }
         }

         if (this.fwPgpnVpIF.mPLPwRCtVz()) {
            return null;
         }

         var4[0] = 0;
         return this.fwPgpnVpIF.mgixDbmxzC();
      } else {
         return null;
      }
   }

   private void index(int var1, int var2, int var3) {
      this.fUubCcreJT = var1;
      this.fClDHZLfjH = var2;
      this.fUppqpUaau = Math.max(1, (var3 + 16 - 1) / 16);
      this.fkuaGcZqgU = this.fUppqpUaau;

      while (this.fVzhirfFHO.size() < this.fUppqpUaau * this.fkuaGcZqgU) {
         this.fVzhirfFHO.add(new IntArrayList());
      }

      for (int var4 = 0; var4 < this.fUppqpUaau * this.fkuaGcZqgU; var4++) {
         this.fVzhirfFHO.get(var4).clear();
      }

      for (int var12 = 0; var12 < this.fpTfpwXoYB.size(); var12++) {
         CSguGGThgt.NtspmvvbTh var5 = this.fpTfpwXoYB.get(var12);
         int var6 = Math.max(0, (var5.minX() - this.fUubCcreJT) / 16);
         int var7 = Math.min(this.fUppqpUaau - 1, (var5.maxX() - this.fUubCcreJT) / 16);
         int var8 = Math.max(0, (var5.minZ() - this.fClDHZLfjH) / 16);
         int var9 = Math.min(this.fkuaGcZqgU - 1, (var5.maxZ() - this.fClDHZLfjH) / 16);
         if (var5.maxX() >= this.fUubCcreJT && var5.maxZ() >= this.fClDHZLfjH) {
            for (int var10 = var8; var10 <= var9; var10++) {
               for (int var11 = var6; var11 <= var7; var11++) {
                  this.fVzhirfFHO.get(var10 * this.fUppqpUaau + var11).add(var12);
               }
            }
         }
      }
   }

   private IntArrayList meOXhaevtF(int var1, int var2) {
      int var3 = (var1 - this.fUubCcreJT) / 16;
      int var4 = (var2 - this.fClDHZLfjH) / 16;
      return var1 >= this.fUubCcreJT && var2 >= this.fClDHZLfjH && var3 < this.fUppqpUaau && var4 < this.fkuaGcZqgU
         ? this.fVzhirfFHO.get(var4 * this.fUppqpUaau + var3)
         : null;
   }

   public interface NNYFznfxwX {
      void light(int var1, int var2, int var3, int var4, BlockState var5);
   }

   private static final class NnjLXBTRPJ {
      private final TreeMap<Integer, BlockState> blocks = new TreeMap<>();

      void clear() {
         this.blocks.clear();
      }

      boolean mPLPwRCtVz() {
         return this.blocks.isEmpty();
      }

      void mNPwQWCpgj(CmcpKDhWuF.NoMJdZqMJx var1, int var2) {
         for (CmcpKDhWuF.NKsQsAJLgZ var6 : var1.spans()) {
            for (int var7 = var2 + var6.bottom(); var7 < var2 + var6.top(); var7++) {
               this.blocks.put(var7, var6.state());
            }
         }
      }

      CmcpKDhWuF.NoMJdZqMJx mgixDbmxzC() {
         ArrayList var1 = new ArrayList();
         int var2 = Integer.MIN_VALUE;
         int var3 = Integer.MIN_VALUE;
         BlockState var4 = null;

         for (Entry var6 : this.blocks.entrySet()) {
            int var7 = (Integer)var6.getKey();
            if (var4 == null) {
               var2 = var7;
            } else if (var7 != var3 + 1 || var6.getValue() != var4) {
               var1.add(new CmcpKDhWuF.NKsQsAJLgZ(var2, var3 + 1, var4));
               var2 = var7;
            }

            var4 = (BlockState)var6.getValue();
            var3 = var7;
         }

         var1.add(new CmcpKDhWuF.NKsQsAJLgZ(var2, var3 + 1, var4));
         return new CmcpKDhWuF.NoMJdZqMJx(var1.toArray(new CmcpKDhWuF.NKsQsAJLgZ[0]), var3 + 1);
      }
   }
}
