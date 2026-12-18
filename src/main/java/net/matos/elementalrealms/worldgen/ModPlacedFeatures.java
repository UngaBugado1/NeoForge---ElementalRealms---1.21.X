
package net.matos.elementalrealms.worldgen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> ARCHAIC_PLACED_KEY =
            registerKey("archaic_placed");

    public static final ResourceKey<PlacedFeature> MOSS_GRASS_PLACED_KEY =
            registerKey("moss_grass_placed");

    public static final ResourceKey<PlacedFeature> TALL_MOSS_GRASS_PLACED_KEY =
            registerKey("tall_moss_grass_placed");

    public static final ResourceKey<PlacedFeature> MOSS_FERN_PLACED_KEY =
            registerKey("moss_fern_placed");

    public static final ResourceKey<PlacedFeature> MOSS_POPPY_PLACED_KEY =
            registerKey("moss_poppy_placed");

    public static final ResourceKey<PlacedFeature> MOSS_DANDELION_PLACED_KEY =
            registerKey("moss_dandelion_placed");

    public static final ResourceKey<PlacedFeature> MOSS_AZURE_BLUET_PLACED_KEY =
            registerKey("moss_azure_bluet_placed");

    public static final ResourceKey<PlacedFeature> ANCIENT_ROOTS_PLACED_KEY =
            registerKey("ancient_roots_placed");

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

        // Grass: relatively common
        register(
                context,
                MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_GRASS_KEY
                ),
                mossVegetationPlacement(60)
        );

        register(
                context,
                TALL_MOSS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.TALL_MOSS_GRASS_KEY
                ),
                mossVegetationPlacement(5)
        );

        // Ferns: less common
        register(
                context,
                MOSS_FERN_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_FERN_KEY
                ),
                mossVegetationPlacement(10)
        );

        // Flowers: occasional
        register(
                context,
                MOSS_POPPY_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.GLOWING_FUNGUS_KEY
                ),
                mossVegetationPlacement(2)
        );

        register(
                context,
                MOSS_DANDELION_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_DANDELION_KEY
                ),
                mossVegetationPlacement(2)
        );

        register(
                context,
                MOSS_AZURE_BLUET_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.MOSS_AZURE_BLUET_KEY
                ),
                mossVegetationPlacement(2)
        );

        // Ancient Roots growing on moss
        register(
                context,
                ANCIENT_ROOTS_PLACED_KEY,
                configuredFeatures.getOrThrow(
                        ModConfiguredFeatures.ANCIENT_ROOTS_KEY
                ),
                mossVegetationPlacement(4)
        );
    }

    private static List<PlacementModifier> mossVegetationPlacement(
            int count
    ) {
        return List.of(
                CountPlacement.of(count),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,

                // Only place vegetation in empty spaces above moss blocks.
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
