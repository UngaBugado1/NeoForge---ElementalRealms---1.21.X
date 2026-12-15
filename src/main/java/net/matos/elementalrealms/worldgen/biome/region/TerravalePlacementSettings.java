package net.matos.elementalrealms.worldgen.biome.region;

public final class TerravalePlacementSettings {

    // Distance between possible Terravale placement cells.
    public static final long CELL_SPACING_BLOCKS = 320_000L;

    // Chance that a placement cell contains a Terravale area.
    public static final double CELL_CHANCE = 0.25D;

    // Base radius of each Terravale area.
    public static final int BIOME_RADIUS_BLOCKS = 12_000;

    // How much the edge can expand or contract.
    public static final int EDGE_ROUGHNESS_BLOCKS = 3_000;

    // Size of the noise features that shape the edges.
    public static final int EDGE_NOISE_SCALE_BLOCKS = 3_000;

    private static final long SPAWN_SALT =
            0x4F1BBCDCBFA54001L;

    private static final long X_SALT =
            0x12A7D39B4E6F8201L;

    private static final long Z_SALT =
            0x6C8E9CF570932BD5L;

    private static final long EDGE_SALT =
            0x3D2E1A7B9C4F6501L;

    private TerravalePlacementSettings() {
    }

    public static boolean isTerravaleAt(
            long worldSeed,
            int quartX,
            int quartZ
    ) {
        // Minecraft biome coordinates are in quart units.
        long blockX = (long) quartX * 4L;
        long blockZ = (long) quartZ * 4L;

        long homeCellX = Math.floorDiv(
                blockX,
                CELL_SPACING_BLOCKS
        );

        long homeCellZ = Math.floorDiv(
                blockZ,
                CELL_SPACING_BLOCKS
        );

        double maxRadius =
                BIOME_RADIUS_BLOCKS + EDGE_ROUGHNESS_BLOCKS;

        double maxRadiusSquared = maxRadius * maxRadius;

        // Check the surrounding cells because an area can cross
        // the boundaries of its placement cell.
        for (long offsetX = -1; offsetX <= 1; offsetX++) {
            for (long offsetZ = -1; offsetZ <= 1; offsetZ++) {

                long cellX = homeCellX + offsetX;
                long cellZ = homeCellZ + offsetZ;

                long cellSeed = hash(worldSeed, cellX, cellZ);

                // Decide whether this cell contains an area.
                double spawnRoll = unit(
                        mix64(cellSeed ^ SPAWN_SALT)
                );

                if (spawnRoll >= CELL_CHANCE) {
                    continue;
                }

                // Choose a deterministic random position inside the cell.
                double centerX =
                        (double) cellX * CELL_SPACING_BLOCKS
                                + unit(mix64(cellSeed ^ X_SALT))
                                * CELL_SPACING_BLOCKS;

                double centerZ =
                        (double) cellZ * CELL_SPACING_BLOCKS
                                + unit(mix64(cellSeed ^ Z_SALT))
                                * CELL_SPACING_BLOCKS;

                double dx = blockX - centerX;
                double dz = blockZ - centerZ;

                double distanceSquared = dx * dx + dz * dz;

                // Avoid calculating edge noise outside the maximum radius.
                if (distanceSquared > maxRadiusSquared) {
                    continue;
                }

                // Give the area a naturally irregular boundary.
                double edgeNoise = valueNoise(
                        cellSeed ^ EDGE_SALT,
                        blockX,
                        blockZ
                );

                double radius =
                        BIOME_RADIUS_BLOCKS
                                + edgeNoise * EDGE_ROUGHNESS_BLOCKS;

                if (distanceSquared <= radius * radius) {
                    return true;
                }
            }
        }

        return false;
    }

    private static double valueNoise(
            long seed,
            long blockX,
            long blockZ
    ) {
        double sampleX =
                blockX / (double) EDGE_NOISE_SCALE_BLOCKS;

        double sampleZ =
                blockZ / (double) EDGE_NOISE_SCALE_BLOCKS;

        long x0 = (long) Math.floor(sampleX);
        long z0 = (long) Math.floor(sampleZ);

        double localX = fade(sampleX - x0);
        double localZ = fade(sampleZ - z0);

        double n00 = signed(hash(seed, x0, z0));
        double n10 = signed(hash(seed, x0 + 1, z0));
        double n01 = signed(hash(seed, x0, z0 + 1));
        double n11 = signed(hash(seed, x0 + 1, z0 + 1));

        double bottom = lerp(n00, n10, localX);
        double top = lerp(n01, n11, localX);

        return lerp(bottom, top, localZ);
    }

    private static long hash(long seed, long x, long z) {
        long value =
                seed ^ (x * 0x9E3779B97F4A7C15L);

        value ^= Long.rotateLeft(
                z * 0xC2B2AE3D27D4EB4FL,
                31
        );

        return mix64(value);
    }

    private static long mix64(long value) {
        value = (value ^ (value >>> 30))
                * 0xBF58476D1CE4E5B9L;

        value = (value ^ (value >>> 27))
                * 0x94D049BB133111EBL;

        return value ^ (value >>> 31);
    }

    private static double unit(long value) {
        return (value >>> 11) * 0x1.0p-53;
    }

    private static double signed(long value) {
        return unit(value) * 2.0D - 1.0D;
    }

    private static double fade(double value) {
        return value * value * value
                * (value * (value * 6.0D - 15.0D) + 10.0D);
    }

    private static double lerp(
            double start,
            double end,
            double amount
    ) {
        return start + amount * (end - start);
    }
}
