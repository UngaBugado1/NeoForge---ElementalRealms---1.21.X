package net.matos.elementalrealms.worldgen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.worldgen.tree.ArchaicTrunkPlacer;
import net.matos.elementalrealms.worldgen.tree.ArchaicFoliagePlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;

import java.util.List;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCHAIC_TREE_BIG_KEY =
            registerKey("archaic_tree_mega");

    // Vegetation growing on moss
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_GRASS_KEY =
            registerKey("moss_grass");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_MOSS_GRASS_KEY =
            registerKey("tall_moss_grass");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_FERN_KEY =
            registerKey("moss_fern");

    public static final ResourceKey<ConfiguredFeature<?, ?>> GLOWING_FUNGUS_KEY =
            registerKey("glowing_fungus");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_TORCHFLOWER_KEY =
            registerKey("moss_torchflower");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_PITCHER_PLANT_KEY =
            registerKey("moss_pitcher_plant");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_ROOTS_KEY =
            registerKey("ancient_roots");

    public static final ResourceKey<ConfiguredFeature<?, ?>> EMBEROOT_CROP_KEY =
            registerKey("emberoot_crop");

    // Mud shoreline
    public static final ResourceKey<ConfiguredFeature<?, ?>> MUD_KEY =
            registerKey("mud");

    // Dense Terraite formations
    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_FORMATION_KEY =
            registerKey("dense_terraite_formation");

    // Normal Terraite ores
    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_COAL_ORE_KEY =
            registerKey("terraite_coal_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_COPPER_ORE_KEY =
            registerKey("terraite_copper_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_IRON_ORE_KEY =
            registerKey("terraite_iron_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_GOLD_ORE_KEY =
            registerKey("terraite_gold_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_REDSTONE_ORE_KEY =
            registerKey("terraite_redstone_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_LAPIS_ORE_KEY =
            registerKey("terraite_lapis_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_DIAMOND_ORE_KEY =
            registerKey("terraite_diamond_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TERRAITE_EMERALD_ORE_KEY =
            registerKey("terraite_emerald_ore");

    // Dense Terraite ores
    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_COAL_ORE_KEY =
            registerKey("dense_terraite_coal_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_COPPER_ORE_KEY =
            registerKey("dense_terraite_copper_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_IRON_ORE_KEY =
            registerKey("dense_terraite_iron_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_GOLD_ORE_KEY =
            registerKey("dense_terraite_gold_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_REDSTONE_ORE_KEY =
            registerKey("dense_terraite_redstone_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_LAPIS_ORE_KEY =
            registerKey("dense_terraite_lapis_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_DIAMOND_ORE_KEY =
            registerKey("dense_terraite_diamond_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DENSE_TERRAITE_EMERALD_ORE_KEY =
            registerKey("dense_terraite_emerald_ore");


    public static void bootstrap(
            BootstrapContext<ConfiguredFeature<?, ?>> context
    ) {

        // GIANT ARCHAIC TREE
        register(
                context,
                ARCHAIC_TREE_BIG_KEY,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.ARCHAIC_LOG.get()),
                        new ArchaicTrunkPlacer(22, 2, 2),
                        BlockStateProvider.simple(ModBlocks.ARCHAIC_LEAVES.get()),
                        new ArchaicFoliagePlacer(
                                UniformInt.of(5, 6),
                                ConstantInt.of(0)
                        ),
                        new TwoLayersFeatureSize(2, 1, 2)
                ).ignoreVines().build()
        );

        // GRASS ON MOSS
        register(
                context,
                MOSS_GRASS_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        BlockStateProvider.simple(Blocks.SHORT_GRASS)
                )
        );

        // TALL GRASS ON MOSS
        register(
                context,
                TALL_MOSS_GRASS_KEY,
                Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        8,
                        5,
                        3,
                        PlacementUtils.inlinePlaced(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        BlockStateProvider.simple(Blocks.TALL_GRASS)
                                )
                        )
                )
        );

        // FERNS ON MOSS
        register(
                context,
                MOSS_FERN_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        BlockStateProvider.simple(Blocks.FERN)
                )
        );

        // GLOWING FUNGUS ON MOSS
        register(
                context,
                GLOWING_FUNGUS_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        BlockStateProvider.simple(ModBlocks.GLOWING_FUNGUS.get())
                )
        );

        // TORCHFLOWERS ON MOSS
        register(
                context,
                MOSS_TORCHFLOWER_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        BlockStateProvider.simple(Blocks.TORCHFLOWER)
                )
        );

        // PITCHER PLANTS ON MOSS
        register(
                context,
                MOSS_PITCHER_PLANT_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        BlockStateProvider.simple(Blocks.PITCHER_PLANT)
                )
        );

        // ANCIENT ROOTS
        register(
                context,
                ANCIENT_ROOTS_KEY,
                ModFeatures.ANCIENT_ROOTS.get(),
                NoneFeatureConfiguration.INSTANCE
        );

        // Emberoot naturally generating on surface moss.
        register(
                context,
                EMBEROOT_CROP_KEY,
                ModFeatures.EMBEROOT_SURFACE.get(),
                NoneFeatureConfiguration.INSTANCE
        );

        // Mud shoreline
        register(
                context,
                MUD_KEY,
                ModFeatures.MUD.get(),
                NoneFeatureConfiguration.INSTANCE
        );

        // Dense Terraite surface formations.
        register(
                context,
                DENSE_TERRAITE_FORMATION_KEY,
                ModFeatures.DENSE_TERRAITE_FORMATION.get(),
                NoneFeatureConfiguration.INSTANCE
        );

        // NORMAL TERRAITE ORES
        registerOre(context, TERRAITE_COAL_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_COAL_ORE.get(), 8);

        registerOre(context, TERRAITE_COPPER_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_COPPER_ORE.get(), 8);

        registerOre(context, TERRAITE_IRON_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_IRON_ORE.get(), 7);

        registerOre(context, TERRAITE_GOLD_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_GOLD_ORE.get(), 6);

        registerOre(context, TERRAITE_REDSTONE_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_REDSTONE_ORE.get(), 7);

        registerOre(context, TERRAITE_LAPIS_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_LAPIS_ORE.get(), 6);

        registerOre(context, TERRAITE_DIAMOND_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_DIAMOND_ORE.get(), 5);

        registerOre(context, TERRAITE_EMERALD_ORE_KEY,
                ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_EMERALD_ORE.get(), 3);

        // DENSE TERRAITE ORES
        registerOre(context, DENSE_TERRAITE_COAL_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_COAL_ORE.get(), 6);

        registerOre(context, DENSE_TERRAITE_COPPER_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_COPPER_ORE.get(), 6);

        registerOre(context, DENSE_TERRAITE_IRON_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_IRON_ORE.get(), 5);

        registerOre(context, DENSE_TERRAITE_GOLD_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_GOLD_ORE.get(), 4);

        registerOre(context, DENSE_TERRAITE_REDSTONE_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get(), 5);

        registerOre(context, DENSE_TERRAITE_LAPIS_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get(), 4);

        registerOre(context, DENSE_TERRAITE_DIAMOND_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get(), 3);

        registerOre(context, DENSE_TERRAITE_EMERALD_ORE_KEY,
                ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get(), 2);
    }

    private static void registerOre(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            Block targetBlock,
            Block oreBlock,
            int veinSize
    ) {
        register(
                context,
                key,
                Feature.ORE,
                new OreConfiguration(
                        List.of(
                                OreConfiguration.target(
                                        new BlockMatchTest(targetBlock),
                                        oreBlock.defaultBlockState()
                                )
                        ),
                        veinSize
                )
        );
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> registerKey(
            String name
    ) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(
                        ElementalRealms.MOD_ID,
                        name
                )
        );
    }

    private static <FC extends FeatureConfiguration,
            F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC configuration
    ) {
        context.register(
                key,
                new ConfiguredFeature<>(feature, configuration)
        );
    }
}