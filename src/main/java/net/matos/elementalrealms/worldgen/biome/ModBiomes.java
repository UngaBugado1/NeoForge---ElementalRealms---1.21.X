
package net.matos.elementalrealms.worldgen.biome;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.worldgen.biome.region.OverworldFallbackRegion;
import net.matos.elementalrealms.worldgen.biome.region.OverworldRegion;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import terrablender.api.Regions;

public class ModBiomes {

    public static final ResourceKey<Biome> TERRAVALE =
            registerBiomeKey("terravale");

    public static void registerBiomes() {

        // Terravale: extremely low selection weight.
        Regions.register(
                new OverworldRegion(
                        ResourceLocation.fromNamespaceAndPath(
                                ElementalRealms.MOD_ID,
                                "elementalrealms_overworld"
                        ),
                        1
                )
        );

        // Fallback: overwhelmingly favors vanilla biome selection.
        Regions.register(
                new OverworldFallbackRegion(
                        ResourceLocation.fromNamespaceAndPath(
                                ElementalRealms.MOD_ID,
                                "terravale_fallback"
                        ),
                        1000
                )
        );
    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        var carver = context.lookup(Registries.CONFIGURED_CARVER);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        register(
                context,
                TERRAVALE,
                ModOverworldBiomes.terravale(placedFeatures, carver)
        );
    }

    private static void register(
            BootstrapContext<Biome> context,
            ResourceKey<Biome> key,
            Biome biome
    ) {
        context.register(key, biome);
    }

    private static ResourceKey<Biome> registerBiomeKey(String name) {
        return ResourceKey.create(
                Registries.BIOME,
                ResourceLocation.fromNamespaceAndPath(
                        ElementalRealms.MOD_ID,
                        name
                )
        );
    }
}
