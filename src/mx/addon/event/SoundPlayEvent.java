/*
 * [去混淆] 原类: a.a.a.a.a.a.S
 * [去混淆] 新类: mx.addon.event.SoundPlayEvent
 * [去混淆] 运行语义名: SoundPlayEvent（event；依据: SoundEngineMixin play(SoundInstance) cancellable event）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.client.resources.sounds.SoundInstance;

public class SoundPlayEvent extends mx.addon.event.Event {

    private static final SoundPlayEvent ac = new SoundPlayEvent();

    public SoundInstance ad;

    public static SoundPlayEvent ak(SoundInstance sound) {
        ac.r(false);
        ac.ad = sound;
        return ac;
    }
}
