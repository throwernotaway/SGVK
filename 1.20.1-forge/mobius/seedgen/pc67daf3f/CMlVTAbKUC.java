package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public final class CMlVTAbKUC {
   private final Map<CMlVTAbKUC.NhSOjnmmxT, CMlVTAbKUC.NhSOjnmmxT[]> fFqvckwxfk = new ConcurrentHashMap<>();
   private final String name;
   private final CMlVTAbKUC.NhSOjnmmxT[][] flzoPmZRQu;
   private final Int2ObjectMap<CMlVTAbKUC.NhSOjnmmxT> columns;
   private final int fvJTeFLJRO;
   private final int fkGgrehtGO;
   private final int height;
   private final int[] fBVPaOvVpn;
   private final int[] fTWKxNkJLq;
   private final long[] fMVDGpLCNQ;
   private final BlockState[] palette;
   private Int2ObjectMap<BlockState> ground;
   private volatile CMlVTAbKUC.NXcJdiPQAa[] fdRCWHCvUB;
   public static final AtomicLong frewHNBDKP = new AtomicLong();
   public static final AtomicLong fQdUBJzWWv = new AtomicLong();
   private static final boolean fhxYVxJMJi = !"false".equals(System.getProperty("seedgen.packedtemplates"));

   public BlockState mZwZtNBGXV(int var1, int var2, int var3) {
      if (this.ground != null && var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
         int var4 = -var1 & 3;
         return (BlockState)this.ground.get(mBwDeXnfWq(mtqCPlJHte(var2, var3, var4), msbfDwfxWC(var2, var3, var4)));
      } else {
         return null;
      }
   }

   private CMlVTAbKUC(String var1, CMlVTAbKUC.NhSOjnmmxT[][] var2, int var3, int var4) {
      this.name = var1;
      this.flzoPmZRQu = var2;
      this.columns = null;
      this.fBVPaOvVpn = null;
      this.fTWKxNkJLq = null;
      this.fMVDGpLCNQ = null;
      this.palette = null;
      this.fvJTeFLJRO = 2 * var3 + 1;
      this.fkGgrehtGO = var3;
      this.height = var4;
   }

   private CMlVTAbKUC(String var1, Int2ObjectMap<CMlVTAbKUC.NhSOjnmmxT> var2, int var3, int var4) {
      this.name = var1;
      this.flzoPmZRQu = null;
      this.columns = var2;
      this.fBVPaOvVpn = null;
      this.fTWKxNkJLq = null;
      this.fMVDGpLCNQ = null;
      this.palette = null;
      this.fvJTeFLJRO = 2 * var3 + 1;
      this.fkGgrehtGO = var3;
      this.height = var4;
   }

   private CMlVTAbKUC(String var1, int[] var2, int[] var3, long[] var4, BlockState[] var5, int var6, int var7) {
      this.name = var1;
      this.flzoPmZRQu = null;
      this.columns = null;
      this.fBVPaOvVpn = var2;
      this.fTWKxNkJLq = var3;
      this.fMVDGpLCNQ = var4;
      this.palette = var5;
      this.fvJTeFLJRO = 2 * var6 + 1;
      this.fkGgrehtGO = var6;
      this.height = var7;
   }

   public String name() {
      return this.name;
   }

   public CMlVTAbKUC.NXcJdiPQAa[] mrZmRsqgxC() {
      CMlVTAbKUC.NXcJdiPQAa[] var1 = this.fdRCWHCvUB;
      if (var1 != null) {
         return var1;
      }

      ArrayList var2 = new ArrayList();

      for (int var3 = -this.fkGgrehtGO; var3 <= this.fkGgrehtGO; var3++) {
         for (int var4 = -this.fkGgrehtGO; var4 <= this.fkGgrehtGO; var4++) {
            CMlVTAbKUC.NhSOjnmmxT var5 = this.mPizuLrstE(0, var3, var4);
            if (var5 != null) {
               for (CMlVTAbKUC.NPFGPetUSB var9 : var5.spans()) {
                  BlockState var10 = var9.state();
                  if (var10 != null && var10.m_60791_() > 1) {
                     var2.add(new CMlVTAbKUC.NXcJdiPQAa(var3, var4, var9.bottom(), var9.top(), var10));
                  }
               }
            }
         }
      }

      return this.fdRCWHCvUB = var2.toArray(new CMlVTAbKUC.NXcJdiPQAa[0]);
   }

   public int mUHAdTymVC() {
      return this.fkGgrehtGO;
   }

   public int height() {
      return this.height;
   }

   public CMlVTAbKUC.NhSOjnmmxT mPizuLrstE(int var1, int var2, int var3) {
      if (this.flzoPmZRQu != null) {
         int var13 = var2 + this.fkGgrehtGO;
         int var15 = var3 + this.fkGgrehtGO;
         return var13 >= 0 && var15 >= 0 && var13 < this.fvJTeFLJRO && var15 < this.fvJTeFLJRO
            ? this.flzoPmZRQu[var1 & 3][var13 * this.fvJTeFLJRO + var15]
            : null;
      }

      if (this.fBVPaOvVpn == null) {
         if (var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
            int var12 = -var1 & 3;
            CMlVTAbKUC.NhSOjnmmxT var14 = (CMlVTAbKUC.NhSOjnmmxT)this.columns.get(mBwDeXnfWq(mtqCPlJHte(var2, var3, var12), msbfDwfxWC(var2, var3, var12)));
            return var14 != null && (var1 & 3) != 0
               ? this.fFqvckwxfk
                  .computeIfAbsent(var14, var0 -> new CMlVTAbKUC.NhSOjnmmxT[]{var0, mepIHTIBjT(var0, 1), mepIHTIBjT(var0, 2), mepIHTIBjT(var0, 3)})[var1 & 3]
               : var14;
         } else {
            return null;
         }
      } else if (var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
         int var4 = -var1 & 3;
         int var5 = Arrays.binarySearch(this.fBVPaOvVpn, mBwDeXnfWq(mtqCPlJHte(var2, var3, var4), msbfDwfxWC(var2, var3, var4)));
         if (var5 < 0) {
            return null;
         }

         int var6 = this.fTWKxNkJLq[var5];
         int var7 = this.fTWKxNkJLq[var5 + 1];
         CMlVTAbKUC.NPFGPetUSB[] var8 = new CMlVTAbKUC.NPFGPetUSB[var7 - var6];

         for (int var9 = var6; var9 < var7; var9++) {
            long var10 = this.fMVDGpLCNQ[var9];
            var8[var9 - var6] = new CMlVTAbKUC.NPFGPetUSB((int)(var10 >>> 40), (int)(var10 >>> 16) & 16777215, this.palette[(int)var10 & 65535]);
         }

         CMlVTAbKUC.NhSOjnmmxT var16 = new CMlVTAbKUC.NhSOjnmmxT(var8, var8[var8.length - 1].top(), false);
         return (var1 & 3) == 0 ? var16 : mepIHTIBjT(var16, var1 & 3);
      } else {
         return null;
      }
   }

   private static int mBwDeXnfWq(int var0, int var1) {
      return (var0 & 65535) << 16 | var1 & 65535;
   }

   static CMlVTAbKUC munYexQBFL(String var0, List<BlockPos> var1, List<BlockState> var2) {
      return mOfwDsIWPw(var0, var1, var2, null);
   }

   static CMlVTAbKUC mOfwDsIWPw(String var0, List<BlockPos> var1, List<BlockState> var2, List<BlockPos> var3) {
      if (mqcweyjmaJ(var2)) {
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         mAiqtCSWFU(var1, var2, var4, var5);
         if (!var5.isEmpty()) {
            var1 = var4;
            var2 = var5;
         }
      }

      HashMap var16 = new HashMap();
      ArrayList var17 = new ArrayList();
      int var6 = var1.size();
      int[] var7 = new int[var6];
      int[] var8 = new int[var6];
      int[] var9 = new int[var6];
      int[] var10 = new int[var6];

      for (int var11 = 0; var11 < var6; var11++) {
         BlockState var12 = drawn((BlockState)var2.get(var11));
         Integer var13 = (Integer)var16.get(var12);
         if (var13 == null) {
            var13 = var17.size();
            var16.put(var12, var13);
            var17.add(var12);
         }

         BlockPos var14 = (BlockPos)var1.get(var11);
         var7[var11] = var14.m_123341_();
         var8[var11] = var14.m_123342_();
         var9[var11] = var14.m_123343_();
         var10[var11] = var13;
      }

      BlockState[] var18 = var17.toArray(new BlockState[0]);
      int[] var19 = mbhNEEWPUM(var18, var7, var8, var9, var10, var6);
      HashSet var20 = new HashSet();
      if (var3 != null) {
         for (BlockPos var15 : var3) {
            var20.add(mBwDeXnfWq(var15.m_123341_() - var19[0], var15.m_123343_() - var19[1]));
         }
      } else {
         for (int var22 = 0; var22 < var6; var22++) {
            if (var8[var22] == var19[2] && CMlVTAbKUC.NGKsgQXRqV.mYeDAhYZES(var18[var10[var22]])) {
               var20.add(mBwDeXnfWq(var7[var22] - var19[0], var9[var22] - var19[1]));
            }
         }
      }

      return muqQDsYJqd(var0, var18, var7, var8, var9, var10, var6, var19[0], var19[1], var19[2], true, var20);
   }

   static BlockState drawn(BlockState var0) {
      BlockState var1 = var0.m_60734_().m_49966_();

      for (Property var3 : var0.m_61147_()) {
         if (var3 instanceof IntegerProperty var4 && var3 != BlockStateProperties.f_61414_) {
            var1 = (BlockState)var1.m_61124_(var4, (Integer)var0.m_61143_(var4));
         }
      }

      return var1;
   }

   static CMlVTAbKUC mxUNyelxsj(String var0, List<BlockPos> var1, List<BlockState> var2, int var3) {
      HashMap var4 = new HashMap();
      ArrayList var5 = new ArrayList();
      int var6 = var1.size();
      int[] var7 = new int[var6];
      int[] var8 = new int[var6];
      int[] var9 = new int[var6];
      int[] var10 = new int[var6];
      int var11 = Integer.MAX_VALUE;

      for (int var12 = 0; var12 < var6; var12++) {
         BlockState var13 = drawn((BlockState)var2.get(var12));
         Integer var14 = (Integer)var4.get(var13);
         if (var14 == null) {
            var14 = var5.size();
            var4.put(var13, var14);
            var5.add(var13);
         }

         BlockPos var15 = (BlockPos)var1.get(var12);
         var7[var12] = var15.m_123341_();
         var8[var12] = var15.m_123342_();
         var9[var12] = var15.m_123343_();
         var10[var12] = var14;
         var11 = Math.min(var11, var15.m_123342_());
      }

      BlockState[] var16 = var5.toArray(new BlockState[0]);
      int[] var17 = mbhNEEWPUM(var16, var7, var8, var9, var10, var6);
      return muqQDsYJqd(var0, var16, var7, var8, var9, var10, var6, var17[0], var17[1], var11 - var3, true, Set.of());
   }

   static CMlVTAbKUC mBOjQdvXWG(String var0, List<BlockPos> var1, List<BlockState> var2, int var3) {
      HashMap var4 = new HashMap();
      ArrayList var5 = new ArrayList();
      int var6 = var1.size();
      int[] var7 = new int[var6];
      int[] var8 = new int[var6];
      int[] var9 = new int[var6];
      int[] var10 = new int[var6];
      int var11 = Integer.MAX_VALUE;
      int var12 = Integer.MIN_VALUE;
      int var13 = Integer.MAX_VALUE;
      int var14 = Integer.MIN_VALUE;

      for (int var15 = 0; var15 < var6; var15++) {
         BlockState var16 = drawn((BlockState)var2.get(var15));
         Integer var17 = (Integer)var4.get(var16);
         if (var17 == null) {
            var17 = var5.size();
            var4.put(var16, var17);
            var5.add(var16);
         }

         BlockPos var18 = (BlockPos)var1.get(var15);
         var7[var15] = var18.m_123341_();
         var8[var15] = var18.m_123342_();
         var9[var15] = var18.m_123343_();
         var10[var15] = var17;
         var11 = Math.min(var11, var7[var15]);
         var12 = Math.max(var12, var7[var15]);
         var13 = Math.min(var13, var9[var15]);
         var14 = Math.max(var14, var9[var15]);
      }

      return muqQDsYJqd(var0, var5.toArray(new BlockState[0]), var7, var8, var9, var10, var6, (var11 + var12) / 2, (var13 + var14) / 2, var3, true, Set.of());
   }

   private static boolean mqcweyjmaJ(List<BlockState> var0) {
      for (BlockState var2 : var0) {
         if (var2.m_204336_(BlockTags.f_13064_) || var2.m_204336_(BlockTags.f_13052_)) {
            return true;
         }
      }

      return false;
   }

   private static void mAiqtCSWFU(List<BlockPos> var0, List<BlockState> var1, List<BlockPos> var2, List<BlockState> var3) {
      for (int var4 = 0; var4 < var1.size(); var4++) {
         BlockState var5 = (BlockState)var1.get(var4);
         if (!var5.m_204336_(BlockTags.f_13064_) && !var5.m_204336_(BlockTags.f_13052_)) {
            var2.add((BlockPos)var0.get(var4));
            var3.add(var5);
         }
      }
   }

   static CMlVTAbKUC mGBRPpPAUz(String var0, List<BlockPos> var1, List<BlockState> var2) {
      if (mqcweyjmaJ(var2)) {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         mAiqtCSWFU(var1, var2, var3, var4);
         if (!var4.isEmpty()) {
            var1 = var3;
            var2 = var4;
         }
      }

      HashMap var14 = new HashMap();
      ArrayList var15 = new ArrayList();
      int var5 = var1.size();
      int[] var6 = new int[var5];
      int[] var7 = new int[var5];
      int[] var8 = new int[var5];
      int[] var9 = new int[var5];

      for (int var10 = 0; var10 < var5; var10++) {
         BlockState var11 = (BlockState)var2.get(var10);
         Integer var12 = (Integer)var14.get(var11);
         if (var12 == null) {
            var12 = var15.size();
            var14.put(var11, var12);
            var15.add(var11);
         }

         BlockPos var13 = (BlockPos)var1.get(var10);
         var6[var10] = var13.m_123341_();
         var7[var10] = var13.m_123342_();
         var8[var10] = var13.m_123343_();
         var9[var10] = var12;
      }

      return muqQDsYJqd(var0, var15.toArray(new BlockState[0]), var6, var7, var8, var9, var5, 0, 0, 0, false, Set.of());
   }

   private static int[] mTLbaWlVjK(BlockState[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
      int var6 = Integer.MAX_VALUE;
      long var7 = 0L;
      long var9 = 0L;
      int var11 = 0;

      for (int var12 = 0; var12 < var5; var12++) {
         if (CMlVTAbKUC.NGKsgQXRqV.mYeDAhYZES(var0[var4[var12]])) {
            if (var2[var12] < var6) {
               var6 = var2[var12];
               var7 = var1[var12];
               var9 = var3[var12];
               var11 = 1;
            } else if (var2[var12] == var6) {
               var7 += var1[var12];
               var9 += var3[var12];
               var11++;
            }
         }
      }

      if (var11 > 0) {
         return new int[]{Math.round((float)var7 / var11), Math.round((float)var9 / var11), var6};
      }

      int var19 = Integer.MAX_VALUE;

      for (int var13 = 0; var13 < var5; var13++) {
         var19 = Math.min(var19, var2[var13]);
      }

      long var20 = 0L;
      long var15 = 0L;
      int var17 = 0;

      for (int var18 = 0; var18 < var5; var18++) {
         if (var2[var18] == var19) {
            var20 += var1[var18];
            var15 += var3[var18];
            var17++;
         }
      }

      var17 = Math.max(1, var17);
      return new int[]{(int)(var20 / var17), (int)(var15 / var17), var19};
   }

   private static int[] mbhNEEWPUM(BlockState[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
      byte var6 = 0;

      for (int var7 = 0; var7 < var5; var7++) {
         var6 += var2[var7] >= 0 ? 1 : 0;
      }

      if (var6 != var5 && var6 != 0) {
         int[] var13 = new int[var6];
         int[] var8 = new int[var6];
         int[] var9 = new int[var6];
         int[] var10 = new int[var6];
         int var11 = 0;
         int var12 = 0;

         while (var11 < var5) {
            if (var2[var11] >= 0) {
               var13[var12] = var1[var11];
               var8[var12] = var2[var11];
               var9[var12] = var3[var11];
               var10[var12++] = var4[var11];
            }

            var11++;
         }

         return mTLbaWlVjK(var0, var13, var8, var9, var10, var6);
      } else {
         return mTLbaWlVjK(var0, var1, var2, var3, var4, var5);
      }
   }

   private static CMlVTAbKUC muqQDsYJqd(
      String var0, BlockState[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8, int var9, boolean var10, Set<Integer> var11
   ) {
      CMlVTAbKUC var12 = mOVifEnODR(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      Int2ObjectOpenHashMap var13 = null;
      Int2IntOpenHashMap var14 = null;

      for (int var15 = 0; var15 < var6; var15++) {
         int var16 = var3[var15] - var9;
         if (var16 >= -3 && var16 <= -1) {
            BlockState var17 = var1[var5[var15]];
            if (!var17.m_60795_()
               && var17.m_60819_().m_76178_()
               && var17.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_)
               && !var17.m_204336_(BlockTags.f_13106_)
               && !var17.m_204336_(BlockTags.f_13035_)) {
               if (var13 == null) {
                  var13 = new Int2ObjectOpenHashMap();
                  var14 = new Int2IntOpenHashMap();
                  var14.defaultReturnValue(Integer.MIN_VALUE);
               }

               int var18 = mBwDeXnfWq(var2[var15] - var7, var4[var15] - var8);
               if (var16 > var14.get(var18)) {
                  var14.put(var18, var16);
                  var13.put(var18, var17);
               }
            }
         }
      }

      var12.ground = var13;
      if (var13 != null) {
         frewHNBDKP.incrementAndGet();
      }

      return var12;
   }

   public boolean mmCShnAtsE() {
      return this.ground != null;
   }

   private static CMlVTAbKUC mOVifEnODR(
      String var0, BlockState[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8, int var9, boolean var10, Set<Integer> var11
   ) {
      int var12 = 0;
      int var13 = 0;
      Object var14;
      if (var6 < 65536) {
         long[] var15 = new long[var6];
         int var16 = 0;

         for (int var17 = 0; var17 < var6; var17++) {
            int var18 = var2[var17] - var7;
            int var19 = var4[var17] - var8;
            int var20 = var3[var17] - var9;
            if (var20 >= 0 && var20 < 65536) {
               var15[var16++] = (long)mBwDeXnfWq(var18, var19) << 32 | (long)var20 << 16 | var17;
               var12 = Math.max(var12, Math.max(Math.abs(var18), Math.abs(var19)));
               var13 = Math.max(var13, var20 + 1);
            } else if (var20 >= 0) {
               var16 = -1;
               break;
            }
         }

         if (var16 >= 0 && !var10 && var11.isEmpty() && fhxYVxJMJi) {
            return mHuBbqCzsZ(var0, var15, var16, var1, var5, var12, var13);
         }

         var14 = var16 < 0 ? null : mMnQSmKUSi(var15, var16, var1, var5, var11);
      } else {
         var14 = null;
      }

      if (var14 == null) {
         var12 = 0;
         var13 = 0;
         Int2ObjectOpenHashMap var21 = new Int2ObjectOpenHashMap();

         for (int var23 = 0; var23 < var6; var23++) {
            int var26 = var2[var23] - var7;
            int var28 = var4[var23] - var8;
            int var29 = var3[var23] - var9;
            if (var29 >= 0) {
               ((List)var21.computeIfAbsent(mBwDeXnfWq(var26, var28), var0x -> new ArrayList())).add(new int[]{var29, var5[var23]});
               var12 = Math.max(var12, Math.max(Math.abs(var26), Math.abs(var28)));
               var13 = Math.max(var13, var29 + 1);
            }
         }

         Int2ObjectOpenHashMap var24 = new Int2ObjectOpenHashMap(var21.size());
         var21.forEach((var3x, var4x) -> {
            CMlVTAbKUC.NhSOjnmmxT var5x = mwSvZxgZfb(var4x, var1);
            boolean var6x = var11.contains(var3x) && var5x.spans().length > 0 && CMlVTAbKUC.NGKsgQXRqV.mYeDAhYZES(var5x.spans()[0].state());
            var24.put(var3x, var6x ? new CMlVTAbKUC.NhSOjnmmxT(var5x.spans(), var5x.top(), true) : var5x);
         });
         var14 = var24;
      }

      if (!var10) {
         return new CMlVTAbKUC(var0, (Int2ObjectMap<CMlVTAbKUC.NhSOjnmmxT>)var14, var12, var13);
      }

      int var22 = 2 * var12 + 1;
      int var25 = var12;
      CMlVTAbKUC.NhSOjnmmxT[][] var27 = new CMlVTAbKUC.NhSOjnmmxT[4][var22 * var22];
      var14.forEach((var3x, var4x) -> {
         short var5x = (short)(var3x >>> 16);
         short var6x = (short)var3x.intValue();

         for (int var7x = 0; var7x < 4; var7x++) {
            int var8x = mtqCPlJHte(var5x, var6x, var7x) + var25;
            int var9x = msbfDwfxWC(var5x, var6x, var7x) + var25;
            var27[var7x][var8x * var22 + var9x] = mepIHTIBjT(var4x, var7x);
         }
      });
      return new CMlVTAbKUC(var0, var27, var12, var13);
   }

   private static Int2ObjectMap<CMlVTAbKUC.NhSOjnmmxT> mMnQSmKUSi(long[] var0, int var1, BlockState[] var2, int[] var3, Set<Integer> var4) {
      Arrays.sort(var0, 0, var1);
      Int2ObjectOpenHashMap var5 = new Int2ObjectOpenHashMap();
      ArrayList var6 = new ArrayList();
      int var7 = 0;

      while (var7 < var1) {
         int var8 = (int)(var0[var7] >>> 32);
         var6.clear();
         int var9 = (int)(var0[var7] >>> 16) & 65535;
         int var10 = var3[(int)var0[var7] & 65535];
         int var11 = var9;

         int var12;
         for (var12 = var7 + 1; var12 < var1 && (int)(var0[var12] >>> 32) == var8; var12++) {
            int var13 = (int)(var0[var12] >>> 16) & 65535;
            int var14 = var3[(int)var0[var12] & 65535];
            if (var13 != var11 + 1 || var14 != var10) {
               var6.add(new CMlVTAbKUC.NPFGPetUSB(var9, var11 + 1, var2[var10]));
               var9 = var13;
               var10 = var14;
            }

            var11 = var13;
         }

         var6.add(new CMlVTAbKUC.NPFGPetUSB(var9, var11 + 1, var2[var10]));
         CMlVTAbKUC.NPFGPetUSB[] var15 = var6.toArray(new CMlVTAbKUC.NPFGPetUSB[0]);
         boolean var16 = !var4.isEmpty() && var4.contains(var8) && CMlVTAbKUC.NGKsgQXRqV.mYeDAhYZES(var15[0].state());
         var5.put(var8, new CMlVTAbKUC.NhSOjnmmxT(var15, var11 + 1, var16));
         var7 = var12;
      }

      return var5;
   }

   private static CMlVTAbKUC mHuBbqCzsZ(String var0, long[] var1, int var2, BlockState[] var3, int[] var4, int var5, int var6) {
      Arrays.sort(var1, 0, var2);
      int var7 = 0;

      for (int var8 = 0; var8 < var2; var8++) {
         if (var8 == 0 || (int)(var1[var8] >>> 32) != (int)(var1[var8 - 1] >>> 32)) {
            var7++;
         }
      }

      int[] var21 = new int[var7];
      int[] var9 = new int[var7 + 1];
      long[] var10 = new long[var2];
      int var11 = -1;
      int var12 = 0;
      int var13 = 0;

      while (var13 < var2) {
         int var14 = (int)(var1[var13] >>> 32);
         var21[++var11] = var14;
         var9[var11] = var12;
         int var15 = (int)(var1[var13] >>> 16) & 65535;
         int var16 = var4[(int)var1[var13] & 65535];
         int var17 = var15;

         int var18;
         for (var18 = var13 + 1; var18 < var2 && (int)(var1[var18] >>> 32) == var14; var18++) {
            int var19 = (int)(var1[var18] >>> 16) & 65535;
            int var20 = var4[(int)var1[var18] & 65535];
            if (var19 != var17 + 1 || var20 != var16) {
               var10[var12++] = (long)var15 << 40 | (long)(var17 + 1) << 16 | var16;
               var15 = var19;
               var16 = var20;
            }

            var17 = var19;
         }

         var10[var12++] = (long)var15 << 40 | (long)(var17 + 1) << 16 | var16;
         var13 = var18;
      }

      var9[var7] = var12;
      return new CMlVTAbKUC(var0, var21, var9, Arrays.copyOf(var10, var12), var3, var5, var6);
   }

   private static CMlVTAbKUC.NhSOjnmmxT mwSvZxgZfb(List<int[]> var0, BlockState[] var1) {
      var0.sort((var0x, var1x) -> Integer.compare(var0x[0], var1x[0]));
      ArrayList var2 = new ArrayList();
      int var3 = ((int[])var0.get(0))[0];
      int var4 = ((int[])var0.get(0))[1];
      int var5 = var3;

      for (int var6 = 1; var6 < var0.size(); var6++) {
         int var7 = ((int[])var0.get(var6))[0];
         int var8 = ((int[])var0.get(var6))[1];
         boolean var9 = var7 == var5 + 1;
         if (!var9 || var8 != var4) {
            var2.add(new CMlVTAbKUC.NPFGPetUSB(var3, var5 + 1, var1[var4]));
            var3 = var7;
            var4 = var8;
         }

         var5 = var7;
      }

      var2.add(new CMlVTAbKUC.NPFGPetUSB(var3, var5 + 1, var1[var4]));
      return new CMlVTAbKUC.NhSOjnmmxT(var2.toArray(new CMlVTAbKUC.NPFGPetUSB[0]), var5 + 1, false);
   }

   static CMlVTAbKUC.NhSOjnmmxT mepIHTIBjT(CMlVTAbKUC.NhSOjnmmxT var0, int var1) {
      if ((var1 & 3) == 0) {
         return var0;
      }

      Rotation var2 = Rotation.values()[var1 & 3];
      CMlVTAbKUC.NPFGPetUSB[] var3 = new CMlVTAbKUC.NPFGPetUSB[var0.spans().length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         CMlVTAbKUC.NPFGPetUSB var5 = var0.spans()[var4];
         var3[var4] = new CMlVTAbKUC.NPFGPetUSB(var5.bottom(), var5.top(), var5.state().m_60717_(var2));
      }

      return new CMlVTAbKUC.NhSOjnmmxT(var3, var0.top(), var0.rooted());
   }

   private static int mtqCPlJHte(int var0, int var1, int var2) {
      return switch (var2 & 3) {
         case 1 -> -var1;
         case 2 -> -var0;
         case 3 -> var1;
         default -> var0;
      };
   }

   private static int msbfDwfxWC(int var0, int var1, int var2) {
      return switch (var2 & 3) {
         case 1 -> var0;
         case 2 -> -var1;
         case 3 -> -var0;
         default -> var1;
      };
   }

   static final class NGKsgQXRqV {
      private NGKsgQXRqV() {
      }

      static BlockState mWEvmMpgbS(CompoundTag var0) {
         String var1 = var0.m_128441_("Name") ? var0.m_128461_("Name") : "minecraft:air";

         try {
            ResourceLocation var2 = new ResourceLocation(var1);
            Block var3 = (Block)BuiltInRegistries.f_256975_.m_7745_(var2);
            return var3 == null ? Blocks.f_50016_.m_49966_() : NbtUtils.m_247651_(BuiltInRegistries.f_256975_.m_255303_(), var0);
         } catch (RuntimeException var4) {
            SeedGenCore.LOGGER.warn("SGVulkanite could not read block {} from a tree template", var1);
            return Blocks.f_50016_.m_49966_();
         }
      }

      static boolean mYeDAhYZES(BlockState var0) {
         String var1 = BuiltInRegistries.f_256975_.m_7981_(var0.m_60734_()).m_135815_();
         return var1.endsWith("_log")
            || var1.endsWith("_stem")
            || var1.endsWith("_wood")
            || var1.endsWith("_hyphae")
            || var1.equals("mangrove_roots")
            || var1.equals("muddy_mangrove_roots");
      }
   }

   public record NPFGPetUSB(int bottom, int top, BlockState state) {
   }

   public record NXcJdiPQAa(int x, int z, int bottom, int top, BlockState state) {
   }

   public record NhSOjnmmxT(CMlVTAbKUC.NPFGPetUSB[] spans, int top, boolean rooted) {
      static final CMlVTAbKUC.NhSOjnmmxT EMPTY = new CMlVTAbKUC.NhSOjnmmxT(new CMlVTAbKUC.NPFGPetUSB[0], 0, false);

      public NhSOjnmmxT(CMlVTAbKUC.NPFGPetUSB[] var1, int var2) {
         this(var1, var2, false);
      }
   }
}
