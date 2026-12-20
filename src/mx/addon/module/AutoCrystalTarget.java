/*
 * [去混淆] 原类: a.a.a.b.a.a.h.k
 * [去混淆] 新类: mx.addon.module.AutoCrystalTarget
 * [去混淆] 运行语义名: AutoCrystalTarget（module；依据: AutoCrystal player target + predicted PlayerUtils01 entity）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.entity.player.Player;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AutoCrystalTarget {

    final Player a;

    final Player b;

    public AutoCrystalTarget(final AutoCrystal param1, Player player) {
        this.a = player;
        if (param1.predict.P() > 0.0F) {
            this.b = new mx.addon.world.PlayerUtils01(player, true, 0.34, param1.predict.Q(), 5, false, false, false, true);
        } else {
            this.b = player;
        }
    }

    static {
        NativeLoader.___(61, AutoCrystalTarget.class);
        NativeRegistration.___61_10(AutoCrystalTarget.class);
    }
}
