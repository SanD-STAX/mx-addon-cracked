/*
 * [去混淆] 原类: a.a.a.b.a.a.f.L
 * [去混淆] 新类: mx.addon.module.LogoutSpotEntry
 * [去混淆] 运行语义名: LogoutSpotEntry（module；依据: LogoutSpots entry: name, PlayerChamsRenderer, BlockPos, timer）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class LogoutSpotEntry {

    final mx.addon.math.CooldownTimer b;

    final String a;

    mx.addon.render.PlayerChamsRenderer d;

    final BlockPos c;

    public LogoutSpotEntry(String name, mx.addon.render.PlayerChamsRenderer player) {
        this.a = name;
        this.d = player;
        this.c = player.a.blockPosition();
        this.b = new mx.addon.math.CooldownTimer();
    }

    static {
        NativeLoader.___(393, LogoutSpotEntry.class);
        NativeRegistration.___393_10(LogoutSpotEntry.class);
    }
}
