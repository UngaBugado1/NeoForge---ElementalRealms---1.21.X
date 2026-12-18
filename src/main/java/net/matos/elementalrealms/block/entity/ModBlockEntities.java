package net.matos.elementalrealms.block.entity;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ElementalRealms.MOD_ID);

    public static final Supplier<BlockEntityType<AncientLightBlockEntity>> ANCIENT_LIGHT =
            BLOCK_ENTITIES.register("ancient_light", () ->
                    BlockEntityType.Builder.of(
                            AncientLightBlockEntity::new,
                            ModBlocks.ANCIENT_LIGHT.get()
                    ).build(null)
            );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
