/*
 * [去混淆] 原类: a.a.a.a.a.b.a
 * [去混淆] 新类: mx.addon.eventbus.Cancellable
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.eventbus;

public interface Cancellable {

    boolean b();

    default void a() {
        this.c(true);
    }

    void c(boolean var1);
}
