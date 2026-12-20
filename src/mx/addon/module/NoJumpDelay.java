/*
 * [去混淆] 原类: a.a.a.b.a.a.g.N
 * [去混淆] 新类: mx.addon.module.NoJumpDelay
 * [去混淆] 真实模块名: NoJumpDelay
 * [去混淆] 角色: Movement 分类模块类（真实模块名: NoJumpDelay）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.LivingEntityAccessor;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoJumpDelay extends mx.addon.module.Module {

    public static NoJumpDelay IB;

    public static boolean $skidonion$1609887285;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        ((LivingEntityAccessor) Bh.player).setLastJumpCooldown(0);
    }

    static {
        NativeLoader.___(287, NoJumpDelay.class);
        NativeRegistration.___287_10(NoJumpDelay.class);
    }

    public NoJumpDelay() {
        super((String) "NoJumpDelay", mx.addon.module.Category.Movement);
        this.aU((String) "无跳跃冷却");
        IB = this;
    }

    private static native Object a(char var0);
}
