package mobius.seedgen.pc67daf3f;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public enum CFJEmhErmA implements CdWbeBQrIi {
   OAK(Blocks.f_49999_, Blocks.f_50050_, 4, 2, 2.4F, 4, CFJEmhErmA.Profile.BLOB),
   BIRCH(Blocks.f_50001_, Blocks.f_50052_, 5, 2, 2.2F, 4, CFJEmhErmA.Profile.BLOB),
   SPRUCE(Blocks.f_50000_, Blocks.f_50051_, 5, 3, 2.5F, 6, CFJEmhErmA.Profile.CONE),
   MEGA_SPRUCE(Blocks.f_50000_, Blocks.f_50051_, 13, 8, 3.2F, 15, CFJEmhErmA.Profile.CONE),
   JUNGLE(Blocks.f_50002_, Blocks.f_50053_, 4, 8, 2.2F, 3, CFJEmhErmA.Profile.BLOB),
   MEGA_JUNGLE(Blocks.f_50002_, Blocks.f_50053_, 14, 12, 2.6F, 3, CFJEmhErmA.Profile.BLOB),
   ACACIA(Blocks.f_50003_, Blocks.f_50054_, 6, 3, 4.0F, 1, CFJEmhErmA.Profile.PLATE),
   DARK_OAK(Blocks.f_50004_, Blocks.f_50055_, 6, 2, 3.4F, 4, CFJEmhErmA.Profile.BLOB),
   CHERRY(Blocks.f_271170_, Blocks.f_271115_, 7, 1, 4.6F, 5, CFJEmhErmA.Profile.BLOB),
   MANGROVE(Blocks.f_220832_, Blocks.f_220838_, 3, 2, 4.2F, 2, CFJEmhErmA.Profile.PLATE),
   SWAMP_OAK(Blocks.f_49999_, Blocks.f_50050_, 5, 3, 3.0F, 3, CFJEmhErmA.Profile.BLOB),
   CACTUS(Blocks.f_50128_, Blocks.f_50128_, 3, 1, 0.6F, 0, CFJEmhErmA.Profile.PLATE),
   BAMBOO(Blocks.f_256831_, Blocks.f_256831_, 12, 4, 0.7F, 0, CFJEmhErmA.Profile.PLATE),
   RED_MUSHROOM(Blocks.f_50182_, Blocks.f_50181_, 5, 2, 2.6F, 1, CFJEmhErmA.Profile.PLATE),
   ISLAND_RED_MUSHROOM(Blocks.f_50182_, Blocks.f_50181_, 6, 3, 3.0F, 2, CFJEmhErmA.Profile.PLATE),
   BROWN_MUSHROOM(Blocks.f_50182_, Blocks.f_50180_, 4, 1, 3.2F, 1, CFJEmhErmA.Profile.PLATE),
   JUNGLE_BUSH(Blocks.f_50002_, Blocks.f_50053_, 1, 0, 2.0F, 2, CFJEmhErmA.Profile.BLOB),
   ICE_SPIKE(Blocks.f_50354_, Blocks.f_50354_, 8, 16, 1.5F, 8, CFJEmhErmA.Profile.CONE),
   ICEBERG(Blocks.f_50354_, Blocks.f_50354_, 0, 0, 8.0F, 11, CFJEmhErmA.Profile.CONE),
   BLUE_ICEBERG(Blocks.f_50568_, Blocks.f_50354_, 0, 0, 10.0F, 14, CFJEmhErmA.Profile.CONE);

   private final BlockState log;
   private final BlockState leaves;
   private final int trunkHeight;
   private final int trunkVariation;
   private final float canopyRadius;
   private final int canopyHeight;
   private final CFJEmhErmA.Profile profile;

   @Override
   public int sinkDepth() {
      return 0;
   }

   @Override
   public boolean floats() {
      return this == ICEBERG || this == BLUE_ICEBERG;
   }

   CFJEmhErmA(Block var3, Block var4, int var5, int var6, float var7, int var8, CFJEmhErmA.Profile var9) {
      this.log = var3.m_49966_();
      this.leaves = var4.m_49966_();
      this.trunkHeight = var5;
      this.trunkVariation = var6;
      this.canopyRadius = var7;
      this.canopyHeight = var8;
      this.profile = var9;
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
   public CzlsxHFkGH.NaFksecxuS captures() {
      return CzlsxHFkGH.mjRALciCPw(this);
   }

   static float canopyTop(CFJEmhErmA.Profile var0, float var1, float var2, int var3) {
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

   static float canopyBottom(CFJEmhErmA.Profile var0, float var1, float var2, int var3) {
      if (var0 != CFJEmhErmA.Profile.BLOB) {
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
