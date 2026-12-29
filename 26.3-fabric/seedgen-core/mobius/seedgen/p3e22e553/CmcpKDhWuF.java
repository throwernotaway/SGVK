package mobius.seedgen.p3e22e553;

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
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public final class CmcpKDhWuF {
   private final Map<CmcpKDhWuF.NoMJdZqMJx, CmcpKDhWuF.NoMJdZqMJx[]> fgNgDZMPIP = new ConcurrentHashMap<>();
   private final String name;
   private final CmcpKDhWuF.NoMJdZqMJx[][] ftAuOPoXWg;
   private final Int2ObjectMap<CmcpKDhWuF.NoMJdZqMJx> columns;
   private final int fBTfIIlWKO;
   private final int feUuEIAcRO;
   private final int height;
   private final int[] faIHfSPycR;
   private final int[] fVmATcPFDk;
   private final long[] fWoEvGsKIp;
   private final BlockState[] palette;
   private Int2ObjectMap<BlockState> ground;
   private volatile CmcpKDhWuF.NpmSByoWNa[] fqakMVcIFP;
   public static final AtomicLong fjqmYDXBwE = new AtomicLong();
   public static final AtomicLong fSaFlgUBTi = new AtomicLong();
   private static final boolean frRPWsAllJ = !"false".equals(System.getProperty("seedgen.packedtemplates"));

   public BlockState mpdMsPDPGu(int var1, int var2, int var3) {
      if (this.ground != null && var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
         int var4 = -var1 & 3;
         return (BlockState)this.ground.get(mgPzrXigJW(mxuNinGrpp(var2, var3, var4), mEVOrxSqwz(var2, var3, var4)));
      } else {
         return null;
      }
   }

   private CmcpKDhWuF(String var1, CmcpKDhWuF.NoMJdZqMJx[][] var2, int var3, int var4) {
      this.name = var1;
      this.ftAuOPoXWg = var2;
      this.columns = null;
      this.faIHfSPycR = null;
      this.fVmATcPFDk = null;
      this.fWoEvGsKIp = null;
      this.palette = null;
      this.fBTfIIlWKO = 2 * var3 + 1;
      this.feUuEIAcRO = var3;
      this.height = var4;
   }

   private CmcpKDhWuF(String var1, Int2ObjectMap<CmcpKDhWuF.NoMJdZqMJx> var2, int var3, int var4) {
      this.name = var1;
      this.ftAuOPoXWg = null;
      this.columns = var2;
      this.faIHfSPycR = null;
      this.fVmATcPFDk = null;
      this.fWoEvGsKIp = null;
      this.palette = null;
      this.fBTfIIlWKO = 2 * var3 + 1;
      this.feUuEIAcRO = var3;
      this.height = var4;
   }

   private CmcpKDhWuF(String var1, int[] var2, int[] var3, long[] var4, BlockState[] var5, int var6, int var7) {
      this.name = var1;
      this.ftAuOPoXWg = null;
      this.columns = null;
      this.faIHfSPycR = var2;
      this.fVmATcPFDk = var3;
      this.fWoEvGsKIp = var4;
      this.palette = var5;
      this.fBTfIIlWKO = 2 * var6 + 1;
      this.feUuEIAcRO = var6;
      this.height = var7;
   }

   public String name() {
      return this.name;
   }

   public CmcpKDhWuF.NpmSByoWNa[] mYMAZlATEX() {
      CmcpKDhWuF.NpmSByoWNa[] var1 = this.fqakMVcIFP;
      if (var1 != null) {
         return var1;
      }

      ArrayList var2 = new ArrayList();

      for (int var3 = -this.feUuEIAcRO; var3 <= this.feUuEIAcRO; var3++) {
         for (int var4 = -this.feUuEIAcRO; var4 <= this.feUuEIAcRO; var4++) {
            CmcpKDhWuF.NoMJdZqMJx var5 = this.mVfcbKnWiv(0, var3, var4);
            if (var5 != null) {
               for (CmcpKDhWuF.NKsQsAJLgZ var9 : var5.spans()) {
                  BlockState var10 = var9.state();
                  if (var10 != null && var10.getLightEmission() > 1) {
                     var2.add(new CmcpKDhWuF.NpmSByoWNa(var3, var4, var9.bottom(), var9.top(), var10));
                  }
               }
            }
         }
      }

      return this.fqakMVcIFP = var2.toArray(new CmcpKDhWuF.NpmSByoWNa[0]);
   }

   public int mvNbURTxcw() {
      return this.feUuEIAcRO;
   }

   public int height() {
      return this.height;
   }

   public CmcpKDhWuF.NoMJdZqMJx mVfcbKnWiv(int var1, int var2, int var3) {
      if (this.ftAuOPoXWg != null) {
         int var13 = var2 + this.feUuEIAcRO;
         int var15 = var3 + this.feUuEIAcRO;
         return var13 >= 0 && var15 >= 0 && var13 < this.fBTfIIlWKO && var15 < this.fBTfIIlWKO
            ? this.ftAuOPoXWg[var1 & 3][var13 * this.fBTfIIlWKO + var15]
            : null;
      }

      if (this.faIHfSPycR == null) {
         if (var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
            int var12 = -var1 & 3;
            CmcpKDhWuF.NoMJdZqMJx var14 = (CmcpKDhWuF.NoMJdZqMJx)this.columns.get(mgPzrXigJW(mxuNinGrpp(var2, var3, var12), mEVOrxSqwz(var2, var3, var12)));
            return var14 != null && (var1 & 3) != 0
               ? this.fgNgDZMPIP
                  .computeIfAbsent(var14, var0 -> new CmcpKDhWuF.NoMJdZqMJx[]{var0, mgPRiEntJH(var0, 1), mgPRiEntJH(var0, 2), mgPRiEntJH(var0, 3)})[var1 & 3]
               : var14;
         } else {
            return null;
         }
      } else if (var2 >= -32768 && var2 <= 32767 && var3 >= -32768 && var3 <= 32767) {
         int var4 = -var1 & 3;
         int var5 = Arrays.binarySearch(this.faIHfSPycR, mgPzrXigJW(mxuNinGrpp(var2, var3, var4), mEVOrxSqwz(var2, var3, var4)));
         if (var5 < 0) {
            return null;
         }

         int var6 = this.fVmATcPFDk[var5];
         int var7 = this.fVmATcPFDk[var5 + 1];
         CmcpKDhWuF.NKsQsAJLgZ[] var8 = new CmcpKDhWuF.NKsQsAJLgZ[var7 - var6];

         for (int var9 = var6; var9 < var7; var9++) {
            long var10 = this.fWoEvGsKIp[var9];
            var8[var9 - var6] = new CmcpKDhWuF.NKsQsAJLgZ((int)(var10 >>> 40), (int)(var10 >>> 16) & 16777215, this.palette[(int)var10 & 65535]);
         }

         CmcpKDhWuF.NoMJdZqMJx var16 = new CmcpKDhWuF.NoMJdZqMJx(var8, var8[var8.length - 1].top(), false);
         return (var1 & 3) == 0 ? var16 : mgPRiEntJH(var16, var1 & 3);
      } else {
         return null;
      }
   }

   private static int mgPzrXigJW(int var0, int var1) {
      return (var0 & 65535) << 16 | var1 & 65535;
   }

   static CmcpKDhWuF mDgxDgztSF(String var0, List<BlockPos> var1, List<BlockState> var2) {
      return mPKaNFLzDQ(var0, var1, var2, null);
   }

   static CmcpKDhWuF mPKaNFLzDQ(String var0, List<BlockPos> var1, List<BlockState> var2, List<BlockPos> var3) {
      if (mVqAAaVbeP(var2)) {
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         moeRcVYhyK(var1, var2, var4, var5);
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
         var7[var11] = var14.getX();
         var8[var11] = var14.getY();
         var9[var11] = var14.getZ();
         var10[var11] = var13;
      }

      BlockState[] var18 = var17.toArray(new BlockState[0]);
      int[] var19 = mTDnnlyqoh(var18, var7, var8, var9, var10, var6);
      HashSet var20 = new HashSet();
      if (var3 != null) {
         for (BlockPos var15 : var3) {
            var20.add(mgPzrXigJW(var15.getX() - var19[0], var15.getZ() - var19[1]));
         }
      } else {
         for (int var22 = 0; var22 < var6; var22++) {
            if (var8[var22] == var19[2] && CmcpKDhWuF.NOoXfBSJll.mBJTrrVCIW(var18[var10[var22]])) {
               var20.add(mgPzrXigJW(var7[var22] - var19[0], var9[var22] - var19[1]));
            }
         }
      }

      return mQLqoSRkLc(var0, var18, var7, var8, var9, var10, var6, var19[0], var19[1], var19[2], true, var20);
   }

   static BlockState drawn(BlockState var0) {
      BlockState var1 = var0.getBlock().defaultBlockState();

      for (Property var3 : var0.getProperties()) {
         if (var3 instanceof IntegerProperty var4 && var3 != BlockStateProperties.DISTANCE) {
            var1 = (BlockState)var1.setValue(var4, (Integer)var0.getValue(var4));
         }
      }

      return var1;
   }

   static CmcpKDhWuF mNbBZTMpqV(String var0, List<BlockPos> var1, List<BlockState> var2, int var3) {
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
         var7[var12] = var15.getX();
         var8[var12] = var15.getY();
         var9[var12] = var15.getZ();
         var10[var12] = var14;
         var11 = Math.min(var11, var15.getY());
      }

      BlockState[] var16 = var5.toArray(new BlockState[0]);
      int[] var17 = mTDnnlyqoh(var16, var7, var8, var9, var10, var6);
      return mQLqoSRkLc(var0, var16, var7, var8, var9, var10, var6, var17[0], var17[1], var11 - var3, true, Set.of());
   }

   static CmcpKDhWuF mYeRmhqLJC(String var0, List<BlockPos> var1, List<BlockState> var2, int var3) {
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
         var7[var15] = var18.getX();
         var8[var15] = var18.getY();
         var9[var15] = var18.getZ();
         var10[var15] = var17;
         var11 = Math.min(var11, var7[var15]);
         var12 = Math.max(var12, var7[var15]);
         var13 = Math.min(var13, var9[var15]);
         var14 = Math.max(var14, var9[var15]);
      }

      return mQLqoSRkLc(var0, var5.toArray(new BlockState[0]), var7, var8, var9, var10, var6, (var11 + var12) / 2, (var13 + var14) / 2, var3, true, Set.of());
   }

   private static boolean mVqAAaVbeP(List<BlockState> var0) {
      for (BlockState var2 : var0) {
         if (var2.is(BlockTags.CORALS) || var2.is(BlockTags.WALL_CORALS)) {
            return true;
         }
      }

      return false;
   }

   private static void moeRcVYhyK(List<BlockPos> var0, List<BlockState> var1, List<BlockPos> var2, List<BlockState> var3) {
      for (int var4 = 0; var4 < var1.size(); var4++) {
         BlockState var5 = (BlockState)var1.get(var4);
         if (!var5.is(BlockTags.CORALS) && !var5.is(BlockTags.WALL_CORALS)) {
            var2.add((BlockPos)var0.get(var4));
            var3.add(var5);
         }
      }
   }

   static CmcpKDhWuF mbXAOBsxSz(String var0, List<BlockPos> var1, List<BlockState> var2) {
      if (mVqAAaVbeP(var2)) {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         moeRcVYhyK(var1, var2, var3, var4);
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
         var6[var10] = var13.getX();
         var7[var10] = var13.getY();
         var8[var10] = var13.getZ();
         var9[var10] = var12;
      }

      return mQLqoSRkLc(var0, var15.toArray(new BlockState[0]), var6, var7, var8, var9, var5, 0, 0, 0, false, Set.of());
   }

   private static int[] mkhuwFGzKR(BlockState[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
      int var6 = Integer.MAX_VALUE;
      long var7 = 0L;
      long var9 = 0L;
      int var11 = 0;

      for (int var12 = 0; var12 < var5; var12++) {
         if (CmcpKDhWuF.NOoXfBSJll.mBJTrrVCIW(var0[var4[var12]])) {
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

   private static int[] mTDnnlyqoh(BlockState[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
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

         return mkhuwFGzKR(var0, var13, var8, var9, var10, var6);
      } else {
         return mkhuwFGzKR(var0, var1, var2, var3, var4, var5);
      }
   }

   private static CmcpKDhWuF mQLqoSRkLc(
      String var0, BlockState[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8, int var9, boolean var10, Set<Integer> var11
   ) {
      CmcpKDhWuF var12 = mPLOOGgafW(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      Int2ObjectOpenHashMap var13 = null;
      Int2IntOpenHashMap var14 = null;

      for (int var15 = 0; var15 < var6; var15++) {
         int var16 = var3[var15] - var9;
         if (var16 >= -3 && var16 <= -1) {
            BlockState var17 = var1[var5[var15]];
            if (!var17.isAir() && var17.getFluidState().isEmpty() && var17.isSolidRender() && !var17.is(BlockTags.LOGS) && !var17.is(BlockTags.LEAVES)) {
               if (var13 == null) {
                  var13 = new Int2ObjectOpenHashMap();
                  var14 = new Int2IntOpenHashMap();
                  var14.defaultReturnValue(Integer.MIN_VALUE);
               }

               int var18 = mgPzrXigJW(var2[var15] - var7, var4[var15] - var8);
               if (var16 > var14.get(var18)) {
                  var14.put(var18, var16);
                  var13.put(var18, var17);
               }
            }
         }
      }

      var12.ground = var13;
      if (var13 != null) {
         fjqmYDXBwE.incrementAndGet();
      }

      return var12;
   }

   public boolean mOcjpOjAzp() {
      return this.ground != null;
   }

   private static CmcpKDhWuF mPLOOGgafW(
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
               var15[var16++] = (long)mgPzrXigJW(var18, var19) << 32 | (long)var20 << 16 | var17;
               var12 = Math.max(var12, Math.max(Math.abs(var18), Math.abs(var19)));
               var13 = Math.max(var13, var20 + 1);
            } else if (var20 >= 0) {
               var16 = -1;
               break;
            }
         }

         if (var16 >= 0 && !var10 && var11.isEmpty() && frRPWsAllJ) {
            return mxjRuUQpyc(var0, var15, var16, var1, var5, var12, var13);
         }

         var14 = var16 < 0 ? null : mqjXqXgyuy(var15, var16, var1, var5, var11);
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
               ((List)var21.computeIfAbsent(mgPzrXigJW(var26, var28), var0x -> new ArrayList())).add(new int[]{var29, var5[var23]});
               var12 = Math.max(var12, Math.max(Math.abs(var26), Math.abs(var28)));
               var13 = Math.max(var13, var29 + 1);
            }
         }

         Int2ObjectOpenHashMap var24 = new Int2ObjectOpenHashMap(var21.size());
         var21.forEach((var3x, var4x) -> {
            CmcpKDhWuF.NoMJdZqMJx var5x = mxbmMrplJq(var4x, var1);
            boolean var6x = var11.contains(var3x) && var5x.spans().length > 0 && CmcpKDhWuF.NOoXfBSJll.mBJTrrVCIW(var5x.spans()[0].state());
            var24.put(var3x, var6x ? new CmcpKDhWuF.NoMJdZqMJx(var5x.spans(), var5x.top(), true) : var5x);
         });
         var14 = var24;
      }

      if (!var10) {
         return new CmcpKDhWuF(var0, (Int2ObjectMap<CmcpKDhWuF.NoMJdZqMJx>)var14, var12, var13);
      }

      int var22 = 2 * var12 + 1;
      int var25 = var12;
      CmcpKDhWuF.NoMJdZqMJx[][] var27 = new CmcpKDhWuF.NoMJdZqMJx[4][var22 * var22];
      var14.forEach((var3x, var4x) -> {
         short var5x = (short)(var3x >>> 16);
         short var6x = (short)var3x;

         for (int var7x = 0; var7x < 4; var7x++) {
            int var8x = mxuNinGrpp(var5x, var6x, var7x) + var25;
            int var9x = mEVOrxSqwz(var5x, var6x, var7x) + var25;
            var27[var7x][var8x * var22 + var9x] = mgPRiEntJH(var4x, var7x);
         }
      });
      return new CmcpKDhWuF(var0, var27, var12, var13);
   }

   private static Int2ObjectMap<CmcpKDhWuF.NoMJdZqMJx> mqjXqXgyuy(long[] var0, int var1, BlockState[] var2, int[] var3, Set<Integer> var4) {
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
               var6.add(new CmcpKDhWuF.NKsQsAJLgZ(var9, var11 + 1, var2[var10]));
               var9 = var13;
               var10 = var14;
            }

            var11 = var13;
         }

         var6.add(new CmcpKDhWuF.NKsQsAJLgZ(var9, var11 + 1, var2[var10]));
         CmcpKDhWuF.NKsQsAJLgZ[] var15 = var6.toArray(new CmcpKDhWuF.NKsQsAJLgZ[0]);
         boolean var16 = !var4.isEmpty() && var4.contains(var8) && CmcpKDhWuF.NOoXfBSJll.mBJTrrVCIW(var15[0].state());
         var5.put(var8, new CmcpKDhWuF.NoMJdZqMJx(var15, var11 + 1, var16));
         var7 = var12;
      }

      return var5;
   }

   private static CmcpKDhWuF mxjRuUQpyc(String var0, long[] var1, int var2, BlockState[] var3, int[] var4, int var5, int var6) {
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
      return new CmcpKDhWuF(var0, var21, var9, Arrays.copyOf(var10, var12), var3, var5, var6);
   }

   private static CmcpKDhWuF.NoMJdZqMJx mxbmMrplJq(List<int[]> var0, BlockState[] var1) {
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
            var2.add(new CmcpKDhWuF.NKsQsAJLgZ(var3, var5 + 1, var1[var4]));
            var3 = var7;
            var4 = var8;
         }

         var5 = var7;
      }

      var2.add(new CmcpKDhWuF.NKsQsAJLgZ(var3, var5 + 1, var1[var4]));
      return new CmcpKDhWuF.NoMJdZqMJx(var2.toArray(new CmcpKDhWuF.NKsQsAJLgZ[0]), var5 + 1, false);
   }

   static CmcpKDhWuF.NoMJdZqMJx mgPRiEntJH(CmcpKDhWuF.NoMJdZqMJx var0, int var1) {
      if ((var1 & 3) == 0) {
         return var0;
      }

      Rotation var2 = Rotation.values()[var1 & 3];
      CmcpKDhWuF.NKsQsAJLgZ[] var3 = new CmcpKDhWuF.NKsQsAJLgZ[var0.spans().length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         CmcpKDhWuF.NKsQsAJLgZ var5 = var0.spans()[var4];
         var3[var4] = new CmcpKDhWuF.NKsQsAJLgZ(var5.bottom(), var5.top(), var5.state().rotate(var2));
      }

      return new CmcpKDhWuF.NoMJdZqMJx(var3, var0.top(), var0.rooted());
   }

   private static int mxuNinGrpp(int var0, int var1, int var2) {
      return switch (var2 & 3) {
         case 1 -> -var1;
         case 2 -> -var0;
         case 3 -> var1;
         default -> var0;
      };
   }

   private static int mEVOrxSqwz(int var0, int var1, int var2) {
      return switch (var2 & 3) {
         case 1 -> var0;
         case 2 -> -var1;
         case 3 -> -var0;
         default -> var1;
      };
   }

   public record NKsQsAJLgZ(int bottom, int top, BlockState state) {
   }

   static final class NOoXfBSJll {
      private NOoXfBSJll() {
      }

      static BlockState mcPgrOoOnZ(CompoundTag var0) {
         String var1 = var0.contains("Name") ? var0.getStringOr("Name", "") : "minecraft:air";

         try {
            Identifier var2 = Identifier.parse(var1);
            Block var3 = (Block)BuiltInRegistries.BLOCK.getValue(var2);
            return var3 == null ? Blocks.AIR.defaultBlockState() : NbtUtils.readBlockState(BuiltInRegistries.BLOCK, var0);
         } catch (RuntimeException var4) {
            SeedGenCore.LOGGER.warn("SGVulkanite could not read block {} from a tree template", var1);
            return Blocks.AIR.defaultBlockState();
         }
      }

      static boolean mBJTrrVCIW(BlockState var0) {
         String var1 = BuiltInRegistries.BLOCK.getKey(var0.getBlock()).getPath();
         return var1.endsWith("_log")
            || var1.endsWith("_stem")
            || var1.endsWith("_wood")
            || var1.endsWith("_hyphae")
            || var1.equals("mangrove_roots")
            || var1.equals("muddy_mangrove_roots");
      }
   }

   public record NoMJdZqMJx(CmcpKDhWuF.NKsQsAJLgZ[] spans, int top, boolean rooted) {
      static final CmcpKDhWuF.NoMJdZqMJx EMPTY = new CmcpKDhWuF.NoMJdZqMJx(new CmcpKDhWuF.NKsQsAJLgZ[0], 0, false);

      public NoMJdZqMJx(CmcpKDhWuF.NKsQsAJLgZ[] var1, int var2) {
         this(var1, var2, false);
      }
   }

   public record NpmSByoWNa(int x, int z, int bottom, int top, BlockState state) {
   }
}
