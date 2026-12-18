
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

    private static final SurfaceRules.RuleSource PACKED_MUD =
            makeStateRule(Blocks.PACKED_MUD);

    public static SurfaceRules.RuleSource makeTerravaleRules() {
        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.TERRAVALE),

                // Only apply Terravale surface rules above water.
                SurfaceRules.ifTrue(
                        SurfaceRules.waterBlockCheck(0, 0),

                        SurfaceRules.sequence(

                                // Moss on all exposed terrain floors.
                                SurfaceRules.ifTrue(
                                        SurfaceRules.ON_FLOOR,
                                        MOSS
                                ),

                                // Packed mud immediately underneath the moss.
                                SurfaceRules.ifTrue(
                                        SurfaceRules.UNDER_FLOOR,
                                        PACKED_MUD
                                ),

                                // Terraite everywhere underneath.
                                TERRAITE
                        )
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
