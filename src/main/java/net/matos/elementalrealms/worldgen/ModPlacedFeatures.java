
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
