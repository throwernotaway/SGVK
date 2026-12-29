package mobius.seedgen.pc67daf3f;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.core.platform.Loader;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

final class CghKAJfuCN {
   private static final int fpuWFXwqDa = 2;
   private static final String fLCHBHcSmq = "SGLC";

   private CghKAJfuCN() {
   }

   static String signature(Holder<Biome> var0) {
      StringBuilder var1 = new StringBuilder();
      List var2 = ((Biome)var0.m_203334_()).m_47536_().m_47818_();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         var1.append(var3).append(':');

         for (Holder var5 : (HolderSet)var2.get(var3)) {
            var1.append(
                  var5.m_203543_()
                     .map(var0x -> var0x.m_135782_().toString())
                     .orElse(
                        String.valueOf(
                           BuiltInRegistries.f_256810_.m_7981_(((ConfiguredFeature)((PlacedFeature)var5.m_203334_()).f_191775_().m_203334_()).f_65377_())
                        )
                     )
               )
               .append(',');
         }

         var1.append(';');
      }

      return var1.toString();
   }

   static String fileOf(Holder<Biome> var0) {
      return var0.m_203543_().map(var0x -> var0x.m_135782_().m_135827_() + "/" + var0x.m_135782_().m_135815_() + ".bin").orElse(null);
   }

   static Path cacheDir() {
      String var0 = System.getProperty("seedgen.learneddir");
      return var0 != null ? Path.of(var0) : Loader.IT.configDir().resolve("sgvulkanite").resolve("learned").resolve("2");
   }

   static CghKAJfuCN.Stored load(Holder<Biome> var0, long var1) {
      String var3 = fileOf(var0);
      if (var3 == null) {
         return null;
      }

      String var4 = signature(var0);

      try (InputStream var5 = CghKAJfuCN.class.getResourceAsStream("/mobius/seedgen/learned/" + var3)) {
         if (var5 != null) {
            CghKAJfuCN.Stored var6 = read(var5, var4, var1);
            if (var6 != null) {
               return var6;
            }
         }
      } catch (IOException | RuntimeException var14) {
         SeedGenCore.LOGGER.debug("SGVulkanite could not read the bundled cover {}: {}", var3, var14.toString());
      }

      Path var15 = cacheDir().resolve(var3);
      if (Files.isRegularFile(var15)) {
         try (InputStream var16 = Files.newInputStream(var15)) {
            return read(var16, var4, var1);
         } catch (IOException | RuntimeException var12) {
            SeedGenCore.LOGGER.debug("SGVulkanite could not read the learned cover {}: {}", var15, var12.toString());
         }
      }

      return null;
   }

   static void save(Holder<Biome> var0, CPgIhrNNkk var1, List<String> var2, String var3) {
      String var4 = fileOf(var0);
      if (var4 != null) {
         ArrayList var5 = new ArrayList<>(List.of(cacheDir().resolve(var4)));
         String var6 = System.getProperty("seedgen.learnedout");
         if (var6 != null) {
            var5.add(Path.of(var6).resolve(var4));
         }

         for (Path var8 : var5) {
            try {
               Files.createDirectories(var8.getParent());
               Path var9 = var8.resolveSibling(var8.getFileName() + ".tmp");

               try (DataOutputStream var10 = new DataOutputStream(new GZIPOutputStream(Files.newOutputStream(var9)))) {
                  mUuDHkecVF(var10, signature(var0), var1, var2, var3);
               }

               Files.move(var9, var8, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException | RuntimeException var15) {
               SeedGenCore.LOGGER.debug("SGVulkanite could not save the learned cover {}: {}", var8, var15.toString());
            }
         }
      }
   }

   private static void mUuDHkecVF(DataOutputStream var0, String var1, CPgIhrNNkk var2, List<String> var3, String var4) throws IOException {
      Object2IntOpenHashMap var5 = new Object2IntOpenHashMap();
      ArrayList var6 = new ArrayList();

      for (CPgIhrNNkk.Feature var10 : var2.features) {
         for (CPgIhrNNkk.Piece var14 : var10.pieces) {
            ObjectIterator var15 = var14.turns()[0].values().iterator();

            while (var15.hasNext()) {
               CPgIhrNNkk.Column var16 = (CPgIhrNNkk.Column)var15.next();

               for (BlockState var20 : var16.states()) {
                  if (!var5.containsKey(var20)) {
                     var5.put(var20, var6.size());
                     var6.add(BlockStateParser.m_116769_(var20));
                  }
               }
            }
         }
      }

      var0.writeUTF("SGLC");
      var0.writeInt(2);
      var0.writeUTF(var1);
      var0.writeUTF(var4);
      var0.writeInt(var6.size());

      for (String var24 : var6) {
         var0.writeUTF(var24);
      }

      var0.writeInt(var2.features.length);

      for (CPgIhrNNkk.Feature var28 : var2.features) {
         var0.writeUTF(var28.name);
         var0.writeByte(var28.kind);
         var0.writeDouble(var28.density);
         var0.writeBoolean(var28.single);
         var0.writeInt(var28.reach);
         var0.writeInt(var28.pieces.length);

         for (CPgIhrNNkk.Piece var32 : var28.pieces) {
            Int2ObjectOpenHashMap var33 = var32.turns()[0];
            var0.writeUTF(var32.anchor() == null ? "" : BuiltInRegistries.f_256975_.m_7981_(var32.anchor()).toString());
            var0.writeInt(var33.size());
            ObjectIterator var34 = var33.int2ObjectEntrySet().iterator();

            while (var34.hasNext()) {
               Entry var35 = (Entry)var34.next();
               CPgIhrNNkk.Column var36 = (CPgIhrNNkk.Column)var35.getValue();
               var0.writeInt(var35.getIntKey());
               var0.writeInt(var36.dy().length);

               for (int var37 = 0; var37 < var36.dy().length; var37++) {
                  var0.writeShort(var36.dy()[var37]);
                  var0.writeInt(var5.getInt(var36.states()[var37]));
                  var0.writeByte((var36.intoRock()[var37] ? 1 : 0) | (var36.seen()[var37] ? 2 : 0));
               }
            }
         }
      }

      var0.writeInt(var3.size());

      for (String var26 : var3) {
         var0.writeUTF(var26);
      }
   }

   private static CghKAJfuCN.Stored read(InputStream var0, String var1, long var2) throws IOException {
      DataInputStream var4 = new DataInputStream(new GZIPInputStream(var0));
      if ("SGLC".equals(var4.readUTF()) && var4.readInt() == 2 && var1.equals(var4.readUTF())) {
         String var5 = var4.readUTF();
         BlockState[] var6 = new BlockState[var4.readInt()];

         for (int var7 = 0; var7 < var6.length; var7++) {
            String var8 = var4.readUTF();

            try {
               var6[var7] = BlockStateParser.m_245437_(BuiltInRegistries.f_256975_.m_255303_(), var8, false).f_234748_();
            } catch (CommandSyntaxException var30) {
               return null;
            }
         }

         CPgIhrNNkk.Feature[] var31 = new CPgIhrNNkk.Feature[var4.readInt()];

         for (int var32 = 0; var32 < var31.length; var32++) {
            String var9 = var4.readUTF();
            byte var10 = var4.readByte();
            double var11 = var4.readDouble();
            boolean var13 = var4.readBoolean();
            int var14 = var4.readInt();
            CPgIhrNNkk.Piece[] var15 = new CPgIhrNNkk.Piece[var4.readInt()];

            for (int var16 = 0; var16 < var15.length; var16++) {
               Int2ObjectOpenHashMap var17 = new Int2ObjectOpenHashMap();
               String var18 = var4.readUTF();
               Block var19 = var18.isEmpty() ? null : (Block)BuiltInRegistries.f_256975_.m_6612_(new ResourceLocation(var18)).orElse(null);
               int var20 = var4.readInt();

               for (int var21 = 0; var21 < var20; var21++) {
                  int var22 = var4.readInt();
                  int var23 = var4.readInt();
                  int[] var24 = new int[var23];
                  BlockState[] var25 = new BlockState[var23];
                  boolean[] var26 = new boolean[var23];
                  boolean[] var27 = new boolean[var23];

                  for (int var28 = 0; var28 < var23; var28++) {
                     var24[var28] = var4.readShort();
                     var25[var28] = var6[var4.readInt()];
                     byte var29 = var4.readByte();
                     var26[var28] = (var29 & 1) != 0;
                     var27[var28] = (var29 & 2) != 0;
                  }

                  var17.put(var22, new CPgIhrNNkk.Column(var24, var25, var26, var27));
               }

               var15[var16] = CPgIhrNNkk.turned(var17, var19);
            }

            var31[var32] = new CPgIhrNNkk.Feature(var9, var10, var15, var11, var13, var14, CPgIhrNNkk.salt(var2, var9, var10));
         }

         ArrayList var33 = new ArrayList();

         for (int var34 = var4.readInt(); var34 > 0; var34--) {
            var33.add(var4.readUTF());
         }

         return new CghKAJfuCN.Stored(CPgIhrNNkk.of(var31, var5), List.copyOf(var33), var5);
      } else {
         return null;
      }
   }

   record Stored(CPgIhrNNkk cover, List<String> free, String summary) {
   }
}
