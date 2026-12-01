package pl.pinkorbit;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;

public class PinkOrbitClient implements ClientModInitializer {
    // === USTAWIENIA (zmień i zbuduj ponownie) ===
    static final int PINK = 0xE64C7C;      // kolor różowy (z filmiku)
    static final int PURPLE = 0x823CBE;    // kolor fioletowy (z filmiku)
    static final int RINGS = 3;            // ile pierścieni
    static final int PER_RING = 14;        // cząsteczek na pierścień
    static final double RADIUS = 0.9;      // promień orbity
    static final double SPEED = 0.22;      // prędkość obrotu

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
        double h = p.getHeight();
        for (int r = 0; r < RINGS; r++) {
            int color = (r % 2 == 0) ? PINK : PURPLE;
            DustParticleEffect fx = new DustParticleEffect(color, 1.1f);
            double dir = (r % 2 == 0) ? 1 : -1;
            double y = p.getY() + h * (0.12 + 0.32 * r) + Math.sin(tick * 0.15 + r) * 0.06;
            for (int i = 0; i < PER_RING; i++) {
                double a = dir * tick * SPEED + i * (Math.PI * 2 / PER_RING) + r * 0.9;
                double x = p.getX() + Math.cos(a) * RADIUS;
                double z = p.getZ() + Math.sin(a) * RADIUS;
                mc.world.addParticle(fx, x, y, z, 0, 0, 0);
            }
        }
    }
}
