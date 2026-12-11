
package net.matos.elementalrealms.event;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

@EventBusSubscriber(
        modid = ElementalRealms.MOD_ID,
        bus = EventBusSubscriber.Bus.GAME
)
public class PrimalClubCriticalHandler {

    private static final int PARTICLE_COUNT = 24;

    private static final double EFFECT_RADIUS = 5.0D;
    private static final double KNOCKBACK_STRENGTH = 1.5D;

    private static final int WAVE_DURATION = 8;
    private static final double MAX_WAVE_RADIUS = 4.0D;

    private static final Random RANDOM = new Random();

    private static final List<EarthquakeWave> ACTIVE_WAVES = new ArrayList<>();

    @SubscribeEvent
    public static void onCriticalHit(CriticalHitEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (!player.getMainHandItem().is(ModItems.PRIMAL_CLUB.get())) {
            return;
        }

        if (!event.isVanillaCritical()) {
            return;
        }

        if (!(event.getTarget() instanceof LivingEntity target)) {
            return;
        }

        // Slowness IV for 5 seconds.
        target.addEffect(new MobEffectInstance(
                MobEffects.MOVEMENT_SLOWDOWN,
                100,
                3
        ));

        // Weakness IV for 5 seconds.
        target.addEffect(new MobEffectInstance(
                MobEffects.WEAKNESS,
                100,
                3
        ));

        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        double centerX = target.getX();
        double centerZ = target.getZ();
        double particleY = target.getY() + 0.15D;

        // Radial POOF explosion particles.
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            double angle = Math.PI * 2.0D * i / PARTICLE_COUNT;
            double dx = Math.cos(angle);
            double dz = Math.sin(angle);

            serverLevel.sendParticles(
                    ParticleTypes.POOF,
                    centerX + dx * 0.5D,
                    particleY,
                    centerZ + dz * 0.5D,
                    0,
                    dx * 0.45D,
                    0.06D,
                    dz * 0.45D,
                    1.0D
            );
        }

        // Explosion sound.
        serverLevel.playSound(
                null,
                target.blockPosition(),
                SoundEvents.GENERIC_EXPLODE.value(),
                SoundSource.PLAYERS,
                1.0F,
                0.8F
        );

        // Knock back nearby living entities.
        for (LivingEntity entity : serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                target.getBoundingBox().inflate(EFFECT_RADIUS)
        )) {
            if (entity == target || entity == player) {
                continue;
            }

            Vec3 direction = entity.position().subtract(target.position());

            if (direction.lengthSqr() < 0.0001D) {
                continue;
            }

            direction = direction.normalize();

            entity.push(
                    direction.x * KNOCKBACK_STRENGTH,
                    0.45D,
                    direction.z * KNOCKBACK_STRENGTH
            );

            entity.hurtMarked = true;
        }

        // Start the expanding earthquake particle wave.
        ACTIVE_WAVES.add(new EarthquakeWave(
                target.blockPosition(),
                target.getY(),
                serverLevel
        ));
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        Iterator<EarthquakeWave> iterator = ACTIVE_WAVES.iterator();

        while (iterator.hasNext()) {
            EarthquakeWave wave = iterator.next();

            if (!wave.tick()) {
                iterator.remove();
            }
        }
    }

    private static class EarthquakeWave {

        private final BlockPos center;
        private final double centerY;
        private final ServerLevel level;

        private int age = 0;
        private double previousRadius = 0.0D;

        private EarthquakeWave(
                BlockPos center,
                double centerY,
                ServerLevel level
        ) {
            this.center = center;
            this.centerY = centerY;
            this.level = level;
        }

        private boolean tick() {
            if (age >= WAVE_DURATION) {
                return false;
            }

            age++;

            double progress = (double) age / WAVE_DURATION;
            double radius = MAX_WAVE_RADIUS * progress;

            int samples = Math.max(12, (int) (radius * 18.0D));

            for (int i = 0; i < samples; i++) {
                double angle = Math.PI * 2.0D * i / samples;
                double dx = Math.cos(angle);
                double dz = Math.sin(angle);

                double distance = previousRadius
                        + RANDOM.nextDouble()
                        * Math.max(0.1D, radius - previousRadius);

                int x = center.getX() + (int) Math.round(dx * distance);
                int z = center.getZ() + (int) Math.round(dz * distance);

                BlockPos groundPos = findGround(x, z);

                if (groundPos == null) {
                    continue;
                }

                BlockState state = level.getBlockState(groundPos);

                // Original block particles along the expanding ring.
                level.sendParticles(
                        new BlockParticleOption(ParticleTypes.BLOCK, state),
                        x + 0.5D,
                        groundPos.getY() + 1.05D,
                        z + 0.5D,
                        5,
                        0.22D,
                        0.12D,
                        0.22D,
                        0.12D
                );

                // Additional outward and upward flying block particles.
                for (int j = 0; j < 2; j++) {
                    double launchSpeed = 0.18D + progress * 0.30D;
                    double upwardSpeed = 0.18D + RANDOM.nextDouble() * 0.30D;

                    level.sendParticles(
                            new BlockParticleOption(ParticleTypes.BLOCK, state),
                            x + 0.5D,
                            groundPos.getY() + 1.1D,
                            z + 0.5D,
                            0,
                            dx * launchSpeed,
                            upwardSpeed,
                            dz * launchSpeed,
                            1.0D
                    );
                }
            }

            previousRadius = radius;
            return true;
        }

        private BlockPos findGround(int x, int z) {
            int startY = (int) Math.floor(centerY);

            for (int offset = 2; offset >= -3; offset--) {
                BlockPos pos = new BlockPos(x, startY + offset, z);

                BlockState state = level.getBlockState(pos);
                BlockState above = level.getBlockState(pos.above());

                if (state.isAir()
                        || state.is(Blocks.BEDROCK)
                        || state.is(Blocks.BARRIER)
                        || !state.getFluidState().isEmpty()
                        || !above.isAir()
                        || !state.isFaceSturdy(level, pos, Direction.UP)
                        || state.hasBlockEntity()
                        || state.getDestroySpeed(level, pos) < 0.0F) {
                    continue;
                }

                return pos;
            }

            return null;
        }
    }
}
