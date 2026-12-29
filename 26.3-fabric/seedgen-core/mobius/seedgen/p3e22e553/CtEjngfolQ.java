package mobius.seedgen.p3e22e553;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public enum CtEjngfolQ implements CHzmbJPuby {
   OAK(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 4, 2, 2.4F, 4, CtEjngfolQ.Profile.BLOB),
   BIRCH(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 2.2F, 4, CtEjngfolQ.Profile.BLOB),
   SPRUCE(Blocks.SPRUCE_LOG, Blocks.SPRUCE_LEAVES, 5, 3, 2.5F, 6, CtEjngfolQ.Profile.CONE),
   MEGA_SPRUCE(Blocks.SPRUCE_LOG, Blocks.SPRUCE_LEAVES, 13, 8, 3.2F, 15, CtEjngfolQ.Profile.CONE),
   JUNGLE(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 4, 8, 2.2F, 3, CtEjngfolQ.Profile.BLOB),
   MEGA_JUNGLE(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 14, 12, 2.6F, 3, CtEjngfolQ.Profile.BLOB),
   ACACIA(Blocks.ACACIA_LOG, Blocks.ACACIA_LEAVES, 6, 3, 4.0F, 1, CtEjngfolQ.Profile.PLATE),
   DARK_OAK(Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, 6, 2, 3.4F, 4, CtEjngfolQ.Profile.BLOB),
   PALE_OAK(Blocks.PALE_OAK_LOG, Blocks.PALE_OAK_LEAVES, 6, 2, 3.4F, 4, CtEjngfolQ.Profile.BLOB),
   CHERRY(Blocks.CHERRY_LOG, Blocks.CHERRY_LEAVES, 7, 1, 4.6F, 5, CtEjngfolQ.Profile.BLOB),
   MANGROVE(Blocks.MANGROVE_LOG, Blocks.MANGROVE_LEAVES, 3, 2, 4.2F, 2, CtEjngfolQ.Profile.PLATE),
   SWAMP_OAK(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 5, 3, 3.0F, 3, CtEjngfolQ.Profile.BLOB),
   CACTUS(Blocks.CACTUS, Blocks.CACTUS, 3, 1, 0.6F, 0, CtEjngfolQ.Profile.PLATE),
   BAMBOO(Blocks.BAMBOO_BLOCK, Blocks.BAMBOO_BLOCK, 12, 4, 0.7F, 0, CtEjngfolQ.Profile.PLATE),
   RED_MUSHROOM(Blocks.MUSHROOM_STEM, Blocks.RED_MUSHROOM_BLOCK, 5, 2, 2.6F, 1, CtEjngfolQ.Profile.PLATE),
   ISLAND_RED_MUSHROOM(Blocks.MUSHROOM_STEM, Blocks.RED_MUSHROOM_BLOCK, 6, 3, 3.0F, 2, CtEjngfolQ.Profile.PLATE),
   BROWN_MUSHROOM(Blocks.MUSHROOM_STEM, Blocks.BROWN_MUSHROOM_BLOCK, 4, 1, 3.2F, 1, CtEjngfolQ.Profile.PLATE),
   JUNGLE_BUSH(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 1, 0, 2.0F, 2, CtEjngfolQ.Profile.BLOB),
   ICE_SPIKE(Blocks.PACKED_ICE, Blocks.PACKED_ICE, 8, 16, 1.5F, 8, CtEjngfolQ.Profile.CONE),
   ICEBERG(Blocks.PACKED_ICE, Blocks.PACKED_ICE, 0, 0, 8.0F, 11, CtEjngfolQ.Profile.CONE),
   BLUE_ICEBERG(Blocks.BLUE_ICE, Blocks.PACKED_ICE, 0, 0, 10.0F, 14, CtEjngfolQ.Profile.CONE);

   private final BlockState log;
   private final BlockState leaves;
   private final int trunkHeight;
   private final int trunkVariation;
   private final float canopyRadius;
   private final int canopyHeight;
   private final CtEjngfolQ.Profile profile;

   @Override
   public int sinkDepth() {
      return 0;
   }

   @Override
   public boolean floats() {
      return this == ICEBERG || this == BLUE_ICEBERG;
   }

   CtEjngfolQ(Block nullxx, Block nullxxx, int nullxxxx, int nullxxxxx, float nullxxxxxx, int nullxxxxxxx, CtEjngfolQ.Profile nullxxxxxxxx) {
      this.log = nullxx.defaultBlockState();
      this.leaves = nullxxx.defaultBlockState();
      this.trunkHeight = nullxxxx;
      this.trunkVariation = nullxxxxx;
      this.canopyRadius = nullxxxxxx;
      this.canopyHeight = nullxxxxxxx;
      this.profile = nullxxxxxxxx;
   }

   @Override
   public BlockState log() {
      return this.log;
   }

   @Override
   public BlockState leaves() {
      return this.leaves;
   }

   @Override
   public float canopyRadius() {
      return this.canopyRadius;
   }

   @Override
   public int trunkHeightFor(float var1) {
      return this.trunkHeight + (int)(var1 * (this.trunkVariation + 1));
   }

   @Override
   public float canopyTopAt(float var1) {
      return canopyTop(this.profile, var1, this.canopyRadius, this.canopyHeight);
   }

   @Override
   public float canopyBottomAt(float var1) {
      return canopyBottom(this.profile, var1, this.canopyRadius, this.canopyHeight);
   }

   @Override
   public CGuRROLzxf.NjHhJotulO captures() {
      return CGuRROLzxf.moFZPLAmxj(this);
   }

   static float canopyTop(CtEjngfolQ.Profile var0, float var1, float var2, int var3) {
      if (var1 > var2) {
         return -1.0F;
      }

      float var4 = var1 / var2;

      return switch (var0) {
         case BLOB -> var3 * (float)Math.sqrt(Math.max(0.0, 1.0 - var4 * var4));
         case CONE -> var3 * (1.0F - var4);
         case PLATE -> Math.max(1, var3);
      };
   }

   static float canopyBottom(CtEjngfolQ.Profile var0, float var1, float var2, int var3) {
      if (var0 != CtEjngfolQ.Profile.BLOB) {
         return 0.0F;
      }

      float var4 = var1 / var2;
      return -var3 * 0.4F * (float)Math.sqrt(Math.max(0.0, 1.0 - var4 * var4));
   }

   public enum Profile {
      BLOB,
      CONE,
      PLATE;
   }
}
