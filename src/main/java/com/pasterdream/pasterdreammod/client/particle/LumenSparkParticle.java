package com.pasterdream.pasterdreammod.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

public class LumenSparkParticle extends TextureSheetParticle {
    private LumenSparkParticle(ClientLevel level, double x, double y, double z,
                               double vx, double vy, double vz, SpriteSet sprites) {
        super(level, x, y, z);
        pickSprite(sprites);
        xd = vx;
        yd = vy;
        zd = vz;
        friction = 0.98F;
        hasPhysics = false;
        lifetime = 20 + random.nextInt(12);
        quadSize = 0.045F + random.nextFloat() * 0.035F;
    }

    @Override
    public void tick() {
        super.tick();
        alpha = Mth.clamp((lifetime - age) / 10.0F, 0, 1);
    }

    @Override
    public float getQuadSize(float partialTick) {
        return quadSize * Mth.sin(Mth.PI * (age + partialTick) / lifetime);
    }

    @Override
    public int getLightColor(float partialTick) {
        return LightTexture.FULL_BRIGHT;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new LumenSparkParticle(level, x, y, z, vx, vy, vz, sprites);
        }
    }
}
