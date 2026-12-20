/*
 * [去混淆] 原类: a.a.a.b.a.a.g.H
 * [去混淆] 新类: mx.addon.module.ElytraFlyTickHandler
 * [去混淆] 运行语义名: ElytraFlyTickHandler（module；依据: inner ElytraFly this$0; @EventSubscribe MinecraftTickEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ElytraFlyTickHandler {
    // [field-restore] restored from original class
    mx.addon.module.ElytraFly b;


    boolean a;

    @EventSubscribe
    public void a(mx.addon.event.MinecraftTickEvent event) {
        if (!mx.addon.module.Module.bG() && !event.s()) {
            if (!this.b.bK.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                if (mx.addon.render.MinecraftHolder.Bh.screen == null) {
                    if (this.b.Dr.p()) {
                        if (!this.a && this.b.cJ.h(this.b.delay.Q()) && (!mx.addon.nativebridge.NativeBridge02.bH() || !this.b.usingPause.u()) && this.b.xc()) {
                            this.b.wo();
                            this.b.cJ.a();
                        }
                        this.a = true;
                    } else {
                        this.a = false;
                    }
                } else {
                    this.a = false;
                }
            }
        }
    }

    static {
        NativeLoader.___(240, ElytraFlyTickHandler.class);
        NativeRegistration.___240_10(ElytraFlyTickHandler.class);
    }

    public ElytraFlyTickHandler(final ElytraFly this$0) {
        this.b = this$0;
    }
}
