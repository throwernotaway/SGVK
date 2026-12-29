package mobius.seedgen.paf941fad;

public record CnsxyjvciQ(
   CsFjBlYQJR barrierNoise,
   CsFjBlYQJR fluidLevelFloodednessNoise,
   CsFjBlYQJR fluidLevelSpreadNoise,
   CsFjBlYQJR lavaNoise,
   CsFjBlYQJR temperature,
   CsFjBlYQJR vegetation,
   CsFjBlYQJR continents,
   CsFjBlYQJR erosion,
   CsFjBlYQJR depth,
   CsFjBlYQJR ridges,
   CsFjBlYQJR preliminarySurfaceLevel,
   CsFjBlYQJR finalDensity,
   CsFjBlYQJR exclusion,
   CsFjBlYQJR chunkSurfaceLevel,
   int cellWidth,
   int cellHeight
) {
   public boolean aquifers() {
      return this.barrierNoise != null;
   }

   public CnsxyjvciQ mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
      return new CnsxyjvciQ(
         map(this.barrierNoise, var1),
         map(this.fluidLevelFloodednessNoise, var1),
         map(this.fluidLevelSpreadNoise, var1),
         map(this.lavaNoise, var1),
         map(this.temperature, var1),
         map(this.vegetation, var1),
         map(this.continents, var1),
         map(this.erosion, var1),
         map(this.depth, var1),
         map(this.ridges, var1),
         map(this.preliminarySurfaceLevel, var1),
         map(this.finalDensity, var1),
         map(this.exclusion, var1),
         map(this.chunkSurfaceLevel, var1),
         this.cellWidth,
         this.cellHeight
      );
   }

   private static CsFjBlYQJR map(CsFjBlYQJR var0, CsFjBlYQJR.NJQplMnzyD var1) {
      return var0 == null ? null : var0.mapAll(var1);
   }
}
