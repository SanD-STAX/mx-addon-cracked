/*
 * [去混淆] 原类: a.a.a.b.a.a.b.y
 * [去混淆] 新类: mx.addon.module.FakePlayerPose
 * [去混淆] 运行语义名: FakePlayerPose（module；依据: FakePlayer position/yaw/pitch pose record）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class FakePlayerPose {

    public final double v;

    public final float x;

    public final double u;

    public final double t;

    public final float y;

    public native float E();

    static {
        NativeLoader.___(302, FakePlayerPose.class);
        NativeRegistration.___302_10(FakePlayerPose.class);
    }

    public native float D();

    public FakePlayerPose(double x, double y, double z, float yaw, float pitch) {
        this.t = x;
        this.u = y;
        this.v = z;
        this.x = yaw;
        this.y = pitch;
    }

    public native double B();

    @Override
    public final native String toString();

    @Override
    public final native int hashCode();

    @Override
    public final native boolean equals(Object o);

    public native double A();

    public native double z();
}
