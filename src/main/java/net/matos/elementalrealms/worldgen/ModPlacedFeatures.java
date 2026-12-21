
package net.matos.elementalrealms.worldgen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> ARCHAIC_PLACED_KEY =
            registerKey("archaic_placed");

    // Surface vegetation
    public static final ResourceKey<PlacedFeature> MOSS_GRASS_PLACED_KEY =
            registerKey("moss_grass_placed");

    public static final ResourceKey<PlacedFeature> TALL_MOSS_GRASS_PLACED_KEY =
            registerKey("tall_moss_grass_placed");

    public static final ResourceKey<PlacedFeature> MOSS_FERN_PLACED_KEY =
            registerKey("moss_fern_placed");

    public static final ResourceKey<PlacedFeature> MOSS_GLOWING_FUNGUS_PLACED_KEY =
            registerKey("moss_glowing_fungus_placed");

    public static final ResourceKey<PlacedFeature> MOSS_TORCHFLOWER_PLACED_KEY =
            registerKey("moss_torchflower_placed");

    public static final ResourceKey<PlacedFeature> MOSS_PITCHER_PLANT_PLACED_KEY =
            registerKey("moss_pitcher_plant_placed");

    public static final ResourceKey<PlacedFeature> ANCIENT_ROOTS_PLACED_KEY =
            registerKey("ancient_roots_placed");

    public static final ResourceKey<PlacedFeature> EMBEROOT_CROP_PLACED_KEY =
            registerKey("emberoot_crop_placed");

    // Mud shoreline
    public static final ResourceKey<PlacedFeature> MUD_PLACED_KEY =
            registerKey("mud_placed");

    // Dense Terraite formations
    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_FORMATION_PLACED_KEY =
            registerKey("dense_terraite_formation_placed");

    // Cave vegetation
    public static final ResourceKey<PlacedFeature> CAVE_MOSS_GRASS_PLACED_KEY =
            registerKey("cave_moss_grass_placed");

    public static final ResourceKey<PlacedFeature> CAVE_TALL_MOSS_GRASS_PLACED_KEY =
            registerKey("cave_tall_moss_grass_placed");

    public static final ResourceKey<PlacedFeature> CAVE_MOSS_FERN_PLACED_KEY =
            registerKey("cave_moss_fern_placed");

    public static final ResourceKey<PlacedFeature> CAVE_MOSS_GLOWING_FUNGUS_PLACED_KEY =
            registerKey("cave_moss_glowing_fungus_placed");

    public static final ResourceKey<PlacedFeature> CAVE_MOSS_TORCHFLOWER_PLACED_KEY =
            registerKey("cave_moss_torchflower_placed");

    public static final ResourceKey<PlacedFeature> CAVE_MOSS_PITCHER_PLANT_PLACED_KEY =
            registerKey("cave_moss_pitcher_plant_placed");

    public static final ResourceKey<PlacedFeature> CAVE_ANCIENT_ROOTS_PLACED_KEY =
            registerKey("cave_ancient_roots_placed");

    // Normal Terraite ores
    public static final ResourceKey<PlacedFeature> TERRAITE_COAL_ORE_PLACED_KEY =
            registerKey("terraite_coal_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_COPPER_ORE_PLACED_KEY =
            registerKey("terraite_copper_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_IRON_ORE_PLACED_KEY =
            registerKey("terraite_iron_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_GOLD_ORE_PLACED_KEY =
            registerKey("terraite_gold_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_REDSTONE_ORE_PLACED_KEY =
            registerKey("terraite_redstone_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_LAPIS_ORE_PLACED_KEY =
            registerKey("terraite_lapis_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_DIAMOND_ORE_PLACED_KEY =
            registerKey("terraite_diamond_ore_placed");

    public static final ResourceKey<PlacedFeature> TERRAITE_EMERALD_ORE_PLACED_KEY =
            registerKey("terraite_emerald_ore_placed");

    // Dense Terraite ores
    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_COAL_ORE_PLACED_KEY =
            registerKey("dense_terraite_coal_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_COPPER_ORE_PLACED_KEY =
            registerKey("dense_terraite_copper_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_IRON_ORE_PLACED_KEY =
            registerKey("dense_terraite_iron_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_GOLD_ORE_PLACED_KEY =
            registerKey("dense_terraite_gold_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_REDSTONE_ORE_PLACED_KEY =
            registerKey("dense_terraite_redstone_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_LAPIS_ORE_PLACED_KEY =
            registerKey("dense_terraite_lapis_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_DIAMOND_ORE_PLACED_KEY =
            registerKey("dense_terraite_diamond_ore_placed");

    public static final ResourceKey<PlacedFeature> DENSE_TERRAITE_EMERALD_ORE_PLACED_KEY =
            registerKey("dense_terraite_emerald_ore_placed");


    public static void bootstrap(BootstrapContext<PlacedFeature> context) {

        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);

        // Archaic trees
        register(
                context,
                ARCHAIC_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.ARCHAIC_TREE_BIG_KEY
                ),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(0, 0.5f, 1),
                        ModBlocks.ARCHAIC_SAPLING.get()
                )
        );

        // SURFACE VEGETATION

        // Grass
        register(
                context,
                MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_GRASS_KEY
                ),
                mossSurfaceVegetationPlacement(30)
        );

        register(
                context,
                TALL_MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.TALL_MOSS_GRASS_KEY
                ),
                mossSurfaceVegetationPlacement(3)
        );

        // Ferns
        register(
                context,
                MOSS_FERN_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_FERN_KEY
                ),
                mossSurfaceVegetationPlacement(6)
        );

        // Glowing Fungus
        register(
                context,
                MOSS_GLOWING_FUNGUS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.GLOWING_FUNGUS_KEY
                ),
                mossSurfaceVegetationPlacement(1)
        );

        register(
                context,
                MOSS_TORCHFLOWER_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_TORCHFLOWER_KEY
                ),
                mossSurfaceVegetationPlacement(1)
        );

        register(
                context,
                MOSS_PITCHER_PLANT_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_PITCHER_PLANT_KEY
                ),
                mossSurfaceVegetationPlacement(1)
        );

        // Ancient Roots growing on surface moss
        register(
                context,
                ANCIENT_ROOTS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.ANCIENT_ROOTS_KEY
                ),
                mossSurfaceVegetationPlacement(2)
        );

        // Emberoot: checks every surface column in the current chunk.
        // The custom feature checks the biome at each candidate position.
        register(
                context,
                EMBEROOT_CROP_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.EMBEROOT_CROP_KEY
                ),
                mossSurfaceVegetationPlacement(2)
        );

        // MUD SHORELINE
        register(
                context,
                MUD_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MUD_KEY
                ),
                List.of(
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP
                )
        );

        // DENSE TERRAITE BOULDERS AND SPIRES
        // The feature itself checks that the position is directly above moss.
        register(
                context,
                DENSE_TERRAITE_FORMATION_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.DENSE_TERRAITE_FORMATION_KEY
                ),
                List.of(
                        RarityFilter.onAverageOnceEvery(16),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BlockPredicateFilter.forPredicate(
                                BlockPredicate.allOf(
                                        BlockPredicate.matchesBlocks(
                                                new Vec3i(0, -1, 0),
                                                Blocks.MOSS_BLOCK
                                        ),
                                        BlockPredicate.matchesBlocks(
                                                new Vec3i(0, 0, 0),
                                                Blocks.AIR
                                        )
                                )
                        ),
                        BiomeFilter.biome()
                )
        );


        // CAVE VEGETATION

        // Grass
        register(
                context,
                CAVE_MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_GRASS_KEY
                ),
                mossCaveVegetationPlacement(256)
        );

        register(
                context,
                CAVE_TALL_MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.TALL_MOSS_GRASS_KEY
                ),
                mossCaveVegetationPlacement(192)
        );

        // Ferns
        register(
                context,
                CAVE_MOSS_FERN_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_FERN_KEY
                ),
                mossCaveVegetationPlacement(256)
        );

        // Glowing Fungus
        register(
                context,
                CAVE_MOSS_GLOWING_FUNGUS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.GLOWING_FUNGUS_KEY
                ),
                mossCaveVegetationPlacement(80)
        );

        register(
                context,
                CAVE_MOSS_TORCHFLOWER_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_TORCHFLOWER_KEY
                ),
                mossCaveVegetationPlacement(48)
        );

        register(
                context,
                CAVE_MOSS_PITCHER_PLANT_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_PITCHER_PLANT_KEY
                ),
                mossCaveVegetationPlacement(24)
        );

        // Ancient Roots growing on cave moss
        register(
                context,
                CAVE_ANCIENT_ROOTS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.ANCIENT_ROOTS_KEY
                ),
                mossCaveVegetationPlacement(96)
        );

        // NORMAL TERRAITE ORES
        // Normal Terraite generates above the Dense Terraite layer.

        // Coal: higher elevations
        registerOre(
                context,
                TERRAITE_COAL_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_COAL_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        10,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(64),
                                VerticalAnchor.absolute(319)
                        )
                )
        );

        // Copper: middle elevations
        registerOre(
                context,
                TERRAITE_COPPER_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_COPPER_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        8,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(112)
                        )
                )
        );

        // Iron: middle and lower elevations
        registerOre(
                context,
                TERRAITE_IRON_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_IRON_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        8,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(80)
                        )
                )
        );

        // Gold: lower elevations
        registerOre(
                context,
                TERRAITE_GOLD_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_GOLD_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        5,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(40)
                        )
                )
        );

        // Redstone: deepest normal Terraite
        registerOre(
                context,
                TERRAITE_REDSTONE_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_REDSTONE_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        5,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(32)
                        )
                )
        );

        // Lapis: lower-middle elevations
        registerOre(
                context,
                TERRAITE_LAPIS_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_LAPIS_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        4,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(64)
                        )
                )
        );

        // Diamond: deepest normal Terraite
        registerOre(
                context,
                TERRAITE_DIAMOND_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_DIAMOND_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        3,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(24)
                        )
                )
        );

        // Emerald: distributed throughout normal Terraite
        registerOre(
                context,
                TERRAITE_EMERALD_ORE_PLACED_KEY,
                ModConfiguredFeatures.TERRAITE_EMERALD_ORE_KEY,
                ModOrePlacements.rareOrePlacement(
                        5,
                        HeightRangePlacement.uniform(
                                VerticalAnchor.absolute(9),
                                VerticalAnchor.absolute(319)
                        )
                )
        );

        // DENSE TERRAITE ORES
        // Dense Terraite occupies the deep layer, fading out towards Y=8.

        registerOre(
                context,
                DENSE_TERRAITE_COAL_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_COAL_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        4,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-24),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_COPPER_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_COPPER_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        4,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-48),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_IRON_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_IRON_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        3,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-64),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_GOLD_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_GOLD_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        2,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-64),
                                VerticalAnchor.absolute(0)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_REDSTONE_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_REDSTONE_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        3,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-64),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_LAPIS_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_LAPIS_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        2,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-48),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_DIAMOND_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_DIAMOND_ORE_KEY,
                ModOrePlacements.commonOrePlacement(
                        2,
                        HeightRangePlacement.triangle(
                                VerticalAnchor.absolute(-64),
                                VerticalAnchor.absolute(8)
                        )
                )
        );

        registerOre(
                context,
                DENSE_TERRAITE_EMERALD_ORE_PLACED_KEY,
                ModConfiguredFeatures.DENSE_TERRAITE_EMERALD_ORE_KEY,
                ModOrePlacements.rareOrePlacement(
                        8,
                        HeightRangePlacement.uniform(
                                VerticalAnchor.absolute(-64),
                                VerticalAnchor.absolute(8)
                        )
                )
        );
    }

    // Surface placement: only the highest surface is targeted.
    private static List<PlacementModifier> mossSurfaceVegetationPlacement(
            int count
    ) {
        return List.of(
                CountPlacement.of(count),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,

                // Only place vegetation above moss blocks.
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(
                                BlockPredicate.matchesBlocks(
                                        new Vec3i(0, -1, 0),
                                        Blocks.MOSS_BLOCK
                                ),
                                BlockPredicate.matchesBlocks(
                                        new Vec3i(0, 0, 0),
                                        Blocks.AIR
                                )
                        )
                ),

                BiomeFilter.biome()
        );
    }

    // Cave placement: searches downwards for moss-covered cave floors.
    private static List<PlacementModifier> mossCaveVegetationPlacement(
            int count
    ) {
        return List.of(
                CountPlacement.of(count),
                InSquarePlacement.spread(),

                HeightRangePlacement.uniform(
                        VerticalAnchor.bottom(),
                        VerticalAnchor.top()
                ),

                // Search downwards through air until a Moss Block is found.
                EnvironmentScanPlacement.scanningFor(
                        Direction.DOWN,
                        BlockPredicate.matchesBlocks(
                                new Vec3i(0, 0, 0),
                                Blocks.MOSS_BLOCK
                        ),
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        32
                ),

                // Move one block above the Moss Block.
                RandomOffsetPlacement.vertical(ConstantInt.of(1)),

                // Only allow positions at least 8 blocks below the surface.
                SurfaceRelativeThresholdFilter.of(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        -384,
                        -8
                ),

                // Allow cave air as well as ordinary air.
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(
                                BlockPredicate.matchesBlocks(
                                        new Vec3i(0, -1, 0),
                                        Blocks.MOSS_BLOCK
                                ),
                                BlockPredicate.ONLY_IN_AIR_PREDICATE
                        )
                ),

                BiomeFilter.biome()
        );
    }

    private static void registerOre(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> placedKey,
            ResourceKey<ConfiguredFeature<?, ?>> configuredKey,
            List<PlacementModifier> modifiers
    ) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);

        register(
                context,
                placedKey,
                configuredFeatures.getOrThrow(configuredKey),
                modifiers
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(
                Registries.PLACED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(
                        ElementalRealms.MOD_ID,
                        name
                )
        );
    }

    private static void register(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> key,
            Holder<ConfiguredFeature<?, ?>> configuration,
            List<PlacementModifier> modifiers
    ) {
        context.register(
                key,
                new PlacedFeature(configuration, List.copyOf(modifiers))
        );
    }
}
