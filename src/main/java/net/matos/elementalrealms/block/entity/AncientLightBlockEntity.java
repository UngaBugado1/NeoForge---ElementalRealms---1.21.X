
package net.matos.elementalrealms.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AncientLightBlockEntity extends BlockEntity {

    private final int rayCount;
    private final float rotationSpeed;
    private final float rotationOffset;

    public AncientLightBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ANCIENT_LIGHT.get(), pos, state);

        RandomSource random = RandomSource.create(pos.asLong());

        rayCount = random.nextInt(4) + 6;
        rotationSpeed = (random.nextFloat() * 0.5F + 0.75F) * (random.nextBoolean() ? 1.0F : -1.0F);
        rotationOffset = random.nextFloat() * 360.0F;
    }

    public int getRayCount() {
        return rayCount;
    }

    public float getRotationSpeed() {
        return rotationSpeed;
    }

    public float getRotationOffset() {
        return rotationOffset;
    }
}
