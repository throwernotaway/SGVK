package mobius.seedgen.pc67daf3f;

import java.util.ArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public final class CknBEFYads {
   public static final boolean fXGfVMQfuk = !"false".equalsIgnoreCase(System.getProperty("seedgen.frozenOceanIce", "true"));
   private static final double fLPXVsQFJy = 1.28;
   private static final double fdvMGeGBLH = 1.17;
   private static final double fmdSktpEEJ = 1.5;
   private static final double fPnDTjflWD = 8.25;
   private static final double fYFUqlUvte = 15.0;
   private static final double fAejtUEALZ = 1.8;
   private static final BlockState fcUBIEJzUW = Blocks.f_50354_.m_49966_();
   private static final BlockState fdIAKYZCNZ = Blocks.f_50127_.m_49966_();
   private final NormalNoise fGeEJalCWG;
   private final NormalNoise floerSyfSi;
   private final NormalNoise fgRQTLIHVS;
   private final PositionalRandomFactory feOSewTLld;
   private final int fAdUECJaLX;

   private CknBEFYads(NormalNoise var1, NormalNoise var2, NormalNoise var3, PositionalRandomFactory var4, int var5) {
      this.fGeEJalCWG = var1;
      this.floerSyfSi = var2;
      this.fgRQTLIHVS = var3;
      this.feOSewTLld = var4;
      this.fAdUECJaLX = var5;
   }

   public static CknBEFYads read(RandomState var0, NoiseGeneratorSettings var1, long var2) {
      try {
         return new CknBEFYads(
            var0.m_224560_(Noises.f_189264_),
            var0.m_224560_(Noises.f_189262_),
            var0.m_224560_(Noises.f_189263_),
            var1.m_188893_().m_224687_(var2).m_188582_(),
            var1.f_64444_()
         );
      } catch (LinkageError | RuntimeException var5) {
         return null;
      }
   }

   public static boolean mfnRXewYpu(Holder<Biome> var0) {
      return var0.m_203565_(Biomes.f_48211_) || var0.m_203565_(Biomes.f_48172_);
   }

   public void mLKzpAPpqf(int var1, int var2, int var3, int var4, Holder<Biome> var5, MutableBlockPos var6, CknBEFYads.NIUjxzoPfX var7) {
      var7.clear();
      double var8 = Math.min(Math.abs(this.fGeEJalCWG.m_75380_(var1, 0.0, var2) * 8.25), this.floerSyfSi.m_75380_(var1 * 1.28, 0.0, var2 * 1.28) * 15.0);
      if (!(var8 <= 1.8)) {
         double var10 = Math.abs(this.fgRQTLIHVS.m_75380_(var1 * 1.17, 0.0, var2 * 1.17) * 1.5);
         double var12 = Math.min(var8 * var8 * 1.2, Math.ceil(var10 * 40.0) + 14.0);
         if (((Biome)var5.m_203334_()).m_198908_(var6.m_122178_(var1, this.fAdUECJaLX, var2))) {
            var12 -= 2.0;
         }

         double var14;
         if (var12 > 2.0) {
            var14 = this.fAdUECJaLX - var12 - 7.0;
            var12 += this.fAdUECJaLX;
         } else {
            var12 = 0.0;
            var14 = 0.0;
         }

         double var16 = var12;
         RandomSource var18 = this.feOSewTLld.m_213715_(var1, 0, var2);
         int var19 = 2 + var18.m_188503_(4);
         int var20 = this.fAdUECJaLX + 18 + var18.m_188503_(10);
         int var21 = 0;
         int var22 = Math.max(var3, (int)var12 + 1);
         int var23 = Integer.MIN_VALUE;
         int var24 = Integer.MIN_VALUE;

         for (int var25 = var22; var25 >= var4; var25--) {
            boolean var26 = var25 > this.fAdUECJaLX;
            boolean var27 = var25 <= this.fAdUECJaLX && var25 > var3;
            boolean var28 = var26 && var25 < (int)var16 && var18.m_188500_() > 0.01
               || var27 && var25 > (int)var14 && var25 < this.fAdUECJaLX && var14 != 0.0 && var18.m_188500_() > 0.15;
            if (var28) {
               if (var21 <= var19 && var25 > var20) {
                  var21++;
                  var7.fNMxeWqTmX = Math.min(var7.fNMxeWqTmX, var25);
               }

               var7.top = Math.max(var7.top, var25);
               if (var23 == Integer.MIN_VALUE) {
                  var24 = var25 + 1;
                  var23 = var25;
               } else if (var25 == var23 - 1) {
                  var23 = var25;
               } else {
                  var23 = mVkyFSRMKF(var7, var23, var24, var25);
                  var24 = var25 + 1;
               }
            }
         }

         if (var23 != Integer.MIN_VALUE) {
            mVkyFSRMKF(var7, var23, var24, Integer.MIN_VALUE);
         }

         mbjHLGywHb(var7);
      }
   }

   public CMlVTAbKUC.NhSOjnmmxT mDYzeYuwUG(int var1, int var2, int var3, int var4, Holder<Biome> var5, MutableBlockPos var6, CknBEFYads.NIUjxzoPfX var7) {
      this.mLKzpAPpqf(var1, var2, var3, var3, var5, var6, var7);
      if (var7.mCKwqJdWwK()) {
         return null;
      }

      ArrayList var8 = new ArrayList(var7.fROMOTojxH);

      for (byte var9 = 0; var9 + 1 < var7.fROMOTojxH; var9 += 2) {
         int var10 = var7.fFuGJyFjna[var9];
         int var11 = var7.fFuGJyFjna[var9 + 1];
         int var12 = Math.max(var10, Math.min(var11, var7.fNMxeWqTmX));
         if (var12 > var10) {
            var8.add(new CMlVTAbKUC.NPFGPetUSB(var10 - var4, var12 - var4, fcUBIEJzUW));
         }

         if (var11 > var12) {
            var8.add(new CMlVTAbKUC.NPFGPetUSB(var12 - var4, var11 - var4, fdIAKYZCNZ));
         }
      }

      return var8.isEmpty() ? null : new CMlVTAbKUC.NhSOjnmmxT(var8.toArray(new CMlVTAbKUC.NPFGPetUSB[0]), var7.top + 1 - var4);
   }

   private static int mVkyFSRMKF(CknBEFYads.NIUjxzoPfX var0, int var1, int var2, int var3) {
      if (var0.fROMOTojxH + 2 <= var0.fFuGJyFjna.length) {
         var0.fFuGJyFjna[var0.fROMOTojxH++] = var1;
         var0.fFuGJyFjna[var0.fROMOTojxH++] = var2;
      }

      return var3;
   }

   private static void mbjHLGywHb(CknBEFYads.NIUjxzoPfX var0) {
      byte var1 = 0;

      for (int var2 = var0.fROMOTojxH - 2; var1 < var2; var2 -= 2) {
         int var3 = var0.fFuGJyFjna[var1];
         int var4 = var0.fFuGJyFjna[var1 + 1];
         var0.fFuGJyFjna[var1] = var0.fFuGJyFjna[var2];
         var0.fFuGJyFjna[var1 + 1] = var0.fFuGJyFjna[var2 + 1];
         var0.fFuGJyFjna[var2] = var3;
         var0.fFuGJyFjna[var2 + 1] = var4;
         var1 += 2;
      }
   }

   public static final class NIUjxzoPfX {
      public final int[] fFuGJyFjna = new int[32];
      public int fROMOTojxH;
      public int fNMxeWqTmX = Integer.MAX_VALUE;
      public int top = Integer.MIN_VALUE;

      void clear() {
         this.fROMOTojxH = 0;
         this.fNMxeWqTmX = Integer.MAX_VALUE;
         this.top = Integer.MIN_VALUE;
      }

      public boolean mCKwqJdWwK() {
         return this.fROMOTojxH == 0;
      }
   }
}
