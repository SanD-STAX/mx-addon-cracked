/*
 * [去混淆] 原类: a.a.a.b.a.a.h.x
 * [去混淆] 新类: mx.addon.module.AutoPushTarget
 * [去混淆] 运行语义名: AutoPushTarget（module；依据: AutoPush target: Direction, BlockPos, timestamp）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class AutoPushTarget {

    final BlockPos b;

    long c;

    final Direction a;

    AutoPushTarget(Direction facing, BlockPos pos) {
        this.a = facing;
        this.b = pos;
        this.c = System.currentTimeMillis();
    }

    static {
        NativeLoader.___(154, AutoPushTarget.class);
        NativeRegistration.___154_10(AutoPushTarget.class);
    }
}
