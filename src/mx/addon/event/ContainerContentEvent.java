/*
 * [去混淆] 原类: a.a.a.a.a.a.ad
 * [去混淆] 新类: mx.addon.event.ContainerContentEvent
 * [去混淆] 运行语义名: ContainerContentEvent（event；依据: ClientPacketListenerMixin onInventory fires with ClientboundContainerSetContentPacket）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;

public class ContainerContentEvent extends mx.addon.event.Event {

    private static final ContainerContentEvent an = new ContainerContentEvent();

    public ClientboundContainerSetContentPacket ao;

    public static ContainerContentEvent ao(ClientboundContainerSetContentPacket hand) {
        an.ao = hand;
        an.r(false);
        return an;
    }

    private ContainerContentEvent() {
    }
}
