package net.matos.elementalrealms.block;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.custom.CookedAncientMeatBlock;
import net.matos.elementalrealms.block.custom.RawAncientMeatBlock;
import net.matos.elementalrealms.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ElementalRealms.MOD_ID);

    public static final DeferredBlock<RawAncientMeatBlock> RAW_ANCIENT_MEAT =
            registerBlock("raw_ancient_meat", () -> new RawAncientMeatBlock(BlockBehaviour.Properties.of()
                    .strength(0.8F)
                    .sound(SoundType.HONEY_BLOCK)));

    public static final DeferredBlock<CookedAncientMeatBlock> COOKED_ANCIENT_MEAT =
            registerBlock("cooked_ancient_meat", () -> new CookedAncientMeatBlock(BlockBehaviour.Properties.of()
                    .strength(0.8F)
                    .sound(SoundType.HONEY_BLOCK)));



    // Terraite
    public static final DeferredBlock<Block> TERRAITE = registerBlock("terraite",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.TUFF).strength(3f)));

    public static final DeferredBlock<Block> TERRAITE_STAIRS = registerBlock("terraite_stairs",
            () -> new StairBlock(ModBlocks.TERRAITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_SLAB = registerBlock("terraite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_WALL = registerBlock("terraite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF).strength(3f).requiresCorrectToolForDrops()));




    public static final DeferredBlock<Block> POLISHED_TERRAITE = registerBlock("polished_terraite",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3)));

    public static final DeferredBlock<Block> POLISHED_TERRAITE_STAIRS = registerBlock("polished_terraite_stairs",
            () -> new StairBlock(ModBlocks.POLISHED_TERRAITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> POLISHED_TERRAITE_SLAB = registerBlock("polished_terraite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> POLISHED_TERRAITE_WALL = registerBlock("polished_terraite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> POLISHED_TERRAITE_PRESSURE_PLATE = registerBlock("polished_terraite_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.POLISHED_BLACKSTONE, BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> POLISHED_TERRAITE_BUTTON = registerBlock("polished_terraite_button",
            () -> new ButtonBlock(BlockSetType.POLISHED_BLACKSTONE, 10, BlockBehaviour.Properties.of().sound(SoundType.POLISHED_TUFF).strength(3f).noCollission()));




    public static final DeferredBlock<Block> TERRAITE_BRICKS = registerBlock("terraite_bricks",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3)));

    public static final DeferredBlock<Block> TERRAITE_BRICKS_STAIRS = registerBlock("terraite_bricks_stairs",
            () -> new StairBlock(ModBlocks.TERRAITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_BRICKS_SLAB = registerBlock("terraite_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_BRICKS_WALL = registerBlock("terraite_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));




    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
