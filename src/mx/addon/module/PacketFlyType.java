/*
 * [去混淆] 原类: a.a.a.b.a.a.g.b
 * [去混淆] 新类: mx.addon.module.PacketFlyType
 * [去混淆] 枚举语义名: PacketFlyType（设置标签: Type）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 * [重构] 常量顺序 = 实测 ordinal/values() 顺序：Down, Up, Preserve, Switch, X, Z, XZ
 * [重构] 各常量委托给原 ProGuard 抽出的兄弟实现类 PacketFlyType*
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PacketFlyType {

    Down { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeDown().g(var1, var2); } },
    Up { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeUp().g(var1, var2); } },
    Preserve { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypePreserve().g(var1, var2); } },
    Switch { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeSwitch().g(var1, var2); } },
    X { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeX().g(var1, var2); } },
    Z { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeZ().g(var1, var2); } },
    XZ { @Override public Vec3 g(Vec3 var1, int var2) { return new PacketFlyTypeXZ().g(var1, var2); } };

    private static PacketFlyType[] y;

    public static boolean $skidonion$1130914034;

    static {
        NativeLoader.___(17, PacketFlyType.class);
        NativeRegistration.___17_00(PacketFlyType.class);
    }

    public abstract Vec3 g(Vec3 var1, int var2);

    private static native Object i(char var0);
}
