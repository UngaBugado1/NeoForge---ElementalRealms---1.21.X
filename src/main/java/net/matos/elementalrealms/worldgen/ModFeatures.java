
package net.matos.elementalrealms.worldgen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.worldgen.feature.AncientRootsFeature;
import net.matos.elementalrealms.worldgen.feature.DenseTerraiteFormationFeature;
import net.matos.elementalrealms.worldgen.feature.EmberootSurfaceFeature;
import net.matos.elementalrealms.worldgen.feature.MudFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(
                    Registries.FEATURE,
                    ElementalRealms.MOD_ID
            );

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ANCIENT_ROOTS =
            FEATURES.register(
                    "ancient_roots",
                    () -> new AncientRootsFeature(
                            NoneFeatureConfiguration.CODEC
                    )
            );

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> EMBEROOT_SURFACE =
            FEATURES.register(
                    "emberoot_surface",
                    () -> new EmberootSurfaceFeature(
                            NoneFeatureConfiguration.CODEC
                    )
            );

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MUD =
            FEATURES.register(
                    "mud",
                    () -> new MudFeature(
                            NoneFeatureConfiguration.CODEC
                    )
            );

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DENSE_TERRAITE_FORMATION =
            FEATURES.register(
                    "dense_terraite_formation",
                    () -> new DenseTerraiteFormationFeature(
                            NoneFeatureConfiguration.CODEC
                    )
            );

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
