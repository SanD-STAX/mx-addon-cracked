/*
 * [去混淆] 原类: a.a.a.a.a.a.k
 * [去混淆] 新类: mx.addon.event.ServerConnectEvent
 * [去混淆] 运行语义名: ServerConnectEvent（event；依据: ConnectScreenMixin fires with ServerAddress and ServerData）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;

public class ServerConnectEvent {

    public ServerAddress b;

    public ServerData c;

    private static final ServerConnectEvent a = new ServerConnectEvent();

    public static ServerConnectEvent a(ServerAddress address, ServerData info) {
        a.b = address;
        a.c = info;
        return a;
    }
}
