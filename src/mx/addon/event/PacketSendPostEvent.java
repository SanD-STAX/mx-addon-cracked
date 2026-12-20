/*
 * [去混淆] 原类: a.a.a.a.a.a.ab
 * [去混淆] 新类: mx.addon.event.PacketSendPostEvent
 * [去混淆] 运行语义名: PacketSendPostEvent（event；依据: ConnectionMixin send RETURN event carrying Packet）
 * [去混淆] 角色: 事件对象（PacketEvent）
 */
package mx.addon.event;

import net.minecraft.network.protocol.Packet;

public class PacketSendPostEvent extends PacketEvent {

    public PacketSendPostEvent(Packet packet) {
        super(packet, mx.addon.event.EventPhase.ew);
    }
}
