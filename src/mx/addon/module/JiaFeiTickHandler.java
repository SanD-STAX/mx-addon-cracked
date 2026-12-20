/*
 * [去混淆] 原类: a.a.a.b.a.a.g.ah
 * [去混淆] 新类: mx.addon.module.JiaFeiTickHandler
 * [去混淆] 运行语义名: JiaFeiTickHandler（module；依据: inner JiaFei this$0; @EventSubscribe MinecraftTickEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class JiaFeiTickHandler {
    // [field-restore] restored from original class
    mx.addon.module.JiaFei b;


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
        NativeLoader.___(464, JiaFeiTickHandler.class);
        NativeRegistration.___464_10(JiaFeiTickHandler.class);
    }

    public JiaFeiTickHandler(final JiaFei this$0) {
        this.b = this$0;
    }
}
