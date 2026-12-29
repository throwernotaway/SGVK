package mobius.sgvulkanite.blaze;

import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;

public final class CMJfmMpetc {
   private final Map<String, CjuoFkJrwm> samplers = new HashMap<>();

   public CjuoFkJrwm mTNoStIeMi(ClCHfbJNLR var1, ClCHfbJNLR var2, CFIeSHNwFF var3, CFIeSHNwFF var4, boolean var5) {
      return this.samplers
         .computeIfAbsent(
            var1 + "/" + var2 + "/" + var3 + "/" + var4 + "/" + var5,
            var5x -> new CjuoFkJrwm(var1, var2, var3, var4, 1, var5 ? OptionalDouble.empty() : OptionalDouble.of(0.25), var5)
         );
   }

   public CjuoFkJrwm mtspbtgzWs(CFIeSHNwFF var1) {
      return this.msZUeqtjIy(var1, false);
   }

   public CjuoFkJrwm msZUeqtjIy(CFIeSHNwFF var1, boolean var2) {
      return this.mTNoStIeMi(ClCHfbJNLR.CLAMP_TO_EDGE, ClCHfbJNLR.CLAMP_TO_EDGE, var1, var1, var2);
   }

   public CjuoFkJrwm mfpPIpcvEq(CFIeSHNwFF var1) {
      return this.mkZSoONKhT(var1, false);
   }

   public CjuoFkJrwm mkZSoONKhT(CFIeSHNwFF var1, boolean var2) {
      return this.mTNoStIeMi(ClCHfbJNLR.REPEAT, ClCHfbJNLR.REPEAT, var1, var1, var2);
   }

   public void close() {
      this.samplers.values().forEach(CjuoFkJrwm::close);
      this.samplers.clear();
   }
}
