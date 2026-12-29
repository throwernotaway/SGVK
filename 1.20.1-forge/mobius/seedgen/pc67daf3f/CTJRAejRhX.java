package mobius.seedgen.pc67daf3f;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import net.minecraft.world.level.chunk.PalettedContainer.Strategy;

public final class CTJRAejRhX {
   private static final MethodHandle fTMYLMCrqV;

   private CTJRAejRhX() {
   }

   public static LevelChunkSection muerrMcaRm(Object var0, Object var1) {
      try {
         return (LevelChunkSection)fTMYLMCrqV.invoke((Object)var0, (Object)var1);
      } catch (Throwable var3) {
         throw new IllegalStateException(var3);
      }
   }

   public static PalettedContainer<BlockState> mqqPjofEdE(PalettedContainer<BlockState> var0) {
      BlockState var1 = (BlockState)var0.m_63087_(0, 0, 0);
      PalettedContainer var2 = new PalettedContainer(Block.f_49791_, var1, Strategy.f_188137_);
      if (!var0.m_63109_(var1x -> var1x != var1)) {
         return var2;
      }

      for (int var3 = 0; var3 < 16; var3++) {
         for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
               var2.m_63127_(var5, var3, var4, (BlockState)var0.m_63087_(var5, var3, var4));
            }
         }
      }

      return var2;
   }

   static {
      Lookup var0 = MethodHandles.publicLookup();

      MethodHandle var1;
      try {
         var1 = var0.findConstructor(LevelChunkSection.class, MethodType.methodType(void.class, PalettedContainer.class, PalettedContainerRO.class));
      } catch (ReflectiveOperationException var5) {
         try {
            var1 = var0.findConstructor(LevelChunkSection.class, MethodType.methodType(void.class, PalettedContainer.class, PalettedContainer.class));
         } catch (ReflectiveOperationException var4) {
            throw new IllegalStateException("no chunk section constructor", var4);
         }
      }

      fTMYLMCrqV = var1;
   }
}
