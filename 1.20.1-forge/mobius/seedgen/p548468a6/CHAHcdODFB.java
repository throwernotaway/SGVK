package mobius.seedgen.p548468a6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;

public final class CHAHcdODFB implements Visitor {
   private final Map<DensityFunction, DensityFunction> fVaiDDTRSi = new HashMap<>();
   private final List<CndgzUuXgj.NblGgXSoGL> fbZEWXGkfE = new ArrayList<>();
   private final int fobCPcKHAV;
   private final int fRIWcnUxeY;
   private final int minY;
   private final int height;

   public CHAHcdODFB(int var1, int var2, int var3, int var4) {
      this.fobCPcKHAV = var1;
      this.fRIWcnUxeY = var2;
      this.minY = var3;
      this.height = var4;
   }

   public CHAHcdODFB() {
      this(0, 0, 0, 0);
   }

   public DensityFunction m_214017_(DensityFunction var1) {
      return this.fVaiDDTRSi.computeIfAbsent(var1, this::mzQlsptyrU);
   }

   private DensityFunction mzQlsptyrU(DensityFunction var1) {
      if (var1 instanceof HolderHolder var2) {
         return (DensityFunction)var2.f_208636_().m_203334_();
      } else if (var1 instanceof CndgzUuXgj.NGXcpccoKL var3) {
         return new CndgzUuXgj.NVMTDvhVEO(var3.wrapped(), this.fobCPcKHAV, this.fRIWcnUxeY, this.minY, this.height);
      } else if (var1 instanceof BlendDensity var4) {
         return var4.m_207189_();
      } else if (var1 instanceof MarkerOrMarked var5) {
         DensityFunction var6 = var5.m_207056_();

         return switch (var5.m_207136_()) {
            case Cache2D -> CndgzUuXgj.Column2D.of(var6);
            case FlatCache -> CndgzUuXgj.Column2D.of(var6, true);
            case CacheOnce -> new CndgzUuXgj.NJeXHepmyo(var6);
            case Interpolated -> this.mfeFOsBqGL(var6);
            case CacheAllInCell -> var6;
            default -> throw new IllegalStateException();
         };
      } else {
         return (DensityFunction)var1;
      }
   }

   private DensityFunction mfeFOsBqGL(DensityFunction var1) {
      CndgzUuXgj.NblGgXSoGL var2 = new CndgzUuXgj.NblGgXSoGL(var1, this.fobCPcKHAV, this.fRIWcnUxeY, this.minY, this.height);
      this.fbZEWXGkfE.add(var2);
      return var2;
   }

   public List<CndgzUuXgj.NblGgXSoGL> interpolators() {
      return this.fbZEWXGkfE;
   }
}
