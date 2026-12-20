/*
 * [去混淆] 原类: a.a.a.b.a.a.h.d
 * [去混淆] 新类: mx.addon.module.AutoPushPlacement
 * [去混淆] 运行语义名: AutoPushPlacement（module；依据: AutoPush placement: place/push directions, base/cursor positions, flag）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class AutoPushPlacement {

    double f;

    final BlockPos c;

    final BlockPos d;

    final Direction b;

    final boolean e;

    final Direction a;

    AutoPushPlacement(Direction placeDir, Direction pushDir, BlockPos basePos, BlockPos cursor, boolean flagged) {
        this.a = placeDir;
        this.b = pushDir;
        this.c = basePos;
        this.d = cursor;
        this.e = flagged;
    }

    static {
        NativeLoader.___(24, AutoPushPlacement.class);
        NativeRegistration.___24_10(AutoPushPlacement.class);
    }
}
