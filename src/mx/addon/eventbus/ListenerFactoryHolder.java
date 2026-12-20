/*
 * [去混淆] 原类: a.a.a.a.a.b.e
 * [去混淆] 新类: mx.addon.eventbus.ListenerFactoryHolder
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.eventbus;

class ListenerFactoryHolder {

    public final LambdaFactory w;

    public LambdaFactory C() {
        return this.w;
    }

    public ListenerFactoryHolder(LambdaFactory factory) {
        this.w = factory;
    }
}
