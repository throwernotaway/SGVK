package mobius.seedgen.pc67daf3f;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.HeapGate;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructureSet.StructureSelectionEntry;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.pools.EmptyPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.FeaturePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import org.jspecify.annotations.Nullable;

public final class CGhYUiugor {
   private static final String fqHKyvixLR = "minecraft";
   private static final int fOXsHJaihi = 80;
   private static final int fjSBPkOBAh = 256;
   private static final int fIKlLhVwgl = 1024;
   static final int MAX_PLACEMENTS = 8192;
   private static final CGhYUiugor.NBjzzXVBXF[] fGoEdqnGZA = new CGhYUiugor.NBjzzXVBXF[0];
   private static final CGhYUiugor.NBjzzXVBXF[] fzIclLeXUj = new CGhYUiugor.NBjzzXVBXF[0];
   private static final Map<String, Structures.Set> fVbYELaKlZ = Map.of(
      "minecraft:villages",
      Structures.Set.VILLAGE,
      "minecraft:desert_pyramids",
      Structures.Set.DESERT_PYRAMID,
      "minecraft:jungle_temples",
      Structures.Set.JUNGLE_TEMPLE,
      "minecraft:swamp_huts",
      Structures.Set.SWAMP_HUT,
      "minecraft:igloos",
      Structures.Set.IGLOO,
      "minecraft:woodland_mansions",
      Structures.Set.WOODLAND_MANSION,
      "minecraft:ocean_monuments",
      Structures.Set.OCEAN_MONUMENT,
      "minecraft:pillager_outposts",
      Structures.Set.PILLAGER_OUTPOST,
      "minecraft:end_cities",
      Structures.Set.END_CITY,
      "minecraft:nether_complexes",
      Structures.Set.NETHER_COMPLEX
   );
   private static final CnXxypmTFe.NiUZMBcBMl AIR = new CnXxypmTFe.NiUZMBcBMl() {
      @Override
      public BlockState at(int var1, int var2, int var3) {
         return Blocks.f_50016_.m_49966_();
      }

      @Override
      public int surface(Types var1, int var2, int var3) {
         return 0;
      }
   };
   private static final Set<String> fGPLSYIGji = Set.of("minecraft:strongholds");
   static final boolean UNDERGROUND_STRUCTURES = !"false".equals(System.getProperty("seedgen.undergroundstructures"));
   public static final boolean EXACT_SURFACE = UNDERGROUND_STRUCTURES && !"false".equals(System.getProperty("seedgen.exactsurfacestructures"));

   private CGhYUiugor() {
   }

   private static List<StructureBlockInfo> blocks(StructureTemplate var0) {
      CompoundTag var1 = var0.m_74618_(new CompoundTag());
      ListTag var2 = var1.m_128441_("palette") ? var1.m_128437_("palette", 10) : var1.m_128437_("palettes", 9).m_128744_(0);
      ListTag var3 = var1.m_128437_("blocks", 10);
      BlockState[] var4 = new BlockState[var2.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = CMlVTAbKUC.NGKsgQXRqV.mWEvmMpgbS(var2.m_128728_(var5));
      }

      ArrayList var12 = new ArrayList();

      for (int var6 = 0; var6 < var3.size(); var6++) {
         CompoundTag var7 = var3.m_128728_(var6);
         if (var7 != null) {
            int var8 = var7.m_128441_("state") ? var7.m_128451_("state") : -1;
            if (var8 >= 0 && var8 < var4.length) {
               BlockState var9 = var4[var8];
               if (mXrhbcdpvh(var9)) {
                  var9 = mEOEVuPOkk(var7);
               }

               if (var9 != null && !var9.m_60795_() && !mtMehCwOQT(var9)) {
                  ListTag var10 = var7.m_128437_("pos", 3);
                  if (var10.size() >= 3) {
                     CompoundTag var11 = var7.m_128425_("nbt", 10) ? var7.m_128469_("nbt") : null;
                     var12.add(
                        new StructureBlockInfo(
                           new BlockPos(var10.m_128763_(0), var10.m_128763_(1), var10.m_128763_(2)), var9, var11 == null ? null : var11.m_6426_()
                        )
                     );
                  }
               }
            }
         }
      }

      return var12;
   }

   private static BlockState mEOEVuPOkk(CompoundTag var0) {
      CompoundTag var1 = var0.m_128469_("nbt");
      String var2 = var1.m_128461_("final_state");
      int var3 = var2.indexOf(91);
      if (var3 > 0) {
         var2 = var2.substring(0, var3);
      }

      if (var2.isEmpty()) {
         return null;
      }

      CompoundTag var4 = new CompoundTag();
      var4.m_128359_("Name", var2);
      return CMlVTAbKUC.NGKsgQXRqV.mWEvmMpgbS(var4);
   }

   private static boolean mXrhbcdpvh(BlockState var0) {
      return is(var0, "jigsaw");
   }

   private static boolean mtMehCwOQT(BlockState var0) {
      return is(var0, "structure_void") || is(var0, "structure_block");
   }

   private static boolean is(BlockState var0, String var1) {
      ResourceLocation var2 = BuiltInRegistries.f_256975_.m_7981_(var0.m_60734_());
      return var2 != null && "minecraft".equals(var2.m_135827_()) && var1.equals(var2.m_135815_());
   }

   private static String madKnMNTjl(StructureSelectionEntry var0) {
      return var0.f_210026_().m_203543_().map(var0x -> var0x.m_135782_().m_135827_()).orElse("minecraft");
   }

   private static String name(StructureSelectionEntry var0) {
      return var0.f_210026_().m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("a structure");
   }

   public static boolean fromDefinitions(String var0) {
      return var0.startsWith("minecraft:") && !fGPLSYIGji.contains(var0);
   }

   public static CGhYUiugor.NpCoqGciQu read(CpPlackNGF var0, ChunkGenerator var1) {
      ServerLevel var2 = var0.level();
      if (var2 == null) {
         return maeoYIpKPF(var0, var1);
      }

      ChunkGeneratorStructureState var3 = var2.m_7726_().m_255415_();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      EnumSet var7 = EnumSet.noneOf(Structures.Set.class);
      boolean var8 = var2.m_6042_().f_63856_();
      boolean var9 = var2.m_7654_().m_129910_().m_246337_().m_247749_();

      for (Holder var11 : var3.m_255252_()) {
         boolean var12 = false;
         if (!underground((StructureSet)var11.m_203334_(), var8)) {
            for (StructureSelectionEntry var14 : ((StructureSet)var11.m_203334_()).f_210003_()) {
               var12 |= !"minecraft".equals(madKnMNTjl(var14));
            }

            boolean var15 = !var12 && var11.m_203543_().map(var0x -> fromDefinitions(var0x.m_135782_().toString())).orElse(false);
            if (!var12 && !var15 && UNDERGROUND_STRUCTURES && var9) {
               var5.add(var11);
            }

            if (var12 || var15) {
               if (EXACT_SURFACE && var9) {
                  var5.add(var11);
               }

               var4.add(new CGhYUiugor.NZNDHTsrdZ(var4.size(), var11));
               var11.m_203543_().ifPresent(var2x -> {
                  var6.add(var2x.m_135782_().toString());
                  Structures.Set var3x = fVbYELaKlZ.get(var2x.m_135782_().toString());
                  if (var3x != null) {
                     var7.add(var3x);
                  }
               });
            }
         } else if (UNDERGROUND_STRUCTURES && var9) {
            var5.add(var11);
         }
      }

      if (var4.isEmpty() && var5.isEmpty()) {
         return null;
      }

      if (!var7.isEmpty()) {
         SeedGenCore.LOGGER.info("SGVK D0051 {}", var7);
      }

      SeedGenCore.LOGGER.info("SGVK D0052 {} {} {}", new Object[]{var4.size(), var2.m_46472_().m_135782_(), var6});
      return new CGhYUiugor.NpCoqGciQu(
            var2.m_9598_(),
            var1,
            var1.m_62218_(),
            var2.m_7726_().m_214994_(),
            var2.m_215082_(),
            var3,
            var2,
            var3.m_254887_(),
            var4,
            var2.m_215010_(),
            new CnXxypmTFe.NkTivPtgyD(var1, var2.m_141937_(), var2.m_141928_(), var2),
            var7,
            var2.m_46472_()
         )
         .underground(var5);
   }

   private static CGhYUiugor.NpCoqGciQu maeoYIpKPF(CpPlackNGF var0, ChunkGenerator var1) {
      RegistryAccess var2 = var0.registries();
      if (var2 == null) {
         return null;
      }

      ChunkGeneratorStructureState var3;
      try {
         var3 = var1.m_255169_(var2.m_255025_(Registries.f_256998_), var0.randomState(), var0.seed());
      } catch (RuntimeException | LinkageError var11) {
         SeedGenCore.LOGGER.warn("SGVK D0053 {} {}", var0.dimensionName(), var11.toString());
         return null;
      }

      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      EnumSet var6 = EnumSet.noneOf(Structures.Set.class);

      for (Holder var8 : var3.m_255252_()) {
         String var9 = var8.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("");
         if (UNDERGROUND_STRUCTURES
            && var9.startsWith("minecraft:")
            && (underground((StructureSet)var8.m_203334_(), var0.isNether()) || !fromDefinitions(var9))) {
            var5.add(var8);
         }

         if (fromDefinitions(var9) && !underground((StructureSet)var8.m_203334_(), var0.isNether())) {
            if (EXACT_SURFACE) {
               var5.add(var8);
            }

            var4.add(new CGhYUiugor.NZNDHTsrdZ(var4.size(), var8));
            Structures.Set var10 = fVbYELaKlZ.get(var9);
            if (var10 != null) {
               var6.add(var10);
            }
         }
      }

      if (var4.isEmpty() && var5.isEmpty()) {
         return null;
      }

      StructureTemplateManager var12 = ClTsfUjwxF.templates();
      if (var12 == null) {
         return null;
      }

      int var13 = var0.settings().f_64439_().f_158688_();
      int var14 = var0.settings().f_64439_().f_64508_();
      SeedGenCore.LOGGER.info("SGVK D0054 {} {}", var6, var0.dimensionName());
      return new CGhYUiugor.NpCoqGciQu(
            var2,
            var1,
            var1.m_62218_(),
            var0.randomState(),
            var12,
            var3,
            LevelHeightAccessor.m_186487_(var13, var14),
            var0.seed(),
            var4,
            null,
            CnXxypmTFe.NkTivPtgyD.of(var1, var13, var14, var0),
            var6,
            var0.dimension()
         )
         .underground(var5);
   }

   public static CGhYUiugor.NpCoqGciQu readAll(ServerLevel var0, ChunkGenerator var1) {
      if (!var0.m_7654_().m_129910_().m_246337_().m_247749_()) {
         return null;
      }

      ChunkGeneratorStructureState var2 = var0.m_7726_().m_255415_();
      ArrayList var3 = new ArrayList();

      for (Holder var5 : var2.m_255252_()) {
         if (!underground((StructureSet)var5.m_203334_(), false)
            && !(((StructureSet)var5.m_203334_()).f_210004_() instanceof ConcentricRingsStructurePlacement)) {
            var3.add(new CGhYUiugor.NZNDHTsrdZ(var3.size(), var5));
         }
      }

      if (var3.isEmpty()) {
         return null;
      }

      CGhYUiugor.NpCoqGciQu var6 = new CGhYUiugor.NpCoqGciQu(
         var0.m_9598_(),
         var1,
         var1.m_62218_(),
         var0.m_7726_().m_214994_(),
         var0.m_215082_(),
         var2,
         var0,
         var2.m_254887_(),
         var3,
         var0.m_215010_(),
         new CnXxypmTFe.NkTivPtgyD(var1, var0.m_141937_(), var0.m_141928_(), var0),
         EnumSet.noneOf(Structures.Set.class),
         var0.m_46472_()
      );
      var6.allForReal = true;
      return var6;
   }

   public static boolean underground(StructureSet var0, boolean var1) {
      if (var1) {
         return false;
      }

      for (StructureSelectionEntry var3 : var0.f_210003_()) {
         if (!CGhYUiugor.NpCoqGciQu.UNDERGROUND.contains(((Structure)var3.f_210026_().m_203334_()).m_226619_())) {
            return false;
         }
      }

      return !var0.f_210003_().isEmpty();
   }

   public static OptionalLong worldSeedOf(LevelAccessor var0) {
      if (var0 instanceof CpTmeLlQLY var3) {
         return OptionalLong.of(var3.worldSeed());
      } else {
         return Proxy.isProxyClass(var0.getClass()) && Proxy.getInvocationHandler(var0) instanceof CnXxypmTFe.NDERFWWGJO var1
            ? OptionalLong.of(var1.world.seed())
            : OptionalLong.empty();
      }
   }

   public record NBjzzXVBXF(
      CMlVTAbKUC capture, int x, int y, int z, boolean followsGround, int minX, int maxX, int minZ, int maxZ, boolean fromTemplate, Object source
   ) {
      boolean covers(int var1, int var2) {
         return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
      }

      boolean reaches(int var1, int var2, int var3) {
         return this.maxX >= var1 && this.minX <= var1 + var3 && this.maxZ >= var2 && this.minZ <= var2 + var3;
      }
   }

   record NVrDqdvClJ(List<BlockPos> positions, List<BlockState> states) {
   }

   private static final class NZNDHTsrdZ {
      final int fykBhWVrEI;
      final Holder<StructureSet> foMhwcRPgW;
      final boolean vanilla;
      volatile int fcHyUGEebD = 80;

      NZNDHTsrdZ(int var1, Holder<StructureSet> var2) {
         this.fykBhWVrEI = var1;
         this.foMhwcRPgW = var2;
         this.vanilla = ((StructureSet)var2.m_203334_())
            .f_210003_()
            .stream()
            .allMatch(var0 -> var0.f_210026_().m_203543_().map(var0x -> "minecraft".equals(var0x.m_135782_().m_135827_())).orElse(false));
      }
   }

   public static final class NpCoqGciQu {
      private static final int fiKpstCodo = 65536;
      private final RegistryAccess access;
      private final ChunkGenerator generator;
      private final ChunkGenerator layoutGenerator;
      private final BiomeSource biomeSource;
      private final RandomState randomState;
      private final StructureTemplateManager templates;
      private final ChunkGeneratorStructureState state;
      private final LevelHeightAccessor height;
      private final ResourceKey<Level> dimension;
      private final long seed;
      private final List<CGhYUiugor.NZNDHTsrdZ> sets;
      private final ConcurrentHashMap<Long, CGhYUiugor.NBjzzXVBXF[]> solved = new ConcurrentHashMap<>();
      private final Map<String, CMlVTAbKUC> captures = new ConcurrentHashMap<>();
      private final Object layout = new Object();
      private final AtomicLong layoutNanos = new AtomicLong();
      private volatile boolean layoutGivenUp;
      private static final long fTIKfzoHYb = TimeUnit.SECONDS.toNanos(Math.max(1, Integer.getInteger("seedgen.structureLayoutSeconds", 20)));
      private final Set<String> unread = Collections.synchronizedSet(new HashSet<>());
      private final StructureManager structures;
      private final CnXxypmTFe.NkTivPtgyD treeWorld;
      private final EnumSet<Structures.Set> taken;
      private volatile ExecutorService background;
      private volatile ExecutorService underBackground;
      private volatile Consumer<int[]> laidOut;
      private volatile Supplier<CHGMGBDNqn> samplers;
      private final Set<Long> pending = ConcurrentHashMap.newKeySet();
      private static final ThreadLocal<Boolean> ftlFnqlqSH = ThreadLocal.withInitial(() -> false);
      private static final ThreadLocal<Boolean> fiFmOSpgCp = ThreadLocal.withInitial(() -> false);
      private static final ThreadLocal<LongArrayList> frojDubXPs = ThreadLocal.withInitial(LongArrayList::new);
      private volatile Function<BoundingBox, CGhYUiugor.NpCoqGciQu.NhmNtGvXmh> realBuilder;
      static final Set<Decoration> UNDERGROUND = EnumSet.of(
         Decoration.UNDERGROUND_STRUCTURES, Decoration.STRONGHOLDS, Decoration.UNDERGROUND_ORES, Decoration.UNDERGROUND_DECORATION
      );
      private final boolean ceiling;
      private boolean allForReal;
      private static final int fBkambtcik = Math.max(
         1, Integer.getInteger("seedgen.layoutthreads", Math.min(4, (Runtime.getRuntime().availableProcessors() - 2) / 6))
      );
      private final CountDownLatch keptReady = new CountDownLatch(1);
      private final Object keeperLock = new Object();
      private static final boolean fTCCTBbzpM = !"false".equals(System.getProperty("seedgen.dropleftbehind"));
      private volatile int focusX;
      private volatile int focusZ;
      private volatile int focusReach = Integer.MAX_VALUE;
      private final AtomicLong leftBehind = new AtomicLong();
      private Writer keeper;
      private int keptRead;
      private static final ThreadLocal<String> fGiEaZZoRO = new ThreadLocal<>();
      private final AtomicLong backgroundAsked = new AtomicLong();
      private final AtomicLong backgroundFound = new AtomicLong();
      private final AtomicLong backgroundNanos = new AtomicLong();
      private final Map<String, Long> backgroundBySet = new ConcurrentHashMap<>();
      private static final boolean fKszbpORSP = !"false".equals(System.getProperty("seedgen.fastbiomes"));
      private volatile int climateSame;
      private static final boolean fMhNOoTbDl = Boolean.getBoolean("seedgen.structuredebug");
      private List<CGhYUiugor.NZNDHTsrdZ> underSets = List.of();
      private final ConcurrentHashMap<Long, Object> underSolved = new ConcurrentHashMap<>();
      private final Set<Long> underPending = ConcurrentHashMap.newKeySet();
      private final AtomicLong underAsked = new AtomicLong();
      private final AtomicLong underFound = new AtomicLong();
      private final AtomicLong underNanos = new AtomicLong();
      private static final Object fvmQYIRzpU = new Object();
      private final Map<Integer, List<ChunkPos>> ringPositions = new ConcurrentHashMap<>();
      private final Set<Integer> ringsPending = ConcurrentHashMap.newKeySet();
      private final int[] askedWithoutRings = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      private volatile Consumer<int[]> undergroundLaidOut;
      private volatile Map<Structure, int[]> stepOrder;
      private StructurePieceSerializationContext pieceContext;
      static final int CHANGES_AROUND = 60;
      private static final CGhYUiugor.NpCoqGciQu.NJCBluNzvl fEkBDofQZN = new CGhYUiugor.NpCoqGciQu.NJCBluNzvl(List.of(), true);
      private final ConcurrentHashMap<Long, CGhYUiugor.NpCoqGciQu.NJCBluNzvl> startsKept = new ConcurrentHashMap<>();

      public static boolean missed() {
         return fiFmOSpgCp.get();
      }

      public static boolean takeMissed() {
         boolean var0 = fiFmOSpgCp.get();
         fiFmOSpgCp.set(false);
         frojDubXPs.get().clear();
         return var0;
      }

      public static long[] missedPlaces() {
         return frojDubXPs.get().toLongArray();
      }

      public boolean laidOut(long[] var1) {
         for (long var5 : var1) {
            if (!this.solved.containsKey(var5) && !this.underSolved.containsKey(var5) && !this.mHaYCMOuDz(var5)) {
               return false;
            }
         }

         return true;
      }

      public boolean reach(long[] var1, int var2, int var3, int var4) {
         for (long var8 : var1) {
            if (this.underSolved.get(var8) instanceof CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var10 && var10.miEKsOmfYj(var2, var3, var4)) {
               return true;
            }

            if (this.mHaYCMOuDz(var8)) {
               return true;
            }

            CGhYUiugor.NBjzzXVBXF[] var15 = this.solved.get(var8);
            if (var15 != null) {
               for (CGhYUiugor.NBjzzXVBXF var14 : var15) {
                  if (var14.reaches(var2, var3, var4)) {
                     return true;
                  }
               }
            }
         }

         return false;
      }

      public void placementsIn(int var1, int var2, int var3, List<CGhYUiugor.NBjzzXVBXF> var4) {
         this.collect(null, var1, var2, var3, var4);
      }

      public void buildForReal(Function<BoundingBox, CGhYUiugor.NpCoqGciQu.NhmNtGvXmh> var1) {
         this.realBuilder = var1;
      }

      public void layOutInBackground(Supplier<CHGMGBDNqn> var1, Consumer<int[]> var2, Path var3) {
         this.samplers = var1;
         this.laidOut = var2;
         LinkedBlockingDeque var4 = new LinkedBlockingDeque<Runnable>() {
            public boolean offer(Runnable var1) {
               return this.offerFirst(var1);
            }
         };
         AtomicInteger var5 = new AtomicInteger();
         this.background = new ThreadPoolExecutor(fBkambtcik, fBkambtcik, 0L, TimeUnit.MILLISECONDS, var4, var1x -> {
            Thread var2x = new Thread(() -> {
               FrameGate.number(64);
               var1x.run();
            }, "SGVulkanite structure layout" + (fBkambtcik > 1 ? " " + var5.incrementAndGet() : ""));
            var2x.setDaemon(true);
            var2x.setPriority(1);
            return var2x;
         });
         LinkedBlockingDeque var6 = new LinkedBlockingDeque<Runnable>() {
            public boolean offer(Runnable var1) {
               return this.offerFirst(var1);
            }
         };
         this.underBackground = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, var6, var0 -> {
            Thread var1x = new Thread(() -> {
               FrameGate.number(64);
               var0.run();
            }, "SGVulkanite structure layout exact");
            var1x.setDaemon(true);
            var1x.setPriority(1);
            return var1x;
         });
         if (var3 != null) {
            Thread var7 = new Thread(() -> {
               try {
                  this.mcwhKdkOWD(var3);
               } finally {
                  this.keptReady.countDown();
               }
            }, "SGVulkanite kept structures");
            var7.setDaemon(true);
            var7.start();
         } else {
            this.keptReady.countDown();
         }
      }

      public void focus(int var1, int var2, int var3) {
         this.focusX = var1;
         this.focusZ = var2;
         this.focusReach = var3;
      }

      private boolean mzimmoyvto(int var1, int var2) {
         int var3 = this.focusReach;
         return fTCCTBbzpM && var3 != Integer.MAX_VALUE && Math.max(Math.abs(var1 - this.focusX), Math.abs(var2 - this.focusZ)) > var3;
      }

      public int waiting() {
         return this.pending.size() + this.underPending.size();
      }

      public long laidOutPlaces() {
         return this.backgroundAsked.get();
      }

      public long droppedPlaces() {
         return this.leftBehind.get();
      }

      public void stopLayingOut() {
         ExecutorService var1 = this.underBackground;
         if (var1 != null) {
            var1.shutdown();
            if (var1 instanceof ThreadPoolExecutor var2) {
               var2.getQueue().clear();
            }
         }

         ExecutorService var4 = this.background;
         if (var4 != null) {
            var4.shutdown();
            if (var4 instanceof ThreadPoolExecutor var3) {
               var3.getQueue().clear();
            }

            SeedGenCore.LOGGER
               .info(
                  "SGVK D0038 {} {} {} {} {} {} {}",
                  new Object[]{
                     this.backgroundAsked.get(),
                     this.sets.size(),
                     this.dimension.m_135782_(),
                     this.backgroundFound.get(),
                     this.backgroundNanos.get() / 1000000L,
                     this.pending.size(),
                     this.leftBehind.get()
                  }
               );
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0039 {}",
                  this.backgroundBySet
                     .entrySet()
                     .stream()
                     .sorted(Entry.<String, Long>comparingByValue().reversed())
                     .map(var0 -> var0.getKey() + " " + var0.getValue() / 1000000L + " ms")
                     .toList()
               );
            if (!this.underSets.isEmpty()) {
               SeedGenCore.LOGGER
                  .info(
                     "SGVK D0040 {} {} {} {}",
                     new Object[]{this.underAsked.get(), this.underFound.get(), this.underNanos.get() / 1000000L, this.underPending.size()}
                  );
            }
         }

         Thread var5 = new Thread(() -> {
            synchronized (this.keeperLock) {
               if (this.keeper != null) {
                  try {
                     this.keeper.close();
                  } catch (IOException var4x) {
                  }

                  this.keeper = null;
               }
            }
         }, "SGVulkanite structure layouts closer");
         var5.setDaemon(true);
         var5.start();
      }

      private void mSVuAjoltw(CGhYUiugor.NZNDHTsrdZ var1, int var2, int var3, long var4, CGhYUiugor.NBjzzXVBXF[] var6) {
         if (this.solved.size() >= 262144) {
            this.solved.clear();
         }

         this.solved.put(var4, var6);
         if (var6 != CGhYUiugor.fzIclLeXUj) {
            synchronized (this.keeperLock) {
               this.mHgwmxJPeJ(var1, var2, var3, var6);
            }
         }
      }

      private void mHgwmxJPeJ(CGhYUiugor.NZNDHTsrdZ var1, int var2, int var3, CGhYUiugor.NBjzzXVBXF[] var4) {
         if (this.keeper != null) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("s", var1.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("?"));
            var5.addProperty("x", var2);
            var5.addProperty("z", var3);
            JsonArray var6 = new JsonArray();

            for (CGhYUiugor.NBjzzXVBXF var10 : var4) {
               JsonObject var11 = new JsonObject();
               var11.addProperty("x", var10.x());
               var11.addProperty("y", var10.y());
               var11.addProperty("z", var10.z());
               var11.addProperty("g", var10.followsGround());
               JsonArray var12 = new JsonArray();
               var12.add(var10.minX());
               var12.add(var10.maxX());
               var12.add(var10.minZ());
               var12.add(var10.maxZ());
               var11.add("box", var12);
               if (var10.source() instanceof CGhYUiugor.NuUTbSKoaP var14) {
                  var11.addProperty("t", var14.location().toString());
                  var11.addProperty("r", var14.rotation().ordinal());
                  if (var14.processors() != null) {
                     var11.addProperty("pl", var14.processors().toString());
                  }
               } else {
                  if (!(var10.source() instanceof CGhYUiugor.NVrDqdvClJ var13)) {
                     continue;
                  }

                  ArrayList var24 = new ArrayList();
                  HashMap var16 = new HashMap();
                  JsonArray var17 = new JsonArray();

                  for (int var18 = 0; var18 < var13.positions().size(); var18++) {
                     BlockState var19 = var13.states().get(var18);
                     Integer var20 = (Integer)var16.get(var19);
                     if (var20 == null) {
                        var20 = var24.size();
                        var16.put(var19, var20);
                        var24.add(
                           BlockState.f_61039_
                              .encodeStart(JsonOps.INSTANCE, var19)
                              .result()
                              .<String>map(JsonElement::toString)
                              .orElse("{\"Name\":\"minecraft:air\"}")
                        );
                     }

                     BlockPos var21 = var13.positions().get(var18);
                     var17.add(var21.m_123341_());
                     var17.add(var21.m_123342_());
                     var17.add(var21.m_123343_());
                     var17.add(var20);
                  }

                  JsonArray var25 = new JsonArray();
                  var24.forEach(var25::add);
                  var11.add("palette", var25);
                  var11.add("blocks", var17);
               }

               var6.add(var11);
            }

            var5.add("p", var6);

            try {
               this.keeper.write(var5.toString());
               this.keeper.write(10);
               this.keeper.flush();
            } catch (IOException var22) {
               SeedGenCore.LOGGER.warn("SGVulkanite: Could not keep a structure layout.", var22);
               this.keeper = null;
            }
         }
      }

      private void mcwhKdkOWD(Path var1) {
         HashMap var2 = new HashMap();

         for (CGhYUiugor.NZNDHTsrdZ var4 : this.sets) {
            var4.foMhwcRPgW.m_203543_().ifPresent(var2x -> var2.put(var2x.m_135782_().toString(), var4));
         }

         long var28 = System.nanoTime();
         if (Files.isRegularFile(var1)) {
            try (BufferedReader var5 = new BufferedReader(new InputStreamReader(new GZIPInputStream(Files.newInputStream(var1)), StandardCharsets.UTF_8))) {
               for (String var6 = var5.readLine(); var6 != null; var6 = var5.readLine()) {
                  JsonObject var7 = JsonParser.parseString(var6).getAsJsonObject();
                  CGhYUiugor.NZNDHTsrdZ var8 = (CGhYUiugor.NZNDHTsrdZ)var2.get(var7.get("s").getAsString());
                  if (var8 != null) {
                     ArrayList var9 = new ArrayList();

                     for (JsonElement var11 : var7.getAsJsonArray("p")) {
                        JsonObject var12 = var11.getAsJsonObject();
                        JsonArray var13 = var12.getAsJsonArray("box");
                        int var14 = var12.get("x").getAsInt();
                        int var15 = var12.get("y").getAsInt();
                        int var16 = var12.get("z").getAsInt();
                        if (var12.has("t")) {
                           ResourceLocation var32 = new ResourceLocation(var12.get("t").getAsString());
                           Rotation var34 = Rotation.values()[var12.get("r").getAsInt()];
                           ResourceLocation var36 = var12.has("pl") ? new ResourceLocation(var12.get("pl").getAsString()) : null;
                           CMlVTAbKUC var37 = this.mINPaWXjbi(var32, var34, var36);
                           if (var37 != null) {
                              var9.add(
                                 new CGhYUiugor.NBjzzXVBXF(
                                    var37,
                                    var14,
                                    var15,
                                    var16,
                                    var12.get("g").getAsBoolean(),
                                    var13.get(0).getAsInt(),
                                    var13.get(1).getAsInt(),
                                    var13.get(2).getAsInt(),
                                    var13.get(3).getAsInt(),
                                    true,
                                    new CGhYUiugor.NuUTbSKoaP(var32, var34, var36)
                                 )
                              );
                           }
                        } else {
                           ArrayList var17 = new ArrayList();

                           for (JsonElement var19 : var12.getAsJsonArray("palette")) {
                              var17.add(
                                 BlockState.f_61039_
                                    .parse(JsonOps.INSTANCE, JsonParser.parseString(var19.getAsString()))
                                    .result()
                                    .orElse(Blocks.f_50016_.m_49966_())
                              );
                           }

                           JsonArray var33 = var12.getAsJsonArray("blocks");
                           ArrayList var35 = new ArrayList(var33.size() / 4);
                           ArrayList var20 = new ArrayList(var33.size() / 4);

                           for (byte var21 = 0; var21 + 3 < var33.size(); var21 += 4) {
                              var35.add(new BlockPos(var33.get(var21).getAsInt(), var33.get(var21 + 1).getAsInt(), var33.get(var21 + 2).getAsInt()));
                              var20.add((BlockState)var17.get(var33.get(var21 + 3).getAsInt()));
                           }

                           var9.add(
                              new CGhYUiugor.NBjzzXVBXF(
                                 CMlVTAbKUC.mGBRPpPAUz("kept", var35, var20),
                                 var14,
                                 var15,
                                 var16,
                                 false,
                                 var13.get(0).getAsInt(),
                                 var13.get(1).getAsInt(),
                                 var13.get(2).getAsInt(),
                                 var13.get(3).getAsInt(),
                                 false,
                                 new CGhYUiugor.NVrDqdvClJ(CnXxypmTFe.packed(var35), var20)
                              )
                           );
                        }
                     }

                     int var30 = var7.get("x").getAsInt();
                     int var31 = var7.get("z").getAsInt();
                     this.solved.put(mitqOuaoQC(var8.fykBhWVrEI, var30, var31), var9.isEmpty() ? CGhYUiugor.fGoEdqnGZA : var9.toArray(CGhYUiugor.fGoEdqnGZA));
                     this.keptRead++;
                  }
               }
            } catch (IOException | RuntimeException var27) {
               SeedGenCore.LOGGER.debug("SGVK D0041 {}", this.keptRead, var27);
            }
         }

         SeedGenCore.LOGGER.info("SGVK D0042 {} {} {}", new Object[]{this.keptRead, this.dimension.m_135782_(), (System.nanoTime() - var28) / 1000000L});

         try {
            Files.createDirectories(var1.getParent());
            synchronized (this.keeperLock) {
               this.keeper = new OutputStreamWriter(
                  new GZIPOutputStream(Files.newOutputStream(var1, StandardOpenOption.CREATE, StandardOpenOption.APPEND), true), StandardCharsets.UTF_8
               );
            }
         } catch (IOException var24) {
            SeedGenCore.LOGGER.warn("SGVK D0043 {} {}", new Object[]{this.dimension.m_135782_(), var1, var24});
         }
      }

      public static void waitForLayout(boolean var0) {
         ftlFnqlqSH.set(var0);
      }

      public static void onlySet(String var0) {
         fGiEaZZoRO.set(var0);
      }

      public boolean draws(Structures.Set var1) {
         return !this.taken.contains(var1);
      }

      NpCoqGciQu(
         RegistryAccess var1,
         ChunkGenerator var2,
         BiomeSource var3,
         RandomState var4,
         StructureTemplateManager var5,
         ChunkGeneratorStructureState var6,
         LevelHeightAccessor var7,
         long var8,
         List<CGhYUiugor.NZNDHTsrdZ> var10,
         StructureManager var11,
         CnXxypmTFe.NkTivPtgyD var12,
         EnumSet<Structures.Set> var13,
         ResourceKey<Level> var14
      ) {
         this.dimension = var14;
         this.ceiling = var7 instanceof Level var15 && var15.m_6042_().f_63856_();
         this.structures = var11;
         this.treeWorld = var12;
         this.taken = var13;
         this.access = var1;
         this.generator = var2;
         this.layoutGenerator = CUMsyulCnK.of(var2);
         this.biomeSource = var3;
         this.randomState = var4;
         this.templates = var5;
         this.state = var6;
         this.height = var7;
         this.seed = var8;
         this.sets = var10;
      }

      void collect(CHGMGBDNqn var1, int var2, int var3, int var4, List<CGhYUiugor.NBjzzXVBXF> var5) {
         String var6 = fGiEaZZoRO.get();

         for (CGhYUiugor.NZNDHTsrdZ var8 : this.sets) {
            if (var6 == null || var8.foMhwcRPgW.m_203543_().map(var1x -> var1x.m_135782_().toString().equals(var6)).orElse(false)) {
               int var9 = var8.fcHyUGEebD;
               int var10 = var2 - var9 >> 4;
               int var11 = var2 + var4 + var9 >> 4;
               int var12 = var3 - var9 >> 4;
               int var13 = var3 + var4 + var9 >> 4;
               StructurePlacement var14 = ((StructureSet)var8.foMhwcRPgW.m_203334_()).f_210004_();
               if (var14 instanceof RandomSpreadStructurePlacement var15) {
                  int var26 = Math.max(1, var15.m_205003_());
                  int var28 = Math.floorDiv(var10, var26);
                  int var19 = Math.floorDiv(var11, var26);
                  int var20 = Math.floorDiv(var12, var26);
                  int var21 = Math.floorDiv(var13, var26);

                  for (int var22 = var20; var22 <= var21; var22++) {
                     for (int var23 = var28; var23 <= var19; var23++) {
                        ChunkPos var24 = var15.m_227008_(this.seed, var23 * var26, var22 * var26);
                        this.mGTGLvPwkV(var1, var8, var24.f_45578_, var24.f_45579_, var2, var3, var4, var5);
                     }
                  }
               } else if (var14 instanceof ConcentricRingsStructurePlacement var16) {
                  for (ChunkPos var27 : this.state.m_255182_(var16)) {
                     if (var27.f_45578_ >= var10 && var27.f_45578_ <= var11 && var27.f_45579_ >= var12 && var27.f_45579_ <= var13) {
                        this.mGTGLvPwkV(var1, var8, var27.f_45578_, var27.f_45579_, var2, var3, var4, var5);
                     }
                  }
               } else if ((long)(var11 - var10 + 1) * (var13 - var12 + 1) <= 1024L) {
                  for (int var17 = var12; var17 <= var13; var17++) {
                     for (int var18 = var10; var18 <= var11; var18++) {
                        this.mGTGLvPwkV(var1, var8, var18, var17, var2, var3, var4, var5);
                     }
                  }
               }
            }
         }
      }

      private void mGTGLvPwkV(CHGMGBDNqn var1, CGhYUiugor.NZNDHTsrdZ var2, int var3, int var4, int var5, int var6, int var7, List<CGhYUiugor.NBjzzXVBXF> var8) {
         if (var8.size() < 8192) {
            long var9 = mitqOuaoQC(var2.fykBhWVrEI, var3, var4);
            CGhYUiugor.NBjzzXVBXF[] var11 = this.solved.get(var9);
            ExecutorService var12 = this.background;
            if (var11 == null && var12 != null && !ftlFnqlqSH.get()) {
               fiFmOSpgCp.set(true);
               frojDubXPs.get().add(var9);
               if (this.pending.add(var9)) {
                  try {
                     var12.execute(() -> this.mHGZhtLEJW(var2, var3, var4, var9));
                  } catch (RejectedExecutionException var19) {
                     this.pending.remove(var9);
                  }
               }

               return;
            }

            if (var11 == null) {
               if (this.layoutGivenUp && !ftlFnqlqSH.get()) {
                  return;
               }

               synchronized (this.layout) {
                  var11 = this.solved.get(var9);
                  if (var11 == null) {
                     long var14 = System.nanoTime();
                     var11 = this.mwtlhdsELy(var1, var2, new ChunkPos(var3, var4));
                     long var16 = this.layoutNanos.addAndGet(System.nanoTime() - var14);
                     if (var16 > fTIKfzoHYb && !this.layoutGivenUp) {
                        this.layoutGivenUp = true;
                        SeedGenCore.LOGGER.warn("SGVK D0044 {}", var16 / 1000000000L);
                     }

                     if (var11 != null) {
                        this.mSVuAjoltw(var2, var3, var4, var9, var11);
                     }
                  }
               }
            }

            if (var11 != null) {
               for (CGhYUiugor.NBjzzXVBXF var23 : var11) {
                  if (var23.reaches(var5, var6, var7)) {
                     var8.add(var23);
                  }
               }
            }
         }
      }

      private void mHGZhtLEJW(CGhYUiugor.NZNDHTsrdZ var1, int var2, int var3, long var4) {
         try {
            try {
               this.keptReady.await();
               if (this.mzimmoyvto(var2, var3)) {
                  this.leftBehind.incrementAndGet();
                  return;
               }

               HeapGate.await();
               FrameGate.await();
               CGhYUiugor.NBjzzXVBXF[] var6 = this.solved.get(var4);
               if (var6 == null) {
                  long var22 = System.nanoTime();
                  var6 = this.mwtlhdsELy(this.samplers.get(), var1, new ChunkPos(var2, var3));
                  this.backgroundNanos.addAndGet(System.nanoTime() - var22);
                  this.backgroundBySet
                     .merge(var1.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?"), System.nanoTime() - var22, Long::sum);
                  this.backgroundAsked.incrementAndGet();
                  if (var6 != null && var6.length > 0) {
                     this.backgroundFound.incrementAndGet();
                  }

                  if (var6 == null) {
                     return;
                  }

                  this.mSVuAjoltw(var1, var2, var3, var4, var6);
               }

               if (var6.length > 0 && this.laidOut != null) {
                  int var23 = Integer.MAX_VALUE;
                  int var8 = Integer.MAX_VALUE;
                  int var9 = Integer.MIN_VALUE;
                  int var10 = Integer.MIN_VALUE;

                  for (CGhYUiugor.NBjzzXVBXF var14 : var6) {
                     var23 = Math.min(var23, var14.minX());
                     var8 = Math.min(var8, var14.minZ());
                     var9 = Math.max(var9, var14.maxX());
                     var10 = Math.max(var10, var14.maxZ());
                  }

                  this.laidOut.accept(new int[]{var23, var8, var9, var10});
                  return;
               }
            } catch (InterruptedException var19) {
               Thread.currentThread().interrupt();
            } catch (RuntimeException | LinkageError var20) {
               this.msZhlvNSBF("a structure set in the background", var20 instanceof RuntimeException var7 ? var7 : new RuntimeException(var20));
            }
         } finally {
            this.pending.remove(var4);
         }
      }

      private static long mitqOuaoQC(int var0, int var1, int var2) {
         return (long)var0 << 56 | (var1 & 268435455L) << 28 | var2 & 268435455L;
      }

      private CGhYUiugor.NBjzzXVBXF[] mwtlhdsELy(CHGMGBDNqn var1, CGhYUiugor.NZNDHTsrdZ var2, ChunkPos var3) {
         StructurePlacement var4 = ((StructureSet)var2.foMhwcRPgW.m_203334_()).f_210004_();

         try {
            if (!var4.m_255071_(this.state, var3.f_45578_, var3.f_45579_)) {
               return CGhYUiugor.fzIclLeXUj;
            }
         } catch (RuntimeException var21) {
            this.msZhlvNSBF(var4.getClass().getSimpleName(), var21);
            return null;
         }

         Sampler var6 = this.exactClimate(var1);
         if (var6 != null) {
            CMIvQVsnCI.FAST.set(var6);
         }

         boolean var7 = var1 != null && this.layoutGenerator instanceof CUMsyulCnK;
         if (var7) {
            CUMsyulCnK.SAMPLER.set(var1);
         }

         StructureStart var5;
         try {
            var5 = this.mTWUBPLfkZ(var2, var3);
         } catch (RuntimeException var19) {
            this.msZhlvNSBF(var2.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("a structure set"), var19);
            return null;
         } finally {
            if (var6 != null) {
               CMIvQVsnCI.FAST.remove();
            }

            if (var7) {
               CUMsyulCnK.SAMPLER.remove();
            }
         }

         if (var5 == null) {
            return CGhYUiugor.fGoEdqnGZA;
         }

         ArrayList var8 = new ArrayList();
         int var9 = var2.fcHyUGEebD;
         Function var10 = this.realBuilder;
         CGhYUiugor.NBjzzXVBXF var11 = null;
         if (var10 != null
            && (this.allForReal || !var2.vanilla)
            && (this.ceiling || !UNDERGROUND.contains(var5.m_226861_().m_226619_()))
            && (this.allForReal || var5.m_73602_().stream().anyMatch(this::mJPYWWjWFj))) {
            var11 = this.myWrcqibUJ(var10, var5.m_73601_());
         }

         if (this.allForReal && var11 == null) {
            return CGhYUiugor.fGoEdqnGZA;
         }

         for (StructurePiece var13 : var5.m_73602_()) {
            CGhYUiugor.NBjzzXVBXF var14 = var11 != null ? null : this.drawn(var1, var13);
            if (var14 != null) {
               var8.add(var14);
               int var15 = Math.max(
                  Math.max(var3.m_45604_() - var14.minX(), var14.maxX() - var3.m_45604_()),
                  Math.max(var3.m_45605_() - var14.minZ(), var14.maxZ() - var3.m_45605_())
               );
               var9 = Math.max(var9, Math.min(256, var15));
            }
         }

         if (var11 != null) {
            var8.add(var11);
            var9 = Math.max(
               var9,
               Math.min(
                  256,
                  Math.max(
                     Math.max(var3.m_45604_() - var11.minX(), var11.maxX() - var3.m_45604_()),
                     Math.max(var3.m_45605_() - var11.minZ(), var11.maxZ() - var3.m_45605_())
                  )
               )
            );
         }

         if (var9 > var2.fcHyUGEebD) {
            var2.fcHyUGEebD = var9;
         }

         return var8.isEmpty() ? CGhYUiugor.fGoEdqnGZA : var8.toArray(CGhYUiugor.fGoEdqnGZA);
      }

      private @Nullable Sampler exactClimate(CHGMGBDNqn var1) {
         if (var1 != null && fKszbpORSP && this.layoutGenerator instanceof CUMsyulCnK) {
            Sampler var2 = var1.mMxXzepnhU();
            if (this.climateSame == 0) {
               synchronized (this) {
                  if (this.climateSame == 0) {
                     boolean var4;
                     try {
                        var4 = CMIvQVsnCI.same(var2, this.randomState.m_224579_(), this.seed, this.height.m_141937_(), this.height.m_151558_() - 1);
                     } catch (RuntimeException var7) {
                        var4 = false;
                     }

                     this.climateSame = var4 ? 1 : -1;
                     SeedGenCore.LOGGER
                        .info(
                           "SGVK D0045 {} {}",
                           this.dimension.m_135782_(),
                           var4 ? "seedgens compiled climate (the games at 256 points)" : "the games climate (seedgens differs)"
                        );
                  }
               }
            }

            return this.climateSame > 0 ? var2 : null;
         } else {
            return null;
         }
      }

      private StructureStart mTWUBPLfkZ(CGhYUiugor.NZNDHTsrdZ var1, ChunkPos var2) {
         ArrayList var3 = new ArrayList(((StructureSet)var1.foMhwcRPgW.m_203334_()).f_210003_());
         if (var3.size() == 1) {
            return this.mkzanlJacm((StructureSelectionEntry)var3.get(0), var2);
         }

         WorldgenRandom var4 = new WorldgenRandom(new LegacyRandomSource(0L));
         var4.m_190068_(this.seed, var2.f_45578_, var2.f_45579_);
         int var5 = 0;

         for (StructureSelectionEntry var7 : var3) {
            var5 += var7.f_210027_();
         }

         while (!var3.isEmpty() && var5 > 0) {
            int var11 = var4.m_188503_(var5);
            int var12 = 0;
            Iterator var8 = var3.iterator();

            while (true) {
               if (var8.hasNext()) {
                  StructureSelectionEntry var9 = (StructureSelectionEntry)var8.next();
                  var11 -= var9.f_210027_();
                  if (var11 >= 0) {
                     var12++;
                     continue;
                  }
               }

               var12 = Math.min(var12, var3.size() - 1);
               StructureSelectionEntry var14 = (StructureSelectionEntry)var3.get(var12);
               StructureStart var10 = this.mkzanlJacm(var14, var2);
               if (var10 != null) {
                  return var10;
               }

               var3.remove(var12);
               var5 -= var14.f_210027_();
               break;
            }
         }

         return null;
      }

      private StructureStart mkzanlJacm(StructureSelectionEntry var1, ChunkPos var2) {
         Structure var3 = (Structure)var1.f_210026_().m_203334_();
         Predicate var4 = var3.m_226559_()::m_203333_;
         boolean var5 = var1.f_210026_().m_203543_().map(var0 -> "minecraft".equals(var0.m_135782_().m_135827_())).orElse(false);
         StructureStart var6 = var3.m_226596_(
            this.access,
            var5 ? this.layoutGenerator : this.generator,
            var5 ? this.layoutGenerator.m_62218_() : this.biomeSource,
            this.randomState,
            this.templates,
            this.seed,
            var2,
            0,
            this.height,
            var4
         );
         return var6.m_73603_() ? var6 : null;
      }

      private boolean mJPYWWjWFj(StructurePiece var1) {
         if (var1 instanceof PoolElementStructurePiece var2 && (var2.m_209918_() instanceof FeaturePoolElement || var2.m_209918_() instanceof EmptyPoolElement)
            )
          {
            return false;
         } else if (var1 instanceof PoolElementStructurePiece var5 && var5.m_209918_() instanceof SinglePoolElement var3) {
            ResourceLocation var6 = this.mAQPYKeLBJ(var3);
            return var6 == null || this.templates.m_230407_(var6).isEmpty();
         } else {
            return true;
         }
      }

      private CGhYUiugor.NBjzzXVBXF myWrcqibUJ(Function<BoundingBox, CGhYUiugor.NpCoqGciQu.NhmNtGvXmh> var1, BoundingBox var2) {
         CGhYUiugor.NpCoqGciQu.NhmNtGvXmh var3;
         try {
            synchronized (this.layout) {
               var3 = (CGhYUiugor.NpCoqGciQu.NhmNtGvXmh)var1.apply(var2);
            }
         } catch (RuntimeException | LinkageError var9) {
            this.msZhlvNSBF("a structure made for real", var9 instanceof RuntimeException var5 ? var5 : new RuntimeException(var9));
            return null;
         }

         if (var3 != null && !var3.positions().isEmpty()) {
            int var10 = Integer.MAX_VALUE;

            for (BlockPos var6 : var3.positions()) {
               var10 = Math.min(var10, var6.m_123342_());
            }

            ArrayList var12 = new ArrayList(var3.positions().size());

            for (BlockPos var7 : var3.positions()) {
               var12.add(new BlockPos(var7.m_123341_() - var2.m_162395_(), var7.m_123342_() - var10, var7.m_123343_() - var2.m_162398_()));
            }

            return new CGhYUiugor.NBjzzXVBXF(
               CMlVTAbKUC.mGBRPpPAUz("made for real", var12, var3.states()),
               var2.m_162395_(),
               var10,
               var2.m_162398_(),
               false,
               var2.m_162395_(),
               var2.m_162399_(),
               var2.m_162398_(),
               var2.m_162401_(),
               false,
               new CGhYUiugor.NVrDqdvClJ(CnXxypmTFe.packed(var12), var3.states())
            );
         } else {
            return null;
         }
      }

      private CGhYUiugor.NBjzzXVBXF drawn(CHGMGBDNqn var1, StructurePiece var2) {
         if (var2 instanceof PoolElementStructurePiece var3 && var3.m_209918_() instanceof SinglePoolElement var4) {
            ResourceLocation var11 = this.mAQPYKeLBJ(var4);
            ResourceLocation var6 = mBPWQoqPFr(var4);
            CMlVTAbKUC var7 = var11 == null ? null : this.mINPaWXjbi(var11, var3.m_6830_(), var6);
            if (var7 != null) {
               BlockPos var8 = var3.m_72646_();
               BoundingBox var9 = var3.m_73547_();
               boolean var10 = var4.m_210539_() == Projection.TERRAIN_MATCHING;
               return new CGhYUiugor.NBjzzXVBXF(
                  var7,
                  var8.m_123341_(),
                  var8.m_123342_(),
                  var8.m_123343_(),
                  var10,
                  var9.m_162395_(),
                  var9.m_162399_(),
                  var9.m_162398_(),
                  var9.m_162401_(),
                  true,
                  new CGhYUiugor.NuUTbSKoaP(var11, var3.m_6830_(), var6)
               );
            }

            if (var11 != null && this.templates.m_230407_(var11).isPresent()) {
               return null;
            }
         }

         return this.built(var1, var2);
      }

      private BlockState mincxAjvCW() {
         return this.generator instanceof NoiseBasedChunkGenerator var1 ? ((NoiseGeneratorSettings)var1.m_224341_().m_203334_()).f_64441_() : null;
      }

      private CGhYUiugor.NBjzzXVBXF built(CHGMGBDNqn var1, StructurePiece var2) {
         BoundingBox var3 = var2.m_73547_();
         ChunkPos var4 = new ChunkPos(var3.m_162395_() >> 4, var3.m_162398_() >> 4);
         BlockPos var5 = new BlockPos(var3.m_162395_(), var3.m_162396_(), var3.m_162398_());
         RandomSource var6 = RandomSource.m_216335_(this.seed ^ var3.m_162395_() * 341873128712L + var3.m_162398_() * 132897987541L);
         String var7 = var2.getClass().getSimpleName();
         BoundingBox var8 = new BoundingBox(
            var3.m_162395_() - 8, this.height.m_141937_(), var3.m_162398_() - 8, var3.m_162399_() + 8, this.height.m_151558_() - 1, var3.m_162401_() + 8
         );
         CnXxypmTFe.NsuxRlWsva var9 = CnXxypmTFe.buildKeeping(
            var6x -> var2.m_213694_(var6x, this.structures, this.generator, var6, var8, var4, var5),
            this.ceiling && CFfEdCRmZn.fZuStLqJEq
               ? CFfEdCRmZn.mtUBFXacRz(var1, this.generator.m_6337_(), this.mincxAjvCW())
               : CFfEdCRmZn.terrain(var1, this.generator.m_6337_()),
            this.treeWorld,
            var1x -> var1.mDcWuJDTvg(var1x.m_123341_(), var1x.m_123342_(), var1x.m_123343_()),
            this.seed,
            var6,
            var7
         );
         if (var9.isEmpty()) {
            if (this.unread.add(var7)) {
               SeedGenCore.LOGGER.info("SGVK D0046 {}", var7);
            }

            return null;
         } else {
            int var10 = Integer.MAX_VALUE;
            int var11 = Integer.MAX_VALUE;
            int var12 = Integer.MAX_VALUE;
            int var13 = Integer.MIN_VALUE;
            int var14 = Integer.MIN_VALUE;

            for (BlockPos var16 : var9.positions()) {
               var10 = Math.min(var10, var16.m_123342_());
               var11 = Math.min(var11, var16.m_123341_());
               var12 = Math.min(var12, var16.m_123343_());
               var13 = Math.max(var13, var16.m_123341_());
               var14 = Math.max(var14, var16.m_123343_());
            }

            ArrayList var18 = new ArrayList(var9.positions().size());

            for (BlockPos var17 : var9.positions()) {
               var18.add(new BlockPos(var17.m_123341_() - var11, var17.m_123342_() - var10, var17.m_123343_() - var12));
            }

            return new CGhYUiugor.NBjzzXVBXF(
               CMlVTAbKUC.mGBRPpPAUz(var7, var18, var9.states()),
               var11,
               var10,
               var12,
               false,
               var11,
               var13,
               var12,
               var14,
               false,
               new CGhYUiugor.NVrDqdvClJ(CnXxypmTFe.packed(var18), var9.states())
            );
         }
      }

      private ResourceLocation mAQPYKeLBJ(SinglePoolElement var1) {
         JsonElement var2 = (JsonElement)SinglePoolElement.f_210410_
            .encodeStart(RegistryOps.m_255058_(JsonOps.INSTANCE, this.access), var1)
            .result()
            .orElse(null);
         if (var2 != null && var2.isJsonObject()) {
            JsonElement var3 = var2.getAsJsonObject().get("location");
            return var3 != null && var3.isJsonPrimitive() ? ResourceLocation.m_135820_(var3.getAsString()) : null;
         } else {
            this.unread.add("single_pool_element");
            return null;
         }
      }

      private static ResourceLocation mBPWQoqPFr(SinglePoolElement var0) {
         return var0.f_210412_.m_203543_().map(var0x -> var0x.m_135782_()).orElse(null);
      }

      private CMlVTAbKUC mINPaWXjbi(ResourceLocation var1, Rotation var2, ResourceLocation var3) {
         String var4 = var1 + "#" + var2.ordinal() + "#" + var3;
         CMlVTAbKUC var5 = this.captures.get(var4);
         if (var5 != null) {
            return var5;
         }

         StructureTemplate var6 = (StructureTemplate)this.templates.m_230407_(var1).orElse(null);
         if (var6 == null) {
            this.unread.add(var1.toString());
            return null;
         }

         List var7 = this.mSdBvNBhpK(var1, CGhYUiugor.blocks(var6), var2, var3);
         ArrayList var8 = new ArrayList(var7.size());
         ArrayList var9 = new ArrayList(var7.size());

         for (StructureBlockInfo var11 : var7) {
            if (!var11.f_74676_().m_60795_() && !CGhYUiugor.mtMehCwOQT(var11.f_74676_()) && !CGhYUiugor.mXrhbcdpvh(var11.f_74676_())) {
               var8.add(var11.f_74675_());
               var9.add(var11.f_74676_());
            }
         }

         if (var8.isEmpty()) {
            return null;
         }

         CMlVTAbKUC var12 = CMlVTAbKUC.mGBRPpPAUz(var1.toString(), var8, var9);
         this.captures.put(var4, var12);
         return var12;
      }

      private List<StructureBlockInfo> mSdBvNBhpK(ResourceLocation var1, List<StructureBlockInfo> var2, Rotation var3, ResourceLocation var4) {
         ArrayList var5 = new ArrayList(var2.size());

         for (StructureBlockInfo var7 : var2) {
            var5.add(
               new StructureBlockInfo(
                  StructureTemplate.m_74593_(var7.f_74675_(), Mirror.NONE, var3, BlockPos.f_121853_), var7.f_74676_().m_60717_(var3), var7.f_74677_()
               )
            );
         }

         if (var4 == null) {
            return var5;
         }

         StructureProcessorList var13 = (StructureProcessorList)this.access.m_175515_(Registries.f_257011_).m_7745_(var4);
         if (var13 != null && !var13.m_74425_().isEmpty()) {
            StructurePlaceSettings var14 = new StructurePlaceSettings().m_74379_(var3).m_74402_(true).m_74392_(true);
            var13.m_74425_().forEach(var14::m_74383_);
            ArrayList var8 = new ArrayList(1);
            Holder var9 = (Holder)this.biomeSource.m_207840_().iterator().next();
            CnXxypmTFe.build(
               var3x -> var8.add(StructureTemplate.m_74517_(var3x, BlockPos.f_121853_, BlockPos.f_121853_, var14, var2)),
               CGhYUiugor.AIR,
               this.treeWorld,
               var1x -> var9,
               this.seed,
               RandomSource.m_216335_(this.seed),
               "the processors " + var4
            );
            if (var8.isEmpty()) {
               return var5;
            }

            ArrayList var10 = new ArrayList(((List)var8.get(0)).size());

            for (StructureBlockInfo var12 : (List)var8.get(0)) {
               var10.add(new StructureBlockInfo(var12.f_74675_(), var12.f_74676_().m_60717_(var3), var12.f_74677_()));
            }

            return var10;
         } else {
            return var5;
         }
      }

      private void msZhlvNSBF(String var1, RuntimeException var2) {
         ExecutorService var3 = this.background;
         if (var3 == null || !var3.isShutdown()) {
            if (this.unread.add(var1)) {
               SeedGenCore.LOGGER.warn("SGVK D0047 {} {}", var1, var2.toString());
            }
         }
      }

      public Set<String> unread() {
         return this.unread;
      }

      CGhYUiugor.NpCoqGciQu underground(List<Holder<StructureSet>> var1) {
         ArrayList var2 = new ArrayList();

         for (Holder var4 : var1) {
            if (this.sets.size() + var2.size() < 255) {
               var2.add(new CGhYUiugor.NZNDHTsrdZ(this.sets.size() + var2.size(), var4));
            }
         }

         this.underSets = List.copyOf(var2);
         if (!var2.isEmpty()) {
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0048 {} {} {}",
                  new Object[]{
                     var2.size(),
                     this.dimension.m_135782_(),
                     var2.stream().map(var0 -> var0.foMhwcRPgW.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("?")).toList()
                  }
               );
         }

         return this;
      }

      public boolean hasUnderground() {
         return !this.underSets.isEmpty();
      }

      public void onUndergroundLaidOut(Consumer<int[]> var1) {
         this.undergroundLaidOut = var1;
      }

      public CGhYUiugor.NpCoqGciQu.NJCBluNzvl undergroundStarts(int var1, int var2) {
         if (this.underSets.isEmpty()) {
            return fEkBDofQZN;
         }

         long var3 = ChunkPos.m_45589_(var1, var2);
         CGhYUiugor.NpCoqGciQu.NJCBluNzvl var5 = this.startsKept.get(var3);
         if (var5 != null) {
            return var5;
         }

         CGhYUiugor.NpCoqGciQu.NJCBluNzvl var6 = this.muyqtQzZfV(var1, var2);
         if (var6.complete()) {
            if (this.startsKept.size() > 65536) {
               this.startsKept.clear();
            }

            this.startsKept.put(var3, var6);
         }

         return var6;
      }

      private CGhYUiugor.NpCoqGciQu.NJCBluNzvl muyqtQzZfV(int var1, int var2) {
         ArrayList var3 = null;
         boolean var4 = true;
         int var5 = var1 << 4;
         int var6 = var2 << 4;

         for (CGhYUiugor.NZNDHTsrdZ var8 : this.underSets) {
            StructurePlacement var9 = ((StructureSet)var8.foMhwcRPgW.m_203334_()).f_210004_();
            if (var9 instanceof RandomSpreadStructurePlacement var10) {
               int var19 = Math.max(1, var10.m_205003_());

               for (int var21 = Math.floorDiv(var1 - 8, var19); var21 <= Math.floorDiv(var1 + 8, var19); var21++) {
                  for (int var23 = Math.floorDiv(var2 - 8, var19); var23 <= Math.floorDiv(var2 + 8, var19); var23++) {
                     ChunkPos var25 = var10.m_227008_(this.seed, var21 * var19, var23 * var19);
                     if (Math.abs(var25.f_45578_ - var1) <= 8 && Math.abs(var25.f_45579_ - var2) <= 8) {
                        Object var26 = this.mbTMYdsObD(var8, var25.f_45578_, var25.f_45579_, true);
                        var4 &= var26 != null;
                        if (var26 instanceof CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var17 && var17.start.m_73601_().m_71019_(var5, var6, var5 + 15, var6 + 15)) {
                           (var3 == null ? (var3 = new ArrayList()) : var3).add(var17);
                        }
                     }
                  }
               }
            } else if (var9 instanceof ConcentricRingsStructurePlacement var11) {
               List var18 = this.mBHsguGmtc(var8, var11, var1, var2, true);
               if (var18 == null) {
                  var4 = false;
               } else {
                  for (ChunkPos var22 : var18) {
                     if (Math.abs(var22.f_45578_ - var1) <= 8 && Math.abs(var22.f_45579_ - var2) <= 8) {
                        Object var24 = this.mbTMYdsObD(var8, var22.f_45578_, var22.f_45579_, true);
                        var4 &= var24 != null;
                        if (var24 instanceof CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var16 && var16.start.m_73601_().m_71019_(var5, var6, var5 + 15, var6 + 15)) {
                           (var3 == null ? (var3 = new ArrayList()) : var3).add(var16);
                        }
                     }
                  }
               }
            } else {
               for (int var12 = var1 - 8; var12 <= var1 + 8; var12++) {
                  for (int var13 = var2 - 8; var13 <= var2 + 8; var13++) {
                     Object var14 = this.mbTMYdsObD(var8, var12, var13, true);
                     var4 &= var14 != null;
                     if (var14 instanceof CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var15 && var15.start.m_73601_().m_71019_(var5, var6, var5 + 15, var6 + 15)) {
                        (var3 == null ? (var3 = new ArrayList()) : var3).add(var15);
                     }
                  }
               }
            }
         }

         return var3 == null
            ? (var4 ? fEkBDofQZN : new CGhYUiugor.NpCoqGciQu.NJCBluNzvl(List.of(), false))
            : new CGhYUiugor.NpCoqGciQu.NJCBluNzvl(List.copyOf(var3), var4);
      }

      public void prefetchUnderground(int var1, int var2, int var3, int var4) {
         for (CGhYUiugor.NZNDHTsrdZ var6 : this.underSets) {
            StructurePlacement var7 = ((StructureSet)var6.foMhwcRPgW.m_203334_()).f_210004_();
            if (var7 instanceof RandomSpreadStructurePlacement var8) {
               int var14 = Math.max(1, var8.m_205003_());

               for (int var15 = Math.floorDiv(var1 - 8, var14); var15 <= Math.floorDiv(var3 + 8, var14); var15++) {
                  for (int var16 = Math.floorDiv(var2 - 8, var14); var16 <= Math.floorDiv(var4 + 8, var14); var16++) {
                     ChunkPos var13 = var8.m_227008_(this.seed, var15 * var14, var16 * var14);
                     if (var13.f_45578_ >= var1 - 8 && var13.f_45578_ <= var3 + 8 && var13.f_45579_ >= var2 - 8 && var13.f_45579_ <= var4 + 8) {
                        this.mbTMYdsObD(var6, var13.f_45578_, var13.f_45579_, false);
                     }
                  }
               }
            } else if (var7 instanceof ConcentricRingsStructurePlacement var9) {
               List var10 = this.mBHsguGmtc(var6, var9, var1, var2, false);
               if (var10 != null) {
                  for (ChunkPos var12 : var10) {
                     if (var12.f_45578_ >= var1 - 8 && var12.f_45578_ <= var3 + 8 && var12.f_45579_ >= var2 - 8 && var12.f_45579_ <= var4 + 8) {
                        this.mbTMYdsObD(var6, var12.f_45578_, var12.f_45579_, false);
                     }
                  }
               }
            }
         }
      }

      private Object mbTMYdsObD(CGhYUiugor.NZNDHTsrdZ var1, int var2, int var3, boolean var4) {
         long var5 = mitqOuaoQC(var1.fykBhWVrEI, var2, var3);
         Object var7 = this.underSolved.get(var5);
         if (var7 != null) {
            return var7;
         }

         StructurePlacement var8 = ((StructureSet)var1.foMhwcRPgW.m_203334_()).f_210004_();
         if (!(var8 instanceof ConcentricRingsStructurePlacement)) {
            try {
               if (!var8.m_255071_(this.state, var2, var3)) {
                  this.mPRnOziyBd(var5, fvmQYIRzpU);
                  return fvmQYIRzpU;
               }
            } catch (RuntimeException var12) {
               this.msZhlvNSBF(var8.getClass().getSimpleName(), var12);
               this.mPRnOziyBd(var5, fvmQYIRzpU);
               return fvmQYIRzpU;
            }
         }

         ExecutorService var9 = this.underBackground;
         if (var9 != null && !ftlFnqlqSH.get()) {
            if (var4) {
               fiFmOSpgCp.set(true);
               frojDubXPs.get().add(var5);
            }

            if (this.underPending.add(var5)) {
               try {
                  var9.execute(() -> this.mcAnbdBYld(var1, var2, var3, var5));
               } catch (RejectedExecutionException var11) {
                  this.underPending.remove(var5);
               }
            }

            return null;
         } else {
            if (!var4) {
               return null;
            }

            Object var10 = this.mtdbygMlBM(this.samplers == null ? null : this.samplers.get(), var1, var2, var3);
            this.mPRnOziyBd(var5, var10);
            return var10;
         }
      }

      private void mPRnOziyBd(long var1, Object var3) {
         if (this.underSolved.size() >= 1048576) {
            this.underSolved.values().removeIf(var0 -> var0 == fvmQYIRzpU);
         }

         this.underSolved.put(var1, var3);
      }

      private void mcAnbdBYld(CGhYUiugor.NZNDHTsrdZ var1, int var2, int var3, long var4) {
         try {
            this.keptReady.await();
            if (this.mzimmoyvto(var2, var3)) {
               this.leftBehind.incrementAndGet();
               return;
            }

            HeapGate.await();
            if (!this.underSolved.containsKey(var4)) {
               long var6 = System.nanoTime();
               Object var8 = this.mtdbygMlBM(this.samplers.get(), var1, var2, var3);
               this.underNanos.addAndGet(System.nanoTime() - var6);
               this.backgroundBySet
                  .merge(var1.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?"), System.nanoTime() - var6, Long::sum);
               this.underAsked.incrementAndGet();
               this.mPRnOziyBd(var4, var8);
               if (var8 instanceof CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var9) {
                  this.underFound.incrementAndGet();
                  BoundingBox var10 = var9.start.m_73601_();
                  this.mWDvThxdLK(new int[]{var10.m_162395_() - 60, var10.m_162398_() - 60, var10.m_162399_() + 60, var10.m_162401_() + 60, 0});
               }

               return;
            }
         } catch (InterruptedException var15) {
            Thread.currentThread().interrupt();
            return;
         } catch (RuntimeException | LinkageError var16) {
            this.msZhlvNSBF("an underground structure set", var16 instanceof RuntimeException var7 ? var7 : new RuntimeException(var16));
            return;
         } finally {
            this.underPending.remove(var4);
         }
      }

      private void mWDvThxdLK(int[] var1) {
         Consumer var2 = this.undergroundLaidOut;
         if (var2 != null) {
            var2.accept(var1);
         }

         Consumer var3 = this.laidOut;
         if (var3 != null) {
            var3.accept(var1);
         }
      }

      private Object mtdbygMlBM(CHGMGBDNqn var1, CGhYUiugor.NZNDHTsrdZ var2, int var3, int var4) {
         ChunkPos var5 = new ChunkPos(var3, var4);
         StructurePlacement var6 = ((StructureSet)var2.foMhwcRPgW.m_203334_()).f_210004_();

         try {
            if (!var6.m_255071_(this.state, var3, var4)) {
               return fvmQYIRzpU;
            }
         } catch (RuntimeException var23) {
            this.msZhlvNSBF(var6.getClass().getSimpleName(), var23);
            return fvmQYIRzpU;
         }

         Sampler var8 = this.exactClimate(var1);
         if (var8 != null) {
            CMIvQVsnCI.FAST.set(var8);
         }

         boolean var9 = var1 != null && this.layoutGenerator instanceof CUMsyulCnK;
         if (var9) {
            CUMsyulCnK.SAMPLER.set(var1);
         }

         StructureStart var7;
         try {
            var7 = this.mTWUBPLfkZ(var2, var5);
         } catch (RuntimeException var21) {
            this.msZhlvNSBF(var2.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("a structure set"), var21);
            return fvmQYIRzpU;
         } finally {
            if (var8 != null) {
               CMIvQVsnCI.FAST.remove();
            }

            if (var9) {
               CUMsyulCnK.SAMPLER.remove();
            }
         }

         if (fMhNOoTbDl) {
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0049 {} {} {} {}",
                  new Object[]{
                     var2.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("?"),
                     var3,
                     var4,
                     var7 == null
                        ? "no start"
                        : (
                           var7.m_73602_().isEmpty()
                              ? "empty start"
                              : var7.m_73602_().size()
                                 + " pieces "
                                 + var7.m_73601_()
                                 + (this.maNhVEGLfG().get(var7.m_226861_()) == null ? " NOT IN STEP ORDER" : "")
                        )
                  }
               );
         }

         if (var7 != null && !var7.m_73602_().isEmpty()) {
            int[] var10 = this.maNhVEGLfG().get(var7.m_226861_());
            if (var10 == null) {
               return fvmQYIRzpU;
            }

            List var11 = var7.m_73602_();
            CompoundTag[] var12 = new CompoundTag[var11.size()];
            StructurePieceSerializationContext var13 = this.mKXucxJSYe();

            for (int var14 = 0; var14 < var12.length; var14++) {
               try {
                  var12[var14] = ((StructurePiece)var11.get(var14)).m_192644_(var13);
               } catch (RuntimeException var20) {
                  var12[var14] = null;
               }
            }

            return new CGhYUiugor.NpCoqGciQu.NcgeuOFAPW(var7, var12, var10[0], var10[1]);
         } else {
            return fvmQYIRzpU;
         }
      }

      private Map<Structure, int[]> maNhVEGLfG() {
         Map var1 = this.stepOrder;
         if (var1 == null) {
            IdentityHashMap var2 = new IdentityHashMap();
            int[] var3 = new int[64];
            this.access.m_175515_(Registries.f_256944_).m_123024_().forEach(var2x -> {
               int var3x = var2x.m_226619_().ordinal();
               var2.put(var2x, new int[]{var3x, (int)(var3[var3x]++)});
            });
            var1 = var2;
            this.stepOrder = var2;
         }

         return var1;
      }

      private StructurePieceSerializationContext mKXucxJSYe() {
         if (this.pieceContext == null) {
            this.pieceContext = new StructurePieceSerializationContext(
               this.height instanceof ServerLevel var1 ? var1.m_7654_().m_177941_() : null, this.access, this.templates
            );
         }

         return this.pieceContext;
      }

      public List<CGhYUiugor.NpCoqGciQu.NlLbCjBGbw> piecesIn(CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var1, BoundingBox var2, long var3) {
         List var5 = var1.start.m_73602_();
         ArrayList var6 = new ArrayList();

         for (int var7 = 0; var7 < var5.size(); var7++) {
            StructurePiece var8 = (StructurePiece)var5.get(var7);
            if (var8.m_73547_().m_71049_(var2)) {
               StructurePiece var9 = null;
               CompoundTag var10;
               synchronized (var1) {
                  var10 = var1.fceNxvnTYq[var7] != Long.MIN_VALUE && var1.fceNxvnTYq[var7] != var3 ? var1.fERshYSOUC[var7] : var1.fIyqFEGMBh[var7];
               }

               if (var10 != null) {
                  try {
                     StructurePieceType var11 = (StructurePieceType)BuiltInRegistries.f_257014_.m_7745_(ResourceLocation.m_135820_(var10.m_128461_("id")));
                     var9 = var11 == null ? null : var11.m_207333_(this.mKXucxJSYe(), var10);
                  } catch (RuntimeException var13) {
                     var9 = null;
                  }
               }

               var6.add(new CGhYUiugor.NpCoqGciQu.NlLbCjBGbw(var7, var9 != null ? var9 : var8, var9 != null));
            }
         }

         return var6;
      }

      public void placed(CGhYUiugor.NpCoqGciQu.NcgeuOFAPW var1, CGhYUiugor.NpCoqGciQu.NlLbCjBGbw var2, long var3) {
         if (var2.loaded()) {
            synchronized (var1) {
               if (var1.fceNxvnTYq[var2.index()] != Long.MIN_VALUE) {
                  return;
               }
            }

            CompoundTag var5;
            try {
               var5 = var2.piece().m_192644_(this.mKXucxJSYe());
            } catch (RuntimeException var9) {
               return;
            }

            if (!var5.equals(var1.fIyqFEGMBh[var2.index()])) {
               synchronized (var1) {
                  if (var1.fceNxvnTYq[var2.index()] == Long.MIN_VALUE) {
                     var1.fceNxvnTYq[var2.index()] = var3;
                     var1.fERshYSOUC[var2.index()] = var5;
                  }
               }
            }
         }
      }

      private List<ChunkPos> mBHsguGmtc(CGhYUiugor.NZNDHTsrdZ var1, ConcentricRingsStructurePlacement var2, int var3, int var4, boolean var5) {
         List var6 = this.ringPositions.get(var1.fykBhWVrEI);
         if (var6 != null) {
            return var6;
         }

         ExecutorService var7 = this.background;
         if (var5 || var7 != null && !ftlFnqlqSH.get()) {
            if (var7 != null && !ftlFnqlqSH.get()) {
               synchronized (this.askedWithoutRings) {
                  this.askedWithoutRings[0] = Math.min(this.askedWithoutRings[0], var3);
                  this.askedWithoutRings[1] = Math.min(this.askedWithoutRings[1], var4);
                  this.askedWithoutRings[2] = Math.max(this.askedWithoutRings[2], var3);
                  this.askedWithoutRings[3] = Math.max(this.askedWithoutRings[3], var4);
               }

               if (var5) {
                  fiFmOSpgCp.set(true);
                  frojDubXPs.get().add(mHfoZjfmOW(var1.fykBhWVrEI));
               }

               if (this.ringsPending.add(var1.fykBhWVrEI)) {
                  try {
                     var7.execute(
                        () -> {
                           try {
                              long var3x = System.nanoTime();
                              List var5x = List.copyOf(this.state.m_255182_(var2));
                              this.ringPositions.put(var1.fykBhWVrEI, var5x);
                              SeedGenCore.LOGGER
                                 .info(
                                    "SGVK D0050 {} {} {}",
                                    new Object[]{
                                       var5x.size(),
                                       var1.foMhwcRPgW.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("?"),
                                       (System.nanoTime() - var3x) / 1000000L
                                    }
                                 );
                              int[] var6x;
                              synchronized (this.askedWithoutRings) {
                                 var6x = (int[])this.askedWithoutRings.clone();
                              }

                              for (ChunkPos var8x : var5x) {
                                 if (var8x.f_45578_ >= var6x[0] - 8
                                    && var8x.f_45578_ <= var6x[2] + 8
                                    && var8x.f_45579_ >= var6x[1] - 8
                                    && var8x.f_45579_ <= var6x[3] + 8) {
                                    this.mWDvThxdLK(
                                       new int[]{
                                          (var8x.f_45578_ - 8 << 4) - 60,
                                          (var8x.f_45579_ - 8 << 4) - 60,
                                          (var8x.f_45578_ + 9 << 4) + 60,
                                          (var8x.f_45579_ + 9 << 4) + 60,
                                          0
                                       }
                                    );
                                 }
                              }
                           } catch (RuntimeException | LinkageError var14) {
                              this.msZhlvNSBF(
                                 "the ring positions of an underground set", var14 instanceof RuntimeException var4x ? var4x : new RuntimeException(var14)
                              );
                           } finally {
                              this.ringsPending.remove(var1.fykBhWVrEI);
                           }
                        }
                     );
                  } catch (RejectedExecutionException var10) {
                     this.ringsPending.remove(var1.fykBhWVrEI);
                  }
               }

               return null;
            } else {
               List var8 = List.copyOf(this.state.m_255182_(var2));
               this.ringPositions.put(var1.fykBhWVrEI, var8);
               return var8;
            }
         } else {
            return null;
         }
      }

      private static long mHfoZjfmOW(int var0) {
         return mitqOuaoQC(var0, 134217727, 134217727);
      }

      private boolean mHaYCMOuDz(long var1) {
         for (CGhYUiugor.NZNDHTsrdZ var4 : this.underSets) {
            if (var1 == mHfoZjfmOW(var4.fykBhWVrEI)) {
               return this.ringPositions.containsKey(var4.fykBhWVrEI);
            }
         }

         return false;
      }

      public record NJCBluNzvl(List<CGhYUiugor.NpCoqGciQu.NcgeuOFAPW> starts, boolean complete) {
      }

      public static final class NcgeuOFAPW {
         final StructureStart start;
         final CompoundTag[] fIyqFEGMBh;
         final CompoundTag[] fERshYSOUC;
         final long[] fceNxvnTYq;
         final int fiBsAmiTId;
         final int fNpKaSmBWr;

         NcgeuOFAPW(StructureStart var1, CompoundTag[] var2, int var3, int var4) {
            this.start = var1;
            this.fIyqFEGMBh = var2;
            this.fERshYSOUC = new CompoundTag[var2.length];
            this.fceNxvnTYq = new long[var2.length];
            Arrays.fill(this.fceNxvnTYq, Long.MIN_VALUE);
            this.fiBsAmiTId = var3;
            this.fNpKaSmBWr = var4;
         }

         public StructureStart start() {
            return this.start;
         }

         public int mFYPmHibPY() {
            return this.fiBsAmiTId;
         }

         public int mijGyGzkIq() {
            return this.fNpKaSmBWr;
         }

         boolean miEKsOmfYj(int var1, int var2, int var3) {
            BoundingBox var4 = this.start.m_73601_();
            return var4.m_162399_() + 60 >= var1
               && var4.m_162395_() - 60 <= var1 + var3
               && var4.m_162401_() + 60 >= var2
               && var4.m_162398_() - 60 <= var2 + var3;
         }
      }

      public record NhmNtGvXmh(List<BlockPos> positions, List<BlockState> states) {
      }

      public record NlLbCjBGbw(int index, StructurePiece piece, boolean loaded) {
      }
   }

   record NuUTbSKoaP(ResourceLocation location, Rotation rotation, ResourceLocation processors) {
   }
}
