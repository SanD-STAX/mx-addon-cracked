/*
 * [去混淆] 原类: a.a.a.a.a.a.l
 * [去混淆] 新类: mx.addon.event.PacketEvent
 * [去混淆] 运行语义名: PacketEvent（event；依据: base class of PacketEvent01/02/03 with Packet field o()）
 * [去混淆] 角色: 事件对象（PacketEvent）
 */
package mx.addon.event;

import net.minecraft.network.protocol.Packet;

public class PacketEvent extends mx.addon.event.Event {

    private final Packet o;

    public Packet o() {
        return this.o;
    }

    public PacketEvent(Packet packet, mx.addon.event.EventPhase stage) {
        super(stage);
        this.o = packet;
    }
}
