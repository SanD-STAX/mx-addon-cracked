/*
 * [去混淆] 原类: a.a.a.a.b.d.a
 * [去混淆] 新类: mx.addon.nativebridge.NativeBridge01
 * [去混淆] 角色: NativeBridge helper
 */
package mx.addon.nativebridge;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeBridge01 implements mx.addon.render.MinecraftHolder {

    public static native double Z();

    public static native double Y();

    public static native double ac();

    public static native boolean W();

    public static native void ah(double z);

    public static native void af(double y);

    static {
        NativeLoader.___(22, NativeBridge01.class);
        NativeRegistration.___22_70(NativeBridge01.class);
    }

    public static native double ag();

    public static native double[] aa(double speed);

    private static native double[] ab(double speed, float forward, float side);

    public static native double aj(boolean slowness, double defaultSpeed);

    public static native double ai(boolean slowness);

    public static native void ad(double x);

    public static native boolean V();

    public static native boolean X();

    public static native double ae();
}
