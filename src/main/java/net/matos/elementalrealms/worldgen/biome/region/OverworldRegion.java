
package net.matos.elementalrealms.worldgen.biome.region;

import com.mojang.datafixers.util.Pair;
import net.matos.elementalrealms.worldgen.biome.ModBiomes;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

import static terrablender.api.ParameterUtils.*;

public class OverworldRegion extends Region {

    public OverworldRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(
            Registry<Biome> registry,
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper
    ) {
        VanillaParameterOverlayBuilder builder =
                new VanillaParameterOverlayBuilder();

        new ParameterPointListBuilder()
                // Include every temperature.
                .temperature(Temperature.FULL_RANGE)

                // Include every humidity level.
                .humidity(Humidity.FULL_RANGE)

                // Include inland areas, but exclude coast and oceans.
                .continentalness(
                        Continentalness.span(
                                Continentalness.NEAR_INLAND,
                                Continentalness.FAR_INLAND
                        )
                )

                // Include every terrain erosion level.
                .erosion(Erosion.FULL_RANGE)

                // Surface biome only.
                .depth(Depth.SURFACE)

                // Include every weirdness / terrain variation.
                .weirdness(Weirdness.FULL_RANGE)

                .build()
                .forEach(point -> builder.add(point, ModBiomes.TERRAVALE));

        builder.build().forEach(mapper);
    }
}
