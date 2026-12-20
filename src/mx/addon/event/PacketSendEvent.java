/*
 * [去混淆] 原类: a.a.a.a.a.a.Q
 * [去混淆] 新类: mx.addon.event.PacketSendEvent
 * [去混淆] 运行语义名: PacketSendEvent（event；依据: ConnectionMixin send HEAD event carrying outbound Packet）
 * [去混淆] 角色: 事件对象（PacketEvent）
 */
package mx.addon.event;

import net.minecraft.network.protocol.Packet;

public class PacketSendEvent extends PacketEvent {

    public PacketSendEvent(Packet packet) {
        super(packet, mx.addon.event.EventPhase.ev);
    }
}
