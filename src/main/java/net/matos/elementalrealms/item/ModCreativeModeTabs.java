package net.matos.elementalrealms.item;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementalRealms.MOD_ID);

    public static final Supplier<CreativeModeTab> TERRAVALE_TABS =
            CREATIVE_MODE_TABS.register("terravale_tabs", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.elementalrealms.terravale_tab"))
                    .icon(() -> new ItemStack(ModItems.VERINDITE_CRYSTAL.get()))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.VERINDITE_CRYSTAL.get());
                        pOutput.accept(ModItems.MOSSHROOM_CAP.get());
                        pOutput.accept(ModItems.MOSSHROOM_SPAWN_EGG.get());
                        pOutput.accept(ModItems.BUCKET_OF_MOSSHROOM.get());
                        pOutput.accept(ModItems.GOLDEN_ESSENCE.get());
                        pOutput.accept(ModItems.MOSSBACK_TOAD_SPAWN_EGG.get());
                        pOutput.accept(ModItems.ANCIENT_STEW.get());
                        pOutput.accept(ModBlocks.RAW_ANCIENT_MEAT.get());
                        pOutput.accept(ModItems.RAW_ANCIENT_CHOP.get());
                        pOutput.accept(ModBlocks.COOKED_ANCIENT_MEAT);
                        pOutput.accept(ModItems.COOKED_ANCIENT_CHOP.get());
                        pOutput.accept(ModItems.FUNGUS_SPORES.get());
                        pOutput.accept(ModItems.EMBEROOT.get());
                        pOutput.accept(ModItems.TECTORAX_SPAWN_EGG.get());
                        pOutput.accept(ModItems.ROCKSPINE_SPAWN_EGG.get());
                        pOutput.accept(ModItems.PRIMAL_CLUB.get());
                        pOutput.accept(ModBlocks.MOSSED_TERRAITE.get());
                        pOutput.accept(ModBlocks.TERRAITE.get());

                        pOutput.accept(ModBlocks.TERRAITE_COAL_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_IRON_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_COPPER_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_GOLD_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_LAPIS_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_REDSTONE_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_DIAMOND_ORE.get());
                        pOutput.accept(ModBlocks.TERRAITE_EMERALD_ORE.get());

                        pOutput.accept(ModBlocks.TERRAITE_STAIRS.get());
                        pOutput.accept(ModBlocks.TERRAITE_SLAB.get());
                        pOutput.accept(ModBlocks.TERRAITE_WALL.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE_STAIRS.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE_SLAB.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE_WALL.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.POLISHED_TERRAITE_BUTTON.get());
                        pOutput.accept(ModBlocks.TERRAITE_BRICKS.get());
                        pOutput.accept(ModBlocks.TERRAITE_BRICKS_STAIRS.get());
                        pOutput.accept(ModBlocks.TERRAITE_BRICKS_SLAB.get());
                        pOutput.accept(ModBlocks.TERRAITE_BRICKS_WALL.get());

                        pOutput.accept(ModBlocks.DENSE_TERRAITE.get());

                        pOutput.accept(ModBlocks.DENSE_TERRAITE_COAL_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_IRON_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_COPPER_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_GOLD_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get());

                        pOutput.accept(ModBlocks.COBBLED_DENSE_TERRAITE.get());
                        pOutput.accept(ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get());
                        pOutput.accept(ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get());
                        pOutput.accept(ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get());

                        pOutput.accept(ModBlocks.DENSE_POLISHED_TERRAITE.get());
                        pOutput.accept(ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get());
                        pOutput.accept(ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get());
                        pOutput.accept(ModBlocks.DENSE_POLISHED_TERRAITE_WALL.get());

                        pOutput.accept(ModBlocks.DENSE_TERRAITE_BRICKS.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_BRICK_WALL.get());

                        pOutput.accept(ModBlocks.DENSE_TERRAITE_TILES.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_TILE_SLAB.get());
                        pOutput.accept(ModBlocks.DENSE_TERRAITE_TILE_WALL.get());

                        pOutput.accept(ModBlocks.ARCHAIC_LOG.get());
                        pOutput.accept(ModBlocks.ARCHAIC_WOOD.get());
                        pOutput.accept(ModBlocks.STRIPPED_ARCHAIC_LOG.get());
                        pOutput.accept(ModBlocks.STRIPPED_ARCHAIC_WOOD.get());
                        pOutput.accept(ModBlocks.ARCHAIC_PLANKS.get());
                        pOutput.accept(ModBlocks.ARCHAIC_STAIRS.get());
                        pOutput.accept(ModBlocks.ARCHAIC_SLAB.get());
                        pOutput.accept(ModBlocks.ARCHAIC_FENCE.get());
                        pOutput.accept(ModBlocks.ARCHAIC_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.ARCHAIC_DOOR);
                        pOutput.accept(ModBlocks.ARCHAIC_TRAPDOOR);
                        pOutput.accept(ModBlocks.ARCHAIC_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.ARCHAIC_BUTTON.get());
                        pOutput.accept(ModBlocks.ARCHAIC_LEAVES.get());
                        pOutput.accept(ModBlocks.ARCHAIC_SAPLING.get());
                        pOutput.accept(ModBlocks.ANCIENT_ROOTS.get());
                        pOutput.accept(ModBlocks.GLOWING_FUNGUS.get());
                        pOutput.accept(ModBlocks.ANCIENT_LIGHT.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}