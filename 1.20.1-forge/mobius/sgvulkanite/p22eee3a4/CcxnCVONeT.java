package mobius.sgvulkanite.p22eee3a4;

public interface CcxnCVONeT {
   boolean isEmpty(int var1);

   boolean isOccluder(int var1);

   default boolean shadesCorners(int var1) {
      return this.isOccluder(var1);
   }

   boolean isTranslucent(int var1);

   boolean hasFace(int var1, int var2);

   boolean isFullFace(int var1, int var2);

   default boolean isSolidFace(int var1, int var2) {
      return this.isFullFace(var1, var2);
   }

   boolean containsWater(int var1);

   default boolean isFluid(int var1) {
      return false;
   }

   default int layer(int var1) {
      return 0;
   }

   default boolean hasLayer(int var1, int var2) {
      return false;
   }

   default boolean isLeaves(int var1) {
      return false;
   }

   default int innerLeaves(int var1) {
      return 0;
   }

   default boolean isGlass(int var1) {
      return false;
   }

   default boolean capsWater(int var1) {
      return false;
   }

   default int fluidAmount(int var1) {
      return 0;
   }

   default int fluidKind(int var1) {
      return 0;
   }

   default int fluidVariant(int var1, int var2, int var3) {
      return var1;
   }

   default int flowOf(int var1) {
      return 0;
   }

   default int flowKey(int var1) {
      return 0;
   }

   default boolean isSolid(int var1) {
      return this.isOccluder(var1);
   }

   default int geometryQuads(int var1) {
      return 0;
   }

   default boolean geometrySmall(int var1) {
      return false;
   }

   default int geometryCull(int var1, int var2) {
      return 6;
   }

   default int[] geometryData() {
      return null;
   }

   default int geometryFirst(int var1) {
      return 0;
   }

   default int geometryBin(int var1, int var2) {
      return 7;
   }

   default int faceMeta(int var1, int var2) {
      return 0;
   }

   default int gpuFlags(int var1) {
      return 0;
   }

   default int blockLight(int var1) {
      return 0;
   }

   default boolean geometryHidden(int var1, int var2, int var3) {
      return false;
   }

   boolean biomeTinted(int var1);

   default int tintTable(int var1) {
      return -1;
   }

   int waterModel();
}
