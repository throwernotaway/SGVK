package mobius.seedgen.p3e22e553;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public final class CnqLTZxwZr {
   private static final int fVmEFbohXq = 0;
   private static final int fJvPkKbOzU = 15;
   private static final int fuKDtXrqFc = 0;
   static final int fXGyHnYhVq = 32;
   private static final int fepLtNqOgn = 20;
   private static final AtomicLong ftvbBucMCF = new AtomicLong();
   private static final AtomicLong fwkPJdTMgS = new AtomicLong();
   private static final AtomicLong fYnBfCCFBX = new AtomicLong();
   private static final boolean fMnOvwBVlv = !"false".equals(System.getProperty("seedgen.netherrule"));
   static final int fAomhjMpWK = Integer.getInteger("seedgen.netherruleedge", 12);
   private static final ThreadLocal<byte[]> fnQqJHHRwF = ThreadLocal.withInitial(() -> new byte[0]);

   private CnqLTZxwZr() {
   }

   public static String mqmkUBOmTE() {
      long var0 = Math.max(1L, ftvbBucMCF.get());
      return String.format(
         "nether: %d columns, %.1f runs, %.1f samples each", ftvbBucMCF.get(), (double)fwkPJdTMgS.get() / var0, (double)fYnBfCCFBX.get() / var0
      );
   }

   public static void mqrpBzrIsv(
      CuqBXpKLyW var0,
      CsHtdNXnNq var1,
      CnqLTZxwZr.NbYekpvIMy var2,
      CedXnbJdyE var3,
      CoozFopbDf var4,
      CHyUvPxrMK.NABOwKLmIW var5,
      CnqLTZxwZr.NCCjeBPeWy var6,
      CGFHpkBWJI var7,
      long var8,
      int var10,
      int var11,
      int var12,
      int var13,
      CnqLTZxwZr.NfppqsPrdw var14,
      BlockState var15,
      BlockState var16,
      BlockState var17,
      BlockState var18,
      BlockState var19,
      BlockState var20,
      CnqLTZxwZr.NFeyinMLNS var21,
      CHyUvPxrMK.NSWmPXfnMp var22,
      CmcpKDhWuF.NoMJdZqMJx var23,
      int var24
   ) {
      ftvbBucMCF.incrementAndGet();
      msaHJCzsGz(var1, var2, var10, var11, var12, var13);
      boolean var25;
      if (var23 != null) {
         var5.clear();
         var5.fGwgUwPnrS = var23;
         var5.base = var24;
         var25 = true;
      } else {
         var25 = CHyUvPxrMK.sample(var8, var1, var3, var4, var10, var11, var5, var7.trees(), var7.structures(), var22);
      }

      boolean var26 = var25 && (var5.fGwgUwPnrS != null || var5.fctdvQffIL != null || var5.ffJEahnsAZ != null || var5.fKorEZGoSc != CHyUvPxrMK.Shape.NONE);
      int var27 = var26 ? var5.base : Integer.MAX_VALUE;
      if (var26 && var5.fGwgUwPnrS == null && var5.ffJEahnsAZ != null) {
         var27 = var5.ffJEahnsAZ.trunk ? var5.ffJEahnsAZ.fhRLAygqDl - 1 : var5.ffJEahnsAZ.fAALvRgPzi;
      }

      int var28 = !var26
         ? Integer.MIN_VALUE
         : (var5.fGwgUwPnrS != null ? var5.base + var5.fGwgUwPnrS.top() : (var5.ffJEahnsAZ != null ? var5.ffJEahnsAZ.fmziQFovDW : var5.fgZbzdZerA));
      boolean var29 = var5.fctdvQffIL != null && CGMNSIhxhN.mQrWPRrirH(var5.fctdvQffIL, var10, var11);
      if (var29) {
         var27 = myxCAZQIJJ(var2, var27);
      }

      for (int var30 = 0; var30 < var2.count; var30++) {
         int var31 = var2.fksJcaYRNo[var30];
         int var32 = var2.fksJcaYRNo[var30 + 1];
         if (var32 > var31) {
            fwkPJdTMgS.incrementAndGet();
            if (var2.mpYwAgbCaI(var30)) {
               if (var23 != null && var26 && var5.fGwgUwPnrS != null && var28 > var31 && var27 < var32) {
                  mKBsTHrGmB(var0, var2, var31, var32, var12, var13, var14, var17, var21, var10, var11, var5, var6);
               } else {
                  mhwhVboNCH(var0, var2, var31, var32, var12, var13, var14, var17, var21, var10, var11);
               }
            } else {
               int var33 = var31;
               if (var7.foliage() && var30 > 0 && var2.mpYwAgbCaI(var30 - 1)) {
                  BlockState[] var34 = ClGzyzFDqt.masZbgTIqB(var8, var10, var31, var11, var14.floor(), CygqBurAyQ.foliageFor(var14.biome()));
                  if (var34 != null) {
                     for (BlockState var38 : var34) {
                        if (var33 >= var32) {
                           break;
                        }

                        var0.mbpLCfUVPZ(var33 - var12, var33 + 1 - var12, var6.wrap(var38), var14.biome(), mimRXntmkc(var33), 0);
                        var33++;
                     }
                  }
               }

               if (var26 && var28 > var33 && var27 < var32) {
                  mNlpbDHIVd(var0, var2, var33, Math.max(var33, var27), var12, var14, var15, var16);
                  int var39 = mTRYkrIvND(
                     var0, var5, var2, var29, Math.max(var33, var27), Math.min(var32, var28), var12, var14, var15, var6, var18, var19, var20, var10, var11
                  );
                  mNlpbDHIVd(var0, var2, var39, var32, var12, var14, var15, var16);
               } else {
                  mNlpbDHIVd(var0, var2, var33, var32, var12, var14, var15, var16);
               }
            }
         }
      }
   }

   static int mQLIoDWhzy(CsHtdNXnNq var0, CnqLTZxwZr.NbYekpvIMy var1, int var2, int var3, int var4, int var5) {
      msaHJCzsGz(var0, var1, var2, var3, var4, var5);

      for (int var6 = var1.count - 2; var6 >= 0; var6--) {
         if (var1.mpYwAgbCaI(var6)) {
            int var7 = var1.fksJcaYRNo[var6 + 1] - 1;
            return var7 < var0.mlJklhhruG() ? Integer.MIN_VALUE : var7;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static int mTRYkrIvND(
      CuqBXpKLyW var0,
      CHyUvPxrMK.NABOwKLmIW var1,
      CnqLTZxwZr.NbYekpvIMy var2,
      boolean var3,
      int var4,
      int var5,
      int var6,
      CnqLTZxwZr.NfppqsPrdw var7,
      BlockState var8,
      CnqLTZxwZr.NCCjeBPeWy var9,
      BlockState var10,
      BlockState var11,
      BlockState var12,
      int var13,
      int var14
   ) {
      if (var1.fctdvQffIL != null) {
         return CGMNSIhxhN.mqcgFpCXtl(var0, var1.fctdvQffIL, var3, var13, var14, var4, var5, var6, var12, var8, var7.biome(), mimRXntmkc(var4), 0);
      }

      if (var1.fKorEZGoSc != CHyUvPxrMK.Shape.NONE) {
         if (var5 <= var4) {
            return var4;
         }

         boolean var23 = var1.fKorEZGoSc == CHyUvPxrMK.Shape.FIRE;
         var0.mbpLCfUVPZ(var4 - var6, var5 - var6, var23 ? var11 : var10, var7.biome(), var23 ? 15 : mimRXntmkc(var4), 0);
         return var5;
      } else if (var1.fGwgUwPnrS == null) {
         CbYYtQCeyd.NHoXMwxlTG var22 = var1.ffJEahnsAZ;
         if (var22 != null && var22.fbmybxPdzU != null) {
            int var24 = var4;
            if (var22.trunk) {
               int var25 = Math.min(var5, var22.fhRLAygqDl);
               if (var25 > var4) {
                  var0.mbpLCfUVPZ(var4 - var6, var25 - var6, var9.wrap(var22.fbmybxPdzU.log()), var7.biome(), mimRXntmkc(var4), 0);
                  var24 = var25;
               }
            }

            int var26 = Math.max(var24, var22.fAALvRgPzi);
            int var27 = Math.min(var5, var22.fmziQFovDW);
            if (var27 > var26) {
               if (var26 > var24) {
                  var0.mbpLCfUVPZ(var24 - var6, var26 - var6, var8, var7.biome(), mimRXntmkc(var24), 0);
               }

               var0.mbpLCfUVPZ(var26 - var6, var27 - var6, var9.wrap(var22.fbmybxPdzU.leaves()), var7.biome(), mimRXntmkc(var26), 0);
               var24 = var27;
            }

            return var24;
         } else {
            return var4;
         }
      } else {
         int var15 = var4;

         for (CmcpKDhWuF.NKsQsAJLgZ var19 : var1.fGwgUwPnrS.spans()) {
            int var20 = Math.max(var15, var1.base + var19.bottom());
            int var21 = Math.min(var5, var1.base + var19.top());
            if (var21 > var20) {
               if (var20 > var15) {
                  var0.mbpLCfUVPZ(var15 - var6, var20 - var6, var8, var7.biome(), mimRXntmkc(var15), 0);
               }

               var0.mbpLCfUVPZ(var20 - var6, var21 - var6, var9.wrap(var19.state()), var7.biome(), mimRXntmkc(var20), 0);
               var15 = var21;
            }
         }

         return var15;
      }
   }

   private static void msaHJCzsGz(CsHtdNXnNq var0, CnqLTZxwZr.NbYekpvIMy var1, int var2, int var3, int var4, int var5) {
      int var6 = var0.mAebPbyebc();
      int var7 = var5 - 1;
      boolean var8 = var0.mAzSghQgtN(var2, var4, var3);
      var1.fpYQBRqQaN = var8;
      var1.count = 0;
      var1.fksJcaYRNo[0] = var4;
      int var9 = 1;
      int var10 = var4;

      while (var10 < var7 && var1.count < 19) {
         int var11 = Math.min(var10 + var6, var7);
         boolean var12 = var0.mAzSghQgtN(var2, var11, var3);
         var9++;
         if (var12 != var8) {
            var1.fksJcaYRNo[++var1.count] = mrAbztZkft(var0, var2, var3, var10, var11, var8);
            var9 += mkMGAXJlJH(var6);
            var8 = var12;
         }

         var10 = var11;
      }

      var1.fksJcaYRNo[++var1.count] = var5;
      fYnBfCCFBX.addAndGet(var9);
   }

   private static int mrAbztZkft(CsHtdNXnNq var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var3;
      int var7 = var4;

      while (var7 - var6 > 1) {
         int var8 = var6 + (var7 - var6 >> 1);
         if (var0.mAzSghQgtN(var1, var8, var2) == var5) {
            var6 = var8;
         } else {
            var7 = var8;
         }
      }

      return var7;
   }

   private static int mkMGAXJlJH(int var0) {
      return 32 - Integer.numberOfLeadingZeros(Math.max(1, var0 - 1));
   }

   private static void mNlpbDHIVd(
      CuqBXpKLyW var0, CnqLTZxwZr.NbYekpvIMy var1, int var2, int var3, int var4, CnqLTZxwZr.NfppqsPrdw var5, BlockState var6, BlockState var7
   ) {
      if (var3 > var2) {
         int var8 = Math.min(var3, 32);
         if (var8 > var2) {
            var0.mbpLCfUVPZ(var2 - var4, var8 - var4, var7, var5.biome(), 15, 0);
         }

         if (var3 > var8) {
            int var9 = Math.max(var2, var8);
            var0.mbpLCfUVPZ(var9 - var4, var3 - var4, var6, var5.biome(), mimRXntmkc(var9), 0);
         }
      }
   }

   private static void mKBsTHrGmB(
      CuqBXpKLyW var0,
      CnqLTZxwZr.NbYekpvIMy var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CnqLTZxwZr.NfppqsPrdw var6,
      BlockState var7,
      CnqLTZxwZr.NFeyinMLNS var8,
      int var9,
      int var10,
      CHyUvPxrMK.NABOwKLmIW var11,
      CnqLTZxwZr.NCCjeBPeWy var12
   ) {
      int var13 = var2;

      for (CmcpKDhWuF.NKsQsAJLgZ var17 : var11.fGwgUwPnrS.spans()) {
         int var18 = Math.max(var13, var11.base + var17.bottom());
         int var19 = Math.min(var3, var11.base + var17.top());
         if (var19 > var18) {
            if (var18 > var13) {
               mhwhVboNCH(var0, var1, var13, var18, var4, var5, var6, var7, var8, var9, var10);
            }

            var0.mbpLCfUVPZ(var18 - var4, var19 - var4, var12.wrap(var17.state()), var6.biome(), mimRXntmkc(var18), 0);
            var13 = var19;
         }
      }

      if (var3 > var13) {
         mhwhVboNCH(var0, var1, var13, var3, var4, var5, var6, var7, var8, var9, var10);
      }
   }

   private static void mhwhVboNCH(
      CuqBXpKLyW var0,
      CnqLTZxwZr.NbYekpvIMy var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CnqLTZxwZr.NfppqsPrdw var6,
      BlockState var7,
      CnqLTZxwZr.NFeyinMLNS var8,
      int var9,
      int var10
   ) {
      BlockState var11 = var6.ceiling();
      BlockState var12 = var6.filler();
      BlockState var13 = var6.floor();
      if (var8 != null && fMnOvwBVlv) {
         mlVSSVIxWo(var0, var2, var3, var4, var6, var7, var8, var9, var10);
      } else {
         if (var8 != null) {
            int var14 = var3 - var2;
            int var15 = var3 < 32 ? 32 : Integer.MIN_VALUE;
            var11 = var8.mYWDULMbRC(var9, var2, var10, var14, 1, Integer.MIN_VALUE);
            var12 = var8.mYWDULMbRC(var9, Math.max(var2, var3 - 2), var10, 2, Math.max(1, var14 - 1), var15);
            var13 = var8.mYWDULMbRC(var9, var3 - 1, var10, 1, var14, var15);
         }

         var0.mbpLCfUVPZ(var2 - var4, var2 + 1 - var4, var2 == var4 ? var7 : var11, var6.biome(), mimRXntmkc(var2), 0);
         int var16 = var2 + 1;
         int var17 = Math.max(var16, var3 - 1);
         if (var17 > var16) {
            var0.mbpLCfUVPZ(var16 - var4, var17 - var4, var12, var6.biome(), mimRXntmkc(var16), 0);
            var16 = var17;
         }

         if (var3 > var16) {
            var0.mbpLCfUVPZ(var16 - var4, var3 - var4, var3 == var5 ? var7 : var13, var6.biome(), mimRXntmkc(var16), 0);
         }
      }
   }

   private static void mlVSSVIxWo(
      CuqBXpKLyW var0, int var1, int var2, int var3, CnqLTZxwZr.NfppqsPrdw var4, BlockState var5, CnqLTZxwZr.NFeyinMLNS var6, int var7, int var8
   ) {
      int var9 = var2 < 32 ? 32 : Integer.MIN_VALUE;
      int var10 = var1;

      while (var10 < var2) {
         if (var10 - var1 >= fAomhjMpWK && var2 - 1 - var10 >= fAomhjMpWK) {
            int var13 = var2 - fAomhjMpWK;
            int var12 = var10 + var13 >> 1;
            var0.mbpLCfUVPZ(
               var10 - var3, var13 - var3, var6.mYWDULMbRC(var7, var12, var8, var2 - var12, var12 - var1 + 1, var9), var4.biome(), mimRXntmkc(var10), 0
            );
            var10 = var13;
         } else {
            BlockState var11 = var6.mYWDULMbRC(var7, var10, var8, var2 - var10, var10 - var1 + 1, var9);
            var0.mbpLCfUVPZ(var10 - var3, var10 + 1 - var3, var10 == var3 && var11 == var6.fZKcNrQzMW ? var5 : var11, var4.biome(), mimRXntmkc(var10), 0);
            var10++;
         }
      }
   }

   static void mnRgiKZzxr(
      CsHtdNXnNq var0,
      CnqLTZxwZr.NbYekpvIMy var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CnqLTZxwZr.NfppqsPrdw var6,
      CnqLTZxwZr.NFeyinMLNS var7,
      BlockState var8,
      BlockState var9,
      BlockState[] var10
   ) {
      mMAHLNSFch(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var0.mlJklhhruG(), var10);
   }

   static void mMAHLNSFch(
      CsHtdNXnNq var0,
      CnqLTZxwZr.NbYekpvIMy var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CnqLTZxwZr.NfppqsPrdw var6,
      CnqLTZxwZr.NFeyinMLNS var7,
      BlockState var8,
      BlockState var9,
      int var10,
      BlockState[] var11
   ) {
      mNvQFUisie(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, fAomhjMpWK, var11);
   }

   static void mNvQFUisie(
      CsHtdNXnNq var0,
      CnqLTZxwZr.NbYekpvIMy var1,
      int var2,
      int var3,
      int var4,
      int var5,
      CnqLTZxwZr.NfppqsPrdw var6,
      CnqLTZxwZr.NFeyinMLNS var7,
      BlockState var8,
      BlockState var9,
      int var10,
      int var11,
      BlockState[] var12
   ) {
      msaHJCzsGz(var0, var1, var2, var3, var4, var5);

      for (int var13 = 0; var13 < var1.count; var13++) {
         int var14 = var1.fksJcaYRNo[var13];
         int var15 = Math.min(var1.fksJcaYRNo[var13 + 1], var4 + var12.length);
         if (var15 > var14) {
            if (!var1.mpYwAgbCaI(var13)) {
               if (var9 != null) {
                  for (int var21 = var14; var21 < Math.min(var15, var10); var21++) {
                     var12[var21 - var4] = var9;
                  }
               }
            } else {
               int var16 = var9 != null && var15 < var10 ? var10 : Integer.MIN_VALUE;
               BlockState var17 = null;

               for (int var18 = var14; var18 < var15; var18++) {
                  BlockState var19;
                  if (var7 == null) {
                     var19 = var18 == var14 ? var6.ceiling() : (var18 == var15 - 1 ? var6.floor() : var6.filler());
                  } else if (var18 - var14 >= var11 && var15 - 1 - var18 >= var11) {
                     if (var17 == null) {
                        int var20 = var14 + var15 >> 1;
                        var17 = var7.mYWDULMbRC(var2, var20, var3, var15 - var20, var20 - var14 + 1, var16);
                     }

                     var19 = var17;
                  } else {
                     var19 = var7.mYWDULMbRC(var2, var18, var3, var15 - var18, var18 - var14 + 1, var16);
                  }

                  var12[var18 - var4] = var8 == null || var18 != var4 && var18 != var5 - 1 || var7 != null && var19 != var7.fZKcNrQzMW ? var19 : var8;
               }
            }
         }
      }
   }

   static void mnQDNSzcuk(
      CuqBXpKLyW var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, BlockState var6, CmcpKDhWuF.NoMJdZqMJx var7, int var8
   ) {
      mdqMRwCFVp(var0, var1, var2, var3, var4, var5, var6, var7, var8, false, null, 0);
   }

   static void mBZyrxcIOk(
      CuqBXpKLyW var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CmcpKDhWuF.NoMJdZqMJx var7,
      int var8,
      byte[] var9,
      int var10
   ) {
      mdqMRwCFVp(var0, var1, var2, var3, var4, var5, var6, var7, var8, false, var9, var10);
   }

   static void mhIGwCsNVj(
      CuqBXpKLyW var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CmcpKDhWuF.NoMJdZqMJx var7,
      int var8,
      boolean var9
   ) {
      mdqMRwCFVp(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, null, 0);
   }

   private static byte[] meqcdrEIQJ(BlockState[] var0, int var1) {
      byte[] var2 = fnQqJHHRwF.get();
      if (var2.length < var1) {
         fnQqJHHRwF.set(var2 = new byte[var1]);
      }

      int var3 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         BlockState var5 = var0[var4];
         int var6 = var5 == null ? 0 : var5.getLightDampening();
         var3 = Math.max(var5 == null ? 0 : var5.getLightEmission(), var3 - Math.max(1, var6));
         var2[var4] = (byte)Math.max(0, var3);
      }

      var3 = 0;

      for (int var8 = var1 - 1; var8 >= 0; var8--) {
         BlockState var9 = var0[var8];
         int var10 = var9 == null ? 0 : var9.getLightDampening();
         var3 = Math.max(var9 == null ? 0 : var9.getLightEmission(), var3 - Math.max(1, var10));
         var2[var8] = (byte)Math.max(var2[var8], Math.max(0, var3));
      }

      return var2;
   }

   static void mdqMRwCFVp(
      CuqBXpKLyW var0,
      BlockState[] var1,
      int var2,
      int var3,
      Holder<Biome> var4,
      BlockState var5,
      BlockState var6,
      CmcpKDhWuF.NoMJdZqMJx var7,
      int var8,
      boolean var9,
      byte[] var10,
      int var11
   ) {
      int var12 = Math.min(var1.length, var3 - var2);
      if (var7 != null) {
         for (CmcpKDhWuF.NKsQsAJLgZ var16 : var7.spans()) {
            for (int var17 = Math.max(var2, var8 + var16.bottom()); var17 < Math.min(var2 + var12, var8 + var16.top()); var17++) {
               var1[var17 - var2] = var16.state();
            }
         }
      }

      if (!var9 && CnCVulQCBb.LIGHT) {
         if (var10 == null) {
            var10 = meqcdrEIQJ(var1, var12);
            var11 = 0;
         }

         mKRVveimiY(var0, var1, var12, var3 - var2, var4, var5, var10, var11);
      } else {
         int var18 = 0;

         while (var18 < var3 - var2) {
            BlockState var19 = var18 < var12 ? var1[var18] : null;
            int var20 = var18 + 1;

            while (var20 < var3 - var2 && (var20 < var12 ? var1[var20] : null) == var19) {
               var20++;
            }

            int var21 = var19 == null ? 0 : var19.getLightEmission();
            if (var9) {
               if (var21 > 0) {
                  var0.mbpLCfUVPZ(var18, var20, var19, var4, var21, 15);
               } else {
                  var0.miGelfblBT(var18, var20, var19 == null ? var5 : var19, var4, 15);
               }
            } else {
               var0.mbpLCfUVPZ(var18, var20, var19 == null ? var5 : var19, var4, Math.max(var21, var19 == var6 ? 15 : mimRXntmkc(var2 + var18)), 0);
            }

            var18 = var20;
         }
      }
   }

   private static void mKRVveimiY(CuqBXpKLyW var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, byte[] var6, int var7) {
      int var8 = 0;

      while (var8 < var3) {
         BlockState var9 = var8 < var2 ? var1[var8] : null;
         int var10 = mSSNtHIRXY(var9, var8 < var2 ? var6[var7 + var8] : 0);

         int var11;
         for (var11 = var8 + 1; var11 < var3; var11++) {
            BlockState var12 = var11 < var2 ? var1[var11] : null;
            if (var12 != var9 || mSSNtHIRXY(var12, var11 < var2 ? var6[var7 + var11] : 0) != var10) {
               break;
            }
         }

         var0.mbpLCfUVPZ(var8, var11, var9 == null ? var5 : var9, var4, var10, 0);
         var8 = var11;
      }
   }

   private static int mSSNtHIRXY(BlockState var0, int var1) {
      if (var0 == null) {
         return var1;
      }

      int var2 = var0.getLightEmission();
      return var0.getLightDampening() >= 15 ? var2 : Math.max(var2, var1);
   }

   private static int myxCAZQIJJ(CnqLTZxwZr.NbYekpvIMy var0, int var1) {
      for (int var2 = 0; var2 < var0.count; var2++) {
         if (!var0.mpYwAgbCaI(var2) && var1 > var0.fksJcaYRNo[var2] && var1 <= var0.fksJcaYRNo[var2 + 1]) {
            return var0.fksJcaYRNo[var2];
         }
      }

      return var1;
   }

   private static int mimRXntmkc(int var0) {
      int var1 = Math.abs(var0 - 32);
      return var1 >= 15 ? 0 : 15 - var1;
   }

   public interface NCCjeBPeWy {
      BlockState wrap(BlockState var1);
   }

   public static final class NFeyinMLNS {
      public CvbgvSSBvy.NFpQJhoEqz fVwMJcETHP;
      public Holder<Biome> fqYZfPtgeH;
      public CnqLTZxwZr.NCCjeBPeWy blocks;
      public BlockState fZKcNrQzMW;

      private BlockState mYWDULMbRC(int var1, int var2, int var3, int var4, int var5, int var6) {
         BlockState var7 = this.fVwMJcETHP.meHggNUWnL(this.fqYZfPtgeH, var1, var2, var3, var4, var5, var6);
         return var7 == null ? this.fZKcNrQzMW : this.blocks.wrap(var7);
      }
   }

   public static final class NbYekpvIMy {
      private final int[] fksJcaYRNo = new int[21];
      private int count;
      private boolean fpYQBRqQaN;

      private boolean mpYwAgbCaI(int var1) {
         return this.fpYQBRqQaN == ((var1 & 1) == 0);
      }
   }

   public record NfppqsPrdw(BlockState floor, BlockState ceiling, BlockState filler, Holder<Biome> biome) {
   }
}
