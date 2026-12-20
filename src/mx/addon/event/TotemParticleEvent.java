/*
 * [去混淆] 原类: a.a.a.a.a.a.Z
 * [去混淆] 新类: mx.addon.event.TotemParticleEvent
 * [去混淆] 运行语义名: TotemParticleEvent（event；依据: TotemParticleMixin fires with velocity X/Y/Z）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import java.awt.Color;

public class TotemParticleEvent extends mx.addon.event.Event {

    public double ak;

    public double al;

    public double aj;

    private static final TotemParticleEvent ai = new TotemParticleEvent();

    public Color am;

    public static TotemParticleEvent an(double velocityX, double velocityY, double velocityZ) {
        ai.aj = velocityX;
        ai.ak = velocityY;
        ai.al = velocityZ;
        return ai;
    }

    private TotemParticleEvent() {
    }
}
