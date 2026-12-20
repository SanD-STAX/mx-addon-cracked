/*
 * [去混淆] 原类: a.a.a.a.a.a.c
 * [去混淆] 新类: mx.addon.event.PacketReceiveEvent
 * [去混淆] 运行语义名: PacketReceiveEvent（event；依据: ConnectionMixin handlePacket HEAD cancellable receive event）
 * [去混淆] 角色: 事件对象（PacketEvent）
 */
package mx.addon.event;

import net.minecraft.network.protocol.Packet;

public class PacketReceiveEvent extends PacketEvent {

    public PacketReceiveEvent(Packet packet) {
        super(packet, mx.addon.event.EventPhase.ev);
    }
}
