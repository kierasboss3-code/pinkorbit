package pl.pinkorbit;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;

public class PinkOrbitClient implements ClientModInitializer {
    static final int PINK = 0xE64C7C;
    static final int PURPLE = 0x823CBE;
    static final int RINGS = 3;
    static final int PER_RING = 10;
    static final double RADIUS = 0.75;
    static final double SPEED = 0.22;
    static final double TILT = 0.6;     // pochylenie pierścieni (w radianach, 0.6 to ok. 35 stopni)
    static final float SIZE = 0.6f;     // wielkość kropek

    private int tick = 0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.world == null || mc.player == null || mc.isPaused()) return;
            tick++;
            Entity t = mc.targetedEntity;
            if (!(t instanceof PlayerEntity p) || p == mc.player || !p.isAlive()) return;
            spawn(mc, p);
        });
    }

    private void spawn(MinecraftClient mc, PlayerEntity p) {
        double cy = p.getY() + p.getHeight() * 0.5;
        for (int r = 0; r < RINGS; r++) {
            int color = (r % 2 == 0) ? PINK : PURPLE;
            DustParticleEffect fx = new DustParticleEffect(color, SIZE);
            double dir = (r % 2 == 0) ? 1 : -1;
            double tilt = TILT * dir;
            double yaw = r * (Math.PI * 2 / RINGS);
            double st = Math.sin(tilt), ct = Math.cos(tilt);
            double sy = Math.sin(yaw), cyw = Math.cos(yaw);
            for (int i = 0; i < PER_RING; i++) {
                double a = dir * tick * SPEED + i * (Math.PI * 2 / PER_RING);
                double lx = Math.cos(a) * RADIUS;
                double lz = Math.sin(a) * RADIUS;
                double ly = lz * st;
                lz = lz * ct;
                double x = p.getX() + lx * cyw - lz * sy;
                double z = p.getZ() + lx * sy + lz * cyw;
                mc.world.addParticleClient(fx, x, cy + ly, z, 0, 0, 0);
            }
        }
    }
}
