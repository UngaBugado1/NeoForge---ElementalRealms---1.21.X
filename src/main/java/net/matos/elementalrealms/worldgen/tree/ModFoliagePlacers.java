
package net.matos.elementalrealms.worldgen.tree;

import net.matos.elementalrealms.ElementalRealms;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFoliagePlacers {

    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS =
            DeferredRegister.create(
                    Registries.FOLIAGE_PLACER_TYPE,
                    ElementalRealms.MOD_ID
            );

    public static final DeferredHolder<
            FoliagePlacerType<?>,
            FoliagePlacerType<ArchaicFoliagePlacer>
            > ARCHAIC_FOLIAGE_PLACER = FOLIAGE_PLACERS.register(
            "archaic",
            () -> new FoliagePlacerType<>(ArchaicFoliagePlacer.CODEC)
    );

    public static void register(IEventBus eventBus) {
        FOLIAGE_PLACERS.register(eventBus);
    }
}
