
package net.matos.elementalrealms.worldgen.biome;

import net.matos.elementalrealms.particle.ModParticles;
import net.matos.elementalrealms.worldgen.ModPlacedFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModOverworldBiomes {

    private static void addFeature(
            BiomeGenerationSettings.Builder builder,
            GenerationStep.Decoration step,
            ResourceKey<PlacedFeature> feature) {
        builder.addFeature(step, feature);
    }

    public static Biome terravale(
            HolderGetter<PlacedFeature> placedFeatureGetter,
            HolderGetter<ConfiguredWorldCarver<?>> carverGetter)
    {

        // Mob spawns
        MobSpawnSettings.Builder spawnBuilder =
                new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.commonSpawns(spawnBuilder, 30);

        // Tropical fish
        spawnBuilder.addSpawn(
                MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(
                        EntityType.TROPICAL_FISH, 10, 4, 8));

        // Biome features
        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(
                        placedFeatureGetter,
                        carverGetter);

        BiomeDefaultFeatures.addDefaultCarversAndLakes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultCrystalFormations(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMonsterRoom(biomeBuilder);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);

        // SURFACE VEGETATION

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MOSS_GRASS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.TALL_MOSS_GRASS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MOSS_FERN_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MOSS_GLOWING_FUNGUS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MOSS_TORCHFLOWER_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MOSS_PITCHER_PLANT_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.ANCIENT_ROOTS_PLACED_KEY);

        // CAVE VEGETATION

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_MOSS_GRASS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_TALL_MOSS_GRASS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_MOSS_FERN_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_MOSS_GLOWING_FUNGUS_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_MOSS_TORCHFLOWER_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_MOSS_PITCHER_PLANT_PLACED_KEY);

        addFeature(
                biomeBuilder,
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.CAVE_ANCIENT_ROOTS_PLACED_KEY);

        // Aquatic vegetation
        BiomeDefaultFeatures.addDefaultSeagrass(biomeBuilder);
        BiomeDefaultFeatures.addLukeWarmKelp(biomeBuilder);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .temperature(4.0F)
                .downfall(0.0F)
                .specialEffects(
                        new BiomeSpecialEffects.Builder()

                                // Water colours
                                .waterColor(0x45CDEB)
                                .waterFogColor(0x16859F)

                                // Fog and sky colours
                                .fogColor(0xE5F084)
                                .skyColor(0xBDB133)

                                // Grass colours
                                .grassColorOverride(0x789F43)
                                .grassColorModifier(BiomeSpecialEffects.GrassColorModifier.NONE)

                                .ambientParticle(new AmbientParticleSettings(ModParticles.MOSS_POISON.get(), 0.00725f))
                                .ambientLoopSound(SoundEvents.AMBIENT_SOUL_SAND_VALLEY_LOOP)
                                .ambientMoodSound(new AmbientMoodSettings(SoundEvents.AMBIENT_BASALT_DELTAS_MOOD, 90000, 8, 2.0D))
                                .backgroundMusic(Musics.createGameMusic(SoundEvents.AMBIENT_SOUL_SAND_VALLEY_LOOP)).build())
                .mobSpawnSettings(spawnBuilder.build())
                .generationSettings(biomeBuilder.build())
                .build();
    }

    protected static int calculateSkyColor(float temperature) {
        float value = temperature / 3.0F;
        value = Mth.clamp(value, -1.0F, 1.0F);

        return Mth.hsvToRgb(
                0.62222224F - value * 0.05F,
                0.5F + value * 0.1F,
                1.0F
        );
    }
}
