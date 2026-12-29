package mobius.seedgen.pc67daf3f;

import java.util.Random;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

public final class Structures {
   private static final long X_MUL = 341873128712L;
   private static final long Z_MUL = 132897987541L;
   private static final long LCG_MUL = 25214903917L;
   private static final long LCG_ADD = 11L;
   private static final long LCG_MASK = 281474976710655L;
   static final Structures.Set[] OVERWORLD = new Structures.Set[]{
      Structures.Set.VILLAGE,
      Structures.Set.DESERT_PYRAMID,
      Structures.Set.JUNGLE_TEMPLE,
      Structures.Set.SWAMP_HUT,
      Structures.Set.IGLOO,
      Structures.Set.WOODLAND_MANSION,
      Structures.Set.OCEAN_MONUMENT,
      Structures.Set.PILLAGER_OUTPOST
   };
   private static final int OUTPOST_VILLAGE_EXCLUSION = 10;

   private Structures() {
   }

   public static long siteInRegion(long var0, Structures.Set var2, int var3, int var4) {
      int var5 = var2.range();
      long var6 = (var3 * 341873128712L + var4 * 132897987541L + var0 + var2.salt ^ 25214903917L) & 281474976710655L;
      long[] var8 = new long[]{var6};
      int var9;
      int var10;
      if (var2.spread == Structures.Spread.TRIANGULAR) {
         var9 = (nextInt(var8, var5) + nextInt(var8, var5)) / 2;
         var10 = (nextInt(var8, var5) + nextInt(var8, var5)) / 2;
      } else {
         var9 = nextInt(var8, var5);
         var10 = nextInt(var8, var5);
      }

      int var11 = var3 * var2.spacing + var9;
      int var12 = var4 * var2.spacing + var10;
      return var11 & 4294967295L | (long)var12 << 32;
   }

   private static int nextInt(long[] var0, int var1) {
      int var2 = var1 - 1;
      if ((var1 & var2) == 0) {
         return (int)((long)var1 * next31(var0) >> 31);
      }

      int var3;
      int var4;
      do {
         var3 = next31(var0);
         var4 = var3 % var1;
      } while (var3 - var4 + var2 < 0);

      return var4;
   }

   private static int next31(long[] var0) {
      var0[0] = var0[0] * 25214903917L + 11L & 281474976710655L;
      return (int)(var0[0] >>> 17);
   }

   public static int chunkX(long var0) {
      return (int)(var0 & 4294967295L);
   }

   public static int chunkZ(long var0) {
      return (int)(var0 >> 32);
   }

   public static boolean carriesStructure(long var0, Structures.Set var2, int var3, int var4) {
      if (var2.frequency < 1.0F) {
         Random var5 = new Random(var3 >> 4 ^ var4 >> 4 << 4 ^ var0);
         var5.nextInt();
         if (var5.nextInt((int)(1.0F / var2.frequency)) != 0) {
            return false;
         }
      }

      if (var2 == Structures.Set.PILLAGER_OUTPOST) {
         int var13 = Math.floorDiv(var3, Structures.Set.VILLAGE.spacing);
         int var6 = Math.floorDiv(var4, Structures.Set.VILLAGE.spacing);

         for (int var7 = -1; var7 <= 1; var7++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               long var9 = siteInRegion(var0, Structures.Set.VILLAGE, var13 + var8, var6 + var7);
               int var11 = Math.abs(chunkX(var9) - var3);
               int var12 = Math.abs(chunkZ(var9) - var4);
               if (var11 <= 10 && var12 <= 10) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static boolean allowedIn(Structures.Set var0, Holder<Biome> var1) {
      return switch (var0) {
         case VILLAGE -> var1.m_203565_(Biomes.f_48202_)
            || var1.m_203565_(Biomes.f_186754_)
            || var1.m_203565_(Biomes.f_48203_)
            || var1.m_203565_(Biomes.f_48157_)
            || var1.m_203565_(Biomes.f_186761_)
            || var1.m_203565_(Biomes.f_48206_);
         case DESERT_PYRAMID -> var1.m_203565_(Biomes.f_48203_);
         case JUNGLE_TEMPLE -> var1.m_203565_(Biomes.f_48222_) || var1.m_203565_(Biomes.f_48197_);
         case SWAMP_HUT -> var1.m_203565_(Biomes.f_48207_);
         case IGLOO -> var1.m_203565_(Biomes.f_48152_) || var1.m_203565_(Biomes.f_186761_) || var1.m_203565_(Biomes.f_186756_);
         case WOODLAND_MANSION -> var1.m_203565_(Biomes.f_48151_);
         case OCEAN_MONUMENT -> var1.m_203656_(BiomeTags.f_207602_);
         case PILLAGER_OUTPOST -> var1.m_203565_(Biomes.f_48203_)
            || var1.m_203565_(Biomes.f_48202_)
            || var1.m_203565_(Biomes.f_48157_)
            || var1.m_203565_(Biomes.f_186761_)
            || var1.m_203565_(Biomes.f_48206_)
            || var1.m_203565_(Biomes.f_186755_)
            || var1.m_203656_(BiomeTags.f_207606_);
         case END_CITY -> var1.m_203565_(Biomes.f_48164_) || var1.m_203565_(Biomes.f_48163_);
         case NETHER_COMPLEX -> var1.m_203656_(BiomeTags.f_207612_);
         case NETHER_FOSSIL -> var1.m_203565_(Biomes.f_48199_);
      };
   }

   public static int weightedPick(long var0, int var2, int var3, int... var4) {
      int var5 = 0;

      for (int var9 : var4) {
         var5 += var9;
      }

      Random var13 = new Random(var0);
      long var14 = var13.nextLong();
      long var15 = var13.nextLong();
      var13.setSeed(var2 * var14 ^ var3 * var15 ^ var0);
      int var11 = var13.nextInt(var5);

      for (int var12 = 0; var12 < var4.length; var12++) {
         var11 -= var4[var12];
         if (var11 < 0) {
            return var12;
         }
      }

      return var4.length - 1;
   }

   public static int rotationAt(long var0, int var2, int var3) {
      Random var4 = new Random(var0);
      long var5 = var4.nextLong();
      long var7 = var4.nextLong();
      var4.setSeed(var2 * var5 ^ var3 * var7 ^ var0);
      return var4.nextInt(4);
   }

   public enum Set {
      VILLAGE(34, 8, 10387312, Structures.Spread.LINEAR, 1.0F),
      DESERT_PYRAMID(32, 8, 14357617, Structures.Spread.LINEAR, 1.0F),
      JUNGLE_TEMPLE(32, 8, 14357619, Structures.Spread.LINEAR, 1.0F),
      SWAMP_HUT(32, 8, 14357620, Structures.Spread.LINEAR, 1.0F),
      IGLOO(32, 8, 14357618, Structures.Spread.LINEAR, 1.0F),
      WOODLAND_MANSION(80, 20, 10387319, Structures.Spread.TRIANGULAR, 1.0F),
      OCEAN_MONUMENT(32, 5, 10387313, Structures.Spread.TRIANGULAR, 1.0F),
      PILLAGER_OUTPOST(32, 8, 165745296, Structures.Spread.LINEAR, 0.2F),
      END_CITY(20, 11, 10387313, Structures.Spread.TRIANGULAR, 1.0F),
      NETHER_COMPLEX(27, 4, 30084232, Structures.Spread.LINEAR, 1.0F),
      NETHER_FOSSIL(2, 1, 14357921, Structures.Spread.LINEAR, 1.0F);

      final int spacing;
      final int separation;
      final int salt;
      final Structures.Spread spread;
      final float frequency;

      Set(int var3, int var4, int var5, Structures.Spread var6, float var7) {
         this.spacing = var3;
         this.separation = var4;
         this.salt = var5;
         this.spread = var6;
         this.frequency = var7;
      }

      int range() {
         return this.spacing - this.separation;
      }
   }

   private enum Spread {
      LINEAR,
      TRIANGULAR;
   }
}
