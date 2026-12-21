
package net.matos.elementalrealms.block;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.custom.*;
import net.matos.elementalrealms.item.ModItems;
import net.matos.elementalrealms.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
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

    public static final DeferredBlock<Block> MOSSED_TERRAITE =
            registerBlock("mossed_terraite",
                    () -> new MossedTerraiteBlock(ModBlocks.TERRAITE.get().defaultBlockState(), BlockBehaviour.Properties.of().sound(SoundType.TUFF).strength(3f).requiresCorrectToolForDrops().randomTicks()));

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
            () -> new StairBlock(ModBlocks.TERRAITE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_BRICKS_SLAB = registerBlock("terraite_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TERRAITE_BRICKS_WALL = registerBlock("terraite_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.TUFF_BRICKS).strength(3f).requiresCorrectToolForDrops()));



    // Dense Terraite

    public static final DeferredBlock<Block> DENSE_TERRAITE = registerBlock("dense_terraite",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<Block> COBBLED_DENSE_TERRAITE = registerBlock("cobbled_dense_terraite",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COBBLED_DENSE_TERRAITE_STAIRS = registerBlock("cobbled_dense_terraite_stairs",
            () -> new StairBlock(ModBlocks.COBBLED_DENSE_TERRAITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COBBLED_DENSE_TERRAITE_SLAB = registerBlock("cobbled_dense_terraite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COBBLED_DENSE_TERRAITE_WALL = registerBlock("cobbled_dense_terraite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));



    public static final DeferredBlock<Block> DENSE_TERRAITE_BRICKS = registerBlock("dense_terraite_bricks",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_BRICK_STAIRS = registerBlock("dense_terraite_stairs_bricks",
            () -> new StairBlock(ModBlocks.DENSE_TERRAITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_BRICK_SLAB = registerBlock("dense_terraite_slab_bricks",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_BRICK_WALL = registerBlock("dense_terraite_wall_bricks",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));




    public static final DeferredBlock<Block> DENSE_POLISHED_TERRAITE = registerBlock("dense_polished_terraite",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_POLISHED_TERRAITE_STAIRS = registerBlock("dense_polished_terraite_stairs",
            () -> new StairBlock(ModBlocks.DENSE_TERRAITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_POLISHED_TERRAITE_SLAB = registerBlock("dense_polished_terraite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_POLISHED_TERRAITE_WALL = registerBlock("dense_polished_terraite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));



    public static final DeferredBlock<Block> DENSE_TERRAITE_TILES = registerBlock("dense_terraite_tiles",
            () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_TILE_STAIRS = registerBlock("dense_terraite_tile_stairs",
            () -> new StairBlock(ModBlocks.DENSE_TERRAITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_TILE_SLAB = registerBlock("dense_terraite_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_TERRAITE_TILE_WALL = registerBlock("dense_terraite_tile_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE).strength(4f).requiresCorrectToolForDrops()));



    public static final DeferredBlock<Block> ARCHAIC_LOG = registerBlock("archaic_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> ARCHAIC_WOOD = registerBlock("archaic_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_ARCHAIC_LOG = registerBlock("stripped_archaic_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_ARCHAIC_WOOD = registerBlock("stripped_archaic_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));

    public static final DeferredBlock<Block> ARCHAIC_PRESSURE_PLATE = registerBlock("archaic_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1f)));
    public static final DeferredBlock<Block> ARCHAIC_BUTTON = registerBlock("archaic_button",
            () -> new ButtonBlock(BlockSetType.OAK, 5, BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1f).noCollission()));

    public static final DeferredBlock<Block> ARCHAIC_DOOR = registerBlock("archaic_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));
    public static final DeferredBlock<Block> ARCHAIC_TRAPDOOR = registerBlock("archaic_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(1f).noOcclusion()));

    public static final DeferredBlock<Block> ARCHAIC_FENCE = registerBlock("archaic_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)){
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> ARCHAIC_FENCE_GATE = registerBlock("archaic_fence_gate",
            () -> new FenceGateBlock(
                    WoodType.OAK,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)
            ) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> ARCHAIC_PLANKS = registerBlock("archaic_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)){
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> ARCHAIC_STAIRS = registerBlock("archaic_stairs",
            () -> new StairBlock(
                    Blocks.OAK_STAIRS.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)
            ) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> ARCHAIC_SLAB = registerBlock("archaic_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB)){
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });



    public static final DeferredBlock<Block> ARCHAIC_LEAVES = registerBlock("archaic_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .lightLevel(state -> 3)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 10;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });


    public static final DeferredBlock<Block> ARCHAIC_SAPLING = registerBlock("archaic_sapling",
            () -> new SaplingBlock(ModTreeGrowers.ARCHAIC, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));


    // Ancient Roots

    public static final DeferredBlock<AncientRootsBlock> ANCIENT_ROOTS =
            registerBlock("ancient_roots",
                    () -> new AncientRootsBlock(
                            BlockBehaviour.Properties.of()
                                    .noCollission()
                                    .instabreak()
                                    .sound(SoundType.WEEPING_VINES)
                    ));

    public static final DeferredBlock<AncientRootsPlantBlock> ANCIENT_ROOTS_PLANT =
            BLOCKS.register("ancient_roots_plant",
                    () -> new AncientRootsPlantBlock(
                            BlockBehaviour.Properties.of()
                                    .noCollission()
                                    .instabreak()
                                    .sound(SoundType.WEEPING_VINES)
                    ));
    // Glowing Fungus
    public static final DeferredBlock<Block> GLOWING_FUNGUS = registerBlock("glowing_fungus",
            () -> new FlowerBlock(MobEffects.GLOWING, 8, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_FUNGUS).lightLevel(state -> 10)));
    public static final DeferredBlock<Block> POTTED_GLOWING_FUNGUS = BLOCKS.register("potted_glowing_fungus",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), GLOWING_FUNGUS, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_FUNGUS).lightLevel(state -> 10)));

    // Ancient Light
    public static final DeferredBlock<AncientLightBlock> ANCIENT_LIGHT = registerBlock("ancient_light",
            () -> new AncientLightBlock(BlockBehaviour.Properties.of()
                    .strength(1.5f)
                    .lightLevel(state -> 15)
                    .sound(SoundType.AMETHYST)
            ));

    public static final DeferredBlock<AncientLightNodeBlock> ANCIENT_LIGHT_NODE = BLOCKS.register("ancient_light_node",
            () -> new AncientLightNodeBlock(BlockBehaviour.Properties.of()
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .replaceable()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 15)
            ));


    // Emberoot Crop
    public static final DeferredBlock<EmberootCropBlock> EMBEROOT_CROP = BLOCKS.register("emberoot_crop",
            () -> new EmberootCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POTATOES)));


    public static final DeferredBlock<Block> TERRAITE_COAL_ORE = registerBlock("terraite_coal_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_COPPER_ORE = registerBlock("terraite_copper_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_IRON_ORE = registerBlock("terraite_iron_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_GOLD_ORE = registerBlock("terraite_gold_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_REDSTONE_ORE = registerBlock("terraite_redstone_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 5), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_LAPIS_ORE = registerBlock("terraite_lapis_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_DIAMOND_ORE = registerBlock("terraite_diamond_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));

    public static final DeferredBlock<Block> TERRAITE_EMERALD_ORE = registerBlock("terraite_emerald_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));



    public static final DeferredBlock<Block> DENSE_TERRAITE_COAL_ORE = registerBlock("dense_terraite_coal_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_COPPER_ORE = registerBlock("dense_terraite_copper_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_IRON_ORE = registerBlock("dense_terraite_iron_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_GOLD_ORE = registerBlock("dense_terraite_gold_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_REDSTONE_ORE = registerBlock("dense_terraite_redstone_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 5), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_LAPIS_ORE = registerBlock("dense_terraite_lapis_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_DIAMOND_ORE = registerBlock("dense_terraite_diamond_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final DeferredBlock<Block> DENSE_TERRAITE_EMERALD_ORE = registerBlock("dense_terraite_emerald_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));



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
