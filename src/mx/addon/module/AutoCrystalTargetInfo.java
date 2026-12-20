/*
 * [去混淆] 原类: a.a.a.b.a.a.h.v
 * [去混淆] 新类: mx.addon.module.AutoCrystalTargetInfo
 * [去混淆] 运行语义名: AutoCrystalTargetInfo（module；依据: AutoCrystal target wrapper: original/predicted LivingEntity, player flag, AutoCrystalTarget）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class AutoCrystalTargetInfo {

    final LivingEntity b;

    final LivingEntity a;

    final AutoCrystalTarget d;

    final boolean c;

    private AutoCrystalTargetInfo(final AutoCrystal param1, AutoCrystalTarget pap) {
        this.a = pap.a;
        this.b = pap.b;
        this.c = true;
        this.d = pap;
    }

    static {
        NativeLoader.___(151, AutoCrystalTargetInfo.class);
        NativeRegistration.___151_10(AutoCrystalTargetInfo.class);
    }

    private AutoCrystalTargetInfo(final AutoCrystal param1, LivingEntity entity) {
        this.a = entity;
        this.c = entity instanceof Player;
        this.d = this.c ? new AutoCrystalTarget(param1, (Player) entity) : null;
        this.b = (LivingEntity) (this.c ? this.d.b : entity);
    }
}
