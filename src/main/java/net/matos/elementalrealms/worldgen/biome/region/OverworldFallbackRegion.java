
package net.matos.elementalrealms.worldgen.biome.region;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class OverworldFallbackRegion extends Region {

    public OverworldFallbackRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(
            Registry<Biome> registry,
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper
    ) {
        Climate.Parameter fullRange =
                Climate.Parameter.span(-1.0F, 1.0F);

        Climate.ParameterPoint fullClimate =
                Climate.parameters(
                        fullRange,
                        fullRange,
                        fullRange,
                        fullRange,
                        fullRange,
                        fullRange,
                        0.0F
                );

        mapper.accept(
                Pair.of(fullClimate, Region.DEFERRED_PLACEHOLDER)
        );
    }
}
