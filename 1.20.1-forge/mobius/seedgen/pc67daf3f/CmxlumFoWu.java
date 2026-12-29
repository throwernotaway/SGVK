package mobius.seedgen.pc67daf3f;

import net.minecraft.world.level.block.state.BlockState;

public record CmxlumFoWu(
   String name,
   BlockState log,
   BlockState leaves,
   int trunkHeight,
   int trunkVariation,
   float canopyRadius,
   int canopyHeight,
   CFJEmhErmA.Profile profile,
   CzlsxHFkGH.NaFksecxuS captures
) implements CdWbeBQrIi {
   CmxlumFoWu grownInto(CzlsxHFkGH.NaFksecxuS var1) {
      return new CmxlumFoWu(
         this.name,
         this.log,
         this.leaves,
         this.trunkHeight,
         this.trunkVariation,
         (float)(var1.maxRadius() * Math.sqrt(2.0)),
         this.canopyHeight,
         this.profile,
         var1
      );
   }

   @Override
   public int trunkHeightFor(float var1) {
      return this.trunkHeight + (int)(var1 * (this.trunkVariation + 1));
   }

   @Override
   public float canopyTopAt(float var1) {
      return CFJEmhErmA.canopyTop(this.profile, var1, this.canopyRadius, this.canopyHeight);
   }

   @Override
   public float canopyBottomAt(float var1) {
      return CFJEmhErmA.canopyBottom(this.profile, var1, this.canopyRadius, this.canopyHeight);
   }

   @Override
   public boolean floats() {
      return false;
   }

   @Override
   public int sinkDepth() {
      return 0;
   }
}
