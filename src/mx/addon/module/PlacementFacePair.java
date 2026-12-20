/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aD
 * [去混淆] 新类: mx.addon.module.PlacementFacePair
 * [去混淆] 运行语义名: PlacementFacePair（module；依据: two Directions + two BlockPos placement face data）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PlacementFacePair {

    private final Direction Z;

    private final Direction Y;

    private final BlockPos aa;

    private final BlockPos C;

    @Override
    public final native boolean equals(Object o);

    @Override
    public final native int hashCode();

    public native BlockPos I();

    public native Direction ag();

    public native Direction af();

    public native BlockPos ah();

    static {
        NativeLoader.___(407, PlacementFacePair.class);
        NativeRegistration.___407_60(PlacementFacePair.class);
    }

    @Override
    public final native String toString();

    private PlacementFacePair(Direction dir, Direction opposite, BlockPos basePos, BlockPos cursor) {
        this.Y = dir;
        this.Z = opposite;
        this.C = basePos;
        this.aa = cursor;
    }
}
