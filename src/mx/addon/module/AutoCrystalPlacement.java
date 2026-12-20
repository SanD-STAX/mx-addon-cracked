/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ap
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlacement
 * [去混淆] 运行语义名: AutoCrystalPlacement（module；依据: AutoCrystal placement: pos/basePos, AutoCrystalTargetInfo, damage）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AutoCrystalPlacement {

    private final BlockPos C;

    private final BlockPos m;

    private final float E;

    private final AutoCrystalTargetInfo D;

    @Override
    public final native boolean equals(Object o);

    @Override
    public final native int hashCode();

    public native AutoCrystalTargetInfo J();

    public native BlockPos I();

    public native BlockPos n();

    public native float K();

    static {
        NativeLoader.___(342, AutoCrystalPlacement.class);
        NativeRegistration.___342_60(AutoCrystalPlacement.class);
    }

    @Override
    public final native String toString();

    private AutoCrystalPlacement(BlockPos pos, BlockPos basePos, AutoCrystalTargetInfo pap, float damage) {
        this.m = pos;
        this.C = basePos;
        this.D = pap;
        this.E = damage;
    }
}
