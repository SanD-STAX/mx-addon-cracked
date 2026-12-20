/*
 * [去混淆] 原类: a.a.a.b.a.a.b.a
 * [去混淆] 新类: mx.addon.module.ServerConnectListener
 * [去混淆] 运行语义名: ServerConnectListener（module；依据: @EventSubscribe handler for ServerConnectEvent）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import it.unimi.dsi.fastutil.objects.ObjectObjectImmutablePair;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class ServerConnectListener {
    // [field-restore] restored from original class
    mx.addon.module.AutoReconnect a;


    @EventSubscribe
    public void a(mx.addon.event.ServerConnectEvent event) {
        this.a.Vq = new ObjectObjectImmutablePair(event.b, event.c);
    }

    static {
        NativeLoader.___(1, ServerConnectListener.class);
        NativeRegistration.___1_10(ServerConnectListener.class);
    }

    public ServerConnectListener(final AutoReconnect param1) {
        this.a = param1;
    }
}
