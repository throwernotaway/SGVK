package mobius.seedgen.p53590c83;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;

public final class CICGFhfimv implements CsFjBlYQJR.NJQplMnzyD {
   private final Map<CsFjBlYQJR, CsFjBlYQJR> fcBIAZbomz = new HashMap<>();
   private final List<CXKzuUrItu.NMwmPojgrK> fmjcYYTOGj = new ArrayList<>();
   private final int fbJPUfdJYo;
   private final int fvmyNHXQgX;
   private final int minY;
   private final int height;

   public CICGFhfimv(int var1, int var2, int var3, int var4) {
      this.fbJPUfdJYo = var1;
      this.fvmyNHXQgX = var2;
      this.minY = var3;
      this.height = var4;
   }

   public CICGFhfimv() {
      this(0, 0, 0, 0);
   }

   @Override
   public CsFjBlYQJR apply(CsFjBlYQJR var1) {
      return this.fcBIAZbomz.computeIfAbsent(var1, this::mWfMxcgMCu);
   }

   private CsFjBlYQJR mWfMxcgMCu(CsFjBlYQJR var1) {
      if (var1 instanceof CXKzuUrItu.NWiFeLLTUa var2) {
         return new CXKzuUrItu.NiNuwUlWZs(var2.wrapped(), this.fbJPUfdJYo, this.fvmyNHXQgX, this.minY, this.height);
      } else if (var1 instanceof CizXnjqYkI.NQhBxsmGMw var3) {
         CsFjBlYQJR var4 = var3.wrapped();

         return switch (var3.type()) {
            case Cache2D -> CXKzuUrItu.Column2D.of(var4);
            case FlatCache -> CXKzuUrItu.Column2D.of(var4, true);
            case CacheOnce -> new CXKzuUrItu.NNKuPkHLmx(var4);
            case Interpolated -> this.mYJwynkrhG(var4, (CizXnjqYkI.NQiqidfbHk)var3);
            case CacheAllInCell -> var4;
            case BlendDensity -> var4;
         };
      } else {
         return (CsFjBlYQJR)var1;
      }
   }

   private CsFjBlYQJR mYJwynkrhG(CsFjBlYQJR var1, CizXnjqYkI.NQiqidfbHk var2) {
      CXKzuUrItu.NMwmPojgrK var3 = new CXKzuUrItu.NMwmPojgrK(var1, var2.cellXz(), var2.cellY(), this.minY, this.height, var2.point());
      this.fmjcYYTOGj.add(var3);
      return var3;
   }

   public List<CXKzuUrItu.NMwmPojgrK> interpolators() {
      return this.fmjcYYTOGj;
   }
}
