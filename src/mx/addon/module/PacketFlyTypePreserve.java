/*
 * [去混淆] 原类: a.a.a.b.a.a.g.j
 * [去混淆] 新类: mx.addon.module.PacketFlyTypePreserve
 * [去混淆] 运行语义名: PacketFlyTypePreserve（module；依据: PacketFlyType enum constant subclass Preserve）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.Random;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PacketFlyTypePreserve {

    final Random bb = new Random();

    private native int A();

    static {
        NativeLoader.___(71, PacketFlyTypePreserve.class);
        NativeRegistration.___71_20(PacketFlyTypePreserve.class);
    }

    public native Vec3 g(Vec3 vec3d, int invalid);
}
