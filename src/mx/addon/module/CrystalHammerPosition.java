/*
 * [去混淆] 原类: a.a.a.b.a.a.a.w
 * [去混淆] 新类: mx.addon.module.CrystalHammerPosition
 * [去混淆] 运行语义名: CrystalHammerPosition（module；依据: CrystalHammer Vec3+timestamp record）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class CrystalHammerPosition {

    public final Vec3 ad;

    public final long r;

    static {
        NativeLoader.___(422, CrystalHammerPosition.class);
        NativeRegistration.___422_00(CrystalHammerPosition.class);
    }

    @Override
    public final native int hashCode();

    @Override
    public final native boolean equals(Object o);

    public native long s();

    public CrystalHammerPosition(Vec3 position, long time) {
        this.ad = position;
        this.r = time;
    }

    public native long ak();

    @Override
    public final native String toString();

    public native Vec3 al();
}
