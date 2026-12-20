
package net.matos.elementalrealms.worldgen.biome;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public class ModSurfaceRules {

    private static final SurfaceRules.RuleSource TERRAITE =
            makeStateRule(ModBlocks.TERRAITE.get());

    private static final SurfaceRules.RuleSource DENSE_TERRAITE =
            makeStateRule(ModBlocks.DENSE_TERRAITE.get());

    private static final SurfaceRules.RuleSource MOSS =
            makeStateRule(Blocks.MOSS_BLOCK);

    private static final SurfaceRules.RuleSource PACKED_MUD =
            makeStateRule(Blocks.PACKED_MUD);

    public static SurfaceRules.RuleSource makeTerravaleRules() {
        return SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.TERRAVALE),

                SurfaceRules.sequence(

                        // Dense Terraite at deep levels.
                        SurfaceRules.ifTrue(
                                SurfaceRules.verticalGradient(
                                        "terravale_dense_terraite",
                                        VerticalAnchor.absolute(0),
                                        VerticalAnchor.absolute(8)
                                ),
                                DENSE_TERRAITE
                        ),

                        // Moss on exposed terrain and cave floors.
                        SurfaceRules.ifTrue(
                                SurfaceRules.ON_FLOOR,
                                MOSS
                        ),

                        // Packed mud directly underneath moss.
                        SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                PACKED_MUD
                        ),

                        // Terraite everywhere else.
                        TERRAITE
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
