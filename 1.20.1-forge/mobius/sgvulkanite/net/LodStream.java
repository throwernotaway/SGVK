package mobius.sgvulkanite.net;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntFunction;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CbtZMaEVcB;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.net.wire.StreamCodec;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import net.minecraft.core.Holder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class LodStream {
   public static final int MAX_ASK = 128;
   public static final int MAX_BUILD_ASK = 64;
   public static final int MAX_BUILD_LIST = 2048;

   private LodStream() {
   }

   public record BuildAsk(String dimension, long[] keys) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.BuildAsk> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "build_ask"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.BuildAsk> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.m_130130_(var1.keys.length);

         for (long var5 : var1.keys) {
            var0.writeLong(var5);
         }
      }, var0 -> {
         String var1 = var0.m_130136_(256);
         long[] var2 = new long[Math.min(var0.m_130242_(), 64)];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = var0.readLong();
         }

         return new LodStream.BuildAsk(var1, var2);
      });

      @Override
      public CustomPacketPayload.Type<LodStream.BuildAsk> type() {
         return TYPE;
      }
   }

   public record BuildChunk(String dimension, long key, byte[] data) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.BuildChunk> TYPE = new CustomPacketPayload.Type<>(
         new ResourceLocation("sgvulkanite", "build_chunk")
      );
      public static final StreamCodec<FriendlyByteBuf, LodStream.BuildChunk> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.writeLong(var1.key);
         var0.m_130087_(var1.data);
      }, var0 -> new LodStream.BuildChunk(var0.m_130136_(256), var0.readLong(), var0.m_130101_(1048576)));

      @Override
      public CustomPacketPayload.Type<LodStream.BuildChunk> type() {
         return TYPE;
      }
   }

   public record BuildsList(String dimension, long world, long upTo, boolean done, long[] keys) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.BuildsList> TYPE = new CustomPacketPayload.Type<>(
         new ResourceLocation("sgvulkanite", "builds_list")
      );
      public static final StreamCodec<FriendlyByteBuf, LodStream.BuildsList> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.writeLong(var1.world);
         var0.writeLong(var1.upTo);
         var0.writeBoolean(var1.done);
         var0.m_130130_(var1.keys.length);

         for (long var5 : var1.keys) {
            var0.writeLong(var5);
         }
      }, var0 -> {
         String var1 = var0.m_130136_(256);
         long var2 = var0.readLong();
         long var4 = var0.readLong();
         boolean var6 = var0.readBoolean();
         long[] var7 = new long[Math.min(var0.m_130242_(), 2048)];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var7[var8] = var0.readLong();
         }

         return new LodStream.BuildsList(var1, var2, var4, var6, var7);
      });

      @Override
      public CustomPacketPayload.Type<LodStream.BuildsList> type() {
         return TYPE;
      }
   }

   public record BuildsSince(String dimension, long world, long stamp) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.BuildsSince> TYPE = new CustomPacketPayload.Type<>(
         new ResourceLocation("sgvulkanite", "builds_since")
      );
      public static final StreamCodec<FriendlyByteBuf, LodStream.BuildsSince> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.writeLong(var1.world);
         var0.writeLong(var1.stamp);
      }, var0 -> new LodStream.BuildsSince(var0.m_130136_(256), var0.readLong(), var0.readLong()));

      @Override
      public CustomPacketPayload.Type<LodStream.BuildsSince> type() {
         return TYPE;
      }
   }

   public record Laid(int minX, int minZ, int maxX, int maxZ) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.Laid> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "laid_out"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.Laid> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130130_(var1.minX);
         var0.m_130130_(var1.minZ);
         var0.m_130130_(var1.maxX);
         var0.m_130130_(var1.maxZ);
      }, var0 -> new LodStream.Laid(var0.m_130242_(), var0.m_130242_(), var0.m_130242_(), var0.m_130242_()));

      @Override
      public CustomPacketPayload.Type<LodStream.Laid> type() {
         return TYPE;
      }
   }

   public record MadeHere() implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.MadeHere> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "made_here"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.MadeHere> CODEC = StreamCodec.of((var0, var1) -> {}, var0 -> new LodStream.MadeHere());

      @Override
      public CustomPacketPayload.Type<LodStream.MadeHere> type() {
         return TYPE;
      }
   }

   public record NotDrawn(String dimension, String reason) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.NotDrawn> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "not_drawn"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.NotDrawn> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.m_130070_(var1.reason);
      }, var0 -> new LodStream.NotDrawn(var0.m_130136_(256), var0.m_130136_(1024)));

      @Override
      public CustomPacketPayload.Type<LodStream.NotDrawn> type() {
         return TYPE;
      }
   }

   public record RealList(String dimension, long[] keys) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.RealList> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "real_list"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.RealList> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130070_(var1.dimension);
         var0.m_130130_(var1.keys.length);

         for (long var5 : var1.keys) {
            var0.writeLong(var5);
         }
      }, var0 -> {
         String var1 = var0.m_130136_(256);
         long[] var2 = new long[Math.min(var0.m_130242_(), 2048)];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = var0.readLong();
         }

         return new LodStream.RealList(var1, var2);
      });

      @Override
      public CustomPacketPayload.Type<LodStream.RealList> type() {
         return TYPE;
      }
   }

   public record TileAsk(long[] keys) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.TileAsk> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "tile_ask"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.TileAsk> CODEC = StreamCodec.of((var0, var1) -> {
         var0.m_130130_(var1.keys.length);

         for (long var5 : var1.keys) {
            var0.writeLong(var5);
         }
      }, var0 -> {
         int var1 = Math.min(var0.m_130242_(), 128);
         long[] var2 = new long[var1];

         for (int var3 = 0; var3 < var1; var3++) {
            var2[var3] = var0.readLong();
         }

         return new LodStream.TileAsk(var2);
      });

      @Override
      public CustomPacketPayload.Type<LodStream.TileAsk> type() {
         return TYPE;
      }
   }

   public record TileData(long key, boolean complete, byte[] data) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<LodStream.TileData> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation("sgvulkanite", "tile"));
      public static final StreamCodec<FriendlyByteBuf, LodStream.TileData> CODEC = StreamCodec.of((var0, var1) -> {
         var0.writeLong(var1.key);
         var0.writeBoolean(var1.complete);
         var0.m_130087_(var1.data);
      }, var0 -> new LodStream.TileData(var0.readLong(), var0.readBoolean(), var0.m_130101_(1048576)));

      @Override
      public CustomPacketPayload.Type<LodStream.TileData> type() {
         return TYPE;
      }

      public boolean none() {
         return this.data.length == 0;
      }
   }

   public static final class Writer implements COGRzFzblz.NZKBScwbjs {
      private int originX;
      private int originZ;
      private int stride;
      private final int[][] spans = new int[1024][];
      private final int[] counts = new int[1024];
      private final Map<BlockState, Integer> states = new HashMap<>();
      private final Map<Holder<Biome>, Integer> biomes = new HashMap<>();
      private final List<Integer> stateList = new ArrayList<>();
      private final List<String> biomeList = new ArrayList<>();
      private final Deflater deflater = new Deflater(-1);
      public final int[] edgeTops = new int[204];
      public boolean edgeTopsKnown;

      public void begin(int var1, int var2, int var3) {
         this.originX = var1;
         this.originZ = var2;
         this.stride = var3;
         this.edgeTopsKnown = false;
         Arrays.fill(this.counts, 0);
         this.states.clear();
         this.biomes.clear();
         this.stateList.clear();
         this.biomeList.clear();
      }

      @Override
      public boolean wantsChunk(int var1, int var2) {
         return true;
      }

      @Override
      public void column(int var1, int var2, int var3, CbtZMaEVcB var4) {
         int var5 = Math.floorDiv(var1 - this.originX, this.stride);
         int var6 = Math.floorDiv(var2 - this.originZ, this.stride);
         if (var5 >= 0 && var6 >= 0 && var5 < 32 && var6 < 32) {
            int var7 = var6 << 5 | var5;
            int var8 = var4.count();
            int[] var9 = this.spans[var7];
            if (var9 == null || var9.length < var8 * 4) {
               var9 = new int[Math.max(16, var8 * 4)];
               this.spans[var7] = var9;
            }

            for (int var10 = 0; var10 < var8; var10++) {
               BlockState var11 = var4.state(var10);
               Holder var12 = var4.mRrcQXCDOe(var10);
               Integer var13 = this.states.get(var11);
               if (var13 == null) {
                  var13 = this.stateList.size();
                  this.states.put(var11, var13);
                  this.stateList.add(Block.f_49791_.m_7447_(var11));
               }

               Integer var14 = this.biomes.get(var12);
               if (var14 == null) {
                  var14 = this.biomeList.size();
                  this.biomes.put(var12, var14);
                  this.biomeList.add(var12.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("minecraft:plains"));
               }

               var9[var10 * 4] = var4.maXKElgpKA(var10);
               var9[var10 * 4 + 1] = var4.top(var10) - var4.maXKElgpKA(var10);
               var9[var10 * 4 + 2] = var13;
               var9[var10 * 4 + 3] = var14 << 8 | var4.mbifFCStvl(var10) & 0xFF;
            }

            this.counts[var7] = var8;
         }
      }

      @Override
      public void chunkFinished(int var1, int var2) {
      }

      public byte[] fromColumns(CwXxShgCBY var1, IntFunction<BlockState> var2, IntFunction<Holder<Biome>> var3) {
         this.begin(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe);

         for (int var4 = 0; var4 < 1024; var4++) {
            int var5 = var1.mYubXIDqBc(var4);
            int var6 = var1.mjQlFnEiMu(var4);
            int var7 = var6 - var5;
            int[] var8 = this.spans[var4];
            if (var8 == null || var8.length < var7 * 4) {
               var8 = new int[Math.max(16, var7 * 4)];
               this.spans[var4] = var8;
            }

            for (int var9 = 0; var9 < var7; var9++) {
               int var10 = var5 + var9;
               BlockState var11 = (BlockState)var2.apply(var1.mzEAWjwUjf(var10));
               Integer var12 = this.states.get(var11);
               if (var12 == null) {
                  var12 = this.stateList.size();
                  this.states.put(var11, var12);
                  this.stateList.add(Block.f_49791_.m_7447_(var11));
               }

               Holder var13 = (Holder)var3.apply(var1.mwxkLEXWJX(var10) & 0xFF);
               Integer var14 = var13 == null ? null : this.biomes.get(var13);
               if (var14 == null) {
                  var14 = this.biomeList.size();
                  if (var13 != null) {
                     this.biomes.put(var13, var14);
                  }

                  this.biomeList
                     .add(var13 == null ? "minecraft:plains" : var13.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("minecraft:plains"));
               }

               var8[var9 * 4] = var1.mYZIOOrRhy(var10) - var1.minY;
               var8[var9 * 4 + 1] = var1.top(var10) - var1.mYZIOOrRhy(var10);
               var8[var9 * 4 + 2] = var12;
               var8[var9 * 4 + 3] = var14 << 8 | var1.mLHbmuFbYH(var10) & 0xFF;
            }

            this.counts[var4] = var7;
         }

         this.edgeTopsKnown = var1.ffkGyRpAKO;
         System.arraycopy(var1.frgJDEzcSn, 0, this.edgeTops, 0, this.edgeTops.length);
         return this.finish();
      }

      public byte[] finish() {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream(16384);
         this.deflater.reset();

         try (DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(new DeflaterOutputStream(var1, this.deflater, 8192), 65536))) {
            varInt(var2, this.stateList.size());

            for (int var4 : this.stateList) {
               varInt(var2, var4);
            }

            varInt(var2, this.biomeList.size());

            for (String var13 : this.biomeList) {
               var2.writeUTF(var13);
            }

            for (int var11 = 0; var11 < 1024; var11++) {
               int var14 = this.counts[var11];
               varInt(var2, var14);
               int[] var5 = this.spans[var11];

               for (int var6 = 0; var6 < var14; var6++) {
                  varInt(var2, var5[var6 * 4]);
                  varInt(var2, var5[var6 * 4 + 1]);
                  varInt(var2, var5[var6 * 4 + 2]);
                  varInt(var2, var5[var6 * 4 + 3] >>> 8);
                  var2.writeByte(var5[var6 * 4 + 3] & 0xFF);
               }
            }

            if (this.edgeTopsKnown) {
               var2.writeByte(1);

               for (int var17 : this.edgeTops) {
                  varInt(var2, var17 << 1 ^ var17 >> 31);
               }
            }
         } catch (IOException var9) {
            throw new IllegalStateException(var9);
         }

         return var1.toByteArray();
      }

      private static void varInt(DataOutputStream var0, int var1) throws IOException {
         while ((var1 & -128) != 0) {
            var0.writeByte(var1 & 127 | 128);
            var1 >>>= 7;
         }

         var0.writeByte(var1);
      }
   }
}
