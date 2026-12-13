package net.matos.elementalrealms.worldgen.tree;

import net.matos.elementalrealms.ElementalRealms;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTrunkPlacers {

    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS =
            DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, ElementalRealms.MOD_ID);

    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<ArchaicTrunkPlacer>>
            ARCHAIC_TRUNK_PLACER = TRUNK_PLACERS.register(
            "archaic",
            () -> new TrunkPlacerType<>(ArchaicTrunkPlacer.CODEC)
    );

    public static void register(IEventBus eventBus) {
        TRUNK_PLACERS.register(eventBus);
    }
}