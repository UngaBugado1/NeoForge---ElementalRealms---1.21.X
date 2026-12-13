
package net.matos.elementalrealms.worldgen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.worldgen.tree.ArchaicTrunkPlacer;
import net.matos.elementalrealms.worldgen.tree.ArchaicFoliagePlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCHAIC_TREE_SMALL_KEY =
            registerKey("archaic_tree_small");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCHAIC_TREE_BIG_KEY =
            registerKey("archaic_tree_mega");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        // SMALL ARCHAIC TREE
        register(
                context,
                ARCHAIC_TREE_SMALL_KEY,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.ARCHAIC_LOG.get()),
                        new ForkingTrunkPlacer(5, 3, 2),
                        BlockStateProvider.simple(ModBlocks.ARCHAIC_LEAVES.get()),
                        new BlobFoliagePlacer(
                                ConstantInt.of(3),
                                ConstantInt.of(2),
                                3
                        ),
                        new TwoLayersFeatureSize(1, 0, 2)
                ).build()
        );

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
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID, name)
        );
    }

    private static <FC extends net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration,
            F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC configuration
    ) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
