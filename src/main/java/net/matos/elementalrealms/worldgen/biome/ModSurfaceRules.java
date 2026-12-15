
package net.matos.elementalrealms.worldgen.biome;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class ModSurfaceRules {

    private static final SurfaceRules.RuleSource TERRAITE =
            makeStateRule(ModBlocks.TERRAITE.get());

    private static final SurfaceRules.RuleSource MOSS =
            makeStateRule(Blocks.MOSS_BLOCK);

    public static SurfaceRules.RuleSource makeTerravaleRules() {
        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.TERRAVALE),

                // Only apply Terravale surface rules above water.
                SurfaceRules.ifTrue(
                        SurfaceRules.waterBlockCheck(0, 0),

                        SurfaceRules.sequence(

                                // Moss on cave floors.
                                SurfaceRules.ifTrue(
                                        SurfaceRules.ON_FLOOR,
                                        MOSS
                                ),

                                // Terraite immediately underneath cave floors.
                                SurfaceRules.ifTrue(
                                        SurfaceRules.UNDER_FLOOR,
                                        TERRAITE
                                ),

                                // Terraite on remaining evaluated terrain surfaces.
                                TERRAITE
                        )
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
