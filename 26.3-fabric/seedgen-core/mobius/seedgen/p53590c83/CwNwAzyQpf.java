package mobius.seedgen.p53590c83;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

public final class CwNwAzyQpf {
   private static final Map<RandomState, Sampler> fzCXIwDLvj = Collections.synchronizedMap(new WeakHashMap<>());

   private CwNwAzyQpf() {
   }

   public static Sampler mrkrzahnkA(RandomState var0) {
      return fzCXIwDLvj.computeIfAbsent(var0, var0x -> var0x.createClimateSampler(SamplerContext.EMPTY_UNCACHED));
   }
}
