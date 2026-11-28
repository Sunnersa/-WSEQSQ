package dev.nyris.adaptiveparticles;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * First milestone: a lightweight adaptive aura around the local player.
 *
 * This is deliberately a client-only visual prototype. The next milestone
 * will add explicit formation selection and a model-space particle body.
 */
public final class AdaptiveParticlesClient implements ClientModInitializer {
    private static int tick;
    private static double phase;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Player player = client.player;
            if (client.level == null || player == null || player.isSpectator()) {
                return;
            }

            tick++;
            phase += 0.11;

            // Keep the prototype inexpensive: emit a small burst every other tick.
            if ((tick & 1) != 0) {
                return;
            }

            Vec3 velocity = player.getDeltaMovement();
            boolean moving = velocity.horizontalDistanceSqr() > 0.0025;
            boolean sprinting = player.isSprinting();
            boolean airborne = !player.onGround();

            double radius = sprinting ? 0.72 : 0.56;
            double height = airborne ? 0.95 : 0.72;
            int points = sprinting ? 7 : 5;

            for (int i = 0; i < points; i++) {
                double angle = phase + (Math.PI * 2.0 * i / points);
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + height
                        + Math.sin(angle * 2.0 + phase) * 0.16;

                // Moving players receive a slightly more energetic trail.
                double lift = moving ? 0.025 : 0.008;
                client.level.addParticle(
                        ParticleTypes.END_ROD,
                        x, y, z,
                        Math.cos(angle) * lift,
                        0.012,
                        Math.sin(angle) * lift
                );
            }

            // Small accent above the player while airborne.
            if (airborne && tick % 6 == 0) {
                client.level.addParticle(
                        ParticleTypes.ELECTRIC_SPARK,
                        player.getX(),
                        player.getY() + player.getBbHeight() + 0.12,
                        player.getZ(),
                        0.0, 0.025, 0.0
                );
            }
        });
    }
}
