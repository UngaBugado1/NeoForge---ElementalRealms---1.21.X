
package net.matos.elementalrealms;

import com.mojang.logging.LogUtils;
import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.block.entity.ModBlockEntities;
import net.matos.elementalrealms.client.renderer.blockentity.AncientLightBlockEntityRenderer;
import net.matos.elementalrealms.effect.ModEffects;
import net.matos.elementalrealms.entity.ModEntities;
import net.matos.elementalrealms.entity.client.*;
import net.matos.elementalrealms.event.GoldenBloomHeartHandler;
import net.matos.elementalrealms.event.RockspineSoundHandler;
import net.matos.elementalrealms.item.ModCreativeModeTabs;
import net.matos.elementalrealms.item.ModItems;
import net.matos.elementalrealms.particle.ModParticles;
import net.matos.elementalrealms.sound.ModSounds;
import net.matos.elementalrealms.worldgen.ModFeatures;
import net.matos.elementalrealms.worldgen.biome.ModBiomes;
import net.matos.elementalrealms.worldgen.biome.ModSurfaceRules;
import net.matos.elementalrealms.worldgen.tree.ModFoliagePlacers;
import net.matos.elementalrealms.worldgen.tree.ModTrunkPlacers;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;
import terrablender.api.SurfaceRuleManager;

@Mod(ElementalRealms.MOD_ID)
public class ElementalRealms {

    public static final String MOD_ID = "elementalrealms";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ElementalRealms(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerSpawnPlacements);

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEffects.register(modEventBus);
        ModParticles.register(modEventBus);
        ModTrunkPlacers.register(modEventBus);
        ModFoliagePlacers.register(modEventBus);
        ModFeatures.register(modEventBus);

        NeoForge.EVENT_BUS.register(GoldenBloomHeartHandler.class);
        NeoForge.EVENT_BUS.register(RockspineSoundHandler.class);
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {

        // Sniffer
        event.register(
                EntityType.SNIFFER,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                ModEntities.MOSSHROOM.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                ModEntities.MOSSBACK_TOAD.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                ModEntities.ROCKSPINE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        !level.canSeeSky(pos)
                                && Monster.checkMonsterSpawnRules(
                                type,
                                level,
                                spawnType,
                                pos,
                                random
                        ),
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                ModEntities.TECTORAX.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        ModBiomes.registerBiomes();

        SurfaceRuleManager.addSurfaceRules(
                SurfaceRuleManager.RuleCategory.OVERWORLD,
                MOD_ID,
                ModSurfaceRules.makeTerravaleRules()
        );

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.GLOWING_FUNGUS.getId(),
                    ModBlocks.POTTED_GLOWING_FUNGUS
            );
        });

        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info(
                    "DIRT BLOCK >> {}",
                    BuiltInRegistries.BLOCK.getKey(Blocks.DIRT)
            );
        }

        LOGGER.info(
                "{}{}",
                Config.MAGIC_NUMBER_INTRODUCTION.get(),
                Config.MAGIC_NUMBER.getAsInt()
        );

        Config.ITEM_STRINGS.get().forEach(
                (item) -> LOGGER.info("ITEM >> {}", item)
        );
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }

    @EventBusSubscriber(
            modid = MOD_ID,
            bus = EventBusSubscriber.Bus.MOD,
            value = Dist.CLIENT
    )
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(
                    ModEntities.MOSSHROOM.get(),
                    MosshroomRenderer::new
            );

            EntityRenderers.register(
                    ModEntities.MOSSBACK_TOAD.get(),
                    MossbackToadRenderer::new
            );

            EntityRenderers.register(
                    ModEntities.TECTORAX.get(),
                    TectoraxRenderer::new
            );

            EntityRenderers.register(
                    ModEntities.ROCKSPINE.get(),
                    RockspineRenderer::new
            );

            event.enqueueWork(() ->
                    BlockEntityRenderers.register(
                            ModBlockEntities.ANCIENT_LIGHT.get(),
                            AncientLightBlockEntityRenderer::new
                    )
            );
        }
    }
}
