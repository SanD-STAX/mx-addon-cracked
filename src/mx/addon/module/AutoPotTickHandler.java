/*
 * [去混淆] 原类: a.a.a.b.a.a.c.C
 * [去混淆] 新类: mx.addon.module.AutoPotTickHandler
 * [去混淆] 运行语义名: AutoPotTickHandler（module；依据: inner AutoPot this$0; @EventSubscribe MinecraftTickEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.effect.MobEffects;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoPotTickHandler {
    // [field-restore] restored from original class
    mx.addon.module.AutoPot a;


    @EventSubscribe
    public void a(mx.addon.event.MinecraftTickEvent event) {
        if (!mx.addon.module.Module.bG() && !event.s() && !mx.addon.render.MinecraftHolder.Bh.player.isHandsBusy()) {
            if (mx.addon.render.MinecraftHolder.Bh.screen == null) {
                if (this.a.resistanceKey.p() && this.a.bP(MobEffects.DAMAGE_RESISTANCE)) {
                    this.a.bM(MobEffects.DAMAGE_RESISTANCE);
                    return;
                }
                if (this.a.strengthKey.p() && this.a.bP(MobEffects.DAMAGE_BOOST)) {
                    this.a.bM(MobEffects.DAMAGE_BOOST);
                    return;
                }
                if (this.a.speedKey.p() && this.a.bP(MobEffects.MOVEMENT_SPEED)) {
                    this.a.bM(MobEffects.MOVEMENT_SPEED);
                }
            }
        }
    }

    static {
        NativeLoader.___(468, AutoPotTickHandler.class);
        NativeRegistration.___468_10(AutoPotTickHandler.class);
    }

    public AutoPotTickHandler(final AutoPot this$0) {
        this.a = this$0;
    }
}
