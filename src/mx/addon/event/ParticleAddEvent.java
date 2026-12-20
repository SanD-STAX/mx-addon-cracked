/*
 * [去混淆] 原类: a.a.a.a.a.a.y
 * [去混淆] 新类: mx.addon.event.ParticleAddEvent
 * [去混淆] 运行语义名: ParticleAddEvent（event；依据: ParticleEngineMixin addParticle event with Particle）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.client.particle.Particle;

public class ParticleAddEvent extends mx.addon.event.Event {

    private static final ParticleAddEvent E = new ParticleAddEvent();

    public Particle F;

    public static ParticleAddEvent I(Particle particle) {
        E.F = particle;
        E.r(false);
        return E;
    }

    static {
    }
}
